---
title: Node3d
outline: [2]
---

# Node3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                                      | Summary                                                                                                                                                                                                                          |
| ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [additive](#additive)                       | Toggle additive blending on to the 3d node.                                                                                                                                                                                      |
| [additiveEasingAt](#additiveEasingAt)       | Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.                                                                                                                              |
| [anchor](#anchor)                           | Append an anchor command to the 3d node.                                                                                                                                                                                         |
| [anchorAt](#anchorAt)                       | Sample the 3d node's local anchor at a time.                                                                                                                                                                                     |
| [anchorEasingAt](#anchorEasingAt)           | Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.                                                                                                                                |
| [anchorX](#anchorX)                         | Append an X-axis anchor command to the 3d node.                                                                                                                                                                                  |
| [anchorXEasingAt](#anchorXEasingAt)         | Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.                                                                                                                               |
| [anchorY](#anchorY)                         | Append a Y-axis anchor command to the 3d node.                                                                                                                                                                                   |
| [anchorYEasingAt](#anchorYEasingAt)         | Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.                                                                                                                               |
| [anchorZ](#anchorZ)                         | Append a Z-axis anchor command to the 3d node.                                                                                                                                                                                   |
| [anchorZEasingAt](#anchorZEasingAt)         | Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.                                                                                                                               |
| [clearAllCommands](#clearAllCommands)       | Remove all commands from the 3d node.                                                                                                                                                                                            |
| [clearCommands](#clearCommands)             | Clear matching commands from the 3d node.                                                                                                                                                                                        |
| [command](#command)                         | Append a transform command to the 3d node.                                                                                                                                                                                       |
| [commands](#commands)                       | Return the 3d node's commands, loops and triggers.                                                                                                                                                                               |
| [commandStats](#commandStats)               | Return command statistics for the 3d node.                                                                                                                                                                                       |
| [configure](#configure)                     | Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dimensionsAt](#dimensionsAt)               | Sample the 3d node's dimensions at a time.                                                                                                                                                                                       |
| [endGroup](#endGroup)                       | Close the most recent loop or trigger command group on the 3d node.                                                                                                                                                              |
| [flipH](#flipH)                             | Toggle horizontal flipping on to the 3d node.                                                                                                                                                                                    |
| [flipHEasingAt](#flipHEasingAt)             | Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.                                                                                                                                 |
| [flipV](#flipV)                             | Toggle vertical flipping on to the 3d node.                                                                                                                                                                                      |
| [flipVEasingAt](#flipVEasingAt)             | Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.                                                                                                                                 |
| [info](#info)                               | Return the 3d node's identity, hierarchy and transform information.                                                                                                                                                              |
| [inScreenBounds](#inScreenBounds)           | Check whether the 3d node's sampled bounds intersect the screen.                                                                                                                                                                 |
| [move](#move)                               | Append a move command to the 3d node.                                                                                                                                                                                            |
| [moveEasingAt](#moveEasingAt)               | Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.                                                                                                                                  |
| [moveX](#moveX)                             | Append a horizontal move command to the 3d node.                                                                                                                                                                                 |
| [moveXEasingAt](#moveXEasingAt)             | Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.                                                                                                                                 |
| [moveY](#moveY)                             | Append a vertical move command to the 3d node.                                                                                                                                                                                   |
| [moveYEasingAt](#moveYEasingAt)             | Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.                                                                                                                                 |
| [moveZ](#moveZ)                             | Append a Z-axis move command to the 3d node.                                                                                                                                                                                     |
| [moveZEasingAt](#moveZEasingAt)             | Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.                                                                                                                                 |
| [orientation](#orientation)                 | Append a quaternion orientation command to the 3d node.                                                                                                                                                                          |
| [orientationAt](#orientationAt)             | Sample the 3d node's orientation quaternion at a time.                                                                                                                                                                           |
| [orientationEasingAt](#orientationEasingAt) | Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.                                                                                                                           |
| [parameter](#parameter)                     | Append a parameter command to the 3d node.                                                                                                                                                                                       |
| [parameterEasingAt](#parameterEasingAt)     | Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.                                                                                                                             |
| [positionAt](#positionAt)                   | Sample the 3d node's local position at a time.                                                                                                                                                                                   |
| [rotate](#rotate)                           | Append a rotation command to the 3d node.                                                                                                                                                                                        |
| [rotateEasingAt](#rotateEasingAt)           | Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.                                                                                                                                |
| [rotateX](#rotateX)                         | Append an X-axis rotation command to the 3d node.                                                                                                                                                                                |
| [rotateXEasingAt](#rotateXEasingAt)         | Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.                                                                                                                               |
| [rotateY](#rotateY)                         | Append a Y-axis rotation command to the 3d node.                                                                                                                                                                                 |
| [rotateYEasingAt](#rotateYEasingAt)         | Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.                                                                                                                               |
| [rotateZ](#rotateZ)                         | Append a Z-axis rotation command to the 3d node.                                                                                                                                                                                 |
| [rotateZEasingAt](#rotateZEasingAt)         | Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.                                                                                                                               |
| [rotationAt](#rotationAt)                   | Sample the 3d node's local rotation at a time.                                                                                                                                                                                   |
| [scale](#scale)                             | Append a uniform scale command to the 3d node.                                                                                                                                                                                   |
| [scaleAt](#scaleAt)                         | Sample the 3d node's local scale at a time.                                                                                                                                                                                      |
| [scaleEasingAt](#scaleEasingAt)             | Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.                                                                                                                                 |
| [scaleVec](#scaleVec)                       | Append a per-axis scale command to the 3d node.                                                                                                                                                                                  |
| [scaleVecEasingAt](#scaleVecEasingAt)       | Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.                                                                                                                              |
| [scaleX](#scaleX)                           | Append an X-axis scale command to the 3d node.                                                                                                                                                                                   |
| [scaleXEasingAt](#scaleXEasingAt)           | Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.                                                                                                                                |
| [scaleY](#scaleY)                           | Append a Y-axis scale command to the 3d node.                                                                                                                                                                                    |
| [scaleYEasingAt](#scaleYEasingAt)           | Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.                                                                                                                                |
| [scaleZ](#scaleZ)                           | Append a Z-axis scale command to the 3d node.                                                                                                                                                                                    |
| [scaleZEasingAt](#scaleZEasingAt)           | Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.                                                                                                                                |
| [setName](#setName)                         | Set the 3d node's display name.                                                                                                                                                                                                  |
| [startLoopGroup](#startLoopGroup)           | Start a loop command group on the 3d node.                                                                                                                                                                                       |
| [startTriggerGroup](#startTriggerGroup)     | Start a trigger command group on the 3d node.                                                                                                                                                                                    |
| [stateAt](#stateAt)                         | Sample the 3d node's transform and object state at a time.                                                                                                                                                                       |
| [worldDimensionsAt](#worldDimensionsAt)     | Sample the 3d node's world dimensions at a time.                                                                                                                                                                                 |
| [worldOpacityAt](#worldOpacityAt)           | Sample the 3d node's world opacity at a time.                                                                                                                                                                                    |
| [worldPositionAt](#worldPositionAt)         | Sample the 3d node's world position at a time.                                                                                                                                                                                   |
| [worldRotationAt](#worldRotationAt)         | Sample the 3d node's world rotation at a time.                                                                                                                                                                                   |
| [worldScaleAt](#worldScaleAt)               | Sample the 3d node's world scale at a time.                                                                                                                                                                                      |
| [worldZDepthAt](#worldZDepthAt)             | Sample the 3d node's world depth at a time.                                                                                                                                                                                      |
| [zDepthAt](#zDepthAt)                       | Sample the 3d node's local depth at a time.                                                                                                                                                                                      |

## additive {#additive}

Toggle additive blending on to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.additive(time);
const result = await node3d.additive(startTime, endTime);
```

```ts [WebAssembly]
const result = node3d.additive(options);
```

```csharp [C#]
var result = node3d.Additive(time);
var result = node3d.Additive(startTime, endTime);
```

```java [Java]
var result = node3d.additive(time);
var result = node3d.additive(startTime, endTime);
```

```python [Python]
result = node3d.additive(time)
result = node3d.additive(startTime, endTime)
```

```go [Go]
result, _, err := node3d.Additive(ctx, options.Node3dToggleCommandOptions{StartTime: startTime})
```

```rust [Rust]
let result = node3d.additive(Node3dToggleCommandOptions::new(start_time))?;
```

```cpp [C++]
auto result = node3d.additive(time);
auto result = node3d.additive(start_time, end_time);
```

:::

**Parameters** (the fields of `Node3dToggleCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                                                                           |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The time the toggle starts in milliseconds.                                           |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Toggle additive blending on to the 3d node.

## additiveEasingAt {#additiveEasingAt}

Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.additiveEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.additiveEasingAt(options);
```

```csharp [C#]
var result = node3d.AdditiveEasingAt(time);
```

```java [Java]
var result = node3d.additiveEasingAt(time);
```

```python [Python]
result = node3d.additive_easing_at(time)
```

```go [Go]
result, _, err := node3d.AdditiveEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.additive_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.additive_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.

## anchor {#anchor}

Append an anchor command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.anchor(time, anchor);
const result = await node3d.anchor(startTime, endTime, startAnchor, endAnchor);
const result = await node3d.anchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```ts [WebAssembly]
const result = node3d.anchor(options);
```

```csharp [C#]
var result = node3d.Anchor(time, anchor);
var result = node3d.Anchor(startTime, endTime, startAnchor, endAnchor);
var result = node3d.Anchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```java [Java]
var result = node3d.anchor(time, anchor);
var result = node3d.anchor(startTime, endTime, startAnchor, endAnchor);
var result = node3d.anchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```python [Python]
result = node3d.anchor(time, anchor)
result = node3d.anchor(startTime, endTime, startAnchor, endAnchor)
result = node3d.anchor(easing, startTime, endTime, startAnchor, endAnchor)
```

```go [Go]
result, _, err := node3d.Anchor(ctx, options.Node3dVectorCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.anchor(Node3dVectorCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.anchor(time, anchor);
auto result = node3d.anchor(start_time, end_time, start_anchor, end_anchor);
auto result = node3d.anchor(easing, start_time, end_time, start_anchor, end_anchor);
```

:::

**Parameters** (the fields of `Node3dVectorCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector3](/reference/sdk/models/v#Vector3)             |          | The ending vector value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector3](/reference/sdk/models/v#Vector3)             | yes      | The starting vector value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append an anchor command to the 3d node.

## anchorAt {#anchorAt}

Sample the 3d node's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.anchorAt(time);
```

```ts [WebAssembly]
const result = node3d.anchorAt(options);
```

```csharp [C#]
var result = node3d.AnchorAt(time);
```

```java [Java]
var result = node3d.anchorAt(time);
```

```python [Python]
result = node3d.anchor_at(time)
```

```go [Go]
result, _, err := node3d.AnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's local anchor at a time.

## anchorEasingAt {#anchorEasingAt}

Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.anchorEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.anchorEasingAt(options);
```

```csharp [C#]
var result = node3d.AnchorEasingAt(time);
```

```java [Java]
var result = node3d.anchorEasingAt(time);
```

```python [Python]
result = node3d.anchor_easing_at(time)
```

```go [Go]
result, _, err := node3d.AnchorEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.anchor_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.anchor_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.

## anchorX {#anchorX}

Append an X-axis anchor command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.anchorX(time, anchorX);
const result = await node3d.anchorX(startTime, endTime, startAnchorX, endAnchorX);
const result = await node3d.anchorX(easing, startTime, endTime, startAnchorX, endAnchorX);
```

```ts [WebAssembly]
const result = node3d.anchorX(options);
```

```csharp [C#]
var result = node3d.AnchorX(time, anchorX);
var result = node3d.AnchorX(startTime, endTime, startAnchorX, endAnchorX);
var result = node3d.AnchorX(easing, startTime, endTime, startAnchorX, endAnchorX);
```

```java [Java]
var result = node3d.anchorX(time, anchorX);
var result = node3d.anchorX(startTime, endTime, startAnchorX, endAnchorX);
var result = node3d.anchorX(easing, startTime, endTime, startAnchorX, endAnchorX);
```

```python [Python]
result = node3d.anchor_x(time, anchorX)
result = node3d.anchor_x(startTime, endTime, startAnchorX, endAnchorX)
result = node3d.anchor_x(easing, startTime, endTime, startAnchorX, endAnchorX)
```

```go [Go]
result, _, err := node3d.AnchorX(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.anchor_x(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.anchor_x(time, anchor_x);
auto result = node3d.anchor_x(start_time, end_time, start_anchor_x, end_anchor_x);
auto result = node3d.anchor_x(easing, start_time, end_time, start_anchor_x, end_anchor_x);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append an X-axis anchor command to the 3d node.

## anchorXEasingAt {#anchorXEasingAt}

Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.anchorXEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.anchorXEasingAt(options);
```

```csharp [C#]
var result = node3d.AnchorXEasingAt(time);
```

```java [Java]
var result = node3d.anchorXEasingAt(time);
```

```python [Python]
result = node3d.anchor_x_easing_at(time)
```

```go [Go]
result, _, err := node3d.AnchorXEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.anchor_x_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.anchor_x_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.

## anchorY {#anchorY}

Append a Y-axis anchor command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.anchorY(time, anchorY);
const result = await node3d.anchorY(startTime, endTime, startAnchorY, endAnchorY);
const result = await node3d.anchorY(easing, startTime, endTime, startAnchorY, endAnchorY);
```

```ts [WebAssembly]
const result = node3d.anchorY(options);
```

```csharp [C#]
var result = node3d.AnchorY(time, anchorY);
var result = node3d.AnchorY(startTime, endTime, startAnchorY, endAnchorY);
var result = node3d.AnchorY(easing, startTime, endTime, startAnchorY, endAnchorY);
```

```java [Java]
var result = node3d.anchorY(time, anchorY);
var result = node3d.anchorY(startTime, endTime, startAnchorY, endAnchorY);
var result = node3d.anchorY(easing, startTime, endTime, startAnchorY, endAnchorY);
```

```python [Python]
result = node3d.anchor_y(time, anchorY)
result = node3d.anchor_y(startTime, endTime, startAnchorY, endAnchorY)
result = node3d.anchor_y(easing, startTime, endTime, startAnchorY, endAnchorY)
```

```go [Go]
result, _, err := node3d.AnchorY(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.anchor_y(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.anchor_y(time, anchor_y);
auto result = node3d.anchor_y(start_time, end_time, start_anchor_y, end_anchor_y);
auto result = node3d.anchor_y(easing, start_time, end_time, start_anchor_y, end_anchor_y);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Y-axis anchor command to the 3d node.

## anchorYEasingAt {#anchorYEasingAt}

Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.anchorYEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.anchorYEasingAt(options);
```

```csharp [C#]
var result = node3d.AnchorYEasingAt(time);
```

```java [Java]
var result = node3d.anchorYEasingAt(time);
```

```python [Python]
result = node3d.anchor_y_easing_at(time)
```

```go [Go]
result, _, err := node3d.AnchorYEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.anchor_y_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.anchor_y_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.

## anchorZ {#anchorZ}

Append a Z-axis anchor command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.anchorZ(time, anchorZ);
const result = await node3d.anchorZ(startTime, endTime, startAnchorZ, endAnchorZ);
const result = await node3d.anchorZ(easing, startTime, endTime, startAnchorZ, endAnchorZ);
```

```ts [WebAssembly]
const result = node3d.anchorZ(options);
```

```csharp [C#]
var result = node3d.AnchorZ(time, anchorZ);
var result = node3d.AnchorZ(startTime, endTime, startAnchorZ, endAnchorZ);
var result = node3d.AnchorZ(easing, startTime, endTime, startAnchorZ, endAnchorZ);
```

```java [Java]
var result = node3d.anchorZ(time, anchorZ);
var result = node3d.anchorZ(startTime, endTime, startAnchorZ, endAnchorZ);
var result = node3d.anchorZ(easing, startTime, endTime, startAnchorZ, endAnchorZ);
```

```python [Python]
result = node3d.anchor_z(time, anchorZ)
result = node3d.anchor_z(startTime, endTime, startAnchorZ, endAnchorZ)
result = node3d.anchor_z(easing, startTime, endTime, startAnchorZ, endAnchorZ)
```

```go [Go]
result, _, err := node3d.AnchorZ(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.anchor_z(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.anchor_z(time, anchor_z);
auto result = node3d.anchor_z(start_time, end_time, start_anchor_z, end_anchor_z);
auto result = node3d.anchor_z(easing, start_time, end_time, start_anchor_z, end_anchor_z);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Z-axis anchor command to the 3d node.

## anchorZEasingAt {#anchorZEasingAt}

Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.anchorZEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.anchorZEasingAt(options);
```

```csharp [C#]
var result = node3d.AnchorZEasingAt(time);
```

```java [Java]
var result = node3d.anchorZEasingAt(time);
```

```python [Python]
result = node3d.anchor_z_easing_at(time)
```

```go [Go]
result, _, err := node3d.AnchorZEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.anchor_z_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.anchor_z_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.

## clearAllCommands {#clearAllCommands}

Remove all commands from the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.clearAllCommands();
const result = await node3d.clearAllCommands(cleanCut);
const result = await node3d.clearAllCommands(cleanCut, options);
```

```ts [WebAssembly]
const result = node3d.clearAllCommands(options);
```

```csharp [C#]
var result = node3d.ClearAllCommands();
var result = node3d.ClearAllCommands(cleanCut);
var result = node3d.ClearAllCommands(cleanCut, options);
```

```java [Java]
var result = node3d.clearAllCommands();
var result = node3d.clearAllCommands(cleanCut);
var result = node3d.clearAllCommands(cleanCut, options);
```

```python [Python]
result = node3d.clear_all_commands()
result = node3d.clear_all_commands(cleanCut)
result = node3d.clear_all_commands(cleanCut, options)
```

```go [Go]
result, _, err := node3d.ClearAllCommands(ctx, options.Node3dClearOptions{})
```

```rust [Rust]
let result = node3d.clear_all_commands(Node3dClearOptions::default())?;
```

```cpp [C++]
auto result = node3d.clear_all_commands();
auto result = node3d.clear_all_commands(clean_cut);
auto result = node3d.clear_all_commands(clean_cut, options);
```

:::

**Parameters** (the fields of `Node3dClearOptions`)

| Name                                                                                               | Type                                                                             | Required | Description                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ----------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether overlapping commands are trimmed. |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                               |          | The range start in milliseconds.          |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The optional command kind to clear.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                    | [Object3d](/reference/sdk/models/o#Object3d) \| `null`                           |          | The 3D object to update.                  |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                               |          | The range end in milliseconds.            |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Remove all commands from the 3d node.

## clearCommands {#clearCommands}

Clear matching commands from the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.clearCommands();
const result = await node3d.clearCommands(cleanCut);
const result = await node3d.clearCommands(cleanCut, options);
```

```ts [WebAssembly]
const result = node3d.clearCommands(options);
```

```csharp [C#]
var result = node3d.ClearCommands();
var result = node3d.ClearCommands(cleanCut);
var result = node3d.ClearCommands(cleanCut, options);
```

```java [Java]
var result = node3d.clearCommands();
var result = node3d.clearCommands(cleanCut);
var result = node3d.clearCommands(cleanCut, options);
```

```python [Python]
result = node3d.clear_commands()
result = node3d.clear_commands(cleanCut)
result = node3d.clear_commands(cleanCut, options)
```

```go [Go]
result, _, err := node3d.ClearCommands(ctx, options.Node3dClearOptions{})
```

```rust [Rust]
let result = node3d.clear_commands(Node3dClearOptions::default())?;
```

```cpp [C++]
auto result = node3d.clear_commands();
auto result = node3d.clear_commands(clean_cut);
auto result = node3d.clear_commands(clean_cut, options);
```

:::

**Parameters** (the fields of `Node3dClearOptions`)

| Name                                                                                               | Type                                                                             | Required | Description                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ----------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether overlapping commands are trimmed. |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                               |          | The range start in milliseconds.          |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The optional command kind to clear.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                    | [Object3d](/reference/sdk/models/o#Object3d) \| `null`                           |          | The 3D object to update.                  |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                               |          | The range end in milliseconds.            |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Clear matching commands from the 3d node.

## command {#command}

Append a transform command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.command(kind, time, value);
const result = await node3d.command(kind, startTime, endTime, startValue, endValue);
const result = await node3d.command(kind, easing, startTime, endTime, startValue, endValue);
const result = await node3d.command(
  kind,
  easing,
  startTime,
  endTime,
  startValue,
  endValue,
  options
);
```

```ts [WebAssembly]
const result = node3d.command(options);
```

```csharp [C#]
var result = node3d.Command(kind, time, value);
var result = node3d.Command(kind, startTime, endTime, startValue, endValue);
var result = node3d.Command(kind, easing, startTime, endTime, startValue, endValue);
var result = node3d.Command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```java [Java]
var result = node3d.command(kind, time, value);
var result = node3d.command(kind, startTime, endTime, startValue, endValue);
var result = node3d.command(kind, easing, startTime, endTime, startValue, endValue);
var result = node3d.command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```python [Python]
result = node3d.command(kind, time, value)
result = node3d.command(kind, startTime, endTime, startValue, endValue)
result = node3d.command(kind, easing, startTime, endTime, startValue, endValue)
result = node3d.command(kind, easing, startTime, endTime, startValue, endValue, options)
```

```go [Go]
result, _, err := node3d.Command(ctx, options.Node3dCommandOptions{})
```

```rust [Rust]
let result = node3d.command(Node3dCommandOptions::default())?;
```

```cpp [C++]
auto result = node3d.command(kind, time, value);
auto result = node3d.command(kind, start_time, end_time, start_value, end_value);
auto result = node3d.command(kind, easing, start_time, end_time, start_value, end_value);
auto result = node3d.command(kind, easing, start_time, end_time, start_value, end_value, options);
```

:::

**Parameters** (the fields of `Node3dCommandOptions`)

| Name                                                                                                  | Type                                                                   | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)                     |          | The easing function.                        |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The command's end value payload.            |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                               |          | The command end time in milliseconds.       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) |          | The command kind.                           |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null`                 |          | The 3D object to update.                    |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null`       |          | The parameter kind for a parameter command. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The command's start value payload.          |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                               |          | The command start time in milliseconds.     |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a transform command to the 3d node.

## commands {#commands}

Return the 3d node's commands, loops and triggers.

::: code-group

```ts [TypeScript]
const result = await node3d.commands();
```

```ts [WebAssembly]
const result = node3d.commands();
```

```csharp [C#]
var result = node3d.Commands();
```

```java [Java]
var result = node3d.commands();
```

```python [Python]
result = node3d.commands()
```

```go [Go]
result, _, err := node3d.Commands(ctx)
```

```rust [Rust]
let result = node3d.commands()?;
```

```cpp [C++]
auto result = node3d.commands();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect. |

**Returns** [SpriteCommandsResult](/reference/sdk/models/s#SpriteCommandsResult): Return the 3d node's commands, loops and triggers.

## commandStats {#commandStats}

Return command statistics for the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.commandStats();
```

```ts [WebAssembly]
const result = node3d.commandStats();
```

```csharp [C#]
var result = node3d.CommandStats();
```

```java [Java]
var result = node3d.commandStats();
```

```python [Python]
result = node3d.command_stats()
```

```go [Go]
result, _, err := node3d.CommandStats(ctx)
```

```rust [Rust]
let result = node3d.command_stats()?;
```

```cpp [C++]
auto result = node3d.command_stats();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect. |

**Returns** [SpriteCommandStats](/reference/sdk/models/s#SpriteCommandStats): Return command statistics for the 3d node.

## configure {#configure}

Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = await node3d.configure();
```

```ts [WebAssembly]
const result = node3d.configure();
```

```csharp [C#]
var result = node3d.Configure();
```

```java [Java]
var result = node3d.configure();
```

```python [Python]
result = node3d.configure()
```

```go [Go]
result, _, err := node3d.Configure(ctx)
```

```rust [Rust]
let result = node3d.configure()?;
```

```cpp [C++]
auto result = node3d.configure();
```

:::

**Returns** [Node3dInfo](/reference/sdk/models/n#Node3dInfo): Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dimensionsAt {#dimensionsAt}

Sample the 3d node's dimensions at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.dimensionsAt(time);
```

```ts [WebAssembly]
const result = node3d.dimensionsAt(options);
```

```csharp [C#]
var result = node3d.DimensionsAt(time);
```

```java [Java]
var result = node3d.dimensionsAt(time);
```

```python [Python]
result = node3d.dimensions_at(time)
```

```go [Go]
result, _, err := node3d.DimensionsAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.dimensions_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.dimensions_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's dimensions at a time.

## endGroup {#endGroup}

Close the most recent loop or trigger command group on the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.endGroup();
```

```ts [WebAssembly]
const result = node3d.endGroup();
```

```csharp [C#]
var result = node3d.EndGroup();
```

```java [Java]
var result = node3d.endGroup();
```

```python [Python]
result = node3d.end_group()
```

```go [Go]
result, _, err := node3d.EndGroup(ctx)
```

```rust [Rust]
let result = node3d.end_group()?;
```

```cpp [C++]
auto result = node3d.end_group();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Close the most recent loop or trigger command group on the 3d node.

## flipH {#flipH}

Toggle horizontal flipping on to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.flipH(time);
const result = await node3d.flipH(startTime, endTime);
```

```ts [WebAssembly]
const result = node3d.flipH(options);
```

```csharp [C#]
var result = node3d.FlipH(time);
var result = node3d.FlipH(startTime, endTime);
```

```java [Java]
var result = node3d.flipH(time);
var result = node3d.flipH(startTime, endTime);
```

```python [Python]
result = node3d.flip_h(time)
result = node3d.flip_h(startTime, endTime)
```

```go [Go]
result, _, err := node3d.FlipH(ctx, options.Node3dToggleCommandOptions{StartTime: startTime})
```

```rust [Rust]
let result = node3d.flip_h(Node3dToggleCommandOptions::new(start_time))?;
```

```cpp [C++]
auto result = node3d.flip_h(time);
auto result = node3d.flip_h(start_time, end_time);
```

:::

**Parameters** (the fields of `Node3dToggleCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                                                                           |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The time the toggle starts in milliseconds.                                           |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Toggle horizontal flipping on to the 3d node.

## flipHEasingAt {#flipHEasingAt}

Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.flipHEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.flipHEasingAt(options);
```

```csharp [C#]
var result = node3d.FlipHEasingAt(time);
```

```java [Java]
var result = node3d.flipHEasingAt(time);
```

```python [Python]
result = node3d.flip_h_easing_at(time)
```

```go [Go]
result, _, err := node3d.FlipHEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.flip_h_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.flip_h_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.

## flipV {#flipV}

Toggle vertical flipping on to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.flipV(time);
const result = await node3d.flipV(startTime, endTime);
```

```ts [WebAssembly]
const result = node3d.flipV(options);
```

```csharp [C#]
var result = node3d.FlipV(time);
var result = node3d.FlipV(startTime, endTime);
```

```java [Java]
var result = node3d.flipV(time);
var result = node3d.flipV(startTime, endTime);
```

```python [Python]
result = node3d.flip_v(time)
result = node3d.flip_v(startTime, endTime)
```

```go [Go]
result, _, err := node3d.FlipV(ctx, options.Node3dToggleCommandOptions{StartTime: startTime})
```

```rust [Rust]
let result = node3d.flip_v(Node3dToggleCommandOptions::new(start_time))?;
```

```cpp [C++]
auto result = node3d.flip_v(time);
auto result = node3d.flip_v(start_time, end_time);
```

:::

**Parameters** (the fields of `Node3dToggleCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                                                                           |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The time the toggle starts in milliseconds.                                           |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Toggle vertical flipping on to the 3d node.

## flipVEasingAt {#flipVEasingAt}

Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.flipVEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.flipVEasingAt(options);
```

```csharp [C#]
var result = node3d.FlipVEasingAt(time);
```

```java [Java]
var result = node3d.flipVEasingAt(time);
```

```python [Python]
result = node3d.flip_v_easing_at(time)
```

```go [Go]
result, _, err := node3d.FlipVEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.flip_v_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.flip_v_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.

## info {#info}

Return the 3d node's identity, hierarchy and transform information.

::: code-group

```ts [TypeScript]
const result = await node3d.info();
```

```ts [WebAssembly]
const result = node3d.info();
```

```csharp [C#]
var result = node3d.Info();
```

```java [Java]
var result = node3d.info();
```

```python [Python]
result = node3d.info()
```

```go [Go]
result, _, err := node3d.Info(ctx)
```

```rust [Rust]
let result = node3d.info()?;
```

```cpp [C++]
auto result = node3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Node3dInfo](/reference/sdk/models/n#Node3dInfo): Return the 3d node's identity, hierarchy and transform information.

## inScreenBounds {#inScreenBounds}

Check whether the 3d node's sampled bounds intersect the screen.

::: code-group

```ts [TypeScript]
const result = await node3d.inScreenBounds(time, size);
const result = await node3d.inScreenBounds(time, size, options);
```

```ts [WebAssembly]
const result = node3d.inScreenBounds(options);
```

```csharp [C#]
var result = node3d.InScreenBounds(time, size);
var result = node3d.InScreenBounds(time, size, options);
```

```java [Java]
var result = node3d.inScreenBounds(time, size);
var result = node3d.inScreenBounds(time, size, options);
```

```python [Python]
result = node3d.in_screen_bounds(time, size)
result = node3d.in_screen_bounds(time, size, options)
```

```go [Go]
result, _, err := node3d.InScreenBounds(ctx, options.Node3dBoundsOptions{Size: size, Time: time})
```

```rust [Rust]
let result = node3d.in_screen_bounds(Node3dBoundsOptions::new(size, time))?;
```

```cpp [C++]
auto result = node3d.in_screen_bounds(time, size);
auto result = node3d.in_screen_bounds(time, size, options);
```

:::

**Parameters** (the fields of `Node3dBoundsOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------- |
| `bounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bounds` (C#, Go)                                | [Box2](/reference/sdk/models/b#Box2) \| `null`       |          | A custom bounds rectangle.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                | [Object3d](/reference/sdk/models/o#Object3d)         | yes      | The 3D object to inspect.        |
| `originOffset` (TypeScript, WebAssembly, Java, Python) · `OriginOffset` (C#, Go) · `origin_offset` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | An additional origin offset.     |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | [Vector3](/reference/sdk/models/v#Vector3)           | yes      | The sprite size including depth. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number`                                             | yes      | The sample time in milliseconds. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Check whether the 3d node's sampled bounds intersect the screen.

## move {#move}

Append a move command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.move(time, position);
const result = await node3d.move(startTime, endTime, startPosition, endPosition);
const result = await node3d.move(easing, startTime, endTime, startPosition, endPosition);
```

```ts [WebAssembly]
const result = node3d.move(options);
```

```csharp [C#]
var result = node3d.Move(time, position);
var result = node3d.Move(startTime, endTime, startPosition, endPosition);
var result = node3d.Move(easing, startTime, endTime, startPosition, endPosition);
```

```java [Java]
var result = node3d.move(time, position);
var result = node3d.move(startTime, endTime, startPosition, endPosition);
var result = node3d.move(easing, startTime, endTime, startPosition, endPosition);
```

```python [Python]
result = node3d.move(time, position)
result = node3d.move(startTime, endTime, startPosition, endPosition)
result = node3d.move(easing, startTime, endTime, startPosition, endPosition)
```

```go [Go]
result, _, err := node3d.Move(ctx, options.Node3dVectorCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.move(Node3dVectorCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.move(time, position);
auto result = node3d.move(start_time, end_time, start_position, end_position);
auto result = node3d.move(easing, start_time, end_time, start_position, end_position);
```

:::

**Parameters** (the fields of `Node3dVectorCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector3](/reference/sdk/models/v#Vector3)             |          | The ending vector value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector3](/reference/sdk/models/v#Vector3)             | yes      | The starting vector value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a move command to the 3d node.

## moveEasingAt {#moveEasingAt}

Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.moveEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.moveEasingAt(options);
```

```csharp [C#]
var result = node3d.MoveEasingAt(time);
```

```java [Java]
var result = node3d.moveEasingAt(time);
```

```python [Python]
result = node3d.move_easing_at(time)
```

```go [Go]
result, _, err := node3d.MoveEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.move_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.move_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.

## moveX {#moveX}

Append a horizontal move command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.moveX(time, x);
const result = await node3d.moveX(startTime, endTime, startX, endX);
const result = await node3d.moveX(easing, startTime, endTime, startX, endX);
```

```ts [WebAssembly]
const result = node3d.moveX(options);
```

```csharp [C#]
var result = node3d.MoveX(time, x);
var result = node3d.MoveX(startTime, endTime, startX, endX);
var result = node3d.MoveX(easing, startTime, endTime, startX, endX);
```

```java [Java]
var result = node3d.moveX(time, x);
var result = node3d.moveX(startTime, endTime, startX, endX);
var result = node3d.moveX(easing, startTime, endTime, startX, endX);
```

```python [Python]
result = node3d.move_x(time, x)
result = node3d.move_x(startTime, endTime, startX, endX)
result = node3d.move_x(easing, startTime, endTime, startX, endX)
```

```go [Go]
result, _, err := node3d.MoveX(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.move_x(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.move_x(time, x);
auto result = node3d.move_x(start_time, end_time, start_x, end_x);
auto result = node3d.move_x(easing, start_time, end_time, start_x, end_x);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a horizontal move command to the 3d node.

## moveXEasingAt {#moveXEasingAt}

Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.moveXEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.moveXEasingAt(options);
```

```csharp [C#]
var result = node3d.MoveXEasingAt(time);
```

```java [Java]
var result = node3d.moveXEasingAt(time);
```

```python [Python]
result = node3d.move_x_easing_at(time)
```

```go [Go]
result, _, err := node3d.MoveXEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.move_x_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.move_x_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.

## moveY {#moveY}

Append a vertical move command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.moveY(time, y);
const result = await node3d.moveY(startTime, endTime, startY, endY);
const result = await node3d.moveY(easing, startTime, endTime, startY, endY);
```

```ts [WebAssembly]
const result = node3d.moveY(options);
```

```csharp [C#]
var result = node3d.MoveY(time, y);
var result = node3d.MoveY(startTime, endTime, startY, endY);
var result = node3d.MoveY(easing, startTime, endTime, startY, endY);
```

```java [Java]
var result = node3d.moveY(time, y);
var result = node3d.moveY(startTime, endTime, startY, endY);
var result = node3d.moveY(easing, startTime, endTime, startY, endY);
```

```python [Python]
result = node3d.move_y(time, y)
result = node3d.move_y(startTime, endTime, startY, endY)
result = node3d.move_y(easing, startTime, endTime, startY, endY)
```

```go [Go]
result, _, err := node3d.MoveY(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.move_y(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.move_y(time, y);
auto result = node3d.move_y(start_time, end_time, start_y, end_y);
auto result = node3d.move_y(easing, start_time, end_time, start_y, end_y);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a vertical move command to the 3d node.

## moveYEasingAt {#moveYEasingAt}

Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.moveYEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.moveYEasingAt(options);
```

```csharp [C#]
var result = node3d.MoveYEasingAt(time);
```

```java [Java]
var result = node3d.moveYEasingAt(time);
```

```python [Python]
result = node3d.move_y_easing_at(time)
```

```go [Go]
result, _, err := node3d.MoveYEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.move_y_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.move_y_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.

## moveZ {#moveZ}

Append a Z-axis move command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.moveZ(time, z);
const result = await node3d.moveZ(startTime, endTime, startZ, endZ);
const result = await node3d.moveZ(easing, startTime, endTime, startZ, endZ);
```

```ts [WebAssembly]
const result = node3d.moveZ(options);
```

```csharp [C#]
var result = node3d.MoveZ(time, z);
var result = node3d.MoveZ(startTime, endTime, startZ, endZ);
var result = node3d.MoveZ(easing, startTime, endTime, startZ, endZ);
```

```java [Java]
var result = node3d.moveZ(time, z);
var result = node3d.moveZ(startTime, endTime, startZ, endZ);
var result = node3d.moveZ(easing, startTime, endTime, startZ, endZ);
```

```python [Python]
result = node3d.move_z(time, z)
result = node3d.move_z(startTime, endTime, startZ, endZ)
result = node3d.move_z(easing, startTime, endTime, startZ, endZ)
```

```go [Go]
result, _, err := node3d.MoveZ(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.move_z(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.move_z(time, z);
auto result = node3d.move_z(start_time, end_time, start_z, end_z);
auto result = node3d.move_z(easing, start_time, end_time, start_z, end_z);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Z-axis move command to the 3d node.

## moveZEasingAt {#moveZEasingAt}

Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.moveZEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.moveZEasingAt(options);
```

```csharp [C#]
var result = node3d.MoveZEasingAt(time);
```

```java [Java]
var result = node3d.moveZEasingAt(time);
```

```python [Python]
result = node3d.move_z_easing_at(time)
```

```go [Go]
result, _, err := node3d.MoveZEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.move_z_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.move_z_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.

## orientation {#orientation}

Append a quaternion orientation command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.orientation(time, orientation);
const result = await node3d.orientation(startTime, endTime, startOrientation, endOrientation);
const result = await node3d.orientation(
  easing,
  startTime,
  endTime,
  startOrientation,
  endOrientation
);
const result = await node3d.orientation(
  easing,
  startTime,
  endTime,
  startOrientation,
  endOrientation,
  options
);
```

```ts [WebAssembly]
const result = node3d.orientation(options);
```

```csharp [C#]
var result = node3d.Orientation(time, orientation);
var result = node3d.Orientation(startTime, endTime, startOrientation, endOrientation);
var result = node3d.Orientation(easing, startTime, endTime, startOrientation, endOrientation);
var result = node3d.Orientation(easing, startTime, endTime, startOrientation, endOrientation, options);
```

```java [Java]
var result = node3d.orientation(time, orientation);
var result = node3d.orientation(startTime, endTime, startOrientation, endOrientation);
var result = node3d.orientation(easing, startTime, endTime, startOrientation, endOrientation);
var result = node3d.orientation(easing, startTime, endTime, startOrientation, endOrientation, options);
```

```python [Python]
result = node3d.orientation(time, orientation)
result = node3d.orientation(startTime, endTime, startOrientation, endOrientation)
result = node3d.orientation(easing, startTime, endTime, startOrientation, endOrientation)
result = node3d.orientation(easing, startTime, endTime, startOrientation, endOrientation, options)
```

```go [Go]
result, _, err := node3d.Orientation(ctx, options.Node3dOrientationOptions{})
```

```rust [Rust]
let result = node3d.orientation(Node3dOrientationOptions::default())?;
```

```cpp [C++]
auto result = node3d.orientation(time, orientation);
auto result = node3d.orientation(start_time, end_time, start_orientation, end_orientation);
auto result = node3d.orientation(easing, start_time, end_time, start_orientation, end_orientation);
auto result = node3d.orientation(easing, start_time, end_time, start_orientation, end_orientation, options);
```

:::

**Parameters** (the fields of `Node3dOrientationOptions`)

| Name                                                                                                     | Type                                                   | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------ |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                          | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                             |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                | [Vector4](/reference/sdk/models/v#Vector4)             |          | The ending orientation quaternion.               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)          | `number`                                               |          | The command end time in milliseconds.            |
| `lockedAxes` (TypeScript, WebAssembly, Java, Python) · `LockedAxes` (C#, Go) · `locked_axes` (Rust, C++) | [ChannelAxis](/reference/sdk/models/c#ChannelAxis)[]   |          | The axes locked during quaternion interpolation. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                          | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                            | [Vector4](/reference/sdk/models/v#Vector4)             |          | The starting orientation quaternion.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)    | `number`                                               |          | The command start time in milliseconds.          |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a quaternion orientation command to the 3d node.

## orientationAt {#orientationAt}

Sample the 3d node's orientation quaternion at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.orientationAt(time);
```

```ts [WebAssembly]
const result = node3d.orientationAt(options);
```

```csharp [C#]
var result = node3d.OrientationAt(time);
```

```java [Java]
var result = node3d.orientationAt(time);
```

```python [Python]
result = node3d.orientation_at(time)
```

```go [Go]
result, _, err := node3d.OrientationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.orientation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.orientation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Sample the 3d node's orientation quaternion at a time.

## orientationEasingAt {#orientationEasingAt}

Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.orientationEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.orientationEasingAt(options);
```

```csharp [C#]
var result = node3d.OrientationEasingAt(time);
```

```java [Java]
var result = node3d.orientationEasingAt(time);
```

```python [Python]
result = node3d.orientation_easing_at(time)
```

```go [Go]
result, _, err := node3d.OrientationEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.orientation_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.orientation_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.

## parameter {#parameter}

Append a parameter command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.parameter(time, parameter);
const result = await node3d.parameter(startTime, endTime, parameter);
const result = await node3d.parameter(easing, startTime, endTime, parameter);
```

```ts [WebAssembly]
const result = node3d.parameter(options);
```

```csharp [C#]
var result = node3d.Parameter(time, parameter);
var result = node3d.Parameter(startTime, endTime, parameter);
var result = node3d.Parameter(easing, startTime, endTime, parameter);
```

```java [Java]
var result = node3d.parameter(time, parameter);
var result = node3d.parameter(startTime, endTime, parameter);
var result = node3d.parameter(easing, startTime, endTime, parameter);
```

```python [Python]
result = node3d.parameter(time, parameter)
result = node3d.parameter(startTime, endTime, parameter)
result = node3d.parameter(easing, startTime, endTime, parameter)
```

```go [Go]
result, _, err := node3d.Parameter(ctx, options.Node3dParameterCommandOptions{StartTime: startTime})
```

```rust [Rust]
let result = node3d.parameter(Node3dParameterCommandOptions::new(start_time))?;
```

```cpp [C++]
auto result = node3d.parameter(time, parameter);
auto result = node3d.parameter(start_time, end_time, parameter);
auto result = node3d.parameter(easing, start_time, end_time, parameter);
```

:::

**Parameters** (the fields of `Node3dParameterCommandOptions`)

| Name                                                                                                  | Type                                                             | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)               |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                                         |          | The ending scalar amount.               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null`           |          | The 3D object to update.                |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null` |          | The parameter kind.                     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                                         |          | The starting scalar amount.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a parameter command to the 3d node.

## parameterEasingAt {#parameterEasingAt}

Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.parameterEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.parameterEasingAt(options);
```

```csharp [C#]
var result = node3d.ParameterEasingAt(time);
```

```java [Java]
var result = node3d.parameterEasingAt(time);
```

```python [Python]
result = node3d.parameter_easing_at(time)
```

```go [Go]
result, _, err := node3d.ParameterEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.parameter_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.parameter_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.

## positionAt {#positionAt}

Sample the 3d node's local position at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.positionAt(time);
```

```ts [WebAssembly]
const result = node3d.positionAt(options);
```

```csharp [C#]
var result = node3d.PositionAt(time);
```

```java [Java]
var result = node3d.positionAt(time);
```

```python [Python]
result = node3d.position_at(time)
```

```go [Go]
result, _, err := node3d.PositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's local position at a time.

## rotate {#rotate}

Append a rotation command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.rotate(time, rotation);
const result = await node3d.rotate(startTime, endTime, startRotation, endRotation);
const result = await node3d.rotate(easing, startTime, endTime, startRotation, endRotation);
```

```ts [WebAssembly]
const result = node3d.rotate(options);
```

```csharp [C#]
var result = node3d.Rotate(time, rotation);
var result = node3d.Rotate(startTime, endTime, startRotation, endRotation);
var result = node3d.Rotate(easing, startTime, endTime, startRotation, endRotation);
```

```java [Java]
var result = node3d.rotate(time, rotation);
var result = node3d.rotate(startTime, endTime, startRotation, endRotation);
var result = node3d.rotate(easing, startTime, endTime, startRotation, endRotation);
```

```python [Python]
result = node3d.rotate(time, rotation)
result = node3d.rotate(startTime, endTime, startRotation, endRotation)
result = node3d.rotate(easing, startTime, endTime, startRotation, endRotation)
```

```go [Go]
result, _, err := node3d.Rotate(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.rotate(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.rotate(time, rotation);
auto result = node3d.rotate(start_time, end_time, start_rotation, end_rotation);
auto result = node3d.rotate(easing, start_time, end_time, start_rotation, end_rotation);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a rotation command to the 3d node.

## rotateEasingAt {#rotateEasingAt}

Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.rotateEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.rotateEasingAt(options);
```

```csharp [C#]
var result = node3d.RotateEasingAt(time);
```

```java [Java]
var result = node3d.rotateEasingAt(time);
```

```python [Python]
result = node3d.rotate_easing_at(time)
```

```go [Go]
result, _, err := node3d.RotateEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.rotate_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.rotate_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.

## rotateX {#rotateX}

Append an X-axis rotation command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.rotateX(time, rotationX);
const result = await node3d.rotateX(startTime, endTime, startRotationX, endRotationX);
const result = await node3d.rotateX(easing, startTime, endTime, startRotationX, endRotationX);
```

```ts [WebAssembly]
const result = node3d.rotateX(options);
```

```csharp [C#]
var result = node3d.RotateX(time, rotationX);
var result = node3d.RotateX(startTime, endTime, startRotationX, endRotationX);
var result = node3d.RotateX(easing, startTime, endTime, startRotationX, endRotationX);
```

```java [Java]
var result = node3d.rotateX(time, rotationX);
var result = node3d.rotateX(startTime, endTime, startRotationX, endRotationX);
var result = node3d.rotateX(easing, startTime, endTime, startRotationX, endRotationX);
```

```python [Python]
result = node3d.rotate_x(time, rotationX)
result = node3d.rotate_x(startTime, endTime, startRotationX, endRotationX)
result = node3d.rotate_x(easing, startTime, endTime, startRotationX, endRotationX)
```

```go [Go]
result, _, err := node3d.RotateX(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.rotate_x(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.rotate_x(time, rotation_x);
auto result = node3d.rotate_x(start_time, end_time, start_rotation_x, end_rotation_x);
auto result = node3d.rotate_x(easing, start_time, end_time, start_rotation_x, end_rotation_x);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append an X-axis rotation command to the 3d node.

## rotateXEasingAt {#rotateXEasingAt}

Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.rotateXEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.rotateXEasingAt(options);
```

```csharp [C#]
var result = node3d.RotateXEasingAt(time);
```

```java [Java]
var result = node3d.rotateXEasingAt(time);
```

```python [Python]
result = node3d.rotate_x_easing_at(time)
```

```go [Go]
result, _, err := node3d.RotateXEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.rotate_x_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.rotate_x_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.

## rotateY {#rotateY}

Append a Y-axis rotation command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.rotateY(time, rotationY);
const result = await node3d.rotateY(startTime, endTime, startRotationY, endRotationY);
const result = await node3d.rotateY(easing, startTime, endTime, startRotationY, endRotationY);
```

```ts [WebAssembly]
const result = node3d.rotateY(options);
```

```csharp [C#]
var result = node3d.RotateY(time, rotationY);
var result = node3d.RotateY(startTime, endTime, startRotationY, endRotationY);
var result = node3d.RotateY(easing, startTime, endTime, startRotationY, endRotationY);
```

```java [Java]
var result = node3d.rotateY(time, rotationY);
var result = node3d.rotateY(startTime, endTime, startRotationY, endRotationY);
var result = node3d.rotateY(easing, startTime, endTime, startRotationY, endRotationY);
```

```python [Python]
result = node3d.rotate_y(time, rotationY)
result = node3d.rotate_y(startTime, endTime, startRotationY, endRotationY)
result = node3d.rotate_y(easing, startTime, endTime, startRotationY, endRotationY)
```

```go [Go]
result, _, err := node3d.RotateY(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.rotate_y(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.rotate_y(time, rotation_y);
auto result = node3d.rotate_y(start_time, end_time, start_rotation_y, end_rotation_y);
auto result = node3d.rotate_y(easing, start_time, end_time, start_rotation_y, end_rotation_y);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Y-axis rotation command to the 3d node.

## rotateYEasingAt {#rotateYEasingAt}

Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.rotateYEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.rotateYEasingAt(options);
```

```csharp [C#]
var result = node3d.RotateYEasingAt(time);
```

```java [Java]
var result = node3d.rotateYEasingAt(time);
```

```python [Python]
result = node3d.rotate_y_easing_at(time)
```

```go [Go]
result, _, err := node3d.RotateYEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.rotate_y_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.rotate_y_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.

## rotateZ {#rotateZ}

Append a Z-axis rotation command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.rotateZ(time, rotationZ);
const result = await node3d.rotateZ(startTime, endTime, startRotationZ, endRotationZ);
const result = await node3d.rotateZ(easing, startTime, endTime, startRotationZ, endRotationZ);
```

```ts [WebAssembly]
const result = node3d.rotateZ(options);
```

```csharp [C#]
var result = node3d.RotateZ(time, rotationZ);
var result = node3d.RotateZ(startTime, endTime, startRotationZ, endRotationZ);
var result = node3d.RotateZ(easing, startTime, endTime, startRotationZ, endRotationZ);
```

```java [Java]
var result = node3d.rotateZ(time, rotationZ);
var result = node3d.rotateZ(startTime, endTime, startRotationZ, endRotationZ);
var result = node3d.rotateZ(easing, startTime, endTime, startRotationZ, endRotationZ);
```

```python [Python]
result = node3d.rotate_z(time, rotationZ)
result = node3d.rotate_z(startTime, endTime, startRotationZ, endRotationZ)
result = node3d.rotate_z(easing, startTime, endTime, startRotationZ, endRotationZ)
```

```go [Go]
result, _, err := node3d.RotateZ(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.rotate_z(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.rotate_z(time, rotation_z);
auto result = node3d.rotate_z(start_time, end_time, start_rotation_z, end_rotation_z);
auto result = node3d.rotate_z(easing, start_time, end_time, start_rotation_z, end_rotation_z);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Z-axis rotation command to the 3d node.

## rotateZEasingAt {#rotateZEasingAt}

Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.rotateZEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.rotateZEasingAt(options);
```

```csharp [C#]
var result = node3d.RotateZEasingAt(time);
```

```java [Java]
var result = node3d.rotateZEasingAt(time);
```

```python [Python]
result = node3d.rotate_z_easing_at(time)
```

```go [Go]
result, _, err := node3d.RotateZEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.rotate_z_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.rotate_z_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.

## rotationAt {#rotationAt}

Sample the 3d node's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.rotationAt(time);
```

```ts [WebAssembly]
const result = node3d.rotationAt(options);
```

```csharp [C#]
var result = node3d.RotationAt(time);
```

```java [Java]
var result = node3d.rotationAt(time);
```

```python [Python]
result = node3d.rotation_at(time)
```

```go [Go]
result, _, err := node3d.RotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's local rotation at a time.

## scale {#scale}

Append a uniform scale command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.scale(time, scale);
const result = await node3d.scale(startTime, endTime, startScale, endScale);
const result = await node3d.scale(easing, startTime, endTime, startScale, endScale);
```

```ts [WebAssembly]
const result = node3d.scale(options);
```

```csharp [C#]
var result = node3d.Scale(time, scale);
var result = node3d.Scale(startTime, endTime, startScale, endScale);
var result = node3d.Scale(easing, startTime, endTime, startScale, endScale);
```

```java [Java]
var result = node3d.scale(time, scale);
var result = node3d.scale(startTime, endTime, startScale, endScale);
var result = node3d.scale(easing, startTime, endTime, startScale, endScale);
```

```python [Python]
result = node3d.scale(time, scale)
result = node3d.scale(startTime, endTime, startScale, endScale)
result = node3d.scale(easing, startTime, endTime, startScale, endScale)
```

```go [Go]
result, _, err := node3d.Scale(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.scale(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.scale(time, scale);
auto result = node3d.scale(start_time, end_time, start_scale, end_scale);
auto result = node3d.scale(easing, start_time, end_time, start_scale, end_scale);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a uniform scale command to the 3d node.

## scaleAt {#scaleAt}

Sample the 3d node's local scale at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleAt(time);
```

```ts [WebAssembly]
const result = node3d.scaleAt(options);
```

```csharp [C#]
var result = node3d.ScaleAt(time);
```

```java [Java]
var result = node3d.scaleAt(time);
```

```python [Python]
result = node3d.scale_at(time)
```

```go [Go]
result, _, err := node3d.ScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's local scale at a time.

## scaleEasingAt {#scaleEasingAt}

Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.scaleEasingAt(options);
```

```csharp [C#]
var result = node3d.ScaleEasingAt(time);
```

```java [Java]
var result = node3d.scaleEasingAt(time);
```

```python [Python]
result = node3d.scale_easing_at(time)
```

```go [Go]
result, _, err := node3d.ScaleEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.scale_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.scale_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.

## scaleVec {#scaleVec}

Append a per-axis scale command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleVec(time, scale);
const result = await node3d.scaleVec(startTime, endTime, startScale, endScale);
const result = await node3d.scaleVec(easing, startTime, endTime, startScale, endScale);
```

```ts [WebAssembly]
const result = node3d.scaleVec(options);
```

```csharp [C#]
var result = node3d.ScaleVec(time, scale);
var result = node3d.ScaleVec(startTime, endTime, startScale, endScale);
var result = node3d.ScaleVec(easing, startTime, endTime, startScale, endScale);
```

```java [Java]
var result = node3d.scaleVec(time, scale);
var result = node3d.scaleVec(startTime, endTime, startScale, endScale);
var result = node3d.scaleVec(easing, startTime, endTime, startScale, endScale);
```

```python [Python]
result = node3d.scale_vec(time, scale)
result = node3d.scale_vec(startTime, endTime, startScale, endScale)
result = node3d.scale_vec(easing, startTime, endTime, startScale, endScale)
```

```go [Go]
result, _, err := node3d.ScaleVec(ctx, options.Node3dVectorCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.scale_vec(Node3dVectorCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.scale_vec(time, scale);
auto result = node3d.scale_vec(start_time, end_time, start_scale, end_scale);
auto result = node3d.scale_vec(easing, start_time, end_time, start_scale, end_scale);
```

:::

**Parameters** (the fields of `Node3dVectorCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector3](/reference/sdk/models/v#Vector3)             |          | The ending vector value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector3](/reference/sdk/models/v#Vector3)             | yes      | The starting vector value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a per-axis scale command to the 3d node.

## scaleVecEasingAt {#scaleVecEasingAt}

Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleVecEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.scaleVecEasingAt(options);
```

```csharp [C#]
var result = node3d.ScaleVecEasingAt(time);
```

```java [Java]
var result = node3d.scaleVecEasingAt(time);
```

```python [Python]
result = node3d.scale_vec_easing_at(time)
```

```go [Go]
result, _, err := node3d.ScaleVecEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.scale_vec_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.scale_vec_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.

## scaleX {#scaleX}

Append an X-axis scale command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleX(time, scaleX);
const result = await node3d.scaleX(startTime, endTime, startScaleX, endScaleX);
const result = await node3d.scaleX(easing, startTime, endTime, startScaleX, endScaleX);
```

```ts [WebAssembly]
const result = node3d.scaleX(options);
```

```csharp [C#]
var result = node3d.ScaleX(time, scaleX);
var result = node3d.ScaleX(startTime, endTime, startScaleX, endScaleX);
var result = node3d.ScaleX(easing, startTime, endTime, startScaleX, endScaleX);
```

```java [Java]
var result = node3d.scaleX(time, scaleX);
var result = node3d.scaleX(startTime, endTime, startScaleX, endScaleX);
var result = node3d.scaleX(easing, startTime, endTime, startScaleX, endScaleX);
```

```python [Python]
result = node3d.scale_x(time, scaleX)
result = node3d.scale_x(startTime, endTime, startScaleX, endScaleX)
result = node3d.scale_x(easing, startTime, endTime, startScaleX, endScaleX)
```

```go [Go]
result, _, err := node3d.ScaleX(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.scale_x(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.scale_x(time, scale_x);
auto result = node3d.scale_x(start_time, end_time, start_scale_x, end_scale_x);
auto result = node3d.scale_x(easing, start_time, end_time, start_scale_x, end_scale_x);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append an X-axis scale command to the 3d node.

## scaleXEasingAt {#scaleXEasingAt}

Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleXEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.scaleXEasingAt(options);
```

```csharp [C#]
var result = node3d.ScaleXEasingAt(time);
```

```java [Java]
var result = node3d.scaleXEasingAt(time);
```

```python [Python]
result = node3d.scale_x_easing_at(time)
```

```go [Go]
result, _, err := node3d.ScaleXEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.scale_x_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.scale_x_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.

## scaleY {#scaleY}

Append a Y-axis scale command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleY(time, scaleY);
const result = await node3d.scaleY(startTime, endTime, startScaleY, endScaleY);
const result = await node3d.scaleY(easing, startTime, endTime, startScaleY, endScaleY);
```

```ts [WebAssembly]
const result = node3d.scaleY(options);
```

```csharp [C#]
var result = node3d.ScaleY(time, scaleY);
var result = node3d.ScaleY(startTime, endTime, startScaleY, endScaleY);
var result = node3d.ScaleY(easing, startTime, endTime, startScaleY, endScaleY);
```

```java [Java]
var result = node3d.scaleY(time, scaleY);
var result = node3d.scaleY(startTime, endTime, startScaleY, endScaleY);
var result = node3d.scaleY(easing, startTime, endTime, startScaleY, endScaleY);
```

```python [Python]
result = node3d.scale_y(time, scaleY)
result = node3d.scale_y(startTime, endTime, startScaleY, endScaleY)
result = node3d.scale_y(easing, startTime, endTime, startScaleY, endScaleY)
```

```go [Go]
result, _, err := node3d.ScaleY(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.scale_y(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.scale_y(time, scale_y);
auto result = node3d.scale_y(start_time, end_time, start_scale_y, end_scale_y);
auto result = node3d.scale_y(easing, start_time, end_time, start_scale_y, end_scale_y);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Y-axis scale command to the 3d node.

## scaleYEasingAt {#scaleYEasingAt}

Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleYEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.scaleYEasingAt(options);
```

```csharp [C#]
var result = node3d.ScaleYEasingAt(time);
```

```java [Java]
var result = node3d.scaleYEasingAt(time);
```

```python [Python]
result = node3d.scale_y_easing_at(time)
```

```go [Go]
result, _, err := node3d.ScaleYEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.scale_y_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.scale_y_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.

## scaleZ {#scaleZ}

Append a Z-axis scale command to the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleZ(time, scaleZ);
const result = await node3d.scaleZ(startTime, endTime, startScaleZ, endScaleZ);
const result = await node3d.scaleZ(easing, startTime, endTime, startScaleZ, endScaleZ);
```

```ts [WebAssembly]
const result = node3d.scaleZ(options);
```

```csharp [C#]
var result = node3d.ScaleZ(time, scaleZ);
var result = node3d.ScaleZ(startTime, endTime, startScaleZ, endScaleZ);
var result = node3d.ScaleZ(easing, startTime, endTime, startScaleZ, endScaleZ);
```

```java [Java]
var result = node3d.scaleZ(time, scaleZ);
var result = node3d.scaleZ(startTime, endTime, startScaleZ, endScaleZ);
var result = node3d.scaleZ(easing, startTime, endTime, startScaleZ, endScaleZ);
```

```python [Python]
result = node3d.scale_z(time, scaleZ)
result = node3d.scale_z(startTime, endTime, startScaleZ, endScaleZ)
result = node3d.scale_z(easing, startTime, endTime, startScaleZ, endScaleZ)
```

```go [Go]
result, _, err := node3d.ScaleZ(ctx, options.Node3dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node3d.scale_z(Node3dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node3d.scale_z(time, scale_z);
auto result = node3d.scale_z(start_time, end_time, start_scale_z, end_scale_z);
auto result = node3d.scale_z(easing, start_time, end_time, start_scale_z, end_scale_z);
```

:::

**Parameters** (the fields of `Node3dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Z-axis scale command to the 3d node.

## scaleZEasingAt {#scaleZEasingAt}

Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.scaleZEasingAt(time);
```

```ts [WebAssembly]
const result = node3d.scaleZEasingAt(options);
```

```csharp [C#]
var result = node3d.ScaleZEasingAt(time);
```

```java [Java]
var result = node3d.scaleZEasingAt(time);
```

```python [Python]
result = node3d.scale_z_easing_at(time)
```

```go [Go]
result, _, err := node3d.ScaleZEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.scale_z_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.scale_z_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.

## setName {#setName}

Set the 3d node's display name.

::: code-group

```ts [TypeScript]
const result = await node3d.setName();
const result = await node3d.setName(name);
```

```ts [WebAssembly]
const result = node3d.setName(options);
```

```csharp [C#]
var result = node3d.SetName();
var result = node3d.SetName(name);
```

```java [Java]
var result = node3d.setName();
var result = node3d.setName(name);
```

```python [Python]
result = node3d.set_name()
result = node3d.set_name(name)
```

```go [Go]
result, _, err := node3d.SetName(ctx, options.Node3dNameOptions{})
```

```rust [Rust]
let result = node3d.set_name(Node3dNameOptions::default())?;
```

```cpp [C++]
auto result = node3d.set_name();
auto result = node3d.set_name(name);
```

:::

**Parameters** (the fields of `Node3dNameOptions`)

| Name                                                                            | Type                                                   | Required | Description              |
| ------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------ |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)     | `string`                                               |          | The new display name.    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Set the 3d node's display name.

## startLoopGroup {#startLoopGroup}

Start a loop command group on the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.startLoopGroup();
const result = await node3d.startLoopGroup(count);
const result = await node3d.startLoopGroup(count, options);
```

```ts [WebAssembly]
const result = node3d.startLoopGroup(options);
```

```csharp [C#]
var result = node3d.StartLoopGroup();
var result = node3d.StartLoopGroup(count);
var result = node3d.StartLoopGroup(count, options);
```

```java [Java]
var result = node3d.startLoopGroup();
var result = node3d.startLoopGroup(count);
var result = node3d.startLoopGroup(count, options);
```

```python [Python]
result = node3d.start_loop_group()
result = node3d.start_loop_group(count)
result = node3d.start_loop_group(count, options)
```

```go [Go]
result, _, err := node3d.StartLoopGroup(ctx, options.Node3dLoopOptions{})
```

```rust [Rust]
let result = node3d.start_loop_group(Node3dLoopOptions::default())?;
```

```cpp [C++]
auto result = node3d.start_loop_group();
auto result = node3d.start_loop_group(count);
auto result = node3d.start_loop_group(count, options);
```

:::

**Parameters** (the fields of `Node3dLoopOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                          |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------ |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `number`                                               |          | The number of iterations.            |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The loop start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Start a loop command group on the 3d node.

## startTriggerGroup {#startTriggerGroup}

Start a trigger command group on the 3d node.

::: code-group

```ts [TypeScript]
const result = await node3d.startTriggerGroup();
const result = await node3d.startTriggerGroup(endTime);
const result = await node3d.startTriggerGroup(endTime, options);
```

```ts [WebAssembly]
const result = node3d.startTriggerGroup(options);
```

```csharp [C#]
var result = node3d.StartTriggerGroup();
var result = node3d.StartTriggerGroup(endTime);
var result = node3d.StartTriggerGroup(endTime, options);
```

```java [Java]
var result = node3d.startTriggerGroup();
var result = node3d.startTriggerGroup(endTime);
var result = node3d.startTriggerGroup(endTime, options);
```

```python [Python]
result = node3d.start_trigger_group()
result = node3d.start_trigger_group(endTime)
result = node3d.start_trigger_group(endTime, options)
```

```go [Go]
result, _, err := node3d.StartTriggerGroup(ctx, options.Node3dTriggerOptions{})
```

```rust [Rust]
let result = node3d.start_trigger_group(Node3dTriggerOptions::default())?;
```

```cpp [C++]
auto result = node3d.start_trigger_group();
auto result = node3d.start_trigger_group(end_time);
auto result = node3d.start_trigger_group(end_time, options);
```

:::

**Parameters** (the fields of `Node3dTriggerOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The trigger end time in milliseconds.   |
| `group` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Group` (C#, Go)                         | `integer`                                              |          | The trigger group index.                |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string`                                               |          | The trigger name.                       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The trigger start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Start a trigger command group on the 3d node.

## stateAt {#stateAt}

Sample the 3d node's transform and object state at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.stateAt(time);
```

```ts [WebAssembly]
const result = node3d.stateAt(options);
```

```csharp [C#]
var result = node3d.StateAt(time);
```

```java [Java]
var result = node3d.stateAt(time);
```

```python [Python]
result = node3d.state_at(time)
```

```go [Go]
result, _, err := node3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = node3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Node3dState](/reference/sdk/models/n#Node3dState): Sample the 3d node's transform and object state at a time.

## worldDimensionsAt {#worldDimensionsAt}

Sample the 3d node's world dimensions at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.worldDimensionsAt(time);
```

```ts [WebAssembly]
const result = node3d.worldDimensionsAt(options);
```

```csharp [C#]
var result = node3d.WorldDimensionsAt(time);
```

```java [Java]
var result = node3d.worldDimensionsAt(time);
```

```python [Python]
result = node3d.world_dimensions_at(time)
```

```go [Go]
result, _, err := node3d.WorldDimensionsAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.world_dimensions_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.world_dimensions_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's world dimensions at a time.

## worldOpacityAt {#worldOpacityAt}

Sample the 3d node's world opacity at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.worldOpacityAt(time);
```

```ts [WebAssembly]
const result = node3d.worldOpacityAt(options);
```

```csharp [C#]
var result = node3d.WorldOpacityAt(time);
```

```java [Java]
var result = node3d.worldOpacityAt(time);
```

```python [Python]
result = node3d.world_opacity_at(time)
```

```go [Go]
result, _, err := node3d.WorldOpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.world_opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.world_opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d node's world opacity at a time.

## worldPositionAt {#worldPositionAt}

Sample the 3d node's world position at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = node3d.worldPositionAt(options);
```

```csharp [C#]
var result = node3d.WorldPositionAt(time);
```

```java [Java]
var result = node3d.worldPositionAt(time);
```

```python [Python]
result = node3d.world_position_at(time)
```

```go [Go]
result, _, err := node3d.WorldPositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.world_position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.world_position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 3d node's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = node3d.worldRotationAt(options);
```

```csharp [C#]
var result = node3d.WorldRotationAt(time);
```

```java [Java]
var result = node3d.worldRotationAt(time);
```

```python [Python]
result = node3d.world_rotation_at(time)
```

```go [Go]
result, _, err := node3d.WorldRotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.world_rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's world rotation at a time.

## worldScaleAt {#worldScaleAt}

Sample the 3d node's world scale at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.worldScaleAt(time);
```

```ts [WebAssembly]
const result = node3d.worldScaleAt(options);
```

```csharp [C#]
var result = node3d.WorldScaleAt(time);
```

```java [Java]
var result = node3d.worldScaleAt(time);
```

```python [Python]
result = node3d.world_scale_at(time)
```

```go [Go]
result, _, err := node3d.WorldScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.world_scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.world_scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d node's world scale at a time.

## worldZDepthAt {#worldZDepthAt}

Sample the 3d node's world depth at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.worldZDepthAt(time);
```

```ts [WebAssembly]
const result = node3d.worldZDepthAt(options);
```

```csharp [C#]
var result = node3d.WorldZDepthAt(time);
```

```java [Java]
var result = node3d.worldZDepthAt(time);
```

```python [Python]
result = node3d.world_z_depth_at(time)
```

```go [Go]
result, _, err := node3d.WorldZDepthAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.world_z_depth_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.world_z_depth_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d node's world depth at a time.

## zDepthAt {#zDepthAt}

Sample the 3d node's local depth at a time.

::: code-group

```ts [TypeScript]
const result = await node3d.zDepthAt(time);
```

```ts [WebAssembly]
const result = node3d.zDepthAt(options);
```

```csharp [C#]
var result = node3d.ZDepthAt(time);
```

```java [Java]
var result = node3d.zDepthAt(time);
```

```python [Python]
result = node3d.z_depth_at(time)
```

```go [Go]
result, _, err := node3d.ZDepthAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = node3d.z_depth_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node3d.z_depth_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d node's local depth at a time.
