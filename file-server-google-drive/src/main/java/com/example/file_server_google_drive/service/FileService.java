package com.example.file_server_google_drive.service;

import com.example.file_server_google_drive.model.FileEntity;
import com.example.file_server_google_drive.repository.FileEntityRepo;
import org.springframework.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class FileService {

    private static final String uploadDir = "upload";

    @Autowired
    private FileEntityRepo fileEntityRepo;

    public List<FileEntity> findAll(){
        return fileEntityRepo.findAll();
    }

    public FileEntity findById(Long id){
        return fileEntityRepo.findById(id).
                orElse(null);
    }

    public void deleteById(Long id){
        fileEntityRepo.deleteById(id);
    }

    public FileEntity uploadFile(String fName ,MultipartFile file, Long folderId1) throws IOException {

        String filename = file.getOriginalFilename() != null ? file.getOriginalFilename() : fName;
        Long size = file.getSize();
        Long folderId =  folderId1  ;
        FileEntity fileEntity = new FileEntity();
        fileEntity.setId(System.currentTimeMillis());
        fileEntity.setFileName(filename);
        fileEntity.setFileSize(size);
        fileEntity.setFolderId(folderId);
        fileEntity.setCreateAt(System.currentTimeMillis());

        // save it to disk
        String uploadDirectory = uploadDir+ File.separator+fileEntity.getId();
        Files.createDirectories(Path.of(uploadDirectory));
        Path path = Paths.get(uploadDirectory,fileEntity.getFileName());
        Files.write(path, file.getBytes());

        fileEntityRepo.save(fileEntity);
        return fileEntity;
    }


    public ResponseEntity<byte[]> downloadFile(Long fileId) throws IOException {
        FileEntity fileEntity = fileEntityRepo.findById(fileId).orElse(null);
        if(fileEntity == null){
            return ResponseEntity.notFound().build();
        }
        Path filePath = Paths.get(uploadDir,fileEntity.getId().toString(),fileEntity.getFileName());
        if(!Files.exists(filePath)){
            return ResponseEntity.notFound().build();
        }
        byte[] fileContent = Files.readAllBytes(filePath);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment: filename=\"" +fileEntity.getFileName()+"\"")
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE )
                .header(HttpHeaders.CONTENT_LENGTH, String.valueOf(fileContent.length))
                .body(fileContent);
    }

}
