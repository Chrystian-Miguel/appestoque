# appestoque

This project uses Quarkus, the Supersonic Subatomic Java Framework.

If you want to learn more about Quarkus, please visit its website: <https://quarkus.io/>.

## Running the application in dev mode

You can run your application in dev mode that enables live coding using:

```shell script
./mvnw quarkus:dev
```

> **_NOTE:_**  Quarkus now ships with a Dev UI, which is available in dev mode only at <http://localhost:8080/q/dev/>.

## Packaging and running the application

The application can be packaged using:

```shell script
./mvnw package
```

It produces the `quarkus-run.jar` file in the `target/quarkus-app/` directory.
Be aware that it’s not an _über-jar_ as the dependencies are copied into the `target/quarkus-app/lib/` directory.

The application is now runnable using `java -jar target/quarkus-app/quarkus-run.jar`.

If you want to build an _über-jar_, execute the following command:

```shell script
./mvnw package -Dquarkus.package.jar.type=uber-jar
```

The application, packaged as an _über-jar_, is now runnable using `java -jar target/*-runner.jar`.

## Creating a native executable

You can create a native executable using:

```shell script
./mvnw package -Dnative
```

Or, if you don't have GraalVM installed, you can run the native executable build in a container using:

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

You can then execute your native executable with: `./target/appestoque-1.0.0-SNAPSHOT-runner`

If you want to learn more about building native executables, please consult <https://quarkus.io/guides/maven-tooling>.

## Related Guides

- REST ([guide](https://quarkus.io/guides/rest)): A Jakarta REST implementation utilizing build time processing and Vert.x. This extension is not compatible with the quarkus-resteasy extension, or any of the extensions that depend on it.
- Flyway ([guide](https://quarkus.io/guides/flyway)): Handle your database schema migrations
- REST Jackson ([guide](https://quarkus.io/guides/rest#json-serialisation)): Jackson serialization support for Quarkus REST. This extension is not compatible with the quarkus-resteasy extension, or any of the extensions that depend on it
- Hibernate ORM with Panache ([guide](https://quarkus.io/guides/hibernate-orm-panache)): Simplify your persistence code for Hibernate ORM via the active record or the repository pattern
- JDBC Driver - Oracle ([guide](https://quarkus.io/guides/datasource)): Connect to the Oracle database via JDBC

## Provided Code

### Hibernate ORM

Create your first JPA entity

[Related guide section...](https://quarkus.io/guides/hibernate-orm)


[Related Hibernate with Panache section...](https://quarkus.io/guides/hibernate-orm-panache)


### REST

Easily start your REST Web Services

[Related guide section...](https://quarkus.io/guides/getting-started-reactive#reactive-jax-rs-resources)
\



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

## 🛠️ Tecnologias Utilizadas

### Backend
* **Java** e **Quarkus** - *Escolhido por sua alta performance e inicialização rápida.*
* **Hibernate / Panache** - *ORM para persistência de dados.*
* **Oracle DB** - *Banco de dados relacional sugerido.*
* **Flyway** - *Controle de versão e migração de banco de dados.*

### Frontend
* **React** - *Construção de interface baseada em componentes.*
* **Redux** - *Gerenciamento de estado global.*
* **HTML5 / CSS3** - *Design totalmente responsivo para navegadores modernos.*

### Qualidade e Automação
* **JUnit / Mockito** - *Testes unitários e de integração no backend.*
* **Cypress** - *Testes ponta a ponta (E2E) no frontend.*

---

## 🚀 Como Executar

### Pré-requisitos
* JDK 17+
* Node.js & npm
* Oracle Database (Local ou container Docker)

### Rodando o Backend (API)
1. Clone o repositório.
2. Navegue até o diretório do backend.
3. Configure o arquivo `application.properties` com suas credenciais do Oracle DB.
4. Inicie o servidor de desenvolvimento Quarkus:
   ```bash
   ./mvnw compile quarkus:dev


