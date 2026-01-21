# 🎫 Coupon API - Desafio Técnico

API REST para gerenciamento de cupons de desconto, desenvolvida como parte de um desafio técnico. Este projeto aplica boas práticas de engenharia de software, focando em **Clean Architecture** e desacoplamento.

---

## 🚀 Tecnologias Utilizadas

*   **Java 21**: Versão LTS mais recente.
*   **Spring Boot 3.2.1**: Framework para desenvolvimento web.
*   **H2 Database**: Banco de dados em memória para simplicidade de execução.
*   **Docker & Docker Compose**: Para containerização e fácil distribuição.
*   **Swagger / OpenAPI**: Documentação interativa da API.
*   **JUnit 5 & Mockito**: Testes unitários.
*   **Lombok**: Redução de boilerplate code.

---

## 🛠️ Como Executar o Projeto

Você pode rodar a aplicação de duas formas: usando Docker (recomendado) ou localmente com Maven.

### Opção 1: Via Docker (Recomendado)

Pré-requisitos: Docker e Maven instalados.

1.  **Compile o projeto:**
    ```bash
    mvn clean package
    ```

2.  **Suba o container:**
    ```bash
    docker-compose up --build
    ```

3.  **Acesse a API:**
    *   A aplicação estará rodando em: `http://localhost:8081`

### Opção 2: Localmente (Sem Docker)

Pré-requisitos: Java 21 e Maven instalados.

1.  Execute o comando na raiz do projeto:
    ```bash
    mvn spring-boot:run
    ```

2.  A aplicação rodará na porta padrão 8080 (a menos que configurada diferente no properties).

---

## 📚 Documentação da API (Swagger)

A API possui documentação automática e interativa. Após subir a aplicação, acesse:

👉 **[Swagger UI](http://localhost:8081/swagger-ui.html)** (Se rodando via Docker na porta 8081)
👉 **[Swagger UI](http://localhost:8080/swagger-ui.html)** (Se rodando local na porta 8080)

Endpoints principais:
*   `POST /coupons`: Criar um novo cupom.
*   `GET /coupons/{id}`: Consultar um cupom existente.
*   `DELETE /coupons/{id}`: Invalidar (Soft Delete) um cupom.

---

## 🏗️ Arquitetura e Design Patterns

Este projeto foi desenhado seguindo os princípios da **Clean Architecture**, isolando o domínio da tecnologia.

### Estrutura de Pastas

```
src/main/java/com/desafio/coupon/
├── application/           # Casos de Uso (Regras de Aplicação)
├── domain/                # Entidades e Interfaces de Gateway (Núcleo)
├── infra/                 # Banco de Dados, Mappers e Implementações
└── presentation/          # Controllers e DTOs (API REST)
```

### Decisões Arquiteturais

#### 1. Gateway Pattern (Inversão de Dependência)
Para evitar que o núcleo da aplicação (Domínio e UseCases) dependa de detalhes de infraestrutura (como Spring Data JPA), foi utilizado o padrão Gateway.
*   O **Domínio** define uma interface `CouponGateway`.
*   A **Infraestrutura** implementa essa interface em `CouponRepositoryGateway`.
*   Os **UseCases** interagem apenas com a interface do Gateway.

Isso permite trocar o banco de dados ou framework de persistência sem alterar uma linha da lógica de negócio.

#### 2. Domain-Driven Design (DDD) - Tático
*   **Entidades Ricas**: A classe `Coupon` não é apenas um contêiner de dados. Ela possui métodos de validação (`validateCreation`) e regras de estado (`delete`), garantindo que o objeto esteja sempre consistente.
*   **DTOs**: Objetos de transferência (`CouponDTO`) são usados na camada de apresentação para desacoplar a API externa das entidades internas.

---

## 🧪 Testes

A aplicação possui cobertura de testes unitários focados na camada de aplicação (Use Cases), validando as regras de negócio independentemente do banco de dados.

Para executar os testes:
```bash
mvn test
```

Principais cenários cobertos:
*   Criação de cupons válidos.
*   Validação de datas de expiração e códigos duplicados.
*   Exclusão lógica de cupons.
*   Tratamento de cupons inexistentes.

---

## 👤 Autor

Projeto desenvolvido por Thiago como solução para desafio técnico.
