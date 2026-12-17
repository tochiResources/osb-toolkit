# Math

The abstract stateless osbClient `Math` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Constants

| Constant | Type | Value | Description |
| --- | --- | --- | --- |
| `DEGREES_TO_RADIANS` | `number` | `0.017453292519943295` | The multiplier converting degrees to radians (PI / 180). |
| `E` | `number` | `2.718281828459045` | Euler's number, the base of the natural logarithm. |
| `PI` | `number` | `3.141592653589793` | The ratio of a circle's circumference to its diameter. |
| `PI_OVER_2` | `number` | `1.5707963267948966` | A right angle in radians (PI / 2). |
| `RADIANS_TO_DEGREES` | `number` | `57.29577951308232` | The multiplier converting radians to degrees (180 / PI). |
| `TWO_PI` | `number` | `6.283185307179586` | A full turn in radians (2 * PI). |

## Methods

### `abs`

Return the absolute value.

```ts
static abs(value: number): number
static abs(options: MathAbsOptions): number
```

**Options — `MathAbsOptions`**

Return the absolute value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `acos`

Return the arccosine in radians.

```ts
static acos(value: number): number
static acos(options: MathAcosOptions): number
```

**Options — `MathAcosOptions`**

Return the arccosine in radians.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `asin`

Return the arcsine in radians.

```ts
static asin(value: number): number
static asin(options: MathAsinOptions): number
```

**Options — `MathAsinOptions`**

Return the arcsine in radians.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `atan`

Return the arctangent in radians.

```ts
static atan(value: number): number
static atan(options: MathAtanOptions): number
```

**Options — `MathAtanOptions`**

Return the arctangent in radians.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `atan2`

Return the four-quadrant arctangent of `y / x`.

```ts
static atan2(y: number, x: number): number
static atan2(options: MathAtan2Options): number
```

**Options — `MathAtan2Options`**

Return the four-quadrant arctangent of `y / x`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `y` | `number` | yes | The numerator (Y coordinate). |
| `x` | `number` | yes | The denominator (X coordinate). |

### `boxCenter`

Return the center point of a 2D bounding box.

```ts
static boxCenter(value: Box2): Vector2
static boxCenter(options: MathBoxCenterOptions): Vector2
```

**Options — `MathBoxCenterOptions`**

Return the center point of a 2D bounding box.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Box2` | yes | The input box. |

### `boxContains`

Return whether a point lies inside or on a 2D bounding box.

```ts
static boxContains(point: Vector2, value: Box2): boolean
static boxContains(options: MathBoxContainsOptions): boolean
```

**Options — `MathBoxContainsOptions`**

Return whether a point lies inside or on a 2D bounding box.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `point` | `Vector2` | yes | The point to test. |
| `value` | `Box2` | yes | The input box. |

### `boxFromCenterSize`

Build a 2D bounding box from its center and size.

```ts
static boxFromCenterSize(center: Vector2, size: Vector2): Box2
static boxFromCenterSize(options: MathBoxFromCenterSizeOptions): Box2
```

**Options — `MathBoxFromCenterSizeOptions`**

Build a 2D bounding box from its center and size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `center` | `Vector2` | yes | The box center. |
| `size` | `Vector2` | yes | The box width and height. |

### `boxSize`

Return the width and height of a 2D bounding box as a vector.

```ts
static boxSize(value: Box2): Vector2
static boxSize(options: MathBoxSizeOptions): Vector2
```

**Options — `MathBoxSizeOptions`**

Return the width and height of a 2D bounding box as a vector.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Box2` | yes | The input box. |

### `ceil`

Round up to the nearest integer.

```ts
static ceil(value: number): number
static ceil(options: MathCeilOptions): number
```

**Options — `MathCeilOptions`**

Round up to the nearest integer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `clamp`

Clamp a value to the inclusive range `min..=max`.

```ts
static clamp(value: number, min: number, max: number): number
static clamp(options: MathClampOptions): number
```

**Options — `MathClampOptions`**

Clamp a value to the inclusive range `min..=max`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The value to clamp. |
| `min` | `number` | yes | The lower bound. |
| `max` | `number` | yes | The upper bound. |

### `clamp01`

Clamp a value to the interval `0.0..=1.0`.

```ts
static clamp01(value: number): number
static clamp01(options: MathClamp01Options): number
```

**Options — `MathClamp01Options`**

Clamp a value to the interval `0.0..=1.0`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The value to clamp. |

### `colorFromHsb`

Build a color from hue/saturation/brightness/alpha components.

```ts
static colorFromHsb(hue: number, saturation: number, brightness: number, alpha: number): Color4
static colorFromHsb(options: MathColorFromHsbOptions): Color4
```

