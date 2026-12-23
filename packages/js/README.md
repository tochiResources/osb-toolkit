# @tochii/osb-sdk-js

docs: [osbtk.tochi.moe](https://osbtk.tochi.moe)
github: [tochiResources/osb-toolkit](https://github.com/tochiResources/osb-toolkit)

## Entry points

Every entry point exports the same SDK. They differ in the bridge and the IO
contexts they install:

| Import                             | Bridge / IO contexts                                                           |
| ---------------------------------- | ------------------------------------------------------------------------------ |
| `@tochii/osb-sdk-js`               | WASM bridge, Node and browser                                                  |
| `@tochii/osb-sdk-js/async`         | WASM bridge, Node and browser, with an async WASM initializer                  |
| `@tochii/osb-sdk-js/async/node`    | WASM bridge, Node plus memory, with an async WASM initializer                  |
| `@tochii/osb-sdk-js/async/browser` | WASM bridge, browser (in-memory), with an async WASM initializer               |
| `@tochii/osb-sdk-js/node`          | WASM bridge, Node plus the in-memory host (`filesystem: 'memory'`)             |
| `@tochii/osb-sdk-js/native`        | native `osb-native-js` FFI bridge, native filesystem only (requires the addon) |
| `@tochii/osb-sdk-js/browser`       | WASM bridge, browser (in-memory) only                                          |
| `@tochii/osb-sdk-js/core`          | WASM bridge, Node and browser (the non-runtime stateless API)                  |

The main entry point imports neither `/node`, `/native` nor `/browser`, so a
bundle ships only the hosts of the entry point it imports.

No default client singleton is created on import. Call `createClient()` from a
synchronous entry point (or `await createClient()` from an `/async` entry point)
to create a client instance explicitly; the generated stateless classes can also
be used directly without creating a client.

### Native FFI entry

`@tochii/osb-sdk-js/native` uses the `osb-native-js` Node-API native
library (`crates/osb-native-js`, built on the Rust `osb-sdk`) for synchronous
calls directly into the native engine, avoiding the JS/memory/native file IO
bridge. The library is a regular native shared library (`osb_native_js.dll` on
Windows, `osb_native_js.so` on Linux, `osb_native_js.dylib` on macOS), loaded
with `process.dlopen`. Its IO context is the native filesystem; there is no
WASM/browser fallback on this entry point.

Importing it without an installed native library for the current platform throws
`OSBTK_NATIVE_ADDON_UNAVAILABLE`. If the library exists but cannot be loaded
(for example a corrupt file, wrong architecture or missing system dependency),
the compiler/loader error is preserved as `cause` on an
`OSBTK_NATIVE_ADDON_LOAD_FAILED` error together with the attempted `path`. A
library that loads but does not export the expected SDK functions throws
`OSBTK_NATIVE_ADDON_INVALID`. To use a downloaded or local build, set
`OSBTK_NATIVE_PATH` or `OSBTK_NATIVE_ADDON` to its path (relative paths are
resolved from the process working directory).

The native library is not bundled in the npm tarball. The package's `postinstall`
script installs the version- and target-suffixed artifact for the current
platform (`osb_native_js-<version>-<platform>-<arch>.dll`/`.so`/`.dylib`) into
`native/<platform>-<arch>/osb_native_js.dll`/`.so`/`.dylib`. It first looks in the
repository's `libs/native/` directory when the package is used from a checkout,
then downloads the matching artifact from the GitHub releases page. Supported
targets are `windows-x64`, `windows-x86`, `windows-arm64`, `linux-x64`,
`linux-x86`, `linux-arm64`, `linux-arm`, `macos-x64` and `macos-arm64`. Set
`OSBTK_NATIVE_URL` to override the download URL or
`OSBTK_SKIP_NATIVE_POSTINSTALL=1` to skip installation.

To let the `postinstall` script run when installing the package (required for
`@tochii/osb-sdk-js/native`), allow install scripts in your package manager:
for Yarn 4 set `enableScripts: true` in `.yarnrc.yml`, for pnpm 10 approve the
`@tochii/osb-sdk-js` build (`pnpm approve-builds` or
`onlyBuiltDependencies`), and for npm avoid `--ignore-scripts`. You can also
download the desired file manually from the GitHub release into
`libs/native/` (and rebuild the package/install hook) or point
`OSBTK_NATIVE_PATH` at it.

### Progress callbacks

Every generated export/import client method accepts an optional
`onProgress(event)` callback in its options object. This includes storyboard
video/GIF/frame exports, media extraction/encoding, storyboard/beatmap/archive
import/export, project pack/unpack, After Effects document reads and writes,
asset copies and runtime storyboard imports.

```ts
import { createClient } from '@tochii/osb-sdk-js';

const client = createClient();
await client.media.exportStoryboardVideo(text, mapsetDir, output, 1280, 720, {
  fps: 60,
  onProgress(event) {
    // { operation, phase, current, total?, fraction?, percent?, message?, done }
    console.log(`${event.operation} ${event.phase} ${event.percent?.toFixed(1) ?? 0}%`);
  },
});
```

Events carry the bridge `operation`, the current `phase` (`start`, `parse`,
`render`, `encode`, `export`, `pack`, `unpack`, `write`, `complete`, ...),
`current` and optional `total` units, normalized `fraction` (0..1) and `percent`
(0..100), an optional `message` naming the layer, sprite, animation, sample,
composition or asset currently being processed, and `done: true` on the final
event. The same callback works through the WASM, Node host and `/native` FFI
entries; the stateless `@tochii/osb-sdk-wasm` functions accept `onProgress` on
their request objects.

### Asynchronous loading

On hosts that block synchronous WebAssembly compilation on the main thread
(Adobe CEP/NW.js binaries over 4 KiB), use an `/async` entry point. It loads
`osb_wasm_async.js`, which compiles through `WebAssembly.compile()`:

```ts
import { createClient } from '@tochii/osb-sdk-js/async';

const client = await createClient();
console.log(client.version());
```

`initialize()` / `init()` await the WASM runtime before creating a client. The
async entries never eagerly create a client; `createClient` (alias
`createClientAsync`) resolves to the same client shape as the matching
synchronous entry point.

## Module formats

Every entry point ships as ESM (`dist/*.js`, through `import`) and CommonJS
(`dist/*.cjs`, through `require`), each with its own type declarations
(`.d.ts` / `.d.cts`). Tools that match neither condition get the ESM build. The
CommonJS build bundles `@tochii/errors`, which is ESM-only, so it also loads on
Node versions that cannot `require` an ES module. The CommonJS build `require`s
`@tochii/osb-sdk-wasm`, and the ESM build imports it.

Load the package through one format per process. An app that both `import`s and
`require`s it gets two copies, each with its own WASM runtime and IO hosts, and
the CommonJS build's `TochiResError` is its own copy of the class, so
`instanceof` checks against an imported `@tochii/errors` do not match it.

## WASM build

`@tochii/osb-sdk-js` runs on `@tochii/osb-sdk-wasm`, whose published build is
restricted to WebAssembly 1.0 (MVP), so it loads on Node 12+, including Adobe
CEP 10 / 11 panels. The API is the same as a full-feature build.

A full-feature build (reference types, multi-value, bulk memory, sign extension,
non-trapping float-to-int; Node 17+) can be built locally from a checkout of the
repository into `@tochii/osb-sdk-wasm`, which this package then runs on:

```sh
yarn workspace @tochii/osb-sdk-wasm build:wasm --full --release
```

WASM builds default to the debug profile; add `--release` (or run
`yarn workspace @tochii/osb-sdk-wasm build:wasm:release`) only when you need a
release/optimized build.

See the [`@tochii/osb-sdk-wasm` README](../wasm/README.md#wasm-build) for details.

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

Text-heavy parsing and diagnostics run up to about 8% slower on the MVP build;
the other operations are as fast or faster.

## Node version

- **Node 22.5 or newer** (`engines`) runs the published ESM and CommonJS builds as is.
- **Older Node hosts** work when both packages are bundled and transpiled for the
  host (Node 12+, such as Adobe CEP panels with Node enabled). The runtime then loads through the host's
  CommonJS `require`. Use `@tochii/osb-sdk-js/async` when synchronous compilation
  is blocked by the host. See the
  [`@tochii/osb-sdk-wasm` README](../wasm/README.md#node-version) for the
  `__osbtk_wasm_path` / `__osbtk_wasm_async_path` overrides a bundle needs when
  it ships the WASM files elsewhere.
