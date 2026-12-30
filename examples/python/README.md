# Python SDK examples

These examples use the public `osbtk` entry point, its generated models and
clients, and the handle-bound runtime clients. Examples are grouped by category
folder, with each example in its own runnable file. Shared fixtures, temporary
file staging and host helpers live in
[`helpers.py`](./helpers.py); it also adds [`packages/python`](../../packages/python)
to `sys.path`, so no install step is required in a checkout.

## Storyboard

The full storyboard pipeline entry point is intentionally thin: the storyboard is built by the storyboard sources in [`storyboard/angelic/`](./storyboard/angelic), split by beatmap presets and 2D/3D effect modules. The docs page for the full pipeline includes those sources with the layer setup and 3D-bake walkthrough.

| File                                                        | What it shows                                                                                                                                                                                                                                                                                                                                             |
| ----------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [`simple_storyboard.py`](./storyboard/simple_storyboard.py) | A runnable minimal storyboard: `create_storyboard` scope, layers, sprites, typed animation/sample handles, commands, loop/trigger groups, nested groups, diagnostics, `.osb` export and parsing.                                                                                                                                                          |
| [`full_pipeline.py`](./storyboard/full_pipeline.py)         | End-to-end pipeline recreating the "Angelic layer (Kurubukko Remix)" storyboard by [tochiii](https://osu.ppy.sh/users/3664366) ([mapset](https://osu.ppy.sh/beatmapsets/2301567)) with live 2D effects, fixture mapset beatmap data, runtime layer text and 3D world bakes, then diagnostics, optimized `.osb` export, parser round-trip and file output. |

## Runtime

| File                                                                     | What it shows                                                                   |
| ------------------------------------------------------------------------ | ------------------------------------------------------------------------------- |
| [`generator_context.py`](./runtime/generator_context.py)                 | Generator context, logging, dependencies, deterministic RNG and audio metadata. |
| [`beatmaps.py`](./runtime/beatmaps.py)                                   | Beatmap loading, mapset context queries and the Beatmap/ControlPoint clients.   |
| [`sprites.py`](./runtime/sprites.py)                                     | Sprite commands, loop/trigger groups, state queries and command editing.        |
| [`animations_and_samples.py`](./runtime/animations_and_samples.py)       | Typed Animation and Sample handles, helpers, metadata and class guards.         |
| [`layers_and_groups.py`](./runtime/layers_and_groups.py)                 | Layer listings, depth/index controls, flush/discard and nested groups.          |
| [`transactions.py`](./runtime/transactions.py)                           | Runtime and generator transaction rollback/commit behavior.                     |
| [`sprites2d.py`](./runtime/sprites2d.py)                                 | 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`sprites3d.py`](./runtime/sprites3d.py)                                 | 3D sprites and scene leaves: sprite, triangle, line, mesh, node and object.     |
| [`cameras.py`](./runtime/cameras.py)                                     | 2D and 3D camera value clients: creation, sampling and projections.             |
| [`scene_values.py`](./runtime/scene_values.py)                           | Generator scene-value factories, world space and timeline context.              |
| [`timeline_context.py`](./runtime/timeline_context.py)                   | Timeline context mapsets/difficulties, timeline-hosted scenes and world baking. |
| [`generator_scene_and_files.py`](./runtime/generator_scene_and_files.py) | Live generator scene operations and file-backed mapset/project queries.         |

## Libraries

