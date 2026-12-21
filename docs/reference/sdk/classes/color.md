---
title: Color
outline: [2]
---

# Color

A library class: its methods are called on the class itself.

| Method                                | Summary                                                                             |
| ------------------------------------- | ----------------------------------------------------------------------------------- |
| [adjustHue](#adjustHue)               | Rotate a color's HSL hue by the given angle in degrees.                             |
| [apply](#apply)                       | Apply a named color operation to a single color.                                    |
| [applyChannel](#applyChannel)         | Apply a named color operation to every keyframe in a color channel.                 |
| [call](#call)                         | Dispatch a raw color helper by name.                                                |
| [complement](#complement)             | Return the color with its HSL hue rotated by 180 degrees.                           |
| [darken](#darken)                     | Reduce a color's HSL lightness by the given amount.                                 |
| [desaturate](#desaturate)             | Reduce a color's HSL saturation by the given amount.                                |
| [fade](#fade)                         | Set a color's alpha channel to the given alpha value.                               |
| [fadeIn](#fadeIn)                     | Raise a color's alpha channel by the given amount.                                  |
| [fadeOut](#fadeOut)                   | Lower a color's alpha channel by the given amount.                                  |
| [fromHsb](#fromHsb)                   | Build a color from hue/saturation/brightness/alpha components.                      |
| [fromHsl](#fromHsl)                   | Build a color from an HSL vector `[h, s, l, a]`.                                    |
| [fromSpace](#fromSpace)               | Convert an (x, y, z, w) tuple from the chosen color space back to a color.          |
| [gradient](#gradient)                 | Sample a multi-stop gradient at a normalized time in the chosen color space.        |
| [gradientChannel](#gradientChannel)   | Build a color keyframe channel by sampling a gradient across a time range.          |
| [grayscale](#grayscale)               | Drop HSL saturation to zero while preserving lightness and alpha.                   |
| [invert](#invert)                     | Invert RGB channels while keeping alpha unchanged.                                  |
| [lerp](#lerp)                         | Linearly interpolate between two colors.                                            |
| [lighten](#lighten)                   | Raise a color's HSL lightness by the given amount.                                  |
| [mix](#mix)                           | Blend two colors using a weighted mix that accounts for alpha.                      |
| [multiplyRgb](#multiplyRgb)           | Multiply a color RGB channels by a factor, preserving alpha.                        |
| [named](#named)                       | Return a named color from the OpenTK palette.                                       |
| [offset](#offset)                     | Add a per-component (x, y, z, w) delta to a color in the chosen color space.        |
| [offsetChannel](#offsetChannel)       | Offset every keyframe in a color channel by a per-component delta.                  |
| [opacify](#opacify)                   | Increase a color's alpha channel by the given amount.                               |
| [randomize](#randomize)               | Jitter a color's components within seeded per-component ranges in the chosen space. |
| [randomizeChannel](#randomizeChannel) | Jitter every keyframe of a color channel within seeded per-component ranges.        |
| [rotateHue](#rotateHue)               | Rotate a color's HSL hue by the given angle in degrees.                             |
| [saturate](#saturate)                 | Raise a color's HSL saturation by the given amount.                                 |
| [scale](#scale)                       | Multiply a color's components by a per-component factor in the chosen color space.  |
| [scaleChannel](#scaleChannel)         | Multiply every keyframe of a color channel by a per-component factor.               |
| [setComponent](#setComponent)         | Replace one component of a color in the chosen color space.                         |
| [shade](#shade)                       | Mix a color toward black by the given weight.                                       |
| [tint](#tint)                         | Mix a color toward white by the given weight.                                       |
| [toHsl](#toHsl)                       | Convert a color to its HSL vector `[h, s, l, a]`.                                   |
| [toRgba8](#toRgba8)                   | Convert a color to 8-bit RGBA channels.                                             |
| [toSpace](#toSpace)                   | Convert a color to an (x, y, z, w) tuple in the chosen color space.                 |
| [transparentize](#transparentize)     | Decrease a color's alpha channel by the given amount.                               |
| [withAlpha](#withAlpha)               | Return a color with its alpha channel set to the given value.                       |

## adjustHue {#adjustHue}

Rotate a color's HSL hue by the given angle in degrees.

::: code-group

```ts [TypeScript]
const result = await Color.adjustHue(color, degrees);
```

```ts [WebAssembly]
const result = Color.adjustHue(options);
```

```csharp [C#]
var result = Color.AdjustHue(color, degrees);
```

```java [Java]
var result = Color.adjustHue(color, degrees);
```

```python [Python]
result = Color.adjust_hue(color, degrees)
```

```go [Go]
result, _, err := client.Color.AdjustHue(ctx, options.ColorAdjustHueOptions{Color: color, Degrees: degrees})
```

```rust [Rust]
let result = Color::adjust_hue(ColorAdjustHueOptions::new(color, degrees))?;
```

```cpp [C++]
auto result = Color::adjust_hue(color, degrees);
```

:::

**Parameters** (the fields of `ColorAdjustHueOptions`)

| Name                                                                              | Type                                     | Required | Description                  |
| --------------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.             |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go) | `number`                                 | yes      | The hue rotation in degrees. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with its HSL hue rotated

## apply {#apply}

Apply a named color operation to a single color.

::: code-group

```ts [TypeScript]
const result = await Color.apply(color, op);
const result = await Color.apply(color, op, options);
```

```ts [WebAssembly]
const result = Color.apply(options);
```

```csharp [C#]
var result = Color.Apply(color, op);
var result = Color.Apply(color, op, options);
```

```java [Java]
var result = Color.apply(color, op);
var result = Color.apply(color, op, options);
```

```python [Python]
result = Color.apply(color, op)
result = Color.apply(color, op, options)
```

```go [Go]
result, _, err := client.Color.Apply(ctx, options.ColorApplyOptions{Color: color, Op: op})
```

```rust [Rust]
let result = Color::apply(ColorApplyOptions::new(color, op))?;
```

```cpp [C++]
auto result = Color::apply(color, op);
auto result = Color::apply(color, op, options);
```

:::

**Parameters** (the fields of `ColorApplyOptions`)

| Name                                                                                  | Type                                                       | Required | Description                                            |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------ |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)         | `number` \| `null`                                         |          | The target alpha.                                      |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)       | `number` \| `null`                                         |          | The operation amount.                                  |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)         | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                                       |
| `component` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Component` (C#, Go) | `integer` \| `null`                                        |          | The component index.                                   |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go)     | `number` \| `null`                                         |          | The hue rotation in degrees.                           |
| `op` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Op` (C#, Go)               | [ColorApplyOp](/reference/sdk/models/c#ColorApplyOp)       | yes      | The named color operation.                             |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)         | [Color4](/reference/sdk/models/c#Color4) \| `null`         |          | The second color for `mix`.                            |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)         | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space.                                       |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)         | `number` \| `null`                                         |          | The numeric component operand for the color operation. |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go)       | `number` \| `null`                                         |          | The mixing weight.                                     |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color after applying the named operation

## applyChannel {#applyChannel}

Apply a named color operation to every keyframe in a color channel.

::: code-group

```ts [TypeScript]
const result = await Color.applyChannel(channel, op);
const result = await Color.applyChannel(channel, op, options);
```

```ts [WebAssembly]
const result = Color.applyChannel(options);
```

```csharp [C#]
var result = Color.ApplyChannel(channel, op);
var result = Color.ApplyChannel(channel, op, options);
```

```java [Java]
var result = Color.applyChannel(channel, op);
var result = Color.applyChannel(channel, op, options);
```

```python [Python]
result = Color.apply_channel(channel, op)
result = Color.apply_channel(channel, op, options)
```

```go [Go]
result, _, err := client.Color.ApplyChannel(ctx, options.ColorApplyChannelOptions{Channel: channel, Op: op})
```

```rust [Rust]
let result = Color::apply_channel(ColorApplyChannelOptions::new(channel, op))?;
```

```cpp [C++]
auto result = Color::apply_channel(channel, op);
auto result = Color::apply_channel(channel, op, options);
```

:::

**Parameters** (the fields of `ColorApplyChannelOptions`)

| Name                                                                                  | Type                                                       | Required | Description                                                     |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)         | `number` \| `null`                                         |          | The target alpha.                                               |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)       | `number` \| `null`                                         |          | The operation amount.                                           |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)     | [Channel2d](/reference/sdk/models/c#Channel2d)             | yes      | The color keyframe channel.                                     |
| `component` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Component` (C#, Go) | `integer` \| `null`                                        |          | The component index.                                            |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go)     | `number` \| `null`                                         |          | The hue rotation in degrees.                                    |
| `op` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Op` (C#, Go)               | [ColorApplyOp](/reference/sdk/models/c#ColorApplyOp)       | yes      | The named color operation.                                      |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)         | [Color4](/reference/sdk/models/c#Color4) \| `null`         |          | The second color for `mix`.                                     |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)         | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space.                                                |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)         | `number` \| `null`                                         |          | The numeric component operand applied to each channel keyframe. |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go)       | `number` \| `null`                                         |          | The mixing weight.                                              |

**Returns** [ChannelResult](/reference/sdk/models/c#ChannelResult): The color channel after applying the named operation to every keyframe

## call {#call}

Dispatch a raw color helper by name.

::: code-group

```ts [TypeScript]
const result = await Color.call(name);
const result = await Color.call(name, input);
```

```ts [WebAssembly]
const result = Color.call(options);
```

```csharp [C#]
var result = Color.Call(name);
var result = Color.Call(name, input);
```

```java [Java]
var result = Color.call(name);
var result = Color.call(name, input);
```

```python [Python]
result = Color.call(name)
result = Color.call(name, input)
```

```go [Go]
result, _, err := client.Color.Call(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Color::call(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Color::call(name);
auto result = Color::call(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [HelperResult](/reference/sdk/models/h#HelperResult): The color, color channel, or component tuple returned by the invoked color helper

## complement {#complement}

Return the color with its HSL hue rotated by 180 degrees.

::: code-group

```ts [TypeScript]
const result = await Color.complement(color);
```

```ts [WebAssembly]
const result = Color.complement(options);
```

```csharp [C#]
var result = Color.Complement(color);
```

```java [Java]
var result = Color.complement(color);
```

```python [Python]
result = Color.complement(color)
```

```go [Go]
result, _, err := client.Color.Complement(ctx, options.ColorComplementOptions{Color: color})
```

```rust [Rust]
let result = Color::complement(ColorComplementOptions::new(color))?;
```

```cpp [C++]
auto result = Color::complement(color);
```

:::

**Parameters** (the fields of `ColorComplementOptions`)

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The complementary color, 180 degrees around the hue wheel

## darken {#darken}

Reduce a color's HSL lightness by the given amount.

::: code-group

```ts [TypeScript]
const result = await Color.darken(color, amount);
```

```ts [WebAssembly]
const result = Color.darken(options);
```

```csharp [C#]
var result = Color.Darken(color, amount);
```

```java [Java]
var result = Color.darken(color, amount);
```

```python [Python]
result = Color.darken(color, amount)
```

```go [Go]
result, _, err := client.Color.Darken(ctx, options.ColorDarkenOptions{Amount: amount, Color: color})
```

```rust [Rust]
let result = Color::darken(ColorDarkenOptions::new(amount, color))?;
```

```cpp [C++]
auto result = Color::darken(color, amount);
```

:::

**Parameters** (the fields of `ColorDarkenOptions`)

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with its HSL lightness reduced

## desaturate {#desaturate}

Reduce a color's HSL saturation by the given amount.

::: code-group

```ts [TypeScript]
const result = await Color.desaturate(color, amount);
```

```ts [WebAssembly]
const result = Color.desaturate(options);
```

```csharp [C#]
var result = Color.Desaturate(color, amount);
```

```java [Java]
var result = Color.desaturate(color, amount);
```

```python [Python]
result = Color.desaturate(color, amount)
```

```go [Go]
result, _, err := client.Color.Desaturate(ctx, options.ColorDesaturateOptions{Amount: amount, Color: color})
```

```rust [Rust]
let result = Color::desaturate(ColorDesaturateOptions::new(amount, color))?;
```

```cpp [C++]
auto result = Color::desaturate(color, amount);
```

:::

**Parameters** (the fields of `ColorDesaturateOptions`)

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with its HSL saturation reduced

## fade {#fade}

Set a color's alpha channel to the given alpha value.

::: code-group

```ts [TypeScript]
const result = await Color.fade(color, alpha);
```

```ts [WebAssembly]
const result = Color.fade(options);
```

```csharp [C#]
var result = Color.Fade(color, alpha);
```

```java [Java]
var result = Color.fade(color, alpha);
```

```python [Python]
result = Color.fade(color, alpha)
```

```go [Go]
result, _, err := client.Color.Fade(ctx, options.ColorFadeOptions{Alpha: alpha, Color: color})
```

```rust [Rust]
let result = Color::fade(ColorFadeOptions::new(alpha, color))?;
```

```cpp [C++]
auto result = Color::fade(color, alpha);
```

:::

**Parameters** (the fields of `ColorFadeOptions`)

| Name                                                                          | Type                                     | Required | Description       |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ----------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go) | `number`                                 | yes      | The target alpha. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.  |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with alpha set to the requested value

## fadeIn {#fadeIn}

Raise a color's alpha channel by the given amount.

::: code-group

```ts [TypeScript]
const result = await Color.fadeIn(color, amount);
```

```ts [WebAssembly]
const result = Color.fadeIn(options);
```

```csharp [C#]
var result = Color.FadeIn(color, amount);
```

```java [Java]
var result = Color.fadeIn(color, amount);
```

```python [Python]
result = Color.fade_in(color, amount)
```

```go [Go]
result, _, err := client.Color.FadeIn(ctx, options.ColorFadeInOptions{Amount: amount, Color: color})
```

```rust [Rust]
let result = Color::fade_in(ColorFadeInOptions::new(amount, color))?;
```

```cpp [C++]
auto result = Color::fade_in(color, amount);
```

:::

**Parameters** (the fields of `ColorFadeInOptions`)

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with raised alpha

## fadeOut {#fadeOut}

Lower a color's alpha channel by the given amount.

::: code-group

```ts [TypeScript]
const result = await Color.fadeOut(color, amount);
```

```ts [WebAssembly]
const result = Color.fadeOut(options);
```

```csharp [C#]
var result = Color.FadeOut(color, amount);
```

```java [Java]
var result = Color.fadeOut(color, amount);
```

```python [Python]
result = Color.fade_out(color, amount)
```

```go [Go]
result, _, err := client.Color.FadeOut(ctx, options.ColorFadeOutOptions{Amount: amount, Color: color})
```

```rust [Rust]
let result = Color::fade_out(ColorFadeOutOptions::new(amount, color))?;
```

```cpp [C++]
auto result = Color::fade_out(color, amount);
```

:::

**Parameters** (the fields of `ColorFadeOutOptions`)

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with lowered alpha

## fromHsb {#fromHsb}

Build a color from hue/saturation/brightness/alpha components.

::: code-group

```ts [TypeScript]
const result = await Color.fromHsb(hue, saturation, brightness, alpha);
```

```ts [WebAssembly]
const result = Color.fromHsb(options);
```

```csharp [C#]
var result = Color.FromHsb(hue, saturation, brightness, alpha);
```

```java [Java]
var result = Color.fromHsb(hue, saturation, brightness, alpha);
```

```python [Python]
result = Color.from_hsb(hue, saturation, brightness, alpha)
```

```go [Go]
result, _, err := client.Color.FromHsb(ctx, options.ColorFromHsbOptions{Alpha: alpha, Brightness: brightness, Hue: hue, Saturation: saturation})
```

```rust [Rust]
let result = Color::from_hsb(ColorFromHsbOptions::new(alpha, brightness, hue, saturation))?;
```

```cpp [C++]
auto result = Color::from_hsb(hue, saturation, brightness, alpha);
```

:::

**Parameters** (the fields of `ColorFromHsbOptions`)

| Name                                                                                    | Type     | Required | Description       |
| --------------------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)           | `number` | yes      | The alpha.        |
| `brightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brightness` (C#, Go) | `number` | yes      | The brightness.   |
| `hue` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hue` (C#, Go)               | `number` | yes      | The hue in turns. |
| `saturation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Saturation` (C#, Go) | `number` | yes      | The saturation.   |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Build a color from hue/saturation/brightness/alpha components.

## fromHsl {#fromHsl}

Build a color from an HSL vector `[h, s, l, a]`.

::: code-group

```ts [TypeScript]
const result = await Color.fromHsl(hsl);
```

```ts [WebAssembly]
const result = Color.fromHsl(options);
```

```csharp [C#]
var result = Color.FromHsl(hsl);
```

```java [Java]
var result = Color.fromHsl(hsl);
```

```python [Python]
result = Color.from_hsl(hsl)
```

```go [Go]
result, _, err := client.Color.FromHsl(ctx, options.ColorFromHslOptions{Hsl: hsl})
```

```rust [Rust]
let result = Color::from_hsl(ColorFromHslOptions::new(hsl))?;
```

```cpp [C++]
auto result = Color::from_hsl(hsl);
```

:::

**Parameters** (the fields of `ColorFromHslOptions`)

| Name                                                                      | Type                                       | Required | Description                                |
| ------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------ |
| `hsl` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hsl` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The hue/saturation/lightness/alpha vector. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Build a color from an HSL vector `[h, s, l, a]`.

## fromSpace {#fromSpace}

Convert an (x, y, z, w) tuple from the chosen color space back to a color.

::: code-group

```ts [TypeScript]
const result = await Color.fromSpace(value);
const result = await Color.fromSpace(value, options);
```

```ts [WebAssembly]
const result = Color.fromSpace(options);
```

```csharp [C#]
var result = Color.FromSpace(value);
var result = Color.FromSpace(value, options);
```

```java [Java]
var result = Color.fromSpace(value);
var result = Color.fromSpace(value, options);
```

```python [Python]
result = Color.from_space(value)
result = Color.from_space(value, options)
```

```go [Go]
result, _, err := client.Color.FromSpace(ctx, options.ColorFromSpaceOptions{Value: value})
```

```rust [Rust]
let result = Color::from_space(ColorFromSpaceOptions::new(value))?;
```

```cpp [C++]
auto result = Color::from_space(value);
auto result = Color::from_space(value, options);
```

:::

**Parameters** (the fields of `ColorFromSpaceOptions`)

| Name                                                                          | Type                                                       | Required | Description                               |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ----------------------------------------- |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go) | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).          |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The color components in the source space. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color converted from the requested color space

## gradient {#gradient}

Sample a multi-stop gradient at a normalized time in the chosen color space.

::: code-group

```ts [TypeScript]
const result = await Color.gradient(stops, t);
const result = await Color.gradient(stops, t, options);
```

```ts [WebAssembly]
const result = Color.gradient(options);
```

```csharp [C#]
var result = Color.Gradient(stops, t);
var result = Color.Gradient(stops, t, options);
```

```java [Java]
var result = Color.gradient(stops, t);
var result = Color.gradient(stops, t, options);
```

```python [Python]
result = Color.gradient(stops, t)
result = Color.gradient(stops, t, options)
```

```go [Go]
result, _, err := client.Color.Gradient(ctx, options.ColorGradientOptions{Stops: stops, T: t})
```

```rust [Rust]
let result = Color::gradient(ColorGradientOptions::new(stops, t))?;
```

```cpp [C++]
auto result = Color::gradient(stops, t);
auto result = Color::gradient(stops, t, options);
```

:::

**Parameters** (the fields of `ColorGradientOptions`)

| Name                                                                            | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `repeat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Repeat` (C#, Go) | `boolean` \| `null`                                        |          | Whether the gradient repeats.    |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |
| `stops` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stops` (C#, Go)   | [ColorStop](/reference/sdk/models/c#ColorStop)[]           | yes      | The gradient stops.              |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                                   | yes      | The sample time.                 |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color sampled from the gradient at the requested time

## gradientChannel {#gradientChannel}

Build a color keyframe channel by sampling a gradient across a time range.

::: code-group

```ts [TypeScript]
const result = await Color.gradientChannel(stops);
const result = await Color.gradientChannel(stops, options);
```

```ts [WebAssembly]
const result = Color.gradientChannel(options);
```

```csharp [C#]
var result = Color.GradientChannel(stops);
var result = Color.GradientChannel(stops, options);
```

```java [Java]
var result = Color.gradientChannel(stops);
var result = Color.gradientChannel(stops, options);
```

```python [Python]
result = Color.gradient_channel(stops)
result = Color.gradient_channel(stops, options)
```

```go [Go]
result, _, err := client.Color.GradientChannel(ctx, options.ColorGradientChannelOptions{Stops: stops})
```

```rust [Rust]
let result = Color::gradient_channel(ColorGradientChannelOptions::new(stops))?;
```

```cpp [C++]
auto result = Color::gradient_channel(stops);
auto result = Color::gradient_channel(stops, options);
```

:::

**Parameters** (the fields of `ColorGradientChannelOptions`)

| Name                                                                            | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer` \| `null`                                        |          | The sample count (default `16`). |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)       | `number` \| `null`                                         |          | The range end.                   |
| `repeat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Repeat` (C#, Go) | `boolean` \| `null`                                        |          | Whether the gradient repeats.    |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)   | `number` \| `null`                                         |          | The range start.                 |
| `stops` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stops` (C#, Go)   | [ColorStop](/reference/sdk/models/c#ColorStop)[]           | yes      | The gradient stops.              |

**Returns** [ChannelResult](/reference/sdk/models/c#ChannelResult): The color channel sampled from the gradient over the requested range

## grayscale {#grayscale}

Drop HSL saturation to zero while preserving lightness and alpha.

::: code-group

```ts [TypeScript]
const result = await Color.grayscale(color);
```

```ts [WebAssembly]
const result = Color.grayscale(options);
```

```csharp [C#]
var result = Color.Grayscale(color);
```

```java [Java]
var result = Color.grayscale(color);
```

```python [Python]
result = Color.grayscale(color)
```

```go [Go]
result, _, err := client.Color.Grayscale(ctx, options.ColorGrayscaleOptions{Color: color})
```

```rust [Rust]
let result = Color::grayscale(ColorGrayscaleOptions::new(color))?;
```

```cpp [C++]
auto result = Color::grayscale(color);
```

:::

**Parameters** (the fields of `ColorGrayscaleOptions`)

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with HSL saturation removed

## invert {#invert}

Invert RGB channels while keeping alpha unchanged.

::: code-group

```ts [TypeScript]
const result = await Color.invert(color);
```

```ts [WebAssembly]
const result = Color.invert(options);
```

```csharp [C#]
var result = Color.Invert(color);
```

```java [Java]
var result = Color.invert(color);
```

```python [Python]
result = Color.invert(color)
```

```go [Go]
result, _, err := client.Color.Invert(ctx, options.ColorInvertOptions{Color: color})
```

```rust [Rust]
let result = Color::invert(ColorInvertOptions::new(color))?;
```

```cpp [C++]
auto result = Color::invert(color);
```

:::

**Parameters** (the fields of `ColorInvertOptions`)

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with RGB channels inverted

## lerp {#lerp}

Linearly interpolate between two colors.

::: code-group

```ts [TypeScript]
const result = await Color.lerp(a, b, t);
```

```ts [WebAssembly]
const result = Color.lerp(options);
```

```csharp [C#]
var result = Color.Lerp(a, b, t);
```

```java [Java]
var result = Color.lerp(a, b, t);
```

```python [Python]
result = Color.lerp(a, b, t)
```

```go [Go]
result, _, err := client.Color.Lerp(ctx, options.ColorLerpOptions{A: a, B: b, T: t})
```

```rust [Rust]
let result = Color::lerp(ColorLerpOptions::new(a, b, t))?;
```

```cpp [C++]
auto result = Color::lerp(a, b, t);
```

:::

**Parameters** (the fields of `ColorLerpOptions`)

| Name                                                                  | Type                                     | Required | Description               |
| --------------------------------------------------------------------- | ---------------------------------------- | -------- | ------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The color at `t = 0`.     |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The color at `t = 1`.     |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number`                                 | yes      | The interpolation factor. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Linearly interpolate between two colors.

## lighten {#lighten}

Raise a color's HSL lightness by the given amount.

::: code-group

```ts [TypeScript]
const result = await Color.lighten(color, amount);
```

```ts [WebAssembly]
const result = Color.lighten(options);
```

```csharp [C#]
var result = Color.Lighten(color, amount);
```

```java [Java]
var result = Color.lighten(color, amount);
```

```python [Python]
result = Color.lighten(color, amount)
```

```go [Go]
result, _, err := client.Color.Lighten(ctx, options.ColorLightenOptions{Amount: amount, Color: color})
```

```rust [Rust]
let result = Color::lighten(ColorLightenOptions::new(amount, color))?;
```

```cpp [C++]
auto result = Color::lighten(color, amount);
```

:::

**Parameters** (the fields of `ColorLightenOptions`)

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with its HSL lightness raised

## mix {#mix}

Blend two colors using a weighted mix that accounts for alpha.

::: code-group

```ts [TypeScript]
const result = await Color.mix(color, other);
const result = await Color.mix(color, other, options);
```

```ts [WebAssembly]
const result = Color.mix(options);
```

```csharp [C#]
var result = Color.Mix(color, other);
var result = Color.Mix(color, other, options);
```

```java [Java]
var result = Color.mix(color, other);
var result = Color.mix(color, other, options);
```

```python [Python]
result = Color.mix(color, other)
result = Color.mix(color, other, options)
```

```go [Go]
result, _, err := client.Color.Mix(ctx, options.ColorMixOptions{Color: color, Other: other})
```

```rust [Rust]
let result = Color::mix(ColorMixOptions::new(color, other))?;
```

```cpp [C++]
auto result = Color::mix(color, other);
auto result = Color::mix(color, other, options);
```

:::

**Parameters** (the fields of `ColorMixOptions`)

| Name                                                                            | Type                                                       | Required | Description                        |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ---------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                   |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The second color.                  |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).   |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go) | `number` \| `null`                                         |          | The mixing weight (default `0.5`). |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The blended color

## multiplyRgb {#multiplyRgb}

Multiply a color RGB channels by a factor, preserving alpha.

::: code-group

```ts [TypeScript]
const result = await Color.multiplyRgb(color, factor);
```

```ts [WebAssembly]
const result = Color.multiplyRgb(options);
```

```csharp [C#]
var result = Color.MultiplyRgb(color, factor);
```

```java [Java]
var result = Color.multiplyRgb(color, factor);
```

```python [Python]
result = Color.multiply_rgb(color, factor)
```

```go [Go]
result, _, err := client.Color.MultiplyRgb(ctx, options.ColorMultiplyRgbOptions{Color: color, Factor: factor})
```

```rust [Rust]
let result = Color::multiply_rgb(ColorMultiplyRgbOptions::new(color, factor))?;
```

```cpp [C++]
auto result = Color::multiply_rgb(color, factor);
```

:::

**Parameters** (the fields of `ColorMultiplyRgbOptions`)

| Name                                                                            | Type                                     | Required | Description         |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | ------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.    |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | `number`                                 | yes      | The RGB multiplier. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Multiply a color RGB channels by a factor, preserving alpha.

## named {#named}

Return a named color from the OpenTK palette.

::: code-group

```ts [TypeScript]
const result = await Color.named(name);
```

```ts [WebAssembly]
const result = Color.named(options);
```

```csharp [C#]
var result = Color.Named(name);
```

```java [Java]
var result = Color.named(name);
```

```python [Python]
result = Color.named(name)
```

```go [Go]
result, _, err := client.Color.Named(ctx, options.ColorNamedOptions{Name: name})
```

```rust [Rust]
let result = Color::named(ColorNamedOptions::new(name))?;
```

```cpp [C++]
auto result = Color::named(name);
```

:::

**Parameters** (the fields of `ColorNamedOptions`)

| Name                                                                        | Type                                           | Required | Description             |
| --------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | [ColorName](/reference/sdk/models/c#ColorName) | yes      | The palette color name. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Return a named color from the OpenTK palette.

## offset {#offset}

Add a per-component (x, y, z, w) delta to a color in the chosen color space.

::: code-group

```ts [TypeScript]
const result = await Color.offset(color, delta);
const result = await Color.offset(color, delta, options);
```

```ts [WebAssembly]
const result = Color.offset(options);
```

```csharp [C#]
var result = Color.Offset(color, delta);
var result = Color.Offset(color, delta, options);
```

```java [Java]
var result = Color.offset(color, delta);
var result = Color.offset(color, delta, options);
```

```python [Python]
result = Color.offset(color, delta)
result = Color.offset(color, delta, options)
```

```go [Go]
result, _, err := client.Color.Offset(ctx, options.ColorOffsetOptions{Color: color, Delta: delta})
```

```rust [Rust]
let result = Color::offset(ColorOffsetOptions::new(color, delta))?;
```

```cpp [C++]
auto result = Color::offset(color, delta);
auto result = Color::offset(color, delta, options);
```

:::

**Parameters** (the fields of `ColorOffsetOptions`)

| Name                                                                          | Type                                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The per-component delta.         |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go) | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with the component delta applied

## offsetChannel {#offsetChannel}

Offset every keyframe in a color channel by a per-component delta.

::: code-group

```ts [TypeScript]
const result = await Color.offsetChannel(channel, delta);
const result = await Color.offsetChannel(channel, delta, options);
```

```ts [WebAssembly]
const result = Color.offsetChannel(options);
```

```csharp [C#]
var result = Color.OffsetChannel(channel, delta);
var result = Color.OffsetChannel(channel, delta, options);
```

```java [Java]
var result = Color.offsetChannel(channel, delta);
var result = Color.offsetChannel(channel, delta, options);
```

```python [Python]
result = Color.offset_channel(channel, delta)
result = Color.offset_channel(channel, delta, options)
```

```go [Go]
result, _, err := client.Color.OffsetChannel(ctx, options.ColorOffsetChannelOptions{Channel: channel, Delta: delta})
```

```rust [Rust]
let result = Color::offset_channel(ColorOffsetChannelOptions::new(channel, delta))?;
```

```cpp [C++]
auto result = Color::offset_channel(channel, delta);
auto result = Color::offset_channel(channel, delta, options);
```

:::

**Parameters** (the fields of `ColorOffsetChannelOptions`)

| Name                                                                              | Type                                                       | Required | Description                      |
| --------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d)             | yes      | The color keyframe channel.      |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go)     | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The per-component delta.         |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)     | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

**Returns** [ChannelResult](/reference/sdk/models/c#ChannelResult): The color channel with the delta applied to every keyframe

## opacify {#opacify}

Increase a color's alpha channel by the given amount.

::: code-group

```ts [TypeScript]
const result = await Color.opacify(color, amount);
```

```ts [WebAssembly]
const result = Color.opacify(options);
```

```csharp [C#]
var result = Color.Opacify(color, amount);
```

```java [Java]
var result = Color.opacify(color, amount);
```

```python [Python]
result = Color.opacify(color, amount)
```

```go [Go]
result, _, err := client.Color.Opacify(ctx, options.ColorOpacifyOptions{Amount: amount, Color: color})
```

```rust [Rust]
let result = Color::opacify(ColorOpacifyOptions::new(amount, color))?;
```

```cpp [C++]
auto result = Color::opacify(color, amount);
```

:::

**Parameters** (the fields of `ColorOpacifyOptions`)

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with increased alpha

## randomize {#randomize}

Jitter a color's components within seeded per-component ranges in the chosen space.

::: code-group

```ts [TypeScript]
const result = await Color.randomize(color);
const result = await Color.randomize(color, options);
```

```ts [WebAssembly]
const result = Color.randomize(options);
```

```csharp [C#]
var result = Color.Randomize(color);
var result = Color.Randomize(color, options);
```

```java [Java]
var result = Color.randomize(color);
var result = Color.randomize(color, options);
```

```python [Python]
result = Color.randomize(color)
result = Color.randomize(color, options)
```

```go [Go]
result, _, err := client.Color.Randomize(ctx, options.ColorRandomizeOptions{Color: color})
```

```rust [Rust]
let result = Color::randomize(ColorRandomizeOptions::new(color))?;
```

```cpp [C++]
auto result = Color::randomize(color);
auto result = Color::randomize(color, options);
```

:::

**Parameters** (the fields of `ColorRandomizeOptions`)

| Name                                                                          | Type                                                       | Required | Description                           |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                      |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)     | [Vector4](/reference/sdk/models/v#Vector4) \| `null`       |          | The maximum component offset.         |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)     | [Vector4](/reference/sdk/models/v#Vector4) \| `null`       |          | The minimum component offset.         |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)   | `integer` \| `null`                                        |          | The deterministic randomization seed. |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go) | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with seeded jitter applied

## randomizeChannel {#randomizeChannel}

Jitter every keyframe of a color channel within seeded per-component ranges.

::: code-group

```ts [TypeScript]
const result = await Color.randomizeChannel(channel);
const result = await Color.randomizeChannel(channel, options);
```

```ts [WebAssembly]
const result = Color.randomizeChannel(options);
```

```csharp [C#]
var result = Color.RandomizeChannel(channel);
var result = Color.RandomizeChannel(channel, options);
```

```java [Java]
var result = Color.randomizeChannel(channel);
var result = Color.randomizeChannel(channel, options);
```

```python [Python]
result = Color.randomize_channel(channel)
result = Color.randomize_channel(channel, options)
```

```go [Go]
result, _, err := client.Color.RandomizeChannel(ctx, options.ColorRandomizeChannelOptions{Channel: channel})
```

```rust [Rust]
let result = Color::randomize_channel(ColorRandomizeChannelOptions::new(channel))?;
```

```cpp [C++]
auto result = Color::randomize_channel(channel);
auto result = Color::randomize_channel(channel, options);
```

:::

**Parameters** (the fields of `ColorRandomizeChannelOptions`)

| Name                                                                              | Type                                                       | Required | Description                           |
| --------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d)             | yes      | The color keyframe channel.           |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)         | [Vector4](/reference/sdk/models/v#Vector4) \| `null`       |          | The maximum component offset.         |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)         | [Vector4](/reference/sdk/models/v#Vector4) \| `null`       |          | The minimum component offset.         |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)       | `integer` \| `null`                                        |          | The deterministic randomization seed. |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)     | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).      |

**Returns** [ChannelResult](/reference/sdk/models/c#ChannelResult): The color channel with seeded jitter applied to every keyframe

## rotateHue {#rotateHue}

Rotate a color's HSL hue by the given angle in degrees.

::: code-group

```ts [TypeScript]
const result = await Color.rotateHue(color, degrees);
```

```ts [WebAssembly]
const result = Color.rotateHue(options);
```

```csharp [C#]
var result = Color.RotateHue(color, degrees);
```

```java [Java]
var result = Color.rotateHue(color, degrees);
```

```python [Python]
result = Color.rotate_hue(color, degrees)
```

```go [Go]
result, _, err := client.Color.RotateHue(ctx, options.ColorRotateHueOptions{Color: color, Degrees: degrees})
```

```rust [Rust]
let result = Color::rotate_hue(ColorRotateHueOptions::new(color, degrees))?;
```

```cpp [C++]
auto result = Color::rotate_hue(color, degrees);
```

:::

**Parameters** (the fields of `ColorRotateHueOptions`)

| Name                                                                              | Type                                     | Required | Description                  |
| --------------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.             |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go) | `number`                                 | yes      | The hue rotation in degrees. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with its HSL hue rotated

## saturate {#saturate}

Raise a color's HSL saturation by the given amount.

::: code-group

```ts [TypeScript]
const result = await Color.saturate(color, amount);
```

```ts [WebAssembly]
const result = Color.saturate(options);
```

```csharp [C#]
var result = Color.Saturate(color, amount);
```

```java [Java]
var result = Color.saturate(color, amount);
```

```python [Python]
result = Color.saturate(color, amount)
```

```go [Go]
result, _, err := client.Color.Saturate(ctx, options.ColorSaturateOptions{Amount: amount, Color: color})
```

```rust [Rust]
let result = Color::saturate(ColorSaturateOptions::new(amount, color))?;
```

```cpp [C++]
auto result = Color::saturate(color, amount);
```

:::

**Parameters** (the fields of `ColorSaturateOptions`)

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with its HSL saturation raised

## scale {#scale}

Multiply a color's components by a per-component factor in the chosen color space.

::: code-group

```ts [TypeScript]
const result = await Color.scale(color, factor);
const result = await Color.scale(color, factor, options);
```

```ts [WebAssembly]
const result = Color.scale(options);
```

```csharp [C#]
var result = Color.Scale(color, factor);
var result = Color.Scale(color, factor, options);
```

```java [Java]
var result = Color.scale(color, factor);
var result = Color.scale(color, factor, options);
```

```python [Python]
result = Color.scale(color, factor)
result = Color.scale(color, factor, options)
```

```go [Go]
result, _, err := client.Color.Scale(ctx, options.ColorScaleOptions{Color: color, Factor: factor})
```

```rust [Rust]
let result = Color::scale(ColorScaleOptions::new(color, factor))?;
```

```cpp [C++]
auto result = Color::scale(color, factor);
auto result = Color::scale(color, factor, options);
```

:::

**Parameters** (the fields of `ColorScaleOptions`)

| Name                                                                            | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The per-component factor.        |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with the component factors applied

## scaleChannel {#scaleChannel}

Multiply every keyframe of a color channel by a per-component factor.

::: code-group

```ts [TypeScript]
const result = await Color.scaleChannel(channel, factor);
const result = await Color.scaleChannel(channel, factor, options);
```

```ts [WebAssembly]
const result = Color.scaleChannel(options);
```

```csharp [C#]
var result = Color.ScaleChannel(channel, factor);
var result = Color.ScaleChannel(channel, factor, options);
```

```java [Java]
var result = Color.scaleChannel(channel, factor);
var result = Color.scaleChannel(channel, factor, options);
```

```python [Python]
result = Color.scale_channel(channel, factor)
result = Color.scale_channel(channel, factor, options)
```

```go [Go]
result, _, err := client.Color.ScaleChannel(ctx, options.ColorScaleChannelOptions{Channel: channel, Factor: factor})
```

```rust [Rust]
let result = Color::scale_channel(ColorScaleChannelOptions::new(channel, factor))?;
```

```cpp [C++]
auto result = Color::scale_channel(channel, factor);
auto result = Color::scale_channel(channel, factor, options);
```

:::

**Parameters** (the fields of `ColorScaleChannelOptions`)

| Name                                                                              | Type                                                       | Required | Description                      |
| --------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d)             | yes      | The color keyframe channel.      |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go)   | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The per-component factor.        |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)     | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

**Returns** [ChannelResult](/reference/sdk/models/c#ChannelResult): The color channel with the factors applied to every keyframe

## setComponent {#setComponent}

Replace one component of a color in the chosen color space.

::: code-group

```ts [TypeScript]
const result = await Color.setComponent(color, component, value);
const result = await Color.setComponent(color, component, value, options);
```

```ts [WebAssembly]
const result = Color.setComponent(options);
```

```csharp [C#]
var result = Color.SetComponent(color, component, value);
var result = Color.SetComponent(color, component, value, options);
```

```java [Java]
var result = Color.setComponent(color, component, value);
var result = Color.setComponent(color, component, value, options);
```

```python [Python]
result = Color.set_component(color, component, value)
result = Color.set_component(color, component, value, options)
```

```go [Go]
result, _, err := client.Color.SetComponent(ctx, options.ColorSetComponentOptions{Color: color, Component: component, Value: value})
```

```rust [Rust]
let result = Color::set_component(ColorSetComponentOptions::new(color, component, value))?;
```

```cpp [C++]
auto result = Color::set_component(color, component, value);
auto result = Color::set_component(color, component, value, options);
```

:::

**Parameters** (the fields of `ColorSetComponentOptions`)

| Name                                                                                  | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)         | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `component` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Component` (C#, Go) | `integer`                                                  | yes      | The component index.             |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)         | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)         | `number`                                                   | yes      | The new component value.         |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with the selected component replaced

## shade {#shade}

Mix a color toward black by the given weight.

::: code-group

```ts [TypeScript]
const result = await Color.shade(color);
const result = await Color.shade(color, options);
```

```ts [WebAssembly]
const result = Color.shade(options);
```

```csharp [C#]
var result = Color.Shade(color);
var result = Color.Shade(color, options);
```

```java [Java]
var result = Color.shade(color);
var result = Color.shade(color, options);
```

```python [Python]
result = Color.shade(color)
result = Color.shade(color, options)
```

```go [Go]
result, _, err := client.Color.Shade(ctx, options.ColorShadeOptions{Color: color})
```

```rust [Rust]
let result = Color::shade(ColorShadeOptions::new(color))?;
```

```cpp [C++]
auto result = Color::shade(color);
auto result = Color::shade(color, options);
```

:::

**Parameters** (the fields of `ColorShadeOptions`)

| Name                                                                            | Type                                                       | Required | Description                       |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                  |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).  |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go) | `number` \| `null`                                         |          | The shade weight (default `0.5`). |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color mixed toward black

## tint {#tint}

Mix a color toward white by the given weight.

::: code-group

```ts [TypeScript]
const result = await Color.tint(color);
const result = await Color.tint(color, options);
```

```ts [WebAssembly]
const result = Color.tint(options);
```

```csharp [C#]
var result = Color.Tint(color);
var result = Color.Tint(color, options);
```

```java [Java]
var result = Color.tint(color);
var result = Color.tint(color, options);
```

```python [Python]
result = Color.tint(color)
result = Color.tint(color, options)
```

```go [Go]
result, _, err := client.Color.Tint(ctx, options.ColorTintOptions{Color: color})
```

```rust [Rust]
let result = Color::tint(ColorTintOptions::new(color))?;
```

```cpp [C++]
auto result = Color::tint(color);
auto result = Color::tint(color, options);
```

:::

**Parameters** (the fields of `ColorTintOptions`)

| Name                                                                            | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go) | `number` \| `null`                                         |          | The tint weight (default `0.5`). |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color mixed toward white

## toHsl {#toHsl}

Convert a color to its HSL vector `[h, s, l, a]`.

::: code-group

```ts [TypeScript]
const result = await Color.toHsl(color);
```

```ts [WebAssembly]
const result = Color.toHsl(options);
```

```csharp [C#]
var result = Color.ToHsl(color);
```

```java [Java]
var result = Color.toHsl(color);
```

```python [Python]
result = Color.to_hsl(color)
```

```go [Go]
result, _, err := client.Color.ToHsl(ctx, options.ColorToHslOptions{Color: color})
```

```rust [Rust]
let result = Color::to_hsl(ColorToHslOptions::new(color))?;
```

```cpp [C++]
auto result = Color::to_hsl(color);
```

:::

**Parameters** (the fields of `ColorToHslOptions`)

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Convert a color to its HSL vector `[h, s, l, a]`.

## toRgba8 {#toRgba8}

Convert a color to 8-bit RGBA channels.

::: code-group

```ts [TypeScript]
const result = await Color.toRgba8(color);
```

```ts [WebAssembly]
const result = Color.toRgba8(options);
```

```csharp [C#]
var result = Color.ToRgba8(color);
```

```java [Java]
var result = Color.toRgba8(color);
```

```python [Python]
result = Color.to_rgba8(color)
```

```go [Go]
result, _, err := client.Color.ToRgba8(ctx, options.ColorToRgba8Options{Color: color})
```

```rust [Rust]
let result = Color::to_rgba8(ColorToRgba8Options::new(color))?;
```

```cpp [C++]
auto result = Color::to_rgba8(color);
```

:::

**Parameters** (the fields of `ColorToRgba8Options`)

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

**Returns** [RgbaColorResult](/reference/sdk/models/r#RgbaColorResult): Convert a color to 8-bit RGBA channels.

## toSpace {#toSpace}

Convert a color to an (x, y, z, w) tuple in the chosen color space.

::: code-group

```ts [TypeScript]
const result = await Color.toSpace(color);
const result = await Color.toSpace(color, options);
```

```ts [WebAssembly]
const result = Color.toSpace(options);
```

```csharp [C#]
var result = Color.ToSpace(color);
var result = Color.ToSpace(color, options);
```

```java [Java]
var result = Color.toSpace(color);
var result = Color.toSpace(color, options);
```

```python [Python]
result = Color.to_space(color)
result = Color.to_space(color, options)
```

```go [Go]
result, _, err := client.Color.ToSpace(ctx, options.ColorToSpaceOptions{Color: color})
```

```rust [Rust]
let result = Color::to_space(ColorToSpaceOptions::new(color))?;
```

```cpp [C++]
auto result = Color::to_space(color);
auto result = Color::to_space(color, options);
```

:::

**Parameters** (the fields of `ColorToSpaceOptions`)

| Name                                                                          | Type                                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go) | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

**Returns** [NumberListResult](/reference/sdk/models/n#NumberListResult): The color components in the requested color space

## transparentize {#transparentize}

Decrease a color's alpha channel by the given amount.

::: code-group

```ts [TypeScript]
const result = await Color.transparentize(color, amount);
```

```ts [WebAssembly]
const result = Color.transparentize(options);
```

```csharp [C#]
var result = Color.Transparentize(color, amount);
```

```java [Java]
var result = Color.transparentize(color, amount);
```

```python [Python]
result = Color.transparentize(color, amount)
```

```go [Go]
result, _, err := client.Color.Transparentize(ctx, options.ColorTransparentizeOptions{Amount: amount, Color: color})
```

```rust [Rust]
let result = Color::transparentize(ColorTransparentizeOptions::new(amount, color))?;
```

```cpp [C++]
auto result = Color::transparentize(color, amount);
```

:::

**Parameters** (the fields of `ColorTransparentizeOptions`)

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with decreased alpha

## withAlpha {#withAlpha}

Return a color with its alpha channel set to the given value.

::: code-group

```ts [TypeScript]
const result = await Color.withAlpha(color, alpha);
```

```ts [WebAssembly]
const result = Color.withAlpha(options);
```

```csharp [C#]
var result = Color.WithAlpha(color, alpha);
```

```java [Java]
var result = Color.withAlpha(color, alpha);
```

```python [Python]
result = Color.with_alpha(color, alpha)
```

```go [Go]
result, _, err := client.Color.WithAlpha(ctx, options.ColorWithAlphaOptions{Alpha: alpha, Color: color})
```

```rust [Rust]
let result = Color::with_alpha(ColorWithAlphaOptions::new(alpha, color))?;
```

```cpp [C++]
auto result = Color::with_alpha(color, alpha);
```

:::

**Parameters** (the fields of `ColorWithAlphaOptions`)

| Name                                                                          | Type                                     | Required | Description       |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ----------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go) | `number`                                 | yes      | The target alpha. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.  |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): The color with alpha set to the requested value
