# CRUD Java com JDBC

Projeto desenvolvido em Java com o objetivo de praticar Programação Orientada a Objetos (POO), conexão com banco de dados e operações CRUD utilizando JDBC.

## Tecnologias utilizadas

- Java 21
- JDBC
- PostgreSQL
- Maven
- IntelliJ IDEA

## Funcionalidades

O sistema possui um menu interativo no terminal para gerenciamento de usuários.

- **CREATE:** cadastrar usuários.
- **READ:** listar todos os usuários.
- **READ:** buscar usuário por ID.
- **UPDATE:** alterar e-mail e senha.
- **DELETE:** excluir usuários por ID.

## Estrutura do projeto

```text
src/
 └── main/
     ├── java/
     │   └── org/cadastro/
     │       ├── Main.java
     │       ├── Usuario.java
     │       ├── UsuarioService.java
     │       ├── UsuarioRepository.java
     │       └── Conexao.java
     │
     └── resources/
         └── application.properties
```

## Organização em camadas

- **Main:** responsável pela interação com o usuário e pelo menu do sistema.
- **Usuario:** representa a entidade de usuário.
- **UsuarioService:** responsável por intermediar as operações e aplicar regras de negócio.
- **UsuarioRepository:** responsável pelas operações SQL e comunicação com o banco de dados.
- **Conexao:** responsável por estabelecer a conexão JDBC com o PostgreSQL.

## Banco de dados

O projeto utiliza PostgreSQL como banco de dados e JDBC para realizar a comunicação entre Java e SQL.

As configurações de conexão são armazenadas no arquivo `application.properties`.

## Objetivo

Projeto desenvolvido para consolidar conhecimentos em Java, POO, JDBC, SQL e arquitetura em camadas, servindo como base para estudos futuros com Spring Boot.

## Status do projeto

Implementação do CRUD concluída. Testes de persistência com PostgreSQL ainda pendentes.

## Autor

Eduardo de Oliveira Binoki

Estudante de Análise e Desenvolvimento de Sistemas – Fatec Americana.
