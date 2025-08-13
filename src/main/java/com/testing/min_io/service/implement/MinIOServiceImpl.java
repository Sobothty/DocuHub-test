package com.testing.min_io.service.implement;

import com.testing.min_io.dto.MinIOResponse;
import com.testing.min_io.service.MinIOService;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class MinIOServiceImpl implements MinIOService {

    private final MinioClient minioClient;

    @Value("${minio.bucket-name}")
    private String bucketName;

    @Override
    public MinIOResponse uploadFile(MultipartFile file) {
        try {
            String fileName = generateFileName(file.getOriginalFilename());

            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(fileName)
                    .stream(file.getInputStream(), file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build());

            String uri = String.format("http://localhost:9000/%s/%s", bucketName, fileName);

            return new MinIOResponse(
                    fileName, uri, file.getSize(), LocalDate.now());
        } catch (Exception e) {
            throw new RuntimeException("Error deleting file", e);
        }
    }

    @Override
    public String getFileUrl(String fileName) {
        return "";
    }

    @Override
    public void deleteFile(String fileName) {

    }

    public String generateFileName(String fileName) {
        return UUID.randomUUID().toString() + "_" + fileName;
    }
}

