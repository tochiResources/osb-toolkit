---
title: Box2
outline: [2]
---

# Box2

A library class: its methods are called on the class itself.

| Method                            | Summary                                                       |
| --------------------------------- | ------------------------------------------------------------- |
| [center](#center)                 | Return the center point of a 2D bounding box.                 |
| [contains](#contains)             | Return whether a point lies inside or on a 2D bounding box.   |
| [fromCenterSize](#fromCenterSize) | Build a 2D bounding box from its center and size.             |
| [size](#size)                     | Return the width and height of a 2D bounding box as a vector. |

## center {#center}

Return the center point of a 2D bounding box.

::: code-group

```ts [TypeScript]
const result = await Box2.center(value);
```

```ts [WebAssembly]
const result = Box2.center(options);
```

```csharp [C#]
var result = Box2.Center(value);
```

```java [Java]
var result = Box2.center(value);
```

```python [Python]
result = Box2.center(value)
```

```go [Go]
result, _, err := client.Box2.Center(ctx, options.Box2CenterOptions{Value: value})
```

```rust [Rust]
let result = Box2::center(Box2CenterOptions::new(value))?;
```

```cpp [C++]
auto result = Box2::center(value);
```

:::

**Parameters** (the fields of `Box2CenterOptions`)

| Name                                                                          | Type                                 | Required | Description    |
| ----------------------------------------------------------------------------- | ------------------------------------ | -------- | -------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Box2](/reference/sdk/models/b#Box2) | yes      | The input box. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Return the center point of a 2D bounding box.

## contains {#contains}

Return whether a point lies inside or on a 2D bounding box.

::: code-group

```ts [TypeScript]
const result = await Box2.contains(point, value);
```

```ts [WebAssembly]
const result = Box2.contains(options);
```

```csharp [C#]
var result = Box2.Contains(point, value);
```

```java [Java]
var result = Box2.contains(point, value);
```

```python [Python]
result = Box2.contains(point, value)
```

```go [Go]
result, _, err := client.Box2.Contains(ctx, options.Box2ContainsOptions{Point: point, Value: value})
```

```rust [Rust]
let result = Box2::contains(Box2ContainsOptions::new(point, value))?;
```

```cpp [C++]
auto result = Box2::contains(point, value);
```

:::

**Parameters** (the fields of `Box2ContainsOptions`)

| Name                                                                          | Type                                       | Required | Description        |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The point to test. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Box2](/reference/sdk/models/b#Box2)       | yes      | The input box.     |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Return whether a point lies inside or on a 2D bounding box.

## fromCenterSize {#fromCenterSize}

Build a 2D bounding box from its center and size.

::: code-group

```ts [TypeScript]
const result = await Box2.fromCenterSize(center, size);
```

```ts [WebAssembly]
const result = Box2.fromCenterSize(options);
```

```csharp [C#]
var result = Box2.FromCenterSize(center, size);
```

```java [Java]
var result = Box2.fromCenterSize(center, size);
```

```python [Python]
result = Box2.from_center_size(center, size)
```

```go [Go]
result, _, err := client.Box2.FromCenterSize(ctx, options.Box2FromCenterSizeOptions{Center: center, Size: size})
```

```rust [Rust]
let result = Box2::from_center_size(Box2FromCenterSizeOptions::new(center, size))?;
```

```cpp [C++]
auto result = Box2::from_center_size(center, size);
```

:::

**Parameters** (the fields of `Box2FromCenterSizeOptions`)

| Name                                                                            | Type                                       | Required | Description               |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The box center.           |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The box width and height. |

**Returns** [Box2Result](/reference/sdk/models/b#Box2Result): Build a 2D bounding box from its center and size.

## size {#size}

Return the width and height of a 2D bounding box as a vector.

::: code-group

```ts [TypeScript]
const result = await Box2.size(value);
```

```ts [WebAssembly]
const result = Box2.size(options);
```

```csharp [C#]
var result = Box2.Size(value);
```

```java [Java]
var result = Box2.size(value);
```

```python [Python]
result = Box2.size(value)
```

```go [Go]
result, _, err := client.Box2.Size(ctx, options.Box2SizeOptions{Value: value})
```

```rust [Rust]
let result = Box2::size(Box2SizeOptions::new(value))?;
```

```cpp [C++]
auto result = Box2::size(value);
```

:::

**Parameters** (the fields of `Box2SizeOptions`)

| Name                                                                          | Type                                 | Required | Description    |
| ----------------------------------------------------------------------------- | ------------------------------------ | -------- | -------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Box2](/reference/sdk/models/b#Box2) | yes      | The input box. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Return the width and height of a 2D bounding box as a vector.
