# Generator

The osbClient `Generator` client. This is the only runtime client initialized explicitly; remember to dispose or close it after use to release its native runtime.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Construction

```ts
new Generator()
new Generator(width: number, height?: number)
new Generator(options: GeneratorOptions)

createStoryboard(callback)
createStoryboard(width: number, callback)
createStoryboard(width: number, height: number, callback)
createStoryboard(options: StoryboardOptions, callback)
```

**Options - `GeneratorOptions`**

Extends `GeneratorContextOptions` with the client configuration fallback used to execute generated API requests.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `baseName` | `string | null` | no | The script base identifier. |
| `filesystem` | `FilesystemContext | null` | no | The filesystem context (`native` or `memory`; default `native`). |
| `height` | `number | null` | no | The storyboard height in pixels (default `480`). |
| `mapsetPath` | `string | null` | no | The mapset root directory. |
| `multithreaded` | `boolean | null` | no | Whether the effect is marked multithreaded. |
| `name` | `string | null` | no | The script name. |
| `projectPath` | `string | null` | no | The project root directory. |
| `randomSeed` | `number | null` | no | Optionally reseed the deterministic RNG. |
| `storyboardFolder` | `string | null` | no | The storyboard folder name. |
| `width` | `number | null` | no | The storyboard width in pixels (default `640`). |
| `configuration` | `Configuration \| null` | no | The client configuration used to execute generated API requests. |

**Options - `StoryboardOptions`**

Extends `GeneratorContextOptions` with the scoped-runtime disposal flag used by `createStoryboard` / `client.create`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `baseName` | `string | null` | no | The script base identifier. |
| `filesystem` | `FilesystemContext | null` | no | The filesystem context (`native` or `memory`; default `native`). |
| `height` | `number | null` | no | The storyboard height in pixels (default `480`). |
| `mapsetPath` | `string | null` | no | The mapset root directory. |
| `multithreaded` | `boolean | null` | no | Whether the effect is marked multithreaded. |
| `name` | `string | null` | no | The script name. |
| `projectPath` | `string | null` | no | The project root directory. |
| `randomSeed` | `number | null` | no | Optionally reseed the deterministic RNG. |
| `storyboardFolder` | `string | null` | no | The storyboard folder name. |
| `width` | `number | null` | no | The storyboard width in pixels (default `640`). |
| `dispose` | `boolean` | no | Whether to dispose the runtime after the callback completes (default `true`). |

`EffectGenerator` is the abstract subclass of the generated `Generator` base that effect scripts extend; override `generate()` and call `super.generate()` to build the storyboard model.

## Methods

### `activeContext`

Return the active timeline context's mapsets, selected difficulty, beatmap metadata and sampled BPM.

```ts
activeContext(): TimelineContextInfo
activeContext(time: number | null): TimelineContextInfo
activeContext(time: number | null, timeline: number | null): TimelineContextInfo
activeContext(options: GeneratorTimelineInfoOptions): TimelineContextInfo
```

**Options — `GeneratorTimelineInfoOptions`**

A generator runtime timeline context info query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number | null` | no | The time in milliseconds used for the BPM sample (default `0`). |
| `timeline` | `number | null` | no | The target timeline index (defaults to the active timeline). |

### `activeTimeline`

Select the active timeline at a time: the active-command timeline with the largest index.

```ts
activeTimeline(): ActiveItemResult
activeTimeline(time: number | null): ActiveItemResult
activeTimeline(time: number | null, timeline: number | null): ActiveItemResult
activeTimeline(options: GeneratorTimelineInfoOptions): ActiveItemResult
```

**Options — `GeneratorTimelineInfoOptions`**

A generator runtime timeline context info query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number | null` | no | The time in milliseconds used for the BPM sample (default `0`). |
| `timeline` | `number | null` | no | The target timeline index (defaults to the active timeline). |

### `addDependency`

Register a project-relative path as a generator dependency for host watching.

