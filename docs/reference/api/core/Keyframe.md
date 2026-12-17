# Keyframe

The abstract stateless osbClient `Keyframe` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `alignKeyframes`

Snap keyframe times to a beat grid with optional offset and subdivision.

```ts
static alignKeyframes(): KeyframeTransformValue
static alignKeyframes(beat: number | null): KeyframeTransformValue
static alignKeyframes(beat: number | null, channel: Channel2d | null): KeyframeTransformValue
static alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, offset: number | null): KeyframeTransformValue
static alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, offset: number | null, subdivision: number | null): KeyframeTransformValue
static alignKeyframes(options: KeyframeAlignKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeAlignKeyframesOptions`**

Snap keyframe times to a beat grid with optional offset and subdivision.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beat` | `number | null` | no | The alignment beat duration. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `offset` | `number | null` | no | The alignment offset. |
| `subdivision` | `number | null` | no | The alignment subdivision. |

### `call`

Dispatch a raw keyframe helper by name.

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

### `easeKeyframes`

Re-ease keyframe spans by inserting intermediate samples for the requested easing.

```ts
static easeKeyframes(easing: EasingValue): KeyframeTransformValue
static easeKeyframes(easing: EasingValue, channel: Channel2d | null): KeyframeTransformValue
static easeKeyframes(easing: EasingValue, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static easeKeyframes(easing: EasingValue, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static easeKeyframes(easing: EasingValue, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, samples: number | null): KeyframeTransformValue
static easeKeyframes(options: KeyframeEaseKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeEaseKeyframesOptions`**

Re-ease keyframe spans by inserting intermediate samples for the requested easing.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | yes | The easing function. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `samples` | `number | null` | no | The sample count. |

### `flatten`

Collapse a keyframe channel to a constant value using the chosen mode.

```ts
static flatten(): KeyframeTransformValue
static flatten(axis: ChannelAxis | null): KeyframeTransformValue
static flatten(axis: ChannelAxis | null, channel: Channel2d | null): KeyframeTransformValue
static flatten(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static flatten(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static flatten(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, mode: FlattenMode | null): KeyframeTransformValue
static flatten(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, mode: FlattenMode | null, value: number | null): KeyframeTransformValue
static flatten(options: KeyframeFlattenOptions): KeyframeTransformValue
```

**Options — `KeyframeFlattenOptions`**

Collapse a keyframe channel to a constant value using the chosen mode.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `axis` | `ChannelAxis | null` | no | The channel axis. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `mode` | `FlattenMode | null` | no | The flatten mode. |
| `value` | `number | null` | no | The constant value when `mode` is `value`. |

### `loopKeyframes`

Repeat a keyframe channel several times, optionally ping-ponging copies.

```ts
static loopKeyframes(): KeyframeTransformValue
static loopKeyframes(channel: Channel2d | null): KeyframeTransformValue
static loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): KeyframeTransformValue
static loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null): KeyframeTransformValue
static loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null): KeyframeTransformValue
static loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null, start: number | null): KeyframeTransformValue
static loopKeyframes(options: KeyframeLoopKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeLoopKeyframesOptions`**

Repeat a keyframe channel several times, optionally ping-ponging copies.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `count` | `number | null` | no | The repeat count. |
| `end` | `number | null` | no | The range end time. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |

### `mergeKeyframes`

Blend a second keyframe channel into the first by the requested amount.

```ts
static mergeKeyframes(other: Channel2d): KeyframeTransformValue
static mergeKeyframes(other: Channel2d, amount: number | null): KeyframeTransformValue
static mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null): KeyframeTransformValue
static mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static mergeKeyframes(options: KeyframeMergeKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeMergeKeyframesOptions`**

Blend a second keyframe channel into the first by the requested amount.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `other` | `Channel2d` | yes | The second keyframe channel. |
| `amount` | `number | null` | no | The merge amount. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |

### `mirror`

Reflect keyframe values about a pivot value.

```ts
static mirror(): KeyframeTransformValue
static mirror(axis: ChannelAxis | null): KeyframeTransformValue
static mirror(axis: ChannelAxis | null, channel: Channel2d | null): KeyframeTransformValue
static mirror(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static mirror(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static mirror(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, pivot: number | null): KeyframeTransformValue
static mirror(options: KeyframeMirrorOptions): KeyframeTransformValue
```

**Options — `KeyframeMirrorOptions`**

Reflect keyframe values about a pivot value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `axis` | `ChannelAxis | null` | no | The channel axis. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `pivot` | `number | null` | no | The mirror pivot value. |

### `offsetKeyframes`

Offset keyframe values by a scalar delta or a delta channel.

```ts
static offsetKeyframes(): KeyframeTransformValue
static offsetKeyframes(channel: Channel2d | null): KeyframeTransformValue
static offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null): KeyframeTransformValue
static offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null, deltaChannel: Channel2d | null): KeyframeTransformValue
static offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null, deltaChannel: Channel2d | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static offsetKeyframes(options: KeyframeOffsetKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeOffsetKeyframesOptions`**

Offset keyframe values by a scalar delta or a delta channel.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `delta` | `number | null` | no | The offset delta. |
| `deltaChannel` | `Channel2d | null` | no | A delta channel for offsetting. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |

### `pulse`

Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

```ts
static pulse(): Channel2d
static pulse(amplitude: number | null): Channel2d
static pulse(amplitude: number | null, base: number | null): Channel2d
static pulse(amplitude: number | null, base: number | null, duration: number | null): Channel2d
static pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null): Channel2d
static pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null, phase: number | null): Channel2d
static pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null, phase: number | null, step: number | null): Channel2d
static pulse(options: KeyframePulseOptions): Channel2d
```

**Options — `KeyframePulseOptions`**

Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `amplitude` | `number | null` | no | The pulse amplitude. |
| `base` | `number | null` | no | The pulse base value. |
| `duration` | `number | null` | no | The pulse duration. |
| `frequency` | `number | null` | no | The pulse frequency. |
| `phase` | `number | null` | no | The pulse phase. |
| `step` | `number | null` | no | The sample step. |

### `randomize`

Add seeded jitter to keyframe values within the requested range and step.

```ts
static randomize(): KeyframeTransformValue
static randomize(axis: ChannelAxis | null): KeyframeTransformValue
static randomize(axis: ChannelAxis | null, channel: Channel2d | null): KeyframeTransformValue
static randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null): KeyframeTransformValue
static randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): KeyframeTransformValue
static randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, seed: number | null): KeyframeTransformValue
static randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, seed: number | null, step: number | null): KeyframeTransformValue
static randomize(options: KeyframeRandomizeOptions): KeyframeTransformValue
```

**Options — `KeyframeRandomizeOptions`**

Add seeded jitter to keyframe values within the requested range and step.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `axis` | `ChannelAxis | null` | no | The channel axis. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `seed` | `number | null` | no | The deterministic randomization seed. |
| `step` | `number | null` | no | The sample step. |

### `repeatKeyframes`

Repeat a keyframe channel several times across a time span.

```ts
static repeatKeyframes(): KeyframeTransformValue
static repeatKeyframes(channel: Channel2d | null): KeyframeTransformValue
static repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): KeyframeTransformValue
static repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null): KeyframeTransformValue
static repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null): KeyframeTransformValue
static repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null, start: number | null): KeyframeTransformValue
static repeatKeyframes(options: KeyframeRepeatKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeRepeatKeyframesOptions`**

Repeat a keyframe channel several times across a time span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `count` | `number | null` | no | The repeat count. |
| `end` | `number | null` | no | The range end time. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `pingPong` | `boolean | null` | no | Whether repeats ping-pong. |
| `start` | `number | null` | no | The range start time. |

### `resampleKeyframes`

Resample a keyframe channel to a fixed time step or sample count.

```ts
static resampleKeyframes(): KeyframeTransformValue
static resampleKeyframes(channel: Channel2d | null): KeyframeTransformValue
static resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): KeyframeTransformValue
static resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, kind: StoryboardCommandKind | null, step: number | null): KeyframeTransformValue
static resampleKeyframes(options: KeyframeResampleKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeResampleKeyframesOptions`**

Resample a keyframe channel to a fixed time step or sample count.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `count` | `number | null` | no | The sample count. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `step` | `number | null` | no | The sample step. |

### `reverseKeyframes`

Reverse keyframe timing within a time range while preserving values.

```ts
static reverseKeyframes(): KeyframeTransformValue
static reverseKeyframes(channel: Channel2d | null): KeyframeTransformValue
static reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null): KeyframeTransformValue
static reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null, kind: StoryboardCommandKind | null, start: number | null): KeyframeTransformValue
static reverseKeyframes(options: KeyframeReverseKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeReverseKeyframesOptions`**

Reverse keyframe timing within a time range while preserving values.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `end` | `number | null` | no | The range end time. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `start` | `number | null` | no | The range start time. |

### `scaleKeyframes`

Multiply keyframe values by a scaling factor.

```ts
static scaleKeyframes(factor: number): KeyframeTransformValue
static scaleKeyframes(factor: number, channel: Channel2d | null): KeyframeTransformValue
static scaleKeyframes(factor: number, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static scaleKeyframes(factor: number, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static scaleKeyframes(options: KeyframeScaleKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeScaleKeyframesOptions`**

Multiply keyframe values by a scaling factor.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `factor` | `number` | yes | The scaling factor. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |

### `scatter`

Generate seeded scattered 3D points around a center with a spread.

```ts
static scatter(): Vector3[]
static scatter(count: number | null): Vector3[]
static scatter(count: number | null, max: Vector4 | null): Vector3[]
static scatter(count: number | null, max: Vector4 | null, min: Vector4 | null): Vector3[]
static scatter(count: number | null, max: Vector4 | null, min: Vector4 | null, seed: number | null): Vector3[]
static scatter(count: number | null, max: Vector4 | null, min: Vector4 | null, seed: number | null, spread: number | null): Vector3[]
static scatter(options: KeyframeScatterOptions): Vector3[]
```

**Options — `KeyframeScatterOptions`**

Generate seeded scattered 3D points around a center with a spread.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `count` | `number | null` | no | The point count. |
| `max` | `Vector4 | null` | no | The maximum corner. |
| `min` | `Vector4 | null` | no | The minimum corner. |
| `seed` | `number | null` | no | The deterministic randomization seed. |
| `spread` | `number | null` | no | The scatter spread. |

### `simplifyKeyframes`

Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

```ts
static simplifyKeyframes(): KeyframeTransformValue
static simplifyKeyframes(channel: Channel2d | null): KeyframeTransformValue
static simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null): KeyframeTransformValue
static simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null, kind: StoryboardCommandKind | null, tolerance: number | null): KeyframeTransformValue
static simplifyKeyframes(options: KeyframeSimplifyKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeSimplifyKeyframesOptions`**

Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `decimals` | `number | null` | no | The decimal precision. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `tolerance` | `number | null` | no | The simplification tolerance. |

### `smoothKeyframes`

Smooth keyframe values with a moving-average window.

```ts
static smoothKeyframes(): KeyframeTransformValue
static smoothKeyframes(channel: Channel2d | null): KeyframeTransformValue
static smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
static smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
static smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, window: number | null): KeyframeTransformValue
static smoothKeyframes(options: KeyframeSmoothKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeSmoothKeyframesOptions`**

Smooth keyframe values with a moving-average window.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `window` | `number | null` | no | The smoothing window size. |

### `stagger`

Return the stagger offset for an element index and step.

```ts
static stagger(index: number, step: number): number
static stagger(options: KeyframeStaggerOptions): number
```

**Options — `KeyframeStaggerOptions`**

Return the stagger offset for an element index and step.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number` | yes | The stagger index. |
| `step` | `number` | yes | The stagger step. |
