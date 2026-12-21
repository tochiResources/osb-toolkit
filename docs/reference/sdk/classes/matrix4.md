---
title: Matrix4
outline: [2]
---

# Matrix4

A library class: its methods are called on the class itself.

| Method                              | Summary                                                            |
| ----------------------------------- | ------------------------------------------------------------------ |
| [determinant](#determinant)         | Compute the determinant of a 4x4 matrix.                           |
| [fromEuler](#fromEuler)             | Build a rotation matrix from intrinsic XYZ Euler angles (radians). |
| [fromQuaternion](#fromQuaternion)   | Convert a quaternion to a rotation matrix.                         |
| [identity](#identity)               | Return the 4x4 identity matrix.                                    |
| [lookAt](#lookAt)                   | Build a right-handed look-at view matrix.                          |
| [multiply](#multiply)               | Multiply two 4x4 matrices.                                         |
| [orthographic](#orthographic)       | Build a right-handed orthographic projection matrix.               |
| [perspective](#perspective)         | Build a right-handed perspective projection matrix.                |
| [rotationX](#rotationX)             | Build a rotation matrix around the X axis (radians).               |
| [rotationY](#rotationY)             | Build a rotation matrix around the Y axis (radians).               |
| [rotationZ](#rotationZ)             | Build a rotation matrix around the Z axis (radians).               |
| [scale](#scale)                     | Build a scale matrix.                                              |
| [transformPoint](#transformPoint)   | Project a 3D point through a 4x4 matrix.                           |
| [transformVector](#transformVector) | Transform a 4D vector by a 4x4 matrix.                             |
| [translation](#translation)         | Build a translation matrix.                                        |
| [transpose](#transpose)             | Transpose a 4x4 matrix.                                            |

## determinant {#determinant}

Compute the determinant of a 4x4 matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.determinant(value);
```

```ts [WebAssembly]
const result = Matrix4.determinant(options);
```

```csharp [C#]
var result = Matrix4.Determinant(value);
```

```java [Java]
var result = Matrix4.determinant(value);
```

```python [Python]
result = Matrix4.determinant(value)
```

```go [Go]
result, _, err := client.Matrix4.Determinant(ctx, options.Matrix4DeterminantOptions{Value: value})
```

```rust [Rust]
let result = Matrix4::determinant(Matrix4DeterminantOptions::new(value))?;
```

```cpp [C++]
auto result = Matrix4::determinant(value);
```

:::

**Parameters** (the fields of `Matrix4DeterminantOptions`)

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The input matrix. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Compute the determinant of a 4x4 matrix.

## fromEuler {#fromEuler}

Build a rotation matrix from intrinsic XYZ Euler angles (radians).

::: code-group

```ts [TypeScript]
const result = await Matrix4.fromEuler(x, y, z);
```

```ts [WebAssembly]
const result = Matrix4.fromEuler(options);
```

```csharp [C#]
var result = Matrix4.FromEuler(x, y, z);
```

```java [Java]
var result = Matrix4.fromEuler(x, y, z);
```

```python [Python]
result = Matrix4.from_euler(x, y, z)
```

```go [Go]
result, _, err := client.Matrix4.FromEuler(ctx, options.Matrix4FromEulerOptions{X: x, Y: y, Z: z})
```

```rust [Rust]
let result = Matrix4::from_euler(Matrix4FromEulerOptions::new(x, y, z))?;
```

```cpp [C++]
auto result = Matrix4::from_euler(x, y, z);
```

:::

**Parameters** (the fields of `Matrix4FromEulerOptions`)

| Name                                                                  | Type     | Required | Description                |
| --------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | The X rotation in radians. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | The Y rotation in radians. |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go) | `number` | yes      | The Z rotation in radians. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a rotation matrix from intrinsic XYZ Euler angles (radians).

## fromQuaternion {#fromQuaternion}

Convert a quaternion to a rotation matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.fromQuaternion(quaternion);
```

```ts [WebAssembly]
const result = Matrix4.fromQuaternion(options);
```

```csharp [C#]
var result = Matrix4.FromQuaternion(quaternion);
```

```java [Java]
var result = Matrix4.fromQuaternion(quaternion);
```

```python [Python]
result = Matrix4.from_quaternion(quaternion)
```

```go [Go]
result, _, err := client.Matrix4.FromQuaternion(ctx, options.Matrix4FromQuaternionOptions{Quaternion: quaternion})
```

```rust [Rust]
let result = Matrix4::from_quaternion(Matrix4FromQuaternionOptions::new(quaternion))?;
```

```cpp [C++]
auto result = Matrix4::from_quaternion(quaternion);
```

:::

**Parameters** (the fields of `Matrix4FromQuaternionOptions`)

| Name                                                                                    | Type                                             | Required | Description                |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion to convert. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Convert a quaternion to a rotation matrix.

## identity {#identity}

Return the 4x4 identity matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.identity();
```

```ts [WebAssembly]
const result = Matrix4.identity();
```

```csharp [C#]
var result = Matrix4.Identity();
```

```java [Java]
var result = Matrix4.identity();
```

```python [Python]
result = Matrix4.identity()
```

```go [Go]
result, _, err := client.Matrix4.Identity(ctx)
```

```rust [Rust]
let result = Matrix4::identity()?;
```

```cpp [C++]
auto result = Matrix4::identity();
```

:::

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Return the 4x4 identity matrix.

## lookAt {#lookAt}

Build a right-handed look-at view matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.lookAt(eye, target, up);
```

```ts [WebAssembly]
const result = Matrix4.lookAt(options);
```

```csharp [C#]
var result = Matrix4.LookAt(eye, target, up);
```

```java [Java]
var result = Matrix4.lookAt(eye, target, up);
```

```python [Python]
result = Matrix4.look_at(eye, target, up)
```

```go [Go]
result, _, err := client.Matrix4.LookAt(ctx, options.Matrix4LookAtOptions{Eye: eye, Target: target, Up: up})
```

```rust [Rust]
let result = Matrix4::look_at(Matrix4LookAtOptions::new(eye, target, up))?;
```

```cpp [C++]
auto result = Matrix4::look_at(eye, target, up);
```

:::

**Parameters** (the fields of `Matrix4LookAtOptions`)

| Name                                                                            | Type                                       | Required | Description         |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------- |
| `eye` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Eye` (C#, Go)       | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The eye position.   |
| `target` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Target` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The look-at target. |
| `up` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Up` (C#, Go)         | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The up vector.      |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a right-handed look-at view matrix.

## multiply {#multiply}

Multiply two 4x4 matrices.

::: code-group

```ts [TypeScript]
const result = await Matrix4.multiply(a, b);
```

```ts [WebAssembly]
const result = Matrix4.multiply(options);
```

```csharp [C#]
var result = Matrix4.Multiply(a, b);
```

```java [Java]
var result = Matrix4.multiply(a, b);
```

```python [Python]
result = Matrix4.multiply(a, b)
```

```go [Go]
result, _, err := client.Matrix4.Multiply(ctx, options.Matrix4MultiplyOptions{A: a, B: b})
```

```rust [Rust]
let result = Matrix4::multiply(Matrix4MultiplyOptions::new(a, b))?;
```

```cpp [C++]
auto result = Matrix4::multiply(a, b);
```

:::

**Parameters** (the fields of `Matrix4MultiplyOptions`)

| Name                                                                  | Type                                       | Required | Description       |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The left matrix.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The right matrix. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Multiply two 4x4 matrices.

## orthographic {#orthographic}

Build a right-handed orthographic projection matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.orthographic(left, right, bottom, top, near, far);
```

```ts [WebAssembly]
const result = Matrix4.orthographic(options);
```

```csharp [C#]
var result = Matrix4.Orthographic(left, right, bottom, top, near, far);
```

```java [Java]
var result = Matrix4.orthographic(left, right, bottom, top, near, far);
```

```python [Python]
result = Matrix4.orthographic(left, right, bottom, top, near, far)
```

```go [Go]
result, _, err := client.Matrix4.Orthographic(ctx, options.Matrix4OrthographicOptions{Bottom: bottom, Far: far, Left: left, Near: near, Right: right, Top: top})
```

```rust [Rust]
let result = Matrix4::orthographic(Matrix4OrthographicOptions::new(bottom, far, left, near, right, top))?;
```

```cpp [C++]
auto result = Matrix4::orthographic(left, right, bottom, top, near, far);
```

:::

**Parameters** (the fields of `Matrix4OrthographicOptions`)

| Name                                                                            | Type     | Required | Description             |
| ------------------------------------------------------------------------------- | -------- | -------- | ----------------------- |
| `bottom` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bottom` (C#, Go) | `number` | yes      | The bottom clip plane.  |
| `far` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Far` (C#, Go)       | `number` | yes      | The far clip distance.  |
| `left` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Left` (C#, Go)     | `number` | yes      | The left clip plane.    |
| `near` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Near` (C#, Go)     | `number` | yes      | The near clip distance. |
| `right` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Right` (C#, Go)   | `number` | yes      | The right clip plane.   |
| `top` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Top` (C#, Go)       | `number` | yes      | The top clip plane.     |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a right-handed orthographic projection matrix.

## perspective {#perspective}

Build a right-handed perspective projection matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.perspective(fovY, aspect, near, far);
```

```ts [WebAssembly]
const result = Matrix4.perspective(options);
```

```csharp [C#]
var result = Matrix4.Perspective(fovY, aspect, near, far);
```

```java [Java]
var result = Matrix4.perspective(fovY, aspect, near, far);
```

```python [Python]
result = Matrix4.perspective(fovY, aspect, near, far)
```

```go [Go]
result, _, err := client.Matrix4.Perspective(ctx, options.Matrix4PerspectiveOptions{Aspect: aspect, Far: far, FovY: fovY, Near: near})
```

```rust [Rust]
let result = Matrix4::perspective(Matrix4PerspectiveOptions::new(aspect, far, fov_y, near))?;
```

```cpp [C++]
auto result = Matrix4::perspective(fov_y, aspect, near, far);
```

:::

**Parameters** (the fields of `Matrix4PerspectiveOptions`)

| Name                                                                                   | Type     | Required | Description                            |
| -------------------------------------------------------------------------------------- | -------- | -------- | -------------------------------------- |
| `aspect` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Aspect` (C#, Go)        | `number` | yes      | The aspect ratio (width / height).     |
| `far` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Far` (C#, Go)              | `number` | yes      | The far clip distance.                 |
| `fovY` (TypeScript, WebAssembly, Java, Python) · `FovY` (C#, Go) · `fov_y` (Rust, C++) | `number` | yes      | The vertical field of view in radians. |
| `near` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Near` (C#, Go)            | `number` | yes      | The near clip distance.                |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a right-handed perspective projection matrix.

## rotationX {#rotationX}

Build a rotation matrix around the X axis (radians).

::: code-group

```ts [TypeScript]
const result = await Matrix4.rotationX(angle);
```

```ts [WebAssembly]
const result = Matrix4.rotationX(options);
```

```csharp [C#]
var result = Matrix4.RotationX(angle);
```

```java [Java]
var result = Matrix4.rotationX(angle);
```

```python [Python]
result = Matrix4.rotation_x(angle)
```

```go [Go]
result, _, err := client.Matrix4.RotationX(ctx, options.Matrix4RotationXOptions{Angle: angle})
```

```rust [Rust]
let result = Matrix4::rotation_x(Matrix4RotationXOptions::new(angle))?;
```

```cpp [C++]
auto result = Matrix4::rotation_x(angle);
```

:::

**Parameters** (the fields of `Matrix4RotationXOptions`)

| Name                                                                          | Type     | Required | Description                    |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number` | yes      | The rotation angle in radians. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a rotation matrix around the X axis (radians).

## rotationY {#rotationY}

Build a rotation matrix around the Y axis (radians).

::: code-group

```ts [TypeScript]
const result = await Matrix4.rotationY(angle);
```

```ts [WebAssembly]
const result = Matrix4.rotationY(options);
```

```csharp [C#]
var result = Matrix4.RotationY(angle);
```

```java [Java]
var result = Matrix4.rotationY(angle);
```

```python [Python]
result = Matrix4.rotation_y(angle)
```

```go [Go]
result, _, err := client.Matrix4.RotationY(ctx, options.Matrix4RotationYOptions{Angle: angle})
```

```rust [Rust]
let result = Matrix4::rotation_y(Matrix4RotationYOptions::new(angle))?;
```

```cpp [C++]
auto result = Matrix4::rotation_y(angle);
```

:::

**Parameters** (the fields of `Matrix4RotationYOptions`)

| Name                                                                          | Type     | Required | Description                    |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number` | yes      | The rotation angle in radians. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a rotation matrix around the Y axis (radians).

## rotationZ {#rotationZ}

Build a rotation matrix around the Z axis (radians).

::: code-group

```ts [TypeScript]
const result = await Matrix4.rotationZ(angle);
```

```ts [WebAssembly]
const result = Matrix4.rotationZ(options);
```

```csharp [C#]
var result = Matrix4.RotationZ(angle);
```

```java [Java]
var result = Matrix4.rotationZ(angle);
```

```python [Python]
result = Matrix4.rotation_z(angle)
```

```go [Go]
result, _, err := client.Matrix4.RotationZ(ctx, options.Matrix4RotationZOptions{Angle: angle})
```

```rust [Rust]
let result = Matrix4::rotation_z(Matrix4RotationZOptions::new(angle))?;
```

```cpp [C++]
auto result = Matrix4::rotation_z(angle);
```

:::

**Parameters** (the fields of `Matrix4RotationZOptions`)

| Name                                                                          | Type     | Required | Description                    |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number` | yes      | The rotation angle in radians. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a rotation matrix around the Z axis (radians).

## scale {#scale}

Build a scale matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.scale(scale);
```

```ts [WebAssembly]
const result = Matrix4.scale(options);
```

```csharp [C#]
var result = Matrix4.Scale(scale);
```

```java [Java]
var result = Matrix4.scale(scale);
```

```python [Python]
result = Matrix4.scale(scale)
```

```go [Go]
result, _, err := client.Matrix4.Scale(ctx, options.Matrix4ScaleOptions{Scale: scale})
```

```rust [Rust]
let result = Matrix4::scale(Matrix4ScaleOptions::new(scale))?;
```

```cpp [C++]
auto result = Matrix4::scale(scale);
```

:::

**Parameters** (the fields of `Matrix4ScaleOptions`)

| Name                                                                          | Type                                       | Required | Description         |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------- |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The per-axis scale. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a scale matrix.

## transformPoint {#transformPoint}

Project a 3D point through a 4x4 matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.transformPoint(matrix, point);
```

```ts [WebAssembly]
const result = Matrix4.transformPoint(options);
```

```csharp [C#]
var result = Matrix4.TransformPoint(matrix, point);
```

```java [Java]
var result = Matrix4.transformPoint(matrix, point);
```

```python [Python]
result = Matrix4.transform_point(matrix, point)
```

```go [Go]
result, _, err := client.Matrix4.TransformPoint(ctx, options.Matrix4TransformPointOptions{Matrix: matrix, Point: point})
```

```rust [Rust]
let result = Matrix4::transform_point(Matrix4TransformPointOptions::new(matrix, point))?;
```

```cpp [C++]
auto result = Matrix4::transform_point(matrix, point);
```

:::

**Parameters** (the fields of `Matrix4TransformPointOptions`)

| Name                                                                            | Type                                       | Required | Description             |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `matrix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Matrix` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The transform matrix.   |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go)   | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The point to transform. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Project a 3D point through a 4x4 matrix.

## transformVector {#transformVector}

Transform a 4D vector by a 4x4 matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.transformVector(matrix, vector);
```

```ts [WebAssembly]
const result = Matrix4.transformVector(options);
```

```csharp [C#]
var result = Matrix4.TransformVector(matrix, vector);
```

```java [Java]
var result = Matrix4.transformVector(matrix, vector);
```

```python [Python]
result = Matrix4.transform_vector(matrix, vector)
```

```go [Go]
result, _, err := client.Matrix4.TransformVector(ctx, options.Matrix4TransformVectorOptions{Matrix: matrix, Vector: vector})
```

```rust [Rust]
let result = Matrix4::transform_vector(Matrix4TransformVectorOptions::new(matrix, vector))?;
```

```cpp [C++]
auto result = Matrix4::transform_vector(matrix, vector);
```

:::

**Parameters** (the fields of `Matrix4TransformVectorOptions`)

| Name                                                                            | Type                                       | Required | Description              |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `matrix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Matrix` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The transform matrix.    |
| `vector` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vector` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The vector to transform. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Transform a 4D vector by a 4x4 matrix.

## translation {#translation}

Build a translation matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.translation(translation);
```

```ts [WebAssembly]
const result = Matrix4.translation(options);
```

```csharp [C#]
var result = Matrix4.Translation(translation);
```

```java [Java]
var result = Matrix4.translation(translation);
```

```python [Python]
result = Matrix4.translation(translation)
```

```go [Go]
result, _, err := client.Matrix4.Translation(ctx, options.Matrix4TranslationOptions{Translation: translation})
```

```rust [Rust]
let result = Matrix4::translation(Matrix4TranslationOptions::new(translation))?;
```

```cpp [C++]
auto result = Matrix4::translation(translation);
```

:::

**Parameters** (the fields of `Matrix4TranslationOptions`)

| Name                                                                                      | Type                                       | Required | Description             |
| ----------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `translation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Translation` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The translation vector. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Build a translation matrix.

## transpose {#transpose}

Transpose a 4x4 matrix.

::: code-group

```ts [TypeScript]
const result = await Matrix4.transpose(value);
```

```ts [WebAssembly]
const result = Matrix4.transpose(options);
```

```csharp [C#]
var result = Matrix4.Transpose(value);
```

```java [Java]
var result = Matrix4.transpose(value);
```

```python [Python]
result = Matrix4.transpose(value)
```

```go [Go]
result, _, err := client.Matrix4.Transpose(ctx, options.Matrix4TransposeOptions{Value: value})
```

```rust [Rust]
let result = Matrix4::transpose(Matrix4TransposeOptions::new(value))?;
```

```cpp [C++]
auto result = Matrix4::transpose(value);
```

:::

**Parameters** (the fields of `Matrix4TransposeOptions`)

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The matrix to transpose. |

**Returns** [Matrix4Result](/reference/sdk/models/m#Matrix4Result): Transpose a 4x4 matrix.
