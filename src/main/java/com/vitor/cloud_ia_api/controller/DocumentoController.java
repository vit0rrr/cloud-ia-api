package com.vitor.cloud_ia_api.controller;

import com.vitor.cloud_ia_api.model.Documento;
import com.vitor.cloud_ia_api.repository.DocumentoRepository;
import com.vitor.cloud_ia_api.service.DocumentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/documentos")
public class DocumentoController {

    private final DocumentoService service;
    private final DocumentoRepository repository;

    public DocumentoController(DocumentoService service,
                                DocumentoRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    // Endpoint original — processa texto puro
    @PostMapping("/processar")
    public ResponseEntity<Documento> processar(@RequestBody Map<String, String> body) {
        String nome = body.get("nome");
        String conteudo = body.get("conteudo");

        if (nome == null || nome.isBlank() || conteudo == null || conteudo.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(service.processarDocumento(nome, conteudo));
    }

    // Endpoint novo — recebe arquivo e envia pro S3
    @PostMapping("/upload")
    public ResponseEntity<Documento> upload(
            @RequestParam("arquivo") MultipartFile arquivo,
            @RequestParam("nome") String nome) throws IOException {

        if (arquivo.isEmpty() || nome.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(service.processarUpload(nome, arquivo));
    }

    // Endpoint novo — lista todos os documentos salvos
    @GetMapping
    public ResponseEntity<List<Documento>> listar() {
        return ResponseEntity.ok(repository.findAll());
    }
}