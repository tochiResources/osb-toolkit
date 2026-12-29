# osbtk-sdk

[![version](https://img.shields.io/badge/version-0.17.0-blue)](https://github.com/tochiResources/osb-toolkit/releases/latest)
[![license: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](../../LICENSE)
[![docs](https://img.shields.io/badge/docs-osbtk.tochi.moe-blue)](https://osbtk.tochi.moe)

Typed Python SDK for osu! storyboarding, generated from the shared osbTK OpenAPI
contract and running on the native `osb_native` library.

Full documentation, guides, examples and the API reference live at
[osbtk.tochi.moe](https://osbtk.tochi.moe).

<details>
<summary><strong>Table of contents</strong></summary>

- [osbtk-sdk](#osbtk-sdk)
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
- Scoped `create_storyboard` runtime helper and typed models/clients
- Bundled native library for Windows, Linux and macOS targets

</details>

## Install

```sh
pip install osbtk-sdk
```

Requires Python 3.10+. The wheel includes the native library for supported
platforms; this repository's
[`examples/python`](../../examples/python) shows runnable usage from a checkout.

## Documentation

- **Website:** [osbtk.tochi.moe](https://osbtk.tochi.moe)
- **Getting started:** [osbtk.tochi.moe/getting-started](https://osbtk.tochi.moe/getting-started)
- **Examples:** [osbtk.tochi.moe/examples](https://osbtk.tochi.moe/examples/)
- **SDK reference:** [osbtk.tochi.moe/reference/sdk](https://osbtk.tochi.moe/reference/sdk/)
- **Downloads:** [Latest release](https://github.com/tochiResources/osb-toolkit/releases/latest)

## License

MIT. See [LICENSE](../../LICENSE).
