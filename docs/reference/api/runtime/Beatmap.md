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
