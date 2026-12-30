# Authoring and `.osb` round-trips

The SDKs expose one class tree: `Generator`/`Layer`/`Sprite` for the live
storyboard, `Scene2d`/`Scene3d` for scene values, `Parsing` for `.osu`/`.osb`
input, `Optimize` for `.osb` transformation/export, and stateless library
classes such as `Engine`, `Color`, `Math` and `Origin` for core helpers.

There is **no separate `Generator.exportOsb` operation**. `.osb` export is the
optimizer's lossless exporter, exposed as `Optimize.optimizeOsb`; with all
optimization options off it re-serializes the parsed storyboard unchanged. The
built live model is read back with `Generator.storyboard()`.

**Contents**

- [TypeScript authoring](#typescript-authoring)
- [Generated package and category layout](#generated-package-and-category-layout)
- [osu! storyboard and playfield conventions](#osu-storyboard-and-playfield-conventions)
- [Beatmaps, timing and hitsounds](#beatmaps-timing-and-hitsounds)
- [Model collection indexes and sorter keys](#model-collection-indexes-and-sorter-keys)
- [`.osb` parsing and export](#osb-parsing-and-export)
- [Rust](#rust)
- [C# / Java / Python / Go / C++](#c-java-python-go-c)
- [Scene values](#scene-values)
    - [Scene-object client inheritance](#scene-object-client-inheritance)
    - [Generic storyboard sprites and sprite groups as children](#generic-storyboard-sprites-and-sprite-groups-as-children)
    - [Effect layers and effect factories](#effect-layers-and-effect-factories)
- [Worlds, scenes, cameras and timelines](#worlds-scenes-cameras-and-timelines)
- [Layer objects, command sampling and generate options](#layer-objects-command-sampling-and-generate-options)
- [Media export and hardware acceleration](#media-export-and-hardware-acceleration)
- [After Effects baking and native storyboard features](#after-effects-baking-and-native-storyboard-features)
- [Memory limits](#memory-limits)
- [Progress callbacks](#progress-callbacks)

## TypeScript authoring

The safe authoring path is `createStoryboard(callback)`,
`createStoryboard(width, callback)`, `createStoryboard(width, height, callback)`
or `createStoryboard(options, callback)`. It creates the runtime, passes it to
the callback as `generator` and disposes it afterwards by default, including
when the callback throws or rejects. `StoryboardOptions` extends
`GeneratorContextOptions` (the generator width, height, paths, name, folder,
RNG seed and the `filesystem` context) and adds `dispose` (default `true`).
`filesystem` selects `native` (the default persisted filesystem), `memory` (an
in-memory filesystem), or in TypeScript the resolved `node`/`browser`/`auto`
host context. Write results report whether content was persisted through their
`written` flag. Set `dispose: false` to keep the runtime alive after the
callback for explicit cleanup; the callback's result (for example the built
storyboard model) is returned. The runtime client returned by `createClient()`
also exposes this as `client.create(...)` with the same overloads. The package
exports no default client singleton; create an instance explicitly when you
want the client facade. Generated methods likewise take
required fields positionally (for example
`layer.createSprite('sb/dot.png', OsbOrigin.Centre)`) before the options form.

```ts
import { OsbEasing, OsbOrigin, createStoryboard } from '@tochii/osb-sdk-js';

const storyboard = createStoryboard(generator => {
    const layer = generator.getLayer('Foreground');
    const sprite = layer.createSprite('sb/dot.png', OsbOrigin.Centre, {
        x: 320,
        y: 240,
    });
    sprite.move(OsbEasing.OutQuad, 0, 1000, { x: 320, y: 240 }, { x: 320, y: 100 });
    sprite.fade([0.42, 0, 0.58, 1], 0, 1000, 0, 1);
    sprite.endGroup();
    return generator.storyboard();
});

console.log(`layers: ${storyboard.layers.length}`);

// Resolution can be passed positionally or through the options object:
const custom = createStoryboard(800, 600, generator => {
    return generator.storyboard();
});
const same = createStoryboard({ width: 800, height: 600 }, generator => {
    return generator.storyboard();
});
```

Explicit `new Generator(...)` / `generator.dispose()` remains available for
hosts that need to manage the runtime lifetime themselves.
`GeneratorOptions` extends `GeneratorContextOptions` with an optional
`configuration` fallback used by the generated clients. `Generator` owns a live
runtime session; remember to dispose it after use. The public `Generator` owns
the runtime bridge and its factory-created clients share it. Runtime value
clients such as `Scene2d`, `Node2d`, `Sprite2d`, `Beatmap` and `Camera2d` can
also be constructed directly around value models.

## Generated package and category layout

The generated SDK packages live beside the other packages in
[`packages/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages):

- [`packages/js`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/js)
  (`@tochii/osb-sdk-js`) with raw generated code under
  [`packages/js/src/generated`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/js/src/generated)
  (`models/`, `api/`, `client/`) and the handwritten transport seam in
  [`packages/js/src/interceptor.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/packages/js/src/interceptor.ts).
- [`packages/wasm`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/wasm)
  (`@tochii/osb-sdk-wasm`, the standalone WebAssembly SDK) with the WASM
  runtime, generated stateless noun classes, node/browser IO hosts and public
  type subpaths.
- [`packages/csharp`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/csharp),
  [`packages/cpp`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/cpp),
  [`packages/go`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/go),
  [`packages/java`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/java),
  [`packages/python`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/python)
  for the native bindings and their generated SDKs, and
  [`packages/openapi/osbtk.openapi.json`](https://github.com/tochiResources/osb-toolkit/blob/dev/packages/openapi/osbtk.openapi.json)
  for the checked-in contract.
- [`crates/osb-sdk/src/models`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-sdk/src/models)
  for the Rust SDK models.

OpenAPI models, API files and clean clients are organized by semantic
categories (`audio`, `beatmap`, `color`, `command`, `core`, `curve`,
`diagnostics`, `easing`, `effects`, `image`, `interop`, `io`, `keyframe`,
`loops`, `media`, `optimize`, `orientation`, `parsing`, `procedural`,
`project`, `scene`, `storyboard`, `storyboarding`, `subdivision`, `text`,
`timeline`) as described by
[`scripts/generate-openapi/layout.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/scripts/generate-openapi/layout.ts).
API request and result models (names ending in `Request` or `Result`) are
grouped under an additional `models/api/<category>` subfolder in the
folder-based SDKs (for example
[`packages/js/src/generated/models/api/scene/WorldCreateRequest.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/packages/js/src/generated/models/api/scene/WorldCreateRequest.ts),
[`packages/python/osbtk/models/api/scene/world_create_request.py`](https://github.com/tochiResources/osb-toolkit/blob/dev/packages/python/osbtk/models/api/scene/world_create_request.py),
[`packages/csharp/tochiRes.osbTK/src/Generated/Model/Api/Scene/WorldCreateRequest.cs`](https://github.com/tochiResources/osb-toolkit/blob/dev/packages/csharp/tochiRes.osbTK/src/Generated/Model/Api/Scene/WorldCreateRequest.cs)
and
[`crates/osb-sdk/src/models/api/scene/world_create_request.rs`](https://github.com/tochiResources/osb-toolkit/blob/dev/crates/osb-sdk/src/models/api/scene/world_create_request.rs)).
Languages
that support folder-based code splitting (`TypeScript`, `C#`, `Python`,
`Rust`, `C++`) place raw models/APIs/clients under category folders while
preserving their public namespaces or package re-exports (for example, C#
keeps `tochiRes.osbTK.Model` and `tochiRes.osbTK.Api` unchanged regardless of
the category folder and uses PascalCase `Generated/{Api,Client,Model}`
folders, Rust re-exports every model from `osb_sdk::models`, and C++ keeps the
root umbrella headers while splitting implementation under
[`packages/cpp/osbtk/sdk/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/cpp/osbtk/sdk)
and
[`packages/cpp/osbtk/osb_client/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/cpp/osbtk/osb_client)
with `options/<category>`, `serializers/<category>`, `base/<category>`,
`clients/{stateless,runtime}/<category>` and
`impl/<section>/<category>/<Tag>.hpp`). Namespace-coupled SDK layouts (`Java`
packages and `Go` packages) keep their section package layout.

The cross-platform build pipeline is driven by `yarn sdk:build` (see
[`scripts/build.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/scripts/build.ts))
and `yarn sdk:test` (see
[`scripts/test-sdk.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/scripts/test-sdk.ts)).
It stages native runtime libraries and built SDK packages for each target under
`dist/sdk/<target>/` with a manifest, and `yarn sdk:test --target <target>` runs
the examples in
[`examples/`](https://github.com/tochiResources/osb-toolkit/tree/dev/examples)
against those staged packages (switching imports from workspace sources to the
built artifacts). Rust and SDK builds default to the debug/dev profile; pass
`--release` (or use `yarn sdk:build:release`) only when release artifacts are
needed. The dbx-managed
[`.github/workflows/sdk.yml`](https://github.com/tochiResources/osb-toolkit/blob/dev/.github/workflows/sdk.yml)
matrix runs the debug build/test flow on Windows, Linux, macOS and WASM runners,
while
[`.github/workflows/release.yml`](https://github.com/tochiResources/osb-toolkit/blob/dev/.github/workflows/release.yml)
uses `yarn sdk:build:release`.

Changelog versioning uses the `individual` target so each workspace only bumps
when its own source or a dependency changed. The top-level `changelog` config
defines the shared commitlint scopes (including each SDK) and bump rules, while
`toolchain.hooks.afterVersion` runs `yarn sdk:changelog` after dbx writes the
root and Yarn workspace changelogs.
[`scripts/changelog.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/scripts/changelog.ts)
reads the new root version and latest root changelog entry, matches its commits
by scope or by SDK/shared source paths, and updates the non-workspace SDK
manifests plus per-SDK release notes under
[`packages/csharp/tochiRes.osbTK/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/csharp/tochiRes.osbTK),
[`packages/java/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/java),
[`packages/python/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/python),
[`packages/go/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/go),
[`packages/cpp/`](https://github.com/tochiResources/osb-toolkit/tree/dev/packages/cpp)
and
[`crates/osb-sdk/`](https://github.com/tochiResources/osb-toolkit/tree/dev/crates/osb-sdk).
SDKs with no related commits are skipped. The hook payload
(`cwd`, `version`, `changelog`) is passed as JSON via `--hook-info`; run
`yarn sdk:changelog --dry-run` to preview changes without writing.
`yarn dbx changelog --format-only` reformats the root and Yarn workspace
changelogs, and `yarn sdk:changelog --format-only` applies the same formatter to
the C#, Java, Python, Go, Rust and C++ SDK changelogs.

The dbx-managed changelog workflow runs on `dev` and commits changelog/version
updates back to `dev`; it does not open release PRs automatically. The
dbx-managed
[`.github/workflows/release.yml`](https://github.com/tochiResources/osb-toolkit/blob/dev/.github/workflows/release.yml)
workflow runs only on pushes to `main`: it creates the `v<version>` git tag and
GitHub Release with the grouped root release notes, builds and tests the staged
SDK artifacts across Windows, Linux, macOS and WASM, then runs
`yarn sdk:publish`
([`scripts/publish-sdks.ts`](https://github.com/tochiResources/osb-toolkit/blob/dev/scripts/publish-sdks.ts)).
Publishing is gated by per-SDK version tags, so unchanged SDKs are skipped; use
`yarn sdk:publish --dry-run` to preview the planned publishes locally. The
publish job uses GitHub OIDC trusted publishing for npm, NuGet, PyPI and
crates.io (plus the built-in `GITHUB_TOKEN` for Go tags and the GitHub
Release); Maven Central currently still requires Central Portal and GPG signing
credentials as repository secrets.

The build staging pipeline copies the root [`LICENSE`](https://github.com/tochiResources/osb-toolkit/blob/dev/LICENSE) into each SDK distribution
folder and package output (NuGet, Maven JAR, Python wheel, Go module, staged
Rust crates, C++ headers, and npm tarballs), with the package metadata pointing
at the bundled license file.

Clean client classes are split by runtime-ness and category:

- Stateless classes live under `client/libraries/<category>/` (the core
  section stays `client/core/<category>/`; if a section ever mixes runtime and
  stateless classes it splits into `<section>/stateless/` and
  `<section>/runtime/`).
- Runtime classes live under `client/runtime/<category>/`.
- Base classes mirror the same paths under `client/base/` (Python:
  `client/_base/`).
- Stateless classes are always abstract and define no constructors. Runtime
  classes are abstract except for the concrete `Generator` superset, and their
  constructors receive the client configuration and generated API client.

## osu! storyboard and playfield conventions

The shared osu! geometry constants are available in every SDK as
`StoryboardField` and `OsuPlayfield`, both as static constants and as stateless
bridge operations (`StoryboardField.getSizeCompact` etc.) listed in the
[SDK reference](/reference/sdk/). The values are defined once
in Rust and used by the runtime, preview builder, diagnostics and native bridge:

| Constant                                | Value                   | Meaning                                                                                                            |
| --------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `StoryboardField.SizeCompact`           | `(640, 480)`            | Compact 4:3 storyboard canvas (default generator resolution).                                                      |
| `StoryboardField.SizeWidescreen`        | `(854, 480)`            | Widescreen 16:9 storyboard canvas.                                                                                 |
| `StoryboardField.BoundsCompact`         | `(0, 0)..(640, 480)`    | Compact storyboard bounds.                                                                                         |
| `StoryboardField.BoundsWidescreen`      | `(-107, 0)..(747, 480)` | Widescreen storyboard bounds.                                                                                      |
| `OsuPlayfield.Size`                     | `(512, 384)`            | Playfield / editor grid size used by hit-object coordinates.                                                       |
| `OsuPlayfield.Centre`                   | `(320, 240)`            | Storyboard centre.                                                                                                 |
| `OsuPlayfield.PlayfieldCentre`          | `(256, 192)`            | Playfield centre in playfield coordinates.                                                                         |
| `OsuPlayfield.StoryboardSize`           | `(640, 480)`            | Compact storyboard size used for playfield conversion.                                                             |
| `OsuPlayfield.StoryboardWidescreenSize` | `(854, 480)`            | Widescreen storyboard size.                                                                                        |
| `OsuPlayfield.StoryboardOffset`         | `(64, 56)`              | Add this to playfield coordinates to get storyboard coordinates.                                                   |
| `OsuPlayfield.HitobjectStackingOffset`  | `6.4`                   | Base stacking offset per stack step at object scale 1 (applied negatively on both axes and scaled by circle size). |
| `OsuPlayfield.ObjectRadius`             | `64`                    | Base hit-object radius before circle-size scaling.                                                                 |

`OsuPlayfield` also exposes the nine compact storyboard origins (`TopLeft`,
`TopCentre`, `TopRight`, `CentreLeft`, `Centre`, `CentreRight`, `BottomLeft`,
`Bottom`/`BottomCentre`, `BottomRight`) and their widescreen equivalents.

```ts
import { OsuPlayfield, StoryboardField } from '@tochii/osb-sdk-js';

const field = StoryboardField.SizeWidescreen; // { x: 854, y: 480 }
const offset = OsuPlayfield.StoryboardOffset; // { x: 64, y: 56 }
```

```csharp
using tochiRes.osbTK.Client.Core;

Vector2 field = StoryboardField.SizeWidescreen;
Vector2 offset = OsuPlayfield.StoryboardOffset;
```

```java
Vector2 field = moe.tochi.osbtk.client.core.StoryboardField.SizeWidescreen;
Vector2 offset = moe.tochi.osbtk.client.core.OsuPlayfield.StoryboardOffset;
```

```python
from osbtk import OsuPlayfield, StoryboardField

field = StoryboardField.SizeWidescreen
offset = OsuPlayfield.StoryboardOffset
```

```go
client, _ := clientkit.New()
field := client.StoryboardField.SizeWidescreen()
offset := client.OsuPlayfield.StoryboardOffset()
```

```rust
use osb_sdk::osb_client::{OsuPlayfield, StoryboardField};

let field = StoryboardField::SIZE_WIDESCREEN;
let offset = OsuPlayfield::STORYBOARD_OFFSET;
```

```cpp
auto field = osbtk::osb_client::StoryboardField::SizeWidescreen;
auto offset = osbtk::osb_client::OsuPlayfield::StoryboardOffset;
```

## Beatmaps, timing and hitsounds

`Parsing.parseOsu` reads an `.osu` file into the typed `Beatmap` model
(metadata, difficulty, control points, combo colours, breaks, hit objects and
`formatVersion`); `Parsing.exportOsu` writes it back. The parser mirrors osu!'s
legacy decoding rules:

- Files with `formatVersion` `1..=4` receive osu!'s `+24ms` timing offset on
  `PreviewTime`, timing points, breaks, `[Events]` timing and hit-object
  start/end times. `exportOsu` subtracts it again so round-trips preserve the
  original timestamps.
- `ApproachRate` falls back to `OverallDifficulty` when omitted; malformed or
  out-of-range timing and difficulty values are clamped the same way as osu!
  (beat length `6..=60000ms`, slider multiplier limits, hit-object volumes
  `0..=100`, green-line speeds `0.1..=10`).
- Slider `controlPoints` are stored **relative to the object's start position**
  with an implicit `(0, 0)` first point. For example an `.osu` slider
  `B|100:100|200:0` at `(250, 100)` has relative points `(0,0)`, `(-150, 0)`,
  `(-50, -100)`. `exportOsu` converts them back to absolute `.osu` points and
  omits the implicit first point. `SliderData` also exposes `pixelLength` (the
  effective slider distance), `repeats`, `travelCount`, `repeatCount`,
  `travelDuration` and `tipPosition`.
- Multi-segment sliders preserve every segment's curve type in
  `SliderData.segments` (`{ startIndex, curveType }` entries in path order,
  starting at index `0`; a new entry marks the shared control point where the
  next segment starts). The parser follows osu!'s path-string rules: explicit
  `|B|`/`|C|`/`|L|`/`|P|` descriptors, implicit segments created by repeated
  control points (legacy Catmull sliders merge adjacent implicit segments before
  format v128), and PerfectCurve edge cases (segments other than three points
  or collinear triples fall back to Bezier/Linear). `exportOsu` mirrors osu!'s
  legacy path encoder, emitting explicit descriptors where needed and duplicate
  coordinates for same-type implicit segments.
- Slider ticks, repeats and edge hitsounds follow osu!'s timing: beatmap
  `SliderMultiplier`/`SliderTickRate`, control-point offsets, reverse spans and
  the legacy tick-distance rules. `HitObject.nodeSamples` exposes the resolved
  per-node samples (head, repeats, tail) used for slider hitsound playback.

`Beatmap.hitsounds` resolves the sample bank and scheduled hitsound timeline
for a `Beatmap` without returning audio bytes:

```ts
import { Beatmap } from '@tochii/osb-sdk-js';

const parsed = client.parsing.parseOsu({ text: osuText });
const beatmap = new Beatmap(parsed);
const { samples, events } = beatmap.hitsounds({
    mapsetPath: 'path/to/mapset', // optional: mapset custom samples
    skinPath: 'path/to/skin.osk', // optional: defaults to the bundled skin
    skinHitsounds: false, // prefer mapset samples (default false)
    audioOffset: 0, // optional osu! audio offset in ms (positive = objects earlier)
});
beatmap.dispose();
```

Each `samples[]` entry has a `name` source key (`mapset:...` or `skin:...`) and
`extension`; each `events[]` entry has `time`, `sample` index, `volume`
(`0..=1`) and an optional `duration` for looped sounds. Custom sample banks
follow osu!: unbundled user skins ignore custom-bank suffix files, while mapset
samples are consulted only when the effective custom sample set is `>= 1`
(with suffixed mapset files preferred for sets `>= 2`). `LayeredHitSounds: 0`
in a skin suppresses layered normal samples while keeping additions.

## Model collection indexes and sorter keys

Nodes, sprites and storyboard layers returned by runtime operations expose a
read-only integer `index` field that is populated from collection position:

| Model                            | `index` meaning                                                                      |
| -------------------------------- | ------------------------------------------------------------------------------------ |
| `Node2d`, `Node3d`               | Zero-based position among its parent's children (`0` for a root or standalone node). |
| `StoryboardSprite`, `SpriteInfo` | Zero-based index within its layer (`SpriteInfo.index` equals `SpriteInfo.sprite`).   |
| `StoryboardLayer`                | Zero-based index in the storyboard draw order.                                       |

Read-only indexes do not need to be supplied by callers: generated constructors
default them to `0`, and SDK request serialization omits read-only fields while
runtime responses still populate them. In languages that can enforce
read-only access (such as TypeScript `readonly` and C#/Java private setters),
attempting to assign the field after construction is rejected.

`Node3d` keeps the index-sorter key separate in `sortIndex` (`sort_index` in
Rust). The `byIndex` and `byIndexReversed` sorters compare `sortIndex`, while
`index` always reports the node's position among its siblings.

## `.osb` parsing and export

```ts
import { createClient } from '@tochii/osb-sdk-js';

const client = createClient();
const text = await client.io.readString({ path: 'storyboard.osb' });

// Parse into the typed model (summary/validation path).
const parsed = client.parsing.parseOsb(text);

// Losslessly re-serialize, or optimize with the same pass.
const { osb: exported, stats } = client.optimize.optimizeOsb(text, {
    removeRedundant: false,
    deduplicate: false,
    mergeAdjacent: false,
});
const written = await client.io.writeString({ path: 'storyboard.out.osb', content: exported });
console.log(parsed.spriteCount, stats);
```

To export the **live authored model** (the object returned by
`Generator.storyboard()`) rather than `.osb` text, use
`Optimize.optimizeStoryboard`:

```ts
const model = generator.storyboard();
const { osb: text, stats } = client.optimize.optimizeStoryboard(model, {});
```

With all options off it serializes the model to `.osb`; the same options as
`optimizeOsb` apply (deduplication, merging, splitting, flattening loops and
triggers, sprite de-duplication and ordering).

**Sampling, simplification and smoothing on their own.** The reducers that
generation uses are also `Optimize` operations:

- `reduceKeyframes(keyframes, { sampling })` simplifies a keyframe list (any
  number of value components) with `DouglasPeucker` (the default),
  `Visvalingam`, `Optimal`, `EasingFit` or `Raw`, plus optional smoothing,
  start/end thresholds and rounding. With no sampling it uses a `0.01`
  tolerance and 3 decimals.
- `smoothKeyframes(keyframes, { smoothing })` removes jitter with the zero-phase
  One Euro filter and keeps every keyframe.
- `reduceCommands(storyboard, { sampling, timeStep })` resamples an existing
  storyboard's sprite commands per kind and simplifies them. A kind is only
  replaced when the result has fewer commands. Without a sampling it uses the
  generate defaults.

```ts
const { keyframes } = client.optimize.reduceKeyframes(tracked, {
    sampling: { algorithm: SamplingAlgorithm.Optimal, tolerance: 0.5, smoothing: {} },
});
const reduced = client.optimize.reduceCommands(model);
```

Generation needs no sampling setup either. Every sampled kind defaults to
Douglas-Peucker at a 16 ms step with 3 decimals, with a tolerance of 0.1 px for
moves, 0.001 for scale, rotation and fade, and 0.002 for color.

The same operations are `Parsing.ParseOsb` / `Optimize.OptimizeOsb` (C#),
`osb.Parsing.parseOsb` / `osb.Optimize.optimizeOsb` (Java),
`client.parsing.parse_osb` / `client.optimize.optimize_osb` (Python),
`Parsing.ParseOsb` / `Optimize.OptimizeOsb` (Go), and
`Parsing::parse_osb` / `Optimize::optimize_osb` (C++). Stateless clients are
static and cannot be instantiated; runtime clients other than `Generator` come
from factory methods.

## Rust

`osb_sdk::osb_client::create_storyboard(|sb| ...)` runs a callback with a live
superset `Generator` and drops its runtime when the callback returns, errors or
panics; `create_storyboard_with(width, height, callback)` takes the global
runtime options through `impl Into<StoryboardOptions>` (a `StoryboardOptions`
value, a width, or a `(width, height)` tuple). Generated `<X>Options` structs
have `new(required fields)` constructors and `From` conversions so methods accept
either the options value or its required-field tuple. The callback returns a
`Result`, so the built model or another derived value can escape the scope:

```rust
use osb_sdk::models::{OsbEasing, OsbOrigin, Vector2};
use osb_sdk::osb_client::{create_storyboard, CreateSpriteOptions};

let storyboard = create_storyboard(|sb| -> Result<_, Box<dyn std::error::Error>> {
    let mut layer = sb.get_layer("Foreground")?;
    let mut sprite = layer.create_sprite(CreateSpriteOptions {
        position: Some(Vector2::new(320.0, 240.0)),
        ..CreateSpriteOptions::new("sb/dot.png".into(), OsbOrigin::Centre)
    })?;
    sprite.move_(
        OsbEasing::OutQuad,
        0.0,
        1000.0,
        Vector2::new(320.0, 240.0),
        Vector2::new(320.0, 100.0),
    )?;
    drop(sprite);
    drop(layer);
    Ok(sb.storyboard())
})?;
```

`create_storyboard_with((800.0, 600.0), |sb| ...)` (or
`create_storyboard_with(osb_sdk::StoryboardOptions { ..Default::default() }, |sb| ...)`)
passes non-default options; set `dispose: false` to leave the runtime alive.
`Generator::new` accepts anything convertible into `GeneratorOptions` (including
`(width, height)`, a width, or a context options value); remember to dispose or
drop it after use when initialized explicitly.

For `.osb` text use `Optimize::optimize_osb` (lossless when every option is
false) and `Parsing::parse_osb`/`parse_osu` for input. The runtime's scene bake
is `Generator.generateScene` with a `Scene` value (`{ scene2d }` or
`{ scene3d }`); it returns the baked model.

## C# / Java / Python / Go / C++

The safe scoped helper is available in every SDK; it initializes the runtime,
passes it to the callback and always releases it afterwards (including on
errors): `osb.Storyboarding.CreateStoryboard` (C#),
`osb.Storyboarding.createStoryboard` (Java), `create_storyboard` (Python),
`clientkit.CreateStoryboard` (Go) and `osbtk::osb_client::create_storyboard`
(C++). Each also has positional resolution overloads (`(width, callback)` and
`(width, height, callback)`) and an options form/value for the global runtime
options such as resolution; Go provides the equivalent
`CreateStoryboardWithWidth` and `CreateStoryboardWithSize`. All of them default
`dispose` to `true`; pass `Dispose = false` (C#), `.dispose(false)` (Java),
`StoryboardOptions(dispose=False)` (Python), a false `Dispose` pointer (Go),
`dispose: false` (Rust) or `dispose = false` (C++) to keep the runtime alive
after the callback and dispose or close it explicitly later. Generated method
overloads take required fields positionally, and generated options/models have
positional constructors for required fields.

```csharp
Storyboard storyboard = osb.Storyboarding.CreateStoryboard(800, 600, sb =>
{
    sb.GetLayer("Foreground").CreateSprite("sb/dot.png", OsbOrigin.Centre);
    return sb.Storyboard();
});
```

```java
Storyboard storyboard = osb.Storyboarding.createStoryboard(800, 600, sb -> {
    sb.getLayer("Foreground").createSprite("sb/dot.png", OsbOrigin.CENTRE);
});
```

```python
def author(sb):
    sb.get_layer("Foreground").create_sprite("sb/dot.png", "Centre")
    return sb.storyboard()


storyboard = create_storyboard(800, 600, author)
```

```go
err := clientkit.CreateStoryboardWithSize(800, 600, func(sb *osbClientRuntime.Generator) error {
    layer, _, err := sb.GetLayer(ctx, osbClientOptions.LayerHandleOptions{Name: shared.Ptr("Foreground")})
    if err != nil {
        return err
    }
    _, _, err = layer.CreateSprite(
        ctx,
        osbClientOptions.NewCreateSpriteOptions("sb/dot.png", osb.OSBORIGIN_CENTRE),
    )
    return err
})
```

```cpp
osbtk::osb_client::create_storyboard(library, 800.0, 600.0, [](osbtk::osb_client::Generator& sb) {
    auto layer = sb.get_layer("Foreground");
    layer.create_sprite("sb/dot.png", osbtk::sdk::OsbOrigin::Centre);
});
```

The public superset `Generator` owns the runtime in every SDK (C#
`Client.Runtime.Generator`, Java `moe.tochi.osbtk.client.runtime.Generator`,
Python `osbtk.Generator`, Go `client/runtime.Generator`, Rust
`osb_client::Generator`, C++ `osbtk::osb_client::Generator`); create it directly
for hosts that manage the lifetime themselves and dispose/close it afterwards.
Stateless clients are static and cannot be initialized. Among runtime clients,
`Generator` owns a live session, runtime value clients (`Scene2d`, `Node2d`,
`Beatmap`, ...) can be constructed directly around a value model, and
handle-based clients come from factory methods.
Read the built model with `Storyboard`/`storyboard()`; parse and export with each
SDK's `Parsing` and `Optimize` clients.

## Scene values

Scene value clients (`new Scene2d()` / `new Scene3d()`) create nodes and
layer-bound leaves; generators create scenes, cameras, worlds, groups and
timelines. A `Scene2d` value is `{ root }`; a `Scene3d` value is `{ nodes,
options? }`. Bake them with `generator.generateScene(...)`, or add them to a
`World` and call `World.generate`.

```ts
const generator = new Generator();
const sceneClient = new Scene2d();
const root = sceneClient.createNode({ name: 'root', layer: OsbLayer.Foreground });
const layer = sceneClient.getLayer2d('main', OsbLayer.Foreground);
const sprite = layer.createSprite('sb/dot.png', OsbOrigin.Centre);
const line = layer.createLine('sb/line.png', [100, 100], OsbOrigin.CentreLeft);
const triangle = layer.createTriangle('sb/tri.png', [100, 100], OsbOrigin.TopLeft);
const mesh = layer.createMesh('sb/mesh.png', OsbOrigin.TopLeft, null, {
    bitmapSize: [100, 100],
});

const rootNode = new Object2d(root.value);
let withChildren = rootNode.addChild(sprite.value).addChild(line.value);
withChildren = withChildren.addChild(triangle.value).addChild(mesh.value);
const scene = { root: withChildren.value };
const storyboard = generator.generateScene({ scene2d: scene });
rootNode.dispose();
sceneClient.dispose();
generator.dispose();
```

`Scene2d` layers create `Line2d`, `Triangle2d` and `Mesh2d` leaves with
`layer.createLine`, `layer.createTriangle` and `layer.createMesh`. `Line2d`
resolves its animated start/end/thickness to one stretched sprite, `Triangle2d`
to two filled sprites, and `Mesh2d` to one or two sprites per face (honouring
material names).

`Scene3d` uses the same shape: create nodes with `sceneClient.createNode(...)`,
get a 3D layer with `sceneClient.getLayer3d(...)`, create leaves with that
layer's `createSprite`/`createLine`/`createLineEx`/`createTriangle`/`createMesh`,
and add them to an `Object3d` tree. A 3D scene value is passed to
`generateScene({ scene3d })` and bakes through the default camera; use
`World.generate` to bake through a world-hosted camera.

```ts
const generator = new Generator();
const sceneClient = new Scene3d();
const node = sceneClient.createNode({ name: 'root', layer: OsbLayer.Foreground });
const layer = sceneClient.getLayer3d('main');
const sprite = layer.createSprite('sb/dot3d.png', 4);

const rootNode = new Object3d();
const withChildren = rootNode.addChild(node.value).addChild(sprite.value);
const scene3d = {
    nodes: withChildren.value.children ?? [],
    options: { endTime: 100 },
};
const storyboard = generator.generateScene({ scene3d });
rootNode.dispose();
sceneClient.dispose();
generator.dispose();
```

### Scene-object client inheritance

The public scene-object clients share one hierarchy over the generated base
classes:

- `Object2d` -> `Node2d` -> `Sprite2d` -> `Line2d`, `Triangle2d`, `Mesh2d` and
  `Animation2d`. `Camera2d` derives from `Node2d`, and `StoryboardObjectScene2d`
  -> `Scene2d` derives from `Object2d`.
- `Object3d` -> `Node3d` -> `Sprite3d` -> `Line3d`, `Triangle3d`, `Mesh3d` and
  `Animation3d`. `Camera3d` derives from `Node3d`, and `StoryboardObjectScene3d`
  -> `Scene3d` derives from `Object3d`.
- Runtime `Animation` inherits `Sprite`; the effect-layer clients
  `EffectLayer`/`EffectLayer2d`/`EffectLayer3d` derive from
  `Layer`/`Layer2d`/`Layer3d` with the effect add/remove/get operations;
  `World` inherits `StoryboardObjectGenerator`, and `World2d`/`World3d` inherit
  `World`.

Shared operations such as `addChild`, `addChildren` and `stateAt` are declared
once on `Object2d`/`Object3d` and inherited by their descendants. The generated
base/subset classes are abstract; the public runtime value clients are concrete
and can wrap a value directly or be obtained from factories. TypeScript, C#,
Java, Python and C++ use native inheritance; Go embeds base structs so methods
are promoted; Rust expresses the tree with `Object2d`/`Object3d` hierarchy
traits, `Deref` forwarding on scene leaves and `Object2dOps`/`Object3dOps`
trait supertraits for the generated `osb_client` classes.

### Generic storyboard sprites and sprite groups as children

Every child operation accepts an existing scene node, a generic
`StoryboardSprite`, or a `StoryboardLayer` (a layer or sprite group):
`Object2d` and its node/leaf descendants expose `addChild` and `addChildren`,
and `Object3d` and its descendants do likewise (union schemas `Node2dChild` and
`Node3dChild`).

- A `StoryboardSprite` becomes a 2D sprite node (a `Sprite2d` leaf plus
  `Transform2d` channels) or a 3D sprite node (`kind: "sprite"` with
  `position`, `spriteScale`, `spriteRotation`, `opacity`, `color` and `pivot`
  keyframes). Its transform commands are converted into node channels
  (move/moveX/moveY, scale/scaleVec, rotate, fade, color, anchor), loops and
  triggers are flattened into the channel timeline, initial horizontal/vertical
  flips are applied as the scale sign, and remaining parameter/`colorHsb`
  commands stay on the 2D sprite leaf. Animation metadata expands to 3D sprite
  frames.
- A `StoryboardLayer` becomes a group node named after the layer with its
  `osbLayer`; its sprites are converted recursively and `reverseDepth` reverses
  their order. 3D groups set `childrenInheritLayer` so leaves inherit the group
  layer like other 3D parent/child trees.
- An existing `Node2d`/`Node3d` is appended unchanged.

`addChildren` appends children in array order and reindexes existing and new
children, so `index` always matches sibling position. 3D operations reject
camera and scene children: cameras and scenes belong to worlds and timelines.
The runtime traits also provide bulk `add_children` helpers mirroring the
reference toolkit's `Add(children)` node API.

```ts
const rootNode = new Object2d(root.value);
const scene = {
    root: rootNode.addChildren([sprite.value, storyboardLayer.value]).value,
};
const rootNode3d = new Object3d();
const scene3d = {
    nodes: rootNode3d.addChildren([sprite.value, storyboardLayer.value]).value.children ?? [],
};
```

`Parsing.parseObj`/`parseStl`/`parseGltf`, `Subdivision.sprite`,
`Procedural.generate` and `Text.layout`/`plane` are generated library classes.
Generator-level helpers are also generated (`getLayer`, `createGroup`,
`createScene2d`, `createScene3d`, `createWorld`, `createNode2d`,
`createNode3d`, `createCamera2d`, `createCamera3d`, `createTimeline`,
`generateScene`, `beginTransaction`/`commitTransaction`/`rollbackTransaction` and
`audioDuration`). Generator getters resolve existing objects by index or name:
`getWorld`, `getGroup`, `getNode`, `getNode2d`, `getScene`, `getCamera` and
their dimension-specific `getNode2d`/`getNode3d`, `getCamera2d`/`getCamera3d`
counterparts.

For legacy storyboard layers, `getLayer` is the only get-or-create entry point.
It accepts a `name` (resolving an existing layer or creating a named custom
layer on first use with an optional `osbLayer` assignment) or an `index`
(searching layers in draw order, optionally filtered by `osbLayer`):

```ts
const lyrics = sb.getLayer('Lyrics', OsbLayer.Overlay); // resolves or creates
const hud = sb.getLayer('Hud', OsbLayer.Pass); // resolves or creates
const background = sb.getLayer(0);
const foreground = sb.getLayer(0, OsbLayer.Foreground);
```

Layers and groups can host nested groups. A `Group` exposes the layer container
operations (sprites, animations, samples, flush/discard, depth ordering) and
sprite-style transform commands that resolve with vector math into every
descendant sprite:

```ts
const group = foreground.createGroup();
group.rotate(OsbEasing.OutSine, 0, 1000, 0, 0.35);
group.fade(OsbEasing.OutQuad, 0, 1000, 1, 0.8);
const child = group.createSprite('sb/child.png', OsbOrigin.Centre);
```

Group handles are shared with layer handles, so `layer.createGroup()` and
`group.createGroup()` nest groups, and sprites created inside a transformed
group export with the group transform baked in.

### Effect layers and effect factories

`EffectLayer`, `EffectLayer2d` and `EffectLayer3d` are layer clients created by
`StoryboardObjectGenerator` (`createEffectLayer`, `getEffectLayer` and the
`*2d`/`*3d` variants). An effect layer behaves like an After Effects adjustment
layer: effects added to it apply recursively to its sprites, sprite groups,
2D/3D nodes and all of their descendants, and are preserved on the generated
storyboard layers, sprites and scene objects. They expose `addEffect`,
`addEffects`, `removeEffect`, `removeEffects`, `getEffect` and `getEffects`,
with positional overloads (`addEffect(effect)`, `removeEffect(index)`,
`getEffect(index)`, ...) alongside the options-object forms.

Every EffectCraft effect has a static factory method on a `<Category>Effects`
class (for example `BlurSharpenEffects`, `ColorCorrectionEffects`,
`StylizeEffects`, `ThreeDChannelEffects`, ...), named `create<Effect>(...)`. A
factory takes the effect's visible parameters and merges EffectCraft's defaults,
returning the unified `Effect` model:

```ts
createStoryboard(generator => {
    const world = generator.createWorld();
    const blur = BlurSharpenEffects.createGaussianBlur({ blurriness: 12 });
    const adjustment = world.createEffectLayer2d({
        name: 'Adjustments',
        osbLayer: OsbLayer.Foreground,
    });
    adjustment.addEffect(blur);
    const effects = adjustment.getEffects().effects;
    return generator.generate();
});
```

After Effects import preserves both a layer's own effects and the effects of
adjustment layers above it as storyboard effect metadata on the baked layers,
sprites and nodes instead of discarding them.

## Worlds, scenes, cameras and timelines

A generator runtime has **one world** and can create **multiple scenes**.
`Generator.createWorld` fails if the runtime already has a world; `Generator.createScene2d` / `createScene3d`
adds another scene. A world's initial space is 20x a scene by default
(configurable and clamped between 10x and 50x), while an explicit world `size`
has no upper bound. `World.space` resolves only the world's `scale`, `size`,
`identity` matrix and scene-to-world `matrix`. Clipping, depth-of-field and LOD
are controlled by `Camera2d`/`Camera3d`, never by world space.

Cameras extend nodes: they carry a name, selection index, transform timeline,
opacity/tint, child nodes and their own near/far clip planes. They may only be
added to worlds; scenes contain nodes and timelines only, never cameras or
camera clip settings. Timelines may host scenes and mapsets, and scenes may be
added to worlds and timelines. The active camera and active scene are the
active-command entries with the largest index:

```ts
const world = generator.createWorld({ name: 'main' });
const scene = generator.createScene2d();
const timeline = generator.createTimeline({ name: 'context' });

const camA = generator.createCamera2d();
const camB = generator.createCamera2d(10, { name: 'high' });
let withCamera = world.addCamera({ camera: { camera2d: camA.value } });
withCamera = withCamera.addCamera({ camera: { camera2d: camB.value } });
const active = withCamera.activeCamera({ time: 0 });
```

Worlds also inherit node transform fields (`position`, `scale`, `rotation`,
`rotationX`/`rotationY`/`rotationZ`, `orientation`, `pivot`, `zDepth`,
`color`, `opacity`, `timeline`) and top-level `children` nodes. Those fields
transform the elements in the world (scenes, timelines and world children) when
the world is generated; they do not transform world space or the world's bounds
themselves.

`World.addScene`, `World.addCamera`, `World.addTimeline`, `Scene2d.addTimeline`,
`Scene3d.addTimeline`, and `TimelineContext.addScene` enforce the ownership
rules. `World.generate` bakes the active scene and any world children through
the active world camera (or the default camera when none is hosted) without
applying world-space camera defaults.

A timeline context can host scenes and owns switchable mapsets and
`.osu` difficulties. Generator context queries (`Generator.beatmap`, `bpmAt`,
`beatDurationAt`, `hitObjects`, `timingPoints`, ...) read the active timeline
difficulty first:

```ts
sb.assignMapset({
    mapset: { name: 'mapset', beatmaps: [easy, hard] },
});
sb.selectDifficulty({ difficulty: 'Hard' });
const bpm = sb.bpmAt({ time: 0 });
const context = sb.activeContext({ time: 0 });
```

The stateless `TimelineContext.*` client provides the mapset/difficulty value
operations (`create`, `assignMapset`, `assignDifficulty`, `selectMapset`,
`selectDifficulty`, `activeBeatmap`, `contextInfo`, `addScene`) for editor
tooling. `World.*` provides `activeCamera`, `activeScene`, `activeTimeline`,
`addScene`, `addCamera`, `addTimeline`, `space`, `timeRange` and `generate`.

**3D depth ordering.** 3D bakes (`depthSort`, on by default) order visible
sprites that overlap on screen by camera/painter depth (the projected camera
depth combined with accumulated `zDepth`; nearer sprites draw last, on top).
Sprites that do not overlap keep their node/index order. When the relation
changes over an animated bake — a depth crossing, or an overlap starting or
ending while depth and index order disagree — the affected sprites are cut at
the transition with the command-cutting span helpers and emitted as time-clipped
OSB sprites, with `depthBuckets` mapping automatic sprites into osu! layers.
Explicit `osbLayer` choices are preserved, and 2D scenes embedded in `Node3d`
participate in 3D ordering unless their nodes set an explicit layer.

**Occlusion and culling.** Hidden-surface removal is configurable through
`OcclusionOptions` on `GenerateOptions.occlusion` (and
`Generator.createGenerateOptions`), `AeStoryboardOptions.occlusion`,
`BakeOptions.occlusion`, and camera create/configure/state-input options.
`method` selects `auto` (the default), `none`, `painter`, `zBuffer`,
`visibility` or `invertedHull`; explicit toggles (`occlusionCulling`,
`hiddenSurfaceRemoval`, `visibleSurfaceDetermination`, `zBuffering`, `painter`,
`visibility`, `invertedHull`, `frontFaceCulling`, `backfaceCulling`) select and
override the same passes. The default `auto` resolves to painter depth ordering
with backface culling, preserving the previous default output; `invertedHull`
swaps the default to front-face culling. Options apply to all sprites by
default, or can target individual sprites with `allSprites`, `sprites` (indices)
and `spriteNames`; `2d` and `3d` hold recursive per-dimension overrides.

## Layer objects, command sampling and generate options

Objects created through `Layer2d`/`Layer3d` are stored by the runtime with an
`id`. Plain 2D sprites and animations are backed by storyboard sprites; texts,
groups, lines, triangles, meshes and every 3D object record their commands as
keyframes and are baked when the storyboard is generated. Baked sprites are
written where the object was created, so the output stays in layer -> sprite ->
start-time order.

**Command sampling.** A bake samples keyframes every `timeStep` milliseconds
(16 by default) and reduces each command kind with its own sampling model:
`Generator.createSampling` covers every kind, and `createSamplingMove`,
`createSamplingMoveX`, `createSamplingMoveY`, `createSamplingScale`,
`createSamplingScaleVec`, `createSamplingRotate`, `createSamplingFade` and
`createSamplingColor` cover one kind. A sampling chooses the algorithm (`Raw`,
`DouglasPeucker` (the default), `Visvalingam`, `Optimal` or `EasingFit`, which
fits named `OsbEasing` curves), the tolerance, rounding decimals and the start/end
thresholds: keyframes within a threshold of a command set's start or end are
kept as sampled, which preserves imported keyframes (for example from After
Effects) at a layer's edges. `Generator.configureSampling*` sets the
generator's own sampling; `Generator.sampling` reads it.

**Active spans (in/out points).** Sprites, animations, samples, layers and
nodes take any number of `activeSpans`, in/out point pairs set with their
`configure` operations. Either point of a pair is nullable: an open in point
starts at the object's first command and an open out point ends at its last; no
pairs means active for the whole command set. Pairs are resolved into ordered,
merged timespans and intersected with the parents' (a sprite in a layer is
active only where both are). Generation writes one sprite per span, keeping the
commands inside it and cutting them at its edges so motion stays continuous.
osu! draws a sprite only over its commands' timespan, so each closed in or out
point is pinned with an instant fade holding the opacity at that point: the
sprite is visible across the whole span, even without fade commands of its own.
Texture swaps (`switchTexture`) are spans too: the old texture is active until
the cut and the new one from it.

**DOF/LOD fallbacks.** Nodes and layer objects accept `dofSprites` and
`lodSprites` (entries with `texturePath`, `level` and an `opacity` multiplier)
plus `dofLevel`/`lodLevel` and `dofDisabled`/`lodDisabled`. A sprite whose
sampled level reaches a fallback entry swaps its texture to that entry and
multiplies its opacity; inside baked scenes each sampled texture change is cut
with the same texture-swapping spans as `switchTexture`, so the swapped sprites
share the transform commands. In 3D scenes the LOD level is sampled from the
camera distance and the DOF level from the camera's depth-of-field blur unless
the node pins a level explicitly.

**Easing intensity.** Easing intensities default to `1`, which leaves named
easings and cubic-bezier curves unchanged. `AfterEffects.parseAep`, `parseAepx`
and `parseLive` keep After Effects' exact speed/influence cubic-bezier curves
at intensity `1` by default; their `options` take `easingIntensity` to warp the
timing further and `customEasing: false` to use the named easing (or linear)
instead of the exact After Effects curve.

**Generate options.** `Generator.createGenerateOptions` combines a time step,
a sampling, include/exclude filters (`createGenerateFilter`: layers, names, ids,
texture paths and command kinds), easing intensities
(`createEasingIntensity`), time offsets (`createCommandOffset`) and loops
(`createCommandLoop`, like `startLoopGroup`). Each can target every command or
specific kinds. Generation runs layer-object baking, keyframe processing and
command reduction concurrently when `multithreaded` is enabled; it defaults to
`true` and produces the same sorted result as the single-threaded path.

```ts
const storyboard = createStoryboard(generator => {
    const layer = generator.getLayer2d('Foreground');
    const text = layer.createText('hello', { x: 320, y: 240 }, TextUnit.Letter, { size: 24 });
    text.move(OsbEasing.OutCubic, 0, 1000, { x: 320, y: 240 }, { x: 320, y: 120 });
    text.configure({ activeSpans: [{ inPoint: 250 }] });

    const options = generator.createGenerateOptions({
        sampling: { move: generator.createSamplingMove(SamplingAlgorithm.EasingFit, 0.5) },
        offsets: [generator.createCommandOffset(1000)],
        loops: [generator.createCommandLoop(4, null, ['fade'])],
    });
    return generator.generate(options);
});
```

`Generator.generate` and `Generator.generateScene` apply the options to the
generated storyboard. `Generator.applyGenerate` applies the same post-process to
the layer objects themselves: keyframed objects get it on their stored
keyframes (sampled, clipped, intensities baked, offsets applied, loops unrolled),
and plain sprites on their commands. You can then inspect them with `commands`
or the object values without generating a storyboard.

## Media export and hardware acceleration

`Media.exportStoryboardVideo`, `Media.exportStoryboardGIF` and
`Media.exportStoryboardFrames` render the storyboard in the native engine and
encode or write it directly. Frames are mapped uniformly from the storyboard
field to the output while preserving aspect ratio, centered on the storyboard
centre `(320, 240)`. The default field is the widescreen canvas `854x480`
(`x` bounds `-107..747`); the compact `640x480` field (`0..640`) is available
through `resolutionX`/`resolutionY`. Widescreen storyboard coordinates
therefore fill a 16:9 output without stretching, and gameplay/hitsound overlays
cover the full visible screen.

Each export covers one `start`/`end` window by default. Pass `segments` to
export several windows in one call: each `{ start, end, output }` gets its own
video or GIF file (named `clip_01.mp4`, `clip_02.mp4`, ... after `output` when
the segment has no `output` of its own) or, for frames, its own directory
(`segment_01`, `segment_02`, ...). A segment without `start` or `end` falls
back to the request's, and the result lists every segment written.
`Media.exportStoryboardFrames` also takes `time` or `times` (seconds, on the
same timeline as `start`) to write only the frames at those times, one file
each, listed in the result's `files`:

```ts
await client.media.exportStoryboardVideo(osb, root, 'out/clip.mp4', 1280, 720, {
    segments: [
        { start: 10, end: 15 },
        { start: 42, end: 47, output: 'out/chorus.mp4' },
    ],
});
await client.media.exportStoryboardFrames(osb, root, 'out/stills', 1280, 720, {
    times: [12.5, 44],
});
```

Gameplay is drawn on the `Foreground` layer by default (configurable through
`GameplayOptions.layer`). When a beatmap is supplied, hit objects, follow
points and hitsounds are enabled by default, but the active mods default to
Cinema (`["CN"]`) when neither `replayPath` nor `replayMode` is given, which
hides gameplay; pass `mods: []` to render visible NoMod gameplay, or
`replayMode: "auto"` (or `"autopilot"`) to generate an autopilot/autoplay cursor over
visible gameplay. Every gameplay element has a `GameplayOptions.elements`
toggle (`followPoints` covers the points drawn between consecutive hit
objects), and the flat legacy toggle fields override the nested ones.
`skinPath` selects the skin used for hit objects, follow points and fallback
hitsounds, while `mapsetPath` supplies mapset custom hitsound samples.
`hitsounds` defaults to enabled with a beatmap; `skinHitsounds: true` prefers
the skin's hitsound samples over the mapset's. Storyboard sprites are drawn
only during their command lifetime and follow points follow osu!'s
spacing/fade/travel timing. Hit objects render with osu!'s legacy compositing:
slider bodies use the skin's border/gradient cross-section with snaking and
repeat arrows, ticks, head/tail circles, follow circles and rotating slider
balls layered in osu!'s draw order, and spinners follow the legacy new/old
style layouts (including the progress glow and approach circle).

`gameplayOpacity` and `storyboardOpacity` (each `0`-`1`, default `1`) fade the
whole gameplay composite and the whole storyboard composite respectively. The
opacity is applied to the flattened composite rather than to individual
sprites, so grouped pieces (hit circle + overlay + number + approach circle,
slider body + ball + follow circle + ticks + repeat arrows + head/tail, spinner
parts, cursor and trail, follow points) composite normally inside their group
before fading as one element, and storyboard sprites keep their internal
occlusion. Storyboard sprites above the gameplay layer stay above it.

Frame rendering uses the GPU compositor when `hardwareAcceleration` is enabled
(the default), `backend` is not `cpu`, and a hardware adapter is found. The
default `backend` is `auto`: it selects a hardware adapter when available and
otherwise falls back to CPU rendering. Software adapters returned by
`Media.gpuAdapters` are used only when explicitly selected with `gpuIndex` or
`gpuAdapter`; `backend: gpu` requests GPU-only processing. `hardwareAcceleration:
false` or `backend: cpu` forces CPU rendering and reports GPU-only AE effects as
skipped. `cpuCores`, `maxCpuCores`, `maxGpuFrames`, `maxGpuVramMb` and
`maxMemoryMb` bound the processing resources.

Video encoding is native-first through the pure-Rust `craft-libs` codecs:
MP4/MOV with H.264, HEVC, AV1 or ProRes video and AAC or PCM audio, and
WebM/Matroska with VP8, VP9 or AV1 video and Opus audio. `Media.info` probes
media with pure Rust first (ISO BMFF MP4/MOV, Matroska/WebM, Ogg, WAV, AIFF,
FLAC, MP3, ADTS/AAC and images), and hitsounds are decoded natively too.
`ffmpeg` and `ffprobe` are explicit opt-in fallbacks: system tools are only
launched when `ffmpegPath`/`ffprobePath` is set or `Media.setTools` configures
them. Without an explicit opt-in, unsupported formats return an error. Storyboard
rendering, video encoding, frame extraction, audio extraction and probing all
run through the native Rust implementation in every host, including WASM. No
host-side Mediabunny, WebCodecs, Canvas or WebAudio fallback is used;
`StoryboardVideo.webSettings()` remains a legacy helper returning WebCodecs
encoder hints rather than an automatic export path.

## After Effects baking and native storyboard features

`AfterEffects.buildAep` builds an editable After Effects project document from
a `Storyboard` model or an `ImportPlan` without After Effects (or ExtendScript)
running: it lays out the `(Main)` and per-layer/samples compositions, imports
image/sequence/audio footage (resolved against `options.mapsetPath` when given),
creates video/audio layers with visibility windows, markers, blend modes and
samples, and writes animated position/scale/rotation/opacity transform channels
as multi-axis keyframes (spatial position/anchor keys, per-dimension scale
temporal eases, frame-baked non-linear easings). Pass the returned `AeDocument`
to `AfterEffects.writeAep` (optionally with `path`) to save the `.aep` binary
and verify the image with `AfterEffects.parseAep` or `parseDocument`.

`AfterEffects.buildAepFile` builds and writes in one call, so the document tree
never leaves the toolkit; prefer it for large storyboards. Each composition is
encoded as soon as it is built, and the file is streamed to `<path>.partial`
and renamed to `path` only once it is complete: a failed, cancelled or
interrupted build never leaves a truncated `.aep` behind. With the in-memory
filesystem the file is written in one piece instead. The result reports the
written path, its size and the loss report.

The After Effects importer prefers native storyboard features whenever a layer
can be represented without rasterizing whole frames. Transform channels keep
their exact cubic-bezier easings, holds and keyframe interpolation. Animated
`ADBE Fill` colour/opacity parameters become `Color`/`Fade` commands (the raster
underlay is neutralised to white so the command tints it), animated text
animators bake into per-glyph sprites with sampled `M`/`V`/`R`/`F`/`C`
channels, and glyph texture changes use texture-swapping spans instead of frame
sequences. Image-generation effect/text parameters also sample keyed values
with their named easing, cubic-bezier control points and hold segments.

## Memory limits

The toolkit keeps decoded beatmaps, images and other inputs in in-memory caches
and can release memory a long-lived host no longer needs. `Engine.memoryUsage`
reports the cached bytes and entries, open stateful handles, the reserved WASM
linear memory (WASM only) and the current limits. `Engine.configureMemory`
changes them process-wide; absent fields keep their value:

| Limit           | Default | Meaning                                                                                                                                    |
| --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `cacheBytes`    | 256 MiB | The most bytes the in-memory caches keep (`0` disables them).                                                                              |
| `recycleBytes`  | 1 GiB   | Release memory once an idle runtime retains at least this much (`0` = never): native SDKs drop their caches, WASM starts a fresh instance. |
| `recycleIdleMs` | 60000   | How long the runtime must be idle before that release (`0` = never).                                                                       |

`Engine.releaseMemory` drops the caches at once (disk caches are kept). The
WASM-backed JavaScript SDK also exports `resetRuntime()`, which replaces the
WASM instance to give a memory peak back while no call is in flight; open
runtime handles (SQLite databases, sessions) do not carry over.

## Progress callbacks

Export and import operations accept an optional `onProgress(event)` callback
on their options object. In the JavaScript/TypeScript SDK the callback receives
a `ProgressEvent` (`operation`, `phase`, `current`, optional
`total`/`fraction`/`percent`/`message`, and `done`).

The Rust core exposes the same sink through
`osb_native::exec_binary_with_progress(request, frame_callback)`,
`osb_native::exec_with_progress(request, callback)` and
`osb_native::runtime_exec_with_progress(runtime, request, callback)`; binary
requests stream `FRAME_PROGRESS` frames while the JSON entry points emit
events as strings. Events carry `operation`, `phase`, `current`, optional
`total`/`fraction`/`percent`/`message` and `done`. When available, `message`
names the layer, sprite, animation, sample, composition or asset currently being
processed (for example `composition (Main) Storyboard Import` or
`layer Foreground · sprite "sb/dot.png"`).
