# @tochii/osb-sdk-wasm

docs: [osbtk.tochi.moe](https://osbtk.tochi.moe)
github: [tochiResources/osb-toolkit](https://github.com/tochiResources/osb-toolkit)

## Entry points

| Import                               | What it is                                          |
| ------------------------------------ | --------------------------------------------------- |
| `@tochii/osb-sdk-wasm`               | The runtime (same as `/runtime`).                   |
| `@tochii/osb-sdk-wasm/async`         | The runtime with an asynchronous WASM initializer.  |
| `@tochii/osb-sdk-wasm/async/node`    | The Node host with the asynchronous initializer.    |
| `@tochii/osb-sdk-wasm/async/browser` | The browser host with the asynchronous initializer. |
| `@tochii/osb-sdk-wasm/runtime`       | The runtime.                                        |
| `@tochii/osb-sdk-wasm/node`          | The Node filesystem host.                           |
| `@tochii/osb-sdk-wasm/browser`       | The browser (in-memory) filesystem host.            |
| `@tochii/osb-sdk-wasm/types[/...]`   | Types only.                                         |

The WASM binary loads on the first runtime call. The synchronous loader throws
an error listing every tried candidate and each candidate's real failure.

### Asynchronous loading

Hosts such as Adobe CEP/NW.js reject synchronous `WebAssembly.Module`
compilation of binaries over 4 KiB on the main thread. The build emits
`wasm/osb_wasm_async.js` alongside `osb_wasm.js`; it uses `WebAssembly.compile()`
instead. The `/async` entry points load that module and let you await the
initializer before creating an IO host:

```ts
import { Engine, initialize } from '@tochii/osb-sdk-wasm/async';
await initialize();
Engine.version();
```

`initialize` / `init` resolve once the WASM runtime is ready; all subsequent
sync runtime calls work normally.

## Module formats

Every entry point ships as ESM (`dist/*.js`, through `import`) and CommonJS
(`dist/*.cjs`, through `require`), each with its own type declarations
(`.d.ts` / `.d.cts`). Tools that match neither condition get the ESM build.

Load the package through one format per process. An app that both `import`s and
`require`s it gets two copies, each with its own WASM runtime.

## WASM build

The published `wasm/` build is restricted to WebAssembly 1.0 (MVP), so it loads
on Node 12+, including Adobe CEP 10 / 11 panels. It is compiled with
`-C target-cpu=mvp` on nightly Rust with `-Zbuild-std`, because the prebuilt
standard library already uses newer WebAssembly features. The API is the same as
a full-feature build: the restriction only changes which instructions the
compiler may emit.

### Building the full-feature WASM locally

A build with every WebAssembly feature rustc enables by default (reference
types, multi-value, bulk memory, sign extension, non-trapping float-to-int) needs
Node 17+ (V8 9.6+) and is never published. To use it, build it into this
package's `wasm/` from a checkout of the repository:

```sh
yarn workspace @tochii/osb-sdk-wasm build:wasm --full --release
```

WASM builds default to the debug profile; add `--release` (or run
`yarn workspace @tochii/osb-sdk-wasm build:wasm:release`) only when you need a
release/optimized build.

`yarn workspace @tochii/osb-sdk-wasm build:wasm` builds the debug profile;
`yarn workspace @tochii/osb-sdk-wasm build:wasm:release` builds the release
profile. Only build for release when needed.

### Integers and memory

The build targets `wasm32`, which describes the address width, not the integer width:

- 64-bit integers (`i64`/`u64`) and doubles work normally inside the engine;
  64-bit integer instructions are part of WebAssembly 1.0.
- Every call crosses between JavaScript and WebAssembly as a JSON string, so no
  raw 64-bit integer crosses that boundary and no BigInt support is needed.
  Numbers in that JSON are JavaScript numbers: integers are exact up to 2^53
  (`Number.MAX_SAFE_INTEGER`).
- Pointers are 32-bit, so the engine's memory is capped at 4 GiB. Node 12's V8
  caps a WebAssembly memory at 2 GiB (4 GiB arrived in V8 8.3), so Node 12 has
  the lower cap.

### Speed

The published (MVP) build against the full-feature build, measured on the same
operations (Node 26.7, Windows x64, AMD
Ryzen 7 1800X). Each figure is the median of 5 alternating processes, each
reporting the median of 7 runs after a warm-up:

| Operation                                           | full     | MVP      | MVP vs full |
| --------------------------------------------------- | -------- | -------- | ----------- |
| Module load                                         | 20 ms    | 19 ms    | ≈ same      |
| `Parsing.parseOsb` (4,000 sprites, 96,000 commands) | 85.8 ms  | 91.5 ms  | +6.6%       |
| `Diagnostics.diagnoseOsb` (same storyboard)         | 96.9 ms  | 105.0 ms | +8.4%       |
| `Optimize.optimizeOsb` (same storyboard)            | 193.9 ms | 189.3 ms | −2.4%       |
| 20,000 small live-runtime `exec` calls              | 121.1 ms | 113.3 ms | −6.4%       |
| `Generator.generateScene` (3D golden corpus × 20)   | 11.0 ms  | 10.4 ms  | −5.5%       |
| Binary size (`osb_wasm_bg.wasm`)                    | 9.57 MB  | 9.33 MB  | −2.5%       |

Text-heavy parsing and diagnostics run up to about 8% slower on the MVP build,
where `memory.copy`/`memory.fill` become loops; the other operations are as fast
or faster. The MVP build also compiles in a fraction of the time, which is why it
is the only published build.

## Node version

- **Node 22.5 or newer** (`engines`) runs the published ESM and CommonJS builds as is. The loader
  reaches `node:module`/`node:fs` through `process.getBuiltinModule` (Node 22.3+),
  so there is no static `node:` import.
- **Older Node hosts** (Node 12+) load the runtime when the package is bundled
  and transpiled for the host, such as Adobe CEP panels with Node enabled and
  their Node workers. Without
  `process.getBuiltinModule` the loader uses the host's CommonJS `require`: a
  CommonJS bundle's module `require`, the global `require`, or CEP's
  `cep_node.require`.
- A bundle that ships `osb_wasm.js` (and its `osb_wasm_bg.wasm`) away from the
  package layout sets the path before the first runtime call:

  ```js
  globalThis.__osbtk_wasm_path = '/absolute/path/to/osb_wasm.js';
  // or preload the module yourself:
  globalThis.__osbtk_wasm = require('/absolute/path/to/osb_wasm.js');
  ```

  The async loader has matching `__osbtk_wasm_async_path` for
  `osb_wasm_async.js` (it also derives the async path from `__osbtk_wasm_path`).

- Browsers use the `@tochii/osb-sdk-wasm/browser` host for I/O; the stateless
  runtime itself needs a Node-capable host.
