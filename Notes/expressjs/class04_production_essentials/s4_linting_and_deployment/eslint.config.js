// Minimal flat config. Needs: npm i -D eslint @eslint/js globals
const js = require("@eslint/js");
const globals = require("globals");

module.exports = [
  js.configs.recommended,
  { languageOptions: { sourceType: "commonjs", globals: globals.node } },
];