```ts
addDependency(path: string): void
addDependency(options: PathOptions): void
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `assignDifficulty`

Assign an .osu difficulty to a runtime timeline mapset and optionally activate it.

```ts
assignDifficulty(beatmap: Beatmap): TimelineContextInfo
assignDifficulty(beatmap: Beatmap, mapset: string | null): TimelineContextInfo
assignDifficulty(beatmap: Beatmap, mapset: string | null, select: boolean | null): TimelineContextInfo
assignDifficulty(beatmap: Beatmap, mapset: string | null, select: boolean | null, timeline: number | null): TimelineContextInfo
assignDifficulty(options: GeneratorAssignDifficultyOptions): TimelineContextInfo
```

**Options — `GeneratorAssignDifficultyOptions`**

A generator runtime difficulty assignment request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The `.osu` beatmap difficulty to assign. |
| `mapset` | `string | null` | no | The target mapset name (defaults to the active mapset). |
| `select` | `boolean | null` | no | Whether to activate the difficulty (default `true`). |
| `timeline` | `number | null` | no | The target timeline index (defaults to the active timeline). |

### `assignMapset`

Assign a mapset and its .osu difficulties to a runtime timeline and optionally activate it.

```ts
assignMapset(mapset: Mapset): TimelineContextInfo
assignMapset(mapset: Mapset, select: boolean | null): TimelineContextInfo
assignMapset(mapset: Mapset, select: boolean | null, timeline: number | null): TimelineContextInfo
assignMapset(options: GeneratorAssignMapsetOptions): TimelineContextInfo
```

**Options — `GeneratorAssignMapsetOptions`**

A generator runtime mapset assignment request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `mapset` | `Mapset` | yes | The mapset to assign. |
| `select` | `boolean | null` | no | Whether to activate the mapset (default `true`). |
| `timeline` | `number | null` | no | The target timeline index (defaults to the active timeline). |

### `audioDuration`

Return the duration of the runtime's loaded audio in milliseconds.

```ts
audioDuration(): number
```

### `beatDurationAt`

Return the active beatmap's beat duration at a time, preferring the active timeline difficulty.

```ts
beatDurationAt(time: number): number
beatDurationAt(options: TimeOptions): number
```

**Options — `TimeOptions`**

A time query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The time in milliseconds. |

### `beatmap`

Return the currently selected beatmap, or null when none is loaded.

```ts
beatmap(): Beatmap
```

### `beatmapCount`

Return the number of beatmaps loaded into the generator context.

```ts
beatmapCount(): number
```

### `beatmaps`

Return every beatmap loaded into the generator context.

```ts
beatmaps(): BeatmapsResult
```

### `beginTransaction`

Snapshot the current storyboard so later changes can be rolled back.

```ts
beginTransaction(): void
```

### `bpmAt`

Return the active beatmap's BPM at a time, preferring the active timeline difficulty.

```ts
bpmAt(time: number): number
bpmAt(options: TimeOptions): number
```

**Options — `TimeOptions`**

A time query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The time in milliseconds. |

### `commitTransaction`

Accept the most recent transaction snapshot and keep its changes.

```ts
commitTransaction(): boolean
```

### `configureContext`

Update the generator context paths, name, storyboard folder and RNG seed.

```ts
configureContext(): GeneratorContextInfo
configureContext(baseName: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null, height: number | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null, height: number | null, mapsetPath: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: FilesystemContext | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null, width: number | null): GeneratorContextInfo
configureContext(options: GeneratorContextOptions): GeneratorContextInfo
```

**Options — `GeneratorContextOptions`**

Configure generator context paths and metadata.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `baseName` | `string | null` | no | The script base identifier. |
| `filesystem` | `FilesystemContext | null` | no | The filesystem context (`native` or `memory`; default `native`). |
| `height` | `number | null` | no | The storyboard height in pixels (default `480`). |
| `mapsetPath` | `string | null` | no | The mapset root directory. |
| `multithreaded` | `boolean | null` | no | Whether the effect is marked multithreaded. |
| `name` | `string | null` | no | The script name. |
| `projectPath` | `string | null` | no | The project root directory. |
| `randomSeed` | `number | null` | no | Optionally reseed the deterministic RNG. |
| `storyboardFolder` | `string | null` | no | The storyboard folder name. |
| `width` | `number | null` | no | The storyboard width in pixels (default `640`). |

### `contextInfo`

Return the generator context metadata, log and tracked dependencies.

```ts
contextInfo(): GeneratorContextInfo
```

### `controlPointAt`

Return the control point active in the loaded beatmap at a time.

```ts
controlPointAt(time: number): ControlPoint
controlPointAt(options: TimeOptions): ControlPoint
```

**Options — `TimeOptions`**

A time query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The time in milliseconds. |

### `controlPoints`

Return all control points from the loaded beatmap.

```ts
controlPoints(): ControlPointsResult
```

### `createAnimation2d`

Create a 2D animation object value.

```ts
createAnimation2d(texturePath: string): Animation2d
createAnimation2d(texturePath: string, additive: boolean | null): Animation2d
createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null): Animation2d
createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Animation2d
createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Animation2d
createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Animation2d
createAnimation2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: OsbOrigin | null): Animation2d
createAnimation2d(options: Sprite2dCreateOptions): Animation2d
```

**Options — `Sprite2dCreateOptions`**

Create a 2D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `frameDelay` | `number | null` | no | Optional animation frame delay in milliseconds. |
| `frames` | `number | null` | no | Optional animation frame count. |
| `loopType` | `OsbLoopType | null` | no | Optional animation loop mode. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `OsbOrigin | null` | no | The 2D anchor origin. |

### `createAnimation3d`

Create a 3D animation object value.

```ts
createAnimation3d(texturePath: string): Animation3d
createAnimation3d(texturePath: string, additive: boolean | null): Animation3d
createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null): Animation3d
createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Animation3d
createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Animation3d
createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Animation3d
createAnimation3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: number | null): Animation3d
createAnimation3d(options: Sprite3dCreateOptions): Animation3d
```

**Options — `Sprite3dCreateOptions`**

Create a 3D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `frameDelay` | `number | null` | no | Optional animation frame delay in milliseconds. |
| `frames` | `number | null` | no | Optional animation frame count. |
| `loopType` | `OsbLoopType | null` | no | Optional animation loop mode. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `number | null` | no | The 3D anchor origin id (`0..8`). |

### `createAudio`

Create an audio client bound to this generator's runtime.

```ts
createAudio(): Audio
```

### `createBeatmap`

Create a beatmap value from typed fields and return the runtime Beatmap client.

```ts
createBeatmap(): Beatmap
createBeatmap(approachRate: number): Beatmap
createBeatmap(approachRate: number, artist: string): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[]): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[]): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[]): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[]): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number, stackLeniency: number): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number, stackLeniency: number, timingPoints: ControlPoint[]): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number, stackLeniency: number, timingPoints: ControlPoint[], title: string): Beatmap
createBeatmap(approachRate: number, artist: string, audioFilename: string, backgroundPath: string | null, bookmarks: number[], breaks: BeatmapBreak[], circleSize: number, comboColors: Color4[], creator: string, formatVersion: number, hitObjects: HitObject[], hpDrainRate: number, id: number, mode: number, overallDifficulty: number, sliderMultiplier: number, sliderTickRate: number, stackLeniency: number, timingPoints: ControlPoint[], title: string, version: string): Beatmap
createBeatmap(options: BeatmapCreateOptions): Beatmap
```

**Options — `BeatmapCreateOptions`**

A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `approachRate` | `number` | no | Approach rate. |
| `artist` | `string` | no | The map artist. |
| `audioFilename` | `string` | no | The audio filename. |
| `backgroundPath` | `string | null` | no | The mapset background filename. |
| `bookmarks` | `number[]` | no | Editor bookmark timestamps. |
| `breaks` | `BeatmapBreak[]` | no | Break intervals. |
| `circleSize` | `number` | no | Circle size. |
| `comboColors` | `Color4[]` | no | Combo colors. |
| `creator` | `string` | no | The map creator. |
| `formatVersion` | `number` | no | The `.osu` format version. |
| `hitObjects` | `HitObject[]` | no | Hit objects. |
| `hpDrainRate` | `number` | no | HP drain rate. |
| `id` | `number` | no | The beatmap id. |
| `mode` | `number` | no | The ruleset mode. |
| `overallDifficulty` | `number` | no | Overall difficulty. |
| `sliderMultiplier` | `number` | no | Slider velocity multiplier. |
| `sliderTickRate` | `number` | no | Slider tick rate. |
| `stackLeniency` | `number` | no | Stack leniency. |
| `timingPoints` | `ControlPoint[]` | no | Timing points. |
| `title` | `string` | no | The map title. |
| `version` | `string` | no | The difficulty name. |

### `createCamera2d`

Create an empty 2D camera value for use in a world.

```ts
createCamera2d(): Camera2d
createCamera2d(index: number | null): Camera2d
createCamera2d(index: number | null, name: string | null): Camera2d
createCamera2d(options: GeneratorCamera2dCreateOptions): Camera2d
```

**Options — `GeneratorCamera2dCreateOptions`**

Create a 2D camera value for a generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | An optional camera selection index. |
| `name` | `string | null` | no | An optional camera name for generator lookups. |

### `createCamera3d`

Create an empty 3D camera value for use in a world.

```ts
createCamera3d(): Camera3d
createCamera3d(index: number | null): Camera3d
createCamera3d(index: number | null, kind: Camera3dKind | null): Camera3d
createCamera3d(index: number | null, kind: Camera3dKind | null, name: string | null): Camera3d
createCamera3d(options: GeneratorCamera3dCreateOptions): Camera3d
```

**Options — `GeneratorCamera3dCreateOptions`**

Create a 3D camera value for a generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | An optional camera selection index. |
| `kind` | `Camera3dKind | null` | no | The 3D projection kind (default perspective). |
| `name` | `string | null` | no | An optional camera name for generator lookups. |

### `createControlPoint`

Create a control-point value from typed fields and return the runtime ControlPoint client.

```ts
createControlPoint(): ControlPoint
createControlPoint(beatDuration: number): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet, speedMultiplier: number): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet, speedMultiplier: number, time: number): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet, speedMultiplier: number, time: number, timingChange: boolean): ControlPoint
createControlPoint(beatDuration: number, beatPerMeasure: number, customSampleSet: number, effectFlags: number, isKiai: boolean, omitFirstBarLine: boolean, sampleSet: SampleSet, speedMultiplier: number, time: number, timingChange: boolean, volume: number): ControlPoint
createControlPoint(options: ControlPointCreateOptions): ControlPoint
```

**Options — `ControlPointCreateOptions`**

A `ControlPoint` create request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatDuration` | `number` | no | Beat duration in milliseconds. |
| `beatPerMeasure` | `number` | no | Beats per measure. |
| `customSampleSet` | `number` | no | The custom sample-set index. |
| `effectFlags` | `number` | no | The osu! effect flags bitfield. |
| `isKiai` | `boolean` | no | Whether kiai time is active. |
| `omitFirstBarLine` | `boolean` | no | Whether the first bar line is omitted. |
| `sampleSet` | `SampleSet` | no | The sample set. |
| `speedMultiplier` | `number` | no | Slider velocity multiplier. |
| `time` | `number` | no | The point's start time in milliseconds. |
| `timingChange` | `boolean` | no | Whether this is a red line. |
| `volume` | `number` | no | The default sample volume. |

