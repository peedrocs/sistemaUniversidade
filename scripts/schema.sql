CREATE SCHEMA IF NOT EXISTS universidadeschema;

--tabelas principais
CREATE TABLE IF NOT EXISTS universidadeschema.professores (
  id SERIAL PRIMARY KEY,
  nome VARCHAR(200) NOT NULL,
  email VARCHAR(200),
  departamento VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS universidadeschema.alunos (
  id SERIAL PRIMARY KEY,
  nome VARCHAR(200) NOT NULL,
  email VARCHAR(200),
  matricula VARCHAR(200)
);

CREATE TABLE IF NOT EXISTS universidadeschema.cursos (
  id SERIAL PRIMARY KEY,
  codigo VARCHAR(50) NOT NULL,
  nome VARCHAR(200) NOT NULL,
  professor_id INTEGER REFERENCES universidadeschema.professores(id) ON DELETE SET NULL
);

--tabela de relacionamento (matriculas)
CREATE TABLE IF NOT EXISTS universidadeschema.matriculas (
  id SERIAL PRIMARY KEY,
  estudante_id INTEGER NOT NULL REFERENCES universidadeschema.alunos(id) ON DELETE CASCADE,
  curso_id INTEGER NOT NULL REFERENCES universidadeschema.cursos(id) ON DELETE CASCADE,
  status VARCHAR(20) NOT NULL DEFAULT 'matriculado',
  CONSTRAINT uq_matricula UNIQUE (estudante_id, curso_id)
);