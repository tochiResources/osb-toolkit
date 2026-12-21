---
title: Vector4
outline: [2]
---

# Vector4

A library class: its methods are called on the class itself.

| Method                  | Summary                                    |
| ----------------------- | ------------------------------------------ |
| [add](#add)             | Add two 4D vectors.                        |
| [dot](#dot)             | Compute the dot product of two 4D vectors. |
| [length](#length)       | Return the length of a 4D vector.          |
| [normalize](#normalize) | Normalize a 4D vector to unit length.      |
| [scale](#scale)         | Scale a 4D vector by a scalar.             |
| [subtract](#subtract)   | Subtract two 4D vectors.                   |

## add {#add}

Add two 4D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector4.add(a, b);
```

```ts [WebAssembly]
const result = Vector4.add(options);
```

```csharp [C#]
var result = Vector4.Add(a, b);
```

```java [Java]
var result = Vector4.add(a, b);
```

```python [Python]
result = Vector4.add(a, b)
```

```go [Go]
result, _, err := client.Vector4.Add(ctx, options.Vector4AddOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector4::add(Vector4AddOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector4::add(a, b);
```

:::

**Parameters** (the fields of `Vector4AddOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The first 4D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The second 4D vector. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Add two 4D vectors.

## dot {#dot}

Compute the dot product of two 4D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector4.dot(a, b);
```

```ts [WebAssembly]
const result = Vector4.dot(options);
```

```csharp [C#]
var result = Vector4.Dot(a, b);
```

```java [Java]
var result = Vector4.dot(a, b);
```

```python [Python]
result = Vector4.dot(a, b)
```

```go [Go]
result, _, err := client.Vector4.Dot(ctx, options.Vector4DotOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector4::dot(Vector4DotOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector4::dot(a, b);
```

:::

**Parameters** (the fields of `Vector4DotOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The first 4D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The second 4D vector. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Compute the dot product of two 4D vectors.

## length {#length}

Return the length of a 4D vector.

::: code-group

```ts [TypeScript]
const result = await Vector4.length(value);
```

```ts [WebAssembly]
const result = Vector4.length(options);
```

```csharp [C#]
var result = Vector4.Length(value);
```

```java [Java]
var result = Vector4.length(value);
```

```python [Python]
result = Vector4.length(value)
```

```go [Go]
result, _, err := client.Vector4.Length(ctx, options.Vector4LengthOptions{Value: value})
```

```rust [Rust]
let result = Vector4::length(Vector4LengthOptions::new(value))?;
```

```cpp [C++]
auto result = Vector4::length(value);
```

:::

**Parameters** (the fields of `Vector4LengthOptions`)

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The input vector. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Return the length of a 4D vector.

## normalize {#normalize}

Normalize a 4D vector to unit length.

::: code-group

```ts [TypeScript]
const result = await Vector4.normalize(value);
```

```ts [WebAssembly]
const result = Vector4.normalize(options);
```

```csharp [C#]
var result = Vector4.Normalize(value);
```

```java [Java]
var result = Vector4.normalize(value);
```

```python [Python]
result = Vector4.normalize(value)
```

```go [Go]
result, _, err := client.Vector4.Normalize(ctx, options.Vector4NormalizeOptions{Value: value})
```

```rust [Rust]
let result = Vector4::normalize(Vector4NormalizeOptions::new(value))?;
```

```cpp [C++]
auto result = Vector4::normalize(value);
```

:::

**Parameters** (the fields of `Vector4NormalizeOptions`)

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The vector to normalize. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Normalize a 4D vector to unit length.

## scale {#scale}

Scale a 4D vector by a scalar.

::: code-group

```ts [TypeScript]
const result = await Vector4.scale(value, factor);
```

```ts [WebAssembly]
const result = Vector4.scale(options);
```

```csharp [C#]
var result = Vector4.Scale(value, factor);
```

```java [Java]
var result = Vector4.scale(value, factor);
```

```python [Python]
result = Vector4.scale(value, factor)
```

```go [Go]
result, _, err := client.Vector4.Scale(ctx, options.Vector4ScaleOptions{Factor: factor, Value: value})
```

```rust [Rust]
let result = Vector4::scale(Vector4ScaleOptions::new(factor, value))?;
```

```cpp [C++]
auto result = Vector4::scale(value, factor);
```

:::

**Parameters** (the fields of `Vector4ScaleOptions`)

| Name                                                                            | Type                                       | Required | Description          |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------- |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | `number`                                   | yes      | The scale factor.    |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The vector to scale. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Scale a 4D vector by a scalar.

## subtract {#subtract}

Subtract two 4D vectors.

::: code-group

```ts [TypeScript]
const result = await Vector4.subtract(a, b);
```

```ts [WebAssembly]
const result = Vector4.subtract(options);
```

```csharp [C#]
var result = Vector4.Subtract(a, b);
```

```java [Java]
var result = Vector4.subtract(a, b);
```

```python [Python]
result = Vector4.subtract(a, b)
```

```go [Go]
result, _, err := client.Vector4.Subtract(ctx, options.Vector4SubtractOptions{A: a, B: b})
```

```rust [Rust]
let result = Vector4::subtract(Vector4SubtractOptions::new(a, b))?;
```

```cpp [C++]
auto result = Vector4::subtract(a, b);
```

:::

**Parameters** (the fields of `Vector4SubtractOptions`)

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The first 4D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The second 4D vector. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Subtract two 4D vectors.
