# Diagnostics

The abstract stateless osbClient `Diagnostics` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `diagnoseBeatmap`

Diagnose a beatmap model for timing, structure and metadata issues.

```ts
static diagnoseBeatmap(beatmap: Beatmap): DiagnosticReport
static diagnoseBeatmap(options: DiagnoseBeatmapOptions): DiagnosticReport
```

**Options — `DiagnoseBeatmapOptions`**

A diagnostics request for the beatmap model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `beatmap` | `Beatmap` | yes | The beatmap model. |

### `diagnoseOsb`

Diagnose .osb storyboard text for parse and authoring issues.

```ts
static diagnoseOsb(text: string): DiagnosticReport
static diagnoseOsb(options: TextRequestOptions): DiagnosticReport
```

**Options — `TextRequestOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `diagnoseOsu`

Diagnose .osu beatmap text for timing and structure issues.

```ts
static diagnoseOsu(text: string): DiagnosticReport
static diagnoseOsu(options: TextRequestOptions): DiagnosticReport
```

**Options — `TextRequestOptions`**

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The text payload. |

### `diagnoseStoryboard`

Diagnose a storyboard model for command, timing and overlap issues.

```ts
static diagnoseStoryboard(storyboard: Storyboard): DiagnosticReport
static diagnoseStoryboard(options: DiagnoseStoryboardOptions): DiagnosticReport
```

**Options — `DiagnoseStoryboardOptions`**

A diagnostics request for the storyboard model.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `storyboard` | `Storyboard` | yes | The storyboard model. |
