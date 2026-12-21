---
title: Mesh3d
outline: [2]
---

# Mesh3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                          | Summary                                                                                                                                                                                                                                                |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [additiveAt](#additiveAt)       | Return whether the 3d mesh is additive at a time.                                                                                                                                                                                                      |
| [anchorAt](#anchorAt)           | Sample the 3d mesh's local anchor at a time.                                                                                                                                                                                                           |
| [colorAt](#colorAt)             | Sample the 3d mesh's color at a time.                                                                                                                                                                                                                  |
| [configure](#configure)         | Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                 | Return the 3d mesh's depth-of-field fallback information at a time.                                                                                                                                                                                    |
| [facesAt](#facesAt)             | Return the 3d mesh's faces at a time.                                                                                                                                                                                                                  |
| [info](#info)                   | Return the 3d mesh's identity, transform and geometry information.                                                                                                                                                                                     |
| [lodAt](#lodAt)                 | Return the 3d mesh's level-of-detail fallback information at a time.                                                                                                                                                                                   |
| [materialsAt](#materialsAt)     | Return the 3d mesh's material map at a time.                                                                                                                                                                                                           |
| [opacityAt](#opacityAt)         | Sample the 3d mesh's opacity at a time.                                                                                                                                                                                                                |
| [pointsAt](#pointsAt)           | Sample the 3d mesh's points at a time.                                                                                                                                                                                                                 |
| [positionAt](#positionAt)       | Sample the 3d mesh's local position at a time.                                                                                                                                                                                                         |
| [rotationAt](#rotationAt)       | Sample the 3d mesh's local rotation at a time.                                                                                                                                                                                                         |
| [rotationFlip](#rotationFlip)   | Flip the rotation of a 3d mesh state.                                                                                                                                                                                                                  |
| [scaleAt](#scaleAt)             | Sample the 3d mesh's local scale at a time.                                                                                                                                                                                                            |
| [stateAt](#stateAt)             | Sample the 3d mesh's full sprite and mesh state at a time.                                                                                                                                                                                             |
| [texturePathAt](#texturePathAt) | Return the 3d mesh's active texture path at a time.                                                                                                                                                                                                    |
| [verticesAt](#verticesAt)       | Sample the 3d mesh's vertices at a time.                                                                                                                                                                                                               |

## additiveAt {#additiveAt}

Return whether the 3d mesh is additive at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.additiveAt(time);
```

```ts [WebAssembly]
const result = mesh3d.additiveAt(options);
```

```csharp [C#]
var result = mesh3d.AdditiveAt(time);
```

```java [Java]
var result = mesh3d.additiveAt(time);
```

```python [Python]
result = mesh3d.additive_at(time)
```

```go [Go]
result, _, err := mesh3d.AdditiveAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.additive_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.additive_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Return whether the 3d mesh is additive at a time.

## anchorAt {#anchorAt}

Sample the 3d mesh's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.anchorAt(time);
```

```ts [WebAssembly]
const result = mesh3d.anchorAt(options);
```

```csharp [C#]
var result = mesh3d.AnchorAt(time);
```

```java [Java]
var result = mesh3d.anchorAt(time);
```

```python [Python]
result = mesh3d.anchor_at(time)
```

```go [Go]
result, _, err := mesh3d.AnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d mesh's local anchor at a time.

## colorAt {#colorAt}

Sample the 3d mesh's color at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.colorAt(time);
```

```ts [WebAssembly]
const result = mesh3d.colorAt(options);
```

```csharp [C#]
var result = mesh3d.ColorAt(time);
```

```java [Java]
var result = mesh3d.colorAt(time);
```

```python [Python]
result = mesh3d.color_at(time)
```

```go [Go]
result, _, err := mesh3d.ColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Sample the 3d mesh's color at a time.

## configure {#configure}

Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = await mesh3d.configure();
```

```ts [WebAssembly]
const result = mesh3d.configure();
```

```csharp [C#]
var result = mesh3d.Configure();
```

```java [Java]
var result = mesh3d.configure();
```

```python [Python]
result = mesh3d.configure()
```

```go [Go]
result, _, err := mesh3d.Configure(ctx)
```

```rust [Rust]
let result = mesh3d.configure()?;
```

```cpp [C++]
auto result = mesh3d.configure();
```

:::

**Returns** [Mesh3dInfo](/reference/sdk/models/m#Mesh3dInfo): Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 3d mesh's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.dofAt(time);
```

```ts [WebAssembly]
const result = mesh3d.dofAt(options);
```

```csharp [C#]
var result = mesh3d.DofAt(time);
```

```java [Java]
var result = mesh3d.dofAt(time);
```

```python [Python]
result = mesh3d.dof_at(time)
```

```go [Go]
result, _, err := mesh3d.DofAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.dof_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.dof_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 3d mesh's depth-of-field fallback information at a time.

## facesAt {#facesAt}

Return the 3d mesh's faces at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.facesAt(time);
```

```ts [WebAssembly]
const result = mesh3d.facesAt(options);
```

```csharp [C#]
var result = mesh3d.FacesAt(time);
```

```java [Java]
var result = mesh3d.facesAt(time);
```

```python [Python]
result = mesh3d.faces_at(time)
```

```go [Go]
result, _, err := mesh3d.FacesAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.faces_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.faces_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [MeshFacesResult](/reference/sdk/models/m#MeshFacesResult): Return the 3d mesh's faces at a time.

## info {#info}

Return the 3d mesh's identity, transform and geometry information.

::: code-group

```ts [TypeScript]
const result = await mesh3d.info();
```

```ts [WebAssembly]
const result = mesh3d.info();
```

```csharp [C#]
var result = mesh3d.Info();
```

```java [Java]
var result = mesh3d.info();
```

```python [Python]
result = mesh3d.info()
```

```go [Go]
result, _, err := mesh3d.Info(ctx)
```

```rust [Rust]
let result = mesh3d.info()?;
```

```cpp [C++]
auto result = mesh3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Mesh3dInfo](/reference/sdk/models/m#Mesh3dInfo): Return the 3d mesh's identity, transform and geometry information.

## lodAt {#lodAt}

Return the 3d mesh's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.lodAt(time);
```

```ts [WebAssembly]
const result = mesh3d.lodAt(options);
```

```csharp [C#]
var result = mesh3d.LodAt(time);
```

```java [Java]
var result = mesh3d.lodAt(time);
```

```python [Python]
result = mesh3d.lod_at(time)
```

```go [Go]
result, _, err := mesh3d.LodAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.lod_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.lod_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 3d mesh's level-of-detail fallback information at a time.

## materialsAt {#materialsAt}

Return the 3d mesh's material map at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.materialsAt(time);
```

```ts [WebAssembly]
const result = mesh3d.materialsAt(options);
```

```csharp [C#]
var result = mesh3d.MaterialsAt(time);
```

```java [Java]
var result = mesh3d.materialsAt(time);
```

```python [Python]
result = mesh3d.materials_at(time)
```

```go [Go]
result, _, err := mesh3d.MaterialsAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.materials_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.materials_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [MeshMaterialsResult](/reference/sdk/models/m#MeshMaterialsResult): Return the 3d mesh's material map at a time.

## opacityAt {#opacityAt}

Sample the 3d mesh's opacity at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.opacityAt(time);
```

```ts [WebAssembly]
const result = mesh3d.opacityAt(options);
```

```csharp [C#]
var result = mesh3d.OpacityAt(time);
```

```java [Java]
var result = mesh3d.opacityAt(time);
```

```python [Python]
result = mesh3d.opacity_at(time)
```

```go [Go]
result, _, err := mesh3d.OpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d mesh's opacity at a time.

## pointsAt {#pointsAt}

Sample the 3d mesh's points at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.pointsAt(time);
```

```ts [WebAssembly]
const result = mesh3d.pointsAt(options);
```

```csharp [C#]
var result = mesh3d.PointsAt(time);
```

```java [Java]
var result = mesh3d.pointsAt(time);
```

```python [Python]
result = mesh3d.points_at(time)
```

```go [Go]
result, _, err := mesh3d.PointsAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.points_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.points_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): Sample the 3d mesh's points at a time.

## positionAt {#positionAt}

Sample the 3d mesh's local position at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.positionAt(time);
```

```ts [WebAssembly]
const result = mesh3d.positionAt(options);
```

```csharp [C#]
var result = mesh3d.PositionAt(time);
```

```java [Java]
var result = mesh3d.positionAt(time);
```

```python [Python]
result = mesh3d.position_at(time)
```

```go [Go]
result, _, err := mesh3d.PositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d mesh's local position at a time.

## rotationAt {#rotationAt}

Sample the 3d mesh's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.rotationAt(time);
```

```ts [WebAssembly]
const result = mesh3d.rotationAt(options);
```

```csharp [C#]
var result = mesh3d.RotationAt(time);
```

```java [Java]
var result = mesh3d.rotationAt(time);
```

```python [Python]
result = mesh3d.rotation_at(time)
```

```go [Go]
result, _, err := mesh3d.RotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d mesh's local rotation at a time.

## rotationFlip {#rotationFlip}

Flip the rotation of a 3d mesh state.

::: code-group

```ts [TypeScript]
const result = await mesh3d.rotationFlip(state);
const result = await mesh3d.rotationFlip(state, options);
```

```ts [WebAssembly]
const result = mesh3d.rotationFlip(options);
```

```csharp [C#]
var result = mesh3d.RotationFlip(state);
var result = mesh3d.RotationFlip(state, options);
```

```java [Java]
var result = mesh3d.rotationFlip(state);
var result = mesh3d.rotationFlip(state, options);
```

```python [Python]
result = mesh3d.rotation_flip(state)
result = mesh3d.rotation_flip(state, options)
```

```go [Go]
result, _, err := mesh3d.RotationFlip(ctx, options.Mesh3dRotationFlipOptions{State: state})
```

```rust [Rust]
let result = mesh3d.rotation_flip(Mesh3dRotationFlipOptions::new(state))?;
```

```cpp [C++]
auto result = mesh3d.rotation_flip(state);
auto result = mesh3d.rotation_flip(state, options);
```

:::

**Parameters** (the fields of `Mesh3dRotationFlipOptions`)

| Name                                                                          | Type                                                   | Required | Description                     |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `State` (C#, Go) | [Object3dState](/reference/sdk/models/o#Object3dState) | yes      | The state to update.            |

**Returns** [Object3dState](/reference/sdk/models/o#Object3dState): Flip the rotation of a 3d mesh state.

## scaleAt {#scaleAt}

Sample the 3d mesh's local scale at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.scaleAt(time);
```

```ts [WebAssembly]
const result = mesh3d.scaleAt(options);
```

```csharp [C#]
var result = mesh3d.ScaleAt(time);
```

```java [Java]
var result = mesh3d.scaleAt(time);
```

```python [Python]
result = mesh3d.scale_at(time)
```

```go [Go]
result, _, err := mesh3d.ScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d mesh's local scale at a time.

## stateAt {#stateAt}

Sample the 3d mesh's full sprite and mesh state at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.stateAt(time);
```

```ts [WebAssembly]
const result = mesh3d.stateAt(options);
```

```csharp [C#]
var result = mesh3d.StateAt(time);
```

```java [Java]
var result = mesh3d.stateAt(time);
```

```python [Python]
result = mesh3d.state_at(time)
```

```go [Go]
result, _, err := mesh3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Mesh3dState](/reference/sdk/models/m#Mesh3dState): Sample the 3d mesh's full sprite and mesh state at a time.

## texturePathAt {#texturePathAt}

Return the 3d mesh's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.texturePathAt(time);
```

```ts [WebAssembly]
const result = mesh3d.texturePathAt(options);
```

```csharp [C#]
var result = mesh3d.TexturePathAt(time);
```

```java [Java]
var result = mesh3d.texturePathAt(time);
```

```python [Python]
result = mesh3d.texture_path_at(time)
```

```go [Go]
result, _, err := mesh3d.TexturePathAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.texture_path_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): Return the 3d mesh's active texture path at a time.

## verticesAt {#verticesAt}

Sample the 3d mesh's vertices at a time.

::: code-group

```ts [TypeScript]
const result = await mesh3d.verticesAt(time);
```

```ts [WebAssembly]
const result = mesh3d.verticesAt(options);
```

```csharp [C#]
var result = mesh3d.VerticesAt(time);
```

```java [Java]
var result = mesh3d.verticesAt(time);
```

```python [Python]
result = mesh3d.vertices_at(time)
```

```go [Go]
result, _, err := mesh3d.VerticesAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.vertices_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.vertices_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3ListResult](/reference/sdk/models/v#Vector3ListResult): Sample the 3d mesh's vertices at a time.
