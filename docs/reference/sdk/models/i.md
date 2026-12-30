---
title: Models · I
outline: [2]
---

# Models · I

## ImageAdjustRequest {#ImageAdjustRequest}

A request to apply one scalar adjustment to an image.

| Name                                                                            | Type     | Required | Description                                                                                       |
| ------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` | yes      | The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format).                                         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                                                             |

## ImageBevel {#ImageBevel}

An inner bevel applied to the image's alpha edges.

Derived models: [ImageBevelCreateRequest](/reference/sdk/models/i#ImageBevelCreateRequest), [ImageBevelRequest](/reference/sdk/models/i#ImageBevelRequest).

| Name                                                                                  | Type                                             | Required | Description                                   |
| ------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------- |
| `highlight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Highlight` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The highlight colour (lit from the top-left). |
| `shadow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shadow` (C#, Go)       | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour (away from the light).      |
| `strength` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strength` (C#, Go)   | `integer`                                        | yes      | The bevel strength in `0..=255`.              |

## ImageBevelCreateRequest {#ImageBevelCreateRequest}

A request to create a bevel effect.

Inherits [ImageBevel](/reference/sdk/models/i#ImageBevel).

| Name                                                                                  | Type                                             | Required | Description                                   |
| ------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------- |
| `highlight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Highlight` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The highlight colour (lit from the top-left). |
| `shadow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shadow` (C#, Go)       | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour (away from the light).      |
| `strength` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strength` (C#, Go)   | `integer`                                        | yes      | The bevel strength in `0..=255`.              |

## ImageBevelRequest {#ImageBevelRequest}

A request to bevel an image's alpha edges.

Inherits [ImageBevel](/reference/sdk/models/i#ImageBevel).

| Name                                                                                  | Type                                             | Required | Description                                               |
| ------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `highlight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Highlight` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The highlight colour (lit from the top-left).             |
| `shadow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shadow` (C#, Go)       | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour (away from the light).                  |
| `strength` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strength` (C#, Go)   | `integer`                                        | yes      | The bevel strength in `0..=255`.                          |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)       | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)           | `string`                                         | yes      | The input image path.                                     |

## ImageColor {#ImageColor}

An 8-bit RGBA colour.

Derived models: [ImageColorCreateRequest](/reference/sdk/models/i#ImageColorCreateRequest).

| Name                                                                  | Type      | Required | Description        |
| --------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `integer` | yes      | The alpha channel. |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `integer` | yes      | The blue channel.  |
| `g` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `G` (C#, Go) | `integer` | yes      | The green channel. |
| `r` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `R` (C#, Go) | `integer` | yes      | The red channel.   |

## ImageColorCreateRequest {#ImageColorCreateRequest}

A request to create an 8-bit RGBA image color.

Inherits [ImageColor](/reference/sdk/models/i#ImageColor).

| Name                                                                  | Type      | Required | Description        |
| --------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `integer` | yes      | The alpha channel. |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `integer` | yes      | The blue channel.  |
| `g` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `G` (C#, Go) | `integer` | yes      | The green channel. |
| `r` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `R` (C#, Go) | `integer` | yes      | The red channel.   |

## ImageCrop {#ImageCrop}

A crop rectangle.

| Name                                                                            | Type      | Required | Description    |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------- |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `integer` | yes      | The height.    |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `integer` | yes      | The width.     |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go)           | `integer` | yes      | The left edge. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go)           | `integer` | yes      | The top edge.  |

## ImageDropShadow {#ImageDropShadow}

A drop shadow drawn behind the image.

Derived models: [ImageDropShadowCreateRequest](/reference/sdk/models/i#ImageDropShadowCreateRequest), [ImageDropShadowRequest](/reference/sdk/models/i#ImageDropShadowRequest).

| Name                                                                                            | Type                                             | Required | Description                      |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------------- |
| `blur` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blur` (C#, Go)                     | `integer`                                        | yes      | The Gaussian blur radius.        |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour.               |
| `offsetX` (TypeScript, WebAssembly, Java, Python) · `OffsetX` (C#, Go) · `offset_x` (Rust, C++) | `integer`                                        | yes      | The horizontal offset in pixels. |
| `offsetY` (TypeScript, WebAssembly, Java, Python) · `OffsetY` (C#, Go) · `offset_y` (Rust, C++) | `integer`                                        | yes      | The vertical offset in pixels.   |

## ImageDropShadowCreateRequest {#ImageDropShadowCreateRequest}

A request to create a drop-shadow effect.

Inherits [ImageDropShadow](/reference/sdk/models/i#ImageDropShadow).

| Name                                                                                            | Type                                             | Required | Description                      |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------------- |
| `blur` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blur` (C#, Go)                     | `integer`                                        | yes      | The Gaussian blur radius.        |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour.               |
| `offsetX` (TypeScript, WebAssembly, Java, Python) · `OffsetX` (C#, Go) · `offset_x` (Rust, C++) | `integer`                                        | yes      | The horizontal offset in pixels. |
| `offsetY` (TypeScript, WebAssembly, Java, Python) · `OffsetY` (C#, Go) · `offset_y` (Rust, C++) | `integer`                                        | yes      | The vertical offset in pixels.   |

## ImageDropShadowRequest {#ImageDropShadowRequest}

A request to draw a drop shadow behind an image.

Inherits [ImageDropShadow](/reference/sdk/models/i#ImageDropShadow).

| Name                                                                                            | Type                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `blur` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blur` (C#, Go)                     | `integer`                                        | yes      | The Gaussian blur radius.                                 |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour.                                        |
| `offsetX` (TypeScript, WebAssembly, Java, Python) · `OffsetX` (C#, Go) · `offset_x` (Rust, C++) | `integer`                                        | yes      | The horizontal offset in pixels.                          |
| `offsetY` (TypeScript, WebAssembly, Java, Python) · `OffsetY` (C#, Go) · `offset_y` (Rust, C++) | `integer`                                        | yes      | The vertical offset in pixels.                            |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                 | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                     | `string`                                         | yes      | The input image path.                                     |

## ImageFilterRequest {#ImageFilterRequest}

A request to apply a parameterless filter to an image.

| Name                                                                            | Type     | Required | Description                                               |
| ------------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------- |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                     |

## ImageGlow {#ImageGlow}

A glow drawn behind the image.

Derived models: [ImageGlowCreateRequest](/reference/sdk/models/i#ImageGlowCreateRequest), [ImageGlowRequest](/reference/sdk/models/i#ImageGlowRequest).

| Name                                                                            | Type                                             | Required | Description               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The glow colour.          |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go) | `integer`                                        | yes      | The Gaussian blur radius. |

## ImageGlowCreateRequest {#ImageGlowCreateRequest}

A request to create a glow effect.

Inherits [ImageGlow](/reference/sdk/models/i#ImageGlow).

| Name                                                                            | Type                                             | Required | Description               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The glow colour.          |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go) | `integer`                                        | yes      | The Gaussian blur radius. |

## ImageGlowRequest {#ImageGlowRequest}

A request to draw a glow behind an image.

Inherits [ImageGlow](/reference/sdk/models/i#ImageGlow).

| Name                                                                            | Type                                             | Required | Description                                               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The glow colour.                                          |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go) | `integer`                                        | yes      | The Gaussian blur radius.                                 |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                         | yes      | The input image path.                                     |

## ImageGradientMap {#ImageGradientMap}

A gradient map: luminance is mapped from [`black`](Self::black) to
[`white`](Self::white), preserving the source alpha.

Derived models: [ImageGradientMapCreateRequest](/reference/sdk/models/i#ImageGradientMapCreateRequest), [ImageGradientMapRequest](/reference/sdk/models/i#ImageGradientMapRequest).

| Name                                                                          | Type                                             | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------- |
| `black` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Black` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to black. |
| `white` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `White` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to white. |

## ImageGradientMapCreateRequest {#ImageGradientMapCreateRequest}

A request to create a gradient-map effect.

Inherits [ImageGradientMap](/reference/sdk/models/i#ImageGradientMap).

| Name                                                                          | Type                                             | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------- |
| `black` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Black` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to black. |
| `white` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `White` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to white. |

## ImageGradientMapRequest {#ImageGradientMapRequest}

A request to remap an image's luminance between two colors.

Inherits [ImageGradientMap](/reference/sdk/models/i#ImageGradientMap).

| Name                                                                            | Type                                             | Required | Description                                               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `black` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Black` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to black.                               |
| `white` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `White` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to white.                               |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                         | yes      | The input image path.                                     |

## ImageInfo {#ImageInfo}

Image metadata.

| Name                                                                            | Type      | Required | Description                                                                |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------------------------------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)   | `boolean` | yes      | Whether the image carries an alpha channel.                                |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | `string`  | yes      | The decoded colour type (e.g. `Rgba8`).                                    |
| `format` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Format` (C#, Go) | `string`  | yes      | The format (e.g. `PNG`), inferred from the path.                           |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go) | `integer` | yes      | The number of frames (1 for still images, the frame count for animations). |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `integer` | yes      | The image height in pixels.                                                |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `integer` | yes      | The image width in pixels.                                                 |

## ImageOptions {#ImageOptions}

Fine-grained image processing options (all optional; applied in order).

| Name                                                                                                                 | Type                                                                   | Required | Description                                                |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `bevel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bevel` (C#, Go)                                        | [ImageBevel](/reference/sdk/models/i#ImageBevel) \| `null`             |          | Apply an inner bevel to the alpha edges.                   |
| `blur` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blur` (C#, Go)                                          | `number` \| `null`                                                     |          | Gaussian blur sigma.                                       |
| `brightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brightness` (C#, Go)                              | `number` \| `null`                                                     |          | Brightness in `-1.0..=1.0`.                                |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                                  | `number` \| `null`                                                     |          | Contrast in `-1.0..=1.0`.                                  |
| `crop` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Crop` (C#, Go)                                          | [ImageCrop](/reference/sdk/models/i#ImageCrop) \| `null`               |          | Crop to a rectangle.                                       |
| `dilate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dilate` (C#, Go)                                      | `integer` \| `null`                                                    |          | Morphological dilation radius.                             |
| `dropShadow` (TypeScript, WebAssembly, Java, Python) · `DropShadow` (C#, Go) · `drop_shadow` (Rust, C++)             | [ImageDropShadow](/reference/sdk/models/i#ImageDropShadow) \| `null`   |          | Draw a drop shadow behind the image.                       |
| `edge` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Edge` (C#, Go)                                          | `boolean` \| `null`                                                    |          | Apply a Sobel edge filter.                                 |
| `erode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Erode` (C#, Go)                                        | `integer` \| `null`                                                    |          | Morphological erosion radius.                              |
| `flipHorizontal` (TypeScript, WebAssembly, Java, Python) · `FlipHorizontal` (C#, Go) · `flip_horizontal` (Rust, C++) | `boolean` \| `null`                                                    |          | Mirror horizontally.                                       |
| `flipVertical` (TypeScript, WebAssembly, Java, Python) · `FlipVertical` (C#, Go) · `flip_vertical` (Rust, C++)       | `boolean` \| `null`                                                    |          | Mirror vertically.                                         |
| `gamma` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gamma` (C#, Go)                                        | `number` \| `null`                                                     |          | Gamma adjustment (`>1` darkens, `<1` lightens).            |
| `glow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Glow` (C#, Go)                                          | [ImageGlow](/reference/sdk/models/i#ImageGlow) \| `null`               |          | Draw a glow behind the image.                              |
| `gradientMap` (TypeScript, WebAssembly, Java, Python) · `GradientMap` (C#, Go) · `gradient_map` (Rust, C++)          | [ImageGradientMap](/reference/sdk/models/i#ImageGradientMap) \| `null` |          | Remap luminance between two colours.                       |
| `grayscale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Grayscale` (C#, Go)                                | `boolean` \| `null`                                                    |          | Convert to grayscale.                                      |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                      | `boolean` \| `null`                                                    |          | Invert the colours.                                        |
| `median` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Median` (C#, Go)                                      | `integer` \| `null`                                                    |          | Median-filter radius in pixels.                            |
| `noise` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Noise` (C#, Go)                                        | `number` \| `null`                                                     |          | Deterministic monochrome noise amount in `0.0..=1.0`.      |
| `outline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Outline` (C#, Go)                                    | [ImageOutline](/reference/sdk/models/i#ImageOutline) \| `null`         |          | Draw an outline behind the image.                          |
| `pattern` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pattern` (C#, Go)                                    | [ImagePattern](/reference/sdk/models/i#ImagePattern) \| `null`         |          | Overlay a repeating pattern.                               |
| `pixelate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pixelate` (C#, Go)                                  | `integer` \| `null`                                                    |          | Pixelate block size.                                       |
| `posterize` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Posterize` (C#, Go)                                | `integer` \| `null`                                                    |          | Posterize levels per channel.                              |
| `resizeHeight` (TypeScript, WebAssembly, Java, Python) · `ResizeHeight` (C#, Go) · `resize_height` (Rust, C++)       | `integer` \| `null`                                                    |          | Resize to this height (the width is derived when omitted). |
| `resizeWidth` (TypeScript, WebAssembly, Java, Python) · `ResizeWidth` (C#, Go) · `resize_width` (Rust, C++)          | `integer` \| `null`                                                    |          | Resize to this width (the height is derived when omitted). |
| `rotate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotate` (C#, Go)                                      | `number` \| `null`                                                     |          | Rotate by degrees (rounded to a multiple of 90).           |
| `sharpen` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sharpen` (C#, Go)                                    | `number` \| `null`                                                     |          | Unsharp-mask sigma.                                        |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                     |          | Luma threshold in `0.0..=1.0` (black/white output).        |

## ImageOutline {#ImageOutline}

An outline drawn behind the image.

Derived models: [ImageOutlineCreateRequest](/reference/sdk/models/i#ImageOutlineCreateRequest), [ImageOutlineRequest](/reference/sdk/models/i#ImageOutlineRequest).

| Name                                                                          | Type                                             | Required | Description                  |
| ----------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The outline colour.          |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go) | `integer`                                        | yes      | The outline width in pixels. |

## ImageOutlineCreateRequest {#ImageOutlineCreateRequest}

A request to create an outline effect.

Inherits [ImageOutline](/reference/sdk/models/i#ImageOutline).

| Name                                                                          | Type                                             | Required | Description                  |
| ----------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The outline colour.          |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go) | `integer`                                        | yes      | The outline width in pixels. |

## ImageOutlineRequest {#ImageOutlineRequest}

A request to draw an outline behind an image.

Inherits [ImageOutline](/reference/sdk/models/i#ImageOutline).

| Name                                                                            | Type                                             | Required | Description                                               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The outline colour.                                       |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `integer`                                        | yes      | The outline width in pixels.                              |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                         | yes      | The input image path.                                     |

## ImagePattern {#ImagePattern}

A pattern overlaid on the image.

Derived models: [ImagePatternCreateRequest](/reference/sdk/models/i#ImagePatternCreateRequest), [ImagePatternRequest](/reference/sdk/models/i#ImagePatternRequest).

| Name                                                                              | Type                                                         | Required | Description                         |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [ImageColor](/reference/sdk/models/i#ImageColor)             | yes      | The pattern colour.                 |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)       | [ImagePatternKind](/reference/sdk/models/i#ImagePatternKind) | yes      | The pattern kind.                   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go) | `number`                                                     | yes      | The pattern opacity in `0.0..=1.0`. |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)       | `integer`                                                    | yes      | The cell size in pixels.            |

## ImagePatternCreateRequest {#ImagePatternCreateRequest}

A request to create a pattern effect.

Inherits [ImagePattern](/reference/sdk/models/i#ImagePattern).

| Name                                                                              | Type                                                         | Required | Description                         |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [ImageColor](/reference/sdk/models/i#ImageColor)             | yes      | The pattern colour.                 |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)       | [ImagePatternKind](/reference/sdk/models/i#ImagePatternKind) | yes      | The pattern kind.                   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go) | `number`                                                     | yes      | The pattern opacity in `0.0..=1.0`. |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)       | `integer`                                                    | yes      | The cell size in pixels.            |

## ImagePatternKind {#ImagePatternKind}

The repeating pattern kinds that can be overlaid.

One of `"checker"`, `"grid"`, `"dots"`, `"stripes"`.

## ImagePatternRequest {#ImagePatternRequest}

A request to overlay a repeating pattern on an image.

Inherits [ImagePattern](/reference/sdk/models/i#ImagePattern).

| Name                                                                              | Type                                                         | Required | Description                                               |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | --------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [ImageColor](/reference/sdk/models/i#ImageColor)             | yes      | The pattern colour.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)       | [ImagePatternKind](/reference/sdk/models/i#ImagePatternKind) | yes      | The pattern kind.                                         |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go) | `number`                                                     | yes      | The pattern opacity in `0.0..=1.0`.                       |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)       | `integer`                                                    | yes      | The cell size in pixels.                                  |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)   | `string`                                                     | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`                                                     | yes      | The input image path.                                     |

## ImageProcessRequest {#ImageProcessRequest}

An image processing request: read `path`, apply `options`, write `output`.

| Name                                                                              | Type                                                 | Required | Description                                              |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [ImageOptions](/reference/sdk/models/i#ImageOptions) | yes      | The processing options.                                  |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)   | `string`                                             | yes      | The output file path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`                                             | yes      | The input file path.                                     |

## ImageResizeRequest {#ImageResizeRequest}

A request to resize an image (a missing side keeps the aspect ratio).

| Name                                                                            | Type                | Required | Description                                               |
| ------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------- |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `integer` \| `null` |          | The target height in pixels.                              |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`            | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`            | yes      | The input image path.                                     |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `integer` \| `null` |          | The target width in pixels.                               |

## ImportAudio {#ImportAudio}

The mapset audio placed in every composition.

| Name                                                                            | Type     | Required | Description                                                |
| ------------------------------------------------------------------------------- | -------- | -------- | ---------------------------------------------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The audio path (relative to the mapset).                   |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number` | yes      | The time the audio starts at, in composition milliseconds. |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go) | `number` | yes      | The volume (`0..=100`).                                    |

## ImportEstimate {#ImportEstimate}

The approximate cost of materializing a plan in After Effects.

| Name                                                                                                                             | Type                                                                             | Required | Description                                                                               |
| -------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `assets` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Assets` (C#, Go)                                                  | `integer`                                                                        | yes      | Distinct asset files referenced.                                                          |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                                              | `integer`                                                                        | yes      | Commands applied, with loop bodies expanded.                                              |
| `compositions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Compositions` (C#, Go)                                      | `integer`                                                                        | yes      | Every composition (layer compositions, sub-compositions, samples, main).                  |
| `estimatedSeconds` (TypeScript, WebAssembly, Java, Python) · `EstimatedSeconds` (C#, Go) · `estimated_seconds` (Rust, C++)       | `number`                                                                         | yes      | The estimated wall-clock seconds.                                                         |
| `estimatedText` (TypeScript, WebAssembly, Java, Python) · `EstimatedText` (C#, Go) · `estimated_text` (Rust, C++)                | `string`                                                                         | yes      | The estimate as a short human duration (`45s`, `1m 20s`, `1h 5m`).                        |
| `largestComposition` (TypeScript, WebAssembly, Java, Python) · `LargestComposition` (C#, Go) · `largest_composition` (Rust, C++) | `integer`                                                                        | yes      | The largest composition (large compositions are slower to open).                          |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go)                                                  | `integer`                                                                        | yes      | Sprite and animation layers (samples excluded).                                           |
| `perComposition` (TypeScript, WebAssembly, Java, Python) · `PerComposition` (C#, Go) · `per_composition` (Rust, C++)             | [ImportEstimateComposition](/reference/sdk/models/i#ImportEstimateComposition)[] | yes      | Each composition's layer count.                                                           |
| `perOsbLayer` (TypeScript, WebAssembly, Java, Python) · `PerOsbLayer` (C#, Go) · `per_osb_layer` (Rust, C++)                     | [ImportEstimateOsbLayer](/reference/sdk/models/i#ImportEstimateOsbLayer)[]       |          | The estimate of importing each osu! layer on its own, in plan order, with `Samples` last. |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)                                                | `integer`                                                                        | yes      | Sound samples.                                                                            |

## ImportEstimateComposition {#ImportEstimateComposition}

The layer count of one estimated composition.

| Name                                                                            | Type      | Required | Description                                                 |
| ------------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go) | `integer` | yes      | Its direct layers (a nested sub-composition counts as one). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)     | `string`  | yes      | The composition name.                                       |

## ImportEstimateOsbLayer {#ImportEstimateOsbLayer}

The estimate of importing only one osu! layer (or `Samples`).

| Name                                                                                                                       | Type      | Required | Description                                                         |
| -------------------------------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------------------------- |
| `estimatedSeconds` (TypeScript, WebAssembly, Java, Python) · `EstimatedSeconds` (C#, Go) · `estimated_seconds` (Rust, C++) | `number`  | yes      | The estimated wall-clock seconds to import only this layer.         |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                                                    | `string`  | yes      | `Background`, `Fail`, `Pass`, `Foreground`, `Overlay` or `Samples`. |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go)                                            | `integer` | yes      | The plan layers in it.                                              |

## ImportLayerGroup {#ImportLayerGroup}

One composition per non-empty osu! layer, in z-order.

| Name                                                                                               | Type                                         | Required | Description                                                       |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------------------------------------------- |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go)                    | `integer`[]                                  | yes      | Indices into the plan's layers, in plan order (samples excluded). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string`                                     | yes      | The composition name, e.g. `(Background) 37292 Chata - Remind`.   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) | yes      | The osu! layer.                                                   |

## ImportLayerKind {#ImportLayerKind}

What an import layer is.

One of `"sprite"`, `"animation"`, `"sample"`.

## ImportOsbRequest {#ImportOsbRequest}

A request importing an `.osb` file from disk.

| Name                                                                                                        | Type                | Required | Description                                                                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++) | `boolean` \| `null` |          | Detect consistently repeating commands and turn them into loop groups (default `true`; `false` keeps the authored command layout). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`            | yes      | The `.osb` file path.                                                                                                              |

## ImportOsbResult {#ImportOsbResult}

The result of importing a `.osb` storyboard.

| Name                                                                                                        | Type      | Required | Description                    |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------ |
| `spriteCount` (TypeScript, WebAssembly, Java, Python) · `SpriteCount` (C#, Go) · `sprite_count` (Rust, C++) | `integer` | yes      | The sprite count after import. |

## ImportPlan {#ImportPlan}

A storyboard import plan: the layers a host materializes, in draw order,
with the composition structure (one composition per osu! layer).

| Name                                                                                                     | Type                                                           | Required | Description                                                                         |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------- |
| `audio` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Audio` (C#, Go)                            | [ImportAudio](/reference/sdk/models/i#ImportAudio) \| `null`   |          | The mapset audio, when requested.                                                   |
| `composition` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Composition` (C#, Go)                | `string`                                                       | yes      | The composition (base) name.                                                        |
| `duration` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Duration` (C#, Go)                      | `number`                                                       | yes      | The content duration in milliseconds.                                               |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                          | `number`                                                       | yes      | The composition height.                                                             |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go)                          | [ImportPlanLayer](/reference/sdk/models/i#ImportPlanLayer)[]   | yes      | The planned layers.                                                                 |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                      | [SamplingMode](/reference/sdk/models/s#SamplingMode) \| `null` |          | The composition's explicit sampling mode, when set; unset means per-layer defaults. |
| `structure` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Structure` (C#, Go)                    | [ImportStructure](/reference/sdk/models/i#ImportStructure)     | yes      | The composition structure.                                                          |
| `timeOffset` (TypeScript, WebAssembly, Java, Python) · `TimeOffset` (C#, Go) · `time_offset` (Rust, C++) | `number`                                                       | yes      | The shift (ms) applied so no command is before 0; the audio starts here.            |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                            | `number`                                                       | yes      | The composition width.                                                              |

## ImportPlanBaseNameRequest {#ImportPlanBaseNameRequest}

`ImportPlan.baseName`.

| Name                                                                            | Type               | Required | Description                                           |
| ------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------------------------- |
| `artist` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Artist` (C#, Go) | `string` \| `null` |          | The beatmap artist.                                   |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go) | `string`           | yes      | The mapset folder name (e.g. `37292 Chata - Remind`). |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)   | `string` \| `null` |          | The beatmap title.                                    |

## ImportPlanCreateRequest {#ImportPlanCreateRequest}

`ImportPlan.create`.

| Name                                                                                    | Type                                                                     | Required | Description                                                                                                        |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------ |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [ImportPlanOptions](/reference/sdk/models/i#ImportPlanOptions) \| `null` |          | The plan options.                                                                                                  |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`               |          | The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give `text` instead to parse and plan in one call. |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)             | `string` \| `null`                                                       |          | The `.osb` or `.osu` text to parse and plan (alternative to `storyboard`), honouring `options.detectLoops`.        |

## ImportPlanEstimateRequest {#ImportPlanEstimateRequest}

`ImportPlan.estimate`.

| Name                                                                                                                         | Type                                             | Required | Description                                                     |
| ---------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------------- |
| `maxLayersPerComp` (TypeScript, WebAssembly, Java, Python) · `MaxLayersPerComp` (C#, Go) · `max_layers_per_comp` (Rust, C++) | `integer` \| `null`                              |          | At most this many layers per composition (`0`/absent = no cap). |
| `plan` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Plan` (C#, Go)                                                  | [ImportPlan](/reference/sdk/models/i#ImportPlan) | yes      | The plan to estimate.                                           |

## ImportPlanFromAeProjectRequest {#ImportPlanFromAeProjectRequest}

`ImportPlan.fromAeProject`.

| Name                                                                                                                 | Type                                                                         | Required | Description                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null`           |          | `ImportPlan.bakeAeProject` only: also export the baked storyboard as `.osb` text with these settings and return `osb` instead of `storyboard`.           |
| `generate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Generate` (C#, Go)                                  | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null`         |          | Generate options applied to the layers' keyframes before baking: per-kind sampling, kind filters, easing intensities, offsets and loops.                 |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)                                    | [AeStoryboardOptions](/reference/sdk/models/a#AeStoryboardOptions) \| `null` |          | The baking options.                                                                                                                                      |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)                                    | [AeProject](/reference/sdk/models/a#AeProject) \| `null`                     |          | The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`). Give `snapshot` instead to parse a live snapshot and bake in one call. |
| `snapshot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Snapshot` (C#, Go)                                  | [AeLiveSnapshot](/reference/sdk/models/a#AeLiveSnapshot) \| `null`           |          | Live After Effects rows to parse with the default parse options (alternative to `project`, as `AfterEffects.parseLive` would).                           |

## ImportPlanLayer {#ImportPlanLayer}

One planned host layer.

| Name                                                                                               | Type                                                                   | Required | Description                                                                 |
| -------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [ImportLayerKind](/reference/sdk/models/i#ImportLayerKind)             | yes      | What the layer is.                                                          |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string`                                                               | yes      | The host layer name.                                                        |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer)                           | yes      | The osu! layer it came from.                                                |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)                    | [StoryboardSample](/reference/sdk/models/s#StoryboardSample) \| `null` |          | The sample (samples).                                                       |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                | [SamplingMode](/reference/sdk/models/s#SamplingMode) \| `null`         |          | The layer's sampling mode; overrides the composition's.                     |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                    | [StoryboardSprite](/reference/sdk/models/s#StoryboardSprite) \| `null` |          | The sprite or animation with its cleaned commands (sprites and animations). |
| `visibility` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Visibility` (C#, Go)            | [VisibilityWindow](/reference/sdk/models/v#VisibilityWindow)           | yes      | When the layer is visible.                                                  |

## ImportPlanOptions {#ImportPlanOptions}

Options for [`plan`].

| Name                                                                                                           | Type                                                           | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `audioPath` (TypeScript, WebAssembly, Java, Python) · `AudioPath` (C#, Go) · `audio_path` (Rust, C++)          | `string` \| `null`                                             |          | The audio path (relative to the mapset), used with `includeAudio`.                                                                               |
| `composition` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Composition` (C#, Go)                      | `string` \| `null`                                             |          | The composition (base) name; `Storyboard Import` by default.                                                                                     |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++)    | `boolean`                                                      |          | Detect consistently repeating commands and turn them into loop groups before materializing the plan (default `true`).                            |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                | `number` \| `null`                                             |          | The composition height; 480 by default.                                                                                                          |
| `includeAudio` (TypeScript, WebAssembly, Java, Python) · `IncludeAudio` (C#, Go) · `include_audio` (Rust, C++) | `boolean`                                                      |          | Place the mapset audio so the storyboard can be synced.                                                                                          |
| `mapsetPath` (TypeScript, WebAssembly, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)       | `string` \| `null`                                             |          | Mapset folder used to resolve relative sprite paths and read their dimensions for default per-layer sampling.                                    |
| `prefixLayer` (TypeScript, WebAssembly, Java, Python) · `PrefixLayer` (C#, Go) · `prefix_layer` (Rust, C++)    | `boolean`                                                      |          | Prefix each layer name with its storyboard layer (`[Background] bg`).                                                                            |
| `reuseSprites` (TypeScript, WebAssembly, Java, Python) · `ReuseSprites` (C#, Go) · `reuse_sprites` (Rust, C++) | `boolean`                                                      |          | Merge layers that share a sprite when their active intervals do not overlap.                                                                     |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                            | [SamplingMode](/reference/sdk/models/s#SamplingMode) \| `null` |          | Explicit sampling mode for every rendered sprite; when unset, each layer defaults by sprite size (`draft` below 50x50 px, otherwise `bilinear`). |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                  | `number` \| `null`                                             |          | The composition width; 854 by default.                                                                                                           |

## ImportStructure {#ImportStructure}

The composition structure of a plan.

| Name                                                                                                        | Type                                                           | Required | Description                                                             |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `base` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Base` (C#, Go)                                 | `string`                                                       | yes      | The base name.                                                          |
| `groups` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Groups` (C#, Go)                             | [ImportLayerGroup](/reference/sdk/models/i#ImportLayerGroup)[] | yes      | One group per non-empty osu! layer, back to front.                      |
| `layersBin` (TypeScript, WebAssembly, Java, Python) · `LayersBin` (C#, Go) · `layers_bin` (Rust, C++)       | `string`                                                       | yes      | The project bin the layer compositions live in, e.g. `<base> (Layers)`. |
| `main` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Main` (C#, Go)                                 | `string`                                                       | yes      | The main composition name, e.g. `(Main) <base>`.                        |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)                           | `integer`[]                                                    | yes      | Indices of the sample layers.                                           |
| `samplesName` (TypeScript, WebAssembly, Java, Python) · `SamplesName` (C#, Go) · `samples_name` (Rust, C++) | `string`                                                       | yes      | The samples composition name, e.g. `(Samples) <base>`.                  |

## InjectOsuEventsRequest {#InjectOsuEventsRequest}

`IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.

| Name                                                                                                                 | Type                                                               | Required | Description                                                                                 |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings.                                                            |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go)                                      | [OsbLayer](/reference/sdk/models/o#OsbLayer)[]                     |          | Only the objects on these osu! layers (difficulty-specific layers); every layer when empty. |
| `osu` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Osu` (C#, Go)                                            | `string`                                                           | yes      | The `.osu` file text.                                                                       |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard whose events are written.                                                    |

## InScreenBoundsRequest {#InScreenBoundsRequest}

Whether a rotated sprite's bounding box intersects the widescreen
storyboard area.

| Name                                                                                | Type                                       | Required | Description                                 |
| ----------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------- |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The anchor offset (from `GetOriginVector`). |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The sprite centre position.                 |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go) | `number`                                   | yes      | The rotation in radians.                    |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The sprite size.                            |

## IntResult {#IntResult}

A single 64-bit integer value.

| Name                                                                          | Type      | Required | Description            |
| ----------------------------------------------------------------------------- | --------- | -------- | ---------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `integer` | yes      | The resulting integer. |

## IoBlob {#IoBlob}

A binary payload with its media type, as `IO.readBlob` / `IO.writeBlob` use it.

| Name                                                                                               | Type               | Required | Description                                                      |
| -------------------------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------------------------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go)                  | `integer`[]        | yes      | The blob's bytes.                                                |
| `mimeType` (TypeScript, WebAssembly, Java, Python) · `MimeType` (C#, Go) · `mime_type` (Rust, C++) | `string` \| `null` |          | The blob's media type (`application/octet-stream` when omitted). |

## IoBuffer {#IoBuffer}

An owned byte buffer read from or written to a file.

| Name                                                                              | Type        | Required | Description         |
| --------------------------------------------------------------------------------- | ----------- | -------- | ------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The buffer's bytes. |

## IoCreateTempDirRequest {#IoCreateTempDirRequest}

A request to create a unique temporary directory.

| Name                                                                            | Type               | Required | Description                                  |
| ------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------- |
| `prefix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Prefix` (C#, Go) | `string` \| `null` |          | The directory-name prefix (default `osbtk`). |

## IoEntry {#IoEntry}

One directory entry with its stat.

| Name                                                                        | Type                                     | Required | Description                                                           |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------------------------------------------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | `string`                                 | yes      | The entry's file name.                                                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string`                                 | yes      | The entry path relative to the listed directory, with `/` separators. |
| `stat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stat` (C#, Go) | [IoStat](/reference/sdk/models/i#IoStat) | yes      | The entry's type, size and timestamps.                                |

## IoListEntriesRequest {#IoListEntriesRequest}

A request to list a directory's entries with their stats.

| Name                                                                                  | Type                | Required | Description                                                          |
| ------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)           | `string`            | yes      | The directory path.                                                  |
| `recursive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Recursive` (C#, Go) | `boolean` \| `null` |          | Whether to include everything below the directory (default `false`). |

## IoListEntriesResult {#IoListEntriesResult}

A directory's entries with their stats, sorted by path.

| Name                                                                              | Type                                         | Required | Description                  |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ---------------------------- |
| `entries` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Entries` (C#, Go) | [IoEntry](/reference/sdk/models/i#IoEntry)[] | yes      | The entries, sorted by path. |

## IoListResult {#IoListResult}

The sorted entry names of a directory.

| Name                                                                              | Type       | Required | Description                       |
| --------------------------------------------------------------------------------- | ---------- | -------- | --------------------------------- |
| `entries` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Entries` (C#, Go) | `string`[] | yes      | The sorted directory entry names. |

## IoPickerFilter {#IoPickerFilter}

A file-type filter offered by a native file picker.

| Name                                                                                    | Type       | Required | Description                                                                                           |
| --------------------------------------------------------------------------------------- | ---------- | -------- | ----------------------------------------------------------------------------------------------------- |
| `extensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Extensions` (C#, Go) | `string`[] |          | Extensions matched by the filter (for example `png`, `.jpg` or `*`); an empty list matches all files. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)             | `string`   | yes      | The label shown in the picker's file-type menu.                                                       |

## IoPickerRequest {#IoPickerRequest}

A request for a native file, folder or save picker dialog.

| Name                                                                                                                       | Type                                                       | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `filters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filters` (C#, Go)                                          | [IoPickerFilter](/reference/sdk/models/i#IoPickerFilter)[] |          | File-type filters (ignored by folder pickers); macOS uses its native panel default and does not apply extension filters. |
| `initialDirectory` (TypeScript, WebAssembly, Java, Python) · `InitialDirectory` (C#, Go) · `initial_directory` (Rust, C++) | `string` \| `null`                                         |          | The directory shown initially when it exists.                                                                            |
| `suggestedName` (TypeScript, WebAssembly, Java, Python) · `SuggestedName` (C#, Go) · `suggested_name` (Rust, C++)          | `string` \| `null`                                         |          | Suggested file name shown by save pickers (ignored by open pickers).                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                              | `string` \| `null`                                         |          | The dialog title (the host default when omitted).                                                                        |

## IoPickResult {#IoPickResult}

The paths chosen in a native file or folder picker dialog.

| Name                                                                          | Type       | Required | Description                                                                                                      |
| ----------------------------------------------------------------------------- | ---------- | -------- | ---------------------------------------------------------------------------------------------------------------- |
| `paths` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Paths` (C#, Go) | `string`[] | yes      | The chosen paths in dialog order. Single pickers contain at most one path, and cancelling returns an empty list. |

## IoReadResult {#IoReadResult}

The bytes read from a file.

| Name                                                                              | Type        | Required | Description       |
| --------------------------------------------------------------------------------- | ----------- | -------- | ----------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The file's bytes. |

## IoReadStreamChunkRequest {#IoReadStreamChunkRequest}

A request to read the next chunk of an open read stream.

| Name                                                                                               | Type               | Required | Description                                            |
| -------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------ |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                            | `string`           | yes      | The stream session id returned by `IO.openReadStream`. |
| `maxBytes` (TypeScript, WebAssembly, Java, Python) · `MaxBytes` (C#, Go) · `max_bytes` (Rust, C++) | `number` \| `null` |          | The maximum number of bytes to return (default 65536). |

## IoSetModifiedRequest {#IoSetModifiedRequest}

A request to set when a file was last modified.

| Name                                                                                                     | Type               | Required | Description                                                                |
| -------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------------- |
| `modifiedMs` (TypeScript, WebAssembly, Java, Python) · `ModifiedMs` (C#, Go) · `modified_ms` (Rust, C++) | `number` \| `null` |          | The modification time in milliseconds since the Unix epoch (default: now). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                              | `string`           | yes      | The file path.                                                             |

## IoStat {#IoStat}

What a path is, its size and its timestamps. Times are milliseconds since
the Unix epoch; a time the file system or host does not record is omitted.

| Name                                                                                                     | Type               | Required | Description                                                                        |
| -------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------------------------------------------------------------- |
| `accessedMs` (TypeScript, WebAssembly, Java, Python) · `AccessedMs` (C#, Go) · `accessed_ms` (Rust, C++) | `number` \| `null` |          | When the content was last read.                                                    |
| `createdMs` (TypeScript, WebAssembly, Java, Python) · `CreatedMs` (C#, Go) · `created_ms` (Rust, C++)    | `number` \| `null` |          | When the path was created.                                                         |
| `isDir` (TypeScript, WebAssembly, Java, Python) · `IsDir` (C#, Go) · `is_dir` (Rust, C++)                | `boolean`          | yes      | Whether the path is a directory.                                                   |
| `isFile` (TypeScript, WebAssembly, Java, Python) · `IsFile` (C#, Go) · `is_file` (Rust, C++)             | `boolean`          | yes      | Whether the path is a regular file.                                                |
| `isSymlink` (TypeScript, WebAssembly, Java, Python) · `IsSymlink` (C#, Go) · `is_symlink` (Rust, C++)    | `boolean`          | yes      | Whether the path itself is a symbolic link (the other fields describe its target). |
| `modifiedMs` (TypeScript, WebAssembly, Java, Python) · `ModifiedMs` (C#, Go) · `modified_ms` (Rust, C++) | `number` \| `null` |          | When the content was last modified.                                                |
| `readonly` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Readonly` (C#, Go)                      | `boolean`          | yes      | Whether the path is read-only.                                                     |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                              | `number`           | yes      | The size in bytes (`0` for directories).                                           |

## IoStreamChunk {#IoStreamChunk}

A chunk read from a stream session.

| Name                                                                              | Type        | Required | Description                                |
| --------------------------------------------------------------------------------- | ----------- | -------- | ------------------------------------------ |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes in this chunk.                   |
| `done` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Done` (C#, Go)       | `boolean`   | yes      | Whether the end of the stream was reached. |

## IoStreamHandle {#IoStreamHandle}

An opaque handle to an open stream session.

| Name                                                                    | Type     | Required | Description            |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The stream session id. |

## IoStreamIdRequest {#IoStreamIdRequest}

A request naming an open stream session.

| Name                                                                    | Type     | Required | Description            |
| ----------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The stream session id. |

## IoTempPathRequest {#IoTempPathRequest}

A request for a unique path inside the temporary directory.

| Name                                                                            | Type               | Required | Description                             |
| ------------------------------------------------------------------------------- | ------------------ | -------- | --------------------------------------- |
| `prefix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Prefix` (C#, Go) | `string` \| `null` |          | The file-name prefix (default `osbtk`). |

## IoTransferRequest {#IoTransferRequest}

A request to copy or rename a path.

| Name                                                                        | Type     | Required | Description           |
| --------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go) | `string` | yes      | The source path.      |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)     | `string` | yes      | The destination path. |

## IoWriteBlobRequest {#IoWriteBlobRequest}

A request to write or append a blob to a file.

| Name                                                                        | Type                                     | Required | Description                |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------- |
| `blob` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blob` (C#, Go) | [IoBlob](/reference/sdk/models/i#IoBlob) | yes      | The blob to write.         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string`                                 | yes      | The destination file path. |

## IoWriteBufferRequest {#IoWriteBufferRequest}

A request to write or append a byte buffer to a file.

| Name                                                                            | Type                                         | Required | Description                |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------- |
| `buffer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Buffer` (C#, Go) | [IoBuffer](/reference/sdk/models/i#IoBuffer) | yes      | The buffer to write.       |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                     | yes      | The destination file path. |

## IoWriteRequest {#IoWriteRequest}

A request to write raw bytes to a file.

| Name                                                                              | Type        | Required | Description                |
| --------------------------------------------------------------------------------- | ----------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to write.        |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`    | yes      | The destination file path. |

## IoWriteResult {#IoWriteResult}

The result of writing raw bytes: whether the content was persisted, the
resolved path and the bytes that were written.

| Name                                                                                | Type        | Required | Description                                                                                        |
| ----------------------------------------------------------------------------------- | ----------- | -------- | -------------------------------------------------------------------------------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go)   | `integer`[] | yes      | The bytes that were written.                                                                       |
| `filepath` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filepath` (C#, Go) | `string`    | yes      | The resolved file path; in a browser this is reduced to its base name.                             |
| `written` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Written` (C#, Go)   | `boolean`   | yes      | Whether the content was persisted to a native filesystem (`false` in a memory filesystem context). |

## IoWriteStreamChunkRequest {#IoWriteStreamChunkRequest}

A request to append a chunk to an open write stream.

| Name                                                                              | Type        | Required | Description                                             |
| --------------------------------------------------------------------------------- | ----------- | -------- | ------------------------------------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `integer`[] | yes      | The bytes to append to the stream.                      |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)           | `string`    | yes      | The stream session id returned by `IO.openWriteStream`. |

## IoWriteTextRequest {#IoWriteTextRequest}

A request to write UTF-8 text to a file.

| Name                                                                              | Type     | Required | Description                |
| --------------------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go) | `string` | yes      | The UTF-8 text to write.   |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` | yes      | The destination file path. |

## IoWriteTextResult {#IoWriteTextResult}

The result of writing text: whether the content was persisted, the resolved
path and the text that was written.

| Name                                                                                | Type      | Required | Description                                                                                        |
| ----------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------------------------------------------------------------- |
| `content` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Content` (C#, Go)   | `string`  | yes      | The text that was written.                                                                         |
| `filepath` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filepath` (C#, Go) | `string`  | yes      | The resolved file path; in a browser this is reduced to its base name.                             |
| `written` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Written` (C#, Go)   | `boolean` | yes      | Whether the content was persisted to a native filesystem (`false` in a memory filesystem context). |
