---
title: TimeEffects
outline: [2]
---

# TimeEffects

A library class: its methods are called on the class itself.

| Method                                                | Summary                                                                                                  |
| ----------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| [createEcho](#createEcho)                             | Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.                 |
| [createPixelMotionBlur](#createPixelMotionBlur)       | Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.    |
| [createPosterizeTime](#createPosterizeTime)           | Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.       |
| [createTemporalBlend](#createTemporalBlend)           | Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.       |
| [createTemporalMotionBlur](#createTemporalMotionBlur) | Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults. |
| [createTimeDifference](#createTimeDifference)         | Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.      |
| [createTimeDisplacement](#createTimeDisplacement)     | Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.    |
| [createTimewarp](#createTimewarp)                     | Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.             |

## createEcho {#createEcho}

Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TimeEffects.createEcho(
    echoTime,
    numberOfEchoes,
    startingIntensity,
    decay,
    echoOperator
);
```

```ts [WebAssembly]
const result = TimeEffects.createEcho(options);
```

```csharp [C#]
var result = TimeEffects.CreateEcho(echoTime, numberOfEchoes, startingIntensity, decay, echoOperator);
```

```java [Java]
var result = TimeEffects.createEcho(echoTime, numberOfEchoes, startingIntensity, decay, echoOperator);
```

```python [Python]
result = TimeEffects.create_echo(echoTime, numberOfEchoes, startingIntensity, decay, echoOperator)
```

```go [Go]
result, _, err := client.TimeEffects.CreateEcho(ctx, options.CreateEchoOptions{})
```

```rust [Rust]
let result = TimeEffects::create_echo(CreateEchoOptions::default())?;
```

```cpp [C++]
auto result = TimeEffects::create_echo(echo_time, number_of_echoes, starting_intensity, decay, echo_operator);
```

:::

**Parameters** (the fields of `CreateEchoOptions`)

| Name                                                                                                                          | Type                | Required | Description                                                                                                       |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------------------------------------------------- |
| `decay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decay` (C#, Go)                                                 | `number` \| `null`  |          | Decay [range 0..1].                                                                                               |
| `echoOperator` (TypeScript, WebAssembly, Java, Python) · `EchoOperator` (C#, Go) · `echo_operator` (Rust, C++)                | `integer` \| `null` |          | Echo Operator (0: Add, 1: Maximum, 2: Minimum, 3: Screen, 4: Composite In Back, 5: Composite In Front, 6: Blend). |
| `echoTime` (TypeScript, WebAssembly, Java, Python) · `EchoTime` (C#, Go) · `echo_time` (Rust, C++)                            | `number` \| `null`  |          | Echo Time (seconds) [range -30..30].                                                                              |
| `numberOfEchoes` (TypeScript, WebAssembly, Java, Python) · `NumberOfEchoes` (C#, Go) · `number_of_echoes` (Rust, C++)         | `number` \| `null`  |          | Number Of Echoes [range 0..255].                                                                                  |
| `startingIntensity` (TypeScript, WebAssembly, Java, Python) · `StartingIntensity` (C#, Go) · `starting_intensity` (Rust, C++) | `number` \| `null`  |          | Starting Intensity [range 0..1].                                                                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPixelMotionBlur {#createPixelMotionBlur}

Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TimeEffects.createPixelMotionBlur(
    shutterControl,
    shutterAngle,
    shutterSamples,
    vectorDetail
);
```

```ts [WebAssembly]
const result = TimeEffects.createPixelMotionBlur(options);
```

```csharp [C#]
var result = TimeEffects.CreatePixelMotionBlur(shutterControl, shutterAngle, shutterSamples, vectorDetail);
```

```java [Java]
var result = TimeEffects.createPixelMotionBlur(shutterControl, shutterAngle, shutterSamples, vectorDetail);
```

```python [Python]
result = TimeEffects.create_pixel_motion_blur(shutterControl, shutterAngle, shutterSamples, vectorDetail)
```

```go [Go]
result, _, err := client.TimeEffects.CreatePixelMotionBlur(ctx, options.CreatePixelMotionBlurOptions{})
```

```rust [Rust]
let result = TimeEffects::create_pixel_motion_blur(CreatePixelMotionBlurOptions::default())?;
```

```cpp [C++]
auto result = TimeEffects::create_pixel_motion_blur(shutter_control, shutter_angle, shutter_samples, vector_detail);
```

:::

**Parameters** (the fields of `CreatePixelMotionBlurOptions`)

| Name                                                                                                                 | Type                | Required | Description                                |
| -------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `shutterAngle` (TypeScript, WebAssembly, Java, Python) · `ShutterAngle` (C#, Go) · `shutter_angle` (Rust, C++)       | `number` \| `null`  |          | Shutter Angle [range 0..720].              |
| `shutterControl` (TypeScript, WebAssembly, Java, Python) · `ShutterControl` (C#, Go) · `shutter_control` (Rust, C++) | `integer` \| `null` |          | Shutter Control (0: Automatic, 1: Manual). |
| `shutterSamples` (TypeScript, WebAssembly, Java, Python) · `ShutterSamples` (C#, Go) · `shutter_samples` (Rust, C++) | `number` \| `null`  |          | Shutter Samples [range 1..64].             |
| `vectorDetail` (TypeScript, WebAssembly, Java, Python) · `VectorDetail` (C#, Go) · `vector_detail` (Rust, C++)       | `number` \| `null`  |          | Vector Detail [range 0..100].              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPosterizeTime {#createPosterizeTime}

Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TimeEffects.createPosterizeTime(frameRate);
```

```ts [WebAssembly]
const result = TimeEffects.createPosterizeTime(options);
```

```csharp [C#]
var result = TimeEffects.CreatePosterizeTime(frameRate);
```

```java [Java]
var result = TimeEffects.createPosterizeTime(frameRate);
```

```python [Python]
result = TimeEffects.create_posterize_time(frameRate)
```

```go [Go]
result, _, err := client.TimeEffects.CreatePosterizeTime(ctx, options.CreatePosterizeTimeOptions{})
```

```rust [Rust]
let result = TimeEffects::create_posterize_time(CreatePosterizeTimeOptions::default())?;
```

```cpp [C++]
auto result = TimeEffects::create_posterize_time(frame_rate);
```

:::

**Parameters** (the fields of `CreatePosterizeTimeOptions`)

| Name                                                                                                  | Type               | Required | Description                 |
| ----------------------------------------------------------------------------------------------------- | ------------------ | -------- | --------------------------- |
| `frameRate` (TypeScript, WebAssembly, Java, Python) · `FrameRate` (C#, Go) · `frame_rate` (Rust, C++) | `number` \| `null` |          | Frame Rate [range 0.1..99]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTemporalBlend {#createTemporalBlend}

Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TimeEffects.createTemporalBlend(forwardSteps, backwardSteps, nativeMotionBlur);
```

```ts [WebAssembly]
const result = TimeEffects.createTemporalBlend(options);
```

```csharp [C#]
var result = TimeEffects.CreateTemporalBlend(forwardSteps, backwardSteps, nativeMotionBlur);
```

```java [Java]
var result = TimeEffects.createTemporalBlend(forwardSteps, backwardSteps, nativeMotionBlur);
```

```python [Python]
result = TimeEffects.create_temporal_blend(forwardSteps, backwardSteps, nativeMotionBlur)
```

```go [Go]
result, _, err := client.TimeEffects.CreateTemporalBlend(ctx, options.CreateTemporalBlendOptions{})
```

```rust [Rust]
let result = TimeEffects::create_temporal_blend(CreateTemporalBlendOptions::default())?;
```

```cpp [C++]
auto result = TimeEffects::create_temporal_blend(forward_steps, backward_steps, native_motion_blur);
```

:::

**Parameters** (the fields of `CreateTemporalBlendOptions`)

| Name                                                                                                                        | Type                | Required | Description                         |
| --------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------- |
| `backwardSteps` (TypeScript, WebAssembly, Java, Python) · `BackwardSteps` (C#, Go) · `backward_steps` (Rust, C++)           | `number` \| `null`  |          | Backward Steps [range 0..45].       |
| `forwardSteps` (TypeScript, WebAssembly, Java, Python) · `ForwardSteps` (C#, Go) · `forward_steps` (Rust, C++)              | `number` \| `null`  |          | Forward Steps [range 0..45].        |
| `nativeMotionBlur` (TypeScript, WebAssembly, Java, Python) · `NativeMotionBlur` (C#, Go) · `native_motion_blur` (Rust, C++) | `integer` \| `null` |          | Native Motion Blur (0: Off, 1: On). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTemporalMotionBlur {#createTemporalMotionBlur}

Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TimeEffects.createTemporalMotionBlur(
    motionBlurLevels,
    overrideShutterAngle,
    shutterAngle,
    shutterPhase,
    nativeMotionBlur
);
```

```ts [WebAssembly]
const result = TimeEffects.createTemporalMotionBlur(options);
```

```csharp [C#]
var result = TimeEffects.CreateTemporalMotionBlur(motionBlurLevels, overrideShutterAngle, shutterAngle, shutterPhase, nativeMotionBlur);
```

```java [Java]
var result = TimeEffects.createTemporalMotionBlur(motionBlurLevels, overrideShutterAngle, shutterAngle, shutterPhase, nativeMotionBlur);
```

```python [Python]
result = TimeEffects.create_temporal_motion_blur(motionBlurLevels, overrideShutterAngle, shutterAngle, shutterPhase, nativeMotionBlur)
```

```go [Go]
result, _, err := client.TimeEffects.CreateTemporalMotionBlur(ctx, options.CreateTemporalMotionBlurOptions{})
```

```rust [Rust]
let result = TimeEffects::create_temporal_motion_blur(CreateTemporalMotionBlurOptions::default())?;
```

```cpp [C++]
auto result = TimeEffects::create_temporal_motion_blur(motion_blur_levels, override_shutter_angle, shutter_angle, shutter_phase, native_motion_blur);
```

:::

**Parameters** (the fields of `CreateTemporalMotionBlurOptions`)

| Name                                                                                                                                    | Type                | Required | Description                         |
| --------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------- |
| `motionBlurLevels` (TypeScript, WebAssembly, Java, Python) · `MotionBlurLevels` (C#, Go) · `motion_blur_levels` (Rust, C++)             | `number` \| `null`  |          | Motion Blur Levels [range 2..64].   |
| `nativeMotionBlur` (TypeScript, WebAssembly, Java, Python) · `NativeMotionBlur` (C#, Go) · `native_motion_blur` (Rust, C++)             | `integer` \| `null` |          | Native Motion Blur (0: Off, 1: On). |
| `overrideShutterAngle` (TypeScript, WebAssembly, Java, Python) · `OverrideShutterAngle` (C#, Go) · `override_shutter_angle` (Rust, C++) | `boolean` \| `null` |          | Override Shutter Angle.             |
| `shutterAngle` (TypeScript, WebAssembly, Java, Python) · `ShutterAngle` (C#, Go) · `shutter_angle` (Rust, C++)                          | `number` \| `null`  |          | Shutter Angle [range 0..3600].      |
| `shutterPhase` (TypeScript, WebAssembly, Java, Python) · `ShutterPhase` (C#, Go) · `shutter_phase` (Rust, C++)                          | `number` \| `null`  |          | Shutter Phase [range -3600..3600].  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTimeDifference {#createTimeDifference}

Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TimeEffects.createTimeDifference(
    targetLayer,
    timeOffset,
    contrast,
    absoluteDifference,
    alphaChannel
);
```

```ts [WebAssembly]
const result = TimeEffects.createTimeDifference(options);
```

```csharp [C#]
var result = TimeEffects.CreateTimeDifference(targetLayer, timeOffset, contrast, absoluteDifference, alphaChannel);
```

```java [Java]
var result = TimeEffects.createTimeDifference(targetLayer, timeOffset, contrast, absoluteDifference, alphaChannel);
```

```python [Python]
result = TimeEffects.create_time_difference(targetLayer, timeOffset, contrast, absoluteDifference, alphaChannel)
```

```go [Go]
result, _, err := client.TimeEffects.CreateTimeDifference(ctx, options.CreateTimeDifferenceOptions{})
```

```rust [Rust]
let result = TimeEffects::create_time_difference(CreateTimeDifferenceOptions::default())?;
```

```cpp [C++]
auto result = TimeEffects::create_time_difference(target_layer, time_offset, contrast, absolute_difference, alpha_channel);
```

:::

**Parameters** (the fields of `CreateTimeDifferenceOptions`)

| Name                                                                                                                             | Type                | Required | Description                                                                                                                                                    |
| -------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `absoluteDifference` (TypeScript, WebAssembly, Java, Python) · `AbsoluteDifference` (C#, Go) · `absolute_difference` (Rust, C++) | `boolean` \| `null` |          | Absolute Difference.                                                                                                                                           |
| `alphaChannel` (TypeScript, WebAssembly, Java, Python) · `AlphaChannel` (C#, Go) · `alpha_channel` (Rust, C++)                   | `integer` \| `null` |          | Alpha Channel (0: Original, 1: Target, 2: Blend, 3: Max, 4: Full On, 5: Lightness Of Result, 6: Max Of Result, 7: Alpha Difference, 8: Alpha Difference Only). |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                                              | `number` \| `null`  |          | Contrast [range 0..100].                                                                                                                                       |
| `targetLayer` (TypeScript, WebAssembly, Java, Python) · `TargetLayer` (C#, Go) · `target_layer` (Rust, C++)                      | `integer` \| `null` |          | Target.                                                                                                                                                        |
| `timeOffset` (TypeScript, WebAssembly, Java, Python) · `TimeOffset` (C#, Go) · `time_offset` (Rust, C++)                         | `number` \| `null`  |          | Time Offset (sec) [range -30..30].                                                                                                                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTimeDisplacement {#createTimeDisplacement}

Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TimeEffects.createTimeDisplacement(
    displacementMapLayer,
    maxDisplacementTime,
    timeResolution,
    stretchMap
);
```

```ts [WebAssembly]
const result = TimeEffects.createTimeDisplacement(options);
```

```csharp [C#]
var result = TimeEffects.CreateTimeDisplacement(displacementMapLayer, maxDisplacementTime, timeResolution, stretchMap);
```

```java [Java]
var result = TimeEffects.createTimeDisplacement(displacementMapLayer, maxDisplacementTime, timeResolution, stretchMap);
```

```python [Python]
result = TimeEffects.create_time_displacement(displacementMapLayer, maxDisplacementTime, timeResolution, stretchMap)
```

```go [Go]
result, _, err := client.TimeEffects.CreateTimeDisplacement(ctx, options.CreateTimeDisplacementOptions{})
```

```rust [Rust]
let result = TimeEffects::create_time_displacement(CreateTimeDisplacementOptions::default())?;
```

```cpp [C++]
auto result = TimeEffects::create_time_displacement(displacement_map_layer, max_displacement_time, time_resolution, stretch_map);
```

:::

**Parameters** (the fields of `CreateTimeDisplacementOptions`)

| Name                                                                                                                                    | Type                | Required | Description                                  |
| --------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------- |
| `displacementMapLayer` (TypeScript, WebAssembly, Java, Python) · `DisplacementMapLayer` (C#, Go) · `displacement_map_layer` (Rust, C++) | `integer` \| `null` |          | Time Displacement Layer.                     |
| `maxDisplacementTime` (TypeScript, WebAssembly, Java, Python) · `MaxDisplacementTime` (C#, Go) · `max_displacement_time` (Rust, C++)    | `number` \| `null`  |          | Max Displacement Time (sec) [range -30..30]. |
| `stretchMap` (TypeScript, WebAssembly, Java, Python) · `StretchMap` (C#, Go) · `stretch_map` (Rust, C++)                                | `boolean` \| `null` |          | Stretch Map To Fit.                          |
| `timeResolution` (TypeScript, WebAssembly, Java, Python) · `TimeResolution` (C#, Go) · `time_resolution` (Rust, C++)                    | `number` \| `null`  |          | Time Resolution (fps) [range 1..999].        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTimewarp {#createTimewarp}

Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TimeEffects.createTimewarp(
    method,
    adjustTimeBy,
    speed,
    sourceFrame,
    tuningVectorDetail,
    tuningSmoothingGlobalSmoothness,
    tuningSmoothingLocalSmoothness,
    tuningSmoothingSmoothingIterations,
    tuningBuildFromOneImage,
    tuningCorrectLuminanceChanges,
    tuningFiltering,
    tuningErrorThreshold,
    tuningBlockSize,
    tuningWeightingRedWeighting,
    tuningWeightingGreenWeighting,
    tuningWeightingBlueWeighting,
    motionBlurEnableMotionBlur,
    motionBlurShutterControl,
    motionBlurShutterAngle,
    motionBlurShutterSamples,
    matteLayer,
    matteChannel,
    warpLayer,
    show,
    sourceCropsLeftCrop,
    sourceCropsRightCrop,
    sourceCropsBottomCrop,
    sourceCropsTopCrop
);
```

```ts [WebAssembly]
const result = TimeEffects.createTimewarp(options);
```

```csharp [C#]
var result = TimeEffects.CreateTimewarp(method, adjustTimeBy, speed, sourceFrame, tuningVectorDetail, tuningSmoothingGlobalSmoothness, tuningSmoothingLocalSmoothness, tuningSmoothingSmoothingIterations, tuningBuildFromOneImage, tuningCorrectLuminanceChanges, tuningFiltering, tuningErrorThreshold, tuningBlockSize, tuningWeightingRedWeighting, tuningWeightingGreenWeighting, tuningWeightingBlueWeighting, motionBlurEnableMotionBlur, motionBlurShutterControl, motionBlurShutterAngle, motionBlurShutterSamples, matteLayer, matteChannel, warpLayer, show, sourceCropsLeftCrop, sourceCropsRightCrop, sourceCropsBottomCrop, sourceCropsTopCrop);
```

```java [Java]
var result = TimeEffects.createTimewarp(method, adjustTimeBy, speed, sourceFrame, tuningVectorDetail, tuningSmoothingGlobalSmoothness, tuningSmoothingLocalSmoothness, tuningSmoothingSmoothingIterations, tuningBuildFromOneImage, tuningCorrectLuminanceChanges, tuningFiltering, tuningErrorThreshold, tuningBlockSize, tuningWeightingRedWeighting, tuningWeightingGreenWeighting, tuningWeightingBlueWeighting, motionBlurEnableMotionBlur, motionBlurShutterControl, motionBlurShutterAngle, motionBlurShutterSamples, matteLayer, matteChannel, warpLayer, show, sourceCropsLeftCrop, sourceCropsRightCrop, sourceCropsBottomCrop, sourceCropsTopCrop);
```

```python [Python]
result = TimeEffects.create_timewarp(method, adjustTimeBy, speed, sourceFrame, tuningVectorDetail, tuningSmoothingGlobalSmoothness, tuningSmoothingLocalSmoothness, tuningSmoothingSmoothingIterations, tuningBuildFromOneImage, tuningCorrectLuminanceChanges, tuningFiltering, tuningErrorThreshold, tuningBlockSize, tuningWeightingRedWeighting, tuningWeightingGreenWeighting, tuningWeightingBlueWeighting, motionBlurEnableMotionBlur, motionBlurShutterControl, motionBlurShutterAngle, motionBlurShutterSamples, matteLayer, matteChannel, warpLayer, show, sourceCropsLeftCrop, sourceCropsRightCrop, sourceCropsBottomCrop, sourceCropsTopCrop)
```

```go [Go]
result, _, err := client.TimeEffects.CreateTimewarp(ctx, options.CreateTimewarpOptions{})
```

```rust [Rust]
let result = TimeEffects::create_timewarp(CreateTimewarpOptions::default())?;
```

```cpp [C++]
auto result = TimeEffects::create_timewarp(method, adjust_time_by, speed, source_frame, tuning_vector_detail, tuning_smoothing_global_smoothness, tuning_smoothing_local_smoothness, tuning_smoothing_smoothing_iterations, tuning_build_from_one_image, tuning_correct_luminance_changes, tuning_filtering, tuning_error_threshold, tuning_block_size, tuning_weighting_red_weighting, tuning_weighting_green_weighting, tuning_weighting_blue_weighting, motion_blur_enable_motion_blur, motion_blur_shutter_control, motion_blur_shutter_angle, motion_blur_shutter_samples, matte_layer, matte_channel, warp_layer, show, source_crops_left_crop, source_crops_right_crop, source_crops_bottom_crop, source_crops_top_crop);
```

:::

**Parameters** (the fields of `CreateTimewarpOptions`)

| Name                                                                                                                                                                               | Type                | Required | Description                                                                       |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------------------------- |
| `adjustTimeBy` (TypeScript, WebAssembly, Java, Python) · `AdjustTimeBy` (C#, Go) · `adjust_time_by` (Rust, C++)                                                                    | `integer` \| `null` |          | Adjust Time By (0: Speed, 1: Source Frame).                                       |
| `matteChannel` (TypeScript, WebAssembly, Java, Python) · `MatteChannel` (C#, Go) · `matte_channel` (Rust, C++)                                                                     | `integer` \| `null` |          | Matte Channel (0: Alpha, 1: Inverted Alpha, 2: Luminance, 3: Inverted Luminance). |
| `matteLayer` (TypeScript, WebAssembly, Java, Python) · `MatteLayer` (C#, Go) · `matte_layer` (Rust, C++)                                                                           | `integer` \| `null` |          | Matte Layer.                                                                      |
| `method` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Method` (C#, Go)                                                                                                    | `integer` \| `null` |          | Method (0: Whole Frames, 1: Frame Mix, 2: Pixel Motion).                          |
| `motionBlurEnableMotionBlur` (TypeScript, WebAssembly, Java, Python) · `MotionBlurEnableMotionBlur` (C#, Go) · `motion_blur_enable_motion_blur` (Rust, C++)                        | `boolean` \| `null` |          | Enable Motion Blur.                                                               |
| `motionBlurShutterAngle` (TypeScript, WebAssembly, Java, Python) · `MotionBlurShutterAngle` (C#, Go) · `motion_blur_shutter_angle` (Rust, C++)                                     | `number` \| `null`  |          | Shutter Angle [range 0..720].                                                     |
| `motionBlurShutterControl` (TypeScript, WebAssembly, Java, Python) · `MotionBlurShutterControl` (C#, Go) · `motion_blur_shutter_control` (Rust, C++)                               | `integer` \| `null` |          | Shutter Control (0: Automatic, 1: Manual).                                        |
| `motionBlurShutterSamples` (TypeScript, WebAssembly, Java, Python) · `MotionBlurShutterSamples` (C#, Go) · `motion_blur_shutter_samples` (Rust, C++)                               | `number` \| `null`  |          | Shutter Samples [range 1..64].                                                    |
| `show` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Show` (C#, Go)                                                                                                        | `integer` \| `null` |          | Show (0: Normal, 1: Foreground Only, 2: Background Only, 3: Matte).               |
| `sourceCropsBottomCrop` (TypeScript, WebAssembly, Java, Python) · `SourceCropsBottomCrop` (C#, Go) · `source_crops_bottom_crop` (Rust, C++)                                        | `number` \| `null`  |          | Bottom Crop [range 0..4000].                                                      |
| `sourceCropsLeftCrop` (TypeScript, WebAssembly, Java, Python) · `SourceCropsLeftCrop` (C#, Go) · `source_crops_left_crop` (Rust, C++)                                              | `number` \| `null`  |          | Left Crop [range 0..4000].                                                        |
| `sourceCropsRightCrop` (TypeScript, WebAssembly, Java, Python) · `SourceCropsRightCrop` (C#, Go) · `source_crops_right_crop` (Rust, C++)                                           | `number` \| `null`  |          | Right Crop [range 0..4000].                                                       |
| `sourceCropsTopCrop` (TypeScript, WebAssembly, Java, Python) · `SourceCropsTopCrop` (C#, Go) · `source_crops_top_crop` (Rust, C++)                                                 | `number` \| `null`  |          | Top Crop [range 0..4000].                                                         |
| `sourceFrame` (TypeScript, WebAssembly, Java, Python) · `SourceFrame` (C#, Go) · `source_frame` (Rust, C++)                                                                        | `number` \| `null`  |          | Source Frame [range -100000..100000].                                             |
| `speed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Speed` (C#, Go)                                                                                                      | `number` \| `null`  |          | Speed [range -10000..10000].                                                      |
| `tuningBlockSize` (TypeScript, WebAssembly, Java, Python) · `TuningBlockSize` (C#, Go) · `tuning_block_size` (Rust, C++)                                                           | `number` \| `null`  |          | Block Size [range 4..64].                                                         |
| `tuningBuildFromOneImage` (TypeScript, WebAssembly, Java, Python) · `TuningBuildFromOneImage` (C#, Go) · `tuning_build_from_one_image` (Rust, C++)                                 | `boolean` \| `null` |          | Build From One Image.                                                             |
| `tuningCorrectLuminanceChanges` (TypeScript, WebAssembly, Java, Python) · `TuningCorrectLuminanceChanges` (C#, Go) · `tuning_correct_luminance_changes` (Rust, C++)                | `boolean` \| `null` |          | Correct Luminance Changes.                                                        |
| `tuningErrorThreshold` (TypeScript, WebAssembly, Java, Python) · `TuningErrorThreshold` (C#, Go) · `tuning_error_threshold` (Rust, C++)                                            | `number` \| `null`  |          | Error Threshold [range 0..100].                                                   |
| `tuningFiltering` (TypeScript, WebAssembly, Java, Python) · `TuningFiltering` (C#, Go) · `tuning_filtering` (Rust, C++)                                                            | `integer` \| `null` |          | Filtering (0: Normal, 1: Extreme).                                                |
| `tuningSmoothingGlobalSmoothness` (TypeScript, WebAssembly, Java, Python) · `TuningSmoothingGlobalSmoothness` (C#, Go) · `tuning_smoothing_global_smoothness` (Rust, C++)          | `number` \| `null`  |          | Global Smoothness [range 0..1].                                                   |
| `tuningSmoothingLocalSmoothness` (TypeScript, WebAssembly, Java, Python) · `TuningSmoothingLocalSmoothness` (C#, Go) · `tuning_smoothing_local_smoothness` (Rust, C++)             | `number` \| `null`  |          | Local Smoothness [range 0..1].                                                    |
| `tuningSmoothingSmoothingIterations` (TypeScript, WebAssembly, Java, Python) · `TuningSmoothingSmoothingIterations` (C#, Go) · `tuning_smoothing_smoothing_iterations` (Rust, C++) | `number` \| `null`  |          | Smoothing Iterations [range 0..200].                                              |
| `tuningVectorDetail` (TypeScript, WebAssembly, Java, Python) · `TuningVectorDetail` (C#, Go) · `tuning_vector_detail` (Rust, C++)                                                  | `number` \| `null`  |          | Vector Detail [range 0..100].                                                     |
| `tuningWeightingBlueWeighting` (TypeScript, WebAssembly, Java, Python) · `TuningWeightingBlueWeighting` (C#, Go) · `tuning_weighting_blue_weighting` (Rust, C++)                   | `number` \| `null`  |          | Blue Weighting [range 0..1].                                                      |
| `tuningWeightingGreenWeighting` (TypeScript, WebAssembly, Java, Python) · `TuningWeightingGreenWeighting` (C#, Go) · `tuning_weighting_green_weighting` (Rust, C++)                | `number` \| `null`  |          | Green Weighting [range 0..1].                                                     |
| `tuningWeightingRedWeighting` (TypeScript, WebAssembly, Java, Python) · `TuningWeightingRedWeighting` (C#, Go) · `tuning_weighting_red_weighting` (Rust, C++)                      | `number` \| `null`  |          | Red Weighting [range 0..1].                                                       |
| `warpLayer` (TypeScript, WebAssembly, Java, Python) · `WarpLayer` (C#, Go) · `warp_layer` (Rust, C++)                                                                              | `integer` \| `null` |          | Warp Layer.                                                                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
