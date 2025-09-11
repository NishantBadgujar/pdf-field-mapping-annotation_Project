
package com.pdf_backend.backend.controller;

import com.google.gson.Gson;
import com.pdf_backend.backend.dto.AnnotationDTO;
import com.pdf_backend.backend.entity.PdfAnnotationMapping;
import com.pdf_backend.backend.repository.PdfAnnotationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pdf-annotation-mappings")
public class AnnotationController {

    private final PdfAnnotationRepository repo;
    private final Gson gson = new Gson();

    public AnnotationController(PdfAnnotationRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/bulk")
    public ResponseEntity<?> saveBulk(@RequestBody List<AnnotationDTO> body) {
        try {
            List<PdfAnnotationMapping> entities = body.stream().map(dto -> {
                PdfAnnotationMapping e = new PdfAnnotationMapping();
                e.setProcessId(dto.getProcess());
                e.setFormId(dto.getForm_id());
                e.setFieldId(dto.getField_id());
                e.setFieldName(dto.getField_name());
                e.setFieldHeader(dto.getField_header());
                e.setPdfId(dto.getPdfId());
                e.setPage(dto.getPage());
                if (dto.getBbox() != null && dto.getBbox().length == 4) {
                    e.setBboxX1(dto.getBbox()[0]);
                    e.setBboxY1(dto.getBbox()[1]);
                    e.setBboxX2(dto.getBbox()[2]);
                    e.setBboxY2(dto.getBbox()[3]);
                }
                e.setScale(dto.getScale());
                e.setFieldType(dto.getField_type());
                e.setMetadata(dto.getMetadata() == null ? null : gson.toJson(dto.getMetadata()));
                return e;
            }).collect(Collectors.toList());

            List<PdfAnnotationMapping> saved = repo.saveAll(entities);
            return ResponseEntity.ok(saved);
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(500).body("Error saving mappings: " + ex.getMessage());
        }
    }

    @PostMapping("/fetch-create-table")
    public ResponseEntity<?> fetchCreateTable(@RequestBody Map<String,Object> req) {
        try {
            Integer processId = req.get("process_id") == null ? null : Integer.parseInt(req.get("process_id").toString());
            Integer formId = req.get("form_id") == null ? null : Integer.parseInt(req.get("form_id").toString());
            Long pdfId =  req.get("pdf_id") == null ? null : Long.parseLong(req.get("pdf_id").toString());

            if (processId == null || formId == null) return ResponseEntity.badRequest().body("process_id & form_id required");
            List<PdfAnnotationMapping> list = repo.findByProcessIdAndFormId(processId, formId);
            // convert to API shape similar to your spec
            List<Map<String,Object>> out = new ArrayList<>();
            for (PdfAnnotationMapping m : list) {
                Map<String,Object> item = new HashMap<>();
                Map<String,Object> annotation = new HashMap<>();
                Map<String,Double> bbox = new HashMap<>();
                bbox.put("x1", m.getBboxX1());
                bbox.put("y1", m.getBboxY1());
                bbox.put("x2", m.getBboxX2());
                bbox.put("y2", m.getBboxY2());
                annotation.put("bbox", bbox);
                annotation.put("page", m.getPage());
                annotation.put("field_id", m.getFieldId());
                annotation.put("field_name", m.getFieldName());
                annotation.put("field_header", m.getFieldHeader());
                annotation.put("process", m.getProcessId());
                annotation.put("form_id", m.getFormId());
                item.put("id", m.getId());
                item.put("annotation", annotation);
                item.put("field_name", m.getFieldName());
                item.put("field_type", m.getFieldType());
                item.put("max_length", 0);
                item.put("field_header", m.getFieldHeader());
                item.put("required", false);
                item.put("form_id", m.getFormId());
                item.put("process_id", m.getProcessId().toString());
                out.add(item);
            }
            return ResponseEntity.ok(out);
        } catch (Exception ex) {
            ex.printStackTrace();
            return ResponseEntity.status(500).body("Error fetching: " + ex.getMessage());
        }
    }
}