### `createGroup`

Create an anonymous nested child group beneath a layer selected like getLayer.

```ts
createGroup(layer: Layer): Group
createGroup(name: string): Group
createGroup(name: string, osbLayer: OsbLayer | null): Group
createGroup(index: number): Group
createGroup(index: number, osbLayer: OsbLayer | null): Group
createGroup(options: LayerHandleOptions): Group
```

**Options — `LayerHandleOptions`**

Resolve or create a layer by name or index.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | The layer name. When supplied without an index, the layer is created on
first use. |
| `osbLayer` | `OsbLayer | null` | no | The standard osu! layer to assign when creating a custom layer, or to
constrain an index lookup to layers on that osu! layer. When omitted,
standard layer names keep their matching layer and custom names default
to `Foreground`. |
| `index` | `number | null` | no | The layer index to look up, optionally constrained by `osbLayer`. |

### `createLine2d`

Create a 2D line object value.

```ts
createLine2d(texturePath: string): Line2d
createLine2d(texturePath: string, bitmapSize: number[] | null): Line2d
createLine2d(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Line2d
createLine2d(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Line2d
createLine2d(options: Line2dCreateOptions): Line2d
```

**Options — `Line2dCreateOptions`**

Create a 2D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The line anchor origin. |
| `name` | `string | null` | no | An optional line node name for generator lookups. |

