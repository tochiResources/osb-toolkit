# @tochii/osb-sdk-wasm

docs: [osb-toolkit.tochi.moe](https://osb-toolkit.tochi.moe)
github: [tochiResources/osb-toolkit](https://github.com/tochiResources/osb-toolkit)

## Node version

- **Node 22.5 or newer** (`engines`) runs the published ESM build as is. The loader
  reaches `node:module`/`node:fs` through `process.getBuiltinModule` (Node 22.3+),
  so there is no static `node:` import.
- **Older Node hosts** (12.2+), such as Adobe CEP panels with Node enabled and their
  Node workers, load the runtime when the package is bundled and transpiled for
  the host. Without `process.getBuiltinModule` the loader uses the host's CommonJS
  `require`: a CommonJS bundle's module `require`, the global `require`, or CEP's
  `cep_node.require`.
- A bundle that ships `wasm/osb_wasm.js` (and its `osb_wasm_bg.wasm`) away from the
  package layout sets the path before the SDK loads:

  ```js
  globalThis.__osbtk_wasm_path = '/absolute/path/to/osb_wasm.js';
  // or preload the module yourself:
  globalThis.__osbtk_wasm = require('/absolute/path/to/osb_wasm.js');
  ```

- Browsers use the `@tochii/osb-sdk-wasm/browser` host for I/O; the stateless
  runtime itself needs a Node-capable host.
