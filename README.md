# Sistema de Lista de Nomes

Projeto Spring Boot com MySQL para:

- inserir nomes no banco
- alterar todos os registros com um nome específico
- deletar todos os registros com um nome específico
- rodar o MySQL com `docker-compose up`
- rodar a aplicação com `docker run`

## Tecnologias

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- MySQL 8
- Docker
- Docker Compose

## Estrutura dos endpoints

### 1. Inserir nome
**POST** `http://localhost:8080/nomes`

Body JSON:

```json
{
  "nome": "Anderson"
}
```

### 2. Listar nomes
**GET** `http://localhost:8080/nomes`

> Endpoint extra para facilitar o teste no Postman.

### 3. Atualizar nome
**PUT** `http://localhost:8080/nomes`

Body JSON:

```json
{
  "nomeAtual": "Anderson",
  "novoNome": "Lucas"
}
```

Se existir mais de um `Anderson`, todos serão alterados para `Lucas`.

### 4. Deletar nome
**DELETE** `http://localhost:8080/nomes?nome=Lucas`

Se existir mais de um `Lucas`, todos serão removidos.

---

## Como executar

### 1) Subir o MySQL
Na pasta do projeto, rode:

```bash
docker-compose up -d
```

### 2) Gerar a imagem da aplicação
Na pasta do projeto, rode:

```bash
docker build -t lista-nomes-app .
```

### 3) Rodar a aplicação com Docker
No Windows com Docker Desktop, rode:

```bash
docker run --name lista-nomes-api -p 8080:8080 \
  -e DB_HOST=host.docker.internal \
  -e DB_PORT=3306 \
  -e DB_NAME=nomesdb \
  -e DB_USERNAME=appuser \
  -e DB_PASSWORD=apppass \
  lista-nomes-app
```

### Comando equivalente em uma linha

```bash
docker run --name lista-nomes-api -p 8080:8080 -e DB_HOST=host.docker.internal -e DB_PORT=3306 -e DB_NAME=nomesdb -e DB_USERNAME=appuser -e DB_PASSWORD=apppass lista-nomes-app
```

---

## Testando no Postman

### Inserir
**POST** `http://localhost:8080/nomes`

```json
{
  "nome": "João"
}
```

Repita enviando também:

```json
{
  "nome": "João"
}
```

```json
{
  "nome": "Maria"
}
```

### Listar
**GET** `http://localhost:8080/nomes`

### Atualizar todos os nomes iguais
**PUT** `http://localhost:8080/nomes`

```json
{
  "nomeAtual": "João",
  "novoNome": "José"
}
```

### Deletar todos os nomes iguais
**DELETE** `http://localhost:8080/nomes?nome=José`

---

## Respostas esperadas

### Atualização

```json
{
  "mensagem": "Nomes atualizados com sucesso.",
  "quantidadeAfetada": 2
}
```

### Exclusão

```json
{
  "mensagem": "Nomes deletados com sucesso.",
  "quantidadeAfetada": 2
}
```

---

## Como subir no GitHub

Depois de testar tudo funcionando:

```bash
git init
git add .
git commit -m "Projeto lista de nomes com Spring Boot, MySQL e Docker"
git branch -M main
git remote add origin SEU_LINK_DO_GITHUB
git push -u origin main
```

---

## Observação

O banco MySQL sobe pelo `docker-compose up`.
A aplicação Spring Boot roda separadamente pelo `docker run`, exatamente como o exercício pede.
