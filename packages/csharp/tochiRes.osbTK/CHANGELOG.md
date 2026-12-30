# Changelog

## 0.22.2 (December 2026)

<!-- release:start -->

<details>
<summary>Bug fixes</summary>

#### Runtime
<ul>
<li>
<details>
<summary>Avoid wall clock on wasm32-unknown-unknown (<a href="https://github.com/tochiResources/osb-toolkit/commit/cdd1424">#cdd1424</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Expression evaluation called Instant::now() unconditionally, which panics on wasm32-unknown-unknown and aborted After Effects exports that contain time-remap or other sampled expressions. Keep the wall-time budget on native targets and rely on the deterministic fuel budget on wasm.

</details>
</li>
</ul>

</details>

<!-- release:end -->


## 0.22.0 (December 2026)

<details>
<summary>New features</summary>

#### Api
<ul>
<li>
<details>
<summary>Default plan sampling by sprite size (<a href="https://github.com/tochiResources/osb-toolkit/commit/4b6edf9">#4b6edf9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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

#### Deps
- Bump `thiserror`, `i_overlay` and `zip` to their latest compatible versions ([#50fd205](https://github.com/tochiResources/osb-toolkit/commit/50fd205) by [T0chi](https://github.com/T0chi))

</details>


## 0.19.2 (December 2026)

<details>
<summary>Bug fixes</summary>

#### Sdk
- Pin the release `osb-native` library in the SDK benchmarks ([#a3dba12](https://github.com/tochiResources/osb-toolkit/commit/a3dba12) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Refactors</summary>

- Clear every `clippy` warning and `rustfmt` the generated `op_ids.rs` ([#baa551c](https://github.com/tochiResources/osb-toolkit/commit/baa551c) by [T0chi](https://github.com/T0chi))

#### Codegen
- Drop unused imports and emit 4-space indented stateless TypeScript ([#aa5ae90](https://github.com/tochiResources/osb-toolkit/commit/aa5ae90) by [T0chi](https://github.com/T0chi))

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

#### Sdk
<ul>
<li>
<details>
<summary>Route byte-carrying IO payloads over a raw binary transport (<a href="https://github.com/tochiResources/osb-toolkit/commit/f9d4201">#f9d4201</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- IO read/write/append/blob and stream chunk operations now pass their payload bytes outside JSON through osbtk_exec_blob/exec_blob/execBlob instead of JSON number arrays. This is a breaking transport change across the native C ABI, Rust/Node/WASM bridges, C#/Java/TypeScript/C++ clients and the C++ nested vector serializers.

</details>
</li>
</ul>

</details>

<details>
<summary>New features</summary>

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
<summary>Add EXR aux channels, <code>Lumetri</code> secondaries and Adobe cache (<a href="https://github.com/tochiResources/osb-toolkit/commit/6b335c1">#6b335c1</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Add <code>AeBakeFilter</code> and automatic CPU frame baking (<a href="https://github.com/tochiResources/osb-toolkit/commit/cdea27a">#cdea27a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Bake after effects layers to textures and per-glyph sprites (<a href="https://github.com/tochiResources/osb-toolkit/commit/e7d00c9">#e7d00c9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add AE shape/text/solid rasterization with masks, layer styles and per-glyph animator sprites, runtime texture baking with content-addressed caching, parent flattening with loop reports, precomposition expansion with stretch/remap, matte compositing, marker trigger/loop mapping, 2D camera/light projection, a bake report op and tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add text animators, selectors and selector expressions (<a href="https://github.com/tochiResources/osb-toolkit/commit/ac03c47">#ac03c47</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add merge-path operations, based-on selector units, weighted per-glyph animator states with AE property parsing maps, typed text animator/selector extraction into `AeText`, and bounded Phase 3 expression-selector evaluation.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Normalize rich static document models into <code>AeProject</code> (<a href="https://github.com/tochiResources/osb-toolkit/commit/800edd1">#800edd1</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Parse static `.aep`/`.aepx` through the lossless document and typed view so masks, matte links, text runs/box, shape operators/group transforms, effect definitions/arbitrary data, layer styles, cameras/lights and expressions are normalized. Add typed shape fill-rule/dash/repeater and layer-style accessors, `AeLayerStyle`, and parity tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add bounded expression engine and deterministic baking (<a href="https://github.com/tochiResources/osb-toolkit/commit/98491c9">#98491c9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add a pure-Rust ExtendScript/JS subset lexer, parser, interpreter, array math, builtins (Math, color/vector/time/path helpers, markers, text sourceText, seedRandom/random/gaussRandom/noise, wiggle/smooth/loopOut), host query boundary with MemoHost caching, cycle/depth/fuel/loop/call/wall budgets, and project host. Wire expression sampling into storyboard baking and add `AeStoryboardOptions` expression controls, fallback diagnostics, static expression extraction, and deterministic tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expand <code>AeLiveSnapshot</code> schema and add static enrichment (<a href="https://github.com/tochiResources/osb-toolkit/commit/5f82a54">#5f82a54</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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

#### Csharp
- Route generated SDK over binary wire frames ([#f81caaf](https://github.com/tochiResources/osb-toolkit/commit/f81caaf) by [T0chi](https://github.com/T0chi))

#### Js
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
<summary>Add rich gradients, fill rules, tapered strokes and text runs (<a href="https://github.com/tochiResources/osb-toolkit/commit/9747aad">#9747aad</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Extend shape rendering with multi-stop linear/radial gradients, non-zero/even-odd fill rules, dash offsets and taper/wave strokes. Add text style/kerning runs, justification, box sizing, caps and faux styles to the layout and renderer, plus the wire models and tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add compositing blend modes masks and layer-style effects (<a href="https://github.com/tochiResources/osb-toolkit/commit/1c1982c">#1c1982c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add deterministic blending/mattes/masks and SDF approximations for drop shadow, glow, stroke, color overlay and bevel, plus equality for `RgbaColor`.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add deterministic vector paths and range selectors (<a href="https://github.com/tochiResources/osb-toolkit/commit/17a2cc0">#17a2cc0</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add `BezierPath` flattening, affine transforms, trim, corner rounding, offsets, repeaters and boolean operations, plus deterministic selector weights/modes/shapes/randomize helpers for text and shape animators.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add in-code AEP document builder (<a href="https://github.com/tochiResources/osb-toolkit/commit/24074a3">#24074a3</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add `DocumentBuilder` with rational timebase snapping, authored ICC v4 profiles, project settings, folders/footage/sequences/PSD/solids, compositions, layer headers/flags/mattes, transforms, masks, shapes/operators, rich text documents and animators, effect definitions/instances/arbitrary data, markers, layer styles, cameras and lights, with binary/XML round-trip tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add <code>AeDocument</code> and document write operations (<a href="https://github.com/tochiResources/osb-toolkit/commit/be58722">#be58722</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the owned shared chunk document over `AepFile` with binary and inverse XML writers, strict loss reporting, and `AfterEffects.parseDocument`/`writeAep`/`writeAepx` bridge operations with wire models and a conformance round-trip test.

</details>
</li>
</ul>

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
<summary>Accept integral JSON floats in 3D scene helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/ce723b5">#ce723b5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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

#### Sdk
- Include `clearCache` in operation coverage manifests ([#b159ec8](https://github.com/tochiResources/osb-toolkit/commit/b159ec8) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Performance</summary>

#### Python
- Skip deep option copies and dispatch tagged `oneOf` models directly in the SDK ([#cce5684](https://github.com/tochiResources/osb-toolkit/commit/cce5684) by [T0chi](https://github.com/T0chi))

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

#### Sdk
- Move storyboard examples onto public SDK APIs ([#7fbc403](https://github.com/tochiResources/osb-toolkit/commit/7fbc403) by [T0chi](https://github.com/T0chi))

#### Runtime
- Rename `Easing` enum to `OsbEasing` ([#a18bdad](https://github.com/tochiResources/osb-toolkit/commit/a18bdad) by [T0chi](https://github.com/T0chi))
- Limit `WorldSpace` to scale, size and matrices ([#3dd192f](https://github.com/tochiResources/osb-toolkit/commit/3dd192f) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Documentation</summary>

- Refresh guides and regenerate example pages ([#e2c3f6a](https://github.com/tochiResources/osb-toolkit/commit/e2c3f6a) by [T0chi](https://github.com/T0chi))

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

#### Core
- Complete beatmap fixtures and enable full-map hitobjects ([#75f788d](https://github.com/tochiResources/osb-toolkit/commit/75f788d) by [T0chi](https://github.com/T0chi))
- Bundle audio and hitsounds with storyboard fixtures ([#50bcf06](https://github.com/tochiResources/osb-toolkit/commit/50bcf06) by [T0chi](https://github.com/T0chi))
- Bundle storyboard fixture mapsets and update paths ([#bed3237](https://github.com/tochiResources/osb-toolkit/commit/bed3237) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

#### Js
- Load the shared `osb_native` library instead of the `osb-native-js` copy ([#fc4dc60](https://github.com/tochiResources/osb-toolkit/commit/fc4dc60) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

<ul>
<li>
<details>
<summary>Apply workspace formatter (<a href="https://github.com/tochiResources/osb-toolkit/commit/604a4c2">#604a4c2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Align js and wasm package versions with 0.17.0 (<a href="https://github.com/tochiResources/osb-toolkit/commit/0f511b3">#0f511b3</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Bump @tochii/osb-sdk-js and @tochii/osb-sdk-wasm from 0.15.0 to 0.17.0 to match the OpenAPI contract, native engine and other SDKs, and regenerate the OpenAPI SDK metadata and SDK reference versions.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Default Rust and SDK builds to the debug profile (<a href="https://github.com/tochiResources/osb-toolkit/commit/85be67d">#85be67d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
- Regenerate SDK clients and reference docs for the osu! `audioOffset` semantics ([#54e95a9](https://github.com/tochiResources/osb-toolkit/commit/54e95a9) by [T0chi](https://github.com/T0chi))
- Regenerate the OpenAPI document, op ids and every SDK client ([#823ebcc](https://github.com/tochiResources/osb-toolkit/commit/823ebcc) by [T0chi](https://github.com/T0chi))

#### Openapi
- Regenerate SDKs and docs for effects, AEP and media APIs ([#112a001](https://github.com/tochiResources/osb-toolkit/commit/112a001) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Finish moving generator post-processing into Mustache templates (<a href="https://github.com/tochiResources/osb-toolkit/commit/075470c">#075470c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Complete the template-driven generation across C#, Go, Java, Python and TypeScript: inline oneOf models, constructors, readOnly handling, imports, category paths, stateless WASM emitters and placement are now emitted by templates and temporary spec annotations. Remove the remaining post-process directories and regenerate every SDK and docs artifact.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Move generator post-processing into custom Mustache templates (<a href="https://github.com/tochiResources/osb-toolkit/commit/f307568">#f307568</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Regenerate SDKs for EXR aux, <code>Lumetri</code> and Adobe cache (<a href="https://github.com/tochiResources/osb-toolkit/commit/421108b">#421108b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Regenerate SDKs for <code>AeBakeFilter</code> and frame baking (<a href="https://github.com/tochiResources/osb-toolkit/commit/35e941d">#35e941d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- regenerate OpenAPI (1022 models, 75 classes, 7 SDKs) and all SDK model classes for `AeBakeFilter`, `AePrimitive3d`, `AePuppet`, `AePuppetPin`, `AeLayerType::Environment`, bake report animations/bakedFrames and options
- regenerate SDK reference docs and example docs

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Regenerate SDKs for phase 4 geometry and bake report (<a href="https://github.com/tochiResources/osb-toolkit/commit/d534893">#d534893</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Regenerate the OpenAPI contract, per-language SDK models/clients, reference docs and operation manifests for the new Geometry, text, AE layer-style/animator and bake-result wire models plus `ImportPlan.bakeAeProject`; update SDK tests and conformance smoke coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Regenerate SDKs for expression baking options (<a href="https://github.com/tochiResources/osb-toolkit/commit/6ab837d">#6ab837d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run `yarn openapi` and `yarn docs:examples` for the `AeExpressionErrorMode` and expression controls on `AeStoryboardOptions`.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Regenerate SDKs for expanded live extraction schema (<a href="https://github.com/tochiResources/osb-toolkit/commit/e12a7d5">#e12a7d5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run `yarn openapi` and `yarn docs:examples` for the extended `AeLiveSnapshot`, row and project models.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Regenerate SDKs for document ops and <code>0.17.0</code> (<a href="https://github.com/tochiResources/osb-toolkit/commit/6148b0b">#6148b0b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Run `yarn openapi` and `yarn docs:examples` after adding the After Effects document operations, and update the per-language operation manifests.

</details>
</li>
</ul>

</details>


## 0.17.0 (December 2026)

<details>
<summary><strong>BREAKING CHANGES</strong></summary>

#### Native
- Remove `osbtk_bake3d`; bake through `exec` with `Helpers.call` `scene3d.bakeWorld` ([#a1d02f8](https://github.com/tochiResources/osb-toolkit/commit/a1d02f8) by [T0chi](https://github.com/T0chi))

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
<summary>Add async and <code>Sync</code> typed IO across every SDK (<a href="https://github.com/tochiResources/osb-toolkit/commit/ba721ac">#ba721ac</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add buffer, blob, chunked stream-session and temp-dir operations to the IO contract, plus a `Sync` variant of every file IO operation, implemented in `osb-core` and dispatched by the native bridge. The WASM and JS hosts convert raw bytes into Uint8Array, ArrayBuffer, Blob and ReadableStream values, expose async-default methods with synchronous `Sync` variants, and split the TypeScript client generator into focused modules.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Benchmark full-length video exports across every SDK (<a href="https://github.com/tochiResources/osb-toolkit/commit/4f298d8">#4f298d8</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Time `Media.exportStoryboardVideo` on each benchmark scenario's own storyboard (including `OSBTK_BENCH_OSB`), full length at 320x180/24 fps by default, with `OSBTK_BENCH_VIDEO_WIDTH/HEIGHT/FPS/SECONDS` overrides for quick local checks. Report per-frame and per-second times in the benchmark table and docs charts; the benchmark stays local-only and is not wired into CI.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Export storyboard videos with ffmpeg or Mediabunny (<a href="https://github.com/tochiResources/osb-toolkit/commit/1e91bd2">#1e91bd2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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

#### Csharp
- Port the Angelic Layer storyboard pipeline ([#163b930](https://github.com/tochiResources/osb-toolkit/commit/163b930) by [T0chi](https://github.com/T0chi))
- Also target `netstandard2.0`, for .NET Framework 4.6.1+, Mono and Unity hosts ([#9252b5c](https://github.com/tochiResources/osb-toolkit/commit/9252b5c) by [T0chi](https://github.com/T0chi))
- Target `net8.0` instead of `net10.0`, so .NET 8+ hosts such as storybrew can use it ([#c88e86f](https://github.com/tochiResources/osb-toolkit/commit/c88e86f) by [T0chi](https://github.com/T0chi))

#### Js
- Generate synchronous TypeScript client methods ([#3fb5d5e](https://github.com/tochiResources/osb-toolkit/commit/3fb5d5e) by [T0chi](https://github.com/T0chi))

#### Core
- Run the project-folder APIs through `osb_core::io` so they work under WASM ([#af9672a](https://github.com/tochiResources/osb-toolkit/commit/af9672a) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Runtime
<ul>
<li>
<details>
<summary>Bundle the mapping Crystler skin as default (<a href="https://github.com/tochiResources/osb-toolkit/commit/b777e38">#b777e38</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Use the Crystler -reloaded- [mapping] hitcircle textures and skin.ini as the embedded default skin instead of [playing], and assert the mapping variant in the default-skin test.

</details>
</li>
</ul>

- Satisfy clippy in the parallel bake paths ([#404cb31](https://github.com/tochiResources/osb-toolkit/commit/404cb31) by [T0chi](https://github.com/T0chi))

#### Codegen
- Drop broken Go object default assignments ([#2385064](https://github.com/tochiResources/osb-toolkit/commit/2385064) by [T0chi](https://github.com/T0chi))

#### Wasm
<ul>
<li>
<details>
<summary>Create output parent directories for project packs on WASM (<a href="https://github.com/tochiResources/osb-toolkit/commit/bfa5b16">#bfa5b16</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- `Project.packFolder` computed the output parent with the WASM build's Unix `Path` semantics, so a Windows path (with backslashes) produced an empty parent and failed while creating directories. Derive the parent from either separator instead, and cover pack/open/unpack in the WASM memory and Node hosts.

</details>
</li>
</ul>

#### Js
<ul>
<li>
<details>
<summary>Pass four-argument command spans to the bridge (<a href="https://github.com/tochiResources/osb-toolkit/commit/ff5a832">#ff5a832</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The `Sprite` and `Group` helper overloads checked the fifth argument for the non-easing four-argument span forms, so `fade(start, end, from, to)` and friends fell through to the instant two-argument form.

</details>
</li>
</ul>

#### Sdk
<ul>
<li>
<details>
<summary>Derive storyboard video range from commands and pad short audio (<a href="https://github.com/tochiResources/osb-toolkit/commit/02e01fe">#02e01fe</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Default `start`/`end` to the first/last storyboard command time span (including loops and triggers), clamping starts before 0 to 0 and keeping the video running past a shorter soundtrack by padding the audio with silence under `-shortest`.

</details>
</li>
</ul>

</details>

<details>
<summary>Tests</summary>

#### Sdk
<ul>
<li>
<details>
<summary>Sync the operation manifests and toolchain catalog expectation (<a href="https://github.com/tochiResources/osb-toolkit/commit/8a30e33">#8a30e33</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the file IO, Sqlite and Media operations that the manifests were missing (I/O stat/time ops, the SQLite library and the new Media tool ops) to every SDK's operation manifest and regenerate the example docs. Expect the upgraded `@deltabox/toolchain` 3.3.0 catalog entry in the layout test.

</details>
</li>
</ul>

#### Native
- Expect the `scriptslibrary/` prefix in the storybrew conformance test ([#a2b607c](https://github.com/tochiResources/osb-toolkit/commit/a2b607c) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Build system</summary>

- Add umbrella scripts, build native once for `test:bindings`, leave no build processes ([#7cc9ca5](https://github.com/tochiResources/osb-toolkit/commit/7cc9ca5) by [T0chi](https://github.com/T0chi))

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
<summary>Remove generated synchronous client operations (<a href="https://github.com/tochiResources/osb-toolkit/commit/0d58e35">#0d58e35</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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


## 0.16.2 (December 2026)

<details>
<summary>Styles</summary>

#### Rust
- Reformat `factory_request!` calls with rustfmt 1.11 ([#b4a8b65](https://github.com/tochiResources/osb-toolkit/commit/b4a8b65) by [T0chi](https://github.com/T0chi))

</details>


## 0.16.1 (December 2026)

<details>
<summary>Documentation</summary>

- Move the project links from `osb-toolkit.tochi.moe` to `osbtk.tochi.moe` ([#892edcc](https://github.com/tochiResources/osb-toolkit/commit/892edcc) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Chores</summary>

#### Deps
- Bump `serde`, `serde_json`, `flate2` and `serde_with` ([#57781fe](https://github.com/tochiResources/osb-toolkit/commit/57781fe) by [dependabot[bot]](https://github.com/apps/dependabot))

</details>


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
<summary>Tests</summary>

#### Sdk
- Cover sampling factories, generate options, `applyGenerate` and split move commands ([#27198dc](https://github.com/tochiResources/osb-toolkit/commit/27198dc) by [T0chi](https://github.com/T0chi))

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
<summary>Format all changelogs, split API models, rename channel keyframe, add all-operations manifests (<a href="https://github.com/tochiResources/osb-toolkit/commit/ff537e8">#ff537e8</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Sync root changelog versions to non-workspace SDKs (<a href="https://github.com/tochiResources/osb-toolkit/commit/8ed581a">#8ed581a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add scripts/changelog.ts and yarn sdk:changelog to propagate the root version and filtered release notes to C#, Java, Python, Go, Rust and C++ manifests and changelogs. Run it from the dbx afterVersion hook via a JSON hook-info flag, switch changelog versioning to individual, expand commitlint scopes, and update the managed changelog workflow to stage SDK manifest/changelog updates.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add cross-platform staged SDK build and split C++ headers (<a href="https://github.com/tochiResources/osb-toolkit/commit/db24d63">#db24d63</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Align dev-to-main release flow and bundle SDK licenses (<a href="https://github.com/tochiResources/osb-toolkit/commit/bbffcc7">#bbffcc7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Configure ci.changelog with CiChangelogConfig using branches dev and grouped release notes; the changelog workflow now opens/updates a dev-to-main release PR, and the release workflow runs only on pushes to main. Adapt npm OIDC publishing to use setup-node/Corepack, upgrade npm for trusted publishing, and fall back to staged npm publishing. Copy the root LICENSE into every staged SDK dist folder and package output, and add license metadata/packaging for NuGet, Python, npm, Maven, Go, Rust and C++. Replace the tracked absolute CMake sourceDirectory with a workspace-relative path.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Enable and customize dbx release workflow for SDK publishing (<a href="https://github.com/tochiResources/osb-toolkit/commit/4fecc50">#4fecc50</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Enable toolchain.ci.release in vite.config.ts and generate release.yml. The workflow opens a release PR with aggregated changelog notes after the Changelog workflow succeeds, then builds/tests staged SDK artifacts on Windows, Linux, macOS and WASM when the release PR is merged or publish is dispatched. Add scripts/publish-sdks.ts (yarn sdk:publish) to publish only SDKs without an existing version tag, combining multi-platform native assets for NuGet, Maven Central, PyPI and C++ archives, publishing crates/npm/Go tags, and creating the GitHub Release. Update C# arm64 native props, Maven Central publishing metadata, docs, and publishing guide secrets.

</details>
</li>
</ul>

</details>

<details>
<summary>Bug fixes</summary>

#### Deps
<ul>
<li>
<details>
<summary>Resolve Dependabot vulnerabilities and enable security CI (<a href="https://github.com/tochiResources/osb-toolkit/commit/edbbbf3">#edbbbf3</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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

<details>
<summary>Chores</summary>

#### Release
- Prepare packages for public publishing ([#e2fbb0c](https://github.com/tochiResources/osb-toolkit/commit/e2fbb0c) by [T0chi](https://github.com/T0chi))

</details>
