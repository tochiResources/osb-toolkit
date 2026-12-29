---
title: NoiseGrainEffects
outline: [2]
---

# NoiseGrainEffects

A library class: its methods are called on the class itself.

| Method                                        | Summary                                                                                                       |
| --------------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| [createAddGrain](#createAddGrain)             | Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.        |
| [createCurlNoise](#createCurlNoise)           | Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.       |
| [createDustScratches](#createDustScratches)   | Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults. |
| [createFractalNoise](#createFractalNoise)     | Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.    |
| [createMatchGrain](#createMatchGrain)         | Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.      |
| [createMedian](#createMedian)                 | Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.           |
| [createMedianLegacy](#createMedianLegacy)     | Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.  |
| [createNoise](#createNoise)                   | Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.            |
| [createNoiseAlpha](#createNoiseAlpha)         | Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.      |
| [createNoiseHLS](#createNoiseHLS)             | Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.        |
| [createNoiseHLSAuto](#createNoiseHLSAuto)     | Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.   |
| [createRemoveGrain](#createRemoveGrain)       | Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.     |
| [createTurbulentNoise](#createTurbulentNoise) | Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.  |

## createAddGrain {#createAddGrain}

Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createAddGrain(
    viewingMode,
    preset,
    previewRegionCenter,
    previewRegionWidth,
    previewRegionHeight,
    previewRegionShowBox,
    previewRegionBoxColor,
    tweakingIntensity,
    tweakingSize,
    tweakingSoftness,
    tweakingAspectRatio,
    tweakingChannelIntensitiesRedIntensity,
    tweakingChannelIntensitiesGreenIntensity,
    tweakingChannelIntensitiesBlueIntensity,
    tweakingChannelSizeRedSize,
    tweakingChannelSizeGreenSize,
    tweakingChannelSizeBlueSize,
    colorMonochromatic,
    colorSaturation,
    colorTintAmount,
    colorTintColor,
    colorRedBalance,
    colorGreenBalance,
    colorBlueBalance,
    applicationBlendingMode,
    applicationShadows,
    applicationMidtones,
    applicationHighlights,
    applicationMidpoint,
    applicationChannelBalanceRedShadows,
    applicationChannelBalanceRedMidtones,
    applicationChannelBalanceRedHighlights,
    applicationChannelBalanceGreenShadows,
    applicationChannelBalanceGreenMidtones,
    applicationChannelBalanceGreenHighlights,
    applicationChannelBalanceBlueShadows,
    applicationChannelBalanceBlueMidtones,
    applicationChannelBalanceBlueHighlights,
    animationAnimationSpeed,
    animationAnimateSmoothly,
    animationRandomSeed,
    blendWithOriginalAmount,
    blendWithOriginalCombineMatchAndMaskUsing,
    blendWithOriginalBlurMatte,
    blendWithOriginalColorMatchingMatchColorUsing,
    blendWithOriginalColorMatchingMatchingColor,
    blendWithOriginalColorMatchingMatchingTolerance,
    blendWithOriginalColorMatchingMatchingSoftness,
    blendWithOriginalColorMatchingInvertMatch,
    blendWithOriginalMaskingLayerMaskLayer,
    blendWithOriginalMaskingLayerMaskingMode,
    blendWithOriginalMaskingLayerIfMaskSizeDiffers
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createAddGrain(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateAddGrain(viewingMode, preset, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, tweakingIntensity, tweakingSize, tweakingSoftness, tweakingAspectRatio, tweakingChannelIntensitiesRedIntensity, tweakingChannelIntensitiesGreenIntensity, tweakingChannelIntensitiesBlueIntensity, tweakingChannelSizeRedSize, tweakingChannelSizeGreenSize, tweakingChannelSizeBlueSize, colorMonochromatic, colorSaturation, colorTintAmount, colorTintColor, colorRedBalance, colorGreenBalance, colorBlueBalance, applicationBlendingMode, applicationShadows, applicationMidtones, applicationHighlights, applicationMidpoint, applicationChannelBalanceRedShadows, applicationChannelBalanceRedMidtones, applicationChannelBalanceRedHighlights, applicationChannelBalanceGreenShadows, applicationChannelBalanceGreenMidtones, applicationChannelBalanceGreenHighlights, applicationChannelBalanceBlueShadows, applicationChannelBalanceBlueMidtones, applicationChannelBalanceBlueHighlights, animationAnimationSpeed, animationAnimateSmoothly, animationRandomSeed, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers);
```

```java [Java]
var result = NoiseGrainEffects.createAddGrain(viewingMode, preset, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, tweakingIntensity, tweakingSize, tweakingSoftness, tweakingAspectRatio, tweakingChannelIntensitiesRedIntensity, tweakingChannelIntensitiesGreenIntensity, tweakingChannelIntensitiesBlueIntensity, tweakingChannelSizeRedSize, tweakingChannelSizeGreenSize, tweakingChannelSizeBlueSize, colorMonochromatic, colorSaturation, colorTintAmount, colorTintColor, colorRedBalance, colorGreenBalance, colorBlueBalance, applicationBlendingMode, applicationShadows, applicationMidtones, applicationHighlights, applicationMidpoint, applicationChannelBalanceRedShadows, applicationChannelBalanceRedMidtones, applicationChannelBalanceRedHighlights, applicationChannelBalanceGreenShadows, applicationChannelBalanceGreenMidtones, applicationChannelBalanceGreenHighlights, applicationChannelBalanceBlueShadows, applicationChannelBalanceBlueMidtones, applicationChannelBalanceBlueHighlights, animationAnimationSpeed, animationAnimateSmoothly, animationRandomSeed, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers);
```

```python [Python]
result = NoiseGrainEffects.create_add_grain(viewingMode, preset, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, tweakingIntensity, tweakingSize, tweakingSoftness, tweakingAspectRatio, tweakingChannelIntensitiesRedIntensity, tweakingChannelIntensitiesGreenIntensity, tweakingChannelIntensitiesBlueIntensity, tweakingChannelSizeRedSize, tweakingChannelSizeGreenSize, tweakingChannelSizeBlueSize, colorMonochromatic, colorSaturation, colorTintAmount, colorTintColor, colorRedBalance, colorGreenBalance, colorBlueBalance, applicationBlendingMode, applicationShadows, applicationMidtones, applicationHighlights, applicationMidpoint, applicationChannelBalanceRedShadows, applicationChannelBalanceRedMidtones, applicationChannelBalanceRedHighlights, applicationChannelBalanceGreenShadows, applicationChannelBalanceGreenMidtones, applicationChannelBalanceGreenHighlights, applicationChannelBalanceBlueShadows, applicationChannelBalanceBlueMidtones, applicationChannelBalanceBlueHighlights, animationAnimationSpeed, animationAnimateSmoothly, animationRandomSeed, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateAddGrain(ctx, options.CreateAddGrainOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_add_grain(CreateAddGrainOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_add_grain(viewing_mode, preset, preview_region_center, preview_region_width, preview_region_height, preview_region_show_box, preview_region_box_color, tweaking_intensity, tweaking_size, tweaking_softness, tweaking_aspect_ratio, tweaking_channel_intensities_red_intensity, tweaking_channel_intensities_green_intensity, tweaking_channel_intensities_blue_intensity, tweaking_channel_size_red_size, tweaking_channel_size_green_size, tweaking_channel_size_blue_size, color_monochromatic, color_saturation, color_tint_amount, color_tint_color, color_red_balance, color_green_balance, color_blue_balance, application_blending_mode, application_shadows, application_midtones, application_highlights, application_midpoint, application_channel_balance_red_shadows, application_channel_balance_red_midtones, application_channel_balance_red_highlights, application_channel_balance_green_shadows, application_channel_balance_green_midtones, application_channel_balance_green_highlights, application_channel_balance_blue_shadows, application_channel_balance_blue_midtones, application_channel_balance_blue_highlights, animation_animation_speed, animation_animate_smoothly, animation_random_seed, blend_with_original_amount, blend_with_original_combine_match_and_mask_using, blend_with_original_blur_matte, blend_with_original_color_matching_match_color_using, blend_with_original_color_matching_matching_color, blend_with_original_color_matching_matching_tolerance, blend_with_original_color_matching_matching_softness, blend_with_original_color_matching_invert_match, blend_with_original_masking_layer_mask_layer, blend_with_original_masking_layer_masking_mode, blend_with_original_masking_layer_if_mask_size_differs);
```

:::

**Parameters** (the fields of `CreateAddGrainOptions`)

| Name                                                                                                                                                                                                                         | Type                                                 | Required | Description                                                                                               |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------- |
| `animationAnimateSmoothly` (TypeScript, WebAssembly, Java, Python) · `AnimationAnimateSmoothly` (C#, Go) · `animation_animate_smoothly` (Rust, C++)                                                                          | `boolean` \| `null`                                  |          | Animate Smoothly.                                                                                         |
| `animationAnimationSpeed` (TypeScript, WebAssembly, Java, Python) · `AnimationAnimationSpeed` (C#, Go) · `animation_animation_speed` (Rust, C++)                                                                             | `number` \| `null`                                   |          | Animation Speed [range 0..100].                                                                           |
| `animationRandomSeed` (TypeScript, WebAssembly, Java, Python) · `AnimationRandomSeed` (C#, Go) · `animation_random_seed` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Random Seed [range 0..100000].                                                                            |
| `applicationBlendingMode` (TypeScript, WebAssembly, Java, Python) · `ApplicationBlendingMode` (C#, Go) · `application_blending_mode` (Rust, C++)                                                                             | `integer` \| `null`                                  |          | Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).                                      |
| `applicationChannelBalanceBlueHighlights` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceBlueHighlights` (C#, Go) · `application_channel_balance_blue_highlights` (Rust, C++)                           | `number` \| `null`                                   |          | Blue Highlights [range 0..10].                                                                            |
| `applicationChannelBalanceBlueMidtones` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceBlueMidtones` (C#, Go) · `application_channel_balance_blue_midtones` (Rust, C++)                                 | `number` \| `null`                                   |          | Blue Midtones [range 0..10].                                                                              |
| `applicationChannelBalanceBlueShadows` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceBlueShadows` (C#, Go) · `application_channel_balance_blue_shadows` (Rust, C++)                                    | `number` \| `null`                                   |          | Blue Shadows [range 0..10].                                                                               |
| `applicationChannelBalanceGreenHighlights` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceGreenHighlights` (C#, Go) · `application_channel_balance_green_highlights` (Rust, C++)                        | `number` \| `null`                                   |          | Green Highlights [range 0..10].                                                                           |
| `applicationChannelBalanceGreenMidtones` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceGreenMidtones` (C#, Go) · `application_channel_balance_green_midtones` (Rust, C++)                              | `number` \| `null`                                   |          | Green Midtones [range 0..10].                                                                             |
| `applicationChannelBalanceGreenShadows` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceGreenShadows` (C#, Go) · `application_channel_balance_green_shadows` (Rust, C++)                                 | `number` \| `null`                                   |          | Green Shadows [range 0..10].                                                                              |
| `applicationChannelBalanceRedHighlights` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceRedHighlights` (C#, Go) · `application_channel_balance_red_highlights` (Rust, C++)                              | `number` \| `null`                                   |          | Red Highlights [range 0..10].                                                                             |
| `applicationChannelBalanceRedMidtones` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceRedMidtones` (C#, Go) · `application_channel_balance_red_midtones` (Rust, C++)                                    | `number` \| `null`                                   |          | Red Midtones [range 0..10].                                                                               |
| `applicationChannelBalanceRedShadows` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceRedShadows` (C#, Go) · `application_channel_balance_red_shadows` (Rust, C++)                                       | `number` \| `null`                                   |          | Red Shadows [range 0..10].                                                                                |
| `applicationHighlights` (TypeScript, WebAssembly, Java, Python) · `ApplicationHighlights` (C#, Go) · `application_highlights` (Rust, C++)                                                                                    | `number` \| `null`                                   |          | Highlights [range 0..10].                                                                                 |
| `applicationMidpoint` (TypeScript, WebAssembly, Java, Python) · `ApplicationMidpoint` (C#, Go) · `application_midpoint` (Rust, C++)                                                                                          | `number` \| `null`                                   |          | Midpoint [range 0..1].                                                                                    |
| `applicationMidtones` (TypeScript, WebAssembly, Java, Python) · `ApplicationMidtones` (C#, Go) · `application_midtones` (Rust, C++)                                                                                          | `number` \| `null`                                   |          | Midtones [range 0..10].                                                                                   |
| `applicationShadows` (TypeScript, WebAssembly, Java, Python) · `ApplicationShadows` (C#, Go) · `application_shadows` (Rust, C++)                                                                                             | `number` \| `null`                                   |          | Shadows [range 0..10].                                                                                    |
| `blendWithOriginalAmount` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalAmount` (C#, Go) · `blend_with_original_amount` (Rust, C++)                                                                            | `number` \| `null`                                   |          | Amount [range 0..100].                                                                                    |
| `blendWithOriginalBlurMatte` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalBlurMatte` (C#, Go) · `blend_with_original_blur_matte` (Rust, C++)                                                                  | `number` \| `null`                                   |          | Blur Matte [range 0..1000].                                                                               |
| `blendWithOriginalColorMatchingInvertMatch` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingInvertMatch` (C#, Go) · `blend_with_original_color_matching_invert_match` (Rust, C++)                   | `boolean` \| `null`                                  |          | Invert Match.                                                                                             |
| `blendWithOriginalColorMatchingMatchColorUsing` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchColorUsing` (C#, Go) · `blend_with_original_color_matching_match_color_using` (Rust, C++)      | `integer` \| `null`                                  |          | Match Color Using (0: RGB, 1: Hue, 2: Chroma).                                                            |
| `blendWithOriginalColorMatchingMatchingColor` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingColor` (C#, Go) · `blend_with_original_color_matching_matching_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Matching Color.                                                                                           |
| `blendWithOriginalColorMatchingMatchingSoftness` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingSoftness` (C#, Go) · `blend_with_original_color_matching_matching_softness` (Rust, C++)    | `number` \| `null`                                   |          | Matching Softness [range 0..100].                                                                         |
| `blendWithOriginalColorMatchingMatchingTolerance` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingTolerance` (C#, Go) · `blend_with_original_color_matching_matching_tolerance` (Rust, C++) | `number` \| `null`                                   |          | Matching Tolerance [range 0..100].                                                                        |
| `blendWithOriginalCombineMatchAndMaskUsing` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalCombineMatchAndMaskUsing` (C#, Go) · `blend_with_original_combine_match_and_mask_using` (Rust, C++)                  | `integer` \| `null`                                  |          | Combine Match and Mask Using (0: Add, 1: Multiply).                                                       |
| `blendWithOriginalMaskingLayerIfMaskSizeDiffers` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerIfMaskSizeDiffers` (C#, Go) · `blend_with_original_masking_layer_if_mask_size_differs` (Rust, C++)  | `integer` \| `null`                                  |          | If Mask Size Differs (0: Center, 1: Stretch to Fit).                                                      |
| `blendWithOriginalMaskingLayerMaskLayer` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerMaskLayer` (C#, Go) · `blend_with_original_masking_layer_mask_layer` (Rust, C++)                            | `integer` \| `null`                                  |          | Mask Layer.                                                                                               |
| `blendWithOriginalMaskingLayerMaskingMode` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerMaskingMode` (C#, Go) · `blend_with_original_masking_layer_masking_mode` (Rust, C++)                      | `integer` \| `null`                                  |          | Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).                          |
| `colorBlueBalance` (TypeScript, WebAssembly, Java, Python) · `ColorBlueBalance` (C#, Go) · `color_blue_balance` (Rust, C++)                                                                                                  | `number` \| `null`                                   |          | Blue Balance [range 0..10].                                                                               |
| `colorGreenBalance` (TypeScript, WebAssembly, Java, Python) · `ColorGreenBalance` (C#, Go) · `color_green_balance` (Rust, C++)                                                                                               | `number` \| `null`                                   |          | Green Balance [range 0..10].                                                                              |
| `colorMonochromatic` (TypeScript, WebAssembly, Java, Python) · `ColorMonochromatic` (C#, Go) · `color_monochromatic` (Rust, C++)                                                                                             | `boolean` \| `null`                                  |          | Monochromatic.                                                                                            |
| `colorRedBalance` (TypeScript, WebAssembly, Java, Python) · `ColorRedBalance` (C#, Go) · `color_red_balance` (Rust, C++)                                                                                                     | `number` \| `null`                                   |          | Red Balance [range 0..10].                                                                                |
| `colorSaturation` (TypeScript, WebAssembly, Java, Python) · `ColorSaturation` (C#, Go) · `color_saturation` (Rust, C++)                                                                                                      | `number` \| `null`                                   |          | Saturation [range 0..10].                                                                                 |
| `colorTintAmount` (TypeScript, WebAssembly, Java, Python) · `ColorTintAmount` (C#, Go) · `color_tint_amount` (Rust, C++)                                                                                                     | `number` \| `null`                                   |          | Tint Amount [range 0..1].                                                                                 |
| `colorTintColor` (TypeScript, WebAssembly, Java, Python) · `ColorTintColor` (C#, Go) · `color_tint_color` (Rust, C++)                                                                                                        | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Tint Color.                                                                                               |
| `preset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Preset` (C#, Go)                                                                                                                                              | `integer` \| `null`                                  |          | Preset (0: None, 1: Fine 35mm, 2: Coarse 16mm, 3: Vintage 8mm, 4: Video Noise, 5: Monochrome High Speed). |
| `previewRegionBoxColor` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionBoxColor` (C#, Go) · `preview_region_box_color` (Rust, C++)                                                                                  | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Box Color.                                                                                                |
| `previewRegionCenter` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionCenter` (C#, Go) · `preview_region_center` (Rust, C++)                                                                                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                                                                                   |
| `previewRegionHeight` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionHeight` (C#, Go) · `preview_region_height` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Height [range 1..10000].                                                                                  |
| `previewRegionShowBox` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionShowBox` (C#, Go) · `preview_region_show_box` (Rust, C++)                                                                                     | `boolean` \| `null`                                  |          | Show Box.                                                                                                 |
| `previewRegionWidth` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionWidth` (C#, Go) · `preview_region_width` (Rust, C++)                                                                                            | `number` \| `null`                                   |          | Width [range 1..10000].                                                                                   |
| `tweakingAspectRatio` (TypeScript, WebAssembly, Java, Python) · `TweakingAspectRatio` (C#, Go) · `tweaking_aspect_ratio` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Aspect Ratio [range 0.05..20].                                                                            |
| `tweakingChannelIntensitiesBlueIntensity` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelIntensitiesBlueIntensity` (C#, Go) · `tweaking_channel_intensities_blue_intensity` (Rust, C++)                           | `number` \| `null`                                   |          | Blue Intensity [range 0..10].                                                                             |
| `tweakingChannelIntensitiesGreenIntensity` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelIntensitiesGreenIntensity` (C#, Go) · `tweaking_channel_intensities_green_intensity` (Rust, C++)                        | `number` \| `null`                                   |          | Green Intensity [range 0..10].                                                                            |
| `tweakingChannelIntensitiesRedIntensity` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelIntensitiesRedIntensity` (C#, Go) · `tweaking_channel_intensities_red_intensity` (Rust, C++)                              | `number` \| `null`                                   |          | Red Intensity [range 0..10].                                                                              |
| `tweakingChannelSizeBlueSize` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelSizeBlueSize` (C#, Go) · `tweaking_channel_size_blue_size` (Rust, C++)                                                               | `number` \| `null`                                   |          | Blue Size [range 0..10].                                                                                  |
| `tweakingChannelSizeGreenSize` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelSizeGreenSize` (C#, Go) · `tweaking_channel_size_green_size` (Rust, C++)                                                            | `number` \| `null`                                   |          | Green Size [range 0..10].                                                                                 |
| `tweakingChannelSizeRedSize` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelSizeRedSize` (C#, Go) · `tweaking_channel_size_red_size` (Rust, C++)                                                                  | `number` \| `null`                                   |          | Red Size [range 0..10].                                                                                   |
| `tweakingIntensity` (TypeScript, WebAssembly, Java, Python) · `TweakingIntensity` (C#, Go) · `tweaking_intensity` (Rust, C++)                                                                                                | `number` \| `null`                                   |          | Intensity [range 0..100].                                                                                 |
| `tweakingSize` (TypeScript, WebAssembly, Java, Python) · `TweakingSize` (C#, Go) · `tweaking_size` (Rust, C++)                                                                                                               | `number` \| `null`                                   |          | Size [range 0.05..100].                                                                                   |
| `tweakingSoftness` (TypeScript, WebAssembly, Java, Python) · `TweakingSoftness` (C#, Go) · `tweaking_softness` (Rust, C++)                                                                                                   | `number` \| `null`                                   |          | Softness [range 0..100].                                                                                  |
| `viewingMode` (TypeScript, WebAssembly, Java, Python) · `ViewingMode` (C#, Go) · `viewing_mode` (Rust, C++)                                                                                                                  | `integer` \| `null`                                  |          | Viewing Mode (0: Preview, 1: Blending Matte, 2: Final Output).                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCurlNoise {#createCurlNoise}

Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createCurlNoise(
    view,
    displacementAmount,
    scale,
    rotation,
    offset,
    complexity,
    evolution,
    steps,
    edgeBehavior,
    randomSeed
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createCurlNoise(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateCurlNoise(view, displacementAmount, scale, rotation, offset, complexity, evolution, steps, edgeBehavior, randomSeed);
```

```java [Java]
var result = NoiseGrainEffects.createCurlNoise(view, displacementAmount, scale, rotation, offset, complexity, evolution, steps, edgeBehavior, randomSeed);
```

```python [Python]
result = NoiseGrainEffects.create_curl_noise(view, displacementAmount, scale, rotation, offset, complexity, evolution, steps, edgeBehavior, randomSeed)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateCurlNoise(ctx, options.CreateCurlNoiseOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_curl_noise(CreateCurlNoiseOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_curl_noise(view, displacement_amount, scale, rotation, offset, complexity, evolution, steps, edge_behavior, random_seed);
```

:::

**Parameters** (the fields of `CreateCurlNoiseOptions`)

| Name                                                                                                                             | Type                                                 | Required | Description                              |
| -------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------- |
| `complexity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Complexity` (C#, Go)                                          | `number` \| `null`                                   |          | Complexity [range 1..20].                |
| `displacementAmount` (TypeScript, WebAssembly, Java, Python) · `DisplacementAmount` (C#, Go) · `displacement_amount` (Rust, C++) | `number` \| `null`                                   |          | Displacement Amount [range -1000..1000]. |
| `edgeBehavior` (TypeScript, WebAssembly, Java, Python) · `EdgeBehavior` (C#, Go) · `edge_behavior` (Rust, C++)                   | `integer` \| `null`                                  |          | Edge Behavior (0: Clamp, 1: Wrap).       |
| `evolution` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Evolution` (C#, Go)                                            | `number` \| `null`                                   |          | Evolution.                               |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset Turbulence.                       |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                         | `number` \| `null`                                   |          | Random Seed [range 0..100000].           |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                              | `number` \| `null`                                   |          | Rotation.                                |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                    | `number` \| `null`                                   |          | Scale [range 1..10000].                  |
| `steps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Steps` (C#, Go)                                                    | `number` \| `null`                                   |          | Flow Steps [range 1..16].                |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                      | `integer` \| `null`                                  |          | View (0: Final Output, 1: Flow Field).   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDustScratches {#createDustScratches}

Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createDustScratches(radius, threshold, operateOnAlpha);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createDustScratches(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateDustScratches(radius, threshold, operateOnAlpha);
```

```java [Java]
var result = NoiseGrainEffects.createDustScratches(radius, threshold, operateOnAlpha);
```

```python [Python]
result = NoiseGrainEffects.create_dust_scratches(radius, threshold, operateOnAlpha)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateDustScratches(ctx, options.CreateDustScratchesOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_dust_scratches(CreateDustScratchesOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_dust_scratches(radius, threshold, operate_on_alpha);
```

:::

**Parameters** (the fields of `CreateDustScratchesOptions`)

| Name                                                                                                                  | Type                | Required | Description               |
| --------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------- |
| `operateOnAlpha` (TypeScript, WebAssembly, Java, Python) · `OperateOnAlpha` (C#, Go) · `operate_on_alpha` (Rust, C++) | `boolean` \| `null` |          | Operate On Alpha Channel. |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                       | `number` \| `null`  |          | Radius [range 0..255].    |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                 | `number` \| `null`  |          | Threshold [range 0..255]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFractalNoise {#createFractalNoise}

Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createFractalNoise(
    fractalType,
    noiseType,
    invert,
    contrast,
    brightness,
    overflow,
    transformRotation,
    transformUniformScaling,
    transformScale,
    transformScaleWidth,
    transformScaleHeight,
    transformOffset,
    transformPerspectiveOffset,
    complexity,
    subSettingsSubInfluence,
    subSettingsSubScaling,
    subSettingsSubRotation,
    subSettingsSubOffset,
    subSettingsCenterSubscale,
    evolution,
    evolutionOptionsCycleEvolution,
    evolutionOptionsCycle,
    evolutionOptionsSeed,
    opacity,
    blendingMode,
    blend
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createFractalNoise(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateFractalNoise(fractalType, noiseType, invert, contrast, brightness, overflow, transformRotation, transformUniformScaling, transformScale, transformScaleWidth, transformScaleHeight, transformOffset, transformPerspectiveOffset, complexity, subSettingsSubInfluence, subSettingsSubScaling, subSettingsSubRotation, subSettingsSubOffset, subSettingsCenterSubscale, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsSeed, opacity, blendingMode, blend);
```

```java [Java]
var result = NoiseGrainEffects.createFractalNoise(fractalType, noiseType, invert, contrast, brightness, overflow, transformRotation, transformUniformScaling, transformScale, transformScaleWidth, transformScaleHeight, transformOffset, transformPerspectiveOffset, complexity, subSettingsSubInfluence, subSettingsSubScaling, subSettingsSubRotation, subSettingsSubOffset, subSettingsCenterSubscale, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsSeed, opacity, blendingMode, blend);
```

```python [Python]
result = NoiseGrainEffects.create_fractal_noise(fractalType, noiseType, invert, contrast, brightness, overflow, transformRotation, transformUniformScaling, transformScale, transformScaleWidth, transformScaleHeight, transformOffset, transformPerspectiveOffset, complexity, subSettingsSubInfluence, subSettingsSubScaling, subSettingsSubRotation, subSettingsSubOffset, subSettingsCenterSubscale, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsSeed, opacity, blendingMode, blend)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateFractalNoise(ctx, options.CreateFractalNoiseOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_fractal_noise(CreateFractalNoiseOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_fractal_noise(fractal_type, noise_type, invert, contrast, brightness, overflow, transform_rotation, transform_uniform_scaling, transform_scale, transform_scale_width, transform_scale_height, transform_offset, transform_perspective_offset, complexity, sub_settings_sub_influence, sub_settings_sub_scaling, sub_settings_sub_rotation, sub_settings_sub_offset, sub_settings_center_subscale, evolution, evolution_options_cycle_evolution, evolution_options_cycle, evolution_options_seed, opacity, blending_mode, blend);
```

:::

**Parameters** (the fields of `CreateFractalNoiseOptions`)

| Name                                                                                                                                                                   | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                                                          | `number` \| `null`                                   |          | Blend With Original [range 0..100].                                                                                                                                                                                                                                                                                                                                             |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                                                         | `integer` \| `null`                                  |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul). |
| `brightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brightness` (C#, Go)                                                                                | `number` \| `null`                                   |          | Brightness [range -10000..10000].                                                                                                                                                                                                                                                                                                                                               |
| `complexity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Complexity` (C#, Go)                                                                                | `number` \| `null`                                   |          | Complexity [range 1..20].                                                                                                                                                                                                                                                                                                                                                       |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                                                                                    | `number` \| `null`                                   |          | Contrast [range 0..10000].                                                                                                                                                                                                                                                                                                                                                      |
| `evolution` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Evolution` (C#, Go)                                                                                  | `number` \| `null`                                   |          | Evolution.                                                                                                                                                                                                                                                                                                                                                                      |
| `evolutionOptionsCycle` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycle` (C#, Go) · `evolution_options_cycle` (Rust, C++)                             | `number` \| `null`                                   |          | Cycle (in Revolutions) [range 1..1000].                                                                                                                                                                                                                                                                                                                                         |
| `evolutionOptionsCycleEvolution` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycleEvolution` (C#, Go) · `evolution_options_cycle_evolution` (Rust, C++) | `boolean` \| `null`                                  |          | Cycle Evolution.                                                                                                                                                                                                                                                                                                                                                                |
| `evolutionOptionsSeed` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsSeed` (C#, Go) · `evolution_options_seed` (Rust, C++)                                | `number` \| `null`                                   |          | Random Seed [range 0..100000].                                                                                                                                                                                                                                                                                                                                                  |
| `fractalType` (TypeScript, WebAssembly, Java, Python) · `FractalType` (C#, Go) · `fractal_type` (Rust, C++)                                                            | `integer` \| `null`                                  |          | Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).                                                                                                                                                                                                                 |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                                                                        | `boolean` \| `null`                                  |          | Invert.                                                                                                                                                                                                                                                                                                                                                                         |
| `noiseType` (TypeScript, WebAssembly, Java, Python) · `NoiseType` (C#, Go) · `noise_type` (Rust, C++)                                                                  | `integer` \| `null`                                  |          | Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).                                                                                                                                                                                                                                                                                                                    |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                                                      | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                                                                                                                                                                                                                                                                                         |
| `overflow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Overflow` (C#, Go)                                                                                    | `integer` \| `null`                                  |          | Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).                                                                                                                                                                                                                                                                                                          |
| `subSettingsCenterSubscale` (TypeScript, WebAssembly, Java, Python) · `SubSettingsCenterSubscale` (C#, Go) · `sub_settings_center_subscale` (Rust, C++)                | `boolean` \| `null`                                  |          | Center Subscale.                                                                                                                                                                                                                                                                                                                                                                |
| `subSettingsSubInfluence` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubInfluence` (C#, Go) · `sub_settings_sub_influence` (Rust, C++)                      | `number` \| `null`                                   |          | Sub Influence (%) [range 0..100].                                                                                                                                                                                                                                                                                                                                               |
| `subSettingsSubOffset` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubOffset` (C#, Go) · `sub_settings_sub_offset` (Rust, C++)                               | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Sub Offset.                                                                                                                                                                                                                                                                                                                                                                     |
| `subSettingsSubRotation` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubRotation` (C#, Go) · `sub_settings_sub_rotation` (Rust, C++)                         | `number` \| `null`                                   |          | Sub Rotation.                                                                                                                                                                                                                                                                                                                                                                   |
| `subSettingsSubScaling` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubScaling` (C#, Go) · `sub_settings_sub_scaling` (Rust, C++)                            | `number` \| `null`                                   |          | Sub Scaling [range 10..10000].                                                                                                                                                                                                                                                                                                                                                  |
| `transformOffset` (TypeScript, WebAssembly, Java, Python) · `TransformOffset` (C#, Go) · `transform_offset` (Rust, C++)                                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset Turbulence.                                                                                                                                                                                                                                                                                                                                                              |
| `transformPerspectiveOffset` (TypeScript, WebAssembly, Java, Python) · `TransformPerspectiveOffset` (C#, Go) · `transform_perspective_offset` (Rust, C++)              | `boolean` \| `null`                                  |          | Perspective Offset.                                                                                                                                                                                                                                                                                                                                                             |
| `transformRotation` (TypeScript, WebAssembly, Java, Python) · `TransformRotation` (C#, Go) · `transform_rotation` (Rust, C++)                                          | `number` \| `null`                                   |          | Rotation.                                                                                                                                                                                                                                                                                                                                                                       |
| `transformScale` (TypeScript, WebAssembly, Java, Python) · `TransformScale` (C#, Go) · `transform_scale` (Rust, C++)                                                   | `number` \| `null`                                   |          | Scale [range 1..10000].                                                                                                                                                                                                                                                                                                                                                         |
| `transformScaleHeight` (TypeScript, WebAssembly, Java, Python) · `TransformScaleHeight` (C#, Go) · `transform_scale_height` (Rust, C++)                                | `number` \| `null`                                   |          | Scale Height [range 1..10000].                                                                                                                                                                                                                                                                                                                                                  |
| `transformScaleWidth` (TypeScript, WebAssembly, Java, Python) · `TransformScaleWidth` (C#, Go) · `transform_scale_width` (Rust, C++)                                   | `number` \| `null`                                   |          | Scale Width [range 1..10000].                                                                                                                                                                                                                                                                                                                                                   |
| `transformUniformScaling` (TypeScript, WebAssembly, Java, Python) · `TransformUniformScaling` (C#, Go) · `transform_uniform_scaling` (Rust, C++)                       | `boolean` \| `null`                                  |          | Uniform Scaling.                                                                                                                                                                                                                                                                                                                                                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMatchGrain {#createMatchGrain}

Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createMatchGrain(
    viewingMode,
    noiseSourceLayer,
    previewRegionCenter,
    previewRegionWidth,
    previewRegionHeight,
    previewRegionShowBox,
    previewRegionBoxColor,
    compensateForExistingNoise,
    tweakingIntensity,
    tweakingSize,
    tweakingSoftness,
    tweakingAspectRatio,
    tweakingChannelIntensitiesRedIntensity,
    tweakingChannelIntensitiesGreenIntensity,
    tweakingChannelIntensitiesBlueIntensity,
    tweakingChannelSizeRedSize,
    tweakingChannelSizeGreenSize,
    tweakingChannelSizeBlueSize,
    colorMonochromatic,
    colorSaturation,
    colorTintAmount,
    colorTintColor,
    colorRedBalance,
    colorGreenBalance,
    colorBlueBalance,
    applicationBlendingMode,
    applicationShadows,
    applicationMidtones,
    applicationHighlights,
    applicationMidpoint,
    applicationChannelBalanceRedShadows,
    applicationChannelBalanceRedMidtones,
    applicationChannelBalanceRedHighlights,
    applicationChannelBalanceGreenShadows,
    applicationChannelBalanceGreenMidtones,
    applicationChannelBalanceGreenHighlights,
    applicationChannelBalanceBlueShadows,
    applicationChannelBalanceBlueMidtones,
    applicationChannelBalanceBlueHighlights,
    samplingSourceFrame,
    samplingNumberOfSamples,
    samplingSampleSize,
    samplingSampleBoxColor,
    samplingSamplingProcess,
    samplingNoiseSamplePointsPoint1,
    samplingNoiseSamplePointsPoint2,
    samplingNoiseSamplePointsPoint3,
    samplingNoiseSamplePointsPoint4,
    samplingNoiseSamplePointsPoint5,
    samplingNoiseSamplePointsPoint6,
    samplingNoiseSamplePointsPoint7,
    samplingNoiseSamplePointsPoint8,
    samplingNoiseSamplePointsPoint9,
    samplingNoiseSamplePointsPoint10,
    samplingIntensityIntensity1,
    samplingIntensityIntensity2,
    samplingIntensityIntensity3,
    samplingIntensityIntensity4,
    samplingIntensityIntensity5,
    samplingIntensityIntensity6,
    samplingIntensityIntensity7,
    samplingIntensityIntensity8,
    samplingIntensityIntensity9,
    samplingIntensityIntensity10,
    animationAnimationSpeed,
    animationAnimateSmoothly,
    animationRandomSeed,
    blendWithOriginalAmount,
    blendWithOriginalCombineMatchAndMaskUsing,
    blendWithOriginalBlurMatte,
    blendWithOriginalColorMatchingMatchColorUsing,
    blendWithOriginalColorMatchingMatchingColor,
    blendWithOriginalColorMatchingMatchingTolerance,
    blendWithOriginalColorMatchingMatchingSoftness,
    blendWithOriginalColorMatchingInvertMatch,
    blendWithOriginalMaskingLayerMaskLayer,
    blendWithOriginalMaskingLayerMaskingMode,
    blendWithOriginalMaskingLayerIfMaskSizeDiffers
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createMatchGrain(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateMatchGrain(viewingMode, noiseSourceLayer, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, compensateForExistingNoise, tweakingIntensity, tweakingSize, tweakingSoftness, tweakingAspectRatio, tweakingChannelIntensitiesRedIntensity, tweakingChannelIntensitiesGreenIntensity, tweakingChannelIntensitiesBlueIntensity, tweakingChannelSizeRedSize, tweakingChannelSizeGreenSize, tweakingChannelSizeBlueSize, colorMonochromatic, colorSaturation, colorTintAmount, colorTintColor, colorRedBalance, colorGreenBalance, colorBlueBalance, applicationBlendingMode, applicationShadows, applicationMidtones, applicationHighlights, applicationMidpoint, applicationChannelBalanceRedShadows, applicationChannelBalanceRedMidtones, applicationChannelBalanceRedHighlights, applicationChannelBalanceGreenShadows, applicationChannelBalanceGreenMidtones, applicationChannelBalanceGreenHighlights, applicationChannelBalanceBlueShadows, applicationChannelBalanceBlueMidtones, applicationChannelBalanceBlueHighlights, samplingSourceFrame, samplingNumberOfSamples, samplingSampleSize, samplingSampleBoxColor, samplingSamplingProcess, samplingNoiseSamplePointsPoint1, samplingNoiseSamplePointsPoint2, samplingNoiseSamplePointsPoint3, samplingNoiseSamplePointsPoint4, samplingNoiseSamplePointsPoint5, samplingNoiseSamplePointsPoint6, samplingNoiseSamplePointsPoint7, samplingNoiseSamplePointsPoint8, samplingNoiseSamplePointsPoint9, samplingNoiseSamplePointsPoint10, samplingIntensityIntensity1, samplingIntensityIntensity2, samplingIntensityIntensity3, samplingIntensityIntensity4, samplingIntensityIntensity5, samplingIntensityIntensity6, samplingIntensityIntensity7, samplingIntensityIntensity8, samplingIntensityIntensity9, samplingIntensityIntensity10, animationAnimationSpeed, animationAnimateSmoothly, animationRandomSeed, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers);
```

```java [Java]
var result = NoiseGrainEffects.createMatchGrain(viewingMode, noiseSourceLayer, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, compensateForExistingNoise, tweakingIntensity, tweakingSize, tweakingSoftness, tweakingAspectRatio, tweakingChannelIntensitiesRedIntensity, tweakingChannelIntensitiesGreenIntensity, tweakingChannelIntensitiesBlueIntensity, tweakingChannelSizeRedSize, tweakingChannelSizeGreenSize, tweakingChannelSizeBlueSize, colorMonochromatic, colorSaturation, colorTintAmount, colorTintColor, colorRedBalance, colorGreenBalance, colorBlueBalance, applicationBlendingMode, applicationShadows, applicationMidtones, applicationHighlights, applicationMidpoint, applicationChannelBalanceRedShadows, applicationChannelBalanceRedMidtones, applicationChannelBalanceRedHighlights, applicationChannelBalanceGreenShadows, applicationChannelBalanceGreenMidtones, applicationChannelBalanceGreenHighlights, applicationChannelBalanceBlueShadows, applicationChannelBalanceBlueMidtones, applicationChannelBalanceBlueHighlights, samplingSourceFrame, samplingNumberOfSamples, samplingSampleSize, samplingSampleBoxColor, samplingSamplingProcess, samplingNoiseSamplePointsPoint1, samplingNoiseSamplePointsPoint2, samplingNoiseSamplePointsPoint3, samplingNoiseSamplePointsPoint4, samplingNoiseSamplePointsPoint5, samplingNoiseSamplePointsPoint6, samplingNoiseSamplePointsPoint7, samplingNoiseSamplePointsPoint8, samplingNoiseSamplePointsPoint9, samplingNoiseSamplePointsPoint10, samplingIntensityIntensity1, samplingIntensityIntensity2, samplingIntensityIntensity3, samplingIntensityIntensity4, samplingIntensityIntensity5, samplingIntensityIntensity6, samplingIntensityIntensity7, samplingIntensityIntensity8, samplingIntensityIntensity9, samplingIntensityIntensity10, animationAnimationSpeed, animationAnimateSmoothly, animationRandomSeed, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers);
```

```python [Python]
result = NoiseGrainEffects.create_match_grain(viewingMode, noiseSourceLayer, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, compensateForExistingNoise, tweakingIntensity, tweakingSize, tweakingSoftness, tweakingAspectRatio, tweakingChannelIntensitiesRedIntensity, tweakingChannelIntensitiesGreenIntensity, tweakingChannelIntensitiesBlueIntensity, tweakingChannelSizeRedSize, tweakingChannelSizeGreenSize, tweakingChannelSizeBlueSize, colorMonochromatic, colorSaturation, colorTintAmount, colorTintColor, colorRedBalance, colorGreenBalance, colorBlueBalance, applicationBlendingMode, applicationShadows, applicationMidtones, applicationHighlights, applicationMidpoint, applicationChannelBalanceRedShadows, applicationChannelBalanceRedMidtones, applicationChannelBalanceRedHighlights, applicationChannelBalanceGreenShadows, applicationChannelBalanceGreenMidtones, applicationChannelBalanceGreenHighlights, applicationChannelBalanceBlueShadows, applicationChannelBalanceBlueMidtones, applicationChannelBalanceBlueHighlights, samplingSourceFrame, samplingNumberOfSamples, samplingSampleSize, samplingSampleBoxColor, samplingSamplingProcess, samplingNoiseSamplePointsPoint1, samplingNoiseSamplePointsPoint2, samplingNoiseSamplePointsPoint3, samplingNoiseSamplePointsPoint4, samplingNoiseSamplePointsPoint5, samplingNoiseSamplePointsPoint6, samplingNoiseSamplePointsPoint7, samplingNoiseSamplePointsPoint8, samplingNoiseSamplePointsPoint9, samplingNoiseSamplePointsPoint10, samplingIntensityIntensity1, samplingIntensityIntensity2, samplingIntensityIntensity3, samplingIntensityIntensity4, samplingIntensityIntensity5, samplingIntensityIntensity6, samplingIntensityIntensity7, samplingIntensityIntensity8, samplingIntensityIntensity9, samplingIntensityIntensity10, animationAnimationSpeed, animationAnimateSmoothly, animationRandomSeed, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateMatchGrain(ctx, options.CreateMatchGrainOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_match_grain(CreateMatchGrainOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_match_grain(viewing_mode, noise_source_layer, preview_region_center, preview_region_width, preview_region_height, preview_region_show_box, preview_region_box_color, compensate_for_existing_noise, tweaking_intensity, tweaking_size, tweaking_softness, tweaking_aspect_ratio, tweaking_channel_intensities_red_intensity, tweaking_channel_intensities_green_intensity, tweaking_channel_intensities_blue_intensity, tweaking_channel_size_red_size, tweaking_channel_size_green_size, tweaking_channel_size_blue_size, color_monochromatic, color_saturation, color_tint_amount, color_tint_color, color_red_balance, color_green_balance, color_blue_balance, application_blending_mode, application_shadows, application_midtones, application_highlights, application_midpoint, application_channel_balance_red_shadows, application_channel_balance_red_midtones, application_channel_balance_red_highlights, application_channel_balance_green_shadows, application_channel_balance_green_midtones, application_channel_balance_green_highlights, application_channel_balance_blue_shadows, application_channel_balance_blue_midtones, application_channel_balance_blue_highlights, sampling_source_frame, sampling_number_of_samples, sampling_sample_size, sampling_sample_box_color, sampling_sampling_process, sampling_noise_sample_points_point1, sampling_noise_sample_points_point2, sampling_noise_sample_points_point3, sampling_noise_sample_points_point4, sampling_noise_sample_points_point5, sampling_noise_sample_points_point6, sampling_noise_sample_points_point7, sampling_noise_sample_points_point8, sampling_noise_sample_points_point9, sampling_noise_sample_points_point10, sampling_intensity_intensity1, sampling_intensity_intensity2, sampling_intensity_intensity3, sampling_intensity_intensity4, sampling_intensity_intensity5, sampling_intensity_intensity6, sampling_intensity_intensity7, sampling_intensity_intensity8, sampling_intensity_intensity9, sampling_intensity_intensity10, animation_animation_speed, animation_animate_smoothly, animation_random_seed, blend_with_original_amount, blend_with_original_combine_match_and_mask_using, blend_with_original_blur_matte, blend_with_original_color_matching_match_color_using, blend_with_original_color_matching_matching_color, blend_with_original_color_matching_matching_tolerance, blend_with_original_color_matching_matching_softness, blend_with_original_color_matching_invert_match, blend_with_original_masking_layer_mask_layer, blend_with_original_masking_layer_masking_mode, blend_with_original_masking_layer_if_mask_size_differs);
```

:::

**Parameters** (the fields of `CreateMatchGrainOptions`)

| Name                                                                                                                                                                                                                         | Type                                                 | Required | Description                                                                                               |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------- |
| `animationAnimateSmoothly` (TypeScript, WebAssembly, Java, Python) · `AnimationAnimateSmoothly` (C#, Go) · `animation_animate_smoothly` (Rust, C++)                                                                          | `boolean` \| `null`                                  |          | Animate Smoothly.                                                                                         |
| `animationAnimationSpeed` (TypeScript, WebAssembly, Java, Python) · `AnimationAnimationSpeed` (C#, Go) · `animation_animation_speed` (Rust, C++)                                                                             | `number` \| `null`                                   |          | Animation Speed [range 0..100].                                                                           |
| `animationRandomSeed` (TypeScript, WebAssembly, Java, Python) · `AnimationRandomSeed` (C#, Go) · `animation_random_seed` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Random Seed [range 0..100000].                                                                            |
| `applicationBlendingMode` (TypeScript, WebAssembly, Java, Python) · `ApplicationBlendingMode` (C#, Go) · `application_blending_mode` (Rust, C++)                                                                             | `integer` \| `null`                                  |          | Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).                                      |
| `applicationChannelBalanceBlueHighlights` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceBlueHighlights` (C#, Go) · `application_channel_balance_blue_highlights` (Rust, C++)                           | `number` \| `null`                                   |          | Blue Highlights [range 0..10].                                                                            |
| `applicationChannelBalanceBlueMidtones` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceBlueMidtones` (C#, Go) · `application_channel_balance_blue_midtones` (Rust, C++)                                 | `number` \| `null`                                   |          | Blue Midtones [range 0..10].                                                                              |
| `applicationChannelBalanceBlueShadows` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceBlueShadows` (C#, Go) · `application_channel_balance_blue_shadows` (Rust, C++)                                    | `number` \| `null`                                   |          | Blue Shadows [range 0..10].                                                                               |
| `applicationChannelBalanceGreenHighlights` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceGreenHighlights` (C#, Go) · `application_channel_balance_green_highlights` (Rust, C++)                        | `number` \| `null`                                   |          | Green Highlights [range 0..10].                                                                           |
| `applicationChannelBalanceGreenMidtones` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceGreenMidtones` (C#, Go) · `application_channel_balance_green_midtones` (Rust, C++)                              | `number` \| `null`                                   |          | Green Midtones [range 0..10].                                                                             |
| `applicationChannelBalanceGreenShadows` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceGreenShadows` (C#, Go) · `application_channel_balance_green_shadows` (Rust, C++)                                 | `number` \| `null`                                   |          | Green Shadows [range 0..10].                                                                              |
| `applicationChannelBalanceRedHighlights` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceRedHighlights` (C#, Go) · `application_channel_balance_red_highlights` (Rust, C++)                              | `number` \| `null`                                   |          | Red Highlights [range 0..10].                                                                             |
| `applicationChannelBalanceRedMidtones` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceRedMidtones` (C#, Go) · `application_channel_balance_red_midtones` (Rust, C++)                                    | `number` \| `null`                                   |          | Red Midtones [range 0..10].                                                                               |
| `applicationChannelBalanceRedShadows` (TypeScript, WebAssembly, Java, Python) · `ApplicationChannelBalanceRedShadows` (C#, Go) · `application_channel_balance_red_shadows` (Rust, C++)                                       | `number` \| `null`                                   |          | Red Shadows [range 0..10].                                                                                |
| `applicationHighlights` (TypeScript, WebAssembly, Java, Python) · `ApplicationHighlights` (C#, Go) · `application_highlights` (Rust, C++)                                                                                    | `number` \| `null`                                   |          | Highlights [range 0..10].                                                                                 |
| `applicationMidpoint` (TypeScript, WebAssembly, Java, Python) · `ApplicationMidpoint` (C#, Go) · `application_midpoint` (Rust, C++)                                                                                          | `number` \| `null`                                   |          | Midpoint [range 0..1].                                                                                    |
| `applicationMidtones` (TypeScript, WebAssembly, Java, Python) · `ApplicationMidtones` (C#, Go) · `application_midtones` (Rust, C++)                                                                                          | `number` \| `null`                                   |          | Midtones [range 0..10].                                                                                   |
| `applicationShadows` (TypeScript, WebAssembly, Java, Python) · `ApplicationShadows` (C#, Go) · `application_shadows` (Rust, C++)                                                                                             | `number` \| `null`                                   |          | Shadows [range 0..10].                                                                                    |
| `blendWithOriginalAmount` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalAmount` (C#, Go) · `blend_with_original_amount` (Rust, C++)                                                                            | `number` \| `null`                                   |          | Amount [range 0..100].                                                                                    |
| `blendWithOriginalBlurMatte` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalBlurMatte` (C#, Go) · `blend_with_original_blur_matte` (Rust, C++)                                                                  | `number` \| `null`                                   |          | Blur Matte [range 0..1000].                                                                               |
| `blendWithOriginalColorMatchingInvertMatch` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingInvertMatch` (C#, Go) · `blend_with_original_color_matching_invert_match` (Rust, C++)                   | `boolean` \| `null`                                  |          | Invert Match.                                                                                             |
| `blendWithOriginalColorMatchingMatchColorUsing` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchColorUsing` (C#, Go) · `blend_with_original_color_matching_match_color_using` (Rust, C++)      | `integer` \| `null`                                  |          | Match Color Using (0: RGB, 1: Hue, 2: Chroma).                                                            |
| `blendWithOriginalColorMatchingMatchingColor` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingColor` (C#, Go) · `blend_with_original_color_matching_matching_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Matching Color.                                                                                           |
| `blendWithOriginalColorMatchingMatchingSoftness` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingSoftness` (C#, Go) · `blend_with_original_color_matching_matching_softness` (Rust, C++)    | `number` \| `null`                                   |          | Matching Softness [range 0..100].                                                                         |
| `blendWithOriginalColorMatchingMatchingTolerance` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingTolerance` (C#, Go) · `blend_with_original_color_matching_matching_tolerance` (Rust, C++) | `number` \| `null`                                   |          | Matching Tolerance [range 0..100].                                                                        |
| `blendWithOriginalCombineMatchAndMaskUsing` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalCombineMatchAndMaskUsing` (C#, Go) · `blend_with_original_combine_match_and_mask_using` (Rust, C++)                  | `integer` \| `null`                                  |          | Combine Match and Mask Using (0: Add, 1: Multiply).                                                       |
| `blendWithOriginalMaskingLayerIfMaskSizeDiffers` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerIfMaskSizeDiffers` (C#, Go) · `blend_with_original_masking_layer_if_mask_size_differs` (Rust, C++)  | `integer` \| `null`                                  |          | If Mask Size Differs (0: Center, 1: Stretch to Fit).                                                      |
| `blendWithOriginalMaskingLayerMaskLayer` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerMaskLayer` (C#, Go) · `blend_with_original_masking_layer_mask_layer` (Rust, C++)                            | `integer` \| `null`                                  |          | Mask Layer.                                                                                               |
| `blendWithOriginalMaskingLayerMaskingMode` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerMaskingMode` (C#, Go) · `blend_with_original_masking_layer_masking_mode` (Rust, C++)                      | `integer` \| `null`                                  |          | Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).                          |
| `colorBlueBalance` (TypeScript, WebAssembly, Java, Python) · `ColorBlueBalance` (C#, Go) · `color_blue_balance` (Rust, C++)                                                                                                  | `number` \| `null`                                   |          | Blue Balance [range 0..10].                                                                               |
| `colorGreenBalance` (TypeScript, WebAssembly, Java, Python) · `ColorGreenBalance` (C#, Go) · `color_green_balance` (Rust, C++)                                                                                               | `number` \| `null`                                   |          | Green Balance [range 0..10].                                                                              |
| `colorMonochromatic` (TypeScript, WebAssembly, Java, Python) · `ColorMonochromatic` (C#, Go) · `color_monochromatic` (Rust, C++)                                                                                             | `boolean` \| `null`                                  |          | Monochromatic.                                                                                            |
| `colorRedBalance` (TypeScript, WebAssembly, Java, Python) · `ColorRedBalance` (C#, Go) · `color_red_balance` (Rust, C++)                                                                                                     | `number` \| `null`                                   |          | Red Balance [range 0..10].                                                                                |
| `colorSaturation` (TypeScript, WebAssembly, Java, Python) · `ColorSaturation` (C#, Go) · `color_saturation` (Rust, C++)                                                                                                      | `number` \| `null`                                   |          | Saturation [range 0..10].                                                                                 |
| `colorTintAmount` (TypeScript, WebAssembly, Java, Python) · `ColorTintAmount` (C#, Go) · `color_tint_amount` (Rust, C++)                                                                                                     | `number` \| `null`                                   |          | Tint Amount [range 0..1].                                                                                 |
| `colorTintColor` (TypeScript, WebAssembly, Java, Python) · `ColorTintColor` (C#, Go) · `color_tint_color` (Rust, C++)                                                                                                        | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Tint Color.                                                                                               |
| `compensateForExistingNoise` (TypeScript, WebAssembly, Java, Python) · `CompensateForExistingNoise` (C#, Go) · `compensate_for_existing_noise` (Rust, C++)                                                                   | `number` \| `null`                                   |          | Compensate for Existing Noise [range 0..100].                                                             |
| `noiseSourceLayer` (TypeScript, WebAssembly, Java, Python) · `NoiseSourceLayer` (C#, Go) · `noise_source_layer` (Rust, C++)                                                                                                  | `integer` \| `null`                                  |          | Noise Source Layer.                                                                                       |
| `previewRegionBoxColor` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionBoxColor` (C#, Go) · `preview_region_box_color` (Rust, C++)                                                                                  | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Box Color.                                                                                                |
| `previewRegionCenter` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionCenter` (C#, Go) · `preview_region_center` (Rust, C++)                                                                                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                                                                                   |
| `previewRegionHeight` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionHeight` (C#, Go) · `preview_region_height` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Height [range 1..10000].                                                                                  |
| `previewRegionShowBox` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionShowBox` (C#, Go) · `preview_region_show_box` (Rust, C++)                                                                                     | `boolean` \| `null`                                  |          | Show Box.                                                                                                 |
| `previewRegionWidth` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionWidth` (C#, Go) · `preview_region_width` (Rust, C++)                                                                                            | `number` \| `null`                                   |          | Width [range 1..10000].                                                                                   |
| `samplingIntensityIntensity1` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity1` (C#, Go) · `sampling_intensity_intensity1` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 1 [range 0..10].                                                                                          |
| `samplingIntensityIntensity10` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity10` (C#, Go) · `sampling_intensity_intensity10` (Rust, C++)                                                              | `number` \| `null`                                   |          | 10 [range 0..10].                                                                                         |
| `samplingIntensityIntensity2` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity2` (C#, Go) · `sampling_intensity_intensity2` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 2 [range 0..10].                                                                                          |
| `samplingIntensityIntensity3` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity3` (C#, Go) · `sampling_intensity_intensity3` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 3 [range 0..10].                                                                                          |
| `samplingIntensityIntensity4` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity4` (C#, Go) · `sampling_intensity_intensity4` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 4 [range 0..10].                                                                                          |
| `samplingIntensityIntensity5` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity5` (C#, Go) · `sampling_intensity_intensity5` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 5 [range 0..10].                                                                                          |
| `samplingIntensityIntensity6` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity6` (C#, Go) · `sampling_intensity_intensity6` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 6 [range 0..10].                                                                                          |
| `samplingIntensityIntensity7` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity7` (C#, Go) · `sampling_intensity_intensity7` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 7 [range 0..10].                                                                                          |
| `samplingIntensityIntensity8` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity8` (C#, Go) · `sampling_intensity_intensity8` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 8 [range 0..10].                                                                                          |
| `samplingIntensityIntensity9` (TypeScript, WebAssembly, Java, Python) · `SamplingIntensityIntensity9` (C#, Go) · `sampling_intensity_intensity9` (Rust, C++)                                                                 | `number` \| `null`                                   |          | 9 [range 0..10].                                                                                          |
| `samplingNoiseSamplePointsPoint1` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint1` (C#, Go) · `sampling_noise_sample_points_point1` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 1.                                                                                                        |
| `samplingNoiseSamplePointsPoint10` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint10` (C#, Go) · `sampling_noise_sample_points_point10` (Rust, C++)                                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 10.                                                                                                       |
| `samplingNoiseSamplePointsPoint2` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint2` (C#, Go) · `sampling_noise_sample_points_point2` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 2.                                                                                                        |
| `samplingNoiseSamplePointsPoint3` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint3` (C#, Go) · `sampling_noise_sample_points_point3` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 3.                                                                                                        |
| `samplingNoiseSamplePointsPoint4` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint4` (C#, Go) · `sampling_noise_sample_points_point4` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 4.                                                                                                        |
| `samplingNoiseSamplePointsPoint5` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint5` (C#, Go) · `sampling_noise_sample_points_point5` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 5.                                                                                                        |
| `samplingNoiseSamplePointsPoint6` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint6` (C#, Go) · `sampling_noise_sample_points_point6` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 6.                                                                                                        |
| `samplingNoiseSamplePointsPoint7` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint7` (C#, Go) · `sampling_noise_sample_points_point7` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 7.                                                                                                        |
| `samplingNoiseSamplePointsPoint8` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint8` (C#, Go) · `sampling_noise_sample_points_point8` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 8.                                                                                                        |
| `samplingNoiseSamplePointsPoint9` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint9` (C#, Go) · `sampling_noise_sample_points_point9` (Rust, C++)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 9.                                                                                                        |
| `samplingNumberOfSamples` (TypeScript, WebAssembly, Java, Python) · `SamplingNumberOfSamples` (C#, Go) · `sampling_number_of_samples` (Rust, C++)                                                                            | `number` \| `null`                                   |          | Number of Samples [range 1..500].                                                                         |
| `samplingSampleBoxColor` (TypeScript, WebAssembly, Java, Python) · `SamplingSampleBoxColor` (C#, Go) · `sampling_sample_box_color` (Rust, C++)                                                                               | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Sample Box Color.                                                                                         |
| `samplingSampleSize` (TypeScript, WebAssembly, Java, Python) · `SamplingSampleSize` (C#, Go) · `sampling_sample_size` (Rust, C++)                                                                                            | `number` \| `null`                                   |          | Sample Size [range 3..64].                                                                                |
| `samplingSamplingProcess` (TypeScript, WebAssembly, Java, Python) · `SamplingSamplingProcess` (C#, Go) · `sampling_sampling_process` (Rust, C++)                                                                             | `integer` \| `null`                                  |          | Sampling Process (0: Automatic, 1: Manual).                                                               |
| `samplingSourceFrame` (TypeScript, WebAssembly, Java, Python) · `SamplingSourceFrame` (C#, Go) · `sampling_source_frame` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Source Frame [range -1..100000].                                                                          |
| `tweakingAspectRatio` (TypeScript, WebAssembly, Java, Python) · `TweakingAspectRatio` (C#, Go) · `tweaking_aspect_ratio` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Aspect Ratio [range 0.05..20].                                                                            |
| `tweakingChannelIntensitiesBlueIntensity` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelIntensitiesBlueIntensity` (C#, Go) · `tweaking_channel_intensities_blue_intensity` (Rust, C++)                           | `number` \| `null`                                   |          | Blue Intensity [range 0..10].                                                                             |
| `tweakingChannelIntensitiesGreenIntensity` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelIntensitiesGreenIntensity` (C#, Go) · `tweaking_channel_intensities_green_intensity` (Rust, C++)                        | `number` \| `null`                                   |          | Green Intensity [range 0..10].                                                                            |
| `tweakingChannelIntensitiesRedIntensity` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelIntensitiesRedIntensity` (C#, Go) · `tweaking_channel_intensities_red_intensity` (Rust, C++)                              | `number` \| `null`                                   |          | Red Intensity [range 0..10].                                                                              |
| `tweakingChannelSizeBlueSize` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelSizeBlueSize` (C#, Go) · `tweaking_channel_size_blue_size` (Rust, C++)                                                               | `number` \| `null`                                   |          | Blue Size [range 0..10].                                                                                  |
| `tweakingChannelSizeGreenSize` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelSizeGreenSize` (C#, Go) · `tweaking_channel_size_green_size` (Rust, C++)                                                            | `number` \| `null`                                   |          | Green Size [range 0..10].                                                                                 |
| `tweakingChannelSizeRedSize` (TypeScript, WebAssembly, Java, Python) · `TweakingChannelSizeRedSize` (C#, Go) · `tweaking_channel_size_red_size` (Rust, C++)                                                                  | `number` \| `null`                                   |          | Red Size [range 0..10].                                                                                   |
| `tweakingIntensity` (TypeScript, WebAssembly, Java, Python) · `TweakingIntensity` (C#, Go) · `tweaking_intensity` (Rust, C++)                                                                                                | `number` \| `null`                                   |          | Intensity [range 0..100].                                                                                 |
| `tweakingSize` (TypeScript, WebAssembly, Java, Python) · `TweakingSize` (C#, Go) · `tweaking_size` (Rust, C++)                                                                                                               | `number` \| `null`                                   |          | Size [range 0.05..100].                                                                                   |
| `tweakingSoftness` (TypeScript, WebAssembly, Java, Python) · `TweakingSoftness` (C#, Go) · `tweaking_softness` (Rust, C++)                                                                                                   | `number` \| `null`                                   |          | Softness [range 0..100].                                                                                  |
| `viewingMode` (TypeScript, WebAssembly, Java, Python) · `ViewingMode` (C#, Go) · `viewing_mode` (Rust, C++)                                                                                                                  | `integer` \| `null`                                  |          | Viewing Mode (0: Preview, 1: Noise Samples, 2: Compensation Samples, 3: Blending Matte, 4: Final Output). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMedian {#createMedian}

Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createMedian(radius, operateOnAlpha);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createMedian(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateMedian(radius, operateOnAlpha);
```

```java [Java]
var result = NoiseGrainEffects.createMedian(radius, operateOnAlpha);
```

```python [Python]
result = NoiseGrainEffects.create_median(radius, operateOnAlpha)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateMedian(ctx, options.CreateMedianOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_median(CreateMedianOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_median(radius, operate_on_alpha);
```

:::

**Parameters** (the fields of `CreateMedianOptions`)

| Name                                                                                                                  | Type                | Required | Description               |
| --------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------- |
| `operateOnAlpha` (TypeScript, WebAssembly, Java, Python) · `OperateOnAlpha` (C#, Go) · `operate_on_alpha` (Rust, C++) | `boolean` \| `null` |          | Operate On Alpha Channel. |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                       | `number` \| `null`  |          | Radius [range 0..255].    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMedianLegacy {#createMedianLegacy}

Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createMedianLegacy(radius, operateOnAlphaChannel);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createMedianLegacy(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateMedianLegacy(radius, operateOnAlphaChannel);
```

```java [Java]
var result = NoiseGrainEffects.createMedianLegacy(radius, operateOnAlphaChannel);
```

```python [Python]
result = NoiseGrainEffects.create_median_legacy(radius, operateOnAlphaChannel)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateMedianLegacy(ctx, options.CreateMedianLegacyOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_median_legacy(CreateMedianLegacyOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_median_legacy(radius, operate_on_alpha_channel);
```

:::

**Parameters** (the fields of `CreateMedianLegacyOptions`)

| Name                                                                                                                                        | Type                | Required | Description               |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------- |
| `operateOnAlphaChannel` (TypeScript, WebAssembly, Java, Python) · `OperateOnAlphaChannel` (C#, Go) · `operate_on_alpha_channel` (Rust, C++) | `boolean` \| `null` |          | Operate On Alpha Channel. |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                                             | `number` \| `null`  |          | Radius [range 0..255].    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createNoise {#createNoise}

Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createNoise(amount, color, clip);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createNoise(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateNoise(amount, color, clip);
```

```java [Java]
var result = NoiseGrainEffects.createNoise(amount, color, clip);
```

```python [Python]
result = NoiseGrainEffects.create_noise(amount, color, clip)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateNoise(ctx, options.CreateNoiseOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_noise(CreateNoiseOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_noise(amount, color, clip);
```

:::

**Parameters** (the fields of `CreateNoiseOptions`)

| Name                                                                            | Type                | Required | Description                     |
| ------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null`  |          | Amount of Noise [range 0..100]. |
| `clip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clip` (C#, Go)     | `boolean` \| `null` |          | Clip Result Values.             |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | `boolean` \| `null` |          | Use Color Noise.                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createNoiseAlpha {#createNoiseAlpha}

Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createNoiseAlpha(
    noise,
    amount,
    originalAlpha,
    overflow,
    randomSeed,
    noisePhase,
    noiseOptionsCycleNoise,
    noiseOptionsCycle
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createNoiseAlpha(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateNoiseAlpha(noise, amount, originalAlpha, overflow, randomSeed, noisePhase, noiseOptionsCycleNoise, noiseOptionsCycle);
```

```java [Java]
var result = NoiseGrainEffects.createNoiseAlpha(noise, amount, originalAlpha, overflow, randomSeed, noisePhase, noiseOptionsCycleNoise, noiseOptionsCycle);
```

```python [Python]
result = NoiseGrainEffects.create_noise_alpha(noise, amount, originalAlpha, overflow, randomSeed, noisePhase, noiseOptionsCycleNoise, noiseOptionsCycle)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateNoiseAlpha(ctx, options.CreateNoiseAlphaOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_noise_alpha(CreateNoiseAlphaOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_noise_alpha(noise, amount, original_alpha, overflow, random_seed, noise_phase, noise_options_cycle_noise, noise_options_cycle);
```

:::

**Parameters** (the fields of `CreateNoiseAlphaOptions`)

| Name                                                                                                                                           | Type                | Required | Description                                                                               |
| ---------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)                                                                | `number` \| `null`  |          | Amount [range 0..100].                                                                    |
| `noise` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Noise` (C#, Go)                                                                  | `integer` \| `null` |          | Noise (0: Uniform Random, 1: Squared Random, 2: Uniform Animation, 3: Squared Animation). |
| `noiseOptionsCycle` (TypeScript, WebAssembly, Java, Python) · `NoiseOptionsCycle` (C#, Go) · `noise_options_cycle` (Rust, C++)                 | `number` \| `null`  |          | Cycle [range 1..100].                                                                     |
| `noiseOptionsCycleNoise` (TypeScript, WebAssembly, Java, Python) · `NoiseOptionsCycleNoise` (C#, Go) · `noise_options_cycle_noise` (Rust, C++) | `boolean` \| `null` |          | Cycle Noise.                                                                              |
| `noisePhase` (TypeScript, WebAssembly, Java, Python) · `NoisePhase` (C#, Go) · `noise_phase` (Rust, C++)                                       | `number` \| `null`  |          | Noise Phase.                                                                              |
| `originalAlpha` (TypeScript, WebAssembly, Java, Python) · `OriginalAlpha` (C#, Go) · `original_alpha` (Rust, C++)                              | `integer` \| `null` |          | Original Alpha (0: Add, 1: Clamp, 2: Scale, 3: Edges).                                    |
| `overflow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Overflow` (C#, Go)                                                            | `integer` \| `null` |          | Overflow (0: Clip, 1: Wrap Back, 2: Wrap).                                                |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                       | `number` \| `null`  |          | Random Seed [range 0..100000].                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createNoiseHLS {#createNoiseHLS}

Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createNoiseHLS(
    noise,
    hue,
    lightness,
    saturation,
    grainSize,
    noisePhase
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createNoiseHLS(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateNoiseHLS(noise, hue, lightness, saturation, grainSize, noisePhase);
```

```java [Java]
var result = NoiseGrainEffects.createNoiseHLS(noise, hue, lightness, saturation, grainSize, noisePhase);
```

```python [Python]
result = NoiseGrainEffects.create_noise_hls(noise, hue, lightness, saturation, grainSize, noisePhase)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateNoiseHLS(ctx, options.CreateNoiseHLSOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_noise_hls(CreateNoiseHLSOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_noise_hls(noise, hue, lightness, saturation, grain_size, noise_phase);
```

:::

**Parameters** (the fields of `CreateNoiseHLSOptions`)

| Name                                                                                                     | Type                | Required | Description                               |
| -------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------- |
| `grainSize` (TypeScript, WebAssembly, Java, Python) · `GrainSize` (C#, Go) · `grain_size` (Rust, C++)    | `number` \| `null`  |          | Grain Size [range 0..100].                |
| `hue` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hue` (C#, Go)                                | `number` \| `null`  |          | Hue [range 0..1000].                      |
| `lightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lightness` (C#, Go)                    | `number` \| `null`  |          | Lightness [range 0..1000].                |
| `noise` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Noise` (C#, Go)                            | `integer` \| `null` |          | Noise (0: Uniform, 1: Squared, 2: Grain). |
| `noisePhase` (TypeScript, WebAssembly, Java, Python) · `NoisePhase` (C#, Go) · `noise_phase` (Rust, C++) | `number` \| `null`  |          | Noise Phase.                              |
| `saturation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Saturation` (C#, Go)                  | `number` \| `null`  |          | Saturation [range 0..1000].               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createNoiseHLSAuto {#createNoiseHLSAuto}

Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createNoiseHLSAuto(
    noise,
    hue,
    lightness,
    saturation,
    grainSize,
    noiseAnimationSpeed
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createNoiseHLSAuto(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateNoiseHLSAuto(noise, hue, lightness, saturation, grainSize, noiseAnimationSpeed);
```

```java [Java]
var result = NoiseGrainEffects.createNoiseHLSAuto(noise, hue, lightness, saturation, grainSize, noiseAnimationSpeed);
```

```python [Python]
result = NoiseGrainEffects.create_noise_hls_auto(noise, hue, lightness, saturation, grainSize, noiseAnimationSpeed)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateNoiseHLSAuto(ctx, options.CreateNoiseHLSAutoOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_noise_hls_auto(CreateNoiseHLSAutoOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_noise_hls_auto(noise, hue, lightness, saturation, grain_size, noise_animation_speed);
```

:::

**Parameters** (the fields of `CreateNoiseHLSAutoOptions`)

| Name                                                                                                                                 | Type                | Required | Description                               |
| ------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ----------------------------------------- |
| `grainSize` (TypeScript, WebAssembly, Java, Python) · `GrainSize` (C#, Go) · `grain_size` (Rust, C++)                                | `number` \| `null`  |          | Grain Size [range 0..100].                |
| `hue` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hue` (C#, Go)                                                            | `number` \| `null`  |          | Hue [range 0..1000].                      |
| `lightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lightness` (C#, Go)                                                | `number` \| `null`  |          | Lightness [range 0..1000].                |
| `noise` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Noise` (C#, Go)                                                        | `integer` \| `null` |          | Noise (0: Uniform, 1: Squared, 2: Grain). |
| `noiseAnimationSpeed` (TypeScript, WebAssembly, Java, Python) · `NoiseAnimationSpeed` (C#, Go) · `noise_animation_speed` (Rust, C++) | `number` \| `null`  |          | Noise Animation Speed [range 0..1000].    |
| `saturation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Saturation` (C#, Go)                                              | `number` \| `null`  |          | Saturation [range 0..1000].               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRemoveGrain {#createRemoveGrain}

Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createRemoveGrain(
    viewingMode,
    previewRegionCenter,
    previewRegionWidth,
    previewRegionHeight,
    previewRegionShowBox,
    previewRegionBoxColor,
    noiseReductionSettingsNoiseReduction,
    noiseReductionSettingsPasses,
    noiseReductionSettingsMode,
    noiseReductionSettingsChannelNoiseReductionRedNoiseReduction,
    noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction,
    noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction,
    fineTuningChromaSuppression,
    fineTuningTexture,
    fineTuningNoiseSizeBias,
    fineTuningCleanSolidAreas,
    temporalFilteringEnabled,
    temporalFilteringAmount,
    temporalFilteringMotionSensitivity,
    unsharpMaskAmount,
    unsharpMaskRadius,
    unsharpMaskThreshold,
    samplingSourceFrame,
    samplingNumberOfSamples,
    samplingSampleSize,
    samplingSampleBoxColor,
    samplingSamplingProcess,
    samplingNoiseSamplePointsPoint1,
    samplingNoiseSamplePointsPoint2,
    samplingNoiseSamplePointsPoint3,
    samplingNoiseSamplePointsPoint4,
    samplingNoiseSamplePointsPoint5,
    samplingNoiseSamplePointsPoint6,
    samplingNoiseSamplePointsPoint7,
    samplingNoiseSamplePointsPoint8,
    samplingNoiseSamplePointsPoint9,
    samplingNoiseSamplePointsPoint10,
    blendWithOriginalAmount,
    blendWithOriginalCombineMatchAndMaskUsing,
    blendWithOriginalBlurMatte,
    blendWithOriginalColorMatchingMatchColorUsing,
    blendWithOriginalColorMatchingMatchingColor,
    blendWithOriginalColorMatchingMatchingTolerance,
    blendWithOriginalColorMatchingMatchingSoftness,
    blendWithOriginalColorMatchingInvertMatch,
    blendWithOriginalMaskingLayerMaskLayer,
    blendWithOriginalMaskingLayerMaskingMode,
    blendWithOriginalMaskingLayerIfMaskSizeDiffers
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createRemoveGrain(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateRemoveGrain(viewingMode, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, noiseReductionSettingsNoiseReduction, noiseReductionSettingsPasses, noiseReductionSettingsMode, noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, fineTuningChromaSuppression, fineTuningTexture, fineTuningNoiseSizeBias, fineTuningCleanSolidAreas, temporalFilteringEnabled, temporalFilteringAmount, temporalFilteringMotionSensitivity, unsharpMaskAmount, unsharpMaskRadius, unsharpMaskThreshold, samplingSourceFrame, samplingNumberOfSamples, samplingSampleSize, samplingSampleBoxColor, samplingSamplingProcess, samplingNoiseSamplePointsPoint1, samplingNoiseSamplePointsPoint2, samplingNoiseSamplePointsPoint3, samplingNoiseSamplePointsPoint4, samplingNoiseSamplePointsPoint5, samplingNoiseSamplePointsPoint6, samplingNoiseSamplePointsPoint7, samplingNoiseSamplePointsPoint8, samplingNoiseSamplePointsPoint9, samplingNoiseSamplePointsPoint10, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers);
```

```java [Java]
var result = NoiseGrainEffects.createRemoveGrain(viewingMode, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, noiseReductionSettingsNoiseReduction, noiseReductionSettingsPasses, noiseReductionSettingsMode, noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, fineTuningChromaSuppression, fineTuningTexture, fineTuningNoiseSizeBias, fineTuningCleanSolidAreas, temporalFilteringEnabled, temporalFilteringAmount, temporalFilteringMotionSensitivity, unsharpMaskAmount, unsharpMaskRadius, unsharpMaskThreshold, samplingSourceFrame, samplingNumberOfSamples, samplingSampleSize, samplingSampleBoxColor, samplingSamplingProcess, samplingNoiseSamplePointsPoint1, samplingNoiseSamplePointsPoint2, samplingNoiseSamplePointsPoint3, samplingNoiseSamplePointsPoint4, samplingNoiseSamplePointsPoint5, samplingNoiseSamplePointsPoint6, samplingNoiseSamplePointsPoint7, samplingNoiseSamplePointsPoint8, samplingNoiseSamplePointsPoint9, samplingNoiseSamplePointsPoint10, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers);
```

```python [Python]
result = NoiseGrainEffects.create_remove_grain(viewingMode, previewRegionCenter, previewRegionWidth, previewRegionHeight, previewRegionShowBox, previewRegionBoxColor, noiseReductionSettingsNoiseReduction, noiseReductionSettingsPasses, noiseReductionSettingsMode, noiseReductionSettingsChannelNoiseReductionRedNoiseReduction, noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction, noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction, fineTuningChromaSuppression, fineTuningTexture, fineTuningNoiseSizeBias, fineTuningCleanSolidAreas, temporalFilteringEnabled, temporalFilteringAmount, temporalFilteringMotionSensitivity, unsharpMaskAmount, unsharpMaskRadius, unsharpMaskThreshold, samplingSourceFrame, samplingNumberOfSamples, samplingSampleSize, samplingSampleBoxColor, samplingSamplingProcess, samplingNoiseSamplePointsPoint1, samplingNoiseSamplePointsPoint2, samplingNoiseSamplePointsPoint3, samplingNoiseSamplePointsPoint4, samplingNoiseSamplePointsPoint5, samplingNoiseSamplePointsPoint6, samplingNoiseSamplePointsPoint7, samplingNoiseSamplePointsPoint8, samplingNoiseSamplePointsPoint9, samplingNoiseSamplePointsPoint10, blendWithOriginalAmount, blendWithOriginalCombineMatchAndMaskUsing, blendWithOriginalBlurMatte, blendWithOriginalColorMatchingMatchColorUsing, blendWithOriginalColorMatchingMatchingColor, blendWithOriginalColorMatchingMatchingTolerance, blendWithOriginalColorMatchingMatchingSoftness, blendWithOriginalColorMatchingInvertMatch, blendWithOriginalMaskingLayerMaskLayer, blendWithOriginalMaskingLayerMaskingMode, blendWithOriginalMaskingLayerIfMaskSizeDiffers)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateRemoveGrain(ctx, options.CreateRemoveGrainOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_remove_grain(CreateRemoveGrainOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_remove_grain(viewing_mode, preview_region_center, preview_region_width, preview_region_height, preview_region_show_box, preview_region_box_color, noise_reduction_settings_noise_reduction, noise_reduction_settings_passes, noise_reduction_settings_mode, noise_reduction_settings_channel_noise_reduction_red_noise_reduction, noise_reduction_settings_channel_noise_reduction_green_noise_reduction, noise_reduction_settings_channel_noise_reduction_blue_noise_reduction, fine_tuning_chroma_suppression, fine_tuning_texture, fine_tuning_noise_size_bias, fine_tuning_clean_solid_areas, temporal_filtering_enabled, temporal_filtering_amount, temporal_filtering_motion_sensitivity, unsharp_mask_amount, unsharp_mask_radius, unsharp_mask_threshold, sampling_source_frame, sampling_number_of_samples, sampling_sample_size, sampling_sample_box_color, sampling_sampling_process, sampling_noise_sample_points_point1, sampling_noise_sample_points_point2, sampling_noise_sample_points_point3, sampling_noise_sample_points_point4, sampling_noise_sample_points_point5, sampling_noise_sample_points_point6, sampling_noise_sample_points_point7, sampling_noise_sample_points_point8, sampling_noise_sample_points_point9, sampling_noise_sample_points_point10, blend_with_original_amount, blend_with_original_combine_match_and_mask_using, blend_with_original_blur_matte, blend_with_original_color_matching_match_color_using, blend_with_original_color_matching_matching_color, blend_with_original_color_matching_matching_tolerance, blend_with_original_color_matching_matching_softness, blend_with_original_color_matching_invert_match, blend_with_original_masking_layer_mask_layer, blend_with_original_masking_layer_masking_mode, blend_with_original_masking_layer_if_mask_size_differs);
```

:::

**Parameters** (the fields of `CreateRemoveGrainOptions`)

| Name                                                                                                                                                                                                                                                                        | Type                                                 | Required | Description                                                                      |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------- |
| `blendWithOriginalAmount` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalAmount` (C#, Go) · `blend_with_original_amount` (Rust, C++)                                                                                                                           | `number` \| `null`                                   |          | Amount [range 0..100].                                                           |
| `blendWithOriginalBlurMatte` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalBlurMatte` (C#, Go) · `blend_with_original_blur_matte` (Rust, C++)                                                                                                                 | `number` \| `null`                                   |          | Blur Matte [range 0..1000].                                                      |
| `blendWithOriginalColorMatchingInvertMatch` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingInvertMatch` (C#, Go) · `blend_with_original_color_matching_invert_match` (Rust, C++)                                                                  | `boolean` \| `null`                                  |          | Invert Match.                                                                    |
| `blendWithOriginalColorMatchingMatchColorUsing` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchColorUsing` (C#, Go) · `blend_with_original_color_matching_match_color_using` (Rust, C++)                                                     | `integer` \| `null`                                  |          | Match Color Using (0: RGB, 1: Hue, 2: Chroma).                                   |
| `blendWithOriginalColorMatchingMatchingColor` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingColor` (C#, Go) · `blend_with_original_color_matching_matching_color` (Rust, C++)                                                            | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Matching Color.                                                                  |
| `blendWithOriginalColorMatchingMatchingSoftness` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingSoftness` (C#, Go) · `blend_with_original_color_matching_matching_softness` (Rust, C++)                                                   | `number` \| `null`                                   |          | Matching Softness [range 0..100].                                                |
| `blendWithOriginalColorMatchingMatchingTolerance` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalColorMatchingMatchingTolerance` (C#, Go) · `blend_with_original_color_matching_matching_tolerance` (Rust, C++)                                                | `number` \| `null`                                   |          | Matching Tolerance [range 0..100].                                               |
| `blendWithOriginalCombineMatchAndMaskUsing` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalCombineMatchAndMaskUsing` (C#, Go) · `blend_with_original_combine_match_and_mask_using` (Rust, C++)                                                                 | `integer` \| `null`                                  |          | Combine Match and Mask Using (0: Add, 1: Multiply).                              |
| `blendWithOriginalMaskingLayerIfMaskSizeDiffers` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerIfMaskSizeDiffers` (C#, Go) · `blend_with_original_masking_layer_if_mask_size_differs` (Rust, C++)                                                 | `integer` \| `null`                                  |          | If Mask Size Differs (0: Center, 1: Stretch to Fit).                             |
| `blendWithOriginalMaskingLayerMaskLayer` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerMaskLayer` (C#, Go) · `blend_with_original_masking_layer_mask_layer` (Rust, C++)                                                                           | `integer` \| `null`                                  |          | Mask Layer.                                                                      |
| `blendWithOriginalMaskingLayerMaskingMode` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginalMaskingLayerMaskingMode` (C#, Go) · `blend_with_original_masking_layer_masking_mode` (Rust, C++)                                                                     | `integer` \| `null`                                  |          | Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha). |
| `fineTuningChromaSuppression` (TypeScript, WebAssembly, Java, Python) · `FineTuningChromaSuppression` (C#, Go) · `fine_tuning_chroma_suppression` (Rust, C++)                                                                                                               | `number` \| `null`                                   |          | Chroma Suppression [range 0..10].                                                |
| `fineTuningCleanSolidAreas` (TypeScript, WebAssembly, Java, Python) · `FineTuningCleanSolidAreas` (C#, Go) · `fine_tuning_clean_solid_areas` (Rust, C++)                                                                                                                    | `number` \| `null`                                   |          | Clean Solid Areas [range 0..1].                                                  |
| `fineTuningNoiseSizeBias` (TypeScript, WebAssembly, Java, Python) · `FineTuningNoiseSizeBias` (C#, Go) · `fine_tuning_noise_size_bias` (Rust, C++)                                                                                                                          | `number` \| `null`                                   |          | Noise Size Bias [range -1..1].                                                   |
| `fineTuningTexture` (TypeScript, WebAssembly, Java, Python) · `FineTuningTexture` (C#, Go) · `fine_tuning_texture` (Rust, C++)                                                                                                                                              | `number` \| `null`                                   |          | Texture [range 0..1].                                                            |
| `noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction` (TypeScript, WebAssembly, Java, Python) · `NoiseReductionSettingsChannelNoiseReductionBlueNoiseReduction` (C#, Go) · `noise_reduction_settings_channel_noise_reduction_blue_noise_reduction` (Rust, C++)    | `number` \| `null`                                   |          | Blue Noise Reduction [range 0..100].                                             |
| `noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction` (TypeScript, WebAssembly, Java, Python) · `NoiseReductionSettingsChannelNoiseReductionGreenNoiseReduction` (C#, Go) · `noise_reduction_settings_channel_noise_reduction_green_noise_reduction` (Rust, C++) | `number` \| `null`                                   |          | Green Noise Reduction [range 0..100].                                            |
| `noiseReductionSettingsChannelNoiseReductionRedNoiseReduction` (TypeScript, WebAssembly, Java, Python) · `NoiseReductionSettingsChannelNoiseReductionRedNoiseReduction` (C#, Go) · `noise_reduction_settings_channel_noise_reduction_red_noise_reduction` (Rust, C++)       | `number` \| `null`                                   |          | Red Noise Reduction [range 0..100].                                              |
| `noiseReductionSettingsMode` (TypeScript, WebAssembly, Java, Python) · `NoiseReductionSettingsMode` (C#, Go) · `noise_reduction_settings_mode` (Rust, C++)                                                                                                                  | `integer` \| `null`                                  |          | Mode (0: Multichannel, 1: Single Channel).                                       |
| `noiseReductionSettingsNoiseReduction` (TypeScript, WebAssembly, Java, Python) · `NoiseReductionSettingsNoiseReduction` (C#, Go) · `noise_reduction_settings_noise_reduction` (Rust, C++)                                                                                   | `number` \| `null`                                   |          | Noise Reduction [range 0..100].                                                  |
| `noiseReductionSettingsPasses` (TypeScript, WebAssembly, Java, Python) · `NoiseReductionSettingsPasses` (C#, Go) · `noise_reduction_settings_passes` (Rust, C++)                                                                                                            | `number` \| `null`                                   |          | Passes [range 1..8].                                                             |
| `previewRegionBoxColor` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionBoxColor` (C#, Go) · `preview_region_box_color` (Rust, C++)                                                                                                                                 | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Box Color.                                                                       |
| `previewRegionCenter` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionCenter` (C#, Go) · `preview_region_center` (Rust, C++)                                                                                                                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                                                          |
| `previewRegionHeight` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionHeight` (C#, Go) · `preview_region_height` (Rust, C++)                                                                                                                                        | `number` \| `null`                                   |          | Height [range 1..10000].                                                         |
| `previewRegionShowBox` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionShowBox` (C#, Go) · `preview_region_show_box` (Rust, C++)                                                                                                                                    | `boolean` \| `null`                                  |          | Show Box.                                                                        |
| `previewRegionWidth` (TypeScript, WebAssembly, Java, Python) · `PreviewRegionWidth` (C#, Go) · `preview_region_width` (Rust, C++)                                                                                                                                           | `number` \| `null`                                   |          | Width [range 1..10000].                                                          |
| `samplingNoiseSamplePointsPoint1` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint1` (C#, Go) · `sampling_noise_sample_points_point1` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 1.                                                                               |
| `samplingNoiseSamplePointsPoint10` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint10` (C#, Go) · `sampling_noise_sample_points_point10` (Rust, C++)                                                                                               | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 10.                                                                              |
| `samplingNoiseSamplePointsPoint2` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint2` (C#, Go) · `sampling_noise_sample_points_point2` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 2.                                                                               |
| `samplingNoiseSamplePointsPoint3` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint3` (C#, Go) · `sampling_noise_sample_points_point3` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 3.                                                                               |
| `samplingNoiseSamplePointsPoint4` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint4` (C#, Go) · `sampling_noise_sample_points_point4` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 4.                                                                               |
| `samplingNoiseSamplePointsPoint5` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint5` (C#, Go) · `sampling_noise_sample_points_point5` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 5.                                                                               |
| `samplingNoiseSamplePointsPoint6` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint6` (C#, Go) · `sampling_noise_sample_points_point6` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 6.                                                                               |
| `samplingNoiseSamplePointsPoint7` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint7` (C#, Go) · `sampling_noise_sample_points_point7` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 7.                                                                               |
| `samplingNoiseSamplePointsPoint8` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint8` (C#, Go) · `sampling_noise_sample_points_point8` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 8.                                                                               |
| `samplingNoiseSamplePointsPoint9` (TypeScript, WebAssembly, Java, Python) · `SamplingNoiseSamplePointsPoint9` (C#, Go) · `sampling_noise_sample_points_point9` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | 9.                                                                               |
| `samplingNumberOfSamples` (TypeScript, WebAssembly, Java, Python) · `SamplingNumberOfSamples` (C#, Go) · `sampling_number_of_samples` (Rust, C++)                                                                                                                           | `number` \| `null`                                   |          | Number of Samples [range 1..500].                                                |
| `samplingSampleBoxColor` (TypeScript, WebAssembly, Java, Python) · `SamplingSampleBoxColor` (C#, Go) · `sampling_sample_box_color` (Rust, C++)                                                                                                                              | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Sample Box Color.                                                                |
| `samplingSampleSize` (TypeScript, WebAssembly, Java, Python) · `SamplingSampleSize` (C#, Go) · `sampling_sample_size` (Rust, C++)                                                                                                                                           | `number` \| `null`                                   |          | Sample Size [range 3..256].                                                      |
| `samplingSamplingProcess` (TypeScript, WebAssembly, Java, Python) · `SamplingSamplingProcess` (C#, Go) · `sampling_sampling_process` (Rust, C++)                                                                                                                            | `integer` \| `null`                                  |          | Sampling Process (0: Automatic, 1: Manual).                                      |
| `samplingSourceFrame` (TypeScript, WebAssembly, Java, Python) · `SamplingSourceFrame` (C#, Go) · `sampling_source_frame` (Rust, C++)                                                                                                                                        | `number` \| `null`                                   |          | Source Frame [range -1..100000].                                                 |
| `temporalFilteringAmount` (TypeScript, WebAssembly, Java, Python) · `TemporalFilteringAmount` (C#, Go) · `temporal_filtering_amount` (Rust, C++)                                                                                                                            | `number` \| `null`                                   |          | Amount [range 0..100].                                                           |
| `temporalFilteringEnabled` (TypeScript, WebAssembly, Java, Python) · `TemporalFilteringEnabled` (C#, Go) · `temporal_filtering_enabled` (Rust, C++)                                                                                                                         | `boolean` \| `null`                                  |          | Enabled.                                                                         |
| `temporalFilteringMotionSensitivity` (TypeScript, WebAssembly, Java, Python) · `TemporalFilteringMotionSensitivity` (C#, Go) · `temporal_filtering_motion_sensitivity` (Rust, C++)                                                                                          | `number` \| `null`                                   |          | Motion Sensitivity [range 0..1].                                                 |
| `unsharpMaskAmount` (TypeScript, WebAssembly, Java, Python) · `UnsharpMaskAmount` (C#, Go) · `unsharp_mask_amount` (Rust, C++)                                                                                                                                              | `number` \| `null`                                   |          | Amount [range 0..500].                                                           |
| `unsharpMaskRadius` (TypeScript, WebAssembly, Java, Python) · `UnsharpMaskRadius` (C#, Go) · `unsharp_mask_radius` (Rust, C++)                                                                                                                                              | `number` \| `null`                                   |          | Radius [range 0.1..100].                                                         |
| `unsharpMaskThreshold` (TypeScript, WebAssembly, Java, Python) · `UnsharpMaskThreshold` (C#, Go) · `unsharp_mask_threshold` (Rust, C++)                                                                                                                                     | `number` \| `null`                                   |          | Threshold [range 0..255].                                                        |
| `viewingMode` (TypeScript, WebAssembly, Java, Python) · `ViewingMode` (C#, Go) · `viewing_mode` (Rust, C++)                                                                                                                                                                 | `integer` \| `null`                                  |          | Viewing Mode (0: Preview, 1: Noise Samples, 2: Blending Matte, 3: Final Output). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTurbulentNoise {#createTurbulentNoise}

Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = NoiseGrainEffects.createTurbulentNoise(
    fractalType,
    noiseType,
    invert,
    contrast,
    brightness,
    overflow,
    transformRotation,
    transformUniformScaling,
    transformScale,
    transformScaleWidth,
    transformScaleHeight,
    transformOffset,
    transformPerspectiveOffset,
    complexity,
    subSettingsSubInfluence,
    subSettingsSubScaling,
    evolution,
    evolutionOptionsTurbulenceFactor,
    evolutionOptionsRandomSeed,
    opacity,
    blendingMode,
    blend
);
```

```ts [WebAssembly]
const result = NoiseGrainEffects.createTurbulentNoise(options);
```

```csharp [C#]
var result = NoiseGrainEffects.CreateTurbulentNoise(fractalType, noiseType, invert, contrast, brightness, overflow, transformRotation, transformUniformScaling, transformScale, transformScaleWidth, transformScaleHeight, transformOffset, transformPerspectiveOffset, complexity, subSettingsSubInfluence, subSettingsSubScaling, evolution, evolutionOptionsTurbulenceFactor, evolutionOptionsRandomSeed, opacity, blendingMode, blend);
```

```java [Java]
var result = NoiseGrainEffects.createTurbulentNoise(fractalType, noiseType, invert, contrast, brightness, overflow, transformRotation, transformUniformScaling, transformScale, transformScaleWidth, transformScaleHeight, transformOffset, transformPerspectiveOffset, complexity, subSettingsSubInfluence, subSettingsSubScaling, evolution, evolutionOptionsTurbulenceFactor, evolutionOptionsRandomSeed, opacity, blendingMode, blend);
```

```python [Python]
result = NoiseGrainEffects.create_turbulent_noise(fractalType, noiseType, invert, contrast, brightness, overflow, transformRotation, transformUniformScaling, transformScale, transformScaleWidth, transformScaleHeight, transformOffset, transformPerspectiveOffset, complexity, subSettingsSubInfluence, subSettingsSubScaling, evolution, evolutionOptionsTurbulenceFactor, evolutionOptionsRandomSeed, opacity, blendingMode, blend)
```

```go [Go]
result, _, err := client.NoiseGrainEffects.CreateTurbulentNoise(ctx, options.CreateTurbulentNoiseOptions{})
```

```rust [Rust]
let result = NoiseGrainEffects::create_turbulent_noise(CreateTurbulentNoiseOptions::default())?;
```

```cpp [C++]
auto result = NoiseGrainEffects::create_turbulent_noise(fractal_type, noise_type, invert, contrast, brightness, overflow, transform_rotation, transform_uniform_scaling, transform_scale, transform_scale_width, transform_scale_height, transform_offset, transform_perspective_offset, complexity, sub_settings_sub_influence, sub_settings_sub_scaling, evolution, evolution_options_turbulence_factor, evolution_options_random_seed, opacity, blending_mode, blend);
```

:::

**Parameters** (the fields of `CreateTurbulentNoiseOptions`)

| Name                                                                                                                                                                         | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                                                                | `number` \| `null`                                   |          | Blend With Original [range 0..100].                                                                                                                                                                                                                                                                                                                                             |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                                                               | `integer` \| `null`                                  |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul). |
| `brightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brightness` (C#, Go)                                                                                      | `number` \| `null`                                   |          | Brightness [range -10000..10000].                                                                                                                                                                                                                                                                                                                                               |
| `complexity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Complexity` (C#, Go)                                                                                      | `number` \| `null`                                   |          | Complexity [range 1..20].                                                                                                                                                                                                                                                                                                                                                       |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                                                                                          | `number` \| `null`                                   |          | Contrast [range 0..10000].                                                                                                                                                                                                                                                                                                                                                      |
| `evolution` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Evolution` (C#, Go)                                                                                        | `number` \| `null`                                   |          | Evolution.                                                                                                                                                                                                                                                                                                                                                                      |
| `evolutionOptionsRandomSeed` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsRandomSeed` (C#, Go) · `evolution_options_random_seed` (Rust, C++)                   | `number` \| `null`                                   |          | Random Seed [range 0..100000].                                                                                                                                                                                                                                                                                                                                                  |
| `evolutionOptionsTurbulenceFactor` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsTurbulenceFactor` (C#, Go) · `evolution_options_turbulence_factor` (Rust, C++) | `number` \| `null`                                   |          | Turbulence Factor [range 0..10].                                                                                                                                                                                                                                                                                                                                                |
| `fractalType` (TypeScript, WebAssembly, Java, Python) · `FractalType` (C#, Go) · `fractal_type` (Rust, C++)                                                                  | `integer` \| `null`                                  |          | Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).                                                                                                                                                                                                                 |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                                                                              | `boolean` \| `null`                                  |          | Invert.                                                                                                                                                                                                                                                                                                                                                                         |
| `noiseType` (TypeScript, WebAssembly, Java, Python) · `NoiseType` (C#, Go) · `noise_type` (Rust, C++)                                                                        | `integer` \| `null`                                  |          | Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).                                                                                                                                                                                                                                                                                                                    |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                                                            | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                                                                                                                                                                                                                                                                                         |
| `overflow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Overflow` (C#, Go)                                                                                          | `integer` \| `null`                                  |          | Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).                                                                                                                                                                                                                                                                                                          |
| `subSettingsSubInfluence` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubInfluence` (C#, Go) · `sub_settings_sub_influence` (Rust, C++)                            | `number` \| `null`                                   |          | Sub Influence (%) [range 0..100].                                                                                                                                                                                                                                                                                                                                               |
| `subSettingsSubScaling` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubScaling` (C#, Go) · `sub_settings_sub_scaling` (Rust, C++)                                  | `number` \| `null`                                   |          | Sub Scaling [range 10..10000].                                                                                                                                                                                                                                                                                                                                                  |
| `transformOffset` (TypeScript, WebAssembly, Java, Python) · `TransformOffset` (C#, Go) · `transform_offset` (Rust, C++)                                                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset Turbulence.                                                                                                                                                                                                                                                                                                                                                              |
| `transformPerspectiveOffset` (TypeScript, WebAssembly, Java, Python) · `TransformPerspectiveOffset` (C#, Go) · `transform_perspective_offset` (Rust, C++)                    | `boolean` \| `null`                                  |          | Perspective Offset.                                                                                                                                                                                                                                                                                                                                                             |
| `transformRotation` (TypeScript, WebAssembly, Java, Python) · `TransformRotation` (C#, Go) · `transform_rotation` (Rust, C++)                                                | `number` \| `null`                                   |          | Rotation.                                                                                                                                                                                                                                                                                                                                                                       |
| `transformScale` (TypeScript, WebAssembly, Java, Python) · `TransformScale` (C#, Go) · `transform_scale` (Rust, C++)                                                         | `number` \| `null`                                   |          | Scale [range 1..10000].                                                                                                                                                                                                                                                                                                                                                         |
| `transformScaleHeight` (TypeScript, WebAssembly, Java, Python) · `TransformScaleHeight` (C#, Go) · `transform_scale_height` (Rust, C++)                                      | `number` \| `null`                                   |          | Scale Height [range 1..10000].                                                                                                                                                                                                                                                                                                                                                  |
| `transformScaleWidth` (TypeScript, WebAssembly, Java, Python) · `TransformScaleWidth` (C#, Go) · `transform_scale_width` (Rust, C++)                                         | `number` \| `null`                                   |          | Scale Width [range 1..10000].                                                                                                                                                                                                                                                                                                                                                   |
| `transformUniformScaling` (TypeScript, WebAssembly, Java, Python) · `TransformUniformScaling` (C#, Go) · `transform_uniform_scaling` (Rust, C++)                             | `boolean` \| `null`                                  |          | Uniform Scaling.                                                                                                                                                                                                                                                                                                                                                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
