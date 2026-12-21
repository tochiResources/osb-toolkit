---
title: Curve
outline: [2]
---

# Curve

A library class: its methods are called on the class itself.

| Method                          | Summary                                                                       |
| ------------------------------- | ----------------------------------------------------------------------------- |
| [arc](#arc)                     | Sample points along a circular arc defined by center, radius and sweep angle. |
| [boolean](#boolean)             | Combine two closed contours with a boolean polygon operation.                 |
| [boundingBox](#boundingBox)     | Return the axis-aligned bounding box of a curve or polyline.                  |
| [curvature](#curvature)         | Return the signed curvature of the curve at parameter t.                      |
| [distanceTo](#distanceTo)       | Return the shortest distance from a point to the curve.                       |
| [ellipse](#ellipse)             | Sample points around an ellipse defined by center and radii.                  |
| [fit](#fit)                     | Fit cubic Bezier segments to a polyline within a tolerance.                   |
| [flatten](#flatten)             | Flatten a curve into a polyline of points.                                    |
| [length](#length)               | Return the arc length of the curve.                                           |
| [lineIntersect](#lineIntersect) | Return the intersection of two line segments, or null when they do not cross. |
| [normal](#normal)               | Return the unit normal vector at parameter t.                                 |
| [offset](#offset)               | Offset a curve along its normal by a distance.                                |
| [point](#point)                 | Evaluate the curve at t parametrically or by arc length.                      |
| [sample](#sample)               | Sample evenly spaced points along the curve.                                  |
| [simplify](#simplify)           | Simplify a polyline with Douglas-Peucker tolerance.                           |
| [stroke](#stroke)               | Build the closed outline of a stroked polyline with the given width.          |
| [tangent](#tangent)             | Return the unit tangent vector at parameter t.                                |

## arc {#arc}

Sample points along a circular arc defined by center, radius and sweep angle.

::: code-group

```ts [TypeScript]
const result = await Curve.arc(center, radius, startAngle, sweepAngle);
const result = await Curve.arc(center, radius, startAngle, sweepAngle, count);
```

```ts [WebAssembly]
const result = Curve.arc(options);
```

```csharp [C#]
var result = Curve.Arc(center, radius, startAngle, sweepAngle);
var result = Curve.Arc(center, radius, startAngle, sweepAngle, count);
```

```java [Java]
var result = Curve.arc(center, radius, startAngle, sweepAngle);
var result = Curve.arc(center, radius, startAngle, sweepAngle, count);
```

```python [Python]
result = Curve.arc(center, radius, startAngle, sweepAngle)
result = Curve.arc(center, radius, startAngle, sweepAngle, count)
```

```go [Go]
result, _, err := client.Curve.Arc(ctx, options.ArcOptions{Center: center, Radius: radius, StartAngle: startAngle, SweepAngle: sweepAngle})
```

```rust [Rust]
let result = Curve::arc(ArcOptions::new(center, radius, start_angle, sweep_angle))?;
```

```cpp [C++]
auto result = Curve::arc(center, radius, start_angle, sweep_angle);
auto result = Curve::arc(center, radius, start_angle, sweep_angle, count);
```

:::

**Parameters** (the fields of `ArcOptions`)

| Name                                                                                                     | Type                                       | Required | Description                          |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------ |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                          | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The arc centre.                      |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                            | `integer` \| `null`                        |          | The number of points (default `64`). |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                          | `number`                                   | yes      | The radius.                          |
| `startAngle` (TypeScript, WebAssembly, Java, Python) · `StartAngle` (C#, Go) · `start_angle` (Rust, C++) | `number`                                   | yes      | The start angle in degrees.          |
| `sweepAngle` (TypeScript, WebAssembly, Java, Python) · `SweepAngle` (C#, Go) · `sweep_angle` (Rust, C++) | `number`                                   | yes      | The sweep angle in degrees.          |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): Points along a circular arc

## boolean {#boolean}

Combine two closed contours with a boolean polygon operation.

::: code-group

```ts [TypeScript]
const result = await Curve.boolean(subject, clip, operation);
```

```ts [WebAssembly]
const result = Curve.boolean(options);
```

```csharp [C#]
var result = Curve.Boolean(subject, clip, operation);
```

```java [Java]
var result = Curve.boolean(subject, clip, operation);
```

```python [Python]
result = Curve.boolean(subject, clip, operation)
```

```go [Go]
result, _, err := client.Curve.Boolean(ctx, options.BooleanOptions{Clip: clip, Operation: operation, Subject: subject})
```

```rust [Rust]
let result = Curve::boolean(BooleanOptions::new(clip, operation, subject))?;
```

```cpp [C++]
auto result = Curve::boolean(subject, clip, operation);
```

:::

**Parameters** (the fields of `BooleanOptions`)

| Name                                                                                  | Type                                                         | Required | Description             |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------- |
| `clip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clip` (C#, Go)           | [Vector2](/reference/sdk/models/v#Vector2)[]                 | yes      | The clip polygon.       |
| `operation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Operation` (C#, Go) | [BooleanOperation](/reference/sdk/models/b#BooleanOperation) | yes      | The operation to apply. |
| `subject` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Subject` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2)[]                 | yes      | The subject polygon.    |

**Returns** [ContourListResult](/reference/sdk/models/c#ContourListResult): The resulting contours

## boundingBox {#boundingBox}

Return the axis-aligned bounding box of a curve or polyline.

::: code-group

```ts [TypeScript]
const result = await Curve.boundingBox(curve);
```

```ts [WebAssembly]
const result = Curve.boundingBox(options);
```

```csharp [C#]
var result = Curve.BoundingBox(curve);
```

```java [Java]
var result = Curve.boundingBox(curve);
```

```python [Python]
result = Curve.bounding_box(curve)
```

```go [Go]
result, _, err := client.Curve.BoundingBox(ctx, options.CurveOptions{Curve: curve})
```

```rust [Rust]
let result = Curve::bounding_box(CurveOptions::new(curve))?;
```

```cpp [C++]
auto result = Curve::bounding_box(curve);
```

:::

**Parameters** (the fields of `CurveOptions`)

| Name                                                                          | Type                                           | Required | Description |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------- |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go) | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.  |

**Returns** [Box2](/reference/sdk/models/b#Box2): The curve's axis-aligned bounding box

## curvature {#curvature}

Return the signed curvature of the curve at parameter t.

::: code-group

```ts [TypeScript]
const result = await Curve.curvature(curve, t);
const result = await Curve.curvature(curve, t, options);
```

```ts [WebAssembly]
const result = Curve.curvature(options);
```

```csharp [C#]
var result = Curve.Curvature(curve, t);
var result = Curve.Curvature(curve, t, options);
```

```java [Java]
var result = Curve.curvature(curve, t);
var result = Curve.curvature(curve, t, options);
```

```python [Python]
result = Curve.curvature(curve, t)
result = Curve.curvature(curve, t, options)
```

```go [Go]
result, _, err := client.Curve.Curvature(ctx, options.CurvePointOptions{Curve: curve, T: t})
```

```rust [Rust]
let result = Curve::curvature(CurvePointOptions::new(curve, t))?;
```

```cpp [C++]
auto result = Curve::curvature(curve, t);
auto result = Curve::curvature(curve, t, options);
```

:::

**Parameters** (the fields of `CurvePointOptions`)

| Name                                                                                                         | Type                                           | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------ | ---------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `byArcLength` (TypeScript, WebAssembly, Java, Python) · `ByArcLength` (C#, Go) · `by_arc_length` (Rust, C++) | `boolean` \| `null`                            |          | Sample by arc length instead of the raw parameter (default `false`). |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)                                | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                                           |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)                                        | `number`                                       | yes      | The position in `0.0..=1.0`.                                         |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The curvature at `t`

## distanceTo {#distanceTo}

Return the shortest distance from a point to the curve.

::: code-group

```ts [TypeScript]
const result = await Curve.distanceTo(curve, point);
```

```ts [WebAssembly]
const result = Curve.distanceTo(options);
```

```csharp [C#]
var result = Curve.DistanceTo(curve, point);
```

```java [Java]
var result = Curve.distanceTo(curve, point);
```

```python [Python]
result = Curve.distance_to(curve, point)
```

```go [Go]
result, _, err := client.Curve.DistanceTo(ctx, options.CurveDistanceOptions{Curve: curve, Point: point})
```

```rust [Rust]
let result = Curve::distance_to(CurveDistanceOptions::new(curve, point))?;
```

```cpp [C++]
auto result = Curve::distance_to(curve, point);
```

:::

**Parameters** (the fields of `CurveDistanceOptions`)

| Name                                                                          | Type                                           | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ---------------- |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go) | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.       |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)     | yes      | The query point. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The distance from a point to the curve

## ellipse {#ellipse}

Sample points around an ellipse defined by center and radii.

::: code-group

```ts [TypeScript]
const result = await Curve.ellipse(center, radiusX, radiusY);
const result = await Curve.ellipse(center, radiusX, radiusY, count);
```

```ts [WebAssembly]
const result = Curve.ellipse(options);
```

```csharp [C#]
var result = Curve.Ellipse(center, radiusX, radiusY);
var result = Curve.Ellipse(center, radiusX, radiusY, count);
```

```java [Java]
var result = Curve.ellipse(center, radiusX, radiusY);
var result = Curve.ellipse(center, radiusX, radiusY, count);
```

```python [Python]
result = Curve.ellipse(center, radiusX, radiusY)
result = Curve.ellipse(center, radiusX, radiusY, count)
```

```go [Go]
result, _, err := client.Curve.Ellipse(ctx, options.EllipseOptions{Center: center, RadiusX: radiusX, RadiusY: radiusY})
```

```rust [Rust]
let result = Curve::ellipse(EllipseOptions::new(center, radius_x, radius_y))?;
```

```cpp [C++]
auto result = Curve::ellipse(center, radius_x, radius_y);
auto result = Curve::ellipse(center, radius_x, radius_y, count);
```

:::

**Parameters** (the fields of `EllipseOptions`)

| Name                                                                                            | Type                                       | Required | Description                          |
| ----------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------ |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                 | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The ellipse centre.                  |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                   | `integer` \| `null`                        |          | The number of points (default `64`). |
| `radiusX` (TypeScript, WebAssembly, Java, Python) · `RadiusX` (C#, Go) · `radius_x` (Rust, C++) | `number`                                   | yes      | The horizontal radius.               |
| `radiusY` (TypeScript, WebAssembly, Java, Python) · `RadiusY` (C#, Go) · `radius_y` (Rust, C++) | `number`                                   | yes      | The vertical radius.                 |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): Points around an ellipse

## fit {#fit}

Fit cubic Bezier segments to a polyline within a tolerance.

::: code-group

```ts [TypeScript]
const result = await Curve.fit(points, tolerance);
```

```ts [WebAssembly]
const result = Curve.fit(options);
```

```csharp [C#]
var result = Curve.Fit(points, tolerance);
```

```java [Java]
var result = Curve.fit(points, tolerance);
```

```python [Python]
result = Curve.fit(points, tolerance)
```

```go [Go]
result, _, err := client.Curve.Fit(ctx, options.FitOptions{Points: points, Tolerance: tolerance})
```

```rust [Rust]
let result = Curve::fit(FitOptions::new(points, tolerance))?;
```

```cpp [C++]
auto result = Curve::fit(points, tolerance);
```

:::

**Parameters** (the fields of `FitOptions`)

| Name                                                                                  | Type                                         | Required | Description                    |
| ------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------ |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2)[] | yes      | The points to fit.             |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go) | `number`                                     | yes      | The maximum allowed deviation. |

**Returns** [FitResult](/reference/sdk/models/f#FitResult): The fitted cubic Bézier segments

## flatten {#flatten}

Flatten a curve into a polyline of points.

::: code-group

```ts [TypeScript]
const result = await Curve.flatten(curve);
```

```ts [WebAssembly]
const result = Curve.flatten(options);
```

```csharp [C#]
var result = Curve.Flatten(curve);
```

```java [Java]
var result = Curve.flatten(curve);
```

```python [Python]
result = Curve.flatten(curve)
```

```go [Go]
result, _, err := client.Curve.Flatten(ctx, options.CurveOptions{Curve: curve})
```

```rust [Rust]
let result = Curve::flatten(CurveOptions::new(curve))?;
```

```cpp [C++]
auto result = Curve::flatten(curve);
```

:::

**Parameters** (the fields of `CurveOptions`)

| Name                                                                          | Type                                           | Required | Description |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------- |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go) | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.  |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): The flattened polyline

## length {#length}

Return the arc length of the curve.

::: code-group

```ts [TypeScript]
const result = await Curve.length(curve);
```

```ts [WebAssembly]
const result = Curve.length(options);
```

```csharp [C#]
var result = Curve.Length(curve);
```

```java [Java]
var result = Curve.length(curve);
```

```python [Python]
result = Curve.length(curve)
```

```go [Go]
result, _, err := client.Curve.Length(ctx, options.CurveOptions{Curve: curve})
```

```rust [Rust]
let result = Curve::length(CurveOptions::new(curve))?;
```

```cpp [C++]
auto result = Curve::length(curve);
```

:::

**Parameters** (the fields of `CurveOptions`)

| Name                                                                          | Type                                           | Required | Description |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------- |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go) | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.  |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The curve's arc length

## lineIntersect {#lineIntersect}

Return the intersection of two line segments, or null when they do not cross.

::: code-group

```ts [TypeScript]
const result = await Curve.lineIntersect(a1, a2, b1, b2);
```

```ts [WebAssembly]
const result = Curve.lineIntersect(options);
```

```csharp [C#]
var result = Curve.LineIntersect(a1, a2, b1, b2);
```

```java [Java]
var result = Curve.lineIntersect(a1, a2, b1, b2);
```

```python [Python]
result = Curve.line_intersect(a1, a2, b1, b2)
```

```go [Go]
result, _, err := client.Curve.LineIntersect(ctx, options.LineIntersectOptions{A1: a1, A2: a2, B1: b1, B2: b2})
```

```rust [Rust]
let result = Curve::line_intersect(LineIntersectOptions::new(a1, a2, b1, b2))?;
```

```cpp [C++]
auto result = Curve::line_intersect(a1, a2, b1, b2);
```

:::

**Parameters** (the fields of `LineIntersectOptions`)

| Name                                                                    | Type                                       | Required | Description                 |
| ----------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `a1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A1` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first segment's start.  |
| `a2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A2` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first segment's end.    |
| `b1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B1` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second segment's start. |
| `b2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B2` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second segment's end.   |

**Returns** [OptionalPointResult](/reference/sdk/models/o#OptionalPointResult): The intersection point, or null

## normal {#normal}

Return the unit normal vector at parameter t.

::: code-group

```ts [TypeScript]
const result = await Curve.normal(curve, t);
const result = await Curve.normal(curve, t, options);
```

```ts [WebAssembly]
const result = Curve.normal(options);
```

```csharp [C#]
var result = Curve.Normal(curve, t);
var result = Curve.Normal(curve, t, options);
```

```java [Java]
var result = Curve.normal(curve, t);
var result = Curve.normal(curve, t, options);
```

```python [Python]
result = Curve.normal(curve, t)
result = Curve.normal(curve, t, options)
```

```go [Go]
result, _, err := client.Curve.Normal(ctx, options.CurvePointOptions{Curve: curve, T: t})
```

```rust [Rust]
let result = Curve::normal(CurvePointOptions::new(curve, t))?;
```

```cpp [C++]
auto result = Curve::normal(curve, t);
auto result = Curve::normal(curve, t, options);
```

:::

**Parameters** (the fields of `CurvePointOptions`)

| Name                                                                                                         | Type                                           | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------ | ---------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `byArcLength` (TypeScript, WebAssembly, Java, Python) · `ByArcLength` (C#, Go) · `by_arc_length` (Rust, C++) | `boolean` \| `null`                            |          | Sample by arc length instead of the raw parameter (default `false`). |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)                                | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                                           |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)                                        | `number`                                       | yes      | The position in `0.0..=1.0`.                                         |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The unit normal at `t`

## offset {#offset}

Offset a curve along its normal by a distance.

::: code-group

```ts [TypeScript]
const result = await Curve.offset(curve, distance);
```

```ts [WebAssembly]
const result = Curve.offset(options);
```

```csharp [C#]
var result = Curve.Offset(curve, distance);
```

```java [Java]
var result = Curve.offset(curve, distance);
```

```python [Python]
result = Curve.offset(curve, distance)
```

```go [Go]
result, _, err := client.Curve.Offset(ctx, options.CurveOffsetOptions{Curve: curve, Distance: distance})
```

```rust [Rust]
let result = Curve::offset(CurveOffsetOptions::new(curve, distance))?;
```

```cpp [C++]
auto result = Curve::offset(curve, distance);
```

:::

**Parameters** (the fields of `CurveOffsetOptions`)

| Name                                                                                | Type                                           | Required | Description                                       |
| ----------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------- |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)       | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                        |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                       | yes      | The signed offset along the curve's local normal. |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): The polyline offset along the curve's normal

## point {#point}

Evaluate the curve at t parametrically or by arc length.

::: code-group

```ts [TypeScript]
const result = await Curve.point(curve, t);
const result = await Curve.point(curve, t, options);
```

```ts [WebAssembly]
const result = Curve.point(options);
```

```csharp [C#]
var result = Curve.Point(curve, t);
var result = Curve.Point(curve, t, options);
```

```java [Java]
var result = Curve.point(curve, t);
var result = Curve.point(curve, t, options);
```

```python [Python]
result = Curve.point(curve, t)
result = Curve.point(curve, t, options)
```

```go [Go]
result, _, err := client.Curve.Point(ctx, options.CurvePointOptions{Curve: curve, T: t})
```

```rust [Rust]
let result = Curve::point(CurvePointOptions::new(curve, t))?;
```

```cpp [C++]
auto result = Curve::point(curve, t);
auto result = Curve::point(curve, t, options);
```

:::

**Parameters** (the fields of `CurvePointOptions`)

| Name                                                                                                         | Type                                           | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------ | ---------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `byArcLength` (TypeScript, WebAssembly, Java, Python) · `ByArcLength` (C#, Go) · `by_arc_length` (Rust, C++) | `boolean` \| `null`                            |          | Sample by arc length instead of the raw parameter (default `false`). |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)                                | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                                           |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)                                        | `number`                                       | yes      | The position in `0.0..=1.0`.                                         |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The point at `t`, parametrically or by arc length

## sample {#sample}

Sample evenly spaced points along the curve.

::: code-group

```ts [TypeScript]
const result = await Curve.sample(curve, count);
const result = await Curve.sample(curve, count, options);
```

```ts [WebAssembly]
const result = Curve.sample(options);
```

```csharp [C#]
var result = Curve.Sample(curve, count);
var result = Curve.Sample(curve, count, options);
```

```java [Java]
var result = Curve.sample(curve, count);
var result = Curve.sample(curve, count, options);
```

```python [Python]
result = Curve.sample(curve, count)
result = Curve.sample(curve, count, options)
```

```go [Go]
result, _, err := client.Curve.Sample(ctx, options.CurveSampleOptions{Count: count, Curve: curve})
```

```rust [Rust]
let result = Curve::sample(CurveSampleOptions::new(count, curve))?;
```

```cpp [C++]
auto result = Curve::sample(curve, count);
auto result = Curve::sample(curve, count, options);
```

:::

**Parameters** (the fields of `CurveSampleOptions`)

| Name                                                                                                         | Type                                           | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------ | ---------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `byArcLength` (TypeScript, WebAssembly, Java, Python) · `ByArcLength` (C#, Go) · `by_arc_length` (Rust, C++) | `boolean` \| `null`                            |          | Sample by arc length instead of the raw parameter (default `false`). |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                                | `integer`                                      | yes      | The number of points to sample.                                      |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)                                | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                                           |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): `count` points along the curve

## simplify {#simplify}

Simplify a polyline with Douglas-Peucker tolerance.

::: code-group

```ts [TypeScript]
const result = await Curve.simplify(points, tolerance);
```

```ts [WebAssembly]
const result = Curve.simplify(options);
```

```csharp [C#]
var result = Curve.Simplify(points, tolerance);
```

```java [Java]
var result = Curve.simplify(points, tolerance);
```

```python [Python]
result = Curve.simplify(points, tolerance)
```

```go [Go]
result, _, err := client.Curve.Simplify(ctx, options.SimplifyOptions{Points: points, Tolerance: tolerance})
```

```rust [Rust]
let result = Curve::simplify(SimplifyOptions::new(points, tolerance))?;
```

```cpp [C++]
auto result = Curve::simplify(points, tolerance);
```

:::

**Parameters** (the fields of `SimplifyOptions`)

| Name                                                                                  | Type                                         | Required | Description                     |
| ------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------- |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2)[] | yes      | The polyline to simplify.       |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go) | `number`                                     | yes      | The maximum deviation to allow. |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): The simplified polyline

## stroke {#stroke}

Build the closed outline of a stroked polyline with the given width.

::: code-group

```ts [TypeScript]
const result = await Curve.stroke(points, width);
const result = await Curve.stroke(points, width, options);
```

```ts [WebAssembly]
const result = Curve.stroke(options);
```

```csharp [C#]
var result = Curve.Stroke(points, width);
var result = Curve.Stroke(points, width, options);
```

```java [Java]
var result = Curve.stroke(points, width);
var result = Curve.stroke(points, width, options);
```

```python [Python]
result = Curve.stroke(points, width)
result = Curve.stroke(points, width, options)
```

```go [Go]
result, _, err := client.Curve.Stroke(ctx, options.StrokeOptions{Points: points, Width: width})
```

```rust [Rust]
let result = Curve::stroke(StrokeOptions::new(points, width))?;
```

```cpp [C++]
auto result = Curve::stroke(points, width);
auto result = Curve::stroke(points, width, options);
```

:::

**Parameters** (the fields of `StrokeOptions`)

| Name                                                                            | Type                                         | Required | Description                                         |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------------------------------- |
| `closed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Closed` (C#, Go) | `boolean` \| `null`                          |          | Whether the centreline is closed (default `false`). |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)[] | yes      | The centreline points.                              |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                     | yes      | The total stroke width.                             |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): The closed stroke outline

## tangent {#tangent}

Return the unit tangent vector at parameter t.

::: code-group

```ts [TypeScript]
const result = await Curve.tangent(curve, t);
const result = await Curve.tangent(curve, t, options);
```

```ts [WebAssembly]
const result = Curve.tangent(options);
```

```csharp [C#]
var result = Curve.Tangent(curve, t);
var result = Curve.Tangent(curve, t, options);
```

```java [Java]
var result = Curve.tangent(curve, t);
var result = Curve.tangent(curve, t, options);
```

```python [Python]
result = Curve.tangent(curve, t)
result = Curve.tangent(curve, t, options)
```

```go [Go]
result, _, err := client.Curve.Tangent(ctx, options.CurvePointOptions{Curve: curve, T: t})
```

```rust [Rust]
let result = Curve::tangent(CurvePointOptions::new(curve, t))?;
```

```cpp [C++]
auto result = Curve::tangent(curve, t);
auto result = Curve::tangent(curve, t, options);
```

:::

**Parameters** (the fields of `CurvePointOptions`)

| Name                                                                                                         | Type                                           | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------ | ---------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `byArcLength` (TypeScript, WebAssembly, Java, Python) · `ByArcLength` (C#, Go) · `by_arc_length` (Rust, C++) | `boolean` \| `null`                            |          | Sample by arc length instead of the raw parameter (default `false`). |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)                                | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                                           |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)                                        | `number`                                       | yes      | The position in `0.0..=1.0`.                                         |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): The unit tangent at `t`
