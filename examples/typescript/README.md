# TypeScript SDK examples

These examples use the public `@tochii/osb-sdk-js` entry point and the osbClient
generated clients. Examples are grouped by category folder, with each example in
its own runnable file. Shared fixtures and host helpers live in
[`helpers.ts`](./helpers.ts).

## Storyboard

The full storyboard pipeline entry point is intentionally thin: the storyboard is built by the SDK storyboard sources in [`storyboard/angelic/`](./storyboard/angelic) using the runtime generator, 2D/3D layer and scene APIs. The docs page for the full pipeline includes those sources, split per Storybrew effect, with the layer setup and world-bake walkthrough.

| File                                                        | What it shows                                                                                                                                                                                                       |
| ----------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [`simple-storyboard.ts`](./storyboard/simple-storyboard.ts) | A runnable minimal storyboard: `createStoryboard` scope, layers, sprites, typed animation/sample handles, commands, loop/trigger groups, nested groups, diagnostics, `.osb` export and IO.                          |
| [`full-pipeline.ts`](./storyboard/full-pipeline.ts)         | Full Angelic Layer storyboard pipeline (storyboard by [tochiii](https://osu.ppy.sh/users/3664366), [mapset](https://osu.ppy.sh/beatmapsets/2301567)): live 2D effects, baked 3D scenes, diagnostics, export and IO. |

## Runtime

| File                                                                     | What it shows                                                                   |
| ------------------------------------------------------------------------ | ------------------------------------------------------------------------------- |
| [`generator-context.ts`](./runtime/generator-context.ts)                 | Generator context, logging, dependencies, deterministic RNG and audio metadata. |
| [`beatmaps.ts`](./runtime/beatmaps.ts)                                   | Beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.   |
| [`sprites.ts`](./runtime/sprites.ts)                                     | Sprite commands, loop/trigger groups, state queries and command editing.        |
| [`animations-and-samples.ts`](./runtime/animations-and-samples.ts)       | Typed Animation and Sample handles, helpers, metadata and class guards.         |
| [`layers-and-groups.ts`](./runtime/layers-and-groups.ts)                 | Layer listings, depth/index controls, flush/discard and nested groups.          |
| [`transactions.ts`](./runtime/transactions.ts)                           | Runtime and generator transaction rollback/commit behavior.                     |
| [`sprites2d.ts`](./runtime/sprites2d.ts)                                 | 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`sprites3d.ts`](./runtime/sprites3d.ts)                                 | 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`cameras.ts`](./runtime/cameras.ts)                                     | 2D and 3D camera value clients: creation, sampling and projections.             |
| [`scene-values.ts`](./runtime/scene-values.ts)                           | Generator scene-value factories, world space and timeline context.              |
| [`timeline-context.ts`](./runtime/timeline-context.ts)                   | Timeline context mapsets/difficulties, timeline-hosted scenes and world baking. |
| [`worlds-and-timelines.ts`](./runtime/worlds-and-timelines.ts)           | World space, camera selection and timeline mapsets/difficulties.                |
| [`generator-scene-and-files.ts`](./runtime/generator-scene-and-files.ts) | Live generator scene operations and file-backed mapset/project queries.         |

## Libraries

