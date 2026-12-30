# Go SDK examples

These examples use the public Go SDK (`osb`) together with the composed
`clientkit` clients over the generated `osb/client/...` clients and options.
Examples are grouped by category folder, with each example in its own runnable
file. Shared fixtures and host helpers live in [`helpers.go`](./helpers.go)
(package `helpers`), and the Angelic Layer storyboard sources live in
[`storyboard/`](./storyboard) (package `storyboard`).

Every example file carries `//go:build ignore` so it can be run individually
with `go run`, while the `helpers` and `storyboard` packages stay importable.
Always run commands from [`examples/go`](../../examples/go) (the module root
with the [`../../packages/go`](../../packages/go) replace).
Build the native library first (`cargo build -p osb-native` builds debug by
default; add `--release` only for release builds, or run `yarn test`), or point
`OSBTK_NATIVE_LIB` at an existing shared library.

## Storyboard

The full storyboard pipeline entry point is intentionally thin: the storyboard is authored by the `storyboard` package sources ([`angelic_layer.go`](./storyboard/angelic_layer.go), [`angelic_beatmap.go`](./storyboard/angelic_beatmap.go) and the per-effect/3D scene-bake files). The fixture mapset is loaded at runtime for beatmap and hitobject data, while generated lyric texture assets resolve under a temporary asset directory so the fixture tree stays untouched.

| File                                                        | Run command                                | What it shows                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------------------------- | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [`simple_storyboard.go`](./storyboard/simple_storyboard.go) | `go run ./storyboard/simple_storyboard.go` | A runnable minimal storyboard: `CreateStoryboard` scope, layers, sprites, typed animation/sample handles, commands, loop/trigger groups, nested groups, diagnostics, `.osb` export and IO.                                                                                                                             |
| [`full_pipeline.go`](./storyboard/full_pipeline.go)         | `go run ./storyboard/full_pipeline.go`     | End-to-end Angelic Layer pipeline recreating the ["Angelic layer (Kurubukko Remix)"](https://osu.ppy.sh/beatmapsets/2301567) storyboard by [tochiii](https://osu.ppy.sh/users/3664366): fixture mapset, live 2D effects, 3D world bakes, diagnostics, optimized `.osb` export, parser round-trip and temp file output. |

## Runtime

| File                                                                     | Run command                                     | What it shows                                                                   |
| ------------------------------------------------------------------------ | ----------------------------------------------- | ------------------------------------------------------------------------------- |
| [`generator_context.go`](./runtime/generator_context.go)                 | `go run ./runtime/generator_context.go`         | Generator context, logging, dependencies, deterministic RNG and audio metadata. |
| [`beatmaps.go`](./runtime/beatmaps.go)                                   | `go run ./runtime/beatmaps.go`                  | Beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.   |
| [`sprites.go`](./runtime/sprites.go)                                     | `go run ./runtime/sprites.go`                   | Sprite commands, loop/trigger groups, state queries and command editing.        |
| [`animations_and_samples.go`](./runtime/animations_and_samples.go)       | `go run ./runtime/animations_and_samples.go`    | Typed Animation and Sample handles, helpers, metadata and class guards.         |
| [`layers_and_groups.go`](./runtime/layers_and_groups.go)                 | `go run ./runtime/layers_and_groups.go`         | Layer listings, depth/index controls, flush/discard and nested groups.          |
| [`transactions.go`](./runtime/transactions.go)                           | `go run ./runtime/transactions.go`              | Runtime and generator transaction rollback/commit behavior.                     |
| [`sprites2d.go`](./runtime/sprites2d.go)                                 | `go run ./runtime/sprites2d.go`                 | 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`sprites3d.go`](./runtime/sprites3d.go)                                 | `go run ./runtime/sprites3d.go`                 | 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`cameras.go`](./runtime/cameras.go)                                     | `go run ./runtime/cameras.go`                   | 2D and 3D camera value clients: creation, sampling and projections.             |
| [`scene_values.go`](./runtime/scene_values.go)                           | `go run ./runtime/scene_values.go`              | Generator scene-value factories, world space and timeline context.              |
| [`timeline_context.go`](./runtime/timeline_context.go)                   | `go run ./runtime/timeline_context.go`          | Timeline context mapsets/difficulties, timeline-hosted scenes and world baking. |
| [`generator_scene_and_files.go`](./runtime/generator_scene_and_files.go) | `go run ./runtime/generator_scene_and_files.go` | Live generator scene operations and file-backed mapset/project queries.         |

## Libraries

