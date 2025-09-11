
package com.pdf_backend.backend.controller;

import com.pdf_backend.backend.dto.UploadResponseDTO;
import com.pdf_backend.backend.service.PdfService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;

@RestController
@RequestMapping("/api/pdf")
public class PdfController {

    private final PdfService pdfService;

    public PdfController(PdfService pdfService) {
        this.pdfService = pdfService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file,
                                    @RequestParam(value="processId", required=false) Integer processId) {
        try {
            UploadResponseDTO resp = pdfService.storePdf(file, processId == null ? 0: processId);
            return ResponseEntity.ok(resp);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/{pdfId}/pages/{pageNumber}")
    public ResponseEntity<byte[]> getPage(@PathVariable Long pdfId, @PathVariable int pageNumber) {
        try {
            Path image = pdfService.getPageImagePath(pdfId, pageNumber);
            if (image == null) return ResponseEntity.notFound().build();
            byte[] bytes = Files.readAllBytes(image);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_PNG);
            return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