**Options — `MathColorFromHsbOptions`**

Build a color from hue/saturation/brightness/alpha components.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `hue` | `number` | yes | The hue in turns. |
| `saturation` | `number` | yes | The saturation. |
| `brightness` | `number` | yes | The brightness. |
| `alpha` | `number` | yes | The alpha. |

### `colorFromHsl`

Build a color from an HSL vector `[h, s, l, a]`.

```ts
static colorFromHsl(hsl: Vector4): Color4
static colorFromHsl(options: MathColorFromHslOptions): Color4
```

**Options — `MathColorFromHslOptions`**

Build a color from an HSL vector `[h, s, l, a]`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `hsl` | `Vector4` | yes | The hue/saturation/lightness/alpha vector. |

### `colorLerp`

Linearly interpolate between two colors.

```ts
static colorLerp(a: Color4, b: Color4, t: number): Color4
static colorLerp(options: MathColorLerpOptions): Color4
```

**Options — `MathColorLerpOptions`**

Linearly interpolate between two colors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Color4` | yes | The color at `t = 0`. |
| `b` | `Color4` | yes | The color at `t = 1`. |
| `t` | `number` | yes | The interpolation factor. |

### `colorMultiplyRgb`

Multiply a color RGB channels by a factor, preserving alpha.

```ts
static colorMultiplyRgb(color: Color4, factor: number): Color4
static colorMultiplyRgb(options: MathColorMultiplyRgbOptions): Color4
```

**Options — `MathColorMultiplyRgbOptions`**

Multiply a color RGB channels by a factor, preserving alpha.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |
| `factor` | `number` | yes | The RGB multiplier. |

### `colorNamed`

Return a named color from the OpenTK palette.

```ts
static colorNamed(name: ColorName): Color4
static colorNamed(options: MathColorNamedOptions): Color4
```

**Options — `MathColorNamedOptions`**

Return a named color from the OpenTK palette.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `ColorName` | yes | The palette color name. |

### `colorToHsl`

Convert a color to its HSL vector `[h, s, l, a]`.

```ts
static colorToHsl(color: Color4): Vector4
static colorToHsl(options: MathColorToHslOptions): Vector4
```

**Options — `MathColorToHslOptions`**

Convert a color to its HSL vector `[h, s, l, a]`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |

### `colorToRgba8`

Convert a color to 8-bit RGBA channels.

```ts
static colorToRgba8(color: Color4): RgbaColor
static colorToRgba8(options: MathColorToRgba8Options): RgbaColor
```

**Options — `MathColorToRgba8Options`**

Convert a color to 8-bit RGBA channels.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4` | yes | The input color. |

### `cos`

Return the cosine of an angle in radians.

```ts
static cos(value: number): number
static cos(options: MathCosOptions): number
```

**Options — `MathCosOptions`**

Return the cosine of an angle in radians.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `degrees`

Convert radians to degrees.

```ts
static degrees(radians: number): number
static degrees(options: MathDegreesOptions): number
```

**Options — `MathDegreesOptions`**

Convert radians to degrees.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `radians` | `number` | yes | The angle in radians. |

### `exp`

Return `e` raised to the value.

```ts
static exp(value: number): number
static exp(options: MathExpOptions): number
```

**Options — `MathExpOptions`**

Return `e` raised to the value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `floor`

Round down to the nearest integer.

```ts
static floor(value: number): number
static floor(options: MathFloorOptions): number
```

**Options — `MathFloorOptions`**

Round down to the nearest integer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `hypot`

Return the Euclidean distance from the origin to the point `(a, b)`.

```ts
static hypot(a: number, b: number): number
static hypot(options: MathHypotOptions): number
```

**Options — `MathHypotOptions`**

Return the Euclidean distance from the origin to the point `(a, b)`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `number` | yes | The first leg. |
| `b` | `number` | yes | The second leg. |

### `lerp`

Linearly interpolate between two scalars by `t`.

```ts
static lerp(a: number, b: number, t: number): number
static lerp(options: MathLerpOptions): number
```

**Options — `MathLerpOptions`**

Linearly interpolate between two scalars by `t`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `number` | yes | The value at `t = 0`. |
| `b` | `number` | yes | The value at `t = 1`. |
| `t` | `number` | yes | The interpolation factor. |

### `log`

Return the natural logarithm.

```ts
static log(value: number): number
static log(options: MathLogOptions): number
```

**Options — `MathLogOptions`**

Return the natural logarithm.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `log10`

Return the base-10 logarithm.

```ts
static log10(value: number): number
static log10(options: MathLog10Options): number
```

**Options — `MathLog10Options`**

