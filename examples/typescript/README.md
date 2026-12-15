# TypeScript SDK examples

These examples use the public `@tochii/osb-sdk-js` entry point and the osbClient
generated clients.

| File                                                     | What it shows                                                                                                                                                                                                                                                          |
| -------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [`simple-storyboard.ts`](./simple-storyboard.ts)         | A runnable minimal storyboard: generator subclass, layers, sprites, typed animation/sample handles, commands, loop/trigger groups, nested segments, diagnostics, `.osb` export and IO.                                                                                 |
| [`runtime-and-authoring.ts`](./runtime-and-authoring.ts) | The live runtime surface: layers, sprites, animations, samples, beatmaps, camera/object helpers, scene value factories, transactions, context queries and transactions.                                                                                                |
| [`stateless-libraries.ts`](./stateless-libraries.ts)     | The non-runtime/core surface: math, curves, parsers, keyframe/timeline/color/command/origin/easing helpers, audio, diagnostics, optimize/export, image, image generation, media, loop, orientation, procedural, subdivision, text, scene baking and helper namespaces. |
| [`all-operations.ts`](./all-operations.ts)               | A compile-checked operation coverage manifest listing **every** osbClient client operation (grouped by tag) with its client expression and options-object/no-argument call shape.                                                                                      |

Run the runnable examples from the repository root after building the native
WASM package (`yarn test` builds it automatically):

```bash
yarn tsx examples/typescript/simple-storyboard.ts
yarn tsx examples/typescript/runtime-and-authoring.ts
yarn tsx examples/typescript/stateless-libraries.ts
```

`all-operations.ts` is a reference manifest generated from the OpenAPI contract;
it is compile-checked alongside the runnable examples.

The file-backed examples capture host limitations with an `attempt` helper: the
WASM build used by `yarn tsx` has no direct Rust `std::fs` host, so file-path
operations report `unavailable` instead of aborting the example. The same calls
succeed through the native C#/C++/Python/Go/Java SDKs and a filesystem-hosted
build.
