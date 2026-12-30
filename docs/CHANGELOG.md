# Changelog

## 0.20.1 (December 2026)

<!-- release:start -->

<details>
<summary>Documentation</summary>

<ul>
<li>
<details>
<summary>Link internal repository paths to GitHub (<a href="https://github.com/tochiResources/osb-toolkit/commit/5520a495b6c396ec0468a2dde817a95304d18e36">#5520a49</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Wrap source, fixture, script, package and artifact references in the guide, example indexes and generated docs as repository links. Add a shared linkifier for generated example pages and benchmark media reports.

</details>
</li>
</ul>

</details>

<!-- release:end -->


## 0.20.0 (December 2026)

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
- Show concrete return types and type hierarchies in the SDK reference ([#17d5aec](https://github.com/tochiResources/osb-toolkit/commit/17d5aec) by [T0chi](https://github.com/T0chi))
- Add the architecture diagrams to the docs site ([#c4bcd2b](https://github.com/tochiResources/osb-toolkit/commit/c4bcd2b) by [T0chi](https://github.com/T0chi))
- Use the `@tochii/cep` favicon for the documentation site ([#23c2d31](https://github.com/tochiResources/osb-toolkit/commit/23c2d31) by [T0chi](https://github.com/T0chi))
- Add `osb-gpu`, `osb-gameplay` and `osb-sqlite` to the architecture diagrams, fix stale edges ([#bfffb8e](https://github.com/tochiResources/osb-toolkit/commit/bfffb8e) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

#### Deps
- Bump `@deltabox/toolchain` to `3.5.1` and drop the Railway `CI=` docs build workaround ([#e11edc5](https://github.com/tochiResources/osb-toolkit/commit/e11edc5) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.6 (December 2026)

<details>
<summary>Build system</summary>

#### Docs
- Add a `railpack.json` for Railway and raise the docs build heap to 8 GB ([#c203ef5](https://github.com/tochiResources/osb-toolkit/commit/c203ef5) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.5 (December 2026)

<details>
<summary>Documentation</summary>

- Refresh the C# benchmark results now that video exports use the GPU ([#68d5421](https://github.com/tochiResources/osb-toolkit/commit/68d5421) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.4 (December 2026)

<details>
<summary>Tests</summary>

#### Js
- Accept any `@deltabox/toolchain` version in the catalog layout test ([#8c1bcbb](https://github.com/tochiResources/osb-toolkit/commit/8c1bcbb) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.3 (December 2026)

<details>
<summary>Chores</summary>

#### Openapi
- Regenerate the SDK clients and reference for `0.20.1` ([#397593b](https://github.com/tochiResources/osb-toolkit/commit/397593b) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.2 (December 2026)

<details>
<summary>Documentation</summary>

- Update the benchmark results for `0.20.0` ([#ca4fa5a](https://github.com/tochiResources/osb-toolkit/commit/ca4fa5a) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.1 (December 2026)

<details>
<summary>Chores</summary>

#### Openapi
- Regenerate the SDK clients and reference for `0.19.2` ([#1e6fa16](https://github.com/tochiResources/osb-toolkit/commit/1e6fa16) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.0 (December 2026)

<details>
<summary>New features</summary>

#### Runtime
- Keep mapset paths for AE footage and count image-sequence frames on disk ([#06d6764](https://github.com/tochiResources/osb-toolkit/commit/06d6764) by [T0chi](https://github.com/T0chi))

#### Api
- Add `Project.clearData` to drop the stored project rows while keeping settings ([#d6e02ce](https://github.com/tochiResources/osb-toolkit/commit/d6e02ce) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

#### Deps-dev
- Bump `openapi-generator-cli`, `mermaid`, `puppeteer` and `chart.js` ([#cc1769a](https://github.com/tochiResources/osb-toolkit/commit/cc1769a) by [T0chi](https://github.com/T0chi))

</details>

## 0.18.1 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Cpp
- Build the C++ examples against the generated `StoryboardOptions` and transactions ([#6b4b411](https://github.com/tochiResources/osb-toolkit/commit/6b4b411) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

#### Codegen
- Drop unused imports and emit 4-space indented stateless TypeScript ([#aa5ae90](https://github.com/tochiResources/osb-toolkit/commit/aa5ae90) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Refresh the media export benchmark results ([#36f901a](https://github.com/tochiResources/osb-toolkit/commit/36f901a) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Openapi
- Bump the SDK specs, reference and Rust examples lockfile to `0.19.0` ([#a80c5e5](https://github.com/tochiResources/osb-toolkit/commit/a80c5e5) by [T0chi](https://github.com/T0chi))

</details>

## 0.18.0 (December 2026)

<details>
<summary>New features</summary>

#### Sdk
- Drop the hand-written SDK runtimes, speed up media exports and comment the examples ([#ae8b620](https://github.com/tochiResources/osb-toolkit/commit/ae8b620) by [T0chi](https://github.com/T0chi))

</details>

## 0.17.3 (December 2026)

<details>
<summary>Build system</summary>

#### Deps-dev
- Bump `@deltabox/toolchain` to 3.4.14 and resync every project manifest ([#6cb4271](https://github.com/tochiResources/osb-toolkit/commit/6cb4271) by [T0chi](https://github.com/T0chi))

</details>

## 0.17.2 (December 2026)

<details>
<summary>Documentation</summary>

- Describe the SDKs as generated from a shared OpenAPI contract and fix the README contents ([#76f5945](https://github.com/tochiResources/osb-toolkit/commit/76f5945) by [T0chi](https://github.com/T0chi))

</details>

## 0.17.1 (December 2026)

<details>
<summary>Documentation</summary>

- Space out and comment the SDK examples and regenerate `docs/examples` ([#2e6150a](https://github.com/tochiResources/osb-toolkit/commit/2e6150a) by [T0chi](https://github.com/T0chi))
- Correct the authoring, getting started and home pages after the docs audit ([#0c1147d](https://github.com/tochiResources/osb-toolkit/commit/0c1147d) by [T0chi](https://github.com/T0chi))

</details>

## 0.17.0 (December 2026)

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

</details>

<details>
<summary>New features</summary>

#### Api
- Export storyboard `segments` and frames at `time`/`times` from the media exports ([#3ca152d](https://github.com/tochiResources/osb-toolkit/commit/3ca152d) by [T0chi](https://github.com/T0chi))
- Expose beatmap positions, GPU adapters and save pickers ([#506e639](https://github.com/tochiResources/osb-toolkit/commit/506e639) by [T0chi](https://github.com/T0chi))

#### Native
- Add a retained media export benchmark over the shared native library ([#add11f2](https://github.com/tochiResources/osb-toolkit/commit/add11f2) by [T0chi](https://github.com/T0chi))

#### Release
- Ship versioned native JS libraries and progress-aware clients ([#64a4ceb](https://github.com/tochiResources/osb-toolkit/commit/64a4ceb) by [T0chi](https://github.com/T0chi))

#### Runtime
- Add `dofSprites`/`lodSprites` fallbacks and native AE baking ([#ac99b45](https://github.com/tochiResources/osb-toolkit/commit/ac99b45) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Runtime
- Follow osu! for lead-in, `audioOffset`, rate-mod audio and fade-ins in media exports ([#9fb2e85](https://github.com/tochiResources/osb-toolkit/commit/9fb2e85) by [T0chi](https://github.com/T0chi))

#### Sdk
- Include `clearCache` in operation coverage manifests ([#b159ec8](https://github.com/tochiResources/osb-toolkit/commit/b159ec8) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

#### Runtime
- Limit `WorldSpace` to scale, size and matrices ([#3dd192f](https://github.com/tochiResources/osb-toolkit/commit/3dd192f) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Load beatmaps through `loadMapset` and `getBeatmap` in the runtime examples ([#52970f6](https://github.com/tochiResources/osb-toolkit/commit/52970f6) by [T0chi](https://github.com/T0chi))
- Pass `Uint8Array` bytes to `Parsing` in the TypeScript `sprites3d` example ([#feae801](https://github.com/tochiResources/osb-toolkit/commit/feae801) by [T0chi](https://github.com/T0chi))
- Document beatmap hitsounds and regenerate the reference and example pages ([#039bfe8](https://github.com/tochiResources/osb-toolkit/commit/039bfe8) by [T0chi](https://github.com/T0chi))
- Refresh binary transport guides and benchmark snapshot ([#f01e961](https://github.com/tochiResources/osb-toolkit/commit/f01e961) by [T0chi](https://github.com/T0chi))
- Refresh guides and regenerate example pages ([#e2c3f6a](https://github.com/tochiResources/osb-toolkit/commit/e2c3f6a) by [T0chi](https://github.com/T0chi))
- Document and chart the expanded benchmark suite ([#337174f](https://github.com/tochiResources/osb-toolkit/commit/337174f) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Regenerate examples and architecture artifacts (<a href="https://github.com/tochiResources/osb-toolkit/commit/52eeaeaeb53d4e63da78c019d7a05df3af6dcedd">#52eeaea</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Refresh generated example pages and the class diagram after the formatter and client-factory changes.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Document raw binary IO, explicit clients and debug builds (<a href="https://github.com/tochiResources/osb-toolkit/commit/e4ec859fdcc3d4a495e6d0e7459bf3d0eee9e20e">#e4ec859</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Refresh the SDK guides and generated SDK reference for the synchronous TypeScript client methods, createClient() usage, raw binary IO transport and debug-by-default build profile.

</details>
</li>
</ul>

- Use `OsbEasing` in authoring examples ([#b901807](https://github.com/tochiResources/osb-toolkit/commit/b901807) by [T0chi](https://github.com/T0chi))

#### Sdk
- Add `@tochii/osb-sdk-wasm` as the eighth SDK ([#95f08c0](https://github.com/tochiResources/osb-toolkit/commit/95f08c0) by [T0chi](https://github.com/T0chi))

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

#### Openapi
- Regenerate SDKs and docs for effects, AEP and media APIs ([#112a001](https://github.com/tochiResources/osb-toolkit/commit/112a001) by [T0chi](https://github.com/T0chi))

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

## 0.16.1 (December 2026)

<details>
<summary>Chores</summary>

#### Deps-dev
- Sync docs toolchain manifest to 3.3.0 ([#0efcb1b](https://github.com/tochiResources/osb-toolkit/commit/0efcb1b) by [T0chi](https://github.com/T0chi))

</details>

## 0.16.0 (December 2026)

<details>
<summary>New features</summary>

#### Runtime
- Evaluate After Effects keyframes exactly ([#23f9819](https://github.com/tochiResources/osb-toolkit/commit/23f9819) by [T0chi](https://github.com/T0chi))
- Parallelize generation and layer object operations ([#8d491ed](https://github.com/tochiResources/osb-toolkit/commit/8d491ed) by [T0chi](https://github.com/T0chi))
- Respect command spans, loops, and bake easings ([#d5cb615](https://github.com/tochiResources/osb-toolkit/commit/d5cb615) by [T0chi](https://github.com/T0chi))

#### Native
- Add gameplay layer operations ([#2f14f70](https://github.com/tochiResources/osb-toolkit/commit/2f14f70) by [T0chi](https://github.com/T0chi))

#### Sdk
- Benchmark the Angelic pipeline and optimization passes ([#d908133](https://github.com/tochiResources/osb-toolkit/commit/d908133) by [T0chi](https://github.com/T0chi))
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
<summary>Benchmark full-length video exports across every SDK (<a href="https://github.com/tochiResources/osb-toolkit/commit/4f298d8ad6337bf9bf66490b8730919ccaec3ac9">#4f298d8</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Time `Media.exportStoryboardVideo` on each benchmark scenario's own storyboard (including `OSBTK_BENCH_OSB`), full length at 320x180/24 fps by default, with `OSBTK_BENCH_VIDEO_WIDTH/HEIGHT/FPS/SECONDS` overrides for quick local checks. Report per-frame and per-second times in the benchmark table and docs charts; the benchmark stays local-only and is not wired into CI.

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

- Benchmark exports and real storyboards from `fixtures/storyboards`, charted in the docs ([#e9df09a](https://github.com/tochiResources/osb-toolkit/commit/e9df09a) by [T0chi](https://github.com/T0chi))
- Add file stat/time IO ops and a hardened `Sqlite` library to every SDK ([#4cb6a94](https://github.com/tochiResources/osb-toolkit/commit/4cb6a94) by [T0chi](https://github.com/T0chi))
- Benchmark every SDK on generated scenarios and real storyboards with `yarn bench` ([#337c63f](https://github.com/tochiResources/osb-toolkit/commit/337c63f) by [T0chi](https://github.com/T0chi))

#### Csharp
- Target `net8.0` instead of `net10.0`, so .NET 8+ hosts such as storybrew can use it ([#c88e86f](https://github.com/tochiResources/osb-toolkit/commit/c88e86f) by [T0chi](https://github.com/T0chi))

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
<summary>Documentation</summary>

- Regenerate the example walkthroughs ([#f83081e](https://github.com/tochiResources/osb-toolkit/commit/f83081e) by [T0chi](https://github.com/T0chi))
- Rename Storyboard by column to Storyboarder ([#791c893](https://github.com/tochiResources/osb-toolkit/commit/791c893) by [T0chi](https://github.com/T0chi))
- Generate an SDK reference with a page per class and model from the per-SDK OpenAPI documents ([#845d30a](https://github.com/tochiResources/osb-toolkit/commit/845d30a) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

#### Sdk
<ul>
<li>
<details>
<summary>Sync the operation manifests and toolchain catalog expectation (<a href="https://github.com/tochiResources/osb-toolkit/commit/8a30e33c852239d75149fbebfaef0d9d0c510061">#8a30e33</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the file IO, Sqlite and Media operations that the manifests were missing (I/O stat/time ops, the SQLite library and the new Media tool ops) to every SDK's operation manifest and regenerate the example docs. Expect the upgraded `@deltabox/toolchain` 3.3.0 catalog entry in the layout test.

</details>
</li>
</ul>

</details>

<details>
<summary>CI</summary>

- Upgrade to `@deltabox/toolchain` 3.3.0 and split CI into one named step per build and test ([#e674fa9](https://github.com/tochiResources/osb-toolkit/commit/e674fa9) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Openapi
- Regenerate SDKs and docs for After Effects details ([#22533fe](https://github.com/tochiResources/osb-toolkit/commit/22533fe) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs and docs for gameplay mods ([#279db56](https://github.com/tochiResources/osb-toolkit/commit/279db56) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs and docs for media gameplay exports ([#745e12c](https://github.com/tochiResources/osb-toolkit/commit/745e12c) by [T0chi](https://github.com/T0chi))

#### Docs
- Record `@deltabox/toolchain` 3.2.1 in the docs manifest ([#124c800](https://github.com/tochiResources/osb-toolkit/commit/124c800) by [T0chi](https://github.com/T0chi))

</details>

## 0.15.1 (December 2026)

<details>
<summary>Documentation</summary>

- Move the project links from `osb-toolkit.tochi.moe` to `osbtk.tochi.moe` ([#892edcc](https://github.com/tochiResources/osb-toolkit/commit/892edcc) by [T0chi](https://github.com/T0chi))

</details>

## 0.15.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Runtime
- Add `Optimize` reduction ops and `AeParseOptions`, default easing intensity to 1 ([#eb32299](https://github.com/tochiResources/osb-toolkit/commit/eb32299) by [T0chi](https://github.com/T0chi))
- Replace `inPoint`/`outPoint` with `activeSpans` and cut texture switches with spans ([#2a540c3](https://github.com/tochiResources/osb-toolkit/commit/2a540c3) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>New features</summary>

#### Sdk
- Regenerate every SDK with the `AfterEffects`, `ImportPlan`, `Project` and other port tags ([#7d25a26](https://github.com/tochiResources/osb-toolkit/commit/7d25a26) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Runtime
- Pin closed active span edges with fades holding the opacity ([#03fba30](https://github.com/tochiResources/osb-toolkit/commit/03fba30) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

#### Native
- Rename `osb-parser-ae` to `osb-ae`, `port_ops` to `interop_ops`, add `snapshotAe` ([#9b2cb30](https://github.com/tochiResources/osb-toolkit/commit/9b2cb30) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Render the refreshed architecture diagrams to SVG ([#a1374fe](https://github.com/tochiResources/osb-toolkit/commit/a1374fe) by [T0chi](https://github.com/T0chi))
- Refresh the architecture diagram sources and the operation manifests ([#a826bbf](https://github.com/tochiResources/osb-toolkit/commit/a826bbf) by [T0chi](https://github.com/T0chi))

</details>

## 0.14.1 (December 2026)

<details>
<summary>Documentation</summary>

- Update diagrams ([#1587d4b](https://github.com/tochiResources/osb-toolkit/commit/1587d4b) by [T0chi](https://github.com/T0chi))

#### Docs
- Document command sampling and generate options and refresh the operation manifests ([#26b46b2](https://github.com/tochiResources/osb-toolkit/commit/26b46b2) by [T0chi](https://github.com/T0chi))
- Regenerate the `mermaid` architecture diagrams ([#cdb98e2](https://github.com/tochiResources/osb-toolkit/commit/cdb98e2) by [T0chi](https://github.com/T0chi))

</details>

## 0.14.0 (December 2026)

<details>
<summary>New features</summary>

#### Api
- Add text rendering, image effect ops and layer-only object factories ([#b91b024](https://github.com/tochiResources/osb-toolkit/commit/b91b024) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

#### Docs
- Update the architecture diagrams to the current state ([#cf43b6c](https://github.com/tochiResources/osb-toolkit/commit/cf43b6c) by [T0chi](https://github.com/T0chi))
- Generate VitePress example pages from `examples` ([#8cb6d8d](https://github.com/tochiResources/osb-toolkit/commit/8cb6d8d) by [T0chi](https://github.com/T0chi))
- Replace the VitePress API reference with the per-SDK OpenAPI documents ([#bf79db5](https://github.com/tochiResources/osb-toolkit/commit/bf79db5) by [T0chi](https://github.com/T0chi))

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
<summary>Sync root changelog versions to non-workspace SDKs (<a href="https://github.com/tochiResources/osb-toolkit/commit/8ed581a18f95694d373d97f78c1a50d47f31f410">#8ed581a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add scripts/changelog.ts and yarn sdk:changelog to propagate the root version and filtered release notes to C#, Java, Python, Go, Rust and C++ manifests and changelogs. Run it from the dbx afterVersion hook via a JSON hook-info flag, switch changelog versioning to individual, expand commitlint scopes, and update the managed changelog workflow to stage SDK manifest/changelog updates.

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
<ul>
<li>
<details>
<summary>Use OIDC trusted publishing for SDK release publishes (<a href="https://github.com/tochiResources/osb-toolkit/commit/e59d7fde6df5dbf2cace1c77884f4dca148e3b36">#e59d7fd</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Switch npm to automatic OIDC trusted publishing (Node 24 job), NuGet to NuGet/login@v1 with a repository NUGET_USER variable, PyPI to pypa/gh-action-pypi-publish (building the wheel in publish-sdks and tagging after upload), and crates.io to rust-lang/crates-io-auth-action with a short-lived CARGO_REGISTRY_TOKEN. Add id-token write permission and remove NPM_TOKEN, NUGET_API_KEY, PYPI_API_TOKEN and CARGO_REGISTRY_TOKEN secrets. Keep Maven Central user token/GPG secrets since it has no official GitHub OIDC trusted publishing flow yet. Update docs with one-time publisher setup.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Enable and customize dbx release workflow for SDK publishing (<a href="https://github.com/tochiResources/osb-toolkit/commit/4fecc504e9cb56f4e7fb31c773148476c9c6a127">#4fecc50</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Enable toolchain.ci.release in vite.config.ts and generate release.yml. The workflow opens a release PR with aggregated changelog notes after the Changelog workflow succeeds, then builds/tests staged SDK artifacts on Windows, Linux, macOS and WASM when the release PR is merged or publish is dispatched. Add scripts/publish-sdks.ts (yarn sdk:publish) to publish only SDKs without an existing version tag, combining multi-platform native assets for NuGet, Maven Central, PyPI and C++ archives, publishing crates/npm/Go tags, and creating the GitHub Release. Update C# arm64 native props, Maven Central publishing metadata, docs, and publishing guide secrets.

</details>
</li>
</ul>

</details>

<details>
<summary>Bug fixes</summary>

#### Ci
<ul>
<li>
<details>
<summary>Drop automatic dev release PRs and create releases on main pushes (<a href="https://github.com/tochiResources/osb-toolkit/commit/fcf2869bc270972173583e3a24607aabb8794c25">#fcf2869</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Remove the open-release-pr job from the changelog workflow so pushes to dev only commit changelog/version updates. On pushes to main, create the root v&lt;version&gt; git tag and GitHub Release from the grouped changelog notes before publishing SDKs, with prerelease detection and idempotent reruns. Update the release workflow documentation and toolchain manifest accordingly.

</details>
</li>
</ul>

#### Deps
<ul>
<li>
<details>
<summary>Resolve Dependabot vulnerabilities and enable security CI (<a href="https://github.com/tochiResources/osb-toolkit/commit/edbbbf336dcfb3b390e435656eaa689929025073">#edbbbf3</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Update vulnerable npm dependency resolutions and direct tools: Vite 6.4.6, tar 8.1.9, undici 8.14.1, dompurify 3.5.1, fast-uri 3.1.9, zod 4.6.7, katex 0.18.10, esbuild 0.25.12, mermaid 12.4.1 and mermaid-cli 12.2.0. Upgrade the Rust runtime zip dependency to 9.9.0 and refresh both lockfiles. Enable toolchain.ci.dependabot security updates with grouped vulnerability PRs and the generated Dependabot security workflow, and enable GitHub's Dependabot security updates setting for the repository.

</details>
</li>
</ul>

</details>

## 0.11.0 (December 2026)

<details>
<summary>New features</summary>

- Add generic scene children and bulk addChildren ([#1e73d92](https://github.com/tochiResources/osb-toolkit/commit/1e73d92) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Expose readonly model collection indexes (<a href="https://github.com/tochiResources/osb-toolkit/commit/a11e775">#a11e775</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add read-only index fields to Node2d, Node3d, StoryboardSprite, StoryboardLayer and SpriteInfo, populate them from collection position in runtime/native operations, and rename the Node3d sorter key to sortIndex/sort_index. Update SDK generators, docs and architecture diagrams.

</details>
</li>
</ul>

- Expose storyboard field and playfield conventions ([#b05144f](https://github.com/tochiResources/osb-toolkit/commit/b05144f) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add positional SDK overloads and constructors (<a href="https://github.com/tochiResources/osb-toolkit/commit/5552905">#5552905</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add positional overloads and required-field constructors across generated and handwritten SDK surfaces, keep options forms, and document the language equivalents. Update generated bindings, docs, tests, and examples.

</details>
</li>
</ul>

- Refine generator scene and layer factories ([#d29d20d](https://github.com/tochiResources/osb-toolkit/commit/d29d20d) by [T0chi](https://github.com/T0chi))
- Add configurable filesystem context and write results ([#28c5f5e](https://github.com/tochiResources/osb-toolkit/commit/28c5f5e) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

<ul>
<li>
<details>
<summary>Align world space and scene camera rules (<a href="https://github.com/tochiResources/osb-toolkit/commit/03580d7">#03580d7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Ensure world space clips cover hosted camera clips, keep explicit world sizes unbounded, remove camera state and camera operations from scenes and timelines, and give worlds node transform fields applied to elements in the world without transforming world space.

</details>
</li>
</ul>

</details>

<details>
<summary>Refactors</summary>

- Reorganize packages and generated category layouts ([#7dac124](https://github.com/tochiResources/osb-toolkit/commit/7dac124) by [T0chi](https://github.com/T0chi))
- Rename Go bindings package to osb ([#f9c1482](https://github.com/tochiResources/osb-toolkit/commit/f9c1482) by [T0chi](https://github.com/T0chi))
- Add scene object inheritance and abstract bases ([#793d6c3](https://github.com/tochiResources/osb-toolkit/commit/793d6c3) by [T0chi](https://github.com/T0chi))

</details>

## 0.10.1 (December 2026)

<details>
<summary>Bug fixes</summary>

- Require runtime client handles ([#7be9695](https://github.com/tochiResources/osb-toolkit/commit/7be9695) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Unify SDK options and shared host IO ([#7cf34f6](https://github.com/tochiResources/osb-toolkit/commit/7cf34f6) by [T0chi](https://github.com/T0chi))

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
<summary>Refactors</summary>

- Rename default client instances to client ([#803a05a](https://github.com/tochiResources/osb-toolkit/commit/803a05a) by [T0chi](https://github.com/T0chi))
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

<ul>
<li>
<details>
<summary>Document groups and generated operation descriptions (<a href="https://github.com/tochiResources/osb-toolkit/commit/5c72cf2">#5c72cf2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Adds authored Group usage notes and updated architecture diagrams on top of the regenerated operation and model reference pages.

</details>
</li>
</ul>

- Document generated TypeScript and C# client APIs ([#8656794](https://github.com/tochiResources/osb-toolkit/commit/8656794) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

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

<details>
<summary>Documentation</summary>

- Describe the 2D primitive scene leaves ([#66d0ba3](https://github.com/tochiResources/osb-toolkit/commit/66d0ba3) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Docs
- Fix formatting ([#68e95fa](https://github.com/tochiResources/osb-toolkit/commit/68e95fa) by [T0chi](https://github.com/T0chi))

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

<details>
<summary>Chores</summary>

#### Docs
- Update feature cards ([#2ebc3d4](https://github.com/tochiResources/osb-toolkit/commit/2ebc3d4) by [T0chi](https://github.com/T0chi))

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

</details>

<details>
<summary>Bug fixes</summary>

#### Codegen
<ul>
<li>
<details>
<summary>Type the complex C++ clean options (<a href="https://github.com/tochiResources/osb-toolkit/commit/002a9ed">#002a9ed</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Generate model structs (`ImageCrop`, `ImageOptions`, `RgbaColor`, `Shape`) and JSON serialisers for the C++ clean options that previously took raw JSON strings. `Image.process`, `Imagegen.render_shapes`, `Media.extract_frames` and `Media.encode_video` now accept typed fields; only the contract's free-form values stay strings (command `start_json`/`end_json`, helper `input_json`, `bake3d` `input_json`).
- Cover the new surface in `packages/cpp/test/clean.cpp` and refresh the C++ reference page.

</details>
</li>
</ul>

</details>

<details>
<summary>Refactors</summary>

<ul>
<li>
<details>
<summary>Move osb-server and osb-cli into osb-to-plugin (<a href="https://github.com/tochiResources/osb-toolkit/commit/dfc7ca5">#dfc7ca5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Both crates are host-facing (convert/build jobs, the HTTP API, host artifact packaging and the `osb` CLI), and nothing else in osb-toolkit depends on them. Move them to the sibling repo and drop them from the workspace.
- Also refresh the architecture diagrams so they no longer list the service/CLI as osb-toolkit crates.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Move the host generator into osb-to-plugin (<a href="https://github.com/tochiResources/osb-toolkit/commit/462eef0">#462eef0</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The converter/CLI and shared IR/types now live in osb-to-plugin's packages/generate, together with the C# examples and the Roslyn lint tool. Keep osb-toolkit focused on the Rust engine, contract and generated SDKs.
- remove packages/core, packages/shared and tools/csharp-lint
- drop the converter/shared scripts and build steps from the root scripts
- detach the docs from the moved packages and note their new home

</details>
</li>
</ul>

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
<summary>Documentation</summary>

<ul>
<li>
<details>
<summary>Drop the converter pages and sibling-repo references (<a href="https://github.com/tochiResources/osb-toolkit/commit/e1304b1">#e1304b1</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Remove the CLI and C#-subset pages and stop pointing the guide, home page and architecture diagram at the sibling host-generator repo. The system diagram now covers only the toolkit's own crates and SDKs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Map clean options and document the Rust/C++ surfaces (<a href="https://github.com/tochiResources/osb-toolkit/commit/98b98be">#98b98be</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Annotate every generated `*Request` model with its clean `<X>Options` type (or note that it is handle-bound only), and add the mapping plus the unwrapped-result table to the models index.
- Document the Rust `clean` module and the generated C++ `osbtk_clean.hpp`, including the runtime entry points and options shapes.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Generate the SDK reference from the clean surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/6c92941">#6c92941</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The reference pages now show the clean classes, &lt;X&gt;Options tables, the arity-ordered positional overloads and the unwrapped result types instead of the raw *Request methods. The model pages still come from the OpenAPI markdown generator.

</details>
</li>
</ul>

- Wire the SDK reference into the site ([#d9ee655](https://github.com/tochiResources/osb-toolkit/commit/d9ee655) by [T0chi](https://github.com/T0chi))
- Add the SDK model reference ([#d8a1a7b](https://github.com/tochiResources/osb-toolkit/commit/d8a1a7b) by [T0chi](https://github.com/T0chi))
- Add the library SDK reference ([#8eef4e2](https://github.com/tochiResources/osb-toolkit/commit/8eef4e2) by [T0chi](https://github.com/T0chi))
- Add the core SDK reference ([#4da56bc](https://github.com/tochiResources/osb-toolkit/commit/4da56bc) by [T0chi](https://github.com/T0chi))
- Add the runtime SDK reference ([#380a39a](https://github.com/tochiResources/osb-toolkit/commit/380a39a) by [T0chi](https://github.com/T0chi))
- Update the guide and remove host-only pages ([#fae9c4a](https://github.com/tochiResources/osb-toolkit/commit/fae9c4a) by [T0chi](https://github.com/T0chi))
- Point the web UI page at osb-to-plugin ([#4b51c59](https://github.com/tochiResources/osb-toolkit/commit/4b51c59) by [T0chi](https://github.com/T0chi))
- Update how-it-works for the Rust pipeline ([#a635141](https://github.com/tochiResources/osb-toolkit/commit/a635141) by [T0chi](https://github.com/T0chi))
- Update the getting-started guide ([#3897c5f](https://github.com/tochiResources/osb-toolkit/commit/3897c5f) by [T0chi](https://github.com/T0chi))
- Refresh the homepage for the toolkit ([#5a0d4e2](https://github.com/tochiResources/osb-toolkit/commit/5a0d4e2) by [T0chi](https://github.com/T0chi))

#### Docs
- Add docs/reference ([#3171b63](https://github.com/tochiResources/osb-toolkit/commit/3171b63) by [T0chi](https://github.com/T0chi))
- Add docs/architecture (part 2) ([#cea148d](https://github.com/tochiResources/osb-toolkit/commit/cea148d) by [T0chi](https://github.com/T0chi))
- Add docs/architecture (part 1) ([#73f996b](https://github.com/tochiResources/osb-toolkit/commit/73f996b) by [T0chi](https://github.com/T0chi))
- Add docs/.vitepress ([#1a8598e](https://github.com/tochiResources/osb-toolkit/commit/1a8598e) by [T0chi](https://github.com/T0chi))
- Add docs ([#91b8f17](https://github.com/tochiResources/osb-toolkit/commit/91b8f17) by [T0chi](https://github.com/T0chi))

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
<summary>Finish the toolchain v2 config migration (<a href="https://github.com/tochiResources/osb-toolkit/commit/1b802f7">#1b802f7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Keep the custom formatter/linter options in `vite.fmt`/`vite.lint` — that is the Vite+ config `dbx fmt`/`dbx lint`/`dbx check` actually load — and use the new `fmt.vscode`/`lint.vscode` sections only for editor defaults. Dropping `vite` left `vp check` on its defaults and flagged 380 generated files.
- Regenerate the 2.3.4 workflows, the Oxc configs, editor settings (including the docs workspace) and the manifest, and drop the extra recursive sync step now that the generated workflow already runs `--recursive`.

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
