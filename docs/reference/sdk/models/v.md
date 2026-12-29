---
title: Models · V
outline: [2]
---

# Models · V

## Vector2 {#Vector2}

A 2D point or vector in osu! storyboard pixels.

| Name                                                                  | Type     | Required | Description            |
| --------------------------------------------------------------------- | -------- | -------- | ---------------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | Horizontal coordinate. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | Vertical coordinate.   |

## Vector2AddRequest {#Vector2AddRequest}

Add two 2D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

## Vector2DistanceRequest {#Vector2DistanceRequest}

Return the distance between two 2D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

## Vector2DotRequest {#Vector2DotRequest}

Compute the dot product of two 2D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

## Vector2LengthRequest {#Vector2LengthRequest}

Return the length of a 2D vector.

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The input vector. |

## Vector2LengthSquaredRequest {#Vector2LengthSquaredRequest}

Return the squared length of a 2D vector.

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The input vector. |

## Vector2LerpRequest {#Vector2LerpRequest}

Linearly interpolate between two 2D vectors.

| Name                                                                  | Type                                       | Required | Description               |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector at `t = 0`.    |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector at `t = 1`.    |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number`                                   | yes      | The interpolation factor. |

## Vector2MaxRequest {#Vector2MaxRequest}

Return the component-wise maximum of two 2D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

## Vector2MinRequest {#Vector2MinRequest}

Return the component-wise minimum of two 2D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

## Vector2MultiplyRequest {#Vector2MultiplyRequest}

Multiply two 2D vectors component-wise.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

## Vector2NegateRequest {#Vector2NegateRequest}

Negate a 2D vector.

| Name                                                                          | Type                                       | Required | Description           |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector to negate. |

## Vector2NormalizeRequest {#Vector2NormalizeRequest}

Normalize a 2D vector to unit length.

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector to normalize. |

## Vector2PerpendicularRequest {#Vector2PerpendicularRequest}

Return a 2D vector rotated 90 degrees counter-clockwise.

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The input vector. |

## Vector2ReflectRequest {#Vector2ReflectRequest}

Reflect a 2D vector about a normal.

| Name                                                                            | Type                                       | Required | Description            |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ---------------------- |
| `normal` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Normal` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The reflection normal. |
| `vector` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vector` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector to reflect. |

## Vector2Result {#Vector2Result}

A single 2D vector value.

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The evaluated 2D vector. |

## Vector2ScaleRequest {#Vector2ScaleRequest}

Scale a 2D vector by a scalar.

| Name                                                                            | Type                                       | Required | Description          |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------- |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | `number`                                   | yes      | The scale factor.    |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The vector to scale. |

## Vector2SubtractRequest {#Vector2SubtractRequest}

Subtract two 2D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first 2D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second 2D vector. |

## Vector3 {#Vector3}

A 3D point or vector.

| Name                                                                  | Type     | Required | Description   |
| --------------------------------------------------------------------- | -------- | -------- | ------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | X coordinate. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | Y coordinate. |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go) | `number` | yes      | Z coordinate. |

## Vector3AddRequest {#Vector3AddRequest}

Add two 3D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

## Vector3CrossRequest {#Vector3CrossRequest}

Compute the cross product of two 3D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

## Vector3DotRequest {#Vector3DotRequest}

Compute the dot product of two 3D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

## Vector3LengthRequest {#Vector3LengthRequest}

Return the length of a 3D vector.

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The input vector. |

## Vector3LerpRequest {#Vector3LerpRequest}

Linearly interpolate between two 3D vectors.

| Name                                                                  | Type                                       | Required | Description               |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector at `t = 0`.    |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector at `t = 1`.    |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number`                                   | yes      | The interpolation factor. |

## Vector3ListResult {#Vector3ListResult}

A list of 3D vectors.

| Name                                                                          | Type                                         | Required | Description        |
| ----------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3)[] | yes      | The vector values. |

## Vector3MultiplyRequest {#Vector3MultiplyRequest}

