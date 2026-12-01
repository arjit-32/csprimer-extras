-- MySQL-only. Not executed here. Run in the mysql client (DELIMITER is a client command).
CREATE DATABASE IF NOT EXISTS notes_scratch; USE notes_scratch;
DROP TABLE IF EXISTS items; DROP TABLE IF EXISTS audit;
CREATE TABLE items (id INT PRIMARY KEY, qty INT NOT NULL) ENGINE=InnoDB;
CREATE TABLE audit (id INT AUTO_INCREMENT PRIMARY KEY, item_id INT, old_qty INT, new_qty INT,
                    at DATETIME DEFAULT CURRENT_TIMESTAMP) ENGINE=InnoDB;
INSERT INTO items VALUES (1, 10);

DELIMITER $$

-- Stored procedure: reusable server-side logic
CREATE PROCEDURE add_stock(IN p_id INT, IN p_amount INT)
BEGIN
  UPDATE items SET qty = qty + p_amount WHERE id = p_id;
END$$

-- Trigger: runs automatically on a data change
CREATE TRIGGER items_audit AFTER UPDATE ON items
FOR EACH ROW
BEGIN
  INSERT INTO audit (item_id, old_qty, new_qty) VALUES (OLD.id, OLD.qty, NEW.qty);
END$$

DELIMITER ;

CALL add_stock(1, 5);
SELECT qty FROM items WHERE id = 1;                      -- 15
SELECT item_id, old_qty, new_qty FROM audit;             -- 1 | 10 | 15

-- Event: cron inside MySQL (event_scheduler is ON by default in 8.0)
CREATE EVENT purge_audit
  ON SCHEDULE EVERY 1 DAY
  DO DELETE FROM audit WHERE at < NOW() - INTERVAL 30 DAY;
SHOW EVENTS;

DROP EVENT purge_audit; DROP TRIGGER items_audit; DROP PROCEDURE add_stock;
DROP DATABASE notes_scratch;
