# Command

The osbClient `Command` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `alignCommands`

Snap command times to a beat grid and quantize scalar values to a step.

```ts
alignCommands(commands: StoryboardCommand[]): StoryboardCommand[]
alignCommands(commands: StoryboardCommand[], beat: number | null): StoryboardCommand[]
alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null): StoryboardCommand[]
alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null, subdivision: number | null): StoryboardCommand[]
alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null, subdivision: number | null, valueStep: number | null): StoryboardCommand[]
alignCommands(options: CommandAlignCommandsOptions): StoryboardCommand[]
```

**Options — `CommandAlignCommandsOptions`**

Snap command times to a beat grid and quantize scalar values to a step.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `beat` | `number | null` | no | The beat duration. |
| `offset` | `number | null` | no | The alignment offset. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `valueStep` | `number | null` | no | The value quantization step. |

### `applyBezier`

Re-ease command spans using a cubic-bezier control curve.

```ts
applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, x2: number, y1: number, y2: number): StoryboardCommand[]
applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, x2: number, y1: number, y2: number, samples: number | null): StoryboardCommand[]
applyBezier(options: CommandApplyBezierOptions): StoryboardCommand[]
```

**Options — `CommandApplyBezierOptions`**

Re-ease command spans using a cubic-bezier control curve.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `kind` | `StoryboardCommandKind` | yes | The command kind. |
| `x1` | `number` | yes | The cubic-bezier x1 control point. |
| `x2` | `number` | yes | The cubic-bezier x2 control point. |
| `y1` | `number` | yes | The cubic-bezier y1 control point. |
| `y2` | `number` | yes | The cubic-bezier y2 control point. |
| `samples` | `number | null` | no | The sample count. |

### `applyEasing`

Re-ease command spans using the requested easing function.

```ts
applyEasing(commands: StoryboardCommand[], easing: Easing, kind: StoryboardCommandKind): StoryboardCommand[]
applyEasing(commands: StoryboardCommand[], easing: Easing, kind: StoryboardCommandKind, samples: number | null): StoryboardCommand[]
applyEasing(options: CommandApplyEasingOptions): StoryboardCommand[]
```

**Options — `CommandApplyEasingOptions`**

Re-ease command spans using the requested easing function.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `easing` | `Easing` | yes | The easing function. |
| `kind` | `StoryboardCommandKind` | yes | The command kind. |
| `samples` | `number | null` | no | The sample count. |

### `call`

Dispatch a raw storyboard command helper by name.

```ts
call(name: string): StoryboardCommand[]
call(name: string, input: unknown): StoryboardCommand[]
call(options: HelperOptions): StoryboardCommand[]
```

**Options — `HelperOptions`**

A motion-graphics helper call: a helper `name` plus its input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The helper name, e.g. `flatten`, `orbit`, `selectCommands`. |
| `input` | `unknown` | no | The helper's input (a keyframe channel, a command list, or its parameters). |

### `duplicateCommands`

Clone a command set several times, shifting each copy by an offset in milliseconds.

```ts
duplicateCommands(commands: StoryboardCommand[]): StoryboardCommand[]
duplicateCommands(commands: StoryboardCommand[], count: number | null): StoryboardCommand[]
duplicateCommands(commands: StoryboardCommand[], count: number | null, offset: number | null): StoryboardCommand[]
duplicateCommands(options: CommandDuplicateCommandsOptions): StoryboardCommand[]
```

**Options — `CommandDuplicateCommandsOptions`**

Clone a command set several times, shifting each copy by an offset in milliseconds.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `count` | `number | null` | no | The duplication count. |
| `offset` | `number | null` | no | The duplication time offset. |

### `filterCommands`

Keep only commands matching the kind or time range.

```ts
filterCommands(commands: StoryboardCommand[]): StoryboardCommand[]
filterCommands(commands: StoryboardCommand[], end: number | null): StoryboardCommand[]
filterCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): StoryboardCommand[]
filterCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): StoryboardCommand[]
filterCommands(options: CommandFilterCommandsOptions): StoryboardCommand[]
```

**Options — `CommandFilterCommandsOptions`**

Keep only commands matching the kind or time range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `end` | `number | null` | no | The range end. |
| `kind` | `StoryboardCommandKind | null` | no | A command kind filter. |
| `start` | `number | null` | no | The range start. |

### `flattenCommands`

Collapse commands to a single constant span using the chosen flatten mode.

```ts
flattenCommands(commands: StoryboardCommand[]): StoryboardCommand[]
flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null): StoryboardCommand[]
flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null, mode: string | null): StoryboardCommand[]
flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null, mode: string | null, value: number | null): StoryboardCommand[]
flattenCommands(options: CommandFlattenCommandsOptions): StoryboardCommand[]
```

**Options — `CommandFlattenCommandsOptions`**

Collapse commands to a single constant span using the chosen flatten mode.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `kind` | `StoryboardCommandKind | null` | no | A command kind filter. |
| `mode` | `string | null` | no | The flatten mode. |
| `value` | `number | null` | no | The constant value when `mode` is `value`. |

### `mapCommands`

Map scalar command values through a scale and offset transform.

```ts
mapCommands(commands: StoryboardCommand[]): StoryboardCommand[]
mapCommands(commands: StoryboardCommand[], valueOffset: number | null): StoryboardCommand[]
mapCommands(commands: StoryboardCommand[], valueOffset: number | null, valueScale: number | null): StoryboardCommand[]
mapCommands(options: CommandMapCommandsOptions): StoryboardCommand[]
```

**Options — `CommandMapCommandsOptions`**

Map scalar command values through a scale and offset transform.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `valueOffset` | `number | null` | no | The value offset. |
| `valueScale` | `number | null` | no | The value scale. |

