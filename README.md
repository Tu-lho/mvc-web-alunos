# Projeto MVC Web - Cadastro de Alunos

Este projeto é uma aplicação web desenvolvida em Java com Spring Boot, com o objetivo de demonstrar na prática a separação de responsabilidades utilizando o padrão arquitetural **MVC (Model, View, Controller)**.

## Arquitetura do Projeto

A aplicação foi rigorosamente dividida em três camadas distintas:

### 1. Model (`Aluno.java`)
A camada de modelo é responsável pelas regras de negócio e pela estrutura de dados. 
* **Função:** Representa a entidade "Aluno" (com `nome` e `matricula`) e garante que os dados sejam válidos (por exemplo, impedindo a criação de um aluno sem nome).
* **Isolamento:** Esta camada é totalmente independente de requisições HTTP e não possui nenhum conhecimento sobre o HTML.

### 2. View (`alunos-form.html` e `alunos-lista.html`)
A camada de visualização é responsável exclusivamente pela interface com o usuário.
* **Função:** O arquivo `alunos-form.html` exibe o formulário de cadastro, e o `alunos-lista.html` apresenta os alunos já cadastrados.
* **Isolamento:** A View não processa nenhuma lógica de negócio. Ela apenas apresenta os dados visuais na tela e consome as informações enviadas pelo Controller utilizando a tecnologia Thymeleaf.

### 3. Controller (`AlunoController.java`)
A camada de controle atua como o "maestro" da aplicação, coordenando o fluxo de informações entre a View e o Model.
* **Função:** Intercepta as requisições web (URLs `/alunos`), recebe os dados do formulário e cria novos objetos do tipo `Aluno` (Model). Após salvar, ele decide qual página (View) será exibida ao usuário.
* **Isolamento:** O Controller não valida as regras de negócio diretamente e não renderiza código HTML, apenas envia e recebe os dados.

## Como executar
1. Clone o repositório.
2. Abra na sua IDE (recomendado VS Code).
3. Execute através da classe principal `MvcApplication.java` ou rodando o comando `./mvnw spring-boot:run` no terminal.
4. Acesse no navegador: `http://localhost:8080/alunos`