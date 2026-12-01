// Run: node NetworkPerformanceDemo.js
// Shows: request time with/without handshakes, and bandwidth-delay product

const rttMs = 50;
const tcp = 1 * rttMs;     // TCP handshake: 1 RTT
const tls13 = 1 * rttMs;   // TLS 1.3 handshake: 1 RTT
const request = 1 * rttMs; // request + response: 1 RTT
const server = 20;         // server processing, ms

console.log("RTT:", rttMs, "ms, server time:", server, "ms");
console.log("1. fresh HTTPS connection:", tcp + tls13 + request + server, "ms");
console.log("2. reused connection     :", request + server, "ms");
console.log("3. 10 sequential calls, reused:", 10 * (request + server), "ms");

const mbit = 100;
const bytesPerSec = (mbit * 1e6) / 8;
const bdp = bytesPerSec * (rttMs / 1000);
console.log(`4. BDP = ${mbit} Mbit/s x ${rttMs} ms = ${bdp} bytes (${bdp / 1000} KB)`);
console.log("5. window 64 KB max throughput:", ((64000 / (rttMs / 1000)) * 8 / 1e6).toFixed(1), "Mbit/s");
