# Curve

The osbClient `Curve` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `arc`

Sample points along a circular arc defined by center, radius and sweep angle.

```ts
arc(center: Vector2, radius: number, startAngle: number, sweepAngle: number): PointListResult
arc(center: Vector2, radius: number, startAngle: number, sweepAngle: number, count: number | null): PointListResult
arc(options: ArcOptions): PointListResult
```

**Options — `ArcOptions`**

A circular-arc sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `center` | `Vector2` | yes | The arc centre. |
| `radius` | `number` | yes | The radius. |
| `startAngle` | `number` | yes | The start angle in degrees. |
| `sweepAngle` | `number` | yes | The sweep angle in degrees. |
| `count` | `number | null` | no | The number of points (default `64`). |

### `boolean`

Combine two closed contours with a boolean polygon operation.

```ts
boolean(clip: Vector2[], operation: BooleanOperation, subject: Vector2[]): ContourListResult
boolean(options: BooleanOptions): ContourListResult
```

**Options — `BooleanOptions`**

A polygon boolean request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `clip` | `Vector2[]` | yes | The clip polygon. |
| `operation` | `BooleanOperation` | yes | The operation to apply. |
| `subject` | `Vector2[]` | yes | The subject polygon. |

### `boundingBox`

Return the axis-aligned bounding box of a curve or polyline.

```ts
boundingBox(curve: CurveSpec): Box2
boundingBox(options: CurveOptions): Box2
```

**Options — `CurveOptions`**

A curve query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |

### `curvature`

Return the signed curvature of the curve at parameter t.

```ts
curvature(curve: CurveSpec, t: number): number
curvature(curve: CurveSpec, t: number, byArcLength: boolean | null): number
curvature(options: CurvePointOptions): number
```

**Options — `CurvePointOptions`**

A curve query at a parametric or arc-length position.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |
| `t` | `number` | yes | The position in `0.0..=1.0`. |
| `byArcLength` | `boolean | null` | no | Sample by arc length instead of the raw parameter (default `false`). |

### `distanceTo`

Return the shortest distance from a point to the curve.

```ts
distanceTo(curve: CurveSpec, point: Vector2): number
distanceTo(options: CurveDistanceOptions): number
```

**Options — `CurveDistanceOptions`**

A curve hit-test request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |
| `point` | `Vector2` | yes | The query point. |

### `ellipse`

Sample points around an ellipse defined by center and radii.

```ts
ellipse(center: Vector2, radiusX: number, radiusY: number): PointListResult
ellipse(center: Vector2, radiusX: number, radiusY: number, count: number | null): PointListResult
ellipse(options: EllipseOptions): PointListResult
```

**Options — `EllipseOptions`**

An ellipse sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `center` | `Vector2` | yes | The ellipse centre. |
| `radiusX` | `number` | yes | The horizontal radius. |
| `radiusY` | `number` | yes | The vertical radius. |
| `count` | `number | null` | no | The number of points (default `64`). |

### `fit`

Fit cubic Bezier segments to a polyline within a tolerance.

```ts
fit(points: Vector2[], tolerance: number): FitResult
fit(options: FitOptions): FitResult
```

**Options — `FitOptions`**

A curve-fitting request: approximate a polyline with cubic Béziers.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `points` | `Vector2[]` | yes | The points to fit. |
| `tolerance` | `number` | yes | The maximum allowed deviation. |

### `flatten`

Flatten a curve into a polyline of points.

```ts
flatten(curve: CurveSpec): PointListResult
flatten(options: CurveOptions): PointListResult
```

**Options — `CurveOptions`**

A curve query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |

### `length`

Return the arc length of the curve.

```ts
length(curve: CurveSpec): number
length(options: CurveOptions): number
```

**Options — `CurveOptions`**

A curve query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |

### `lineIntersect`

Return the intersection of two line segments, or null when they do not cross.

```ts
lineIntersect(a1: Vector2, a2: Vector2, b1: Vector2, b2: Vector2): Vector2 | null
lineIntersect(options: LineIntersectOptions): Vector2 | null
```

**Options — `LineIntersectOptions`**

A line-segment intersection request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a1` | `Vector2` | yes | The first segment's start. |
| `a2` | `Vector2` | yes | The first segment's end. |
| `b1` | `Vector2` | yes | The second segment's start. |
| `b2` | `Vector2` | yes | The second segment's end. |

### `normal`

Return the unit normal vector at parameter t.

```ts
normal(curve: CurveSpec, t: number): Vector2
normal(curve: CurveSpec, t: number, byArcLength: boolean | null): Vector2
normal(options: CurvePointOptions): Vector2
```

**Options — `CurvePointOptions`**

A curve query at a parametric or arc-length position.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |
| `t` | `number` | yes | The position in `0.0..=1.0`. |
| `byArcLength` | `boolean | null` | no | Sample by arc length instead of the raw parameter (default `false`). |

### `offset`

Offset a curve along its normal by a distance.

```ts
offset(curve: CurveSpec, distance: number): PointListResult
offset(options: CurveOffsetOptions): PointListResult
```

**Options — `CurveOffsetOptions`**

A curve offset request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |
| `distance` | `number` | yes | The signed offset along the curve's local normal. |

### `point`

Evaluate the curve at t parametrically or by arc length.

```ts
point(curve: CurveSpec, t: number): Vector2
point(curve: CurveSpec, t: number, byArcLength: boolean | null): Vector2
point(options: CurvePointOptions): Vector2
```

**Options — `CurvePointOptions`**

A curve query at a parametric or arc-length position.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |
| `t` | `number` | yes | The position in `0.0..=1.0`. |
| `byArcLength` | `boolean | null` | no | Sample by arc length instead of the raw parameter (default `false`). |

### `sample`

Sample evenly spaced points along the curve.

```ts
sample(count: number, curve: CurveSpec): PointListResult
sample(count: number, curve: CurveSpec, byArcLength: boolean | null): PointListResult
sample(options: CurveSampleOptions): PointListResult
```

**Options — `CurveSampleOptions`**

A curve sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `count` | `number` | yes | The number of points to sample. |
| `curve` | `CurveSpec` | yes | The curve. |
| `byArcLength` | `boolean | null` | no | Sample by arc length instead of the raw parameter (default `false`). |

### `stroke`

Build the closed outline of a stroked polyline with the given width.

```ts
stroke(points: Vector2[], width: number): PointListResult
stroke(points: Vector2[], width: number, closed: boolean | null): PointListResult
stroke(options: StrokeOptions): PointListResult
```

**Options — `StrokeOptions`**

A polyline stroking request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `points` | `Vector2[]` | yes | The centreline points. |
| `width` | `number` | yes | The total stroke width. |
| `closed` | `boolean | null` | no | Whether the centreline is closed (default `false`). |

### `tangent`

Return the unit tangent vector at parameter t.

```ts
tangent(curve: CurveSpec, t: number): Vector2
tangent(curve: CurveSpec, t: number, byArcLength: boolean | null): Vector2
tangent(options: CurvePointOptions): Vector2
```

**Options — `CurvePointOptions`**

A curve query at a parametric or arc-length position.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |
| `t` | `number` | yes | The position in `0.0..=1.0`. |
| `byArcLength` | `boolean | null` | no | Sample by arc length instead of the raw parameter (default `false`). |
