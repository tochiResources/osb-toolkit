# osbTK

**Typed SDKs for building osu! storyboards, generated from a shared OpenAPI contract.**

[![license: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](./LICENSE)
[![CI](https://github.com/tochiResources/osb-toolkit/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/tochiResources/osb-toolkit/actions/workflows/ci.yml)
[![docs](https://img.shields.io/badge/docs-osbtk.tochi.moe-blue)](https://osbtk.tochi.moe)

osu! Storyboarding Toolkit provides useful tools for storyboarding in C#, Java, Python, JS/TS, Go, WASM, Rust, and C++.

**Read the full documentation, guides, examples and API reference at
[osbtk.tochi.moe](https://osbtk.tochi.moe).**

---

<details>
<summary><strong>Table of contents</strong></summary>

- [osbTK](#osbtk)
  - [Features](#features)
  - [SDKs](#sdks)
  - [Documentation](#documentation)
  - [Development](#development)
  - [License](#license)

---

</details>

<a name="features"></a>

<details>
<summary><strong>Features</strong></summary>

- **One contract, eight SDKs**
- **Storyboarding runtime**
- **2D and 3D**
- **Beatmaps and timing**
- **Media and export**
- **Fast by default**
- **Examples and benchmarks**

See the [documentation](https://osbtk.tochi.moe) for the complete feature set and
guides.

---

</details>

## SDKs

See the [SDK reference](https://osbtk.tochi.moe/reference/sdk/) for the complete API.

| SDK                     | Package                                                 |
| ----------------------- | ------------------------------------------------------- |
| C#                      | `tochiRes.osbTK`                                        |
| Java                    | `moe.tochi:osbtk-sdk`                                   |
| Python                  | `osbtk-sdk`                                             |
| Go                      | `github.com/tochiResources/osb-toolkit/packages/go/osb` |
| Rust                    | `osb-sdk`                                               |
| C++                     | `osbtk` (header-only)                                   |
| JavaScript / TypeScript | `@tochii/osb-sdk-js`                                    |
| WebAssembly             | `@tochii/osb-sdk-wasm`                                  |

## Documentation

Everything beyond installation and quick links lives on the website:

- **Guides:** [Getting started](https://osbtk.tochi.moe/getting-started) ·
  [Authoring and exporting](https://osbtk.tochi.moe/authoring) ·
  [How it works](https://osbtk.tochi.moe/how-it-works)
- **Examples:** [Runnable examples](https://osbtk.tochi.moe/examples/) ·
  [`examples/`](./examples)
- **Reference:** [SDK reference](https://osbtk.tochi.moe/reference/sdk/) ·
  [Benchmarks](https://osbtk.tochi.moe/benchmarks) ·
  [Error codes](https://osbtk.tochi.moe/reference/errors)
- **Downloads:** [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest)

## Development

Requires Node.js 22.22+ (or 24.11+), Yarn 4, Rust, and the toolchains needed for
the SDKs you want to test (see [CI](./.github/workflows/ci.yml)).

```sh
corepack enable
yarn install
yarn build:packages
yarn typecheck
yarn test
```

Use `yarn openapi` to regenerate the contract and all SDKs, and
`yarn build:all` to build packages and staged SDK artifacts. See the
[development guide](https://osbtk.tochi.moe/getting-started) for build profiles
and the full command list.

## License

MIT. See [LICENSE](./LICENSE) and [THIRD_PARTY_NOTICES.md](./THIRD_PARTY_NOTICES.md).