Return the base-10 logarithm.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `log2`

Return the base-2 logarithm.

```ts
static log2(value: number): number
static log2(options: MathLog2Options): number
```

**Options — `MathLog2Options`**

Return the base-2 logarithm.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `mapRange`

Remap a value from one range to another.

```ts
static mapRange(value: number, inMin: number, inMax: number, outMin: number, outMax: number): number
static mapRange(options: MathMapRangeOptions): number
```

**Options — `MathMapRangeOptions`**

Remap a value from one range to another.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The value to remap. |
| `inMin` | `number` | yes | The input range start. |
| `inMax` | `number` | yes | The input range end. |
| `outMin` | `number` | yes | The output value at `inMin`. |
| `outMax` | `number` | yes | The output value at `inMax`. |

### `matrixDeterminant`

Compute the determinant of a 4x4 matrix.

```ts
static matrixDeterminant(value: Matrix4): number
static matrixDeterminant(options: MathMatrixDeterminantOptions): number
```

**Options — `MathMatrixDeterminantOptions`**

Compute the determinant of a 4x4 matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Matrix4` | yes | The input matrix. |

### `matrixFromEuler`

Build a rotation matrix from intrinsic XYZ Euler angles (radians).

```ts
static matrixFromEuler(x: number, y: number, z: number): Matrix4
static matrixFromEuler(options: MathMatrixFromEulerOptions): Matrix4
```

**Options — `MathMatrixFromEulerOptions`**

Build a rotation matrix from intrinsic XYZ Euler angles (radians).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `x` | `number` | yes | The X rotation in radians. |
| `y` | `number` | yes | The Y rotation in radians. |
| `z` | `number` | yes | The Z rotation in radians. |

### `matrixFromQuaternion`

Convert a quaternion to a rotation matrix.

```ts
static matrixFromQuaternion(quaternion: Quaternion): Matrix4
static matrixFromQuaternion(options: MathMatrixFromQuaternionOptions): Matrix4
```

**Options — `MathMatrixFromQuaternionOptions`**

Convert a quaternion to a rotation matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `quaternion` | `Quaternion` | yes | The quaternion to convert. |

### `matrixIdentity`

Return the 4x4 identity matrix.

```ts
static matrixIdentity(): Matrix4
```

### `matrixLookAt`

Build a right-handed look-at view matrix.

```ts
static matrixLookAt(eye: Vector3, target: Vector3, up: Vector3): Matrix4
static matrixLookAt(options: MathMatrixLookAtOptions): Matrix4
```

**Options — `MathMatrixLookAtOptions`**

Build a right-handed look-at view matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `eye` | `Vector3` | yes | The eye position. |
| `target` | `Vector3` | yes | The look-at target. |
| `up` | `Vector3` | yes | The up vector. |

### `matrixMultiply`

Multiply two 4x4 matrices.

```ts
static matrixMultiply(a: Matrix4, b: Matrix4): Matrix4
static matrixMultiply(options: MathMatrixMultiplyOptions): Matrix4
```

**Options — `MathMatrixMultiplyOptions`**

Multiply two 4x4 matrices.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Matrix4` | yes | The left matrix. |
| `b` | `Matrix4` | yes | The right matrix. |

### `matrixOrthographic`

Build a right-handed orthographic projection matrix.

```ts
static matrixOrthographic(left: number, right: number, bottom: number, top: number, near: number, far: number): Matrix4
static matrixOrthographic(options: MathMatrixOrthographicOptions): Matrix4
```

**Options — `MathMatrixOrthographicOptions`**

Build a right-handed orthographic projection matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `left` | `number` | yes | The left clip plane. |
| `right` | `number` | yes | The right clip plane. |
| `bottom` | `number` | yes | The bottom clip plane. |
| `top` | `number` | yes | The top clip plane. |
| `near` | `number` | yes | The near clip distance. |
| `far` | `number` | yes | The far clip distance. |

### `matrixPerspective`

Build a right-handed perspective projection matrix.

```ts
static matrixPerspective(fovY: number, aspect: number, near: number, far: number): Matrix4
static matrixPerspective(options: MathMatrixPerspectiveOptions): Matrix4
```

**Options — `MathMatrixPerspectiveOptions`**

Build a right-handed perspective projection matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `fovY` | `number` | yes | The vertical field of view in radians. |
| `aspect` | `number` | yes | The aspect ratio (width / height). |
| `near` | `number` | yes | The near clip distance. |
| `far` | `number` | yes | The far clip distance. |

### `matrixRotationX`

Build a rotation matrix around the X axis (radians).

```ts
static matrixRotationX(angle: number): Matrix4
static matrixRotationX(options: MathMatrixRotationXOptions): Matrix4
```

