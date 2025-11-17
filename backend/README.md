# JoinGreen API – Backend

API REST para o projeto **JoinGreen**, responsável por gerenciar:

- cadastro de usuários residenciais;
- cadastro e gerenciamento de solicitações de coleta de materiais recicláveis;
- fluxo de trabalho para coletores (aceitar, coletar, finalizar e registrar feedback);
- autenticação e autorização com **JWT** e perfis **RESIDENCIAL** e **COLETOR**.

Contexto principal: aplicação utilizada por moradores para solicitar coletas de materiais recicláveis e por coletores para gerenciar suas rotas e coletas.

---

## Tecnologias utilizadas

- **Java 17**
- **Spring Boot 3**
  - `spring-boot-starter-web`
  - `spring-boot-starter-data-jpa`
  - `spring-boot-starter-security`
  - `spring-boot-starter-validation`
- **Spring Security + JWT** (`jjwt`)
- **Springdoc OpenAPI** (Swagger UI)
- **Banco de dados**
  - PostgreSQL (dev/prod)
  - (Opcional: H2 para testes locais)
- **Maven** como gerenciador de dependências
- **Hibernate/JPA** para mapeamento ORM

---

## Como executar localmente

### Pré-requisitos

- Java 17 instalado (`java -version`)
- Maven 3+ (`mvn -version`)
- PostgreSQL instalado e em execução (ou outro banco compatível, se ajustar as configs)
- Git (se for clonar o repositório)

### 1. Clonar o repositório

git clone https://github.com/leonardosantos-hdsd/joingreen.git
cd joingreen-api/backend

### 2. Criar o banco de dados (PostgreSQL)

No psql (ou outro cliente SQL):

```sql
CREATE DATABASE joingreen_dev;
CREATE USER joingreen WITH PASSWORD 'SENHA_FORTE_AQUI';
GRANT ALL PRIVILEGES ON DATABASE joingreen_dev TO joingreen;
```

Importante: no application-dev.yml usaremos usuário joingreen, mas não colocamos a senha real no README. Ajuste conforme seu ambiente.

### 3. Configurar o profile dev

Crie/edite o arquivo src/main/resources/application-dev.yml (exemplo):

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/joingreen_dev
    username: joingreen
    password: SENHA_FORTE_AQUI
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true

server:
  port: 8081
```

E no src/main/resources/application.yml (configuração base):

```yaml
spring:
  application:
    name: joingreen-api

  # demais perfis (prod, etc.) podem sobrescrever datasource aqui

server:
  servlet:
    context-path: /api
```

Resultado:

Ambiente dev responde em: http://localhost:8081/api

Em produção, recomendável usar porta 8080 com o mesmo context-path /api.

### 4. Rodar a aplicação (dev)

Na pasta backend:

```bash
mvn clean compile
mvn spring-boot:run -Dspring-boot.run.profiles=dev

```

Se tudo estiver correto, você verá no log algo como:

criação/atualização das tabelas (usuarios, enderecos, solicitacoes_coleta, itens_coleta);

execução do DataLoader criando coletores de teste (somente na primeira execução).

Swagger / Documentação da API

Com a aplicação rodando em dev, acesse:

Swagger UI:
http://localhost:8081/api/swagger-ui/index.html

Lá você pode:

visualizar todas as rotas;

testar requisições (enviando o token JWT no botão “Authorize”).

Perfis e autenticação

A API usa Spring Security + JWT.

Perfis de usuário

RESIDENCIAL → moradores que criam solicitações de coleta.

COLETOR → coletores que aceitam, executam e finalizam coletas.

Internamente, as roles são:

Perfil.RESIDENCIAL → ROLE_RESIDENCIAL

Perfil.COLETOR → ROLE_COLETOR

Fluxo de autenticação

Usuário residencial se cadastra em POST /api/usuarios.

Faz login em POST /api/login com:

```json
{
  "nomeDeUsuario": "algumusuario",
  "senha": "senhagrande123"
}
```

A API retorna:

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "id": 1,
  "nomeDeUsuario": "algumusuario",
  "perfil": "RESIDENCIAL"
}
```

