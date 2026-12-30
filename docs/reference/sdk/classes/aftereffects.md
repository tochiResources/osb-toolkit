---
title: AfterEffects
outline: [2]
---

# AfterEffects

A library class: its methods are called on the class itself.

| Method                            | Summary                                                                                                                                                                                                                                                                                                                                                                                                                                |
| --------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [buildAep](#buildAep)             | Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.                                                 |
| [buildAepFile](#buildAepFile)     | Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.                                                                                                                                     |
| [clearCache](#clearCache)         | Clear the shared memory and disk cache used by After Effects baking and generator caching.                                                                                                                                                                                                                                                                                                                                             |
| [parseAep](#parseAep)             | Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.                                                                                                                                                                                                                                                        |
| [parseAepx](#parseAepx)           | Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.                                                                                                                                                                                                                                                                                                                                                  |
| [parseDocument](#parseDocument)   | Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.                                                                                                                                                                                                                                                       |
| [parseLive](#parseLive)           | Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).                                                                                                                                                                                                                                                                                        |
| [toLiveSnapshot](#toLiveSnapshot) | Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call. |
| [writeAep](#writeAep)             | Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.                                                                                                                                                                                                                                                                                                                               |
| [writeAepx](#writeAepx)           | Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.                                                                                                                                                                                                                                                                               |

## buildAep {#buildAep}

Build an editable After Effects document tree from a storyboard model or an import plan without After Effects: compositions and bins, imported image/sequence/audio footage, per-layer transform keyframes (position, anchor, scale, rotation and opacity including multi-axis eased channels), markers and samples. Pass the returned document to `AfterEffects.writeAep` to save it.

::: code-group

```ts [TypeScript]
const result = AfterEffects.buildAep();
const result = AfterEffects.buildAep(options);
const result = AfterEffects.buildAep(options, moreOptions);
```

```ts [WebAssembly]
const result = AfterEffects.buildAep(options);
```

```csharp [C#]
var result = AfterEffects.BuildAep();
var result = AfterEffects.BuildAep(options);
var result = AfterEffects.BuildAep(options, moreOptions);
```

```java [Java]
var result = AfterEffects.buildAep();
var result = AfterEffects.buildAep(options);
var result = AfterEffects.buildAep(options, moreOptions);
```

```python [Python]
result = AfterEffects.build_aep()
result = AfterEffects.build_aep(options)
result = AfterEffects.build_aep(options, moreOptions)
```

```go [Go]
result, _, err := client.AfterEffects.BuildAep(ctx, options.AeBuildAepOptions{})
```

```rust [Rust]
let result = AfterEffects::build_aep(AeBuildAepOptions::default())?;
```

```cpp [C++]
auto result = AfterEffects::build_aep();
auto result = AfterEffects::build_aep(options);
auto result = AfterEffects::build_aep(options, more_options);
```

:::

**Parameters** (the fields of `AeBuildAepOptions`)

| Name                                                                                    | Type                                                               | Required | Description                                                       |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [AeBuildOptions](/reference/sdk/models/a#AeBuildOptions) \| `null` |          | Build options.                                                    |
| `plan` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Plan` (C#, Go)             | [ImportPlan](/reference/sdk/models/i#ImportPlan) \| `null`         |          | An already planned import (alternative to `storyboard`).          |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`         |          | The storyboard model to plan and convert (alternative to `plan`). |

**Returns** [AeDocument](/reference/sdk/models/a#AeDocument): The built lossless document

## buildAepFile {#buildAepFile}

Build an After Effects project from a storyboard model or an import plan and write it to `path` as a binary `.aep` in one call. Unlike `AfterEffects.buildAep` followed by `AfterEffects.writeAep`, the document tree never leaves the toolkit, which keeps memory use down for large storyboards.

::: code-group

```ts [TypeScript]
const result = AfterEffects.buildAepFile(path);
const result = AfterEffects.buildAepFile(path, options);
```

```ts [WebAssembly]
const result = AfterEffects.buildAepFile(options);
```

```csharp [C#]
var result = AfterEffects.BuildAepFile(path);
var result = AfterEffects.BuildAepFile(path, options);
```

```java [Java]
var result = AfterEffects.buildAepFile(path);
var result = AfterEffects.buildAepFile(path, options);
```

```python [Python]
result = AfterEffects.build_aep_file(path)
result = AfterEffects.build_aep_file(path, options)
```

```go [Go]
result, _, err := client.AfterEffects.BuildAepFile(ctx, options.AeBuildAepFileOptions{Path: path})
```

```rust [Rust]
let result = AfterEffects::build_aep_file(AeBuildAepFileOptions::new(path))?;
```

```cpp [C++]
auto result = AfterEffects::build_aep_file(path);
auto result = AfterEffects::build_aep_file(path, options);
```

:::

**Parameters** (the fields of `AeBuildAepFileOptions`)

| Name                                                                                    | Type                                                               | Required | Description                                                       |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [AeBuildOptions](/reference/sdk/models/a#AeBuildOptions) \| `null` |          | Build options.                                                    |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)             | `string`                                                           | yes      | The `.aep` file to write. Missing parent folders are created.     |
| `plan` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Plan` (C#, Go)             | [ImportPlan](/reference/sdk/models/i#ImportPlan) \| `null`         |          | An already planned import (alternative to `storyboard`).          |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`         |          | The storyboard model to plan and convert (alternative to `plan`). |

**Returns** [AeBuildAepFileResult](/reference/sdk/models/a#AeBuildAepFileResult): The written path, size and loss report

## clearCache {#clearCache}

Clear the shared memory and disk cache used by After Effects baking and generator caching.

::: code-group

```ts [TypeScript]
const result = AfterEffects.clearCache();
```

```ts [WebAssembly]
const result = AfterEffects.clearCache();
```

```csharp [C#]
var result = AfterEffects.ClearCache();
```

```java [Java]
var result = AfterEffects.clearCache();
```

```python [Python]
result = AfterEffects.clear_cache()
```

```go [Go]
result, _, err := client.AfterEffects.ClearCache(ctx)
```

```rust [Rust]
let result = AfterEffects::clear_cache()?;
```

```cpp [C++]
auto result = AfterEffects::clear_cache();
```

:::

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The cache was cleared

## parseAep {#parseAep}

Parse a binary After Effects project (.aep, RIFX) without After Effects into the project model, in storyboard units: items, compositions, layers and their transform keyframes.

::: code-group

```ts [TypeScript]
const result = AfterEffects.parseAep();
const result = AfterEffects.parseAep(bytes);
const result = AfterEffects.parseAep(bytes, options);
```

```ts [WebAssembly]
const result = AfterEffects.parseAep(options);
```

```csharp [C#]
var result = AfterEffects.ParseAep();
var result = AfterEffects.ParseAep(bytes);
var result = AfterEffects.ParseAep(bytes, options);
```

```java [Java]
var result = AfterEffects.parseAep();
var result = AfterEffects.parseAep(bytes);
var result = AfterEffects.parseAep(bytes, options);
```

```python [Python]
result = AfterEffects.parse_aep()
result = AfterEffects.parse_aep(bytes)
result = AfterEffects.parse_aep(bytes, options)
```

```go [Go]
result, _, err := client.AfterEffects.ParseAep(ctx, options.AeParseAepOptions{})
```

```rust [Rust]
let result = AfterEffects::parse_aep(AeParseAepOptions::default())?;
```

```cpp [C++]
auto result = AfterEffects::parse_aep();
auto result = AfterEffects::parse_aep(bytes);
auto result = AfterEffects::parse_aep(bytes, options);
```

:::

**Parameters** (the fields of `AeParseAepOptions`)

| Name                                                                              | Type                                                               | Required | Description                                              |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------- |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go)     | `integer`[]                                                        |          | The `.aep` file bytes.                                   |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null` |          | How keyframes are parsed (custom easing intensity, ...). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` \| `null`                                                 |          | The `.aep` file path (used when `bytes` is empty).       |

**Returns** [AeProject](/reference/sdk/models/a#AeProject): The project

## parseAepx {#parseAepx}

Parse an XML After Effects project (.aepx) into the same project model as `parseAep`.

::: code-group

```ts [TypeScript]
const result = AfterEffects.parseAepx();
const result = AfterEffects.parseAepx(options);
const result = AfterEffects.parseAepx(options, moreOptions);
```

```ts [WebAssembly]
const result = AfterEffects.parseAepx(options);
```

```csharp [C#]
var result = AfterEffects.ParseAepx();
var result = AfterEffects.ParseAepx(options);
var result = AfterEffects.ParseAepx(options, moreOptions);
```

```java [Java]
var result = AfterEffects.parseAepx();
var result = AfterEffects.parseAepx(options);
var result = AfterEffects.parseAepx(options, moreOptions);
```

```python [Python]
result = AfterEffects.parse_aepx()
result = AfterEffects.parse_aepx(options)
result = AfterEffects.parse_aepx(options, moreOptions)
```

```go [Go]
result, _, err := client.AfterEffects.ParseAepx(ctx, options.AeParseAepxOptions{})
```

```rust [Rust]
let result = AfterEffects::parse_aepx(AeParseAepxOptions::default())?;
```

```cpp [C++]
auto result = AfterEffects::parse_aepx();
auto result = AfterEffects::parse_aepx(options);
auto result = AfterEffects::parse_aepx(options, more_options);
```

:::

**Parameters** (the fields of `AeParseAepxOptions`)

| Name                                                                              | Type                                                               | Required | Description                                              |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null` |          | How keyframes are parsed (custom easing intensity, ...). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` \| `null`                                                 |          | The `.aepx` file path (used when `text` is absent).      |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)       | `string` \| `null`                                                 |          | The `.aepx` document text.                               |

**Returns** [AeProject](/reference/sdk/models/a#AeProject): The project

## parseDocument {#parseDocument}

Parse a binary `.aep` or XML `.aepx` after Effects project into its lossless document chunk tree, preserving opaque lists, pad bytes and the XMP trailer for round-trip writing.

::: code-group

```ts [TypeScript]
const result = AfterEffects.parseDocument();
const result = AfterEffects.parseDocument(bytes);
const result = AfterEffects.parseDocument(bytes, options);
```

```ts [WebAssembly]
const result = AfterEffects.parseDocument(options);
```

```csharp [C#]
var result = AfterEffects.ParseDocument();
var result = AfterEffects.ParseDocument(bytes);
var result = AfterEffects.ParseDocument(bytes, options);
```

```java [Java]
var result = AfterEffects.parseDocument();
var result = AfterEffects.parseDocument(bytes);
var result = AfterEffects.parseDocument(bytes, options);
```

```python [Python]
result = AfterEffects.parse_document()
result = AfterEffects.parse_document(bytes)
result = AfterEffects.parse_document(bytes, options)
```

```go [Go]
result, _, err := client.AfterEffects.ParseDocument(ctx, options.AeDocumentParseOptions{})
```

```rust [Rust]
let result = AfterEffects::parse_document(AeDocumentParseOptions::default())?;
```

```cpp [C++]
auto result = AfterEffects::parse_document();
auto result = AfterEffects::parse_document(bytes);
auto result = AfterEffects::parse_document(bytes, options);
```

:::

**Parameters** (the fields of `AeDocumentParseOptions`)

| Name                                                                            | Type                                                                   | Required | Description                                                          |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go)   | `integer`[]                                                            |          | The file bytes.                                                      |
| `format` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Format` (C#, Go) | [AeDocumentFormat](/reference/sdk/models/a#AeDocumentFormat) \| `null` |          | The format; inferred from the path extension or content when absent. |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` \| `null`                                                     |          | The file path (used when `bytes` is empty).                          |

**Returns** [AeDocument](/reference/sdk/models/a#AeDocument): The lossless document

## parseLive {#parseLive}

Build the project model from the rows of a live After Effects extraction (the compositions, layers and keyframes tables of a project database).

::: code-group

```ts [TypeScript]
const result = AfterEffects.parseLive(snapshot);
const result = AfterEffects.parseLive(snapshot, options);
```

```ts [WebAssembly]
const result = AfterEffects.parseLive(options);
```

```csharp [C#]
var result = AfterEffects.ParseLive(snapshot);
var result = AfterEffects.ParseLive(snapshot, options);
```

```java [Java]
var result = AfterEffects.parseLive(snapshot);
var result = AfterEffects.parseLive(snapshot, options);
```

```python [Python]
result = AfterEffects.parse_live(snapshot)
result = AfterEffects.parse_live(snapshot, options)
```

```go [Go]
result, _, err := client.AfterEffects.ParseLive(ctx, options.AeParseLiveOptions{Snapshot: snapshot})
```

```rust [Rust]
let result = AfterEffects::parse_live(AeParseLiveOptions::new(snapshot))?;
```

```cpp [C++]
auto result = AfterEffects::parse_live(snapshot);
auto result = AfterEffects::parse_live(snapshot, options);
```

:::

**Parameters** (the fields of `AeParseLiveOptions`)

| Name                                                                                    | Type                                                                   | Required | Description                                                                                                                                      |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enrichment` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Enrichment` (C#, Go) | [AeLiveEnrichment](/reference/sdk/models/a#AeLiveEnrichment) \| `null` |          | An optional static `.aep`/`.aepx` project used to fill missing structural metadata and act as a differential oracle; live values and timing win. |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null`     |          | How keyframes are parsed (custom easing intensity, ...).                                                                                         |
| `snapshot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Snapshot` (C#, Go)     | [AeLiveSnapshot](/reference/sdk/models/a#AeLiveSnapshot)               | yes      | The rows (from `Project.snapshotAe` or a live extraction).                                                                                       |

**Returns** [AeProject](/reference/sdk/models/a#AeProject): The project

## toLiveSnapshot {#toLiveSnapshot}

Convert a project into the rows of a live After Effects extraction (the inverse of `parseLive`): compositions, layers, keyframes, effects, expressions, markers, masks, mattes, cameras, lights, solids, shapes and text. Every layer is written, hidden and unsupported kinds included, so `parseLive` rebuilds the same project and the bake decides what to draw. Give a `.aep` `path` or `bytes` to parse and convert in one call.

::: code-group

```ts [TypeScript]
const result = AfterEffects.toLiveSnapshot();
const result = AfterEffects.toLiveSnapshot(bytes);
const result = AfterEffects.toLiveSnapshot(bytes, options);
```

```ts [WebAssembly]
const result = AfterEffects.toLiveSnapshot(options);
```

```csharp [C#]
var result = AfterEffects.ToLiveSnapshot();
var result = AfterEffects.ToLiveSnapshot(bytes);
var result = AfterEffects.ToLiveSnapshot(bytes, options);
```

```java [Java]
var result = AfterEffects.toLiveSnapshot();
var result = AfterEffects.toLiveSnapshot(bytes);
var result = AfterEffects.toLiveSnapshot(bytes, options);
```

```python [Python]
result = AfterEffects.to_live_snapshot()
result = AfterEffects.to_live_snapshot(bytes)
result = AfterEffects.to_live_snapshot(bytes, options)
```

```go [Go]
result, _, err := client.AfterEffects.ToLiveSnapshot(ctx, options.AeToLiveSnapshotOptions{})
```

```rust [Rust]
let result = AfterEffects::to_live_snapshot(AeToLiveSnapshotOptions::default())?;
```

```cpp [C++]
auto result = AfterEffects::to_live_snapshot();
auto result = AfterEffects::to_live_snapshot(bytes);
auto result = AfterEffects::to_live_snapshot(bytes, options);
```

:::

**Parameters** (the fields of `AeToLiveSnapshotOptions`)

| Name                                                                                | Type                                                                             | Required | Description                                                                                                                                                                           |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go)       | `integer`[]                                                                      |          | The `.aep` file bytes (used when `project` is absent).                                                                                                                                |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)   | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null`               |          | How the `.aep` is parsed (custom easing intensity, project root, ...).                                                                                                                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)         | `string` \| `null`                                                               |          | The `.aep` file path (used when `project` is absent and `bytes` is empty).                                                                                                            |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)   | [AeProject](/reference/sdk/models/a#AeProject) \| `null`                         |          | A parsed project (from `parseAep`, `parseAepx` or `parseLive`). Give `path` or `bytes` instead to parse a `.aep` and convert it in one call, without the project leaving the toolkit. |
| `snapshot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Snapshot` (C#, Go) | [AeLiveSnapshotOptions](/reference/sdk/models/a#AeLiveSnapshotOptions) \| `null` |          | Which compositions and layers are written.                                                                                                                                            |

**Returns** [AeLiveSnapshotExport](/reference/sdk/models/a#AeLiveSnapshotExport): The rows, the written compositions and the left-out layers

## writeAep {#writeAep}

Write an After Effects document chunk tree as a binary `.aep` RIFX container, optionally to a file path.

::: code-group

```ts [TypeScript]
const result = AfterEffects.writeAep(document);
const result = AfterEffects.writeAep(document, options);
```

```ts [WebAssembly]
const result = AfterEffects.writeAep(options);
```

```csharp [C#]
var result = AfterEffects.WriteAep(document);
var result = AfterEffects.WriteAep(document, options);
```

```java [Java]
var result = AfterEffects.writeAep(document);
var result = AfterEffects.writeAep(document, options);
```

```python [Python]
result = AfterEffects.write_aep(document)
result = AfterEffects.write_aep(document, options)
```

```go [Go]
result, _, err := client.AfterEffects.WriteAep(ctx, options.AeWriteDocumentOptions{Document: document})
```

```rust [Rust]
let result = AfterEffects::write_aep(AeWriteDocumentOptions::new(document))?;
```

```cpp [C++]
auto result = AfterEffects::write_aep(document);
auto result = AfterEffects::write_aep(document, options);
```

:::

**Parameters** (the fields of `AeWriteDocumentOptions`)

| Name                                                                                                        | Type                                             | Required | Description                                                       |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `allowLosses` (TypeScript, WebAssembly, Java, Python) · `AllowLosses` (C#, Go) · `allow_losses` (Rust, C++) | `boolean`                                        |          | Write even when the target format reports losses (default false). |
| `document` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Document` (C#, Go)                         | [AeDocument](/reference/sdk/models/a#AeDocument) | yes      | The document to serialise.                                        |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string` \| `null`                               |          | Optional file path to write the bytes to as well.                 |

**Returns** [AeWriteResult](/reference/sdk/models/a#AeWriteResult): The written bytes and loss report

## writeAepx {#writeAepx}

Write an After Effects document chunk tree as `.aepx` XML. Refuses lossy output unless `allowLosses` is true, and reports anything XML cannot represent.

::: code-group

```ts [TypeScript]
const result = AfterEffects.writeAepx(document);
const result = AfterEffects.writeAepx(document, options);
```

```ts [WebAssembly]
const result = AfterEffects.writeAepx(options);
```

```csharp [C#]
var result = AfterEffects.WriteAepx(document);
var result = AfterEffects.WriteAepx(document, options);
```

```java [Java]
var result = AfterEffects.writeAepx(document);
var result = AfterEffects.writeAepx(document, options);
```

```python [Python]
result = AfterEffects.write_aepx(document)
result = AfterEffects.write_aepx(document, options)
```

```go [Go]
result, _, err := client.AfterEffects.WriteAepx(ctx, options.AeWriteDocumentOptions{Document: document})
```

```rust [Rust]
let result = AfterEffects::write_aepx(AeWriteDocumentOptions::new(document))?;
```

```cpp [C++]
auto result = AfterEffects::write_aepx(document);
auto result = AfterEffects::write_aepx(document, options);
```

:::

**Parameters** (the fields of `AeWriteDocumentOptions`)

| Name                                                                                                        | Type                                             | Required | Description                                                       |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `allowLosses` (TypeScript, WebAssembly, Java, Python) · `AllowLosses` (C#, Go) · `allow_losses` (Rust, C++) | `boolean`                                        |          | Write even when the target format reports losses (default false). |
| `document` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Document` (C#, Go)                         | [AeDocument](/reference/sdk/models/a#AeDocument) | yes      | The document to serialise.                                        |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string` \| `null`                               |          | Optional file path to write the bytes to as well.                 |

**Returns** [AeWriteResult](/reference/sdk/models/a#AeWriteResult): The written bytes and loss report