**Options — `MathMatrixRotationXOptions`**

Build a rotation matrix around the X axis (radians).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `angle` | `number` | yes | The rotation angle in radians. |

### `matrixRotationY`

Build a rotation matrix around the Y axis (radians).

```ts
static matrixRotationY(angle: number): Matrix4
static matrixRotationY(options: MathMatrixRotationYOptions): Matrix4
```

**Options — `MathMatrixRotationYOptions`**

Build a rotation matrix around the Y axis (radians).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `angle` | `number` | yes | The rotation angle in radians. |

### `matrixRotationZ`

Build a rotation matrix around the Z axis (radians).

```ts
static matrixRotationZ(angle: number): Matrix4
static matrixRotationZ(options: MathMatrixRotationZOptions): Matrix4
```

**Options — `MathMatrixRotationZOptions`**

Build a rotation matrix around the Z axis (radians).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `angle` | `number` | yes | The rotation angle in radians. |

### `matrixScale`

Build a scale matrix.

```ts
static matrixScale(scale: Vector3): Matrix4
static matrixScale(options: MathMatrixScaleOptions): Matrix4
```

**Options — `MathMatrixScaleOptions`**

Build a scale matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scale` | `Vector3` | yes | The per-axis scale. |

### `matrixTransformPoint`

Project a 3D point through a 4x4 matrix.

```ts
static matrixTransformPoint(matrix: Matrix4, point: Vector3): Vector3
static matrixTransformPoint(options: MathMatrixTransformPointOptions): Vector3
```

**Options — `MathMatrixTransformPointOptions`**

Project a 3D point through a 4x4 matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `matrix` | `Matrix4` | yes | The transform matrix. |
| `point` | `Vector3` | yes | The point to transform. |

### `matrixTransformVector`

Transform a 4D vector by a 4x4 matrix.

```ts
static matrixTransformVector(matrix: Matrix4, vector: Vector4): Vector4
static matrixTransformVector(options: MathMatrixTransformVectorOptions): Vector4
```

**Options — `MathMatrixTransformVectorOptions`**

Transform a 4D vector by a 4x4 matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `matrix` | `Matrix4` | yes | The transform matrix. |
| `vector` | `Vector4` | yes | The vector to transform. |

### `matrixTranslation`

Build a translation matrix.

```ts
static matrixTranslation(translation: Vector3): Matrix4
static matrixTranslation(options: MathMatrixTranslationOptions): Matrix4
```

**Options — `MathMatrixTranslationOptions`**

Build a translation matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `translation` | `Vector3` | yes | The translation vector. |

### `matrixTranspose`

Transpose a 4x4 matrix.

```ts
static matrixTranspose(value: Matrix4): Matrix4
static matrixTranspose(options: MathMatrixTransposeOptions): Matrix4
```

**Options — `MathMatrixTransposeOptions`**

Transpose a 4x4 matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Matrix4` | yes | The matrix to transpose. |

### `max`

Return the larger of two scalars.

```ts
static max(a: number, b: number): number
static max(options: MathMaxOptions): number
```

**Options — `MathMaxOptions`**

Return the larger of two scalars.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `number` | yes | The first scalar operand. |
| `b` | `number` | yes | The second scalar operand. |

### `min`

Return the smaller of two scalars.

```ts
static min(a: number, b: number): number
static min(options: MathMinOptions): number
```

**Options — `MathMinOptions`**

Return the smaller of two scalars.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `number` | yes | The first scalar operand. |
| `b` | `number` | yes | The second scalar operand. |

### `pow`

Raise `a` to the power `b`.

```ts
static pow(a: number, b: number): number
static pow(options: MathPowOptions): number
```

**Options — `MathPowOptions`**

Raise `a` to the power `b`.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `number` | yes | The base. |
| `b` | `number` | yes | The exponent. |

### `quaternionConjugate`

Return the conjugate of a quaternion.

```ts
static quaternionConjugate(quaternion: Quaternion): Quaternion
static quaternionConjugate(options: MathQuaternionConjugateOptions): Quaternion
```

**Options — `MathQuaternionConjugateOptions`**

Return the conjugate of a quaternion.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `quaternion` | `Quaternion` | yes | The input quaternion. |

### `quaternionDot`

Compute the dot product of two quaternions.

```ts
static quaternionDot(a: Quaternion, b: Quaternion): number
static quaternionDot(options: MathQuaternionDotOptions): number
```

**Options — `MathQuaternionDotOptions`**

