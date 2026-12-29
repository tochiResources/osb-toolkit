---
title: DistortEffects
outline: [2]
---

# DistortEffects

A library class: its methods are called on the class itself.

| Method                                                          | Summary                                                                                                          |
| --------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| [createBezierWarp](#createBezierWarp)                           | Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.               |
| [createBulge](#createBulge)                                     | Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.                     |
| [createCornerPin](#createCornerPin)                             | Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.                |
| [createDetailPreservingUpscale](#createDetailPreservingUpscale) | Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults. |
| [createDirectionalSmear](#createDirectionalSmear)               | Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.         |
| [createDisplacementMap](#createDisplacementMap)                 | Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.          |
| [createDualLensWarp](#createDualLensWarp)                       | Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.            |
| [createDualSplitWarp](#createDualSplitWarp)                     | Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.           |
| [createFlexibleBend](#createFlexibleBend)                       | Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.             |
| [createLensDistortion](#createLensDistortion)                   | Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.           |
| [createLiquify](#createLiquify)                                 | Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.                   |
| [createMagnify](#createMagnify)                                 | Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.                   |
| [createMeshWarp](#createMeshWarp)                               | Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.                 |
| [createMirror](#createMirror)                                   | Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.                    |
| [createOffset](#createOffset)                                   | Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.                    |
| [createOpticsCompensation](#createOpticsCompensation)           | Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.       |
| [createOrganicDisplacement](#createOrganicDisplacement)         | Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.      |
| [createPageCurl](#createPageCurl)                               | Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.                 |
| [createPerspectivePin](#createPerspectivePin)                   | Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.           |
| [createPolarCoordinates](#createPolarCoordinates)               | Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.         |
| [createPulsedRipple](#createPulsedRipple)                       | Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.             |
| [createPuppet](#createPuppet)                                   | Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.                    |
| [createReshape](#createReshape)                                 | Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.                   |
| [createRipple](#createRipple)                                   | Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.                    |
| [createRollingShutterRepair](#createRollingShutterRepair)       | Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.    |
| [createScaledTiles](#createScaledTiles)                         | Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.              |
| [createSlant](#createSlant)                                     | Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.                     |
| [createSmear](#createSmear)                                     | Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.                     |
| [createSpherize](#createSpherize)                               | Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.                  |
| [createSplitWarp](#createSplitWarp)                             | Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.                |
| [createTileGrid](#createTileGrid)                               | Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.                 |
| [createTransform](#createTransform)                             | Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.                 |
| [createTurbulentDisplace](#createTurbulentDisplace)             | Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.        |
| [createTwirl](#createTwirl)                                     | Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.                     |
| [createTwirlLegacy](#createTwirlLegacy)                         | Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.            |
| [createTwoPointBend](#createTwoPointBend)                       | Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.            |
| [createWarp](#createWarp)                                       | Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.                      |
| [createWarpStabilizer](#createWarpStabilizer)                   | Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.           |
| [createWaveWarp](#createWaveWarp)                               | Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.                 |

## createBezierWarp {#createBezierWarp}

Create a configured `Bezier Warp` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createBezierWarp(
    topLeftVertex,
    topLeftTangent,
    topRightTangent,
    rightTopVertex,
    rightTopTangent,
    rightBottomTangent,
    bottomRightVertex,
    bottomRightTangent,
    bottomLeftTangent,
    leftBottomVertex,
    leftBottomTangent,
    leftTopTangent,
    quality
);
```

```ts [WebAssembly]
const result = DistortEffects.createBezierWarp(options);
```

```csharp [C#]
var result = DistortEffects.CreateBezierWarp(topLeftVertex, topLeftTangent, topRightTangent, rightTopVertex, rightTopTangent, rightBottomTangent, bottomRightVertex, bottomRightTangent, bottomLeftTangent, leftBottomVertex, leftBottomTangent, leftTopTangent, quality);
```

```java [Java]
var result = DistortEffects.createBezierWarp(topLeftVertex, topLeftTangent, topRightTangent, rightTopVertex, rightTopTangent, rightBottomTangent, bottomRightVertex, bottomRightTangent, bottomLeftTangent, leftBottomVertex, leftBottomTangent, leftTopTangent, quality);
```

```python [Python]
result = DistortEffects.create_bezier_warp(topLeftVertex, topLeftTangent, topRightTangent, rightTopVertex, rightTopTangent, rightBottomTangent, bottomRightVertex, bottomRightTangent, bottomLeftTangent, leftBottomVertex, leftBottomTangent, leftTopTangent, quality)
```

```go [Go]
result, _, err := client.DistortEffects.CreateBezierWarp(ctx, options.CreateBezierWarpOptions{})
```

```rust [Rust]
let result = DistortEffects::create_bezier_warp(CreateBezierWarpOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_bezier_warp(top_left_vertex, top_left_tangent, top_right_tangent, right_top_vertex, right_top_tangent, right_bottom_tangent, bottom_right_vertex, bottom_right_tangent, bottom_left_tangent, left_bottom_vertex, left_bottom_tangent, left_top_tangent, quality);
```

:::

**Parameters** (the fields of `CreateBezierWarpOptions`)

| Name                                                                                                                              | Type                                                 | Required | Description            |
| --------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------- |
| `bottomLeftTangent` (TypeScript, WebAssembly, Java, Python) · `BottomLeftTangent` (C#, Go) · `bottom_left_tangent` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Bottom Left Tangent.   |
| `bottomRightTangent` (TypeScript, WebAssembly, Java, Python) · `BottomRightTangent` (C#, Go) · `bottom_right_tangent` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Bottom Right Tangent.  |
| `bottomRightVertex` (TypeScript, WebAssembly, Java, Python) · `BottomRightVertex` (C#, Go) · `bottom_right_vertex` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Bottom Right Vertex.   |
| `leftBottomTangent` (TypeScript, WebAssembly, Java, Python) · `LeftBottomTangent` (C#, Go) · `left_bottom_tangent` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Bottom Tangent.   |
| `leftBottomVertex` (TypeScript, WebAssembly, Java, Python) · `LeftBottomVertex` (C#, Go) · `left_bottom_vertex` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Bottom Vertex.    |
| `leftTopTangent` (TypeScript, WebAssembly, Java, Python) · `LeftTopTangent` (C#, Go) · `left_top_tangent` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Left Top Tangent.      |
| `quality` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quality` (C#, Go)                                                 | `number` \| `null`                                   |          | Quality [range 1..10]. |
| `rightBottomTangent` (TypeScript, WebAssembly, Java, Python) · `RightBottomTangent` (C#, Go) · `right_bottom_tangent` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Bottom Tangent.  |
| `rightTopTangent` (TypeScript, WebAssembly, Java, Python) · `RightTopTangent` (C#, Go) · `right_top_tangent` (Rust, C++)          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Top Tangent.     |
| `rightTopVertex` (TypeScript, WebAssembly, Java, Python) · `RightTopVertex` (C#, Go) · `right_top_vertex` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Right Top Vertex.      |
| `topLeftTangent` (TypeScript, WebAssembly, Java, Python) · `TopLeftTangent` (C#, Go) · `top_left_tangent` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Top Left Tangent.      |
| `topLeftVertex` (TypeScript, WebAssembly, Java, Python) · `TopLeftVertex` (C#, Go) · `top_left_vertex` (Rust, C++)                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Top Left Vertex.       |
| `topRightTangent` (TypeScript, WebAssembly, Java, Python) · `TopRightTangent` (C#, Go) · `top_right_tangent` (Rust, C++)          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Top Right Tangent.     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBulge {#createBulge}

Create a configured `Bulge` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createBulge(
    hradius,
    vradius,
    center,
    height,
    taperRadius,
    antialiasing,
    pinAllEdges
);
```

```ts [WebAssembly]
const result = DistortEffects.createBulge(options);
```

```csharp [C#]
var result = DistortEffects.CreateBulge(hradius, vradius, center, height, taperRadius, antialiasing, pinAllEdges);
```

```java [Java]
var result = DistortEffects.createBulge(hradius, vradius, center, height, taperRadius, antialiasing, pinAllEdges);
```

```python [Python]
result = DistortEffects.create_bulge(hradius, vradius, center, height, taperRadius, antialiasing, pinAllEdges)
```

```go [Go]
result, _, err := client.DistortEffects.CreateBulge(ctx, options.CreateBulgeOptions{})
```

```rust [Rust]
let result = DistortEffects::create_bulge(CreateBulgeOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_bulge(hradius, vradius, center, height, taper_radius, antialiasing, pin_all_edges);
```

:::

**Parameters** (the fields of `CreateBulgeOptions`)

| Name                                                                                                         | Type                                                 | Required | Description                                      |
| ------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ------------------------------------------------ |
| `antialiasing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Antialiasing` (C#, Go)                  | `integer` \| `null`                                  |          | Antialiasing (Best Qual Only) (0: Low, 1: High). |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                              | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Bulge Center.                                    |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                              | `number` \| `null`                                   |          | Bulge Height [range -4..4].                      |
| `hradius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hradius` (C#, Go)                            | `number` \| `null`                                   |          | Horizontal Radius [range 0..4000].               |
| `pinAllEdges` (TypeScript, WebAssembly, Java, Python) · `PinAllEdges` (C#, Go) · `pin_all_edges` (Rust, C++) | `boolean` \| `null`                                  |          | Pin All Edges.                                   |
| `taperRadius` (TypeScript, WebAssembly, Java, Python) · `TaperRadius` (C#, Go) · `taper_radius` (Rust, C++)  | `number` \| `null`                                   |          | Taper Radius [range 0..100].                     |
| `vradius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vradius` (C#, Go)                            | `number` \| `null`                                   |          | Vertical Radius [range 0..4000].                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCornerPin {#createCornerPin}

Create a configured `Corner Pin` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createCornerPin(ul, ur, ll, lr);
```

```ts [WebAssembly]
const result = DistortEffects.createCornerPin(options);
```

```csharp [C#]
var result = DistortEffects.CreateCornerPin(ul, ur, ll, lr);
```

```java [Java]
var result = DistortEffects.createCornerPin(ul, ur, ll, lr);
```

```python [Python]
result = DistortEffects.create_corner_pin(ul, ur, ll, lr)
```

```go [Go]
result, _, err := client.DistortEffects.CreateCornerPin(ctx, options.CreateCornerPinOptions{})
```

```rust [Rust]
let result = DistortEffects::create_corner_pin(CreateCornerPinOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_corner_pin(ul, ur, ll, lr);
```

:::

**Parameters** (the fields of `CreateCornerPinOptions`)

| Name                                                                    | Type                                                 | Required | Description  |
| ----------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------ |
| `ll` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ll` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Lower Left.  |
| `lr` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lr` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Lower Right. |
| `ul` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ul` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Upper Left.  |
| `ur` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ur` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Upper Right. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDetailPreservingUpscale {#createDetailPreservingUpscale}

Create a configured `Detail-preserving Upscale` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createDetailPreservingUpscale(scale, reduceNoise, detail, alpha);
```

```ts [WebAssembly]
const result = DistortEffects.createDetailPreservingUpscale(options);
```

```csharp [C#]
var result = DistortEffects.CreateDetailPreservingUpscale(scale, reduceNoise, detail, alpha);
```

```java [Java]
var result = DistortEffects.createDetailPreservingUpscale(scale, reduceNoise, detail, alpha);
```

```python [Python]
result = DistortEffects.create_detail_preserving_upscale(scale, reduceNoise, detail, alpha)
```

```go [Go]
result, _, err := client.DistortEffects.CreateDetailPreservingUpscale(ctx, options.CreateDetailPreservingUpscaleOptions{})
```

```rust [Rust]
let result = DistortEffects::create_detail_preserving_upscale(CreateDetailPreservingUpscaleOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_detail_preserving_upscale(scale, reduce_noise, detail, alpha);
```

:::

**Parameters** (the fields of `CreateDetailPreservingUpscaleOptions`)

| Name                                                                                                        | Type                | Required | Description                      |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)                               | `integer` \| `null` |          | Alpha (0: Bilinear, 1: Bicubic). |
| `detail` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Detail` (C#, Go)                             | `number` \| `null`  |          | Detail [range 0..100].           |
| `reduceNoise` (TypeScript, WebAssembly, Java, Python) · `ReduceNoise` (C#, Go) · `reduce_noise` (Rust, C++) | `number` \| `null`  |          | Reduce Noise [range 0..100].     |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                               | `number` \| `null`  |          | Scale [range 100..1000].         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDirectionalSmear {#createDirectionalSmear}

Create a configured `Directional Smear` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createDirectionalSmear(from, to, reach, radius, tipType);
```

```ts [WebAssembly]
const result = DistortEffects.createDirectionalSmear(options);
```

```csharp [C#]
var result = DistortEffects.CreateDirectionalSmear(from, to, reach, radius, tipType);
```

```java [Java]
var result = DistortEffects.createDirectionalSmear(from, to, reach, radius, tipType);
```

```python [Python]
result = DistortEffects.create_directional_smear(from, to, reach, radius, tipType)
```

```go [Go]
result, _, err := client.DistortEffects.CreateDirectionalSmear(ctx, options.CreateDirectionalSmearOptions{})
```

```rust [Rust]
let result = DistortEffects::create_directional_smear(CreateDirectionalSmearOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_directional_smear(from, to, reach, radius, tip_type);
```

:::

**Parameters** (the fields of `CreateDirectionalSmearOptions`)

| Name                                                                                            | Type                                                 | Required | Description                     |
| ----------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------- |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)                     | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | From.                           |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                 | `number` \| `null`                                   |          | Radius [range 0..4000].         |
| `reach` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reach` (C#, Go)                   | `number` \| `null`                                   |          | Reach [range -100..100].        |
| `tipType` (TypeScript, WebAssembly, Java, Python) · `TipType` (C#, Go) · `tip_type` (Rust, C++) | `integer` \| `null`                                  |          | Tip Type (0: Rounded, 1: Flat). |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | To.                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDisplacementMap {#createDisplacementMap}

Create a configured `Displacement Map` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createDisplacementMap(
    displacementMapLayer,
    useForHorizontal,
    maxHorizontal,
    useForVertical,
    maxVertical,
    displacementMapBehavior,
    wrapPixelsAround,
    expandOutput
);
```

```ts [WebAssembly]
const result = DistortEffects.createDisplacementMap(options);
```

```csharp [C#]
var result = DistortEffects.CreateDisplacementMap(displacementMapLayer, useForHorizontal, maxHorizontal, useForVertical, maxVertical, displacementMapBehavior, wrapPixelsAround, expandOutput);
```

```java [Java]
var result = DistortEffects.createDisplacementMap(displacementMapLayer, useForHorizontal, maxHorizontal, useForVertical, maxVertical, displacementMapBehavior, wrapPixelsAround, expandOutput);
```

```python [Python]
result = DistortEffects.create_displacement_map(displacementMapLayer, useForHorizontal, maxHorizontal, useForVertical, maxVertical, displacementMapBehavior, wrapPixelsAround, expandOutput)
```

```go [Go]
result, _, err := client.DistortEffects.CreateDisplacementMap(ctx, options.CreateDisplacementMapOptions{})
```

```rust [Rust]
let result = DistortEffects::create_displacement_map(CreateDisplacementMapOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_displacement_map(displacement_map_layer, use_for_horizontal, max_horizontal, use_for_vertical, max_vertical, displacement_map_behavior, wrap_pixels_around, expand_output);
```

:::

**Parameters** (the fields of `CreateDisplacementMapOptions`)

| Name                                                                                                                                             | Type                | Required | Description                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `displacementMapBehavior` (TypeScript, WebAssembly, Java, Python) · `DisplacementMapBehavior` (C#, Go) · `displacement_map_behavior` (Rust, C++) | `integer` \| `null` |          | Displacement Map Behavior (0: Center Map, 1: Stretch Map to Fit, 2: Tile Map).                                                                       |
| `displacementMapLayer` (TypeScript, WebAssembly, Java, Python) · `DisplacementMapLayer` (C#, Go) · `displacement_map_layer` (Rust, C++)          | `integer` \| `null` |          | Displacement Map Layer.                                                                                                                              |
| `expandOutput` (TypeScript, WebAssembly, Java, Python) · `ExpandOutput` (C#, Go) · `expand_output` (Rust, C++)                                   | `boolean` \| `null` |          | Expand Output.                                                                                                                                       |
| `maxHorizontal` (TypeScript, WebAssembly, Java, Python) · `MaxHorizontal` (C#, Go) · `max_horizontal` (Rust, C++)                                | `number` \| `null`  |          | Max Horizontal Displacement [range -32000..32000].                                                                                                   |
| `maxVertical` (TypeScript, WebAssembly, Java, Python) · `MaxVertical` (C#, Go) · `max_vertical` (Rust, C++)                                      | `number` \| `null`  |          | Max Vertical Displacement [range -32000..32000].                                                                                                     |
| `useForHorizontal` (TypeScript, WebAssembly, Java, Python) · `UseForHorizontal` (C#, Go) · `use_for_horizontal` (Rust, C++)                      | `integer` \| `null` |          | Use For Horizontal Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off). |
| `useForVertical` (TypeScript, WebAssembly, Java, Python) · `UseForVertical` (C#, Go) · `use_for_vertical` (Rust, C++)                            | `integer` \| `null` |          | Use For Vertical Displacement (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation, 8: Full, 9: Half, 10: Off).   |
| `wrapPixelsAround` (TypeScript, WebAssembly, Java, Python) · `WrapPixelsAround` (C#, Go) · `wrap_pixels_around` (Rust, C++)                      | `boolean` \| `null` |          | Wrap Pixels Around.                                                                                                                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDualLensWarp {#createDualLensWarp}

Create a configured `Dual Lens Warp` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createDualLensWarp(
    finerControls,
    knot1,
    amount1,
    knot2,
    amount2,
    tileEdges,
    antialiasing,
    falloff
);
```

```ts [WebAssembly]
const result = DistortEffects.createDualLensWarp(options);
```

```csharp [C#]
var result = DistortEffects.CreateDualLensWarp(finerControls, knot1, amount1, knot2, amount2, tileEdges, antialiasing, falloff);
```

```java [Java]
var result = DistortEffects.createDualLensWarp(finerControls, knot1, amount1, knot2, amount2, tileEdges, antialiasing, falloff);
```

```python [Python]
result = DistortEffects.create_dual_lens_warp(finerControls, knot1, amount1, knot2, amount2, tileEdges, antialiasing, falloff)
```

```go [Go]
result, _, err := client.DistortEffects.CreateDualLensWarp(ctx, options.CreateDualLensWarpOptions{})
```

```rust [Rust]
let result = DistortEffects::create_dual_lens_warp(CreateDualLensWarpOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_dual_lens_warp(finer_controls, knot1, amount1, knot2, amount2, tile_edges, antialiasing, falloff);
```

:::

**Parameters** (the fields of `CreateDualLensWarpOptions`)

| Name                                                                                                              | Type                                                 | Required | Description                                |
| ----------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------ |
| `amount1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount1` (C#, Go)                                 | `number` \| `null`                                   |          | Amount 1 [range -400..100].                |
| `amount2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount2` (C#, Go)                                 | `number` \| `null`                                   |          | Amount 2 [range -400..100].                |
| `antialiasing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Antialiasing` (C#, Go)                       | `integer` \| `null`                                  |          | Antialiasing (0: Low, 1: Medium, 2: High). |
| `falloff` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Falloff` (C#, Go)                                 | `number` \| `null`                                   |          | Falloff [range 0.01..10].                  |
| `finerControls` (TypeScript, WebAssembly, Java, Python) · `FinerControls` (C#, Go) · `finer_controls` (Rust, C++) | `boolean` \| `null`                                  |          | Finer Controls.                            |
| `knot1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Knot1` (C#, Go)                                     | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Knot 1.                                    |
| `knot2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Knot2` (C#, Go)                                     | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Knot 2.                                    |
| `tileEdges` (TypeScript, WebAssembly, Java, Python) · `TileEdges` (C#, Go) · `tile_edges` (Rust, C++)             | `boolean` \| `null`                                  |          | Tile Edges.                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDualSplitWarp {#createDualSplitWarp}

Create a configured `Dual Split Warp` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createDualSplitWarp(pointA, pointB, split1, split2);
```

```ts [WebAssembly]
const result = DistortEffects.createDualSplitWarp(options);
```

```csharp [C#]
var result = DistortEffects.CreateDualSplitWarp(pointA, pointB, split1, split2);
```

```java [Java]
var result = DistortEffects.createDualSplitWarp(pointA, pointB, split1, split2);
```

```python [Python]
result = DistortEffects.create_dual_split_warp(pointA, pointB, split1, split2)
```

```go [Go]
result, _, err := client.DistortEffects.CreateDualSplitWarp(ctx, options.CreateDualSplitWarpOptions{})
```

```rust [Rust]
let result = DistortEffects::create_dual_split_warp(CreateDualSplitWarpOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_dual_split_warp(point_a, point_b, split1, split2);
```

:::

**Parameters** (the fields of `CreateDualSplitWarpOptions`)

| Name                                                                                         | Type                                                 | Required | Description              |
| -------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------ |
| `pointA` (TypeScript, WebAssembly, Java, Python) · `PointA` (C#, Go) · `point_a` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point A.                 |
| `pointB` (TypeScript, WebAssembly, Java, Python) · `PointB` (C#, Go) · `point_b` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point B.                 |
| `split1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Split1` (C#, Go)              | `number` \| `null`                                   |          | Split 1 [range 0..1000]. |
| `split2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Split2` (C#, Go)              | `number` \| `null`                                   |          | Split 2 [range 0..1000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFlexibleBend {#createFlexibleBend}

Create a configured `Flexible Bend` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createFlexibleBend(amount, style, adjustToDistance, top, base);
```

```ts [WebAssembly]
const result = DistortEffects.createFlexibleBend(options);
```

```csharp [C#]
var result = DistortEffects.CreateFlexibleBend(amount, style, adjustToDistance, top, base);
```

```java [Java]
var result = DistortEffects.createFlexibleBend(amount, style, adjustToDistance, top, base);
```

```python [Python]
result = DistortEffects.create_flexible_bend(amount, style, adjustToDistance, top, base)
```

```go [Go]
result, _, err := client.DistortEffects.CreateFlexibleBend(ctx, options.CreateFlexibleBendOptions{})
```

```rust [Rust]
let result = DistortEffects::create_flexible_bend(CreateFlexibleBendOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_flexible_bend(amount, style, adjust_to_distance, top, base);
```

:::

**Parameters** (the fields of `CreateFlexibleBendOptions`)

| Name                                                                                                                        | Type                                                 | Required | Description                                      |
| --------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------ |
| `adjustToDistance` (TypeScript, WebAssembly, Java, Python) · `AdjustToDistance` (C#, Go) · `adjust_to_distance` (Rust, C++) | `boolean` \| `null`                                  |          | Adjust To Distance.                              |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)                                             | `number` \| `null`                                   |          | Amount [range -200..200].                        |
| `base` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Base` (C#, Go)                                                 | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Base.                                            |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)                                               | `integer` \| `null`                                  |          | Style (0: Bend, 1: Marilyn, 2: Sharp, 3: Boxer). |
| `top` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Top` (C#, Go)                                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Top.                                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLensDistortion {#createLensDistortion}

Create a configured `Lens Distortion` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createLensDistortion(center, size, convergence);
```

```ts [WebAssembly]
const result = DistortEffects.createLensDistortion(options);
```

```csharp [C#]
var result = DistortEffects.CreateLensDistortion(center, size, convergence);
```

```java [Java]
var result = DistortEffects.createLensDistortion(center, size, convergence);
```

```python [Python]
result = DistortEffects.create_lens_distortion(center, size, convergence)
```

```go [Go]
result, _, err := client.DistortEffects.CreateLensDistortion(ctx, options.CreateLensDistortionOptions{})
```

```rust [Rust]
let result = DistortEffects::create_lens_distortion(CreateLensDistortionOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_lens_distortion(center, size, convergence);
```

:::

**Parameters** (the fields of `CreateLensDistortionOptions`)

| Name                                                                                      | Type                                                 | Required | Description                    |
| ----------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------ |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)           | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                        |
| `convergence` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Convergence` (C#, Go) | `number` \| `null`                                   |          | Convergence [range -100..100]. |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)               | `number` \| `null`                                   |          | Size [range 0..400].           |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLiquify {#createLiquify}

Create a configured `Liquify` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createLiquify(
    tool,
    brushSize,
    brushPressure,
    freezeAreaMask,
    turbulentJitter,
    reconstructionMode,
    viewFreezeAreaMask,
    viewMesh,
    meshSize,
    meshColor,
    distortionMeshOffset,
    distortionPercentage,
    distortionDisplayQuality
);
```

```ts [WebAssembly]
const result = DistortEffects.createLiquify(options);
```

```csharp [C#]
var result = DistortEffects.CreateLiquify(tool, brushSize, brushPressure, freezeAreaMask, turbulentJitter, reconstructionMode, viewFreezeAreaMask, viewMesh, meshSize, meshColor, distortionMeshOffset, distortionPercentage, distortionDisplayQuality);
```

```java [Java]
var result = DistortEffects.createLiquify(tool, brushSize, brushPressure, freezeAreaMask, turbulentJitter, reconstructionMode, viewFreezeAreaMask, viewMesh, meshSize, meshColor, distortionMeshOffset, distortionPercentage, distortionDisplayQuality);
```

```python [Python]
result = DistortEffects.create_liquify(tool, brushSize, brushPressure, freezeAreaMask, turbulentJitter, reconstructionMode, viewFreezeAreaMask, viewMesh, meshSize, meshColor, distortionMeshOffset, distortionPercentage, distortionDisplayQuality)
```

```go [Go]
result, _, err := client.DistortEffects.CreateLiquify(ctx, options.CreateLiquifyOptions{})
```

```rust [Rust]
let result = DistortEffects::create_liquify(CreateLiquifyOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_liquify(tool, brush_size, brush_pressure, freeze_area_mask, turbulent_jitter, reconstruction_mode, view_freeze_area_mask, view_mesh, mesh_size, mesh_color, distortion_mesh_offset, distortion_percentage, distortion_display_quality);
```

:::

**Parameters** (the fields of `CreateLiquifyOptions`)

| Name                                                                                                                                                | Type                                                 | Required | Description                                                                                                                                                                           |
| --------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `brushPressure` (TypeScript, WebAssembly, Java, Python) · `BrushPressure` (C#, Go) · `brush_pressure` (Rust, C++)                                   | `number` \| `null`                                   |          | Brush Pressure [range 1..100].                                                                                                                                                        |
| `brushSize` (TypeScript, WebAssembly, Java, Python) · `BrushSize` (C#, Go) · `brush_size` (Rust, C++)                                               | `number` \| `null`                                   |          | Brush Size [range 1..600].                                                                                                                                                            |
| `distortionDisplayQuality` (TypeScript, WebAssembly, Java, Python) · `DistortionDisplayQuality` (C#, Go) · `distortion_display_quality` (Rust, C++) | `integer` \| `null`                                  |          | Distortion Display Quality (0: Draft, 1: Smooth).                                                                                                                                     |
| `distortionMeshOffset` (TypeScript, WebAssembly, Java, Python) · `DistortionMeshOffset` (C#, Go) · `distortion_mesh_offset` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Distortion Mesh Offset.                                                                                                                                                               |
| `distortionPercentage` (TypeScript, WebAssembly, Java, Python) · `DistortionPercentage` (C#, Go) · `distortion_percentage` (Rust, C++)              | `number` \| `null`                                   |          | Distortion Percentage [range 0..200].                                                                                                                                                 |
| `freezeAreaMask` (TypeScript, WebAssembly, Java, Python) · `FreezeAreaMask` (C#, Go) · `freeze_area_mask` (Rust, C++)                               | `number` \| `null`                                   |          | Freeze Area Mask.                                                                                                                                                                     |
| `meshColor` (TypeScript, WebAssembly, Java, Python) · `MeshColor` (C#, Go) · `mesh_color` (Rust, C++)                                               | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Mesh Color.                                                                                                                                                                           |
| `meshSize` (TypeScript, WebAssembly, Java, Python) · `MeshSize` (C#, Go) · `mesh_size` (Rust, C++)                                                  | `integer` \| `null`                                  |          | Mesh Size (0: Small, 1: Medium, 2: Large).                                                                                                                                            |
| `reconstructionMode` (TypeScript, WebAssembly, Java, Python) · `ReconstructionMode` (C#, Go) · `reconstruction_mode` (Rust, C++)                    | `integer` \| `null`                                  |          | Reconstruction Mode (0: Revert, 1: Displace, 2: Amplitwist, 3: Affine).                                                                                                               |
| `tool` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tool` (C#, Go)                                                                         | `integer` \| `null`                                  |          | Tool (0: Warp, 1: Turbulence, 2: Twirl Clockwise, 3: Twirl Counterclockwise, 4: Pucker, 5: Bloat, 6: Shift Pixels, 7: Reflection, 8: Clone, 9: Reconstruction, 10: Freeze, 11: Thaw). |
| `turbulentJitter` (TypeScript, WebAssembly, Java, Python) · `TurbulentJitter` (C#, Go) · `turbulent_jitter` (Rust, C++)                             | `number` \| `null`                                   |          | Turbulent Jitter [range 1..100].                                                                                                                                                      |
| `viewFreezeAreaMask` (TypeScript, WebAssembly, Java, Python) · `ViewFreezeAreaMask` (C#, Go) · `view_freeze_area_mask` (Rust, C++)                  | `boolean` \| `null`                                  |          | View Freeze Area Mask.                                                                                                                                                                |
| `viewMesh` (TypeScript, WebAssembly, Java, Python) · `ViewMesh` (C#, Go) · `view_mesh` (Rust, C++)                                                  | `boolean` \| `null`                                  |          | View Mesh.                                                                                                                                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMagnify {#createMagnify}

Create a configured `Magnify` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createMagnify(
    shape,
    center,
    magnification,
    link,
    size,
    feather,
    opacity,
    scaling,
    blendingMode,
    resizeLayer
);
```

```ts [WebAssembly]
const result = DistortEffects.createMagnify(options);
```

```csharp [C#]
var result = DistortEffects.CreateMagnify(shape, center, magnification, link, size, feather, opacity, scaling, blendingMode, resizeLayer);
```

```java [Java]
var result = DistortEffects.createMagnify(shape, center, magnification, link, size, feather, opacity, scaling, blendingMode, resizeLayer);
```

```python [Python]
result = DistortEffects.create_magnify(shape, center, magnification, link, size, feather, opacity, scaling, blendingMode, resizeLayer)
```

```go [Go]
result, _, err := client.DistortEffects.CreateMagnify(ctx, options.CreateMagnifyOptions{})
```

```rust [Rust]
let result = DistortEffects::create_magnify(CreateMagnifyOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_magnify(shape, center, magnification, link, size, feather, opacity, scaling, blending_mode, resize_layer);
```

:::

**Parameters** (the fields of `CreateMagnifyOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                                                                                                                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blendingMode` (TypeScript, WebAssembly, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++) | `integer` \| `null`                                  |          | Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity). |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                                                                                                                                                                                                                                  |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                              | `number` \| `null`                                   |          | Feather [range 0..4000].                                                                                                                                                                                                                                 |
| `link` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Link` (C#, Go)                                    | `integer` \| `null`                                  |          | Link (0: None, 1: Size To Magnification, 2: Size & Feather To Magnification).                                                                                                                                                                            |
| `magnification` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Magnification` (C#, Go)                  | `number` \| `null`                                   |          | Magnification [range 1..10000].                                                                                                                                                                                                                          |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                              | `number` \| `null`                                   |          | Opacity [range 0..100].                                                                                                                                                                                                                                  |
| `resizeLayer` (TypeScript, WebAssembly, Java, Python) · `ResizeLayer` (C#, Go) · `resize_layer` (Rust, C++)    | `boolean` \| `null`                                  |          | Resize Layer.                                                                                                                                                                                                                                            |
| `scaling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scaling` (C#, Go)                              | `integer` \| `null`                                  |          | Scaling (0: Standard, 1: Soft, 2: Scatter).                                                                                                                                                                                                              |
| `shape` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shape` (C#, Go)                                  | `integer` \| `null`                                  |          | Shape (0: Circle, 1: Square).                                                                                                                                                                                                                            |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | `number` \| `null`                                   |          | Size [range 0..4000].                                                                                                                                                                                                                                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMeshWarp {#createMeshWarp}

Create a configured `Mesh Warp` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createMeshWarp(rows, columns, quality);
```

```ts [WebAssembly]
const result = DistortEffects.createMeshWarp(options);
```

```csharp [C#]
var result = DistortEffects.CreateMeshWarp(rows, columns, quality);
```

```java [Java]
var result = DistortEffects.createMeshWarp(rows, columns, quality);
```

```python [Python]
result = DistortEffects.create_mesh_warp(rows, columns, quality)
```

```go [Go]
result, _, err := client.DistortEffects.CreateMeshWarp(ctx, options.CreateMeshWarpOptions{})
```

```rust [Rust]
let result = DistortEffects::create_mesh_warp(CreateMeshWarpOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_mesh_warp(rows, columns, quality);
```

:::

**Parameters** (the fields of `CreateMeshWarpOptions`)

| Name                                                                              | Type               | Required | Description            |
| --------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------- |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go) | `number` \| `null` |          | Columns [range 1..31]. |
| `quality` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quality` (C#, Go) | `number` \| `null` |          | Quality [range 1..10]. |
| `rows` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rows` (C#, Go)       | `number` \| `null` |          | Rows [range 1..31].    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMirror {#createMirror}

Create a configured `Mirror` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createMirror(center, angle);
```

```ts [WebAssembly]
const result = DistortEffects.createMirror(options);
```

```csharp [C#]
var result = DistortEffects.CreateMirror(center, angle);
```

```java [Java]
var result = DistortEffects.createMirror(center, angle);
```

```python [Python]
result = DistortEffects.create_mirror(center, angle)
```

```go [Go]
result, _, err := client.DistortEffects.CreateMirror(ctx, options.CreateMirrorOptions{})
```

```rust [Rust]
let result = DistortEffects::create_mirror(CreateMirrorOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_mirror(center, angle);
```

:::

**Parameters** (the fields of `CreateMirrorOptions`)

| Name                                                                            | Type                                                 | Required | Description        |
| ------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go)   | `number` \| `null`                                   |          | Reflection Angle.  |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Reflection Center. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOffset {#createOffset}

Create a configured `Offset` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createOffset(shift, blend);
```

```ts [WebAssembly]
const result = DistortEffects.createOffset(options);
```

```csharp [C#]
var result = DistortEffects.CreateOffset(shift, blend);
```

```java [Java]
var result = DistortEffects.createOffset(shift, blend);
```

```python [Python]
result = DistortEffects.create_offset(shift, blend)
```

```go [Go]
result, _, err := client.DistortEffects.CreateOffset(ctx, options.CreateOffsetOptions{})
```

```rust [Rust]
let result = DistortEffects::create_offset(CreateOffsetOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_offset(shift, blend);
```

:::

**Parameters** (the fields of `CreateOffsetOptions`)

| Name                                                                          | Type                                                 | Required | Description                         |
| ----------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go) | `number` \| `null`                                   |          | Blend With Original [range 0..100]. |
| `shift` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shift` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Shift Center To.                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOpticsCompensation {#createOpticsCompensation}

Create a configured `Optics Compensation` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createOpticsCompensation(
    fieldOfView,
    reverseLensDistortion,
    fovOrientation,
    viewCenter,
    optimalPixels,
    resize
);
```

```ts [WebAssembly]
const result = DistortEffects.createOpticsCompensation(options);
```

```csharp [C#]
var result = DistortEffects.CreateOpticsCompensation(fieldOfView, reverseLensDistortion, fovOrientation, viewCenter, optimalPixels, resize);
```

```java [Java]
var result = DistortEffects.createOpticsCompensation(fieldOfView, reverseLensDistortion, fovOrientation, viewCenter, optimalPixels, resize);
```

```python [Python]
result = DistortEffects.create_optics_compensation(fieldOfView, reverseLensDistortion, fovOrientation, viewCenter, optimalPixels, resize)
```

```go [Go]
result, _, err := client.DistortEffects.CreateOpticsCompensation(ctx, options.CreateOpticsCompensationOptions{})
```

```rust [Rust]
let result = DistortEffects::create_optics_compensation(CreateOpticsCompensationOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_optics_compensation(field_of_view, reverse_lens_distortion, fov_orientation, view_center, optimal_pixels, resize);
```

:::

**Parameters** (the fields of `CreateOpticsCompensationOptions`)

| Name                                                                                                                                       | Type                                                 | Required | Description                                                |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `fieldOfView` (TypeScript, WebAssembly, Java, Python) · `FieldOfView` (C#, Go) · `field_of_view` (Rust, C++)                               | `number` \| `null`                                   |          | Field Of View (FOV) [range 0..180].                        |
| `fovOrientation` (TypeScript, WebAssembly, Java, Python) · `FovOrientation` (C#, Go) · `fov_orientation` (Rust, C++)                       | `integer` \| `null`                                  |          | FOV Orientation (0: Horizontal, 1: Vertical, 2: Diagonal). |
| `optimalPixels` (TypeScript, WebAssembly, Java, Python) · `OptimalPixels` (C#, Go) · `optimal_pixels` (Rust, C++)                          | `boolean` \| `null`                                  |          | Optimal Pixels (Invalidates Resize).                       |
| `resize` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Resize` (C#, Go)                                                            | `integer` \| `null`                                  |          | Resize (0: Off, 1: Max 2X, 2: Max 4X, 3: Unlimited).       |
| `reverseLensDistortion` (TypeScript, WebAssembly, Java, Python) · `ReverseLensDistortion` (C#, Go) · `reverse_lens_distortion` (Rust, C++) | `boolean` \| `null`                                  |          | Reverse Lens Distortion.                                   |
| `viewCenter` (TypeScript, WebAssembly, Java, Python) · `ViewCenter` (C#, Go) · `view_center` (Rust, C++)                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | View Center.                                               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createOrganicDisplacement {#createOrganicDisplacement}

Create a configured `Organic Displacement` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createOrganicDisplacement(
    blobLayer,
    property,
    softness,
    cutAway,
    using,
    lightIntensity,
    lightColor,
    lightType,
    lightHeight,
    lightPosition,
    lightDirection,
    ambient,
    diffuse,
    specular,
    roughness,
    metal
);
```

```ts [WebAssembly]
const result = DistortEffects.createOrganicDisplacement(options);
```

```csharp [C#]
var result = DistortEffects.CreateOrganicDisplacement(blobLayer, property, softness, cutAway, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambient, diffuse, specular, roughness, metal);
```

```java [Java]
var result = DistortEffects.createOrganicDisplacement(blobLayer, property, softness, cutAway, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambient, diffuse, specular, roughness, metal);
```

```python [Python]
result = DistortEffects.create_organic_displacement(blobLayer, property, softness, cutAway, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambient, diffuse, specular, roughness, metal)
```

```go [Go]
result, _, err := client.DistortEffects.CreateOrganicDisplacement(ctx, options.CreateOrganicDisplacementOptions{})
```

```rust [Rust]
let result = DistortEffects::create_organic_displacement(CreateOrganicDisplacementOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_organic_displacement(blob_layer, property, softness, cut_away, using, light_intensity, light_color, light_type, light_height, light_position, light_direction, ambient, diffuse, specular, roughness, metal);
```

:::

**Parameters** (the fields of `CreateOrganicDisplacementOptions`)

| Name                                                                                                                 | Type                                                 | Required | Description                                                                                        |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------- |
| `ambient` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ambient` (C#, Go)                                    | `number` \| `null`                                   |          | Ambient [range 0..200].                                                                            |
| `blobLayer` (TypeScript, WebAssembly, Java, Python) · `BlobLayer` (C#, Go) · `blob_layer` (Rust, C++)                | `integer` \| `null`                                  |          | Blob Layer.                                                                                        |
| `cutAway` (TypeScript, WebAssembly, Java, Python) · `CutAway` (C#, Go) · `cut_away` (Rust, C++)                      | `number` \| `null`                                   |          | Cut Away [range 0..100].                                                                           |
| `diffuse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Diffuse` (C#, Go)                                    | `number` \| `null`                                   |          | Diffuse [range 0..200].                                                                            |
| `lightColor` (TypeScript, WebAssembly, Java, Python) · `LightColor` (C#, Go) · `light_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                                       |
| `lightDirection` (TypeScript, WebAssembly, Java, Python) · `LightDirection` (C#, Go) · `light_direction` (Rust, C++) | `number` \| `null`                                   |          | Light Direction.                                                                                   |
| `lightHeight` (TypeScript, WebAssembly, Java, Python) · `LightHeight` (C#, Go) · `light_height` (Rust, C++)          | `number` \| `null`                                   |          | Light Height [range 0..100].                                                                       |
| `lightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightIntensity` (C#, Go) · `light_intensity` (Rust, C++) | `number` \| `null`                                   |          | Light Intensity [range 0..1000].                                                                   |
| `lightPosition` (TypeScript, WebAssembly, Java, Python) · `LightPosition` (C#, Go) · `light_position` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                                                                    |
| `lightType` (TypeScript, WebAssembly, Java, Python) · `LightType` (C#, Go) · `light_type` (Rust, C++)                | `integer` \| `null`                                  |          | Light Type (0: Distant Light, 1: Point Light).                                                     |
| `metal` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Metal` (C#, Go)                                        | `number` \| `null`                                   |          | Metal [range 0..100].                                                                              |
| `property` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Property` (C#, Go)                                  | `integer` \| `null`                                  |          | Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation). |
| `roughness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roughness` (C#, Go)                                | `number` \| `null`                                   |          | Roughness [range 0.001..1].                                                                        |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                  | `number` \| `null`                                   |          | Softness [range 0..500].                                                                           |
| `specular` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Specular` (C#, Go)                                  | `number` \| `null`                                   |          | Specular [range 0..200].                                                                           |
| `using` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Using` (C#, Go)                                        | `integer` \| `null`                                  |          | Using (0: Effect Light, 1: AE Lights).                                                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPageCurl {#createPageCurl}

Create a configured `Page Curl` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createPageCurl(
    controls,
    foldPosition,
    foldDirection,
    foldRadius,
    lightDirection,
    render,
    backPage,
    backPageOpacity,
    paperColor
);
```

```ts [WebAssembly]
const result = DistortEffects.createPageCurl(options);
```

```csharp [C#]
var result = DistortEffects.CreatePageCurl(controls, foldPosition, foldDirection, foldRadius, lightDirection, render, backPage, backPageOpacity, paperColor);
```

```java [Java]
var result = DistortEffects.createPageCurl(controls, foldPosition, foldDirection, foldRadius, lightDirection, render, backPage, backPageOpacity, paperColor);
```

```python [Python]
result = DistortEffects.create_page_curl(controls, foldPosition, foldDirection, foldRadius, lightDirection, render, backPage, backPageOpacity, paperColor)
```

```go [Go]
result, _, err := client.DistortEffects.CreatePageCurl(ctx, options.CreatePageCurlOptions{})
```

```rust [Rust]
let result = DistortEffects::create_page_curl(CreatePageCurlOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_page_curl(controls, fold_position, fold_direction, fold_radius, light_direction, render, back_page, back_page_opacity, paper_color);
```

:::

**Parameters** (the fields of `CreatePageCurlOptions`)

| Name                                                                                                                     | Type                                                 | Required | Description                                                                                                       |
| ------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------- |
| `backPage` (TypeScript, WebAssembly, Java, Python) · `BackPage` (C#, Go) · `back_page` (Rust, C++)                       | `integer` \| `null`                                  |          | Back Page.                                                                                                        |
| `backPageOpacity` (TypeScript, WebAssembly, Java, Python) · `BackPageOpacity` (C#, Go) · `back_page_opacity` (Rust, C++) | `number` \| `null`                                   |          | Back Opacity [range 0..100].                                                                                      |
| `controls` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Controls` (C#, Go)                                      | `integer` \| `null`                                  |          | Controls (0: Classic UI, 1: Top Left Corner, 2: Top Right Corner, 3: Bottom Left Corner, 4: Bottom Right Corner). |
| `foldDirection` (TypeScript, WebAssembly, Java, Python) · `FoldDirection` (C#, Go) · `fold_direction` (Rust, C++)        | `number` \| `null`                                   |          | Fold Direction.                                                                                                   |
| `foldPosition` (TypeScript, WebAssembly, Java, Python) · `FoldPosition` (C#, Go) · `fold_position` (Rust, C++)           | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Fold Position.                                                                                                    |
| `foldRadius` (TypeScript, WebAssembly, Java, Python) · `FoldRadius` (C#, Go) · `fold_radius` (Rust, C++)                 | `number` \| `null`                                   |          | Fold Radius [range 0..1000].                                                                                      |
| `lightDirection` (TypeScript, WebAssembly, Java, Python) · `LightDirection` (C#, Go) · `light_direction` (Rust, C++)     | `number` \| `null`                                   |          | Light Direction.                                                                                                  |
| `paperColor` (TypeScript, WebAssembly, Java, Python) · `PaperColor` (C#, Go) · `paper_color` (Rust, C++)                 | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Paper Color.                                                                                                      |
| `render` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Render` (C#, Go)                                          | `integer` \| `null`                                  |          | Render (0: Front & Back Page, 1: Back Page, 2: Front Page).                                                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPerspectivePin {#createPerspectivePin}

Create a configured `Perspective Pin` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createPerspectivePin(
    topLeft,
    topRight,
    bottomLeft,
    bottomRight,
    perspective,
    unstretch,
    expandTop,
    expandLeft,
    expandRight,
    expandBottom
);
```

```ts [WebAssembly]
const result = DistortEffects.createPerspectivePin(options);
```

```csharp [C#]
var result = DistortEffects.CreatePerspectivePin(topLeft, topRight, bottomLeft, bottomRight, perspective, unstretch, expandTop, expandLeft, expandRight, expandBottom);
```

```java [Java]
var result = DistortEffects.createPerspectivePin(topLeft, topRight, bottomLeft, bottomRight, perspective, unstretch, expandTop, expandLeft, expandRight, expandBottom);
```

```python [Python]
result = DistortEffects.create_perspective_pin(topLeft, topRight, bottomLeft, bottomRight, perspective, unstretch, expandTop, expandLeft, expandRight, expandBottom)
```

```go [Go]
result, _, err := client.DistortEffects.CreatePerspectivePin(ctx, options.CreatePerspectivePinOptions{})
```

```rust [Rust]
let result = DistortEffects::create_perspective_pin(CreatePerspectivePinOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_perspective_pin(top_left, top_right, bottom_left, bottom_right, perspective, unstretch, expand_top, expand_left, expand_right, expand_bottom);
```

:::

**Parameters** (the fields of `CreatePerspectivePinOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                 |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------- |
| `bottomLeft` (TypeScript, WebAssembly, Java, Python) · `BottomLeft` (C#, Go) · `bottom_left` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Bottom Left.                |
| `bottomRight` (TypeScript, WebAssembly, Java, Python) · `BottomRight` (C#, Go) · `bottom_right` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Bottom Right.               |
| `expandBottom` (TypeScript, WebAssembly, Java, Python) · `ExpandBottom` (C#, Go) · `expand_bottom` (Rust, C++) | `number` \| `null`                                   |          | Bottom [range -200..1000].  |
| `expandLeft` (TypeScript, WebAssembly, Java, Python) · `ExpandLeft` (C#, Go) · `expand_left` (Rust, C++)       | `number` \| `null`                                   |          | Left [range -200..1000].    |
| `expandRight` (TypeScript, WebAssembly, Java, Python) · `ExpandRight` (C#, Go) · `expand_right` (Rust, C++)    | `number` \| `null`                                   |          | Right [range -200..1000].   |
| `expandTop` (TypeScript, WebAssembly, Java, Python) · `ExpandTop` (C#, Go) · `expand_top` (Rust, C++)          | `number` \| `null`                                   |          | Top [range -200..1000].     |
| `perspective` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Perspective` (C#, Go)                      | `number` \| `null`                                   |          | Perspective [range 0..100]. |
| `topLeft` (TypeScript, WebAssembly, Java, Python) · `TopLeft` (C#, Go) · `top_left` (Rust, C++)                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Top Left.                   |
| `topRight` (TypeScript, WebAssembly, Java, Python) · `TopRight` (C#, Go) · `top_right` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Top Right.                  |
| `unstretch` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unstretch` (C#, Go)                          | `boolean` \| `null`                                  |          | Unstretch.                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPolarCoordinates {#createPolarCoordinates}

Create a configured `Polar Coordinates` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createPolarCoordinates(interpolation, conversion);
```

```ts [WebAssembly]
const result = DistortEffects.createPolarCoordinates(options);
```

```csharp [C#]
var result = DistortEffects.CreatePolarCoordinates(interpolation, conversion);
```

```java [Java]
var result = DistortEffects.createPolarCoordinates(interpolation, conversion);
```

```python [Python]
result = DistortEffects.create_polar_coordinates(interpolation, conversion)
```

```go [Go]
result, _, err := client.DistortEffects.CreatePolarCoordinates(ctx, options.CreatePolarCoordinatesOptions{})
```

```rust [Rust]
let result = DistortEffects::create_polar_coordinates(CreatePolarCoordinatesOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_polar_coordinates(interpolation, conversion);
```

:::

**Parameters** (the fields of `CreatePolarCoordinatesOptions`)

| Name                                                                                          | Type                | Required | Description                                              |
| --------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------- |
| `conversion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Conversion` (C#, Go)       | `integer` \| `null` |          | Type of Conversion (0: Rect to Polar, 1: Polar to Rect). |
| `interpolation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Interpolation` (C#, Go) | `number` \| `null`  |          | Interpolation [range 0..100].                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPulsedRipple {#createPulsedRipple}

Create a configured `Pulsed Ripple` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createPulsedRipple(
    center,
    pulseLevel,
    timeSpan,
    amplitude,
    renderBump
);
```

```ts [WebAssembly]
const result = DistortEffects.createPulsedRipple(options);
```

```csharp [C#]
var result = DistortEffects.CreatePulsedRipple(center, pulseLevel, timeSpan, amplitude, renderBump);
```

```java [Java]
var result = DistortEffects.createPulsedRipple(center, pulseLevel, timeSpan, amplitude, renderBump);
```

```python [Python]
result = DistortEffects.create_pulsed_ripple(center, pulseLevel, timeSpan, amplitude, renderBump)
```

```go [Go]
result, _, err := client.DistortEffects.CreatePulsedRipple(ctx, options.CreatePulsedRippleOptions{})
```

```rust [Rust]
let result = DistortEffects::create_pulsed_ripple(CreatePulsedRippleOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_pulsed_ripple(center, pulse_level, time_span, amplitude, render_bump);
```

:::

**Parameters** (the fields of `CreatePulsedRippleOptions`)

| Name                                                                                                     | Type                                                 | Required | Description                                |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------ |
| `amplitude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amplitude` (C#, Go)                    | `number` \| `null`                                   |          | Amplitude [range -1000..1000].             |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                    |
| `pulseLevel` (TypeScript, WebAssembly, Java, Python) · `PulseLevel` (C#, Go) · `pulse_level` (Rust, C++) | `number` \| `null`                                   |          | Pulse Level (animate) [range -1000..1000]. |
| `renderBump` (TypeScript, WebAssembly, Java, Python) · `RenderBump` (C#, Go) · `render_bump` (Rust, C++) | `boolean` \| `null`                                  |          | Render Bump As Well.                       |
| `timeSpan` (TypeScript, WebAssembly, Java, Python) · `TimeSpan` (C#, Go) · `time_span` (Rust, C++)       | `number` \| `null`                                   |          | Time Span (sec) [range 0.01..100].         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPuppet {#createPuppet}

Create a configured `Puppet` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createPuppet(refinement);
```

```ts [WebAssembly]
const result = DistortEffects.createPuppet(options);
```

```csharp [C#]
var result = DistortEffects.CreatePuppet(refinement);
```

```java [Java]
var result = DistortEffects.createPuppet(refinement);
```

```python [Python]
result = DistortEffects.create_puppet(refinement)
```

```go [Go]
result, _, err := client.DistortEffects.CreatePuppet(ctx, options.CreatePuppetOptions{})
```

```rust [Rust]
let result = DistortEffects::create_puppet(CreatePuppetOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_puppet(refinement);
```

:::

**Parameters** (the fields of `CreatePuppetOptions`)

| Name                                                                                    | Type               | Required | Description                              |
| --------------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------------------- |
| `refinement` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Refinement` (C#, Go) | `number` \| `null` |          | Mesh Rotation Refinement [range 0..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createReshape {#createReshape}

Create a configured `Reshape` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createReshape(
    sourceMask,
    destinationMask,
    boundaryMask,
    percent,
    elasticity,
    interpolation
);
```

```ts [WebAssembly]
const result = DistortEffects.createReshape(options);
```

```csharp [C#]
var result = DistortEffects.CreateReshape(sourceMask, destinationMask, boundaryMask, percent, elasticity, interpolation);
```

```java [Java]
var result = DistortEffects.createReshape(sourceMask, destinationMask, boundaryMask, percent, elasticity, interpolation);
```

```python [Python]
result = DistortEffects.create_reshape(sourceMask, destinationMask, boundaryMask, percent, elasticity, interpolation)
```

```go [Go]
result, _, err := client.DistortEffects.CreateReshape(ctx, options.CreateReshapeOptions{})
```

```rust [Rust]
let result = DistortEffects::create_reshape(CreateReshapeOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_reshape(source_mask, destination_mask, boundary_mask, percent, elasticity, interpolation);
```

:::

**Parameters** (the fields of `CreateReshapeOptions`)

| Name                                                                                                                    | Type                | Required | Description                                                                                                                         |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `boundaryMask` (TypeScript, WebAssembly, Java, Python) · `BoundaryMask` (C#, Go) · `boundary_mask` (Rust, C++)          | `integer` \| `null` |          | Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).                    |
| `destinationMask` (TypeScript, WebAssembly, Java, Python) · `DestinationMask` (C#, Go) · `destination_mask` (Rust, C++) | `integer` \| `null` |          | Destination Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).                 |
| `elasticity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Elasticity` (C#, Go)                                 | `integer` \| `null` |          | Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid). |
| `interpolation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Interpolation` (C#, Go)                           | `integer` \| `null` |          | Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).                                                                           |
| `percent` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Percent` (C#, Go)                                       | `number` \| `null`  |          | Percent [range 0..100].                                                                                                             |
| `sourceMask` (TypeScript, WebAssembly, Java, Python) · `SourceMask` (C#, Go) · `source_mask` (Rust, C++)                | `integer` \| `null` |          | Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRipple {#createRipple}

Create a configured `Ripple` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createRipple(
    radius,
    center,
    conversion,
    speed,
    waveWidth,
    waveHeight,
    phase
);
```

```ts [WebAssembly]
const result = DistortEffects.createRipple(options);
```

```csharp [C#]
var result = DistortEffects.CreateRipple(radius, center, conversion, speed, waveWidth, waveHeight, phase);
```

```java [Java]
var result = DistortEffects.createRipple(radius, center, conversion, speed, waveWidth, waveHeight, phase);
```

```python [Python]
result = DistortEffects.create_ripple(radius, center, conversion, speed, waveWidth, waveHeight, phase)
```

```go [Go]
result, _, err := client.DistortEffects.CreateRipple(ctx, options.CreateRippleOptions{})
```

```rust [Rust]
let result = DistortEffects::create_ripple(CreateRippleOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_ripple(radius, center, conversion, speed, wave_width, wave_height, phase);
```

:::

**Parameters** (the fields of `CreateRippleOptions`)

| Name                                                                                                     | Type                                                 | Required | Description                                       |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center of Ripple.                                 |
| `conversion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Conversion` (C#, Go)                  | `integer` \| `null`                                  |          | Type of Conversion (0: Asymmetric, 1: Symmetric). |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)                            | `number` \| `null`                                   |          | Ripple Phase.                                     |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                          | `number` \| `null`                                   |          | Radius [range 0..100].                            |
| `speed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Speed` (C#, Go)                            | `number` \| `null`                                   |          | Wave Speed [range -15..15].                       |
| `waveHeight` (TypeScript, WebAssembly, Java, Python) · `WaveHeight` (C#, Go) · `wave_height` (Rust, C++) | `number` \| `null`                                   |          | Wave Height [range 0..400].                       |
| `waveWidth` (TypeScript, WebAssembly, Java, Python) · `WaveWidth` (C#, Go) · `wave_width` (Rust, C++)    | `number` \| `null`                                   |          | Wave Width [range 1..1000].                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRollingShutterRepair {#createRollingShutterRepair}

Create a configured `Rolling Shutter Repair` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createRollingShutterRepair(
    rollingShutterRate,
    scanDirection,
    advancedMethod,
    advancedDetailedAnalysis,
    advancedPixelMotionDetail
);
```

```ts [WebAssembly]
const result = DistortEffects.createRollingShutterRepair(options);
```

```csharp [C#]
var result = DistortEffects.CreateRollingShutterRepair(rollingShutterRate, scanDirection, advancedMethod, advancedDetailedAnalysis, advancedPixelMotionDetail);
```

```java [Java]
var result = DistortEffects.createRollingShutterRepair(rollingShutterRate, scanDirection, advancedMethod, advancedDetailedAnalysis, advancedPixelMotionDetail);
```

```python [Python]
result = DistortEffects.create_rolling_shutter_repair(rollingShutterRate, scanDirection, advancedMethod, advancedDetailedAnalysis, advancedPixelMotionDetail)
```

```go [Go]
result, _, err := client.DistortEffects.CreateRollingShutterRepair(ctx, options.CreateRollingShutterRepairOptions{})
```

```rust [Rust]
let result = DistortEffects::create_rolling_shutter_repair(CreateRollingShutterRepairOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_rolling_shutter_repair(rolling_shutter_rate, scan_direction, advanced_method, advanced_detailed_analysis, advanced_pixel_motion_detail);
```

:::

**Parameters** (the fields of `CreateRollingShutterRepairOptions`)

| Name                                                                                                                                                    | Type                | Required | Description                                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------ |
| `advancedDetailedAnalysis` (TypeScript, WebAssembly, Java, Python) · `AdvancedDetailedAnalysis` (C#, Go) · `advanced_detailed_analysis` (Rust, C++)     | `boolean` \| `null` |          | Detailed Analysis.                                                                   |
| `advancedMethod` (TypeScript, WebAssembly, Java, Python) · `AdvancedMethod` (C#, Go) · `advanced_method` (Rust, C++)                                    | `integer` \| `null` |          | Method (0: Warp, 1: Pixel Motion).                                                   |
| `advancedPixelMotionDetail` (TypeScript, WebAssembly, Java, Python) · `AdvancedPixelMotionDetail` (C#, Go) · `advanced_pixel_motion_detail` (Rust, C++) | `number` \| `null`  |          | Pixel Motion Detail [range 0..100].                                                  |
| `rollingShutterRate` (TypeScript, WebAssembly, Java, Python) · `RollingShutterRate` (C#, Go) · `rolling_shutter_rate` (Rust, C++)                       | `number` \| `null`  |          | Rolling Shutter Rate [range 0..100].                                                 |
| `scanDirection` (TypeScript, WebAssembly, Java, Python) · `ScanDirection` (C#, Go) · `scan_direction` (Rust, C++)                                       | `integer` \| `null` |          | Scan Direction (0: Top → Bottom, 1: Bottom → Top, 2: Left → Right, 3: Right → Left). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createScaledTiles {#createScaledTiles}

Create a configured `Scaled Tiles` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createScaledTiles(scale, center, blendWithOriginal);
```

```ts [WebAssembly]
const result = DistortEffects.createScaledTiles(options);
```

```csharp [C#]
var result = DistortEffects.CreateScaledTiles(scale, center, blendWithOriginal);
```

```java [Java]
var result = DistortEffects.createScaledTiles(scale, center, blendWithOriginal);
```

```python [Python]
result = DistortEffects.create_scaled_tiles(scale, center, blendWithOriginal)
```

```go [Go]
result, _, err := client.DistortEffects.CreateScaledTiles(ctx, options.CreateScaledTilesOptions{})
```

```rust [Rust]
let result = DistortEffects::create_scaled_tiles(CreateScaledTilesOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_scaled_tiles(scale, center, blend_with_original);
```

:::

**Parameters** (the fields of `CreateScaledTilesOptions`)

| Name                                                                                                                           | Type                                                 | Required | Description                       |
| ------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | --------------------------------- |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++) | `number` \| `null`                                   |          | Blend w. Original [range 0..100]. |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                           |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                  | `number` \| `null`                                   |          | Scale [range 1..10000].           |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSlant {#createSlant}

Create a configured `Slant` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createSlant(slant, stretching, height, floor, setColor, color);
```

```ts [WebAssembly]
const result = DistortEffects.createSlant(options);
```

```csharp [C#]
var result = DistortEffects.CreateSlant(slant, stretching, height, floor, setColor, color);
```

```java [Java]
var result = DistortEffects.createSlant(slant, stretching, height, floor, setColor, color);
```

```python [Python]
result = DistortEffects.create_slant(slant, stretching, height, floor, setColor, color)
```

```go [Go]
result, _, err := client.DistortEffects.CreateSlant(ctx, options.CreateSlantOptions{})
```

```rust [Rust]
let result = DistortEffects::create_slant(CreateSlantOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_slant(slant, stretching, height, floor, set_color, color);
```

:::

**Parameters** (the fields of `CreateSlantOptions`)

| Name                                                                                               | Type                                                 | Required | Description                 |
| -------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                      | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                      |
| `floor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Floor` (C#, Go)                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Floor.                      |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                    | `number` \| `null`                                   |          | Height [range -1000..1000]. |
| `setColor` (TypeScript, WebAssembly, Java, Python) · `SetColor` (C#, Go) · `set_color` (Rust, C++) | `boolean` \| `null`                                  |          | Set Color.                  |
| `slant` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Slant` (C#, Go)                      | `number` \| `null`                                   |          | Slant [range -1000..1000].  |
| `stretching` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stretching` (C#, Go)            | `boolean` \| `null`                                  |          | Stretching.                 |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSmear {#createSmear}

Create a configured `Smear` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createSmear(
    sourceMask,
    boundaryMask,
    maskOffset,
    maskRotation,
    maskScale,
    percent,
    elasticity,
    interpolation
);
```

```ts [WebAssembly]
const result = DistortEffects.createSmear(options);
```

```csharp [C#]
var result = DistortEffects.CreateSmear(sourceMask, boundaryMask, maskOffset, maskRotation, maskScale, percent, elasticity, interpolation);
```

```java [Java]
var result = DistortEffects.createSmear(sourceMask, boundaryMask, maskOffset, maskRotation, maskScale, percent, elasticity, interpolation);
```

```python [Python]
result = DistortEffects.create_smear(sourceMask, boundaryMask, maskOffset, maskRotation, maskScale, percent, elasticity, interpolation)
```

```go [Go]
result, _, err := client.DistortEffects.CreateSmear(ctx, options.CreateSmearOptions{})
```

```rust [Rust]
let result = DistortEffects::create_smear(CreateSmearOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_smear(source_mask, boundary_mask, mask_offset, mask_rotation, mask_scale, percent, elasticity, interpolation);
```

:::

**Parameters** (the fields of `CreateSmearOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                                                                                                                         |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `boundaryMask` (TypeScript, WebAssembly, Java, Python) · `BoundaryMask` (C#, Go) · `boundary_mask` (Rust, C++) | `integer` \| `null`                                  |          | Boundary Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).                    |
| `elasticity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Elasticity` (C#, Go)                        | `integer` \| `null`                                  |          | Elasticity (0: Stiff, 1: Less Stiff, 2: Below Normal, 3: Absolutely Normal, 4: Above Average, 5: Loose, 6: Liquid, 7: Super Fluid). |
| `interpolation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Interpolation` (C#, Go)                  | `integer` \| `null`                                  |          | Interpolation Method (0: Discrete, 1: Linear, 2: Smooth).                                                                           |
| `maskOffset` (TypeScript, WebAssembly, Java, Python) · `MaskOffset` (C#, Go) · `mask_offset` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Mask Offset.                                                                                                                        |
| `maskRotation` (TypeScript, WebAssembly, Java, Python) · `MaskRotation` (C#, Go) · `mask_rotation` (Rust, C++) | `number` \| `null`                                   |          | Mask Rotation.                                                                                                                      |
| `maskScale` (TypeScript, WebAssembly, Java, Python) · `MaskScale` (C#, Go) · `mask_scale` (Rust, C++)          | `number` \| `null`                                   |          | Mask Scale [range 1..1000].                                                                                                         |
| `percent` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Percent` (C#, Go)                              | `number` \| `null`                                   |          | Percent [range 0..100].                                                                                                             |
| `sourceMask` (TypeScript, WebAssembly, Java, Python) · `SourceMask` (C#, Go) · `source_mask` (Rust, C++)       | `integer` \| `null`                                  |          | Source Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8).                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSpherize {#createSpherize}

Create a configured `Spherize` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createSpherize(radius, center);
```

```ts [WebAssembly]
const result = DistortEffects.createSpherize(options);
```

```csharp [C#]
var result = DistortEffects.CreateSpherize(radius, center);
```

```java [Java]
var result = DistortEffects.createSpherize(radius, center);
```

```python [Python]
result = DistortEffects.create_spherize(radius, center)
```

```go [Go]
result, _, err := client.DistortEffects.CreateSpherize(ctx, options.CreateSpherizeOptions{})
```

```rust [Rust]
let result = DistortEffects::create_spherize(CreateSpherizeOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_spherize(radius, center);
```

:::

**Parameters** (the fields of `CreateSpherizeOptions`)

| Name                                                                            | Type                                                 | Required | Description             |
| ------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center of Sphere.       |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go) | `number` \| `null`                                   |          | Radius [range 0..2500]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSplitWarp {#createSplitWarp}

Create a configured `Split Warp` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createSplitWarp(pointA, pointB, split);
```

```ts [WebAssembly]
const result = DistortEffects.createSplitWarp(options);
```

```csharp [C#]
var result = DistortEffects.CreateSplitWarp(pointA, pointB, split);
```

```java [Java]
var result = DistortEffects.createSplitWarp(pointA, pointB, split);
```

```python [Python]
result = DistortEffects.create_split_warp(pointA, pointB, split)
```

```go [Go]
result, _, err := client.DistortEffects.CreateSplitWarp(ctx, options.CreateSplitWarpOptions{})
```

```rust [Rust]
let result = DistortEffects::create_split_warp(CreateSplitWarpOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_split_warp(point_a, point_b, split);
```

:::

**Parameters** (the fields of `CreateSplitWarpOptions`)

| Name                                                                                         | Type                                                 | Required | Description            |
| -------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------- |
| `pointA` (TypeScript, WebAssembly, Java, Python) · `PointA` (C#, Go) · `point_a` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point A.               |
| `pointB` (TypeScript, WebAssembly, Java, Python) · `PointB` (C#, Go) · `point_b` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point B.               |
| `split` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Split` (C#, Go)                | `number` \| `null`                                   |          | Split [range 0..1000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTileGrid {#createTileGrid}

Create a configured `Tile Grid` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createTileGrid(
    horizontalScale,
    verticalScale,
    tileSize,
    rotation,
    cutTiles
);
```

```ts [WebAssembly]
const result = DistortEffects.createTileGrid(options);
```

```csharp [C#]
var result = DistortEffects.CreateTileGrid(horizontalScale, verticalScale, tileSize, rotation, cutTiles);
```

```java [Java]
var result = DistortEffects.createTileGrid(horizontalScale, verticalScale, tileSize, rotation, cutTiles);
```

```python [Python]
result = DistortEffects.create_tile_grid(horizontalScale, verticalScale, tileSize, rotation, cutTiles)
```

```go [Go]
result, _, err := client.DistortEffects.CreateTileGrid(ctx, options.CreateTileGridOptions{})
```

```rust [Rust]
let result = DistortEffects::create_tile_grid(CreateTileGridOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_tile_grid(horizontal_scale, vertical_scale, tile_size, rotation, cut_tiles);
```

:::

**Parameters** (the fields of `CreateTileGridOptions`)

| Name                                                                                                                    | Type                | Required | Description                       |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------- |
| `cutTiles` (TypeScript, WebAssembly, Java, Python) · `CutTiles` (C#, Go) · `cut_tiles` (Rust, C++)                      | `boolean` \| `null` |          | Cut Tiles.                        |
| `horizontalScale` (TypeScript, WebAssembly, Java, Python) · `HorizontalScale` (C#, Go) · `horizontal_scale` (Rust, C++) | `number` \| `null`  |          | Horizontal Scale [range 1..1000]. |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                     | `number` \| `null`  |          | Rotation.                         |
| `tileSize` (TypeScript, WebAssembly, Java, Python) · `TileSize` (C#, Go) · `tile_size` (Rust, C++)                      | `number` \| `null`  |          | Tile Size [range 0.5..100].       |
| `verticalScale` (TypeScript, WebAssembly, Java, Python) · `VerticalScale` (C#, Go) · `vertical_scale` (Rust, C++)       | `number` \| `null`  |          | Vertical Scale [range 1..1000].   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTransform {#createTransform}

Create a configured `Transform` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createTransform(
    anchor,
    position,
    uniform,
    scaleHeight,
    scaleWidth,
    skew,
    skewAxis,
    rotation,
    opacity,
    useCompositionShutterAngle,
    shutterAngle,
    sampling
);
```

```ts [WebAssembly]
const result = DistortEffects.createTransform(options);
```

```csharp [C#]
var result = DistortEffects.CreateTransform(anchor, position, uniform, scaleHeight, scaleWidth, skew, skewAxis, rotation, opacity, useCompositionShutterAngle, shutterAngle, sampling);
```

```java [Java]
var result = DistortEffects.createTransform(anchor, position, uniform, scaleHeight, scaleWidth, skew, skewAxis, rotation, opacity, useCompositionShutterAngle, shutterAngle, sampling);
```

```python [Python]
result = DistortEffects.create_transform(anchor, position, uniform, scaleHeight, scaleWidth, skew, skewAxis, rotation, opacity, useCompositionShutterAngle, shutterAngle, sampling)
```

```go [Go]
result, _, err := client.DistortEffects.CreateTransform(ctx, options.CreateTransformOptions{})
```

```rust [Rust]
let result = DistortEffects::create_transform(CreateTransformOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_transform(anchor, position, uniform, scale_height, scale_width, skew, skew_axis, rotation, opacity, use_composition_shutter_angle, shutter_angle, sampling);
```

:::

**Parameters** (the fields of `CreateTransformOptions`)

| Name                                                                                                                                                       | Type                                                 | Required | Description                         |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                                                            | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Anchor Point.                       |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                                          | `number` \| `null`                                   |          | Opacity [range 0..100].             |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                           |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                                        | `number` \| `null`                                   |          | Rotation.                           |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                                                        | `integer` \| `null`                                  |          | Sampling (0: Bilinear, 1: Bicubic). |
| `scaleHeight` (TypeScript, WebAssembly, Java, Python) · `ScaleHeight` (C#, Go) · `scale_height` (Rust, C++)                                                | `number` \| `null`                                   |          | Scale Height [range -30000..30000]. |
| `scaleWidth` (TypeScript, WebAssembly, Java, Python) · `ScaleWidth` (C#, Go) · `scale_width` (Rust, C++)                                                   | `number` \| `null`                                   |          | Scale Width [range -30000..30000].  |
| `shutterAngle` (TypeScript, WebAssembly, Java, Python) · `ShutterAngle` (C#, Go) · `shutter_angle` (Rust, C++)                                             | `number` \| `null`                                   |          | Shutter Angle [range 0..720].       |
| `skew` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Skew` (C#, Go)                                                                                | `number` \| `null`                                   |          | Skew [range -70..70].               |
| `skewAxis` (TypeScript, WebAssembly, Java, Python) · `SkewAxis` (C#, Go) · `skew_axis` (Rust, C++)                                                         | `number` \| `null`                                   |          | Skew Axis.                          |
| `uniform` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Uniform` (C#, Go)                                                                          | `boolean` \| `null`                                  |          | Uniform Scale.                      |
| `useCompositionShutterAngle` (TypeScript, WebAssembly, Java, Python) · `UseCompositionShutterAngle` (C#, Go) · `use_composition_shutter_angle` (Rust, C++) | `boolean` \| `null`                                  |          | Use Composition's Shutter Angle.    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTurbulentDisplace {#createTurbulentDisplace}

Create a configured `Turbulent Displace` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createTurbulentDisplace(
    displacement,
    amount,
    size,
    offset,
    complexity,
    evolution,
    evolutionOptionsCycleEvolution,
    evolutionOptionsCycle,
    evolutionOptionsRandomSeed,
    pinning,
    resizeLayer,
    antialiasing
);
```

```ts [WebAssembly]
const result = DistortEffects.createTurbulentDisplace(options);
```

```csharp [C#]
var result = DistortEffects.CreateTurbulentDisplace(displacement, amount, size, offset, complexity, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed, pinning, resizeLayer, antialiasing);
```

```java [Java]
var result = DistortEffects.createTurbulentDisplace(displacement, amount, size, offset, complexity, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed, pinning, resizeLayer, antialiasing);
```

```python [Python]
result = DistortEffects.create_turbulent_displace(displacement, amount, size, offset, complexity, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed, pinning, resizeLayer, antialiasing)
```

```go [Go]
result, _, err := client.DistortEffects.CreateTurbulentDisplace(ctx, options.CreateTurbulentDisplaceOptions{})
```

```rust [Rust]
let result = DistortEffects::create_turbulent_displace(CreateTurbulentDisplaceOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_turbulent_displace(displacement, amount, size, offset, complexity, evolution, evolution_options_cycle_evolution, evolution_options_cycle, evolution_options_random_seed, pinning, resize_layer, antialiasing);
```

:::

**Parameters** (the fields of `CreateTurbulentDisplaceOptions`)

| Name                                                                                                                                                                   | Type                                                 | Required | Description                                                                                                                                                                                                                                                                          |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)                                                                                        | `number` \| `null`                                   |          | Amount [range -10000..10000].                                                                                                                                                                                                                                                        |
| `antialiasing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Antialiasing` (C#, Go)                                                                            | `integer` \| `null`                                  |          | Antialiasing for Best Quality (0: Low, 1: High).                                                                                                                                                                                                                                     |
| `complexity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Complexity` (C#, Go)                                                                                | `number` \| `null`                                   |          | Complexity [range 1..10].                                                                                                                                                                                                                                                            |
| `displacement` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Displacement` (C#, Go)                                                                            | `integer` \| `null`                                  |          | Displacement (0: Turbulent, 1: Bulge, 2: Twist, 3: Turbulent Smoother, 4: Bulge Smoother, 5: Twist Smoother, 6: Vertical Displacement, 7: Horizontal Displacement, 8: Cross Displacement).                                                                                           |
| `evolution` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Evolution` (C#, Go)                                                                                  | `number` \| `null`                                   |          | Evolution.                                                                                                                                                                                                                                                                           |
| `evolutionOptionsCycle` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycle` (C#, Go) · `evolution_options_cycle` (Rust, C++)                             | `number` \| `null`                                   |          | Cycle (in Revolutions) [range 1..1000].                                                                                                                                                                                                                                              |
| `evolutionOptionsCycleEvolution` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycleEvolution` (C#, Go) · `evolution_options_cycle_evolution` (Rust, C++) | `boolean` \| `null`                                  |          | Cycle Evolution.                                                                                                                                                                                                                                                                     |
| `evolutionOptionsRandomSeed` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsRandomSeed` (C#, Go) · `evolution_options_random_seed` (Rust, C++)             | `number` \| `null`                                   |          | Random Seed [range 0..100000].                                                                                                                                                                                                                                                       |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)                                                                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset (Turbulence).                                                                                                                                                                                                                                                                 |
| `pinning` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pinning` (C#, Go)                                                                                      | `integer` \| `null`                                  |          | Pinning (0: None, 1: Pin All, 2: Pin Horizontal, 3: Pin Vertical, 4: Pin Left, 5: Pin Top, 6: Pin Right, 7: Pin Bottom, 8: Pin All Locked, 9: Pin Horizontal Locked, 10: Pin Vertical Locked, 11: Pin Left Locked, 12: Pin Top Locked, 13: Pin Right Locked, 14: Pin Bottom Locked). |
| `resizeLayer` (TypeScript, WebAssembly, Java, Python) · `ResizeLayer` (C#, Go) · `resize_layer` (Rust, C++)                                                            | `boolean` \| `null`                                  |          | Resize Layer.                                                                                                                                                                                                                                                                        |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                                                                            | `number` \| `null`                                   |          | Size [range 2..4000].                                                                                                                                                                                                                                                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTwirl {#createTwirl}

Create a configured `Twirl` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createTwirl(angle, radius, center);
```

```ts [WebAssembly]
const result = DistortEffects.createTwirl(options);
```

```csharp [C#]
var result = DistortEffects.CreateTwirl(angle, radius, center);
```

```java [Java]
var result = DistortEffects.createTwirl(angle, radius, center);
```

```python [Python]
result = DistortEffects.create_twirl(angle, radius, center)
```

```go [Go]
result, _, err := client.DistortEffects.CreateTwirl(ctx, options.CreateTwirlOptions{})
```

```rust [Rust]
let result = DistortEffects::create_twirl(CreateTwirlOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_twirl(angle, radius, center);
```

:::

**Parameters** (the fields of `CreateTwirlOptions`)

| Name                                                                            | Type                                                 | Required | Description                  |
| ------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------- |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go)   | `number` \| `null`                                   |          | Angle.                       |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Twirl Center.                |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go) | `number` \| `null`                                   |          | Twirl Radius [range 0..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTwirlLegacy {#createTwirlLegacy}

Create a configured `Twirl (Legacy)` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createTwirlLegacy(angle, radius, center);
```

```ts [WebAssembly]
const result = DistortEffects.createTwirlLegacy(options);
```

```csharp [C#]
var result = DistortEffects.CreateTwirlLegacy(angle, radius, center);
```

```java [Java]
var result = DistortEffects.createTwirlLegacy(angle, radius, center);
```

```python [Python]
result = DistortEffects.create_twirl_legacy(angle, radius, center)
```

```go [Go]
result, _, err := client.DistortEffects.CreateTwirlLegacy(ctx, options.CreateTwirlLegacyOptions{})
```

```rust [Rust]
let result = DistortEffects::create_twirl_legacy(CreateTwirlLegacyOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_twirl_legacy(angle, radius, center);
```

:::

**Parameters** (the fields of `CreateTwirlLegacyOptions`)

| Name                                                                            | Type                                                 | Required | Description                  |
| ------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------- |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go)   | `number` \| `null`                                   |          | Angle.                       |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Twirl Center.                |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go) | `number` \| `null`                                   |          | Twirl Radius [range 0..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTwoPointBend {#createTwoPointBend}

Create a configured `Two-Point Bend` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createTwoPointBend(bend, start, end, renderPrestart, distort);
```

```ts [WebAssembly]
const result = DistortEffects.createTwoPointBend(options);
```

```csharp [C#]
var result = DistortEffects.CreateTwoPointBend(bend, start, end, renderPrestart, distort);
```

```java [Java]
var result = DistortEffects.createTwoPointBend(bend, start, end, renderPrestart, distort);
```

```python [Python]
result = DistortEffects.create_two_point_bend(bend, start, end, renderPrestart, distort)
```

```go [Go]
result, _, err := client.DistortEffects.CreateTwoPointBend(ctx, options.CreateTwoPointBendOptions{})
```

```rust [Rust]
let result = DistortEffects::create_two_point_bend(CreateTwoPointBendOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_two_point_bend(bend, start, end, render_prestart, distort);
```

:::

**Parameters** (the fields of `CreateTwoPointBendOptions`)

| Name                                                                                                                 | Type                                                 | Required | Description                              |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------- |
| `bend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bend` (C#, Go)                                          | `number` \| `null`                                   |          | Bend.                                    |
| `distort` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distort` (C#, Go)                                    | `integer` \| `null`                                  |          | Distort (0: Normal, 1: Preserve Length). |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                            | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | End.                                     |
| `renderPrestart` (TypeScript, WebAssembly, Java, Python) · `RenderPrestart` (C#, Go) · `render_prestart` (Rust, C++) | `integer` \| `null`                                  |          | Render Prestart (0: None, 1: Static).    |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Start.                                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createWarp {#createWarp}

Create a configured `Warp` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createWarp(
    warpStyle,
    warpAxis,
    bend,
    horizontalDistortion,
    verticalDistortion
);
```

```ts [WebAssembly]
const result = DistortEffects.createWarp(options);
```

```csharp [C#]
var result = DistortEffects.CreateWarp(warpStyle, warpAxis, bend, horizontalDistortion, verticalDistortion);
```

```java [Java]
var result = DistortEffects.createWarp(warpStyle, warpAxis, bend, horizontalDistortion, verticalDistortion);
```

```python [Python]
result = DistortEffects.create_warp(warpStyle, warpAxis, bend, horizontalDistortion, verticalDistortion)
```

```go [Go]
result, _, err := client.DistortEffects.CreateWarp(ctx, options.CreateWarpOptions{})
```

```rust [Rust]
let result = DistortEffects::create_warp(CreateWarpOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_warp(warp_style, warp_axis, bend, horizontal_distortion, vertical_distortion);
```

:::

**Parameters** (the fields of `CreateWarpOptions`)

| Name                                                                                                                                   | Type                | Required | Description                                                                                                                                                                                |
| -------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `bend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bend` (C#, Go)                                                            | `number` \| `null`  |          | Bend [range -100..100].                                                                                                                                                                    |
| `horizontalDistortion` (TypeScript, WebAssembly, Java, Python) · `HorizontalDistortion` (C#, Go) · `horizontal_distortion` (Rust, C++) | `number` \| `null`  |          | Horizontal Distortion [range -100..100].                                                                                                                                                   |
| `verticalDistortion` (TypeScript, WebAssembly, Java, Python) · `VerticalDistortion` (C#, Go) · `vertical_distortion` (Rust, C++)       | `number` \| `null`  |          | Vertical Distortion [range -100..100].                                                                                                                                                     |
| `warpAxis` (TypeScript, WebAssembly, Java, Python) · `WarpAxis` (C#, Go) · `warp_axis` (Rust, C++)                                     | `integer` \| `null` |          | Warp Axis (0: Horizontal, 1: Vertical).                                                                                                                                                    |
| `warpStyle` (TypeScript, WebAssembly, Java, Python) · `WarpStyle` (C#, Go) · `warp_style` (Rust, C++)                                  | `integer` \| `null` |          | Warp Style (0: Arc, 1: Arc Lower, 2: Arc Upper, 3: Arch, 4: Bulge, 5: Shell Lower, 6: Shell Upper, 7: Flag, 8: Wave, 9: Fish, 10: Rise, 11: Fisheye, 12: Inflate, 13: Squeeze, 14: Twist). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createWarpStabilizer {#createWarpStabilizer}

Create a configured `Warp Stabilizer` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createWarpStabilizer(
    stabilizationResult,
    stabilizationSmoothness,
    stabilizationMethod,
    stabilizationPreserveScale,
    bordersFraming,
    bordersAutoScaleMaximumScale,
    bordersAutoScaleActionSafeMargin,
    bordersAdditionalScale,
    advancedDetailedAnalysis,
    advancedFastAnalysis,
    advancedRollingShutterRipple,
    advancedCropLessSmoothMore,
    advancedSynthesizeInputRange,
    advancedSynthesizeEdgeFeather,
    advancedEdgeCroppingLeft,
    advancedEdgeCroppingTop,
    advancedEdgeCroppingRight,
    advancedEdgeCroppingBottom,
    advancedObjective,
    advancedTargetLayer,
    advancedHideWarningBanner,
    advancedShowTrackPoints,
    advancedTrackPointSize,
    advancedAutoDeletePoints
);
```

```ts [WebAssembly]
const result = DistortEffects.createWarpStabilizer(options);
```

```csharp [C#]
var result = DistortEffects.CreateWarpStabilizer(stabilizationResult, stabilizationSmoothness, stabilizationMethod, stabilizationPreserveScale, bordersFraming, bordersAutoScaleMaximumScale, bordersAutoScaleActionSafeMargin, bordersAdditionalScale, advancedDetailedAnalysis, advancedFastAnalysis, advancedRollingShutterRipple, advancedCropLessSmoothMore, advancedSynthesizeInputRange, advancedSynthesizeEdgeFeather, advancedEdgeCroppingLeft, advancedEdgeCroppingTop, advancedEdgeCroppingRight, advancedEdgeCroppingBottom, advancedObjective, advancedTargetLayer, advancedHideWarningBanner, advancedShowTrackPoints, advancedTrackPointSize, advancedAutoDeletePoints);
```

```java [Java]
var result = DistortEffects.createWarpStabilizer(stabilizationResult, stabilizationSmoothness, stabilizationMethod, stabilizationPreserveScale, bordersFraming, bordersAutoScaleMaximumScale, bordersAutoScaleActionSafeMargin, bordersAdditionalScale, advancedDetailedAnalysis, advancedFastAnalysis, advancedRollingShutterRipple, advancedCropLessSmoothMore, advancedSynthesizeInputRange, advancedSynthesizeEdgeFeather, advancedEdgeCroppingLeft, advancedEdgeCroppingTop, advancedEdgeCroppingRight, advancedEdgeCroppingBottom, advancedObjective, advancedTargetLayer, advancedHideWarningBanner, advancedShowTrackPoints, advancedTrackPointSize, advancedAutoDeletePoints);
```

```python [Python]
result = DistortEffects.create_warp_stabilizer(stabilizationResult, stabilizationSmoothness, stabilizationMethod, stabilizationPreserveScale, bordersFraming, bordersAutoScaleMaximumScale, bordersAutoScaleActionSafeMargin, bordersAdditionalScale, advancedDetailedAnalysis, advancedFastAnalysis, advancedRollingShutterRipple, advancedCropLessSmoothMore, advancedSynthesizeInputRange, advancedSynthesizeEdgeFeather, advancedEdgeCroppingLeft, advancedEdgeCroppingTop, advancedEdgeCroppingRight, advancedEdgeCroppingBottom, advancedObjective, advancedTargetLayer, advancedHideWarningBanner, advancedShowTrackPoints, advancedTrackPointSize, advancedAutoDeletePoints)
```

```go [Go]
result, _, err := client.DistortEffects.CreateWarpStabilizer(ctx, options.CreateWarpStabilizerOptions{})
```

```rust [Rust]
let result = DistortEffects::create_warp_stabilizer(CreateWarpStabilizerOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_warp_stabilizer(stabilization_result, stabilization_smoothness, stabilization_method, stabilization_preserve_scale, borders_framing, borders_auto_scale_maximum_scale, borders_auto_scale_action_safe_margin, borders_additional_scale, advanced_detailed_analysis, advanced_fast_analysis, advanced_rolling_shutter_ripple, advanced_crop_less_smooth_more, advanced_synthesize_input_range, advanced_synthesize_edge_feather, advanced_edge_cropping_left, advanced_edge_cropping_top, advanced_edge_cropping_right, advanced_edge_cropping_bottom, advanced_objective, advanced_target_layer, advanced_hide_warning_banner, advanced_show_track_points, advanced_track_point_size, advanced_auto_delete_points);
```

:::

**Parameters** (the fields of `CreateWarpStabilizerOptions`)

| Name                                                                                                                                                                           | Type                | Required | Description                                                                                                      |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------- |
| `advancedAutoDeletePoints` (TypeScript, WebAssembly, Java, Python) · `AdvancedAutoDeletePoints` (C#, Go) · `advanced_auto_delete_points` (Rust, C++)                           | `boolean` \| `null` |          | Auto-delete Points Across Time.                                                                                  |
| `advancedCropLessSmoothMore` (TypeScript, WebAssembly, Java, Python) · `AdvancedCropLessSmoothMore` (C#, Go) · `advanced_crop_less_smooth_more` (Rust, C++)                    | `number` \| `null`  |          | Crop Less &lt;-&gt; Smooth More [range 0..100].                                                                  |
| `advancedDetailedAnalysis` (TypeScript, WebAssembly, Java, Python) · `AdvancedDetailedAnalysis` (C#, Go) · `advanced_detailed_analysis` (Rust, C++)                            | `boolean` \| `null` |          | Detailed Analysis.                                                                                               |
| `advancedEdgeCroppingBottom` (TypeScript, WebAssembly, Java, Python) · `AdvancedEdgeCroppingBottom` (C#, Go) · `advanced_edge_cropping_bottom` (Rust, C++)                     | `number` \| `null`  |          | Bottom [range 0..1000].                                                                                          |
| `advancedEdgeCroppingLeft` (TypeScript, WebAssembly, Java, Python) · `AdvancedEdgeCroppingLeft` (C#, Go) · `advanced_edge_cropping_left` (Rust, C++)                           | `number` \| `null`  |          | Left [range 0..1000].                                                                                            |
| `advancedEdgeCroppingRight` (TypeScript, WebAssembly, Java, Python) · `AdvancedEdgeCroppingRight` (C#, Go) · `advanced_edge_cropping_right` (Rust, C++)                        | `number` \| `null`  |          | Right [range 0..1000].                                                                                           |
| `advancedEdgeCroppingTop` (TypeScript, WebAssembly, Java, Python) · `AdvancedEdgeCroppingTop` (C#, Go) · `advanced_edge_cropping_top` (Rust, C++)                              | `number` \| `null`  |          | Top [range 0..1000].                                                                                             |
| `advancedFastAnalysis` (TypeScript, WebAssembly, Java, Python) · `AdvancedFastAnalysis` (C#, Go) · `advanced_fast_analysis` (Rust, C++)                                        | `boolean` \| `null` |          | Fast Analysis.                                                                                                   |
| `advancedHideWarningBanner` (TypeScript, WebAssembly, Java, Python) · `AdvancedHideWarningBanner` (C#, Go) · `advanced_hide_warning_banner` (Rust, C++)                        | `boolean` \| `null` |          | Hide Warning Banner.                                                                                             |
| `advancedObjective` (TypeScript, WebAssembly, Java, Python) · `AdvancedObjective` (C#, Go) · `advanced_objective` (Rust, C++)                                                  | `integer` \| `null` |          | Objective (0: Stabilize This Layer, 1: Stabilize Target Layer).                                                  |
| `advancedRollingShutterRipple` (TypeScript, WebAssembly, Java, Python) · `AdvancedRollingShutterRipple` (C#, Go) · `advanced_rolling_shutter_ripple` (Rust, C++)               | `integer` \| `null` |          | Rolling Shutter Ripple (0: Automatic Reduction, 1: Enhanced Reduction).                                          |
| `advancedShowTrackPoints` (TypeScript, WebAssembly, Java, Python) · `AdvancedShowTrackPoints` (C#, Go) · `advanced_show_track_points` (Rust, C++)                              | `boolean` \| `null` |          | Show Track Points.                                                                                               |
| `advancedSynthesizeEdgeFeather` (TypeScript, WebAssembly, Java, Python) · `AdvancedSynthesizeEdgeFeather` (C#, Go) · `advanced_synthesize_edge_feather` (Rust, C++)            | `number` \| `null`  |          | Synthesis Edge Feather [range 0..100].                                                                           |
| `advancedSynthesizeInputRange` (TypeScript, WebAssembly, Java, Python) · `AdvancedSynthesizeInputRange` (C#, Go) · `advanced_synthesize_input_range` (Rust, C++)               | `number` \| `null`  |          | Synthesis Input Range (seconds) [range 0..10].                                                                   |
| `advancedTargetLayer` (TypeScript, WebAssembly, Java, Python) · `AdvancedTargetLayer` (C#, Go) · `advanced_target_layer` (Rust, C++)                                           | `integer` \| `null` |          | Target Layer.                                                                                                    |
| `advancedTrackPointSize` (TypeScript, WebAssembly, Java, Python) · `AdvancedTrackPointSize` (C#, Go) · `advanced_track_point_size` (Rust, C++)                                 | `number` \| `null`  |          | Track Point Size [range 0..1000].                                                                                |
| `bordersAdditionalScale` (TypeScript, WebAssembly, Java, Python) · `BordersAdditionalScale` (C#, Go) · `borders_additional_scale` (Rust, C++)                                  | `number` \| `null`  |          | Additional Scale [range 1..1000].                                                                                |
| `bordersAutoScaleActionSafeMargin` (TypeScript, WebAssembly, Java, Python) · `BordersAutoScaleActionSafeMargin` (C#, Go) · `borders_auto_scale_action_safe_margin` (Rust, C++) | `number` \| `null`  |          | Action-safe Margin [range 0..45].                                                                                |
| `bordersAutoScaleMaximumScale` (TypeScript, WebAssembly, Java, Python) · `BordersAutoScaleMaximumScale` (C#, Go) · `borders_auto_scale_maximum_scale` (Rust, C++)              | `number` \| `null`  |          | Maximum Scale [range 100..1000].                                                                                 |
| `bordersFraming` (TypeScript, WebAssembly, Java, Python) · `BordersFraming` (C#, Go) · `borders_framing` (Rust, C++)                                                           | `integer` \| `null` |          | Framing (0: Stabilize Only, 1: Stabilize, Crop, 2: Stabilize, Crop, Auto-scale, 3: Stabilize, Synthesize Edges). |
| `stabilizationMethod` (TypeScript, WebAssembly, Java, Python) · `StabilizationMethod` (C#, Go) · `stabilization_method` (Rust, C++)                                            | `integer` \| `null` |          | Method (0: Position, 1: Position, Scale, Rotation, 2: Perspective, 3: Subspace Warp).                            |
| `stabilizationPreserveScale` (TypeScript, WebAssembly, Java, Python) · `StabilizationPreserveScale` (C#, Go) · `stabilization_preserve_scale` (Rust, C++)                      | `boolean` \| `null` |          | Preserve Scale.                                                                                                  |
| `stabilizationResult` (TypeScript, WebAssembly, Java, Python) · `StabilizationResult` (C#, Go) · `stabilization_result` (Rust, C++)                                            | `integer` \| `null` |          | Result (0: Smooth Motion, 1: No Motion).                                                                         |
| `stabilizationSmoothness` (TypeScript, WebAssembly, Java, Python) · `StabilizationSmoothness` (C#, Go) · `stabilization_smoothness` (Rust, C++)                                | `number` \| `null`  |          | Smoothness [range 0..1000].                                                                                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createWaveWarp {#createWaveWarp}

Create a configured `Wave Warp` Distort effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = DistortEffects.createWaveWarp(
    waveType,
    height,
    width,
    direction,
    speed,
    pinning,
    phase,
    antialiasing
);
```

```ts [WebAssembly]
const result = DistortEffects.createWaveWarp(options);
```

```csharp [C#]
var result = DistortEffects.CreateWaveWarp(waveType, height, width, direction, speed, pinning, phase, antialiasing);
```

```java [Java]
var result = DistortEffects.createWaveWarp(waveType, height, width, direction, speed, pinning, phase, antialiasing);
```

```python [Python]
result = DistortEffects.create_wave_warp(waveType, height, width, direction, speed, pinning, phase, antialiasing)
```

```go [Go]
result, _, err := client.DistortEffects.CreateWaveWarp(ctx, options.CreateWaveWarpOptions{})
```

```rust [Rust]
let result = DistortEffects::create_wave_warp(CreateWaveWarpOptions::default())?;
```

```cpp [C++]
auto result = DistortEffects::create_wave_warp(wave_type, height, width, direction, speed, pinning, phase, antialiasing);
```

:::

**Parameters** (the fields of `CreateWaveWarpOptions`)

| Name                                                                                               | Type                | Required | Description                                                                                                                                   |
| -------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `antialiasing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Antialiasing` (C#, Go)        | `integer` \| `null` |          | Antialiasing (Best Quality) (0: Low, 1: High).                                                                                                |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)              | `number` \| `null`  |          | Direction.                                                                                                                                    |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                    | `number` \| `null`  |          | Wave Height [range -1000..1000].                                                                                                              |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)                      | `number` \| `null`  |          | Phase.                                                                                                                                        |
| `pinning` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pinning` (C#, Go)                  | `integer` \| `null` |          | Pinning (0: None, 1: All Edges, 2: Center, 3: Left Edge, 4: Top Edge, 5: Right Edge, 6: Bottom Edge, 7: Horizontal Edges, 8: Vertical Edges). |
| `speed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Speed` (C#, Go)                      | `number` \| `null`  |          | Wave Speed [range -100..100].                                                                                                                 |
| `waveType` (TypeScript, WebAssembly, Java, Python) · `WaveType` (C#, Go) · `wave_type` (Rust, C++) | `integer` \| `null` |          | Wave Type (0: Sine, 1: Square, 2: Triangle, 3: Sawtooth, 4: Circle, 5: Semicircle, 6: Uncircle, 7: Noise, 8: Smooth Noise).                   |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                      | `number` \| `null`  |          | Wave Width [range 1..10000].                                                                                                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
