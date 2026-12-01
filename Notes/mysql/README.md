# MySQL & Prisma Notes

Short notes with one demo per topic. Each topic folder has a `NOTES.md` (quick reference) and one demo file. The long-form articles (`sql-*.md`) stay in this folder until the notes are reviewed.

## Roadmap

| Class | Module | Topics |
| :--- | :--- | :--- |
| **00** | `class00_sample_data` | Shared sample schema (`users`, `products`, `orders`, `order_items`, `employees`) |
| **01** | `class01_setup_and_schema` | Setup & CLI, Databases & Schemas, Data Types, Table Design & Constraints, Foreign Keys |
| **02** | `class02_querying` | CRUD, SELECT, Joins, Aggregations, Subqueries, Window Functions, CTEs |
| **03** | `class03_performance_and_integrity` | Indexing & EXPLAIN (incl. query performance), Transactions & Isolation, Views |
| **04** | `class04_advanced` | Partitioning, Stored Procedures / Triggers / Events, Storage Engines (know they exist) |
| **05** | `class05_prisma` | ORM Concepts, Prisma Cheat Sheet |

## How to run

MySQL 8 is assumed. Easiest server: `docker run --name mysql -e MYSQL_ROOT_PASSWORD=secret -p 3306:3306 -d mysql:8`.

```bash
cd Notes/mysql
mysql -h 127.0.0.1 -u root -p < class00_sample_data/schema.sql          # (re)creates database notes_shop
mysql -h 127.0.0.1 -u root -p < class02_querying/s3_joins/joins.sql      # run any demo
```

- Class 02 and the Views/Indexing demos use `notes_shop`; re-run `schema.sql` to reset data after demos that change it.
- Class 01, Transactions and Class 04 demos create and drop their own `notes_scratch` database.
- Expected output is in `--` comments next to each query.
- Class 04 `routines.sql` uses `DELIMITER`: run it from the `mysql` client prompt (`source routines.sql`) or with the `mysql` CLI as above.
- Class 05: `cd class05_prisma/s2_prisma_cheatsheet && npm install && npx prisma migrate dev` (needs a MySQL server and `DATABASE_URL` in `.env`). `orm_demo.js` runs with plain `node`.

## Verification status (honest)

No MySQL server or npm install was available when writing these. So:

| Demo | Status |
| :--- | :--- |
| `class00_sample_data/schema.sql` | Loaded in SQLite via a small translation shim (strips `AUTO_INCREMENT`, `ENGINE=`, `CREATE DATABASE`/`USE`). `AUTO_INCREMENT`, `ENGINE`, `CHECK` are MySQL syntax, read-checked only. |
| class02 all 7 demos | Executed in SQLite (3.46) on the sample data and the expected-output comments compared with the result, **except** the MySQL-only statements inside them: `LAST_INSERT_ID()`, `INSERT ... AS new ON DUPLICATE KEY UPDATE` (crud), error-1093 note (subqueries, comment only). `AVG` shows more decimals in MySQL (e.g. `106.6667`), as written in the comments. |
| `class01/s4_table_design_and_constraints`, `s5_foreign_keys` | Executed in SQLite (except `ALTER TABLE ... ADD COLUMN ... DEFAULT CURRENT_TIMESTAMP`, SQLite limitation). Error codes in comments (1062, 1048, 3819, 1452) are from MySQL knowledge, not run. |
| `class03/s3_views` | Executed in SQLite (`CREATE OR REPLACE VIEW` left in a comment). |
| `class01/s1_setup_and_cli`, `s2_databases_and_schemas`, `s3_data_types` | **MySQL-only, not executed** (SHOW/DESCRIBE, ENUM, JSON, UUID functions). |
| `class03/s1_indexing_and_explain`, `s2_transactions` | **MySQL-only, not executed.** `EXPLAIN` output depends on server and data size (the sample tables are tiny, so the optimizer may scan anyway). |
| `class04` all 3 demos | **MySQL-only, not executed** (partitioning, procedures/triggers/events with `DELIMITER`, `SHOW ENGINES`). |
| `class05/s1_orm_concepts/orm_demo.js` | Ran with `node`. |
| `class05/s2_prisma_cheatsheet/prisma_demo.js` | `node --check` (syntax) only. `schema.prisma` and `package.json` were not validated with the Prisma CLI. Prisma 6 style; Prisma 7 differs (check the official docs). |
