
package com.pdf_backend.backend.entity;

import jakarta.persistence.*;
        import lombok.Data;

@Entity
@Table(name="pdf_annotation_mappings")
@Data
public class PdfAnnotationMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer processId;
    private Integer formId;
    private Integer fieldId;
    private String fieldName;
    private String fieldHeader;
    private Integer page;

    // Added pdfId
    private Long pdfId;

    

    // store normalized bbox 0..1
    private Double bboxX1;
    private Double bboxY1;
    private Double bboxX2;
    private Double bboxY2;

    private Double scale;
    private String fieldType;

    @Column(columnDefinition = "TEXT")
    private String metadata; // JSON string

    public PdfAnnotationMapping() {
    }

    public PdfAnnotationMapping(Long id, Integer processId, Integer formId, Integer fieldId, String fieldName, String fieldHeader, Integer page, Long pdfId, Double bboxX1, Double bboxY1, Double bboxX2, Double bboxY2, Double scale, String fieldType, String metadata) {
        this.id = id;
        this.processId = processId;
        this.formId = formId;
        this.fieldId = fieldId;
        this.fieldName = fieldName;
        this.fieldHeader = fieldHeader;
        this.page = page;
        this.pdfId = pdfId;
        this.bboxX1 = bboxX1;
        this.bboxY1 = bboxY1;
        this.bboxX2 = bboxX2;
        this.bboxY2 = bboxY2;
        this.scale = scale;
        this.fieldType = fieldType;
        this.metadata = metadata;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getProcessId() {
        return processId;
    }

    public void setProcessId(Integer processId) {
        this.processId = processId;
    }

    public Integer getFormId() {
        return formId;
    }

    public void setFormId(Integer formId) {
        this.formId = formId;
    }

    public Integer getFieldId() {
        return fieldId;
    }

    public void setFieldId(Integer fieldId) {
        this.fieldId = fieldId;
    }

    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldHeader() {
        return fieldHeader;
    }

    public void setFieldHeader(String fieldHeader) {
        this.fieldHeader = fieldHeader;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    // getters and setters for pdfId
    public Long getPdfId() {
        return pdfId;
    }
    public void setPdfId(Long pdfId) {
        this.pdfId = pdfId;
    }

    public Double getBboxX1() {
        return bboxX1;
    }

    public void setBboxX1(Double bboxX1) {
        this.bboxX1 = bboxX1;
    }

    public Double getBboxY1() {
        return bboxY1;
    }

    public void setBboxY1(Double bboxY1) {
        this.bboxY1 = bboxY1;
    }

    public Double getBboxX2() {
        return bboxX2;
    }

    public void setBboxX2(Double bboxX2) {
        this.bboxX2 = bboxX2;
    }

    public Double getBboxY2() {
        return bboxY2;
    }

    public void setBboxY2(Double bboxY2) {
        this.bboxY2 = bboxY2;
    }

    public Double getScale() {
        return scale;
    }

    public void setScale(Double scale) {
        this.scale = scale;
    }

    public String getFieldType() {
        return fieldType;
    }

    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }

    public String getMetadata() {
        return metadata;
    }

    public void setMetadata(String metadata) {
        this.metadata = metadata;
    }

    @Override
    public String toString() {
        return "PdfAnnotationMapping{" +
                "id=" + id +
                ", processId=" + processId +
                ", formId=" + formId +
                ", fieldId=" + fieldId +
                ", fieldName='" + fieldName + '\'' +
                ", fieldHeader='" + fieldHeader + '\'' +
                ", page=" + page +
                ", bboxX1=" + bboxX1 +
                ", bboxY1=" + bboxY1 +
                ", bboxX2=" + bboxX2 +
                ", bboxY2=" + bboxY2 +
                ", scale=" + scale +
                ", fieldType='" + fieldType + '\'' +
                ", metadata='" + metadata + '\'' +
                '}';
    }
}