| File                                           | Run command                         | What it shows                                                                              |
| ---------------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------ |
| [`core.go`](./libraries/core.go)               | `go run ./libraries/core.go`        | Core concepts: version, easing, origin vectors, bounds and typed math.                     |
| [`curve.go`](./libraries/curve.go)             | `go run ./libraries/curve.go`       | Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.     |
| [`parsing.go`](./libraries/parsing.go)         | `go run ./libraries/parsing.go`     | Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives.   |
| [`keyframe.go`](./libraries/keyframe.go)       | `go run ./libraries/keyframe.go`    | Keyframe helper client: constructors, channel transforms and generic call.                 |
| [`timeline.go`](./libraries/timeline.go)       | `go run ./libraries/timeline.go`    | Timeline helper client: composition, slicing, transforms and generic call.                 |
| [`color.go`](./libraries/color.go)             | `go run ./libraries/color.go`       | Color helper client: adjustments, mixing, gradients, spaces and channels.                  |
| [`command.go`](./libraries/command.go)         | `go run ./libraries/command.go`     | Command factories and editing helpers: selection, transforms, easing and quantization.     |
| [`origin.go`](./libraries/origin.go)           | `go run ./libraries/origin.go`      | Origin helper client: vectors, bounds, anchor resolution and 3D anchors.                   |
| [`easing.go`](./libraries/easing.go)           | `go run ./libraries/easing.go`      | Easing helper client: amplification, blending, remapping, sampling and generic call.       |
| [`helpers.go`](./libraries/helpers.go)         | `go run ./libraries/helpers.go`     | Typed motion-graphics helper namespaces and the generated Helpers client.                  |
| [`audio.go`](./libraries/audio.go)             | `go run ./libraries/audio.go`       | Audio library: FFT magnitudes and frequency queries.                                       |
| [`diagnostics.go`](./libraries/diagnostics.go) | `go run ./libraries/diagnostics.go` | Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.                 |
| [`optimize.go`](./libraries/optimize.go)       | `go run ./libraries/optimize.go`    | Optimize library: storyboard/beatmap optimization, export and live-model export.           |
| [`image.go`](./libraries/image.go)             | `go run ./libraries/image.go`       | Image and ImageGen libraries: shapes, effects, processing, info and atlases.               |
| [`media.go`](./libraries/media.go)             | `go run ./libraries/media.go`       | Media library: probing, frame extraction, encoding, audio extraction and video export.     |
| [`loop.go`](./libraries/loop.go)               | `go run ./libraries/loop.go`        | Loop library: detecting periodic signals in sampled values.                                |
| [`orientation.go`](./libraries/orientation.go) | `go run ./libraries/orientation.go` | Orientation library: resolving sprite orientation against a 3D camera context.             |
| [`subdivision.go`](./libraries/subdivision.go) | `go run ./libraries/subdivision.go` | Subdivision library: tessellating a quad sprite against a projected grid.                  |
| [`procedural.go`](./libraries/procedural.go)   | `go run ./libraries/procedural.go`  | Procedural library: generating projected sprite cells from a source bitmap.                |
| [`text.go`](./libraries/text.go)               | `go run ./libraries/text.go`        | Text library: styles, rendering, per-unit images and storyboard texts.                     |
| [`scene2d.go`](./libraries/scene2d.go)         | `go run ./libraries/scene2d.go`     | 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.               |
| [`scene3d.go`](./libraries/scene3d.go)         | `go run ./libraries/scene3d.go`     | 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.               |
| [`io.go`](./libraries/io.go)                   | `go run ./libraries/io.go`          | Filesystem IO operations via the Go standard library (the SDK has no generated IO client). |

## Operations

[`operations/all_operations.go`](./operations/all_operations.go) is a
compile-checked operation coverage manifest listing **every** osbClient
operation with its tag, client expression, method name and call shape:

```bash
go run ./operations/all_operations.go
```

## Benchmark

[`benchmark/benchmark.go`](./benchmark/benchmark.go) times the per-call transport cost (`Engine.version`) and
`Parsing.parseOsb`, `Diagnostics.diagnoseOsb` and `Optimize.optimizeOsb` on a
generated storyboard of 4,000 sprites, and prints one `BENCH {json}` line.
`yarn bench` runs every SDK's benchmark and tabulates them; see
[the benchmarks page](../../docs/benchmarks.md).

```bash
go run ./benchmark/benchmark.go
```

## Running

From [`examples/go`](../../examples/go):

```bash
cd examples/go
go run ./storyboard/simple_storyboard.go
go run ./runtime/generator_context.go
go run ./libraries/core.go
```

Every runnable file follows the same command shape:

```bash
go run ./<category>/<example>.go
```

The file-backed examples use the `Attempt` helper in the root `helpers` package to capture
host-limited or unavailable operations instead of aborting. On the Go native
bridge the following operations are reported as `unavailable`/`error` by the
examples:

- `Media.extractAudio` on the PNG-sequence clip (the clip has no audio stream).
- Stateless `Audio.getFftFrequency` and `Generator.readMapsetFile` (the runtime
  variants work).
- `Color.apply` and `Color.applyChannel`, whose typed `op` field collides with
  the flattened bridge operation key; use the `Helpers` color methods instead.

Go's SDK exposes host filesystem operations through the standard library `os`
package, so [`libraries/io.go`](./libraries/io.go) demonstrates the equivalent
directory/text/bytes/copy/listing workflow directly.
