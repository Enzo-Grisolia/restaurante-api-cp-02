# Restaurante API - Checkpoint 2

API RESTful para gerenciamento de pratos e bebidas de um restaurante, desenvolvida com Spring Boot e MySQL.

## Tecnologias Utilizadas

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- MySQL 8.0
- Springdoc OpenAPI (Swagger)
- Docker

## Pré-requisitos

- Java 17+
- Maven
- Docker e Docker Compose

## Como Rodar a Aplicação

### 1. Subir o banco de dados com Docker

Na raiz do projeto, execute:

```bash
docker-compose up -d
```

Isso irá subir um container MySQL na porta **3306** com:
- **Database:** `restaurante_db`
- **Usuário:** `root`
- **Senha:** `root`

Alternativamente, utilize o comando Docker direto:

```bash
docker run -d \
  --name restaurante-mysql \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=restaurante_db \
  -p 3306:3306 \
  mysql:8.0
```

### 2. Rodar a aplicação

```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em: **http://localhost:8080**

### 3. Acessar o Swagger

Acesse a documentação interativa da API em:

**http://localhost:8080**

## Endpoints

### Pratos

| Método | Rota            | Descrição              |
|--------|-----------------|------------------------|
| GET    | /pratos         | Listar todos os pratos |
| GET    | /pratos/{id}    | Buscar prato por ID    |
| POST   | /pratos         | Criar novo prato       |
| PUT    | /pratos/{id}    | Atualizar prato        |
| DELETE | /pratos/{id}    | Deletar prato          |

### Bebidas

| Método | Rota            | Descrição               |
|--------|-----------------|-------------------------|
| GET    | /bebidas        | Listar todas as bebidas |
| GET    | /bebidas/{id}   | Buscar bebida por ID    |
| POST   | /bebidas        | Criar nova bebida       |
| PUT    | /bebidas/{id}   | Atualizar bebida        |
| DELETE | /bebidas/{id}   | Deletar bebida          |

## Exemplos de Request Body

### Criar Prato (POST /pratos)
```json
{
  "nome": "Pizza de Calabresa",
  "preco": 45.90,
  "categoria": "Pizza",
  "descricao": "Pizza com molho de tomate, calabresa e cebola",
  "disponivel": true
}
```

### Criar Bebida (POST /bebidas)
```json
{
  "nome": "Coca-Cola",
  "preco": 7.50,
  "tipo": "Refrigerante",
  "volumeMl": 350,
  "alcoolica": false
}
```
