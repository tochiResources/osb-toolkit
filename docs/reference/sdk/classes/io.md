---
title: IO
outline: [2]
---

# IO

A library class: its methods are called on the class itself.

| Method                                  | Summary                                                                                                                                                                                                           |
| --------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [absolute](#absolute)                   | Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.                        |
| [append](#append)                       | Append bytes to a file, creating it when missing.                                                                                                                                                                 |
| [appendString](#appendString)           | Append UTF-8 text to a file, creating it when missing.                                                                                                                                                            |
| [copy](#copy)                           | Copy a file from one path to another.                                                                                                                                                                             |
| [createDirAll](#createDirAll)           | Create a directory and any missing parents.                                                                                                                                                                       |
| [environment](#environment)             | Detect the host environment the filesystem bridge is running in.                                                                                                                                                  |
| [exists](#exists)                       | Whether a path exists.                                                                                                                                                                                            |
| [exportOsb](#exportOsb)                 | Re-export .osb storyboard text using the requested writer settings.                                                                                                                                               |
| [exportOsu](#exportOsu)                 | Serialize a beatmap model back to .osu text.                                                                                                                                                                      |
| [exportOsz](#exportOsz)                 | Pack the listed files into an .osz archive and return its manifest.                                                                                                                                               |
| [exportStoryboard](#exportStoryboard)   | Export a storyboard model to .osb text using the requested writer settings.                                                                                                                                       |
| [fileSize](#fileSize)                   | Return the size of a file in bytes.                                                                                                                                                                               |
| [importOsb](#importOsb)                 | Read a .osb storyboard file and parse it into the typed storyboard model.                                                                                                                                         |
| [importOsu](#importOsu)                 | Read a .osu beatmap file and parse it into the typed beatmap model.                                                                                                                                               |
| [importOsz](#importOsz)                 | Extract an .osz archive into a directory and return its manifest.                                                                                                                                                 |
| [injectOsuEvents](#injectOsuEvents)     | Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.                                                        |
| [installGlobalHost](#installGlobalHost) | Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.                                                                                          |
| [isDir](#isDir)                         | Whether a path is a directory.                                                                                                                                                                                    |
| [isFile](#isFile)                       | Whether a path is a regular file.                                                                                                                                                                                 |
| [list](#list)                           | List a directory's entry names, sorted.                                                                                                                                                                           |
| [listEntries](#listEntries)             | List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.                                                                                                               |
| [modifiedTime](#modifiedTime)           | Return when a file or directory was last modified, in milliseconds since the Unix epoch.                                                                                                                          |
| [read](#read)                           | Read a file into a byte array.                                                                                                                                                                                    |
| [readString](#readString)               | Read a file into a UTF-8 string.                                                                                                                                                                                  |
| [removeDir](#removeDir)                 | Remove an empty directory.                                                                                                                                                                                        |
| [removeDirAll](#removeDirAll)           | Remove a directory and everything inside it.                                                                                                                                                                      |
| [removeFile](#removeFile)               | Remove a file.                                                                                                                                                                                                    |
| [rename](#rename)                       | Rename or move a file from one path to another.                                                                                                                                                                   |
| [setModifiedTime](#setModifiedTime)     | Set when a file was last modified, in milliseconds since the Unix epoch (default: now).                                                                                                                           |
| [stat](#stat)                           | Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. |
| [touch](#touch)                         | Create a file when it is missing, then set its modification time to now.                                                                                                                                          |
| [write](#write)                         | Write bytes to a file and return whether the content was written, the written content and resolved path.                                                                                                          |
| [writeString](#writeString)             | Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.                                                                                                 |

## absolute {#absolute}

Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.

::: code-group

```ts [TypeScript]
const result = await IO.absolute(path);
```

```csharp [C#]
var result = IO.Absolute(path);
```

```java [Java]
var result = IO.absolute(path);
```

```python [Python]
result = IO.absolute(path)
```

```go [Go]
result, _, err := client.IO.Absolute(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::absolute(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::absolute(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The absolute path

## append {#append}

Append bytes to a file, creating it when missing.

::: code-group

```ts [TypeScript]
const result = await IO.append(path, content);
```

```csharp [C#]
var result = IO.Append(path, content);
```

```java [Java]
var result = IO.append(path, content);
```

```python [Python]
result = IO.append(path, content)
```

```go [Go]
result, _, err := client.IO.Append(ctx, options.IoWriteOptions{Content: content, Path: path})
```

```rust [Rust]
let result = IO::append(IoWriteOptions::new(content, path))?;
```

```cpp [C++]
auto result = IO::append(path, content);
```

:::

**Parameters** (the fields of `IoWriteOptions`)

| Name                                                                 | Type        | Required | Description                |
| -------------------------------------------------------------------- | ----------- | -------- | -------------------------- |
| `content` (TypeScript, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to write.        |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`    | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The bytes were appended

## appendString {#appendString}

Append UTF-8 text to a file, creating it when missing.

::: code-group

```ts [TypeScript]
const result = await IO.appendString(path, content);
```

```csharp [C#]
var result = IO.AppendString(path, content);
```

```java [Java]
var result = IO.appendString(path, content);
```

```python [Python]
result = IO.append_string(path, content)
```

```go [Go]
result, _, err := client.IO.AppendString(ctx, options.IoWriteTextOptions{Content: content, Path: path})
```

```rust [Rust]
let result = IO::append_string(IoWriteTextOptions::new(content, path))?;
```

```cpp [C++]
auto result = IO::append_string(path, content);
```

:::

**Parameters** (the fields of `IoWriteTextOptions`)

| Name                                                                 | Type     | Required | Description                |
| -------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `content` (TypeScript, Java, Python, Rust, C++) · `Content` (C#, Go) | `string` | yes      | The UTF-8 text to write.   |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The text was appended

## copy {#copy}

Copy a file from one path to another.

::: code-group

```ts [TypeScript]
const result = await IO.copy(from, to);
```

```csharp [C#]
var result = IO.Copy(from, to);
```

```java [Java]
var result = IO.copy(from, to);
```

```python [Python]
result = IO.copy(from, to)
```

```go [Go]
result, _, err := client.IO.Copy(ctx, options.IoTransferOptions{From: from, To: to})
```

```rust [Rust]
let result = IO::copy(IoTransferOptions::new(from, to))?;
```

```cpp [C++]
auto result = IO::copy(from, to);
```

:::

**Parameters** (the fields of `IoTransferOptions`)

| Name                                                           | Type     | Required | Description           |
| -------------------------------------------------------------- | -------- | -------- | --------------------- |
| `from` (TypeScript, Java, Python, Rust, C++) · `From` (C#, Go) | `string` | yes      | The source path.      |
| `to` (TypeScript, Java, Python, Rust, C++) · `To` (C#, Go)     | `string` | yes      | The destination path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was copied

## createDirAll {#createDirAll}

Create a directory and any missing parents.

::: code-group

```ts [TypeScript]
const result = await IO.createDirAll(path);
```

```csharp [C#]
var result = IO.CreateDirAll(path);
```

```java [Java]
var result = IO.createDirAll(path);
```

```python [Python]
result = IO.create_dir_all(path)
```

```go [Go]
result, _, err := client.IO.CreateDirAll(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::create_dir_all(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::create_dir_all(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was created

## environment {#environment}

Detect the host environment the filesystem bridge is running in.

::: code-group

```ts [TypeScript]
const result = await IO.environment();
```

```csharp [C#]
var result = IO.Environment();
```

```java [Java]
var result = IO.environment();
```

```python [Python]
result = IO.environment()
```

```go [Go]
result, _, err := client.IO.Environment(ctx)
```

```rust [Rust]
let result = IO::environment()?;
```

```cpp [C++]
auto result = IO::environment();
```

:::

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The detected host environment name

## exists {#exists}

Whether a path exists.

::: code-group

```ts [TypeScript]
const result = await IO.exists(path);
```

```csharp [C#]
var result = IO.Exists(path);
```

```java [Java]
var result = IO.exists(path);
```

```python [Python]
result = IO.exists(path)
```

```go [Go]
result, _, err := client.IO.Exists(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::exists(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::exists(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path exists

## exportOsb {#exportOsb}

Re-export .osb storyboard text using the requested writer settings.

::: code-group

```ts [TypeScript]
const result = await IO.exportOsb(text);
const result = await IO.exportOsb(text, options);
```

```csharp [C#]
var result = IO.ExportOsb(text);
var result = IO.ExportOsb(text, options);
```

```java [Java]
var result = IO.exportOsb(text);
var result = IO.exportOsb(text, options);
```

```python [Python]
result = IO.export_osb(text)
result = IO.export_osb(text, options)
```

```go [Go]
result, _, err := client.IO.ExportOsb(ctx, options.ExportOsbOptions{Text: text})
```

```rust [Rust]
let result = IO::export_osb(ExportOsbOptions::new(text))?;
```

```cpp [C++]
auto result = IO::export_osb(text);
auto result = IO::export_osb(text, options);
```

:::

**Parameters** (the fields of `ExportOsbOptions`)

| Name                                                                                                    | Type                                                               | Required | Description                              |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ---------------------------------------- |
| `exportSettings` (TypeScript, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings.         |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | `string`                                                           | yes      | The `.osb` storyboard text to re-export. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The exported `.osb` text

## exportOsu {#exportOsu}

Serialize a beatmap model back to .osu text.

::: code-group

```ts [TypeScript]
const result = await IO.exportOsu(beatmap);
```

```csharp [C#]
var result = IO.ExportOsu(beatmap);
```

```java [Java]
var result = IO.exportOsu(beatmap);
```

```python [Python]
result = IO.export_osu(beatmap)
```

```go [Go]
result, _, err := client.IO.ExportOsu(ctx, options.ExportOsuOptions{Beatmap: beatmap})
```

```rust [Rust]
let result = IO::export_osu(ExportOsuOptions::new(beatmap))?;
```

```cpp [C++]
auto result = IO::export_osu(beatmap);
```

:::

**Parameters** (the fields of `ExportOsuOptions`)

| Name                                                                 | Type                                       | Required | Description               |
| -------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `beatmap` (TypeScript, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap to serialize. |

**Returns** [ExportOsuResult](/reference/sdk/models/e#ExportOsuResult): The serialized .osu text

## exportOsz {#exportOsz}

Pack the listed files into an .osz archive and return its manifest.

::: code-group

```ts [TypeScript]
const result = await IO.exportOsz(output, files);
```

```csharp [C#]
var result = IO.ExportOsz(output, files);
```

```java [Java]
var result = IO.exportOsz(output, files);
```

```python [Python]
result = IO.export_osz(output, files)
```

```go [Go]
result, _, err := client.IO.ExportOsz(ctx, options.OszExportOptions{Files: files, Output: output})
```

```rust [Rust]
let result = IO::export_osz(OszExportOptions::new(files, output))?;
```

```cpp [C++]
auto result = IO::export_osz(output, files);
```

:::

**Parameters** (the fields of `OszExportOptions`)

| Name                                                               | Type       | Required | Description                                                 |
| ------------------------------------------------------------------ | ---------- | -------- | ----------------------------------------------------------- |
| `files` (TypeScript, Java, Python, Rust, C++) · `Files` (C#, Go)   | `string`[] | yes      | The files to pack (they are stored under their base names). |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`   | yes      | The output `.osz` path.                                     |

**Returns** [OszManifest](/reference/sdk/models/o#OszManifest): The written archive manifest

## exportStoryboard {#exportStoryboard}

Export a storyboard model to .osb text using the requested writer settings.

::: code-group

```ts [TypeScript]
const result = await IO.exportStoryboard(storyboard);
const result = await IO.exportStoryboard(storyboard, options);
```

```csharp [C#]
var result = IO.ExportStoryboard(storyboard);
var result = IO.ExportStoryboard(storyboard, options);
```

```java [Java]
var result = IO.exportStoryboard(storyboard);
var result = IO.exportStoryboard(storyboard, options);
```

```python [Python]
result = IO.export_storyboard(storyboard)
result = IO.export_storyboard(storyboard, options)
```

```go [Go]
result, _, err := client.IO.ExportStoryboard(ctx, options.ExportStoryboardOptions{Storyboard: storyboard})
```

```rust [Rust]
let result = IO::export_storyboard(ExportStoryboardOptions::new(storyboard))?;
```

```cpp [C++]
auto result = IO::export_storyboard(storyboard);
auto result = IO::export_storyboard(storyboard, options);
```

:::

**Parameters** (the fields of `ExportStoryboardOptions`)

| Name                                                                                                    | Type                                                               | Required | Description                      |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `storyboard` (TypeScript, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard model to export.  |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The exported `.osb` text

## fileSize {#fileSize}

Return the size of a file in bytes.

::: code-group

```ts [TypeScript]
const result = await IO.fileSize(path);
```

```csharp [C#]
var result = IO.FileSize(path);
```

```java [Java]
var result = IO.fileSize(path);
```

```python [Python]
result = IO.file_size(path)
```

```go [Go]
result, _, err := client.IO.FileSize(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::file_size(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::file_size(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The file size in bytes

## importOsb {#importOsb}

Read a .osb storyboard file and parse it into the typed storyboard model.

::: code-group

```ts [TypeScript]
const result = await IO.importOsb(path);
```

```csharp [C#]
var result = IO.ImportOsb(path);
```

```java [Java]
var result = IO.importOsb(path);
```

```python [Python]
result = IO.import_osb(path)
```

```go [Go]
result, _, err := client.IO.ImportOsb(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::import_osb(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::import_osb(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The parsed storyboard

## importOsu {#importOsu}

Read a .osu beatmap file and parse it into the typed beatmap model.

::: code-group

```ts [TypeScript]
const result = await IO.importOsu(path);
```

```csharp [C#]
var result = IO.ImportOsu(path);
```

```java [Java]
var result = IO.importOsu(path);
```

```python [Python]
result = IO.import_osu(path)
```

```go [Go]
result, _, err := client.IO.ImportOsu(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::import_osu(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::import_osu(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [Beatmap](/reference/sdk/models/b#Beatmap): The parsed beatmap

## importOsz {#importOsz}

Extract an .osz archive into a directory and return its manifest.

::: code-group

```ts [TypeScript]
const result = await IO.importOsz(path, outputDir);
```

```csharp [C#]
var result = IO.ImportOsz(path, outputDir);
```

```java [Java]
var result = IO.importOsz(path, outputDir);
```

```python [Python]
result = IO.import_osz(path, outputDir)
```

```go [Go]
result, _, err := client.IO.ImportOsz(ctx, options.OszImportOptions{OutputDir: outputDir, Path: path})
```

```rust [Rust]
let result = IO::import_osz(OszImportOptions::new(output_dir, path))?;
```

```cpp [C++]
auto result = IO::import_osz(path, output_dir);
```

:::

**Parameters** (the fields of `OszImportOptions`)

| Name                                                                                     | Type     | Required | Description                    |
| ---------------------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `outputDir` (TypeScript, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++) | `string` | yes      | The directory to extract into. |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                           | `string` | yes      | The `.osz` path.               |

**Returns** [OszManifest](/reference/sdk/models/o#OszManifest): The extracted archive manifest

## injectOsuEvents {#injectOsuEvents}

Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.

::: code-group

```ts [TypeScript]
const result = await IO.injectOsuEvents(osu, storyboard);
const result = await IO.injectOsuEvents(osu, storyboard, layers);
const result = await IO.injectOsuEvents(osu, storyboard, layers, options);
```

```csharp [C#]
var result = IO.InjectOsuEvents(osu, storyboard);
var result = IO.InjectOsuEvents(osu, storyboard, layers);
var result = IO.InjectOsuEvents(osu, storyboard, layers, options);
```

```java [Java]
var result = IO.injectOsuEvents(osu, storyboard);
var result = IO.injectOsuEvents(osu, storyboard, layers);
var result = IO.injectOsuEvents(osu, storyboard, layers, options);
```

```python [Python]
result = IO.inject_osu_events(osu, storyboard)
result = IO.inject_osu_events(osu, storyboard, layers)
result = IO.inject_osu_events(osu, storyboard, layers, options)
```

```go [Go]
result, _, err := client.IO.InjectOsuEvents(ctx, options.InjectOsuEventsOptions{Osu: osu, Storyboard: storyboard})
```

```rust [Rust]
let result = IO::inject_osu_events(InjectOsuEventsOptions::new(osu, storyboard))?;
```

```cpp [C++]
auto result = IO::inject_osu_events(osu, storyboard);
auto result = IO::inject_osu_events(osu, storyboard, layers);
auto result = IO::inject_osu_events(osu, storyboard, layers, options);
```

:::

**Parameters** (the fields of `InjectOsuEventsOptions`)

| Name                                                                                                    | Type                                                               | Required | Description                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------- |
| `exportSettings` (TypeScript, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings.                                                            |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)                                      | [OsbLayer](/reference/sdk/models/o#OsbLayer)[]                     |          | Only the objects on these osu! layers (difficulty-specific layers); every layer when empty. |
| `osu` (TypeScript, Java, Python, Rust, C++) · `Osu` (C#, Go)                                            | `string`                                                           | yes      | The `.osu` file text.                                                                       |
| `storyboard` (TypeScript, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard whose events are written.                                                    |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The `.osu` text with the storyboard events

## installGlobalHost {#installGlobalHost}

Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.

::: code-group

```ts [TypeScript]
const result = await IO.installGlobalHost();
```

```csharp [C#]
var result = IO.InstallGlobalHost();
```

```java [Java]
var result = IO.installGlobalHost();
```

```python [Python]
result = IO.install_global_host()
```

```go [Go]
result, _, err := client.IO.InstallGlobalHost(ctx)
```

```rust [Rust]
let result = IO::install_global_host()?;
```

```cpp [C++]
auto result = IO::install_global_host();
```

:::

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The detected host environment name

## isDir {#isDir}

Whether a path is a directory.

::: code-group

```ts [TypeScript]
const result = await IO.isDir(path);
```

```csharp [C#]
var result = IO.IsDir(path);
```

```java [Java]
var result = IO.isDir(path);
```

```python [Python]
result = IO.is_dir(path)
```

```go [Go]
result, _, err := client.IO.IsDir(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::is_dir(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::is_dir(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path is a directory

## isFile {#isFile}

Whether a path is a regular file.

::: code-group

```ts [TypeScript]
const result = await IO.isFile(path);
```

```csharp [C#]
var result = IO.IsFile(path);
```

```java [Java]
var result = IO.isFile(path);
```

```python [Python]
result = IO.is_file(path)
```

```go [Go]
result, _, err := client.IO.IsFile(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::is_file(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::is_file(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path is a file

## list {#list}

List a directory's entry names, sorted.

::: code-group

```ts [TypeScript]
const result = await IO.list(path);
```

```csharp [C#]
var result = IO.List(path);
```

```java [Java]
var result = IO.list(path);
```

```python [Python]
result = IO.list(path)
```

```go [Go]
result, _, err := client.IO.List(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::list(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::list(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoListResult](/reference/sdk/models/i#IoListResult): The sorted directory entry names

## listEntries {#listEntries}

List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.

::: code-group

```ts [TypeScript]
const result = await IO.listEntries(path);
const result = await IO.listEntries(path, options);
```

```csharp [C#]
var result = IO.ListEntries(path);
var result = IO.ListEntries(path, options);
```

```java [Java]
var result = IO.listEntries(path);
var result = IO.listEntries(path, options);
```

```python [Python]
result = IO.list_entries(path)
result = IO.list_entries(path, options)
```

```go [Go]
result, _, err := client.IO.ListEntries(ctx, options.IoListEntriesOptions{Path: path})
```

```rust [Rust]
let result = IO::list_entries(IoListEntriesOptions::new(path))?;
```

```cpp [C++]
auto result = IO::list_entries(path);
auto result = IO::list_entries(path, options);
```

:::

**Parameters** (the fields of `IoListEntriesOptions`)

| Name                                                                     | Type                | Required | Description                                                          |
| ------------------------------------------------------------------------ | ------------------- | -------- | -------------------------------------------------------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)           | `string`            | yes      | The directory path.                                                  |
| `recursive` (TypeScript, Java, Python, Rust, C++) · `Recursive` (C#, Go) | `boolean` \| `null` |          | Whether to include everything below the directory (default `false`). |

**Returns** [IoListEntriesResult](/reference/sdk/models/i#IoListEntriesResult): The directory entries with their stats

## modifiedTime {#modifiedTime}

Return when a file or directory was last modified, in milliseconds since the Unix epoch.

::: code-group

```ts [TypeScript]
const result = await IO.modifiedTime(path);
```

```csharp [C#]
var result = IO.ModifiedTime(path);
```

```java [Java]
var result = IO.modifiedTime(path);
```

```python [Python]
result = IO.modified_time(path)
```

```go [Go]
result, _, err := client.IO.ModifiedTime(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::modified_time(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::modified_time(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The modification time in milliseconds since the Unix epoch

## read {#read}

Read a file into a byte array.

::: code-group

```ts [TypeScript]
const result = await IO.read(path);
```

```csharp [C#]
var result = IO.Read(path);
```

```java [Java]
var result = IO.read(path);
```

```python [Python]
result = IO.read(path)
```

```go [Go]
result, _, err := client.IO.Read(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::read(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::read(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoReadResult](/reference/sdk/models/i#IoReadResult): The file's bytes

## readString {#readString}

Read a file into a UTF-8 string.

::: code-group

```ts [TypeScript]
const result = await IO.readString(path);
```

```csharp [C#]
var result = IO.ReadString(path);
```

```java [Java]
var result = IO.readString(path);
```

```python [Python]
result = IO.read_string(path)
```

```go [Go]
result, _, err := client.IO.ReadString(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::read_string(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::read_string(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The file's UTF-8 text

## removeDir {#removeDir}

Remove an empty directory.

::: code-group

```ts [TypeScript]
const result = await IO.removeDir(path);
```

```csharp [C#]
var result = IO.RemoveDir(path);
```

```java [Java]
var result = IO.removeDir(path);
```

```python [Python]
result = IO.remove_dir(path)
```

```go [Go]
result, _, err := client.IO.RemoveDir(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::remove_dir(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::remove_dir(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was removed

## removeDirAll {#removeDirAll}

Remove a directory and everything inside it.

::: code-group

```ts [TypeScript]
const result = await IO.removeDirAll(path);
```

```csharp [C#]
var result = IO.RemoveDirAll(path);
```

```java [Java]
var result = IO.removeDirAll(path);
```

```python [Python]
result = IO.remove_dir_all(path)
```

```go [Go]
result, _, err := client.IO.RemoveDirAll(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::remove_dir_all(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::remove_dir_all(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was removed

## removeFile {#removeFile}

Remove a file.

::: code-group

```ts [TypeScript]
const result = await IO.removeFile(path);
```

```csharp [C#]
var result = IO.RemoveFile(path);
```

```java [Java]
var result = IO.removeFile(path);
```

```python [Python]
result = IO.remove_file(path)
```

```go [Go]
result, _, err := client.IO.RemoveFile(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::remove_file(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::remove_file(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was removed

## rename {#rename}

Rename or move a file from one path to another.

::: code-group

```ts [TypeScript]
const result = await IO.rename(from, to);
```

```csharp [C#]
var result = IO.Rename(from, to);
```

```java [Java]
var result = IO.rename(from, to);
```

```python [Python]
result = IO.rename(from, to)
```

```go [Go]
result, _, err := client.IO.Rename(ctx, options.IoTransferOptions{From: from, To: to})
```

```rust [Rust]
let result = IO::rename(IoTransferOptions::new(from, to))?;
```

```cpp [C++]
auto result = IO::rename(from, to);
```

:::

**Parameters** (the fields of `IoTransferOptions`)

| Name                                                           | Type     | Required | Description           |
| -------------------------------------------------------------- | -------- | -------- | --------------------- |
| `from` (TypeScript, Java, Python, Rust, C++) · `From` (C#, Go) | `string` | yes      | The source path.      |
| `to` (TypeScript, Java, Python, Rust, C++) · `To` (C#, Go)     | `string` | yes      | The destination path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was renamed

## setModifiedTime {#setModifiedTime}

Set when a file was last modified, in milliseconds since the Unix epoch (default: now).

::: code-group

```ts [TypeScript]
const result = await IO.setModifiedTime(path);
const result = await IO.setModifiedTime(path, options);
```

```csharp [C#]
var result = IO.SetModifiedTime(path);
var result = IO.SetModifiedTime(path, options);
```

```java [Java]
var result = IO.setModifiedTime(path);
var result = IO.setModifiedTime(path, options);
```

```python [Python]
result = IO.set_modified_time(path)
result = IO.set_modified_time(path, options)
```

```go [Go]
result, _, err := client.IO.SetModifiedTime(ctx, options.IoSetModifiedOptions{Path: path})
```

```rust [Rust]
let result = IO::set_modified_time(IoSetModifiedOptions::new(path))?;
```

```cpp [C++]
auto result = IO::set_modified_time(path);
auto result = IO::set_modified_time(path, options);
```

:::

**Parameters** (the fields of `IoSetModifiedOptions`)

| Name                                                                                        | Type               | Required | Description                                                                |
| ------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------------- |
| `modifiedMs` (TypeScript, Java, Python) · `ModifiedMs` (C#, Go) · `modified_ms` (Rust, C++) | `number` \| `null` |          | The modification time in milliseconds since the Unix epoch (default: now). |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                              | `string`           | yes      | The file path.                                                             |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The modification time was set

## stat {#stat}

Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.

::: code-group

```ts [TypeScript]
const result = await IO.stat(path);
```

```csharp [C#]
var result = IO.Stat(path);
```

```java [Java]
var result = IO.stat(path);
```

```python [Python]
result = IO.stat(path)
```

```go [Go]
result, _, err := client.IO.Stat(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::stat(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::stat(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoStat](/reference/sdk/models/i#IoStat): The path stat

## touch {#touch}

Create a file when it is missing, then set its modification time to now.

::: code-group

```ts [TypeScript]
const result = await IO.touch(path);
```

```csharp [C#]
var result = IO.Touch(path);
```

```java [Java]
var result = IO.touch(path);
```

```python [Python]
result = IO.touch(path)
```

```go [Go]
result, _, err := client.IO.Touch(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::touch(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::touch(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was touched

## write {#write}

Write bytes to a file and return whether the content was written, the written content and resolved path.

::: code-group

```ts [TypeScript]
const result = await IO.write(path, content);
```

```csharp [C#]
var result = IO.Write(path, content);
```

```java [Java]
var result = IO.write(path, content);
```

```python [Python]
result = IO.write(path, content)
```

```go [Go]
result, _, err := client.IO.Write(ctx, options.IoWriteOptions{Content: content, Path: path})
```

```rust [Rust]
let result = IO::write(IoWriteOptions::new(content, path))?;
```

```cpp [C++]
auto result = IO::write(path, content);
```

:::

**Parameters** (the fields of `IoWriteOptions`)

| Name                                                                 | Type        | Required | Description                |
| -------------------------------------------------------------------- | ----------- | -------- | -------------------------- |
| `content` (TypeScript, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to write.        |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`    | yes      | The destination file path. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag

## writeString {#writeString}

Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.

::: code-group

```ts [TypeScript]
const result = await IO.writeString(path, content);
```

```csharp [C#]
var result = IO.WriteString(path, content);
```

```java [Java]
var result = IO.writeString(path, content);
```

```python [Python]
result = IO.write_string(path, content)
```

```go [Go]
result, _, err := client.IO.WriteString(ctx, options.IoWriteTextOptions{Content: content, Path: path})
```

```rust [Rust]
let result = IO::write_string(IoWriteTextOptions::new(content, path))?;
```

```cpp [C++]
auto result = IO::write_string(path, content);
```

:::

**Parameters** (the fields of `IoWriteTextOptions`)

| Name                                                                 | Type     | Required | Description                |
| -------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `content` (TypeScript, Java, Python, Rust, C++) · `Content` (C#, Go) | `string` | yes      | The UTF-8 text to write.   |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` | yes      | The destination file path. |

**Returns** [IoWriteTextResult](/reference/sdk/models/i#IoWriteTextResult): The written text, resolved file path and persisted flag
