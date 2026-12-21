---
title: Command
outline: [2]
---

# Command

A library class: its methods are called on the class itself.

| Method                                  | Summary                                                                             |
| --------------------------------------- | ----------------------------------------------------------------------------------- |
| [alignCommands](#alignCommands)         | Snap command times to a beat grid and quantize scalar values to a step.             |
| [applyBezier](#applyBezier)             | Re-ease command spans using a cubic-bezier control curve.                           |
| [applyEasing](#applyEasing)             | Re-ease command spans using the requested easing function.                          |
| [call](#call)                           | Dispatch a raw storyboard command helper by name.                                   |
| [createAnchor](#createAnchor)           | Build an `anchor` command from start and end anchor offsets.                        |
| [createColor](#createColor)             | Build a `color` command from start and end RGB colors.                              |
| [createColorHsb](#createColorHsb)       | Build a `colorHsb` command from start and end HSB colors.                           |
| [createCommand](#createCommand)         | Build a storyboard command of any kind from typed start and end values.             |
| [createFade](#createFade)               | Build a `fade` command from start and end opacities.                                |
| [createMove](#createMove)               | Build a `move` command from start and end positions.                                |
| [createMoveX](#createMoveX)             | Build a `moveX` command from start and end X positions.                             |
| [createMoveY](#createMoveY)             | Build a `moveY` command from start and end Y positions.                             |
| [createParameter](#createParameter)     | Build a `parameter` command (additive, flipH or flipV) over a time range.           |
| [createRotate](#createRotate)           | Build a `rotate` command from start and end rotations in radians.                   |
| [createScale](#createScale)             | Build a uniform `scale` command from start and end scales.                          |
| [createScaleVec](#createScaleVec)       | Build a `scaleVec` command from start and end per-axis scales.                      |
| [duplicateCommands](#duplicateCommands) | Clone a command set several times, shifting each copy by an offset in milliseconds. |
| [filterCommands](#filterCommands)       | Keep only commands matching the kind or time range.                                 |
| [flattenCommands](#flattenCommands)     | Collapse commands to a single constant span using the chosen flatten mode.          |
| [mapCommands](#mapCommands)             | Map scalar command values through a scale and offset transform.                     |
| [mergeCommands](#mergeCommands)         | Merge adjacent continuous commands of the same kind within a tolerance.             |
| [quantizeCommands](#quantizeCommands)   | Round command times and scalar values to the requested steps.                       |
| [randomizeCommands](#randomizeCommands) | Add seeded jitter to command endpoint values within a range.                        |
| [removeCommands](#removeCommands)       | Remove commands matching the kind or time range.                                    |
| [reverseCommands](#reverseCommands)     | Reverse command order and values in time about a span.                              |
| [scaleCommands](#scaleCommands)         | Scale command times about an anchor by a factor.                                    |
| [selectCommands](#selectCommands)       | Select commands matching a kind and/or time range without mutating the input.       |
| [setEasing](#setEasing)                 | Set the easing function on every command in the set.                                |
| [shiftCommands](#shiftCommands)         | Shift every command's start and end time by a delta in milliseconds.                |
| [splitCommands](#splitCommands)         | Split commands spanning a time into two linear pieces.                              |

## alignCommands {#alignCommands}

Snap command times to a beat grid and quantize scalar values to a step.

::: code-group

```ts [TypeScript]
const result = await Command.alignCommands(commands);
const result = await Command.alignCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.alignCommands(options);
```

```csharp [C#]
var result = Command.AlignCommands(commands);
var result = Command.AlignCommands(commands, options);
```

```java [Java]
var result = Command.alignCommands(commands);
var result = Command.alignCommands(commands, options);
```

```python [Python]
result = Command.align_commands(commands)
result = Command.align_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.AlignCommands(ctx, options.CommandAlignCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::align_commands(CommandAlignCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::align_commands(commands);
auto result = Command::align_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandAlignCommandsOptions`)

| Name                                                                                                  | Type                                                             | Required | Description                  |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------- |
| `beat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beat` (C#, Go)                           | `number` \| `null`                                               |          | The beat duration.           |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.          |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)                       | `number` \| `null`                                               |          | The alignment offset.        |
| `subdivision` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Subdivision` (C#, Go)             | `integer` \| `null`                                              |          | The alignment subdivision.   |
| `valueStep` (TypeScript, WebAssembly, Java, Python) · `ValueStep` (C#, Go) · `value_step` (Rust, C++) | `number` \| `null`                                               |          | The value quantization step. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list aligned to the beat grid and value step

## applyBezier {#applyBezier}

Re-ease command spans using a cubic-bezier control curve.

::: code-group

```ts [TypeScript]
const result = await Command.applyBezier(commands, kind, x1, y1, x2, y2);
const result = await Command.applyBezier(commands, kind, x1, y1, x2, y2, options);
```

```ts [WebAssembly]
const result = Command.applyBezier(options);
```

```csharp [C#]
var result = Command.ApplyBezier(commands, kind, x1, y1, x2, y2);
var result = Command.ApplyBezier(commands, kind, x1, y1, x2, y2, options);
```

```java [Java]
var result = Command.applyBezier(commands, kind, x1, y1, x2, y2);
var result = Command.applyBezier(commands, kind, x1, y1, x2, y2, options);
```

```python [Python]
result = Command.apply_bezier(commands, kind, x1, y1, x2, y2)
result = Command.apply_bezier(commands, kind, x1, y1, x2, y2, options)
```

```go [Go]
result, _, err := client.Command.ApplyBezier(ctx, options.CommandApplyBezierOptions{Commands: commands, Kind: kind, X1: x1, X2: x2, Y1: y1, Y2: y2})
```

```rust [Rust]
let result = Command::apply_bezier(CommandApplyBezierOptions::new(commands, kind, x1, x2, y1, y2))?;
```

```cpp [C++]
auto result = Command::apply_bezier(commands, kind, x1, y1, x2, y2);
auto result = Command::apply_bezier(commands, kind, x1, y1, x2, y2, options);
```

:::

**Parameters** (the fields of `CommandApplyBezierOptions`)

| Name                                                                                | Type                                                                   | Required | Description                        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ---------------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]       | yes      | The input commands.                |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind.                  |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)   | `integer` \| `null`                                                    |          | The sample count.                  |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go)             | `number`                                                               | yes      | The cubic-bezier x1 control point. |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go)             | `number`                                                               | yes      | The cubic-bezier x2 control point. |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go)             | `number`                                                               | yes      | The cubic-bezier y1 control point. |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go)             | `number`                                                               | yes      | The cubic-bezier y2 control point. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list re-eased with the cubic-bezier curve

## applyEasing {#applyEasing}

Re-ease command spans using the requested easing function.

::: code-group

```ts [TypeScript]
const result = await Command.applyEasing(commands, kind, easing);
const result = await Command.applyEasing(commands, kind, easing, options);
```

```ts [WebAssembly]
const result = Command.applyEasing(options);
```

```csharp [C#]
var result = Command.ApplyEasing(commands, kind, easing);
var result = Command.ApplyEasing(commands, kind, easing, options);
```

```java [Java]
var result = Command.applyEasing(commands, kind, easing);
var result = Command.applyEasing(commands, kind, easing, options);
```

```python [Python]
result = Command.apply_easing(commands, kind, easing)
result = Command.apply_easing(commands, kind, easing, options)
```

```go [Go]
result, _, err := client.Command.ApplyEasing(ctx, options.CommandApplyEasingOptions{Commands: commands, Easing: easing, Kind: kind})
```

```rust [Rust]
let result = Command::apply_easing(CommandApplyEasingOptions::new(commands, easing, kind))?;
```

```cpp [C++]
auto result = Command::apply_easing(commands, kind, easing);
auto result = Command::apply_easing(commands, kind, easing, options);
```

:::

**Parameters** (the fields of `CommandApplyEasingOptions`)

| Name                                                                                | Type                                                                   | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | -------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]       | yes      | The input commands.  |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)     | [EasingValue](/reference/sdk/models/e#EasingValue)                     | yes      | The easing function. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind.    |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)   | `integer` \| `null`                                                    |          | The sample count.    |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list re-eased across the requested spans

## call {#call}

Dispatch a raw storyboard command helper by name.

::: code-group

```ts [TypeScript]
const result = await Command.call(name);
const result = await Command.call(name, input);
```

```ts [WebAssembly]
const result = Command.call(options);
```

```csharp [C#]
var result = Command.Call(name);
var result = Command.Call(name, input);
```

```java [Java]
var result = Command.call(name);
var result = Command.call(name, input);
```

```python [Python]
result = Command.call(name)
result = Command.call(name, input)
```

```go [Go]
result, _, err := client.Command.Call(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Command::call(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Command::call(name);
auto result = Command::call(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The transformed command list

## createAnchor {#createAnchor}

Build an `anchor` command from start and end anchor offsets.

::: code-group

```ts [TypeScript]
const result = await Command.createAnchor(time, anchor);
const result = await Command.createAnchor(startTime, endTime, startAnchor, endAnchor);
const result = await Command.createAnchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```ts [WebAssembly]
const result = Command.createAnchor(options);
```

```csharp [C#]
var result = Command.CreateAnchor(time, anchor);
var result = Command.CreateAnchor(startTime, endTime, startAnchor, endAnchor);
var result = Command.CreateAnchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```java [Java]
var result = Command.createAnchor(time, anchor);
var result = Command.createAnchor(startTime, endTime, startAnchor, endAnchor);
var result = Command.createAnchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```python [Python]
result = Command.create_anchor(time, anchor)
result = Command.create_anchor(startTime, endTime, startAnchor, endAnchor)
result = Command.create_anchor(easing, startTime, endTime, startAnchor, endAnchor)
```

```go [Go]
result, _, err := client.Command.CreateAnchor(ctx, options.CommandVectorCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_anchor(CommandVectorCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_anchor(time, anchor);
auto result = Command::create_anchor(start_time, end_time, start_anchor, end_anchor);
auto result = Command::create_anchor(easing, start_time, end_time, start_anchor, end_anchor);
```

:::

**Parameters** (the fields of `CommandVectorCreateOptions`)

| Name                                                                                                  | Type                                                 | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)   |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The end field of CommandVectorCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                   |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)           | yes      | The start field of CommandVectorCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                             | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `anchor` command

## createColor {#createColor}

Build a `color` command from start and end RGB colors.

::: code-group

```ts [TypeScript]
const result = await Command.createColor(time, color);
const result = await Command.createColor(startTime, endTime, startColor, endColor);
const result = await Command.createColor(easing, startTime, endTime, startColor, endColor);
```

```ts [WebAssembly]
const result = Command.createColor(options);
```

```csharp [C#]
var result = Command.CreateColor(time, color);
var result = Command.CreateColor(startTime, endTime, startColor, endColor);
var result = Command.CreateColor(easing, startTime, endTime, startColor, endColor);
```

```java [Java]
var result = Command.createColor(time, color);
var result = Command.createColor(startTime, endTime, startColor, endColor);
var result = Command.createColor(easing, startTime, endTime, startColor, endColor);
```

```python [Python]
result = Command.create_color(time, color)
result = Command.create_color(startTime, endTime, startColor, endColor)
result = Command.create_color(easing, startTime, endTime, startColor, endColor)
```

```go [Go]
result, _, err := client.Command.CreateColor(ctx, options.CommandColorCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_color(CommandColorCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_color(time, color);
auto result = Command::create_color(start_time, end_time, start_color, end_color);
auto result = Command::create_color(easing, start_time, end_time, start_color, end_color);
```

:::

**Parameters** (the fields of `CommandColorCreateOptions`)

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | The end field of CommandColorCreateRequest.                    |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4)           | yes      | The start field of CommandColorCreateRequest.                  |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `color` command

## createColorHsb {#createColorHsb}

Build a `colorHsb` command from start and end HSB colors.

::: code-group

```ts [TypeScript]
const result = await Command.createColorHsb(time, color);
const result = await Command.createColorHsb(startTime, endTime, startColor, endColor);
const result = await Command.createColorHsb(easing, startTime, endTime, startColor, endColor);
```

```ts [WebAssembly]
const result = Command.createColorHsb(options);
```

```csharp [C#]
var result = Command.CreateColorHsb(time, color);
var result = Command.CreateColorHsb(startTime, endTime, startColor, endColor);
var result = Command.CreateColorHsb(easing, startTime, endTime, startColor, endColor);
```

```java [Java]
var result = Command.createColorHsb(time, color);
var result = Command.createColorHsb(startTime, endTime, startColor, endColor);
var result = Command.createColorHsb(easing, startTime, endTime, startColor, endColor);
```

```python [Python]
result = Command.create_color_hsb(time, color)
result = Command.create_color_hsb(startTime, endTime, startColor, endColor)
result = Command.create_color_hsb(easing, startTime, endTime, startColor, endColor)
```

```go [Go]
result, _, err := client.Command.CreateColorHsb(ctx, options.CommandColorCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_color_hsb(CommandColorCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_color_hsb(time, color);
auto result = Command::create_color_hsb(start_time, end_time, start_color, end_color);
auto result = Command::create_color_hsb(easing, start_time, end_time, start_color, end_color);
```

:::

**Parameters** (the fields of `CommandColorCreateOptions`)

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | The end field of CommandColorCreateRequest.                    |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4)           | yes      | The start field of CommandColorCreateRequest.                  |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `colorHsb` command

## createCommand {#createCommand}

Build a storyboard command of any kind from typed start and end values.

::: code-group

```ts [TypeScript]
const result = await Command.createCommand(kind, time, value);
const result = await Command.createCommand(kind, startTime, endTime, startValue, endValue);
const result = await Command.createCommand(kind, easing, startTime, endTime, startValue, endValue);
```

```ts [WebAssembly]
const result = Command.createCommand(options);
```

```csharp [C#]
var result = Command.CreateCommand(kind, time, value);
var result = Command.CreateCommand(kind, startTime, endTime, startValue, endValue);
var result = Command.CreateCommand(kind, easing, startTime, endTime, startValue, endValue);
```

```java [Java]
var result = Command.createCommand(kind, time, value);
var result = Command.createCommand(kind, startTime, endTime, startValue, endValue);
var result = Command.createCommand(kind, easing, startTime, endTime, startValue, endValue);
```

```python [Python]
result = Command.create_command(kind, time, value)
result = Command.create_command(kind, startTime, endTime, startValue, endValue)
result = Command.create_command(kind, easing, startTime, endTime, startValue, endValue)
```

```go [Go]
result, _, err := client.Command.CreateCommand(ctx, options.CommandCreateOptions{Kind: kind, Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_command(CommandCreateOptions::new(kind, start, start_time))?;
```

```cpp [C++]
auto result = Command::create_command(kind, time, value);
auto result = Command::create_command(kind, start_time, end_time, start_value, end_value);
auto result = Command::create_command(kind, easing, start_time, end_time, start_value, end_value);
```

:::

**Parameters** (the fields of `CommandCreateOptions`)

| Name                                                                                                  | Type                                                                   | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)                     |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The value at the end time; defaults to `start`.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                                     |          | The command end time in milliseconds; defaults to `startTime`. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind.                                              |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue)                   | yes      | The value at the start time.                                   |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                               | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new command

## createFade {#createFade}

Build a `fade` command from start and end opacities.

::: code-group

```ts [TypeScript]
const result = await Command.createFade(time, fade);
const result = await Command.createFade(startTime, endTime, startFade, endFade);
const result = await Command.createFade(easing, startTime, endTime, startFade, endFade);
```

```ts [WebAssembly]
const result = Command.createFade(options);
```

```csharp [C#]
var result = Command.CreateFade(time, fade);
var result = Command.CreateFade(startTime, endTime, startFade, endFade);
var result = Command.CreateFade(easing, startTime, endTime, startFade, endFade);
```

```java [Java]
var result = Command.createFade(time, fade);
var result = Command.createFade(startTime, endTime, startFade, endFade);
var result = Command.createFade(easing, startTime, endTime, startFade, endFade);
```

```python [Python]
result = Command.create_fade(time, fade)
result = Command.create_fade(startTime, endTime, startFade, endFade)
result = Command.create_fade(easing, startTime, endTime, startFade, endFade)
```

```go [Go]
result, _, err := client.Command.CreateFade(ctx, options.CommandScalarCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_fade(CommandScalarCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_fade(time, fade);
auto result = Command::create_fade(start_time, end_time, start_fade, end_fade);
auto result = Command::create_fade(easing, start_time, end_time, start_fade, end_fade);
```

:::

**Parameters** (the fields of `CommandScalarCreateOptions`)

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                 |          | The end field of CommandScalarCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                           | yes      | The start field of CommandScalarCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `fade` command

## createMove {#createMove}

Build a `move` command from start and end positions.

::: code-group

```ts [TypeScript]
const result = await Command.createMove(time, position);
const result = await Command.createMove(startTime, endTime, startPosition, endPosition);
const result = await Command.createMove(easing, startTime, endTime, startPosition, endPosition);
```

```ts [WebAssembly]
const result = Command.createMove(options);
```

```csharp [C#]
var result = Command.CreateMove(time, position);
var result = Command.CreateMove(startTime, endTime, startPosition, endPosition);
var result = Command.CreateMove(easing, startTime, endTime, startPosition, endPosition);
```

```java [Java]
var result = Command.createMove(time, position);
var result = Command.createMove(startTime, endTime, startPosition, endPosition);
var result = Command.createMove(easing, startTime, endTime, startPosition, endPosition);
```

```python [Python]
result = Command.create_move(time, position)
result = Command.create_move(startTime, endTime, startPosition, endPosition)
result = Command.create_move(easing, startTime, endTime, startPosition, endPosition)
```

```go [Go]
result, _, err := client.Command.CreateMove(ctx, options.CommandVectorCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_move(CommandVectorCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_move(time, position);
auto result = Command::create_move(start_time, end_time, start_position, end_position);
auto result = Command::create_move(easing, start_time, end_time, start_position, end_position);
```

:::

**Parameters** (the fields of `CommandVectorCreateOptions`)

| Name                                                                                                  | Type                                                 | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)   |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The end field of CommandVectorCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                   |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)           | yes      | The start field of CommandVectorCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                             | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `move` command

## createMoveX {#createMoveX}

Build a `moveX` command from start and end X positions.

::: code-group

```ts [TypeScript]
const result = await Command.createMoveX(time, x);
const result = await Command.createMoveX(startTime, endTime, startX, endX);
const result = await Command.createMoveX(easing, startTime, endTime, startX, endX);
```

```ts [WebAssembly]
const result = Command.createMoveX(options);
```

```csharp [C#]
var result = Command.CreateMoveX(time, x);
var result = Command.CreateMoveX(startTime, endTime, startX, endX);
var result = Command.CreateMoveX(easing, startTime, endTime, startX, endX);
```

```java [Java]
var result = Command.createMoveX(time, x);
var result = Command.createMoveX(startTime, endTime, startX, endX);
var result = Command.createMoveX(easing, startTime, endTime, startX, endX);
```

```python [Python]
result = Command.create_move_x(time, x)
result = Command.create_move_x(startTime, endTime, startX, endX)
result = Command.create_move_x(easing, startTime, endTime, startX, endX)
```

```go [Go]
result, _, err := client.Command.CreateMoveX(ctx, options.CommandScalarCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_move_x(CommandScalarCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_move_x(time, x);
auto result = Command::create_move_x(start_time, end_time, start_x, end_x);
auto result = Command::create_move_x(easing, start_time, end_time, start_x, end_x);
```

:::

**Parameters** (the fields of `CommandScalarCreateOptions`)

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                 |          | The end field of CommandScalarCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                           | yes      | The start field of CommandScalarCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `moveX` command

## createMoveY {#createMoveY}

Build a `moveY` command from start and end Y positions.

::: code-group

```ts [TypeScript]
const result = await Command.createMoveY(time, y);
const result = await Command.createMoveY(startTime, endTime, startY, endY);
const result = await Command.createMoveY(easing, startTime, endTime, startY, endY);
```

```ts [WebAssembly]
const result = Command.createMoveY(options);
```

```csharp [C#]
var result = Command.CreateMoveY(time, y);
var result = Command.CreateMoveY(startTime, endTime, startY, endY);
var result = Command.CreateMoveY(easing, startTime, endTime, startY, endY);
```

```java [Java]
var result = Command.createMoveY(time, y);
var result = Command.createMoveY(startTime, endTime, startY, endY);
var result = Command.createMoveY(easing, startTime, endTime, startY, endY);
```

```python [Python]
result = Command.create_move_y(time, y)
result = Command.create_move_y(startTime, endTime, startY, endY)
result = Command.create_move_y(easing, startTime, endTime, startY, endY)
```

```go [Go]
result, _, err := client.Command.CreateMoveY(ctx, options.CommandScalarCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_move_y(CommandScalarCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_move_y(time, y);
auto result = Command::create_move_y(start_time, end_time, start_y, end_y);
auto result = Command::create_move_y(easing, start_time, end_time, start_y, end_y);
```

:::

**Parameters** (the fields of `CommandScalarCreateOptions`)

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                 |          | The end field of CommandScalarCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                           | yes      | The start field of CommandScalarCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `moveY` command

## createParameter {#createParameter}

Build a `parameter` command (additive, flipH or flipV) over a time range.

::: code-group

```ts [TypeScript]
const result = await Command.createParameter(time, parameter);
const result = await Command.createParameter(startTime, endTime, parameter);
const result = await Command.createParameter(easing, startTime, endTime, parameter);
```

```ts [WebAssembly]
const result = Command.createParameter(options);
```

```csharp [C#]
var result = Command.CreateParameter(time, parameter);
var result = Command.CreateParameter(startTime, endTime, parameter);
var result = Command.CreateParameter(easing, startTime, endTime, parameter);
```

```java [Java]
var result = Command.createParameter(time, parameter);
var result = Command.createParameter(startTime, endTime, parameter);
var result = Command.createParameter(easing, startTime, endTime, parameter);
```

```python [Python]
result = Command.create_parameter(time, parameter)
result = Command.create_parameter(startTime, endTime, parameter)
result = Command.create_parameter(easing, startTime, endTime, parameter)
```

```go [Go]
result, _, err := client.Command.CreateParameter(ctx, options.CommandParameterCreateOptions{Parameter: parameter, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_parameter(CommandParameterCreateOptions::new(parameter, start_time))?;
```

```cpp [C++]
auto result = Command::create_parameter(time, parameter);
auto result = Command::create_parameter(start_time, end_time, parameter);
auto result = Command::create_parameter(easing, start_time, end_time, parameter);
```

:::

**Parameters** (the fields of `CommandParameterCreateOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                                           |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                     |          | The command end time in milliseconds; defaults to `startTime`. |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) | yes      | The parameter to apply.                                        |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new parameter command

## createRotate {#createRotate}

Build a `rotate` command from start and end rotations in radians.

::: code-group

```ts [TypeScript]
const result = await Command.createRotate(time, rotation);
const result = await Command.createRotate(startTime, endTime, startRotation, endRotation);
const result = await Command.createRotate(easing, startTime, endTime, startRotation, endRotation);
```

```ts [WebAssembly]
const result = Command.createRotate(options);
```

```csharp [C#]
var result = Command.CreateRotate(time, rotation);
var result = Command.CreateRotate(startTime, endTime, startRotation, endRotation);
var result = Command.CreateRotate(easing, startTime, endTime, startRotation, endRotation);
```

```java [Java]
var result = Command.createRotate(time, rotation);
var result = Command.createRotate(startTime, endTime, startRotation, endRotation);
var result = Command.createRotate(easing, startTime, endTime, startRotation, endRotation);
```

```python [Python]
result = Command.create_rotate(time, rotation)
result = Command.create_rotate(startTime, endTime, startRotation, endRotation)
result = Command.create_rotate(easing, startTime, endTime, startRotation, endRotation)
```

```go [Go]
result, _, err := client.Command.CreateRotate(ctx, options.CommandScalarCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_rotate(CommandScalarCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_rotate(time, rotation);
auto result = Command::create_rotate(start_time, end_time, start_rotation, end_rotation);
auto result = Command::create_rotate(easing, start_time, end_time, start_rotation, end_rotation);
```

:::

**Parameters** (the fields of `CommandScalarCreateOptions`)

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                 |          | The end field of CommandScalarCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                           | yes      | The start field of CommandScalarCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `rotate` command

## createScale {#createScale}

Build a uniform `scale` command from start and end scales.

::: code-group

```ts [TypeScript]
const result = await Command.createScale(time, scale);
const result = await Command.createScale(startTime, endTime, startScale, endScale);
const result = await Command.createScale(easing, startTime, endTime, startScale, endScale);
```

```ts [WebAssembly]
const result = Command.createScale(options);
```

```csharp [C#]
var result = Command.CreateScale(time, scale);
var result = Command.CreateScale(startTime, endTime, startScale, endScale);
var result = Command.CreateScale(easing, startTime, endTime, startScale, endScale);
```

```java [Java]
var result = Command.createScale(time, scale);
var result = Command.createScale(startTime, endTime, startScale, endScale);
var result = Command.createScale(easing, startTime, endTime, startScale, endScale);
```

```python [Python]
result = Command.create_scale(time, scale)
result = Command.create_scale(startTime, endTime, startScale, endScale)
result = Command.create_scale(easing, startTime, endTime, startScale, endScale)
```

```go [Go]
result, _, err := client.Command.CreateScale(ctx, options.CommandScalarCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_scale(CommandScalarCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_scale(time, scale);
auto result = Command::create_scale(start_time, end_time, start_scale, end_scale);
auto result = Command::create_scale(easing, start_time, end_time, start_scale, end_scale);
```

:::

**Parameters** (the fields of `CommandScalarCreateOptions`)

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                 |          | The end field of CommandScalarCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                           | yes      | The start field of CommandScalarCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `scale` command

## createScaleVec {#createScaleVec}

Build a `scaleVec` command from start and end per-axis scales.

::: code-group

```ts [TypeScript]
const result = await Command.createScaleVec(time, scale);
const result = await Command.createScaleVec(startTime, endTime, startScale, endScale);
const result = await Command.createScaleVec(easing, startTime, endTime, startScale, endScale);
```

```ts [WebAssembly]
const result = Command.createScaleVec(options);
```

```csharp [C#]
var result = Command.CreateScaleVec(time, scale);
var result = Command.CreateScaleVec(startTime, endTime, startScale, endScale);
var result = Command.CreateScaleVec(easing, startTime, endTime, startScale, endScale);
```

```java [Java]
var result = Command.createScaleVec(time, scale);
var result = Command.createScaleVec(startTime, endTime, startScale, endScale);
var result = Command.createScaleVec(easing, startTime, endTime, startScale, endScale);
```

```python [Python]
result = Command.create_scale_vec(time, scale)
result = Command.create_scale_vec(startTime, endTime, startScale, endScale)
result = Command.create_scale_vec(easing, startTime, endTime, startScale, endScale)
```

```go [Go]
result, _, err := client.Command.CreateScaleVec(ctx, options.CommandVectorCreateOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = Command::create_scale_vec(CommandVectorCreateOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = Command::create_scale_vec(time, scale);
auto result = Command::create_scale_vec(start_time, end_time, start_scale, end_scale);
auto result = Command::create_scale_vec(easing, start_time, end_time, start_scale, end_scale);
```

:::

**Parameters** (the fields of `CommandVectorCreateOptions`)

| Name                                                                                                  | Type                                                 | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)   |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The end field of CommandVectorCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                   |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)           | yes      | The start field of CommandVectorCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                             | yes      | The command start time in milliseconds.                        |

**Returns** [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand): The new `scaleVec` command

## duplicateCommands {#duplicateCommands}

Clone a command set several times, shifting each copy by an offset in milliseconds.

::: code-group

```ts [TypeScript]
const result = await Command.duplicateCommands(commands);
const result = await Command.duplicateCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.duplicateCommands(options);
```

```csharp [C#]
var result = Command.DuplicateCommands(commands);
var result = Command.DuplicateCommands(commands, options);
```

```java [Java]
var result = Command.duplicateCommands(commands);
var result = Command.duplicateCommands(commands, options);
```

```python [Python]
result = Command.duplicate_commands(commands)
result = Command.duplicate_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.DuplicateCommands(ctx, options.CommandDuplicateCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::duplicate_commands(CommandDuplicateCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::duplicate_commands(commands);
auto result = Command::duplicate_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandDuplicateCommandsOptions`)

| Name                                                                                | Type                                                             | Required | Description                  |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.          |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)       | `integer` \| `null`                                              |          | The duplication count.       |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)     | `number` \| `null`                                               |          | The duplication time offset. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list with duplicated copies appended

## filterCommands {#filterCommands}

Keep only commands matching the kind or time range.

::: code-group

```ts [TypeScript]
const result = await Command.filterCommands(commands);
const result = await Command.filterCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.filterCommands(options);
```

```csharp [C#]
var result = Command.FilterCommands(commands);
var result = Command.FilterCommands(commands, options);
```

```java [Java]
var result = Command.filterCommands(commands);
var result = Command.filterCommands(commands, options);
```

```python [Python]
result = Command.filter_commands(commands)
result = Command.filter_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.FilterCommands(ctx, options.CommandFilterCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::filter_commands(CommandFilterCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::filter_commands(commands);
auto result = Command::filter_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandFilterCommandsOptions`)

| Name                                                                                | Type                                                                             | Required | Description            |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ---------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]                 | yes      | The input commands.    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                                               |          | The range end.         |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | A command kind filter. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                                               |          | The range start.       |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list after filtering matches

## flattenCommands {#flattenCommands}

Collapse commands to a single constant span using the chosen flatten mode.

::: code-group

```ts [TypeScript]
const result = await Command.flattenCommands(commands);
const result = await Command.flattenCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.flattenCommands(options);
```

```csharp [C#]
var result = Command.FlattenCommands(commands);
var result = Command.FlattenCommands(commands, options);
```

```java [Java]
var result = Command.flattenCommands(commands);
var result = Command.flattenCommands(commands, options);
```

```python [Python]
result = Command.flatten_commands(commands)
result = Command.flatten_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.FlattenCommands(ctx, options.CommandFlattenCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::flatten_commands(CommandFlattenCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::flatten_commands(commands);
auto result = Command::flatten_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandFlattenCommandsOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ------------------------------------------ |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]                 | yes      | The input commands.                        |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | A command kind filter.                     |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)         | [FlattenMode](/reference/sdk/models/f#FlattenMode) \| `null`                     |          | The flatten mode.                          |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)       | `number` \| `null`                                                               |          | The constant value when `mode` is `value`. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The commands flattened to a constant value or mode

## mapCommands {#mapCommands}

Map scalar command values through a scale and offset transform.

::: code-group

```ts [TypeScript]
const result = await Command.mapCommands(commands);
const result = await Command.mapCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.mapCommands(options);
```

```csharp [C#]
var result = Command.MapCommands(commands);
var result = Command.MapCommands(commands, options);
```

```java [Java]
var result = Command.mapCommands(commands);
var result = Command.mapCommands(commands, options);
```

```python [Python]
result = Command.map_commands(commands)
result = Command.map_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.MapCommands(ctx, options.CommandMapCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::map_commands(CommandMapCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::map_commands(commands);
auto result = Command::map_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandMapCommandsOptions`)

| Name                                                                                                        | Type                                                             | Required | Description         |
| ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                         | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands. |
| `valueOffset` (TypeScript, WebAssembly, Java, Python) · `ValueOffset` (C#, Go) · `value_offset` (Rust, C++) | `number` \| `null`                                               |          | The value offset.   |
| `valueScale` (TypeScript, WebAssembly, Java, Python) · `ValueScale` (C#, Go) · `value_scale` (Rust, C++)    | `number` \| `null`                                               |          | The value scale.    |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list with scalar values mapped

## mergeCommands {#mergeCommands}

Merge adjacent continuous commands of the same kind within a tolerance.

::: code-group

```ts [TypeScript]
const result = await Command.mergeCommands(commands);
const result = await Command.mergeCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.mergeCommands(options);
```

```csharp [C#]
var result = Command.MergeCommands(commands);
var result = Command.MergeCommands(commands, options);
```

```java [Java]
var result = Command.mergeCommands(commands);
var result = Command.mergeCommands(commands, options);
```

```python [Python]
result = Command.merge_commands(commands)
result = Command.merge_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.MergeCommands(ctx, options.CommandMergeCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::merge_commands(CommandMergeCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::merge_commands(commands);
auto result = Command::merge_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandMergeCommandsOptions`)

| Name                                                                                  | Type                                                             | Required | Description          |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | -------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.  |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go) | `number` \| `null`                                               |          | The merge tolerance. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list with adjacent compatible commands merged

## quantizeCommands {#quantizeCommands}

Round command times and scalar values to the requested steps.

::: code-group

```ts [TypeScript]
const result = await Command.quantizeCommands(commands);
const result = await Command.quantizeCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.quantizeCommands(options);
```

```csharp [C#]
var result = Command.QuantizeCommands(commands);
var result = Command.QuantizeCommands(commands, options);
```

```java [Java]
var result = Command.quantizeCommands(commands);
var result = Command.quantizeCommands(commands, options);
```

```python [Python]
result = Command.quantize_commands(commands)
result = Command.quantize_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.QuantizeCommands(ctx, options.CommandQuantizeCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::quantize_commands(CommandQuantizeCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::quantize_commands(commands);
auto result = Command::quantize_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandQuantizeCommandsOptions`)

| Name                                                                                                  | Type                                                             | Required | Description                  |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.          |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)    | `number` \| `null`                                               |          | The time quantization step.  |
| `valueStep` (TypeScript, WebAssembly, Java, Python) · `ValueStep` (C#, Go) · `value_step` (Rust, C++) | `number` \| `null`                                               |          | The value quantization step. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list quantized in time and value

## randomizeCommands {#randomizeCommands}

Add seeded jitter to command endpoint values within a range.

::: code-group

```ts [TypeScript]
const result = await Command.randomizeCommands(commands);
const result = await Command.randomizeCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.randomizeCommands(options);
```

```csharp [C#]
var result = Command.RandomizeCommands(commands);
var result = Command.RandomizeCommands(commands, options);
```

```java [Java]
var result = Command.randomizeCommands(commands);
var result = Command.randomizeCommands(commands, options);
```

```python [Python]
result = Command.randomize_commands(commands)
result = Command.randomize_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.RandomizeCommands(ctx, options.CommandRandomizeCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::randomize_commands(CommandRandomizeCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::randomize_commands(commands);
auto result = Command::randomize_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandRandomizeCommandsOptions`)

| Name                                                                                | Type                                                             | Required | Description                           |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.                   |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)           | `number` \| `null`                                               |          | The randomization maximum.            |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)           | `number` \| `null`                                               |          | The randomization minimum.            |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)         | `integer` \| `null`                                              |          | The deterministic randomization seed. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list with seeded value jitter applied

## removeCommands {#removeCommands}

Remove commands matching the kind or time range.

::: code-group

```ts [TypeScript]
const result = await Command.removeCommands(commands);
const result = await Command.removeCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.removeCommands(options);
```

```csharp [C#]
var result = Command.RemoveCommands(commands);
var result = Command.RemoveCommands(commands, options);
```

```java [Java]
var result = Command.removeCommands(commands);
var result = Command.removeCommands(commands, options);
```

```python [Python]
result = Command.remove_commands(commands)
result = Command.remove_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.RemoveCommands(ctx, options.CommandRemoveCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::remove_commands(CommandRemoveCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::remove_commands(commands);
auto result = Command::remove_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandRemoveCommandsOptions`)

| Name                                                                                | Type                                                                             | Required | Description            |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ---------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]                 | yes      | The input commands.    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                                               |          | The range end.         |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | A command kind filter. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                                               |          | The range start.       |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list with matching commands removed

## reverseCommands {#reverseCommands}

Reverse command order and values in time about a span.

::: code-group

```ts [TypeScript]
const result = await Command.reverseCommands(commands, start, end);
```

```ts [WebAssembly]
const result = Command.reverseCommands(options);
```

```csharp [C#]
var result = Command.ReverseCommands(commands, start, end);
```

```java [Java]
var result = Command.reverseCommands(commands, start, end);
```

```python [Python]
result = Command.reverse_commands(commands, start, end)
```

```go [Go]
result, _, err := client.Command.ReverseCommands(ctx, options.CommandReverseCommandsOptions{Commands: commands, End: end, Start: start})
```

```rust [Rust]
let result = Command::reverse_commands(CommandReverseCommandsOptions::new(commands, end, start))?;
```

```cpp [C++]
auto result = Command::reverse_commands(commands, start, end);
```

:::

**Parameters** (the fields of `CommandReverseCommandsOptions`)

| Name                                                                                | Type                                                             | Required | Description         |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands. |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number`                                                         | yes      | The range end.      |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number`                                                         | yes      | The range start.    |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The reversed command list

## scaleCommands {#scaleCommands}

Scale command times about an anchor by a factor.

::: code-group

```ts [TypeScript]
const result = await Command.scaleCommands(commands, factor);
const result = await Command.scaleCommands(commands, factor, options);
```

```ts [WebAssembly]
const result = Command.scaleCommands(options);
```

```csharp [C#]
var result = Command.ScaleCommands(commands, factor);
var result = Command.ScaleCommands(commands, factor, options);
```

```java [Java]
var result = Command.scaleCommands(commands, factor);
var result = Command.scaleCommands(commands, factor, options);
```

```python [Python]
result = Command.scale_commands(commands, factor)
result = Command.scale_commands(commands, factor, options)
```

```go [Go]
result, _, err := client.Command.ScaleCommands(ctx, options.CommandScaleCommandsOptions{Commands: commands, Factor: factor})
```

```rust [Rust]
let result = Command::scale_commands(CommandScaleCommandsOptions::new(commands, factor))?;
```

```cpp [C++]
auto result = Command::scale_commands(commands, factor);
auto result = Command::scale_commands(commands, factor, options);
```

:::

**Parameters** (the fields of `CommandScaleCommandsOptions`)

| Name                                                                                | Type                                                             | Required | Description              |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)     | `number` \| `null`                                               |          | The scaling anchor time. |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.      |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go)     | `number`                                                         | yes      | The scaling factor.      |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The commands with times scaled around the anchor

## selectCommands {#selectCommands}

Select commands matching a kind and/or time range without mutating the input.

::: code-group

```ts [TypeScript]
const result = await Command.selectCommands(commands);
const result = await Command.selectCommands(commands, options);
```

```ts [WebAssembly]
const result = Command.selectCommands(options);
```

```csharp [C#]
var result = Command.SelectCommands(commands);
var result = Command.SelectCommands(commands, options);
```

```java [Java]
var result = Command.selectCommands(commands);
var result = Command.selectCommands(commands, options);
```

```python [Python]
result = Command.select_commands(commands)
result = Command.select_commands(commands, options)
```

```go [Go]
result, _, err := client.Command.SelectCommands(ctx, options.CommandSelectCommandsOptions{Commands: commands})
```

```rust [Rust]
let result = Command::select_commands(CommandSelectCommandsOptions::new(commands))?;
```

```cpp [C++]
auto result = Command::select_commands(commands);
auto result = Command::select_commands(commands, options);
```

:::

**Parameters** (the fields of `CommandSelectCommandsOptions`)

| Name                                                                                | Type                                                                             | Required | Description            |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ---------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]                 | yes      | The input commands.    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                                               |          | The range end.         |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | A command kind filter. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                                               |          | The range start.       |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The commands matching the kind and time filter

## setEasing {#setEasing}

Set the easing function on every command in the set.

::: code-group

```ts [TypeScript]
const result = await Command.setEasing(commands, easing);
```

```ts [WebAssembly]
const result = Command.setEasing(options);
```

```csharp [C#]
var result = Command.SetEasing(commands, easing);
```

```java [Java]
var result = Command.setEasing(commands, easing);
```

```python [Python]
result = Command.set_easing(commands, easing)
```

```go [Go]
result, _, err := client.Command.SetEasing(ctx, options.CommandSetEasingOptions{Commands: commands, Easing: easing})
```

```rust [Rust]
let result = Command::set_easing(CommandSetEasingOptions::new(commands, easing))?;
```

```cpp [C++]
auto result = Command::set_easing(commands, easing);
```

:::

**Parameters** (the fields of `CommandSetEasingOptions`)

| Name                                                                                | Type                                                             | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | -------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.  |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)     | [EasingValue](/reference/sdk/models/e#EasingValue)               | yes      | The easing function. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list with the easing updated

## shiftCommands {#shiftCommands}

Shift every command's start and end time by a delta in milliseconds.

::: code-group

```ts [TypeScript]
const result = await Command.shiftCommands(commands, delta);
```

```ts [WebAssembly]
const result = Command.shiftCommands(options);
```

```csharp [C#]
var result = Command.ShiftCommands(commands, delta);
```

```java [Java]
var result = Command.shiftCommands(commands, delta);
```

```python [Python]
result = Command.shift_commands(commands, delta)
```

```go [Go]
result, _, err := client.Command.ShiftCommands(ctx, options.CommandShiftCommandsOptions{Commands: commands, Delta: delta})
```

```rust [Rust]
let result = Command::shift_commands(CommandShiftCommandsOptions::new(commands, delta))?;
```

```cpp [C++]
auto result = Command::shift_commands(commands, delta);
```

:::

**Parameters** (the fields of `CommandShiftCommandsOptions`)

| Name                                                                                | Type                                                             | Required | Description         |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands. |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go)       | `number`                                                         | yes      | The shift delta.    |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The commands with start and end times shifted

## splitCommands {#splitCommands}

Split commands spanning a time into two linear pieces.

::: code-group

```ts [TypeScript]
const result = await Command.splitCommands(commands, at);
```

```ts [WebAssembly]
const result = Command.splitCommands(options);
```

```csharp [C#]
var result = Command.SplitCommands(commands, at);
```

```java [Java]
var result = Command.splitCommands(commands, at);
```

```python [Python]
result = Command.split_commands(commands, at)
```

```go [Go]
result, _, err := client.Command.SplitCommands(ctx, options.CommandSplitCommandsOptions{At: at, Commands: commands})
```

```rust [Rust]
let result = Command::split_commands(CommandSplitCommandsOptions::new(at, commands))?;
```

```cpp [C++]
auto result = Command::split_commands(commands, at);
```

:::

**Parameters** (the fields of `CommandSplitCommandsOptions`)

| Name                                                                                | Type                                                             | Required | Description         |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------- |
| `at` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `At` (C#, Go)             | `number`                                                         | yes      | The split time.     |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands. |

**Returns** [CommandListResult](/reference/sdk/models/c#CommandListResult): The command list split at the requested time
