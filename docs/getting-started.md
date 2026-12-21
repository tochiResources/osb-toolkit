# Getting started

osbTK is the shared Rust engine and SDK family behind the osu! storyboard
toolkit.

## Install

```bash
corepack enable
yarn install
```

## Verify

```bash
yarn typecheck
yarn test
```

## Build

```bash
yarn build          # TypeScript packages
yarn build:native   # the osb-native C ABI
yarn openapi        # regenerate the contract and every SDK
```

## Use an SDK

```ts
import { Core, client } from '@tochii/osb-sdk-js';

const beatmap = await Core.parsing.parseOsu({ text });
const report = await client.diagnostics.diagnoseOsu({ text });
```

The same surface is generated for C#, Python, Go, Java, C++, Rust, WebAssembly and TypeScript.

## Next

- [How it works](/how-it-works)
- SDK reference: each SDK's exact API (classes, methods, overloads and member names) is
  described by its own OpenAPI document in
  [`packages/openapi/sdk`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/openapi/sdk),
  generated from the shared contract with the SDK's version.
