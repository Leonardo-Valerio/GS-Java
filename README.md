# API da Plataforma EHS - Global Solution Java

Este repositório contém o código-fonte do backend (API REST) para a plataforma de gestão de bem-estar e ambiente (EHS), desenvolvido como projeto para a disciplina de Web Services com Java.

## 👥 Integrantes do Grupo

- Joel Barros - RM550378
- Leonardo moreira - RM550988

---

## 🎯 1. Objetivo do Projeto (O "Porquê" e o "O Quê")

O esgotamento (_burnout_), o estresse crônico e os problemas ergonômicos são problemas críticos no ambiente corporativo. A maioria das empresas atua de forma reativa, sem dados concretos sobre como o ambiente de trabalho (ruído, luz, temperatura) impacta diretamente o bem-estar dos funcionários.

Nossa solução é uma API REST que serve como o "cérebro" de uma plataforma de gestão de bem-estar (EHS), cruzando dados subjetivos (auto-relato do funcionário) com dados objetivos (sensores IoT).

---

## ⚙️ 2. Funcionamento e Arquitetura da API

A API é construída em **Java 17+** com **Spring Boot 3+** e segue uma arquitetura modular focada em segurança e escalabilidade.

- **Autenticação e Autorização:** A API utiliza **Spring Security** com uma política **STATELESS** (sem sessão). A autenticação é feita via **Tokens JWT (JSON Web Token)**. O acesso aos _endpoints_ é controlado por perfis de usuário (`ROLE_EMPLOYEE`, `ROLE_MANAGER`, `ROLE_ADMIN`).
- **Tratamento de Exceções:** Todas as falhas (ex: erros de validação, regras de negócio, autorização) são capturadas por um `@RestControllerAdvice`, garantindo que a API sempre retorne um JSON de erro padronizado.
- **Banco de Dados:** O Spring Data JPA (Hibernate) gerencia o esquema do banco de dados (H2 em memória para desenvolvimento) com base nas entidades (`@Entity`).

### Módulos e Endpoints

A aplicação está organizada nos seguintes módulos:

#### Módulo 1: Autenticação (`/api/auth`)

- `POST /api/auth/register`: (Público) Registra um novo usuário (funcionário, gestor ou admin).
- `POST /api/auth/login`: (Público) Autentica um usuário e retorna um token JWT.

#### Módulo 2: Check-ins de Bem-Estar (`/api/checkins`)

- `POST /api/checkins`: (Privado - `ROLE_EMPLOYEE`) Permite que um funcionário logado envie seu relatório de bem-estar (humor, estresse, sintomas).

#### Módulo 3: Dados de Sensores (`/api/sensor-data`)

- `POST /api/sensor-data`: (Privado - `ROLE_ADMIN`) Permite que um dispositivo (ou admin) envie dados objetivos do ambiente (ruído, temperatura, etc.).

#### Módulo 4: Relatórios Gerenciais (`/api/reports`)

- `GET /api/reports/simple-alert`: (Privado - `ROLE_MANAGER`) Um _endpoint_ que simula uma IA, cruzando dados de estresse e de sensores para gerar alertas acionáveis para gestores.

---

## 🚀 3. Como Executar o Projeto

1.  **Pré-requisitos:**

    - Java JDK 17 (ou superior)
    - Maven 3.x+

2.  **Clone o repositório:**

    ```bash
    git clone [https://github.com/Leonardo-Valerio/GS-Java.git](https://github.com/Leonardo-Valerio/GS-Java.git)]
    cd globalsolutionjava
    ```

3.  **Execute a aplicação:**

    ```bash
    mvn spring-boot:run
    ```

4.  A API estará disponível em `http://localhost:8080`.

---

## 🛠️ 4. Informações Adicionais

### Acessando o Banco de Dados (H2 Console)

Para facilitar o desenvolvimento, o banco de dados em memória H2 está habilitado.

1.  Com a aplicação rodando, acesse: `http://localhost:8080/h2-console`
2.  No campo **JDBC URL**, insira: `jdbc:h2:mem:globalsolutiondb`
3.  Clique em **Connect**.

### Testando a API (Postman)

Recomendamos o uso do Postman para testar os _endpoints_. Lembre-se de que todas as rotas (exceto `/api/auth/**` e `/h2-console/**`) exigem um Token JWT válido enviado no cabeçalho `Authorization: Bearer <seu_token>`.
