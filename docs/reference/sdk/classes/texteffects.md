---
title: TextEffects
outline: [2]
---

# TextEffects

A library class: its methods are called on the class itself.

| Method                            | Summary                                                                                      |
| --------------------------------- | -------------------------------------------------------------------------------------------- |
| [createNumbers](#createNumbers)   | Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.  |
| [createTimecode](#createTimecode) | Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults. |

## createNumbers {#createNumbers}

Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TextEffects.createNumbers(
    formatType,
    formatRandomValues,
    formatValue,
    formatDecimalPlaces,
    formatCurrentTimeDate,
    fillAndStrokePosition,
    fillAndStrokeDisplayOptions,
    fillAndStrokeFillColor,
    fillAndStrokeStrokeColor,
    fillAndStrokeStrokeWidth,
    size,
    tracking,
    proportionalSpacing,
    compositeOnOriginal
);
```

```ts [WebAssembly]
const result = TextEffects.createNumbers(options);
```

```csharp [C#]
var result = TextEffects.CreateNumbers(formatType, formatRandomValues, formatValue, formatDecimalPlaces, formatCurrentTimeDate, fillAndStrokePosition, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, size, tracking, proportionalSpacing, compositeOnOriginal);
```

```java [Java]
var result = TextEffects.createNumbers(formatType, formatRandomValues, formatValue, formatDecimalPlaces, formatCurrentTimeDate, fillAndStrokePosition, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, size, tracking, proportionalSpacing, compositeOnOriginal);
```

```python [Python]
result = TextEffects.create_numbers(formatType, formatRandomValues, formatValue, formatDecimalPlaces, formatCurrentTimeDate, fillAndStrokePosition, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, size, tracking, proportionalSpacing, compositeOnOriginal)
```

```go [Go]
result, _, err := client.TextEffects.CreateNumbers(ctx, options.CreateNumbersOptions{})
```

```rust [Rust]
let result = TextEffects::create_numbers(CreateNumbersOptions::default())?;
```

```cpp [C++]
auto result = TextEffects::create_numbers(format_type, format_random_values, format_value, format_decimal_places, format_current_time_date, fill_and_stroke_position, fill_and_stroke_display_options, fill_and_stroke_fill_color, fill_and_stroke_stroke_color, fill_and_stroke_stroke_width, size, tracking, proportional_spacing, composite_on_original);
```

:::

**Parameters** (the fields of `CreateNumbersOptions`)

| Name                                                                                                                                                           | Type                                                 | Required | Description                                                                                                                                                                 |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `compositeOnOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOnOriginal` (C#, Go) · `composite_on_original` (Rust, C++)                           | `boolean` \| `null`                                  |          | Composite On Original.                                                                                                                                                      |
| `fillAndStrokeDisplayOptions` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeDisplayOptions` (C#, Go) · `fill_and_stroke_display_options` (Rust, C++) | `integer` \| `null`                                  |          | Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).                                                                                   |
| `fillAndStrokeFillColor` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeFillColor` (C#, Go) · `fill_and_stroke_fill_color` (Rust, C++)                | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Fill Color.                                                                                                                                                                 |
| `fillAndStrokePosition` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokePosition` (C#, Go) · `fill_and_stroke_position` (Rust, C++)                    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                                                                                                                                   |
| `fillAndStrokeStrokeColor` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeStrokeColor` (C#, Go) · `fill_and_stroke_stroke_color` (Rust, C++)          | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Stroke Color.                                                                                                                                                               |
| `fillAndStrokeStrokeWidth` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeStrokeWidth` (C#, Go) · `fill_and_stroke_stroke_width` (Rust, C++)          | `number` \| `null`                                   |          | Stroke Width [range 0..50].                                                                                                                                                 |
| `formatCurrentTimeDate` (TypeScript, WebAssembly, Java, Python) · `FormatCurrentTimeDate` (C#, Go) · `format_current_time_date` (Rust, C++)                    | `boolean` \| `null`                                  |          | Current Time/Date.                                                                                                                                                          |
| `formatDecimalPlaces` (TypeScript, WebAssembly, Java, Python) · `FormatDecimalPlaces` (C#, Go) · `format_decimal_places` (Rust, C++)                           | `number` \| `null`                                   |          | Decimal Places [range 0..10].                                                                                                                                               |
| `formatRandomValues` (TypeScript, WebAssembly, Java, Python) · `FormatRandomValues` (C#, Go) · `format_random_values` (Rust, C++)                              | `boolean` \| `null`                                  |          | Random Values.                                                                                                                                                              |
| `formatType` (TypeScript, WebAssembly, Java, Python) · `FormatType` (C#, Go) · `format_type` (Rust, C++)                                                       | `integer` \| `null`                                  |          | Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal). |
| `formatValue` (TypeScript, WebAssembly, Java, Python) · `FormatValue` (C#, Go) · `format_value` (Rust, C++)                                                    | `number` \| `null`                                   |          | Value/Offset/Random Max [range -30000..30000].                                                                                                                              |
| `proportionalSpacing` (TypeScript, WebAssembly, Java, Python) · `ProportionalSpacing` (C#, Go) · `proportional_spacing` (Rust, C++)                            | `boolean` \| `null`                                  |          | Proportional Spacing.                                                                                                                                                       |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                                                                    | `number` \| `null`                                   |          | Size [range 0..512].                                                                                                                                                        |
| `tracking` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tracking` (C#, Go)                                                                            | `number` \| `null`                                   |          | Tracking [range -100..100].                                                                                                                                                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTimecode {#createTimecode}

Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TextEffects.createTimecode(
    displayFormat,
    timeSource,
    timeUnits,
    dropFrame,
    startingFrame,
    textPosition,
    textSize,
    textColor,
    showBox,
    boxColor,
    opacity,
    renderOnOriginal
);
```

```ts [WebAssembly]
const result = TextEffects.createTimecode(options);
```

```csharp [C#]
var result = TextEffects.CreateTimecode(displayFormat, timeSource, timeUnits, dropFrame, startingFrame, textPosition, textSize, textColor, showBox, boxColor, opacity, renderOnOriginal);
```

```java [Java]
var result = TextEffects.createTimecode(displayFormat, timeSource, timeUnits, dropFrame, startingFrame, textPosition, textSize, textColor, showBox, boxColor, opacity, renderOnOriginal);
```

```python [Python]
result = TextEffects.create_timecode(displayFormat, timeSource, timeUnits, dropFrame, startingFrame, textPosition, textSize, textColor, showBox, boxColor, opacity, renderOnOriginal)
```

```go [Go]
result, _, err := client.TextEffects.CreateTimecode(ctx, options.CreateTimecodeOptions{})
```

```rust [Rust]
let result = TextEffects::create_timecode(CreateTimecodeOptions::default())?;
```

```cpp [C++]
auto result = TextEffects::create_timecode(display_format, time_source, time_units, drop_frame, starting_frame, text_position, text_size, text_color, show_box, box_color, opacity, render_on_original);
```

:::

**Parameters** (the fields of `CreateTimecodeOptions`)

| Name                                                                                                                        | Type                                                 | Required | Description                                                                                         |
| --------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------- |
| `boxColor` (TypeScript, WebAssembly, Java, Python) · `BoxColor` (C#, Go) · `box_color` (Rust, C++)                          | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Box Color.                                                                                          |
| `displayFormat` (TypeScript, WebAssembly, Java, Python) · `DisplayFormat` (C#, Go) · `display_format` (Rust, C++)           | `integer` \| `null`                                  |          | Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)). |
| `dropFrame` (TypeScript, WebAssembly, Java, Python) · `DropFrame` (C#, Go) · `drop_frame` (Rust, C++)                       | `boolean` \| `null`                                  |          | Drop Frame.                                                                                         |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                           | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                             |
| `renderOnOriginal` (TypeScript, WebAssembly, Java, Python) · `RenderOnOriginal` (C#, Go) · `render_on_original` (Rust, C++) | `boolean` \| `null`                                  |          | Composite on Original.                                                                              |
| `showBox` (TypeScript, WebAssembly, Java, Python) · `ShowBox` (C#, Go) · `show_box` (Rust, C++)                             | `boolean` \| `null`                                  |          | Show Box.                                                                                           |
| `startingFrame` (TypeScript, WebAssembly, Java, Python) · `StartingFrame` (C#, Go) · `starting_frame` (Rust, C++)           | `number` \| `null`                                   |          | Starting Frame [range -1000000..1000000].                                                           |
| `textColor` (TypeScript, WebAssembly, Java, Python) · `TextColor` (C#, Go) · `text_color` (Rust, C++)                       | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Text Color.                                                                                         |
| `textPosition` (TypeScript, WebAssembly, Java, Python) · `TextPosition` (C#, Go) · `text_position` (Rust, C++)              | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Text Position.                                                                                      |
| `textSize` (TypeScript, WebAssembly, Java, Python) · `TextSize` (C#, Go) · `text_size` (Rust, C++)                          | `number` \| `null`                                   |          | Text Size [range 0..512].                                                                           |
| `timeSource` (TypeScript, WebAssembly, Java, Python) · `TimeSource` (C#, Go) · `time_source` (Rust, C++)                    | `integer` \| `null`                                  |          | Time Source (0: Layer Source, 1: Composition, 2: Custom).                                           |
| `timeUnits` (TypeScript, WebAssembly, Java, Python) · `TimeUnits` (C#, Go) · `time_units` (Rust, C++)                       | `number` \| `null`                                   |          | Time Units [range 1..120].                                                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