### `mergeCommands`

Merge adjacent continuous commands of the same kind within a tolerance.

```ts
mergeCommands(commands: StoryboardCommand[]): StoryboardCommand[]
mergeCommands(commands: StoryboardCommand[], tolerance: number | null): StoryboardCommand[]
mergeCommands(options: CommandMergeCommandsOptions): StoryboardCommand[]
```

**Options — `CommandMergeCommandsOptions`**

Merge adjacent continuous commands of the same kind within a tolerance.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `tolerance` | `number | null` | no | The merge tolerance. |

### `quantizeCommands`

Round command times and scalar values to the requested steps.

```ts
quantizeCommands(commands: StoryboardCommand[]): StoryboardCommand[]
quantizeCommands(commands: StoryboardCommand[], timeStep: number | null): StoryboardCommand[]
quantizeCommands(commands: StoryboardCommand[], timeStep: number | null, valueStep: number | null): StoryboardCommand[]
quantizeCommands(options: CommandQuantizeCommandsOptions): StoryboardCommand[]
```

**Options — `CommandQuantizeCommandsOptions`**

Round command times and scalar values to the requested steps.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `timeStep` | `number | null` | no | The time quantization step. |
| `valueStep` | `number | null` | no | The value quantization step. |

### `randomizeCommands`

Add seeded jitter to command endpoint values within a range.

```ts
randomizeCommands(commands: StoryboardCommand[]): StoryboardCommand[]
randomizeCommands(commands: StoryboardCommand[], max: number | null): StoryboardCommand[]
randomizeCommands(commands: StoryboardCommand[], max: number | null, min: number | null): StoryboardCommand[]
randomizeCommands(commands: StoryboardCommand[], max: number | null, min: number | null, seed: number | null): StoryboardCommand[]
randomizeCommands(options: CommandRandomizeCommandsOptions): StoryboardCommand[]
```

**Options — `CommandRandomizeCommandsOptions`**

Add seeded jitter to command endpoint values within a range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `seed` | `number | null` | no | The deterministic randomization seed. |

### `removeCommands`

Remove commands matching the kind or time range.

```ts
removeCommands(commands: StoryboardCommand[]): StoryboardCommand[]
removeCommands(commands: StoryboardCommand[], end: number | null): StoryboardCommand[]
removeCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): StoryboardCommand[]
removeCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): StoryboardCommand[]
removeCommands(options: CommandRemoveCommandsOptions): StoryboardCommand[]
```

**Options — `CommandRemoveCommandsOptions`**

Remove commands matching the kind or time range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `end` | `number | null` | no | The range end. |
| `kind` | `StoryboardCommandKind | null` | no | A command kind filter. |
| `start` | `number | null` | no | The range start. |

### `reverseCommands`

Reverse command order and values in time about a span.

```ts
reverseCommands(commands: StoryboardCommand[], end: number, start: number): StoryboardCommand[]
reverseCommands(options: CommandReverseCommandsOptions): StoryboardCommand[]
```

**Options — `CommandReverseCommandsOptions`**

Reverse command order and values in time about a span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `end` | `number` | yes | The range end. |
| `start` | `number` | yes | The range start. |

### `scaleCommands`

Scale command times about an anchor by a factor.

```ts
scaleCommands(commands: StoryboardCommand[], factor: number): StoryboardCommand[]
scaleCommands(commands: StoryboardCommand[], factor: number, anchor: number | null): StoryboardCommand[]
scaleCommands(options: CommandScaleCommandsOptions): StoryboardCommand[]
```

**Options — `CommandScaleCommandsOptions`**

Scale command times about an anchor by a factor.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `factor` | `number` | yes | The scaling factor. |
| `anchor` | `number | null` | no | The scaling anchor time. |

### `selectCommands`

Select commands matching a kind and/or time range without mutating the input.

```ts
selectCommands(commands: StoryboardCommand[]): StoryboardCommand[]
selectCommands(commands: StoryboardCommand[], end: number | null): StoryboardCommand[]
selectCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): StoryboardCommand[]
selectCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): StoryboardCommand[]
selectCommands(options: CommandSelectCommandsOptions): StoryboardCommand[]
```

**Options — `CommandSelectCommandsOptions`**

Select commands matching a kind and/or time range without mutating the input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `end` | `number | null` | no | The range end. |
| `kind` | `StoryboardCommandKind | null` | no | A command kind filter. |
| `start` | `number | null` | no | The range start. |

### `setEasing`

Set the easing function on every command in the set.

```ts
setEasing(commands: StoryboardCommand[], easing: Easing): StoryboardCommand[]
setEasing(options: CommandSetEasingOptions): StoryboardCommand[]
```

**Options — `CommandSetEasingOptions`**

Set the easing function on every command in the set.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `easing` | `Easing` | yes | The easing function. |

### `shiftCommands`

Shift every command's start and end time by a delta in milliseconds.

```ts
shiftCommands(commands: StoryboardCommand[], delta: number): StoryboardCommand[]
shiftCommands(options: CommandShiftCommandsOptions): StoryboardCommand[]
```

**Options — `CommandShiftCommandsOptions`**

Shift every command's start and end time by a delta in milliseconds.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `delta` | `number` | yes | The shift delta. |

### `splitCommands`

Split commands spanning a time into two linear pieces.

```ts
splitCommands(at: number, commands: StoryboardCommand[]): StoryboardCommand[]
splitCommands(options: CommandSplitCommandsOptions): StoryboardCommand[]
```

**Options — `CommandSplitCommandsOptions`**

Split commands spanning a time into two linear pieces.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `at` | `number` | yes | The split time. |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
