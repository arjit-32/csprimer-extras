# Setup & CLI

## 1. What MySQL is
- Relational database server: data lives in tables (rows/columns), queried with SQL.
- You run a **server** (`mysqld`) and talk to it with a **client** (`mysql` CLI, Workbench, or your app's driver).
- Default port `3306`. Easiest local install: Docker.
```bash
docker run --name mysql -e MYSQL_ROOT_PASSWORD=secret -p 3306:3306 -d mysql:8
mysql -h 127.0.0.1 -u root -p          # prompts for the password
```

## 2. Useful commands
| Command | Does |
|---|---|
| `SHOW DATABASES;` / `USE db;` | list / select a database |
| `SHOW TABLES;` / `DESCRIBE t;` | list tables / show columns |
| `SELECT VERSION();` | server version |
| `mysql -u root -p < file.sql` | run a script |
| `\G` after a query | vertical output |

## 3. Defaults to know
- `autocommit` = ON, `sql_mode` includes `ONLY_FULL_GROUP_BY` and strict mode, default isolation `REPEATABLE READ`, charset `utf8mb4`.

## Gotchas
- Don't use `root` from your app: create a user with only the privileges it needs.
- Statements end with `;` in the client; forgetting it leaves the `->` prompt waiting.
