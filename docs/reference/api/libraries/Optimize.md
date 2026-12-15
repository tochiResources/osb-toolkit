# Optimize

The abstract stateless osbClient `Optimize` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `exportOsb`

Re-export .osb storyboard text using the requested writer settings.

```ts
static exportOsb(text: string): string
static exportOsb(text: string, exportSettings: ExportSettingsInput | null): string
static exportOsb(options: ExportOsbOptions): string
```

**Options — `ExportOsbOptions`**

A direct `.osb` export request from raw text.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The `.osb` storyboard text to re-export. |
| `exportSettings` | `ExportSettingsInput | null` | no | Optional writer/export settings. |

### `exportStoryboard`

Export a storyboard model to .osb text using the requested writer settings.

```ts
static exportStoryboard(storyboard: Storyboard): string
static exportStoryboard(storyboard: Storyboard, exportSettings: ExportSettingsInput | null): string
static exportStoryboard(options: ExportStoryboardOptions): string
```

**Options — `ExportStoryboardOptions`**

A direct `.osb` export request from a storyboard model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `storyboard` | `Storyboard` | yes | The storyboard model to export. |
| `exportSettings` | `ExportSettingsInput | null` | no | Optional writer/export settings. |

### `optimizeOsb`

Optimize .osb storyboard text and return the rewritten text with statistics.

```ts
static optimizeOsb(options: OptimizeOptionsInput, text: string): OptimizeResult
static optimizeOsb(options: OptimizeOptionsInput, text: string, exportSettings: ExportSettingsInput | null): OptimizeResult
static optimizeOsb(options: OptimizeOptions): OptimizeResult
```

**Options — `OptimizeOptions`**

An `.osb` optimization request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `options` | `OptimizeOptionsInput` | yes | The optimization options. |
| `text` | `string` | yes | The `.osb` storyboard text. |
| `exportSettings` | `ExportSettingsInput | null` | no | Optional writer/export settings for the optimized `.osb` text. |

### `optimizeOsu`

Remove duplicate or unnecessary timing points from .osu text and return statistics.

```ts
static optimizeOsu(text: string): OptimizeOsuResult
static optimizeOsu(options: OptimizeOsuOptions): OptimizeOsuResult
```

**Options — `OptimizeOsuOptions`**

An `.osu` optimization request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The `.osu` beatmap text. |

### `optimizeStoryboard`

Optimize a storyboard model and return the rewritten .osb text with statistics.

```ts
static optimizeStoryboard(options: OptimizeOptionsInput, storyboard: Storyboard): OptimizeResult
static optimizeStoryboard(options: OptimizeOptionsInput, storyboard: Storyboard, exportSettings: ExportSettingsInput | null): OptimizeResult
static optimizeStoryboard(options: OptimizeStoryboardOptions): OptimizeResult
```

**Options — `OptimizeStoryboardOptions`**

A live-model optimization/export request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `options` | `OptimizeOptionsInput` | yes | The optimization options. |
| `storyboard` | `Storyboard` | yes | The storyboard model (`Generator.storyboard` shape). |
| `exportSettings` | `ExportSettingsInput | null` | no | Optional writer/export settings for the optimized `.osb` text. |
