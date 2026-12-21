---
title: Node2d
outline: [2]
---

# Node2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                                      | Summary                                                                                                                                                                                                                          |
| ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [additive](#additive)                       | Toggle additive blending on to the 2d node.                                                                                                                                                                                      |
| [additiveEasingAt](#additiveEasingAt)       | Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.                                                                                                                              |
| [anchor](#anchor)                           | Append an anchor command to the 2d node.                                                                                                                                                                                         |
| [anchorAt](#anchorAt)                       | Sample the 2d node's local anchor at a time.                                                                                                                                                                                     |
| [anchorEasingAt](#anchorEasingAt)           | Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.                                                                                                                                |
| [anchorX](#anchorX)                         | Append an X-axis anchor command to the 2d node.                                                                                                                                                                                  |
| [anchorXEasingAt](#anchorXEasingAt)         | Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.                                                                                                                               |
| [anchorY](#anchorY)                         | Append a Y-axis anchor command to the 2d node.                                                                                                                                                                                   |
| [anchorYEasingAt](#anchorYEasingAt)         | Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.                                                                                                                               |
| [clearAllCommands](#clearAllCommands)       | Remove all commands from the 2d node.                                                                                                                                                                                            |
| [clearCommands](#clearCommands)             | Clear matching commands from the 2d node.                                                                                                                                                                                        |
| [command](#command)                         | Append a transform command to the 2d node.                                                                                                                                                                                       |
| [commands](#commands)                       | Return the 2d node's commands, loops and triggers.                                                                                                                                                                               |
| [commandStats](#commandStats)               | Return command statistics for the 2d node.                                                                                                                                                                                       |
| [configure](#configure)                     | Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [endGroup](#endGroup)                       | Close the most recent loop or trigger command group on the 2d node.                                                                                                                                                              |
| [flipH](#flipH)                             | Toggle horizontal flipping on to the 2d node.                                                                                                                                                                                    |
| [flipHEasingAt](#flipHEasingAt)             | Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.                                                                                                                                 |
| [flipV](#flipV)                             | Toggle vertical flipping on to the 2d node.                                                                                                                                                                                      |
| [flipVEasingAt](#flipVEasingAt)             | Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.                                                                                                                                 |
| [info](#info)                               | Return the 2d node's identity, hierarchy and transform information.                                                                                                                                                              |
| [inScreenBounds](#inScreenBounds)           | Check whether the 2d node's sampled bounds intersect the screen.                                                                                                                                                                 |
| [move](#move)                               | Append a move command to the 2d node.                                                                                                                                                                                            |
| [moveEasingAt](#moveEasingAt)               | Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.                                                                                                                                  |
| [moveX](#moveX)                             | Append a horizontal move command to the 2d node.                                                                                                                                                                                 |
| [moveXEasingAt](#moveXEasingAt)             | Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.                                                                                                                                 |
| [moveY](#moveY)                             | Append a vertical move command to the 2d node.                                                                                                                                                                                   |
| [moveYEasingAt](#moveYEasingAt)             | Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.                                                                                                                                 |
| [orientation](#orientation)                 | Append a quaternion orientation command to the 2d node.                                                                                                                                                                          |
| [orientationAt](#orientationAt)             | Sample the 2d node's orientation quaternion at a time.                                                                                                                                                                           |
| [orientationEasingAt](#orientationEasingAt) | Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.                                                                                                                           |
| [parameter](#parameter)                     | Append a parameter command to the 2d node.                                                                                                                                                                                       |
| [parameterEasingAt](#parameterEasingAt)     | Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.                                                                                                                             |
| [positionAt](#positionAt)                   | Sample the 2d node's local position at a time.                                                                                                                                                                                   |
| [rotate](#rotate)                           | Append a rotation command to the 2d node.                                                                                                                                                                                        |
| [rotateEasingAt](#rotateEasingAt)           | Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.                                                                                                                                |
| [rotateX](#rotateX)                         | Append an X-axis rotation command to the 2d node.                                                                                                                                                                                |
| [rotateXEasingAt](#rotateXEasingAt)         | Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.                                                                                                                               |
| [rotateY](#rotateY)                         | Append a Y-axis rotation command to the 2d node.                                                                                                                                                                                 |
| [rotateYEasingAt](#rotateYEasingAt)         | Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.                                                                                                                               |
| [rotationAt](#rotationAt)                   | Sample the 2d node's local rotation at a time.                                                                                                                                                                                   |
| [scale](#scale)                             | Append a uniform scale command to the 2d node.                                                                                                                                                                                   |
| [scaleAt](#scaleAt)                         | Sample the 2d node's local scale at a time.                                                                                                                                                                                      |
| [scaleEasingAt](#scaleEasingAt)             | Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.                                                                                                                                 |
| [scaleVec](#scaleVec)                       | Append a per-axis scale command to the 2d node.                                                                                                                                                                                  |
| [scaleVecEasingAt](#scaleVecEasingAt)       | Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.                                                                                                                              |
| [scaleX](#scaleX)                           | Append an X-axis scale command to the 2d node.                                                                                                                                                                                   |
| [scaleXEasingAt](#scaleXEasingAt)           | Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.                                                                                                                                |
| [scaleY](#scaleY)                           | Append a Y-axis scale command to the 2d node.                                                                                                                                                                                    |
| [scaleYEasingAt](#scaleYEasingAt)           | Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.                                                                                                                                |
| [setName](#setName)                         | Set the 2d node's display name.                                                                                                                                                                                                  |
| [startLoopGroup](#startLoopGroup)           | Start a loop command group on the 2d node.                                                                                                                                                                                       |
| [startTriggerGroup](#startTriggerGroup)     | Start a trigger command group on the 2d node.                                                                                                                                                                                    |
| [stateAt](#stateAt)                         | Sample the 2d node's transform and object state at a time.                                                                                                                                                                       |
| [worldOpacityAt](#worldOpacityAt)           | Sample the 2d node's world opacity at a time.                                                                                                                                                                                    |
| [worldPositionAt](#worldPositionAt)         | Sample the 2d node's world position at a time.                                                                                                                                                                                   |
| [worldRotationAt](#worldRotationAt)         | Sample the 2d node's world rotation at a time.                                                                                                                                                                                   |
| [worldScaleAt](#worldScaleAt)               | Sample the 2d node's world scale at a time.                                                                                                                                                                                      |

## additive {#additive}

Toggle additive blending on to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.additive(time);
const result = await node2d.additive(startTime, endTime);
```

```ts [WebAssembly]
const result = node2d.additive(options);
```

```csharp [C#]
var result = node2d.Additive(time);
var result = node2d.Additive(startTime, endTime);
```

```java [Java]
var result = node2d.additive(time);
var result = node2d.additive(startTime, endTime);
```

```python [Python]
result = node2d.additive(time)
result = node2d.additive(startTime, endTime)
```

```go [Go]
result, _, err := node2d.Additive(ctx, options.Node2dToggleCommandOptions{StartTime: startTime})
```

```rust [Rust]
let result = node2d.additive(Node2dToggleCommandOptions::new(start_time))?;
```

```cpp [C++]
auto result = node2d.additive(time);
auto result = node2d.additive(start_time, end_time);
```

:::

**Parameters** (the fields of `Node2dToggleCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                                                                           |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The time the toggle starts in milliseconds.                                           |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Toggle additive blending on to the 2d node.

## additiveEasingAt {#additiveEasingAt}

Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.additiveEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.additiveEasingAt(options);
```

```csharp [C#]
var result = node2d.AdditiveEasingAt(time);
```

```java [Java]
var result = node2d.additiveEasingAt(time);
```

```python [Python]
result = node2d.additive_easing_at(time)
```

```go [Go]
result, _, err := node2d.AdditiveEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.additive_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.additive_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.

## anchor {#anchor}

Append an anchor command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.anchor(time, anchor);
const result = await node2d.anchor(startTime, endTime, startAnchor, endAnchor);
const result = await node2d.anchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```ts [WebAssembly]
const result = node2d.anchor(options);
```

```csharp [C#]
var result = node2d.Anchor(time, anchor);
var result = node2d.Anchor(startTime, endTime, startAnchor, endAnchor);
var result = node2d.Anchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```java [Java]
var result = node2d.anchor(time, anchor);
var result = node2d.anchor(startTime, endTime, startAnchor, endAnchor);
var result = node2d.anchor(easing, startTime, endTime, startAnchor, endAnchor);
```

```python [Python]
result = node2d.anchor(time, anchor)
result = node2d.anchor(startTime, endTime, startAnchor, endAnchor)
result = node2d.anchor(easing, startTime, endTime, startAnchor, endAnchor)
```

```go [Go]
result, _, err := node2d.Anchor(ctx, options.Node2dVectorCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.anchor(Node2dVectorCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.anchor(time, anchor);
auto result = node2d.anchor(start_time, end_time, start_anchor, end_anchor);
auto result = node2d.anchor(easing, start_time, end_time, start_anchor, end_anchor);
```

:::

**Parameters** (the fields of `Node2dVectorCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2)             |          | The ending vector value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)             | yes      | The starting vector value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append an anchor command to the 2d node.

## anchorAt {#anchorAt}

Sample the 2d node's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.anchorAt(time);
```

```ts [WebAssembly]
const result = node2d.anchorAt(options);
```

```csharp [C#]
var result = node2d.AnchorAt(time);
```

```java [Java]
var result = node2d.anchorAt(time);
```

```python [Python]
result = node2d.anchor_at(time)
```

```go [Go]
result, _, err := node2d.AnchorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.anchor_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Sample the 2d node's local anchor at a time.

## anchorEasingAt {#anchorEasingAt}

Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.anchorEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.anchorEasingAt(options);
```

```csharp [C#]
var result = node2d.AnchorEasingAt(time);
```

```java [Java]
var result = node2d.anchorEasingAt(time);
```

```python [Python]
result = node2d.anchor_easing_at(time)
```

```go [Go]
result, _, err := node2d.AnchorEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.anchor_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.anchor_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.

## anchorX {#anchorX}

Append an X-axis anchor command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.anchorX(time, anchorX);
const result = await node2d.anchorX(startTime, endTime, startAnchorX, endAnchorX);
const result = await node2d.anchorX(easing, startTime, endTime, startAnchorX, endAnchorX);
```

```ts [WebAssembly]
const result = node2d.anchorX(options);
```

```csharp [C#]
var result = node2d.AnchorX(time, anchorX);
var result = node2d.AnchorX(startTime, endTime, startAnchorX, endAnchorX);
var result = node2d.AnchorX(easing, startTime, endTime, startAnchorX, endAnchorX);
```

```java [Java]
var result = node2d.anchorX(time, anchorX);
var result = node2d.anchorX(startTime, endTime, startAnchorX, endAnchorX);
var result = node2d.anchorX(easing, startTime, endTime, startAnchorX, endAnchorX);
```

```python [Python]
result = node2d.anchor_x(time, anchorX)
result = node2d.anchor_x(startTime, endTime, startAnchorX, endAnchorX)
result = node2d.anchor_x(easing, startTime, endTime, startAnchorX, endAnchorX)
```

```go [Go]
result, _, err := node2d.AnchorX(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.anchor_x(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.anchor_x(time, anchor_x);
auto result = node2d.anchor_x(start_time, end_time, start_anchor_x, end_anchor_x);
auto result = node2d.anchor_x(easing, start_time, end_time, start_anchor_x, end_anchor_x);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append an X-axis anchor command to the 2d node.

## anchorXEasingAt {#anchorXEasingAt}

Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.anchorXEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.anchorXEasingAt(options);
```

```csharp [C#]
var result = node2d.AnchorXEasingAt(time);
```

```java [Java]
var result = node2d.anchorXEasingAt(time);
```

```python [Python]
result = node2d.anchor_x_easing_at(time)
```

```go [Go]
result, _, err := node2d.AnchorXEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.anchor_x_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.anchor_x_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.

## anchorY {#anchorY}

Append a Y-axis anchor command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.anchorY(time, anchorY);
const result = await node2d.anchorY(startTime, endTime, startAnchorY, endAnchorY);
const result = await node2d.anchorY(easing, startTime, endTime, startAnchorY, endAnchorY);
```

```ts [WebAssembly]
const result = node2d.anchorY(options);
```

```csharp [C#]
var result = node2d.AnchorY(time, anchorY);
var result = node2d.AnchorY(startTime, endTime, startAnchorY, endAnchorY);
var result = node2d.AnchorY(easing, startTime, endTime, startAnchorY, endAnchorY);
```

```java [Java]
var result = node2d.anchorY(time, anchorY);
var result = node2d.anchorY(startTime, endTime, startAnchorY, endAnchorY);
var result = node2d.anchorY(easing, startTime, endTime, startAnchorY, endAnchorY);
```

```python [Python]
result = node2d.anchor_y(time, anchorY)
result = node2d.anchor_y(startTime, endTime, startAnchorY, endAnchorY)
result = node2d.anchor_y(easing, startTime, endTime, startAnchorY, endAnchorY)
```

```go [Go]
result, _, err := node2d.AnchorY(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.anchor_y(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.anchor_y(time, anchor_y);
auto result = node2d.anchor_y(start_time, end_time, start_anchor_y, end_anchor_y);
auto result = node2d.anchor_y(easing, start_time, end_time, start_anchor_y, end_anchor_y);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Y-axis anchor command to the 2d node.

## anchorYEasingAt {#anchorYEasingAt}

Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.anchorYEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.anchorYEasingAt(options);
```

```csharp [C#]
var result = node2d.AnchorYEasingAt(time);
```

```java [Java]
var result = node2d.anchorYEasingAt(time);
```

```python [Python]
result = node2d.anchor_y_easing_at(time)
```

```go [Go]
result, _, err := node2d.AnchorYEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.anchor_y_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.anchor_y_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.

## clearAllCommands {#clearAllCommands}

Remove all commands from the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.clearAllCommands();
const result = await node2d.clearAllCommands(cleanCut);
const result = await node2d.clearAllCommands(cleanCut, options);
```

```ts [WebAssembly]
const result = node2d.clearAllCommands(options);
```

```csharp [C#]
var result = node2d.ClearAllCommands();
var result = node2d.ClearAllCommands(cleanCut);
var result = node2d.ClearAllCommands(cleanCut, options);
```

```java [Java]
var result = node2d.clearAllCommands();
var result = node2d.clearAllCommands(cleanCut);
var result = node2d.clearAllCommands(cleanCut, options);
```

```python [Python]
result = node2d.clear_all_commands()
result = node2d.clear_all_commands(cleanCut)
result = node2d.clear_all_commands(cleanCut, options)
```

```go [Go]
result, _, err := node2d.ClearAllCommands(ctx, options.Node2dClearOptions{})
```

```rust [Rust]
let result = node2d.clear_all_commands(Node2dClearOptions::default())?;
```

```cpp [C++]
auto result = node2d.clear_all_commands();
auto result = node2d.clear_all_commands(clean_cut);
auto result = node2d.clear_all_commands(clean_cut, options);
```

:::

**Parameters** (the fields of `Node2dClearOptions`)

| Name                                                                                               | Type                                                                             | Required | Description                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ----------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether overlapping commands are trimmed. |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                               |          | The range start in milliseconds.          |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The optional command kind to clear.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                    | [Object2d](/reference/sdk/models/o#Object2d) \| `null`                           |          | The 2D object to update.                  |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                               |          | The range end in milliseconds.            |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Remove all commands from the 2d node.

## clearCommands {#clearCommands}

Clear matching commands from the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.clearCommands();
const result = await node2d.clearCommands(cleanCut);
const result = await node2d.clearCommands(cleanCut, options);
```

```ts [WebAssembly]
const result = node2d.clearCommands(options);
```

```csharp [C#]
var result = node2d.ClearCommands();
var result = node2d.ClearCommands(cleanCut);
var result = node2d.ClearCommands(cleanCut, options);
```

```java [Java]
var result = node2d.clearCommands();
var result = node2d.clearCommands(cleanCut);
var result = node2d.clearCommands(cleanCut, options);
```

```python [Python]
result = node2d.clear_commands()
result = node2d.clear_commands(cleanCut)
result = node2d.clear_commands(cleanCut, options)
```

```go [Go]
result, _, err := node2d.ClearCommands(ctx, options.Node2dClearOptions{})
```

```rust [Rust]
let result = node2d.clear_commands(Node2dClearOptions::default())?;
```

```cpp [C++]
auto result = node2d.clear_commands();
auto result = node2d.clear_commands(clean_cut);
auto result = node2d.clear_commands(clean_cut, options);
```

:::

**Parameters** (the fields of `Node2dClearOptions`)

| Name                                                                                               | Type                                                                             | Required | Description                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ----------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether overlapping commands are trimmed. |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                               |          | The range start in milliseconds.          |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The optional command kind to clear.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                    | [Object2d](/reference/sdk/models/o#Object2d) \| `null`                           |          | The 2D object to update.                  |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                               |          | The range end in milliseconds.            |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Clear matching commands from the 2d node.

## command {#command}

Append a transform command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.command(kind, time, value);
const result = await node2d.command(kind, startTime, endTime, startValue, endValue);
const result = await node2d.command(kind, easing, startTime, endTime, startValue, endValue);
const result = await node2d.command(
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
const result = node2d.command(options);
```

```csharp [C#]
var result = node2d.Command(kind, time, value);
var result = node2d.Command(kind, startTime, endTime, startValue, endValue);
var result = node2d.Command(kind, easing, startTime, endTime, startValue, endValue);
var result = node2d.Command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```java [Java]
var result = node2d.command(kind, time, value);
var result = node2d.command(kind, startTime, endTime, startValue, endValue);
var result = node2d.command(kind, easing, startTime, endTime, startValue, endValue);
var result = node2d.command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```python [Python]
result = node2d.command(kind, time, value)
result = node2d.command(kind, startTime, endTime, startValue, endValue)
result = node2d.command(kind, easing, startTime, endTime, startValue, endValue)
result = node2d.command(kind, easing, startTime, endTime, startValue, endValue, options)
```

```go [Go]
result, _, err := node2d.Command(ctx, options.Node2dCommandOptions{})
```

```rust [Rust]
let result = node2d.command(Node2dCommandOptions::default())?;
```

```cpp [C++]
auto result = node2d.command(kind, time, value);
auto result = node2d.command(kind, start_time, end_time, start_value, end_value);
auto result = node2d.command(kind, easing, start_time, end_time, start_value, end_value);
auto result = node2d.command(kind, easing, start_time, end_time, start_value, end_value, options);
```

:::

**Parameters** (the fields of `Node2dCommandOptions`)

| Name                                                                                                  | Type                                                                   | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)                     |          | The easing function.                        |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The command's end value payload.            |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                               |          | The command end time in milliseconds.       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) |          | The command kind.                           |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null`                 |          | The 2D object to update.                    |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null`       |          | The parameter kind for a parameter command. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The command's start value payload.          |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                               |          | The command start time in milliseconds.     |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a transform command to the 2d node.

## commands {#commands}

Return the 2d node's commands, loops and triggers.

::: code-group

```ts [TypeScript]
const result = await node2d.commands();
```

```ts [WebAssembly]
const result = node2d.commands();
```

```csharp [C#]
var result = node2d.Commands();
```

```java [Java]
var result = node2d.commands();
```

```python [Python]
result = node2d.commands()
```

```go [Go]
result, _, err := node2d.Commands(ctx)
```

```rust [Rust]
let result = node2d.commands()?;
```

```cpp [C++]
auto result = node2d.commands();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect. |

**Returns** [SpriteCommandsResult](/reference/sdk/models/s#SpriteCommandsResult): Return the 2d node's commands, loops and triggers.

## commandStats {#commandStats}

Return command statistics for the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.commandStats();
```

```ts [WebAssembly]
const result = node2d.commandStats();
```

```csharp [C#]
var result = node2d.CommandStats();
```

```java [Java]
var result = node2d.commandStats();
```

```python [Python]
result = node2d.command_stats()
```

```go [Go]
result, _, err := node2d.CommandStats(ctx)
```

```rust [Rust]
let result = node2d.command_stats()?;
```

```cpp [C++]
auto result = node2d.command_stats();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect. |

**Returns** [SpriteCommandStats](/reference/sdk/models/s#SpriteCommandStats): Return command statistics for the 2d node.

## configure {#configure}

Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = await node2d.configure();
```

```ts [WebAssembly]
const result = node2d.configure();
```

```csharp [C#]
var result = node2d.Configure();
```

```java [Java]
var result = node2d.configure();
```

```python [Python]
result = node2d.configure()
```

```go [Go]
result, _, err := node2d.Configure(ctx)
```

```rust [Rust]
let result = node2d.configure()?;
```

```cpp [C++]
auto result = node2d.configure();
```

:::

**Returns** [Node2dInfo](/reference/sdk/models/n#Node2dInfo): Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## endGroup {#endGroup}

Close the most recent loop or trigger command group on the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.endGroup();
```

```ts [WebAssembly]
const result = node2d.endGroup();
```

```csharp [C#]
var result = node2d.EndGroup();
```

```java [Java]
var result = node2d.endGroup();
```

```python [Python]
result = node2d.end_group()
```

```go [Go]
result, _, err := node2d.EndGroup(ctx)
```

```rust [Rust]
let result = node2d.end_group()?;
```

```cpp [C++]
auto result = node2d.end_group();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Close the most recent loop or trigger command group on the 2d node.

## flipH {#flipH}

Toggle horizontal flipping on to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.flipH(time);
const result = await node2d.flipH(startTime, endTime);
```

```ts [WebAssembly]
const result = node2d.flipH(options);
```

```csharp [C#]
var result = node2d.FlipH(time);
var result = node2d.FlipH(startTime, endTime);
```

```java [Java]
var result = node2d.flipH(time);
var result = node2d.flipH(startTime, endTime);
```

```python [Python]
result = node2d.flip_h(time)
result = node2d.flip_h(startTime, endTime)
```

```go [Go]
result, _, err := node2d.FlipH(ctx, options.Node2dToggleCommandOptions{StartTime: startTime})
```

```rust [Rust]
let result = node2d.flip_h(Node2dToggleCommandOptions::new(start_time))?;
```

```cpp [C++]
auto result = node2d.flip_h(time);
auto result = node2d.flip_h(start_time, end_time);
```

:::

**Parameters** (the fields of `Node2dToggleCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                                                                           |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The time the toggle starts in milliseconds.                                           |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Toggle horizontal flipping on to the 2d node.

## flipHEasingAt {#flipHEasingAt}

Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.flipHEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.flipHEasingAt(options);
```

```csharp [C#]
var result = node2d.FlipHEasingAt(time);
```

```java [Java]
var result = node2d.flipHEasingAt(time);
```

```python [Python]
result = node2d.flip_h_easing_at(time)
```

```go [Go]
result, _, err := node2d.FlipHEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.flip_h_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.flip_h_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.

## flipV {#flipV}

Toggle vertical flipping on to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.flipV(time);
const result = await node2d.flipV(startTime, endTime);
```

```ts [WebAssembly]
const result = node2d.flipV(options);
```

```csharp [C#]
var result = node2d.FlipV(time);
var result = node2d.FlipV(startTime, endTime);
```

```java [Java]
var result = node2d.flipV(time);
var result = node2d.flipV(startTime, endTime);
```

```python [Python]
result = node2d.flip_v(time)
result = node2d.flip_v(startTime, endTime)
```

```go [Go]
result, _, err := node2d.FlipV(ctx, options.Node2dToggleCommandOptions{StartTime: startTime})
```

```rust [Rust]
let result = node2d.flip_v(Node2dToggleCommandOptions::new(start_time))?;
```

```cpp [C++]
auto result = node2d.flip_v(time);
auto result = node2d.flip_v(start_time, end_time);
```

:::

**Parameters** (the fields of `Node2dToggleCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                                                                           |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The time the toggle starts in milliseconds.                                           |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Toggle vertical flipping on to the 2d node.

## flipVEasingAt {#flipVEasingAt}

Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.flipVEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.flipVEasingAt(options);
```

```csharp [C#]
var result = node2d.FlipVEasingAt(time);
```

```java [Java]
var result = node2d.flipVEasingAt(time);
```

```python [Python]
result = node2d.flip_v_easing_at(time)
```

```go [Go]
result, _, err := node2d.FlipVEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.flip_v_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.flip_v_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.

## info {#info}

Return the 2d node's identity, hierarchy and transform information.

::: code-group

```ts [TypeScript]
const result = await node2d.info();
```

```ts [WebAssembly]
const result = node2d.info();
```

```csharp [C#]
var result = node2d.Info();
```

```java [Java]
var result = node2d.info();
```

```python [Python]
result = node2d.info()
```

```go [Go]
result, _, err := node2d.Info(ctx)
```

```rust [Rust]
let result = node2d.info()?;
```

```cpp [C++]
auto result = node2d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

**Returns** [Node2dInfo](/reference/sdk/models/n#Node2dInfo): Return the 2d node's identity, hierarchy and transform information.

## inScreenBounds {#inScreenBounds}

Check whether the 2d node's sampled bounds intersect the screen.

::: code-group

```ts [TypeScript]
const result = await node2d.inScreenBounds(time, size);
const result = await node2d.inScreenBounds(time, size, options);
```

```ts [WebAssembly]
const result = node2d.inScreenBounds(options);
```

```csharp [C#]
var result = node2d.InScreenBounds(time, size);
var result = node2d.InScreenBounds(time, size, options);
```

```java [Java]
var result = node2d.inScreenBounds(time, size);
var result = node2d.inScreenBounds(time, size, options);
```

```python [Python]
result = node2d.in_screen_bounds(time, size)
result = node2d.in_screen_bounds(time, size, options)
```

```go [Go]
result, _, err := node2d.InScreenBounds(ctx, options.Node2dBoundsOptions{Size: size, Time: time})
```

```rust [Rust]
let result = node2d.in_screen_bounds(Node2dBoundsOptions::new(size, time))?;
```

```cpp [C++]
auto result = node2d.in_screen_bounds(time, size);
auto result = node2d.in_screen_bounds(time, size, options);
```

:::

**Parameters** (the fields of `Node2dBoundsOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------- |
| `bounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bounds` (C#, Go)                                | [Box2](/reference/sdk/models/b#Box2) \| `null`       |          | A custom bounds rectangle.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                | [Object2d](/reference/sdk/models/o#Object2d)         | yes      | The 2D object to inspect.        |
| `originOffset` (TypeScript, WebAssembly, Java, Python) · `OriginOffset` (C#, Go) · `origin_offset` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | An additional origin offset.     |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | [Vector3](/reference/sdk/models/v#Vector3)           | yes      | The sprite size including depth. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number`                                             | yes      | The sample time in milliseconds. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Check whether the 2d node's sampled bounds intersect the screen.

## move {#move}

Append a move command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.move(time, position);
const result = await node2d.move(startTime, endTime, startPosition, endPosition);
const result = await node2d.move(easing, startTime, endTime, startPosition, endPosition);
```

```ts [WebAssembly]
const result = node2d.move(options);
```

```csharp [C#]
var result = node2d.Move(time, position);
var result = node2d.Move(startTime, endTime, startPosition, endPosition);
var result = node2d.Move(easing, startTime, endTime, startPosition, endPosition);
```

```java [Java]
var result = node2d.move(time, position);
var result = node2d.move(startTime, endTime, startPosition, endPosition);
var result = node2d.move(easing, startTime, endTime, startPosition, endPosition);
```

```python [Python]
result = node2d.move(time, position)
result = node2d.move(startTime, endTime, startPosition, endPosition)
result = node2d.move(easing, startTime, endTime, startPosition, endPosition)
```

```go [Go]
result, _, err := node2d.Move(ctx, options.Node2dVectorCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.move(Node2dVectorCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.move(time, position);
auto result = node2d.move(start_time, end_time, start_position, end_position);
auto result = node2d.move(easing, start_time, end_time, start_position, end_position);
```

:::

**Parameters** (the fields of `Node2dVectorCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2)             |          | The ending vector value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)             | yes      | The starting vector value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a move command to the 2d node.

## moveEasingAt {#moveEasingAt}

Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.moveEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.moveEasingAt(options);
```

```csharp [C#]
var result = node2d.MoveEasingAt(time);
```

```java [Java]
var result = node2d.moveEasingAt(time);
```

```python [Python]
result = node2d.move_easing_at(time)
```

```go [Go]
result, _, err := node2d.MoveEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.move_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.move_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.

## moveX {#moveX}

Append a horizontal move command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.moveX(time, x);
const result = await node2d.moveX(startTime, endTime, startX, endX);
const result = await node2d.moveX(easing, startTime, endTime, startX, endX);
```

```ts [WebAssembly]
const result = node2d.moveX(options);
```

```csharp [C#]
var result = node2d.MoveX(time, x);
var result = node2d.MoveX(startTime, endTime, startX, endX);
var result = node2d.MoveX(easing, startTime, endTime, startX, endX);
```

```java [Java]
var result = node2d.moveX(time, x);
var result = node2d.moveX(startTime, endTime, startX, endX);
var result = node2d.moveX(easing, startTime, endTime, startX, endX);
```

```python [Python]
result = node2d.move_x(time, x)
result = node2d.move_x(startTime, endTime, startX, endX)
result = node2d.move_x(easing, startTime, endTime, startX, endX)
```

```go [Go]
result, _, err := node2d.MoveX(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.move_x(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.move_x(time, x);
auto result = node2d.move_x(start_time, end_time, start_x, end_x);
auto result = node2d.move_x(easing, start_time, end_time, start_x, end_x);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a horizontal move command to the 2d node.

## moveXEasingAt {#moveXEasingAt}

Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.moveXEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.moveXEasingAt(options);
```

```csharp [C#]
var result = node2d.MoveXEasingAt(time);
```

```java [Java]
var result = node2d.moveXEasingAt(time);
```

```python [Python]
result = node2d.move_x_easing_at(time)
```

```go [Go]
result, _, err := node2d.MoveXEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.move_x_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.move_x_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.

## moveY {#moveY}

Append a vertical move command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.moveY(time, y);
const result = await node2d.moveY(startTime, endTime, startY, endY);
const result = await node2d.moveY(easing, startTime, endTime, startY, endY);
```

```ts [WebAssembly]
const result = node2d.moveY(options);
```

```csharp [C#]
var result = node2d.MoveY(time, y);
var result = node2d.MoveY(startTime, endTime, startY, endY);
var result = node2d.MoveY(easing, startTime, endTime, startY, endY);
```

```java [Java]
var result = node2d.moveY(time, y);
var result = node2d.moveY(startTime, endTime, startY, endY);
var result = node2d.moveY(easing, startTime, endTime, startY, endY);
```

```python [Python]
result = node2d.move_y(time, y)
result = node2d.move_y(startTime, endTime, startY, endY)
result = node2d.move_y(easing, startTime, endTime, startY, endY)
```

```go [Go]
result, _, err := node2d.MoveY(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.move_y(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.move_y(time, y);
auto result = node2d.move_y(start_time, end_time, start_y, end_y);
auto result = node2d.move_y(easing, start_time, end_time, start_y, end_y);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a vertical move command to the 2d node.

## moveYEasingAt {#moveYEasingAt}

Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.moveYEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.moveYEasingAt(options);
```

```csharp [C#]
var result = node2d.MoveYEasingAt(time);
```

```java [Java]
var result = node2d.moveYEasingAt(time);
```

```python [Python]
result = node2d.move_y_easing_at(time)
```

```go [Go]
result, _, err := node2d.MoveYEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.move_y_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.move_y_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.

## orientation {#orientation}

Append a quaternion orientation command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.orientation(time, orientation);
const result = await node2d.orientation(startTime, endTime, startOrientation, endOrientation);
const result = await node2d.orientation(
  easing,
  startTime,
  endTime,
  startOrientation,
  endOrientation
);
const result = await node2d.orientation(
  easing,
  startTime,
  endTime,
  startOrientation,
  endOrientation,
  options
);
```

```ts [WebAssembly]
const result = node2d.orientation(options);
```

```csharp [C#]
var result = node2d.Orientation(time, orientation);
var result = node2d.Orientation(startTime, endTime, startOrientation, endOrientation);
var result = node2d.Orientation(easing, startTime, endTime, startOrientation, endOrientation);
var result = node2d.Orientation(easing, startTime, endTime, startOrientation, endOrientation, options);
```

```java [Java]
var result = node2d.orientation(time, orientation);
var result = node2d.orientation(startTime, endTime, startOrientation, endOrientation);
var result = node2d.orientation(easing, startTime, endTime, startOrientation, endOrientation);
var result = node2d.orientation(easing, startTime, endTime, startOrientation, endOrientation, options);
```

```python [Python]
result = node2d.orientation(time, orientation)
result = node2d.orientation(startTime, endTime, startOrientation, endOrientation)
result = node2d.orientation(easing, startTime, endTime, startOrientation, endOrientation)
result = node2d.orientation(easing, startTime, endTime, startOrientation, endOrientation, options)
```

```go [Go]
result, _, err := node2d.Orientation(ctx, options.Node2dOrientationOptions{})
```

```rust [Rust]
let result = node2d.orientation(Node2dOrientationOptions::default())?;
```

```cpp [C++]
auto result = node2d.orientation(time, orientation);
auto result = node2d.orientation(start_time, end_time, start_orientation, end_orientation);
auto result = node2d.orientation(easing, start_time, end_time, start_orientation, end_orientation);
auto result = node2d.orientation(easing, start_time, end_time, start_orientation, end_orientation, options);
```

:::

**Parameters** (the fields of `Node2dOrientationOptions`)

| Name                                                                                                     | Type                                                   | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------ |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                          | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                             |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                | [Vector4](/reference/sdk/models/v#Vector4)             |          | The ending orientation quaternion.               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)          | `number`                                               |          | The command end time in milliseconds.            |
| `lockedAxes` (TypeScript, WebAssembly, Java, Python) · `LockedAxes` (C#, Go) · `locked_axes` (Rust, C++) | [ChannelAxis](/reference/sdk/models/c#ChannelAxis)[]   |          | The axes locked during quaternion interpolation. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                          | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                            | [Vector4](/reference/sdk/models/v#Vector4)             |          | The starting orientation quaternion.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)    | `number`                                               |          | The command start time in milliseconds.          |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a quaternion orientation command to the 2d node.

## orientationAt {#orientationAt}

Sample the 2d node's orientation quaternion at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.orientationAt(time);
```

```ts [WebAssembly]
const result = node2d.orientationAt(options);
```

```csharp [C#]
var result = node2d.OrientationAt(time);
```

```java [Java]
var result = node2d.orientationAt(time);
```

```python [Python]
result = node2d.orientation_at(time)
```

```go [Go]
result, _, err := node2d.OrientationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.orientation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.orientation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector4Result](/reference/sdk/models/v#Vector4Result): Sample the 2d node's orientation quaternion at a time.

## orientationEasingAt {#orientationEasingAt}

Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.orientationEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.orientationEasingAt(options);
```

```csharp [C#]
var result = node2d.OrientationEasingAt(time);
```

```java [Java]
var result = node2d.orientationEasingAt(time);
```

```python [Python]
result = node2d.orientation_easing_at(time)
```

```go [Go]
result, _, err := node2d.OrientationEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.orientation_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.orientation_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.

## parameter {#parameter}

Append a parameter command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.parameter(time, parameter);
const result = await node2d.parameter(startTime, endTime, parameter);
const result = await node2d.parameter(easing, startTime, endTime, parameter);
```

```ts [WebAssembly]
const result = node2d.parameter(options);
```

```csharp [C#]
var result = node2d.Parameter(time, parameter);
var result = node2d.Parameter(startTime, endTime, parameter);
var result = node2d.Parameter(easing, startTime, endTime, parameter);
```

```java [Java]
var result = node2d.parameter(time, parameter);
var result = node2d.parameter(startTime, endTime, parameter);
var result = node2d.parameter(easing, startTime, endTime, parameter);
```

```python [Python]
result = node2d.parameter(time, parameter)
result = node2d.parameter(startTime, endTime, parameter)
result = node2d.parameter(easing, startTime, endTime, parameter)
```

```go [Go]
result, _, err := node2d.Parameter(ctx, options.Node2dParameterCommandOptions{StartTime: startTime})
```

```rust [Rust]
let result = node2d.parameter(Node2dParameterCommandOptions::new(start_time))?;
```

```cpp [C++]
auto result = node2d.parameter(time, parameter);
auto result = node2d.parameter(start_time, end_time, parameter);
auto result = node2d.parameter(easing, start_time, end_time, parameter);
```

:::

**Parameters** (the fields of `Node2dParameterCommandOptions`)

| Name                                                                                                  | Type                                                             | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)               |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                                         |          | The ending scalar amount.               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null`           |          | The 2D object to update.                |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null` |          | The parameter kind.                     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                                         |          | The starting scalar amount.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a parameter command to the 2d node.

## parameterEasingAt {#parameterEasingAt}

Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.parameterEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.parameterEasingAt(options);
```

```csharp [C#]
var result = node2d.ParameterEasingAt(time);
```

```java [Java]
var result = node2d.parameterEasingAt(time);
```

```python [Python]
result = node2d.parameter_easing_at(time)
```

```go [Go]
result, _, err := node2d.ParameterEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.parameter_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.parameter_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.

## positionAt {#positionAt}

Sample the 2d node's local position at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.positionAt(time);
```

```ts [WebAssembly]
const result = node2d.positionAt(options);
```

```csharp [C#]
var result = node2d.PositionAt(time);
```

```java [Java]
var result = node2d.positionAt(time);
```

```python [Python]
result = node2d.position_at(time)
```

```go [Go]
result, _, err := node2d.PositionAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.position_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.position_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Sample the 2d node's local position at a time.

## rotate {#rotate}

Append a rotation command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.rotate(time, rotation);
const result = await node2d.rotate(startTime, endTime, startRotation, endRotation);
const result = await node2d.rotate(easing, startTime, endTime, startRotation, endRotation);
```

```ts [WebAssembly]
const result = node2d.rotate(options);
```

```csharp [C#]
var result = node2d.Rotate(time, rotation);
var result = node2d.Rotate(startTime, endTime, startRotation, endRotation);
var result = node2d.Rotate(easing, startTime, endTime, startRotation, endRotation);
```

```java [Java]
var result = node2d.rotate(time, rotation);
var result = node2d.rotate(startTime, endTime, startRotation, endRotation);
var result = node2d.rotate(easing, startTime, endTime, startRotation, endRotation);
```

```python [Python]
result = node2d.rotate(time, rotation)
result = node2d.rotate(startTime, endTime, startRotation, endRotation)
result = node2d.rotate(easing, startTime, endTime, startRotation, endRotation)
```

```go [Go]
result, _, err := node2d.Rotate(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.rotate(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.rotate(time, rotation);
auto result = node2d.rotate(start_time, end_time, start_rotation, end_rotation);
auto result = node2d.rotate(easing, start_time, end_time, start_rotation, end_rotation);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a rotation command to the 2d node.

## rotateEasingAt {#rotateEasingAt}

Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.rotateEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.rotateEasingAt(options);
```

```csharp [C#]
var result = node2d.RotateEasingAt(time);
```

```java [Java]
var result = node2d.rotateEasingAt(time);
```

```python [Python]
result = node2d.rotate_easing_at(time)
```

```go [Go]
result, _, err := node2d.RotateEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.rotate_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.rotate_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.

## rotateX {#rotateX}

Append an X-axis rotation command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.rotateX(time, rotationX);
const result = await node2d.rotateX(startTime, endTime, startRotationX, endRotationX);
const result = await node2d.rotateX(easing, startTime, endTime, startRotationX, endRotationX);
```

```ts [WebAssembly]
const result = node2d.rotateX(options);
```

```csharp [C#]
var result = node2d.RotateX(time, rotationX);
var result = node2d.RotateX(startTime, endTime, startRotationX, endRotationX);
var result = node2d.RotateX(easing, startTime, endTime, startRotationX, endRotationX);
```

```java [Java]
var result = node2d.rotateX(time, rotationX);
var result = node2d.rotateX(startTime, endTime, startRotationX, endRotationX);
var result = node2d.rotateX(easing, startTime, endTime, startRotationX, endRotationX);
```

```python [Python]
result = node2d.rotate_x(time, rotationX)
result = node2d.rotate_x(startTime, endTime, startRotationX, endRotationX)
result = node2d.rotate_x(easing, startTime, endTime, startRotationX, endRotationX)
```

```go [Go]
result, _, err := node2d.RotateX(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.rotate_x(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.rotate_x(time, rotation_x);
auto result = node2d.rotate_x(start_time, end_time, start_rotation_x, end_rotation_x);
auto result = node2d.rotate_x(easing, start_time, end_time, start_rotation_x, end_rotation_x);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append an X-axis rotation command to the 2d node.

## rotateXEasingAt {#rotateXEasingAt}

Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.rotateXEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.rotateXEasingAt(options);
```

```csharp [C#]
var result = node2d.RotateXEasingAt(time);
```

```java [Java]
var result = node2d.rotateXEasingAt(time);
```

```python [Python]
result = node2d.rotate_x_easing_at(time)
```

```go [Go]
result, _, err := node2d.RotateXEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.rotate_x_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.rotate_x_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.

## rotateY {#rotateY}

Append a Y-axis rotation command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.rotateY(time, rotationY);
const result = await node2d.rotateY(startTime, endTime, startRotationY, endRotationY);
const result = await node2d.rotateY(easing, startTime, endTime, startRotationY, endRotationY);
```

```ts [WebAssembly]
const result = node2d.rotateY(options);
```

```csharp [C#]
var result = node2d.RotateY(time, rotationY);
var result = node2d.RotateY(startTime, endTime, startRotationY, endRotationY);
var result = node2d.RotateY(easing, startTime, endTime, startRotationY, endRotationY);
```

```java [Java]
var result = node2d.rotateY(time, rotationY);
var result = node2d.rotateY(startTime, endTime, startRotationY, endRotationY);
var result = node2d.rotateY(easing, startTime, endTime, startRotationY, endRotationY);
```

```python [Python]
result = node2d.rotate_y(time, rotationY)
result = node2d.rotate_y(startTime, endTime, startRotationY, endRotationY)
result = node2d.rotate_y(easing, startTime, endTime, startRotationY, endRotationY)
```

```go [Go]
result, _, err := node2d.RotateY(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.rotate_y(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.rotate_y(time, rotation_y);
auto result = node2d.rotate_y(start_time, end_time, start_rotation_y, end_rotation_y);
auto result = node2d.rotate_y(easing, start_time, end_time, start_rotation_y, end_rotation_y);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Y-axis rotation command to the 2d node.

## rotateYEasingAt {#rotateYEasingAt}

Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.rotateYEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.rotateYEasingAt(options);
```

```csharp [C#]
var result = node2d.RotateYEasingAt(time);
```

```java [Java]
var result = node2d.rotateYEasingAt(time);
```

```python [Python]
result = node2d.rotate_y_easing_at(time)
```

```go [Go]
result, _, err := node2d.RotateYEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.rotate_y_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.rotate_y_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.

## rotationAt {#rotationAt}

Sample the 2d node's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.rotationAt(time);
```

```ts [WebAssembly]
const result = node2d.rotationAt(options);
```

```csharp [C#]
var result = node2d.RotationAt(time);
```

```java [Java]
var result = node2d.rotationAt(time);
```

```python [Python]
result = node2d.rotation_at(time)
```

```go [Go]
result, _, err := node2d.RotationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.rotation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 2d node's local rotation at a time.

## scale {#scale}

Append a uniform scale command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.scale(time, scale);
const result = await node2d.scale(startTime, endTime, startScale, endScale);
const result = await node2d.scale(easing, startTime, endTime, startScale, endScale);
```

```ts [WebAssembly]
const result = node2d.scale(options);
```

```csharp [C#]
var result = node2d.Scale(time, scale);
var result = node2d.Scale(startTime, endTime, startScale, endScale);
var result = node2d.Scale(easing, startTime, endTime, startScale, endScale);
```

```java [Java]
var result = node2d.scale(time, scale);
var result = node2d.scale(startTime, endTime, startScale, endScale);
var result = node2d.scale(easing, startTime, endTime, startScale, endScale);
```

```python [Python]
result = node2d.scale(time, scale)
result = node2d.scale(startTime, endTime, startScale, endScale)
result = node2d.scale(easing, startTime, endTime, startScale, endScale)
```

```go [Go]
result, _, err := node2d.Scale(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.scale(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.scale(time, scale);
auto result = node2d.scale(start_time, end_time, start_scale, end_scale);
auto result = node2d.scale(easing, start_time, end_time, start_scale, end_scale);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a uniform scale command to the 2d node.

## scaleAt {#scaleAt}

Sample the 2d node's local scale at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.scaleAt(time);
```

```ts [WebAssembly]
const result = node2d.scaleAt(options);
```

```csharp [C#]
var result = node2d.ScaleAt(time);
```

```java [Java]
var result = node2d.scaleAt(time);
```

```python [Python]
result = node2d.scale_at(time)
```

```go [Go]
result, _, err := node2d.ScaleAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.scale_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.scale_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Sample the 2d node's local scale at a time.

## scaleEasingAt {#scaleEasingAt}

Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.scaleEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.scaleEasingAt(options);
```

```csharp [C#]
var result = node2d.ScaleEasingAt(time);
```

```java [Java]
var result = node2d.scaleEasingAt(time);
```

```python [Python]
result = node2d.scale_easing_at(time)
```

```go [Go]
result, _, err := node2d.ScaleEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.scale_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.scale_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.

## scaleVec {#scaleVec}

Append a per-axis scale command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.scaleVec(time, scale);
const result = await node2d.scaleVec(startTime, endTime, startScale, endScale);
const result = await node2d.scaleVec(easing, startTime, endTime, startScale, endScale);
```

```ts [WebAssembly]
const result = node2d.scaleVec(options);
```

```csharp [C#]
var result = node2d.ScaleVec(time, scale);
var result = node2d.ScaleVec(startTime, endTime, startScale, endScale);
var result = node2d.ScaleVec(easing, startTime, endTime, startScale, endScale);
```

```java [Java]
var result = node2d.scaleVec(time, scale);
var result = node2d.scaleVec(startTime, endTime, startScale, endScale);
var result = node2d.scaleVec(easing, startTime, endTime, startScale, endScale);
```

```python [Python]
result = node2d.scale_vec(time, scale)
result = node2d.scale_vec(startTime, endTime, startScale, endScale)
result = node2d.scale_vec(easing, startTime, endTime, startScale, endScale)
```

```go [Go]
result, _, err := node2d.ScaleVec(ctx, options.Node2dVectorCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.scale_vec(Node2dVectorCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.scale_vec(time, scale);
auto result = node2d.scale_vec(start_time, end_time, start_scale, end_scale);
auto result = node2d.scale_vec(easing, start_time, end_time, start_scale, end_scale);
```

:::

**Parameters** (the fields of `Node2dVectorCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2)             |          | The ending vector value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)             | yes      | The starting vector value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a per-axis scale command to the 2d node.

## scaleVecEasingAt {#scaleVecEasingAt}

Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.scaleVecEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.scaleVecEasingAt(options);
```

```csharp [C#]
var result = node2d.ScaleVecEasingAt(time);
```

```java [Java]
var result = node2d.scaleVecEasingAt(time);
```

```python [Python]
result = node2d.scale_vec_easing_at(time)
```

```go [Go]
result, _, err := node2d.ScaleVecEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.scale_vec_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.scale_vec_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.

## scaleX {#scaleX}

Append an X-axis scale command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.scaleX(time, scaleX);
const result = await node2d.scaleX(startTime, endTime, startScaleX, endScaleX);
const result = await node2d.scaleX(easing, startTime, endTime, startScaleX, endScaleX);
```

```ts [WebAssembly]
const result = node2d.scaleX(options);
```

```csharp [C#]
var result = node2d.ScaleX(time, scaleX);
var result = node2d.ScaleX(startTime, endTime, startScaleX, endScaleX);
var result = node2d.ScaleX(easing, startTime, endTime, startScaleX, endScaleX);
```

```java [Java]
var result = node2d.scaleX(time, scaleX);
var result = node2d.scaleX(startTime, endTime, startScaleX, endScaleX);
var result = node2d.scaleX(easing, startTime, endTime, startScaleX, endScaleX);
```

```python [Python]
result = node2d.scale_x(time, scaleX)
result = node2d.scale_x(startTime, endTime, startScaleX, endScaleX)
result = node2d.scale_x(easing, startTime, endTime, startScaleX, endScaleX)
```

```go [Go]
result, _, err := node2d.ScaleX(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.scale_x(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.scale_x(time, scale_x);
auto result = node2d.scale_x(start_time, end_time, start_scale_x, end_scale_x);
auto result = node2d.scale_x(easing, start_time, end_time, start_scale_x, end_scale_x);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append an X-axis scale command to the 2d node.

## scaleXEasingAt {#scaleXEasingAt}

Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.scaleXEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.scaleXEasingAt(options);
```

```csharp [C#]
var result = node2d.ScaleXEasingAt(time);
```

```java [Java]
var result = node2d.scaleXEasingAt(time);
```

```python [Python]
result = node2d.scale_x_easing_at(time)
```

```go [Go]
result, _, err := node2d.ScaleXEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.scale_x_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.scale_x_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.

## scaleY {#scaleY}

Append a Y-axis scale command to the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.scaleY(time, scaleY);
const result = await node2d.scaleY(startTime, endTime, startScaleY, endScaleY);
const result = await node2d.scaleY(easing, startTime, endTime, startScaleY, endScaleY);
```

```ts [WebAssembly]
const result = node2d.scaleY(options);
```

```csharp [C#]
var result = node2d.ScaleY(time, scaleY);
var result = node2d.ScaleY(startTime, endTime, startScaleY, endScaleY);
var result = node2d.ScaleY(easing, startTime, endTime, startScaleY, endScaleY);
```

```java [Java]
var result = node2d.scaleY(time, scaleY);
var result = node2d.scaleY(startTime, endTime, startScaleY, endScaleY);
var result = node2d.scaleY(easing, startTime, endTime, startScaleY, endScaleY);
```

```python [Python]
result = node2d.scale_y(time, scaleY)
result = node2d.scale_y(startTime, endTime, startScaleY, endScaleY)
result = node2d.scale_y(easing, startTime, endTime, startScaleY, endScaleY)
```

```go [Go]
result, _, err := node2d.ScaleY(ctx, options.Node2dScalarCommandOptions{Start: start, StartTime: startTime})
```

```rust [Rust]
let result = node2d.scale_y(Node2dScalarCommandOptions::new(start, start_time))?;
```

```cpp [C++]
auto result = node2d.scale_y(time, scale_y);
auto result = node2d.scale_y(start_time, end_time, start_scale_y, end_scale_y);
auto result = node2d.scale_y(easing, start_time, end_time, start_scale_y, end_scale_y);
```

:::

**Parameters** (the fields of `Node2dScalarCommandOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Append a Y-axis scale command to the 2d node.

## scaleYEasingAt {#scaleYEasingAt}

Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.scaleYEasingAt(time);
```

```ts [WebAssembly]
const result = node2d.scaleYEasingAt(options);
```

```csharp [C#]
var result = node2d.ScaleYEasingAt(time);
```

```java [Java]
var result = node2d.scaleYEasingAt(time);
```

```python [Python]
result = node2d.scale_y_easing_at(time)
```

```go [Go]
result, _, err := node2d.ScaleYEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.scale_y_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.scale_y_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.

## setName {#setName}

Set the 2d node's display name.

::: code-group

```ts [TypeScript]
const result = await node2d.setName();
const result = await node2d.setName(name);
```

```ts [WebAssembly]
const result = node2d.setName(options);
```

```csharp [C#]
var result = node2d.SetName();
var result = node2d.SetName(name);
```

```java [Java]
var result = node2d.setName();
var result = node2d.setName(name);
```

```python [Python]
result = node2d.set_name()
result = node2d.set_name(name)
```

```go [Go]
result, _, err := node2d.SetName(ctx, options.Node2dNameOptions{})
```

```rust [Rust]
let result = node2d.set_name(Node2dNameOptions::default())?;
```

```cpp [C++]
auto result = node2d.set_name();
auto result = node2d.set_name(name);
```

:::

**Parameters** (the fields of `Node2dNameOptions`)

| Name                                                                            | Type                                                   | Required | Description              |
| ------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------ |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)     | `string`                                               |          | The new display name.    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Set the 2d node's display name.

## startLoopGroup {#startLoopGroup}

Start a loop command group on the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.startLoopGroup();
const result = await node2d.startLoopGroup(count);
const result = await node2d.startLoopGroup(count, options);
```

```ts [WebAssembly]
const result = node2d.startLoopGroup(options);
```

```csharp [C#]
var result = node2d.StartLoopGroup();
var result = node2d.StartLoopGroup(count);
var result = node2d.StartLoopGroup(count, options);
```

```java [Java]
var result = node2d.startLoopGroup();
var result = node2d.startLoopGroup(count);
var result = node2d.startLoopGroup(count, options);
```

```python [Python]
result = node2d.start_loop_group()
result = node2d.start_loop_group(count)
result = node2d.start_loop_group(count, options)
```

```go [Go]
result, _, err := node2d.StartLoopGroup(ctx, options.Node2dLoopOptions{})
```

```rust [Rust]
let result = node2d.start_loop_group(Node2dLoopOptions::default())?;
```

```cpp [C++]
auto result = node2d.start_loop_group();
auto result = node2d.start_loop_group(count);
auto result = node2d.start_loop_group(count, options);
```

:::

**Parameters** (the fields of `Node2dLoopOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                          |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------ |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `number`                                               |          | The number of iterations.            |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The loop start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Start a loop command group on the 2d node.

## startTriggerGroup {#startTriggerGroup}

Start a trigger command group on the 2d node.

::: code-group

```ts [TypeScript]
const result = await node2d.startTriggerGroup();
const result = await node2d.startTriggerGroup(endTime);
const result = await node2d.startTriggerGroup(endTime, options);
```

```ts [WebAssembly]
const result = node2d.startTriggerGroup(options);
```

```csharp [C#]
var result = node2d.StartTriggerGroup();
var result = node2d.StartTriggerGroup(endTime);
var result = node2d.StartTriggerGroup(endTime, options);
```

```java [Java]
var result = node2d.startTriggerGroup();
var result = node2d.startTriggerGroup(endTime);
var result = node2d.startTriggerGroup(endTime, options);
```

```python [Python]
result = node2d.start_trigger_group()
result = node2d.start_trigger_group(endTime)
result = node2d.start_trigger_group(endTime, options)
```

```go [Go]
result, _, err := node2d.StartTriggerGroup(ctx, options.Node2dTriggerOptions{})
```

```rust [Rust]
let result = node2d.start_trigger_group(Node2dTriggerOptions::default())?;
```

```cpp [C++]
auto result = node2d.start_trigger_group();
auto result = node2d.start_trigger_group(end_time);
auto result = node2d.start_trigger_group(end_time, options);
```

:::

**Parameters** (the fields of `Node2dTriggerOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The trigger end time in milliseconds.   |
| `group` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Group` (C#, Go)                         | `integer`                                              |          | The trigger group index.                |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string`                                               |          | The trigger name.                       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The trigger start time in milliseconds. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): Start a trigger command group on the 2d node.

## stateAt {#stateAt}

Sample the 2d node's transform and object state at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.stateAt(time);
```

```ts [WebAssembly]
const result = node2d.stateAt(options);
```

```csharp [C#]
var result = node2d.StateAt(time);
```

```java [Java]
var result = node2d.stateAt(time);
```

```python [Python]
result = node2d.state_at(time)
```

```go [Go]
result, _, err := node2d.StateAt(ctx, options.Object2dStateOptions{Time: time})
```

```rust [Rust]
let result = node2d.state_at(Object2dStateOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.state_at(time);
```

:::

**Parameters** (the fields of `Object2dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Node2dState](/reference/sdk/models/n#Node2dState): Sample the 2d node's transform and object state at a time.

## worldOpacityAt {#worldOpacityAt}

Sample the 2d node's world opacity at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.worldOpacityAt(time);
```

```ts [WebAssembly]
const result = node2d.worldOpacityAt(options);
```

```csharp [C#]
var result = node2d.WorldOpacityAt(time);
```

```java [Java]
var result = node2d.worldOpacityAt(time);
```

```python [Python]
result = node2d.world_opacity_at(time)
```

```go [Go]
result, _, err := node2d.WorldOpacityAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.world_opacity_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.world_opacity_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 2d node's world opacity at a time.

## worldPositionAt {#worldPositionAt}

Sample the 2d node's world position at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = node2d.worldPositionAt(options);
```

```csharp [C#]
var result = node2d.WorldPositionAt(time);
```

```java [Java]
var result = node2d.worldPositionAt(time);
```

```python [Python]
result = node2d.world_position_at(time)
```

```go [Go]
result, _, err := node2d.WorldPositionAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.world_position_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.world_position_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Sample the 2d node's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 2d node's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = node2d.worldRotationAt(options);
```

```csharp [C#]
var result = node2d.WorldRotationAt(time);
```

```java [Java]
var result = node2d.worldRotationAt(time);
```

```python [Python]
result = node2d.world_rotation_at(time)
```

```go [Go]
result, _, err := node2d.WorldRotationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.world_rotation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 2d node's world rotation at a time.

## worldScaleAt {#worldScaleAt}

Sample the 2d node's world scale at a time.

::: code-group

```ts [TypeScript]
const result = await node2d.worldScaleAt(time);
```

```ts [WebAssembly]
const result = node2d.worldScaleAt(options);
```

```csharp [C#]
var result = node2d.WorldScaleAt(time);
```

```java [Java]
var result = node2d.worldScaleAt(time);
```

```python [Python]
result = node2d.world_scale_at(time)
```

```go [Go]
result, _, err := node2d.WorldScaleAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = node2d.world_scale_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = node2d.world_scale_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2Result](/reference/sdk/models/v#Vector2Result): Sample the 2d node's world scale at a time.
