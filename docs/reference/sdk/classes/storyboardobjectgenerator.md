---
title: StoryboardObjectGenerator
outline: [2]
---

# StoryboardObjectGenerator

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Derived classes: [World](/reference/sdk/classes/world).

| Method                                      | Summary                                                                                                                                                                         |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [createEffectLayer](#createEffectLayer)     | Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects). |
| [createEffectLayer2d](#createEffectLayer2d) | Resolve or create a storyboard layer and bind it to the 2D effect-layer model.                                                                                                  |
| [createEffectLayer3d](#createEffectLayer3d) | Resolve or create a storyboard layer and bind it to the 3D effect-layer model.                                                                                                  |
| [getEffectLayer](#getEffectLayer)           | Resolve or create a storyboard layer and bind it to the effect-layer model.                                                                                                     |
| [getEffectLayer2d](#getEffectLayer2d)       | Resolve or create a storyboard layer and bind it to the 2D effect-layer model.                                                                                                  |
| [getEffectLayer3d](#getEffectLayer3d)       | Resolve or create a storyboard layer and bind it to the 3D effect-layer model.                                                                                                  |
| [getLayer2d](#getLayer2d)                   | Resolve or create a storyboard layer by name or index and bind it to the 2D object model.                                                                                       |
| [getLayer3d](#getLayer3d)                   | Resolve or create a storyboard layer by name or index and bind it to the 3D object model.                                                                                       |

## createEffectLayer {#createEffectLayer}

Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).

::: code-group

```ts [TypeScript]
const result = storyboardObjectGenerator.createEffectLayer();
const result = storyboardObjectGenerator.createEffectLayer(index);
const result = storyboardObjectGenerator.createEffectLayer(index, options);
```

```ts [WebAssembly]
const result = storyboardObjectGenerator.createEffectLayer(options);
```

```csharp [C#]
var result = storyboardObjectGenerator.CreateEffectLayer();
var result = storyboardObjectGenerator.CreateEffectLayer(index);
var result = storyboardObjectGenerator.CreateEffectLayer(index, options);
```

```java [Java]
var result = storyboardObjectGenerator.createEffectLayer();
var result = storyboardObjectGenerator.createEffectLayer(index);
var result = storyboardObjectGenerator.createEffectLayer(index, options);
```

```python [Python]
result = storyboard_object_generator.create_effect_layer()
result = storyboard_object_generator.create_effect_layer(index)
result = storyboard_object_generator.create_effect_layer(index, options)
```

```go [Go]
result, _, err := storyboardObjectGenerator.CreateEffectLayer(ctx, options.EffectLayerCreateOptions{})
```

```rust [Rust]
let result = storyboard_object_generator.create_effect_layer(EffectLayerCreateOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_generator.create_effect_layer();
auto result = storyboard_object_generator.create_effect_layer(index);
auto result = storyboard_object_generator.create_effect_layer(index, options);
```

:::

**Parameters** (the fields of `EffectLayerCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up.                                                        |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use. |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer.                    |

**Returns** [EffectLayer](/reference/sdk/classes/effectlayer): Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).

## createEffectLayer2d {#createEffectLayer2d}

Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

::: code-group

```ts [TypeScript]
const result = storyboardObjectGenerator.createEffectLayer2d();
const result = storyboardObjectGenerator.createEffectLayer2d(index);
const result = storyboardObjectGenerator.createEffectLayer2d(index, options);
```

```ts [WebAssembly]
const result = storyboardObjectGenerator.createEffectLayer2d(options);
```

```csharp [C#]
var result = storyboardObjectGenerator.CreateEffectLayer2d();
var result = storyboardObjectGenerator.CreateEffectLayer2d(index);
var result = storyboardObjectGenerator.CreateEffectLayer2d(index, options);
```

```java [Java]
var result = storyboardObjectGenerator.createEffectLayer2d();
var result = storyboardObjectGenerator.createEffectLayer2d(index);
var result = storyboardObjectGenerator.createEffectLayer2d(index, options);
```

```python [Python]
result = storyboard_object_generator.create_effect_layer2d()
result = storyboard_object_generator.create_effect_layer2d(index)
result = storyboard_object_generator.create_effect_layer2d(index, options)
```

```go [Go]
result, _, err := storyboardObjectGenerator.CreateEffectLayer2d(ctx, options.EffectLayerCreateOptions{})
```

```rust [Rust]
let result = storyboard_object_generator.create_effect_layer2d(EffectLayerCreateOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_generator.create_effect_layer2d();
auto result = storyboard_object_generator.create_effect_layer2d(index);
auto result = storyboard_object_generator.create_effect_layer2d(index, options);
```

:::

**Parameters** (the fields of `EffectLayerCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up.                                                        |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use. |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer.                    |

**Returns** [EffectLayer2d](/reference/sdk/classes/effectlayer2d): Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

## createEffectLayer3d {#createEffectLayer3d}

Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

::: code-group

```ts [TypeScript]
const result = storyboardObjectGenerator.createEffectLayer3d();
const result = storyboardObjectGenerator.createEffectLayer3d(index);
const result = storyboardObjectGenerator.createEffectLayer3d(index, options);
```

```ts [WebAssembly]
const result = storyboardObjectGenerator.createEffectLayer3d(options);
```

```csharp [C#]
var result = storyboardObjectGenerator.CreateEffectLayer3d();
var result = storyboardObjectGenerator.CreateEffectLayer3d(index);
var result = storyboardObjectGenerator.CreateEffectLayer3d(index, options);
```

```java [Java]
var result = storyboardObjectGenerator.createEffectLayer3d();
var result = storyboardObjectGenerator.createEffectLayer3d(index);
var result = storyboardObjectGenerator.createEffectLayer3d(index, options);
```

```python [Python]
result = storyboard_object_generator.create_effect_layer3d()
result = storyboard_object_generator.create_effect_layer3d(index)
result = storyboard_object_generator.create_effect_layer3d(index, options)
```

```go [Go]
result, _, err := storyboardObjectGenerator.CreateEffectLayer3d(ctx, options.EffectLayerCreateOptions{})
```

```rust [Rust]
let result = storyboard_object_generator.create_effect_layer3d(EffectLayerCreateOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_generator.create_effect_layer3d();
auto result = storyboard_object_generator.create_effect_layer3d(index);
auto result = storyboard_object_generator.create_effect_layer3d(index, options);
```

:::

**Parameters** (the fields of `EffectLayerCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up.                                                        |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use. |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer.                    |

**Returns** [EffectLayer3d](/reference/sdk/classes/effectlayer3d): Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

## getEffectLayer {#getEffectLayer}

Resolve or create a storyboard layer and bind it to the effect-layer model.

::: code-group

```ts [TypeScript]
const result = storyboardObjectGenerator.getEffectLayer();
const result = storyboardObjectGenerator.getEffectLayer(index);
const result = storyboardObjectGenerator.getEffectLayer(index, options);
```

```ts [WebAssembly]
const result = storyboardObjectGenerator.getEffectLayer(options);
```

```csharp [C#]
var result = storyboardObjectGenerator.GetEffectLayer();
var result = storyboardObjectGenerator.GetEffectLayer(index);
var result = storyboardObjectGenerator.GetEffectLayer(index, options);
```

```java [Java]
var result = storyboardObjectGenerator.getEffectLayer();
var result = storyboardObjectGenerator.getEffectLayer(index);
var result = storyboardObjectGenerator.getEffectLayer(index, options);
```

```python [Python]
result = storyboard_object_generator.get_effect_layer()
result = storyboard_object_generator.get_effect_layer(index)
result = storyboard_object_generator.get_effect_layer(index, options)
```

```go [Go]
result, _, err := storyboardObjectGenerator.GetEffectLayer(ctx, options.EffectLayerCreateOptions{})
```

```rust [Rust]
let result = storyboard_object_generator.get_effect_layer(EffectLayerCreateOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_generator.get_effect_layer();
auto result = storyboard_object_generator.get_effect_layer(index);
auto result = storyboard_object_generator.get_effect_layer(index, options);
```

:::

**Parameters** (the fields of `EffectLayerCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up.                                                        |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use. |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer.                    |

**Returns** [EffectLayer](/reference/sdk/classes/effectlayer): Resolve or create a storyboard layer and bind it to the effect-layer model.

## getEffectLayer2d {#getEffectLayer2d}

Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

::: code-group

```ts [TypeScript]
const result = storyboardObjectGenerator.getEffectLayer2d();
const result = storyboardObjectGenerator.getEffectLayer2d(index);
const result = storyboardObjectGenerator.getEffectLayer2d(index, options);
```

```ts [WebAssembly]
const result = storyboardObjectGenerator.getEffectLayer2d(options);
```

```csharp [C#]
var result = storyboardObjectGenerator.GetEffectLayer2d();
var result = storyboardObjectGenerator.GetEffectLayer2d(index);
var result = storyboardObjectGenerator.GetEffectLayer2d(index, options);
```

```java [Java]
var result = storyboardObjectGenerator.getEffectLayer2d();
var result = storyboardObjectGenerator.getEffectLayer2d(index);
var result = storyboardObjectGenerator.getEffectLayer2d(index, options);
```

```python [Python]
result = storyboard_object_generator.get_effect_layer2d()
result = storyboard_object_generator.get_effect_layer2d(index)
result = storyboard_object_generator.get_effect_layer2d(index, options)
```

```go [Go]
result, _, err := storyboardObjectGenerator.GetEffectLayer2d(ctx, options.EffectLayerCreateOptions{})
```

```rust [Rust]
let result = storyboard_object_generator.get_effect_layer2d(EffectLayerCreateOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_generator.get_effect_layer2d();
auto result = storyboard_object_generator.get_effect_layer2d(index);
auto result = storyboard_object_generator.get_effect_layer2d(index, options);
```

:::

**Parameters** (the fields of `EffectLayerCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up.                                                        |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use. |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer.                    |

**Returns** [EffectLayer2d](/reference/sdk/classes/effectlayer2d): Resolve or create a storyboard layer and bind it to the 2D effect-layer model.

## getEffectLayer3d {#getEffectLayer3d}

Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

::: code-group

```ts [TypeScript]
const result = storyboardObjectGenerator.getEffectLayer3d();
const result = storyboardObjectGenerator.getEffectLayer3d(index);
const result = storyboardObjectGenerator.getEffectLayer3d(index, options);
```

```ts [WebAssembly]
const result = storyboardObjectGenerator.getEffectLayer3d(options);
```

```csharp [C#]
var result = storyboardObjectGenerator.GetEffectLayer3d();
var result = storyboardObjectGenerator.GetEffectLayer3d(index);
var result = storyboardObjectGenerator.GetEffectLayer3d(index, options);
```

```java [Java]
var result = storyboardObjectGenerator.getEffectLayer3d();
var result = storyboardObjectGenerator.getEffectLayer3d(index);
var result = storyboardObjectGenerator.getEffectLayer3d(index, options);
```

```python [Python]
result = storyboard_object_generator.get_effect_layer3d()
result = storyboard_object_generator.get_effect_layer3d(index)
result = storyboard_object_generator.get_effect_layer3d(index, options)
```

```go [Go]
result, _, err := storyboardObjectGenerator.GetEffectLayer3d(ctx, options.EffectLayerCreateOptions{})
```

```rust [Rust]
let result = storyboard_object_generator.get_effect_layer3d(EffectLayerCreateOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_generator.get_effect_layer3d();
auto result = storyboard_object_generator.get_effect_layer3d(index);
auto result = storyboard_object_generator.get_effect_layer3d(index, options);
```

:::

**Parameters** (the fields of `EffectLayerCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up.                                                        |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use. |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer.                    |

**Returns** [EffectLayer3d](/reference/sdk/classes/effectlayer3d): Resolve or create a storyboard layer and bind it to the 3D effect-layer model.

## getLayer2d {#getLayer2d}

Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

::: code-group

```ts [TypeScript]
const result = storyboardObjectGenerator.getLayer2d();
const result = storyboardObjectGenerator.getLayer2d(name);
const result = storyboardObjectGenerator.getLayer2d(name, osbLayer);
const result = storyboardObjectGenerator.getLayer2d(name, osbLayer, options);
```

```ts [WebAssembly]
const result = storyboardObjectGenerator.getLayer2d(options);
```

```csharp [C#]
var result = storyboardObjectGenerator.GetLayer2d();
var result = storyboardObjectGenerator.GetLayer2d(name);
var result = storyboardObjectGenerator.GetLayer2d(name, osbLayer);
var result = storyboardObjectGenerator.GetLayer2d(name, osbLayer, options);
```

```java [Java]
var result = storyboardObjectGenerator.getLayer2d();
var result = storyboardObjectGenerator.getLayer2d(name);
var result = storyboardObjectGenerator.getLayer2d(name, osbLayer);
var result = storyboardObjectGenerator.getLayer2d(name, osbLayer, options);
```

```python [Python]
result = storyboard_object_generator.get_layer2d()
result = storyboard_object_generator.get_layer2d(name)
result = storyboard_object_generator.get_layer2d(name, osbLayer)
result = storyboard_object_generator.get_layer2d(name, osbLayer, options)
```

```go [Go]
result, _, err := storyboardObjectGenerator.GetLayer2d(ctx, options.LayerHandleOptions{})
```

```rust [Rust]
let result = storyboard_object_generator.get_layer2d(LayerHandleOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_generator.get_layer2d();
auto result = storyboard_object_generator.get_layer2d(name);
auto result = storyboard_object_generator.get_layer2d(name, osb_layer);
auto result = storyboard_object_generator.get_layer2d(name, osb_layer, options);
```

:::

**Parameters** (the fields of `LayerHandleOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up, optionally constrained by `osbLayer`.                                                                                                                                                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients when binding a layer value.                                                                                                                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use.                                                                                                                                                   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`. |

**Returns** [Layer2d](/reference/sdk/classes/layer2d): Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

## getLayer3d {#getLayer3d}

Resolve or create a storyboard layer by name or index and bind it to the 3D object model.

::: code-group

```ts [TypeScript]
const result = storyboardObjectGenerator.getLayer3d();
const result = storyboardObjectGenerator.getLayer3d(name);
const result = storyboardObjectGenerator.getLayer3d(name, osbLayer);
const result = storyboardObjectGenerator.getLayer3d(name, osbLayer, options);
```

```ts [WebAssembly]
const result = storyboardObjectGenerator.getLayer3d(options);
```

```csharp [C#]
var result = storyboardObjectGenerator.GetLayer3d();
var result = storyboardObjectGenerator.GetLayer3d(name);
var result = storyboardObjectGenerator.GetLayer3d(name, osbLayer);
var result = storyboardObjectGenerator.GetLayer3d(name, osbLayer, options);
```

```java [Java]
var result = storyboardObjectGenerator.getLayer3d();
var result = storyboardObjectGenerator.getLayer3d(name);
var result = storyboardObjectGenerator.getLayer3d(name, osbLayer);
var result = storyboardObjectGenerator.getLayer3d(name, osbLayer, options);
```

```python [Python]
result = storyboard_object_generator.get_layer3d()
result = storyboard_object_generator.get_layer3d(name)
result = storyboard_object_generator.get_layer3d(name, osbLayer)
result = storyboard_object_generator.get_layer3d(name, osbLayer, options)
```

```go [Go]
result, _, err := storyboardObjectGenerator.GetLayer3d(ctx, options.LayerHandleOptions{})
```

```rust [Rust]
let result = storyboard_object_generator.get_layer3d(LayerHandleOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_generator.get_layer3d();
auto result = storyboard_object_generator.get_layer3d(name);
auto result = storyboard_object_generator.get_layer3d(name, osb_layer);
auto result = storyboard_object_generator.get_layer3d(name, osb_layer, options);
```

:::

**Parameters** (the fields of `LayerHandleOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up, optionally constrained by `osbLayer`.                                                                                                                                                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients when binding a layer value.                                                                                                                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use.                                                                                                                                                   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`. |

**Returns** [Layer3d](/reference/sdk/classes/layer3d): Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
