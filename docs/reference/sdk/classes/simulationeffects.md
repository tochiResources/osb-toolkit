---
title: SimulationEffects
outline: [2]
---

# SimulationEffects

A library class: its methods are called on the class itself.

| Method                                                | Summary                                                                                                       |
| ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| [createBallGrid](#createBallGrid)                     | Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.           |
| [createBubbles](#createBubbles)                       | Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.             |
| [createCardDance](#createCardDance)                   | Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.          |
| [createCaustics](#createCaustics)                     | Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.            |
| [createFoam](#createFoam)                             | Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.                |
| [createLiquidParticles](#createLiquidParticles)       | Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.    |
| [createParticleEmitter2D](#createParticleEmitter2D)   | Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults. |
| [createParticleEmitter3D](#createParticleEmitter3D)   | Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults. |
| [createParticlePlayground](#createParticlePlayground) | Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults. |
| [createPixelScatter](#createPixelScatter)             | Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.       |
| [createPixelShatter](#createPixelShatter)             | Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.       |
| [createRainfall](#createRainfall)                     | Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.            |
| [createShatter](#createShatter)                       | Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.             |
| [createSnowfall](#createSnowfall)                     | Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.            |
| [createStarfield](#createStarfield)                   | Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.           |
| [createSurfaceFibers](#createSurfaceFibers)           | Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.      |
| [createWaterRipples](#createWaterRipples)             | Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.       |
| [createWaveWorld](#createWaveWorld)                   | Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.          |

## createBallGrid {#createBallGrid}

Create a configured `Ball Grid` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createBallGrid(
    gridSpacing,
    ballSize,
    coloring,
    shading,
    scatter,
    scatterMotion,
    displace,
    displaceProperty,
    twistAngle,
    twistProperty,
    rotationAxis,
    rotation
);
```

```ts [WebAssembly]
const result = SimulationEffects.createBallGrid(options);
```

```csharp [C#]
var result = SimulationEffects.CreateBallGrid(gridSpacing, ballSize, coloring, shading, scatter, scatterMotion, displace, displaceProperty, twistAngle, twistProperty, rotationAxis, rotation);
```

```java [Java]
var result = SimulationEffects.createBallGrid(gridSpacing, ballSize, coloring, shading, scatter, scatterMotion, displace, displaceProperty, twistAngle, twistProperty, rotationAxis, rotation);
```

```python [Python]
result = SimulationEffects.create_ball_grid(gridSpacing, ballSize, coloring, shading, scatter, scatterMotion, displace, displaceProperty, twistAngle, twistProperty, rotationAxis, rotation)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateBallGrid(ctx, options.CreateBallGridOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_ball_grid(CreateBallGridOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_ball_grid(grid_spacing, ball_size, coloring, shading, scatter, scatter_motion, displace, displace_property, twist_angle, twist_property, rotation_axis, rotation);
```

:::

**Parameters** (the fields of `CreateBallGridOptions`)

| Name                                                                                                                       | Type                | Required | Description                                                                                                              |
| -------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------ |
| `ballSize` (TypeScript, WebAssembly, Java, Python) · `BallSize` (C#, Go) · `ball_size` (Rust, C++)                         | `number` \| `null`  |          | Ball Size [range 0..400].                                                                                                |
| `coloring` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Coloring` (C#, Go)                                        | `integer` \| `null` |          | Coloring (0: Crisp, 1: Medium, 2: Smooth).                                                                               |
| `displace` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Displace` (C#, Go)                                        | `number` \| `null`  |          | Displace [range -1000..1000].                                                                                            |
| `displaceProperty` (TypeScript, WebAssembly, Java, Python) · `DisplaceProperty` (C#, Go) · `displace_property` (Rust, C++) | `integer` \| `null` |          | Displace Property (0: Red, 1: Green, 2: Blue, 3: Brightness, 4: Saturation, 5: RGB, 6: Radius, 7: Diamond, 8: Spherize). |
| `gridSpacing` (TypeScript, WebAssembly, Java, Python) · `GridSpacing` (C#, Go) · `grid_spacing` (Rust, C++)                | `number` \| `null`  |          | Grid Spacing [range 1..200].                                                                                             |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                        | `number` \| `null`  |          | Rotation.                                                                                                                |
| `rotationAxis` (TypeScript, WebAssembly, Java, Python) · `RotationAxis` (C#, Go) · `rotation_axis` (Rust, C++)             | `integer` \| `null` |          | Rotation Axis (0: X Axis, 1: Y Axis, 2: Z Axis, 3: XY Axis, 4: XZ Axis, 5: YZ Axis, 6: XYZ Axis).                        |
| `scatter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scatter` (C#, Go)                                          | `number` \| `null`  |          | Scatter [range 0..2000].                                                                                                 |
| `scatterMotion` (TypeScript, WebAssembly, Java, Python) · `ScatterMotion` (C#, Go) · `scatter_motion` (Rust, C++)          | `number` \| `null`  |          | Scatter Motion.                                                                                                          |
| `shading` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shading` (C#, Go)                                          | `number` \| `null`  |          | Shading [range -100..100].                                                                                               |
| `twistAngle` (TypeScript, WebAssembly, Java, Python) · `TwistAngle` (C#, Go) · `twist_angle` (Rust, C++)                   | `number` \| `null`  |          | Twist Angle.                                                                                                             |
| `twistProperty` (TypeScript, WebAssembly, Java, Python) · `TwistProperty` (C#, Go) · `twist_property` (Rust, C++)          | `integer` \| `null` |          | Twist Property (0: X Axis, 1: Y Axis, 2: Radius, 3: Brightness).                                                         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBubbles {#createBubbles}

Create a configured `Bubbles` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createBubbles(
    bubbleAmount,
    bubbleSpeed,
    wobbleAmplitude,
    wobbleFrequency,
    bubbleSize,
    reflectionType,
    shadingType
);
```

```ts [WebAssembly]
const result = SimulationEffects.createBubbles(options);
```

```csharp [C#]
var result = SimulationEffects.CreateBubbles(bubbleAmount, bubbleSpeed, wobbleAmplitude, wobbleFrequency, bubbleSize, reflectionType, shadingType);
```

```java [Java]
var result = SimulationEffects.createBubbles(bubbleAmount, bubbleSpeed, wobbleAmplitude, wobbleFrequency, bubbleSize, reflectionType, shadingType);
```

```python [Python]
result = SimulationEffects.create_bubbles(bubbleAmount, bubbleSpeed, wobbleAmplitude, wobbleFrequency, bubbleSize, reflectionType, shadingType)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateBubbles(ctx, options.CreateBubblesOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_bubbles(CreateBubblesOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_bubbles(bubble_amount, bubble_speed, wobble_amplitude, wobble_frequency, bubble_size, reflection_type, shading_type);
```

:::

**Parameters** (the fields of `CreateBubblesOptions`)

| Name                                                                                                                    | Type                | Required | Description                                                                       |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------------------------- |
| `bubbleAmount` (TypeScript, WebAssembly, Java, Python) · `BubbleAmount` (C#, Go) · `bubble_amount` (Rust, C++)          | `number` \| `null`  |          | Bubble Amount [range 0..10000].                                                   |
| `bubbleSize` (TypeScript, WebAssembly, Java, Python) · `BubbleSize` (C#, Go) · `bubble_size` (Rust, C++)                | `number` \| `null`  |          | Bubble Size [range 0..20].                                                        |
| `bubbleSpeed` (TypeScript, WebAssembly, Java, Python) · `BubbleSpeed` (C#, Go) · `bubble_speed` (Rust, C++)             | `number` \| `null`  |          | Bubble Speed [range -10..10].                                                     |
| `reflectionType` (TypeScript, WebAssembly, Java, Python) · `ReflectionType` (C#, Go) · `reflection_type` (Rust, C++)    | `integer` \| `null` |          | Reflection Type (0: Liquid, 1: Metal).                                            |
| `shadingType` (TypeScript, WebAssembly, Java, Python) · `ShadingType` (C#, Go) · `shading_type` (Rust, C++)             | `integer` \| `null` |          | Shading Type (0: None, 1: Lighten, 2: Darken, 3: Fade Inwards, 4: Fade Outwards). |
| `wobbleAmplitude` (TypeScript, WebAssembly, Java, Python) · `WobbleAmplitude` (C#, Go) · `wobble_amplitude` (Rust, C++) | `number` \| `null`  |          | Wobble Amplitude [range 0..500].                                                  |
| `wobbleFrequency` (TypeScript, WebAssembly, Java, Python) · `WobbleFrequency` (C#, Go) · `wobble_frequency` (Rust, C++) | `number` \| `null`  |          | Wobble Frequency [range 0..50].                                                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCardDance {#createCardDance}

Create a configured `Card Dance` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createCardDance(
    rowsColumns,
    rows,
    columns,
    backLayer,
    gradientLayer1,
    gradientLayer2,
    rotationOrder,
    transformationOrder,
    xPositionXPosSource,
    xPositionXPosMultiplier,
    xPositionXPosOffset,
    yPositionYPosSource,
    yPositionYPosMultiplier,
    yPositionYPosOffset,
    zPositionZPosSource,
    zPositionZPosMultiplier,
    zPositionZPosOffset,
    xRotationXRotSource,
    xRotationXRotMultiplier,
    xRotationXRotOffset,
    yRotationYRotSource,
    yRotationYRotMultiplier,
    yRotationYRotOffset,
    zRotationZRotSource,
    zRotationZRotMultiplier,
    zRotationZRotOffset,
    xScaleXScaleSource,
    xScaleXScaleMultiplier,
    xScaleXScaleOffset,
    yScaleYScaleSource,
    yScaleYScaleMultiplier,
    yScaleYScaleOffset,
    cameraSystem,
    cameraPositionXRotation,
    cameraPositionYRotation,
    cameraPositionZRotation,
    cameraPositionXyPosition,
    cameraPositionCameraZ,
    cameraPositionFocalLength,
    cameraPositionTransformOrder,
    cornerPinsUpperLeftCorner,
    cornerPinsUpperRightCorner,
    cornerPinsLowerLeftCorner,
    cornerPinsLowerRightCorner,
    cornerPinsAutoFocalLength,
    cornerPinsFocalLength,
    lightingLightType,
    lightingLightIntensity,
    lightingLightColor,
    lightingLightPosition,
    lightingLightDepth,
    lightingAmbientLight,
    materialDiffuse,
    materialSpecular,
    materialHighlightSharpness
);
```

```ts [WebAssembly]
const result = SimulationEffects.createCardDance(options);
```

```csharp [C#]
var result = SimulationEffects.CreateCardDance(rowsColumns, rows, columns, backLayer, gradientLayer1, gradientLayer2, rotationOrder, transformationOrder, xPositionXPosSource, xPositionXPosMultiplier, xPositionXPosOffset, yPositionYPosSource, yPositionYPosMultiplier, yPositionYPosOffset, zPositionZPosSource, zPositionZPosMultiplier, zPositionZPosOffset, xRotationXRotSource, xRotationXRotMultiplier, xRotationXRotOffset, yRotationYRotSource, yRotationYRotMultiplier, yRotationYRotOffset, zRotationZRotSource, zRotationZRotMultiplier, zRotationZRotOffset, xScaleXScaleSource, xScaleXScaleMultiplier, xScaleXScaleOffset, yScaleYScaleSource, yScaleYScaleMultiplier, yScaleYScaleOffset, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness);
```

```java [Java]
var result = SimulationEffects.createCardDance(rowsColumns, rows, columns, backLayer, gradientLayer1, gradientLayer2, rotationOrder, transformationOrder, xPositionXPosSource, xPositionXPosMultiplier, xPositionXPosOffset, yPositionYPosSource, yPositionYPosMultiplier, yPositionYPosOffset, zPositionZPosSource, zPositionZPosMultiplier, zPositionZPosOffset, xRotationXRotSource, xRotationXRotMultiplier, xRotationXRotOffset, yRotationYRotSource, yRotationYRotMultiplier, yRotationYRotOffset, zRotationZRotSource, zRotationZRotMultiplier, zRotationZRotOffset, xScaleXScaleSource, xScaleXScaleMultiplier, xScaleXScaleOffset, yScaleYScaleSource, yScaleYScaleMultiplier, yScaleYScaleOffset, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness);
```

```python [Python]
result = SimulationEffects.create_card_dance(rowsColumns, rows, columns, backLayer, gradientLayer1, gradientLayer2, rotationOrder, transformationOrder, xPositionXPosSource, xPositionXPosMultiplier, xPositionXPosOffset, yPositionYPosSource, yPositionYPosMultiplier, yPositionYPosOffset, zPositionZPosSource, zPositionZPosMultiplier, zPositionZPosOffset, xRotationXRotSource, xRotationXRotMultiplier, xRotationXRotOffset, yRotationYRotSource, yRotationYRotMultiplier, yRotationYRotOffset, zRotationZRotSource, zRotationZRotMultiplier, zRotationZRotOffset, xScaleXScaleSource, xScaleXScaleMultiplier, xScaleXScaleOffset, yScaleYScaleSource, yScaleYScaleMultiplier, yScaleYScaleOffset, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateCardDance(ctx, options.CreateCardDanceOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_card_dance(CreateCardDanceOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_card_dance(rows_columns, rows, columns, back_layer, gradient_layer1, gradient_layer2, rotation_order, transformation_order, x_position_x_pos_source, x_position_x_pos_multiplier, x_position_x_pos_offset, y_position_y_pos_source, y_position_y_pos_multiplier, y_position_y_pos_offset, z_position_z_pos_source, z_position_z_pos_multiplier, z_position_z_pos_offset, x_rotation_x_rot_source, x_rotation_x_rot_multiplier, x_rotation_x_rot_offset, y_rotation_y_rot_source, y_rotation_y_rot_multiplier, y_rotation_y_rot_offset, z_rotation_z_rot_source, z_rotation_z_rot_multiplier, z_rotation_z_rot_offset, x_scale_x_scale_source, x_scale_x_scale_multiplier, x_scale_x_scale_offset, y_scale_y_scale_source, y_scale_y_scale_multiplier, y_scale_y_scale_offset, camera_system, camera_position_x_rotation, camera_position_y_rotation, camera_position_z_rotation, camera_position_xy_position, camera_position_camera_z, camera_position_focal_length, camera_position_transform_order, corner_pins_upper_left_corner, corner_pins_upper_right_corner, corner_pins_lower_left_corner, corner_pins_lower_right_corner, corner_pins_auto_focal_length, corner_pins_focal_length, lighting_light_type, lighting_light_intensity, lighting_light_color, lighting_light_position, lighting_light_depth, lighting_ambient_light, material_diffuse, material_specular, material_highlight_sharpness);
```

:::

**Parameters** (the fields of `CreateCardDanceOptions`)

| Name                                                                                                                                                             | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `backLayer` (TypeScript, WebAssembly, Java, Python) · `BackLayer` (C#, Go) · `back_layer` (Rust, C++)                                                            | `integer` \| `null`                                  |          | Back Layer.                                                                                                                                                                                                                                                                                                                     |
| `cameraPositionCameraZ` (TypeScript, WebAssembly, Java, Python) · `CameraPositionCameraZ` (C#, Go) · `camera_position_camera_z` (Rust, C++)                      | `number` \| `null`                                   |          | Z Position [range 0.05..10].                                                                                                                                                                                                                                                                                                    |
| `cameraPositionFocalLength` (TypeScript, WebAssembly, Java, Python) · `CameraPositionFocalLength` (C#, Go) · `camera_position_focal_length` (Rust, C++)          | `number` \| `null`                                   |          | Focal Length [range 1..500].                                                                                                                                                                                                                                                                                                    |
| `cameraPositionTransformOrder` (TypeScript, WebAssembly, Java, Python) · `CameraPositionTransformOrder` (C#, Go) · `camera_position_transform_order` (Rust, C++) | `integer` \| `null`                                  |          | Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX). |
| `cameraPositionXRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionXRotation` (C#, Go) · `camera_position_x_rotation` (Rust, C++)                | `number` \| `null`                                   |          | X Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraPositionXyPosition` (TypeScript, WebAssembly, Java, Python) · `CameraPositionXyPosition` (C#, Go) · `camera_position_xy_position` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | X, Y Position.                                                                                                                                                                                                                                                                                                                  |
| `cameraPositionYRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionYRotation` (C#, Go) · `camera_position_y_rotation` (Rust, C++)                | `number` \| `null`                                   |          | Y Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraPositionZRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionZRotation` (C#, Go) · `camera_position_z_rotation` (Rust, C++)                | `number` \| `null`                                   |          | Z Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraSystem` (TypeScript, WebAssembly, Java, Python) · `CameraSystem` (C#, Go) · `camera_system` (Rust, C++)                                                   | `integer` \| `null`                                  |          | Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).                                                                                                                                                                                                                                                             |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go)                                                                                | `number` \| `null`                                   |          | Columns [range 1..1000].                                                                                                                                                                                                                                                                                                        |
| `cornerPinsAutoFocalLength` (TypeScript, WebAssembly, Java, Python) · `CornerPinsAutoFocalLength` (C#, Go) · `corner_pins_auto_focal_length` (Rust, C++)         | `boolean` \| `null`                                  |          | Auto Focal Length.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsFocalLength` (TypeScript, WebAssembly, Java, Python) · `CornerPinsFocalLength` (C#, Go) · `corner_pins_focal_length` (Rust, C++)                      | `number` \| `null`                                   |          | Focal Length [range 1..500].                                                                                                                                                                                                                                                                                                    |
| `cornerPinsLowerLeftCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsLowerLeftCorner` (C#, Go) · `corner_pins_lower_left_corner` (Rust, C++)         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Lower Left Corner.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsLowerRightCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsLowerRightCorner` (C#, Go) · `corner_pins_lower_right_corner` (Rust, C++)      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Lower Right Corner.                                                                                                                                                                                                                                                                                                             |
| `cornerPinsUpperLeftCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsUpperLeftCorner` (C#, Go) · `corner_pins_upper_left_corner` (Rust, C++)         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Upper Left Corner.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsUpperRightCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsUpperRightCorner` (C#, Go) · `corner_pins_upper_right_corner` (Rust, C++)      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Upper Right Corner.                                                                                                                                                                                                                                                                                                             |
| `gradientLayer1` (TypeScript, WebAssembly, Java, Python) · `GradientLayer1` (C#, Go) · `gradient_layer1` (Rust, C++)                                             | `integer` \| `null`                                  |          | Gradient Layer 1.                                                                                                                                                                                                                                                                                                               |
| `gradientLayer2` (TypeScript, WebAssembly, Java, Python) · `GradientLayer2` (C#, Go) · `gradient_layer2` (Rust, C++)                                             | `integer` \| `null`                                  |          | Gradient Layer 2.                                                                                                                                                                                                                                                                                                               |
| `lightingAmbientLight` (TypeScript, WebAssembly, Java, Python) · `LightingAmbientLight` (C#, Go) · `lighting_ambient_light` (Rust, C++)                          | `number` \| `null`                                   |          | Ambient Light [range 0..2].                                                                                                                                                                                                                                                                                                     |
| `lightingLightColor` (TypeScript, WebAssembly, Java, Python) · `LightingLightColor` (C#, Go) · `lighting_light_color` (Rust, C++)                                | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                                                                                                                                                                                                                                                                    |
| `lightingLightDepth` (TypeScript, WebAssembly, Java, Python) · `LightingLightDepth` (C#, Go) · `lighting_light_depth` (Rust, C++)                                | `number` \| `null`                                   |          | Light Depth [range -10..10].                                                                                                                                                                                                                                                                                                    |
| `lightingLightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightingLightIntensity` (C#, Go) · `lighting_light_intensity` (Rust, C++)                    | `number` \| `null`                                   |          | Light Intensity [range 0..4].                                                                                                                                                                                                                                                                                                   |
| `lightingLightPosition` (TypeScript, WebAssembly, Java, Python) · `LightingLightPosition` (C#, Go) · `lighting_light_position` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                                                                                                                                                                                                                                                                                                 |
| `lightingLightType` (TypeScript, WebAssembly, Java, Python) · `LightingLightType` (C#, Go) · `lighting_light_type` (Rust, C++)                                   | `integer` \| `null`                                  |          | Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).                                                                                                                                                                                                                                                           |
| `materialDiffuse` (TypeScript, WebAssembly, Java, Python) · `MaterialDiffuse` (C#, Go) · `material_diffuse` (Rust, C++)                                          | `number` \| `null`                                   |          | Diffuse Reflection [range 0..2].                                                                                                                                                                                                                                                                                                |
| `materialHighlightSharpness` (TypeScript, WebAssembly, Java, Python) · `MaterialHighlightSharpness` (C#, Go) · `material_highlight_sharpness` (Rust, C++)        | `number` \| `null`                                   |          | Highlight Sharpness [range 1..100].                                                                                                                                                                                                                                                                                             |
| `materialSpecular` (TypeScript, WebAssembly, Java, Python) · `MaterialSpecular` (C#, Go) · `material_specular` (Rust, C++)                                       | `number` \| `null`                                   |          | Specular Reflection [range 0..2].                                                                                                                                                                                                                                                                                               |
| `rotationOrder` (TypeScript, WebAssembly, Java, Python) · `RotationOrder` (C#, Go) · `rotation_order` (Rust, C++)                                                | `integer` \| `null`                                  |          | Rotation Order (0: XYZ, 1: XZY, 2: YXZ, 3: YZX, 4: ZXY, 5: ZYX).                                                                                                                                                                                                                                                                |
| `rows` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rows` (C#, Go)                                                                                      | `number` \| `null`                                   |          | Rows [range 1..1000].                                                                                                                                                                                                                                                                                                           |
| `rowsColumns` (TypeScript, WebAssembly, Java, Python) · `RowsColumns` (C#, Go) · `rows_columns` (Rust, C++)                                                      | `integer` \| `null`                                  |          | Rows & Columns (0: Independent, 1: Columns Follows Rows).                                                                                                                                                                                                                                                                       |
| `transformationOrder` (TypeScript, WebAssembly, Java, Python) · `TransformationOrder` (C#, Go) · `transformation_order` (Rust, C++)                              | `integer` \| `null`                                  |          | Transformation Order (0: Scale, Rotate, Position, 1: Scale, Position, Rotate, 2: Rotate, Position, Scale, 3: Rotate, Scale, Position, 4: Position, Scale, Rotate, 5: Position, Rotate, Scale).                                                                                                                                  |
| `xPositionXPosMultiplier` (TypeScript, WebAssembly, Java, Python) · `XPositionXPosMultiplier` (C#, Go) · `x_position_x_pos_multiplier` (Rust, C++)               | `number` \| `null`                                   |          | Multiplier [range -100..100].                                                                                                                                                                                                                                                                                                   |
| `xPositionXPosOffset` (TypeScript, WebAssembly, Java, Python) · `XPositionXPosOffset` (C#, Go) · `x_position_x_pos_offset` (Rust, C++)                           | `number` \| `null`                                   |          | Offset [range -100..100].                                                                                                                                                                                                                                                                                                       |
| `xPositionXPosSource` (TypeScript, WebAssembly, Java, Python) · `XPositionXPosSource` (C#, Go) · `x_position_x_pos_source` (Rust, C++)                           | `integer` \| `null`                                  |          | Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).                                                                                                                                                                                    |
| `xRotationXRotMultiplier` (TypeScript, WebAssembly, Java, Python) · `XRotationXRotMultiplier` (C#, Go) · `x_rotation_x_rot_multiplier` (Rust, C++)               | `number` \| `null`                                   |          | Multiplier [range -3600..3600].                                                                                                                                                                                                                                                                                                 |
| `xRotationXRotOffset` (TypeScript, WebAssembly, Java, Python) · `XRotationXRotOffset` (C#, Go) · `x_rotation_x_rot_offset` (Rust, C++)                           | `number` \| `null`                                   |          | Offset [range -3600..3600].                                                                                                                                                                                                                                                                                                     |
| `xRotationXRotSource` (TypeScript, WebAssembly, Java, Python) · `XRotationXRotSource` (C#, Go) · `x_rotation_x_rot_source` (Rust, C++)                           | `integer` \| `null`                                  |          | Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).                                                                                                                                                                                    |
| `xScaleXScaleMultiplier` (TypeScript, WebAssembly, Java, Python) · `XScaleXScaleMultiplier` (C#, Go) · `x_scale_x_scale_multiplier` (Rust, C++)                  | `number` \| `null`                                   |          | Multiplier [range -100..100].                                                                                                                                                                                                                                                                                                   |
| `xScaleXScaleOffset` (TypeScript, WebAssembly, Java, Python) · `XScaleXScaleOffset` (C#, Go) · `x_scale_x_scale_offset` (Rust, C++)                              | `number` \| `null`                                   |          | Offset [range -100..100].                                                                                                                                                                                                                                                                                                       |
| `xScaleXScaleSource` (TypeScript, WebAssembly, Java, Python) · `XScaleXScaleSource` (C#, Go) · `x_scale_x_scale_source` (Rust, C++)                              | `integer` \| `null`                                  |          | Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).                                                                                                                                                                                    |
| `yPositionYPosMultiplier` (TypeScript, WebAssembly, Java, Python) · `YPositionYPosMultiplier` (C#, Go) · `y_position_y_pos_multiplier` (Rust, C++)               | `number` \| `null`                                   |          | Multiplier [range -100..100].                                                                                                                                                                                                                                                                                                   |
| `yPositionYPosOffset` (TypeScript, WebAssembly, Java, Python) · `YPositionYPosOffset` (C#, Go) · `y_position_y_pos_offset` (Rust, C++)                           | `number` \| `null`                                   |          | Offset [range -100..100].                                                                                                                                                                                                                                                                                                       |
| `yPositionYPosSource` (TypeScript, WebAssembly, Java, Python) · `YPositionYPosSource` (C#, Go) · `y_position_y_pos_source` (Rust, C++)                           | `integer` \| `null`                                  |          | Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).                                                                                                                                                                                    |
| `yRotationYRotMultiplier` (TypeScript, WebAssembly, Java, Python) · `YRotationYRotMultiplier` (C#, Go) · `y_rotation_y_rot_multiplier` (Rust, C++)               | `number` \| `null`                                   |          | Multiplier [range -3600..3600].                                                                                                                                                                                                                                                                                                 |
| `yRotationYRotOffset` (TypeScript, WebAssembly, Java, Python) · `YRotationYRotOffset` (C#, Go) · `y_rotation_y_rot_offset` (Rust, C++)                           | `number` \| `null`                                   |          | Offset [range -3600..3600].                                                                                                                                                                                                                                                                                                     |
| `yRotationYRotSource` (TypeScript, WebAssembly, Java, Python) · `YRotationYRotSource` (C#, Go) · `y_rotation_y_rot_source` (Rust, C++)                           | `integer` \| `null`                                  |          | Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).                                                                                                                                                                                    |
| `yScaleYScaleMultiplier` (TypeScript, WebAssembly, Java, Python) · `YScaleYScaleMultiplier` (C#, Go) · `y_scale_y_scale_multiplier` (Rust, C++)                  | `number` \| `null`                                   |          | Multiplier [range -100..100].                                                                                                                                                                                                                                                                                                   |
| `yScaleYScaleOffset` (TypeScript, WebAssembly, Java, Python) · `YScaleYScaleOffset` (C#, Go) · `y_scale_y_scale_offset` (Rust, C++)                              | `number` \| `null`                                   |          | Offset [range -100..100].                                                                                                                                                                                                                                                                                                       |
| `yScaleYScaleSource` (TypeScript, WebAssembly, Java, Python) · `YScaleYScaleSource` (C#, Go) · `y_scale_y_scale_source` (Rust, C++)                              | `integer` \| `null`                                  |          | Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).                                                                                                                                                                                    |
| `zPositionZPosMultiplier` (TypeScript, WebAssembly, Java, Python) · `ZPositionZPosMultiplier` (C#, Go) · `z_position_z_pos_multiplier` (Rust, C++)               | `number` \| `null`                                   |          | Multiplier [range -100..100].                                                                                                                                                                                                                                                                                                   |
| `zPositionZPosOffset` (TypeScript, WebAssembly, Java, Python) · `ZPositionZPosOffset` (C#, Go) · `z_position_z_pos_offset` (Rust, C++)                           | `number` \| `null`                                   |          | Offset [range -100..100].                                                                                                                                                                                                                                                                                                       |
| `zPositionZPosSource` (TypeScript, WebAssembly, Java, Python) · `ZPositionZPosSource` (C#, Go) · `z_position_z_pos_source` (Rust, C++)                           | `integer` \| `null`                                  |          | Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).                                                                                                                                                                                    |
| `zRotationZRotMultiplier` (TypeScript, WebAssembly, Java, Python) · `ZRotationZRotMultiplier` (C#, Go) · `z_rotation_z_rot_multiplier` (Rust, C++)               | `number` \| `null`                                   |          | Multiplier [range -3600..3600].                                                                                                                                                                                                                                                                                                 |
| `zRotationZRotOffset` (TypeScript, WebAssembly, Java, Python) · `ZRotationZRotOffset` (C#, Go) · `z_rotation_z_rot_offset` (Rust, C++)                           | `number` \| `null`                                   |          | Offset [range -3600..3600].                                                                                                                                                                                                                                                                                                     |
| `zRotationZRotSource` (TypeScript, WebAssembly, Java, Python) · `ZRotationZRotSource` (C#, Go) · `z_rotation_z_rot_source` (Rust, C++)                           | `integer` \| `null`                                  |          | Source (0: None, 1: Intensity 1, 2: Red 1, 3: Green 1, 4: Blue 1, 5: Alpha 1, 6: Intensity 2, 7: Red 2, 8: Green 2, 9: Blue 2, 10: Alpha 2).                                                                                                                                                                                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCaustics {#createCaustics}

Create a configured `Caustics` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createCaustics(
    bottomBottom,
    bottomScaling,
    bottomRepeatMode,
    bottomBottomSizeDiffers,
    bottomBlur,
    waterWaterSurface,
    waterWaveHeight,
    waterSmoothing,
    waterWaterDepth,
    waterRefractiveIndex,
    waterSurfaceColor,
    waterSurfaceOpacity,
    waterCausticsStrength,
    skySky,
    skyScaling,
    skyRepeatMode,
    skySkySizeDiffers,
    skyIntensity,
    skyConvergence,
    lightingLightType,
    lightingLightIntensity,
    lightingLightColor,
    lightingLightPosition,
    lightingLightHeight,
    lightingAmbientLight,
    materialDiffuse,
    materialSpecular,
    materialHighlightSharpness
);
```

```ts [WebAssembly]
const result = SimulationEffects.createCaustics(options);
```

```csharp [C#]
var result = SimulationEffects.CreateCaustics(bottomBottom, bottomScaling, bottomRepeatMode, bottomBottomSizeDiffers, bottomBlur, waterWaterSurface, waterWaveHeight, waterSmoothing, waterWaterDepth, waterRefractiveIndex, waterSurfaceColor, waterSurfaceOpacity, waterCausticsStrength, skySky, skyScaling, skyRepeatMode, skySkySizeDiffers, skyIntensity, skyConvergence, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightHeight, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness);
```

```java [Java]
var result = SimulationEffects.createCaustics(bottomBottom, bottomScaling, bottomRepeatMode, bottomBottomSizeDiffers, bottomBlur, waterWaterSurface, waterWaveHeight, waterSmoothing, waterWaterDepth, waterRefractiveIndex, waterSurfaceColor, waterSurfaceOpacity, waterCausticsStrength, skySky, skyScaling, skyRepeatMode, skySkySizeDiffers, skyIntensity, skyConvergence, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightHeight, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness);
```

```python [Python]
result = SimulationEffects.create_caustics(bottomBottom, bottomScaling, bottomRepeatMode, bottomBottomSizeDiffers, bottomBlur, waterWaterSurface, waterWaveHeight, waterSmoothing, waterWaterDepth, waterRefractiveIndex, waterSurfaceColor, waterSurfaceOpacity, waterCausticsStrength, skySky, skyScaling, skyRepeatMode, skySkySizeDiffers, skyIntensity, skyConvergence, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightHeight, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateCaustics(ctx, options.CreateCausticsOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_caustics(CreateCausticsOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_caustics(bottom_bottom, bottom_scaling, bottom_repeat_mode, bottom_bottom_size_differs, bottom_blur, water_water_surface, water_wave_height, water_smoothing, water_water_depth, water_refractive_index, water_surface_color, water_surface_opacity, water_caustics_strength, sky_sky, sky_scaling, sky_repeat_mode, sky_sky_size_differs, sky_intensity, sky_convergence, lighting_light_type, lighting_light_intensity, lighting_light_color, lighting_light_position, lighting_light_height, lighting_ambient_light, material_diffuse, material_specular, material_highlight_sharpness);
```

:::

**Parameters** (the fields of `CreateCausticsOptions`)

| Name                                                                                                                                                      | Type                                                 | Required | Description                                                           |
| --------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------- |
| `bottomBlur` (TypeScript, WebAssembly, Java, Python) · `BottomBlur` (C#, Go) · `bottom_blur` (Rust, C++)                                                  | `number` \| `null`                                   |          | Blur [range 0..100].                                                  |
| `bottomBottom` (TypeScript, WebAssembly, Java, Python) · `BottomBottom` (C#, Go) · `bottom_bottom` (Rust, C++)                                            | `integer` \| `null`                                  |          | Bottom.                                                               |
| `bottomBottomSizeDiffers` (TypeScript, WebAssembly, Java, Python) · `BottomBottomSizeDiffers` (C#, Go) · `bottom_bottom_size_differs` (Rust, C++)         | `integer` \| `null`                                  |          | If Layer Size Differs (0: Center, 1: Stretch to Fit).                 |
| `bottomRepeatMode` (TypeScript, WebAssembly, Java, Python) · `BottomRepeatMode` (C#, Go) · `bottom_repeat_mode` (Rust, C++)                               | `integer` \| `null`                                  |          | Repeat Mode (0: Once, 1: Tiled, 2: Reflected).                        |
| `bottomScaling` (TypeScript, WebAssembly, Java, Python) · `BottomScaling` (C#, Go) · `bottom_scaling` (Rust, C++)                                         | `number` \| `null`                                   |          | Scaling [range 0.01..10].                                             |
| `lightingAmbientLight` (TypeScript, WebAssembly, Java, Python) · `LightingAmbientLight` (C#, Go) · `lighting_ambient_light` (Rust, C++)                   | `number` \| `null`                                   |          | Ambient Light [range 0..2].                                           |
| `lightingLightColor` (TypeScript, WebAssembly, Java, Python) · `LightingLightColor` (C#, Go) · `lighting_light_color` (Rust, C++)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                          |
| `lightingLightHeight` (TypeScript, WebAssembly, Java, Python) · `LightingLightHeight` (C#, Go) · `lighting_light_height` (Rust, C++)                      | `number` \| `null`                                   |          | Light Height [range 0..10].                                           |
| `lightingLightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightingLightIntensity` (C#, Go) · `lighting_light_intensity` (Rust, C++)             | `number` \| `null`                                   |          | Light Intensity [range 0..4].                                         |
| `lightingLightPosition` (TypeScript, WebAssembly, Java, Python) · `LightingLightPosition` (C#, Go) · `lighting_light_position` (Rust, C++)                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                                       |
| `lightingLightType` (TypeScript, WebAssembly, Java, Python) · `LightingLightType` (C#, Go) · `lighting_light_type` (Rust, C++)                            | `integer` \| `null`                                  |          | Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light). |
| `materialDiffuse` (TypeScript, WebAssembly, Java, Python) · `MaterialDiffuse` (C#, Go) · `material_diffuse` (Rust, C++)                                   | `number` \| `null`                                   |          | Diffuse Reflection [range 0..2].                                      |
| `materialHighlightSharpness` (TypeScript, WebAssembly, Java, Python) · `MaterialHighlightSharpness` (C#, Go) · `material_highlight_sharpness` (Rust, C++) | `number` \| `null`                                   |          | Highlight Sharpness [range 1..100].                                   |
| `materialSpecular` (TypeScript, WebAssembly, Java, Python) · `MaterialSpecular` (C#, Go) · `material_specular` (Rust, C++)                                | `number` \| `null`                                   |          | Specular Reflection [range 0..2].                                     |
| `skyConvergence` (TypeScript, WebAssembly, Java, Python) · `SkyConvergence` (C#, Go) · `sky_convergence` (Rust, C++)                                      | `number` \| `null`                                   |          | Convergence [range 0..1].                                             |
| `skyIntensity` (TypeScript, WebAssembly, Java, Python) · `SkyIntensity` (C#, Go) · `sky_intensity` (Rust, C++)                                            | `number` \| `null`                                   |          | Intensity [range 0..1].                                               |
| `skyRepeatMode` (TypeScript, WebAssembly, Java, Python) · `SkyRepeatMode` (C#, Go) · `sky_repeat_mode` (Rust, C++)                                        | `integer` \| `null`                                  |          | Repeat Mode (0: Once, 1: Tiled, 2: Reflected).                        |
| `skyScaling` (TypeScript, WebAssembly, Java, Python) · `SkyScaling` (C#, Go) · `sky_scaling` (Rust, C++)                                                  | `number` \| `null`                                   |          | Scaling [range 0.01..10].                                             |
| `skySky` (TypeScript, WebAssembly, Java, Python) · `SkySky` (C#, Go) · `sky_sky` (Rust, C++)                                                              | `integer` \| `null`                                  |          | Sky.                                                                  |
| `skySkySizeDiffers` (TypeScript, WebAssembly, Java, Python) · `SkySkySizeDiffers` (C#, Go) · `sky_sky_size_differs` (Rust, C++)                           | `integer` \| `null`                                  |          | If Layer Size Differs (0: Center, 1: Stretch to Fit).                 |
| `waterCausticsStrength` (TypeScript, WebAssembly, Java, Python) · `WaterCausticsStrength` (C#, Go) · `water_caustics_strength` (Rust, C++)                | `number` \| `null`                                   |          | Caustics Strength [range 0..1].                                       |
| `waterRefractiveIndex` (TypeScript, WebAssembly, Java, Python) · `WaterRefractiveIndex` (C#, Go) · `water_refractive_index` (Rust, C++)                   | `number` \| `null`                                   |          | Refractive Index [range 1..3].                                        |
| `waterSmoothing` (TypeScript, WebAssembly, Java, Python) · `WaterSmoothing` (C#, Go) · `water_smoothing` (Rust, C++)                                      | `number` \| `null`                                   |          | Smoothing [range 0..100].                                             |
| `waterSurfaceColor` (TypeScript, WebAssembly, Java, Python) · `WaterSurfaceColor` (C#, Go) · `water_surface_color` (Rust, C++)                            | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Surface Color.                                                        |
| `waterSurfaceOpacity` (TypeScript, WebAssembly, Java, Python) · `WaterSurfaceOpacity` (C#, Go) · `water_surface_opacity` (Rust, C++)                      | `number` \| `null`                                   |          | Surface Opacity [range 0..1].                                         |
| `waterWaterDepth` (TypeScript, WebAssembly, Java, Python) · `WaterWaterDepth` (C#, Go) · `water_water_depth` (Rust, C++)                                  | `number` \| `null`                                   |          | Water Depth [range 0..1].                                             |
| `waterWaterSurface` (TypeScript, WebAssembly, Java, Python) · `WaterWaterSurface` (C#, Go) · `water_water_surface` (Rust, C++)                            | `integer` \| `null`                                  |          | Water Surface.                                                        |
| `waterWaveHeight` (TypeScript, WebAssembly, Java, Python) · `WaterWaveHeight` (C#, Go) · `water_wave_height` (Rust, C++)                                  | `number` \| `null`                                   |          | Wave Height [range -1..1].                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFoam {#createFoam}

Create a configured `Foam` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createFoam(
    view,
    producerProducerPoint,
    producerProducerXSize,
    producerProducerYSize,
    producerProducerOrientation,
    producerZoomProducerPoint,
    producerProductionRate,
    bubblesSize,
    bubblesSizeVariance,
    bubblesLifespan,
    bubblesGrowthSpeed,
    bubblesStrength,
    physicsInitialSpeed,
    physicsInitialDirection,
    physicsWindSpeed,
    physicsWindDirection,
    physicsTurbulence,
    physicsWobbleAmount,
    physicsRepulsion,
    physicsPopVelocity,
    physicsViscosity,
    physicsStickiness,
    zoom,
    universeSize,
    renderingBlendMode,
    renderingBubbleTexture,
    renderingBubbleTextureLayer,
    renderingBubbleOrientation,
    renderingEnvironmentMap,
    renderingReflectionStrength,
    renderingReflectionConvergence,
    flowMapFlowMap,
    flowMapFlowMapSteepness,
    flowMapFlowMapFits,
    flowMapSimulationQuality,
    randomSeed
);
```

```ts [WebAssembly]
const result = SimulationEffects.createFoam(options);
```

```csharp [C#]
var result = SimulationEffects.CreateFoam(view, producerProducerPoint, producerProducerXSize, producerProducerYSize, producerProducerOrientation, producerZoomProducerPoint, producerProductionRate, bubblesSize, bubblesSizeVariance, bubblesLifespan, bubblesGrowthSpeed, bubblesStrength, physicsInitialSpeed, physicsInitialDirection, physicsWindSpeed, physicsWindDirection, physicsTurbulence, physicsWobbleAmount, physicsRepulsion, physicsPopVelocity, physicsViscosity, physicsStickiness, zoom, universeSize, renderingBlendMode, renderingBubbleTexture, renderingBubbleTextureLayer, renderingBubbleOrientation, renderingEnvironmentMap, renderingReflectionStrength, renderingReflectionConvergence, flowMapFlowMap, flowMapFlowMapSteepness, flowMapFlowMapFits, flowMapSimulationQuality, randomSeed);
```

```java [Java]
var result = SimulationEffects.createFoam(view, producerProducerPoint, producerProducerXSize, producerProducerYSize, producerProducerOrientation, producerZoomProducerPoint, producerProductionRate, bubblesSize, bubblesSizeVariance, bubblesLifespan, bubblesGrowthSpeed, bubblesStrength, physicsInitialSpeed, physicsInitialDirection, physicsWindSpeed, physicsWindDirection, physicsTurbulence, physicsWobbleAmount, physicsRepulsion, physicsPopVelocity, physicsViscosity, physicsStickiness, zoom, universeSize, renderingBlendMode, renderingBubbleTexture, renderingBubbleTextureLayer, renderingBubbleOrientation, renderingEnvironmentMap, renderingReflectionStrength, renderingReflectionConvergence, flowMapFlowMap, flowMapFlowMapSteepness, flowMapFlowMapFits, flowMapSimulationQuality, randomSeed);
```

```python [Python]
result = SimulationEffects.create_foam(view, producerProducerPoint, producerProducerXSize, producerProducerYSize, producerProducerOrientation, producerZoomProducerPoint, producerProductionRate, bubblesSize, bubblesSizeVariance, bubblesLifespan, bubblesGrowthSpeed, bubblesStrength, physicsInitialSpeed, physicsInitialDirection, physicsWindSpeed, physicsWindDirection, physicsTurbulence, physicsWobbleAmount, physicsRepulsion, physicsPopVelocity, physicsViscosity, physicsStickiness, zoom, universeSize, renderingBlendMode, renderingBubbleTexture, renderingBubbleTextureLayer, renderingBubbleOrientation, renderingEnvironmentMap, renderingReflectionStrength, renderingReflectionConvergence, flowMapFlowMap, flowMapFlowMapSteepness, flowMapFlowMapFits, flowMapSimulationQuality, randomSeed)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateFoam(ctx, options.CreateFoamOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_foam(CreateFoamOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_foam(view, producer_producer_point, producer_producer_x_size, producer_producer_y_size, producer_producer_orientation, producer_zoom_producer_point, producer_production_rate, bubbles_size, bubbles_size_variance, bubbles_lifespan, bubbles_growth_speed, bubbles_strength, physics_initial_speed, physics_initial_direction, physics_wind_speed, physics_wind_direction, physics_turbulence, physics_wobble_amount, physics_repulsion, physics_pop_velocity, physics_viscosity, physics_stickiness, zoom, universe_size, rendering_blend_mode, rendering_bubble_texture, rendering_bubble_texture_layer, rendering_bubble_orientation, rendering_environment_map, rendering_reflection_strength, rendering_reflection_convergence, flow_map_flow_map, flow_map_flow_map_steepness, flow_map_flow_map_fits, flow_map_simulation_quality, random_seed);
```

:::

**Parameters** (the fields of `CreateFoamOptions`)

| Name                                                                                                                                                                  | Type                                                 | Required | Description                                                                                         |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------- |
| `bubblesGrowthSpeed` (TypeScript, WebAssembly, Java, Python) · `BubblesGrowthSpeed` (C#, Go) · `bubbles_growth_speed` (Rust, C++)                                     | `number` \| `null`                                   |          | Bubble Growth Speed [range 0.0001..10].                                                             |
| `bubblesLifespan` (TypeScript, WebAssembly, Java, Python) · `BubblesLifespan` (C#, Go) · `bubbles_lifespan` (Rust, C++)                                               | `number` \| `null`                                   |          | Lifespan [range 1..30000].                                                                          |
| `bubblesSize` (TypeScript, WebAssembly, Java, Python) · `BubblesSize` (C#, Go) · `bubbles_size` (Rust, C++)                                                           | `number` \| `null`                                   |          | Size [range 0..10].                                                                                 |
| `bubblesSizeVariance` (TypeScript, WebAssembly, Java, Python) · `BubblesSizeVariance` (C#, Go) · `bubbles_size_variance` (Rust, C++)                                  | `number` \| `null`                                   |          | Size Variance [range 0..1].                                                                         |
| `bubblesStrength` (TypeScript, WebAssembly, Java, Python) · `BubblesStrength` (C#, Go) · `bubbles_strength` (Rust, C++)                                               | `number` \| `null`                                   |          | Strength [range 0..100].                                                                            |
| `flowMapFlowMap` (TypeScript, WebAssembly, Java, Python) · `FlowMapFlowMap` (C#, Go) · `flow_map_flow_map` (Rust, C++)                                                | `integer` \| `null`                                  |          | Flow Map.                                                                                           |
| `flowMapFlowMapFits` (TypeScript, WebAssembly, Java, Python) · `FlowMapFlowMapFits` (C#, Go) · `flow_map_flow_map_fits` (Rust, C++)                                   | `integer` \| `null`                                  |          | Flow Map Fits (0: Background, 1: Universe).                                                         |
| `flowMapFlowMapSteepness` (TypeScript, WebAssembly, Java, Python) · `FlowMapFlowMapSteepness` (C#, Go) · `flow_map_flow_map_steepness` (Rust, C++)                    | `number` \| `null`                                   |          | Flow Map Steepness [range -100..100].                                                               |
| `flowMapSimulationQuality` (TypeScript, WebAssembly, Java, Python) · `FlowMapSimulationQuality` (C#, Go) · `flow_map_simulation_quality` (Rust, C++)                  | `integer` \| `null`                                  |          | Simulation Quality (0: Normal, 1: High, 2: Intense).                                                |
| `physicsInitialDirection` (TypeScript, WebAssembly, Java, Python) · `PhysicsInitialDirection` (C#, Go) · `physics_initial_direction` (Rust, C++)                      | `number` \| `null`                                   |          | Initial Direction.                                                                                  |
| `physicsInitialSpeed` (TypeScript, WebAssembly, Java, Python) · `PhysicsInitialSpeed` (C#, Go) · `physics_initial_speed` (Rust, C++)                                  | `number` \| `null`                                   |          | Initial Speed [range -100..100].                                                                    |
| `physicsPopVelocity` (TypeScript, WebAssembly, Java, Python) · `PhysicsPopVelocity` (C#, Go) · `physics_pop_velocity` (Rust, C++)                                     | `number` \| `null`                                   |          | Pop Velocity [range -100..100].                                                                     |
| `physicsRepulsion` (TypeScript, WebAssembly, Java, Python) · `PhysicsRepulsion` (C#, Go) · `physics_repulsion` (Rust, C++)                                            | `number` \| `null`                                   |          | Repulsion [range 0..10].                                                                            |
| `physicsStickiness` (TypeScript, WebAssembly, Java, Python) · `PhysicsStickiness` (C#, Go) · `physics_stickiness` (Rust, C++)                                         | `number` \| `null`                                   |          | Stickiness [range 0..1].                                                                            |
| `physicsTurbulence` (TypeScript, WebAssembly, Java, Python) · `PhysicsTurbulence` (C#, Go) · `physics_turbulence` (Rust, C++)                                         | `number` \| `null`                                   |          | Turbulence [range 0..10].                                                                           |
| `physicsViscosity` (TypeScript, WebAssembly, Java, Python) · `PhysicsViscosity` (C#, Go) · `physics_viscosity` (Rust, C++)                                            | `number` \| `null`                                   |          | Viscosity [range 0..1].                                                                             |
| `physicsWindDirection` (TypeScript, WebAssembly, Java, Python) · `PhysicsWindDirection` (C#, Go) · `physics_wind_direction` (Rust, C++)                               | `number` \| `null`                                   |          | Wind Direction.                                                                                     |
| `physicsWindSpeed` (TypeScript, WebAssembly, Java, Python) · `PhysicsWindSpeed` (C#, Go) · `physics_wind_speed` (Rust, C++)                                           | `number` \| `null`                                   |          | Wind Speed [range -100..100].                                                                       |
| `physicsWobbleAmount` (TypeScript, WebAssembly, Java, Python) · `PhysicsWobbleAmount` (C#, Go) · `physics_wobble_amount` (Rust, C++)                                  | `number` \| `null`                                   |          | Wobble Amount [range 0..10].                                                                        |
| `producerProducerOrientation` (TypeScript, WebAssembly, Java, Python) · `ProducerProducerOrientation` (C#, Go) · `producer_producer_orientation` (Rust, C++)          | `number` \| `null`                                   |          | Producer Orientation.                                                                               |
| `producerProducerPoint` (TypeScript, WebAssembly, Java, Python) · `ProducerProducerPoint` (C#, Go) · `producer_producer_point` (Rust, C++)                            | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Producer Point.                                                                                     |
| `producerProducerXSize` (TypeScript, WebAssembly, Java, Python) · `ProducerProducerXSize` (C#, Go) · `producer_producer_x_size` (Rust, C++)                           | `number` \| `null`                                   |          | Producer X Size [range 0..2].                                                                       |
| `producerProducerYSize` (TypeScript, WebAssembly, Java, Python) · `ProducerProducerYSize` (C#, Go) · `producer_producer_y_size` (Rust, C++)                           | `number` \| `null`                                   |          | Producer Y Size [range 0..2].                                                                       |
| `producerProductionRate` (TypeScript, WebAssembly, Java, Python) · `ProducerProductionRate` (C#, Go) · `producer_production_rate` (Rust, C++)                         | `number` \| `null`                                   |          | Production Rate [range 0..50].                                                                      |
| `producerZoomProducerPoint` (TypeScript, WebAssembly, Java, Python) · `ProducerZoomProducerPoint` (C#, Go) · `producer_zoom_producer_point` (Rust, C++)               | `boolean` \| `null`                                  |          | Zoom Producer Point.                                                                                |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                                              | `number` \| `null`                                   |          | Random Seed [range 0..10000].                                                                       |
| `renderingBlendMode` (TypeScript, WebAssembly, Java, Python) · `RenderingBlendMode` (C#, Go) · `rendering_blend_mode` (Rust, C++)                                     | `integer` \| `null`                                  |          | Blend Mode (0: Transparent, 1: Solid Old on Top, 2: Solid New on Top).                              |
| `renderingBubbleOrientation` (TypeScript, WebAssembly, Java, Python) · `RenderingBubbleOrientation` (C#, Go) · `rendering_bubble_orientation` (Rust, C++)             | `integer` \| `null`                                  |          | Bubble Orientation (0: Fixed, 1: Physical Orientation, 2: Bubble Velocity).                         |
| `renderingBubbleTexture` (TypeScript, WebAssembly, Java, Python) · `RenderingBubbleTexture` (C#, Go) · `rendering_bubble_texture` (Rust, C++)                         | `integer` \| `null`                                  |          | Bubble Texture (0: Default Bubble, 1: Spit, 2: Bubblegum, 3: Dishwater, 4: Milky, 5: User Defined). |
| `renderingBubbleTextureLayer` (TypeScript, WebAssembly, Java, Python) · `RenderingBubbleTextureLayer` (C#, Go) · `rendering_bubble_texture_layer` (Rust, C++)         | `integer` \| `null`                                  |          | Bubble Texture Layer.                                                                               |
| `renderingEnvironmentMap` (TypeScript, WebAssembly, Java, Python) · `RenderingEnvironmentMap` (C#, Go) · `rendering_environment_map` (Rust, C++)                      | `integer` \| `null`                                  |          | Environment Map.                                                                                    |
| `renderingReflectionConvergence` (TypeScript, WebAssembly, Java, Python) · `RenderingReflectionConvergence` (C#, Go) · `rendering_reflection_convergence` (Rust, C++) | `number` \| `null`                                   |          | Reflection Convergence [range 0..1].                                                                |
| `renderingReflectionStrength` (TypeScript, WebAssembly, Java, Python) · `RenderingReflectionStrength` (C#, Go) · `rendering_reflection_strength` (Rust, C++)          | `number` \| `null`                                   |          | Reflection Strength [range 0..1].                                                                   |
| `universeSize` (TypeScript, WebAssembly, Java, Python) · `UniverseSize` (C#, Go) · `universe_size` (Rust, C++)                                                        | `number` \| `null`                                   |          | Universe Size [range 0.01..10].                                                                     |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                                                           | `integer` \| `null`                                  |          | View (0: Draft, 1: Draft + Flow Map, 2: Rendered).                                                  |
| `zoom` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Zoom` (C#, Go)                                                                                           | `number` \| `null`                                   |          | Zoom [range 0.01..50].                                                                              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLiquidParticles {#createLiquidParticles}

Create a configured `Liquid Particles` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createLiquidParticles(
    radiusX,
    radiusY,
    producer,
    direction,
    velocity,
    birthRate,
    longevity,
    gravity,
    resistance,
    extra,
    animation,
    blobInfluence,
    influenceMap,
    blobBirthSize,
    blobDeathSize,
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
    shadingMetal,
    shadingMaterialOpacity
);
```

```ts [WebAssembly]
const result = SimulationEffects.createLiquidParticles(options);
```

```csharp [C#]
var result = SimulationEffects.CreateLiquidParticles(radiusX, radiusY, producer, direction, velocity, birthRate, longevity, gravity, resistance, extra, animation, blobInfluence, influenceMap, blobBirthSize, blobDeathSize, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal, shadingMaterialOpacity);
```

```java [Java]
var result = SimulationEffects.createLiquidParticles(radiusX, radiusY, producer, direction, velocity, birthRate, longevity, gravity, resistance, extra, animation, blobInfluence, influenceMap, blobBirthSize, blobDeathSize, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal, shadingMaterialOpacity);
```

```python [Python]
result = SimulationEffects.create_liquid_particles(radiusX, radiusY, producer, direction, velocity, birthRate, longevity, gravity, resistance, extra, animation, blobInfluence, influenceMap, blobBirthSize, blobDeathSize, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal, shadingMaterialOpacity)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateLiquidParticles(ctx, options.CreateLiquidParticlesOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_liquid_particles(CreateLiquidParticlesOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_liquid_particles(radius_x, radius_y, producer, direction, velocity, birth_rate, longevity, gravity, resistance, extra, animation, blob_influence, influence_map, blob_birth_size, blob_death_size, light_using, light_light_intensity, light_light_color, light_light_type, light_light_height, light_light_position, light_light_direction, shading_ambient, shading_diffuse, shading_specular, shading_roughness, shading_metal, shading_material_opacity);
```

:::

**Parameters** (the fields of `CreateLiquidParticlesOptions`)

| Name                                                                                                                                          | Type                                                 | Required | Description                                                                                                                                              |
| --------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `animation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Animation` (C#, Go)                                                         | `integer` \| `null`                                  |          | Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni). |
| `birthRate` (TypeScript, WebAssembly, Java, Python) · `BirthRate` (C#, Go) · `birth_rate` (Rust, C++)                                         | `number` \| `null`                                   |          | Birth Rate [range 0..20].                                                                                                                                |
| `blobBirthSize` (TypeScript, WebAssembly, Java, Python) · `BlobBirthSize` (C#, Go) · `blob_birth_size` (Rust, C++)                            | `number` \| `null`                                   |          | Blob Birth Size [range 0..10].                                                                                                                           |
| `blobDeathSize` (TypeScript, WebAssembly, Java, Python) · `BlobDeathSize` (C#, Go) · `blob_death_size` (Rust, C++)                            | `number` \| `null`                                   |          | Blob Death Size [range 0..10].                                                                                                                           |
| `blobInfluence` (TypeScript, WebAssembly, Java, Python) · `BlobInfluence` (C#, Go) · `blob_influence` (Rust, C++)                             | `number` \| `null`                                   |          | Blob Influence [range 0..400].                                                                                                                           |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                                                         | `number` \| `null`                                   |          | Direction.                                                                                                                                               |
| `extra` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Extra` (C#, Go)                                                                 | `number` \| `null`                                   |          | Extra [range 0..10].                                                                                                                                     |
| `gravity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gravity` (C#, Go)                                                             | `number` \| `null`                                   |          | Gravity [range -20..20].                                                                                                                                 |
| `influenceMap` (TypeScript, WebAssembly, Java, Python) · `InfluenceMap` (C#, Go) · `influence_map` (Rust, C++)                                | `integer` \| `null`                                  |          | Influence Map (0: Constant Blobs, 1: Blob In, 2: Blob Out, 3: Blob In & Out).                                                                            |
| `lightLightColor` (TypeScript, WebAssembly, Java, Python) · `LightLightColor` (C#, Go) · `light_light_color` (Rust, C++)                      | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                                                                                             |
| `lightLightDirection` (TypeScript, WebAssembly, Java, Python) · `LightLightDirection` (C#, Go) · `light_light_direction` (Rust, C++)          | `number` \| `null`                                   |          | Light Direction.                                                                                                                                         |
| `lightLightHeight` (TypeScript, WebAssembly, Java, Python) · `LightLightHeight` (C#, Go) · `light_light_height` (Rust, C++)                   | `number` \| `null`                                   |          | Light Height [range -100..100].                                                                                                                          |
| `lightLightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightLightIntensity` (C#, Go) · `light_light_intensity` (Rust, C++)          | `number` \| `null`                                   |          | Light Intensity [range 0..400].                                                                                                                          |
| `lightLightPosition` (TypeScript, WebAssembly, Java, Python) · `LightLightPosition` (C#, Go) · `light_light_position` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                                                                                                                          |
| `lightLightType` (TypeScript, WebAssembly, Java, Python) · `LightLightType` (C#, Go) · `light_light_type` (Rust, C++)                         | `integer` \| `null`                                  |          | Light Type (0: Distant Light, 1: Point Light).                                                                                                           |
| `lightUsing` (TypeScript, WebAssembly, Java, Python) · `LightUsing` (C#, Go) · `light_using` (Rust, C++)                                      | `integer` \| `null`                                  |          | Using (0: Effect Light, 1: Comp Lights).                                                                                                                 |
| `longevity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Longevity` (C#, Go)                                                         | `number` \| `null`                                   |          | Longevity (sec) [range 0..100].                                                                                                                          |
| `producer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Producer` (C#, Go)                                                           | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Producer.                                                                                                                                                |
| `radiusX` (TypeScript, WebAssembly, Java, Python) · `RadiusX` (C#, Go) · `radius_x` (Rust, C++)                                               | `number` \| `null`                                   |          | Radius X [range 0..2000].                                                                                                                                |
| `radiusY` (TypeScript, WebAssembly, Java, Python) · `RadiusY` (C#, Go) · `radius_y` (Rust, C++)                                               | `number` \| `null`                                   |          | Radius Y [range 0..2000].                                                                                                                                |
| `resistance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Resistance` (C#, Go)                                                       | `number` \| `null`                                   |          | Resistance [range 0..20].                                                                                                                                |
| `shadingAmbient` (TypeScript, WebAssembly, Java, Python) · `ShadingAmbient` (C#, Go) · `shading_ambient` (Rust, C++)                          | `number` \| `null`                                   |          | Ambient [range -200..200].                                                                                                                               |
| `shadingDiffuse` (TypeScript, WebAssembly, Java, Python) · `ShadingDiffuse` (C#, Go) · `shading_diffuse` (Rust, C++)                          | `number` \| `null`                                   |          | Diffuse [range 0..200].                                                                                                                                  |
| `shadingMaterialOpacity` (TypeScript, WebAssembly, Java, Python) · `ShadingMaterialOpacity` (C#, Go) · `shading_material_opacity` (Rust, C++) | `number` \| `null`                                   |          | Material Opacity [range 0..100].                                                                                                                         |
| `shadingMetal` (TypeScript, WebAssembly, Java, Python) · `ShadingMetal` (C#, Go) · `shading_metal` (Rust, C++)                                | `number` \| `null`                                   |          | Metal [range 0..100].                                                                                                                                    |
| `shadingRoughness` (TypeScript, WebAssembly, Java, Python) · `ShadingRoughness` (C#, Go) · `shading_roughness` (Rust, C++)                    | `number` \| `null`                                   |          | Roughness [range 0.001..1].                                                                                                                              |
| `shadingSpecular` (TypeScript, WebAssembly, Java, Python) · `ShadingSpecular` (C#, Go) · `shading_specular` (Rust, C++)                       | `number` \| `null`                                   |          | Specular [range 0..200].                                                                                                                                 |
| `velocity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Velocity` (C#, Go)                                                           | `number` \| `null`                                   |          | Velocity [range -20..20].                                                                                                                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createParticleEmitter2D {#createParticleEmitter2D}

Create a configured `Particle Emitter 2D` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createParticleEmitter2D(
    birthRate,
    longevity,
    producerPosition,
    producerRadiusX,
    producerRadiusY,
    physicsAnimation,
    physicsVelocity,
    physicsInheritVelocity,
    physicsGravity,
    physicsResistance,
    physicsDirection,
    physicsExtra,
    particleParticleType,
    particleBirthSize,
    particleDeathSize,
    particleSizeVariation,
    particleOpacityMap,
    particleMaxOpacity,
    particleSourceAlphaInheritance,
    particleColorMap,
    particleBirthColor,
    particleDeathColor,
    particleTransferMode,
    randomSeed
);
```

```ts [WebAssembly]
const result = SimulationEffects.createParticleEmitter2D(options);
```

```csharp [C#]
var result = SimulationEffects.CreateParticleEmitter2D(birthRate, longevity, producerPosition, producerRadiusX, producerRadiusY, physicsAnimation, physicsVelocity, physicsInheritVelocity, physicsGravity, physicsResistance, physicsDirection, physicsExtra, particleParticleType, particleBirthSize, particleDeathSize, particleSizeVariation, particleOpacityMap, particleMaxOpacity, particleSourceAlphaInheritance, particleColorMap, particleBirthColor, particleDeathColor, particleTransferMode, randomSeed);
```

```java [Java]
var result = SimulationEffects.createParticleEmitter2D(birthRate, longevity, producerPosition, producerRadiusX, producerRadiusY, physicsAnimation, physicsVelocity, physicsInheritVelocity, physicsGravity, physicsResistance, physicsDirection, physicsExtra, particleParticleType, particleBirthSize, particleDeathSize, particleSizeVariation, particleOpacityMap, particleMaxOpacity, particleSourceAlphaInheritance, particleColorMap, particleBirthColor, particleDeathColor, particleTransferMode, randomSeed);
```

```python [Python]
result = SimulationEffects.create_particle_emitter2_d(birthRate, longevity, producerPosition, producerRadiusX, producerRadiusY, physicsAnimation, physicsVelocity, physicsInheritVelocity, physicsGravity, physicsResistance, physicsDirection, physicsExtra, particleParticleType, particleBirthSize, particleDeathSize, particleSizeVariation, particleOpacityMap, particleMaxOpacity, particleSourceAlphaInheritance, particleColorMap, particleBirthColor, particleDeathColor, particleTransferMode, randomSeed)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateParticleEmitter2D(ctx, options.CreateParticleEmitter2DOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_particle_emitter2_d(CreateParticleEmitter2DOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_particle_emitter2_d(birth_rate, longevity, producer_position, producer_radius_x, producer_radius_y, physics_animation, physics_velocity, physics_inherit_velocity, physics_gravity, physics_resistance, physics_direction, physics_extra, particle_particle_type, particle_birth_size, particle_death_size, particle_size_variation, particle_opacity_map, particle_max_opacity, particle_source_alpha_inheritance, particle_color_map, particle_birth_color, particle_death_color, particle_transfer_mode, random_seed);
```

:::

**Parameters** (the fields of `CreateParticleEmitter2DOptions`)

| Name                                                                                                                                                                   | Type                                                 | Required | Description                                                                                                                                              |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `birthRate` (TypeScript, WebAssembly, Java, Python) · `BirthRate` (C#, Go) · `birth_rate` (Rust, C++)                                                                  | `number` \| `null`                                   |          | Birth Rate [range 0..100].                                                                                                                               |
| `longevity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Longevity` (C#, Go)                                                                                  | `number` \| `null`                                   |          | Longevity (sec) [range 0..100].                                                                                                                          |
| `particleBirthColor` (TypeScript, WebAssembly, Java, Python) · `ParticleBirthColor` (C#, Go) · `particle_birth_color` (Rust, C++)                                      | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Birth Color.                                                                                                                                             |
| `particleBirthSize` (TypeScript, WebAssembly, Java, Python) · `ParticleBirthSize` (C#, Go) · `particle_birth_size` (Rust, C++)                                         | `number` \| `null`                                   |          | Birth Size [range 0..20].                                                                                                                                |
| `particleColorMap` (TypeScript, WebAssembly, Java, Python) · `ParticleColorMap` (C#, Go) · `particle_color_map` (Rust, C++)                                            | `integer` \| `null`                                  |          | Color Map (0: Birth to Death, 1: Origin to Death, 2: Origin Constant).                                                                                   |
| `particleDeathColor` (TypeScript, WebAssembly, Java, Python) · `ParticleDeathColor` (C#, Go) · `particle_death_color` (Rust, C++)                                      | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Death Color.                                                                                                                                             |
| `particleDeathSize` (TypeScript, WebAssembly, Java, Python) · `ParticleDeathSize` (C#, Go) · `particle_death_size` (Rust, C++)                                         | `number` \| `null`                                   |          | Death Size [range 0..20].                                                                                                                                |
| `particleMaxOpacity` (TypeScript, WebAssembly, Java, Python) · `ParticleMaxOpacity` (C#, Go) · `particle_max_opacity` (Rust, C++)                                      | `number` \| `null`                                   |          | Max Opacity [range 0..100].                                                                                                                              |
| `particleOpacityMap` (TypeScript, WebAssembly, Java, Python) · `ParticleOpacityMap` (C#, Go) · `particle_opacity_map` (Rust, C++)                                      | `integer` \| `null`                                  |          | Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).                                                                                  |
| `particleParticleType` (TypeScript, WebAssembly, Java, Python) · `ParticleParticleType` (C#, Go) · `particle_particle_type` (Rust, C++)                                | `integer` \| `null`                                  |          | Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).          |
| `particleSizeVariation` (TypeScript, WebAssembly, Java, Python) · `ParticleSizeVariation` (C#, Go) · `particle_size_variation` (Rust, C++)                             | `number` \| `null`                                   |          | Size Variation [range 0..100].                                                                                                                           |
| `particleSourceAlphaInheritance` (TypeScript, WebAssembly, Java, Python) · `ParticleSourceAlphaInheritance` (C#, Go) · `particle_source_alpha_inheritance` (Rust, C++) | `boolean` \| `null`                                  |          | Source Alpha Inheritance.                                                                                                                                |
| `particleTransferMode` (TypeScript, WebAssembly, Java, Python) · `ParticleTransferMode` (C#, Go) · `particle_transfer_mode` (Rust, C++)                                | `integer` \| `null`                                  |          | Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).                                                                                         |
| `physicsAnimation` (TypeScript, WebAssembly, Java, Python) · `PhysicsAnimation` (C#, Go) · `physics_animation` (Rust, C++)                                             | `integer` \| `null`                                  |          | Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni). |
| `physicsDirection` (TypeScript, WebAssembly, Java, Python) · `PhysicsDirection` (C#, Go) · `physics_direction` (Rust, C++)                                             | `number` \| `null`                                   |          | Direction.                                                                                                                                               |
| `physicsExtra` (TypeScript, WebAssembly, Java, Python) · `PhysicsExtra` (C#, Go) · `physics_extra` (Rust, C++)                                                         | `number` \| `null`                                   |          | Extra [range 0..10].                                                                                                                                     |
| `physicsGravity` (TypeScript, WebAssembly, Java, Python) · `PhysicsGravity` (C#, Go) · `physics_gravity` (Rust, C++)                                                   | `number` \| `null`                                   |          | Gravity [range -20..20].                                                                                                                                 |
| `physicsInheritVelocity` (TypeScript, WebAssembly, Java, Python) · `PhysicsInheritVelocity` (C#, Go) · `physics_inherit_velocity` (Rust, C++)                          | `number` \| `null`                                   |          | Inherit Velocity % [range -100..100].                                                                                                                    |
| `physicsResistance` (TypeScript, WebAssembly, Java, Python) · `PhysicsResistance` (C#, Go) · `physics_resistance` (Rust, C++)                                          | `number` \| `null`                                   |          | Resistance [range 0..20].                                                                                                                                |
| `physicsVelocity` (TypeScript, WebAssembly, Java, Python) · `PhysicsVelocity` (C#, Go) · `physics_velocity` (Rust, C++)                                                | `number` \| `null`                                   |          | Velocity [range -20..20].                                                                                                                                |
| `producerPosition` (TypeScript, WebAssembly, Java, Python) · `ProducerPosition` (C#, Go) · `producer_position` (Rust, C++)                                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                                                                                                                |
| `producerRadiusX` (TypeScript, WebAssembly, Java, Python) · `ProducerRadiusX` (C#, Go) · `producer_radius_x` (Rust, C++)                                               | `number` \| `null`                                   |          | Radius X [range 0..2000].                                                                                                                                |
| `producerRadiusY` (TypeScript, WebAssembly, Java, Python) · `ProducerRadiusY` (C#, Go) · `producer_radius_y` (Rust, C++)                                               | `number` \| `null`                                   |          | Radius Y [range 0..2000].                                                                                                                                |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                                               | `number` \| `null`                                   |          | Random Seed [range 0..10000].                                                                                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createParticleEmitter3D {#createParticleEmitter3D}

Create a configured `Particle Emitter 3D` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createParticleEmitter3D(
    birthRate,
    longevity,
    producerProducerX,
    producerProducerY,
    producerProducerZ,
    producerRadiusX,
    producerRadiusY,
    producerRadiusZ,
    physicsAnimation,
    physicsVelocity,
    physicsInheritVelocity,
    physicsGravity,
    physicsResistance,
    physicsExtra,
    physicsExtraAngle,
    physicsFloorFloorPosition,
    physicsFloorParticleVisibility,
    physicsFloorRenderAnimation,
    physicsFloorFloorAction,
    physicsFloorBounciness,
    physicsFloorRandomBounciness,
    physicsFloorBounceSpread,
    physicsDirectionAxisAxisX,
    physicsDirectionAxisAxisY,
    physicsDirectionAxisAxisZ,
    physicsGravityVectorGravityX,
    physicsGravityVectorGravityY,
    physicsGravityVectorGravityZ,
    particleParticleType,
    particleTextureTextureLayer,
    particleTextureScatter,
    particleTextureTextureTime,
    particleTextureAlignToDirection,
    particleRotationSpeed,
    particleRotationInitial,
    particleRotationInitialVariation,
    particleRotationSpeedVariation,
    particleRotationAxis,
    particleBirthSize,
    particleDeathSize,
    particleSizeVariation,
    particleMaxOpacity,
    particleOpacityMap,
    particleColorMap,
    particleBirthColor,
    particleDeathColor,
    particleCustomColorMapColorAtBirth,
    particleCustomColorMapColorAt25,
    particleCustomColorMapColorAt50,
    particleCustomColorMapColorAt75,
    particleCustomColorMapColorAtDeath,
    particleVolumeShade,
    particleTransferMode,
    extrasEffectCameraDistance,
    extrasEffectCameraRotationX,
    extrasEffectCameraRotationY,
    extrasEffectCameraRotationZ,
    extrasEffectCameraFov,
    extrasDepthCueType,
    extrasDepthCueDistance,
    extrasDepthCueFogColor,
    extrasLightDirectionLightX,
    extrasLightDirectionLightY,
    extrasLightDirectionLightZ,
    extrasHoldParticleRelease,
    extrasCompositeWithOriginal,
    extrasRandomSeed
);
```

```ts [WebAssembly]
const result = SimulationEffects.createParticleEmitter3D(options);
```

```csharp [C#]
var result = SimulationEffects.CreateParticleEmitter3D(birthRate, longevity, producerProducerX, producerProducerY, producerProducerZ, producerRadiusX, producerRadiusY, producerRadiusZ, physicsAnimation, physicsVelocity, physicsInheritVelocity, physicsGravity, physicsResistance, physicsExtra, physicsExtraAngle, physicsFloorFloorPosition, physicsFloorParticleVisibility, physicsFloorRenderAnimation, physicsFloorFloorAction, physicsFloorBounciness, physicsFloorRandomBounciness, physicsFloorBounceSpread, physicsDirectionAxisAxisX, physicsDirectionAxisAxisY, physicsDirectionAxisAxisZ, physicsGravityVectorGravityX, physicsGravityVectorGravityY, physicsGravityVectorGravityZ, particleParticleType, particleTextureTextureLayer, particleTextureScatter, particleTextureTextureTime, particleTextureAlignToDirection, particleRotationSpeed, particleRotationInitial, particleRotationInitialVariation, particleRotationSpeedVariation, particleRotationAxis, particleBirthSize, particleDeathSize, particleSizeVariation, particleMaxOpacity, particleOpacityMap, particleColorMap, particleBirthColor, particleDeathColor, particleCustomColorMapColorAtBirth, particleCustomColorMapColorAt25, particleCustomColorMapColorAt50, particleCustomColorMapColorAt75, particleCustomColorMapColorAtDeath, particleVolumeShade, particleTransferMode, extrasEffectCameraDistance, extrasEffectCameraRotationX, extrasEffectCameraRotationY, extrasEffectCameraRotationZ, extrasEffectCameraFov, extrasDepthCueType, extrasDepthCueDistance, extrasDepthCueFogColor, extrasLightDirectionLightX, extrasLightDirectionLightY, extrasLightDirectionLightZ, extrasHoldParticleRelease, extrasCompositeWithOriginal, extrasRandomSeed);
```

```java [Java]
var result = SimulationEffects.createParticleEmitter3D(birthRate, longevity, producerProducerX, producerProducerY, producerProducerZ, producerRadiusX, producerRadiusY, producerRadiusZ, physicsAnimation, physicsVelocity, physicsInheritVelocity, physicsGravity, physicsResistance, physicsExtra, physicsExtraAngle, physicsFloorFloorPosition, physicsFloorParticleVisibility, physicsFloorRenderAnimation, physicsFloorFloorAction, physicsFloorBounciness, physicsFloorRandomBounciness, physicsFloorBounceSpread, physicsDirectionAxisAxisX, physicsDirectionAxisAxisY, physicsDirectionAxisAxisZ, physicsGravityVectorGravityX, physicsGravityVectorGravityY, physicsGravityVectorGravityZ, particleParticleType, particleTextureTextureLayer, particleTextureScatter, particleTextureTextureTime, particleTextureAlignToDirection, particleRotationSpeed, particleRotationInitial, particleRotationInitialVariation, particleRotationSpeedVariation, particleRotationAxis, particleBirthSize, particleDeathSize, particleSizeVariation, particleMaxOpacity, particleOpacityMap, particleColorMap, particleBirthColor, particleDeathColor, particleCustomColorMapColorAtBirth, particleCustomColorMapColorAt25, particleCustomColorMapColorAt50, particleCustomColorMapColorAt75, particleCustomColorMapColorAtDeath, particleVolumeShade, particleTransferMode, extrasEffectCameraDistance, extrasEffectCameraRotationX, extrasEffectCameraRotationY, extrasEffectCameraRotationZ, extrasEffectCameraFov, extrasDepthCueType, extrasDepthCueDistance, extrasDepthCueFogColor, extrasLightDirectionLightX, extrasLightDirectionLightY, extrasLightDirectionLightZ, extrasHoldParticleRelease, extrasCompositeWithOriginal, extrasRandomSeed);
```

```python [Python]
result = SimulationEffects.create_particle_emitter3_d(birthRate, longevity, producerProducerX, producerProducerY, producerProducerZ, producerRadiusX, producerRadiusY, producerRadiusZ, physicsAnimation, physicsVelocity, physicsInheritVelocity, physicsGravity, physicsResistance, physicsExtra, physicsExtraAngle, physicsFloorFloorPosition, physicsFloorParticleVisibility, physicsFloorRenderAnimation, physicsFloorFloorAction, physicsFloorBounciness, physicsFloorRandomBounciness, physicsFloorBounceSpread, physicsDirectionAxisAxisX, physicsDirectionAxisAxisY, physicsDirectionAxisAxisZ, physicsGravityVectorGravityX, physicsGravityVectorGravityY, physicsGravityVectorGravityZ, particleParticleType, particleTextureTextureLayer, particleTextureScatter, particleTextureTextureTime, particleTextureAlignToDirection, particleRotationSpeed, particleRotationInitial, particleRotationInitialVariation, particleRotationSpeedVariation, particleRotationAxis, particleBirthSize, particleDeathSize, particleSizeVariation, particleMaxOpacity, particleOpacityMap, particleColorMap, particleBirthColor, particleDeathColor, particleCustomColorMapColorAtBirth, particleCustomColorMapColorAt25, particleCustomColorMapColorAt50, particleCustomColorMapColorAt75, particleCustomColorMapColorAtDeath, particleVolumeShade, particleTransferMode, extrasEffectCameraDistance, extrasEffectCameraRotationX, extrasEffectCameraRotationY, extrasEffectCameraRotationZ, extrasEffectCameraFov, extrasDepthCueType, extrasDepthCueDistance, extrasDepthCueFogColor, extrasLightDirectionLightX, extrasLightDirectionLightY, extrasLightDirectionLightZ, extrasHoldParticleRelease, extrasCompositeWithOriginal, extrasRandomSeed)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateParticleEmitter3D(ctx, options.CreateParticleEmitter3DOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_particle_emitter3_d(CreateParticleEmitter3DOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_particle_emitter3_d(birth_rate, longevity, producer_producer_x, producer_producer_y, producer_producer_z, producer_radius_x, producer_radius_y, producer_radius_z, physics_animation, physics_velocity, physics_inherit_velocity, physics_gravity, physics_resistance, physics_extra, physics_extra_angle, physics_floor_floor_position, physics_floor_particle_visibility, physics_floor_render_animation, physics_floor_floor_action, physics_floor_bounciness, physics_floor_random_bounciness, physics_floor_bounce_spread, physics_direction_axis_axis_x, physics_direction_axis_axis_y, physics_direction_axis_axis_z, physics_gravity_vector_gravity_x, physics_gravity_vector_gravity_y, physics_gravity_vector_gravity_z, particle_particle_type, particle_texture_texture_layer, particle_texture_scatter, particle_texture_texture_time, particle_texture_align_to_direction, particle_rotation_speed, particle_rotation_initial, particle_rotation_initial_variation, particle_rotation_speed_variation, particle_rotation_axis, particle_birth_size, particle_death_size, particle_size_variation, particle_max_opacity, particle_opacity_map, particle_color_map, particle_birth_color, particle_death_color, particle_custom_color_map_color_at_birth, particle_custom_color_map_color_at25, particle_custom_color_map_color_at50, particle_custom_color_map_color_at75, particle_custom_color_map_color_at_death, particle_volume_shade, particle_transfer_mode, extras_effect_camera_distance, extras_effect_camera_rotation_x, extras_effect_camera_rotation_y, extras_effect_camera_rotation_z, extras_effect_camera_fov, extras_depth_cue_type, extras_depth_cue_distance, extras_depth_cue_fog_color, extras_light_direction_light_x, extras_light_direction_light_y, extras_light_direction_light_z, extras_hold_particle_release, extras_composite_with_original, extras_random_seed);
```

:::

**Parameters** (the fields of `CreateParticleEmitter3DOptions`)

| Name                                                                                                                                                                                  | Type                                               | Required | Description                                                                                                                                              |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `birthRate` (TypeScript, WebAssembly, Java, Python) · `BirthRate` (C#, Go) · `birth_rate` (Rust, C++)                                                                                 | `number` \| `null`                                 |          | Birth Rate [range 0..100].                                                                                                                               |
| `extrasCompositeWithOriginal` (TypeScript, WebAssembly, Java, Python) · `ExtrasCompositeWithOriginal` (C#, Go) · `extras_composite_with_original` (Rust, C++)                         | `boolean` \| `null`                                |          | Composite With Original.                                                                                                                                 |
| `extrasDepthCueDistance` (TypeScript, WebAssembly, Java, Python) · `ExtrasDepthCueDistance` (C#, Go) · `extras_depth_cue_distance` (Rust, C++)                                        | `number` \| `null`                                 |          | Distance [range 0.01..100].                                                                                                                              |
| `extrasDepthCueFogColor` (TypeScript, WebAssembly, Java, Python) · `ExtrasDepthCueFogColor` (C#, Go) · `extras_depth_cue_fog_color` (Rust, C++)                                       | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Fog Color.                                                                                                                                               |
| `extrasDepthCueType` (TypeScript, WebAssembly, Java, Python) · `ExtrasDepthCueType` (C#, Go) · `extras_depth_cue_type` (Rust, C++)                                                    | `integer` \| `null`                                |          | Type (0: None, 1: Fade, 2: Fog).                                                                                                                         |
| `extrasEffectCameraDistance` (TypeScript, WebAssembly, Java, Python) · `ExtrasEffectCameraDistance` (C#, Go) · `extras_effect_camera_distance` (Rust, C++)                            | `number` \| `null`                                 |          | Distance [range 0..100].                                                                                                                                 |
| `extrasEffectCameraFov` (TypeScript, WebAssembly, Java, Python) · `ExtrasEffectCameraFov` (C#, Go) · `extras_effect_camera_fov` (Rust, C++)                                           | `number` \| `null`                                 |          | FOV [range 1..179].                                                                                                                                      |
| `extrasEffectCameraRotationX` (TypeScript, WebAssembly, Java, Python) · `ExtrasEffectCameraRotationX` (C#, Go) · `extras_effect_camera_rotation_x` (Rust, C++)                        | `number` \| `null`                                 |          | Rotation X.                                                                                                                                              |
| `extrasEffectCameraRotationY` (TypeScript, WebAssembly, Java, Python) · `ExtrasEffectCameraRotationY` (C#, Go) · `extras_effect_camera_rotation_y` (Rust, C++)                        | `number` \| `null`                                 |          | Rotation Y.                                                                                                                                              |
| `extrasEffectCameraRotationZ` (TypeScript, WebAssembly, Java, Python) · `ExtrasEffectCameraRotationZ` (C#, Go) · `extras_effect_camera_rotation_z` (Rust, C++)                        | `number` \| `null`                                 |          | Rotation Z.                                                                                                                                              |
| `extrasHoldParticleRelease` (TypeScript, WebAssembly, Java, Python) · `ExtrasHoldParticleRelease` (C#, Go) · `extras_hold_particle_release` (Rust, C++)                               | `boolean` \| `null`                                |          | Hold Particle Release.                                                                                                                                   |
| `extrasLightDirectionLightX` (TypeScript, WebAssembly, Java, Python) · `ExtrasLightDirectionLightX` (C#, Go) · `extras_light_direction_light_x` (Rust, C++)                           | `number` \| `null`                                 |          | Light X [range -1..1].                                                                                                                                   |
| `extrasLightDirectionLightY` (TypeScript, WebAssembly, Java, Python) · `ExtrasLightDirectionLightY` (C#, Go) · `extras_light_direction_light_y` (Rust, C++)                           | `number` \| `null`                                 |          | Light Y [range -1..1].                                                                                                                                   |
| `extrasLightDirectionLightZ` (TypeScript, WebAssembly, Java, Python) · `ExtrasLightDirectionLightZ` (C#, Go) · `extras_light_direction_light_z` (Rust, C++)                           | `number` \| `null`                                 |          | Light Z [range -1..1].                                                                                                                                   |
| `extrasRandomSeed` (TypeScript, WebAssembly, Java, Python) · `ExtrasRandomSeed` (C#, Go) · `extras_random_seed` (Rust, C++)                                                           | `number` \| `null`                                 |          | Random Seed [range 0..10000].                                                                                                                            |
| `longevity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Longevity` (C#, Go)                                                                                                 | `number` \| `null`                                 |          | Longevity (sec) [range 0..100].                                                                                                                          |
| `particleBirthColor` (TypeScript, WebAssembly, Java, Python) · `ParticleBirthColor` (C#, Go) · `particle_birth_color` (Rust, C++)                                                     | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Birth Color.                                                                                                                                             |
| `particleBirthSize` (TypeScript, WebAssembly, Java, Python) · `ParticleBirthSize` (C#, Go) · `particle_birth_size` (Rust, C++)                                                        | `number` \| `null`                                 |          | Birth Size [range 0..10].                                                                                                                                |
| `particleColorMap` (TypeScript, WebAssembly, Java, Python) · `ParticleColorMap` (C#, Go) · `particle_color_map` (Rust, C++)                                                           | `integer` \| `null`                                |          | Color Map (0: Birth to Death, 1: Custom).                                                                                                                |
| `particleCustomColorMapColorAt25` (TypeScript, WebAssembly, Java, Python) · `ParticleCustomColorMapColorAt25` (C#, Go) · `particle_custom_color_map_color_at25` (Rust, C++)           | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color At 25%.                                                                                                                                            |
| `particleCustomColorMapColorAt50` (TypeScript, WebAssembly, Java, Python) · `ParticleCustomColorMapColorAt50` (C#, Go) · `particle_custom_color_map_color_at50` (Rust, C++)           | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color At 50%.                                                                                                                                            |
| `particleCustomColorMapColorAt75` (TypeScript, WebAssembly, Java, Python) · `ParticleCustomColorMapColorAt75` (C#, Go) · `particle_custom_color_map_color_at75` (Rust, C++)           | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color At 75%.                                                                                                                                            |
| `particleCustomColorMapColorAtBirth` (TypeScript, WebAssembly, Java, Python) · `ParticleCustomColorMapColorAtBirth` (C#, Go) · `particle_custom_color_map_color_at_birth` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color At Birth.                                                                                                                                          |
| `particleCustomColorMapColorAtDeath` (TypeScript, WebAssembly, Java, Python) · `ParticleCustomColorMapColorAtDeath` (C#, Go) · `particle_custom_color_map_color_at_death` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color At Death.                                                                                                                                          |
| `particleDeathColor` (TypeScript, WebAssembly, Java, Python) · `ParticleDeathColor` (C#, Go) · `particle_death_color` (Rust, C++)                                                     | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Death Color.                                                                                                                                             |
| `particleDeathSize` (TypeScript, WebAssembly, Java, Python) · `ParticleDeathSize` (C#, Go) · `particle_death_size` (Rust, C++)                                                        | `number` \| `null`                                 |          | Death Size [range 0..10].                                                                                                                                |
| `particleMaxOpacity` (TypeScript, WebAssembly, Java, Python) · `ParticleMaxOpacity` (C#, Go) · `particle_max_opacity` (Rust, C++)                                                     | `number` \| `null`                                 |          | Max Opacity [range 0..100].                                                                                                                              |
| `particleOpacityMap` (TypeScript, WebAssembly, Java, Python) · `ParticleOpacityMap` (C#, Go) · `particle_opacity_map` (Rust, C++)                                                     | `integer` \| `null`                                |          | Opacity Map (0: Fade In and Out, 1: Constant, 2: Fade In, 3: Fade Out).                                                                                  |
| `particleParticleType` (TypeScript, WebAssembly, Java, Python) · `ParticleParticleType` (C#, Go) · `particle_particle_type` (Rust, C++)                                               | `integer` \| `null`                                |          | Particle Type (0: Line, 1: Shaded Sphere, 2: Faded Sphere, 3: Bubble, 4: Star, 5: Motion Polygon, 6: Tri-Polygon, 7: Cube, 8: Textured Square).          |
| `particleRotationAxis` (TypeScript, WebAssembly, Java, Python) · `ParticleRotationAxis` (C#, Go) · `particle_rotation_axis` (Rust, C++)                                               | `integer` \| `null`                                |          | Rotation Axis (0: Z Axis, 1: X Axis, 2: Y Axis, 3: Random Axis).                                                                                         |
| `particleRotationInitial` (TypeScript, WebAssembly, Java, Python) · `ParticleRotationInitial` (C#, Go) · `particle_rotation_initial` (Rust, C++)                                      | `number` \| `null`                                 |          | Initial Rotation.                                                                                                                                        |
| `particleRotationInitialVariation` (TypeScript, WebAssembly, Java, Python) · `ParticleRotationInitialVariation` (C#, Go) · `particle_rotation_initial_variation` (Rust, C++)          | `number` \| `null`                                 |          | Random Initial Rotation [range 0..360].                                                                                                                  |
| `particleRotationSpeed` (TypeScript, WebAssembly, Java, Python) · `ParticleRotationSpeed` (C#, Go) · `particle_rotation_speed` (Rust, C++)                                            | `number` \| `null`                                 |          | Rotation Speed (°/s) [range -3600..3600].                                                                                                                |
| `particleRotationSpeedVariation` (TypeScript, WebAssembly, Java, Python) · `ParticleRotationSpeedVariation` (C#, Go) · `particle_rotation_speed_variation` (Rust, C++)                | `number` \| `null`                                 |          | Random Rotation Speed [range 0..100].                                                                                                                    |
| `particleSizeVariation` (TypeScript, WebAssembly, Java, Python) · `ParticleSizeVariation` (C#, Go) · `particle_size_variation` (Rust, C++)                                            | `number` \| `null`                                 |          | Size Variation [range 0..100].                                                                                                                           |
| `particleTextureAlignToDirection` (TypeScript, WebAssembly, Java, Python) · `ParticleTextureAlignToDirection` (C#, Go) · `particle_texture_align_to_direction` (Rust, C++)            | `boolean` \| `null`                                |          | Align To Direction.                                                                                                                                      |
| `particleTextureScatter` (TypeScript, WebAssembly, Java, Python) · `ParticleTextureScatter` (C#, Go) · `particle_texture_scatter` (Rust, C++)                                         | `number` \| `null`                                 |          | Scatter [range 0..100].                                                                                                                                  |
| `particleTextureTextureLayer` (TypeScript, WebAssembly, Java, Python) · `ParticleTextureTextureLayer` (C#, Go) · `particle_texture_texture_layer` (Rust, C++)                         | `integer` \| `null`                                |          | Texture Layer.                                                                                                                                           |
| `particleTextureTextureTime` (TypeScript, WebAssembly, Java, Python) · `ParticleTextureTextureTime` (C#, Go) · `particle_texture_texture_time` (Rust, C++)                            | `integer` \| `null`                                |          | Texture Time (0: Current, 1: Birth).                                                                                                                     |
| `particleTransferMode` (TypeScript, WebAssembly, Java, Python) · `ParticleTransferMode` (C#, Go) · `particle_transfer_mode` (Rust, C++)                                               | `integer` \| `null`                                |          | Transfer Mode (0: Composite, 1: Screen, 2: Add, 3: Black Matte).                                                                                         |
| `particleVolumeShade` (TypeScript, WebAssembly, Java, Python) · `ParticleVolumeShade` (C#, Go) · `particle_volume_shade` (Rust, C++)                                                  | `number` \| `null`                                 |          | Volume Shade (approx.) [range 0..100].                                                                                                                   |
| `physicsAnimation` (TypeScript, WebAssembly, Java, Python) · `PhysicsAnimation` (C#, Go) · `physics_animation` (Rust, C++)                                                            | `integer` \| `null`                                |          | Animation (0: Explosive, 1: Direction Axis, 2: Cone Axis, 3: Viscouse, 4: Twirly, 5: Vortex, 6: Fire, 7: Jet Sideways, 8: Fractal Omni, 9: Fractal Uni). |
| `physicsDirectionAxisAxisX` (TypeScript, WebAssembly, Java, Python) · `PhysicsDirectionAxisAxisX` (C#, Go) · `physics_direction_axis_axis_x` (Rust, C++)                              | `number` \| `null`                                 |          | Axis X [range -1..1].                                                                                                                                    |
| `physicsDirectionAxisAxisY` (TypeScript, WebAssembly, Java, Python) · `PhysicsDirectionAxisAxisY` (C#, Go) · `physics_direction_axis_axis_y` (Rust, C++)                              | `number` \| `null`                                 |          | Axis Y [range -1..1].                                                                                                                                    |
| `physicsDirectionAxisAxisZ` (TypeScript, WebAssembly, Java, Python) · `PhysicsDirectionAxisAxisZ` (C#, Go) · `physics_direction_axis_axis_z` (Rust, C++)                              | `number` \| `null`                                 |          | Axis Z [range -1..1].                                                                                                                                    |
| `physicsExtra` (TypeScript, WebAssembly, Java, Python) · `PhysicsExtra` (C#, Go) · `physics_extra` (Rust, C++)                                                                        | `number` \| `null`                                 |          | Extra [range 0..10].                                                                                                                                     |
| `physicsExtraAngle` (TypeScript, WebAssembly, Java, Python) · `PhysicsExtraAngle` (C#, Go) · `physics_extra_angle` (Rust, C++)                                                        | `number` \| `null`                                 |          | Extra Angle.                                                                                                                                             |
| `physicsFloorBounceSpread` (TypeScript, WebAssembly, Java, Python) · `PhysicsFloorBounceSpread` (C#, Go) · `physics_floor_bounce_spread` (Rust, C++)                                  | `number` \| `null`                                 |          | Bounce Spread [range 0..100].                                                                                                                            |
| `physicsFloorBounciness` (TypeScript, WebAssembly, Java, Python) · `PhysicsFloorBounciness` (C#, Go) · `physics_floor_bounciness` (Rust, C++)                                         | `number` \| `null`                                 |          | Bounciness [range 0..200].                                                                                                                               |
| `physicsFloorFloorAction` (TypeScript, WebAssembly, Java, Python) · `PhysicsFloorFloorAction` (C#, Go) · `physics_floor_floor_action` (Rust, C++)                                     | `integer` \| `null`                                |          | Floor Action (0: None, 1: Bounce, 2: Stick).                                                                                                             |
| `physicsFloorFloorPosition` (TypeScript, WebAssembly, Java, Python) · `PhysicsFloorFloorPosition` (C#, Go) · `physics_floor_floor_position` (Rust, C++)                               | `number` \| `null`                                 |          | Floor Position [range -10..10].                                                                                                                          |
| `physicsFloorParticleVisibility` (TypeScript, WebAssembly, Java, Python) · `PhysicsFloorParticleVisibility` (C#, Go) · `physics_floor_particle_visibility` (Rust, C++)                | `integer` \| `null`                                |          | Particle Visibility (0: All, 1: Above Floor, 2: Below Floor).                                                                                            |
| `physicsFloorRandomBounciness` (TypeScript, WebAssembly, Java, Python) · `PhysicsFloorRandomBounciness` (C#, Go) · `physics_floor_random_bounciness` (Rust, C++)                      | `number` \| `null`                                 |          | Random Bounciness [range 0..100].                                                                                                                        |
| `physicsFloorRenderAnimation` (TypeScript, WebAssembly, Java, Python) · `PhysicsFloorRenderAnimation` (C#, Go) · `physics_floor_render_animation` (Rust, C++)                         | `boolean` \| `null`                                |          | Render Animation.                                                                                                                                        |
| `physicsGravity` (TypeScript, WebAssembly, Java, Python) · `PhysicsGravity` (C#, Go) · `physics_gravity` (Rust, C++)                                                                  | `number` \| `null`                                 |          | Gravity [range -10..10].                                                                                                                                 |
| `physicsGravityVectorGravityX` (TypeScript, WebAssembly, Java, Python) · `PhysicsGravityVectorGravityX` (C#, Go) · `physics_gravity_vector_gravity_x` (Rust, C++)                     | `number` \| `null`                                 |          | Gravity X [range -1..1].                                                                                                                                 |
| `physicsGravityVectorGravityY` (TypeScript, WebAssembly, Java, Python) · `PhysicsGravityVectorGravityY` (C#, Go) · `physics_gravity_vector_gravity_y` (Rust, C++)                     | `number` \| `null`                                 |          | Gravity Y [range -1..1].                                                                                                                                 |
| `physicsGravityVectorGravityZ` (TypeScript, WebAssembly, Java, Python) · `PhysicsGravityVectorGravityZ` (C#, Go) · `physics_gravity_vector_gravity_z` (Rust, C++)                     | `number` \| `null`                                 |          | Gravity Z [range -1..1].                                                                                                                                 |
| `physicsInheritVelocity` (TypeScript, WebAssembly, Java, Python) · `PhysicsInheritVelocity` (C#, Go) · `physics_inherit_velocity` (Rust, C++)                                         | `number` \| `null`                                 |          | Inherit Velocity % [range -100..100].                                                                                                                    |
| `physicsResistance` (TypeScript, WebAssembly, Java, Python) · `PhysicsResistance` (C#, Go) · `physics_resistance` (Rust, C++)                                                         | `number` \| `null`                                 |          | Resistance [range 0..20].                                                                                                                                |
| `physicsVelocity` (TypeScript, WebAssembly, Java, Python) · `PhysicsVelocity` (C#, Go) · `physics_velocity` (Rust, C++)                                                               | `number` \| `null`                                 |          | Velocity [range -10..10].                                                                                                                                |
| `producerProducerX` (TypeScript, WebAssembly, Java, Python) · `ProducerProducerX` (C#, Go) · `producer_producer_x` (Rust, C++)                                                        | `number` \| `null`                                 |          | Position X [range -10..10].                                                                                                                              |
| `producerProducerY` (TypeScript, WebAssembly, Java, Python) · `ProducerProducerY` (C#, Go) · `producer_producer_y` (Rust, C++)                                                        | `number` \| `null`                                 |          | Position Y [range -10..10].                                                                                                                              |
| `producerProducerZ` (TypeScript, WebAssembly, Java, Python) · `ProducerProducerZ` (C#, Go) · `producer_producer_z` (Rust, C++)                                                        | `number` \| `null`                                 |          | Position Z [range -10..10].                                                                                                                              |
| `producerRadiusX` (TypeScript, WebAssembly, Java, Python) · `ProducerRadiusX` (C#, Go) · `producer_radius_x` (Rust, C++)                                                              | `number` \| `null`                                 |          | Radius X [range 0..10].                                                                                                                                  |
| `producerRadiusY` (TypeScript, WebAssembly, Java, Python) · `ProducerRadiusY` (C#, Go) · `producer_radius_y` (Rust, C++)                                                              | `number` \| `null`                                 |          | Radius Y [range 0..10].                                                                                                                                  |
| `producerRadiusZ` (TypeScript, WebAssembly, Java, Python) · `ProducerRadiusZ` (C#, Go) · `producer_radius_z` (Rust, C++)                                                              | `number` \| `null`                                 |          | Radius Z [range 0..10].                                                                                                                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createParticlePlayground {#createParticlePlayground}

Create a configured `Particle Playground` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createParticlePlayground(
    optionsCannonText,
    optionsGridText,
    optionsAutoOrientRotation,
    cannonCannonPosition,
    cannonBarrelRadius,
    cannonParticlesPerSecond,
    cannonBarrelAngle,
    cannonDirectionRandomSpread,
    cannonVelocity,
    cannonVelocityRandomSpread,
    cannonCannonColor,
    cannonCannonParticleRadius,
    gridGridPosition,
    gridGridWidth,
    gridGridHeight,
    gridParticlesAcross,
    gridParticlesDown,
    gridGridColor,
    gridGridParticleRadius,
    layerExploderExplodeLayer,
    layerExploderRadiusOfNewParticles,
    layerExploderVelocityDispersion,
    particleExploderRadiusOfNewParticles,
    particleExploderVelocityDispersion,
    particleExploderAffectsParticlesFrom,
    particleExploderAffectsSelectionMap,
    particleExploderAffectsCharacters,
    particleExploderAffectsOlderYoungerThan,
    particleExploderAffectsAgeFeather,
    layerMapLayerMapLayer,
    layerMapTimeOffsetType,
    layerMapTimeOffset,
    layerMapAffectsParticlesFrom,
    layerMapAffectsSelectionMap,
    layerMapAffectsCharacters,
    layerMapAffectsOlderYoungerThan,
    layerMapAffectsAgeFeather,
    gravityGravityForce,
    gravityGravityForceRandomSpread,
    gravityGravityDirection,
    gravityAffectsParticlesFrom,
    gravityAffectsSelectionMap,
    gravityAffectsCharacters,
    gravityAffectsOlderYoungerThan,
    gravityAffectsAgeFeather,
    repelRepelForce,
    repelRepelForceRadius,
    repelRepellerParticlesFrom,
    repelRepellerSelectionMap,
    repelRepellerCharacters,
    repelRepellerOlderYoungerThan,
    repelRepellerAgeFeather,
    repelAffectsParticlesFrom,
    repelAffectsSelectionMap,
    repelAffectsCharacters,
    repelAffectsOlderYoungerThan,
    repelAffectsAgeFeather,
    wallWallBoundary,
    wallAffectsParticlesFrom,
    wallAffectsSelectionMap,
    wallAffectsCharacters,
    wallAffectsOlderYoungerThan,
    wallAffectsAgeFeather,
    persistentPropertyMapperUseLayerAsMap,
    persistentPropertyMapperMapRedTo,
    persistentPropertyMapperRedMin,
    persistentPropertyMapperRedMax,
    persistentPropertyMapperMapGreenTo,
    persistentPropertyMapperGreenMin,
    persistentPropertyMapperGreenMax,
    persistentPropertyMapperMapBlueTo,
    persistentPropertyMapperBlueMin,
    persistentPropertyMapperBlueMax,
    persistentPropertyMapperAffectsParticlesFrom,
    persistentPropertyMapperAffectsSelectionMap,
    persistentPropertyMapperAffectsCharacters,
    persistentPropertyMapperAffectsOlderYoungerThan,
    persistentPropertyMapperAffectsAgeFeather,
    ephemeralPropertyMapperUseLayerAsMap,
    ephemeralPropertyMapperMapRedTo,
    ephemeralPropertyMapperRedOperator,
    ephemeralPropertyMapperRedMin,
    ephemeralPropertyMapperRedMax,
    ephemeralPropertyMapperMapGreenTo,
    ephemeralPropertyMapperGreenOperator,
    ephemeralPropertyMapperGreenMin,
    ephemeralPropertyMapperGreenMax,
    ephemeralPropertyMapperMapBlueTo,
    ephemeralPropertyMapperBlueOperator,
    ephemeralPropertyMapperBlueMin,
    ephemeralPropertyMapperBlueMax,
    ephemeralPropertyMapperAffectsParticlesFrom,
    ephemeralPropertyMapperAffectsSelectionMap,
    ephemeralPropertyMapperAffectsCharacters,
    ephemeralPropertyMapperAffectsOlderYoungerThan,
    ephemeralPropertyMapperAffectsAgeFeather,
    randomSeed
);
```

```ts [WebAssembly]
const result = SimulationEffects.createParticlePlayground(options);
```

```csharp [C#]
var result = SimulationEffects.CreateParticlePlayground(optionsCannonText, optionsGridText, optionsAutoOrientRotation, cannonCannonPosition, cannonBarrelRadius, cannonParticlesPerSecond, cannonBarrelAngle, cannonDirectionRandomSpread, cannonVelocity, cannonVelocityRandomSpread, cannonCannonColor, cannonCannonParticleRadius, gridGridPosition, gridGridWidth, gridGridHeight, gridParticlesAcross, gridParticlesDown, gridGridColor, gridGridParticleRadius, layerExploderExplodeLayer, layerExploderRadiusOfNewParticles, layerExploderVelocityDispersion, particleExploderRadiusOfNewParticles, particleExploderVelocityDispersion, particleExploderAffectsParticlesFrom, particleExploderAffectsSelectionMap, particleExploderAffectsCharacters, particleExploderAffectsOlderYoungerThan, particleExploderAffectsAgeFeather, layerMapLayerMapLayer, layerMapTimeOffsetType, layerMapTimeOffset, layerMapAffectsParticlesFrom, layerMapAffectsSelectionMap, layerMapAffectsCharacters, layerMapAffectsOlderYoungerThan, layerMapAffectsAgeFeather, gravityGravityForce, gravityGravityForceRandomSpread, gravityGravityDirection, gravityAffectsParticlesFrom, gravityAffectsSelectionMap, gravityAffectsCharacters, gravityAffectsOlderYoungerThan, gravityAffectsAgeFeather, repelRepelForce, repelRepelForceRadius, repelRepellerParticlesFrom, repelRepellerSelectionMap, repelRepellerCharacters, repelRepellerOlderYoungerThan, repelRepellerAgeFeather, repelAffectsParticlesFrom, repelAffectsSelectionMap, repelAffectsCharacters, repelAffectsOlderYoungerThan, repelAffectsAgeFeather, wallWallBoundary, wallAffectsParticlesFrom, wallAffectsSelectionMap, wallAffectsCharacters, wallAffectsOlderYoungerThan, wallAffectsAgeFeather, persistentPropertyMapperUseLayerAsMap, persistentPropertyMapperMapRedTo, persistentPropertyMapperRedMin, persistentPropertyMapperRedMax, persistentPropertyMapperMapGreenTo, persistentPropertyMapperGreenMin, persistentPropertyMapperGreenMax, persistentPropertyMapperMapBlueTo, persistentPropertyMapperBlueMin, persistentPropertyMapperBlueMax, persistentPropertyMapperAffectsParticlesFrom, persistentPropertyMapperAffectsSelectionMap, persistentPropertyMapperAffectsCharacters, persistentPropertyMapperAffectsOlderYoungerThan, persistentPropertyMapperAffectsAgeFeather, ephemeralPropertyMapperUseLayerAsMap, ephemeralPropertyMapperMapRedTo, ephemeralPropertyMapperRedOperator, ephemeralPropertyMapperRedMin, ephemeralPropertyMapperRedMax, ephemeralPropertyMapperMapGreenTo, ephemeralPropertyMapperGreenOperator, ephemeralPropertyMapperGreenMin, ephemeralPropertyMapperGreenMax, ephemeralPropertyMapperMapBlueTo, ephemeralPropertyMapperBlueOperator, ephemeralPropertyMapperBlueMin, ephemeralPropertyMapperBlueMax, ephemeralPropertyMapperAffectsParticlesFrom, ephemeralPropertyMapperAffectsSelectionMap, ephemeralPropertyMapperAffectsCharacters, ephemeralPropertyMapperAffectsOlderYoungerThan, ephemeralPropertyMapperAffectsAgeFeather, randomSeed);
```

```java [Java]
var result = SimulationEffects.createParticlePlayground(optionsCannonText, optionsGridText, optionsAutoOrientRotation, cannonCannonPosition, cannonBarrelRadius, cannonParticlesPerSecond, cannonBarrelAngle, cannonDirectionRandomSpread, cannonVelocity, cannonVelocityRandomSpread, cannonCannonColor, cannonCannonParticleRadius, gridGridPosition, gridGridWidth, gridGridHeight, gridParticlesAcross, gridParticlesDown, gridGridColor, gridGridParticleRadius, layerExploderExplodeLayer, layerExploderRadiusOfNewParticles, layerExploderVelocityDispersion, particleExploderRadiusOfNewParticles, particleExploderVelocityDispersion, particleExploderAffectsParticlesFrom, particleExploderAffectsSelectionMap, particleExploderAffectsCharacters, particleExploderAffectsOlderYoungerThan, particleExploderAffectsAgeFeather, layerMapLayerMapLayer, layerMapTimeOffsetType, layerMapTimeOffset, layerMapAffectsParticlesFrom, layerMapAffectsSelectionMap, layerMapAffectsCharacters, layerMapAffectsOlderYoungerThan, layerMapAffectsAgeFeather, gravityGravityForce, gravityGravityForceRandomSpread, gravityGravityDirection, gravityAffectsParticlesFrom, gravityAffectsSelectionMap, gravityAffectsCharacters, gravityAffectsOlderYoungerThan, gravityAffectsAgeFeather, repelRepelForce, repelRepelForceRadius, repelRepellerParticlesFrom, repelRepellerSelectionMap, repelRepellerCharacters, repelRepellerOlderYoungerThan, repelRepellerAgeFeather, repelAffectsParticlesFrom, repelAffectsSelectionMap, repelAffectsCharacters, repelAffectsOlderYoungerThan, repelAffectsAgeFeather, wallWallBoundary, wallAffectsParticlesFrom, wallAffectsSelectionMap, wallAffectsCharacters, wallAffectsOlderYoungerThan, wallAffectsAgeFeather, persistentPropertyMapperUseLayerAsMap, persistentPropertyMapperMapRedTo, persistentPropertyMapperRedMin, persistentPropertyMapperRedMax, persistentPropertyMapperMapGreenTo, persistentPropertyMapperGreenMin, persistentPropertyMapperGreenMax, persistentPropertyMapperMapBlueTo, persistentPropertyMapperBlueMin, persistentPropertyMapperBlueMax, persistentPropertyMapperAffectsParticlesFrom, persistentPropertyMapperAffectsSelectionMap, persistentPropertyMapperAffectsCharacters, persistentPropertyMapperAffectsOlderYoungerThan, persistentPropertyMapperAffectsAgeFeather, ephemeralPropertyMapperUseLayerAsMap, ephemeralPropertyMapperMapRedTo, ephemeralPropertyMapperRedOperator, ephemeralPropertyMapperRedMin, ephemeralPropertyMapperRedMax, ephemeralPropertyMapperMapGreenTo, ephemeralPropertyMapperGreenOperator, ephemeralPropertyMapperGreenMin, ephemeralPropertyMapperGreenMax, ephemeralPropertyMapperMapBlueTo, ephemeralPropertyMapperBlueOperator, ephemeralPropertyMapperBlueMin, ephemeralPropertyMapperBlueMax, ephemeralPropertyMapperAffectsParticlesFrom, ephemeralPropertyMapperAffectsSelectionMap, ephemeralPropertyMapperAffectsCharacters, ephemeralPropertyMapperAffectsOlderYoungerThan, ephemeralPropertyMapperAffectsAgeFeather, randomSeed);
```

```python [Python]
result = SimulationEffects.create_particle_playground(optionsCannonText, optionsGridText, optionsAutoOrientRotation, cannonCannonPosition, cannonBarrelRadius, cannonParticlesPerSecond, cannonBarrelAngle, cannonDirectionRandomSpread, cannonVelocity, cannonVelocityRandomSpread, cannonCannonColor, cannonCannonParticleRadius, gridGridPosition, gridGridWidth, gridGridHeight, gridParticlesAcross, gridParticlesDown, gridGridColor, gridGridParticleRadius, layerExploderExplodeLayer, layerExploderRadiusOfNewParticles, layerExploderVelocityDispersion, particleExploderRadiusOfNewParticles, particleExploderVelocityDispersion, particleExploderAffectsParticlesFrom, particleExploderAffectsSelectionMap, particleExploderAffectsCharacters, particleExploderAffectsOlderYoungerThan, particleExploderAffectsAgeFeather, layerMapLayerMapLayer, layerMapTimeOffsetType, layerMapTimeOffset, layerMapAffectsParticlesFrom, layerMapAffectsSelectionMap, layerMapAffectsCharacters, layerMapAffectsOlderYoungerThan, layerMapAffectsAgeFeather, gravityGravityForce, gravityGravityForceRandomSpread, gravityGravityDirection, gravityAffectsParticlesFrom, gravityAffectsSelectionMap, gravityAffectsCharacters, gravityAffectsOlderYoungerThan, gravityAffectsAgeFeather, repelRepelForce, repelRepelForceRadius, repelRepellerParticlesFrom, repelRepellerSelectionMap, repelRepellerCharacters, repelRepellerOlderYoungerThan, repelRepellerAgeFeather, repelAffectsParticlesFrom, repelAffectsSelectionMap, repelAffectsCharacters, repelAffectsOlderYoungerThan, repelAffectsAgeFeather, wallWallBoundary, wallAffectsParticlesFrom, wallAffectsSelectionMap, wallAffectsCharacters, wallAffectsOlderYoungerThan, wallAffectsAgeFeather, persistentPropertyMapperUseLayerAsMap, persistentPropertyMapperMapRedTo, persistentPropertyMapperRedMin, persistentPropertyMapperRedMax, persistentPropertyMapperMapGreenTo, persistentPropertyMapperGreenMin, persistentPropertyMapperGreenMax, persistentPropertyMapperMapBlueTo, persistentPropertyMapperBlueMin, persistentPropertyMapperBlueMax, persistentPropertyMapperAffectsParticlesFrom, persistentPropertyMapperAffectsSelectionMap, persistentPropertyMapperAffectsCharacters, persistentPropertyMapperAffectsOlderYoungerThan, persistentPropertyMapperAffectsAgeFeather, ephemeralPropertyMapperUseLayerAsMap, ephemeralPropertyMapperMapRedTo, ephemeralPropertyMapperRedOperator, ephemeralPropertyMapperRedMin, ephemeralPropertyMapperRedMax, ephemeralPropertyMapperMapGreenTo, ephemeralPropertyMapperGreenOperator, ephemeralPropertyMapperGreenMin, ephemeralPropertyMapperGreenMax, ephemeralPropertyMapperMapBlueTo, ephemeralPropertyMapperBlueOperator, ephemeralPropertyMapperBlueMin, ephemeralPropertyMapperBlueMax, ephemeralPropertyMapperAffectsParticlesFrom, ephemeralPropertyMapperAffectsSelectionMap, ephemeralPropertyMapperAffectsCharacters, ephemeralPropertyMapperAffectsOlderYoungerThan, ephemeralPropertyMapperAffectsAgeFeather, randomSeed)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateParticlePlayground(ctx, options.CreateParticlePlaygroundOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_particle_playground(CreateParticlePlaygroundOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_particle_playground(options_cannon_text, options_grid_text, options_auto_orient_rotation, cannon_cannon_position, cannon_barrel_radius, cannon_particles_per_second, cannon_barrel_angle, cannon_direction_random_spread, cannon_velocity, cannon_velocity_random_spread, cannon_cannon_color, cannon_cannon_particle_radius, grid_grid_position, grid_grid_width, grid_grid_height, grid_particles_across, grid_particles_down, grid_grid_color, grid_grid_particle_radius, layer_exploder_explode_layer, layer_exploder_radius_of_new_particles, layer_exploder_velocity_dispersion, particle_exploder_radius_of_new_particles, particle_exploder_velocity_dispersion, particle_exploder_affects_particles_from, particle_exploder_affects_selection_map, particle_exploder_affects_characters, particle_exploder_affects_older_younger_than, particle_exploder_affects_age_feather, layer_map_layer_map_layer, layer_map_time_offset_type, layer_map_time_offset, layer_map_affects_particles_from, layer_map_affects_selection_map, layer_map_affects_characters, layer_map_affects_older_younger_than, layer_map_affects_age_feather, gravity_gravity_force, gravity_gravity_force_random_spread, gravity_gravity_direction, gravity_affects_particles_from, gravity_affects_selection_map, gravity_affects_characters, gravity_affects_older_younger_than, gravity_affects_age_feather, repel_repel_force, repel_repel_force_radius, repel_repeller_particles_from, repel_repeller_selection_map, repel_repeller_characters, repel_repeller_older_younger_than, repel_repeller_age_feather, repel_affects_particles_from, repel_affects_selection_map, repel_affects_characters, repel_affects_older_younger_than, repel_affects_age_feather, wall_wall_boundary, wall_affects_particles_from, wall_affects_selection_map, wall_affects_characters, wall_affects_older_younger_than, wall_affects_age_feather, persistent_property_mapper_use_layer_as_map, persistent_property_mapper_map_red_to, persistent_property_mapper_red_min, persistent_property_mapper_red_max, persistent_property_mapper_map_green_to, persistent_property_mapper_green_min, persistent_property_mapper_green_max, persistent_property_mapper_map_blue_to, persistent_property_mapper_blue_min, persistent_property_mapper_blue_max, persistent_property_mapper_affects_particles_from, persistent_property_mapper_affects_selection_map, persistent_property_mapper_affects_characters, persistent_property_mapper_affects_older_younger_than, persistent_property_mapper_affects_age_feather, ephemeral_property_mapper_use_layer_as_map, ephemeral_property_mapper_map_red_to, ephemeral_property_mapper_red_operator, ephemeral_property_mapper_red_min, ephemeral_property_mapper_red_max, ephemeral_property_mapper_map_green_to, ephemeral_property_mapper_green_operator, ephemeral_property_mapper_green_min, ephemeral_property_mapper_green_max, ephemeral_property_mapper_map_blue_to, ephemeral_property_mapper_blue_operator, ephemeral_property_mapper_blue_min, ephemeral_property_mapper_blue_max, ephemeral_property_mapper_affects_particles_from, ephemeral_property_mapper_affects_selection_map, ephemeral_property_mapper_affects_characters, ephemeral_property_mapper_affects_older_younger_than, ephemeral_property_mapper_affects_age_feather, random_seed);
```

:::

**Parameters** (the fields of `CreateParticlePlaygroundOptions`)

| Name                                                                                                                                                                                                                         | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cannonBarrelAngle` (TypeScript, WebAssembly, Java, Python) · `CannonBarrelAngle` (C#, Go) · `cannon_barrel_angle` (Rust, C++)                                                                                               | `number` \| `null`                                   |          | Direction.                                                                                                                                                                                                                                                                                                                                                                                  |
| `cannonBarrelRadius` (TypeScript, WebAssembly, Java, Python) · `CannonBarrelRadius` (C#, Go) · `cannon_barrel_radius` (Rust, C++)                                                                                            | `number` \| `null`                                   |          | Barrel Radius [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                          |
| `cannonCannonColor` (TypeScript, WebAssembly, Java, Python) · `CannonCannonColor` (C#, Go) · `cannon_cannon_color` (Rust, C++)                                                                                               | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                                                                                                                                                                                                                                                                                                                                      |
| `cannonCannonParticleRadius` (TypeScript, WebAssembly, Java, Python) · `CannonCannonParticleRadius` (C#, Go) · `cannon_cannon_particle_radius` (Rust, C++)                                                                   | `number` \| `null`                                   |          | Particle Radius [range 0..500].                                                                                                                                                                                                                                                                                                                                                             |
| `cannonCannonPosition` (TypeScript, WebAssembly, Java, Python) · `CannonCannonPosition` (C#, Go) · `cannon_cannon_position` (Rust, C++)                                                                                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                                                                                                                                                                                                                                                                                                                                                   |
| `cannonDirectionRandomSpread` (TypeScript, WebAssembly, Java, Python) · `CannonDirectionRandomSpread` (C#, Go) · `cannon_direction_random_spread` (Rust, C++)                                                                | `number` \| `null`                                   |          | Direction Random Spread [range 0..3600].                                                                                                                                                                                                                                                                                                                                                    |
| `cannonParticlesPerSecond` (TypeScript, WebAssembly, Java, Python) · `CannonParticlesPerSecond` (C#, Go) · `cannon_particles_per_second` (Rust, C++)                                                                         | `number` \| `null`                                   |          | Particles Per Second [range 0..5000].                                                                                                                                                                                                                                                                                                                                                       |
| `cannonVelocity` (TypeScript, WebAssembly, Java, Python) · `CannonVelocity` (C#, Go) · `cannon_velocity` (Rust, C++)                                                                                                         | `number` \| `null`                                   |          | Velocity [range 0..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `cannonVelocityRandomSpread` (TypeScript, WebAssembly, Java, Python) · `CannonVelocityRandomSpread` (C#, Go) · `cannon_velocity_random_spread` (Rust, C++)                                                                   | `number` \| `null`                                   |          | Velocity Random Spread [range 0..5000].                                                                                                                                                                                                                                                                                                                                                     |
| `ephemeralPropertyMapperAffectsAgeFeather` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperAffectsAgeFeather` (C#, Go) · `ephemeral_property_mapper_affects_age_feather` (Rust, C++)                       | `number` \| `null`                                   |          | Age Feather [range 0..1000].                                                                                                                                                                                                                                                                                                                                                                |
| `ephemeralPropertyMapperAffectsCharacters` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperAffectsCharacters` (C#, Go) · `ephemeral_property_mapper_affects_characters` (Rust, C++)                        | `string` \| `null`                                   |          | Characters.                                                                                                                                                                                                                                                                                                                                                                                 |
| `ephemeralPropertyMapperAffectsOlderYoungerThan` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperAffectsOlderYoungerThan` (C#, Go) · `ephemeral_property_mapper_affects_older_younger_than` (Rust, C++)    | `number` \| `null`                                   |          | Older/Younger than [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                     |
| `ephemeralPropertyMapperAffectsParticlesFrom` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperAffectsParticlesFrom` (C#, Go) · `ephemeral_property_mapper_affects_particles_from` (Rust, C++)              | `integer` \| `null`                                  |          | Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).                                                                                                                                                                                                                            |
| `ephemeralPropertyMapperAffectsSelectionMap` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperAffectsSelectionMap` (C#, Go) · `ephemeral_property_mapper_affects_selection_map` (Rust, C++)                 | `integer` \| `null`                                  |          | Selection Map.                                                                                                                                                                                                                                                                                                                                                                              |
| `ephemeralPropertyMapperBlueMax` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperBlueMax` (C#, Go) · `ephemeral_property_mapper_blue_max` (Rust, C++)                                                      | `number` \| `null`                                   |          | Max [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `ephemeralPropertyMapperBlueMin` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperBlueMin` (C#, Go) · `ephemeral_property_mapper_blue_min` (Rust, C++)                                                      | `number` \| `null`                                   |          | Min [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `ephemeralPropertyMapperBlueOperator` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperBlueOperator` (C#, Go) · `ephemeral_property_mapper_blue_operator` (Rust, C++)                                       | `integer` \| `null`                                  |          | Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).                                                                                                                                                                                                                                                                                                         |
| `ephemeralPropertyMapperGreenMax` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperGreenMax` (C#, Go) · `ephemeral_property_mapper_green_max` (Rust, C++)                                                   | `number` \| `null`                                   |          | Max [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `ephemeralPropertyMapperGreenMin` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperGreenMin` (C#, Go) · `ephemeral_property_mapper_green_min` (Rust, C++)                                                   | `number` \| `null`                                   |          | Min [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `ephemeralPropertyMapperGreenOperator` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperGreenOperator` (C#, Go) · `ephemeral_property_mapper_green_operator` (Rust, C++)                                    | `integer` \| `null`                                  |          | Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).                                                                                                                                                                                                                                                                                                         |
| `ephemeralPropertyMapperMapBlueTo` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperMapBlueTo` (C#, Go) · `ephemeral_property_mapper_map_blue_to` (Rust, C++)                                               | `integer` \| `null`                                  |          | Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).  |
| `ephemeralPropertyMapperMapGreenTo` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperMapGreenTo` (C#, Go) · `ephemeral_property_mapper_map_green_to` (Rust, C++)                                            | `integer` \| `null`                                  |          | Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed). |
| `ephemeralPropertyMapperMapRedTo` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperMapRedTo` (C#, Go) · `ephemeral_property_mapper_map_red_to` (Rust, C++)                                                  | `integer` \| `null`                                  |          | Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).   |
| `ephemeralPropertyMapperRedMax` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperRedMax` (C#, Go) · `ephemeral_property_mapper_red_max` (Rust, C++)                                                         | `number` \| `null`                                   |          | Max [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `ephemeralPropertyMapperRedMin` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperRedMin` (C#, Go) · `ephemeral_property_mapper_red_min` (Rust, C++)                                                         | `number` \| `null`                                   |          | Min [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `ephemeralPropertyMapperRedOperator` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperRedOperator` (C#, Go) · `ephemeral_property_mapper_red_operator` (Rust, C++)                                          | `integer` \| `null`                                  |          | Operator (0: Set, 1: Add, 2: Difference, 3: Subtract, 4: Multiply, 5: Min, 6: Max).                                                                                                                                                                                                                                                                                                         |
| `ephemeralPropertyMapperUseLayerAsMap` (TypeScript, WebAssembly, Java, Python) · `EphemeralPropertyMapperUseLayerAsMap` (C#, Go) · `ephemeral_property_mapper_use_layer_as_map` (Rust, C++)                                  | `integer` \| `null`                                  |          | Use Layer As Map.                                                                                                                                                                                                                                                                                                                                                                           |
| `gravityAffectsAgeFeather` (TypeScript, WebAssembly, Java, Python) · `GravityAffectsAgeFeather` (C#, Go) · `gravity_affects_age_feather` (Rust, C++)                                                                         | `number` \| `null`                                   |          | Age Feather [range 0..1000].                                                                                                                                                                                                                                                                                                                                                                |
| `gravityAffectsCharacters` (TypeScript, WebAssembly, Java, Python) · `GravityAffectsCharacters` (C#, Go) · `gravity_affects_characters` (Rust, C++)                                                                          | `string` \| `null`                                   |          | Characters.                                                                                                                                                                                                                                                                                                                                                                                 |
| `gravityAffectsOlderYoungerThan` (TypeScript, WebAssembly, Java, Python) · `GravityAffectsOlderYoungerThan` (C#, Go) · `gravity_affects_older_younger_than` (Rust, C++)                                                      | `number` \| `null`                                   |          | Older/Younger than [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                     |
| `gravityAffectsParticlesFrom` (TypeScript, WebAssembly, Java, Python) · `GravityAffectsParticlesFrom` (C#, Go) · `gravity_affects_particles_from` (Rust, C++)                                                                | `integer` \| `null`                                  |          | Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).                                                                                                                                                                                                                            |
| `gravityAffectsSelectionMap` (TypeScript, WebAssembly, Java, Python) · `GravityAffectsSelectionMap` (C#, Go) · `gravity_affects_selection_map` (Rust, C++)                                                                   | `integer` \| `null`                                  |          | Selection Map.                                                                                                                                                                                                                                                                                                                                                                              |
| `gravityGravityDirection` (TypeScript, WebAssembly, Java, Python) · `GravityGravityDirection` (C#, Go) · `gravity_gravity_direction` (Rust, C++)                                                                             | `number` \| `null`                                   |          | Direction.                                                                                                                                                                                                                                                                                                                                                                                  |
| `gravityGravityForce` (TypeScript, WebAssembly, Java, Python) · `GravityGravityForce` (C#, Go) · `gravity_gravity_force` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Force [range 0..10000].                                                                                                                                                                                                                                                                                                                                                                     |
| `gravityGravityForceRandomSpread` (TypeScript, WebAssembly, Java, Python) · `GravityGravityForceRandomSpread` (C#, Go) · `gravity_gravity_force_random_spread` (Rust, C++)                                                   | `number` \| `null`                                   |          | Force Random Spread [range 0..1000].                                                                                                                                                                                                                                                                                                                                                        |
| `gridGridColor` (TypeScript, WebAssembly, Java, Python) · `GridGridColor` (C#, Go) · `grid_grid_color` (Rust, C++)                                                                                                           | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                                                                                                                                                                                                                                                                                                                                      |
| `gridGridHeight` (TypeScript, WebAssembly, Java, Python) · `GridGridHeight` (C#, Go) · `grid_grid_height` (Rust, C++)                                                                                                        | `number` \| `null`                                   |          | Height [range 0..20000].                                                                                                                                                                                                                                                                                                                                                                    |
| `gridGridParticleRadius` (TypeScript, WebAssembly, Java, Python) · `GridGridParticleRadius` (C#, Go) · `grid_grid_particle_radius` (Rust, C++)                                                                               | `number` \| `null`                                   |          | Particle Radius [range 0..500].                                                                                                                                                                                                                                                                                                                                                             |
| `gridGridPosition` (TypeScript, WebAssembly, Java, Python) · `GridGridPosition` (C#, Go) · `grid_grid_position` (Rust, C++)                                                                                                  | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                                                                                                                                                                                                                                                                                                                                                   |
| `gridGridWidth` (TypeScript, WebAssembly, Java, Python) · `GridGridWidth` (C#, Go) · `grid_grid_width` (Rust, C++)                                                                                                           | `number` \| `null`                                   |          | Width [range 0..20000].                                                                                                                                                                                                                                                                                                                                                                     |
| `gridParticlesAcross` (TypeScript, WebAssembly, Java, Python) · `GridParticlesAcross` (C#, Go) · `grid_particles_across` (Rust, C++)                                                                                         | `number` \| `null`                                   |          | Particles Across [range 0..1000].                                                                                                                                                                                                                                                                                                                                                           |
| `gridParticlesDown` (TypeScript, WebAssembly, Java, Python) · `GridParticlesDown` (C#, Go) · `grid_particles_down` (Rust, C++)                                                                                               | `number` \| `null`                                   |          | Particles Down [range 0..1000].                                                                                                                                                                                                                                                                                                                                                             |
| `layerExploderExplodeLayer` (TypeScript, WebAssembly, Java, Python) · `LayerExploderExplodeLayer` (C#, Go) · `layer_exploder_explode_layer` (Rust, C++)                                                                      | `integer` \| `null`                                  |          | Explode Layer.                                                                                                                                                                                                                                                                                                                                                                              |
| `layerExploderRadiusOfNewParticles` (TypeScript, WebAssembly, Java, Python) · `LayerExploderRadiusOfNewParticles` (C#, Go) · `layer_exploder_radius_of_new_particles` (Rust, C++)                                            | `number` \| `null`                                   |          | Radius of New Particles [range 0..500].                                                                                                                                                                                                                                                                                                                                                     |
| `layerExploderVelocityDispersion` (TypeScript, WebAssembly, Java, Python) · `LayerExploderVelocityDispersion` (C#, Go) · `layer_exploder_velocity_dispersion` (Rust, C++)                                                    | `number` \| `null`                                   |          | Velocity Dispersion [range 0..5000].                                                                                                                                                                                                                                                                                                                                                        |
| `layerMapAffectsAgeFeather` (TypeScript, WebAssembly, Java, Python) · `LayerMapAffectsAgeFeather` (C#, Go) · `layer_map_affects_age_feather` (Rust, C++)                                                                     | `number` \| `null`                                   |          | Age Feather [range 0..1000].                                                                                                                                                                                                                                                                                                                                                                |
| `layerMapAffectsCharacters` (TypeScript, WebAssembly, Java, Python) · `LayerMapAffectsCharacters` (C#, Go) · `layer_map_affects_characters` (Rust, C++)                                                                      | `string` \| `null`                                   |          | Characters.                                                                                                                                                                                                                                                                                                                                                                                 |
| `layerMapAffectsOlderYoungerThan` (TypeScript, WebAssembly, Java, Python) · `LayerMapAffectsOlderYoungerThan` (C#, Go) · `layer_map_affects_older_younger_than` (Rust, C++)                                                  | `number` \| `null`                                   |          | Older/Younger than [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                     |
| `layerMapAffectsParticlesFrom` (TypeScript, WebAssembly, Java, Python) · `LayerMapAffectsParticlesFrom` (C#, Go) · `layer_map_affects_particles_from` (Rust, C++)                                                            | `integer` \| `null`                                  |          | Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).                                                                                                                                                                                                                            |
| `layerMapAffectsSelectionMap` (TypeScript, WebAssembly, Java, Python) · `LayerMapAffectsSelectionMap` (C#, Go) · `layer_map_affects_selection_map` (Rust, C++)                                                               | `integer` \| `null`                                  |          | Selection Map.                                                                                                                                                                                                                                                                                                                                                                              |
| `layerMapLayerMapLayer` (TypeScript, WebAssembly, Java, Python) · `LayerMapLayerMapLayer` (C#, Go) · `layer_map_layer_map_layer` (Rust, C++)                                                                                 | `integer` \| `null`                                  |          | Use Layer.                                                                                                                                                                                                                                                                                                                                                                                  |
| `layerMapTimeOffset` (TypeScript, WebAssembly, Java, Python) · `LayerMapTimeOffset` (C#, Go) · `layer_map_time_offset` (Rust, C++)                                                                                           | `number` \| `null`                                   |          | Time Offset [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                            |
| `layerMapTimeOffsetType` (TypeScript, WebAssembly, Java, Python) · `LayerMapTimeOffsetType` (C#, Go) · `layer_map_time_offset_type` (Rust, C++)                                                                              | `integer` \| `null`                                  |          | Time Offset Type (0: Relative, 1: Absolute, 2: Relative Random, 3: Absolute Random).                                                                                                                                                                                                                                                                                                        |
| `optionsAutoOrientRotation` (TypeScript, WebAssembly, Java, Python) · `OptionsAutoOrientRotation` (C#, Go) · `options_auto_orient_rotation` (Rust, C++)                                                                      | `boolean` \| `null`                                  |          | Auto-Orient Rotation.                                                                                                                                                                                                                                                                                                                                                                       |
| `optionsCannonText` (TypeScript, WebAssembly, Java, Python) · `OptionsCannonText` (C#, Go) · `options_cannon_text` (Rust, C++)                                                                                               | `string` \| `null`                                   |          | Cannon Text.                                                                                                                                                                                                                                                                                                                                                                                |
| `optionsGridText` (TypeScript, WebAssembly, Java, Python) · `OptionsGridText` (C#, Go) · `options_grid_text` (Rust, C++)                                                                                                     | `string` \| `null`                                   |          | Grid Text.                                                                                                                                                                                                                                                                                                                                                                                  |
| `particleExploderAffectsAgeFeather` (TypeScript, WebAssembly, Java, Python) · `ParticleExploderAffectsAgeFeather` (C#, Go) · `particle_exploder_affects_age_feather` (Rust, C++)                                             | `number` \| `null`                                   |          | Age Feather [range 0..1000].                                                                                                                                                                                                                                                                                                                                                                |
| `particleExploderAffectsCharacters` (TypeScript, WebAssembly, Java, Python) · `ParticleExploderAffectsCharacters` (C#, Go) · `particle_exploder_affects_characters` (Rust, C++)                                              | `string` \| `null`                                   |          | Characters.                                                                                                                                                                                                                                                                                                                                                                                 |
| `particleExploderAffectsOlderYoungerThan` (TypeScript, WebAssembly, Java, Python) · `ParticleExploderAffectsOlderYoungerThan` (C#, Go) · `particle_exploder_affects_older_younger_than` (Rust, C++)                          | `number` \| `null`                                   |          | Older/Younger than [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                     |
| `particleExploderAffectsParticlesFrom` (TypeScript, WebAssembly, Java, Python) · `ParticleExploderAffectsParticlesFrom` (C#, Go) · `particle_exploder_affects_particles_from` (Rust, C++)                                    | `integer` \| `null`                                  |          | Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).                                                                                                                                                                                                                            |
| `particleExploderAffectsSelectionMap` (TypeScript, WebAssembly, Java, Python) · `ParticleExploderAffectsSelectionMap` (C#, Go) · `particle_exploder_affects_selection_map` (Rust, C++)                                       | `integer` \| `null`                                  |          | Selection Map.                                                                                                                                                                                                                                                                                                                                                                              |
| `particleExploderRadiusOfNewParticles` (TypeScript, WebAssembly, Java, Python) · `ParticleExploderRadiusOfNewParticles` (C#, Go) · `particle_exploder_radius_of_new_particles` (Rust, C++)                                   | `number` \| `null`                                   |          | Radius of New Particles [range 0..500].                                                                                                                                                                                                                                                                                                                                                     |
| `particleExploderVelocityDispersion` (TypeScript, WebAssembly, Java, Python) · `ParticleExploderVelocityDispersion` (C#, Go) · `particle_exploder_velocity_dispersion` (Rust, C++)                                           | `number` \| `null`                                   |          | Velocity Dispersion [range 0..5000].                                                                                                                                                                                                                                                                                                                                                        |
| `persistentPropertyMapperAffectsAgeFeather` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperAffectsAgeFeather` (C#, Go) · `persistent_property_mapper_affects_age_feather` (Rust, C++)                    | `number` \| `null`                                   |          | Age Feather [range 0..1000].                                                                                                                                                                                                                                                                                                                                                                |
| `persistentPropertyMapperAffectsCharacters` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperAffectsCharacters` (C#, Go) · `persistent_property_mapper_affects_characters` (Rust, C++)                     | `string` \| `null`                                   |          | Characters.                                                                                                                                                                                                                                                                                                                                                                                 |
| `persistentPropertyMapperAffectsOlderYoungerThan` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperAffectsOlderYoungerThan` (C#, Go) · `persistent_property_mapper_affects_older_younger_than` (Rust, C++) | `number` \| `null`                                   |          | Older/Younger than [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                     |
| `persistentPropertyMapperAffectsParticlesFrom` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperAffectsParticlesFrom` (C#, Go) · `persistent_property_mapper_affects_particles_from` (Rust, C++)           | `integer` \| `null`                                  |          | Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).                                                                                                                                                                                                                            |
| `persistentPropertyMapperAffectsSelectionMap` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperAffectsSelectionMap` (C#, Go) · `persistent_property_mapper_affects_selection_map` (Rust, C++)              | `integer` \| `null`                                  |          | Selection Map.                                                                                                                                                                                                                                                                                                                                                                              |
| `persistentPropertyMapperBlueMax` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperBlueMax` (C#, Go) · `persistent_property_mapper_blue_max` (Rust, C++)                                                   | `number` \| `null`                                   |          | Max [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `persistentPropertyMapperBlueMin` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperBlueMin` (C#, Go) · `persistent_property_mapper_blue_min` (Rust, C++)                                                   | `number` \| `null`                                   |          | Min [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `persistentPropertyMapperGreenMax` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperGreenMax` (C#, Go) · `persistent_property_mapper_green_max` (Rust, C++)                                                | `number` \| `null`                                   |          | Max [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `persistentPropertyMapperGreenMin` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperGreenMin` (C#, Go) · `persistent_property_mapper_green_min` (Rust, C++)                                                | `number` \| `null`                                   |          | Min [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `persistentPropertyMapperMapBlueTo` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperMapBlueTo` (C#, Go) · `persistent_property_mapper_map_blue_to` (Rust, C++)                                            | `integer` \| `null`                                  |          | Map Blue To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).  |
| `persistentPropertyMapperMapGreenTo` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperMapGreenTo` (C#, Go) · `persistent_property_mapper_map_green_to` (Rust, C++)                                         | `integer` \| `null`                                  |          | Map Green To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed). |
| `persistentPropertyMapperMapRedTo` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperMapRedTo` (C#, Go) · `persistent_property_mapper_map_red_to` (Rust, C++)                                               | `integer` \| `null`                                  |          | Map Red To (0: None, 1: Red, 2: Green, 3: Blue, 4: Kinetic Friction, 5: Static Friction, 6: Angle, 7: Angular Velocity, 8: Torque, 9: Scale, 10: X Scale, 11: Y Scale, 12: X, 13: Y, 14: Gradient Velocity, 15: X Speed, 16: Y Speed, 17: Gradient Force, 18: X Force, 19: Y Force, 20: Opacity, 21: Mass, 22: Lifespan, 23: Character, 24: Font Size, 25: Time Offset, 26: Scale Speed).   |
| `persistentPropertyMapperRedMax` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperRedMax` (C#, Go) · `persistent_property_mapper_red_max` (Rust, C++)                                                      | `number` \| `null`                                   |          | Max [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `persistentPropertyMapperRedMin` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperRedMin` (C#, Go) · `persistent_property_mapper_red_min` (Rust, C++)                                                      | `number` \| `null`                                   |          | Min [range -10000..10000].                                                                                                                                                                                                                                                                                                                                                                  |
| `persistentPropertyMapperUseLayerAsMap` (TypeScript, WebAssembly, Java, Python) · `PersistentPropertyMapperUseLayerAsMap` (C#, Go) · `persistent_property_mapper_use_layer_as_map` (Rust, C++)                               | `integer` \| `null`                                  |          | Use Layer As Map.                                                                                                                                                                                                                                                                                                                                                                           |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                                                                                                     | `number` \| `null`                                   |          | Random Seed [range 0..10000].                                                                                                                                                                                                                                                                                                                                                               |
| `repelAffectsAgeFeather` (TypeScript, WebAssembly, Java, Python) · `RepelAffectsAgeFeather` (C#, Go) · `repel_affects_age_feather` (Rust, C++)                                                                               | `number` \| `null`                                   |          | Age Feather [range 0..1000].                                                                                                                                                                                                                                                                                                                                                                |
| `repelAffectsCharacters` (TypeScript, WebAssembly, Java, Python) · `RepelAffectsCharacters` (C#, Go) · `repel_affects_characters` (Rust, C++)                                                                                | `string` \| `null`                                   |          | Characters.                                                                                                                                                                                                                                                                                                                                                                                 |
| `repelAffectsOlderYoungerThan` (TypeScript, WebAssembly, Java, Python) · `RepelAffectsOlderYoungerThan` (C#, Go) · `repel_affects_older_younger_than` (Rust, C++)                                                            | `number` \| `null`                                   |          | Older/Younger than [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                     |
| `repelAffectsParticlesFrom` (TypeScript, WebAssembly, Java, Python) · `RepelAffectsParticlesFrom` (C#, Go) · `repel_affects_particles_from` (Rust, C++)                                                                      | `integer` \| `null`                                  |          | Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).                                                                                                                                                                                                                            |
| `repelAffectsSelectionMap` (TypeScript, WebAssembly, Java, Python) · `RepelAffectsSelectionMap` (C#, Go) · `repel_affects_selection_map` (Rust, C++)                                                                         | `integer` \| `null`                                  |          | Selection Map.                                                                                                                                                                                                                                                                                                                                                                              |
| `repelRepelForce` (TypeScript, WebAssembly, Java, Python) · `RepelRepelForce` (C#, Go) · `repel_repel_force` (Rust, C++)                                                                                                     | `number` \| `null`                                   |          | Force [range -100..100].                                                                                                                                                                                                                                                                                                                                                                    |
| `repelRepelForceRadius` (TypeScript, WebAssembly, Java, Python) · `RepelRepelForceRadius` (C#, Go) · `repel_repel_force_radius` (Rust, C++)                                                                                  | `number` \| `null`                                   |          | Force Radius [range 0..1000].                                                                                                                                                                                                                                                                                                                                                               |
| `repelRepellerAgeFeather` (TypeScript, WebAssembly, Java, Python) · `RepelRepellerAgeFeather` (C#, Go) · `repel_repeller_age_feather` (Rust, C++)                                                                            | `number` \| `null`                                   |          | Age Feather [range 0..1000].                                                                                                                                                                                                                                                                                                                                                                |
| `repelRepellerCharacters` (TypeScript, WebAssembly, Java, Python) · `RepelRepellerCharacters` (C#, Go) · `repel_repeller_characters` (Rust, C++)                                                                             | `string` \| `null`                                   |          | Characters.                                                                                                                                                                                                                                                                                                                                                                                 |
| `repelRepellerOlderYoungerThan` (TypeScript, WebAssembly, Java, Python) · `RepelRepellerOlderYoungerThan` (C#, Go) · `repel_repeller_older_younger_than` (Rust, C++)                                                         | `number` \| `null`                                   |          | Older/Younger than [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                     |
| `repelRepellerParticlesFrom` (TypeScript, WebAssembly, Java, Python) · `RepelRepellerParticlesFrom` (C#, Go) · `repel_repeller_particles_from` (Rust, C++)                                                                   | `integer` \| `null`                                  |          | Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).                                                                                                                                                                                                                            |
| `repelRepellerSelectionMap` (TypeScript, WebAssembly, Java, Python) · `RepelRepellerSelectionMap` (C#, Go) · `repel_repeller_selection_map` (Rust, C++)                                                                      | `integer` \| `null`                                  |          | Selection Map.                                                                                                                                                                                                                                                                                                                                                                              |
| `wallAffectsAgeFeather` (TypeScript, WebAssembly, Java, Python) · `WallAffectsAgeFeather` (C#, Go) · `wall_affects_age_feather` (Rust, C++)                                                                                  | `number` \| `null`                                   |          | Age Feather [range 0..1000].                                                                                                                                                                                                                                                                                                                                                                |
| `wallAffectsCharacters` (TypeScript, WebAssembly, Java, Python) · `WallAffectsCharacters` (C#, Go) · `wall_affects_characters` (Rust, C++)                                                                                   | `string` \| `null`                                   |          | Characters.                                                                                                                                                                                                                                                                                                                                                                                 |
| `wallAffectsOlderYoungerThan` (TypeScript, WebAssembly, Java, Python) · `WallAffectsOlderYoungerThan` (C#, Go) · `wall_affects_older_younger_than` (Rust, C++)                                                               | `number` \| `null`                                   |          | Older/Younger than [range -1000..1000].                                                                                                                                                                                                                                                                                                                                                     |
| `wallAffectsParticlesFrom` (TypeScript, WebAssembly, Java, Python) · `WallAffectsParticlesFrom` (C#, Go) · `wall_affects_particles_from` (Rust, C++)                                                                         | `integer` \| `null`                                  |          | Particles From (0: All, 1: Cannon, 2: Grid, 3: Layer Exploder, 4: Particle Exploder, 5: Grid & Layer Exploder, 6: Cannon & Grid, 7: Cannon & Particle Exploder).                                                                                                                                                                                                                            |
| `wallAffectsSelectionMap` (TypeScript, WebAssembly, Java, Python) · `WallAffectsSelectionMap` (C#, Go) · `wall_affects_selection_map` (Rust, C++)                                                                            | `integer` \| `null`                                  |          | Selection Map.                                                                                                                                                                                                                                                                                                                                                                              |
| `wallWallBoundary` (TypeScript, WebAssembly, Java, Python) · `WallWallBoundary` (C#, Go) · `wall_wall_boundary` (Rust, C++)                                                                                                  | `number` \| `null`                                   |          | Boundary.                                                                                                                                                                                                                                                                                                                                                                                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPixelScatter {#createPixelScatter}

Create a configured `Pixel Scatter` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createPixelScatter(scatter, rightTwist, leftTwist, transferMode);
```

```ts [WebAssembly]
const result = SimulationEffects.createPixelScatter(options);
```

```csharp [C#]
var result = SimulationEffects.CreatePixelScatter(scatter, rightTwist, leftTwist, transferMode);
```

```java [Java]
var result = SimulationEffects.createPixelScatter(scatter, rightTwist, leftTwist, transferMode);
```

```python [Python]
result = SimulationEffects.create_pixel_scatter(scatter, rightTwist, leftTwist, transferMode)
```

```go [Go]
result, _, err := client.SimulationEffects.CreatePixelScatter(ctx, options.CreatePixelScatterOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_pixel_scatter(CreatePixelScatterOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_pixel_scatter(scatter, right_twist, left_twist, transfer_mode);
```

:::

**Parameters** (the fields of `CreatePixelScatterOptions`)

| Name                                                                                                           | Type                | Required | Description                           |
| -------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------- |
| `leftTwist` (TypeScript, WebAssembly, Java, Python) · `LeftTwist` (C#, Go) · `left_twist` (Rust, C++)          | `number` \| `null`  |          | Left Twist.                           |
| `rightTwist` (TypeScript, WebAssembly, Java, Python) · `RightTwist` (C#, Go) · `right_twist` (Rust, C++)       | `number` \| `null`  |          | Right Twist.                          |
| `scatter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scatter` (C#, Go)                              | `number` \| `null`  |          | Scatter [range 0..1000].              |
| `transferMode` (TypeScript, WebAssembly, Java, Python) · `TransferMode` (C#, Go) · `transfer_mode` (Rust, C++) | `integer` \| `null` |          | Transfer Mode (0: Composite, 1: Add). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPixelShatter {#createPixelShatter}

Create a configured `Pixel Shatter` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createPixelShatter(
    force,
    gravity,
    spinning,
    forceCenter,
    directionRandomness,
    speedRandomness,
    gridSpacing,
    object,
    enableDepthSort,
    startTime
);
```

```ts [WebAssembly]
const result = SimulationEffects.createPixelShatter(options);
```

```csharp [C#]
var result = SimulationEffects.CreatePixelShatter(force, gravity, spinning, forceCenter, directionRandomness, speedRandomness, gridSpacing, object, enableDepthSort, startTime);
```

```java [Java]
var result = SimulationEffects.createPixelShatter(force, gravity, spinning, forceCenter, directionRandomness, speedRandomness, gridSpacing, object, enableDepthSort, startTime);
```

```python [Python]
result = SimulationEffects.create_pixel_shatter(force, gravity, spinning, forceCenter, directionRandomness, speedRandomness, gridSpacing, object, enableDepthSort, startTime)
```

```go [Go]
result, _, err := client.SimulationEffects.CreatePixelShatter(ctx, options.CreatePixelShatterOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_pixel_shatter(CreatePixelShatterOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_pixel_shatter(force, gravity, spinning, force_center, direction_randomness, speed_randomness, grid_spacing, object, enable_depth_sort, start_time);
```

:::

**Parameters** (the fields of `CreatePixelShatterOptions`)

| Name                                                                                                                                | Type                                                 | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------ |
| `directionRandomness` (TypeScript, WebAssembly, Java, Python) · `DirectionRandomness` (C#, Go) · `direction_randomness` (Rust, C++) | `number` \| `null`                                   |          | Direction Randomness [range 0..100].                                     |
| `enableDepthSort` (TypeScript, WebAssembly, Java, Python) · `EnableDepthSort` (C#, Go) · `enable_depth_sort` (Rust, C++)            | `boolean` \| `null`                                  |          | Enable Depth Sort.                                                       |
| `force` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Force` (C#, Go)                                                       | `number` \| `null`                                   |          | Force [range -1000..1000].                                               |
| `forceCenter` (TypeScript, WebAssembly, Java, Python) · `ForceCenter` (C#, Go) · `force_center` (Rust, C++)                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Force Center.                                                            |
| `gravity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gravity` (C#, Go)                                                   | `number` \| `null`                                   |          | Gravity [range -20..20].                                                 |
| `gridSpacing` (TypeScript, WebAssembly, Java, Python) · `GridSpacing` (C#, Go) · `grid_spacing` (Rust, C++)                         | `number` \| `null`                                   |          | Grid Spacing [range 1..500].                                             |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                     | `integer` \| `null`                                  |          | Object (0: Polygon, 1: Textured Polygon, 2: Square, 3: Textured Square). |
| `speedRandomness` (TypeScript, WebAssembly, Java, Python) · `SpeedRandomness` (C#, Go) · `speed_randomness` (Rust, C++)             | `number` \| `null`                                   |          | Speed Randomness [range 0..100].                                         |
| `spinning` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Spinning` (C#, Go)                                                 | `number` \| `null`                                   |          | Spinning.                                                                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                               | `number` \| `null`                                   |          | Start Time (sec) [range -1000..1000].                                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRainfall {#createRainfall}

Create a configured `Rainfall` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createRainfall(
    drops,
    size,
    sceneDepth,
    speed,
    wind,
    windVariation,
    spread,
    color,
    opacity,
    backgroundReflectionInfluence,
    backgroundReflectionSpreadWidth,
    backgroundReflectionSpreadHeight,
    transferMode,
    compositeWithOriginal,
    extrasAppearance,
    extrasOffset,
    extrasGroundLevel,
    extrasEmbedDepth,
    extrasRandomSeed
);
```

```ts [WebAssembly]
const result = SimulationEffects.createRainfall(options);
```

```csharp [C#]
var result = SimulationEffects.CreateRainfall(drops, size, sceneDepth, speed, wind, windVariation, spread, color, opacity, backgroundReflectionInfluence, backgroundReflectionSpreadWidth, backgroundReflectionSpreadHeight, transferMode, compositeWithOriginal, extrasAppearance, extrasOffset, extrasGroundLevel, extrasEmbedDepth, extrasRandomSeed);
```

```java [Java]
var result = SimulationEffects.createRainfall(drops, size, sceneDepth, speed, wind, windVariation, spread, color, opacity, backgroundReflectionInfluence, backgroundReflectionSpreadWidth, backgroundReflectionSpreadHeight, transferMode, compositeWithOriginal, extrasAppearance, extrasOffset, extrasGroundLevel, extrasEmbedDepth, extrasRandomSeed);
```

```python [Python]
result = SimulationEffects.create_rainfall(drops, size, sceneDepth, speed, wind, windVariation, spread, color, opacity, backgroundReflectionInfluence, backgroundReflectionSpreadWidth, backgroundReflectionSpreadHeight, transferMode, compositeWithOriginal, extrasAppearance, extrasOffset, extrasGroundLevel, extrasEmbedDepth, extrasRandomSeed)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateRainfall(ctx, options.CreateRainfallOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_rainfall(CreateRainfallOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_rainfall(drops, size, scene_depth, speed, wind, wind_variation, spread, color, opacity, background_reflection_influence, background_reflection_spread_width, background_reflection_spread_height, transfer_mode, composite_with_original, extras_appearance, extras_offset, extras_ground_level, extras_embed_depth, extras_random_seed);
```

:::

**Parameters** (the fields of `CreateRainfallOptions`)

| Name                                                                                                                                                                         | Type                                                 | Required | Description                                |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------ |
| `backgroundReflectionInfluence` (TypeScript, WebAssembly, Java, Python) · `BackgroundReflectionInfluence` (C#, Go) · `background_reflection_influence` (Rust, C++)           | `number` \| `null`                                   |          | Influence % [range 0..100].                |
| `backgroundReflectionSpreadHeight` (TypeScript, WebAssembly, Java, Python) · `BackgroundReflectionSpreadHeight` (C#, Go) · `background_reflection_spread_height` (Rust, C++) | `number` \| `null`                                   |          | Spread Height [range 0..1000].             |
| `backgroundReflectionSpreadWidth` (TypeScript, WebAssembly, Java, Python) · `BackgroundReflectionSpreadWidth` (C#, Go) · `background_reflection_spread_width` (Rust, C++)    | `number` \| `null`                                   |          | Spread Width [range 0..1000].              |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                                                                | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                     |
| `compositeWithOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeWithOriginal` (C#, Go) · `composite_with_original` (Rust, C++)                                   | `boolean` \| `null`                                  |          | Composite With Original.                   |
| `drops` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Drops` (C#, Go)                                                                                                | `number` \| `null`                                   |          | Drops [range 0..100000].                   |
| `extrasAppearance` (TypeScript, WebAssembly, Java, Python) · `ExtrasAppearance` (C#, Go) · `extras_appearance` (Rust, C++)                                                   | `integer` \| `null`                                  |          | Appearance (0: Refracting, 1: Soft Solid). |
| `extrasEmbedDepth` (TypeScript, WebAssembly, Java, Python) · `ExtrasEmbedDepth` (C#, Go) · `extras_embed_depth` (Rust, C++)                                                  | `number` \| `null`                                   |          | Embed Depth % [range 0..100].              |
| `extrasGroundLevel` (TypeScript, WebAssembly, Java, Python) · `ExtrasGroundLevel` (C#, Go) · `extras_ground_level` (Rust, C++)                                               | `number` \| `null`                                   |          | Ground Level % [range 0..100].             |
| `extrasOffset` (TypeScript, WebAssembly, Java, Python) · `ExtrasOffset` (C#, Go) · `extras_offset` (Rust, C++)                                                               | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset.                                    |
| `extrasRandomSeed` (TypeScript, WebAssembly, Java, Python) · `ExtrasRandomSeed` (C#, Go) · `extras_random_seed` (Rust, C++)                                                  | `number` \| `null`                                   |          | Random Seed [range 0..10000].              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                                                            | `number` \| `null`                                   |          | Opacity [range 0..100].                    |
| `sceneDepth` (TypeScript, WebAssembly, Java, Python) · `SceneDepth` (C#, Go) · `scene_depth` (Rust, C++)                                                                     | `number` \| `null`                                   |          | Scene Depth [range 0..20000].              |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                                                                                  | `number` \| `null`                                   |          | Size [range 0..50].                        |
| `speed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Speed` (C#, Go)                                                                                                | `number` \| `null`                                   |          | Speed [range 0..20000].                    |
| `spread` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Spread` (C#, Go)                                                                                              | `number` \| `null`                                   |          | Spread [range 0..1000].                    |
| `transferMode` (TypeScript, WebAssembly, Java, Python) · `TransferMode` (C#, Go) · `transfer_mode` (Rust, C++)                                                               | `integer` \| `null`                                  |          | Transfer Mode (0: Composite, 1: Lighten).  |
| `wind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Wind` (C#, Go)                                                                                                  | `number` \| `null`                                   |          | Wind [range -10000..10000].                |
| `windVariation` (TypeScript, WebAssembly, Java, Python) · `WindVariation` (C#, Go) · `wind_variation` (Rust, C++)                                                            | `number` \| `null`                                   |          | Variation % (Wind) [range 0..100].         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createShatter {#createShatter}

Create a configured `Shatter` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createShatter(
    view,
    render,
    shapePattern,
    shapeRepetitions,
    shapeDirection,
    shapeOrigin,
    shapeCustomShatterMap,
    shapeWhiteTilesFixed,
    shapeExtrusionDepth,
    force1Force1Position,
    force1Force1Depth,
    force1Force1Radius,
    force1Force1Strength,
    force2Force2Position,
    force2Force2Depth,
    force2Force2Radius,
    force2Force2Strength,
    physicsRotationSpeed,
    physicsTumbleAxis,
    physicsRandomness,
    physicsViscosity,
    physicsMassVariance,
    physicsGravity,
    physicsGravityDirection,
    physicsGravityInclination,
    gradientShatterThreshold,
    gradientGradientLayer,
    gradientInvertGradient,
    texturesColor,
    texturesOpacity,
    texturesFrontMode,
    texturesSideMode,
    texturesBackMode,
    texturesFrontLayer,
    texturesSideLayer,
    texturesBackLayer,
    cameraSystem,
    cameraPositionXRotation,
    cameraPositionYRotation,
    cameraPositionZRotation,
    cameraPositionXyPosition,
    cameraPositionCameraZ,
    cameraPositionFocalLength,
    cameraPositionTransformOrder,
    cornerPinsUpperLeftCorner,
    cornerPinsUpperRightCorner,
    cornerPinsLowerLeftCorner,
    cornerPinsLowerRightCorner,
    cornerPinsAutoFocalLength,
    cornerPinsFocalLength,
    lightingLightType,
    lightingLightIntensity,
    lightingLightColor,
    lightingLightPosition,
    lightingLightDepth,
    lightingAmbientLight,
    materialDiffuse,
    materialSpecular,
    materialHighlightSharpness,
    randomSeed
);
```

```ts [WebAssembly]
const result = SimulationEffects.createShatter(options);
```

```csharp [C#]
var result = SimulationEffects.CreateShatter(view, render, shapePattern, shapeRepetitions, shapeDirection, shapeOrigin, shapeCustomShatterMap, shapeWhiteTilesFixed, shapeExtrusionDepth, force1Force1Position, force1Force1Depth, force1Force1Radius, force1Force1Strength, force2Force2Position, force2Force2Depth, force2Force2Radius, force2Force2Strength, physicsRotationSpeed, physicsTumbleAxis, physicsRandomness, physicsViscosity, physicsMassVariance, physicsGravity, physicsGravityDirection, physicsGravityInclination, gradientShatterThreshold, gradientGradientLayer, gradientInvertGradient, texturesColor, texturesOpacity, texturesFrontMode, texturesSideMode, texturesBackMode, texturesFrontLayer, texturesSideLayer, texturesBackLayer, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness, randomSeed);
```

```java [Java]
var result = SimulationEffects.createShatter(view, render, shapePattern, shapeRepetitions, shapeDirection, shapeOrigin, shapeCustomShatterMap, shapeWhiteTilesFixed, shapeExtrusionDepth, force1Force1Position, force1Force1Depth, force1Force1Radius, force1Force1Strength, force2Force2Position, force2Force2Depth, force2Force2Radius, force2Force2Strength, physicsRotationSpeed, physicsTumbleAxis, physicsRandomness, physicsViscosity, physicsMassVariance, physicsGravity, physicsGravityDirection, physicsGravityInclination, gradientShatterThreshold, gradientGradientLayer, gradientInvertGradient, texturesColor, texturesOpacity, texturesFrontMode, texturesSideMode, texturesBackMode, texturesFrontLayer, texturesSideLayer, texturesBackLayer, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness, randomSeed);
```

```python [Python]
result = SimulationEffects.create_shatter(view, render, shapePattern, shapeRepetitions, shapeDirection, shapeOrigin, shapeCustomShatterMap, shapeWhiteTilesFixed, shapeExtrusionDepth, force1Force1Position, force1Force1Depth, force1Force1Radius, force1Force1Strength, force2Force2Position, force2Force2Depth, force2Force2Radius, force2Force2Strength, physicsRotationSpeed, physicsTumbleAxis, physicsRandomness, physicsViscosity, physicsMassVariance, physicsGravity, physicsGravityDirection, physicsGravityInclination, gradientShatterThreshold, gradientGradientLayer, gradientInvertGradient, texturesColor, texturesOpacity, texturesFrontMode, texturesSideMode, texturesBackMode, texturesFrontLayer, texturesSideLayer, texturesBackLayer, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness, randomSeed)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateShatter(ctx, options.CreateShatterOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_shatter(CreateShatterOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_shatter(view, render, shape_pattern, shape_repetitions, shape_direction, shape_origin, shape_custom_shatter_map, shape_white_tiles_fixed, shape_extrusion_depth, force1_force1_position, force1_force1_depth, force1_force1_radius, force1_force1_strength, force2_force2_position, force2_force2_depth, force2_force2_radius, force2_force2_strength, physics_rotation_speed, physics_tumble_axis, physics_randomness, physics_viscosity, physics_mass_variance, physics_gravity, physics_gravity_direction, physics_gravity_inclination, gradient_shatter_threshold, gradient_gradient_layer, gradient_invert_gradient, textures_color, textures_opacity, textures_front_mode, textures_side_mode, textures_back_mode, textures_front_layer, textures_side_layer, textures_back_layer, camera_system, camera_position_x_rotation, camera_position_y_rotation, camera_position_z_rotation, camera_position_xy_position, camera_position_camera_z, camera_position_focal_length, camera_position_transform_order, corner_pins_upper_left_corner, corner_pins_upper_right_corner, corner_pins_lower_left_corner, corner_pins_lower_right_corner, corner_pins_auto_focal_length, corner_pins_focal_length, lighting_light_type, lighting_light_intensity, lighting_light_color, lighting_light_position, lighting_light_depth, lighting_ambient_light, material_diffuse, material_specular, material_highlight_sharpness, random_seed);
```

:::

**Parameters** (the fields of `CreateShatterOptions`)

| Name                                                                                                                                                             | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cameraPositionCameraZ` (TypeScript, WebAssembly, Java, Python) · `CameraPositionCameraZ` (C#, Go) · `camera_position_camera_z` (Rust, C++)                      | `number` \| `null`                                   |          | Z Position [range 0.05..10].                                                                                                                                                                                                                                                                                                    |
| `cameraPositionFocalLength` (TypeScript, WebAssembly, Java, Python) · `CameraPositionFocalLength` (C#, Go) · `camera_position_focal_length` (Rust, C++)          | `number` \| `null`                                   |          | Focal Length [range 1..500].                                                                                                                                                                                                                                                                                                    |
| `cameraPositionTransformOrder` (TypeScript, WebAssembly, Java, Python) · `CameraPositionTransformOrder` (C#, Go) · `camera_position_transform_order` (Rust, C++) | `integer` \| `null`                                  |          | Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX). |
| `cameraPositionXRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionXRotation` (C#, Go) · `camera_position_x_rotation` (Rust, C++)                | `number` \| `null`                                   |          | X Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraPositionXyPosition` (TypeScript, WebAssembly, Java, Python) · `CameraPositionXyPosition` (C#, Go) · `camera_position_xy_position` (Rust, C++)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | X, Y Position.                                                                                                                                                                                                                                                                                                                  |
| `cameraPositionYRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionYRotation` (C#, Go) · `camera_position_y_rotation` (Rust, C++)                | `number` \| `null`                                   |          | Y Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraPositionZRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionZRotation` (C#, Go) · `camera_position_z_rotation` (Rust, C++)                | `number` \| `null`                                   |          | Z Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraSystem` (TypeScript, WebAssembly, Java, Python) · `CameraSystem` (C#, Go) · `camera_system` (Rust, C++)                                                   | `integer` \| `null`                                  |          | Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).                                                                                                                                                                                                                                                             |
| `cornerPinsAutoFocalLength` (TypeScript, WebAssembly, Java, Python) · `CornerPinsAutoFocalLength` (C#, Go) · `corner_pins_auto_focal_length` (Rust, C++)         | `boolean` \| `null`                                  |          | Auto Focal Length.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsFocalLength` (TypeScript, WebAssembly, Java, Python) · `CornerPinsFocalLength` (C#, Go) · `corner_pins_focal_length` (Rust, C++)                      | `number` \| `null`                                   |          | Focal Length [range 1..500].                                                                                                                                                                                                                                                                                                    |
| `cornerPinsLowerLeftCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsLowerLeftCorner` (C#, Go) · `corner_pins_lower_left_corner` (Rust, C++)         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Lower Left Corner.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsLowerRightCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsLowerRightCorner` (C#, Go) · `corner_pins_lower_right_corner` (Rust, C++)      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Lower Right Corner.                                                                                                                                                                                                                                                                                                             |
| `cornerPinsUpperLeftCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsUpperLeftCorner` (C#, Go) · `corner_pins_upper_left_corner` (Rust, C++)         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Upper Left Corner.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsUpperRightCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsUpperRightCorner` (C#, Go) · `corner_pins_upper_right_corner` (Rust, C++)      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Upper Right Corner.                                                                                                                                                                                                                                                                                                             |
| `force1Force1Depth` (TypeScript, WebAssembly, Java, Python) · `Force1Force1Depth` (C#, Go) · `force1_force1_depth` (Rust, C++)                                   | `number` \| `null`                                   |          | Depth [range -1..1].                                                                                                                                                                                                                                                                                                            |
| `force1Force1Position` (TypeScript, WebAssembly, Java, Python) · `Force1Force1Position` (C#, Go) · `force1_force1_position` (Rust, C++)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                                                                                                                                                                                                                                                                                       |
| `force1Force1Radius` (TypeScript, WebAssembly, Java, Python) · `Force1Force1Radius` (C#, Go) · `force1_force1_radius` (Rust, C++)                                | `number` \| `null`                                   |          | Radius [range 0..4].                                                                                                                                                                                                                                                                                                            |
| `force1Force1Strength` (TypeScript, WebAssembly, Java, Python) · `Force1Force1Strength` (C#, Go) · `force1_force1_strength` (Rust, C++)                          | `number` \| `null`                                   |          | Strength [range -20..20].                                                                                                                                                                                                                                                                                                       |
| `force2Force2Depth` (TypeScript, WebAssembly, Java, Python) · `Force2Force2Depth` (C#, Go) · `force2_force2_depth` (Rust, C++)                                   | `number` \| `null`                                   |          | Depth [range -1..1].                                                                                                                                                                                                                                                                                                            |
| `force2Force2Position` (TypeScript, WebAssembly, Java, Python) · `Force2Force2Position` (C#, Go) · `force2_force2_position` (Rust, C++)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                                                                                                                                                                                                                                                                                       |
| `force2Force2Radius` (TypeScript, WebAssembly, Java, Python) · `Force2Force2Radius` (C#, Go) · `force2_force2_radius` (Rust, C++)                                | `number` \| `null`                                   |          | Radius [range 0..4].                                                                                                                                                                                                                                                                                                            |
| `force2Force2Strength` (TypeScript, WebAssembly, Java, Python) · `Force2Force2Strength` (C#, Go) · `force2_force2_strength` (Rust, C++)                          | `number` \| `null`                                   |          | Strength [range -20..20].                                                                                                                                                                                                                                                                                                       |
| `gradientGradientLayer` (TypeScript, WebAssembly, Java, Python) · `GradientGradientLayer` (C#, Go) · `gradient_gradient_layer` (Rust, C++)                       | `integer` \| `null`                                  |          | Gradient Layer.                                                                                                                                                                                                                                                                                                                 |
| `gradientInvertGradient` (TypeScript, WebAssembly, Java, Python) · `GradientInvertGradient` (C#, Go) · `gradient_invert_gradient` (Rust, C++)                    | `boolean` \| `null`                                  |          | Invert Gradient.                                                                                                                                                                                                                                                                                                                |
| `gradientShatterThreshold` (TypeScript, WebAssembly, Java, Python) · `GradientShatterThreshold` (C#, Go) · `gradient_shatter_threshold` (Rust, C++)              | `number` \| `null`                                   |          | Shatter Threshold [range 0..100].                                                                                                                                                                                                                                                                                               |
| `lightingAmbientLight` (TypeScript, WebAssembly, Java, Python) · `LightingAmbientLight` (C#, Go) · `lighting_ambient_light` (Rust, C++)                          | `number` \| `null`                                   |          | Ambient Light [range 0..2].                                                                                                                                                                                                                                                                                                     |
| `lightingLightColor` (TypeScript, WebAssembly, Java, Python) · `LightingLightColor` (C#, Go) · `lighting_light_color` (Rust, C++)                                | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                                                                                                                                                                                                                                                                    |
| `lightingLightDepth` (TypeScript, WebAssembly, Java, Python) · `LightingLightDepth` (C#, Go) · `lighting_light_depth` (Rust, C++)                                | `number` \| `null`                                   |          | Light Depth [range -10..10].                                                                                                                                                                                                                                                                                                    |
| `lightingLightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightingLightIntensity` (C#, Go) · `lighting_light_intensity` (Rust, C++)                    | `number` \| `null`                                   |          | Light Intensity [range 0..4].                                                                                                                                                                                                                                                                                                   |
| `lightingLightPosition` (TypeScript, WebAssembly, Java, Python) · `LightingLightPosition` (C#, Go) · `lighting_light_position` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                                                                                                                                                                                                                                                                                                 |
| `lightingLightType` (TypeScript, WebAssembly, Java, Python) · `LightingLightType` (C#, Go) · `lighting_light_type` (Rust, C++)                                   | `integer` \| `null`                                  |          | Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).                                                                                                                                                                                                                                                           |
| `materialDiffuse` (TypeScript, WebAssembly, Java, Python) · `MaterialDiffuse` (C#, Go) · `material_diffuse` (Rust, C++)                                          | `number` \| `null`                                   |          | Diffuse Reflection [range 0..2].                                                                                                                                                                                                                                                                                                |
| `materialHighlightSharpness` (TypeScript, WebAssembly, Java, Python) · `MaterialHighlightSharpness` (C#, Go) · `material_highlight_sharpness` (Rust, C++)        | `number` \| `null`                                   |          | Highlight Sharpness [range 1..100].                                                                                                                                                                                                                                                                                             |
| `materialSpecular` (TypeScript, WebAssembly, Java, Python) · `MaterialSpecular` (C#, Go) · `material_specular` (Rust, C++)                                       | `number` \| `null`                                   |          | Specular Reflection [range 0..2].                                                                                                                                                                                                                                                                                               |
| `physicsGravity` (TypeScript, WebAssembly, Java, Python) · `PhysicsGravity` (C#, Go) · `physics_gravity` (Rust, C++)                                             | `number` \| `null`                                   |          | Gravity [range 0..100].                                                                                                                                                                                                                                                                                                         |
| `physicsGravityDirection` (TypeScript, WebAssembly, Java, Python) · `PhysicsGravityDirection` (C#, Go) · `physics_gravity_direction` (Rust, C++)                 | `number` \| `null`                                   |          | Gravity Direction.                                                                                                                                                                                                                                                                                                              |
| `physicsGravityInclination` (TypeScript, WebAssembly, Java, Python) · `PhysicsGravityInclination` (C#, Go) · `physics_gravity_inclination` (Rust, C++)           | `number` \| `null`                                   |          | Gravity Inclination [range -90..90].                                                                                                                                                                                                                                                                                            |
| `physicsMassVariance` (TypeScript, WebAssembly, Java, Python) · `PhysicsMassVariance` (C#, Go) · `physics_mass_variance` (Rust, C++)                             | `number` \| `null`                                   |          | Mass Variance [range 0..100].                                                                                                                                                                                                                                                                                                   |
| `physicsRandomness` (TypeScript, WebAssembly, Java, Python) · `PhysicsRandomness` (C#, Go) · `physics_randomness` (Rust, C++)                                    | `number` \| `null`                                   |          | Randomness [range 0..1].                                                                                                                                                                                                                                                                                                        |
| `physicsRotationSpeed` (TypeScript, WebAssembly, Java, Python) · `PhysicsRotationSpeed` (C#, Go) · `physics_rotation_speed` (Rust, C++)                          | `number` \| `null`                                   |          | Rotation Speed [range 0..5].                                                                                                                                                                                                                                                                                                    |
| `physicsTumbleAxis` (TypeScript, WebAssembly, Java, Python) · `PhysicsTumbleAxis` (C#, Go) · `physics_tumble_axis` (Rust, C++)                                   | `integer` \| `null`                                  |          | Tumble Axis (0: Free, 1: None, 2: X, 3: Y, 4: Z, 5: XY, 6: XZ, 7: YZ).                                                                                                                                                                                                                                                          |
| `physicsViscosity` (TypeScript, WebAssembly, Java, Python) · `PhysicsViscosity` (C#, Go) · `physics_viscosity` (Rust, C++)                                       | `number` \| `null`                                   |          | Viscosity [range 0..1].                                                                                                                                                                                                                                                                                                         |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                                         | `number` \| `null`                                   |          | Random Seed [range 0..10000].                                                                                                                                                                                                                                                                                                   |
| `render` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Render` (C#, Go)                                                                                  | `integer` \| `null`                                  |          | Render (0: All, 1: Layer, 2: Pieces).                                                                                                                                                                                                                                                                                           |
| `shapeCustomShatterMap` (TypeScript, WebAssembly, Java, Python) · `ShapeCustomShatterMap` (C#, Go) · `shape_custom_shatter_map` (Rust, C++)                      | `integer` \| `null`                                  |          | Custom Shatter Map.                                                                                                                                                                                                                                                                                                             |
| `shapeDirection` (TypeScript, WebAssembly, Java, Python) · `ShapeDirection` (C#, Go) · `shape_direction` (Rust, C++)                                             | `number` \| `null`                                   |          | Direction.                                                                                                                                                                                                                                                                                                                      |
| `shapeExtrusionDepth` (TypeScript, WebAssembly, Java, Python) · `ShapeExtrusionDepth` (C#, Go) · `shape_extrusion_depth` (Rust, C++)                             | `number` \| `null`                                   |          | Extrusion Depth [range 0..1].                                                                                                                                                                                                                                                                                                   |
| `shapeOrigin` (TypeScript, WebAssembly, Java, Python) · `ShapeOrigin` (C#, Go) · `shape_origin` (Rust, C++)                                                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Origin.                                                                                                                                                                                                                                                                                                                         |
| `shapePattern` (TypeScript, WebAssembly, Java, Python) · `ShapePattern` (C#, Go) · `shape_pattern` (Rust, C++)                                                   | `integer` \| `null`                                  |          | Pattern (0: Bricks, 1: Glass, 2: Hexagons, 3: Squares, 4: Triangles, 5: Custom).                                                                                                                                                                                                                                                |
| `shapeRepetitions` (TypeScript, WebAssembly, Java, Python) · `ShapeRepetitions` (C#, Go) · `shape_repetitions` (Rust, C++)                                       | `number` \| `null`                                   |          | Repetitions [range 1..500].                                                                                                                                                                                                                                                                                                     |
| `shapeWhiteTilesFixed` (TypeScript, WebAssembly, Java, Python) · `ShapeWhiteTilesFixed` (C#, Go) · `shape_white_tiles_fixed` (Rust, C++)                         | `boolean` \| `null`                                  |          | White Tiles Fixed.                                                                                                                                                                                                                                                                                                              |
| `texturesBackLayer` (TypeScript, WebAssembly, Java, Python) · `TexturesBackLayer` (C#, Go) · `textures_back_layer` (Rust, C++)                                   | `integer` \| `null`                                  |          | Back Layer.                                                                                                                                                                                                                                                                                                                     |
| `texturesBackMode` (TypeScript, WebAssembly, Java, Python) · `TexturesBackMode` (C#, Go) · `textures_back_mode` (Rust, C++)                                      | `integer` \| `null`                                  |          | Back Mode (0: Color, 1: Layer, 2: Tinted Layer).                                                                                                                                                                                                                                                                                |
| `texturesColor` (TypeScript, WebAssembly, Java, Python) · `TexturesColor` (C#, Go) · `textures_color` (Rust, C++)                                                | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                                                                                                                                                                                                                                                                                                          |
| `texturesFrontLayer` (TypeScript, WebAssembly, Java, Python) · `TexturesFrontLayer` (C#, Go) · `textures_front_layer` (Rust, C++)                                | `integer` \| `null`                                  |          | Front Layer.                                                                                                                                                                                                                                                                                                                    |
| `texturesFrontMode` (TypeScript, WebAssembly, Java, Python) · `TexturesFrontMode` (C#, Go) · `textures_front_mode` (Rust, C++)                                   | `integer` \| `null`                                  |          | Front Mode (0: Color, 1: Layer, 2: Tinted Layer).                                                                                                                                                                                                                                                                               |
| `texturesOpacity` (TypeScript, WebAssembly, Java, Python) · `TexturesOpacity` (C#, Go) · `textures_opacity` (Rust, C++)                                          | `number` \| `null`                                   |          | Opacity [range 0..1].                                                                                                                                                                                                                                                                                                           |
| `texturesSideLayer` (TypeScript, WebAssembly, Java, Python) · `TexturesSideLayer` (C#, Go) · `textures_side_layer` (Rust, C++)                                   | `integer` \| `null`                                  |          | Side Layer.                                                                                                                                                                                                                                                                                                                     |
| `texturesSideMode` (TypeScript, WebAssembly, Java, Python) · `TexturesSideMode` (C#, Go) · `textures_side_mode` (Rust, C++)                                      | `integer` \| `null`                                  |          | Side Mode (0: Color, 1: Layer, 2: Tinted Layer).                                                                                                                                                                                                                                                                                |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                                                      | `integer` \| `null`                                  |          | View (0: Rendered, 1: Wireframe Front View, 2: Wireframe, 3: Wireframe Front View + Forces, 4: Wireframe + Forces).                                                                                                                                                                                                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSnowfall {#createSnowfall}

Create a configured `Snowfall` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createSnowfall(
    flakes,
    size,
    sizeVariation,
    sceneDepth,
    speed,
    speedVariation,
    wind,
    windVariation,
    spread,
    wiggleWiggleAmount,
    wiggleWiggleAmountVariation,
    wiggleWiggleFrequency,
    wiggleWiggleFrequencyVariation,
    wiggleStochasticWiggle,
    wiggleFlakeFlatness,
    color,
    opacity,
    backgroundIlluminationInfluence,
    backgroundIlluminationSpreadWidth,
    backgroundIlluminationSpreadHeight,
    transferMode,
    compositeWithOriginal,
    extrasOffset,
    extrasGroundLevel,
    extrasEmbedDepth,
    extrasRandomSeed
);
```

```ts [WebAssembly]
const result = SimulationEffects.createSnowfall(options);
```

```csharp [C#]
var result = SimulationEffects.CreateSnowfall(flakes, size, sizeVariation, sceneDepth, speed, speedVariation, wind, windVariation, spread, wiggleWiggleAmount, wiggleWiggleAmountVariation, wiggleWiggleFrequency, wiggleWiggleFrequencyVariation, wiggleStochasticWiggle, wiggleFlakeFlatness, color, opacity, backgroundIlluminationInfluence, backgroundIlluminationSpreadWidth, backgroundIlluminationSpreadHeight, transferMode, compositeWithOriginal, extrasOffset, extrasGroundLevel, extrasEmbedDepth, extrasRandomSeed);
```

```java [Java]
var result = SimulationEffects.createSnowfall(flakes, size, sizeVariation, sceneDepth, speed, speedVariation, wind, windVariation, spread, wiggleWiggleAmount, wiggleWiggleAmountVariation, wiggleWiggleFrequency, wiggleWiggleFrequencyVariation, wiggleStochasticWiggle, wiggleFlakeFlatness, color, opacity, backgroundIlluminationInfluence, backgroundIlluminationSpreadWidth, backgroundIlluminationSpreadHeight, transferMode, compositeWithOriginal, extrasOffset, extrasGroundLevel, extrasEmbedDepth, extrasRandomSeed);
```

```python [Python]
result = SimulationEffects.create_snowfall(flakes, size, sizeVariation, sceneDepth, speed, speedVariation, wind, windVariation, spread, wiggleWiggleAmount, wiggleWiggleAmountVariation, wiggleWiggleFrequency, wiggleWiggleFrequencyVariation, wiggleStochasticWiggle, wiggleFlakeFlatness, color, opacity, backgroundIlluminationInfluence, backgroundIlluminationSpreadWidth, backgroundIlluminationSpreadHeight, transferMode, compositeWithOriginal, extrasOffset, extrasGroundLevel, extrasEmbedDepth, extrasRandomSeed)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateSnowfall(ctx, options.CreateSnowfallOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_snowfall(CreateSnowfallOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_snowfall(flakes, size, size_variation, scene_depth, speed, speed_variation, wind, wind_variation, spread, wiggle_wiggle_amount, wiggle_wiggle_amount_variation, wiggle_wiggle_frequency, wiggle_wiggle_frequency_variation, wiggle_stochastic_wiggle, wiggle_flake_flatness, color, opacity, background_illumination_influence, background_illumination_spread_width, background_illumination_spread_height, transfer_mode, composite_with_original, extras_offset, extras_ground_level, extras_embed_depth, extras_random_seed);
```

:::

**Parameters** (the fields of `CreateSnowfallOptions`)

| Name                                                                                                                                                                               | Type                                                 | Required | Description                               |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------- |
| `backgroundIlluminationInfluence` (TypeScript, WebAssembly, Java, Python) · `BackgroundIlluminationInfluence` (C#, Go) · `background_illumination_influence` (Rust, C++)           | `number` \| `null`                                   |          | Influence % [range 0..100].               |
| `backgroundIlluminationSpreadHeight` (TypeScript, WebAssembly, Java, Python) · `BackgroundIlluminationSpreadHeight` (C#, Go) · `background_illumination_spread_height` (Rust, C++) | `number` \| `null`                                   |          | Spread Height [range 0..1000].            |
| `backgroundIlluminationSpreadWidth` (TypeScript, WebAssembly, Java, Python) · `BackgroundIlluminationSpreadWidth` (C#, Go) · `background_illumination_spread_width` (Rust, C++)    | `number` \| `null`                                   |          | Spread Width [range 0..1000].             |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                                                                      | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                    |
| `compositeWithOriginal` (TypeScript, WebAssembly, Java, Python) · `CompositeWithOriginal` (C#, Go) · `composite_with_original` (Rust, C++)                                         | `boolean` \| `null`                                  |          | Composite With Original.                  |
| `extrasEmbedDepth` (TypeScript, WebAssembly, Java, Python) · `ExtrasEmbedDepth` (C#, Go) · `extras_embed_depth` (Rust, C++)                                                        | `number` \| `null`                                   |          | Embed Depth % [range 0..100].             |
| `extrasGroundLevel` (TypeScript, WebAssembly, Java, Python) · `ExtrasGroundLevel` (C#, Go) · `extras_ground_level` (Rust, C++)                                                     | `number` \| `null`                                   |          | Ground Level % [range 0..100].            |
| `extrasOffset` (TypeScript, WebAssembly, Java, Python) · `ExtrasOffset` (C#, Go) · `extras_offset` (Rust, C++)                                                                     | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset.                                   |
| `extrasRandomSeed` (TypeScript, WebAssembly, Java, Python) · `ExtrasRandomSeed` (C#, Go) · `extras_random_seed` (Rust, C++)                                                        | `number` \| `null`                                   |          | Random Seed [range 0..10000].             |
| `flakes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flakes` (C#, Go)                                                                                                    | `number` \| `null`                                   |          | Flakes [range 0..200000].                 |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                                                                  | `number` \| `null`                                   |          | Opacity [range 0..100].                   |
| `sceneDepth` (TypeScript, WebAssembly, Java, Python) · `SceneDepth` (C#, Go) · `scene_depth` (Rust, C++)                                                                           | `number` \| `null`                                   |          | Scene Depth [range 0..20000].             |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                                                                                        | `number` \| `null`                                   |          | Size [range 0..50].                       |
| `sizeVariation` (TypeScript, WebAssembly, Java, Python) · `SizeVariation` (C#, Go) · `size_variation` (Rust, C++)                                                                  | `number` \| `null`                                   |          | Variation % (Size) [range 0..100].        |
| `speed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Speed` (C#, Go)                                                                                                      | `number` \| `null`                                   |          | Speed [range 0..5000].                    |
| `speedVariation` (TypeScript, WebAssembly, Java, Python) · `SpeedVariation` (C#, Go) · `speed_variation` (Rust, C++)                                                               | `number` \| `null`                                   |          | Variation % (Speed) [range 0..100].       |
| `spread` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Spread` (C#, Go)                                                                                                    | `number` \| `null`                                   |          | Spread [range 0..1000].                   |
| `transferMode` (TypeScript, WebAssembly, Java, Python) · `TransferMode` (C#, Go) · `transfer_mode` (Rust, C++)                                                                     | `integer` \| `null`                                  |          | Transfer Mode (0: Composite, 1: Lighten). |
| `wiggleFlakeFlatness` (TypeScript, WebAssembly, Java, Python) · `WiggleFlakeFlatness` (C#, Go) · `wiggle_flake_flatness` (Rust, C++)                                               | `number` \| `null`                                   |          | Flake Flatness % [range 0..100].          |
| `wiggleStochasticWiggle` (TypeScript, WebAssembly, Java, Python) · `WiggleStochasticWiggle` (C#, Go) · `wiggle_stochastic_wiggle` (Rust, C++)                                      | `boolean` \| `null`                                  |          | Stochastic Wiggle.                        |
| `wiggleWiggleAmount` (TypeScript, WebAssembly, Java, Python) · `WiggleWiggleAmount` (C#, Go) · `wiggle_wiggle_amount` (Rust, C++)                                                  | `number` \| `null`                                   |          | Amount [range 0..100].                    |
| `wiggleWiggleAmountVariation` (TypeScript, WebAssembly, Java, Python) · `WiggleWiggleAmountVariation` (C#, Go) · `wiggle_wiggle_amount_variation` (Rust, C++)                      | `number` \| `null`                                   |          | Variation % (Amount) [range 0..100].      |
| `wiggleWiggleFrequency` (TypeScript, WebAssembly, Java, Python) · `WiggleWiggleFrequency` (C#, Go) · `wiggle_wiggle_frequency` (Rust, C++)                                         | `number` \| `null`                                   |          | Frequency [range 0..20].                  |
| `wiggleWiggleFrequencyVariation` (TypeScript, WebAssembly, Java, Python) · `WiggleWiggleFrequencyVariation` (C#, Go) · `wiggle_wiggle_frequency_variation` (Rust, C++)             | `number` \| `null`                                   |          | Variation % (Frequency) [range 0..100].   |
| `wind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Wind` (C#, Go)                                                                                                        | `number` \| `null`                                   |          | Wind [range -5000..5000].                 |
| `windVariation` (TypeScript, WebAssembly, Java, Python) · `WindVariation` (C#, Go) · `wind_variation` (Rust, C++)                                                                  | `number` \| `null`                                   |          | Variation % (Wind) [range 0..100].        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createStarfield {#createStarfield}

Create a configured `Starfield` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createStarfield(
    gridSpacing,
    size,
    shading,
    scatter,
    speed,
    phase,
    blendWithOriginal
);
```

```ts [WebAssembly]
const result = SimulationEffects.createStarfield(options);
```

```csharp [C#]
var result = SimulationEffects.CreateStarfield(gridSpacing, size, shading, scatter, speed, phase, blendWithOriginal);
```

```java [Java]
var result = SimulationEffects.createStarfield(gridSpacing, size, shading, scatter, speed, phase, blendWithOriginal);
```

```python [Python]
result = SimulationEffects.create_starfield(gridSpacing, size, shading, scatter, speed, phase, blendWithOriginal)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateStarfield(ctx, options.CreateStarfieldOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_starfield(CreateStarfieldOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_starfield(grid_spacing, size, shading, scatter, speed, phase, blend_with_original);
```

:::

**Parameters** (the fields of `CreateStarfieldOptions`)

| Name                                                                                                                           | Type               | Required | Description                       |
| ------------------------------------------------------------------------------------------------------------------------------ | ------------------ | -------- | --------------------------------- |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++) | `number` \| `null` |          | Blend w. Original [range 0..100]. |
| `gridSpacing` (TypeScript, WebAssembly, Java, Python) · `GridSpacing` (C#, Go) · `grid_spacing` (Rust, C++)                    | `number` \| `null` |          | Grid Spacing [range 1..100].      |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)                                                  | `number` \| `null` |          | Phase.                            |
| `scatter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scatter` (C#, Go)                                              | `number` \| `null` |          | Scatter [range 0..1000].          |
| `shading` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shading` (C#, Go)                                              | `number` \| `null` |          | Shading [range -100..100].        |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                                    | `number` \| `null` |          | Size [range 0..1000].             |
| `speed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Speed` (C#, Go)                                                  | `number` \| `null` |          | Speed [range -10..10].            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSurfaceFibers {#createSurfaceFibers}

Create a configured `Surface Fibers` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createSurfaceFibers(
    length,
    thickness,
    weight,
    constantMass,
    density,
    hairfallMapMapStrength,
    hairfallMapMapLayer,
    hairfallMapMapProperty,
    hairfallMapMapSoftness,
    hairfallMapAddNoise,
    hairColorHairColor,
    hairColorBrightness,
    hairColorOpacity,
    hairColorColorInheritance,
    lightLightIntensity,
    lightLightDirection,
    shadingAmbient,
    shadingDiffuse,
    shadingSpecular,
    shadingRoughness,
    randomSeed
);
```

```ts [WebAssembly]
const result = SimulationEffects.createSurfaceFibers(options);
```

```csharp [C#]
var result = SimulationEffects.CreateSurfaceFibers(length, thickness, weight, constantMass, density, hairfallMapMapStrength, hairfallMapMapLayer, hairfallMapMapProperty, hairfallMapMapSoftness, hairfallMapAddNoise, hairColorHairColor, hairColorBrightness, hairColorOpacity, hairColorColorInheritance, lightLightIntensity, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, randomSeed);
```

```java [Java]
var result = SimulationEffects.createSurfaceFibers(length, thickness, weight, constantMass, density, hairfallMapMapStrength, hairfallMapMapLayer, hairfallMapMapProperty, hairfallMapMapSoftness, hairfallMapAddNoise, hairColorHairColor, hairColorBrightness, hairColorOpacity, hairColorColorInheritance, lightLightIntensity, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, randomSeed);
```

```python [Python]
result = SimulationEffects.create_surface_fibers(length, thickness, weight, constantMass, density, hairfallMapMapStrength, hairfallMapMapLayer, hairfallMapMapProperty, hairfallMapMapSoftness, hairfallMapAddNoise, hairColorHairColor, hairColorBrightness, hairColorOpacity, hairColorColorInheritance, lightLightIntensity, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, randomSeed)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateSurfaceFibers(ctx, options.CreateSurfaceFibersOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_surface_fibers(CreateSurfaceFibersOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_surface_fibers(length, thickness, weight, constant_mass, density, hairfall_map_map_strength, hairfall_map_map_layer, hairfall_map_map_property, hairfall_map_map_softness, hairfall_map_add_noise, hair_color_hair_color, hair_color_brightness, hair_color_opacity, hair_color_color_inheritance, light_light_intensity, light_light_direction, shading_ambient, shading_diffuse, shading_specular, shading_roughness, random_seed);
```

:::

**Parameters** (the fields of `CreateSurfaceFibersOptions`)

| Name                                                                                                                                                    | Type                                               | Required | Description                                         |
| ------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | --------------------------------------------------- |
| `constantMass` (TypeScript, WebAssembly, Java, Python) · `ConstantMass` (C#, Go) · `constant_mass` (Rust, C++)                                          | `boolean` \| `null`                                |          | Constant Mass.                                      |
| `density` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Density` (C#, Go)                                                                       | `number` \| `null`                                 |          | Density [range 0..10000].                           |
| `hairColorBrightness` (TypeScript, WebAssembly, Java, Python) · `HairColorBrightness` (C#, Go) · `hair_color_brightness` (Rust, C++)                    | `number` \| `null`                                 |          | Brightness [range 0..4000].                         |
| `hairColorColorInheritance` (TypeScript, WebAssembly, Java, Python) · `HairColorColorInheritance` (C#, Go) · `hair_color_color_inheritance` (Rust, C++) | `number` \| `null`                                 |          | Color Inheritance [range 0..100].                   |
| `hairColorHairColor` (TypeScript, WebAssembly, Java, Python) · `HairColorHairColor` (C#, Go) · `hair_color_hair_color` (Rust, C++)                      | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color.                                              |
| `hairColorOpacity` (TypeScript, WebAssembly, Java, Python) · `HairColorOpacity` (C#, Go) · `hair_color_opacity` (Rust, C++)                             | `number` \| `null`                                 |          | Opacity [range 0..100].                             |
| `hairfallMapAddNoise` (TypeScript, WebAssembly, Java, Python) · `HairfallMapAddNoise` (C#, Go) · `hairfall_map_add_noise` (Rust, C++)                   | `number` \| `null`                                 |          | Add Noise [range 0..100].                           |
| `hairfallMapMapLayer` (TypeScript, WebAssembly, Java, Python) · `HairfallMapMapLayer` (C#, Go) · `hairfall_map_map_layer` (Rust, C++)                   | `integer` \| `null`                                |          | Map Layer.                                          |
| `hairfallMapMapProperty` (TypeScript, WebAssembly, Java, Python) · `HairfallMapMapProperty` (C#, Go) · `hairfall_map_map_property` (Rust, C++)          | `integer` \| `null`                                |          | Map Property (0: Length, 1: Thickness, 2: Density). |
| `hairfallMapMapSoftness` (TypeScript, WebAssembly, Java, Python) · `HairfallMapMapSoftness` (C#, Go) · `hairfall_map_map_softness` (Rust, C++)          | `number` \| `null`                                 |          | Map Softness [range 0..1000].                       |
| `hairfallMapMapStrength` (TypeScript, WebAssembly, Java, Python) · `HairfallMapMapStrength` (C#, Go) · `hairfall_map_map_strength` (Rust, C++)          | `number` \| `null`                                 |          | Map Strength [range 0..100].                        |
| `length` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Length` (C#, Go)                                                                         | `number` \| `null`                                 |          | Length [range 0..2000].                             |
| `lightLightDirection` (TypeScript, WebAssembly, Java, Python) · `LightLightDirection` (C#, Go) · `light_light_direction` (Rust, C++)                    | `number` \| `null`                                 |          | Light Direction.                                    |
| `lightLightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightLightIntensity` (C#, Go) · `light_light_intensity` (Rust, C++)                    | `number` \| `null`                                 |          | Light Intensity [range 0..4000].                    |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                                | `number` \| `null`                                 |          | Random Seed [range 0..10000].                       |
| `shadingAmbient` (TypeScript, WebAssembly, Java, Python) · `ShadingAmbient` (C#, Go) · `shading_ambient` (Rust, C++)                                    | `number` \| `null`                                 |          | Ambient [range 0..100].                             |
| `shadingDiffuse` (TypeScript, WebAssembly, Java, Python) · `ShadingDiffuse` (C#, Go) · `shading_diffuse` (Rust, C++)                                    | `number` \| `null`                                 |          | Diffuse [range 0..100].                             |
| `shadingRoughness` (TypeScript, WebAssembly, Java, Python) · `ShadingRoughness` (C#, Go) · `shading_roughness` (Rust, C++)                              | `number` \| `null`                                 |          | Roughness [range 0..100].                           |
| `shadingSpecular` (TypeScript, WebAssembly, Java, Python) · `ShadingSpecular` (C#, Go) · `shading_specular` (Rust, C++)                                 | `number` \| `null`                                 |          | Specular [range 0..100].                            |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                                   | `number` \| `null`                                 |          | Thickness [range 0.05..20].                         |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go)                                                                         | `number` \| `null`                                 |          | Weight [range -10..10].                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createWaterRipples {#createWaterRipples}

Create a configured `Water Ripples` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createWaterRipples(
    dripRate,
    longevity,
    rippling,
    displacement,
    rippleHeight,
    spreading,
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
const result = SimulationEffects.createWaterRipples(options);
```

```csharp [C#]
var result = SimulationEffects.CreateWaterRipples(dripRate, longevity, rippling, displacement, rippleHeight, spreading, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal);
```

```java [Java]
var result = SimulationEffects.createWaterRipples(dripRate, longevity, rippling, displacement, rippleHeight, spreading, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal);
```

```python [Python]
result = SimulationEffects.create_water_ripples(dripRate, longevity, rippling, displacement, rippleHeight, spreading, lightUsing, lightLightIntensity, lightLightColor, lightLightType, lightLightHeight, lightLightPosition, lightLightDirection, shadingAmbient, shadingDiffuse, shadingSpecular, shadingRoughness, shadingMetal)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateWaterRipples(ctx, options.CreateWaterRipplesOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_water_ripples(CreateWaterRipplesOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_water_ripples(drip_rate, longevity, rippling, displacement, ripple_height, spreading, light_using, light_light_intensity, light_light_color, light_light_type, light_light_height, light_light_position, light_light_direction, shading_ambient, shading_diffuse, shading_specular, shading_roughness, shading_metal);
```

:::

**Parameters** (the fields of `CreateWaterRipplesOptions`)

| Name                                                                                                                                 | Type                                                 | Required | Description                                    |
| ------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ---------------------------------------------- |
| `displacement` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Displacement` (C#, Go)                                          | `number` \| `null`                                   |          | Displacement [range 0..100].                   |
| `dripRate` (TypeScript, WebAssembly, Java, Python) · `DripRate` (C#, Go) · `drip_rate` (Rust, C++)                                   | `number` \| `null`                                   |          | Drip Rate [range 0..200].                      |
| `lightLightColor` (TypeScript, WebAssembly, Java, Python) · `LightLightColor` (C#, Go) · `light_light_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                   |
| `lightLightDirection` (TypeScript, WebAssembly, Java, Python) · `LightLightDirection` (C#, Go) · `light_light_direction` (Rust, C++) | `number` \| `null`                                   |          | Light Direction.                               |
| `lightLightHeight` (TypeScript, WebAssembly, Java, Python) · `LightLightHeight` (C#, Go) · `light_light_height` (Rust, C++)          | `number` \| `null`                                   |          | Light Height [range -100..100].                |
| `lightLightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightLightIntensity` (C#, Go) · `light_light_intensity` (Rust, C++) | `number` \| `null`                                   |          | Light Intensity [range 0..400].                |
| `lightLightPosition` (TypeScript, WebAssembly, Java, Python) · `LightLightPosition` (C#, Go) · `light_light_position` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                |
| `lightLightType` (TypeScript, WebAssembly, Java, Python) · `LightLightType` (C#, Go) · `light_light_type` (Rust, C++)                | `integer` \| `null`                                  |          | Light Type (0: Distant Light, 1: Point Light). |
| `lightUsing` (TypeScript, WebAssembly, Java, Python) · `LightUsing` (C#, Go) · `light_using` (Rust, C++)                             | `integer` \| `null`                                  |          | Using (0: Effect Light, 1: Comp Lights).       |
| `longevity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Longevity` (C#, Go)                                                | `number` \| `null`                                   |          | Longevity (sec) [range 0..30].                 |
| `rippleHeight` (TypeScript, WebAssembly, Java, Python) · `RippleHeight` (C#, Go) · `ripple_height` (Rust, C++)                       | `number` \| `null`                                   |          | Ripple Height [range 0..200].                  |
| `rippling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rippling` (C#, Go)                                                  | `number` \| `null`                                   |          | Rippling.                                      |
| `shadingAmbient` (TypeScript, WebAssembly, Java, Python) · `ShadingAmbient` (C#, Go) · `shading_ambient` (Rust, C++)                 | `number` \| `null`                                   |          | Ambient [range -200..200].                     |
| `shadingDiffuse` (TypeScript, WebAssembly, Java, Python) · `ShadingDiffuse` (C#, Go) · `shading_diffuse` (Rust, C++)                 | `number` \| `null`                                   |          | Diffuse [range 0..200].                        |
| `shadingMetal` (TypeScript, WebAssembly, Java, Python) · `ShadingMetal` (C#, Go) · `shading_metal` (Rust, C++)                       | `number` \| `null`                                   |          | Metal [range 0..100].                          |
| `shadingRoughness` (TypeScript, WebAssembly, Java, Python) · `ShadingRoughness` (C#, Go) · `shading_roughness` (Rust, C++)           | `number` \| `null`                                   |          | Roughness [range 0.001..1].                    |
| `shadingSpecular` (TypeScript, WebAssembly, Java, Python) · `ShadingSpecular` (C#, Go) · `shading_specular` (Rust, C++)              | `number` \| `null`                                   |          | Specular [range 0..200].                       |
| `spreading` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Spreading` (C#, Go)                                                | `number` \| `null`                                   |          | Spreading [range 0..1000].                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createWaveWorld {#createWaveWorld}

Create a configured `Wave World` Simulation effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = SimulationEffects.createWaveWorld(
    view,
    wireframeControlsHorizontalRotation,
    wireframeControlsVerticalRotation,
    wireframeControlsVerticalScale,
    heightMapControlsBrightness,
    heightMapControlsContrast,
    heightMapControlsGamma,
    heightMapControlsRenderDryAreasAs,
    heightMapControlsTransparency,
    simulationGridResolution,
    simulationGridResDownsamples,
    simulationWaveSpeed,
    simulationDamping,
    simulationReflectEdges,
    simulationPreRoll,
    groundGround,
    groundSteepness,
    groundHeight,
    groundWaveStrength,
    producer1Producer1Type,
    producer1Producer1Position,
    producer1Producer1Length,
    producer1Producer1Width,
    producer1Producer1Angle,
    producer1Producer1Amplitude,
    producer1Producer1Frequency,
    producer1Producer1Phase,
    producer2Producer2Type,
    producer2Producer2Position,
    producer2Producer2Length,
    producer2Producer2Width,
    producer2Producer2Angle,
    producer2Producer2Amplitude,
    producer2Producer2Frequency,
    producer2Producer2Phase
);
```

```ts [WebAssembly]
const result = SimulationEffects.createWaveWorld(options);
```

```csharp [C#]
var result = SimulationEffects.CreateWaveWorld(view, wireframeControlsHorizontalRotation, wireframeControlsVerticalRotation, wireframeControlsVerticalScale, heightMapControlsBrightness, heightMapControlsContrast, heightMapControlsGamma, heightMapControlsRenderDryAreasAs, heightMapControlsTransparency, simulationGridResolution, simulationGridResDownsamples, simulationWaveSpeed, simulationDamping, simulationReflectEdges, simulationPreRoll, groundGround, groundSteepness, groundHeight, groundWaveStrength, producer1Producer1Type, producer1Producer1Position, producer1Producer1Length, producer1Producer1Width, producer1Producer1Angle, producer1Producer1Amplitude, producer1Producer1Frequency, producer1Producer1Phase, producer2Producer2Type, producer2Producer2Position, producer2Producer2Length, producer2Producer2Width, producer2Producer2Angle, producer2Producer2Amplitude, producer2Producer2Frequency, producer2Producer2Phase);
```

```java [Java]
var result = SimulationEffects.createWaveWorld(view, wireframeControlsHorizontalRotation, wireframeControlsVerticalRotation, wireframeControlsVerticalScale, heightMapControlsBrightness, heightMapControlsContrast, heightMapControlsGamma, heightMapControlsRenderDryAreasAs, heightMapControlsTransparency, simulationGridResolution, simulationGridResDownsamples, simulationWaveSpeed, simulationDamping, simulationReflectEdges, simulationPreRoll, groundGround, groundSteepness, groundHeight, groundWaveStrength, producer1Producer1Type, producer1Producer1Position, producer1Producer1Length, producer1Producer1Width, producer1Producer1Angle, producer1Producer1Amplitude, producer1Producer1Frequency, producer1Producer1Phase, producer2Producer2Type, producer2Producer2Position, producer2Producer2Length, producer2Producer2Width, producer2Producer2Angle, producer2Producer2Amplitude, producer2Producer2Frequency, producer2Producer2Phase);
```

```python [Python]
result = SimulationEffects.create_wave_world(view, wireframeControlsHorizontalRotation, wireframeControlsVerticalRotation, wireframeControlsVerticalScale, heightMapControlsBrightness, heightMapControlsContrast, heightMapControlsGamma, heightMapControlsRenderDryAreasAs, heightMapControlsTransparency, simulationGridResolution, simulationGridResDownsamples, simulationWaveSpeed, simulationDamping, simulationReflectEdges, simulationPreRoll, groundGround, groundSteepness, groundHeight, groundWaveStrength, producer1Producer1Type, producer1Producer1Position, producer1Producer1Length, producer1Producer1Width, producer1Producer1Angle, producer1Producer1Amplitude, producer1Producer1Frequency, producer1Producer1Phase, producer2Producer2Type, producer2Producer2Position, producer2Producer2Length, producer2Producer2Width, producer2Producer2Angle, producer2Producer2Amplitude, producer2Producer2Frequency, producer2Producer2Phase)
```

```go [Go]
result, _, err := client.SimulationEffects.CreateWaveWorld(ctx, options.CreateWaveWorldOptions{})
```

```rust [Rust]
let result = SimulationEffects::create_wave_world(CreateWaveWorldOptions::default())?;
```

```cpp [C++]
auto result = SimulationEffects::create_wave_world(view, wireframe_controls_horizontal_rotation, wireframe_controls_vertical_rotation, wireframe_controls_vertical_scale, height_map_controls_brightness, height_map_controls_contrast, height_map_controls_gamma, height_map_controls_render_dry_areas_as, height_map_controls_transparency, simulation_grid_resolution, simulation_grid_res_downsamples, simulation_wave_speed, simulation_damping, simulation_reflect_edges, simulation_pre_roll, ground_ground, ground_steepness, ground_height, ground_wave_strength, producer1_producer1_type, producer1_producer1_position, producer1_producer1_length, producer1_producer1_width, producer1_producer1_angle, producer1_producer1_amplitude, producer1_producer1_frequency, producer1_producer1_phase, producer2_producer2_type, producer2_producer2_position, producer2_producer2_length, producer2_producer2_width, producer2_producer2_angle, producer2_producer2_amplitude, producer2_producer2_frequency, producer2_producer2_phase);
```

:::

**Parameters** (the fields of `CreateWaveWorldOptions`)

| Name                                                                                                                                                                                  | Type                                                 | Required | Description                                                            |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `groundGround` (TypeScript, WebAssembly, Java, Python) · `GroundGround` (C#, Go) · `ground_ground` (Rust, C++)                                                                        | `integer` \| `null`                                  |          | Ground.                                                                |
| `groundHeight` (TypeScript, WebAssembly, Java, Python) · `GroundHeight` (C#, Go) · `ground_height` (Rust, C++)                                                                        | `number` \| `null`                                   |          | Height [range 0..2].                                                   |
| `groundSteepness` (TypeScript, WebAssembly, Java, Python) · `GroundSteepness` (C#, Go) · `ground_steepness` (Rust, C++)                                                               | `number` \| `null`                                   |          | Steepness [range 0..2].                                                |
| `groundWaveStrength` (TypeScript, WebAssembly, Java, Python) · `GroundWaveStrength` (C#, Go) · `ground_wave_strength` (Rust, C++)                                                     | `number` \| `null`                                   |          | Wave Strength [range 0..1].                                            |
| `heightMapControlsBrightness` (TypeScript, WebAssembly, Java, Python) · `HeightMapControlsBrightness` (C#, Go) · `height_map_controls_brightness` (Rust, C++)                         | `number` \| `null`                                   |          | Brightness [range -1..2].                                              |
| `heightMapControlsContrast` (TypeScript, WebAssembly, Java, Python) · `HeightMapControlsContrast` (C#, Go) · `height_map_controls_contrast` (Rust, C++)                               | `number` \| `null`                                   |          | Contrast [range 0..4].                                                 |
| `heightMapControlsGamma` (TypeScript, WebAssembly, Java, Python) · `HeightMapControlsGamma` (C#, Go) · `height_map_controls_gamma` (Rust, C++)                                        | `number` \| `null`                                   |          | Gamma Adjustment [range 0.01..10].                                     |
| `heightMapControlsRenderDryAreasAs` (TypeScript, WebAssembly, Java, Python) · `HeightMapControlsRenderDryAreasAs` (C#, Go) · `height_map_controls_render_dry_areas_as` (Rust, C++)    | `integer` \| `null`                                  |          | Render Dry Areas As (0: Solid, 1: Transparent).                        |
| `heightMapControlsTransparency` (TypeScript, WebAssembly, Java, Python) · `HeightMapControlsTransparency` (C#, Go) · `height_map_controls_transparency` (Rust, C++)                   | `number` \| `null`                                   |          | Transparency [range 0..1].                                             |
| `producer1Producer1Amplitude` (TypeScript, WebAssembly, Java, Python) · `Producer1Producer1Amplitude` (C#, Go) · `producer1_producer1_amplitude` (Rust, C++)                          | `number` \| `null`                                   |          | Amplitude [range -5..5].                                               |
| `producer1Producer1Angle` (TypeScript, WebAssembly, Java, Python) · `Producer1Producer1Angle` (C#, Go) · `producer1_producer1_angle` (Rust, C++)                                      | `number` \| `null`                                   |          | Angle.                                                                 |
| `producer1Producer1Frequency` (TypeScript, WebAssembly, Java, Python) · `Producer1Producer1Frequency` (C#, Go) · `producer1_producer1_frequency` (Rust, C++)                          | `number` \| `null`                                   |          | Frequency [range 0..30].                                               |
| `producer1Producer1Length` (TypeScript, WebAssembly, Java, Python) · `Producer1Producer1Length` (C#, Go) · `producer1_producer1_length` (Rust, C++)                                   | `number` \| `null`                                   |          | Height/Length [range 0..2].                                            |
| `producer1Producer1Phase` (TypeScript, WebAssembly, Java, Python) · `Producer1Producer1Phase` (C#, Go) · `producer1_producer1_phase` (Rust, C++)                                      | `number` \| `null`                                   |          | Phase.                                                                 |
| `producer1Producer1Position` (TypeScript, WebAssembly, Java, Python) · `Producer1Producer1Position` (C#, Go) · `producer1_producer1_position` (Rust, C++)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                              |
| `producer1Producer1Type` (TypeScript, WebAssembly, Java, Python) · `Producer1Producer1Type` (C#, Go) · `producer1_producer1_type` (Rust, C++)                                         | `integer` \| `null`                                  |          | Type (0: Ring, 1: Line).                                               |
| `producer1Producer1Width` (TypeScript, WebAssembly, Java, Python) · `Producer1Producer1Width` (C#, Go) · `producer1_producer1_width` (Rust, C++)                                      | `number` \| `null`                                   |          | Width [range 0..2].                                                    |
| `producer2Producer2Amplitude` (TypeScript, WebAssembly, Java, Python) · `Producer2Producer2Amplitude` (C#, Go) · `producer2_producer2_amplitude` (Rust, C++)                          | `number` \| `null`                                   |          | Amplitude [range -5..5].                                               |
| `producer2Producer2Angle` (TypeScript, WebAssembly, Java, Python) · `Producer2Producer2Angle` (C#, Go) · `producer2_producer2_angle` (Rust, C++)                                      | `number` \| `null`                                   |          | Angle.                                                                 |
| `producer2Producer2Frequency` (TypeScript, WebAssembly, Java, Python) · `Producer2Producer2Frequency` (C#, Go) · `producer2_producer2_frequency` (Rust, C++)                          | `number` \| `null`                                   |          | Frequency [range 0..30].                                               |
| `producer2Producer2Length` (TypeScript, WebAssembly, Java, Python) · `Producer2Producer2Length` (C#, Go) · `producer2_producer2_length` (Rust, C++)                                   | `number` \| `null`                                   |          | Height/Length [range 0..2].                                            |
| `producer2Producer2Phase` (TypeScript, WebAssembly, Java, Python) · `Producer2Producer2Phase` (C#, Go) · `producer2_producer2_phase` (Rust, C++)                                      | `number` \| `null`                                   |          | Phase.                                                                 |
| `producer2Producer2Position` (TypeScript, WebAssembly, Java, Python) · `Producer2Producer2Position` (C#, Go) · `producer2_producer2_position` (Rust, C++)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Position.                                                              |
| `producer2Producer2Type` (TypeScript, WebAssembly, Java, Python) · `Producer2Producer2Type` (C#, Go) · `producer2_producer2_type` (Rust, C++)                                         | `integer` \| `null`                                  |          | Type (0: Ring, 1: Line).                                               |
| `producer2Producer2Width` (TypeScript, WebAssembly, Java, Python) · `Producer2Producer2Width` (C#, Go) · `producer2_producer2_width` (Rust, C++)                                      | `number` \| `null`                                   |          | Width [range 0..2].                                                    |
| `simulationDamping` (TypeScript, WebAssembly, Java, Python) · `SimulationDamping` (C#, Go) · `simulation_damping` (Rust, C++)                                                         | `number` \| `null`                                   |          | Damping [range 0..5].                                                  |
| `simulationGridResDownsamples` (TypeScript, WebAssembly, Java, Python) · `SimulationGridResDownsamples` (C#, Go) · `simulation_grid_res_downsamples` (Rust, C++)                      | `boolean` \| `null`                                  |          | Grid Res Downsamples.                                                  |
| `simulationGridResolution` (TypeScript, WebAssembly, Java, Python) · `SimulationGridResolution` (C#, Go) · `simulation_grid_resolution` (Rust, C++)                                   | `number` \| `null`                                   |          | Grid Resolution [range 1..400].                                        |
| `simulationPreRoll` (TypeScript, WebAssembly, Java, Python) · `SimulationPreRoll` (C#, Go) · `simulation_pre_roll` (Rust, C++)                                                        | `number` \| `null`                                   |          | Pre-roll (seconds) [range 0..30].                                      |
| `simulationReflectEdges` (TypeScript, WebAssembly, Java, Python) · `SimulationReflectEdges` (C#, Go) · `simulation_reflect_edges` (Rust, C++)                                         | `integer` \| `null`                                  |          | Reflect Edges (0: None, 1: Left, 2: Top, 3: Right, 4: Bottom, 5: All). |
| `simulationWaveSpeed` (TypeScript, WebAssembly, Java, Python) · `SimulationWaveSpeed` (C#, Go) · `simulation_wave_speed` (Rust, C++)                                                  | `number` \| `null`                                   |          | Wave Speed [range 0..5].                                               |
| `view` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `View` (C#, Go)                                                                                                           | `integer` \| `null`                                  |          | View (0: Wireframe Preview, 1: Height Map).                            |
| `wireframeControlsHorizontalRotation` (TypeScript, WebAssembly, Java, Python) · `WireframeControlsHorizontalRotation` (C#, Go) · `wireframe_controls_horizontal_rotation` (Rust, C++) | `number` \| `null`                                   |          | Horizontal Rotation.                                                   |
| `wireframeControlsVerticalRotation` (TypeScript, WebAssembly, Java, Python) · `WireframeControlsVerticalRotation` (C#, Go) · `wireframe_controls_vertical_rotation` (Rust, C++)       | `number` \| `null`                                   |          | Vertical Rotation [range 0..90].                                       |
| `wireframeControlsVerticalScale` (TypeScript, WebAssembly, Java, Python) · `WireframeControlsVerticalScale` (C#, Go) · `wireframe_controls_vertical_scale` (Rust, C++)                | `number` \| `null`                                   |          | Vertical Scale [range 0..10].                                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
