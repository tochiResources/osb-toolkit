---
title: Triangle3d
outline: [2]
---

# Triangle3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                          | Summary                                                                                                                                                                                                                                                    |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [additiveAt](#additiveAt)       | Return whether the 3d triangle is additive at a time.                                                                                                                                                                                                      |
| [anchorAt](#anchorAt)           | Sample the 3d triangle's local anchor at a time.                                                                                                                                                                                                           |
| [colorAt](#colorAt)             | Sample the 3d triangle's color at a time.                                                                                                                                                                                                                  |
| [configure](#configure)         | Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                 | Return the 3d triangle's depth-of-field fallback information at a time.                                                                                                                                                                                    |
| [info](#info)                   | Return the 3d triangle's identity, sprite, points and bitmap-size information.                                                                                                                                                                             |
| [lodAt](#lodAt)                 | Return the 3d triangle's level-of-detail fallback information at a time.                                                                                                                                                                                   |
| [opacityAt](#opacityAt)         | Sample the 3d triangle's opacity at a time.                                                                                                                                                                                                                |
| [pointsAt](#pointsAt)           | Sample the 3d triangle's points at a time.                                                                                                                                                                                                                 |
| [positionAt](#positionAt)       | Sample the 3d triangle's local position at a time.                                                                                                                                                                                                         |
| [rotationAt](#rotationAt)       | Sample the 3d triangle's local rotation at a time.                                                                                                                                                                                                         |
| [scaleAt](#scaleAt)             | Sample the 3d triangle's local scale at a time.                                                                                                                                                                                                            |
| [stateAt](#stateAt)             | Sample the 3d triangle's full sprite and triangle state at a time.                                                                                                                                                                                         |
| [texturePathAt](#texturePathAt) | Return the 3d triangle's active texture path at a time.                                                                                                                                                                                                    |

## additiveAt {#additiveAt}

Return whether the 3d triangle is additive at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.additiveAt(time);
```

```ts [WebAssembly]
const result = triangle3d.additiveAt(options);
```

```csharp [C#]
var result = triangle3d.AdditiveAt(time);
```

```java [Java]
var result = triangle3d.additiveAt(time);
```

```python [Python]
result = triangle3d.additive_at(time)
```

```go [Go]
result, _, err := triangle3d.AdditiveAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.additive_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.additive_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Return whether the 3d triangle is additive at a time.

## anchorAt {#anchorAt}

Sample the 3d triangle's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.anchorAt(time);
```

```ts [WebAssembly]
const result = triangle3d.anchorAt(options);
```

```csharp [C#]
var result = triangle3d.AnchorAt(time);
```

```java [Java]
var result = triangle3d.anchorAt(time);
```

```python [Python]
result = triangle3d.anchor_at(time)
```

```go [Go]
result, _, err := triangle3d.AnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d triangle's local anchor at a time.

## colorAt {#colorAt}

Sample the 3d triangle's color at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.colorAt(time);
```

```ts [WebAssembly]
const result = triangle3d.colorAt(options);
```

```csharp [C#]
var result = triangle3d.ColorAt(time);
```

```java [Java]
var result = triangle3d.colorAt(time);
```

```python [Python]
result = triangle3d.color_at(time)
```

```go [Go]
result, _, err := triangle3d.ColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Sample the 3d triangle's color at a time.

## configure {#configure}

Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = await triangle3d.configure();
```

```ts [WebAssembly]
const result = triangle3d.configure();
```

```csharp [C#]
var result = triangle3d.Configure();
```

```java [Java]
var result = triangle3d.configure();
```

```python [Python]
result = triangle3d.configure()
```

```go [Go]
result, _, err := triangle3d.Configure(ctx)
```

```rust [Rust]
let result = triangle3d.configure()?;
```

```cpp [C++]
auto result = triangle3d.configure();
```

:::

**Returns** [Triangle3dInfo](/reference/sdk/models/t#Triangle3dInfo): Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 3d triangle's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.dofAt(time);
```

```ts [WebAssembly]
const result = triangle3d.dofAt(options);
```

```csharp [C#]
var result = triangle3d.DofAt(time);
```

```java [Java]
var result = triangle3d.dofAt(time);
```

```python [Python]
result = triangle3d.dof_at(time)
```

```go [Go]
result, _, err := triangle3d.DofAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.dof_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.dof_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 3d triangle's depth-of-field fallback information at a time.

## info {#info}

Return the 3d triangle's identity, sprite, points and bitmap-size information.

::: code-group

```ts [TypeScript]
const result = await triangle3d.info();
```

```ts [WebAssembly]
const result = triangle3d.info();
```

```csharp [C#]
var result = triangle3d.Info();
```

```java [Java]
var result = triangle3d.info();
```

```python [Python]
result = triangle3d.info()
```

```go [Go]
result, _, err := triangle3d.Info(ctx)
```

```rust [Rust]
let result = triangle3d.info()?;
```

```cpp [C++]
auto result = triangle3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Triangle3dInfo](/reference/sdk/models/t#Triangle3dInfo): Return the 3d triangle's identity, sprite, points and bitmap-size information.

## lodAt {#lodAt}

Return the 3d triangle's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.lodAt(time);
```

```ts [WebAssembly]
const result = triangle3d.lodAt(options);
```

```csharp [C#]
var result = triangle3d.LodAt(time);
```

```java [Java]
var result = triangle3d.lodAt(time);
```

```python [Python]
result = triangle3d.lod_at(time)
```

```go [Go]
result, _, err := triangle3d.LodAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.lod_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.lod_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 3d triangle's level-of-detail fallback information at a time.

## opacityAt {#opacityAt}

Sample the 3d triangle's opacity at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.opacityAt(time);
```

```ts [WebAssembly]
const result = triangle3d.opacityAt(options);
```

```csharp [C#]
var result = triangle3d.OpacityAt(time);
```

```java [Java]
var result = triangle3d.opacityAt(time);
```

```python [Python]
result = triangle3d.opacity_at(time)
```

```go [Go]
result, _, err := triangle3d.OpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d triangle's opacity at a time.

## pointsAt {#pointsAt}

Sample the 3d triangle's points at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.pointsAt(time);
```

```ts [WebAssembly]
const result = triangle3d.pointsAt(options);
```

```csharp [C#]
var result = triangle3d.PointsAt(time);
```

```java [Java]
var result = triangle3d.pointsAt(time);
```

```python [Python]
result = triangle3d.points_at(time)
```

```go [Go]
result, _, err := triangle3d.PointsAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.points_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.points_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): Sample the 3d triangle's points at a time.

## positionAt {#positionAt}

Sample the 3d triangle's local position at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.positionAt(time);
```

```ts [WebAssembly]
const result = triangle3d.positionAt(options);
```

```csharp [C#]
var result = triangle3d.PositionAt(time);
```

```java [Java]
var result = triangle3d.positionAt(time);
```

```python [Python]
result = triangle3d.position_at(time)
```

```go [Go]
result, _, err := triangle3d.PositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d triangle's local position at a time.

## rotationAt {#rotationAt}

Sample the 3d triangle's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.rotationAt(time);
```

```ts [WebAssembly]
const result = triangle3d.rotationAt(options);
```

```csharp [C#]
var result = triangle3d.RotationAt(time);
```

```java [Java]
var result = triangle3d.rotationAt(time);
```

```python [Python]
result = triangle3d.rotation_at(time)
```

```go [Go]
result, _, err := triangle3d.RotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d triangle's local rotation at a time.

## scaleAt {#scaleAt}

Sample the 3d triangle's local scale at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.scaleAt(time);
```

```ts [WebAssembly]
const result = triangle3d.scaleAt(options);
```

```csharp [C#]
var result = triangle3d.ScaleAt(time);
```

```java [Java]
var result = triangle3d.scaleAt(time);
```

```python [Python]
result = triangle3d.scale_at(time)
```

```go [Go]
result, _, err := triangle3d.ScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d triangle's local scale at a time.

## stateAt {#stateAt}

Sample the 3d triangle's full sprite and triangle state at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.stateAt(time);
```

```ts [WebAssembly]
const result = triangle3d.stateAt(options);
```

```csharp [C#]
var result = triangle3d.StateAt(time);
```

```java [Java]
var result = triangle3d.stateAt(time);
```

```python [Python]
result = triangle3d.state_at(time)
```

```go [Go]
result, _, err := triangle3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Triangle3dState](/reference/sdk/models/t#Triangle3dState): Sample the 3d triangle's full sprite and triangle state at a time.

## texturePathAt {#texturePathAt}

Return the 3d triangle's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = await triangle3d.texturePathAt(time);
```

```ts [WebAssembly]
const result = triangle3d.texturePathAt(options);
```

```csharp [C#]
var result = triangle3d.TexturePathAt(time);
```

```java [Java]
var result = triangle3d.texturePathAt(time);
```

```python [Python]
result = triangle3d.texture_path_at(time)
```

```go [Go]
result, _, err := triangle3d.TexturePathAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.texture_path_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): Return the 3d triangle's active texture path at a time.
