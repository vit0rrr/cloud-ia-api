# Cloud IA API 

API REST para organização inteligente de documentos usando IA.

## Tecnologias
- Java 21 + Spring Boot 3.3
- AWS S3 (armazenamento de arquivos)
- AWS Bedrock + Claude (análise com IA)
- PostgreSQL (banco de dados)
- Lombok

## Funcionalidades
- Upload de documentos para o S3
- Análise automática de conteúdo com Claude
- Geração de resumo e tags via IA
- Listagem de documentos processados

## Endpoints
| Método | Rota | Descrição |
|--------|------|-----------|
| POST | /api/documentos/upload | Envia arquivo para S3 e analisa com IA |
| POST | /api/documentos/processar | Processa texto puro |
| GET | /api/documentos | Lista todos os documentos |
| GET | /status | Status da API |

## Como rodar
1. Configure as variáveis de ambiente:
\```
AWS_ACCESS_KEY=...
AWS_SECRET_KEY=...
DB_USERNAME=...
DB_PASSWORD=...
AWS_S3_BUCKET=...
\```
2. Copie `application.properties.example` para `application.properties`
3. Rode com `./mvnw spring-boot:run`