# osu! Storyboarding Toolkit

> Still in early development phase.
>
> - The architecture can be seen in the mermaid files at [docs/architecture/](./docs/architecture).

SDKs that provides useful tools for osu! storyboarding development in `C#`, `Java`, `JS`/`TS`, `WASM`, `Go`, `Rust`, `Python`, and `C++`.

See the full docs at [osbtk.tochi.moe/docs](https://osbtk.tochi.moe/docs).

> Docs not live yet.

## Projects using osbTK

- [AeToOsb](https://github.com/tochiResources/AeToOsb)
- [AeBrew](https://github.com/tochiResources/AeBrew)

## SDKs

| Language | Package                      |
| -------- | ---------------------------- |
| C#       | `tochiRes.osbTK`             |
| JS/TS    | `@tochii/osb-sdk-js`         |
| WASM     | `@tochii/osb-sdk-wasm`       |
| Python   | `osbtk`                      |
| Go       | `packages/go/osb`            |
| Java     | `moe.tochi.osbtk`            |
| C++      | `packages/cpp` (header-only) |
| Rust     | `osb-sdk`                    |

The SDKs are generated from one OpenAPI 3.1 contract ([packages/openapi/osbtk.openapi.json](packages/openapi/osbtk.openapi.json)).

The SDK packages live in `packages/` (`packages/js`, `packages/wasm`, `packages/csharp`, `packages/cpp`, `packages/go`, `packages/java`, `packages/python`, `packages/openapi`), and the generated TypeScript output uses `packages/js/src/generated/`. See [docs/authoring.md](./docs/authoring.md#generated-package-and-category-layout) for the category-folder layout and namespace rules.

The SDK clients use a small per-language interceptor that routes them to the native JSON bridge (`osbtk_exec` / `osbtk_runtime_exec`); byte-carrying IO operations use the raw binary transport (`osbtk_exec_blob` / `exec_blob` / `execBlob`) so payloads never round-trip as JSON number arrays.

TypeScript, C#, Java, Python and C++ expose positional overloads for required
fields (and keep the `<X>Options` forms); Go and Rust cannot overload, so they
provide positional `New<X>Options(...)` / `Options::new(...)` constructors and
`Into` conversions alongside their options types. Go also exposes scoped
helper variants such as `CreateStoryboardWithSize(width, height, callback)`.

## Platforms

The native SDKs (C#, Java, Python, Go, C++) load the `osb_native` library built
for each target, and their packages ship it for every target below, so a 32-bit
app picks the 32-bit library:

| OS      | 64-bit         | 32-bit                           |
| ------- | -------------- | -------------------------------- |
| Windows | `x64`, `arm64` | `x86`                            |
| Linux   | `x64`, `arm64` | `x86`, `arm` (ARMv7, hard-float) |
| macOS   | `x64`, `arm64` | none (macOS has no 32-bit apps)  |

The C# package targets `netstandard2.0` (.NET Framework 4.6.1+, .NET Core 2.0+,
Mono and Unity) and `net8.0`. The JS/TS SDK runs on Node 12+, and the standalone WASM SDK (`@tochii/osb-sdk-wasm`) runs on WebAssembly 1.0.
See [docs/benchmarks.md](./docs/benchmarks.md) for each SDK's call overhead.

## Examples

Runnable, category-split examples are available for every SDK:

- [C#](./examples/csharp/README.md)
- [JS/TS](./examples/typescript/README.md)
- [Python](./examples/python/README.md)
- [Go](./examples/go/README.md)
- [Java](./examples/java/README.md)
- [C++](./examples/cpp/README.md)
- [Rust](./examples/rust/README.md)

## Development

```bash
corepack enable
yarn install

yarn typecheck
yarn test              # JS/TS suites
yarn test:rust         # the Rust workspace
yarn test:bindings     # C#, C++, Python, Go, Java and wasm
yarn test:all          # all three
yarn check:all         # typecheck, lint and test:all

yarn build             # yarn openapi, docs:generate, then build:packages (CI runs build:packages alone)
yarn build:packages    # the TypeScript packages and the docs site (debug profile)
yarn build:native      # the osb-native C ABI (debug profile)
yarn build:js-native   # the Node-API native library used by the JS SDK (debug profile)
yarn build:all         # yarn build, then the staged SDK artifacts (yarn sdk:build)
yarn openapi           # only regenerate the contract, every SDK and the SDK reference
yarn docs:generate     # example pages, SDK reference and diagrams
yarn clean             # every build output (clean:rust, clean:incremental and clean:partial are the narrower variants)

yarn sdk:build         # build staged native/SDK artifacts for the host target (debug profile)
yarn sdk:build --target windows-x64
yarn sdk:build --help  # target, profile and component flags
yarn sdk:build --target windows-x86,linux-arm  # 32-bit targets (needs their Rust targets/linkers)
yarn sdk:test --target windows-x64  # run examples against the staged built SDKs

# Release builds are opt-in. Only use these when you actually need optimized artifacts.
yarn build:release          # release profile for the TypeScript/WASM packages and docs
yarn build:packages:release # release profile for the workspace package build tasks
yarn build:native:release   # release osb-native C ABI
yarn build:js-native:release # release Node-API native library
yarn sdk:build:release      # release staged SDK artifacts (same as yarn sdk:build --release)
yarn build:all:release      # release packages plus release staged SDK artifacts
yarn bench             # benchmark every SDK (docs/benchmarks.md)
yarn sdk:changelog --dry-run  # preview syncing root version/changelog to SDKs
yarn sdk:publish --dry-run    # preview publishing changed SDK versions

yarn w:docs dev        # run the documentation site
yarn render:video      # render the 8-second showcase into artifacts/videos/
yarn render:video:full # render the full Angelic Layer map at 1920x1080
                       # (override the default fixture mapset folder with an arg)
```

Rust and SDK builds default to the debug/dev profile; pass `--release` to
`yarn sdk:build`, `yarn build:native`, `yarn build:js-native`,
`yarn workspace @tochii/osb-sdk-wasm build:wasm` and `tsx scripts/ensure-native.ts`,
or use the `*:release` scripts, only when you need release artifacts. The release CI
matrix uses `yarn sdk:build:release`.

The Rust build caches grow quickly. `yarn build`, `yarn test` and the other
Rust-building scripts first run `yarn clean:partial`, which keeps `target/` under
2 GB (`--max-mb <n>` or `OSBTK_RUST_CACHE_MAX_MB` changes the budget). It drops the
incremental caches first, then whole build directories, least recently used
first. `yarn clean:rust` flushes the Rust caches, and `yarn clean` removes every
build output.

## Credits & resources

Special thanks to these projects and resources for playing a major role in
researching how osbTK could be built:

- [OpenTK](https://opentk.net/api/index.html) — .NET OpenGL/OpenAL/Windowing bindings and API reference.
- [osu!](https://github.com/ppy/osu) — osu! game and storyboarding implementation reference.
- [Storybrew](https://github.com/Damnae/storybrew) — osu! storyboarding editor and scripting framework.
- [ae-to-json](https://github.com/Experience-Monks/ae-to-json) — studying After Effects project data interchange.
- [EffectCraft](https://github.com/storytold/effectcraft) — After Effects effects, keyframes, and GPU pipeline research.
- [aftereffects-aep-parser](https://github.com/boltframe/aftereffects-aep-parser) — After Effects AEP binary format research.
- [aftereffects-project-research](https://github.com/inlife/aftereffects-project-research) — AEP/AEPX project format documentation.
- [aepx.js](https://github.com/actumn/aepx.js) — XML/AEPX conversion and structure research.

## License

MIT. See [LICENSE](/LICENSE).

osbTK also ships SQLite (public domain), Mediabunny (MPL-2.0, in the WASM package) and a
set of Rust crates (MIT, Apache-2.0, BSD and Zlib licenses); it does not include FFmpeg.
See [THIRD_PARTY_NOTICES.md](/THIRD_PARTY_NOTICES.md) for each one.
