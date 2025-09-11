package com.pdf_backend.backend.entity;

import jakarta.persistence.*;
        import lombok.Data;

@Entity
@Table(name="pdf_files")
@Data
public class PdfFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalName;
    private String storagePath;
    private Integer pages;
    private Integer processId;

    public PdfFile() {
    }

    public PdfFile(Long id, String originalName, String storagePath, Integer pages, Integer processId) {
        this.id = id;
        this.originalName = originalName;
        this.storagePath = storagePath;
        this.pages = pages;
        this.processId = processId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getStoragePath() {
        return storagePath;
    }

    public void setStoragePath(String storagePath) {
        this.storagePath = storagePath;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }

    public Integer getProcessId() {
        return processId;
    }

    public void setProcessId(Integer processId) {
        this.processId = processId;
    }

    @Override
    public String toString() {
        return "PdfFile{" +
                "id=" + id +
                ", originalName='" + originalName + '\'' +
                ", storagePath='" + storagePath + '\'' +
                ", pages=" + pages +
                ", processId=" + processId +
                '}';
    }
}

