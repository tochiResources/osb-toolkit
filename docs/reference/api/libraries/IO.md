# IO

The abstract stateless osbClient `IO` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `copy`

Copy a file from one path to another.

```ts
static copy(from: string, to: string): void
static copy(options: IoTransferOptions): void
```

**Options — `IoTransferOptions`**

A request to copy or rename a path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `from` | `string` | yes | The source path. |
| `to` | `string` | yes | The destination path. |

### `createDirAll`

Create a directory and any missing parents.

```ts
static createDirAll(path: string): void
static createDirAll(options: PathOptions): void
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `environment`

Detect the host environment the filesystem bridge is running in.

```ts
static environment(): string
```

### `exists`

Whether a path exists.

```ts
static exists(path: string): boolean
static exists(options: PathOptions): boolean
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `fileSize`

Return the size of a file in bytes.

```ts
static fileSize(path: string): number
static fileSize(options: PathOptions): number
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `installGlobalHost`

Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.

```ts
static installGlobalHost(): string
```

### `isDir`

Whether a path is a directory.

```ts
static isDir(path: string): boolean
static isDir(options: PathOptions): boolean
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `isFile`

Whether a path is a regular file.

```ts
static isFile(path: string): boolean
static isFile(options: PathOptions): boolean
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `list`

List a directory's entry names, sorted.

```ts
static list(path: string): IoListResult
static list(options: PathOptions): IoListResult
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `read`

Read a file into a byte array.

```ts
static read(path: string): IoReadResult
static read(options: PathOptions): IoReadResult
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `readString`

Read a file into a UTF-8 string.

```ts
static readString(path: string): string
static readString(options: PathOptions): string
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `removeDirAll`

Remove a directory and everything inside it.

```ts
static removeDirAll(path: string): void
static removeDirAll(options: PathOptions): void
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `removeFile`

Remove a file.

```ts
static removeFile(path: string): void
static removeFile(options: PathOptions): void
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `rename`

Rename or move a file from one path to another.

```ts
static rename(from: string, to: string): void
static rename(options: IoTransferOptions): void
```

**Options — `IoTransferOptions`**

A request to copy or rename a path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `from` | `string` | yes | The source path. |
| `to` | `string` | yes | The destination path. |

### `write`

Write bytes to a file and return whether the content was written, the written content and resolved path.

```ts
static write(content: number[], path: string): IoWriteResult
static write(options: IoWriteOptions): IoWriteResult
```

**Options — `IoWriteOptions`**

A request to write raw bytes to a file.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `content` | `number[]` | yes | The bytes to write. |
| `path` | `string` | yes | The destination file path. |

### `writeString`

Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.

```ts
static writeString(content: string, path: string): IoWriteTextResult
static writeString(options: IoWriteTextOptions): IoWriteTextResult
```

**Options — `IoWriteTextOptions`**

A request to write UTF-8 text to a file.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `content` | `string` | yes | The UTF-8 text to write. |
| `path` | `string` | yes | The destination file path. |