Compute the dot product of two quaternions.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Quaternion` | yes | The first quaternion. |
| `b` | `Quaternion` | yes | The second quaternion. |

### `quaternionFromAxisAngle`

Build a quaternion from an axis and an angle (radians).

```ts
static quaternionFromAxisAngle(axis: Vector3, angle: number): Quaternion
static quaternionFromAxisAngle(options: MathQuaternionFromAxisAngleOptions): Quaternion
```

**Options — `MathQuaternionFromAxisAngleOptions`**

Build a quaternion from an axis and an angle (radians).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `axis` | `Vector3` | yes | The rotation axis. |
| `angle` | `number` | yes | The rotation angle in radians. |

### `quaternionFromEuler`

Build a quaternion from intrinsic XYZ Euler angles (radians).

```ts
static quaternionFromEuler(x: number, y: number, z: number): Quaternion
static quaternionFromEuler(options: MathQuaternionFromEulerOptions): Quaternion
```

**Options — `MathQuaternionFromEulerOptions`**

Build a quaternion from intrinsic XYZ Euler angles (radians).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `x` | `number` | yes | The X rotation in radians. |
| `y` | `number` | yes | The Y rotation in radians. |
| `z` | `number` | yes | The Z rotation in radians. |

### `quaternionIdentity`

Return the identity quaternion.

```ts
static quaternionIdentity(): Quaternion
```

### `quaternionLength`

Return the length of a quaternion.

```ts
static quaternionLength(quaternion: Quaternion): number
static quaternionLength(options: MathQuaternionLengthOptions): number
```

**Options — `MathQuaternionLengthOptions`**

Return the length of a quaternion.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `quaternion` | `Quaternion` | yes | The input quaternion. |

### `quaternionMultiply`

Multiply two quaternions.

```ts
static quaternionMultiply(a: Quaternion, b: Quaternion): Quaternion
static quaternionMultiply(options: MathQuaternionMultiplyOptions): Quaternion
```

**Options — `MathQuaternionMultiplyOptions`**

Multiply two quaternions.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Quaternion` | yes | The left quaternion. |
| `b` | `Quaternion` | yes | The right quaternion. |

### `quaternionNormalize`

Normalize a quaternion to unit length.

```ts
static quaternionNormalize(quaternion: Quaternion): Quaternion
static quaternionNormalize(options: MathQuaternionNormalizeOptions): Quaternion
```

**Options — `MathQuaternionNormalizeOptions`**

Normalize a quaternion to unit length.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `quaternion` | `Quaternion` | yes | The quaternion to normalize. |

### `quaternionRotateVector`

Rotate a 3D vector by a quaternion.

```ts
static quaternionRotateVector(quaternion: Quaternion, vector: Vector3): Vector3
static quaternionRotateVector(options: MathQuaternionRotateVectorOptions): Vector3
```

**Options — `MathQuaternionRotateVectorOptions`**

Rotate a 3D vector by a quaternion.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `quaternion` | `Quaternion` | yes | The rotation quaternion. |
| `vector` | `Vector3` | yes | The vector to rotate. |

### `quaternionSlerp`

Spherically interpolate between two quaternions.

```ts
static quaternionSlerp(a: Quaternion, b: Quaternion, t: number): Quaternion
static quaternionSlerp(options: MathQuaternionSlerpOptions): Quaternion
```

**Options — `MathQuaternionSlerpOptions`**

