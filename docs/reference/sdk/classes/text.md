---
title: Text
outline: [2]
---

# Text

A library class: its methods are called on the class itself.

| Method                      | Summary                                                                                                                                       |
| --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| [createStyle](#createStyle) | Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in. |
| [layout](#layout)           | Lay out text against a bitmap glyph atlas and return positioned glyphs.                                                                       |
| [measure](#measure)         | Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.             |
| [plane](#plane)             | Create a 3D text node ready to add to a scene from laid-out glyphs.                                                                           |
| [render](#render)           | Render a whole text into one image with a font, style and image effects.                                                                      |
| [renderUnits](#renderUnits) | Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.         |

## createStyle {#createStyle}

Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.

::: code-group

```ts [TypeScript]
const result = Text.createStyle();
const result = Text.createStyle(size);
const result = Text.createStyle(size, color);
const result = Text.createStyle(size, color, font);
const result = Text.createStyle(size, color, font, options);
```

```ts [WebAssembly]
const result = Text.createStyle(options);
```

```csharp [C#]
var result = Text.CreateStyle();
var result = Text.CreateStyle(size);
var result = Text.CreateStyle(size, color);
var result = Text.CreateStyle(size, color, font);
var result = Text.CreateStyle(size, color, font, options);
```

```java [Java]
var result = Text.createStyle();
var result = Text.createStyle(size);
var result = Text.createStyle(size, color);
var result = Text.createStyle(size, color, font);
var result = Text.createStyle(size, color, font, options);
```

```python [Python]
result = Text.create_style()
result = Text.create_style(size)
result = Text.create_style(size, color)
result = Text.create_style(size, color, font)
result = Text.create_style(size, color, font, options)
```

```go [Go]
result, _, err := client.Text.CreateStyle(ctx, options.TextStyleCreateOptions{})
```

```rust [Rust]
let result = Text::create_style(TextStyleCreateOptions::default())?;
```

```cpp [C++]
auto result = Text::create_style();
auto result = Text::create_style(size);
auto result = Text::create_style(size, color);
auto result = Text::create_style(size, color, font);
auto result = Text::create_style(size, color, font, options);
```

:::

**Parameters** (the fields of `TextStyleCreateOptions`)

| Name                                                                                                              | Type                                                           | Required | Description                                                                                   |
| ----------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------- |
| `align` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Align` (C#, Go)                                     | [TextAlign](/reference/sdk/models/t#TextAlign)                 |          | How lines align inside the block.                                                             |
| `boxHeight` (TypeScript, WebAssembly, Java, Python) · `BoxHeight` (C#, Go) · `box_height` (Rust, C++)             | `number` \| `null`                                             |          | Paragraph box height; glyphs outside are clipped when rendered.                               |
| `boxWidth` (TypeScript, WebAssembly, Java, Python) · `BoxWidth` (C#, Go) · `box_width` (Rust, C++)                | `number` \| `null`                                             |          | Paragraph box width used for wrapping and alignment.                                          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                     | [Color4](/reference/sdk/models/c#Color4)                       |          | The fill color.                                                                               |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                             | [TextDirection](/reference/sdk/models/t#TextDirection)         |          | The reading direction.                                                                        |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                 | [ImageOptions](/reference/sdk/models/i#ImageOptions) \| `null` |          | Image effects (glow, shadow, outline, gradient, pattern, ...) applied to each rendered image. |
| `font` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Font` (C#, Go)                                       | [TextFont](/reference/sdk/models/t#TextFont)                   |          | The font.                                                                                     |
| `justify` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Justify` (C#, Go)                                 | [TextJustify](/reference/sdk/models/t#TextJustify) \| `null`   |          | Paragraph justification; overrides `align` when set.                                          |
| `kerning` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kerning` (C#, Go)                                 | [TextKernRun](/reference/sdk/models/t#TextKernRun)[]           |          | Per-character manual kerning runs.                                                            |
| `letterSpacing` (TypeScript, WebAssembly, Java, Python) · `LetterSpacing` (C#, Go) · `letter_spacing` (Rust, C++) | `number`                                                       |          | Extra space between characters in pixels (tracking).                                          |
| `lineHeight` (TypeScript, WebAssembly, Java, Python) · `LineHeight` (C#, Go) · `line_height` (Rust, C++)          | `number`                                                       |          | The line height as a multiple of the font's natural line height.                              |
| `maxWidth` (TypeScript, WebAssembly, Java, Python) · `MaxWidth` (C#, Go) · `max_width` (Rust, C++)                | `number` \| `null`                                             |          | Wrap horizontal lines longer than this many pixels at word boundaries.                        |
| `padding` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Padding` (C#, Go)                                 | `integer`                                                      |          | Transparent pixels around each rendered image, leaving room for effects.                      |
| `runs` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Runs` (C#, Go)                                       | [TextStyleRun](/reference/sdk/models/t#TextStyleRun)[]         |          | Per-character style runs.                                                                     |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                       | `number`                                                       |          | The font size in pixels (the em height).                                                      |
| `wordSpacing` (TypeScript, WebAssembly, Java, Python) · `WordSpacing` (C#, Go) · `word_spacing` (Rust, C++)       | `number`                                                       |          | Extra space added to whitespace characters in pixels.                                         |

**Returns** [TextStyle](/reference/sdk/models/t#TextStyle): The text style

## layout {#layout}

Lay out text against a bitmap glyph atlas and return positioned glyphs.

::: code-group

```ts [TypeScript]
const result = Text.layout(text, atlas);
const result = Text.layout(text, atlas, options);
```

```ts [WebAssembly]
const result = Text.layout(options);
```

```csharp [C#]
var result = Text.Layout(text, atlas);
var result = Text.Layout(text, atlas, options);
```

```java [Java]
var result = Text.layout(text, atlas);
var result = Text.layout(text, atlas, options);
```

```python [Python]
result = Text.layout(text, atlas)
result = Text.layout(text, atlas, options)
```

```go [Go]
result, _, err := client.Text.Layout(ctx, options.TextLayoutOptions{Atlas: atlas, Text: text})
```

```rust [Rust]
let result = Text::layout(TextLayoutOptions::new(atlas, text))?;
```

```cpp [C++]
auto result = Text::layout(text, atlas);
auto result = Text::layout(text, atlas, options);
```

:::

**Parameters** (the fields of `TextLayoutOptions`)

| Name                                                                                                              | Type                                               | Required | Description         |
| ----------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------- |
| `atlas` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Atlas` (C#, Go)                                     | [GlyphAtlas](/reference/sdk/models/g#GlyphAtlas)   | yes      | The glyph atlas.    |
| `layoutOptions` (TypeScript, WebAssembly, Java, Python) · `LayoutOptions` (C#, Go) · `layout_options` (Rust, C++) | [TextOptions](/reference/sdk/models/t#TextOptions) |          | The layout options. |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                       | `string`                                           | yes      | The text.           |

**Returns** [TextLayoutResult](/reference/sdk/models/t#TextLayoutResult): The laid-out glyphs

## measure {#measure}

Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.

::: code-group

```ts [TypeScript]
const result = Text.measure(text);
const result = Text.measure(text, style);
```

```ts [WebAssembly]
const result = Text.measure(options);
```

```csharp [C#]
var result = Text.Measure(text);
var result = Text.Measure(text, style);
```

```java [Java]
var result = Text.measure(text);
var result = Text.measure(text, style);
```

```python [Python]
result = Text.measure(text)
result = Text.measure(text, style)
```

```go [Go]
result, _, err := client.Text.Measure(ctx, options.TextMeasureOptions{Text: text})
```

```rust [Rust]
let result = Text::measure(TextMeasureOptions::new(text))?;
```

```cpp [C++]
auto result = Text::measure(text);
auto result = Text::measure(text, style);
```

:::

**Parameters** (the fields of `TextMeasureOptions`)

| Name                                                                          | Type                                           | Required | Description |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------- |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go) | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.  |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)   | `string`                                       | yes      | The text.   |

**Returns** [TextMetrics](/reference/sdk/models/t#TextMetrics): The measured layout

## plane {#plane}

Create a 3D text node ready to add to a scene from laid-out glyphs.

::: code-group

```ts [TypeScript]
const result = Text.plane(text, atlas);
const result = Text.plane(text, atlas, options);
```

```ts [WebAssembly]
const result = Text.plane(options);
```

```csharp [C#]
var result = Text.Plane(text, atlas);
var result = Text.Plane(text, atlas, options);
```

```java [Java]
var result = Text.plane(text, atlas);
var result = Text.plane(text, atlas, options);
```

```python [Python]
result = Text.plane(text, atlas)
result = Text.plane(text, atlas, options)
```

```go [Go]
result, _, err := client.Text.Plane(ctx, options.TextLayoutOptions{Atlas: atlas, Text: text})
```

```rust [Rust]
let result = Text::plane(TextLayoutOptions::new(atlas, text))?;
```

```cpp [C++]
auto result = Text::plane(text, atlas);
auto result = Text::plane(text, atlas, options);
```

:::

**Parameters** (the fields of `TextLayoutOptions`)

| Name                                                                                                              | Type                                               | Required | Description         |
| ----------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------- |
| `atlas` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Atlas` (C#, Go)                                     | [GlyphAtlas](/reference/sdk/models/g#GlyphAtlas)   | yes      | The glyph atlas.    |
| `layoutOptions` (TypeScript, WebAssembly, Java, Python) · `LayoutOptions` (C#, Go) · `layout_options` (Rust, C++) | [TextOptions](/reference/sdk/models/t#TextOptions) |          | The layout options. |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                       | `string`                                           | yes      | The text.           |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): A text node ready for a scene

## render {#render}

Render a whole text into one image with a font, style and image effects.

::: code-group

```ts [TypeScript]
const result = Text.render(text, output);
const result = Text.render(text, output, style);
```

```ts [WebAssembly]
const result = Text.render(options);
```

```csharp [C#]
var result = Text.Render(text, output);
var result = Text.Render(text, output, style);
```

```java [Java]
var result = Text.render(text, output);
var result = Text.render(text, output, style);
```

```python [Python]
result = Text.render(text, output)
result = Text.render(text, output, style)
```

```go [Go]
result, _, err := client.Text.Render(ctx, options.TextRenderOptions{Output: output, Text: text})
```

```rust [Rust]
let result = Text::render(TextRenderOptions::new(output, text))?;
```

```cpp [C++]
auto result = Text::render(text, output);
auto result = Text::render(text, output, style);
```

:::

**Parameters** (the fields of `TextRenderOptions`)

| Name                                                                            | Type                                           | Required | Description                                               |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------------------------------------------------- |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`                                       | yes      | The output image path (its extension selects the format). |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)   | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.                                                |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)     | `string`                                       | yes      | The text.                                                 |

**Returns** [TextImage](/reference/sdk/models/t#TextImage): The rendered image and its layout

## renderUnits {#renderUnits}

Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.

::: code-group

```ts [TypeScript]
const result = Text.renderUnits(text, directory);
const result = Text.renderUnits(text, directory, unit);
const result = Text.renderUnits(text, directory, unit, style);
const result = Text.renderUnits(text, directory, unit, style, options);
```

```ts [WebAssembly]
const result = Text.renderUnits(options);
```

```csharp [C#]
var result = Text.RenderUnits(text, directory);
var result = Text.RenderUnits(text, directory, unit);
var result = Text.RenderUnits(text, directory, unit, style);
var result = Text.RenderUnits(text, directory, unit, style, options);
```

```java [Java]
var result = Text.renderUnits(text, directory);
var result = Text.renderUnits(text, directory, unit);
var result = Text.renderUnits(text, directory, unit, style);
var result = Text.renderUnits(text, directory, unit, style, options);
```

```python [Python]
result = Text.render_units(text, directory)
result = Text.render_units(text, directory, unit)
result = Text.render_units(text, directory, unit, style)
result = Text.render_units(text, directory, unit, style, options)
```

```go [Go]
result, _, err := client.Text.RenderUnits(ctx, options.TextUnitsOptions{Directory: directory, Text: text})
```

```rust [Rust]
let result = Text::render_units(TextUnitsOptions::new(directory, text))?;
```

```cpp [C++]
auto result = Text::render_units(text, directory);
auto result = Text::render_units(text, directory, unit);
auto result = Text::render_units(text, directory, unit, style);
auto result = Text::render_units(text, directory, unit, style, options);
```

:::

**Parameters** (the fields of `TextUnitsOptions`)

| Name                                                                                  | Type                                           | Required | Description                                                                    |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `cache` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cache` (C#, Go)         | `boolean`                                      |          | Reuse an existing image with the same content hash instead of re-rendering it. |
| `cleanup` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cleanup` (C#, Go)     | `boolean`                                      |          | Delete images in `directory` with `prefix` that this text no longer uses.      |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       | yes      | The output folder for the unit images.                                         |
| `prefix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Prefix` (C#, Go)       | `string`                                       |          | The file name prefix of the unit images.                                       |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.                                                                     |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text.                                                                      |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | How the text is split.                                                         |

**Returns** [TextUnitsResult](/reference/sdk/models/t#TextUnitsResult): The rendered units and the layout
