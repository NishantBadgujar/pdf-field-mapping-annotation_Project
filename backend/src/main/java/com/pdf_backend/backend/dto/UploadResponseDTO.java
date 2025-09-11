
package com.pdf_backend.backend.dto;
import lombok.Data;
@Data
public class UploadResponseDTO {
    private Long pdfId;
    private String originalName;
    private Integer pages;

    public UploadResponseDTO() {
    }

    public UploadResponseDTO(Long pdfId, String originalName, Integer pages) {
        this.pdfId = pdfId;
        this.originalName = originalName;
        this.pages = pages;
    }

    public Long getPdfId() {
        return pdfId;
    }

    public void setPdfId(Long pdfId) {
        this.pdfId = pdfId;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }
}
