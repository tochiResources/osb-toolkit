# Diagnostics

The clean `Diagnostics` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `diagnoseBeatmap`

```ts
diagnoseBeatmap(beatmap: Beatmap): DiagnosticReport
diagnoseBeatmap(options: DiagnoseBeatmapOptions): DiagnosticReport
```

**Options — `DiagnoseBeatmapOptions`**

A diagnostics request for the beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `diagnoseOsb`

```ts
diagnoseOsb(text: string): DiagnosticReport
diagnoseOsb(options: TextOptions): DiagnosticReport
```

**Options — `TextOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `diagnoseOsu`

```ts
diagnoseOsu(text: string): DiagnosticReport
diagnoseOsu(options: TextOptions): DiagnosticReport
```

**Options — `TextOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `diagnoseStoryboard`

```ts
diagnoseStoryboard(storyboard: Storyboard): DiagnosticReport
diagnoseStoryboard(options: DiagnoseStoryboardOptions): DiagnosticReport
```

**Options — `DiagnoseStoryboardOptions`**

A diagnostics request for the storyboard model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `storyboard` | `Storyboard` | yes | The storyboard model. |
