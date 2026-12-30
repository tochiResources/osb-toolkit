# `@tochii/osb-sdk-wasm`

[![version](https://img.shields.io/badge/version-0.20.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest)
[![license: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](../../LICENSE)
[![docs](https://img.shields.io/badge/docs-osbtk.tochi.moe-blue)](https://osbtk.tochi.moe)

WebAssembly runtime and generated stateless API for osbTK, shared by the
TypeScript SDK and usable directly from Node and browser-capable hosts.

Full documentation, guides, examples and the API reference live at
[osbtk.tochi.moe](https://osbtk.tochi.moe).

<details>
<summary><strong>Table of contents</strong></summary>

- [`@tochii/osb-sdk-wasm`](#tochiiosb-sdk-wasm)
    - [Features](#features)
    - [Install](#install)
    - [Documentation](#documentation)
    - [License](#license)

</details>

<details>
<summary><strong>Features</strong></summary>

- WebAssembly 1.0 (MVP) runtime for Node `>=22.5.0` and Adobe CEP hosts
- Synchronous and async WASM initialization entry points (`/runtime`, `/node`,
  `/browser`, `/async`, `/async/node`, `/async/browser`, `/types/*`)
- Node, browser and in-memory filesystem hosts
- Generated stateless clients for storyboard, media, parsing and image APIs
- ESM and CommonJS builds with TypeScript declarations

</details>

## Install

```sh
npm install @tochii/osb-sdk-wasm
```

Import from `@tochii/osb-sdk-wasm` (runtime), `/node`, `/browser`, `/async`,
`/types` or the type-only subpaths. See the
[documentation](https://osbtk.tochi.moe/getting-started) for entry points,
browser WASM loading and custom host paths.

## Documentation

- **Website:** [osbtk.tochi.moe](https://osbtk.tochi.moe)
- **Getting started:** [osbtk.tochi.moe/getting-started](https://osbtk.tochi.moe/getting-started)
- **Examples:** [osbtk.tochi.moe/examples](https://osbtk.tochi.moe/examples/)
- **SDK reference:** [osbtk.tochi.moe/reference/sdk](https://osbtk.tochi.moe/reference/sdk/)
- **Changelog:** [CHANGELOG.md](./CHANGELOG.md)
- **Downloads:** [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest)

## License

MIT. See [LICENSE](../../LICENSE).
