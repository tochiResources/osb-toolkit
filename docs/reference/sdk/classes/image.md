---
title: Image
outline: [2]
---

# Image

A library class: its methods are called on the class itself.

| Method                                  | Summary                                                                             |
| --------------------------------------- | ----------------------------------------------------------------------------------- |
| [bevel](#bevel)                         | Bevel an image's alpha edges and write the result.                                  |
| [blur](#blur)                           | Gaussian-blur an image by a sigma and write the result.                             |
| [brightness](#brightness)               | Change an image's brightness (`-1..=1`) and write the result.                       |
| [contrast](#contrast)                   | Change an image's contrast (`-1..=1`) and write the result.                         |
| [createBevel](#createBevel)             | Create a reusable bevel effect.                                                     |
| [createColor](#createColor)             | Create an 8-bit RGBA image color.                                                   |
| [createDropShadow](#createDropShadow)   | Create a reusable drop-shadow effect.                                               |
| [createGlow](#createGlow)               | Create a reusable glow effect.                                                      |
| [createGradientMap](#createGradientMap) | Create a reusable gradient-map effect.                                              |
| [createOutline](#createOutline)         | Create a reusable outline effect.                                                   |
| [createPattern](#createPattern)         | Create a reusable pattern effect.                                                   |
| [dropShadow](#dropShadow)               | Draw a drop shadow behind an image and write the result.                            |
| [glow](#glow)                           | Draw a glow behind an image and write the result.                                   |
| [gradientMap](#gradientMap)             | Remap an image's luminance between two colors and write the result.                 |
| [grayscale](#grayscale)                 | Convert an image to grayscale and write the result.                                 |
| [info](#info)                           | Read an image's dimensions and format metadata from a file path.                    |
| [invert](#invert)                       | Invert an image's colors and write the result.                                      |
| [outline](#outline)                     | Draw an outline behind an image and write the result.                               |
| [pattern](#pattern)                     | Overlay a repeating pattern on an image and write the result.                       |
| [pixelate](#pixelate)                   | Pixelate an image with a block size and write the result.                           |
| [process](#process)                     | Apply image filters, transforms and effects and write the result to an output path. |
| [resize](#resize)                       | Resize an image and write the result.                                               |
| [sharpen](#sharpen)                     | Unsharp-mask an image by a sigma and write the result.                              |

## bevel {#bevel}

Bevel an image's alpha edges and write the result.

::: code-group

```ts [TypeScript]
const result = Image.bevel(path, output, strength, highlight, shadow);
```

```ts [WebAssembly]
const result = Image.bevel(options);
```

```csharp [C#]
var result = Image.Bevel(path, output, strength, highlight, shadow);
```

```java [Java]
var result = Image.bevel(path, output, strength, highlight, shadow);
```

```python [Python]
result = Image.bevel(path, output, strength, highlight, shadow)
```

```go [Go]
result, _, err := client.Image.Bevel(ctx, options.ImageBevelOptions{Highlight: highlight, Output: output, Path: path, Shadow: shadow, Strength: strength})
```

```rust [Rust]
let result = Image::bevel(ImageBevelOptions::new(highlight, output, path, shadow, strength))?;
```

```cpp [C++]
auto result = Image::bevel(path, output, strength, highlight, shadow);
```

:::

**Parameters** (the fields of `ImageBevelOptions`)

| Name                                                                                  | Type                                             | Required | Description                                               |
| ------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `highlight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Highlight` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The highlight colour (lit from the top-left).             |
| `shadow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shadow` (C#, Go)       | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour (away from the light).                  |
| `strength` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strength` (C#, Go)   | `integer`                                        | yes      | The bevel strength in `0..=255`.                          |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)       | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)           | `string`                                         | yes      | The input image path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## blur {#blur}

Gaussian-blur an image by a sigma and write the result.

::: code-group

```ts [TypeScript]
const result = Image.blur(path, output, amount);
```

```ts [WebAssembly]
const result = Image.blur(options);
```

```csharp [C#]
var result = Image.Blur(path, output, amount);
```

```java [Java]
var result = Image.blur(path, output, amount);
```

```python [Python]
result = Image.blur(path, output, amount)
```

```go [Go]
result, _, err := client.Image.Blur(ctx, options.ImageAdjustOptions{Amount: amount, Output: output, Path: path})
```

```rust [Rust]
let result = Image::blur(ImageAdjustOptions::new(amount, output, path))?;
```

```cpp [C++]
auto result = Image::blur(path, output, amount);
```

:::

**Parameters** (the fields of `ImageAdjustOptions`)

| Name                                                                            | Type     | Required | Description                                                                                       |
| ------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` | yes      | The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format).                                         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                                                             |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## brightness {#brightness}

Change an image's brightness (`-1..=1`) and write the result.

::: code-group

```ts [TypeScript]
const result = Image.brightness(path, output, amount);
```

```ts [WebAssembly]
const result = Image.brightness(options);
```

```csharp [C#]
var result = Image.Brightness(path, output, amount);
```

```java [Java]
var result = Image.brightness(path, output, amount);
```

```python [Python]
result = Image.brightness(path, output, amount)
```

```go [Go]
result, _, err := client.Image.Brightness(ctx, options.ImageAdjustOptions{Amount: amount, Output: output, Path: path})
```

```rust [Rust]
let result = Image::brightness(ImageAdjustOptions::new(amount, output, path))?;
```

```cpp [C++]
auto result = Image::brightness(path, output, amount);
```

:::

**Parameters** (the fields of `ImageAdjustOptions`)

| Name                                                                            | Type     | Required | Description                                                                                       |
| ------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` | yes      | The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format).                                         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                                                             |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## contrast {#contrast}

Change an image's contrast (`-1..=1`) and write the result.

::: code-group

```ts [TypeScript]
const result = Image.contrast(path, output, amount);
```

```ts [WebAssembly]
const result = Image.contrast(options);
```

```csharp [C#]
var result = Image.Contrast(path, output, amount);
```

```java [Java]
var result = Image.contrast(path, output, amount);
```

```python [Python]
result = Image.contrast(path, output, amount)
```

```go [Go]
result, _, err := client.Image.Contrast(ctx, options.ImageAdjustOptions{Amount: amount, Output: output, Path: path})
```

```rust [Rust]
let result = Image::contrast(ImageAdjustOptions::new(amount, output, path))?;
```

```cpp [C++]
auto result = Image::contrast(path, output, amount);
```

:::

**Parameters** (the fields of `ImageAdjustOptions`)

| Name                                                                            | Type     | Required | Description                                                                                       |
| ------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` | yes      | The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format).                                         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                                                             |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## createBevel {#createBevel}

Create a reusable bevel effect.

::: code-group

```ts [TypeScript]
const result = Image.createBevel(strength, highlight, shadow);
```

```ts [WebAssembly]
const result = Image.createBevel(options);
```

```csharp [C#]
var result = Image.CreateBevel(strength, highlight, shadow);
```

```java [Java]
var result = Image.createBevel(strength, highlight, shadow);
```

```python [Python]
result = Image.create_bevel(strength, highlight, shadow)
```

```go [Go]
result, _, err := client.Image.CreateBevel(ctx, options.ImageBevelCreateOptions{Highlight: highlight, Shadow: shadow, Strength: strength})
```

```rust [Rust]
let result = Image::create_bevel(ImageBevelCreateOptions::new(highlight, shadow, strength))?;
```

```cpp [C++]
auto result = Image::create_bevel(strength, highlight, shadow);
```

:::

**Parameters** (the fields of `ImageBevelCreateOptions`)

| Name                                                                                  | Type                                             | Required | Description                                   |
| ------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------- |
| `highlight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Highlight` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The highlight colour (lit from the top-left). |
| `shadow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shadow` (C#, Go)       | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour (away from the light).      |
| `strength` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strength` (C#, Go)   | `integer`                                        | yes      | The bevel strength in `0..=255`.              |

**Returns** [ImageBevel](/reference/sdk/models/i#ImageBevel): The effect value, reusable in image and text options

## createColor {#createColor}

Create an 8-bit RGBA image color.

::: code-group

```ts [TypeScript]
const result = Image.createColor(r, g, b, a);
```

```ts [WebAssembly]
const result = Image.createColor(options);
```

```csharp [C#]
var result = Image.CreateColor(r, g, b, a);
```

```java [Java]
var result = Image.createColor(r, g, b, a);
```

```python [Python]
result = Image.create_color(r, g, b, a)
```

```go [Go]
result, _, err := client.Image.CreateColor(ctx, options.ImageColorCreateOptions{A: a, B: b, G: g, R: r})
```

```rust [Rust]
let result = Image::create_color(ImageColorCreateOptions::new(a, b, g, r))?;
```

```cpp [C++]
auto result = Image::create_color(r, g, b, a);
```

:::

**Parameters** (the fields of `ImageColorCreateOptions`)

| Name                                                                  | Type      | Required | Description        |
| --------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `integer` | yes      | The alpha channel. |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `integer` | yes      | The blue channel.  |
| `g` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `G` (C#, Go) | `integer` | yes      | The green channel. |
| `r` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `R` (C#, Go) | `integer` | yes      | The red channel.   |

**Returns** [ImageColor](/reference/sdk/models/i#ImageColor): The effect value, reusable in image and text options

## createDropShadow {#createDropShadow}

Create a reusable drop-shadow effect.

::: code-group

```ts [TypeScript]
const result = Image.createDropShadow(offsetX, offsetY, blur, color);
```

```ts [WebAssembly]
const result = Image.createDropShadow(options);
```

```csharp [C#]
var result = Image.CreateDropShadow(offsetX, offsetY, blur, color);
```

```java [Java]
var result = Image.createDropShadow(offsetX, offsetY, blur, color);
```

```python [Python]
result = Image.create_drop_shadow(offsetX, offsetY, blur, color)
```

```go [Go]
result, _, err := client.Image.CreateDropShadow(ctx, options.ImageDropShadowCreateOptions{Blur: blur, Color: color, OffsetX: offsetX, OffsetY: offsetY})
```

```rust [Rust]
let result = Image::create_drop_shadow(ImageDropShadowCreateOptions::new(blur, color, offset_x, offset_y))?;
```

```cpp [C++]
auto result = Image::create_drop_shadow(offset_x, offset_y, blur, color);
```

:::

**Parameters** (the fields of `ImageDropShadowCreateOptions`)

| Name                                                                                            | Type                                             | Required | Description                      |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------------- |
| `blur` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blur` (C#, Go)                     | `integer`                                        | yes      | The Gaussian blur radius.        |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour.               |
| `offsetX` (TypeScript, WebAssembly, Java, Python) · `OffsetX` (C#, Go) · `offset_x` (Rust, C++) | `integer`                                        | yes      | The horizontal offset in pixels. |
| `offsetY` (TypeScript, WebAssembly, Java, Python) · `OffsetY` (C#, Go) · `offset_y` (Rust, C++) | `integer`                                        | yes      | The vertical offset in pixels.   |

**Returns** [ImageDropShadow](/reference/sdk/models/i#ImageDropShadow): The effect value, reusable in image and text options

## createGlow {#createGlow}

Create a reusable glow effect.

::: code-group

```ts [TypeScript]
const result = Image.createGlow(radius, color);
```

```ts [WebAssembly]
const result = Image.createGlow(options);
```

```csharp [C#]
var result = Image.CreateGlow(radius, color);
```

```java [Java]
var result = Image.createGlow(radius, color);
```

```python [Python]
result = Image.create_glow(radius, color)
```

```go [Go]
result, _, err := client.Image.CreateGlow(ctx, options.ImageGlowCreateOptions{Color: color, Radius: radius})
```

```rust [Rust]
let result = Image::create_glow(ImageGlowCreateOptions::new(color, radius))?;
```

```cpp [C++]
auto result = Image::create_glow(radius, color);
```

:::

**Parameters** (the fields of `ImageGlowCreateOptions`)

| Name                                                                            | Type                                             | Required | Description               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The glow colour.          |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go) | `integer`                                        | yes      | The Gaussian blur radius. |

**Returns** [ImageGlow](/reference/sdk/models/i#ImageGlow): The effect value, reusable in image and text options

## createGradientMap {#createGradientMap}

Create a reusable gradient-map effect.

::: code-group

```ts [TypeScript]
const result = Image.createGradientMap(black, white);
```

```ts [WebAssembly]
const result = Image.createGradientMap(options);
```

```csharp [C#]
var result = Image.CreateGradientMap(black, white);
```

```java [Java]
var result = Image.createGradientMap(black, white);
```

```python [Python]
result = Image.create_gradient_map(black, white)
```

```go [Go]
result, _, err := client.Image.CreateGradientMap(ctx, options.ImageGradientMapCreateOptions{Black: black, White: white})
```

```rust [Rust]
let result = Image::create_gradient_map(ImageGradientMapCreateOptions::new(black, white))?;
```

```cpp [C++]
auto result = Image::create_gradient_map(black, white);
```

:::

**Parameters** (the fields of `ImageGradientMapCreateOptions`)

| Name                                                                          | Type                                             | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------- |
| `black` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Black` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to black. |
| `white` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `White` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to white. |

**Returns** [ImageGradientMap](/reference/sdk/models/i#ImageGradientMap): The effect value, reusable in image and text options

## createOutline {#createOutline}

Create a reusable outline effect.

::: code-group

```ts [TypeScript]
const result = Image.createOutline(width, color);
```

```ts [WebAssembly]
const result = Image.createOutline(options);
```

```csharp [C#]
var result = Image.CreateOutline(width, color);
```

```java [Java]
var result = Image.createOutline(width, color);
```

```python [Python]
result = Image.create_outline(width, color)
```

```go [Go]
result, _, err := client.Image.CreateOutline(ctx, options.ImageOutlineCreateOptions{Color: color, Width: width})
```

```rust [Rust]
let result = Image::create_outline(ImageOutlineCreateOptions::new(color, width))?;
```

```cpp [C++]
auto result = Image::create_outline(width, color);
```

:::

**Parameters** (the fields of `ImageOutlineCreateOptions`)

| Name                                                                          | Type                                             | Required | Description                  |
| ----------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The outline colour.          |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go) | `integer`                                        | yes      | The outline width in pixels. |

**Returns** [ImageOutline](/reference/sdk/models/i#ImageOutline): The effect value, reusable in image and text options

## createPattern {#createPattern}

Create a reusable pattern effect.

::: code-group

```ts [TypeScript]
const result = Image.createPattern(kind, size, color, opacity);
```

```ts [WebAssembly]
const result = Image.createPattern(options);
```

```csharp [C#]
var result = Image.CreatePattern(kind, size, color, opacity);
```

```java [Java]
var result = Image.createPattern(kind, size, color, opacity);
```

```python [Python]
result = Image.create_pattern(kind, size, color, opacity)
```

```go [Go]
result, _, err := client.Image.CreatePattern(ctx, options.ImagePatternCreateOptions{Color: color, Kind: kind, Opacity: opacity, Size: size})
```

```rust [Rust]
let result = Image::create_pattern(ImagePatternCreateOptions::new(color, kind, opacity, size))?;
```

```cpp [C++]
auto result = Image::create_pattern(kind, size, color, opacity);
```

:::

**Parameters** (the fields of `ImagePatternCreateOptions`)

| Name                                                                              | Type                                                         | Required | Description                         |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [ImageColor](/reference/sdk/models/i#ImageColor)             | yes      | The pattern colour.                 |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)       | [ImagePatternKind](/reference/sdk/models/i#ImagePatternKind) | yes      | The pattern kind.                   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go) | `number`                                                     | yes      | The pattern opacity in `0.0..=1.0`. |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)       | `integer`                                                    | yes      | The cell size in pixels.            |

**Returns** [ImagePattern](/reference/sdk/models/i#ImagePattern): The effect value, reusable in image and text options

## dropShadow {#dropShadow}

Draw a drop shadow behind an image and write the result.

::: code-group

```ts [TypeScript]
const result = Image.dropShadow(path, output, offsetX, offsetY, blur, color);
```

```ts [WebAssembly]
const result = Image.dropShadow(options);
```

```csharp [C#]
var result = Image.DropShadow(path, output, offsetX, offsetY, blur, color);
```

```java [Java]
var result = Image.dropShadow(path, output, offsetX, offsetY, blur, color);
```

```python [Python]
result = Image.drop_shadow(path, output, offsetX, offsetY, blur, color)
```

```go [Go]
result, _, err := client.Image.DropShadow(ctx, options.ImageDropShadowOptions{Blur: blur, Color: color, OffsetX: offsetX, OffsetY: offsetY, Output: output, Path: path})
```

```rust [Rust]
let result = Image::drop_shadow(ImageDropShadowOptions::new(blur, color, offset_x, offset_y, output, path))?;
```

```cpp [C++]
auto result = Image::drop_shadow(path, output, offset_x, offset_y, blur, color);
```

:::

**Parameters** (the fields of `ImageDropShadowOptions`)

| Name                                                                                            | Type                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `blur` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blur` (C#, Go)                     | `integer`                                        | yes      | The Gaussian blur radius.                                 |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The shadow colour.                                        |
| `offsetX` (TypeScript, WebAssembly, Java, Python) · `OffsetX` (C#, Go) · `offset_x` (Rust, C++) | `integer`                                        | yes      | The horizontal offset in pixels.                          |
| `offsetY` (TypeScript, WebAssembly, Java, Python) · `OffsetY` (C#, Go) · `offset_y` (Rust, C++) | `integer`                                        | yes      | The vertical offset in pixels.                            |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                 | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                     | `string`                                         | yes      | The input image path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## glow {#glow}

Draw a glow behind an image and write the result.

::: code-group

```ts [TypeScript]
const result = Image.glow(path, output, radius, color);
```

```ts [WebAssembly]
const result = Image.glow(options);
```

```csharp [C#]
var result = Image.Glow(path, output, radius, color);
```

```java [Java]
var result = Image.glow(path, output, radius, color);
```

```python [Python]
result = Image.glow(path, output, radius, color)
```

```go [Go]
result, _, err := client.Image.Glow(ctx, options.ImageGlowOptions{Color: color, Output: output, Path: path, Radius: radius})
```

```rust [Rust]
let result = Image::glow(ImageGlowOptions::new(color, output, path, radius))?;
```

```cpp [C++]
auto result = Image::glow(path, output, radius, color);
```

:::

**Parameters** (the fields of `ImageGlowOptions`)

| Name                                                                            | Type                                             | Required | Description                                               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The glow colour.                                          |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go) | `integer`                                        | yes      | The Gaussian blur radius.                                 |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                         | yes      | The input image path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## gradientMap {#gradientMap}

Remap an image's luminance between two colors and write the result.

::: code-group

```ts [TypeScript]
const result = Image.gradientMap(path, output, black, white);
```

```ts [WebAssembly]
const result = Image.gradientMap(options);
```

```csharp [C#]
var result = Image.GradientMap(path, output, black, white);
```

```java [Java]
var result = Image.gradientMap(path, output, black, white);
```

```python [Python]
result = Image.gradient_map(path, output, black, white)
```

```go [Go]
result, _, err := client.Image.GradientMap(ctx, options.ImageGradientMapOptions{Black: black, Output: output, Path: path, White: white})
```

```rust [Rust]
let result = Image::gradient_map(ImageGradientMapOptions::new(black, output, path, white))?;
```

```cpp [C++]
auto result = Image::gradient_map(path, output, black, white);
```

:::

**Parameters** (the fields of `ImageGradientMapOptions`)

| Name                                                                            | Type                                             | Required | Description                                               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `black` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Black` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to black.                               |
| `white` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `White` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The colour mapped to white.                               |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                         | yes      | The input image path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## grayscale {#grayscale}

Convert an image to grayscale and write the result.

::: code-group

```ts [TypeScript]
const result = Image.grayscale(path, output);
```

```ts [WebAssembly]
const result = Image.grayscale(options);
```

```csharp [C#]
var result = Image.Grayscale(path, output);
```

```java [Java]
var result = Image.grayscale(path, output);
```

```python [Python]
result = Image.grayscale(path, output)
```

```go [Go]
result, _, err := client.Image.Grayscale(ctx, options.ImageFilterOptions{Output: output, Path: path})
```

```rust [Rust]
let result = Image::grayscale(ImageFilterOptions::new(output, path))?;
```

```cpp [C++]
auto result = Image::grayscale(path, output);
```

:::

**Parameters** (the fields of `ImageFilterOptions`)

| Name                                                                            | Type     | Required | Description                                               |
| ------------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------- |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## info {#info}

Read an image's dimensions and format metadata from a file path.

::: code-group

```ts [TypeScript]
const result = Image.info(path);
```

```ts [WebAssembly]
const result = Image.info(options);
```

```csharp [C#]
var result = Image.Info(path);
```

```java [Java]
var result = Image.info(path);
```

```python [Python]
result = Image.info(path)
```

```go [Go]
result, _, err := client.Image.Info(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = Image::info(PathOptions::new(path))?;
```

```cpp [C++]
auto result = Image::info(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The image's metadata

## invert {#invert}

Invert an image's colors and write the result.

::: code-group

```ts [TypeScript]
const result = Image.invert(path, output);
```

```ts [WebAssembly]
const result = Image.invert(options);
```

```csharp [C#]
var result = Image.Invert(path, output);
```

```java [Java]
var result = Image.invert(path, output);
```

```python [Python]
result = Image.invert(path, output)
```

```go [Go]
result, _, err := client.Image.Invert(ctx, options.ImageFilterOptions{Output: output, Path: path})
```

```rust [Rust]
let result = Image::invert(ImageFilterOptions::new(output, path))?;
```

```cpp [C++]
auto result = Image::invert(path, output);
```

:::

**Parameters** (the fields of `ImageFilterOptions`)

| Name                                                                            | Type     | Required | Description                                               |
| ------------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------- |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## outline {#outline}

Draw an outline behind an image and write the result.

::: code-group

```ts [TypeScript]
const result = Image.outline(path, output, width, color);
```

```ts [WebAssembly]
const result = Image.outline(options);
```

```csharp [C#]
var result = Image.Outline(path, output, width, color);
```

```java [Java]
var result = Image.outline(path, output, width, color);
```

```python [Python]
result = Image.outline(path, output, width, color)
```

```go [Go]
result, _, err := client.Image.Outline(ctx, options.ImageOutlineOptions{Color: color, Output: output, Path: path, Width: width})
```

```rust [Rust]
let result = Image::outline(ImageOutlineOptions::new(color, output, path, width))?;
```

```cpp [C++]
auto result = Image::outline(path, output, width, color);
```

:::

**Parameters** (the fields of `ImageOutlineOptions`)

| Name                                                                            | Type                                             | Required | Description                                               |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [ImageColor](/reference/sdk/models/i#ImageColor) | yes      | The outline colour.                                       |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `integer`                                        | yes      | The outline width in pixels.                              |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`                                         | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`                                         | yes      | The input image path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## pattern {#pattern}

Overlay a repeating pattern on an image and write the result.

::: code-group

```ts [TypeScript]
const result = Image.pattern(path, output, kind, size, color, opacity);
```

```ts [WebAssembly]
const result = Image.pattern(options);
```

```csharp [C#]
var result = Image.Pattern(path, output, kind, size, color, opacity);
```

```java [Java]
var result = Image.pattern(path, output, kind, size, color, opacity);
```

```python [Python]
result = Image.pattern(path, output, kind, size, color, opacity)
```

```go [Go]
result, _, err := client.Image.Pattern(ctx, options.ImagePatternOptions{Color: color, Kind: kind, Opacity: opacity, Output: output, Path: path, Size: size})
```

```rust [Rust]
let result = Image::pattern(ImagePatternOptions::new(color, kind, opacity, output, path, size))?;
```

```cpp [C++]
auto result = Image::pattern(path, output, kind, size, color, opacity);
```

:::

**Parameters** (the fields of `ImagePatternOptions`)

| Name                                                                              | Type                                                         | Required | Description                                               |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | --------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [ImageColor](/reference/sdk/models/i#ImageColor)             | yes      | The pattern colour.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)       | [ImagePatternKind](/reference/sdk/models/i#ImagePatternKind) | yes      | The pattern kind.                                         |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go) | `number`                                                     | yes      | The pattern opacity in `0.0..=1.0`.                       |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)       | `integer`                                                    | yes      | The cell size in pixels.                                  |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)   | `string`                                                     | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`                                                     | yes      | The input image path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## pixelate {#pixelate}

Pixelate an image with a block size and write the result.

::: code-group

```ts [TypeScript]
const result = Image.pixelate(path, output, amount);
```

```ts [WebAssembly]
const result = Image.pixelate(options);
```

```csharp [C#]
var result = Image.Pixelate(path, output, amount);
```

```java [Java]
var result = Image.pixelate(path, output, amount);
```

```python [Python]
result = Image.pixelate(path, output, amount)
```

```go [Go]
result, _, err := client.Image.Pixelate(ctx, options.ImageAdjustOptions{Amount: amount, Output: output, Path: path})
```

```rust [Rust]
let result = Image::pixelate(ImageAdjustOptions::new(amount, output, path))?;
```

```cpp [C++]
auto result = Image::pixelate(path, output, amount);
```

:::

**Parameters** (the fields of `ImageAdjustOptions`)

| Name                                                                            | Type     | Required | Description                                                                                       |
| ------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` | yes      | The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format).                                         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                                                             |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## process {#process}

Apply image filters, transforms and effects and write the result to an output path.

::: code-group

```ts [TypeScript]
const result = Image.process(path, output, options);
```

```ts [WebAssembly]
const result = Image.process(options);
```

```csharp [C#]
var result = Image.Process(path, output, options);
```

```java [Java]
var result = Image.process(path, output, options);
```

```python [Python]
result = Image.process(path, output, options)
```

```go [Go]
result, _, err := client.Image.Process(ctx, options.ImageProcessOptions{Options: options, Output: output, Path: path})
```

```rust [Rust]
let result = Image::process(ImageProcessOptions::new(options, output, path))?;
```

```cpp [C++]
auto result = Image::process(path, output, options);
```

:::

**Parameters** (the fields of `ImageProcessOptions`)

| Name                                                                              | Type                                                 | Required | Description                                              |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [ImageOptions](/reference/sdk/models/i#ImageOptions) | yes      | The processing options.                                  |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)   | `string`                                             | yes      | The output file path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`                                             | yes      | The input file path.                                     |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The processed image's metadata

## resize {#resize}

Resize an image and write the result.

::: code-group

```ts [TypeScript]
const result = Image.resize(path, output);
const result = Image.resize(path, output, width);
const result = Image.resize(path, output, width, height);
```

```ts [WebAssembly]
const result = Image.resize(options);
```

```csharp [C#]
var result = Image.Resize(path, output);
var result = Image.Resize(path, output, width);
var result = Image.Resize(path, output, width, height);
```

```java [Java]
var result = Image.resize(path, output);
var result = Image.resize(path, output, width);
var result = Image.resize(path, output, width, height);
```

```python [Python]
result = Image.resize(path, output)
result = Image.resize(path, output, width)
result = Image.resize(path, output, width, height)
```

```go [Go]
result, _, err := client.Image.Resize(ctx, options.ImageResizeOptions{Output: output, Path: path})
```

```rust [Rust]
let result = Image::resize(ImageResizeOptions::new(output, path))?;
```

```cpp [C++]
auto result = Image::resize(path, output);
auto result = Image::resize(path, output, width);
auto result = Image::resize(path, output, width, height);
```

:::

**Parameters** (the fields of `ImageResizeOptions`)

| Name                                                                            | Type                | Required | Description                                               |
| ------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------- |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `integer` \| `null` |          | The target height in pixels.                              |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`            | yes      | The output image path (its extension selects the format). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`            | yes      | The input image path.                                     |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `integer` \| `null` |          | The target width in pixels.                               |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata

## sharpen {#sharpen}

Unsharp-mask an image by a sigma and write the result.

::: code-group

```ts [TypeScript]
const result = Image.sharpen(path, output, amount);
```

```ts [WebAssembly]
const result = Image.sharpen(options);
```

```csharp [C#]
var result = Image.Sharpen(path, output, amount);
```

```java [Java]
var result = Image.sharpen(path, output, amount);
```

```python [Python]
result = Image.sharpen(path, output, amount)
```

```go [Go]
result, _, err := client.Image.Sharpen(ctx, options.ImageAdjustOptions{Amount: amount, Output: output, Path: path})
```

```rust [Rust]
let result = Image::sharpen(ImageAdjustOptions::new(amount, output, path))?;
```

```cpp [C++]
auto result = Image::sharpen(path, output, amount);
```

:::

**Parameters** (the fields of `ImageAdjustOptions`)

| Name                                                                            | Type     | Required | Description                                                                                       |
| ------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` | yes      | The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output image path (its extension selects the format).                                         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` | yes      | The input image path.                                                                             |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The written image's metadata
