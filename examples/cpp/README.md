# C++ SDK examples

These examples use the header-only C++ bindings and osbClient bindings in
[`packages/cpp`](../../packages/cpp): compile against `osbtk_osb_client.hpp` /
`osbtk_sdk.hpp` and load the `osb_native` shared library from
`target/debug` or `target/release` at runtime (debug is preferred; or point
`OSBTK_NATIVE_LIB` at it). Each example lives in its own `.cpp` file with its
own `main()`, grouped by category like the TypeScript examples. Shared fixtures,
native-library discovery and host helpers live in
[`helpers.hpp`](./helpers.hpp).

## Storyboard

The full storyboard pipeline entry point is intentionally thin: the storyboard is built by the SDK storyboard sources in [`storyboard/angelic/`](./storyboard/angelic), split by beatmap data, live effects, lyrics and 3D world bakes. Beatmap, hit-object and asset data come from the showcase mapset fixture in [`fixtures/storyboards/2301567`](../../fixtures/storyboards/2301567); runtime-generated assets such as lyric text units are written to a temporary asset root (`osbtk-cpp-angelic-layer`) so the fixture tree stays untouched. The docs page for the full pipeline includes those sources with the layer setup and 3D-bake walkthrough.

| File                                                          | What it shows                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [`simple_storyboard.cpp`](./storyboard/simple_storyboard.cpp) | A runnable minimal storyboard: scoped `create_storyboard`, layers, sprites, typed animation/sample handles, direct runtime commands, loop/trigger groups, nested groups, diagnostics, `.osb` export and file output.                                                                                                                                              |
| [`full_pipeline.cpp`](./storyboard/full_pipeline.cpp)         | End-to-end Angelic Layer storyboard pipeline recreating the "Angelic layer (Kurubukko Remix)" storyboard by [tochiii](https://osu.ppy.sh/users/3664366) for [beatmapset 2301567](https://osu.ppy.sh/beatmapsets/2301567): fixture mapset loading, live 2D effects, baked 3D worlds, diagnostics, optimized `.osb` export, parser round-trip and temp file output. |

## Runtime

| File                                                                       | What it shows                                                                   |
| -------------------------------------------------------------------------- | ------------------------------------------------------------------------------- |
| [`generator_context.cpp`](./runtime/generator_context.cpp)                 | Generator context, logging, dependencies, deterministic RNG and audio metadata. |
| [`beatmaps.cpp`](./runtime/beatmaps.cpp)                                   | Beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.   |
| [`sprites.cpp`](./runtime/sprites.cpp)                                     | Sprite commands, loop/trigger groups, state queries and command editing.        |
| [`animations_and_samples.cpp`](./runtime/animations_and_samples.cpp)       | Typed Animation and Sample handles, helpers, metadata and class relationships.  |
| [`layers_and_groups.cpp`](./runtime/layers_and_groups.cpp)                 | Layer listings, depth/index controls, flush/discard and nested groups.          |
| [`transactions.cpp`](./runtime/transactions.cpp)                           | Runtime and generator transaction rollback/commit behavior.                     |
| [`sprites2d.cpp`](./runtime/sprites2d.cpp)                                 | 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`sprites3d.cpp`](./runtime/sprites3d.cpp)                                 | 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`cameras.cpp`](./runtime/cameras.cpp)                                     | 2D and 3D camera value clients: creation, sampling and projections.             |
| [`scene_values.cpp`](./runtime/scene_values.cpp)                           | Generator scene-value factories, world space and timeline context.              |
| [`timeline_context.cpp`](./runtime/timeline_context.cpp)                   | Timeline context mapsets/difficulties, timeline-hosted scenes and world baking. |
| [`generator_scene_and_files.cpp`](./runtime/generator_scene_and_files.cpp) | Live generator scene operations and file-backed mapset/project queries.         |

## Libraries

| File                                             | What it shows                                                                            |
| ------------------------------------------------ | ---------------------------------------------------------------------------------------- |
| [`core.cpp`](./libraries/core.cpp)               | Core concepts: version, easing, origin vectors, bounds and raw math.                     |
| [`curve.cpp`](./libraries/curve.cpp)             | Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.   |
| [`parsing.cpp`](./libraries/parsing.cpp)         | Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives. |
| [`keyframe.cpp`](./libraries/keyframe.cpp)       | Keyframe helper client: constructors, channel transforms and generic call.               |
| [`timeline.cpp`](./libraries/timeline.cpp)       | Timeline helper client: composition, slicing, transforms and generic call.               |
| [`color.cpp`](./libraries/color.cpp)             | Color helper client: adjustments, mixing, gradients, spaces and channels.                |
| [`command.cpp`](./libraries/command.cpp)         | Command factories and editing helpers: selection, transforms, easing and quantization.   |
| [`origin.cpp`](./libraries/origin.cpp)           | Origin helper client: vectors, bounds, anchor resolution and 3D anchors.                 |
| [`easing.cpp`](./libraries/easing.cpp)           | Easing helper client: amplification, blending, remapping, sampling and generic call.     |
| [`helpers.cpp`](./libraries/helpers.cpp)         | Typed motion-graphics helper namespaces and the generated Helpers client.                |
| [`audio.cpp`](./libraries/audio.cpp)             | Audio library: FFT magnitudes and frequency queries.                                     |
| [`diagnostics.cpp`](./libraries/diagnostics.cpp) | Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.               |
| [`optimize.cpp`](./libraries/optimize.cpp)       | Optimize library: storyboard/beatmap optimization, export and live-model export.         |
| [`image.cpp`](./libraries/image.cpp)             | Image and ImageGen libraries: shapes, effects, processing, info and atlases.             |
| [`media.cpp`](./libraries/media.cpp)             | Media library: probing, frame extraction, encoding, audio extraction and video export.   |
| [`loop.cpp`](./libraries/loop.cpp)               | Loop library: detecting periodic signals in sampled values.                              |
| [`orientation.cpp`](./libraries/orientation.cpp) | Orientation library: resolving sprite orientation against a 3D camera context.           |
| [`subdivision.cpp`](./libraries/subdivision.cpp) | Subdivision library: tessellating a quad sprite against a projected grid.                |
| [`procedural.cpp`](./libraries/procedural.cpp)   | Procedural library: generating projected sprite cells from a source bitmap.              |
| [`text.cpp`](./libraries/text.cpp)               | Text library: styles, rendering, per-unit images and storyboard texts.                   |
| [`scene2d.cpp`](./libraries/scene2d.cpp)         | 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |
| [`scene3d.cpp`](./libraries/scene3d.cpp)         | 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |

