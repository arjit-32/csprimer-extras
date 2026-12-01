# HTTP Requests & Error Handling

## 1. XMLHttpRequest (legacy, browser)
- Event/callback based, no promises. Still works; mostly replaced by fetch.

```js
const xhr = new XMLHttpRequest();
xhr.open("GET", url);
xhr.onload = () => {
  if (xhr.status >= 200 && xhr.status < 300) console.log(JSON.parse(xhr.responseText));
  else console.error("HTTP", xhr.status);
};
xhr.onerror = () => console.error("network error");
xhr.send();
```

## 2. fetch (modern, built into browsers and Node 18+)
- Returns a promise of a `Response`; body read with `await res.json()` (also a promise).
- **Rejects only on network failure** (DNS, refused, offline). 404/500 still *resolve*: check `res.ok`.

```js
const res = await fetch(url);
if (!res.ok) throw new Error(`HTTP ${res.status}`);
const data = await res.json();
```

## 3. Axios (third-party, `npm i axios`)
- Promise-based; **rejects on non-2xx** (`error.response.status`), auto-parses JSON into `res.data`.
- Uses XHR in browsers, Node `http` on the server.

```js
try { const { data } = await axios.get(url); }
catch (e) { console.error(e.message); }
```

## 4. Error Handling by Style
| Style | How |
|---|---|
| Callback | `cb(err, data)`; check `err` first. A `throw` inside an async callback can't be caught by an outer `try/catch`. |
| Promise | `reject(new Error(..))`, handle with `.catch()` |
| async/await | `throw` = rejection; `try/catch` around `await` |

## 5. Gotchas
- Forgetting `res.ok` check with fetch is the classic bug.
- `res.json()` throws if the body is not JSON.
- Throw `Error` objects, not strings (you get a stack trace).
- fetch has no built-in timeout: use `AbortSignal.timeout(ms)`.

Demo: `node HttpDemo.js` (starts its own local server, then closes it)
