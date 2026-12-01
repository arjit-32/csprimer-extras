# Storage Engines (know it exists)

## 1. Overview
The engine decides how a table is stored and which features it has. **Use InnoDB** (default since 5.5).

| Engine | Transactions | FKs | Row locks | Note |
|---|---|---|---|---|
| InnoDB | yes | yes | yes | default, crash-safe, clustered by primary key |
| MyISAM | no | no | table lock | legacy, not crash-safe |
| MEMORY | no | no | table lock | RAM only, temp data |
| ARCHIVE | no | no | - | compressed, insert/select only |

## 2. Check / set
```sql
SHOW ENGINES;
CREATE TABLE t (id INT PRIMARY KEY) ENGINE=InnoDB;
```

## Gotchas
- Transactions and foreign keys silently do nothing on non-InnoDB tables.
- Spot a legacy MyISAM table in an old schema? Migrate it: `ALTER TABLE t ENGINE=InnoDB;`.
