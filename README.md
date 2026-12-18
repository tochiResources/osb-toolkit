# osu! Storyboarding Toolkit

> Still in early development phase.
>
> - The architecture can be seen in the mermaid files at [docs/architecture/](./docs/architecture).

SDKs that provides useful tools for osu! storyboarding development in `C#`, `Java`, `JS`/`TS`, `Go`, `Rust`, `Python`, and `C++`.

See the full docs at [osb-toolkit.tochi.moe/docs](https://osb-toolkit.tochi.moe/docs).

> Docs not live yet.

## Projects using osbTK

- [AeToOsb](https://github.com/tochiResources/AeToOsb)
- [AeBrew](https://github.com/tochiResources/AeBrew)

## SDKs

| Language | Package                      |
| -------- | ---------------------------- |
| C#       | `tochiRes.osbTK`             |
| JS/TS    | `@tochii/osb-sdk-js`         |
| Python   | `osbtk`                      |
| Go       | `packages/go/osb`            |
| Java     | `moe.tochi.osbtk`            |
| C++      | `packages/cpp` (header-only) |
| Rust     | `osb-sdk`                    |

The SDKs are generated from one OpenAPI 3.1 contract ([packages/openapi/osbtk.openapi.json](packages/openapi/osbtk.openapi.json)).

The SDK packages live in `packages/` (`packages/js`, `packages/wasm`, `packages/csharp`, `packages/cpp`, `packages/go`, `packages/java`, `packages/python`, `packages/openapi`), and the generated TypeScript output uses `packages/js/src/generated/`. See [docs/authoring.md](./docs/authoring.md#generated-package-and-category-layout) for the category-folder layout and namespace rules.

The SDK clients uses a small per-language interceptor that routes them to the native JSON bridge (`osbtk_exec` / `osbtk_runtime_exec`).

TypeScript, C#, Java, Python and C++ expose positional overloads for required
fields (and keep the `<X>Options` forms); Go and Rust cannot overload, so they
provide positional `New<X>Options(...)` / `Options::new(...)` constructors and
`Into` conversions alongside their options types. Go also exposes scoped
helper variants such as `CreateStoryboardWithSize(width, height, callback)`.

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
yarn test:bindings     # C#, C++, Python, Go, Java and wasm

yarn build             # all TypeScript packages
yarn build:native      # the osb-native C ABI
yarn openapi           # regenerate the contract and every SDK

yarn sdk:build         # build staged native/SDK artifacts for the host target
yarn sdk:build --target windows-x64
yarn sdk:build --help  # target, profile and component flags
yarn sdk:test --target windows-x64  # run examples against the staged built SDKs
yarn sdk:changelog --dry-run  # preview syncing root version/changelog to SDKs
yarn sdk:publish --dry-run    # preview publishing changed SDK versions

yarn w:docs dev        # run the documentation site
```

## License

MIT. See [LICENSE](/LICENSE).
