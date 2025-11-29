CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

CREATE TABLE IF NOT EXISTS itens_biblioteca (
    id INT PRIMARY KEY AUTO_INCREMENT,
    tipo VARCHAR(20) NOT NULL,
    titulo VARCHAR(100) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    ano INT NOT NULL,
    disponivel BOOLEAN DEFAULT TRUE,
    isbn VARCHAR(20),
    edicao INT,
    issn VARCHAR(20),
    numero INT,
    formato VARCHAR(10),
    tamanho_mb DOUBLE
);