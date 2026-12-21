---
title: Sprite
outline: [2]
---

# Sprite

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                                  | Summary                                                                                                                                                                                                                                                                             |
| --------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [additiveEasingAt](#additiveEasingAt)   | Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.                                                                                                                                                                                 |
| [anchorEasingAt](#anchorEasingAt)       | Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.                                                                                                                                                                                   |
| [clearAllCommands](#clearAllCommands)   | Remove all commands from the sprite and report whether any were cleared.                                                                                                                                                                                                            |
| [clearCommands](#clearCommands)         | Clear sprite commands matching a kind, time range or selector.                                                                                                                                                                                                                      |
| [colorEasingAt](#colorEasingAt)         | Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.                                                                                                                                                                                    |
| [colorHsbEasingAt](#colorHsbEasingAt)   | Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.                                                                                                                                                                                 |
| [command](#command)                     | Append a typed sprite command such as move, scale, fade or parameter.                                                                                                                                                                                                               |
| [commands](#commands)                   | Return the sprite's top-level commands, loop groups and trigger groups.                                                                                                                                                                                                             |
| [commandStats](#commandStats)           | Return command counts, costs, bounds and diagnostics for the sprite.                                                                                                                                                                                                                |
| [configure](#configure)                 | Set the sprite's static configuration (name, export flags and After Effects-style in/out points) and return its information. Output clips the commands to the in/out points like a texture switch: commands crossing a point are split there and the state at the in point is held. |
| [endGroup](#endGroup)                   | Close the most recent loop or trigger command group on the sprite.                                                                                                                                                                                                                  |
| [fadeEasingAt](#fadeEasingAt)           | Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.                                                                                                                                                                                     |
| [flipHEasingAt](#flipHEasingAt)         | Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.                                                                                                                                                                                    |
| [flipVEasingAt](#flipVEasingAt)         | Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.                                                                                                                                                                                    |
| [info](#info)                           | Return the sprite's identifier, texture, origin and initial state.                                                                                                                                                                                                                  |
| [inScreenBounds](#inScreenBounds)       | Check whether the sprite's sampled bounds intersect the screen at a time.                                                                                                                                                                                                           |
| [isActive](#isActive)                   | Return whether any sprite command is active at the requested time.                                                                                                                                                                                                                  |
| [moveEasingAt](#moveEasingAt)           | Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.                                                                                                                                                                                     |
| [moveXEasingAt](#moveXEasingAt)         | Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.                                                                                                                                                                                    |
| [moveYEasingAt](#moveYEasingAt)         | Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.                                                                                                                                                                                    |
| [parameterEasingAt](#parameterEasingAt) | Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.                                                                                                                                                                                |
| [rotateEasingAt](#rotateEasingAt)       | Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.                                                                                                                                                                                   |
| [scaleEasingAt](#scaleEasingAt)         | Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.                                                                                                                                                                                    |
| [scaleVecEasingAt](#scaleVecEasingAt)   | Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.                                                                                                                                                                                 |
| [setExclude](#setExclude)               | Set whether the sprite is excluded from storyboard output.                                                                                                                                                                                                                          |
| [setInitialState](#setInitialState)     | Update the sprite's initial texture, origin, position, transform or flags.                                                                                                                                                                                                          |
| [setName](#setName)                     | Set the sprite's display name.                                                                                                                                                                                                                                                      |
| [startLoopGroup](#startLoopGroup)       | Start a loop command group on the sprite with a count and start time.                                                                                                                                                                                                               |
| [startTriggerGroup](#startTriggerGroup) | Start a trigger command group on the sprite with a name, time span and group id.                                                                                                                                                                                                    |
| [stateAt](#stateAt)                     | Sample the sprite's position, scale, rotation, opacity, color and flags at a time.                                                                                                                                                                                                  |
| [switchTexture](#switchTexture)         | Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).                                                                            |
| [timeRange](#timeRange)                 | Return the sprite's effective command time span.                                                                                                                                                                                                                                    |
| [writeOsb](#writeOsb)                   | Write the sprite as .osb text using optional writer settings.                                                                                                                                                                                                                       |

## additiveEasingAt {#additiveEasingAt}

Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.additiveEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.additiveEasingAt(options);
```

```csharp [C#]
var result = sprite.AdditiveEasingAt(time);
```

```java [Java]
var result = sprite.additiveEasingAt(time);
```

```python [Python]
result = sprite.additive_easing_at(time)
```

```go [Go]
result, _, err := sprite.AdditiveEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.additive_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.additive_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## anchorEasingAt {#anchorEasingAt}

Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.anchorEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.anchorEasingAt(options);
```

```csharp [C#]
var result = sprite.AnchorEasingAt(time);
```

```java [Java]
var result = sprite.anchorEasingAt(time);
```

```python [Python]
result = sprite.anchor_easing_at(time)
```

```go [Go]
result, _, err := sprite.AnchorEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.anchor_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.anchor_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## clearAllCommands {#clearAllCommands}

Remove all commands from the sprite and report whether any were cleared.

::: code-group

```ts [TypeScript]
const result = await sprite.clearAllCommands();
const result = await sprite.clearAllCommands(cleanCut);
const result = await sprite.clearAllCommands(cleanCut, options);
```

```ts [WebAssembly]
const result = sprite.clearAllCommands(options);
```

```csharp [C#]
var result = sprite.ClearAllCommands();
var result = sprite.ClearAllCommands(cleanCut);
var result = sprite.ClearAllCommands(cleanCut, options);
```

```java [Java]
var result = sprite.clearAllCommands();
var result = sprite.clearAllCommands(cleanCut);
var result = sprite.clearAllCommands(cleanCut, options);
```

```python [Python]
result = sprite.clear_all_commands()
result = sprite.clear_all_commands(cleanCut)
result = sprite.clear_all_commands(cleanCut, options)
```

```go [Go]
result, _, err := sprite.ClearAllCommands(ctx, options.SpriteClearOptions{})
```

```rust [Rust]
let result = sprite.clear_all_commands(SpriteClearOptions::default())?;
```

```cpp [C++]
auto result = sprite.clear_all_commands();
auto result = sprite.clear_all_commands(clean_cut);
auto result = sprite.clear_all_commands(clean_cut, options);
```

:::

**Parameters** (the fields of `SpriteClearOptions`)

| Name                                                                                               | Type                | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null` |          | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`  |          | The range start in milliseconds (unbounded when omitted).               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`           | yes      | The layer handle.                                                       |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                    | `integer`           | yes      | The sprite handle.                                                      |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`  |          | The range end in milliseconds (unbounded when omitted).                 |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether any commands were cleared

## clearCommands {#clearCommands}

Clear sprite commands matching a kind, time range or selector.

::: code-group

```ts [TypeScript]
const result = await sprite.clearCommands(kind);
const result = await sprite.clearCommands(kind, options);
```

```ts [WebAssembly]
const result = sprite.clearCommands(options);
```

```csharp [C#]
var result = sprite.ClearCommands(kind);
var result = sprite.ClearCommands(kind, options);
```

```java [Java]
var result = sprite.clearCommands(kind);
var result = sprite.clearCommands(kind, options);
```

```python [Python]
result = sprite.clear_commands(kind)
result = sprite.clear_commands(kind, options)
```

```go [Go]
result, _, err := sprite.ClearCommands(ctx, options.SpriteClearCommandsOptions{Kind: kind})
```

```rust [Rust]
let result = sprite.clear_commands(SpriteClearCommandsOptions::new(kind))?;
```

```cpp [C++]
auto result = sprite.clear_commands(kind);
auto result = sprite.clear_commands(kind, options);
```

:::

**Parameters** (the fields of `SpriteClearCommandsOptions`)

| Name                                                                                               | Type                                                                   | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                    |          | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                     |          | The range start in milliseconds (unbounded when omitted).               |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind to clear.                                              |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                                              | yes      | The layer handle.                                                       |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                    | `integer`                                                              | yes      | The sprite handle.                                                      |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                     |          | The range end in milliseconds (unbounded when omitted).                 |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether any commands were cleared

## colorEasingAt {#colorEasingAt}

Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.colorEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.colorEasingAt(options);
```

```csharp [C#]
var result = sprite.ColorEasingAt(time);
```

```java [Java]
var result = sprite.colorEasingAt(time);
```

```python [Python]
result = sprite.color_easing_at(time)
```

```go [Go]
result, _, err := sprite.ColorEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.color_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.color_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## colorHsbEasingAt {#colorHsbEasingAt}

Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.colorHsbEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.colorHsbEasingAt(options);
```

```csharp [C#]
var result = sprite.ColorHsbEasingAt(time);
```

```java [Java]
var result = sprite.colorHsbEasingAt(time);
```

```python [Python]
result = sprite.color_hsb_easing_at(time)
```

```go [Go]
result, _, err := sprite.ColorHsbEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.color_hsb_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.color_hsb_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## command {#command}

Append a typed sprite command such as move, scale, fade or parameter.

::: code-group

```ts [TypeScript]
const result = await sprite.command(kind, time, value);
const result = await sprite.command(kind, startTime, endTime, startValue, endValue);
const result = await sprite.command(kind, easing, startTime, endTime, startValue, endValue);
const result = await sprite.command(
  kind,
  easing,
  startTime,
  endTime,
  startValue,
  endValue,
  options
);
```

```ts [WebAssembly]
const result = sprite.command(options);
```

```csharp [C#]
var result = sprite.Command(kind, time, value);
var result = sprite.Command(kind, startTime, endTime, startValue, endValue);
var result = sprite.Command(kind, easing, startTime, endTime, startValue, endValue);
var result = sprite.Command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```java [Java]
var result = sprite.command(kind, time, value);
var result = sprite.command(kind, startTime, endTime, startValue, endValue);
var result = sprite.command(kind, easing, startTime, endTime, startValue, endValue);
var result = sprite.command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```python [Python]
result = sprite.command(kind, time, value)
result = sprite.command(kind, startTime, endTime, startValue, endValue)
result = sprite.command(kind, easing, startTime, endTime, startValue, endValue)
result = sprite.command(kind, easing, startTime, endTime, startValue, endValue, options)
```

```go [Go]
result, _, err := sprite.Command(ctx, options.CommandOptions{EndTime: endTime, Kind: kind, StartTime: startTime})
```

```rust [Rust]
let result = sprite.command(CommandOptions::new(end_time, kind, start_time))?;
```

```cpp [C++]
auto result = sprite.command(kind, time, value);
auto result = sprite.command(kind, start_time, end_time, start_value, end_value);
auto result = sprite.command(kind, easing, start_time, end_time, start_value, end_value);
auto result = sprite.command(kind, easing, start_time, end_time, start_value, end_value, options);
```

:::

**Parameters** (the fields of `CommandOptions`)

| Name                                                                                                  | Type                                                             | Required | Description                                                |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)               |          | The easing function or custom cubic-bezier curve.          |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`   |          | The typed end value (scalar, point, color or parameter).   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         | yes      | The command end time in milliseconds.                      |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [CommandRequestKind](/reference/sdk/models/c#CommandRequestKind) | yes      | The command kind.                                          |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer`                                                        | yes      | The layer handle.                                          |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null` |          | The parameter kind for a `parameter` command.              |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                       | `integer`                                                        | yes      | The sprite handle.                                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`   |          | The typed start value (scalar, point, color or parameter). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The command start time in milliseconds.                    |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The command was appended to the sprite

## commands {#commands}

Return the sprite's top-level commands, loop groups and trigger groups.

::: code-group

```ts [TypeScript]
const result = await sprite.commands();
```

```ts [WebAssembly]
const result = sprite.commands();
```

```csharp [C#]
var result = sprite.Commands();
```

```java [Java]
var result = sprite.commands();
```

```python [Python]
result = sprite.commands()
```

```go [Go]
result, _, err := sprite.Commands(ctx)
```

```rust [Rust]
let result = sprite.commands()?;
```

```cpp [C++]
auto result = sprite.commands();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [SpriteCommandsResult](/reference/sdk/models/s#SpriteCommandsResult): The sprite's commands, loops and triggers

## commandStats {#commandStats}

Return command counts, costs, bounds and diagnostics for the sprite.

::: code-group

```ts [TypeScript]
const result = await sprite.commandStats();
```

```ts [WebAssembly]
const result = sprite.commandStats();
```

```csharp [C#]
var result = sprite.CommandStats();
```

```java [Java]
var result = sprite.commandStats();
```

```python [Python]
result = sprite.command_stats()
```

```go [Go]
result, _, err := sprite.CommandStats(ctx)
```

```rust [Rust]
let result = sprite.command_stats()?;
```

```cpp [C++]
auto result = sprite.command_stats();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [SpriteCommandStats](/reference/sdk/models/s#SpriteCommandStats): The sprite's command counts, costs, bounds and diagnostics

## configure {#configure}

Set the sprite's static configuration (name, export flags and After Effects-style in/out points) and return its information. Output clips the commands to the in/out points like a texture switch: commands crossing a point are split there and the state at the in point is held.

::: code-group

```ts [TypeScript]
const result = await sprite.configure();
```

```ts [WebAssembly]
const result = sprite.configure();
```

```csharp [C#]
var result = sprite.Configure();
```

```java [Java]
var result = sprite.configure();
```

```python [Python]
result = sprite.configure()
```

```go [Go]
result, _, err := sprite.Configure(ctx)
```

```rust [Rust]
let result = sprite.configure()?;
```

```cpp [C++]
auto result = sprite.configure();
```

:::

**Parameters**

| Name                                                                                                                                       | Type                                                         | Required | Description                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them). Either point of a pair may be left open: it then runs to the first or last command. Pairs are resolved into ordered, merged timespans. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                           |          | The command split threshold for `.osb` export.                                                                                                                                                                                                 |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                          |          | Whether the sprite is excluded from output.                                                                                                                                                                                                    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | `integer`                                                    | yes      | The layer handle.                                                                                                                                                                                                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                           |          | The sprite's name.                                                                                                                                                                                                                             |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                                            | `integer`                                                    | yes      | The sprite handle.                                                                                                                                                                                                                             |

**Returns** [SpriteInfo](/reference/sdk/models/s#SpriteInfo): The configured sprite information

## endGroup {#endGroup}

Close the most recent loop or trigger command group on the sprite.

::: code-group

```ts [TypeScript]
const result = await sprite.endGroup();
```

```ts [WebAssembly]
const result = sprite.endGroup();
```

```csharp [C#]
var result = sprite.EndGroup();
```

```java [Java]
var result = sprite.endGroup();
```

```python [Python]
result = sprite.end_group()
```

```go [Go]
result, _, err := sprite.EndGroup(ctx)
```

```rust [Rust]
let result = sprite.end_group()?;
```

```cpp [C++]
auto result = sprite.end_group();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The active loop or trigger group was closed

## fadeEasingAt {#fadeEasingAt}

Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.fadeEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.fadeEasingAt(options);
```

```csharp [C#]
var result = sprite.FadeEasingAt(time);
```

```java [Java]
var result = sprite.fadeEasingAt(time);
```

```python [Python]
result = sprite.fade_easing_at(time)
```

```go [Go]
result, _, err := sprite.FadeEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.fade_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.fade_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## flipHEasingAt {#flipHEasingAt}

Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.flipHEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.flipHEasingAt(options);
```

```csharp [C#]
var result = sprite.FlipHEasingAt(time);
```

```java [Java]
var result = sprite.flipHEasingAt(time);
```

```python [Python]
result = sprite.flip_h_easing_at(time)
```

```go [Go]
result, _, err := sprite.FlipHEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.flip_h_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.flip_h_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## flipVEasingAt {#flipVEasingAt}

Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.flipVEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.flipVEasingAt(options);
```

```csharp [C#]
var result = sprite.FlipVEasingAt(time);
```

```java [Java]
var result = sprite.flipVEasingAt(time);
```

```python [Python]
result = sprite.flip_v_easing_at(time)
```

```go [Go]
result, _, err := sprite.FlipVEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.flip_v_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.flip_v_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## info {#info}

Return the sprite's identifier, texture, origin and initial state.

::: code-group

```ts [TypeScript]
const result = await sprite.info();
```

```ts [WebAssembly]
const result = sprite.info();
```

```csharp [C#]
var result = sprite.Info();
```

```java [Java]
var result = sprite.info();
```

```python [Python]
result = sprite.info()
```

```go [Go]
result, _, err := sprite.Info(ctx)
```

```rust [Rust]
let result = sprite.info()?;
```

```cpp [C++]
auto result = sprite.info();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [SpriteInfo](/reference/sdk/models/s#SpriteInfo): The sprite's initial state

## inScreenBounds {#inScreenBounds}

Check whether the sprite's sampled bounds intersect the screen at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.inScreenBounds(time, size);
const result = await sprite.inScreenBounds(time, size, options);
```

```ts [WebAssembly]
const result = sprite.inScreenBounds(options);
```

```csharp [C#]
var result = sprite.InScreenBounds(time, size);
var result = sprite.InScreenBounds(time, size, options);
```

```java [Java]
var result = sprite.inScreenBounds(time, size);
var result = sprite.inScreenBounds(time, size, options);
```

```python [Python]
result = sprite.in_screen_bounds(time, size)
result = sprite.in_screen_bounds(time, size, options)
```

```go [Go]
result, _, err := sprite.InScreenBounds(ctx, options.SpriteBoundsOptions{Size: size, Time: time})
```

```rust [Rust]
let result = sprite.in_screen_bounds(SpriteBoundsOptions::new(size, time))?;
```

```cpp [C++]
auto result = sprite.in_screen_bounds(time, size);
auto result = sprite.in_screen_bounds(time, size, options);
```

:::

**Parameters** (the fields of `SpriteBoundsOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `bounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bounds` (C#, Go)                                | [Box2](/reference/sdk/models/b#Box2) \| `null`       |          | A custom storyboard bounds rectangle (defaults to the widescreen area). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                  | `integer`                                            | yes      | The layer handle.                                                       |
| `originOffset` (TypeScript, WebAssembly, Java, Python) · `OriginOffset` (C#, Go) · `origin_offset` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | An additional origin offset in texture pixels.                          |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | [Vector2](/reference/sdk/models/v#Vector2)           | yes      | The sprite's bitmap size in pixels.                                     |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                | `integer`                                            | yes      | The sprite handle.                                                      |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number`                                             | yes      | The sample time in milliseconds.                                        |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the sprite's sampled bounds intersect the screen

## isActive {#isActive}

Return whether any sprite command is active at the requested time.

::: code-group

```ts [TypeScript]
const result = await sprite.isActive(time);
```

```ts [WebAssembly]
const result = sprite.isActive(options);
```

```csharp [C#]
var result = sprite.IsActive(time);
```

```java [Java]
var result = sprite.isActive(time);
```

```python [Python]
result = sprite.is_active(time)
```

```go [Go]
result, _, err := sprite.IsActive(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.is_active(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.is_active(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether any command is active at the time

## moveEasingAt {#moveEasingAt}

Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.moveEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.moveEasingAt(options);
```

```csharp [C#]
var result = sprite.MoveEasingAt(time);
```

```java [Java]
var result = sprite.moveEasingAt(time);
```

```python [Python]
result = sprite.move_easing_at(time)
```

```go [Go]
result, _, err := sprite.MoveEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.move_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.move_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## moveXEasingAt {#moveXEasingAt}

Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.moveXEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.moveXEasingAt(options);
```

```csharp [C#]
var result = sprite.MoveXEasingAt(time);
```

```java [Java]
var result = sprite.moveXEasingAt(time);
```

```python [Python]
result = sprite.move_x_easing_at(time)
```

```go [Go]
result, _, err := sprite.MoveXEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.move_x_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.move_x_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## moveYEasingAt {#moveYEasingAt}

Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.moveYEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.moveYEasingAt(options);
```

```csharp [C#]
var result = sprite.MoveYEasingAt(time);
```

```java [Java]
var result = sprite.moveYEasingAt(time);
```

```python [Python]
result = sprite.move_y_easing_at(time)
```

```go [Go]
result, _, err := sprite.MoveYEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.move_y_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.move_y_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## parameterEasingAt {#parameterEasingAt}

Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.parameterEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.parameterEasingAt(options);
```

```csharp [C#]
var result = sprite.ParameterEasingAt(time);
```

```java [Java]
var result = sprite.parameterEasingAt(time);
```

```python [Python]
result = sprite.parameter_easing_at(time)
```

```go [Go]
result, _, err := sprite.ParameterEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.parameter_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.parameter_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## rotateEasingAt {#rotateEasingAt}

Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.rotateEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.rotateEasingAt(options);
```

```csharp [C#]
var result = sprite.RotateEasingAt(time);
```

```java [Java]
var result = sprite.rotateEasingAt(time);
```

```python [Python]
result = sprite.rotate_easing_at(time)
```

```go [Go]
result, _, err := sprite.RotateEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.rotate_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.rotate_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## scaleEasingAt {#scaleEasingAt}

Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.scaleEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.scaleEasingAt(options);
```

```csharp [C#]
var result = sprite.ScaleEasingAt(time);
```

```java [Java]
var result = sprite.scaleEasingAt(time);
```

```python [Python]
result = sprite.scale_easing_at(time)
```

```go [Go]
result, _, err := sprite.ScaleEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.scale_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.scale_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## scaleVecEasingAt {#scaleVecEasingAt}

Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.scaleVecEasingAt(time);
```

```ts [WebAssembly]
const result = sprite.scaleVecEasingAt(options);
```

```csharp [C#]
var result = sprite.ScaleVecEasingAt(time);
```

```java [Java]
var result = sprite.scaleVecEasingAt(time);
```

```python [Python]
result = sprite.scale_vec_easing_at(time)
```

```go [Go]
result, _, err := sprite.ScaleVecEasingAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.scale_vec_easing_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.scale_vec_easing_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The eased normalized progress at the requested time

## setExclude {#setExclude}

Set whether the sprite is excluded from storyboard output.

::: code-group

```ts [TypeScript]
const result = await sprite.setExclude(exclude);
```

```ts [WebAssembly]
const result = sprite.setExclude(options);
```

```csharp [C#]
var result = sprite.SetExclude(exclude);
```

```java [Java]
var result = sprite.setExclude(exclude);
```

```python [Python]
result = sprite.set_exclude(exclude)
```

```go [Go]
result, _, err := sprite.SetExclude(ctx, options.SpriteExcludeOptions{Exclude: exclude})
```

```rust [Rust]
let result = sprite.set_exclude(SpriteExcludeOptions::new(exclude))?;
```

```cpp [C++]
auto result = sprite.set_exclude(exclude);
```

:::

**Parameters** (the fields of `SpriteExcludeOptions`)

| Name                                                                              | Type      | Required | Description                                 |
| --------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean` | yes      | Whether the sprite is excluded from output. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | `integer` | yes      | The layer handle.                           |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)   | `integer` | yes      | The sprite handle.                          |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The sprite excluded flag was updated

## setInitialState {#setInitialState}

Update the sprite's initial texture, origin, position, transform or flags.

::: code-group

```ts [TypeScript]
const result = await sprite.setInitialState();
const result = await sprite.setInitialState(additive);
const result = await sprite.setInitialState(additive, options);
```

```ts [WebAssembly]
const result = sprite.setInitialState(options);
```

```csharp [C#]
var result = sprite.SetInitialState();
var result = sprite.SetInitialState(additive);
var result = sprite.SetInitialState(additive, options);
```

```java [Java]
var result = sprite.setInitialState();
var result = sprite.setInitialState(additive);
var result = sprite.setInitialState(additive, options);
```

```python [Python]
result = sprite.set_initial_state()
result = sprite.set_initial_state(additive)
result = sprite.set_initial_state(additive, options)
```

```go [Go]
result, _, err := sprite.SetInitialState(ctx, options.SpriteInitialStateOptions{})
```

```rust [Rust]
let result = sprite.set_initial_state(SpriteInitialStateOptions::default())?;
```

```cpp [C++]
auto result = sprite.set_initial_state();
auto result = sprite.set_initial_state(additive);
auto result = sprite.set_initial_state(additive, options);
```

:::

**Parameters** (the fields of `SpriteInitialStateOptions`)

| Name                                                                                                                                       | Type                                                     | Required | Description                           |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean` \| `null`                                      |          | The new initial additive flag.        |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4) \| `null`       |          | The new initial color.                |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                       |          | The new command split threshold.      |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                      |          | The new excluded flag.                |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++)                                                  | `boolean` \| `null`                                      |          | The new initial horizontal-flip flag. |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++)                                                  | `boolean` \| `null`                                      |          | The new initial vertical-flip flag.   |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | `integer`                                                | yes      | The layer handle.                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                       |          | The new sprite name.                  |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number` \| `null`                                       |          | The new initial opacity in `0..=1`.   |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The new anchor origin.                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null`     |          | The new initial position.             |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | `number` \| `null`                                       |          | The new initial rotation in radians.  |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector2](/reference/sdk/models/v#Vector2) \| `null`     |          | The new initial scale.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                                            | `integer`                                                | yes      | The sprite handle.                    |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                       |          | The new texture path.                 |

**Returns** [SpriteInfo](/reference/sdk/models/s#SpriteInfo): The updated sprite state

## setName {#setName}

Set the sprite's display name.

::: code-group

```ts [TypeScript]
const result = await sprite.setName(name);
```

```ts [WebAssembly]
const result = sprite.setName(options);
```

```csharp [C#]
var result = sprite.SetName(name);
```

```java [Java]
var result = sprite.setName(name);
```

```python [Python]
result = sprite.set_name(name)
```

```go [Go]
result, _, err := sprite.SetName(ctx, options.SpriteNameOptions{Name: name})
```

```rust [Rust]
let result = sprite.set_name(SpriteNameOptions::new(name))?;
```

```cpp [C++]
auto result = sprite.set_name(name);
```

:::

**Parameters** (the fields of `SpriteNameOptions`)

| Name                                                                            | Type      | Required | Description          |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)     | `string`  | yes      | The new sprite name. |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.   |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The sprite display name was updated

## startLoopGroup {#startLoopGroup}

Start a loop command group on the sprite with a count and start time.

::: code-group

```ts [TypeScript]
const result = await sprite.startLoopGroup(startTime, count);
```

```ts [WebAssembly]
const result = sprite.startLoopGroup(options);
```

```csharp [C#]
var result = sprite.StartLoopGroup(startTime, count);
```

```java [Java]
var result = sprite.startLoopGroup(startTime, count);
```

```python [Python]
result = sprite.start_loop_group(startTime, count)
```

```go [Go]
result, _, err := sprite.StartLoopGroup(ctx, options.StartLoopGroupOptions{Count: count, StartTime: startTime})
```

```rust [Rust]
let result = sprite.start_loop_group(StartLoopGroupOptions::new(count, start_time))?;
```

```cpp [C++]
auto result = sprite.start_loop_group(start_time, count);
```

:::

**Parameters** (the fields of `StartLoopGroupOptions`)

| Name                                                                                                  | Type      | Required | Description                          |
| ----------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------ |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `number`  | yes      | The number of iterations.            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer` | yes      | The layer handle.                    |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                       | `integer` | yes      | The sprite handle.                   |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`  | yes      | The loop start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The loop group was started on the sprite

## startTriggerGroup {#startTriggerGroup}

Start a trigger command group on the sprite with a name, time span and group id.

::: code-group

```ts [TypeScript]
const result = await sprite.startTriggerGroup(name, startTime, endTime, group);
```

```ts [WebAssembly]
const result = sprite.startTriggerGroup(options);
```

```csharp [C#]
var result = sprite.StartTriggerGroup(name, startTime, endTime, group);
```

```java [Java]
var result = sprite.startTriggerGroup(name, startTime, endTime, group);
```

```python [Python]
result = sprite.start_trigger_group(name, startTime, endTime, group)
```

```go [Go]
result, _, err := sprite.StartTriggerGroup(ctx, options.StartTriggerGroupOptions{EndTime: endTime, Group: group, Name: name, StartTime: startTime})
```

```rust [Rust]
let result = sprite.start_trigger_group(StartTriggerGroupOptions::new(end_time, group, name, start_time))?;
```

```cpp [C++]
auto result = sprite.start_trigger_group(name, start_time, end_time, group);
```

:::

**Parameters** (the fields of `StartTriggerGroupOptions`)

| Name                                                                                                  | Type      | Required | Description                              |
| ----------------------------------------------------------------------------------------------------- | --------- | -------- | ---------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`  | yes      | The trigger end time in milliseconds.    |
| `group` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Group` (C#, Go)                         | `integer` | yes      | The trigger group index.                 |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer` | yes      | The layer handle.                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string`  | yes      | The trigger name (matches a hit object). |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                       | `integer` | yes      | The sprite handle.                       |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`  | yes      | The trigger start time in milliseconds.  |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The trigger group was started on the sprite

## stateAt {#stateAt}

Sample the sprite's position, scale, rotation, opacity, color and flags at a time.

::: code-group

```ts [TypeScript]
const result = await sprite.stateAt(time);
```

```ts [WebAssembly]
const result = sprite.stateAt(options);
```

```csharp [C#]
var result = sprite.StateAt(time);
```

```java [Java]
var result = sprite.stateAt(time);
```

```python [Python]
result = sprite.state_at(time)
```

```go [Go]
result, _, err := sprite.StateAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite.state_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite.state_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [SpriteState](/reference/sdk/models/s#SpriteState): The sampled sprite state

## switchTexture {#switchTexture}

Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).

::: code-group

```ts [TypeScript]
const result = await sprite.switchTexture(time, texturePath);
const result = await sprite.switchTexture(time, texturePath, overlap);
```

```ts [WebAssembly]
const result = sprite.switchTexture(options);
```

```csharp [C#]
var result = sprite.SwitchTexture(time, texturePath);
var result = sprite.SwitchTexture(time, texturePath, overlap);
```

```java [Java]
var result = sprite.switchTexture(time, texturePath);
var result = sprite.switchTexture(time, texturePath, overlap);
```

```python [Python]
result = sprite.switch_texture(time, texturePath)
result = sprite.switch_texture(time, texturePath, overlap)
```

```go [Go]
result, _, err := sprite.SwitchTexture(ctx, options.SpriteSwitchTextureOptions{TexturePath: texturePath, Time: time})
```

```rust [Rust]
let result = sprite.switch_texture(SpriteSwitchTextureOptions::new(texture_path, time))?;
```

```cpp [C++]
auto result = sprite.switch_texture(time, texture_path);
auto result = sprite.switch_texture(time, texture_path, overlap);
```

:::

**Parameters** (the fields of `SpriteSwitchTextureOptions`)

| Name                                                                                                        | Type      | Required | Description                                                          |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `integer` | yes      | The layer index the sprite lives on.                                 |
| `overlap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Overlap` (C#, Go)                           | `number`  |          | How long the old sprite keeps drawing after `time`, in milliseconds. |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                             | `integer` | yes      | The sprite index within its layer.                                   |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`  | yes      | The new texture path (relative to the mapset).                       |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                 | `number`  | yes      | The switch time in milliseconds.                                     |

**Returns** [Handle](/reference/sdk/models/h#Handle): The handle of the sprite showing the new texture

## timeRange {#timeRange}

Return the sprite's effective command time span.

::: code-group

```ts [TypeScript]
const result = await sprite.timeRange();
```

```ts [WebAssembly]
const result = sprite.timeRange();
```

```csharp [C#]
var result = sprite.TimeRange();
```

```java [Java]
var result = sprite.timeRange();
```

```python [Python]
result = sprite.time_range()
```

```go [Go]
result, _, err := sprite.TimeRange(ctx)
```

```rust [Rust]
let result = sprite.time_range()?;
```

```cpp [C++]
auto result = sprite.time_range();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [TimeRangeResult](/reference/sdk/models/t#TimeRangeResult): The sprite's command time span

## writeOsb {#writeOsb}

Write the sprite as .osb text using optional writer settings.

::: code-group

```ts [TypeScript]
const result = await sprite.writeOsb();
const result = await sprite.writeOsb(exportSettings);
```

```ts [WebAssembly]
const result = sprite.writeOsb(options);
```

```csharp [C#]
var result = sprite.WriteOsb();
var result = sprite.WriteOsb(exportSettings);
```

```java [Java]
var result = sprite.writeOsb();
var result = sprite.writeOsb(exportSettings);
```

```python [Python]
result = sprite.write_osb()
result = sprite.write_osb(exportSettings)
```

```go [Go]
result, _, err := sprite.WriteOsb(ctx, options.SpriteWriteOsbOptions{})
```

```rust [Rust]
let result = sprite.write_osb(SpriteWriteOsbOptions::default())?;
```

```cpp [C++]
auto result = sprite.write_osb();
auto result = sprite.write_osb(export_settings);
```

:::

**Parameters** (the fields of `SpriteWriteOsbOptions`)

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                        | `integer`                                                          | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                      | `integer`                                                          | yes      | The sprite handle.               |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The sprite's `.osb` text
