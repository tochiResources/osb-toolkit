# TimelineContext

The abstract stateless osbClient `TimelineContext` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `activeBeatmap`

Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

```ts
static activeBeatmap(timeline: TimelineContext): OptionalBeatmapResult
static activeBeatmap(options: TimelineContextOptions): OptionalBeatmapResult
```

**Options — `TimelineContextOptions`**

A timeline inspection request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineContext` | yes | The timeline to inspect. |

### `addCamera`

Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.

```ts
static addCamera(camera: SceneCameraValue, timeline: TimelineContext): TimelineContextModel
static addCamera(options: TimelineContextAddCameraOptions): TimelineContextModel
```

**Options — `TimelineContextAddCameraOptions`**

Wire request for `TimelineContext.addCamera` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `SceneCameraValue` | yes | The camera to add. |
| `timeline` | `TimelineContext` | yes | The timeline to update. |

### `addScene`

Add a scene to a timeline context; scenes may belong to worlds and timelines.

```ts
static addScene(scene: Scene, timeline: TimelineContext): TimelineContextModel
static addScene(options: TimelineContextAddSceneOptions): TimelineContextModel
```

**Options — `TimelineContextAddSceneOptions`**

Wire request for `TimelineContext.addScene` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene` | yes | The scene to add. |
| `timeline` | `TimelineContext` | yes | The timeline to update. |

### `assignDifficulty`

Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

```ts
static assignDifficulty(beatmap: Beatmap, timeline: TimelineContext): TimelineContextModel
static assignDifficulty(beatmap: Beatmap, timeline: TimelineContext, mapset: string | null): TimelineContextModel
static assignDifficulty(beatmap: Beatmap, timeline: TimelineContext, mapset: string | null, select: boolean | null): TimelineContextModel
static assignDifficulty(options: TimelineContextAssignDifficultyOptions): TimelineContextModel
```

**Options — `TimelineContextAssignDifficultyOptions`**

Wire request for `TimelineContext.assignDifficulty` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The `.osu` beatmap to assign as a difficulty. |
| `timeline` | `TimelineContext` | yes | The timeline to update. |
| `mapset` | `string | null` | no | The target mapset name (defaults to the active mapset). |
| `select` | `boolean | null` | no | Whether to select the newly assigned difficulty (default `true`). |

### `assignMapset`

Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

```ts
static assignMapset(mapset: Mapset, timeline: TimelineContext): TimelineContextModel
static assignMapset(mapset: Mapset, timeline: TimelineContext, select: boolean | null): TimelineContextModel
static assignMapset(options: TimelineContextAssignMapsetOptions): TimelineContextModel
```

**Options — `TimelineContextAssignMapsetOptions`**

Wire request for `TimelineContext.assignMapset` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `mapset` | `Mapset` | yes | The mapset to assign (replaces a same-named mapset). |
| `timeline` | `TimelineContext` | yes | The timeline to update. |
| `select` | `boolean | null` | no | Whether to select the newly assigned mapset (default `true`). |

### `contextInfo`

Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

```ts
static contextInfo(timeline: TimelineContext): TimelineContextInfo
static contextInfo(timeline: TimelineContext, time: number | null): TimelineContextInfo
static contextInfo(options: TimelineContextTimeOptions): TimelineContextInfo
```

**Options — `TimelineContextTimeOptions`**

A timeline context info query at a time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineContext` | yes | The timeline to inspect. |
| `time` | `number | null` | no | The time in milliseconds used for the BPM sample (default `0`). |

### `create`

Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

```ts
static create(): TimelineContextModel
static create(endTime: number | null): TimelineContextModel
static create(endTime: number | null, index: number | null): TimelineContextModel
static create(endTime: number | null, index: number | null, name: string | null): TimelineContextModel
static create(endTime: number | null, index: number | null, name: string | null, startTime: number | null): TimelineContextModel
static create(options: TimelineContextCreateOptions): TimelineContextModel
```

**Options — `TimelineContextCreateOptions`**

Wire request for `TimelineContext.create` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `endTime` | `number | null` | no | The timeline's end time in milliseconds. |
| `index` | `number | null` | no | The timeline's selection index. |
| `name` | `string | null` | no | An optional label for the timeline. |
| `startTime` | `number | null` | no | The timeline's start time in milliseconds. |

### `selectDifficulty`

Switch a timeline's active .osu difficulty by name.

```ts
static selectDifficulty(difficulty: string, timeline: TimelineContext): TimelineContextModel
static selectDifficulty(difficulty: string, timeline: TimelineContext, mapset: string | null): TimelineContextModel
static selectDifficulty(options: TimelineContextSelectDifficultyOptions): TimelineContextModel
```

**Options — `TimelineContextSelectDifficultyOptions`**

Wire request for `TimelineContext.selectDifficulty` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `difficulty` | `string` | yes | The difficulty name (`.osu` `version`) to activate. |
| `timeline` | `TimelineContext` | yes | The timeline to update. |
| `mapset` | `string | null` | no | The mapset name (defaults to the active mapset). |

### `selectMapset`

Switch a timeline's active mapset by name.

```ts
static selectMapset(name: string, timeline: TimelineContext): TimelineContextModel
static selectMapset(options: TimelineContextSelectMapsetOptions): TimelineContextModel
```

**Options — `TimelineContextSelectMapsetOptions`**

Wire request for `TimelineContext.selectMapset` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The mapset name to activate. |
| `timeline` | `TimelineContext` | yes | The timeline to update. |
