CREATE DATABASE ai_interview_coach;

USE ai_interview_coach;

CREATE TABLE users(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100)
);
SELECT * FROM users;
CREATE TABLE questions(
    id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50),
    question TEXT
);
CREATE TABLE results(
    id INT PRIMARY KEY AUTO_INCREMENT,
    question TEXT,
    answer TEXT,
    score INT,
    feedback TEXT
);
CREATE TABLE questions(
    id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50),
    question TEXT
);
INSERT INTO questions(category,question)
VALUES('Java','What is OOP?');

INSERT INTO questions(category,question)
VALUES('Java','What is Inheritance?');

INSERT INTO questions(category,question)
VALUES('HR','Tell me about yourself');
SELECT * FROM questions;
DELETE FROM questions;
ALTER TABLE questions AUTO_INCREMENT = 1;
INSERT INTO questions(category,question)
VALUES('Java','What is OOP?');

INSERT INTO questions(category,question)
VALUES('Java','What is Inheritance?');

INSERT INTO questions(category,question)
VALUES('HR','Tell me about yourself');
SELECT * FROM questions;
drop table questions;CREATE TABLE questions(
    id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50),
    question TEXT
);
INSERT INTO questions(category,question)
VALUES('Java','What is OOP?');

INSERT INTO questions(category,question)
VALUES('Java','What is Inheritance?');

INSERT INTO questions(category,question)
VALUES('HR','Tell me about yourself');
SELECT * FROM questions;
CREATE TABLE results(
    id INT PRIMARY KEY AUTO_INCREMENT,
    question TEXT,
    answer TEXT,
    score INT,
    feedback TEXT
);
SHOW TABLES;
CREATE TABLE results(
    id INT PRIMARY KEY AUTO_INCREMENT,
    question TEXT,
    answer TEXT,
    score INT,
    feedback TEXT
);
SHOW TABLES;
USE ai_interview_coach;

DROP TABLE IF EXISTS results;
DROP TABLE IF EXISTS questions;
DROP TABLE IF EXISTS users;
CREATE DATABASE ai_interview_coach;

USE ai_interview_coach;
CREATE TABLE users(
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100)
);
CREATE TABLE questions(
    id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50),
    question TEXT
);
INSERT INTO questions(category,question)
VALUES('Java','What is OOP?');

INSERT INTO questions(category,question)
VALUES('Java','What is Inheritance?');

INSERT INTO questions(category,question)
VALUES('HR','Tell me about yourself');
CREATE TABLE results(
    id INT PRIMARY KEY AUTO_INCREMENT,
    question TEXT,
    answer TEXT,
    score INT,
    feedback TEXT
);
SHOW TABLES;
SELECT * FROM questions;