| File                                           | What it shows                                                                            |
| ---------------------------------------------- | ---------------------------------------------------------------------------------------- |
| [`core.py`](./libraries/core.py)               | Core concepts: version, easing, origin vectors, bounds and raw math.                     |
| [`curve.py`](./libraries/curve.py)             | Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and booleans.   |
| [`parsing.py`](./libraries/parsing.py)         | Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives. |
| [`keyframe.py`](./libraries/keyframe.py)       | Keyframe helper client: constructors, channel transforms and generic call.               |
| [`timeline.py`](./libraries/timeline.py)       | Timeline helper client: composition, slicing, transforms and generic call.               |
| [`color.py`](./libraries/color.py)             | Color helper client: adjustments, mixing, gradients, spaces and channels.                |
| [`command.py`](./libraries/command.py)         | Command factories and editing helpers: selection, transforms, easing and quantization.   |
| [`origin.py`](./libraries/origin.py)           | Origin helper client: vectors, bounds, anchor resolution and 3D anchors.                 |
| [`easing.py`](./libraries/easing.py)           | Easing helper client: amplification, blending, remapping, sampling and generic call.     |
| [`helpers.py`](./libraries/helpers.py)         | Typed motion-graphics helper functions and the generated Helpers client.                 |
| [`audio.py`](./libraries/audio.py)             | Audio library: FFT magnitudes and frequency queries.                                     |
| [`diagnostics.py`](./libraries/diagnostics.py) | Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.               |
| [`optimize.py`](./libraries/optimize.py)       | Optimize library: storyboard/beatmap optimization, export and live-model export.         |
| [`image.py`](./libraries/image.py)             | Image and ImageGen libraries: shapes, effects, processing, info and atlases.             |
| [`media.py`](./libraries/media.py)             | Media library: probing, frame extraction, encoding, audio extraction and video export.   |
| [`loop.py`](./libraries/loop.py)               | Loop library: detecting periodic signals in sampled values.                              |
| [`orientation.py`](./libraries/orientation.py) | Orientation library: resolving sprite orientation against a 3D camera context.           |
| [`subdivision.py`](./libraries/subdivision.py) | Subdivision library: tessellating a quad sprite against a projected grid.                |
| [`procedural.py`](./libraries/procedural.py)   | Procedural library: generating projected sprite cells from a source bitmap.              |
| [`text.py`](./libraries/text.py)               | Text library: styles, rendering, per-unit images and storyboard texts.                   |
| [`scene2d.py`](./libraries/scene2d.py)         | 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |
| [`scene3d.py`](./libraries/scene3d.py)         | 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.             |

## Operations

[`operations/all_operations.py`](./operations/all_operations.py) is an operation
coverage manifest listing **every** osbClient operation with its tag, client
expression, method name and call shape:

```bash
python examples/python/operations/all_operations.py
```

## Benchmark

[`benchmark/benchmark.py`](./benchmark/benchmark.py) times the per-call transport cost (`Engine.version`) and
`Parsing.parseOsb`, `Diagnostics.diagnoseOsb` and `Optimize.optimizeOsb` on a
generated storyboard of 4,000 sprites, and prints one `BENCH {json}` line.
`yarn bench` runs every SDK's benchmark and tabulates them; see
[the benchmarks page](../../docs/benchmarks.md).

```bash
python examples/python/benchmark/benchmark.py
```

## Running

The examples locate [`packages/python`](../../packages/python) and the native
library automatically from a repository checkout. Build the native library
first if it is not already present (`cargo build -p osb-native` builds debug by
default; add `--release` only for release builds).

Run any example from the repository root:

```bash
python examples/python/storyboard/simple_storyboard.py
python examples/python/runtime/generator_context.py
python examples/python/libraries/core.py
```

Every runnable file under `storyboard/`, `runtime/` and `libraries/` follows the
same command shape:

```bash
python examples/python/<category>/<example>.py
```

Check syntax (and byte-compile) every example together:

```bash
python -m compileall -q examples/python
```

## Notes and SDK limitations

- The Python SDK does not expose a filesystem IO library (`client.io`), so there is
  no `libraries/io.py` mirror. Examples stage and remove temporary files through
  standard-library `pathlib`/`tempfile` helpers in `helpers.py`.
- Some generated clients are not attached to the `client` singleton on the Python
  SDK (`Generator`, `Loop`, `Orientation`, `Subdivision`, `Procedural`, `Text`,
  camera and 3D value clients). Those examples build the generated client with
  the exported `STATELESS` client binding and its `*API` class.
- `Color.apply` and `Color.applyChannel` hit the same flattened `op` key
  collision as the TypeScript examples, so [`color.py`](./libraries/color.py)
  reports them through `attempt`; the `client.helpers.lighten(...)`-style helpers
  are the working equivalent.
- `Audio.getFftFrequency` is not wired to an operation in the native bridge, so
  [`audio.py`](./libraries/audio.py) reports it through `attempt`. Live generator
  frequency queries work in the runtime examples.
- `Camera3d.toScreenSpace` returns `z: null` from the native bridge, which the
  generated `Vector4` model rejects; [`cameras.py`](./runtime/cameras.py)
  captures that call through `attempt` while the other camera operations run.
- `Media.extractAudio` needs an input with an audio stream; [`media.py`](./libraries/media.py)
  exports an audio-bearing storyboard clip before extracting audio.
- In [`scene3d.py`](./libraries/scene3d.py), the scene camera gets a position
  keyframe so the bake emits a concrete projected depth for every sprite.
