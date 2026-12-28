---
title: PerspectiveEffects
outline: [2]
---

# PerspectiveEffects

A library class: its methods are called on the class itself.

| Method                                            | Summary                                                                                                      |
| ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| [create3DCameraTracker](#create3DCameraTracker)   | Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults. |
| [create3DGlasses](#create3DGlasses)               | Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.        |
| [createBevelAlpha](#createBevelAlpha)             | Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.       |
| [createBevelEdges](#createBevelEdges)             | Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.       |
| [createCylinderWrap](#createCylinderWrap)         | Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.     |
| [createDropShadow](#createDropShadow)             | Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.       |
| [createEnvironmentMap](#createEnvironmentMap)     | Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.   |
| [createRadialShadow](#createRadialShadow)         | Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.     |
| [createSphereWrap](#createSphereWrap)             | Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.       |
| [createSurfaceSpotlight](#createSurfaceSpotlight) | Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults. |

## create3DCameraTracker {#create3DCameraTracker}

Create a configured `3D Camera Tracker` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.create3DCameraTracker(
    shotType,
    horizontalAngleOfView,
    showTrackPoints,
    renderTrackPoints,
    trackPointSize,
    targetSize,
    advancedSolveMethod,
    advancedDetailedAnalysis,
    advancedLensDistortion,
    advancedUndistort,
    advancedAutoDeletePoints,
    advancedHideWarningBanner
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.create3DCameraTracker(options);
```

```csharp [C#]
var result = PerspectiveEffects.Create3DCameraTracker(shotType, horizontalAngleOfView, showTrackPoints, renderTrackPoints, trackPointSize, targetSize, advancedSolveMethod, advancedDetailedAnalysis, advancedLensDistortion, advancedUndistort, advancedAutoDeletePoints, advancedHideWarningBanner);
```

```java [Java]
var result = PerspectiveEffects.create3DCameraTracker(shotType, horizontalAngleOfView, showTrackPoints, renderTrackPoints, trackPointSize, targetSize, advancedSolveMethod, advancedDetailedAnalysis, advancedLensDistortion, advancedUndistort, advancedAutoDeletePoints, advancedHideWarningBanner);
```

```python [Python]
result = PerspectiveEffects.create3_d_camera_tracker(shotType, horizontalAngleOfView, showTrackPoints, renderTrackPoints, trackPointSize, targetSize, advancedSolveMethod, advancedDetailedAnalysis, advancedLensDistortion, advancedUndistort, advancedAutoDeletePoints, advancedHideWarningBanner)
```

```go [Go]
result, _, err := client.PerspectiveEffects.Create3DCameraTracker(ctx, options.Create3DCameraTrackerOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create3_d_camera_tracker(Create3DCameraTrackerOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create3_d_camera_tracker(shot_type, horizontal_angle_of_view, show_track_points, render_track_points, track_point_size, target_size, advanced_solve_method, advanced_detailed_analysis, advanced_lens_distortion, advanced_undistort, advanced_auto_delete_points, advanced_hide_warning_banner);
```

:::

**Parameters** (the fields of `Create3DCameraTrackerOptions`)

| Name                                                                                                                                                    | Type                | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------- |
| `advancedAutoDeletePoints` (TypeScript, WebAssembly, Java, Python) · `AdvancedAutoDeletePoints` (C#, Go) · `advanced_auto_delete_points` (Rust, C++)    | `boolean` \| `null` |          | Auto-delete Points Across Time.                                                 |
| `advancedDetailedAnalysis` (TypeScript, WebAssembly, Java, Python) · `AdvancedDetailedAnalysis` (C#, Go) · `advanced_detailed_analysis` (Rust, C++)     | `boolean` \| `null` |          | Detailed Analysis.                                                              |
| `advancedHideWarningBanner` (TypeScript, WebAssembly, Java, Python) · `AdvancedHideWarningBanner` (C#, Go) · `advanced_hide_warning_banner` (Rust, C++) | `boolean` \| `null` |          | Hide Warning Banner.                                                            |
| `advancedLensDistortion` (TypeScript, WebAssembly, Java, Python) · `AdvancedLensDistortion` (C#, Go) · `advanced_lens_distortion` (Rust, C++)           | `boolean` \| `null` |          | Solve Lens Distortion.                                                          |
| `advancedSolveMethod` (TypeScript, WebAssembly, Java, Python) · `AdvancedSolveMethod` (C#, Go) · `advanced_solve_method` (Rust, C++)                    | `integer` \| `null` |          | Solve Method (0: Auto Detect, 1: Typical, 2: Mostly Flat Scene, 3: Tripod Pan). |
| `advancedUndistort` (TypeScript, WebAssembly, Java, Python) · `AdvancedUndistort` (C#, Go) · `advanced_undistort` (Rust, C++)                           | `boolean` \| `null` |          | Undistort Footage.                                                              |
| `horizontalAngleOfView` (TypeScript, WebAssembly, Java, Python) · `HorizontalAngleOfView` (C#, Go) · `horizontal_angle_of_view` (Rust, C++)             | `number` \| `null`  |          | Horizontal Angle of View [range 1..170].                                        |
| `renderTrackPoints` (TypeScript, WebAssembly, Java, Python) · `RenderTrackPoints` (C#, Go) · `render_track_points` (Rust, C++)                          | `boolean` \| `null` |          | Render Track Points.                                                            |
| `shotType` (TypeScript, WebAssembly, Java, Python) · `ShotType` (C#, Go) · `shot_type` (Rust, C++)                                                      | `integer` \| `null` |          | Shot Type (0: Fixed Angle of View, 1: Variable Zoom, 2: Specify Angle of View). |
| `showTrackPoints` (TypeScript, WebAssembly, Java, Python) · `ShowTrackPoints` (C#, Go) · `show_track_points` (Rust, C++)                                | `integer` \| `null` |          | Show Track Points (0: 2D Source, 1: 3D Solved).                                 |
| `targetSize` (TypeScript, WebAssembly, Java, Python) · `TargetSize` (C#, Go) · `target_size` (Rust, C++)                                                | `number` \| `null`  |          | Target Size [range 1..1000].                                                    |
| `trackPointSize` (TypeScript, WebAssembly, Java, Python) · `TrackPointSize` (C#, Go) · `track_point_size` (Rust, C++)                                   | `number` \| `null`  |          | Track Point Size [range 0..1000].                                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## create3DGlasses {#create3DGlasses}

Create a configured `3D Glasses` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.create3DGlasses(
    leftView,
    rightView,
    sceneConvergence,
    verticalAlignment,
    units,
    leftRightSwap,
    view3d,
    balance
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.create3DGlasses(options);
```

```csharp [C#]
var result = PerspectiveEffects.Create3DGlasses(leftView, rightView, sceneConvergence, verticalAlignment, units, leftRightSwap, view3d, balance);
```

```java [Java]
var result = PerspectiveEffects.create3DGlasses(leftView, rightView, sceneConvergence, verticalAlignment, units, leftRightSwap, view3d, balance);
```

```python [Python]
result = PerspectiveEffects.create3_d_glasses(leftView, rightView, sceneConvergence, verticalAlignment, units, leftRightSwap, view3d, balance)
```

```go [Go]
result, _, err := client.PerspectiveEffects.Create3DGlasses(ctx, options.Create3DGlassesOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create3_d_glasses(Create3DGlassesOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create3_d_glasses(left_view, right_view, scene_convergence, vertical_alignment, units, left_right_swap, view3d, balance);
```

:::

**Parameters** (the fields of `Create3DGlassesOptions`)

| Name                                                                                                                          | Type                | Required | Description                                                                                                                                                                                                            |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `balance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Balance` (C#, Go)                                             | `number` \| `null`  |          | Balance [range 0..20].                                                                                                                                                                                                 |
| `leftRightSwap` (TypeScript, WebAssembly, Java, Python) · `LeftRightSwap` (C#, Go) · `left_right_swap` (Rust, C++)            | `boolean` \| `null` |          | Swap Left-Right.                                                                                                                                                                                                       |
| `leftView` (TypeScript, WebAssembly, Java, Python) · `LeftView` (C#, Go) · `left_view` (Rust, C++)                            | `integer` \| `null` |          | Left View.                                                                                                                                                                                                             |
| `rightView` (TypeScript, WebAssembly, Java, Python) · `RightView` (C#, Go) · `right_view` (Rust, C++)                         | `integer` \| `null` |          | Right View.                                                                                                                                                                                                            |
| `sceneConvergence` (TypeScript, WebAssembly, Java, Python) · `SceneConvergence` (C#, Go) · `scene_convergence` (Rust, C++)    | `number` \| `null`  |          | Scene Convergence [range -1000..1000].                                                                                                                                                                                 |
| `units` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Units` (C#, Go)                                                 | `integer` \| `null` |          | Units (0: Pixels, 1: % of Source).                                                                                                                                                                                     |
| `verticalAlignment` (TypeScript, WebAssembly, Java, Python) · `VerticalAlignment` (C#, Go) · `vertical_alignment` (Rust, C++) | `number` \| `null`  |          | Vertical Alignment [range -1000..1000].                                                                                                                                                                                |
| `view3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View3d` (C#, Go)                                               | `integer` \| `null` |          | 3D View (0: Stereo Pair (Side by Side), 1: Over Under, 2: Interlace Upper L Lower R, 3: Red Green LR, 4: Red Blue LR, 5: Balanced Colored Red Blue, 6: Balanced Red Green LR, 7: Balanced Red Blue LR, 8: Difference). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBevelAlpha {#createBevelAlpha}

Create a configured `Bevel Alpha` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.createBevelAlpha(
    edgeThickness,
    lightAngle,
    lightColor,
    lightIntensity
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.createBevelAlpha(options);
```

```csharp [C#]
var result = PerspectiveEffects.CreateBevelAlpha(edgeThickness, lightAngle, lightColor, lightIntensity);
```

```java [Java]
var result = PerspectiveEffects.createBevelAlpha(edgeThickness, lightAngle, lightColor, lightIntensity);
```

```python [Python]
result = PerspectiveEffects.create_bevel_alpha(edgeThickness, lightAngle, lightColor, lightIntensity)
```

```go [Go]
result, _, err := client.PerspectiveEffects.CreateBevelAlpha(ctx, options.CreateBevelAlphaOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create_bevel_alpha(CreateBevelAlphaOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create_bevel_alpha(edge_thickness, light_angle, light_color, light_intensity);
```

:::

**Parameters** (the fields of `CreateBevelAlphaOptions`)

| Name                                                                                                                 | Type                                               | Required | Description                    |
| -------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------ |
| `edgeThickness` (TypeScript, WebAssembly, Java, Python) · `EdgeThickness` (C#, Go) · `edge_thickness` (Rust, C++)    | `number` \| `null`                                 |          | Edge Thickness [range 0..200]. |
| `lightAngle` (TypeScript, WebAssembly, Java, Python) · `LightAngle` (C#, Go) · `light_angle` (Rust, C++)             | `number` \| `null`                                 |          | Light Angle.                   |
| `lightColor` (TypeScript, WebAssembly, Java, Python) · `LightColor` (C#, Go) · `light_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Light Color.                   |
| `lightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightIntensity` (C#, Go) · `light_intensity` (Rust, C++) | `number` \| `null`                                 |          | Light Intensity [range 0..1].  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBevelEdges {#createBevelEdges}

Create a configured `Bevel Edges` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.createBevelEdges(
    edgeThickness,
    lightAngle,
    lightColor,
    lightIntensity
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.createBevelEdges(options);
```

```csharp [C#]
var result = PerspectiveEffects.CreateBevelEdges(edgeThickness, lightAngle, lightColor, lightIntensity);
```

```java [Java]
var result = PerspectiveEffects.createBevelEdges(edgeThickness, lightAngle, lightColor, lightIntensity);
```

```python [Python]
result = PerspectiveEffects.create_bevel_edges(edgeThickness, lightAngle, lightColor, lightIntensity)
```

```go [Go]
result, _, err := client.PerspectiveEffects.CreateBevelEdges(ctx, options.CreateBevelEdgesOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create_bevel_edges(CreateBevelEdgesOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create_bevel_edges(edge_thickness, light_angle, light_color, light_intensity);
```

:::

**Parameters** (the fields of `CreateBevelEdgesOptions`)

| Name                                                                                                                 | Type                                               | Required | Description                    |
| -------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------ |
| `edgeThickness` (TypeScript, WebAssembly, Java, Python) · `EdgeThickness` (C#, Go) · `edge_thickness` (Rust, C++)    | `number` \| `null`                                 |          | Edge Thickness [range 0..0.5]. |
| `lightAngle` (TypeScript, WebAssembly, Java, Python) · `LightAngle` (C#, Go) · `light_angle` (Rust, C++)             | `number` \| `null`                                 |          | Light Angle.                   |
| `lightColor` (TypeScript, WebAssembly, Java, Python) · `LightColor` (C#, Go) · `light_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Light Color.                   |
| `lightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightIntensity` (C#, Go) · `light_intensity` (Rust, C++) | `number` \| `null`                                 |          | Light Intensity [range 0..1].  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCylinderWrap {#createCylinderWrap}

Create a configured `Cylinder Wrap` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.createCylinderWrap(
    radius,
    position,
    positionZ,
    rotation,
    rotationX,
    rotationY,
    rotationZ,
    rotationOrder,
    render,
    lightIntensity,
    lightColor,
    lightHeight,
    lightDirection,
    ambient,
    diffuse,
    specular,
    roughness,
    metal
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.createCylinderWrap(options);
```

```csharp [C#]
var result = PerspectiveEffects.CreateCylinderWrap(radius, position, positionZ, rotation, rotationX, rotationY, rotationZ, rotationOrder, render, lightIntensity, lightColor, lightHeight, lightDirection, ambient, diffuse, specular, roughness, metal);
```

```java [Java]
var result = PerspectiveEffects.createCylinderWrap(radius, position, positionZ, rotation, rotationX, rotationY, rotationZ, rotationOrder, render, lightIntensity, lightColor, lightHeight, lightDirection, ambient, diffuse, specular, roughness, metal);
```

```python [Python]
result = PerspectiveEffects.create_cylinder_wrap(radius, position, positionZ, rotation, rotationX, rotationY, rotationZ, rotationOrder, render, lightIntensity, lightColor, lightHeight, lightDirection, ambient, diffuse, specular, roughness, metal)
```

```go [Go]
result, _, err := client.PerspectiveEffects.CreateCylinderWrap(ctx, options.CreateCylinderWrapOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create_cylinder_wrap(CreateCylinderWrapOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create_cylinder_wrap(radius, position, position_z, rotation, rotation_x, rotation_y, rotation_z, rotation_order, render, light_intensity, light_color, light_height, light_direction, ambient, diffuse, specular, roughness, metal);
```

:::

**Parameters** (the fields of `CreateCylinderWrapOptions`)

| Name                                                                                                                 | Type                                                 | Required | Description                                                                              |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------- |
| `ambient` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ambient` (C#, Go)                                    | `number` \| `null`                                   |          | Ambient [range 0..200].                                                                  |
| `diffuse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Diffuse` (C#, Go)                                    | `number` \| `null`                                   |          | Diffuse [range 0..200].                                                                  |
| `lightColor` (TypeScript, WebAssembly, Java, Python) · `LightColor` (C#, Go) · `light_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                             |
| `lightDirection` (TypeScript, WebAssembly, Java, Python) · `LightDirection` (C#, Go) · `light_direction` (Rust, C++) | `number` \| `null`                                   |          | Light Direction.                                                                         |
| `lightHeight` (TypeScript, WebAssembly, Java, Python) · `LightHeight` (C#, Go) · `light_height` (Rust, C++)          | `number` \| `null`                                   |          | Light Height [range -90..90].                                                            |
| `lightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightIntensity` (C#, Go) · `light_intensity` (Rust, C++) | `number` \| `null`                                   |          | Light Intensity [range 0..400].                                                          |
| `metal` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Metal` (C#, Go)                                        | `number` \| `null`                                   |          | Metal [range 0..100].                                                                    |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                                                |
| `positionZ` (TypeScript, WebAssembly, Java, Python) · `PositionZ` (C#, Go) · `position_z` (Rust, C++)                | `number` \| `null`                                   |          | Position Z [range -10000..10000].                                                        |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                      | `number` \| `null`                                   |          | Radius [range 0..30000].                                                                 |
| `render` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Render` (C#, Go)                                      | `integer` \| `null`                                  |          | Render (0: Full, 1: Outside, 2: Inside).                                                 |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | `number` \| `null`                                   |          | Rotation.                                                                                |
| `rotationOrder` (TypeScript, WebAssembly, Java, Python) · `RotationOrder` (C#, Go) · `rotation_order` (Rust, C++)    | `integer` \| `null`                                  |          | Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X). |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++)                | `number` \| `null`                                   |          | Rotation X.                                                                              |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++)                | `number` \| `null`                                   |          | Rotation Y.                                                                              |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++)                | `number` \| `null`                                   |          | Rotation Z.                                                                              |
| `roughness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roughness` (C#, Go)                                | `number` \| `null`                                   |          | Roughness [range 0.001..0.5].                                                            |
| `specular` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Specular` (C#, Go)                                  | `number` \| `null`                                   |          | Specular [range 0..200].                                                                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDropShadow {#createDropShadow}

Create a configured `Drop Shadow` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.createDropShadow(
    color,
    opacity,
    direction,
    distance,
    softness,
    shadowOnly
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.createDropShadow(options);
```

```csharp [C#]
var result = PerspectiveEffects.CreateDropShadow(color, opacity, direction, distance, softness, shadowOnly);
```

```java [Java]
var result = PerspectiveEffects.createDropShadow(color, opacity, direction, distance, softness, shadowOnly);
```

```python [Python]
result = PerspectiveEffects.create_drop_shadow(color, opacity, direction, distance, softness, shadowOnly)
```

```go [Go]
result, _, err := client.PerspectiveEffects.CreateDropShadow(ctx, options.CreateDropShadowOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create_drop_shadow(CreateDropShadowOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create_drop_shadow(color, opacity, direction, distance, softness, shadow_only);
```

:::

**Parameters** (the fields of `CreateDropShadowOptions`)

| Name                                                                                                     | Type                                               | Required | Description                |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                            | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Shadow Color.              |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                    | `number` \| `null`                                 |          | Direction.                 |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go)                      | `number` \| `null`                                 |          | Distance [range 0..32000]. |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                        | `number` \| `null`                                 |          | Opacity [range 0..100].    |
| `shadowOnly` (TypeScript, WebAssembly, Java, Python) · `ShadowOnly` (C#, Go) · `shadow_only` (Rust, C++) | `boolean` \| `null`                                |          | Shadow Only.               |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                      | `number` \| `null`                                 |          | Softness [range 0..30000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createEnvironmentMap {#createEnvironmentMap}

Create a configured `Environment Map` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.createEnvironmentMap(
    environment,
    mapping,
    horizontalPan,
    filterEnvironment,
    height
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.createEnvironmentMap(options);
```

```csharp [C#]
var result = PerspectiveEffects.CreateEnvironmentMap(environment, mapping, horizontalPan, filterEnvironment, height);
```

```java [Java]
var result = PerspectiveEffects.createEnvironmentMap(environment, mapping, horizontalPan, filterEnvironment, height);
```

```python [Python]
result = PerspectiveEffects.create_environment_map(environment, mapping, horizontalPan, filterEnvironment, height)
```

```go [Go]
result, _, err := client.PerspectiveEffects.CreateEnvironmentMap(ctx, options.CreateEnvironmentMapOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create_environment_map(CreateEnvironmentMapOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create_environment_map(environment, mapping, horizontal_pan, filter_environment, height);
```

:::

**Parameters** (the fields of `CreateEnvironmentMapOptions`)

| Name                                                                                                                          | Type                | Required | Description                                          |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------- |
| `environment` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Environment` (C#, Go)                                     | `integer` \| `null` |          | Environment.                                         |
| `filterEnvironment` (TypeScript, WebAssembly, Java, Python) · `FilterEnvironment` (C#, Go) · `filter_environment` (Rust, C++) | `boolean` \| `null` |          | Filter Environment.                                  |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                               | `number` \| `null`  |          | Height [range 0..100].                               |
| `horizontalPan` (TypeScript, WebAssembly, Java, Python) · `HorizontalPan` (C#, Go) · `horizontal_pan` (Rust, C++)             | `number` \| `null`  |          | Horizontal Pan.                                      |
| `mapping` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapping` (C#, Go)                                             | `integer` \| `null` |          | Mapping (0: Spherical, 1: Probe, 2: Vertical Cross). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRadialShadow {#createRadialShadow}

Create a configured `Radial Shadow` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.createRadialShadow(
    color,
    opacity,
    lightSource,
    projectionDistance,
    softness,
    render,
    colorInfluence,
    shadowOnly,
    resizeLayer
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.createRadialShadow(options);
```

```csharp [C#]
var result = PerspectiveEffects.CreateRadialShadow(color, opacity, lightSource, projectionDistance, softness, render, colorInfluence, shadowOnly, resizeLayer);
```

```java [Java]
var result = PerspectiveEffects.createRadialShadow(color, opacity, lightSource, projectionDistance, softness, render, colorInfluence, shadowOnly, resizeLayer);
```

```python [Python]
result = PerspectiveEffects.create_radial_shadow(color, opacity, lightSource, projectionDistance, softness, render, colorInfluence, shadowOnly, resizeLayer)
```

```go [Go]
result, _, err := client.PerspectiveEffects.CreateRadialShadow(ctx, options.CreateRadialShadowOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create_radial_shadow(CreateRadialShadowOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create_radial_shadow(color, opacity, light_source, projection_distance, softness, render, color_influence, shadow_only, resize_layer);
```

:::

**Parameters** (the fields of `CreateRadialShadowOptions`)

| Name                                                                                                                             | Type                                                 | Required | Description                          |
| -------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------ |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                    | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Shadow Color.                        |
| `colorInfluence` (TypeScript, WebAssembly, Java, Python) · `ColorInfluence` (C#, Go) · `color_influence` (Rust, C++)             | `number` \| `null`                                   |          | Color Influence [range 0..100].      |
| `lightSource` (TypeScript, WebAssembly, Java, Python) · `LightSource` (C#, Go) · `light_source` (Rust, C++)                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Source.                        |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                | `number` \| `null`                                   |          | Opacity [range 0..100].              |
| `projectionDistance` (TypeScript, WebAssembly, Java, Python) · `ProjectionDistance` (C#, Go) · `projection_distance` (Rust, C++) | `number` \| `null`                                   |          | Projection Distance [range 0..1000]. |
| `render` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Render` (C#, Go)                                                  | `integer` \| `null`                                  |          | Render (0: Regular, 1: Glass Edge).  |
| `resizeLayer` (TypeScript, WebAssembly, Java, Python) · `ResizeLayer` (C#, Go) · `resize_layer` (Rust, C++)                      | `boolean` \| `null`                                  |          | Resize Layer.                        |
| `shadowOnly` (TypeScript, WebAssembly, Java, Python) · `ShadowOnly` (C#, Go) · `shadow_only` (Rust, C++)                         | `boolean` \| `null`                                  |          | Shadow Only.                         |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                              | `number` \| `null`                                   |          | Softness [range 0..1000].            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSphereWrap {#createSphereWrap}

Create a configured `Sphere Wrap` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.createSphereWrap(
    radius,
    offset,
    rotationX,
    rotationY,
    rotationZ,
    rotationOrder,
    render,
    lightIntensity,
    lightColor,
    lightHeight,
    lightDirection,
    ambient,
    diffuse,
    specular,
    roughness,
    metal,
    reflective,
    reflectionMap,
    internalShadows,
    transparencyFalloff
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.createSphereWrap(options);
```

```csharp [C#]
var result = PerspectiveEffects.CreateSphereWrap(radius, offset, rotationX, rotationY, rotationZ, rotationOrder, render, lightIntensity, lightColor, lightHeight, lightDirection, ambient, diffuse, specular, roughness, metal, reflective, reflectionMap, internalShadows, transparencyFalloff);
```

```java [Java]
var result = PerspectiveEffects.createSphereWrap(radius, offset, rotationX, rotationY, rotationZ, rotationOrder, render, lightIntensity, lightColor, lightHeight, lightDirection, ambient, diffuse, specular, roughness, metal, reflective, reflectionMap, internalShadows, transparencyFalloff);
```

```python [Python]
result = PerspectiveEffects.create_sphere_wrap(radius, offset, rotationX, rotationY, rotationZ, rotationOrder, render, lightIntensity, lightColor, lightHeight, lightDirection, ambient, diffuse, specular, roughness, metal, reflective, reflectionMap, internalShadows, transparencyFalloff)
```

```go [Go]
result, _, err := client.PerspectiveEffects.CreateSphereWrap(ctx, options.CreateSphereWrapOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create_sphere_wrap(CreateSphereWrapOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create_sphere_wrap(radius, offset, rotation_x, rotation_y, rotation_z, rotation_order, render, light_intensity, light_color, light_height, light_direction, ambient, diffuse, specular, roughness, metal, reflective, reflection_map, internal_shadows, transparency_falloff);
```

:::

**Parameters** (the fields of `CreateSphereWrapOptions`)

| Name                                                                                                                                | Type                                                 | Required | Description                                                                              |
| ----------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------- |
| `ambient` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ambient` (C#, Go)                                                   | `number` \| `null`                                   |          | Ambient [range 0..200].                                                                  |
| `diffuse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Diffuse` (C#, Go)                                                   | `number` \| `null`                                   |          | Diffuse [range 0..200].                                                                  |
| `internalShadows` (TypeScript, WebAssembly, Java, Python) · `InternalShadows` (C#, Go) · `internal_shadows` (Rust, C++)             | `number` \| `null`                                   |          | Internal Shadows [range 0..100].                                                         |
| `lightColor` (TypeScript, WebAssembly, Java, Python) · `LightColor` (C#, Go) · `light_color` (Rust, C++)                            | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                             |
| `lightDirection` (TypeScript, WebAssembly, Java, Python) · `LightDirection` (C#, Go) · `light_direction` (Rust, C++)                | `number` \| `null`                                   |          | Light Direction.                                                                         |
| `lightHeight` (TypeScript, WebAssembly, Java, Python) · `LightHeight` (C#, Go) · `light_height` (Rust, C++)                         | `number` \| `null`                                   |          | Light Height [range -90..90].                                                            |
| `lightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightIntensity` (C#, Go) · `light_intensity` (Rust, C++)                | `number` \| `null`                                   |          | Light Intensity [range 0..400].                                                          |
| `metal` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Metal` (C#, Go)                                                       | `number` \| `null`                                   |          | Metal [range 0..100].                                                                    |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)                                                     | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset.                                                                                  |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                                     | `number` \| `null`                                   |          | Radius [range 0..4000].                                                                  |
| `reflectionMap` (TypeScript, WebAssembly, Java, Python) · `ReflectionMap` (C#, Go) · `reflection_map` (Rust, C++)                   | `integer` \| `null`                                  |          | Reflection Map.                                                                          |
| `reflective` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reflective` (C#, Go)                                             | `number` \| `null`                                   |          | Reflective [range 0..100].                                                               |
| `render` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Render` (C#, Go)                                                     | `integer` \| `null`                                  |          | Render (0: Full, 1: Outside, 2: Inside).                                                 |
| `rotationOrder` (TypeScript, WebAssembly, Java, Python) · `RotationOrder` (C#, Go) · `rotation_order` (Rust, C++)                   | `integer` \| `null`                                  |          | Rotation Order (0: X, Y, Z, 1: X, Z, Y, 2: Y, X, Z, 3: Y, Z, X, 4: Z, X, Y, 5: Z, Y, X). |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++)                               | `number` \| `null`                                   |          | Rotation X.                                                                              |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++)                               | `number` \| `null`                                   |          | Rotation Y.                                                                              |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++)                               | `number` \| `null`                                   |          | Rotation Z.                                                                              |
| `roughness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roughness` (C#, Go)                                               | `number` \| `null`                                   |          | Roughness [range 0.001..0.5].                                                            |
| `specular` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Specular` (C#, Go)                                                 | `number` \| `null`                                   |          | Specular [range 0..200].                                                                 |
| `transparencyFalloff` (TypeScript, WebAssembly, Java, Python) · `TransparencyFalloff` (C#, Go) · `transparency_falloff` (Rust, C++) | `number` \| `null`                                   |          | Transparency Falloff [range 0..100].                                                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSurfaceSpotlight {#createSurfaceSpotlight}

Create a configured `Surface Spotlight` Perspective effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = PerspectiveEffects.createSurfaceSpotlight(
    from,
    to,
    height,
    coneAngle,
    edgeSoftness,
    color,
    intensity,
    render,
    gelLayer
);
```

```ts [WebAssembly]
const result = PerspectiveEffects.createSurfaceSpotlight(options);
```

```csharp [C#]
var result = PerspectiveEffects.CreateSurfaceSpotlight(from, to, height, coneAngle, edgeSoftness, color, intensity, render, gelLayer);
```

```java [Java]
var result = PerspectiveEffects.createSurfaceSpotlight(from, to, height, coneAngle, edgeSoftness, color, intensity, render, gelLayer);
```

```python [Python]
result = PerspectiveEffects.create_surface_spotlight(from, to, height, coneAngle, edgeSoftness, color, intensity, render, gelLayer)
```

```go [Go]
result, _, err := client.PerspectiveEffects.CreateSurfaceSpotlight(ctx, options.CreateSurfaceSpotlightOptions{})
```

```rust [Rust]
let result = PerspectiveEffects::create_surface_spotlight(CreateSurfaceSpotlightOptions::default())?;
```

```cpp [C++]
auto result = PerspectiveEffects::create_surface_spotlight(from, to, height, cone_angle, edge_softness, color, intensity, render, gel_layer);
```

:::

**Parameters** (the fields of `CreateSurfaceSpotlightOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                       |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                  | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                            |
| `coneAngle` (TypeScript, WebAssembly, Java, Python) · `ConeAngle` (C#, Go) · `cone_angle` (Rust, C++)          | `number` \| `null`                                   |          | Cone Angle [range 0.1..89.9].     |
| `edgeSoftness` (TypeScript, WebAssembly, Java, Python) · `EdgeSoftness` (C#, Go) · `edge_softness` (Rust, C++) | `number` \| `null`                                   |          | Edge Softness [range 0..100].     |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)                                    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | From.                             |
| `gelLayer` (TypeScript, WebAssembly, Java, Python) · `GelLayer` (C#, Go) · `gel_layer` (Rust, C++)             | `integer` \| `null`                                  |          | Gel Layer.                        |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                | `number` \| `null`                                   |          | Height [range 0..1000].           |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go)                          | `number` \| `null`                                   |          | Intensity [range 0..400].         |
| `render` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Render` (C#, Go)                                | `integer` \| `null`                                  |          | Render (0: Light, 1: Light Only). |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | To.                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
