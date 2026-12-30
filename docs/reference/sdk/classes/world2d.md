---
title: World2d
outline: [2]
---

# World2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [World](/reference/sdk/classes/world) → [StoryboardObjectGenerator](/reference/sdk/classes/storyboardobjectgenerator).

| Method            | Summary                                                                                                                                                               |
| ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [create](#create) | Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world. |

## create {#create}

Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.

::: code-group

```ts [TypeScript]
const result = world2d.create();
const result = world2d.create(children);
const result = world2d.create(children, options);
```

```ts [WebAssembly]
const result = world2d.create(options);
```

```csharp [C#]
var result = world2d.Create();
var result = world2d.Create(children);
var result = world2d.Create(children, options);
```

```java [Java]
var result = world2d.create();
var result = world2d.create(children);
var result = world2d.create(children, options);
```

```python [Python]
result = world2d.create()
result = world2d.create(children)
result = world2d.create(children, options)
```

```go [Go]
result, _, err := world2d.Create(ctx, options.WorldCreateOptions{})
```

```rust [Rust]
let result = world2d.create(WorldCreateOptions::default())?;
```

```cpp [C++]
auto result = world2d.create();
auto result = world2d.create(children);
auto result = world2d.create(children, options);
```

:::

**Parameters** (the fields of `WorldCreateOptions`)

| Name                                                                                                  | Type                                                                         | Required | Description                                                                               |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                   | [Node3d](/reference/sdk/models/n#Node3d)[]                                   |          | Top-level nodes hosted by the world; they inherit the world node transform.               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root tint keyframes applied to elements in the world.                               |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`                                                           |          | An optional label for the world.                                                          |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root opacity keyframes applied to elements in the world.                            |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)             | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world. |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root pivot keyframes applied to elements in the world.                              |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root position keyframes applied to elements in the world.                           |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root Euler rotation keyframes in radians applied to elements in the world.          |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root X-axis rotation keyframes applied to elements in the world.                    |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Y-axis rotation keyframes applied to elements in the world.                    |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Z-axis rotation keyframes applied to elements in the world.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root scale keyframes applied to elements in the world.                              |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)                         | [WorldSpace](/reference/sdk/models/w#WorldSpace) \| `null`                   |          | The world space configuration.                                                            |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                   | [TransformTimeline3d](/reference/sdk/models/t#TransformTimeline3d) \| `null` |          | The world node's per-field transform timeline applied to elements in the world.           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)          | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root depth-offset keyframes applied to elements in the world.                       |

**Returns** [World2d](/reference/sdk/classes/world2d): Create a world value with an initial empty 2D scene, its default 20x scene-space configuration (configurable 10x-50x) and a node transform for elements in the world.