### `createLine3d`

Create a 3D line object value.

```ts
createLine3d(texturePath: string): Line3d
createLine3d(texturePath: string, bitmapSize: number[] | null): Line3d
createLine3d(texturePath: string, bitmapSize: number[] | null, name: string | null): Line3d
createLine3d(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Line3d
createLine3d(options: Line3dCreateOptions): Line3d
```

**Options — `Line3dCreateOptions`**

Create a 3D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | An optional line node name for generator lookups. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |

### `createLine3dEx`

Create an extended 3D line object value.

```ts
createLine3dEx(texturePath: string): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null): Line3d
createLine3dEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null, startThickness: number | null): Line3d
createLine3dEx(options: Line3dExCreateOptions): Line3d
```

**Options — `Line3dExCreateOptions`**

A `Line3d.createEx` request (extended line with separate start/end thickness).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The body texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `capOverlap` | `number | null` | no | Cap overlap distance. |
| `capSprite` | `string | null` | no | Optional cap texture path. |
| `edgeOverlap` | `number | null` | no | Minimum visible edge height. |
| `edgeSprite` | `string | null` | no | Optional edge texture path. |
| `enableEndCap` | `boolean | null` | no | Whether the end cap is enabled. |
| `enableStartCap` | `boolean | null` | no | Whether the start cap is enabled. |
| `endThickness` | `number | null` | no | Initial end thickness multiplier. |
| `orientedCaps` | `boolean | null` | no | Whether caps rotate with the line direction. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |
| `startThickness` | `number | null` | no | Initial start thickness multiplier. |

### `createMesh2d`

Create a 2D mesh object value.

```ts
createMesh2d(): Mesh2d
createMesh2d(bitmapSize: number[] | null): Mesh2d
createMesh2d(bitmapSize: number[] | null, name: string | null): Mesh2d
createMesh2d(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Mesh2d
createMesh2d(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Mesh2d
createMesh2d(options: Mesh2dCreateOptions): Mesh2d
```

**Options — `Mesh2dCreateOptions`**

Create a 2D mesh node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | A label for debugging. |
| `origin` | `OsbOrigin | null` | no | The texture anchor origin. |
| `texturePath` | `string | null` | no | The default texture path. |

### `createMesh3d`

Create a 3D mesh object value.

```ts
createMesh3d(): Mesh3d
createMesh3d(name: string | null): Mesh3d
createMesh3d(options: Mesh3dCreateOptions): Mesh3d
```

**Options — `Mesh3dCreateOptions`**

Create a 3D mesh node with optional name, texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |

### `createNode2d`

Create an empty 2D group node with an optional layer and name.

```ts
createNode2d(): Node2d
createNode2d(layer: OsbLayer | null): Node2d
createNode2d(layer: OsbLayer | null, name: string | null): Node2d
createNode2d(options: Node2dCreateOptions): Node2d
```

**Options — `Node2dCreateOptions`**

Create an empty 2D group node with an optional name and layer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `createNode3d`

Create an empty 3D group node with an optional layer and name.

```ts
createNode3d(): Node3d
createNode3d(layer: OsbLayer | null): Node3d
createNode3d(layer: OsbLayer | null, name: string | null): Node3d
createNode3d(options: Node3dCreateOptions): Node3d
```

**Options — `Node3dCreateOptions`**

A `Node3d.create` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `createObject2d`

Create an empty 2D object value.

```ts
createObject2d(): Object2d
createObject2d(layer: OsbLayer | null): Object2d
createObject2d(layer: OsbLayer | null, name: string | null): Object2d
createObject2d(options: Node2dCreateOptions): Object2d
```

**Options — `Node2dCreateOptions`**

Create an empty 2D group node with an optional name and layer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `createObject3d`

Create an empty 3D object value.

