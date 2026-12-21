---
title: Vector3
outline: [2]
---

# Vector3

A library class: its methods are called on the class itself.

| Method                  | Summary                                      |
| ----------------------- | -------------------------------------------- |
| [add](#add)             | Add two 3D vectors.                          |
| [cross](#cross)         | Compute the cross product of two 3D vectors. |
| [dot](#dot)             | Compute the dot product of two 3D vectors.   |
| [length](#length)       | Return the length of a 3D vector.            |
| [lerp](#lerp)           | Linearly interpolate between two 3D vectors. |
| [multiply](#multiply)   | Multiply two 3D vectors component-wise.      |
| [negate](#negate)       | Negate a 3D vector.                          |
| [normalize](#normalize) | Normalize a 3D vector to unit length.        |
| [scale](#scale)         | Scale a 3D vector by a scalar.               |
| [subtract](#subtract)   | Subtract two 3D vectors.                     |
| [xy](#xy)               | Return the XY components of a 3D vector.     |

## add {#add}

Add two 3D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector3.add(a, b);
```

```ts [WebAssembly]
const result = Vector3.add(options);
```

```csharp [C#]
var result = Vector3.Add(a, b);
```

```java [Java]
var result = Vector3.add(a, b);
```

```python [Python]
result = Vector3.add(a, b)
```

```go [Go]
result, _, err := client.Vector3.Add(ctx, options.Vector3AddOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector3::add(Vector3AddOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector3::add(a, b);
```

:::

**Parameters** (the fields of `Vector3AddOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Add two 3D vectors.

## cross {#cross}

Compute the cross product of two 3D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector3.cross(a, b);
```

```ts [WebAssembly]
const result = Vector3.cross(options);
```

```csharp [C#]
var result = Vector3.Cross(a, b);
```

```java [Java]
var result = Vector3.cross(a, b);
```

```python [Python]
result = Vector3.cross(a, b)
```

```go [Go]
result, _, err := client.Vector3.Cross(ctx, options.Vector3CrossOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector3::cross(Vector3CrossOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector3::cross(a, b);
```

:::

**Parameters** (the fields of `Vector3CrossOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Compute the cross product of two 3D vectors.

## dot {#dot}

Compute the dot product of two 3D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector3.dot(a, b);
```

```ts [WebAssembly]
const result = Vector3.dot(options);
```

```csharp [C#]
var result = Vector3.Dot(a, b);
```

```java [Java]
var result = Vector3.dot(a, b);
```

```python [Python]
result = Vector3.dot(a, b)
```

```go [Go]
result, _, err := client.Vector3.Dot(ctx, options.Vector3DotOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector3::dot(Vector3DotOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector3::dot(a, b);
```

:::

**Parameters** (the fields of `Vector3DotOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Compute the dot product of two 3D vectors.

## length {#length}

Return the length of a 3D vector.

::: code-group

```ts [TypeScript]
const result = await Vector3.length(value);
```

```ts [WebAssembly]
const result = Vector3.length(options);
```

```csharp [C#]
var result = Vector3.Length(value);
```

```java [Java]
var result = Vector3.length(value);
```

```python [Python]
result = Vector3.length(value)
```

```go [Go]
result, _, err := client.Vector3.Length(ctx, options.Vector3LengthOptions{Value: value})
```

```rust [Rust]
let result = Vector3::length(Vector3LengthOptions::new(value))?;
```

```cpp [C++]
auto result = Vector3::length(value);
```

:::

**Parameters** (the fields of `Vector3LengthOptions`)

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The input vector. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Return the length of a 3D vector.

## lerp {#lerp}

Linearly interpolate between two 3D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector3.lerp(a, b, t);
```

```ts [WebAssembly]
const result = Vector3.lerp(options);
```

```csharp [C#]
var result = Vector3.Lerp(a, b, t);
```

```java [Java]
var result = Vector3.lerp(a, b, t);
```

```python [Python]
result = Vector3.lerp(a, b, t)
```

```go [Go]
result, _, err := client.Vector3.Lerp(ctx, options.Vector3LerpOptions{A: a, B: b, T: t})
```

```rust [Rust]
let result = Vector3::lerp(Vector3LerpOptions::new(a, b, t))?;
```

```cpp [C++]
auto result = Vector3::lerp(a, b, t);
```

:::

**Parameters** (the fields of `Vector3LerpOptions`)

| Name                                                                  | Type                                       | Required | Description               |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector at `t = 0`.    |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector at `t = 1`.    |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number`                                   | yes      | The interpolation factor. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Linearly interpolate between two 3D vectors.

## multiply {#multiply}

Multiply two 3D vectors component-wise.

::: code-group

```ts [TypeScript]
const result = await Vector3.multiply(a, b);
```

```ts [WebAssembly]
const result = Vector3.multiply(options);
```

```csharp [C#]
var result = Vector3.Multiply(a, b);
```

```java [Java]
var result = Vector3.multiply(a, b);
```

```python [Python]
result = Vector3.multiply(a, b)
```

```go [Go]
result, _, err := client.Vector3.Multiply(ctx, options.Vector3MultiplyOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector3::multiply(Vector3MultiplyOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector3::multiply(a, b);
```

:::

**Parameters** (the fields of `Vector3MultiplyOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Multiply two 3D vectors component-wise.

## negate {#negate}

Negate a 3D vector.

::: code-group

```ts [TypeScript]
const result = await Vector3.negate(value);
```

```ts [WebAssembly]
const result = Vector3.negate(options);
```

```csharp [C#]
var result = Vector3.Negate(value);
```

```java [Java]
var result = Vector3.negate(value);
```

```python [Python]
result = Vector3.negate(value)
```

```go [Go]
result, _, err := client.Vector3.Negate(ctx, options.Vector3NegateOptions{Value: value})
```

```rust [Rust]
let result = Vector3::negate(Vector3NegateOptions::new(value))?;
```

```cpp [C++]
auto result = Vector3::negate(value);
```

:::

**Parameters** (the fields of `Vector3NegateOptions`)

| Name                                                                          | Type                                       | Required | Description           |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector to negate. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Negate a 3D vector.

## normalize {#normalize}

Normalize a 3D vector to unit length.

::: code-group

```ts [TypeScript]
const result = await Vector3.normalize(value);
```

```ts [WebAssembly]
const result = Vector3.normalize(options);
```

```csharp [C#]
var result = Vector3.Normalize(value);
```

```java [Java]
var result = Vector3.normalize(value);
```

```python [Python]
result = Vector3.normalize(value)
```

```go [Go]
result, _, err := client.Vector3.Normalize(ctx, options.Vector3NormalizeOptions{Value: value})
```

```rust [Rust]
let result = Vector3::normalize(Vector3NormalizeOptions::new(value))?;
```

```cpp [C++]
auto result = Vector3::normalize(value);
```

:::

**Parameters** (the fields of `Vector3NormalizeOptions`)

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector to normalize. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Normalize a 3D vector to unit length.

## scale {#scale}

Scale a 3D vector by a scalar.

::: code-group

```ts [TypeScript]
const result = await Vector3.scale(value, factor);
```

```ts [WebAssembly]
const result = Vector3.scale(options);
```

```csharp [C#]
var result = Vector3.Scale(value, factor);
```

```java [Java]
var result = Vector3.scale(value, factor);
```

```python [Python]
result = Vector3.scale(value, factor)
```

```go [Go]
result, _, err := client.Vector3.Scale(ctx, options.Vector3ScaleOptions{Factor: factor, Value: value})
```

```rust [Rust]
let result = Vector3::scale(Vector3ScaleOptions::new(factor, value))?;
```

```cpp [C++]
auto result = Vector3::scale(value, factor);
```

:::

**Parameters** (the fields of `Vector3ScaleOptions`)

| Name                                                                            | Type                                       | Required | Description          |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------- |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | `number`                                   | yes      | The scale factor.    |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector to scale. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Scale a 3D vector by a scalar.

## subtract {#subtract}

Subtract two 3D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector3.subtract(a, b);
```

```ts [WebAssembly]
const result = Vector3.subtract(options);
```

```csharp [C#]
var result = Vector3.Subtract(a, b);
```

```java [Java]
var result = Vector3.subtract(a, b);
```

```python [Python]
result = Vector3.subtract(a, b)
```

```go [Go]
result, _, err := client.Vector3.Subtract(ctx, options.Vector3SubtractOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector3::subtract(Vector3SubtractOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector3::subtract(a, b);
```

:::

**Parameters** (the fields of `Vector3SubtractOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Subtract two 3D vectors.

## xy {#xy}

Return the XY components of a 3D vector.

::: code-group

```ts [TypeScript]
const result = await Vector3.xy(value);
```

```ts [WebAssembly]
const result = Vector3.xy(options);
```

```csharp [C#]
var result = Vector3.Xy(value);
```

```java [Java]
var result = Vector3.xy(value);
```

```python [Python]
result = Vector3.xy(value)
```

```go [Go]
result, _, err := client.Vector3.Xy(ctx, options.Vector3XyOptions{Value: value})
```

```rust [Rust]
let result = Vector3::xy(Vector3XyOptions::new(value))?;
```

```cpp [C++]
auto result = Vector3::xy(value);
```

:::

**Parameters** (the fields of `Vector3XyOptions`)

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The input vector. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Return the XY components of a 3D vector.
