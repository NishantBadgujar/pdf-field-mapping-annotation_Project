package com.pdf_backend.backend.repository;

import com.pdf_backend.backend.entity.PdfAnnotationMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PdfAnnotationRepository extends JpaRepository<PdfAnnotationMapping, Long> {

    List<PdfAnnotationMapping> findByProcessIdAndFormId(Integer processId, Integer formId);
}
