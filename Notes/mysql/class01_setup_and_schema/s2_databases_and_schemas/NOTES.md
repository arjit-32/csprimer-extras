# Databases & Schemas

## 1. Terms
- In MySQL, `DATABASE` and `SCHEMA` are **synonyms** (unlike PostgreSQL, where a schema lives inside a database).
- One server holds many databases; one app usually gets one database.

## 2. Commands
```sql
CREATE DATABASE IF NOT EXISTS shop CHARACTER SET utf8mb4;
USE shop;
SHOW CREATE DATABASE shop;
DROP DATABASE shop;              -- irreversible
SELECT * FROM other_db.some_table;   -- cross-database reference
```

## 3. Charset & collation
- 8.0 default is `utf8mb4` / `utf8mb4_0900_ai_ci` (`ci` = case-insensitive, so `'a' = 'A'`).
- `utf8mb4` is real UTF-8 (emoji OK). The legacy `utf8` alias is only 3 bytes: avoid.

## Gotchas
- `DROP DATABASE` deletes every table in it, with no confirmation.
- Case-insensitive comparisons are the default: `WHERE name = 'asha'` matches `Asha`.
- Table-name case sensitivity depends on the OS (Linux yes, Windows no): keep names lowercase.
