# World

The abstract stateless osbClient `World` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `activeCamera`

Select the active world camera: the active-command camera with the largest index.

```ts
static activeCamera(world: World): ActiveItemResult
static activeCamera(world: World, time: number | null): ActiveItemResult
static activeCamera(options: WorldTimeOptions): ActiveItemResult
```

**Options — `WorldTimeOptions`**

A world active-selection query at a time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `world` | `World` | yes | The world to inspect. |
| `time` | `number | null` | no | The query time in milliseconds (any time when omitted). |

### `activeScene`

Select the active world scene: the active-command scene with the largest index.

```ts
static activeScene(world: World): ActiveItemResult
static activeScene(world: World, time: number | null): ActiveItemResult
static activeScene(options: WorldTimeOptions): ActiveItemResult
```

**Options — `WorldTimeOptions`**

A world active-selection query at a time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `world` | `World` | yes | The world to inspect. |
| `time` | `number | null` | no | The query time in milliseconds (any time when omitted). |

### `activeTimeline`

Select the active world timeline: the active-command timeline with the largest index.

```ts
static activeTimeline(world: World): ActiveItemResult
static activeTimeline(world: World, time: number | null): ActiveItemResult
static activeTimeline(options: WorldTimeOptions): ActiveItemResult
```

**Options — `WorldTimeOptions`**

A world active-selection query at a time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `world` | `World` | yes | The world to inspect. |
| `time` | `number | null` | no | The query time in milliseconds (any time when omitted). |

### `addCamera`

Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.

```ts
static addCamera(camera: SceneCameraValue, world: World): WorldModel
static addCamera(options: WorldAddCameraOptions): WorldModel
```

**Options — `WorldAddCameraOptions`**

Wire request for `World.addCamera` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `SceneCameraValue` | yes | The camera to add. |
| `world` | `World` | yes | The world to update. |

### `addScene`

Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

```ts
static addScene(scene: Scene, world: World): WorldModel
static addScene(options: WorldAddSceneOptions): WorldModel
```

**Options — `WorldAddSceneOptions`**

Wire request for `World.addScene` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene` | yes | The scene to add. |
| `world` | `World` | yes | The world to update. |

### `addTimeline`

Add a timeline context to a world; timelines may only belong to worlds and scenes.

```ts
static addTimeline(timeline: TimelineContext, world: World): WorldModel
static addTimeline(options: WorldAddTimelineOptions): WorldModel
```

**Options — `WorldAddTimelineOptions`**

Wire request for `World.addTimeline` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineContext` | yes | The timeline to add. |
| `world` | `World` | yes | The world to update. |

### `create`

Create an empty world value with its default 10x-50x scene-space configuration.

```ts
static create(): WorldModel
static create(kind: DimensionKind | null): WorldModel
static create(kind: DimensionKind | null, name: string | null): WorldModel
static create(kind: DimensionKind | null, name: string | null, space: WorldSpace | null): WorldModel
static create(options: WorldCreateOptions): WorldModel
```

**Options — `WorldCreateOptions`**

Wire request for `World.create` / `Generator.createWorld` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `DimensionKind | null` | no | Optionally create an initial empty scene of this dimension in the world. |
| `name` | `string | null` | no | An optional label for the world. |
| `space` | `WorldSpace | null` | no | The world space configuration. |

### `dofAt`

Sample world-space depth-of-field opacity and blur for a camera distance.

```ts
static dofAt(distance: number, world: World): WorldDofResult
static dofAt(options: WorldDistanceOptions): WorldDofResult
```

**Options — `WorldDistanceOptions`**

A world distance query (LOD/DOF).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `distance` | `number` | yes | The distance in world units. |
| `world` | `World` | yes | The world to inspect. |

### `generate`

Bake a world's active scenes and cameras through its world space into a storyboard model.

```ts
static generate(world: World): Storyboard
static generate(world: World, options: BakeOptions): Storyboard
static generate(options: WorldGenerateOptions): Storyboard
```

**Options — `WorldGenerateOptions`**

Wire request for `World.generate` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `world` | `World` | yes | The world to bake. |
| `options` | `BakeOptions` | no | The bake options. |

### `lodAt`

Select the world-space LOD level for a distance in world units.

```ts
static lodAt(distance: number, world: World): LodSampleResult
static lodAt(options: WorldDistanceOptions): LodSampleResult
```

**Options — `WorldDistanceOptions`**

A world distance query (LOD/DOF).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `distance` | `number` | yes | The distance in world units. |
| `world` | `World` | yes | The world to inspect. |

### `space`

Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.

```ts
static space(world: World): WorldSpaceResult
static space(options: WorldOptions): WorldSpaceResult
```

**Options — `WorldOptions`**

A world inspection request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `world` | `World` | yes | The world to inspect. |

### `timeRange`

Return the keyframed time span across a world's scenes, cameras and timelines.

```ts
static timeRange(world: World): TimeRangeResult
static timeRange(options: WorldOptions): TimeRangeResult
```

**Options — `WorldOptions`**

A world inspection request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `world` | `World` | yes | The world to inspect. |
