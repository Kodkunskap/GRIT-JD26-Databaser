
-- Skapa en ny tom databas
CREATE DATABASE IF NOT EXISTS Football
	CHARACTER SET utf8mb4
	COLLATE utf8mb4_sv_0900_ai_ci;

-- Använd Football databasen som aktuell databas
USE Football;

-- Vilka tabeller finns i databasen? 
SHOW TABLES;

-- Vilka databaser finns?
SHOW DATABASES;

-- Skapa en tabell: för våra fotbollsklubbar
-- Konvention: PascalCase för tabeller och kolumner
CREATE TABLE IF NOT EXISTS Clubs (
	Id INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
	Name VARCHAR(200) NOT NULL
);

-- Stoppa in en klubb i databasen
INSERT INTO Clubs (Name) VALUES ('Maglasäte IF');
INSERT INTO Clubs (Name) VALUES ('Arsenal');

-- Hämta/läsa data från databasen
SELECT * FROM Clubs;














