---
title: Origin
outline: [2]
---

# Origin

A library class: its methods are called on the class itself.

| Method                              | Summary                                                         |
| ----------------------------------- | --------------------------------------------------------------- |
| [call](#call)                       | Dispatch a raw origin helper by name.                           |
| [getOriginVector](#getOriginVector) | Return an anchor origin's offset vector for an image size.      |
| [inScreenBounds](#inScreenBounds)   | Check whether a rotated sprite's bounds intersect the screen.   |
| [resolveAnchor](#resolveAnchor)     | Resolve a 2D anchor point relative to an image size and origin. |
| [resolveAnchor3d](#resolveAnchor3d) | Resolve a 3D anchor point relative to an image size and origin. |

## call {#call}

Dispatch a raw origin helper by name.

::: code-group

```ts [TypeScript]
const result = await Origin.call(name);
const result = await Origin.call(name, input);
```

```ts [WebAssembly]
const result = Origin.call(options);
```

```csharp [C#]
var result = Origin.Call(name);
var result = Origin.Call(name, input);
```

```java [Java]
var result = Origin.call(name);
var result = Origin.call(name, input);
```

```python [Python]
result = Origin.call(name)
result = Origin.call(name, input)
```

```go [Go]
result, _, err := client.Origin.Call(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Origin::call(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Origin::call(name);
auto result = Origin::call(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [HelperResult](/reference/sdk/models/h#HelperResult): The vector or boolean returned by the invoked origin helper

## getOriginVector {#getOriginVector}

Return an anchor origin's offset vector for an image size.

::: code-group

```ts [TypeScript]
const result = await Origin.getOriginVector(origin, width, height);
```

```ts [WebAssembly]
const result = Origin.getOriginVector(options);
```

```csharp [C#]
var result = Origin.GetOriginVector(origin, width, height);
```

```java [Java]
var result = Origin.getOriginVector(origin, width, height);
```

```python [Python]
result = Origin.get_origin_vector(origin, width, height)
```

```go [Go]
result, _, err := client.Origin.GetOriginVector(ctx, options.OriginGetOriginVectorOptions{Height: height, Origin: origin, Width: width})
```

```rust [Rust]
let result = Origin::get_origin_vector(OriginGetOriginVectorOptions::new(height, origin, width))?;
```

```cpp [C++]
auto result = Origin::get_origin_vector(origin, width, height);
```

:::

**Parameters** (the fields of `OriginGetOriginVectorOptions`)

| Name                                                                            | Type                                           | Required | Description        |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------ |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.  |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin. |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.   |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): The anchor offset vector for the origin

## inScreenBounds {#inScreenBounds}

Check whether a rotated sprite's bounds intersect the screen.

::: code-group

```ts [TypeScript]
const result = await Origin.inScreenBounds(position, size, rotation, origin);
```

```ts [WebAssembly]
const result = Origin.inScreenBounds(options);
```

```csharp [C#]
var result = Origin.InScreenBounds(position, size, rotation, origin);
```

```java [Java]
var result = Origin.inScreenBounds(position, size, rotation, origin);
```

```python [Python]
result = Origin.in_screen_bounds(position, size, rotation, origin)
```

```go [Go]
result, _, err := client.Origin.InScreenBounds(ctx, options.OriginInScreenBoundsOptions{Origin: origin, Position: position, Rotation: rotation, Size: size})
```

```rust [Rust]
let result = Origin::in_screen_bounds(OriginInScreenBoundsOptions::new(origin, position, rotation, size))?;
```

```cpp [C++]
auto result = Origin::in_screen_bounds(position, size, rotation, origin);
```

:::

**Parameters** (the fields of `OriginInScreenBoundsOptions`)

| Name                                                                                | Type                                       | Required | Description                 |
| ----------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The resolved origin offset. |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The sprite centre.          |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go) | `number`                                   | yes      | The rotation in radians.    |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The sprite size.            |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the sampled sprite bounds intersect the screen

## resolveAnchor {#resolveAnchor}

Resolve a 2D anchor point relative to an image size and origin.

::: code-group

```ts [TypeScript]
const result = await Origin.resolveAnchor(origin, anchor, width, height);
```

```ts [WebAssembly]
const result = Origin.resolveAnchor(options);
```

```csharp [C#]
var result = Origin.ResolveAnchor(origin, anchor, width, height);
```

```java [Java]
var result = Origin.resolveAnchor(origin, anchor, width, height);
```

```python [Python]
result = Origin.resolve_anchor(origin, anchor, width, height)
```

```go [Go]
result, _, err := client.Origin.ResolveAnchor(ctx, options.OriginResolveAnchorOptions{Anchor: anchor, Height: height, Origin: origin, Width: width})
```

```rust [Rust]
let result = Origin::resolve_anchor(OriginResolveAnchorOptions::new(anchor, height, origin, width))?;
```

```cpp [C++]
auto result = Origin::resolve_anchor(origin, anchor, width, height);
```

:::

**Parameters** (the fields of `OriginResolveAnchorOptions`)

| Name                                                                            | Type                                           | Required | Description                          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)     | yes      | The anchor offset in texture pixels. |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.                    |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin.                   |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.                     |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): The resolved 2D anchor point

## resolveAnchor3d {#resolveAnchor3d}

Resolve a 3D anchor point relative to an image size and origin.

::: code-group

```ts [TypeScript]
const result = await Origin.resolveAnchor3d(origin, anchor, width, height);
```

```ts [WebAssembly]
const result = Origin.resolveAnchor3d(options);
```

```csharp [C#]
var result = Origin.ResolveAnchor3d(origin, anchor, width, height);
```

```java [Java]
var result = Origin.resolveAnchor3d(origin, anchor, width, height);
```

```python [Python]
result = Origin.resolve_anchor3d(origin, anchor, width, height)
```

```go [Go]
result, _, err := client.Origin.ResolveAnchor3d(ctx, options.OriginResolveAnchor3dOptions{Anchor: anchor, Height: height, Origin: origin, Width: width})
```

```rust [Rust]
let result = Origin::resolve_anchor3d(OriginResolveAnchor3dOptions::new(anchor, height, origin, width))?;
```

```cpp [C++]
auto result = Origin::resolve_anchor3d(origin, anchor, width, height);
```

:::

**Parameters** (the fields of `OriginResolveAnchor3dOptions`)

| Name                                                                            | Type                                           | Required | Description                          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3)     | yes      | The anchor offset in texture pixels. |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.                    |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin.                   |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.                     |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): The resolved 3D anchor point
