---
title: GenerateEffects
outline: [2]
---

# GenerateEffects

A library class: its methods are called on the class itself.

| Method                                              | Summary                                                                                                    |
| --------------------------------------------------- | ---------------------------------------------------------------------------------------------------------- |
| [create4ColorGradient](#create4ColorGradient)       | Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.   |
| [createAdvancedLightning](#createAdvancedLightning) | Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults. |
| [createAudioSpectrum](#createAudioSpectrum)         | Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.     |
| [createAudioWaveform](#createAudioWaveform)         | Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.     |
| [createBeam](#createBeam)                           | Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.               |
| [createCellPattern](#createCellPattern)             | Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.       |
| [createCheckerboard](#createCheckerboard)           | Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.       |
| [createCircle](#createCircle)                       | Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.             |
| [createEllipse](#createEllipse)                     | Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.            |
| [createEyedropperFill](#createEyedropperFill)       | Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.    |
| [createFill](#createFill)                           | Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.               |
| [createFractal](#createFractal)                     | Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.            |
| [createGradientRamp](#createGradientRamp)           | Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.      |
| [createGrid](#createGrid)                           | Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.               |
| [createLensFlare](#createLensFlare)                 | Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.         |
| [createLightRays](#createLightRays)                 | Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.         |
| [createLightSweep](#createLightSweep)               | Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.        |
| [createPaintBeads](#createPaintBeads)               | Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.        |
| [createPaintBucket](#createPaintBucket)             | Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.       |
| [createRadialLightBurst](#createRadialLightBurst)   | Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults. |
| [createRadioWaves](#createRadioWaves)               | Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.        |
| [createScribble](#createScribble)                   | Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.           |
| [createStroke](#createStroke)                       | Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.             |
| [createVegas](#createVegas)                         | Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.              |
| [createWovenThreads](#createWovenThreads)           | Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.      |
| [createWriteOn](#createWriteOn)                     | Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.           |

## create4ColorGradient {#create4ColorGradient}

Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.create4ColorGradient(
    positionsColorsPoint1,
    positionsColorsColor1,
    positionsColorsPoint2,
    positionsColorsColor2,
    positionsColorsPoint3,
    positionsColorsColor3,
    positionsColorsPoint4,
    positionsColorsColor4,
    blend,
    jitter,
    opacity,
    blendingMode
);
```

```ts [WebAssembly]
const result = GenerateEffects.create4ColorGradient(options);
```

```csharp [C#]
var result = GenerateEffects.Create4ColorGradient(positionsColorsPoint1, positionsColorsColor1, positionsColorsPoint2, positionsColorsColor2, positionsColorsPoint3, positionsColorsColor3, positionsColorsPoint4, positionsColorsColor4, blend, jitter, opacity, blendingMode);
```

```java [Java]
var result = GenerateEffects.create4ColorGradient(positionsColorsPoint1, positionsColorsColor1, positionsColorsPoint2, positionsColorsColor2, positionsColorsPoint3, positionsColorsColor3, positionsColorsPoint4, positionsColorsColor4, blend, jitter, opacity, blendingMode);
```

```python [Python]
result = GenerateEffects.create4_color_gradient(positionsColorsPoint1, positionsColorsColor1, positionsColorsPoint2, positionsColorsColor2, positionsColorsPoint3, positionsColorsColor3, positionsColorsPoint4, positionsColorsColor4, blend, jitter, opacity, blendingMode)
```

```go [Go]
result, _, err := client.GenerateEffects.Create4ColorGradient(ctx, options.Create4ColorGradientOptions{})
```

```rust [Rust]
let result = GenerateEffects::create4_color_gradient(Create4ColorGradientOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create4_color_gradient(positions_colors_point1, positions_colors_color1, positions_colors_point2, positions_colors_color2, positions_colors_point3, positions_colors_color3, positions_colors_point4, positions_colors_color4, blend, jitter, opacity, blending_mode);
```

:::

**Parameters** (the fields of `Create4ColorGradientOptions`)

| Name                                                                                                                                       | Type                                                 | Required | Description                                                                                                                                                                                                                                              |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                              | `number` \| `null`                                   |          | Blend [range 1..10000].                                                                                                                                                                                                                                  |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                             | `integer` \| `null`                                  |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity). |
| `jitter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Jitter` (C#, Go)                                                            | `number` \| `null`                                   |          | Jitter [range 0..500].                                                                                                                                                                                                                                   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                                                                                                                                                                  |
| `positionsColorsColor1` (TypeScript, WebAssembly, Java, Python) · `PositionsColorsColor1` (C#, Go) · `positions_colors_color1` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 1.                                                                                                                                                                                                                                                 |
| `positionsColorsColor2` (TypeScript, WebAssembly, Java, Python) · `PositionsColorsColor2` (C#, Go) · `positions_colors_color2` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 2.                                                                                                                                                                                                                                                 |
| `positionsColorsColor3` (TypeScript, WebAssembly, Java, Python) · `PositionsColorsColor3` (C#, Go) · `positions_colors_color3` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 3.                                                                                                                                                                                                                                                 |
| `positionsColorsColor4` (TypeScript, WebAssembly, Java, Python) · `PositionsColorsColor4` (C#, Go) · `positions_colors_color4` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 4.                                                                                                                                                                                                                                                 |
| `positionsColorsPoint1` (TypeScript, WebAssembly, Java, Python) · `PositionsColorsPoint1` (C#, Go) · `positions_colors_point1` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 1.                                                                                                                                                                                                                                                 |
| `positionsColorsPoint2` (TypeScript, WebAssembly, Java, Python) · `PositionsColorsPoint2` (C#, Go) · `positions_colors_point2` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 2.                                                                                                                                                                                                                                                 |
| `positionsColorsPoint3` (TypeScript, WebAssembly, Java, Python) · `PositionsColorsPoint3` (C#, Go) · `positions_colors_point3` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 3.                                                                                                                                                                                                                                                 |
| `positionsColorsPoint4` (TypeScript, WebAssembly, Java, Python) · `PositionsColorsPoint4` (C#, Go) · `positions_colors_point4` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 4.                                                                                                                                                                                                                                                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createAdvancedLightning {#createAdvancedLightning}

Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createAdvancedLightning(
    lightningType,
    origin,
    direction,
    conductivityState,
    coreSettingsCoreRadius,
    coreSettingsCoreOpacity,
    coreSettingsCoreColor,
    glowSettingsGlowRadius,
    glowSettingsGlowOpacity,
    glowSettingsGlowColor,
    turbulence,
    forking,
    decay,
    decayMainCore,
    alphaObstacle,
    compositeOnOriginal,
    expertSettingsComplexity,
    expertSettingsMinForkDistance,
    expertSettingsTerminationThreshold,
    expertSettingsMainCoreCollisionOnly,
    expertSettingsFractalType,
    expertSettingsCoreDrain,
    expertSettingsForkStrength,
    expertSettingsForkVariation
);
```

```ts [WebAssembly]
const result = GenerateEffects.createAdvancedLightning(options);
```

```csharp [C#]
var result = GenerateEffects.CreateAdvancedLightning(lightningType, origin, direction, conductivityState, coreSettingsCoreRadius, coreSettingsCoreOpacity, coreSettingsCoreColor, glowSettingsGlowRadius, glowSettingsGlowOpacity, glowSettingsGlowColor, turbulence, forking, decay, decayMainCore, alphaObstacle, compositeOnOriginal, expertSettingsComplexity, expertSettingsMinForkDistance, expertSettingsTerminationThreshold, expertSettingsMainCoreCollisionOnly, expertSettingsFractalType, expertSettingsCoreDrain, expertSettingsForkStrength, expertSettingsForkVariation);
```

```java [Java]
var result = GenerateEffects.createAdvancedLightning(lightningType, origin, direction, conductivityState, coreSettingsCoreRadius, coreSettingsCoreOpacity, coreSettingsCoreColor, glowSettingsGlowRadius, glowSettingsGlowOpacity, glowSettingsGlowColor, turbulence, forking, decay, decayMainCore, alphaObstacle, compositeOnOriginal, expertSettingsComplexity, expertSettingsMinForkDistance, expertSettingsTerminationThreshold, expertSettingsMainCoreCollisionOnly, expertSettingsFractalType, expertSettingsCoreDrain, expertSettingsForkStrength, expertSettingsForkVariation);
```

```python [Python]
result = GenerateEffects.create_advanced_lightning(lightningType, origin, direction, conductivityState, coreSettingsCoreRadius, coreSettingsCoreOpacity, coreSettingsCoreColor, glowSettingsGlowRadius, glowSettingsGlowOpacity, glowSettingsGlowColor, turbulence, forking, decay, decayMainCore, alphaObstacle, compositeOnOriginal, expertSettingsComplexity, expertSettingsMinForkDistance, expertSettingsTerminationThreshold, expertSettingsMainCoreCollisionOnly, expertSettingsFractalType, expertSettingsCoreDrain, expertSettingsForkStrength, expertSettingsForkVariation)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateAdvancedLightning(ctx, options.CreateAdvancedLightningOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_advanced_lightning(CreateAdvancedLightningOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_advanced_lightning(lightning_type, origin, direction, conductivity_state, core_settings_core_radius, core_settings_core_opacity, core_settings_core_color, glow_settings_glow_radius, glow_settings_glow_opacity, glow_settings_glow_color, turbulence, forking, decay, decay_main_core, alpha_obstacle, composite_on_original, expert_settings_complexity, expert_settings_min_fork_distance, expert_settings_termination_threshold, expert_settings_main_core_collision_only, expert_settings_fractal_type, expert_settings_core_drain, expert_settings_fork_strength, expert_settings_fork_variation);
```

:::

**Parameters** (the fields of `CreateAdvancedLightningOptions`)

| Name                                                                                                                                                                                    | Type                                                 | Required | Description                                                                                                             |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `alphaObstacle` (TypeScript, WebAssembly, Java, Python) · `AlphaObstacle` (C#, Go) · `alpha_obstacle` (Rust, C++)                                                                       | `number` \| `null`                                   |          | Alpha Obstacle [range -10..10].                                                                                         |
| `compositeOnOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOnOriginal` (C#, Go) · `composite_on_original` (Rust, C++)                                                    | `boolean` \| `null`                                  |          | Composite On Original.                                                                                                  |
| `conductivityState` (TypeScript, WebAssembly, Java, Python) · `ConductivityState` (C#, Go) · `conductivity_state` (Rust, C++)                                                           | `number` \| `null`                                   |          | Conductivity State [range 0..100000].                                                                                   |
| `coreSettingsCoreColor` (TypeScript, WebAssembly, Java, Python) · `CoreSettingsCoreColor` (C#, Go) · `core_settings_core_color` (Rust, C++)                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Core Color.                                                                                                             |
| `coreSettingsCoreOpacity` (TypeScript, WebAssembly, Java, Python) · `CoreSettingsCoreOpacity` (C#, Go) · `core_settings_core_opacity` (Rust, C++)                                       | `number` \| `null`                                   |          | Core Opacity [range 0..100].                                                                                            |
| `coreSettingsCoreRadius` (TypeScript, WebAssembly, Java, Python) · `CoreSettingsCoreRadius` (C#, Go) · `core_settings_core_radius` (Rust, C++)                                          | `number` \| `null`                                   |          | Core Radius [range 0..100].                                                                                             |
| `decay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decay` (C#, Go)                                                                                                           | `number` \| `null`                                   |          | Decay [range 0..1].                                                                                                     |
| `decayMainCore` (TypeScript, WebAssembly, Java, Python) · `DecayMainCore` (C#, Go) · `decay_main_core` (Rust, C++)                                                                      | `boolean` \| `null`                                  |          | Decay Main Core.                                                                                                        |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                                                                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Direction.                                                                                                              |
| `expertSettingsComplexity` (TypeScript, WebAssembly, Java, Python) · `ExpertSettingsComplexity` (C#, Go) · `expert_settings_complexity` (Rust, C++)                                     | `number` \| `null`                                   |          | Complexity [range 1..12].                                                                                               |
| `expertSettingsCoreDrain` (TypeScript, WebAssembly, Java, Python) · `ExpertSettingsCoreDrain` (C#, Go) · `expert_settings_core_drain` (Rust, C++)                                       | `number` \| `null`                                   |          | Core Drain [range 0..100].                                                                                              |
| `expertSettingsForkStrength` (TypeScript, WebAssembly, Java, Python) · `ExpertSettingsForkStrength` (C#, Go) · `expert_settings_fork_strength` (Rust, C++)                              | `number` \| `null`                                   |          | Fork Strength [range 0..100].                                                                                           |
| `expertSettingsForkVariation` (TypeScript, WebAssembly, Java, Python) · `ExpertSettingsForkVariation` (C#, Go) · `expert_settings_fork_variation` (Rust, C++)                           | `number` \| `null`                                   |          | Fork Variation [range 0..100].                                                                                          |
| `expertSettingsFractalType` (TypeScript, WebAssembly, Java, Python) · `ExpertSettingsFractalType` (C#, Go) · `expert_settings_fractal_type` (Rust, C++)                                 | `integer` \| `null`                                  |          | Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).                                                                    |
| `expertSettingsMainCoreCollisionOnly` (TypeScript, WebAssembly, Java, Python) · `ExpertSettingsMainCoreCollisionOnly` (C#, Go) · `expert_settings_main_core_collision_only` (Rust, C++) | `boolean` \| `null`                                  |          | Main Core Collision Only.                                                                                               |
| `expertSettingsMinForkDistance` (TypeScript, WebAssembly, Java, Python) · `ExpertSettingsMinForkDistance` (C#, Go) · `expert_settings_min_fork_distance` (Rust, C++)                    | `number` \| `null`                                   |          | Min Fork Distance [range 0..1000].                                                                                      |
| `expertSettingsTerminationThreshold` (TypeScript, WebAssembly, Java, Python) · `ExpertSettingsTerminationThreshold` (C#, Go) · `expert_settings_termination_threshold` (Rust, C++)      | `number` \| `null`                                   |          | Termination Threshold [range 0..100].                                                                                   |
| `forking` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Forking` (C#, Go)                                                                                                       | `number` \| `null`                                   |          | Forking [range 0..100].                                                                                                 |
| `glowSettingsGlowColor` (TypeScript, WebAssembly, Java, Python) · `GlowSettingsGlowColor` (C#, Go) · `glow_settings_glow_color` (Rust, C++)                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Glow Color.                                                                                                             |
| `glowSettingsGlowOpacity` (TypeScript, WebAssembly, Java, Python) · `GlowSettingsGlowOpacity` (C#, Go) · `glow_settings_glow_opacity` (Rust, C++)                                       | `number` \| `null`                                   |          | Glow Opacity [range 0..100].                                                                                            |
| `glowSettingsGlowRadius` (TypeScript, WebAssembly, Java, Python) · `GlowSettingsGlowRadius` (C#, Go) · `glow_settings_glow_radius` (Rust, C++)                                          | `number` \| `null`                                   |          | Glow Radius [range 0..1000].                                                                                            |
| `lightningType` (TypeScript, WebAssembly, Java, Python) · `LightningType` (C#, Go) · `lightning_type` (Rust, C++)                                                                       | `integer` \| `null`                                  |          | Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike). |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                                                                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Origin.                                                                                                                 |
| `turbulence` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Turbulence` (C#, Go)                                                                                                 | `number` \| `null`                                   |          | Turbulence [range 0..10].                                                                                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createAudioSpectrum {#createAudioSpectrum}

Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createAudioSpectrum(
    audioLayer,
    startPoint,
    endPoint,
    path,
    usePolarPath,
    startFrequency,
    endFrequency,
    frequencyBands,
    maximumHeight,
    audioDuration,
    audioOffset,
    thickness,
    softness,
    insideColor,
    outsideColor,
    blendOverlappingColors,
    hueInterpolation,
    dynamicHuePhase,
    colorSymmetry,
    displayOptions,
    sideOptions,
    durationAveraging,
    compositeOnOriginal
);
```

```ts [WebAssembly]
const result = GenerateEffects.createAudioSpectrum(options);
```

```csharp [C#]
var result = GenerateEffects.CreateAudioSpectrum(audioLayer, startPoint, endPoint, path, usePolarPath, startFrequency, endFrequency, frequencyBands, maximumHeight, audioDuration, audioOffset, thickness, softness, insideColor, outsideColor, blendOverlappingColors, hueInterpolation, dynamicHuePhase, colorSymmetry, displayOptions, sideOptions, durationAveraging, compositeOnOriginal);
```

```java [Java]
var result = GenerateEffects.createAudioSpectrum(audioLayer, startPoint, endPoint, path, usePolarPath, startFrequency, endFrequency, frequencyBands, maximumHeight, audioDuration, audioOffset, thickness, softness, insideColor, outsideColor, blendOverlappingColors, hueInterpolation, dynamicHuePhase, colorSymmetry, displayOptions, sideOptions, durationAveraging, compositeOnOriginal);
```

```python [Python]
result = GenerateEffects.create_audio_spectrum(audioLayer, startPoint, endPoint, path, usePolarPath, startFrequency, endFrequency, frequencyBands, maximumHeight, audioDuration, audioOffset, thickness, softness, insideColor, outsideColor, blendOverlappingColors, hueInterpolation, dynamicHuePhase, colorSymmetry, displayOptions, sideOptions, durationAveraging, compositeOnOriginal)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateAudioSpectrum(ctx, options.CreateAudioSpectrumOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_audio_spectrum(CreateAudioSpectrumOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_audio_spectrum(audio_layer, start_point, end_point, path, use_polar_path, start_frequency, end_frequency, frequency_bands, maximum_height, audio_duration, audio_offset, thickness, softness, inside_color, outside_color, blend_overlapping_colors, hue_interpolation, dynamic_hue_phase, color_symmetry, display_options, side_options, duration_averaging, composite_on_original);
```

:::

**Parameters** (the fields of `CreateAudioSpectrumOptions`)

| Name                                                                                                                                          | Type                                                 | Required | Description                                                    |
| --------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `audioDuration` (TypeScript, WebAssembly, Java, Python) · `AudioDuration` (C#, Go) · `audio_duration` (Rust, C++)                             | `number` \| `null`                                   |          | Audio Duration (milliseconds) [range 1..30000].                |
| `audioLayer` (TypeScript, WebAssembly, Java, Python) · `AudioLayer` (C#, Go) · `audio_layer` (Rust, C++)                                      | `integer` \| `null`                                  |          | Audio Layer.                                                   |
| `audioOffset` (TypeScript, WebAssembly, Java, Python) · `AudioOffset` (C#, Go) · `audio_offset` (Rust, C++)                                   | `number` \| `null`                                   |          | Audio Offset (milliseconds) [range -30000..30000].             |
| `blendOverlappingColors` (TypeScript, WebAssembly, Java, Python) · `BlendOverlappingColors` (C#, Go) · `blend_overlapping_colors` (Rust, C++) | `boolean` \| `null`                                  |          | Blend Overlapping Colors.                                      |
| `colorSymmetry` (TypeScript, WebAssembly, Java, Python) · `ColorSymmetry` (C#, Go) · `color_symmetry` (Rust, C++)                             | `boolean` \| `null`                                  |          | Color Symmetry.                                                |
| `compositeOnOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOnOriginal` (C#, Go) · `composite_on_original` (Rust, C++)          | `boolean` \| `null`                                  |          | Composite On Original.                                         |
| `displayOptions` (TypeScript, WebAssembly, Java, Python) · `DisplayOptions` (C#, Go) · `display_options` (Rust, C++)                          | `integer` \| `null`                                  |          | Display Options (0: Digital, 1: Analog lines, 2: Analog dots). |
| `durationAveraging` (TypeScript, WebAssembly, Java, Python) · `DurationAveraging` (C#, Go) · `duration_averaging` (Rust, C++)                 | `boolean` \| `null`                                  |          | Duration Averaging.                                            |
| `dynamicHuePhase` (TypeScript, WebAssembly, Java, Python) · `DynamicHuePhase` (C#, Go) · `dynamic_hue_phase` (Rust, C++)                      | `boolean` \| `null`                                  |          | Dynamic Hue Phase.                                             |
| `endFrequency` (TypeScript, WebAssembly, Java, Python) · `EndFrequency` (C#, Go) · `end_frequency` (Rust, C++)                                | `number` \| `null`                                   |          | End Frequency [range 1..20000].                                |
| `endPoint` (TypeScript, WebAssembly, Java, Python) · `EndPoint` (C#, Go) · `end_point` (Rust, C++)                                            | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | End Point.                                                     |
| `frequencyBands` (TypeScript, WebAssembly, Java, Python) · `FrequencyBands` (C#, Go) · `frequency_bands` (Rust, C++)                          | `number` \| `null`                                   |          | Frequency bands [range 1..4096].                               |
| `hueInterpolation` (TypeScript, WebAssembly, Java, Python) · `HueInterpolation` (C#, Go) · `hue_interpolation` (Rust, C++)                    | `number` \| `null`                                   |          | Hue Interpolation.                                             |
| `insideColor` (TypeScript, WebAssembly, Java, Python) · `InsideColor` (C#, Go) · `inside_color` (Rust, C++)                                   | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Inside Color.                                                  |
| `maximumHeight` (TypeScript, WebAssembly, Java, Python) · `MaximumHeight` (C#, Go) · `maximum_height` (Rust, C++)                             | `number` \| `null`                                   |          | Maximum Height [range 0..10000].                               |
| `outsideColor` (TypeScript, WebAssembly, Java, Python) · `OutsideColor` (C#, Go) · `outside_color` (Rust, C++)                                | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Outside Color.                                                 |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                                                   | `number` \| `null`                                   |          | Path.                                                          |
| `sideOptions` (TypeScript, WebAssembly, Java, Python) · `SideOptions` (C#, Go) · `side_options` (Rust, C++)                                   | `integer` \| `null`                                  |          | Side Options (0: Side A, 1: Side B, 2: Side A & B).            |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                                           | `number` \| `null`                                   |          | Softness [range 0..100].                                       |
| `startFrequency` (TypeScript, WebAssembly, Java, Python) · `StartFrequency` (C#, Go) · `start_frequency` (Rust, C++)                          | `number` \| `null`                                   |          | Start Frequency [range 1..20000].                              |
| `startPoint` (TypeScript, WebAssembly, Java, Python) · `StartPoint` (C#, Go) · `start_point` (Rust, C++)                                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Start Point.                                                   |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                         | `number` \| `null`                                   |          | Thickness [range 0..1000].                                     |
| `usePolarPath` (TypeScript, WebAssembly, Java, Python) · `UsePolarPath` (C#, Go) · `use_polar_path` (Rust, C++)                               | `boolean` \| `null`                                  |          | Use Polar Path.                                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createAudioWaveform {#createAudioWaveform}

Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createAudioWaveform(
    audioLayer,
    startPoint,
    endPoint,
    path,
    usePolarPath,
    displayedSamples,
    maximumHeight,
    audioDuration,
    audioOffset,
    thickness,
    softness,
    randomSeed,
    insideColor,
    outsideColor,
    waveformOptions,
    displayOptions,
    compositeOnOriginal
);
```

```ts [WebAssembly]
const result = GenerateEffects.createAudioWaveform(options);
```

```csharp [C#]
var result = GenerateEffects.CreateAudioWaveform(audioLayer, startPoint, endPoint, path, usePolarPath, displayedSamples, maximumHeight, audioDuration, audioOffset, thickness, softness, randomSeed, insideColor, outsideColor, waveformOptions, displayOptions, compositeOnOriginal);
```

```java [Java]
var result = GenerateEffects.createAudioWaveform(audioLayer, startPoint, endPoint, path, usePolarPath, displayedSamples, maximumHeight, audioDuration, audioOffset, thickness, softness, randomSeed, insideColor, outsideColor, waveformOptions, displayOptions, compositeOnOriginal);
```

```python [Python]
result = GenerateEffects.create_audio_waveform(audioLayer, startPoint, endPoint, path, usePolarPath, displayedSamples, maximumHeight, audioDuration, audioOffset, thickness, softness, randomSeed, insideColor, outsideColor, waveformOptions, displayOptions, compositeOnOriginal)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateAudioWaveform(ctx, options.CreateAudioWaveformOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_audio_waveform(CreateAudioWaveformOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_audio_waveform(audio_layer, start_point, end_point, path, use_polar_path, displayed_samples, maximum_height, audio_duration, audio_offset, thickness, softness, random_seed, inside_color, outside_color, waveform_options, display_options, composite_on_original);
```

:::

**Parameters** (the fields of `CreateAudioWaveformOptions`)

| Name                                                                                                                                 | Type                                                 | Required | Description                                                    |
| ------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `audioDuration` (TypeScript, WebAssembly, Java, Python) · `AudioDuration` (C#, Go) · `audio_duration` (Rust, C++)                    | `number` \| `null`                                   |          | Audio Duration (milliseconds) [range 1..30000].                |
| `audioLayer` (TypeScript, WebAssembly, Java, Python) · `AudioLayer` (C#, Go) · `audio_layer` (Rust, C++)                             | `integer` \| `null`                                  |          | Audio Layer.                                                   |
| `audioOffset` (TypeScript, WebAssembly, Java, Python) · `AudioOffset` (C#, Go) · `audio_offset` (Rust, C++)                          | `number` \| `null`                                   |          | Audio Offset (milliseconds) [range -30000..30000].             |
| `compositeOnOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOnOriginal` (C#, Go) · `composite_on_original` (Rust, C++) | `boolean` \| `null`                                  |          | Composite On Original.                                         |
| `displayOptions` (TypeScript, WebAssembly, Java, Python) · `DisplayOptions` (C#, Go) · `display_options` (Rust, C++)                 | `integer` \| `null`                                  |          | Display Options (0: Digital, 1: Analog lines, 2: Analog dots). |
| `displayedSamples` (TypeScript, WebAssembly, Java, Python) · `DisplayedSamples` (C#, Go) · `displayed_samples` (Rust, C++)           | `number` \| `null`                                   |          | Displayed Samples [range 2..4096].                             |
| `endPoint` (TypeScript, WebAssembly, Java, Python) · `EndPoint` (C#, Go) · `end_point` (Rust, C++)                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | End Point.                                                     |
| `insideColor` (TypeScript, WebAssembly, Java, Python) · `InsideColor` (C#, Go) · `inside_color` (Rust, C++)                          | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Inside Color.                                                  |
| `maximumHeight` (TypeScript, WebAssembly, Java, Python) · `MaximumHeight` (C#, Go) · `maximum_height` (Rust, C++)                    | `number` \| `null`                                   |          | Maximum Height [range 0..10000].                               |
| `outsideColor` (TypeScript, WebAssembly, Java, Python) · `OutsideColor` (C#, Go) · `outside_color` (Rust, C++)                       | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Outside Color.                                                 |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                                          | `number` \| `null`                                   |          | Path.                                                          |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                             | `number` \| `null`                                   |          | Random Seed (Analog) [range 1..10000].                         |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                                  | `number` \| `null`                                   |          | Softness [range 0..100].                                       |
| `startPoint` (TypeScript, WebAssembly, Java, Python) · `StartPoint` (C#, Go) · `start_point` (Rust, C++)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Start Point.                                                   |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                | `number` \| `null`                                   |          | Thickness [range 0..1000].                                     |
| `usePolarPath` (TypeScript, WebAssembly, Java, Python) · `UsePolarPath` (C#, Go) · `use_polar_path` (Rust, C++)                      | `boolean` \| `null`                                  |          | Use Polar Path.                                                |
| `waveformOptions` (TypeScript, WebAssembly, Java, Python) · `WaveformOptions` (C#, Go) · `waveform_options` (Rust, C++)              | `integer` \| `null`                                  |          | Waveform Options (0: Mono, 1: Left, 2: Right).                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBeam {#createBeam}

Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createBeam(
    startPoint,
    endPoint,
    length,
    time,
    startThickness,
    endThickness,
    softness,
    insideColor,
    outsideColor,
    perspective3d,
    compositeOnOriginal
);
```

```ts [WebAssembly]
const result = GenerateEffects.createBeam(options);
```

```csharp [C#]
var result = GenerateEffects.CreateBeam(startPoint, endPoint, length, time, startThickness, endThickness, softness, insideColor, outsideColor, perspective3d, compositeOnOriginal);
```

```java [Java]
var result = GenerateEffects.createBeam(startPoint, endPoint, length, time, startThickness, endThickness, softness, insideColor, outsideColor, perspective3d, compositeOnOriginal);
```

```python [Python]
result = GenerateEffects.create_beam(startPoint, endPoint, length, time, startThickness, endThickness, softness, insideColor, outsideColor, perspective3d, compositeOnOriginal)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateBeam(ctx, options.CreateBeamOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_beam(CreateBeamOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_beam(start_point, end_point, length, time, start_thickness, end_thickness, softness, inside_color, outside_color, perspective3d, composite_on_original);
```

:::

**Parameters** (the fields of `CreateBeamOptions`)

| Name                                                                                                                                 | Type                                                 | Required | Description                         |
| ------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ----------------------------------- |
| `compositeOnOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOnOriginal` (C#, Go) · `composite_on_original` (Rust, C++) | `boolean` \| `null`                                  |          | Composite On Original.              |
| `endPoint` (TypeScript, WebAssembly, Java, Python) · `EndPoint` (C#, Go) · `end_point` (Rust, C++)                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Ending Point.                       |
| `endThickness` (TypeScript, WebAssembly, Java, Python) · `EndThickness` (C#, Go) · `end_thickness` (Rust, C++)                       | `number` \| `null`                                   |          | Ending Thickness [range 0..4000].   |
| `insideColor` (TypeScript, WebAssembly, Java, Python) · `InsideColor` (C#, Go) · `inside_color` (Rust, C++)                          | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Inside Color.                       |
| `length` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Length` (C#, Go)                                                      | `number` \| `null`                                   |          | Length [range 0..100].              |
| `outsideColor` (TypeScript, WebAssembly, Java, Python) · `OutsideColor` (C#, Go) · `outside_color` (Rust, C++)                       | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Outside Color.                      |
| `perspective3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Perspective3d` (C#, Go)                                        | `boolean` \| `null`                                  |          | 3D Perspective.                     |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                                  | `number` \| `null`                                   |          | Softness [range 0..100].            |
| `startPoint` (TypeScript, WebAssembly, Java, Python) · `StartPoint` (C#, Go) · `start_point` (Rust, C++)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Starting Point.                     |
| `startThickness` (TypeScript, WebAssembly, Java, Python) · `StartThickness` (C#, Go) · `start_thickness` (Rust, C++)                 | `number` \| `null`                                   |          | Starting Thickness [range 0..4000]. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                          | `number` \| `null`                                   |          | Time [range 0..100].                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCellPattern {#createCellPattern}

Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createCellPattern(
    cellPattern,
    invert,
    contrast,
    overflow,
    disperse,
    size,
    offset,
    tilingOptionsEnableTiling,
    tilingOptionsCellsHorizontal,
    tilingOptionsCellsVertical,
    evolution,
    evolutionOptionsCycleEvolution,
    evolutionOptionsCycle,
    evolutionOptionsRandomSeed
);
```

```ts [WebAssembly]
const result = GenerateEffects.createCellPattern(options);
```

```csharp [C#]
var result = GenerateEffects.CreateCellPattern(cellPattern, invert, contrast, overflow, disperse, size, offset, tilingOptionsEnableTiling, tilingOptionsCellsHorizontal, tilingOptionsCellsVertical, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed);
```

```java [Java]
var result = GenerateEffects.createCellPattern(cellPattern, invert, contrast, overflow, disperse, size, offset, tilingOptionsEnableTiling, tilingOptionsCellsHorizontal, tilingOptionsCellsVertical, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed);
```

```python [Python]
result = GenerateEffects.create_cell_pattern(cellPattern, invert, contrast, overflow, disperse, size, offset, tilingOptionsEnableTiling, tilingOptionsCellsHorizontal, tilingOptionsCellsVertical, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateCellPattern(ctx, options.CreateCellPatternOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_cell_pattern(CreateCellPatternOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_cell_pattern(cell_pattern, invert, contrast, overflow, disperse, size, offset, tiling_options_enable_tiling, tiling_options_cells_horizontal, tiling_options_cells_vertical, evolution, evolution_options_cycle_evolution, evolution_options_cycle, evolution_options_random_seed);
```

:::

**Parameters** (the fields of `CreateCellPatternOptions`)

| Name                                                                                                                                                                   | Type                                                 | Required | Description                                                                                                                                                                                               |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cellPattern` (TypeScript, WebAssembly, Java, Python) · `CellPattern` (C#, Go) · `cell_pattern` (Rust, C++)                                                            | `integer` \| `null`                                  |          | Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular). |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                                                                                    | `number` \| `null`                                   |          | Contrast [range 0..10000].                                                                                                                                                                                |
| `disperse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Disperse` (C#, Go)                                                                                    | `number` \| `null`                                   |          | Disperse [range 0..1.5].                                                                                                                                                                                  |
| `evolution` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Evolution` (C#, Go)                                                                                  | `number` \| `null`                                   |          | Evolution.                                                                                                                                                                                                |
| `evolutionOptionsCycle` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycle` (C#, Go) · `evolution_options_cycle` (Rust, C++)                             | `number` \| `null`                                   |          | Cycle (in Revolutions) [range 1..1000].                                                                                                                                                                   |
| `evolutionOptionsCycleEvolution` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycleEvolution` (C#, Go) · `evolution_options_cycle_evolution` (Rust, C++) | `boolean` \| `null`                                  |          | Cycle Evolution.                                                                                                                                                                                          |
| `evolutionOptionsRandomSeed` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsRandomSeed` (C#, Go) · `evolution_options_random_seed` (Rust, C++)             | `number` \| `null`                                   |          | Random Seed [range 0..100000].                                                                                                                                                                            |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                                                                        | `boolean` \| `null`                                  |          | Invert.                                                                                                                                                                                                   |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)                                                                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset.                                                                                                                                                                                                   |
| `overflow` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Overflow` (C#, Go)                                                                                    | `integer` \| `null`                                  |          | Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).                                                                                                                                                          |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                                                                            | `number` \| `null`                                   |          | Size [range 2..4000].                                                                                                                                                                                     |
| `tilingOptionsCellsHorizontal` (TypeScript, WebAssembly, Java, Python) · `TilingOptionsCellsHorizontal` (C#, Go) · `tiling_options_cells_horizontal` (Rust, C++)       | `number` \| `null`                                   |          | Cells Horizontal [range 1..1000].                                                                                                                                                                         |
| `tilingOptionsCellsVertical` (TypeScript, WebAssembly, Java, Python) · `TilingOptionsCellsVertical` (C#, Go) · `tiling_options_cells_vertical` (Rust, C++)             | `number` \| `null`                                   |          | Cells Vertical [range 1..1000].                                                                                                                                                                           |
| `tilingOptionsEnableTiling` (TypeScript, WebAssembly, Java, Python) · `TilingOptionsEnableTiling` (C#, Go) · `tiling_options_enable_tiling` (Rust, C++)                | `boolean` \| `null`                                  |          | Enable Tiling.                                                                                                                                                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCheckerboard {#createCheckerboard}

Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createCheckerboard(
    anchor,
    sizeFrom,
    corner,
    width,
    height,
    featherFeatherWidth,
    featherFeatherHeight,
    color,
    opacity,
    blendingMode
);
```

```ts [WebAssembly]
const result = GenerateEffects.createCheckerboard(options);
```

```csharp [C#]
var result = GenerateEffects.CreateCheckerboard(anchor, sizeFrom, corner, width, height, featherFeatherWidth, featherFeatherHeight, color, opacity, blendingMode);
```

```java [Java]
var result = GenerateEffects.createCheckerboard(anchor, sizeFrom, corner, width, height, featherFeatherWidth, featherFeatherHeight, color, opacity, blendingMode);
```

```python [Python]
result = GenerateEffects.create_checkerboard(anchor, sizeFrom, corner, width, height, featherFeatherWidth, featherFeatherHeight, color, opacity, blendingMode)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateCheckerboard(ctx, options.CreateCheckerboardOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_checkerboard(CreateCheckerboardOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_checkerboard(anchor, size_from, corner, width, height, feather_feather_width, feather_feather_height, color, opacity, blending_mode);
```

:::

**Parameters** (the fields of `CreateCheckerboardOptions`)

| Name                                                                                                                                    | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                       |
| --------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Anchor.                                                                                                                                                                                                                                                                                           |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                          | `integer` \| `null`                                  |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha). |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                           | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                                                                                                                                                                                                                                            |
| `corner` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Corner` (C#, Go)                                                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Corner.                                                                                                                                                                                                                                                                                           |
| `featherFeatherHeight` (TypeScript, WebAssembly, Java, Python) · `FeatherFeatherHeight` (C#, Go) · `feather_feather_height` (Rust, C++) | `number` \| `null`                                   |          | Height [range 0..1000].                                                                                                                                                                                                                                                                           |
| `featherFeatherWidth` (TypeScript, WebAssembly, Java, Python) · `FeatherFeatherWidth` (C#, Go) · `feather_feather_width` (Rust, C++)    | `number` \| `null`                                   |          | Width [range 0..1000].                                                                                                                                                                                                                                                                            |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                                         | `number` \| `null`                                   |          | Height [range 1..4000].                                                                                                                                                                                                                                                                           |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                       | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                                                                                                                                                                                                           |
| `sizeFrom` (TypeScript, WebAssembly, Java, Python) · `SizeFrom` (C#, Go) · `size_from` (Rust, C++)                                      | `integer` \| `null`                                  |          | Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).                                                                                                                                                                                                                          |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                           | `number` \| `null`                                   |          | Width [range 1..4000].                                                                                                                                                                                                                                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCircle {#createCircle}

Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createCircle(
    center,
    radius,
    edge,
    edgeRadius,
    thickness,
    featherFeather,
    featherFeatherInner,
    invert,
    color,
    opacity,
    blendingMode
);
```

```ts [WebAssembly]
const result = GenerateEffects.createCircle(options);
```

```csharp [C#]
var result = GenerateEffects.CreateCircle(center, radius, edge, edgeRadius, thickness, featherFeather, featherFeatherInner, invert, color, opacity, blendingMode);
```

```java [Java]
var result = GenerateEffects.createCircle(center, radius, edge, edgeRadius, thickness, featherFeather, featherFeatherInner, invert, color, opacity, blendingMode);
```

```python [Python]
result = GenerateEffects.create_circle(center, radius, edge, edgeRadius, thickness, featherFeather, featherFeatherInner, invert, color, opacity, blendingMode)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateCircle(ctx, options.CreateCircleOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_circle(CreateCircleOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_circle(center, radius, edge, edge_radius, thickness, feather_feather, feather_feather_inner, invert, color, opacity, blending_mode);
```

:::

**Parameters** (the fields of `CreateCircleOptions`)

| Name                                                                                                                                 | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                       |
| ------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                       | `integer` \| `null`                                  |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha). |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                                                                                                                                                                                                                                                                           |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                        | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                                                                                                                                                                                                                                            |
| `edge` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Edge` (C#, Go)                                                          | `integer` \| `null`                                  |          | Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness & Feather * Radius).                                                                                                                                                                                             |
| `edgeRadius` (TypeScript, WebAssembly, Java, Python) · `EdgeRadius` (C#, Go) · `edge_radius` (Rust, C++)                             | `number` \| `null`                                   |          | Edge Radius [range 0..4000].                                                                                                                                                                                                                                                                      |
| `featherFeather` (TypeScript, WebAssembly, Java, Python) · `FeatherFeather` (C#, Go) · `feather_feather` (Rust, C++)                 | `number` \| `null`                                   |          | Feather Outer Edge [range 0..1000].                                                                                                                                                                                                                                                               |
| `featherFeatherInner` (TypeScript, WebAssembly, Java, Python) · `FeatherFeatherInner` (C#, Go) · `feather_feather_inner` (Rust, C++) | `number` \| `null`                                   |          | Feather Inner Edge [range 0..1000].                                                                                                                                                                                                                                                               |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                                      | `boolean` \| `null`                                  |          | Invert Circle.                                                                                                                                                                                                                                                                                    |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                    | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                                                                                                                                                                                                           |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                                      | `number` \| `null`                                   |          | Radius [range 0..4000].                                                                                                                                                                                                                                                                           |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                | `number` \| `null`                                   |          | Thickness [range 0..4000].                                                                                                                                                                                                                                                                        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createEllipse {#createEllipse}

Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createEllipse(
    center,
    width,
    height,
    thickness,
    softness,
    insideColor,
    outsideColor,
    compositeOnOriginal
);
```

```ts [WebAssembly]
const result = GenerateEffects.createEllipse(options);
```

```csharp [C#]
var result = GenerateEffects.CreateEllipse(center, width, height, thickness, softness, insideColor, outsideColor, compositeOnOriginal);
```

```java [Java]
var result = GenerateEffects.createEllipse(center, width, height, thickness, softness, insideColor, outsideColor, compositeOnOriginal);
```

```python [Python]
result = GenerateEffects.create_ellipse(center, width, height, thickness, softness, insideColor, outsideColor, compositeOnOriginal)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateEllipse(ctx, options.CreateEllipseOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_ellipse(CreateEllipseOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_ellipse(center, width, height, thickness, softness, inside_color, outside_color, composite_on_original);
```

:::

**Parameters** (the fields of `CreateEllipseOptions`)

| Name                                                                                                                                 | Type                                                 | Required | Description                |
| ------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | -------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                    |
| `compositeOnOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeOnOriginal` (C#, Go) · `composite_on_original` (Rust, C++) | `boolean` \| `null`                                  |          | Composite On Original.     |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                                      | `number` \| `null`                                   |          | Height [range 0..30000].   |
| `insideColor` (TypeScript, WebAssembly, Java, Python) · `InsideColor` (C#, Go) · `inside_color` (Rust, C++)                          | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Inside Color.              |
| `outsideColor` (TypeScript, WebAssembly, Java, Python) · `OutsideColor` (C#, Go) · `outside_color` (Rust, C++)                       | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Outside Color.             |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                                  | `number` \| `null`                                   |          | Softness [range 0..100].   |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                | `number` \| `null`                                   |          | Thickness [range 0..3000]. |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                        | `number` \| `null`                                   |          | Width [range 0..30000].    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createEyedropperFill {#createEyedropperFill}

Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createEyedropperFill(
    samplePoint,
    sampleRadius,
    averagePixelColors,
    maintainOriginalAlpha,
    blendWithOriginal
);
```

```ts [WebAssembly]
const result = GenerateEffects.createEyedropperFill(options);
```

```csharp [C#]
var result = GenerateEffects.CreateEyedropperFill(samplePoint, sampleRadius, averagePixelColors, maintainOriginalAlpha, blendWithOriginal);
```

```java [Java]
var result = GenerateEffects.createEyedropperFill(samplePoint, sampleRadius, averagePixelColors, maintainOriginalAlpha, blendWithOriginal);
```

```python [Python]
result = GenerateEffects.create_eyedropper_fill(samplePoint, sampleRadius, averagePixelColors, maintainOriginalAlpha, blendWithOriginal)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateEyedropperFill(ctx, options.CreateEyedropperFillOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_eyedropper_fill(CreateEyedropperFillOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_eyedropper_fill(sample_point, sample_radius, average_pixel_colors, maintain_original_alpha, blend_with_original);
```

:::

**Parameters** (the fields of `CreateEyedropperFillOptions`)

| Name                                                                                                                                       | Type                                                 | Required | Description                                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------------------- |
| `averagePixelColors` (TypeScript, WebAssembly, Java, Python) · `AveragePixelColors` (C#, Go) · `average_pixel_colors` (Rust, C++)          | `integer` \| `null`                                  |          | Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha). |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++)             | `number` \| `null`                                   |          | Blend With Original [range 0..100].                                                     |
| `maintainOriginalAlpha` (TypeScript, WebAssembly, Java, Python) · `MaintainOriginalAlpha` (C#, Go) · `maintain_original_alpha` (Rust, C++) | `boolean` \| `null`                                  |          | Maintain Original Alpha.                                                                |
| `samplePoint` (TypeScript, WebAssembly, Java, Python) · `SamplePoint` (C#, Go) · `sample_point` (Rust, C++)                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Sample Point.                                                                           |
| `sampleRadius` (TypeScript, WebAssembly, Java, Python) · `SampleRadius` (C#, Go) · `sample_radius` (Rust, C++)                             | `number` \| `null`                                   |          | Sample Radius [range 0..1000].                                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFill {#createFill}

Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createFill(
    fillMask,
    allMasks,
    color,
    invert,
    horizontalFeather,
    verticalFeather,
    opacity
);
```

```ts [WebAssembly]
const result = GenerateEffects.createFill(options);
```

```csharp [C#]
var result = GenerateEffects.CreateFill(fillMask, allMasks, color, invert, horizontalFeather, verticalFeather, opacity);
```

```java [Java]
var result = GenerateEffects.createFill(fillMask, allMasks, color, invert, horizontalFeather, verticalFeather, opacity);
```

```python [Python]
result = GenerateEffects.create_fill(fillMask, allMasks, color, invert, horizontalFeather, verticalFeather, opacity)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateFill(ctx, options.CreateFillOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_fill(CreateFillOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_fill(fill_mask, all_masks, color, invert, horizontal_feather, vertical_feather, opacity);
```

:::

**Parameters** (the fields of `CreateFillOptions`)

| Name                                                                                                                          | Type                                               | Required | Description                         |
| ----------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------------- |
| `allMasks` (TypeScript, WebAssembly, Java, Python) · `AllMasks` (C#, Go) · `all_masks` (Rust, C++)                            | `boolean` \| `null`                                |          | All Masks.                          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                 | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color.                              |
| `fillMask` (TypeScript, WebAssembly, Java, Python) · `FillMask` (C#, Go) · `fill_mask` (Rust, C++)                            | `number` \| `null`                                 |          | Fill Mask.                          |
| `horizontalFeather` (TypeScript, WebAssembly, Java, Python) · `HorizontalFeather` (C#, Go) · `horizontal_feather` (Rust, C++) | `number` \| `null`                                 |          | Horizontal Feather [range 0..5000]. |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                               | `boolean` \| `null`                                |          | Invert.                             |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                             | `number` \| `null`                                 |          | Opacity [range 0..100].             |
| `verticalFeather` (TypeScript, WebAssembly, Java, Python) · `VerticalFeather` (C#, Go) · `vertical_feather` (Rust, C++)       | `number` \| `null`                                 |          | Vertical Feather [range 0..5000].   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFractal {#createFractal}

Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createFractal(
    setChoice,
    equation,
    mandelbrotMandelbrotX,
    mandelbrotMandelbrotY,
    mandelbrotMandelbrotMagnification,
    mandelbrotMandelbrotEscapeLimit,
    juliaJuliaX,
    juliaJuliaY,
    juliaJuliaMagnification,
    juliaJuliaEscapeLimit,
    postInversionOffsetPostInversionX,
    postInversionOffsetPostInversionY,
    fractalColorOverlay,
    fractalColorTransparency,
    fractalColorPalette,
    fractalColorHue,
    fractalColorCycleSteps,
    fractalColorCycleOffset,
    fractalColorEdgeHighlight,
    highQualitySettingsSamplingMethod,
    highQualitySettingsSamplingFactor
);
```

```ts [WebAssembly]
const result = GenerateEffects.createFractal(options);
```

```csharp [C#]
var result = GenerateEffects.CreateFractal(setChoice, equation, mandelbrotMandelbrotX, mandelbrotMandelbrotY, mandelbrotMandelbrotMagnification, mandelbrotMandelbrotEscapeLimit, juliaJuliaX, juliaJuliaY, juliaJuliaMagnification, juliaJuliaEscapeLimit, postInversionOffsetPostInversionX, postInversionOffsetPostInversionY, fractalColorOverlay, fractalColorTransparency, fractalColorPalette, fractalColorHue, fractalColorCycleSteps, fractalColorCycleOffset, fractalColorEdgeHighlight, highQualitySettingsSamplingMethod, highQualitySettingsSamplingFactor);
```

```java [Java]
var result = GenerateEffects.createFractal(setChoice, equation, mandelbrotMandelbrotX, mandelbrotMandelbrotY, mandelbrotMandelbrotMagnification, mandelbrotMandelbrotEscapeLimit, juliaJuliaX, juliaJuliaY, juliaJuliaMagnification, juliaJuliaEscapeLimit, postInversionOffsetPostInversionX, postInversionOffsetPostInversionY, fractalColorOverlay, fractalColorTransparency, fractalColorPalette, fractalColorHue, fractalColorCycleSteps, fractalColorCycleOffset, fractalColorEdgeHighlight, highQualitySettingsSamplingMethod, highQualitySettingsSamplingFactor);
```

```python [Python]
result = GenerateEffects.create_fractal(setChoice, equation, mandelbrotMandelbrotX, mandelbrotMandelbrotY, mandelbrotMandelbrotMagnification, mandelbrotMandelbrotEscapeLimit, juliaJuliaX, juliaJuliaY, juliaJuliaMagnification, juliaJuliaEscapeLimit, postInversionOffsetPostInversionX, postInversionOffsetPostInversionY, fractalColorOverlay, fractalColorTransparency, fractalColorPalette, fractalColorHue, fractalColorCycleSteps, fractalColorCycleOffset, fractalColorEdgeHighlight, highQualitySettingsSamplingMethod, highQualitySettingsSamplingFactor)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateFractal(ctx, options.CreateFractalOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_fractal(CreateFractalOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_fractal(set_choice, equation, mandelbrot_mandelbrot_x, mandelbrot_mandelbrot_y, mandelbrot_mandelbrot_magnification, mandelbrot_mandelbrot_escape_limit, julia_julia_x, julia_julia_y, julia_julia_magnification, julia_julia_escape_limit, post_inversion_offset_post_inversion_x, post_inversion_offset_post_inversion_y, fractal_color_overlay, fractal_color_transparency, fractal_color_palette, fractal_color_hue, fractal_color_cycle_steps, fractal_color_cycle_offset, fractal_color_edge_highlight, high_quality_settings_sampling_method, high_quality_settings_sampling_factor);
```

:::

**Parameters** (the fields of `CreateFractalOptions`)

| Name                                                                                                                                                                              | Type                | Required | Description                                                                                                                                |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `equation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Equation` (C#, Go)                                                                                               | `integer` \| `null` |          | Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).                                                                                 |
| `fractalColorCycleOffset` (TypeScript, WebAssembly, Java, Python) · `FractalColorCycleOffset` (C#, Go) · `fractal_color_cycle_offset` (Rust, C++)                                 | `number` \| `null`  |          | Cycle Offset.                                                                                                                              |
| `fractalColorCycleSteps` (TypeScript, WebAssembly, Java, Python) · `FractalColorCycleSteps` (C#, Go) · `fractal_color_cycle_steps` (Rust, C++)                                    | `number` \| `null`  |          | Cycle Steps [range 1..1000].                                                                                                               |
| `fractalColorEdgeHighlight` (TypeScript, WebAssembly, Java, Python) · `FractalColorEdgeHighlight` (C#, Go) · `fractal_color_edge_highlight` (Rust, C++)                           | `boolean` \| `null` |          | Edge Highlight.                                                                                                                            |
| `fractalColorHue` (TypeScript, WebAssembly, Java, Python) · `FractalColorHue` (C#, Go) · `fractal_color_hue` (Rust, C++)                                                          | `number` \| `null`  |          | Hue.                                                                                                                                       |
| `fractalColorOverlay` (TypeScript, WebAssembly, Java, Python) · `FractalColorOverlay` (C#, Go) · `fractal_color_overlay` (Rust, C++)                                              | `boolean` \| `null` |          | Overlay.                                                                                                                                   |
| `fractalColorPalette` (TypeScript, WebAssembly, Java, Python) · `FractalColorPalette` (C#, Go) · `fractal_color_palette` (Rust, C++)                                              | `integer` \| `null` |          | Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).                                                         |
| `fractalColorTransparency` (TypeScript, WebAssembly, Java, Python) · `FractalColorTransparency` (C#, Go) · `fractal_color_transparency` (Rust, C++)                               | `boolean` \| `null` |          | Transparency.                                                                                                                              |
| `highQualitySettingsSamplingFactor` (TypeScript, WebAssembly, Java, Python) · `HighQualitySettingsSamplingFactor` (C#, Go) · `high_quality_settings_sampling_factor` (Rust, C++)  | `number` \| `null`  |          | Oversample Factor [range 1..9].                                                                                                            |
| `highQualitySettingsSamplingMethod` (TypeScript, WebAssembly, Java, Python) · `HighQualitySettingsSamplingMethod` (C#, Go) · `high_quality_settings_sampling_method` (Rust, C++)  | `integer` \| `null` |          | Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).                                                  |
| `juliaJuliaEscapeLimit` (TypeScript, WebAssembly, Java, Python) · `JuliaJuliaEscapeLimit` (C#, Go) · `julia_julia_escape_limit` (Rust, C++)                                       | `number` \| `null`  |          | Escape Limit [range 1..1000].                                                                                                              |
| `juliaJuliaMagnification` (TypeScript, WebAssembly, Java, Python) · `JuliaJuliaMagnification` (C#, Go) · `julia_julia_magnification` (Rust, C++)                                  | `number` \| `null`  |          | Magnification [range -5..30].                                                                                                              |
| `juliaJuliaX` (TypeScript, WebAssembly, Java, Python) · `JuliaJuliaX` (C#, Go) · `julia_julia_x` (Rust, C++)                                                                      | `number` \| `null`  |          | X (Real) [range -2..2].                                                                                                                    |
| `juliaJuliaY` (TypeScript, WebAssembly, Java, Python) · `JuliaJuliaY` (C#, Go) · `julia_julia_y` (Rust, C++)                                                                      | `number` \| `null`  |          | Y (Imaginary) [range -2..2].                                                                                                               |
| `mandelbrotMandelbrotEscapeLimit` (TypeScript, WebAssembly, Java, Python) · `MandelbrotMandelbrotEscapeLimit` (C#, Go) · `mandelbrot_mandelbrot_escape_limit` (Rust, C++)         | `number` \| `null`  |          | Escape Limit [range 1..1000].                                                                                                              |
| `mandelbrotMandelbrotMagnification` (TypeScript, WebAssembly, Java, Python) · `MandelbrotMandelbrotMagnification` (C#, Go) · `mandelbrot_mandelbrot_magnification` (Rust, C++)    | `number` \| `null`  |          | Magnification [range -5..30].                                                                                                              |
| `mandelbrotMandelbrotX` (TypeScript, WebAssembly, Java, Python) · `MandelbrotMandelbrotX` (C#, Go) · `mandelbrot_mandelbrot_x` (Rust, C++)                                        | `number` \| `null`  |          | X (Real) [range -2..2].                                                                                                                    |
| `mandelbrotMandelbrotY` (TypeScript, WebAssembly, Java, Python) · `MandelbrotMandelbrotY` (C#, Go) · `mandelbrot_mandelbrot_y` (Rust, C++)                                        | `number` \| `null`  |          | Y (Imaginary) [range -2..2].                                                                                                               |
| `postInversionOffsetPostInversionX` (TypeScript, WebAssembly, Java, Python) · `PostInversionOffsetPostInversionX` (C#, Go) · `post_inversion_offset_post_inversion_x` (Rust, C++) | `number` \| `null`  |          | X Offset [range -2..2].                                                                                                                    |
| `postInversionOffsetPostInversionY` (TypeScript, WebAssembly, Java, Python) · `PostInversionOffsetPostInversionY` (C#, Go) · `post_inversion_offset_post_inversion_y` (Rust, C++) | `number` \| `null`  |          | Y Offset [range -2..2].                                                                                                                    |
| `setChoice` (TypeScript, WebAssembly, Java, Python) · `SetChoice` (C#, Go) · `set_choice` (Rust, C++)                                                                             | `integer` \| `null` |          | Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGradientRamp {#createGradientRamp}

Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createGradientRamp(
    start,
    startColor,
    end,
    endColor,
    shape,
    scatter,
    blend
);
```

```ts [WebAssembly]
const result = GenerateEffects.createGradientRamp(options);
```

```csharp [C#]
var result = GenerateEffects.CreateGradientRamp(start, startColor, end, endColor, shape, scatter, blend);
```

```java [Java]
var result = GenerateEffects.createGradientRamp(start, startColor, end, endColor, shape, scatter, blend);
```

```python [Python]
result = GenerateEffects.create_gradient_ramp(start, startColor, end, endColor, shape, scatter, blend)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateGradientRamp(ctx, options.CreateGradientRampOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_gradient_ramp(CreateGradientRampOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_gradient_ramp(start, start_color, end, end_color, shape, scatter, blend);
```

:::

**Parameters** (the fields of `CreateGradientRampOptions`)

| Name                                                                                                     | Type                                                 | Required | Description                                  |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                            | `number` \| `null`                                   |          | Blend With Original [range 0..100].          |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | End of Ramp.                                 |
| `endColor` (TypeScript, WebAssembly, Java, Python) · `EndColor` (C#, Go) · `end_color` (Rust, C++)       | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | End Color.                                   |
| `scatter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scatter` (C#, Go)                        | `number` \| `null`                                   |          | Ramp Scatter [range 0..512].                 |
| `shape` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shape` (C#, Go)                            | `integer` \| `null`                                  |          | Ramp Shape (0: Linear Ramp, 1: Radial Ramp). |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                            | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Start of Ramp.                               |
| `startColor` (TypeScript, WebAssembly, Java, Python) · `StartColor` (C#, Go) · `start_color` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Start Color.                                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGrid {#createGrid}

Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createGrid(
    anchor,
    sizeFrom,
    corner,
    width,
    height,
    border,
    featherFeatherWidth,
    featherFeatherHeight,
    invertGrid,
    color,
    opacity,
    blendingMode
);
```

```ts [WebAssembly]
const result = GenerateEffects.createGrid(options);
```

```csharp [C#]
var result = GenerateEffects.CreateGrid(anchor, sizeFrom, corner, width, height, border, featherFeatherWidth, featherFeatherHeight, invertGrid, color, opacity, blendingMode);
```

```java [Java]
var result = GenerateEffects.createGrid(anchor, sizeFrom, corner, width, height, border, featherFeatherWidth, featherFeatherHeight, invertGrid, color, opacity, blendingMode);
```

```python [Python]
result = GenerateEffects.create_grid(anchor, sizeFrom, corner, width, height, border, featherFeatherWidth, featherFeatherHeight, invertGrid, color, opacity, blendingMode)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateGrid(ctx, options.CreateGridOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_grid(CreateGridOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_grid(anchor, size_from, corner, width, height, border, feather_feather_width, feather_feather_height, invert_grid, color, opacity, blending_mode);
```

:::

**Parameters** (the fields of `CreateGridOptions`)

| Name                                                                                                                                    | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                       |
| --------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Anchor.                                                                                                                                                                                                                                                                                           |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                          | `integer` \| `null`                                  |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha). |
| `border` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Border` (C#, Go)                                                         | `number` \| `null`                                   |          | Border [range 0..2000].                                                                                                                                                                                                                                                                           |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                           | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                                                                                                                                                                                                                                            |
| `corner` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Corner` (C#, Go)                                                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Corner.                                                                                                                                                                                                                                                                                           |
| `featherFeatherHeight` (TypeScript, WebAssembly, Java, Python) · `FeatherFeatherHeight` (C#, Go) · `feather_feather_height` (Rust, C++) | `number` \| `null`                                   |          | Height [range 0..1000].                                                                                                                                                                                                                                                                           |
| `featherFeatherWidth` (TypeScript, WebAssembly, Java, Python) · `FeatherFeatherWidth` (C#, Go) · `feather_feather_width` (Rust, C++)    | `number` \| `null`                                   |          | Width [range 0..1000].                                                                                                                                                                                                                                                                            |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                                         | `number` \| `null`                                   |          | Height [range 1..4000].                                                                                                                                                                                                                                                                           |
| `invertGrid` (TypeScript, WebAssembly, Java, Python) · `InvertGrid` (C#, Go) · `invert_grid` (Rust, C++)                                | `boolean` \| `null`                                  |          | Invert Grid.                                                                                                                                                                                                                                                                                      |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                       | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                                                                                                                                                                                                           |
| `sizeFrom` (TypeScript, WebAssembly, Java, Python) · `SizeFrom` (C#, Go) · `size_from` (Rust, C++)                                      | `integer` \| `null`                                  |          | Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).                                                                                                                                                                                                                          |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                           | `number` \| `null`                                   |          | Width [range 1..4000].                                                                                                                                                                                                                                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLensFlare {#createLensFlare}

Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createLensFlare(
    flareCenter,
    flareBrightness,
    lensType,
    blendWithOriginal,
    spikeRotation,
    spikeLength,
    flareColor,
    spikeColor
);
```

```ts [WebAssembly]
const result = GenerateEffects.createLensFlare(options);
```

```csharp [C#]
var result = GenerateEffects.CreateLensFlare(flareCenter, flareBrightness, lensType, blendWithOriginal, spikeRotation, spikeLength, flareColor, spikeColor);
```

```java [Java]
var result = GenerateEffects.createLensFlare(flareCenter, flareBrightness, lensType, blendWithOriginal, spikeRotation, spikeLength, flareColor, spikeColor);
```

```python [Python]
result = GenerateEffects.create_lens_flare(flareCenter, flareBrightness, lensType, blendWithOriginal, spikeRotation, spikeLength, flareColor, spikeColor)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateLensFlare(ctx, options.CreateLensFlareOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_lens_flare(CreateLensFlareOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_lens_flare(flare_center, flare_brightness, lens_type, blend_with_original, spike_rotation, spike_length, flare_color, spike_color);
```

:::

**Parameters** (the fields of `CreateLensFlareOptions`)

| Name                                                                                                                           | Type                                                 | Required | Description                                                  |
| ------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ------------------------------------------------------------ |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++) | `number` \| `null`                                   |          | Blend With Original [range 0..100].                          |
| `flareBrightness` (TypeScript, WebAssembly, Java, Python) · `FlareBrightness` (C#, Go) · `flare_brightness` (Rust, C++)        | `number` \| `null`                                   |          | Flare Brightness [range 0..300].                             |
| `flareCenter` (TypeScript, WebAssembly, Java, Python) · `FlareCenter` (C#, Go) · `flare_center` (Rust, C++)                    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Flare Center.                                                |
| `flareColor` (TypeScript, WebAssembly, Java, Python) · `FlareColor` (C#, Go) · `flare_color` (Rust, C++)                       | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Flare Color.                                                 |
| `lensType` (TypeScript, WebAssembly, Java, Python) · `LensType` (C#, Go) · `lens_type` (Rust, C++)                             | `integer` \| `null`                                  |          | Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime). |
| `spikeColor` (TypeScript, WebAssembly, Java, Python) · `SpikeColor` (C#, Go) · `spike_color` (Rust, C++)                       | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Spike Color.                                                 |
| `spikeLength` (TypeScript, WebAssembly, Java, Python) · `SpikeLength` (C#, Go) · `spike_length` (Rust, C++)                    | `number` \| `null`                                   |          | Spike Length [range 0..400].                                 |
| `spikeRotation` (TypeScript, WebAssembly, Java, Python) · `SpikeRotation` (C#, Go) · `spike_rotation` (Rust, C++)              | `number` \| `null`                                   |          | Spike Rotation.                                              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLightRays {#createLightRays}

Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createLightRays(
    intensity,
    center,
    radius,
    warpSoftness,
    shape,
    direction,
    colorFromSource,
    allowBrightening,
    color,
    transferMode
);
```

```ts [WebAssembly]
const result = GenerateEffects.createLightRays(options);
```

```csharp [C#]
var result = GenerateEffects.CreateLightRays(intensity, center, radius, warpSoftness, shape, direction, colorFromSource, allowBrightening, color, transferMode);
```

```java [Java]
var result = GenerateEffects.createLightRays(intensity, center, radius, warpSoftness, shape, direction, colorFromSource, allowBrightening, color, transferMode);
```

```python [Python]
result = GenerateEffects.create_light_rays(intensity, center, radius, warpSoftness, shape, direction, colorFromSource, allowBrightening, color, transferMode)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateLightRays(ctx, options.CreateLightRaysOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_light_rays(CreateLightRaysOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_light_rays(intensity, center, radius, warp_softness, shape, direction, color_from_source, allow_brightening, color, transfer_mode);
```

:::

**Parameters** (the fields of `CreateLightRaysOptions`)

| Name                                                                                                                       | Type                                                 | Required | Description                                             |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------- |
| `allowBrightening` (TypeScript, WebAssembly, Java, Python) · `AllowBrightening` (C#, Go) · `allow_brightening` (Rust, C++) | `boolean` \| `null`                                  |          | Allow Brightening.                                      |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                            | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                                 |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                              | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                  |
| `colorFromSource` (TypeScript, WebAssembly, Java, Python) · `ColorFromSource` (C#, Go) · `color_from_source` (Rust, C++)   | `boolean` \| `null`                                  |          | Color from Source.                                      |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                                      | `integer` \| `null`                                  |          | Direction (0: Away From Center, 1: Toward Center).      |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go)                                      | `number` \| `null`                                   |          | Intensity [range 0..600].                               |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                            | `number` \| `null`                                   |          | Radius [range 0..4000].                                 |
| `shape` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shape` (C#, Go)                                              | `integer` \| `null`                                  |          | Shape (0: Round, 1: Square).                            |
| `transferMode` (TypeScript, WebAssembly, Java, Python) · `TransferMode` (C#, Go) · `transfer_mode` (Rust, C++)             | `integer` \| `null`                                  |          | Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None). |
| `warpSoftness` (TypeScript, WebAssembly, Java, Python) · `WarpSoftness` (C#, Go) · `warp_softness` (Rust, C++)             | `number` \| `null`                                   |          | Warp Softness [range 0..400].                           |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLightSweep {#createLightSweep}

Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createLightSweep(
    center,
    direction,
    shape,
    width,
    sweepIntensity,
    edgeIntensity,
    edgeThickness,
    lightColor,
    lightReceptionMode
);
```

```ts [WebAssembly]
const result = GenerateEffects.createLightSweep(options);
```

```csharp [C#]
var result = GenerateEffects.CreateLightSweep(center, direction, shape, width, sweepIntensity, edgeIntensity, edgeThickness, lightColor, lightReceptionMode);
```

```java [Java]
var result = GenerateEffects.createLightSweep(center, direction, shape, width, sweepIntensity, edgeIntensity, edgeThickness, lightColor, lightReceptionMode);
```

```python [Python]
result = GenerateEffects.create_light_sweep(center, direction, shape, width, sweepIntensity, edgeIntensity, edgeThickness, lightColor, lightReceptionMode)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateLightSweep(ctx, options.CreateLightSweepOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_light_sweep(CreateLightSweepOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_light_sweep(center, direction, shape, width, sweep_intensity, edge_intensity, edge_thickness, light_color, light_reception_mode);
```

:::

**Parameters** (the fields of `CreateLightSweepOptions`)

| Name                                                                                                                              | Type                                                 | Required | Description                                        |
| --------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                            |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                                             | `number` \| `null`                                   |          | Direction.                                         |
| `edgeIntensity` (TypeScript, WebAssembly, Java, Python) · `EdgeIntensity` (C#, Go) · `edge_intensity` (Rust, C++)                 | `number` \| `null`                                   |          | Edge Intensity [range 0..500].                     |
| `edgeThickness` (TypeScript, WebAssembly, Java, Python) · `EdgeThickness` (C#, Go) · `edge_thickness` (Rust, C++)                 | `number` \| `null`                                   |          | Edge Thickness [range 0..100].                     |
| `lightColor` (TypeScript, WebAssembly, Java, Python) · `LightColor` (C#, Go) · `light_color` (Rust, C++)                          | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                       |
| `lightReceptionMode` (TypeScript, WebAssembly, Java, Python) · `LightReceptionMode` (C#, Go) · `light_reception_mode` (Rust, C++) | `integer` \| `null`                                  |          | Light Reception (0: Add, 1: Composite, 2: Cutout). |
| `shape` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shape` (C#, Go)                                                     | `integer` \| `null`                                  |          | Shape (0: Linear, 1: Smooth, 2: Sharp).            |
| `sweepIntensity` (TypeScript, WebAssembly, Java, Python) · `SweepIntensity` (C#, Go) · `sweep_intensity` (Rust, C++)              | `number` \| `null`                                   |          | Sweep Intensity [range 0..500].                    |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                     | `number` \| `null`                                   |          | Width [range 0..4000].                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPaintBeads {#createPaintBeads}

Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createPaintBeads(
    brushPosition,
    strokeWidth,
    density,
    timeSpan,
    reflection,
    strength,
    style,
    wobbleWidth,
    wobbleHeight,
    wobbleSpeed,
    lightUsing,
    lightLightIntensity,
    lightLightColor,
    lightLightType,
    lightLightHeight,
    lightLightPosition,
    lightLightDirection,
    shadingAmbient,
    shadingDiffuse,
    shadingSpecular,
    shadingRoughness,
    shadingMetal
);
```

```ts [WebAssembly]
const result = GenerateEffects.createPaintBeads(options);
```

```csharp [C#]
var result = GenerateEffects.CreatePaintBeads(brushPosition, strokeWidth, density, timeSpan, reflection, strength, style, wobbleWidth, wobbleHeight, wobbleSpeed, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal);
```

```java [Java]
var result = GenerateEffects.createPaintBeads(brushPosition, strokeWidth, density, timeSpan, reflection, strength, style, wobbleWidth, wobbleHeight, wobbleSpeed, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal);
```

```python [Python]
result = GenerateEffects.create_paint_beads(brushPosition, strokeWidth, density, timeSpan, reflection, strength, style, wobbleWidth, wobbleHeight, wobbleSpeed, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal)
```

```go [Go]
result, _, err := client.GenerateEffects.CreatePaintBeads(ctx, options.CreatePaintBeadsOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_paint_beads(CreatePaintBeadsOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_paint_beads(brush_position, stroke_width, density, time_span, reflection, strength, style, wobble_width, wobble_height, wobble_speed, light_using, light_light_intensity, light_light_color, light_light_type, light_light_height, light_light_position, light_light_direction, shading_ambient, shading_diffuse, shading_specular, shading_roughness, shading_metal);
```

:::

**Parameters** (the fields of `CreatePaintBeadsOptions`)

| Name                                                                                                                                 | Type                                                 | Required | Description                                    |
| ------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ---------------------------------------------- |
| `brushPosition` (TypeScript, WebAssembly, Java, Python) · `BrushPosition` (C#, Go) · `brush_position` (Rust, C++)                    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Brush Position.                                |
| `density` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Density` (C#, Go)                                                    | `number` \| `null`                                   |          | Density [range 0..32].                         |
| `lightLightColor` (TypeScript, WebAssembly, Java, Python) · `LightLightColor` (C#, Go) · `light_light_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                   |
| `lightLightDirection` (TypeScript, WebAssembly, Java, Python) · `LightLightDirection` (C#, Go) · `light_light_direction` (Rust, C++) | `number` \| `null`                                   |          | Light Direction.                               |
| `lightLightHeight` (TypeScript, WebAssembly, Java, Python) · `LightLightHeight` (C#, Go) · `light_light_height` (Rust, C++)          | `number` \| `null`                                   |          | Light Height [range -100..100].                |
| `lightLightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightLightIntensity` (C#, Go) · `light_light_intensity` (Rust, C++) | `number` \| `null`                                   |          | Light Intensity [range 0..1000].               |
| `lightLightPosition` (TypeScript, WebAssembly, Java, Python) · `LightLightPosition` (C#, Go) · `light_light_position` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                |
| `lightLightType` (TypeScript, WebAssembly, Java, Python) · `LightLightType` (C#, Go) · `light_light_type` (Rust, C++)                | `integer` \| `null`                                  |          | Light Type (0: Distant Light, 1: Point Light). |
| `lightUsing` (TypeScript, WebAssembly, Java, Python) · `LightUsing` (C#, Go) · `light_using` (Rust, C++)                             | `integer` \| `null`                                  |          | Using (0: Effect Light, 1: AE Lights).         |
| `reflection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reflection` (C#, Go)                                              | `number` \| `null`                                   |          | Reflection.                                    |
| `shadingAmbient` (TypeScript, WebAssembly, Java, Python) · `ShadingAmbient` (C#, Go) · `shading_ambient` (Rust, C++)                 | `number` \| `null`                                   |          | Ambient [range 0..200].                        |
| `shadingDiffuse` (TypeScript, WebAssembly, Java, Python) · `ShadingDiffuse` (C#, Go) · `shading_diffuse` (Rust, C++)                 | `number` \| `null`                                   |          | Diffuse [range 0..200].                        |
| `shadingMetal` (TypeScript, WebAssembly, Java, Python) · `ShadingMetal` (C#, Go) · `shading_metal` (Rust, C++)                       | `number` \| `null`                                   |          | Metal [range 0..100].                          |
| `shadingRoughness` (TypeScript, WebAssembly, Java, Python) · `ShadingRoughness` (C#, Go) · `shading_roughness` (Rust, C++)           | `number` \| `null`                                   |          | Roughness [range 0.001..1].                    |
| `shadingSpecular` (TypeScript, WebAssembly, Java, Python) · `ShadingSpecular` (C#, Go) · `shading_specular` (Rust, C++)              | `number` \| `null`                                   |          | Specular [range 0..200].                       |
| `strength` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strength` (C#, Go)                                                  | `number` \| `null`                                   |          | Strength [range 0..100].                       |
| `strokeWidth` (TypeScript, WebAssembly, Java, Python) · `StrokeWidth` (C#, Go) · `stroke_width` (Rust, C++)                          | `number` \| `null`                                   |          | Stroke Width [range 0..500].                   |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)                                                        | `integer` \| `null`                                  |          | Style (0: Over Layer, 1: Glue Only).           |
| `timeSpan` (TypeScript, WebAssembly, Java, Python) · `TimeSpan` (C#, Go) · `time_span` (Rust, C++)                                   | `number` \| `null`                                   |          | Time Span (sec) [range 0..60].                 |
| `wobbleHeight` (TypeScript, WebAssembly, Java, Python) · `WobbleHeight` (C#, Go) · `wobble_height` (Rust, C++)                       | `number` \| `null`                                   |          | Wobble Height [range 0..1000].                 |
| `wobbleSpeed` (TypeScript, WebAssembly, Java, Python) · `WobbleSpeed` (C#, Go) · `wobble_speed` (Rust, C++)                          | `number` \| `null`                                   |          | Wobble Speed [range -100..100].                |
| `wobbleWidth` (TypeScript, WebAssembly, Java, Python) · `WobbleWidth` (C#, Go) · `wobble_width` (Rust, C++)                          | `number` \| `null`                                   |          | Wobble Width [range 0..1000].                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPaintBucket {#createPaintBucket}

Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createPaintBucket(
    fillPoint,
    fillSelector,
    tolerance,
    viewThreshold,
    stroke,
    featherSoftness,
    spreadRadius,
    strokeWidth,
    invertFill,
    color,
    opacity,
    blendingMode
);
```

```ts [WebAssembly]
const result = GenerateEffects.createPaintBucket(options);
```

```csharp [C#]
var result = GenerateEffects.CreatePaintBucket(fillPoint, fillSelector, tolerance, viewThreshold, stroke, featherSoftness, spreadRadius, strokeWidth, invertFill, color, opacity, blendingMode);
```

```java [Java]
var result = GenerateEffects.createPaintBucket(fillPoint, fillSelector, tolerance, viewThreshold, stroke, featherSoftness, spreadRadius, strokeWidth, invertFill, color, opacity, blendingMode);
```

```python [Python]
result = GenerateEffects.create_paint_bucket(fillPoint, fillSelector, tolerance, viewThreshold, stroke, featherSoftness, spreadRadius, strokeWidth, invertFill, color, opacity, blendingMode)
```

```go [Go]
result, _, err := client.GenerateEffects.CreatePaintBucket(ctx, options.CreatePaintBucketOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_paint_bucket(CreatePaintBucketOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_paint_bucket(fill_point, fill_selector, tolerance, view_threshold, stroke, feather_softness, spread_radius, stroke_width, invert_fill, color, opacity, blending_mode);
```

:::

**Parameters** (the fields of `CreatePaintBucketOptions`)

| Name                                                                                                                    | Type                                                 | Required | Description                                                                                                                         |
| ----------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)          | `integer` \| `null`                                  |          | Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only). |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                           | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                                                                              |
| `featherSoftness` (TypeScript, WebAssembly, Java, Python) · `FeatherSoftness` (C#, Go) · `feather_softness` (Rust, C++) | `number` \| `null`                                   |          | Feather Softness [range 0..100].                                                                                                    |
| `fillPoint` (TypeScript, WebAssembly, Java, Python) · `FillPoint` (C#, Go) · `fill_point` (Rust, C++)                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Fill Point.                                                                                                                         |
| `fillSelector` (TypeScript, WebAssembly, Java, Python) · `FillSelector` (C#, Go) · `fill_selector` (Rust, C++)          | `integer` \| `null`                                  |          | Fill Selector (0: Color & Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).                                 |
| `invertFill` (TypeScript, WebAssembly, Java, Python) · `InvertFill` (C#, Go) · `invert_fill` (Rust, C++)                | `boolean` \| `null`                                  |          | Invert Fill.                                                                                                                        |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                       | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                                             |
| `spreadRadius` (TypeScript, WebAssembly, Java, Python) · `SpreadRadius` (C#, Go) · `spread_radius` (Rust, C++)          | `number` \| `null`                                   |          | Spread Radius [range 0..100].                                                                                                       |
| `stroke` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stroke` (C#, Go)                                         | `integer` \| `null`                                  |          | Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).                                                                  |
| `strokeWidth` (TypeScript, WebAssembly, Java, Python) · `StrokeWidth` (C#, Go) · `stroke_width` (Rust, C++)             | `number` \| `null`                                   |          | Stroke Width [range 0..100].                                                                                                        |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                   | `number` \| `null`                                   |          | Tolerance [range 0..255].                                                                                                           |
| `viewThreshold` (TypeScript, WebAssembly, Java, Python) · `ViewThreshold` (C#, Go) · `view_threshold` (Rust, C++)       | `boolean` \| `null`                                  |          | View Threshold.                                                                                                                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRadialLightBurst {#createRadialLightBurst}

Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createRadialLightBurst(
    center,
    intensity,
    rayLength,
    burst,
    haloAlpha,
    setColor,
    color
);
```

```ts [WebAssembly]
const result = GenerateEffects.createRadialLightBurst(options);
```

```csharp [C#]
var result = GenerateEffects.CreateRadialLightBurst(center, intensity, rayLength, burst, haloAlpha, setColor, color);
```

```java [Java]
var result = GenerateEffects.createRadialLightBurst(center, intensity, rayLength, burst, haloAlpha, setColor, color);
```

```python [Python]
result = GenerateEffects.create_radial_light_burst(center, intensity, rayLength, burst, haloAlpha, setColor, color)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateRadialLightBurst(ctx, options.CreateRadialLightBurstOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_radial_light_burst(CreateRadialLightBurstOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_radial_light_burst(center, intensity, ray_length, burst, halo_alpha, set_color, color);
```

:::

**Parameters** (the fields of `CreateRadialLightBurstOptions`)

| Name                                                                                                  | Type                                                 | Required | Description                              |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------- |
| `burst` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Burst` (C#, Go)                         | `integer` \| `null`                                  |          | Burst (0: Straight, 1: Fade, 2: Center). |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                  |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                   |
| `haloAlpha` (TypeScript, WebAssembly, Java, Python) · `HaloAlpha` (C#, Go) · `halo_alpha` (Rust, C++) | `boolean` \| `null`                                  |          | Halo Alpha.                              |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go)                 | `number` \| `null`                                   |          | Intensity [range 0..600].                |
| `rayLength` (TypeScript, WebAssembly, Java, Python) · `RayLength` (C#, Go) · `ray_length` (Rust, C++) | `number` \| `null`                                   |          | Ray Length [range 0..100].               |
| `setColor` (TypeScript, WebAssembly, Java, Python) · `SetColor` (C#, Go) · `set_color` (Rust, C++)    | `boolean` \| `null`                                  |          | Set Color.                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRadioWaves {#createRadioWaves}

Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createRadioWaves(
    producerPoint,
    parametersAreSetAt,
    renderQuality,
    waveType,
    polygonSides,
    polygonCurveSize,
    polygonCurvyness,
    polygonStar,
    polygonStarDepth,
    imageContourSourceLayer,
    imageContourSourceCenter,
    imageContourValueChannel,
    imageContourInvertInput,
    imageContourValueThreshold,
    imageContourPreBlur,
    imageContourTolerance,
    imageContourContour,
    waveMaskMask,
    waveMotionFrequency,
    waveMotionExpansion,
    waveMotionOrientation,
    waveMotionDirection,
    waveMotionVelocity,
    waveMotionSpin,
    waveMotionLifespan,
    waveMotionReflection,
    waveStrokeProfile,
    waveStrokeColor,
    waveStrokeOpacity,
    waveStrokeFadeInTime,
    waveStrokeFadeOutTime,
    waveStrokeStartWidth,
    waveStrokeEndWidth
);
```

```ts [WebAssembly]
const result = GenerateEffects.createRadioWaves(options);
```

```csharp [C#]
var result = GenerateEffects.CreateRadioWaves(producerPoint, parametersAreSetAt, renderQuality, waveType, polygonSides, polygonCurveSize, polygonCurvyness, polygonStar, polygonStarDepth, imageContourSourceLayer, imageContourSourceCenter, imageContourValueChannel, imageContourInvertInput, imageContourValueThreshold, imageContourPreBlur, imageContourTolerance, imageContourContour, waveMaskMask, waveMotionFrequency, waveMotionExpansion, waveMotionOrientation, waveMotionDirection, waveMotionVelocity, waveMotionSpin, waveMotionLifespan, waveMotionReflection, waveStrokeProfile, waveStrokeColor, waveStrokeOpacity, waveStrokeFadeInTime, waveStrokeFadeOutTime, waveStrokeStartWidth, waveStrokeEndWidth);
```

```java [Java]
var result = GenerateEffects.createRadioWaves(producerPoint, parametersAreSetAt, renderQuality, waveType, polygonSides, polygonCurveSize, polygonCurvyness, polygonStar, polygonStarDepth, imageContourSourceLayer, imageContourSourceCenter, imageContourValueChannel, imageContourInvertInput, imageContourValueThreshold, imageContourPreBlur, imageContourTolerance, imageContourContour, waveMaskMask, waveMotionFrequency, waveMotionExpansion, waveMotionOrientation, waveMotionDirection, waveMotionVelocity, waveMotionSpin, waveMotionLifespan, waveMotionReflection, waveStrokeProfile, waveStrokeColor, waveStrokeOpacity, waveStrokeFadeInTime, waveStrokeFadeOutTime, waveStrokeStartWidth, waveStrokeEndWidth);
```

```python [Python]
result = GenerateEffects.create_radio_waves(producerPoint, parametersAreSetAt, renderQuality, waveType, polygonSides, polygonCurveSize, polygonCurvyness, polygonStar, polygonStarDepth, imageContourSourceLayer, imageContourSourceCenter, imageContourValueChannel, imageContourInvertInput, imageContourValueThreshold, imageContourPreBlur, imageContourTolerance, imageContourContour, waveMaskMask, waveMotionFrequency, waveMotionExpansion, waveMotionOrientation, waveMotionDirection, waveMotionVelocity, waveMotionSpin, waveMotionLifespan, waveMotionReflection, waveStrokeProfile, waveStrokeColor, waveStrokeOpacity, waveStrokeFadeInTime, waveStrokeFadeOutTime, waveStrokeStartWidth, waveStrokeEndWidth)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateRadioWaves(ctx, options.CreateRadioWavesOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_radio_waves(CreateRadioWavesOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_radio_waves(producer_point, parameters_are_set_at, render_quality, wave_type, polygon_sides, polygon_curve_size, polygon_curvyness, polygon_star, polygon_star_depth, image_contour_source_layer, image_contour_source_center, image_contour_value_channel, image_contour_invert_input, image_contour_value_threshold, image_contour_pre_blur, image_contour_tolerance, image_contour_contour, wave_mask_mask, wave_motion_frequency, wave_motion_expansion, wave_motion_orientation, wave_motion_direction, wave_motion_velocity, wave_motion_spin, wave_motion_lifespan, wave_motion_reflection, wave_stroke_profile, wave_stroke_color, wave_stroke_opacity, wave_stroke_fade_in_time, wave_stroke_fade_out_time, wave_stroke_start_width, wave_stroke_end_width);
```

:::

**Parameters** (the fields of `CreateRadioWavesOptions`)

| Name                                                                                                                                                       | Type                                                 | Required | Description                                                                                                  |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------ |
| `imageContourContour` (TypeScript, WebAssembly, Java, Python) · `ImageContourContour` (C#, Go) · `image_contour_contour` (Rust, C++)                       | `number` \| `null`                                   |          | Contour [range 0..100].                                                                                      |
| `imageContourInvertInput` (TypeScript, WebAssembly, Java, Python) · `ImageContourInvertInput` (C#, Go) · `image_contour_invert_input` (Rust, C++)          | `boolean` \| `null`                                  |          | Invert Input.                                                                                                |
| `imageContourPreBlur` (TypeScript, WebAssembly, Java, Python) · `ImageContourPreBlur` (C#, Go) · `image_contour_pre_blur` (Rust, C++)                      | `number` \| `null`                                   |          | Pre-Blur [range 0..100].                                                                                     |
| `imageContourSourceCenter` (TypeScript, WebAssembly, Java, Python) · `ImageContourSourceCenter` (C#, Go) · `image_contour_source_center` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Source Center.                                                                                               |
| `imageContourSourceLayer` (TypeScript, WebAssembly, Java, Python) · `ImageContourSourceLayer` (C#, Go) · `image_contour_source_layer` (Rust, C++)          | `integer` \| `null`                                  |          | Source Layer.                                                                                                |
| `imageContourTolerance` (TypeScript, WebAssembly, Java, Python) · `ImageContourTolerance` (C#, Go) · `image_contour_tolerance` (Rust, C++)                 | `number` \| `null`                                   |          | Tolerance [range 0..100].                                                                                    |
| `imageContourValueChannel` (TypeScript, WebAssembly, Java, Python) · `ImageContourValueChannel` (C#, Go) · `image_contour_value_channel` (Rust, C++)       | `integer` \| `null`                                  |          | Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).      |
| `imageContourValueThreshold` (TypeScript, WebAssembly, Java, Python) · `ImageContourValueThreshold` (C#, Go) · `image_contour_value_threshold` (Rust, C++) | `number` \| `null`                                   |          | Value Threshold [range 0..255].                                                                              |
| `parametersAreSetAt` (TypeScript, WebAssembly, Java, Python) · `ParametersAreSetAt` (C#, Go) · `parameters_are_set_at` (Rust, C++)                         | `integer` \| `null`                                  |          | Parameters Are Set At (0: Birth, 1: Each Frame).                                                             |
| `polygonCurveSize` (TypeScript, WebAssembly, Java, Python) · `PolygonCurveSize` (C#, Go) · `polygon_curve_size` (Rust, C++)                                | `number` \| `null`                                   |          | Curve Size [range 0..100].                                                                                   |
| `polygonCurvyness` (TypeScript, WebAssembly, Java, Python) · `PolygonCurvyness` (C#, Go) · `polygon_curvyness` (Rust, C++)                                 | `number` \| `null`                                   |          | Curvyness [range -100..100].                                                                                 |
| `polygonSides` (TypeScript, WebAssembly, Java, Python) · `PolygonSides` (C#, Go) · `polygon_sides` (Rust, C++)                                             | `number` \| `null`                                   |          | Sides [range 3..64].                                                                                         |
| `polygonStar` (TypeScript, WebAssembly, Java, Python) · `PolygonStar` (C#, Go) · `polygon_star` (Rust, C++)                                                | `boolean` \| `null`                                  |          | Star.                                                                                                        |
| `polygonStarDepth` (TypeScript, WebAssembly, Java, Python) · `PolygonStarDepth` (C#, Go) · `polygon_star_depth` (Rust, C++)                                | `number` \| `null`                                   |          | Star Depth [range -1..1].                                                                                    |
| `producerPoint` (TypeScript, WebAssembly, Java, Python) · `ProducerPoint` (C#, Go) · `producer_point` (Rust, C++)                                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Producer Point.                                                                                              |
| `renderQuality` (TypeScript, WebAssembly, Java, Python) · `RenderQuality` (C#, Go) · `render_quality` (Rust, C++)                                          | `number` \| `null`                                   |          | Render Quality [range 1..10].                                                                                |
| `waveMaskMask` (TypeScript, WebAssembly, Java, Python) · `WaveMaskMask` (C#, Go) · `wave_mask_mask` (Rust, C++)                                            | `number` \| `null`                                   |          | Mask.                                                                                                        |
| `waveMotionDirection` (TypeScript, WebAssembly, Java, Python) · `WaveMotionDirection` (C#, Go) · `wave_motion_direction` (Rust, C++)                       | `number` \| `null`                                   |          | Direction.                                                                                                   |
| `waveMotionExpansion` (TypeScript, WebAssembly, Java, Python) · `WaveMotionExpansion` (C#, Go) · `wave_motion_expansion` (Rust, C++)                       | `number` \| `null`                                   |          | Expansion [range 0..10000].                                                                                  |
| `waveMotionFrequency` (TypeScript, WebAssembly, Java, Python) · `WaveMotionFrequency` (C#, Go) · `wave_motion_frequency` (Rust, C++)                       | `number` \| `null`                                   |          | Frequency [range 0.01..100].                                                                                 |
| `waveMotionLifespan` (TypeScript, WebAssembly, Java, Python) · `WaveMotionLifespan` (C#, Go) · `wave_motion_lifespan` (Rust, C++)                          | `number` \| `null`                                   |          | Lifespan (sec) [range 0.01..100].                                                                            |
| `waveMotionOrientation` (TypeScript, WebAssembly, Java, Python) · `WaveMotionOrientation` (C#, Go) · `wave_motion_orientation` (Rust, C++)                 | `number` \| `null`                                   |          | Orientation.                                                                                                 |
| `waveMotionReflection` (TypeScript, WebAssembly, Java, Python) · `WaveMotionReflection` (C#, Go) · `wave_motion_reflection` (Rust, C++)                    | `boolean` \| `null`                                  |          | Reflection.                                                                                                  |
| `waveMotionSpin` (TypeScript, WebAssembly, Java, Python) · `WaveMotionSpin` (C#, Go) · `wave_motion_spin` (Rust, C++)                                      | `number` \| `null`                                   |          | Spin [range -3600..3600].                                                                                    |
| `waveMotionVelocity` (TypeScript, WebAssembly, Java, Python) · `WaveMotionVelocity` (C#, Go) · `wave_motion_velocity` (Rust, C++)                          | `number` \| `null`                                   |          | Velocity [range 0..10000].                                                                                   |
| `waveStrokeColor` (TypeScript, WebAssembly, Java, Python) · `WaveStrokeColor` (C#, Go) · `wave_stroke_color` (Rust, C++)                                   | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                                                       |
| `waveStrokeEndWidth` (TypeScript, WebAssembly, Java, Python) · `WaveStrokeEndWidth` (C#, Go) · `wave_stroke_end_width` (Rust, C++)                         | `number` \| `null`                                   |          | End Width [range 0..1000].                                                                                   |
| `waveStrokeFadeInTime` (TypeScript, WebAssembly, Java, Python) · `WaveStrokeFadeInTime` (C#, Go) · `wave_stroke_fade_in_time` (Rust, C++)                  | `number` \| `null`                                   |          | Fade-in Time [range 0..100].                                                                                 |
| `waveStrokeFadeOutTime` (TypeScript, WebAssembly, Java, Python) · `WaveStrokeFadeOutTime` (C#, Go) · `wave_stroke_fade_out_time` (Rust, C++)               | `number` \| `null`                                   |          | Fade-out Time [range 0..100].                                                                                |
| `waveStrokeOpacity` (TypeScript, WebAssembly, Java, Python) · `WaveStrokeOpacity` (C#, Go) · `wave_stroke_opacity` (Rust, C++)                             | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                      |
| `waveStrokeProfile` (TypeScript, WebAssembly, Java, Python) · `WaveStrokeProfile` (C#, Go) · `wave_stroke_profile` (Rust, C++)                             | `integer` \| `null`                                  |          | Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In). |
| `waveStrokeStartWidth` (TypeScript, WebAssembly, Java, Python) · `WaveStrokeStartWidth` (C#, Go) · `wave_stroke_start_width` (Rust, C++)                   | `number` \| `null`                                   |          | Start Width [range 0..1000].                                                                                 |
| `waveType` (TypeScript, WebAssembly, Java, Python) · `WaveType` (C#, Go) · `wave_type` (Rust, C++)                                                         | `integer` \| `null`                                  |          | Wave Type (0: Polygon, 1: Image Contours, 2: Mask).                                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createScribble {#createScribble}

Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createScribble(
    scribble,
    mask,
    fillType,
    edgeOptionsEdgeWidth,
    edgeOptionsEndCap,
    edgeOptionsJoin,
    edgeOptionsMiterLimit,
    color,
    opacity,
    angle,
    strokeWidth,
    strokeOptionsCurviness,
    strokeOptionsCurvinessVariation,
    strokeOptionsSpacing,
    strokeOptionsSpacingVariation,
    strokeOptionsPathOverlap,
    strokeOptionsPathOverlapVariation,
    start,
    end,
    startEndApplyTo,
    fillPathsSequentially,
    wiggleType,
    wigglesPerSecond,
    randomSeed,
    composite
);
```

```ts [WebAssembly]
const result = GenerateEffects.createScribble(options);
```

```csharp [C#]
var result = GenerateEffects.CreateScribble(scribble, mask, fillType, edgeOptionsEdgeWidth, edgeOptionsEndCap, edgeOptionsJoin, edgeOptionsMiterLimit, color, opacity, angle, strokeWidth, strokeOptionsCurviness, strokeOptionsCurvinessVariation, strokeOptionsSpacing, strokeOptionsSpacingVariation, strokeOptionsPathOverlap, strokeOptionsPathOverlapVariation, start, end, startEndApplyTo, fillPathsSequentially, wiggleType, wigglesPerSecond, randomSeed, composite);
```

```java [Java]
var result = GenerateEffects.createScribble(scribble, mask, fillType, edgeOptionsEdgeWidth, edgeOptionsEndCap, edgeOptionsJoin, edgeOptionsMiterLimit, color, opacity, angle, strokeWidth, strokeOptionsCurviness, strokeOptionsCurvinessVariation, strokeOptionsSpacing, strokeOptionsSpacingVariation, strokeOptionsPathOverlap, strokeOptionsPathOverlapVariation, start, end, startEndApplyTo, fillPathsSequentially, wiggleType, wigglesPerSecond, randomSeed, composite);
```

```python [Python]
result = GenerateEffects.create_scribble(scribble, mask, fillType, edgeOptionsEdgeWidth, edgeOptionsEndCap, edgeOptionsJoin, edgeOptionsMiterLimit, color, opacity, angle, strokeWidth, strokeOptionsCurviness, strokeOptionsCurvinessVariation, strokeOptionsSpacing, strokeOptionsSpacingVariation, strokeOptionsPathOverlap, strokeOptionsPathOverlapVariation, start, end, startEndApplyTo, fillPathsSequentially, wiggleType, wigglesPerSecond, randomSeed, composite)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateScribble(ctx, options.CreateScribbleOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_scribble(CreateScribbleOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_scribble(scribble, mask, fill_type, edge_options_edge_width, edge_options_end_cap, edge_options_join, edge_options_miter_limit, color, opacity, angle, stroke_width, stroke_options_curviness, stroke_options_curviness_variation, stroke_options_spacing, stroke_options_spacing_variation, stroke_options_path_overlap, stroke_options_path_overlap_variation, start, end, start_end_apply_to, fill_paths_sequentially, wiggle_type, wiggles_per_second, random_seed, composite);
```

:::

**Parameters** (the fields of `CreateScribbleOptions`)

| Name                                                                                                                                                                             | Type                                               | Required | Description                                                                                            |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go)                                                                                                    | `number` \| `null`                                 |          | Angle.                                                                                                 |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                                                                    | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color.                                                                                                 |
| `composite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Composite` (C#, Go)                                                                                            | `integer` \| `null`                                |          | Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).                         |
| `edgeOptionsEdgeWidth` (TypeScript, WebAssembly, Java, Python) · `EdgeOptionsEdgeWidth` (C#, Go) · `edge_options_edge_width` (Rust, C++)                                         | `number` \| `null`                                 |          | Edge Width [range 0..1000].                                                                            |
| `edgeOptionsEndCap` (TypeScript, WebAssembly, Java, Python) · `EdgeOptionsEndCap` (C#, Go) · `edge_options_end_cap` (Rust, C++)                                                  | `integer` \| `null`                                |          | End Cap (0: Round, 1: Butt, 2: Projecting).                                                            |
| `edgeOptionsJoin` (TypeScript, WebAssembly, Java, Python) · `EdgeOptionsJoin` (C#, Go) · `edge_options_join` (Rust, C++)                                                         | `integer` \| `null`                                |          | Join (0: Round, 1: Miter, 2: Bevel).                                                                   |
| `edgeOptionsMiterLimit` (TypeScript, WebAssembly, Java, Python) · `EdgeOptionsMiterLimit` (C#, Go) · `edge_options_miter_limit` (Rust, C++)                                      | `number` \| `null`                                 |          | Miter Limit [range 1..100].                                                                            |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                                                                        | `number` \| `null`                                 |          | End [range 0..100].                                                                                    |
| `fillPathsSequentially` (TypeScript, WebAssembly, Java, Python) · `FillPathsSequentially` (C#, Go) · `fill_paths_sequentially` (Rust, C++)                                       | `boolean` \| `null`                                |          | Fill Paths Sequentially.                                                                               |
| `fillType` (TypeScript, WebAssembly, Java, Python) · `FillType` (C#, Go) · `fill_type` (Rust, C++)                                                                               | `integer` \| `null`                                |          | Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge). |
| `mask` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mask` (C#, Go)                                                                                                      | `number` \| `null`                                 |          | Mask.                                                                                                  |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                                                                | `number` \| `null`                                 |          | Opacity [range 0..100].                                                                                |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                                                         | `number` \| `null`                                 |          | Random Seed [range 0..10000].                                                                          |
| `scribble` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scribble` (C#, Go)                                                                                              | `integer` \| `null`                                |          | Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).                                     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                                                                    | `number` \| `null`                                 |          | Start [range 0..100].                                                                                  |
| `startEndApplyTo` (TypeScript, WebAssembly, Java, Python) · `StartEndApplyTo` (C#, Go) · `start_end_apply_to` (Rust, C++)                                                        | `integer` \| `null`                                |          | Start/End Apply To (0: All Strokes, 1: Each Stroke).                                                   |
| `strokeOptionsCurviness` (TypeScript, WebAssembly, Java, Python) · `StrokeOptionsCurviness` (C#, Go) · `stroke_options_curviness` (Rust, C++)                                    | `number` \| `null`                                 |          | Curviness [range 0..100].                                                                              |
| `strokeOptionsCurvinessVariation` (TypeScript, WebAssembly, Java, Python) · `StrokeOptionsCurvinessVariation` (C#, Go) · `stroke_options_curviness_variation` (Rust, C++)        | `number` \| `null`                                 |          | Curviness Variation [range 0..100].                                                                    |
| `strokeOptionsPathOverlap` (TypeScript, WebAssembly, Java, Python) · `StrokeOptionsPathOverlap` (C#, Go) · `stroke_options_path_overlap` (Rust, C++)                             | `number` \| `null`                                 |          | Path Overlap [range -100..100].                                                                        |
| `strokeOptionsPathOverlapVariation` (TypeScript, WebAssembly, Java, Python) · `StrokeOptionsPathOverlapVariation` (C#, Go) · `stroke_options_path_overlap_variation` (Rust, C++) | `number` \| `null`                                 |          | Path Overlap Variation [range 0..100].                                                                 |
| `strokeOptionsSpacing` (TypeScript, WebAssembly, Java, Python) · `StrokeOptionsSpacing` (C#, Go) · `stroke_options_spacing` (Rust, C++)                                          | `number` \| `null`                                 |          | Spacing [range 0.1..100].                                                                              |
| `strokeOptionsSpacingVariation` (TypeScript, WebAssembly, Java, Python) · `StrokeOptionsSpacingVariation` (C#, Go) · `stroke_options_spacing_variation` (Rust, C++)              | `number` \| `null`                                 |          | Spacing Variation [range 0..100].                                                                      |
| `strokeWidth` (TypeScript, WebAssembly, Java, Python) · `StrokeWidth` (C#, Go) · `stroke_width` (Rust, C++)                                                                      | `number` \| `null`                                 |          | Stroke Width [range 0.1..50].                                                                          |
| `wiggleType` (TypeScript, WebAssembly, Java, Python) · `WiggleType` (C#, Go) · `wiggle_type` (Rust, C++)                                                                         | `integer` \| `null`                                |          | Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).                                                          |
| `wigglesPerSecond` (TypeScript, WebAssembly, Java, Python) · `WigglesPerSecond` (C#, Go) · `wiggles_per_second` (Rust, C++)                                                      | `number` \| `null`                                 |          | Wiggles/Second [range 0..100].                                                                         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createStroke {#createStroke}

Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createStroke(
    path,
    allMasks,
    strokeSequentially,
    color,
    brushSize,
    brushHardness,
    opacity,
    start,
    end,
    spacing,
    paintStyle
);
```

```ts [WebAssembly]
const result = GenerateEffects.createStroke(options);
```

```csharp [C#]
var result = GenerateEffects.CreateStroke(path, allMasks, strokeSequentially, color, brushSize, brushHardness, opacity, start, end, spacing, paintStyle);
```

```java [Java]
var result = GenerateEffects.createStroke(path, allMasks, strokeSequentially, color, brushSize, brushHardness, opacity, start, end, spacing, paintStyle);
```

```python [Python]
result = GenerateEffects.create_stroke(path, allMasks, strokeSequentially, color, brushSize, brushHardness, opacity, start, end, spacing, paintStyle)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateStroke(ctx, options.CreateStrokeOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_stroke(CreateStrokeOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_stroke(path, all_masks, stroke_sequentially, color, brush_size, brush_hardness, opacity, start, end, spacing, paint_style);
```

:::

**Parameters** (the fields of `CreateStrokeOptions`)

| Name                                                                                                                             | Type                                               | Required | Description                                                                      |
| -------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------------------------- |
| `allMasks` (TypeScript, WebAssembly, Java, Python) · `AllMasks` (C#, Go) · `all_masks` (Rust, C++)                               | `boolean` \| `null`                                |          | All Masks.                                                                       |
| `brushHardness` (TypeScript, WebAssembly, Java, Python) · `BrushHardness` (C#, Go) · `brush_hardness` (Rust, C++)                | `number` \| `null`                                 |          | Brush Hardness [range 0..100].                                                   |
| `brushSize` (TypeScript, WebAssembly, Java, Python) · `BrushSize` (C#, Go) · `brush_size` (Rust, C++)                            | `number` \| `null`                                 |          | Brush Size [range 0..200].                                                       |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                    | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color.                                                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                        | `number` \| `null`                                 |          | End [range 0..100].                                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                | `number` \| `null`                                 |          | Opacity [range 0..100].                                                          |
| `paintStyle` (TypeScript, WebAssembly, Java, Python) · `PaintStyle` (C#, Go) · `paint_style` (Rust, C++)                         | `integer` \| `null`                                |          | Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                                      | `number` \| `null`                                 |          | Path.                                                                            |
| `spacing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Spacing` (C#, Go)                                                | `number` \| `null`                                 |          | Spacing [range 0..100].                                                          |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                    | `number` \| `null`                                 |          | Start [range 0..100].                                                            |
| `strokeSequentially` (TypeScript, WebAssembly, Java, Python) · `StrokeSequentially` (C#, Go) · `stroke_sequentially` (Rust, C++) | `boolean` \| `null`                                |          | Stroke Sequentially.                                                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVegas {#createVegas}

Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createVegas(
    stroke,
    inputLayer,
    invertInput,
    ifLayerSizesDiffer,
    channel,
    threshold,
    preBlur,
    tolerance,
    renderMode,
    selectedContour,
    shorterContoursHave,
    path,
    segments,
    length,
    segmentDistribution,
    rotation,
    randomPhase,
    randomSeed,
    blendMode,
    color,
    width,
    hardness,
    startOpacity,
    midpointOpacity,
    midpointPosition,
    endOpacity
);
```

```ts [WebAssembly]
const result = GenerateEffects.createVegas(options);
```

```csharp [C#]
var result = GenerateEffects.CreateVegas(stroke, inputLayer, invertInput, ifLayerSizesDiffer, channel, threshold, preBlur, tolerance, renderMode, selectedContour, shorterContoursHave, path, segments, length, segmentDistribution, rotation, randomPhase, randomSeed, blendMode, color, width, hardness, startOpacity, midpointOpacity, midpointPosition, endOpacity);
```

```java [Java]
var result = GenerateEffects.createVegas(stroke, inputLayer, invertInput, ifLayerSizesDiffer, channel, threshold, preBlur, tolerance, renderMode, selectedContour, shorterContoursHave, path, segments, length, segmentDistribution, rotation, randomPhase, randomSeed, blendMode, color, width, hardness, startOpacity, midpointOpacity, midpointPosition, endOpacity);
```

```python [Python]
result = GenerateEffects.create_vegas(stroke, inputLayer, invertInput, ifLayerSizesDiffer, channel, threshold, preBlur, tolerance, renderMode, selectedContour, shorterContoursHave, path, segments, length, segmentDistribution, rotation, randomPhase, randomSeed, blendMode, color, width, hardness, startOpacity, midpointOpacity, midpointPosition, endOpacity)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateVegas(ctx, options.CreateVegasOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_vegas(CreateVegasOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_vegas(stroke, input_layer, invert_input, if_layer_sizes_differ, channel, threshold, pre_blur, tolerance, render_mode, selected_contour, shorter_contours_have, path, segments, length, segment_distribution, rotation, random_phase, random_seed, blend_mode, color, width, hardness, start_opacity, midpoint_opacity, midpoint_position, end_opacity);
```

:::

**Parameters** (the fields of `CreateVegasOptions`)

| Name                                                                                                                                 | Type                                               | Required | Description                                                                            |
| ------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------- | -------- | -------------------------------------------------------------------------------------- |
| `blendMode` (TypeScript, WebAssembly, Java, Python) · `BlendMode` (C#, Go) · `blend_mode` (Rust, C++)                                | `integer` \| `null`                                |          | Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).                 |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                                                    | `integer` \| `null`                                |          | Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).           |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                        | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Rendering: Color.                                                                      |
| `endOpacity` (TypeScript, WebAssembly, Java, Python) · `EndOpacity` (C#, Go) · `end_opacity` (Rust, C++)                             | `number` \| `null`                                 |          | Rendering: End Opacity [range 0..1].                                                   |
| `hardness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hardness` (C#, Go)                                                  | `number` \| `null`                                 |          | Rendering: Hardness [range 0..1].                                                      |
| `ifLayerSizesDiffer` (TypeScript, WebAssembly, Java, Python) · `IfLayerSizesDiffer` (C#, Go) · `if_layer_sizes_differ` (Rust, C++)   | `integer` \| `null`                                |          | Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).                  |
| `inputLayer` (TypeScript, WebAssembly, Java, Python) · `InputLayer` (C#, Go) · `input_layer` (Rust, C++)                             | `integer` \| `null`                                |          | Image Contours: Input Layer.                                                           |
| `invertInput` (TypeScript, WebAssembly, Java, Python) · `InvertInput` (C#, Go) · `invert_input` (Rust, C++)                          | `boolean` \| `null`                                |          | Image Contours: Invert Input.                                                          |
| `length` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Length` (C#, Go)                                                      | `number` \| `null`                                 |          | Segments: Length [range 0..1].                                                         |
| `midpointOpacity` (TypeScript, WebAssembly, Java, Python) · `MidpointOpacity` (C#, Go) · `midpoint_opacity` (Rust, C++)              | `number` \| `null`                                 |          | Rendering: Mid-point Opacity [range 0..1].                                             |
| `midpointPosition` (TypeScript, WebAssembly, Java, Python) · `MidpointPosition` (C#, Go) · `midpoint_position` (Rust, C++)           | `number` \| `null`                                 |          | Rendering: Mid-point Position [range 0..1].                                            |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                                          | `number` \| `null`                                 |          | Mask/Path: Path.                                                                       |
| `preBlur` (TypeScript, WebAssembly, Java, Python) · `PreBlur` (C#, Go) · `pre_blur` (Rust, C++)                                      | `number` \| `null`                                 |          | Image Contours: Pre-Blur [range 0..100].                                               |
| `randomPhase` (TypeScript, WebAssembly, Java, Python) · `RandomPhase` (C#, Go) · `random_phase` (Rust, C++)                          | `boolean` \| `null`                                |          | Segments: Random Phase.                                                                |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                             | `number` \| `null`                                 |          | Segments: Random Seed [range 1..10000].                                                |
| `renderMode` (TypeScript, WebAssembly, Java, Python) · `RenderMode` (C#, Go) · `render_mode` (Rust, C++)                             | `integer` \| `null`                                |          | Image Contours: Render (0: All Contours, 1: Selected Contour).                         |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                  | `number` \| `null`                                 |          | Segments: Rotation.                                                                    |
| `segmentDistribution` (TypeScript, WebAssembly, Java, Python) · `SegmentDistribution` (C#, Go) · `segment_distribution` (Rust, C++)  | `integer` \| `null`                                |          | Segments: Segment Distribution (0: Bunched, 1: Even).                                  |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                                                  | `number` \| `null`                                 |          | Segments: Segments [range 1..1000].                                                    |
| `selectedContour` (TypeScript, WebAssembly, Java, Python) · `SelectedContour` (C#, Go) · `selected_contour` (Rust, C++)              | `number` \| `null`                                 |          | Image Contours: Selected Contour [range 1..1000].                                      |
| `shorterContoursHave` (TypeScript, WebAssembly, Java, Python) · `ShorterContoursHave` (C#, Go) · `shorter_contours_have` (Rust, C++) | `integer` \| `null`                                |          | Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments). |
| `startOpacity` (TypeScript, WebAssembly, Java, Python) · `StartOpacity` (C#, Go) · `start_opacity` (Rust, C++)                       | `number` \| `null`                                 |          | Rendering: Start Opacity [range 0..1].                                                 |
| `stroke` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stroke` (C#, Go)                                                      | `integer` \| `null`                                |          | Stroke (0: Image Contours, 1: Mask/Path).                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                                | `number` \| `null`                                 |          | Image Contours: Threshold [range 0..100].                                              |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                                | `number` \| `null`                                 |          | Image Contours: Tolerance [range 0..1].                                                |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                        | `number` \| `null`                                 |          | Rendering: Width [range 0..100].                                                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createWovenThreads {#createWovenThreads}

Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createWovenThreads(
    width,
    height,
    overlaps,
    direction,
    center,
    coverage,
    shadowing,
    texture
);
```

```ts [WebAssembly]
const result = GenerateEffects.createWovenThreads(options);
```

```csharp [C#]
var result = GenerateEffects.CreateWovenThreads(width, height, overlaps, direction, center, coverage, shadowing, texture);
```

```java [Java]
var result = GenerateEffects.createWovenThreads(width, height, overlaps, direction, center, coverage, shadowing, texture);
```

```python [Python]
result = GenerateEffects.create_woven_threads(width, height, overlaps, direction, center, coverage, shadowing, texture)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateWovenThreads(ctx, options.CreateWovenThreadsOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_woven_threads(CreateWovenThreadsOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_woven_threads(width, height, overlaps, direction, center, coverage, shadowing, texture);
```

:::

**Parameters** (the fields of `CreateWovenThreadsOptions`)

| Name                                                                                  | Type                                                 | Required | Description               |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                   |
| `coverage` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Coverage` (C#, Go)   | `number` \| `null`                                   |          | Coverage [range 0..100].  |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go) | `number` \| `null`                                   |          | Direction.                |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)       | `number` \| `null`                                   |          | Height [range 1..1000].   |
| `overlaps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Overlaps` (C#, Go)   | `number` \| `null`                                   |          | Overlaps [range 1..20].   |
| `shadowing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shadowing` (C#, Go) | `number` \| `null`                                   |          | Shadowing [range 0..100]. |
| `texture` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Texture` (C#, Go)     | `number` \| `null`                                   |          | Texture [range 0..100].   |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)         | `number` \| `null`                                   |          | Width [range 1..1000].    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createWriteOn {#createWriteOn}

Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = GenerateEffects.createWriteOn(
    brushPosition,
    color,
    brushSize,
    brushHardness,
    brushOpacity,
    strokeLength,
    brushSpacing,
    paintTimeProperties,
    brushTimeProperties,
    paintStyle
);
```

```ts [WebAssembly]
const result = GenerateEffects.createWriteOn(options);
```

```csharp [C#]
var result = GenerateEffects.CreateWriteOn(brushPosition, color, brushSize, brushHardness, brushOpacity, strokeLength, brushSpacing, paintTimeProperties, brushTimeProperties, paintStyle);
```

```java [Java]
var result = GenerateEffects.createWriteOn(brushPosition, color, brushSize, brushHardness, brushOpacity, strokeLength, brushSpacing, paintTimeProperties, brushTimeProperties, paintStyle);
```

```python [Python]
result = GenerateEffects.create_write_on(brushPosition, color, brushSize, brushHardness, brushOpacity, strokeLength, brushSpacing, paintTimeProperties, brushTimeProperties, paintStyle)
```

```go [Go]
result, _, err := client.GenerateEffects.CreateWriteOn(ctx, options.CreateWriteOnOptions{})
```

```rust [Rust]
let result = GenerateEffects::create_write_on(CreateWriteOnOptions::default())?;
```

```cpp [C++]
auto result = GenerateEffects::create_write_on(brush_position, color, brush_size, brush_hardness, brush_opacity, stroke_length, brush_spacing, paint_time_properties, brush_time_properties, paint_style);
```

:::

**Parameters** (the fields of `CreateWriteOnOptions`)

| Name                                                                                                                                 | Type                                                 | Required | Description                                                                      |
| ------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------- |
| `brushHardness` (TypeScript, WebAssembly, Java, Python) · `BrushHardness` (C#, Go) · `brush_hardness` (Rust, C++)                    | `number` \| `null`                                   |          | Brush Hardness [range 0..100].                                                   |
| `brushOpacity` (TypeScript, WebAssembly, Java, Python) · `BrushOpacity` (C#, Go) · `brush_opacity` (Rust, C++)                       | `number` \| `null`                                   |          | Brush Opacity [range 0..100].                                                    |
| `brushPosition` (TypeScript, WebAssembly, Java, Python) · `BrushPosition` (C#, Go) · `brush_position` (Rust, C++)                    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Brush Position.                                                                  |
| `brushSize` (TypeScript, WebAssembly, Java, Python) · `BrushSize` (C#, Go) · `brush_size` (Rust, C++)                                | `number` \| `null`                                   |          | Brush Size [range 0..200].                                                       |
| `brushSpacing` (TypeScript, WebAssembly, Java, Python) · `BrushSpacing` (C#, Go) · `brush_spacing` (Rust, C++)                       | `number` \| `null`                                   |          | Brush Spacing (secs) [range 0.001..5].                                           |
| `brushTimeProperties` (TypeScript, WebAssembly, Java, Python) · `BrushTimeProperties` (C#, Go) · `brush_time_properties` (Rust, C++) | `integer` \| `null`                                  |          | Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size & Hardness).       |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                        | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                           |
| `paintStyle` (TypeScript, WebAssembly, Java, Python) · `PaintStyle` (C#, Go) · `paint_style` (Rust, C++)                             | `integer` \| `null`                                  |          | Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image). |
| `paintTimeProperties` (TypeScript, WebAssembly, Java, Python) · `PaintTimeProperties` (C#, Go) · `paint_time_properties` (Rust, C++) | `integer` \| `null`                                  |          | Paint Time Properties (0: None, 1: Opacity, 2: Color).                           |
| `strokeLength` (TypeScript, WebAssembly, Java, Python) · `StrokeLength` (C#, Go) · `stroke_length` (Rust, C++)                       | `number` \| `null`                                   |          | Stroke Length (secs) [range 0..30].                                              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
