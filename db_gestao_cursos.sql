DROP DATABASE IF EXISTS db_gestao_cursos;

CREATE DATABASE db_gestao_cursos;

USE db_gestao_cursos;

CREATE TABLE professor (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    especialidade VARCHAR(100) NOT NULL
);

CREATE TABLE plano_ensino (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    descricao VARCHAR(255) NOT NULL,
    objetivos VARCHAR(500) NOT NULL
);

CREATE TABLE aluno (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE curso (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    carga_horaria INT NOT NULL,
    professor_id BIGINT NOT NULL,
    plano_ensino_id BIGINT NOT NULL UNIQUE,

    FOREIGN KEY (professor_id)
        REFERENCES professor(id),

    FOREIGN KEY (plano_ensino_id)
        REFERENCES plano_ensino(id)
);

CREATE TABLE curso_aluno (
    curso_id BIGINT NOT NULL,
    aluno_id BIGINT NOT NULL,

    PRIMARY KEY (curso_id, aluno_id),

    FOREIGN KEY (curso_id)
        REFERENCES curso(id),

    FOREIGN KEY (aluno_id)
        REFERENCES aluno(id)
);