# Command

The osbClient `Command` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `alignCommands`

Snap command times to a beat grid and quantize scalar values to a step.

```ts
alignCommands(commands: StoryboardCommand[]): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
alignCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
alignCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `applyBezier`

Re-ease command spans using a cubic-bezier control curve.

```ts
applyBezier(commands: StoryboardCommand[]): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
applyBezier(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
applyBezier(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `applyEasing`

Re-ease command spans using the requested easing function.

```ts
applyEasing(commands: StoryboardCommand[]): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
applyEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
applyEasing(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `call`

Dispatch a raw storyboard command helper by name.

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

### `duplicateCommands`

Clone a command set several times, shifting each copy by an offset in milliseconds.

```ts
duplicateCommands(commands: StoryboardCommand[]): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
duplicateCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
duplicateCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `filterCommands`

Keep only commands matching the kind or time range.

```ts
filterCommands(commands: StoryboardCommand[]): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
filterCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
filterCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `flattenCommands`

Collapse commands to a single constant span using the chosen flatten mode.

```ts
flattenCommands(commands: StoryboardCommand[]): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
flattenCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
flattenCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `mapCommands`

Map scalar command values through a scale and offset transform.

```ts
mapCommands(commands: StoryboardCommand[]): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
mapCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
mapCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `mergeCommands`

Merge adjacent continuous commands of the same kind within a tolerance.

```ts
mergeCommands(commands: StoryboardCommand[]): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
mergeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
mergeCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `quantizeCommands`

Round command times and scalar values to the requested steps.

```ts
quantizeCommands(commands: StoryboardCommand[]): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
quantizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
quantizeCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `randomizeCommands`

Add seeded jitter to command endpoint values within a range.

```ts
randomizeCommands(commands: StoryboardCommand[]): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
randomizeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
randomizeCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `removeCommands`

Remove commands matching the kind or time range.

```ts
removeCommands(commands: StoryboardCommand[]): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
removeCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
removeCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `reverseCommands`

Reverse command order and values in time about a span.

```ts
reverseCommands(commands: StoryboardCommand[]): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
reverseCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
reverseCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `scaleCommands`

Scale command times about an anchor by a factor.

```ts
scaleCommands(commands: StoryboardCommand[]): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
scaleCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
scaleCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `selectCommands`

Select commands matching a kind and/or time range without mutating the input.

```ts
selectCommands(commands: StoryboardCommand[]): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
selectCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
selectCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `setEasing`

Set the easing function on every command in the set.

```ts
setEasing(commands: StoryboardCommand[]): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
setEasing(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
setEasing(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `shiftCommands`

Shift every command's start and end time by a delta in milliseconds.

```ts
shiftCommands(commands: StoryboardCommand[]): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
shiftCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
shiftCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |

### `splitCommands`

Split commands spanning a time into two linear pieces.

```ts
splitCommands(commands: StoryboardCommand[]): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null): unknown
splitCommands(commands: StoryboardCommand[], anchor: number | null, at: number | null, beat: number | null, count: number | null, delta: number | null, easing: Easing | null, end: number | null, factor: number | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, mode: string | null, offset: number | null, samples: number | null, seed: number | null, start: number | null, subdivision: number | null, timeStep: number | null, tolerance: number | null, valueOffset: number | null, valueScale: number | null, valueStep: number | null, x1: number | null, x2: number | null, y1: number | null, y2: number | null): unknown
splitCommands(options: CommandHelperOptions): unknown
```

**Options — `CommandHelperOptions`**

A 2D command helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commands` | `StoryboardCommand[]` | yes | The input commands. |
| `anchor` | `number | null` | no | The scaling anchor time. |
| `at` | `number | null` | no | The split time. |
| `beat` | `number | null` | no | The alignment beat duration. |
| `count` | `number | null` | no | The duplication count. |
| `delta` | `number | null` | no | The shift delta. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `end` | `number | null` | no | The range end time. |
| `factor` | `number | null` | no | The scaling factor. |
| `kind` | `StoryboardCommandKind | null` | no | The `kind` value. |
| `max` | `number | null` | no | The randomization maximum. |
| `min` | `number | null` | no | The randomization minimum. |
| `mode` | `string | null` | no | The flatten mode. |
| `offset` | `number | null` | no | The duplication time offset. |
| `samples` | `number | null` | no | The easing sample count. |
| `seed` | `number | null` | no | The randomization seed. |
| `start` | `number | null` | no | The range start time. |
| `subdivision` | `number | null` | no | The alignment subdivision. |
| `timeStep` | `number | null` | no | The quantize time step. |
| `tolerance` | `number | null` | no | The merge tolerance. |
| `valueOffset` | `number | null` | no | The value offset for mapCommands. |
| `valueScale` | `number | null` | no | The value scale for mapCommands. |
| `valueStep` | `number | null` | no | The alignment/quantize value step. |
| `x1` | `number | null` | no | The cubic-bezier x1 control point. |
| `x2` | `number | null` | no | The cubic-bezier x2 control point. |
| `y1` | `number | null` | no | The cubic-bezier y1 control point. |
| `y2` | `number | null` | no | The cubic-bezier y2 control point. |
