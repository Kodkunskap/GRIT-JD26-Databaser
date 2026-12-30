
-- Skapa en ny databas CRM
CREATE DATABASE CRM 
	CHARACTER SET utf8mb4 
	COLLATE utf8mb4_sv_0900_ai_ci;

-- Sätt CRM till den aktiva databasen i sessionen
USE CRM; 

-- Tabell för företag 
--
-- id   name             noOfEmployees    status
-- ---------------------------------------------------
--  1   IKEA             45320            Customer
--
CREATE TABLE IF NOT EXISTS Accounts (
	id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
	name VARCHAR(100) NOT NULL,
	noOfEmployees INT NULL,
	status ENUM('Customer', 'Prospect', 'Churned')
		NOT NULL DEFAULT 'Prospect'
);

-- DROP TABLE IF EXISTS Accounts;
-- SHOW TABLES;

-- Tabell för kontaktpersoner
--
-- id  fullname     email                accountId
-- ---------------------------------------------------
-- 5   Tyrian 		tyrian@ikea.com      1
-- 6   Cercei       cercei@ikea.com      1
--
CREATE TABLE IF NOT EXISTS Contacts (
	id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
	fullname VARCHAR(100) NOT NULL,
	email VARCHAR(255) NOT NULL UNIQUE,
	accountsId BIGINT NOT NULL,
	FOREIGN KEY (accountsId) REFERENCES Accounts(id) 
		ON DELETE CASCADE 
);

-- -
-- Skapa data
-- -
INSERT INTO Accounts
(
	name, 
	status
) 
VALUES
(
	'IKEA',
	'Customer'
);

INSERT INTO Accounts (name) VALUES 
('Volvo Personvagnar'), ('Ericsson Mobile Platforms'), ('Saab Autmotive');

SELECT * FROM Accounts;

SELECT * FROM Accounts WHERE name = 'IKEA';

INSERT INTO Contacts
  (fullname, email, accountsId)
VALUES
  ('Tyrian', 'tyrian@ikea.com', 1),
  ('Cercei', 'cercei@ikea.com', 1),
  ('Johan Ericsson', 'johan.ericsson@ericsson.com', 3);

SELECT * FROM Contacts;

-- Test av foreign key
INSERT INTO Contacts (fullname, email, accountsId) VALUES
('Per-Anders Eskilsson', 'pa@saab.com', 4);

-- Radera kontot som har id = 4
DELETE FROM Accounts WHERE id = 4;

-- Hur ser en tabell ut? Vilka fält finns?
DESCRIBE Contacts;
DESCRIBE Accounts;

