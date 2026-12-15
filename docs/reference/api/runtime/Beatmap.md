# Beatmap

The osbClient `Beatmap` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `beatDurationAt`

Return the beat duration in milliseconds from the timing point active at a time.

```ts
beatDurationAt(beatmap: Beatmap, time: number): number
beatDurationAt(options: BeatmapTimeOptions): number
```

**Options — `BeatmapTimeOptions`**

A timing query against a beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model whose timing is queried. |
| `time` | `number` | yes | The query time in milliseconds. |

### `bpmAt`

Return the beats per minute from the timing point active at a time.

```ts
bpmAt(beatmap: Beatmap, time: number): number
bpmAt(options: BeatmapTimeOptions): number
```

**Options — `BeatmapTimeOptions`**

A timing query against a beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model whose timing is queried. |
| `time` | `number` | yes | The query time in milliseconds. |

### `controlPointAt`

Return the control point active at a time, or no result when none applies.

```ts
controlPointAt(beatmap: Beatmap, time: number): OptionalControlPointResult
controlPointAt(options: BeatmapTimeOptions): OptionalControlPointResult
```

**Options — `BeatmapTimeOptions`**

A timing query against a beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model whose timing is queried. |
| `time` | `number` | yes | The query time in milliseconds. |

### `controlPoints`

Return every timing and inherited control point in playback order.

```ts
controlPoints(beatmap: Beatmap): ControlPointsResult
controlPoints(options: BeatmapValueOptions): ControlPointsResult
```

**Options — `BeatmapValueOptions`**

A request that carries a beatmap model for property inspection.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `difficultyRange`

Scale a difficulty setting between min, mid and max across difficulty 0..10.

```ts
difficultyRange(difficulty: number, max: number, mid: number, min: number): number
difficultyRange(options: DifficultyRangeOptions): number
```

**Options — `DifficultyRangeOptions`**

Scale a difficulty setting between min, mid and max across difficulty 0..10.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `difficulty` | `number` | yes | The difficulty setting value in `0..=10`. |
| `max` | `number` | yes | The output value at difficulty `10`. |
| `mid` | `number` | yes | The output value at difficulty `5`. |
| `min` | `number` | yes | The output value at difficulty `0`. |

### `hitObjectCount`

Return the number of hit objects in the beatmap.

```ts
hitObjectCount(beatmap: Beatmap): number
hitObjectCount(options: BeatmapValueOptions): number
```

**Options — `BeatmapValueOptions`**

A request that carries a beatmap model for property inspection.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `hitObjects`

Return the beatmap's hit objects with their geometry, timing and sample data.

```ts
hitObjects(beatmap: Beatmap): HitObjectsResult
hitObjects(options: BeatmapValueOptions): HitObjectsResult
```

**Options — `BeatmapValueOptions`**

A request that carries a beatmap model for property inspection.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `info`

Return the beatmap's metadata, timing points and hit objects.

```ts
info(beatmap: Beatmap): BeatmapModel
info(options: BeatmapValueOptions): BeatmapModel
```

**Options — `BeatmapValueOptions`**

A request that carries a beatmap model for property inspection.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `timingPointAt`

Return the red (uninherited) timing point active at a time.

```ts
timingPointAt(beatmap: Beatmap, time: number): ControlPoint
timingPointAt(options: BeatmapTimeOptions): ControlPoint
```

**Options — `BeatmapTimeOptions`**

A timing query against a beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model whose timing is queried. |
| `time` | `number` | yes | The query time in milliseconds. |

### `timingPoints`

Return all red timing points in the beatmap.

```ts
timingPoints(beatmap: Beatmap): TimingPointsResult
timingPoints(options: BeatmapValueOptions): TimingPointsResult
```

**Options — `BeatmapValueOptions`**

A request that carries a beatmap model for property inspection.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `timingTicks`

Generate snap ticks across a time range using the beatmap's timing points.

```ts
timingTicks(beatmap: Beatmap, endTime: number, snapDivisor: number, startTime: number): TimingTicksResult
timingTicks(options: TimingTickOptions): TimingTicksResult
```

**Options — `TimingTickOptions`**

A stateless `Beatmap.timingTicks` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |
| `endTime` | `number` | yes | The range end time in milliseconds. |
| `snapDivisor` | `number` | yes | The subdivision count per beat (for example `4` for quarter beats). |
| `startTime` | `number` | yes | The range start time in milliseconds. |
