// `@tochii/osb-sdk-wasm/async/browser` - the browser in-memory IO host and
// media surface with the asynchronous WASM initializer. Await `initialize()`
// before creating a BrowserIO host or invoking a runtime operation.
export {
  initializeWasm as initialize,
  initializeWasm as init,
} from '../runtime/wasm.js';

export * from '../browser/index.js';
