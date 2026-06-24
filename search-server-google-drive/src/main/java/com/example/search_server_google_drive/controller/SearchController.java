package com.example.search_server_google_drive.controller;

import com.example.search_server_google_drive.client.FileClient;
import com.example.search_server_google_drive.client.FolderClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    @Autowired
    private FileClient fileClient;
    @Autowired
    private FolderClient folderClient;

    @GetMapping
    public Map<String, Object> getAllSearch(@RequestParam String searchText){
        List<Map<String,Object>> allFiles =  fileClient.getAllFiles();
        List<Map<String,Object>> allFolders =  folderClient.getAllFolders();

        List<Map<String,Object>> fileFinalResult = allFiles.stream()
                .filter(f-> f.get("name").toString().toLowerCase().contains(searchText.toLowerCase()))
                .toList();

        List<Map<String,Object>> folderFinalResult = allFolders.stream()
                .filter(f-> f.get("name").toString().toLowerCase().contains(searchText.toLowerCase()))
                .toList();

        Map<String,Object> map = new HashMap<>();
        map.put("files",fileFinalResult);
        map.put("folders",folderFinalResult);
        return map;
    }

    @GetMapping("/files")
    public List<Map<String,Object>> getAllFiles(@RequestParam String searchText){
        List<Map<String,Object>> allFiles =  fileClient.getAllFiles();
        return allFiles.stream()
                .filter(f-> f.get("name").toString().toLowerCase().contains(searchText.toLowerCase()))
                .toList();
    }

    @GetMapping("/folders")
    public List<Map<String,Object>> getAllFolders(@RequestParam String searchText){
        List<Map<String,Object>> allFolders =  folderClient.getAllFolders();
        List<Map<String,Object>> folderFinalResult = allFolders.stream()
                .filter(f-> f.get("name").toString().toLowerCase().contains(searchText.toLowerCase()))
                .toList();

        return folderFinalResult;
    }

}
