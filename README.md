# Sistema de Gerenciamento de Zoológico

Projeto acadêmico em **Java 17**, com interface gráfica **Swing** e banco de dados **SQLite**.

## Funcionalidades
- Cadastrar animais;
- Consultar/listar animais;
- Editar cadastros;
- Excluir cadastros;
- Registrar nome, espécie, sexo, peso, idade, habitat e situação.

## Tecnologias
- Java 17
- Java Swing
- Maven
- SQLite JDBC

## Estrutura
```
sistema-zoologico/
├── pom.xml
├── README.md
└── src/main/java/br/com/zoologico/
    ├── Animal.java
    ├── AnimalDAO.java
    ├── Database.java
    └── ZoologicoApp.java
```

## Como executar
1. Instale o Java 17 ou superior e o Maven.
2. Abra o terminal na pasta do projeto.
3. Execute:
```bash
mvn clean compile
mvn exec:java
```

Na primeira execução, o programa cria automaticamente o arquivo `zoologico.db` e a tabela `animais`.

## Responsabilidade de cada classe
- **Animal.java:** modelo que representa um animal.
- **Database.java:** conexão com SQLite e criação da tabela.
- **AnimalDAO.java:** operações de cadastro, consulta, edição e exclusão (CRUD).
- **ZoologicoApp.java:** tela gráfica e ações dos botões.

O banco é local e será criado na pasta em que o programa for executado. Não é necessário enviar o arquivo do banco ao GitHub.