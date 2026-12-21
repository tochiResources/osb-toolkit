---
title: Quaternion
outline: [2]
---

# Quaternion

A library class: its methods are called on the class itself.

| Method                          | Summary                                                       |
| ------------------------------- | ------------------------------------------------------------- |
| [conjugate](#conjugate)         | Return the conjugate of a quaternion.                         |
| [dot](#dot)                     | Compute the dot product of two quaternions.                   |
| [fromAxisAngle](#fromAxisAngle) | Build a quaternion from an axis and an angle (radians).       |
| [fromEuler](#fromEuler)         | Build a quaternion from intrinsic XYZ Euler angles (radians). |
| [identity](#identity)           | Return the identity quaternion.                               |
| [length](#length)               | Return the length of a quaternion.                            |
| [multiply](#multiply)           | Multiply two quaternions.                                     |
| [normalize](#normalize)         | Normalize a quaternion to unit length.                        |
| [rotateVector](#rotateVector)   | Rotate a 3D vector by a quaternion.                           |
| [slerp](#slerp)                 | Spherically interpolate between two quaternions.              |
| [toMatrix](#toMatrix)           | Convert a quaternion to a rotation matrix.                    |

## conjugate {#conjugate}

Return the conjugate of a quaternion.

::: code-group

```ts [TypeScript]
const result = await Quaternion.conjugate(quaternion);
```

```ts [WebAssembly]
const result = Quaternion.conjugate(options);
```

```csharp [C#]
var result = Quaternion.Conjugate(quaternion);
```

```java [Java]
var result = Quaternion.conjugate(quaternion);
```

```python [Python]
result = Quaternion.conjugate(quaternion)
```

```go [Go]
result, _, err := client.Quaternion.Conjugate(ctx, options.QuaternionConjugateOptions{Quaternion: quaternion})
```

```rust [Rust]
let result = Quaternion::conjugate(QuaternionConjugateOptions::new(quaternion))?;
```

```cpp [C++]
auto result = Quaternion::conjugate(quaternion);
```

:::

**Parameters** (the fields of `QuaternionConjugateOptions`)

| Name                                                                                    | Type                                             | Required | Description           |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The input quaternion. |

**Returns** [QuaternionResult](/reference/sdk/models/q#QuaternionResult): Return the conjugate of a quaternion.

## dot {#dot}

Compute the dot product of two quaternions.

::: code-group

```ts [TypeScript]
const result = await Quaternion.dot(a, b);
```

```ts [WebAssembly]
const result = Quaternion.dot(options);
```

```csharp [C#]
var result = Quaternion.Dot(a, b);
```

```java [Java]
var result = Quaternion.dot(a, b);
```

```python [Python]
result = Quaternion.dot(a, b)
```

```go [Go]
result, _, err := client.Quaternion.Dot(ctx, options.QuaternionDotOptions{A: a, B: b})
```

```rust [Rust]
let result = Quaternion::dot(QuaternionDotOptions::new(a, b))?;
```

```cpp [C++]
auto result = Quaternion::dot(a, b);
```

:::

**Parameters** (the fields of `QuaternionDotOptions`)

| Name                                                                  | Type                                             | Required | Description            |
| --------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The first quaternion.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The second quaternion. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Compute the dot product of two quaternions.

## fromAxisAngle {#fromAxisAngle}

Build a quaternion from an axis and an angle (radians).

::: code-group

```ts [TypeScript]
const result = await Quaternion.fromAxisAngle(axis, angle);
```

```ts [WebAssembly]
const result = Quaternion.fromAxisAngle(options);
```

```csharp [C#]
var result = Quaternion.FromAxisAngle(axis, angle);
```

```java [Java]
var result = Quaternion.fromAxisAngle(axis, angle);
```

```python [Python]
result = Quaternion.from_axis_angle(axis, angle)
```

```go [Go]
result, _, err := client.Quaternion.FromAxisAngle(ctx, options.QuaternionFromAxisAngleOptions{Angle: angle, Axis: axis})
```

```rust [Rust]
let result = Quaternion::from_axis_angle(QuaternionFromAxisAngleOptions::new(angle, axis))?;
```

```cpp [C++]
auto result = Quaternion::from_axis_angle(axis, angle);
```

:::

**Parameters** (the fields of `QuaternionFromAxisAngleOptions`)

| Name                                                                          | Type                                       | Required | Description                    |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number`                                   | yes      | The rotation angle in radians. |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)   | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The rotation axis.             |

**Returns** [QuaternionResult](/reference/sdk/models/q#QuaternionResult): Build a quaternion from an axis and an angle (radians).

## fromEuler {#fromEuler}

Build a quaternion from intrinsic XYZ Euler angles (radians).

::: code-group

```ts [TypeScript]
const result = await Quaternion.fromEuler(x, y, z);
```

```ts [WebAssembly]
const result = Quaternion.fromEuler(options);
```

```csharp [C#]
var result = Quaternion.FromEuler(x, y, z);
```

```java [Java]
var result = Quaternion.fromEuler(x, y, z);
```

```python [Python]
result = Quaternion.from_euler(x, y, z)
```

```go [Go]
result, _, err := client.Quaternion.FromEuler(ctx, options.QuaternionFromEulerOptions{X: x, Y: y, Z: z})
```

```rust [Rust]
let result = Quaternion::from_euler(QuaternionFromEulerOptions::new(x, y, z))?;
```

```cpp [C++]
auto result = Quaternion::from_euler(x, y, z);
```

:::

**Parameters** (the fields of `QuaternionFromEulerOptions`)

| Name                                                                  | Type     | Required | Description                |
| --------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | The X rotation in radians. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | The Y rotation in radians. |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go) | `number` | yes      | The Z rotation in radians. |

**Returns** [QuaternionResult](/reference/sdk/models/q#QuaternionResult): Build a quaternion from intrinsic XYZ Euler angles (radians).

## identity {#identity}

Return the identity quaternion.

::: code-group

```ts [TypeScript]
const result = await Quaternion.identity();
```

```ts [WebAssembly]
const result = Quaternion.identity();
```

```csharp [C#]
var result = Quaternion.Identity();
```

```java [Java]
var result = Quaternion.identity();
```

```python [Python]
result = Quaternion.identity()
```

```go [Go]
result, _, err := client.Quaternion.Identity(ctx)
```

```rust [Rust]
let result = Quaternion::identity()?;
```

```cpp [C++]
auto result = Quaternion::identity();
```

:::

**Returns** [QuaternionResult](/reference/sdk/models/q#QuaternionResult): Return the identity quaternion.

## length {#length}

Return the length of a quaternion.

::: code-group

```ts [TypeScript]
const result = await Quaternion.length(quaternion);
```

```ts [WebAssembly]
const result = Quaternion.length(options);
```

```csharp [C#]
var result = Quaternion.Length(quaternion);
```

```java [Java]
var result = Quaternion.length(quaternion);
```

```python [Python]
result = Quaternion.length(quaternion)
```

```go [Go]
result, _, err := client.Quaternion.Length(ctx, options.QuaternionLengthOptions{Quaternion: quaternion})
```

```rust [Rust]
let result = Quaternion::length(QuaternionLengthOptions::new(quaternion))?;
```

```cpp [C++]
auto result = Quaternion::length(quaternion);
```

:::

**Parameters** (the fields of `QuaternionLengthOptions`)

| Name                                                                                    | Type                                             | Required | Description           |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The input quaternion. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the length of a quaternion.

## multiply {#multiply}

Multiply two quaternions.

::: code-group

```ts [TypeScript]
const result = await Quaternion.multiply(a, b);
```

```ts [WebAssembly]
const result = Quaternion.multiply(options);
```

```csharp [C#]
var result = Quaternion.Multiply(a, b);
```

```java [Java]
var result = Quaternion.multiply(a, b);
```

```python [Python]
result = Quaternion.multiply(a, b)
```

```go [Go]
result, _, err := client.Quaternion.Multiply(ctx, options.QuaternionMultiplyOptions{A: a, B: b})
```

```rust [Rust]
let result = Quaternion::multiply(QuaternionMultiplyOptions::new(a, b))?;
```

```cpp [C++]
auto result = Quaternion::multiply(a, b);
```

:::

**Parameters** (the fields of `QuaternionMultiplyOptions`)

| Name                                                                  | Type                                             | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The left quaternion.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The right quaternion. |

**Returns** [QuaternionResult](/reference/sdk/models/q#QuaternionResult): Multiply two quaternions.

## normalize {#normalize}

Normalize a quaternion to unit length.

::: code-group

```ts [TypeScript]
const result = await Quaternion.normalize(quaternion);
```

```ts [WebAssembly]
const result = Quaternion.normalize(options);
```

```csharp [C#]
var result = Quaternion.Normalize(quaternion);
```

```java [Java]
var result = Quaternion.normalize(quaternion);
```

```python [Python]
result = Quaternion.normalize(quaternion)
```

```go [Go]
result, _, err := client.Quaternion.Normalize(ctx, options.QuaternionNormalizeOptions{Quaternion: quaternion})
```

```rust [Rust]
let result = Quaternion::normalize(QuaternionNormalizeOptions::new(quaternion))?;
```

```cpp [C++]
auto result = Quaternion::normalize(quaternion);
```

:::

**Parameters** (the fields of `QuaternionNormalizeOptions`)

| Name                                                                                    | Type                                             | Required | Description                  |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion to normalize. |

**Returns** [QuaternionResult](/reference/sdk/models/q#QuaternionResult): Normalize a quaternion to unit length.

## rotateVector {#rotateVector}

Rotate a 3D vector by a quaternion.

::: code-group

```ts [TypeScript]
const result = await Quaternion.rotateVector(quaternion, vector);
```

```ts [WebAssembly]
const result = Quaternion.rotateVector(options);
```

```csharp [C#]
var result = Quaternion.RotateVector(quaternion, vector);
```

```java [Java]
var result = Quaternion.rotateVector(quaternion, vector);
```

```python [Python]
result = Quaternion.rotate_vector(quaternion, vector)
```

```go [Go]
result, _, err := client.Quaternion.RotateVector(ctx, options.QuaternionRotateVectorOptions{Quaternion: quaternion, Vector: vector})
```

```rust [Rust]
let result = Quaternion::rotate_vector(QuaternionRotateVectorOptions::new(quaternion, vector))?;
```

```cpp [C++]
auto result = Quaternion::rotate_vector(quaternion, vector);
```

:::

**Parameters** (the fields of `QuaternionRotateVectorOptions`)

| Name                                                                                    | Type                                             | Required | Description              |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------ |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The rotation quaternion. |
| `vector` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vector` (C#, Go)         | [Vector3](/reference/sdk/models/v#Vector3)       | yes      | The vector to rotate.    |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Rotate a 3D vector by a quaternion.

## slerp {#slerp}

Spherically interpolate between two quaternions.

::: code-group

```ts [TypeScript]
const result = await Quaternion.slerp(a, b, t);
```

```ts [WebAssembly]
const result = Quaternion.slerp(options);
```

```csharp [C#]
var result = Quaternion.Slerp(a, b, t);
```

```java [Java]
var result = Quaternion.slerp(a, b, t);
```

```python [Python]
result = Quaternion.slerp(a, b, t)
```

```go [Go]
result, _, err := client.Quaternion.Slerp(ctx, options.QuaternionSlerpOptions{A: a, B: b, T: t})
```

```rust [Rust]
let result = Quaternion::slerp(QuaternionSlerpOptions::new(a, b, t))?;
```

```cpp [C++]
auto result = Quaternion::slerp(a, b, t);
```

:::

**Parameters** (the fields of `QuaternionSlerpOptions`)

| Name                                                                  | Type                                             | Required | Description                |
| --------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion at `t = 0`. |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion at `t = 1`. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number`                                         | yes      | The interpolation factor.  |

**Returns** [QuaternionResult](/reference/sdk/models/q#QuaternionResult): Spherically interpolate between two quaternions.

## toMatrix {#toMatrix}

Convert a quaternion to a rotation matrix.

::: code-group

```ts [TypeScript]
const result = await Quaternion.toMatrix(quaternion);
```

```ts [WebAssembly]
const result = Quaternion.toMatrix(options);
```

```csharp [C#]
var result = Quaternion.ToMatrix(quaternion);
```

```java [Java]
var result = Quaternion.toMatrix(quaternion);
```

```python [Python]
result = Quaternion.to_matrix(quaternion)
```

```go [Go]
result, _, err := client.Quaternion.ToMatrix(ctx, options.QuaternionToMatrixOptions{Quaternion: quaternion})
```

```rust [Rust]
let result = Quaternion::to_matrix(QuaternionToMatrixOptions::new(quaternion))?;
```

```cpp [C++]
auto result = Quaternion::to_matrix(quaternion);
```

:::

**Parameters** (the fields of `QuaternionToMatrixOptions`)

| Name                                                                                    | Type                                             | Required | Description                |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion to convert. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Convert a quaternion to a rotation matrix.
