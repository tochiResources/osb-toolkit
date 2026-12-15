# TimelineContext

The abstract stateless osbClient `TimelineContext` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `activeBeatmap`

Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

```ts
static activeBeatmap(timeline: TimelineContextInput): OptionalBeatmapResult
static activeBeatmap(options: TimelineContextOptions): OptionalBeatmapResult
```

**Options — `TimelineContextOptions`**

A timeline inspection request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineContextInput` | yes | The timeline to inspect. |

### `addCamera`

Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.

```ts
static addCamera(camera: SceneCameraValue, timeline: TimelineContextInput): TimelineContextInput
static addCamera(options: TimelineContextAddCameraOptions): TimelineContextInput
```

**Options — `TimelineContextAddCameraOptions`**

Wire request for `TimelineContext.addCamera` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `SceneCameraValue` | yes | The camera to add. |
| `timeline` | `TimelineContextInput` | yes | The timeline to update. |

### `addScene`

Add a scene to a timeline context; scenes may belong to worlds and timelines.

```ts
static addScene(scene: SceneInput, timeline: TimelineContextInput): TimelineContextInput
static addScene(options: TimelineContextAddSceneOptions): TimelineContextInput
```

**Options — `TimelineContextAddSceneOptions`**

Wire request for `TimelineContext.addScene` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `SceneInput` | yes | The scene to add. |
| `timeline` | `TimelineContextInput` | yes | The timeline to update. |

### `assignDifficulty`

Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

```ts
static assignDifficulty(beatmap: Beatmap, timeline: TimelineContextInput): TimelineContextInput
static assignDifficulty(beatmap: Beatmap, timeline: TimelineContextInput, mapset: string | null): TimelineContextInput
static assignDifficulty(beatmap: Beatmap, timeline: TimelineContextInput, mapset: string | null, select: boolean | null): TimelineContextInput
static assignDifficulty(options: TimelineContextAssignDifficultyOptions): TimelineContextInput
```

**Options — `TimelineContextAssignDifficultyOptions`**

Wire request for `TimelineContext.assignDifficulty` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The `.osu` beatmap to assign as a difficulty. |
| `timeline` | `TimelineContextInput` | yes | The timeline to update. |
| `mapset` | `string | null` | no | The target mapset name (defaults to the active mapset). |
| `select` | `boolean | null` | no | Whether to select the newly assigned difficulty (default `true`). |

### `assignMapset`

Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

```ts
static assignMapset(mapset: MapsetInput, timeline: TimelineContextInput): TimelineContextInput
static assignMapset(mapset: MapsetInput, timeline: TimelineContextInput, select: boolean | null): TimelineContextInput
static assignMapset(options: TimelineContextAssignMapsetOptions): TimelineContextInput
```

**Options — `TimelineContextAssignMapsetOptions`**

Wire request for `TimelineContext.assignMapset` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `mapset` | `MapsetInput` | yes | The mapset to assign (replaces a same-named mapset). |
| `timeline` | `TimelineContextInput` | yes | The timeline to update. |
| `select` | `boolean | null` | no | Whether to select the newly assigned mapset (default `true`). |

### `contextInfo`

Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

```ts
static contextInfo(timeline: TimelineContextInput): TimelineContextInfo
static contextInfo(timeline: TimelineContextInput, time: number | null): TimelineContextInfo
static contextInfo(options: TimelineContextTimeOptions): TimelineContextInfo
```

**Options — `TimelineContextTimeOptions`**

A timeline context info query at a time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineContextInput` | yes | The timeline to inspect. |
| `time` | `number | null` | no | The time in milliseconds used for the BPM sample (default `0`). |

### `create`

Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

```ts
static create(): TimelineContextInput
static create(endTime: number | null): TimelineContextInput
static create(endTime: number | null, index: number | null): TimelineContextInput
static create(endTime: number | null, index: number | null, name: string | null): TimelineContextInput
static create(endTime: number | null, index: number | null, name: string | null, startTime: number | null): TimelineContextInput
static create(options: TimelineContextCreateOptions): TimelineContextInput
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
static selectDifficulty(difficulty: string, timeline: TimelineContextInput): TimelineContextInput
static selectDifficulty(difficulty: string, timeline: TimelineContextInput, mapset: string | null): TimelineContextInput
static selectDifficulty(options: TimelineContextSelectDifficultyOptions): TimelineContextInput
```

**Options — `TimelineContextSelectDifficultyOptions`**

Wire request for `TimelineContext.selectDifficulty` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `difficulty` | `string` | yes | The difficulty name (`.osu` `version`) to activate. |
| `timeline` | `TimelineContextInput` | yes | The timeline to update. |
| `mapset` | `string | null` | no | The mapset name (defaults to the active mapset). |

### `selectMapset`

Switch a timeline's active mapset by name.

```ts
static selectMapset(name: string, timeline: TimelineContextInput): TimelineContextInput
static selectMapset(options: TimelineContextSelectMapsetOptions): TimelineContextInput
```

**Options — `TimelineContextSelectMapsetOptions`**

Wire request for `TimelineContext.selectMapset` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The mapset name to activate. |
| `timeline` | `TimelineContextInput` | yes | The timeline to update. |
