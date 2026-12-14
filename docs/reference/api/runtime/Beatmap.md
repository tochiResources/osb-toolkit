# Beatmap

The clean `Beatmap` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `beatDurationAt`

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
