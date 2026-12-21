---
title: Diagnostics
outline: [2]
---

# Diagnostics

A library class: its methods are called on the class itself.

| Method                                    | Summary                                                                                                                                                 |
| ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [diagnoseBeatmap](#diagnoseBeatmap)       | Diagnose a beatmap model for timing, structure and metadata issues.                                                                                     |
| [diagnoseOsb](#diagnoseOsb)               | Diagnose .osb storyboard text for parse and authoring issues.                                                                                           |
| [diagnoseOsu](#diagnoseOsu)               | Diagnose .osu beatmap text for timing and structure issues.                                                                                             |
| [diagnoseStoryboard](#diagnoseStoryboard) | Diagnose a storyboard model for command, timing and overlap issues.                                                                                     |
| [frameStats](#frameStats)                 | Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory. |

## diagnoseBeatmap {#diagnoseBeatmap}

Diagnose a beatmap model for timing, structure and metadata issues.

::: code-group

```ts [TypeScript]
const result = await Diagnostics.diagnoseBeatmap(beatmap);
```

```ts [WebAssembly]
const result = Diagnostics.diagnoseBeatmap(options);
```

```csharp [C#]
var result = Diagnostics.DiagnoseBeatmap(beatmap);
```

```java [Java]
var result = Diagnostics.diagnoseBeatmap(beatmap);
```

```python [Python]
result = Diagnostics.diagnose_beatmap(beatmap)
```

```go [Go]
result, _, err := client.Diagnostics.DiagnoseBeatmap(ctx, options.DiagnoseBeatmapOptions{Beatmap: beatmap})
```

```rust [Rust]
let result = Diagnostics::diagnose_beatmap(DiagnoseBeatmapOptions::new(beatmap))?;
```

```cpp [C++]
auto result = Diagnostics::diagnose_beatmap(beatmap);
```

:::

**Parameters** (the fields of `DiagnoseBeatmapOptions`)

| Name                                                                              | Type                                       | Required | Description        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model. |

**Returns** [DiagnosticReport](/reference/sdk/models/d#DiagnosticReport): Diagnostics for the beatmap model

## diagnoseOsb {#diagnoseOsb}

Diagnose .osb storyboard text for parse and authoring issues.

::: code-group

```ts [TypeScript]
const result = await Diagnostics.diagnoseOsb(text);
```

```ts [WebAssembly]
const result = Diagnostics.diagnoseOsb(options);
```

```csharp [C#]
var result = Diagnostics.DiagnoseOsb(text);
```

```java [Java]
var result = Diagnostics.diagnoseOsb(text);
```

```python [Python]
result = Diagnostics.diagnose_osb(text)
```

```go [Go]
result, _, err := client.Diagnostics.DiagnoseOsb(ctx, options.TextRequestOptions{Text: text})
```

```rust [Rust]
let result = Diagnostics::diagnose_osb(TextRequestOptions::new(text))?;
```

```cpp [C++]
auto result = Diagnostics::diagnose_osb(text);
```

:::

**Parameters** (the fields of `TextRequestOptions`)

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

**Returns** [DiagnosticReport](/reference/sdk/models/d#DiagnosticReport): Diagnostics for an `.osb` storyboard

## diagnoseOsu {#diagnoseOsu}

Diagnose .osu beatmap text for timing and structure issues.

::: code-group

```ts [TypeScript]
const result = await Diagnostics.diagnoseOsu(text);
```

```ts [WebAssembly]
const result = Diagnostics.diagnoseOsu(options);
```

```csharp [C#]
var result = Diagnostics.DiagnoseOsu(text);
```

```java [Java]
var result = Diagnostics.diagnoseOsu(text);
```

```python [Python]
result = Diagnostics.diagnose_osu(text)
```

```go [Go]
result, _, err := client.Diagnostics.DiagnoseOsu(ctx, options.TextRequestOptions{Text: text})
```

```rust [Rust]
let result = Diagnostics::diagnose_osu(TextRequestOptions::new(text))?;
```

```cpp [C++]
auto result = Diagnostics::diagnose_osu(text);
```

:::

**Parameters** (the fields of `TextRequestOptions`)

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

**Returns** [DiagnosticReport](/reference/sdk/models/d#DiagnosticReport): Diagnostics for an `.osu` beatmap

## diagnoseStoryboard {#diagnoseStoryboard}

Diagnose a storyboard model for command, timing and overlap issues.

::: code-group

```ts [TypeScript]
const result = await Diagnostics.diagnoseStoryboard(storyboard);
```

```ts [WebAssembly]
const result = Diagnostics.diagnoseStoryboard(options);
```

```csharp [C#]
var result = Diagnostics.DiagnoseStoryboard(storyboard);
```

```java [Java]
var result = Diagnostics.diagnoseStoryboard(storyboard);
```

```python [Python]
result = Diagnostics.diagnose_storyboard(storyboard)
```

```go [Go]
result, _, err := client.Diagnostics.DiagnoseStoryboard(ctx, options.DiagnoseStoryboardOptions{Storyboard: storyboard})
```

```rust [Rust]
let result = Diagnostics::diagnose_storyboard(DiagnoseStoryboardOptions::new(storyboard))?;
```

```cpp [C++]
auto result = Diagnostics::diagnose_storyboard(storyboard);
```

:::

**Parameters** (the fields of `DiagnoseStoryboardOptions`)

| Name                                                                                    | Type                                             | Required | Description           |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------- |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) | yes      | The storyboard model. |

**Returns** [DiagnosticReport](/reference/sdk/models/d#DiagnosticReport): Diagnostics for the storyboard model

## frameStats {#frameStats}

Sample a storyboard model's frames for load: active sprites and commands, commands on off-screen sprites, draw batches, screen fill and texture memory.

::: code-group

```ts [TypeScript]
const result = await Diagnostics.frameStats(storyboard);
const result = await Diagnostics.frameStats(storyboard, options);
```

```ts [WebAssembly]
const result = Diagnostics.frameStats(options);
```

```csharp [C#]
var result = Diagnostics.FrameStats(storyboard);
var result = Diagnostics.FrameStats(storyboard, options);
```

```java [Java]
var result = Diagnostics.frameStats(storyboard);
var result = Diagnostics.frameStats(storyboard, options);
```

```python [Python]
result = Diagnostics.frame_stats(storyboard)
result = Diagnostics.frame_stats(storyboard, options)
```

```go [Go]
result, _, err := client.Diagnostics.FrameStats(ctx, options.FrameStatsRequestOptions{Storyboard: storyboard})
```

```rust [Rust]
let result = Diagnostics::frame_stats(FrameStatsRequestOptions::new(storyboard))?;
```

```cpp [C++]
auto result = Diagnostics::frame_stats(storyboard);
auto result = Diagnostics::frame_stats(storyboard, options);
```

:::

**Parameters** (the fields of `FrameStatsRequestOptions`)

| Name                                                                                    | Type                                                                     | Required | Description                                                              |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [FrameStatsOptions](/reference/sdk/models/f#FrameStatsOptions) \| `null` |          | How the frames are sampled (every 100ms over the storyboard by default). |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard)                         | yes      | The storyboard model.                                                    |

**Returns** [FrameStatsResult](/reference/sdk/models/f#FrameStatsResult): The worst frames and the frame-load findings
