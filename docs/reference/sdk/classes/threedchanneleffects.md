---
title: ThreeDChannelEffects
outline: [2]
---

# ThreeDChannelEffects

A library class: its methods are called on the class itself.

| Method                                            | Summary                                                                                                      |
| ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| [create3DChannelExtract](#create3DChannelExtract) | Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults. |
| [create3DLayerInstance](#create3DLayerInstance)   | Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.  |
| [createCryptomatte](#createCryptomatte)           | Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.        |
| [createDepthMatte](#createDepthMatte)             | Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.        |
| [createDepthOfField](#createDepthOfField)         | Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.     |
| [createEXtractoR](#createEXtractoR)               | Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.          |
| [createFog3D](#createFog3D)                       | Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.             |
| [createIDentifier](#createIDentifier)             | Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.         |
| [createIDMatte](#createIDMatte)                   | Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.           |

## create3DChannelExtract {#create3DChannelExtract}

Create a configured `3D Channel Extract` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.create3DChannelExtract(
    channel,
    blackPoint,
    whitePoint,
    clampOutput,
    invertDepthMap,
    antialias
);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.create3DChannelExtract(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.Create3DChannelExtract(channel, blackPoint, whitePoint, clampOutput, invertDepthMap, antialias);
```

```java [Java]
var result = ThreeDChannelEffects.create3DChannelExtract(channel, blackPoint, whitePoint, clampOutput, invertDepthMap, antialias);
```

```python [Python]
result = ThreeDChannelEffects.create3_d_channel_extract(channel, blackPoint, whitePoint, clampOutput, invertDepthMap, antialias)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.Create3DChannelExtract(ctx, options.Create3DChannelExtractOptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create3_d_channel_extract(Create3DChannelExtractOptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create3_d_channel_extract(channel, black_point, white_point, clamp_output, invert_depth_map, antialias);
```

:::

**Parameters** (the fields of `Create3DChannelExtractOptions`)

| Name                                                                                                                  | Type                | Required | Description                                                                                                                                 |
| --------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `antialias` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Antialias` (C#, Go)                                 | `boolean` \| `null` |          | Anti-alias.                                                                                                                                 |
| `blackPoint` (TypeScript, WebAssembly, Java, Python) · `BlackPoint` (C#, Go) · `black_point` (Rust, C++)              | `number` \| `null`  |          | Black Point [range -1000000..1000000].                                                                                                      |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                                     | `integer` \| `null` |          | 3D Channel (0: Z-Depth, 1: Object ID, 2: Texture UV, 3: Surface Normals, 4: Coverage, 5: Background RGB, 6: Unclamped RGB, 7: Material ID). |
| `clampOutput` (TypeScript, WebAssembly, Java, Python) · `ClampOutput` (C#, Go) · `clamp_output` (Rust, C++)           | `boolean` \| `null` |          | Clamp Output.                                                                                                                               |
| `invertDepthMap` (TypeScript, WebAssembly, Java, Python) · `InvertDepthMap` (C#, Go) · `invert_depth_map` (Rust, C++) | `boolean` \| `null` |          | Invert Depth Map.                                                                                                                           |
| `whitePoint` (TypeScript, WebAssembly, Java, Python) · `WhitePoint` (C#, Go) · `white_point` (Rust, C++)              | `number` \| `null`  |          | White Point [range -1000000..1000000].                                                                                                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## create3DLayerInstance {#create3DLayerInstance}

Create a configured `3D Layer Instance` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.create3DLayerInstance(layer);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.create3DLayerInstance(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.Create3DLayerInstance(layer);
```

```java [Java]
var result = ThreeDChannelEffects.create3DLayerInstance(layer);
```

```python [Python]
result = ThreeDChannelEffects.create3_d_layer_instance(layer)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.Create3DLayerInstance(ctx, options.Create3DLayerInstanceOptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create3_d_layer_instance(Create3DLayerInstanceOptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create3_d_layer_instance(layer);
```

:::

**Parameters** (the fields of `Create3DLayerInstanceOptions`)

| Name                                                                          | Type                | Required | Description |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ----------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` \| `null` |          | Layer.      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCryptomatte {#createCryptomatte}

Create a configured `Cryptomatte` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.createCryptomatte(
    layer,
    selection,
    display,
    matteOnly,
    layerName
);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.createCryptomatte(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.CreateCryptomatte(layer, selection, display, matteOnly, layerName);
```

```java [Java]
var result = ThreeDChannelEffects.createCryptomatte(layer, selection, display, matteOnly, layerName);
```

```python [Python]
result = ThreeDChannelEffects.create_cryptomatte(layer, selection, display, matteOnly, layerName)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.CreateCryptomatte(ctx, options.CreateCryptomatteOptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create_cryptomatte(CreateCryptomatteOptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create_cryptomatte(layer, selection, display, matte_only, layer_name);
```

:::

**Parameters** (the fields of `CreateCryptomatteOptions`)

| Name                                                                                                  | Type                | Required | Description                                                 |
| ----------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------- |
| `display` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Display` (C#, Go)                     | `integer` \| `null` |          | Display (0: Colors, 1: Matte, 2: Preview).                  |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer` \| `null` |          | Layer (0: CryptoObject, 1: CryptoMaterial, 2: CryptoAsset). |
| `layerName` (TypeScript, WebAssembly, Java, Python) · `LayerName` (C#, Go) · `layer_name` (Rust, C++) | `string` \| `null`  |          | Layer Name.                                                 |
| `matteOnly` (TypeScript, WebAssembly, Java, Python) · `MatteOnly` (C#, Go) · `matte_only` (Rust, C++) | `boolean` \| `null` |          | Matte Only.                                                 |
| `selection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Selection` (C#, Go)                 | `string` \| `null`  |          | Selection.                                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDepthMatte {#createDepthMatte}

Create a configured `Depth Matte` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.createDepthMatte(depth, feather, invert);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.createDepthMatte(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.CreateDepthMatte(depth, feather, invert);
```

```java [Java]
var result = ThreeDChannelEffects.createDepthMatte(depth, feather, invert);
```

```python [Python]
result = ThreeDChannelEffects.create_depth_matte(depth, feather, invert)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.CreateDepthMatte(ctx, options.CreateDepthMatteOptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create_depth_matte(CreateDepthMatteOptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create_depth_matte(depth, feather, invert);
```

:::

**Parameters** (the fields of `CreateDepthMatteOptions`)

| Name                                                                              | Type                | Required | Description                      |
| --------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------- |
| `depth` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Depth` (C#, Go)     | `number` \| `null`  |          | Depth [range -1000000..1000000]. |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go) | `number` \| `null`  |          | Feather [range 0..1000000].      |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)   | `boolean` \| `null` |          | Invert.                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createDepthOfField {#createDepthOfField}

Create a configured `Depth of Field` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.createDepthOfField(
    focalPlane,
    maximumRadius,
    focalPlaneThickness,
    focalBias
);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.createDepthOfField(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.CreateDepthOfField(focalPlane, maximumRadius, focalPlaneThickness, focalBias);
```

```java [Java]
var result = ThreeDChannelEffects.createDepthOfField(focalPlane, maximumRadius, focalPlaneThickness, focalBias);
```

```python [Python]
result = ThreeDChannelEffects.create_depth_of_field(focalPlane, maximumRadius, focalPlaneThickness, focalBias)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.CreateDepthOfField(ctx, options.CreateDepthOfFieldOptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create_depth_of_field(CreateDepthOfFieldOptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create_depth_of_field(focal_plane, maximum_radius, focal_plane_thickness, focal_bias);
```

:::

**Parameters** (the fields of `CreateDepthOfFieldOptions`)

| Name                                                                                                                                 | Type               | Required | Description                               |
| ------------------------------------------------------------------------------------------------------------------------------------ | ------------------ | -------- | ----------------------------------------- |
| `focalBias` (TypeScript, WebAssembly, Java, Python) · `FocalBias` (C#, Go) · `focal_bias` (Rust, C++)                                | `number` \| `null` |          | Focal Bias [range 0..100].                |
| `focalPlane` (TypeScript, WebAssembly, Java, Python) · `FocalPlane` (C#, Go) · `focal_plane` (Rust, C++)                             | `number` \| `null` |          | Focal Plane [range -1000000..1000000].    |
| `focalPlaneThickness` (TypeScript, WebAssembly, Java, Python) · `FocalPlaneThickness` (C#, Go) · `focal_plane_thickness` (Rust, C++) | `number` \| `null` |          | Focal Plane Thickness [range 0..1000000]. |
| `maximumRadius` (TypeScript, WebAssembly, Java, Python) · `MaximumRadius` (C#, Go) · `maximum_radius` (Rust, C++)                    | `number` \| `null` |          | Maximum Radius [range 0..500].            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createEXtractoR {#createEXtractoR}

Create a configured `EXtractoR` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.createEXtractoR(
    red,
    green,
    blue,
    alpha,
    blackPoint,
    whitePoint,
    unMult,
    clip
);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.createEXtractoR(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.CreateEXtractoR(red, green, blue, alpha, blackPoint, whitePoint, unMult, clip);
```

```java [Java]
var result = ThreeDChannelEffects.createEXtractoR(red, green, blue, alpha, blackPoint, whitePoint, unMult, clip);
```

```python [Python]
result = ThreeDChannelEffects.create_e_xtracto_r(red, green, blue, alpha, blackPoint, whitePoint, unMult, clip)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.CreateEXtractoR(ctx, options.CreateEXtractoROptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create_e_xtracto_r(CreateEXtractoROptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create_e_xtracto_r(red, green, blue, alpha, black_point, white_point, un_mult, clip);
```

:::

**Parameters** (the fields of `CreateEXtractoROptions`)

| Name                                                                                                     | Type                | Required | Description                            |
| -------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)                            | `string` \| `null`  |          | Alpha.                                 |
| `blackPoint` (TypeScript, WebAssembly, Java, Python) · `BlackPoint` (C#, Go) · `black_point` (Rust, C++) | `number` \| `null`  |          | Black Point [range -1000000..1000000]. |
| `blue` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blue` (C#, Go)                              | `string` \| `null`  |          | Blue.                                  |
| `clip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clip` (C#, Go)                              | `boolean` \| `null` |          | Clip.                                  |
| `green` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Green` (C#, Go)                            | `string` \| `null`  |          | Green.                                 |
| `red` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Red` (C#, Go)                                | `string` \| `null`  |          | Red.                                   |
| `unMult` (TypeScript, WebAssembly, Java, Python) · `UnMult` (C#, Go) · `un_mult` (Rust, C++)             | `boolean` \| `null` |          | UnMult.                                |
| `whitePoint` (TypeScript, WebAssembly, Java, Python) · `WhitePoint` (C#, Go) · `white_point` (Rust, C++) | `number` \| `null`  |          | White Point [range -1000000..1000000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFog3D {#createFog3D}

Create a configured `Fog 3D` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.createFog3D(
    fogColor,
    fogStartDepth,
    fogEndDepth,
    fogOpacity,
    scatteringDensity,
    foggyBackground,
    gradientLayer,
    layerContribution
);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.createFog3D(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.CreateFog3D(fogColor, fogStartDepth, fogEndDepth, fogOpacity, scatteringDensity, foggyBackground, gradientLayer, layerContribution);
```

```java [Java]
var result = ThreeDChannelEffects.createFog3D(fogColor, fogStartDepth, fogEndDepth, fogOpacity, scatteringDensity, foggyBackground, gradientLayer, layerContribution);
```

```python [Python]
result = ThreeDChannelEffects.create_fog3_d(fogColor, fogStartDepth, fogEndDepth, fogOpacity, scatteringDensity, foggyBackground, gradientLayer, layerContribution)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.CreateFog3D(ctx, options.CreateFog3DOptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create_fog3_d(CreateFog3DOptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create_fog3_d(fog_color, fog_start_depth, fog_end_depth, fog_opacity, scattering_density, foggy_background, gradient_layer, layer_contribution);
```

:::

**Parameters** (the fields of `CreateFog3DOptions`)

| Name                                                                                                                          | Type                                               | Required | Description                                |
| ----------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------ |
| `fogColor` (TypeScript, WebAssembly, Java, Python) · `FogColor` (C#, Go) · `fog_color` (Rust, C++)                            | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Fog Color.                                 |
| `fogEndDepth` (TypeScript, WebAssembly, Java, Python) · `FogEndDepth` (C#, Go) · `fog_end_depth` (Rust, C++)                  | `number` \| `null`                                 |          | Fog End Depth [range -1000000..1000000].   |
| `fogOpacity` (TypeScript, WebAssembly, Java, Python) · `FogOpacity` (C#, Go) · `fog_opacity` (Rust, C++)                      | `number` \| `null`                                 |          | Fog Opacity [range 0..100].                |
| `fogStartDepth` (TypeScript, WebAssembly, Java, Python) · `FogStartDepth` (C#, Go) · `fog_start_depth` (Rust, C++)            | `number` \| `null`                                 |          | Fog Start Depth [range -1000000..1000000]. |
| `foggyBackground` (TypeScript, WebAssembly, Java, Python) · `FoggyBackground` (C#, Go) · `foggy_background` (Rust, C++)       | `boolean` \| `null`                                |          | Foggy Background.                          |
| `gradientLayer` (TypeScript, WebAssembly, Java, Python) · `GradientLayer` (C#, Go) · `gradient_layer` (Rust, C++)             | `integer` \| `null`                                |          | Gradient Layer.                            |
| `layerContribution` (TypeScript, WebAssembly, Java, Python) · `LayerContribution` (C#, Go) · `layer_contribution` (Rust, C++) | `number` \| `null`                                 |          | Layer Contribution [range 0..100].         |
| `scatteringDensity` (TypeScript, WebAssembly, Java, Python) · `ScatteringDensity` (C#, Go) · `scattering_density` (Rust, C++) | `number` \| `null`                                 |          | Scattering Density [range 0..100].         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createIDentifier {#createIDentifier}

Create a configured `IDentifier` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.createIDentifier(channelType, display, id);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.createIDentifier(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.CreateIDentifier(channelType, display, id);
```

```java [Java]
var result = ThreeDChannelEffects.createIDentifier(channelType, display, id);
```

```python [Python]
result = ThreeDChannelEffects.create_i_dentifier(channelType, display, id)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.CreateIDentifier(ctx, options.CreateIDentifierOptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create_i_dentifier(CreateIDentifierOptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create_i_dentifier(channel_type, display, id);
```

:::

**Parameters** (the fields of `CreateIDentifierOptions`)

| Name                                                                                                        | Type                | Required | Description                                                 |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------- |
| `channelType` (TypeScript, WebAssembly, Java, Python) · `ChannelType` (C#, Go) · `channel_type` (Rust, C++) | `integer` \| `null` |          | Channel Type (0: Object ID, 1: Material ID).                |
| `display` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Display` (C#, Go)                           | `integer` \| `null` |          | Display (0: Colors, 1: Luma Matte, 2: Alpha Matte, 3: Raw). |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                                     | `number` \| `null`  |          | ID [range 0..65535].                                        |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createIDMatte {#createIDMatte}

Create a configured `ID Matte` 3D Channel effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = ThreeDChannelEffects.createIDMatte(
    auxChannel,
    idSelection,
    feather,
    invert,
    useCoverage
);
```

```ts [WebAssembly]
const result = ThreeDChannelEffects.createIDMatte(options);
```

```csharp [C#]
var result = ThreeDChannelEffects.CreateIDMatte(auxChannel, idSelection, feather, invert, useCoverage);
```

```java [Java]
var result = ThreeDChannelEffects.createIDMatte(auxChannel, idSelection, feather, invert, useCoverage);
```

```python [Python]
result = ThreeDChannelEffects.create_id_matte(auxChannel, idSelection, feather, invert, useCoverage)
```

```go [Go]
result, _, err := client.ThreeDChannelEffects.CreateIDMatte(ctx, options.CreateIDMatteOptions{})
```

```rust [Rust]
let result = ThreeDChannelEffects::create_id_matte(CreateIDMatteOptions::default())?;
```

```cpp [C++]
auto result = ThreeDChannelEffects::create_id_matte(aux_channel, id_selection, feather, invert, use_coverage);
```

:::

**Parameters** (the fields of `CreateIDMatteOptions`)

| Name                                                                                                        | Type                | Required | Description                                  |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------- |
| `auxChannel` (TypeScript, WebAssembly, Java, Python) · `AuxChannel` (C#, Go) · `aux_channel` (Rust, C++)    | `integer` \| `null` |          | Aux. Channel (0: Object ID, 1: Material ID). |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                           | `number` \| `null`  |          | Feather [range 0..100].                      |
| `idSelection` (TypeScript, WebAssembly, Java, Python) · `IdSelection` (C#, Go) · `id_selection` (Rust, C++) | `number` \| `null`  |          | ID Selection [range 0..65535].               |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)                             | `boolean` \| `null` |          | Invert.                                      |
| `useCoverage` (TypeScript, WebAssembly, Java, Python) · `UseCoverage` (C#, Go) · `use_coverage` (Rust, C++) | `boolean` \| `null` |          | Use Coverage.                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
