package com.example.file_server_google_drive.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="files")
public class FileEntity {
    @Id
    private Long id;
    private String name;
    private Long fileSize;
    private Long folderId;
    private Long createAt;

    public FileEntity() {}

    public FileEntity(Long id, String fileName, Long fileSize,Long folderId, Long createAt) {
        this.id = id;
        this.name = fileName;
        this.fileSize = fileSize;
        this.folderId = folderId;
        this.createAt = createAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return name;
    }

    public void setFileName(String fileName) {
        this.name = fileName;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }


    public Long getFolderId() {
        return folderId;
    }

    public void setFolderId(Long folderId) {
        this.folderId = folderId;
    }

    public Long getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Long createAt) {
        this.createAt = createAt;
    }
}
