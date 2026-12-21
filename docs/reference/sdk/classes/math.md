---
title: Math
outline: [2]
---

# Math

A library class: its methods are called on the class itself.

| Method                    | Summary                                                              |
| ------------------------- | -------------------------------------------------------------------- |
| [abs](#abs)               | Return the absolute value.                                           |
| [acos](#acos)             | Return the arccosine in radians.                                     |
| [asin](#asin)             | Return the arcsine in radians.                                       |
| [atan](#atan)             | Return the arctangent in radians.                                    |
| [atan2](#atan2)           | Return the four-quadrant arctangent of `y / x`.                      |
| [ceil](#ceil)             | Round up to the nearest integer.                                     |
| [clamp](#clamp)           | Clamp a value to the inclusive range `min..=max`.                    |
| [clamp01](#clamp01)       | Clamp a value to the interval `0.0..=1.0`.                           |
| [cos](#cos)               | Return the cosine of an angle in radians.                            |
| [degrees](#degrees)       | Convert radians to degrees.                                          |
| [exp](#exp)               | Return `e` raised to the value.                                      |
| [floor](#floor)           | Round down to the nearest integer.                                   |
| [hypot](#hypot)           | Return the Euclidean distance from the origin to the point `(a, b)`. |
| [lerp](#lerp)             | Linearly interpolate between two scalars by `t`.                     |
| [log](#log)               | Return the natural logarithm.                                        |
| [log10](#log10)           | Return the base-10 logarithm.                                        |
| [log2](#log2)             | Return the base-2 logarithm.                                         |
| [mapRange](#mapRange)     | Remap a value from one range to another.                             |
| [max](#max)               | Return the larger of two scalars.                                    |
| [min](#min)               | Return the smaller of two scalars.                                   |
| [pow](#pow)               | Raise `a` to the power `b`.                                          |
| [radians](#radians)       | Convert degrees to radians.                                          |
| [round](#round)           | Round to the nearest integer.                                        |
| [roundTo](#roundTo)       | Round a value to the requested number of decimal digits.             |
| [sign](#sign)             | Return the sign of a value (`-1`, `0` or `1`).                       |
| [sin](#sin)               | Return the sine of an angle in radians.                              |
| [smoothstep](#smoothstep) | Evaluate a smooth Hermite interpolation between two edges.           |
| [sqrt](#sqrt)             | Return the square root.                                              |
| [tan](#tan)               | Return the tangent of an angle in radians.                           |
| [trunc](#trunc)           | Truncate toward zero.                                                |

## abs {#abs}

Return the absolute value.

::: code-group

```ts [TypeScript]
const result = await Math.abs(value);
```

```ts [WebAssembly]
const result = Math.abs(options);
```

```csharp [C#]
var result = Math.Abs(value);
```

```java [Java]
var result = Math.abs(value);
```

```python [Python]
result = Math.abs(value)
```

```go [Go]
result, _, err := client.Math.Abs(ctx, options.MathAbsOptions{Value: value})
```

```rust [Rust]
let result = Math::abs(MathAbsOptions::new(value))?;
```

```cpp [C++]
auto result = Math::abs(value);
```

:::

**Parameters** (the fields of `MathAbsOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the absolute value.

## acos {#acos}

Return the arccosine in radians.

::: code-group

```ts [TypeScript]
const result = await Math.acos(value);
```

```ts [WebAssembly]
const result = Math.acos(options);
```

```csharp [C#]
var result = Math.Acos(value);
```

```java [Java]
var result = Math.acos(value);
```

```python [Python]
result = Math.acos(value)
```

```go [Go]
result, _, err := client.Math.Acos(ctx, options.MathAcosOptions{Value: value})
```

```rust [Rust]
let result = Math::acos(MathAcosOptions::new(value))?;
```

```cpp [C++]
auto result = Math::acos(value);
```

:::

**Parameters** (the fields of `MathAcosOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the arccosine in radians.

## asin {#asin}

Return the arcsine in radians.

::: code-group

```ts [TypeScript]
const result = await Math.asin(value);
```

```ts [WebAssembly]
const result = Math.asin(options);
```

```csharp [C#]
var result = Math.Asin(value);
```

```java [Java]
var result = Math.asin(value);
```

```python [Python]
result = Math.asin(value)
```

```go [Go]
result, _, err := client.Math.Asin(ctx, options.MathAsinOptions{Value: value})
```

```rust [Rust]
let result = Math::asin(MathAsinOptions::new(value))?;
```

```cpp [C++]
auto result = Math::asin(value);
```

:::

**Parameters** (the fields of `MathAsinOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the arcsine in radians.

## atan {#atan}

Return the arctangent in radians.

::: code-group

```ts [TypeScript]
const result = await Math.atan(value);
```

```ts [WebAssembly]
const result = Math.atan(options);
```

```csharp [C#]
var result = Math.Atan(value);
```

```java [Java]
var result = Math.atan(value);
```

```python [Python]
result = Math.atan(value)
```

```go [Go]
result, _, err := client.Math.Atan(ctx, options.MathAtanOptions{Value: value})
```

```rust [Rust]
let result = Math::atan(MathAtanOptions::new(value))?;
```

```cpp [C++]
auto result = Math::atan(value);
```

:::

**Parameters** (the fields of `MathAtanOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the arctangent in radians.

## atan2 {#atan2}

Return the four-quadrant arctangent of `y / x`.

::: code-group

```ts [TypeScript]
const result = await Math.atan2(y, x);
```

```ts [WebAssembly]
const result = Math.atan2(options);
```

```csharp [C#]
var result = Math.Atan2(y, x);
```

```java [Java]
var result = Math.atan2(y, x);
```

```python [Python]
result = Math.atan2(y, x)
```

```go [Go]
result, _, err := client.Math.Atan2(ctx, options.MathAtan2Options{X: x, Y: y})
```

```rust [Rust]
let result = Math::atan2(MathAtan2Options::new(x, y))?;
```

```cpp [C++]
auto result = Math::atan2(y, x);
```

:::

**Parameters** (the fields of `MathAtan2Options`)

| Name                                                                  | Type     | Required | Description                     |
| --------------------------------------------------------------------- | -------- | -------- | ------------------------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | The denominator (X coordinate). |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | The numerator (Y coordinate).   |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the four-quadrant arctangent of `y / x`.

## ceil {#ceil}

Round up to the nearest integer.

::: code-group

```ts [TypeScript]
const result = await Math.ceil(value);
```

```ts [WebAssembly]
const result = Math.ceil(options);
```

```csharp [C#]
var result = Math.Ceil(value);
```

```java [Java]
var result = Math.ceil(value);
```

```python [Python]
result = Math.ceil(value)
```

```go [Go]
result, _, err := client.Math.Ceil(ctx, options.MathCeilOptions{Value: value})
```

```rust [Rust]
let result = Math::ceil(MathCeilOptions::new(value))?;
```

```cpp [C++]
auto result = Math::ceil(value);
```

:::

**Parameters** (the fields of `MathCeilOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Round up to the nearest integer.

## clamp {#clamp}

Clamp a value to the inclusive range `min..=max`.

::: code-group

```ts [TypeScript]
const result = await Math.clamp(value, min, max);
```

```ts [WebAssembly]
const result = Math.clamp(options);
```

```csharp [C#]
var result = Math.Clamp(value, min, max);
```

```java [Java]
var result = Math.clamp(value, min, max);
```

```python [Python]
result = Math.clamp(value, min, max)
```

```go [Go]
result, _, err := client.Math.Clamp(ctx, options.MathClampOptions{Max: max, Min: min, Value: value})
```

```rust [Rust]
let result = Math::clamp(MathClampOptions::new(max, min, value))?;
```

```cpp [C++]
auto result = Math::clamp(value, min, max);
```

:::

**Parameters** (the fields of `MathClampOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)     | `number` | yes      | The upper bound.    |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)     | `number` | yes      | The lower bound.    |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The value to clamp. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Clamp a value to the inclusive range `min..=max`.

## clamp01 {#clamp01}

Clamp a value to the interval `0.0..=1.0`.

::: code-group

```ts [TypeScript]
const result = await Math.clamp01(value);
```

```ts [WebAssembly]
const result = Math.clamp01(options);
```

```csharp [C#]
var result = Math.Clamp01(value);
```

```java [Java]
var result = Math.clamp01(value);
```

```python [Python]
result = Math.clamp01(value)
```

```go [Go]
result, _, err := client.Math.Clamp01(ctx, options.MathClamp01Options{Value: value})
```

```rust [Rust]
let result = Math::clamp01(MathClamp01Options::new(value))?;
```

```cpp [C++]
auto result = Math::clamp01(value);
```

:::

**Parameters** (the fields of `MathClamp01Options`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The value to clamp. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Clamp a value to the interval `0.0..=1.0`.

## cos {#cos}

Return the cosine of an angle in radians.

::: code-group

```ts [TypeScript]
const result = await Math.cos(value);
```

```ts [WebAssembly]
const result = Math.cos(options);
```

```csharp [C#]
var result = Math.Cos(value);
```

```java [Java]
var result = Math.cos(value);
```

```python [Python]
result = Math.cos(value)
```

```go [Go]
result, _, err := client.Math.Cos(ctx, options.MathCosOptions{Value: value})
```

```rust [Rust]
let result = Math::cos(MathCosOptions::new(value))?;
```

```cpp [C++]
auto result = Math::cos(value);
```

:::

**Parameters** (the fields of `MathCosOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the cosine of an angle in radians.

## degrees {#degrees}

Convert radians to degrees.

::: code-group

```ts [TypeScript]
const result = await Math.degrees(radians);
```

```ts [WebAssembly]
const result = Math.degrees(options);
```

```csharp [C#]
var result = Math.Degrees(radians);
```

```java [Java]
var result = Math.degrees(radians);
```

```python [Python]
result = Math.degrees(radians)
```

```go [Go]
result, _, err := client.Math.Degrees(ctx, options.MathDegreesOptions{Radians: radians})
```

```rust [Rust]
let result = Math::degrees(MathDegreesOptions::new(radians))?;
```

```cpp [C++]
auto result = Math::degrees(radians);
```

:::

**Parameters** (the fields of `MathDegreesOptions`)

| Name                                                                              | Type     | Required | Description           |
| --------------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `radians` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radians` (C#, Go) | `number` | yes      | The angle in radians. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Convert radians to degrees.

## exp {#exp}

Return `e` raised to the value.

::: code-group

```ts [TypeScript]
const result = await Math.exp(value);
```

```ts [WebAssembly]
const result = Math.exp(options);
```

```csharp [C#]
var result = Math.Exp(value);
```

```java [Java]
var result = Math.exp(value);
```

```python [Python]
result = Math.exp(value)
```

```go [Go]
result, _, err := client.Math.Exp(ctx, options.MathExpOptions{Value: value})
```

```rust [Rust]
let result = Math::exp(MathExpOptions::new(value))?;
```

```cpp [C++]
auto result = Math::exp(value);
```

:::

**Parameters** (the fields of `MathExpOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return `e` raised to the value.

## floor {#floor}

Round down to the nearest integer.

::: code-group

```ts [TypeScript]
const result = await Math.floor(value);
```

```ts [WebAssembly]
const result = Math.floor(options);
```

```csharp [C#]
var result = Math.Floor(value);
```

```java [Java]
var result = Math.floor(value);
```

```python [Python]
result = Math.floor(value)
```

```go [Go]
result, _, err := client.Math.Floor(ctx, options.MathFloorOptions{Value: value})
```

```rust [Rust]
let result = Math::floor(MathFloorOptions::new(value))?;
```

```cpp [C++]
auto result = Math::floor(value);
```

:::

**Parameters** (the fields of `MathFloorOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Round down to the nearest integer.

## hypot {#hypot}

Return the Euclidean distance from the origin to the point `(a, b)`.

::: code-group

```ts [TypeScript]
const result = await Math.hypot(a, b);
```

```ts [WebAssembly]
const result = Math.hypot(options);
```

```csharp [C#]
var result = Math.Hypot(a, b);
```

```java [Java]
var result = Math.hypot(a, b);
```

```python [Python]
result = Math.hypot(a, b)
```

```go [Go]
result, _, err := client.Math.Hypot(ctx, options.MathHypotOptions{A: a, B: b})
```

```rust [Rust]
let result = Math::hypot(MathHypotOptions::new(a, b))?;
```

```cpp [C++]
auto result = Math::hypot(a, b);
```

:::

**Parameters** (the fields of `MathHypotOptions`)

| Name                                                                  | Type     | Required | Description     |
| --------------------------------------------------------------------- | -------- | -------- | --------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The first leg.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The second leg. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the Euclidean distance from the origin to the point `(a, b)`.

## lerp {#lerp}

Linearly interpolate between two scalars by `t`.

::: code-group

```ts [TypeScript]
const result = await Math.lerp(a, b, t);
```

```ts [WebAssembly]
const result = Math.lerp(options);
```

```csharp [C#]
var result = Math.Lerp(a, b, t);
```

```java [Java]
var result = Math.lerp(a, b, t);
```

```python [Python]
result = Math.lerp(a, b, t)
```

```go [Go]
result, _, err := client.Math.Lerp(ctx, options.MathLerpOptions{A: a, B: b, T: t})
```

```rust [Rust]
let result = Math::lerp(MathLerpOptions::new(a, b, t))?;
```

```cpp [C++]
auto result = Math::lerp(a, b, t);
```

:::

**Parameters** (the fields of `MathLerpOptions`)

| Name                                                                  | Type     | Required | Description               |
| --------------------------------------------------------------------- | -------- | -------- | ------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The value at `t = 0`.     |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The value at `t = 1`.     |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number` | yes      | The interpolation factor. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Linearly interpolate between two scalars by `t`.

## log {#log}

Return the natural logarithm.

::: code-group

```ts [TypeScript]
const result = await Math.log(value);
```

```ts [WebAssembly]
const result = Math.log(options);
```

```csharp [C#]
var result = Math.Log(value);
```

```java [Java]
var result = Math.log(value);
```

```python [Python]
result = Math.log(value)
```

```go [Go]
result, _, err := client.Math.Log(ctx, options.MathLogOptions{Value: value})
```

```rust [Rust]
let result = Math::log(MathLogOptions::new(value))?;
```

```cpp [C++]
auto result = Math::log(value);
```

:::

**Parameters** (the fields of `MathLogOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the natural logarithm.

## log10 {#log10}

Return the base-10 logarithm.

::: code-group

```ts [TypeScript]
const result = await Math.log10(value);
```

```ts [WebAssembly]
const result = Math.log10(options);
```

```csharp [C#]
var result = Math.Log10(value);
```

```java [Java]
var result = Math.log10(value);
```

```python [Python]
result = Math.log10(value)
```

```go [Go]
result, _, err := client.Math.Log10(ctx, options.MathLog10Options{Value: value})
```

```rust [Rust]
let result = Math::log10(MathLog10Options::new(value))?;
```

```cpp [C++]
auto result = Math::log10(value);
```

:::

**Parameters** (the fields of `MathLog10Options`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the base-10 logarithm.

## log2 {#log2}

Return the base-2 logarithm.

::: code-group

```ts [TypeScript]
const result = await Math.log2(value);
```

```ts [WebAssembly]
const result = Math.log2(options);
```

```csharp [C#]
var result = Math.Log2(value);
```

```java [Java]
var result = Math.log2(value);
```

```python [Python]
result = Math.log2(value)
```

```go [Go]
result, _, err := client.Math.Log2(ctx, options.MathLog2Options{Value: value})
```

```rust [Rust]
let result = Math::log2(MathLog2Options::new(value))?;
```

```cpp [C++]
auto result = Math::log2(value);
```

:::

**Parameters** (the fields of `MathLog2Options`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the base-2 logarithm.

## mapRange {#mapRange}

Remap a value from one range to another.

::: code-group

```ts [TypeScript]
const result = await Math.mapRange(value, inMin, inMax, outMin, outMax);
```

```ts [WebAssembly]
const result = Math.mapRange(options);
```

```csharp [C#]
var result = Math.MapRange(value, inMin, inMax, outMin, outMax);
```

```java [Java]
var result = Math.mapRange(value, inMin, inMax, outMin, outMax);
```

```python [Python]
result = Math.map_range(value, inMin, inMax, outMin, outMax)
```

```go [Go]
result, _, err := client.Math.MapRange(ctx, options.MathMapRangeOptions{InMax: inMax, InMin: inMin, OutMax: outMax, OutMin: outMin, Value: value})
```

```rust [Rust]
let result = Math::map_range(MathMapRangeOptions::new(in_max, in_min, out_max, out_min, value))?;
```

```cpp [C++]
auto result = Math::map_range(value, in_min, in_max, out_min, out_max);
```

:::

**Parameters** (the fields of `MathMapRangeOptions`)

| Name                                                                                         | Type     | Required | Description                  |
| -------------------------------------------------------------------------------------------- | -------- | -------- | ---------------------------- |
| `inMax` (TypeScript, WebAssembly, Java, Python) · `InMax` (C#, Go) · `in_max` (Rust, C++)    | `number` | yes      | The input range end.         |
| `inMin` (TypeScript, WebAssembly, Java, Python) · `InMin` (C#, Go) · `in_min` (Rust, C++)    | `number` | yes      | The input range start.       |
| `outMax` (TypeScript, WebAssembly, Java, Python) · `OutMax` (C#, Go) · `out_max` (Rust, C++) | `number` | yes      | The output value at `inMax`. |
| `outMin` (TypeScript, WebAssembly, Java, Python) · `OutMin` (C#, Go) · `out_min` (Rust, C++) | `number` | yes      | The output value at `inMin`. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)                | `number` | yes      | The value to remap.          |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Remap a value from one range to another.

## max {#max}

Return the larger of two scalars.

::: code-group

```ts [TypeScript]
const result = await Math.max(a, b);
```

```ts [WebAssembly]
const result = Math.max(options);
```

```csharp [C#]
var result = Math.Max(a, b);
```

```java [Java]
var result = Math.max(a, b);
```

```python [Python]
result = Math.max(a, b)
```

```go [Go]
result, _, err := client.Math.Max(ctx, options.MathMaxOptions{A: a, B: b})
```

```rust [Rust]
let result = Math::max(MathMaxOptions::new(a, b))?;
```

```cpp [C++]
auto result = Math::max(a, b);
```

:::

**Parameters** (the fields of `MathMaxOptions`)

| Name                                                                  | Type     | Required | Description                |
| --------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The first scalar operand.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The second scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the larger of two scalars.

## min {#min}

Return the smaller of two scalars.

::: code-group

```ts [TypeScript]
const result = await Math.min(a, b);
```

```ts [WebAssembly]
const result = Math.min(options);
```

```csharp [C#]
var result = Math.Min(a, b);
```

```java [Java]
var result = Math.min(a, b);
```

```python [Python]
result = Math.min(a, b)
```

```go [Go]
result, _, err := client.Math.Min(ctx, options.MathMinOptions{A: a, B: b})
```

```rust [Rust]
let result = Math::min(MathMinOptions::new(a, b))?;
```

```cpp [C++]
auto result = Math::min(a, b);
```

:::

**Parameters** (the fields of `MathMinOptions`)

| Name                                                                  | Type     | Required | Description                |
| --------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The first scalar operand.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The second scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the smaller of two scalars.

## pow {#pow}

Raise `a` to the power `b`.

::: code-group

```ts [TypeScript]
const result = await Math.pow(a, b);
```

```ts [WebAssembly]
const result = Math.pow(options);
```

```csharp [C#]
var result = Math.Pow(a, b);
```

```java [Java]
var result = Math.pow(a, b);
```

```python [Python]
result = Math.pow(a, b)
```

```go [Go]
result, _, err := client.Math.Pow(ctx, options.MathPowOptions{A: a, B: b})
```

```rust [Rust]
let result = Math::pow(MathPowOptions::new(a, b))?;
```

```cpp [C++]
auto result = Math::pow(a, b);
```

:::

**Parameters** (the fields of `MathPowOptions`)

| Name                                                                  | Type     | Required | Description   |
| --------------------------------------------------------------------- | -------- | -------- | ------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The base.     |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The exponent. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Raise `a` to the power `b`.

## radians {#radians}

Convert degrees to radians.

::: code-group

```ts [TypeScript]
const result = await Math.radians(degrees);
```

```ts [WebAssembly]
const result = Math.radians(options);
```

```csharp [C#]
var result = Math.Radians(degrees);
```

```java [Java]
var result = Math.radians(degrees);
```

```python [Python]
result = Math.radians(degrees)
```

```go [Go]
result, _, err := client.Math.Radians(ctx, options.MathRadiansOptions{Degrees: degrees})
```

```rust [Rust]
let result = Math::radians(MathRadiansOptions::new(degrees))?;
```

```cpp [C++]
auto result = Math::radians(degrees);
```

:::

**Parameters** (the fields of `MathRadiansOptions`)

| Name                                                                              | Type     | Required | Description           |
| --------------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go) | `number` | yes      | The angle in degrees. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Convert degrees to radians.

## round {#round}

Round to the nearest integer.

::: code-group

```ts [TypeScript]
const result = await Math.round(value);
```

```ts [WebAssembly]
const result = Math.round(options);
```

```csharp [C#]
var result = Math.Round(value);
```

```java [Java]
var result = Math.round(value);
```

```python [Python]
result = Math.round(value)
```

```go [Go]
result, _, err := client.Math.Round(ctx, options.MathRoundOptions{Value: value})
```

```rust [Rust]
let result = Math::round(MathRoundOptions::new(value))?;
```

```cpp [C++]
auto result = Math::round(value);
```

:::

**Parameters** (the fields of `MathRoundOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Round to the nearest integer.

## roundTo {#roundTo}

Round a value to the requested number of decimal digits.

::: code-group

```ts [TypeScript]
const result = await Math.roundTo(value, digits);
```

```ts [WebAssembly]
const result = Math.roundTo(options);
```

```csharp [C#]
var result = Math.RoundTo(value, digits);
```

```java [Java]
var result = Math.roundTo(value, digits);
```

```python [Python]
result = Math.round_to(value, digits)
```

```go [Go]
result, _, err := client.Math.RoundTo(ctx, options.MathRoundToOptions{Digits: digits, Value: value})
```

```rust [Rust]
let result = Math::round_to(MathRoundToOptions::new(digits, value))?;
```

```cpp [C++]
auto result = Math::round_to(value, digits);
```

:::

**Parameters** (the fields of `MathRoundToOptions`)

| Name                                                                            | Type      | Required | Description                   |
| ------------------------------------------------------------------------------- | --------- | -------- | ----------------------------- |
| `digits` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Digits` (C#, Go) | `integer` | yes      | The number of decimal places. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | `number`  | yes      | The value to round.           |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Round a value to the requested number of decimal digits.

## sign {#sign}

Return the sign of a value (`-1`, `0` or `1`).

::: code-group

```ts [TypeScript]
const result = await Math.sign(value);
```

```ts [WebAssembly]
const result = Math.sign(options);
```

```csharp [C#]
var result = Math.Sign(value);
```

```java [Java]
var result = Math.sign(value);
```

```python [Python]
result = Math.sign(value)
```

```go [Go]
result, _, err := client.Math.Sign(ctx, options.MathSignOptions{Value: value})
```

```rust [Rust]
let result = Math::sign(MathSignOptions::new(value))?;
```

```cpp [C++]
auto result = Math::sign(value);
```

:::

**Parameters** (the fields of `MathSignOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the sign of a value (`-1`, `0` or `1`).

## sin {#sin}

Return the sine of an angle in radians.

::: code-group

```ts [TypeScript]
const result = await Math.sin(value);
```

```ts [WebAssembly]
const result = Math.sin(options);
```

```csharp [C#]
var result = Math.Sin(value);
```

```java [Java]
var result = Math.sin(value);
```

```python [Python]
result = Math.sin(value)
```

```go [Go]
result, _, err := client.Math.Sin(ctx, options.MathSinOptions{Value: value})
```

```rust [Rust]
let result = Math::sin(MathSinOptions::new(value))?;
```

```cpp [C++]
auto result = Math::sin(value);
```

:::

**Parameters** (the fields of `MathSinOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the sine of an angle in radians.

## smoothstep {#smoothstep}

Evaluate a smooth Hermite interpolation between two edges.

::: code-group

```ts [TypeScript]
const result = await Math.smoothstep(edge0, edge1, x);
```

```ts [WebAssembly]
const result = Math.smoothstep(options);
```

```csharp [C#]
var result = Math.Smoothstep(edge0, edge1, x);
```

```java [Java]
var result = Math.smoothstep(edge0, edge1, x);
```

```python [Python]
result = Math.smoothstep(edge0, edge1, x)
```

```go [Go]
result, _, err := client.Math.Smoothstep(ctx, options.MathSmoothstepOptions{Edge0: edge0, Edge1: edge1, X: x})
```

```rust [Rust]
let result = Math::smoothstep(MathSmoothstepOptions::new(edge0, edge1, x))?;
```

```cpp [C++]
auto result = Math::smoothstep(edge0, edge1, x);
```

:::

**Parameters** (the fields of `MathSmoothstepOptions`)

| Name                                                                          | Type     | Required | Description       |
| ----------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `edge0` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Edge0` (C#, Go) | `number` | yes      | The lower edge.   |
| `edge1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Edge1` (C#, Go) | `number` | yes      | The upper edge.   |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go)         | `number` | yes      | The sample point. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Evaluate a smooth Hermite interpolation between two edges.

## sqrt {#sqrt}

Return the square root.

::: code-group

```ts [TypeScript]
const result = await Math.sqrt(value);
```

```ts [WebAssembly]
const result = Math.sqrt(options);
```

```csharp [C#]
var result = Math.Sqrt(value);
```

```java [Java]
var result = Math.sqrt(value);
```

```python [Python]
result = Math.sqrt(value)
```

```go [Go]
result, _, err := client.Math.Sqrt(ctx, options.MathSqrtOptions{Value: value})
```

```rust [Rust]
let result = Math::sqrt(MathSqrtOptions::new(value))?;
```

```cpp [C++]
auto result = Math::sqrt(value);
```

:::

**Parameters** (the fields of `MathSqrtOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the square root.

## tan {#tan}

Return the tangent of an angle in radians.

::: code-group

```ts [TypeScript]
const result = await Math.tan(value);
```

```ts [WebAssembly]
const result = Math.tan(options);
```

```csharp [C#]
var result = Math.Tan(value);
```

```java [Java]
var result = Math.tan(value);
```

```python [Python]
result = Math.tan(value)
```

```go [Go]
result, _, err := client.Math.Tan(ctx, options.MathTanOptions{Value: value})
```

```rust [Rust]
let result = Math::tan(MathTanOptions::new(value))?;
```

```cpp [C++]
auto result = Math::tan(value);
```

:::

**Parameters** (the fields of `MathTanOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the tangent of an angle in radians.

## trunc {#trunc}

Truncate toward zero.

::: code-group

```ts [TypeScript]
const result = await Math.trunc(value);
```

```ts [WebAssembly]
const result = Math.trunc(options);
```

```csharp [C#]
var result = Math.Trunc(value);
```

```java [Java]
var result = Math.trunc(value);
```

```python [Python]
result = Math.trunc(value)
```

```go [Go]
result, _, err := client.Math.Trunc(ctx, options.MathTruncOptions{Value: value})
```

```rust [Rust]
let result = Math::trunc(MathTruncOptions::new(value))?;
```

```cpp [C++]
auto result = Math::trunc(value);
```

:::

**Parameters** (the fields of `MathTruncOptions`)

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Truncate toward zero.
