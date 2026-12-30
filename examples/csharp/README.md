# C# SDK examples

These examples use the public `tochiRes.osbTK` entry point (`osb`) and the
generated osbClient clients over the native bridge. Examples are grouped into
the same category folders as the TypeScript examples, with each example in its
own runnable `.cs` file. Shared fixtures and host helpers live in
[`ExampleHelpers.cs`](./ExampleHelpers.cs).

Every example is compiled into the shared
[`Examples.csproj`](./Examples.csproj) project, which references the existing
binding project
([`packages/csharp/tochiRes.osbTK/tochiRes.osbTK.csproj`](../../packages/csharp/tochiRes.osbTK/tochiRes.osbTK.csproj))
by relative path. All example entry points are compiled together; the
`ExampleStartup` MSBuild property selects which one becomes the program entry
point. A small build target stamps the selected entry point so incremental
`dotnet run` invocations always rebuild the right example.

## Storyboard

The full storyboard pipeline entry point is intentionally thin: the storyboard is built by the SDK sources in [`storyboard/angelic/`](./storyboard/angelic), split by effect and scene bake, and loaded from the [`fixtures/storyboards/2301567`](../../fixtures/storyboards/2301567) mapset. The docs page for the full pipeline includes those sources with the layer setup and 3D-bake walkthrough.

| File                                                      | What it shows                                                                                                                                                                                                                                                                                |
| --------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [`SimpleStoryboard.cs`](./storyboard/SimpleStoryboard.cs) | A runnable minimal storyboard: `CreateStoryboard` scope, layers, sprites, typed animation/sample handles, commands, loop/trigger groups, nested groups, diagnostics, `.osb` export and host IO.                                                                                              |
| [`FullPipeline.cs`](./storyboard/FullPipeline.cs)         | Recreates the "Angelic layer (Kurubukko Remix)" storyboard by [tochiii](https://osu.ppy.sh/users/3664366) for [beatmapset 2301567](https://osu.ppy.sh/beatmapsets/2301567) using runtime 2D effects, the fixture mapset and 3D bakes, then diagnoses, exports, parses and writes the `.osb`. |

## Runtime

| File                                                               | What it shows                                                                   |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------- |
| [`GeneratorContext.cs`](./runtime/GeneratorContext.cs)             | Generator context, logging, dependencies, deterministic RNG and audio metadata. |
| [`Beatmaps.cs`](./runtime/Beatmaps.cs)                             | Beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.   |
| [`Sprites.cs`](./runtime/Sprites.cs)                               | Sprite commands, loop/trigger groups, state queries and command editing.        |
| [`AnimationsAndSamples.cs`](./runtime/AnimationsAndSamples.cs)     | Typed Animation and Sample handles, helpers, metadata and class guards.         |
| [`LayersAndGroups.cs`](./runtime/LayersAndGroups.cs)               | Layer listings, depth/index controls, flush/discard and nested groups.          |
| [`Transactions.cs`](./runtime/Transactions.cs)                     | Runtime and generator transaction rollback/commit behavior.                     |
| [`Sprites2d.cs`](./runtime/Sprites2d.cs)                           | 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`Sprites3d.cs`](./runtime/Sprites3d.cs)                           | 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`Cameras.cs`](./runtime/Cameras.cs)                               | 2D and 3D camera value clients: creation, sampling and projections.             |
| [`SceneValues.cs`](./runtime/SceneValues.cs)                       | Generator scene-value factories, world space and timeline context.              |
| [`TimelineContext.cs`](./runtime/TimelineContext.cs)               | Timeline context mapsets/difficulties, timeline-hosted scenes and world baking. |
| [`GeneratorSceneAndFiles.cs`](./runtime/GeneratorSceneAndFiles.cs) | Live generator scene operations and file-backed mapset/project queries.         |

## Libraries

