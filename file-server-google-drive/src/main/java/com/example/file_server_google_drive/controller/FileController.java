package com.example.file_server_google_drive.controller;

import com.example.file_server_google_drive.model.FileEntity;
import com.example.file_server_google_drive.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/files")
public class FileController {
    @Autowired
    private FileService fileService;

    @GetMapping("/{id}")
    public ResponseEntity<FileEntity> getFilebyid(@PathVariable Long id){
       FileEntity fileEntity = fileService.findById(id);
       if(fileEntity == null){
         return  ResponseEntity.notFound().build();
       }
        return ResponseEntity.ok(fileEntity);
    }

    @GetMapping
    public ResponseEntity<List<FileEntity>> getFileEntities(){
        return ResponseEntity.ok(fileService.findAll());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteFile(@PathVariable Long id){
        fileService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/upload")
    public ResponseEntity<FileEntity>  uploadFile(@RequestParam("filename") String filename,
                                                  @RequestParam("file") MultipartFile file ,@RequestParam("folderId") Long folderId){
       try{
           return ResponseEntity.ok(fileService.uploadFile(filename,file,folderId));
       }catch(Exception e){
           throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage(),e);
       }
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long id){
      try{
          return fileService.downloadFile(id);
      }catch (Exception e){
          throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
      }
    }
}

