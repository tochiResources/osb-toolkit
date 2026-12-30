# Java SDK examples

These examples use the Java binding under [`packages/java/`](../../packages/java/)
(`moe.tochi.osbtk`). Examples are grouped by category folder, with each example
in its own class and runnable `main` method. Shared fixtures and host helpers
live in [`Examples.java`](./Examples.java).

## Storyboard

The full storyboard pipeline entry point is intentionally thin: the storyboard is built by the SDK storyboard sources in [`storyboard/angelic/`](./storyboard/angelic) split by effect classes (beatmap presets, live 2D effects, lyrics, beatmap-driven spotlights and 3D world bakes). The docs page for the full pipeline includes those sources with the layer setup and 3D-bake walkthrough.

| File                                                          | What it shows                                                                                                                                                                                                                |
| ------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [`SimpleStoryboard.java`](./storyboard/SimpleStoryboard.java) | A runnable minimal storyboard: `createStoryboard` scope, layers, sprites, typed animation/sample handles, commands, loop/trigger groups, nested groups, diagnostics, `.osb` export and file output.                          |
| [`FullPipeline.java`](./storyboard/FullPipeline.java)         | Full Angelic Layer storyboard pipeline (storyboard by [tochiii](https://osu.ppy.sh/users/3664366), [mapset](https://osu.ppy.sh/beatmapsets/2301567)): live 2D effects, baked 3D scenes, diagnostics, export and file output. |

## Runtime

| File                                                                   | What it shows                                                                   |
| ---------------------------------------------------------------------- | ------------------------------------------------------------------------------- |
| [`GeneratorContext.java`](./runtime/GeneratorContext.java)             | Generator context, logging, dependencies, deterministic RNG and audio metadata. |
| [`Beatmaps.java`](./runtime/Beatmaps.java)                             | Beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.   |
| [`Sprites.java`](./runtime/Sprites.java)                               | Sprite commands, loop/trigger groups, state queries and command editing.        |
| [`AnimationsAndSamples.java`](./runtime/AnimationsAndSamples.java)     | Typed Animation and Sample handles, helpers, metadata and class guards.         |
| [`LayersAndGroups.java`](./runtime/LayersAndGroups.java)               | Layer listings, depth/index controls, flush/discard and nested groups.          |
| [`Transactions.java`](./runtime/Transactions.java)                     | Runtime and generator transaction rollback/commit behavior.                     |
| [`Sprites2d.java`](./runtime/Sprites2d.java)                           | 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`Sprites3d.java`](./runtime/Sprites3d.java)                           | 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`Cameras.java`](./runtime/Cameras.java)                               | 2D and 3D camera value clients: creation, sampling and projections.             |
| [`SceneValues.java`](./runtime/SceneValues.java)                       | Generator scene-value factories, world space and timeline context.              |
| [`TimelineContext.java`](./runtime/TimelineContext.java)               | Timeline context mapsets/difficulties, timeline-hosted scenes and world baking. |
| [`GeneratorSceneAndFiles.java`](./runtime/GeneratorSceneAndFiles.java) | Live generator scene operations and file-backed mapset/project queries.         |

## Libraries

