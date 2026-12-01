// GrpcDemo.js - gRPC with @grpc/grpc-js + @grpc/proto-loader (no code generation).
// Server and client in one file on loopback. Shows: unary call, server streaming, gRPC status codes.
// Run: npm install && node GrpcDemo.js
const path = require("path");
const grpc = require("@grpc/grpc-js");
const protoLoader = require("@grpc/proto-loader");

// ---- 1. Load the contract (.proto) at runtime ----
const definition = protoLoader.loadSync(path.join(__dirname, "drinks.proto"), { keepCase: true, defaults: true });
const { coffee } = grpc.loadPackageDefinition(definition);

// ---- 2. Server: implement each rpc as a function ----
const drinks = [{ id: 1, name: "Latte", price: 4.5 }, { id: 2, name: "Espresso", price: 3 }];

const server = new grpc.Server();
server.addService(coffee.DrinkService.service, {
  // unary: (call, callback)
  GetDrink: (call, callback) => {
    const drink = drinks.find((d) => d.id === call.request.id);
    if (!drink) return callback({ code: grpc.status.NOT_FOUND, message: `drink ${call.request.id} not found` });
    callback(null, drink);
  },
  // server streaming: write many messages, then end
  ListDrinks: (call) => {
    drinks.forEach((d) => call.write(d));
    call.end();
  },
});

server.bindAsync("127.0.0.1:0", grpc.ServerCredentials.createInsecure(), (err, port) => {
  if (err) throw err;
  server.start?.(); // needed on older grpc-js, harmless/not needed on newer versions

  // ---- 3. Client: generated stub with the same method names ----
  const client = new coffee.DrinkService(`127.0.0.1:${port}`, grpc.credentials.createInsecure());

  client.GetDrink({ id: 1 }, (e1, drink) => {
    console.log("1. unary GetDrink(1)      ->", e1 ? e1.message : drink);

    client.GetDrink({ id: 99 }, (e2) => {
      console.log("2. unary GetDrink(99)     ->", `code=${e2.code} (NOT_FOUND=${grpc.status.NOT_FOUND}) message="${e2.details}"`);

      const stream = client.ListDrinks({});
      const received = [];
      stream.on("data", (d) => received.push(d.name));
      stream.on("end", () => {
        console.log("3. server streaming       ->", received.join(", "));
        client.close();
        server.tryShutdown(() => console.log("done"));
      });
    });
  });
});
