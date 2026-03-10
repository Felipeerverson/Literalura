# Literalura - Biblioteca de Livros com API

Projeto desenvolvido em **Java 17** com **Spring Boot 3.5.11**, com objetivo de gerenciar livros em uma biblioteca via API REST.  

---

## 📌 Tecnologias utilizadas

- Java 17
- Spring Boot 3.5.11
- Spring Data JPA
- PostgreSQL (banco de dados)
- Maven
- Jackson (para JSON)
- JUnit + Spring Boot Test (testes)

---

## 💾 Configuração do Banco de Dados

Este projeto utiliza **PostgreSQL** como banco de dados. Antes de rodar a aplicação, siga uma das opções abaixo:

### Opção 1: Criar banco local manualmente
1. Instale o PostgreSQL em sua máquina.
2. Crie um banco chamado `literalura`.
3. Crie um usuário, por exemplo:
   ```sql
   CREATE USER felipe WITH PASSWORD 'senha123';
   ALTER ROLE felipe SET client_encoding TO 'utf8';
   ALTER ROLE felipe SET default_transaction_isolation TO 'read committed';
   ALTER ROLE felipe SET timezone TO 'UTC';
   GRANT ALL PRIVILEGES ON DATABASE literalura TO felipe;
