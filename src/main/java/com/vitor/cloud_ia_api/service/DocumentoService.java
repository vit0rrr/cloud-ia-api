package com.vitor.cloud_ia_api.service;

import com.vitor.cloud_ia_api.model.Documento;
import com.vitor.cloud_ia_api.repository.DocumentoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DocumentoService {

    private final DocumentoRepository repository;
    private final AiService aiService;
    private final S3Service s3Service;

    public DocumentoService(DocumentoRepository repository,
                            AiService aiService,
                            S3Service s3Service) {
        this.repository = repository;
        this.aiService = aiService;
        this.s3Service = s3Service;
    }

    @Transactional
    public Documento processarDocumento(String nome, String conteudo) {
        Documento doc = new Documento();
        doc.setNomeOriginal(nome);

        String respostaIa = aiService.analisarDocumento(conteudo);
        doc.setResumoIa(extrairResumo(respostaIa));
        doc.setTags(extrairTags(respostaIa));

        return repository.save(doc);
    }

    // Novo método para processar upload de arquivo, extrair conteúdo e mandar pra IA
    @Transactional
    public Documento processarUpload(String nome, MultipartFile arquivo) throws IOException {
        // Passo 1 — Envia o arquivo pro S3 e pega a chave
        String chaveS3 = s3Service.uploadArquivo(arquivo);

        // Passo 2 — Lê o conteúdo do arquivo para mandar pro Claude
        String conteudo = new String(arquivo.getBytes());

        // Passo 3 — Monta o documento
        Documento doc = new Documento();
        doc.setNomeOriginal(nome);
        doc.setChaveS3(chaveS3);

        // Passo 4 — Claude analisa e gera resumo + tags
        String respostaIa = aiService.analisarDocumento(conteudo);
        doc.setResumoIa(extrairResumo(respostaIa));
        doc.setTags(extrairTags(respostaIa));

        // Passo 5 — Salva tudo no banco
        return repository.save(doc);
    }


    // Método para extrair o resumo da resposta da IA, considerando que ele está no formato "RESUMO: resumo em até 3 frases"
    private String extrairResumo(String resposta) {
        return Arrays.stream(resposta.split("\n"))
                .filter(linha -> linha.startsWith("RESUMO:"))
                .map(linha -> linha.replace("RESUMO:", "").trim())
                .findFirst()
                .orElse(resposta);
    }


    // Método para extrair as tags da resposta da IA, considerando que elas estão no formato "TAGS: tag1, tag2, tag3"
    private List<String> extrairTags(String resposta) {
    return Arrays.stream(resposta.split("\n"))
            .filter(linha -> linha.startsWith("TAGS:"))
            .map(linha -> linha.replace("TAGS:", "").trim())
            .flatMap(linha -> Arrays.stream(linha.split(",")))
            .map(String::trim)
            .filter(tag -> !tag.isBlank())
            .collect(Collectors.toList());
}
}