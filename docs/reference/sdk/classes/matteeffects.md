---
title: MatteEffects
outline: [2]
---

# MatteEffects

A library class: its methods are called on the class itself.

| Method                                                  | Summary                                                                                                       |
| ------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| [createMatteChoker](#createMatteChoker)                 | Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.             |
| [createObjectMatte](#createObjectMatte)                 | Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.             |
| [createRefineHardMatte](#createRefineHardMatte)         | Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.        |
| [createRefineSoftMatte](#createRefineSoftMatte)         | Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.        |
| [createRotoBrushRefineEdge](#createRotoBrushRefineEdge) | Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults. |
| [createSimpleChoker](#createSimpleChoker)               | Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.            |
| [createTrackedShapeMatte](#createTrackedShapeMatte)     | Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.      |

## createMatteChoker {#createMatteChoker}

Create a configured `Matte Choker` Matte effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = MatteEffects.createMatteChoker(
    geometricSoftness1,
    choke1,
    grayLevelSoftness1,
    geometricSoftness2,
    choke2,
    grayLevelSoftness2,
    iterations
);
```

```ts [WebAssembly]
const result = MatteEffects.createMatteChoker(options);
```

```csharp [C#]
var result = MatteEffects.CreateMatteChoker(geometricSoftness1, choke1, grayLevelSoftness1, geometricSoftness2, choke2, grayLevelSoftness2, iterations);
```

```java [Java]
var result = MatteEffects.createMatteChoker(geometricSoftness1, choke1, grayLevelSoftness1, geometricSoftness2, choke2, grayLevelSoftness2, iterations);
```

```python [Python]
result = MatteEffects.create_matte_choker(geometricSoftness1, choke1, grayLevelSoftness1, geometricSoftness2, choke2, grayLevelSoftness2, iterations)
```

```go [Go]
result, _, err := client.MatteEffects.CreateMatteChoker(ctx, options.CreateMatteChokerOptions{})
```

```rust [Rust]
let result = MatteEffects::create_matte_choker(CreateMatteChokerOptions::default())?;
```

```cpp [C++]
auto result = MatteEffects::create_matte_choker(geometric_softness1, choke1, gray_level_softness1, geometric_softness2, choke2, gray_level_softness2, iterations);
```

:::

**Parameters** (the fields of `CreateMatteChokerOptions`)

| Name                                                                                                                              | Type               | Required | Description                           |
| --------------------------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------- |
| `choke1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Choke1` (C#, Go)                                                   | `number` \| `null` |          | Choke 1 [range -127..127].            |
| `choke2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Choke2` (C#, Go)                                                   | `number` \| `null` |          | Choke 2 [range -127..127].            |
| `geometricSoftness1` (TypeScript, WebAssembly, Java, Python) · `GeometricSoftness1` (C#, Go) · `geometric_softness1` (Rust, C++)  | `number` \| `null` |          | Geometric Softness 1 [range 0..1000]. |
| `geometricSoftness2` (TypeScript, WebAssembly, Java, Python) · `GeometricSoftness2` (C#, Go) · `geometric_softness2` (Rust, C++)  | `number` \| `null` |          | Geometric Softness 2 [range 0..1000]. |
| `grayLevelSoftness1` (TypeScript, WebAssembly, Java, Python) · `GrayLevelSoftness1` (C#, Go) · `gray_level_softness1` (Rust, C++) | `number` \| `null` |          | Gray Level Softness 1 [range 0..100]. |
| `grayLevelSoftness2` (TypeScript, WebAssembly, Java, Python) · `GrayLevelSoftness2` (C#, Go) · `gray_level_softness2` (Rust, C++) | `number` \| `null` |          | Gray Level Softness 2 [range 0..100]. |
| `iterations` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Iterations` (C#, Go)                                           | `number` \| `null` |          | Iterations [range 1..100].            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createObjectMatte {#createObjectMatte}

Create a configured `Object Matte` Matte effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = MatteEffects.createObjectMatte(
    objectPoint,
    useBox,
    boxTopLeft,
    boxBottomRight,
    objectTrackingTrackObject,
    objectTrackingReferenceFrame,
    objectTrackingFramesBefore,
    objectTrackingFramesAfter,
    objectMatteFeather,
    objectMatteContrast,
    objectMatteShiftEdge,
    invert,
    view
);
```

```ts [WebAssembly]
const result = MatteEffects.createObjectMatte(options);
```

```csharp [C#]
var result = MatteEffects.CreateObjectMatte(objectPoint, useBox, boxTopLeft, boxBottomRight, objectTrackingTrackObject, objectTrackingReferenceFrame, objectTrackingFramesBefore, objectTrackingFramesAfter, objectMatteFeather, objectMatteContrast, objectMatteShiftEdge, invert, view);
```

```java [Java]
var result = MatteEffects.createObjectMatte(objectPoint, useBox, boxTopLeft, boxBottomRight, objectTrackingTrackObject, objectTrackingReferenceFrame, objectTrackingFramesBefore, objectTrackingFramesAfter, objectMatteFeather, objectMatteContrast, objectMatteShiftEdge, invert, view);
```

```python [Python]
result = MatteEffects.create_object_matte(objectPoint, useBox, boxTopLeft, boxBottomRight, objectTrackingTrackObject, objectTrackingReferenceFrame, objectTrackingFramesBefore, objectTrackingFramesAfter, objectMatteFeather, objectMatteContrast, objectMatteShiftEdge, invert, view)
```

```go [Go]
result, _, err := client.MatteEffects.CreateObjectMatte(ctx, options.CreateObjectMatteOptions{})
```

```rust [Rust]
let result = MatteEffects::create_object_matte(CreateObjectMatteOptions::default())?;
```

```cpp [C++]
auto result = MatteEffects::create_object_matte(object_point, use_box, box_top_left, box_bottom_right, object_tracking_track_object, object_tracking_reference_frame, object_tracking_frames_before, object_tracking_frames_after, object_matte_feather, object_matte_contrast, object_matte_shift_edge, invert, view);
```

:::

**Parameters** (the fields of `CreateObjectMatteOptions`)

| Name                                                                                                                                                             | Type                                                 | Required | Description                       |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------- |
| `boxBottomRight` (TypeScript, WebAssembly, Java, Python) · `BoxBottomRight` (C#, Go) · `box_bottom_right` (Rust, C++)                                            | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Box Bottom Right.                 |
| `boxTopLeft` (TypeScript, WebAssembly, Java, Python) · `BoxTopLeft` (C#, Go) · `box_top_left` (Rust, C++)                                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Box Top Left.                     |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                                                                  | `boolean` \| `null`                                  |          | Invert.                           |
| `objectMatteContrast` (TypeScript, WebAssembly, Java, Python) · `ObjectMatteContrast` (C#, Go) · `object_matte_contrast` (Rust, C++)                             | `number` \| `null`                                   |          | Contrast [range 0..100].          |
| `objectMatteFeather` (TypeScript, WebAssembly, Java, Python) · `ObjectMatteFeather` (C#, Go) · `object_matte_feather` (Rust, C++)                                | `number` \| `null`                                   |          | Feather [range 0..100].           |
| `objectMatteShiftEdge` (TypeScript, WebAssembly, Java, Python) · `ObjectMatteShiftEdge` (C#, Go) · `object_matte_shift_edge` (Rust, C++)                         | `number` \| `null`                                   |          | Shift Edge [range -100..100].     |
| `objectPoint` (TypeScript, WebAssembly, Java, Python) · `ObjectPoint` (C#, Go) · `object_point` (Rust, C++)                                                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Object Point.                     |
| `objectTrackingFramesAfter` (TypeScript, WebAssembly, Java, Python) · `ObjectTrackingFramesAfter` (C#, Go) · `object_tracking_frames_after` (Rust, C++)          | `number` \| `null`                                   |          | Frames After [range 0..600].      |
| `objectTrackingFramesBefore` (TypeScript, WebAssembly, Java, Python) · `ObjectTrackingFramesBefore` (C#, Go) · `object_tracking_frames_before` (Rust, C++)       | `number` \| `null`                                   |          | Frames Before [range 0..600].     |
| `objectTrackingReferenceFrame` (TypeScript, WebAssembly, Java, Python) · `ObjectTrackingReferenceFrame` (C#, Go) · `object_tracking_reference_frame` (Rust, C++) | `number` \| `null`                                   |          | Reference Frame.                  |
| `objectTrackingTrackObject` (TypeScript, WebAssembly, Java, Python) · `ObjectTrackingTrackObject` (C#, Go) · `object_tracking_track_object` (Rust, C++)          | `boolean` \| `null`                                  |          | Track Object.                     |
| `useBox` (TypeScript, WebAssembly, Java, Python) · `UseBox` (C#, Go) · `use_box` (Rust, C++)                                                                     | `boolean` \| `null`                                  |          | Use Box.                          |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                                                      | `integer` \| `null`                                  |          | View (0: Final Output, 1: Matte). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRefineHardMatte {#createRefineHardMatte}

Create a configured `Refine Hard Matte` Matte effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = MatteEffects.createRefineHardMatte(
    smooth,
    feather,
    choke,
    reduceChatter,
    useMotionBlur,
    motionBlurMotionBlurSamples,
    motionBlurShutterAngle,
    motionBlurHigherQuality,
    decontaminate,
    decontaminationAmount,
    extendWhereSmoothed,
    increaseDecontaminationRadius,
    viewDecontaminationMap,
    radius,
    alphaContrast,
    invert
);
```

```ts [WebAssembly]
const result = MatteEffects.createRefineHardMatte(options);
```

```csharp [C#]
var result = MatteEffects.CreateRefineHardMatte(smooth, feather, choke, reduceChatter, useMotionBlur, motionBlurMotionBlurSamples, motionBlurShutterAngle, motionBlurHigherQuality, decontaminate, decontaminationAmount, extendWhereSmoothed, increaseDecontaminationRadius, viewDecontaminationMap, radius, alphaContrast, invert);
```

```java [Java]
var result = MatteEffects.createRefineHardMatte(smooth, feather, choke, reduceChatter, useMotionBlur, motionBlurMotionBlurSamples, motionBlurShutterAngle, motionBlurHigherQuality, decontaminate, decontaminationAmount, extendWhereSmoothed, increaseDecontaminationRadius, viewDecontaminationMap, radius, alphaContrast, invert);
```

```python [Python]
result = MatteEffects.create_refine_hard_matte(smooth, feather, choke, reduceChatter, useMotionBlur, motionBlurMotionBlurSamples, motionBlurShutterAngle, motionBlurHigherQuality, decontaminate, decontaminationAmount, extendWhereSmoothed, increaseDecontaminationRadius, viewDecontaminationMap, radius, alphaContrast, invert)
```

```go [Go]
result, _, err := client.MatteEffects.CreateRefineHardMatte(ctx, options.CreateRefineHardMatteOptions{})
```

```rust [Rust]
let result = MatteEffects::create_refine_hard_matte(CreateRefineHardMatteOptions::default())?;
```

```cpp [C++]
auto result = MatteEffects::create_refine_hard_matte(smooth, feather, choke, reduce_chatter, use_motion_blur, motion_blur_motion_blur_samples, motion_blur_shutter_angle, motion_blur_higher_quality, decontaminate, decontamination_amount, extend_where_smoothed, increase_decontamination_radius, view_decontamination_map, radius, alpha_contrast, invert);
```

:::

**Parameters** (the fields of `CreateRefineHardMatteOptions`)

| Name                                                                                                                                                               | Type                | Required | Description                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ----------------------------------------------- |
| `alphaContrast` (TypeScript, WebAssembly, Java, Python) · `AlphaContrast` (C#, Go) · `alpha_contrast` (Rust, C++)                                                  | `number` \| `null`  |          | Alpha Contrast [range 100..1000].               |
| `choke` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Choke` (C#, Go)                                                                                      | `number` \| `null`  |          | Choke [range -100..100].                        |
| `decontaminate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decontaminate` (C#, Go)                                                                      | `boolean` \| `null` |          | Decontaminate Edge Colors.                      |
| `decontaminationAmount` (TypeScript, WebAssembly, Java, Python) · `DecontaminationAmount` (C#, Go) · `decontamination_amount` (Rust, C++)                          | `number` \| `null`  |          | Decontamination Amount [range 0..100].          |
| `extendWhereSmoothed` (TypeScript, WebAssembly, Java, Python) · `ExtendWhereSmoothed` (C#, Go) · `extend_where_smoothed` (Rust, C++)                               | `boolean` \| `null` |          | Extend Where Smoothed.                          |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                                                                                  | `number` \| `null`  |          | Feather [range 0..100].                         |
| `increaseDecontaminationRadius` (TypeScript, WebAssembly, Java, Python) · `IncreaseDecontaminationRadius` (C#, Go) · `increase_decontamination_radius` (Rust, C++) | `number` \| `null`  |          | Increase Decontamination Radius [range 0..100]. |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                                                                    | `boolean` \| `null` |          | Invert.                                         |
| `motionBlurHigherQuality` (TypeScript, WebAssembly, Java, Python) · `MotionBlurHigherQuality` (C#, Go) · `motion_blur_higher_quality` (Rust, C++)                  | `boolean` \| `null` |          | Higher Quality.                                 |
| `motionBlurMotionBlurSamples` (TypeScript, WebAssembly, Java, Python) · `MotionBlurMotionBlurSamples` (C#, Go) · `motion_blur_motion_blur_samples` (Rust, C++)     | `number` \| `null`  |          | Motion Blur Samples [range 1..64].              |
| `motionBlurShutterAngle` (TypeScript, WebAssembly, Java, Python) · `MotionBlurShutterAngle` (C#, Go) · `motion_blur_shutter_angle` (Rust, C++)                     | `number` \| `null`  |          | Shutter Angle [range 0..720].                   |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                                                                    | `number` \| `null`  |          | Additional Edge Radius [range 1..200].          |
| `reduceChatter` (TypeScript, WebAssembly, Java, Python) · `ReduceChatter` (C#, Go) · `reduce_chatter` (Rust, C++)                                                  | `number` \| `null`  |          | Reduce Chatter [range 0..100].                  |
| `smooth` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smooth` (C#, Go)                                                                                    | `number` \| `null`  |          | Smooth [range 0..100].                          |
| `useMotionBlur` (TypeScript, WebAssembly, Java, Python) · `UseMotionBlur` (C#, Go) · `use_motion_blur` (Rust, C++)                                                 | `boolean` \| `null` |          | Use Motion Blur.                                |
| `viewDecontaminationMap` (TypeScript, WebAssembly, Java, Python) · `ViewDecontaminationMap` (C#, Go) · `view_decontamination_map` (Rust, C++)                      | `boolean` \| `null` |          | View Decontamination Map.                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRefineSoftMatte {#createRefineSoftMatte}

Create a configured `Refine Soft Matte` Matte effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = MatteEffects.createRefineSoftMatte(
    calculateEdgeDetails,
    radius,
    viewEdgeRegion,
    smooth,
    feather,
    contrast,
    shiftEdge,
    chatterReduction,
    reduceChatter,
    useMotionBlur,
    motionBlurMotionBlurSamples,
    motionBlurShutterAngle,
    motionBlurHigherQuality,
    decontaminate,
    decontaminationDecontaminationAmount,
    decontaminationExtendWhereSmoothed,
    decontaminationIncreaseDecontaminationRadius,
    decontaminationViewDecontaminationMap,
    invert
);
```

```ts [WebAssembly]
const result = MatteEffects.createRefineSoftMatte(options);
```

```csharp [C#]
var result = MatteEffects.CreateRefineSoftMatte(calculateEdgeDetails, radius, viewEdgeRegion, smooth, feather, contrast, shiftEdge, chatterReduction, reduceChatter, useMotionBlur, motionBlurMotionBlurSamples, motionBlurShutterAngle, motionBlurHigherQuality, decontaminate, decontaminationDecontaminationAmount, decontaminationExtendWhereSmoothed, decontaminationIncreaseDecontaminationRadius, decontaminationViewDecontaminationMap, invert);
```

```java [Java]
var result = MatteEffects.createRefineSoftMatte(calculateEdgeDetails, radius, viewEdgeRegion, smooth, feather, contrast, shiftEdge, chatterReduction, reduceChatter, useMotionBlur, motionBlurMotionBlurSamples, motionBlurShutterAngle, motionBlurHigherQuality, decontaminate, decontaminationDecontaminationAmount, decontaminationExtendWhereSmoothed, decontaminationIncreaseDecontaminationRadius, decontaminationViewDecontaminationMap, invert);
```

```python [Python]
result = MatteEffects.create_refine_soft_matte(calculateEdgeDetails, radius, viewEdgeRegion, smooth, feather, contrast, shiftEdge, chatterReduction, reduceChatter, useMotionBlur, motionBlurMotionBlurSamples, motionBlurShutterAngle, motionBlurHigherQuality, decontaminate, decontaminationDecontaminationAmount, decontaminationExtendWhereSmoothed, decontaminationIncreaseDecontaminationRadius, decontaminationViewDecontaminationMap, invert)
```

```go [Go]
result, _, err := client.MatteEffects.CreateRefineSoftMatte(ctx, options.CreateRefineSoftMatteOptions{})
```

```rust [Rust]
let result = MatteEffects::create_refine_soft_matte(CreateRefineSoftMatteOptions::default())?;
```

```cpp [C++]
auto result = MatteEffects::create_refine_soft_matte(calculate_edge_details, radius, view_edge_region, smooth, feather, contrast, shift_edge, chatter_reduction, reduce_chatter, use_motion_blur, motion_blur_motion_blur_samples, motion_blur_shutter_angle, motion_blur_higher_quality, decontaminate, decontamination_decontamination_amount, decontamination_extend_where_smoothed, decontamination_increase_decontamination_radius, decontamination_view_decontamination_map, invert);
```

:::

**Parameters** (the fields of `CreateRefineSoftMatteOptions`)

| Name                                                                                                                                                                                                             | Type                | Required | Description                                     |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------- |
| `calculateEdgeDetails` (TypeScript, WebAssembly, Java, Python) · `CalculateEdgeDetails` (C#, Go) · `calculate_edge_details` (Rust, C++)                                                                          | `boolean` \| `null` |          | Calculate Edge Details.                         |
| `chatterReduction` (TypeScript, WebAssembly, Java, Python) · `ChatterReduction` (C#, Go) · `chatter_reduction` (Rust, C++)                                                                                       | `number` \| `null`  |          | Chatter Reduction [range 1..4].                 |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                                                                                                                              | `number` \| `null`  |          | Contrast [range 0..100].                        |
| `decontaminate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decontaminate` (C#, Go)                                                                                                                    | `boolean` \| `null` |          | Decontaminate Edge Colors.                      |
| `decontaminationDecontaminationAmount` (TypeScript, WebAssembly, Java, Python) · `DecontaminationDecontaminationAmount` (C#, Go) · `decontamination_decontamination_amount` (Rust, C++)                          | `number` \| `null`  |          | Decontamination Amount [range 0..100].          |
| `decontaminationExtendWhereSmoothed` (TypeScript, WebAssembly, Java, Python) · `DecontaminationExtendWhereSmoothed` (C#, Go) · `decontamination_extend_where_smoothed` (Rust, C++)                               | `boolean` \| `null` |          | Extend Where Smoothed.                          |
| `decontaminationIncreaseDecontaminationRadius` (TypeScript, WebAssembly, Java, Python) · `DecontaminationIncreaseDecontaminationRadius` (C#, Go) · `decontamination_increase_decontamination_radius` (Rust, C++) | `number` \| `null`  |          | Increase Decontamination Radius [range 0..100]. |
| `decontaminationViewDecontaminationMap` (TypeScript, WebAssembly, Java, Python) · `DecontaminationViewDecontaminationMap` (C#, Go) · `decontamination_view_decontamination_map` (Rust, C++)                      | `boolean` \| `null` |          | View Decontamination Map.                       |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                                                                                                                                | `number` \| `null`  |          | Feather [range 0..100].                         |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                                                                                                                  | `boolean` \| `null` |          | Invert.                                         |
| `motionBlurHigherQuality` (TypeScript, WebAssembly, Java, Python) · `MotionBlurHigherQuality` (C#, Go) · `motion_blur_higher_quality` (Rust, C++)                                                                | `boolean` \| `null` |          | Higher Quality.                                 |
| `motionBlurMotionBlurSamples` (TypeScript, WebAssembly, Java, Python) · `MotionBlurMotionBlurSamples` (C#, Go) · `motion_blur_motion_blur_samples` (Rust, C++)                                                   | `number` \| `null`  |          | Motion Blur Samples [range 1..64].              |
| `motionBlurShutterAngle` (TypeScript, WebAssembly, Java, Python) · `MotionBlurShutterAngle` (C#, Go) · `motion_blur_shutter_angle` (Rust, C++)                                                                   | `number` \| `null`  |          | Shutter Angle [range 0..720].                   |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                                                                                                                  | `number` \| `null`  |          | Additional Edge Radius [range 1..200].          |
| `reduceChatter` (TypeScript, WebAssembly, Java, Python) · `ReduceChatter` (C#, Go) · `reduce_chatter` (Rust, C++)                                                                                                | `number` \| `null`  |          | Reduce Chatter [range 0..100].                  |
| `shiftEdge` (TypeScript, WebAssembly, Java, Python) · `ShiftEdge` (C#, Go) · `shift_edge` (Rust, C++)                                                                                                            | `number` \| `null`  |          | Shift Edge [range -100..100].                   |
| `smooth` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smooth` (C#, Go)                                                                                                                                  | `number` \| `null`  |          | Smooth [range 0..100].                          |
| `useMotionBlur` (TypeScript, WebAssembly, Java, Python) · `UseMotionBlur` (C#, Go) · `use_motion_blur` (Rust, C++)                                                                                               | `boolean` \| `null` |          | Use Motion Blur.                                |
| `viewEdgeRegion` (TypeScript, WebAssembly, Java, Python) · `ViewEdgeRegion` (C#, Go) · `view_edge_region` (Rust, C++)                                                                                            | `boolean` \| `null` |          | View Edge Region.                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRotoBrushRefineEdge {#createRotoBrushRefineEdge}

Create a configured `Roto Brush & Refine Edge` Matte effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = MatteEffects.createRotoBrushRefineEdge(
    version,
    quality,
    rotoBrushPropagationSearchRadius,
    rotoBrushPropagationMotionThreshold,
    rotoBrushPropagationMotionDamping,
    rotoBrushPropagationViewSearchRegion,
    rotoBrushMatteFeather,
    rotoBrushMatteContrast,
    rotoBrushMatteShiftEdge,
    rotoBrushMatteReduceChatter,
    rotoBrushMatteObject,
    refineEdgeMatteSmooth,
    refineEdgeMatteFeather,
    refineEdgeMatteContrast,
    refineEdgeMatteShiftEdge,
    refineEdgeMatteReduceChatter,
    refineEdgeMatteUseMotionBlur,
    refineEdgeMatteMotionBlurMotionBlurSamples,
    refineEdgeMatteMotionBlurShutterAngle,
    refineEdgeMatteMotionBlurHigherQuality,
    refineEdgeMatteDecontaminateEdgeColors,
    refineEdgeMatteDecontaminationDecontaminationAmount,
    refineEdgeMatteDecontaminationExtendWhereSmoothed,
    refineEdgeMatteDecontaminationIncreaseDecontaminationRadius,
    refineEdgeMatteDecontaminationViewDecontaminationMap
);
```

```ts [WebAssembly]
const result = MatteEffects.createRotoBrushRefineEdge(options);
```

```csharp [C#]
var result = MatteEffects.CreateRotoBrushRefineEdge(version, quality, rotoBrushPropagationSearchRadius, rotoBrushPropagationMotionThreshold, rotoBrushPropagationMotionDamping, rotoBrushPropagationViewSearchRegion, rotoBrushMatteFeather, rotoBrushMatteContrast, rotoBrushMatteShiftEdge, rotoBrushMatteReduceChatter, rotoBrushMatteObject, refineEdgeMatteSmooth, refineEdgeMatteFeather, refineEdgeMatteContrast, refineEdgeMatteShiftEdge, refineEdgeMatteReduceChatter, refineEdgeMatteUseMotionBlur, refineEdgeMatteMotionBlurMotionBlurSamples, refineEdgeMatteMotionBlurShutterAngle, refineEdgeMatteMotionBlurHigherQuality, refineEdgeMatteDecontaminateEdgeColors, refineEdgeMatteDecontaminationDecontaminationAmount, refineEdgeMatteDecontaminationExtendWhereSmoothed, refineEdgeMatteDecontaminationIncreaseDecontaminationRadius, refineEdgeMatteDecontaminationViewDecontaminationMap);
```

```java [Java]
var result = MatteEffects.createRotoBrushRefineEdge(version, quality, rotoBrushPropagationSearchRadius, rotoBrushPropagationMotionThreshold, rotoBrushPropagationMotionDamping, rotoBrushPropagationViewSearchRegion, rotoBrushMatteFeather, rotoBrushMatteContrast, rotoBrushMatteShiftEdge, rotoBrushMatteReduceChatter, rotoBrushMatteObject, refineEdgeMatteSmooth, refineEdgeMatteFeather, refineEdgeMatteContrast, refineEdgeMatteShiftEdge, refineEdgeMatteReduceChatter, refineEdgeMatteUseMotionBlur, refineEdgeMatteMotionBlurMotionBlurSamples, refineEdgeMatteMotionBlurShutterAngle, refineEdgeMatteMotionBlurHigherQuality, refineEdgeMatteDecontaminateEdgeColors, refineEdgeMatteDecontaminationDecontaminationAmount, refineEdgeMatteDecontaminationExtendWhereSmoothed, refineEdgeMatteDecontaminationIncreaseDecontaminationRadius, refineEdgeMatteDecontaminationViewDecontaminationMap);
```

```python [Python]
result = MatteEffects.create_roto_brush_refine_edge(version, quality, rotoBrushPropagationSearchRadius, rotoBrushPropagationMotionThreshold, rotoBrushPropagationMotionDamping, rotoBrushPropagationViewSearchRegion, rotoBrushMatteFeather, rotoBrushMatteContrast, rotoBrushMatteShiftEdge, rotoBrushMatteReduceChatter, rotoBrushMatteObject, refineEdgeMatteSmooth, refineEdgeMatteFeather, refineEdgeMatteContrast, refineEdgeMatteShiftEdge, refineEdgeMatteReduceChatter, refineEdgeMatteUseMotionBlur, refineEdgeMatteMotionBlurMotionBlurSamples, refineEdgeMatteMotionBlurShutterAngle, refineEdgeMatteMotionBlurHigherQuality, refineEdgeMatteDecontaminateEdgeColors, refineEdgeMatteDecontaminationDecontaminationAmount, refineEdgeMatteDecontaminationExtendWhereSmoothed, refineEdgeMatteDecontaminationIncreaseDecontaminationRadius, refineEdgeMatteDecontaminationViewDecontaminationMap)
```

```go [Go]
result, _, err := client.MatteEffects.CreateRotoBrushRefineEdge(ctx, options.CreateRotoBrushRefineEdgeOptions{})
```

```rust [Rust]
let result = MatteEffects::create_roto_brush_refine_edge(CreateRotoBrushRefineEdgeOptions::default())?;
```

```cpp [C++]
auto result = MatteEffects::create_roto_brush_refine_edge(version, quality, roto_brush_propagation_search_radius, roto_brush_propagation_motion_threshold, roto_brush_propagation_motion_damping, roto_brush_propagation_view_search_region, roto_brush_matte_feather, roto_brush_matte_contrast, roto_brush_matte_shift_edge, roto_brush_matte_reduce_chatter, roto_brush_matte_object, refine_edge_matte_smooth, refine_edge_matte_feather, refine_edge_matte_contrast, refine_edge_matte_shift_edge, refine_edge_matte_reduce_chatter, refine_edge_matte_use_motion_blur, refine_edge_matte_motion_blur_motion_blur_samples, refine_edge_matte_motion_blur_shutter_angle, refine_edge_matte_motion_blur_higher_quality, refine_edge_matte_decontaminate_edge_colors, refine_edge_matte_decontamination_decontamination_amount, refine_edge_matte_decontamination_extend_where_smoothed, refine_edge_matte_decontamination_increase_decontamination_radius, refine_edge_matte_decontamination_view_decontamination_map);
```

:::

**Parameters** (the fields of `CreateRotoBrushRefineEdgeOptions`)

| Name                                                                                                                                                                                                                                                             | Type                | Required | Description                                     |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------- |
| `quality` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quality` (C#, Go)                                                                                                                                                                                | `integer` \| `null` |          | Quality (0: Standard, 1: Best).                 |
| `refineEdgeMatteContrast` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteContrast` (C#, Go) · `refine_edge_matte_contrast` (Rust, C++)                                                                                                                | `number` \| `null`  |          | Contrast [range 0..100].                        |
| `refineEdgeMatteDecontaminateEdgeColors` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteDecontaminateEdgeColors` (C#, Go) · `refine_edge_matte_decontaminate_edge_colors` (Rust, C++)                                                                 | `boolean` \| `null` |          | Decontaminate Edge Colors.                      |
| `refineEdgeMatteDecontaminationDecontaminationAmount` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteDecontaminationDecontaminationAmount` (C#, Go) · `refine_edge_matte_decontamination_decontamination_amount` (Rust, C++)                          | `number` \| `null`  |          | Decontamination Amount [range 0..100].          |
| `refineEdgeMatteDecontaminationExtendWhereSmoothed` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteDecontaminationExtendWhereSmoothed` (C#, Go) · `refine_edge_matte_decontamination_extend_where_smoothed` (Rust, C++)                               | `boolean` \| `null` |          | Extend Where Smoothed.                          |
| `refineEdgeMatteDecontaminationIncreaseDecontaminationRadius` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteDecontaminationIncreaseDecontaminationRadius` (C#, Go) · `refine_edge_matte_decontamination_increase_decontamination_radius` (Rust, C++) | `number` \| `null`  |          | Increase Decontamination Radius [range 0..100]. |
| `refineEdgeMatteDecontaminationViewDecontaminationMap` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteDecontaminationViewDecontaminationMap` (C#, Go) · `refine_edge_matte_decontamination_view_decontamination_map` (Rust, C++)                      | `boolean` \| `null` |          | View Decontamination Map.                       |
| `refineEdgeMatteFeather` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteFeather` (C#, Go) · `refine_edge_matte_feather` (Rust, C++)                                                                                                                   | `number` \| `null`  |          | Feather [range 0..100].                         |
| `refineEdgeMatteMotionBlurHigherQuality` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteMotionBlurHigherQuality` (C#, Go) · `refine_edge_matte_motion_blur_higher_quality` (Rust, C++)                                                                | `boolean` \| `null` |          | Higher Quality.                                 |
| `refineEdgeMatteMotionBlurMotionBlurSamples` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteMotionBlurMotionBlurSamples` (C#, Go) · `refine_edge_matte_motion_blur_motion_blur_samples` (Rust, C++)                                                   | `number` \| `null`  |          | Samples [range 1..64].                          |
| `refineEdgeMatteMotionBlurShutterAngle` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteMotionBlurShutterAngle` (C#, Go) · `refine_edge_matte_motion_blur_shutter_angle` (Rust, C++)                                                                   | `number` \| `null`  |          | Shutter Angle [range 0..720].                   |
| `refineEdgeMatteReduceChatter` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteReduceChatter` (C#, Go) · `refine_edge_matte_reduce_chatter` (Rust, C++)                                                                                                | `number` \| `null`  |          | Reduce Chatter [range 0..100].                  |
| `refineEdgeMatteShiftEdge` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteShiftEdge` (C#, Go) · `refine_edge_matte_shift_edge` (Rust, C++)                                                                                                            | `number` \| `null`  |          | Shift Edge [range -100..100].                   |
| `refineEdgeMatteSmooth` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteSmooth` (C#, Go) · `refine_edge_matte_smooth` (Rust, C++)                                                                                                                      | `number` \| `null`  |          | Smooth [range 0..100].                          |
| `refineEdgeMatteUseMotionBlur` (TypeScript, WebAssembly, Java, Python) · `RefineEdgeMatteUseMotionBlur` (C#, Go) · `refine_edge_matte_use_motion_blur` (Rust, C++)                                                                                               | `boolean` \| `null` |          | Use Motion Blur.                                |
| `rotoBrushMatteContrast` (TypeScript, WebAssembly, Java, Python) · `RotoBrushMatteContrast` (C#, Go) · `roto_brush_matte_contrast` (Rust, C++)                                                                                                                   | `number` \| `null`  |          | Contrast [range 0..100].                        |
| `rotoBrushMatteFeather` (TypeScript, WebAssembly, Java, Python) · `RotoBrushMatteFeather` (C#, Go) · `roto_brush_matte_feather` (Rust, C++)                                                                                                                      | `number` \| `null`  |          | Feather [range 0..100].                         |
| `rotoBrushMatteObject` (TypeScript, WebAssembly, Java, Python) · `RotoBrushMatteObject` (C#, Go) · `roto_brush_matte_object` (Rust, C++)                                                                                                                         | `number` \| `null`  |          | Show Object [range 0..32].                      |
| `rotoBrushMatteReduceChatter` (TypeScript, WebAssembly, Java, Python) · `RotoBrushMatteReduceChatter` (C#, Go) · `roto_brush_matte_reduce_chatter` (Rust, C++)                                                                                                   | `number` \| `null`  |          | Reduce Chatter [range 0..100].                  |
| `rotoBrushMatteShiftEdge` (TypeScript, WebAssembly, Java, Python) · `RotoBrushMatteShiftEdge` (C#, Go) · `roto_brush_matte_shift_edge` (Rust, C++)                                                                                                               | `number` \| `null`  |          | Shift Edge [range -100..100].                   |
| `rotoBrushPropagationMotionDamping` (TypeScript, WebAssembly, Java, Python) · `RotoBrushPropagationMotionDamping` (C#, Go) · `roto_brush_propagation_motion_damping` (Rust, C++)                                                                                 | `number` \| `null`  |          | Motion Damping [range 0..100].                  |
| `rotoBrushPropagationMotionThreshold` (TypeScript, WebAssembly, Java, Python) · `RotoBrushPropagationMotionThreshold` (C#, Go) · `roto_brush_propagation_motion_threshold` (Rust, C++)                                                                           | `number` \| `null`  |          | Motion Threshold [range 0..100].                |
| `rotoBrushPropagationSearchRadius` (TypeScript, WebAssembly, Java, Python) · `RotoBrushPropagationSearchRadius` (C#, Go) · `roto_brush_propagation_search_radius` (Rust, C++)                                                                                    | `number` \| `null`  |          | Search Radius [range 0..100].                   |
| `rotoBrushPropagationViewSearchRegion` (TypeScript, WebAssembly, Java, Python) · `RotoBrushPropagationViewSearchRegion` (C#, Go) · `roto_brush_propagation_view_search_region` (Rust, C++)                                                                       | `boolean` \| `null` |          | View Search Region.                             |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go)                                                                                                                                                                                | `integer` \| `null` |          | Version (0: 1.0, 1: 2.0, 2: 3.0).               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSimpleChoker {#createSimpleChoker}

Create a configured `Simple Choker` Matte effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = MatteEffects.createSimpleChoker(view, chokeMatte);
```

```ts [WebAssembly]
const result = MatteEffects.createSimpleChoker(options);
```

```csharp [C#]
var result = MatteEffects.CreateSimpleChoker(view, chokeMatte);
```

```java [Java]
var result = MatteEffects.createSimpleChoker(view, chokeMatte);
```

```python [Python]
result = MatteEffects.create_simple_choker(view, chokeMatte)
```

```go [Go]
result, _, err := client.MatteEffects.CreateSimpleChoker(ctx, options.CreateSimpleChokerOptions{})
```

```rust [Rust]
let result = MatteEffects::create_simple_choker(CreateSimpleChokerOptions::default())?;
```

```cpp [C++]
auto result = MatteEffects::create_simple_choker(view, choke_matte);
```

:::

**Parameters** (the fields of `CreateSimpleChokerOptions`)

| Name                                                                                                     | Type                | Required | Description                       |
| -------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------- |
| `chokeMatte` (TypeScript, WebAssembly, Java, Python) · `ChokeMatte` (C#, Go) · `choke_matte` (Rust, C++) | `number` \| `null`  |          | Choke Matte [range -100..100].    |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                              | `integer` \| `null` |          | View (0: Final Output, 1: Matte). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTrackedShapeMatte {#createTrackedShapeMatte}

Create a configured `Tracked Shape Matte` Matte effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = MatteEffects.createTrackedShapeMatte(
    blendMode,
    invert,
    renderEdgeWidth,
    renderType,
    shapeColour,
    opacity
);
```

```ts [WebAssembly]
const result = MatteEffects.createTrackedShapeMatte(options);
```

```csharp [C#]
var result = MatteEffects.CreateTrackedShapeMatte(blendMode, invert, renderEdgeWidth, renderType, shapeColour, opacity);
```

```java [Java]
var result = MatteEffects.createTrackedShapeMatte(blendMode, invert, renderEdgeWidth, renderType, shapeColour, opacity);
```

```python [Python]
result = MatteEffects.create_tracked_shape_matte(blendMode, invert, renderEdgeWidth, renderType, shapeColour, opacity)
```

```go [Go]
result, _, err := client.MatteEffects.CreateTrackedShapeMatte(ctx, options.CreateTrackedShapeMatteOptions{})
```

```rust [Rust]
let result = MatteEffects::create_tracked_shape_matte(CreateTrackedShapeMatteOptions::default())?;
```

```cpp [C++]
auto result = MatteEffects::create_tracked_shape_matte(blend_mode, invert, render_edge_width, render_type, shape_colour, opacity);
```

:::

**Parameters** (the fields of `CreateTrackedShapeMatteOptions`)

| Name                                                                                                                     | Type                                               | Required | Description                                                               |
| ------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------- | -------- | ------------------------------------------------------------------------- |
| `blendMode` (TypeScript, WebAssembly, Java, Python) · `BlendMode` (C#, Go) · `blend_mode` (Rust, C++)                    | `integer` \| `null`                                |          | Blend mode (0: Add, 1: Subtract, 2: Intersect, 3: Difference).            |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                          | `boolean` \| `null`                                |          | Invert.                                                                   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                        | `number` \| `null`                                 |          | Opacity [range 0..100].                                                   |
| `renderEdgeWidth` (TypeScript, WebAssembly, Java, Python) · `RenderEdgeWidth` (C#, Go) · `render_edge_width` (Rust, C++) | `boolean` \| `null`                                |          | Render edge width.                                                        |
| `renderType` (TypeScript, WebAssembly, Java, Python) · `RenderType` (C#, Go) · `render_type` (Rust, C++)                 | `integer` \| `null`                                |          | Render type (0: Shape cutout, 1: Color composite, 2: Color shape cutout). |
| `shapeColour` (TypeScript, WebAssembly, Java, Python) · `ShapeColour` (C#, Go) · `shape_colour` (Rust, C++)              | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Shape colour.                                                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
