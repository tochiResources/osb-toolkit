---
title: ImportPlan
outline: [2]
---

# ImportPlan

A library class: its methods are called on the class itself.

| Method                          | Summary                                                                                                                                                                                                                                                                          |
| ------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [bakeAeProject](#bakeAeProject) | Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report. |
| [baseName](#baseName)           | The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.                                                                                                                                                                     |
| [create](#create)               | Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.                                     |
| [estimate](#estimate)           | Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.                                                                                                                                                                                    |
| [fromAeProject](#fromAeProject) | Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).                                       |

## bakeAeProject {#bakeAeProject}

Bake an After Effects project into a storyboard with texture rendering for shape/text/solid layers, parent flattening, precomposition expansion, mattes, layer styles, marker trigger/loop mapping and 2D camera/light projection, returning the storyboard and the bake report.

::: code-group

```ts [TypeScript]
const result = await ImportPlan.bakeAeProject(project);
const result = await ImportPlan.bakeAeProject(project, options);
const result = await ImportPlan.bakeAeProject(project, options, generate);
```

```ts [WebAssembly]
const result = ImportPlan.bakeAeProject(options);
```

```csharp [C#]
var result = ImportPlan.BakeAeProject(project);
var result = ImportPlan.BakeAeProject(project, options);
var result = ImportPlan.BakeAeProject(project, options, generate);
```

```java [Java]
var result = ImportPlan.bakeAeProject(project);
var result = ImportPlan.bakeAeProject(project, options);
var result = ImportPlan.bakeAeProject(project, options, generate);
```

```python [Python]
result = ImportPlan.bake_ae_project(project)
result = ImportPlan.bake_ae_project(project, options)
result = ImportPlan.bake_ae_project(project, options, generate)
```

```go [Go]
result, _, err := client.ImportPlan.BakeAeProject(ctx, options.ImportPlanFromAeProjectOptions{Project: project})
```

```rust [Rust]
let result = ImportPlan::bake_ae_project(ImportPlanFromAeProjectOptions::new(project))?;
```

```cpp [C++]
auto result = ImportPlan::bake_ae_project(project);
auto result = ImportPlan::bake_ae_project(project, options);
auto result = ImportPlan::bake_ae_project(project, options, generate);
```

:::

**Parameters** (the fields of `ImportPlanFromAeProjectOptions`)

| Name                                                                                | Type                                                                         | Required | Description                                                                                                                              |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `generate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Generate` (C#, Go) | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null`         |          | Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops. |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)   | [AeStoryboardOptions](/reference/sdk/models/a#AeStoryboardOptions) \| `null` |          | The baking options.                                                                                                                      |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)   | [AeProject](/reference/sdk/models/a#AeProject)                               | yes      | The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).                                                        |

**Returns** [AeBakeResult](/reference/sdk/models/a#AeBakeResult): The storyboard and bake report

## baseName {#baseName}

The storyboard base name for a mapset folder and optional beatmap metadata: `<mapsetId> <artist> - <title>`.

::: code-group

```ts [TypeScript]
const result = await ImportPlan.baseName(mapset);
const result = await ImportPlan.baseName(mapset, options);
```

```ts [WebAssembly]
const result = ImportPlan.baseName(options);
```

```csharp [C#]
var result = ImportPlan.BaseName(mapset);
var result = ImportPlan.BaseName(mapset, options);
```

```java [Java]
var result = ImportPlan.baseName(mapset);
var result = ImportPlan.baseName(mapset, options);
```

```python [Python]
result = ImportPlan.base_name(mapset)
result = ImportPlan.base_name(mapset, options)
```

```go [Go]
result, _, err := client.ImportPlan.BaseName(ctx, options.ImportPlanBaseNameOptions{Mapset: mapset})
```

```rust [Rust]
let result = ImportPlan::base_name(ImportPlanBaseNameOptions::new(mapset))?;
```

```cpp [C++]
auto result = ImportPlan::base_name(mapset);
auto result = ImportPlan::base_name(mapset, options);
```

:::

**Parameters** (the fields of `ImportPlanBaseNameOptions`)

| Name                                                                            | Type               | Required | Description                                           |
| ------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------------------------- |
| `artist` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Artist` (C#, Go) | `string` \| `null` |          | The beatmap artist.                                   |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go) | `string`           | yes      | The mapset folder name (e.g. `37292 Chata - Remind`). |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)   | `string` \| `null` |          | The beatmap title.                                    |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The base name

## create {#create}

Plan a storyboard's import into After Effects: one host layer per sprite, animation or sample with cleaned commands, visibility windows, optional sprite reuse, the widescreen and negative-time shifts, and one composition per osu! layer.

::: code-group

```ts [TypeScript]
const result = await ImportPlan.create(storyboard);
const result = await ImportPlan.create(storyboard, options);
```

```ts [WebAssembly]
const result = ImportPlan.create(options);
```

```csharp [C#]
var result = ImportPlan.Create(storyboard);
var result = ImportPlan.Create(storyboard, options);
```

```java [Java]
var result = ImportPlan.create(storyboard);
var result = ImportPlan.create(storyboard, options);
```

```python [Python]
result = ImportPlan.create(storyboard)
result = ImportPlan.create(storyboard, options)
```

```go [Go]
result, _, err := client.ImportPlan.Create(ctx, options.ImportPlanCreateOptions{Storyboard: storyboard})
```

```rust [Rust]
let result = ImportPlan::create(ImportPlanCreateOptions::new(storyboard))?;
```

```cpp [C++]
auto result = ImportPlan::create(storyboard);
auto result = ImportPlan::create(storyboard, options);
```

:::

**Parameters** (the fields of `ImportPlanCreateOptions`)

| Name                                                                                    | Type                                                                     | Required | Description                                                     |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | --------------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [ImportPlanOptions](/reference/sdk/models/i#ImportPlanOptions) \| `null` |          | The plan options.                                               |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard)                         | yes      | The storyboard to import (e.g. from `Parsing.parseStoryboard`). |

**Returns** [ImportPlan](/reference/sdk/models/i#ImportPlan): The import plan

## estimate {#estimate}

Estimate how long a host takes to materialize an import plan at a layers-per-composition cap.

::: code-group

```ts [TypeScript]
const result = await ImportPlan.estimate(plan);
const result = await ImportPlan.estimate(plan, options);
```

```ts [WebAssembly]
const result = ImportPlan.estimate(options);
```

```csharp [C#]
var result = ImportPlan.Estimate(plan);
var result = ImportPlan.Estimate(plan, options);
```

```java [Java]
var result = ImportPlan.estimate(plan);
var result = ImportPlan.estimate(plan, options);
```

```python [Python]
result = ImportPlan.estimate(plan)
result = ImportPlan.estimate(plan, options)
```

```go [Go]
result, _, err := client.ImportPlan.Estimate(ctx, options.ImportPlanEstimateOptions{Plan: plan})
```

```rust [Rust]
let result = ImportPlan::estimate(ImportPlanEstimateOptions::new(plan))?;
```

```cpp [C++]
auto result = ImportPlan::estimate(plan);
auto result = ImportPlan::estimate(plan, options);
```

:::

**Parameters** (the fields of `ImportPlanEstimateOptions`)

| Name                                                                                                                         | Type                                             | Required | Description                                                     |
| ---------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------------- |
| `maxLayersPerComp` (TypeScript, WebAssembly, Java, Python) · `MaxLayersPerComp` (C#, Go) · `max_layers_per_comp` (Rust, C++) | `integer` \| `null`                              |          | At most this many layers per composition (`0`/absent = no cap). |
| `plan` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Plan` (C#, Go)                                                  | [ImportPlan](/reference/sdk/models/i#ImportPlan) | yes      | The plan to estimate.                                           |

**Returns** [ImportEstimate](/reference/sdk/models/i#ImportEstimate): The estimate

## fromAeProject {#fromAeProject}

Bake an After Effects project into a storyboard: each supported, visible layer becomes a sprite, animation or sample, with commands from its keyframes (optionally clipped to its in/out points and post-processed with generate options).

::: code-group

```ts [TypeScript]
const result = await ImportPlan.fromAeProject(project);
const result = await ImportPlan.fromAeProject(project, options);
const result = await ImportPlan.fromAeProject(project, options, generate);
```

```ts [WebAssembly]
const result = ImportPlan.fromAeProject(options);
```

```csharp [C#]
var result = ImportPlan.FromAeProject(project);
var result = ImportPlan.FromAeProject(project, options);
var result = ImportPlan.FromAeProject(project, options, generate);
```

```java [Java]
var result = ImportPlan.fromAeProject(project);
var result = ImportPlan.fromAeProject(project, options);
var result = ImportPlan.fromAeProject(project, options, generate);
```

```python [Python]
result = ImportPlan.from_ae_project(project)
result = ImportPlan.from_ae_project(project, options)
result = ImportPlan.from_ae_project(project, options, generate)
```

```go [Go]
result, _, err := client.ImportPlan.FromAeProject(ctx, options.ImportPlanFromAeProjectOptions{Project: project})
```

```rust [Rust]
let result = ImportPlan::from_ae_project(ImportPlanFromAeProjectOptions::new(project))?;
```

```cpp [C++]
auto result = ImportPlan::from_ae_project(project);
auto result = ImportPlan::from_ae_project(project, options);
auto result = ImportPlan::from_ae_project(project, options, generate);
```

:::

**Parameters** (the fields of `ImportPlanFromAeProjectOptions`)

| Name                                                                                | Type                                                                         | Required | Description                                                                                                                              |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `generate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Generate` (C#, Go) | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null`         |          | Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops. |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)   | [AeStoryboardOptions](/reference/sdk/models/a#AeStoryboardOptions) \| `null` |          | The baking options.                                                                                                                      |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)   | [AeProject](/reference/sdk/models/a#AeProject)                               | yes      | The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).                                                        |

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The storyboard
