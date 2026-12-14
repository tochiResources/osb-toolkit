# Generator

The clean `Generator` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `beatmap`

```ts
beatmap(): Beatmap
```

### `beatmapCount`

```ts
beatmapCount(): number
```

### `beatmaps`

```ts
beatmaps(): BeatmapsResult
```

### `beginTransaction`

```ts
beginTransaction(): void
```

### `commitTransaction`

```ts
commitTransaction(): boolean
```

### `controlPointAt`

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

```ts
controlPoints(): ControlPointsResult
```

### `createCamera`

```ts
createCamera(dimension: SceneKind): SceneCameraValue
createCamera(dimension: SceneKind, kind: Camera3dKind | null): SceneCameraValue
createCamera(options: GeneratorCameraCreateOptions): SceneCameraValue
```

**Options — `GeneratorCameraCreateOptions`**

A `Generator.createCamera` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `dimension` | `SceneKind` | yes | The scene dimension. |
| `kind` | `Camera3dKind | null` | no | The 3D projection kind (ignored for 2D cameras). |

### `createLayer`

```ts
createLayer(name: string): number
createLayer(options: LayerHandleOptions): number
```

**Options — `LayerHandleOptions`**

Resolve (or create) a layer by name.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The layer name. |

### `createLine`

```ts
createLine(texturePath: string): Node3dInput
createLine(texturePath: string, bitmapSize: number[] | null): Node3dInput
createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
createLine(options: Line3dCreateOptions): Node3dInput
```

**Options — `Line3dCreateOptions`**

A `Line3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |

### `createMesh`

```ts
createMesh(): Node3dInput
createMesh(name: string | null): Node3dInput
createMesh(options: Mesh3dCreateOptions): Node3dInput
```

**Options — `Mesh3dCreateOptions`**

A `Mesh3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |

### `createNode`

```ts
createNode(dimension: SceneKind): SceneNodeValue
createNode(dimension: SceneKind, layer: OsbLayer | null): SceneNodeValue
createNode(dimension: SceneKind, layer: OsbLayer | null, name: string | null): SceneNodeValue
createNode(options: GeneratorNodeCreateOptions): SceneNodeValue
```

**Options — `GeneratorNodeCreateOptions`**

A `Generator.createNode` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `dimension` | `SceneKind` | yes | The scene dimension. |
| `layer` | `OsbLayer | null` | no | The osu! layer. |
| `name` | `string | null` | no | A label for debugging. |

### `createScene`

```ts
createScene(kind: SceneKind): SceneInput
createScene(options: SceneCreateOptions): SceneInput
```

**Options — `SceneCreateOptions`**

A `Generator.createScene` request: the scene dimension.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `SceneKind` | yes | The dimension of the empty scene. |

### `createSegment`

```ts
createSegment(parent: LayerHandle): number
createSegment(options: GeneratorSegmentOptions): number
```

**Options — `GeneratorSegmentOptions`**

A `Generator.createSegment` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `parent` | `LayerHandle` | yes | The parent layer handle. |

### `createSprite`

```ts
createSprite(dimension: SceneKind, texturePath: string): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, origin: OsbOrigin | null): SceneNodeValue
createSprite(dimension: SceneKind, texturePath: string, additive: boolean | null, origin: OsbOrigin | null, origin3d: number | null): SceneNodeValue
createSprite(options: GeneratorSpriteCreateOptions): SceneNodeValue
```

**Options — `GeneratorSpriteCreateOptions`**

A `Generator.createSprite` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `dimension` | `SceneKind` | yes | The scene dimension. |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `origin` | `OsbOrigin | null` | no | The 2D anchor origin (used for `scene2d`). |
| `origin3d` | `number | null` | no | The 3D anchor origin id (used for `scene3d`). |

### `createTriangle`

```ts
createTriangle(texturePath: string): Node3dInput
createTriangle(texturePath: string, bitmapSize: number[] | null): Node3dInput
createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
createTriangle(options: Triangle3dCreateOptions): Node3dInput
```

**Options — `Triangle3dCreateOptions`**

A `Triangle3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The triangle anchor origin id (`0..8`). |

### `createWorld`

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

```ts
generate(): Storyboard
```

### `generateScene`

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

```ts
getBeatmap(name: string): Beatmap
getBeatmap(options: BeatmapNameOptions): Beatmap
```

**Options — `BeatmapNameOptions`**

A request naming a beatmap difficulty.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The beatmap difficulty name (`version`). |

### `getLayer`

```ts
getLayer(name: string): number
getLayer(options: LayerHandleOptions): number
```

**Options — `LayerHandleOptions`**

Resolve (or create) a layer by name.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The layer name. |

### `hitObjects`

```ts
hitObjects(): HitObjectsResult
```

### `importOsb`

```ts
importOsb(text: string): number
importOsb(options: TextOptions): number
```

**Options — `TextOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `layerHandle`

```ts
layerHandle(name: string): number
layerHandle(options: LayerHandleOptions): number
```

**Options — `LayerHandleOptions`**

Resolve (or create) a layer by name.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The layer name. |

### `loadBeatmap`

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

```ts
loadMapset(path: string): BeatmapsResult
loadMapset(options: PathOptions): BeatmapsResult
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `random`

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

### `rollbackTransaction`

```ts
rollbackTransaction(): boolean
```

### `selectBeatmap`

```ts
selectBeatmap(name: string): boolean
selectBeatmap(options: BeatmapNameOptions): boolean
```

**Options — `BeatmapNameOptions`**

A request naming a beatmap difficulty.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The beatmap difficulty name (`version`). |

### `spriteCount`

```ts
spriteCount(): number
```

### `storyboard`

```ts
storyboard(): Storyboard
```

### `timingPointAt`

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

```ts
timingPoints(): TimingPointsResult
```

### `timingTicks`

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