Spherically interpolate between two quaternions.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Quaternion` | yes | The quaternion at `t = 0`. |
| `b` | `Quaternion` | yes | The quaternion at `t = 1`. |
| `t` | `number` | yes | The interpolation factor. |

### `quaternionToMatrix`

Convert a quaternion to a rotation matrix.

```ts
static quaternionToMatrix(quaternion: Quaternion): Matrix4
static quaternionToMatrix(options: MathQuaternionToMatrixOptions): Matrix4
```

**Options — `MathQuaternionToMatrixOptions`**

Convert a quaternion to a rotation matrix.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `quaternion` | `Quaternion` | yes | The quaternion to convert. |

### `radians`

Convert degrees to radians.

```ts
static radians(degrees: number): number
static radians(options: MathRadiansOptions): number
```

**Options — `MathRadiansOptions`**

Convert degrees to radians.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `degrees` | `number` | yes | The angle in degrees. |

### `round`

Round to the nearest integer.

```ts
static round(value: number): number
static round(options: MathRoundOptions): number
```

**Options — `MathRoundOptions`**

Round to the nearest integer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `roundTo`

Round a value to the requested number of decimal digits.

```ts
static roundTo(value: number, digits: number): number
static roundTo(options: MathRoundToOptions): number
```

**Options — `MathRoundToOptions`**

Round a value to the requested number of decimal digits.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The value to round. |
| `digits` | `number` | yes | The number of decimal places. |

### `sign`

Return the sign of a value (`-1`, `0` or `1`).

```ts
static sign(value: number): number
static sign(options: MathSignOptions): number
```

**Options — `MathSignOptions`**

Return the sign of a value (`-1`, `0` or `1`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `sin`

Return the sine of an angle in radians.

```ts
static sin(value: number): number
static sin(options: MathSinOptions): number
```

**Options — `MathSinOptions`**

Return the sine of an angle in radians.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `smoothstep`

Evaluate a smooth Hermite interpolation between two edges.

```ts
static smoothstep(edge0: number, edge1: number, x: number): number
static smoothstep(options: MathSmoothstepOptions): number
```

**Options — `MathSmoothstepOptions`**

Evaluate a smooth Hermite interpolation between two edges.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `edge0` | `number` | yes | The lower edge. |
| `edge1` | `number` | yes | The upper edge. |
| `x` | `number` | yes | The sample point. |

### `sqrt`

Return the square root.

```ts
static sqrt(value: number): number
static sqrt(options: MathSqrtOptions): number
```

**Options — `MathSqrtOptions`**

Return the square root.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `tan`

Return the tangent of an angle in radians.

```ts
static tan(value: number): number
static tan(options: MathTanOptions): number
```

**Options — `MathTanOptions`**

Return the tangent of an angle in radians.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `trunc`

Truncate toward zero.

```ts
static trunc(value: number): number
static trunc(options: MathTruncOptions): number
```

**Options — `MathTruncOptions`**

Truncate toward zero.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `number` | yes | The scalar operand. |

### `vec2Add`

Add two 2D vectors.

```ts
static vec2Add(a: Vector2, b: Vector2): Vector2
static vec2Add(options: MathVec2AddOptions): Vector2
```

**Options — `MathVec2AddOptions`**

Add two 2D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector2` | yes | The first 2D vector. |
| `b` | `Vector2` | yes | The second 2D vector. |

### `vec2Distance`

Return the distance between two 2D vectors.

```ts
static vec2Distance(a: Vector2, b: Vector2): Vector2
static vec2Distance(options: MathVec2DistanceOptions): Vector2
```

**Options — `MathVec2DistanceOptions`**

Return the distance between two 2D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector2` | yes | The first 2D vector. |
| `b` | `Vector2` | yes | The second 2D vector. |

### `vec2Dot`

Compute the dot product of two 2D vectors.

```ts
static vec2Dot(a: Vector2, b: Vector2): Vector2
static vec2Dot(options: MathVec2DotOptions): Vector2
```

**Options — `MathVec2DotOptions`**

Compute the dot product of two 2D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector2` | yes | The first 2D vector. |
| `b` | `Vector2` | yes | The second 2D vector. |

### `vec2Length`

Return the length of a 2D vector.

```ts
static vec2Length(value: Vector2): Vector2
static vec2Length(options: MathVec2LengthOptions): Vector2
```

**Options — `MathVec2LengthOptions`**

Return the length of a 2D vector.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector2` | yes | The input vector. |

### `vec2LengthSquared`

Return the squared length of a 2D vector.

```ts
static vec2LengthSquared(value: Vector2): Vector2
static vec2LengthSquared(options: MathVec2LengthSquaredOptions): Vector2
```

**Options — `MathVec2LengthSquaredOptions`**

Return the squared length of a 2D vector.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector2` | yes | The input vector. |

### `vec2Lerp`

Linearly interpolate between two 2D vectors.

```ts
static vec2Lerp(a: Vector2, b: Vector2, t: number): Vector2
static vec2Lerp(options: MathVec2LerpOptions): Vector2
```

**Options — `MathVec2LerpOptions`**

Linearly interpolate between two 2D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector2` | yes | The vector at `t = 0`. |
| `b` | `Vector2` | yes | The vector at `t = 1`. |
| `t` | `number` | yes | The interpolation factor. |

### `vec2Max`

Return the component-wise maximum of two 2D vectors.

```ts
static vec2Max(a: Vector2, b: Vector2): Vector2
static vec2Max(options: MathVec2MaxOptions): Vector2
```

**Options — `MathVec2MaxOptions`**

Return the component-wise maximum of two 2D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector2` | yes | The first 2D vector. |
| `b` | `Vector2` | yes | The second 2D vector. |

### `vec2Min`

Return the component-wise minimum of two 2D vectors.

```ts
static vec2Min(a: Vector2, b: Vector2): Vector2
static vec2Min(options: MathVec2MinOptions): Vector2
```

**Options — `MathVec2MinOptions`**

