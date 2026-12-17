# Command

The abstract stateless osbClient `Command` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `alignCommands`

Snap command times to a beat grid and quantize scalar values to a step.

```ts
static alignCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static alignCommands(commands: StoryboardCommand[], beat: number | null): StoryboardCommand[]
static alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null): StoryboardCommand[]
static alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null, subdivision: number | null): StoryboardCommand[]
static alignCommands(commands: StoryboardCommand[], beat: number | null, offset: number | null, subdivision: number | null, valueStep: number | null): StoryboardCommand[]
static alignCommands(options: CommandAlignCommandsOptions): StoryboardCommand[]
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
static applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, x2: number, y1: number, y2: number): StoryboardCommand[]
static applyBezier(commands: StoryboardCommand[], kind: StoryboardCommandKind, x1: number, x2: number, y1: number, y2: number, samples: number | null): StoryboardCommand[]
static applyBezier(options: CommandApplyBezierOptions): StoryboardCommand[]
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
static applyEasing(commands: StoryboardCommand[], easing: EasingValue, kind: StoryboardCommandKind): StoryboardCommand[]
static applyEasing(commands: StoryboardCommand[], easing: EasingValue, kind: StoryboardCommandKind, samples: number | null): StoryboardCommand[]
static applyEasing(options: CommandApplyEasingOptions): StoryboardCommand[]
```

**Options — `CommandApplyEasingOptions`**

Re-ease command spans using the requested easing function.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `easing` | `EasingValue` | yes | The easing function. |
| `kind` | `StoryboardCommandKind` | yes | The command kind. |
| `samples` | `number | null` | no | The sample count. |

### `call`

Dispatch a raw storyboard command helper by name.

```ts
static call(name: string): StoryboardCommand[]
static call(name: string, input: unknown): StoryboardCommand[]
static call(options: HelperOptions): StoryboardCommand[]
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
static duplicateCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static duplicateCommands(commands: StoryboardCommand[], count: number | null): StoryboardCommand[]
static duplicateCommands(commands: StoryboardCommand[], count: number | null, offset: number | null): StoryboardCommand[]
static duplicateCommands(options: CommandDuplicateCommandsOptions): StoryboardCommand[]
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
static filterCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static filterCommands(commands: StoryboardCommand[], end: number | null): StoryboardCommand[]
static filterCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): StoryboardCommand[]
static filterCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): StoryboardCommand[]
static filterCommands(options: CommandFilterCommandsOptions): StoryboardCommand[]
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
static flattenCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null): StoryboardCommand[]
static flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null, mode: FlattenMode | null): StoryboardCommand[]
static flattenCommands(commands: StoryboardCommand[], kind: StoryboardCommandKind | null, mode: FlattenMode | null, value: number | null): StoryboardCommand[]
static flattenCommands(options: CommandFlattenCommandsOptions): StoryboardCommand[]
```

**Options — `CommandFlattenCommandsOptions`**

Collapse commands to a single constant span using the chosen flatten mode.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `kind` | `StoryboardCommandKind | null` | no | A command kind filter. |
| `mode` | `FlattenMode | null` | no | The flatten mode. |
| `value` | `number | null` | no | The constant value when `mode` is `value`. |

### `mapCommands`

Map scalar command values through a scale and offset transform.

```ts
static mapCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static mapCommands(commands: StoryboardCommand[], valueOffset: number | null): StoryboardCommand[]
static mapCommands(commands: StoryboardCommand[], valueOffset: number | null, valueScale: number | null): StoryboardCommand[]
static mapCommands(options: CommandMapCommandsOptions): StoryboardCommand[]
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
static mergeCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static mergeCommands(commands: StoryboardCommand[], tolerance: number | null): StoryboardCommand[]
static mergeCommands(options: CommandMergeCommandsOptions): StoryboardCommand[]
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
static quantizeCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static quantizeCommands(commands: StoryboardCommand[], timeStep: number | null): StoryboardCommand[]
static quantizeCommands(commands: StoryboardCommand[], timeStep: number | null, valueStep: number | null): StoryboardCommand[]
static quantizeCommands(options: CommandQuantizeCommandsOptions): StoryboardCommand[]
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
static randomizeCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static randomizeCommands(commands: StoryboardCommand[], max: number | null): StoryboardCommand[]
static randomizeCommands(commands: StoryboardCommand[], max: number | null, min: number | null): StoryboardCommand[]
static randomizeCommands(commands: StoryboardCommand[], max: number | null, min: number | null, seed: number | null): StoryboardCommand[]
static randomizeCommands(options: CommandRandomizeCommandsOptions): StoryboardCommand[]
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
static removeCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static removeCommands(commands: StoryboardCommand[], end: number | null): StoryboardCommand[]
static removeCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): StoryboardCommand[]
static removeCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): StoryboardCommand[]
static removeCommands(options: CommandRemoveCommandsOptions): StoryboardCommand[]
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
static reverseCommands(commands: StoryboardCommand[], end: number, start: number): StoryboardCommand[]
static reverseCommands(options: CommandReverseCommandsOptions): StoryboardCommand[]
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
static scaleCommands(commands: StoryboardCommand[], factor: number): StoryboardCommand[]
static scaleCommands(commands: StoryboardCommand[], factor: number, anchor: number | null): StoryboardCommand[]
static scaleCommands(options: CommandScaleCommandsOptions): StoryboardCommand[]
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
static selectCommands(commands: StoryboardCommand[]): StoryboardCommand[]
static selectCommands(commands: StoryboardCommand[], end: number | null): StoryboardCommand[]
static selectCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null): StoryboardCommand[]
static selectCommands(commands: StoryboardCommand[], end: number | null, kind: StoryboardCommandKind | null, start: number | null): StoryboardCommand[]
static selectCommands(options: CommandSelectCommandsOptions): StoryboardCommand[]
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
static setEasing(commands: StoryboardCommand[], easing: EasingValue): StoryboardCommand[]
static setEasing(options: CommandSetEasingOptions): StoryboardCommand[]
```

**Options — `CommandSetEasingOptions`**

Set the easing function on every command in the set.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `easing` | `EasingValue` | yes | The easing function. |

### `shiftCommands`

Shift every command's start and end time by a delta in milliseconds.

```ts
static shiftCommands(commands: StoryboardCommand[], delta: number): StoryboardCommand[]
static shiftCommands(options: CommandShiftCommandsOptions): StoryboardCommand[]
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
static splitCommands(at: number, commands: StoryboardCommand[]): StoryboardCommand[]
static splitCommands(options: CommandSplitCommandsOptions): StoryboardCommand[]
```

**Options — `CommandSplitCommandsOptions`**

Split commands spanning a time into two linear pieces.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `at` | `number` | yes | The split time. |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
