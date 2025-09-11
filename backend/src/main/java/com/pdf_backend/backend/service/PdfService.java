package com.pdf_backend.backend.service;

import com.pdf_backend.backend.dto.UploadResponseDTO;
import com.pdf_backend.backend.entity.PdfFile;
import com.pdf_backend.backend.repository.PdfFileRepository;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.PostConstruct;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;

@Service
public class PdfService {
    private static final Logger log = LoggerFactory.getLogger(PdfService.class);

    // provide a sensible default so app won't fail if property missing
    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    private final PdfFileRepository pdfFileRepository;

    public PdfService(PdfFileRepository pdfFileRepository) {
        this.pdfFileRepository = pdfFileRepository;
    }

    @PostConstruct
    public void init() {
        try {
            Path base = Paths.get(uploadDir).toAbsolutePath().normalize();
            if (!Files.exists(base)) {
                Files.createDirectories(base);
                log.info("Created base upload directory: {}", base);
            } else {
                log.info("Using existing upload directory: {}", base);
            }
        } catch (IOException ex) {
            log.error("Failed to create upload directory [{}]: {}", uploadDir, ex.getMessage(), ex);
            // don't swallow — fail fast so issue is visible
            throw new RuntimeException("Cannot create upload directory: " + uploadDir, ex);
        }
    }

    /**
     * Stores the uploaded PDF, renders pages to PNG files, and saves a PdfFile record.
     *
     * @param file      uploaded multipart PDF
     * @param processId optional process id (may be null)
     * @return UploadResponseDTO containing saved pdfId, original name and pages count
     * @throws IOException on IO / rendering errors
     */
    public UploadResponseDTO storePdf(MultipartFile file, Integer processId) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

        // ensure base upload dir exists (defensive)
        Path baseDir = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(baseDir);

        // store original uploaded file (temporarily) using unique name
        String uploadedName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path uploadedPath = baseDir.resolve(uploadedName);
        Files.copy(file.getInputStream(), uploadedPath, StandardCopyOption.REPLACE_EXISTING);
        log.info("Saved uploaded PDF to {}", uploadedPath);

        // create a unique folder for rendered pages
        String pageFolderName = "pdf_pages_" + System.currentTimeMillis();
        Path pageDir = baseDir.resolve(pageFolderName);
        Files.createDirectories(pageDir);

        int pages;
        // Render PDF pages to PNG using try-with-resources to ensure PDDocument is closed
        try (PDDocument doc = PDDocument.load(uploadedPath.toFile())) {
            PDFRenderer renderer = new PDFRenderer(doc);
            pages = doc.getNumberOfPages();
            log.info("Rendering {} pages for {}", pages, uploadedPath.getFileName());

            for (int i = 0; i < pages; i++) {
                BufferedImage image = renderer.renderImageWithDPI(i, 150); // 150 DPI (adjust if needed)
                File outFile = pageDir.resolve("page_" + (i + 1) + ".png").toFile();
                ImageIO.write(image, "png", outFile);
            }
        } catch (IOException ex) {
            // cleanup partial outputs if rendering failed
            log.error("Failed to render PDF {}: {}", uploadedPath, ex.getMessage(), ex);
            // optionally delete uploaded file and pageDir if you want:
            // Files.deleteIfExists(uploadedPath);
            throw ex;
        }

        // save PdfFile entity to DB
        PdfFile pdf = new PdfFile();
        pdf.setOriginalName(file.getOriginalFilename());
        pdf.setStoragePath(pageDir.toAbsolutePath().toString()); // absolute path to pages folder
        pdf.setPages(pages);
        pdf.setProcessId(processId == null ? 0 : processId);
        PdfFile saved = pdfFileRepository.save(pdf);
        log.info("Saved PdfFile record id={}, pages={}, storage={}", saved.getId(), pages, saved.getStoragePath());

        UploadResponseDTO resp = new UploadResponseDTO();
        resp.setPdfId(saved.getId());
        resp.setOriginalName(saved.getOriginalName());
        resp.setPages(saved.getPages());
        return resp;
    }

    /**
     * Return path to a rendered page PNG for a stored PdfFile id.
     * Returns null if pdf record or image doesn't exist.
     */
    public Path getPageImagePath(Long pdfId, int pageNumber) {
        PdfFile pdf = pdfFileRepository.findById(pdfId).orElse(null);
        if (pdf == null) return null;
        Path dir = Paths.get(pdf.getStoragePath()).toAbsolutePath().normalize();
        Path image = dir.resolve("page_" + pageNumber + ".png");
        if (Files.exists(image)) return image;
        return null;
    }
}
