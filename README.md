# Sistema de Eventos — API REST (JPA + Spring Boot)

Trabalho de POO — Avaliação Unificada para Projetos JPA + REST.

API REST para gerenciamento de **Eventos**, **Locais** e **Participantes**, desenvolvida com Spring Boot, Spring Data JPA e MySQL, documentada com Swagger/OpenAPI.

## 📦 Modelagem

- **Local**: `nome`, `endereco`, `cidade`, `capacidade` — pode sediar vários eventos.
- **Evento**: `nome`, `dataEvento`, `descricao`, `local` (N:1) — possui vários participantes.
- **Participante**: `nome`, `email`, `telefone`, `evento` (N:1).

**Relação de composição:** um *Evento* ocorre em um *Local* (`@ManyToOne`) e **possui** seus *Participantes* (`@OneToMany` com `cascade = ALL` e `orphanRemoval = true`) — ou seja, um participante não existe sem o evento ao qual pertence; ao excluir um evento, seus participantes são excluídos junto.

```
Local (1) ───── (N) Evento (1) ───── (N) Participante
```

## 🏗️ Arquitetura

Código organizado em camadas:

```
src/main/java/com/example/eventos
├── controller   → endpoints REST
├── service      → regras de negócio
├── repository   → acesso a dados (Spring Data JPA)
├── model        → entidades JPA
├── exception    → tratamento global de erros
└── config       → configuração do Swagger/OpenAPI
```

## ⚙️ Tecnologias

- Java 17
- Spring Boot 3.2.5 (Web, Data JPA, Validation)
- MySQL 8
- Springdoc OpenAPI (Swagger UI)
- Lombok
- Maven

## ▶️ Como executar

### 1. Suba o banco MySQL

Com Docker (recomendado):

```bash
docker compose up -d
```

Ou use um MySQL já instalado localmente, criando o banco `eventos_db` (o `application.properties` já cria automaticamente com `createDatabaseIfNotExist=true`).

Ajuste usuário/senha em `src/main/resources/application.properties` se necessário:

```properties
spring.datasource.username=root
spring.datasource.password=root
```

### 2. Rode a aplicação

Com o Maven instalado:

```bash
mvn spring-boot:run
```

Ou importe o projeto como **Maven Project** na sua IDE (IntelliJ, Eclipse, VS Code) e execute a classe `EventosApplication`.

A API sobe em `http://localhost:8080`.

### 3. Acesse o Swagger

```
http://localhost:8080/swagger-ui.html
```

Lá você visualiza e testa todos os endpoints diretamente pelo navegador.

## 📑 Endpoints

### Locais — `/api/locais`
| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/locais` | Lista todos os locais |
| GET | `/api/locais/{id}` | Busca um local por id |
| POST | `/api/locais` | Cadastra um local |
| PUT | `/api/locais/{id}` | Atualiza um local |
| DELETE | `/api/locais/{id}` | Remove um local |

### Eventos — `/api/eventos`
| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/eventos` | Lista todos os eventos |
| GET | `/api/eventos/{id}` | Busca um evento por id |
| POST | `/api/eventos` | Cadastra um evento |
| PUT | `/api/eventos/{id}` | Atualiza um evento |
| DELETE | `/api/eventos/{id}` | Remove um evento (e seus participantes) |
| GET | `/api/eventos/{id}/participantes` | Lista os participantes de um evento |

### Participantes — `/api/participantes`
| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/api/participantes` | Lista todos os participantes |
| GET | `/api/participantes/{id}` | Busca um participante por id |
| POST | `/api/participantes` | Inscreve um participante em um evento |
| PUT | `/api/participantes/{id}` | Atualiza um participante |
| DELETE | `/api/participantes/{id}` | Remove um participante |

## 🧪 Exemplos de uso (curl)

**1. Criar um Local:**
```bash
curl -X POST http://localhost:8080/api/locais \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Centro de Convenções",
    "endereco": "Av. Principal, 1000",
    "cidade": "São Paulo",
    "capacidade": 500
  }'
```

**2. Criar um Evento (usando o id do local criado, ex: 1):**
```bash
curl -X POST http://localhost:8080/api/eventos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Semana de Tecnologia",
    "dataEvento": "2026-08-15T19:00:00",
    "descricao": "Evento sobre inovação e tecnologia",
    "local": { "id": 1 }
  }'
```

**3. Inscrever um Participante (usando o id do evento criado, ex: 1):**
```bash
curl -X POST http://localhost:8080/api/participantes \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Maria Silva",
    "email": "maria.silva@email.com",
    "telefone": "11999998888",
    "evento": { "id": 1 }
  }'
```

**4. Listar participantes de um evento:**
```bash
curl http://localhost:8080/api/eventos/1/participantes
```

## ✅ Checklist de avaliação atendido

- [x] `pom.xml` com Web, JPA, MySQL Driver e Swagger
- [x] `application.properties` com URL, usuário, senha, driver, dialect e `ddl-auto`
- [x] Entidades com no mínimo 3 atributos e anotações JPA corretas
- [x] Relacionamento de composição entre as entidades
- [x] CRUD completo (POST, GET, PUT, DELETE) para as 3 entidades
- [x] Endpoints REST seguindo boas práticas (`/api/eventos`, `/api/locais`, `/api/participantes`)
- [x] Swagger configurado e documentando todos os endpoints
- [x] Separação em camadas (controller, service, repository, model)
- [x] Tratamento global de exceções (sem stack traces expostos)
