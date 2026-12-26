<div align="center">

# osbTK

**Typed SDKs for building osu! storyboards, powered by a shared Rust engine.**

</div>

[![license: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](./LICENSE)
[![CI](https://github.com/tochiResources/osb-toolkit/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/tochiResources/osb-toolkit/actions/workflows/ci.yml)
[![docs](https://img.shields.io/badge/docs-osbtk.tochi.moe-blue)](https://osbtk.tochi.moe)
[![latest release](https://img.shields.io/github/v/release/tochiResources/osb-toolkit)](https://github.com/tochiResources/osb-toolkit/releases/latest)

osbTK is a storyboard authoring, processing and export toolkit for osu!. Every
SDK is generated from one OpenAPI 3.1 contract and reaches the same Rust engine,
so C#, Java, Python, Go, Rust, C++, JavaScript/TypeScript and WebAssembly share
one behavior and one storyboard model.

**Read the full documentation, guides, examples and API reference at
[osbtk.tochi.moe](https://osbtk.tochi.moe).**

---

<details>
<summary><strong>Table of contents</strong></summary>

- [osbTK](#osbtk)
  - [SDKs](#sdks)
  - [Features](#features)
  - [Documentation](#documentation)
  - [Development](#development)
  - [License](#license)

---

</details>

<details>
<summary><strong>Features</strong></summary>

- **One contract, eight SDKs** — generated models and clients over a shared
  OpenAPI 3.1 bridge.
- **Storyboarding runtime** — layers, sprites, groups, animations, samples,
  commands, loops/triggers and deterministic RNG.
- **2D and 3D** — scene values, nodes, cameras, worlds, timelines, Sprite2d and
  Sprite3d authoring plus scene baking.
- **Beatmaps and timing** - `.osu` parsing/loading, mapset context, hit objects,
  multi-segment slider geometry, `Beatmap.hitsounds` timelines and generator
  timing queries.
- **Media and export** - `.osb` parsing/optimization/diagnostics, image
  processing, SQLite and After Effects interop, and storyboard video/GIF/frame
  export with gameplay hit objects, follow points, autopilot cursors, skins and
  hitsounds.
- **Fast by default** — a native Rust engine with WebAssembly for browser and
  Node hosts, native FFI for in-process calls, and transactional runtimes.
- **Examples and benchmarks** — runnable examples for every SDK and a shared
  benchmark suite under [`examples/`](./examples).

See the [documentation](https://osbtk.tochi.moe) for the complete feature set and
guides.

---

</details>

## SDKs

All SDK packages share version `0.17.0` and are built from the same contract. See
the [SDK reference](https://osbtk.tochi.moe/reference/sdk/) for the complete API.

| SDK | Package | Version | Download |
| --- | --- | --- | --- |
| C# | `tochiRes.osbTK` | [![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest) | [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest) |
| Java | `moe.tochi:osbtk-sdk` | [![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest) | [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest) |
| Python | `osbtk-sdk` | [![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest) | [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest) |
| Go | `github.com/tochiResources/osb-toolkit/packages/go/osb` | [![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest) | [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest) |
| Rust | `osb-sdk` | [![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest) | [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest) |
| C++ | `osbtk` (header-only) | [![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest) | [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest) |
| JavaScript / TypeScript | `@tochii/osb-sdk-js` | [![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest) | [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest) |
| WebAssembly | `@tochii/osb-sdk-wasm` | [![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest) | [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest) |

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
