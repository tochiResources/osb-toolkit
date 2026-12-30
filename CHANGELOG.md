# Changelog

## 0.22.2 (December 2026)

<!-- release:start -->

<details>
<summary>Bug fixes</summary>

#### Runtime
<ul>
<li>
<details>
<summary>Avoid wall clock on wasm32-unknown-unknown (<a href="https://github.com/tochiResources/osb-toolkit/commit/cdd1424b477366da38ced2552409c94c44a97589">#cdd1424</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Expression evaluation called Instant::now() unconditionally, which panics on wasm32-unknown-unknown and aborted After Effects exports that contain time-remap or other sampled expressions. Keep the wall-time budget on native targets and rely on the deterministic fuel budget on wasm.

</details>
</li>
</ul>

</details>

<!-- release:end -->


## 0.22.1 (December 2026)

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

## 0.22.0 (December 2026)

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

#### Runtime
- Sample gameplay and skin textures bilinearly ([#b47881e](https://github.com/tochiResources/osb-toolkit/commit/b47881e) by [T0chi](https://github.com/T0chi))
- Fold a plain or `"cycle"` `loopOut()` expression into an osu! loop when baking ([#4f55c28](https://github.com/tochiResources/osb-toolkit/commit/4f55c28) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Runtime
- Disable sprite splitting by default in export settings ([#ffcd577](https://github.com/tochiResources/osb-toolkit/commit/ffcd577) by [T0chi](https://github.com/T0chi))
- Bundle the default skin's follow points and slider placeholders ([#b086243](https://github.com/tochiResources/osb-toolkit/commit/b086243) by [T0chi](https://github.com/T0chi))
- Skip guide layers when baking After Effects projects ([#26d158f](https://github.com/tochiResources/osb-toolkit/commit/26d158f) by [T0chi](https://github.com/T0chi))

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

- Spread `baseTsdownConfig` into the package `pack` configs ([#9e30fb3](https://github.com/tochiResources/osb-toolkit/commit/9e30fb3) by [T0chi](https://github.com/T0chi))

#### Deps
- Bump `@deltabox/toolchain` to `3.5.1` and drop the Railway `CI=` docs build workaround ([#e11edc5](https://github.com/tochiResources/osb-toolkit/commit/e11edc5) by [T0chi](https://github.com/T0chi))

</details>

### Package changes

#### Added
- `@tochii/osb-toolkit`
  - `publint` `^0.3.25`

#### Updated
- `@tochii/osb-toolkit`
  - `@deltabox/toolchain` `^3.5.0` → `^3.5.1`

## 0.21.7 (December 2026)

<details>
<summary>Build system</summary>

#### Docs
- Skip the dbx sync check in the Railway build, which has no `.git` to find the root ([#8f44eb8](https://github.com/tochiResources/osb-toolkit/commit/8f44eb8) by [T0chi](https://github.com/T0chi))

</details>

## 0.21.6 (December 2026)

<details>
<summary>Build system</summary>

#### Docs
- Add a `railpack.json` for Railway and raise the docs build heap to 8 GB ([#c203ef5](https://github.com/tochiResources/osb-toolkit/commit/c203ef5) by [T0chi](https://github.com/T0chi))

</details>

### Package changes

#### Added
- `@tochii/osb-toolkit-docs`
  - `cross-env` `catalog:`

## 0.21.5 (December 2026)

<details>
<summary>CI</summary>

- Set up Python and install the Python SDK dependencies before `test:python` ([#40b3380](https://github.com/tochiResources/osb-toolkit/commit/40b3380) by [T0chi](https://github.com/T0chi))

</details>

## 0.21.4 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Cpp
- Keep the storyboard alive in the `osb_client` test instead of reading a dangling reference ([#e23cf38](https://github.com/tochiResources/osb-toolkit/commit/e23cf38) by [T0chi](https://github.com/T0chi))

</details>

## 0.21.3 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Cpp
- Run the C++ SDK tests with `pwsh` so `test:cpp` also works on Linux CI ([#62edc0a](https://github.com/tochiResources/osb-toolkit/commit/62edc0a) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Refresh the C# benchmark results now that video exports use the GPU ([#68d5421](https://github.com/tochiResources/osb-toolkit/commit/68d5421) by [T0chi](https://github.com/T0chi))

</details>

## 0.21.2 (December 2026)

<details>
<summary>Tests</summary>

#### Js
- Accept any `@deltabox/toolchain` version in the catalog layout test ([#8c1bcbb](https://github.com/tochiResources/osb-toolkit/commit/8c1bcbb) by [T0chi](https://github.com/T0chi))

</details>

## 0.21.1 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Csharp
- Start optional options at their spec default so `HardwareAcceleration` keeps the GPU on ([#8fd0813](https://github.com/tochiResources/osb-toolkit/commit/8fd0813) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Openapi
- Regenerate the SDK clients and reference for `0.20.1` ([#397593b](https://github.com/tochiResources/osb-toolkit/commit/397593b) by [T0chi](https://github.com/T0chi))

</details>

## 0.21.0 (December 2026)

<details>
<summary>New features</summary>

#### Docs
- Add `--full` to `bench:media` to keep a whole-length video of each storyboard ([#071a607](https://github.com/tochiResources/osb-toolkit/commit/071a607) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Update the benchmark results for `0.20.0` ([#ca4fa5a](https://github.com/tochiResources/osb-toolkit/commit/ca4fa5a) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Rust
- Update the example lockfile to `0.20.0` ([#685f545](https://github.com/tochiResources/osb-toolkit/commit/685f545) by [T0chi](https://github.com/T0chi))

</details>

## 0.20.1 (December 2026)

<details>
<summary>Performance</summary>

#### Java
- Decode tagged `oneOf` values by their tag and validate only at the outermost read ([#d2f0820](https://github.com/tochiResources/osb-toolkit/commit/d2f0820) by [T0chi](https://github.com/T0chi))

#### Go
- Decode tagged `oneOf` values by their tag and check required keys on raw JSON ([#2924c20](https://github.com/tochiResources/osb-toolkit/commit/2924c20) by [T0chi](https://github.com/T0chi))

#### Csharp
- Decode tagged `oneOf` values by their `kind`/`mode` instead of trying every branch ([#66d9034](https://github.com/tochiResources/osb-toolkit/commit/66d9034) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Openapi
- Regenerate the SDK clients and reference for `0.19.2` ([#1e6fa16](https://github.com/tochiResources/osb-toolkit/commit/1e6fa16) by [T0chi](https://github.com/T0chi))

</details>

## 0.20.0 (December 2026)

<details>
<summary>New features</summary>

#### Runtime
- Keep mapset paths for AE footage and count image-sequence frames on disk ([#06d6764](https://github.com/tochiResources/osb-toolkit/commit/06d6764) by [T0chi](https://github.com/T0chi))

#### Api
- Add `Project.clearData` to drop the stored project rows while keeping settings ([#d6e02ce](https://github.com/tochiResources/osb-toolkit/commit/d6e02ce) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Runtime
- Bake Gamma/Pedestal/Gain colour as `C` commands instead of one texture per layer ([#a8307c4](https://github.com/tochiResources/osb-toolkit/commit/a8307c4) by [T0chi](https://github.com/T0chi))
- Write `.osb` files in the stable layout with shorthand commands and merged holds ([#79bdade](https://github.com/tochiResources/osb-toolkit/commit/79bdade) by [T0chi](https://github.com/T0chi))

#### Native
- Apply keyframe sampling and `EasingFit` to baked AE storyboards ([#782b2b0](https://github.com/tochiResources/osb-toolkit/commit/782b2b0) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Performance</summary>

#### Runtime
- Move command loop detection into `optimize/loops` and make it faster ([#6da36e1](https://github.com/tochiResources/osb-toolkit/commit/6da36e1) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

#### Core
- Clear the `clippy` lints new in Rust `1.101` ([#d64c3a0](https://github.com/tochiResources/osb-toolkit/commit/d64c3a0) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

#### Deps-dev
- Bump `openapi-generator-cli`, `mermaid`, `puppeteer` and `chart.js` ([#cc1769a](https://github.com/tochiResources/osb-toolkit/commit/cc1769a) by [T0chi](https://github.com/T0chi))

#### Deps
- Bump `thiserror`, `i_overlay` and `zip` to their latest compatible versions ([#50fd205](https://github.com/tochiResources/osb-toolkit/commit/50fd205) by [T0chi](https://github.com/T0chi))
- Bump `es-toolkit` to `1.54.0` for the `compat` `template` injection advisory ([#d2d6a70](https://github.com/tochiResources/osb-toolkit/commit/d2d6a70) by [T0chi](https://github.com/T0chi))

</details>

### Package changes

#### Updated
- `@tochii/osb-toolkit`
  - `@openapitools/openapi-generator-cli` `^2.44.1` → `^2.45.0`
  - `mermaid` `^12.4.1` → `^13.0.0`
  - `puppeteer` `^25.14.0` → `^26.3.0`
- `@tochii/osb-toolkit-docs`
  - `chart.js` `^4.6.3` → `^4.6.4`

## 0.19.2 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Sdk
- Pin the release `osb-native` library in the SDK benchmarks ([#a3dba12](https://github.com/tochiResources/osb-toolkit/commit/a3dba12) by [T0chi](https://github.com/T0chi))

#### Cpp
- Build the C++ examples against the generated `StoryboardOptions` and transactions ([#6b4b411](https://github.com/tochiResources/osb-toolkit/commit/6b4b411) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Clear every `clippy` warning and `rustfmt` the generated `op_ids.rs` ([#baa551c](https://github.com/tochiResources/osb-toolkit/commit/baa551c) by [T0chi](https://github.com/T0chi))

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

## 0.19.1 (December 2026)

<details>
<summary>CI</summary>

- Build only `packages/*` in `build:packages` and quote the OpenAPI generator properties ([#51c4aba](https://github.com/tochiResources/osb-toolkit/commit/51c4aba) by [T0chi](https://github.com/T0chi))

</details>

## 0.19.0 (December 2026)

<details>
<summary>New features</summary>

#### Sdk
- Drop the hand-written SDK runtimes, speed up media exports and comment the examples ([#ae8b620](https://github.com/tochiResources/osb-toolkit/commit/ae8b620) by [T0chi](https://github.com/T0chi))

</details>

### Package changes

#### Updated
- `@tochii/osb-toolkit`
  - `@deltabox/toolchain` `^3.4.14` → `^3.5.0`

## 0.18.6 (December 2026)

<details>
<summary>Build system</summary>

#### Deps-dev
- Bump `@deltabox/toolchain` to 3.4.14 and resync every project manifest ([#6cb4271](https://github.com/tochiResources/osb-toolkit/commit/6cb4271) by [T0chi](https://github.com/T0chi))

</details>

### Package changes

#### Updated
- `@tochii/osb-toolkit`
  - `@deltabox/toolchain` `^3.4.3` → `^3.4.14`

## 0.18.5 (December 2026)

<details>
<summary>CI</summary>

- Run the release workflow only when started manually ([#5f85cbb](https://github.com/tochiResources/osb-toolkit/commit/5f85cbb) by [T0chi](https://github.com/T0chi))

</details>

## 0.18.4 (December 2026)

<details>
<summary>Documentation</summary>

- Drop the README tagline and join the intro into one paragraph ([#57aea48](https://github.com/tochiResources/osb-toolkit/commit/57aea48) by [T0chi](https://github.com/T0chi))

</details>

## 0.18.3 (December 2026)

<details>
<summary>Documentation</summary>

- Describe the SDKs as generated from a shared OpenAPI contract and fix the README contents ([#76f5945](https://github.com/tochiResources/osb-toolkit/commit/76f5945) by [T0chi](https://github.com/T0chi))

</details>

## 0.18.2 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Runtime
- Bake precomps nested in another exported comp only through that comp ([#c800a94](https://github.com/tochiResources/osb-toolkit/commit/c800a94) by [T0chi](https://github.com/T0chi))
- Keep a sprite's first start value and draw order when planning `.osb` imports ([#258eb79](https://github.com/tochiResources/osb-toolkit/commit/258eb79) by [T0chi](https://github.com/T0chi))

#### Native
- Key the value a layer holds before its first command in `.aep` builds ([#1b58791](https://github.com/tochiResources/osb-toolkit/commit/1b58791) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Space out and comment the SDK examples and regenerate `docs/examples` ([#2e6150a](https://github.com/tochiResources/osb-toolkit/commit/2e6150a) by [T0chi](https://github.com/T0chi))
- Correct the authoring, getting started and home pages after the docs audit ([#0c1147d](https://github.com/tochiResources/osb-toolkit/commit/0c1147d) by [T0chi](https://github.com/T0chi))
- Rewrite the README description and simplify the SDK table ([#7f982ac](https://github.com/tochiResources/osb-toolkit/commit/7f982ac) by [T0chi](https://github.com/T0chi))

</details>

## 0.18.1 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Core
- Unlink Scale on per-axis scaled layers and honour separated Position dimensions ([#ee5587f](https://github.com/tochiResources/osb-toolkit/commit/ee5587f) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Performance</summary>

#### Core
- Use thin LTO for release builds ([#f71feb1](https://github.com/tochiResources/osb-toolkit/commit/f71feb1) by [T0chi](https://github.com/T0chi))

#### Runtime
- Decode `.osb` variables like osu! and write `.osb` text without per-line allocations ([#e22712c](https://github.com/tochiResources/osb-toolkit/commit/e22712c) by [T0chi](https://github.com/T0chi))

#### Wasm
- Grow WASM memory in large steps instead of 64 KiB at a time ([#863b035](https://github.com/tochiResources/osb-toolkit/commit/863b035) by [T0chi](https://github.com/T0chi))

#### Api
- Stream `AfterEffects.buildAepFile` through a temp file and encode compositions as built ([#4dcf42b](https://github.com/tochiResources/osb-toolkit/commit/4dcf42b) by [T0chi](https://github.com/T0chi))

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
- Add binary runtime transport and native media host ([#5c5bdf0](https://github.com/tochiResources/osb-toolkit/commit/5c5bdf0) by [T0chi](https://github.com/T0chi))

#### Api
- Reduce commands straight from `.osb` text in `Optimize.reduceCommands` ([#38af84f](https://github.com/tochiResources/osb-toolkit/commit/38af84f) by [T0chi](https://github.com/T0chi))
- Plan imports from `.osb` text and recalibrate `ImportPlan.estimate` for `.aep` builds ([#45cd468](https://github.com/tochiResources/osb-toolkit/commit/45cd468) by [T0chi](https://github.com/T0chi))
- Add `AfterEffects.buildAepFile` with loop expressions, additive runs and Draft layers ([#f29f27d](https://github.com/tochiResources/osb-toolkit/commit/f29f27d) by [T0chi](https://github.com/T0chi))
- Add `Engine.configureMemory`, `Engine.memoryUsage` and `Engine.releaseMemory` ([#bb92148](https://github.com/tochiResources/osb-toolkit/commit/bb92148) by [T0chi](https://github.com/T0chi))
- Add `AeToOsb.*`, kiai and break markers to `AfterEffects.buildAep` compositions ([#8bc77fc](https://github.com/tochiResources/osb-toolkit/commit/8bc77fc) by [T0chi](https://github.com/T0chi))
- Export storyboard `segments` and frames at `time`/`times` from the media exports ([#3ca152d](https://github.com/tochiResources/osb-toolkit/commit/3ca152d) by [T0chi](https://github.com/T0chi))
- Move `Beatmap.hitObjectPositionAt` to `OsuPlayfield.hitObjectPositionAt` ([#a3508d1](https://github.com/tochiResources/osb-toolkit/commit/a3508d1) by [T0chi](https://github.com/T0chi))
- Add binary wire contract and byte model fields ([#8b508de](https://github.com/tochiResources/osb-toolkit/commit/8b508de) by [T0chi](https://github.com/T0chi))
- Expose beatmap positions, GPU adapters and save pickers ([#506e639](https://github.com/tochiResources/osb-toolkit/commit/506e639) by [T0chi](https://github.com/T0chi))

#### Runtime
- Compute After Effects generator effects (particles, shatter, lightning) as sprites ([#77920ce](https://github.com/tochiResources/osb-toolkit/commit/77920ce) by [T0chi](https://github.com/T0chi))
- Decode more audio formats and keep originals behind After Effects WAV copies ([#0628bde](https://github.com/tochiResources/osb-toolkit/commit/0628bde) by [T0chi](https://github.com/T0chi))
- Collapse repeating commands into loop groups on import and export ([#575a2d4](https://github.com/tochiResources/osb-toolkit/commit/575a2d4) by [T0chi](https://github.com/T0chi))
- Composite gameplay and storyboard opacity as flattened passes ([#37303bc](https://github.com/tochiResources/osb-toolkit/commit/37303bc) by [T0chi](https://github.com/T0chi))
- Render gameplay with osu! slider, spinner, follow-point and skin parity ([#f9d9c5a](https://github.com/tochiResources/osb-toolkit/commit/f9d9c5a) by [T0chi](https://github.com/T0chi))
- Follow osu! beatmap parsing, stacking and hitsound semantics ([#55df400](https://github.com/tochiResources/osb-toolkit/commit/55df400) by [T0chi](https://github.com/T0chi))
- Add effect layers, 3D occlusion, media export and progress reporting ([#8886580](https://github.com/tochiResources/osb-toolkit/commit/8886580) by [T0chi](https://github.com/T0chi))
- Add `dofSprites`/`lodSprites` fallbacks and native AE baking ([#ac99b45](https://github.com/tochiResources/osb-toolkit/commit/ac99b45) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add EXR aux channels, <code>Lumetri</code> secondaries and Adobe cache (<a href="https://github.com/tochiResources/osb-toolkit/commit/6b335c144789b01d0e33aaf7f3d8d9ebf2e87756">#6b335c1</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Decode multi-layer OpenEXR auxiliary channels (depth, IDs, normals, UVs, coverage, Cryptomatte) and implement the 3D Channel effects with CPU/GPU fallback. Complete Lumetri HSL secondary keys, mask refinement, correction and mask display on CPU/GPU, decode EXtractoR/Cryptomatte arbitrary data into wire models, and integrate Adobe `.aecache` full-resolution complete composition frames via project metadata or configured directories. Also fix WGSL pass opcode upload so parameters never shadow kernel opcodes.

</details>
</li>
</ul>

- Add `hardwareAcceleration` processing option ([#e45a09d](https://github.com/tochiResources/osb-toolkit/commit/e45a09d) by [T0chi](https://github.com/T0chi))
- Add 3D projections and shared generator cache ([#96de02b](https://github.com/tochiResources/osb-toolkit/commit/96de02b) by [T0chi](https://github.com/T0chi))
- Add processing backends, disk cache, scale and effect parity ([#fa936af](https://github.com/tochiResources/osb-toolkit/commit/fa936af) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add <code>AeBakeFilter</code> and automatic CPU frame baking (<a href="https://github.com/tochiResources/osb-toolkit/commit/cdea27aa3b457a2649aca0182056eb8f57ffc59b">#cdea27a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- apply composition/layer/type/storyboard-layer/effect/channel/dimension filters and map `GenerateOptions` include/exclude names and layers into AE baking
- bake CPU effects, adjustment layers, Mesh Warp, Puppet pins, animated masks and shape operators, text animator properties, effect/path expressions and parametric 3D primitives through `osb-image-gen`
- automatically write numbered texture animation frames for time-varying layers without `aerender`, emit `AnimationMeta`, frame caps and bake report fields
- add runtime/image-gen/native tests for filters, frame export, effects, primitives, Puppet and expression baking

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Bake after effects layers to textures and per-glyph sprites (<a href="https://github.com/tochiResources/osb-toolkit/commit/e7d00c9b8146b600d502e43c8c97de25ce8c42a9">#e7d00c9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add AE shape/text/solid rasterization with masks, layer styles and per-glyph animator sprites, runtime texture baking with content-addressed caching, parent flattening with loop reports, precomposition expansion with stretch/remap, matte compositing, marker trigger/loop mapping, 2D camera/light projection, a bake report op and tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add text animators, selectors and selector expressions (<a href="https://github.com/tochiResources/osb-toolkit/commit/ac03c47c7c020a9548376c152e6f7f8a5aa124cb">#ac03c47</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add merge-path operations, based-on selector units, weighted per-glyph animator states with AE property parsing maps, typed text animator/selector extraction into `AeText`, and bounded Phase 3 expression-selector evaluation.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Normalize rich static document models into <code>AeProject</code> (<a href="https://github.com/tochiResources/osb-toolkit/commit/800edd11d64b58c1c8be955e1ab8bde316c3bdda">#800edd1</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Parse static `.aep`/`.aepx` through the lossless document and typed view so masks, matte links, text runs/box, shape operators/group transforms, effect definitions/arbitrary data, layer styles, cameras/lights and expressions are normalized. Add typed shape fill-rule/dash/repeater and layer-style accessors, `AeLayerStyle`, and parity tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add bounded expression engine and deterministic baking (<a href="https://github.com/tochiResources/osb-toolkit/commit/98491c95779626196b1d8f1227477f1391c03967">#98491c9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add a pure-Rust ExtendScript/JS subset lexer, parser, interpreter, array math, builtins (Math, color/vector/time/path helpers, markers, text sourceText, seedRandom/random/gaussRandom/noise, wiggle/smooth/loopOut), host query boundary with MemoHost caching, cycle/depth/fuel/loop/call/wall budgets, and project host. Wire expression sampling into storyboard baking and add `AeStoryboardOptions` expression controls, fallback diagnostics, static expression extraction, and deterministic tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expand <code>AeLiveSnapshot</code> schema and add static enrichment (<a href="https://github.com/tochiResources/osb-toolkit/commit/5f82a541a13cf74b996e4715b807f0ff298f9a70">#5f82a54</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Extend live extraction rows and `AeProject` with expressions, masks, mattes, camera/light properties, richer effects/text/shape operators, ids, rational timing, stretch and switch flags; read the new tables from SQLite and optionally enrich missing metadata from a stale-guarded `.aep`/`.aepx` typed view with diagnostics.

</details>
</li>
</ul>

- Add typed AEP view and AEPX index ([#0091b1a](https://github.com/tochiResources/osb-toolkit/commit/0091b1a) by [T0chi](https://github.com/T0chi))

#### Native
- Add a retained media export benchmark over the shared native library ([#add11f2](https://github.com/tochiResources/osb-toolkit/commit/add11f2) by [T0chi](https://github.com/T0chi))
- Implement native Rust media codecs ([#4cfd677](https://github.com/tochiResources/osb-toolkit/commit/4cfd677) by [T0chi](https://github.com/T0chi))
- Add binary dispatch and raw session transport ([#c479a33](https://github.com/tochiResources/osb-toolkit/commit/c479a33) by [T0chi](https://github.com/T0chi))

#### Sdk
- Run runtime-bound clients over `osbtk_runtime_exec_binary` ([#62656fe](https://github.com/tochiResources/osb-toolkit/commit/62656fe) by [T0chi](https://github.com/T0chi))

#### Go
- Route generated SDK over binary wire frames ([#4b041a9](https://github.com/tochiResources/osb-toolkit/commit/4b041a9) by [T0chi](https://github.com/T0chi))

#### Python
- Route generated SDK over binary wire frames ([#60ecc4a](https://github.com/tochiResources/osb-toolkit/commit/60ecc4a) by [T0chi](https://github.com/T0chi))

#### Java
- Route generated SDK over binary wire frames ([#8203744](https://github.com/tochiResources/osb-toolkit/commit/8203744) by [T0chi](https://github.com/T0chi))

#### Csharp
- Route generated SDK over binary wire frames ([#f81caaf](https://github.com/tochiResources/osb-toolkit/commit/f81caaf) by [T0chi](https://github.com/T0chi))

#### Cpp
- Route generated SDK over binary wire frames ([#1cd0a30](https://github.com/tochiResources/osb-toolkit/commit/1cd0a30) by [T0chi](https://github.com/T0chi))

#### Js
- Route SDK and raw IO over binary frames ([#a712c08](https://github.com/tochiResources/osb-toolkit/commit/a712c08) by [T0chi](https://github.com/T0chi))
- Make generated TypeScript SDK synchronous ([#d78ab47](https://github.com/tochiResources/osb-toolkit/commit/d78ab47) by [T0chi](https://github.com/T0chi))
- Add `/native` Node-API entry and `osb-native-js` addon ([#d763c27](https://github.com/tochiResources/osb-toolkit/commit/d763c27) by [T0chi](https://github.com/T0chi))

#### Core
- Add full Angelic Layer video render preset ([#8b54fe3](https://github.com/tochiResources/osb-toolkit/commit/8b54fe3) by [T0chi](https://github.com/T0chi))
- Add pure-Rust media encoding, probing and GPU compositing ([#5589374](https://github.com/tochiResources/osb-toolkit/commit/5589374) by [T0chi](https://github.com/T0chi))
- Add native modern file and folder pickers ([#8acb253](https://github.com/tochiResources/osb-toolkit/commit/8acb253) by [T0chi](https://github.com/T0chi))
- Write authentic After Effects AEP and AEPX projects ([#8df9832](https://github.com/tochiResources/osb-toolkit/commit/8df9832) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add rich gradients, fill rules, tapered strokes and text runs (<a href="https://github.com/tochiResources/osb-toolkit/commit/9747aad976c9fa07a128847856eb570e86e25f00">#9747aad</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Extend shape rendering with multi-stop linear/radial gradients, non-zero/even-odd fill rules, dash offsets and taper/wave strokes. Add text style/kerning runs, justification, box sizing, caps and faux styles to the layout and renderer, plus the wire models and tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add compositing blend modes masks and layer-style effects (<a href="https://github.com/tochiResources/osb-toolkit/commit/1c1982c064fb7b1174d8e550fb1e365147cecab7">#1c1982c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add deterministic blending/mattes/masks and SDF approximations for drop shadow, glow, stroke, color overlay and bevel, plus equality for `RgbaColor`.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add deterministic vector paths and range selectors (<a href="https://github.com/tochiResources/osb-toolkit/commit/17a2cc014554b7214eb3250246385699e030bf9c">#17a2cc0</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add `BezierPath` flattening, affine transforms, trim, corner rounding, offsets, repeaters and boolean operations, plus deterministic selector weights/modes/shapes/randomize helpers for text and shape animators.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add in-code AEP document builder (<a href="https://github.com/tochiResources/osb-toolkit/commit/24074a374ae0b0fee3c6bba0afb5e1369b239d1d">#24074a3</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add `DocumentBuilder` with rational timebase snapping, authored ICC v4 profiles, project settings, folders/footage/sequences/PSD/solids, compositions, layer headers/flags/mattes, transforms, masks, shapes/operators, rich text documents and animators, effect definitions/instances/arbitrary data, markers, layer styles, cameras and lights, with binary/XML round-trip tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add <code>AeDocument</code> and document write operations (<a href="https://github.com/tochiResources/osb-toolkit/commit/be587229d614572e5bbd78b473c3b52630c4ca03">#be58722</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the owned shared chunk document over `AepFile` with binary and inverse XML writers, strict loss reporting, and `AfterEffects.parseDocument`/`writeAep`/`writeAepx` bridge operations with wire models and a conformance round-trip test.

</details>
</li>
</ul>

#### Release
- Ship versioned native JS libraries and progress-aware clients ([#64a4ceb](https://github.com/tochiResources/osb-toolkit/commit/64a4ceb) by [T0chi](https://github.com/T0chi))

#### Rust
- Add `osb-gpu` wgpu compute backend for AE effects ([#76fd89f](https://github.com/tochiResources/osb-toolkit/commit/76fd89f) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Core
- Write JPEG sequences, markers first and Rec.709 Gamma 2.4 project defaults ([#2dffc37](https://github.com/tochiResources/osb-toolkit/commit/2dffc37) by [T0chi](https://github.com/T0chi))

#### Runtime
- Export Screen blend mode as additive and warn about other blend modes ([#edb4d4b](https://github.com/tochiResources/osb-toolkit/commit/edb4d4b) by [T0chi](https://github.com/T0chi))
- Move replay cursor and flashlight frames with the osu! `audioOffset` ([#a5a6c40](https://github.com/tochiResources/osb-toolkit/commit/a5a6c40) by [T0chi](https://github.com/T0chi))
- Follow osu! for lead-in, `audioOffset`, rate-mod audio and fade-ins in media exports ([#9fb2e85](https://github.com/tochiResources/osb-toolkit/commit/9fb2e85) by [T0chi](https://github.com/T0chi))
- Parse fill and tint effect parameters in exported plans ([#644d4b7](https://github.com/tochiResources/osb-toolkit/commit/644d4b7) by [T0chi](https://github.com/T0chi))
- Close After Effects bake and plan conversion gaps ([#91e7456](https://github.com/tochiResources/osb-toolkit/commit/91e7456) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Accept integral JSON floats in 3D scene helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/ce723b5efd142e3c0bce1faad4c6ffe664b3b8c6">#ce723b5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Generic JSON bridges such as Gson round-trip integral numbers as doubles, which failed Rust integer deserialization for 3D scene fields. Canonicalize integral floats before deserializing scene, world and bake inputs.

</details>
</li>
</ul>

#### Native
- Keep inner operation results as JSON under the binary wire sink ([#748aa38](https://github.com/tochiResources/osb-toolkit/commit/748aa38) by [T0chi](https://github.com/T0chi))
- Render storyboard colour, looping sequences and project audio caches ([#7549bdd](https://github.com/tochiResources/osb-toolkit/commit/7549bdd) by [T0chi](https://github.com/T0chi))
- Encode AEP scale as native fractions ([#ecc8516](https://github.com/tochiResources/osb-toolkit/commit/ecc8516) by [T0chi](https://github.com/T0chi))
- Emit After Effects-native footage metadata ([#fc33667](https://github.com/tochiResources/osb-toolkit/commit/fc33667) by [T0chi](https://github.com/T0chi))
- Resolve AEP footage paths and layer order ([#6396c37](https://github.com/tochiResources/osb-toolkit/commit/6396c37) by [T0chi](https://github.com/T0chi))
- Bake attached 3D layers with world options ([#79ad610](https://github.com/tochiResources/osb-toolkit/commit/79ad610) by [T0chi](https://github.com/T0chi))
- Round-trip AEP sequences and trigger markers ([#4372d36](https://github.com/tochiResources/osb-toolkit/commit/4372d36) by [T0chi](https://github.com/T0chi))

#### Api
- Emit the AE skeleton directly from `osb-ae` ([#73f64a8](https://github.com/tochiResources/osb-toolkit/commit/73f64a8) by [T0chi](https://github.com/T0chi))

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

- Skip native GPU device cache on wasm targets ([#b5441af](https://github.com/tochiResources/osb-toolkit/commit/b5441af) by [T0chi](https://github.com/T0chi))

#### Sdk
- Include `clearCache` in operation coverage manifests ([#b159ec8](https://github.com/tochiResources/osb-toolkit/commit/b159ec8) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Performance</summary>

#### Python
- Skip deep option copies and dispatch tagged `oneOf` models directly in the SDK ([#cce5684](https://github.com/tochiResources/osb-toolkit/commit/cce5684) by [T0chi](https://github.com/T0chi))

#### Wasm
- Build the CEP WASM SDK with `opt-level=3` instead of `opt-level=z` ([#7a12048](https://github.com/tochiResources/osb-toolkit/commit/7a12048) by [T0chi](https://github.com/T0chi))

#### Api
- Pack `extraFiles` from disk in `Project.packFolder` and stream archives through gzip ([#8de5a4a](https://github.com/tochiResources/osb-toolkit/commit/8de5a4a) by [T0chi](https://github.com/T0chi))

#### Runtime
- Sample only curved spatial segments and report `AfterEffects.parseAep` steps ([#1684843](https://github.com/tochiResources/osb-toolkit/commit/1684843) by [T0chi](https://github.com/T0chi))
- Reduce serialization overhead and calibrate import estimates ([#cf14a95](https://github.com/tochiResources/osb-toolkit/commit/cf14a95) by [T0chi](https://github.com/T0chi))

#### Core
- Borrow `.aep` chunk bytes and keep small property values inline while parsing ([#89b09cf](https://github.com/tochiResources/osb-toolkit/commit/89b09cf) by [T0chi](https://github.com/T0chi))

#### Native
- Decode wire requests in one pass and dispatch pure runtime operations directly ([#c0ae16c](https://github.com/tochiResources/osb-toolkit/commit/c0ae16c) by [T0chi](https://github.com/T0chi))
- Cache fonts, decoded WAV audio and image headers across calls ([#43f9bfa](https://github.com/tochiResources/osb-toolkit/commit/43f9bfa) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

#### Docs
- Use synchronous SDK calls in showcase renderer ([#b4a69a4](https://github.com/tochiResources/osb-toolkit/commit/b4a69a4) by [T0chi](https://github.com/T0chi))

#### Sdk
- Move storyboard examples onto public SDK APIs ([#7fbc403](https://github.com/tochiResources/osb-toolkit/commit/7fbc403) by [T0chi](https://github.com/T0chi))

#### Runtime
- Rename `Easing` enum to `OsbEasing` ([#a18bdad](https://github.com/tochiResources/osb-toolkit/commit/a18bdad) by [T0chi](https://github.com/T0chi))
- Limit `WorldSpace` to scale, size and matrices ([#3dd192f](https://github.com/tochiResources/osb-toolkit/commit/3dd192f) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Load beatmaps through `loadMapset` and `getBeatmap` in the runtime examples ([#52970f6](https://github.com/tochiResources/osb-toolkit/commit/52970f6) by [T0chi](https://github.com/T0chi))
- Pass `Uint8Array` bytes to `Parsing` in the TypeScript `sprites3d` example ([#feae801](https://github.com/tochiResources/osb-toolkit/commit/feae801) by [T0chi](https://github.com/T0chi))
- Document beatmap hitsounds and regenerate the reference and example pages ([#039bfe8](https://github.com/tochiResources/osb-toolkit/commit/039bfe8) by [T0chi](https://github.com/T0chi))
- Refresh binary transport guides and benchmark snapshot ([#f01e961](https://github.com/tochiResources/osb-toolkit/commit/f01e961) by [T0chi](https://github.com/T0chi))
- Refresh guides and regenerate example pages ([#e2c3f6a](https://github.com/tochiResources/osb-toolkit/commit/e2c3f6a) by [T0chi](https://github.com/T0chi))
- Add credits, resources and third-party notices ([#8c31975](https://github.com/tochiResources/osb-toolkit/commit/8c31975) by [T0chi](https://github.com/T0chi))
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
- Note EffectCraft effect and GPU pipeline attribution ([#495f489](https://github.com/tochiResources/osb-toolkit/commit/495f489) by [T0chi](https://github.com/T0chi))

#### Sdk
- Add `@tochii/osb-sdk-wasm` as the eighth SDK ([#95f08c0](https://github.com/tochiResources/osb-toolkit/commit/95f08c0) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Styles</summary>

#### Rust
- Apply `rustfmt` to the native, runtime and gameplay crates ([#787df94](https://github.com/tochiResources/osb-toolkit/commit/787df94) by [T0chi](https://github.com/T0chi))
- Apply `rustfmt` formatting ([#a93ff98](https://github.com/tochiResources/osb-toolkit/commit/a93ff98) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

- Clean up test artifacts on exit and failures ([#a71a4a7](https://github.com/tochiResources/osb-toolkit/commit/a71a4a7) by [T0chi](https://github.com/T0chi))

#### Js
- Expect `@deltabox/toolchain` ^3.4.3 in the generated layout test ([#bcc0c39](https://github.com/tochiResources/osb-toolkit/commit/bcc0c39) by [T0chi](https://github.com/T0chi))
- Align `CubicBezierEasing` progress expectation ([#98cf706](https://github.com/tochiResources/osb-toolkit/commit/98cf706) by [T0chi](https://github.com/T0chi))

#### Core
- Complete beatmap fixtures and enable full-map hitobjects ([#75f788d](https://github.com/tochiResources/osb-toolkit/commit/75f788d) by [T0chi](https://github.com/T0chi))
- Bundle audio and hitsounds with storyboard fixtures ([#50bcf06](https://github.com/tochiResources/osb-toolkit/commit/50bcf06) by [T0chi](https://github.com/T0chi))
- Bundle storyboard fixture mapsets and update paths ([#bed3237](https://github.com/tochiResources/osb-toolkit/commit/bed3237) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

#### Deps-dev
- Sync package toolchain manifests to `@deltabox/toolchain` 3.4.3 ([#d5b73f9](https://github.com/tochiResources/osb-toolkit/commit/d5b73f9) by [T0chi](https://github.com/T0chi))
- Bump `vite-plus` to 1.12.0 ([#ded5f12](https://github.com/tochiResources/osb-toolkit/commit/ded5f12) by [T0chi](https://github.com/T0chi))
- Bump `@deltabox/toolchain` to 3.4.3 ([#f9a6ef2](https://github.com/tochiResources/osb-toolkit/commit/f9a6ef2) by [T0chi](https://github.com/T0chi))

#### Js
- Load the shared `osb_native` library instead of the `osb-native-js` copy ([#fc4dc60](https://github.com/tochiResources/osb-toolkit/commit/fc4dc60) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>CI</summary>

- Run the Go and Java SDK tests and keep benchmarks out of binding tests ([#bbd4d43](https://github.com/tochiResources/osb-toolkit/commit/bbd4d43) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

- Reordering `package.json` scripts ([#e929f15](https://github.com/tochiResources/osb-toolkit/commit/e929f15) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Apply workspace formatter (<a href="https://github.com/tochiResources/osb-toolkit/commit/604a4c2bda846ec75ddadc8973c9be4b62ea4abf">#604a4c2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run yarn fmt over the workspace sources touched by recent changes.

</details>
</li>
</ul>

#### Core
- Ignore local artifacts directory ([#c4924cb](https://github.com/tochiResources/osb-toolkit/commit/c4924cb) by [T0chi](https://github.com/T0chi))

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

#### Deps
- Remove unused workspace `rustfft` and `thiserror` ([#1afd560](https://github.com/tochiResources/osb-toolkit/commit/1afd560) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Other changes</summary>

- Regenerate SDK clients, examples and reference docs for memory, `buildAepFile` and packing ([#2f45b9a](https://github.com/tochiResources/osb-toolkit/commit/2f45b9a) by [T0chi](https://github.com/T0chi))
- Regenerate SDK clients and reference docs for `AeBuildOptions` marker options ([#3a36d80](https://github.com/tochiResources/osb-toolkit/commit/3a36d80) by [T0chi](https://github.com/T0chi))
- Regenerate SDK clients and reference docs for storyboard export segments ([#79df347](https://github.com/tochiResources/osb-toolkit/commit/79df347) by [T0chi](https://github.com/T0chi))
- Regenerate the Python SDK for the osu! `audioOffset` semantics ([#0eece8c](https://github.com/tochiResources/osb-toolkit/commit/0eece8c) by [T0chi](https://github.com/T0chi))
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
<ul>
<li>
<details>
<summary>Move generator post-processing into custom Mustache templates (<a href="https://github.com/tochiResources/osb-toolkit/commit/f30756809f2df4ea328d211a51ca4849cc3d5f08">#f307568</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add generator-specific template directories for Python, Go, C#, Java and Rust, and emit typed errors, API transport protection, allOf inheritance, constructors, math helpers and command-value factories from templates instead of script post-processing.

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

### Package changes

#### Updated
- `@tochii/osb-toolkit`
  - `@deltabox/toolchain` `^3.3.0` → `^3.4.3`
  - `vite-plus` `^1.10.0` → `^1.12.0`

#### Removed
- `@tochii/osb-sdk-wasm`
  - `mediabunny` `^1.66.8`

## 0.17.1 (December 2026)

<details>
<summary>Chores</summary>

#### Deps-dev
- Sync docs toolchain manifest to 3.3.0 ([#0efcb1b](https://github.com/tochiResources/osb-toolkit/commit/0efcb1b) by [T0chi](https://github.com/T0chi))

</details>

## 0.17.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Native
- Remove `osbtk_bake3d`; bake through `exec` with `Helpers.call` `scene3d.bakeWorld` ([#a1d02f8](https://github.com/tochiResources/osb-toolkit/commit/a1d02f8) by [T0chi](https://github.com/T0chi))

#### Wasm
- Ship only the WebAssembly 1.0 build and drop the `/compat` entry points ([#f94a4c7](https://github.com/tochiResources/osb-toolkit/commit/f94a4c7) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>New features</summary>

#### Runtime
- Add lossless chunk tree and harden AEPX parsing ([#17c00db](https://github.com/tochiResources/osb-toolkit/commit/17c00db) by [T0chi](https://github.com/T0chi))
- Evaluate After Effects keyframes exactly ([#23f9819](https://github.com/tochiResources/osb-toolkit/commit/23f9819) by [T0chi](https://github.com/T0chi))
- Parallelize generation and layer object operations ([#8d491ed](https://github.com/tochiResources/osb-toolkit/commit/8d491ed) by [T0chi](https://github.com/T0chi))
- Respect command spans, loops, and bake easings ([#d5cb615](https://github.com/tochiResources/osb-toolkit/commit/d5cb615) by [T0chi](https://github.com/T0chi))
- Add After Effects static extraction parity and structured comp baking ([#9aaa8cf](https://github.com/tochiResources/osb-toolkit/commit/9aaa8cf) by [T0chi](https://github.com/T0chi))

#### Native
- Add gameplay layer operations ([#2f14f70](https://github.com/tochiResources/osb-toolkit/commit/2f14f70) by [T0chi](https://github.com/T0chi))

#### Sdk
- Benchmark the Angelic pipeline and optimization passes ([#d908133](https://github.com/tochiResources/osb-toolkit/commit/d908133) by [T0chi](https://github.com/T0chi))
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
- Show benchmark times in seconds, minutes or hours once they pass each unit ([#c268233](https://github.com/tochiResources/osb-toolkit/commit/c268233) by [T0chi](https://github.com/T0chi))
- Benchmark every SDK on generated scenarios and real storyboards with `yarn bench` ([#337c63f](https://github.com/tochiResources/osb-toolkit/commit/337c63f) by [T0chi](https://github.com/T0chi))
- Add `windows-x86`, `linux-x86` and `linux-arm` native targets, cross-built in CI ([#e9f2ba9](https://github.com/tochiResources/osb-toolkit/commit/e9f2ba9) by [T0chi](https://github.com/T0chi))

#### Rust
- Port the Angelic Layer storyboard pipeline ([#d059876](https://github.com/tochiResources/osb-toolkit/commit/d059876) by [T0chi](https://github.com/T0chi))

#### Python
- Port the Angelic Layer storyboard pipeline ([#af42762](https://github.com/tochiResources/osb-toolkit/commit/af42762) by [T0chi](https://github.com/T0chi))

#### Csharp
- Port the Angelic Layer storyboard pipeline ([#163b930](https://github.com/tochiResources/osb-toolkit/commit/163b930) by [T0chi](https://github.com/T0chi))
- Also target `netstandard2.0`, for .NET Framework 4.6.1+, Mono and Unity hosts ([#9252b5c](https://github.com/tochiResources/osb-toolkit/commit/9252b5c) by [T0chi](https://github.com/T0chi))
- Target `net8.0` instead of `net10.0`, so .NET 8+ hosts such as storybrew can use it ([#c88e86f](https://github.com/tochiResources/osb-toolkit/commit/c88e86f) by [T0chi](https://github.com/T0chi))

#### Go
- Port the Angelic Layer storyboard pipeline ([#79c292e](https://github.com/tochiResources/osb-toolkit/commit/79c292e) by [T0chi](https://github.com/T0chi))

#### Java
<ul>
<li>
<details>
<summary>Port the Angelic Layer storyboard pipeline (<a href="https://github.com/tochiResources/osb-toolkit/commit/eb88094a98ce5ae4c067342ca33efbae70d1de83">#eb88094</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Recreate the showcase storyboard with the Java SDK (live 2D effects, synthetic beatmap and baked 3D scenes), replace the full-pipeline example and credit the original storyboarder.

</details>
</li>
</ul>

#### Cpp
<ul>
<li>
<details>
<summary>Port the Angelic Layer storyboard pipeline (<a href="https://github.com/tochiResources/osb-toolkit/commit/5800b25e8c8ef36aa45a5f04cb48d116a8f5d991">#5800b25</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Recreate the showcase storyboard with the C++ SDK (live 2D effects, synthetic beatmap and baked 3D scenes), replace the full-pipeline example and credit the original storyboarder.

</details>
</li>
</ul>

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

- Publish CommonJS builds of every entry point alongside ESM ([#f0082a0](https://github.com/tochiResources/osb-toolkit/commit/f0082a0) by [T0chi](https://github.com/T0chi))
- Ship a WebAssembly 1.0 build behind `@tochii/osb-sdk-wasm/compat` for Node 12+ ([#327df95](https://github.com/tochiResources/osb-toolkit/commit/327df95) by [T0chi](https://github.com/T0chi))

#### Core
- Run the project-folder APIs through `osb_core::io` so they work under WASM ([#af9672a](https://github.com/tochiResources/osb-toolkit/commit/af9672a) by [T0chi](https://github.com/T0chi))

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

- Satisfy clippy in the parallel bake paths ([#404cb31](https://github.com/tochiResources/osb-toolkit/commit/404cb31) by [T0chi](https://github.com/T0chi))

#### Java
- Remove the trailing comma in the operation manifest ([#e2bb5b4](https://github.com/tochiResources/osb-toolkit/commit/e2bb5b4) by [T0chi](https://github.com/T0chi))

#### Codegen
- Drop broken Go object default assignments ([#2385064](https://github.com/tochiResources/osb-toolkit/commit/2385064) by [T0chi](https://github.com/T0chi))

#### Wasm
<ul>
<li>
<details>
<summary>Create output parent directories for project packs on WASM (<a href="https://github.com/tochiResources/osb-toolkit/commit/bfa5b16ed4d4c79dd6ea6fe5c042eb1f440e809e">#bfa5b16</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- `Project.packFolder` computed the output parent with the WASM build's Unix `Path` semantics, so a Windows path (with backslashes) produced an empty parent and failed while creating directories. Derive the parent from either separator instead, and cover pack/open/unpack in the WASM memory and Node hosts.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Keep the MVP binary under the 8 MiB Chromium compile limit (<a href="https://github.com/tochiResources/osb-toolkit/commit/8d400ed7bffa89f3e32d6f4dbc855b3add971b62">#8d400ed</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Chromium/NW.js (CEPs) rejects synchronous WebAssembly.Module compiles of buffers over 8 MiB on the main thread. Compile the MVP build with `-Oz`, `opt-level=z`, `panic=abort` and stripped symbols so `osb_wasm_bg.wasm` stays around 6.4 MB.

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

#### Rust
<ul>
<li>
<details>
<summary>Set <code>ffmpegPath</code> in the media SDK test (<a href="https://github.com/tochiResources/osb-toolkit/commit/faf6b32bcade8587766826560fb4db86691702f2">#faf6b32</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Keep the checked-in `ExtractFramesRequest` literal in sync with the request model so `cargo test -p osb-sdk` compiles.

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

#### Cpp
- Put `vswhere` on `PATH` so `VsDevCmd.bat` stops warning in the example build ([#0468267](https://github.com/tochiResources/osb-toolkit/commit/0468267) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

#### Js
- Remove stale casts from the TypeScript examples ([#49b19ed](https://github.com/tochiResources/osb-toolkit/commit/49b19ed) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Regenerate the example walkthroughs ([#f83081e](https://github.com/tochiResources/osb-toolkit/commit/f83081e) by [T0chi](https://github.com/T0chi))
- Rename Storyboard by column to Storyboarder ([#791c893](https://github.com/tochiResources/osb-toolkit/commit/791c893) by [T0chi](https://github.com/T0chi))
- Generate an SDK reference with a page per class and model from the per-SDK OpenAPI documents ([#845d30a](https://github.com/tochiResources/osb-toolkit/commit/845d30a) by [T0chi](https://github.com/T0chi))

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

#### Native
- Expect the `scriptslibrary/` prefix in the storybrew conformance test ([#a2b607c](https://github.com/tochiResources/osb-toolkit/commit/a2b607c) by [T0chi](https://github.com/T0chi))

#### Wasm
- Expect the storybrew support scripts under `scriptslibrary/` ([#a159c08](https://github.com/tochiResources/osb-toolkit/commit/a159c08) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

- Add umbrella scripts, build native once for `test:bindings`, leave no build processes ([#7cc9ca5](https://github.com/tochiResources/osb-toolkit/commit/7cc9ca5) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>CI</summary>

- Upgrade to `@deltabox/toolchain` 3.3.0 and split CI into one named step per build and test ([#e674fa9](https://github.com/tochiResources/osb-toolkit/commit/e674fa9) by [T0chi](https://github.com/T0chi))
- Cache Rust builds and NuGet, pip, Maven and Go packages, and install a prebuilt `wasm-bindgen` ([#f79bac3](https://github.com/tochiResources/osb-toolkit/commit/f79bac3) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

- Keep the Rust build caches under 2 GB with `yarn clean:partial`, least recently used first ([#c58c2f5](https://github.com/tochiResources/osb-toolkit/commit/c58c2f5) by [T0chi](https://github.com/T0chi))

#### Deps
- Sync the Rust example lockfile ([#38e01be](https://github.com/tochiResources/osb-toolkit/commit/38e01be) by [T0chi](https://github.com/T0chi))

#### Openapi
- Regenerate SDKs and docs for After Effects details ([#22533fe](https://github.com/tochiResources/osb-toolkit/commit/22533fe) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs and docs for gameplay mods ([#279db56](https://github.com/tochiResources/osb-toolkit/commit/279db56) by [T0chi](https://github.com/T0chi))
- Regenerate SDKs and docs for media gameplay exports ([#745e12c](https://github.com/tochiResources/osb-toolkit/commit/745e12c) by [T0chi](https://github.com/T0chi))

#### Rust
- Refresh the example lockfile for `osb-sqlite` ([#f57f92e](https://github.com/tochiResources/osb-toolkit/commit/f57f92e) by [T0chi](https://github.com/T0chi))

#### Docs
- Record `@deltabox/toolchain` 3.2.1 in the docs manifest ([#124c800](https://github.com/tochiResources/osb-toolkit/commit/124c800) by [T0chi](https://github.com/T0chi))

#### Deps-dev
- Update `@deltabox/toolchain` to 3.2.1, which unpins `actions/checkout` ([#8d70e86](https://github.com/tochiResources/osb-toolkit/commit/8d70e86) by [T0chi](https://github.com/T0chi))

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

#### Openapi
- Regenerate the per-SDK OpenAPI documents for 0.16.2 ([#b150706](https://github.com/tochiResources/osb-toolkit/commit/b150706) by [T0chi](https://github.com/T0chi))

</details>

### Package changes

#### Added
- `@tochii/osb-sdk-wasm`
  - `mediabunny` `^1.66.8`
- `@tochii/osb-toolkit-docs`
  - `chart.js` `^4.6.3`
  - `vue-chartjs` `^5.3.7`

#### Updated
- `@tochii/osb-toolkit`
  - `@deltabox/toolchain` `^3.1.9` → `^3.3.0`

## 0.16.2 (December 2026)

<details>
<summary>Styles</summary>

#### Rust
- Reformat `factory_request!` calls with rustfmt 1.11 ([#b4a8b65](https://github.com/tochiResources/osb-toolkit/commit/b4a8b65) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

- List text and binary file types in `.gitattributes` with LF line endings ([#5c2b975](https://github.com/tochiResources/osb-toolkit/commit/5c2b975) by [T0chi](https://github.com/T0chi))

#### Ci
- Allow the `deps-dev` commit scope Dependabot uses ([#c407185](https://github.com/tochiResources/osb-toolkit/commit/c407185) by [T0chi](https://github.com/T0chi))

</details>

## 0.16.1 (December 2026)

<details>
<summary>Documentation</summary>

- Move the project links from `osb-toolkit.tochi.moe` to `osbtk.tochi.moe` ([#892edcc](https://github.com/tochiResources/osb-toolkit/commit/892edcc) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Ci
- Bump the GitHub Actions in the toolchain workflow config ([#7fe78f4](https://github.com/tochiResources/osb-toolkit/commit/7fe78f4) by [T0chi](https://github.com/T0chi))

#### Deps
- Bump `@commitlint/cli` and `@commitlint/config-conventional` to 21.3.0 ([#063105e](https://github.com/tochiResources/osb-toolkit/commit/063105e) by [T0chi](https://github.com/T0chi))
- Bump `serde`, `serde_json`, `flate2` and `serde_with` ([#57781fe](https://github.com/tochiResources/osb-toolkit/commit/57781fe) by [dependabot[bot]](https://github.com/apps/dependabot))

</details>

### New contributors
- [dependabot[bot]](https://github.com/apps/dependabot)
  - Bump `serde`, `serde_json`, `flate2` and `serde_with` ([#57781fe](https://github.com/tochiResources/osb-toolkit/commit/57781fe))

### Package changes

#### Updated
- `@tochii/osb-toolkit`
  - `@commitlint/cli` `^21.2.2` → `^21.3.0`
  - `@commitlint/config-conventional` `^21.2.2` → `^21.3.0`

## 0.16.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Runtime
- Add `Optimize` reduction ops and `AeParseOptions`, default easing intensity to 1 ([#eb32299](https://github.com/tochiResources/osb-toolkit/commit/eb32299) by [T0chi](https://github.com/T0chi))
- Replace `inPoint`/`outPoint` with `activeSpans` and cut texture switches with spans ([#2a540c3](https://github.com/tochiResources/osb-toolkit/commit/2a540c3) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>New features</summary>

#### Sdk
- Regenerate every SDK with `activeSpans`, `frameStats` and the `Optimize` reduction ops ([#27b22c5](https://github.com/tochiResources/osb-toolkit/commit/27b22c5) by [T0chi](https://github.com/T0chi))
- Regenerate every SDK with the `AfterEffects`, `ImportPlan`, `Project` and other port tags ([#7d25a26](https://github.com/tochiResources/osb-toolkit/commit/7d25a26) by [T0chi](https://github.com/T0chi))

#### Wasm
- Resolve Node builtins through the host `require` for CEP and document the Node floor ([#a51859c](https://github.com/tochiResources/osb-toolkit/commit/a51859c) by [T0chi](https://github.com/T0chi))

#### Runtime
- Add frame-load diagnostics, `Move` axis conflicts and never-drawn sprite checks ([#1c562d6](https://github.com/tochiResources/osb-toolkit/commit/1c562d6) by [T0chi](https://github.com/T0chi))
- Add the `Optimal` reducer, `MotionSmoothing` and a sampling benchmark ([#2f69ce9](https://github.com/tochiResources/osb-toolkit/commit/2f69ce9) by [T0chi](https://github.com/T0chi))
- Warn about mixed `S`/`V` scale commands and export them as axis scales ([#4d437e1](https://github.com/tochiResources/osb-toolkit/commit/4d437e1) by [T0chi](https://github.com/T0chi))
- Add the `Assets` tag with asset manifests, copy plans and copies ([#0e14268](https://github.com/tochiResources/osb-toolkit/commit/0e14268) by [T0chi](https://github.com/T0chi))
- Add the `ImportPlan` tag with import planning, estimates and After Effects baking ([#443093a](https://github.com/tochiResources/osb-toolkit/commit/443093a) by [T0chi](https://github.com/T0chi))

#### Codegen
- Register the AeToOsb port tags, fix `sprite` model fields and C++ name clashes ([#bab1e85](https://github.com/tochiResources/osb-toolkit/commit/bab1e85) by [T0chi](https://github.com/T0chi))

#### Native
- Add the `Adapter` registry and official `osb`, `ae`, `storybrew`, `aebrew` adapters ([#72f3e35](https://github.com/tochiResources/osb-toolkit/commit/72f3e35) by [T0chi](https://github.com/T0chi))
- Add the `Mask` and `Render` tags for sprite masking and render-bake planning ([#4bf5ea7](https://github.com/tochiResources/osb-toolkit/commit/4bf5ea7) by [T0chi](https://github.com/T0chi))
- Add the `osb-scriptgen` crate and the `Scriptgen` tag for storybrew and AeBrew scripts ([#b12c8f5](https://github.com/tochiResources/osb-toolkit/commit/b12c8f5) by [T0chi](https://github.com/T0chi))
- Add the `osb-project` crate and the `Project` tag for project archives ([#8550c27](https://github.com/tochiResources/osb-toolkit/commit/8550c27) by [T0chi](https://github.com/T0chi))
- Add the `AfterEffects` tag for `.aep`, `.aepx` and live AeToOsb extraction rows ([#f033077](https://github.com/tochiResources/osb-toolkit/commit/f033077) by [T0chi](https://github.com/T0chi))
- Add `Parsing.parseStoryboard` and `IO.injectOsuEvents` with AeToOsb parity tests ([#347763e](https://github.com/tochiResources/osb-toolkit/commit/347763e) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Wasm
- Normalize in-memory IO paths without `String.prototype.replaceAll` ([#b898088](https://github.com/tochiResources/osb-toolkit/commit/b898088) by [T0chi](https://github.com/T0chi))

#### Csharp
- Emit storybrew scripts into `scriptslibrary/` with layers `StorybrewCommon` can get ([#bd609c1](https://github.com/tochiResources/osb-toolkit/commit/bd609c1) by [T0chi](https://github.com/T0chi))

#### Runtime
- Keep reusable import sprites on different osu! layers apart ([#080a837](https://github.com/tochiResources/osb-toolkit/commit/080a837) by [T0chi](https://github.com/T0chi))
- Evaluate `In`/`Out` easings as `InQuad`/`OutQuad` like osu! ([#6d9a0b7](https://github.com/tochiResources/osb-toolkit/commit/6d9a0b7) by [T0chi](https://github.com/T0chi))
- Pin closed active span edges with fades holding the opacity ([#03fba30](https://github.com/tochiResources/osb-toolkit/commit/03fba30) by [T0chi](https://github.com/T0chi))

#### Codegen
- Lint generated SDK sources and prune unused imports in the TypeScript emitter ([#c5b2642](https://github.com/tochiResources/osb-toolkit/commit/c5b2642) by [T0chi](https://github.com/T0chi))

#### Api
- Accept any JSON value in `ProjectSetExtensionRequest.value` ([#fc16e06](https://github.com/tochiResources/osb-toolkit/commit/fc16e06) by [T0chi](https://github.com/T0chi))
- Add request models for `parseLive`, `Assets.copy`, `Adapter.register`; fix schema defaults ([#90afe16](https://github.com/tochiResources/osb-toolkit/commit/90afe16) by [T0chi](https://github.com/T0chi))

#### Native
- Resolve clippy warnings in `osb-parser-ae` and `osb-project` ([#cffdef0](https://github.com/tochiResources/osb-toolkit/commit/cffdef0) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Split hand-written crate sources over 600 lines into submodules ([#e951412](https://github.com/tochiResources/osb-toolkit/commit/e951412) by [T0chi](https://github.com/T0chi))

#### Native
- Rename `osb-parser-ae` to `osb-ae`, `port_ops` to `interop_ops`, add `snapshotAe` ([#9b2cb30](https://github.com/tochiResources/osb-toolkit/commit/9b2cb30) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Render the refreshed architecture diagrams to SVG ([#a1374fe](https://github.com/tochiResources/osb-toolkit/commit/a1374fe) by [T0chi](https://github.com/T0chi))
- Refresh the architecture diagram sources and the operation manifests ([#a826bbf](https://github.com/tochiResources/osb-toolkit/commit/a826bbf) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

- Skip generated SDK sources in `dbx lint` and ignore `docs/.vitepress/cache` ([#5b711e7](https://github.com/tochiResources/osb-toolkit/commit/5b711e7) by [T0chi](https://github.com/T0chi))

</details>

## 0.15.0 (December 2026)

<details>
<summary>New features</summary>

#### Native
- Apply generate options, `Generator.applyGenerate` and layer object slot ordering ([#6190808](https://github.com/tochiResources/osb-toolkit/commit/6190808) by [T0chi](https://github.com/T0chi))

#### Api
- Add sampling models, generate options, `configure` points and `Generator.applyGenerate` ([#2509000](https://github.com/tochiResources/osb-toolkit/commit/2509000) by [T0chi](https://github.com/T0chi))

#### Runtime
- Add per-kind command sampling, start/end thresholds and in/out points ([#7ecde78](https://github.com/tochiResources/osb-toolkit/commit/7ecde78) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Codegen
- Keep read-only fields in TS requests and fix Rust, C# and C++ generate emitters ([#34ae1dc](https://github.com/tochiResources/osb-toolkit/commit/34ae1dc) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Update diagrams ([#1587d4b](https://github.com/tochiResources/osb-toolkit/commit/1587d4b) by [T0chi](https://github.com/T0chi))

#### Docs
- Document command sampling and generate options and refresh the operation manifests ([#26b46b2](https://github.com/tochiResources/osb-toolkit/commit/26b46b2) by [T0chi](https://github.com/T0chi))
- Regenerate the `mermaid` architecture diagrams ([#cdb98e2](https://github.com/tochiResources/osb-toolkit/commit/cdb98e2) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

#### Sdk
- Cover sampling factories, generate options, `applyGenerate` and split move commands ([#27198dc](https://github.com/tochiResources/osb-toolkit/commit/27198dc) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>CI</summary>

#### Ci
- Group `dependabot` version updates into one PR per ecosystem ([#75a3ebf](https://github.com/tochiResources/osb-toolkit/commit/75a3ebf) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Other changes</summary>

#### Sdk
- Regenerate SDK clients for command sampling, generate options and `applyGenerate` ([#0d5c8a0](https://github.com/tochiResources/osb-toolkit/commit/0d5c8a0) by [T0chi](https://github.com/T0chi))

</details>

## 0.14.0 (December 2026)

<details>
<summary>New features</summary>

#### Api
- Add a runtime `id` to `Node2d` and `Node3d` ([#854520f](https://github.com/tochiResources/osb-toolkit/commit/854520f) by [T0chi](https://github.com/T0chi))
- Return groups from `createText` and add `Layer2d`/`Layer3d` `createText` ([#3451ca1](https://github.com/tochiResources/osb-toolkit/commit/3451ca1) by [T0chi](https://github.com/T0chi))
- Add text rendering, image effect ops and layer-only object factories ([#b91b024](https://github.com/tochiResources/osb-toolkit/commit/b91b024) by [T0chi](https://github.com/T0chi))

#### Codegen
- `OsbSprite` command overloads and group results for created texts ([#b148e0d](https://github.com/tochiResources/osb-toolkit/commit/b148e0d) by [T0chi](https://github.com/T0chi))
- Declaration-ordered positional overloads and per-SDK OpenAPI documents ([#f91f6e5](https://github.com/tochiResources/osb-toolkit/commit/f91f6e5) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Codegen
- Generate C++ positional overloads for flattened options like `optimize_osb` ([#602087c](https://github.com/tochiResources/osb-toolkit/commit/602087c) by [T0chi](https://github.com/T0chi))
- Retry locked file writes and formatters in `yarn openapi` ([#f581460](https://github.com/tochiResources/osb-toolkit/commit/f581460) by [T0chi](https://github.com/T0chi))

#### Native
- Write `Layer2d`/`Layer3d` objects and apply their commands ([#822e17b](https://github.com/tochiResources/osb-toolkit/commit/822e17b) by [T0chi](https://github.com/T0chi))

#### Rust
- Take `easing` first in the runtime command helpers ([#09b3139](https://github.com/tochiResources/osb-toolkit/commit/09b3139) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Update examples for text groups and the `OsbSprite` command order ([#c60ffa2](https://github.com/tochiResources/osb-toolkit/commit/c60ffa2) by [T0chi](https://github.com/T0chi))
- Update examples for layer factories, text, image effects and command factories ([#1bea2f1](https://github.com/tochiResources/osb-toolkit/commit/1bea2f1) by [T0chi](https://github.com/T0chi))

#### Docs
- Update the architecture diagrams to the current state ([#cf43b6c](https://github.com/tochiResources/osb-toolkit/commit/cf43b6c) by [T0chi](https://github.com/T0chi))
- Generate VitePress example pages from `examples` ([#8cb6d8d](https://github.com/tochiResources/osb-toolkit/commit/8cb6d8d) by [T0chi](https://github.com/T0chi))
- Replace the VitePress API reference with the per-SDK OpenAPI documents ([#bf79db5](https://github.com/tochiResources/osb-toolkit/commit/bf79db5) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Styles</summary>

- Apply `cargo fmt` and fix `clippy` findings ([#c17d7ff](https://github.com/tochiResources/osb-toolkit/commit/c17d7ff) by [T0chi](https://github.com/T0chi))

</details>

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

#### Openapi
- Regenerate `osbtk.openapi.json` and add per-SDK documents ([#53b09a9](https://github.com/tochiResources/osb-toolkit/commit/53b09a9) by [T0chi](https://github.com/T0chi))

</details>

## 0.13.0 (December 2026)

<details>
<summary>New features</summary>

- Restructure SDK contract and math helpers ([#a45c1ec](https://github.com/tochiResources/osb-toolkit/commit/a45c1ec) by [T0chi](https://github.com/T0chi))
- Add Node3d axis-scoped commands ([#1eb9dee](https://github.com/tochiResources/osb-toolkit/commit/1eb9dee) by [T0chi](https://github.com/T0chi))
- Restructure runtime value class hierarchy ([#398cf35](https://github.com/tochiResources/osb-toolkit/commit/398cf35) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

- Remove dead rust code ([#35b4cea](https://github.com/tochiResources/osb-toolkit/commit/35b4cea) by [T0chi](https://github.com/T0chi))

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

<details>
<summary>Chores</summary>

<ul>
<li>
<details>
<summary>Clean example and stray build artifacts in clean script (<a href="https://github.com/tochiResources/osb-toolkit/commit/b9306ab96dea413b229bd26e3f0507f6dcc46d85">#b9306ab</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Extend scripts/clean.ts to remove standalone Rust example target output, C++/C#/Java example build directories, Python bytecode caches under examples, top-level compiler .obj/.pdb files, dist, and release artifacts.

</details>
</li>
</ul>

</details>

### Package changes

#### Added
- `@tochii/osb-toolkit`
  - `resolutions:dompurify` `^3.5.1`
  - `resolutions:fast-uri` `^3.1.9`
  - `resolutions:katex` `^0.18.10`
  - `resolutions:node-gyp` `^13.2.0`
  - `resolutions:tar` `^8.1.9`
  - `resolutions:undici` `^8.14.1`
  - `resolutions:vite@npm:^5.4.14` `npm:vite@6.4.6`
  - `resolutions:zod` `^4.6.7`

#### Updated
- `@tochii/osb-toolkit`
  - `@deltabox/toolchain` `^3.1.7` → `^3.1.9`
  - `@mermaid-js/mermaid-cli` `^12.0.0` → `^12.2.0`
  - `mermaid` `^12.2.0` → `^12.4.1`
  - `zod` `^4.3.0` → `^4.6.7`
- `@tochii/osb-toolkit-docs`
  - `vitepress` `^1.6.3` → `^1.6.4`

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

<details>
<summary>Documentation</summary>

- Clarify example names and add timeline/full pipeline examples ([#7c2d0b4](https://github.com/tochiResources/osb-toolkit/commit/7c2d0b4) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Release
- Prepare packages for public publishing ([#e2fbb0c](https://github.com/tochiResources/osb-toolkit/commit/e2fbb0c) by [T0chi](https://github.com/T0chi))

</details>

### Package changes

#### Added
- `@tochii/osb-sdk-js`
  - `@deltabox/toolchain` `catalog:`
  - `@tochii/osb-sdk-wasm` `workspace:*`
- `@tochii/osb-sdk-wasm`
  - `@deltabox/toolchain` `catalog:`
  - `@types/node` `catalog:`
  - `typescript` `catalog:`

#### Removed
- `@tochii/osb-sdk-js`
  - `@tochii/osb-toolkit-native` `workspace:*`
- `@tochii/osb-toolkit-native`
  - `@types/node` `catalog:`
  - `typescript` `catalog:`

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
<summary>Add categorized runnable examples for every SDK (<a href="https://github.com/tochiResources/osb-toolkit/commit/e55ffe6">#e55ffe6</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Adds standalone examples for C#, C++, Go, Java, Python and Rust alongside the split TypeScript suite, covering storyboard authoring, runtime surfaces and libraries with per-language READMEs and shared helpers.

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
<summary>Complete generated C++ client parity (<a href="https://github.com/tochiResources/osb-toolkit/commit/0396c07">#0396c07</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Complete the generated C++ client surface with typed handles, model mappings, keyword-safe naming and expanded runtime coverage.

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
- Use wasm Runtime free for release ([#fb54057](https://github.com/tochiResources/osb-toolkit/commit/fb54057) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Repair remaining language bindings (<a href="https://github.com/tochiResources/osb-toolkit/commit/340b5b7">#340b5b7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Regenerate and repair the remaining SDK bindings so all generated clients compile and pass their tests.

</details>
</li>
</ul>

</details>

<details>
<summary>Refactors</summary>

- Merge stateless facade into folder index ([#ce90506](https://github.com/tochiResources/osb-toolkit/commit/ce90506) by [T0chi](https://github.com/T0chi))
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
<summary>Box resolved sprite export units (<a href="https://github.com/tochiResources/osb-toolkit/commit/6b8f92f">#6b8f92f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Keeps the resolved export item enum small for clippy while preserving the ordered sprite and sample export payloads.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Split TypeScript examples by category (<a href="https://github.com/tochiResources/osb-toolkit/commit/8642a49">#8642a49</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Organize examples into category folders with one runnable example per file and shared helpers.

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
<ul>
<li>
<details>
<summary>Extend generated client documentation coverage (<a href="https://github.com/tochiResources/osb-toolkit/commit/c3887c5">#c3887c5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add documentation coverage for generated clients, options and models across Python, Go, Java and C++.

</details>
</li>
</ul>

- Add TypeScript SDK examples ([#087d9a3](https://github.com/tochiResources/osb-toolkit/commit/087d9a3) by [T0chi](https://github.com/T0chi))
- Restore project link ([#9356d69](https://github.com/tochiResources/osb-toolkit/commit/9356d69) by [T0chi](https://github.com/T0chi))
- Document generated TypeScript and C# client APIs ([#8656794](https://github.com/tochiResources/osb-toolkit/commit/8656794) by [T0chi](https://github.com/T0chi))
- Tidy project documentation ([#cf297e8](https://github.com/tochiResources/osb-toolkit/commit/cf297e8) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Styles</summary>

- Format generator sources ([#4615d9f](https://github.com/tochiResources/osb-toolkit/commit/4615d9f) by [T0chi](https://github.com/T0chi))
- Format generated Go clients ([#85594c3](https://github.com/tochiResources/osb-toolkit/commit/85594c3) by [T0chi](https://github.com/T0chi))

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
<ul>
<li>
<details>
<summary>Add cross-language SDK regression coverage (<a href="https://github.com/tochiResources/osb-toolkit/commit/cb3e797">#cb3e797</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add regression tests covering typed handles, reserved-name handling, 64-bit fields and helper dispatch across the generated bindings.

</details>
</li>
</ul>

- Add TypeScript and C# regressions for new SDK features ([#42ccdab](https://github.com/tochiResources/osb-toolkit/commit/42ccdab) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

- Restore manual gitignore changes ([#4271ce0](https://github.com/tochiResources/osb-toolkit/commit/4271ce0) by [T0chi](https://github.com/T0chi))
- Update workspace tooling configuration ([#147fe5f](https://github.com/tochiResources/osb-toolkit/commit/147fe5f) by [T0chi](https://github.com/T0chi))

</details>

## 0.9.0 (December 2026)

<details>
<summary>New features</summary>

<ul>
<li>
<details>
<summary>Complete the typed Rust 2D primitive clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/74ab51f">#74ab51f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add Triangle2d and Mesh2d to the typed Rust clean surface, wire their create requests through the SDK client, and extend the clean 2D scene regression test.

</details>
</li>
</ul>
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
<summary>Expose the 2D line client everywhere (<a href="https://github.com/tochiResources/osb-toolkit/commit/981e9ec">#981e9ec</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the Line2d typed clean client to the Rust SDK, expose osb.line2d in Java and Python, and extend the Rust clean/Java/Python regression tests. The raw C++ client and every other generated entry already include Line2d.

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
<summary>Bug fixes</summary>

<ul>
<li>
<details>
<summary>Restore the C# clean SetAnchor helper (<a href="https://github.com/tochiResources/osb-toolkit/commit/c65ab91">#c65ab91</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Generate SetAnchor on the clean C# Sprite client and cover it in the SDK test after the generated-client switch.

</details>
</li>
</ul>

</details>

<details>
<summary>Refactors</summary>

<ul>
<li>
<details>
<summary>Use generated C# layer and sprite clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/ff724da">#ff724da</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Delete the duplicated hand-written C# Layer/Sprite wrappers, return the generated clean Layer from Storyboarding.Runtime and Generator, and make generated command methods fluent so existing chains keep working. The C# SDK tests now run entirely against the generated clients.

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
<ul>
<li>
<details>
<summary>Implement the expanded bridge operations (<a href="https://github.com/tochiResources/osb-toolkit/commit/facab11">#facab11</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Implement scene/object factories, generator scene generation and transactions, camera/object state, parser/subdivision/procedural/text operations, math/curve/diagnostics additions, beatmap/control-point values and animation/sample runtime ops. Add native coverage and retire the legacy runtime bakeScene op.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expose the scene and helper class contract (<a href="https://github.com/tochiResources/osb-toolkit/commit/ade8cab">#ade8cab</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the scene/object value classes, generator factories and transactions, runtime storyboarding classes, helper namespace tags, stateless math, curve flattening, model diagnostics, parser/subdivision/procedural/text operations and state models to the OpenAPI contract. Add contract inventory coverage and native dispatch for the stateless additions.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Complete the 3D scene input model (<a href="https://github.com/tochiResources/osb-toolkit/commit/a9e312b">#a9e312b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Represent group nodes, sprites, lines, triangles and meshes in the plain 3D input, carry node color/opacity/inheritance and distance fade, and support perspective or orthographic scene cameras. Preserve the sprite-only compatibility path and add runtime tests for the new object kinds and camera selection.

</details>
</li>
</ul>

</details>

<details>
<summary>Bug fixes</summary>

<ul>
<li>
<details>
<summary>Align the remaining SDK bindings (<a href="https://github.com/tochiResources/osb-toolkit/commit/e5ad345">#e5ad345</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Update the generated Rust tests and emitters, fix C++ runtime option generation, make Go and Java clean clients handle the new bound Animation and optional sample handles, and regenerate the remaining bindings. All Rust, TypeScript, C#, C++, Python, Go, Java and WASM suites now pass.

</details>
</li>
</ul>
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
<summary>CI</summary>

<ul>
<li>
<details>
<summary>Install wasm toolchain before build (<a href="https://github.com/tochiResources/osb-toolkit/commit/62ed5a2">#62ed5a2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The generated CI ran yarn build before adding the wasm32-unknown-unknown target or wasm-bindgen-cli, but the native workspace build task builds the WASM package. Install the target via the Rust toolchain action and install the pinned wasm-bindgen CLI in the pre-steps so build, typecheck, test and all later binding steps work.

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
- Extend diagnostics coverage ([#c32a652](https://github.com/tochiResources/osb-toolkit/commit/c32a652) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Share command merging with the optimizer ([#34a21f3](https://github.com/tochiResources/osb-toolkit/commit/34a21f3) by [T0chi](https://github.com/T0chi))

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

- Type the easing and timeline helpers for Go, Java and C++ ([#6268096](https://github.com/tochiResources/osb-toolkit/commit/6268096) by [T0chi](https://github.com/T0chi))
- Add look-at, billboard and trail scene helpers ([#8b95a0c](https://github.com/tochiResources/osb-toolkit/commit/8b95a0c) by [T0chi](https://github.com/T0chi))
- Apply easing and retiming to whole 3D scenes ([#a6309f5](https://github.com/tochiResources/osb-toolkit/commit/a6309f5) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

- Add cross-language easing and timeline golden vectors ([#42141d4](https://github.com/tochiResources/osb-toolkit/commit/42141d4) by [T0chi](https://github.com/T0chi))

</details>

## 0.3.1 (December 2026)

<details>
<summary>Refactors</summary>

#### Codegen
- Finish the Go clean naming pass ([#df48a52](https://github.com/tochiResources/osb-toolkit/commit/df48a52) by [T0chi](https://github.com/T0chi))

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

<details>
<summary>Bug fixes</summary>

#### Codegen
- Retire wire aliases and repair C++ clean clients ([#586ba93](https://github.com/tochiResources/osb-toolkit/commit/586ba93) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Retire duplicated parse facades ([#b2c7e29](https://github.com/tochiResources/osb-toolkit/commit/b2c7e29) by [T0chi](https://github.com/T0chi))
- Move transform timelines into common ([#1a464dd](https://github.com/tochiResources/osb-toolkit/commit/1a464dd) by [T0chi](https://github.com/T0chi))
- Share transform timeline composition ([#0361f2f](https://github.com/tochiResources/osb-toolkit/commit/0361f2f) by [T0chi](https://github.com/T0chi))

</details>

## 0.2.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Codegen
- Replace bake3d with Scene3d.generate ([#65cfce8](https://github.com/tochiResources/osb-toolkit/commit/65cfce8) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>New features</summary>

<ul>
<li>
<details>
<summary>Add the clean C++ and Rust clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/27dc66a">#27dc66a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Rust gains a `clean` module with `<X>Options` types and one class per stateless tag, plus the composed `clean::Client`. C++ gains `osbtk_clean.hpp` with the same options-based classes over the existing hand-written SDK; the runtime classes stay the handle-bound surface. Adds Rust and C++ tests.

</details>
</li>
</ul>

- Add tools/ae-recorder ([#fc51cf4](https://github.com/tochiResources/osb-toolkit/commit/fc51cf4) by [T0chi](https://github.com/T0chi))
- Add tools/ae-export ([#201fed8](https://github.com/tochiResources/osb-toolkit/commit/201fed8) by [T0chi](https://github.com/T0chi))
- Add .dbx/toolchain ([#a848d4f](https://github.com/tochiResources/osb-toolkit/commit/a848d4f) by [T0chi](https://github.com/T0chi))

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
<summary>Add clean runtime clients for Rust and C++ (<a href="https://github.com/tochiResources/osb-toolkit/commit/82ffc2f">#82ffc2f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Give Rust and C++ the same handle-bound clean surface as the other SDKs while keeping the hand-written runtime as the transport.
- Rust:
- add `Runtime::exec` for typed JSON runtime requests
- generate `clean::Runtime` plus `Generator`, `Layer`, `Sprite` and the runtime half of `Audio`; `Client` keeps the stateless `Audio<'static>`
- cover sprite commands, sampling, segments, animation and discard in the clean tests
- C++:
- generate `clean::Runtime`, `Generator`, `Sprite`, `Layer` and the runtime `Audio` methods from the contract; drop the hand-runtime aliases
- emit the runtime `<X>Options` types and filter handle binding properties
- fix the hand SDK runtime to use class-scoped bridge ops and accept an empty request body
- fail `build.ps1` on a non-zero test exit so failures cannot pass silently
- exercise the clean runtime in `test/clean.cpp`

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

- Add scripts/generate-openapi/typescript ([#4d14e3b](https://github.com/tochiResources/osb-toolkit/commit/4d14e3b) by [T0chi](https://github.com/T0chi))
- Add scripts/generate-openapi/rust ([#966bdcb](https://github.com/tochiResources/osb-toolkit/commit/966bdcb) by [T0chi](https://github.com/T0chi))
- Add scripts/generate-openapi/python ([#e0124f9](https://github.com/tochiResources/osb-toolkit/commit/e0124f9) by [T0chi](https://github.com/T0chi))
- Add scripts/generate-openapi/java ([#cb3b9db](https://github.com/tochiResources/osb-toolkit/commit/cb3b9db) by [T0chi](https://github.com/T0chi))
- Add scripts/generate-openapi/go ([#b7147be](https://github.com/tochiResources/osb-toolkit/commit/b7147be) by [T0chi](https://github.com/T0chi))
- Add scripts/generate-openapi/csharp ([#1cb295e](https://github.com/tochiResources/osb-toolkit/commit/1cb295e) by [T0chi](https://github.com/T0chi))
- Add scripts/generate-openapi ([#1f47f63](https://github.com/tochiResources/osb-toolkit/commit/1f47f63) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/libraries/helpers (part 2) ([#d342a39](https://github.com/tochiResources/osb-toolkit/commit/d342a39) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/libraries/helpers (part 1) ([#380a227](https://github.com/tochiResources/osb-toolkit/commit/380a227) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/libraries (part 2) ([#d38413f](https://github.com/tochiResources/osb-toolkit/commit/d38413f) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/libraries (part 1) ([#69b33a8](https://github.com/tochiResources/osb-toolkit/commit/69b33a8) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk (part 2) ([#4f16d1c](https://github.com/tochiResources/osb-toolkit/commit/4f16d1c) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk (part 1) ([#4f5ca92](https://github.com/tochiResources/osb-toolkit/commit/4f5ca92) by [T0chi](https://github.com/T0chi))
- Add packages/python ([#2ad080f](https://github.com/tochiResources/osb-toolkit/commit/2ad080f) by [T0chi](https://github.com/T0chi))
- Add packages/openapi ([#5e8f645](https://github.com/tochiResources/osb-toolkit/commit/5e8f645) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 16) ([#9e6f6e3](https://github.com/tochiResources/osb-toolkit/commit/9e6f6e3) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 15) ([#2eabdc6](https://github.com/tochiResources/osb-toolkit/commit/2eabdc6) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 14) ([#c28c836](https://github.com/tochiResources/osb-toolkit/commit/c28c836) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 13) ([#61e587c](https://github.com/tochiResources/osb-toolkit/commit/61e587c) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 12) ([#cc0fe58](https://github.com/tochiResources/osb-toolkit/commit/cc0fe58) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 11) ([#7ca0dc9](https://github.com/tochiResources/osb-toolkit/commit/7ca0dc9) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 10) ([#d93e7f9](https://github.com/tochiResources/osb-toolkit/commit/d93e7f9) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 9) ([#f08278a](https://github.com/tochiResources/osb-toolkit/commit/f08278a) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 8) ([#e8eea36](https://github.com/tochiResources/osb-toolkit/commit/e8eea36) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 7) ([#6caf638](https://github.com/tochiResources/osb-toolkit/commit/6caf638) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 6) ([#6286caa](https://github.com/tochiResources/osb-toolkit/commit/6286caa) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 5) ([#b2073c1](https://github.com/tochiResources/osb-toolkit/commit/b2073c1) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 4) ([#7404aeb](https://github.com/tochiResources/osb-toolkit/commit/7404aeb) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 3) ([#6f03c7c](https://github.com/tochiResources/osb-toolkit/commit/6f03c7c) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 2) ([#28350f6](https://github.com/tochiResources/osb-toolkit/commit/28350f6) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/model (part 1) ([#514b532](https://github.com/tochiResources/osb-toolkit/commit/514b532) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/bridge ([#1cdf189](https://github.com/tochiResources/osb-toolkit/commit/1cdf189) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/auth ([#a9be7d2](https://github.com/tochiResources/osb-toolkit/commit/a9be7d2) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk (part 2) ([#40b28d3](https://github.com/tochiResources/osb-toolkit/commit/40b28d3) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk (part 1) ([#d0e20ac](https://github.com/tochiResources/osb-toolkit/commit/d0e20ac) by [T0chi](https://github.com/T0chi))
- Add packages/java ([#3a7e7c9](https://github.com/tochiResources/osb-toolkit/commit/3a7e7c9) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 22) ([#a0057c4](https://github.com/tochiResources/osb-toolkit/commit/a0057c4) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 21) ([#1ac5786](https://github.com/tochiResources/osb-toolkit/commit/1ac5786) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 20) ([#7ed77d4](https://github.com/tochiResources/osb-toolkit/commit/7ed77d4) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 19) ([#b1b46d6](https://github.com/tochiResources/osb-toolkit/commit/b1b46d6) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 18) ([#5cdc4a4](https://github.com/tochiResources/osb-toolkit/commit/5cdc4a4) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 17) ([#73be21c](https://github.com/tochiResources/osb-toolkit/commit/73be21c) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 16) ([#048ad99](https://github.com/tochiResources/osb-toolkit/commit/048ad99) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 15) ([#4d75e7b](https://github.com/tochiResources/osb-toolkit/commit/4d75e7b) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 14) ([#ab7ccda](https://github.com/tochiResources/osb-toolkit/commit/ab7ccda) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 13) ([#c8a282a](https://github.com/tochiResources/osb-toolkit/commit/c8a282a) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 12) ([#80d6b9f](https://github.com/tochiResources/osb-toolkit/commit/80d6b9f) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 11) ([#c177661](https://github.com/tochiResources/osb-toolkit/commit/c177661) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 10) ([#e9ab692](https://github.com/tochiResources/osb-toolkit/commit/e9ab692) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 9) ([#62aedc3](https://github.com/tochiResources/osb-toolkit/commit/62aedc3) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 8) ([#f8dc354](https://github.com/tochiResources/osb-toolkit/commit/f8dc354) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 7) ([#bffc39b](https://github.com/tochiResources/osb-toolkit/commit/bffc39b) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 6) ([#268c093](https://github.com/tochiResources/osb-toolkit/commit/268c093) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 5) ([#57c73ee](https://github.com/tochiResources/osb-toolkit/commit/57c73ee) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 4) ([#357b933](https://github.com/tochiResources/osb-toolkit/commit/357b933) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 3) ([#43ebfab](https://github.com/tochiResources/osb-toolkit/commit/43ebfab) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 2) ([#d22f1dd](https://github.com/tochiResources/osb-toolkit/commit/d22f1dd) by [T0chi](https://github.com/T0chi))
- Add packages/go/osbtk (part 1) ([#4c328ee](https://github.com/tochiResources/osb-toolkit/commit/4c328ee) by [T0chi](https://github.com/T0chi))
- Add packages/go ([#c493d39](https://github.com/tochiResources/osb-toolkit/commit/c493d39) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/Libraries/Helpers ([#66feff1](https://github.com/tochiResources/osb-toolkit/commit/66feff1) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/Libraries (part 2) ([#948d79e](https://github.com/tochiResources/osb-toolkit/commit/948d79e) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/Libraries (part 1) ([#99b8ca4](https://github.com/tochiResources/osb-toolkit/commit/99b8ca4) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src ([#ac5a2dd](https://github.com/tochiResources/osb-toolkit/commit/ac5a2dd) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK.Native ([#bf7658a](https://github.com/tochiResources/osb-toolkit/commit/bf7658a) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK ([#879c047](https://github.com/tochiResources/osb-toolkit/commit/879c047) by [T0chi](https://github.com/T0chi))
- Add packages/cpp ([#435cfac](https://github.com/tochiResources/osb-toolkit/commit/435cfac) by [T0chi](https://github.com/T0chi))
- Add packages/wasm/src ([#6da133e](https://github.com/tochiResources/osb-toolkit/commit/6da133e) by [T0chi](https://github.com/T0chi))
- Add packages/wasm ([#00f7882](https://github.com/tochiResources/osb-toolkit/commit/00f7882) by [T0chi](https://github.com/T0chi))

#### Csharp
- Add tools/csharp-lint ([#b64dde6](https://github.com/tochiResources/osb-toolkit/commit/b64dde6) by [T0chi](https://github.com/T0chi))

#### Shared
- Add packages/shared/src/types (part 2) ([#77dfa5a](https://github.com/tochiResources/osb-toolkit/commit/77dfa5a) by [T0chi](https://github.com/T0chi))
- Add packages/shared/src/types (part 1) ([#43ae141](https://github.com/tochiResources/osb-toolkit/commit/43ae141) by [T0chi](https://github.com/T0chi))
- Add packages/shared/src/errors ([#431f280](https://github.com/tochiResources/osb-toolkit/commit/431f280) by [T0chi](https://github.com/T0chi))
- Add packages/shared/src (part 2) ([#b7b15e5](https://github.com/tochiResources/osb-toolkit/commit/b7b15e5) by [T0chi](https://github.com/T0chi))
- Add packages/shared/src (part 1) ([#6b1c790](https://github.com/tochiResources/osb-toolkit/commit/6b1c790) by [T0chi](https://github.com/T0chi))
- Add packages/shared ([#3da677a](https://github.com/tochiResources/osb-toolkit/commit/3da677a) by [T0chi](https://github.com/T0chi))

#### Client
- Add packages/js/src/core ([#7c8b86e](https://github.com/tochiResources/osb-toolkit/commit/7c8b86e) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/client/helpers (part 2) ([#70d0ee5](https://github.com/tochiResources/osb-toolkit/commit/70d0ee5) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/client/helpers (part 1) ([#548e38a](https://github.com/tochiResources/osb-toolkit/commit/548e38a) by [T0chi](https://github.com/T0chi))
- Add packages/js/src/client ([#8715e1e](https://github.com/tochiResources/osb-toolkit/commit/8715e1e) by [T0chi](https://github.com/T0chi))
- Add packages/js/src ([#12bfdb8](https://github.com/tochiResources/osb-toolkit/commit/12bfdb8) by [T0chi](https://github.com/T0chi))
- Add packages/js ([#f231a1b](https://github.com/tochiResources/osb-toolkit/commit/f231a1b) by [T0chi](https://github.com/T0chi))

#### Core
- Add packages/core/src/types ([#3a6e349](https://github.com/tochiResources/osb-toolkit/commit/3a6e349) by [T0chi](https://github.com/T0chi))
- Add packages/core/src/generate/rust ([#6a518d3](https://github.com/tochiResources/osb-toolkit/commit/6a518d3) by [T0chi](https://github.com/T0chi))
- Add packages/core/src/generate ([#93e330b](https://github.com/tochiResources/osb-toolkit/commit/93e330b) by [T0chi](https://github.com/T0chi))
- Add packages/core/src/csharp/tokenizer ([#5f3a67d](https://github.com/tochiResources/osb-toolkit/commit/5f3a67d) by [T0chi](https://github.com/T0chi))
- Add packages/core/src/csharp/rust ([#c9fd718](https://github.com/tochiResources/osb-toolkit/commit/c9fd718) by [T0chi](https://github.com/T0chi))
- Add packages/core/src/csharp/parser ([#f123926](https://github.com/tochiResources/osb-toolkit/commit/f123926) by [T0chi](https://github.com/T0chi))
- Add packages/core/src/csharp ([#3b811d4](https://github.com/tochiResources/osb-toolkit/commit/3b811d4) by [T0chi](https://github.com/T0chi))
- Add packages/core/src ([#a93f09d](https://github.com/tochiResources/osb-toolkit/commit/a93f09d) by [T0chi](https://github.com/T0chi))
- Add packages/core/examples ([#3269a7a](https://github.com/tochiResources/osb-toolkit/commit/3269a7a) by [T0chi](https://github.com/T0chi))
- Add packages/core ([#a2a9007](https://github.com/tochiResources/osb-toolkit/commit/a2a9007) by [T0chi](https://github.com/T0chi))
- Add crates/osb-wasm/src ([#5e364e8](https://github.com/tochiResources/osb-toolkit/commit/5e364e8) by [T0chi](https://github.com/T0chi))
- Add crates/osb-wasm ([#7663759](https://github.com/tochiResources/osb-toolkit/commit/7663759) by [T0chi](https://github.com/T0chi))
- Add crates/osb-server/src/auth ([#7a55f9c](https://github.com/tochiResources/osb-toolkit/commit/7a55f9c) by [T0chi](https://github.com/T0chi))
- Add crates/osb-server/src ([#697a3f2](https://github.com/tochiResources/osb-toolkit/commit/697a3f2) by [T0chi](https://github.com/T0chi))
- Add crates/osb-server ([#df463cc](https://github.com/tochiResources/osb-toolkit/commit/df463cc) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/libraries (part 2) ([#90dd7f7](https://github.com/tochiResources/osb-toolkit/commit/90dd7f7) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/libraries (part 1) ([#5a99914](https://github.com/tochiResources/osb-toolkit/commit/5a99914) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/helpers ([#0672f84](https://github.com/tochiResources/osb-toolkit/commit/0672f84) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src ([#f01a29e](https://github.com/tochiResources/osb-toolkit/commit/f01a29e) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk ([#3af949d](https://github.com/tochiResources/osb-toolkit/commit/3af949d) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/storyboarding3d (part 3) ([#e4cceff](https://github.com/tochiResources/osb-toolkit/commit/e4cceff) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/storyboarding3d (part 2) ([#4abd6c1](https://github.com/tochiResources/osb-toolkit/commit/4abd6c1) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/storyboarding3d (part 1) ([#c8d33c9](https://github.com/tochiResources/osb-toolkit/commit/c8d33c9) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/storyboarding (part 2) ([#7265087](https://github.com/tochiResources/osb-toolkit/commit/7265087) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/storyboarding (part 1) ([#0093a2f](https://github.com/tochiResources/osb-toolkit/commit/0093a2f) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/render ([#9d36a4a](https://github.com/tochiResources/osb-toolkit/commit/9d36a4a) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/preview ([#ae8de9c](https://github.com/tochiResources/osb-toolkit/commit/ae8de9c) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/mapset ([#920fed1](https://github.com/tochiResources/osb-toolkit/commit/920fed1) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/common/animations/keyframes ([#a9881e3](https://github.com/tochiResources/osb-toolkit/commit/a9881e3) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/common/animations ([#b986e04](https://github.com/tochiResources/osb-toolkit/commit/b986e04) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/common ([#a886614](https://github.com/tochiResources/osb-toolkit/commit/a886614) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/audio ([#000e11e](https://github.com/tochiResources/osb-toolkit/commit/000e11e) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/assets ([#d57d646](https://github.com/tochiResources/osb-toolkit/commit/d57d646) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src/animations ([#7b42101](https://github.com/tochiResources/osb-toolkit/commit/7b42101) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/src ([#c85f4c4](https://github.com/tochiResources/osb-toolkit/commit/c85f4c4) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime ([#f3dd68d](https://github.com/tochiResources/osb-toolkit/commit/f3dd68d) by [T0chi](https://github.com/T0chi))
- Add crates/osb-parser-ae/src ([#fba59ff](https://github.com/tochiResources/osb-toolkit/commit/fba59ff) by [T0chi](https://github.com/T0chi))
- Add crates/osb-parser-ae/examples ([#725bed3](https://github.com/tochiResources/osb-toolkit/commit/725bed3) by [T0chi](https://github.com/T0chi))
- Add crates/osb-parser-ae ([#0717551](https://github.com/tochiResources/osb-toolkit/commit/0717551) by [T0chi](https://github.com/T0chi))
- Add crates/osb-native/src ([#93e8c6d](https://github.com/tochiResources/osb-toolkit/commit/93e8c6d) by [T0chi](https://github.com/T0chi))
- Add crates/osb-native/include ([#8e6c0fb](https://github.com/tochiResources/osb-toolkit/commit/8e6c0fb) by [T0chi](https://github.com/T0chi))
- Add crates/osb-native ([#f7e9f4c](https://github.com/tochiResources/osb-toolkit/commit/f7e9f4c) by [T0chi](https://github.com/T0chi))
- Add crates/osb-media/src ([#cbb878e](https://github.com/tochiResources/osb-toolkit/commit/cbb878e) by [T0chi](https://github.com/T0chi))
- Add crates/osb-media ([#325c419](https://github.com/tochiResources/osb-toolkit/commit/325c419) by [T0chi](https://github.com/T0chi))
- Add crates/osb-image-gen/src ([#3bdfbcc](https://github.com/tochiResources/osb-toolkit/commit/3bdfbcc) by [T0chi](https://github.com/T0chi))
- Add crates/osb-image-gen ([#b9469fc](https://github.com/tochiResources/osb-toolkit/commit/b9469fc) by [T0chi](https://github.com/T0chi))
- Add crates/osb-image/src ([#dee68a1](https://github.com/tochiResources/osb-toolkit/commit/dee68a1) by [T0chi](https://github.com/T0chi))
- Add crates/osb-image ([#ab363c7](https://github.com/tochiResources/osb-toolkit/commit/ab363c7) by [T0chi](https://github.com/T0chi))
- Add crates/osb-core/src/math (part 2) ([#1f11450](https://github.com/tochiResources/osb-toolkit/commit/1f11450) by [T0chi](https://github.com/T0chi))
- Add crates/osb-core/src/math (part 1) ([#98288b6](https://github.com/tochiResources/osb-toolkit/commit/98288b6) by [T0chi](https://github.com/T0chi))
- Add crates/osb-core/src/io ([#04381b6](https://github.com/tochiResources/osb-toolkit/commit/04381b6) by [T0chi](https://github.com/T0chi))
- Add crates/osb-core/src/curve ([#87043b7](https://github.com/tochiResources/osb-toolkit/commit/87043b7) by [T0chi](https://github.com/T0chi))
- Add crates/osb-core/src ([#840445f](https://github.com/tochiResources/osb-toolkit/commit/840445f) by [T0chi](https://github.com/T0chi))
- Add crates/osb-core ([#0f2de7e](https://github.com/tochiResources/osb-toolkit/commit/0f2de7e) by [T0chi](https://github.com/T0chi))
- Add crates/osb-cli/src ([#f737c9d](https://github.com/tochiResources/osb-toolkit/commit/f737c9d) by [T0chi](https://github.com/T0chi))
- Add crates/osb-cli ([#c1716d2](https://github.com/tochiResources/osb-toolkit/commit/c1716d2) by [T0chi](https://github.com/T0chi))
- Add crates/osb-api/src/bin ([#1d04366](https://github.com/tochiResources/osb-toolkit/commit/1d04366) by [T0chi](https://github.com/T0chi))
- Add crates/osb-api/src (part 3) ([#d889394](https://github.com/tochiResources/osb-toolkit/commit/d889394) by [T0chi](https://github.com/T0chi))
- Add crates/osb-api/src (part 2) ([#311cc83](https://github.com/tochiResources/osb-toolkit/commit/311cc83) by [T0chi](https://github.com/T0chi))
- Add crates/osb-api/src (part 1) ([#34b7837](https://github.com/tochiResources/osb-toolkit/commit/34b7837) by [T0chi](https://github.com/T0chi))
- Add crates/osb-api ([#3761b17](https://github.com/tochiResources/osb-toolkit/commit/3761b17) by [T0chi](https://github.com/T0chi))

#### Deps
- Add .config ([#c58f177](https://github.com/tochiResources/osb-toolkit/commit/c58f177) by [T0chi](https://github.com/T0chi))
- Add .cargo ([#8c6b72d](https://github.com/tochiResources/osb-toolkit/commit/8c6b72d) by [T0chi](https://github.com/T0chi))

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

<ul>
<li>
<details>
<summary>Normalize osbTK naming (<a href="https://github.com/tochiResources/osb-toolkit/commit/819d711">#819d711</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Rename the Rust runtime and API types to `OsbTKRuntime` and `OsbTKApi`, and the Java test class to `OsbTKSdkTest`. The C ABI symbols, Python and Go modules, the Java package and the C++ namespace stay lowercase by convention.
- `include/osbtk.h` was updated by hand because cbindgen is not installed locally; regenerate it when the tool is available.

</details>
</li>
</ul>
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
<summary>Move installer packaging out of osb-toolkit (<a href="https://github.com/tochiResources/osb-toolkit/commit/3fbf5e7">#3fbf5e7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Installer layout, manifest, NSIS and license generation now belong to the installer repo. Remove the Rust package module, the `/v1/package` job and the `osb package` subcommand from osb-toolkit; keep only the host artifact packaging (`.aex`/`.ofx.bundle`) in the service.
- This also drops the installer-specific tests and the external `OSBTK_INSTALLER_CLI` bridge.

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

- Strip internal references from source comments ([#c19acc2](https://github.com/tochiResources/osb-toolkit/commit/c19acc2) by [T0chi](https://github.com/T0chi))

#### Codegen
<ul>
<li>
<details>
<summary>Generate the Go clientkit facade (<a href="https://github.com/tochiResources/osb-toolkit/commit/91dbfc9">#91dbfc9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Derive `osbtk/clientkit` from the contract instead of hand-maintaining it, so the composed clean surface stays in sync with the generated clients. The runtime facade only binds the tags the native runtime exposes (`Generator`, `Audio`); the root positional facades remain hand-written by design.

</details>
</li>
</ul>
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
<ul>
<li>
<details>
<summary>Split the clean emitters by language (<a href="https://github.com/tochiResources/osb-toolkit/commit/975d99e">#975d99e</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move the 2k-line `clean.ts` into `scripts/generate-openapi/clean/`: shared contract/option/result helpers, one emitter per SDK language, the Rust clean emitter, and the reference writer, with a barrel `index.ts`.

</details>
</li>
</ul>

#### Go
<ul>
<li>
<details>
<summary>Rename the transport to ClientAPI (<a href="https://github.com/tochiResources/osb-toolkit/commit/f299a6c">#f299a6c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The generated APIClient/NewAPIClient are renamed to ClientAPI/NewClientAPI by the Go post-processor, freeing the plain Client name. The hand-written bridge constructor is Client again.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add the composed clean-client surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/75235ca">#75235ca</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The root package cannot import its generated client subpackages (they import the root models), so osbtk/clientkit composes the clean clients and binds Layer/Sprite handles. Go clean clients stay options-only; the bridge constructor is now NewClient so the generated APIClient name stays free of collisions.

</details>
</li>
</ul>

#### Java
<ul>
<li>
<details>
<summary>Wire the public entry to the clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/0dc0701">#0dc0701</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The stateless libraries and the runtime generator/audio now delegate to the generated clean clients; the effect facade and the command/keyframe helper namespaces stay hand-written. Tests use the unwrapped clean signatures.

</details>
</li>
</ul>

#### Python
<ul>
<li>
<details>
<summary>Wire the public entry to the clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/f0837c5">#f0837c5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- `osb` now composes the generated clean clients; only the effect runtime, the parsing/command helpers, the 3D bake and the shared helpers stay hand-written. Tests use the unwrapped clean signatures.

</details>
</li>
</ul>

#### Csharp
<ul>
<li>
<details>
<summary>Wire the public entry to the clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/b77b07d">#b77b07d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The stateless libraries are now the generated clean clients exposed from `osb`; only the effect runtime, command/keyframe/helper namespaces and the 3D bake remain hand-written. Tests use the unwrapped clean signatures.

</details>
</li>
</ul>

#### Core
- Replace the em dash in the CLI help ([#ff9f89e](https://github.com/tochiResources/osb-toolkit/commit/ff9f89e) by [T0chi](https://github.com/T0chi))
- Remove the installer integration ([#9055e60](https://github.com/tochiResources/osb-toolkit/commit/9055e60) by [T0chi](https://github.com/T0chi))

#### Parser-ae
- Replace em dashes in the inspect example ([#278213d](https://github.com/tochiResources/osb-toolkit/commit/278213d) by [T0chi](https://github.com/T0chi))
- Replace em dashes in the parser ([#643eb12](https://github.com/tochiResources/osb-toolkit/commit/643eb12) by [T0chi](https://github.com/T0chi))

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

- Format README project links ([#bf88d7c](https://github.com/tochiResources/osb-toolkit/commit/bf88d7c) by [T0chi](https://github.com/T0chi))
- Update the SDK overview ([#3e946d0](https://github.com/tochiResources/osb-toolkit/commit/3e946d0) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Generate the SDK reference from the clean surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/6c92941">#6c92941</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The reference pages now show the clean classes, &lt;X&gt;Options tables, the arity-ordered positional overloads and the unwrapped result types instead of the raw *Request methods. The model pages still come from the OpenAPI markdown generator.

</details>
</li>
</ul>

- Describe the clean SDK client surface ([#be2bff9](https://github.com/tochiResources/osb-toolkit/commit/be2bff9) by [T0chi](https://github.com/T0chi))
- Polish the README and package description ([#f7e301a](https://github.com/tochiResources/osb-toolkit/commit/f7e301a) by [T0chi](https://github.com/T0chi))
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
- Rewrite the root README for the toolkit ([#5275d81](https://github.com/tochiResources/osb-toolkit/commit/5275d81) by [T0chi](https://github.com/T0chi))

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

#### Codegen
- Gofmt the generated Go bindings ([#74b02dd](https://github.com/tochiResources/osb-toolkit/commit/74b02dd) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Tests</summary>

<ul>
<li>
<details>
<summary>Cover the clean structured helper input in C# and Java (<a href="https://github.com/tochiResources/osb-toolkit/commit/2caa25a">#2caa25a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Expose the generated clean `Helpers` client on the C# and Java entry points and assert that `HelperOptions.Input` accepts a structured keyframe channel, matching the Python/Go/Rust coverage.

</details>
</li>
</ul>

- Exercise void clean results in Go ([#9d124f8](https://github.com/tochiResources/osb-toolkit/commit/9d124f8) by [T0chi](https://github.com/T0chi))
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

- Add packages/python/tests ([#06025fc](https://github.com/tochiResources/osb-toolkit/commit/06025fc) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/test/java/moe/tochi/osbtk ([#a656744](https://github.com/tochiResources/osb-toolkit/commit/a656744) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK.Tests ([#cc4b8eb](https://github.com/tochiResources/osb-toolkit/commit/cc4b8eb) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK.Native.Tests ([#9270ae4](https://github.com/tochiResources/osb-toolkit/commit/9270ae4) by [T0chi](https://github.com/T0chi))
- Add packages/cpp/test ([#72f4afd](https://github.com/tochiResources/osb-toolkit/commit/72f4afd) by [T0chi](https://github.com/T0chi))
- Add packages/wasm/tests ([#9a16ca9](https://github.com/tochiResources/osb-toolkit/commit/9a16ca9) by [T0chi](https://github.com/T0chi))

#### Shared
- Add packages/shared/tests ([#410a65b](https://github.com/tochiResources/osb-toolkit/commit/410a65b) by [T0chi](https://github.com/T0chi))

#### Client
- Add packages/js/tests ([#2db42b1](https://github.com/tochiResources/osb-toolkit/commit/2db42b1) by [T0chi](https://github.com/T0chi))

#### Core
- Add packages/core/tests ([#9821db9](https://github.com/tochiResources/osb-toolkit/commit/9821db9) by [T0chi](https://github.com/T0chi))
- Add crates/osb-server/tests ([#ec2e414](https://github.com/tochiResources/osb-toolkit/commit/ec2e414) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/tests ([#58e9373](https://github.com/tochiResources/osb-toolkit/commit/58e9373) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/tests/golden/storyboarding3d ([#8ea6e0a](https://github.com/tochiResources/osb-toolkit/commit/8ea6e0a) by [T0chi](https://github.com/T0chi))
- Add crates/osb-runtime/tests ([#ae9880c](https://github.com/tochiResources/osb-toolkit/commit/ae9880c) by [T0chi](https://github.com/T0chi))
- Add crates/osb-parser-ae/tests ([#b98ede0](https://github.com/tochiResources/osb-toolkit/commit/b98ede0) by [T0chi](https://github.com/T0chi))
- Add crates/osb-core/tests/golden ([#3d01a44](https://github.com/tochiResources/osb-toolkit/commit/3d01a44) by [T0chi](https://github.com/T0chi))
- Add crates/osb-core/tests ([#4f25bf6](https://github.com/tochiResources/osb-toolkit/commit/4f25bf6) by [T0chi](https://github.com/T0chi))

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
<summary>Ignore generated paths in the formatter (<a href="https://github.com/tochiResources/osb-toolkit/commit/209f1e9">#209f1e9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Define only the `ignorePatterns` option under `fmt.oxc`, keeping the previous default ignore list, so the generated and toolchain-managed trees stay out of the formatter.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Use the toolchain formatter and linter defaults (<a href="https://github.com/tochiResources/osb-toolkit/commit/87d3b1e">#87d3b1e</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Drop the custom `vite.fmt`/`vite.lint` options and the hand-maintained formatter/linter settings. Enabling `fmt`/`lint` with `oxc: true` and `vscode: true` uses the toolchain defaults instead.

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

- Refresh the dbx configuration ([#4c95963](https://github.com/tochiResources/osb-toolkit/commit/4c95963) by [T0chi](https://github.com/T0chi))
- Add scripts ([#c9f0007](https://github.com/tochiResources/osb-toolkit/commit/c9f0007) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add dbx and Vite+ configuration (<a href="https://github.com/tochiResources/osb-toolkit/commit/16fd1d3">#16fd1d3</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Configure @deltabox/toolchain (dbx.config.ts), the generated Vite+ shim, workspace tsconfigs, commitlint, openapi-generator config and rustfmt.

</details>
</li>
</ul>

#### Deps
- Add Rust lockfile ([#adab919](https://github.com/tochiResources/osb-toolkit/commit/adab919) by [T0chi](https://github.com/T0chi))
- Add Rust workspace manifest ([#69b5a8f](https://github.com/tochiResources/osb-toolkit/commit/69b5a8f) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add package manifest and lockfile (<a href="https://github.com/tochiResources/osb-toolkit/commit/f1e0177">#f1e0177</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the root @tochii/osb-toolkit manifest, Yarn catalog and lockfile.

</details>
</li>
</ul>

#### Csharp
- Add MSBuild props ([#7190a61](https://github.com/tochiResources/osb-toolkit/commit/7190a61) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>CI</summary>

- Cap changelog version bumps at minor ([#8e5c20b](https://github.com/tochiResources/osb-toolkit/commit/8e5c20b) by [T0chi](https://github.com/T0chi))
- Target the dev branch in generated workflows ([#9ea6695](https://github.com/tochiResources/osb-toolkit/commit/9ea6695) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add generated GitHub workflows (<a href="https://github.com/tochiResources/osb-toolkit/commit/ea6409a">#ea6409a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the dbx-generated CI, changelog and sync workflows.

</details>
</li>
</ul>

</details>

<details>
<summary>Chores</summary>

- Update `.yarnrc.yml` ([#5277598](https://github.com/tochiResources/osb-toolkit/commit/5277598) by [T0chi](https://github.com/T0chi))
- Update `README.md` ([#e5abf86](https://github.com/tochiResources/osb-toolkit/commit/e5abf86) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Prune stale workspace config and commit scopes (<a href="https://github.com/tochiResources/osb-toolkit/commit/e0d8d70">#e0d8d70</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Delete the leftover `tsconfig.monorepo.json` and drop the generate/host package paths and commit scopes that moved out of this repo, then resync the managed files with `dbx sync`.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Drop the stale Tauri app references from osb-toolkit (<a href="https://github.com/tochiResources/osb-toolkit/commit/fdf9391">#fdf9391</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- osb-toolkit has no desktop app; the Tauri client lives in osb-to-plugin and the installer GUI lives in the installer repo. Remove the `apps/*` workspace entry, the `dev:client`/`w:client` scripts, the remaining stale host-app scripts, and the Tauri ignore patterns.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Relicense osb-toolkit as MIT (<a href="https://github.com/tochiResources/osb-toolkit/commit/e672bc7">#e672bc7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The host plug-in generator and its shared types now live in osb-to-plugin, so the remaining engine, contract and SDK code no longer needs the BSD-3-Clause OpenFX compatibility default. Update the LICENSE, Cargo/npm/ Python metadata, README and the OpenAPI document, and make the installer default MIT while keeping BSD-3-Clause selectable.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Revise README with development updates and notes (<a href="https://github.com/tochiResources/osb-toolkit/commit/c7cf4a7">#c7cf4a7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- **Signed-off-by:** Victor Sango <34287213+T0chi@users.noreply.github.com>

</details>
</li>
</ul>

- Clean nested build outputs ([#f6b254c](https://github.com/tochiResources/osb-toolkit/commit/f6b254c) by [T0chi](https://github.com/T0chi))
- Remove the AE host tools ([#9b55555](https://github.com/tochiResources/osb-toolkit/commit/9b55555) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Bootstrap repository metadata and ignores (<a href="https://github.com/tochiResources/osb-toolkit/commit/8b4b35c">#8b4b35c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the editor config, git attributes and ignore rules, license, readme, third-party notices, VS Code settings and the husky commit hook.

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
<ul>
<li>
<details>
<summary>Upgrade the deltabox toolchain to v3 (<a href="https://github.com/tochiResources/osb-toolkit/commit/8fb29c2">#8fb29c2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move to the `3.0.0-beta.25` pre-release, bump `vite-plus` to 1.9.0, drop the husky dependency in favour of `vp hooks enable`, and raise the Node engine to the v3 range.

</details>
</li>
</ul>

- Bump the deltabox toolchain to 2.3.4 ([#ba3cf1f](https://github.com/tochiResources/osb-toolkit/commit/ba3cf1f) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Upgrade the deltabox toolchain to v2 (<a href="https://github.com/tochiResources/osb-toolkit/commit/6fdcffc">#6fdcffc</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move `@deltabox/toolchain` to 2.1.1, activate husky from `postinstall` (Yarn Berry never runs `prepare`) and make `dbx:sync` recursive so every workspace config is refreshed.

</details>
</li>
</ul>

#### Codegen
<ul>
<li>
<details>
<summary>Regenerate the C ABI header with cbindgen (<a href="https://github.com/tochiResources/osb-toolkit/commit/3f899e5">#3f899e5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run `cbindgen --config crates/osb-native/cbindgen.toml` from the crate directory (the workspace manifest has no `package` table). The header now carries the generated doxygen comments and standard includes.

</details>
</li>
</ul>

</details>

<details>
<summary>Other changes</summary>

<ul>
<li>
<details>
<summary>Derive the C++ clean clients from the contract (<a href="https://github.com/tochiResources/osb-toolkit/commit/f883efb">#f883efb</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Replace the template copy with `emitCppClean` in `clean/cpp.ts`, which reads the OpenAPI contract like the Rust emitter. It generates the `<X>Options` structs, method signatures, docs and the composed `Client`, maps contract models to `sdk::*` types, and keeps JSON-string fields for the complex requests the hand-written C++ SDK already accepts as JSON.
- Delete the now-unused C++ clean template and point the C++ generator stage at the emitter. `packages/cpp/test/clean.cpp` remains the acceptance test.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Generate the C++ and Rust clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/a717af1">#a717af1</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Rust emits its clean module directly from the contract (options, classes and clean::Client) and the tests move to an integration test. C++ gets a generator that writes `osbtk_clean.hpp` from a maintained template, since the C++ SDK has no OpenAPI generator stage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Map free-form option properties to objects (<a href="https://github.com/tochiResources/osb-toolkit/commit/5a1a769">#5a1a769</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Untyped request properties (e.g. `HelperOptions.input`) now map to `object`/`Any`/`Object`/`interface{}` instead of string, so the clean helper clients accept structured input. String properties keep their explicit case. Adds Python and Go coverage with a structured helper payload.

</details>
</li>
</ul>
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

- Remove the unused result-type helper ([#eb422d4](https://github.com/tochiResources/osb-toolkit/commit/eb422d4) by [T0chi](https://github.com/T0chi))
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
<summary>Split clean clients by runtime core and libraries (<a href="https://github.com/tochiResources/osb-toolkit/commit/e26bdcc">#e26bdcc</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Mirror the TypeScript layout in C#, Python, Java and Go: runtime, core and library packages with shared options, plus gofmt for generated Go.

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

- Clean the Go generated names ([#ad6f126](https://github.com/tochiResources/osb-toolkit/commit/ad6f126) by [T0chi](https://github.com/T0chi))
- Protect the Java transport ([#e8ab74e](https://github.com/tochiResources/osb-toolkit/commit/e8ab74e) by [T0chi](https://github.com/T0chi))
- Protect the Python transport ([#795785f](https://github.com/tochiResources/osb-toolkit/commit/795785f) by [T0chi](https://github.com/T0chi))
- Protect the C# transport ([#89f68a3](https://github.com/tochiResources/osb-toolkit/commit/89f68a3) by [T0chi](https://github.com/T0chi))
- Add the per-language transport post-processors ([#76022c5](https://github.com/tochiResources/osb-toolkit/commit/76022c5) by [T0chi](https://github.com/T0chi))
- Generate the C# clean client ([#e467be9](https://github.com/tochiResources/osb-toolkit/commit/e467be9) by [T0chi](https://github.com/T0chi))
- Generate the Java clean client ([#5e6229e](https://github.com/tochiResources/osb-toolkit/commit/5e6229e) by [T0chi](https://github.com/T0chi))
- Generate the Go clean client ([#3a69aa3](https://github.com/tochiResources/osb-toolkit/commit/3a69aa3) by [T0chi](https://github.com/T0chi))
- Generate the Python clean client ([#2be8fbf](https://github.com/tochiResources/osb-toolkit/commit/2be8fbf) by [T0chi](https://github.com/T0chi))
- Generate the TypeScript clean client ([#23cea42](https://github.com/tochiResources/osb-toolkit/commit/23cea42) by [T0chi](https://github.com/T0chi))
- Add the shared clean-client generator ([#894de14](https://github.com/tochiResources/osb-toolkit/commit/894de14) by [T0chi](https://github.com/T0chi))
- Regenerate the protected TS transport ([#d411c54](https://github.com/tochiResources/osb-toolkit/commit/d411c54) by [T0chi](https://github.com/T0chi))
- Add the TS transport accessor post-processor ([#5226c7a](https://github.com/tochiResources/osb-toolkit/commit/5226c7a) by [T0chi](https://github.com/T0chi))
- Add the SDK docs generator ([#c1ee34d](https://github.com/tochiResources/osb-toolkit/commit/c1ee34d) by [T0chi](https://github.com/T0chi))
- Refresh generated clients ([#04cddd7](https://github.com/tochiResources/osb-toolkit/commit/04cddd7) by [T0chi](https://github.com/T0chi))

#### Codegen
- Add packages/python/osbtk/models (part 16) ([#3739022](https://github.com/tochiResources/osb-toolkit/commit/3739022) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 15) ([#37d2cdc](https://github.com/tochiResources/osb-toolkit/commit/37d2cdc) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 14) ([#2a591d8](https://github.com/tochiResources/osb-toolkit/commit/2a591d8) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 13) ([#1d7bcba](https://github.com/tochiResources/osb-toolkit/commit/1d7bcba) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 12) ([#7db69ef](https://github.com/tochiResources/osb-toolkit/commit/7db69ef) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 11) ([#c31f46f](https://github.com/tochiResources/osb-toolkit/commit/c31f46f) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 10) ([#d0eb2e4](https://github.com/tochiResources/osb-toolkit/commit/d0eb2e4) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 9) ([#e77b4dd](https://github.com/tochiResources/osb-toolkit/commit/e77b4dd) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 8) ([#29cda65](https://github.com/tochiResources/osb-toolkit/commit/29cda65) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 7) ([#2fe30b4](https://github.com/tochiResources/osb-toolkit/commit/2fe30b4) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 6) ([#f66a186](https://github.com/tochiResources/osb-toolkit/commit/f66a186) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 5) ([#bcc5b3b](https://github.com/tochiResources/osb-toolkit/commit/bcc5b3b) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 4) ([#b3ff438](https://github.com/tochiResources/osb-toolkit/commit/b3ff438) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 3) ([#8cb09bf](https://github.com/tochiResources/osb-toolkit/commit/8cb09bf) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 2) ([#0958f3a](https://github.com/tochiResources/osb-toolkit/commit/0958f3a) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/models (part 1) ([#945a099](https://github.com/tochiResources/osb-toolkit/commit/945a099) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/api (part 3) ([#97db99d](https://github.com/tochiResources/osb-toolkit/commit/97db99d) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/api (part 2) ([#2352a92](https://github.com/tochiResources/osb-toolkit/commit/2352a92) by [T0chi](https://github.com/T0chi))
- Add packages/python/osbtk/api (part 1) ([#e746ec7](https://github.com/tochiResources/osb-toolkit/commit/e746ec7) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/api (part 2) ([#07a3e2b](https://github.com/tochiResources/osb-toolkit/commit/07a3e2b) by [T0chi](https://github.com/T0chi))
- Add packages/java/src/main/java/moe/tochi/osbtk/api (part 1) ([#17baef4](https://github.com/tochiResources/osb-toolkit/commit/17baef4) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 16) ([#fa65bff](https://github.com/tochiResources/osb-toolkit/commit/fa65bff) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 15) ([#e658aed](https://github.com/tochiResources/osb-toolkit/commit/e658aed) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 14) ([#82f5d83](https://github.com/tochiResources/osb-toolkit/commit/82f5d83) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 13) ([#a2a2145](https://github.com/tochiResources/osb-toolkit/commit/a2a2145) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 12) ([#c3c57e1](https://github.com/tochiResources/osb-toolkit/commit/c3c57e1) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 11) ([#c84b87b](https://github.com/tochiResources/osb-toolkit/commit/c84b87b) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 10) ([#a045404](https://github.com/tochiResources/osb-toolkit/commit/a045404) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 9) ([#ac14149](https://github.com/tochiResources/osb-toolkit/commit/ac14149) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 8) ([#3bcce9e](https://github.com/tochiResources/osb-toolkit/commit/3bcce9e) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 7) ([#11b2e57](https://github.com/tochiResources/osb-toolkit/commit/11b2e57) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 6) ([#6bd49e9](https://github.com/tochiResources/osb-toolkit/commit/6bd49e9) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 5) ([#315b8f4](https://github.com/tochiResources/osb-toolkit/commit/315b8f4) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 4) ([#6cb3922](https://github.com/tochiResources/osb-toolkit/commit/6cb3922) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 3) ([#9182fa5](https://github.com/tochiResources/osb-toolkit/commit/9182fa5) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 2) ([#b2e963b](https://github.com/tochiResources/osb-toolkit/commit/b2e963b) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Model (part 1) ([#2fac924](https://github.com/tochiResources/osb-toolkit/commit/2fac924) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Client (part 3) ([#c4ba16b](https://github.com/tochiResources/osb-toolkit/commit/c4ba16b) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Client (part 2) ([#eb9ed9c](https://github.com/tochiResources/osb-toolkit/commit/eb9ed9c) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Client (part 1) ([#10a8249](https://github.com/tochiResources/osb-toolkit/commit/10a8249) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Api (part 2) ([#7ee009f](https://github.com/tochiResources/osb-toolkit/commit/7ee009f) by [T0chi](https://github.com/T0chi))
- Add packages/csharp/tochiRes.osbTK/src/generated/Api (part 1) ([#8fa9c30](https://github.com/tochiResources/osb-toolkit/commit/8fa9c30) by [T0chi](https://github.com/T0chi))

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

#### Core
- Add crates/osb-sdk/src/models (part 16) ([#c218ff8](https://github.com/tochiResources/osb-toolkit/commit/c218ff8) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 15) ([#d551198](https://github.com/tochiResources/osb-toolkit/commit/d551198) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 14) ([#7bd3bfc](https://github.com/tochiResources/osb-toolkit/commit/7bd3bfc) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 13) ([#9aa530a](https://github.com/tochiResources/osb-toolkit/commit/9aa530a) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 12) ([#47ac82a](https://github.com/tochiResources/osb-toolkit/commit/47ac82a) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 11) ([#f0fd7ef](https://github.com/tochiResources/osb-toolkit/commit/f0fd7ef) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 10) ([#a92a4ef](https://github.com/tochiResources/osb-toolkit/commit/a92a4ef) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 9) ([#4d50ffa](https://github.com/tochiResources/osb-toolkit/commit/4d50ffa) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 8) ([#3403976](https://github.com/tochiResources/osb-toolkit/commit/3403976) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 7) ([#8355780](https://github.com/tochiResources/osb-toolkit/commit/8355780) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 6) ([#f14b3d8](https://github.com/tochiResources/osb-toolkit/commit/f14b3d8) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 5) ([#f05b9cd](https://github.com/tochiResources/osb-toolkit/commit/f05b9cd) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 4) ([#d20d844](https://github.com/tochiResources/osb-toolkit/commit/d20d844) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 3) ([#540f659](https://github.com/tochiResources/osb-toolkit/commit/540f659) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 2) ([#93b7fe1](https://github.com/tochiResources/osb-toolkit/commit/93b7fe1) by [T0chi](https://github.com/T0chi))
- Add crates/osb-sdk/src/models (part 1) ([#d5aa232](https://github.com/tochiResources/osb-toolkit/commit/d5aa232) by [T0chi](https://github.com/T0chi))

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
