# Parsing

The osbClient `Parsing` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `exportOsu`

The serialized .osu text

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

The written archive manifest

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

The extracted archive manifest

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

The storyboard summary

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

The parsed beatmap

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

The parsed beatmap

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

The simplified polyline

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
