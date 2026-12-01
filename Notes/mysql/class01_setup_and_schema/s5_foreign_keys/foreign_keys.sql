-- Foreign key demo (portable; MySQL needs InnoDB, SQLite needs PRAGMA foreign_keys=ON).
CREATE DATABASE IF NOT EXISTS notes_scratch; USE notes_scratch;
DROP TABLE IF EXISTS child_cascade;
DROP TABLE IF EXISTS child_setnull;
DROP TABLE IF EXISTS child_restrict;
DROP TABLE IF EXISTS parent;

CREATE TABLE parent (id INT PRIMARY KEY, name VARCHAR(20)) ENGINE=InnoDB;

CREATE TABLE child_cascade  (id INT PRIMARY KEY, parent_id INT NOT NULL,
  FOREIGN KEY (parent_id) REFERENCES parent(id) ON DELETE CASCADE) ENGINE=InnoDB;
CREATE TABLE child_setnull  (id INT PRIMARY KEY, parent_id INT NULL,          -- must be nullable
  FOREIGN KEY (parent_id) REFERENCES parent(id) ON DELETE SET NULL) ENGINE=InnoDB;
CREATE TABLE child_restrict (id INT PRIMARY KEY, parent_id INT NOT NULL,
  FOREIGN KEY (parent_id) REFERENCES parent(id) ON DELETE RESTRICT) ENGINE=InnoDB;

INSERT INTO parent VALUES (1,'p1'), (2,'p2'), (3,'p3');
INSERT INTO child_cascade  VALUES (1,1);
INSERT INTO child_setnull  VALUES (1,2);
INSERT INTO child_restrict VALUES (1,3);

-- Orphan insert is rejected:
-- INSERT INTO child_cascade VALUES (9, 99);     -- ERROR 1452 (MySQL) / FOREIGN KEY failed (SQLite)

DELETE FROM parent WHERE id = 1;
SELECT COUNT(*) FROM child_cascade;              -- 0  (child deleted too)

DELETE FROM parent WHERE id = 2;
SELECT parent_id FROM child_setnull;             -- NULL

-- DELETE FROM parent WHERE id = 3;              -- ERROR: child_restrict still points at it
SELECT COUNT(*) FROM parent;                     -- 1
