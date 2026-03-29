# Tarifário 360 - API Backend (Spring Boot + MongoDB)

## 🚀 Visão Geral

Este projeto oferece um backend Spring Boot para o Tarifário 360, com persistência MongoDB e lógica de negócios focada em controle de estoque FEFO e sazonalidade tarifária.

- Java 21 (LTS)
- Spring Boot 3.4.11
- MongoDB (a ser configurado via `spring.data.mongodb.uri`)
- Lombok para reduzir boilerplate
- Validação com Spring Validation
- CORS global habilitado para `http://localhost:4200`

## 🧩 Estrutura do Projeto

- `com.tarifario360.api.model`:
  - `ConfiguracaoGeral`, `CategoriaQuarto`, `Produto`, `Produto.Lote`
- `com.tarifario360.api.repository`:
  - `ConfiguracaoGeralRepository`, `CategoriaQuartoRepository`, `ProdutoRepository`
- `com.tarifario360.api.service`:
  - `TarifaService` (sazonalidade) e `EstoqueService` (FEFO)
- `com.tarifario360.api.controller`:
  - `ConfiguracaoGeralController`, `CategoriaQuartoController`, `ProdutoController`
- `com.tarifario360.api.dto`:
  - `ProdutoDTO`
- `com.tarifario360.api.exception`:
  - Exceções customizadas de negócio e `GlobalExceptionHandler`
- `com.tarifario360.api.config`:
  - Configuração CORS global (`WebConfig`)

## ▶️ Requisitos

- JDK 21
- Maven (wrapper incluso: `mvnw.cmd`)
- MongoDB disponível em `mongodb://localhost:27017`

## 🛠️ Execução Local

```powershell
# 1. Inicie MongoDB (local ou via Docker)
# docker run --name mongodb -p 27017:27017 -d mongo:latest

cd c:\Users\LENOVO\tarifario-api

# 2. Build e testes
.\mvnw.cmd clean test -DforkCount=0

# 3. Executar aplicação
.\mvnw.cmd spring-boot:run
```

## 🌐 APIs Expostas

### Configuração Geral
- `GET /api/configuracao`
- `GET /api/configuracao/{id}`
- `POST /api/configuracao`
- `PUT /api/configuracao/{id}`
- `DELETE /api/configuracao/{id}`

### Categoria de Quarto
- `GET /api/categoria-quarto`
- `GET /api/categoria-quarto/{id}`
- `POST /api/categoria-quarto`
- `PUT /api/categoria-quarto/{id}`
- `DELETE /api/categoria-quarto/{id}`

### Produto / Estoque FEFO
- `GET /api/produtos`
- `GET /api/produtos/{id}`
- `POST /api/produtos`
- `PUT /api/produtos/{id}`
- `DELETE /api/produtos/{id}`
- `POST /api/produtos/{id}/consumir?quantidade={n}`

## 📌 Regras de Negócio Implementadas

- `TarifaService` determina se `LocalDate` está em alta temporada a partir da lista de `ConfiguracaoGeral.temporada`.
- `EstoqueService.consumirEstoqueFEFO` consome lotes ordenados por `dataVencimento` até suprir a quantidade solicitada.
- Exceções:
  - `EstoqueInsuficienteException`
  - `RecursoNaoEncontradoException`

## 🧪 Testes

```powershell
.\mvnw.cmd test -DforkCount=0
```

## 💡 Observações

- Caso o MongoDB não estiver rodando, os testes de integração podem falhar com `Connection refused`.
- Não há endpoints ainda para `Promocao`, `Orcamento`, `EscalaConfig`, mas há estrutura para expansão segura.

## 🤝 Contribuição

1. Fazer fork
2. criar branch `feature/<nome>`
3. commitar e abrir PR
4. adicionar testes de unidade e integração

## 📈 Próximas melhorias

- Validação detalhada com `@Valid` e `@NotNull`.
- Autenticação e autorização JWT.
- Testes de contrato (Postman/Insomnia/Newman)
- Pipeline CI com GitHub Actions
