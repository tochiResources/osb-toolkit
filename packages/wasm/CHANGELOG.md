# Changelog

## 0.21.0 (December 2026)

<!-- release:start -->

<details>
<summary>New features</summary>

#### Api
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


## 0.20.0 (December 2026)

<details>
<summary>New features</summary>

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
- Add binary runtime transport and native media host ([#5c5bdf0](https://github.com/tochiResources/osb-toolkit/commit/5c5bdf0) by [T0chi](https://github.com/T0chi))

#### Api
- Export storyboard `segments` and frames at `time`/`times` from the media exports ([#3ca152d](https://github.com/tochiResources/osb-toolkit/commit/3ca152d) by [T0chi](https://github.com/T0chi))
- Move `Beatmap.hitObjectPositionAt` to `OsuPlayfield.hitObjectPositionAt` ([#a3508d1](https://github.com/tochiResources/osb-toolkit/commit/a3508d1) by [T0chi](https://github.com/T0chi))
- Expose beatmap positions, GPU adapters and save pickers ([#506e639](https://github.com/tochiResources/osb-toolkit/commit/506e639) by [T0chi](https://github.com/T0chi))

#### Runtime
- Decode more audio formats and keep originals behind After Effects WAV copies ([#0628bde](https://github.com/tochiResources/osb-toolkit/commit/0628bde) by [T0chi](https://github.com/T0chi))
- Composite gameplay and storyboard opacity as flattened passes ([#37303bc](https://github.com/tochiResources/osb-toolkit/commit/37303bc) by [T0chi](https://github.com/T0chi))

#### Release
- Ship versioned native JS libraries and progress-aware clients ([#64a4ceb](https://github.com/tochiResources/osb-toolkit/commit/64a4ceb) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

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
<summary>Documentation</summary>

- Refresh guides and regenerate example pages ([#e2c3f6a](https://github.com/tochiResources/osb-toolkit/commit/e2c3f6a) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

- Clean up test artifacts on exit and failures ([#a71a4a7](https://github.com/tochiResources/osb-toolkit/commit/a71a4a7) by [T0chi](https://github.com/T0chi))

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

- Regenerate SDK clients and reference docs for storyboard export segments ([#79df347](https://github.com/tochiResources/osb-toolkit/commit/79df347) by [T0chi](https://github.com/T0chi))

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
- Regenerate SDKs for 3D projections and cache operations ([#b6db278](https://github.com/tochiResources/osb-toolkit/commit/b6db278) by [T0chi](https://github.com/T0chi))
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

#### Native
- Add gameplay layer operations ([#2f14f70](https://github.com/tochiResources/osb-toolkit/commit/2f14f70) by [T0chi](https://github.com/T0chi))

#### Sdk
- Add osu! mods, replay modes and auto replay generation ([#a997679](https://github.com/tochiResources/osb-toolkit/commit/a997679) by [T0chi](https://github.com/T0chi))
- Render beatmap gameplay, hitsounds and storyboard frames ([#ecf13a8](https://github.com/tochiResources/osb-toolkit/commit/ecf13a8) by [T0chi](https://github.com/T0chi))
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

#### Wasm
<ul>
<li>
<details>
<summary>Load WASM asynchronously and surface real load errors (<a href="https://github.com/tochiResources/osb-toolkit/commit/7094124e4355b0ac172f588a42edf019f31522c3">#7094124</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Emit a patched `osb_wasm_async.js` loader that compiles with async `WebAssembly.compile()` instead of the synchronous `new WebAssembly.Module()`. Add `/async`, `/async/node` and `/async/browser` entry points to the WASM and JS SDKs so hosts like CEP/NW.js can await `initialize()` before creating a client, and aggregate every probed loader path with its actual error instead of reporting only the last candidate.

</details>
</li>
</ul>

- Publish CommonJS builds of every entry point alongside ESM ([#f0082a0](https://github.com/tochiResources/osb-toolkit/commit/f0082a0) by [T0chi](https://github.com/T0chi))
- Ship a WebAssembly 1.0 build behind `@tochii/osb-sdk-wasm/compat` for Node 12+ ([#327df95](https://github.com/tochiResources/osb-toolkit/commit/327df95) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Wasm
<ul>
<li>
<details>
<summary>Create output parent directories for project packs on WASM (<a href="https://github.com/tochiResources/osb-toolkit/commit/bfa5b16ed4d4c79dd6ea6fe5c042eb1f440e809e">#bfa5b16</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- `Project.packFolder` computed the output parent with the WASM build's Unix `Path` semantics, so a Windows path (with backslashes) produced an empty parent and failed while creating directories. Derive the parent from either separator instead, and cover pack/open/unpack in the WASM memory and Node hosts.

</details>
</li>
</ul>

</details>

<details>
<summary>Tests</summary>

#### Wasm
- Expect the storybrew support scripts under `scriptslibrary/` ([#a159c08](https://github.com/tochiResources/osb-toolkit/commit/a159c08) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Openapi
- Regenerate SDKs and docs for media gameplay exports ([#745e12c](https://github.com/tochiResources/osb-toolkit/commit/745e12c) by [T0chi](https://github.com/T0chi))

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

#### Wasm
- Normalize in-memory IO paths without `String.prototype.replaceAll` ([#b898088](https://github.com/tochiResources/osb-toolkit/commit/b898088) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

#### Native
- Rename `osb-parser-ae` to `osb-ae`, `port_ops` to `interop_ops`, add `snapshotAe` ([#9b2cb30](https://github.com/tochiResources/osb-toolkit/commit/9b2cb30) by [T0chi](https://github.com/T0chi))

</details>

## 0.13.1 (December 2026)

<details>
<summary>Other changes</summary>

#### Sdk
- Regenerate SDK clients and update tests for the new contract ([#c3ac6e5](https://github.com/tochiResources/osb-toolkit/commit/c3ac6e5) by [T0chi](https://github.com/T0chi))

</details>

## 0.13.0 (December 2026)

<details>
<summary>New features</summary>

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
<summary>Refactors</summary>

- Centralize native package types ([#c692d80](https://github.com/tochiResources/osb-toolkit/commit/c692d80) by [T0chi](https://github.com/T0chi))

</details>

## 0.10.0 (December 2026)

<details>
<summary>New features</summary>

- Add createStoryboard dispose option and SDK interfaces ([#b42ad3b](https://github.com/tochiResources/osb-toolkit/commit/b42ad3b) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add scoped storyboard creation helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/3fef1e7">#3fef1e7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add createStoryboard/create_storyboard/CreateStoryboard helpers with optional runtime options across TypeScript, C#, Python, Java, Go, Rust and C++ so runtimes are released on normal completion, errors and async rejections. Migrate authoring examples and docs to the scoped helpers and add regression coverage.

</details>
</li>
</ul>

</details>

<details>
<summary>Bug fixes</summary>

- Use wasm Runtime free for release ([#fb54057](https://github.com/tochiResources/osb-toolkit/commit/fb54057) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Merge stateless facade into folder index ([#ce90506](https://github.com/tochiResources/osb-toolkit/commit/ce90506) by [T0chi](https://github.com/T0chi))
- Remove wasm runtime createSprite helper and simplify io subpaths ([#bdd092b](https://github.com/tochiResources/osb-toolkit/commit/bdd092b) by [T0chi](https://github.com/T0chi))
- Split generated stateless native api by noun ([#2c20e30](https://github.com/tochiResources/osb-toolkit/commit/2c20e30) by [T0chi](https://github.com/T0chi))
- Split native runtime and route audio through generator ([#2c6098b](https://github.com/tochiResources/osb-toolkit/commit/2c6098b) by [T0chi](https://github.com/T0chi))
- Restore Runtime and Generator names and wasm dispose ([#0b2ec76](https://github.com/tochiResources/osb-toolkit/commit/0b2ec76) by [T0chi](https://github.com/T0chi))
- Rename runtime class and parameters to OsbRuntime and sb ([#026ae04](https://github.com/tochiResources/osb-toolkit/commit/026ae04) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Rename runtime free to dispose (<a href="https://github.com/tochiResources/osb-toolkit/commit/4c51e8d">#4c51e8d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Renames the TypeScript runtime and generator cleanup method to dispose across the native wrapper, SDK clients, tests, examples and authoring docs.

</details>
</li>
</ul>

</details>

<details>
<summary>Chores</summary>

- Update workspace tooling configuration ([#147fe5f](https://github.com/tochiResources/osb-toolkit/commit/147fe5f) by [T0chi](https://github.com/T0chi))

</details>

## 0.3.0 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Codegen
- Retire wire aliases and repair C++ clean clients ([#586ba93](https://github.com/tochiResources/osb-toolkit/commit/586ba93) by [T0chi](https://github.com/T0chi))

</details>

## 0.2.0 (October 2026)

<details>
<summary>New features</summary>

#### Codegen
- Add packages/wasm/src ([#6da133e](https://github.com/tochiResources/osb-toolkit/commit/6da133e) by [T0chi](https://github.com/T0chi))
- Add packages/wasm ([#00f7882](https://github.com/tochiResources/osb-toolkit/commit/00f7882) by [T0chi](https://github.com/T0chi))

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

</details>

<details>
<summary>Tests</summary>

#### Codegen
- Add packages/wasm/tests ([#9a16ca9](https://github.com/tochiResources/osb-toolkit/commit/9a16ca9) by [T0chi](https://github.com/T0chi))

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
