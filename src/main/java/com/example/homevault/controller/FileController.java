package com.example.homevault.controller;


import com.example.homevault.core.globals.PathConstants;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping(PathConstants.FILE)
public class FileController {
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam MultipartFile file) throws IOException {
        String uploadDir = "uploads";
        File directory = new File(uploadDir);
        if (directory.exists()){
            directory.mkdir();
        }
        Path filePath = Paths.get(uploadDir+file.getOriginalFilename());
        Files.write(filePath, file.getBytes());
        return ResponseEntity.ok("File Successfully uploaded"+file.getName());
    }
}
