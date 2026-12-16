# Changelog

## 0.11.0 (December 2026)

<!-- release:start -->

<details>
<summary>New features</summary>

- Add generic scene children and bulk addChildren ([#1e73d92](https://github.com/tochiResources/osb-toolkit/commit/1e73d92) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Expose readonly model collection indexes (<a href="https://github.com/tochiResources/osb-toolkit/commit/a11e7752344dca885f0eb43b225c7ab488aad43a">#a11e775</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add read-only index fields to Node2d, Node3d, StoryboardSprite, StoryboardLayer and SpriteInfo, populate them from collection position in runtime/native operations, and rename the Node3d sorter key to sortIndex/sort_index. Update SDK generators, docs and architecture diagrams.

</details>
</li>
</ul>
- Expose storyboard field and playfield conventions ([#b05144f](https://github.com/tochiResources/osb-toolkit/commit/b05144f) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add positional SDK overloads and constructors (<a href="https://github.com/tochiResources/osb-toolkit/commit/55529058eb2b9f112c3387024e2c0ba5aac3eae4">#5552905</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Align world space and scene camera rules (<a href="https://github.com/tochiResources/osb-toolkit/commit/03580d7c7644d1f86e39d5d8ecc6752665c3d716">#03580d7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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

<!-- release:end -->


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
<summary>Add scoped storyboard creation helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/3fef1e7597e530b45d009b2a9ee7c6ec574cd93d">#3fef1e7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add createStoryboard/create_storyboard/CreateStoryboard helpers with optional runtime options across TypeScript, C#, Python, Java, Go, Rust and C++ so runtimes are released on normal completion, errors and async rejections. Migrate authoring examples and docs to the scoped helpers and add regression coverage.

</details>
</li>
</ul>
- Add worlds, camera selection and timeline context ([#5d246f3](https://github.com/tochiResources/osb-toolkit/commit/5d246f3) by [T0chi](https://github.com/T0chi))
- Contextualize generated API docs and type helper commands ([#1e28c0b](https://github.com/tochiResources/osb-toolkit/commit/1e28c0b) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Add cubic-bezier command easing and typed helper models (<a href="https://github.com/tochiResources/osb-toolkit/commit/b9e9af4c2e67cbaeec74b9e2264fd13dc6ed9710">#b9e9af4</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Add categorized runnable examples for every SDK (<a href="https://github.com/tochiResources/osb-toolkit/commit/e55ffe672100839261cf377c1b581212d00e2b3b">#e55ffe6</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Adds standalone examples for C#, C++, Go, Java, Python and Rust alongside the split TypeScript suite, covering storyboard authoring, runtime surfaces and libraries with per-language READMEs and shared helpers.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add explicit layer assignment and group transforms (<a href="https://github.com/tochiResources/osb-toolkit/commit/0f7ac73a0efdf0d10fef8541f2aac7431326bcfb">#0f7ac73</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Adds strict named layer creation with an explicit osu! layer, a generated Group client with container and vector-math transform operations, dedicated contextual OpenAPI descriptions for every operation, and regenerated SDKs, docs, and tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Complete generated C++ client parity (<a href="https://github.com/tochiResources/osb-toolkit/commit/0396c072183c32e8c2859d16b195ac1628ed5ffb">#0396c07</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Complete the generated C++ client surface with typed handles, model mappings, keyword-safe naming and expanded runtime coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add configurable storyboard export and sprite splitting (<a href="https://github.com/tochiResources/osb-toolkit/commit/03fa69009532fa72d92af75c2a3330c5dbc8e21f">#03fa690</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add configurable storyboard export formatting and precision, command-count sprite splitting with loop handling, direct export operations, and SDK coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add 3D rotation, sorting, extended line and camera helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/39a1b85db75396e163e4a1b2ecefb142d7fc222d">#39a1b85</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add per-axis and quaternion rotation, sprite sorting modes, extended line geometry, and camera projection and depth helpers across the SDKs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add typed keyframe and helper client operations (<a href="https://github.com/tochiResources/osb-toolkit/commit/a8feeb2acb93951548c8bf2744a2ae941d2420de">#a8feeb2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Expose typed operations for keyframe, timeline, color, command, origin and easing helpers, retaining generic call support and adding SDK coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add generator context, random and FFT authoring helpers (<a href="https://github.com/tochiResources/osb-toolkit/commit/6274ee9a7017dd104c433daeb69dcef175c665c0">#6274ee9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add deterministic random seed and integer-range helpers, advanced FFT options and frequency queries, generator context configuration and logging, dependency tracking, bitmap lookups, and project and mapset file reads across the SDKs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add sprite command editing and inspection (<a href="https://github.com/tochiResources/osb-toolkit/commit/cbfb09def798791586ccc77f1c8714ca3f594e74">#cbfb09d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add typed command values, optional cubic-bezier easing, command listings, statistics and diagnostics, range-based clearing, active, time-range and bounds helpers, initial-state/name/exclude updates, and metadata round-trips across the SDKs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add typed animation and sample handles (<a href="https://github.com/tochiResources/osb-toolkit/commit/1d7d473edee07aa6ae0ec00f3f9cad7737f6912d">#1d7d473</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Return typed animation and sample handles from layer creation, expose animation timing and frame helpers plus sample listing and exclusion, preserve the full sprite command surface, and update SDK docs and tests.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add beatmap and mapset context queries (<a href="https://github.com/tochiResources/osb-toolkit/commit/450c2d2bb70da8c79716cd0b44947960605c752e">#450c2d2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add difficulty-range scaling, timing ticks, beatmap queries and multi-beatmap context management to the SDKs, with tests covering tick generation, difficulty ranges and mapset loading.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expand the beatmap model (<a href="https://github.com/tochiResources/osb-toolkit/commit/2e256e992ab30c61b907e1c1bcb342c1339d2044">#2e256e9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Expose complete beatmap metadata, timing-point details, hit-object fields and slider geometry across parsers, exporters and SDKs, with round-trip coverage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expand parsing, orientation and loop detection across SDKs (<a href="https://github.com/tochiResources/osb-toolkit/commit/045371bf439e3c872926b34b4b4318fda2c3296c">#045371b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Repair remaining language bindings (<a href="https://github.com/tochiResources/osb-toolkit/commit/340b5b7fc32f1940f5a876363b6483dc1b9a007f">#340b5b7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Rename layer clean operation to flush (<a href="https://github.com/tochiResources/osb-toolkit/commit/86cb4f699954c8d166648f95114de79a79f12c20">#86cb4f6</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Renames Layer/Group clean to flush and GroupCleanResult to GroupFlushResult across the contract, runtime bridge, generated SDKs, facades, docs, tests and examples while preserving clean-cut command options.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Rename runtime free to dispose (<a href="https://github.com/tochiResources/osb-toolkit/commit/4c51e8dc994ac7cc4107b758102752ad5ea41246">#4c51e8d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Renames the TypeScript runtime and generator cleanup method to dispose across the native wrapper, SDK clients, tests, examples and authoring docs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Box resolved sprite export units (<a href="https://github.com/tochiResources/osb-toolkit/commit/6b8f92f2e4589e9e628565b764b5b973e22cf3fd">#6b8f92f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Keeps the resolved export item enum small for clippy while preserving the ordered sprite and sample export payloads.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Split TypeScript examples by category (<a href="https://github.com/tochiResources/osb-toolkit/commit/8642a494dd8f284bec2dbd2306a203c84979b8f5">#8642a49</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Organize examples into category folders with one runnable example per file and shared helpers.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Standardize generated client naming (<a href="https://github.com/tochiResources/osb-toolkit/commit/a8384743ed33e01e755f8257b5e6cecde1a23537">#a838474</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Document groups and generated operation descriptions (<a href="https://github.com/tochiResources/osb-toolkit/commit/5c72cf252477ccc22fa5a3b3350410f41e96e8db">#5c72cf2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Adds authored Group usage notes and updated architecture diagrams on top of the regenerated operation and model reference pages.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Extend generated client documentation coverage (<a href="https://github.com/tochiResources/osb-toolkit/commit/c3887c55fdc38df8e9dd0b4e7bb0bd5535104cba">#c3887c5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Validate generated client docs across bindings (<a href="https://github.com/tochiResources/osb-toolkit/commit/aa8360c93c79365320e5408dca60004d41acc9db">#aa8360c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add cross-binding checks for generated client documentation coverage and operation parity.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add cross-language SDK regression coverage (<a href="https://github.com/tochiResources/osb-toolkit/commit/cb3e797112c7d522e3151e727c8a4befd9ff734b">#cb3e797</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Complete the typed Rust 2D primitive clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/74ab51f33c897c9429ea2ede00f25a58908135b0">#74ab51f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add Triangle2d and Mesh2d to the typed Rust clean surface, wire their create requests through the SDK client, and extend the clean 2D scene regression test.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add the 2D mesh scene object (<a href="https://github.com/tochiResources/osb-toolkit/commit/130f9f41543b0ed5bea1f7a37468c8ebf3f71e20">#130f9f4</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Implement Mesh2d in the runtime resolver (triangles to two filled sprites, quads to one, per-face materials), add the mesh leaf and Mesh2d.create to the contract/native bridge, regenerate the 42-tag/154-operation SDKs, expose the TS/C#/Java/Python entries, and add Rust/TS/C#/Java/Python coverage. This closes the supported 2D primitive inventory.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add the 2D triangle scene object (<a href="https://github.com/tochiResources/osb-toolkit/commit/56b2716880138d149a17ecd9d6deff4a7e530897">#56b2716</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Resolve Triangle2d to two filled sprites (including the horizontal-flip flag), add the triangle leaf and Triangle2d.create to the contract/native bridge, regenerate the 41-tag/153-operation SDKs, expose the TS/C#/Java/Python entries, and cover triangle baking in Rust, TypeScript, C#, Java and Python.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expose the 2D line client everywhere (<a href="https://github.com/tochiResources/osb-toolkit/commit/981e9ecb9c02f77ebb0f69472a9653400964bb3a">#981e9ec</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the Line2d typed clean client to the Rust SDK, expose osb.line2d in Java and Python, and extend the Rust clean/Java/Python regression tests. The raw C++ client and every other generated entry already include Line2d.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add the 2D line scene object (<a href="https://github.com/tochiResources/osb-toolkit/commit/2b3859eea000b5242d143a5f59e9755fb2d15207">#2b3859e</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Implement Line2d in the runtime scene resolver, add the line leaf to the 2D wire model with a native create operation, regenerate the 40-tag/152-operation contract and SDKs, expose the TS/C# entry clients, and cover line baking in Rust, TypeScript and C#.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expose sampled flip state on sprites (<a href="https://github.com/tochiResources/osb-toolkit/commit/52b227bf7faedc2b714620927ccd2c2460af7e0e">#52b227b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Restore the C# clean SetAnchor helper (<a href="https://github.com/tochiResources/osb-toolkit/commit/c65ab91ade5c4b094649b9637fed712cdedee416">#c65ab91</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Use generated C# layer and sprite clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/ff724da79c9f359eaef90ad518dbd45ad34cbe4e">#ff724da</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Regenerate SDKs with the scene class surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/1fa046904a0f4ef177cf160cc25ce52999d2bbf8">#1fa0469</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Regenerate the OpenAPI contract, generated models, clean clients, bindings and docs for the expanded scene/object/helper tree. Update the clean emitters for the new tags and the TypeScript/C# collisions, expose the generated classes from both entry surfaces, and add TS/C# regression coverage for scene generation, object parsing and text layout.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Implement the expanded bridge operations (<a href="https://github.com/tochiResources/osb-toolkit/commit/facab11910b543d99b6dd252e3ef2b12827876d5">#facab11</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Implement scene/object factories, generator scene generation and transactions, camera/object state, parser/subdivision/procedural/text operations, math/curve/diagnostics additions, beatmap/control-point values and animation/sample runtime ops. Add native coverage and retire the legacy runtime bakeScene op.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Expose the scene and helper class contract (<a href="https://github.com/tochiResources/osb-toolkit/commit/ade8cabc42c5a80b0525a1267f5559a257392e01">#ade8cab</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add the scene/object value classes, generator factories and transactions, runtime storyboarding classes, helper namespace tags, stateless math, curve flattening, model diagnostics, parser/subdivision/procedural/text operations and state models to the OpenAPI contract. Add contract inventory coverage and native dispatch for the stateless additions.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Complete the 3D scene input model (<a href="https://github.com/tochiResources/osb-toolkit/commit/a9e312bd515ced23cbcf7ea21ad0b06b25b3fc8f">#a9e312b</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Align the remaining SDK bindings (<a href="https://github.com/tochiResources/osb-toolkit/commit/e5ad34553a82ba2236c68bb9b31fa340d56b57d6">#e5ad345</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Update the generated Rust tests and emitters, fix C++ runtime option generation, make Go and Java clean clients handle the new bound Animation and optional sample handles, and regenerate the remaining bindings. All Rust, TypeScript, C#, C++, Python, Go, Java and WASM suites now pass.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Harden storyboards, optimization and SDK bindings (<a href="https://github.com/tochiResources/osb-toolkit/commit/22543b29da9ec64a0d65df03eecaec350d17e3c9">#22543b2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Finalize the scene surface and clean checks (<a href="https://github.com/tochiResources/osb-toolkit/commit/0808bbaaecac7f7695424f3fb98969428a2e3894">#0808bba</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Install wasm toolchain before build (<a href="https://github.com/tochiResources/osb-toolkit/commit/62ed5a26a164ade609d5bdaa6a796c2f04446e9c">#62ed5a2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Add the clean C++ and Rust clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/27dc66ad0e06a152a59d16077a13f847269f5556">#27dc66a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Adopt @tochii/errors for the TS and C# SDKs (<a href="https://github.com/tochiResources/osb-toolkit/commit/50f60763708e080f5debd833decd68e4d76d39fb">#50f6076</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Generated TypeScript runtime errors now extend `TochiResError` and map HTTP statuses to the shared `Api*` codes, and the C# `ApiException` plus `osbTKException` extend `TochiResException`, so codes and categories cross the native bridge unchanged.
- Add generator post-process steps for both languages so regeneration keeps the shared base classes, depend on the published `@tochii/errors` 0.1.11 and `TochiRes.Errors` 0.1.11, and cover the behaviour with SDK tests.
- The C# exception and transport adopt the `osbTK` casing while they are rewired here.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add clean runtime clients for Rust and C++ (<a href="https://github.com/tochiResources/osb-toolkit/commit/82ffc2f4cc57b3d939c5b7dfdc7266d25b016eb6">#82ffc2f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Fold the stateless surface into the Core tag (<a href="https://github.com/tochiResources/osb-toolkit/commit/e929fbb0642dd2ae05fb62ee9698efe8c6301f6d">#e929fbb</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Type the complex C++ clean options (<a href="https://github.com/tochiResources/osb-toolkit/commit/002a9ed567527a0fcffea36c66d730c5f0fbf42d">#002a9ed</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Generate model structs (`ImageCrop`, `ImageOptions`, `RgbaColor`, `Shape`) and JSON serialisers for the C++ clean options that previously took raw JSON strings. `Image.process`, `Imagegen.render_shapes`, `Media.extract_frames` and `Media.encode_video` now accept typed fields; only the contract's free-form values stay strings (command `start_json`/`end_json`, helper `input_json`, `bake3d` `input_json`).
- Cover the new surface in `packages/cpp/test/clean.cpp` and refresh the C++ reference page.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Skip empty clean option models (<a href="https://github.com/tochiResources/osb-toolkit/commit/aeeaa64b3a1e69bdd883319d9b4c6bed425dec91">#aeeaa64</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Normalize osbTK naming (<a href="https://github.com/tochiResources/osb-toolkit/commit/819d711563ea5d9f2adb069138955bf2cccb5bae">#819d711</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Rename the Rust runtime and API types to `OsbTKRuntime` and `OsbTKApi`, and the Java test class to `OsbTKSdkTest`. The C ABI symbols, Python and Go modules, the Java package and the C++ namespace stay lowercase by convention.
- `include/osbtk.h` was updated by hand because cbindgen is not installed locally; regenerate it when the tool is available.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Move osb-server and osb-cli into osb-to-plugin (<a href="https://github.com/tochiResources/osb-toolkit/commit/dfc7ca5868dc90f1047c1e888174c94cf35f2e73">#dfc7ca5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Both crates are host-facing (convert/build jobs, the HTTP API, host artifact packaging and the `osb` CLI), and nothing else in osb-toolkit depends on them. Move them to the sibling repo and drop them from the workspace.
- Also refresh the architecture diagrams so they no longer list the service/CLI as osb-toolkit crates.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Move installer packaging out of osb-toolkit (<a href="https://github.com/tochiResources/osb-toolkit/commit/3fbf5e7b989ba3c0d96227c6bb5b88951f9612d3">#3fbf5e7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Installer layout, manifest, NSIS and license generation now belong to the installer repo. Remove the Rust package module, the `/v1/package` job and the `osb package` subcommand from osb-toolkit; keep only the host artifact packaging (`.aex`/`.ofx.bundle`) in the service.
- This also drops the installer-specific tests and the external `OSBTK_INSTALLER_CLI` bridge.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Move the host generator into osb-to-plugin (<a href="https://github.com/tochiResources/osb-toolkit/commit/462eef0fb47977966269b3abecaba563e8667c6c">#462eef0</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Generate the Go clientkit facade (<a href="https://github.com/tochiResources/osb-toolkit/commit/91dbfc9821a1e8a931973b153cc72223cd9caa0c">#91dbfc9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Derive `osbtk/clientkit` from the contract instead of hand-maintaining it, so the composed clean surface stays in sync with the generated clients. The runtime facade only binds the tags the native runtime exposes (`Generator`, `Audio`); the root positional facades remain hand-written by design.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Scope the Core operations to their tag (<a href="https://github.com/tochiResources/osb-toolkit/commit/00404906be180ed8214c433f98580492171ab010">#0040490</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Split the clean emitters by language (<a href="https://github.com/tochiResources/osb-toolkit/commit/975d99e82cafac7b48ae908bc31414feda1fcb5e">#975d99e</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move the 2k-line `clean.ts` into `scripts/generate-openapi/clean/`: shared contract/option/result helpers, one emitter per SDK language, the Rust clean emitter, and the reference writer, with a barrel `index.ts`.

</details>
</li>
</ul>

#### Go
<ul>
<li>
<details>
<summary>Rename the transport to ClientAPI (<a href="https://github.com/tochiResources/osb-toolkit/commit/f299a6ce01421a29a514e839a6a280198cd94010">#f299a6c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The generated APIClient/NewAPIClient are renamed to ClientAPI/NewClientAPI by the Go post-processor, freeing the plain Client name. The hand-written bridge constructor is Client again.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add the composed clean-client surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/75235cae1adb37432f21a9e4f08605de55cdf6fb">#75235ca</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The root package cannot import its generated client subpackages (they import the root models), so osbtk/clientkit composes the clean clients and binds Layer/Sprite handles. Go clean clients stay options-only; the bridge constructor is now NewClient so the generated APIClient name stays free of collisions.

</details>
</li>
</ul>

#### Java
<ul>
<li>
<details>
<summary>Wire the public entry to the clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/0dc07019f8d46be34b0323bcb4d77329ef1fce34">#0dc0701</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The stateless libraries and the runtime generator/audio now delegate to the generated clean clients; the effect facade and the command/keyframe helper namespaces stay hand-written. Tests use the unwrapped clean signatures.

</details>
</li>
</ul>

#### Python
<ul>
<li>
<details>
<summary>Wire the public entry to the clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/f0837c587c0357efff87dbd4b2c7c981ccaea6db">#f0837c5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- `osb` now composes the generated clean clients; only the effect runtime, the parsing/command helpers, the 3D bake and the shared helpers stay hand-written. Tests use the unwrapped clean signatures.

</details>
</li>
</ul>

#### Csharp
<ul>
<li>
<details>
<summary>Wire the public entry to the clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/b77b07dccd96cda18158cf947fe288c174a839bd">#b77b07d</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Drop the converter pages and sibling-repo references (<a href="https://github.com/tochiResources/osb-toolkit/commit/e1304b1e0a99772cba2a061bc26c1b305e6f8121">#e1304b1</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Remove the CLI and C#-subset pages and stop pointing the guide, home page and architecture diagram at the sibling host-generator repo. The system diagram now covers only the toolkit's own crates and SDKs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Map clean options and document the Rust/C++ surfaces (<a href="https://github.com/tochiResources/osb-toolkit/commit/98b98bea9002d9a03f24cfb79776f700580aaf94">#98b98be</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Generate the SDK reference from the clean surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/6c92941c8b1b736655fe1c0ed21e00ea4fec18c2">#6c92941</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Apply the v3 formatter (<a href="https://github.com/tochiResources/osb-toolkit/commit/832a326d0975a3d3624a13c2a6de5e51bb50fd81">#832a326</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Oxfmt from the v3 toolchain reformats the source, scripts and docs.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Reformat with the v2 toolchain (<a href="https://github.com/tochiResources/osb-toolkit/commit/98426d4a710db15e343aa330c7f712a0347e4f0d">#98426d4</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Cover the clean structured helper input in C# and Java (<a href="https://github.com/tochiResources/osb-toolkit/commit/2caa25a1f42d57a405065171e5b0fcbd09e10913">#2caa25a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Expose the generated clean `Helpers` client on the C# and Java entry points and assert that `HelperOptions.Input` accepts a structured keyframe channel, matching the Python/Go/Rust coverage.

</details>
</li>
</ul>
- Exercise void clean results in Go ([#9d124f8](https://github.com/tochiResources/osb-toolkit/commit/9d124f8) by [T0chi](https://github.com/T0chi))
- Cover clean result unwrapping ([#29dae0d](https://github.com/tochiResources/osb-toolkit/commit/29dae0d) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Cover the handle-bound clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/0d78ffc52c9f432af6a0d9b0f541e7fd6c391913">#0d78ffc</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Exercise the generated clean Layer/Sprite injection and options types from TypeScript, Python, Java and Go.

</details>
</li>
</ul>

#### Codegen
<ul>
<li>
<details>
<summary>Guard against empty clean option models (<a href="https://github.com/tochiResources/osb-toolkit/commit/c35dedeff40be37687ceba532a6ff3a2556d0a85">#c35dede</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Move the package pack and test config into toolchain.vite (<a href="https://github.com/tochiResources/osb-toolkit/commit/2fd5387ed137edd4931f64d365f17a7c1929e47f">#2fd5387</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move the standalone `tsdown.config.ts` (pack) and `vitest.config.ts` (test) options into each workspace's `dbx.config.ts` and let sync generate the corresponding `vite.config.ts` shims. Run `vp pack` / `vp test run` from the package scripts, and ignore the generated workspace shims in the formatter.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Migrate the dbx config to v3 (<a href="https://github.com/tochiResources/osb-toolkit/commit/ed770379c70ca8ea3a1c621e3bb3f712749bdd1f">#ed77037</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Let the v3 sync migrate the config: include `DEFAULT_FMT_IGNORE_PATTERNS`, seed `tsconfig.workspaces.json`, write the `.vite-hooks` dispatcher instead of husky, and stop managing the standalone `.oxfmtrc.json` / `.oxlintrc.json` in Vite+ mode.
- Ignore the managed `commitlint.config.mjs` in the formatter so sync and check stay stable, and regenerate the workflows, commitlint config and editor settings for v3.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Ignore generated paths in the formatter (<a href="https://github.com/tochiResources/osb-toolkit/commit/209f1e94cfe29f30832e0549b390680234cb98e3">#209f1e9</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Define only the `ignorePatterns` option under `fmt.oxc`, keeping the previous default ignore list, so the generated and toolchain-managed trees stay out of the formatter.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Use the toolchain formatter and linter defaults (<a href="https://github.com/tochiResources/osb-toolkit/commit/87d3b1efd85765378b39849cb6267143e9b07a8d">#87d3b1e</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Drop the custom `vite.fmt`/`vite.lint` options and the hand-maintained formatter/linter settings. Enabling `fmt`/`lint` with `oxc: true` and `vscode: true` uses the toolchain defaults instead.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Finish the toolchain v2 config migration (<a href="https://github.com/tochiResources/osb-toolkit/commit/1b802f77fda6ddef3fc3ee4a535304d3750a9728">#1b802f7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Keep the custom formatter/linter options in `vite.fmt`/`vite.lint` — that is the Vite+ config `dbx fmt`/`dbx lint`/`dbx check` actually load — and use the new `fmt.vscode`/`lint.vscode` sections only for editor defaults. Dropping `vite` left `vp check` on its defaults and flagged 380 generated files.
- Regenerate the 2.3.4 workflows, the Oxc configs, editor settings (including the docs workspace) and the manifest, and drop the extra recursive sync step now that the generated workflow already runs `--recursive`.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Migrate the dbx config to v2 (<a href="https://github.com/tochiResources/osb-toolkit/commit/c3d48a821ce1f1e9609f232937e458c45ce0c1f9">#c3d48a8</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Add dbx and Vite+ configuration (<a href="https://github.com/tochiResources/osb-toolkit/commit/16fd1d386dc273664914b17f2a583bf78c350ef7">#16fd1d3</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Add package manifest and lockfile (<a href="https://github.com/tochiResources/osb-toolkit/commit/f1e017748041816ad029d74cb0ebf3eda2ff5af7">#f1e0177</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Add generated GitHub workflows (<a href="https://github.com/tochiResources/osb-toolkit/commit/ea6409a1c028a6b16dbd465b9fc75330f45c58e7">#ea6409a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Prune stale workspace config and commit scopes (<a href="https://github.com/tochiResources/osb-toolkit/commit/e0d8d70e8016b2f62f477960c34b4771f650bef8">#e0d8d70</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Delete the leftover `tsconfig.monorepo.json` and drop the generate/host package paths and commit scopes that moved out of this repo, then resync the managed files with `dbx sync`.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Drop the stale Tauri app references from osb-toolkit (<a href="https://github.com/tochiResources/osb-toolkit/commit/fdf93915956347edc3b0fe1ae031e7ec7ea9a67e">#fdf9391</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- osb-toolkit has no desktop app; the Tauri client lives in osb-to-plugin and the installer GUI lives in the installer repo. Remove the `apps/*` workspace entry, the `dev:client`/`w:client` scripts, the remaining stale host-app scripts, and the Tauri ignore patterns.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Relicense osb-toolkit as MIT (<a href="https://github.com/tochiResources/osb-toolkit/commit/e672bc7daf19908d0123e607c4fc747605836784">#e672bc7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- The host plug-in generator and its shared types now live in osb-to-plugin, so the remaining engine, contract and SDK code no longer needs the BSD-3-Clause OpenFX compatibility default. Update the LICENSE, Cargo/npm/ Python metadata, README and the OpenAPI document, and make the installer default MIT while keeping BSD-3-Clause selectable.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Revise README with development updates and notes (<a href="https://github.com/tochiResources/osb-toolkit/commit/c7cf4a7b555678866c575f2c23648130edae06e6">#c7cf4a7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- **Signed-off-by:** Victor Sango <34287213+T0chi@users.noreply.github.com>

</details>
</li>
</ul>
- Clean nested build outputs ([#f6b254c](https://github.com/tochiResources/osb-toolkit/commit/f6b254c) by [T0chi](https://github.com/T0chi))
- Remove the AE host tools ([#9b55555](https://github.com/tochiResources/osb-toolkit/commit/9b55555) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Bootstrap repository metadata and ignores (<a href="https://github.com/tochiResources/osb-toolkit/commit/8b4b35ca76e045a409182f06d844d0172d73408c">#8b4b35c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Adopt the stable v3 toolchain and Vite+ tooling (<a href="https://github.com/tochiResources/osb-toolkit/commit/66c391883b54cd7389186fd6ab5e2b3b7e4e6493">#66c3918</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move to `@deltabox/toolchain` 3.0.0 and `vite-plus` 1.10.0, and drop the standalone `vite`, `vitest`, `tsdown` and `unrun` dependencies in favour of the `vp` commands.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Upgrade the deltabox toolchain to v3 (<a href="https://github.com/tochiResources/osb-toolkit/commit/8fb29c21736493c022fcff18f4c6e70fdcd35fac">#8fb29c2</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move to the `3.0.0-beta.25` pre-release, bump `vite-plus` to 1.9.0, drop the husky dependency in favour of `vp hooks enable`, and raise the Node engine to the v3 range.

</details>
</li>
</ul>
- Bump the deltabox toolchain to 2.3.4 ([#ba3cf1f](https://github.com/tochiResources/osb-toolkit/commit/ba3cf1f) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Upgrade the deltabox toolchain to v2 (<a href="https://github.com/tochiResources/osb-toolkit/commit/6fdcffcd7146cb0ba7742c7b1a0a8d591ea2cba9">#6fdcffc</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Move `@deltabox/toolchain` to 2.1.1, activate husky from `postinstall` (Yarn Berry never runs `prepare`) and make `dbx:sync` recursive so every workspace config is refreshed.

</details>
</li>
</ul>

#### Codegen
<ul>
<li>
<details>
<summary>Regenerate the C ABI header with cbindgen (<a href="https://github.com/tochiResources/osb-toolkit/commit/3f899e5789896bd5217b6db7472395494064654c">#3f899e5</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Derive the C++ clean clients from the contract (<a href="https://github.com/tochiResources/osb-toolkit/commit/f883efb43109eafe3d14cd52f1f67e1df4d0442f">#f883efb</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Replace the template copy with `emitCppClean` in `clean/cpp.ts`, which reads the OpenAPI contract like the Rust emitter. It generates the `<X>Options` structs, method signatures, docs and the composed `Client`, maps contract models to `sdk::*` types, and keeps JSON-string fields for the complex requests the hand-written C++ SDK already accepts as JSON.
- Delete the now-unused C++ clean template and point the C++ generator stage at the emitter. `packages/cpp/test/clean.cpp` remains the acceptance test.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Generate the C++ and Rust clean clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/a717af1796201a357524cc665c98d066a5859cb4">#a717af1</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Rust emits its clean module directly from the contract (options, classes and clean::Client) and the tests move to an integration test. C++ gets a generator that writes `osbtk_clean.hpp` from a maintained template, since the C++ SDK has no OpenAPI generator stage.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Map free-form option properties to objects (<a href="https://github.com/tochiResources/osb-toolkit/commit/5a1a769a0e406309a6239a6b845a6df198ff1520">#5a1a769</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Untyped request properties (e.g. `HelperOptions.input`) now map to `object`/`Any`/`Object`/`interface{}` instead of string, so the clean helper clients accept structured input. String properties keep their explicit case. Adds Python and Go coverage with a structured helper payload.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Document the clean client classes (<a href="https://github.com/tochiResources/osb-toolkit/commit/987be9c7ecf01c2d82f832a82cb7a36e3709ab40">#987be9c</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Each generated clean class now carries a class-level doc block in its language-native form. Go already had the class comment.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Document clean accessors and parameters (<a href="https://github.com/tochiResources/osb-toolkit/commit/a52699aabdc4556d9ca8c02c70dc6b5dc3736743">#a52699a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Every clean client method now carries a language-native doc block: the summary, one entry per positional/options parameter, and the unwrapped return description. This applies to TypeScript JSDoc, C# XML docs, Python docstrings, Java Javadoc and Go comments.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Order overloads by arity for every option (<a href="https://github.com/tochiResources/osb-toolkit/commit/143e06a421491032bdce2288ea56ed5e5148cba0">#143e06a</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Emit one positional overload per arity from the required count to the full option set, ordered smallest-first, with the options form last. Remove the eight-property cutoff so every options-based operation gets the convenience surface.

</details>
</li>
</ul>
- Remove the unused result-type helper ([#eb422d4](https://github.com/tochiResources/osb-toolkit/commit/eb422d4) by [T0chi](https://github.com/T0chi))
<ul>
<li>
<details>
<summary>Unwrap clean result wrappers (<a href="https://github.com/tochiResources/osb-toolkit/commit/572dcc02b753c6a78249b77e0eac2b4a08e2036d">#572dcc0</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Return ordinary values from the clean clients (void for OkResult, numbers/strings/booleans and optional points for the other single-field result wrappers) across all SDKs, and adapt the TypeScript effect runtime to the new signatures.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Add positional overloads for clean options (<a href="https://github.com/tochiResources/osb-toolkit/commit/3c0d41f8e7df9cb01de2c4e5459605cff5c50002">#3c0d41f</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Methods whose clean options have fewer than eight properties also accept the individual values positionally, so the generated clients stay convenient without hand-written wrappers.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Split clean clients by runtime core and libraries (<a href="https://github.com/tochiResources/osb-toolkit/commit/e26bdccacbe221cff8d7d1162c02c2b7c72660ee">#e26bdcc</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Mirror the TypeScript layout in C#, Python, Java and Go: runtime, core and library packages with shared options, plus gofmt for generated Go.

</details>
</li>
</ul>
<ul>
<li>
<details>
<summary>Generate clean options and handle-bound clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/9831bdaee7fec91398de71389c43e184403c0b1e">#9831bda</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Make the clean clients the primary TypeScript surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/f8732cb4933dae3ba1bd99b8c27015177ab8c649">#f8732cb</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Wire the runtime and Core entries to the generated clean clients, bind layers/sprites through the runtime, and move the authoring tests to the clean overloads.

</details>
</li>
</ul>

</details>
