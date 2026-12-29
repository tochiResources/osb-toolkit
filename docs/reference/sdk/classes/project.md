---
title: Project
outline: [2]
---

# Project

A library class: its methods are called on the class itself.

| Method                          | Summary                                                                                                                                            |
| ------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| [clearData](#clearData)         | Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.                             |
| [list](#list)                   | List a project archive's entries without extracting them.                                                                                          |
| [open](#open)                   | Open a project folder: its manifest, asset files and whether its database exists.                                                                  |
| [pack](#pack)                   | Pack files into a gzipped project archive.                                                                                                         |
| [packFolder](#packFolder)       | Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.            |
| [parseManifest](#parseManifest) | Parse project manifest YAML; unknown fields are kept verbatim.                                                                                     |
| [setExtension](#setExtension)   | Set (or with `null` remove) an adapter's data in a manifest's `extensions`.                                                                        |
| [snapshotAe](#snapshotAe)       | Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only). |
| [unpack](#unpack)               | Unpack a project archive's files (unsafe paths are rejected).                                                                                      |
| [unpackFolder](#unpackFolder)   | Extract a project archive (bytes or file) into a folder and return its manifest.                                                                   |
| [writeManifest](#writeManifest) | Write a project manifest as YAML.                                                                                                                  |

## clearData {#clearData}

Delete the rows of every table in a project's database except those in `keep`, then compact the file. The tables stay.

::: code-group

```ts [TypeScript]
const result = Project.clearData(root);
const result = Project.clearData(root, options);
```

```ts [WebAssembly]
const result = Project.clearData(options);
```

```csharp [C#]
var result = Project.ClearData(root);
var result = Project.ClearData(root, options);
```

```java [Java]
var result = Project.clearData(root);
var result = Project.clearData(root, options);
```

```python [Python]
result = Project.clear_data(root)
result = Project.clear_data(root, options)
```

```go [Go]
result, _, err := client.Project.ClearData(ctx, options.ProjectClearDataOptions{Root: root})
```

```rust [Rust]
let result = Project::clear_data(ProjectClearDataOptions::new(root))?;
```

```cpp [C++]
auto result = Project::clear_data(root);
auto result = Project::clear_data(root, options);
```

:::

**Parameters** (the fields of `ProjectClearDataOptions`)

| Name                                                                                                           | Type               | Required | Description                                                                |
| -------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------------- |
| `keep` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keep` (C#, Go)                                    | `string`[]         |          | Tables to leave untouched (ignoring ASCII case), such as a settings table. |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null` |          | The manifest file name (`osbp.yaml` by default).                           |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                                    | `string`           | yes      | The project root.                                                          |

**Returns** [ProjectClearDataResult](/reference/sdk/models/p#ProjectClearDataResult): What was removed

## list {#list}

List a project archive's entries without extracting them.

::: code-group

```ts [TypeScript]
const result = Project.list(bytes);
```

```ts [WebAssembly]
const result = Project.list(options);
```

```csharp [C#]
var result = Project.List(bytes);
```

```java [Java]
var result = Project.list(bytes);
```

```python [Python]
result = Project.list(bytes)
```

```go [Go]
result, _, err := client.Project.List(ctx, options.ProjectBytesOptions{Bytes: bytes})
```

```rust [Rust]
let result = Project::list(ProjectBytesOptions::new(bytes))?;
```

```cpp [C++]
auto result = Project::list(bytes);
```

:::

**Parameters** (the fields of `ProjectBytesOptions`)

| Name                                                                          | Type        | Required | Description        |
| ----------------------------------------------------------------------------- | ----------- | -------- | ------------------ |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go) | `integer`[] | yes      | The archive bytes. |

**Returns** [ProjectArchiveListing](/reference/sdk/models/p#ProjectArchiveListing): The entries

## open {#open}

Open a project folder: its manifest, asset files and whether its database exists.

::: code-group

```ts [TypeScript]
const result = Project.open(root);
const result = Project.open(root, options);
```

```ts [WebAssembly]
const result = Project.open(options);
```

```csharp [C#]
var result = Project.Open(root);
var result = Project.Open(root, options);
```

```java [Java]
var result = Project.open(root);
var result = Project.open(root, options);
```

```python [Python]
result = Project.open(root)
result = Project.open(root, options)
```

```go [Go]
result, _, err := client.Project.Open(ctx, options.ProjectFolderOptions{Root: root})
```

```rust [Rust]
let result = Project::open(ProjectFolderOptions::new(root))?;
```

```cpp [C++]
auto result = Project::open(root);
auto result = Project::open(root, options);
```

:::

**Parameters** (the fields of `ProjectFolderOptions`)

| Name                                                                                                           | Type               | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------ |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null` |          | The manifest file name (`osbp.yaml` by default). |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                                    | `string`           | yes      | The project root.                                |

**Returns** [ProjectInfo](/reference/sdk/models/p#ProjectInfo): The project

## pack {#pack}

Pack files into a gzipped project archive.

::: code-group

```ts [TypeScript]
const result = Project.pack(entries);
const result = Project.pack(entries, options);
```

```ts [WebAssembly]
const result = Project.pack(options);
```

```csharp [C#]
var result = Project.Pack(entries);
var result = Project.Pack(entries, options);
```

```java [Java]
var result = Project.pack(entries);
var result = Project.pack(entries, options);
```

```python [Python]
result = Project.pack(entries)
result = Project.pack(entries, options)
```

```go [Go]
result, _, err := client.Project.Pack(ctx, options.ProjectPackOptions{Entries: entries})
```

```rust [Rust]
let result = Project::pack(ProjectPackOptions::new(entries))?;
```

```cpp [C++]
auto result = Project::pack(entries);
auto result = Project::pack(entries, options);
```

:::

**Parameters** (the fields of `ProjectPackOptions`)

| Name                                                                              | Type                                                   | Required | Description                      |
| --------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | -------------------------------- |
| `entries` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Entries` (C#, Go) | [ArchiveEntry](/reference/sdk/models/a#ArchiveEntry)[] | yes      | The files to archive.            |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)     | `integer` \| `null`                                    |          | The gzip level (0-9, default 6). |

**Returns** [ProjectArchive](/reference/sdk/models/p#ProjectArchive): The archive

## packFolder {#packFolder}

Pack a project folder (manifest, database and assets, plus extra files) into an archive, returning its bytes or writing it to `output`.

::: code-group

```ts [TypeScript]
const result = Project.packFolder(root);
const result = Project.packFolder(root, options);
```

```ts [WebAssembly]
const result = Project.packFolder(options);
```

```csharp [C#]
var result = Project.PackFolder(root);
var result = Project.PackFolder(root, options);
```

```java [Java]
var result = Project.packFolder(root);
var result = Project.packFolder(root, options);
```

```python [Python]
result = Project.pack_folder(root)
result = Project.pack_folder(root, options)
```

```go [Go]
result, _, err := client.Project.PackFolder(ctx, options.ProjectPackFolderOptions{Root: root})
```

```rust [Rust]
let result = Project::pack_folder(ProjectPackFolderOptions::new(root))?;
```

```cpp [C++]
auto result = Project::pack_folder(root);
auto result = Project::pack_folder(root, options);
```

:::

**Parameters** (the fields of `ProjectPackFolderOptions`)

| Name                                                                                                           | Type                                                   | Required | Description                                                                                                                                                                         |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `extraEntries` (TypeScript, WebAssembly, Java, Python) · `ExtraEntries` (C#, Go) · `extra_entries` (Rust, C++) | [ArchiveEntry](/reference/sdk/models/a#ArchiveEntry)[] |          | Extra files (e.g. the After Effects project), replacing collected files with the same path.                                                                                         |
| `extraFiles` (TypeScript, WebAssembly, Java, Python) · `ExtraFiles` (C#, Go) · `extra_files` (Rust, C++)       | [ArchiveFile](/reference/sdk/models/a#ArchiveFile)[]   |          | Extra files read from disk (e.g. a large After Effects project), so their bytes are not sent with the request. They replace collected files and `extra_entries` with the same path. |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)                                  | `integer` \| `null`                                    |          | The gzip level (0-9, default 6).                                                                                                                                                    |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null`                                     |          | The manifest file name (`osbp.yaml` by default).                                                                                                                                    |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                | `string` \| `null`                                     |          | Write the archive to this file instead of returning its bytes.                                                                                                                      |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                                    | `string`                                               | yes      | The project root.                                                                                                                                                                   |

**Returns** [ProjectArchive](/reference/sdk/models/p#ProjectArchive): The archive

## parseManifest {#parseManifest}

Parse project manifest YAML; unknown fields are kept verbatim.

::: code-group

```ts [TypeScript]
const result = Project.parseManifest(text);
```

```ts [WebAssembly]
const result = Project.parseManifest(options);
```

```csharp [C#]
var result = Project.ParseManifest(text);
```

```java [Java]
var result = Project.parseManifest(text);
```

```python [Python]
result = Project.parse_manifest(text)
```

```go [Go]
result, _, err := client.Project.ParseManifest(ctx, options.TextRequestOptions{Text: text})
```

```rust [Rust]
let result = Project::parse_manifest(TextRequestOptions::new(text))?;
```

```cpp [C++]
auto result = Project::parse_manifest(text);
```

:::

**Parameters** (the fields of `TextRequestOptions`)

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

**Returns** [ProjectManifest](/reference/sdk/models/p#ProjectManifest): The manifest

## setExtension {#setExtension}

Set (or with `null` remove) an adapter's data in a manifest's `extensions`.

::: code-group

```ts [TypeScript]
const result = Project.setExtension(manifest, adapterId, value);
```

```ts [WebAssembly]
const result = Project.setExtension(options);
```

```csharp [C#]
var result = Project.SetExtension(manifest, adapterId, value);
```

```java [Java]
var result = Project.setExtension(manifest, adapterId, value);
```

```python [Python]
result = Project.set_extension(manifest, adapterId, value)
```

```go [Go]
result, _, err := client.Project.SetExtension(ctx, options.ProjectSetExtensionOptions{AdapterId: adapterId, Manifest: manifest, Value: value})
```

```rust [Rust]
let result = Project::set_extension(ProjectSetExtensionOptions::new(adapter_id, manifest, value))?;
```

```cpp [C++]
auto result = Project::set_extension(manifest, adapter_id, value);
```

:::

**Parameters** (the fields of `ProjectSetExtensionOptions`)

| Name                                                                                                  | Type                                                       | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------- |
| `adapterId` (TypeScript, WebAssembly, Java, Python) · `AdapterId` (C#, Go) · `adapter_id` (Rust, C++) | `string`                                                   | yes      | The adapter id.                         |
| `manifest` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Manifest` (C#, Go)                   | [ProjectManifest](/reference/sdk/models/p#ProjectManifest) | yes      | The manifest.                           |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)                         | `object`                                                   | yes      | The adapter's data (`null` removes it). |

**Returns** [ProjectManifest](/reference/sdk/models/p#ProjectManifest): The manifest

## snapshotAe {#snapshotAe}

Read the live-extraction rows (compositions, layers, keyframes) of a project folder's database, for `AfterEffects.parseLive` (native builds only).

::: code-group

```ts [TypeScript]
const result = Project.snapshotAe(root);
const result = Project.snapshotAe(root, options);
```

```ts [WebAssembly]
const result = Project.snapshotAe(options);
```

```csharp [C#]
var result = Project.SnapshotAe(root);
var result = Project.SnapshotAe(root, options);
```

```java [Java]
var result = Project.snapshotAe(root);
var result = Project.snapshotAe(root, options);
```

```python [Python]
result = Project.snapshot_ae(root)
result = Project.snapshot_ae(root, options)
```

```go [Go]
result, _, err := client.Project.SnapshotAe(ctx, options.ProjectFolderOptions{Root: root})
```

```rust [Rust]
let result = Project::snapshot_ae(ProjectFolderOptions::new(root))?;
```

```cpp [C++]
auto result = Project::snapshot_ae(root);
auto result = Project::snapshot_ae(root, options);
```

:::

**Parameters** (the fields of `ProjectFolderOptions`)

| Name                                                                                                           | Type               | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------ |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null` |          | The manifest file name (`osbp.yaml` by default). |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                                    | `string`           | yes      | The project root.                                |

**Returns** [AeLiveSnapshot](/reference/sdk/models/a#AeLiveSnapshot): The rows

## unpack {#unpack}

Unpack a project archive's files (unsafe paths are rejected).

::: code-group

```ts [TypeScript]
const result = Project.unpack(bytes);
```

```ts [WebAssembly]
const result = Project.unpack(options);
```

```csharp [C#]
var result = Project.Unpack(bytes);
```

```java [Java]
var result = Project.unpack(bytes);
```

```python [Python]
result = Project.unpack(bytes)
```

```go [Go]
result, _, err := client.Project.Unpack(ctx, options.ProjectBytesOptions{Bytes: bytes})
```

```rust [Rust]
let result = Project::unpack(ProjectBytesOptions::new(bytes))?;
```

```cpp [C++]
auto result = Project::unpack(bytes);
```

:::

**Parameters** (the fields of `ProjectBytesOptions`)

| Name                                                                          | Type        | Required | Description        |
| ----------------------------------------------------------------------------- | ----------- | -------- | ------------------ |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go) | `integer`[] | yes      | The archive bytes. |

**Returns** [ProjectArchiveEntries](/reference/sdk/models/p#ProjectArchiveEntries): The files

## unpackFolder {#unpackFolder}

Extract a project archive (bytes or file) into a folder and return its manifest.

::: code-group

```ts [TypeScript]
const result = Project.unpackFolder(target);
const result = Project.unpackFolder(target, options);
```

```ts [WebAssembly]
const result = Project.unpackFolder(options);
```

```csharp [C#]
var result = Project.UnpackFolder(target);
var result = Project.UnpackFolder(target, options);
```

```java [Java]
var result = Project.unpackFolder(target);
var result = Project.unpackFolder(target, options);
```

```python [Python]
result = Project.unpack_folder(target)
result = Project.unpack_folder(target, options)
```

```go [Go]
result, _, err := client.Project.UnpackFolder(ctx, options.ProjectUnpackFolderOptions{Target: target})
```

```rust [Rust]
let result = Project::unpack_folder(ProjectUnpackFolderOptions::new(target))?;
```

```cpp [C++]
auto result = Project::unpack_folder(target);
auto result = Project::unpack_folder(target, options);
```

:::

**Parameters** (the fields of `ProjectUnpackFolderOptions`)

| Name                                                                                                           | Type               | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------ |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go)                                  | `integer`[]        |          | The archive bytes (used when `path` is absent).  |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null` |          | The manifest file name (`osbp.yaml` by default). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                    | `string` \| `null` |          | The archive file.                                |
| `target` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Target` (C#, Go)                                | `string`           | yes      | The folder to extract into.                      |

**Returns** [ProjectManifest](/reference/sdk/models/p#ProjectManifest): The manifest

## writeManifest {#writeManifest}

Write a project manifest as YAML.

::: code-group

```ts [TypeScript]
const result = Project.writeManifest(manifest);
```

```ts [WebAssembly]
const result = Project.writeManifest(options);
```

```csharp [C#]
var result = Project.WriteManifest(manifest);
```

```java [Java]
var result = Project.writeManifest(manifest);
```

```python [Python]
result = Project.write_manifest(manifest)
```

```go [Go]
result, _, err := client.Project.WriteManifest(ctx, options.ProjectManifestOptions{Manifest: manifest})
```

```rust [Rust]
let result = Project::write_manifest(ProjectManifestOptions::new(manifest))?;
```

```cpp [C++]
auto result = Project::write_manifest(manifest);
```

:::

**Parameters** (the fields of `ProjectManifestOptions`)

| Name                                                                                | Type                                                       | Required | Description   |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------- |
| `manifest` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Manifest` (C#, Go) | [ProjectManifest](/reference/sdk/models/p#ProjectManifest) | yes      | The manifest. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The YAML
