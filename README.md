# Coupon API

Desafio Técnico - Spring Boot API para gerenciamento de cupons.

## Tecnologias

- Java 21
- Spring Boot 3
- H2 Database (In-Memory)
- Lombok
- Docker & Docker Compose
- Swagger (OpenAPI)

## Como Executar

### Pré-requisitos
- Java 21
- Maven
- Docker (Opcional)

### Executando Localmente

1. Clone o repositório
2. Execute o comando:
   ```bash
   mvn spring-boot:run
   ```
3. Acesse a documentação Swagger em: `http://localhost:8080/swagger-ui.html`

### Executando com Docker

1. Gere o pacote JAR:
   ```bash
   mvn clean package
   ```
2. Suba o container:
   ```bash
   docker-compose up --build
   ```

## Endpoints

- `POST /coupons`: Cria um novo cupom.
- `DELETE /coupons/{id}`: Realiza soft-delete de um cupom.

## Regras de Negócio Implementadas

- **Criação**:
    - Código de 6 caracteres (sanitizado de caracteres especiais).
    - Validação de data futura.
    - Valor de desconto mínimo de 0.5.
- **Deleção**:
    - Soft delete (apenas marca como inativo).
    - Impede deleção de cupom já inativo.
