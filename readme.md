# COOPERFILME - Script Approval System

Sistema backend para gerenciamento de scripts com fluxo de aprovação, usando Spring Boot, JWT e validação por roles.

## Sumário

* [Tecnologias](#tecnologias)
* [Descrição](#descrição)
* [Endpoints](#endpoints)
* [Fluxo de Status](#fluxo-de-status)
* [Roles e Permissões](#roles-e-permissões)
* [Testes](#testes)
* [Como Rodar](#como-rodar)

---

## Tecnologias

* Java 17
* Spring Boot 3
* Spring Security com JWT
* SQL
* Lombok
* JUnit + Mockito

---

## Descrição

O sistema permite que clientes submetam scripts e que usuários internos (Analistas, Revisores e Aprovadores) interajam com eles de acordo com suas permissões. O backend garante que o fluxo de status siga regras pré-definidas e registra votos para aprovação.

---

## Endpoints

| Método | URL                             | Permissão                    | Descrição                                |
| ------ | ------------------------------- | ---------------------------- | ---------------------------------------- |
| POST   | `/scripts/submit`               | Nenhuma                      | Submete um script                        |
| PUT    | `/scripts/{id}/status`          | ANALISTA / REVISOR           | Atualiza status do script                |
| PUT    | `/scripts/{id}/vote`            | APROVADOR                    | Vota no script                           |
| GET    | `/scripts`                      | Qualquer usuário autenticado | Lista todos os scripts                   |
| GET    | `/scripts/client?email={email}` | Nenhuma                      | Consulta scripts enviados por um cliente |

---

## Fluxo de Status

```text
AGUARDANDO_ANALISE -> EM_ANALISE (Analista)
EM_ANALISE -> AGUARDANDO_REVISAO | RECUSADO (Analista)
AGUARDANDO_REVISAO -> EM_REVISAO (Revisor)
EM_REVISAO -> AGUARDANDO_APROVACAO (Revisor)
AGUARDANDO_APROVACAO / EM_APROVACAO -> votação (Aprovador)
APROVADO / RECUSADO -> finalizado
```

---

## Roles e Permissões

* **ANALISTA**: altera status de análise.
* **REVISOR**: revisa scripts e altera status de revisão.
* **APROVADOR**: vota nos scripts.
* **Cliente**: consulta status dos scripts enviados.

---

## Testes

O projeto possui testes unitários usando **Mockito** e MockMvc:

* `ScriptControllerTest` → testa endpoints simulando roles e JWT fake.
* `ScriptUseCaseImplTest` → testa regras de negócio do use case.
* `ScriptValidateImplTest` → valida transições de status e client user.
* `ScriptServiceImplTest` → testa CRUD e buscas sem acessar banco real.

Para rodar os testes:

```bash
./mvnw clean test
```

---

## Como Rodar

1. Configurar banco em `application.properties`
2. Rodar docker compose : docker compose up -d
3. URL de conexão : jdbc:mysql://localhost:3306/mydb .
4. senha : 123
5. usuario : admin


3. Build e rodar:

```bash
./mvnw clean install
./mvnw spring-boot:run
```

4. Testar endpoints via Postman ou Curl.

---


## Observações

* Todos os usuários e clients já estão cadastrados no banco ao rodar projeto no arquivo data.sql
* Fluxo de status validado pelo `ScriptValidateImpl`.
* Vote somente permitido se o script não estiver finalizado.
* Mensagens de erro amigáveis retornam JSON:

```json
{
  "error": "Only Approvers can vote"
}
```
* exemplo de criação :
```json
{
  "content":"teste novo script1",
  "clientUser": "joao@teste.com",
  "justification":"teste1"
}
```
* exemplo de login : 
```json
{
  "email": "aprovador1@cooperfilme.com",
  "password": "123"
}
```

* exemplo de update : 

```json
{
  "newStatus":"EM_APROVACAO",
  "justification":"teste"
}
```

* exemplo de votação :

```json
{
  "approved": false
}
```
