package com.example.folder_server_google_drive.service;

import com.example.folder_server_google_drive.model.FolderEntity;
import com.example.folder_server_google_drive.repository.FolderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class FolderService {
    @Autowired
    private FolderRepository folderRepository;

    public FolderEntity findById(Long id) {
        return folderRepository.findById(id).orElse(null);
    }
    public List<FolderEntity> findAll() {
        return folderRepository.findAll();
    }

    public List<FolderEntity> findByParentId(Long parentId) {
        return folderRepository.findByParentId(parentId);
    }

    public FolderEntity save(FolderEntity folder) {
        return folderRepository.save(folder);
    }

    public void deleteById(Long id) {
        folderRepository.deleteById(id);
    }

    public Map<String, Object> createNewFolder(Map<String, Object> request) {
        try{
            String name = (String) request.get("name");
            Long parentId = request.get("parentId") != null ? Long.valueOf(request.get("parentId").toString()): null;
            FolderEntity folder = new FolderEntity();
            folder.setName(name);
            folder.setParentId(parentId);
            folder.setId(System.currentTimeMillis());
            folderRepository.save(folder);
            return Map.of("success",true,"folder","build");
        }catch (Exception e){
            return Map.of("Success",false,"error",e.getMessage());
        }
    }

}

