---
title: Object3d
outline: [2]
---

# Object3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Derived classes: [Node3d](/reference/sdk/classes/node3d), [StoryboardObjectScene3d](/reference/sdk/classes/storyboardobjectscene3d).

| Method                                | Summary                                                                                                                                                                                                                            |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [addChild](#addChild)                 | Append a child object to a 3D parent object and return the updated object.                                                                                                                                                         |
| [addChildren](#addChildren)           | Append several children to a 3D parent object and return the updated object.                                                                                                                                                       |
| [anchorAt](#anchorAt)                 | Sample the 2D (3D) object's local anchor at a time.                                                                                                                                                                                |
| [anchorXAt](#anchorXAt)               | Sample the 3D object's local X anchor at a time.                                                                                                                                                                                   |
| [anchorYAt](#anchorYAt)               | Sample the 3D object's local Y anchor at a time.                                                                                                                                                                                   |
| [anchorZAt](#anchorZAt)               | Sample the 3D object's local Z anchor at a time.                                                                                                                                                                                   |
| [color](#color)                       | Apply a color command to the 2D (3D) object and its descendants.                                                                                                                                                                   |
| [colorAt](#colorAt)                   | Sample the 2D (3D) object's color at a time.                                                                                                                                                                                       |
| [colorEasingAt](#colorEasingAt)       | Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.                                                                                                                                 |
| [colorHsb](#colorHsb)                 | Apply a color-HSB command to the 2D (3D) object and its descendants.                                                                                                                                                               |
| [colorHsbAt](#colorHsbAt)             | Sample the 2D (3D) object's color-HSB value at a time.                                                                                                                                                                             |
| [colorHsbEasingAt](#colorHsbEasingAt) | Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.                                                                                                                              |
| [configure](#configure)               | Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [fade](#fade)                         | Apply an opacity fade command to the 2D (3D) object and its descendants.                                                                                                                                                           |
| [fadeEasingAt](#fadeEasingAt)         | Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.                                                                                                                                  |
| [getChild](#getChild)                 | Return the child at an index of a 3D parent object, such as one unit of a text.                                                                                                                                                    |
| [info](#info)                         | Return the 2D (3D) object's identity, hierarchy and configuration information.                                                                                                                                                     |
| [isActive](#isActive)                 | Return whether the 2D (3D) object has active commands at a time.                                                                                                                                                                   |
| [opacityAt](#opacityAt)               | Sample the 2D (3D) object's opacity at a time.                                                                                                                                                                                     |
| [parent](#parent)                     | Return the 2D (3D) object's parent in its scene tree, when present.                                                                                                                                                                |
| [positionAt](#positionAt)             | Sample the 2D (3D) object's local position at a time.                                                                                                                                                                              |
| [positionXAt](#positionXAt)           | Sample the 3D object's local X position at a time.                                                                                                                                                                                 |
| [positionYAt](#positionYAt)           | Sample the 3D object's local Y position at a time.                                                                                                                                                                                 |
| [positionZAt](#positionZAt)           | Sample the 3D object's local Z position at a time.                                                                                                                                                                                 |
| [removeChild](#removeChild)           | Remove a child by index from a 3D parent object and return the updated object.                                                                                                                                                     |
| [removeChildren](#removeChildren)     | Remove several children by index from a 3D parent object and return the updated object.                                                                                                                                            |
| [rotationAt](#rotationAt)             | Sample the 2D (3D) object's local rotation at a time.                                                                                                                                                                              |
| [rotationXAt](#rotationXAt)           | Sample the 3D object's local X rotation at a time.                                                                                                                                                                                 |
| [rotationYAt](#rotationYAt)           | Sample the 3D object's local Y rotation at a time.                                                                                                                                                                                 |
| [rotationZAt](#rotationZAt)           | Sample the 3D object's local Z rotation at a time.                                                                                                                                                                                 |
| [scaleAt](#scaleAt)                   | Sample the 2D (3D) object's local scale at a time.                                                                                                                                                                                 |
| [scaleXAt](#scaleXAt)                 | Sample the 3D object's local X scale at a time.                                                                                                                                                                                    |
| [scaleYAt](#scaleYAt)                 | Sample the 3D object's local Y scale at a time.                                                                                                                                                                                    |
| [scaleZAt](#scaleZAt)                 | Sample the 3D object's local Z scale at a time.                                                                                                                                                                                    |
| [setExclude](#setExclude)             | Set whether the 2D (3D) object is excluded from output.                                                                                                                                                                            |
| [stateAt](#stateAt)                   | Sample a 3D object node's world transform, opacity and depth state at a time.                                                                                                                                                      |
| [timeRange](#timeRange)               | Return the 2D (3D) object subtree's keyframed time span.                                                                                                                                                                           |
| [worldAnchorAt](#worldAnchorAt)       | Sample the 2D (3D) object's world anchor at a time.                                                                                                                                                                                |
| [worldColorAt](#worldColorAt)         | Sample the 2D (3D) object's world color at a time.                                                                                                                                                                                 |
| [worldOpacityAt](#worldOpacityAt)     | Sample the 2D (3D) object's world opacity at a time.                                                                                                                                                                               |
| [worldPositionAt](#worldPositionAt)   | Sample the 2D (3D) object's world position at a time.                                                                                                                                                                              |
| [worldRotationAt](#worldRotationAt)   | Sample the 2D (3D) object's world rotation at a time.                                                                                                                                                                              |
| [worldScaleAt](#worldScaleAt)         | Sample the 2D (3D) object's world scale at a time.                                                                                                                                                                                 |

## addChild {#addChild}

Append a child object to a 3D parent object and return the updated object.

::: code-group

```ts [TypeScript]
const result = object3d.addChild(child);
```

```ts [WebAssembly]
const result = object3d.addChild(options);
```

```csharp [C#]
var result = object3d.AddChild(child);
```

```java [Java]
var result = object3d.addChild(child);
```

```python [Python]
result = object3d.add_child(child)
```

```go [Go]
result, _, err := object3d.AddChild(ctx, options.Object3dAddChildOptions{Child: child})
```

```rust [Rust]
let result = object3d.add_child(Object3dAddChildOptions::new(child))?;
```

```cpp [C++]
auto result = object3d.add_child(child);
```

:::

**Parameters** (the fields of `Object3dAddChildOptions`)

| Name                                                                            | Type                                               | Required | Description                                                            |
| ------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)   | [Node3dChild](/reference/sdk/models/n#Node3dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d)       | yes      | The 3D object to update.                                               |

**Returns** [Object3d](/reference/sdk/classes/object3d): Append a child object to a 3D parent object and return the updated object.

## addChildren {#addChildren}

Append several children to a 3D parent object and return the updated object.

::: code-group

```ts [TypeScript]
const result = object3d.addChildren(children);
```

```ts [WebAssembly]
const result = object3d.addChildren(options);
```

```csharp [C#]
var result = object3d.AddChildren(children);
```

```java [Java]
var result = object3d.addChildren(children);
```

```python [Python]
result = object3d.add_children(children)
```

```go [Go]
result, _, err := object3d.AddChildren(ctx, options.Object3dAddChildrenOptions{Children: children})
```

```rust [Rust]
let result = object3d.add_children(Object3dAddChildrenOptions::new(children))?;
```

```cpp [C++]
auto result = object3d.add_children(children);
```

:::

**Parameters** (the fields of `Object3dAddChildrenOptions`)

| Name                                                                                | Type                                                 | Required | Description                                                                 |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node3dChild](/reference/sdk/models/n#Node3dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)     | [Object3d](/reference/sdk/models/o#Object3d)         | yes      | The 3D object to update.                                                    |

**Returns** [Object3d](/reference/sdk/classes/object3d): Append several children to a 3D parent object and return the updated object.

## anchorAt {#anchorAt}

Sample the 2D (3D) object's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = object3d.anchorAt(time);
```

```ts [WebAssembly]
const result = object3d.anchorAt(options);
```

```csharp [C#]
var result = object3d.AnchorAt(time);
```

```java [Java]
var result = object3d.anchorAt(time);
```

```python [Python]
result = object3d.anchor_at(time)
```

```go [Go]
result, _, err := object3d.AnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 2D (3D) object's local anchor at a time.

## anchorXAt {#anchorXAt}

Sample the 3D object's local X anchor at a time.

::: code-group

```ts [TypeScript]
const result = object3d.anchorXAt(time);
```

```ts [WebAssembly]
const result = object3d.anchorXAt(options);
```

```csharp [C#]
var result = object3d.AnchorXAt(time);
```

```java [Java]
var result = object3d.anchorXAt(time);
```

```python [Python]
result = object3d.anchor_x_at(time)
```

```go [Go]
result, _, err := object3d.AnchorXAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.anchor_x_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.anchor_x_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local X anchor at a time.

## anchorYAt {#anchorYAt}

Sample the 3D object's local Y anchor at a time.

::: code-group

```ts [TypeScript]
const result = object3d.anchorYAt(time);
```

```ts [WebAssembly]
const result = object3d.anchorYAt(options);
```

```csharp [C#]
var result = object3d.AnchorYAt(time);
```

```java [Java]
var result = object3d.anchorYAt(time);
```

```python [Python]
result = object3d.anchor_y_at(time)
```

```go [Go]
result, _, err := object3d.AnchorYAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.anchor_y_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.anchor_y_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local Y anchor at a time.

## anchorZAt {#anchorZAt}

Sample the 3D object's local Z anchor at a time.

::: code-group

```ts [TypeScript]
const result = object3d.anchorZAt(time);
```

```ts [WebAssembly]
const result = object3d.anchorZAt(options);
```

```csharp [C#]
var result = object3d.AnchorZAt(time);
```

```java [Java]
var result = object3d.anchorZAt(time);
```

```python [Python]
result = object3d.anchor_z_at(time)
```

```go [Go]
result, _, err := object3d.AnchorZAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.anchor_z_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.anchor_z_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local Z anchor at a time.

## color {#color}

Apply a color command to the 2D (3D) object and its descendants.

::: code-group

```ts [TypeScript]
object3d.color(time, color);
object3d.color(startTime, endTime, startColor, endColor);
object3d.color(easing, startTime, endTime, startColor, endColor);
```

```ts [WebAssembly]
object3d.color(options);
```

```csharp [C#]
object3d.Color(time, color);
object3d.Color(startTime, endTime, startColor, endColor);
object3d.Color(easing, startTime, endTime, startColor, endColor);
```

```java [Java]
object3d.color(time, color);
object3d.color(startTime, endTime, startColor, endColor);
object3d.color(easing, startTime, endTime, startColor, endColor);
```

```python [Python]
object3d.color(time, color)
object3d.color(startTime, endTime, startColor, endColor)
object3d.color(easing, startTime, endTime, startColor, endColor)
```

```go [Go]
_, err := object3d.Color(ctx, options.Object3dColorOptions{StartTime: startTime})
```

```rust [Rust]
object3d.color(Object3dColorOptions::new(start_time))?;
```

```cpp [C++]
object3d.color(time, color);
object3d.color(start_time, end_time, start_color, end_color);
object3d.color(easing, start_time, end_time, start_color, end_color);
```

:::

**Parameters** (the fields of `Object3dColorOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | A constant color value.                 |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the end.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the start.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** nothing.

## colorAt {#colorAt}

Sample the 2D (3D) object's color at a time.

::: code-group

```ts [TypeScript]
const result = object3d.colorAt(time);
```

```ts [WebAssembly]
const result = object3d.colorAt(options);
```

```csharp [C#]
var result = object3d.ColorAt(time);
```

```java [Java]
var result = object3d.colorAt(time);
```

```python [Python]
result = object3d.color_at(time)
```

```go [Go]
result, _, err := object3d.ColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2D (3D) object's color at a time.

## colorEasingAt {#colorEasingAt}

Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.

::: code-group

```ts [TypeScript]
const result = object3d.colorEasingAt(time);
```

```ts [WebAssembly]
const result = object3d.colorEasingAt(options);
```

```csharp [C#]
var result = object3d.ColorEasingAt(time);
```

```java [Java]
var result = object3d.colorEasingAt(time);
```

```python [Python]
result = object3d.color_easing_at(time)
```

```go [Go]
result, _, err := object3d.ColorEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.color_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.color_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.

## colorHsb {#colorHsb}

Apply a color-HSB command to the 2D (3D) object and its descendants.

::: code-group

```ts [TypeScript]
object3d.colorHsb(time, color);
object3d.colorHsb(startTime, endTime, startColor, endColor);
object3d.colorHsb(easing, startTime, endTime, startColor, endColor);
```

```ts [WebAssembly]
object3d.colorHsb(options);
```

```csharp [C#]
object3d.ColorHsb(time, color);
object3d.ColorHsb(startTime, endTime, startColor, endColor);
object3d.ColorHsb(easing, startTime, endTime, startColor, endColor);
```

```java [Java]
object3d.colorHsb(time, color);
object3d.colorHsb(startTime, endTime, startColor, endColor);
object3d.colorHsb(easing, startTime, endTime, startColor, endColor);
```

```python [Python]
object3d.color_hsb(time, color)
object3d.color_hsb(startTime, endTime, startColor, endColor)
object3d.color_hsb(easing, startTime, endTime, startColor, endColor)
```

```go [Go]
_, err := object3d.ColorHsb(ctx, options.Object3dColorOptions{StartTime: startTime})
```

```rust [Rust]
object3d.color_hsb(Object3dColorOptions::new(start_time))?;
```

```cpp [C++]
object3d.color_hsb(time, color);
object3d.color_hsb(start_time, end_time, start_color, end_color);
object3d.color_hsb(easing, start_time, end_time, start_color, end_color);
```

:::

**Parameters** (the fields of `Object3dColorOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | A constant color value.                 |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the end.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the start.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** nothing.

## colorHsbAt {#colorHsbAt}

Sample the 2D (3D) object's color-HSB value at a time.

::: code-group

```ts [TypeScript]
const result = object3d.colorHsbAt(time);
```

```ts [WebAssembly]
const result = object3d.colorHsbAt(options);
```

```csharp [C#]
var result = object3d.ColorHsbAt(time);
```

```java [Java]
var result = object3d.colorHsbAt(time);
```

```python [Python]
result = object3d.color_hsb_at(time)
```

```go [Go]
result, _, err := object3d.ColorHsbAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.color_hsb_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.color_hsb_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2D (3D) object's color-HSB value at a time.

## colorHsbEasingAt {#colorHsbEasingAt}

Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.

::: code-group

```ts [TypeScript]
const result = object3d.colorHsbEasingAt(time);
```

```ts [WebAssembly]
const result = object3d.colorHsbEasingAt(options);
```

```csharp [C#]
var result = object3d.ColorHsbEasingAt(time);
```

```java [Java]
var result = object3d.colorHsbEasingAt(time);
```

```python [Python]
result = object3d.color_hsb_easing_at(time)
```

```go [Go]
result, _, err := object3d.ColorHsbEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.color_hsb_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.color_hsb_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.

## configure {#configure}

Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = object3d.configure();
```

```ts [WebAssembly]
const result = object3d.configure();
```

```csharp [C#]
var result = object3d.Configure();
```

```java [Java]
var result = object3d.configure();
```

```python [Python]
result = object3d.configure()
```

```go [Go]
result, _, err := object3d.Configure(ctx)
```

```rust [Rust]
let result = object3d.configure()?;
```

```cpp [C++]
auto result = object3d.configure();
```

:::

**Parameters**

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

**Returns** [Object3dInfo](/reference/sdk/models/o#Object3dInfo): Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## fade {#fade}

Apply an opacity fade command to the 2D (3D) object and its descendants.

::: code-group

```ts [TypeScript]
object3d.fade(time, fade);
object3d.fade(startTime, endTime, startFade, endFade);
object3d.fade(easing, startTime, endTime, startFade, endFade);
```

```ts [WebAssembly]
object3d.fade(options);
```

```csharp [C#]
object3d.Fade(time, fade);
object3d.Fade(startTime, endTime, startFade, endFade);
object3d.Fade(easing, startTime, endTime, startFade, endFade);
```

```java [Java]
object3d.fade(time, fade);
object3d.fade(startTime, endTime, startFade, endFade);
object3d.fade(easing, startTime, endTime, startFade, endFade);
```

```python [Python]
object3d.fade(time, fade)
object3d.fade(startTime, endTime, startFade, endFade)
object3d.fade(easing, startTime, endTime, startFade, endFade)
```

```go [Go]
_, err := object3d.Fade(ctx, options.Object3dFadeOptions{StartTime: startTime})
```

```rust [Rust]
object3d.fade(Object3dFadeOptions::new(start_time))?;
```

```cpp [C++]
object3d.fade(time, fade);
object3d.fade(start_time, end_time, start_fade, end_fade);
object3d.fade(easing, start_time, end_time, start_fade, end_fade);
```

:::

**Parameters** (the fields of `Object3dFadeOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                     |          | The opacity at the end.                 |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | `number` \| `null`                                     |          | A constant opacity value.               |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number` \| `null`                                     |          | The opacity at the start.               |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** nothing.

## fadeEasingAt {#fadeEasingAt}

Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.

::: code-group

```ts [TypeScript]
const result = object3d.fadeEasingAt(time);
```

```ts [WebAssembly]
const result = object3d.fadeEasingAt(options);
```

```csharp [C#]
var result = object3d.FadeEasingAt(time);
```

```java [Java]
var result = object3d.fadeEasingAt(time);
```

```python [Python]
result = object3d.fade_easing_at(time)
```

```go [Go]
result, _, err := object3d.FadeEasingAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.fade_easing_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.fade_easing_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.

## getChild {#getChild}

Return the child at an index of a 3D parent object, such as one unit of a text.

::: code-group

```ts [TypeScript]
const result = object3d.getChild(index);
```

```ts [WebAssembly]
const result = object3d.getChild(options);
```

```csharp [C#]
var result = object3d.GetChild(index);
```

```java [Java]
var result = object3d.getChild(index);
```

```python [Python]
result = object3d.get_child(index)
```

```go [Go]
result, _, err := object3d.GetChild(ctx, options.Object3dGetChildOptions{Index: index})
```

```rust [Rust]
let result = object3d.get_child(Object3dGetChildOptions::new(index))?;
```

```cpp [C++]
auto result = object3d.get_child(index);
```

:::

**Parameters** (the fields of `Object3dGetChildOptions`)

| Name                                                                            | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D parent object.       |

**Returns** [Node3d](/reference/sdk/classes/node3d): Return the child at an index of a 3D parent object, such as one unit of a text.

## info {#info}

Return the 2D (3D) object's identity, hierarchy and configuration information.

::: code-group

```ts [TypeScript]
const result = object3d.info();
```

```ts [WebAssembly]
const result = object3d.info();
```

```csharp [C#]
var result = object3d.Info();
```

```java [Java]
var result = object3d.info();
```

```python [Python]
result = object3d.info()
```

```go [Go]
result, _, err := object3d.Info(ctx)
```

```rust [Rust]
let result = object3d.info()?;
```

```cpp [C++]
auto result = object3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Object3dInfo](/reference/sdk/models/o#Object3dInfo): Return the 2D (3D) object's identity, hierarchy and configuration information.

## isActive {#isActive}

Return whether the 2D (3D) object has active commands at a time.

::: code-group

```ts [TypeScript]
const result = object3d.isActive(time);
```

```ts [WebAssembly]
const result = object3d.isActive(options);
```

```csharp [C#]
var result = object3d.IsActive(time);
```

```java [Java]
var result = object3d.isActive(time);
```

```python [Python]
result = object3d.is_active(time)
```

```go [Go]
result, _, err := object3d.IsActive(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.is_active(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.is_active(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `boolean`: Return whether the 2D (3D) object has active commands at a time.

## opacityAt {#opacityAt}

Sample the 2D (3D) object's opacity at a time.

::: code-group

```ts [TypeScript]
const result = object3d.opacityAt(time);
```

```ts [WebAssembly]
const result = object3d.opacityAt(options);
```

```csharp [C#]
var result = object3d.OpacityAt(time);
```

```java [Java]
var result = object3d.opacityAt(time);
```

```python [Python]
result = object3d.opacity_at(time)
```

```go [Go]
result, _, err := object3d.OpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D (3D) object's opacity at a time.

## parent {#parent}

Return the 2D (3D) object's parent in its scene tree, when present.

::: code-group

```ts [TypeScript]
const result = object3d.parent();
const result = object3d.parent(scene);
const result = object3d.parent(scene, options);
```

```ts [WebAssembly]
const result = object3d.parent(options);
```

```csharp [C#]
var result = object3d.Parent();
var result = object3d.Parent(scene);
var result = object3d.Parent(scene, options);
```

```java [Java]
var result = object3d.parent();
var result = object3d.parent(scene);
var result = object3d.parent(scene, options);
```

```python [Python]
result = object3d.parent()
result = object3d.parent(scene)
result = object3d.parent(scene, options)
```

```go [Go]
result, _, err := object3d.Parent(ctx, options.ParentOptions{})
```

```rust [Rust]
let result = object3d.parent(ParentOptions::default())?;
```

```cpp [C++]
auto result = object3d.parent();
auto result = object3d.parent(scene);
auto result = object3d.parent(scene, options);
```

:::

**Parameters** (the fields of `ParentOptions`)

| Name                                                                              | Type                                                   | Required | Description                                             |
| --------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)     | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The child object.                                       |
| `child3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child3d` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The child 3D object.                                    |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null`   |          | The root scene, when resolving a scene child parent.    |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null`   |          | The root 3D scene, when resolving a scene child parent. |

**Returns** [OptionalObject3dResult](/reference/sdk/models/o#OptionalObject3dResult): Return the 2D (3D) object's parent in its scene tree, when present.

## positionAt {#positionAt}

Sample the 2D (3D) object's local position at a time.

::: code-group

```ts [TypeScript]
const result = object3d.positionAt(time);
```

```ts [WebAssembly]
const result = object3d.positionAt(options);
```

```csharp [C#]
var result = object3d.PositionAt(time);
```

```java [Java]
var result = object3d.positionAt(time);
```

```python [Python]
result = object3d.position_at(time)
```

```go [Go]
result, _, err := object3d.PositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 2D (3D) object's local position at a time.

## positionXAt {#positionXAt}

Sample the 3D object's local X position at a time.

::: code-group

```ts [TypeScript]
const result = object3d.positionXAt(time);
```

```ts [WebAssembly]
const result = object3d.positionXAt(options);
```

```csharp [C#]
var result = object3d.PositionXAt(time);
```

```java [Java]
var result = object3d.positionXAt(time);
```

```python [Python]
result = object3d.position_x_at(time)
```

```go [Go]
result, _, err := object3d.PositionXAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.position_x_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.position_x_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local X position at a time.

## positionYAt {#positionYAt}

Sample the 3D object's local Y position at a time.

::: code-group

```ts [TypeScript]
const result = object3d.positionYAt(time);
```

```ts [WebAssembly]
const result = object3d.positionYAt(options);
```

```csharp [C#]
var result = object3d.PositionYAt(time);
```

```java [Java]
var result = object3d.positionYAt(time);
```

```python [Python]
result = object3d.position_y_at(time)
```

```go [Go]
result, _, err := object3d.PositionYAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.position_y_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.position_y_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local Y position at a time.

## positionZAt {#positionZAt}

Sample the 3D object's local Z position at a time.

::: code-group

```ts [TypeScript]
const result = object3d.positionZAt(time);
```

```ts [WebAssembly]
const result = object3d.positionZAt(options);
```

```csharp [C#]
var result = object3d.PositionZAt(time);
```

```java [Java]
var result = object3d.positionZAt(time);
```

```python [Python]
result = object3d.position_z_at(time)
```

```go [Go]
result, _, err := object3d.PositionZAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.position_z_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.position_z_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local Z position at a time.

## removeChild {#removeChild}

Remove a child by index from a 3D parent object and return the updated object.

::: code-group

```ts [TypeScript]
const result = object3d.removeChild(index);
```

```ts [WebAssembly]
const result = object3d.removeChild(options);
```

```csharp [C#]
var result = object3d.RemoveChild(index);
```

```java [Java]
var result = object3d.removeChild(index);
```

```python [Python]
result = object3d.remove_child(index)
```

```go [Go]
result, _, err := object3d.RemoveChild(ctx, options.Object3dRemoveChildOptions{Index: index})
```

```rust [Rust]
let result = object3d.remove_child(Object3dRemoveChildOptions::new(index))?;
```

```cpp [C++]
auto result = object3d.remove_child(index);
```

:::

**Parameters** (the fields of `Object3dRemoveChildOptions`)

| Name                                                                            | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.    |

**Returns** [Object3d](/reference/sdk/classes/object3d): Remove a child by index from a 3D parent object and return the updated object.

## removeChildren {#removeChildren}

Remove several children by index from a 3D parent object and return the updated object.

::: code-group

```ts [TypeScript]
const result = object3d.removeChildren(indexes);
```

```ts [WebAssembly]
const result = object3d.removeChildren(options);
```

```csharp [C#]
var result = object3d.RemoveChildren(indexes);
```

```java [Java]
var result = object3d.removeChildren(indexes);
```

```python [Python]
result = object3d.remove_children(indexes)
```

```go [Go]
result, _, err := object3d.RemoveChildren(ctx, options.Object3dRemoveChildrenOptions{Indexes: indexes})
```

```rust [Rust]
let result = object3d.remove_children(Object3dRemoveChildrenOptions::new(indexes))?;
```

```cpp [C++]
auto result = object3d.remove_children(indexes);
```

:::

**Parameters** (the fields of `Object3dRemoveChildrenOptions`)

| Name                                                                              | Type                                         | Required | Description                   |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                  | yes      | The zero-based child indexes. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.      |

**Returns** [Object3d](/reference/sdk/classes/object3d): Remove several children by index from a 3D parent object and return the updated object.

## rotationAt {#rotationAt}

Sample the 2D (3D) object's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = object3d.rotationAt(time);
```

```ts [WebAssembly]
const result = object3d.rotationAt(options);
```

```csharp [C#]
var result = object3d.RotationAt(time);
```

```java [Java]
var result = object3d.rotationAt(time);
```

```python [Python]
result = object3d.rotation_at(time)
```

```go [Go]
result, _, err := object3d.RotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 2D (3D) object's local rotation at a time.

## rotationXAt {#rotationXAt}

Sample the 3D object's local X rotation at a time.

::: code-group

```ts [TypeScript]
const result = object3d.rotationXAt(time);
```

```ts [WebAssembly]
const result = object3d.rotationXAt(options);
```

```csharp [C#]
var result = object3d.RotationXAt(time);
```

```java [Java]
var result = object3d.rotationXAt(time);
```

```python [Python]
result = object3d.rotation_x_at(time)
```

```go [Go]
result, _, err := object3d.RotationXAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.rotation_x_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.rotation_x_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local X rotation at a time.

## rotationYAt {#rotationYAt}

Sample the 3D object's local Y rotation at a time.

::: code-group

```ts [TypeScript]
const result = object3d.rotationYAt(time);
```

```ts [WebAssembly]
const result = object3d.rotationYAt(options);
```

```csharp [C#]
var result = object3d.RotationYAt(time);
```

```java [Java]
var result = object3d.rotationYAt(time);
```

```python [Python]
result = object3d.rotation_y_at(time)
```

```go [Go]
result, _, err := object3d.RotationYAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.rotation_y_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.rotation_y_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local Y rotation at a time.

## rotationZAt {#rotationZAt}

Sample the 3D object's local Z rotation at a time.

::: code-group

```ts [TypeScript]
const result = object3d.rotationZAt(time);
```

```ts [WebAssembly]
const result = object3d.rotationZAt(options);
```

```csharp [C#]
var result = object3d.RotationZAt(time);
```

```java [Java]
var result = object3d.rotationZAt(time);
```

```python [Python]
result = object3d.rotation_z_at(time)
```

```go [Go]
result, _, err := object3d.RotationZAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.rotation_z_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.rotation_z_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local Z rotation at a time.

## scaleAt {#scaleAt}

Sample the 2D (3D) object's local scale at a time.

::: code-group

```ts [TypeScript]
const result = object3d.scaleAt(time);
```

```ts [WebAssembly]
const result = object3d.scaleAt(options);
```

```csharp [C#]
var result = object3d.ScaleAt(time);
```

```java [Java]
var result = object3d.scaleAt(time);
```

```python [Python]
result = object3d.scale_at(time)
```

```go [Go]
result, _, err := object3d.ScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 2D (3D) object's local scale at a time.

## scaleXAt {#scaleXAt}

Sample the 3D object's local X scale at a time.

::: code-group

```ts [TypeScript]
const result = object3d.scaleXAt(time);
```

```ts [WebAssembly]
const result = object3d.scaleXAt(options);
```

```csharp [C#]
var result = object3d.ScaleXAt(time);
```

```java [Java]
var result = object3d.scaleXAt(time);
```

```python [Python]
result = object3d.scale_x_at(time)
```

```go [Go]
result, _, err := object3d.ScaleXAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.scale_x_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.scale_x_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local X scale at a time.

## scaleYAt {#scaleYAt}

Sample the 3D object's local Y scale at a time.

::: code-group

```ts [TypeScript]
const result = object3d.scaleYAt(time);
```

```ts [WebAssembly]
const result = object3d.scaleYAt(options);
```

```csharp [C#]
var result = object3d.ScaleYAt(time);
```

```java [Java]
var result = object3d.scaleYAt(time);
```

```python [Python]
result = object3d.scale_y_at(time)
```

```go [Go]
result, _, err := object3d.ScaleYAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.scale_y_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.scale_y_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local Y scale at a time.

## scaleZAt {#scaleZAt}

Sample the 3D object's local Z scale at a time.

::: code-group

```ts [TypeScript]
const result = object3d.scaleZAt(time);
```

```ts [WebAssembly]
const result = object3d.scaleZAt(options);
```

```csharp [C#]
var result = object3d.ScaleZAt(time);
```

```java [Java]
var result = object3d.scaleZAt(time);
```

```python [Python]
result = object3d.scale_z_at(time)
```

```go [Go]
result, _, err := object3d.ScaleZAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.scale_z_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.scale_z_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3D object's local Z scale at a time.

## setExclude {#setExclude}

Set whether the 2D (3D) object is excluded from output.

::: code-group

```ts [TypeScript]
object3d.setExclude(exclude);
```

```ts [WebAssembly]
object3d.setExclude(options);
```

```csharp [C#]
object3d.SetExclude(exclude);
```

```java [Java]
object3d.setExclude(exclude);
```

```python [Python]
object3d.set_exclude(exclude)
```

```go [Go]
_, err := object3d.SetExclude(ctx, options.Object3dExcludeOptions{Exclude: exclude})
```

```rust [Rust]
object3d.set_exclude(Object3dExcludeOptions::new(exclude))?;
```

```cpp [C++]
object3d.set_exclude(exclude);
```

:::

**Parameters** (the fields of `Object3dExcludeOptions`)

| Name                                                                              | Type                                         | Required | Description                                 |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean`                                    | yes      | Whether the object is excluded from output. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.                    |

**Returns** nothing.

## stateAt {#stateAt}

Sample a 3D object node's world transform, opacity and depth state at a time.

::: code-group

```ts [TypeScript]
const result = object3d.stateAt(time);
```

```ts [WebAssembly]
const result = object3d.stateAt(options);
```

```csharp [C#]
var result = object3d.StateAt(time);
```

```java [Java]
var result = object3d.stateAt(time);
```

```python [Python]
result = object3d.state_at(time)
```

```go [Go]
result, _, err := object3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = object3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Object3dState](/reference/sdk/models/o#Object3dState): The sampled 3D object state

## timeRange {#timeRange}

Return the 2D (3D) object subtree's keyframed time span.

::: code-group

```ts [TypeScript]
const result = object3d.timeRange();
```

```ts [WebAssembly]
const result = object3d.timeRange();
```

```csharp [C#]
var result = object3d.TimeRange();
```

```java [Java]
var result = object3d.timeRange();
```

```python [Python]
result = object3d.time_range()
```

```go [Go]
result, _, err := object3d.TimeRange(ctx)
```

```rust [Rust]
let result = object3d.time_range()?;
```

```cpp [C++]
auto result = object3d.time_range();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect. |

**Returns** [TimeRangeResult](/reference/sdk/models/t#TimeRangeResult): Return the 2D (3D) object subtree's keyframed time span.

## worldAnchorAt {#worldAnchorAt}

Sample the 2D (3D) object's world anchor at a time.

::: code-group

```ts [TypeScript]
const result = object3d.worldAnchorAt(time);
```

```ts [WebAssembly]
const result = object3d.worldAnchorAt(options);
```

```csharp [C#]
var result = object3d.WorldAnchorAt(time);
```

```java [Java]
var result = object3d.worldAnchorAt(time);
```

```python [Python]
result = object3d.world_anchor_at(time)
```

```go [Go]
result, _, err := object3d.WorldAnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.world_anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.world_anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 2D (3D) object's world anchor at a time.

## worldColorAt {#worldColorAt}

Sample the 2D (3D) object's world color at a time.

::: code-group

```ts [TypeScript]
const result = object3d.worldColorAt(time);
```

```ts [WebAssembly]
const result = object3d.worldColorAt(options);
```

```csharp [C#]
var result = object3d.WorldColorAt(time);
```

```java [Java]
var result = object3d.worldColorAt(time);
```

```python [Python]
result = object3d.world_color_at(time)
```

```go [Go]
result, _, err := object3d.WorldColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.world_color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.world_color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2D (3D) object's world color at a time.

## worldOpacityAt {#worldOpacityAt}

Sample the 2D (3D) object's world opacity at a time.

::: code-group

```ts [TypeScript]
const result = object3d.worldOpacityAt(time);
```

```ts [WebAssembly]
const result = object3d.worldOpacityAt(options);
```

```csharp [C#]
var result = object3d.WorldOpacityAt(time);
```

```java [Java]
var result = object3d.worldOpacityAt(time);
```

```python [Python]
result = object3d.world_opacity_at(time)
```

```go [Go]
result, _, err := object3d.WorldOpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.world_opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.world_opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D (3D) object's world opacity at a time.

## worldPositionAt {#worldPositionAt}

Sample the 2D (3D) object's world position at a time.

::: code-group

```ts [TypeScript]
const result = object3d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = object3d.worldPositionAt(options);
```

```csharp [C#]
var result = object3d.WorldPositionAt(time);
```

```java [Java]
var result = object3d.worldPositionAt(time);
```

```python [Python]
result = object3d.world_position_at(time)
```

```go [Go]
result, _, err := object3d.WorldPositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.world_position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.world_position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 2D (3D) object's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 2D (3D) object's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = object3d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = object3d.worldRotationAt(options);
```

```csharp [C#]
var result = object3d.WorldRotationAt(time);
```

```java [Java]
var result = object3d.worldRotationAt(time);
```

```python [Python]
result = object3d.world_rotation_at(time)
```

```go [Go]
result, _, err := object3d.WorldRotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.world_rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 2D (3D) object's world rotation at a time.

## worldScaleAt {#worldScaleAt}

Sample the 2D (3D) object's world scale at a time.

::: code-group

```ts [TypeScript]
const result = object3d.worldScaleAt(time);
```

```ts [WebAssembly]
const result = object3d.worldScaleAt(options);
```

```csharp [C#]
var result = object3d.WorldScaleAt(time);
```

```java [Java]
var result = object3d.worldScaleAt(time);
```

```python [Python]
result = object3d.world_scale_at(time)
```

```go [Go]
result, _, err := object3d.WorldScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = object3d.world_scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object3d.world_scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 2D (3D) object's world scale at a time.
