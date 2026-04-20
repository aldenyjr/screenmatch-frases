# 🎬 ScreenMatch Frases

API REST desenvolvida em Java com Spring Boot que disponibiliza frases icônicas de filmes e séries de forma aleatória, integrando com um front-end dedicado.

---

## 📋 Sobre o Projeto

O **ScreenMatch Frases** é uma aplicação back-end construída como desafio prático do curso da Alura. A API expõe um endpoint que retorna aleatoriamente uma frase clássica de filme ou série, junto com o título da obra, o personagem que a disse e o pôster correspondente — tudo pronto para ser consumido pelo front-end do projeto.

---

## ✨ Funcionalidades

- Retorno aleatório de frases clássicas de filmes e séries
- Endpoint REST integrado ao front-end ScreenMatch
- Persistência de dados com PostgreSQL
- Estrutura em camadas: Model, Repository, Service, Controller e DTO

---

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 4.0.5**
- **Spring Web**
- **Spring Data JPA**
- **PostgreSQL**
- **Spring DevTools**
- **Maven**

---

## 📡 Endpoint

```
GET http://localhost:8080/series/frases
```

### Exemplo de Resposta

```json
{
  "titulo": "Breaking Bad",
  "frase": "Eu não estou em perigo, eu sou o perigo.",
  "personagem": "Walter White",
  "poster": "https://url-do-poster.jpg"
}
```

---

## ⚙️ Como Executar

### Pré-requisitos

- Java 21+
- Maven
- PostgreSQL rodando localmente

### Passo a passo

1. Clone o repositório:
```bash
git clone https://github.com/aldenyjr/screenmatch-frases.git
cd screenmatch-frases
```

2. Configure o banco de dados no arquivo `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/screenmatch_frases
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

3. Execute a aplicação:
```bash
./mvnw spring-boot:run
```

4. Acesse o endpoint:
```
GET http://localhost:8080/series/frases
```

---

## 🗂️ Estrutura do Projeto

```
src/
└── main/
    └── java/
        └── com/github/aldenyjr/screenmatchfrases/
            ├── model/        # Entidades JPA
            ├── repository/   # Interfaces de acesso ao banco
            ├── service/      # Regras de negócio
            ├── controller/   # Endpoints REST
            └── dto/          # Objetos de transferência de dados
```

---

## 📚 Aprendizados

Este projeto consolidou os seguintes conhecimentos:

- Criação de APIs REST com Spring Boot
- Modelagem de entidades e mapeamento com JPA/Hibernate
- Uso de DTOs para padronizar respostas
- Integração entre back-end e front-end via HTTP
- Configuração e uso do PostgreSQL como banco de dados relacional

---

## 🤝 Contribuições

Feedbacks e sugestões são muito bem-vindos! Sinta-se à vontade para abrir uma issue ou enviar um pull request.

---

## 👨‍💻 Autor

Feito por [aldenyjr](https://github.com/aldenyjr) durante o curso de Java da Alura.
