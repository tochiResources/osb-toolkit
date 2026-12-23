# How it works

The Rust workspace is the source of truth: `crates/osb-api` declares the wire
contract, the runtime crates implement it, and every SDK is generated or thin.

**Contents**

- [1. Contract](#_1-contract)
- [2. Engine](#_2-engine)
- [3. Native bridge](#_3-native-bridge)
- [4. SDK layer](#_4-sdk-layer)

## 1. Contract

`crates/osb-api` declares the wire contract (one tag per class, one
`operationId` per operation). `yarn openapi` emits the OpenAPI document and the
per-language clients and models, and a test in `crates/osb-api/src/doc.rs`
enforces that every `operationId` is scoped to its tag and matches its path
segment.

## 2. Engine

`crates/osb-runtime` owns the storyboard model: layers, sprites, animations,
timelines, loops and triggers, 3D scene baking, and render-time sampling.
`crates/osb-core` provides math, I/O and curve primitives. The capability crates
add image processing (`osb-image`, `osb-image-gen`), media (`osb-media`,
built on the pure-Rust `craft-audio`/`craft-media`/`craft-video` codecs from
craft-libs and the `osb-gpu` sprite compositor), After Effects project parsing
(`osb-ae`), project archives (`osb-project`) and storybrew/AeBrew script
generation (`osb-scriptgen`).

## 3. Native bridge

`crates/osb-native` exposes the C ABI (`osbtk_exec` / `osbtk_runtime_exec`) over
JSON and `osbtk_exec_blob` for raw byte-carrying IO payloads,
`crates/osb-native-js` exposes the Node-API native library (`exec` / `execBlob`) for the
JS/TS native entry point, and `crates/osb-wasm` exposes the standalone
WebAssembly SDK (`exec` / `execBlob`) to JavaScript and the browser. They ship
as the surfaces the generated SDKs drive.

## 4. SDK layer

The generated clients install a small interceptor that routes each call to the
native bridge; file IO bytes travel in a separate raw payload while metadata
stays JSON. Stateless tags (any tag without an `x-osbtk-runtime` operation) are
static clients that cannot be instantiated. `Generator` is the
only explicitly initialized runtime client; `Layer`, `Group`, `Sprite`,
`Animation`, `Sample` and `Audio` are factory-created runtime clients.

Generated packages live under `packages/{js,wasm,cpp,csharp,go,java,python}` (with
the OpenAPI contract in `packages/openapi`). Models, APIs and clean client
classes are grouped into category folders; stateless clean classes live under
`libraries/<category>`, runtime classes under `runtime/<category>`, and core
classes under `core/<category>`. Namespace-coupled languages keep their public
namespaces unchanged while folder-based languages use the category tree. See
[the authoring guide](./authoring.md#generated-package-and-category-layout).
