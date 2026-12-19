# @tochii/osb-sdk-js

docs: [osbtk.tochi.moe](https://osbtk.tochi.moe)
github: [tochiResources/osb-toolkit](https://github.com/tochiResources/osb-toolkit)

## Entry points

Every entry point exports the same SDK. They differ in the IO hosts they install
and the WASM build they run on:

| Import                       | IO hosts                                               | WASM build |
| ---------------------------- | ------------------------------------------------------ | ---------- |
| `@tochii/osb-sdk-js`         | Node and browser                                       | full       |
| `@tochii/osb-sdk-js/node`    | Node, plus the in-memory host (`filesystem: 'memory'`) | full       |
| `@tochii/osb-sdk-js/browser` | browser (in-memory) only                               | full       |
| `@tochii/osb-sdk-js/compat`  | Node and browser                                       | compat     |
| `@tochii/osb-sdk-js/core`    | Node and browser (the non-runtime stateless API)       | full       |

The main entry point imports none of `/node`, `/browser` or `/compat`, so a bundle
ships only the hosts and the WASM build of the entry point it imports. A process
runs one WASM build: import `/compat` before the first SDK call.

## WASM builds

`@tochii/osb-sdk-js` runs on `@tochii/osb-sdk-wasm`, which ships two builds of the
same engine with the same API:

| Build              | WebAssembly features                                                                 | Minimum host                     |
| ------------------ | ------------------------------------------------------------------------------------ | -------------------------------- |
| full (default)     | reference types, multi-value, bulk memory, sign extension, non-trapping float-to-int | Node 17+ (V8 9.6+)               |
| compat (`/compat`) | WebAssembly 1.0 (MVP) only                                                           | Node 12+, e.g. Adobe CEP 10 / 11 |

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

Text-heavy parsing and diagnostics run up to about 8% slower on the compat build;
the other operations are within run-to-run noise. Use the full build wherever the
host supports it.

## Node version

- **Node 22.5 or newer** (`engines`) runs the published ESM build as is.
- **Older Node hosts** work when both packages are bundled and transpiled for the
  host: Node 17+ with the default entry points, Node 12+ with `/compat` (such as
  Adobe CEP panels with Node enabled). The runtime then loads through the host's
  CommonJS `require`. See the
  [`@tochii/osb-sdk-wasm` README](../wasm/README.md#node-version) for the
  `__osbtk_wasm_path` override a bundle needs when it ships the WASM files elsewhere.
