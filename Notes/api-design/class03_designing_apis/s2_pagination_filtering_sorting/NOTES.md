# Pagination, Filtering & Sorting

## 1. Offset vs Cursor (Keyset)
| | Offset | Cursor / keyset |
|---|---|---|
| Request | `?limit=10&offset=20` | `?limit=10&after=<last id>` |
| Query | `LIMIT 10 OFFSET 20` | `WHERE id > :after ORDER BY id LIMIT 10` |
| Jump to page N | yes | no |
| Inserts/deletes mid-paging | skips or repeats items | stable |
| Deep pages | slow (DB scans skipped rows) | fast with an index |

- Offset: fine for small, static data. Cursor: feeds, large or fast-changing data.
- Keyset needs a **unique, ordered** key. For non-unique sorts use `(created_at, id)`.
- Make the cursor opaque (base64) so you can change it later.

## 2. Response Shape
```
Link: </items?after=10&limit=10>; rel="next"
```
```json
{ "data": [ ... ], "next_cursor": "10" }
```
- Always enforce a **max page size** (e.g. 100) and a default.

## 3. Filtering and Sorting
- Filter: `?status=active&price_gte=10`. Sort: `?sort=-created_at,name` (`-` = descending).
- Allow-list sortable/filterable fields; never pass raw input into SQL (injection, unindexed scans).

Demo: `node PaginationDemo.js`
