# Changelog

## 0.21.0 (December 2026)

<!-- release:start -->

<details>
<summary>New features</summary>

#### Api
<ul>
<li>
<details>
<summary>Default plan sampling by sprite size (<a href="https://github.com/tochiResources/osb-toolkit/commit/4b6edf9076e37d044eea2bac327008f2ff78691c">#4b6edf9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Default `ImportPlan` layers to `draft` sampling when both sprite dimensions are below 50 px and to `bilinear` otherwise; an explicit `sampling` option still overrides every layer. Add `mapsetPath` to `ImportPlanOptions` to resolve sprite paths for dimension probes.
- Use the same size fallback for `.aep` export layers without sampling, and regenerate OpenAPI models and SDK reference docs.

</details>
</li>
</ul>

- Add plan sampling mode for After Effects exports ([#1575588](https://github.com/tochiResources/osb-toolkit/commit/1575588) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Refresh stale authoring guide, commands and package versions ([#c3b3eee](https://github.com/tochiResources/osb-toolkit/commit/c3b3eee) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

- Spread `baseTsdownConfig` into the package `pack` configs ([#9e30fb3](https://github.com/tochiResources/osb-toolkit/commit/9e30fb3) by [T0chi](https://github.com/T0chi))

#### Deps
- Bump `@deltabox/toolchain` to `3.5.1` and drop the Railway `CI=` docs build workaround ([#e11edc5](https://github.com/tochiResources/osb-toolkit/commit/e11edc5) by [T0chi](https://github.com/T0chi))

</details>

<!-- release:end -->


## 0.20.1 (December 2026)

<details>
<summary>Tests</summary>

#### Js
- Accept any `@deltabox/toolchain` version in the catalog layout test ([#8c1bcbb](https://github.com/tochiResources/osb-toolkit/commit/8c1bcbb) by [T0chi](https://github.com/T0chi))

</details>

## 0.20.0 (December 2026)

<details>
<summary>New features</summary>

#### Runtime
- Keep mapset paths for AE footage and count image-sequence frames on disk ([#06d6764](https://github.com/tochiResources/osb-toolkit/commit/06d6764) by [T0chi](https://github.com/T0chi))

#### Api
- Add `Project.clearData` to drop the stored project rows while keeping settings ([#d6e02ce](https://github.com/tochiResources/osb-toolkit/commit/d6e02ce) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.1 (December 2026)

<details>
<summary>Refactors</summary>

#### Codegen
- Drop unused imports and emit 4-space indented stateless TypeScript ([#aa5ae90](https://github.com/tochiResources/osb-toolkit/commit/aa5ae90) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.0 (December 2026)

<details>
<summary>New features</summary>

#### Sdk
- Drop the hand-written SDK runtimes, speed up media exports and comment the examples ([#ae8b620](https://github.com/tochiResources/osb-toolkit/commit/ae8b620) by [T0chi](https://github.com/T0chi))

</details>

## 0.18.1 (December 2026)

<details>
<summary>Build system</summary>

#### Deps-dev
- Bump `@deltabox/toolchain` to 3.4.14 and resync every project manifest ([#6cb4271](https://github.com/tochiResources/osb-toolkit/commit/6cb4271) by [T0chi](https://github.com/T0chi))

</details>

## 0.18.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Js
<ul>
<li>
<details>
<summary>Remove the static default client singleton (<a href="https://github.com/tochiResources/osb-toolkit/commit/0d3bd23f121328242d32061b3a7639b21379a3ea">#0d3bd23</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Entry points no longer create and export a default client on import. Call createClient() from a synchronous entry point (or await createClient() from an /async entry point) to create a client instance; the stateless classes remain exported directly. Tests, examples and docs now create clients explicitly.

</details>
</li>
</ul>

#### Sdk
<ul>
<li>
<details>
<summary>Route byte-carrying IO payloads over a raw binary transport (<a href="https://github.com/tochiResources/osb-toolkit/commit/f9d42010b7b022a2f3c3f70b7acc49a203a23678">#f9d4201</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- IO read/write/append/blob and stream chunk operations now pass their payload bytes outside JSON through osbtk_exec_blob/exec_blob/execBlob instead of JSON number arrays. This is a breaking transport change across the native C ABI, Rust/Node/WASM bridges, C#/Java/TypeScript/C++ clients and the C++ nested vector serializers.

</details>
</li>
</ul>

</details>

<details>
<summary>New features</summary>

#### Wasm
- Recycle an idle WASM runtime past its memory limit and expose `resetRuntime` ([#15f8b1f](https://github.com/tochiResources/osb-toolkit/commit/15f8b1f) by [T0chi](https://github.com/T0chi))

#### Api
- Export storyboard `segments` and frames at `time`/`times` from the media exports ([#3ca152d](https://github.com/tochiResources/osb-toolkit/commit/3ca152d) by [T0chi](https://github.com/T0chi))
- Move `Beatmap.hitObjectPositionAt` to `OsuPlayfield.hitObjectPositionAt` ([#a3508d1](https://github.com/tochiResources/osb-toolkit/commit/a3508d1) by [T0chi](https://github.com/T0chi))
- Expose beatmap positions, GPU adapters and save pickers ([#506e639](https://github.com/tochiResources/osb-toolkit/commit/506e639) by [T0chi](https://github.com/T0chi))

#### Runtime
- Decode more audio formats and keep originals behind After Effects WAV copies ([#0628bde](https://github.com/tochiResources/osb-toolkit/commit/0628bde) by [T0chi](https://github.com/T0chi))

#### Js
- Route SDK and raw IO over binary frames ([#a712c08](https://github.com/tochiResources/osb-toolkit/commit/a712c08) by [T0chi](https://github.com/T0chi))
- Make generated TypeScript SDK synchronous ([#d78ab47](https://github.com/tochiResources/osb-toolkit/commit/d78ab47) by [T0chi](https://github.com/T0chi))
- Add `/native` Node-API entry and `osb-native-js` addon ([#d763c27](https://github.com/tochiResources/osb-toolkit/commit/d763c27) by [T0chi](https://github.com/T0chi))

#### Release
- Ship versioned native JS libraries and progress-aware clients ([#64a4ceb](https://github.com/tochiResources/osb-toolkit/commit/64a4ceb) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Native
- Render storyboard colour, looping sequences and project audio caches ([#7549bdd](https://github.com/tochiResources/osb-toolkit/commit/7549bdd) by [T0chi](https://github.com/T0chi))

#### Js
<ul>
<li>
<details>
<summary>Treat arrays of byte chunks as chunk iterables (<a href="https://github.com/tochiResources/osb-toolkit/commit/da8ce612f70519255da4440f8c4de54979eab018">#da8ce61</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Only interpret an array source as numeric bytes when every element is a number; arrays of Uint8Array chunks now stream their actual bytes through write, append and stream helpers. Remove the dead sync branch in ioWriteDataWith and add coverage for stream and write append variants.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Keep /native on the real filesystem without the addon (<a href="https://github.com/tochiResources/osb-toolkit/commit/9c1286f5cbcff94b66e2c47374373c4e29858a87">#9c1286f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Restore the Node filesystem host in the /native entry so an unavailable node-API addon falls back to NodeIO instead of silently using the in-memory BrowserIO host. Add a dist-level test that removes the addon from a copied bundle and verifies writes land on disk.

</details>
</li>
</ul>

#### Wasm
<ul>
<li>
<details>
<summary>Support Node 17 ESM without polluting browser bundles (<a href="https://github.com/tochiResources/osb-toolkit/commit/61095631182a2203b9ebc8ad10b72ac50a3f1417">#6109563</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Load module.createRequire at ESM startup only on older Node hosts instead of mistaking Rolldown's __require shim for a real require, and keep static node: imports out of every ESM chunk. Add ESM coverage that disables process.getBuiltinModule, scans dist chunks for static Node imports, and share the Node require helper with the JS native entry.

</details>
</li>
</ul>

</details>

<details>
<summary>Performance</summary>

#### Native
- Decode wire requests in one pass and dispatch pure runtime operations directly ([#c0ae16c](https://github.com/tochiResources/osb-toolkit/commit/c0ae16c) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

#### Sdk
- Move storyboard examples onto public SDK APIs ([#7fbc403](https://github.com/tochiResources/osb-toolkit/commit/7fbc403) by [T0chi](https://github.com/T0chi))

#### Runtime
- Limit `WorldSpace` to scale, size and matrices ([#3dd192f](https://github.com/tochiResources/osb-toolkit/commit/3dd192f) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Refresh guides and regenerate example pages ([#e2c3f6a](https://github.com/tochiResources/osb-toolkit/commit/e2c3f6a) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

- Clean up test artifacts on exit and failures ([#a71a4a7](https://github.com/tochiResources/osb-toolkit/commit/a71a4a7) by [T0chi](https://github.com/T0chi))

#### Js
- Expect `@deltabox/toolchain` ^3.4.3 in the generated layout test ([#bcc0c39](https://github.com/tochiResources/osb-toolkit/commit/bcc0c39) by [T0chi](https://github.com/T0chi))
- Align `CubicBezierEasing` progress expectation ([#98cf706](https://github.com/tochiResources/osb-toolkit/commit/98cf706) by [T0chi](https://github.com/T0chi))

#### Core
- Bundle storyboard fixture mapsets and update paths ([#bed3237](https://github.com/tochiResources/osb-toolkit/commit/bed3237) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

#### Deps-dev
- Sync package toolchain manifests to `@deltabox/toolchain` 3.4.3 ([#d5b73f9](https://github.com/tochiResources/osb-toolkit/commit/d5b73f9) by [T0chi](https://github.com/T0chi))

#### Js
- Load the shared `osb_native` library instead of the `osb-native-js` copy ([#fc4dc60](https://github.com/tochiResources/osb-toolkit/commit/fc4dc60) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

<ul>
<li>
<details>
<summary>Apply workspace formatter (<a href="https://github.com/tochiResources/osb-toolkit/commit/604a4c2bda846ec75ddadc8973c9be4b62ea4abf">#604a4c2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run yarn fmt over the workspace sources touched by recent changes.

</details>
</li>
</ul>

#### Sdk
<ul>
<li>
<details>
<summary>Align js and wasm package versions with 0.17.0 (<a href="https://github.com/tochiResources/osb-toolkit/commit/0f511b3a8a5971098d574685252ec9cb7c873fc7">#0f511b3</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Bump @tochii/osb-sdk-js and @tochii/osb-sdk-wasm from 0.15.0 to 0.17.0 to match the OpenAPI contract, native engine and other SDKs, and regenerate the OpenAPI SDK metadata and SDK reference versions.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Default Rust and SDK builds to the debug profile (<a href="https://github.com/tochiResources/osb-toolkit/commit/85be67d337c5f688fdd4b04874dd7a7ae5c463df">#85be67d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Development and test builds now use debug artifacts by default; release builds are opt-in through --release or the new *:release scripts and release CI workflow. SDK test harnesses prefer debug libraries, honor OSBTK_NATIVE_LIB and align cubic-bezier expectations.

</details>
</li>
</ul>

</details>

<details>
<summary>Other changes</summary>

- Regenerate SDK clients, examples and reference docs for memory, `buildAepFile` and packing ([#2f45b9a](https://github.com/tochiResources/osb-toolkit/commit/2f45b9a) by [T0chi](https://github.com/T0chi))
- Regenerate SDK clients and reference docs for `AeBuildOptions` marker options ([#3a36d80](https://github.com/tochiResources/osb-toolkit/commit/3a36d80) by [T0chi](https://github.com/T0chi))
- Regenerate SDK clients and reference docs for storyboard export segments ([#79df347](https://github.com/tochiResources/osb-toolkit/commit/79df347) by [T0chi](https://github.com/T0chi))
- Regenerate SDK clients and reference docs for the osu! `audioOffset` semantics ([#54e95a9](https://github.com/tochiResources/osb-toolkit/commit/54e95a9) by [T0chi](https://github.com/T0chi))
- Regenerate the OpenAPI document, op ids and every SDK client ([#823ebcc](https://github.com/tochiResources/osb-toolkit/commit/823ebcc) by [T0chi](https://github.com/T0chi))

#### Openapi
- Regenerate SDKs and docs for effects, AEP and media APIs ([#112a001](https://github.com/tochiResources/osb-toolkit/commit/112a001) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Finish moving generator post-processing into Mustache templates (<a href="https://github.com/tochiResources/osb-toolkit/commit/075470c7bf4bc57025532bd442e4ed56b69aeff6">#075470c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Complete the template-driven generation across C#, Go, Java, Python and TypeScript: inline oneOf models, constructors, readOnly handling, imports, category paths, stateless WASM emitters and placement are now emitted by templates and temporary spec annotations. Remove the remaining post-process directories and regenerate every SDK and docs artifact.

</details>
</li>
</ul>

#### Sdk
- Regenerate SDKs for sprite DOF/LOD fallback fields ([#ef8773c](https://github.com/tochiResources/osb-toolkit/commit/ef8773c) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs for simplified `WorldSpace` ([#07453ca](https://github.com/tochiResources/osb-toolkit/commit/07453ca) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Regenerate SDKs for EXR aux, <code>Lumetri</code> and Adobe cache (<a href="https://github.com/tochiResources/osb-toolkit/commit/421108b1087ecdfbc30d86bf1d7cd535ee6267de">#421108b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Regenerate OpenAPI, SDK models/clients, C++/C#/Go/Java/JS/Python/Rust SDKs and reference docs for the new Adobe cache fields, EXtractoR/Cryptomatte wire models and generator/AE options.

</details>
</li>
</ul>

- Regenerate SDKs for `hardwareAcceleration` option ([#46a8970](https://github.com/tochiResources/osb-toolkit/commit/46a8970) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs for 3D projections and cache operations ([#b6db278](https://github.com/tochiResources/osb-toolkit/commit/b6db278) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs for processing backends, cache and effects ([#88f60b7](https://github.com/tochiResources/osb-toolkit/commit/88f60b7) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Regenerate SDKs for <code>AeBakeFilter</code> and frame baking (<a href="https://github.com/tochiResources/osb-toolkit/commit/35e941d2f316971109031b5d59a5bedde0e8bdca">#35e941d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- regenerate OpenAPI (1022 models, 75 classes, 7 SDKs) and all SDK model classes for `AeBakeFilter`, `AePrimitive3d`, `AePuppet`, `AePuppetPin`, `AeLayerType::Environment`, bake report animations/bakedFrames and options
- regenerate SDK reference docs and example docs

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Regenerate SDKs for phase 4 geometry and bake report (<a href="https://github.com/tochiResources/osb-toolkit/commit/d5348930cc7b0ba77355e11c8f3c16b58fa499b2">#d534893</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Regenerate the OpenAPI contract, per-language SDK models/clients, reference docs and operation manifests for the new Geometry, text, AE layer-style/animator and bake-result wire models plus `ImportPlan.bakeAeProject`; update SDK tests and conformance smoke coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Regenerate SDKs for expression baking options (<a href="https://github.com/tochiResources/osb-toolkit/commit/6ab837dee2b9554cb03909c3a8860b1086b11cda">#6ab837d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run `yarn openapi` and `yarn docs:examples` for the `AeExpressionErrorMode` and expression controls on `AeStoryboardOptions`.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Regenerate SDKs for expanded live extraction schema (<a href="https://github.com/tochiResources/osb-toolkit/commit/e12a7d5b36deaa0c06580535735e18f760ca1023">#e12a7d5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run `yarn openapi` and `yarn docs:examples` for the extended `AeLiveSnapshot`, row and project models.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Regenerate SDKs for document ops and <code>0.17.0</code> (<a href="https://github.com/tochiResources/osb-toolkit/commit/6148b0ba20e6bfd59d7764cb80f9df3d2a58b3f6">#6148b0b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run `yarn openapi` and `yarn docs:examples` after adding the After Effects document operations, and update the per-language operation manifests.

</details>
</li>
</ul>

</details>

## 0.15.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Wasm
- Ship only the WebAssembly 1.0 build and drop the `/compat` entry points ([#f94a4c7](https://github.com/tochiResources/osb-toolkit/commit/f94a4c7) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>New features</summary>

#### Runtime
- Evaluate After Effects keyframes exactly ([#23f9819](https://github.com/tochiResources/osb-toolkit/commit/23f9819) by [T0chi](https://github.com/T0chi))
- Parallelize generation and layer object operations ([#8d491ed](https://github.com/tochiResources/osb-toolkit/commit/8d491ed) by [T0chi](https://github.com/T0chi))
- Respect command spans, loops, and bake easings ([#d5cb615](https://github.com/tochiResources/osb-toolkit/commit/d5cb615) by [T0chi](https://github.com/T0chi))

#### Native
- Add gameplay layer operations ([#2f14f70](https://github.com/tochiResources/osb-toolkit/commit/2f14f70) by [T0chi](https://github.com/T0chi))

#### Js
<ul>
<li>
<details>
<summary>Recreate the Angelic Layer storyboard pipeline example (<a href="https://github.com/tochiResources/osb-toolkit/commit/a12f54e1ea40a11a5c6ac78f5d4b678e3a0419ad">#a12f54e</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add a modular TypeScript pipeline for the Angelic Layer showcase storyboard (live 2D effects plus baked 3D scenes), replace the full-pipeline example with it, and add a structural parity test against the storyboard fixture.

</details>
</li>
</ul>

- Generate synchronous TypeScript client methods ([#3fb5d5e](https://github.com/tochiResources/osb-toolkit/commit/3fb5d5e) by [T0chi](https://github.com/T0chi))
- Publish CommonJS builds of every entry point, bundling the ESM-only `@tochii/errors` ([#57aec8d](https://github.com/tochiResources/osb-toolkit/commit/57aec8d) by [T0chi](https://github.com/T0chi))
- Add `/node`, `/browser` and `/compat` entry points that install only their own hosts ([#9b2762d](https://github.com/tochiResources/osb-toolkit/commit/9b2762d) by [T0chi](https://github.com/T0chi))

#### Wasm
<ul>
<li>
<details>
<summary>Load WASM asynchronously and surface real load errors (<a href="https://github.com/tochiResources/osb-toolkit/commit/7094124e4355b0ac172f588a42edf019f31522c3">#7094124</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Emit a patched `osb_wasm_async.js` loader that compiles with async `WebAssembly.compile()` instead of the synchronous `new WebAssembly.Module()`. Add `/async`, `/async/node` and `/async/browser` entry points to the WASM and JS SDKs so hosts like CEP/NW.js can await `initialize()` before creating a client, and aggregate every probed loader path with its actual error instead of reporting only the last candidate.

</details>
</li>
</ul>

#### Sdk
<ul>
<li>
<details>
<summary>Add async and <code>Sync</code> typed IO across every SDK (<a href="https://github.com/tochiResources/osb-toolkit/commit/ba721ac609564b4ec7e7cd0d16b233bf038af6b1">#ba721ac</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add buffer, blob, chunked stream-session and temp-dir operations to the IO contract, plus a `Sync` variant of every file IO operation, implemented in `osb-core` and dispatched by the native bridge. The WASM and JS hosts convert raw bytes into Uint8Array, ArrayBuffer, Blob and ReadableStream values, expose async-default methods with synchronous `Sync` variants, and split the TypeScript client generator into focused modules.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Export storyboard videos with ffmpeg or Mediabunny (<a href="https://github.com/tochiResources/osb-toolkit/commit/1e91bd246dffbea3907be71575df424a0a0bb36b">#1e91bd2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add native media tool discovery and per-request/process `ffmpegPath` and `ffprobePath` settings (`Media.tools`, `Media.findTools`, `Media.setTools`, `Media.resetTools`) with an error that links FFmpeg's download page when a tool is missing. Extend `Media.exportStoryboardVideo` with container-aware codec, bitrate, preset and audio settings, and offset the soundtrack by the video's start time.
- In the JavaScript SDK the WASM host renders the frames: Node pipes them into the system ffmpeg and probes with ffprobe; the browser encodes them with WebCodecs through Mediabunny (MPL-2.0, listed in the third-party notices) and writes the bytes through the IO host. Add the Node export and probe tests and rebuild the contract, docs and examples.

</details>
</li>
</ul>

- Add file stat/time IO ops and a hardened `Sqlite` library to every SDK ([#4cb6a94](https://github.com/tochiResources/osb-toolkit/commit/4cb6a94) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Runtime
<ul>
<li>
<details>
<summary>Bundle the mapping Crystler skin as default (<a href="https://github.com/tochiResources/osb-toolkit/commit/b777e38a21b42ccd02838a2c2ff1720a51f1311f">#b777e38</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Use the Crystler -reloaded- [mapping] hitcircle textures and skin.ini as the embedded default skin instead of [playing], and assert the mapping variant in the default-skin test.

</details>
</li>
</ul>

#### Js
<ul>
<li>
<details>
<summary>Pass four-argument command spans to the bridge (<a href="https://github.com/tochiResources/osb-toolkit/commit/ff5a8325b118b7afec5256b551760d88f6129fb9">#ff5a832</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The `Sprite` and `Group` helper overloads checked the fifth argument for the non-easing four-argument span forms, so `fade(start, end, from, to)` and friends fell through to the instant two-argument form.

</details>
</li>
</ul>

#### Sdk
<ul>
<li>
<details>
<summary>Derive storyboard video range from commands and pad short audio (<a href="https://github.com/tochiResources/osb-toolkit/commit/02e01fef5e7ac78a92503f2aa0c9692cfc8f1f92">#02e01fe</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Default `start`/`end` to the first/last storyboard command time span (including loops and triggers), clamping starts before 0 to 0 and keeping the video running past a shorter soundtrack by padding the audio with silence under `-shortest`.

</details>
</li>
</ul>

</details>

<details>
<summary>Tests</summary>

#### Js
- Cover the multithreaded generation defaults ([#2c718eb](https://github.com/tochiResources/osb-toolkit/commit/2c718eb) by [T0chi](https://github.com/T0chi))
- Give the generated-source suites a 60s timeout so parallel CI runs do not time out ([#ece71ac](https://github.com/tochiResources/osb-toolkit/commit/ece71ac) by [T0chi](https://github.com/T0chi))

#### Sdk
<ul>
<li>
<details>
<summary>Sync the operation manifests and toolchain catalog expectation (<a href="https://github.com/tochiResources/osb-toolkit/commit/8a30e33c852239d75149fbebfaef0d9d0c510061">#8a30e33</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the file IO, Sqlite and Media operations that the manifests were missing (I/O stat/time ops, the SQLite library and the new Media tool ops) to every SDK's operation manifest and regenerate the example docs. Expect the upgraded `@deltabox/toolchain` 3.3.0 catalog entry in the layout test.

</details>
</li>
</ul>

#### Wasm
- Expect the storybrew support scripts under `scriptslibrary/` ([#a159c08](https://github.com/tochiResources/osb-toolkit/commit/a159c08) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Openapi
- Regenerate SDKs and docs for After Effects details ([#22533fe](https://github.com/tochiResources/osb-toolkit/commit/22533fe) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs and docs for gameplay mods ([#279db56](https://github.com/tochiResources/osb-toolkit/commit/279db56) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs and docs for media gameplay exports ([#745e12c](https://github.com/tochiResources/osb-toolkit/commit/745e12c) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Reverts</summary>

#### Js
<ul>
<li>
<details>
<summary>Remove generated synchronous client operations (<a href="https://github.com/tochiResources/osb-toolkit/commit/0d58e35a3a270a007bc9d8e62f22721a0775a806">#0d58e35</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The TypeScript osbClient clients are asynchronous by default again; only the IO client keeps its contract-defined `*Sync` variants.

</details>
</li>
</ul>

</details>

<details>
<summary>Other changes</summary>

- Regenerate the SDK sources for the 0.16.2 API version ([#adacbe0](https://github.com/tochiResources/osb-toolkit/commit/adacbe0) by [T0chi](https://github.com/T0chi))

</details>

## 0.14.1 (December 2026)

<details>
<summary>Documentation</summary>

- Move the project links from `osb-toolkit.tochi.moe` to `osbtk.tochi.moe` ([#892edcc](https://github.com/tochiResources/osb-toolkit/commit/892edcc) by [T0chi](https://github.com/T0chi))

</details>

## 0.14.0 (December 2026)

<details>
<summary>New features</summary>

#### Sdk
- Regenerate every SDK with `activeSpans`, `frameStats` and the `Optimize` reduction ops ([#27b22c5](https://github.com/tochiResources/osb-toolkit/commit/27b22c5) by [T0chi](https://github.com/T0chi))
- Regenerate every SDK with the `AfterEffects`, `ImportPlan`, `Project` and other port tags ([#7d25a26](https://github.com/tochiResources/osb-toolkit/commit/7d25a26) by [T0chi](https://github.com/T0chi))

#### Wasm
- Resolve Node builtins through the host `require` for CEP and document the Node floor ([#a51859c](https://github.com/tochiResources/osb-toolkit/commit/a51859c) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Csharp
- Emit storybrew scripts into `scriptslibrary/` with layers `StorybrewCommon` can get ([#bd609c1](https://github.com/tochiResources/osb-toolkit/commit/bd609c1) by [T0chi](https://github.com/T0chi))

#### Codegen
- Lint generated SDK sources and prune unused imports in the TypeScript emitter ([#c5b2642](https://github.com/tochiResources/osb-toolkit/commit/c5b2642) by [T0chi](https://github.com/T0chi))

</details>

## 0.13.2 (December 2026)

<details>
<summary>Tests</summary>

#### Sdk
- Cover sampling factories, generate options, `applyGenerate` and split move commands ([#27198dc](https://github.com/tochiResources/osb-toolkit/commit/27198dc) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Other changes</summary>

#### Sdk
- Regenerate SDK clients for command sampling, generate options and `applyGenerate` ([#0d5c8a0](https://github.com/tochiResources/osb-toolkit/commit/0d5c8a0) by [T0chi](https://github.com/T0chi))

</details>

## 0.13.1 (December 2026)

<details>
<summary>Tests</summary>

#### Sdk
- Cover layer object output and the positional C++ `optimize_osb` ([#ad8fe7d](https://github.com/tochiResources/osb-toolkit/commit/ad8fe7d) by [T0chi](https://github.com/T0chi))
- Cover command overload shapes, command forms and created texts ([#26f95fb](https://github.com/tochiResources/osb-toolkit/commit/26f95fb) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Other changes</summary>

#### Sdk
- Regenerate SDK clients for object ids and C++ optimize overloads ([#2647c26](https://github.com/tochiResources/osb-toolkit/commit/2647c26) by [T0chi](https://github.com/T0chi))
- Regenerate SDK clients for the command overloads and text groups ([#89747dc](https://github.com/tochiResources/osb-toolkit/commit/89747dc) by [T0chi](https://github.com/T0chi))
- Regenerate SDK clients and update tests for the new contract ([#c3ac6e5](https://github.com/tochiResources/osb-toolkit/commit/c3ac6e5) by [T0chi](https://github.com/T0chi))

</details>

## 0.13.0 (December 2026)

<details>
<summary>New features</summary>

- Restructure SDK contract and math helpers ([#a45c1ec](https://github.com/tochiResources/osb-toolkit/commit/a45c1ec) by [T0chi](https://github.com/T0chi))
- Add Node3d axis-scoped commands ([#1eb9dee](https://github.com/tochiResources/osb-toolkit/commit/1eb9dee) by [T0chi](https://github.com/T0chi))
- Restructure runtime value class hierarchy ([#398cf35](https://github.com/tochiResources/osb-toolkit/commit/398cf35) by [T0chi](https://github.com/T0chi))

</details>

## 0.12.0 (December 2026)

<details>
<summary>New features</summary>

<ul>
<li>
<details>
<summary>Format all changelogs, split API models, rename channel keyframe, add all-operations manifests (<a href="https://github.com/tochiResources/osb-toolkit/commit/ff537e85a076a5ee038723ddf89b6013616e33f1">#ff537e8</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Bump @deltabox/toolchain to ^3.1.9, run yarn install, and apply the new changelog formatting to the root, workspace and non-workspace SDK changelogs. Sync the C#, Java, Python, Go, Rust and C++ manifests/changelogs to 0.11.0 and add --format-only support to yarn sdk:changelog.
- Move Request/Result API models under models/api/&lt;category&gt; for TypeScript, Python, Rust and C# (Generated/Model/Api/&lt;Category&gt;), and rename the C# generated output folder from src/generated to src/Generated.
- Rename the 2D/storyboard channel keyframe model from Keyframe2d to ChannelKeyframe across the contract, runtime, generated SDKs, docs and examples so it no longer collides conceptually with Keyframe1/2/3/4.
- Add compile-checked all-operations coverage manifests for C#, Java, Python, Go, Rust and C++, and verify every language manifest lists all 419 OpenAPI operations.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add cross-platform staged SDK build and split C++ headers (<a href="https://github.com/tochiResources/osb-toolkit/commit/db24d633c6a0dd3e54f0587b053c75b4d27e40de">#db24d63</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add scripts/build.ts (sdk:build) and scripts/test-sdk.ts (sdk:test) to build native runtimes and all SDK packages per target into dist/sdk/&lt;target&gt; with a manifest, then run examples against the staged artifacts. Add dbx-managed sdk.yml CI matrix for Windows, Linux, macOS and WASM. Code-split the C++ SDK and generated osb_client headers by category/runtime section behind stable umbrella headers, update packaging hooks, and fix example helper calls and C# null omission.

</details>
</li>
</ul>

#### Sdk
- Type client options and add typed Math helpers ([#32a3876](https://github.com/tochiResources/osb-toolkit/commit/32a3876) by [T0chi](https://github.com/T0chi))

#### Ci
<ul>
<li>
<details>
<summary>Align dev-to-main release flow and bundle SDK licenses (<a href="https://github.com/tochiResources/osb-toolkit/commit/bbffcc78c5ba93c11a0089d42835627bc2c8b272">#bbffcc7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Configure ci.changelog with CiChangelogConfig using branches dev and grouped release notes; the changelog workflow now opens/updates a dev-to-main release PR, and the release workflow runs only on pushes to main. Adapt npm OIDC publishing to use setup-node/Corepack, upgrade npm for trusted publishing, and fall back to staged npm publishing. Copy the root LICENSE into every staged SDK dist folder and package output, and add license metadata/packaging for NuGet, Python, npm, Maven, Go, Rust and C++. Replace the tracked absolute CMake sourceDirectory with a workspace-relative path.

</details>
</li>
</ul>

</details>

## 0.11.0 (December 2026)

<details>
<summary>Refactors</summary>

- Reorganize packages and generated category layouts ([#7dac124](https://github.com/tochiResources/osb-toolkit/commit/7dac124) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Release
- Prepare packages for public publishing ([#e2fbb0c](https://github.com/tochiResources/osb-toolkit/commit/e2fbb0c) by [T0chi](https://github.com/T0chi))

</details>

## 0.10.1 (December 2026)

<details>
<summary>Bug fixes</summary>

- Restore generator getter operations ([#1745531](https://github.com/tochiResources/osb-toolkit/commit/1745531) by [T0chi](https://github.com/T0chi))
- Require runtime client handles ([#7be9695](https://github.com/tochiResources/osb-toolkit/commit/7be9695) by [T0chi](https://github.com/T0chi))
- Expose complete stateless client surfaces ([#6b17abe](https://github.com/tochiResources/osb-toolkit/commit/6b17abe) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Unify SDK options and shared host IO ([#7cf34f6](https://github.com/tochiResources/osb-toolkit/commit/7cf34f6) by [T0chi](https://github.com/T0chi))
- Centralize native package types ([#c692d80](https://github.com/tochiResources/osb-toolkit/commit/c692d80) by [T0chi](https://github.com/T0chi))

</details>

## 0.10.0 (December 2026)

<details>
<summary>New features</summary>

- Add generator object getters and unify layer lookup ([#d85c874](https://github.com/tochiResources/osb-toolkit/commit/d85c874) by [T0chi](https://github.com/T0chi))
- Add createStoryboard dispose option and SDK interfaces ([#b42ad3b](https://github.com/tochiResources/osb-toolkit/commit/b42ad3b) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add scoped storyboard creation helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/3fef1e7">#3fef1e7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add createStoryboard/create_storyboard/CreateStoryboard helpers with optional runtime options across TypeScript, C#, Python, Java, Go, Rust and C++ so runtimes are released on normal completion, errors and async rejections. Migrate authoring examples and docs to the scoped helpers and add regression coverage.

</details>
</li>
</ul>

- Add worlds, camera selection and timeline context ([#5d246f3](https://github.com/tochiResources/osb-toolkit/commit/5d246f3) by [T0chi](https://github.com/T0chi))
- Contextualize generated API docs and type helper commands ([#1e28c0b](https://github.com/tochiResources/osb-toolkit/commit/1e28c0b) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add cubic-bezier command easing and typed helper models (<a href="https://github.com/tochiResources/osb-toolkit/commit/b9e9af4">#b9e9af4</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add a CubicBezierEasing model with optional amplification, array/object parsing, and runtime command sampling.
- Accept named, model, and inline cubic-bezier easings in sprite and group command helpers across all SDKs.
- Split shared helper option bags into dedicated per-operation request schemas and return typed helper result models.
- Regenerate the OpenAPI contract, clients, and reference docs, and update facades, examples, and regression tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add explicit layer assignment and group transforms (<a href="https://github.com/tochiResources/osb-toolkit/commit/0f7ac73">#0f7ac73</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Adds strict named layer creation with an explicit osu! layer, a generated Group client with container and vector-math transform operations, dedicated contextual OpenAPI descriptions for every operation, and regenerated SDKs, docs, and tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add configurable storyboard export and sprite splitting (<a href="https://github.com/tochiResources/osb-toolkit/commit/03fa690">#03fa690</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add configurable storyboard export formatting and precision, command-count sprite splitting with loop handling, direct export operations, and SDK coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add 3D rotation, sorting, extended line and camera helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/39a1b85">#39a1b85</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add per-axis and quaternion rotation, sprite sorting modes, extended line geometry, and camera projection and depth helpers across the SDKs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add typed keyframe and helper client operations (<a href="https://github.com/tochiResources/osb-toolkit/commit/a8feeb2">#a8feeb2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Expose typed operations for keyframe, timeline, color, command, origin and easing helpers, retaining generic call support and adding SDK coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add generator context, random and FFT authoring helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/6274ee9">#6274ee9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add deterministic random seed and integer-range helpers, advanced FFT options and frequency queries, generator context configuration and logging, dependency tracking, bitmap lookups, and project and mapset file reads across the SDKs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add sprite command editing and inspection (<a href="https://github.com/tochiResources/osb-toolkit/commit/cbfb09d">#cbfb09d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add typed command values, optional cubic-bezier easing, command listings, statistics and diagnostics, range-based clearing, active, time-range and bounds helpers, initial-state/name/exclude updates, and metadata round-trips across the SDKs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add typed animation and sample handles (<a href="https://github.com/tochiResources/osb-toolkit/commit/1d7d473">#1d7d473</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Return typed animation and sample handles from layer creation, expose animation timing and frame helpers plus sample listing and exclusion, preserve the full sprite command surface, and update SDK docs and tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add beatmap and mapset context queries (<a href="https://github.com/tochiResources/osb-toolkit/commit/450c2d2">#450c2d2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add difficulty-range scaling, timing ticks, beatmap queries and multi-beatmap context management to the SDKs, with tests covering tick generation, difficulty ranges and mapset loading.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expand the beatmap model (<a href="https://github.com/tochiResources/osb-toolkit/commit/2e256e9">#2e256e9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Expose complete beatmap metadata, timing-point details, hit-object fields and slider geometry across parsers, exporters and SDKs, with round-trip coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expand parsing, orientation and loop detection across SDKs (<a href="https://github.com/tochiResources/osb-toolkit/commit/045371b">#045371b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add file-based beatmap parsing, orientation resolution and loop detection across the SDKs, with parity checks covering the full operation surface.

</details>
</li>
</ul>

</details>

<details>
<summary>Bug fixes</summary>

- Generate transaction methods on Generator clients ([#57c76d7](https://github.com/tochiResources/osb-toolkit/commit/57c76d7) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Rename default client instances to client ([#803a05a](https://github.com/tochiResources/osb-toolkit/commit/803a05a) by [T0chi](https://github.com/T0chi))
- Remove wasm runtime createSprite helper and simplify io subpaths ([#bdd092b](https://github.com/tochiResources/osb-toolkit/commit/bdd092b) by [T0chi](https://github.com/T0chi))
- Split generated stateless native api by noun ([#2c20e30](https://github.com/tochiResources/osb-toolkit/commit/2c20e30) by [T0chi](https://github.com/T0chi))
- Split native runtime and route audio through generator ([#2c6098b](https://github.com/tochiResources/osb-toolkit/commit/2c6098b) by [T0chi](https://github.com/T0chi))
- Drop Input suffix from model schemas ([#bf3137b](https://github.com/tochiResources/osb-toolkit/commit/bf3137b) by [T0chi](https://github.com/T0chi))
- Drop GeneratorObjectOptions from generator getters ([#08581d7](https://github.com/tochiResources/osb-toolkit/commit/08581d7) by [T0chi](https://github.com/T0chi))
- Make stateless clients static and guard runtime construction ([#d8ae6a8](https://github.com/tochiResources/osb-toolkit/commit/d8ae6a8) by [T0chi](https://github.com/T0chi))
- Split generated clients into base and superset types ([#13906b0](https://github.com/tochiResources/osb-toolkit/commit/13906b0) by [T0chi](https://github.com/T0chi))
- Restore Runtime and Generator names and wasm dispose ([#0b2ec76](https://github.com/tochiResources/osb-toolkit/commit/0b2ec76) by [T0chi](https://github.com/T0chi))
- Rename generator classes to OsbGenerator ([#6019833](https://github.com/tochiResources/osb-toolkit/commit/6019833) by [T0chi](https://github.com/T0chi))
- Rename runtime class and parameters to OsbRuntime and sb ([#026ae04](https://github.com/tochiResources/osb-toolkit/commit/026ae04) by [T0chi](https://github.com/T0chi))
- Restrict sprite creation to generators, layers and groups ([#7f98e6c](https://github.com/tochiResources/osb-toolkit/commit/7f98e6c) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Rename layer clean operation to flush (<a href="https://github.com/tochiResources/osb-toolkit/commit/86cb4f6">#86cb4f6</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Renames Layer/Group clean to flush and GroupCleanResult to GroupFlushResult across the contract, runtime bridge, generated SDKs, facades, docs, tests and examples while preserving clean-cut command options.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Rename runtime free to dispose (<a href="https://github.com/tochiResources/osb-toolkit/commit/4c51e8d">#4c51e8d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Renames the TypeScript runtime and generator cleanup method to dispose across the native wrapper, SDK clients, tests, examples and authoring docs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Standardize generated client naming (<a href="https://github.com/tochiResources/osb-toolkit/commit/a838474">#a838474</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Use consistent language-appropriate naming for generated clients across SDKs, documentation and examples, keeping existing storyboard APIs unchanged.

</details>
</li>
</ul>

</details>

<details>
<summary>Documentation</summary>

- Document generated TypeScript and C# client APIs ([#8656794](https://github.com/tochiResources/osb-toolkit/commit/8656794) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Styles</summary>

- Format generator sources ([#4615d9f](https://github.com/tochiResources/osb-toolkit/commit/4615d9f) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

<ul>
<li>
<details>
<summary>Validate generated client docs across bindings (<a href="https://github.com/tochiResources/osb-toolkit/commit/aa8360c">#aa8360c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add cross-binding checks for generated client documentation coverage and operation parity.

</details>
</li>
</ul>

- Add TypeScript and C# regressions for new SDK features ([#42ccdab](https://github.com/tochiResources/osb-toolkit/commit/42ccdab) by [T0chi](https://github.com/T0chi))

</details>

## 0.9.0 (December 2026)

<details>
<summary>New features</summary>

<ul>
<li>
<details>
<summary>Add the 2D mesh scene object (<a href="https://github.com/tochiResources/osb-toolkit/commit/130f9f4">#130f9f4</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Implement Mesh2d in the runtime resolver (triangles to two filled sprites, quads to one, per-face materials), add the mesh leaf and Mesh2d.create to the contract/native bridge, regenerate the 42-tag/154-operation SDKs, expose the TS/C#/Java/Python entries, and add Rust/TS/C#/Java/Python coverage. This closes the supported 2D primitive inventory.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add the 2D triangle scene object (<a href="https://github.com/tochiResources/osb-toolkit/commit/56b2716">#56b2716</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Resolve Triangle2d to two filled sprites (including the horizontal-flip flag), add the triangle leaf and Triangle2d.create to the contract/native bridge, regenerate the 41-tag/153-operation SDKs, expose the TS/C#/Java/Python entries, and cover triangle baking in Rust, TypeScript, C#, Java and Python.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add the 2D line scene object (<a href="https://github.com/tochiResources/osb-toolkit/commit/2b3859e">#2b3859e</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Implement Line2d in the runtime scene resolver, add the line leaf to the 2D wire model with a native create operation, regenerate the 40-tag/152-operation contract and SDKs, expose the TS/C# entry clients, and cover line baking in Rust, TypeScript and C#.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expose sampled flip state on sprites (<a href="https://github.com/tochiResources/osb-toolkit/commit/52b227b">#52b227b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add flipH/flipV to the sampled SpriteState in the Rust contract and native bridge, regenerate the SDK models, and expose FlipHAt/FlipVAt (flipHAt/flipVAt, flip_h_at/flip_v_at) on the clean and convenience sprite clients. Regression coverage now runs in the Rust, TypeScript, C#, Go, Java and Python suites.

</details>
</li>
</ul>

</details>

## 0.8.0 (December 2026)

<details>
<summary>New features</summary>

<ul>
<li>
<details>
<summary>Regenerate SDKs with the scene class surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/1fa0469">#1fa0469</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Regenerate the OpenAPI contract, generated models, clean clients, bindings and docs for the expanded scene/object/helper tree. Update the clean emitters for the new tags and the TypeScript/C# collisions, expose the generated classes from both entry surfaces, and add TS/C# regression coverage for scene generation, object parsing and text layout.

</details>
</li>
</ul>

</details>

<details>
<summary>Bug fixes</summary>

<ul>
<li>
<details>
<summary>Harden storyboards, optimization and SDK bindings (<a href="https://github.com/tochiResources/osb-toolkit/commit/22543b2">#22543b2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Fix runtime command/loop/parameter sampling, optimizer merging and HSB export, diagnostics overlap/event handling, 2D scene inheritance/validation and sprite transforms, and 3D bake/mesh/loop/retime defects. Fix beatmap slider repeats, timing lookups, combo assignment and .osu export formatting. Align native bridge parameter fallback, scene2d bake embedding, Rust SDK scene defaults, and generated clean/SDK Optimize wrappers and docs; add regression and rich export coverage across SDKs.

</details>
</li>
</ul>

</details>

<details>
<summary>Documentation</summary>

<ul>
<li>
<details>
<summary>Finalize the scene surface and clean checks (<a href="https://github.com/tochiResources/osb-toolkit/commit/0808bba">#0808bba</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Document the 3D scene/object/generator/text surface, drop the now-unused TypeScript option guards, and fix the test assertions so dbx check is warning-free. The final plan/bug-log status and all validation suites are green.

</details>
</li>
</ul>

</details>

## 0.7.0 (December 2026)

<details>
<summary>New features</summary>

- Extend optimization with groups sprites and osu hooks ([#59e5335](https://github.com/tochiResources/osb-toolkit/commit/59e5335) by [T0chi](https://github.com/T0chi))
- Type scene timelines and add runtime transactions ([#f4ac37b](https://github.com/tochiResources/osb-toolkit/commit/f4ac37b) by [T0chi](https://github.com/T0chi))
- Add storyboard video export and mapset archives ([#639f920](https://github.com/tochiResources/osb-toolkit/commit/639f920) by [T0chi](https://github.com/T0chi))
- Extend image generation and atlas packing ([#dc5a162](https://github.com/tochiResources/osb-toolkit/commit/dc5a162) by [T0chi](https://github.com/T0chi))
- Add splines, fitting, stroking and polygon booleans ([#96c24f2](https://github.com/tochiResources/osb-toolkit/commit/96c24f2) by [T0chi](https://github.com/T0chi))
- Add image compositing effects and metadata ([#4b59d6e](https://github.com/tochiResources/osb-toolkit/commit/4b59d6e) by [T0chi](https://github.com/T0chi))
- Extend image filters and effects ([#67bcc14](https://github.com/tochiResources/osb-toolkit/commit/67bcc14) by [T0chi](https://github.com/T0chi))
- Flatten loop groups during optimization ([#d881983](https://github.com/tochiResources/osb-toolkit/commit/d881983) by [T0chi](https://github.com/T0chi))

</details>

## 0.6.1 (December 2026)

<details>
<summary>Refactors</summary>

- Remove the unplanned Generator.exportOsb operation ([#52320f6](https://github.com/tochiResources/osb-toolkit/commit/52320f6) by [T0chi](https://github.com/T0chi))

</details>

## 0.6.0 (December 2026)

<details>
<summary>New features</summary>

- Add typed sprite command helpers to the generated clients ([#5163994](https://github.com/tochiResources/osb-toolkit/commit/5163994) by [T0chi](https://github.com/T0chi))

</details>

## 0.5.0 (December 2026)

<details>
<summary>New features</summary>

- Lay out text planes against a glyph atlas ([#8baa142](https://github.com/tochiResources/osb-toolkit/commit/8baa142) by [T0chi](https://github.com/T0chi))

</details>

## 0.4.0 (December 2026)

<details>
<summary>New features</summary>

- Add look-at, billboard and trail scene helpers ([#8b95a0c](https://github.com/tochiResources/osb-toolkit/commit/8b95a0c) by [T0chi](https://github.com/T0chi))
- Apply easing and retiming to whole 3D scenes ([#a6309f5](https://github.com/tochiResources/osb-toolkit/commit/a6309f5) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

- Add cross-language easing and timeline golden vectors ([#42141d4](https://github.com/tochiResources/osb-toolkit/commit/42141d4) by [T0chi](https://github.com/T0chi))

</details>

## 0.3.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Codegen
- Split Curve/Parsing and rename ImageGen ([#f77dbb3](https://github.com/tochiResources/osb-toolkit/commit/f77dbb3) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>New features</summary>

#### Codegen
- Embed 2D scenes in 3D nodes ([#1829953](https://github.com/tochiResources/osb-toolkit/commit/1829953) by [T0chi](https://github.com/T0chi))
- Add Generator.exportOsb and authoring docs ([#8f4bc6b](https://github.com/tochiResources/osb-toolkit/commit/8f4bc6b) by [T0chi](https://github.com/T0chi))
- Add 3D scene value ops ([#9ba388f](https://github.com/tochiResources/osb-toolkit/commit/9ba388f) by [T0chi](https://github.com/T0chi))
- Add 2D scene factories and child ops ([#1a614ae](https://github.com/tochiResources/osb-toolkit/commit/1a614ae) by [T0chi](https://github.com/T0chi))
- Add typed Scene2d.generate ([#dd6995d](https://github.com/tochiResources/osb-toolkit/commit/dd6995d) by [T0chi](https://github.com/T0chi))

</details>

## 0.2.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Codegen
- Replace bake3d with Scene3d.generate ([#65cfce8](https://github.com/tochiResources/osb-toolkit/commit/65cfce8) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>New features</summary>

#### Codegen
<ul>
<li>
<details>
<summary>Adopt @tochii/errors for the TS and C# SDKs (<a href="https://github.com/tochiResources/osb-toolkit/commit/50f6076">#50f6076</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Generated TypeScript runtime errors now extend `TochiResError` and map HTTP statuses to the shared `Api*` codes, and the C# `ApiException` plus `osbTKException` extend `TochiResException`, so codes and categories cross the native bridge unchanged.
- Add generator post-process steps for both languages so regeneration keeps the shared base classes, depend on the published `@tochii/errors` 0.1.11 and `TochiRes.Errors` 0.1.11, and cover the behaviour with SDK tests.
- The C# exception and transport adopt the `osbTK` casing while they are rewired here.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Fold the stateless surface into the Core tag (<a href="https://github.com/tochiResources/osb-toolkit/commit/e929fbb">#e929fbb</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Tag the version, parsing, easing, curve and origin operations as `Core` so every SDK emits one grouped `Core` client instead of separate Common/Curve/ Animations/Parsing/Origin classes. Operation IDs stay as the stable bridge names until the class-scoped naming pass.
- Update the clean section map and the Rust clean emitter.
- Merge the C++ template's core classes into a `Core` class.
- Rewire the TypeScript, C#, Python, Java and Go entry points and tests.
- Regenerate the contract, SDKs and reference docs.
- Build `packages/shared` before typecheck/test and alias its source in the core tests so the cold-cache workflow is race-free.

</details>
</li>
</ul>

#### Client
- Add packages/js/src/core ([#7c8b86e](https://github.com/tochiResources/osb-toolkit/commit/7c8b86e) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/client/helpers (part 2) ([#70d0ee5](https://github.com/tochiResources/osb-toolkit/commit/70d0ee5) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/client/helpers (part 1) ([#548e38a](https://github.com/tochiResources/osb-toolkit/commit/548e38a) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/client ([#8715e1e](https://github.com/tochiResources/osb-toolkit/commit/8715e1e) by [T0chi](https://github.com/T0chi))
- Add packages/js/src ([#12bfdb8](https://github.com/tochiResources/osb-toolkit/commit/12bfdb8) by [T0chi](https://github.com/T0chi))
- Add packages/js ([#f231a1b](https://github.com/tochiResources/osb-toolkit/commit/f231a1b) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Codegen
<ul>
<li>
<details>
<summary>Skip empty clean option models (<a href="https://github.com/tochiResources/osb-toolkit/commit/aeeaa64">#aeeaa64</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Filter clean option models by a non-zero property count in the TypeScript, C#, Java, Python and Go emitters. `HandleRequest` and `SegmentRequest` only carry handle fields, so their clean options were emitted as empty interfaces/classes/structs/dataclasses.
- Regenerate the bindings, which drops `HandleOptions` and `SegmentOptions` and leaves handle-bound operations with parameterless signatures.

</details>
</li>
</ul>

</details>

<details>
<summary>Refactors</summary>

- Strip internal references from source comments ([#c19acc2](https://github.com/tochiResources/osb-toolkit/commit/c19acc2) by [T0chi](https://github.com/T0chi))

#### Codegen
<ul>
<li>
<details>
<summary>Scope the Core operations to their tag (<a href="https://github.com/tochiResources/osb-toolkit/commit/0040490">#0040490</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Rename the stateless bridge operations from their historical Common/Parsing/Animations/Curve/Origin prefixes to Core.* so every operation ID prefix now matches its tag. Paths and operation IDs stay identical, so the generated clients and the native dispatch keep agreeing on the op name.
- paths.rs: rename the 20 Core operations and their /bridge paths
- osb-native: rename the exec/runtime dispatch keys and error messages
- osb-sdk + hand-written C++/C#/Python/Go/TS entries: use the new ops
- clean/cpp.ts: emit Core.easingValue
- doc.rs: assert operation IDs are class-scoped and match their paths
- regenerate the contract, SDKs, clean clients and reference docs

</details>
</li>
</ul>

</details>

<details>
<summary>Styles</summary>

<ul>
<li>
<details>
<summary>Apply the v3 formatter (<a href="https://github.com/tochiResources/osb-toolkit/commit/832a326">#832a326</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Oxfmt from the v3 toolchain reformats the source, scripts and docs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Reformat with the v2 toolchain (<a href="https://github.com/tochiResources/osb-toolkit/commit/98426d4">#98426d4</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Oxfmt from the v2 toolchain now formats Markdown tables and reflows a few TypeScript expressions.

</details>
</li>
</ul>

</details>

<details>
<summary>Tests</summary>

- Cover clean result unwrapping ([#29dae0d](https://github.com/tochiResources/osb-toolkit/commit/29dae0d) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Cover the handle-bound clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/0d78ffc">#0d78ffc</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Exercise the generated clean Layer/Sprite injection and options types from TypeScript, Python, Java and Go.

</details>
</li>
</ul>

#### Codegen
<ul>
<li>
<details>
<summary>Guard against empty clean option models (<a href="https://github.com/tochiResources/osb-toolkit/commit/c35dede">#c35dede</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Scan every binding for `HandleOptions`/`SegmentOptions` and reject empty TypeScript option interfaces, so a request that becomes handle-only cannot reintroduce an empty options type.

</details>
</li>
</ul>

#### Client
- Add packages/js/tests ([#2db42b1](https://github.com/tochiResources/osb-toolkit/commit/2db42b1) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

- Move the toolchain config into the Vite+ plugin ([#8388f5e](https://github.com/tochiResources/osb-toolkit/commit/8388f5e) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Move the package pack and test config into toolchain.vite (<a href="https://github.com/tochiResources/osb-toolkit/commit/2fd5387">#2fd5387</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move the standalone `tsdown.config.ts` (pack) and `vitest.config.ts` (test) options into each workspace's `dbx.config.ts` and let sync generate the corresponding `vite.config.ts` shims. Run `vp pack` / `vp test run` from the package scripts, and ignore the generated workspace shims in the formatter.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Migrate the dbx config to v3 (<a href="https://github.com/tochiResources/osb-toolkit/commit/ed77037">#ed77037</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Let the v3 sync migrate the config: include `DEFAULT_FMT_IGNORE_PATTERNS`, seed `tsconfig.workspaces.json`, write the `.vite-hooks` dispatcher instead of husky, and stop managing the standalone `.oxfmtrc.json` / `.oxlintrc.json` in Vite+ mode.
- Ignore the managed `commitlint.config.mjs` in the formatter so sync and check stay stable, and regenerate the workflows, commitlint config and editor settings for v3.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Migrate the dbx config to v2 (<a href="https://github.com/tochiResources/osb-toolkit/commit/c3d48a8">#c3d48a8</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- v2 replaced `changelog.workflows` with the `ci` section and moved commitlint scopes under `changelog.commitlint`; without this migration the sync deletes the generated workflows and commitlint config.
- Adopt the v2 sync output: `.oxfmtrc.json`/`.oxlintrc.json` from the Vite+ fmt/lint sections, the typed Vite shim, per-workspace manifests, and the project metadata it writes (`repository.directory`, `git+` URLs). Workspace projects keep Vite config generation off, and `.gitignore` now keeps only the manifests under nested `.dbx` trees.

</details>
</li>
</ul>

</details>

<details>
<summary>Chores</summary>

<ul>
<li>
<details>
<summary>Relicense osb-toolkit as MIT (<a href="https://github.com/tochiResources/osb-toolkit/commit/e672bc7">#e672bc7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The host plug-in generator and its shared types now live in osb-to-plugin, so the remaining engine, contract and SDK code no longer needs the BSD-3-Clause OpenFX compatibility default. Update the LICENSE, Cargo/npm/ Python metadata, README and the OpenAPI document, and make the installer default MIT while keeping BSD-3-Clause selectable.

</details>
</li>
</ul>

#### Deps
- Bump `@tochii/errors` to `0.1.14` ([#2dbcab0](https://github.com/tochiResources/osb-toolkit/commit/2dbcab0) by [T0chi](https://github.com/T0chi))
- Bump the deltabox toolchain to 3.1.7 ([#0f57ca7](https://github.com/tochiResources/osb-toolkit/commit/0f57ca7) by [T0chi](https://github.com/T0chi))
- Upgrade to the deltabox toolchain 3.1.6 ([#d980eef](https://github.com/tochiResources/osb-toolkit/commit/d980eef) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Adopt the stable v3 toolchain and Vite+ tooling (<a href="https://github.com/tochiResources/osb-toolkit/commit/66c3918">#66c3918</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move to `@deltabox/toolchain` 3.0.0 and `vite-plus` 1.10.0, and drop the standalone `vite`, `vitest`, `tsdown` and `unrun` dependencies in favour of the `vp` commands.

</details>
</li>
</ul>

</details>

<details>
<summary>Other changes</summary>

<ul>
<li>
<details>
<summary>Document the clean client classes (<a href="https://github.com/tochiResources/osb-toolkit/commit/987be9c">#987be9c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Each generated clean class now carries a class-level doc block in its language-native form. Go already had the class comment.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Document clean accessors and parameters (<a href="https://github.com/tochiResources/osb-toolkit/commit/a52699a">#a52699a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Every clean client method now carries a language-native doc block: the summary, one entry per positional/options parameter, and the unwrapped return description. This applies to TypeScript JSDoc, C# XML docs, Python docstrings, Java Javadoc and Go comments.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Order overloads by arity for every option (<a href="https://github.com/tochiResources/osb-toolkit/commit/143e06a">#143e06a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Emit one positional overload per arity from the required count to the full option set, ordered smallest-first, with the options form last. Remove the eight-property cutoff so every options-based operation gets the convenience surface.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Unwrap clean result wrappers (<a href="https://github.com/tochiResources/osb-toolkit/commit/572dcc0">#572dcc0</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Return ordinary values from the clean clients (void for OkResult, numbers/strings/booleans and optional points for the other single-field result wrappers) across all SDKs, and adapt the TypeScript effect runtime to the new signatures.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add positional overloads for clean options (<a href="https://github.com/tochiResources/osb-toolkit/commit/3c0d41f">#3c0d41f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Methods whose clean options have fewer than eight properties also accept the individual values positionally, so the generated clients stay convenient without hand-written wrappers.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Generate clean options and handle-bound clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/9831bda">#9831bda</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add clean &lt;X&gt;Options types without binding props and make the generated Layer/Sprite classes own their handles across TypeScript, C#, Python, Java and Go.

</details>
</li>
</ul>

- Generate the TypeScript clean client ([#23cea42](https://github.com/tochiResources/osb-toolkit/commit/23cea42) by [T0chi](https://github.com/T0chi))
- Regenerate the protected TS transport ([#d411c54](https://github.com/tochiResources/osb-toolkit/commit/d411c54) by [T0chi](https://github.com/T0chi))
- Refresh generated clients ([#04cddd7](https://github.com/tochiResources/osb-toolkit/commit/04cddd7) by [T0chi](https://github.com/T0chi))

#### Client
- Add packages/js/src/generated/models (part 16) ([#b568539](https://github.com/tochiResources/osb-toolkit/commit/b568539) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 15) ([#582571a](https://github.com/tochiResources/osb-toolkit/commit/582571a) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 14) ([#e0cca40](https://github.com/tochiResources/osb-toolkit/commit/e0cca40) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 13) ([#29eabdd](https://github.com/tochiResources/osb-toolkit/commit/29eabdd) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 12) ([#14f5b27](https://github.com/tochiResources/osb-toolkit/commit/14f5b27) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 11) ([#eda0615](https://github.com/tochiResources/osb-toolkit/commit/eda0615) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 10) ([#cdfab2b](https://github.com/tochiResources/osb-toolkit/commit/cdfab2b) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 9) ([#25c9f66](https://github.com/tochiResources/osb-toolkit/commit/25c9f66) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 8) ([#ff9fa37](https://github.com/tochiResources/osb-toolkit/commit/ff9fa37) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 7) ([#07e859c](https://github.com/tochiResources/osb-toolkit/commit/07e859c) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 6) ([#3cfe64c](https://github.com/tochiResources/osb-toolkit/commit/3cfe64c) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 5) ([#d83a339](https://github.com/tochiResources/osb-toolkit/commit/d83a339) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 4) ([#9b3e636](https://github.com/tochiResources/osb-toolkit/commit/9b3e636) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 3) ([#1f94646](https://github.com/tochiResources/osb-toolkit/commit/1f94646) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 2) ([#526a13e](https://github.com/tochiResources/osb-toolkit/commit/526a13e) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/models (part 1) ([#2809ad7](https://github.com/tochiResources/osb-toolkit/commit/2809ad7) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/api (part 3) ([#72ae6bb](https://github.com/tochiResources/osb-toolkit/commit/72ae6bb) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/api (part 2) ([#a696c36](https://github.com/tochiResources/osb-toolkit/commit/a696c36) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated/api (part 1) ([#c6c7327](https://github.com/tochiResources/osb-toolkit/commit/c6c7327) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/generated ([#4a2d460](https://github.com/tochiResources/osb-toolkit/commit/4a2d460) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Other changes</summary>

<ul>
<li>
<details>
<summary>Make the clean clients the primary TypeScript surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/f8732cb">#f8732cb</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Wire the runtime and Core entries to the generated clean clients, bind layers/sprites through the runtime, and move the authoring tests to the clean overloads.

</details>
</li>
</ul>

</details>