Nas próximas chamadas, o front envia:

```http
Authorization: Bearer <token>

```

JWT é stateless: “logout” apenas remove o token no frontend.

Endpoints principais

Obs.: todos os caminhos abaixo assumem o context-path /api.
Ex.: POST /login = POST http://localhost:8081/api/login no ambiente dev.

Autenticação

Método Path Descrição Perfil requerido
POST /login Autenticação e emissão de JWT Público
POST /logout Logout lógico (front descarta JWT) Autenticado
Usuários
Método Path Descrição Perfil requerido
POST /usuarios Cria usuário residencial com endereço Público

Senha mínima de 10 caracteres (validada no backend).

Coletas – fluxo RESIDENCIAL
Método Path Descrição Perfil requerido
POST /coletas Cria nova solicitação de coleta RESIDENCIAL
GET /coletas/minhas Lista todas as solicitações do usuário logado RESIDENCIAL
PUT /coletas/minhas Atualiza solicitação (apenas status AGUARDANDO) RESIDENCIAL
PATCH /coletas/{id}/cancelar Cancela solicitação (status passa para CANCELADO) RESIDENCIAL
Coletas – fluxo COLETOR
Método Path Descrição Perfil requerido
GET /coletas/disponiveis Lista solicitações disponíveis (status AGUARDANDO, sem coletor) COLETOR
GET /coletas/minhas-coletas Lista coletas atribuídas ao coletor logado COLETOR
PATCH /coletas/{id}/aceitar Coletor aceita uma solicitação (status → COLETADO) COLETOR
PATCH /coletas/{id}/finalizar Finaliza coleta (valida quantidades e estado dos materiais) COLETOR
PATCH /coletas/{id}/feedback Registra ou atualiza feedback da coleta COLETOR
Usuários de teste (coletores seeds)

Ao subir a aplicação com o DataLoader, se não houver coletores no banco, são criados automaticamente:

Perfil Usuário Senha Observação
COLETOR coletor1 Coletor@123 Criado via DataLoader
COLETOR coletor2 Coletor@123 Criado via DataLoader
COLETOR coletor3 Coletor@123 Criado via DataLoader

Fluxo típico de teste:

Crie um usuário residencial via POST /api/usuarios.

Faça login como residencial (/api/login) e crie uma solicitação (POST /api/coletas).

Faça login como coletor1 e:

consulte /api/coletas/disponiveis;

aceite a coleta (PATCH /api/coletas/{id}/aceitar);

finalize (PATCH /api/coletas/{id}/finalizar);

adicione feedback (PATCH /api/coletas/{id}/feedback).

Configuração de CORS

A classe WebConfig habilita CORS para:

http://localhost:5173 (frontend React com Vite)

(pode ser estendido para a URL de produção do front)

Métodos liberados:

GET, POST, PUT, PATCH, DELETE, OPTIONS

Headers liberados:

Content-Type

Authorization

Tratamento de erros

A API possui:

Exceções de domínio:

BusinessException → erros de regra de negócio (HTTP 400)

NotFoundException → recurso não encontrado (HTTP 404)

GlobalExceptionHandler com @ControllerAdvice:

mapeia 400 / 401 / 403 / 404 / 500

trata erros de validação (MethodArgumentNotValidException) retornando fieldErrors por campo

Formato base de erro (ErrorResponse):

```json
{
  "timestamp": "2025-11-17T10:15:30",
  "status": 400,
  "error": "Bad Request",
  "message": "Senha deve ter pelo menos 10 caracteres.",
  "path": "/api/usuarios",
  "fieldErrors": {
    "senha": "must be at least 10 characters"
  }
}
```
