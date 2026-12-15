# Curve

The abstract stateless osbClient `Curve` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `arc`

Sample points along a circular arc defined by center, radius and sweep angle.

```ts
static arc(center: Vector2, radius: number, startAngle: number, sweepAngle: number): PointListResult
static arc(center: Vector2, radius: number, startAngle: number, sweepAngle: number, count: number | null): PointListResult
static arc(options: ArcOptions): PointListResult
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
static boolean(clip: Vector2[], operation: BooleanOperation, subject: Vector2[]): ContourListResult
static boolean(options: BooleanOptions): ContourListResult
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
static boundingBox(curve: CurveSpec): Box2
static boundingBox(options: CurveOptions): Box2
```

**Options — `CurveOptions`**

A curve query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |

### `curvature`

Return the signed curvature of the curve at parameter t.

```ts
static curvature(curve: CurveSpec, t: number): number
static curvature(curve: CurveSpec, t: number, byArcLength: boolean | null): number
static curvature(options: CurvePointOptions): number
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
static distanceTo(curve: CurveSpec, point: Vector2): number
static distanceTo(options: CurveDistanceOptions): number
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
static ellipse(center: Vector2, radiusX: number, radiusY: number): PointListResult
static ellipse(center: Vector2, radiusX: number, radiusY: number, count: number | null): PointListResult
static ellipse(options: EllipseOptions): PointListResult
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
static fit(points: Vector2[], tolerance: number): FitResult
static fit(options: FitOptions): FitResult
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
static flatten(curve: CurveSpec): PointListResult
static flatten(options: CurveOptions): PointListResult
```

**Options — `CurveOptions`**

A curve query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |

### `length`

Return the arc length of the curve.

```ts
static length(curve: CurveSpec): number
static length(options: CurveOptions): number
```

**Options — `CurveOptions`**

A curve query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |

### `lineIntersect`

Return the intersection of two line segments, or null when they do not cross.

```ts
static lineIntersect(a1: Vector2, a2: Vector2, b1: Vector2, b2: Vector2): Vector2 | null
static lineIntersect(options: LineIntersectOptions): Vector2 | null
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
static normal(curve: CurveSpec, t: number): Vector2
static normal(curve: CurveSpec, t: number, byArcLength: boolean | null): Vector2
static normal(options: CurvePointOptions): Vector2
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
static offset(curve: CurveSpec, distance: number): PointListResult
static offset(options: CurveOffsetOptions): PointListResult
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
static point(curve: CurveSpec, t: number): Vector2
static point(curve: CurveSpec, t: number, byArcLength: boolean | null): Vector2
static point(options: CurvePointOptions): Vector2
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
static sample(count: number, curve: CurveSpec): PointListResult
static sample(count: number, curve: CurveSpec, byArcLength: boolean | null): PointListResult
static sample(options: CurveSampleOptions): PointListResult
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
static stroke(points: Vector2[], width: number): PointListResult
static stroke(points: Vector2[], width: number, closed: boolean | null): PointListResult
static stroke(options: StrokeOptions): PointListResult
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
static tangent(curve: CurveSpec, t: number): Vector2
static tangent(curve: CurveSpec, t: number, byArcLength: boolean | null): Vector2
static tangent(options: CurvePointOptions): Vector2
```

**Options — `CurvePointOptions`**

A curve query at a parametric or arc-length position.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `curve` | `CurveSpec` | yes | The curve. |
| `t` | `number` | yes | The position in `0.0..=1.0`. |
| `byArcLength` | `boolean | null` | no | Sample by arc length instead of the raw parameter (default `false`). |
