
package com.pdf_backend.backend.dto;

import java.util.Map;
import lombok.Data;

@Data
public class AnnotationDTO {
    private Long pdf_id;
    private Integer process;
    private Integer form_id;
    private Integer field_id;
    private String field_name;
    private String field_header;
    private Double[] bbox; // [x1,y1,x2,y2] - can be normalized or px
    private Integer page;
    private Double scale;
    private String field_type;
    private Map<String,Object> metadata;

    public AnnotationDTO() {
    }

    public AnnotationDTO(Integer process, Integer form_id, Integer field_id, String field_name, String field_header, Long pdf_id,  Double[] bbox, Integer page, Double scale, String field_type, Map<String, Object> metadata) {
        this.process = process;
        this.form_id = form_id;
        this.field_id = field_id;
        this.field_name = field_name;
        this.field_header = field_header;
        this.pdf_id = pdf_id;
        this.bbox = bbox;
        this.page = page;
        this.scale = scale;
        this.field_type = field_type;
        this.metadata = metadata;
    }

    public Integer getProcess() {
        return process;
    }

    public void setProcess(Integer process) {
        this.process = process;
    }

    public Integer getForm_id() {
        return form_id;
    }

    public void setForm_id(Integer form_id) {
        this.form_id = form_id;
    }

    public Integer getField_id() {
        return field_id;
    }

    public void setField_id(Integer field_id) {
        this.field_id = field_id;
    }

    public String getField_name() {
        return field_name;
    }

    public void setField_name(String field_name) {
        this.field_name = field_name;
    }

    public String getField_header() {
        return field_header;
    }

    public void setField_header(String field_header) {
        this.field_header = field_header;
    }

    public Long getPdfId() {
        return pdf_id;
    }

    public Double[] getBbox() {
        return bbox;
    }

    public void setBbox(Double[] bbox) {
        this.bbox = bbox;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Double getScale() {
        return scale;
    }

    public void setScale(Double scale) {
        this.scale = scale;
    }

    public String getField_type() {
        return field_type;
    }

    public void setField_type(String field_type) {
        this.field_type = field_type;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }
}
