package com.vitor.cloud_ia_api.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.UUID;

@Service
// Serviço para lidar com operações de S3, como upload de arquivos
public class S3Service {

    private final S3Client s3Client;

    // O nome do bucket pode ser configurado no application.properties
    @Value("${aws.s3.bucket}")
    private String bucket;

    public S3Service(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    // Método para upload de arquivo para o S3
    public String uploadArquivo(MultipartFile arquivo) throws IOException {
        // Gerar uma chave única para o arquivo EX: "uuid_relatorio.pdf"
        String chave = UUID.randomUUID() + "_" + arquivo.getOriginalFilename();

        s3Client.putObject(
            PutObjectRequest.builder()
                .bucket(bucket)
                .key(chave)
                .contentType(arquivo.getContentType())
                .build(),
            RequestBody.fromBytes(arquivo.getBytes())
        );

        return chave;
    }
}