The TypeScript `libraries/io` example is a JavaScript host helper with no
counterpart in the C++ SDK; C++ examples use `std::filesystem` / `std::fstream`
for their temporary files.

## Operations

[`operations/all_operations.cpp`](./operations/all_operations.cpp) is a
compile-checked operation coverage manifest listing **every** osbClient
operation with its tag, client expression, method name and call shape:

```powershell
.\examples\cpp\build.ps1 operations/all_operations
```

## Benchmark

[`benchmark/benchmark.cpp`](./benchmark/benchmark.cpp) times the per-call transport cost (`Engine.version`) and
`Parsing.parseOsb`, `Diagnostics.diagnoseOsb` and `Optimize.optimizeOsb` on a
generated storyboard of 4,000 sprites, and prints one `BENCH {json}` line.
`yarn bench` runs every SDK's benchmark and tabulates them; see
[the benchmarks page](../../docs/benchmarks.md).

```powershell
.\examples\cpp\build.ps1 benchmark/benchmark
```

## Building and running

Run from the repository root. The helper script locates MSVC with `vswhere` on
Windows and falls back to a system `c++` compiler on other hosts. It builds
against [`packages/cpp`](../../packages/cpp) and [`examples/cpp`](../../examples/cpp),
and writes outputs under `build/` inside that examples folder.

```powershell
# Build and run one example
.\examples\cpp\build.ps1 storyboard/simple_storyboard
.\examples\cpp\build.ps1 runtime/sprites
.\examples\cpp\build.ps1 libraries/core

# Build or run without executing, list, or clean build outputs
.\examples\cpp\build.ps1 libraries/core -NoRun
.\examples\cpp\build.ps1 -List
.\examples\cpp\build.ps1 -Clean

# Build and run every example
.\examples\cpp\build.ps1 -All
```

On PowerShell 7 on Linux/macOS the same script works with `./examples/cpp/build.ps1`;
for example:

```bash
./examples/cpp/build.ps1 storyboard/simple_storyboard
```

If `osb_native` has not been built yet, the script runs
`cargo build -p osb-native` (debug). Pass `-Release` to use a release build; only
build for release when needed. You can also compile a single example manually
from the repository root.

Windows / MSVC (from a Developer Command Prompt, or after calling
`VsDevCmd.bat`):

```bat
cl /nologo /std:c++17 /EHsc /I packages\cpp /I examples\cpp ^
  examples\cpp\storyboard\simple_storyboard.cpp ^
  /Fo:examples\cpp\build\simple_storyboard.obj ^
  /Fe:examples\cpp\build\simple_storyboard.exe
.\examples\cpp\build\simple_storyboard.exe
```

Portable C++ compiler:

```bash
c++ -std=c++17 -I packages/cpp -I examples/cpp \
  examples/cpp/storyboard/simple_storyboard.cpp -o examples/cpp/build/simple_storyboard
./examples/cpp/build/simple_storyboard
```

### Host and binding notes

- File-backed examples use the shared `attempt` helper and report
  `unavailable` instead of aborting when a host tool or file is unavailable.
  In particular, `libraries/media` extracts frames and exports video, while
  `Media.extractAudio` reports `unavailable` when the generated image-sequence
  clip has no audio stream.
- A few generated `osb_client` option structs model tagged JSON objects as
  plain strings. Those examples (`libraries/orientation.cpp`,
  `libraries/procedural.cpp` and `libraries/subdivision.cpp`) send the same
  tagged bridge request through `Library::exec` so the example stays runnable
  while still using the header-only C++ binding. Runtime camera and 3D scene
  state examples construct the SDK's typed models directly.
- Examples create deterministic temporary directories under the system temp
  directory named `osbtk-cpp-*` and remove them on exit. The full storyboard
  pipeline keeps its generated runtime asset root at
  `osbtk-cpp-angelic-layer` so generated `sb/lyrics/...` texture paths resolve
  there without writing into the fixture mapset.
