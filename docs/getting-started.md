# Getting started

osbTK is the family of typed osu! storyboarding SDKs, generated from one shared
OpenAPI contract.

**Contents**

- [Install](#install)
- [Verify](#verify)
- [Build](#build)
- [Use an SDK](#use-an-sdk)
- [Next](#next)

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
yarn build          # TypeScript packages (debug/dev profile)
yarn build:native   # the osb-native C ABI (debug/dev profile)
npx tsx scripts/generate-openapi/index.ts  # regenerate the contract and every SDK
```

Rust and SDK builds default to the debug/dev profile. Only build for release when
you need optimized artifacts: pass `--release` (for example
`yarn sdk:build --release`) or use the dedicated release scripts
(`yarn build:release`, `yarn build:native:release`, `yarn sdk:build:release`).

## Use an SDK

```ts
import { createClient } from '@tochii/osb-sdk-js';

const client = createClient();
const beatmap = client.parsing.parseOsu({ text });
const report = client.diagnostics.diagnoseOsu({ text });
```

The package does not export a default client singleton; call `createClient()` when
you need a client instance.

The same surface is generated for C#, Python, Go, Java, C++, Rust, WebAssembly and TypeScript.

## Next

- [How it works](/how-it-works)
- [Authoring and exporting](/authoring)
- [Examples](/examples/): runnable examples for every SDK
- [SDK reference](/reference/sdk/): each SDK's classes, methods, overloads and
  member names, generated from the shared contract
