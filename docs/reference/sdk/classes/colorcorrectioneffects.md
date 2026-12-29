---
title: ColorCorrectionEffects
outline: [2]
---

# ColorCorrectionEffects

A library class: its methods are called on the class itself.

| Method                                                            | Summary                                                                                                                      |
| ----------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| [createAutoColor](#createAutoColor)                               | Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.                   |
| [createAutoContrast](#createAutoContrast)                         | Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.                |
| [createAutoLevels](#createAutoLevels)                             | Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.                  |
| [createBlackWhite](#createBlackWhite)                             | Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.                |
| [createBrightnessContrast](#createBrightnessContrast)             | Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.        |
| [createBroadcastColors](#createBroadcastColors)                   | Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.             |
| [createChangeColor](#createChangeColor)                           | Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.                 |
| [createChangeToColor](#createChangeToColor)                       | Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.              |
| [createChannelMixer](#createChannelMixer)                         | Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.                |
| [createChannelOffset](#createChannelOffset)                       | Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.               |
| [createColorama](#createColorama)                                 | Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.                     |
| [createColorBalance](#createColorBalance)                         | Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.                |
| [createColorBalanceHLS](#createColorBalanceHLS)                   | Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.          |
| [createColorGrading](#createColorGrading)                         | Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.                |
| [createColorLink](#createColorLink)                               | Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.                   |
| [createColorNeutralizer](#createColorNeutralizer)                 | Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.            |
| [createColorStabilizer](#createColorStabilizer)                   | Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.             |
| [createConvolutionKernel](#createConvolutionKernel)               | Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.           |
| [createCurves](#createCurves)                                     | Create a configured `Curves` Color Correction effect model with EffectCraft's parameters and defaults.                       |
| [createEqualize](#createEqualize)                                 | Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.                     |
| [createExposure](#createExposure)                                 | Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.                     |
| [createGammaPedestalGain](#createGammaPedestalGain)               | Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.          |
| [createHueSaturation](#createHueSaturation)                       | Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.               |
| [createLeaveColor](#createLeaveColor)                             | Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.                  |
| [createLevels](#createLevels)                                     | Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.                       |
| [createLevelsIndividualControls](#createLevelsIndividualControls) | Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults. |
| [createMultiToneTint](#createMultiToneTint)                       | Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.              |
| [createOCIOCDLTransform](#createOCIOCDLTransform)                 | Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.           |
| [createOCIOColorSpaceTransform](#createOCIOColorSpaceTransform)   | Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.   |
| [createOCIODisplayTransform](#createOCIODisplayTransform)         | Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.       |
| [createOCIOFileTransform](#createOCIOFileTransform)               | Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.          |
| [createOCIOLookTransform](#createOCIOLookTransform)               | Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.          |
| [createPhotoFilter](#createPhotoFilter)                           | Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.                 |
| [createPSArbitraryMap](#createPSArbitraryMap)                     | Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.             |
| [createSelectiveColor](#createSelectiveColor)                     | Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.              |
| [createShadowHighlight](#createShadowHighlight)                   | Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.             |
| [createTint](#createTint)                                         | Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.                         |
| [createTritone](#createTritone)                                   | Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.                      |
| [createVibrance](#createVibrance)                                 | Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.                     |
| [createVideoLimiter](#createVideoLimiter)                         | Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.                |

## createAutoColor {#createAutoColor}

Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createAutoColor(
    temporalSmoothing,
    sceneDetect,
    blackClip,
    whiteClip,
    snapNeutralMidtones,
    blend
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createAutoColor(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateAutoColor(temporalSmoothing, sceneDetect, blackClip, whiteClip, snapNeutralMidtones, blend);
```

```java [Java]
var result = ColorCorrectionEffects.createAutoColor(temporalSmoothing, sceneDetect, blackClip, whiteClip, snapNeutralMidtones, blend);
```

```python [Python]
result = ColorCorrectionEffects.create_auto_color(temporalSmoothing, sceneDetect, blackClip, whiteClip, snapNeutralMidtones, blend)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateAutoColor(ctx, options.CreateAutoColorOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_auto_color(CreateAutoColorOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_auto_color(temporal_smoothing, scene_detect, black_clip, white_clip, snap_neutral_midtones, blend);
```

:::

**Parameters** (the fields of `CreateAutoColorOptions`)

| Name                                                                                                                                 | Type                | Required | Description                                |
| ------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ------------------------------------------ |
| `blackClip` (TypeScript, WebAssembly, Java, Python) · `BlackClip` (C#, Go) · `black_clip` (Rust, C++)                                | `number` \| `null`  |          | Black Clip [range 0..49].                  |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                        | `number` \| `null`  |          | Blend With Original [range 0..100].        |
| `sceneDetect` (TypeScript, WebAssembly, Java, Python) · `SceneDetect` (C#, Go) · `scene_detect` (Rust, C++)                          | `boolean` \| `null` |          | Scene Detect.                              |
| `snapNeutralMidtones` (TypeScript, WebAssembly, Java, Python) · `SnapNeutralMidtones` (C#, Go) · `snap_neutral_midtones` (Rust, C++) | `boolean` \| `null` |          | Snap Neutral Midtones.                     |
| `temporalSmoothing` (TypeScript, WebAssembly, Java, Python) · `TemporalSmoothing` (C#, Go) · `temporal_smoothing` (Rust, C++)        | `number` \| `null`  |          | Temporal Smoothing (seconds) [range 0..4]. |
| `whiteClip` (TypeScript, WebAssembly, Java, Python) · `WhiteClip` (C#, Go) · `white_clip` (Rust, C++)                                | `number` \| `null`  |          | White Clip [range 0..49].                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createAutoContrast {#createAutoContrast}

Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createAutoContrast(
    temporalSmoothing,
    sceneDetect,
    blackClip,
    whiteClip,
    blend
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createAutoContrast(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateAutoContrast(temporalSmoothing, sceneDetect, blackClip, whiteClip, blend);
```

```java [Java]
var result = ColorCorrectionEffects.createAutoContrast(temporalSmoothing, sceneDetect, blackClip, whiteClip, blend);
```

```python [Python]
result = ColorCorrectionEffects.create_auto_contrast(temporalSmoothing, sceneDetect, blackClip, whiteClip, blend)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateAutoContrast(ctx, options.CreateAutoContrastOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_auto_contrast(CreateAutoContrastOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_auto_contrast(temporal_smoothing, scene_detect, black_clip, white_clip, blend);
```

:::

**Parameters** (the fields of `CreateAutoContrastOptions`)

| Name                                                                                                                          | Type                | Required | Description                                |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `blackClip` (TypeScript, WebAssembly, Java, Python) · `BlackClip` (C#, Go) · `black_clip` (Rust, C++)                         | `number` \| `null`  |          | Black Clip [range 0..49].                  |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                 | `number` \| `null`  |          | Blend With Original [range 0..100].        |
| `sceneDetect` (TypeScript, WebAssembly, Java, Python) · `SceneDetect` (C#, Go) · `scene_detect` (Rust, C++)                   | `boolean` \| `null` |          | Scene Detect.                              |
| `temporalSmoothing` (TypeScript, WebAssembly, Java, Python) · `TemporalSmoothing` (C#, Go) · `temporal_smoothing` (Rust, C++) | `number` \| `null`  |          | Temporal Smoothing (seconds) [range 0..4]. |
| `whiteClip` (TypeScript, WebAssembly, Java, Python) · `WhiteClip` (C#, Go) · `white_clip` (Rust, C++)                         | `number` \| `null`  |          | White Clip [range 0..49].                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createAutoLevels {#createAutoLevels}

Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createAutoLevels(
    temporalSmoothing,
    sceneDetect,
    blackClip,
    whiteClip,
    blend
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createAutoLevels(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateAutoLevels(temporalSmoothing, sceneDetect, blackClip, whiteClip, blend);
```

```java [Java]
var result = ColorCorrectionEffects.createAutoLevels(temporalSmoothing, sceneDetect, blackClip, whiteClip, blend);
```

```python [Python]
result = ColorCorrectionEffects.create_auto_levels(temporalSmoothing, sceneDetect, blackClip, whiteClip, blend)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateAutoLevels(ctx, options.CreateAutoLevelsOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_auto_levels(CreateAutoLevelsOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_auto_levels(temporal_smoothing, scene_detect, black_clip, white_clip, blend);
```

:::

**Parameters** (the fields of `CreateAutoLevelsOptions`)

| Name                                                                                                                          | Type                | Required | Description                                |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `blackClip` (TypeScript, WebAssembly, Java, Python) · `BlackClip` (C#, Go) · `black_clip` (Rust, C++)                         | `number` \| `null`  |          | Black Clip [range 0..49].                  |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                 | `number` \| `null`  |          | Blend With Original [range 0..100].        |
| `sceneDetect` (TypeScript, WebAssembly, Java, Python) · `SceneDetect` (C#, Go) · `scene_detect` (Rust, C++)                   | `boolean` \| `null` |          | Scene Detect.                              |
| `temporalSmoothing` (TypeScript, WebAssembly, Java, Python) · `TemporalSmoothing` (C#, Go) · `temporal_smoothing` (Rust, C++) | `number` \| `null`  |          | Temporal Smoothing (seconds) [range 0..4]. |
| `whiteClip` (TypeScript, WebAssembly, Java, Python) · `WhiteClip` (C#, Go) · `white_clip` (Rust, C++)                         | `number` \| `null`  |          | White Clip [range 0..49].                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBlackWhite {#createBlackWhite}

Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createBlackWhite(
    reds,
    yellows,
    greens,
    cyans,
    blues,
    magentas,
    tint,
    tintColor
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createBlackWhite(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateBlackWhite(reds, yellows, greens, cyans, blues, magentas, tint, tintColor);
```

```java [Java]
var result = ColorCorrectionEffects.createBlackWhite(reds, yellows, greens, cyans, blues, magentas, tint, tintColor);
```

```python [Python]
result = ColorCorrectionEffects.create_black_white(reds, yellows, greens, cyans, blues, magentas, tint, tintColor)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateBlackWhite(ctx, options.CreateBlackWhiteOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_black_white(CreateBlackWhiteOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_black_white(reds, yellows, greens, cyans, blues, magentas, tint, tint_color);
```

:::

**Parameters** (the fields of `CreateBlackWhiteOptions`)

| Name                                                                                                  | Type                                               | Required | Description                 |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | --------------------------- |
| `blues` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blues` (C#, Go)                         | `number` \| `null`                                 |          | Blues [range -200..300].    |
| `cyans` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cyans` (C#, Go)                         | `number` \| `null`                                 |          | Cyans [range -200..300].    |
| `greens` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Greens` (C#, Go)                       | `number` \| `null`                                 |          | Greens [range -200..300].   |
| `magentas` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Magentas` (C#, Go)                   | `number` \| `null`                                 |          | Magentas [range -200..300]. |
| `reds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reds` (C#, Go)                           | `number` \| `null`                                 |          | Reds [range -200..300].     |
| `tint` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tint` (C#, Go)                           | `boolean` \| `null`                                |          | Tint.                       |
| `tintColor` (TypeScript, WebAssembly, Java, Python) · `TintColor` (C#, Go) · `tint_color` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Tint Color.                 |
| `yellows` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Yellows` (C#, Go)                     | `number` \| `null`                                 |          | Yellows [range -200..300].  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBrightnessContrast {#createBrightnessContrast}

Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createBrightnessContrast(brightness, contrast, useLegacy);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createBrightnessContrast(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateBrightnessContrast(brightness, contrast, useLegacy);
```

```java [Java]
var result = ColorCorrectionEffects.createBrightnessContrast(brightness, contrast, useLegacy);
```

```python [Python]
result = ColorCorrectionEffects.create_brightness_contrast(brightness, contrast, useLegacy)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateBrightnessContrast(ctx, options.CreateBrightnessContrastOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_brightness_contrast(CreateBrightnessContrastOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_brightness_contrast(brightness, contrast, use_legacy);
```

:::

**Parameters** (the fields of `CreateBrightnessContrastOptions`)

| Name                                                                                                  | Type                | Required | Description                   |
| ----------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------- |
| `brightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brightness` (C#, Go)               | `number` \| `null`  |          | Brightness [range -150..150]. |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                   | `number` \| `null`  |          | Contrast [range -100..100].   |
| `useLegacy` (TypeScript, WebAssembly, Java, Python) · `UseLegacy` (C#, Go) · `use_legacy` (Rust, C++) | `boolean` \| `null` |          | Use Legacy.                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBroadcastColors {#createBroadcastColors}

Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createBroadcastColors(locale, howToMakeSafe, maxSignal);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createBroadcastColors(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateBroadcastColors(locale, howToMakeSafe, maxSignal);
```

```java [Java]
var result = ColorCorrectionEffects.createBroadcastColors(locale, howToMakeSafe, maxSignal);
```

```python [Python]
result = ColorCorrectionEffects.create_broadcast_colors(locale, howToMakeSafe, maxSignal)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateBroadcastColors(ctx, options.CreateBroadcastColorsOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_broadcast_colors(CreateBroadcastColorsOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_broadcast_colors(locale, how_to_make_safe, max_signal);
```

:::

**Parameters** (the fields of `CreateBroadcastColorsOptions`)

| Name                                                                                                                | Type                | Required | Description                                                                                             |
| ------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------- |
| `howToMakeSafe` (TypeScript, WebAssembly, Java, Python) · `HowToMakeSafe` (C#, Go) · `how_to_make_safe` (Rust, C++) | `integer` \| `null` |          | How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe). |
| `locale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Locale` (C#, Go)                                     | `integer` \| `null` |          | Broadcast Locale (0: NTSC, 1: PAL).                                                                     |
| `maxSignal` (TypeScript, WebAssembly, Java, Python) · `MaxSignal` (C#, Go) · `max_signal` (Rust, C++)               | `number` \| `null`  |          | Maximum Signal Amplitude (IRE) [range 90..120].                                                         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createChangeColor {#createChangeColor}

Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createChangeColor(
    view,
    hueTransform,
    lightnessTransform,
    saturationTransform,
    colorToChange,
    matchingTolerance,
    matchingSoftness,
    matchColors,
    invertColorCorrectionMask
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createChangeColor(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateChangeColor(view, hueTransform, lightnessTransform, saturationTransform, colorToChange, matchingTolerance, matchingSoftness, matchColors, invertColorCorrectionMask);
```

```java [Java]
var result = ColorCorrectionEffects.createChangeColor(view, hueTransform, lightnessTransform, saturationTransform, colorToChange, matchingTolerance, matchingSoftness, matchColors, invertColorCorrectionMask);
```

```python [Python]
result = ColorCorrectionEffects.create_change_color(view, hueTransform, lightnessTransform, saturationTransform, colorToChange, matchingTolerance, matchingSoftness, matchColors, invertColorCorrectionMask)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateChangeColor(ctx, options.CreateChangeColorOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_change_color(CreateChangeColorOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_change_color(view, hue_transform, lightness_transform, saturation_transform, color_to_change, matching_tolerance, matching_softness, match_colors, invert_color_correction_mask);
```

:::

**Parameters** (the fields of `CreateChangeColorOptions`)

| Name                                                                                                                                                    | Type                                               | Required | Description                                                 |
| ------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------------------------------------- |
| `colorToChange` (TypeScript, WebAssembly, Java, Python) · `ColorToChange` (C#, Go) · `color_to_change` (Rust, C++)                                      | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color To Change.                                            |
| `hueTransform` (TypeScript, WebAssembly, Java, Python) · `HueTransform` (C#, Go) · `hue_transform` (Rust, C++)                                          | `number` \| `null`                                 |          | Hue Transform [range -1800..1800].                          |
| `invertColorCorrectionMask` (TypeScript, WebAssembly, Java, Python) · `InvertColorCorrectionMask` (C#, Go) · `invert_color_correction_mask` (Rust, C++) | `boolean` \| `null`                                |          | Invert Color Correction Mask.                               |
| `lightnessTransform` (TypeScript, WebAssembly, Java, Python) · `LightnessTransform` (C#, Go) · `lightness_transform` (Rust, C++)                        | `number` \| `null`                                 |          | Lightness Transform [range -100..100].                      |
| `matchColors` (TypeScript, WebAssembly, Java, Python) · `MatchColors` (C#, Go) · `match_colors` (Rust, C++)                                             | `integer` \| `null`                                |          | Match Colors (0: Using RGB, 1: Using Hue, 2: Using Chroma). |
| `matchingSoftness` (TypeScript, WebAssembly, Java, Python) · `MatchingSoftness` (C#, Go) · `matching_softness` (Rust, C++)                              | `number` \| `null`                                 |          | Matching Softness [range 0..100].                           |
| `matchingTolerance` (TypeScript, WebAssembly, Java, Python) · `MatchingTolerance` (C#, Go) · `matching_tolerance` (Rust, C++)                           | `number` \| `null`                                 |          | Matching Tolerance [range 0..100].                          |
| `saturationTransform` (TypeScript, WebAssembly, Java, Python) · `SaturationTransform` (C#, Go) · `saturation_transform` (Rust, C++)                     | `number` \| `null`                                 |          | Saturation Transform [range -100..100].                     |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                                             | `integer` \| `null`                                |          | View (0: Corrected Layer, 1: Color Correction Mask).        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createChangeToColor {#createChangeToColor}

Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createChangeToColor(
    from,
    to,
    change,
    changeBy,
    toleranceGroupHue,
    toleranceGroupLightness,
    toleranceGroupSaturation,
    softness,
    viewCorrectionMatte
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createChangeToColor(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateChangeToColor(from, to, change, changeBy, toleranceGroupHue, toleranceGroupLightness, toleranceGroupSaturation, softness, viewCorrectionMatte);
```

```java [Java]
var result = ColorCorrectionEffects.createChangeToColor(from, to, change, changeBy, toleranceGroupHue, toleranceGroupLightness, toleranceGroupSaturation, softness, viewCorrectionMatte);
```

```python [Python]
result = ColorCorrectionEffects.create_change_to_color(from, to, change, changeBy, toleranceGroupHue, toleranceGroupLightness, toleranceGroupSaturation, softness, viewCorrectionMatte)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateChangeToColor(ctx, options.CreateChangeToColorOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_change_to_color(CreateChangeToColorOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_change_to_color(from, to, change, change_by, tolerance_group_hue, tolerance_group_lightness, tolerance_group_saturation, softness, view_correction_matte);
```

:::

**Parameters** (the fields of `CreateChangeToColorOptions`)

| Name                                                                                                                                                | Type                                               | Required | Description                                                                               |
| --------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `change` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Change` (C#, Go)                                                                     | `integer` \| `null`                                |          | Change (0: Hue, 1: Hue & Lightness, 2: Hue & Saturation, 3: Hue, Lightness & Saturation). |
| `changeBy` (TypeScript, WebAssembly, Java, Python) · `ChangeBy` (C#, Go) · `change_by` (Rust, C++)                                                  | `integer` \| `null`                                |          | Change By (0: Setting To Color, 1: Transforming To Color).                                |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)                                                                         | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | From.                                                                                     |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                                                 | `number` \| `null`                                 |          | Softness [range 0..100].                                                                  |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)                                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | To.                                                                                       |
| `toleranceGroupHue` (TypeScript, WebAssembly, Java, Python) · `ToleranceGroupHue` (C#, Go) · `tolerance_group_hue` (Rust, C++)                      | `number` \| `null`                                 |          | Hue [range 0..100].                                                                       |
| `toleranceGroupLightness` (TypeScript, WebAssembly, Java, Python) · `ToleranceGroupLightness` (C#, Go) · `tolerance_group_lightness` (Rust, C++)    | `number` \| `null`                                 |          | Lightness [range 0..100].                                                                 |
| `toleranceGroupSaturation` (TypeScript, WebAssembly, Java, Python) · `ToleranceGroupSaturation` (C#, Go) · `tolerance_group_saturation` (Rust, C++) | `number` \| `null`                                 |          | Saturation [range 0..100].                                                                |
| `viewCorrectionMatte` (TypeScript, WebAssembly, Java, Python) · `ViewCorrectionMatte` (C#, Go) · `view_correction_matte` (Rust, C++)                | `boolean` \| `null`                                |          | View Correction Matte.                                                                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createChannelMixer {#createChannelMixer}

Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createChannelMixer(
    rr,
    rg,
    rb,
    rc,
    gr,
    gg,
    gb,
    gc,
    br,
    bg,
    bb,
    bc,
    monochrome
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createChannelMixer(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateChannelMixer(rr, rg, rb, rc, gr, gg, gb, gc, br, bg, bb, bc, monochrome);
```

```java [Java]
var result = ColorCorrectionEffects.createChannelMixer(rr, rg, rb, rc, gr, gg, gb, gc, br, bg, bb, bc, monochrome);
```

```python [Python]
result = ColorCorrectionEffects.create_channel_mixer(rr, rg, rb, rc, gr, gg, gb, gc, br, bg, bb, bc, monochrome)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateChannelMixer(ctx, options.CreateChannelMixerOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_channel_mixer(CreateChannelMixerOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_channel_mixer(rr, rg, rb, rc, gr, gg, gb, gc, br, bg, bb, bc, monochrome);
```

:::

**Parameters** (the fields of `CreateChannelMixerOptions`)

| Name                                                                                    | Type                | Required | Description                    |
| --------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------ |
| `bb` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bb` (C#, Go)                 | `number` \| `null`  |          | Blue-Blue [range -200..200].   |
| `bc` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bc` (C#, Go)                 | `number` \| `null`  |          | Blue-Const [range -200..200].  |
| `bg` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bg` (C#, Go)                 | `number` \| `null`  |          | Blue-Green [range -200..200].  |
| `br` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Br` (C#, Go)                 | `number` \| `null`  |          | Blue-Red [range -200..200].    |
| `gb` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gb` (C#, Go)                 | `number` \| `null`  |          | Green-Blue [range -200..200].  |
| `gc` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gc` (C#, Go)                 | `number` \| `null`  |          | Green-Const [range -200..200]. |
| `gg` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gg` (C#, Go)                 | `number` \| `null`  |          | Green-Green [range -200..200]. |
| `gr` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gr` (C#, Go)                 | `number` \| `null`  |          | Green-Red [range -200..200].   |
| `monochrome` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Monochrome` (C#, Go) | `boolean` \| `null` |          | Monochrome.                    |
| `rb` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rb` (C#, Go)                 | `number` \| `null`  |          | Red-Blue [range -200..200].    |
| `rc` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rc` (C#, Go)                 | `number` \| `null`  |          | Red-Const [range -200..200].   |
| `rg` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rg` (C#, Go)                 | `number` \| `null`  |          | Red-Green [range -200..200].   |
| `rr` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rr` (C#, Go)                 | `number` \| `null`  |          | Red-Red [range -200..200].     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createChannelOffset {#createChannelOffset}

Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createChannelOffset(
    redPhase,
    greenPhase,
    bluePhase,
    overflow
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createChannelOffset(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateChannelOffset(redPhase, greenPhase, bluePhase, overflow);
```

```java [Java]
var result = ColorCorrectionEffects.createChannelOffset(redPhase, greenPhase, bluePhase, overflow);
```

```python [Python]
result = ColorCorrectionEffects.create_channel_offset(redPhase, greenPhase, bluePhase, overflow)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateChannelOffset(ctx, options.CreateChannelOffsetOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_channel_offset(CreateChannelOffsetOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_channel_offset(red_phase, green_phase, blue_phase, overflow);
```

:::

**Parameters** (the fields of `CreateChannelOffsetOptions`)

| Name                                                                                                     | Type                | Required | Description                                   |
| -------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------- |
| `bluePhase` (TypeScript, WebAssembly, Java, Python) · `BluePhase` (C#, Go) · `blue_phase` (Rust, C++)    | `number` \| `null`  |          | Blue Phase.                                   |
| `greenPhase` (TypeScript, WebAssembly, Java, Python) · `GreenPhase` (C#, Go) · `green_phase` (Rust, C++) | `number` \| `null`  |          | Green Phase.                                  |
| `overflow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Overflow` (C#, Go)                      | `integer` \| `null` |          | Overflow (0: Wrap, 1: Solarize, 2: Polarize). |
| `redPhase` (TypeScript, WebAssembly, Java, Python) · `RedPhase` (C#, Go) · `red_phase` (Rust, C++)       | `number` \| `null`  |          | Red Phase.                                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorama {#createColorama}

Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createColorama(
    inputPhaseMode,
    inputPhaseAddPhase,
    inputPhaseAddPhaseFrom,
    inputPhaseAddMode,
    inputPhasePhaseShift,
    outputCycleUsePresetPalette,
    outputCyclePalette,
    outputCycleCycles,
    outputCycleInterpolatePalette,
    modifyModify,
    modifyModifyAlpha,
    modifyChangeEmptyPixels,
    pixelSelectionMatchingColor,
    pixelSelectionMatchingTolerance,
    pixelSelectionMatchingSoftness,
    pixelSelectionMatchingMode,
    maskingMaskLayer,
    maskingMaskingMode,
    maskingCompositeOverLayer,
    blend
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createColorama(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateColorama(inputPhaseMode, inputPhaseAddPhase, inputPhaseAddPhaseFrom, inputPhaseAddMode, inputPhasePhaseShift, outputCycleUsePresetPalette, outputCyclePalette, outputCycleCycles, outputCycleInterpolatePalette, modifyModify, modifyModifyAlpha, modifyChangeEmptyPixels, pixelSelectionMatchingColor, pixelSelectionMatchingTolerance, pixelSelectionMatchingSoftness, pixelSelectionMatchingMode, maskingMaskLayer, maskingMaskingMode, maskingCompositeOverLayer, blend);
```

```java [Java]
var result = ColorCorrectionEffects.createColorama(inputPhaseMode, inputPhaseAddPhase, inputPhaseAddPhaseFrom, inputPhaseAddMode, inputPhasePhaseShift, outputCycleUsePresetPalette, outputCyclePalette, outputCycleCycles, outputCycleInterpolatePalette, modifyModify, modifyModifyAlpha, modifyChangeEmptyPixels, pixelSelectionMatchingColor, pixelSelectionMatchingTolerance, pixelSelectionMatchingSoftness, pixelSelectionMatchingMode, maskingMaskLayer, maskingMaskingMode, maskingCompositeOverLayer, blend);
```

```python [Python]
result = ColorCorrectionEffects.create_colorama(inputPhaseMode, inputPhaseAddPhase, inputPhaseAddPhaseFrom, inputPhaseAddMode, inputPhasePhaseShift, outputCycleUsePresetPalette, outputCyclePalette, outputCycleCycles, outputCycleInterpolatePalette, modifyModify, modifyModifyAlpha, modifyChangeEmptyPixels, pixelSelectionMatchingColor, pixelSelectionMatchingTolerance, pixelSelectionMatchingSoftness, pixelSelectionMatchingMode, maskingMaskLayer, maskingMaskingMode, maskingCompositeOverLayer, blend)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateColorama(ctx, options.CreateColoramaOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_colorama(CreateColoramaOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_colorama(input_phase_mode, input_phase_add_phase, input_phase_add_phase_from, input_phase_add_mode, input_phase_phase_shift, output_cycle_use_preset_palette, output_cycle_palette, output_cycle_cycles, output_cycle_interpolate_palette, modify_modify, modify_modify_alpha, modify_change_empty_pixels, pixel_selection_matching_color, pixel_selection_matching_tolerance, pixel_selection_matching_softness, pixel_selection_matching_mode, masking_mask_layer, masking_masking_mode, masking_composite_over_layer, blend);
```

:::

**Parameters** (the fields of `CreateColoramaOptions`)

| Name                                                                                                                                                                      | Type                                               | Required | Description                                                                                                                                           |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                                                             | `number` \| `null`                                 |          | Blend With Original [range 0..100].                                                                                                                   |
| `inputPhaseAddMode` (TypeScript, WebAssembly, Java, Python) · `InputPhaseAddMode` (C#, Go) · `input_phase_add_mode` (Rust, C++)                                           | `integer` \| `null`                                |          | Add Mode (0: Wrap, 1: Clamp, 2: Average, 3: Screen).                                                                                                  |
| `inputPhaseAddPhase` (TypeScript, WebAssembly, Java, Python) · `InputPhaseAddPhase` (C#, Go) · `input_phase_add_phase` (Rust, C++)                                        | `integer` \| `null`                                |          | Add Phase.                                                                                                                                            |
| `inputPhaseAddPhaseFrom` (TypeScript, WebAssembly, Java, Python) · `InputPhaseAddPhaseFrom` (C#, Go) · `input_phase_add_phase_from` (Rust, C++)                           | `integer` \| `null`                                |          | Add Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).                           |
| `inputPhaseMode` (TypeScript, WebAssembly, Java, Python) · `InputPhaseMode` (C#, Go) · `input_phase_mode` (Rust, C++)                                                     | `integer` \| `null`                                |          | Get Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).                           |
| `inputPhasePhaseShift` (TypeScript, WebAssembly, Java, Python) · `InputPhasePhaseShift` (C#, Go) · `input_phase_phase_shift` (Rust, C++)                                  | `number` \| `null`                                 |          | Phase Shift.                                                                                                                                          |
| `maskingCompositeOverLayer` (TypeScript, WebAssembly, Java, Python) · `MaskingCompositeOverLayer` (C#, Go) · `masking_composite_over_layer` (Rust, C++)                   | `boolean` \| `null`                                |          | Composite Over Layer.                                                                                                                                 |
| `maskingMaskLayer` (TypeScript, WebAssembly, Java, Python) · `MaskingMaskLayer` (C#, Go) · `masking_mask_layer` (Rust, C++)                                               | `integer` \| `null`                                |          | Mask Layer.                                                                                                                                           |
| `maskingMaskingMode` (TypeScript, WebAssembly, Java, Python) · `MaskingMaskingMode` (C#, Go) · `masking_masking_mode` (Rust, C++)                                         | `integer` \| `null`                                |          | Masking Mode (0: Off, 1: Luminance, 2: Inverted Luminance, 3: Alpha, 4: Inverted Alpha).                                                              |
| `modifyChangeEmptyPixels` (TypeScript, WebAssembly, Java, Python) · `ModifyChangeEmptyPixels` (C#, Go) · `modify_change_empty_pixels` (Rust, C++)                         | `boolean` \| `null`                                |          | Change Empty Pixels.                                                                                                                                  |
| `modifyModify` (TypeScript, WebAssembly, Java, Python) · `ModifyModify` (C#, Go) · `modify_modify` (Rust, C++)                                                            | `integer` \| `null`                                |          | Modify (0: All, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Red & Green, 9: Green & Blue, 10: Blue & Red, 11: None). |
| `modifyModifyAlpha` (TypeScript, WebAssembly, Java, Python) · `ModifyModifyAlpha` (C#, Go) · `modify_modify_alpha` (Rust, C++)                                            | `boolean` \| `null`                                |          | Modify Alpha.                                                                                                                                         |
| `outputCycleCycles` (TypeScript, WebAssembly, Java, Python) · `OutputCycleCycles` (C#, Go) · `output_cycle_cycles` (Rust, C++)                                            | `number` \| `null`                                 |          | Cycle Repetitions [range 0..100].                                                                                                                     |
| `outputCycleInterpolatePalette` (TypeScript, WebAssembly, Java, Python) · `OutputCycleInterpolatePalette` (C#, Go) · `output_cycle_interpolate_palette` (Rust, C++)       | `boolean` \| `null`                                |          | Interpolate Palette.                                                                                                                                  |
| `outputCyclePalette` (TypeScript, WebAssembly, Java, Python) · `OutputCyclePalette` (C#, Go) · `output_cycle_palette` (Rust, C++)                                         | `string` \| `null`                                 |          | Output Cycle.                                                                                                                                         |
| `outputCycleUsePresetPalette` (TypeScript, WebAssembly, Java, Python) · `OutputCycleUsePresetPalette` (C#, Go) · `output_cycle_use_preset_palette` (Rust, C++)            | `integer` \| `null`                                |          | Use Preset Palette (0: Hue Cycle, 1: Ramp Grayscale, 2: Fire, 3: Ice, 4: Ramp Red, 5: Ramp Green, 6: Ramp Blue, 7: Pastel Cycle, 8: Custom).          |
| `pixelSelectionMatchingColor` (TypeScript, WebAssembly, Java, Python) · `PixelSelectionMatchingColor` (C#, Go) · `pixel_selection_matching_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Matching Color.                                                                                                                                       |
| `pixelSelectionMatchingMode` (TypeScript, WebAssembly, Java, Python) · `PixelSelectionMatchingMode` (C#, Go) · `pixel_selection_matching_mode` (Rust, C++)                | `integer` \| `null`                                |          | Matching Mode (0: Off, 1: RGB, 2: Hue, 3: Chroma).                                                                                                    |
| `pixelSelectionMatchingSoftness` (TypeScript, WebAssembly, Java, Python) · `PixelSelectionMatchingSoftness` (C#, Go) · `pixel_selection_matching_softness` (Rust, C++)    | `number` \| `null`                                 |          | Matching Softness [range 0..100].                                                                                                                     |
| `pixelSelectionMatchingTolerance` (TypeScript, WebAssembly, Java, Python) · `PixelSelectionMatchingTolerance` (C#, Go) · `pixel_selection_matching_tolerance` (Rust, C++) | `number` \| `null`                                 |          | Matching Tolerance [range 0..100].                                                                                                                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorBalance {#createColorBalance}

Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createColorBalance(
    shadowRed,
    shadowGreen,
    shadowBlue,
    midRed,
    midGreen,
    midBlue,
    hiRed,
    hiGreen,
    hiBlue,
    preserveLuminosity
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createColorBalance(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateColorBalance(shadowRed, shadowGreen, shadowBlue, midRed, midGreen, midBlue, hiRed, hiGreen, hiBlue, preserveLuminosity);
```

```java [Java]
var result = ColorCorrectionEffects.createColorBalance(shadowRed, shadowGreen, shadowBlue, midRed, midGreen, midBlue, hiRed, hiGreen, hiBlue, preserveLuminosity);
```

```python [Python]
result = ColorCorrectionEffects.create_color_balance(shadowRed, shadowGreen, shadowBlue, midRed, midGreen, midBlue, hiRed, hiGreen, hiBlue, preserveLuminosity)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateColorBalance(ctx, options.CreateColorBalanceOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_color_balance(CreateColorBalanceOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_color_balance(shadow_red, shadow_green, shadow_blue, mid_red, mid_green, mid_blue, hi_red, hi_green, hi_blue, preserve_luminosity);
```

:::

**Parameters** (the fields of `CreateColorBalanceOptions`)

| Name                                                                                                                             | Type                | Required | Description                                |
| -------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `hiBlue` (TypeScript, WebAssembly, Java, Python) · `HiBlue` (C#, Go) · `hi_blue` (Rust, C++)                                     | `number` \| `null`  |          | Highlight Blue Balance [range -100..100].  |
| `hiGreen` (TypeScript, WebAssembly, Java, Python) · `HiGreen` (C#, Go) · `hi_green` (Rust, C++)                                  | `number` \| `null`  |          | Highlight Green Balance [range -100..100]. |
| `hiRed` (TypeScript, WebAssembly, Java, Python) · `HiRed` (C#, Go) · `hi_red` (Rust, C++)                                        | `number` \| `null`  |          | Highlight Red Balance [range -100..100].   |
| `midBlue` (TypeScript, WebAssembly, Java, Python) · `MidBlue` (C#, Go) · `mid_blue` (Rust, C++)                                  | `number` \| `null`  |          | Midtone Blue Balance [range -100..100].    |
| `midGreen` (TypeScript, WebAssembly, Java, Python) · `MidGreen` (C#, Go) · `mid_green` (Rust, C++)                               | `number` \| `null`  |          | Midtone Green Balance [range -100..100].   |
| `midRed` (TypeScript, WebAssembly, Java, Python) · `MidRed` (C#, Go) · `mid_red` (Rust, C++)                                     | `number` \| `null`  |          | Midtone Red Balance [range -100..100].     |
| `preserveLuminosity` (TypeScript, WebAssembly, Java, Python) · `PreserveLuminosity` (C#, Go) · `preserve_luminosity` (Rust, C++) | `boolean` \| `null` |          | Preserve Luminosity.                       |
| `shadowBlue` (TypeScript, WebAssembly, Java, Python) · `ShadowBlue` (C#, Go) · `shadow_blue` (Rust, C++)                         | `number` \| `null`  |          | Shadow Blue Balance [range -100..100].     |
| `shadowGreen` (TypeScript, WebAssembly, Java, Python) · `ShadowGreen` (C#, Go) · `shadow_green` (Rust, C++)                      | `number` \| `null`  |          | Shadow Green Balance [range -100..100].    |
| `shadowRed` (TypeScript, WebAssembly, Java, Python) · `ShadowRed` (C#, Go) · `shadow_red` (Rust, C++)                            | `number` \| `null`  |          | Shadow Red Balance [range -100..100].      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorBalanceHLS {#createColorBalanceHLS}

Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createColorBalanceHLS(hue, lightness, saturation);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createColorBalanceHLS(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateColorBalanceHLS(hue, lightness, saturation);
```

```java [Java]
var result = ColorCorrectionEffects.createColorBalanceHLS(hue, lightness, saturation);
```

```python [Python]
result = ColorCorrectionEffects.create_color_balance_hls(hue, lightness, saturation)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateColorBalanceHLS(ctx, options.CreateColorBalanceHLSOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_color_balance_hls(CreateColorBalanceHLSOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_color_balance_hls(hue, lightness, saturation);
```

:::

**Parameters** (the fields of `CreateColorBalanceHLSOptions`)

| Name                                                                                    | Type               | Required | Description                   |
| --------------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------- |
| `hue` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hue` (C#, Go)               | `number` \| `null` |          | Hue.                          |
| `lightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lightness` (C#, Go)   | `number` \| `null` |          | Lightness [range -100..100].  |
| `saturation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Saturation` (C#, Go) | `number` \| `null` |          | Saturation [range -100..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorGrading {#createColorGrading}

Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createColorGrading(
    highDynamicRange,
    basicCorrectionInputLut,
    basicCorrectionInputLutFile,
    basicCorrectionWhiteBalanceTemperature,
    basicCorrectionWhiteBalanceTint,
    basicCorrectionToneExposure,
    basicCorrectionToneContrast,
    basicCorrectionToneHighlights,
    basicCorrectionToneShadows,
    basicCorrectionToneWhites,
    basicCorrectionToneBlacks,
    basicCorrectionToneHdrWhite,
    basicCorrectionToneHdrSpecular,
    basicCorrectionSaturation,
    creativeLook,
    creativeLookFile,
    creativeLookIntensity,
    creativeAdjustmentsFadedFilm,
    creativeAdjustmentsSharpen,
    creativeAdjustmentsVibrance,
    creativeAdjustmentsCreativeSaturation,
    creativeAdjustmentsShadowTint,
    creativeAdjustmentsHighlightTint,
    creativeAdjustmentsTintBalance,
    curvesCurveMasterShadows,
    curvesCurveMasterMidtones,
    curvesCurveMasterHighlights,
    curvesCurveRedShadows,
    curvesCurveRedMidtones,
    curvesCurveRedHighlights,
    curvesCurveGreenShadows,
    curvesCurveGreenMidtones,
    curvesCurveGreenHighlights,
    curvesCurveBlueShadows,
    curvesCurveBlueMidtones,
    curvesCurveBlueHighlights,
    colorWheelsShadowsWheel,
    colorWheelsMidtonesWheel,
    colorWheelsHighlightsWheel,
    hslSecondaryKeyHueEnabled,
    hslSecondaryKeyHueCenter,
    hslSecondaryKeyHueRange,
    hslSecondaryKeyHueSoftness,
    hslSecondaryKeySaturationEnabled,
    hslSecondaryKeySaturationLow,
    hslSecondaryKeySaturationHigh,
    hslSecondaryKeySaturationSoftness,
    hslSecondaryKeyLightnessEnabled,
    hslSecondaryKeyLightnessLow,
    hslSecondaryKeyLightnessHigh,
    hslSecondaryKeyLightnessSoftness,
    hslSecondaryKeyShowMask,
    hslSecondaryKeyMaskStyle,
    hslSecondaryKeyInvertMask,
    hslSecondaryRefineDenoise,
    hslSecondaryRefineBlur,
    hslSecondaryCorrectionCorrectionWheel,
    hslSecondaryCorrectionTemperature,
    hslSecondaryCorrectionTint,
    hslSecondaryCorrectionContrast,
    hslSecondaryCorrectionSharpen,
    hslSecondaryCorrectionSaturation,
    vignetteVignetteAmount,
    vignetteVignetteMidpoint,
    vignetteVignetteRoundness,
    vignetteVignetteFeather
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createColorGrading(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateColorGrading(highDynamicRange, basicCorrectionInputLut, basicCorrectionInputLutFile, basicCorrectionWhiteBalanceTemperature, basicCorrectionWhiteBalanceTint, basicCorrectionToneExposure, basicCorrectionToneContrast, basicCorrectionToneHighlights, basicCorrectionToneShadows, basicCorrectionToneWhites, basicCorrectionToneBlacks, basicCorrectionToneHdrWhite, basicCorrectionToneHdrSpecular, basicCorrectionSaturation, creativeLook, creativeLookFile, creativeLookIntensity, creativeAdjustmentsFadedFilm, creativeAdjustmentsSharpen, creativeAdjustmentsVibrance, creativeAdjustmentsCreativeSaturation, creativeAdjustmentsShadowTint, creativeAdjustmentsHighlightTint, creativeAdjustmentsTintBalance, curvesCurveMasterShadows, curvesCurveMasterMidtones, curvesCurveMasterHighlights, curvesCurveRedShadows, curvesCurveRedMidtones, curvesCurveRedHighlights, curvesCurveGreenShadows, curvesCurveGreenMidtones, curvesCurveGreenHighlights, curvesCurveBlueShadows, curvesCurveBlueMidtones, curvesCurveBlueHighlights, colorWheelsShadowsWheel, colorWheelsMidtonesWheel, colorWheelsHighlightsWheel, hslSecondaryKeyHueEnabled, hslSecondaryKeyHueCenter, hslSecondaryKeyHueRange, hslSecondaryKeyHueSoftness, hslSecondaryKeySaturationEnabled, hslSecondaryKeySaturationLow, hslSecondaryKeySaturationHigh, hslSecondaryKeySaturationSoftness, hslSecondaryKeyLightnessEnabled, hslSecondaryKeyLightnessLow, hslSecondaryKeyLightnessHigh, hslSecondaryKeyLightnessSoftness, hslSecondaryKeyShowMask, hslSecondaryKeyMaskStyle, hslSecondaryKeyInvertMask, hslSecondaryRefineDenoise, hslSecondaryRefineBlur, hslSecondaryCorrectionCorrectionWheel, hslSecondaryCorrectionTemperature, hslSecondaryCorrectionTint, hslSecondaryCorrectionContrast, hslSecondaryCorrectionSharpen, hslSecondaryCorrectionSaturation, vignetteVignetteAmount, vignetteVignetteMidpoint, vignetteVignetteRoundness, vignetteVignetteFeather);
```

```java [Java]
var result = ColorCorrectionEffects.createColorGrading(highDynamicRange, basicCorrectionInputLut, basicCorrectionInputLutFile, basicCorrectionWhiteBalanceTemperature, basicCorrectionWhiteBalanceTint, basicCorrectionToneExposure, basicCorrectionToneContrast, basicCorrectionToneHighlights, basicCorrectionToneShadows, basicCorrectionToneWhites, basicCorrectionToneBlacks, basicCorrectionToneHdrWhite, basicCorrectionToneHdrSpecular, basicCorrectionSaturation, creativeLook, creativeLookFile, creativeLookIntensity, creativeAdjustmentsFadedFilm, creativeAdjustmentsSharpen, creativeAdjustmentsVibrance, creativeAdjustmentsCreativeSaturation, creativeAdjustmentsShadowTint, creativeAdjustmentsHighlightTint, creativeAdjustmentsTintBalance, curvesCurveMasterShadows, curvesCurveMasterMidtones, curvesCurveMasterHighlights, curvesCurveRedShadows, curvesCurveRedMidtones, curvesCurveRedHighlights, curvesCurveGreenShadows, curvesCurveGreenMidtones, curvesCurveGreenHighlights, curvesCurveBlueShadows, curvesCurveBlueMidtones, curvesCurveBlueHighlights, colorWheelsShadowsWheel, colorWheelsMidtonesWheel, colorWheelsHighlightsWheel, hslSecondaryKeyHueEnabled, hslSecondaryKeyHueCenter, hslSecondaryKeyHueRange, hslSecondaryKeyHueSoftness, hslSecondaryKeySaturationEnabled, hslSecondaryKeySaturationLow, hslSecondaryKeySaturationHigh, hslSecondaryKeySaturationSoftness, hslSecondaryKeyLightnessEnabled, hslSecondaryKeyLightnessLow, hslSecondaryKeyLightnessHigh, hslSecondaryKeyLightnessSoftness, hslSecondaryKeyShowMask, hslSecondaryKeyMaskStyle, hslSecondaryKeyInvertMask, hslSecondaryRefineDenoise, hslSecondaryRefineBlur, hslSecondaryCorrectionCorrectionWheel, hslSecondaryCorrectionTemperature, hslSecondaryCorrectionTint, hslSecondaryCorrectionContrast, hslSecondaryCorrectionSharpen, hslSecondaryCorrectionSaturation, vignetteVignetteAmount, vignetteVignetteMidpoint, vignetteVignetteRoundness, vignetteVignetteFeather);
```

```python [Python]
result = ColorCorrectionEffects.create_color_grading(highDynamicRange, basicCorrectionInputLut, basicCorrectionInputLutFile, basicCorrectionWhiteBalanceTemperature, basicCorrectionWhiteBalanceTint, basicCorrectionToneExposure, basicCorrectionToneContrast, basicCorrectionToneHighlights, basicCorrectionToneShadows, basicCorrectionToneWhites, basicCorrectionToneBlacks, basicCorrectionToneHdrWhite, basicCorrectionToneHdrSpecular, basicCorrectionSaturation, creativeLook, creativeLookFile, creativeLookIntensity, creativeAdjustmentsFadedFilm, creativeAdjustmentsSharpen, creativeAdjustmentsVibrance, creativeAdjustmentsCreativeSaturation, creativeAdjustmentsShadowTint, creativeAdjustmentsHighlightTint, creativeAdjustmentsTintBalance, curvesCurveMasterShadows, curvesCurveMasterMidtones, curvesCurveMasterHighlights, curvesCurveRedShadows, curvesCurveRedMidtones, curvesCurveRedHighlights, curvesCurveGreenShadows, curvesCurveGreenMidtones, curvesCurveGreenHighlights, curvesCurveBlueShadows, curvesCurveBlueMidtones, curvesCurveBlueHighlights, colorWheelsShadowsWheel, colorWheelsMidtonesWheel, colorWheelsHighlightsWheel, hslSecondaryKeyHueEnabled, hslSecondaryKeyHueCenter, hslSecondaryKeyHueRange, hslSecondaryKeyHueSoftness, hslSecondaryKeySaturationEnabled, hslSecondaryKeySaturationLow, hslSecondaryKeySaturationHigh, hslSecondaryKeySaturationSoftness, hslSecondaryKeyLightnessEnabled, hslSecondaryKeyLightnessLow, hslSecondaryKeyLightnessHigh, hslSecondaryKeyLightnessSoftness, hslSecondaryKeyShowMask, hslSecondaryKeyMaskStyle, hslSecondaryKeyInvertMask, hslSecondaryRefineDenoise, hslSecondaryRefineBlur, hslSecondaryCorrectionCorrectionWheel, hslSecondaryCorrectionTemperature, hslSecondaryCorrectionTint, hslSecondaryCorrectionContrast, hslSecondaryCorrectionSharpen, hslSecondaryCorrectionSaturation, vignetteVignetteAmount, vignetteVignetteMidpoint, vignetteVignetteRoundness, vignetteVignetteFeather)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateColorGrading(ctx, options.CreateColorGradingOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_color_grading(CreateColorGradingOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_color_grading(high_dynamic_range, basic_correction_input_lut, basic_correction_input_lut_file, basic_correction_white_balance_temperature, basic_correction_white_balance_tint, basic_correction_tone_exposure, basic_correction_tone_contrast, basic_correction_tone_highlights, basic_correction_tone_shadows, basic_correction_tone_whites, basic_correction_tone_blacks, basic_correction_tone_hdr_white, basic_correction_tone_hdr_specular, basic_correction_saturation, creative_look, creative_look_file, creative_look_intensity, creative_adjustments_faded_film, creative_adjustments_sharpen, creative_adjustments_vibrance, creative_adjustments_creative_saturation, creative_adjustments_shadow_tint, creative_adjustments_highlight_tint, creative_adjustments_tint_balance, curves_curve_master_shadows, curves_curve_master_midtones, curves_curve_master_highlights, curves_curve_red_shadows, curves_curve_red_midtones, curves_curve_red_highlights, curves_curve_green_shadows, curves_curve_green_midtones, curves_curve_green_highlights, curves_curve_blue_shadows, curves_curve_blue_midtones, curves_curve_blue_highlights, color_wheels_shadows_wheel, color_wheels_midtones_wheel, color_wheels_highlights_wheel, hsl_secondary_key_hue_enabled, hsl_secondary_key_hue_center, hsl_secondary_key_hue_range, hsl_secondary_key_hue_softness, hsl_secondary_key_saturation_enabled, hsl_secondary_key_saturation_low, hsl_secondary_key_saturation_high, hsl_secondary_key_saturation_softness, hsl_secondary_key_lightness_enabled, hsl_secondary_key_lightness_low, hsl_secondary_key_lightness_high, hsl_secondary_key_lightness_softness, hsl_secondary_key_show_mask, hsl_secondary_key_mask_style, hsl_secondary_key_invert_mask, hsl_secondary_refine_denoise, hsl_secondary_refine_blur, hsl_secondary_correction_correction_wheel, hsl_secondary_correction_temperature, hsl_secondary_correction_tint, hsl_secondary_correction_contrast, hsl_secondary_correction_sharpen, hsl_secondary_correction_saturation, vignette_vignette_amount, vignette_vignette_midpoint, vignette_vignette_roundness, vignette_vignette_feather);
```

:::

**Parameters** (the fields of `CreateColorGradingOptions`)

| Name                                                                                                                                                                                            | Type                                               | Required | Description                                                                                                                                  |
| ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `basicCorrectionInputLut` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionInputLut` (C#, Go) · `basic_correction_input_lut` (Rust, C++)                                               | `integer` \| `null`                                |          | Input LUT (0: None, 1: Custom).                                                                                                              |
| `basicCorrectionInputLutFile` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionInputLutFile` (C#, Go) · `basic_correction_input_lut_file` (Rust, C++)                                  | `string` \| `null`                                 |          | Input LUT File.                                                                                                                              |
| `basicCorrectionSaturation` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionSaturation` (C#, Go) · `basic_correction_saturation` (Rust, C++)                                          | `number` \| `null`                                 |          | Saturation [range 0..300].                                                                                                                   |
| `basicCorrectionToneBlacks` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionToneBlacks` (C#, Go) · `basic_correction_tone_blacks` (Rust, C++)                                         | `number` \| `null`                                 |          | Blacks [range -150..150].                                                                                                                    |
| `basicCorrectionToneContrast` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionToneContrast` (C#, Go) · `basic_correction_tone_contrast` (Rust, C++)                                   | `number` \| `null`                                 |          | Contrast [range -150..150].                                                                                                                  |
| `basicCorrectionToneExposure` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionToneExposure` (C#, Go) · `basic_correction_tone_exposure` (Rust, C++)                                   | `number` \| `null`                                 |          | Exposure [range -7..7].                                                                                                                      |
| `basicCorrectionToneHdrSpecular` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionToneHdrSpecular` (C#, Go) · `basic_correction_tone_hdr_specular` (Rust, C++)                         | `number` \| `null`                                 |          | HDR Specular [range -150..150].                                                                                                              |
| `basicCorrectionToneHdrWhite` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionToneHdrWhite` (C#, Go) · `basic_correction_tone_hdr_white` (Rust, C++)                                  | `number` \| `null`                                 |          | HDR White [range 100..10000].                                                                                                                |
| `basicCorrectionToneHighlights` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionToneHighlights` (C#, Go) · `basic_correction_tone_highlights` (Rust, C++)                             | `number` \| `null`                                 |          | Highlights [range -150..150].                                                                                                                |
| `basicCorrectionToneShadows` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionToneShadows` (C#, Go) · `basic_correction_tone_shadows` (Rust, C++)                                      | `number` \| `null`                                 |          | Shadows [range -150..150].                                                                                                                   |
| `basicCorrectionToneWhites` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionToneWhites` (C#, Go) · `basic_correction_tone_whites` (Rust, C++)                                         | `number` \| `null`                                 |          | Whites [range -150..150].                                                                                                                    |
| `basicCorrectionWhiteBalanceTemperature` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionWhiteBalanceTemperature` (C#, Go) · `basic_correction_white_balance_temperature` (Rust, C++) | `number` \| `null`                                 |          | Temperature [range -300..300].                                                                                                               |
| `basicCorrectionWhiteBalanceTint` (TypeScript, WebAssembly, Java, Python) · `BasicCorrectionWhiteBalanceTint` (C#, Go) · `basic_correction_white_balance_tint` (Rust, C++)                      | `number` \| `null`                                 |          | Tint [range -300..300].                                                                                                                      |
| `colorWheelsHighlightsWheel` (TypeScript, WebAssembly, Java, Python) · `ColorWheelsHighlightsWheel` (C#, Go) · `color_wheels_highlights_wheel` (Rust, C++)                                      | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Highlights.                                                                                                                                  |
| `colorWheelsMidtonesWheel` (TypeScript, WebAssembly, Java, Python) · `ColorWheelsMidtonesWheel` (C#, Go) · `color_wheels_midtones_wheel` (Rust, C++)                                            | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Midtones.                                                                                                                                    |
| `colorWheelsShadowsWheel` (TypeScript, WebAssembly, Java, Python) · `ColorWheelsShadowsWheel` (C#, Go) · `color_wheels_shadows_wheel` (Rust, C++)                                               | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Shadows.                                                                                                                                     |
| `creativeAdjustmentsCreativeSaturation` (TypeScript, WebAssembly, Java, Python) · `CreativeAdjustmentsCreativeSaturation` (C#, Go) · `creative_adjustments_creative_saturation` (Rust, C++)     | `number` \| `null`                                 |          | Saturation [range 0..300].                                                                                                                   |
| `creativeAdjustmentsFadedFilm` (TypeScript, WebAssembly, Java, Python) · `CreativeAdjustmentsFadedFilm` (C#, Go) · `creative_adjustments_faded_film` (Rust, C++)                                | `number` \| `null`                                 |          | Faded Film [range 0..150].                                                                                                                   |
| `creativeAdjustmentsHighlightTint` (TypeScript, WebAssembly, Java, Python) · `CreativeAdjustmentsHighlightTint` (C#, Go) · `creative_adjustments_highlight_tint` (Rust, C++)                    | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Highlight Tint.                                                                                                                              |
| `creativeAdjustmentsShadowTint` (TypeScript, WebAssembly, Java, Python) · `CreativeAdjustmentsShadowTint` (C#, Go) · `creative_adjustments_shadow_tint` (Rust, C++)                             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Shadow Tint.                                                                                                                                 |
| `creativeAdjustmentsSharpen` (TypeScript, WebAssembly, Java, Python) · `CreativeAdjustmentsSharpen` (C#, Go) · `creative_adjustments_sharpen` (Rust, C++)                                       | `number` \| `null`                                 |          | Sharpen [range -100..100].                                                                                                                   |
| `creativeAdjustmentsTintBalance` (TypeScript, WebAssembly, Java, Python) · `CreativeAdjustmentsTintBalance` (C#, Go) · `creative_adjustments_tint_balance` (Rust, C++)                          | `number` \| `null`                                 |          | Tint Balance [range -150..150].                                                                                                              |
| `creativeAdjustmentsVibrance` (TypeScript, WebAssembly, Java, Python) · `CreativeAdjustmentsVibrance` (C#, Go) · `creative_adjustments_vibrance` (Rust, C++)                                    | `number` \| `null`                                 |          | Vibrance [range -100..100].                                                                                                                  |
| `creativeLook` (TypeScript, WebAssembly, Java, Python) · `CreativeLook` (C#, Go) · `creative_look` (Rust, C++)                                                                                  | `integer` \| `null`                                |          | Look (0: None, 1: Custom, 2: EC Warm Film, 3: EC Cool Night, 4: EC Bleach Bypass, 5: EC Teal & Orange, 6: EC Faded Matte, 7: EC Monochrome). |
| `creativeLookFile` (TypeScript, WebAssembly, Java, Python) · `CreativeLookFile` (C#, Go) · `creative_look_file` (Rust, C++)                                                                     | `string` \| `null`                                 |          | Look File.                                                                                                                                   |
| `creativeLookIntensity` (TypeScript, WebAssembly, Java, Python) · `CreativeLookIntensity` (C#, Go) · `creative_look_intensity` (Rust, C++)                                                      | `number` \| `null`                                 |          | Intensity [range 0..200].                                                                                                                    |
| `curvesCurveBlueHighlights` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveBlueHighlights` (C#, Go) · `curves_curve_blue_highlights` (Rust, C++)                                         | `number` \| `null`                                 |          | Blue Curve Highlights [range -100..100].                                                                                                     |
| `curvesCurveBlueMidtones` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveBlueMidtones` (C#, Go) · `curves_curve_blue_midtones` (Rust, C++)                                               | `number` \| `null`                                 |          | Blue Curve Midtones [range -100..100].                                                                                                       |
| `curvesCurveBlueShadows` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveBlueShadows` (C#, Go) · `curves_curve_blue_shadows` (Rust, C++)                                                  | `number` \| `null`                                 |          | Blue Curve Shadows [range -100..100].                                                                                                        |
| `curvesCurveGreenHighlights` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveGreenHighlights` (C#, Go) · `curves_curve_green_highlights` (Rust, C++)                                      | `number` \| `null`                                 |          | Green Curve Highlights [range -100..100].                                                                                                    |
| `curvesCurveGreenMidtones` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveGreenMidtones` (C#, Go) · `curves_curve_green_midtones` (Rust, C++)                                            | `number` \| `null`                                 |          | Green Curve Midtones [range -100..100].                                                                                                      |
| `curvesCurveGreenShadows` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveGreenShadows` (C#, Go) · `curves_curve_green_shadows` (Rust, C++)                                               | `number` \| `null`                                 |          | Green Curve Shadows [range -100..100].                                                                                                       |
| `curvesCurveMasterHighlights` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveMasterHighlights` (C#, Go) · `curves_curve_master_highlights` (Rust, C++)                                   | `number` \| `null`                                 |          | RGB Curve Highlights [range -100..100].                                                                                                      |
| `curvesCurveMasterMidtones` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveMasterMidtones` (C#, Go) · `curves_curve_master_midtones` (Rust, C++)                                         | `number` \| `null`                                 |          | RGB Curve Midtones [range -100..100].                                                                                                        |
| `curvesCurveMasterShadows` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveMasterShadows` (C#, Go) · `curves_curve_master_shadows` (Rust, C++)                                            | `number` \| `null`                                 |          | RGB Curve Shadows [range -100..100].                                                                                                         |
| `curvesCurveRedHighlights` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveRedHighlights` (C#, Go) · `curves_curve_red_highlights` (Rust, C++)                                            | `number` \| `null`                                 |          | Red Curve Highlights [range -100..100].                                                                                                      |
| `curvesCurveRedMidtones` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveRedMidtones` (C#, Go) · `curves_curve_red_midtones` (Rust, C++)                                                  | `number` \| `null`                                 |          | Red Curve Midtones [range -100..100].                                                                                                        |
| `curvesCurveRedShadows` (TypeScript, WebAssembly, Java, Python) · `CurvesCurveRedShadows` (C#, Go) · `curves_curve_red_shadows` (Rust, C++)                                                     | `number` \| `null`                                 |          | Red Curve Shadows [range -100..100].                                                                                                         |
| `highDynamicRange` (TypeScript, WebAssembly, Java, Python) · `HighDynamicRange` (C#, Go) · `high_dynamic_range` (Rust, C++)                                                                     | `boolean` \| `null`                                |          | High Dynamic Range.                                                                                                                          |
| `hslSecondaryCorrectionContrast` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryCorrectionContrast` (C#, Go) · `hsl_secondary_correction_contrast` (Rust, C++)                          | `number` \| `null`                                 |          | Contrast [range -150..150].                                                                                                                  |
| `hslSecondaryCorrectionCorrectionWheel` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryCorrectionCorrectionWheel` (C#, Go) · `hsl_secondary_correction_correction_wheel` (Rust, C++)    | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Correction.                                                                                                                                  |
| `hslSecondaryCorrectionSaturation` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryCorrectionSaturation` (C#, Go) · `hsl_secondary_correction_saturation` (Rust, C++)                    | `number` \| `null`                                 |          | Saturation [range 0..300].                                                                                                                   |
| `hslSecondaryCorrectionSharpen` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryCorrectionSharpen` (C#, Go) · `hsl_secondary_correction_sharpen` (Rust, C++)                             | `number` \| `null`                                 |          | Sharpen [range -100..100].                                                                                                                   |
| `hslSecondaryCorrectionTemperature` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryCorrectionTemperature` (C#, Go) · `hsl_secondary_correction_temperature` (Rust, C++)                 | `number` \| `null`                                 |          | Temperature [range -300..300].                                                                                                               |
| `hslSecondaryCorrectionTint` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryCorrectionTint` (C#, Go) · `hsl_secondary_correction_tint` (Rust, C++)                                      | `number` \| `null`                                 |          | Tint [range -300..300].                                                                                                                      |
| `hslSecondaryKeyHueCenter` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyHueCenter` (C#, Go) · `hsl_secondary_key_hue_center` (Rust, C++)                                           | `number` \| `null`                                 |          | Hue Center.                                                                                                                                  |
| `hslSecondaryKeyHueEnabled` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyHueEnabled` (C#, Go) · `hsl_secondary_key_hue_enabled` (Rust, C++)                                        | `boolean` \| `null`                                |          | H.                                                                                                                                           |
| `hslSecondaryKeyHueRange` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyHueRange` (C#, Go) · `hsl_secondary_key_hue_range` (Rust, C++)                                              | `number` \| `null`                                 |          | Hue Range [range 0..180].                                                                                                                    |
| `hslSecondaryKeyHueSoftness` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyHueSoftness` (C#, Go) · `hsl_secondary_key_hue_softness` (Rust, C++)                                     | `number` \| `null`                                 |          | Hue Softness [range 0..180].                                                                                                                 |
| `hslSecondaryKeyInvertMask` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyInvertMask` (C#, Go) · `hsl_secondary_key_invert_mask` (Rust, C++)                                        | `boolean` \| `null`                                |          | Invert Mask.                                                                                                                                 |
| `hslSecondaryKeyLightnessEnabled` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyLightnessEnabled` (C#, Go) · `hsl_secondary_key_lightness_enabled` (Rust, C++)                      | `boolean` \| `null`                                |          | L.                                                                                                                                           |
| `hslSecondaryKeyLightnessHigh` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyLightnessHigh` (C#, Go) · `hsl_secondary_key_lightness_high` (Rust, C++)                               | `number` \| `null`                                 |          | Lightness High [range 0..100].                                                                                                               |
| `hslSecondaryKeyLightnessLow` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyLightnessLow` (C#, Go) · `hsl_secondary_key_lightness_low` (Rust, C++)                                  | `number` \| `null`                                 |          | Lightness Low [range 0..100].                                                                                                                |
| `hslSecondaryKeyLightnessSoftness` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyLightnessSoftness` (C#, Go) · `hsl_secondary_key_lightness_softness` (Rust, C++)                   | `number` \| `null`                                 |          | Lightness Softness [range 0..100].                                                                                                           |
| `hslSecondaryKeyMaskStyle` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyMaskStyle` (C#, Go) · `hsl_secondary_key_mask_style` (Rust, C++)                                           | `integer` \| `null`                                |          | Mask Style (0: Color/Gray, 1: Color/Black, 2: White/Black).                                                                                  |
| `hslSecondaryKeySaturationEnabled` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeySaturationEnabled` (C#, Go) · `hsl_secondary_key_saturation_enabled` (Rust, C++)                   | `boolean` \| `null`                                |          | S.                                                                                                                                           |
| `hslSecondaryKeySaturationHigh` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeySaturationHigh` (C#, Go) · `hsl_secondary_key_saturation_high` (Rust, C++)                            | `number` \| `null`                                 |          | Saturation High [range 0..100].                                                                                                              |
| `hslSecondaryKeySaturationLow` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeySaturationLow` (C#, Go) · `hsl_secondary_key_saturation_low` (Rust, C++)                               | `number` \| `null`                                 |          | Saturation Low [range 0..100].                                                                                                               |
| `hslSecondaryKeySaturationSoftness` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeySaturationSoftness` (C#, Go) · `hsl_secondary_key_saturation_softness` (Rust, C++)                | `number` \| `null`                                 |          | Saturation Softness [range 0..100].                                                                                                          |
| `hslSecondaryKeyShowMask` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryKeyShowMask` (C#, Go) · `hsl_secondary_key_show_mask` (Rust, C++)                                              | `boolean` \| `null`                                |          | Show Mask.                                                                                                                                   |
| `hslSecondaryRefineBlur` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryRefineBlur` (C#, Go) · `hsl_secondary_refine_blur` (Rust, C++)                                                  | `number` \| `null`                                 |          | Blur [range 0..1000].                                                                                                                        |
| `hslSecondaryRefineDenoise` (TypeScript, WebAssembly, Java, Python) · `HslSecondaryRefineDenoise` (C#, Go) · `hsl_secondary_refine_denoise` (Rust, C++)                                         | `number` \| `null`                                 |          | Denoise [range 0..100].                                                                                                                      |
| `vignetteVignetteAmount` (TypeScript, WebAssembly, Java, Python) · `VignetteVignetteAmount` (C#, Go) · `vignette_vignette_amount` (Rust, C++)                                                   | `number` \| `null`                                 |          | Amount [range -5..5].                                                                                                                        |
| `vignetteVignetteFeather` (TypeScript, WebAssembly, Java, Python) · `VignetteVignetteFeather` (C#, Go) · `vignette_vignette_feather` (Rust, C++)                                                | `number` \| `null`                                 |          | Feather [range 0..100].                                                                                                                      |
| `vignetteVignetteMidpoint` (TypeScript, WebAssembly, Java, Python) · `VignetteVignetteMidpoint` (C#, Go) · `vignette_vignette_midpoint` (Rust, C++)                                             | `number` \| `null`                                 |          | Midpoint [range 0..100].                                                                                                                     |
| `vignetteVignetteRoundness` (TypeScript, WebAssembly, Java, Python) · `VignetteVignetteRoundness` (C#, Go) · `vignette_vignette_roundness` (Rust, C++)                                          | `number` \| `null`                                 |          | Roundness [range -100..100].                                                                                                                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorLink {#createColorLink}

Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createColorLink(
    sourceLayer,
    sampleSource,
    clip,
    stencilOriginalAlpha,
    opacity,
    blendingMode
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createColorLink(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateColorLink(sourceLayer, sampleSource, clip, stencilOriginalAlpha, opacity, blendingMode);
```

```java [Java]
var result = ColorCorrectionEffects.createColorLink(sourceLayer, sampleSource, clip, stencilOriginalAlpha, opacity, blendingMode);
```

```python [Python]
result = ColorCorrectionEffects.create_color_link(sourceLayer, sampleSource, clip, stencilOriginalAlpha, opacity, blendingMode)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateColorLink(ctx, options.CreateColorLinkOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_color_link(CreateColorLinkOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_color_link(source_layer, sample_source, clip, stencil_original_alpha, opacity, blending_mode);
```

:::

**Parameters** (the fields of `CreateColorLinkOptions`)

| Name                                                                                                                                    | Type                | Required | Description                                                                                                                                                                    |
| --------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                          | `integer` \| `null` |          | Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Hue, 11: Color, 12: Luminosity). |
| `clip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clip` (C#, Go)                                                             | `number` \| `null`  |          | Clip [range 0..100].                                                                                                                                                           |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                       | `number` \| `null`  |          | Opacity [range 0..100].                                                                                                                                                        |
| `sampleSource` (TypeScript, WebAssembly, Java, Python) · `SampleSource` (C#, Go) · `sample_source` (Rust, C++)                          | `integer` \| `null` |          | Sample (0: Average, 1: Median, 2: Brightest, 3: Darkest, 4: Max RGB, 5: Min RGB, 6: Average Alpha, 7: Median Alpha, 8: Max Alpha, 9: Min Alpha).                               |
| `sourceLayer` (TypeScript, WebAssembly, Java, Python) · `SourceLayer` (C#, Go) · `source_layer` (Rust, C++)                             | `integer` \| `null` |          | Source Layer.                                                                                                                                                                  |
| `stencilOriginalAlpha` (TypeScript, WebAssembly, Java, Python) · `StencilOriginalAlpha` (C#, Go) · `stencil_original_alpha` (Rust, C++) | `boolean` \| `null` |          | Stencil Original Alpha.                                                                                                                                                        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorNeutralizer {#createColorNeutralizer}

Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createColorNeutralizer(
    shadowsUnbalance,
    shadowsBalance,
    midtonesUnbalance,
    midtonesBalance,
    highlightsUnbalance,
    highlightsBalance,
    pinning,
    blendWOriginal,
    darks,
    brights,
    contrast,
    view
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createColorNeutralizer(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateColorNeutralizer(shadowsUnbalance, shadowsBalance, midtonesUnbalance, midtonesBalance, highlightsUnbalance, highlightsBalance, pinning, blendWOriginal, darks, brights, contrast, view);
```

```java [Java]
var result = ColorCorrectionEffects.createColorNeutralizer(shadowsUnbalance, shadowsBalance, midtonesUnbalance, midtonesBalance, highlightsUnbalance, highlightsBalance, pinning, blendWOriginal, darks, brights, contrast, view);
```

```python [Python]
result = ColorCorrectionEffects.create_color_neutralizer(shadowsUnbalance, shadowsBalance, midtonesUnbalance, midtonesBalance, highlightsUnbalance, highlightsBalance, pinning, blendWOriginal, darks, brights, contrast, view)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateColorNeutralizer(ctx, options.CreateColorNeutralizerOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_color_neutralizer(CreateColorNeutralizerOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_color_neutralizer(shadows_unbalance, shadows_balance, midtones_unbalance, midtones_balance, highlights_unbalance, highlights_balance, pinning, blend_w_original, darks, brights, contrast, view);
```

:::

**Parameters** (the fields of `CreateColorNeutralizerOptions`)

| Name                                                                                                                                | Type                                               | Required | Description                            |
| ----------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------- |
| `blendWOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWOriginal` (C#, Go) · `blend_w_original` (Rust, C++)               | `number` \| `null`                                 |          | Blend w. Original [range 0..100].      |
| `brights` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brights` (C#, Go)                                                   | `number` \| `null`                                 |          | Brights [range -100..100].             |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                                                 | `number` \| `null`                                 |          | Contrast [range -100..100].            |
| `darks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Darks` (C#, Go)                                                       | `number` \| `null`                                 |          | Darks [range -100..100].               |
| `highlightsBalance` (TypeScript, WebAssembly, Java, Python) · `HighlightsBalance` (C#, Go) · `highlights_balance` (Rust, C++)       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Highlights Balance.                    |
| `highlightsUnbalance` (TypeScript, WebAssembly, Java, Python) · `HighlightsUnbalance` (C#, Go) · `highlights_unbalance` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Highlights Unbalance.                  |
| `midtonesBalance` (TypeScript, WebAssembly, Java, Python) · `MidtonesBalance` (C#, Go) · `midtones_balance` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Midtones Balance.                      |
| `midtonesUnbalance` (TypeScript, WebAssembly, Java, Python) · `MidtonesUnbalance` (C#, Go) · `midtones_unbalance` (Rust, C++)       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Midtones Unbalance.                    |
| `pinning` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pinning` (C#, Go)                                                   | `number` \| `null`                                 |          | Pinning [range 0..100].                |
| `shadowsBalance` (TypeScript, WebAssembly, Java, Python) · `ShadowsBalance` (C#, Go) · `shadows_balance` (Rust, C++)                | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Shadows Balance.                       |
| `shadowsUnbalance` (TypeScript, WebAssembly, Java, Python) · `ShadowsUnbalance` (C#, Go) · `shadows_unbalance` (Rust, C++)          | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Shadows Unbalance.                     |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                         | `integer` \| `null`                                |          | View (0: Final Output, 1: Correction). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorStabilizer {#createColorStabilizer}

Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createColorStabilizer(
    referenceFrame,
    stabilize,
    blackPoint,
    midPoint,
    whitePoint,
    sampleSize
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createColorStabilizer(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateColorStabilizer(referenceFrame, stabilize, blackPoint, midPoint, whitePoint, sampleSize);
```

```java [Java]
var result = ColorCorrectionEffects.createColorStabilizer(referenceFrame, stabilize, blackPoint, midPoint, whitePoint, sampleSize);
```

```python [Python]
result = ColorCorrectionEffects.create_color_stabilizer(referenceFrame, stabilize, blackPoint, midPoint, whitePoint, sampleSize)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateColorStabilizer(ctx, options.CreateColorStabilizerOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_color_stabilizer(CreateColorStabilizerOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_color_stabilizer(reference_frame, stabilize, black_point, mid_point, white_point, sample_size);
```

:::

**Parameters** (the fields of `CreateColorStabilizerOptions`)

| Name                                                                                                                 | Type                                                 | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------ |
| `blackPoint` (TypeScript, WebAssembly, Java, Python) · `BlackPoint` (C#, Go) · `black_point` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Black Point.                                     |
| `midPoint` (TypeScript, WebAssembly, Java, Python) · `MidPoint` (C#, Go) · `mid_point` (Rust, C++)                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Mid Point.                                       |
| `referenceFrame` (TypeScript, WebAssembly, Java, Python) · `ReferenceFrame` (C#, Go) · `reference_frame` (Rust, C++) | `number` \| `null`                                   |          | Reference Frame (s) [range -100000..100000].     |
| `sampleSize` (TypeScript, WebAssembly, Java, Python) · `SampleSize` (C#, Go) · `sample_size` (Rust, C++)             | `number` \| `null`                                   |          | Sample Size [range 1..100].                      |
| `stabilize` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stabilize` (C#, Go)                                | `integer` \| `null`                                  |          | Stabilize (0: Brightness, 1: Levels, 2: Curves). |
| `whitePoint` (TypeScript, WebAssembly, Java, Python) · `WhitePoint` (C#, Go) · `white_point` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | White Point.                                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createConvolutionKernel {#createConvolutionKernel}

Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createConvolutionKernel(
    k1,
    k2,
    k3,
    k4,
    k5,
    k6,
    k7,
    k8,
    k9,
    scale,
    offset,
    absolute,
    blendWithOriginal
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createConvolutionKernel(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateConvolutionKernel(k1, k2, k3, k4, k5, k6, k7, k8, k9, scale, offset, absolute, blendWithOriginal);
```

```java [Java]
var result = ColorCorrectionEffects.createConvolutionKernel(k1, k2, k3, k4, k5, k6, k7, k8, k9, scale, offset, absolute, blendWithOriginal);
```

```python [Python]
result = ColorCorrectionEffects.create_convolution_kernel(k1, k2, k3, k4, k5, k6, k7, k8, k9, scale, offset, absolute, blendWithOriginal)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateConvolutionKernel(ctx, options.CreateConvolutionKernelOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_convolution_kernel(CreateConvolutionKernelOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_convolution_kernel(k1, k2, k3, k4, k5, k6, k7, k8, k9, scale, offset, absolute, blend_with_original);
```

:::

**Parameters** (the fields of `CreateConvolutionKernelOptions`)

| Name                                                                                                                           | Type                | Required | Description                       |
| ------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | --------------------------------- |
| `absolute` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Absolute` (C#, Go)                                            | `boolean` \| `null` |          | Absolute Value.                   |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++) | `number` \| `null`  |          | Blend w. Original [range 0..100]. |
| `k1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K1` (C#, Go)                                                        | `number` \| `null`  |          | Top Left [range -100..100].       |
| `k2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K2` (C#, Go)                                                        | `number` \| `null`  |          | Top [range -100..100].            |
| `k3` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K3` (C#, Go)                                                        | `number` \| `null`  |          | Top Right [range -100..100].      |
| `k4` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K4` (C#, Go)                                                        | `number` \| `null`  |          | Left [range -100..100].           |
| `k5` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K5` (C#, Go)                                                        | `number` \| `null`  |          | Center [range -100..100].         |
| `k6` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K6` (C#, Go)                                                        | `number` \| `null`  |          | Right [range -100..100].          |
| `k7` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K7` (C#, Go)                                                        | `number` \| `null`  |          | Bottom Left [range -100..100].    |
| `k8` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K8` (C#, Go)                                                        | `number` \| `null`  |          | Bottom [range -100..100].         |
| `k9` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `K9` (C#, Go)                                                        | `number` \| `null`  |          | Bottom Right [range -100..100].   |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)                                                | `number` \| `null`  |          | Offset [range -1..1].             |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                  | `number` \| `null`  |          | Scale [range -100..100].          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCurves {#createCurves}

Create a configured `Curves` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createCurves();
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createCurves();
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateCurves();
```

```java [Java]
var result = ColorCorrectionEffects.createCurves();
```

```python [Python]
result = ColorCorrectionEffects.create_curves()
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateCurves(ctx)
```

```rust [Rust]
let result = ColorCorrectionEffects::create_curves()?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_curves();
```

:::

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createEqualize {#createEqualize}

Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createEqualize(style, amount);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createEqualize(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateEqualize(style, amount);
```

```java [Java]
var result = ColorCorrectionEffects.createEqualize(style, amount);
```

```python [Python]
result = ColorCorrectionEffects.create_equalize(style, amount)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateEqualize(ctx, options.CreateEqualizeOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_equalize(CreateEqualizeOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_equalize(style, amount);
```

:::

**Parameters** (the fields of `CreateEqualizeOptions`)

| Name                                                                            | Type                | Required | Description                                           |
| ------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null`  |          | Amount to Equalize [range 0..100].                    |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)   | `integer` \| `null` |          | Equalize (0: RGB, 1: Brightness, 2: Photoshop Style). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createExposure {#createExposure}

Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createExposure(
    channels,
    masterExposure,
    masterOffset,
    masterGamma,
    redRedExposure,
    redRedOffset,
    redRedGamma,
    greenGreenExposure,
    greenGreenOffset,
    greenGreenGamma,
    blueBlueExposure,
    blueBlueOffset,
    blueBlueGamma,
    bypassLinearLight
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createExposure(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateExposure(channels, masterExposure, masterOffset, masterGamma, redRedExposure, redRedOffset, redRedGamma, greenGreenExposure, greenGreenOffset, greenGreenGamma, blueBlueExposure, blueBlueOffset, blueBlueGamma, bypassLinearLight);
```

```java [Java]
var result = ColorCorrectionEffects.createExposure(channels, masterExposure, masterOffset, masterGamma, redRedExposure, redRedOffset, redRedGamma, greenGreenExposure, greenGreenOffset, greenGreenGamma, blueBlueExposure, blueBlueOffset, blueBlueGamma, bypassLinearLight);
```

```python [Python]
result = ColorCorrectionEffects.create_exposure(channels, masterExposure, masterOffset, masterGamma, redRedExposure, redRedOffset, redRedGamma, greenGreenExposure, greenGreenOffset, greenGreenGamma, blueBlueExposure, blueBlueOffset, blueBlueGamma, bypassLinearLight)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateExposure(ctx, options.CreateExposureOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_exposure(CreateExposureOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_exposure(channels, master_exposure, master_offset, master_gamma, red_red_exposure, red_red_offset, red_red_gamma, green_green_exposure, green_green_offset, green_green_gamma, blue_blue_exposure, blue_blue_offset, blue_blue_gamma, bypass_linear_light);
```

:::

**Parameters** (the fields of `CreateExposureOptions`)

| Name                                                                                                                              | Type                | Required | Description                                   |
| --------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------- |
| `blueBlueExposure` (TypeScript, WebAssembly, Java, Python) · `BlueBlueExposure` (C#, Go) · `blue_blue_exposure` (Rust, C++)       | `number` \| `null`  |          | Exposure [range -100..100].                   |
| `blueBlueGamma` (TypeScript, WebAssembly, Java, Python) · `BlueBlueGamma` (C#, Go) · `blue_blue_gamma` (Rust, C++)                | `number` \| `null`  |          | Gamma Correction [range 0.1..10].             |
| `blueBlueOffset` (TypeScript, WebAssembly, Java, Python) · `BlueBlueOffset` (C#, Go) · `blue_blue_offset` (Rust, C++)             | `number` \| `null`  |          | Offset [range -2..2].                         |
| `bypassLinearLight` (TypeScript, WebAssembly, Java, Python) · `BypassLinearLight` (C#, Go) · `bypass_linear_light` (Rust, C++)    | `boolean` \| `null` |          | Bypass Linear Light Conversion.               |
| `channels` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channels` (C#, Go)                                               | `integer` \| `null` |          | Channels (0: Master, 1: Individual Channels). |
| `greenGreenExposure` (TypeScript, WebAssembly, Java, Python) · `GreenGreenExposure` (C#, Go) · `green_green_exposure` (Rust, C++) | `number` \| `null`  |          | Exposure [range -100..100].                   |
| `greenGreenGamma` (TypeScript, WebAssembly, Java, Python) · `GreenGreenGamma` (C#, Go) · `green_green_gamma` (Rust, C++)          | `number` \| `null`  |          | Gamma Correction [range 0.1..10].             |
| `greenGreenOffset` (TypeScript, WebAssembly, Java, Python) · `GreenGreenOffset` (C#, Go) · `green_green_offset` (Rust, C++)       | `number` \| `null`  |          | Offset [range -2..2].                         |
| `masterExposure` (TypeScript, WebAssembly, Java, Python) · `MasterExposure` (C#, Go) · `master_exposure` (Rust, C++)              | `number` \| `null`  |          | Exposure [range -100..100].                   |
| `masterGamma` (TypeScript, WebAssembly, Java, Python) · `MasterGamma` (C#, Go) · `master_gamma` (Rust, C++)                       | `number` \| `null`  |          | Gamma Correction [range 0.1..10].             |
| `masterOffset` (TypeScript, WebAssembly, Java, Python) · `MasterOffset` (C#, Go) · `master_offset` (Rust, C++)                    | `number` \| `null`  |          | Offset [range -2..2].                         |
| `redRedExposure` (TypeScript, WebAssembly, Java, Python) · `RedRedExposure` (C#, Go) · `red_red_exposure` (Rust, C++)             | `number` \| `null`  |          | Exposure [range -100..100].                   |
| `redRedGamma` (TypeScript, WebAssembly, Java, Python) · `RedRedGamma` (C#, Go) · `red_red_gamma` (Rust, C++)                      | `number` \| `null`  |          | Gamma Correction [range 0.1..10].             |
| `redRedOffset` (TypeScript, WebAssembly, Java, Python) · `RedRedOffset` (C#, Go) · `red_red_offset` (Rust, C++)                   | `number` \| `null`  |          | Offset [range -2..2].                         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGammaPedestalGain {#createGammaPedestalGain}

Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createGammaPedestalGain(
    blackStretch,
    redGamma,
    redPedestal,
    redGain,
    greenGamma,
    greenPedestal,
    greenGain,
    blueGamma,
    bluePedestal,
    blueGain
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createGammaPedestalGain(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateGammaPedestalGain(blackStretch, redGamma, redPedestal, redGain, greenGamma, greenPedestal, greenGain, blueGamma, bluePedestal, blueGain);
```

```java [Java]
var result = ColorCorrectionEffects.createGammaPedestalGain(blackStretch, redGamma, redPedestal, redGain, greenGamma, greenPedestal, greenGain, blueGamma, bluePedestal, blueGain);
```

```python [Python]
result = ColorCorrectionEffects.create_gamma_pedestal_gain(blackStretch, redGamma, redPedestal, redGain, greenGamma, greenPedestal, greenGain, blueGamma, bluePedestal, blueGain)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateGammaPedestalGain(ctx, options.CreateGammaPedestalGainOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_gamma_pedestal_gain(CreateGammaPedestalGainOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_gamma_pedestal_gain(black_stretch, red_gamma, red_pedestal, red_gain, green_gamma, green_pedestal, green_gain, blue_gamma, blue_pedestal, blue_gain);
```

:::

**Parameters** (the fields of `CreateGammaPedestalGainOptions`)

| Name                                                                                                              | Type               | Required | Description                   |
| ----------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------- |
| `blackStretch` (TypeScript, WebAssembly, Java, Python) · `BlackStretch` (C#, Go) · `black_stretch` (Rust, C++)    | `number` \| `null` |          | Black Stretch [range 0..4].   |
| `blueGain` (TypeScript, WebAssembly, Java, Python) · `BlueGain` (C#, Go) · `blue_gain` (Rust, C++)                | `number` \| `null` |          | Blue Gain [range 0..4].       |
| `blueGamma` (TypeScript, WebAssembly, Java, Python) · `BlueGamma` (C#, Go) · `blue_gamma` (Rust, C++)             | `number` \| `null` |          | Blue Gamma [range 0.1..10].   |
| `bluePedestal` (TypeScript, WebAssembly, Java, Python) · `BluePedestal` (C#, Go) · `blue_pedestal` (Rust, C++)    | `number` \| `null` |          | Blue Pedestal [range -2..2].  |
| `greenGain` (TypeScript, WebAssembly, Java, Python) · `GreenGain` (C#, Go) · `green_gain` (Rust, C++)             | `number` \| `null` |          | Green Gain [range 0..4].      |
| `greenGamma` (TypeScript, WebAssembly, Java, Python) · `GreenGamma` (C#, Go) · `green_gamma` (Rust, C++)          | `number` \| `null` |          | Green Gamma [range 0.1..10].  |
| `greenPedestal` (TypeScript, WebAssembly, Java, Python) · `GreenPedestal` (C#, Go) · `green_pedestal` (Rust, C++) | `number` \| `null` |          | Green Pedestal [range -2..2]. |
| `redGain` (TypeScript, WebAssembly, Java, Python) · `RedGain` (C#, Go) · `red_gain` (Rust, C++)                   | `number` \| `null` |          | Red Gain [range 0..4].        |
| `redGamma` (TypeScript, WebAssembly, Java, Python) · `RedGamma` (C#, Go) · `red_gamma` (Rust, C++)                | `number` \| `null` |          | Red Gamma [range 0.1..10].    |
| `redPedestal` (TypeScript, WebAssembly, Java, Python) · `RedPedestal` (C#, Go) · `red_pedestal` (Rust, C++)       | `number` \| `null` |          | Red Pedestal [range -2..2].   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createHueSaturation {#createHueSaturation}

Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createHueSaturation(
    channelControl,
    hue,
    saturation,
    lightness,
    redsHue,
    redsSaturation,
    redsLightness,
    redsRangeStart,
    redsRangeEnd,
    redsStartFalloff,
    redsEndFalloff,
    yellowsHue,
    yellowsSaturation,
    yellowsLightness,
    yellowsRangeStart,
    yellowsRangeEnd,
    yellowsStartFalloff,
    yellowsEndFalloff,
    greensHue,
    greensSaturation,
    greensLightness,
    greensRangeStart,
    greensRangeEnd,
    greensStartFalloff,
    greensEndFalloff,
    cyansHue,
    cyansSaturation,
    cyansLightness,
    cyansRangeStart,
    cyansRangeEnd,
    cyansStartFalloff,
    cyansEndFalloff,
    bluesHue,
    bluesSaturation,
    bluesLightness,
    bluesRangeStart,
    bluesRangeEnd,
    bluesStartFalloff,
    bluesEndFalloff,
    magentasHue,
    magentasSaturation,
    magentasLightness,
    magentasRangeStart,
    magentasRangeEnd,
    magentasStartFalloff,
    magentasEndFalloff,
    colorize,
    colorizeHue,
    colorizeSaturation,
    colorizeLightness
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createHueSaturation(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateHueSaturation(channelControl, hue, saturation, lightness, redsHue, redsSaturation, redsLightness, redsRangeStart, redsRangeEnd, redsStartFalloff, redsEndFalloff, yellowsHue, yellowsSaturation, yellowsLightness, yellowsRangeStart, yellowsRangeEnd, yellowsStartFalloff, yellowsEndFalloff, greensHue, greensSaturation, greensLightness, greensRangeStart, greensRangeEnd, greensStartFalloff, greensEndFalloff, cyansHue, cyansSaturation, cyansLightness, cyansRangeStart, cyansRangeEnd, cyansStartFalloff, cyansEndFalloff, bluesHue, bluesSaturation, bluesLightness, bluesRangeStart, bluesRangeEnd, bluesStartFalloff, bluesEndFalloff, magentasHue, magentasSaturation, magentasLightness, magentasRangeStart, magentasRangeEnd, magentasStartFalloff, magentasEndFalloff, colorize, colorizeHue, colorizeSaturation, colorizeLightness);
```

```java [Java]
var result = ColorCorrectionEffects.createHueSaturation(channelControl, hue, saturation, lightness, redsHue, redsSaturation, redsLightness, redsRangeStart, redsRangeEnd, redsStartFalloff, redsEndFalloff, yellowsHue, yellowsSaturation, yellowsLightness, yellowsRangeStart, yellowsRangeEnd, yellowsStartFalloff, yellowsEndFalloff, greensHue, greensSaturation, greensLightness, greensRangeStart, greensRangeEnd, greensStartFalloff, greensEndFalloff, cyansHue, cyansSaturation, cyansLightness, cyansRangeStart, cyansRangeEnd, cyansStartFalloff, cyansEndFalloff, bluesHue, bluesSaturation, bluesLightness, bluesRangeStart, bluesRangeEnd, bluesStartFalloff, bluesEndFalloff, magentasHue, magentasSaturation, magentasLightness, magentasRangeStart, magentasRangeEnd, magentasStartFalloff, magentasEndFalloff, colorize, colorizeHue, colorizeSaturation, colorizeLightness);
```

```python [Python]
result = ColorCorrectionEffects.create_hue_saturation(channelControl, hue, saturation, lightness, redsHue, redsSaturation, redsLightness, redsRangeStart, redsRangeEnd, redsStartFalloff, redsEndFalloff, yellowsHue, yellowsSaturation, yellowsLightness, yellowsRangeStart, yellowsRangeEnd, yellowsStartFalloff, yellowsEndFalloff, greensHue, greensSaturation, greensLightness, greensRangeStart, greensRangeEnd, greensStartFalloff, greensEndFalloff, cyansHue, cyansSaturation, cyansLightness, cyansRangeStart, cyansRangeEnd, cyansStartFalloff, cyansEndFalloff, bluesHue, bluesSaturation, bluesLightness, bluesRangeStart, bluesRangeEnd, bluesStartFalloff, bluesEndFalloff, magentasHue, magentasSaturation, magentasLightness, magentasRangeStart, magentasRangeEnd, magentasStartFalloff, magentasEndFalloff, colorize, colorizeHue, colorizeSaturation, colorizeLightness)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateHueSaturation(ctx, options.CreateHueSaturationOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_hue_saturation(CreateHueSaturationOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_hue_saturation(channel_control, hue, saturation, lightness, reds_hue, reds_saturation, reds_lightness, reds_range_start, reds_range_end, reds_start_falloff, reds_end_falloff, yellows_hue, yellows_saturation, yellows_lightness, yellows_range_start, yellows_range_end, yellows_start_falloff, yellows_end_falloff, greens_hue, greens_saturation, greens_lightness, greens_range_start, greens_range_end, greens_start_falloff, greens_end_falloff, cyans_hue, cyans_saturation, cyans_lightness, cyans_range_start, cyans_range_end, cyans_start_falloff, cyans_end_falloff, blues_hue, blues_saturation, blues_lightness, blues_range_start, blues_range_end, blues_start_falloff, blues_end_falloff, magentas_hue, magentas_saturation, magentas_lightness, magentas_range_start, magentas_range_end, magentas_start_falloff, magentas_end_falloff, colorize, colorize_hue, colorize_saturation, colorize_lightness);
```

:::

**Parameters** (the fields of `CreateHueSaturationOptions`)

| Name                                                                                                                                    | Type                | Required | Description                                                                                   |
| --------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------------------------------------- |
| `bluesEndFalloff` (TypeScript, WebAssembly, Java, Python) · `BluesEndFalloff` (C#, Go) · `blues_end_falloff` (Rust, C++)                | `number` \| `null`  |          | Blue End Falloff [range 0..180].                                                              |
| `bluesHue` (TypeScript, WebAssembly, Java, Python) · `BluesHue` (C#, Go) · `blues_hue` (Rust, C++)                                      | `number` \| `null`  |          | Blue Hue.                                                                                     |
| `bluesLightness` (TypeScript, WebAssembly, Java, Python) · `BluesLightness` (C#, Go) · `blues_lightness` (Rust, C++)                    | `number` \| `null`  |          | Blue Lightness [range -100..100].                                                             |
| `bluesRangeEnd` (TypeScript, WebAssembly, Java, Python) · `BluesRangeEnd` (C#, Go) · `blues_range_end` (Rust, C++)                      | `number` \| `null`  |          | Blue Range End [range -360..720].                                                             |
| `bluesRangeStart` (TypeScript, WebAssembly, Java, Python) · `BluesRangeStart` (C#, Go) · `blues_range_start` (Rust, C++)                | `number` \| `null`  |          | Blue Range Start [range -360..720].                                                           |
| `bluesSaturation` (TypeScript, WebAssembly, Java, Python) · `BluesSaturation` (C#, Go) · `blues_saturation` (Rust, C++)                 | `number` \| `null`  |          | Blue Saturation [range -100..100].                                                            |
| `bluesStartFalloff` (TypeScript, WebAssembly, Java, Python) · `BluesStartFalloff` (C#, Go) · `blues_start_falloff` (Rust, C++)          | `number` \| `null`  |          | Blue Start Falloff [range 0..180].                                                            |
| `channelControl` (TypeScript, WebAssembly, Java, Python) · `ChannelControl` (C#, Go) · `channel_control` (Rust, C++)                    | `integer` \| `null` |          | Channel Control (0: Master, 1: Reds, 2: Yellows, 3: Greens, 4: Cyans, 5: Blues, 6: Magentas). |
| `colorize` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Colorize` (C#, Go)                                                     | `boolean` \| `null` |          | Colorize.                                                                                     |
| `colorizeHue` (TypeScript, WebAssembly, Java, Python) · `ColorizeHue` (C#, Go) · `colorize_hue` (Rust, C++)                             | `number` \| `null`  |          | Colorize Hue.                                                                                 |
| `colorizeLightness` (TypeScript, WebAssembly, Java, Python) · `ColorizeLightness` (C#, Go) · `colorize_lightness` (Rust, C++)           | `number` \| `null`  |          | Colorize Lightness [range -100..100].                                                         |
| `colorizeSaturation` (TypeScript, WebAssembly, Java, Python) · `ColorizeSaturation` (C#, Go) · `colorize_saturation` (Rust, C++)        | `number` \| `null`  |          | Colorize Saturation [range 0..100].                                                           |
| `cyansEndFalloff` (TypeScript, WebAssembly, Java, Python) · `CyansEndFalloff` (C#, Go) · `cyans_end_falloff` (Rust, C++)                | `number` \| `null`  |          | Cyan End Falloff [range 0..180].                                                              |
| `cyansHue` (TypeScript, WebAssembly, Java, Python) · `CyansHue` (C#, Go) · `cyans_hue` (Rust, C++)                                      | `number` \| `null`  |          | Cyan Hue.                                                                                     |
| `cyansLightness` (TypeScript, WebAssembly, Java, Python) · `CyansLightness` (C#, Go) · `cyans_lightness` (Rust, C++)                    | `number` \| `null`  |          | Cyan Lightness [range -100..100].                                                             |
| `cyansRangeEnd` (TypeScript, WebAssembly, Java, Python) · `CyansRangeEnd` (C#, Go) · `cyans_range_end` (Rust, C++)                      | `number` \| `null`  |          | Cyan Range End [range -360..720].                                                             |
| `cyansRangeStart` (TypeScript, WebAssembly, Java, Python) · `CyansRangeStart` (C#, Go) · `cyans_range_start` (Rust, C++)                | `number` \| `null`  |          | Cyan Range Start [range -360..720].                                                           |
| `cyansSaturation` (TypeScript, WebAssembly, Java, Python) · `CyansSaturation` (C#, Go) · `cyans_saturation` (Rust, C++)                 | `number` \| `null`  |          | Cyan Saturation [range -100..100].                                                            |
| `cyansStartFalloff` (TypeScript, WebAssembly, Java, Python) · `CyansStartFalloff` (C#, Go) · `cyans_start_falloff` (Rust, C++)          | `number` \| `null`  |          | Cyan Start Falloff [range 0..180].                                                            |
| `greensEndFalloff` (TypeScript, WebAssembly, Java, Python) · `GreensEndFalloff` (C#, Go) · `greens_end_falloff` (Rust, C++)             | `number` \| `null`  |          | Green End Falloff [range 0..180].                                                             |
| `greensHue` (TypeScript, WebAssembly, Java, Python) · `GreensHue` (C#, Go) · `greens_hue` (Rust, C++)                                   | `number` \| `null`  |          | Green Hue.                                                                                    |
| `greensLightness` (TypeScript, WebAssembly, Java, Python) · `GreensLightness` (C#, Go) · `greens_lightness` (Rust, C++)                 | `number` \| `null`  |          | Green Lightness [range -100..100].                                                            |
| `greensRangeEnd` (TypeScript, WebAssembly, Java, Python) · `GreensRangeEnd` (C#, Go) · `greens_range_end` (Rust, C++)                   | `number` \| `null`  |          | Green Range End [range -360..720].                                                            |
| `greensRangeStart` (TypeScript, WebAssembly, Java, Python) · `GreensRangeStart` (C#, Go) · `greens_range_start` (Rust, C++)             | `number` \| `null`  |          | Green Range Start [range -360..720].                                                          |
| `greensSaturation` (TypeScript, WebAssembly, Java, Python) · `GreensSaturation` (C#, Go) · `greens_saturation` (Rust, C++)              | `number` \| `null`  |          | Green Saturation [range -100..100].                                                           |
| `greensStartFalloff` (TypeScript, WebAssembly, Java, Python) · `GreensStartFalloff` (C#, Go) · `greens_start_falloff` (Rust, C++)       | `number` \| `null`  |          | Green Start Falloff [range 0..180].                                                           |
| `hue` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hue` (C#, Go)                                                               | `number` \| `null`  |          | Master Hue.                                                                                   |
| `lightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lightness` (C#, Go)                                                   | `number` \| `null`  |          | Master Lightness [range -100..100].                                                           |
| `magentasEndFalloff` (TypeScript, WebAssembly, Java, Python) · `MagentasEndFalloff` (C#, Go) · `magentas_end_falloff` (Rust, C++)       | `number` \| `null`  |          | Magenta End Falloff [range 0..180].                                                           |
| `magentasHue` (TypeScript, WebAssembly, Java, Python) · `MagentasHue` (C#, Go) · `magentas_hue` (Rust, C++)                             | `number` \| `null`  |          | Magenta Hue.                                                                                  |
| `magentasLightness` (TypeScript, WebAssembly, Java, Python) · `MagentasLightness` (C#, Go) · `magentas_lightness` (Rust, C++)           | `number` \| `null`  |          | Magenta Lightness [range -100..100].                                                          |
| `magentasRangeEnd` (TypeScript, WebAssembly, Java, Python) · `MagentasRangeEnd` (C#, Go) · `magentas_range_end` (Rust, C++)             | `number` \| `null`  |          | Magenta Range End [range -360..720].                                                          |
| `magentasRangeStart` (TypeScript, WebAssembly, Java, Python) · `MagentasRangeStart` (C#, Go) · `magentas_range_start` (Rust, C++)       | `number` \| `null`  |          | Magenta Range Start [range -360..720].                                                        |
| `magentasSaturation` (TypeScript, WebAssembly, Java, Python) · `MagentasSaturation` (C#, Go) · `magentas_saturation` (Rust, C++)        | `number` \| `null`  |          | Magenta Saturation [range -100..100].                                                         |
| `magentasStartFalloff` (TypeScript, WebAssembly, Java, Python) · `MagentasStartFalloff` (C#, Go) · `magentas_start_falloff` (Rust, C++) | `number` \| `null`  |          | Magenta Start Falloff [range 0..180].                                                         |
| `redsEndFalloff` (TypeScript, WebAssembly, Java, Python) · `RedsEndFalloff` (C#, Go) · `reds_end_falloff` (Rust, C++)                   | `number` \| `null`  |          | Red End Falloff [range 0..180].                                                               |
| `redsHue` (TypeScript, WebAssembly, Java, Python) · `RedsHue` (C#, Go) · `reds_hue` (Rust, C++)                                         | `number` \| `null`  |          | Red Hue.                                                                                      |
| `redsLightness` (TypeScript, WebAssembly, Java, Python) · `RedsLightness` (C#, Go) · `reds_lightness` (Rust, C++)                       | `number` \| `null`  |          | Red Lightness [range -100..100].                                                              |
| `redsRangeEnd` (TypeScript, WebAssembly, Java, Python) · `RedsRangeEnd` (C#, Go) · `reds_range_end` (Rust, C++)                         | `number` \| `null`  |          | Red Range End [range -360..720].                                                              |
| `redsRangeStart` (TypeScript, WebAssembly, Java, Python) · `RedsRangeStart` (C#, Go) · `reds_range_start` (Rust, C++)                   | `number` \| `null`  |          | Red Range Start [range -360..720].                                                            |
| `redsSaturation` (TypeScript, WebAssembly, Java, Python) · `RedsSaturation` (C#, Go) · `reds_saturation` (Rust, C++)                    | `number` \| `null`  |          | Red Saturation [range -100..100].                                                             |
| `redsStartFalloff` (TypeScript, WebAssembly, Java, Python) · `RedsStartFalloff` (C#, Go) · `reds_start_falloff` (Rust, C++)             | `number` \| `null`  |          | Red Start Falloff [range 0..180].                                                             |
| `saturation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Saturation` (C#, Go)                                                 | `number` \| `null`  |          | Master Saturation [range -100..100].                                                          |
| `yellowsEndFalloff` (TypeScript, WebAssembly, Java, Python) · `YellowsEndFalloff` (C#, Go) · `yellows_end_falloff` (Rust, C++)          | `number` \| `null`  |          | Yellow End Falloff [range 0..180].                                                            |
| `yellowsHue` (TypeScript, WebAssembly, Java, Python) · `YellowsHue` (C#, Go) · `yellows_hue` (Rust, C++)                                | `number` \| `null`  |          | Yellow Hue.                                                                                   |
| `yellowsLightness` (TypeScript, WebAssembly, Java, Python) · `YellowsLightness` (C#, Go) · `yellows_lightness` (Rust, C++)              | `number` \| `null`  |          | Yellow Lightness [range -100..100].                                                           |
| `yellowsRangeEnd` (TypeScript, WebAssembly, Java, Python) · `YellowsRangeEnd` (C#, Go) · `yellows_range_end` (Rust, C++)                | `number` \| `null`  |          | Yellow Range End [range -360..720].                                                           |
| `yellowsRangeStart` (TypeScript, WebAssembly, Java, Python) · `YellowsRangeStart` (C#, Go) · `yellows_range_start` (Rust, C++)          | `number` \| `null`  |          | Yellow Range Start [range -360..720].                                                         |
| `yellowsSaturation` (TypeScript, WebAssembly, Java, Python) · `YellowsSaturation` (C#, Go) · `yellows_saturation` (Rust, C++)           | `number` \| `null`  |          | Yellow Saturation [range -100..100].                                                          |
| `yellowsStartFalloff` (TypeScript, WebAssembly, Java, Python) · `YellowsStartFalloff` (C#, Go) · `yellows_start_falloff` (Rust, C++)    | `number` \| `null`  |          | Yellow Start Falloff [range 0..180].                                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLeaveColor {#createLeaveColor}

Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createLeaveColor(
    amount,
    color,
    tolerance,
    edgeSoftness,
    matchColors
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createLeaveColor(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateLeaveColor(amount, color, tolerance, edgeSoftness, matchColors);
```

```java [Java]
var result = ColorCorrectionEffects.createLeaveColor(amount, color, tolerance, edgeSoftness, matchColors);
```

```python [Python]
result = ColorCorrectionEffects.create_leave_color(amount, color, tolerance, edgeSoftness, matchColors)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateLeaveColor(ctx, options.CreateLeaveColorOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_leave_color(CreateLeaveColorOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_leave_color(amount, color, tolerance, edge_softness, match_colors);
```

:::

**Parameters** (the fields of `CreateLeaveColorOptions`)

| Name                                                                                                           | Type                                               | Required | Description                                |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------ |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)                                | `number` \| `null`                                 |          | Amount to Decolor [range 0..100].          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                  | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color To Leave.                            |
| `edgeSoftness` (TypeScript, WebAssembly, Java, Python) · `EdgeSoftness` (C#, Go) · `edge_softness` (Rust, C++) | `number` \| `null`                                 |          | Edge Softness [range 0..100].              |
| `matchColors` (TypeScript, WebAssembly, Java, Python) · `MatchColors` (C#, Go) · `match_colors` (Rust, C++)    | `integer` \| `null`                                |          | Match Colors (0: Using RGB, 1: Using Hue). |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                          | `number` \| `null`                                 |          | Tolerance [range 0..100].                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLevels {#createLevels}

Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createLevels(
    channel,
    inBlack,
    inWhite,
    gamma,
    outBlack,
    outWhite,
    clipToOutputBlack,
    clipToOutputWhite,
    redInBlack,
    redInWhite,
    redGamma,
    redOutBlack,
    redOutWhite,
    redClipToOutputBlack,
    redClipToOutputWhite,
    greenInBlack,
    greenInWhite,
    greenGamma,
    greenOutBlack,
    greenOutWhite,
    greenClipToOutputBlack,
    greenClipToOutputWhite,
    blueInBlack,
    blueInWhite,
    blueGamma,
    blueOutBlack,
    blueOutWhite,
    blueClipToOutputBlack,
    blueClipToOutputWhite,
    alphaInBlack,
    alphaInWhite,
    alphaGamma,
    alphaOutBlack,
    alphaOutWhite,
    alphaClipToOutputBlack,
    alphaClipToOutputWhite
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createLevels(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateLevels(channel, inBlack, inWhite, gamma, outBlack, outWhite, clipToOutputBlack, clipToOutputWhite, redInBlack, redInWhite, redGamma, redOutBlack, redOutWhite, redClipToOutputBlack, redClipToOutputWhite, greenInBlack, greenInWhite, greenGamma, greenOutBlack, greenOutWhite, greenClipToOutputBlack, greenClipToOutputWhite, blueInBlack, blueInWhite, blueGamma, blueOutBlack, blueOutWhite, blueClipToOutputBlack, blueClipToOutputWhite, alphaInBlack, alphaInWhite, alphaGamma, alphaOutBlack, alphaOutWhite, alphaClipToOutputBlack, alphaClipToOutputWhite);
```

```java [Java]
var result = ColorCorrectionEffects.createLevels(channel, inBlack, inWhite, gamma, outBlack, outWhite, clipToOutputBlack, clipToOutputWhite, redInBlack, redInWhite, redGamma, redOutBlack, redOutWhite, redClipToOutputBlack, redClipToOutputWhite, greenInBlack, greenInWhite, greenGamma, greenOutBlack, greenOutWhite, greenClipToOutputBlack, greenClipToOutputWhite, blueInBlack, blueInWhite, blueGamma, blueOutBlack, blueOutWhite, blueClipToOutputBlack, blueClipToOutputWhite, alphaInBlack, alphaInWhite, alphaGamma, alphaOutBlack, alphaOutWhite, alphaClipToOutputBlack, alphaClipToOutputWhite);
```

```python [Python]
result = ColorCorrectionEffects.create_levels(channel, inBlack, inWhite, gamma, outBlack, outWhite, clipToOutputBlack, clipToOutputWhite, redInBlack, redInWhite, redGamma, redOutBlack, redOutWhite, redClipToOutputBlack, redClipToOutputWhite, greenInBlack, greenInWhite, greenGamma, greenOutBlack, greenOutWhite, greenClipToOutputBlack, greenClipToOutputWhite, blueInBlack, blueInWhite, blueGamma, blueOutBlack, blueOutWhite, blueClipToOutputBlack, blueClipToOutputWhite, alphaInBlack, alphaInWhite, alphaGamma, alphaOutBlack, alphaOutWhite, alphaClipToOutputBlack, alphaClipToOutputWhite)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateLevels(ctx, options.CreateLevelsOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_levels(CreateLevelsOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_levels(channel, in_black, in_white, gamma, out_black, out_white, clip_to_output_black, clip_to_output_white, red_in_black, red_in_white, red_gamma, red_out_black, red_out_white, red_clip_to_output_black, red_clip_to_output_white, green_in_black, green_in_white, green_gamma, green_out_black, green_out_white, green_clip_to_output_black, green_clip_to_output_white, blue_in_black, blue_in_white, blue_gamma, blue_out_black, blue_out_white, blue_clip_to_output_black, blue_clip_to_output_white, alpha_in_black, alpha_in_white, alpha_gamma, alpha_out_black, alpha_out_white, alpha_clip_to_output_black, alpha_clip_to_output_white);
```

:::

**Parameters** (the fields of `CreateLevelsOptions`)

| Name                                                                                                                                            | Type                | Required | Description                                                          |
| ----------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------- |
| `alphaClipToOutputBlack` (TypeScript, WebAssembly, Java, Python) · `AlphaClipToOutputBlack` (C#, Go) · `alpha_clip_to_output_black` (Rust, C++) | `integer` \| `null` |          | Alpha Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color). |
| `alphaClipToOutputWhite` (TypeScript, WebAssembly, Java, Python) · `AlphaClipToOutputWhite` (C#, Go) · `alpha_clip_to_output_white` (Rust, C++) | `integer` \| `null` |          | Alpha Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color). |
| `alphaGamma` (TypeScript, WebAssembly, Java, Python) · `AlphaGamma` (C#, Go) · `alpha_gamma` (Rust, C++)                                        | `number` \| `null`  |          | Alpha Gamma [range 0.1..10].                                         |
| `alphaInBlack` (TypeScript, WebAssembly, Java, Python) · `AlphaInBlack` (C#, Go) · `alpha_in_black` (Rust, C++)                                 | `number` \| `null`  |          | Alpha Input Black [range -1..2].                                     |
| `alphaInWhite` (TypeScript, WebAssembly, Java, Python) · `AlphaInWhite` (C#, Go) · `alpha_in_white` (Rust, C++)                                 | `number` \| `null`  |          | Alpha Input White [range -1..2].                                     |
| `alphaOutBlack` (TypeScript, WebAssembly, Java, Python) · `AlphaOutBlack` (C#, Go) · `alpha_out_black` (Rust, C++)                              | `number` \| `null`  |          | Alpha Output Black [range -1..2].                                    |
| `alphaOutWhite` (TypeScript, WebAssembly, Java, Python) · `AlphaOutWhite` (C#, Go) · `alpha_out_white` (Rust, C++)                              | `number` \| `null`  |          | Alpha Output White [range -1..2].                                    |
| `blueClipToOutputBlack` (TypeScript, WebAssembly, Java, Python) · `BlueClipToOutputBlack` (C#, Go) · `blue_clip_to_output_black` (Rust, C++)    | `integer` \| `null` |          | Blue Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).  |
| `blueClipToOutputWhite` (TypeScript, WebAssembly, Java, Python) · `BlueClipToOutputWhite` (C#, Go) · `blue_clip_to_output_white` (Rust, C++)    | `integer` \| `null` |          | Blue Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).  |
| `blueGamma` (TypeScript, WebAssembly, Java, Python) · `BlueGamma` (C#, Go) · `blue_gamma` (Rust, C++)                                           | `number` \| `null`  |          | Blue Gamma [range 0.1..10].                                          |
| `blueInBlack` (TypeScript, WebAssembly, Java, Python) · `BlueInBlack` (C#, Go) · `blue_in_black` (Rust, C++)                                    | `number` \| `null`  |          | Blue Input Black [range -1..2].                                      |
| `blueInWhite` (TypeScript, WebAssembly, Java, Python) · `BlueInWhite` (C#, Go) · `blue_in_white` (Rust, C++)                                    | `number` \| `null`  |          | Blue Input White [range -1..2].                                      |
| `blueOutBlack` (TypeScript, WebAssembly, Java, Python) · `BlueOutBlack` (C#, Go) · `blue_out_black` (Rust, C++)                                 | `number` \| `null`  |          | Blue Output Black [range -1..2].                                     |
| `blueOutWhite` (TypeScript, WebAssembly, Java, Python) · `BlueOutWhite` (C#, Go) · `blue_out_white` (Rust, C++)                                 | `number` \| `null`  |          | Blue Output White [range -1..2].                                     |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                                                               | `integer` \| `null` |          | Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha).               |
| `clipToOutputBlack` (TypeScript, WebAssembly, Java, Python) · `ClipToOutputBlack` (C#, Go) · `clip_to_output_black` (Rust, C++)                 | `integer` \| `null` |          | Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).       |
| `clipToOutputWhite` (TypeScript, WebAssembly, Java, Python) · `ClipToOutputWhite` (C#, Go) · `clip_to_output_white` (Rust, C++)                 | `integer` \| `null` |          | Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).       |
| `gamma` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gamma` (C#, Go)                                                                   | `number` \| `null`  |          | Gamma [range 0.1..10].                                               |
| `greenClipToOutputBlack` (TypeScript, WebAssembly, Java, Python) · `GreenClipToOutputBlack` (C#, Go) · `green_clip_to_output_black` (Rust, C++) | `integer` \| `null` |          | Green Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color). |
| `greenClipToOutputWhite` (TypeScript, WebAssembly, Java, Python) · `GreenClipToOutputWhite` (C#, Go) · `green_clip_to_output_white` (Rust, C++) | `integer` \| `null` |          | Green Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color). |
| `greenGamma` (TypeScript, WebAssembly, Java, Python) · `GreenGamma` (C#, Go) · `green_gamma` (Rust, C++)                                        | `number` \| `null`  |          | Green Gamma [range 0.1..10].                                         |
| `greenInBlack` (TypeScript, WebAssembly, Java, Python) · `GreenInBlack` (C#, Go) · `green_in_black` (Rust, C++)                                 | `number` \| `null`  |          | Green Input Black [range -1..2].                                     |
| `greenInWhite` (TypeScript, WebAssembly, Java, Python) · `GreenInWhite` (C#, Go) · `green_in_white` (Rust, C++)                                 | `number` \| `null`  |          | Green Input White [range -1..2].                                     |
| `greenOutBlack` (TypeScript, WebAssembly, Java, Python) · `GreenOutBlack` (C#, Go) · `green_out_black` (Rust, C++)                              | `number` \| `null`  |          | Green Output Black [range -1..2].                                    |
| `greenOutWhite` (TypeScript, WebAssembly, Java, Python) · `GreenOutWhite` (C#, Go) · `green_out_white` (Rust, C++)                              | `number` \| `null`  |          | Green Output White [range -1..2].                                    |
| `inBlack` (TypeScript, WebAssembly, Java, Python) · `InBlack` (C#, Go) · `in_black` (Rust, C++)                                                 | `number` \| `null`  |          | Input Black [range -1..2].                                           |
| `inWhite` (TypeScript, WebAssembly, Java, Python) · `InWhite` (C#, Go) · `in_white` (Rust, C++)                                                 | `number` \| `null`  |          | Input White [range -1..2].                                           |
| `outBlack` (TypeScript, WebAssembly, Java, Python) · `OutBlack` (C#, Go) · `out_black` (Rust, C++)                                              | `number` \| `null`  |          | Output Black [range -1..2].                                          |
| `outWhite` (TypeScript, WebAssembly, Java, Python) · `OutWhite` (C#, Go) · `out_white` (Rust, C++)                                              | `number` \| `null`  |          | Output White [range -1..2].                                          |
| `redClipToOutputBlack` (TypeScript, WebAssembly, Java, Python) · `RedClipToOutputBlack` (C#, Go) · `red_clip_to_output_black` (Rust, C++)       | `integer` \| `null` |          | Red Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).   |
| `redClipToOutputWhite` (TypeScript, WebAssembly, Java, Python) · `RedClipToOutputWhite` (C#, Go) · `red_clip_to_output_white` (Rust, C++)       | `integer` \| `null` |          | Red Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).   |
| `redGamma` (TypeScript, WebAssembly, Java, Python) · `RedGamma` (C#, Go) · `red_gamma` (Rust, C++)                                              | `number` \| `null`  |          | Red Gamma [range 0.1..10].                                           |
| `redInBlack` (TypeScript, WebAssembly, Java, Python) · `RedInBlack` (C#, Go) · `red_in_black` (Rust, C++)                                       | `number` \| `null`  |          | Red Input Black [range -1..2].                                       |
| `redInWhite` (TypeScript, WebAssembly, Java, Python) · `RedInWhite` (C#, Go) · `red_in_white` (Rust, C++)                                       | `number` \| `null`  |          | Red Input White [range -1..2].                                       |
| `redOutBlack` (TypeScript, WebAssembly, Java, Python) · `RedOutBlack` (C#, Go) · `red_out_black` (Rust, C++)                                    | `number` \| `null`  |          | Red Output Black [range -1..2].                                      |
| `redOutWhite` (TypeScript, WebAssembly, Java, Python) · `RedOutWhite` (C#, Go) · `red_out_white` (Rust, C++)                                    | `number` \| `null`  |          | Red Output White [range -1..2].                                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLevelsIndividualControls {#createLevelsIndividualControls}

Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createLevelsIndividualControls(
    rgbRgbInBlack,
    rgbRgbInWhite,
    rgbRgbGamma,
    rgbRgbOutBlack,
    rgbRgbOutWhite,
    redRedInBlack,
    redRedInWhite,
    redRedGamma,
    redRedOutBlack,
    redRedOutWhite,
    greenGreenInBlack,
    greenGreenInWhite,
    greenGreenGamma,
    greenGreenOutBlack,
    greenGreenOutWhite,
    blueBlueInBlack,
    blueBlueInWhite,
    blueBlueGamma,
    blueBlueOutBlack,
    blueBlueOutWhite,
    alphaAlphaInBlack,
    alphaAlphaInWhite,
    alphaAlphaGamma,
    alphaAlphaOutBlack,
    alphaAlphaOutWhite,
    clipToOutputBlack,
    clipToOutputWhite
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createLevelsIndividualControls(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateLevelsIndividualControls(rgbRgbInBlack, rgbRgbInWhite, rgbRgbGamma, rgbRgbOutBlack, rgbRgbOutWhite, redRedInBlack, redRedInWhite, redRedGamma, redRedOutBlack, redRedOutWhite, greenGreenInBlack, greenGreenInWhite, greenGreenGamma, greenGreenOutBlack, greenGreenOutWhite, blueBlueInBlack, blueBlueInWhite, blueBlueGamma, blueBlueOutBlack, blueBlueOutWhite, alphaAlphaInBlack, alphaAlphaInWhite, alphaAlphaGamma, alphaAlphaOutBlack, alphaAlphaOutWhite, clipToOutputBlack, clipToOutputWhite);
```

```java [Java]
var result = ColorCorrectionEffects.createLevelsIndividualControls(rgbRgbInBlack, rgbRgbInWhite, rgbRgbGamma, rgbRgbOutBlack, rgbRgbOutWhite, redRedInBlack, redRedInWhite, redRedGamma, redRedOutBlack, redRedOutWhite, greenGreenInBlack, greenGreenInWhite, greenGreenGamma, greenGreenOutBlack, greenGreenOutWhite, blueBlueInBlack, blueBlueInWhite, blueBlueGamma, blueBlueOutBlack, blueBlueOutWhite, alphaAlphaInBlack, alphaAlphaInWhite, alphaAlphaGamma, alphaAlphaOutBlack, alphaAlphaOutWhite, clipToOutputBlack, clipToOutputWhite);
```

```python [Python]
result = ColorCorrectionEffects.create_levels_individual_controls(rgbRgbInBlack, rgbRgbInWhite, rgbRgbGamma, rgbRgbOutBlack, rgbRgbOutWhite, redRedInBlack, redRedInWhite, redRedGamma, redRedOutBlack, redRedOutWhite, greenGreenInBlack, greenGreenInWhite, greenGreenGamma, greenGreenOutBlack, greenGreenOutWhite, blueBlueInBlack, blueBlueInWhite, blueBlueGamma, blueBlueOutBlack, blueBlueOutWhite, alphaAlphaInBlack, alphaAlphaInWhite, alphaAlphaGamma, alphaAlphaOutBlack, alphaAlphaOutWhite, clipToOutputBlack, clipToOutputWhite)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateLevelsIndividualControls(ctx, options.CreateLevelsIndividualControlsOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_levels_individual_controls(CreateLevelsIndividualControlsOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_levels_individual_controls(rgb_rgb_in_black, rgb_rgb_in_white, rgb_rgb_gamma, rgb_rgb_out_black, rgb_rgb_out_white, red_red_in_black, red_red_in_white, red_red_gamma, red_red_out_black, red_red_out_white, green_green_in_black, green_green_in_white, green_green_gamma, green_green_out_black, green_green_out_white, blue_blue_in_black, blue_blue_in_white, blue_blue_gamma, blue_blue_out_black, blue_blue_out_white, alpha_alpha_in_black, alpha_alpha_in_white, alpha_alpha_gamma, alpha_alpha_out_black, alpha_alpha_out_white, clip_to_output_black, clip_to_output_white);
```

:::

**Parameters** (the fields of `CreateLevelsIndividualControlsOptions`)

| Name                                                                                                                               | Type                | Required | Description                                                    |
| ---------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------- |
| `alphaAlphaGamma` (TypeScript, WebAssembly, Java, Python) · `AlphaAlphaGamma` (C#, Go) · `alpha_alpha_gamma` (Rust, C++)           | `number` \| `null`  |          | Alpha Gamma [range 0..10].                                     |
| `alphaAlphaInBlack` (TypeScript, WebAssembly, Java, Python) · `AlphaAlphaInBlack` (C#, Go) · `alpha_alpha_in_black` (Rust, C++)    | `number` \| `null`  |          | Alpha Input Black [range -10000..10000].                       |
| `alphaAlphaInWhite` (TypeScript, WebAssembly, Java, Python) · `AlphaAlphaInWhite` (C#, Go) · `alpha_alpha_in_white` (Rust, C++)    | `number` \| `null`  |          | Alpha Input White [range -10000..10000].                       |
| `alphaAlphaOutBlack` (TypeScript, WebAssembly, Java, Python) · `AlphaAlphaOutBlack` (C#, Go) · `alpha_alpha_out_black` (Rust, C++) | `number` \| `null`  |          | Alpha Output Black [range -10000..10000].                      |
| `alphaAlphaOutWhite` (TypeScript, WebAssembly, Java, Python) · `AlphaAlphaOutWhite` (C#, Go) · `alpha_alpha_out_white` (Rust, C++) | `number` \| `null`  |          | Alpha Output White [range -10000..10000].                      |
| `blueBlueGamma` (TypeScript, WebAssembly, Java, Python) · `BlueBlueGamma` (C#, Go) · `blue_blue_gamma` (Rust, C++)                 | `number` \| `null`  |          | Blue Gamma [range 0..10].                                      |
| `blueBlueInBlack` (TypeScript, WebAssembly, Java, Python) · `BlueBlueInBlack` (C#, Go) · `blue_blue_in_black` (Rust, C++)          | `number` \| `null`  |          | Blue Input Black [range -10000..10000].                        |
| `blueBlueInWhite` (TypeScript, WebAssembly, Java, Python) · `BlueBlueInWhite` (C#, Go) · `blue_blue_in_white` (Rust, C++)          | `number` \| `null`  |          | Blue Input White [range -10000..10000].                        |
| `blueBlueOutBlack` (TypeScript, WebAssembly, Java, Python) · `BlueBlueOutBlack` (C#, Go) · `blue_blue_out_black` (Rust, C++)       | `number` \| `null`  |          | Blue Output Black [range -10000..10000].                       |
| `blueBlueOutWhite` (TypeScript, WebAssembly, Java, Python) · `BlueBlueOutWhite` (C#, Go) · `blue_blue_out_white` (Rust, C++)       | `number` \| `null`  |          | Blue Output White [range -10000..10000].                       |
| `clipToOutputBlack` (TypeScript, WebAssembly, Java, Python) · `ClipToOutputBlack` (C#, Go) · `clip_to_output_black` (Rust, C++)    | `integer` \| `null` |          | Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color). |
| `clipToOutputWhite` (TypeScript, WebAssembly, Java, Python) · `ClipToOutputWhite` (C#, Go) · `clip_to_output_white` (Rust, C++)    | `integer` \| `null` |          | Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color). |
| `greenGreenGamma` (TypeScript, WebAssembly, Java, Python) · `GreenGreenGamma` (C#, Go) · `green_green_gamma` (Rust, C++)           | `number` \| `null`  |          | Green Gamma [range 0..10].                                     |
| `greenGreenInBlack` (TypeScript, WebAssembly, Java, Python) · `GreenGreenInBlack` (C#, Go) · `green_green_in_black` (Rust, C++)    | `number` \| `null`  |          | Green Input Black [range -10000..10000].                       |
| `greenGreenInWhite` (TypeScript, WebAssembly, Java, Python) · `GreenGreenInWhite` (C#, Go) · `green_green_in_white` (Rust, C++)    | `number` \| `null`  |          | Green Input White [range -10000..10000].                       |
| `greenGreenOutBlack` (TypeScript, WebAssembly, Java, Python) · `GreenGreenOutBlack` (C#, Go) · `green_green_out_black` (Rust, C++) | `number` \| `null`  |          | Green Output Black [range -10000..10000].                      |
| `greenGreenOutWhite` (TypeScript, WebAssembly, Java, Python) · `GreenGreenOutWhite` (C#, Go) · `green_green_out_white` (Rust, C++) | `number` \| `null`  |          | Green Output White [range -10000..10000].                      |
| `redRedGamma` (TypeScript, WebAssembly, Java, Python) · `RedRedGamma` (C#, Go) · `red_red_gamma` (Rust, C++)                       | `number` \| `null`  |          | Red Gamma [range 0..10].                                       |
| `redRedInBlack` (TypeScript, WebAssembly, Java, Python) · `RedRedInBlack` (C#, Go) · `red_red_in_black` (Rust, C++)                | `number` \| `null`  |          | Red Input Black [range -10000..10000].                         |
| `redRedInWhite` (TypeScript, WebAssembly, Java, Python) · `RedRedInWhite` (C#, Go) · `red_red_in_white` (Rust, C++)                | `number` \| `null`  |          | Red Input White [range -10000..10000].                         |
| `redRedOutBlack` (TypeScript, WebAssembly, Java, Python) · `RedRedOutBlack` (C#, Go) · `red_red_out_black` (Rust, C++)             | `number` \| `null`  |          | Red Output Black [range -10000..10000].                        |
| `redRedOutWhite` (TypeScript, WebAssembly, Java, Python) · `RedRedOutWhite` (C#, Go) · `red_red_out_white` (Rust, C++)             | `number` \| `null`  |          | Red Output White [range -10000..10000].                        |
| `rgbRgbGamma` (TypeScript, WebAssembly, Java, Python) · `RgbRgbGamma` (C#, Go) · `rgb_rgb_gamma` (Rust, C++)                       | `number` \| `null`  |          | Gamma [range 0..10].                                           |
| `rgbRgbInBlack` (TypeScript, WebAssembly, Java, Python) · `RgbRgbInBlack` (C#, Go) · `rgb_rgb_in_black` (Rust, C++)                | `number` \| `null`  |          | Input Black [range -10000..10000].                             |
| `rgbRgbInWhite` (TypeScript, WebAssembly, Java, Python) · `RgbRgbInWhite` (C#, Go) · `rgb_rgb_in_white` (Rust, C++)                | `number` \| `null`  |          | Input White [range -10000..10000].                             |
| `rgbRgbOutBlack` (TypeScript, WebAssembly, Java, Python) · `RgbRgbOutBlack` (C#, Go) · `rgb_rgb_out_black` (Rust, C++)             | `number` \| `null`  |          | Output Black [range -10000..10000].                            |
| `rgbRgbOutWhite` (TypeScript, WebAssembly, Java, Python) · `RgbRgbOutWhite` (C#, Go) · `rgb_rgb_out_white` (Rust, C++)             | `number` \| `null`  |          | Output White [range -10000..10000].                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMultiToneTint {#createMultiToneTint}

Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createMultiToneTint(
    tones,
    highlights,
    brights,
    midtones,
    darktones,
    shadows,
    blend
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createMultiToneTint(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateMultiToneTint(tones, highlights, brights, midtones, darktones, shadows, blend);
```

```java [Java]
var result = ColorCorrectionEffects.createMultiToneTint(tones, highlights, brights, midtones, darktones, shadows, blend);
```

```python [Python]
result = ColorCorrectionEffects.create_multi_tone_tint(tones, highlights, brights, midtones, darktones, shadows, blend)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateMultiToneTint(ctx, options.CreateMultiToneTintOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_multi_tone_tint(CreateMultiToneTintOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_multi_tone_tint(tones, highlights, brights, midtones, darktones, shadows, blend);
```

:::

**Parameters** (the fields of `CreateMultiToneTintOptions`)

| Name                                                                                    | Type                                               | Required | Description                                           |
| --------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)           | `number` \| `null`                                 |          | Blend w. Original [range 0..100].                     |
| `brights` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brights` (C#, Go)       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Brights.                                              |
| `darktones` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Darktones` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Darktones.                                            |
| `highlights` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Highlights` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Highlights.                                           |
| `midtones` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Midtones` (C#, Go)     | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Midtones.                                             |
| `shadows` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shadows` (C#, Go)       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Shadows.                                              |
| `tones` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tones` (C#, Go)           | `integer` \| `null`                                |          | Tones (0: Duotone, 1: Tritone, 2: Pentone, 3: Solid). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOCIOCDLTransform {#createOCIOCDLTransform}

Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createOCIOCDLTransform(
    file,
    cccId,
    slopeRed,
    slopeGreen,
    slopeBlue,
    offsetRed,
    offsetGreen,
    offsetBlue,
    powerRed,
    powerGreen,
    powerBlue,
    saturation,
    style,
    direction
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createOCIOCDLTransform(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateOCIOCDLTransform(file, cccId, slopeRed, slopeGreen, slopeBlue, offsetRed, offsetGreen, offsetBlue, powerRed, powerGreen, powerBlue, saturation, style, direction);
```

```java [Java]
var result = ColorCorrectionEffects.createOCIOCDLTransform(file, cccId, slopeRed, slopeGreen, slopeBlue, offsetRed, offsetGreen, offsetBlue, powerRed, powerGreen, powerBlue, saturation, style, direction);
```

```python [Python]
result = ColorCorrectionEffects.create_ociocdl_transform(file, cccId, slopeRed, slopeGreen, slopeBlue, offsetRed, offsetGreen, offsetBlue, powerRed, powerGreen, powerBlue, saturation, style, direction)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateOCIOCDLTransform(ctx, options.CreateOCIOCDLTransformOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_ociocdl_transform(CreateOCIOCDLTransformOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_ociocdl_transform(file, ccc_id, slope_red, slope_green, slope_blue, offset_red, offset_green, offset_blue, power_red, power_green, power_blue, saturation, style, direction);
```

:::

**Parameters** (the fields of `CreateOCIOCDLTransformOptions`)

| Name                                                                                                        | Type                | Required | Description                           |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------- |
| `cccId` (TypeScript, WebAssembly, Java, Python) · `CccId` (C#, Go) · `ccc_id` (Rust, C++)                   | `string` \| `null`  |          | CCC ID.                               |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                       | `integer` \| `null` |          | Direction (0: Forward, 1: Inverse).   |
| `file` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `File` (C#, Go)                                 | `string` \| `null`  |          | File.                                 |
| `offsetBlue` (TypeScript, WebAssembly, Java, Python) · `OffsetBlue` (C#, Go) · `offset_blue` (Rust, C++)    | `number` \| `null`  |          | Offset Blue [range -100..100].        |
| `offsetGreen` (TypeScript, WebAssembly, Java, Python) · `OffsetGreen` (C#, Go) · `offset_green` (Rust, C++) | `number` \| `null`  |          | Offset Green [range -100..100].       |
| `offsetRed` (TypeScript, WebAssembly, Java, Python) · `OffsetRed` (C#, Go) · `offset_red` (Rust, C++)       | `number` \| `null`  |          | Offset Red [range -100..100].         |
| `powerBlue` (TypeScript, WebAssembly, Java, Python) · `PowerBlue` (C#, Go) · `power_blue` (Rust, C++)       | `number` \| `null`  |          | Power Blue [range 0..100].            |
| `powerGreen` (TypeScript, WebAssembly, Java, Python) · `PowerGreen` (C#, Go) · `power_green` (Rust, C++)    | `number` \| `null`  |          | Power Green [range 0..100].           |
| `powerRed` (TypeScript, WebAssembly, Java, Python) · `PowerRed` (C#, Go) · `power_red` (Rust, C++)          | `number` \| `null`  |          | Power Red [range 0..100].             |
| `saturation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Saturation` (C#, Go)                     | `number` \| `null`  |          | Saturation [range 0..100].            |
| `slopeBlue` (TypeScript, WebAssembly, Java, Python) · `SlopeBlue` (C#, Go) · `slope_blue` (Rust, C++)       | `number` \| `null`  |          | Slope Blue [range 0..100].            |
| `slopeGreen` (TypeScript, WebAssembly, Java, Python) · `SlopeGreen` (C#, Go) · `slope_green` (Rust, C++)    | `number` \| `null`  |          | Slope Green [range 0..100].           |
| `slopeRed` (TypeScript, WebAssembly, Java, Python) · `SlopeRed` (C#, Go) · `slope_red` (Rust, C++)          | `number` \| `null`  |          | Slope Red [range 0..100].             |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)                               | `integer` \| `null` |          | Style (0: ASC CDL v1.2, 1: No Clamp). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOCIOColorSpaceTransform {#createOCIOColorSpaceTransform}

Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createOCIOColorSpaceTransform(
    config,
    configFile,
    source,
    sourceName,
    destination,
    destinationName,
    direction
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createOCIOColorSpaceTransform(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateOCIOColorSpaceTransform(config, configFile, source, sourceName, destination, destinationName, direction);
```

```java [Java]
var result = ColorCorrectionEffects.createOCIOColorSpaceTransform(config, configFile, source, sourceName, destination, destinationName, direction);
```

```python [Python]
result = ColorCorrectionEffects.create_ocio_color_space_transform(config, configFile, source, sourceName, destination, destinationName, direction)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateOCIOColorSpaceTransform(ctx, options.CreateOCIOColorSpaceTransformOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_ocio_color_space_transform(CreateOCIOColorSpaceTransformOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_ocio_color_space_transform(config, config_file, source, source_name, destination, destination_name, direction);
```

:::

**Parameters** (the fields of `CreateOCIOColorSpaceTransformOptions`)

| Name                                                                                                                    | Type                | Required | Description                                                                                                                                                                                                        |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `config` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Config` (C#, Go)                                         | `integer` \| `null` |          | Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).                                                                                                                                         |
| `configFile` (TypeScript, WebAssembly, Java, Python) · `ConfigFile` (C#, Go) · `config_file` (Rust, C++)                | `string` \| `null`  |          | Config File (.ocio).                                                                                                                                                                                               |
| `destination` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Destination` (C#, Go)                               | `integer` \| `null` |          | Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw). |
| `destinationName` (TypeScript, WebAssembly, Java, Python) · `DestinationName` (C#, Go) · `destination_name` (Rust, C++) | `string` \| `null`  |          | Destination (config name).                                                                                                                                                                                         |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                                   | `integer` \| `null` |          | Direction (0: Forward, 1: Inverse).                                                                                                                                                                                |
| `source` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Source` (C#, Go)                                         | `integer` \| `null` |          | Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).      |
| `sourceName` (TypeScript, WebAssembly, Java, Python) · `SourceName` (C#, Go) · `source_name` (Rust, C++)                | `string` \| `null`  |          | Source (config name).                                                                                                                                                                                              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOCIODisplayTransform {#createOCIODisplayTransform}

Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createOCIODisplayTransform(
    config,
    configFile,
    source,
    sourceName,
    display,
    displayName,
    view,
    viewName,
    direction
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createOCIODisplayTransform(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateOCIODisplayTransform(config, configFile, source, sourceName, display, displayName, view, viewName, direction);
```

```java [Java]
var result = ColorCorrectionEffects.createOCIODisplayTransform(config, configFile, source, sourceName, display, displayName, view, viewName, direction);
```

```python [Python]
result = ColorCorrectionEffects.create_ocio_display_transform(config, configFile, source, sourceName, display, displayName, view, viewName, direction)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateOCIODisplayTransform(ctx, options.CreateOCIODisplayTransformOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_ocio_display_transform(CreateOCIODisplayTransformOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_ocio_display_transform(config, config_file, source, source_name, display, display_name, view, view_name, direction);
```

:::

**Parameters** (the fields of `CreateOCIODisplayTransformOptions`)

| Name                                                                                                        | Type                | Required | Description                                                                                                                                                                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `config` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Config` (C#, Go)                             | `integer` \| `null` |          | Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).                                                                                                                                               |
| `configFile` (TypeScript, WebAssembly, Java, Python) · `ConfigFile` (C#, Go) · `config_file` (Rust, C++)    | `string` \| `null`  |          | Config File (.ocio).                                                                                                                                                                                                     |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                       | `integer` \| `null` |          | Direction (0: Forward, 1: Inverse).                                                                                                                                                                                      |
| `display` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Display` (C#, Go)                           | `integer` \| `null` |          | Display Device (0: sRGB, 1: Rec.1886 Rec.709, 2: Display P3, 3: Rec.2100-PQ).                                                                                                                                            |
| `displayName` (TypeScript, WebAssembly, Java, Python) · `DisplayName` (C#, Go) · `display_name` (Rust, C++) | `string` \| `null`  |          | Display (config name).                                                                                                                                                                                                   |
| `source` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Source` (C#, Go)                             | `integer` \| `null` |          | Input Color Space (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw). |
| `sourceName` (TypeScript, WebAssembly, Java, Python) · `SourceName` (C#, Go) · `source_name` (Rust, C++)    | `string` \| `null`  |          | Source (config name).                                                                                                                                                                                                    |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                 | `integer` \| `null` |          | View Transform (0: Standard, 1: Tone Mapped, 2: Raw).                                                                                                                                                                    |
| `viewName` (TypeScript, WebAssembly, Java, Python) · `ViewName` (C#, Go) · `view_name` (Rust, C++)          | `string` \| `null`  |          | View (config name).                                                                                                                                                                                                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOCIOFileTransform {#createOCIOFileTransform}

Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createOCIOFileTransform(
    file,
    cccId,
    interpolation,
    direction
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createOCIOFileTransform(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateOCIOFileTransform(file, cccId, interpolation, direction);
```

```java [Java]
var result = ColorCorrectionEffects.createOCIOFileTransform(file, cccId, interpolation, direction);
```

```python [Python]
result = ColorCorrectionEffects.create_ocio_file_transform(file, cccId, interpolation, direction)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateOCIOFileTransform(ctx, options.CreateOCIOFileTransformOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_ocio_file_transform(CreateOCIOFileTransformOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_ocio_file_transform(file, ccc_id, interpolation, direction);
```

:::

**Parameters** (the fields of `CreateOCIOFileTransformOptions`)

| Name                                                                                          | Type                | Required | Description                                                     |
| --------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `cccId` (TypeScript, WebAssembly, Java, Python) · `CccId` (C#, Go) · `ccc_id` (Rust, C++)     | `string` \| `null`  |          | CCC ID.                                                         |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)         | `integer` \| `null` |          | Direction (0: Forward, 1: Inverse).                             |
| `file` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `File` (C#, Go)                   | `string` \| `null`  |          | File.                                                           |
| `interpolation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Interpolation` (C#, Go) | `integer` \| `null` |          | Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOCIOLookTransform {#createOCIOLookTransform}

Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createOCIOLookTransform(
    config,
    source,
    destination,
    look,
    looks,
    direction
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createOCIOLookTransform(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateOCIOLookTransform(config, source, destination, look, looks, direction);
```

```java [Java]
var result = ColorCorrectionEffects.createOCIOLookTransform(config, source, destination, look, looks, direction);
```

```python [Python]
result = ColorCorrectionEffects.create_ocio_look_transform(config, source, destination, look, looks, direction)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateOCIOLookTransform(ctx, options.CreateOCIOLookTransformOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_ocio_look_transform(CreateOCIOLookTransformOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_ocio_look_transform(config, source, destination, look, looks, direction);
```

:::

**Parameters** (the fields of `CreateOCIOLookTransformOptions`)

| Name                                                                                      | Type                | Required | Description                                                                                                                                                                                                        |
| ----------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `config` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Config` (C#, Go)           | `integer` \| `null` |          | Configuration (0: Built-in (EffectCraft minimal)).                                                                                                                                                                 |
| `destination` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Destination` (C#, Go) | `integer` \| `null` |          | Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw). |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)     | `integer` \| `null` |          | Direction (0: Forward, 1: Inverse).                                                                                                                                                                                |
| `look` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Look` (C#, Go)               | `integer` \| `null` |          | Look (0: None, 1: Warm, 2: Cool, 3: High Contrast, 4: Low Contrast, 5: Desaturated, 6: Vivid).                                                                                                                     |
| `looks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Looks` (C#, Go)             | `string` \| `null`  |          | Looks.                                                                                                                                                                                                             |
| `source` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Source` (C#, Go)           | `integer` \| `null` |          | Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPhotoFilter {#createPhotoFilter}

Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createPhotoFilter(filter, color, density, preserveLuminosity);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createPhotoFilter(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreatePhotoFilter(filter, color, density, preserveLuminosity);
```

```java [Java]
var result = ColorCorrectionEffects.createPhotoFilter(filter, color, density, preserveLuminosity);
```

```python [Python]
result = ColorCorrectionEffects.create_photo_filter(filter, color, density, preserveLuminosity)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreatePhotoFilter(ctx, options.CreatePhotoFilterOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_photo_filter(CreatePhotoFilterOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_photo_filter(filter, color, density, preserve_luminosity);
```

:::

**Parameters** (the fields of `CreatePhotoFilterOptions`)

| Name                                                                                                                             | Type                                               | Required | Description                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                    | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color.                                                                                                                                                                                                                                                                                                                                                 |
| `density` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Density` (C#, Go)                                                | `number` \| `null`                                 |          | Density [range 0..100].                                                                                                                                                                                                                                                                                                                                |
| `filter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Filter` (C#, Go)                                                  | `integer` \| `null`                                |          | Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom). |
| `preserveLuminosity` (TypeScript, WebAssembly, Java, Python) · `PreserveLuminosity` (C#, Go) · `preserve_luminosity` (Rust, C++) | `boolean` \| `null`                                |          | Preserve Luminosity.                                                                                                                                                                                                                                                                                                                                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPSArbitraryMap {#createPSArbitraryMap}

Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createPSArbitraryMap(phase, applyPhaseMapToAlpha);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createPSArbitraryMap(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreatePSArbitraryMap(phase, applyPhaseMapToAlpha);
```

```java [Java]
var result = ColorCorrectionEffects.createPSArbitraryMap(phase, applyPhaseMapToAlpha);
```

```python [Python]
result = ColorCorrectionEffects.create_ps_arbitrary_map(phase, applyPhaseMapToAlpha)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreatePSArbitraryMap(ctx, options.CreatePSArbitraryMapOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_ps_arbitrary_map(CreatePSArbitraryMapOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_ps_arbitrary_map(phase, apply_phase_map_to_alpha);
```

:::

**Parameters** (the fields of `CreatePSArbitraryMapOptions`)

| Name                                                                                                                                      | Type                | Required | Description                |
| ----------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------- |
| `applyPhaseMapToAlpha` (TypeScript, WebAssembly, Java, Python) · `ApplyPhaseMapToAlpha` (C#, Go) · `apply_phase_map_to_alpha` (Rust, C++) | `boolean` \| `null` |          | Apply Phase Map To Alpha.  |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)                                                             | `number` \| `null`  |          | Phase [range -1000..1000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSelectiveColor {#createSelectiveColor}

Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createSelectiveColor(
    method,
    colors,
    detailsRedsRedsCyan,
    detailsRedsRedsMagenta,
    detailsRedsRedsYellow,
    detailsRedsRedsBlack,
    detailsYellowsYellowsCyan,
    detailsYellowsYellowsMagenta,
    detailsYellowsYellowsYellow,
    detailsYellowsYellowsBlack,
    detailsGreensGreensCyan,
    detailsGreensGreensMagenta,
    detailsGreensGreensYellow,
    detailsGreensGreensBlack,
    detailsCyansCyansCyan,
    detailsCyansCyansMagenta,
    detailsCyansCyansYellow,
    detailsCyansCyansBlack,
    detailsBluesBluesCyan,
    detailsBluesBluesMagenta,
    detailsBluesBluesYellow,
    detailsBluesBluesBlack,
    detailsMagentasMagentasCyan,
    detailsMagentasMagentasMagenta,
    detailsMagentasMagentasYellow,
    detailsMagentasMagentasBlack,
    detailsWhitesWhitesCyan,
    detailsWhitesWhitesMagenta,
    detailsWhitesWhitesYellow,
    detailsWhitesWhitesBlack,
    detailsNeutralsNeutralsCyan,
    detailsNeutralsNeutralsMagenta,
    detailsNeutralsNeutralsYellow,
    detailsNeutralsNeutralsBlack,
    detailsBlacksBlacksCyan,
    detailsBlacksBlacksMagenta,
    detailsBlacksBlacksYellow,
    detailsBlacksBlacksBlack
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createSelectiveColor(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateSelectiveColor(method, colors, detailsRedsRedsCyan, detailsRedsRedsMagenta, detailsRedsRedsYellow, detailsRedsRedsBlack, detailsYellowsYellowsCyan, detailsYellowsYellowsMagenta, detailsYellowsYellowsYellow, detailsYellowsYellowsBlack, detailsGreensGreensCyan, detailsGreensGreensMagenta, detailsGreensGreensYellow, detailsGreensGreensBlack, detailsCyansCyansCyan, detailsCyansCyansMagenta, detailsCyansCyansYellow, detailsCyansCyansBlack, detailsBluesBluesCyan, detailsBluesBluesMagenta, detailsBluesBluesYellow, detailsBluesBluesBlack, detailsMagentasMagentasCyan, detailsMagentasMagentasMagenta, detailsMagentasMagentasYellow, detailsMagentasMagentasBlack, detailsWhitesWhitesCyan, detailsWhitesWhitesMagenta, detailsWhitesWhitesYellow, detailsWhitesWhitesBlack, detailsNeutralsNeutralsCyan, detailsNeutralsNeutralsMagenta, detailsNeutralsNeutralsYellow, detailsNeutralsNeutralsBlack, detailsBlacksBlacksCyan, detailsBlacksBlacksMagenta, detailsBlacksBlacksYellow, detailsBlacksBlacksBlack);
```

```java [Java]
var result = ColorCorrectionEffects.createSelectiveColor(method, colors, detailsRedsRedsCyan, detailsRedsRedsMagenta, detailsRedsRedsYellow, detailsRedsRedsBlack, detailsYellowsYellowsCyan, detailsYellowsYellowsMagenta, detailsYellowsYellowsYellow, detailsYellowsYellowsBlack, detailsGreensGreensCyan, detailsGreensGreensMagenta, detailsGreensGreensYellow, detailsGreensGreensBlack, detailsCyansCyansCyan, detailsCyansCyansMagenta, detailsCyansCyansYellow, detailsCyansCyansBlack, detailsBluesBluesCyan, detailsBluesBluesMagenta, detailsBluesBluesYellow, detailsBluesBluesBlack, detailsMagentasMagentasCyan, detailsMagentasMagentasMagenta, detailsMagentasMagentasYellow, detailsMagentasMagentasBlack, detailsWhitesWhitesCyan, detailsWhitesWhitesMagenta, detailsWhitesWhitesYellow, detailsWhitesWhitesBlack, detailsNeutralsNeutralsCyan, detailsNeutralsNeutralsMagenta, detailsNeutralsNeutralsYellow, detailsNeutralsNeutralsBlack, detailsBlacksBlacksCyan, detailsBlacksBlacksMagenta, detailsBlacksBlacksYellow, detailsBlacksBlacksBlack);
```

```python [Python]
result = ColorCorrectionEffects.create_selective_color(method, colors, detailsRedsRedsCyan, detailsRedsRedsMagenta, detailsRedsRedsYellow, detailsRedsRedsBlack, detailsYellowsYellowsCyan, detailsYellowsYellowsMagenta, detailsYellowsYellowsYellow, detailsYellowsYellowsBlack, detailsGreensGreensCyan, detailsGreensGreensMagenta, detailsGreensGreensYellow, detailsGreensGreensBlack, detailsCyansCyansCyan, detailsCyansCyansMagenta, detailsCyansCyansYellow, detailsCyansCyansBlack, detailsBluesBluesCyan, detailsBluesBluesMagenta, detailsBluesBluesYellow, detailsBluesBluesBlack, detailsMagentasMagentasCyan, detailsMagentasMagentasMagenta, detailsMagentasMagentasYellow, detailsMagentasMagentasBlack, detailsWhitesWhitesCyan, detailsWhitesWhitesMagenta, detailsWhitesWhitesYellow, detailsWhitesWhitesBlack, detailsNeutralsNeutralsCyan, detailsNeutralsNeutralsMagenta, detailsNeutralsNeutralsYellow, detailsNeutralsNeutralsBlack, detailsBlacksBlacksCyan, detailsBlacksBlacksMagenta, detailsBlacksBlacksYellow, detailsBlacksBlacksBlack)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateSelectiveColor(ctx, options.CreateSelectiveColorOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_selective_color(CreateSelectiveColorOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_selective_color(method, colors, details_reds_reds_cyan, details_reds_reds_magenta, details_reds_reds_yellow, details_reds_reds_black, details_yellows_yellows_cyan, details_yellows_yellows_magenta, details_yellows_yellows_yellow, details_yellows_yellows_black, details_greens_greens_cyan, details_greens_greens_magenta, details_greens_greens_yellow, details_greens_greens_black, details_cyans_cyans_cyan, details_cyans_cyans_magenta, details_cyans_cyans_yellow, details_cyans_cyans_black, details_blues_blues_cyan, details_blues_blues_magenta, details_blues_blues_yellow, details_blues_blues_black, details_magentas_magentas_cyan, details_magentas_magentas_magenta, details_magentas_magentas_yellow, details_magentas_magentas_black, details_whites_whites_cyan, details_whites_whites_magenta, details_whites_whites_yellow, details_whites_whites_black, details_neutrals_neutrals_cyan, details_neutrals_neutrals_magenta, details_neutrals_neutrals_yellow, details_neutrals_neutrals_black, details_blacks_blacks_cyan, details_blacks_blacks_magenta, details_blacks_blacks_yellow, details_blacks_blacks_black);
```

:::

**Parameters** (the fields of `CreateSelectiveColorOptions`)

| Name                                                                                                                                                                   | Type                | Required | Description                                                                                                  |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------ |
| `colors` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Colors` (C#, Go)                                                                                        | `integer` \| `null` |          | Colors (0: Reds, 1: Yellows, 2: Greens, 3: Cyans, 4: Blues, 5: Magentas, 6: Whites, 7: Neutrals, 8: Blacks). |
| `detailsBlacksBlacksBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsBlacksBlacksBlack` (C#, Go) · `details_blacks_blacks_black` (Rust, C++)                   | `number` \| `null`  |          | Blacks Black [range -100..100].                                                                              |
| `detailsBlacksBlacksCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsBlacksBlacksCyan` (C#, Go) · `details_blacks_blacks_cyan` (Rust, C++)                      | `number` \| `null`  |          | Blacks Cyan [range -100..100].                                                                               |
| `detailsBlacksBlacksMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsBlacksBlacksMagenta` (C#, Go) · `details_blacks_blacks_magenta` (Rust, C++)             | `number` \| `null`  |          | Blacks Magenta [range -100..100].                                                                            |
| `detailsBlacksBlacksYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsBlacksBlacksYellow` (C#, Go) · `details_blacks_blacks_yellow` (Rust, C++)                | `number` \| `null`  |          | Blacks Yellow [range -100..100].                                                                             |
| `detailsBluesBluesBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsBluesBluesBlack` (C#, Go) · `details_blues_blues_black` (Rust, C++)                         | `number` \| `null`  |          | Blues Black [range -100..100].                                                                               |
| `detailsBluesBluesCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsBluesBluesCyan` (C#, Go) · `details_blues_blues_cyan` (Rust, C++)                            | `number` \| `null`  |          | Blues Cyan [range -100..100].                                                                                |
| `detailsBluesBluesMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsBluesBluesMagenta` (C#, Go) · `details_blues_blues_magenta` (Rust, C++)                   | `number` \| `null`  |          | Blues Magenta [range -100..100].                                                                             |
| `detailsBluesBluesYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsBluesBluesYellow` (C#, Go) · `details_blues_blues_yellow` (Rust, C++)                      | `number` \| `null`  |          | Blues Yellow [range -100..100].                                                                              |
| `detailsCyansCyansBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsCyansCyansBlack` (C#, Go) · `details_cyans_cyans_black` (Rust, C++)                         | `number` \| `null`  |          | Cyans Black [range -100..100].                                                                               |
| `detailsCyansCyansCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsCyansCyansCyan` (C#, Go) · `details_cyans_cyans_cyan` (Rust, C++)                            | `number` \| `null`  |          | Cyans Cyan [range -100..100].                                                                                |
| `detailsCyansCyansMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsCyansCyansMagenta` (C#, Go) · `details_cyans_cyans_magenta` (Rust, C++)                   | `number` \| `null`  |          | Cyans Magenta [range -100..100].                                                                             |
| `detailsCyansCyansYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsCyansCyansYellow` (C#, Go) · `details_cyans_cyans_yellow` (Rust, C++)                      | `number` \| `null`  |          | Cyans Yellow [range -100..100].                                                                              |
| `detailsGreensGreensBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsGreensGreensBlack` (C#, Go) · `details_greens_greens_black` (Rust, C++)                   | `number` \| `null`  |          | Greens Black [range -100..100].                                                                              |
| `detailsGreensGreensCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsGreensGreensCyan` (C#, Go) · `details_greens_greens_cyan` (Rust, C++)                      | `number` \| `null`  |          | Greens Cyan [range -100..100].                                                                               |
| `detailsGreensGreensMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsGreensGreensMagenta` (C#, Go) · `details_greens_greens_magenta` (Rust, C++)             | `number` \| `null`  |          | Greens Magenta [range -100..100].                                                                            |
| `detailsGreensGreensYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsGreensGreensYellow` (C#, Go) · `details_greens_greens_yellow` (Rust, C++)                | `number` \| `null`  |          | Greens Yellow [range -100..100].                                                                             |
| `detailsMagentasMagentasBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsMagentasMagentasBlack` (C#, Go) · `details_magentas_magentas_black` (Rust, C++)       | `number` \| `null`  |          | Magentas Black [range -100..100].                                                                            |
| `detailsMagentasMagentasCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsMagentasMagentasCyan` (C#, Go) · `details_magentas_magentas_cyan` (Rust, C++)          | `number` \| `null`  |          | Magentas Cyan [range -100..100].                                                                             |
| `detailsMagentasMagentasMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsMagentasMagentasMagenta` (C#, Go) · `details_magentas_magentas_magenta` (Rust, C++) | `number` \| `null`  |          | Magentas Magenta [range -100..100].                                                                          |
| `detailsMagentasMagentasYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsMagentasMagentasYellow` (C#, Go) · `details_magentas_magentas_yellow` (Rust, C++)    | `number` \| `null`  |          | Magentas Yellow [range -100..100].                                                                           |
| `detailsNeutralsNeutralsBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsNeutralsNeutralsBlack` (C#, Go) · `details_neutrals_neutrals_black` (Rust, C++)       | `number` \| `null`  |          | Neutrals Black [range -100..100].                                                                            |
| `detailsNeutralsNeutralsCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsNeutralsNeutralsCyan` (C#, Go) · `details_neutrals_neutrals_cyan` (Rust, C++)          | `number` \| `null`  |          | Neutrals Cyan [range -100..100].                                                                             |
| `detailsNeutralsNeutralsMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsNeutralsNeutralsMagenta` (C#, Go) · `details_neutrals_neutrals_magenta` (Rust, C++) | `number` \| `null`  |          | Neutrals Magenta [range -100..100].                                                                          |
| `detailsNeutralsNeutralsYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsNeutralsNeutralsYellow` (C#, Go) · `details_neutrals_neutrals_yellow` (Rust, C++)    | `number` \| `null`  |          | Neutrals Yellow [range -100..100].                                                                           |
| `detailsRedsRedsBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsRedsRedsBlack` (C#, Go) · `details_reds_reds_black` (Rust, C++)                               | `number` \| `null`  |          | Reds Black [range -100..100].                                                                                |
| `detailsRedsRedsCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsRedsRedsCyan` (C#, Go) · `details_reds_reds_cyan` (Rust, C++)                                  | `number` \| `null`  |          | Reds Cyan [range -100..100].                                                                                 |
| `detailsRedsRedsMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsRedsRedsMagenta` (C#, Go) · `details_reds_reds_magenta` (Rust, C++)                         | `number` \| `null`  |          | Reds Magenta [range -100..100].                                                                              |
| `detailsRedsRedsYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsRedsRedsYellow` (C#, Go) · `details_reds_reds_yellow` (Rust, C++)                            | `number` \| `null`  |          | Reds Yellow [range -100..100].                                                                               |
| `detailsWhitesWhitesBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsWhitesWhitesBlack` (C#, Go) · `details_whites_whites_black` (Rust, C++)                   | `number` \| `null`  |          | Whites Black [range -100..100].                                                                              |
| `detailsWhitesWhitesCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsWhitesWhitesCyan` (C#, Go) · `details_whites_whites_cyan` (Rust, C++)                      | `number` \| `null`  |          | Whites Cyan [range -100..100].                                                                               |
| `detailsWhitesWhitesMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsWhitesWhitesMagenta` (C#, Go) · `details_whites_whites_magenta` (Rust, C++)             | `number` \| `null`  |          | Whites Magenta [range -100..100].                                                                            |
| `detailsWhitesWhitesYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsWhitesWhitesYellow` (C#, Go) · `details_whites_whites_yellow` (Rust, C++)                | `number` \| `null`  |          | Whites Yellow [range -100..100].                                                                             |
| `detailsYellowsYellowsBlack` (TypeScript, WebAssembly, Java, Python) · `DetailsYellowsYellowsBlack` (C#, Go) · `details_yellows_yellows_black` (Rust, C++)             | `number` \| `null`  |          | Yellows Black [range -100..100].                                                                             |
| `detailsYellowsYellowsCyan` (TypeScript, WebAssembly, Java, Python) · `DetailsYellowsYellowsCyan` (C#, Go) · `details_yellows_yellows_cyan` (Rust, C++)                | `number` \| `null`  |          | Yellows Cyan [range -100..100].                                                                              |
| `detailsYellowsYellowsMagenta` (TypeScript, WebAssembly, Java, Python) · `DetailsYellowsYellowsMagenta` (C#, Go) · `details_yellows_yellows_magenta` (Rust, C++)       | `number` \| `null`  |          | Yellows Magenta [range -100..100].                                                                           |
| `detailsYellowsYellowsYellow` (TypeScript, WebAssembly, Java, Python) · `DetailsYellowsYellowsYellow` (C#, Go) · `details_yellows_yellows_yellow` (Rust, C++)          | `number` \| `null`  |          | Yellows Yellow [range -100..100].                                                                            |
| `method` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Method` (C#, Go)                                                                                        | `integer` \| `null` |          | Method (0: Relative, 1: Absolute).                                                                           |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createShadowHighlight {#createShadowHighlight}

Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createShadowHighlight(
    autoAmounts,
    shadowAmount,
    highlightAmount,
    temporalSmoothing,
    sceneDetect,
    moreOptionsShadowTonalWidth,
    moreOptionsShadowRadius,
    moreOptionsHighlightTonalWidth,
    moreOptionsHighlightRadius,
    moreOptionsColorCorrection,
    moreOptionsMidtoneContrast,
    moreOptionsBlackClip,
    moreOptionsWhiteClip,
    blend
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createShadowHighlight(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateShadowHighlight(autoAmounts, shadowAmount, highlightAmount, temporalSmoothing, sceneDetect, moreOptionsShadowTonalWidth, moreOptionsShadowRadius, moreOptionsHighlightTonalWidth, moreOptionsHighlightRadius, moreOptionsColorCorrection, moreOptionsMidtoneContrast, moreOptionsBlackClip, moreOptionsWhiteClip, blend);
```

```java [Java]
var result = ColorCorrectionEffects.createShadowHighlight(autoAmounts, shadowAmount, highlightAmount, temporalSmoothing, sceneDetect, moreOptionsShadowTonalWidth, moreOptionsShadowRadius, moreOptionsHighlightTonalWidth, moreOptionsHighlightRadius, moreOptionsColorCorrection, moreOptionsMidtoneContrast, moreOptionsBlackClip, moreOptionsWhiteClip, blend);
```

```python [Python]
result = ColorCorrectionEffects.create_shadow_highlight(autoAmounts, shadowAmount, highlightAmount, temporalSmoothing, sceneDetect, moreOptionsShadowTonalWidth, moreOptionsShadowRadius, moreOptionsHighlightTonalWidth, moreOptionsHighlightRadius, moreOptionsColorCorrection, moreOptionsMidtoneContrast, moreOptionsBlackClip, moreOptionsWhiteClip, blend)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateShadowHighlight(ctx, options.CreateShadowHighlightOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_shadow_highlight(CreateShadowHighlightOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_shadow_highlight(auto_amounts, shadow_amount, highlight_amount, temporal_smoothing, scene_detect, more_options_shadow_tonal_width, more_options_shadow_radius, more_options_highlight_tonal_width, more_options_highlight_radius, more_options_color_correction, more_options_midtone_contrast, more_options_black_clip, more_options_white_clip, blend);
```

:::

**Parameters** (the fields of `CreateShadowHighlightOptions`)

| Name                                                                                                                                                                    | Type                | Required | Description                                |
| ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `autoAmounts` (TypeScript, WebAssembly, Java, Python) · `AutoAmounts` (C#, Go) · `auto_amounts` (Rust, C++)                                                             | `boolean` \| `null` |          | Auto Amounts.                              |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                                                           | `number` \| `null`  |          | Blend With Original [range 0..100].        |
| `highlightAmount` (TypeScript, WebAssembly, Java, Python) · `HighlightAmount` (C#, Go) · `highlight_amount` (Rust, C++)                                                 | `number` \| `null`  |          | Highlight Amount [range 0..100].           |
| `moreOptionsBlackClip` (TypeScript, WebAssembly, Java, Python) · `MoreOptionsBlackClip` (C#, Go) · `more_options_black_clip` (Rust, C++)                                | `number` \| `null`  |          | Black Clip [range 0..49].                  |
| `moreOptionsColorCorrection` (TypeScript, WebAssembly, Java, Python) · `MoreOptionsColorCorrection` (C#, Go) · `more_options_color_correction` (Rust, C++)              | `number` \| `null`  |          | Color Correction [range -100..100].        |
| `moreOptionsHighlightRadius` (TypeScript, WebAssembly, Java, Python) · `MoreOptionsHighlightRadius` (C#, Go) · `more_options_highlight_radius` (Rust, C++)              | `number` \| `null`  |          | Highlight Radius [range 0..2500].          |
| `moreOptionsHighlightTonalWidth` (TypeScript, WebAssembly, Java, Python) · `MoreOptionsHighlightTonalWidth` (C#, Go) · `more_options_highlight_tonal_width` (Rust, C++) | `number` \| `null`  |          | Highlight Tonal Width [range 0..100].      |
| `moreOptionsMidtoneContrast` (TypeScript, WebAssembly, Java, Python) · `MoreOptionsMidtoneContrast` (C#, Go) · `more_options_midtone_contrast` (Rust, C++)              | `number` \| `null`  |          | Midtone Contrast [range -100..100].        |
| `moreOptionsShadowRadius` (TypeScript, WebAssembly, Java, Python) · `MoreOptionsShadowRadius` (C#, Go) · `more_options_shadow_radius` (Rust, C++)                       | `number` \| `null`  |          | Shadow Radius [range 0..2500].             |
| `moreOptionsShadowTonalWidth` (TypeScript, WebAssembly, Java, Python) · `MoreOptionsShadowTonalWidth` (C#, Go) · `more_options_shadow_tonal_width` (Rust, C++)          | `number` \| `null`  |          | Shadow Tonal Width [range 0..100].         |
| `moreOptionsWhiteClip` (TypeScript, WebAssembly, Java, Python) · `MoreOptionsWhiteClip` (C#, Go) · `more_options_white_clip` (Rust, C++)                                | `number` \| `null`  |          | White Clip [range 0..49].                  |
| `sceneDetect` (TypeScript, WebAssembly, Java, Python) · `SceneDetect` (C#, Go) · `scene_detect` (Rust, C++)                                                             | `boolean` \| `null` |          | Scene Detect.                              |
| `shadowAmount` (TypeScript, WebAssembly, Java, Python) · `ShadowAmount` (C#, Go) · `shadow_amount` (Rust, C++)                                                          | `number` \| `null`  |          | Shadow Amount [range 0..100].              |
| `temporalSmoothing` (TypeScript, WebAssembly, Java, Python) · `TemporalSmoothing` (C#, Go) · `temporal_smoothing` (Rust, C++)                                           | `number` \| `null`  |          | Temporal Smoothing (seconds) [range 0..4]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTint {#createTint}

Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createTint(black, white, amount);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createTint(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateTint(black, white, amount);
```

```java [Java]
var result = ColorCorrectionEffects.createTint(black, white, amount);
```

```python [Python]
result = ColorCorrectionEffects.create_tint(black, white, amount)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateTint(ctx, options.CreateTintOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_tint(CreateTintOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_tint(black, white, amount);
```

:::

**Parameters** (the fields of `CreateTintOptions`)

| Name                                                                            | Type                                               | Required | Description                    |
| ------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------ |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null`                                 |          | Amount to Tint [range 0..100]. |
| `black` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Black` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Map Black To.                  |
| `white` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `White` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Map White To.                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTritone {#createTritone}

Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createTritone(highlights, midtones, shadows, blend);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createTritone(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateTritone(highlights, midtones, shadows, blend);
```

```java [Java]
var result = ColorCorrectionEffects.createTritone(highlights, midtones, shadows, blend);
```

```python [Python]
result = ColorCorrectionEffects.create_tritone(highlights, midtones, shadows, blend)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateTritone(ctx, options.CreateTritoneOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_tritone(CreateTritoneOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_tritone(highlights, midtones, shadows, blend);
```

:::

**Parameters** (the fields of `CreateTritoneOptions`)

| Name                                                                                    | Type                                               | Required | Description                         |
| --------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)           | `number` \| `null`                                 |          | Blend With Original [range 0..100]. |
| `highlights` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Highlights` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Highlights.                         |
| `midtones` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Midtones` (C#, Go)     | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Midtones.                           |
| `shadows` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shadows` (C#, Go)       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Shadows.                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVibrance {#createVibrance}

Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createVibrance(vibrance, saturation);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createVibrance(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateVibrance(vibrance, saturation);
```

```java [Java]
var result = ColorCorrectionEffects.createVibrance(vibrance, saturation);
```

```python [Python]
result = ColorCorrectionEffects.create_vibrance(vibrance, saturation)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateVibrance(ctx, options.CreateVibranceOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_vibrance(CreateVibranceOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_vibrance(vibrance, saturation);
```

:::

**Parameters** (the fields of `CreateVibranceOptions`)

| Name                                                                                    | Type               | Required | Description                   |
| --------------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------- |
| `saturation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Saturation` (C#, Go) | `number` \| `null` |          | Saturation [range -100..100]. |
| `vibrance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vibrance` (C#, Go)     | `number` \| `null` |          | Vibrance [range -100..100].   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVideoLimiter {#createVideoLimiter}

Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ColorCorrectionEffects.createVideoLimiter(
    clipLevel,
    clipMethod,
    compressionBeforeClipping,
    gamutWarning,
    gamutWarningColor
);
```

```ts [WebAssembly]
const result = ColorCorrectionEffects.createVideoLimiter(options);
```

```csharp [C#]
var result = ColorCorrectionEffects.CreateVideoLimiter(clipLevel, clipMethod, compressionBeforeClipping, gamutWarning, gamutWarningColor);
```

```java [Java]
var result = ColorCorrectionEffects.createVideoLimiter(clipLevel, clipMethod, compressionBeforeClipping, gamutWarning, gamutWarningColor);
```

```python [Python]
result = ColorCorrectionEffects.create_video_limiter(clipLevel, clipMethod, compressionBeforeClipping, gamutWarning, gamutWarningColor)
```

```go [Go]
result, _, err := client.ColorCorrectionEffects.CreateVideoLimiter(ctx, options.CreateVideoLimiterOptions{})
```

```rust [Rust]
let result = ColorCorrectionEffects::create_video_limiter(CreateVideoLimiterOptions::default())?;
```

```cpp [C++]
auto result = ColorCorrectionEffects::create_video_limiter(clip_level, clip_method, compression_before_clipping, gamut_warning, gamut_warning_color);
```

:::

**Parameters** (the fields of `CreateVideoLimiterOptions`)

| Name                                                                                                                                                   | Type                                               | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `clipLevel` (TypeScript, WebAssembly, Java, Python) · `ClipLevel` (C#, Go) · `clip_level` (Rust, C++)                                                  | `integer` \| `null`                                |          | Clip Level (0: 90%, 1: 95%, 2: 100%, 3: 105%, 4: 109%).              |
| `clipMethod` (TypeScript, WebAssembly, Java, Python) · `ClipMethod` (C#, Go) · `clip_method` (Rust, C++)                                               | `integer` \| `null`                                |          | Clip Method (0: Luma, 1: Chroma, 2: Smart Limit).                    |
| `compressionBeforeClipping` (TypeScript, WebAssembly, Java, Python) · `CompressionBeforeClipping` (C#, Go) · `compression_before_clipping` (Rust, C++) | `integer` \| `null`                                |          | Compression before Clipping (0: None, 1: 3%, 2: 5%, 3: 10%, 4: 20%). |
| `gamutWarning` (TypeScript, WebAssembly, Java, Python) · `GamutWarning` (C#, Go) · `gamut_warning` (Rust, C++)                                         | `boolean` \| `null`                                |          | Gamut Warning.                                                       |
| `gamutWarningColor` (TypeScript, WebAssembly, Java, Python) · `GamutWarningColor` (C#, Go) · `gamut_warning_color` (Rust, C++)                         | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Gamut Warning Color.                                                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
