---
title: UtilityEffects
outline: [2]
---

# UtilityEffects

A library class: its methods are called on the class itself.

| Method                                                          | Summary                                                                                                          |
| --------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| [createApplyColorLUT](#createApplyColorLUT)                     | Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.           |
| [createCineonConverter](#createCineonConverter)                 | Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.          |
| [createColorProfileConverter](#createColorProfileConverter)     | Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.   |
| [createFaceMeasurements](#createFaceMeasurements)               | Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.         |
| [createFaceTrackPoints](#createFaceTrackPoints)                 | Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.         |
| [createGrowBounds](#createGrowBounds)                           | Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.               |
| [createHDRCompander](#createHDRCompander)                       | Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.             |
| [createHDRHighlightCompression](#createHDRHighlightCompression) | Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults. |
| [createOutOfRangeDisplay](#createOutOfRangeDisplay)             | Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.      |

## createApplyColorLUT {#createApplyColorLUT}

Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createApplyColorLUT(lut);
```

```ts [WebAssembly]
const result = UtilityEffects.createApplyColorLUT(options);
```

```csharp [C#]
var result = UtilityEffects.CreateApplyColorLUT(lut);
```

```java [Java]
var result = UtilityEffects.createApplyColorLUT(lut);
```

```python [Python]
result = UtilityEffects.create_apply_color_lut(lut)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateApplyColorLUT(ctx, options.CreateApplyColorLUTOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_apply_color_lut(CreateApplyColorLUTOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_apply_color_lut(lut);
```

:::

**Parameters** (the fields of `CreateApplyColorLUTOptions`)

| Name                                                                      | Type               | Required | Description |
| ------------------------------------------------------------------------- | ------------------ | -------- | ----------- |
| `lut` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lut` (C#, Go) | `string` \| `null` |          | LUT.        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCineonConverter {#createCineonConverter}

Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createCineonConverter(
    conversionType,
    tenBitBlackPoint,
    internalBlackPoint,
    tenBitWhitePoint,
    internalWhitePoint,
    gamma,
    highlightRolloff
);
```

```ts [WebAssembly]
const result = UtilityEffects.createCineonConverter(options);
```

```csharp [C#]
var result = UtilityEffects.CreateCineonConverter(conversionType, tenBitBlackPoint, internalBlackPoint, tenBitWhitePoint, internalWhitePoint, gamma, highlightRolloff);
```

```java [Java]
var result = UtilityEffects.createCineonConverter(conversionType, tenBitBlackPoint, internalBlackPoint, tenBitWhitePoint, internalWhitePoint, gamma, highlightRolloff);
```

```python [Python]
result = UtilityEffects.create_cineon_converter(conversionType, tenBitBlackPoint, internalBlackPoint, tenBitWhitePoint, internalWhitePoint, gamma, highlightRolloff)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateCineonConverter(ctx, options.CreateCineonConverterOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_cineon_converter(CreateCineonConverterOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_cineon_converter(conversion_type, ten_bit_black_point, internal_black_point, ten_bit_white_point, internal_white_point, gamma, highlight_rolloff);
```

:::

**Parameters** (the fields of `CreateCineonConverterOptions`)

| Name                                                                                                                              | Type                | Required | Description                                                          |
| --------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------- |
| `conversionType` (TypeScript, WebAssembly, Java, Python) · `ConversionType` (C#, Go) · `conversion_type` (Rust, C++)              | `integer` \| `null` |          | Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log). |
| `gamma` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gamma` (C#, Go)                                                     | `number` \| `null`  |          | Gamma [range 0.05..5].                                               |
| `highlightRolloff` (TypeScript, WebAssembly, Java, Python) · `HighlightRolloff` (C#, Go) · `highlight_rolloff` (Rust, C++)        | `number` \| `null`  |          | Highlight Rolloff [range 0..100].                                    |
| `internalBlackPoint` (TypeScript, WebAssembly, Java, Python) · `InternalBlackPoint` (C#, Go) · `internal_black_point` (Rust, C++) | `number` \| `null`  |          | Internal Black Point [range -1..2].                                  |
| `internalWhitePoint` (TypeScript, WebAssembly, Java, Python) · `InternalWhitePoint` (C#, Go) · `internal_white_point` (Rust, C++) | `number` \| `null`  |          | Internal White Point [range -1..2].                                  |
| `tenBitBlackPoint` (TypeScript, WebAssembly, Java, Python) · `TenBitBlackPoint` (C#, Go) · `ten_bit_black_point` (Rust, C++)      | `number` \| `null`  |          | 10 Bit Black Point [range 0..1023].                                  |
| `tenBitWhitePoint` (TypeScript, WebAssembly, Java, Python) · `TenBitWhitePoint` (C#, Go) · `ten_bit_white_point` (Rust, C++)      | `number` \| `null`  |          | 10 Bit White Point [range 0..1023].                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorProfileConverter {#createColorProfileConverter}

Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createColorProfileConverter(
    inputProfile,
    linearizeInputProfile,
    outputProfile,
    linearizeOutputProfile,
    intent,
    useBlackPointCompensation,
    sceneRefCompensation
);
```

```ts [WebAssembly]
const result = UtilityEffects.createColorProfileConverter(options);
```

```csharp [C#]
var result = UtilityEffects.CreateColorProfileConverter(inputProfile, linearizeInputProfile, outputProfile, linearizeOutputProfile, intent, useBlackPointCompensation, sceneRefCompensation);
```

```java [Java]
var result = UtilityEffects.createColorProfileConverter(inputProfile, linearizeInputProfile, outputProfile, linearizeOutputProfile, intent, useBlackPointCompensation, sceneRefCompensation);
```

```python [Python]
result = UtilityEffects.create_color_profile_converter(inputProfile, linearizeInputProfile, outputProfile, linearizeOutputProfile, intent, useBlackPointCompensation, sceneRefCompensation)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateColorProfileConverter(ctx, options.CreateColorProfileConverterOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_color_profile_converter(CreateColorProfileConverterOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_color_profile_converter(input_profile, linearize_input_profile, output_profile, linearize_output_profile, intent, use_black_point_compensation, scene_ref_compensation);
```

:::

**Parameters** (the fields of `CreateColorProfileConverterOptions`)

| Name                                                                                                                                                    | Type                | Required | Description                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `inputProfile` (TypeScript, WebAssembly, Java, Python) · `InputProfile` (C#, Go) · `input_profile` (Rust, C++)                                          | `integer` \| `null` |          | Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).  |
| `intent` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intent` (C#, Go)                                                                         | `integer` \| `null` |          | Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).                                                  |
| `linearizeInputProfile` (TypeScript, WebAssembly, Java, Python) · `LinearizeInputProfile` (C#, Go) · `linearize_input_profile` (Rust, C++)              | `boolean` \| `null` |          | Linearize Input Profile.                                                                                                                    |
| `linearizeOutputProfile` (TypeScript, WebAssembly, Java, Python) · `LinearizeOutputProfile` (C#, Go) · `linearize_output_profile` (Rust, C++)           | `boolean` \| `null` |          | Linearize Output Profile.                                                                                                                   |
| `outputProfile` (TypeScript, WebAssembly, Java, Python) · `OutputProfile` (C#, Go) · `output_profile` (Rust, C++)                                       | `integer` \| `null` |          | Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1). |
| `sceneRefCompensation` (TypeScript, WebAssembly, Java, Python) · `SceneRefCompensation` (C#, Go) · `scene_ref_compensation` (Rust, C++)                 | `integer` \| `null` |          | Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).                                                                    |
| `useBlackPointCompensation` (TypeScript, WebAssembly, Java, Python) · `UseBlackPointCompensation` (C#, Go) · `use_black_point_compensation` (Rust, C++) | `boolean` \| `null` |          | Use Black Point Compensation.                                                                                                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFaceMeasurements {#createFaceMeasurements}

Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createFaceMeasurements(
    headPositionX,
    headPositionY,
    headScale,
    headOrientationX,
    headOrientationY,
    headOrientationZ,
    leftEyeOpenness,
    rightEyeOpenness,
    leftEyebrowRaise,
    rightEyebrowRaise,
    mouthOpenness,
    mouthWidth,
    mouthOffsetX,
    mouthOffsetY
);
```

```ts [WebAssembly]
const result = UtilityEffects.createFaceMeasurements(options);
```

```csharp [C#]
var result = UtilityEffects.CreateFaceMeasurements(headPositionX, headPositionY, headScale, headOrientationX, headOrientationY, headOrientationZ, leftEyeOpenness, rightEyeOpenness, leftEyebrowRaise, rightEyebrowRaise, mouthOpenness, mouthWidth, mouthOffsetX, mouthOffsetY);
```

```java [Java]
var result = UtilityEffects.createFaceMeasurements(headPositionX, headPositionY, headScale, headOrientationX, headOrientationY, headOrientationZ, leftEyeOpenness, rightEyeOpenness, leftEyebrowRaise, rightEyebrowRaise, mouthOpenness, mouthWidth, mouthOffsetX, mouthOffsetY);
```

```python [Python]
result = UtilityEffects.create_face_measurements(headPositionX, headPositionY, headScale, headOrientationX, headOrientationY, headOrientationZ, leftEyeOpenness, rightEyeOpenness, leftEyebrowRaise, rightEyebrowRaise, mouthOpenness, mouthWidth, mouthOffsetX, mouthOffsetY)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateFaceMeasurements(ctx, options.CreateFaceMeasurementsOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_face_measurements(CreateFaceMeasurementsOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_face_measurements(head_position_x, head_position_y, head_scale, head_orientation_x, head_orientation_y, head_orientation_z, left_eye_openness, right_eye_openness, left_eyebrow_raise, right_eyebrow_raise, mouth_openness, mouth_width, mouth_offset_x, mouth_offset_y);
```

:::

**Parameters** (the fields of `CreateFaceMeasurementsOptions`)

| Name                                                                                                                           | Type               | Required | Description                                              |
| ------------------------------------------------------------------------------------------------------------------------------ | ------------------ | -------- | -------------------------------------------------------- |
| `headOrientationX` (TypeScript, WebAssembly, Java, Python) · `HeadOrientationX` (C#, Go) · `head_orientation_x` (Rust, C++)    | `number` \| `null` |          | Head Orientation X [range -180..180].                    |
| `headOrientationY` (TypeScript, WebAssembly, Java, Python) · `HeadOrientationY` (C#, Go) · `head_orientation_y` (Rust, C++)    | `number` \| `null` |          | Head Orientation Y [range -180..180].                    |
| `headOrientationZ` (TypeScript, WebAssembly, Java, Python) · `HeadOrientationZ` (C#, Go) · `head_orientation_z` (Rust, C++)    | `number` \| `null` |          | Head Orientation Z [range -180..180].                    |
| `headPositionX` (TypeScript, WebAssembly, Java, Python) · `HeadPositionX` (C#, Go) · `head_position_x` (Rust, C++)             | `number` \| `null` |          | Head Position X [range -100000..100000].                 |
| `headPositionY` (TypeScript, WebAssembly, Java, Python) · `HeadPositionY` (C#, Go) · `head_position_y` (Rust, C++)             | `number` \| `null` |          | Head Position Y [range -100000..100000].                 |
| `headScale` (TypeScript, WebAssembly, Java, Python) · `HeadScale` (C#, Go) · `head_scale` (Rust, C++)                          | `number` \| `null` |          | Head Scale [range -100000..100000].                      |
| `leftEyeOpenness` (TypeScript, WebAssembly, Java, Python) · `LeftEyeOpenness` (C#, Go) · `left_eye_openness` (Rust, C++)       | `number` \| `null` |          | Left Eye Openness [range -100000..100000].               |
| `leftEyebrowRaise` (TypeScript, WebAssembly, Java, Python) · `LeftEyebrowRaise` (C#, Go) · `left_eyebrow_raise` (Rust, C++)    | `number` \| `null` |          | Left Eyebrow Distance from Eye [range -100000..100000].  |
| `mouthOffsetX` (TypeScript, WebAssembly, Java, Python) · `MouthOffsetX` (C#, Go) · `mouth_offset_x` (Rust, C++)                | `number` \| `null` |          | Mouth Offset X [range -100000..100000].                  |
| `mouthOffsetY` (TypeScript, WebAssembly, Java, Python) · `MouthOffsetY` (C#, Go) · `mouth_offset_y` (Rust, C++)                | `number` \| `null` |          | Mouth Offset Y [range -100000..100000].                  |
| `mouthOpenness` (TypeScript, WebAssembly, Java, Python) · `MouthOpenness` (C#, Go) · `mouth_openness` (Rust, C++)              | `number` \| `null` |          | Mouth Openness [range -100000..100000].                  |
| `mouthWidth` (TypeScript, WebAssembly, Java, Python) · `MouthWidth` (C#, Go) · `mouth_width` (Rust, C++)                       | `number` \| `null` |          | Mouth Width [range -100000..100000].                     |
| `rightEyeOpenness` (TypeScript, WebAssembly, Java, Python) · `RightEyeOpenness` (C#, Go) · `right_eye_openness` (Rust, C++)    | `number` \| `null` |          | Right Eye Openness [range -100000..100000].              |
| `rightEyebrowRaise` (TypeScript, WebAssembly, Java, Python) · `RightEyebrowRaise` (C#, Go) · `right_eyebrow_raise` (Rust, C++) | `number` \| `null` |          | Right Eyebrow Distance from Eye [range -100000..100000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFaceTrackPoints {#createFaceTrackPoints}

Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createFaceTrackPoints(
    leftEyebrowInner,
    leftEyebrowMiddle,
    leftEyebrowOuter,
    rightEyebrowInner,
    rightEyebrowMiddle,
    rightEyebrowOuter,
    leftEyeInner,
    leftEyeOuter,
    leftEyeTop,
    leftEyeBottom,
    leftPupil,
    rightEyeInner,
    rightEyeOuter,
    rightEyeTop,
    rightEyeBottom,
    rightPupil,
    noseTip,
    leftNostril,
    rightNostril,
    mouthLeft,
    mouthRight,
    mouthTop,
    mouthBottom,
    chin,
    leftJaw,
    rightJaw
);
```

```ts [WebAssembly]
const result = UtilityEffects.createFaceTrackPoints(options);
```

```csharp [C#]
var result = UtilityEffects.CreateFaceTrackPoints(leftEyebrowInner, leftEyebrowMiddle, leftEyebrowOuter, rightEyebrowInner, rightEyebrowMiddle, rightEyebrowOuter, leftEyeInner, leftEyeOuter, leftEyeTop, leftEyeBottom, leftPupil, rightEyeInner, rightEyeOuter, rightEyeTop, rightEyeBottom, rightPupil, noseTip, leftNostril, rightNostril, mouthLeft, mouthRight, mouthTop, mouthBottom, chin, leftJaw, rightJaw);
```

```java [Java]
var result = UtilityEffects.createFaceTrackPoints(leftEyebrowInner, leftEyebrowMiddle, leftEyebrowOuter, rightEyebrowInner, rightEyebrowMiddle, rightEyebrowOuter, leftEyeInner, leftEyeOuter, leftEyeTop, leftEyeBottom, leftPupil, rightEyeInner, rightEyeOuter, rightEyeTop, rightEyeBottom, rightPupil, noseTip, leftNostril, rightNostril, mouthLeft, mouthRight, mouthTop, mouthBottom, chin, leftJaw, rightJaw);
```

```python [Python]
result = UtilityEffects.create_face_track_points(leftEyebrowInner, leftEyebrowMiddle, leftEyebrowOuter, rightEyebrowInner, rightEyebrowMiddle, rightEyebrowOuter, leftEyeInner, leftEyeOuter, leftEyeTop, leftEyeBottom, leftPupil, rightEyeInner, rightEyeOuter, rightEyeTop, rightEyeBottom, rightPupil, noseTip, leftNostril, rightNostril, mouthLeft, mouthRight, mouthTop, mouthBottom, chin, leftJaw, rightJaw)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateFaceTrackPoints(ctx, options.CreateFaceTrackPointsOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_face_track_points(CreateFaceTrackPointsOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_face_track_points(left_eyebrow_inner, left_eyebrow_middle, left_eyebrow_outer, right_eyebrow_inner, right_eyebrow_middle, right_eyebrow_outer, left_eye_inner, left_eye_outer, left_eye_top, left_eye_bottom, left_pupil, right_eye_inner, right_eye_outer, right_eye_top, right_eye_bottom, right_pupil, nose_tip, left_nostril, right_nostril, mouth_left, mouth_right, mouth_top, mouth_bottom, chin, left_jaw, right_jaw);
```

:::

**Parameters** (the fields of `CreateFaceTrackPointsOptions`)

| Name                                                                                                                              | Type                                                 | Required | Description           |
| --------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------- |
| `chin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Chin` (C#, Go)                                                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Chin.                 |
| `leftEyeBottom` (TypeScript, WebAssembly, Java, Python) · `LeftEyeBottom` (C#, Go) · `left_eye_bottom` (Rust, C++)                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Eye Bottom.      |
| `leftEyeInner` (TypeScript, WebAssembly, Java, Python) · `LeftEyeInner` (C#, Go) · `left_eye_inner` (Rust, C++)                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Eye Inner.       |
| `leftEyeOuter` (TypeScript, WebAssembly, Java, Python) · `LeftEyeOuter` (C#, Go) · `left_eye_outer` (Rust, C++)                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Eye Outer.       |
| `leftEyeTop` (TypeScript, WebAssembly, Java, Python) · `LeftEyeTop` (C#, Go) · `left_eye_top` (Rust, C++)                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Eye Top.         |
| `leftEyebrowInner` (TypeScript, WebAssembly, Java, Python) · `LeftEyebrowInner` (C#, Go) · `left_eyebrow_inner` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Eyebrow Inner.   |
| `leftEyebrowMiddle` (TypeScript, WebAssembly, Java, Python) · `LeftEyebrowMiddle` (C#, Go) · `left_eyebrow_middle` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Eyebrow Middle.  |
| `leftEyebrowOuter` (TypeScript, WebAssembly, Java, Python) · `LeftEyebrowOuter` (C#, Go) · `left_eyebrow_outer` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Eyebrow Outer.   |
| `leftJaw` (TypeScript, WebAssembly, Java, Python) · `LeftJaw` (C#, Go) · `left_jaw` (Rust, C++)                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Jaw.             |
| `leftNostril` (TypeScript, WebAssembly, Java, Python) · `LeftNostril` (C#, Go) · `left_nostril` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Nostril.         |
| `leftPupil` (TypeScript, WebAssembly, Java, Python) · `LeftPupil` (C#, Go) · `left_pupil` (Rust, C++)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Pupil.           |
| `mouthBottom` (TypeScript, WebAssembly, Java, Python) · `MouthBottom` (C#, Go) · `mouth_bottom` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Mouth Bottom.         |
| `mouthLeft` (TypeScript, WebAssembly, Java, Python) · `MouthLeft` (C#, Go) · `mouth_left` (Rust, C++)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Mouth Left.           |
| `mouthRight` (TypeScript, WebAssembly, Java, Python) · `MouthRight` (C#, Go) · `mouth_right` (Rust, C++)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Mouth Right.          |
| `mouthTop` (TypeScript, WebAssembly, Java, Python) · `MouthTop` (C#, Go) · `mouth_top` (Rust, C++)                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Mouth Top.            |
| `noseTip` (TypeScript, WebAssembly, Java, Python) · `NoseTip` (C#, Go) · `nose_tip` (Rust, C++)                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Nose Tip.             |
| `rightEyeBottom` (TypeScript, WebAssembly, Java, Python) · `RightEyeBottom` (C#, Go) · `right_eye_bottom` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Eye Bottom.     |
| `rightEyeInner` (TypeScript, WebAssembly, Java, Python) · `RightEyeInner` (C#, Go) · `right_eye_inner` (Rust, C++)                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Eye Inner.      |
| `rightEyeOuter` (TypeScript, WebAssembly, Java, Python) · `RightEyeOuter` (C#, Go) · `right_eye_outer` (Rust, C++)                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Eye Outer.      |
| `rightEyeTop` (TypeScript, WebAssembly, Java, Python) · `RightEyeTop` (C#, Go) · `right_eye_top` (Rust, C++)                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Eye Top.        |
| `rightEyebrowInner` (TypeScript, WebAssembly, Java, Python) · `RightEyebrowInner` (C#, Go) · `right_eyebrow_inner` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Eyebrow Inner.  |
| `rightEyebrowMiddle` (TypeScript, WebAssembly, Java, Python) · `RightEyebrowMiddle` (C#, Go) · `right_eyebrow_middle` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Eyebrow Middle. |
| `rightEyebrowOuter` (TypeScript, WebAssembly, Java, Python) · `RightEyebrowOuter` (C#, Go) · `right_eyebrow_outer` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Eyebrow Outer.  |
| `rightJaw` (TypeScript, WebAssembly, Java, Python) · `RightJaw` (C#, Go) · `right_jaw` (Rust, C++)                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Jaw.            |
| `rightNostril` (TypeScript, WebAssembly, Java, Python) · `RightNostril` (C#, Go) · `right_nostril` (Rust, C++)                    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Nostril.        |
| `rightPupil` (TypeScript, WebAssembly, Java, Python) · `RightPupil` (C#, Go) · `right_pupil` (Rust, C++)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Pupil.          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGrowBounds {#createGrowBounds}

Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createGrowBounds(pixels);
```

```ts [WebAssembly]
const result = UtilityEffects.createGrowBounds(options);
```

```csharp [C#]
var result = UtilityEffects.CreateGrowBounds(pixels);
```

```java [Java]
var result = UtilityEffects.createGrowBounds(pixels);
```

```python [Python]
result = UtilityEffects.create_grow_bounds(pixels)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateGrowBounds(ctx, options.CreateGrowBoundsOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_grow_bounds(CreateGrowBoundsOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_grow_bounds(pixels);
```

:::

**Parameters** (the fields of `CreateGrowBoundsOptions`)

| Name                                                                            | Type               | Required | Description             |
| ------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------- |
| `pixels` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pixels` (C#, Go) | `number` \| `null` |          | Pixels [range 0..4000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createHDRCompander {#createHDRCompander}

Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createHDRCompander(mode, gain, gamma);
```

```ts [WebAssembly]
const result = UtilityEffects.createHDRCompander(options);
```

```csharp [C#]
var result = UtilityEffects.CreateHDRCompander(mode, gain, gamma);
```

```java [Java]
var result = UtilityEffects.createHDRCompander(mode, gain, gamma);
```

```python [Python]
result = UtilityEffects.create_hdr_compander(mode, gain, gamma)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateHDRCompander(ctx, options.CreateHDRCompanderOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_hdr_compander(CreateHDRCompanderOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_hdr_compander(mode, gain, gamma);
```

:::

**Parameters** (the fields of `CreateHDRCompanderOptions`)

| Name                                                                          | Type                | Required | Description                                |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `gain` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gain` (C#, Go)   | `number` \| `null`  |          | Gain [range 1..100].                       |
| `gamma` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gamma` (C#, Go) | `number` \| `null`  |          | Gamma [range 0.1..10].                     |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)   | `integer` \| `null` |          | Mode (0: Compress Range, 1: Expand Range). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createHDRHighlightCompression {#createHDRHighlightCompression}

Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createHDRHighlightCompression(amount);
```

```ts [WebAssembly]
const result = UtilityEffects.createHDRHighlightCompression(options);
```

```csharp [C#]
var result = UtilityEffects.CreateHDRHighlightCompression(amount);
```

```java [Java]
var result = UtilityEffects.createHDRHighlightCompression(amount);
```

```python [Python]
result = UtilityEffects.create_hdr_highlight_compression(amount)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateHDRHighlightCompression(ctx, options.CreateHDRHighlightCompressionOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_hdr_highlight_compression(CreateHDRHighlightCompressionOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_hdr_highlight_compression(amount);
```

:::

**Parameters** (the fields of `CreateHDRHighlightCompressionOptions`)

| Name                                                                            | Type               | Required | Description            |
| ------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null` |          | Amount [range 0..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOutOfRangeDisplay {#createOutOfRangeDisplay}

Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = UtilityEffects.createOutOfRangeDisplay(channel, highlightColor);
```

```ts [WebAssembly]
const result = UtilityEffects.createOutOfRangeDisplay(options);
```

```csharp [C#]
var result = UtilityEffects.CreateOutOfRangeDisplay(channel, highlightColor);
```

```java [Java]
var result = UtilityEffects.createOutOfRangeDisplay(channel, highlightColor);
```

```python [Python]
result = UtilityEffects.create_out_of_range_display(channel, highlightColor)
```

```go [Go]
result, _, err := client.UtilityEffects.CreateOutOfRangeDisplay(ctx, options.CreateOutOfRangeDisplayOptions{})
```

```rust [Rust]
let result = UtilityEffects::create_out_of_range_display(CreateOutOfRangeDisplayOptions::default())?;
```

```cpp [C++]
auto result = UtilityEffects::create_out_of_range_display(channel, highlight_color);
```

:::

**Parameters** (the fields of `CreateOutOfRangeDisplayOptions`)

| Name                                                                                                                 | Type                                               | Required | Description                                                              |
| -------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------------------------------ |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                                    | `integer` \| `null`                                |          | Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance). |
| `highlightColor` (TypeScript, WebAssembly, Java, Python) · `HighlightColor` (C#, Go) · `highlight_color` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Highlight Color.                                                         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
