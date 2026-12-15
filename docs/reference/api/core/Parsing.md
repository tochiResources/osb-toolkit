# Parsing

The osbClient `Parsing` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `exportOsu`

Serialize a beatmap model back to .osu text.

```ts
exportOsu(beatmap: Beatmap): ExportOsuResult
exportOsu(options: ExportOsuOptions): ExportOsuResult
```

**Options — `ExportOsuOptions`**

A request to export a beatmap as `.osu` text.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap to serialize. |

### `exportOsz`

Pack the listed files into an .osz archive and return its manifest.

```ts
exportOsz(files: string[], output: string): OszManifest
exportOsz(options: OszExportOptions): OszManifest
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
importOsz(outputDir: string, path: string): OszManifest
importOsz(options: OszImportOptions): OszManifest
```

**Options — `OszImportOptions`**

An `.osz` import request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `outputDir` | `string` | yes | The directory to extract into. |
| `path` | `string` | yes | The `.osz` path. |

### `parseOsb`

Parse .osb storyboard text into a sprite-count summary.

```ts
parseOsb(text: string): ParseOsbResult
parseOsb(options: TextOptions): ParseOsbResult
```

**Options — `TextOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `parseOsu`

Parse .osu beatmap text into the typed beatmap model.

```ts
parseOsu(text: string): Beatmap
parseOsu(options: TextOptions): Beatmap
```

**Options — `TextOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `parseOsuFile`

Parse a .osu beatmap file into the typed beatmap model.

```ts
parseOsuFile(path: string): Beatmap
parseOsuFile(options: PathOptions): Beatmap
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |

### `simplify`

Simplify a polyline with Douglas-Peucker tolerance.

```ts
simplify(points: Vector2[], tolerance: number): PointListResult
simplify(options: SimplifyOptions): PointListResult
```

**Options — `SimplifyOptions`**

A Douglas-Peucker simplification request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `points` | `Vector2[]` | yes | The polyline to simplify. |
| `tolerance` | `number` | yes | The maximum deviation to allow. |
