---
title: ExpressionControlsEffects
outline: [2]
---

# ExpressionControlsEffects

A library class: its methods are called on the class itself.

| Method                                                  | Summary                                                                                                                  |
| ------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------ |
| [create3DPointControl](#create3DPointControl)           | Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.      |
| [createAngleControl](#createAngleControl)               | Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.         |
| [createCheckboxControl](#createCheckboxControl)         | Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.      |
| [createColorControl](#createColorControl)               | Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.         |
| [createDropdownMenuControl](#createDropdownMenuControl) | Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults. |
| [createLayerControl](#createLayerControl)               | Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.         |
| [createPointControl](#createPointControl)               | Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.         |
| [createSliderControl](#createSliderControl)             | Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.        |
| [createStereo3DControls](#createStereo3DControls)       | Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.    |

## create3DPointControl {#create3DPointControl}

Create a configured `3D Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.create3DPointControl(point);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.create3DPointControl(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.Create3DPointControl(point);
```

```java [Java]
var result = ExpressionControlsEffects.create3DPointControl(point);
```

```python [Python]
result = ExpressionControlsEffects.create3_d_point_control(point)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.Create3DPointControl(ctx, options.Create3DPointControlOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create3_d_point_control(Create3DPointControlOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create3_d_point_control(point);
```

:::

**Parameters** (the fields of `Create3DPointControlOptions`)

| Name                                                                          | Type                                                 | Required | Description |
| ----------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------- |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) \| `null` |          | 3D Point.   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createAngleControl {#createAngleControl}

Create a configured `Angle Control` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.createAngleControl(angle);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.createAngleControl(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.CreateAngleControl(angle);
```

```java [Java]
var result = ExpressionControlsEffects.createAngleControl(angle);
```

```python [Python]
result = ExpressionControlsEffects.create_angle_control(angle)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.CreateAngleControl(ctx, options.CreateAngleControlOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create_angle_control(CreateAngleControlOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create_angle_control(angle);
```

:::

**Parameters** (the fields of `CreateAngleControlOptions`)

| Name                                                                          | Type               | Required | Description |
| ----------------------------------------------------------------------------- | ------------------ | -------- | ----------- |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number` \| `null` |          | Angle.      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCheckboxControl {#createCheckboxControl}

Create a configured `Checkbox Control` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.createCheckboxControl(checkbox);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.createCheckboxControl(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.CreateCheckboxControl(checkbox);
```

```java [Java]
var result = ExpressionControlsEffects.createCheckboxControl(checkbox);
```

```python [Python]
result = ExpressionControlsEffects.create_checkbox_control(checkbox)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.CreateCheckboxControl(ctx, options.CreateCheckboxControlOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create_checkbox_control(CreateCheckboxControlOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create_checkbox_control(checkbox);
```

:::

**Parameters** (the fields of `CreateCheckboxControlOptions`)

| Name                                                                                | Type                | Required | Description |
| ----------------------------------------------------------------------------------- | ------------------- | -------- | ----------- |
| `checkbox` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Checkbox` (C#, Go) | `boolean` \| `null` |          | Checkbox.   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorControl {#createColorControl}

Create a configured `Color Control` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.createColorControl(color);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.createColorControl(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.CreateColorControl(color);
```

```java [Java]
var result = ExpressionControlsEffects.createColorControl(color);
```

```python [Python]
result = ExpressionControlsEffects.create_color_control(color)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.CreateColorControl(ctx, options.CreateColorControlOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create_color_control(CreateColorControlOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create_color_control(color);
```

:::

**Parameters** (the fields of `CreateColorControlOptions`)

| Name                                                                          | Type                                               | Required | Description |
| ----------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color.      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDropdownMenuControl {#createDropdownMenuControl}

Create a configured `Dropdown Menu Control` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.createDropdownMenuControl(menu);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.createDropdownMenuControl(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.CreateDropdownMenuControl(menu);
```

```java [Java]
var result = ExpressionControlsEffects.createDropdownMenuControl(menu);
```

```python [Python]
result = ExpressionControlsEffects.create_dropdown_menu_control(menu)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.CreateDropdownMenuControl(ctx, options.CreateDropdownMenuControlOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create_dropdown_menu_control(CreateDropdownMenuControlOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create_dropdown_menu_control(menu);
```

:::

**Parameters** (the fields of `CreateDropdownMenuControlOptions`)

| Name                                                                        | Type                | Required | Description                             |
| --------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------- |
| `menu` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Menu` (C#, Go) | `integer` \| `null` |          | Menu (0: Item 1, 1: Item 2, 2: Item 3). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createLayerControl {#createLayerControl}

Create a configured `Layer Control` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.createLayerControl(layer);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.createLayerControl(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.CreateLayerControl(layer);
```

```java [Java]
var result = ExpressionControlsEffects.createLayerControl(layer);
```

```python [Python]
result = ExpressionControlsEffects.create_layer_control(layer)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.CreateLayerControl(ctx, options.CreateLayerControlOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create_layer_control(CreateLayerControlOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create_layer_control(layer);
```

:::

**Parameters** (the fields of `CreateLayerControlOptions`)

| Name                                                                          | Type                | Required | Description |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ----------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` \| `null` |          | Layer.      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPointControl {#createPointControl}

Create a configured `Point Control` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.createPointControl(point);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.createPointControl(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.CreatePointControl(point);
```

```java [Java]
var result = ExpressionControlsEffects.createPointControl(point);
```

```python [Python]
result = ExpressionControlsEffects.create_point_control(point)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.CreatePointControl(ctx, options.CreatePointControlOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create_point_control(CreatePointControlOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create_point_control(point);
```

:::

**Parameters** (the fields of `CreatePointControlOptions`)

| Name                                                                          | Type                                                 | Required | Description |
| ----------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------- |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Point.      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createSliderControl {#createSliderControl}

Create a configured `Slider Control` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.createSliderControl(slider);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.createSliderControl(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.CreateSliderControl(slider);
```

```java [Java]
var result = ExpressionControlsEffects.createSliderControl(slider);
```

```python [Python]
result = ExpressionControlsEffects.create_slider_control(slider)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.CreateSliderControl(ctx, options.CreateSliderControlOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create_slider_control(CreateSliderControlOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create_slider_control(slider);
```

:::

**Parameters** (the fields of `CreateSliderControlOptions`)

| Name                                                                            | Type               | Required | Description                       |
| ------------------------------------------------------------------------------- | ------------------ | -------- | --------------------------------- |
| `slider` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Slider` (C#, Go) | `number` \| `null` |          | Slider [range -1000000..1000000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createStereo3DControls {#createStereo3DControls}

Create a configured `Stereo 3D Controls` Expression Controls effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ExpressionControlsEffects.createStereo3DControls(
    configuration,
    sceneDepth,
    convergence,
    convergenceOf,
    zOffset
);
```

```ts [WebAssembly]
const result = ExpressionControlsEffects.createStereo3DControls(options);
```

```csharp [C#]
var result = ExpressionControlsEffects.CreateStereo3DControls(configuration, sceneDepth, convergence, convergenceOf, zOffset);
```

```java [Java]
var result = ExpressionControlsEffects.createStereo3DControls(configuration, sceneDepth, convergence, convergenceOf, zOffset);
```

```python [Python]
result = ExpressionControlsEffects.create_stereo3_d_controls(configuration, sceneDepth, convergence, convergenceOf, zOffset)
```

```go [Go]
result, _, err := client.ExpressionControlsEffects.CreateStereo3DControls(ctx, options.CreateStereo3DControlsOptions{})
```

```rust [Rust]
let result = ExpressionControlsEffects::create_stereo3_d_controls(CreateStereo3DControlsOptions::default())?;
```

```cpp [C++]
auto result = ExpressionControlsEffects::create_stereo3_d_controls(configuration, scene_depth, convergence, convergence_of, z_offset);
```

:::

**Parameters** (the fields of `CreateStereo3DControlsOptions`)

| Name                                                                                                              | Type                | Required | Description                                                                         |
| ----------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------------------- |
| `configuration` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Configuration` (C#, Go)                     | `integer` \| `null` |          | Configuration (0: Stereo Pair (Left & Right), 1: Center & Right, 2: Center & Left). |
| `convergence` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Convergence` (C#, Go)                         | `boolean` \| `null` |          | Enable Convergence.                                                                 |
| `convergenceOf` (TypeScript, WebAssembly, Java, Python) · `ConvergenceOf` (C#, Go) · `convergence_of` (Rust, C++) | `integer` \| `null` |          | Convergence Of (0: Camera Point of Interest, 1: Camera Zoom Plane).                 |
| `sceneDepth` (TypeScript, WebAssembly, Java, Python) · `SceneDepth` (C#, Go) · `scene_depth` (Rust, C++)          | `number` \| `null`  |          | Stereo Scene Depth [range 0..100].                                                  |
| `zOffset` (TypeScript, WebAssembly, Java, Python) · `ZOffset` (C#, Go) · `z_offset` (Rust, C++)                   | `number` \| `null`  |          | Convergence Z Offset [range -100000..100000].                                       |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
