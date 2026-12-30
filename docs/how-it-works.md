# How it works

The Rust workspace is the source of truth: [`crates/osb-api`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-api) declares the wire
contract, the runtime crates implement it, and every SDK is generated or thin.

**Contents**

- [1. Contract](#_1-contract)
- [2. Engine](#_2-engine)
- [3. Native bridge](#_3-native-bridge)
- [4. SDK layer](#_4-sdk-layer)

## 1. Contract

[`crates/osb-api`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-api) declares the wire contract (one tag per class, one
`operationId` per operation). `npx tsx` [`scripts/generate-openapi/index.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/scripts/generate-openapi/index.ts) emits
the OpenAPI document and the per-language clients and models, and a test in
[`crates/osb-api/src/doc/tests.rs`](https://github.com/tochiResources/osb-toolkit/blob/dev/crates/osb-api/src/doc/tests.rs) enforces that every `operationId` is scoped to
its tag and matches its path segment.

## 2. Engine

[`crates/osb-runtime`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-runtime) owns the storyboard model: layers, sprites, animations,
timelines, loops and triggers, 3D scene baking, and render-time sampling
(sprites are drawn only inside their command lifetime). Its compositor also
supports flattened render passes (`render_passes`) so translucent gameplay and
storyboard groups fade as whole composites. [`crates/osb-gameplay`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-gameplay) builds osu!
hit objects, follow points, replay cursors and skins, mirroring osu!'s legacy
draw order, snaking, slider body gradient/border, ticks, repeat arrows, follow
circles, slider balls and spinner layouts.
[`crates/osb-core`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-core) provides math, I/O and curve primitives. The capability crates
add image processing (`osb-image`, `osb-image-gen`), media (`osb-media`,
built on the pure-Rust `craft-audio`/`craft-media`/`craft-video` codecs from
craft-libs and the `osb-gpu` sprite compositor), After Effects project parsing
(`osb-ae`), project archives (`osb-project`) and storybrew/AeBrew script
generation (`osb-scriptgen`).

## 3. Native bridge

[`crates/osb-native`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-native) exposes the binary frame C ABI (`osbtk_exec_binary`,
`osbtk_call_open`/`next`/`close`) and the binary-typed request dispatch used by
every stateless SDK call, including raw byte-carrying IO payloads (`TAG_BYTES`
wire fields). The JSON `osbtk_runtime_exec` entry point remains only for the
live runtime handle ABI. The same `osb_native` library also registers a
Node-API module (`execBinary` / `execBinaryWithProgress` / `callOpen` /
`callNext` / `callClose` and the runtime handle exports) that the JavaScript
`/native` entry loads, resolving Node-API from the host process so other SDKs
load it as a plain C library, and [`crates/osb-wasm`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-wasm) exposes the
matching `execBinary` / `callOpen` / `callNext` / `callClose` exports to
JavaScript, Node and the browser. They ship as the surfaces the generated SDKs
drive; stateless JSON bridge fallbacks have been removed.

## 4. SDK layer

The generated clients install a small interceptor that routes each call to the
binary native bridge; requests and results travel as binary wire frames with
typed model codecs (progress frames stream incrementally, and raw byte fields
stay `Uint8Array`/`bytes` without base64). Stateless tags (any tag without an
`x-osbtk-runtime` operation) are static clients that cannot be instantiated.
Runtime value clients (`Scene2d`, `Node2d`, `Sprite2d`, `Beatmap`, ...) can be
constructed directly around their value models or obtained from factories;
handle-backed clients (`Layer`, `Group`, `Sprite`, `Animation`, `Sample`,
`Audio`) are factory-created; and `Generator` owns a live runtime session,
usually created with `createStoryboard`.

Generated packages live under [`packages/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages) (`js`, `wasm`, `cpp`,
`csharp`, `go`, `java`, `python`; the OpenAPI contract is in
[`packages/openapi`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/openapi)), and the Rust SDK lives in
[`crates/osb-sdk`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-sdk). Models, APIs and clean client
classes are grouped into category folders; stateless clean classes live under
`libraries/<category>`, runtime classes under `runtime/<category>`, and core
classes under `core/<category>`. Namespace-coupled languages keep their public
namespaces unchanged while folder-based languages use the category tree. See
[the authoring guide](./authoring.md#generated-package-and-category-layout).
