package com.example.folder_server_google_drive.controller;

import com.example.folder_server_google_drive.model.FolderEntity;
import com.example.folder_server_google_drive.service.FolderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/folders")
public class FolderController {

    @Autowired
    private FolderService folderService;

    @GetMapping
    public ResponseEntity<List<FolderEntity>> getAllFolders() {
        List<FolderEntity> allFolders = folderService.findAll();
        return ResponseEntity.ok(allFolders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FolderEntity> getFolderbyId(@PathVariable Long folderId) {
        FolderEntity folder = folderService.findById(folderId);
        return ResponseEntity.ok(folder);
    }

}
