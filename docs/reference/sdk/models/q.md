---
title: Models · Q
outline: [2]
---

# Models · Q

## Quaternion {#Quaternion}

A unit quaternion (`xyz` vector, `w` scalar), matching OpenTK.

| Name                                                                  | Type     | Required | Description           |
| --------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `w` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `W` (C#, Go) | `number` | yes      | W (scalar) component. |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | X component.          |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | Y component.          |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go) | `number` | yes      | Z component.          |

## QuaternionConjugateRequest {#QuaternionConjugateRequest}

Return the conjugate of a quaternion.

| Name                                                                                    | Type                                             | Required | Description           |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The input quaternion. |

## QuaternionDotRequest {#QuaternionDotRequest}

Compute the dot product of two quaternions.

| Name                                                                  | Type                                             | Required | Description            |
| --------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The first quaternion.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The second quaternion. |

## QuaternionFromAxisAngleRequest {#QuaternionFromAxisAngleRequest}

Build a quaternion from an axis and an angle (radians).

| Name                                                                          | Type                                       | Required | Description                    |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number`                                   | yes      | The rotation angle in radians. |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)   | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The rotation axis.             |

## QuaternionFromEulerRequest {#QuaternionFromEulerRequest}

Build a quaternion from intrinsic XYZ Euler angles (radians).

| Name                                                                  | Type     | Required | Description                |
| --------------------------------------------------------------------- | -------- | -------- | -------------------------- |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go) | `number` | yes      | The X rotation in radians. |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go) | `number` | yes      | The Y rotation in radians. |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go) | `number` | yes      | The Z rotation in radians. |

## QuaternionIdentityRequest {#QuaternionIdentityRequest}

Return the identity quaternion.

A `object`.

## QuaternionLengthRequest {#QuaternionLengthRequest}

Return the length of a quaternion.

| Name                                                                                    | Type                                             | Required | Description           |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The input quaternion. |

## QuaternionMultiplyRequest {#QuaternionMultiplyRequest}

Multiply two quaternions.

| Name                                                                  | Type                                             | Required | Description           |
| --------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The left quaternion.  |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The right quaternion. |

## QuaternionNormalizeRequest {#QuaternionNormalizeRequest}

Normalize a quaternion to unit length.

| Name                                                                                    | Type                                             | Required | Description                  |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion to normalize. |

## QuaternionResult {#QuaternionResult}

A single quaternion value.

| Name                                                                          | Type                                             | Required | Description          |
| ----------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The computed result. |

## QuaternionRotateVectorRequest {#QuaternionRotateVectorRequest}

Rotate a 3D vector by a quaternion.

| Name                                                                                    | Type                                             | Required | Description              |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------ |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The rotation quaternion. |
| `vector` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vector` (C#, Go)         | [Vector3](/reference/sdk/models/v#Vector3)       | yes      | The vector to rotate.    |

## QuaternionSlerpRequest {#QuaternionSlerpRequest}

Spherically interpolate between two quaternions.

| Name                                                                  | Type                                             | Required | Description                |
| --------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion at `t = 0`. |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion at `t = 1`. |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number`                                         | yes      | The interpolation factor.  |

## QuaternionToMatrixRequest {#QuaternionToMatrixRequest}

Convert a quaternion to a rotation matrix.

| Name                                                                                    | Type                                             | Required | Description                |
| --------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------- |
| `quaternion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Quaternion` (C#, Go) | [Quaternion](/reference/sdk/models/q#Quaternion) | yes      | The quaternion to convert. |
