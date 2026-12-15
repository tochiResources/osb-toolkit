# Sample

The osbClient `Sample` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

The new sample handle

```ts
create(path: string, time: number): Sample
create(path: string, time: number, volume: number | null): Sample
create(path: string, time: number, volume: number | null, layer: string | null): Sample
create(options: CreateSampleOptions): Sample
```

**Options — `CreateSampleOptions`**

Create a sound sample on a layer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The sample path (relative to the mapset). |
| `time` | `number` | yes | The sample time in milliseconds. |
| `volume` | `number | null` | no | The sample volume (`0..=100`). |
| `layer` | `string | null` | no | The target layer name (omitted when `layerHandle` is set). |

### `info`

The sample's state and identity

```ts
info(): SampleInfo
```

### `setExclude`

Acknowledged

```ts
setExclude(exclude: boolean): void
setExclude(options: SampleExcludeOptions): void
```

**Options — `SampleExcludeOptions`**

Set a sample's excluded flag.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `exclude` | `boolean` | yes | Whether the sample is excluded from output. |

### `writeOsb`

The sample's `.osb` line

```ts
writeOsb(): string
writeOsb(exportSettings: ExportSettingsInput | null): string
writeOsb(options: SampleWriteOsbOptions): string
```

**Options — `SampleWriteOsbOptions`**

Write one sample to its `.osb` text line with writer settings.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `exportSettings` | `ExportSettingsInput | null` | no | The `exportSettings` value. |
