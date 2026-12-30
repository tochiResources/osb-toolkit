---
title: Object2d
outline: [2]
---

# Object2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Derived classes: [Node2d](/reference/sdk/classes/node2d), [StoryboardObjectScene2d](/reference/sdk/classes/storyboardobjectscene2d).

| Method                                | Summary                                                                                                                                                                                                                            |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [addChild](#addChild)                 | Append a child object to a 2D parent object and return the updated object.                                                                                                                                                         |
| [addChildren](#addChildren)           | Append several children to a 2D parent object and return the updated object.                                                                                                                                                       |
| [anchorAt](#anchorAt)                 | Sample the 2D object's local anchor at a time.                                                                                                                                                                                     |
| [anchorXAt](#anchorXAt)               | Sample the 2D object's local X anchor at a time.                                                                                                                                                                                   |
| [anchorYAt](#anchorYAt)               | Sample the 2D object's local Y anchor at a time.                                                                                                                                                                                   |
| [color](#color)                       | Apply a color command to the 2D object and its descendants.                                                                                                                                                                        |
| [colorAt](#colorAt)                   | Sample the 2D object's color at a time.                                                                                                                                                                                            |
| [colorEasingAt](#colorEasingAt)       | Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.                                                                                                                                 |
| [colorHsb](#colorHsb)                 | Apply a color-HSB command to the 2D object and its descendants.                                                                                                                                                                    |
| [colorHsbAt](#colorHsbAt)             | Sample the 2D object's color-HSB value at a time.                                                                                                                                                                                  |
| [colorHsbEasingAt](#colorHsbEasingAt) | Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.                                                                                                                              |
| [configure](#configure)               | Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [fade](#fade)                         | Apply an opacity fade command to the 2D object and its descendants.                                                                                                                                                                |
| [fadeEasingAt](#fadeEasingAt)         | Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.                                                                                                                                  |
| [getChild](#getChild)                 | Return the child at an index of a 2D parent object, such as one unit of a text.                                                                                                                                                    |
| [info](#info)                         | Return the 2D object's identity, hierarchy and configuration information.                                                                                                                                                          |
| [isActive](#isActive)                 | Return whether the 2D object has active commands at a time.                                                                                                                                                                        |
| [opacityAt](#opacityAt)               | Sample the 2D object's opacity at a time.                                                                                                                                                                                          |
| [parent](#parent)                     | Return the 2D object's parent in its scene tree, when present.                                                                                                                                                                     |
| [positionAt](#positionAt)             | Sample the 2D object's local position at a time.                                                                                                                                                                                   |
| [positionXAt](#positionXAt)           | Sample the 2D object's local X position at a time.                                                                                                                                                                                 |
| [positionYAt](#positionYAt)           | Sample the 2D object's local Y position at a time.                                                                                                                                                                                 |
| [removeChild](#removeChild)           | Remove a child by index from a 2D parent object and return the updated object.                                                                                                                                                     |
| [removeChildren](#removeChildren)     | Remove several children by index from a 2D parent object and return the updated object.                                                                                                                                            |
| [rotationAt](#rotationAt)             | Sample the 2D object's local rotation at a time.                                                                                                                                                                                   |
| [rotationXAt](#rotationXAt)           | Sample the 2D object's local X rotation at a time.                                                                                                                                                                                 |
| [rotationYAt](#rotationYAt)           | Sample the 2D object's local Y rotation at a time.                                                                                                                                                                                 |
| [scaleAt](#scaleAt)                   | Sample the 2D object's local scale at a time.                                                                                                                                                                                      |
| [scaleXAt](#scaleXAt)                 | Sample the 2D object's local X scale at a time.                                                                                                                                                                                    |
| [scaleYAt](#scaleYAt)                 | Sample the 2D object's local Y scale at a time.                                                                                                                                                                                    |
| [setExclude](#setExclude)             | Set whether the 2D object is excluded from output.                                                                                                                                                                                 |
| [stateAt](#stateAt)                   | Sample a 2D object node's transform, opacity and color state at a time.                                                                                                                                                            |
| [timeRange](#timeRange)               | Return the 2D object subtree's keyframed time span.                                                                                                                                                                                |
| [worldAnchorAt](#worldAnchorAt)       | Sample the 2D object's world anchor at a time.                                                                                                                                                                                     |
| [worldColorAt](#worldColorAt)         | Sample the 2D object's world color at a time.                                                                                                                                                                                      |
| [worldOpacityAt](#worldOpacityAt)     | Sample the 2D object's world opacity at a time.                                                                                                                                                                                    |
| [worldPositionAt](#worldPositionAt)   | Sample the 2D object's world position at a time.                                                                                                                                                                                   |
| [worldRotationAt](#worldRotationAt)   | Sample the 2D object's world rotation at a time.                                                                                                                                                                                   |
| [worldScaleAt](#worldScaleAt)         | Sample the 2D object's world scale at a time.                                                                                                                                                                                      |

## addChild {#addChild}

Append a child object to a 2D parent object and return the updated object.

::: code-group

```ts [TypeScript]
const result = object2d.addChild(child);
```

```ts [WebAssembly]
const result = object2d.addChild(options);
```

```csharp [C#]
var result = object2d.AddChild(child);
```

```java [Java]
var result = object2d.addChild(child);
```

```python [Python]
result = object2d.add_child(child)
```

```go [Go]
result, _, err := object2d.AddChild(ctx, options.Object2dAddChildOptions{Child: child})
```

```rust [Rust]
let result = object2d.add_child(Object2dAddChildOptions::new(child))?;
```

```cpp [C++]
auto result = object2d.add_child(child);
```

:::

**Parameters** (the fields of `Object2dAddChildOptions`)

| Name                                                                            | Type                                               | Required | Description                                                            |
| ------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)   | [Node2dChild](/reference/sdk/models/n#Node2dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d)       | yes      | The 2D object to update.                                               |

**Returns** [Object2d](/reference/sdk/classes/object2d): Append a child object to a 2D parent object and return the updated object.

## addChildren {#addChildren}

Append several children to a 2D parent object and return the updated object.

::: code-group

```ts [TypeScript]
const result = object2d.addChildren(children);
```

```ts [WebAssembly]
const result = object2d.addChildren(options);
```

```csharp [C#]
var result = object2d.AddChildren(children);
```

```java [Java]
var result = object2d.addChildren(children);
```

```python [Python]
result = object2d.add_children(children)
```

```go [Go]
result, _, err := object2d.AddChildren(ctx, options.Object2dAddChildrenOptions{Children: children})
```

```rust [Rust]
let result = object2d.add_children(Object2dAddChildrenOptions::new(children))?;
```

```cpp [C++]
auto result = object2d.add_children(children);
```

:::

**Parameters** (the fields of `Object2dAddChildrenOptions`)

| Name                                                                                | Type                                                 | Required | Description                                                                 |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node2dChild](/reference/sdk/models/n#Node2dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)     | [Object2d](/reference/sdk/models/o#Object2d)         | yes      | The 2D object to update.                                                    |

**Returns** [Object2d](/reference/sdk/classes/object2d): Append several children to a 2D parent object and return the updated object.

## anchorAt {#anchorAt}

Sample the 2D object's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = object2d.anchorAt(time);
```

```ts [WebAssembly]
const result = object2d.anchorAt(options);
```

```csharp [C#]
var result = object2d.AnchorAt(time);
```

```java [Java]
var result = object2d.anchorAt(time);
```

```python [Python]
result = object2d.anchor_at(time)
```

```go [Go]
result, _, err := object2d.AnchorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.anchor_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2D object's local anchor at a time.

## anchorXAt {#anchorXAt}

Sample the 2D object's local X anchor at a time.

::: code-group

```ts [TypeScript]
const result = object2d.anchorXAt(time);
```

```ts [WebAssembly]
const result = object2d.anchorXAt(options);
```

```csharp [C#]
var result = object2d.AnchorXAt(time);
```

```java [Java]
var result = object2d.anchorXAt(time);
```

```python [Python]
result = object2d.anchor_x_at(time)
```

```go [Go]
result, _, err := object2d.AnchorXAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.anchor_x_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.anchor_x_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local X anchor at a time.

## anchorYAt {#anchorYAt}

Sample the 2D object's local Y anchor at a time.

::: code-group

```ts [TypeScript]
const result = object2d.anchorYAt(time);
```

```ts [WebAssembly]
const result = object2d.anchorYAt(options);
```

```csharp [C#]
var result = object2d.AnchorYAt(time);
```

```java [Java]
var result = object2d.anchorYAt(time);
```

```python [Python]
result = object2d.anchor_y_at(time)
```

```go [Go]
result, _, err := object2d.AnchorYAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.anchor_y_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.anchor_y_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local Y anchor at a time.

## color {#color}

Apply a color command to the 2D object and its descendants.

::: code-group

```ts [TypeScript]
object2d.color(time, color);
object2d.color(startTime, endTime, startColor, endColor);
object2d.color(easing, startTime, endTime, startColor, endColor);
```

```ts [WebAssembly]
object2d.color(options);
```

```csharp [C#]
object2d.Color(time, color);
object2d.Color(startTime, endTime, startColor, endColor);
object2d.Color(easing, startTime, endTime, startColor, endColor);
```

```java [Java]
object2d.color(time, color);
object2d.color(startTime, endTime, startColor, endColor);
object2d.color(easing, startTime, endTime, startColor, endColor);
```

```python [Python]
object2d.color(time, color)
object2d.color(startTime, endTime, startColor, endColor)
object2d.color(easing, startTime, endTime, startColor, endColor)
```

```go [Go]
_, err := object2d.Color(ctx, options.Object2dColorOptions{StartTime: startTime})
```

```rust [Rust]
object2d.color(Object2dColorOptions::new(start_time))?;
```

```cpp [C++]
object2d.color(time, color);
object2d.color(start_time, end_time, start_color, end_color);
object2d.color(easing, start_time, end_time, start_color, end_color);
```

:::

**Parameters** (the fields of `Object2dColorOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | A constant color value.                 |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the end.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the start.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** nothing.

## colorAt {#colorAt}

Sample the 2D object's color at a time.

::: code-group

```ts [TypeScript]
const result = object2d.colorAt(time);
```

```ts [WebAssembly]
const result = object2d.colorAt(options);
```

```csharp [C#]
var result = object2d.ColorAt(time);
```

```java [Java]
var result = object2d.colorAt(time);
```

```python [Python]
result = object2d.color_at(time)
```

```go [Go]
result, _, err := object2d.ColorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.color_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.color_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2D object's color at a time.

## colorEasingAt {#colorEasingAt}

Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.

::: code-group

```ts [TypeScript]
const result = object2d.colorEasingAt(time);
```

```ts [WebAssembly]
const result = object2d.colorEasingAt(options);
```

```csharp [C#]
var result = object2d.ColorEasingAt(time);
```

```java [Java]
var result = object2d.colorEasingAt(time);
```

```python [Python]
result = object2d.color_easing_at(time)
```

```go [Go]
result, _, err := object2d.ColorEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.color_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.color_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.

## colorHsb {#colorHsb}

Apply a color-HSB command to the 2D object and its descendants.

::: code-group

```ts [TypeScript]
object2d.colorHsb(time, color);
object2d.colorHsb(startTime, endTime, startColor, endColor);
object2d.colorHsb(easing, startTime, endTime, startColor, endColor);
```

```ts [WebAssembly]
object2d.colorHsb(options);
```

```csharp [C#]
object2d.ColorHsb(time, color);
object2d.ColorHsb(startTime, endTime, startColor, endColor);
object2d.ColorHsb(easing, startTime, endTime, startColor, endColor);
```

```java [Java]
object2d.colorHsb(time, color);
object2d.colorHsb(startTime, endTime, startColor, endColor);
object2d.colorHsb(easing, startTime, endTime, startColor, endColor);
```

```python [Python]
object2d.color_hsb(time, color)
object2d.color_hsb(startTime, endTime, startColor, endColor)
object2d.color_hsb(easing, startTime, endTime, startColor, endColor)
```

```go [Go]
_, err := object2d.ColorHsb(ctx, options.Object2dColorOptions{StartTime: startTime})
```

```rust [Rust]
object2d.color_hsb(Object2dColorOptions::new(start_time))?;
```

```cpp [C++]
object2d.color_hsb(time, color);
object2d.color_hsb(start_time, end_time, start_color, end_color);
object2d.color_hsb(easing, start_time, end_time, start_color, end_color);
```

:::

**Parameters** (the fields of `Object2dColorOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | A constant color value.                 |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the end.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the start.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** nothing.

## colorHsbAt {#colorHsbAt}

Sample the 2D object's color-HSB value at a time.

::: code-group

```ts [TypeScript]
const result = object2d.colorHsbAt(time);
```

```ts [WebAssembly]
const result = object2d.colorHsbAt(options);
```

```csharp [C#]
var result = object2d.ColorHsbAt(time);
```

```java [Java]
var result = object2d.colorHsbAt(time);
```

```python [Python]
result = object2d.color_hsb_at(time)
```

```go [Go]
result, _, err := object2d.ColorHsbAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.color_hsb_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.color_hsb_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2D object's color-HSB value at a time.

## colorHsbEasingAt {#colorHsbEasingAt}

Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.

::: code-group

```ts [TypeScript]
const result = object2d.colorHsbEasingAt(time);
```

```ts [WebAssembly]
const result = object2d.colorHsbEasingAt(options);
```

```csharp [C#]
var result = object2d.ColorHsbEasingAt(time);
```

```java [Java]
var result = object2d.colorHsbEasingAt(time);
```

```python [Python]
result = object2d.color_hsb_easing_at(time)
```

```go [Go]
result, _, err := object2d.ColorHsbEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.color_hsb_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.color_hsb_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.

## configure {#configure}

Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = object2d.configure();
```

```ts [WebAssembly]
const result = object2d.configure();
```

```csharp [C#]
var result = object2d.Configure();
```

```java [Java]
var result = object2d.configure();
```

```python [Python]
result = object2d.configure()
```

```go [Go]
result, _, err := object2d.Configure(ctx)
```

```rust [Rust]
let result = object2d.configure()?;
```

```cpp [C++]
auto result = object2d.configure();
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
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object2d](/reference/sdk/models/o#Object2d) \| `null`             |          |                                                                                                                                                                                                                                           |

**Returns** [Object2dInfo](/reference/sdk/models/o#Object2dInfo): Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## fade {#fade}

Apply an opacity fade command to the 2D object and its descendants.

::: code-group

```ts [TypeScript]
object2d.fade(time, fade);
object2d.fade(startTime, endTime, startFade, endFade);
object2d.fade(easing, startTime, endTime, startFade, endFade);
```

```ts [WebAssembly]
object2d.fade(options);
```

```csharp [C#]
object2d.Fade(time, fade);
object2d.Fade(startTime, endTime, startFade, endFade);
object2d.Fade(easing, startTime, endTime, startFade, endFade);
```

```java [Java]
object2d.fade(time, fade);
object2d.fade(startTime, endTime, startFade, endFade);
object2d.fade(easing, startTime, endTime, startFade, endFade);
```

```python [Python]
object2d.fade(time, fade)
object2d.fade(startTime, endTime, startFade, endFade)
object2d.fade(easing, startTime, endTime, startFade, endFade)
```

```go [Go]
_, err := object2d.Fade(ctx, options.Object2dFadeOptions{StartTime: startTime})
```

```rust [Rust]
object2d.fade(Object2dFadeOptions::new(start_time))?;
```

```cpp [C++]
object2d.fade(time, fade);
object2d.fade(start_time, end_time, start_fade, end_fade);
object2d.fade(easing, start_time, end_time, start_fade, end_fade);
```

:::

**Parameters** (the fields of `Object2dFadeOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                     |          | The opacity at the end.                 |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | `number` \| `null`                                     |          | A constant opacity value.               |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number` \| `null`                                     |          | The opacity at the start.               |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

**Returns** nothing.

## fadeEasingAt {#fadeEasingAt}

Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.

::: code-group

```ts [TypeScript]
const result = object2d.fadeEasingAt(time);
```

```ts [WebAssembly]
const result = object2d.fadeEasingAt(options);
```

```csharp [C#]
var result = object2d.FadeEasingAt(time);
```

```java [Java]
var result = object2d.fadeEasingAt(time);
```

```python [Python]
result = object2d.fade_easing_at(time)
```

```go [Go]
result, _, err := object2d.FadeEasingAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.fade_easing_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.fade_easing_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.

## getChild {#getChild}

Return the child at an index of a 2D parent object, such as one unit of a text.

::: code-group

```ts [TypeScript]
const result = object2d.getChild(index);
```

```ts [WebAssembly]
const result = object2d.getChild(options);
```

```csharp [C#]
var result = object2d.GetChild(index);
```

```java [Java]
var result = object2d.getChild(index);
```

```python [Python]
result = object2d.get_child(index)
```

```go [Go]
result, _, err := object2d.GetChild(ctx, options.Object2dGetChildOptions{Index: index})
```

```rust [Rust]
let result = object2d.get_child(Object2dGetChildOptions::new(index))?;
```

```cpp [C++]
auto result = object2d.get_child(index);
```

:::

**Parameters** (the fields of `Object2dGetChildOptions`)

| Name                                                                            | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D parent object.       |

**Returns** [Node2d](/reference/sdk/classes/node2d): Return the child at an index of a 2D parent object, such as one unit of a text.

## info {#info}

Return the 2D object's identity, hierarchy and configuration information.

::: code-group

```ts [TypeScript]
const result = object2d.info();
```

```ts [WebAssembly]
const result = object2d.info();
```

```csharp [C#]
var result = object2d.Info();
```

```java [Java]
var result = object2d.info();
```

```python [Python]
result = object2d.info()
```

```go [Go]
result, _, err := object2d.Info(ctx)
```

```rust [Rust]
let result = object2d.info()?;
```

```cpp [C++]
auto result = object2d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

**Returns** [Object2dInfo](/reference/sdk/models/o#Object2dInfo): Return the 2D object's identity, hierarchy and configuration information.

## isActive {#isActive}

Return whether the 2D object has active commands at a time.

::: code-group

```ts [TypeScript]
const result = object2d.isActive(time);
```

```ts [WebAssembly]
const result = object2d.isActive(options);
```

```csharp [C#]
var result = object2d.IsActive(time);
```

```java [Java]
var result = object2d.isActive(time);
```

```python [Python]
result = object2d.is_active(time)
```

```go [Go]
result, _, err := object2d.IsActive(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.is_active(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.is_active(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `boolean`: Return whether the 2D object has active commands at a time.

## opacityAt {#opacityAt}

Sample the 2D object's opacity at a time.

::: code-group

```ts [TypeScript]
const result = object2d.opacityAt(time);
```

```ts [WebAssembly]
const result = object2d.opacityAt(options);
```

```csharp [C#]
var result = object2d.OpacityAt(time);
```

```java [Java]
var result = object2d.opacityAt(time);
```

```python [Python]
result = object2d.opacity_at(time)
```

```go [Go]
result, _, err := object2d.OpacityAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.opacity_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's opacity at a time.

## parent {#parent}

Return the 2D object's parent in its scene tree, when present.

::: code-group

```ts [TypeScript]
const result = object2d.parent();
const result = object2d.parent(scene);
const result = object2d.parent(scene, options);
```

```ts [WebAssembly]
const result = object2d.parent(options);
```

```csharp [C#]
var result = object2d.Parent();
var result = object2d.Parent(scene);
var result = object2d.Parent(scene, options);
```

```java [Java]
var result = object2d.parent();
var result = object2d.parent(scene);
var result = object2d.parent(scene, options);
```

```python [Python]
result = object2d.parent()
result = object2d.parent(scene)
result = object2d.parent(scene, options)
```

```go [Go]
result, _, err := object2d.Parent(ctx, options.ParentOptions{})
```

```rust [Rust]
let result = object2d.parent(ParentOptions::default())?;
```

```cpp [C++]
auto result = object2d.parent();
auto result = object2d.parent(scene);
auto result = object2d.parent(scene, options);
```

:::

**Parameters** (the fields of `ParentOptions`)

| Name                                                                              | Type                                                   | Required | Description                                             |
| --------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)     | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The child object.                                       |
| `child3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child3d` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The child 3D object.                                    |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null`   |          | The root scene, when resolving a scene child parent.    |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null`   |          | The root 3D scene, when resolving a scene child parent. |

**Returns** [OptionalObject2dResult](/reference/sdk/models/o#OptionalObject2dResult): Return the 2D object's parent in its scene tree, when present.

## positionAt {#positionAt}

Sample the 2D object's local position at a time.

::: code-group

```ts [TypeScript]
const result = object2d.positionAt(time);
```

```ts [WebAssembly]
const result = object2d.positionAt(options);
```

```csharp [C#]
var result = object2d.PositionAt(time);
```

```java [Java]
var result = object2d.positionAt(time);
```

```python [Python]
result = object2d.position_at(time)
```

```go [Go]
result, _, err := object2d.PositionAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.position_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.position_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2D object's local position at a time.

## positionXAt {#positionXAt}

Sample the 2D object's local X position at a time.

::: code-group

```ts [TypeScript]
const result = object2d.positionXAt(time);
```

```ts [WebAssembly]
const result = object2d.positionXAt(options);
```

```csharp [C#]
var result = object2d.PositionXAt(time);
```

```java [Java]
var result = object2d.positionXAt(time);
```

```python [Python]
result = object2d.position_x_at(time)
```

```go [Go]
result, _, err := object2d.PositionXAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.position_x_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.position_x_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local X position at a time.

## positionYAt {#positionYAt}

Sample the 2D object's local Y position at a time.

::: code-group

```ts [TypeScript]
const result = object2d.positionYAt(time);
```

```ts [WebAssembly]
const result = object2d.positionYAt(options);
```

```csharp [C#]
var result = object2d.PositionYAt(time);
```

```java [Java]
var result = object2d.positionYAt(time);
```

```python [Python]
result = object2d.position_y_at(time)
```

```go [Go]
result, _, err := object2d.PositionYAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.position_y_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.position_y_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local Y position at a time.

## removeChild {#removeChild}

Remove a child by index from a 2D parent object and return the updated object.

::: code-group

```ts [TypeScript]
const result = object2d.removeChild(index);
```

```ts [WebAssembly]
const result = object2d.removeChild(options);
```

```csharp [C#]
var result = object2d.RemoveChild(index);
```

```java [Java]
var result = object2d.removeChild(index);
```

```python [Python]
result = object2d.remove_child(index)
```

```go [Go]
result, _, err := object2d.RemoveChild(ctx, options.Object2dRemoveChildOptions{Index: index})
```

```rust [Rust]
let result = object2d.remove_child(Object2dRemoveChildOptions::new(index))?;
```

```cpp [C++]
auto result = object2d.remove_child(index);
```

:::

**Parameters** (the fields of `Object2dRemoveChildOptions`)

| Name                                                                            | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.    |

**Returns** [Object2d](/reference/sdk/classes/object2d): Remove a child by index from a 2D parent object and return the updated object.

## removeChildren {#removeChildren}

Remove several children by index from a 2D parent object and return the updated object.

::: code-group

```ts [TypeScript]
const result = object2d.removeChildren(indexes);
```

```ts [WebAssembly]
const result = object2d.removeChildren(options);
```

```csharp [C#]
var result = object2d.RemoveChildren(indexes);
```

```java [Java]
var result = object2d.removeChildren(indexes);
```

```python [Python]
result = object2d.remove_children(indexes)
```

```go [Go]
result, _, err := object2d.RemoveChildren(ctx, options.Object2dRemoveChildrenOptions{Indexes: indexes})
```

```rust [Rust]
let result = object2d.remove_children(Object2dRemoveChildrenOptions::new(indexes))?;
```

```cpp [C++]
auto result = object2d.remove_children(indexes);
```

:::

**Parameters** (the fields of `Object2dRemoveChildrenOptions`)

| Name                                                                              | Type                                         | Required | Description                   |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                  | yes      | The zero-based child indexes. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.      |

**Returns** [Object2d](/reference/sdk/classes/object2d): Remove several children by index from a 2D parent object and return the updated object.

## rotationAt {#rotationAt}

Sample the 2D object's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = object2d.rotationAt(time);
```

```ts [WebAssembly]
const result = object2d.rotationAt(options);
```

```csharp [C#]
var result = object2d.RotationAt(time);
```

```java [Java]
var result = object2d.rotationAt(time);
```

```python [Python]
result = object2d.rotation_at(time)
```

```go [Go]
result, _, err := object2d.RotationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.rotation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local rotation at a time.

## rotationXAt {#rotationXAt}

Sample the 2D object's local X rotation at a time.

::: code-group

```ts [TypeScript]
const result = object2d.rotationXAt(time);
```

```ts [WebAssembly]
const result = object2d.rotationXAt(options);
```

```csharp [C#]
var result = object2d.RotationXAt(time);
```

```java [Java]
var result = object2d.rotationXAt(time);
```

```python [Python]
result = object2d.rotation_x_at(time)
```

```go [Go]
result, _, err := object2d.RotationXAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.rotation_x_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.rotation_x_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local X rotation at a time.

## rotationYAt {#rotationYAt}

Sample the 2D object's local Y rotation at a time.

::: code-group

```ts [TypeScript]
const result = object2d.rotationYAt(time);
```

```ts [WebAssembly]
const result = object2d.rotationYAt(options);
```

```csharp [C#]
var result = object2d.RotationYAt(time);
```

```java [Java]
var result = object2d.rotationYAt(time);
```

```python [Python]
result = object2d.rotation_y_at(time)
```

```go [Go]
result, _, err := object2d.RotationYAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.rotation_y_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.rotation_y_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local Y rotation at a time.

## scaleAt {#scaleAt}

Sample the 2D object's local scale at a time.

::: code-group

```ts [TypeScript]
const result = object2d.scaleAt(time);
```

```ts [WebAssembly]
const result = object2d.scaleAt(options);
```

```csharp [C#]
var result = object2d.ScaleAt(time);
```

```java [Java]
var result = object2d.scaleAt(time);
```

```python [Python]
result = object2d.scale_at(time)
```

```go [Go]
result, _, err := object2d.ScaleAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.scale_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.scale_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2D object's local scale at a time.

## scaleXAt {#scaleXAt}

Sample the 2D object's local X scale at a time.

::: code-group

```ts [TypeScript]
const result = object2d.scaleXAt(time);
```

```ts [WebAssembly]
const result = object2d.scaleXAt(options);
```

```csharp [C#]
var result = object2d.ScaleXAt(time);
```

```java [Java]
var result = object2d.scaleXAt(time);
```

```python [Python]
result = object2d.scale_x_at(time)
```

```go [Go]
result, _, err := object2d.ScaleXAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.scale_x_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.scale_x_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local X scale at a time.

## scaleYAt {#scaleYAt}

Sample the 2D object's local Y scale at a time.

::: code-group

```ts [TypeScript]
const result = object2d.scaleYAt(time);
```

```ts [WebAssembly]
const result = object2d.scaleYAt(options);
```

```csharp [C#]
var result = object2d.ScaleYAt(time);
```

```java [Java]
var result = object2d.scaleYAt(time);
```

```python [Python]
result = object2d.scale_y_at(time)
```

```go [Go]
result, _, err := object2d.ScaleYAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.scale_y_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.scale_y_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's local Y scale at a time.

## setExclude {#setExclude}

Set whether the 2D object is excluded from output.

::: code-group

```ts [TypeScript]
object2d.setExclude(exclude);
```

```ts [WebAssembly]
object2d.setExclude(options);
```

```csharp [C#]
object2d.SetExclude(exclude);
```

```java [Java]
object2d.setExclude(exclude);
```

```python [Python]
object2d.set_exclude(exclude)
```

```go [Go]
_, err := object2d.SetExclude(ctx, options.Object2dExcludeOptions{Exclude: exclude})
```

```rust [Rust]
object2d.set_exclude(Object2dExcludeOptions::new(exclude))?;
```

```cpp [C++]
object2d.set_exclude(exclude);
```

:::

**Parameters** (the fields of `Object2dExcludeOptions`)

| Name                                                                              | Type                                         | Required | Description                                 |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean`                                    | yes      | Whether the object is excluded from output. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.                    |

**Returns** nothing.

## stateAt {#stateAt}

Sample a 2D object node's transform, opacity and color state at a time.

::: code-group

```ts [TypeScript]
const result = object2d.stateAt(time);
```

```ts [WebAssembly]
const result = object2d.stateAt(options);
```

```csharp [C#]
var result = object2d.StateAt(time);
```

```java [Java]
var result = object2d.stateAt(time);
```

```python [Python]
result = object2d.state_at(time)
```

```go [Go]
result, _, err := object2d.StateAt(ctx, options.Object2dStateOptions{Time: time})
```

```rust [Rust]
let result = object2d.state_at(Object2dStateOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.state_at(time);
```

:::

**Parameters** (the fields of `Object2dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Object2dState](/reference/sdk/models/o#Object2dState): The sampled 2D object state

## timeRange {#timeRange}

Return the 2D object subtree's keyframed time span.

::: code-group

```ts [TypeScript]
const result = object2d.timeRange();
```

```ts [WebAssembly]
const result = object2d.timeRange();
```

```csharp [C#]
var result = object2d.TimeRange();
```

```java [Java]
var result = object2d.timeRange();
```

```python [Python]
result = object2d.time_range()
```

```go [Go]
result, _, err := object2d.TimeRange(ctx)
```

```rust [Rust]
let result = object2d.time_range()?;
```

```cpp [C++]
auto result = object2d.time_range();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect. |

**Returns** [TimeRangeResult](/reference/sdk/models/t#TimeRangeResult): Return the 2D object subtree's keyframed time span.

## worldAnchorAt {#worldAnchorAt}

Sample the 2D object's world anchor at a time.

::: code-group

```ts [TypeScript]
const result = object2d.worldAnchorAt(time);
```

```ts [WebAssembly]
const result = object2d.worldAnchorAt(options);
```

```csharp [C#]
var result = object2d.WorldAnchorAt(time);
```

```java [Java]
var result = object2d.worldAnchorAt(time);
```

```python [Python]
result = object2d.world_anchor_at(time)
```

```go [Go]
result, _, err := object2d.WorldAnchorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.world_anchor_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.world_anchor_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2D object's world anchor at a time.

## worldColorAt {#worldColorAt}

Sample the 2D object's world color at a time.

::: code-group

```ts [TypeScript]
const result = object2d.worldColorAt(time);
```

```ts [WebAssembly]
const result = object2d.worldColorAt(options);
```

```csharp [C#]
var result = object2d.WorldColorAt(time);
```

```java [Java]
var result = object2d.worldColorAt(time);
```

```python [Python]
result = object2d.world_color_at(time)
```

```go [Go]
result, _, err := object2d.WorldColorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.world_color_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.world_color_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2D object's world color at a time.

## worldOpacityAt {#worldOpacityAt}

Sample the 2D object's world opacity at a time.

::: code-group

```ts [TypeScript]
const result = object2d.worldOpacityAt(time);
```

```ts [WebAssembly]
const result = object2d.worldOpacityAt(options);
```

```csharp [C#]
var result = object2d.WorldOpacityAt(time);
```

```java [Java]
var result = object2d.worldOpacityAt(time);
```

```python [Python]
result = object2d.world_opacity_at(time)
```

```go [Go]
result, _, err := object2d.WorldOpacityAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.world_opacity_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.world_opacity_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's world opacity at a time.

## worldPositionAt {#worldPositionAt}

Sample the 2D object's world position at a time.

::: code-group

```ts [TypeScript]
const result = object2d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = object2d.worldPositionAt(options);
```

```csharp [C#]
var result = object2d.WorldPositionAt(time);
```

```java [Java]
var result = object2d.worldPositionAt(time);
```

```python [Python]
result = object2d.world_position_at(time)
```

```go [Go]
result, _, err := object2d.WorldPositionAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.world_position_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.world_position_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2D object's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 2D object's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = object2d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = object2d.worldRotationAt(options);
```

```csharp [C#]
var result = object2d.WorldRotationAt(time);
```

```java [Java]
var result = object2d.worldRotationAt(time);
```

```python [Python]
result = object2d.world_rotation_at(time)
```

```go [Go]
result, _, err := object2d.WorldRotationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.world_rotation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2D object's world rotation at a time.

## worldScaleAt {#worldScaleAt}

Sample the 2D object's world scale at a time.

::: code-group

```ts [TypeScript]
const result = object2d.worldScaleAt(time);
```

```ts [WebAssembly]
const result = object2d.worldScaleAt(options);
```

```csharp [C#]
var result = object2d.WorldScaleAt(time);
```

```java [Java]
var result = object2d.worldScaleAt(time);
```

```python [Python]
result = object2d.world_scale_at(time)
```

```go [Go]
result, _, err := object2d.WorldScaleAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = object2d.world_scale_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = object2d.world_scale_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2D object's world scale at a time.
