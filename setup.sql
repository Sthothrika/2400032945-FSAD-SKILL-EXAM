-- Run this script in MySQL before starting the application

-- Create the database
CREATE DATABASE IF NOT EXISTS fsadexam;

-- Use the database
USE fsadexam;

-- The 'hospital' table will be auto-created by Hibernate (hbm2ddl.auto=update)
-- But you can also create it manually:

CREATE TABLE IF NOT EXISTS hospital (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(255),
    description TEXT,
    date        DATE,
    status      VARCHAR(100),
    location    VARCHAR(255),
    beds        INT
);
