---
title: ImmersiveVideoEffects
outline: [2]
---

# ImmersiveVideoEffects

A library class: its methods are called on the class itself.

| Method                                                        | Summary                                                                                                                 |
| ------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| [createVRBlur](#createVRBlur)                                 | Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.                  |
| [createVRChromaticAberrations](#createVRChromaticAberrations) | Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults. |
| [createVRColorGradients](#createVRColorGradients)             | Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.       |
| [createVRConverter](#createVRConverter)                       | Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.             |
| [createVRDeNoise](#createVRDeNoise)                           | Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.              |
| [createVRDigitalGlitch](#createVRDigitalGlitch)               | Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.        |
| [createVRFractalNoise](#createVRFractalNoise)                 | Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.         |
| [createVRGlow](#createVRGlow)                                 | Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.                  |
| [createVRPlaneToSphere](#createVRPlaneToSphere)               | Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.       |
| [createVRRotateSphere](#createVRRotateSphere)                 | Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.         |
| [createVRSharpen](#createVRSharpen)                           | Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.               |
| [createVRSphereToPlane](#createVRSphereToPlane)               | Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.       |

## createVRBlur {#createVRBlur}

Create a configured `VR Blur` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRBlur(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    blurriness
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRBlur(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRBlur(frameLayout, horizontalFieldOfView, verticalFieldOfView, blurriness);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRBlur(frameLayout, horizontalFieldOfView, verticalFieldOfView, blurriness);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_blur(frameLayout, horizontalFieldOfView, verticalFieldOfView, blurriness)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRBlur(ctx, options.CreateVRBlurOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_blur(CreateVRBlurOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_blur(frame_layout, horizontal_field_of_view, vertical_field_of_view, blurriness);
```

:::

**Parameters** (the fields of `CreateVRBlurOptions`)

| Name                                                                                                                                        | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `blurriness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blurriness` (C#, Go)                                                     | `number` \| `null`  |          | Blurriness [range 0..1000].                                                     |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                 | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++) | `number` \| `null`  |          | Horizontal Field of View [range 1..360].                                        |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)       | `number` \| `null`  |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRChromaticAberrations {#createVRChromaticAberrations}

Create a configured `VR Chromatic Aberrations` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRChromaticAberrations(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    centerTilt,
    centerPan,
    aberrationRed,
    aberrationGreen,
    aberrationBlue,
    falloff,
    falloffInvert
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRChromaticAberrations(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRChromaticAberrations(frameLayout, horizontalFieldOfView, verticalFieldOfView, centerTilt, centerPan, aberrationRed, aberrationGreen, aberrationBlue, falloff, falloffInvert);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRChromaticAberrations(frameLayout, horizontalFieldOfView, verticalFieldOfView, centerTilt, centerPan, aberrationRed, aberrationGreen, aberrationBlue, falloff, falloffInvert);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_chromatic_aberrations(frameLayout, horizontalFieldOfView, verticalFieldOfView, centerTilt, centerPan, aberrationRed, aberrationGreen, aberrationBlue, falloff, falloffInvert)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRChromaticAberrations(ctx, options.CreateVRChromaticAberrationsOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_chromatic_aberrations(CreateVRChromaticAberrationsOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_chromatic_aberrations(frame_layout, horizontal_field_of_view, vertical_field_of_view, center_tilt, center_pan, aberration_red, aberration_green, aberration_blue, falloff, falloff_invert);
```

:::

**Parameters** (the fields of `CreateVRChromaticAberrationsOptions`)

| Name                                                                                                                                        | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `aberrationBlue` (TypeScript, WebAssembly, Java, Python) · `AberrationBlue` (C#, Go) · `aberration_blue` (Rust, C++)                        | `number` \| `null`  |          | Aberration (Blue) [range -100..100].                                            |
| `aberrationGreen` (TypeScript, WebAssembly, Java, Python) · `AberrationGreen` (C#, Go) · `aberration_green` (Rust, C++)                     | `number` \| `null`  |          | Aberration (Green) [range -100..100].                                           |
| `aberrationRed` (TypeScript, WebAssembly, Java, Python) · `AberrationRed` (C#, Go) · `aberration_red` (Rust, C++)                           | `number` \| `null`  |          | Aberration (Red) [range -100..100].                                             |
| `centerPan` (TypeScript, WebAssembly, Java, Python) · `CenterPan` (C#, Go) · `center_pan` (Rust, C++)                                       | `number` \| `null`  |          | Center Pan.                                                                     |
| `centerTilt` (TypeScript, WebAssembly, Java, Python) · `CenterTilt` (C#, Go) · `center_tilt` (Rust, C++)                                    | `number` \| `null`  |          | Center Tilt.                                                                    |
| `falloff` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Falloff` (C#, Go)                                                           | `number` \| `null`  |          | Falloff Distance [range 0..100].                                                |
| `falloffInvert` (TypeScript, WebAssembly, Java, Python) · `FalloffInvert` (C#, Go) · `falloff_invert` (Rust, C++)                           | `boolean` \| `null` |          | Falloff Invert.                                                                 |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                 | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++) | `number` \| `null`  |          | Horizontal Field of View [range 1..360].                                        |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)       | `number` \| `null`  |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRColorGradients {#createVRColorGradients}

Create a configured `VR Color Gradients` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRColorGradients(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    enablePoint1,
    point1,
    color1,
    enablePoint2,
    point2,
    color2,
    enablePoint3,
    point3,
    color3,
    enablePoint4,
    point4,
    color4,
    enablePoint5,
    point5,
    color5,
    blend,
    gradientBlend,
    enablePoint6,
    point6,
    color6,
    enablePoint7,
    point7,
    color7,
    enablePoint8,
    point8,
    color8,
    opacity,
    blendingMode
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRColorGradients(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRColorGradients(frameLayout, horizontalFieldOfView, verticalFieldOfView, enablePoint1, point1, color1, enablePoint2, point2, color2, enablePoint3, point3, color3, enablePoint4, point4, color4, enablePoint5, point5, color5, blend, gradientBlend, enablePoint6, point6, color6, enablePoint7, point7, color7, enablePoint8, point8, color8, opacity, blendingMode);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRColorGradients(frameLayout, horizontalFieldOfView, verticalFieldOfView, enablePoint1, point1, color1, enablePoint2, point2, color2, enablePoint3, point3, color3, enablePoint4, point4, color4, enablePoint5, point5, color5, blend, gradientBlend, enablePoint6, point6, color6, enablePoint7, point7, color7, enablePoint8, point8, color8, opacity, blendingMode);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_color_gradients(frameLayout, horizontalFieldOfView, verticalFieldOfView, enablePoint1, point1, color1, enablePoint2, point2, color2, enablePoint3, point3, color3, enablePoint4, point4, color4, enablePoint5, point5, color5, blend, gradientBlend, enablePoint6, point6, color6, enablePoint7, point7, color7, enablePoint8, point8, color8, opacity, blendingMode)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRColorGradients(ctx, options.CreateVRColorGradientsOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_color_gradients(CreateVRColorGradientsOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_color_gradients(frame_layout, horizontal_field_of_view, vertical_field_of_view, enable_point1, point1, color1, enable_point2, point2, color2, enable_point3, point3, color3, enable_point4, point4, color4, enable_point5, point5, color5, blend, gradient_blend, enable_point6, point6, color6, enable_point7, point7, color7, enable_point8, point8, color8, opacity, blending_mode);
```

:::

**Parameters** (the fields of `CreateVRColorGradientsOptions`)

| Name                                                                                                                                        | Type                                                 | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                                               | `number` \| `null`                                   |          | Gradient Power [range 0.1..10].                                                 |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                              | `integer` \| `null`                                  |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay). |
| `color1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color1` (C#, Go)                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 1.                                                                        |
| `color2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color2` (C#, Go)                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 2.                                                                        |
| `color3` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color3` (C#, Go)                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 3.                                                                        |
| `color4` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color4` (C#, Go)                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 4.                                                                        |
| `color5` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color5` (C#, Go)                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 5.                                                                        |
| `color6` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color6` (C#, Go)                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 6.                                                                        |
| `color7` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color7` (C#, Go)                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 7.                                                                        |
| `color8` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color8` (C#, Go)                                                             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color 8.                                                                        |
| `enablePoint1` (TypeScript, WebAssembly, Java, Python) · `EnablePoint1` (C#, Go) · `enable_point1` (Rust, C++)                              | `boolean` \| `null`                                  |          | Enable Point 1.                                                                 |
| `enablePoint2` (TypeScript, WebAssembly, Java, Python) · `EnablePoint2` (C#, Go) · `enable_point2` (Rust, C++)                              | `boolean` \| `null`                                  |          | Enable Point 2.                                                                 |
| `enablePoint3` (TypeScript, WebAssembly, Java, Python) · `EnablePoint3` (C#, Go) · `enable_point3` (Rust, C++)                              | `boolean` \| `null`                                  |          | Enable Point 3.                                                                 |
| `enablePoint4` (TypeScript, WebAssembly, Java, Python) · `EnablePoint4` (C#, Go) · `enable_point4` (Rust, C++)                              | `boolean` \| `null`                                  |          | Enable Point 4.                                                                 |
| `enablePoint5` (TypeScript, WebAssembly, Java, Python) · `EnablePoint5` (C#, Go) · `enable_point5` (Rust, C++)                              | `boolean` \| `null`                                  |          | Enable Point 5.                                                                 |
| `enablePoint6` (TypeScript, WebAssembly, Java, Python) · `EnablePoint6` (C#, Go) · `enable_point6` (Rust, C++)                              | `boolean` \| `null`                                  |          | Enable Point 6.                                                                 |
| `enablePoint7` (TypeScript, WebAssembly, Java, Python) · `EnablePoint7` (C#, Go) · `enable_point7` (Rust, C++)                              | `boolean` \| `null`                                  |          | Enable Point 7.                                                                 |
| `enablePoint8` (TypeScript, WebAssembly, Java, Python) · `EnablePoint8` (C#, Go) · `enable_point8` (Rust, C++)                              | `boolean` \| `null`                                  |          | Enable Point 8.                                                                 |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                 | `integer` \| `null`                                  |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `gradientBlend` (TypeScript, WebAssembly, Java, Python) · `GradientBlend` (C#, Go) · `gradient_blend` (Rust, C++)                           | `number` \| `null`                                   |          | Gradient Blend [range 0..100].                                                  |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++) | `number` \| `null`                                   |          | Horizontal Field of View [range 1..360].                                        |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                           | `number` \| `null`                                   |          | Opacity [range 0..100].                                                         |
| `point1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point1` (C#, Go)                                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 1.                                                                        |
| `point2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point2` (C#, Go)                                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 2.                                                                        |
| `point3` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point3` (C#, Go)                                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 3.                                                                        |
| `point4` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point4` (C#, Go)                                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 4.                                                                        |
| `point5` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point5` (C#, Go)                                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 5.                                                                        |
| `point6` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point6` (C#, Go)                                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 6.                                                                        |
| `point7` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point7` (C#, Go)                                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 7.                                                                        |
| `point8` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point8` (C#, Go)                                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point 8.                                                                        |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)       | `number` \| `null`                                   |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRConverter {#createVRConverter}

Create a configured `VR Converter` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRConverter(
    frameLayout,
    sourceProjection,
    sourceHorizontalFov,
    targetProjection,
    targetHorizontalFov,
    outputFrameWidth,
    tilt,
    pan,
    roll,
    invertRotation,
    sourceFullDomeFov,
    targetFullDomeFov
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRConverter(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRConverter(frameLayout, sourceProjection, sourceHorizontalFov, targetProjection, targetHorizontalFov, outputFrameWidth, tilt, pan, roll, invertRotation, sourceFullDomeFov, targetFullDomeFov);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRConverter(frameLayout, sourceProjection, sourceHorizontalFov, targetProjection, targetHorizontalFov, outputFrameWidth, tilt, pan, roll, invertRotation, sourceFullDomeFov, targetFullDomeFov);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_converter(frameLayout, sourceProjection, sourceHorizontalFov, targetProjection, targetHorizontalFov, outputFrameWidth, tilt, pan, roll, invertRotation, sourceFullDomeFov, targetFullDomeFov)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRConverter(ctx, options.CreateVRConverterOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_converter(CreateVRConverterOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_converter(frame_layout, source_projection, source_horizontal_fov, target_projection, target_horizontal_fov, output_frame_width, tilt, pan, roll, invert_rotation, source_full_dome_fov, target_full_dome_fov);
```

:::

**Parameters** (the fields of `CreateVRConverterOptions`)

| Name                                                                                                                                 | Type                | Required | Description                                                                                                                                                                                                      |
| ------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                          | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).                                                                                                                                  |
| `invertRotation` (TypeScript, WebAssembly, Java, Python) · `InvertRotation` (C#, Go) · `invert_rotation` (Rust, C++)                 | `boolean` \| `null` |          | Invert Rotation.                                                                                                                                                                                                 |
| `outputFrameWidth` (TypeScript, WebAssembly, Java, Python) · `OutputFrameWidth` (C#, Go) · `output_frame_width` (Rust, C++)          | `number` \| `null`  |          | Output Frame Width [range 0..16384].                                                                                                                                                                             |
| `pan` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pan` (C#, Go)                                                            | `number` \| `null`  |          | Pan (Y Axis).                                                                                                                                                                                                    |
| `roll` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roll` (C#, Go)                                                          | `number` \| `null`  |          | Roll (Z Axis).                                                                                                                                                                                                   |
| `sourceFullDomeFov` (TypeScript, WebAssembly, Java, Python) · `SourceFullDomeFov` (C#, Go) · `source_full_dome_fov` (Rust, C++)      | `number` \| `null`  |          | Source FullDome FOV [range 1..360].                                                                                                                                                                              |
| `sourceHorizontalFov` (TypeScript, WebAssembly, Java, Python) · `SourceHorizontalFov` (C#, Go) · `source_horizontal_fov` (Rust, C++) | `number` \| `null`  |          | Source Horizontal FOV [range 1..360].                                                                                                                                                                            |
| `sourceProjection` (TypeScript, WebAssembly, Java, Python) · `SourceProjection` (C#, Go) · `source_projection` (Rust, C++)           | `integer` \| `null` |          | Source Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)). |
| `targetFullDomeFov` (TypeScript, WebAssembly, Java, Python) · `TargetFullDomeFov` (C#, Go) · `target_full_dome_fov` (Rust, C++)      | `number` \| `null`  |          | Target FullDome FOV [range 1..360].                                                                                                                                                                              |
| `targetHorizontalFov` (TypeScript, WebAssembly, Java, Python) · `TargetHorizontalFov` (C#, Go) · `target_horizontal_fov` (Rust, C++) | `number` \| `null`  |          | Target Horizontal FOV [range 1..360].                                                                                                                                                                            |
| `targetProjection` (TypeScript, WebAssembly, Java, Python) · `TargetProjection` (C#, Go) · `target_projection` (Rust, C++)           | `integer` \| `null` |          | Target Projection (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)). |
| `tilt` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tilt` (C#, Go)                                                          | `number` \| `null`  |          | Tilt (X Axis).                                                                                                                                                                                                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRDeNoise {#createVRDeNoise}

Create a configured `VR De-Noise` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRDeNoise(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    noiseType,
    noiseLevel,
    detail
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRDeNoise(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRDeNoise(frameLayout, horizontalFieldOfView, verticalFieldOfView, noiseType, noiseLevel, detail);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRDeNoise(frameLayout, horizontalFieldOfView, verticalFieldOfView, noiseType, noiseLevel, detail);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_de_noise(frameLayout, horizontalFieldOfView, verticalFieldOfView, noiseType, noiseLevel, detail)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRDeNoise(ctx, options.CreateVRDeNoiseOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_de_noise(CreateVRDeNoiseOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_de_noise(frame_layout, horizontal_field_of_view, vertical_field_of_view, noise_type, noise_level, detail);
```

:::

**Parameters** (the fields of `CreateVRDeNoiseOptions`)

| Name                                                                                                                                        | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `detail` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Detail` (C#, Go)                                                             | `number` \| `null`  |          | Detail [range 0..100].                                                          |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                 | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++) | `number` \| `null`  |          | Horizontal Field of View [range 1..360].                                        |
| `noiseLevel` (TypeScript, WebAssembly, Java, Python) · `NoiseLevel` (C#, Go) · `noise_level` (Rust, C++)                                    | `number` \| `null`  |          | Noise Level [range 0..100].                                                     |
| `noiseType` (TypeScript, WebAssembly, Java, Python) · `NoiseType` (C#, Go) · `noise_type` (Rust, C++)                                       | `integer` \| `null` |          | Noise Type (0: Random Valued, 1: Salt-and-Pepper).                              |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)       | `number` \| `null`  |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRDigitalGlitch {#createVRDigitalGlitch}

Create a configured `VR Digital Glitch` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRDigitalGlitch(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    poiScale,
    poiAspect,
    masterAmplitude,
    distortionRate,
    distortionComplexity,
    distortionEvolution,
    evolutionOptionsCycleEvolution,
    evolutionOptionsCycle,
    geometricDistortion,
    geometryDistortionX,
    geometryDistortionY,
    geometryDistortionZ,
    geometricHorizontalDisplacement,
    geometricVerticalDisplacement,
    colorDistortion,
    colorEvolution,
    colorRedOffset,
    colorGreenOffset,
    colorBlueOffset,
    scanlines,
    scanlineSpacing,
    targetTilt,
    targetPan,
    targetRadius,
    targetFeather,
    transformScaleX,
    transformScaleY,
    transformScaleZ,
    transformTranslateX,
    transformTranslateY,
    transformTranslateZ,
    subSettingsSubInfluence,
    subSettingsSubScaling,
    noiseStrength,
    noiseQuantity,
    noiseScale,
    noiseEvolution,
    noiseColorNoise,
    randomSeed
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRDigitalGlitch(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRDigitalGlitch(frameLayout, horizontalFieldOfView, verticalFieldOfView, poiScale, poiAspect, masterAmplitude, distortionRate, distortionComplexity, distortionEvolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, geometricDistortion, geometryDistortionX, geometryDistortionY, geometryDistortionZ, geometricHorizontalDisplacement, geometricVerticalDisplacement, colorDistortion, colorEvolution, colorRedOffset, colorGreenOffset, colorBlueOffset, scanlines, scanlineSpacing, targetTilt, targetPan, targetRadius, targetFeather, transformScaleX, transformScaleY, transformScaleZ, transformTranslateX, transformTranslateY, transformTranslateZ, subSettingsSubInfluence, subSettingsSubScaling, noiseStrength, noiseQuantity, noiseScale, noiseEvolution, noiseColorNoise, randomSeed);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRDigitalGlitch(frameLayout, horizontalFieldOfView, verticalFieldOfView, poiScale, poiAspect, masterAmplitude, distortionRate, distortionComplexity, distortionEvolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, geometricDistortion, geometryDistortionX, geometryDistortionY, geometryDistortionZ, geometricHorizontalDisplacement, geometricVerticalDisplacement, colorDistortion, colorEvolution, colorRedOffset, colorGreenOffset, colorBlueOffset, scanlines, scanlineSpacing, targetTilt, targetPan, targetRadius, targetFeather, transformScaleX, transformScaleY, transformScaleZ, transformTranslateX, transformTranslateY, transformTranslateZ, subSettingsSubInfluence, subSettingsSubScaling, noiseStrength, noiseQuantity, noiseScale, noiseEvolution, noiseColorNoise, randomSeed);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_digital_glitch(frameLayout, horizontalFieldOfView, verticalFieldOfView, poiScale, poiAspect, masterAmplitude, distortionRate, distortionComplexity, distortionEvolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, geometricDistortion, geometryDistortionX, geometryDistortionY, geometryDistortionZ, geometricHorizontalDisplacement, geometricVerticalDisplacement, colorDistortion, colorEvolution, colorRedOffset, colorGreenOffset, colorBlueOffset, scanlines, scanlineSpacing, targetTilt, targetPan, targetRadius, targetFeather, transformScaleX, transformScaleY, transformScaleZ, transformTranslateX, transformTranslateY, transformTranslateZ, subSettingsSubInfluence, subSettingsSubScaling, noiseStrength, noiseQuantity, noiseScale, noiseEvolution, noiseColorNoise, randomSeed)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRDigitalGlitch(ctx, options.CreateVRDigitalGlitchOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_digital_glitch(CreateVRDigitalGlitchOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_digital_glitch(frame_layout, horizontal_field_of_view, vertical_field_of_view, poi_scale, poi_aspect, master_amplitude, distortion_rate, distortion_complexity, distortion_evolution, evolution_options_cycle_evolution, evolution_options_cycle, geometric_distortion, geometry_distortion_x, geometry_distortion_y, geometry_distortion_z, geometric_horizontal_displacement, geometric_vertical_displacement, color_distortion, color_evolution, color_red_offset, color_green_offset, color_blue_offset, scanlines, scanline_spacing, target_tilt, target_pan, target_radius, target_feather, transform_scale_x, transform_scale_y, transform_scale_z, transform_translate_x, transform_translate_y, transform_translate_z, sub_settings_sub_influence, sub_settings_sub_scaling, noise_strength, noise_quantity, noise_scale, noise_evolution, noise_color_noise, random_seed);
```

:::

**Parameters** (the fields of `CreateVRDigitalGlitchOptions`)

| Name                                                                                                                                                                     | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `colorBlueOffset` (TypeScript, WebAssembly, Java, Python) · `ColorBlueOffset` (C#, Go) · `color_blue_offset` (Rust, C++)                                                 | `number` \| `null`  |          | Blue Offset [range -10..10].                                                    |
| `colorDistortion` (TypeScript, WebAssembly, Java, Python) · `ColorDistortion` (C#, Go) · `color_distortion` (Rust, C++)                                                  | `number` \| `null`  |          | Color Distortion [range 0..100].                                                |
| `colorEvolution` (TypeScript, WebAssembly, Java, Python) · `ColorEvolution` (C#, Go) · `color_evolution` (Rust, C++)                                                     | `number` \| `null`  |          | Color Evolution.                                                                |
| `colorGreenOffset` (TypeScript, WebAssembly, Java, Python) · `ColorGreenOffset` (C#, Go) · `color_green_offset` (Rust, C++)                                              | `number` \| `null`  |          | Green Offset [range -10..10].                                                   |
| `colorRedOffset` (TypeScript, WebAssembly, Java, Python) · `ColorRedOffset` (C#, Go) · `color_red_offset` (Rust, C++)                                                    | `number` \| `null`  |          | Red Offset [range -10..10].                                                     |
| `distortionComplexity` (TypeScript, WebAssembly, Java, Python) · `DistortionComplexity` (C#, Go) · `distortion_complexity` (Rust, C++)                                   | `number` \| `null`  |          | Distortion Complexity [range 1..100].                                           |
| `distortionEvolution` (TypeScript, WebAssembly, Java, Python) · `DistortionEvolution` (C#, Go) · `distortion_evolution` (Rust, C++)                                      | `number` \| `null`  |          | Distortion Evolution.                                                           |
| `distortionRate` (TypeScript, WebAssembly, Java, Python) · `DistortionRate` (C#, Go) · `distortion_rate` (Rust, C++)                                                     | `number` \| `null`  |          | Distortion Rate [range 0..60].                                                  |
| `evolutionOptionsCycle` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycle` (C#, Go) · `evolution_options_cycle` (Rust, C++)                               | `number` \| `null`  |          | Cycle (in Revolutions) [range 1..1000].                                         |
| `evolutionOptionsCycleEvolution` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycleEvolution` (C#, Go) · `evolution_options_cycle_evolution` (Rust, C++)   | `boolean` \| `null` |          | Cycle Evolution.                                                                |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                                              | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `geometricDistortion` (TypeScript, WebAssembly, Java, Python) · `GeometricDistortion` (C#, Go) · `geometric_distortion` (Rust, C++)                                      | `number` \| `null`  |          | Geometric Distortion [range 0..100].                                            |
| `geometricHorizontalDisplacement` (TypeScript, WebAssembly, Java, Python) · `GeometricHorizontalDisplacement` (C#, Go) · `geometric_horizontal_displacement` (Rust, C++) | `number` \| `null`  |          | Horizontal Displacement [range 0..400].                                         |
| `geometricVerticalDisplacement` (TypeScript, WebAssembly, Java, Python) · `GeometricVerticalDisplacement` (C#, Go) · `geometric_vertical_displacement` (Rust, C++)       | `number` \| `null`  |          | Vertical Displacement [range 0..400].                                           |
| `geometryDistortionX` (TypeScript, WebAssembly, Java, Python) · `GeometryDistortionX` (C#, Go) · `geometry_distortion_x` (Rust, C++)                                     | `number` \| `null`  |          | Geometry Distortion X [range 0..400].                                           |
| `geometryDistortionY` (TypeScript, WebAssembly, Java, Python) · `GeometryDistortionY` (C#, Go) · `geometry_distortion_y` (Rust, C++)                                     | `number` \| `null`  |          | Geometry Distortion Y [range 0..400].                                           |
| `geometryDistortionZ` (TypeScript, WebAssembly, Java, Python) · `GeometryDistortionZ` (C#, Go) · `geometry_distortion_z` (Rust, C++)                                     | `number` \| `null`  |          | Geometry Distortion Z [range 0..400].                                           |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++)                              | `number` \| `null`  |          | Horizontal Field of View [range 1..360].                                        |
| `masterAmplitude` (TypeScript, WebAssembly, Java, Python) · `MasterAmplitude` (C#, Go) · `master_amplitude` (Rust, C++)                                                  | `number` \| `null`  |          | Master Amplitude [range 0..500].                                                |
| `noiseColorNoise` (TypeScript, WebAssembly, Java, Python) · `NoiseColorNoise` (C#, Go) · `noise_color_noise` (Rust, C++)                                                 | `number` \| `null`  |          | Color Noise [range 0..100].                                                     |
| `noiseEvolution` (TypeScript, WebAssembly, Java, Python) · `NoiseEvolution` (C#, Go) · `noise_evolution` (Rust, C++)                                                     | `number` \| `null`  |          | Noise Evolution.                                                                |
| `noiseQuantity` (TypeScript, WebAssembly, Java, Python) · `NoiseQuantity` (C#, Go) · `noise_quantity` (Rust, C++)                                                        | `number` \| `null`  |          | Noise Quantity [range 0..100].                                                  |
| `noiseScale` (TypeScript, WebAssembly, Java, Python) · `NoiseScale` (C#, Go) · `noise_scale` (Rust, C++)                                                                 | `number` \| `null`  |          | Noise Scale [range 1..100].                                                     |
| `noiseStrength` (TypeScript, WebAssembly, Java, Python) · `NoiseStrength` (C#, Go) · `noise_strength` (Rust, C++)                                                        | `number` \| `null`  |          | Noise Strength [range 0..100].                                                  |
| `poiAspect` (TypeScript, WebAssembly, Java, Python) · `PoiAspect` (C#, Go) · `poi_aspect` (Rust, C++)                                                                    | `number` \| `null`  |          | POI Aspect [range 0.01..100].                                                   |
| `poiScale` (TypeScript, WebAssembly, Java, Python) · `PoiScale` (C#, Go) · `poi_scale` (Rust, C++)                                                                       | `number` \| `null`  |          | POI Scale [range 0..1000].                                                      |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                                                 | `number` \| `null`  |          | Random Seed [range 0..10000].                                                   |
| `scanlineSpacing` (TypeScript, WebAssembly, Java, Python) · `ScanlineSpacing` (C#, Go) · `scanline_spacing` (Rust, C++)                                                  | `number` \| `null`  |          | Scanline Spacing [range 2..100].                                                |
| `scanlines` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scanlines` (C#, Go)                                                                                    | `number` \| `null`  |          | Scanlines [range 0..100].                                                       |
| `subSettingsSubInfluence` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubInfluence` (C#, Go) · `sub_settings_sub_influence` (Rust, C++)                        | `number` \| `null`  |          | Sub Influence [range 0..100].                                                   |
| `subSettingsSubScaling` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubScaling` (C#, Go) · `sub_settings_sub_scaling` (Rust, C++)                              | `number` \| `null`  |          | Sub Scaling [range 10..100].                                                    |
| `targetFeather` (TypeScript, WebAssembly, Java, Python) · `TargetFeather` (C#, Go) · `target_feather` (Rust, C++)                                                        | `number` \| `null`  |          | Target Feather [range 0..180].                                                  |
| `targetPan` (TypeScript, WebAssembly, Java, Python) · `TargetPan` (C#, Go) · `target_pan` (Rust, C++)                                                                    | `number` \| `null`  |          | Target Pan.                                                                     |
| `targetRadius` (TypeScript, WebAssembly, Java, Python) · `TargetRadius` (C#, Go) · `target_radius` (Rust, C++)                                                           | `number` \| `null`  |          | Target Radius [range 0..180].                                                   |
| `targetTilt` (TypeScript, WebAssembly, Java, Python) · `TargetTilt` (C#, Go) · `target_tilt` (Rust, C++)                                                                 | `number` \| `null`  |          | Target Tilt.                                                                    |
| `transformScaleX` (TypeScript, WebAssembly, Java, Python) · `TransformScaleX` (C#, Go) · `transform_scale_x` (Rust, C++)                                                 | `number` \| `null`  |          | Scale X [range 1..10000].                                                       |
| `transformScaleY` (TypeScript, WebAssembly, Java, Python) · `TransformScaleY` (C#, Go) · `transform_scale_y` (Rust, C++)                                                 | `number` \| `null`  |          | Scale Y [range 1..10000].                                                       |
| `transformScaleZ` (TypeScript, WebAssembly, Java, Python) · `TransformScaleZ` (C#, Go) · `transform_scale_z` (Rust, C++)                                                 | `number` \| `null`  |          | Scale Z [range 1..10000].                                                       |
| `transformTranslateX` (TypeScript, WebAssembly, Java, Python) · `TransformTranslateX` (C#, Go) · `transform_translate_x` (Rust, C++)                                     | `number` \| `null`  |          | Translate X [range -10000..10000].                                              |
| `transformTranslateY` (TypeScript, WebAssembly, Java, Python) · `TransformTranslateY` (C#, Go) · `transform_translate_y` (Rust, C++)                                     | `number` \| `null`  |          | Translate Y [range -10000..10000].                                              |
| `transformTranslateZ` (TypeScript, WebAssembly, Java, Python) · `TransformTranslateZ` (C#, Go) · `transform_translate_z` (Rust, C++)                                     | `number` \| `null`  |          | Translate Z [range -10000..10000].                                              |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)                                    | `number` \| `null`  |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRFractalNoise {#createVRFractalNoise}

Create a configured `VR Fractal Noise` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRFractalNoise(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    fractalType,
    contrast,
    brightness,
    invert,
    complexity,
    evolution,
    transformScale,
    transformTilt,
    transformPan,
    transformRoll,
    subSettingsSubInfluence,
    subSettingsSubScaling,
    subSettingsSubTilt,
    subSettingsSubPan,
    subSettingsSubRoll,
    randomSeed,
    opacity,
    blendingMode
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRFractalNoise(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRFractalNoise(frameLayout, horizontalFieldOfView, verticalFieldOfView, fractalType, contrast, brightness, invert, complexity, evolution, transformScale, transformTilt, transformPan, transformRoll, subSettingsSubInfluence, subSettingsSubScaling, subSettingsSubTilt, subSettingsSubPan, subSettingsSubRoll, randomSeed, opacity, blendingMode);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRFractalNoise(frameLayout, horizontalFieldOfView, verticalFieldOfView, fractalType, contrast, brightness, invert, complexity, evolution, transformScale, transformTilt, transformPan, transformRoll, subSettingsSubInfluence, subSettingsSubScaling, subSettingsSubTilt, subSettingsSubPan, subSettingsSubRoll, randomSeed, opacity, blendingMode);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_fractal_noise(frameLayout, horizontalFieldOfView, verticalFieldOfView, fractalType, contrast, brightness, invert, complexity, evolution, transformScale, transformTilt, transformPan, transformRoll, subSettingsSubInfluence, subSettingsSubScaling, subSettingsSubTilt, subSettingsSubPan, subSettingsSubRoll, randomSeed, opacity, blendingMode)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRFractalNoise(ctx, options.CreateVRFractalNoiseOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_fractal_noise(CreateVRFractalNoiseOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_fractal_noise(frame_layout, horizontal_field_of_view, vertical_field_of_view, fractal_type, contrast, brightness, invert, complexity, evolution, transform_scale, transform_tilt, transform_pan, transform_roll, sub_settings_sub_influence, sub_settings_sub_scaling, sub_settings_sub_tilt, sub_settings_sub_pan, sub_settings_sub_roll, random_seed, opacity, blending_mode);
```

:::

**Parameters** (the fields of `CreateVRFractalNoiseOptions`)

| Name                                                                                                                                              | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                                    | `integer` \| `null` |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay). |
| `brightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brightness` (C#, Go)                                                           | `number` \| `null`  |          | Brightness [range -10000..10000].                                               |
| `complexity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Complexity` (C#, Go)                                                           | `number` \| `null`  |          | Complexity [range 1..20].                                                       |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)                                                               | `number` \| `null`  |          | Contrast [range 0..10000].                                                      |
| `evolution` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Evolution` (C#, Go)                                                             | `number` \| `null`  |          | Evolution.                                                                      |
| `fractalType` (TypeScript, WebAssembly, Java, Python) · `FractalType` (C#, Go) · `fractal_type` (Rust, C++)                                       | `integer` \| `null` |          | Fractal Type (0: Basic, 1: Turbulent Sharp, 2: Max, 3: Strings).                |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                       | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++)       | `number` \| `null`  |          | Horizontal Field of View [range 1..360].                                        |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                                                   | `boolean` \| `null` |          | Invert.                                                                         |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                                 | `number` \| `null`  |          | Opacity [range 0..100].                                                         |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                          | `number` \| `null`  |          | Random Seed [range 0..10000].                                                   |
| `subSettingsSubInfluence` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubInfluence` (C#, Go) · `sub_settings_sub_influence` (Rust, C++) | `number` \| `null`  |          | Sub Influence [range 0..100].                                                   |
| `subSettingsSubPan` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubPan` (C#, Go) · `sub_settings_sub_pan` (Rust, C++)                   | `number` \| `null`  |          | Sub Pan (Y Axis).                                                               |
| `subSettingsSubRoll` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubRoll` (C#, Go) · `sub_settings_sub_roll` (Rust, C++)                | `number` \| `null`  |          | Sub Roll (Z Axis).                                                              |
| `subSettingsSubScaling` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubScaling` (C#, Go) · `sub_settings_sub_scaling` (Rust, C++)       | `number` \| `null`  |          | Sub Scaling [range 10..100].                                                    |
| `subSettingsSubTilt` (TypeScript, WebAssembly, Java, Python) · `SubSettingsSubTilt` (C#, Go) · `sub_settings_sub_tilt` (Rust, C++)                | `number` \| `null`  |          | Sub Tilt (X Axis).                                                              |
| `transformPan` (TypeScript, WebAssembly, Java, Python) · `TransformPan` (C#, Go) · `transform_pan` (Rust, C++)                                    | `number` \| `null`  |          | Pan (Y Axis).                                                                   |
| `transformRoll` (TypeScript, WebAssembly, Java, Python) · `TransformRoll` (C#, Go) · `transform_roll` (Rust, C++)                                 | `number` \| `null`  |          | Roll (Z Axis).                                                                  |
| `transformScale` (TypeScript, WebAssembly, Java, Python) · `TransformScale` (C#, Go) · `transform_scale` (Rust, C++)                              | `number` \| `null`  |          | Scale [range 1..10000].                                                         |
| `transformTilt` (TypeScript, WebAssembly, Java, Python) · `TransformTilt` (C#, Go) · `transform_tilt` (Rust, C++)                                 | `number` \| `null`  |          | Tilt (X Axis).                                                                  |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)             | `number` \| `null`  |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRGlow {#createVRGlow}

Create a configured `VR Glow` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRGlow(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    luminanceThreshold,
    glowRadius,
    glowBrightness,
    glowSaturation,
    useTintColor,
    tintColor
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRGlow(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRGlow(frameLayout, horizontalFieldOfView, verticalFieldOfView, luminanceThreshold, glowRadius, glowBrightness, glowSaturation, useTintColor, tintColor);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRGlow(frameLayout, horizontalFieldOfView, verticalFieldOfView, luminanceThreshold, glowRadius, glowBrightness, glowSaturation, useTintColor, tintColor);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_glow(frameLayout, horizontalFieldOfView, verticalFieldOfView, luminanceThreshold, glowRadius, glowBrightness, glowSaturation, useTintColor, tintColor)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRGlow(ctx, options.CreateVRGlowOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_glow(CreateVRGlowOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_glow(frame_layout, horizontal_field_of_view, vertical_field_of_view, luminance_threshold, glow_radius, glow_brightness, glow_saturation, use_tint_color, tint_color);
```

:::

**Parameters** (the fields of `CreateVRGlowOptions`)

| Name                                                                                                                                        | Type                                               | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------------------------------------- |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                 | `integer` \| `null`                                |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `glowBrightness` (TypeScript, WebAssembly, Java, Python) · `GlowBrightness` (C#, Go) · `glow_brightness` (Rust, C++)                        | `number` \| `null`                                 |          | Glow Brightness [range 0..1000].                                                |
| `glowRadius` (TypeScript, WebAssembly, Java, Python) · `GlowRadius` (C#, Go) · `glow_radius` (Rust, C++)                                    | `number` \| `null`                                 |          | Glow Radius [range 0..1000].                                                    |
| `glowSaturation` (TypeScript, WebAssembly, Java, Python) · `GlowSaturation` (C#, Go) · `glow_saturation` (Rust, C++)                        | `number` \| `null`                                 |          | Glow Saturation [range 0..400].                                                 |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++) | `number` \| `null`                                 |          | Horizontal Field of View [range 1..360].                                        |
| `luminanceThreshold` (TypeScript, WebAssembly, Java, Python) · `LuminanceThreshold` (C#, Go) · `luminance_threshold` (Rust, C++)            | `number` \| `null`                                 |          | Luma Threshold [range 0..100].                                                  |
| `tintColor` (TypeScript, WebAssembly, Java, Python) · `TintColor` (C#, Go) · `tint_color` (Rust, C++)                                       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Tint Color.                                                                     |
| `useTintColor` (TypeScript, WebAssembly, Java, Python) · `UseTintColor` (C#, Go) · `use_tint_color` (Rust, C++)                             | `boolean` \| `null`                                |          | Use Tint Color.                                                                 |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)       | `number` \| `null`                                 |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRPlaneToSphere {#createVRPlaneToSphere}

Create a configured `VR Plane to Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRPlaneToSphere(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    scale,
    stereoDisparity,
    feather,
    tilt,
    pan,
    roll,
    rotateProjectionTilt,
    rotateProjectionPan,
    rotateProjectionRoll
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRPlaneToSphere(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRPlaneToSphere(frameLayout, horizontalFieldOfView, verticalFieldOfView, scale, stereoDisparity, feather, tilt, pan, roll, rotateProjectionTilt, rotateProjectionPan, rotateProjectionRoll);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRPlaneToSphere(frameLayout, horizontalFieldOfView, verticalFieldOfView, scale, stereoDisparity, feather, tilt, pan, roll, rotateProjectionTilt, rotateProjectionPan, rotateProjectionRoll);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_plane_to_sphere(frameLayout, horizontalFieldOfView, verticalFieldOfView, scale, stereoDisparity, feather, tilt, pan, roll, rotateProjectionTilt, rotateProjectionPan, rotateProjectionRoll)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRPlaneToSphere(ctx, options.CreateVRPlaneToSphereOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_plane_to_sphere(CreateVRPlaneToSphereOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_plane_to_sphere(frame_layout, horizontal_field_of_view, vertical_field_of_view, scale, stereo_disparity, feather, tilt, pan, roll, rotate_projection_tilt, rotate_projection_pan, rotate_projection_roll);
```

:::

**Parameters** (the fields of `CreateVRPlaneToSphereOptions`)

| Name                                                                                                                                        | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                                                           | `number` \| `null`  |          | Feather [range 0..100].                                                         |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                 | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++) | `number` \| `null`  |          | Horizontal Field of View [range 1..360].                                        |
| `pan` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pan` (C#, Go)                                                                   | `number` \| `null`  |          | Pan (Y Axis).                                                                   |
| `roll` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roll` (C#, Go)                                                                 | `number` \| `null`  |          | Roll (Z Axis).                                                                  |
| `rotateProjectionPan` (TypeScript, WebAssembly, Java, Python) · `RotateProjectionPan` (C#, Go) · `rotate_projection_pan` (Rust, C++)        | `number` \| `null`  |          | Projection Pan (Y Axis).                                                        |
| `rotateProjectionRoll` (TypeScript, WebAssembly, Java, Python) · `RotateProjectionRoll` (C#, Go) · `rotate_projection_roll` (Rust, C++)     | `number` \| `null`  |          | Projection Roll (Z Axis).                                                       |
| `rotateProjectionTilt` (TypeScript, WebAssembly, Java, Python) · `RotateProjectionTilt` (C#, Go) · `rotate_projection_tilt` (Rust, C++)     | `number` \| `null`  |          | Projection Tilt (X Axis).                                                       |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                               | `number` \| `null`  |          | Scale (Degrees) [range 1..179].                                                 |
| `stereoDisparity` (TypeScript, WebAssembly, Java, Python) · `StereoDisparity` (C#, Go) · `stereo_disparity` (Rust, C++)                     | `number` \| `null`  |          | Stereo Disparity (Degrees) [range -90..90].                                     |
| `tilt` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tilt` (C#, Go)                                                                 | `number` \| `null`  |          | Tilt (X Axis).                                                                  |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)       | `number` \| `null`  |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRRotateSphere {#createVRRotateSphere}

Create a configured `VR Rotate Sphere` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRRotateSphere(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    invertRotation,
    tilt,
    pan,
    roll
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRRotateSphere(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRRotateSphere(frameLayout, horizontalFieldOfView, verticalFieldOfView, invertRotation, tilt, pan, roll);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRRotateSphere(frameLayout, horizontalFieldOfView, verticalFieldOfView, invertRotation, tilt, pan, roll);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_rotate_sphere(frameLayout, horizontalFieldOfView, verticalFieldOfView, invertRotation, tilt, pan, roll)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRRotateSphere(ctx, options.CreateVRRotateSphereOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_rotate_sphere(CreateVRRotateSphereOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_rotate_sphere(frame_layout, horizontal_field_of_view, vertical_field_of_view, invert_rotation, tilt, pan, roll);
```

:::

**Parameters** (the fields of `CreateVRRotateSphereOptions`)

| Name                                                                                                                                        | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                 | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++) | `number` \| `null`  |          | Horizontal Field of View [range 1..360].                                        |
| `invertRotation` (TypeScript, WebAssembly, Java, Python) · `InvertRotation` (C#, Go) · `invert_rotation` (Rust, C++)                        | `boolean` \| `null` |          | Invert Rotation.                                                                |
| `pan` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pan` (C#, Go)                                                                   | `number` \| `null`  |          | Pan (Y Axis).                                                                   |
| `roll` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roll` (C#, Go)                                                                 | `number` \| `null`  |          | Roll (Z Axis).                                                                  |
| `tilt` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tilt` (C#, Go)                                                                 | `number` \| `null`  |          | Tilt (X Axis).                                                                  |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)       | `number` \| `null`  |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRSharpen {#createVRSharpen}

Create a configured `VR Sharpen` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRSharpen(
    frameLayout,
    horizontalFieldOfView,
    verticalFieldOfView,
    sharpenAmount
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRSharpen(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRSharpen(frameLayout, horizontalFieldOfView, verticalFieldOfView, sharpenAmount);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRSharpen(frameLayout, horizontalFieldOfView, verticalFieldOfView, sharpenAmount);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_sharpen(frameLayout, horizontalFieldOfView, verticalFieldOfView, sharpenAmount)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRSharpen(ctx, options.CreateVRSharpenOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_sharpen(CreateVRSharpenOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_sharpen(frame_layout, horizontal_field_of_view, vertical_field_of_view, sharpen_amount);
```

:::

**Parameters** (the fields of `CreateVRSharpenOptions`)

| Name                                                                                                                                        | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                                 | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side). |
| `horizontalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalFieldOfView` (C#, Go) · `horizontal_field_of_view` (Rust, C++) | `number` \| `null`  |          | Horizontal Field of View [range 1..360].                                        |
| `sharpenAmount` (TypeScript, WebAssembly, Java, Python) · `SharpenAmount` (C#, Go) · `sharpen_amount` (Rust, C++)                           | `number` \| `null`  |          | Sharpen Amount [range 0..100].                                                  |
| `verticalFieldOfView` (TypeScript, WebAssembly, Java, Python) · `VerticalFieldOfView` (C#, Go) · `vertical_field_of_view` (Rust, C++)       | `number` \| `null`  |          | Vertical Field of View [range 1..180].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVRSphereToPlane {#createVRSphereToPlane}

Create a configured `VR Sphere to Plane` Immersive Video effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ImmersiveVideoEffects.createVRSphereToPlane(
    frameLayout,
    inputFormat,
    outputFrameWidth,
    outputFrameRatio,
    horizontalFov,
    tilt,
    pan,
    roll,
    invertRotation
);
```

```ts [WebAssembly]
const result = ImmersiveVideoEffects.createVRSphereToPlane(options);
```

```csharp [C#]
var result = ImmersiveVideoEffects.CreateVRSphereToPlane(frameLayout, inputFormat, outputFrameWidth, outputFrameRatio, horizontalFov, tilt, pan, roll, invertRotation);
```

```java [Java]
var result = ImmersiveVideoEffects.createVRSphereToPlane(frameLayout, inputFormat, outputFrameWidth, outputFrameRatio, horizontalFov, tilt, pan, roll, invertRotation);
```

```python [Python]
result = ImmersiveVideoEffects.create_vr_sphere_to_plane(frameLayout, inputFormat, outputFrameWidth, outputFrameRatio, horizontalFov, tilt, pan, roll, invertRotation)
```

```go [Go]
result, _, err := client.ImmersiveVideoEffects.CreateVRSphereToPlane(ctx, options.CreateVRSphereToPlaneOptions{})
```

```rust [Rust]
let result = ImmersiveVideoEffects::create_vr_sphere_to_plane(CreateVRSphereToPlaneOptions::default())?;
```

```cpp [C++]
auto result = ImmersiveVideoEffects::create_vr_sphere_to_plane(frame_layout, input_format, output_frame_width, output_frame_ratio, horizontal_fov, tilt, pan, roll, invert_rotation);
```

:::

**Parameters** (the fields of `CreateVRSphereToPlaneOptions`)

| Name                                                                                                                        | Type                | Required | Description                                                                                                                                                                                                 |
| --------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frameLayout` (TypeScript, WebAssembly, Java, Python) · `FrameLayout` (C#, Go) · `frame_layout` (Rust, C++)                 | `integer` \| `null` |          | Frame Layout (0: Monoscopic, 1: Stereo - Over/Under, 2: Stereo - Side by Side).                                                                                                                             |
| `horizontalFov` (TypeScript, WebAssembly, Java, Python) · `HorizontalFov` (C#, Go) · `horizontal_fov` (Rust, C++)           | `number` \| `null`  |          | Horizontal FOV [range 1..179].                                                                                                                                                                              |
| `inputFormat` (TypeScript, WebAssembly, Java, Python) · `InputFormat` (C#, Go) · `input_format` (Rust, C++)                 | `integer` \| `null` |          | Input Format (0: Equirectangular 2:1, 1: Cube-map 4:3, 2: Cube-map Pano2VR 3:2, 3: Cube-map GearVR 6:1, 4: Sphere-map, 5: 2D Source, 6: Cube-map Facebook 3:2, 7: Cube-map EAC 3:2, 8: Fisheye (FullDome)). |
| `invertRotation` (TypeScript, WebAssembly, Java, Python) · `InvertRotation` (C#, Go) · `invert_rotation` (Rust, C++)        | `boolean` \| `null` |          | Invert Rotation.                                                                                                                                                                                            |
| `outputFrameRatio` (TypeScript, WebAssembly, Java, Python) · `OutputFrameRatio` (C#, Go) · `output_frame_ratio` (Rust, C++) | `number` \| `null`  |          | Output Frame Ratio [range 0..20].                                                                                                                                                                           |
| `outputFrameWidth` (TypeScript, WebAssembly, Java, Python) · `OutputFrameWidth` (C#, Go) · `output_frame_width` (Rust, C++) | `number` \| `null`  |          | Output Frame Width [range 0..16384].                                                                                                                                                                        |
| `pan` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pan` (C#, Go)                                                   | `number` \| `null`  |          | Pan (Y Axis).                                                                                                                                                                                               |
| `roll` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roll` (C#, Go)                                                 | `number` \| `null`  |          | Roll (Z Axis).                                                                                                                                                                                              |
| `tilt` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tilt` (C#, Go)                                                 | `number` \| `null`  |          | Tilt (X Axis).                                                                                                                                                                                              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
