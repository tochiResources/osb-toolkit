# Generator

The osbClient `Generator` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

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

### `audioDuration`

Return the duration of the runtime's loaded audio in milliseconds.

```ts
audioDuration(): number
```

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
configureContext(baseName: string | null, mapsetPath: string | null): GeneratorContextInfo
configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null): GeneratorContextInfo
configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null): GeneratorContextInfo
configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null): GeneratorContextInfo
configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null): GeneratorContextInfo
configureContext(baseName: string | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null): GeneratorContextInfo
configureContext(options: GeneratorContextOptions): GeneratorContextInfo
```

**Options — `GeneratorContextOptions`**

Configure generator context paths and metadata.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `baseName` | `string | null` | no | The script base identifier. |
| `mapsetPath` | `string | null` | no | The mapset root directory. |
| `multithreaded` | `boolean | null` | no | Whether the effect is marked multithreaded. |
| `name` | `string | null` | no | The script name. |
| `projectPath` | `string | null` | no | The project root directory. |
| `randomSeed` | `number | null` | no | Optionally reseed the deterministic RNG. |
| `storyboardFolder` | `string | null` | no | The storyboard folder name. |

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

### `createCamera`

Create a 2D or 3D camera reference value for use in a scene.

```ts
createCamera(dimension: SceneKind): SceneCameraValue
createCamera(dimension: SceneKind, kind: Camera3dKind | null): SceneCameraValue
createCamera(options: GeneratorCameraCreateOptions): SceneCameraValue
```

**Options — `GeneratorCameraCreateOptions`**

Create a 2D or 3D camera reference value for use in a scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `dimension` | `SceneKind` | yes | The scene dimension. |
| `kind` | `Camera3dKind | null` | no | The 3D projection kind (ignored for 2D cameras). |

### `createGroup`

Create an anonymous nested child group beneath the specified parent layer or group.

```ts
createGroup(parent: LayerHandle): number
createGroup(options: GeneratorGroupOptions): number
```

**Options — `GeneratorGroupOptions`**

Create an anonymous nested child group beneath the specified parent layer or group.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `parent` | `LayerHandle` | yes | The parent layer or group handle. |

### `createLayer`

Create a named layer with an optional osu! layer assignment and reject duplicate names.

```ts
createLayer(name: string): number
createLayer(name: string, osbLayer: OsbLayer | null): number
createLayer(options: LayerHandleOptions): number
```

**Options — `LayerHandleOptions`**

Create or resolve a layer by name.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The layer name. |
| `osbLayer` | `OsbLayer | null` | no | The standard osu! layer to assign when creating a custom layer. When
omitted, standard layer names keep their matching layer and custom
names default to `Foreground`. |

### `createLine`

Create a 3D line node referencing a line texture and optional thickness metadata.

```ts
createLine(texturePath: string): Node3dInput
createLine(texturePath: string, bitmapSize: number[] | null): Node3dInput
createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
createLine(options: Line3dCreateOptions): Node3dInput
```

**Options — `Line3dCreateOptions`**

Create a 3D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |

### `createMesh`

Create a 3D mesh node referencing a mesh texture and optional bitmap size.

```ts
createMesh(): Node3dInput
createMesh(name: string | null): Node3dInput
createMesh(options: Mesh3dCreateOptions): Node3dInput
```

**Options — `Mesh3dCreateOptions`**

Create a 3D mesh node with optional name, texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |

### `createNode`

Create a 2D or 3D scene node value of the requested dimension.

```ts
createNode(dimension: SceneKind): SceneNodeValue
createNode(dimension: SceneKind, layer: OsbLayer | null): SceneNodeValue
createNode(dimension: SceneKind, layer: OsbLayer | null, name: string | null): SceneNodeValue
createNode(options: GeneratorNodeCreateOptions): SceneNodeValue
```

**Options — `GeneratorNodeCreateOptions`**

Create a 2D or 3D scene node value of the requested dimension.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `dimension` | `SceneKind` | yes | The scene dimension. |
| `layer` | `OsbLayer | null` | no | The osu! layer. |
| `name` | `string | null` | no | A label for debugging. |

### `createScene`

Create an empty 2D or 3D scene value for building a baked storyboard.

```ts
createScene(kind: SceneKind): SceneInput
createScene(options: SceneCreateOptions): SceneInput
```

**Options — `SceneCreateOptions`**

A `Generator.createScene` request: the scene dimension.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `SceneKind` | yes | The dimension of the empty scene. |

### `createSprite`

Create a 2D or 3D sprite node value of the requested dimension.

```ts
createSprite(dimension: SceneKind, texturePath: string): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, origin: OsbOrigin | null): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, origin: OsbOrigin | null, origin3d: number | null): SceneNodeValue
createSprite(options: GeneratorSpriteCreateOptions): SceneNodeValue
```

**Options — `GeneratorSpriteCreateOptions`**

Create a 2D or 3D sprite node value of the requested dimension.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `dimension` | `SceneKind` | yes | The scene dimension. |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `origin` | `OsbOrigin | null` | no | The 2D anchor origin (used for `scene2d`). |
| `origin3d` | `number | null` | no | The 3D anchor origin id (used for `scene3d`). |

### `createTriangle`

Create a 3D triangle node referencing a triangle texture.

```ts
createTriangle(texturePath: string): Node3dInput
createTriangle(texturePath: string, bitmapSize: number[] | null): Node3dInput
createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
createTriangle(options: Triangle3dCreateOptions): Node3dInput
```

**Options — `Triangle3dCreateOptions`**

Create a 3D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The triangle anchor origin id (`0..8`). |

### `createWorld`

Create an empty world value for composing scene geometry.

```ts
createWorld(kind: SceneKind): SceneInput
createWorld(options: SceneCreateOptions): SceneInput
```

**Options — `SceneCreateOptions`**

A `Generator.createScene` request: the scene dimension.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `SceneKind` | yes | The dimension of the empty scene. |

### `generate`

Build and return the storyboard model authored through the generator runtime.

```ts
generate(): Storyboard
```

### `generateScene`

Bake a 2D or 3D scene into a storyboard model.

```ts
generateScene(scene: SceneInput): Storyboard
generateScene(options: SceneGenerateOptions): Storyboard
```

**Options — `SceneGenerateOptions`**

A `Generator.generateScene` request: the scene to bake.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `SceneInput` | yes | The 2D or 3D scene. |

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

### `getFft`

Sample FFT magnitudes from the loaded audio with cutoff and advanced options.

```ts
getFft(time: number, magnitudes: number): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null): FftResult
getFft(time: number, magnitudes: number, cutoff: number | null, easing: Easing | null, floatingPointValues: number | null, frequencyCutoff: number | null, lengthMultiplier: number | null, path: string | null, splitChannels: boolean | null, stretch: number | null): FftResult
getFft(options: GetFftOptions): FftResult
```

**Options — `GetFftOptions`**

An FFT request against the runtime's loaded audio.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | Sample time in milliseconds. |
| `magnitudes` | `number` | yes | Number of frequency bins. |
| `cutoff` | `number | null` | no | A normalization cut-off fraction in `0..=1`. |
| `easing` | `Easing | null` | no | The easing applied across the bins. |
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

### `getLayer`

Resolve a layer by name, creating a custom layer on first use with an optional osu! layer assignment.

```ts
getLayer(name: string): number
getLayer(name: string, osbLayer: OsbLayer | null): number
getLayer(options: LayerHandleOptions): number
```

**Options — `LayerHandleOptions`**

Create or resolve a layer by name.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The layer name. |
| `osbLayer` | `OsbLayer | null` | no | The standard osu! layer to assign when creating a custom layer. When
omitted, standard layer names keep their matching layer and custom
names default to `Foreground`. |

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

### `hitObjects`

Return the hit objects from the loaded beatmap.

```ts
hitObjects(): HitObjectsResult
```

### `importOsb`

Import .osb storyboard text into the active storyboard and return its sprite count.

```ts
importOsb(text: string): number
importOsb(options: TextOptions): number
```

**Options — `TextOptions`**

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

### `layerHandle`

Resolve a layer handle by name, creating a custom layer on first use with an optional osu! layer assignment.

```ts
layerHandle(name: string): number
layerHandle(name: string, osbLayer: OsbLayer | null): number
layerHandle(options: LayerHandleOptions): number
```

**Options — `LayerHandleOptions`**

Create or resolve a layer by name.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The layer name. |
| `osbLayer` | `OsbLayer | null` | no | The standard osu! layer to assign when creating a custom layer. When
omitted, standard layer names keep their matching layer and custom
names default to `Foreground`. |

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
loadBeatmap(options: TextOptions): LoadBeatmapResult
```

**Options — `TextOptions`**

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
log(options: TextOptions): void
```

**Options — `TextOptions`**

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

### `setLog`

Replace the generator log text.

```ts
setLog(text: string): void
setLog(options: TextOptions): void
```

**Options — `TextOptions`**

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
