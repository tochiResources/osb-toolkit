---
title: IO
outline: [2]
---

# IO

A library class: its methods are called on the class itself.

| Method                                          | Summary                                                                                                                                                                                                                                             |
| ----------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [absolute](#absolute)                           | Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.                                                          |
| [absoluteSync](#absoluteSync)                   | Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.                    |
| [append](#append)                               | Append bytes to a file, creating it when missing.                                                                                                                                                                                                   |
| [appendBlob](#appendBlob)                       | Append a binary payload to a file, creating it when missing.                                                                                                                                                                                        |
| [appendBlobSync](#appendBlobSync)               | Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.                                                                                                                                                |
| [appendBuffer](#appendBuffer)                   | Append a byte buffer to a file, creating it when missing.                                                                                                                                                                                           |
| [appendBufferSync](#appendBufferSync)           | Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.                                                                                                                                                 |
| [appendString](#appendString)                   | Append UTF-8 text to a file, creating it when missing.                                                                                                                                                                                              |
| [appendStringSync](#appendStringSync)           | Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.                                                                                                                                                    |
| [appendSync](#appendSync)                       | Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.                                                                                                                                                               |
| [cancelStream](#cancelStream)                   | Close and discard any open stream session without persisting a write stream's bytes.                                                                                                                                                                |
| [cancelStreamSync](#cancelStreamSync)           | Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.                                                                                                                      |
| [closeReadStream](#closeReadStream)             | Close and release an open read stream session.                                                                                                                                                                                                      |
| [closeReadStreamSync](#closeReadStreamSync)     | Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.                                                                                                                                                         |
| [closeWriteStream](#closeWriteStream)           | Close an open write stream, persisting its bytes and returning the write result.                                                                                                                                                                    |
| [closeWriteStreamSync](#closeWriteStreamSync)   | Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.                                                                                                                      |
| [copy](#copy)                                   | Copy a file from one path to another.                                                                                                                                                                                                               |
| [copySync](#copySync)                           | Copy a file from one path to another. Synchronous variant of `IO.copy`.                                                                                                                                                                             |
| [createDirAll](#createDirAll)                   | Create a directory and any missing parents.                                                                                                                                                                                                         |
| [createDirAllSync](#createDirAllSync)           | Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.                                                                                                                                                               |
| [createTempDir](#createTempDir)                 | Create and return a unique temporary directory inside the temporary directory.                                                                                                                                                                      |
| [createTempDirSync](#createTempDirSync)         | Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.                                                                                                                           |
| [environment](#environment)                     | Detect the host environment the filesystem bridge is running in.                                                                                                                                                                                    |
| [environmentSync](#environmentSync)             | Detect the host environment the filesystem bridge is running in. Synchronous variant of `IO.environment`.                                                                                                                                           |
| [exists](#exists)                               | Whether a path exists.                                                                                                                                                                                                                              |
| [existsSync](#existsSync)                       | Whether a path exists. Synchronous variant of `IO.exists`.                                                                                                                                                                                          |
| [exportOsb](#exportOsb)                         | Re-export .osb storyboard text using the requested writer settings.                                                                                                                                                                                 |
| [exportOsu](#exportOsu)                         | Serialize a beatmap model back to .osu text.                                                                                                                                                                                                        |
| [exportOsz](#exportOsz)                         | Pack the listed files into an .osz archive and return its manifest.                                                                                                                                                                                 |
| [exportStoryboard](#exportStoryboard)           | Export a storyboard model to .osb text using the requested writer settings.                                                                                                                                                                         |
| [fileSize](#fileSize)                           | Return the size of a file in bytes.                                                                                                                                                                                                                 |
| [fileSizeSync](#fileSizeSync)                   | Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.                                                                                                                                                                           |
| [importOsb](#importOsb)                         | Read a .osb storyboard file and parse it into the typed storyboard model.                                                                                                                                                                           |
| [importOsu](#importOsu)                         | Read a .osu beatmap file and parse it into the typed beatmap model.                                                                                                                                                                                 |
| [importOsz](#importOsz)                         | Extract an .osz archive into a directory and return its manifest.                                                                                                                                                                                   |
| [injectOsuEvents](#injectOsuEvents)             | Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.                                                                                          |
| [installGlobalHost](#installGlobalHost)         | Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.                                                                                                                            |
| [installGlobalHostSync](#installGlobalHostSync) | Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment. Synchronous variant of `IO.installGlobalHost`.                                                                             |
| [isDir](#isDir)                                 | Whether a path is a directory.                                                                                                                                                                                                                      |
| [isDirSync](#isDirSync)                         | Whether a path is a directory. Synchronous variant of `IO.isDir`.                                                                                                                                                                                   |
| [isFile](#isFile)                               | Whether a path is a regular file.                                                                                                                                                                                                                   |
| [isFileSync](#isFileSync)                       | Whether a path is a regular file. Synchronous variant of `IO.isFile`.                                                                                                                                                                               |
| [list](#list)                                   | List a directory's entry names, sorted.                                                                                                                                                                                                             |
| [listEntries](#listEntries)                     | List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.                                                                                                                                                 |
| [listEntriesSync](#listEntriesSync)             | List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.                                                                                                        |
| [listSync](#listSync)                           | List a directory's entry names, sorted. Synchronous variant of `IO.list`.                                                                                                                                                                           |
| [modifiedTime](#modifiedTime)                   | Return when a file or directory was last modified, in milliseconds since the Unix epoch.                                                                                                                                                            |
| [modifiedTimeSync](#modifiedTimeSync)           | Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.                                                                                                                  |
| [openReadStream](#openReadStream)               | Open a chunked read stream over a file and return its session handle.                                                                                                                                                                               |
| [openReadStreamSync](#openReadStreamSync)       | Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.                                                                                                                                   |
| [openWriteStream](#openWriteStream)             | Open a chunked write stream targeting a file and return its session handle.                                                                                                                                                                         |
| [openWriteStreamSync](#openWriteStreamSync)     | Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.                                                                                                                            |
| [pickFile](#pickFile)                           | Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.                                                             |
| [pickFiles](#pickFiles)                         | Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.                                                   |
| [pickFilesSync](#pickFilesSync)                 | Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.                                                                                       |
| [pickFileSync](#pickFileSync)                   | Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.                                                                                                  |
| [pickFolder](#pickFolder)                       | Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.                                                         |
| [pickFolders](#pickFolders)                     | Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.                                               |
| [pickFoldersSync](#pickFoldersSync)             | Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.                                                                                 |
| [pickFolderSync](#pickFolderSync)               | Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.                                                                                            |
| [read](#read)                                   | Read a file into a byte array.                                                                                                                                                                                                                      |
| [readBlob](#readBlob)                           | Read a file as a binary payload with a media type inferred from its extension.                                                                                                                                                                      |
| [readBlobSync](#readBlobSync)                   | Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.                                                                                                                                |
| [readBuffer](#readBuffer)                       | Read a file into an owned byte buffer.                                                                                                                                                                                                              |
| [readBufferSync](#readBufferSync)               | Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.                                                                                                                                                                      |
| [readStreamChunk](#readStreamChunk)             | Read the next chunk from an open read stream.                                                                                                                                                                                                       |
| [readStreamChunkSync](#readStreamChunkSync)     | Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.                                                                                                                                                          |
| [readString](#readString)                       | Read a file into a UTF-8 string.                                                                                                                                                                                                                    |
| [readStringSync](#readStringSync)               | Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.                                                                                                                                                                            |
| [readSync](#readSync)                           | Read a file into a byte array. Synchronous variant of `IO.read`.                                                                                                                                                                                    |
| [removeDir](#removeDir)                         | Remove an empty directory.                                                                                                                                                                                                                          |
| [removeDirAll](#removeDirAll)                   | Remove a directory and everything inside it.                                                                                                                                                                                                        |
| [removeDirAllSync](#removeDirAllSync)           | Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.                                                                                                                                                              |
| [removeDirSync](#removeDirSync)                 | Remove an empty directory. Synchronous variant of `IO.removeDir`.                                                                                                                                                                                   |
| [removeFile](#removeFile)                       | Remove a file.                                                                                                                                                                                                                                      |
| [removeFileSync](#removeFileSync)               | Remove a file. Synchronous variant of `IO.removeFile`.                                                                                                                                                                                              |
| [rename](#rename)                               | Rename or move a file from one path to another.                                                                                                                                                                                                     |
| [renameSync](#renameSync)                       | Rename or move a file from one path to another. Synchronous variant of `IO.rename`.                                                                                                                                                                 |
| [saveFile](#saveFile)                           | Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.                                                             |
| [saveFileSync](#saveFileSync)                   | Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.                                                                                                  |
| [setModifiedTime](#setModifiedTime)             | Set when a file was last modified, in milliseconds since the Unix epoch (default: now).                                                                                                                                                             |
| [setModifiedTimeSync](#setModifiedTimeSync)     | Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.                                                                                                                |
| [stat](#stat)                                   | Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.                                   |
| [statSync](#statSync)                           | Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`. |
| [tempDir](#tempDir)                             | Return the temporary directory used by the active filesystem context.                                                                                                                                                                               |
| [tempDirSync](#tempDirSync)                     | Return the temporary directory used by the active filesystem context. Synchronous variant of `IO.tempDir`.                                                                                                                                          |
| [tempPath](#tempPath)                           | Return a unique path inside the temporary directory (not created).                                                                                                                                                                                  |
| [tempPathSync](#tempPathSync)                   | Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.                                                                                                                                            |
| [touch](#touch)                                 | Create a file when it is missing, then set its modification time to now.                                                                                                                                                                            |
| [touchSync](#touchSync)                         | Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.                                                                                                                                         |
| [write](#write)                                 | Write bytes to a file and return whether the content was written, the written content and resolved path.                                                                                                                                            |
| [writeBlob](#writeBlob)                         | Write a binary payload to a file and return the written bytes' write result.                                                                                                                                                                        |
| [writeBlobSync](#writeBlobSync)                 | Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.                                                                                                                                 |
| [writeBuffer](#writeBuffer)                     | Write a byte buffer to a file and return the written buffer's write result.                                                                                                                                                                         |
| [writeBufferSync](#writeBufferSync)             | Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.                                                                                                                                |
| [writeStreamChunk](#writeStreamChunk)           | Append a chunk of bytes to an open write stream.                                                                                                                                                                                                    |
| [writeStreamChunkSync](#writeStreamChunkSync)   | Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.                                                                                                                                                      |
| [writeString](#writeString)                     | Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.                                                                                                                                   |
| [writeStringSync](#writeStringSync)             | Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.                                                                                          |
| [writeSync](#writeSync)                         | Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.                                                                                                         |

## absolute {#absolute}

Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized.

::: code-group

```ts [TypeScript]
const result = await IO.absolute(path);
```

```ts [WebAssembly]
const result = IO.absolute(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The absolute path

## absoluteSync {#absoluteSync}

Return the absolute, normalized form of a path. On the native file system the path must exist and symbolic links are resolved; in a memory file system or a JS host it is only normalized. Synchronous variant of `IO.absolute`.

::: code-group

```ts [TypeScript]
const result = IO.absoluteSync(path);
```

```ts [WebAssembly]
const result = IO.absoluteSync(options);
```

```csharp [C#]
var result = IO.AbsoluteSync(path);
```

```java [Java]
var result = IO.absoluteSync(path);
```

```python [Python]
result = IO.absolute_sync(path)
```

```go [Go]
result, _, err := client.IO.AbsoluteSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::absolute_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::absolute_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The absolute path

## append {#append}

Append bytes to a file, creating it when missing.

::: code-group

```ts [TypeScript]
const result = await IO.append(path, content);
```

```ts [WebAssembly]
const result = IO.append(options);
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

| Name                                                                              | Type        | Required | Description                |
| --------------------------------------------------------------------------------- | ----------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to write.        |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`    | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The bytes were appended

## appendBlob {#appendBlob}

Append a binary payload to a file, creating it when missing.

::: code-group

```ts [TypeScript]
const result = await IO.appendBlob(path, blob);
```

```ts [WebAssembly]
const result = IO.appendBlob(options);
```

```csharp [C#]
var result = IO.AppendBlob(path, blob);
```

```java [Java]
var result = IO.appendBlob(path, blob);
```

```python [Python]
result = IO.append_blob(path, blob)
```

```go [Go]
result, _, err := client.IO.AppendBlob(ctx, options.IoWriteBlobOptions{Blob: blob, Path: path})
```

```rust [Rust]
let result = IO::append_blob(IoWriteBlobOptions::new(blob, path))?;
```

```cpp [C++]
auto result = IO::append_blob(path, blob);
```

:::

**Parameters** (the fields of `IoWriteBlobOptions`)

| Name                                                                        | Type                                     | Required | Description                |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------- |
| `blob` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blob` (C#, Go) | [IoBlob](/reference/sdk/models/i#IoBlob) | yes      | The blob to write.         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string`                                 | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The blob was appended

## appendBlobSync {#appendBlobSync}

Append a binary payload to a file, creating it when missing. Synchronous variant of `IO.appendBlob`.

::: code-group

```ts [TypeScript]
const result = IO.appendBlobSync(path, blob);
```

```ts [WebAssembly]
const result = IO.appendBlobSync(options);
```

```csharp [C#]
var result = IO.AppendBlobSync(path, blob);
```

```java [Java]
var result = IO.appendBlobSync(path, blob);
```

```python [Python]
result = IO.append_blob_sync(path, blob)
```

```go [Go]
result, _, err := client.IO.AppendBlobSync(ctx, options.IoWriteBlobOptions{Blob: blob, Path: path})
```

```rust [Rust]
let result = IO::append_blob_sync(IoWriteBlobOptions::new(blob, path))?;
```

```cpp [C++]
auto result = IO::append_blob_sync(path, blob);
```

:::

**Parameters** (the fields of `IoWriteBlobOptions`)

| Name                                                                        | Type                                     | Required | Description                |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------- |
| `blob` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blob` (C#, Go) | [IoBlob](/reference/sdk/models/i#IoBlob) | yes      | The blob to write.         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string`                                 | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The blob was appended

## appendBuffer {#appendBuffer}

Append a byte buffer to a file, creating it when missing.

::: code-group

```ts [TypeScript]
const result = await IO.appendBuffer(path, buffer);
```

```ts [WebAssembly]
const result = IO.appendBuffer(options);
```

```csharp [C#]
var result = IO.AppendBuffer(path, buffer);
```

```java [Java]
var result = IO.appendBuffer(path, buffer);
```

```python [Python]
result = IO.append_buffer(path, buffer)
```

```go [Go]
result, _, err := client.IO.AppendBuffer(ctx, options.IoWriteBufferOptions{Buffer: buffer, Path: path})
```

```rust [Rust]
let result = IO::append_buffer(IoWriteBufferOptions::new(buffer, path))?;
```

```cpp [C++]
auto result = IO::append_buffer(path, buffer);
```

:::

**Parameters** (the fields of `IoWriteBufferOptions`)

| Name                                                                            | Type                                         | Required | Description                |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------- |
| `buffer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Buffer` (C#, Go) | [IoBuffer](/reference/sdk/models/i#IoBuffer) | yes      | The buffer to write.       |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                     | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The buffer was appended

## appendBufferSync {#appendBufferSync}

Append a byte buffer to a file, creating it when missing. Synchronous variant of `IO.appendBuffer`.

::: code-group

```ts [TypeScript]
const result = IO.appendBufferSync(path, buffer);
```

```ts [WebAssembly]
const result = IO.appendBufferSync(options);
```

```csharp [C#]
var result = IO.AppendBufferSync(path, buffer);
```

```java [Java]
var result = IO.appendBufferSync(path, buffer);
```

```python [Python]
result = IO.append_buffer_sync(path, buffer)
```

```go [Go]
result, _, err := client.IO.AppendBufferSync(ctx, options.IoWriteBufferOptions{Buffer: buffer, Path: path})
```

```rust [Rust]
let result = IO::append_buffer_sync(IoWriteBufferOptions::new(buffer, path))?;
```

```cpp [C++]
auto result = IO::append_buffer_sync(path, buffer);
```

:::

**Parameters** (the fields of `IoWriteBufferOptions`)

| Name                                                                            | Type                                         | Required | Description                |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------- |
| `buffer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Buffer` (C#, Go) | [IoBuffer](/reference/sdk/models/i#IoBuffer) | yes      | The buffer to write.       |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                     | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The buffer was appended

## appendString {#appendString}

Append UTF-8 text to a file, creating it when missing.

::: code-group

```ts [TypeScript]
const result = await IO.appendString(path, content);
```

```ts [WebAssembly]
const result = IO.appendString(options);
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

| Name                                                                              | Type     | Required | Description                |
| --------------------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `string` | yes      | The UTF-8 text to write.   |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The text was appended

## appendStringSync {#appendStringSync}

Append UTF-8 text to a file, creating it when missing. Synchronous variant of `IO.appendString`.

::: code-group

```ts [TypeScript]
const result = IO.appendStringSync(path, content);
```

```ts [WebAssembly]
const result = IO.appendStringSync(options);
```

```csharp [C#]
var result = IO.AppendStringSync(path, content);
```

```java [Java]
var result = IO.appendStringSync(path, content);
```

```python [Python]
result = IO.append_string_sync(path, content)
```

```go [Go]
result, _, err := client.IO.AppendStringSync(ctx, options.IoWriteTextOptions{Content: content, Path: path})
```

```rust [Rust]
let result = IO::append_string_sync(IoWriteTextOptions::new(content, path))?;
```

```cpp [C++]
auto result = IO::append_string_sync(path, content);
```

:::

**Parameters** (the fields of `IoWriteTextOptions`)

| Name                                                                              | Type     | Required | Description                |
| --------------------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `string` | yes      | The UTF-8 text to write.   |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The text was appended

## appendSync {#appendSync}

Append bytes to a file, creating it when missing. Synchronous variant of `IO.append`.

::: code-group

```ts [TypeScript]
const result = IO.appendSync(path, content);
```

```ts [WebAssembly]
const result = IO.appendSync(options);
```

```csharp [C#]
var result = IO.AppendSync(path, content);
```

```java [Java]
var result = IO.appendSync(path, content);
```

```python [Python]
result = IO.append_sync(path, content)
```

```go [Go]
result, _, err := client.IO.AppendSync(ctx, options.IoWriteOptions{Content: content, Path: path})
```

```rust [Rust]
let result = IO::append_sync(IoWriteOptions::new(content, path))?;
```

```cpp [C++]
auto result = IO::append_sync(path, content);
```

:::

**Parameters** (the fields of `IoWriteOptions`)

| Name                                                                              | Type        | Required | Description                |
| --------------------------------------------------------------------------------- | ----------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to write.        |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`    | yes      | The destination file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The bytes were appended

## cancelStream {#cancelStream}

Close and discard any open stream session without persisting a write stream's bytes.

::: code-group

```ts [TypeScript]
const result = await IO.cancelStream(id);
```

```ts [WebAssembly]
const result = IO.cancelStream(options);
```

```csharp [C#]
var result = IO.CancelStream(id);
```

```java [Java]
var result = IO.cancelStream(id);
```

```python [Python]
result = IO.cancel_stream(id)
```

```go [Go]
result, _, err := client.IO.CancelStream(ctx, options.IoStreamIdOptions{Id: id})
```

```rust [Rust]
let result = IO::cancel_stream(IoStreamIdOptions::new(id))?;
```

```cpp [C++]
auto result = IO::cancel_stream(id);
```

:::

**Parameters** (the fields of `IoStreamIdOptions`)

| Name                                                                    | Type     | Required | Description            |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The stream session id. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The stream session was discarded

## cancelStreamSync {#cancelStreamSync}

Close and discard any open stream session without persisting a write stream's bytes. Synchronous variant of `IO.cancelStream`.

::: code-group

```ts [TypeScript]
const result = IO.cancelStreamSync(id);
```

```ts [WebAssembly]
const result = IO.cancelStreamSync(options);
```

```csharp [C#]
var result = IO.CancelStreamSync(id);
```

```java [Java]
var result = IO.cancelStreamSync(id);
```

```python [Python]
result = IO.cancel_stream_sync(id)
```

```go [Go]
result, _, err := client.IO.CancelStreamSync(ctx, options.IoStreamIdOptions{Id: id})
```

```rust [Rust]
let result = IO::cancel_stream_sync(IoStreamIdOptions::new(id))?;
```

```cpp [C++]
auto result = IO::cancel_stream_sync(id);
```

:::

**Parameters** (the fields of `IoStreamIdOptions`)

| Name                                                                    | Type     | Required | Description            |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The stream session id. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The stream session was discarded

## closeReadStream {#closeReadStream}

Close and release an open read stream session.

::: code-group

```ts [TypeScript]
const result = await IO.closeReadStream(id);
```

```ts [WebAssembly]
const result = IO.closeReadStream(options);
```

```csharp [C#]
var result = IO.CloseReadStream(id);
```

```java [Java]
var result = IO.closeReadStream(id);
```

```python [Python]
result = IO.close_read_stream(id)
```

```go [Go]
result, _, err := client.IO.CloseReadStream(ctx, options.IoStreamIdOptions{Id: id})
```

```rust [Rust]
let result = IO::close_read_stream(IoStreamIdOptions::new(id))?;
```

```cpp [C++]
auto result = IO::close_read_stream(id);
```

:::

**Parameters** (the fields of `IoStreamIdOptions`)

| Name                                                                    | Type     | Required | Description            |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The stream session id. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The read stream was closed

## closeReadStreamSync {#closeReadStreamSync}

Close and release an open read stream session. Synchronous variant of `IO.closeReadStream`.

::: code-group

```ts [TypeScript]
const result = IO.closeReadStreamSync(id);
```

```ts [WebAssembly]
const result = IO.closeReadStreamSync(options);
```

```csharp [C#]
var result = IO.CloseReadStreamSync(id);
```

```java [Java]
var result = IO.closeReadStreamSync(id);
```

```python [Python]
result = IO.close_read_stream_sync(id)
```

```go [Go]
result, _, err := client.IO.CloseReadStreamSync(ctx, options.IoStreamIdOptions{Id: id})
```

```rust [Rust]
let result = IO::close_read_stream_sync(IoStreamIdOptions::new(id))?;
```

```cpp [C++]
auto result = IO::close_read_stream_sync(id);
```

:::

**Parameters** (the fields of `IoStreamIdOptions`)

| Name                                                                    | Type     | Required | Description            |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The stream session id. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The read stream was closed

## closeWriteStream {#closeWriteStream}

Close an open write stream, persisting its bytes and returning the write result.

::: code-group

```ts [TypeScript]
const result = await IO.closeWriteStream(id);
```

```ts [WebAssembly]
const result = IO.closeWriteStream(options);
```

```csharp [C#]
var result = IO.CloseWriteStream(id);
```

```java [Java]
var result = IO.closeWriteStream(id);
```

```python [Python]
result = IO.close_write_stream(id)
```

```go [Go]
result, _, err := client.IO.CloseWriteStream(ctx, options.IoStreamIdOptions{Id: id})
```

```rust [Rust]
let result = IO::close_write_stream(IoStreamIdOptions::new(id))?;
```

```cpp [C++]
auto result = IO::close_write_stream(id);
```

:::

**Parameters** (the fields of `IoStreamIdOptions`)

| Name                                                                    | Type     | Required | Description            |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The stream session id. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag

## closeWriteStreamSync {#closeWriteStreamSync}

Close an open write stream, persisting its bytes and returning the write result. Synchronous variant of `IO.closeWriteStream`.

::: code-group

```ts [TypeScript]
const result = IO.closeWriteStreamSync(id);
```

```ts [WebAssembly]
const result = IO.closeWriteStreamSync(options);
```

```csharp [C#]
var result = IO.CloseWriteStreamSync(id);
```

```java [Java]
var result = IO.closeWriteStreamSync(id);
```

```python [Python]
result = IO.close_write_stream_sync(id)
```

```go [Go]
result, _, err := client.IO.CloseWriteStreamSync(ctx, options.IoStreamIdOptions{Id: id})
```

```rust [Rust]
let result = IO::close_write_stream_sync(IoStreamIdOptions::new(id))?;
```

```cpp [C++]
auto result = IO::close_write_stream_sync(id);
```

:::

**Parameters** (the fields of `IoStreamIdOptions`)

| Name                                                                    | Type     | Required | Description            |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The stream session id. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag

## copy {#copy}

Copy a file from one path to another.

::: code-group

```ts [TypeScript]
const result = await IO.copy(from, to);
```

```ts [WebAssembly]
const result = IO.copy(options);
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

| Name                                                                        | Type     | Required | Description           |
| --------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go) | `string` | yes      | The source path.      |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)     | `string` | yes      | The destination path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was copied

## copySync {#copySync}

Copy a file from one path to another. Synchronous variant of `IO.copy`.

::: code-group

```ts [TypeScript]
const result = IO.copySync(from, to);
```

```ts [WebAssembly]
const result = IO.copySync(options);
```

```csharp [C#]
var result = IO.CopySync(from, to);
```

```java [Java]
var result = IO.copySync(from, to);
```

```python [Python]
result = IO.copy_sync(from, to)
```

```go [Go]
result, _, err := client.IO.CopySync(ctx, options.IoTransferOptions{From: from, To: to})
```

```rust [Rust]
let result = IO::copy_sync(IoTransferOptions::new(from, to))?;
```

```cpp [C++]
auto result = IO::copy_sync(from, to);
```

:::

**Parameters** (the fields of `IoTransferOptions`)

| Name                                                                        | Type     | Required | Description           |
| --------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go) | `string` | yes      | The source path.      |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)     | `string` | yes      | The destination path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was copied

## createDirAll {#createDirAll}

Create a directory and any missing parents.

::: code-group

```ts [TypeScript]
const result = await IO.createDirAll(path);
```

```ts [WebAssembly]
const result = IO.createDirAll(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was created

## createDirAllSync {#createDirAllSync}

Create a directory and any missing parents. Synchronous variant of `IO.createDirAll`.

::: code-group

```ts [TypeScript]
const result = IO.createDirAllSync(path);
```

```ts [WebAssembly]
const result = IO.createDirAllSync(options);
```

```csharp [C#]
var result = IO.CreateDirAllSync(path);
```

```java [Java]
var result = IO.createDirAllSync(path);
```

```python [Python]
result = IO.create_dir_all_sync(path)
```

```go [Go]
result, _, err := client.IO.CreateDirAllSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::create_dir_all_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::create_dir_all_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was created

## createTempDir {#createTempDir}

Create and return a unique temporary directory inside the temporary directory.

::: code-group

```ts [TypeScript]
const result = await IO.createTempDir();
const result = await IO.createTempDir(prefix);
```

```ts [WebAssembly]
const result = IO.createTempDir(options);
```

```csharp [C#]
var result = IO.CreateTempDir();
var result = IO.CreateTempDir(prefix);
```

```java [Java]
var result = IO.createTempDir();
var result = IO.createTempDir(prefix);
```

```python [Python]
result = IO.create_temp_dir()
result = IO.create_temp_dir(prefix)
```

```go [Go]
result, _, err := client.IO.CreateTempDir(ctx, options.IoCreateTempDirOptions{})
```

```rust [Rust]
let result = IO::create_temp_dir(IoCreateTempDirOptions::default())?;
```

```cpp [C++]
auto result = IO::create_temp_dir();
auto result = IO::create_temp_dir(prefix);
```

:::

**Parameters** (the fields of `IoCreateTempDirOptions`)

| Name                                                                            | Type               | Required | Description                                  |
| ------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------- |
| `prefix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Prefix` (C#, Go) | `string` \| `null` |          | The directory-name prefix (default `osbtk`). |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The created temporary directory path

## createTempDirSync {#createTempDirSync}

Create and return a unique temporary directory inside the temporary directory. Synchronous variant of `IO.createTempDir`.

::: code-group

```ts [TypeScript]
const result = IO.createTempDirSync();
const result = IO.createTempDirSync(prefix);
```

```ts [WebAssembly]
const result = IO.createTempDirSync(options);
```

```csharp [C#]
var result = IO.CreateTempDirSync();
var result = IO.CreateTempDirSync(prefix);
```

```java [Java]
var result = IO.createTempDirSync();
var result = IO.createTempDirSync(prefix);
```

```python [Python]
result = IO.create_temp_dir_sync()
result = IO.create_temp_dir_sync(prefix)
```

```go [Go]
result, _, err := client.IO.CreateTempDirSync(ctx, options.IoCreateTempDirOptions{})
```

```rust [Rust]
let result = IO::create_temp_dir_sync(IoCreateTempDirOptions::default())?;
```

```cpp [C++]
auto result = IO::create_temp_dir_sync();
auto result = IO::create_temp_dir_sync(prefix);
```

:::

**Parameters** (the fields of `IoCreateTempDirOptions`)

| Name                                                                            | Type               | Required | Description                                  |
| ------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------- |
| `prefix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Prefix` (C#, Go) | `string` \| `null` |          | The directory-name prefix (default `osbtk`). |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The created temporary directory path

## environment {#environment}

Detect the host environment the filesystem bridge is running in.

::: code-group

```ts [TypeScript]
const result = await IO.environment();
```

```ts [WebAssembly]
const result = IO.environment();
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

## environmentSync {#environmentSync}

Detect the host environment the filesystem bridge is running in. Synchronous variant of `IO.environment`.

::: code-group

```ts [TypeScript]
const result = IO.environmentSync();
```

```ts [WebAssembly]
const result = IO.environmentSync();
```

```csharp [C#]
var result = IO.EnvironmentSync();
```

```java [Java]
var result = IO.environmentSync();
```

```python [Python]
result = IO.environment_sync()
```

```go [Go]
result, _, err := client.IO.EnvironmentSync(ctx)
```

```rust [Rust]
let result = IO::environment_sync()?;
```

```cpp [C++]
auto result = IO::environment_sync();
```

:::

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The detected host environment name

## exists {#exists}

Whether a path exists.

::: code-group

```ts [TypeScript]
const result = await IO.exists(path);
```

```ts [WebAssembly]
const result = IO.exists(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path exists

## existsSync {#existsSync}

Whether a path exists. Synchronous variant of `IO.exists`.

::: code-group

```ts [TypeScript]
const result = IO.existsSync(path);
```

```ts [WebAssembly]
const result = IO.existsSync(options);
```

```csharp [C#]
var result = IO.ExistsSync(path);
```

```java [Java]
var result = IO.existsSync(path);
```

```python [Python]
result = IO.exists_sync(path)
```

```go [Go]
result, _, err := client.IO.ExistsSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::exists_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::exists_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path exists

## exportOsb {#exportOsb}

Re-export .osb storyboard text using the requested writer settings.

::: code-group

```ts [TypeScript]
const result = await IO.exportOsb(text);
const result = await IO.exportOsb(text, options);
```

```ts [WebAssembly]
const result = IO.exportOsb(options);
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

| Name                                                                                                                 | Type                                                               | Required | Description                              |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ---------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings.         |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | `string`                                                           | yes      | The `.osb` storyboard text to re-export. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The exported `.osb` text

## exportOsu {#exportOsu}

Serialize a beatmap model back to .osu text.

::: code-group

```ts [TypeScript]
const result = await IO.exportOsu(beatmap);
```

```ts [WebAssembly]
const result = IO.exportOsu(options);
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

| Name                                                                              | Type                                       | Required | Description               |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap to serialize. |

**Returns** [ExportOsuResult](/reference/sdk/models/e#ExportOsuResult): The serialized .osu text

## exportOsz {#exportOsz}

Pack the listed files into an .osz archive and return its manifest.

::: code-group

```ts [TypeScript]
const result = await IO.exportOsz(output, files);
```

```ts [WebAssembly]
const result = IO.exportOsz(options);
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

| Name                                                                            | Type       | Required | Description                                                 |
| ------------------------------------------------------------------------------- | ---------- | -------- | ----------------------------------------------------------- |
| `files` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Files` (C#, Go)   | `string`[] | yes      | The files to pack (they are stored under their base names). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`   | yes      | The output `.osz` path.                                     |

**Returns** [OszManifest](/reference/sdk/models/o#OszManifest): The written archive manifest

## exportStoryboard {#exportStoryboard}

Export a storyboard model to .osb text using the requested writer settings.

::: code-group

```ts [TypeScript]
const result = await IO.exportStoryboard(storyboard);
const result = await IO.exportStoryboard(storyboard, options);
```

```ts [WebAssembly]
const result = IO.exportStoryboard(options);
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

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard model to export.  |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The exported `.osb` text

## fileSize {#fileSize}

Return the size of a file in bytes.

::: code-group

```ts [TypeScript]
const result = await IO.fileSize(path);
```

```ts [WebAssembly]
const result = IO.fileSize(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The file size in bytes

## fileSizeSync {#fileSizeSync}

Return the size of a file in bytes. Synchronous variant of `IO.fileSize`.

::: code-group

```ts [TypeScript]
const result = IO.fileSizeSync(path);
```

```ts [WebAssembly]
const result = IO.fileSizeSync(options);
```

```csharp [C#]
var result = IO.FileSizeSync(path);
```

```java [Java]
var result = IO.fileSizeSync(path);
```

```python [Python]
result = IO.file_size_sync(path)
```

```go [Go]
result, _, err := client.IO.FileSizeSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::file_size_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::file_size_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The file size in bytes

## importOsb {#importOsb}

Read a .osb storyboard file and parse it into the typed storyboard model.

::: code-group

```ts [TypeScript]
const result = await IO.importOsb(path);
const result = await IO.importOsb(path, options);
```

```ts [WebAssembly]
const result = IO.importOsb(options);
```

```csharp [C#]
var result = IO.ImportOsb(path);
var result = IO.ImportOsb(path, options);
```

```java [Java]
var result = IO.importOsb(path);
var result = IO.importOsb(path, options);
```

```python [Python]
result = IO.import_osb(path)
result = IO.import_osb(path, options)
```

```go [Go]
result, _, err := client.IO.ImportOsb(ctx, options.ImportOsbOptions{Path: path})
```

```rust [Rust]
let result = IO::import_osb(ImportOsbOptions::new(path))?;
```

```cpp [C++]
auto result = IO::import_osb(path);
auto result = IO::import_osb(path, options);
```

:::

**Parameters** (the fields of `ImportOsbOptions`)

| Name                                                                                                        | Type                | Required | Description                                                                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++) | `boolean` \| `null` |          | Detect consistently repeating commands and turn them into loop groups (default `true`; `false` keeps the authored command layout). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`            | yes      | The `.osb` file path.                                                                                                              |

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The parsed storyboard

## importOsu {#importOsu}

Read a .osu beatmap file and parse it into the typed beatmap model.

::: code-group

```ts [TypeScript]
const result = await IO.importOsu(path);
```

```ts [WebAssembly]
const result = IO.importOsu(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [Beatmap](/reference/sdk/models/b#Beatmap): The parsed beatmap

## importOsz {#importOsz}

Extract an .osz archive into a directory and return its manifest.

::: code-group

```ts [TypeScript]
const result = await IO.importOsz(path, outputDir);
```

```ts [WebAssembly]
const result = IO.importOsz(options);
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

| Name                                                                                                  | Type     | Required | Description                    |
| ----------------------------------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++) | `string` | yes      | The directory to extract into. |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                           | `string` | yes      | The `.osz` path.               |

**Returns** [OszManifest](/reference/sdk/models/o#OszManifest): The extracted archive manifest

## injectOsuEvents {#injectOsuEvents}

Write a storyboard's events (optionally only the given osu! layers) at the end of a `.osu` file's [Events] section, keeping its other events and sections.

::: code-group

```ts [TypeScript]
const result = await IO.injectOsuEvents(osu, storyboard);
const result = await IO.injectOsuEvents(osu, storyboard, layers);
const result = await IO.injectOsuEvents(osu, storyboard, layers, options);
```

```ts [WebAssembly]
const result = IO.injectOsuEvents(options);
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

| Name                                                                                                                 | Type                                                               | Required | Description                                                                                 |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings.                                                            |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go)                                      | [OsbLayer](/reference/sdk/models/o#OsbLayer)[]                     |          | Only the objects on these osu! layers (difficulty-specific layers); every layer when empty. |
| `osu` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Osu` (C#, Go)                                            | `string`                                                           | yes      | The `.osu` file text.                                                                       |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard whose events are written.                                                    |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The `.osu` text with the storyboard events

## installGlobalHost {#installGlobalHost}

Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.

::: code-group

```ts [TypeScript]
const result = await IO.installGlobalHost();
```

```ts [WebAssembly]
const result = IO.installGlobalHost();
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

## installGlobalHostSync {#installGlobalHostSync}

Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment. Synchronous variant of `IO.installGlobalHost`.

::: code-group

```ts [TypeScript]
const result = IO.installGlobalHostSync();
```

```ts [WebAssembly]
const result = IO.installGlobalHostSync();
```

```csharp [C#]
var result = IO.InstallGlobalHostSync();
```

```java [Java]
var result = IO.installGlobalHostSync();
```

```python [Python]
result = IO.install_global_host_sync()
```

```go [Go]
result, _, err := client.IO.InstallGlobalHostSync(ctx)
```

```rust [Rust]
let result = IO::install_global_host_sync()?;
```

```cpp [C++]
auto result = IO::install_global_host_sync();
```

:::

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The detected host environment name

## isDir {#isDir}

Whether a path is a directory.

::: code-group

```ts [TypeScript]
const result = await IO.isDir(path);
```

```ts [WebAssembly]
const result = IO.isDir(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path is a directory

## isDirSync {#isDirSync}

Whether a path is a directory. Synchronous variant of `IO.isDir`.

::: code-group

```ts [TypeScript]
const result = IO.isDirSync(path);
```

```ts [WebAssembly]
const result = IO.isDirSync(options);
```

```csharp [C#]
var result = IO.IsDirSync(path);
```

```java [Java]
var result = IO.isDirSync(path);
```

```python [Python]
result = IO.is_dir_sync(path)
```

```go [Go]
result, _, err := client.IO.IsDirSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::is_dir_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::is_dir_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path is a directory

## isFile {#isFile}

Whether a path is a regular file.

::: code-group

```ts [TypeScript]
const result = await IO.isFile(path);
```

```ts [WebAssembly]
const result = IO.isFile(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path is a file

## isFileSync {#isFileSync}

Whether a path is a regular file. Synchronous variant of `IO.isFile`.

::: code-group

```ts [TypeScript]
const result = IO.isFileSync(path);
```

```ts [WebAssembly]
const result = IO.isFileSync(options);
```

```csharp [C#]
var result = IO.IsFileSync(path);
```

```java [Java]
var result = IO.isFileSync(path);
```

```python [Python]
result = IO.is_file_sync(path)
```

```go [Go]
result, _, err := client.IO.IsFileSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::is_file_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::is_file_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the path is a file

## list {#list}

List a directory's entry names, sorted.

::: code-group

```ts [TypeScript]
const result = await IO.list(path);
```

```ts [WebAssembly]
const result = IO.list(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoListResult](/reference/sdk/models/i#IoListResult): The sorted directory entry names

## listEntries {#listEntries}

List a directory's entries with their stats, sorted by path; with `recursive`, everything below it.

::: code-group

```ts [TypeScript]
const result = await IO.listEntries(path);
const result = await IO.listEntries(path, options);
```

```ts [WebAssembly]
const result = IO.listEntries(options);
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

| Name                                                                                  | Type                | Required | Description                                                          |
| ------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)           | `string`            | yes      | The directory path.                                                  |
| `recursive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Recursive` (C#, Go) | `boolean` \| `null` |          | Whether to include everything below the directory (default `false`). |

**Returns** [IoListEntriesResult](/reference/sdk/models/i#IoListEntriesResult): The directory entries with their stats

## listEntriesSync {#listEntriesSync}

List a directory's entries with their stats, sorted by path; with `recursive`, everything below it. Synchronous variant of `IO.listEntries`.

::: code-group

```ts [TypeScript]
const result = IO.listEntriesSync(path);
const result = IO.listEntriesSync(path, options);
```

```ts [WebAssembly]
const result = IO.listEntriesSync(options);
```

```csharp [C#]
var result = IO.ListEntriesSync(path);
var result = IO.ListEntriesSync(path, options);
```

```java [Java]
var result = IO.listEntriesSync(path);
var result = IO.listEntriesSync(path, options);
```

```python [Python]
result = IO.list_entries_sync(path)
result = IO.list_entries_sync(path, options)
```

```go [Go]
result, _, err := client.IO.ListEntriesSync(ctx, options.IoListEntriesOptions{Path: path})
```

```rust [Rust]
let result = IO::list_entries_sync(IoListEntriesOptions::new(path))?;
```

```cpp [C++]
auto result = IO::list_entries_sync(path);
auto result = IO::list_entries_sync(path, options);
```

:::

**Parameters** (the fields of `IoListEntriesOptions`)

| Name                                                                                  | Type                | Required | Description                                                          |
| ------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)           | `string`            | yes      | The directory path.                                                  |
| `recursive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Recursive` (C#, Go) | `boolean` \| `null` |          | Whether to include everything below the directory (default `false`). |

**Returns** [IoListEntriesResult](/reference/sdk/models/i#IoListEntriesResult): The directory entries with their stats

## listSync {#listSync}

List a directory's entry names, sorted. Synchronous variant of `IO.list`.

::: code-group

```ts [TypeScript]
const result = IO.listSync(path);
```

```ts [WebAssembly]
const result = IO.listSync(options);
```

```csharp [C#]
var result = IO.ListSync(path);
```

```java [Java]
var result = IO.listSync(path);
```

```python [Python]
result = IO.list_sync(path)
```

```go [Go]
result, _, err := client.IO.ListSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::list_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::list_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoListResult](/reference/sdk/models/i#IoListResult): The sorted directory entry names

## modifiedTime {#modifiedTime}

Return when a file or directory was last modified, in milliseconds since the Unix epoch.

::: code-group

```ts [TypeScript]
const result = await IO.modifiedTime(path);
```

```ts [WebAssembly]
const result = IO.modifiedTime(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The modification time in milliseconds since the Unix epoch

## modifiedTimeSync {#modifiedTimeSync}

Return when a file or directory was last modified, in milliseconds since the Unix epoch. Synchronous variant of `IO.modifiedTime`.

::: code-group

```ts [TypeScript]
const result = IO.modifiedTimeSync(path);
```

```ts [WebAssembly]
const result = IO.modifiedTimeSync(options);
```

```csharp [C#]
var result = IO.ModifiedTimeSync(path);
```

```java [Java]
var result = IO.modifiedTimeSync(path);
```

```python [Python]
result = IO.modified_time_sync(path)
```

```go [Go]
result, _, err := client.IO.ModifiedTimeSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::modified_time_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::modified_time_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The modification time in milliseconds since the Unix epoch

## openReadStream {#openReadStream}

Open a chunked read stream over a file and return its session handle.

::: code-group

```ts [TypeScript]
const result = await IO.openReadStream(path);
```

```ts [WebAssembly]
const result = IO.openReadStream(options);
```

```csharp [C#]
var result = IO.OpenReadStream(path);
```

```java [Java]
var result = IO.openReadStream(path);
```

```python [Python]
result = IO.open_read_stream(path)
```

```go [Go]
result, _, err := client.IO.OpenReadStream(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::open_read_stream(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::open_read_stream(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoStreamHandle](/reference/sdk/models/i#IoStreamHandle): The opened stream session handle

## openReadStreamSync {#openReadStreamSync}

Open a chunked read stream over a file and return its session handle. Synchronous variant of `IO.openReadStream`.

::: code-group

```ts [TypeScript]
const result = IO.openReadStreamSync(path);
```

```ts [WebAssembly]
const result = IO.openReadStreamSync(options);
```

```csharp [C#]
var result = IO.OpenReadStreamSync(path);
```

```java [Java]
var result = IO.openReadStreamSync(path);
```

```python [Python]
result = IO.open_read_stream_sync(path)
```

```go [Go]
result, _, err := client.IO.OpenReadStreamSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::open_read_stream_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::open_read_stream_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoStreamHandle](/reference/sdk/models/i#IoStreamHandle): The opened stream session handle

## openWriteStream {#openWriteStream}

Open a chunked write stream targeting a file and return its session handle.

::: code-group

```ts [TypeScript]
const result = await IO.openWriteStream(path);
```

```ts [WebAssembly]
const result = IO.openWriteStream(options);
```

```csharp [C#]
var result = IO.OpenWriteStream(path);
```

```java [Java]
var result = IO.openWriteStream(path);
```

```python [Python]
result = IO.open_write_stream(path)
```

```go [Go]
result, _, err := client.IO.OpenWriteStream(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::open_write_stream(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::open_write_stream(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoStreamHandle](/reference/sdk/models/i#IoStreamHandle): The opened stream session handle

## openWriteStreamSync {#openWriteStreamSync}

Open a chunked write stream targeting a file and return its session handle. Synchronous variant of `IO.openWriteStream`.

::: code-group

```ts [TypeScript]
const result = IO.openWriteStreamSync(path);
```

```ts [WebAssembly]
const result = IO.openWriteStreamSync(options);
```

```csharp [C#]
var result = IO.OpenWriteStreamSync(path);
```

```java [Java]
var result = IO.openWriteStreamSync(path);
```

```python [Python]
result = IO.open_write_stream_sync(path)
```

```go [Go]
result, _, err := client.IO.OpenWriteStreamSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::open_write_stream_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::open_write_stream_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoStreamHandle](/reference/sdk/models/i#IoStreamHandle): The opened stream session handle

## pickFile {#pickFile}

Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

::: code-group

```ts [TypeScript]
const result = await IO.pickFile();
const result = await IO.pickFile(filters);
const result = await IO.pickFile(filters, options);
```

```ts [WebAssembly]
const result = IO.pickFile(options);
```

```csharp [C#]
var result = IO.PickFile();
var result = IO.PickFile(filters);
var result = IO.PickFile(filters, options);
```

```java [Java]
var result = IO.pickFile();
var result = IO.pickFile(filters);
var result = IO.pickFile(filters, options);
```

```python [Python]
result = IO.pick_file()
result = IO.pick_file(filters)
result = IO.pick_file(filters, options)
```

```go [Go]
result, _, err := client.IO.PickFile(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::pick_file(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::pick_file();
auto result = IO::pick_file(filters);
auto result = IO::pick_file(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen file paths (at most one)

## pickFiles {#pickFiles}

Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

::: code-group

```ts [TypeScript]
const result = await IO.pickFiles();
const result = await IO.pickFiles(filters);
const result = await IO.pickFiles(filters, options);
```

```ts [WebAssembly]
const result = IO.pickFiles(options);
```

```csharp [C#]
var result = IO.PickFiles();
var result = IO.PickFiles(filters);
var result = IO.PickFiles(filters, options);
```

```java [Java]
var result = IO.pickFiles();
var result = IO.pickFiles(filters);
var result = IO.pickFiles(filters, options);
```

```python [Python]
result = IO.pick_files()
result = IO.pick_files(filters)
result = IO.pick_files(filters, options)
```

```go [Go]
result, _, err := client.IO.PickFiles(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::pick_files(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::pick_files();
auto result = IO::pick_files(filters);
auto result = IO::pick_files(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen file paths

## pickFilesSync {#pickFilesSync}

Open the host's native file picker for one or more files and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFiles`.

::: code-group

```ts [TypeScript]
const result = IO.pickFilesSync();
const result = IO.pickFilesSync(filters);
const result = IO.pickFilesSync(filters, options);
```

```ts [WebAssembly]
const result = IO.pickFilesSync(options);
```

```csharp [C#]
var result = IO.PickFilesSync();
var result = IO.PickFilesSync(filters);
var result = IO.PickFilesSync(filters, options);
```

```java [Java]
var result = IO.pickFilesSync();
var result = IO.pickFilesSync(filters);
var result = IO.pickFilesSync(filters, options);
```

```python [Python]
result = IO.pick_files_sync()
result = IO.pick_files_sync(filters)
result = IO.pick_files_sync(filters, options)
```

```go [Go]
result, _, err := client.IO.PickFilesSync(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::pick_files_sync(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::pick_files_sync();
auto result = IO::pick_files_sync(filters);
auto result = IO::pick_files_sync(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen file paths

## pickFileSync {#pickFileSync}

Open the host's native file picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFile`.

::: code-group

```ts [TypeScript]
const result = IO.pickFileSync();
const result = IO.pickFileSync(filters);
const result = IO.pickFileSync(filters, options);
```

```ts [WebAssembly]
const result = IO.pickFileSync(options);
```

```csharp [C#]
var result = IO.PickFileSync();
var result = IO.PickFileSync(filters);
var result = IO.PickFileSync(filters, options);
```

```java [Java]
var result = IO.pickFileSync();
var result = IO.pickFileSync(filters);
var result = IO.pickFileSync(filters, options);
```

```python [Python]
result = IO.pick_file_sync()
result = IO.pick_file_sync(filters)
result = IO.pick_file_sync(filters, options)
```

```go [Go]
result, _, err := client.IO.PickFileSync(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::pick_file_sync(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::pick_file_sync();
auto result = IO::pick_file_sync(filters);
auto result = IO::pick_file_sync(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen file paths (at most one)

## pickFolder {#pickFolder}

Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

::: code-group

```ts [TypeScript]
const result = await IO.pickFolder();
const result = await IO.pickFolder(filters);
const result = await IO.pickFolder(filters, options);
```

```ts [WebAssembly]
const result = IO.pickFolder(options);
```

```csharp [C#]
var result = IO.PickFolder();
var result = IO.PickFolder(filters);
var result = IO.PickFolder(filters, options);
```

```java [Java]
var result = IO.pickFolder();
var result = IO.pickFolder(filters);
var result = IO.pickFolder(filters, options);
```

```python [Python]
result = IO.pick_folder()
result = IO.pick_folder(filters)
result = IO.pick_folder(filters, options)
```

```go [Go]
result, _, err := client.IO.PickFolder(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::pick_folder(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::pick_folder();
auto result = IO::pick_folder(filters);
auto result = IO::pick_folder(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen folder paths (at most one)

## pickFolders {#pickFolders}

Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

::: code-group

```ts [TypeScript]
const result = await IO.pickFolders();
const result = await IO.pickFolders(filters);
const result = await IO.pickFolders(filters, options);
```

```ts [WebAssembly]
const result = IO.pickFolders(options);
```

```csharp [C#]
var result = IO.PickFolders();
var result = IO.PickFolders(filters);
var result = IO.PickFolders(filters, options);
```

```java [Java]
var result = IO.pickFolders();
var result = IO.pickFolders(filters);
var result = IO.pickFolders(filters, options);
```

```python [Python]
result = IO.pick_folders()
result = IO.pick_folders(filters)
result = IO.pick_folders(filters, options)
```

```go [Go]
result, _, err := client.IO.PickFolders(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::pick_folders(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::pick_folders();
auto result = IO::pick_folders(filters);
auto result = IO::pick_folders(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen folder paths

## pickFoldersSync {#pickFoldersSync}

Open the host's native folder picker for one or more folders and return the chosen paths, or an empty list when cancelled. Synchronous variant of `IO.pickFolders`.

::: code-group

```ts [TypeScript]
const result = IO.pickFoldersSync();
const result = IO.pickFoldersSync(filters);
const result = IO.pickFoldersSync(filters, options);
```

```ts [WebAssembly]
const result = IO.pickFoldersSync(options);
```

```csharp [C#]
var result = IO.PickFoldersSync();
var result = IO.PickFoldersSync(filters);
var result = IO.PickFoldersSync(filters, options);
```

```java [Java]
var result = IO.pickFoldersSync();
var result = IO.pickFoldersSync(filters);
var result = IO.pickFoldersSync(filters, options);
```

```python [Python]
result = IO.pick_folders_sync()
result = IO.pick_folders_sync(filters)
result = IO.pick_folders_sync(filters, options)
```

```go [Go]
result, _, err := client.IO.PickFoldersSync(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::pick_folders_sync(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::pick_folders_sync();
auto result = IO::pick_folders_sync(filters);
auto result = IO::pick_folders_sync(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen folder paths

## pickFolderSync {#pickFolderSync}

Open the host's native folder picker for one folder and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.pickFolder`.

::: code-group

```ts [TypeScript]
const result = IO.pickFolderSync();
const result = IO.pickFolderSync(filters);
const result = IO.pickFolderSync(filters, options);
```

```ts [WebAssembly]
const result = IO.pickFolderSync(options);
```

```csharp [C#]
var result = IO.PickFolderSync();
var result = IO.PickFolderSync(filters);
var result = IO.PickFolderSync(filters, options);
```

```java [Java]
var result = IO.pickFolderSync();
var result = IO.pickFolderSync(filters);
var result = IO.pickFolderSync(filters, options);
```

```python [Python]
result = IO.pick_folder_sync()
result = IO.pick_folder_sync(filters)
result = IO.pick_folder_sync(filters, options)
```

```go [Go]
result, _, err := client.IO.PickFolderSync(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::pick_folder_sync(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::pick_folder_sync();
auto result = IO::pick_folder_sync(filters);
auto result = IO::pick_folder_sync(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen folder paths (at most one)

## read {#read}

Read a file into a byte array.

::: code-group

```ts [TypeScript]
const result = await IO.read(path);
```

```ts [WebAssembly]
const result = IO.read(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoReadResult](/reference/sdk/models/i#IoReadResult): The file's bytes

## readBlob {#readBlob}

Read a file as a binary payload with a media type inferred from its extension.

::: code-group

```ts [TypeScript]
const result = await IO.readBlob(path);
```

```ts [WebAssembly]
const result = IO.readBlob(options);
```

```csharp [C#]
var result = IO.ReadBlob(path);
```

```java [Java]
var result = IO.readBlob(path);
```

```python [Python]
result = IO.read_blob(path)
```

```go [Go]
result, _, err := client.IO.ReadBlob(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::read_blob(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::read_blob(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoBlob](/reference/sdk/models/i#IoBlob): The file's bytes and media type

## readBlobSync {#readBlobSync}

Read a file as a binary payload with a media type inferred from its extension. Synchronous variant of `IO.readBlob`.

::: code-group

```ts [TypeScript]
const result = IO.readBlobSync(path);
```

```ts [WebAssembly]
const result = IO.readBlobSync(options);
```

```csharp [C#]
var result = IO.ReadBlobSync(path);
```

```java [Java]
var result = IO.readBlobSync(path);
```

```python [Python]
result = IO.read_blob_sync(path)
```

```go [Go]
result, _, err := client.IO.ReadBlobSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::read_blob_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::read_blob_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoBlob](/reference/sdk/models/i#IoBlob): The file's bytes and media type

## readBuffer {#readBuffer}

Read a file into an owned byte buffer.

::: code-group

```ts [TypeScript]
const result = await IO.readBuffer(path);
```

```ts [WebAssembly]
const result = IO.readBuffer(options);
```

```csharp [C#]
var result = IO.ReadBuffer(path);
```

```java [Java]
var result = IO.readBuffer(path);
```

```python [Python]
result = IO.read_buffer(path)
```

```go [Go]
result, _, err := client.IO.ReadBuffer(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::read_buffer(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::read_buffer(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoBuffer](/reference/sdk/models/i#IoBuffer): The file's bytes as a buffer

## readBufferSync {#readBufferSync}

Read a file into an owned byte buffer. Synchronous variant of `IO.readBuffer`.

::: code-group

```ts [TypeScript]
const result = IO.readBufferSync(path);
```

```ts [WebAssembly]
const result = IO.readBufferSync(options);
```

```csharp [C#]
var result = IO.ReadBufferSync(path);
```

```java [Java]
var result = IO.readBufferSync(path);
```

```python [Python]
result = IO.read_buffer_sync(path)
```

```go [Go]
result, _, err := client.IO.ReadBufferSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::read_buffer_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::read_buffer_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoBuffer](/reference/sdk/models/i#IoBuffer): The file's bytes as a buffer

## readStreamChunk {#readStreamChunk}

Read the next chunk from an open read stream.

::: code-group

```ts [TypeScript]
const result = await IO.readStreamChunk(id);
const result = await IO.readStreamChunk(id, options);
```

```ts [WebAssembly]
const result = IO.readStreamChunk(options);
```

```csharp [C#]
var result = IO.ReadStreamChunk(id);
var result = IO.ReadStreamChunk(id, options);
```

```java [Java]
var result = IO.readStreamChunk(id);
var result = IO.readStreamChunk(id, options);
```

```python [Python]
result = IO.read_stream_chunk(id)
result = IO.read_stream_chunk(id, options)
```

```go [Go]
result, _, err := client.IO.ReadStreamChunk(ctx, options.IoReadStreamChunkOptions{Id: id})
```

```rust [Rust]
let result = IO::read_stream_chunk(IoReadStreamChunkOptions::new(id))?;
```

```cpp [C++]
auto result = IO::read_stream_chunk(id);
auto result = IO::read_stream_chunk(id, options);
```

:::

**Parameters** (the fields of `IoReadStreamChunkOptions`)

| Name                                                                                               | Type               | Required | Description                                            |
| -------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------ |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                            | `string`           | yes      | The stream session id returned by `IO.openReadStream`. |
| `maxBytes` (TypeScript, WebAssembly, Java, Python) · `MaxBytes` (C#, Go) · `max_bytes` (Rust, C++) | `number` \| `null` |          | The maximum number of bytes to return (default 65536). |

**Returns** [IoStreamChunk](/reference/sdk/models/i#IoStreamChunk): The next chunk and whether the stream ended

## readStreamChunkSync {#readStreamChunkSync}

Read the next chunk from an open read stream. Synchronous variant of `IO.readStreamChunk`.

::: code-group

```ts [TypeScript]
const result = IO.readStreamChunkSync(id);
const result = IO.readStreamChunkSync(id, options);
```

```ts [WebAssembly]
const result = IO.readStreamChunkSync(options);
```

```csharp [C#]
var result = IO.ReadStreamChunkSync(id);
var result = IO.ReadStreamChunkSync(id, options);
```

```java [Java]
var result = IO.readStreamChunkSync(id);
var result = IO.readStreamChunkSync(id, options);
```

```python [Python]
result = IO.read_stream_chunk_sync(id)
result = IO.read_stream_chunk_sync(id, options)
```

```go [Go]
result, _, err := client.IO.ReadStreamChunkSync(ctx, options.IoReadStreamChunkOptions{Id: id})
```

```rust [Rust]
let result = IO::read_stream_chunk_sync(IoReadStreamChunkOptions::new(id))?;
```

```cpp [C++]
auto result = IO::read_stream_chunk_sync(id);
auto result = IO::read_stream_chunk_sync(id, options);
```

:::

**Parameters** (the fields of `IoReadStreamChunkOptions`)

| Name                                                                                               | Type               | Required | Description                                            |
| -------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------ |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                            | `string`           | yes      | The stream session id returned by `IO.openReadStream`. |
| `maxBytes` (TypeScript, WebAssembly, Java, Python) · `MaxBytes` (C#, Go) · `max_bytes` (Rust, C++) | `number` \| `null` |          | The maximum number of bytes to return (default 65536). |

**Returns** [IoStreamChunk](/reference/sdk/models/i#IoStreamChunk): The next chunk and whether the stream ended

## readString {#readString}

Read a file into a UTF-8 string.

::: code-group

```ts [TypeScript]
const result = await IO.readString(path);
```

```ts [WebAssembly]
const result = IO.readString(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The file's UTF-8 text

## readStringSync {#readStringSync}

Read a file into a UTF-8 string. Synchronous variant of `IO.readString`.

::: code-group

```ts [TypeScript]
const result = IO.readStringSync(path);
```

```ts [WebAssembly]
const result = IO.readStringSync(options);
```

```csharp [C#]
var result = IO.ReadStringSync(path);
```

```java [Java]
var result = IO.readStringSync(path);
```

```python [Python]
result = IO.read_string_sync(path)
```

```go [Go]
result, _, err := client.IO.ReadStringSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::read_string_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::read_string_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The file's UTF-8 text

## readSync {#readSync}

Read a file into a byte array. Synchronous variant of `IO.read`.

::: code-group

```ts [TypeScript]
const result = IO.readSync(path);
```

```ts [WebAssembly]
const result = IO.readSync(options);
```

```csharp [C#]
var result = IO.ReadSync(path);
```

```java [Java]
var result = IO.readSync(path);
```

```python [Python]
result = IO.read_sync(path)
```

```go [Go]
result, _, err := client.IO.ReadSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::read_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::read_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoReadResult](/reference/sdk/models/i#IoReadResult): The file's bytes

## removeDir {#removeDir}

Remove an empty directory.

::: code-group

```ts [TypeScript]
const result = await IO.removeDir(path);
```

```ts [WebAssembly]
const result = IO.removeDir(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was removed

## removeDirAll {#removeDirAll}

Remove a directory and everything inside it.

::: code-group

```ts [TypeScript]
const result = await IO.removeDirAll(path);
```

```ts [WebAssembly]
const result = IO.removeDirAll(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was removed

## removeDirAllSync {#removeDirAllSync}

Remove a directory and everything inside it. Synchronous variant of `IO.removeDirAll`.

::: code-group

```ts [TypeScript]
const result = IO.removeDirAllSync(path);
```

```ts [WebAssembly]
const result = IO.removeDirAllSync(options);
```

```csharp [C#]
var result = IO.RemoveDirAllSync(path);
```

```java [Java]
var result = IO.removeDirAllSync(path);
```

```python [Python]
result = IO.remove_dir_all_sync(path)
```

```go [Go]
result, _, err := client.IO.RemoveDirAllSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::remove_dir_all_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::remove_dir_all_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was removed

## removeDirSync {#removeDirSync}

Remove an empty directory. Synchronous variant of `IO.removeDir`.

::: code-group

```ts [TypeScript]
const result = IO.removeDirSync(path);
```

```ts [WebAssembly]
const result = IO.removeDirSync(options);
```

```csharp [C#]
var result = IO.RemoveDirSync(path);
```

```java [Java]
var result = IO.removeDirSync(path);
```

```python [Python]
result = IO.remove_dir_sync(path)
```

```go [Go]
result, _, err := client.IO.RemoveDirSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::remove_dir_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::remove_dir_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The directory was removed

## removeFile {#removeFile}

Remove a file.

::: code-group

```ts [TypeScript]
const result = await IO.removeFile(path);
```

```ts [WebAssembly]
const result = IO.removeFile(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was removed

## removeFileSync {#removeFileSync}

Remove a file. Synchronous variant of `IO.removeFile`.

::: code-group

```ts [TypeScript]
const result = IO.removeFileSync(path);
```

```ts [WebAssembly]
const result = IO.removeFileSync(options);
```

```csharp [C#]
var result = IO.RemoveFileSync(path);
```

```java [Java]
var result = IO.removeFileSync(path);
```

```python [Python]
result = IO.remove_file_sync(path)
```

```go [Go]
result, _, err := client.IO.RemoveFileSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::remove_file_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::remove_file_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was removed

## rename {#rename}

Rename or move a file from one path to another.

::: code-group

```ts [TypeScript]
const result = await IO.rename(from, to);
```

```ts [WebAssembly]
const result = IO.rename(options);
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

| Name                                                                        | Type     | Required | Description           |
| --------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go) | `string` | yes      | The source path.      |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)     | `string` | yes      | The destination path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was renamed

## renameSync {#renameSync}

Rename or move a file from one path to another. Synchronous variant of `IO.rename`.

::: code-group

```ts [TypeScript]
const result = IO.renameSync(from, to);
```

```ts [WebAssembly]
const result = IO.renameSync(options);
```

```csharp [C#]
var result = IO.RenameSync(from, to);
```

```java [Java]
var result = IO.renameSync(from, to);
```

```python [Python]
result = IO.rename_sync(from, to)
```

```go [Go]
result, _, err := client.IO.RenameSync(ctx, options.IoTransferOptions{From: from, To: to})
```

```rust [Rust]
let result = IO::rename_sync(IoTransferOptions::new(from, to))?;
```

```cpp [C++]
auto result = IO::rename_sync(from, to);
```

:::

**Parameters** (the fields of `IoTransferOptions`)

| Name                                                                        | Type     | Required | Description           |
| --------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go) | `string` | yes      | The source path.      |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)     | `string` | yes      | The destination path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was renamed

## saveFile {#saveFile}

Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. The picker is unavailable in browser, WASM and memory filesystem contexts.

::: code-group

```ts [TypeScript]
const result = await IO.saveFile();
const result = await IO.saveFile(filters);
const result = await IO.saveFile(filters, options);
```

```ts [WebAssembly]
const result = IO.saveFile(options);
```

```csharp [C#]
var result = IO.SaveFile();
var result = IO.SaveFile(filters);
var result = IO.SaveFile(filters, options);
```

```java [Java]
var result = IO.saveFile();
var result = IO.saveFile(filters);
var result = IO.saveFile(filters, options);
```

```python [Python]
result = IO.save_file()
result = IO.save_file(filters)
result = IO.save_file(filters, options)
```

```go [Go]
result, _, err := client.IO.SaveFile(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::save_file(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::save_file();
auto result = IO::save_file(filters);
auto result = IO::save_file(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen save file path (at most one)

## saveFileSync {#saveFileSync}

Open the host's native save picker for one file and return the chosen path, or an empty list when cancelled. Synchronous variant of `IO.saveFile`.

::: code-group

```ts [TypeScript]
const result = IO.saveFileSync();
const result = IO.saveFileSync(filters);
const result = IO.saveFileSync(filters, options);
```

```ts [WebAssembly]
const result = IO.saveFileSync(options);
```

```csharp [C#]
var result = IO.SaveFileSync();
var result = IO.SaveFileSync(filters);
var result = IO.SaveFileSync(filters, options);
```

```java [Java]
var result = IO.saveFileSync();
var result = IO.saveFileSync(filters);
var result = IO.saveFileSync(filters, options);
```

```python [Python]
result = IO.save_file_sync()
result = IO.save_file_sync(filters)
result = IO.save_file_sync(filters, options)
```

```go [Go]
result, _, err := client.IO.SaveFileSync(ctx, options.IoPickerOptions{})
```

```rust [Rust]
let result = IO::save_file_sync(IoPickerOptions::default())?;
```

```cpp [C++]
auto result = IO::save_file_sync();
auto result = IO::save_file_sync(filters);
auto result = IO::save_file_sync(filters, options);
```

:::

**Parameters** (the fields of `IoPickerOptions`)

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

**Returns** [IoPickResult](/reference/sdk/models/i#IoPickResult): The chosen save file path (at most one)

## setModifiedTime {#setModifiedTime}

Set when a file was last modified, in milliseconds since the Unix epoch (default: now).

::: code-group

```ts [TypeScript]
const result = await IO.setModifiedTime(path);
const result = await IO.setModifiedTime(path, options);
```

```ts [WebAssembly]
const result = IO.setModifiedTime(options);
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

| Name                                                                                                     | Type               | Required | Description                                                                |
| -------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------------- |
| `modifiedMs` (TypeScript, WebAssembly, Java, Python) · `ModifiedMs` (C#, Go) · `modified_ms` (Rust, C++) | `number` \| `null` |          | The modification time in milliseconds since the Unix epoch (default: now). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                              | `string`           | yes      | The file path.                                                             |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The modification time was set

## setModifiedTimeSync {#setModifiedTimeSync}

Set when a file was last modified, in milliseconds since the Unix epoch (default: now). Synchronous variant of `IO.setModifiedTime`.

::: code-group

```ts [TypeScript]
const result = IO.setModifiedTimeSync(path);
const result = IO.setModifiedTimeSync(path, options);
```

```ts [WebAssembly]
const result = IO.setModifiedTimeSync(options);
```

```csharp [C#]
var result = IO.SetModifiedTimeSync(path);
var result = IO.SetModifiedTimeSync(path, options);
```

```java [Java]
var result = IO.setModifiedTimeSync(path);
var result = IO.setModifiedTimeSync(path, options);
```

```python [Python]
result = IO.set_modified_time_sync(path)
result = IO.set_modified_time_sync(path, options)
```

```go [Go]
result, _, err := client.IO.SetModifiedTimeSync(ctx, options.IoSetModifiedOptions{Path: path})
```

```rust [Rust]
let result = IO::set_modified_time_sync(IoSetModifiedOptions::new(path))?;
```

```cpp [C++]
auto result = IO::set_modified_time_sync(path);
auto result = IO::set_modified_time_sync(path, options);
```

:::

**Parameters** (the fields of `IoSetModifiedOptions`)

| Name                                                                                                     | Type               | Required | Description                                                                |
| -------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------------- |
| `modifiedMs` (TypeScript, WebAssembly, Java, Python) · `ModifiedMs` (C#, Go) · `modified_ms` (Rust, C++) | `number` \| `null` |          | The modification time in milliseconds since the Unix epoch (default: now). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                              | `string`           | yes      | The file path.                                                             |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The modification time was set

## stat {#stat}

Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted.

::: code-group

```ts [TypeScript]
const result = await IO.stat(path);
```

```ts [WebAssembly]
const result = IO.stat(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoStat](/reference/sdk/models/i#IoStat): The path stat

## statSync {#statSync}

Return what a path is (file, directory or symbolic link), its size in bytes and its modified, created and accessed times in milliseconds since the Unix epoch. Times the file system does not record are omitted. Synchronous variant of `IO.stat`.

::: code-group

```ts [TypeScript]
const result = IO.statSync(path);
```

```ts [WebAssembly]
const result = IO.statSync(options);
```

```csharp [C#]
var result = IO.StatSync(path);
```

```java [Java]
var result = IO.statSync(path);
```

```python [Python]
result = IO.stat_sync(path)
```

```go [Go]
result, _, err := client.IO.StatSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::stat_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::stat_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [IoStat](/reference/sdk/models/i#IoStat): The path stat

## tempDir {#tempDir}

Return the temporary directory used by the active filesystem context.

::: code-group

```ts [TypeScript]
const result = await IO.tempDir();
```

```ts [WebAssembly]
const result = IO.tempDir();
```

```csharp [C#]
var result = IO.TempDir();
```

```java [Java]
var result = IO.tempDir();
```

```python [Python]
result = IO.temp_dir()
```

```go [Go]
result, _, err := client.IO.TempDir(ctx)
```

```rust [Rust]
let result = IO::temp_dir()?;
```

```cpp [C++]
auto result = IO::temp_dir();
```

:::

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The temporary directory path

## tempDirSync {#tempDirSync}

Return the temporary directory used by the active filesystem context. Synchronous variant of `IO.tempDir`.

::: code-group

```ts [TypeScript]
const result = IO.tempDirSync();
```

```ts [WebAssembly]
const result = IO.tempDirSync();
```

```csharp [C#]
var result = IO.TempDirSync();
```

```java [Java]
var result = IO.tempDirSync();
```

```python [Python]
result = IO.temp_dir_sync()
```

```go [Go]
result, _, err := client.IO.TempDirSync(ctx)
```

```rust [Rust]
let result = IO::temp_dir_sync()?;
```

```cpp [C++]
auto result = IO::temp_dir_sync();
```

:::

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The temporary directory path

## tempPath {#tempPath}

Return a unique path inside the temporary directory (not created).

::: code-group

```ts [TypeScript]
const result = await IO.tempPath();
const result = await IO.tempPath(prefix);
```

```ts [WebAssembly]
const result = IO.tempPath(options);
```

```csharp [C#]
var result = IO.TempPath();
var result = IO.TempPath(prefix);
```

```java [Java]
var result = IO.tempPath();
var result = IO.tempPath(prefix);
```

```python [Python]
result = IO.temp_path()
result = IO.temp_path(prefix)
```

```go [Go]
result, _, err := client.IO.TempPath(ctx, options.IoTempPathOptions{})
```

```rust [Rust]
let result = IO::temp_path(IoTempPathOptions::default())?;
```

```cpp [C++]
auto result = IO::temp_path();
auto result = IO::temp_path(prefix);
```

:::

**Parameters** (the fields of `IoTempPathOptions`)

| Name                                                                            | Type               | Required | Description                             |
| ------------------------------------------------------------------------------- | ------------------ | -------- | --------------------------------------- |
| `prefix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Prefix` (C#, Go) | `string` \| `null` |          | The file-name prefix (default `osbtk`). |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The unique temporary path

## tempPathSync {#tempPathSync}

Return a unique path inside the temporary directory (not created). Synchronous variant of `IO.tempPath`.

::: code-group

```ts [TypeScript]
const result = IO.tempPathSync();
const result = IO.tempPathSync(prefix);
```

```ts [WebAssembly]
const result = IO.tempPathSync(options);
```

```csharp [C#]
var result = IO.TempPathSync();
var result = IO.TempPathSync(prefix);
```

```java [Java]
var result = IO.tempPathSync();
var result = IO.tempPathSync(prefix);
```

```python [Python]
result = IO.temp_path_sync()
result = IO.temp_path_sync(prefix)
```

```go [Go]
result, _, err := client.IO.TempPathSync(ctx, options.IoTempPathOptions{})
```

```rust [Rust]
let result = IO::temp_path_sync(IoTempPathOptions::default())?;
```

```cpp [C++]
auto result = IO::temp_path_sync();
auto result = IO::temp_path_sync(prefix);
```

:::

**Parameters** (the fields of `IoTempPathOptions`)

| Name                                                                            | Type               | Required | Description                             |
| ------------------------------------------------------------------------------- | ------------------ | -------- | --------------------------------------- |
| `prefix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Prefix` (C#, Go) | `string` \| `null` |          | The file-name prefix (default `osbtk`). |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The unique temporary path

## touch {#touch}

Create a file when it is missing, then set its modification time to now.

::: code-group

```ts [TypeScript]
const result = await IO.touch(path);
```

```ts [WebAssembly]
const result = IO.touch(options);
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

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was touched

## touchSync {#touchSync}

Create a file when it is missing, then set its modification time to now. Synchronous variant of `IO.touch`.

::: code-group

```ts [TypeScript]
const result = IO.touchSync(path);
```

```ts [WebAssembly]
const result = IO.touchSync(options);
```

```csharp [C#]
var result = IO.TouchSync(path);
```

```java [Java]
var result = IO.touchSync(path);
```

```python [Python]
result = IO.touch_sync(path)
```

```go [Go]
result, _, err := client.IO.TouchSync(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = IO::touch_sync(PathOptions::new(path))?;
```

```cpp [C++]
auto result = IO::touch_sync(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The file was touched

## write {#write}

Write bytes to a file and return whether the content was written, the written content and resolved path.

::: code-group

```ts [TypeScript]
const result = await IO.write(path, content);
```

```ts [WebAssembly]
const result = IO.write(options);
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

| Name                                                                              | Type        | Required | Description                |
| --------------------------------------------------------------------------------- | ----------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to write.        |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`    | yes      | The destination file path. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag

## writeBlob {#writeBlob}

Write a binary payload to a file and return the written bytes' write result.

::: code-group

```ts [TypeScript]
const result = await IO.writeBlob(path, blob);
```

```ts [WebAssembly]
const result = IO.writeBlob(options);
```

```csharp [C#]
var result = IO.WriteBlob(path, blob);
```

```java [Java]
var result = IO.writeBlob(path, blob);
```

```python [Python]
result = IO.write_blob(path, blob)
```

```go [Go]
result, _, err := client.IO.WriteBlob(ctx, options.IoWriteBlobOptions{Blob: blob, Path: path})
```

```rust [Rust]
let result = IO::write_blob(IoWriteBlobOptions::new(blob, path))?;
```

```cpp [C++]
auto result = IO::write_blob(path, blob);
```

:::

**Parameters** (the fields of `IoWriteBlobOptions`)

| Name                                                                        | Type                                     | Required | Description                |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------- |
| `blob` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blob` (C#, Go) | [IoBlob](/reference/sdk/models/i#IoBlob) | yes      | The blob to write.         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string`                                 | yes      | The destination file path. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag

## writeBlobSync {#writeBlobSync}

Write a binary payload to a file and return the written bytes' write result. Synchronous variant of `IO.writeBlob`.

::: code-group

```ts [TypeScript]
const result = IO.writeBlobSync(path, blob);
```

```ts [WebAssembly]
const result = IO.writeBlobSync(options);
```

```csharp [C#]
var result = IO.WriteBlobSync(path, blob);
```

```java [Java]
var result = IO.writeBlobSync(path, blob);
```

```python [Python]
result = IO.write_blob_sync(path, blob)
```

```go [Go]
result, _, err := client.IO.WriteBlobSync(ctx, options.IoWriteBlobOptions{Blob: blob, Path: path})
```

```rust [Rust]
let result = IO::write_blob_sync(IoWriteBlobOptions::new(blob, path))?;
```

```cpp [C++]
auto result = IO::write_blob_sync(path, blob);
```

:::

**Parameters** (the fields of `IoWriteBlobOptions`)

| Name                                                                        | Type                                     | Required | Description                |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------- |
| `blob` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blob` (C#, Go) | [IoBlob](/reference/sdk/models/i#IoBlob) | yes      | The blob to write.         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string`                                 | yes      | The destination file path. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag

## writeBuffer {#writeBuffer}

Write a byte buffer to a file and return the written buffer's write result.

::: code-group

```ts [TypeScript]
const result = await IO.writeBuffer(path, buffer);
```

```ts [WebAssembly]
const result = IO.writeBuffer(options);
```

```csharp [C#]
var result = IO.WriteBuffer(path, buffer);
```

```java [Java]
var result = IO.writeBuffer(path, buffer);
```

```python [Python]
result = IO.write_buffer(path, buffer)
```

```go [Go]
result, _, err := client.IO.WriteBuffer(ctx, options.IoWriteBufferOptions{Buffer: buffer, Path: path})
```

```rust [Rust]
let result = IO::write_buffer(IoWriteBufferOptions::new(buffer, path))?;
```

```cpp [C++]
auto result = IO::write_buffer(path, buffer);
```

:::

**Parameters** (the fields of `IoWriteBufferOptions`)

| Name                                                                            | Type                                         | Required | Description                |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------- |
| `buffer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Buffer` (C#, Go) | [IoBuffer](/reference/sdk/models/i#IoBuffer) | yes      | The buffer to write.       |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                     | yes      | The destination file path. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag

## writeBufferSync {#writeBufferSync}

Write a byte buffer to a file and return the written buffer's write result. Synchronous variant of `IO.writeBuffer`.

::: code-group

```ts [TypeScript]
const result = IO.writeBufferSync(path, buffer);
```

```ts [WebAssembly]
const result = IO.writeBufferSync(options);
```

```csharp [C#]
var result = IO.WriteBufferSync(path, buffer);
```

```java [Java]
var result = IO.writeBufferSync(path, buffer);
```

```python [Python]
result = IO.write_buffer_sync(path, buffer)
```

```go [Go]
result, _, err := client.IO.WriteBufferSync(ctx, options.IoWriteBufferOptions{Buffer: buffer, Path: path})
```

```rust [Rust]
let result = IO::write_buffer_sync(IoWriteBufferOptions::new(buffer, path))?;
```

```cpp [C++]
auto result = IO::write_buffer_sync(path, buffer);
```

:::

**Parameters** (the fields of `IoWriteBufferOptions`)

| Name                                                                            | Type                                         | Required | Description                |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------- |
| `buffer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Buffer` (C#, Go) | [IoBuffer](/reference/sdk/models/i#IoBuffer) | yes      | The buffer to write.       |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                     | yes      | The destination file path. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag

## writeStreamChunk {#writeStreamChunk}

Append a chunk of bytes to an open write stream.

::: code-group

```ts [TypeScript]
const result = await IO.writeStreamChunk(id, content);
```

```ts [WebAssembly]
const result = IO.writeStreamChunk(options);
```

```csharp [C#]
var result = IO.WriteStreamChunk(id, content);
```

```java [Java]
var result = IO.writeStreamChunk(id, content);
```

```python [Python]
result = IO.write_stream_chunk(id, content)
```

```go [Go]
result, _, err := client.IO.WriteStreamChunk(ctx, options.IoWriteStreamChunkOptions{Content: content, Id: id})
```

```rust [Rust]
let result = IO::write_stream_chunk(IoWriteStreamChunkOptions::new(content, id))?;
```

```cpp [C++]
auto result = IO::write_stream_chunk(id, content);
```

:::

**Parameters** (the fields of `IoWriteStreamChunkOptions`)

| Name                                                                              | Type        | Required | Description                                             |
| --------------------------------------------------------------------------------- | ----------- | -------- | ------------------------------------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to append to the stream.                      |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)           | `string`    | yes      | The stream session id returned by `IO.openWriteStream`. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The chunk was appended

## writeStreamChunkSync {#writeStreamChunkSync}

Append a chunk of bytes to an open write stream. Synchronous variant of `IO.writeStreamChunk`.

::: code-group

```ts [TypeScript]
const result = IO.writeStreamChunkSync(id, content);
```

```ts [WebAssembly]
const result = IO.writeStreamChunkSync(options);
```

```csharp [C#]
var result = IO.WriteStreamChunkSync(id, content);
```

```java [Java]
var result = IO.writeStreamChunkSync(id, content);
```

```python [Python]
result = IO.write_stream_chunk_sync(id, content)
```

```go [Go]
result, _, err := client.IO.WriteStreamChunkSync(ctx, options.IoWriteStreamChunkOptions{Content: content, Id: id})
```

```rust [Rust]
let result = IO::write_stream_chunk_sync(IoWriteStreamChunkOptions::new(content, id))?;
```

```cpp [C++]
auto result = IO::write_stream_chunk_sync(id, content);
```

:::

**Parameters** (the fields of `IoWriteStreamChunkOptions`)

| Name                                                                              | Type        | Required | Description                                             |
| --------------------------------------------------------------------------------- | ----------- | -------- | ------------------------------------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to append to the stream.                      |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)           | `string`    | yes      | The stream session id returned by `IO.openWriteStream`. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The chunk was appended

## writeString {#writeString}

Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.

::: code-group

```ts [TypeScript]
const result = await IO.writeString(path, content);
```

```ts [WebAssembly]
const result = IO.writeString(options);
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

| Name                                                                              | Type     | Required | Description                |
| --------------------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `string` | yes      | The UTF-8 text to write.   |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` | yes      | The destination file path. |

**Returns** [IoWriteTextResult](/reference/sdk/models/i#IoWriteTextResult): The written text, resolved file path and persisted flag

## writeStringSync {#writeStringSync}

Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.writeString`.

::: code-group

```ts [TypeScript]
const result = IO.writeStringSync(path, content);
```

```ts [WebAssembly]
const result = IO.writeStringSync(options);
```

```csharp [C#]
var result = IO.WriteStringSync(path, content);
```

```java [Java]
var result = IO.writeStringSync(path, content);
```

```python [Python]
result = IO.write_string_sync(path, content)
```

```go [Go]
result, _, err := client.IO.WriteStringSync(ctx, options.IoWriteTextOptions{Content: content, Path: path})
```

```rust [Rust]
let result = IO::write_string_sync(IoWriteTextOptions::new(content, path))?;
```

```cpp [C++]
auto result = IO::write_string_sync(path, content);
```

:::

**Parameters** (the fields of `IoWriteTextOptions`)

| Name                                                                              | Type     | Required | Description                |
| --------------------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `string` | yes      | The UTF-8 text to write.   |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` | yes      | The destination file path. |

**Returns** [IoWriteTextResult](/reference/sdk/models/i#IoWriteTextResult): The written text, resolved file path and persisted flag

## writeSync {#writeSync}

Write bytes to a file and return whether the content was written, the written content and resolved path. Synchronous variant of `IO.write`.

::: code-group

```ts [TypeScript]
const result = IO.writeSync(path, content);
```

```ts [WebAssembly]
const result = IO.writeSync(options);
```

```csharp [C#]
var result = IO.WriteSync(path, content);
```

```java [Java]
var result = IO.writeSync(path, content);
```

```python [Python]
result = IO.write_sync(path, content)
```

```go [Go]
result, _, err := client.IO.WriteSync(ctx, options.IoWriteOptions{Content: content, Path: path})
```

```rust [Rust]
let result = IO::write_sync(IoWriteOptions::new(content, path))?;
```

```cpp [C++]
auto result = IO::write_sync(path, content);
```

:::

**Parameters** (the fields of `IoWriteOptions`)

| Name                                                                              | Type        | Required | Description                |
| --------------------------------------------------------------------------------- | ----------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to write.        |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`    | yes      | The destination file path. |

**Returns** [IoWriteResult](/reference/sdk/models/i#IoWriteResult): The written bytes, resolved file path and persisted flag
