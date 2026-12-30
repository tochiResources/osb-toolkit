---
title: StoryboardObjectScene3d
outline: [2]
---

# StoryboardObjectScene3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Object3d](/reference/sdk/classes/object3d).

Derived classes: [Scene3d](/reference/sdk/classes/scene3d).

| Method                    | Summary                                                                                   |
| ------------------------- | ----------------------------------------------------------------------------------------- |
| [getLayer2d](#getLayer2d) | Resolve or create a storyboard layer by name or index and bind it to the 2D object model. |
| [getLayer3d](#getLayer3d) | Resolve or create a storyboard layer by name or index and bind it to the 3D object model. |

## getLayer2d {#getLayer2d}

Resolve or create a storyboard layer by name or index and bind it to the 2D object model.

::: code-group

```ts [TypeScript]
const result = storyboardObjectScene3d.getLayer2d();
const result = storyboardObjectScene3d.getLayer2d(name);
const result = storyboardObjectScene3d.getLayer2d(name, osbLayer);
const result = storyboardObjectScene3d.getLayer2d(name, osbLayer, options);
```

```ts [WebAssembly]
const result = storyboardObjectScene3d.getLayer2d(options);
```

```csharp [C#]
var result = storyboardObjectScene3d.GetLayer2d();
var result = storyboardObjectScene3d.GetLayer2d(name);
var result = storyboardObjectScene3d.GetLayer2d(name, osbLayer);
var result = storyboardObjectScene3d.GetLayer2d(name, osbLayer, options);
```

```java [Java]
var result = storyboardObjectScene3d.getLayer2d();
var result = storyboardObjectScene3d.getLayer2d(name);
var result = storyboardObjectScene3d.getLayer2d(name, osbLayer);
var result = storyboardObjectScene3d.getLayer2d(name, osbLayer, options);
```

```python [Python]
result = storyboard_object_scene3d.get_layer2d()
result = storyboard_object_scene3d.get_layer2d(name)
result = storyboard_object_scene3d.get_layer2d(name, osbLayer)
result = storyboard_object_scene3d.get_layer2d(name, osbLayer, options)
```

```go [Go]
result, _, err := storyboardObjectScene3d.GetLayer2d(ctx, options.LayerHandleOptions{})
```

```rust [Rust]
let result = storyboard_object_scene3d.get_layer2d(LayerHandleOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_scene3d.get_layer2d();
auto result = storyboard_object_scene3d.get_layer2d(name);
auto result = storyboard_object_scene3d.get_layer2d(name, osb_layer);
auto result = storyboard_object_scene3d.get_layer2d(name, osb_layer, options);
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
const result = storyboardObjectScene3d.getLayer3d();
const result = storyboardObjectScene3d.getLayer3d(name);
const result = storyboardObjectScene3d.getLayer3d(name, osbLayer);
const result = storyboardObjectScene3d.getLayer3d(name, osbLayer, options);
```

```ts [WebAssembly]
const result = storyboardObjectScene3d.getLayer3d(options);
```

```csharp [C#]
var result = storyboardObjectScene3d.GetLayer3d();
var result = storyboardObjectScene3d.GetLayer3d(name);
var result = storyboardObjectScene3d.GetLayer3d(name, osbLayer);
var result = storyboardObjectScene3d.GetLayer3d(name, osbLayer, options);
```

```java [Java]
var result = storyboardObjectScene3d.getLayer3d();
var result = storyboardObjectScene3d.getLayer3d(name);
var result = storyboardObjectScene3d.getLayer3d(name, osbLayer);
var result = storyboardObjectScene3d.getLayer3d(name, osbLayer, options);
```

```python [Python]
result = storyboard_object_scene3d.get_layer3d()
result = storyboard_object_scene3d.get_layer3d(name)
result = storyboard_object_scene3d.get_layer3d(name, osbLayer)
result = storyboard_object_scene3d.get_layer3d(name, osbLayer, options)
```

```go [Go]
result, _, err := storyboardObjectScene3d.GetLayer3d(ctx, options.LayerHandleOptions{})
```

```rust [Rust]
let result = storyboard_object_scene3d.get_layer3d(LayerHandleOptions::default())?;
```

```cpp [C++]
auto result = storyboard_object_scene3d.get_layer3d();
auto result = storyboard_object_scene3d.get_layer3d(name);
auto result = storyboard_object_scene3d.get_layer3d(name, osb_layer);
auto result = storyboard_object_scene3d.get_layer3d(name, osb_layer, options);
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
