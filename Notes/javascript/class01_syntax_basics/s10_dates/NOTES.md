# Dates

## 1. Create
```js
new Date();                      // now
new Date(2024, 1, 29);           // local time, month is 0-based (1 = Feb)
new Date("2024-02-29T10:00:00Z"); // ISO string (UTC with Z)
new Date(0);                     // ms since 1970-01-01 UTC
Date.now();                      // current ms timestamp
```

## 2. Read
`getFullYear()`, `getMonth()` (0-11), `getDate()` (day 1-31), `getDay()` (0=Sun), `getHours()`, `getTime()`.
UTC variants: `getUTCHours()` etc.

## 3. Output
- `toISOString()` -> UTC, stable, good for storage/APIs.
- `toLocaleDateString("en-GB")` -> human format.

## 4. Gotchas
- Months are 0-based; days are 1-based.
- `getDay()` is weekday, `getDate()` is day of month.
- `"2024-02-29"` (date only) parses as UTC; `"2024-02-29T10:00"` as local time.
- Invalid input gives `Invalid Date` (`isNaN(d)` is true), not an error.
- Subtracting dates gives milliseconds: `d2 - d1`.
- `Date` is mutable (`setDate(...)`).
