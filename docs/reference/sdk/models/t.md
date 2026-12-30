---
title: Models · T
outline: [2]
---

# Models · T

## TextAlign {#TextAlign}

How lines (or columns) align inside the text block.

One of `"Start"`, `"Center"`, `"End"`.

## TextCaps {#TextCaps}

Capitalisation applied to a style run.

One of `"Normal"`, `"All"`, `"Small"`.

## TextDirection {#TextDirection}

The direction glyphs advance in.

One of `"LeftToRight"`, `"RightToLeft"`, `"TopToBottom"`, `"BottomToTop"`.

## TextFont {#TextFont}

Where a font comes from. With neither `path` nor `family` the built-in
8x8 bitmap font is used.

| Name                                                                            | Type                | Required | Description                                                                    |
| ------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------ |
| `family` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Family` (C#, Go) | `string` \| `null`  |          | An installed system font family or full name, e.g. `Arial` or `Segoe UI Bold`. |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer` \| `null` |          | The face index inside a font collection (`.ttc`).                              |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` \| `null`  |          | A `.ttf`/`.otf`/`.ttc` font file (relative paths resolve against the project). |

## TextGlyph {#TextGlyph}

Measured data for one character.

| Name                                                                                    | Type                                       | Required | Description                                                              |
| --------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `advance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Advance` (C#, Go)       | `number`                                   | yes      | The horizontal (or vertical) advance in pixels.                          |
| `baseline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Baseline` (C#, Go)     | `number`                                   | yes      | The baseline y relative to the text block.                               |
| `character` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Character` (C#, Go)   | `string`                                   | yes      | The character.                                                           |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)           | `integer`                                  | yes      | The character index in the source text.                                  |
| `line` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Line` (C#, Go)             | `integer`                                  | yes      | The laid-out line (or column) index.                                     |
| `paragraph` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Paragraph` (C#, Go)   | `integer`                                  | yes      | The paragraph index.                                                     |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The top-left corner of the character's cell, relative to the text block. |
| `sentence` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sentence` (C#, Go)     | `integer`                                  | yes      | The sentence index.                                                      |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)             | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The cell size (advance by line height).                                  |
| `whitespace` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Whitespace` (C#, Go) | `boolean`                                  | yes      | Whether the character is whitespace (never rendered on its own).         |
| `word` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Word` (C#, Go)             | `integer` \| `null`                        |          | The word index, when the character belongs to a word.                    |

## TextImage {#TextImage}

A rendered text image.

| Name                                                                              | Type                                               | Required | Description                                   |
| --------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | --------------------------------------------- |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)   | `integer`                                          | yes      | The image height in pixels, padding included. |
| `metrics` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Metrics` (C#, Go) | [TextMetrics](/reference/sdk/models/t#TextMetrics) | yes      | The measured layout.                          |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`                                           | yes      | The image path.                               |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)     | `integer`                                          | yes      | The image width in pixels, padding included.  |

## TextJustify {#TextJustify}

Paragraph justification (After Effects and CSS-like full justification).

One of `"Left"`, `"Right"`, `"Center"`, `"FullLeft"`, `"FullRight"`, `"FullCenter"`, `"FullAll"`.

## TextKernRun {#TextKernRun}

A manual kerning override over `length` characters (the amount is added
before each character in the run, in pixels).

| Name                                                                            | Type      | Required | Description                         |
| ------------------------------------------------------------------------------- | --------- | -------- | ----------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`  | yes      | Extra horizontal advance in pixels. |
| `length` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Length` (C#, Go) | `integer` | yes      | The run length in characters.       |

## TextLayoutRequest {#TextLayoutRequest}

A text layout/plane request.

| Name                                                                                                              | Type                                               | Required | Description         |
| ----------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------- |
| `atlas` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Atlas` (C#, Go)                                     | [GlyphAtlas](/reference/sdk/models/g#GlyphAtlas)   | yes      | The glyph atlas.    |
| `layoutOptions` (TypeScript, WebAssembly, Java, Python) · `LayoutOptions` (C#, Go) · `layout_options` (Rust, C++) | [TextOptions](/reference/sdk/models/t#TextOptions) |          | The layout options. |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                       | `string`                                           | yes      | The text.           |

## TextLayoutResult {#TextLayoutResult}

The laid-out glyphs.

| Name                                                                            | Type                                                             | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | --------------------- |
| `glyphs` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Glyphs` (C#, Go) | [PlacedGlyphOutput](/reference/sdk/models/p#PlacedGlyphOutput)[] | yes      | The glyph placements. |

## TextLine {#TextLine}

Measured data for one laid-out line (or column).

| Name                                                                                | Type                                       | Required | Description                                                  |
| ----------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------------------ |
| `baseline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Baseline` (C#, Go) | `number`                                   | yes      | The baseline y relative to the text block.                   |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The top-left corner of the line, relative to the text block. |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The line size.                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)         | `string`                                   | yes      | The line text.                                               |

## TextMeasureRequest {#TextMeasureRequest}

A request to measure a text without rendering it.

| Name                                                                          | Type                                           | Required | Description |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------- |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go) | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.  |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)   | `string`                                       | yes      | The text.   |

## TextMetrics {#TextMetrics}

The measured layout of a text.

| Name                                                                                                     | Type                                             | Required | Description                                                       |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `ascent` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ascent` (C#, Go)                          | `number`                                         | yes      | The font ascent in pixels.                                        |
| `baseline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Baseline` (C#, Go)                      | `number`                                         | yes      | The first line's baseline y.                                      |
| `descent` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Descent` (C#, Go)                        | `number`                                         | yes      | The font descent in pixels (negative below the baseline).         |
| `font` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Font` (C#, Go)                              | `string`                                         | yes      | The font actually used (a file path, a family name or `builtin`). |
| `glyphs` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Glyphs` (C#, Go)                          | [TextGlyph](/reference/sdk/models/t#TextGlyph)[] | yes      | Every character with its position and indices.                    |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                          | `number`                                         | yes      | The text block height in pixels (without padding).                |
| `lineHeight` (TypeScript, WebAssembly, Java, Python) · `LineHeight` (C#, Go) · `line_height` (Rust, C++) | `number`                                         | yes      | The distance between consecutive baselines in pixels.             |
| `lines` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lines` (C#, Go)                            | [TextLine](/reference/sdk/models/t#TextLine)[]   | yes      | The laid-out lines.                                               |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                            | `number`                                         | yes      | The text block width in pixels (without padding).                 |

## TextOptions {#TextOptions}

Text layout options.

| Name                                                                                                                    | Type                                               | Required | Description                   |
| ----------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                           | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | The tint.                     |
| `fallbackAdvance` (TypeScript, WebAssembly, Java, Python) · `FallbackAdvance` (C#, Go) · `fallback_advance` (Rust, C++) | `number` \| `null`                                 |          | The fallback advance.         |
| `lineSpacing` (TypeScript, WebAssembly, Java, Python) · `LineSpacing` (C#, Go) · `line_spacing` (Rust, C++)             | `number` \| `null`                                 |          | Line-height multiplier.       |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                         | `integer` \| `null`                                |          | The glyph origin id (`0..8`). |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                             | `number` \| `null`                                 |          | The glyph scale.              |
| `tracking` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tracking` (C#, Go)                                     | `number` \| `null`                                 |          | Extra tracking.               |

## TextRenderRequest {#TextRenderRequest}

A request to render a whole text into one image.

| Name                                                                            | Type                                           | Required | Description                                               |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------------------------------------------------- |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`                                       | yes      | The output image path (its extension selects the format). |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)   | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.                                                |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)     | `string`                                       | yes      | The text.                                                 |

## TextRequest {#TextRequest}

A request carrying a block of text (an effect script, `.osu` or `.osb`).

| Name                                                                        | Type     | Required | Description       |
| --------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The text payload. |

## TextStyle {#TextStyle}

The look and layout of a text.

Derived models: [TextStyleCreateRequest](/reference/sdk/models/t#TextStyleCreateRequest).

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

## TextStyleCreateRequest {#TextStyleCreateRequest}

A request to create a text style with defaults filled in.

Inherits [TextStyle](/reference/sdk/models/t#TextStyle).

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

## TextStyleRun {#TextStyleRun}

A style override over `length` characters (characters are counted from the
start of the text; runs are applied in order).

| Name                                                                                                              | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `baselineShift` (TypeScript, WebAssembly, Java, Python) · `BaselineShift` (C#, Go) · `baseline_shift` (Rust, C++) | `number` \| `null`                                     |          | Baseline shift in pixels (positive raises the baseline).                 |
| `caps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Caps` (C#, Go)                                       | [TextCaps](/reference/sdk/models/t#TextCaps) \| `null` |          | Capitalisation override.                                                 |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                     | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | Fill color override.                                                     |
| `fauxBold` (TypeScript, WebAssembly, Java, Python) · `FauxBold` (C#, Go) · `faux_bold` (Rust, C++)                | `boolean`                                              |          | Faux bold.                                                               |
| `fauxItalic` (TypeScript, WebAssembly, Java, Python) · `FauxItalic` (C#, Go) · `faux_italic` (Rust, C++)          | `boolean`                                              |          | Faux italic.                                                             |
| `length` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Length` (C#, Go)                                   | `integer`                                              | yes      | The run length in characters.                                            |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                       | `number` \| `null`                                     |          | Font size override.                                                      |
| `tracking` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tracking` (C#, Go)                               | `number` \| `null`                                     |          | Extra tracking in pixels between characters (replaces `letter_spacing`). |

## TextUnit {#TextUnit}

How text is split into separately rendered units.

One of `"Letter"`, `"Word"`, `"Sentence"`, `"Line"`, `"Paragraph"`, `"All"`.

## TextUnitImage {#TextUnitImage}

One rendered text unit.

| Name                                                                                                  | Type                                       | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                       | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The unit's center relative to the text block's top-left corner.          |
| `glyphs` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Glyphs` (C#, Go)                       | `integer`[]                                | yes      | The indices (into `metrics.glyphs`) of the unit's characters.            |
| `imageSize` (TypeScript, WebAssembly, Java, Python) · `ImageSize` (C#, Go) · `image_size` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The image size in pixels, padding included.                              |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                         | `integer`                                  | yes      | The unit index.                                                          |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                           | `string`                                   | yes      | The unit image path (shared by every unit with the same text and style). |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                           | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The unit size without padding.                                           |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                           | `string`                                   | yes      | The unit text.                                                           |

## TextUnitsRequest {#TextUnitsRequest}

A request to render each unit of a text into its own cached image.

| Name                                                                                  | Type                                           | Required | Description                                                                    |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `cache` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cache` (C#, Go)         | `boolean`                                      |          | Reuse an existing image with the same content hash instead of re-rendering it. |
| `cleanup` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cleanup` (C#, Go)     | `boolean`                                      |          | Delete images in `directory` with `prefix` that this text no longer uses.      |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       | yes      | The output folder for the unit images.                                         |
| `prefix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Prefix` (C#, Go)       | `string`                                       |          | The file name prefix of the unit images.                                       |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.                                                                     |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text.                                                                      |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | How the text is split.                                                         |

## TextUnitsResult {#TextUnitsResult}

The rendered units of a text.

| Name                                                                                | Type                                                     | Required | Description                                                                |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | -------------------------------------------------------------------------- |
| `metrics` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Metrics` (C#, Go)   | [TextMetrics](/reference/sdk/models/t#TextMetrics)       | yes      | The measured layout.                                                       |
| `removed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Removed` (C#, Go)   | `integer`                                                | yes      | The number of stale images deleted by `cleanup`.                           |
| `rendered` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rendered` (C#, Go) | `integer`                                                | yes      | The number of images rendered by this call (the rest came from the cache). |
| `units` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Units` (C#, Go)       | [TextUnitImage](/reference/sdk/models/t#TextUnitImage)[] | yes      | The rendered units in reading order (whitespace-only units are skipped).   |

## Timeline {#Timeline}

A timeline: clips plus nested groups sharing the same time coordinate.

| Name                                                                                | Type                                                   | Required | Description         |
| ----------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Timeline](/reference/sdk/models/t#Timeline)[]         |          | Nested timelines.   |
| `clips` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clips` (C#, Go)       | [TimelineClip](/reference/sdk/models/t#TimelineClip)[] |          | The timeline clips. |

## TimelineAddRequest {#TimelineAddRequest}

Add a keyframe channel clip to a timeline at a start time.

| Name                                                                                | Type                                                 | Required | Description                   |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d)       | yes      | The channel to add as a clip. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                   |          | The clip start time.          |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree.            |

## TimelineAllClipsRequest {#TimelineAllClipsRequest}

Return every clip in a timeline tree in shared time coordinates.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineChildCountRequest {#TimelineChildCountRequest}

Return the number of direct child timelines.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineClip {#TimelineClip}

A timeline clip: a channel placed at `start` (key times are clip-relative).

| Name                                                                          | Type                                                 | Required | Description                          |
| ----------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------ |
| `keys` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keys` (C#, Go)   | [TimelineKey](/reference/sdk/models/t#TimelineKey)[] |          | The clip's keys.                     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go) | `number`                                             |          | The clip start time in milliseconds. |

## TimelineClipCountRequest {#TimelineClipCountRequest}

Return the total number of clips across a timeline tree.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineClipItem {#TimelineClipItem}

A keyframe channel clip placed at a start time.

| Name                                                                              | Type                                           | Required | Description                          |
| --------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------ |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d) | yes      | The clip's keyframe channel.         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)     | `number`                                       | yes      | The clip start time in milliseconds. |

## TimelineClipListResult {#TimelineClipListResult}

A list of timeline clips.

| Name                                                                          | Type                                                           | Required | Description          |
| ----------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | -------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [TimelineClipItem](/reference/sdk/models/t#TimelineClipItem)[] | yes      | The flattened clips. |

## TimelineContext {#TimelineContext}

A timeline context: a timeline hosted by a world or scene that can contain
scenes and owns switchable mapsets/difficulties for generator context queries.

| Name                                                                                                                       | Type                                       | Required | Description                                                           |
| -------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------------------------------------------------- |
| `activeDifficulty` (TypeScript, WebAssembly, Java, Python) · `ActiveDifficulty` (C#, Go) · `active_difficulty` (Rust, C++) | `string` \| `null`                         |          | The selected difficulty name (`.osu` `version`) in the active mapset. |
| `activeMapset` (TypeScript, WebAssembly, Java, Python) · `ActiveMapset` (C#, Go) · `active_mapset` (Rust, C++)             | `string` \| `null`                         |          | The selected mapset name.                                             |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                            | `number` \| `null`                         |          | The timeline's end time in milliseconds.                              |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                              | `integer` \| `null`                        |          | The timeline's selection index (largest active index wins).           |
| `mapsets` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapsets` (C#, Go)                                          | [Mapset](/reference/sdk/models/m#Mapset)[] |          | Mapsets assigned to the timeline.                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                | `string` \| `null`                         |          | A label for debugging.                                                |
| `scenes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scenes` (C#, Go)                                            | [Scene](/reference/sdk/models/s#Scene)[]   |          | Scenes hosted by the timeline.                                        |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                      | `number` \| `null`                         |          | The timeline's start time in milliseconds.                            |

## TimelineContextAddSceneRequest {#TimelineContextAddSceneRequest}

Wire request for `TimelineContext.addScene` with its payload fields.

| Name                                                                                | Type                                                       | Required | Description             |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ----------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)       | [Scene](/reference/sdk/models/s#Scene)                     | yes      | The scene to add.       |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update. |

## TimelineContextAssignDifficultyRequest {#TimelineContextAssignDifficultyRequest}

Wire request for `TimelineContext.assignDifficulty` with its payload fields.

| Name                                                                                | Type                                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ----------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)   | [Beatmap](/reference/sdk/models/b#Beatmap)                 | yes      | The `.osu` beatmap to assign as a difficulty.                     |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)     | `string` \| `null`                                         |          | The target mapset name (defaults to the active mapset).           |
| `select` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Select` (C#, Go)     | `boolean` \| `null`                                        |          | Whether to select the newly assigned difficulty (default `true`). |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update.                                           |

## TimelineContextAssignMapsetRequest {#TimelineContextAssignMapsetRequest}

Wire request for `TimelineContext.assignMapset` with its payload fields.

| Name                                                                                | Type                                                       | Required | Description                                                   |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------- |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)     | [Mapset](/reference/sdk/models/m#Mapset)                   | yes      | The mapset to assign (replaces a same-named mapset).          |
| `select` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Select` (C#, Go)     | `boolean` \| `null`                                        |          | Whether to select the newly assigned mapset (default `true`). |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update.                                       |

## TimelineContextCreateRequest {#TimelineContextCreateRequest}

Wire request for `TimelineContext.create` with its payload fields.

| Name                                                                                                  | Type                | Required | Description                                |
| ----------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`  |          | The timeline's end time in milliseconds.   |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                         | `integer` \| `null` |          | The timeline's selection index.            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`  |          | An optional label for the timeline.        |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` \| `null`  |          | The timeline's start time in milliseconds. |

## TimelineContextInfo {#TimelineContextInfo}

Information about the active timeline context and its switchable beatmap.

| Name                                                                                                                       | Type                                                 | Required | Description                                                   |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------- |
| `activeDifficulty` (TypeScript, WebAssembly, Java, Python) · `ActiveDifficulty` (C#, Go) · `active_difficulty` (Rust, C++) | `string` \| `null`                                   |          | The active difficulty name.                                   |
| `activeMapset` (TypeScript, WebAssembly, Java, Python) · `ActiveMapset` (C#, Go) · `active_mapset` (Rust, C++)             | `string` \| `null`                                   |          | The active mapset name.                                       |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                          | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null` |          | The active `.osu` beatmap, when one is selected.              |
| `bpm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bpm` (C#, Go)                                                  | `number` \| `null`                                   |          | The active beatmap's BPM at the queried time, when available. |
| `difficultyCount` (TypeScript, WebAssembly, Java, Python) · `DifficultyCount` (C#, Go) · `difficulty_count` (Rust, C++)    | `integer`                                            | yes      | Number of difficulties in the active mapset.                  |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                              | `integer` \| `null`                                  |          | The timeline's selection index.                               |
| `mapsetCount` (TypeScript, WebAssembly, Java, Python) · `MapsetCount` (C#, Go) · `mapset_count` (Rust, C++)                | `integer`                                            | yes      | Number of assigned mapsets.                                   |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                | `string` \| `null`                                   |          | The timeline's name.                                          |

## TimelineContextRequest {#TimelineContextRequest}

A timeline inspection request.

| Name                                                                                | Type                                                       | Required | Description              |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to inspect. |

## TimelineContextSelectDifficultyRequest {#TimelineContextSelectDifficultyRequest}

Wire request for `TimelineContext.selectDifficulty` with its payload fields.

| Name                                                                                    | Type                                                       | Required | Description                                         |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------- |
| `difficulty` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Difficulty` (C#, Go) | `string`                                                   | yes      | The difficulty name (`.osu` `version`) to activate. |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)         | `string` \| `null`                                         |          | The mapset name (defaults to the active mapset).    |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)     | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update.                             |

## TimelineContextSelectMapsetRequest {#TimelineContextSelectMapsetRequest}

Wire request for `TimelineContext.selectMapset` with its payload fields.

| Name                                                                                | Type                                                       | Required | Description                  |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ---------------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)         | `string`                                                   | yes      | The mapset name to activate. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update.      |

## TimelineContextTimeRequest {#TimelineContextTimeRequest}

A timeline context info query at a time.

| Name                                                                                | Type                                                       | Required | Description                                                     |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)         | `number` \| `null`                                         |          | The time in milliseconds used for the BPM sample (default `0`). |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to inspect.                                        |

## TimelineDurationRequest {#TimelineDurationRequest}

Return a timeline tree's latest clip end time.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineFlushRequest {#TimelineFlushRequest}

Flatten a timeline tree and resolve every clip to absolute time.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineGroupRequest {#TimelineGroupRequest}

Add a child timeline group and return the updated timeline.

| Name                                                                                | Type                                                           | Required | Description                  |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ---------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)       | [TimelineTree](/reference/sdk/models/t#TimelineTree) \| `null` |          | The child timeline to group. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree)           | yes      | The timeline tree.           |

## TimelineKey {#TimelineKey}

A timeline keyframe: a time, a value vector and an optional easing id.

| Name                                                                            | Type                | Required | Description                                              |
| ------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | `integer` \| `null` |          | The easing id applied from this key.                     |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`            | yes      | The key time in milliseconds.                            |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | `number`[]          |          | The key value (1-4 components depending on the channel). |

## TimelineMergeRequest {#TimelineMergeRequest}

Overlay another timeline's clips and children onto a timeline.

| Name                                                                                | Type                                                 | Required | Description         |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------- |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)       | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The other timeline. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree.  |

## TimelineNewRequest {#TimelineNewRequest}

Create an empty timeline model.

A `object`.

## TimelineRepeatRequest {#TimelineRepeatRequest}

Tile a timeline several times, optionally ping-ponging alternate copies.

| Name                                                                                               | Type                                                 | Required | Description                           |
| -------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                      | `integer` \| `null`                                  |          | The repeat count.                     |
| `pingPong` (TypeScript, WebAssembly, Java, Python) · `PingPong` (C#, Go) · `ping_pong` (Rust, C++) | `boolean` \| `null`                                  |          | Whether alternating copies ping-pong. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree.                    |

## TimelineResult {#TimelineResult}

A timeline tree value.

| Name                                                                          | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineReverseRequest {#TimelineReverseRequest}

Reverse a timeline in time about a start and end time.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                   |          | The range end.     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                   |          | The range start.   |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineScaleRequest {#TimelineScaleRequest}

Scale a timeline in time about an anchor by a factor.

| Name                                                                                | Type                                                 | Required | Description              |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)     | `number` \| `null`                                   |          | The scaling anchor time. |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go)     | `number`                                             | yes      | The scaling factor.      |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree.       |

## TimelineShiftRequest {#TimelineShiftRequest}

Shift a timeline and its children by a delta in milliseconds.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go)       | `number`                                             | yes      | The shift delta.   |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineSliceRequest {#TimelineSliceRequest}

Extract a sub-timeline over a time range and rebase it to zero.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                   |          | The slice end.     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number`                                             | yes      | The slice start.   |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineStaggerRequest {#TimelineStaggerRequest}

Offset each clip in a timeline by an index times a step.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)         | `number`                                             | yes      | The stagger step.  |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineTimeRangeRequest {#TimelineTimeRangeRequest}

Return a timeline's occupied start and end time, or null when empty.

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

## TimelineTree {#TimelineTree}

A timeline tree of clips and nested child timelines.

| Name                                                                                | Type                                                           | Required | Description                 |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | --------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree)[]         |          | The nested child timelines. |
| `clips` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clips` (C#, Go)       | [TimelineClipItem](/reference/sdk/models/t#TimelineClipItem)[] |          | The timeline clips.         |

## TimeRangeResult {#TimeRangeResult}

A keyframed span (`None` when a node has no keys).

| Name                                                                          | Type               | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------ | -------- | --------------------------- |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)     | `number` \| `null` |          | The latest keyframe time.   |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go) | `number` \| `null` |          | The earliest keyframe time. |

## TimeRequest {#TimeRequest}

A time query.

| Name                                                                        | Type     | Required | Description               |
| --------------------------------------------------------------------------- | -------- | -------- | ------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number` | yes      | The time in milliseconds. |

## TimingPointsResult {#TimingPointsResult}

A list of red (uninherited) timing points.

| Name                                                                                                           | Type                                                   | Required | Description            |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------- |
| `timingPoints` (TypeScript, WebAssembly, Java, Python) · `TimingPoints` (C#, Go) · `timing_points` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint)[] | yes      | The red timing points. |

## TimingTick {#TimingTick}

A timing tick emitted by `ForEachTick`/`Beatmap.timingTicks`.

| Name                                                                                                        | Type                                                 | Required | Description                                                  |
| ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------ |
| `beatCount` (TypeScript, WebAssembly, Java, Python) · `BeatCount` (C#, Go) · `beat_count` (Rust, C++)       | `integer`                                            | yes      | The beat index since the governing timing point.             |
| `tickCount` (TypeScript, WebAssembly, Java, Python) · `TickCount` (C#, Go) · `tick_count` (Rust, C++)       | `integer`                                            | yes      | The subdivision/tick index since the governing timing point. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                 | `number`                                             | yes      | The tick time in milliseconds.                               |
| `timingPoint` (TypeScript, WebAssembly, Java, Python) · `TimingPoint` (C#, Go) · `timing_point` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint) | yes      | The red timing point governing the tick.                     |

## TimingTickRequest {#TimingTickRequest}

A stateless `Beatmap.timingTicks` request.

| Name                                                                                                        | Type                                       | Required | Description                                                         |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                           | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model.                                                  |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)             | `number`                                   | yes      | The range end time in milliseconds.                                 |
| `snapDivisor` (TypeScript, WebAssembly, Java, Python) · `SnapDivisor` (C#, Go) · `snap_divisor` (Rust, C++) | `integer`                                  | yes      | The subdivision count per beat (for example `4` for quarter beats). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)       | `number`                                   | yes      | The range start time in milliseconds.                               |

## TimingTickSpanRequest {#TimingTickSpanRequest}

A runtime `Generator.timingTicks` request against the active beatmap.

| Name                                                                                                        | Type      | Required | Description                                                         |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)             | `number`  | yes      | The range end time in milliseconds.                                 |
| `snapDivisor` (TypeScript, WebAssembly, Java, Python) · `SnapDivisor` (C#, Go) · `snap_divisor` (Rust, C++) | `integer` | yes      | The subdivision count per beat (for example `4` for quarter beats). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)       | `number`  | yes      | The range start time in milliseconds.                               |

## TimingTicksResult {#TimingTicksResult}

A list of timing ticks.

| Name                                                                          | Type                                               | Required | Description              |
| ----------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------ |
| `ticks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ticks` (C#, Go) | [TimingTick](/reference/sdk/models/t#TimingTick)[] | yes      | The ticks in time order. |

## Transform2d {#Transform2d}

A node's static transform channels.

| Name                                                                                | Type                                                     | Required | Description                       |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | --------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)     | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | The rotation/scale pivot.         |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)       | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | Tint color.                       |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | Opacity in `0..=1`.               |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | Translation in storyboard pixels. |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | Rotation in radians.              |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)       | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | Per-axis scale.                   |

## TransformTimeline2d {#TransformTimeline2d}

A 2D node's per-field transform timeline.

| Name                                                                                | Type                                         | Required | Description                    |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)     | [Timeline](/reference/sdk/models/t#Timeline) |          | Anchor offset over time.       |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)       | [Timeline](/reference/sdk/models/t#Timeline) |          | Colour multiplier over time.   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)   | [Timeline](/reference/sdk/models/t#Timeline) |          | Opacity multiplier over time.  |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go) | [Timeline](/reference/sdk/models/t#Timeline) |          | Position offset over time.     |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go) | [Timeline](/reference/sdk/models/t#Timeline) |          | Additional rotation over time. |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)       | [Timeline](/reference/sdk/models/t#Timeline) |          | Additional scale over time.    |

## TransformTimeline3d {#TransformTimeline3d}

A 3D node's per-field transform timeline.

| Name                                                                                                  | Type                                         | Required | Description                                                             |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Timeline](/reference/sdk/models/t#Timeline) |          | Colour multiplier over time.                                            |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | [Timeline](/reference/sdk/models/t#Timeline) |          | Opacity multiplier over time.                                           |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)             | [Timeline](/reference/sdk/models/t#Timeline) |          | Additional quaternion rotation over time (4 components `[x, y, z, w]`). |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                         | [Timeline](/reference/sdk/models/t#Timeline) |          | Pivot offset over time.                                                 |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                   | [Timeline](/reference/sdk/models/t#Timeline) |          | Position offset over time.                                              |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                   | [Timeline](/reference/sdk/models/t#Timeline) |          | Additional rotation over time.                                          |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++) | [Timeline](/reference/sdk/models/t#Timeline) |          | Additional per-axis X rotation over time (overrides `rotation.x`).      |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++) | [Timeline](/reference/sdk/models/t#Timeline) |          | Additional per-axis Y rotation over time (overrides `rotation.y`).      |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++) | [Timeline](/reference/sdk/models/t#Timeline) |          | Additional per-axis Z rotation over time (overrides `rotation.z`).      |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                         | [Timeline](/reference/sdk/models/t#Timeline) |          | Additional scale over time.                                             |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)          | [Timeline](/reference/sdk/models/t#Timeline) |          | Depth offset over time.                                                 |

## Triangle2d {#Triangle2d}

A filled triangle leaf inside a 2D scene.

| Name                                                                                                        | Type                                             | Required | Description                                         |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                             |          | The texture size used for scale conversion.         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)   | yes      | The texture anchor origin.                          |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                             | [Channel2d](/reference/sdk/models/c#Channel2d)[] |          | The three triangle points in local coordinates.     |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                         | yes      | The triangle texture path (relative to the mapset). |

## Triangle2dConfigureRequest {#Triangle2dConfigureRequest}

Set a 2D triangle's static configuration and geometry.

Inherits [Sprite2dConfigureRequest](/reference/sdk/models/s#Sprite2dConfigureRequest) → [Node2dConfigureRequest](/reference/sdk/models/n#Node2dConfigureRequest) → [Object2dConfigureRequest](/reference/sdk/models/o#Object2dConfigureRequest) → [Object2dConfiguration](/reference/sdk/models/o#Object2dConfiguration).

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object2d](/reference/sdk/models/o#Object2d) \| `null`             |          |                                                                                                                                                                                                                                           |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null`           |          |                                                                                                                                                                                                                                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                                 |          | The sprite texture path.                                                                                                                                                                                                                  |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                               |          | The texture size used for scale conversion.                                                                                                                                                                                               |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Channel2d](/reference/sdk/models/c#Channel2d)[]                   |          | The triangle point channels.                                                                                                                                                                                                              |

## Triangle2dCreateRequest {#Triangle2dCreateRequest}

Create a 2D triangle node with optional texture, origin and bitmap size.

Derived models: [Layer2dTriangleCreateRequest](/reference/sdk/models/l#Layer2dTriangleCreateRequest).

| Name                                                                                                        | Type                                                     | Required | Description                                           |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.           |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | An optional triangle node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The triangle anchor origin.                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The triangle texture path.                            |

## Triangle2dInfo {#Triangle2dInfo}

Identity information for a 2D triangle leaf.

Inherits [Sprite2dInfo](/reference/sdk/models/s#Sprite2dInfo) → [Node2dInfo](/reference/sdk/models/n#Node2dInfo) → [Object2dInfo](/reference/sdk/models/o#Object2dInfo).

| Name                                                                                                                                       | Type                                                     | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object2dInfo](/reference/sdk/models/o#Object2dInfo)[]   |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                 |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`   |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                       |          | A label for debugging.                                                  |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                                            | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial anchor offset.                                              |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                 |          | The latest command time, or `0` when the object has none.               |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++)                                                  | `boolean`                                                |          | Whether the initial sprite is horizontally flipped.                     |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++)                                                  | `boolean`                                                |          | Whether the initial sprite is vertically flipped.                       |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                |          | The number of loop groups.                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                 |          | The initial opacity in `0..=1`.                                         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)           |          | The sprite anchor origin.                                               |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial position.                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | `number`                                                 |          | The initial rotation in radians.                                        |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial scale.                                                      |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                 |          | The earliest command time, or `0` when the object has none.             |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                |          | The number of trigger groups.                                           |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                |          | Whether the sprite starts additive.                                     |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                 |          | The sprite tint color.                                                  |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] |          | Depth-of-field fallback sprites.                                        |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] |          | Level-of-detail fallback sprites.                                       |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                 |          | The sprite texture path.                                                |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                     |          | The texture size used for scale conversion.                             |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Channel2d](/reference/sdk/models/c#Channel2d)[]         |          | The triangle point channels.                                            |

## Triangle2dState {#Triangle2dState}

Sampled state of a 2D triangle.

Inherits [Sprite2dState](/reference/sdk/models/s#Sprite2dState) → [Node2dState](/reference/sdk/models/n#Node2dState) → [Object2dState](/reference/sdk/models/o#Object2dState).

| Name                                                                                                              | Type                                                   | Required | Description                                     |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                   | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled anchor offset.                          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                     | [Color4](/reference/sdk/models/c#Color4)               |          | Sampled tint.                                   |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)       | `boolean`                                              |          | Whether depth-of-field processing is disabled.  |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                | `integer`                                              |          | The active depth-of-field level.                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)       | `boolean`                                              |          | Whether level-of-detail processing is disabled. |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                | `integer`                                              |          | The active level-of-detail level.               |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                 | `number`                                               |          | Sampled opacity.                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                               | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled translation.                            |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                               | `number`                                               |          | Sampled rotation in radians.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                     | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled per-axis scale.                         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                   | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sampled origin anchor.                      |
| `worldAnchor` (TypeScript, WebAssembly, Java, Python) · `WorldAnchor` (C#, Go) · `world_anchor` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space anchor offset.                  |
| `worldColor` (TypeScript, WebAssembly, Java, Python) · `WorldColor` (C#, Go) · `world_color` (Rust, C++)          | [Color4](/reference/sdk/models/c#Color4)               |          | The world-space tint.                           |
| `worldOpacity` (TypeScript, WebAssembly, Java, Python) · `WorldOpacity` (C#, Go) · `world_opacity` (Rust, C++)    | `number`                                               |          | The world-space opacity.                        |
| `worldPosition` (TypeScript, WebAssembly, Java, Python) · `WorldPosition` (C#, Go) · `world_position` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space position.                       |
| `worldRotation` (TypeScript, WebAssembly, Java, Python) · `WorldRotation` (C#, Go) · `world_rotation` (Rust, C++) | `number`                                               |          | The world-space rotation in radians.            |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)          | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space scale.                          |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                               | `boolean`                                              |          | Whether the sprite composites additively.       |
| `dof` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dof` (C#, Go)                                         | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo) |          | The depth-of-field fallback sprite state.       |
| `lod` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lod` (C#, Go)                                         | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo) |          | The level-of-detail fallback sprite state.      |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)       | `string`                                               |          | The active texture path.                        |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)          | `number`[] \| `null`                                   |          | The texture size used for scale conversion.     |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                   | [Vector2](/reference/sdk/models/v#Vector2)[]           |          | The sampled triangle points.                    |

## Triangle3dConfigureRequest {#Triangle3dConfigureRequest}

Set a 3D triangle's static configuration and geometry.

Inherits [Sprite3dConfigureRequest](/reference/sdk/models/s#Sprite3dConfigureRequest) → [Node3dConfigureRequest](/reference/sdk/models/n#Node3dConfigureRequest) → [Object3dConfigureRequest](/reference/sdk/models/o#Object3dConfigureRequest) → [Object3dConfiguration](/reference/sdk/models/o#Object3dConfiguration).

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object3d](/reference/sdk/models/o#Object3d) \| `null`             |          |                                                                                                                                                                                                                                           |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | `integer` \| `null`                                                |          | The sprite anchor origin id (`0..8`).                                                                                                                                                                                                     |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3) \| `null`               |          |                                                                                                                                                                                                                                           |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                      | `number` \| `null`                                                 |          | The sort key used by index sorters.                                                                                                                                                                                                       |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                            | [SorterType](/reference/sdk/models/s#SorterType) \| `null`         |          |                                                                                                                                                                                                                                           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                               | `number` \| `null`                                                 |          | The painter's-algorithm depth.                                                                                                                                                                                                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                                 |          | The texture path.                                                                                                                                                                                                                         |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                               |          | The texture size used for scale conversion.                                                                                                                                                                                               |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Keyframe3](/reference/sdk/models/k#Keyframe3)[][]                 |          | The triangle point channels.                                                                                                                                                                                                              |

## Triangle3dCreateRequest {#Triangle3dCreateRequest}

Create a 3D triangle node with optional texture, origin and bitmap size.

Derived models: [Layer3dTriangleCreateRequest](/reference/sdk/models/l#Layer3dTriangleCreateRequest).

| Name                                                                                                        | Type                 | Required | Description                                           |
| ----------------------------------------------------------------------------------------------------------- | -------------------- | -------- | ----------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null` |          | The texture size used for scale conversion.           |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`   |          | An optional triangle node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | `integer` \| `null`  |          | The triangle anchor origin id (`0..8`).               |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`             | yes      | The triangle texture path.                            |

## Triangle3dInfo {#Triangle3dInfo}

Identity information for a 3D triangle leaf.

Inherits [Sprite3dInfo](/reference/sdk/models/s#Sprite3dInfo) → [Node3dInfo](/reference/sdk/models/n#Node3dInfo) → [Object3dInfo](/reference/sdk/models/o#Object3dInfo).

| Name                                                                                                                                       | Type                                                       | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object3dInfo](/reference/sdk/models/o#Object3dInfo)[]     |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                   |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                  |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                  | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`     |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                         |          | A label for debugging.                                                  |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                                                    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The object dimensions.                                                  |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                   |          | The latest command time, or `0` when the object has none.               |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                  |          | The number of loop groups.                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                   |          | The initial opacity in `0..=1`.                                         |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)                                                  | [Vector4](/reference/sdk/models/v#Vector4)                 |          | Quaternion rotation `[x, y, z, w]`.                                     |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | `integer` \| `null`                                        |          | The sprite anchor origin id (`0..8`).                                   |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The local pivot.                                                        |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial position.                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial Euler rotation in radians.                                  |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++)                                      | `number`                                                   |          | Independent X-axis rotation in radians.                                 |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++)                                      | `number`                                                   |          | Independent Y-axis rotation in radians.                                 |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++)                                      | `number`                                                   |          | Independent Z-axis rotation in radians.                                 |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial scale.                                                      |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                      | `number` \| `null`                                         |          | The sort key used by index sorters.                                     |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                            | [SorterType](/reference/sdk/models/s#SorterType) \| `null` |          |                                                                         |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                   |          | The earliest command time, or `0` when the object has none.             |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                   |          | The sprite texture path.                                                |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                  |          | The number of trigger groups.                                           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                               | `number`                                                   |          | The painter's-algorithm depth.                                          |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                  |          | Whether the sprite starts additive.                                     |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                   |          | The sprite tint color.                                                  |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]   |          | Depth-of-field fallback sprites.                                        |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]   |          | Level-of-detail fallback sprites.                                       |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                       |          | The texture size used for scale conversion.                             |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Keyframe3](/reference/sdk/models/k#Keyframe3)[][]         |          | The three triangle point keyframe channels.                             |

## Triangle3dState {#Triangle3dState}

Sampled state of a 3D triangle.

Inherits [Sprite3dState](/reference/sdk/models/s#Sprite3dState) → [Node3dState](/reference/sdk/models/n#Node3dState) → [Object3dState](/reference/sdk/models/o#Object3dState).

| Name                                                                                                                 | Type                                                       | Required | Description                                                           |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [Color4](/reference/sdk/models/c#Color4)                   |          | The inherited tint.                                                   |
| `determinant` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Determinant` (C#, Go)                            | `number`                                                   |          | The world-transform determinant (negative means mirrored).            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)          | `boolean`                                                  |          | Whether depth-of-field processing is disabled.                        |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                   | `integer`                                                  |          | The active depth-of-field level.                                      |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)          | `boolean`                                                  |          | Whether level-of-detail processing is disabled.                       |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                   | `integer`                                                  |          | The active level-of-detail level.                                     |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                    | `number`                                                   |          | The inherited opacity.                                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local position.                                               |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local Euler rotation.                                         |
| `rotationBefore` (TypeScript, WebAssembly, Java, Python) · `RotationBefore` (C#, Go) · `rotation_before` (Rust, C++) | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Accumulated Euler rotation sampled one frame earlier (`time - 33.3`). |
| `rotationXyz` (TypeScript, WebAssembly, Java, Python) · `RotationXyz` (C#, Go) · `rotation_xyz` (Rust, C++)          | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Accumulated Euler rotation in radians.                                |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local scale.                                                  |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                          | `number`                                                   |          | The sample time in milliseconds.                                      |
| `worldTransform` (TypeScript, WebAssembly, Java, Python) · `WorldTransform` (C#, Go) · `world_transform` (Rust, C++) | [Matrix4](/reference/sdk/models/m#Matrix4)                 |          | The accumulated world transform.                                      |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                         | `number`                                                   |          | Accumulated painter's-algorithm depth.                                |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The object dimensions.                                                |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                      | `integer` \| `null`                                        |          | The sampled anchor origin id.                                         |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                | `number` \| `null`                                         |          | The sort key used by index sorters.                                   |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                      | [SorterType](/reference/sdk/models/s#SorterType) \| `null` |          |                                                                       |
| `worldPosition` (TypeScript, WebAssembly, Java, Python) · `WorldPosition` (C#, Go) · `world_position` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space position.                                             |
| `worldRotation` (TypeScript, WebAssembly, Java, Python) · `WorldRotation` (C#, Go) · `world_rotation` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space rotation.                                             |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)             | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space scale.                                                |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                  | `boolean`                                                  |          | Whether the sprite composites additively.                             |
| `dof` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dof` (C#, Go)                                            | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)     |          | The depth-of-field fallback sprite state.                             |
| `lod` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lod` (C#, Go)                                            | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)     |          | The level-of-detail fallback sprite state.                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)          | `string`                                                   |          | The active texture path.                                              |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)             | `number`[] \| `null`                                       |          | The texture size used for scale conversion.                           |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                      | [Vector3](/reference/sdk/models/v#Vector3)[]               |          | The sampled triangle points.                                          |
