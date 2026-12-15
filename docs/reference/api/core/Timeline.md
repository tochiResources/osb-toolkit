# Timeline

The osbClient `Timeline` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `add`

Add a keyframe channel clip to a timeline at a start time.

```ts
add(channel: Channel2d, timeline: TimelineTree): TimelineTree
add(channel: Channel2d, timeline: TimelineTree, start: number | null): TimelineTree
add(options: TimelineAddOptions): TimelineTree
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
allClips(timeline: TimelineTree): TimelineClipItem[]
allClips(options: TimelineAllClipsOptions): TimelineClipItem[]
```

**Options — `TimelineAllClipsOptions`**

Return every clip in a timeline tree in shared time coordinates.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `call`

Dispatch a raw timeline helper by name.

```ts
call(name: string): unknown
call(name: string, input: unknown): unknown
call(options: HelperOptions): unknown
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
childCount(timeline: TimelineTree): number
childCount(options: TimelineChildCountOptions): number
```

**Options — `TimelineChildCountOptions`**

Return the number of direct child timelines.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `clipCount`

Return the total number of clips across a timeline tree.

```ts
clipCount(timeline: TimelineTree): number
clipCount(options: TimelineClipCountOptions): number
```

**Options — `TimelineClipCountOptions`**

Return the total number of clips across a timeline tree.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `duration`

Return a timeline tree's latest clip end time.

```ts
duration(timeline: TimelineTree): number
duration(options: TimelineDurationOptions): number
```

**Options — `TimelineDurationOptions`**

Return a timeline tree's latest clip end time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `flush`

Flatten a timeline tree and resolve every clip to absolute time.

```ts
flush(timeline: TimelineTree): TimelineTree
flush(options: TimelineFlushOptions): TimelineTree
```

**Options — `TimelineFlushOptions`**

Flatten a timeline tree and resolve every clip to absolute time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |

### `group`

Add a child timeline group and return the updated timeline.

```ts
group(timeline: TimelineTree): TimelineTree
group(timeline: TimelineTree, child: TimelineTree | null): TimelineTree
group(options: TimelineGroupOptions): TimelineTree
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
merge(other: TimelineTree, timeline: TimelineTree): TimelineTree
merge(options: TimelineMergeOptions): TimelineTree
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
new(): TimelineTree
```

### `repeat`

Tile a timeline several times, optionally ping-ponging alternate copies.

```ts
repeat(timeline: TimelineTree): TimelineTree
repeat(timeline: TimelineTree, count: number | null): TimelineTree
repeat(timeline: TimelineTree, count: number | null, pingPong: boolean | null): TimelineTree
repeat(options: TimelineRepeatOptions): TimelineTree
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
reverse(timeline: TimelineTree): TimelineTree
reverse(timeline: TimelineTree, end: number | null): TimelineTree
reverse(timeline: TimelineTree, end: number | null, start: number | null): TimelineTree
reverse(options: TimelineReverseOptions): TimelineTree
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
scale(factor: number, timeline: TimelineTree): TimelineTree
scale(factor: number, timeline: TimelineTree, anchor: number | null): TimelineTree
scale(options: TimelineScaleOptions): TimelineTree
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
shift(delta: number, timeline: TimelineTree): TimelineTree
shift(options: TimelineShiftOptions): TimelineTree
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
slice(start: number, timeline: TimelineTree): TimelineTree
slice(start: number, timeline: TimelineTree, end: number | null): TimelineTree
slice(options: TimelineSliceOptions): TimelineTree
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
stagger(step: number, timeline: TimelineTree): TimelineTree
stagger(options: TimelineStaggerOptions): TimelineTree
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
timeRange(timeline: TimelineTree): TimeRangeResult | null
timeRange(options: TimelineTimeRangeOptions): TimeRangeResult | null
```

**Options — `TimelineTimeRangeOptions`**

Return a timeline's occupied start and end time, or null when empty.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineTree` | yes | The timeline tree. |
