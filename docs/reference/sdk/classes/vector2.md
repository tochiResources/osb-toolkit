---
title: Vector2
outline: [2]
---

# Vector2

A library class: its methods are called on the class itself.

| Method                          | Summary                                                  |
| ------------------------------- | -------------------------------------------------------- |
| [add](#add)                     | Add two 2D vectors.                                      |
| [distance](#distance)           | Return the distance between two 2D vectors.              |
| [dot](#dot)                     | Compute the dot product of two 2D vectors.               |
| [length](#length)               | Return the length of a 2D vector.                        |
| [lengthSquared](#lengthSquared) | Return the squared length of a 2D vector.                |
| [lerp](#lerp)                   | Linearly interpolate between two 2D vectors.             |
| [max](#max)                     | Return the component-wise maximum of two 2D vectors.     |
| [min](#min)                     | Return the component-wise minimum of two 2D vectors.     |
| [multiply](#multiply)           | Multiply two 2D vectors component-wise.                  |
| [negate](#negate)               | Negate a 2D vector.                                      |
| [normalize](#normalize)         | Normalize a 2D vector to unit length.                    |
| [perpendicular](#perpendicular) | Return a 2D vector rotated 90 degrees counter-clockwise. |
| [reflect](#reflect)             | Reflect a 2D vector about a normal.                      |
| [scale](#scale)                 | Scale a 2D vector by a scalar.                           |
| [subtract](#subtract)           | Subtract two 2D vectors.                                 |

## add {#add}

Add two 2D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector2.add(a, b);
```

```ts [WebAssembly]
const result = Vector2.add(options);
```

```csharp [C#]
var result = Vector2.Add(a, b);
```

```java [Java]
var result = Vector2.add(a, b);
```

```python [Python]
result = Vector2.add(a, b)
```

```go [Go]
result, _, err := client.Vector2.Add(ctx, options.Vector2AddOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector2::add(Vector2AddOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector2::add(a, b);
```

:::

**Parameters** (the fields of `Vector2AddOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Add two 2D vectors.

## distance {#distance}

Return the distance between two 2D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector2.distance(a, b);
```

```ts [WebAssembly]
const result = Vector2.distance(options);
```

```csharp [C#]
var result = Vector2.Distance(a, b);
```

```java [Java]
var result = Vector2.distance(a, b);
```

```python [Python]
result = Vector2.distance(a, b)
```

```go [Go]
result, _, err := client.Vector2.Distance(ctx, options.Vector2DistanceOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector2::distance(Vector2DistanceOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector2::distance(a, b);
```

:::

**Parameters** (the fields of `Vector2DistanceOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Return the distance between two 2D vectors.

## dot {#dot}

Compute the dot product of two 2D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector2.dot(a, b);
```

```ts [WebAssembly]
const result = Vector2.dot(options);
```

```csharp [C#]
var result = Vector2.Dot(a, b);
```

```java [Java]
var result = Vector2.dot(a, b);
```

```python [Python]
result = Vector2.dot(a, b)
```

```go [Go]
result, _, err := client.Vector2.Dot(ctx, options.Vector2DotOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector2::dot(Vector2DotOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector2::dot(a, b);
```

:::

**Parameters** (the fields of `Vector2DotOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Compute the dot product of two 2D vectors.

## length {#length}

Return the length of a 2D vector.

::: code-group

```ts [TypeScript]
const result = await Vector2.length(value);
```

```ts [WebAssembly]
const result = Vector2.length(options);
```

```csharp [C#]
var result = Vector2.Length(value);
```

```java [Java]
var result = Vector2.length(value);
```

```python [Python]
result = Vector2.length(value)
```

```go [Go]
result, _, err := client.Vector2.Length(ctx, options.Vector2LengthOptions{Value: value})
```

```rust [Rust]
let result = Vector2::length(Vector2LengthOptions::new(value))?;
```

```cpp [C++]
auto result = Vector2::length(value);
```

:::

**Parameters** (the fields of `Vector2LengthOptions`)

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The input vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Return the length of a 2D vector.

## lengthSquared {#lengthSquared}

Return the squared length of a 2D vector.

::: code-group

```ts [TypeScript]
const result = await Vector2.lengthSquared(value);
```

```ts [WebAssembly]
const result = Vector2.lengthSquared(options);
```

```csharp [C#]
var result = Vector2.LengthSquared(value);
```

```java [Java]
var result = Vector2.lengthSquared(value);
```

```python [Python]
result = Vector2.length_squared(value)
```

```go [Go]
result, _, err := client.Vector2.LengthSquared(ctx, options.Vector2LengthSquaredOptions{Value: value})
```

```rust [Rust]
let result = Vector2::length_squared(Vector2LengthSquaredOptions::new(value))?;
```

```cpp [C++]
auto result = Vector2::length_squared(value);
```

:::

**Parameters** (the fields of `Vector2LengthSquaredOptions`)

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The input vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Return the squared length of a 2D vector.

## lerp {#lerp}

Linearly interpolate between two 2D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector2.lerp(a, b, t);
```

```ts [WebAssembly]
const result = Vector2.lerp(options);
```

```csharp [C#]
var result = Vector2.Lerp(a, b, t);
```

```java [Java]
var result = Vector2.lerp(a, b, t);
```

```python [Python]
result = Vector2.lerp(a, b, t)
```

```go [Go]
result, _, err := client.Vector2.Lerp(ctx, options.Vector2LerpOptions{A: a, B: b, T: t})
```

```rust [Rust]
let result = Vector2::lerp(Vector2LerpOptions::new(a, b, t))?;
```

```cpp [C++]
auto result = Vector2::lerp(a, b, t);
```

:::

**Parameters** (the fields of `Vector2LerpOptions`)

| Name                                                                  | Type                                       | Required | Description               |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector at `t = 0`.    |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector at `t = 1`.    |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number`                                   | yes      | The interpolation factor. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Linearly interpolate between two 2D vectors.

## max {#max}

Return the component-wise maximum of two 2D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector2.max(a, b);
```

```ts [WebAssembly]
const result = Vector2.max(options);
```

```csharp [C#]
var result = Vector2.Max(a, b);
```

```java [Java]
var result = Vector2.max(a, b);
```

```python [Python]
result = Vector2.max(a, b)
```

```go [Go]
result, _, err := client.Vector2.Max(ctx, options.Vector2MaxOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector2::max(Vector2MaxOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector2::max(a, b);
```

:::

**Parameters** (the fields of `Vector2MaxOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Return the component-wise maximum of two 2D vectors.

## min {#min}

Return the component-wise minimum of two 2D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector2.min(a, b);
```

```ts [WebAssembly]
const result = Vector2.min(options);
```

```csharp [C#]
var result = Vector2.Min(a, b);
```

```java [Java]
var result = Vector2.min(a, b);
```

```python [Python]
result = Vector2.min(a, b)
```

```go [Go]
result, _, err := client.Vector2.Min(ctx, options.Vector2MinOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector2::min(Vector2MinOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector2::min(a, b);
```

:::

**Parameters** (the fields of `Vector2MinOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Return the component-wise minimum of two 2D vectors.

## multiply {#multiply}

Multiply two 2D vectors component-wise.

::: code-group

```ts [TypeScript]
const result = await Vector2.multiply(a, b);
```

```ts [WebAssembly]
const result = Vector2.multiply(options);
```

```csharp [C#]
var result = Vector2.Multiply(a, b);
```

```java [Java]
var result = Vector2.multiply(a, b);
```

```python [Python]
result = Vector2.multiply(a, b)
```

```go [Go]
result, _, err := client.Vector2.Multiply(ctx, options.Vector2MultiplyOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector2::multiply(Vector2MultiplyOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector2::multiply(a, b);
```

:::

**Parameters** (the fields of `Vector2MultiplyOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Multiply two 2D vectors component-wise.

## negate {#negate}

Negate a 2D vector.

::: code-group

```ts [TypeScript]
const result = await Vector2.negate(value);
```

```ts [WebAssembly]
const result = Vector2.negate(options);
```

```csharp [C#]
var result = Vector2.Negate(value);
```

```java [Java]
var result = Vector2.negate(value);
```

```python [Python]
result = Vector2.negate(value)
```

```go [Go]
result, _, err := client.Vector2.Negate(ctx, options.Vector2NegateOptions{Value: value})
```

```rust [Rust]
let result = Vector2::negate(Vector2NegateOptions::new(value))?;
```

```cpp [C++]
auto result = Vector2::negate(value);
```

:::

**Parameters** (the fields of `Vector2NegateOptions`)

| Name                                                                          | Type                                       | Required | Description           |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector to negate. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Negate a 2D vector.

## normalize {#normalize}

Normalize a 2D vector to unit length.

::: code-group

```ts [TypeScript]
const result = await Vector2.normalize(value);
```

```ts [WebAssembly]
const result = Vector2.normalize(options);
```

```csharp [C#]
var result = Vector2.Normalize(value);
```

```java [Java]
var result = Vector2.normalize(value);
```

```python [Python]
result = Vector2.normalize(value)
```

```go [Go]
result, _, err := client.Vector2.Normalize(ctx, options.Vector2NormalizeOptions{Value: value})
```

```rust [Rust]
let result = Vector2::normalize(Vector2NormalizeOptions::new(value))?;
```

```cpp [C++]
auto result = Vector2::normalize(value);
```

:::

**Parameters** (the fields of `Vector2NormalizeOptions`)

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector to normalize. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Normalize a 2D vector to unit length.

## perpendicular {#perpendicular}

Return a 2D vector rotated 90 degrees counter-clockwise.

::: code-group

```ts [TypeScript]
const result = await Vector2.perpendicular(value);
```

```ts [WebAssembly]
const result = Vector2.perpendicular(options);
```

```csharp [C#]
var result = Vector2.Perpendicular(value);
```

```java [Java]
var result = Vector2.perpendicular(value);
```

```python [Python]
result = Vector2.perpendicular(value)
```

```go [Go]
result, _, err := client.Vector2.Perpendicular(ctx, options.Vector2PerpendicularOptions{Value: value})
```

```rust [Rust]
let result = Vector2::perpendicular(Vector2PerpendicularOptions::new(value))?;
```

```cpp [C++]
auto result = Vector2::perpendicular(value);
```

:::

**Parameters** (the fields of `Vector2PerpendicularOptions`)

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The input vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Return a 2D vector rotated 90 degrees counter-clockwise.

## reflect {#reflect}

Reflect a 2D vector about a normal.

::: code-group

```ts [TypeScript]
const result = await Vector2.reflect(vector, normal);
```

```ts [WebAssembly]
const result = Vector2.reflect(options);
```

```csharp [C#]
var result = Vector2.Reflect(vector, normal);
```

```java [Java]
var result = Vector2.reflect(vector, normal);
```

```python [Python]
result = Vector2.reflect(vector, normal)
```

```go [Go]
result, _, err := client.Vector2.Reflect(ctx, options.Vector2ReflectOptions{Normal: normal, Vector: vector})
```

```rust [Rust]
let result = Vector2::reflect(Vector2ReflectOptions::new(normal, vector))?;
```

```cpp [C++]
auto result = Vector2::reflect(vector, normal);
```

:::

**Parameters** (the fields of `Vector2ReflectOptions`)

| Name                                                                            | Type                                       | Required | Description            |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ---------------------- |
| `normal` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Normal` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The reflection normal. |
| `vector` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vector` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector to reflect. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Reflect a 2D vector about a normal.

## scale {#scale}

Scale a 2D vector by a scalar.

::: code-group

```ts [TypeScript]
const result = await Vector2.scale(value, factor);
```

```ts [WebAssembly]
const result = Vector2.scale(options);
```

```csharp [C#]
var result = Vector2.Scale(value, factor);
```

```java [Java]
var result = Vector2.scale(value, factor);
```

```python [Python]
result = Vector2.scale(value, factor)
```

```go [Go]
result, _, err := client.Vector2.Scale(ctx, options.Vector2ScaleOptions{Factor: factor, Value: value})
```

```rust [Rust]
let result = Vector2::scale(Vector2ScaleOptions::new(factor, value))?;
```

```cpp [C++]
auto result = Vector2::scale(value, factor);
```

:::

**Parameters** (the fields of `Vector2ScaleOptions`)

| Name                                                                            | Type                                       | Required | Description          |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------- |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | `number`                                   | yes      | The scale factor.    |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector to scale. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Scale a 2D vector by a scalar.

## subtract {#subtract}

Subtract two 2D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector2.subtract(a, b);
```

```ts [WebAssembly]
const result = Vector2.subtract(options);
```

```csharp [C#]
var result = Vector2.Subtract(a, b);
```

```java [Java]
var result = Vector2.subtract(a, b);
```

```python [Python]
result = Vector2.subtract(a, b)
```

```go [Go]
result, _, err := client.Vector2.Subtract(ctx, options.Vector2SubtractOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector2::subtract(Vector2SubtractOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector2::subtract(a, b);
```

:::

**Parameters** (the fields of `Vector2SubtractOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Subtract two 2D vectors.