| File                                           | What it shows                                                                            |
| ---------------------------------------------- | ---------------------------------------------------------------------------------------- |
| [`Core.cs`](./libraries/Core.cs)               | Core concepts: version, easing, origin vectors, bounds and raw math.                     |
| [`Curve.cs`](./libraries/Curve.cs)             | Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.   |
| [`Parsing.cs`](./libraries/Parsing.cs)         | Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives. |
| [`Keyframe.cs`](./libraries/Keyframe.cs)       | Keyframe helper client: constructors, channel transforms and generic call.               |
| [`Timeline.cs`](./libraries/Timeline.cs)       | Timeline helper client: composition, slicing, transforms and generic call.               |
| [`Color.cs`](./libraries/Color.cs)             | Color helper client: adjustments, mixing, gradients, spaces and channels.                |
| [`Command.cs`](./libraries/Command.cs)         | Command factories and editing helpers: selection, transforms, easing and quantization.   |
| [`Origin.cs`](./libraries/Origin.cs)           | Origin helper client: vectors, bounds, anchor resolution and 3D anchors.                 |
| [`Easing.cs`](./libraries/Easing.cs)           | Easing helper client: amplification, blending, remapping, sampling and generic call.     |
| [`Helpers.cs`](./libraries/Helpers.cs)         | Typed motion-graphics helper namespaces and the generated Helpers client.                |
| [`Audio.cs`](./libraries/Audio.cs)             | Audio library: FFT magnitudes and frequency queries.                                     |
| [`Diagnostics.cs`](./libraries/Diagnostics.cs) | Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.               |
| [`Optimize.cs`](./libraries/Optimize.cs)       | Optimize library: storyboard/beatmap optimization, export and live-model export.         |
| [`Image.cs`](./libraries/Image.cs)             | Image and ImageGen libraries: shapes, effects, processing, info and atlases.             |
| [`Media.cs`](./libraries/Media.cs)             | Media library: probing, frame extraction, encoding, audio extraction and video export.   |
| [`Loop.cs`](./libraries/Loop.cs)               | Loop library: detecting periodic signals in sampled values.                              |
| [`Orientation.cs`](./libraries/Orientation.cs) | Orientation library: resolving sprite orientation against a 3D camera context.           |
| [`Subdivision.cs`](./libraries/Subdivision.cs) | Subdivision library: tessellating a quad sprite against a projected grid.                |
| [`Procedural.cs`](./libraries/Procedural.cs)   | Procedural library: generating projected sprite cells from a source bitmap.              |
| [`Text.cs`](./libraries/Text.cs)               | Text library: styles, rendering, per-unit images and storyboard texts.                   |
| [`Scene2d.cs`](./libraries/Scene2d.cs)         | 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |
| [`Scene3d.cs`](./libraries/Scene3d.cs)         | 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |
| [`Io.cs`](./libraries/Io.cs)                   | Host filesystem IO with .NET `System.IO` (the C# SDK has no separate `IO` client).       |

## Operations

| File                                                | What it shows                                                                                                                                    |
| --------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| [`AllOperations.cs`](./operations/AllOperations.cs) | A compile-checked operation coverage manifest listing **every** osbClient operation with its tag, client expression, method name and call shape. |

## Benchmark

[`benchmark/Benchmark.cs`](./benchmark/Benchmark.cs) times the per-call transport cost (`Engine.version`) and
`Parsing.parseOsb`, `Diagnostics.diagnoseOsb` and `Optimize.optimizeOsb` on a
generated storyboard of 4,000 sprites, and prints one `BENCH {json}` line.
`yarn bench` runs every SDK's benchmark and tabulates them; see
[the benchmarks page](../../docs/benchmarks.md).

```bash
dotnet run -c Release --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Benchmark.Benchmark
```

## Running

The examples require the .NET 8 SDK or newer and a built native library
(`target/debug/osb_native.dll` or `target/release/osb_native.dll`, debug first;
set `OSBTK_NATIVE_LIB` to override the path). From the repository root:

```bash
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Storyboard.SimpleStoryboard
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Storyboard.FullPipeline
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.GeneratorContext
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Core
```

Every runnable file under `storyboard/`, `runtime/` and `libraries/` follows the
same command shape, where `<StartupObject>` is the namespace-qualified class
shown in the table above (`OsbExamples.<Category>.<Class>`):

```bash
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=<StartupObject>
```

Exact commands for every example:

```bash
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Storyboard.SimpleStoryboard
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Storyboard.FullPipeline
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.GeneratorContext
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.Beatmaps
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.Sprites
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.AnimationsAndSamples
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.LayersAndGroups
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.Transactions
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.Sprites2d
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.Sprites3d
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.Cameras
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.SceneValues
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.TimelineContext
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Runtime.GeneratorSceneAndFiles
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Core
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Curve
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Parsing
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Keyframe
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Timeline
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Color
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Command
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Origin
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Easing
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Helpers
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Audio
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Diagnostics
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Optimize
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Image
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Media
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Loop
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Orientation
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Subdivision
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Procedural
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Text
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Scene2d
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Scene3d
dotnet run --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Libraries.Io
```

Running the project with no `-p:ExampleStartup=...` property runs the default
`OsbExamples.Storyboard.SimpleStoryboard` example.

All examples are compile-checked together by building the project:

```bash
dotnet build examples/csharp/Examples.csproj
```

File-backed examples (beatmaps, parsing archives, generator context files,
image/media generation) are wrapped in the shared `ExampleHelpers.Attempt`
helper, so a host-limited operation reports `{ "unavailable": ... }` instead of
aborting the example. Some operations are reported as unavailable:

- `Color.apply` / `Color.applyChannel` lose their `op` field to the bridge
  operation key (use the named `Color.Lighten`-style methods or
  `osb.Helpers` instead).
- `Audio.getFftFrequency` on an audio client created from a stateless
  generator configuration is not exposed by the stateless bridge; the
  runtime-bound `Generator` variant works (see `GeneratorContext.cs`).
- `Media.extractAudio` on a synthetic silent video has no audio stream.
