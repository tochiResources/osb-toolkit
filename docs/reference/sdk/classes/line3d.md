---
title: Line3d
outline: [2]
---

# Line3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                          | Summary                                                                                                                                                                                                                                                |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [additiveAt](#additiveAt)       | Return whether the 3d line is additive at a time.                                                                                                                                                                                                      |
| [anchorAt](#anchorAt)           | Sample the 3d line's local anchor at a time.                                                                                                                                                                                                           |
| [colorAt](#colorAt)             | Sample the 3d line's color at a time.                                                                                                                                                                                                                  |
| [configure](#configure)         | Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                 | Return the 3d line's depth-of-field fallback information at a time.                                                                                                                                                                                    |
| [endAt](#endAt)                 | Sample the 3d line's end point at a time.                                                                                                                                                                                                              |
| [info](#info)                   | Return the 3d line's identity, sprite, endpoint and thickness information.                                                                                                                                                                             |
| [lodAt](#lodAt)                 | Return the 3d line's level-of-detail fallback information at a time.                                                                                                                                                                                   |
| [opacityAt](#opacityAt)         | Sample the 3d line's opacity at a time.                                                                                                                                                                                                                |
| [positionAt](#positionAt)       | Sample the 3d line's local position at a time.                                                                                                                                                                                                         |
| [rotationAt](#rotationAt)       | Sample the 3d line's local rotation at a time.                                                                                                                                                                                                         |
| [scaleAt](#scaleAt)             | Sample the 3d line's local scale at a time.                                                                                                                                                                                                            |
| [startAt](#startAt)             | Sample the 3d line's start point at a time.                                                                                                                                                                                                            |
| [stateAt](#stateAt)             | Sample the 3d line's full sprite and line state at a time.                                                                                                                                                                                             |
| [texturePathAt](#texturePathAt) | Return the 3d line's active texture path at a time.                                                                                                                                                                                                    |
| [thicknessAt](#thicknessAt)     | Sample the 3d line's thickness at a time.                                                                                                                                                                                                              |

## additiveAt {#additiveAt}

Return whether the 3d line is additive at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.additiveAt(time);
```

```ts [WebAssembly]
const result = line3d.additiveAt(options);
```

```csharp [C#]
var result = line3d.AdditiveAt(time);
```

```java [Java]
var result = line3d.additiveAt(time);
```

```python [Python]
result = line3d.additive_at(time)
```

```go [Go]
result, _, err := line3d.AdditiveAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.additive_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.additive_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Return whether the 3d line is additive at a time.

## anchorAt {#anchorAt}

Sample the 3d line's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.anchorAt(time);
```

```ts [WebAssembly]
const result = line3d.anchorAt(options);
```

```csharp [C#]
var result = line3d.AnchorAt(time);
```

```java [Java]
var result = line3d.anchorAt(time);
```

```python [Python]
result = line3d.anchor_at(time)
```

```go [Go]
result, _, err := line3d.AnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d line's local anchor at a time.

## colorAt {#colorAt}

Sample the 3d line's color at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.colorAt(time);
```

```ts [WebAssembly]
const result = line3d.colorAt(options);
```

```csharp [C#]
var result = line3d.ColorAt(time);
```

```java [Java]
var result = line3d.colorAt(time);
```

```python [Python]
result = line3d.color_at(time)
```

```go [Go]
result, _, err := line3d.ColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Sample the 3d line's color at a time.

## configure {#configure}

Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = await line3d.configure();
```

```ts [WebAssembly]
const result = line3d.configure();
```

```csharp [C#]
var result = line3d.Configure();
```

```java [Java]
var result = line3d.configure();
```

```python [Python]
result = line3d.configure()
```

```go [Go]
result, _, err := line3d.Configure(ctx)
```

```rust [Rust]
let result = line3d.configure()?;
```

```cpp [C++]
auto result = line3d.configure();
```

:::

**Returns** [Line3dInfo](/reference/sdk/models/l#Line3dInfo): Set the 3d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 3d line's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.dofAt(time);
```

```ts [WebAssembly]
const result = line3d.dofAt(options);
```

```csharp [C#]
var result = line3d.DofAt(time);
```

```java [Java]
var result = line3d.dofAt(time);
```

```python [Python]
result = line3d.dof_at(time)
```

```go [Go]
result, _, err := line3d.DofAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.dof_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.dof_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 3d line's depth-of-field fallback information at a time.

## endAt {#endAt}

Sample the 3d line's end point at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.endAt(time);
```

```ts [WebAssembly]
const result = line3d.endAt(options);
```

```csharp [C#]
var result = line3d.EndAt(time);
```

```java [Java]
var result = line3d.endAt(time);
```

```python [Python]
result = line3d.end_at(time)
```

```go [Go]
result, _, err := line3d.EndAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.end_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.end_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d line's end point at a time.

## info {#info}

Return the 3d line's identity, sprite, endpoint and thickness information.

::: code-group

```ts [TypeScript]
const result = await line3d.info();
```

```ts [WebAssembly]
const result = line3d.info();
```

```csharp [C#]
var result = line3d.Info();
```

```java [Java]
var result = line3d.info();
```

```python [Python]
result = line3d.info()
```

```go [Go]
result, _, err := line3d.Info(ctx)
```

```rust [Rust]
let result = line3d.info()?;
```

```cpp [C++]
auto result = line3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Line3dInfo](/reference/sdk/models/l#Line3dInfo): Return the 3d line's identity, sprite, endpoint and thickness information.

## lodAt {#lodAt}

Return the 3d line's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.lodAt(time);
```

```ts [WebAssembly]
const result = line3d.lodAt(options);
```

```csharp [C#]
var result = line3d.LodAt(time);
```

```java [Java]
var result = line3d.lodAt(time);
```

```python [Python]
result = line3d.lod_at(time)
```

```go [Go]
result, _, err := line3d.LodAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.lod_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.lod_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 3d line's level-of-detail fallback information at a time.

## opacityAt {#opacityAt}

Sample the 3d line's opacity at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.opacityAt(time);
```

```ts [WebAssembly]
const result = line3d.opacityAt(options);
```

```csharp [C#]
var result = line3d.OpacityAt(time);
```

```java [Java]
var result = line3d.opacityAt(time);
```

```python [Python]
result = line3d.opacity_at(time)
```

```go [Go]
result, _, err := line3d.OpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d line's opacity at a time.

## positionAt {#positionAt}

Sample the 3d line's local position at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.positionAt(time);
```

```ts [WebAssembly]
const result = line3d.positionAt(options);
```

```csharp [C#]
var result = line3d.PositionAt(time);
```

```java [Java]
var result = line3d.positionAt(time);
```

```python [Python]
result = line3d.position_at(time)
```

```go [Go]
result, _, err := line3d.PositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d line's local position at a time.

## rotationAt {#rotationAt}

Sample the 3d line's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.rotationAt(time);
```

```ts [WebAssembly]
const result = line3d.rotationAt(options);
```

```csharp [C#]
var result = line3d.RotationAt(time);
```

```java [Java]
var result = line3d.rotationAt(time);
```

```python [Python]
result = line3d.rotation_at(time)
```

```go [Go]
result, _, err := line3d.RotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d line's local rotation at a time.

## scaleAt {#scaleAt}

Sample the 3d line's local scale at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.scaleAt(time);
```

```ts [WebAssembly]
const result = line3d.scaleAt(options);
```

```csharp [C#]
var result = line3d.ScaleAt(time);
```

```java [Java]
var result = line3d.scaleAt(time);
```

```python [Python]
result = line3d.scale_at(time)
```

```go [Go]
result, _, err := line3d.ScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d line's local scale at a time.

## startAt {#startAt}

Sample the 3d line's start point at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.startAt(time);
```

```ts [WebAssembly]
const result = line3d.startAt(options);
```

```csharp [C#]
var result = line3d.StartAt(time);
```

```java [Java]
var result = line3d.startAt(time);
```

```python [Python]
result = line3d.start_at(time)
```

```go [Go]
result, _, err := line3d.StartAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.start_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.start_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d line's start point at a time.

## stateAt {#stateAt}

Sample the 3d line's full sprite and line state at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.stateAt(time);
```

```ts [WebAssembly]
const result = line3d.stateAt(options);
```

```csharp [C#]
var result = line3d.StateAt(time);
```

```java [Java]
var result = line3d.stateAt(time);
```

```python [Python]
result = line3d.state_at(time)
```

```go [Go]
result, _, err := line3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = line3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Line3dState](/reference/sdk/models/l#Line3dState): Sample the 3d line's full sprite and line state at a time.

## texturePathAt {#texturePathAt}

Return the 3d line's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.texturePathAt(time);
```

```ts [WebAssembly]
const result = line3d.texturePathAt(options);
```

```csharp [C#]
var result = line3d.TexturePathAt(time);
```

```java [Java]
var result = line3d.texturePathAt(time);
```

```python [Python]
result = line3d.texture_path_at(time)
```

```go [Go]
result, _, err := line3d.TexturePathAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.texture_path_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): Return the 3d line's active texture path at a time.

## thicknessAt {#thicknessAt}

Sample the 3d line's thickness at a time.

::: code-group

```ts [TypeScript]
const result = await line3d.thicknessAt(time);
```

```ts [WebAssembly]
const result = line3d.thicknessAt(options);
```

```csharp [C#]
var result = line3d.ThicknessAt(time);
```

```java [Java]
var result = line3d.thicknessAt(time);
```

```python [Python]
result = line3d.thickness_at(time)
```

```go [Go]
result, _, err := line3d.ThicknessAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = line3d.thickness_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line3d.thickness_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d line's thickness at a time.