```ts
createObject3d(): Object3d
createObject3d(layer: OsbLayer | null): Object3d
createObject3d(layer: OsbLayer | null, name: string | null): Object3d
createObject3d(options: Node3dCreateOptions): Object3d
```

**Options — `Node3dCreateOptions`**

A `Node3d.create` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `createScene2d`

Create an empty 2D scene value for building a baked storyboard.

```ts
createScene2d(): Scene2d
createScene2d(index: number | null): Scene2d
createScene2d(index: number | null, name: string | null): Scene2d
createScene2d(options: SceneCreateOptions): Scene2d
```

**Options — `SceneCreateOptions`**

A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | An optional scene selection index. |
| `name` | `string | null` | no | An optional scene name for generator lookups. |

### `createScene3d`

Create an empty 3D scene value for building a baked storyboard.

```ts
createScene3d(): Scene3d
createScene3d(index: number | null): Scene3d
createScene3d(index: number | null, name: string | null): Scene3d
createScene3d(options: SceneCreateOptions): Scene3d
```

**Options — `SceneCreateOptions`**

A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | An optional scene selection index. |
| `name` | `string | null` | no | An optional scene name for generator lookups. |

### `createSprite2d`

Create a 2D sprite object value.

```ts
createSprite2d(texturePath: string): Sprite2d
createSprite2d(texturePath: string, additive: boolean | null): Sprite2d
createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null): Sprite2d
createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Sprite2d
createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Sprite2d
createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Sprite2d
createSprite2d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: OsbOrigin | null): Sprite2d
createSprite2d(options: Sprite2dCreateOptions): Sprite2d
```

**Options — `Sprite2dCreateOptions`**

Create a 2D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `frameDelay` | `number | null` | no | Optional animation frame delay in milliseconds. |
| `frames` | `number | null` | no | Optional animation frame count. |
| `loopType` | `OsbLoopType | null` | no | Optional animation loop mode. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `OsbOrigin | null` | no | The 2D anchor origin. |

### `createSprite3d`

Create a 3D sprite object value.

```ts
createSprite3d(texturePath: string): Sprite3d
createSprite3d(texturePath: string, additive: boolean | null): Sprite3d
createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null): Sprite3d
createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Sprite3d
createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Sprite3d
createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Sprite3d
createSprite3d(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: number | null): Sprite3d
createSprite3d(options: Sprite3dCreateOptions): Sprite3d
```

**Options — `Sprite3dCreateOptions`**

Create a 3D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `frameDelay` | `number | null` | no | Optional animation frame delay in milliseconds. |
| `frames` | `number | null` | no | Optional animation frame count. |
| `loopType` | `OsbLoopType | null` | no | Optional animation loop mode. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `number | null` | no | The 3D anchor origin id (`0..8`). |

### `createTimeline`

Create a timeline context and append it to the runtime's world when one exists.

```ts
createTimeline(): TimelineContext
createTimeline(index: number | null): TimelineContext
createTimeline(index: number | null, name: string | null): TimelineContext
createTimeline(options: GeneratorTimelineCreateOptions): TimelineContext
```

**Options — `GeneratorTimelineCreateOptions`**

Wire request for `Generator.createTimeline` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The timeline's selection index. |
| `name` | `string | null` | no | An optional label for the timeline. |

### `createTriangle2d`

Create a 2D triangle object value.

```ts
createTriangle2d(texturePath: string): Triangle2d
createTriangle2d(texturePath: string, bitmapSize: number[] | null): Triangle2d
createTriangle2d(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Triangle2d
createTriangle2d(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Triangle2d
createTriangle2d(options: Triangle2dCreateOptions): Triangle2d
```

**Options — `Triangle2dCreateOptions`**

Create a 2D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The triangle anchor origin. |
| `name` | `string | null` | no | An optional triangle node name for generator lookups. |

### `createTriangle3d`

Create a 3D triangle object value.

```ts
createTriangle3d(texturePath: string): Triangle3d
createTriangle3d(texturePath: string, bitmapSize: number[] | null): Triangle3d
createTriangle3d(texturePath: string, bitmapSize: number[] | null, name: string | null): Triangle3d
createTriangle3d(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Triangle3d
createTriangle3d(options: Triangle3dCreateOptions): Triangle3d
```

**Options — `Triangle3dCreateOptions`**

Create a 3D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | An optional triangle node name for generator lookups. |
| `origin` | `number | null` | no | The triangle anchor origin id (`0..8`). |

### `createWorld`

Create the runtime's single world (fails in a live runtime when a world already exists) with its initial world space and an optional initial scene.

```ts
createWorld(): World
createWorld(children: Node3d[]): World
createWorld(children: Node3d[], color: Keyframe4[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[]): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null, timeline: TransformTimeline3d | null): World
createWorld(children: Node3d[], color: Keyframe4[], kind: DimensionKind | null, name: string | null, opacity: Keyframe1[], orientation: Keyframe4[], pivot: Keyframe3[], position: Keyframe3[], rotation: Keyframe3[], rotationX: Keyframe1[], rotationY: Keyframe1[], rotationZ: Keyframe1[], scale: Keyframe3[], space: WorldSpace | null, timeline: TransformTimeline3d | null, zDepth: Keyframe1[]): World
createWorld(options: WorldCreateOptions): World
```

