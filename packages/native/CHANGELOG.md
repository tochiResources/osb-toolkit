# Changelog

## 0.3.0 (December 2026)

<!-- release:start -->

<details>
<summary>Bug fixes</summary>

#### Codegen
- Retire wire aliases and repair C++ clean clients ([#586ba93](https://github.com/tochiResources/osb-toolkit/commit/586ba93) by [T0chi](https://github.com/T0chi))

</details>

<!-- release:end -->


## 0.2.0 (December 2026)

<details>
<summary>New features</summary>

#### Codegen
- Add packages/native/src ([#6da133e](https://github.com/tochiResources/osb-toolkit/commit/6da133e) by [T0chi](https://github.com/T0chi))
- Add packages/native ([#00f7882](https://github.com/tochiResources/osb-toolkit/commit/00f7882) by [T0chi](https://github.com/T0chi))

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

</details>

<details>
<summary>Tests</summary>

#### Codegen
- Add packages/native/tests ([#9a16ca9](https://github.com/tochiResources/osb-toolkit/commit/9a16ca9) by [T0chi](https://github.com/T0chi))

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
