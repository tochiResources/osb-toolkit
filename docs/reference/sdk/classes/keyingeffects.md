---
title: KeyingEffects
outline: [2]
---

# KeyingEffects

A library class: its methods are called on the class itself.

| Method                                                          | Summary                                                                                                         |
| --------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| [createAdvancedSpillSuppressor](#createAdvancedSpillSuppressor) | Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults. |
| [createColorDifferenceKey](#createColorDifferenceKey)           | Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.      |
| [createColorRange](#createColorRange)                           | Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.               |
| [createDifferenceMatte](#createDifferenceMatte)                 | Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.          |
| [createExtract](#createExtract)                                 | Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.                   |
| [createInnerOuterKey](#createInnerOuterKey)                     | Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.           |
| [createKeyCleaner](#createKeyCleaner)                           | Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.               |
| [createLinearColorKey](#createLinearColorKey)                   | Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.          |
| [createLineRemoval](#createLineRemoval)                         | Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.              |
| [createScreenColorKey](#createScreenColorKey)                   | Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.          |
| [createScreenKey](#createScreenKey)                             | Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.                |
| [createUnmult](#createUnmult)                                   | Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.                    |

## createAdvancedSpillSuppressor {#createAdvancedSpillSuppressor}

Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createAdvancedSpillSuppressor(
    method,
    suppression,
    ultraSettingsKeyColor,
    ultraSettingsTolerance,
    ultraSettingsDesaturate,
    ultraSettingsSpillRange,
    ultraSettingsSpillColorCorrection,
    ultraSettingsLumaCorrection
);
```

```ts [WebAssembly]
const result = KeyingEffects.createAdvancedSpillSuppressor(options);
```

```csharp [C#]
var result = KeyingEffects.CreateAdvancedSpillSuppressor(method, suppression, ultraSettingsKeyColor, ultraSettingsTolerance, ultraSettingsDesaturate, ultraSettingsSpillRange, ultraSettingsSpillColorCorrection, ultraSettingsLumaCorrection);
```

```java [Java]
var result = KeyingEffects.createAdvancedSpillSuppressor(method, suppression, ultraSettingsKeyColor, ultraSettingsTolerance, ultraSettingsDesaturate, ultraSettingsSpillRange, ultraSettingsSpillColorCorrection, ultraSettingsLumaCorrection);
```

```python [Python]
result = KeyingEffects.create_advanced_spill_suppressor(method, suppression, ultraSettingsKeyColor, ultraSettingsTolerance, ultraSettingsDesaturate, ultraSettingsSpillRange, ultraSettingsSpillColorCorrection, ultraSettingsLumaCorrection)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateAdvancedSpillSuppressor(ctx, options.CreateAdvancedSpillSuppressorOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_advanced_spill_suppressor(CreateAdvancedSpillSuppressorOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_advanced_spill_suppressor(method, suppression, ultra_settings_key_color, ultra_settings_tolerance, ultra_settings_desaturate, ultra_settings_spill_range, ultra_settings_spill_color_correction, ultra_settings_luma_correction);
```

:::

**Parameters** (the fields of `CreateAdvancedSpillSuppressorOptions`)

| Name                                                                                                                                                                             | Type                                               | Required | Description                            |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------- |
| `method` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Method` (C#, Go)                                                                                                  | `integer` \| `null`                                |          | Method (0: Standard, 1: Ultra).        |
| `suppression` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Suppression` (C#, Go)                                                                                        | `number` \| `null`                                 |          | Suppression [range 0..200].            |
| `ultraSettingsDesaturate` (TypeScript, WebAssembly, Java, Python) · `UltraSettingsDesaturate` (C#, Go) · `ultra_settings_desaturate` (Rust, C++)                                 | `number` \| `null`                                 |          | Desaturate [range 0..100].             |
| `ultraSettingsKeyColor` (TypeScript, WebAssembly, Java, Python) · `UltraSettingsKeyColor` (C#, Go) · `ultra_settings_key_color` (Rust, C++)                                      | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Key Color.                             |
| `ultraSettingsLumaCorrection` (TypeScript, WebAssembly, Java, Python) · `UltraSettingsLumaCorrection` (C#, Go) · `ultra_settings_luma_correction` (Rust, C++)                    | `number` \| `null`                                 |          | Luma Correction [range 0..100].        |
| `ultraSettingsSpillColorCorrection` (TypeScript, WebAssembly, Java, Python) · `UltraSettingsSpillColorCorrection` (C#, Go) · `ultra_settings_spill_color_correction` (Rust, C++) | `number` \| `null`                                 |          | Spill Color Correction [range 0..100]. |
| `ultraSettingsSpillRange` (TypeScript, WebAssembly, Java, Python) · `UltraSettingsSpillRange` (C#, Go) · `ultra_settings_spill_range` (Rust, C++)                                | `number` \| `null`                                 |          | Spill Range [range 0..100].            |
| `ultraSettingsTolerance` (TypeScript, WebAssembly, Java, Python) · `UltraSettingsTolerance` (C#, Go) · `ultra_settings_tolerance` (Rust, C++)                                    | `number` \| `null`                                 |          | Tolerance [range 0..100].              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorDifferenceKey {#createColorDifferenceKey}

Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createColorDifferenceKey(
    view,
    keyColor,
    colorMatchingAccuracy,
    partialAInBlack,
    partialAInWhite,
    partialAGamma,
    partialAOutBlack,
    partialAOutWhite,
    partialBInBlack,
    partialBInWhite,
    partialBGamma,
    partialBOutBlack,
    partialBOutWhite,
    blackLevel,
    whiteLevel,
    gamma
);
```

```ts [WebAssembly]
const result = KeyingEffects.createColorDifferenceKey(options);
```

```csharp [C#]
var result = KeyingEffects.CreateColorDifferenceKey(view, keyColor, colorMatchingAccuracy, partialAInBlack, partialAInWhite, partialAGamma, partialAOutBlack, partialAOutWhite, partialBInBlack, partialBInWhite, partialBGamma, partialBOutBlack, partialBOutWhite, blackLevel, whiteLevel, gamma);
```

```java [Java]
var result = KeyingEffects.createColorDifferenceKey(view, keyColor, colorMatchingAccuracy, partialAInBlack, partialAInWhite, partialAGamma, partialAOutBlack, partialAOutWhite, partialBInBlack, partialBInWhite, partialBGamma, partialBOutBlack, partialBOutWhite, blackLevel, whiteLevel, gamma);
```

```python [Python]
result = KeyingEffects.create_color_difference_key(view, keyColor, colorMatchingAccuracy, partialAInBlack, partialAInWhite, partialAGamma, partialAOutBlack, partialAOutWhite, partialBInBlack, partialBInWhite, partialBGamma, partialBOutBlack, partialBOutWhite, blackLevel, whiteLevel, gamma)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateColorDifferenceKey(ctx, options.CreateColorDifferenceKeyOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_color_difference_key(CreateColorDifferenceKeyOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_color_difference_key(view, key_color, color_matching_accuracy, partial_a_in_black, partial_a_in_white, partial_a_gamma, partial_a_out_black, partial_a_out_white, partial_b_in_black, partial_b_in_white, partial_b_gamma, partial_b_out_black, partial_b_out_white, black_level, white_level, gamma);
```

:::

**Parameters** (the fields of `CreateColorDifferenceKeyOptions`)

| Name                                                                                                                                       | Type                                               | Required | Description                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blackLevel` (TypeScript, WebAssembly, Java, Python) · `BlackLevel` (C#, Go) · `black_level` (Rust, C++)                                   | `number` \| `null`                                 |          | Matte In Black [range 0..255].                                                                                                                                                                                                              |
| `colorMatchingAccuracy` (TypeScript, WebAssembly, Java, Python) · `ColorMatchingAccuracy` (C#, Go) · `color_matching_accuracy` (Rust, C++) | `integer` \| `null`                                |          | Color Matching Accuracy (0: Faster, 1: More Accurate).                                                                                                                                                                                      |
| `gamma` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gamma` (C#, Go)                                                              | `number` \| `null`                                 |          | Matte Gamma [range 0.01..10].                                                                                                                                                                                                               |
| `keyColor` (TypeScript, WebAssembly, Java, Python) · `KeyColor` (C#, Go) · `key_color` (Rust, C++)                                         | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Key Color.                                                                                                                                                                                                                                  |
| `partialAGamma` (TypeScript, WebAssembly, Java, Python) · `PartialAGamma` (C#, Go) · `partial_a_gamma` (Rust, C++)                         | `number` \| `null`                                 |          | Partial A Gamma [range 0.01..10].                                                                                                                                                                                                           |
| `partialAInBlack` (TypeScript, WebAssembly, Java, Python) · `PartialAInBlack` (C#, Go) · `partial_a_in_black` (Rust, C++)                  | `number` \| `null`                                 |          | Partial A In Black [range 0..255].                                                                                                                                                                                                          |
| `partialAInWhite` (TypeScript, WebAssembly, Java, Python) · `PartialAInWhite` (C#, Go) · `partial_a_in_white` (Rust, C++)                  | `number` \| `null`                                 |          | Partial A In White [range 0..255].                                                                                                                                                                                                          |
| `partialAOutBlack` (TypeScript, WebAssembly, Java, Python) · `PartialAOutBlack` (C#, Go) · `partial_a_out_black` (Rust, C++)               | `number` \| `null`                                 |          | Partial A Out Black [range 0..255].                                                                                                                                                                                                         |
| `partialAOutWhite` (TypeScript, WebAssembly, Java, Python) · `PartialAOutWhite` (C#, Go) · `partial_a_out_white` (Rust, C++)               | `number` \| `null`                                 |          | Partial A Out White [range 0..255].                                                                                                                                                                                                         |
| `partialBGamma` (TypeScript, WebAssembly, Java, Python) · `PartialBGamma` (C#, Go) · `partial_b_gamma` (Rust, C++)                         | `number` \| `null`                                 |          | Partial B Gamma [range 0.01..10].                                                                                                                                                                                                           |
| `partialBInBlack` (TypeScript, WebAssembly, Java, Python) · `PartialBInBlack` (C#, Go) · `partial_b_in_black` (Rust, C++)                  | `number` \| `null`                                 |          | Partial B In Black [range 0..255].                                                                                                                                                                                                          |
| `partialBInWhite` (TypeScript, WebAssembly, Java, Python) · `PartialBInWhite` (C#, Go) · `partial_b_in_white` (Rust, C++)                  | `number` \| `null`                                 |          | Partial B In White [range 0..255].                                                                                                                                                                                                          |
| `partialBOutBlack` (TypeScript, WebAssembly, Java, Python) · `PartialBOutBlack` (C#, Go) · `partial_b_out_black` (Rust, C++)               | `number` \| `null`                                 |          | Partial B Out Black [range 0..255].                                                                                                                                                                                                         |
| `partialBOutWhite` (TypeScript, WebAssembly, Java, Python) · `PartialBOutWhite` (C#, Go) · `partial_b_out_white` (Rust, C++)               | `number` \| `null`                                 |          | Partial B Out White [range 0..255].                                                                                                                                                                                                         |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                                | `integer` \| `null`                                |          | View (0: Source, 1: Uncorrected Matte Partial A, 2: Corrected Matte Partial A, 3: Uncorrected Matte Partial B, 4: Corrected Matte Partial B, 5: Uncorrected Matte, 6: Corrected Matte, 7: Final Output, 8: [A, B, Matte] Corrected, Final). |
| `whiteLevel` (TypeScript, WebAssembly, Java, Python) · `WhiteLevel` (C#, Go) · `white_level` (Rust, C++)                                   | `number` \| `null`                                 |          | Matte In White [range 0..255].                                                                                                                                                                                                              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorRange {#createColorRange}

Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createColorRange(
    fuzziness,
    colorSpace,
    minL,
    maxL,
    minA,
    maxA,
    minB,
    maxB
);
```

```ts [WebAssembly]
const result = KeyingEffects.createColorRange(options);
```

```csharp [C#]
var result = KeyingEffects.CreateColorRange(fuzziness, colorSpace, minL, maxL, minA, maxA, minB, maxB);
```

```java [Java]
var result = KeyingEffects.createColorRange(fuzziness, colorSpace, minL, maxL, minA, maxA, minB, maxB);
```

```python [Python]
result = KeyingEffects.create_color_range(fuzziness, colorSpace, minL, maxL, minA, maxA, minB, maxB)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateColorRange(ctx, options.CreateColorRangeOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_color_range(CreateColorRangeOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_color_range(fuzziness, color_space, min_l, max_l, min_a, max_a, min_b, max_b);
```

:::

**Parameters** (the fields of `CreateColorRangeOptions`)

| Name                                                                                                     | Type                | Required | Description                           |
| -------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------- |
| `colorSpace` (TypeScript, WebAssembly, Java, Python) · `ColorSpace` (C#, Go) · `color_space` (Rust, C++) | `integer` \| `null` |          | Color Space (0: Lab, 1: YUV, 2: RGB). |
| `fuzziness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fuzziness` (C#, Go)                    | `number` \| `null`  |          | Fuzziness [range 0..255].             |
| `maxA` (TypeScript, WebAssembly, Java, Python) · `MaxA` (C#, Go) · `max_a` (Rust, C++)                   | `number` \| `null`  |          | Max (a, U, G) [range 0..255].         |
| `maxB` (TypeScript, WebAssembly, Java, Python) · `MaxB` (C#, Go) · `max_b` (Rust, C++)                   | `number` \| `null`  |          | Max (b, V, B) [range 0..255].         |
| `maxL` (TypeScript, WebAssembly, Java, Python) · `MaxL` (C#, Go) · `max_l` (Rust, C++)                   | `number` \| `null`  |          | Max (L, Y, R) [range 0..255].         |
| `minA` (TypeScript, WebAssembly, Java, Python) · `MinA` (C#, Go) · `min_a` (Rust, C++)                   | `number` \| `null`  |          | Min (a, U, G) [range 0..255].         |
| `minB` (TypeScript, WebAssembly, Java, Python) · `MinB` (C#, Go) · `min_b` (Rust, C++)                   | `number` \| `null`  |          | Min (b, V, B) [range 0..255].         |
| `minL` (TypeScript, WebAssembly, Java, Python) · `MinL` (C#, Go) · `min_l` (Rust, C++)                   | `number` \| `null`  |          | Min (L, Y, R) [range 0..255].         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDifferenceMatte {#createDifferenceMatte}

Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createDifferenceMatte(
    view,
    differenceLayer,
    ifLayerSizesDiffer,
    matchingTolerance,
    matchingSoftness,
    blurBeforeDifference
);
```

```ts [WebAssembly]
const result = KeyingEffects.createDifferenceMatte(options);
```

```csharp [C#]
var result = KeyingEffects.CreateDifferenceMatte(view, differenceLayer, ifLayerSizesDiffer, matchingTolerance, matchingSoftness, blurBeforeDifference);
```

```java [Java]
var result = KeyingEffects.createDifferenceMatte(view, differenceLayer, ifLayerSizesDiffer, matchingTolerance, matchingSoftness, blurBeforeDifference);
```

```python [Python]
result = KeyingEffects.create_difference_matte(view, differenceLayer, ifLayerSizesDiffer, matchingTolerance, matchingSoftness, blurBeforeDifference)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateDifferenceMatte(ctx, options.CreateDifferenceMatteOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_difference_matte(CreateDifferenceMatteOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_difference_matte(view, difference_layer, if_layer_sizes_differ, matching_tolerance, matching_softness, blur_before_difference);
```

:::

**Parameters** (the fields of `CreateDifferenceMatteOptions`)

| Name                                                                                                                                    | Type                | Required | Description                                            |
| --------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------ |
| `blurBeforeDifference` (TypeScript, WebAssembly, Java, Python) · `BlurBeforeDifference` (C#, Go) · `blur_before_difference` (Rust, C++) | `number` \| `null`  |          | Blur Before Difference [range 0..1000].                |
| `differenceLayer` (TypeScript, WebAssembly, Java, Python) · `DifferenceLayer` (C#, Go) · `difference_layer` (Rust, C++)                 | `integer` \| `null` |          | Difference Layer.                                      |
| `ifLayerSizesDiffer` (TypeScript, WebAssembly, Java, Python) · `IfLayerSizesDiffer` (C#, Go) · `if_layer_sizes_differ` (Rust, C++)      | `integer` \| `null` |          | If Layer Sizes Differ (0: Center, 1: Stretch to Fit).  |
| `matchingSoftness` (TypeScript, WebAssembly, Java, Python) · `MatchingSoftness` (C#, Go) · `matching_softness` (Rust, C++)              | `number` \| `null`  |          | Matching Softness [range 0..100].                      |
| `matchingTolerance` (TypeScript, WebAssembly, Java, Python) · `MatchingTolerance` (C#, Go) · `matching_tolerance` (Rust, C++)           | `number` \| `null`  |          | Matching Tolerance [range 0..100].                     |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                             | `integer` \| `null` |          | View (0: Final Output, 1: Source Only, 2: Matte Only). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createExtract {#createExtract}

Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createExtract(
    channel,
    blackPoint,
    whitePoint,
    blackSoftness,
    whiteSoftness,
    invert
);
```

```ts [WebAssembly]
const result = KeyingEffects.createExtract(options);
```

```csharp [C#]
var result = KeyingEffects.CreateExtract(channel, blackPoint, whitePoint, blackSoftness, whiteSoftness, invert);
```

```java [Java]
var result = KeyingEffects.createExtract(channel, blackPoint, whitePoint, blackSoftness, whiteSoftness, invert);
```

```python [Python]
result = KeyingEffects.create_extract(channel, blackPoint, whitePoint, blackSoftness, whiteSoftness, invert)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateExtract(ctx, options.CreateExtractOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_extract(CreateExtractOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_extract(channel, black_point, white_point, black_softness, white_softness, invert);
```

:::

**Parameters** (the fields of `CreateExtractOptions`)

| Name                                                                                                              | Type                | Required | Description                                                  |
| ----------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------ |
| `blackPoint` (TypeScript, WebAssembly, Java, Python) · `BlackPoint` (C#, Go) · `black_point` (Rust, C++)          | `number` \| `null`  |          | Black Point [range 0..255].                                  |
| `blackSoftness` (TypeScript, WebAssembly, Java, Python) · `BlackSoftness` (C#, Go) · `black_softness` (Rust, C++) | `number` \| `null`  |          | Black Softness [range 0..255].                               |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                                 | `integer` \| `null` |          | Channel (0: Luminance, 1: Red, 2: Green, 3: Blue, 4: Alpha). |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                   | `boolean` \| `null` |          | Invert.                                                      |
| `whitePoint` (TypeScript, WebAssembly, Java, Python) · `WhitePoint` (C#, Go) · `white_point` (Rust, C++)          | `number` \| `null`  |          | White Point [range 0..255].                                  |
| `whiteSoftness` (TypeScript, WebAssembly, Java, Python) · `WhiteSoftness` (C#, Go) · `white_softness` (Rust, C++) | `number` \| `null`  |          | White Softness [range 0..255].                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createInnerOuterKey {#createInnerOuterKey}

Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createInnerOuterKey(
    foreground,
    additionalForegroundForeground1,
    additionalForegroundForeground2,
    additionalForegroundForeground3,
    additionalForegroundForeground4,
    additionalForegroundForeground5,
    additionalForegroundForeground6,
    additionalForegroundForeground7,
    additionalForegroundForeground8,
    additionalForegroundForeground9,
    additionalForegroundForeground10,
    background,
    additionalBackgroundBackground1,
    additionalBackgroundBackground2,
    additionalBackgroundBackground3,
    additionalBackgroundBackground4,
    additionalBackgroundBackground5,
    additionalBackgroundBackground6,
    additionalBackgroundBackground7,
    additionalBackgroundBackground8,
    additionalBackgroundBackground9,
    additionalBackgroundBackground10,
    cleanupForegroundCleanupForeground1Path,
    cleanupForegroundCleanupForeground1BrushRadius,
    cleanupForegroundCleanupForeground1BrushPressure,
    cleanupForegroundCleanupForeground2Path,
    cleanupForegroundCleanupForeground2BrushRadius,
    cleanupForegroundCleanupForeground2BrushPressure,
    cleanupForegroundCleanupForeground3Path,
    cleanupForegroundCleanupForeground3BrushRadius,
    cleanupForegroundCleanupForeground3BrushPressure,
    cleanupForegroundCleanupForeground4Path,
    cleanupForegroundCleanupForeground4BrushRadius,
    cleanupForegroundCleanupForeground4BrushPressure,
    cleanupForegroundCleanupForeground5Path,
    cleanupForegroundCleanupForeground5BrushRadius,
    cleanupForegroundCleanupForeground5BrushPressure,
    cleanupForegroundCleanupForeground6Path,
    cleanupForegroundCleanupForeground6BrushRadius,
    cleanupForegroundCleanupForeground6BrushPressure,
    cleanupForegroundCleanupForeground7Path,
    cleanupForegroundCleanupForeground7BrushRadius,
    cleanupForegroundCleanupForeground7BrushPressure,
    cleanupForegroundCleanupForeground8Path,
    cleanupForegroundCleanupForeground8BrushRadius,
    cleanupForegroundCleanupForeground8BrushPressure,
    cleanupForegroundCleanupForeground9Path,
    cleanupForegroundCleanupForeground9BrushRadius,
    cleanupForegroundCleanupForeground9BrushPressure,
    cleanupForegroundCleanupForeground10Path,
    cleanupForegroundCleanupForeground10BrushRadius,
    cleanupForegroundCleanupForeground10BrushPressure,
    cleanupBackgroundCleanupBackground1Path,
    cleanupBackgroundCleanupBackground1BrushRadius,
    cleanupBackgroundCleanupBackground1BrushPressure,
    cleanupBackgroundCleanupBackground2Path,
    cleanupBackgroundCleanupBackground2BrushRadius,
    cleanupBackgroundCleanupBackground2BrushPressure,
    cleanupBackgroundCleanupBackground3Path,
    cleanupBackgroundCleanupBackground3BrushRadius,
    cleanupBackgroundCleanupBackground3BrushPressure,
    cleanupBackgroundCleanupBackground4Path,
    cleanupBackgroundCleanupBackground4BrushRadius,
    cleanupBackgroundCleanupBackground4BrushPressure,
    cleanupBackgroundCleanupBackground5Path,
    cleanupBackgroundCleanupBackground5BrushRadius,
    cleanupBackgroundCleanupBackground5BrushPressure,
    cleanupBackgroundCleanupBackground6Path,
    cleanupBackgroundCleanupBackground6BrushRadius,
    cleanupBackgroundCleanupBackground6BrushPressure,
    cleanupBackgroundCleanupBackground7Path,
    cleanupBackgroundCleanupBackground7BrushRadius,
    cleanupBackgroundCleanupBackground7BrushPressure,
    cleanupBackgroundCleanupBackground8Path,
    cleanupBackgroundCleanupBackground8BrushRadius,
    cleanupBackgroundCleanupBackground8BrushPressure,
    cleanupBackgroundCleanupBackground9Path,
    cleanupBackgroundCleanupBackground9BrushRadius,
    cleanupBackgroundCleanupBackground9BrushPressure,
    cleanupBackgroundCleanupBackground10Path,
    cleanupBackgroundCleanupBackground10BrushRadius,
    cleanupBackgroundCleanupBackground10BrushPressure,
    singleMaskHighlightRadius,
    edgeThin,
    edgeFeather,
    edgeThreshold,
    invertExtraction,
    blendWithOriginal
);
```

```ts [WebAssembly]
const result = KeyingEffects.createInnerOuterKey(options);
```

```csharp [C#]
var result = KeyingEffects.CreateInnerOuterKey(foreground, additionalForegroundForeground1, additionalForegroundForeground2, additionalForegroundForeground3, additionalForegroundForeground4, additionalForegroundForeground5, additionalForegroundForeground6, additionalForegroundForeground7, additionalForegroundForeground8, additionalForegroundForeground9, additionalForegroundForeground10, background, additionalBackgroundBackground1, additionalBackgroundBackground2, additionalBackgroundBackground3, additionalBackgroundBackground4, additionalBackgroundBackground5, additionalBackgroundBackground6, additionalBackgroundBackground7, additionalBackgroundBackground8, additionalBackgroundBackground9, additionalBackgroundBackground10, cleanupForegroundCleanupForeground1Path, cleanupForegroundCleanupForeground1BrushRadius, cleanupForegroundCleanupForeground1BrushPressure, cleanupForegroundCleanupForeground2Path, cleanupForegroundCleanupForeground2BrushRadius, cleanupForegroundCleanupForeground2BrushPressure, cleanupForegroundCleanupForeground3Path, cleanupForegroundCleanupForeground3BrushRadius, cleanupForegroundCleanupForeground3BrushPressure, cleanupForegroundCleanupForeground4Path, cleanupForegroundCleanupForeground4BrushRadius, cleanupForegroundCleanupForeground4BrushPressure, cleanupForegroundCleanupForeground5Path, cleanupForegroundCleanupForeground5BrushRadius, cleanupForegroundCleanupForeground5BrushPressure, cleanupForegroundCleanupForeground6Path, cleanupForegroundCleanupForeground6BrushRadius, cleanupForegroundCleanupForeground6BrushPressure, cleanupForegroundCleanupForeground7Path, cleanupForegroundCleanupForeground7BrushRadius, cleanupForegroundCleanupForeground7BrushPressure, cleanupForegroundCleanupForeground8Path, cleanupForegroundCleanupForeground8BrushRadius, cleanupForegroundCleanupForeground8BrushPressure, cleanupForegroundCleanupForeground9Path, cleanupForegroundCleanupForeground9BrushRadius, cleanupForegroundCleanupForeground9BrushPressure, cleanupForegroundCleanupForeground10Path, cleanupForegroundCleanupForeground10BrushRadius, cleanupForegroundCleanupForeground10BrushPressure, cleanupBackgroundCleanupBackground1Path, cleanupBackgroundCleanupBackground1BrushRadius, cleanupBackgroundCleanupBackground1BrushPressure, cleanupBackgroundCleanupBackground2Path, cleanupBackgroundCleanupBackground2BrushRadius, cleanupBackgroundCleanupBackground2BrushPressure, cleanupBackgroundCleanupBackground3Path, cleanupBackgroundCleanupBackground3BrushRadius, cleanupBackgroundCleanupBackground3BrushPressure, cleanupBackgroundCleanupBackground4Path, cleanupBackgroundCleanupBackground4BrushRadius, cleanupBackgroundCleanupBackground4BrushPressure, cleanupBackgroundCleanupBackground5Path, cleanupBackgroundCleanupBackground5BrushRadius, cleanupBackgroundCleanupBackground5BrushPressure, cleanupBackgroundCleanupBackground6Path, cleanupBackgroundCleanupBackground6BrushRadius, cleanupBackgroundCleanupBackground6BrushPressure, cleanupBackgroundCleanupBackground7Path, cleanupBackgroundCleanupBackground7BrushRadius, cleanupBackgroundCleanupBackground7BrushPressure, cleanupBackgroundCleanupBackground8Path, cleanupBackgroundCleanupBackground8BrushRadius, cleanupBackgroundCleanupBackground8BrushPressure, cleanupBackgroundCleanupBackground9Path, cleanupBackgroundCleanupBackground9BrushRadius, cleanupBackgroundCleanupBackground9BrushPressure, cleanupBackgroundCleanupBackground10Path, cleanupBackgroundCleanupBackground10BrushRadius, cleanupBackgroundCleanupBackground10BrushPressure, singleMaskHighlightRadius, edgeThin, edgeFeather, edgeThreshold, invertExtraction, blendWithOriginal);
```

```java [Java]
var result = KeyingEffects.createInnerOuterKey(foreground, additionalForegroundForeground1, additionalForegroundForeground2, additionalForegroundForeground3, additionalForegroundForeground4, additionalForegroundForeground5, additionalForegroundForeground6, additionalForegroundForeground7, additionalForegroundForeground8, additionalForegroundForeground9, additionalForegroundForeground10, background, additionalBackgroundBackground1, additionalBackgroundBackground2, additionalBackgroundBackground3, additionalBackgroundBackground4, additionalBackgroundBackground5, additionalBackgroundBackground6, additionalBackgroundBackground7, additionalBackgroundBackground8, additionalBackgroundBackground9, additionalBackgroundBackground10, cleanupForegroundCleanupForeground1Path, cleanupForegroundCleanupForeground1BrushRadius, cleanupForegroundCleanupForeground1BrushPressure, cleanupForegroundCleanupForeground2Path, cleanupForegroundCleanupForeground2BrushRadius, cleanupForegroundCleanupForeground2BrushPressure, cleanupForegroundCleanupForeground3Path, cleanupForegroundCleanupForeground3BrushRadius, cleanupForegroundCleanupForeground3BrushPressure, cleanupForegroundCleanupForeground4Path, cleanupForegroundCleanupForeground4BrushRadius, cleanupForegroundCleanupForeground4BrushPressure, cleanupForegroundCleanupForeground5Path, cleanupForegroundCleanupForeground5BrushRadius, cleanupForegroundCleanupForeground5BrushPressure, cleanupForegroundCleanupForeground6Path, cleanupForegroundCleanupForeground6BrushRadius, cleanupForegroundCleanupForeground6BrushPressure, cleanupForegroundCleanupForeground7Path, cleanupForegroundCleanupForeground7BrushRadius, cleanupForegroundCleanupForeground7BrushPressure, cleanupForegroundCleanupForeground8Path, cleanupForegroundCleanupForeground8BrushRadius, cleanupForegroundCleanupForeground8BrushPressure, cleanupForegroundCleanupForeground9Path, cleanupForegroundCleanupForeground9BrushRadius, cleanupForegroundCleanupForeground9BrushPressure, cleanupForegroundCleanupForeground10Path, cleanupForegroundCleanupForeground10BrushRadius, cleanupForegroundCleanupForeground10BrushPressure, cleanupBackgroundCleanupBackground1Path, cleanupBackgroundCleanupBackground1BrushRadius, cleanupBackgroundCleanupBackground1BrushPressure, cleanupBackgroundCleanupBackground2Path, cleanupBackgroundCleanupBackground2BrushRadius, cleanupBackgroundCleanupBackground2BrushPressure, cleanupBackgroundCleanupBackground3Path, cleanupBackgroundCleanupBackground3BrushRadius, cleanupBackgroundCleanupBackground3BrushPressure, cleanupBackgroundCleanupBackground4Path, cleanupBackgroundCleanupBackground4BrushRadius, cleanupBackgroundCleanupBackground4BrushPressure, cleanupBackgroundCleanupBackground5Path, cleanupBackgroundCleanupBackground5BrushRadius, cleanupBackgroundCleanupBackground5BrushPressure, cleanupBackgroundCleanupBackground6Path, cleanupBackgroundCleanupBackground6BrushRadius, cleanupBackgroundCleanupBackground6BrushPressure, cleanupBackgroundCleanupBackground7Path, cleanupBackgroundCleanupBackground7BrushRadius, cleanupBackgroundCleanupBackground7BrushPressure, cleanupBackgroundCleanupBackground8Path, cleanupBackgroundCleanupBackground8BrushRadius, cleanupBackgroundCleanupBackground8BrushPressure, cleanupBackgroundCleanupBackground9Path, cleanupBackgroundCleanupBackground9BrushRadius, cleanupBackgroundCleanupBackground9BrushPressure, cleanupBackgroundCleanupBackground10Path, cleanupBackgroundCleanupBackground10BrushRadius, cleanupBackgroundCleanupBackground10BrushPressure, singleMaskHighlightRadius, edgeThin, edgeFeather, edgeThreshold, invertExtraction, blendWithOriginal);
```

```python [Python]
result = KeyingEffects.create_inner_outer_key(foreground, additionalForegroundForeground1, additionalForegroundForeground2, additionalForegroundForeground3, additionalForegroundForeground4, additionalForegroundForeground5, additionalForegroundForeground6, additionalForegroundForeground7, additionalForegroundForeground8, additionalForegroundForeground9, additionalForegroundForeground10, background, additionalBackgroundBackground1, additionalBackgroundBackground2, additionalBackgroundBackground3, additionalBackgroundBackground4, additionalBackgroundBackground5, additionalBackgroundBackground6, additionalBackgroundBackground7, additionalBackgroundBackground8, additionalBackgroundBackground9, additionalBackgroundBackground10, cleanupForegroundCleanupForeground1Path, cleanupForegroundCleanupForeground1BrushRadius, cleanupForegroundCleanupForeground1BrushPressure, cleanupForegroundCleanupForeground2Path, cleanupForegroundCleanupForeground2BrushRadius, cleanupForegroundCleanupForeground2BrushPressure, cleanupForegroundCleanupForeground3Path, cleanupForegroundCleanupForeground3BrushRadius, cleanupForegroundCleanupForeground3BrushPressure, cleanupForegroundCleanupForeground4Path, cleanupForegroundCleanupForeground4BrushRadius, cleanupForegroundCleanupForeground4BrushPressure, cleanupForegroundCleanupForeground5Path, cleanupForegroundCleanupForeground5BrushRadius, cleanupForegroundCleanupForeground5BrushPressure, cleanupForegroundCleanupForeground6Path, cleanupForegroundCleanupForeground6BrushRadius, cleanupForegroundCleanupForeground6BrushPressure, cleanupForegroundCleanupForeground7Path, cleanupForegroundCleanupForeground7BrushRadius, cleanupForegroundCleanupForeground7BrushPressure, cleanupForegroundCleanupForeground8Path, cleanupForegroundCleanupForeground8BrushRadius, cleanupForegroundCleanupForeground8BrushPressure, cleanupForegroundCleanupForeground9Path, cleanupForegroundCleanupForeground9BrushRadius, cleanupForegroundCleanupForeground9BrushPressure, cleanupForegroundCleanupForeground10Path, cleanupForegroundCleanupForeground10BrushRadius, cleanupForegroundCleanupForeground10BrushPressure, cleanupBackgroundCleanupBackground1Path, cleanupBackgroundCleanupBackground1BrushRadius, cleanupBackgroundCleanupBackground1BrushPressure, cleanupBackgroundCleanupBackground2Path, cleanupBackgroundCleanupBackground2BrushRadius, cleanupBackgroundCleanupBackground2BrushPressure, cleanupBackgroundCleanupBackground3Path, cleanupBackgroundCleanupBackground3BrushRadius, cleanupBackgroundCleanupBackground3BrushPressure, cleanupBackgroundCleanupBackground4Path, cleanupBackgroundCleanupBackground4BrushRadius, cleanupBackgroundCleanupBackground4BrushPressure, cleanupBackgroundCleanupBackground5Path, cleanupBackgroundCleanupBackground5BrushRadius, cleanupBackgroundCleanupBackground5BrushPressure, cleanupBackgroundCleanupBackground6Path, cleanupBackgroundCleanupBackground6BrushRadius, cleanupBackgroundCleanupBackground6BrushPressure, cleanupBackgroundCleanupBackground7Path, cleanupBackgroundCleanupBackground7BrushRadius, cleanupBackgroundCleanupBackground7BrushPressure, cleanupBackgroundCleanupBackground8Path, cleanupBackgroundCleanupBackground8BrushRadius, cleanupBackgroundCleanupBackground8BrushPressure, cleanupBackgroundCleanupBackground9Path, cleanupBackgroundCleanupBackground9BrushRadius, cleanupBackgroundCleanupBackground9BrushPressure, cleanupBackgroundCleanupBackground10Path, cleanupBackgroundCleanupBackground10BrushRadius, cleanupBackgroundCleanupBackground10BrushPressure, singleMaskHighlightRadius, edgeThin, edgeFeather, edgeThreshold, invertExtraction, blendWithOriginal)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateInnerOuterKey(ctx, options.CreateInnerOuterKeyOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_inner_outer_key(CreateInnerOuterKeyOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_inner_outer_key(foreground, additional_foreground_foreground1, additional_foreground_foreground2, additional_foreground_foreground3, additional_foreground_foreground4, additional_foreground_foreground5, additional_foreground_foreground6, additional_foreground_foreground7, additional_foreground_foreground8, additional_foreground_foreground9, additional_foreground_foreground10, background, additional_background_background1, additional_background_background2, additional_background_background3, additional_background_background4, additional_background_background5, additional_background_background6, additional_background_background7, additional_background_background8, additional_background_background9, additional_background_background10, cleanup_foreground_cleanup_foreground1_path, cleanup_foreground_cleanup_foreground1_brush_radius, cleanup_foreground_cleanup_foreground1_brush_pressure, cleanup_foreground_cleanup_foreground2_path, cleanup_foreground_cleanup_foreground2_brush_radius, cleanup_foreground_cleanup_foreground2_brush_pressure, cleanup_foreground_cleanup_foreground3_path, cleanup_foreground_cleanup_foreground3_brush_radius, cleanup_foreground_cleanup_foreground3_brush_pressure, cleanup_foreground_cleanup_foreground4_path, cleanup_foreground_cleanup_foreground4_brush_radius, cleanup_foreground_cleanup_foreground4_brush_pressure, cleanup_foreground_cleanup_foreground5_path, cleanup_foreground_cleanup_foreground5_brush_radius, cleanup_foreground_cleanup_foreground5_brush_pressure, cleanup_foreground_cleanup_foreground6_path, cleanup_foreground_cleanup_foreground6_brush_radius, cleanup_foreground_cleanup_foreground6_brush_pressure, cleanup_foreground_cleanup_foreground7_path, cleanup_foreground_cleanup_foreground7_brush_radius, cleanup_foreground_cleanup_foreground7_brush_pressure, cleanup_foreground_cleanup_foreground8_path, cleanup_foreground_cleanup_foreground8_brush_radius, cleanup_foreground_cleanup_foreground8_brush_pressure, cleanup_foreground_cleanup_foreground9_path, cleanup_foreground_cleanup_foreground9_brush_radius, cleanup_foreground_cleanup_foreground9_brush_pressure, cleanup_foreground_cleanup_foreground10_path, cleanup_foreground_cleanup_foreground10_brush_radius, cleanup_foreground_cleanup_foreground10_brush_pressure, cleanup_background_cleanup_background1_path, cleanup_background_cleanup_background1_brush_radius, cleanup_background_cleanup_background1_brush_pressure, cleanup_background_cleanup_background2_path, cleanup_background_cleanup_background2_brush_radius, cleanup_background_cleanup_background2_brush_pressure, cleanup_background_cleanup_background3_path, cleanup_background_cleanup_background3_brush_radius, cleanup_background_cleanup_background3_brush_pressure, cleanup_background_cleanup_background4_path, cleanup_background_cleanup_background4_brush_radius, cleanup_background_cleanup_background4_brush_pressure, cleanup_background_cleanup_background5_path, cleanup_background_cleanup_background5_brush_radius, cleanup_background_cleanup_background5_brush_pressure, cleanup_background_cleanup_background6_path, cleanup_background_cleanup_background6_brush_radius, cleanup_background_cleanup_background6_brush_pressure, cleanup_background_cleanup_background7_path, cleanup_background_cleanup_background7_brush_radius, cleanup_background_cleanup_background7_brush_pressure, cleanup_background_cleanup_background8_path, cleanup_background_cleanup_background8_brush_radius, cleanup_background_cleanup_background8_brush_pressure, cleanup_background_cleanup_background9_path, cleanup_background_cleanup_background9_brush_radius, cleanup_background_cleanup_background9_brush_pressure, cleanup_background_cleanup_background10_path, cleanup_background_cleanup_background10_brush_radius, cleanup_background_cleanup_background10_brush_pressure, single_mask_highlight_radius, edge_thin, edge_feather, edge_threshold, invert_extraction, blend_with_original);
```

:::

**Parameters** (the fields of `CreateInnerOuterKeyOptions`)

| Name                                                                                                                                                                                                                              | Type                | Required | Description                                                                                                                                     |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `additionalBackgroundBackground1` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground1` (C#, Go) · `additional_background_background1` (Rust, C++)                                                          | `integer` \| `null` |          | Background 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalBackgroundBackground10` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground10` (C#, Go) · `additional_background_background10` (Rust, C++)                                                       | `integer` \| `null` |          | Background 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).        |
| `additionalBackgroundBackground2` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground2` (C#, Go) · `additional_background_background2` (Rust, C++)                                                          | `integer` \| `null` |          | Background 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalBackgroundBackground3` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground3` (C#, Go) · `additional_background_background3` (Rust, C++)                                                          | `integer` \| `null` |          | Background 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalBackgroundBackground4` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground4` (C#, Go) · `additional_background_background4` (Rust, C++)                                                          | `integer` \| `null` |          | Background 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalBackgroundBackground5` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground5` (C#, Go) · `additional_background_background5` (Rust, C++)                                                          | `integer` \| `null` |          | Background 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalBackgroundBackground6` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground6` (C#, Go) · `additional_background_background6` (Rust, C++)                                                          | `integer` \| `null` |          | Background 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalBackgroundBackground7` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground7` (C#, Go) · `additional_background_background7` (Rust, C++)                                                          | `integer` \| `null` |          | Background 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalBackgroundBackground8` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground8` (C#, Go) · `additional_background_background8` (Rust, C++)                                                          | `integer` \| `null` |          | Background 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalBackgroundBackground9` (TypeScript, WebAssembly, Java, Python) · `AdditionalBackgroundBackground9` (C#, Go) · `additional_background_background9` (Rust, C++)                                                          | `integer` \| `null` |          | Background 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground1` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground1` (C#, Go) · `additional_foreground_foreground1` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground10` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground10` (C#, Go) · `additional_foreground_foreground10` (Rust, C++)                                                       | `integer` \| `null` |          | Foreground 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).        |
| `additionalForegroundForeground2` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground2` (C#, Go) · `additional_foreground_foreground2` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground3` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground3` (C#, Go) · `additional_foreground_foreground3` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground4` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground4` (C#, Go) · `additional_foreground_foreground4` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground5` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground5` (C#, Go) · `additional_foreground_foreground5` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground6` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground6` (C#, Go) · `additional_foreground_foreground6` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground7` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground7` (C#, Go) · `additional_foreground_foreground7` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground8` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground8` (C#, Go) · `additional_foreground_foreground8` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `additionalForegroundForeground9` (TypeScript, WebAssembly, Java, Python) · `AdditionalForegroundForeground9` (C#, Go) · `additional_foreground_foreground9` (Rust, C++)                                                          | `integer` \| `null` |          | Foreground 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).         |
| `background` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Background` (C#, Go)                                                                                                                                           | `integer` \| `null` |          | Background (Outside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10). |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++)                                                                                                    | `number` \| `null`  |          | Blend with Original [range 0..100].                                                                                                             |
| `cleanupBackgroundCleanupBackground10BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground10BrushPressure` (C#, Go) · `cleanup_background_cleanup_background10_brush_pressure` (Rust, C++) | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground10BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground10BrushRadius` (C#, Go) · `cleanup_background_cleanup_background10_brush_radius` (Rust, C++)       | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground10Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground10Path` (C#, Go) · `cleanup_background_cleanup_background10_path` (Rust, C++)                             | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground1BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground1BrushPressure` (C#, Go) · `cleanup_background_cleanup_background1_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground1BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground1BrushRadius` (C#, Go) · `cleanup_background_cleanup_background1_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground1Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground1Path` (C#, Go) · `cleanup_background_cleanup_background1_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground2BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground2BrushPressure` (C#, Go) · `cleanup_background_cleanup_background2_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground2BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground2BrushRadius` (C#, Go) · `cleanup_background_cleanup_background2_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground2Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground2Path` (C#, Go) · `cleanup_background_cleanup_background2_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground3BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground3BrushPressure` (C#, Go) · `cleanup_background_cleanup_background3_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground3BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground3BrushRadius` (C#, Go) · `cleanup_background_cleanup_background3_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground3Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground3Path` (C#, Go) · `cleanup_background_cleanup_background3_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground4BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground4BrushPressure` (C#, Go) · `cleanup_background_cleanup_background4_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground4BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground4BrushRadius` (C#, Go) · `cleanup_background_cleanup_background4_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground4Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground4Path` (C#, Go) · `cleanup_background_cleanup_background4_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground5BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground5BrushPressure` (C#, Go) · `cleanup_background_cleanup_background5_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground5BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground5BrushRadius` (C#, Go) · `cleanup_background_cleanup_background5_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground5Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground5Path` (C#, Go) · `cleanup_background_cleanup_background5_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground6BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground6BrushPressure` (C#, Go) · `cleanup_background_cleanup_background6_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground6BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground6BrushRadius` (C#, Go) · `cleanup_background_cleanup_background6_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground6Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground6Path` (C#, Go) · `cleanup_background_cleanup_background6_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground7BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground7BrushPressure` (C#, Go) · `cleanup_background_cleanup_background7_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground7BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground7BrushRadius` (C#, Go) · `cleanup_background_cleanup_background7_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground7Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground7Path` (C#, Go) · `cleanup_background_cleanup_background7_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground8BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground8BrushPressure` (C#, Go) · `cleanup_background_cleanup_background8_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground8BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground8BrushRadius` (C#, Go) · `cleanup_background_cleanup_background8_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground8Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground8Path` (C#, Go) · `cleanup_background_cleanup_background8_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupBackgroundCleanupBackground9BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground9BrushPressure` (C#, Go) · `cleanup_background_cleanup_background9_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupBackgroundCleanupBackground9BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground9BrushRadius` (C#, Go) · `cleanup_background_cleanup_background9_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupBackgroundCleanupBackground9Path` (TypeScript, WebAssembly, Java, Python) · `CleanupBackgroundCleanupBackground9Path` (C#, Go) · `cleanup_background_cleanup_background9_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground10BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground10BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground10_brush_pressure` (Rust, C++) | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground10BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground10BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground10_brush_radius` (Rust, C++)       | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground10Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground10Path` (C#, Go) · `cleanup_foreground_cleanup_foreground10_path` (Rust, C++)                             | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground1BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground1BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground1_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground1BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground1BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground1_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground1Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground1Path` (C#, Go) · `cleanup_foreground_cleanup_foreground1_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground2BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground2BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground2_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground2BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground2BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground2_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground2Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground2Path` (C#, Go) · `cleanup_foreground_cleanup_foreground2_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground3BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground3BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground3_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground3BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground3BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground3_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground3Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground3Path` (C#, Go) · `cleanup_foreground_cleanup_foreground3_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground4BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground4BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground4_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground4BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground4BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground4_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground4Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground4Path` (C#, Go) · `cleanup_foreground_cleanup_foreground4_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground5BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground5BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground5_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground5BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground5BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground5_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground5Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground5Path` (C#, Go) · `cleanup_foreground_cleanup_foreground5_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground6BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground6BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground6_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground6BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground6BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground6_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground6Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground6Path` (C#, Go) · `cleanup_foreground_cleanup_foreground6_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground7BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground7BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground7_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground7BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground7BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground7_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground7Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground7Path` (C#, Go) · `cleanup_foreground_cleanup_foreground7_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground8BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground8BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground8_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground8BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground8BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground8_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground8Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground8Path` (C#, Go) · `cleanup_foreground_cleanup_foreground8_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `cleanupForegroundCleanupForeground9BrushPressure` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground9BrushPressure` (C#, Go) · `cleanup_foreground_cleanup_foreground9_brush_pressure` (Rust, C++)    | `number` \| `null`  |          | Brush Pressure [range 0..100].                                                                                                                  |
| `cleanupForegroundCleanupForeground9BrushRadius` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground9BrushRadius` (C#, Go) · `cleanup_foreground_cleanup_foreground9_brush_radius` (Rust, C++)          | `number` \| `null`  |          | Brush Radius [range 0..1000].                                                                                                                   |
| `cleanupForegroundCleanupForeground9Path` (TypeScript, WebAssembly, Java, Python) · `CleanupForegroundCleanupForeground9Path` (C#, Go) · `cleanup_foreground_cleanup_foreground9_path` (Rust, C++)                                | `integer` \| `null` |          | Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                 |
| `edgeFeather` (TypeScript, WebAssembly, Java, Python) · `EdgeFeather` (C#, Go) · `edge_feather` (Rust, C++)                                                                                                                       | `number` \| `null`  |          | Edge Feather [range 0..100].                                                                                                                    |
| `edgeThin` (TypeScript, WebAssembly, Java, Python) · `EdgeThin` (C#, Go) · `edge_thin` (Rust, C++)                                                                                                                                | `number` \| `null`  |          | Edge Thin [range -10..10].                                                                                                                      |
| `edgeThreshold` (TypeScript, WebAssembly, Java, Python) · `EdgeThreshold` (C#, Go) · `edge_threshold` (Rust, C++)                                                                                                                 | `number` \| `null`  |          | Edge Threshold [range 0..100].                                                                                                                  |
| `foreground` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Foreground` (C#, Go)                                                                                                                                           | `integer` \| `null` |          | Foreground (Inside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).  |
| `invertExtraction` (TypeScript, WebAssembly, Java, Python) · `InvertExtraction` (C#, Go) · `invert_extraction` (Rust, C++)                                                                                                        | `boolean` \| `null` |          | Invert Extraction.                                                                                                                              |
| `singleMaskHighlightRadius` (TypeScript, WebAssembly, Java, Python) · `SingleMaskHighlightRadius` (C#, Go) · `single_mask_highlight_radius` (Rust, C++)                                                                           | `number` \| `null`  |          | Single Mask Highlight Radius [range 0..100].                                                                                                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createKeyCleaner {#createKeyCleaner}

Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createKeyCleaner(
    additionalEdgeRadius,
    reduceChatter,
    alphaContrast,
    strength
);
```

```ts [WebAssembly]
const result = KeyingEffects.createKeyCleaner(options);
```

```csharp [C#]
var result = KeyingEffects.CreateKeyCleaner(additionalEdgeRadius, reduceChatter, alphaContrast, strength);
```

```java [Java]
var result = KeyingEffects.createKeyCleaner(additionalEdgeRadius, reduceChatter, alphaContrast, strength);
```

```python [Python]
result = KeyingEffects.create_key_cleaner(additionalEdgeRadius, reduceChatter, alphaContrast, strength)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateKeyCleaner(ctx, options.CreateKeyCleanerOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_key_cleaner(CreateKeyCleanerOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_key_cleaner(additional_edge_radius, reduce_chatter, alpha_contrast, strength);
```

:::

**Parameters** (the fields of `CreateKeyCleanerOptions`)

| Name                                                                                                                                    | Type                | Required | Description                            |
| --------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------- |
| `additionalEdgeRadius` (TypeScript, WebAssembly, Java, Python) · `AdditionalEdgeRadius` (C#, Go) · `additional_edge_radius` (Rust, C++) | `number` \| `null`  |          | Additional Edge Radius [range 0..100]. |
| `alphaContrast` (TypeScript, WebAssembly, Java, Python) · `AlphaContrast` (C#, Go) · `alpha_contrast` (Rust, C++)                       | `number` \| `null`  |          | Alpha Contrast [range 100..500].       |
| `reduceChatter` (TypeScript, WebAssembly, Java, Python) · `ReduceChatter` (C#, Go) · `reduce_chatter` (Rust, C++)                       | `boolean` \| `null` |          | Reduce Chatter.                        |
| `strength` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strength` (C#, Go)                                                     | `number` \| `null`  |          | Strength [range 0..100].               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLinearColorKey {#createLinearColorKey}

Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createLinearColorKey(
    view,
    keyColor,
    matchColors,
    tolerance,
    softness,
    keyOperation
);
```

```ts [WebAssembly]
const result = KeyingEffects.createLinearColorKey(options);
```

```csharp [C#]
var result = KeyingEffects.CreateLinearColorKey(view, keyColor, matchColors, tolerance, softness, keyOperation);
```

```java [Java]
var result = KeyingEffects.createLinearColorKey(view, keyColor, matchColors, tolerance, softness, keyOperation);
```

```python [Python]
result = KeyingEffects.create_linear_color_key(view, keyColor, matchColors, tolerance, softness, keyOperation)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateLinearColorKey(ctx, options.CreateLinearColorKeyOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_linear_color_key(CreateLinearColorKeyOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_linear_color_key(view, key_color, match_colors, tolerance, softness, key_operation);
```

:::

**Parameters** (the fields of `CreateLinearColorKeyOptions`)

| Name                                                                                                           | Type                                               | Required | Description                                                 |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------------------------------------- |
| `keyColor` (TypeScript, WebAssembly, Java, Python) · `KeyColor` (C#, Go) · `key_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Key Color.                                                  |
| `keyOperation` (TypeScript, WebAssembly, Java, Python) · `KeyOperation` (C#, Go) · `key_operation` (Rust, C++) | `integer` \| `null`                                |          | Key Operation (0: Key Colors, 1: Keep Colors).              |
| `matchColors` (TypeScript, WebAssembly, Java, Python) · `MatchColors` (C#, Go) · `match_colors` (Rust, C++)    | `integer` \| `null`                                |          | Match colors (0: Using RGB, 1: Using Hue, 2: Using Chroma). |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                            | `number` \| `null`                                 |          | Matching Softness [range 0..100].                           |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                          | `number` \| `null`                                 |          | Matching Tolerance [range 0..100].                          |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                    | `integer` \| `null`                                |          | View (0: Final Output, 1: Source Only, 2: Matte Only).      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLineRemoval {#createLineRemoval}

Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createLineRemoval(
    pointA,
    pointB,
    removalStyle,
    thickness,
    slope,
    mirrorBlend,
    frameOffset
);
```

```ts [WebAssembly]
const result = KeyingEffects.createLineRemoval(options);
```

```csharp [C#]
var result = KeyingEffects.CreateLineRemoval(pointA, pointB, removalStyle, thickness, slope, mirrorBlend, frameOffset);
```

```java [Java]
var result = KeyingEffects.createLineRemoval(pointA, pointB, removalStyle, thickness, slope, mirrorBlend, frameOffset);
```

```python [Python]
result = KeyingEffects.create_line_removal(pointA, pointB, removalStyle, thickness, slope, mirrorBlend, frameOffset)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateLineRemoval(ctx, options.CreateLineRemovalOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_line_removal(CreateLineRemovalOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_line_removal(point_a, point_b, removal_style, thickness, slope, mirror_blend, frame_offset);
```

:::

**Parameters** (the fields of `CreateLineRemovalOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                                                                    |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `frameOffset` (TypeScript, WebAssembly, Java, Python) · `FrameOffset` (C#, Go) · `frame_offset` (Rust, C++)    | `number` \| `null`                                   |          | Frame Offset [range -100..100].                                                |
| `mirrorBlend` (TypeScript, WebAssembly, Java, Python) · `MirrorBlend` (C#, Go) · `mirror_blend` (Rust, C++)    | `number` \| `null`                                   |          | Mirror Blend [range 0..100].                                                   |
| `pointA` (TypeScript, WebAssembly, Java, Python) · `PointA` (C#, Go) · `point_a` (Rust, C++)                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point A.                                                                       |
| `pointB` (TypeScript, WebAssembly, Java, Python) · `PointB` (C#, Go) · `point_b` (Rust, C++)                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point B.                                                                       |
| `removalStyle` (TypeScript, WebAssembly, Java, Python) · `RemovalStyle` (C#, Go) · `removal_style` (Rust, C++) | `integer` \| `null`                                  |          | Removal Style (0: Fade, 1: Frame Offset, 2: Displace, 3: Displace Horizontal). |
| `slope` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Slope` (C#, Go)                                  | `number` \| `null`                                   |          | Slope [range 0..100].                                                          |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                          | `number` \| `null`                                   |          | Thickness [range 0..100].                                                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createScreenColorKey {#createScreenColorKey}

Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createScreenColorKey(
    view,
    unpremultiplyResult,
    screenColour,
    screenGain,
    screenBalance,
    despillBias,
    alphaBias,
    lockBiasesTogether,
    screenPreblur,
    screenMatteClipBlack,
    screenMatteClipWhite,
    screenMatteClipRollback,
    screenMatteScreenShrinkGrow,
    screenMatteScreenSoftness,
    screenMatteScreenDespotBlack,
    screenMatteScreenDespotWhite,
    screenMatteReplaceMethod,
    screenMatteReplaceColour,
    insideMaskInsideMask,
    insideMaskInsideMaskSoftness,
    insideMaskInvertInsideMask,
    insideMaskInsideReplaceMethod,
    insideMaskInsideReplaceColour,
    insideMaskSourceAlpha,
    outsideMaskOutsideMask,
    outsideMaskOutsideMaskSoftness,
    outsideMaskInvertOutsideMask,
    foregroundColourCorrectionEnableColourCorrection,
    foregroundColourCorrectionSaturation,
    foregroundColourCorrectionContrast,
    foregroundColourCorrectionBrightness,
    foregroundColourCorrectionColourSuppression,
    foregroundColourCorrectionSuppressionBalance,
    foregroundColourCorrectionSuppressionAmount,
    foregroundColourCorrectionColourBalanceHue,
    foregroundColourCorrectionColourBalanceSaturation,
    edgeColourCorrectionEnableEdgeColourCorrection,
    edgeColourCorrectionEdgeHardness,
    edgeColourCorrectionEdgeSoftness,
    edgeColourCorrectionEdgeGrow,
    edgeColourCorrectionEdgeSaturation,
    edgeColourCorrectionEdgeContrast,
    edgeColourCorrectionEdgeBrightness,
    edgeColourCorrectionEdgeColourSuppression,
    edgeColourCorrectionEdgeSuppressionBalance,
    edgeColourCorrectionEdgeSuppressionAmount,
    edgeColourCorrectionEdgeColourBalanceHue,
    edgeColourCorrectionEdgeColourBalanceSaturation,
    sourceCropsXMethod,
    sourceCropsYMethod,
    sourceCropsEdgeColour,
    sourceCropsEdgeColourAlpha,
    sourceCropsCropLeft,
    sourceCropsCropRight,
    sourceCropsCropTop,
    sourceCropsCropBottom
);
```

```ts [WebAssembly]
const result = KeyingEffects.createScreenColorKey(options);
```

```csharp [C#]
var result = KeyingEffects.CreateScreenColorKey(view, unpremultiplyResult, screenColour, screenGain, screenBalance, despillBias, alphaBias, lockBiasesTogether, screenPreblur, screenMatteClipBlack, screenMatteClipWhite, screenMatteClipRollback, screenMatteScreenShrinkGrow, screenMatteScreenSoftness, screenMatteScreenDespotBlack, screenMatteScreenDespotWhite, screenMatteReplaceMethod, screenMatteReplaceColour, insideMaskInsideMask, insideMaskInsideMaskSoftness, insideMaskInvertInsideMask, insideMaskInsideReplaceMethod, insideMaskInsideReplaceColour, insideMaskSourceAlpha, outsideMaskOutsideMask, outsideMaskOutsideMaskSoftness, outsideMaskInvertOutsideMask, foregroundColourCorrectionEnableColourCorrection, foregroundColourCorrectionSaturation, foregroundColourCorrectionContrast, foregroundColourCorrectionBrightness, foregroundColourCorrectionColourSuppression, foregroundColourCorrectionSuppressionBalance, foregroundColourCorrectionSuppressionAmount, foregroundColourCorrectionColourBalanceHue, foregroundColourCorrectionColourBalanceSaturation, edgeColourCorrectionEnableEdgeColourCorrection, edgeColourCorrectionEdgeHardness, edgeColourCorrectionEdgeSoftness, edgeColourCorrectionEdgeGrow, edgeColourCorrectionEdgeSaturation, edgeColourCorrectionEdgeContrast, edgeColourCorrectionEdgeBrightness, edgeColourCorrectionEdgeColourSuppression, edgeColourCorrectionEdgeSuppressionBalance, edgeColourCorrectionEdgeSuppressionAmount, edgeColourCorrectionEdgeColourBalanceHue, edgeColourCorrectionEdgeColourBalanceSaturation, sourceCropsXMethod, sourceCropsYMethod, sourceCropsEdgeColour, sourceCropsEdgeColourAlpha, sourceCropsCropLeft, sourceCropsCropRight, sourceCropsCropTop, sourceCropsCropBottom);
```

```java [Java]
var result = KeyingEffects.createScreenColorKey(view, unpremultiplyResult, screenColour, screenGain, screenBalance, despillBias, alphaBias, lockBiasesTogether, screenPreblur, screenMatteClipBlack, screenMatteClipWhite, screenMatteClipRollback, screenMatteScreenShrinkGrow, screenMatteScreenSoftness, screenMatteScreenDespotBlack, screenMatteScreenDespotWhite, screenMatteReplaceMethod, screenMatteReplaceColour, insideMaskInsideMask, insideMaskInsideMaskSoftness, insideMaskInvertInsideMask, insideMaskInsideReplaceMethod, insideMaskInsideReplaceColour, insideMaskSourceAlpha, outsideMaskOutsideMask, outsideMaskOutsideMaskSoftness, outsideMaskInvertOutsideMask, foregroundColourCorrectionEnableColourCorrection, foregroundColourCorrectionSaturation, foregroundColourCorrectionContrast, foregroundColourCorrectionBrightness, foregroundColourCorrectionColourSuppression, foregroundColourCorrectionSuppressionBalance, foregroundColourCorrectionSuppressionAmount, foregroundColourCorrectionColourBalanceHue, foregroundColourCorrectionColourBalanceSaturation, edgeColourCorrectionEnableEdgeColourCorrection, edgeColourCorrectionEdgeHardness, edgeColourCorrectionEdgeSoftness, edgeColourCorrectionEdgeGrow, edgeColourCorrectionEdgeSaturation, edgeColourCorrectionEdgeContrast, edgeColourCorrectionEdgeBrightness, edgeColourCorrectionEdgeColourSuppression, edgeColourCorrectionEdgeSuppressionBalance, edgeColourCorrectionEdgeSuppressionAmount, edgeColourCorrectionEdgeColourBalanceHue, edgeColourCorrectionEdgeColourBalanceSaturation, sourceCropsXMethod, sourceCropsYMethod, sourceCropsEdgeColour, sourceCropsEdgeColourAlpha, sourceCropsCropLeft, sourceCropsCropRight, sourceCropsCropTop, sourceCropsCropBottom);
```

```python [Python]
result = KeyingEffects.create_screen_color_key(view, unpremultiplyResult, screenColour, screenGain, screenBalance, despillBias, alphaBias, lockBiasesTogether, screenPreblur, screenMatteClipBlack, screenMatteClipWhite, screenMatteClipRollback, screenMatteScreenShrinkGrow, screenMatteScreenSoftness, screenMatteScreenDespotBlack, screenMatteScreenDespotWhite, screenMatteReplaceMethod, screenMatteReplaceColour, insideMaskInsideMask, insideMaskInsideMaskSoftness, insideMaskInvertInsideMask, insideMaskInsideReplaceMethod, insideMaskInsideReplaceColour, insideMaskSourceAlpha, outsideMaskOutsideMask, outsideMaskOutsideMaskSoftness, outsideMaskInvertOutsideMask, foregroundColourCorrectionEnableColourCorrection, foregroundColourCorrectionSaturation, foregroundColourCorrectionContrast, foregroundColourCorrectionBrightness, foregroundColourCorrectionColourSuppression, foregroundColourCorrectionSuppressionBalance, foregroundColourCorrectionSuppressionAmount, foregroundColourCorrectionColourBalanceHue, foregroundColourCorrectionColourBalanceSaturation, edgeColourCorrectionEnableEdgeColourCorrection, edgeColourCorrectionEdgeHardness, edgeColourCorrectionEdgeSoftness, edgeColourCorrectionEdgeGrow, edgeColourCorrectionEdgeSaturation, edgeColourCorrectionEdgeContrast, edgeColourCorrectionEdgeBrightness, edgeColourCorrectionEdgeColourSuppression, edgeColourCorrectionEdgeSuppressionBalance, edgeColourCorrectionEdgeSuppressionAmount, edgeColourCorrectionEdgeColourBalanceHue, edgeColourCorrectionEdgeColourBalanceSaturation, sourceCropsXMethod, sourceCropsYMethod, sourceCropsEdgeColour, sourceCropsEdgeColourAlpha, sourceCropsCropLeft, sourceCropsCropRight, sourceCropsCropTop, sourceCropsCropBottom)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateScreenColorKey(ctx, options.CreateScreenColorKeyOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_screen_color_key(CreateScreenColorKeyOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_screen_color_key(view, unpremultiply_result, screen_colour, screen_gain, screen_balance, despill_bias, alpha_bias, lock_biases_together, screen_preblur, screen_matte_clip_black, screen_matte_clip_white, screen_matte_clip_rollback, screen_matte_screen_shrink_grow, screen_matte_screen_softness, screen_matte_screen_despot_black, screen_matte_screen_despot_white, screen_matte_replace_method, screen_matte_replace_colour, inside_mask_inside_mask, inside_mask_inside_mask_softness, inside_mask_invert_inside_mask, inside_mask_inside_replace_method, inside_mask_inside_replace_colour, inside_mask_source_alpha, outside_mask_outside_mask, outside_mask_outside_mask_softness, outside_mask_invert_outside_mask, foreground_colour_correction_enable_colour_correction, foreground_colour_correction_saturation, foreground_colour_correction_contrast, foreground_colour_correction_brightness, foreground_colour_correction_colour_suppression, foreground_colour_correction_suppression_balance, foreground_colour_correction_suppression_amount, foreground_colour_correction_colour_balance_hue, foreground_colour_correction_colour_balance_saturation, edge_colour_correction_enable_edge_colour_correction, edge_colour_correction_edge_hardness, edge_colour_correction_edge_softness, edge_colour_correction_edge_grow, edge_colour_correction_edge_saturation, edge_colour_correction_edge_contrast, edge_colour_correction_edge_brightness, edge_colour_correction_edge_colour_suppression, edge_colour_correction_edge_suppression_balance, edge_colour_correction_edge_suppression_amount, edge_colour_correction_edge_colour_balance_hue, edge_colour_correction_edge_colour_balance_saturation, source_crops_x_method, source_crops_y_method, source_crops_edge_colour, source_crops_edge_colour_alpha, source_crops_crop_left, source_crops_crop_right, source_crops_crop_top, source_crops_crop_bottom);
```

:::

**Parameters** (the fields of `CreateScreenColorKeyOptions`)

| Name                                                                                                                                                                                                                              | Type                                               | Required | Description                                                                                                                                                                                                   |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `alphaBias` (TypeScript, WebAssembly, Java, Python) · `AlphaBias` (C#, Go) · `alpha_bias` (Rust, C++)                                                                                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Alpha Bias.                                                                                                                                                                                                   |
| `despillBias` (TypeScript, WebAssembly, Java, Python) · `DespillBias` (C#, Go) · `despill_bias` (Rust, C++)                                                                                                                       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Despill Bias.                                                                                                                                                                                                 |
| `edgeColourCorrectionEdgeBrightness` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeBrightness` (C#, Go) · `edge_colour_correction_edge_brightness` (Rust, C++)                                               | `number` \| `null`                                 |          | Brightness [range -100..100].                                                                                                                                                                                 |
| `edgeColourCorrectionEdgeColourBalanceHue` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeColourBalanceHue` (C#, Go) · `edge_colour_correction_edge_colour_balance_hue` (Rust, C++)                           | `number` \| `null`                                 |          | Colour Balance Hue.                                                                                                                                                                                           |
| `edgeColourCorrectionEdgeColourBalanceSaturation` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeColourBalanceSaturation` (C#, Go) · `edge_colour_correction_edge_colour_balance_saturation` (Rust, C++)      | `number` \| `null`                                 |          | Colour Balance Saturation [range 0..100].                                                                                                                                                                     |
| `edgeColourCorrectionEdgeColourSuppression` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeColourSuppression` (C#, Go) · `edge_colour_correction_edge_colour_suppression` (Rust, C++)                         | `integer` \| `null`                                |          | Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).                                                                                                                      |
| `edgeColourCorrectionEdgeContrast` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeContrast` (C#, Go) · `edge_colour_correction_edge_contrast` (Rust, C++)                                                     | `number` \| `null`                                 |          | Contrast [range -100..100].                                                                                                                                                                                   |
| `edgeColourCorrectionEdgeGrow` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeGrow` (C#, Go) · `edge_colour_correction_edge_grow` (Rust, C++)                                                                 | `number` \| `null`                                 |          | Edge Grow [range 0..100].                                                                                                                                                                                     |
| `edgeColourCorrectionEdgeHardness` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeHardness` (C#, Go) · `edge_colour_correction_edge_hardness` (Rust, C++)                                                     | `number` \| `null`                                 |          | Edge Hardness [range 0..100].                                                                                                                                                                                 |
| `edgeColourCorrectionEdgeSaturation` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeSaturation` (C#, Go) · `edge_colour_correction_edge_saturation` (Rust, C++)                                               | `number` \| `null`                                 |          | Saturation [range 0..400].                                                                                                                                                                                    |
| `edgeColourCorrectionEdgeSoftness` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeSoftness` (C#, Go) · `edge_colour_correction_edge_softness` (Rust, C++)                                                     | `number` \| `null`                                 |          | Edge Softness [range 0..100].                                                                                                                                                                                 |
| `edgeColourCorrectionEdgeSuppressionAmount` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeSuppressionAmount` (C#, Go) · `edge_colour_correction_edge_suppression_amount` (Rust, C++)                         | `number` \| `null`                                 |          | Suppression Amount [range 0..100].                                                                                                                                                                            |
| `edgeColourCorrectionEdgeSuppressionBalance` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEdgeSuppressionBalance` (C#, Go) · `edge_colour_correction_edge_suppression_balance` (Rust, C++)                      | `number` \| `null`                                 |          | Suppression Balance [range 0..100].                                                                                                                                                                           |
| `edgeColourCorrectionEnableEdgeColourCorrection` (TypeScript, WebAssembly, Java, Python) · `EdgeColourCorrectionEnableEdgeColourCorrection` (C#, Go) · `edge_colour_correction_enable_edge_colour_correction` (Rust, C++)         | `boolean` \| `null`                                |          | Enable Edge Colour Correction.                                                                                                                                                                                |
| `foregroundColourCorrectionBrightness` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionBrightness` (C#, Go) · `foreground_colour_correction_brightness` (Rust, C++)                                          | `number` \| `null`                                 |          | Brightness [range -100..100].                                                                                                                                                                                 |
| `foregroundColourCorrectionColourBalanceHue` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionColourBalanceHue` (C#, Go) · `foreground_colour_correction_colour_balance_hue` (Rust, C++)                      | `number` \| `null`                                 |          | Colour Balance Hue.                                                                                                                                                                                           |
| `foregroundColourCorrectionColourBalanceSaturation` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionColourBalanceSaturation` (C#, Go) · `foreground_colour_correction_colour_balance_saturation` (Rust, C++) | `number` \| `null`                                 |          | Colour Balance Saturation [range 0..100].                                                                                                                                                                     |
| `foregroundColourCorrectionColourSuppression` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionColourSuppression` (C#, Go) · `foreground_colour_correction_colour_suppression` (Rust, C++)                    | `integer` \| `null`                                |          | Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).                                                                                                                      |
| `foregroundColourCorrectionContrast` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionContrast` (C#, Go) · `foreground_colour_correction_contrast` (Rust, C++)                                                | `number` \| `null`                                 |          | Contrast [range -100..100].                                                                                                                                                                                   |
| `foregroundColourCorrectionEnableColourCorrection` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionEnableColourCorrection` (C#, Go) · `foreground_colour_correction_enable_colour_correction` (Rust, C++)    | `boolean` \| `null`                                |          | Enable Colour Correction.                                                                                                                                                                                     |
| `foregroundColourCorrectionSaturation` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionSaturation` (C#, Go) · `foreground_colour_correction_saturation` (Rust, C++)                                          | `number` \| `null`                                 |          | Saturation [range 0..400].                                                                                                                                                                                    |
| `foregroundColourCorrectionSuppressionAmount` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionSuppressionAmount` (C#, Go) · `foreground_colour_correction_suppression_amount` (Rust, C++)                    | `number` \| `null`                                 |          | Suppression Amount [range 0..100].                                                                                                                                                                            |
| `foregroundColourCorrectionSuppressionBalance` (TypeScript, WebAssembly, Java, Python) · `ForegroundColourCorrectionSuppressionBalance` (C#, Go) · `foreground_colour_correction_suppression_balance` (Rust, C++)                 | `number` \| `null`                                 |          | Suppression Balance [range 0..100].                                                                                                                                                                           |
| `insideMaskInsideMask` (TypeScript, WebAssembly, Java, Python) · `InsideMaskInsideMask` (C#, Go) · `inside_mask_inside_mask` (Rust, C++)                                                                                          | `integer` \| `null`                                |          | Inside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                                                                        |
| `insideMaskInsideMaskSoftness` (TypeScript, WebAssembly, Java, Python) · `InsideMaskInsideMaskSoftness` (C#, Go) · `inside_mask_inside_mask_softness` (Rust, C++)                                                                 | `number` \| `null`                                 |          | Inside Mask Softness [range 0..100].                                                                                                                                                                          |
| `insideMaskInsideReplaceColour` (TypeScript, WebAssembly, Java, Python) · `InsideMaskInsideReplaceColour` (C#, Go) · `inside_mask_inside_replace_colour` (Rust, C++)                                                              | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Replace Colour.                                                                                                                                                                                               |
| `insideMaskInsideReplaceMethod` (TypeScript, WebAssembly, Java, Python) · `InsideMaskInsideReplaceMethod` (C#, Go) · `inside_mask_inside_replace_method` (Rust, C++)                                                              | `integer` \| `null`                                |          | Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).                                                                                                                                          |
| `insideMaskInvertInsideMask` (TypeScript, WebAssembly, Java, Python) · `InsideMaskInvertInsideMask` (C#, Go) · `inside_mask_invert_inside_mask` (Rust, C++)                                                                       | `boolean` \| `null`                                |          | Invert.                                                                                                                                                                                                       |
| `insideMaskSourceAlpha` (TypeScript, WebAssembly, Java, Python) · `InsideMaskSourceAlpha` (C#, Go) · `inside_mask_source_alpha` (Rust, C++)                                                                                       | `integer` \| `null`                                |          | Source Alpha (0: Ignore, 1: Add to Inside Mask, 2: Normal).                                                                                                                                                   |
| `lockBiasesTogether` (TypeScript, WebAssembly, Java, Python) · `LockBiasesTogether` (C#, Go) · `lock_biases_together` (Rust, C++)                                                                                                 | `boolean` \| `null`                                |          | Lock Biases Together.                                                                                                                                                                                         |
| `outsideMaskInvertOutsideMask` (TypeScript, WebAssembly, Java, Python) · `OutsideMaskInvertOutsideMask` (C#, Go) · `outside_mask_invert_outside_mask` (Rust, C++)                                                                 | `boolean` \| `null`                                |          | Invert.                                                                                                                                                                                                       |
| `outsideMaskOutsideMask` (TypeScript, WebAssembly, Java, Python) · `OutsideMaskOutsideMask` (C#, Go) · `outside_mask_outside_mask` (Rust, C++)                                                                                    | `integer` \| `null`                                |          | Outside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).                                                                       |
| `outsideMaskOutsideMaskSoftness` (TypeScript, WebAssembly, Java, Python) · `OutsideMaskOutsideMaskSoftness` (C#, Go) · `outside_mask_outside_mask_softness` (Rust, C++)                                                           | `number` \| `null`                                 |          | Outside Mask Softness [range 0..100].                                                                                                                                                                         |
| `screenBalance` (TypeScript, WebAssembly, Java, Python) · `ScreenBalance` (C#, Go) · `screen_balance` (Rust, C++)                                                                                                                 | `number` \| `null`                                 |          | Screen Balance [range 0..100].                                                                                                                                                                                |
| `screenColour` (TypeScript, WebAssembly, Java, Python) · `ScreenColour` (C#, Go) · `screen_colour` (Rust, C++)                                                                                                                    | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Screen Colour.                                                                                                                                                                                                |
| `screenGain` (TypeScript, WebAssembly, Java, Python) · `ScreenGain` (C#, Go) · `screen_gain` (Rust, C++)                                                                                                                          | `number` \| `null`                                 |          | Screen Gain [range 0..200].                                                                                                                                                                                   |
| `screenMatteClipBlack` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteClipBlack` (C#, Go) · `screen_matte_clip_black` (Rust, C++)                                                                                          | `number` \| `null`                                 |          | Clip Black [range 0..100].                                                                                                                                                                                    |
| `screenMatteClipRollback` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteClipRollback` (C#, Go) · `screen_matte_clip_rollback` (Rust, C++)                                                                                 | `number` \| `null`                                 |          | Clip Rollback [range 0..100].                                                                                                                                                                                 |
| `screenMatteClipWhite` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteClipWhite` (C#, Go) · `screen_matte_clip_white` (Rust, C++)                                                                                          | `number` \| `null`                                 |          | Clip White [range 0..100].                                                                                                                                                                                    |
| `screenMatteReplaceColour` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteReplaceColour` (C#, Go) · `screen_matte_replace_colour` (Rust, C++)                                                                              | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Replace Colour.                                                                                                                                                                                               |
| `screenMatteReplaceMethod` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteReplaceMethod` (C#, Go) · `screen_matte_replace_method` (Rust, C++)                                                                              | `integer` \| `null`                                |          | Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).                                                                                                                                          |
| `screenMatteScreenDespotBlack` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteScreenDespotBlack` (C#, Go) · `screen_matte_screen_despot_black` (Rust, C++)                                                                 | `number` \| `null`                                 |          | Screen Despot Black [range 0..100].                                                                                                                                                                           |
| `screenMatteScreenDespotWhite` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteScreenDespotWhite` (C#, Go) · `screen_matte_screen_despot_white` (Rust, C++)                                                                 | `number` \| `null`                                 |          | Screen Despot White [range 0..100].                                                                                                                                                                           |
| `screenMatteScreenShrinkGrow` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteScreenShrinkGrow` (C#, Go) · `screen_matte_screen_shrink_grow` (Rust, C++)                                                                    | `number` \| `null`                                 |          | Screen Shrink/Grow [range -100..100].                                                                                                                                                                         |
| `screenMatteScreenSoftness` (TypeScript, WebAssembly, Java, Python) · `ScreenMatteScreenSoftness` (C#, Go) · `screen_matte_screen_softness` (Rust, C++)                                                                           | `number` \| `null`                                 |          | Screen Softness [range 0..100].                                                                                                                                                                               |
| `screenPreblur` (TypeScript, WebAssembly, Java, Python) · `ScreenPreblur` (C#, Go) · `screen_preblur` (Rust, C++)                                                                                                                 | `number` \| `null`                                 |          | Screen Pre-blur [range 0..100].                                                                                                                                                                               |
| `sourceCropsCropBottom` (TypeScript, WebAssembly, Java, Python) · `SourceCropsCropBottom` (C#, Go) · `source_crops_crop_bottom` (Rust, C++)                                                                                       | `number` \| `null`                                 |          | Bottom [range 0..100].                                                                                                                                                                                        |
| `sourceCropsCropLeft` (TypeScript, WebAssembly, Java, Python) · `SourceCropsCropLeft` (C#, Go) · `source_crops_crop_left` (Rust, C++)                                                                                             | `number` \| `null`                                 |          | Left [range 0..100].                                                                                                                                                                                          |
| `sourceCropsCropRight` (TypeScript, WebAssembly, Java, Python) · `SourceCropsCropRight` (C#, Go) · `source_crops_crop_right` (Rust, C++)                                                                                          | `number` \| `null`                                 |          | Right [range 0..100].                                                                                                                                                                                         |
| `sourceCropsCropTop` (TypeScript, WebAssembly, Java, Python) · `SourceCropsCropTop` (C#, Go) · `source_crops_crop_top` (Rust, C++)                                                                                                | `number` \| `null`                                 |          | Top [range 0..100].                                                                                                                                                                                           |
| `sourceCropsEdgeColour` (TypeScript, WebAssembly, Java, Python) · `SourceCropsEdgeColour` (C#, Go) · `source_crops_edge_colour` (Rust, C++)                                                                                       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Edge Colour.                                                                                                                                                                                                  |
| `sourceCropsEdgeColourAlpha` (TypeScript, WebAssembly, Java, Python) · `SourceCropsEdgeColourAlpha` (C#, Go) · `source_crops_edge_colour_alpha` (Rust, C++)                                                                       | `number` \| `null`                                 |          | Edge Colour Alpha [range 0..100].                                                                                                                                                                             |
| `sourceCropsXMethod` (TypeScript, WebAssembly, Java, Python) · `SourceCropsXMethod` (C#, Go) · `source_crops_x_method` (Rust, C++)                                                                                                | `integer` \| `null`                                |          | X Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).                                                                                                                                                         |
| `sourceCropsYMethod` (TypeScript, WebAssembly, Java, Python) · `SourceCropsYMethod` (C#, Go) · `source_crops_y_method` (Rust, C++)                                                                                                | `integer` \| `null`                                |          | Y Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).                                                                                                                                                         |
| `unpremultiplyResult` (TypeScript, WebAssembly, Java, Python) · `UnpremultiplyResult` (C#, Go) · `unpremultiply_result` (Rust, C++)                                                                                               | `boolean` \| `null`                                |          | Unpremultiply Result.                                                                                                                                                                                         |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                                                                                                                       | `integer` \| `null`                                |          | View (0: Source, 1: Source Alpha, 2: Corrected Source, 3: Colour Correction Edges, 4: Screen Matte, 5: Inside Mask, 6: Outside Mask, 7: Combined Matte, 8: Status, 9: Intermediate Result, 10: Final Result). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createScreenKey {#createScreenKey}

Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createScreenKey(
    view,
    screenColor,
    screenGain,
    screenBalance,
    despill,
    clipBlack,
    clipWhite,
    screenPreblur,
    screenShrinkGrow,
    screenSoftness,
    edgeColor
);
```

```ts [WebAssembly]
const result = KeyingEffects.createScreenKey(options);
```

```csharp [C#]
var result = KeyingEffects.CreateScreenKey(view, screenColor, screenGain, screenBalance, despill, clipBlack, clipWhite, screenPreblur, screenShrinkGrow, screenSoftness, edgeColor);
```

```java [Java]
var result = KeyingEffects.createScreenKey(view, screenColor, screenGain, screenBalance, despill, clipBlack, clipWhite, screenPreblur, screenShrinkGrow, screenSoftness, edgeColor);
```

```python [Python]
result = KeyingEffects.create_screen_key(view, screenColor, screenGain, screenBalance, despill, clipBlack, clipWhite, screenPreblur, screenShrinkGrow, screenSoftness, edgeColor)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateScreenKey(ctx, options.CreateScreenKeyOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_screen_key(CreateScreenKeyOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_screen_key(view, screen_color, screen_gain, screen_balance, despill, clip_black, clip_white, screen_preblur, screen_shrink_grow, screen_softness, edge_color);
```

:::

**Parameters** (the fields of `CreateScreenKeyOptions`)

| Name                                                                                                                        | Type                                               | Required | Description                                                    |
| --------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `clipBlack` (TypeScript, WebAssembly, Java, Python) · `ClipBlack` (C#, Go) · `clip_black` (Rust, C++)                       | `number` \| `null`                                 |          | Clip Black [range 0..100].                                     |
| `clipWhite` (TypeScript, WebAssembly, Java, Python) · `ClipWhite` (C#, Go) · `clip_white` (Rust, C++)                       | `number` \| `null`                                 |          | Clip White [range 0..100].                                     |
| `despill` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Despill` (C#, Go)                                           | `number` \| `null`                                 |          | Despill [range 0..100].                                        |
| `edgeColor` (TypeScript, WebAssembly, Java, Python) · `EdgeColor` (C#, Go) · `edge_color` (Rust, C++)                       | `integer` \| `null`                                |          | Edge Colour (0: Screen Subtract, 1: Source).                   |
| `screenBalance` (TypeScript, WebAssembly, Java, Python) · `ScreenBalance` (C#, Go) · `screen_balance` (Rust, C++)           | `number` \| `null`                                 |          | Screen Balance [range 0..100].                                 |
| `screenColor` (TypeScript, WebAssembly, Java, Python) · `ScreenColor` (C#, Go) · `screen_color` (Rust, C++)                 | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Screen Colour.                                                 |
| `screenGain` (TypeScript, WebAssembly, Java, Python) · `ScreenGain` (C#, Go) · `screen_gain` (Rust, C++)                    | `number` \| `null`                                 |          | Screen Gain [range 0..200].                                    |
| `screenPreblur` (TypeScript, WebAssembly, Java, Python) · `ScreenPreblur` (C#, Go) · `screen_preblur` (Rust, C++)           | `number` \| `null`                                 |          | Screen Pre-blur [range 0..100].                                |
| `screenShrinkGrow` (TypeScript, WebAssembly, Java, Python) · `ScreenShrinkGrow` (C#, Go) · `screen_shrink_grow` (Rust, C++) | `number` \| `null`                                 |          | Screen Shrink/Grow [range -50..50].                            |
| `screenSoftness` (TypeScript, WebAssembly, Java, Python) · `ScreenSoftness` (C#, Go) · `screen_softness` (Rust, C++)        | `number` \| `null`                                 |          | Screen Softness [range 0..100].                                |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                 | `integer` \| `null`                                |          | View (0: Final Result, 1: Screen Matte, 2: Status, 3: Source). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createUnmult {#createUnmult}

Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = KeyingEffects.createUnmult(
    backgroundColor,
    blackLevel,
    whiteLevel,
    softness,
    removeColorMatting,
    clipHdrResults
);
```

```ts [WebAssembly]
const result = KeyingEffects.createUnmult(options);
```

```csharp [C#]
var result = KeyingEffects.CreateUnmult(backgroundColor, blackLevel, whiteLevel, softness, removeColorMatting, clipHdrResults);
```

```java [Java]
var result = KeyingEffects.createUnmult(backgroundColor, blackLevel, whiteLevel, softness, removeColorMatting, clipHdrResults);
```

```python [Python]
result = KeyingEffects.create_unmult(backgroundColor, blackLevel, whiteLevel, softness, removeColorMatting, clipHdrResults)
```

```go [Go]
result, _, err := client.KeyingEffects.CreateUnmult(ctx, options.CreateUnmultOptions{})
```

```rust [Rust]
let result = KeyingEffects::create_unmult(CreateUnmultOptions::default())?;
```

```cpp [C++]
auto result = KeyingEffects::create_unmult(background_color, black_level, white_level, softness, remove_color_matting, clip_hdr_results);
```

:::

**Parameters** (the fields of `CreateUnmultOptions`)

| Name                                                                                                                              | Type                | Required | Description                            |
| --------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------- |
| `backgroundColor` (TypeScript, WebAssembly, Java, Python) · `BackgroundColor` (C#, Go) · `background_color` (Rust, C++)           | `integer` \| `null` |          | Background Color (0: Black, 1: White). |
| `blackLevel` (TypeScript, WebAssembly, Java, Python) · `BlackLevel` (C#, Go) · `black_level` (Rust, C++)                          | `number` \| `null`  |          | Black Level [range 0..100].            |
| `clipHdrResults` (TypeScript, WebAssembly, Java, Python) · `ClipHdrResults` (C#, Go) · `clip_hdr_results` (Rust, C++)             | `boolean` \| `null` |          | Clip HDR Results.                      |
| `removeColorMatting` (TypeScript, WebAssembly, Java, Python) · `RemoveColorMatting` (C#, Go) · `remove_color_matting` (Rust, C++) | `boolean` \| `null` |          | Remove Color Matting.                  |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                               | `number` \| `null`  |          | Softness [range 0..100].               |
| `whiteLevel` (TypeScript, WebAssembly, Java, Python) · `WhiteLevel` (C#, Go) · `white_level` (Rust, C++)                          | `number` \| `null`  |          | White Level [range 0..100].            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
