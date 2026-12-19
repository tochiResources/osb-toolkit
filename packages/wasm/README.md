# @tochii/osb-sdk-wasm

docs: [osbtk.tochi.moe](https://osbtk.tochi.moe)
github: [tochiResources/osb-toolkit](https://github.com/tochiResources/osb-toolkit)

## Entry points

| Import                             | What it is                                                  |
| ---------------------------------- | ----------------------------------------------------------- |
| `@tochii/osb-sdk-wasm`             | The runtime on the full WASM build (same as `/runtime`).    |
| `@tochii/osb-sdk-wasm/runtime`     | The runtime on the full WASM build.                         |
| `@tochii/osb-sdk-wasm/compat`      | The same runtime API on the WebAssembly 1.0 (compat) build. |
| `@tochii/osb-sdk-wasm/node`        | The Node filesystem host.                                   |
| `@tochii/osb-sdk-wasm/browser`     | The browser (in-memory) filesystem host.                    |
| `@tochii/osb-sdk-wasm/types[/...]` | Types only.                                                 |

No entry point imports `/compat`, so a bundle that does not use it never ships it.
The WASM binary loads on the first runtime call, and a process uses one build:
import `/compat` before that first call.

## WASM builds

The package ships two builds of the same Rust engine, with the same API:

| Build              | Directory      | WebAssembly features                                                                 | Minimum host                     |
| ------------------ | -------------- | ------------------------------------------------------------------------------------ | -------------------------------- |
| full (default)     | `wasm/`        | reference types, multi-value, bulk memory, sign extension, non-trapping float-to-int | Node 17+ (V8 9.6+)               |
| compat (`/compat`) | `wasm-compat/` | WebAssembly 1.0 (MVP) only                                                           | Node 12+, e.g. Adobe CEP 10 / 11 |

The compat build is compiled with `-C target-cpu=mvp` on nightly Rust with
`-Zbuild-std`, because the prebuilt standard library already uses the newer
features. It passes no 64-bit integers between JavaScript and WebAssembly, so it
needs no BigInt integration either.

### Speed

Measured on the same operations with both builds (Node 26.7, Windows x64, AMD
Ryzen 7 1800X). Each figure is the median of 5 alternating processes, each
reporting the median of 7 runs after a warm-up:

| Operation                                           | full     | compat   | compat vs full |
| --------------------------------------------------- | -------- | -------- | -------------- |
| Module load                                         | 20 ms    | 19 ms    | ≈ same         |
| `Parsing.parseOsb` (4,000 sprites, 96,000 commands) | 85.8 ms  | 91.5 ms  | +6.6%          |
| `Diagnostics.diagnoseOsb` (same storyboard)         | 96.9 ms  | 105.0 ms | +8.4%          |
| `Optimize.optimizeOsb` (same storyboard)            | 193.9 ms | 189.3 ms | −2.4%          |
| 20,000 small live-runtime `exec` calls              | 121.1 ms | 113.3 ms | −6.4%          |
| `Generator.generateScene` (3D golden corpus × 20)   | 11.0 ms  | 10.4 ms  | −5.5%          |
| Binary size (`osb_wasm_bg.wasm`)                    | 9.57 MB  | 9.33 MB  | −2.5%          |

Text-heavy parsing and diagnostics run up to about 8% slower on the compat build,
where `memory.copy`/`memory.fill` become loops. The other operations are within
run-to-run noise. Use the full build wherever the host supports it.

## Node version

- **Node 22.5 or newer** (`engines`) runs the published ESM build as is. The loader
  reaches `node:module`/`node:fs` through `process.getBuiltinModule` (Node 22.3+),
  so there is no static `node:` import.
- **Older Node hosts** load the runtime when the package is bundled and transpiled
  for the host: Node 17+ with the full build, Node 12+ with `/compat` (such as
  Adobe CEP panels with Node enabled and their Node workers). Without
  `process.getBuiltinModule` the loader uses the host's CommonJS `require`: a
  CommonJS bundle's module `require`, the global `require`, or CEP's
  `cep_node.require`.
- A bundle that ships `osb_wasm.js` (and its `osb_wasm_bg.wasm`) away from the
  package layout sets the path before the first runtime call. Point it at the
  build the bundle uses (`wasm/` or `wasm-compat/`):

  ```js
  globalThis.__osbtk_wasm_path = '/absolute/path/to/osb_wasm.js';
  // or preload the module yourself:
  globalThis.__osbtk_wasm = require('/absolute/path/to/osb_wasm.js');
  ```

- Browsers use the `@tochii/osb-sdk-wasm/browser` host for I/O; the stateless
  runtime itself needs a Node-capable host.