Return the component-wise minimum of two 2D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector2` | yes | The first 2D vector. |
| `b` | `Vector2` | yes | The second 2D vector. |

### `vec2Multiply`

Multiply two 2D vectors component-wise.

```ts
static vec2Multiply(a: Vector2, b: Vector2): Vector2
static vec2Multiply(options: MathVec2MultiplyOptions): Vector2
```

**Options — `MathVec2MultiplyOptions`**

Multiply two 2D vectors component-wise.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector2` | yes | The first 2D vector. |
| `b` | `Vector2` | yes | The second 2D vector. |

### `vec2Negate`

Negate a 2D vector.

```ts
static vec2Negate(value: Vector2): Vector2
static vec2Negate(options: MathVec2NegateOptions): Vector2
```

**Options — `MathVec2NegateOptions`**

Negate a 2D vector.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector2` | yes | The vector to negate. |

### `vec2Normalize`

Normalize a 2D vector to unit length.

```ts
static vec2Normalize(value: Vector2): Vector2
static vec2Normalize(options: MathVec2NormalizeOptions): Vector2
```

**Options — `MathVec2NormalizeOptions`**

Normalize a 2D vector to unit length.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector2` | yes | The vector to normalize. |

### `vec2Perpendicular`

Return a 2D vector rotated 90 degrees counter-clockwise.

```ts
static vec2Perpendicular(value: Vector2): Vector2
static vec2Perpendicular(options: MathVec2PerpendicularOptions): Vector2
```

**Options — `MathVec2PerpendicularOptions`**

Return a 2D vector rotated 90 degrees counter-clockwise.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector2` | yes | The input vector. |

### `vec2Reflect`

Reflect a 2D vector about a normal.

```ts
static vec2Reflect(vector: Vector2, normal: Vector2): Vector2
static vec2Reflect(options: MathVec2ReflectOptions): Vector2
```

**Options — `MathVec2ReflectOptions`**

Reflect a 2D vector about a normal.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `vector` | `Vector2` | yes | The vector to reflect. |
| `normal` | `Vector2` | yes | The reflection normal. |

### `vec2Scale`

Scale a 2D vector by a scalar.

```ts
static vec2Scale(value: Vector2, factor: number): Vector2
static vec2Scale(options: MathVec2ScaleOptions): Vector2
```

**Options — `MathVec2ScaleOptions`**

Scale a 2D vector by a scalar.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector2` | yes | The vector to scale. |
| `factor` | `number` | yes | The scale factor. |

### `vec2Subtract`

Subtract two 2D vectors.

```ts
static vec2Subtract(a: Vector2, b: Vector2): Vector2
static vec2Subtract(options: MathVec2SubtractOptions): Vector2
```

**Options — `MathVec2SubtractOptions`**

Subtract two 2D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector2` | yes | The first 2D vector. |
| `b` | `Vector2` | yes | The second 2D vector. |

### `vec3Add`

Add two 3D vectors.

```ts
static vec3Add(a: Vector3, b: Vector3): Vector3
static vec3Add(options: MathVec3AddOptions): Vector3
```

**Options — `MathVec3AddOptions`**

Add two 3D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector3` | yes | The first 3D vector. |
| `b` | `Vector3` | yes | The second 3D vector. |

### `vec3Cross`

Compute the cross product of two 3D vectors.

```ts
static vec3Cross(a: Vector3, b: Vector3): Vector3
static vec3Cross(options: MathVec3CrossOptions): Vector3
```

**Options — `MathVec3CrossOptions`**

Compute the cross product of two 3D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector3` | yes | The first 3D vector. |
| `b` | `Vector3` | yes | The second 3D vector. |

### `vec3Dot`

Compute the dot product of two 3D vectors.

```ts
static vec3Dot(a: Vector3, b: Vector3): Vector3
static vec3Dot(options: MathVec3DotOptions): Vector3
```

**Options — `MathVec3DotOptions`**

Compute the dot product of two 3D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector3` | yes | The first 3D vector. |
| `b` | `Vector3` | yes | The second 3D vector. |

### `vec3Length`

Return the length of a 3D vector.

```ts
static vec3Length(value: Vector3): Vector3
static vec3Length(options: MathVec3LengthOptions): Vector3
```

**Options — `MathVec3LengthOptions`**

Return the length of a 3D vector.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector3` | yes | The input vector. |

### `vec3Lerp`

Linearly interpolate between two 3D vectors.

```ts
static vec3Lerp(a: Vector3, b: Vector3, t: number): Vector3
static vec3Lerp(options: MathVec3LerpOptions): Vector3
```

**Options — `MathVec3LerpOptions`**

Linearly interpolate between two 3D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector3` | yes | The vector at `t = 0`. |
| `b` | `Vector3` | yes | The vector at `t = 1`. |
| `t` | `number` | yes | The interpolation factor. |

