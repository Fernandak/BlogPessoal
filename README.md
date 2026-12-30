# Blog Pessoal

## Como startar

Pre-requisitos: Java 25 e MySQL rodando.

```bash
git clone https://github.com/Fernandak/BlogPessoal.git
cd BlogPessoal
export BLOG_DB_USERNAME=seu_usuario
export BLOG_DB_PASSWORD=sua_senha
bash ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

A API sobe em http://localhost:8080 e o Swagger em
http://localhost:8080/swagger-ui.html. Para o front, veja
https://github.com/Fernandak/FrontBlogPessoal.


API de blog pessoal: postagens, temas e usuarios com autenticacao
HTTP Basic e senhas em BCrypt.

## Stack

- Java 25
- Spring Boot 4.2 (WebMVC, Data JPA, Security, Validation)
- springdoc-openapi 3 (Swagger UI em `/swagger-ui.html`)
- MySQL no perfil `dev`, PostgreSQL no perfil `prod`, H2 nos testes

## Como rodar

```bash
export BLOG_DB_USERNAME=seu_usuario
export BLOG_DB_PASSWORD=sua_senha
bash ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Credenciais vem somente do ambiente, sem valor padrao no codigo.

## Testes

```bash
bash ./mvnw -B test
```

