---
title: Models · D
outline: [2]
---

# Models · D

## DiagnoseBeatmapRequest {#DiagnoseBeatmapRequest}

A diagnostics request for the beatmap model.

| Name                                                                              | Type                                       | Required | Description        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model. |

## DiagnoseStoryboardRequest {#DiagnoseStoryboardRequest}

A diagnostics request for the storyboard model.

| Name                                                                                    | Type                                             | Required | Description           |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------- |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) | yes      | The storyboard model. |

## Diagnostic {#Diagnostic}

A single diagnostic finding.

| Name                                                                                | Type                                                             | Required | Description                                                |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `code` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Code` (C#, Go)         | [DiagnosticCode](/reference/sdk/models/d#DiagnosticCode)         | yes      | The diagnostic code.                                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)       | `integer` \| `null`                                              |          | The layer index, when the finding is layer-scoped.         |
| `message` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Message` (C#, Go)   | `string`                                                         | yes      | A human-readable description.                              |
| `severity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Severity` (C#, Go) | [DiagnosticSeverity](/reference/sdk/models/d#DiagnosticSeverity) | yes      | The severity.                                              |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)     | `integer` \| `null`                                              |          | The sprite index, when the finding is sprite-scoped.       |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)         | `number` \| `null`                                               |          | The time in milliseconds, when the finding is time-scoped. |

## DiagnosticCode {#DiagnosticCode}

A stable, machine-readable diagnostic code.

The code is the source of truth: it is the enum, and its wire value is the
dotted code string (e.g. `osb.command.overlap`).

One of `"osb.sprite.empty_texture"`, `"osb.sprite.high_command_cost"`, `"osb.command.invalid_range"`, `"osb.command.noop"`, `"osb.command.duplicate"`, `"osb.command.overlap"`, `"osb.command.split_recommended"`, `"osb.command.scale_conflict"`, `"osb.command.move_conflict"`, `"osb.sprite.invisible"`, `"osb.frame.sprites"`, `"osb.frame.batches"`, `"osb.frame.commands"`, `"osb.frame.hidden_commands"`, `"osb.frame.screen_fill"`, `"osb.frame.texture_memory"`, `"osb.layer.empty"`, `"osb.loop.invalid_count"`, `"osb.loop.empty"`, `"osb.trigger.invalid_range"`, `"osb.trigger.empty"`, `"osb.text.malformed_line"`, `"osu.audio.missing"`, `"osu.timing.none"`, `"osu.hitobjects.none"`, `"osu.timing.invalid"`, `"osu.timing.overlap"`, `"osu.hitobject.offscreen"`, `"osu.stacking.overflow"`.

## DiagnosticReport {#DiagnosticReport}

A report: the findings plus per-severity counts.

| Name                                                                                                           | Type                                               | Required | Description                       |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | --------------------------------- |
| `diagnostics` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Diagnostics` (C#, Go)                      | [Diagnostic](/reference/sdk/models/d#Diagnostic)[] | yes      | The findings, in analysis order.  |
| `errorCount` (TypeScript, WebAssembly, Java, Python) · `ErrorCount` (C#, Go) · `error_count` (Rust, C++)       | `integer`                                          | yes      | The number of `Error` findings.   |
| `infoCount` (TypeScript, WebAssembly, Java, Python) · `InfoCount` (C#, Go) · `info_count` (Rust, C++)          | `integer`                                          | yes      | The number of `Info` findings.    |
| `warningCount` (TypeScript, WebAssembly, Java, Python) · `WarningCount` (C#, Go) · `warning_count` (Rust, C++) | `integer`                                          | yes      | The number of `Warning` findings. |

## DiagnosticSeverity {#DiagnosticSeverity}

The severity of a diagnostic.

One of `"Info"`, `"Warning"`, `"Error"`.

## DifficultyRangeRequest {#DifficultyRangeRequest}

Scale a difficulty setting between min, mid and max across difficulty 0..10.

| Name                                                                                    | Type     | Required | Description                               |
| --------------------------------------------------------------------------------------- | -------- | -------- | ----------------------------------------- |
| `difficulty` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Difficulty` (C#, Go) | `number` | yes      | The difficulty setting value in `0..=10`. |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)               | `number` | yes      | The output value at difficulty `10`.      |
| `mid` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mid` (C#, Go)               | `number` | yes      | The output value at difficulty `5`.       |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)               | `number` | yes      | The output value at difficulty `0`.       |

## DimensionKind {#DimensionKind}

The dimension of a scene, camera or node value.

One of `"2d"`, `"3d"`.

## DOFSpriteInfo {#DOFSpriteInfo}

Depth-of-field fallback sprite metadata.

| Name                                                                                                        | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)                               | `integer` |          | The minimum LOD/detail level at which the fallback applies. |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                           | `number`  |          | The fallback opacity multiplier.                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`  |          | The fallback texture path.                                  |
