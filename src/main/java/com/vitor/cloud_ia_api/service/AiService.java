package com.vitor.cloud_ia_api.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatModel chatModel) {
        this.chatClient = ChatClient.create(chatModel);
    }

    public String analisarDocumento(String conteudo) {
        String prompt = """
                Você é um assistente de organização de arquivos.
                Analise o conteúdo abaixo e responda EXATAMENTE neste formato:
                
                RESUMO: <resumo em até 3 frases>
                TAGS: <tag1>, <tag2>, <tag3>
                
                Conteúdo:
                """ + conteudo;

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}