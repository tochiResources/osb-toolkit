---
title: Models · M
outline: [2]
---

# Models · M

## Mapset {#Mapset}

A mapset assigned to a timeline: a named group of `.osu` difficulties.

| Name                                                                                | Type                                         | Required | Description                                        |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------------------------- |
| `beatmaps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmaps` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap)[] |          | The `.osu` difficulties in this mapset.            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)         | `string`                                     | yes      | The mapset name used for assignment and selection. |

## Mask {#Mask}

A mask region, in storyboard pixels.

| Name                                                                                                  | Type                                             | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                               |          | When the mask stops applying (the sprite's end when omitted).            |
| `feather` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Feather` (C#, Go)                     | `number`                                         |          | The edge softness in pixels, centred on the edge (AE mask feather).      |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                       | `number`                                         |          | The height (`Rect`, `Ellipse`).                                          |
| `inverted` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Inverted` (C#, Go)                   | `boolean`                                        |          | Show the outside of the shape instead of the inside.                     |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [MaskKind](/reference/sdk/models/m#MaskKind)     |          | The shape.                                                               |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                       | [MaskPoint](/reference/sdk/models/m#MaskPoint)[] |          | The polygon points (`Polygon`), or the ramp start and end (`AlphaRamp`). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` \| `null`                               |          | When the mask starts applying (the sprite's start when omitted).         |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                         | `number`                                         |          | The width (`Rect`, `Ellipse`).                                           |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go)                                 | `number`                                         |          | The left edge (`Rect`, `Ellipse`).                                       |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go)                                 | `number`                                         |          | The top edge (`Rect`, `Ellipse`).                                        |

## MaskKind {#MaskKind}

A mask shape.

One of `"rect"`, `"ellipse"`, `"polygon"`, `"alphaRamp"`.

## MaskLayerRequest {#MaskLayerRequest}

`Mask.layer`.

| Name                                                                                    | Type                                                         | Required | Description                                           |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)           | `string`                                                     | yes      | The identifier of the layer whose sprites are masked. |
| `mask` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mask` (C#, Go)             | [Mask](/reference/sdk/models/m#Mask)                         | yes      | The mask.                                             |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [MaskOptions](/reference/sdk/models/m#MaskOptions) \| `null` |          | The masking options.                                  |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard)             | yes      | The storyboard.                                       |

## MaskLayerResult {#MaskLayerResult}

A storyboard with one layer masked.

| Name                                                                                    | Type                                               | Required | Description                                          |
| --------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------- |
| `reports` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reports` (C#, Go)       | [MaskReport](/reference/sdk/models/m#MaskReport)[] | yes      | One report per sprite of the layer, in sprite order. |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard)   | yes      | The storyboard.                                      |

## MaskOptions {#MaskOptions}

Options for [`mask_sprite`].

| Name                                                                                                        | Type                                                     | Required | Description                                                            |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)                                 | `number` \| `null`                                       |          | The sampling step in milliseconds (default `1000 / 30`).               |
| `test` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Test` (C#, Go)                                 | [MaskTest](/reference/sdk/models/m#MaskTest)             |          | How the sprite is tested.                                              |
| `textureSize` (TypeScript, WebAssembly, Java, Python) · `TextureSize` (C#, Go) · `texture_size` (Rust, C++) | [MaskPoint](/reference/sdk/models/m#MaskPoint) \| `null` |          | The texture size in pixels, for [`MaskTest::Bounds`].                  |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                       | `number` \| `null`                                       |          | The opacity tolerance used to merge resampled fades (default `0.001`). |

## MaskPoint {#MaskPoint}

A point in storyboard pixels.

| Name                                                                  | Type     | Required | Description       |
| --------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | The x coordinate. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | The y coordinate. |

## MaskReport {#MaskReport}

What masking did to a sprite.

| Name                                                                                                  | Type       | Required | Description                                                          |
| ----------------------------------------------------------------------------------------------------- | ---------- | -------- | -------------------------------------------------------------------- |
| `changed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Changed` (C#, Go)                     | `boolean`  | yes      | Whether the fade commands were rewritten.                            |
| `hidden` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hidden` (C#, Go)                       | `boolean`  | yes      | Whether the mask hides the sprite for the whole mask window.         |
| `needsBake` (TypeScript, WebAssembly, Java, Python) · `NeedsBake` (C#, Go) · `needs_bake` (Rust, C++) | `boolean`  | yes      | Whether commands cannot express the mask (render the layer instead). |
| `reasons` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reasons` (C#, Go)                     | `string`[] | yes      | Why a bake is needed.                                                |

## MaskSpriteRequest {#MaskSpriteRequest}

`Mask.sprite`.

| Name                                                                              | Type                                                         | Required | Description          |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | -------------------- |
| `mask` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mask` (C#, Go)       | [Mask](/reference/sdk/models/m#Mask)                         | yes      | The mask.            |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [MaskOptions](/reference/sdk/models/m#MaskOptions) \| `null` |          | The masking options. |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)   | [StoryboardSprite](/reference/sdk/models/s#StoryboardSprite) | yes      | The sprite to mask.  |

## MaskSpriteResult {#MaskSpriteResult}

A masked sprite.

| Name                                                                            | Type                                                         | Required | Description                          |
| ------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------ |
| `report` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Report` (C#, Go) | [MaskReport](/reference/sdk/models/m#MaskReport)             | yes      | What masking did.                    |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | [StoryboardSprite](/reference/sdk/models/s#StoryboardSprite) | yes      | The sprite with its fades rewritten. |

## MaskTest {#MaskTest}

How a sprite is tested against a mask.

One of `"anchor"`, `"bounds"`.

## MathAbsRequest {#MathAbsRequest}

Return the absolute value.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathAcosRequest {#MathAcosRequest}

Return the arccosine in radians.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathAsinRequest {#MathAsinRequest}

Return the arcsine in radians.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathAtan2Request {#MathAtan2Request}

Return the four-quadrant arctangent of `y / x`.

| Name                                                                  | Type     | Required | Description                     |
| --------------------------------------------------------------------- | -------- | -------- | ------------------------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | The denominator (X coordinate). |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | The numerator (Y coordinate).   |

## MathAtanRequest {#MathAtanRequest}

Return the arctangent in radians.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathCeilRequest {#MathCeilRequest}

Round up to the nearest integer.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathClamp01Request {#MathClamp01Request}

Clamp a value to the interval `0.0..=1.0`.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The value to clamp. |

## MathClampRequest {#MathClampRequest}

Clamp a value to the inclusive range `min..=max`.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)     | `number` | yes      | The upper bound.    |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)     | `number` | yes      | The lower bound.    |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The value to clamp. |

## MathCosRequest {#MathCosRequest}

Return the cosine of an angle in radians.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathDegreesRequest {#MathDegreesRequest}

Convert radians to degrees.

| Name                                                                              | Type     | Required | Description           |
| --------------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `radians` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radians` (C#, Go) | `number` | yes      | The angle in radians. |

## MathExpRequest {#MathExpRequest}

Return `e` raised to the value.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathFloorRequest {#MathFloorRequest}

Round down to the nearest integer.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathHypotRequest {#MathHypotRequest}

Return the Euclidean distance from the origin to the point `(a, b)`.

| Name                                                                  | Type     | Required | Description     |
| --------------------------------------------------------------------- | -------- | -------- | --------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The first leg.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The second leg. |

## MathLerpRequest {#MathLerpRequest}

Linearly interpolate between two scalars by `t`.

| Name                                                                  | Type     | Required | Description               |
| --------------------------------------------------------------------- | -------- | -------- | ------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The value at `t = 0`.     |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The value at `t = 1`.     |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number` | yes      | The interpolation factor. |

## MathLog10Request {#MathLog10Request}

Return the base-10 logarithm.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathLog2Request {#MathLog2Request}

Return the base-2 logarithm.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathLogRequest {#MathLogRequest}

Return the natural logarithm.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathMapRangeRequest {#MathMapRangeRequest}

Remap a value from one range to another.

| Name                                                                                         | Type     | Required | Description                  |
| -------------------------------------------------------------------------------------------- | -------- | -------- | ---------------------------- |
| `inMax` (TypeScript, WebAssembly, Java, Python) · `InMax` (C#, Go) · `in_max` (Rust, C++)    | `number` | yes      | The input range end.         |
| `inMin` (TypeScript, WebAssembly, Java, Python) · `InMin` (C#, Go) · `in_min` (Rust, C++)    | `number` | yes      | The input range start.       |
| `outMax` (TypeScript, WebAssembly, Java, Python) · `OutMax` (C#, Go) · `out_max` (Rust, C++) | `number` | yes      | The output value at `inMax`. |
| `outMin` (TypeScript, WebAssembly, Java, Python) · `OutMin` (C#, Go) · `out_min` (Rust, C++) | `number` | yes      | The output value at `inMin`. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)                | `number` | yes      | The value to remap.          |

## MathMaxRequest {#MathMaxRequest}

Return the larger of two scalars.

| Name                                                                  | Type     | Required | Description                |
| --------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The first scalar operand.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The second scalar operand. |

## MathMinRequest {#MathMinRequest}

Return the smaller of two scalars.

| Name                                                                  | Type     | Required | Description                |
| --------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The first scalar operand.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The second scalar operand. |

## MathPowRequest {#MathPowRequest}

Raise `a` to the power `b`.

| Name                                                                  | Type     | Required | Description   |
| --------------------------------------------------------------------- | -------- | -------- | ------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | The base.     |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | The exponent. |

## MathRadiansRequest {#MathRadiansRequest}

Convert degrees to radians.

| Name                                                                              | Type     | Required | Description           |
| --------------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go) | `number` | yes      | The angle in degrees. |

## MathRoundRequest {#MathRoundRequest}

Round to the nearest integer.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathRoundToRequest {#MathRoundToRequest}

Round a value to the requested number of decimal digits.

| Name                                                                            | Type      | Required | Description                   |
| ------------------------------------------------------------------------------- | --------- | -------- | ----------------------------- |
| `digits` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Digits` (C#, Go) | `integer` | yes      | The number of decimal places. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | `number`  | yes      | The value to round.           |

## MathSignRequest {#MathSignRequest}

Return the sign of a value (`-1`, `0` or `1`).

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathSinRequest {#MathSinRequest}

Return the sine of an angle in radians.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathSmoothstepRequest {#MathSmoothstepRequest}

Evaluate a smooth Hermite interpolation between two edges.

| Name                                                                          | Type     | Required | Description       |
| ----------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `edge0` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Edge0` (C#, Go) | `number` | yes      | The lower edge.   |
| `edge1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Edge1` (C#, Go) | `number` | yes      | The upper edge.   |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go)         | `number` | yes      | The sample point. |

## MathSqrtRequest {#MathSqrtRequest}

Return the square root.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathTanRequest {#MathTanRequest}

Return the tangent of an angle in radians.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## MathTruncRequest {#MathTruncRequest}

Truncate toward zero.

| Name                                                                          | Type     | Required | Description         |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar operand. |

## Matrix4 {#Matrix4}

A 4x4 matrix, column-major (OpenGL convention): element `m[col * 4 + row]`.

| Name                                                                  | Type       | Required | Description                   |
| --------------------------------------------------------------------- | ---------- | -------- | ----------------------------- |
| `m` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `M` (C#, Go) | `number`[] | yes      | The 16 column-major elements. |

## Matrix4DeterminantRequest {#Matrix4DeterminantRequest}

Compute the determinant of a 4x4 matrix.

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The input matrix. |

## Matrix4FromEulerRequest {#Matrix4FromEulerRequest}

Build a rotation matrix from intrinsic XYZ Euler angles (radians).

| Name                                                                  | Type     | Required | Description                |
| --------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | The X rotation in radians. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | The Y rotation in radians. |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go) | `number` | yes      | The Z rotation in radians. |

## Matrix4FromQuaternionRequest {#Matrix4FromQuaternionRequest}

Convert a quaternion to a rotation matrix.

| Name                                                                                    | Type                                             | Required | Description                |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion to convert. |

## Matrix4IdentityRequest {#Matrix4IdentityRequest}

Return the 4x4 identity matrix.

A `object`.

## Matrix4LookAtRequest {#Matrix4LookAtRequest}

Build a right-handed look-at view matrix.

| Name                                                                            | Type                                       | Required | Description         |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------- |
| `eye` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Eye` (C#, Go)       | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The eye position.   |
| `target` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Target` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The look-at target. |
| `up` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Up` (C#, Go)         | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The up vector.      |

## Matrix4MultiplyRequest {#Matrix4MultiplyRequest}

Multiply two 4x4 matrices.

| Name                                                                  | Type                                       | Required | Description       |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The left matrix.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The right matrix. |

## Matrix4OrthographicRequest {#Matrix4OrthographicRequest}

Build a right-handed orthographic projection matrix.

| Name                                                                            | Type     | Required | Description             |
| ------------------------------------------------------------------------------- | -------- | -------- | ----------------------- |
| `bottom` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bottom` (C#, Go) | `number` | yes      | The bottom clip plane.  |
| `far` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Far` (C#, Go)       | `number` | yes      | The far clip distance.  |
| `left` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Left` (C#, Go)     | `number` | yes      | The left clip plane.    |
| `near` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Near` (C#, Go)     | `number` | yes      | The near clip distance. |
| `right` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Right` (C#, Go)   | `number` | yes      | The right clip plane.   |
| `top` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Top` (C#, Go)       | `number` | yes      | The top clip plane.     |

## Matrix4PerspectiveRequest {#Matrix4PerspectiveRequest}

Build a right-handed perspective projection matrix.

| Name                                                                                   | Type     | Required | Description                            |
| -------------------------------------------------------------------------------------- | -------- | -------- | -------------------------------------- |
| `aspect` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Aspect` (C#, Go)        | `number` | yes      | The aspect ratio (width / height).     |
| `far` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Far` (C#, Go)              | `number` | yes      | The far clip distance.                 |
| `fovY` (TypeScript, WebAssembly, Java, Python) · `FovY` (C#, Go) · `fov_y` (Rust, C++) | `number` | yes      | The vertical field of view in radians. |
| `near` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Near` (C#, Go)            | `number` | yes      | The near clip distance.                |

## Matrix4Result {#Matrix4Result}

A single 4x4 matrix value.

| Name                                                                          | Type                                       | Required | Description          |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The computed result. |

## Matrix4RotationXRequest {#Matrix4RotationXRequest}

Build a rotation matrix around the X axis (radians).

| Name                                                                          | Type     | Required | Description                    |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number` | yes      | The rotation angle in radians. |

## Matrix4RotationYRequest {#Matrix4RotationYRequest}

Build a rotation matrix around the Y axis (radians).

| Name                                                                          | Type     | Required | Description                    |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number` | yes      | The rotation angle in radians. |

## Matrix4RotationZRequest {#Matrix4RotationZRequest}

Build a rotation matrix around the Z axis (radians).

| Name                                                                          | Type     | Required | Description                    |
| ----------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number` | yes      | The rotation angle in radians. |

## Matrix4ScaleRequest {#Matrix4ScaleRequest}

Build a scale matrix.

| Name                                                                          | Type                                       | Required | Description         |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------- |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The per-axis scale. |

## Matrix4TransformPointRequest {#Matrix4TransformPointRequest}

Project a 3D point through a 4x4 matrix.

| Name                                                                            | Type                                       | Required | Description             |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `matrix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Matrix` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The transform matrix.   |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go)   | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The point to transform. |

## Matrix4TransformVectorRequest {#Matrix4TransformVectorRequest}

Transform a 4D vector by a 4x4 matrix.

| Name                                                                            | Type                                       | Required | Description              |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `matrix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Matrix` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The transform matrix.    |
| `vector` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vector` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The vector to transform. |

## Matrix4TranslationRequest {#Matrix4TranslationRequest}

Build a translation matrix.

| Name                                                                                      | Type                                       | Required | Description             |
| ----------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------- |
| `translation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Translation` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The translation vector. |

## Matrix4TransposeRequest {#Matrix4TransposeRequest}

Transpose a 4x4 matrix.

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The matrix to transpose. |

## MediaGpuAdapter {#MediaGpuAdapter}

One GPU adapter visible to the toolkit's compute compositor.

| Name                                                                                                     | Type      | Required | Description                                                                    |
| -------------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------------------------------------ |
| `backend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Backend` (C#, Go)                        | `string`  | yes      | The graphics backend (for example `Vulkan`, `Dx12` or `Metal`).                |
| `deviceType` (TypeScript, WebAssembly, Java, Python) · `DeviceType` (C#, Go) · `device_type` (Rust, C++) | `string`  | yes      | The adapter device type (for example `DiscreteGpu`, `IntegratedGpu` or `Cpu`). |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                            | `integer` | yes      | The adapter index accepted by the `gpuIndex` processing option.                |
| `isSoftware` (TypeScript, WebAssembly, Java, Python) · `IsSoftware` (C#, Go) · `is_software` (Rust, C++) | `boolean` | yes      | Whether this is a software/CPU adapter.                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                              | `string`  | yes      | The adapter name.                                                              |

## MediaGpuAdaptersResult {#MediaGpuAdaptersResult}

The GPU adapters visible to the toolkit's compute compositor.

| Name                                                                                | Type                                                         | Required | Description                                |
| ----------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------ |
| `adapters` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Adapters` (C#, Go) | [MediaGpuAdapter](/reference/sdk/models/m#MediaGpuAdapter)[] | yes      | The visible adapters in enumeration order. |

## MediaInfo {#MediaInfo}

Media metadata.

| Name                                                                                                     | Type                                                         | Required | Description                                                                                                  |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------ |
| `audioCodec` (TypeScript, WebAssembly, Java, Python) · `AudioCodec` (C#, Go) · `audio_codec` (Rust, C++) | `string` \| `null`                                           |          | The audio codec name, when present.                                                                          |
| `duration` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Duration` (C#, Go)                      | `number`                                                     | yes      | The duration in seconds (`0` when unknown).                                                                  |
| `format` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Format` (C#, Go)                          | `string`                                                     | yes      | The container/format name.                                                                                   |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                          | `integer`                                                    | yes      | The video height in pixels (`0` for audio-only).                                                             |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                      | [ExportedSegment](/reference/sdk/models/e#ExportedSegment)[] |          | One entry per exported segment when a storyboard export is given `segments`; `duration` is then their total. |
| `videoCodec` (TypeScript, WebAssembly, Java, Python) · `VideoCodec` (C#, Go) · `video_codec` (Rust, C++) | `string` \| `null`                                           |          | The video codec name, when present.                                                                          |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                            | `integer`                                                    | yes      | The video width in pixels (`0` for audio-only).                                                              |

## MediaInfoRequest {#MediaInfoRequest}

A media probe request (`Media.info`).

| Name                                                                                                        | Type               | Required | Description                                                                                             |
| ----------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------------------------- |
| `ffprobePath` (TypeScript, WebAssembly, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++) | `string` \| `null` |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`           | yes      | The media file to read.                                                                                 |

## MediaSetToolsRequest {#MediaSetToolsRequest}

A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later
media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).

| Name                                                                              | Type               | Required | Description                                                                          |
| --------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------ |
| `ffmpeg` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ffmpeg` (C#, Go)   | `string` \| `null` |          | The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.                                  |
| `ffprobe` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ffprobe` (C#, Go) | `string` \| `null` |          | The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`. |

## MediaTools {#MediaTools}

The `ffmpeg`/`ffprobe` executables media operations use.

| Name                                                                              | Type               | Required | Description                                                                          |
| --------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------ |
| `ffmpeg` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ffmpeg` (C#, Go)   | `string` \| `null` |          | The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.                                  |
| `ffprobe` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ffprobe` (C#, Go) | `string` \| `null` |          | The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`. |

## MemoryLimits {#MemoryLimits}

The toolkit's memory limits (`Engine.configureMemory`, `Engine.memoryUsage`).

| Name                                                                                                               | Type      | Required | Description                                                                                                                                                                                                                                                |
| ------------------------------------------------------------------------------------------------------------------ | --------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cacheBytes` (TypeScript, WebAssembly, Java, Python) · `CacheBytes` (C#, Go) · `cache_bytes` (Rust, C++)           | `integer` | yes      | The most bytes the in-memory caches keep (default 256 MiB; `0` disables them).                                                                                                                                                                             |
| `recycleBytes` (TypeScript, WebAssembly, Java, Python) · `RecycleBytes` (C#, Go) · `recycle_bytes` (Rust, C++)     | `integer` | yes      | Release memory once an idle runtime retains at least this many bytes (default 1 GiB; `0` = never). Native SDKs compare it with the cached bytes and drop the caches; the WASM SDK compares it with the reserved linear memory and starts a fresh instance. |
| `recycleIdleMs` (TypeScript, WebAssembly, Java, Python) · `RecycleIdleMs` (C#, Go) · `recycle_idle_ms` (Rust, C++) | `integer` | yes      | How long the runtime must be idle before that release, in milliseconds (default 60000; `0` = never).                                                                                                                                                       |

## MemoryRelease {#MemoryRelease}

`Engine.releaseMemory`: what was released.

| Name                                                                                                              | Type      | Required | Description                              |
| ----------------------------------------------------------------------------------------------------------------- | --------- | -------- | ---------------------------------------- |
| `releasedBytes` (TypeScript, WebAssembly, Java, Python) · `ReleasedBytes` (C#, Go) · `released_bytes` (Rust, C++) | `integer` | yes      | Bytes dropped from the in-memory caches. |

## MemoryUsage {#MemoryUsage}

`Engine.memoryUsage`: what the toolkit holds.

| Name                                                                                                              | Type                                                 | Required | Description                                                                                                |
| ----------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------- |
| `cacheBytes` (TypeScript, WebAssembly, Java, Python) · `CacheBytes` (C#, Go) · `cache_bytes` (Rust, C++)          | `integer`                                            | yes      | Bytes held by the in-memory caches.                                                                        |
| `cacheEntries` (TypeScript, WebAssembly, Java, Python) · `CacheEntries` (C#, Go) · `cache_entries` (Rust, C++)    | `integer`                                            | yes      | Entries in the in-memory caches.                                                                           |
| `limits` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Limits` (C#, Go)                                   | [MemoryLimits](/reference/sdk/models/m#MemoryLimits) | yes      | The current limits.                                                                                        |
| `openHandles` (TypeScript, WebAssembly, Java, Python) · `OpenHandles` (C#, Go) · `open_handles` (Rust, C++)       | `integer`                                            | yes      | Open stateful handles (SQLite databases, streams, call sessions) that a runtime restart would lose.        |
| `reservedBytes` (TypeScript, WebAssembly, Java, Python) · `ReservedBytes` (C#, Go) · `reserved_bytes` (Rust, C++) | `integer` \| `null`                                  |          | The reserved memory where the platform reports it (the WASM linear memory size); absent on native targets. |

## Mesh2d {#Mesh2d}

An indexed mesh leaf inside a 2D scene.

| Name                                                                                                        | Type                                           | Required | Description                                                  |
| ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------ |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                           |          | The texture size used for scale conversion.                  |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                               | [MeshFace](/reference/sdk/models/m#MeshFace)[] |          | The mesh faces.                                              |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                       | map<string, `string`>                          |          | Material name -&gt; sprite path.                             |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The texture anchor origin.                                   |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                       |          | The default texture path (used when a face has no material). |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)[]   |          | The mesh vertices.                                           |

## Mesh2dConfigureRequest {#Mesh2dConfigureRequest}

Set a 2D mesh's static configuration and geometry.

Inherits [Sprite2dConfigureRequest](/reference/sdk/models/s#Sprite2dConfigureRequest) → [Node2dConfigureRequest](/reference/sdk/models/n#Node2dConfigureRequest) → [Object2dConfigureRequest](/reference/sdk/models/o#Object2dConfigureRequest) → [Object2dConfiguration](/reference/sdk/models/o#Object2dConfiguration).

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object2d](/reference/sdk/models/o#Object2d) \| `null`             |          |                                                                                                                                                                                                                                           |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null`           |          |                                                                                                                                                                                                                                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                                 |          | The sprite texture path.                                                                                                                                                                                                                  |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                               |          | The texture size used for scale conversion.                                                                                                                                                                                               |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                                              | [MeshFace](/reference/sdk/models/m#MeshFace)[]                     |          | The mesh faces.                                                                                                                                                                                                                           |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                                                      | map<string, `string`>                                              |          | Material name to sprite path.                                                                                                                                                                                                             |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Channel2d](/reference/sdk/models/c#Channel2d)[]                   |          | The mesh point channels.                                                                                                                                                                                                                  |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)[]                       |          | The mesh vertices.                                                                                                                                                                                                                        |

## Mesh2dCreateRequest {#Mesh2dCreateRequest}

Create a 2D mesh node with optional texture, origin and bitmap size.

Derived models: [Layer2dMeshCreateRequest](/reference/sdk/models/l#Layer2dMeshCreateRequest).

| Name                                                                                                        | Type                                                     | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | A label for debugging.                      |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The texture anchor origin.                  |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string` \| `null`                                       |          | The default texture path.                   |

## Mesh2dInfo {#Mesh2dInfo}

Identity information for a 2D mesh leaf.

Inherits [Sprite2dInfo](/reference/sdk/models/s#Sprite2dInfo) → [Node2dInfo](/reference/sdk/models/n#Node2dInfo) → [Object2dInfo](/reference/sdk/models/o#Object2dInfo).

| Name                                                                                                                                       | Type                                                     | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object2dInfo](/reference/sdk/models/o#Object2dInfo)[]   |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                 |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`   |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                       |          | A label for debugging.                                                  |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                                            | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial anchor offset.                                              |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                 |          | The latest command time, or `0` when the object has none.               |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++)                                                  | `boolean`                                                |          | Whether the initial sprite is horizontally flipped.                     |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++)                                                  | `boolean`                                                |          | Whether the initial sprite is vertically flipped.                       |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                |          | The number of loop groups.                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                 |          | The initial opacity in `0..=1`.                                         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)           |          | The sprite anchor origin.                                               |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial position.                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | `number`                                                 |          | The initial rotation in radians.                                        |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial scale.                                                      |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                 |          | The earliest command time, or `0` when the object has none.             |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                |          | The number of trigger groups.                                           |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                |          | Whether the sprite starts additive.                                     |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                 |          | The sprite tint color.                                                  |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] |          | Depth-of-field fallback sprites.                                        |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] |          | Level-of-detail fallback sprites.                                       |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                 |          | The sprite texture path.                                                |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                     |          | The texture size used for scale conversion.                             |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                                              | [MeshFace](/reference/sdk/models/m#MeshFace)[]           |          | The mesh faces.                                                         |
| `fileType` (TypeScript, WebAssembly, Java, Python) · `FileType` (C#, Go) · `file_type` (Rust, C++)                                         | `string`                                                 |          | The source file type.                                                   |
| `maps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Maps` (C#, Go)                                                                | `string`[]                                               |          | The texture maps used by the mesh.                                      |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                                                      | map<string, `string`>                                    |          | Material name to sprite path.                                           |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Channel2d](/reference/sdk/models/c#Channel2d)[]         |          | The mesh points.                                                        |
| `shaders` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shaders` (C#, Go)                                                          | `string`[]                                               |          | The shaders used by the mesh.                                           |
| `textures` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Textures` (C#, Go)                                                        | `string`[]                                               |          | The textures/maps used by the mesh.                                     |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)[]             |          | The mesh vertices.                                                      |

## Mesh2dRotationFlipRequest {#Mesh2dRotationFlipRequest}

A request to reflect a 2D mesh state across its local axes.

| Name                                                                          | Type                                                   | Required | Description                     |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `State` (C#, Go) | [Object2dState](/reference/sdk/models/o#Object2dState) | yes      | The state to update.            |

## Mesh2dState {#Mesh2dState}

Sampled state of a 2D mesh.

Inherits [Sprite2dState](/reference/sdk/models/s#Sprite2dState) → [Node2dState](/reference/sdk/models/n#Node2dState) → [Object2dState](/reference/sdk/models/o#Object2dState).

| Name                                                                                                              | Type                                                   | Required | Description                                     |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                   | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled anchor offset.                          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                     | [Color4](/reference/sdk/models/c#Color4)               |          | Sampled tint.                                   |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)       | `boolean`                                              |          | Whether depth-of-field processing is disabled.  |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                | `integer`                                              |          | The active depth-of-field level.                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)       | `boolean`                                              |          | Whether level-of-detail processing is disabled. |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                | `integer`                                              |          | The active level-of-detail level.               |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                 | `number`                                               |          | Sampled opacity.                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                               | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled translation.                            |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                               | `number`                                               |          | Sampled rotation in radians.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                     | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled per-axis scale.                         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                   | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sampled origin anchor.                      |
| `worldAnchor` (TypeScript, WebAssembly, Java, Python) · `WorldAnchor` (C#, Go) · `world_anchor` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space anchor offset.                  |
| `worldColor` (TypeScript, WebAssembly, Java, Python) · `WorldColor` (C#, Go) · `world_color` (Rust, C++)          | [Color4](/reference/sdk/models/c#Color4)               |          | The world-space tint.                           |
| `worldOpacity` (TypeScript, WebAssembly, Java, Python) · `WorldOpacity` (C#, Go) · `world_opacity` (Rust, C++)    | `number`                                               |          | The world-space opacity.                        |
| `worldPosition` (TypeScript, WebAssembly, Java, Python) · `WorldPosition` (C#, Go) · `world_position` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space position.                       |
| `worldRotation` (TypeScript, WebAssembly, Java, Python) · `WorldRotation` (C#, Go) · `world_rotation` (Rust, C++) | `number`                                               |          | The world-space rotation in radians.            |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)          | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space scale.                          |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                               | `boolean`                                              |          | Whether the sprite composites additively.       |
| `dof` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dof` (C#, Go)                                         | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo) |          | The depth-of-field fallback sprite state.       |
| `lod` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lod` (C#, Go)                                         | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo) |          | The level-of-detail fallback sprite state.      |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)       | `string`                                               |          | The active texture path.                        |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)          | `number`[] \| `null`                                   |          | The texture size used for scale conversion.     |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                     | [MeshFace](/reference/sdk/models/m#MeshFace)[]         |          | The mesh faces.                                 |
| `fileType` (TypeScript, WebAssembly, Java, Python) · `FileType` (C#, Go) · `file_type` (Rust, C++)                | `string`                                               |          | The source file type.                           |
| `maps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Maps` (C#, Go)                                       | `string`[]                                             |          | The texture maps used by the mesh.              |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                             | map<string, `string`>                                  |          | Material name to sprite path.                   |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                   | [Vector2](/reference/sdk/models/v#Vector2)[]           |          | The mesh points.                                |
| `shaders` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shaders` (C#, Go)                                 | `string`[]                                             |          | The shaders used by the mesh.                   |
| `textures` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Textures` (C#, Go)                               | `string`[]                                             |          | The textures/maps used by the mesh.             |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                               | [Vector2](/reference/sdk/models/v#Vector2)[]           |          | The mesh vertices.                              |

## Mesh3dConfigureRequest {#Mesh3dConfigureRequest}

Set a 3D mesh's static configuration and geometry.

Inherits [Sprite3dConfigureRequest](/reference/sdk/models/s#Sprite3dConfigureRequest) → [Node3dConfigureRequest](/reference/sdk/models/n#Node3dConfigureRequest) → [Object3dConfigureRequest](/reference/sdk/models/o#Object3dConfigureRequest) → [Object3dConfiguration](/reference/sdk/models/o#Object3dConfiguration).

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object3d](/reference/sdk/models/o#Object3d) \| `null`             |          |                                                                                                                                                                                                                                           |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | `integer` \| `null`                                                |          | The sprite anchor origin id (`0..8`).                                                                                                                                                                                                     |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3) \| `null`               |          |                                                                                                                                                                                                                                           |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                      | `number` \| `null`                                                 |          | The sort key used by index sorters.                                                                                                                                                                                                       |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                            | [SorterType](/reference/sdk/models/s#SorterType) \| `null`         |          |                                                                                                                                                                                                                                           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                               | `number` \| `null`                                                 |          | The painter's-algorithm depth.                                                                                                                                                                                                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                                 |          | The texture path.                                                                                                                                                                                                                         |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                               |          | The texture size used for scale conversion.                                                                                                                                                                                               |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                                              | [MeshFace](/reference/sdk/models/m#MeshFace)[]                     |          | The mesh faces.                                                                                                                                                                                                                           |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                                                      | map<string, `string`>                                              |          | Material name to sprite path.                                                                                                                                                                                                             |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Keyframe3](/reference/sdk/models/k#Keyframe3)[][]                 |          | The mesh point channels.                                                                                                                                                                                                                  |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)[]                       |          | The mesh vertices.                                                                                                                                                                                                                        |

## Mesh3dCreateRequest {#Mesh3dCreateRequest}

Create a 3D mesh node with optional name, texture, origin and bitmap size.

Derived models: [Layer3dMeshCreateRequest](/reference/sdk/models/l#Layer3dMeshCreateRequest).

| Name                                                                        | Type               | Required | Description            |
| --------------------------------------------------------------------------- | ------------------ | -------- | ---------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | `string` \| `null` |          | A label for debugging. |

## Mesh3dInfo {#Mesh3dInfo}

Identity information for a 3D mesh leaf, including parsed 3D source data.

Inherits [Sprite3dInfo](/reference/sdk/models/s#Sprite3dInfo) → [Node3dInfo](/reference/sdk/models/n#Node3dInfo) → [Object3dInfo](/reference/sdk/models/o#Object3dInfo).

| Name                                                                                                                                       | Type                                                       | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object3dInfo](/reference/sdk/models/o#Object3dInfo)[]     |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                   |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                  |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                  | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`     |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                         |          | A label for debugging.                                                  |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                                                    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The object dimensions.                                                  |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                   |          | The latest command time, or `0` when the object has none.               |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                  |          | The number of loop groups.                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                   |          | The initial opacity in `0..=1`.                                         |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)                                                  | [Vector4](/reference/sdk/models/v#Vector4)                 |          | Quaternion rotation `[x, y, z, w]`.                                     |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | `integer` \| `null`                                        |          | The sprite anchor origin id (`0..8`).                                   |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The local pivot.                                                        |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial position.                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial Euler rotation in radians.                                  |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++)                                      | `number`                                                   |          | Independent X-axis rotation in radians.                                 |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++)                                      | `number`                                                   |          | Independent Y-axis rotation in radians.                                 |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++)                                      | `number`                                                   |          | Independent Z-axis rotation in radians.                                 |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial scale.                                                      |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                      | `number` \| `null`                                         |          | The sort key used by index sorters.                                     |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                            | [SorterType](/reference/sdk/models/s#SorterType) \| `null` |          |                                                                         |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                   |          | The earliest command time, or `0` when the object has none.             |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                   |          | The sprite texture path.                                                |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                  |          | The number of trigger groups.                                           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                               | `number`                                                   |          | The painter's-algorithm depth.                                          |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                  |          | Whether the sprite starts additive.                                     |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                   |          | The sprite tint color.                                                  |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]   |          | Depth-of-field fallback sprites.                                        |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]   |          | Level-of-detail fallback sprites.                                       |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                       |          | The texture size used for scale conversion.                             |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                                              | [MeshFace](/reference/sdk/models/m#MeshFace)[]             |          | The mesh faces.                                                         |
| `fileType` (TypeScript, WebAssembly, Java, Python) · `FileType` (C#, Go) · `file_type` (Rust, C++)                                         | `string`                                                   |          | The parsed source file type (`obj`, `stl`, `gltf`, ...).                |
| `maps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Maps` (C#, Go)                                                                | `string`[]                                                 |          | The texture maps used by the mesh.                                      |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                                                      | map<string, `string`>                                      |          | Material name to sprite path.                                           |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Keyframe3](/reference/sdk/models/k#Keyframe3)[][]         |          | The mesh point keyframe channels.                                       |
| `shaders` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shaders` (C#, Go)                                                          | `string`[]                                                 |          | The shaders used by the mesh.                                           |
| `textures` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Textures` (C#, Go)                                                        | `string`[]                                                 |          | The textures used by the mesh.                                          |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)[]               |          | The mesh vertices.                                                      |

## Mesh3dRotationFlipRequest {#Mesh3dRotationFlipRequest}

A request to reflect a 3D mesh state across its local axes.

| Name                                                                          | Type                                                   | Required | Description                     |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `State` (C#, Go) | [Object3dState](/reference/sdk/models/o#Object3dState) | yes      | The state to update.            |

## Mesh3dState {#Mesh3dState}

Sampled state of a 3D mesh.

Inherits [Sprite3dState](/reference/sdk/models/s#Sprite3dState) → [Node3dState](/reference/sdk/models/n#Node3dState) → [Object3dState](/reference/sdk/models/o#Object3dState).

| Name                                                                                                                 | Type                                                       | Required | Description                                                           |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [Color4](/reference/sdk/models/c#Color4)                   |          | The inherited tint.                                                   |
| `determinant` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Determinant` (C#, Go)                            | `number`                                                   |          | The world-transform determinant (negative means mirrored).            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)          | `boolean`                                                  |          | Whether depth-of-field processing is disabled.                        |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                   | `integer`                                                  |          | The active depth-of-field level.                                      |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)          | `boolean`                                                  |          | Whether level-of-detail processing is disabled.                       |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                   | `integer`                                                  |          | The active level-of-detail level.                                     |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                    | `number`                                                   |          | The inherited opacity.                                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local position.                                               |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local Euler rotation.                                         |
| `rotationBefore` (TypeScript, WebAssembly, Java, Python) · `RotationBefore` (C#, Go) · `rotation_before` (Rust, C++) | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Accumulated Euler rotation sampled one frame earlier (`time - 33.3`). |
| `rotationXyz` (TypeScript, WebAssembly, Java, Python) · `RotationXyz` (C#, Go) · `rotation_xyz` (Rust, C++)          | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Accumulated Euler rotation in radians.                                |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local scale.                                                  |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                          | `number`                                                   |          | The sample time in milliseconds.                                      |
| `worldTransform` (TypeScript, WebAssembly, Java, Python) · `WorldTransform` (C#, Go) · `world_transform` (Rust, C++) | [Matrix4](/reference/sdk/models/m#Matrix4)                 |          | The accumulated world transform.                                      |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                         | `number`                                                   |          | Accumulated painter's-algorithm depth.                                |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The object dimensions.                                                |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                      | `integer` \| `null`                                        |          | The sampled anchor origin id.                                         |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                | `number` \| `null`                                         |          | The sort key used by index sorters.                                   |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                      | [SorterType](/reference/sdk/models/s#SorterType) \| `null` |          |                                                                       |
| `worldPosition` (TypeScript, WebAssembly, Java, Python) · `WorldPosition` (C#, Go) · `world_position` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space position.                                             |
| `worldRotation` (TypeScript, WebAssembly, Java, Python) · `WorldRotation` (C#, Go) · `world_rotation` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space rotation.                                             |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)             | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space scale.                                                |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                  | `boolean`                                                  |          | Whether the sprite composites additively.                             |
| `dof` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dof` (C#, Go)                                            | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)     |          | The depth-of-field fallback sprite state.                             |
| `lod` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lod` (C#, Go)                                            | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)     |          | The level-of-detail fallback sprite state.                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)          | `string`                                                   |          | The active texture path.                                              |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)             | `number`[] \| `null`                                       |          | The texture size used for scale conversion.                           |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                        | [MeshFace](/reference/sdk/models/m#MeshFace)[]             |          | The mesh faces.                                                       |
| `fileType` (TypeScript, WebAssembly, Java, Python) · `FileType` (C#, Go) · `file_type` (Rust, C++)                   | `string`                                                   |          | The parsed source file type.                                          |
| `maps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Maps` (C#, Go)                                          | `string`[]                                                 |          | The texture maps used by the mesh.                                    |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                                | map<string, `string`>                                      |          | Material name to sprite path.                                         |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                      | [Vector3](/reference/sdk/models/v#Vector3)[]               |          | The mesh points.                                                      |
| `shaders` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shaders` (C#, Go)                                    | `string`[]                                                 |          | The shaders used by the mesh.                                         |
| `textures` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Textures` (C#, Go)                                  | `string`[]                                                 |          | The textures used by the mesh.                                        |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)[]               |          | The mesh vertices.                                                    |

## MeshFace {#MeshFace}

One face in a plain mesh input.

| Name                                                                                | Type               | Required | Description                                           |
| ----------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------------------------- |
| `indices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indices` (C#, Go)   | `integer`[]        |          | The triangle/quad vertex indices.                     |
| `material` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Material` (C#, Go) | `string` \| `null` |          | The material name (mapped by the node's `materials`). |

## MeshFacesResult {#MeshFacesResult}

A list of mesh faces.

| Name                                                                          | Type                                           | Required | Description     |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------- |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go) | [MeshFace](/reference/sdk/models/m#MeshFace)[] | yes      | The mesh faces. |

## MeshMaterialsResult {#MeshMaterialsResult}

A map of mesh material names to sprite paths.

| Name                                                                                  | Type                  | Required | Description                   |
| ------------------------------------------------------------------------------------- | --------------------- | -------- | ----------------------------- |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go) | map<string, `string`> | yes      | Material name to sprite path. |

## MotionSmoothing {#MotionSmoothing}

A One Euro filter that removes jitter from sampled motion (such as tracking
data) before it is reduced: an exponential smoother whose cutoff rises with
the motion's speed, so slow motion is steadied and fast motion keeps up. It
runs forward and then backward, so the smoothed motion does not lag.

| Name                                                                                                                       | Type     | Required | Description                                                                                                                |
| -------------------------------------------------------------------------------------------------------------------------- | -------- | -------- | -------------------------------------------------------------------------------------------------------------------------- |
| `beta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beta` (C#, Go)                                                | `number` |          | How fast the cutoff rises with speed (per value unit per second, default `0.01`): higher follows fast motion more closely. |
| `derivativeCutoff` (TypeScript, WebAssembly, Java, Python) · `DerivativeCutoff` (C#, Go) · `derivative_cutoff` (Rust, C++) | `number` |          | The cutoff of the speed estimate, in Hz (default `1`).                                                                     |
| `minCutoff` (TypeScript, WebAssembly, Java, Python) · `MinCutoff` (C#, Go) · `min_cutoff` (Rust, C++)                      | `number` |          | The cutoff frequency at rest, in Hz (default `1`): lower removes more jitter from slow motion.                             |

## MoveSampling {#MoveSampling}

Sampling for generated `move` commands; tolerance in storyboard pixels
(default `0.1`).

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm (inherits the sampling default, `DouglasPeucker`).                                                                       |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to (inherits the sampling default).                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds (inherits the sampling or generate time step, default `16`).                                                     |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## MoveXSampling {#MoveXSampling}

Sampling for generated `moveX` commands; tolerance in storyboard pixels
(default `0.1`).

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm (inherits the sampling default, `DouglasPeucker`).                                                                       |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to (inherits the sampling default).                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds (inherits the sampling or generate time step, default `16`).                                                     |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## MoveYSampling {#MoveYSampling}

Sampling for generated `moveY` commands; tolerance in storyboard pixels
(default `0.1`).

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm (inherits the sampling default, `DouglasPeucker`).                                                                       |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to (inherits the sampling default).                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds (inherits the sampling or generate time step, default `16`).                                                     |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |
