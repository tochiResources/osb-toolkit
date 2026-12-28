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

A `object`.

## Mesh2dCreateRequest {#Mesh2dCreateRequest}

Create a 2D mesh node with optional texture, origin and bitmap size.

| Name                                                                                                        | Type                                                     | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | A label for debugging.                      |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The texture anchor origin.                  |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string` \| `null`                                       |          | The default texture path.                   |

## Mesh2dInfo {#Mesh2dInfo}

Identity information for a 2D mesh leaf.

A `object`.

## Mesh2dRotationFlipRequest {#Mesh2dRotationFlipRequest}

A request to reflect a 2D mesh state across its local axes.

| Name                                                                          | Type                                                   | Required | Description                     |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `State` (C#, Go) | [Object2dState](/reference/sdk/models/o#Object2dState) | yes      | The state to update.            |

## Mesh2dState {#Mesh2dState}

Sampled state of a 2D mesh.

A `object`.

## Mesh3dConfigureRequest {#Mesh3dConfigureRequest}

Set a 3D mesh's static configuration and geometry.

A `object`.

## Mesh3dCreateRequest {#Mesh3dCreateRequest}

Create a 3D mesh node with optional name, texture, origin and bitmap size.

| Name                                                                        | Type               | Required | Description            |
| --------------------------------------------------------------------------- | ------------------ | -------- | ---------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | `string` \| `null` |          | A label for debugging. |

## Mesh3dInfo {#Mesh3dInfo}

Identity information for a 3D mesh leaf, including parsed 3D source data.

A `object`.

## Mesh3dRotationFlipRequest {#Mesh3dRotationFlipRequest}

A request to reflect a 3D mesh state across its local axes.

| Name                                                                          | Type                                                   | Required | Description                     |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `State` (C#, Go) | [Object3dState](/reference/sdk/models/o#Object3dState) | yes      | The state to update.            |

## Mesh3dState {#Mesh3dState}

Sampled state of a 3D mesh.

A `object`.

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
