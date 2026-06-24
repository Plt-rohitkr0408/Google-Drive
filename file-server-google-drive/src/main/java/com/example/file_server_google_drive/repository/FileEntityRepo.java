package com.example.file_server_google_drive.repository;

import com.example.file_server_google_drive.model.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileEntityRepo extends JpaRepository<FileEntity,Long> {

    List<FileEntity> findByFolderId(Integer folderId);
}
