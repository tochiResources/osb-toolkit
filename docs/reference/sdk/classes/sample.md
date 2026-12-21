---
title: Sample
outline: [2]
---

# Sample

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                    | Summary                                                                                                                                                 |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [configure](#configure)   | Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information. |
| [create](#create)         | Create a sound sample on a target layer and return its handle.                                                                                          |
| [info](#info)             | Return a sample's path, time, volume and exclusion state.                                                                                               |
| [setExclude](#setExclude) | Set whether a sample is excluded from storyboard output.                                                                                                |
| [writeOsb](#writeOsb)     | Write a sample as its .osb line with optional export settings.                                                                                          |

## configure {#configure}

Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.

::: code-group

```ts [TypeScript]
const result = await sample.configure();
```

```ts [WebAssembly]
const result = sample.configure();
```

```csharp [C#]
var result = sample.Configure();
```

```java [Java]
var result = sample.configure();
```

```python [Python]
result = sample.configure()
```

```go [Go]
result, _, err := sample.Configure(ctx)
```

```rust [Rust]
let result = sample.configure()?;
```

```cpp [C++]
auto result = sample.configure();
```

:::

**Parameters**

| Name                                                                                                        | Type                                                         | Required | Description                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++) | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them). Either point of a pair may be left open: it then runs to the first or last command. Pairs are resolved into ordered, merged timespans. |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                           | `boolean` \| `null`                                          |          | Whether the sample is excluded from output.                                                                                                                                                                                                    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `integer`                                                    | yes      | The layer handle.                                                                                                                                                                                                                              |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)                             | `integer`                                                    | yes      | The sample handle.                                                                                                                                                                                                                             |

**Returns** [SampleInfo](/reference/sdk/models/s#SampleInfo): The configured sample information

## create {#create}

Create a sound sample on a target layer and return its handle.

::: code-group

```ts [TypeScript]
const result = await sample.create(path, time);
const result = await sample.create(path, time, volume);
const result = await sample.create(path, time, volume, layer);
```

```ts [WebAssembly]
const result = sample.create(options);
```

```csharp [C#]
var result = sample.Create(path, time);
var result = sample.Create(path, time, volume);
var result = sample.Create(path, time, volume, layer);
```

```java [Java]
var result = sample.create(path, time);
var result = sample.create(path, time, volume);
var result = sample.create(path, time, volume, layer);
```

```python [Python]
result = sample.create(path, time)
result = sample.create(path, time, volume)
result = sample.create(path, time, volume, layer)
```

```go [Go]
result, _, err := sample.Create(ctx, options.CreateSampleOptions{Path: path, Time: time})
```

```rust [Rust]
let result = sample.create(CreateSampleOptions::new(path, time))?;
```

```cpp [C++]
auto result = sample.create(path, time);
auto result = sample.create(path, time, volume);
auto result = sample.create(path, time, volume, layer);
```

:::

**Parameters** (the fields of `CreateSampleOptions`)

| Name                                                                                                        | Type                | Required | Description                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `string` \| `null`  |          | The target layer name.                                   |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null` |          | The target group handle (takes precedence over `layer`). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`            | yes      | The sample path (relative to the mapset).                |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                 | `number`            | yes      | The sample time in milliseconds.                         |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                             | `number` \| `null`  |          | The sample volume (`0..=100`).                           |

**Returns** [SampleHandle](/reference/sdk/models/s#SampleHandle): The created sample handle

## info {#info}

Return a sample's path, time, volume and exclusion state.

::: code-group

```ts [TypeScript]
const result = await sample.info();
```

```ts [WebAssembly]
const result = sample.info();
```

```csharp [C#]
var result = sample.Info();
```

```java [Java]
var result = sample.info();
```

```python [Python]
result = sample.info()
```

```go [Go]
result, _, err := sample.Info(ctx)
```

```rust [Rust]
let result = sample.info()?;
```

```cpp [C++]
auto result = sample.info();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go) | `integer` | yes      | The sample handle. |

**Returns** [SampleInfo](/reference/sdk/models/s#SampleInfo): The sample's state and identity

## setExclude {#setExclude}

Set whether a sample is excluded from storyboard output.

::: code-group

```ts [TypeScript]
const result = await sample.setExclude(exclude);
```

```ts [WebAssembly]
const result = sample.setExclude(options);
```

```csharp [C#]
var result = sample.SetExclude(exclude);
```

```java [Java]
var result = sample.setExclude(exclude);
```

```python [Python]
result = sample.set_exclude(exclude)
```

```go [Go]
result, _, err := sample.SetExclude(ctx, options.SampleExcludeOptions{Exclude: exclude})
```

```rust [Rust]
let result = sample.set_exclude(SampleExcludeOptions::new(exclude))?;
```

```cpp [C++]
auto result = sample.set_exclude(exclude);
```

:::

**Parameters** (the fields of `SampleExcludeOptions`)

| Name                                                                              | Type      | Required | Description                                 |
| --------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean` | yes      | Whether the sample is excluded from output. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | `integer` | yes      | The layer handle.                           |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)   | `integer` | yes      | The sample handle.                          |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The sample excluded flag was updated

## writeOsb {#writeOsb}

Write a sample as its .osb line with optional export settings.

::: code-group

```ts [TypeScript]
const result = await sample.writeOsb();
const result = await sample.writeOsb(exportSettings);
```

```ts [WebAssembly]
const result = sample.writeOsb(options);
```

```csharp [C#]
var result = sample.WriteOsb();
var result = sample.WriteOsb(exportSettings);
```

```java [Java]
var result = sample.writeOsb();
var result = sample.writeOsb(exportSettings);
```

```python [Python]
result = sample.write_osb()
result = sample.write_osb(exportSettings)
```

```go [Go]
result, _, err := sample.WriteOsb(ctx, options.SampleWriteOsbOptions{})
```

```rust [Rust]
let result = sample.write_osb(SampleWriteOsbOptions::default())?;
```

```cpp [C++]
auto result = sample.write_osb();
auto result = sample.write_osb(export_settings);
```

:::

**Parameters** (the fields of `SampleWriteOsbOptions`)

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                        | `integer`                                                          | yes      | The layer handle.                |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)                                      | `integer`                                                          | yes      | The sample handle.               |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The sample's `.osb` line
