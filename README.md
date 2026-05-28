# API de Cupons

API REST para gerenciamento de cupons — Teste Técnico.

## Stack Tecnológica

* Java 21
* Spring Boot 3.3
* H2 (banco de dados em memória)
* Maven
* Docker + Docker Compose
* Swagger / OpenAPI 3

## Arquitetura

Arquitetura Hexagonal (Ports & Adapters) com um Modelo de Domínio Rico.

```text
src/main/java/com/example/coupon/
├── domain/                        # Lógica principal de negócio (sem dependências de framework)
│   ├── model/                     # Entidades de domínio ricas + objetos de valor
│   │   ├── Coupon.java
│   │   ├── CouponCode.java        # Objeto de Valor
│   │   ├── DiscountValue.java     # Objeto de Valor
│   │   └── CouponStatus.java
│   └── exception/                 # Exceções de domínio
├── application/                   # Casos de uso (orquestração)
│   ├── port/
│   │   ├── in/                    # Portas de entrada (interfaces usadas pelo adaptador web)
│   │   └── out/                   # Portas de saída (interfaces que dirigem a persistência)
│   └── usecase/                   # Implementações dos casos de uso
├── adapter/
│   ├── in/web/                    # Adaptador web (controllers, DTOs, mapeadores)
│   └── out/persistence/           # Adaptador de persistência (entidades JPA, repositórios)
└── infrastructure/config/         # Configuração do Spring (Swagger, etc.)
```

## Regras de Negócio

* Código do cupom: alfanumérico, exatamente 6 caracteres (caracteres especiais são removidos antes de salvar).
* Valor do desconto: mínimo de 0.5 (valor absoluto, sem preocupação com moeda).
* Data de expiração: deve estar no futuro no momento da criação.
* O cupom pode ser criado já publicado.
* Exclusão: apenas exclusão lógica — o status é definido como `DELETED`, os dados são preservados.
* Não é possível excluir um cupom já excluído.

## Executando localmente

### Com Maven

```bash
./mvnw spring-boot:run
```

### Com Docker Compose

```bash
docker compose up --build
```

## Endpoints

| Método | Caminho        | Descrição                    | Status |
| ------ | -------------- | ---------------------------- | ------ |
| POST   | `/coupon`      | Criar um cupom               | 201    |
| GET    | `/coupon/{id}` | Buscar cupom por ID          | 200    |
| DELETE | `/coupon/{id}` | Excluir logicamente um cupom | 204    |

## Swagger UI

http://localhost:8080/swagger-ui.html

## Console H2 (dev)

http://localhost:8080/h2-console

URL JDBC: `jdbc:h2:mem:coupondb`

## Testes

```bash
./mvnw test
```
