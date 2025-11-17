# Sistema Universidade (terminal CRUD)

Projeto Java para gerenciar alunos, professores, cursos e matrículas via terminal (CRUD completo).  
Código organizado em pacotes `classes` (modelos) e `dao` (acesso a dados). Usa PostgreSQL como banco de dados.

## Estrutura do projeto
```
sistemaUniversidade/
├── classes/
│   ├── Pessoa.java
│   ├── Estudante.java
│   ├── Professor.java
│   ├── Curso.java
│   └── Matricula.java
├── dao/
│   ├── DatabaseConnection.java
│   ├── EstudanteDAO.java
│   ├── ProfessorDAO.java
│   ├── CursoDAO.java
│   └── MatriculaDAO.java
├── scripts/
│   └── schema.sql (criar tabelas)
├── lib/ (driver JDBC PostgreSQL)
└── SistemaUniversidade.java
```
- ![diagramatrabalho](https://github.com/user-attachments/assets/87f92d09-c0ac-4cde-8de7-b183dc7e482c)

## Requisitos
- JDK 11+ instalado e `javac`/`java` no PATH.
- PostgreSQL rodando (local ou remoto).
- Driver JDBC do PostgreSQL (postgresql-42.7.8.jar ou superior) em `lib/`.

## Configuração do banco de dados

### 1. Criar banco e schema
No pgAdmin, conecte no PostgreSQL e execute:

```sql
CREATE DATABASE universidade;
```

### 2. Criar tabelas
Abra o Query Tool do pgAdmin conectado ao banco "universidade" e execute o arquivo `scripts/schema.sql` ou cole o SQL abaixo:

```sql
CREATE SCHEMA IF NOT EXISTS universidadeschema AUTHORIZATION postgres;

CREATE TABLE IF NOT EXISTS universidadeschema.professores (
  id SERIAL PRIMARY KEY,
  nome TEXT NOT NULL,
  email TEXT,
  departamento TEXT
);

CREATE TABLE IF NOT EXISTS universidadeschema.alunos (
  id SERIAL PRIMARY KEY,
  nome TEXT NOT NULL,
  email TEXT,
  matricula TEXT
);

CREATE TABLE IF NOT EXISTS universidadeschema.cursos (
  id SERIAL PRIMARY KEY,
  codigo VARCHAR(50) NOT NULL,
  nome TEXT NOT NULL,
  professor_id INTEGER REFERENCES universidadeschema.professores(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS universidadeschema.matriculas (
  id SERIAL PRIMARY KEY,
  estudante_id INTEGER NOT NULL REFERENCES universidadeschema.alunos(id) ON DELETE CASCADE,
  curso_id INTEGER NOT NULL REFERENCES universidadeschema.cursos(id) ON DELETE CASCADE,
  status VARCHAR(20) NOT NULL DEFAULT 'matriculado',
  CONSTRAINT uq_matricula UNIQUE (estudante_id, curso_id)
);
```

### 3. Configurar conexão no código
Arquivo: `dao/DatabaseConnection.java`

Ajuste os valores conforme sua configuração:
- URL: `jdbc:postgresql://localhost:5432/universidade?currentSchema=universidadeschema`
- USER: `postgres`
- PASSWORD: sua senha do PostgreSQL

Se não usar schema `universidadeschema`, remova `?currentSchema=universidadeschema` da URL.

## Compilação e execução (Windows)

### 1. Garantir driver JDBCBaixe postgresql-42.7.8.jar (ou superior) e coloque em `lib/`.

### 2. Compilar (cmd.exe)
```cmd
javac -cp "lib\postgresql-42.7.8.jar;." classes\*.java dao\*.java SistemaUniversidade.java
```

### 3. Executar
```cmd
java -cp "lib\postgresql-42.7.8.jar;." SistemaUniversidade.java
```

## Funcionalidades

### Menu Principal
1. **Gerenciar Alunos** — cadastrar, listar, atualizar, remover
2. **Gerenciar Professores** — cadastrar, listar, atualizar, remover
3. **Gerenciar Cursos** — cadastrar (associa professor), listar, atualizar, remover
4. **Gerenciar Matrículas** — cadastrar (estudante + curso), listar, listar por estudante/curso, remover
0. Sair

### Matrículas
- Cadastrar: escolher aluno e curso (valida duplicatas)
- Listar todas com detalhes (aluno, curso, professor, status)
- Listar por estudante: todos os cursos em que está matriculado
- Listar por curso: todos os alunos matriculados
- Remover por ID ou por (estudante, curso)
