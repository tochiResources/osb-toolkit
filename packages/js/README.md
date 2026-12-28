# `@tochii/osb-sdk-js`

[![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest)
[![license: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](../../LICENSE)
[![docs](https://img.shields.io/badge/docs-osbtk.tochi.moe-blue)](https://osbtk.tochi.moe)

TypeScript/JavaScript SDK for osu! storyboarding, powered by the shared Rust
engine through WebAssembly, with an optional native FFI entry point.

Full documentation, guides, examples and the API reference live at
[osbtk.tochi.moe](https://osbtk.tochi.moe).

<details>
<summary><strong>Table of contents</strong></summary>

- [`@tochii/osb-sdk-js`](#tochiiosb-sdk-js)
    - [Features](#features)
    - [Install](#install)
    - [Documentation](#documentation)
    - [License](#license)

</details>

<details>
<summary><strong>Features</strong></summary>

- 2D/3D storyboard runtime, layers, sprites, text, scenes, worlds and commands
- Beatmap loading, timing queries, hit objects and slider positions
- `.osb` parsing, diagnostics, optimization and export
- Image processing, SQLite, After Effects interop and video export
- ESM and CommonJS builds for Node, browser and Adobe CEP hosts
- Synchronous WASM bridge and optional native FFI transport

</details>

## Install

```sh
npm install @tochii/osb-sdk-js
```

Use `@tochii/osb-sdk-js` for the default WASM entry point, or `/native` with
the shared `osb_native` library (the one every native osbTK SDK uses) for
native FFI. Other entry points cover
async WASM loading and Node or browser IO hosts; see the
[documentation](https://osbtk.tochi.moe/getting-started) for all entry points,
native installation and progress callbacks.

## Documentation

- **Website:** [osbtk.tochi.moe](https://osbtk.tochi.moe)
- **Getting started:** [osbtk.tochi.moe/getting-started](https://osbtk.tochi.moe/getting-started)
- **Examples:** [osbtk.tochi.moe/examples](https://osbtk.tochi.moe/examples/)
- **SDK reference:** [osbtk.tochi.moe/reference/sdk](https://osbtk.tochi.moe/reference/sdk/)
- **Changelog:** [CHANGELOG.md](./CHANGELOG.md)
- **Downloads:** [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest)

## License

MIT. See [LICENSE](../../LICENSE).
