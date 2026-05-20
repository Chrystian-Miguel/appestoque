

# 🏭 Sistema de Gerenciamento de Produção e Estoque

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Quarkus](https://img.shields.io/badge/Quarkus-4695EB?style=for-the-badge&logo=quarkus&logoColor=white)
![Oracle](https://img.shields.io/badge/Oracle-F80000?style=for-the-badge&logo=oracle&logoColor=white)
![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)
![Redux](https://img.shields.io/badge/Redux-593D88?style=for-the-badge&logo=redux&logoColor=white)
![Cypress](https://img.shields.io/badge/Cypress-17202C?style=for-the-badge&logo=cypress&logoColor=white)

> **Teste Prático Autoflex** - Uma aplicação web full-stack projetada para gerenciar o estoque de matérias-primas e calcular a capacidade máxima de produção com base na disponibilidade em estoque e na rentabilidade dos produtos.

---

## 📋 Índice
* [Sobre o Projeto](#-sobre-o-projeto)
* [Algoritmo Principal (RF004)](#-algoritmo-principal-sugestão-de-produção-rf004)
* [Funcionalidades](#-funcionalidades)
* [Tecnologias Utilizadas](#-tecnologias-utilizadas)
* [Como Executar](#-como-executar)
* [Testes](#-testes)

---

## 📖 Sobre o Projeto

Indústrias de manufatura exigem controle preciso sobre suas matérias-primas para garantir uma produção contínua. Este sistema foi desenvolvido para resolver esse problema, mantendo um registro abrangente de produtos, matérias-primas e as receitas específicas (lista de materiais) necessárias para fabricar cada item.

Além do gerenciamento padrão de estoque, o sistema possui um motor de sugestão inteligente. Ele analisa os níveis atuais de estoque de matérias-primas e calcula quais produtos podem ser fabricados, priorizando itens de alto valor para maximizar o potencial de receita da empresa.

---

## 🧠 Algoritmo Principal: Sugestão de Produção (RF004)

O grande diferencial desta aplicação é o algoritmo de cálculo de produção. Como uma única matéria-prima pode ser utilizada em vários produtos, o sistema aloca recursos de forma inteligente ao:
1. Ordenar o catálogo de produtos de forma decrescente pelo `price` (maior valor primeiro).
2. Calcular o máximo de unidades do produto mais caro que pode ser fabricado com o estoque atual.
3. Deduzir as matérias-primas consumidas do estoque virtual.
4. Passar para o próximo produto mais valioso e repetir o processo.
5. Retornar um plano de produção detalhado junto com a **receita total projetada**.

---

## ✨ Funcionalidades

### ⚙️ Backend (API)
- **RF001:** Operações CRUD para Produtos (Código, Nome, Valor).
- **RF002:** Operações CRUD para Matérias-Primas (Código, Nome, Quantidade em Estoque).
- **RF003:** Associação de Matérias-Primas aos Produtos (Receitas/Lista de Materiais).
- **RF004:** Motor de cálculo para a capacidade máxima de produção baseada no estoque disponível.

### 🖥️ Frontend (Interface)
- **RF005:** Interface responsiva para o gerenciamento de Produtos.
- **RF006:** Interface responsiva para o gerenciamento de Matérias-Primas.
- **RF007:** Interface integrada para associar matérias-primas durante a criação/edição de um produto.
- **RF008:** Dashboard para visualizar o plano de produção sugerido e a receita projetada.

---

# 🚀 Autoflex - Sistema de Gestão de Produção

Este projeto é uma API REST desenvolvida para o desafio técnico da **Autoflex**, focada na gestão de matérias-primas, produtos e otimização de produção industrial.

## 🛠️ Tecnologias Utilizadas

* **Java 21** (LTS)
* **Quarkus Framework** (Alta performance e baixo consumo de memória)
* **Hibernate Panache** (Active Record Pattern)
* **Oracle Database** (Produção/Dev) & **H2 Database** (Testes)
* **Flyway** (Gerenciamento de migrações de banco de dados)
* **JUnit 5 & Mockito** (Testes de Unidade e Integração)
* **Swagger UI** (Documentação interativa da API)


## 🚀 Como Executar

### Pré-requisitos
* Java 21 instalado.
* Maven 3.9+.
* Docker (Opcional, para Dev Services).

### Passo a Passo
1.  Clone o repositório.
2.  Execute o projeto em modo de desenvolvimento:
    ```bash
    ./mvnw quarkus:dev
    ```
3.  Acesse o Swagger UI para testar os endpoints:
    `http://localhost:8080/q/swagger-ui`

### Executando os Testes
Para rodar a suíte de testes automatizados:
```bash
./mvnw test

