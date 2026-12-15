# Keyframe

The osbClient `Keyframe` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `alignKeyframes`

Snap keyframe times to a beat grid with optional offset and subdivision.

```ts
alignKeyframes(): KeyframeTransformValue
alignKeyframes(beat: number | null): KeyframeTransformValue
alignKeyframes(beat: number | null, channel: Channel2d | null): KeyframeTransformValue
alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, offset: number | null): KeyframeTransformValue
alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, offset: number | null, subdivision: number | null): KeyframeTransformValue
alignKeyframes(options: KeyframeAlignKeyframesOptions): KeyframeTransformValue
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

### `easeKeyframes`

Re-ease keyframe spans by inserting intermediate samples for the requested easing.

```ts
easeKeyframes(easing: Easing): KeyframeTransformValue
easeKeyframes(easing: Easing, channel: Channel2d | null): KeyframeTransformValue
easeKeyframes(easing: Easing, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
easeKeyframes(easing: Easing, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
easeKeyframes(easing: Easing, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, samples: number | null): KeyframeTransformValue
easeKeyframes(options: KeyframeEaseKeyframesOptions): KeyframeTransformValue
```

**Options — `KeyframeEaseKeyframesOptions`**

Re-ease keyframe spans by inserting intermediate samples for the requested easing.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `samples` | `number | null` | no | The sample count. |

### `flatten`

Collapse a keyframe channel to a constant value using the chosen mode.

```ts
flatten(): KeyframeTransformValue
flatten(axis: string | null): KeyframeTransformValue
flatten(axis: string | null, channel: Channel2d | null): KeyframeTransformValue
flatten(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
flatten(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
flatten(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, mode: string | null): KeyframeTransformValue
flatten(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, mode: string | null, value: number | null): KeyframeTransformValue
flatten(options: KeyframeFlattenOptions): KeyframeTransformValue
```

**Options — `KeyframeFlattenOptions`**

Collapse a keyframe channel to a constant value using the chosen mode.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `axis` | `string | null` | no | The channel axis. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `mode` | `string | null` | no | The flatten mode. |
| `value` | `number | null` | no | The constant value when `mode` is `value`. |

### `loopKeyframes`

Repeat a keyframe channel several times, optionally ping-ponging copies.

```ts
loopKeyframes(): KeyframeTransformValue
loopKeyframes(channel: Channel2d | null): KeyframeTransformValue
loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): KeyframeTransformValue
loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null): KeyframeTransformValue
loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null): KeyframeTransformValue
loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null, start: number | null): KeyframeTransformValue
loopKeyframes(options: KeyframeLoopKeyframesOptions): KeyframeTransformValue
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
mergeKeyframes(other: Channel2d): KeyframeTransformValue
mergeKeyframes(other: Channel2d, amount: number | null): KeyframeTransformValue
mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null): KeyframeTransformValue
mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
mergeKeyframes(options: KeyframeMergeKeyframesOptions): KeyframeTransformValue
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
mirror(): KeyframeTransformValue
mirror(axis: string | null): KeyframeTransformValue
mirror(axis: string | null, channel: Channel2d | null): KeyframeTransformValue
mirror(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
mirror(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
mirror(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, pivot: number | null): KeyframeTransformValue
mirror(options: KeyframeMirrorOptions): KeyframeTransformValue
```

**Options — `KeyframeMirrorOptions`**

Reflect keyframe values about a pivot value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `axis` | `string | null` | no | The channel axis. |
| `channel` | `Channel2d | null` | no | The keyframe channel to transform. |
| `commands` | `StoryboardCommand[] | null` | no | A command list to transform through its keyframe channel. |
| `kind` | `StoryboardCommandKind | null` | no | The command kind for command-based transforms. |
| `pivot` | `number | null` | no | The mirror pivot value. |

### `offsetKeyframes`

Offset keyframe values by a scalar delta or a delta channel.

```ts
offsetKeyframes(): KeyframeTransformValue
offsetKeyframes(channel: Channel2d | null): KeyframeTransformValue
offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null): KeyframeTransformValue
offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null, deltaChannel: Channel2d | null): KeyframeTransformValue
offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null, deltaChannel: Channel2d | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
offsetKeyframes(options: KeyframeOffsetKeyframesOptions): KeyframeTransformValue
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
pulse(): Channel2d
pulse(amplitude: number | null): Channel2d
pulse(amplitude: number | null, base: number | null): Channel2d
pulse(amplitude: number | null, base: number | null, duration: number | null): Channel2d
pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null): Channel2d
pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null, phase: number | null): Channel2d
pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null, phase: number | null, step: number | null): Channel2d
pulse(options: KeyframePulseOptions): Channel2d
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
randomize(): KeyframeTransformValue
randomize(axis: string | null): KeyframeTransformValue
randomize(axis: string | null, channel: Channel2d | null): KeyframeTransformValue
randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null): KeyframeTransformValue
randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): KeyframeTransformValue
randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, seed: number | null): KeyframeTransformValue
randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, seed: number | null, step: number | null): KeyframeTransformValue
randomize(options: KeyframeRandomizeOptions): KeyframeTransformValue
```

**Options — `KeyframeRandomizeOptions`**

Add seeded jitter to keyframe values within the requested range and step.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `axis` | `string | null` | no | The channel axis. |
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
repeatKeyframes(): KeyframeTransformValue
repeatKeyframes(channel: Channel2d | null): KeyframeTransformValue
repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): KeyframeTransformValue
repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null): KeyframeTransformValue
repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null): KeyframeTransformValue
repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null, start: number | null): KeyframeTransformValue
repeatKeyframes(options: KeyframeRepeatKeyframesOptions): KeyframeTransformValue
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
resampleKeyframes(): KeyframeTransformValue
resampleKeyframes(channel: Channel2d | null): KeyframeTransformValue
resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): KeyframeTransformValue
resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, kind: StoryboardCommandKind | null, step: number | null): KeyframeTransformValue
resampleKeyframes(options: KeyframeResampleKeyframesOptions): KeyframeTransformValue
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
reverseKeyframes(): KeyframeTransformValue
reverseKeyframes(channel: Channel2d | null): KeyframeTransformValue
reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null): KeyframeTransformValue
reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null, kind: StoryboardCommandKind | null, start: number | null): KeyframeTransformValue
reverseKeyframes(options: KeyframeReverseKeyframesOptions): KeyframeTransformValue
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
scaleKeyframes(factor: number): KeyframeTransformValue
scaleKeyframes(factor: number, channel: Channel2d | null): KeyframeTransformValue
scaleKeyframes(factor: number, channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
scaleKeyframes(factor: number, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
scaleKeyframes(options: KeyframeScaleKeyframesOptions): KeyframeTransformValue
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
scatter(): Vector3[]
scatter(count: number | null): Vector3[]
scatter(count: number | null, max: number[] | null): Vector3[]
scatter(count: number | null, max: number[] | null, min: number[] | null): Vector3[]
scatter(count: number | null, max: number[] | null, min: number[] | null, seed: number | null): Vector3[]
scatter(count: number | null, max: number[] | null, min: number[] | null, seed: number | null, spread: number | null): Vector3[]
scatter(options: KeyframeScatterOptions): Vector3[]
```

