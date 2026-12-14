# Changelog

## 0.9.0 (December 2026)

<!-- release:start -->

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

<!-- release:end -->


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

#### Client
- Add packages/sdk/src/core ([#7c8b86e](https://github.com/tochiResources/osb-toolkit/commit/7c8b86e) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/client/helpers (part 2) ([#70d0ee5](https://github.com/tochiResources/osb-toolkit/commit/70d0ee5) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/client/helpers (part 1) ([#548e38a](https://github.com/tochiResources/osb-toolkit/commit/548e38a) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/client ([#8715e1e](https://github.com/tochiResources/osb-toolkit/commit/8715e1e) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src ([#12bfdb8](https://github.com/tochiResources/osb-toolkit/commit/12bfdb8) by [T0chi](https://github.com/T0chi))
- Add packages/sdk ([#f231a1b](https://github.com/tochiResources/osb-toolkit/commit/f231a1b) by [T0chi](https://github.com/T0chi))

</details>

<details>
<summary>Bug fixes</summary>

#### Codegen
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

- Strip internal references from source comments ([#c19acc2](https://github.com/tochiResources/osb-toolkit/commit/c19acc2) by [T0chi](https://github.com/T0chi))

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
<summary>Tests</summary>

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

#### Client
- Add packages/sdk/tests ([#2db42b1](https://github.com/tochiResources/osb-toolkit/commit/2db42b1) by [T0chi](https://github.com/T0chi))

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
<summary>Migrate the dbx config to v2 (<a href="https://github.com/tochiResources/osb-toolkit/commit/c3d48a821ce1f1e9609f232937e458c45ce0c1f9">#c3d48a8</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Relicense osb-toolkit as MIT (<a href="https://github.com/tochiResources/osb-toolkit/commit/e672bc7daf19908d0123e607c4fc747605836784">#e672bc7</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Adopt the stable v3 toolchain and Vite+ tooling (<a href="https://github.com/tochiResources/osb-toolkit/commit/66c391883b54cd7389186fd6ab5e2b3b7e4e6493">#66c3918</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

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
<summary>Generate clean options and handle-bound clients (<a href="https://github.com/tochiResources/osb-toolkit/commit/9831bdaee7fec91398de71389c43e184403c0b1e">#9831bda</a> by <a href="https://github.com/T0chi">T0chi</a>)</summary>

- Add clean &lt;X&gt;Options types without binding props and make the generated Layer/Sprite classes own their handles across TypeScript, C#, Python, Java and Go.

</details>
</li>
</ul>
- Generate the TypeScript clean client ([#23cea42](https://github.com/tochiResources/osb-toolkit/commit/23cea42) by [T0chi](https://github.com/T0chi))
- Regenerate the protected TS transport ([#d411c54](https://github.com/tochiResources/osb-toolkit/commit/d411c54) by [T0chi](https://github.com/T0chi))
- Refresh generated clients ([#04cddd7](https://github.com/tochiResources/osb-toolkit/commit/04cddd7) by [T0chi](https://github.com/T0chi))

#### Client
- Add packages/sdk/src/lib/models (part 16) ([#b568539](https://github.com/tochiResources/osb-toolkit/commit/b568539) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 15) ([#582571a](https://github.com/tochiResources/osb-toolkit/commit/582571a) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 14) ([#e0cca40](https://github.com/tochiResources/osb-toolkit/commit/e0cca40) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 13) ([#29eabdd](https://github.com/tochiResources/osb-toolkit/commit/29eabdd) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 12) ([#14f5b27](https://github.com/tochiResources/osb-toolkit/commit/14f5b27) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 11) ([#eda0615](https://github.com/tochiResources/osb-toolkit/commit/eda0615) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 10) ([#cdfab2b](https://github.com/tochiResources/osb-toolkit/commit/cdfab2b) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 9) ([#25c9f66](https://github.com/tochiResources/osb-toolkit/commit/25c9f66) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 8) ([#ff9fa37](https://github.com/tochiResources/osb-toolkit/commit/ff9fa37) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 7) ([#07e859c](https://github.com/tochiResources/osb-toolkit/commit/07e859c) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 6) ([#3cfe64c](https://github.com/tochiResources/osb-toolkit/commit/3cfe64c) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 5) ([#d83a339](https://github.com/tochiResources/osb-toolkit/commit/d83a339) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 4) ([#9b3e636](https://github.com/tochiResources/osb-toolkit/commit/9b3e636) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 3) ([#1f94646](https://github.com/tochiResources/osb-toolkit/commit/1f94646) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 2) ([#526a13e](https://github.com/tochiResources/osb-toolkit/commit/526a13e) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/models (part 1) ([#2809ad7](https://github.com/tochiResources/osb-toolkit/commit/2809ad7) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/api (part 3) ([#72ae6bb](https://github.com/tochiResources/osb-toolkit/commit/72ae6bb) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/api (part 2) ([#a696c36](https://github.com/tochiResources/osb-toolkit/commit/a696c36) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib/api (part 1) ([#c6c7327](https://github.com/tochiResources/osb-toolkit/commit/c6c7327) by [T0chi](https://github.com/T0chi))
- Add packages/sdk/src/lib ([#4a2d460](https://github.com/tochiResources/osb-toolkit/commit/4a2d460) by [T0chi](https://github.com/T0chi))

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
