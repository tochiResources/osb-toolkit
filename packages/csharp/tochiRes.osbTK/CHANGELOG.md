# Changelog

## 0.16.2 (December 2026)

<!-- release:start -->

<details>
<summary>Styles</summary>

#### Rust
- Reformat `factory_request!` calls with rustfmt 1.11 ([#b4a8b65](https://github.com/tochiResources/osb-toolkit/commit/b4a8b65) by [T0chi](https://github.com/T0chi))

</details>

<!-- release:end -->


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
