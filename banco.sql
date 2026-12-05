-- Executar no Workbench como root. Conta local de demonstração, não usar em produção.
CREATE DATABASE IF NOT EXISTS ecocoleta CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecocoleta;
CREATE TABLE IF NOT EXISTS ponto_coleta (
 id INT AUTO_INCREMENT PRIMARY KEY,
 nome VARCHAR(100) NOT NULL,
 cep CHAR(8) NOT NULL,
 endereco VARCHAR(150) NOT NULL,
 cidade VARCHAR(100) NOT NULL,
 uf CHAR(2) NOT NULL
);
CREATE TABLE IF NOT EXISTS material (
 id INT AUTO_INCREMENT PRIMARY KEY,
 nome VARCHAR(100) NOT NULL,
 tipo VARCHAR(20) NOT NULL,
 peso_kg DECIMAL(10,3) NOT NULL CHECK (peso_kg > 0),
 data_recebimento DATE NOT NULL,
 ponto_id INT NOT NULL,
 CONSTRAINT fk_material_ponto FOREIGN KEY (ponto_id) REFERENCES ponto_coleta(id) ON DELETE RESTRICT
);
CREATE USER IF NOT EXISTS 'ecocoleta_demo'@'localhost' IDENTIFIED BY 'EcoColetaDemo2026!';

GRANT SELECT, INSERT, UPDATE, DELETE ON ecocoleta.* TO 'ecocoleta_demo'@'localhost';
