// `@tochii/osb-sdk-wasm/async` - load the WASM runtime through the asynchronous
// loader (`osb_wasm_async.js`, which compiles with `WebAssembly.compile()`).
// Call `await initialize()` before constructing an IO host or using any runtime
// API, then import the normal host subpaths (`/node`, `/browser`) as needed.
export {
  initializeWasm as initialize,
  initializeWasm as init,
} from '../runtime/wasm.js';

export * from '../index.js';
