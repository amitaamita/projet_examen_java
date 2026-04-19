

SET FOREIGN_KEY_CHECKS = 0;
CREATE DATABASE IF NOT EXISTS ipg;
USE ipg;

-- --------------------------------------------------------
-- 1. Table `admin`
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

INSERT INTO admin (id, login, password) VALUES 
(1, 'admin', '1234'),
(2, 'admin', '1234');

-- --------------------------------------------------------
-- 2. Table `formation`
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS formation (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    duree VARCHAR(50),
    prix DOUBLE
) ENGINE=InnoDB;

INSERT INTO formation (id, nom, duree, prix) VALUES 
(7, 'Électricité', '2ans', 70000),
(8, 'informatique de gestion', '2Ans', 8000),
(10, 'informatique de gestion', '2ans', 90000),
(11, 'Php', '1Ans', 80000);

-- --------------------------------------------------------
-- 3. Table `classe`
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS classe (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

INSERT INTO classe (id, nom) VALUES 
(6, 'informatique de gestion'),
(11, 'electricite'),
(13, 'mecanique'),
(14, 'transport logistique'),
(15, 'Automobile'),
(16, 'science');

-- --------------------------------------------------------
-- 4. Table `etudiant`
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS etudiant (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    prenom VARCHAR(255) NOT NULL,
    classe_id INT,
    FOREIGN KEY (classe_id) REFERENCES classe(id) ON DELETE SET NULL
) ENGINE=InnoDB;

INSERT INTO etudiant (id, nom, prenom, classe_id) VALUES 
(1, 'diop', 'anta', 6),
(4, 'diediou', 'lailaa', 6),
(6, 'dip', 'faty', 11),
(7, 'doucoure', 'diomaye', 6),
(8, 'lamine', 'cisse', 6),
(9, 'fall', 'mamy', 16),
(10, 'ba', 'khadija', 14),
(11, 'fall', 'maimouna', 6),
(12, 'diop', 'maguette', 15);

-- --------------------------------------------------------
-- 5. Table `inscription`
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS inscription (
    id INT AUTO_INCREMENT PRIMARY KEY,
    idEtudiant INT,
    idFormation INT,
    dateInscription DATE,
    montant DOUBLE,
    FOREIGN KEY (idEtudiant) REFERENCES etudiant(id) ON DELETE CASCADE,
    FOREIGN KEY (idFormation) REFERENCES formation(id) ON DELETE CASCADE
) ENGINE=InnoDB;

INSERT INTO inscription (id, idEtudiant, idFormation, dateInscription, montant) VALUES 
(33, 6, 8, '2026-04-03', 9000),
(36, 8, 8, '2026-04-04', 90000);

-- --------------------------------------------------------
-- 6. Table `note`
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS note (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255),
    prenom VARCHAR(255),
    matiere VARCHAR(255),
    valeur_note DOUBLE,
    classe VARCHAR(50)
) ENGINE=InnoDB;

INSERT INTO note (id, nom, prenom, matiere, valeur_note, classe) VALUES 
(12, 'DIP', 'anta', 'kjh', 12.00, 'ing'),
(4, 'diop', 'anta', 'java', 17.00, 'L2'),
(10, 'dip', 'anta', 'Java', 15.00, 'Informatique'),
(11, 'dip', 'anta', 'Java', 15.00, 'Informatique');

-- --------------------------------------------------------
-- 7. Table `paiement`
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS paiement (
    id_paiement INT AUTO_INCREMENT PRIMARY KEY,
    id_inscription INT,
    nom VARCHAR(255),
    prenom VARCHAR(255),
    formation VARCHAR(255),
    montant DOUBLE,
    date_paiement DATE,
    FOREIGN KEY (id_inscription) REFERENCES inscription(id) ON DELETE CASCADE
) ENGINE=InnoDB;

INSERT INTO paiement (id_paiement, id_inscription, nom, prenom, formation, montant, date_paiement) VALUES 
(16, 1, 'dip', 'laila', 'IG', 60000.00, '2026-04-18');

SET FOREIGN_KEY_CHECKS = 1;