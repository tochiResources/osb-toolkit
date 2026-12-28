---
title: TransitionEffects
outline: [2]
---

# TransitionEffects

A library class: its methods are called on the class itself.

| Method                                                | Summary                                                                                                        |
| ----------------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| [createBlockDissolve](#createBlockDissolve)           | Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.       |
| [createCardWipe](#createCardWipe)                     | Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.            |
| [createGlassWipe](#createGlassWipe)                   | Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.           |
| [createGradientWipe](#createGradientWipe)             | Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.        |
| [createGridWipe](#createGridWipe)                     | Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.            |
| [createIrisWipe](#createIrisWipe)                     | Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.            |
| [createLightWipe](#createLightWipe)                   | Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.           |
| [createLinearWipe](#createLinearWipe)                 | Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.          |
| [createLineSweep](#createLineSweep)                   | Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.           |
| [createLuminanceImageWipe](#createLuminanceImageWipe) | Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults. |
| [createRadialScaleWipe](#createRadialScaleWipe)       | Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.    |
| [createRadialWipe](#createRadialWipe)                 | Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.          |
| [createScaleWipe](#createScaleWipe)                   | Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.           |
| [createSerratedWipe](#createSerratedWipe)             | Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.        |
| [createTwistWipe](#createTwistWipe)                   | Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.           |
| [createVenetianBlinds](#createVenetianBlinds)         | Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.      |
| [createWarpDissolve](#createWarpDissolve)             | Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.        |

## createBlockDissolve {#createBlockDissolve}

Create a configured `Block Dissolve` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createBlockDissolve(
    completion,
    blockWidth,
    blockHeight,
    feather,
    softEdges
);
```

```ts [WebAssembly]
const result = TransitionEffects.createBlockDissolve(options);
```

```csharp [C#]
var result = TransitionEffects.CreateBlockDissolve(completion, blockWidth, blockHeight, feather, softEdges);
```

```java [Java]
var result = TransitionEffects.createBlockDissolve(completion, blockWidth, blockHeight, feather, softEdges);
```

```python [Python]
result = TransitionEffects.create_block_dissolve(completion, blockWidth, blockHeight, feather, softEdges)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateBlockDissolve(ctx, options.CreateBlockDissolveOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_block_dissolve(CreateBlockDissolveOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_block_dissolve(completion, block_width, block_height, feather, soft_edges);
```

:::

**Parameters** (the fields of `CreateBlockDissolveOptions`)

| Name                                                                                                        | Type                | Required | Description                           |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------- |
| `blockHeight` (TypeScript, WebAssembly, Java, Python) · `BlockHeight` (C#, Go) · `block_height` (Rust, C++) | `number` \| `null`  |          | Block Height [range 1..4000].         |
| `blockWidth` (TypeScript, WebAssembly, Java, Python) · `BlockWidth` (C#, Go) · `block_width` (Rust, C++)    | `number` \| `null`  |          | Block Width [range 1..4000].          |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                     | `number` \| `null`  |          | Transition Completion [range 0..100]. |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                           | `number` \| `null`  |          | Feather [range 0..400].               |
| `softEdges` (TypeScript, WebAssembly, Java, Python) · `SoftEdges` (C#, Go) · `soft_edges` (Rust, C++)       | `boolean` \| `null` |          | Soft Edges (Best Quality).            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCardWipe {#createCardWipe}

Create a configured `Card Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createCardWipe(
    completion,
    transitionWidth,
    backLayer,
    rowsAndColumns,
    rows,
    columns,
    cardScale,
    flipAxis,
    flipDirection,
    flipOrder,
    gradientLayer,
    timingRandomness,
    randomSeed,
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
    positionJitterXJitterAmount,
    positionJitterJitterSpeed,
    positionJitterYJitterAmount,
    positionJitterYJitterSpeed,
    positionJitterZJitterAmount,
    positionJitterZJitterSpeed,
    rotationJitterXRotJitterAmount,
    rotationJitterRotJitterSpeed,
    rotationJitterYRotJitterAmount,
    rotationJitterYRotJitterSpeed,
    rotationJitterZRotJitterAmount,
    rotationJitterZRotJitterSpeed
);
```

```ts [WebAssembly]
const result = TransitionEffects.createCardWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateCardWipe(completion, transitionWidth, backLayer, rowsAndColumns, rows, columns, cardScale, flipAxis, flipDirection, flipOrder, gradientLayer, timingRandomness, randomSeed, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness, positionJitterXJitterAmount, positionJitterJitterSpeed, positionJitterYJitterAmount, positionJitterYJitterSpeed, positionJitterZJitterAmount, positionJitterZJitterSpeed, rotationJitterXRotJitterAmount, rotationJitterRotJitterSpeed, rotationJitterYRotJitterAmount, rotationJitterYRotJitterSpeed, rotationJitterZRotJitterAmount, rotationJitterZRotJitterSpeed);
```

```java [Java]
var result = TransitionEffects.createCardWipe(completion, transitionWidth, backLayer, rowsAndColumns, rows, columns, cardScale, flipAxis, flipDirection, flipOrder, gradientLayer, timingRandomness, randomSeed, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness, positionJitterXJitterAmount, positionJitterJitterSpeed, positionJitterYJitterAmount, positionJitterYJitterSpeed, positionJitterZJitterAmount, positionJitterZJitterSpeed, rotationJitterXRotJitterAmount, rotationJitterRotJitterSpeed, rotationJitterYRotJitterAmount, rotationJitterYRotJitterSpeed, rotationJitterZRotJitterAmount, rotationJitterZRotJitterSpeed);
```

```python [Python]
result = TransitionEffects.create_card_wipe(completion, transitionWidth, backLayer, rowsAndColumns, rows, columns, cardScale, flipAxis, flipDirection, flipOrder, gradientLayer, timingRandomness, randomSeed, cameraSystem, cameraPositionXRotation, cameraPositionYRotation, cameraPositionZRotation, cameraPositionXyPosition, cameraPositionCameraZ, cameraPositionFocalLength, cameraPositionTransformOrder, cornerPinsUpperLeftCorner, cornerPinsUpperRightCorner, cornerPinsLowerLeftCorner, cornerPinsLowerRightCorner, cornerPinsAutoFocalLength, cornerPinsFocalLength, lightingLightType, lightingLightIntensity, lightingLightColor, lightingLightPosition, lightingLightDepth, lightingAmbientLight, materialDiffuse, materialSpecular, materialHighlightSharpness, positionJitterXJitterAmount, positionJitterJitterSpeed, positionJitterYJitterAmount, positionJitterYJitterSpeed, positionJitterZJitterAmount, positionJitterZJitterSpeed, rotationJitterXRotJitterAmount, rotationJitterRotJitterSpeed, rotationJitterYRotJitterAmount, rotationJitterYRotJitterSpeed, rotationJitterZRotJitterAmount, rotationJitterZRotJitterSpeed)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateCardWipe(ctx, options.CreateCardWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_card_wipe(CreateCardWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_card_wipe(completion, transition_width, back_layer, rows_and_columns, rows, columns, card_scale, flip_axis, flip_direction, flip_order, gradient_layer, timing_randomness, random_seed, camera_system, camera_position_x_rotation, camera_position_y_rotation, camera_position_z_rotation, camera_position_xy_position, camera_position_camera_z, camera_position_focal_length, camera_position_transform_order, corner_pins_upper_left_corner, corner_pins_upper_right_corner, corner_pins_lower_left_corner, corner_pins_lower_right_corner, corner_pins_auto_focal_length, corner_pins_focal_length, lighting_light_type, lighting_light_intensity, lighting_light_color, lighting_light_position, lighting_light_depth, lighting_ambient_light, material_diffuse, material_specular, material_highlight_sharpness, position_jitter_x_jitter_amount, position_jitter_jitter_speed, position_jitter_y_jitter_amount, position_jitter_y_jitter_speed, position_jitter_z_jitter_amount, position_jitter_z_jitter_speed, rotation_jitter_x_rot_jitter_amount, rotation_jitter_rot_jitter_speed, rotation_jitter_y_rot_jitter_amount, rotation_jitter_y_rot_jitter_speed, rotation_jitter_z_rot_jitter_amount, rotation_jitter_z_rot_jitter_speed);
```

:::

**Parameters** (the fields of `CreateCardWipeOptions`)

| Name                                                                                                                                                                     | Type                                                 | Required | Description                                                                                                                                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `backLayer` (TypeScript, WebAssembly, Java, Python) · `BackLayer` (C#, Go) · `back_layer` (Rust, C++)                                                                    | `integer` \| `null`                                  |          | Back Layer.                                                                                                                                                                                                                                                                                                                     |
| `cameraPositionCameraZ` (TypeScript, WebAssembly, Java, Python) · `CameraPositionCameraZ` (C#, Go) · `camera_position_camera_z` (Rust, C++)                              | `number` \| `null`                                   |          | Z Position [range 0.05..10].                                                                                                                                                                                                                                                                                                    |
| `cameraPositionFocalLength` (TypeScript, WebAssembly, Java, Python) · `CameraPositionFocalLength` (C#, Go) · `camera_position_focal_length` (Rust, C++)                  | `number` \| `null`                                   |          | Focal Length [range 1..500].                                                                                                                                                                                                                                                                                                    |
| `cameraPositionTransformOrder` (TypeScript, WebAssembly, Java, Python) · `CameraPositionTransformOrder` (C#, Go) · `camera_position_transform_order` (Rust, C++)         | `integer` \| `null`                                  |          | Transform Order (0: Rotate XYZ, Position, 1: Rotate XZY, Position, 2: Rotate YXZ, Position, 3: Rotate YZX, Position, 4: Rotate ZXY, Position, 5: Rotate ZYX, Position, 6: Position, Rotate XYZ, 7: Position, Rotate XZY, 8: Position, Rotate YXZ, 9: Position, Rotate YZX, 10: Position, Rotate ZXY, 11: Position, Rotate ZYX). |
| `cameraPositionXRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionXRotation` (C#, Go) · `camera_position_x_rotation` (Rust, C++)                        | `number` \| `null`                                   |          | X Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraPositionXyPosition` (TypeScript, WebAssembly, Java, Python) · `CameraPositionXyPosition` (C#, Go) · `camera_position_xy_position` (Rust, C++)                     | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | X, Y Position.                                                                                                                                                                                                                                                                                                                  |
| `cameraPositionYRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionYRotation` (C#, Go) · `camera_position_y_rotation` (Rust, C++)                        | `number` \| `null`                                   |          | Y Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraPositionZRotation` (TypeScript, WebAssembly, Java, Python) · `CameraPositionZRotation` (C#, Go) · `camera_position_z_rotation` (Rust, C++)                        | `number` \| `null`                                   |          | Z Rotation.                                                                                                                                                                                                                                                                                                                     |
| `cameraSystem` (TypeScript, WebAssembly, Java, Python) · `CameraSystem` (C#, Go) · `camera_system` (Rust, C++)                                                           | `integer` \| `null`                                  |          | Camera System (0: Camera Position, 1: Corner Pins, 2: Comp Camera).                                                                                                                                                                                                                                                             |
| `cardScale` (TypeScript, WebAssembly, Java, Python) · `CardScale` (C#, Go) · `card_scale` (Rust, C++)                                                                    | `number` \| `null`                                   |          | Card Scale [range 0.01..10].                                                                                                                                                                                                                                                                                                    |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go)                                                                                        | `number` \| `null`                                   |          | Columns [range 1..1000].                                                                                                                                                                                                                                                                                                        |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                                                                                  | `number` \| `null`                                   |          | Transition Completion [range 0..100].                                                                                                                                                                                                                                                                                           |
| `cornerPinsAutoFocalLength` (TypeScript, WebAssembly, Java, Python) · `CornerPinsAutoFocalLength` (C#, Go) · `corner_pins_auto_focal_length` (Rust, C++)                 | `boolean` \| `null`                                  |          | Auto Focal Length.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsFocalLength` (TypeScript, WebAssembly, Java, Python) · `CornerPinsFocalLength` (C#, Go) · `corner_pins_focal_length` (Rust, C++)                              | `number` \| `null`                                   |          | Focal Length [range 1..500].                                                                                                                                                                                                                                                                                                    |
| `cornerPinsLowerLeftCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsLowerLeftCorner` (C#, Go) · `corner_pins_lower_left_corner` (Rust, C++)                 | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Lower Left Corner.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsLowerRightCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsLowerRightCorner` (C#, Go) · `corner_pins_lower_right_corner` (Rust, C++)              | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Lower Right Corner.                                                                                                                                                                                                                                                                                                             |
| `cornerPinsUpperLeftCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsUpperLeftCorner` (C#, Go) · `corner_pins_upper_left_corner` (Rust, C++)                 | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Upper Left Corner.                                                                                                                                                                                                                                                                                                              |
| `cornerPinsUpperRightCorner` (TypeScript, WebAssembly, Java, Python) · `CornerPinsUpperRightCorner` (C#, Go) · `corner_pins_upper_right_corner` (Rust, C++)              | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Upper Right Corner.                                                                                                                                                                                                                                                                                                             |
| `flipAxis` (TypeScript, WebAssembly, Java, Python) · `FlipAxis` (C#, Go) · `flip_axis` (Rust, C++)                                                                       | `integer` \| `null`                                  |          | Flip Axis (0: X, 1: Y, 2: Random).                                                                                                                                                                                                                                                                                              |
| `flipDirection` (TypeScript, WebAssembly, Java, Python) · `FlipDirection` (C#, Go) · `flip_direction` (Rust, C++)                                                        | `integer` \| `null`                                  |          | Flip Direction (0: Positive, 1: Negative, 2: Random).                                                                                                                                                                                                                                                                           |
| `flipOrder` (TypeScript, WebAssembly, Java, Python) · `FlipOrder` (C#, Go) · `flip_order` (Rust, C++)                                                                    | `integer` \| `null`                                  |          | Flip Order (0: Left to Right, 1: Right to Left, 2: Top to Bottom, 3: Bottom to Top, 4: Top Left to Bottom Right, 5: Top Right to Bottom Left, 6: Bottom Left to Top Right, 7: Bottom Right to Top Left, 8: Gradient).                                                                                                           |
| `gradientLayer` (TypeScript, WebAssembly, Java, Python) · `GradientLayer` (C#, Go) · `gradient_layer` (Rust, C++)                                                        | `integer` \| `null`                                  |          | Gradient Layer.                                                                                                                                                                                                                                                                                                                 |
| `lightingAmbientLight` (TypeScript, WebAssembly, Java, Python) · `LightingAmbientLight` (C#, Go) · `lighting_ambient_light` (Rust, C++)                                  | `number` \| `null`                                   |          | Ambient Light [range 0..2].                                                                                                                                                                                                                                                                                                     |
| `lightingLightColor` (TypeScript, WebAssembly, Java, Python) · `LightingLightColor` (C#, Go) · `lighting_light_color` (Rust, C++)                                        | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                                                                                                                                                                                                                                                                    |
| `lightingLightDepth` (TypeScript, WebAssembly, Java, Python) · `LightingLightDepth` (C#, Go) · `lighting_light_depth` (Rust, C++)                                        | `number` \| `null`                                   |          | Light Depth [range -10..10].                                                                                                                                                                                                                                                                                                    |
| `lightingLightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightingLightIntensity` (C#, Go) · `lighting_light_intensity` (Rust, C++)                            | `number` \| `null`                                   |          | Light Intensity [range 0..4].                                                                                                                                                                                                                                                                                                   |
| `lightingLightPosition` (TypeScript, WebAssembly, Java, Python) · `LightingLightPosition` (C#, Go) · `lighting_light_position` (Rust, C++)                               | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                                                                                                                                                                                                                                                                                                 |
| `lightingLightType` (TypeScript, WebAssembly, Java, Python) · `LightingLightType` (C#, Go) · `lighting_light_type` (Rust, C++)                                           | `integer` \| `null`                                  |          | Light Type (0: Distant Source, 1: Point Source, 2: First Comp Light).                                                                                                                                                                                                                                                           |
| `materialDiffuse` (TypeScript, WebAssembly, Java, Python) · `MaterialDiffuse` (C#, Go) · `material_diffuse` (Rust, C++)                                                  | `number` \| `null`                                   |          | Diffuse Reflection [range 0..2].                                                                                                                                                                                                                                                                                                |
| `materialHighlightSharpness` (TypeScript, WebAssembly, Java, Python) · `MaterialHighlightSharpness` (C#, Go) · `material_highlight_sharpness` (Rust, C++)                | `number` \| `null`                                   |          | Highlight Sharpness [range 1..100].                                                                                                                                                                                                                                                                                             |
| `materialSpecular` (TypeScript, WebAssembly, Java, Python) · `MaterialSpecular` (C#, Go) · `material_specular` (Rust, C++)                                               | `number` \| `null`                                   |          | Specular Reflection [range 0..2].                                                                                                                                                                                                                                                                                               |
| `positionJitterJitterSpeed` (TypeScript, WebAssembly, Java, Python) · `PositionJitterJitterSpeed` (C#, Go) · `position_jitter_jitter_speed` (Rust, C++)                  | `number` \| `null`                                   |          | Jitter Speed [range 0..100].                                                                                                                                                                                                                                                                                                    |
| `positionJitterXJitterAmount` (TypeScript, WebAssembly, Java, Python) · `PositionJitterXJitterAmount` (C#, Go) · `position_jitter_x_jitter_amount` (Rust, C++)           | `number` \| `null`                                   |          | X Jitter Amount [range 0..100].                                                                                                                                                                                                                                                                                                 |
| `positionJitterYJitterAmount` (TypeScript, WebAssembly, Java, Python) · `PositionJitterYJitterAmount` (C#, Go) · `position_jitter_y_jitter_amount` (Rust, C++)           | `number` \| `null`                                   |          | Y Jitter Amount [range 0..100].                                                                                                                                                                                                                                                                                                 |
| `positionJitterYJitterSpeed` (TypeScript, WebAssembly, Java, Python) · `PositionJitterYJitterSpeed` (C#, Go) · `position_jitter_y_jitter_speed` (Rust, C++)              | `number` \| `null`                                   |          | Y Jitter Speed [range 0..100].                                                                                                                                                                                                                                                                                                  |
| `positionJitterZJitterAmount` (TypeScript, WebAssembly, Java, Python) · `PositionJitterZJitterAmount` (C#, Go) · `position_jitter_z_jitter_amount` (Rust, C++)           | `number` \| `null`                                   |          | Z Jitter Amount [range 0..100].                                                                                                                                                                                                                                                                                                 |
| `positionJitterZJitterSpeed` (TypeScript, WebAssembly, Java, Python) · `PositionJitterZJitterSpeed` (C#, Go) · `position_jitter_z_jitter_speed` (Rust, C++)              | `number` \| `null`                                   |          | Z Jitter Speed [range 0..100].                                                                                                                                                                                                                                                                                                  |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                                                 | `number` \| `null`                                   |          | Random Seed [range 0..10000].                                                                                                                                                                                                                                                                                                   |
| `rotationJitterRotJitterSpeed` (TypeScript, WebAssembly, Java, Python) · `RotationJitterRotJitterSpeed` (C#, Go) · `rotation_jitter_rot_jitter_speed` (Rust, C++)        | `number` \| `null`                                   |          | Rot Jitter Speed [range 0..100].                                                                                                                                                                                                                                                                                                |
| `rotationJitterXRotJitterAmount` (TypeScript, WebAssembly, Java, Python) · `RotationJitterXRotJitterAmount` (C#, Go) · `rotation_jitter_x_rot_jitter_amount` (Rust, C++) | `number` \| `null`                                   |          | X Rot Jitter Amount [range 0..360].                                                                                                                                                                                                                                                                                             |
| `rotationJitterYRotJitterAmount` (TypeScript, WebAssembly, Java, Python) · `RotationJitterYRotJitterAmount` (C#, Go) · `rotation_jitter_y_rot_jitter_amount` (Rust, C++) | `number` \| `null`                                   |          | Y Rot Jitter Amount [range 0..360].                                                                                                                                                                                                                                                                                             |
| `rotationJitterYRotJitterSpeed` (TypeScript, WebAssembly, Java, Python) · `RotationJitterYRotJitterSpeed` (C#, Go) · `rotation_jitter_y_rot_jitter_speed` (Rust, C++)    | `number` \| `null`                                   |          | Y Rot Jitter Speed [range 0..100].                                                                                                                                                                                                                                                                                              |
| `rotationJitterZRotJitterAmount` (TypeScript, WebAssembly, Java, Python) · `RotationJitterZRotJitterAmount` (C#, Go) · `rotation_jitter_z_rot_jitter_amount` (Rust, C++) | `number` \| `null`                                   |          | Z Rot Jitter Amount [range 0..360].                                                                                                                                                                                                                                                                                             |
| `rotationJitterZRotJitterSpeed` (TypeScript, WebAssembly, Java, Python) · `RotationJitterZRotJitterSpeed` (C#, Go) · `rotation_jitter_z_rot_jitter_speed` (Rust, C++)    | `number` \| `null`                                   |          | Z Rot Jitter Speed [range 0..100].                                                                                                                                                                                                                                                                                              |
| `rows` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rows` (C#, Go)                                                                                              | `number` \| `null`                                   |          | Rows [range 1..1000].                                                                                                                                                                                                                                                                                                           |
| `rowsAndColumns` (TypeScript, WebAssembly, Java, Python) · `RowsAndColumns` (C#, Go) · `rows_and_columns` (Rust, C++)                                                    | `integer` \| `null`                                  |          | Rows & Columns (0: Independent, 1: Columns Follows Rows).                                                                                                                                                                                                                                                                       |
| `timingRandomness` (TypeScript, WebAssembly, Java, Python) · `TimingRandomness` (C#, Go) · `timing_randomness` (Rust, C++)                                               | `number` \| `null`                                   |          | Timing Randomness [range 0..1].                                                                                                                                                                                                                                                                                                 |
| `transitionWidth` (TypeScript, WebAssembly, Java, Python) · `TransitionWidth` (C#, Go) · `transition_width` (Rust, C++)                                                  | `number` \| `null`                                   |          | Transition Width [range 1..100].                                                                                                                                                                                                                                                                                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGlassWipe {#createGlassWipe}

Create a configured `Glass Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createGlassWipe(
    completion,
    layerToReveal,
    gradientLayer,
    softness,
    displacementAmount
);
```

```ts [WebAssembly]
const result = TransitionEffects.createGlassWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateGlassWipe(completion, layerToReveal, gradientLayer, softness, displacementAmount);
```

```java [Java]
var result = TransitionEffects.createGlassWipe(completion, layerToReveal, gradientLayer, softness, displacementAmount);
```

```python [Python]
result = TransitionEffects.create_glass_wipe(completion, layerToReveal, gradientLayer, softness, displacementAmount)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateGlassWipe(ctx, options.CreateGlassWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_glass_wipe(CreateGlassWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_glass_wipe(completion, layer_to_reveal, gradient_layer, softness, displacement_amount);
```

:::

**Parameters** (the fields of `CreateGlassWipeOptions`)

| Name                                                                                                                             | Type                | Required | Description                            |
| -------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------- |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                                          | `number` \| `null`  |          | Completion [range 0..100].             |
| `displacementAmount` (TypeScript, WebAssembly, Java, Python) · `DisplacementAmount` (C#, Go) · `displacement_amount` (Rust, C++) | `number` \| `null`  |          | Displacement Amount [range -100..100]. |
| `gradientLayer` (TypeScript, WebAssembly, Java, Python) · `GradientLayer` (C#, Go) · `gradient_layer` (Rust, C++)                | `integer` \| `null` |          | Gradient Layer.                        |
| `layerToReveal` (TypeScript, WebAssembly, Java, Python) · `LayerToReveal` (C#, Go) · `layer_to_reveal` (Rust, C++)               | `integer` \| `null` |          | Layer to Reveal.                       |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                              | `number` \| `null`  |          | Softness [range 0..100].               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGradientWipe {#createGradientWipe}

Create a configured `Gradient Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createGradientWipe(
    completion,
    softness,
    gradientLayer,
    gradientPlacement,
    invert
);
```

```ts [WebAssembly]
const result = TransitionEffects.createGradientWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateGradientWipe(completion, softness, gradientLayer, gradientPlacement, invert);
```

```java [Java]
var result = TransitionEffects.createGradientWipe(completion, softness, gradientLayer, gradientPlacement, invert);
```

```python [Python]
result = TransitionEffects.create_gradient_wipe(completion, softness, gradientLayer, gradientPlacement, invert)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateGradientWipe(ctx, options.CreateGradientWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_gradient_wipe(CreateGradientWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_gradient_wipe(completion, softness, gradient_layer, gradient_placement, invert);
```

:::

**Parameters** (the fields of `CreateGradientWipeOptions`)

| Name                                                                                                                          | Type                | Required | Description                                                                            |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------- |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                                       | `number` \| `null`  |          | Transition Completion [range 0..100].                                                  |
| `gradientLayer` (TypeScript, WebAssembly, Java, Python) · `GradientLayer` (C#, Go) · `gradient_layer` (Rust, C++)             | `integer` \| `null` |          | Gradient Layer.                                                                        |
| `gradientPlacement` (TypeScript, WebAssembly, Java, Python) · `GradientPlacement` (C#, Go) · `gradient_placement` (Rust, C++) | `integer` \| `null` |          | Gradient Placement (0: Tile Gradient, 1: Center Gradient, 2: Stretch Gradient to Fit). |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                                               | `boolean` \| `null` |          | Invert Gradient.                                                                       |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                           | `number` \| `null`  |          | Transition Softness [range 0..100].                                                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGridWipe {#createGridWipe}

Create a configured `Grid Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createGridWipe(
    completion,
    center,
    rotation,
    border,
    tiles,
    shape,
    reverse
);
```

```ts [WebAssembly]
const result = TransitionEffects.createGridWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateGridWipe(completion, center, rotation, border, tiles, shape, reverse);
```

```java [Java]
var result = TransitionEffects.createGridWipe(completion, center, rotation, border, tiles, shape, reverse);
```

```python [Python]
result = TransitionEffects.create_grid_wipe(completion, center, rotation, border, tiles, shape, reverse)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateGridWipe(ctx, options.CreateGridWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_grid_wipe(CreateGridWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_grid_wipe(completion, center, rotation, border, tiles, shape, reverse);
```

:::

**Parameters** (the fields of `CreateGridWipeOptions`)

| Name                                                                                    | Type                                                 | Required | Description                                  |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------- |
| `border` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Border` (C#, Go)         | `number` \| `null`                                   |          | Border [range 0..100].                       |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                      |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go) | `number` \| `null`                                   |          | Completion [range 0..100].                   |
| `reverse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reverse` (C#, Go)       | `boolean` \| `null`                                  |          | Reverse Transition.                          |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)     | `number` \| `null`                                   |          | Rotation.                                    |
| `shape` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shape` (C#, Go)           | `integer` \| `null`                                  |          | Shape (0: Doors, 1: Radial, 2: Rectangular). |
| `tiles` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tiles` (C#, Go)           | `number` \| `null`                                   |          | Tiles [range 1..500].                        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createIrisWipe {#createIrisWipe}

Create a configured `Iris Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createIrisWipe(
    center,
    points,
    outerRadius,
    useInnerRadius,
    innerRadius,
    rotation,
    feather
);
```

```ts [WebAssembly]
const result = TransitionEffects.createIrisWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateIrisWipe(center, points, outerRadius, useInnerRadius, innerRadius, rotation, feather);
```

```java [Java]
var result = TransitionEffects.createIrisWipe(center, points, outerRadius, useInnerRadius, innerRadius, rotation, feather);
```

```python [Python]
result = TransitionEffects.create_iris_wipe(center, points, outerRadius, useInnerRadius, innerRadius, rotation, feather)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateIrisWipe(ctx, options.CreateIrisWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_iris_wipe(CreateIrisWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_iris_wipe(center, points, outer_radius, use_inner_radius, inner_radius, rotation, feather);
```

:::

**Parameters** (the fields of `CreateIrisWipeOptions`)

| Name                                                                                                                  | Type                                                 | Required | Description                    |
| --------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------ |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Iris Center.                   |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                                     | `number` \| `null`                                   |          | Feather [range 0..1000].       |
| `innerRadius` (TypeScript, WebAssembly, Java, Python) · `InnerRadius` (C#, Go) · `inner_radius` (Rust, C++)           | `number` \| `null`                                   |          | Inner Radius [range 0..32000]. |
| `outerRadius` (TypeScript, WebAssembly, Java, Python) · `OuterRadius` (C#, Go) · `outer_radius` (Rust, C++)           | `number` \| `null`                                   |          | Outer Radius [range 0..32000]. |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                       | `number` \| `null`                                   |          | Iris Points [range 6..32].     |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                   | `number` \| `null`                                   |          | Rotation.                      |
| `useInnerRadius` (TypeScript, WebAssembly, Java, Python) · `UseInnerRadius` (C#, Go) · `use_inner_radius` (Rust, C++) | `boolean` \| `null`                                  |          | Use Inner Radius.              |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLightWipe {#createLightWipe}

Create a configured `Light Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createLightWipe(
    completion,
    center,
    intensity,
    shape,
    direction,
    colorFromSource,
    color,
    reverse
);
```

```ts [WebAssembly]
const result = TransitionEffects.createLightWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateLightWipe(completion, center, intensity, shape, direction, colorFromSource, color, reverse);
```

```java [Java]
var result = TransitionEffects.createLightWipe(completion, center, intensity, shape, direction, colorFromSource, color, reverse);
```

```python [Python]
result = TransitionEffects.create_light_wipe(completion, center, intensity, shape, direction, colorFromSource, color, reverse)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateLightWipe(ctx, options.CreateLightWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_light_wipe(CreateLightWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_light_wipe(completion, center, intensity, shape, direction, color_from_source, color, reverse);
```

:::

**Parameters** (the fields of `CreateLightWipeOptions`)

| Name                                                                                                                     | Type                                                 | Required | Description                            |
| ------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | -------------------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                            | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Color.                                 |
| `colorFromSource` (TypeScript, WebAssembly, Java, Python) · `ColorFromSource` (C#, Go) · `color_from_source` (Rust, C++) | `boolean` \| `null`                                  |          | Color from Source.                     |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                                  | `number` \| `null`                                   |          | Completion [range 0..100].             |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                                    | `number` \| `null`                                   |          | Direction.                             |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go)                                    | `number` \| `null`                                   |          | Intensity [range 0..1000].             |
| `reverse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reverse` (C#, Go)                                        | `boolean` \| `null`                                  |          | Reverse Transition.                    |
| `shape` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shape` (C#, Go)                                            | `integer` \| `null`                                  |          | Shape (0: Doors, 1: Round, 2: Square). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLinearWipe {#createLinearWipe}

Create a configured `Linear Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createLinearWipe(completion, angle, feather);
```

```ts [WebAssembly]
const result = TransitionEffects.createLinearWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateLinearWipe(completion, angle, feather);
```

```java [Java]
var result = TransitionEffects.createLinearWipe(completion, angle, feather);
```

```python [Python]
result = TransitionEffects.create_linear_wipe(completion, angle, feather)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateLinearWipe(ctx, options.CreateLinearWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_linear_wipe(CreateLinearWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_linear_wipe(completion, angle, feather);
```

:::

**Parameters** (the fields of `CreateLinearWipeOptions`)

| Name                                                                                    | Type               | Required | Description                           |
| --------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------- |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go)           | `number` \| `null` |          | Wipe Angle.                           |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go) | `number` \| `null` |          | Transition Completion [range 0..100]. |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)       | `number` \| `null` |          | Feather [range 0..32000].             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLineSweep {#createLineSweep}

Create a configured `Line Sweep` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createLineSweep(
    completion,
    direction,
    thickness,
    slant,
    flipDirection
);
```

```ts [WebAssembly]
const result = TransitionEffects.createLineSweep(options);
```

```csharp [C#]
var result = TransitionEffects.CreateLineSweep(completion, direction, thickness, slant, flipDirection);
```

```java [Java]
var result = TransitionEffects.createLineSweep(completion, direction, thickness, slant, flipDirection);
```

```python [Python]
result = TransitionEffects.create_line_sweep(completion, direction, thickness, slant, flipDirection)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateLineSweep(ctx, options.CreateLineSweepOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_line_sweep(CreateLineSweepOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_line_sweep(completion, direction, thickness, slant, flip_direction);
```

:::

**Parameters** (the fields of `CreateLineSweepOptions`)

| Name                                                                                                              | Type                | Required | Description                |
| ----------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------- |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                           | `number` \| `null`  |          | Completion [range 0..100]. |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)                             | `number` \| `null`  |          | Direction.                 |
| `flipDirection` (TypeScript, WebAssembly, Java, Python) · `FlipDirection` (C#, Go) · `flip_direction` (Rust, C++) | `boolean` \| `null` |          | Flip Direction.            |
| `slant` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Slant` (C#, Go)                                     | `number` \| `null`  |          | Slant [range -500..500].   |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                             | `number` \| `null`  |          | Thickness [range 1..500].  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLuminanceImageWipe {#createLuminanceImageWipe}

Create a configured `Luminance Image Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createLuminanceImageWipe(
    completion,
    borderSoftness,
    autoSoftness,
    layer,
    property,
    blur,
    inverseGradient
);
```

```ts [WebAssembly]
const result = TransitionEffects.createLuminanceImageWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateLuminanceImageWipe(completion, borderSoftness, autoSoftness, layer, property, blur, inverseGradient);
```

```java [Java]
var result = TransitionEffects.createLuminanceImageWipe(completion, borderSoftness, autoSoftness, layer, property, blur, inverseGradient);
```

```python [Python]
result = TransitionEffects.create_luminance_image_wipe(completion, borderSoftness, autoSoftness, layer, property, blur, inverseGradient)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateLuminanceImageWipe(ctx, options.CreateLuminanceImageWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_luminance_image_wipe(CreateLuminanceImageWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_luminance_image_wipe(completion, border_softness, auto_softness, layer, property, blur, inverse_gradient);
```

:::

**Parameters** (the fields of `CreateLuminanceImageWipeOptions`)

| Name                                                                                                                    | Type                | Required | Description                                                                                |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------ |
| `autoSoftness` (TypeScript, WebAssembly, Java, Python) · `AutoSoftness` (C#, Go) · `auto_softness` (Rust, C++)          | `boolean` \| `null` |          | Auto Softness.                                                                             |
| `blur` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blur` (C#, Go)                                             | `number` \| `null`  |          | Blur [range 0..200].                                                                       |
| `borderSoftness` (TypeScript, WebAssembly, Java, Python) · `BorderSoftness` (C#, Go) · `border_softness` (Rust, C++)    | `number` \| `null`  |          | Border Softness [range 0..100].                                                            |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                                 | `number` \| `null`  |          | Completion [range 0..100].                                                                 |
| `inverseGradient` (TypeScript, WebAssembly, Java, Python) · `InverseGradient` (C#, Go) · `inverse_gradient` (Rust, C++) | `boolean` \| `null` |          | Inverse Gradient.                                                                          |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                           | `integer` \| `null` |          | Layer.                                                                                     |
| `property` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Property` (C#, Go)                                     | `integer` \| `null` |          | Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Saturation). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRadialScaleWipe {#createRadialScaleWipe}

Create a configured `Radial Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createRadialScaleWipe(completion, center, reverse);
```

```ts [WebAssembly]
const result = TransitionEffects.createRadialScaleWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateRadialScaleWipe(completion, center, reverse);
```

```java [Java]
var result = TransitionEffects.createRadialScaleWipe(completion, center, reverse);
```

```python [Python]
result = TransitionEffects.create_radial_scale_wipe(completion, center, reverse)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateRadialScaleWipe(ctx, options.CreateRadialScaleWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_radial_scale_wipe(CreateRadialScaleWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_radial_scale_wipe(completion, center, reverse);
```

:::

**Parameters** (the fields of `CreateRadialScaleWipeOptions`)

| Name                                                                                    | Type                                                 | Required | Description                |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                    |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go) | `number` \| `null`                                   |          | Completion [range 0..100]. |
| `reverse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reverse` (C#, Go)       | `boolean` \| `null`                                  |          | Reverse Transition.        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRadialWipe {#createRadialWipe}

Create a configured `Radial Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createRadialWipe(completion, startAngle, center, wipe, feather);
```

```ts [WebAssembly]
const result = TransitionEffects.createRadialWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateRadialWipe(completion, startAngle, center, wipe, feather);
```

```java [Java]
var result = TransitionEffects.createRadialWipe(completion, startAngle, center, wipe, feather);
```

```python [Python]
result = TransitionEffects.create_radial_wipe(completion, startAngle, center, wipe, feather)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateRadialWipe(ctx, options.CreateRadialWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_radial_wipe(CreateRadialWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_radial_wipe(completion, start_angle, center, wipe, feather);
```

:::

**Parameters** (the fields of `CreateRadialWipeOptions`)

| Name                                                                                                     | Type                                                 | Required | Description                                        |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Wipe Center.                                       |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                  | `number` \| `null`                                   |          | Transition Completion [range 0..100].              |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                        | `number` \| `null`                                   |          | Feather [range 0..32000].                          |
| `startAngle` (TypeScript, WebAssembly, Java, Python) · `StartAngle` (C#, Go) · `start_angle` (Rust, C++) | `number` \| `null`                                   |          | Start Angle.                                       |
| `wipe` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Wipe` (C#, Go)                              | `integer` \| `null`                                  |          | Wipe (0: Clockwise, 1: Counterclockwise, 2: Both). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createScaleWipe {#createScaleWipe}

Create a configured `Scale Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createScaleWipe(stretch, center, direction);
```

```ts [WebAssembly]
const result = TransitionEffects.createScaleWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateScaleWipe(stretch, center, direction);
```

```java [Java]
var result = TransitionEffects.createScaleWipe(stretch, center, direction);
```

```python [Python]
result = TransitionEffects.create_scale_wipe(stretch, center, direction)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateScaleWipe(ctx, options.CreateScaleWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_scale_wipe(CreateScaleWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_scale_wipe(stretch, center, direction);
```

:::

**Parameters** (the fields of `CreateScaleWipeOptions`)

| Name                                                                                  | Type                                                 | Required | Description              |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------ |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                  |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go) | `number` \| `null`                                   |          | Direction.               |
| `stretch` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stretch` (C#, Go)     | `number` \| `null`                                   |          | Stretch [range 0..1000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSerratedWipe {#createSerratedWipe}

Create a configured `Serrated Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createSerratedWipe(
    completion,
    center,
    direction,
    height,
    width,
    shape
);
```

```ts [WebAssembly]
const result = TransitionEffects.createSerratedWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateSerratedWipe(completion, center, direction, height, width, shape);
```

```java [Java]
var result = TransitionEffects.createSerratedWipe(completion, center, direction, height, width, shape);
```

```python [Python]
result = TransitionEffects.create_serrated_wipe(completion, center, direction, height, width, shape)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateSerratedWipe(ctx, options.CreateSerratedWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_serrated_wipe(CreateSerratedWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_serrated_wipe(completion, center, direction, height, width, shape);
```

:::

**Parameters** (the fields of `CreateSerratedWipeOptions`)

| Name                                                                                    | Type                                                 | Required | Description                                        |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                            |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go) | `number` \| `null`                                   |          | Completion [range 0..100].                         |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)   | `number` \| `null`                                   |          | Direction.                                         |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)         | `number` \| `null`                                   |          | Height [range 0..100].                             |
| `shape` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shape` (C#, Go)           | `integer` \| `null`                                  |          | Shape (0: Spikes, 1: RoboJaw, 2: Block, 3: Waves). |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)           | `number` \| `null`                                   |          | Width [range 1..1000].                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTwistWipe {#createTwistWipe}

Create a configured `Twist Wipe` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createTwistWipe(completion, backside, shading, center, axis);
```

```ts [WebAssembly]
const result = TransitionEffects.createTwistWipe(options);
```

```csharp [C#]
var result = TransitionEffects.CreateTwistWipe(completion, backside, shading, center, axis);
```

```java [Java]
var result = TransitionEffects.createTwistWipe(completion, backside, shading, center, axis);
```

```python [Python]
result = TransitionEffects.create_twist_wipe(completion, backside, shading, center, axis)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateTwistWipe(ctx, options.CreateTwistWipeOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_twist_wipe(CreateTwistWipeOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_twist_wipe(completion, backside, shading, center, axis);
```

:::

**Parameters** (the fields of `CreateTwistWipeOptions`)

| Name                                                                                    | Type                                                 | Required | Description                |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------- |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)             | `number` \| `null`                                   |          | Axis.                      |
| `backside` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Backside` (C#, Go)     | `integer` \| `null`                                  |          | Backside.                  |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                    |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go) | `number` \| `null`                                   |          | Completion [range 0..100]. |
| `shading` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shading` (C#, Go)       | `boolean` \| `null`                                  |          | Shading.                   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVenetianBlinds {#createVenetianBlinds}

Create a configured `Venetian Blinds` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createVenetianBlinds(completion, direction, width, feather);
```

```ts [WebAssembly]
const result = TransitionEffects.createVenetianBlinds(options);
```

```csharp [C#]
var result = TransitionEffects.CreateVenetianBlinds(completion, direction, width, feather);
```

```java [Java]
var result = TransitionEffects.createVenetianBlinds(completion, direction, width, feather);
```

```python [Python]
result = TransitionEffects.create_venetian_blinds(completion, direction, width, feather)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateVenetianBlinds(ctx, options.CreateVenetianBlindsOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_venetian_blinds(CreateVenetianBlindsOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_venetian_blinds(completion, direction, width, feather);
```

:::

**Parameters** (the fields of `CreateVenetianBlindsOptions`)

| Name                                                                                    | Type               | Required | Description                           |
| --------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------- |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go) | `number` \| `null` |          | Transition Completion [range 0..100]. |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go)   | `number` \| `null` |          | Direction.                            |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)       | `number` \| `null` |          | Feather [range 0..32000].             |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)           | `number` \| `null` |          | Width [range 1..32000].               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createWarpDissolve {#createWarpDissolve}

Create a configured `Warp Dissolve` Transition effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = TransitionEffects.createWarpDissolve(
    completion,
    layerToReveal,
    reactorLayer,
    reactor,
    smoothness,
    warpAmount,
    warpDirection,
    blendSpan
);
```

```ts [WebAssembly]
const result = TransitionEffects.createWarpDissolve(options);
```

```csharp [C#]
var result = TransitionEffects.CreateWarpDissolve(completion, layerToReveal, reactorLayer, reactor, smoothness, warpAmount, warpDirection, blendSpan);
```

```java [Java]
var result = TransitionEffects.createWarpDissolve(completion, layerToReveal, reactorLayer, reactor, smoothness, warpAmount, warpDirection, blendSpan);
```

```python [Python]
result = TransitionEffects.create_warp_dissolve(completion, layerToReveal, reactorLayer, reactor, smoothness, warpAmount, warpDirection, blendSpan)
```

```go [Go]
result, _, err := client.TransitionEffects.CreateWarpDissolve(ctx, options.CreateWarpDissolveOptions{})
```

```rust [Rust]
let result = TransitionEffects::create_warp_dissolve(CreateWarpDissolveOptions::default())?;
```

```cpp [C++]
auto result = TransitionEffects::create_warp_dissolve(completion, layer_to_reveal, reactor_layer, reactor, smoothness, warp_amount, warp_direction, blend_span);
```

:::

**Parameters** (the fields of `CreateWarpDissolveOptions`)

| Name                                                                                                               | Type                | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ----------------------------------------------------------------------- |
| `blendSpan` (TypeScript, WebAssembly, Java, Python) · `BlendSpan` (C#, Go) · `blend_span` (Rust, C++)              | `number` \| `null`  |          | Blend Span [range 0..100].                                              |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                            | `number` \| `null`  |          | Completion [range 0..100].                                              |
| `layerToReveal` (TypeScript, WebAssembly, Java, Python) · `LayerToReveal` (C#, Go) · `layer_to_reveal` (Rust, C++) | `integer` \| `null` |          | Layer to Reveal.                                                        |
| `reactor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reactor` (C#, Go)                                  | `integer` \| `null` |          | Reactor (0: Brightness, 1: Contrast Differences, 2: Local Differences). |
| `reactorLayer` (TypeScript, WebAssembly, Java, Python) · `ReactorLayer` (C#, Go) · `reactor_layer` (Rust, C++)     | `integer` \| `null` |          | Reactor Layer.                                                          |
| `smoothness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothness` (C#, Go)                            | `number` \| `null`  |          | Smoothness [range 0..200].                                              |
| `warpAmount` (TypeScript, WebAssembly, Java, Python) · `WarpAmount` (C#, Go) · `warp_amount` (Rust, C++)           | `number` \| `null`  |          | Warp Amount [range -1000..1000].                                        |
| `warpDirection` (TypeScript, WebAssembly, Java, Python) · `WarpDirection` (C#, Go) · `warp_direction` (Rust, C++)  | `integer` \| `null` |          | Warp Direction (0: Joint, 1: Opposing, 2: Twisting).                    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
