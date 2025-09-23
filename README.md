# Sistema Comex - API de Gerenciamento

API RESTful desenvolvida em **Spring Boot** para o sistema Comex. A aplicação implementa um CRUD completo para gerenciamento de Clientes, Produtos, Categorias e Usuários.

## 🎯 Resumo das Tarefas Implementadas

### 1. CRUD de Produtos e Categorias com Validações
- **Implementação**: Foram criados os endpoints REST (`POST`, `GET`, `PUT`, `DELETE`, `PATCH`) para o gerenciamento completo de `Produto` e `Categoria`.
- **Soft Delete**: A exclusão de registros é feita de forma lógica (`ativo = false`), preservando o histórico de dados.

### 2. Persistência de Dados com Spring Data JPA
- **Implementação**: Foram criadas as interfaces `CategoriaRepository` e `ProdutoRepository` estendendo `JpaRepository`.

### 3. Autenticação e Segurança com JWT
- **Implementação**: A entidade `Usuario` foi criada para armazenar credenciais e associada ao `Cliente` através de um relacionamento `@OneToOne`.

### 4. Simplificação de Código e Princípio da Responsabilidade Única (SRP)
- **Implementação**: As classes `ProdutoService` e `CategoriaService` foram refatoradas.
- **Padrão Mapper**: A conversão entre Entidades e DTOs foi mantida nas classes `Mapper`, isolando essa responsabilidade e seguindo o padrão estabelecido.

## 🛠️ Tecnologias e Padrões
- **Framework**: Spring Boot
- **Persistência**: Spring Data JPA, Hibernate, PostgreSQL
- **Segurança**: Spring Security (JWT)
- **Migrations**: Flyway
- **Documentação**: Swagger (Springdoc)
- **Testes**: JUnit 5 & Mockito
- **Padrões**: Padrão DTO, Padrão Mapper, Soft Delete, Auditoria JPA

## 🚀 Como Executar
1. **Banco de Dados**: Crie um banco PostgreSQL chamado `comex` e configure o usuário e senha no arquivo `application.properties`.
2. **Executar a Aplicação**:
   ```bash
   mvn spring-boot:run