| File                                           | What it shows                                                                            |
| ---------------------------------------------- | ---------------------------------------------------------------------------------------- |
| [`core.ts`](./libraries/core.ts)               | Core concepts: version, easing, origin vectors, bounds and typed math.                   |
| [`curve.ts`](./libraries/curve.ts)             | Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.   |
| [`parsing.ts`](./libraries/parsing.ts)         | Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives. |
| [`keyframe.ts`](./libraries/keyframe.ts)       | Keyframe helper client: constructors, channel transforms and generic call.               |
| [`timeline.ts`](./libraries/timeline.ts)       | Timeline helper client: composition, slicing, transforms and generic call.               |
| [`color.ts`](./libraries/color.ts)             | Color helper client: adjustments, mixing, gradients, spaces and channels.                |
| [`command.ts`](./libraries/command.ts)         | Command factories and editing helpers: selection, transforms, easing and quantization.   |
| [`origin.ts`](./libraries/origin.ts)           | Origin helper client: vectors, bounds, anchor resolution and 3D anchors.                 |
| [`easing.ts`](./libraries/easing.ts)           | Easing helper client: amplification, blending, remapping, sampling and generic call.     |
| [`helpers.ts`](./libraries/helpers.ts)         | Typed motion-graphics helper namespaces and the generated Helpers client.                |
| [`audio.ts`](./libraries/audio.ts)             | Audio library: FFT magnitudes and frequency queries.                                     |
| [`diagnostics.ts`](./libraries/diagnostics.ts) | Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.               |
| [`optimize.ts`](./libraries/optimize.ts)       | Optimize library: storyboard/beatmap optimization, export and live-model export.         |
| [`image.ts`](./libraries/image.ts)             | Image and ImageGen libraries: shapes, effects, processing, info and atlases.             |
| [`media.ts`](./libraries/media.ts)             | Media library: probing, frame extraction, encoding, audio extraction and video export.   |
| [`loop.ts`](./libraries/loop.ts)               | Loop library: detecting periodic signals in sampled values.                              |
| [`orientation.ts`](./libraries/orientation.ts) | Orientation library: resolving sprite orientation against a 3D camera context.           |
| [`subdivision.ts`](./libraries/subdivision.ts) | Subdivision library: tessellating a quad sprite against a projected grid.                |
| [`procedural.ts`](./libraries/procedural.ts)   | Procedural library: generating projected sprite cells from a source bitmap.              |
| [`text.ts`](./libraries/text.ts)               | Text library: styles, rendering, per-unit images and storyboard texts.                   |
| [`scene2d.ts`](./libraries/scene2d.ts)         | 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |
| [`scene3d.ts`](./libraries/scene3d.ts)         | 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |
| [`io.ts`](./libraries/io.ts)                   | Filesystem IO library: directories, text/bytes, copies, listings and host info.          |

## Operations

| File                                                  | What it shows                                                                                                                                                                     |
| ----------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [`all-operations.ts`](./operations/all-operations.ts) | A compile-checked operation coverage manifest listing **every** osbClient client operation (grouped by tag) with its client expression and options-object/no-argument call shape. |

## Benchmark

[`benchmark/benchmark.ts`](./benchmark/benchmark.ts) times the per-call transport cost (`Engine.version`) and
`Parsing.parseOsb`, `Diagnostics.diagnoseOsb` and `Optimize.optimizeOsb` on a
generated storyboard of 4,000 sprites, and prints one `BENCH {json}` line.
`yarn bench` runs every SDK's benchmark and tabulates them; see
[the benchmarks page](../../docs/benchmarks.md).

```bash
yarn tsx examples/typescript/benchmark/benchmark.ts
```

## Running

Run any example from the repository root after building the native WASM package
(`yarn test` builds it automatically):

```bash
yarn tsx examples/typescript/storyboard/simple-storyboard.ts
yarn tsx examples/typescript/runtime/generator-context.ts
yarn tsx examples/typescript/libraries/core.ts
```

Every runnable file under `storyboard/`, `runtime/` and `libraries/` follows
the same command shape:

```bash
yarn tsx examples/typescript/<category>/<example>.ts
```

`operations/all-operations.ts` is a reference manifest generated from the
OpenAPI contract; it is compile-checked alongside the runnable examples. The
example `tsconfig.json` includes `**/*.ts`, so all category files are checked
together:

```bash
yarn tsc -p examples/typescript/tsconfig.json --noEmit
```

The file-backed examples capture host limitations with the shared `attempt`
helper: the WASM build used by `yarn tsx` has no direct Rust `std::fs` host, so
file-path operations report `unavailable` instead of aborting the example. The
same calls succeed through the native C#/C++/Python/Go/Java SDKs and a
filesystem-hosted build.
