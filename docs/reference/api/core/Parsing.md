# Parsing

The abstract stateless osbClient `Parsing` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `exportOsu`

Serialize a beatmap model back to .osu text.

```ts
static exportOsu(beatmap: Beatmap): ExportOsuResult
static exportOsu(options: ExportOsuOptions): ExportOsuResult
```

**Options — `ExportOsuOptions`**

A request to export a beatmap as `.osu` text.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap to serialize. |

### `exportOsz`

Pack the listed files into an .osz archive and return its manifest.

```ts
static exportOsz(files: string[], output: string): OszManifest
static exportOsz(options: OszExportOptions): OszManifest
```

**Options — `OszExportOptions`**

An `.osz` export request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `files` | `string[]` | yes | The files to pack (they are stored under their base names). |
| `output` | `string` | yes | The output `.osz` path. |

### `importOsz`

Extract an .osz archive into a directory and return its manifest.

```ts
static importOsz(outputDir: string, path: string): OszManifest
static importOsz(options: OszImportOptions): OszManifest
```

**Options — `OszImportOptions`**

An `.osz` import request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `outputDir` | `string` | yes | The directory to extract into. |
| `path` | `string` | yes | The `.osz` path. |

### `parseGltf`

Parse a glTF binary or text mesh into a 3D mesh node.

```ts
static parseGltf(bytes: number[]): Node3d
static parseGltf(bytes: number[], parseOptions: ObjParseOptions): Node3d
static parseGltf(options: ParseBytesOptions): Node3d
```

**Options — `ParseBytesOptions`**

A binary STL/GLB parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bytes` | `number[]` | yes | The file bytes. |
| `parseOptions` | `ObjParseOptions` | no | Parsing/material options. |

### `parseObj`

Parse Wavefront OBJ text into a 3D mesh node.

```ts
static parseObj(text: string): Node3d
static parseObj(text: string, parseOptions: ObjParseOptions): Node3d
static parseObj(options: ParseObjOptions): Node3d
```

**Options — `ParseObjOptions`**

A text-based OBJ parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The OBJ text. |
| `parseOptions` | `ObjParseOptions` | no | Parsing/material options. |

### `parseOsb`

Parse .osb storyboard text into a sprite-count summary.

```ts
static parseOsb(text: string): ParseOsbResult
static parseOsb(options: TextRequestOptions): ParseOsbResult
```

**Options — `TextRequestOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `parseOsu`

Parse .osu beatmap text into the typed beatmap model.

```ts
static parseOsu(text: string): Beatmap
static parseOsu(options: TextRequestOptions): Beatmap
```

**Options — `TextRequestOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `parseOsuFile`

Parse a .osu beatmap file into the typed beatmap model.

```ts
static parseOsuFile(path: string): Beatmap
static parseOsuFile(options: PathOptions): Beatmap
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `parseStl`

Parse binary or text STL mesh data into a 3D mesh node.

```ts
static parseStl(bytes: number[]): Node3d
static parseStl(bytes: number[], parseOptions: ObjParseOptions): Node3d
static parseStl(options: ParseBytesOptions): Node3d
```

**Options — `ParseBytesOptions`**

A binary STL/GLB parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bytes` | `number[]` | yes | The file bytes. |
| `parseOptions` | `ObjParseOptions` | no | Parsing/material options. |

### `simplify`

Simplify a polyline with Douglas-Peucker tolerance.

```ts
static simplify(points: Vector2[], tolerance: number): PointListResult
static simplify(options: SimplifyOptions): PointListResult
```

**Options — `SimplifyOptions`**

A Douglas-Peucker simplification request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `points` | `Vector2[]` | yes | The polyline to simplify. |
| `tolerance` | `number` | yes | The maximum deviation to allow. |
