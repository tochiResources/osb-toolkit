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
```

**Options - `GeneratorOptions`**

Extends `GeneratorContextOptions` with the client configuration fallback used to execute generated API requests.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `baseName` | `string | null` | no | The script base identifier. |
| `filesystem` | `string | null` | no | The filesystem context (`native` or `memory`; default `native`). |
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
| `filesystem` | `string | null` | no | The filesystem context (`native` or `memory`; default `native`). |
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
configureContext(baseName: string | null, filesystem: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: string | null, height: number | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: string | null, height: number | null, mapsetPath: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: string | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: string | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: string | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: string | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: string | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null): GeneratorContextInfo
configureContext(baseName: string | null, filesystem: string | null, height: number | null, mapsetPath: string | null, multithreaded: boolean | null, name: string | null, projectPath: string | null, randomSeed: number | null, storyboardFolder: string | null, width: number | null): GeneratorContextInfo
configureContext(options: GeneratorContextOptions): GeneratorContextInfo
```

**Options — `GeneratorContextOptions`**

Configure generator context paths and metadata.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `baseName` | `string | null` | no | The script base identifier. |
| `filesystem` | `string | null` | no | The filesystem context (`native` or `memory`; default `native`). |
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

### `createAudio`

Create an audio client bound to this generator's runtime.

```ts
createAudio(): Audio
```

### `createCamera`

Create a 2D or 3D camera reference value for use in a scene.

```ts
createCamera(dimension: SceneKind): SceneCameraValue
createCamera(dimension: SceneKind, index: number | null): SceneCameraValue
createCamera(dimension: SceneKind, index: number | null, kind: Camera3dKind | null): SceneCameraValue
createCamera(dimension: SceneKind, index: number | null, kind: Camera3dKind | null, name: string | null): SceneCameraValue
createCamera(options: GeneratorCameraCreateOptions): SceneCameraValue
```

**Options — `GeneratorCameraCreateOptions`**

Create a 2D or 3D camera reference value for use in a scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `dimension` | `SceneKind` | yes | The scene dimension. |
| `index` | `number | null` | no | An optional camera selection index. |
| `kind` | `Camera3dKind | null` | no | The 3D projection kind (ignored for 2D cameras). |
| `name` | `string | null` | no | An optional camera name for generator lookups. |

### `createGroup`

Create an anonymous nested child group beneath the specified parent layer or group.

```ts
createGroup(parent: LayerHandle): Group
createGroup(options: GeneratorGroupOptions): Group
```

**Options — `GeneratorGroupOptions`**

Create an anonymous nested child group beneath the specified parent layer or group.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `parent` | `LayerHandle` | yes | The parent layer or group handle. |

### `createLine`

Create a 3D line node referencing a line texture and optional thickness metadata.

```ts
createLine(texturePath: string): Node3d
createLine(texturePath: string, bitmapSize: number[] | null): Node3d
createLine(texturePath: string, bitmapSize: number[] | null, name: string | null): Node3d
createLine(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Node3d
createLine(options: Line3dCreateOptions): Node3d
```

**Options — `Line3dCreateOptions`**

Create a 3D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | An optional line node name for generator lookups. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |

### `createMesh`

Create a 3D mesh node referencing a mesh texture and optional bitmap size.

```ts
createMesh(): Node3d
createMesh(name: string | null): Node3d
createMesh(options: Mesh3dCreateOptions): Node3d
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
createScene(kind: SceneKind): Scene
createScene(kind: SceneKind, index: number | null): Scene
createScene(kind: SceneKind, index: number | null, name: string | null): Scene
createScene(options: SceneCreateOptions): Scene
```

**Options — `SceneCreateOptions`**

A `Generator.createScene` request: the scene dimension and optional metadata.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `SceneKind` | yes | The dimension of the empty scene. |
| `index` | `number | null` | no | An optional scene selection index. |
| `name` | `string | null` | no | An optional scene name for generator lookups. |

### `createSprite`

Create a 2D or 3D sprite node value of the requested dimension.

```ts
createSprite(dimension: SceneKind, texturePath: string): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, name: string | null): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, name: string | null, origin: OsbOrigin | null): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, name: string | null, origin: OsbOrigin | null, origin3d: number | null): SceneNodeValue
createSprite(options: GeneratorSpriteCreateOptions): SceneNodeValue
```

**Options — `GeneratorSpriteCreateOptions`**

Create a 2D or 3D sprite node value of the requested dimension.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `dimension` | `SceneKind` | yes | The scene dimension. |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `OsbOrigin | null` | no | The 2D anchor origin (used for `scene2d`). |
| `origin3d` | `number | null` | no | The 3D anchor origin id (used for `scene3d`). |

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

### `createTriangle`

Create a 3D triangle node referencing a triangle texture.

```ts
createTriangle(texturePath: string): Node3d
createTriangle(texturePath: string, bitmapSize: number[] | null): Node3d
createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null): Node3d
createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Node3d
createTriangle(options: Triangle3dCreateOptions): Node3d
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
createWorld(kind: SceneKind | null): World
createWorld(kind: SceneKind | null, name: string | null): World
createWorld(kind: SceneKind | null, name: string | null, space: WorldSpace | null): World
createWorld(options: WorldCreateOptions): World
```

**Options — `WorldCreateOptions`**

Wire request for `World.create` / `Generator.createWorld` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `SceneKind | null` | no | Optionally create an initial empty scene of this dimension in the world. |
| `name` | `string | null` | no | An optional label for the world. |
| `space` | `WorldSpace | null` | no | The world space configuration. |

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

Find a generator or scene camera by index or name.

```ts
getCamera(index: number): SceneCameraValue
getCamera(name: string): SceneCameraValue
```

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

### `getLine`

Find a created or scene-contained line node by index or name.

```ts
getLine(index: number): Node3d
getLine(name: string): Node3d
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

### `getMesh`

Find a created or scene-contained mesh node by index or name.

```ts
getMesh(index: number): Node3d
getMesh(name: string): Node3d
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
getScene(index: number): Scene
getScene(name: string): Scene
```

### `getSprite`

Find a storyboard sprite by global index or name across all layers.

```ts
getSprite(index: number): Sprite
getSprite(name: string): Sprite
```

### `getTriangle`

Find a created or scene-contained triangle node by index or name.

```ts
getTriangle(index: number): Node3d
getTriangle(name: string): Node3d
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
