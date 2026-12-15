# Beatmap

The osbClient `Beatmap` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `beatDurationAt`

The beat duration at the time

```ts
beatDurationAt(beatmap: Beatmap, time: number): number
beatDurationAt(options: BeatmapTimeOptions): number
```

**Options — `BeatmapTimeOptions`**

A `Beatmap.*` value query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap value. |
| `time` | `number` | yes | The query time in milliseconds. |

### `bpmAt`

The BPM at the time

```ts
bpmAt(beatmap: Beatmap, time: number): number
bpmAt(options: BeatmapTimeOptions): number
```

**Options — `BeatmapTimeOptions`**

A `Beatmap.*` value query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap value. |
| `time` | `number` | yes | The query time in milliseconds. |

### `controlPointAt`

The active control point, if any

```ts
controlPointAt(beatmap: Beatmap, time: number): OptionalControlPointResult
controlPointAt(options: BeatmapTimeOptions): OptionalControlPointResult
```

**Options — `BeatmapTimeOptions`**

A `Beatmap.*` value query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap value. |
| `time` | `number` | yes | The query time in milliseconds. |

### `controlPoints`

The beatmap's control points

```ts
controlPoints(beatmap: Beatmap): ControlPointsResult
controlPoints(options: BeatmapValueOptions): ControlPointsResult
```

**Options — `BeatmapValueOptions`**

A value request carrying a beatmap.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `difficultyRange`

The scaled difficulty value

```ts
difficultyRange(difficulty: number, max: number, mid: number, min: number): number
difficultyRange(options: DifficultyRangeOptions): number
```

**Options — `DifficultyRangeOptions`**

A `Beatmap.difficultyRange` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `difficulty` | `number` | yes | The difficulty setting value in `0..=10`. |
| `max` | `number` | yes | The output value at difficulty `10`. |
| `mid` | `number` | yes | The output value at difficulty `5`. |
| `min` | `number` | yes | The output value at difficulty `0`. |

### `hitObjectCount`

The number of hit objects

```ts
hitObjectCount(beatmap: Beatmap): number
hitObjectCount(options: BeatmapValueOptions): number
```

**Options — `BeatmapValueOptions`**

A value request carrying a beatmap.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `hitObjects`

The beatmap's hit objects

```ts
hitObjects(beatmap: Beatmap): HitObjectsResult
hitObjects(options: BeatmapValueOptions): HitObjectsResult
```

**Options — `BeatmapValueOptions`**

A value request carrying a beatmap.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `info`

The beatmap model

```ts
info(beatmap: Beatmap): BeatmapModel
info(options: BeatmapValueOptions): BeatmapModel
```

**Options — `BeatmapValueOptions`**

A value request carrying a beatmap.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `timingPointAt`

The active red timing point

```ts
timingPointAt(beatmap: Beatmap, time: number): ControlPoint
timingPointAt(options: BeatmapTimeOptions): ControlPoint
```

**Options — `BeatmapTimeOptions`**

A `Beatmap.*` value query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap value. |
| `time` | `number` | yes | The query time in milliseconds. |

### `timingPoints`

The beatmap's red timing points

```ts
timingPoints(beatmap: Beatmap): TimingPointsResult
timingPoints(options: BeatmapValueOptions): TimingPointsResult
```

**Options — `BeatmapValueOptions`**

A value request carrying a beatmap.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `timingTicks`

The timing ticks in the requested range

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
