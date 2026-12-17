# Beatmap

The abstract runtime osbClient `Beatmap` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `beatDurationAt`

Return the beat duration in milliseconds from the timing point active at a time.

```ts
beatDurationAt(time: number): number
beatDurationAt(options: BeatmapTimeOptions): number
```

**Options — `BeatmapTimeOptions`**

A timing query against a beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The query time in milliseconds. |

### `bpmAt`

Return the beats per minute from the timing point active at a time.

```ts
bpmAt(time: number): number
bpmAt(options: BeatmapTimeOptions): number
```

**Options — `BeatmapTimeOptions`**

A timing query against a beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The query time in milliseconds. |

### `controlPointAt`

Return the control point active at a time, or no result when none applies.

```ts
controlPointAt(time: number): OptionalControlPointResult
controlPointAt(options: BeatmapTimeOptions): OptionalControlPointResult
```

**Options — `BeatmapTimeOptions`**

A timing query against a beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The query time in milliseconds. |

### `controlPoints`

Return every timing and inherited control point in playback order.

```ts
controlPoints(): ControlPointsResult
```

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
hitObjectCount(): number
```

### `hitObjects`

Return the beatmap's hit objects with their geometry, timing and sample data.

```ts
hitObjects(): HitObjectsResult
```

### `info`

Return the beatmap's metadata, timing points and hit objects.

```ts
info(): Beatmap
```

### `timingPointAt`

Return the red (uninherited) timing point active at a time.

```ts
timingPointAt(time: number): ControlPoint
timingPointAt(options: BeatmapTimeOptions): ControlPoint
```

**Options — `BeatmapTimeOptions`**

A timing query against a beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The query time in milliseconds. |

### `timingPoints`

Return all red timing points in the beatmap.

```ts
timingPoints(): TimingPointsResult
```

### `timingTicks`

Generate snap ticks across a time range using the beatmap's timing points.

```ts
timingTicks(endTime: number, snapDivisor: number, startTime: number): TimingTicksResult
timingTicks(options: TimingTickOptions): TimingTicksResult
```

**Options — `TimingTickOptions`**

A stateless `Beatmap.timingTicks` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `endTime` | `number` | yes | The range end time in milliseconds. |
| `snapDivisor` | `number` | yes | The subdivision count per beat (for example `4` for quarter beats). |
| `startTime` | `number` | yes | The range start time in milliseconds. |

### `configure`

Update the beatmap runtime value's metadata fields and return it.

```ts
configure(): Beatmap
configure(artist: string | null): Beatmap
configure(artist: string | null, audioFilename: string | null): Beatmap
configure(artist: string | null, audioFilename: string | null, creator: string | null): Beatmap
configure(artist: string | null, audioFilename: string | null, creator: string | null, title: string | null): Beatmap
configure(artist: string | null, audioFilename: string | null, creator: string | null, title: string | null, version: string | null): Beatmap
configure(options: BeatmapConfigureOptions): Beatmap
```

**Options — `BeatmapConfigureOptions`**

A beatmap update request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `artist` | `string | null` | no | The map artist. |
| `audioFilename` | `string | null` | no | The audio filename. |
| `creator` | `string | null` | no | The map creator. |
| `title` | `string | null` | no | The map title. |
| `version` | `string | null` | no | The difficulty name. |
