-- MySQL-only. Not executed here. Just inspect: you will almost always use InnoDB.
SHOW ENGINES;                                  -- InnoDB = DEFAULT; also MyISAM, MEMORY, ARCHIVE, ...

CREATE DATABASE IF NOT EXISTS notes_scratch; USE notes_scratch;
CREATE TABLE t_default (id INT PRIMARY KEY);           -- engine omitted -> InnoDB
CREATE TABLE t_memory  (id INT PRIMARY KEY) ENGINE=MEMORY;   -- RAM only, lost on restart

SELECT table_name, engine
FROM information_schema.tables
WHERE table_schema = 'notes_scratch' ORDER BY table_name;
-- t_default InnoDB | t_memory MEMORY

DROP DATABASE notes_scratch;
