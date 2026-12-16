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

<!-- release:end -->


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

</details>

<details>
<summary>Bug fixes</summary>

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

</details>

<details>
<summary>Refactors</summary>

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
<summary>Move the host generator into osb-to-plugin (<a href="https://github.com/tochiResources/osb-toolkit/commit/462eef0fb47977966269b3abecaba563e8667c6c">#462eef0</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<ul>
<li>
<details>
<summary>Generate the SDK reference from the clean surface (<a href="https://github.com/tochiResources/osb-toolkit/commit/6c92941c8b1b736655fe1c0ed21e00ea4fec18c2">#6c92941</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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

</details>

<details>
<summary>Chores</summary>

#### Deps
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

</details>
