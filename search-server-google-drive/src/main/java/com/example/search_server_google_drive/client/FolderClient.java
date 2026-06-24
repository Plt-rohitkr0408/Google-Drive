package com.example.search_server_google_drive.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@FeignClient(name="folder-server-google-drive" , url = "http://localhost:8082")
public interface FolderClient {

    @GetMapping("/api/folders")
    List<Map<String,Object>> getAllFolders();

    @GetMapping("/api/folders/parent/{parentId}")
    List<Map<String,Object>> getAllFolderByParentId(@PathVariable Long parentId);
}