### `vec3Multiply`

Multiply two 3D vectors component-wise.

```ts
static vec3Multiply(a: Vector3, b: Vector3): Vector3
static vec3Multiply(options: MathVec3MultiplyOptions): Vector3
```

**Options — `MathVec3MultiplyOptions`**

Multiply two 3D vectors component-wise.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector3` | yes | The first 3D vector. |
| `b` | `Vector3` | yes | The second 3D vector. |

### `vec3Negate`

Negate a 3D vector.

```ts
static vec3Negate(value: Vector3): Vector3
static vec3Negate(options: MathVec3NegateOptions): Vector3
```

**Options — `MathVec3NegateOptions`**

Negate a 3D vector.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector3` | yes | The vector to negate. |

### `vec3Normalize`

Normalize a 3D vector to unit length.

```ts
static vec3Normalize(value: Vector3): Vector3
static vec3Normalize(options: MathVec3NormalizeOptions): Vector3
```

**Options — `MathVec3NormalizeOptions`**

Normalize a 3D vector to unit length.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector3` | yes | The vector to normalize. |

### `vec3Scale`

Scale a 3D vector by a scalar.

```ts
static vec3Scale(value: Vector3, factor: number): Vector3
static vec3Scale(options: MathVec3ScaleOptions): Vector3
```

**Options — `MathVec3ScaleOptions`**

Scale a 3D vector by a scalar.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector3` | yes | The vector to scale. |
| `factor` | `number` | yes | The scale factor. |

### `vec3Subtract`

Subtract two 3D vectors.

```ts
static vec3Subtract(a: Vector3, b: Vector3): Vector3
static vec3Subtract(options: MathVec3SubtractOptions): Vector3
```

**Options — `MathVec3SubtractOptions`**

Subtract two 3D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector3` | yes | The first 3D vector. |
| `b` | `Vector3` | yes | The second 3D vector. |

### `vec3Xy`

Return the XY components of a 3D vector.

```ts
static vec3Xy(value: Vector3): Vector3
static vec3Xy(options: MathVec3XyOptions): Vector3
```

**Options — `MathVec3XyOptions`**

Return the XY components of a 3D vector.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector3` | yes | The input vector. |

### `vec4Add`

Add two 4D vectors.

```ts
static vec4Add(a: Vector4, b: Vector4): Vector4
static vec4Add(options: MathVec4AddOptions): Vector4
```

**Options — `MathVec4AddOptions`**

Add two 4D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector4` | yes | The first 4D vector. |
| `b` | `Vector4` | yes | The second 4D vector. |

### `vec4Dot`

Compute the dot product of two 4D vectors.

```ts
static vec4Dot(a: Vector4, b: Vector4): Vector4
static vec4Dot(options: MathVec4DotOptions): Vector4
```

**Options — `MathVec4DotOptions`**

Compute the dot product of two 4D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector4` | yes | The first 4D vector. |
| `b` | `Vector4` | yes | The second 4D vector. |

### `vec4Length`

Return the length of a 4D vector.

```ts
static vec4Length(value: Vector4): Vector4
static vec4Length(options: MathVec4LengthOptions): Vector4
```

**Options — `MathVec4LengthOptions`**

Return the length of a 4D vector.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector4` | yes | The input vector. |

### `vec4Normalize`

Normalize a 4D vector to unit length.

```ts
static vec4Normalize(value: Vector4): Vector4
static vec4Normalize(options: MathVec4NormalizeOptions): Vector4
```

**Options — `MathVec4NormalizeOptions`**

Normalize a 4D vector to unit length.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector4` | yes | The vector to normalize. |

### `vec4Scale`

Scale a 4D vector by a scalar.

```ts
static vec4Scale(value: Vector4, factor: number): Vector4
static vec4Scale(options: MathVec4ScaleOptions): Vector4
```

**Options — `MathVec4ScaleOptions`**

Scale a 4D vector by a scalar.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `Vector4` | yes | The vector to scale. |
| `factor` | `number` | yes | The scale factor. |

### `vec4Subtract`

Subtract two 4D vectors.

```ts
static vec4Subtract(a: Vector4, b: Vector4): Vector4
static vec4Subtract(options: MathVec4SubtractOptions): Vector4
```

**Options — `MathVec4SubtractOptions`**

Subtract two 4D vectors.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `a` | `Vector4` | yes | The first 4D vector. |
| `b` | `Vector4` | yes | The second 4D vector. |
