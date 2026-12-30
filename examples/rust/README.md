# Rust SDK examples

These examples use the public `osb-sdk` crate: the generated `osb_client`
clients (`osb_sdk::osb_client::*`), the hand-written `Client`/`Runtime`/`Generator`
helpers, the library/helper modules and the re-exported `osb_sdk::io` surface.
Examples are grouped by category folder, with each example in its own runnable
file. Shared fixtures and host helpers live in
[`helpers.rs`](./helpers.rs).

## Storyboard

The full storyboard pipeline entry point is intentionally thin: the storyboard is built by the SDK storyboard sources in [`storyboard/angelic/`](./storyboard/angelic), split by beatmap presets, effect and 3D-bake modules. The docs page for the full pipeline includes those sources with the layer setup and 3D-bake walkthrough.

| File                                                        | What it shows                                                                                                                                                                                                                                                                                                            |
| ----------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [`simple_storyboard.rs`](./storyboard/simple_storyboard.rs) | A runnable minimal storyboard through the runtime generator: layers, sprites, typed animation/sample handles, commands, loop/trigger groups, nested groups, diagnostics, `.osb` export and IO.                                                                                                                           |
| [`full_pipeline.rs`](./storyboard/full_pipeline.rs)         | Angelic Layer (Kurubukko Remix) pipeline: recreates the storyboard by [tochiii](https://osu.ppy.sh/users/3664366) for [mapset 2301567](https://osu.ppy.sh/beatmapsets/2301567) with live 2D effects, beatmap-driven spotlights, 3D world bakes, diagnostics, optimized `.osb` export, parser round-trip and file output. |

## Runtime

| File                                                                     | What it shows                                                                   |
| ------------------------------------------------------------------------ | ------------------------------------------------------------------------------- |
| [`generator_context.rs`](./runtime/generator_context.rs)                 | Generator context, logging, dependencies, deterministic RNG and audio metadata. |
| [`beatmaps.rs`](./runtime/beatmaps.rs)                                   | Beatmap loading, mapset context queries and the Beatmap/ControlPoint models.    |
| [`sprites.rs`](./runtime/sprites.rs)                                     | Sprite commands, loop/trigger groups, state queries and sprite info.            |
| [`animations_and_samples.rs`](./runtime/animations_and_samples.rs)       | Animation and sample handles, frame queries, metadata and OSB line export.      |
| [`layers_and_groups.rs`](./runtime/layers_and_groups.rs)                 | Layer listings, depth/index controls, flush/discard and nested groups.          |
| [`transactions.rs`](./runtime/transactions.rs)                           | Runtime transaction rollback/commit behavior and the `Transaction` guard.       |
| [`sprites2d.rs`](./runtime/sprites2d.rs)                                 | 2D sprites and scene leaves: sprite, triangle, line, mesh, node and baking.     |
| [`sprites3d.rs`](./runtime/sprites3d.rs)                                 | 3D sprites and scene leaves: group/sprite nodes, camera context and baking.     |
| [`scene_values.rs`](./runtime/scene_values.rs)                           | Scene node/sprite factories, world space and 2D/3D scene baking.                |
| [`timeline_context.rs`](./runtime/timeline_context.rs)                   | Timeline context mapsets/difficulties, timeline-hosted scenes and world baking. |
| [`generator_scene_and_files.rs`](./runtime/generator_scene_and_files.rs) | Live generator scene operations and file-backed mapset/project queries.         |

## Libraries

| File                                           | What it shows                                                                            |
| ---------------------------------------------- | ---------------------------------------------------------------------------------------- |
| [`core.rs`](./libraries/core.rs)               | Core concepts: version, easing, origin vectors and screen bounds.                        |
| [`curve.rs`](./libraries/curve.rs)             | Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.   |
| [`parsing.rs`](./libraries/parsing.rs)         | Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives. |
| [`keyframe.rs`](./libraries/keyframe.rs)       | Keyframe helper client: channel transforms, constructors and generic call.               |
| [`timeline.rs`](./libraries/timeline.rs)       | Timeline helper client: composition, slicing, transforms and generic call.               |
| [`color.rs`](./libraries/color.rs)             | Color helper client: adjustments, mixing, gradients, spaces and channels.                |
| [`command.rs`](./libraries/command.rs)         | Command factories and editing helpers: selection, transforms, easing and quantization.   |
| [`origin.rs`](./libraries/origin.rs)           | Origin helper client: vectors, bounds, anchor resolution and 3D anchors.                 |
| [`easing.rs`](./libraries/easing.rs)           | Easing helper client: amplification, blending, remapping, sampling and generic call.     |
| [`helpers.rs`](./libraries/helpers.rs)         | Typed motion-graphics helper namespaces and the generated Helpers client.                |
| [`audio.rs`](./libraries/audio.rs)             | Audio library: FFT magnitudes and frequency queries.                                     |
| [`diagnostics.rs`](./libraries/diagnostics.rs) | Diagnostics library: `.osu` and `.osb` reports.                                          |
| [`optimize.rs`](./libraries/optimize.rs)       | Optimize library: storyboard/beatmap optimization and live-model export.                 |
| [`image.rs`](./libraries/image.rs)             | Image and ImageGen libraries: shapes, effects, processing, info and atlases.             |
| [`media.rs`](./libraries/media.rs)             | Media library: probing, frame extraction, encoding, audio extraction and video export.   |
| [`text.rs`](./libraries/text.rs)               | Text library: styles, rendering, per-unit images and storyboard texts.                   |
| [`scene2d.rs`](./libraries/scene2d.rs)         | 2D scene value library: typed scene graph, transforms, resolution and baking.            |
| [`scene3d.rs`](./libraries/scene3d.rs)         | 3D scene value library: procedural channels, look-at helpers, easing and world baking.   |
| [`io.rs`](./libraries/io.rs)                   | Filesystem IO library: directories, text/bytes, copies, listings and host info.          |

The TypeScript examples `runtime/cameras.ts`, `libraries/loop.ts`,
`libraries/orientation.ts`, `libraries/subdivision.ts` and
`libraries/procedural.ts` are not mirrored because `osb-sdk` does not expose
those generated clients/operations.

## Operations

[`operations/all_operations.rs`](./operations/all_operations.rs) is a
compile-checked operation coverage manifest listing **every** osbClient
operation with its tag, client expression, method name and call shape:

```bash
cargo run --manifest-path examples/rust/Cargo.toml --example all_operations
```

## Benchmark

[`benchmark/benchmark.rs`](./benchmark/benchmark.rs) times the per-call transport cost (`Engine.version`) and
`Parsing.parseOsb`, `Diagnostics.diagnoseOsb` and `Optimize.optimizeOsb` on a
generated storyboard of 4,000 sprites, and prints one `BENCH {json}` line.
`yarn bench` runs every SDK's benchmark and tabulates them; see
[the benchmarks page](../../docs/benchmarks.md).

```bash
cargo run --release --manifest-path examples/rust/Cargo.toml --example benchmark
```

[`benchmark/media.rs`](./benchmark/media.rs) is the retained media benchmark:
it exports a 15-second clip from a beatmap's preview time to video, GIF and PNG
frames and prints a `MEDIA {json}` line. `yarn bench:media` runs it across every
real storyboard fixture and retains the outputs under [`artifacts/media-bench/`](../../artifacts/media-bench);
it is local-only and never part of CI. See
[the benchmarks page](../../docs/benchmarks.md#media-export-clips-retained-outputs).

```bash
yarn bench:media
```

## Running

Run any example from the repository root with Cargo's `--manifest-path` option:

```bash
cargo run --manifest-path examples/rust/Cargo.toml --example simple_storyboard
cargo run --manifest-path examples/rust/Cargo.toml --example full_pipeline
```

Every example follows the same command shape:

```bash
cargo run --manifest-path examples/rust/Cargo.toml --example <example-name>
```

Exact commands:

```bash
cargo run --manifest-path examples/rust/Cargo.toml --example simple_storyboard
cargo run --manifest-path examples/rust/Cargo.toml --example full_pipeline

cargo run --manifest-path examples/rust/Cargo.toml --example generator_context
cargo run --manifest-path examples/rust/Cargo.toml --example beatmaps
cargo run --manifest-path examples/rust/Cargo.toml --example sprites
cargo run --manifest-path examples/rust/Cargo.toml --example animations_and_samples
cargo run --manifest-path examples/rust/Cargo.toml --example layers_and_groups
cargo run --manifest-path examples/rust/Cargo.toml --example transactions
cargo run --manifest-path examples/rust/Cargo.toml --example sprites2d
cargo run --manifest-path examples/rust/Cargo.toml --example sprites3d
cargo run --manifest-path examples/rust/Cargo.toml --example scene_values
cargo run --manifest-path examples/rust/Cargo.toml --example timeline_context
cargo run --manifest-path examples/rust/Cargo.toml --example generator_scene_and_files

cargo run --manifest-path examples/rust/Cargo.toml --example core
cargo run --manifest-path examples/rust/Cargo.toml --example curve
cargo run --manifest-path examples/rust/Cargo.toml --example parsing
cargo run --manifest-path examples/rust/Cargo.toml --example keyframe
cargo run --manifest-path examples/rust/Cargo.toml --example timeline
cargo run --manifest-path examples/rust/Cargo.toml --example color
cargo run --manifest-path examples/rust/Cargo.toml --example command
cargo run --manifest-path examples/rust/Cargo.toml --example origin
cargo run --manifest-path examples/rust/Cargo.toml --example easing
cargo run --manifest-path examples/rust/Cargo.toml --example helpers
cargo run --manifest-path examples/rust/Cargo.toml --example audio
cargo run --manifest-path examples/rust/Cargo.toml --example diagnostics
cargo run --manifest-path examples/rust/Cargo.toml --example optimize
cargo run --manifest-path examples/rust/Cargo.toml --example image
cargo run --manifest-path examples/rust/Cargo.toml --example media
cargo run --manifest-path examples/rust/Cargo.toml --example text
cargo run --manifest-path examples/rust/Cargo.toml --example scene2d
cargo run --manifest-path examples/rust/Cargo.toml --example scene3d
cargo run --manifest-path examples/rust/Cargo.toml --example io
```

Compile-check all examples together:

```bash
cargo check --manifest-path examples/rust/Cargo.toml --examples
```

The shared `helpers::attempt` wrapper captures host or environment failures
(such as a missing explicit `ffmpegPath` for an unsupported media format) as
an `unavailable` message instead of aborting the example. Media encoding is
native-first; on a native host with the toolkit runtime available, all
examples run to completion without `ffmpeg` unless they explicitly opt into it.
