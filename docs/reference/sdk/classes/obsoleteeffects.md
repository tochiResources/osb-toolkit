---
title: ObsoleteEffects
outline: [2]
---

# ObsoleteEffects

A library class: its methods are called on the class itself.

| Method                                                        | Summary                                                                                                          |
| ------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| [createBasic3D](#createBasic3D)                               | Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.                 |
| [createBasicText](#createBasicText)                           | Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.               |
| [createColorKey](#createColorKey)                             | Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.                |
| [createGaussianBlurLegacy](#createGaussianBlurLegacy)         | Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.   |
| [createLightning](#createLightning)                           | Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.                |
| [createLumaKey](#createLumaKey)                               | Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.                 |
| [createPathText](#createPathText)                             | Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.                |
| [createReduceInterlaceFlicker](#createReduceInterlaceFlicker) | Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults. |
| [createSpillSuppressor](#createSpillSuppressor)               | Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.         |

## createBasic3D {#createBasic3D}

Create a configured `Basic 3D` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createBasic3D(
    swivel,
    tilt,
    distanceToImage,
    specularHighlight,
    previewDrawPreviewWireframe
);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createBasic3D(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreateBasic3D(swivel, tilt, distanceToImage, specularHighlight, previewDrawPreviewWireframe);
```

```java [Java]
var result = ObsoleteEffects.createBasic3D(swivel, tilt, distanceToImage, specularHighlight, previewDrawPreviewWireframe);
```

```python [Python]
result = ObsoleteEffects.create_basic3_d(swivel, tilt, distanceToImage, specularHighlight, previewDrawPreviewWireframe)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreateBasic3D(ctx, options.CreateBasic3DOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_basic3_d(CreateBasic3DOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_basic3_d(swivel, tilt, distance_to_image, specular_highlight, preview_draw_preview_wireframe);
```

:::

**Parameters** (the fields of `CreateBasic3DOptions`)

| Name                                                                                                                                                          | Type                | Required | Description                             |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------- |
| `distanceToImage` (TypeScript, WebAssembly, Java, Python) · `DistanceToImage` (C#, Go) · `distance_to_image` (Rust, C++)                                      | `number` \| `null`  |          | Distance to Image [range -1000..30000]. |
| `previewDrawPreviewWireframe` (TypeScript, WebAssembly, Java, Python) · `PreviewDrawPreviewWireframe` (C#, Go) · `preview_draw_preview_wireframe` (Rust, C++) | `boolean` \| `null` |          | Draw Preview Wireframe.                 |
| `specularHighlight` (TypeScript, WebAssembly, Java, Python) · `SpecularHighlight` (C#, Go) · `specular_highlight` (Rust, C++)                                 | `boolean` \| `null` |          | Specular Highlight.                     |
| `swivel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Swivel` (C#, Go)                                                                               | `number` \| `null`  |          | Swivel.                                 |
| `tilt` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tilt` (C#, Go)                                                                                   | `number` \| `null`  |          | Tilt.                                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBasicText {#createBasicText}

Create a configured `Basic Text` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createBasicText(
    text,
    alignment,
    position,
    fillAndStrokeDisplayOptions,
    fillAndStrokeFillColor,
    fillAndStrokeStrokeColor,
    fillAndStrokeStrokeWidth,
    size,
    tracking,
    lineSpacing,
    compositeOnOriginal
);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createBasicText(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreateBasicText(text, alignment, position, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, size, tracking, lineSpacing, compositeOnOriginal);
```

```java [Java]
var result = ObsoleteEffects.createBasicText(text, alignment, position, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, size, tracking, lineSpacing, compositeOnOriginal);
```

```python [Python]
result = ObsoleteEffects.create_basic_text(text, alignment, position, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, size, tracking, lineSpacing, compositeOnOriginal)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreateBasicText(ctx, options.CreateBasicTextOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_basic_text(CreateBasicTextOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_basic_text(text, alignment, position, fill_and_stroke_display_options, fill_and_stroke_fill_color, fill_and_stroke_stroke_color, fill_and_stroke_stroke_width, size, tracking, line_spacing, composite_on_original);
```

:::

**Parameters** (the fields of `CreateBasicTextOptions`)

| Name                                                                                                                                                           | Type                                                 | Required | Description                                                                               |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `alignment` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alignment` (C#, Go)                                                                          | `integer` \| `null`                                  |          | Alignment (0: Left, 1: Center, 2: Right).                                                 |
| `compositeOnOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOnOriginal` (C#, Go) · `composite_on_original` (Rust, C++)                           | `boolean` \| `null`                                  |          | Composite On Original.                                                                    |
| `fillAndStrokeDisplayOptions` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeDisplayOptions` (C#, Go) · `fill_and_stroke_display_options` (Rust, C++) | `integer` \| `null`                                  |          | Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill). |
| `fillAndStrokeFillColor` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeFillColor` (C#, Go) · `fill_and_stroke_fill_color` (Rust, C++)                | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Fill Color.                                                                               |
| `fillAndStrokeStrokeColor` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeStrokeColor` (C#, Go) · `fill_and_stroke_stroke_color` (Rust, C++)          | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Stroke Color.                                                                             |
| `fillAndStrokeStrokeWidth` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeStrokeWidth` (C#, Go) · `fill_and_stroke_stroke_width` (Rust, C++)          | `number` \| `null`                                   |          | Stroke Width [range 0..50].                                                               |
| `lineSpacing` (TypeScript, WebAssembly, Java, Python) · `LineSpacing` (C#, Go) · `line_spacing` (Rust, C++)                                                    | `number` \| `null`                                   |          | Line Spacing [range 0..1000].                                                             |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                                            | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                                                 |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                                                                    | `number` \| `null`                                   |          | Size [range 0..512].                                                                      |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                                                                    | `string` \| `null`                                   |          | Text.                                                                                     |
| `tracking` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tracking` (C#, Go)                                                                            | `number` \| `null`                                   |          | Tracking [range -100..100].                                                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorKey {#createColorKey}

Create a configured `Color Key` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createColorKey(keyColor, colorTolerance, edgeThin, edgeFeather);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createColorKey(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreateColorKey(keyColor, colorTolerance, edgeThin, edgeFeather);
```

```java [Java]
var result = ObsoleteEffects.createColorKey(keyColor, colorTolerance, edgeThin, edgeFeather);
```

```python [Python]
result = ObsoleteEffects.create_color_key(keyColor, colorTolerance, edgeThin, edgeFeather)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreateColorKey(ctx, options.CreateColorKeyOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_color_key(CreateColorKeyOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_color_key(key_color, color_tolerance, edge_thin, edge_feather);
```

:::

**Parameters** (the fields of `CreateColorKeyOptions`)

| Name                                                                                                                 | Type                                               | Required | Description                     |
| -------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------- |
| `colorTolerance` (TypeScript, WebAssembly, Java, Python) · `ColorTolerance` (C#, Go) · `color_tolerance` (Rust, C++) | `number` \| `null`                                 |          | Color Tolerance [range 0..255]. |
| `edgeFeather` (TypeScript, WebAssembly, Java, Python) · `EdgeFeather` (C#, Go) · `edge_feather` (Rust, C++)          | `number` \| `null`                                 |          | Edge Feather [range 0..100].    |
| `edgeThin` (TypeScript, WebAssembly, Java, Python) · `EdgeThin` (C#, Go) · `edge_thin` (Rust, C++)                   | `number` \| `null`                                 |          | Edge Thin [range -5..5].        |
| `keyColor` (TypeScript, WebAssembly, Java, Python) · `KeyColor` (C#, Go) · `key_color` (Rust, C++)                   | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Key Color.                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGaussianBlurLegacy {#createGaussianBlurLegacy}

Create a configured `Gaussian Blur (Legacy)` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createGaussianBlurLegacy(blurriness, blurDimensions);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createGaussianBlurLegacy(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreateGaussianBlurLegacy(blurriness, blurDimensions);
```

```java [Java]
var result = ObsoleteEffects.createGaussianBlurLegacy(blurriness, blurDimensions);
```

```python [Python]
result = ObsoleteEffects.create_gaussian_blur_legacy(blurriness, blurDimensions)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreateGaussianBlurLegacy(ctx, options.CreateGaussianBlurLegacyOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_gaussian_blur_legacy(CreateGaussianBlurLegacyOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_gaussian_blur_legacy(blurriness, blur_dimensions);
```

:::

**Parameters** (the fields of `CreateGaussianBlurLegacyOptions`)

| Name                                                                                                                 | Type                | Required | Description                                                               |
| -------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------- |
| `blurDimensions` (TypeScript, WebAssembly, Java, Python) · `BlurDimensions` (C#, Go) · `blur_dimensions` (Rust, C++) | `integer` \| `null` |          | Blur Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical). |
| `blurriness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blurriness` (C#, Go)                              | `number` \| `null`  |          | Blurriness [range 0..1000].                                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLightning {#createLightning}

Create a configured `Lightning` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createLightning(
    startPoint,
    endPoint,
    segments,
    amplitude,
    detailLevel,
    detailAmplitude,
    branching,
    rebranching,
    branchAngle,
    branchSegLength,
    branchSegments,
    branchWidth,
    speed,
    stability,
    fixedEndpoint,
    width,
    widthVariation,
    coreWidth,
    outsideColor,
    insideColor,
    pullForce,
    pullDirection,
    randomSeed,
    blendingMode,
    rerunAtEachFrame
);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createLightning(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreateLightning(startPoint, endPoint, segments, amplitude, detailLevel, detailAmplitude, branching, rebranching, branchAngle, branchSegLength, branchSegments, branchWidth, speed, stability, fixedEndpoint, width, widthVariation, coreWidth, outsideColor, insideColor, pullForce, pullDirection, randomSeed, blendingMode, rerunAtEachFrame);
```

```java [Java]
var result = ObsoleteEffects.createLightning(startPoint, endPoint, segments, amplitude, detailLevel, detailAmplitude, branching, rebranching, branchAngle, branchSegLength, branchSegments, branchWidth, speed, stability, fixedEndpoint, width, widthVariation, coreWidth, outsideColor, insideColor, pullForce, pullDirection, randomSeed, blendingMode, rerunAtEachFrame);
```

```python [Python]
result = ObsoleteEffects.create_lightning(startPoint, endPoint, segments, amplitude, detailLevel, detailAmplitude, branching, rebranching, branchAngle, branchSegLength, branchSegments, branchWidth, speed, stability, fixedEndpoint, width, widthVariation, coreWidth, outsideColor, insideColor, pullForce, pullDirection, randomSeed, blendingMode, rerunAtEachFrame)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreateLightning(ctx, options.CreateLightningOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_lightning(CreateLightningOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_lightning(start_point, end_point, segments, amplitude, detail_level, detail_amplitude, branching, rebranching, branch_angle, branch_seg_length, branch_segments, branch_width, speed, stability, fixed_endpoint, width, width_variation, core_width, outside_color, inside_color, pull_force, pull_direction, random_seed, blending_mode, rerun_at_each_frame);
```

:::

**Parameters** (the fields of `CreateLightningOptions`)

| Name                                                                                                                         | Type                                                 | Required | Description                                   |
| ---------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------- |
| `amplitude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amplitude` (C#, Go)                                        | `number` \| `null`                                   |          | Amplitude [range 0..1000].                    |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)               | `integer` \| `null`                                  |          | Blending Mode (0: Normal, 1: Add, 2: Screen). |
| `branchAngle` (TypeScript, WebAssembly, Java, Python) · `BranchAngle` (C#, Go) · `branch_angle` (Rust, C++)                  | `number` \| `null`                                   |          | Branch Angle.                                 |
| `branchSegLength` (TypeScript, WebAssembly, Java, Python) · `BranchSegLength` (C#, Go) · `branch_seg_length` (Rust, C++)     | `number` \| `null`                                   |          | Branch Seg. Length [range 0..2].              |
| `branchSegments` (TypeScript, WebAssembly, Java, Python) · `BranchSegments` (C#, Go) · `branch_segments` (Rust, C++)         | `number` \| `null`                                   |          | Branch Segments [range 1..32].                |
| `branchWidth` (TypeScript, WebAssembly, Java, Python) · `BranchWidth` (C#, Go) · `branch_width` (Rust, C++)                  | `number` \| `null`                                   |          | Branch Width [range 0..1].                    |
| `branching` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Branching` (C#, Go)                                        | `number` \| `null`                                   |          | Branching [range 0..1].                       |
| `coreWidth` (TypeScript, WebAssembly, Java, Python) · `CoreWidth` (C#, Go) · `core_width` (Rust, C++)                        | `number` \| `null`                                   |          | Core Width [range 0..1].                      |
| `detailAmplitude` (TypeScript, WebAssembly, Java, Python) · `DetailAmplitude` (C#, Go) · `detail_amplitude` (Rust, C++)      | `number` \| `null`                                   |          | Detail Amplitude [range 0..1].                |
| `detailLevel` (TypeScript, WebAssembly, Java, Python) · `DetailLevel` (C#, Go) · `detail_level` (Rust, C++)                  | `number` \| `null`                                   |          | Detail Level [range 0..6].                    |
| `endPoint` (TypeScript, WebAssembly, Java, Python) · `EndPoint` (C#, Go) · `end_point` (Rust, C++)                           | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | End Point.                                    |
| `fixedEndpoint` (TypeScript, WebAssembly, Java, Python) · `FixedEndpoint` (C#, Go) · `fixed_endpoint` (Rust, C++)            | `boolean` \| `null`                                  |          | Fixed Endpoint.                               |
| `insideColor` (TypeScript, WebAssembly, Java, Python) · `InsideColor` (C#, Go) · `inside_color` (Rust, C++)                  | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Inside Color.                                 |
| `outsideColor` (TypeScript, WebAssembly, Java, Python) · `OutsideColor` (C#, Go) · `outside_color` (Rust, C++)               | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Outside Color.                                |
| `pullDirection` (TypeScript, WebAssembly, Java, Python) · `PullDirection` (C#, Go) · `pull_direction` (Rust, C++)            | `number` \| `null`                                   |          | Pull Direction.                               |
| `pullForce` (TypeScript, WebAssembly, Java, Python) · `PullForce` (C#, Go) · `pull_force` (Rust, C++)                        | `number` \| `null`                                   |          | Pull Force [range -100..100].                 |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                     | `number` \| `null`                                   |          | Random Seed [range 0..10000].                 |
| `rebranching` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rebranching` (C#, Go)                                    | `number` \| `null`                                   |          | Rebranching [range 0..1].                     |
| `rerunAtEachFrame` (TypeScript, WebAssembly, Java, Python) · `RerunAtEachFrame` (C#, Go) · `rerun_at_each_frame` (Rust, C++) | `boolean` \| `null`                                  |          | Rerun At Each Frame.                          |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                                          | `number` \| `null`                                   |          | Segments [range 1..64].                       |
| `speed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Speed` (C#, Go)                                                | `number` \| `null`                                   |          | Speed [range -100..100].                      |
| `stability` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stability` (C#, Go)                                        | `number` \| `null`                                   |          | Stability [range 0..1].                       |
| `startPoint` (TypeScript, WebAssembly, Java, Python) · `StartPoint` (C#, Go) · `start_point` (Rust, C++)                     | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Start Point.                                  |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                | `number` \| `null`                                   |          | Width [range 0..100].                         |
| `widthVariation` (TypeScript, WebAssembly, Java, Python) · `WidthVariation` (C#, Go) · `width_variation` (Rust, C++)         | `number` \| `null`                                   |          | Width Variation [range 0..1].                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLumaKey {#createLumaKey}

Create a configured `Luma Key` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createLumaKey(keyType, threshold, tolerance, edgeThin, edgeFeather);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createLumaKey(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreateLumaKey(keyType, threshold, tolerance, edgeThin, edgeFeather);
```

```java [Java]
var result = ObsoleteEffects.createLumaKey(keyType, threshold, tolerance, edgeThin, edgeFeather);
```

```python [Python]
result = ObsoleteEffects.create_luma_key(keyType, threshold, tolerance, edgeThin, edgeFeather)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreateLumaKey(ctx, options.CreateLumaKeyOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_luma_key(CreateLumaKeyOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_luma_key(key_type, threshold, tolerance, edge_thin, edge_feather);
```

:::

**Parameters** (the fields of `CreateLumaKeyOptions`)

| Name                                                                                                        | Type                | Required | Description                                                                                   |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------------------------------------- |
| `edgeFeather` (TypeScript, WebAssembly, Java, Python) · `EdgeFeather` (C#, Go) · `edge_feather` (Rust, C++) | `number` \| `null`  |          | Edge Feather [range 0..100].                                                                  |
| `edgeThin` (TypeScript, WebAssembly, Java, Python) · `EdgeThin` (C#, Go) · `edge_thin` (Rust, C++)          | `number` \| `null`  |          | Edge Thin [range -5..5].                                                                      |
| `keyType` (TypeScript, WebAssembly, Java, Python) · `KeyType` (C#, Go) · `key_type` (Rust, C++)             | `integer` \| `null` |          | Key Type (0: Key Out Brighter, 1: Key Out Darker, 2: Key Out Similar, 3: Key Out Dissimilar). |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                       | `number` \| `null`  |          | Threshold [range 0..255].                                                                     |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                       | `number` \| `null`  |          | Tolerance [range 0..255].                                                                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPathText {#createPathText}

Create a configured `Path Text` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createPathText(
    text,
    pathOptionsShapeType,
    pathOptionsControlPointsTangent1,
    pathOptionsControlPointsVertex1,
    pathOptionsControlPointsTangent2,
    pathOptionsControlPointsVertex2,
    pathOptionsCustomPath,
    pathOptionsReversePath,
    fillAndStrokeDisplayOptions,
    fillAndStrokeFillColor,
    fillAndStrokeStrokeColor,
    fillAndStrokeStrokeWidth,
    characterSize,
    characterTracking,
    characterKerning,
    characterOrientationCharacterRotation,
    characterOrientationCharacterShear,
    characterHorizontalShear,
    characterHorizontalScale,
    characterVerticalScale,
    paragraphAlignment,
    paragraphLeftMargin,
    paragraphRightMargin,
    paragraphLineSpacing,
    paragraphBaselineShift,
    advancedVisibleCharacters,
    advancedFadeTime,
    advancedJitterSettingsBaselineJitterMax,
    advancedJitterSettingsKerningJitterMax,
    advancedJitterSettingsRotationJitterMax,
    advancedJitterSettingsScaleJitterMax,
    compositeOnOriginal
);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createPathText(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreatePathText(text, pathOptionsShapeType, pathOptionsControlPointsTangent1, pathOptionsControlPointsVertex1, pathOptionsControlPointsTangent2, pathOptionsControlPointsVertex2, pathOptionsCustomPath, pathOptionsReversePath, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, characterSize, characterTracking, characterKerning, characterOrientationCharacterRotation, characterOrientationCharacterShear, characterHorizontalShear, characterHorizontalScale, characterVerticalScale, paragraphAlignment, paragraphLeftMargin, paragraphRightMargin, paragraphLineSpacing, paragraphBaselineShift, advancedVisibleCharacters, advancedFadeTime, advancedJitterSettingsBaselineJitterMax, advancedJitterSettingsKerningJitterMax, advancedJitterSettingsRotationJitterMax, advancedJitterSettingsScaleJitterMax, compositeOnOriginal);
```

```java [Java]
var result = ObsoleteEffects.createPathText(text, pathOptionsShapeType, pathOptionsControlPointsTangent1, pathOptionsControlPointsVertex1, pathOptionsControlPointsTangent2, pathOptionsControlPointsVertex2, pathOptionsCustomPath, pathOptionsReversePath, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, characterSize, characterTracking, characterKerning, characterOrientationCharacterRotation, characterOrientationCharacterShear, characterHorizontalShear, characterHorizontalScale, characterVerticalScale, paragraphAlignment, paragraphLeftMargin, paragraphRightMargin, paragraphLineSpacing, paragraphBaselineShift, advancedVisibleCharacters, advancedFadeTime, advancedJitterSettingsBaselineJitterMax, advancedJitterSettingsKerningJitterMax, advancedJitterSettingsRotationJitterMax, advancedJitterSettingsScaleJitterMax, compositeOnOriginal);
```

```python [Python]
result = ObsoleteEffects.create_path_text(text, pathOptionsShapeType, pathOptionsControlPointsTangent1, pathOptionsControlPointsVertex1, pathOptionsControlPointsTangent2, pathOptionsControlPointsVertex2, pathOptionsCustomPath, pathOptionsReversePath, fillAndStrokeDisplayOptions, fillAndStrokeFillColor, fillAndStrokeStrokeColor, fillAndStrokeStrokeWidth, characterSize, characterTracking, characterKerning, characterOrientationCharacterRotation, characterOrientationCharacterShear, characterHorizontalShear, characterHorizontalScale, characterVerticalScale, paragraphAlignment, paragraphLeftMargin, paragraphRightMargin, paragraphLineSpacing, paragraphBaselineShift, advancedVisibleCharacters, advancedFadeTime, advancedJitterSettingsBaselineJitterMax, advancedJitterSettingsKerningJitterMax, advancedJitterSettingsRotationJitterMax, advancedJitterSettingsScaleJitterMax, compositeOnOriginal)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreatePathText(ctx, options.CreatePathTextOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_path_text(CreatePathTextOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_path_text(text, path_options_shape_type, path_options_control_points_tangent1, path_options_control_points_vertex1, path_options_control_points_tangent2, path_options_control_points_vertex2, path_options_custom_path, path_options_reverse_path, fill_and_stroke_display_options, fill_and_stroke_fill_color, fill_and_stroke_stroke_color, fill_and_stroke_stroke_width, character_size, character_tracking, character_kerning, character_orientation_character_rotation, character_orientation_character_shear, character_horizontal_shear, character_horizontal_scale, character_vertical_scale, paragraph_alignment, paragraph_left_margin, paragraph_right_margin, paragraph_line_spacing, paragraph_baseline_shift, advanced_visible_characters, advanced_fade_time, advanced_jitter_settings_baseline_jitter_max, advanced_jitter_settings_kerning_jitter_max, advanced_jitter_settings_rotation_jitter_max, advanced_jitter_settings_scale_jitter_max, composite_on_original);
```

:::

**Parameters** (the fields of `CreatePathTextOptions`)

| Name                                                                                                                                                                                                | Type                                                 | Required | Description                                                                       |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------------- |
| `advancedFadeTime` (TypeScript, WebAssembly, Java, Python) · `AdvancedFadeTime` (C#, Go) · `advanced_fade_time` (Rust, C++)                                                                         | `number` \| `null`                                   |          | Fade Time [range 0..100].                                                         |
| `advancedJitterSettingsBaselineJitterMax` (TypeScript, WebAssembly, Java, Python) · `AdvancedJitterSettingsBaselineJitterMax` (C#, Go) · `advanced_jitter_settings_baseline_jitter_max` (Rust, C++) | `number` \| `null`                                   |          | Baseline Jitter Max [range 0..1000].                                              |
| `advancedJitterSettingsKerningJitterMax` (TypeScript, WebAssembly, Java, Python) · `AdvancedJitterSettingsKerningJitterMax` (C#, Go) · `advanced_jitter_settings_kerning_jitter_max` (Rust, C++)    | `number` \| `null`                                   |          | Kerning Jitter Max [range 0..1000].                                               |
| `advancedJitterSettingsRotationJitterMax` (TypeScript, WebAssembly, Java, Python) · `AdvancedJitterSettingsRotationJitterMax` (C#, Go) · `advanced_jitter_settings_rotation_jitter_max` (Rust, C++) | `number` \| `null`                                   |          | Rotation Jitter Max [range 0..360].                                               |
| `advancedJitterSettingsScaleJitterMax` (TypeScript, WebAssembly, Java, Python) · `AdvancedJitterSettingsScaleJitterMax` (C#, Go) · `advanced_jitter_settings_scale_jitter_max` (Rust, C++)          | `number` \| `null`                                   |          | Scale Jitter Max [range 0..1000].                                                 |
| `advancedVisibleCharacters` (TypeScript, WebAssembly, Java, Python) · `AdvancedVisibleCharacters` (C#, Go) · `advanced_visible_characters` (Rust, C++)                                              | `number` \| `null`                                   |          | Visible Characters [range 0..1024].                                               |
| `characterHorizontalScale` (TypeScript, WebAssembly, Java, Python) · `CharacterHorizontalScale` (C#, Go) · `character_horizontal_scale` (Rust, C++)                                                 | `number` \| `null`                                   |          | Horizontal Scale [range 1..1000].                                                 |
| `characterHorizontalShear` (TypeScript, WebAssembly, Java, Python) · `CharacterHorizontalShear` (C#, Go) · `character_horizontal_shear` (Rust, C++)                                                 | `number` \| `null`                                   |          | Horizontal Shear [range -70..70].                                                 |
| `characterKerning` (TypeScript, WebAssembly, Java, Python) · `CharacterKerning` (C#, Go) · `character_kerning` (Rust, C++)                                                                          | `string` \| `null`                                   |          | Kerning.                                                                          |
| `characterOrientationCharacterRotation` (TypeScript, WebAssembly, Java, Python) · `CharacterOrientationCharacterRotation` (C#, Go) · `character_orientation_character_rotation` (Rust, C++)         | `number` \| `null`                                   |          | Character Rotation.                                                               |
| `characterOrientationCharacterShear` (TypeScript, WebAssembly, Java, Python) · `CharacterOrientationCharacterShear` (C#, Go) · `character_orientation_character_shear` (Rust, C++)                  | `number` \| `null`                                   |          | Character Shear [range -70..70].                                                  |
| `characterSize` (TypeScript, WebAssembly, Java, Python) · `CharacterSize` (C#, Go) · `character_size` (Rust, C++)                                                                                   | `number` \| `null`                                   |          | Size [range 0..512].                                                              |
| `characterTracking` (TypeScript, WebAssembly, Java, Python) · `CharacterTracking` (C#, Go) · `character_tracking` (Rust, C++)                                                                       | `number` \| `null`                                   |          | Tracking [range -100..100].                                                       |
| `characterVerticalScale` (TypeScript, WebAssembly, Java, Python) · `CharacterVerticalScale` (C#, Go) · `character_vertical_scale` (Rust, C++)                                                       | `number` \| `null`                                   |          | Vertical Scale [range 1..1000].                                                   |
| `compositeOnOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOnOriginal` (C#, Go) · `composite_on_original` (Rust, C++)                                                                | `boolean` \| `null`                                  |          | Composite On Original.                                                            |
| `fillAndStrokeDisplayOptions` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeDisplayOptions` (C#, Go) · `fill_and_stroke_display_options` (Rust, C++)                                      | `integer` \| `null`                                  |          | Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill). |
| `fillAndStrokeFillColor` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeFillColor` (C#, Go) · `fill_and_stroke_fill_color` (Rust, C++)                                                     | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Fill Color.                                                                       |
| `fillAndStrokeStrokeColor` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeStrokeColor` (C#, Go) · `fill_and_stroke_stroke_color` (Rust, C++)                                               | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Stroke Color.                                                                     |
| `fillAndStrokeStrokeWidth` (TypeScript, WebAssembly, Java, Python) · `FillAndStrokeStrokeWidth` (C#, Go) · `fill_and_stroke_stroke_width` (Rust, C++)                                               | `number` \| `null`                                   |          | Stroke Width [range 0..50].                                                       |
| `paragraphAlignment` (TypeScript, WebAssembly, Java, Python) · `ParagraphAlignment` (C#, Go) · `paragraph_alignment` (Rust, C++)                                                                    | `integer` \| `null`                                  |          | Alignment (0: Left, 1: Right, 2: Center, 3: Force).                               |
| `paragraphBaselineShift` (TypeScript, WebAssembly, Java, Python) · `ParagraphBaselineShift` (C#, Go) · `paragraph_baseline_shift` (Rust, C++)                                                       | `number` \| `null`                                   |          | Baseline Shift [range -1000..1000].                                               |
| `paragraphLeftMargin` (TypeScript, WebAssembly, Java, Python) · `ParagraphLeftMargin` (C#, Go) · `paragraph_left_margin` (Rust, C++)                                                                | `number` \| `null`                                   |          | Left Margin [range -10000..10000].                                                |
| `paragraphLineSpacing` (TypeScript, WebAssembly, Java, Python) · `ParagraphLineSpacing` (C#, Go) · `paragraph_line_spacing` (Rust, C++)                                                             | `number` \| `null`                                   |          | Line Spacing [range -1000..1000].                                                 |
| `paragraphRightMargin` (TypeScript, WebAssembly, Java, Python) · `ParagraphRightMargin` (C#, Go) · `paragraph_right_margin` (Rust, C++)                                                             | `number` \| `null`                                   |          | Right Margin [range -10000..10000].                                               |
| `pathOptionsControlPointsTangent1` (TypeScript, WebAssembly, Java, Python) · `PathOptionsControlPointsTangent1` (C#, Go) · `path_options_control_points_tangent1` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Tangent 1/Circle Point.                                                           |
| `pathOptionsControlPointsTangent2` (TypeScript, WebAssembly, Java, Python) · `PathOptionsControlPointsTangent2` (C#, Go) · `path_options_control_points_tangent2` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Tangent 2.                                                                        |
| `pathOptionsControlPointsVertex1` (TypeScript, WebAssembly, Java, Python) · `PathOptionsControlPointsVertex1` (C#, Go) · `path_options_control_points_vertex1` (Rust, C++)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Vertex 1/Circle Center.                                                           |
| `pathOptionsControlPointsVertex2` (TypeScript, WebAssembly, Java, Python) · `PathOptionsControlPointsVertex2` (C#, Go) · `path_options_control_points_vertex2` (Rust, C++)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Vertex 2/Line Right.                                                              |
| `pathOptionsCustomPath` (TypeScript, WebAssembly, Java, Python) · `PathOptionsCustomPath` (C#, Go) · `path_options_custom_path` (Rust, C++)                                                         | `number` \| `null`                                   |          | Custom Path [range 0..32].                                                        |
| `pathOptionsReversePath` (TypeScript, WebAssembly, Java, Python) · `PathOptionsReversePath` (C#, Go) · `path_options_reverse_path` (Rust, C++)                                                      | `boolean` \| `null`                                  |          | Reverse Path.                                                                     |
| `pathOptionsShapeType` (TypeScript, WebAssembly, Java, Python) · `PathOptionsShapeType` (C#, Go) · `path_options_shape_type` (Rust, C++)                                                            | `integer` \| `null`                                  |          | Shape Type (0: Bezier, 1: Circle, 2: Loop, 3: Line).                              |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                                                                                                         | `string` \| `null`                                   |          | Text.                                                                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createReduceInterlaceFlicker {#createReduceInterlaceFlicker}

Create a configured `Reduce Interlace Flicker` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createReduceInterlaceFlicker(softness);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createReduceInterlaceFlicker(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreateReduceInterlaceFlicker(softness);
```

```java [Java]
var result = ObsoleteEffects.createReduceInterlaceFlicker(softness);
```

```python [Python]
result = ObsoleteEffects.create_reduce_interlace_flicker(softness)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreateReduceInterlaceFlicker(ctx, options.CreateReduceInterlaceFlickerOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_reduce_interlace_flicker(CreateReduceInterlaceFlickerOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_reduce_interlace_flicker(softness);
```

:::

**Parameters** (the fields of `CreateReduceInterlaceFlickerOptions`)

| Name                                                                                | Type               | Required | Description              |
| ----------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------ |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go) | `number` \| `null` |          | Softness [range 0..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSpillSuppressor {#createSpillSuppressor}

Create a configured `Spill Suppressor` Obsolete effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ObsoleteEffects.createSpillSuppressor(colorToSuppress, colorAccuracy, suppression);
```

```ts [WebAssembly]
const result = ObsoleteEffects.createSpillSuppressor(options);
```

```csharp [C#]
var result = ObsoleteEffects.CreateSpillSuppressor(colorToSuppress, colorAccuracy, suppression);
```

```java [Java]
var result = ObsoleteEffects.createSpillSuppressor(colorToSuppress, colorAccuracy, suppression);
```

```python [Python]
result = ObsoleteEffects.create_spill_suppressor(colorToSuppress, colorAccuracy, suppression)
```

```go [Go]
result, _, err := client.ObsoleteEffects.CreateSpillSuppressor(ctx, options.CreateSpillSuppressorOptions{})
```

```rust [Rust]
let result = ObsoleteEffects::create_spill_suppressor(CreateSpillSuppressorOptions::default())?;
```

```cpp [C++]
auto result = ObsoleteEffects::create_spill_suppressor(color_to_suppress, color_accuracy, suppression);
```

:::

**Parameters** (the fields of `CreateSpillSuppressorOptions`)

| Name                                                                                                                     | Type                                               | Required | Description                            |
| ------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------- | -------- | -------------------------------------- |
| `colorAccuracy` (TypeScript, WebAssembly, Java, Python) · `ColorAccuracy` (C#, Go) · `color_accuracy` (Rust, C++)        | `integer` \| `null`                                |          | Color Accuracy (0: Faster, 1: Better). |
| `colorToSuppress` (TypeScript, WebAssembly, Java, Python) · `ColorToSuppress` (C#, Go) · `color_to_suppress` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color To Suppress.                     |
| `suppression` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Suppression` (C#, Go)                                | `number` \| `null`                                 |          | Suppression [range 0..200].            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
