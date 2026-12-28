---
title: ChannelEffects
outline: [2]
---

# ChannelEffects

A library class: its methods are called on the class itself.

| Method                                                | Summary                                                                                                     |
| ----------------------------------------------------- | ----------------------------------------------------------------------------------------------------------- |
| [createArithmetic](#createArithmetic)                 | Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.           |
| [createBlend](#createBlend)                           | Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.                |
| [createCalculations](#createCalculations)             | Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.         |
| [createChannelCombiner](#createChannelCombiner)       | Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.     |
| [createCompoundArithmetic](#createCompoundArithmetic) | Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.  |
| [createInvert](#createInvert)                         | Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.               |
| [createMinimax](#createMinimax)                       | Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.              |
| [createRemoveColorMatting](#createRemoveColorMatting) | Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults. |
| [createSetChannels](#createSetChannels)               | Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.         |
| [createSetMatte](#createSetMatte)                     | Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.            |
| [createShiftChannels](#createShiftChannels)           | Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.       |
| [createSolidComposite](#createSolidComposite)         | Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.      |
| [createSourceComposite](#createSourceComposite)       | Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.     |

## createArithmetic {#createArithmetic}

Create a configured `Arithmetic` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createArithmetic(operator, redValue, greenValue, blueValue, clip);
```

```ts [WebAssembly]
const result = ChannelEffects.createArithmetic(options);
```

```csharp [C#]
var result = ChannelEffects.CreateArithmetic(operator, redValue, greenValue, blueValue, clip);
```

```java [Java]
var result = ChannelEffects.createArithmetic(operator, redValue, greenValue, blueValue, clip);
```

```python [Python]
result = ChannelEffects.create_arithmetic(operator, redValue, greenValue, blueValue, clip)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateArithmetic(ctx, options.CreateArithmeticOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_arithmetic(CreateArithmeticOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_arithmetic(operator, red_value, green_value, blue_value, clip);
```

:::

**Parameters** (the fields of `CreateArithmeticOptions`)

| Name                                                                                                     | Type                | Required | Description                                                                                                                                                |
| -------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blueValue` (TypeScript, WebAssembly, Java, Python) · `BlueValue` (C#, Go) · `blue_value` (Rust, C++)    | `number` \| `null`  |          | Blue Value [range 0..255].                                                                                                                                 |
| `clip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clip` (C#, Go)                              | `boolean` \| `null` |          | Clip Result Values.                                                                                                                                        |
| `greenValue` (TypeScript, WebAssembly, Java, Python) · `GreenValue` (C#, Go) · `green_value` (Rust, C++) | `number` \| `null`  |          | Green Value [range 0..255].                                                                                                                                |
| `operator` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Operator` (C#, Go)                      | `integer` \| `null` |          | Operator (0: And, 1: Or, 2: Xor, 3: Add, 4: Subtract, 5: Difference, 6: Min, 7: Max, 8: Block Above, 9: Block Below, 10: Slice, 11: Multiply, 12: Screen). |
| `redValue` (TypeScript, WebAssembly, Java, Python) · `RedValue` (C#, Go) · `red_value` (Rust, C++)       | `number` \| `null`  |          | Red Value [range 0..255].                                                                                                                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBlend {#createBlend}

Create a configured `Blend` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createBlend(
    blendWithLayer,
    mode,
    blendWithOriginal,
    ifLayerSizesDiffer
);
```

```ts [WebAssembly]
const result = ChannelEffects.createBlend(options);
```

```csharp [C#]
var result = ChannelEffects.CreateBlend(blendWithLayer, mode, blendWithOriginal, ifLayerSizesDiffer);
```

```java [Java]
var result = ChannelEffects.createBlend(blendWithLayer, mode, blendWithOriginal, ifLayerSizesDiffer);
```

```python [Python]
result = ChannelEffects.create_blend(blendWithLayer, mode, blendWithOriginal, ifLayerSizesDiffer)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateBlend(ctx, options.CreateBlendOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_blend(CreateBlendOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_blend(blend_with_layer, mode, blend_with_original, if_layer_sizes_differ);
```

:::

**Parameters** (the fields of `CreateBlendOptions`)

| Name                                                                                                                               | Type                | Required | Description                                                                        |
| ---------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------- |
| `blendWithLayer` (TypeScript, WebAssembly, Java, Python) · `BlendWithLayer` (C#, Go) · `blend_with_layer` (Rust, C++)              | `integer` \| `null` |          | Blend With Layer.                                                                  |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++)     | `number` \| `null`  |          | Blend With Original [range 0..100].                                                |
| `ifLayerSizesDiffer` (TypeScript, WebAssembly, Java, Python) · `IfLayerSizesDiffer` (C#, Go) · `if_layer_sizes_differ` (Rust, C++) | `integer` \| `null` |          | If Layer Sizes Differ (0: Center, 1: Stretch to Fit).                              |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)                                                        | `integer` \| `null` |          | Mode (0: Crossfade, 1: Color Only, 2: Tint Only, 3: Darken Only, 4: Lighten Only). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCalculations {#createCalculations}

Create a configured `Calculations` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createCalculations(
    inputChannel,
    invertInput,
    secondLayer,
    secondLayerChannel,
    secondLayerOpacity,
    invertSecondLayer,
    stretchSecondLayerToFit,
    blendingMode,
    preserveTransparency
);
```

```ts [WebAssembly]
const result = ChannelEffects.createCalculations(options);
```

```csharp [C#]
var result = ChannelEffects.CreateCalculations(inputChannel, invertInput, secondLayer, secondLayerChannel, secondLayerOpacity, invertSecondLayer, stretchSecondLayerToFit, blendingMode, preserveTransparency);
```

```java [Java]
var result = ChannelEffects.createCalculations(inputChannel, invertInput, secondLayer, secondLayerChannel, secondLayerOpacity, invertSecondLayer, stretchSecondLayerToFit, blendingMode, preserveTransparency);
```

```python [Python]
result = ChannelEffects.create_calculations(inputChannel, invertInput, secondLayer, secondLayerChannel, secondLayerOpacity, invertSecondLayer, stretchSecondLayerToFit, blendingMode, preserveTransparency)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateCalculations(ctx, options.CreateCalculationsOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_calculations(CreateCalculationsOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_calculations(input_channel, invert_input, second_layer, second_layer_channel, second_layer_opacity, invert_second_layer, stretch_second_layer_to_fit, blending_mode, preserve_transparency);
```

:::

**Parameters** (the fields of `CreateCalculationsOptions`)

| Name                                                                                                                                               | Type                | Required | Description                                                                                                                                                                                                                                                                                                                            |
| -------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                                     | `integer` \| `null` |          | Blending Mode (0: Normal, 1: Darken, 2: Multiply, 3: Color Burn, 4: Linear Burn, 5: Add, 6: Lighten, 7: Screen, 8: Color Dodge, 9: Linear Dodge, 10: Overlay, 11: Soft Light, 12: Hard Light, 13: Linear Light, 14: Vivid Light, 15: Pin Light, 16: Hard Mix, 17: Difference, 18: Exclusion, 19: Hue, 20: Saturation, 21: Luminosity). |
| `inputChannel` (TypeScript, WebAssembly, Java, Python) · `InputChannel` (C#, Go) · `input_channel` (Rust, C++)                                     | `integer` \| `null` |          | Input Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).                                                                                                                                                                                                                                                                 |
| `invertInput` (TypeScript, WebAssembly, Java, Python) · `InvertInput` (C#, Go) · `invert_input` (Rust, C++)                                        | `boolean` \| `null` |          | Invert Input.                                                                                                                                                                                                                                                                                                                          |
| `invertSecondLayer` (TypeScript, WebAssembly, Java, Python) · `InvertSecondLayer` (C#, Go) · `invert_second_layer` (Rust, C++)                     | `boolean` \| `null` |          | Invert Second Layer.                                                                                                                                                                                                                                                                                                                   |
| `preserveTransparency` (TypeScript, WebAssembly, Java, Python) · `PreserveTransparency` (C#, Go) · `preserve_transparency` (Rust, C++)             | `boolean` \| `null` |          | Preserve Transparency.                                                                                                                                                                                                                                                                                                                 |
| `secondLayer` (TypeScript, WebAssembly, Java, Python) · `SecondLayer` (C#, Go) · `second_layer` (Rust, C++)                                        | `integer` \| `null` |          | Second Layer.                                                                                                                                                                                                                                                                                                                          |
| `secondLayerChannel` (TypeScript, WebAssembly, Java, Python) · `SecondLayerChannel` (C#, Go) · `second_layer_channel` (Rust, C++)                  | `integer` \| `null` |          | Second Layer Channel (0: RGBA, 1: Gray, 2: Red, 3: Green, 4: Blue, 5: Alpha).                                                                                                                                                                                                                                                          |
| `secondLayerOpacity` (TypeScript, WebAssembly, Java, Python) · `SecondLayerOpacity` (C#, Go) · `second_layer_opacity` (Rust, C++)                  | `number` \| `null`  |          | Second Layer Opacity [range 0..100].                                                                                                                                                                                                                                                                                                   |
| `stretchSecondLayerToFit` (TypeScript, WebAssembly, Java, Python) · `StretchSecondLayerToFit` (C#, Go) · `stretch_second_layer_to_fit` (Rust, C++) | `boolean` \| `null` |          | Stretch Second Layer to Fit.                                                                                                                                                                                                                                                                                                           |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createChannelCombiner {#createChannelCombiner}

Create a configured `Channel Combiner` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createChannelCombiner(
    useSecondLayer,
    sourceLayer,
    from,
    to,
    invert,
    solidAlpha
);
```

```ts [WebAssembly]
const result = ChannelEffects.createChannelCombiner(options);
```

```csharp [C#]
var result = ChannelEffects.CreateChannelCombiner(useSecondLayer, sourceLayer, from, to, invert, solidAlpha);
```

```java [Java]
var result = ChannelEffects.createChannelCombiner(useSecondLayer, sourceLayer, from, to, invert, solidAlpha);
```

```python [Python]
result = ChannelEffects.create_channel_combiner(useSecondLayer, sourceLayer, from, to, invert, solidAlpha)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateChannelCombiner(ctx, options.CreateChannelCombinerOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_channel_combiner(CreateChannelCombinerOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_channel_combiner(use_second_layer, source_layer, from, to, invert, solid_alpha);
```

:::

**Parameters** (the fields of `CreateChannelCombinerOptions`)

| Name                                                                                                                  | Type                | Required | Description                                                                                                                                                                            |
| --------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)                                           | `integer` \| `null` |          | From (0: RGB to HLS, 1: HLS to RGB, 2: RGB to YUV, 3: YUV to RGB, 4: Red, 5: Green, 6: Blue, 7: Alpha, 8: Lightness, 9: Hue, 10: Saturation, 11: Luminance, 12: Max RGB, 13: Min RGB). |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                       | `boolean` \| `null` |          | Invert.                                                                                                                                                                                |
| `solidAlpha` (TypeScript, WebAssembly, Java, Python) · `SolidAlpha` (C#, Go) · `solid_alpha` (Rust, C++)              | `boolean` \| `null` |          | Solid Alpha.                                                                                                                                                                           |
| `sourceLayer` (TypeScript, WebAssembly, Java, Python) · `SourceLayer` (C#, Go) · `source_layer` (Rust, C++)           | `integer` \| `null` |          | Source Layer.                                                                                                                                                                          |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)                                               | `integer` \| `null` |          | To (0: Red Only, 1: Green Only, 2: Blue Only, 3: Alpha Only, 4: Lightness Only, 5: Hue Only, 6: Saturation Only, 7: Grayscale, 8: Saturation Multiplied).                              |
| `useSecondLayer` (TypeScript, WebAssembly, Java, Python) · `UseSecondLayer` (C#, Go) · `use_second_layer` (Rust, C++) | `boolean` \| `null` |          | Use 2nd Layer.                                                                                                                                                                         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCompoundArithmetic {#createCompoundArithmetic}

Create a configured `Compound Arithmetic` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createCompoundArithmetic(
    secondSource,
    operator,
    operateOnChannels,
    overflowBehavior,
    stretchSecondSourceToFit,
    blendWithOriginal
);
```

```ts [WebAssembly]
const result = ChannelEffects.createCompoundArithmetic(options);
```

```csharp [C#]
var result = ChannelEffects.CreateCompoundArithmetic(secondSource, operator, operateOnChannels, overflowBehavior, stretchSecondSourceToFit, blendWithOriginal);
```

```java [Java]
var result = ChannelEffects.createCompoundArithmetic(secondSource, operator, operateOnChannels, overflowBehavior, stretchSecondSourceToFit, blendWithOriginal);
```

```python [Python]
result = ChannelEffects.create_compound_arithmetic(secondSource, operator, operateOnChannels, overflowBehavior, stretchSecondSourceToFit, blendWithOriginal)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateCompoundArithmetic(ctx, options.CreateCompoundArithmeticOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_compound_arithmetic(CreateCompoundArithmeticOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_compound_arithmetic(second_source, operator, operate_on_channels, overflow_behavior, stretch_second_source_to_fit, blend_with_original);
```

:::

**Parameters** (the fields of `CreateCompoundArithmeticOptions`)

| Name                                                                                                                                                  | Type                | Required | Description                                                                                                                                                                           |
| ----------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++)                        | `number` \| `null`  |          | Blend With Original [range 0..100].                                                                                                                                                   |
| `operateOnChannels` (TypeScript, WebAssembly, Java, Python) · `OperateOnChannels` (C#, Go) · `operate_on_channels` (Rust, C++)                        | `integer` \| `null` |          | Operate On Channels (0: RGB, 1: ARGB, 2: Alpha).                                                                                                                                      |
| `operator` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Operator` (C#, Go)                                                                   | `integer` \| `null` |          | Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: And, 6: Or, 7: Xor, 8: Lighten, 9: Darken, 10: Minimum, 11: Maximum, 12: Screen, 13: Overlay, 14: Hard Light). |
| `overflowBehavior` (TypeScript, WebAssembly, Java, Python) · `OverflowBehavior` (C#, Go) · `overflow_behavior` (Rust, C++)                            | `integer` \| `null` |          | Overflow Behavior (0: Clip, 1: Wrap, 2: Scale).                                                                                                                                       |
| `secondSource` (TypeScript, WebAssembly, Java, Python) · `SecondSource` (C#, Go) · `second_source` (Rust, C++)                                        | `integer` \| `null` |          | Second Source Layer.                                                                                                                                                                  |
| `stretchSecondSourceToFit` (TypeScript, WebAssembly, Java, Python) · `StretchSecondSourceToFit` (C#, Go) · `stretch_second_source_to_fit` (Rust, C++) | `boolean` \| `null` |          | Stretch Second Source to Fit.                                                                                                                                                         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createInvert {#createInvert}

Create a configured `Invert` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createInvert(channel, blend);
```

```ts [WebAssembly]
const result = ChannelEffects.createInvert(options);
```

```csharp [C#]
var result = ChannelEffects.CreateInvert(channel, blend);
```

```java [Java]
var result = ChannelEffects.createInvert(channel, blend);
```

```python [Python]
result = ChannelEffects.create_invert(channel, blend)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateInvert(ctx, options.CreateInvertOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_invert(CreateInvertOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_invert(channel, blend);
```

:::

**Parameters** (the fields of `CreateInvertOptions`)

| Name                                                                              | Type                | Required | Description                                                                                                                                                                      |
| --------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)     | `number` \| `null`  |          | Blend With Original [range 0..100].                                                                                                                                              |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go) | `integer` \| `null` |          | Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: HLS, 5: Hue, 6: Lightness, 7: Saturation, 8: YIQ, 9: Luminance, 10: In Phase Chrominance, 11: Quadrature Chrominance, 12: Alpha). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMinimax {#createMinimax}

Create a configured `Minimax` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createMinimax(operation, radius, channel, direction, dontShrinkEdges);
```

```ts [WebAssembly]
const result = ChannelEffects.createMinimax(options);
```

```csharp [C#]
var result = ChannelEffects.CreateMinimax(operation, radius, channel, direction, dontShrinkEdges);
```

```java [Java]
var result = ChannelEffects.createMinimax(operation, radius, channel, direction, dontShrinkEdges);
```

```python [Python]
result = ChannelEffects.create_minimax(operation, radius, channel, direction, dontShrinkEdges)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateMinimax(ctx, options.CreateMinimaxOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_minimax(CreateMinimaxOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_minimax(operation, radius, channel, direction, dont_shrink_edges);
```

:::

**Parameters** (the fields of `CreateMinimaxOptions`)

| Name                                                                                                                     | Type                | Required | Description                                                                           |
| ------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ------------------------------------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                                        | `integer` \| `null` |          | Channel (0: Color, 1: Alpha, 2: Alpha and Color, 3: Red, 4: Green, 5: Blue).          |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                                    | `integer` \| `null` |          | Direction (0: Horizontal & Vertical, 1: Just Horizontal, 2: Just Vertical).           |
| `dontShrinkEdges` (TypeScript, WebAssembly, Java, Python) · `DontShrinkEdges` (C#, Go) · `dont_shrink_edges` (Rust, C++) | `boolean` \| `null` |          | Don't Shrink Edges.                                                                   |
| `operation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Operation` (C#, Go)                                    | `integer` \| `null` |          | Operation (0: Minimum, 1: Maximum, 2: Minimum Then Maximum, 3: Maximum Then Minimum). |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                          | `number` \| `null`  |          | Radius [range 0..500].                                                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRemoveColorMatting {#createRemoveColorMatting}

Create a configured `Remove Color Matting` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createRemoveColorMatting(backgroundColor, clipHdr);
```

```ts [WebAssembly]
const result = ChannelEffects.createRemoveColorMatting(options);
```

```csharp [C#]
var result = ChannelEffects.CreateRemoveColorMatting(backgroundColor, clipHdr);
```

```java [Java]
var result = ChannelEffects.createRemoveColorMatting(backgroundColor, clipHdr);
```

```python [Python]
result = ChannelEffects.create_remove_color_matting(backgroundColor, clipHdr)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateRemoveColorMatting(ctx, options.CreateRemoveColorMattingOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_remove_color_matting(CreateRemoveColorMattingOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_remove_color_matting(background_color, clip_hdr);
```

:::

**Parameters** (the fields of `CreateRemoveColorMattingOptions`)

| Name                                                                                                                    | Type                                               | Required | Description       |
| ----------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------- |
| `backgroundColor` (TypeScript, WebAssembly, Java, Python) · `BackgroundColor` (C#, Go) · `background_color` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Background Color. |
| `clipHdr` (TypeScript, WebAssembly, Java, Python) · `ClipHdr` (C#, Go) · `clip_hdr` (Rust, C++)                         | `boolean` \| `null`                                |          | Clip HDR Values.  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSetChannels {#createSetChannels}

Create a configured `Set Channels` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createSetChannels(
    sourceLayer1,
    setRedTo,
    sourceLayer2,
    setGreenTo,
    sourceLayer3,
    setBlueTo,
    sourceLayer4,
    setAlphaTo,
    stretchLayersToFit
);
```

```ts [WebAssembly]
const result = ChannelEffects.createSetChannels(options);
```

```csharp [C#]
var result = ChannelEffects.CreateSetChannels(sourceLayer1, setRedTo, sourceLayer2, setGreenTo, sourceLayer3, setBlueTo, sourceLayer4, setAlphaTo, stretchLayersToFit);
```

```java [Java]
var result = ChannelEffects.createSetChannels(sourceLayer1, setRedTo, sourceLayer2, setGreenTo, sourceLayer3, setBlueTo, sourceLayer4, setAlphaTo, stretchLayersToFit);
```

```python [Python]
result = ChannelEffects.create_set_channels(sourceLayer1, setRedTo, sourceLayer2, setGreenTo, sourceLayer3, setBlueTo, sourceLayer4, setAlphaTo, stretchLayersToFit)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateSetChannels(ctx, options.CreateSetChannelsOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_set_channels(CreateSetChannelsOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_set_channels(source_layer1, set_red_to, source_layer2, set_green_to, source_layer3, set_blue_to, source_layer4, set_alpha_to, stretch_layers_to_fit);
```

:::

**Parameters** (the fields of `CreateSetChannelsOptions`)

| Name                                                                                                                               | Type                | Required | Description                                                                                                                                  |
| ---------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `setAlphaTo` (TypeScript, WebAssembly, Java, Python) · `SetAlphaTo` (C#, Go) · `set_alpha_to` (Rust, C++)                          | `integer` \| `null` |          | Set Alpha To Source 4's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off). |
| `setBlueTo` (TypeScript, WebAssembly, Java, Python) · `SetBlueTo` (C#, Go) · `set_blue_to` (Rust, C++)                             | `integer` \| `null` |          | Set Blue To Source 3's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).  |
| `setGreenTo` (TypeScript, WebAssembly, Java, Python) · `SetGreenTo` (C#, Go) · `set_green_to` (Rust, C++)                          | `integer` \| `null` |          | Set Green To Source 2's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off). |
| `setRedTo` (TypeScript, WebAssembly, Java, Python) · `SetRedTo` (C#, Go) · `set_red_to` (Rust, C++)                                | `integer` \| `null` |          | Set Red To Source 1's (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).   |
| `sourceLayer1` (TypeScript, WebAssembly, Java, Python) · `SourceLayer1` (C#, Go) · `source_layer1` (Rust, C++)                     | `integer` \| `null` |          | Source Layer 1.                                                                                                                              |
| `sourceLayer2` (TypeScript, WebAssembly, Java, Python) · `SourceLayer2` (C#, Go) · `source_layer2` (Rust, C++)                     | `integer` \| `null` |          | Source Layer 2.                                                                                                                              |
| `sourceLayer3` (TypeScript, WebAssembly, Java, Python) · `SourceLayer3` (C#, Go) · `source_layer3` (Rust, C++)                     | `integer` \| `null` |          | Source Layer 3.                                                                                                                              |
| `sourceLayer4` (TypeScript, WebAssembly, Java, Python) · `SourceLayer4` (C#, Go) · `source_layer4` (Rust, C++)                     | `integer` \| `null` |          | Source Layer 4.                                                                                                                              |
| `stretchLayersToFit` (TypeScript, WebAssembly, Java, Python) · `StretchLayersToFit` (C#, Go) · `stretch_layers_to_fit` (Rust, C++) | `boolean` \| `null` |          | Stretch Layers to Fit.                                                                                                                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSetMatte {#createSetMatte}

Create a configured `Set Matte` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createSetMatte(
    takeMatteFromLayer,
    takeMatteFrom,
    invertMatte,
    stretchMatteToFit,
    compositeMatteWithOriginal,
    premultiplyMatteLayer
);
```

```ts [WebAssembly]
const result = ChannelEffects.createSetMatte(options);
```

```csharp [C#]
var result = ChannelEffects.CreateSetMatte(takeMatteFromLayer, takeMatteFrom, invertMatte, stretchMatteToFit, compositeMatteWithOriginal, premultiplyMatteLayer);
```

```java [Java]
var result = ChannelEffects.createSetMatte(takeMatteFromLayer, takeMatteFrom, invertMatte, stretchMatteToFit, compositeMatteWithOriginal, premultiplyMatteLayer);
```

```python [Python]
result = ChannelEffects.create_set_matte(takeMatteFromLayer, takeMatteFrom, invertMatte, stretchMatteToFit, compositeMatteWithOriginal, premultiplyMatteLayer)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateSetMatte(ctx, options.CreateSetMatteOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_set_matte(CreateSetMatteOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_set_matte(take_matte_from_layer, take_matte_from, invert_matte, stretch_matte_to_fit, composite_matte_with_original, premultiply_matte_layer);
```

:::

**Parameters** (the fields of `CreateSetMatteOptions`)

| Name                                                                                                                                                       | Type                | Required | Description                                                                                                              |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `compositeMatteWithOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeMatteWithOriginal` (C#, Go) · `composite_matte_with_original` (Rust, C++) | `boolean` \| `null` |          | Composite Matte with Original.                                                                                           |
| `invertMatte` (TypeScript, WebAssembly, Java, Python) · `InvertMatte` (C#, Go) · `invert_matte` (Rust, C++)                                                | `boolean` \| `null` |          | Invert Matte.                                                                                                            |
| `premultiplyMatteLayer` (TypeScript, WebAssembly, Java, Python) · `PremultiplyMatteLayer` (C#, Go) · `premultiply_matte_layer` (Rust, C++)                 | `boolean` \| `null` |          | Premultiply Matte Layer.                                                                                                 |
| `stretchMatteToFit` (TypeScript, WebAssembly, Java, Python) · `StretchMatteToFit` (C#, Go) · `stretch_matte_to_fit` (Rust, C++)                            | `boolean` \| `null` |          | Stretch Matte to Fit.                                                                                                    |
| `takeMatteFrom` (TypeScript, WebAssembly, Java, Python) · `TakeMatteFrom` (C#, Go) · `take_matte_from` (Rust, C++)                                         | `integer` \| `null` |          | Use For Matte (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Off). |
| `takeMatteFromLayer` (TypeScript, WebAssembly, Java, Python) · `TakeMatteFromLayer` (C#, Go) · `take_matte_from_layer` (Rust, C++)                         | `integer` \| `null` |          | Take Matte From Layer.                                                                                                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createShiftChannels {#createShiftChannels}

Create a configured `Shift Channels` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createShiftChannels(
    takeAlphaFrom,
    takeRedFrom,
    takeGreenFrom,
    takeBlueFrom
);
```

```ts [WebAssembly]
const result = ChannelEffects.createShiftChannels(options);
```

```csharp [C#]
var result = ChannelEffects.CreateShiftChannels(takeAlphaFrom, takeRedFrom, takeGreenFrom, takeBlueFrom);
```

```java [Java]
var result = ChannelEffects.createShiftChannels(takeAlphaFrom, takeRedFrom, takeGreenFrom, takeBlueFrom);
```

```python [Python]
result = ChannelEffects.create_shift_channels(takeAlphaFrom, takeRedFrom, takeGreenFrom, takeBlueFrom)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateShiftChannels(ctx, options.CreateShiftChannelsOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_shift_channels(CreateShiftChannelsOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_shift_channels(take_alpha_from, take_red_from, take_green_from, take_blue_from);
```

:::

**Parameters** (the fields of `CreateShiftChannelsOptions`)

| Name                                                                                                               | Type                | Required | Description                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `takeAlphaFrom` (TypeScript, WebAssembly, Java, Python) · `TakeAlphaFrom` (C#, Go) · `take_alpha_from` (Rust, C++) | `integer` \| `null` |          | Take Alpha From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On). |
| `takeBlueFrom` (TypeScript, WebAssembly, Java, Python) · `TakeBlueFrom` (C#, Go) · `take_blue_from` (Rust, C++)    | `integer` \| `null` |          | Take Blue From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).  |
| `takeGreenFrom` (TypeScript, WebAssembly, Java, Python) · `TakeGreenFrom` (C#, Go) · `take_green_from` (Rust, C++) | `integer` \| `null` |          | Take Green From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On). |
| `takeRedFrom` (TypeScript, WebAssembly, Java, Python) · `TakeRedFrom` (C#, Go) · `take_red_from` (Rust, C++)       | `integer` \| `null` |          | Take Red From (0: Alpha, 1: Red, 2: Green, 3: Blue, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full On, 9: Full Off, 10: Half On).   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSolidComposite {#createSolidComposite}

Create a configured `Solid Composite` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createSolidComposite(sourceOpacity, color, opacity, blendingMode);
```

```ts [WebAssembly]
const result = ChannelEffects.createSolidComposite(options);
```

```csharp [C#]
var result = ChannelEffects.CreateSolidComposite(sourceOpacity, color, opacity, blendingMode);
```

```java [Java]
var result = ChannelEffects.createSolidComposite(sourceOpacity, color, opacity, blendingMode);
```

```python [Python]
result = ChannelEffects.create_solid_composite(sourceOpacity, color, opacity, blendingMode)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateSolidComposite(ctx, options.CreateSolidCompositeOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_solid_composite(CreateSolidCompositeOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_solid_composite(source_opacity, color, opacity, blending_mode);
```

:::

**Parameters** (the fields of `CreateSolidCompositeOptions`)

| Name                                                                                                              | Type                                               | Required | Description                                                                                                                                                           |
| ----------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)    | `integer` \| `null`                                |          | Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Color, 11: Luminosity). |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                     | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color.                                                                                                                                                                |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                 | `number` \| `null`                                 |          | Opacity [range 0..100].                                                                                                                                               |
| `sourceOpacity` (TypeScript, WebAssembly, Java, Python) · `SourceOpacity` (C#, Go) · `source_opacity` (Rust, C++) | `number` \| `null`                                 |          | Source Opacity [range 0..100].                                                                                                                                        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSourceComposite {#createSourceComposite}

Create a configured `Source Composite` Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ChannelEffects.createSourceComposite(topLayer, opacity, compositeOriginal, rgbOnly);
```

```ts [WebAssembly]
const result = ChannelEffects.createSourceComposite(options);
```

```csharp [C#]
var result = ChannelEffects.CreateSourceComposite(topLayer, opacity, compositeOriginal, rgbOnly);
```

```java [Java]
var result = ChannelEffects.createSourceComposite(topLayer, opacity, compositeOriginal, rgbOnly);
```

```python [Python]
result = ChannelEffects.create_source_composite(topLayer, opacity, compositeOriginal, rgbOnly)
```

```go [Go]
result, _, err := client.ChannelEffects.CreateSourceComposite(ctx, options.CreateSourceCompositeOptions{})
```

```rust [Rust]
let result = ChannelEffects::create_source_composite(CreateSourceCompositeOptions::default())?;
```

```cpp [C++]
auto result = ChannelEffects::create_source_composite(top_layer, opacity, composite_original, rgb_only);
```

:::

**Parameters** (the fields of `CreateSourceCompositeOptions`)

| Name                                                                                                                          | Type                | Required | Description                                                                                                                                                                                                                           |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `compositeOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOriginal` (C#, Go) · `composite_original` (Rust, C++) | `integer` \| `null` |          | Composite Original (0: In Front, 1: In Back, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Darken, 9: Lighten, 10: Difference, 11: Hue, 12: Saturation, 13: Color, 14: Luminosity, 15: Stencil Alpha). |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                             | `number` \| `null`  |          | Opacity [range 0..100].                                                                                                                                                                                                               |
| `rgbOnly` (TypeScript, WebAssembly, Java, Python) · `RgbOnly` (C#, Go) · `rgb_only` (Rust, C++)                               | `boolean` \| `null` |          | RGB Only.                                                                                                                                                                                                                             |
| `topLayer` (TypeScript, WebAssembly, Java, Python) · `TopLayer` (C#, Go) · `top_layer` (Rust, C++)                            | `integer` \| `null` |          | Top Layer.                                                                                                                                                                                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