**Options — `WorldCreateOptions`**

Wire request for `World.create` / `Generator.createWorld` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `children` | `Node3d[]` | no | Top-level nodes hosted by the world; they inherit the world node transform. |
| `color` | `Keyframe4[]` | no | World-root tint keyframes applied to elements in the world. |
| `kind` | `DimensionKind | null` | no | Optionally create an initial empty scene of this dimension in the world. |
| `name` | `string | null` | no | An optional label for the world. |
| `opacity` | `Keyframe1[]` | no | World-root opacity keyframes applied to elements in the world. |
| `orientation` | `Keyframe4[]` | no | World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world. |
| `pivot` | `Keyframe3[]` | no | World-root pivot keyframes applied to elements in the world. |
| `position` | `Keyframe3[]` | no | World-root position keyframes applied to elements in the world. |
| `rotation` | `Keyframe3[]` | no | World-root Euler rotation keyframes in radians applied to elements in the world. |
| `rotationX` | `Keyframe1[]` | no | World-root X-axis rotation keyframes applied to elements in the world. |
| `rotationY` | `Keyframe1[]` | no | World-root Y-axis rotation keyframes applied to elements in the world. |
| `rotationZ` | `Keyframe1[]` | no | World-root Z-axis rotation keyframes applied to elements in the world. |
| `scale` | `Keyframe3[]` | no | World-root scale keyframes applied to elements in the world. |
| `space` | `WorldSpace | null` | no | The world space configuration. |
| `timeline` | `TransformTimeline3d | null` | no | The world node's per-field transform timeline applied to elements in the world. |
| `zDepth` | `Keyframe1[]` | no | World-root depth-offset keyframes applied to elements in the world. |

### `generate`

Build and return the storyboard model authored through the generator runtime.

```ts
generate(): Storyboard
```

### `generateScene`

Bake a 2D or 3D scene into a storyboard model.

```ts
generateScene(scene: Scene): Storyboard
generateScene(options: SceneGenerateOptions): Storyboard
```

**Options — `SceneGenerateOptions`**

A `Generator.generateScene` request: the scene to bake.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene` | yes | The 2D or 3D scene. |

### `getAnimation2d`

Find an animation object in the generator's 2d scene by index or name.

```ts
getAnimation2d(): Animation2d
```

### `getAnimation3d`

Find an animation object in the generator's 3d scene by index or name.

```ts
getAnimation3d(): Animation3d
```

### `getBeatmap`

Return a loaded beatmap by difficulty name, or null when it is missing.

```ts
getBeatmap(name: string): Beatmap
getBeatmap(options: BeatmapNameOptions): Beatmap
```

**Options — `BeatmapNameOptions`**

A request naming a beatmap difficulty.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The beatmap difficulty name (`version`). |

### `getBitmap`

Read image dimensions and metadata from an arbitrary file path.

```ts
getBitmap(path: string): BitmapInfo
getBitmap(options: PathOptions): BitmapInfo
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `getCamera`

Find a generator or world camera by index or name.

```ts
getCamera(index: number): Camera2d | Camera3d
getCamera(name: string): Camera2d | Camera3d
```

### `getCamera2d`

Find a 2D generator or world camera by index or name.

```ts
getCamera2d(index: number): Camera2d
getCamera2d(name: string): Camera2d
```

### `getCamera3d`

Find a 3D generator or world camera by index or name.

```ts
getCamera3d(index: number): Camera3d
getCamera3d(name: string): Camera3d
```

### `getControlPoint`

Find a control point in the generator's active beatmap by index or name.

```ts
getControlPoint(): ControlPoint
```

### `getFft`

Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

```ts
getFft(time: number, magnitudes: number): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: OsbEasing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null, stretch: number | null): FftResult
getFft(options: GetFftOptions): FftResult
```

**Options — `GetFftOptions`**

An FFT request against the runtime's loaded audio.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | Sample time in milliseconds. |
| `magnitudes` | `number` | yes | Number of frequency bins. |
| `cutoff` | `number | null` | no | A normalization cut-off fraction in `0..=1`. |
| `easing` | `OsbEasing | null` | no | The easing applied across the bins. |
| `floatingPointValues` | `number | null` | no | Number of raw FFT floating-point values (default 1024). |
| `frequencyCutoff` | `number | null` | no | A frequency cut-off in hertz (enables advanced spectrum sampling). |
| `lengthMultiplier` | `number | null` | no | Output length multiplier (source default 10 for advanced sampling). |
| `path` | `string | null` | no | Optional audio path (relative to the mapset root) to sample instead of
the loaded audio. |
| `splitChannels` | `boolean | null` | no | Whether to duplicate each bin into separate channel values. |
| `stretch` | `number | null` | no | Spectrum stretch factor (1.0 by default). |

### `getFftFrequency`

Return the dominant or custom FFT frequency for the loaded audio.

```ts
getFftFrequency(): number
getFftFrequency(customFrequency: number | null): number
getFftFrequency(customFrequency: number | null, path: string | null): number
getFftFrequency(options: FftFrequencyOptions): number
```

