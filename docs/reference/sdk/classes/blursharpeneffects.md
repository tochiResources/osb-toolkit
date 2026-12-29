---
title: BlurSharpenEffects
outline: [2]
---

# BlurSharpenEffects

A library class: its methods are called on the class itself.

| Method                                                | Summary                                                                                                            |
| ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------ |
| [createBilateralBlur](#createBilateralBlur)           | Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.       |
| [createCameraLensBlur](#createCameraLensBlur)         | Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.     |
| [createCameraShakeDeblur](#createCameraShakeDeblur)   | Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.  |
| [createChannelBlur](#createChannelBlur)               | Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.         |
| [createCompoundBlur](#createCompoundBlur)             | Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.        |
| [createCrossBlur](#createCrossBlur)                   | Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.           |
| [createDirectionalBlur](#createDirectionalBlur)       | Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.     |
| [createFastBoxBlur](#createFastBoxBlur)               | Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.        |
| [createFastRadialBlur](#createFastRadialBlur)         | Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.     |
| [createGaussianBlur](#createGaussianBlur)             | Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.        |
| [createRadialBlur](#createRadialBlur)                 | Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.          |
| [createSharpen](#createSharpen)                       | Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.              |
| [createSmartBlur](#createSmartBlur)                   | Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.           |
| [createUnsharpMask](#createUnsharpMask)               | Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.         |
| [createVariableRadialBlur](#createVariableRadialBlur) | Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults. |
| [createVectorBlur](#createVectorBlur)                 | Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.          |

## createBilateralBlur {#createBilateralBlur}

Create a configured `Bilateral Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createBilateralBlur(radius, threshold, colorize);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createBilateralBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateBilateralBlur(radius, threshold, colorize);
```

```java [Java]
var result = BlurSharpenEffects.createBilateralBlur(radius, threshold, colorize);
```

```python [Python]
result = BlurSharpenEffects.create_bilateral_blur(radius, threshold, colorize)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateBilateralBlur(ctx, options.CreateBilateralBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_bilateral_blur(CreateBilateralBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_bilateral_blur(radius, threshold, colorize);
```

:::

**Parameters** (the fields of `CreateBilateralBlurOptions`)

| Name                                                                                  | Type                | Required | Description               |
| ------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------- |
| `colorize` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Colorize` (C#, Go)   | `boolean` \| `null` |          | Colorize.                 |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)       | `number` \| `null`  |          | Radius [range 0..200].    |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go) | `number` \| `null`  |          | Threshold [range 0..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCameraLensBlur {#createCameraLensBlur}

Create a configured `Camera Lens Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createCameraLensBlur(
    blurRadius,
    irisPropertiesIrisShape,
    irisPropertiesIrisRoundness,
    irisPropertiesIrisAspectRatio,
    irisPropertiesIrisRotation,
    irisPropertiesDiffractionFringe,
    blurMapBlurMapLayer,
    blurMapChannel,
    blurMapPlacement,
    blurMapBlurFocalDistance,
    blurMapInvertBlurMap,
    highlightSpecularBrightness,
    highlightSpecularThreshold,
    highlightHighlightSaturation,
    repeatEdge,
    useLinear
);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createCameraLensBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateCameraLensBlur(blurRadius, irisPropertiesIrisShape, irisPropertiesIrisRoundness, irisPropertiesIrisAspectRatio, irisPropertiesIrisRotation, irisPropertiesDiffractionFringe, blurMapBlurMapLayer, blurMapChannel, blurMapPlacement, blurMapBlurFocalDistance, blurMapInvertBlurMap, highlightSpecularBrightness, highlightSpecularThreshold, highlightHighlightSaturation, repeatEdge, useLinear);
```

```java [Java]
var result = BlurSharpenEffects.createCameraLensBlur(blurRadius, irisPropertiesIrisShape, irisPropertiesIrisRoundness, irisPropertiesIrisAspectRatio, irisPropertiesIrisRotation, irisPropertiesDiffractionFringe, blurMapBlurMapLayer, blurMapChannel, blurMapPlacement, blurMapBlurFocalDistance, blurMapInvertBlurMap, highlightSpecularBrightness, highlightSpecularThreshold, highlightHighlightSaturation, repeatEdge, useLinear);
```

```python [Python]
result = BlurSharpenEffects.create_camera_lens_blur(blurRadius, irisPropertiesIrisShape, irisPropertiesIrisRoundness, irisPropertiesIrisAspectRatio, irisPropertiesIrisRotation, irisPropertiesDiffractionFringe, blurMapBlurMapLayer, blurMapChannel, blurMapPlacement, blurMapBlurFocalDistance, blurMapInvertBlurMap, highlightSpecularBrightness, highlightSpecularThreshold, highlightHighlightSaturation, repeatEdge, useLinear)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateCameraLensBlur(ctx, options.CreateCameraLensBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_camera_lens_blur(CreateCameraLensBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_camera_lens_blur(blur_radius, iris_properties_iris_shape, iris_properties_iris_roundness, iris_properties_iris_aspect_ratio, iris_properties_iris_rotation, iris_properties_diffraction_fringe, blur_map_blur_map_layer, blur_map_channel, blur_map_placement, blur_map_blur_focal_distance, blur_map_invert_blur_map, highlight_specular_brightness, highlight_specular_threshold, highlight_highlight_saturation, repeat_edge, use_linear);
```

:::

**Parameters** (the fields of `CreateCameraLensBlurOptions`)

| Name                                                                                                                                                                      | Type                | Required | Description                                                                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------- |
| `blurMapBlurFocalDistance` (TypeScript, WebAssembly, Java, Python) · `BlurMapBlurFocalDistance` (C#, Go) · `blur_map_blur_focal_distance` (Rust, C++)                     | `number` \| `null`  |          | Blur Focal Distance [range 0..255].                                                                                  |
| `blurMapBlurMapLayer` (TypeScript, WebAssembly, Java, Python) · `BlurMapBlurMapLayer` (C#, Go) · `blur_map_blur_map_layer` (Rust, C++)                                    | `integer` \| `null` |          | Layer.                                                                                                               |
| `blurMapChannel` (TypeScript, WebAssembly, Java, Python) · `BlurMapChannel` (C#, Go) · `blur_map_channel` (Rust, C++)                                                     | `integer` \| `null` |          | Channel (0: Luminance, 1: Alpha, 2: Color).                                                                          |
| `blurMapInvertBlurMap` (TypeScript, WebAssembly, Java, Python) · `BlurMapInvertBlurMap` (C#, Go) · `blur_map_invert_blur_map` (Rust, C++)                                 | `boolean` \| `null` |          | Invert Blur Map.                                                                                                     |
| `blurMapPlacement` (TypeScript, WebAssembly, Java, Python) · `BlurMapPlacement` (C#, Go) · `blur_map_placement` (Rust, C++)                                               | `integer` \| `null` |          | Placement (0: Center, 1: Stretch).                                                                                   |
| `blurRadius` (TypeScript, WebAssembly, Java, Python) · `BlurRadius` (C#, Go) · `blur_radius` (Rust, C++)                                                                  | `number` \| `null`  |          | Blur Radius [range 0..500].                                                                                          |
| `highlightHighlightSaturation` (TypeScript, WebAssembly, Java, Python) · `HighlightHighlightSaturation` (C#, Go) · `highlight_highlight_saturation` (Rust, C++)           | `number` \| `null`  |          | Saturation [range 0..100].                                                                                           |
| `highlightSpecularBrightness` (TypeScript, WebAssembly, Java, Python) · `HighlightSpecularBrightness` (C#, Go) · `highlight_specular_brightness` (Rust, C++)              | `number` \| `null`  |          | Gain [range 0..100].                                                                                                 |
| `highlightSpecularThreshold` (TypeScript, WebAssembly, Java, Python) · `HighlightSpecularThreshold` (C#, Go) · `highlight_specular_threshold` (Rust, C++)                 | `number` \| `null`  |          | Threshold [range 0..255].                                                                                            |
| `irisPropertiesDiffractionFringe` (TypeScript, WebAssembly, Java, Python) · `IrisPropertiesDiffractionFringe` (C#, Go) · `iris_properties_diffraction_fringe` (Rust, C++) | `number` \| `null`  |          | Diffraction Fringe [range 0..500].                                                                                   |
| `irisPropertiesIrisAspectRatio` (TypeScript, WebAssembly, Java, Python) · `IrisPropertiesIrisAspectRatio` (C#, Go) · `iris_properties_iris_aspect_ratio` (Rust, C++)      | `number` \| `null`  |          | Aspect Ratio [range 0.01..100].                                                                                      |
| `irisPropertiesIrisRotation` (TypeScript, WebAssembly, Java, Python) · `IrisPropertiesIrisRotation` (C#, Go) · `iris_properties_iris_rotation` (Rust, C++)                | `number` \| `null`  |          | Rotation.                                                                                                            |
| `irisPropertiesIrisRoundness` (TypeScript, WebAssembly, Java, Python) · `IrisPropertiesIrisRoundness` (C#, Go) · `iris_properties_iris_roundness` (Rust, C++)             | `number` \| `null`  |          | Roundness [range 0..100].                                                                                            |
| `irisPropertiesIrisShape` (TypeScript, WebAssembly, Java, Python) · `IrisPropertiesIrisShape` (C#, Go) · `iris_properties_iris_shape` (Rust, C++)                         | `integer` \| `null` |          | Shape (0: Triangle, 1: Square, 2: Pentagon, 3: Hexagon, 4: Heptagon, 5: Octagon, 6: Nonagon, 7: Decagon, 8: Circle). |
| `repeatEdge` (TypeScript, WebAssembly, Java, Python) · `RepeatEdge` (C#, Go) · `repeat_edge` (Rust, C++)                                                                  | `boolean` \| `null` |          | Repeat Edge Pixels.                                                                                                  |
| `useLinear` (TypeScript, WebAssembly, Java, Python) · `UseLinear` (C#, Go) · `use_linear` (Rust, C++)                                                                     | `boolean` \| `null` |          | Use Linear Working Space.                                                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCameraShakeDeblur {#createCameraShakeDeblur}

Create a configured `Camera-Shake Deblur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createCameraShakeDeblur(
    blurDuration,
    deblurMethod,
    strength,
    shakeSensitivity,
    searchRange,
    patchSize,
    threshold,
    showBlurryFrames
);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createCameraShakeDeblur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateCameraShakeDeblur(blurDuration, deblurMethod, strength, shakeSensitivity, searchRange, patchSize, threshold, showBlurryFrames);
```

```java [Java]
var result = BlurSharpenEffects.createCameraShakeDeblur(blurDuration, deblurMethod, strength, shakeSensitivity, searchRange, patchSize, threshold, showBlurryFrames);
```

```python [Python]
result = BlurSharpenEffects.create_camera_shake_deblur(blurDuration, deblurMethod, strength, shakeSensitivity, searchRange, patchSize, threshold, showBlurryFrames)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateCameraShakeDeblur(ctx, options.CreateCameraShakeDeblurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_camera_shake_deblur(CreateCameraShakeDeblurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_camera_shake_deblur(blur_duration, deblur_method, strength, shake_sensitivity, search_range, patch_size, threshold, show_blurry_frames);
```

:::

**Parameters** (the fields of `CreateCameraShakeDeblurOptions`)

| Name                                                                                                                        | Type                | Required | Description                                            |
| --------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------ |
| `blurDuration` (TypeScript, WebAssembly, Java, Python) · `BlurDuration` (C#, Go) · `blur_duration` (Rust, C++)              | `number` \| `null`  |          | Blur Duration [range 1..10].                           |
| `deblurMethod` (TypeScript, WebAssembly, Java, Python) · `DeblurMethod` (C#, Go) · `deblur_method` (Rust, C++)              | `integer` \| `null` |          | Deblur Method (0: High Quality (slower), 1: Standard). |
| `patchSize` (TypeScript, WebAssembly, Java, Python) · `PatchSize` (C#, Go) · `patch_size` (Rust, C++)                       | `number` \| `null`  |          | Patch Size [range 8..256].                             |
| `searchRange` (TypeScript, WebAssembly, Java, Python) · `SearchRange` (C#, Go) · `search_range` (Rust, C++)                 | `number` \| `null`  |          | Search Range [range 0..64].                            |
| `shakeSensitivity` (TypeScript, WebAssembly, Java, Python) · `ShakeSensitivity` (C#, Go) · `shake_sensitivity` (Rust, C++)  | `number` \| `null`  |          | Shake Sensitivity [range 0..100].                      |
| `showBlurryFrames` (TypeScript, WebAssembly, Java, Python) · `ShowBlurryFrames` (C#, Go) · `show_blurry_frames` (Rust, C++) | `boolean` \| `null` |          | Show Blurry Frames.                                    |
| `strength` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strength` (C#, Go)                                         | `number` \| `null`  |          | Strength [range 100..200].                             |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                       | `number` \| `null`  |          | Threshold [range 0..500].                              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createChannelBlur {#createChannelBlur}

Create a configured `Channel Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createChannelBlur(
    redBlurriness,
    greenBlurriness,
    blueBlurriness,
    alphaBlurriness,
    repeatEdge,
    dimensions
);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createChannelBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateChannelBlur(redBlurriness, greenBlurriness, blueBlurriness, alphaBlurriness, repeatEdge, dimensions);
```

```java [Java]
var result = BlurSharpenEffects.createChannelBlur(redBlurriness, greenBlurriness, blueBlurriness, alphaBlurriness, repeatEdge, dimensions);
```

```python [Python]
result = BlurSharpenEffects.create_channel_blur(redBlurriness, greenBlurriness, blueBlurriness, alphaBlurriness, repeatEdge, dimensions)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateChannelBlur(ctx, options.CreateChannelBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_channel_blur(CreateChannelBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_channel_blur(red_blurriness, green_blurriness, blue_blurriness, alpha_blurriness, repeat_edge, dimensions);
```

:::

**Parameters** (the fields of `CreateChannelBlurOptions`)

| Name                                                                                                                    | Type                | Required | Description                                                               |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------- |
| `alphaBlurriness` (TypeScript, WebAssembly, Java, Python) · `AlphaBlurriness` (C#, Go) · `alpha_blurriness` (Rust, C++) | `number` \| `null`  |          | Alpha Blurriness [range 0..3000].                                         |
| `blueBlurriness` (TypeScript, WebAssembly, Java, Python) · `BlueBlurriness` (C#, Go) · `blue_blurriness` (Rust, C++)    | `number` \| `null`  |          | Blue Blurriness [range 0..3000].                                          |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                                 | `integer` \| `null` |          | Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical). |
| `greenBlurriness` (TypeScript, WebAssembly, Java, Python) · `GreenBlurriness` (C#, Go) · `green_blurriness` (Rust, C++) | `number` \| `null`  |          | Green Blurriness [range 0..3000].                                         |
| `redBlurriness` (TypeScript, WebAssembly, Java, Python) · `RedBlurriness` (C#, Go) · `red_blurriness` (Rust, C++)       | `number` \| `null`  |          | Red Blurriness [range 0..3000].                                           |
| `repeatEdge` (TypeScript, WebAssembly, Java, Python) · `RepeatEdge` (C#, Go) · `repeat_edge` (Rust, C++)                | `boolean` \| `null` |          | Repeat Edge Pixels.                                                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCompoundBlur {#createCompoundBlur}

Create a configured `Compound Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createCompoundBlur(
    blurLayer,
    maximumBlur,
    stretchMapToFit,
    invertBlur
);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createCompoundBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateCompoundBlur(blurLayer, maximumBlur, stretchMapToFit, invertBlur);
```

```java [Java]
var result = BlurSharpenEffects.createCompoundBlur(blurLayer, maximumBlur, stretchMapToFit, invertBlur);
```

```python [Python]
result = BlurSharpenEffects.create_compound_blur(blurLayer, maximumBlur, stretchMapToFit, invertBlur)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateCompoundBlur(ctx, options.CreateCompoundBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_compound_blur(CreateCompoundBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_compound_blur(blur_layer, maximum_blur, stretch_map_to_fit, invert_blur);
```

:::

**Parameters** (the fields of `CreateCompoundBlurOptions`)

| Name                                                                                                                      | Type                | Required | Description                   |
| ------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------- |
| `blurLayer` (TypeScript, WebAssembly, Java, Python) · `BlurLayer` (C#, Go) · `blur_layer` (Rust, C++)                     | `integer` \| `null` |          | Blur Layer.                   |
| `invertBlur` (TypeScript, WebAssembly, Java, Python) · `InvertBlur` (C#, Go) · `invert_blur` (Rust, C++)                  | `boolean` \| `null` |          | Invert Blur.                  |
| `maximumBlur` (TypeScript, WebAssembly, Java, Python) · `MaximumBlur` (C#, Go) · `maximum_blur` (Rust, C++)               | `number` \| `null`  |          | Maximum Blur [range 0..1000]. |
| `stretchMapToFit` (TypeScript, WebAssembly, Java, Python) · `StretchMapToFit` (C#, Go) · `stretch_map_to_fit` (Rust, C++) | `boolean` \| `null` |          | Stretch Map to Fit.           |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCrossBlur {#createCrossBlur}

Create a configured `Cross Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createCrossBlur(radiusX, radiusY, transferMode, repeatEdge);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createCrossBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateCrossBlur(radiusX, radiusY, transferMode, repeatEdge);
```

```java [Java]
var result = BlurSharpenEffects.createCrossBlur(radiusX, radiusY, transferMode, repeatEdge);
```

```python [Python]
result = BlurSharpenEffects.create_cross_blur(radiusX, radiusY, transferMode, repeatEdge)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateCrossBlur(ctx, options.CreateCrossBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_cross_blur(CreateCrossBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_cross_blur(radius_x, radius_y, transfer_mode, repeat_edge);
```

:::

**Parameters** (the fields of `CreateCrossBlurOptions`)

| Name                                                                                                           | Type                | Required | Description                                              |
| -------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------- |
| `radiusX` (TypeScript, WebAssembly, Java, Python) · `RadiusX` (C#, Go) · `radius_x` (Rust, C++)                | `number` \| `null`  |          | Radius X [range 0..500].                                 |
| `radiusY` (TypeScript, WebAssembly, Java, Python) · `RadiusY` (C#, Go) · `radius_y` (Rust, C++)                | `number` \| `null`  |          | Radius Y [range 0..500].                                 |
| `repeatEdge` (TypeScript, WebAssembly, Java, Python) · `RepeatEdge` (C#, Go) · `repeat_edge` (Rust, C++)       | `boolean` \| `null` |          | Repeat Edge Pixels.                                      |
| `transferMode` (TypeScript, WebAssembly, Java, Python) · `TransferMode` (C#, Go) · `transfer_mode` (Rust, C++) | `integer` \| `null` |          | Transfer Mode (0: Blend, 1: Add, 2: Screen, 3: Lighten). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDirectionalBlur {#createDirectionalBlur}

Create a configured `Directional Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createDirectionalBlur(direction, length);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createDirectionalBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateDirectionalBlur(direction, length);
```

```java [Java]
var result = BlurSharpenEffects.createDirectionalBlur(direction, length);
```

```python [Python]
result = BlurSharpenEffects.create_directional_blur(direction, length)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateDirectionalBlur(ctx, options.CreateDirectionalBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_directional_blur(CreateDirectionalBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_directional_blur(direction, length);
```

:::

**Parameters** (the fields of `CreateDirectionalBlurOptions`)

| Name                                                                                  | Type               | Required | Description                  |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------- |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go) | `number` \| `null` |          | Direction.                   |
| `length` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Length` (C#, Go)       | `number` \| `null` |          | Blur Length [range 0..1000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFastBoxBlur {#createFastBoxBlur}

Create a configured `Fast Box Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createFastBoxBlur(radius, iterations, dimensions, repeatEdge);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createFastBoxBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateFastBoxBlur(radius, iterations, dimensions, repeatEdge);
```

```java [Java]
var result = BlurSharpenEffects.createFastBoxBlur(radius, iterations, dimensions, repeatEdge);
```

```python [Python]
result = BlurSharpenEffects.create_fast_box_blur(radius, iterations, dimensions, repeatEdge)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateFastBoxBlur(ctx, options.CreateFastBoxBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_fast_box_blur(CreateFastBoxBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_fast_box_blur(radius, iterations, dimensions, repeat_edge);
```

:::

**Parameters** (the fields of `CreateFastBoxBlurOptions`)

| Name                                                                                                     | Type                | Required | Description                                                               |
| -------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------- |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                  | `integer` \| `null` |          | Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical). |
| `iterations` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Iterations` (C#, Go)                  | `number` \| `null`  |          | Iterations [range 1..50].                                                 |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                          | `number` \| `null`  |          | Blur Radius [range 0..3000].                                              |
| `repeatEdge` (TypeScript, WebAssembly, Java, Python) · `RepeatEdge` (C#, Go) · `repeat_edge` (Rust, C++) | `boolean` \| `null` |          | Repeat Edge Pixels.                                                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFastRadialBlur {#createFastRadialBlur}

Create a configured `Fast Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createFastRadialBlur(center, amount, zoom);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createFastRadialBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateFastRadialBlur(center, amount, zoom);
```

```java [Java]
var result = BlurSharpenEffects.createFastRadialBlur(center, amount, zoom);
```

```python [Python]
result = BlurSharpenEffects.create_fast_radial_blur(center, amount, zoom)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateFastRadialBlur(ctx, options.CreateFastRadialBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_fast_radial_blur(CreateFastRadialBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_fast_radial_blur(center, amount, zoom);
```

:::

**Parameters** (the fields of `CreateFastRadialBlurOptions`)

| Name                                                                            | Type                                                 | Required | Description                                   |
| ------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null`                                   |          | Amount [range 0..100].                        |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                       |
| `zoom` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Zoom` (C#, Go)     | `integer` \| `null`                                  |          | Zoom (0: Standard, 1: Brightest, 2: Darkest). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGaussianBlur {#createGaussianBlur}

Create a configured `Gaussian Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createGaussianBlur(blurriness, dimensions, repeatEdge);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createGaussianBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateGaussianBlur(blurriness, dimensions, repeatEdge);
```

```java [Java]
var result = BlurSharpenEffects.createGaussianBlur(blurriness, dimensions, repeatEdge);
```

```python [Python]
result = BlurSharpenEffects.create_gaussian_blur(blurriness, dimensions, repeatEdge)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateGaussianBlur(ctx, options.CreateGaussianBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_gaussian_blur(CreateGaussianBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_gaussian_blur(blurriness, dimensions, repeat_edge);
```

:::

**Parameters** (the fields of `CreateGaussianBlurOptions`)

| Name                                                                                                     | Type                | Required | Description                                                               |
| -------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------- |
| `blurriness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blurriness` (C#, Go)                  | `number` \| `null`  |          | Blurriness [range 0..30000].                                              |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                  | `integer` \| `null` |          | Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical). |
| `repeatEdge` (TypeScript, WebAssembly, Java, Python) · `RepeatEdge` (C#, Go) · `repeat_edge` (Rust, C++) | `boolean` \| `null` |          | Repeat Edge Pixels.                                                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRadialBlur {#createRadialBlur}

Create a configured `Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createRadialBlur(amount, center, type, antialiasing, randomSeed);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createRadialBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateRadialBlur(amount, center, type, antialiasing, randomSeed);
```

```java [Java]
var result = BlurSharpenEffects.createRadialBlur(amount, center, type, antialiasing, randomSeed);
```

```python [Python]
result = BlurSharpenEffects.create_radial_blur(amount, center, type, antialiasing, randomSeed)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateRadialBlur(ctx, options.CreateRadialBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_radial_blur(CreateRadialBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_radial_blur(amount, center, type, antialiasing, random_seed);
```

:::

**Parameters** (the fields of `CreateRadialBlurOptions`)

| Name                                                                                                     | Type                                                 | Required | Description                                    |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)                          | `number` \| `null`                                   |          | Amount [range 0..1000].                        |
| `antialiasing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Antialiasing` (C#, Go)              | `integer` \| `null`                                  |          | Antialiasing (Best Quality) (0: Low, 1: High). |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                        |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++) | `number` \| `null`                                   |          | Random Seed [range 0..100000].                 |
| `type` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Type` (C#, Go)                              | `integer` \| `null`                                  |          | Type (0: Spin, 1: Zoom).                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSharpen {#createSharpen}

Create a configured `Sharpen` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createSharpen(amount);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createSharpen(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateSharpen(amount);
```

```java [Java]
var result = BlurSharpenEffects.createSharpen(amount);
```

```python [Python]
result = BlurSharpenEffects.create_sharpen(amount)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateSharpen(ctx, options.CreateSharpenOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_sharpen(CreateSharpenOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_sharpen(amount);
```

:::

**Parameters** (the fields of `CreateSharpenOptions`)

| Name                                                                            | Type               | Required | Description                     |
| ------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null` |          | Sharpen Amount [range 0..4000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSmartBlur {#createSmartBlur}

Create a configured `Smart Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createSmartBlur(radius, threshold, mode);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createSmartBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateSmartBlur(radius, threshold, mode);
```

```java [Java]
var result = BlurSharpenEffects.createSmartBlur(radius, threshold, mode);
```

```python [Python]
result = BlurSharpenEffects.create_smart_blur(radius, threshold, mode)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateSmartBlur(ctx, options.CreateSmartBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_smart_blur(CreateSmartBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_smart_blur(radius, threshold, mode);
```

:::

**Parameters** (the fields of `CreateSmartBlurOptions`)

| Name                                                                                  | Type                | Required | Description                                      |
| ------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------ |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)           | `integer` \| `null` |          | Mode (0: Normal, 1: Edge Only, 2: Overlay Edge). |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)       | `number` \| `null`  |          | Radius [range 0..100].                           |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go) | `number` \| `null`  |          | Threshold [range 0..100].                        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createUnsharpMask {#createUnsharpMask}

Create a configured `Unsharp Mask` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createUnsharpMask(amount, radius, threshold);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createUnsharpMask(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateUnsharpMask(amount, radius, threshold);
```

```java [Java]
var result = BlurSharpenEffects.createUnsharpMask(amount, radius, threshold);
```

```python [Python]
result = BlurSharpenEffects.create_unsharp_mask(amount, radius, threshold)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateUnsharpMask(ctx, options.CreateUnsharpMaskOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_unsharp_mask(CreateUnsharpMaskOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_unsharp_mask(amount, radius, threshold);
```

:::

**Parameters** (the fields of `CreateUnsharpMaskOptions`)

| Name                                                                                  | Type               | Required | Description               |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)       | `number` \| `null` |          | Amount [range 0..500].    |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)       | `number` \| `null` |          | Radius [range 0.1..500].  |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go) | `number` \| `null` |          | Threshold [range 0..255]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVariableRadialBlur {#createVariableRadialBlur}

Create a configured `Variable Radial Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createVariableRadialBlur(type, amount, quality, center);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createVariableRadialBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateVariableRadialBlur(type, amount, quality, center);
```

```java [Java]
var result = BlurSharpenEffects.createVariableRadialBlur(type, amount, quality, center);
```

```python [Python]
result = BlurSharpenEffects.create_variable_radial_blur(type, amount, quality, center)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateVariableRadialBlur(ctx, options.CreateVariableRadialBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_variable_radial_blur(CreateVariableRadialBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_variable_radial_blur(type, amount, quality, center);
```

:::

**Parameters** (the fields of `CreateVariableRadialBlurOptions`)

| Name                                                                              | Type                                                 | Required | Description                                                                        |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)   | `number` \| `null`                                   |          | Amount [range -100..100].                                                          |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                                                            |
| `quality` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quality` (C#, Go) | `number` \| `null`                                   |          | Quality [range 1..100].                                                            |
| `type` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Type` (C#, Go)       | `integer` \| `null`                                  |          | Type (0: Straight Zoom, 1: Fading Zoom, 2: Centered, 3: Rotate, 4: Rotate Fading). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVectorBlur {#createVectorBlur}

Create a configured `Vector Blur` Blur & Sharpen effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = BlurSharpenEffects.createVectorBlur(
    type,
    amount,
    angleOffset,
    ridgeSmoothness,
    vectorMap,
    property,
    mapSoftness
);
```

```ts [WebAssembly]
const result = BlurSharpenEffects.createVectorBlur(options);
```

```csharp [C#]
var result = BlurSharpenEffects.CreateVectorBlur(type, amount, angleOffset, ridgeSmoothness, vectorMap, property, mapSoftness);
```

```java [Java]
var result = BlurSharpenEffects.createVectorBlur(type, amount, angleOffset, ridgeSmoothness, vectorMap, property, mapSoftness);
```

```python [Python]
result = BlurSharpenEffects.create_vector_blur(type, amount, angleOffset, ridgeSmoothness, vectorMap, property, mapSoftness)
```

```go [Go]
result, _, err := client.BlurSharpenEffects.CreateVectorBlur(ctx, options.CreateVectorBlurOptions{})
```

```rust [Rust]
let result = BlurSharpenEffects::create_vector_blur(CreateVectorBlurOptions::default())?;
```

```cpp [C++]
auto result = BlurSharpenEffects::create_vector_blur(type, amount, angle_offset, ridge_smoothness, vector_map, property, map_softness);
```

:::

**Parameters** (the fields of `CreateVectorBlurOptions`)

| Name                                                                                                                    | Type                | Required | Description                                                                                        |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)                                         | `number` \| `null`  |          | Amount [range 0..500].                                                                             |
| `angleOffset` (TypeScript, WebAssembly, Java, Python) · `AngleOffset` (C#, Go) · `angle_offset` (Rust, C++)             | `number` \| `null`  |          | Angle Offset.                                                                                      |
| `mapSoftness` (TypeScript, WebAssembly, Java, Python) · `MapSoftness` (C#, Go) · `map_softness` (Rust, C++)             | `number` \| `null`  |          | Map Softness [range 0..100].                                                                       |
| `property` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Property` (C#, Go)                                     | `integer` \| `null` |          | Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation). |
| `ridgeSmoothness` (TypeScript, WebAssembly, Java, Python) · `RidgeSmoothness` (C#, Go) · `ridge_smoothness` (Rust, C++) | `number` \| `null`  |          | Ridge Smoothness [range 0..100].                                                                   |
| `type` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Type` (C#, Go)                                             | `integer` \| `null` |          | Type (0: Natural, 1: Constant Length, 2: Perpendicular, 3: Direction Center, 4: Direction Fading). |
| `vectorMap` (TypeScript, WebAssembly, Java, Python) · `VectorMap` (C#, Go) · `vector_map` (Rust, C++)                   | `integer` \| `null` |          | Vector Map.                                                                                        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
