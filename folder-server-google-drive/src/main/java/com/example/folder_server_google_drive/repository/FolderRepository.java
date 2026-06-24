package com.example.folder_server_google_drive.repository;

import com.example.folder_server_google_drive.model.FolderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FolderRepository extends JpaRepository<FolderEntity,Long> {
    List<FolderEntity> findByParentId(Long parentId);
}
