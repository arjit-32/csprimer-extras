# Buffers

## 1. What
- Fixed-size chunk of raw bytes (a `Uint8Array` subclass, memory outside the V8 heap).
- Used for files, sockets, binary formats, encodings.

## 2. Create
```js
Buffer.alloc(10);              // zero-filled
Buffer.allocUnsafe(10);        // faster, may contain old memory: overwrite before use
Buffer.from("Hello");          // UTF-8
Buffer.from([0x48, 0x69]);     // from bytes
```

## 3. Convert
```js
buf.toString("utf8" | "hex" | "base64");
Buffer.from("SGVsbG8=", "base64").toString(); // "Hello"
```

## 4. Gotchas
- Cannot grow: `buf.write("World", 1)` on a 5-byte buffer gives `"HWorl"` (truncated).
- Length is **bytes**, not characters: `Buffer.byteLength("é")` is 2.
- Compare with `buf.equals(other)`, not `===`. Join with `Buffer.concat([a, b])`.

Demo: `node BufferDemo.js`
