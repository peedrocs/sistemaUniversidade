# Sistema Universidade (terminal CRUD)

Projeto Java simples para gerenciar alunos, professores e cursos via terminal (CRUD).  
Código organizado em pacotes `classes` (modelos) e `dao` (acesso a dados). Usa PostgreSQL como banco de dados.

## Estrutura do projeto
- classes/
  - Pessoa.java
  - Estudante.java
  - Professor.java
  - Curso.java
- dao/
  - DatabaseConnection.java
  - EstudanteDAO.java
  - ProfessorDAO.java
  - CursoDAO.java
- SistemaUniversidade.java
- lib/ driver JDBC

## Requisitos
- JDK 11+ instalado e `javac`/`java` no PATH.
- PostgreSQL rodando (local ou remoto).
- Driver JDBC do PostgreSQL 
