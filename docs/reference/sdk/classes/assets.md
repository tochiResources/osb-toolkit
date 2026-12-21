---
title: Assets
outline: [2]
---

# Assets

A library class: its methods are called on the class itself.

| Method                | Summary                                                                                                                                       |
| --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| [copy](#copy)         | Run a copy plan, creating target folders. Returns the number of files copied.                                                                 |
| [copyPlan](#copyPlan) | Resolve a manifest into absolute copies from the project root to the mapset root.                                                             |
| [manifest](#manifest) | Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target. |

## copy {#copy}

Run a copy plan, creating target folders. Returns the number of files copied.

::: code-group

```ts [TypeScript]
const result = await Assets.copy(entries);
```

```ts [WebAssembly]
const result = Assets.copy(options);
```

```csharp [C#]
var result = Assets.Copy(entries);
```

```java [Java]
var result = Assets.copy(entries);
```

```python [Python]
result = Assets.copy(entries)
```

```go [Go]
result, _, err := client.Assets.Copy(ctx, options.AssetCopyOptions{Entries: entries})
```

```rust [Rust]
let result = Assets::copy(AssetCopyOptions::new(entries))?;
```

```cpp [C++]
auto result = Assets::copy(entries);
```

:::

**Parameters** (the fields of `AssetCopyOptions`)

| Name                                                                              | Type                                                       | Required | Description                                 |
| --------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------- |
| `entries` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Entries` (C#, Go) | [AssetCopyEntry](/reference/sdk/models/a#AssetCopyEntry)[] | yes      | The copies to run (from `Assets.copyPlan`). |

**Returns** [IntResult](/reference/sdk/models/i#IntResult): The number of files copied

## copyPlan {#copyPlan}

Resolve a manifest into absolute copies from the project root to the mapset root.

::: code-group

```ts [TypeScript]
const result = await Assets.copyPlan(entries, projectRoot, mapsetRoot);
```

```ts [WebAssembly]
const result = Assets.copyPlan(options);
```

```csharp [C#]
var result = Assets.CopyPlan(entries, projectRoot, mapsetRoot);
```

```java [Java]
var result = Assets.copyPlan(entries, projectRoot, mapsetRoot);
```

```python [Python]
result = Assets.copy_plan(entries, projectRoot, mapsetRoot)
```

```go [Go]
result, _, err := client.Assets.CopyPlan(ctx, options.AssetCopyPlanOptions{Entries: entries, MapsetRoot: mapsetRoot, ProjectRoot: projectRoot})
```

```rust [Rust]
let result = Assets::copy_plan(AssetCopyPlanOptions::new(entries, mapset_root, project_root))?;
```

```cpp [C++]
auto result = Assets::copy_plan(entries, project_root, mapset_root);
```

:::

**Parameters** (the fields of `AssetCopyPlanOptions`)

| Name                                                                                                        | Type                                                               | Required | Description                |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------- |
| `entries` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Entries` (C#, Go)                           | [AssetManifestEntry](/reference/sdk/models/a#AssetManifestEntry)[] | yes      | The manifest entries.      |
| `mapsetRoot` (TypeScript, WebAssembly, Java, Python) · `MapsetRoot` (C#, Go) · `mapset_root` (Rust, C++)    | `string`                                                           | yes      | The absolute mapset root.  |
| `projectRoot` (TypeScript, WebAssembly, Java, Python) · `ProjectRoot` (C#, Go) · `project_root` (Rust, C++) | `string`                                                           | yes      | The absolute project root. |

**Returns** [AssetCopyPlan](/reference/sdk/models/a#AssetCopyPlan): The copies

## manifest {#manifest}

Map project assets to their paths in the mapset's storyboard folder (a leading `assets/` is dropped), one entry per target, sorted by target.

::: code-group

```ts [TypeScript]
const result = await Assets.manifest(assets);
const result = await Assets.manifest(assets, options);
```

```ts [WebAssembly]
const result = Assets.manifest(options);
```

```csharp [C#]
var result = Assets.Manifest(assets);
var result = Assets.Manifest(assets, options);
```

```java [Java]
var result = Assets.manifest(assets);
var result = Assets.manifest(assets, options);
```

```python [Python]
result = Assets.manifest(assets)
result = Assets.manifest(assets, options)
```

```go [Go]
result, _, err := client.Assets.Manifest(ctx, options.AssetManifestOptions{Assets: assets})
```

```rust [Rust]
let result = Assets::manifest(AssetManifestOptions::new(assets))?;
```

```cpp [C++]
auto result = Assets::manifest(assets);
auto result = Assets::manifest(assets, options);
```

:::

**Parameters** (the fields of `AssetManifestOptions`)

| Name                                                                                               | Type                                                 | Required | Description                                                 |
| -------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------- |
| `assets` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Assets` (C#, Go)                    | [AssetSource](/reference/sdk/models/a#AssetSource)[] | yes      | The project assets.                                         |
| `sbPrefix` (TypeScript, WebAssembly, Java, Python) · `SbPrefix` (C#, Go) · `sb_prefix` (Rust, C++) | `string` \| `null`                                   |          | The storyboard folder inside the mapset (`sb/` by default). |

**Returns** [AssetManifest](/reference/sdk/models/a#AssetManifest): The manifest