Multiply two 3D vectors component-wise.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

## Vector3NegateRequest {#Vector3NegateRequest}

Negate a 3D vector.

| Name                                                                          | Type                                       | Required | Description           |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector to negate. |

## Vector3NormalizeRequest {#Vector3NormalizeRequest}

Normalize a 3D vector to unit length.

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector to normalize. |

## Vector3Result {#Vector3Result}

A single 3D vector value.

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The evaluated 3D vector. |

## Vector3ScaleRequest {#Vector3ScaleRequest}

Scale a 3D vector by a scalar.

| Name                                                                            | Type                                       | Required | Description          |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------- |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | `number`                                   | yes      | The scale factor.    |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The vector to scale. |

## Vector3SubtractRequest {#Vector3SubtractRequest}

Subtract two 3D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The first 3D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The second 3D vector. |

## Vector3XyRequest {#Vector3XyRequest}

Return the XY components of a 3D vector.

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The input vector. |

## Vector4 {#Vector4}

A 4D vector.

| Name                                                                  | Type     | Required | Description   |
| --------------------------------------------------------------------- | -------- | -------- | ------------- |
| `w` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `W` (C#, Go) | `number` | yes      | W coordinate. |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | X coordinate. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | Y coordinate. |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go) | `number` | yes      | Z coordinate. |

## Vector4AddRequest {#Vector4AddRequest}

Add two 4D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The first 4D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The second 4D vector. |

## Vector4DotRequest {#Vector4DotRequest}

Compute the dot product of two 4D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The first 4D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The second 4D vector. |

## Vector4LengthRequest {#Vector4LengthRequest}

Return the length of a 4D vector.

| Name                                                                          | Type                                       | Required | Description       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The input vector. |

## Vector4NormalizeRequest {#Vector4NormalizeRequest}

Normalize a 4D vector to unit length.

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The vector to normalize. |

## Vector4Result {#Vector4Result}

A single 4D vector value.

| Name                                                                          | Type                                       | Required | Description          |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The computed result. |

## Vector4ScaleRequest {#Vector4ScaleRequest}

Scale a 4D vector by a scalar.

| Name                                                                            | Type                                       | Required | Description          |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------- |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | `number`                                   | yes      | The scale factor.    |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The vector to scale. |

## Vector4SubtractRequest {#Vector4SubtractRequest}

Subtract two 4D vectors.

| Name                                                                  | Type                                       | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The first 4D vector.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The second 4D vector. |

## VersionResult {#VersionResult}

The native runtime version.

| Name                                                                              | Type     | Required | Description                 |
| --------------------------------------------------------------------------------- | -------- | -------- | --------------------------- |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go) | `string` | yes      | The runtime version string. |

## VideoCodec {#VideoCodec}

A video codec supported by the media encoder.

One of `"libx264"`, `"libx265"`, `"libvpx"`, `"libvpx-vp9"`, `"libaom-av1"`, `"h264_nvenc"`, `"hevc_nvenc"`, `"av1_nvenc"`, `"h264_qsv"`, `"hevc_qsv"`, `"h264_amf"`, `"hevc_amf"`, `"mpeg4"`, `"prores_ks"`, `"gif"`.

## VideoPreset {#VideoPreset}

An encoder speed preset: faster encodes give bigger files at the same quality.

One of `"ultrafast"`, `"superfast"`, `"veryfast"`, `"faster"`, `"fast"`, `"medium"`, `"slow"`, `"slower"`, `"veryslow"`.

## VisibilityWindow {#VisibilityWindow}

When a layer is visible: from its first command time to its last command
time (a command's end defaults to its start; loops span all their
iterations). A layer with no span is never visible.

| Name                                                                              | Type      | Required | Description                             |
| --------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------- |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)         | `number`  | yes      | The last command time in milliseconds.  |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)     | `number`  | yes      | The first command time in milliseconds. |
| `visible` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Visible` (C#, Go) | `boolean` | yes      | Whether the span is non-empty.          |
