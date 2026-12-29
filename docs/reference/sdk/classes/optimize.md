---
title: Optimize
outline: [2]
---

# Optimize

A library class: its methods are called on the class itself.

| Method                                    | Summary                                                                                                                                                                                                                        |
| ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [optimizeOsb](#optimizeOsb)               | Optimize .osb storyboard text and return the rewritten text with statistics.                                                                                                                                                   |
| [optimizeOsu](#optimizeOsu)               | Remove duplicate or unnecessary timing points from .osu text and return statistics.                                                                                                                                            |
| [optimizeStoryboard](#optimizeStoryboard) | Optimize a storyboard model and return the rewritten .osb text with statistics.                                                                                                                                                |
| [reduceCommands](#reduceCommands)         | Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept. |
| [reduceKeyframes](#reduceKeyframes)       | Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.                              |
| [smoothKeyframes](#smoothKeyframes)       | Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.                                                                                                               |

## optimizeOsb {#optimizeOsb}

Optimize .osb storyboard text and return the rewritten text with statistics.

::: code-group

```ts [TypeScript]
const result = Optimize.optimizeOsb(text, options);
const result = Optimize.optimizeOsb(text, options, moreOptions);
```

```ts [WebAssembly]
const result = Optimize.optimizeOsb(options);
```

```csharp [C#]
var result = Optimize.OptimizeOsb(text, options);
var result = Optimize.OptimizeOsb(text, options, moreOptions);
```

```java [Java]
var result = Optimize.optimizeOsb(text, options);
var result = Optimize.optimizeOsb(text, options, moreOptions);
```

```python [Python]
result = Optimize.optimize_osb(text, options)
result = Optimize.optimize_osb(text, options, moreOptions)
```

```go [Go]
result, _, err := client.Optimize.OptimizeOsb(ctx, options.OptimizeRequestOptions{Options: options, Text: text})
```

```rust [Rust]
let result = Optimize::optimize_osb(OptimizeRequestOptions::new(options, text))?;
```

```cpp [C++]
auto result = Optimize::optimize_osb(text, options);
auto result = Optimize::optimize_osb(text, options, more_options);
```

:::

**Parameters** (the fields of `OptimizeRequestOptions`)

| Name                                                                                                                 | Type                                                               | Required | Description                                                    |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings for the optimized `.osb` text. |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)                                    | [OptimizeOptions](/reference/sdk/models/o#OptimizeOptions)         | yes      | The optimization options.                                      |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | `string`                                                           | yes      | The `.osb` storyboard text.                                    |

**Returns** [OptimizeResult](/reference/sdk/models/o#OptimizeResult): The optimized `.osb` text and stats

## optimizeOsu {#optimizeOsu}

Remove duplicate or unnecessary timing points from .osu text and return statistics.

::: code-group

```ts [TypeScript]
const result = Optimize.optimizeOsu(text);
```

```ts [WebAssembly]
const result = Optimize.optimizeOsu(options);
```

```csharp [C#]
var result = Optimize.OptimizeOsu(text);
```

```java [Java]
var result = Optimize.optimizeOsu(text);
```

```python [Python]
result = Optimize.optimize_osu(text)
```

```go [Go]
result, _, err := client.Optimize.OptimizeOsu(ctx, options.OptimizeOsuOptions{Text: text})
```

```rust [Rust]
let result = Optimize::optimize_osu(OptimizeOsuOptions::new(text))?;
```

```cpp [C++]
auto result = Optimize::optimize_osu(text);
```

:::

**Parameters** (the fields of `OptimizeOsuOptions`)

| Name                                                                        | Type     | Required | Description              |
| --------------------------------------------------------------------------- | -------- | -------- | ------------------------ |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The `.osu` beatmap text. |

**Returns** [OptimizeOsuResult](/reference/sdk/models/o#OptimizeOsuResult): The optimized `.osu` text and stats

## optimizeStoryboard {#optimizeStoryboard}

Optimize a storyboard model and return the rewritten .osb text with statistics.

::: code-group

```ts [TypeScript]
const result = Optimize.optimizeStoryboard(storyboard, options);
const result = Optimize.optimizeStoryboard(storyboard, options, moreOptions);
```

```ts [WebAssembly]
const result = Optimize.optimizeStoryboard(options);
```

```csharp [C#]
var result = Optimize.OptimizeStoryboard(storyboard, options);
var result = Optimize.OptimizeStoryboard(storyboard, options, moreOptions);
```

```java [Java]
var result = Optimize.optimizeStoryboard(storyboard, options);
var result = Optimize.optimizeStoryboard(storyboard, options, moreOptions);
```

```python [Python]
result = Optimize.optimize_storyboard(storyboard, options)
result = Optimize.optimize_storyboard(storyboard, options, moreOptions)
```

```go [Go]
result, _, err := client.Optimize.OptimizeStoryboard(ctx, options.OptimizeStoryboardOptions{Options: options, Storyboard: storyboard})
```

```rust [Rust]
let result = Optimize::optimize_storyboard(OptimizeStoryboardOptions::new(options, storyboard))?;
```

```cpp [C++]
auto result = Optimize::optimize_storyboard(storyboard, options);
auto result = Optimize::optimize_storyboard(storyboard, options, more_options);
```

:::

**Parameters** (the fields of `OptimizeStoryboardOptions`)

| Name                                                                                                                 | Type                                                               | Required | Description                                                    |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings for the optimized `.osb` text. |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)                                    | [OptimizeOptions](/reference/sdk/models/o#OptimizeOptions)         | yes      | The optimization options.                                      |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard model (`Generator.storyboard` shape).           |

**Returns** [OptimizeResult](/reference/sdk/models/o#OptimizeResult): The optimized `.osb` text and stats

## reduceCommands {#reduceCommands}

Resample and simplify an existing storyboard's sprite commands per kind with the generate sampling (its defaults when none is given). A kind is only replaced when the result has fewer commands; loops and triggers are kept.

::: code-group

```ts [TypeScript]
const result = Optimize.reduceCommands();
const result = Optimize.reduceCommands(storyboard);
const result = Optimize.reduceCommands(storyboard, sampling);
const result = Optimize.reduceCommands(storyboard, sampling, timeStep);
const result = Optimize.reduceCommands(storyboard, sampling, timeStep, options);
```

```ts [WebAssembly]
const result = Optimize.reduceCommands(options);
```

```csharp [C#]
var result = Optimize.ReduceCommands();
var result = Optimize.ReduceCommands(storyboard);
var result = Optimize.ReduceCommands(storyboard, sampling);
var result = Optimize.ReduceCommands(storyboard, sampling, timeStep);
var result = Optimize.ReduceCommands(storyboard, sampling, timeStep, options);
```

```java [Java]
var result = Optimize.reduceCommands();
var result = Optimize.reduceCommands(storyboard);
var result = Optimize.reduceCommands(storyboard, sampling);
var result = Optimize.reduceCommands(storyboard, sampling, timeStep);
var result = Optimize.reduceCommands(storyboard, sampling, timeStep, options);
```

```python [Python]
result = Optimize.reduce_commands()
result = Optimize.reduce_commands(storyboard)
result = Optimize.reduce_commands(storyboard, sampling)
result = Optimize.reduce_commands(storyboard, sampling, timeStep)
result = Optimize.reduce_commands(storyboard, sampling, timeStep, options)
```

```go [Go]
result, _, err := client.Optimize.ReduceCommands(ctx, options.OptimizeReduceCommandsOptions{})
```

```rust [Rust]
let result = Optimize::reduce_commands(OptimizeReduceCommandsOptions::default())?;
```

```cpp [C++]
auto result = Optimize::reduce_commands();
auto result = Optimize::reduce_commands(storyboard);
auto result = Optimize::reduce_commands(storyboard, sampling);
auto result = Optimize::reduce_commands(storyboard, sampling, time_step);
auto result = Optimize::reduce_commands(storyboard, sampling, time_step, options);
```

:::

**Parameters** (the fields of `OptimizeReduceCommandsOptions`)

| Name                                                                                                                 | Type                                                                 | Required | Description                                                                                                |
| -------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------- |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++)          | `boolean` \| `null`                                                  |          | Detect repeating commands as loops when parsing `text` (default `true`).                                   |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`           |          | Converts selected easings into sampled linear commands (disabled by default).                              |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null`   |          | Export the reduced storyboard as `.osb` text with these settings and return `osb` instead of `storyboard`. |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null` |          | The per-kind sampling (the generate defaults when absent).                                                 |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`           |          | The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call. |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | `string` \| `null`                                                   |          | `.osb` or `.osu` text to parse (alternative to `storyboard`).                                              |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                   |          | The sample step in milliseconds when the sampling sets none (default `16`).                                |

**Returns** [OptimizeReduceCommandsResult](/reference/sdk/models/o#OptimizeReduceCommandsResult): The reduced storyboard and counts

## reduceKeyframes {#reduceKeyframes}

Simplify a keyframe list on its own with a sampling algorithm (Douglas-Peucker by default, Visvalingam, Optimal, EasingFit or Raw), optional jitter smoothing, start/end thresholds and rounding.

::: code-group

```ts [TypeScript]
const result = Optimize.reduceKeyframes(keyframes);
const result = Optimize.reduceKeyframes(keyframes, options);
```

```ts [WebAssembly]
const result = Optimize.reduceKeyframes(options);
```

```csharp [C#]
var result = Optimize.ReduceKeyframes(keyframes);
var result = Optimize.ReduceKeyframes(keyframes, options);
```

```java [Java]
var result = Optimize.reduceKeyframes(keyframes);
var result = Optimize.reduceKeyframes(keyframes, options);
```

```python [Python]
result = Optimize.reduce_keyframes(keyframes)
result = Optimize.reduce_keyframes(keyframes, options)
```

```go [Go]
result, _, err := client.Optimize.ReduceKeyframes(ctx, options.OptimizeReduceKeyframesOptions{Keyframes: keyframes})
```

```rust [Rust]
let result = Optimize::reduce_keyframes(OptimizeReduceKeyframesOptions::new(keyframes))?;
```

```cpp [C++]
auto result = Optimize::reduce_keyframes(keyframes);
auto result = Optimize::reduce_keyframes(keyframes, options);
```

:::

**Parameters** (the fields of `OptimizeReduceKeyframesOptions`)

| Name                                                                                                     | Type                                                                   | Required | Description                                                                    |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++) | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`             |          | Converts selected easings into sampled linear keyframes (disabled by default). |
| `keyframes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keyframes` (C#, Go)                    | [ChannelKeyframe](/reference/sdk/models/c#ChannelKeyframe)[]           | yes      | The keyframes (any number of value components).                                |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                      | [KeyframeSampling](/reference/sdk/models/k#KeyframeSampling) \| `null` |          | How they are reduced.                                                          |

**Returns** [KeyframesResult](/reference/sdk/models/k#KeyframesResult): The reduced keyframes

## smoothKeyframes {#smoothKeyframes}

Remove jitter from a keyframe list with a zero-phase One Euro filter, keeping every keyframe and both endpoints.

::: code-group

```ts [TypeScript]
const result = Optimize.smoothKeyframes(keyframes);
const result = Optimize.smoothKeyframes(keyframes, options);
```

```ts [WebAssembly]
const result = Optimize.smoothKeyframes(options);
```

```csharp [C#]
var result = Optimize.SmoothKeyframes(keyframes);
var result = Optimize.SmoothKeyframes(keyframes, options);
```

```java [Java]
var result = Optimize.smoothKeyframes(keyframes);
var result = Optimize.smoothKeyframes(keyframes, options);
```

```python [Python]
result = Optimize.smooth_keyframes(keyframes)
result = Optimize.smooth_keyframes(keyframes, options)
```

```go [Go]
result, _, err := client.Optimize.SmoothKeyframes(ctx, options.OptimizeSmoothKeyframesOptions{Keyframes: keyframes})
```

```rust [Rust]
let result = Optimize::smooth_keyframes(OptimizeSmoothKeyframesOptions::new(keyframes))?;
```

```cpp [C++]
auto result = Optimize::smooth_keyframes(keyframes);
auto result = Optimize::smooth_keyframes(keyframes, options);
```

:::

**Parameters** (the fields of `OptimizeSmoothKeyframesOptions`)

| Name                                                                                                     | Type                                                                 | Required | Description                                                                    |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++) | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`           |          | Converts selected easings into sampled linear keyframes (disabled by default). |
| `keyframes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keyframes` (C#, Go)                    | [ChannelKeyframe](/reference/sdk/models/c#ChannelKeyframe)[]         | yes      | The keyframes (any number of value components).                                |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                    | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null` |          | The One Euro filter settings (defaults when absent).                           |

**Returns** [KeyframesResult](/reference/sdk/models/k#KeyframesResult): The smoothed keyframes