**Options — `FftFrequencyOptions`**

Query the FFT frequency for an audio path or custom override.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `customFrequency` | `number | null` | no | A positive custom frequency override in hertz. |
| `path` | `string | null` | no | Optional audio path (relative to the mapset root) to inspect. |

### `getGroup`

Find a storyboard group by index or name.

```ts
getGroup(index: number): Group
getGroup(name: string): Group
```

### `getLayer`

Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.

```ts
getLayer(name: string): Layer
getLayer(name: string, osbLayer: OsbLayer | null): Layer
getLayer(index: number): Layer
getLayer(index: number, osbLayer: OsbLayer | null): Layer
getLayer(options: LayerHandleOptions): Layer
```

**Options — `LayerHandleOptions`**

Resolve or create a layer by name or index.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | The layer name. When supplied without an index, the layer is created on
first use. |
| `osbLayer` | `OsbLayer | null` | no | The standard osu! layer to assign when creating a custom layer, or to
constrain an index lookup to layers on that osu! layer. When omitted,
standard layer names keep their matching layer and custom names default
to `Foreground`. |
| `index` | `number | null` | no | The layer index to look up, optionally constrained by `osbLayer`. |

### `getLine2d`

Find a line object in the generator's 2d scene by index or name.

```ts
getLine2d(): Line2d
```

### `getLine3d`

Find a line object in the generator's 3d scene by index or name.

```ts
getLine3d(): Line3d
```

### `getMapsetBitmap`

Read image dimensions from a path relative to the mapset root.

```ts
getMapsetBitmap(path: string): BitmapInfo
getMapsetBitmap(options: PathOptions): BitmapInfo
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `getMesh2d`

Find a mesh object in the generator's 2d scene by index or name.

```ts
getMesh2d(): Mesh2d
```

### `getMesh3d`

Find a mesh object in the generator's 3d scene by index or name.

```ts
getMesh3d(): Mesh3d
```

### `getNode`

Find a generator or scene node by index or name.

```ts
getNode(index: number): Node3d
getNode(name: string): Node3d
```

### `getNode2d`

Find a generator or 2D scene node by index or name.

```ts
getNode2d(index: number): Node2d
getNode2d(name: string): Node2d
```

### `getNode3d`

Find a generator or 3D scene node by index or name.

```ts
getNode3d(index: number): Node3d
getNode3d(name: string): Node3d
```

### `getObject2d`

Find a object object in the generator's 2d scene by index or name.

```ts
getObject2d(): Object2d
```

### `getObject3d`

Find a object object in the generator's 3d scene by index or name.

```ts
getObject3d(): Object3d
```

### `getProjectBitmap`

Read image dimensions from a path relative to the project root.

```ts
getProjectBitmap(path: string): BitmapInfo
getProjectBitmap(options: PathOptions): BitmapInfo
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `getScene`

Find a generator scene by index or name.

```ts
getScene(index: number): Scene2d
getScene(name: string): Scene2d
```

### `getSprite2d`

Find a sprite object in the generator's 2d scene by index or name.

```ts
getSprite2d(): Sprite2d
```

### `getSprite3d`

Find a sprite object in the generator's 3d scene by index or name.

```ts
getSprite3d(): Sprite3d
```

### `getTriangle2d`

Find a triangle object in the generator's 2d scene by index or name.

```ts
getTriangle2d(): Triangle2d
```

### `getTriangle3d`

Find a triangle object in the generator's 3d scene by index or name.

```ts
getTriangle3d(): Triangle3d
```

### `getWorld`

Find the generator runtime's world by index or name.

```ts
getWorld(): World
getWorld(index: number): World
getWorld(name: string): World
```

### `hitObjects`

Return the hit objects from the loaded beatmap.

```ts
hitObjects(): HitObjectsResult
```

### `importOsb`

Import .osb storyboard text into the active storyboard and return its sprite count.

```ts
importOsb(text: string): number
importOsb(options: TextRequestOptions): number
```

**Options — `TextRequestOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `isWatched`

Return whether a path is registered as a generator dependency.

```ts
isWatched(path: string): boolean
isWatched(options: PathOptions): boolean
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `loadAudio`

Load a WAV audio file into the generator context and return its duration.

```ts
loadAudio(path: string): number
loadAudio(options: PathOptions): number
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `loadBeatmap`

Parse .osu text and make it the active beatmap.

```ts
loadBeatmap(text: string): LoadBeatmapResult
loadBeatmap(options: TextRequestOptions): LoadBeatmapResult
```

**Options — `TextRequestOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `loadBeatmapFile`

Parse a .osu file and make it the active beatmap.

```ts
loadBeatmapFile(path: string): LoadBeatmapResult
loadBeatmapFile(options: PathOptions): LoadBeatmapResult
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `loadMapset`

Load every .osu file from a mapset directory into the context.

```ts
loadMapset(path: string): BeatmapsResult
loadMapset(options: PathOptions): BeatmapsResult
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `log`

Append a line to the generator log.

```ts
log(text: string): void
log(options: TextRequestOptions): void
```

