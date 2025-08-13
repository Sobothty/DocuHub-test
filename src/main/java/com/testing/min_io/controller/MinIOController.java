package com.testing.min_io.controller;


import com.testing.min_io.service.MinIOService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/file")
public class MinIOController {

    private final MinIOService minIOService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            throw new RuntimeException("please upload file");
        }

        return new ResponseEntity<>(
                Map.of(
                        "message", "Media uploaded successfully",
                        "data", minIOService.uploadFile(file)
                ), HttpStatus.OK
        );
    }
}
