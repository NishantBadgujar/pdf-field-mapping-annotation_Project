package com.pdf_backend.backend.repository;

import com.pdf_backend.backend.entity.PdfFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PdfFileRepository extends JpaRepository<PdfFile, Long> {
}