| File                                               | What it shows                                                                            |
| -------------------------------------------------- | ---------------------------------------------------------------------------------------- |
| [`Core.java`](./libraries/Core.java)               | Core concepts: version, easing, origin vectors, bounds and raw math.                     |
| [`Curve.java`](./libraries/Curve.java)             | Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.   |
| [`Parsing.java`](./libraries/Parsing.java)         | Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives. |
| [`Keyframe.java`](./libraries/Keyframe.java)       | Keyframe helper client: constructors, channel transforms and generic call.               |
| [`Timeline.java`](./libraries/Timeline.java)       | Timeline helper client: composition, slicing, transforms and generic call.               |
| [`Color.java`](./libraries/Color.java)             | Color helper client: adjustments, mixing, gradients, spaces and channels.                |
| [`Command.java`](./libraries/Command.java)         | Command factories and editing helpers: selection, transforms, easing and quantization.   |
| [`Origin.java`](./libraries/Origin.java)           | Origin helper client: vectors, bounds, anchor resolution and 3D anchors.                 |
| [`Easing.java`](./libraries/Easing.java)           | Easing helper client: amplification, blending, remapping, sampling and generic call.     |
| [`Helpers.java`](./libraries/Helpers.java)         | Typed motion-graphics helper namespaces and the generated Helpers client.                |
| [`Audio.java`](./libraries/Audio.java)             | Audio library: FFT magnitudes and frequency queries.                                     |
| [`Diagnostics.java`](./libraries/Diagnostics.java) | Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.               |
| [`Optimize.java`](./libraries/Optimize.java)       | Optimize library: storyboard/beatmap optimization, export and live-model export.         |
| [`Image.java`](./libraries/Image.java)             | Image and ImageGen libraries: shapes, effects, processing, info and atlases.             |
| [`Media.java`](./libraries/Media.java)             | Media library: probing, frame extraction, encoding, audio extraction and video export.   |
| [`Loop.java`](./libraries/Loop.java)               | Loop library: detecting periodic signals in sampled values.                              |
| [`Orientation.java`](./libraries/Orientation.java) | Orientation library: resolving sprite orientation against a 3D camera context.           |
| [`Subdivision.java`](./libraries/Subdivision.java) | Subdivision library: tessellating a quad sprite against a projected grid.                |
| [`Procedural.java`](./libraries/Procedural.java)   | Procedural library: generating projected sprite cells from a source bitmap.              |
| [`Text.java`](./libraries/Text.java)               | Text library: styles, rendering, per-unit images and storyboard texts.                   |
| [`Scene2d.java`](./libraries/Scene2d.java)         | 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |
| [`Scene3d.java`](./libraries/Scene3d.java)         | 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |

The TypeScript `libraries/io` example has no Java counterpart because the Java
SDK does not expose an IO client.

## Scaffolding

[`run.mjs`](./run.mjs) compiles examples with `javac` against the existing Java
binding build (`target/classes` under [`packages/java`](../../packages/java)) and
its Maven runtime dependency classpath, then runs the selected example with the
native library found by `moe.tochi.osbtk.bridge.NativeBridge`
(`OSBTK_NATIVE_LIB` can override the path). If that build is missing, the script
runs `mvn -f` [`packages/java/pom.xml`](../../packages/java/pom.xml)
`-DskipTests compile` first.

Requirements: JDK 25, Maven, and a built `osb-native` shared library (for example
`cargo build -p osb-native`).

## Operations

[`operations/AllOperations.java`](./operations/AllOperations.java) is a
compile-checked operation coverage manifest listing **every** osbClient
operation with its tag, client expression, method name and call shape:

```bash
node examples/java/run.mjs operations/AllOperations.java
```

## Benchmark

[`benchmark/Benchmark.java`](./benchmark/Benchmark.java) times the per-call transport cost (`Engine.version`) and
`Parsing.parseOsb`, `Diagnostics.diagnoseOsb` and `Optimize.optimizeOsb` on a
generated storyboard of 4,000 sprites, and prints one `BENCH {json}` line.
`yarn bench` runs every SDK's benchmark and tabulates them; see
[the benchmarks page](../../docs/benchmarks.md).

```bash
node examples/java/run.mjs benchmark/Benchmark.java
```

## Running

Run from the repository root:

```bash
# Compile every example
node examples/java/run.mjs --compile

# Run a single example
node examples/java/run.mjs storyboard/SimpleStoryboard.java
node examples/java/run.mjs runtime/GeneratorContext.java
node examples/java/run.mjs libraries/Core.java

# Compile and run every example in turn
node examples/java/run.mjs --run-all
```

Every example follows the same command shape:

```bash
node examples/java/run.mjs <category>/<Example>.java
```

The file-backed and host-dependent examples use the shared `Examples.attempt`
helper so unsupported or missing file operations report `unavailable` instead
of aborting the example. On the current native/FFI build:

- `Color.apply` / `Color.applyChannel` hit the flattened `op` key collision and
  are captured with `attempt`; the equivalent working path is
  `osb.Helpers.lighten(...)` (shown in `Helpers.java`).
- `Media.extractAudio` may report `unavailable` when the generated clip has no
  audio stream; the other media stages are reported independently.
- File-backed generator queries (`readMapsetFile`, mapset/project bitmap
  lookups) use `attempt` and may report `unavailable` when the referenced file
  is absent from the configured mapset/project host.
