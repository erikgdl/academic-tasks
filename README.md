# Tarefas API

API REST para organizar disciplinas e tarefas academicas, com persistencia em PostgreSQL e documentacao OpenAPI via Swagger UI.

## Stack

- Java 21
- Spring Boot 4.0.6
- Spring Web MVC + Spring Data JPA (Hibernate)
- PostgreSQL
- Lombok
- Springdoc OpenAPI

## Funcionalidades

- Cadastro e listagem de disciplinas
- Cadastro e listagem de tarefas vinculadas a disciplinas
- Validacao de entrada com Bean Validation
- Tratamento centralizado de erros (404)

## Requisitos

- Java 21+
- Maven 3.9+
- PostgreSQL 13+

## Configuracao

Variaveis de ambiente utilizadas:

- `DATABASE_USERNAME`
- `DATABASE_PASSWORD`

Conexao padrao (ver `src/main/resources/application.yaml`):

- `jdbc:postgresql://localhost:5432/tarefa-academica`

## Como rodar

```bash
mvn spring-boot:run
```

Aplicacao disponivel em:

- `http://localhost:8080`

## Build

```bash
mvn clean package
```

## Testes

```bash
mvn test
```

## Documentacao da API

Swagger UI:

- `http://localhost:8080/swagger-ui/index.html`

OpenAPI JSON:

- `http://localhost:8080/v3/api-docs`

## Endpoints

### Disciplinas

- `GET /v1/disciplina` lista todas as disciplinas
- `POST /v1/disciplina` cria uma disciplina

Body exemplo:

```json
{
  "nome": "Banco de Dados",
  "nomeProfessor": "Ana Souza"
}
```

### Tarefas

- `GET /v1/tarefa` lista todas as tarefas
- `POST /v1/tarefa` cria uma tarefa

Body exemplo:

```json
{
  "disciplinaId": "00000000-0000-0000-0000-000000000000",
  "titulo": "Lista 01",
  "descricao": "Exercicios de SQL",
  "dataEntrega": "2026-06-30"
}
```

## Modelos

- Disciplina
  - `id` (UUID)
  - `nome` (String)
  - `nomeProfessor` (String)
- Tarefa
  - `id` (UUID)
  - `titulo` (String)
  - `descricao` (String)
  - `dataEntrega` (LocalDate)
  - `status` (Enum: `PENDENTE`, `EM_ANDAMENTO`, `CONCLUIDO`)
  - `disciplina` (Disciplina)

## Erros

Quando uma disciplina nao e encontrada (ex.: ao criar tarefa):

```json
{
  "message": "Id disciplina errado",
  "status": 404
}
```

## Estrutura do projeto

```
src/main/java/br/com/erikdev/tarefas
├── controller
├── service
├── database
│   ├── model
│   └── repository
├── dto
├── enums
├── exception
└── handler
```