**Options — `TextRequestOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `logText`

Return the accumulated generator log text.

```ts
logText(): string
```

### `random`

Return a deterministic random number in the requested range.

```ts
random(max: number, min: number): number
random(options: RandomOptions): number
```

**Options — `RandomOptions`**

A deterministic random request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `max` | `number` | yes | The exclusive upper bound. |
| `min` | `number` | yes | The inclusive lower bound. |

### `randomInt`

Return a deterministic random 64-bit integer in the requested range.

```ts
randomInt(max: number, min: number): IntResult
randomInt(options: RandomIntOptions): IntResult
```

**Options — `RandomIntOptions`**

An integer random request (`min..max` with an exclusive upper bound).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `max` | `number` | yes | The exclusive upper bound. |
| `min` | `number` | yes | The inclusive lower bound. |

### `randomSeed`

Return the current deterministic RNG seed.

```ts
randomSeed(): SeedResult
```

### `readMapsetFile`

Read a text file relative to the mapset root.

```ts
readMapsetFile(path: string): string
readMapsetFile(options: PathOptions): string
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `readProjectFile`

Read a text file relative to the project root.

```ts
readProjectFile(path: string): string
readProjectFile(options: PathOptions): string
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `rollbackTransaction`

Restore the storyboard to the most recent transaction snapshot.

```ts
rollbackTransaction(): boolean
```

### `scenes`

Return the scenes created in the runtime and their count.

```ts
scenes(): SceneListResult
```

### `seed`

Set the generator's deterministic RNG seed and return it.

```ts
seed(seed: number): SeedResult
seed(options: RandomSeedOptions): SeedResult
```

**Options — `RandomSeedOptions`**

Set the deterministic RNG seed.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `seed` | `number` | yes | The new RNG seed. |

### `selectBeatmap`

Select a loaded beatmap by difficulty name and report whether it exists.

```ts
selectBeatmap(name: string): boolean
selectBeatmap(options: BeatmapNameOptions): boolean
```

**Options — `BeatmapNameOptions`**

A request naming a beatmap difficulty.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The beatmap difficulty name (`version`). |

### `selectDifficulty`

Switch the active .osu difficulty of a runtime timeline context by name.

```ts
selectDifficulty(difficulty: string): boolean
selectDifficulty(difficulty: string, mapset: string | null): boolean
selectDifficulty(difficulty: string, mapset: string | null, timeline: number | null): boolean
selectDifficulty(options: GeneratorSelectDifficultyOptions): boolean
```

**Options — `GeneratorSelectDifficultyOptions`**

A generator runtime difficulty selection request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `difficulty` | `string` | yes | The difficulty name (`.osu` `version`) to activate. |
| `mapset` | `string | null` | no | The mapset name (defaults to the active mapset). |
| `timeline` | `number | null` | no | The target timeline index (defaults to the active timeline). |

### `selectMapset`

Switch the active mapset of a runtime timeline context by name.

```ts
selectMapset(name: string): boolean
selectMapset(name: string, timeline: number | null): boolean
selectMapset(options: GeneratorSelectMapsetOptions): boolean
```

**Options — `GeneratorSelectMapsetOptions`**

A generator runtime mapset selection request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The mapset name to activate. |
| `timeline` | `number | null` | no | The target timeline index (defaults to the active timeline). |

### `selectTimeline`

Select the active timeline context by index or name for generator context queries.

```ts
selectTimeline(): boolean
selectTimeline(index: number | null): boolean
selectTimeline(index: number | null, name: string | null): boolean
selectTimeline(options: GeneratorTimelineSelectOptions): boolean
```

**Options — `GeneratorTimelineSelectOptions`**

A generator runtime timeline reference/selection request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The timeline index to select (by list position when `name` is absent). |
| `name` | `string | null` | no | The timeline name to select. |

### `setLog`

Replace the generator log text.

```ts
setLog(text: string): void
setLog(options: TextRequestOptions): void
```

**Options — `TextRequestOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `spriteCount`

Return the number of sprites in the generated storyboard.

```ts
spriteCount(): number
```

### `storyboard`

Return the current storyboard model built by the generator.

```ts
storyboard(): Storyboard
```

### `timingPointAt`

Return the red timing point active in the loaded beatmap at a time.

```ts
timingPointAt(time: number): ControlPoint
timingPointAt(options: TimeOptions): ControlPoint
```

**Options — `TimeOptions`**

A time query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The time in milliseconds. |

### `timingPoints`

Return the red timing points from the loaded beatmap.

```ts
timingPoints(): TimingPointsResult
```

### `timingTicks`

Generate timing ticks over a span using the loaded beatmap.

```ts
timingTicks(endTime: number, snapDivisor: number, startTime: number): TimingTicksResult
timingTicks(options: TimingTickSpanOptions): TimingTicksResult
```

**Options — `TimingTickSpanOptions`**

A runtime `Generator.timingTicks` request against the active beatmap.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `endTime` | `number` | yes | The range end time in milliseconds. |
| `snapDivisor` | `number` | yes | The subdivision count per beat (for example `4` for quarter beats). |
| `startTime` | `number` | yes | The range start time in milliseconds. |

### `world`

Return the runtime's single world, or null when no world has been created yet.

```ts
world(): OptionalWorldResult
```