**Options — `KeyframeScatterOptions`**

Generate seeded scattered 3D points around a center with a spread.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `count` | `number | null` | no | The point count. |
| `max` | `number[] | null` | no | The maximum corner. |
| `min` | `number[] | null` | no | The minimum corner. |
| `seed` | `number | null` | no | The deterministic randomization seed. |
| `spread` | `number | null` | no | The scatter spread. |

### `simplifyKeyframes`

Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

```ts
simplifyKeyframes(): KeyframeTransformValue
simplifyKeyframes(channel: Channel2d | null): KeyframeTransformValue
simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null): KeyframeTransformValue
simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null, kind: StoryboardCommandKind | null, tolerance: number | null): KeyframeTransformValue
simplifyKeyframes(options: KeyframeSimplifyKeyframesOptions): KeyframeTransformValue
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
smoothKeyframes(): KeyframeTransformValue
smoothKeyframes(channel: Channel2d | null): KeyframeTransformValue
smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): KeyframeTransformValue
smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): KeyframeTransformValue
smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, window: number | null): KeyframeTransformValue
smoothKeyframes(options: KeyframeSmoothKeyframesOptions): KeyframeTransformValue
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
stagger(index: number, step: number): number
stagger(options: KeyframeStaggerOptions): number
```

**Options — `KeyframeStaggerOptions`**

Return the stagger offset for an element index and step.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number` | yes | The stagger index. |
| `step` | `number` | yes | The stagger step. |
