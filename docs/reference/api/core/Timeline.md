# Timeline

The osbClient `Timeline` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `add`

Add a keyframe channel clip to a timeline at a start time.

```ts
add(): unknown
add(anchor: number | null): unknown
add(anchor: number | null, channel: unknown): unknown
add(anchor: number | null, channel: unknown, child: unknown): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
add(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
add(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `allClips`

Return every clip in a timeline tree in shared time coordinates.

```ts
allClips(): unknown
allClips(anchor: number | null): unknown
allClips(anchor: number | null, channel: unknown): unknown
allClips(anchor: number | null, channel: unknown, child: unknown): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
allClips(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
allClips(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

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
childCount(): unknown
childCount(anchor: number | null): unknown
childCount(anchor: number | null, channel: unknown): unknown
childCount(anchor: number | null, channel: unknown, child: unknown): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
childCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
childCount(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `clipCount`

Return the total number of clips across a timeline tree.

```ts
clipCount(): unknown
clipCount(anchor: number | null): unknown
clipCount(anchor: number | null, channel: unknown): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
clipCount(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
clipCount(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `duration`

Return a timeline tree's latest clip end time.

```ts
duration(): unknown
duration(anchor: number | null): unknown
duration(anchor: number | null, channel: unknown): unknown
duration(anchor: number | null, channel: unknown, child: unknown): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
duration(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
duration(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `flush`

Flatten a timeline tree and resolve every clip to absolute time.

```ts
flush(): unknown
flush(anchor: number | null): unknown
flush(anchor: number | null, channel: unknown): unknown
flush(anchor: number | null, channel: unknown, child: unknown): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
flush(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
flush(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `group`

Add a child timeline group and return the updated timeline.

```ts
group(): unknown
group(anchor: number | null): unknown
group(anchor: number | null, channel: unknown): unknown
group(anchor: number | null, channel: unknown, child: unknown): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
group(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
group(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `merge`

Overlay another timeline's clips and children onto a timeline.

```ts
merge(): unknown
merge(anchor: number | null): unknown
merge(anchor: number | null, channel: unknown): unknown
merge(anchor: number | null, channel: unknown, child: unknown): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
merge(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
merge(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `new`

Create an empty timeline model.

```ts
new(): unknown
new(anchor: number | null): unknown
new(anchor: number | null, channel: unknown): unknown
new(anchor: number | null, channel: unknown, child: unknown): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
new(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
new(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `repeat`

Tile a timeline several times, optionally ping-ponging alternate copies.

```ts
repeat(): unknown
repeat(anchor: number | null): unknown
repeat(anchor: number | null, channel: unknown): unknown
repeat(anchor: number | null, channel: unknown, child: unknown): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
repeat(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
repeat(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `reverse`

Reverse a timeline in time about a start and end time.

```ts
reverse(): unknown
reverse(anchor: number | null): unknown
reverse(anchor: number | null, channel: unknown): unknown
reverse(anchor: number | null, channel: unknown, child: unknown): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
reverse(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
reverse(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `scale`

Scale a timeline in time about an anchor by a factor.

```ts
scale(): unknown
scale(anchor: number | null): unknown
scale(anchor: number | null, channel: unknown): unknown
scale(anchor: number | null, channel: unknown, child: unknown): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
scale(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
scale(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `shift`

Shift a timeline and its children by a delta in milliseconds.

```ts
shift(): unknown
shift(anchor: number | null): unknown
shift(anchor: number | null, channel: unknown): unknown
shift(anchor: number | null, channel: unknown, child: unknown): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
shift(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
shift(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `slice`

Extract a sub-timeline over a time range and rebase it to zero.

```ts
slice(): unknown
slice(anchor: number | null): unknown
slice(anchor: number | null, channel: unknown): unknown
slice(anchor: number | null, channel: unknown, child: unknown): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
slice(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
slice(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `stagger`

Offset each clip in a timeline by an index times a step.

```ts
stagger(): unknown
stagger(anchor: number | null): unknown
stagger(anchor: number | null, channel: unknown): unknown
stagger(anchor: number | null, channel: unknown, child: unknown): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
stagger(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
stagger(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |

### `timeRange`

Return a timeline's occupied start and end time, or null when empty.

```ts
timeRange(): unknown
timeRange(anchor: number | null): unknown
timeRange(anchor: number | null, channel: unknown): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null): unknown
timeRange(anchor: number | null, channel: unknown, child: unknown, count: number | null, delta: number | null, end: number | null, factor: number | null, other: unknown, pingPong: boolean | null, start: number | null, step: number | null, timeline: unknown): unknown
timeRange(options: TimelineOptions): unknown
```

**Options — `TimelineOptions`**

A timeline helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `channel` | `unknown` | no | A channel to add as a clip. |
| `child` | `unknown` | no | A child timeline to group. |
| `count` | `number | null` | no | The repeat count. |
| `delta` | `number | null` | no | The shift delta. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `other` | `unknown` | no | Another timeline for merge. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |
| `step` | `number | null` | no | The stagger step. |
| `timeline` | `unknown` | no | The timeline model (`{ clips, children }`). |
