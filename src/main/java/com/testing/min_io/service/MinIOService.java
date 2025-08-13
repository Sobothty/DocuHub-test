package com.testing.min_io.service;

import com.testing.min_io.dto.MinIOResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;

public interface MinIOService {

    MinIOResponse uploadFile(MultipartFile file);
    String getFileUrl(String fileName);
    void deleteFile(String fileName);

}
