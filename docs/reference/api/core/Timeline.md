# Timeline

The abstract stateless osbClient `Timeline` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `add`

Add a keyframe channel clip to a timeline at a start time.

```ts
static add(channel: Channel2d, timeline: TimelineTree): TimelineTree
static add(channel: Channel2d, timeline: TimelineTree, start: number | null): TimelineTree
static add(options: TimelineAddOptions): TimelineTree
```

**Options — `TimelineAddOptions`**

Add a keyframe channel clip to a timeline at a start time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d` | yes | The channel to add as a clip. |
| `timeline` | `TimelineTree` | yes | The timeline tree. |
| `start` | `number | null` | no | The clip start time. |

### `allClips`

Return every clip in a timeline tree in shared time coordinates.

```ts
static allClips(timeline: TimelineTree): TimelineClipItem[]
static allClips(options: TimelineAllClipsOptions): TimelineClipItem[]
```

**Options — `TimelineAllClipsOptions`**

Return every clip in a timeline tree in shared time coordinates.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `call`

Dispatch a raw timeline helper by name.

```ts
static call(name: string): unknown
static call(name: string, input: unknown): unknown
static call(options: HelperOptions): unknown
```

**Options — `HelperOptions`**

A motion-graphics helper call: a helper `name` plus its input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The helper name, e.g. `flatten`, `orbit`, `selectCommands`. |
| `input` | `unknown` | no | The helper's input (a keyframe channel, a command list, or its parameters). |

### `childCount`

Return the number of direct child timelines.

```ts
static childCount(timeline: TimelineTree): number
static childCount(options: TimelineChildCountOptions): number
```

**Options — `TimelineChildCountOptions`**

Return the number of direct child timelines.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `clipCount`

Return the total number of clips across a timeline tree.

```ts
static clipCount(timeline: TimelineTree): number
static clipCount(options: TimelineClipCountOptions): number
```

**Options — `TimelineClipCountOptions`**

Return the total number of clips across a timeline tree.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `duration`

Return a timeline tree's latest clip end time.

```ts
static duration(timeline: TimelineTree): number
static duration(options: TimelineDurationOptions): number
```

**Options — `TimelineDurationOptions`**

Return a timeline tree's latest clip end time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `flush`

Flatten a timeline tree and resolve every clip to absolute time.

```ts
static flush(timeline: TimelineTree): TimelineTree
static flush(options: TimelineFlushOptions): TimelineTree
```

**Options — `TimelineFlushOptions`**

Flatten a timeline tree and resolve every clip to absolute time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `group`

Add a child timeline group and return the updated timeline.

```ts
static group(timeline: TimelineTree): TimelineTree
static group(timeline: TimelineTree, child: TimelineTree | null): TimelineTree
static group(options: TimelineGroupOptions): TimelineTree
```

**Options — `TimelineGroupOptions`**

Add a child timeline group and return the updated timeline.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |
| `child` | `TimelineTree | null` | no | The child timeline to group. |

### `merge`

Overlay another timeline's clips and children onto a timeline.

```ts
static merge(other: TimelineTree, timeline: TimelineTree): TimelineTree
static merge(options: TimelineMergeOptions): TimelineTree
```

**Options — `TimelineMergeOptions`**

Overlay another timeline's clips and children onto a timeline.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `other` | `TimelineTree` | yes | The other timeline. |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `new`

Create an empty timeline model.

```ts
static new(): TimelineTree
```

### `repeat`

Tile a timeline several times, optionally ping-ponging alternate copies.

```ts
static repeat(timeline: TimelineTree): TimelineTree
static repeat(timeline: TimelineTree, count: number | null): TimelineTree
static repeat(timeline: TimelineTree, count: number | null, pingPong: boolean | null): TimelineTree
static repeat(options: TimelineRepeatOptions): TimelineTree
```

**Options — `TimelineRepeatOptions`**

Tile a timeline several times, optionally ping-ponging alternate copies.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |
| `count` | `number | null` | no | The repeat count. |
| `pingPong` | `boolean | null` | no | Whether alternating copies ping-pong. |

### `reverse`

Reverse a timeline in time about a start and end time.

```ts
static reverse(timeline: TimelineTree): TimelineTree
static reverse(timeline: TimelineTree, end: number | null): TimelineTree
static reverse(timeline: TimelineTree, end: number | null, start: number | null): TimelineTree
static reverse(options: TimelineReverseOptions): TimelineTree
```

**Options — `TimelineReverseOptions`**

Reverse a timeline in time about a start and end time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |
| `end` | `number | null` | no | The range end. |
| `start` | `number | null` | no | The range start. |

### `scale`

Scale a timeline in time about an anchor by a factor.

```ts
static scale(factor: number, timeline: TimelineTree): TimelineTree
static scale(factor: number, timeline: TimelineTree, anchor: number | null): TimelineTree
static scale(options: TimelineScaleOptions): TimelineTree
```

**Options — `TimelineScaleOptions`**

Scale a timeline in time about an anchor by a factor.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `factor` | `number` | yes | The scaling factor. |
| `timeline` | `TimelineTree` | yes | The timeline tree. |
| `anchor` | `number | null` | no | The scaling anchor time. |

### `shift`

Shift a timeline and its children by a delta in milliseconds.

```ts
static shift(delta: number, timeline: TimelineTree): TimelineTree
static shift(options: TimelineShiftOptions): TimelineTree
```

**Options — `TimelineShiftOptions`**

Shift a timeline and its children by a delta in milliseconds.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `delta` | `number` | yes | The shift delta. |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `slice`

Extract a sub-timeline over a time range and rebase it to zero.

```ts
static slice(start: number, timeline: TimelineTree): TimelineTree
static slice(start: number, timeline: TimelineTree, end: number | null): TimelineTree
static slice(options: TimelineSliceOptions): TimelineTree
```

**Options — `TimelineSliceOptions`**

Extract a sub-timeline over a time range and rebase it to zero.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `start` | `number` | yes | The slice start. |
| `timeline` | `TimelineTree` | yes | The timeline tree. |
| `end` | `number | null` | no | The slice end. |

### `stagger`

Offset each clip in a timeline by an index times a step.

```ts
static stagger(step: number, timeline: TimelineTree): TimelineTree
static stagger(options: TimelineStaggerOptions): TimelineTree
```

**Options — `TimelineStaggerOptions`**

Offset each clip in a timeline by an index times a step.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `step` | `number` | yes | The stagger step. |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `timeRange`

Return a timeline's occupied start and end time, or null when empty.

```ts
static timeRange(timeline: TimelineTree): TimeRangeResult | null
static timeRange(options: TimelineTimeRangeOptions): TimeRangeResult | null
```

**Options — `TimelineTimeRangeOptions`**

Return a timeline's occupied start and end time, or null when empty.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |
