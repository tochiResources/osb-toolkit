---
title: Orientation
outline: [2]
---

# Orientation

A library class: its methods are called on the class itself.

| Method              | Summary                                                                                              |
| ------------------- | ---------------------------------------------------------------------------------------------------- |
| [resolve](#resolve) | Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context. |

## resolve {#resolve}

Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

::: code-group

```ts [TypeScript]
const result = await Orientation.resolve(orientation, context);
```

```ts [WebAssembly]
const result = Orientation.resolve(options);
```

```csharp [C#]
var result = Orientation.Resolve(orientation, context);
```

```java [Java]
var result = Orientation.resolve(orientation, context);
```

```python [Python]
result = Orientation.resolve(orientation, context)
```

```go [Go]
result, _, err := client.Orientation.Resolve(ctx, options.OrientationResolveOptions{Context: context, Orientation: orientation})
```

```rust [Rust]
let result = Orientation::resolve(OrientationResolveOptions::new(context, orientation))?;
```

```cpp [C++]
auto result = Orientation::resolve(orientation, context);
```

:::

**Parameters** (the fields of `OrientationResolveOptions`)

| Name                                                                                      | Type                                                           | Required | Description                   |
| ----------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ----------------------------- |
| `context` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Context` (C#, Go)         | [ProjectionContext](/reference/sdk/models/p#ProjectionContext) | yes      | The projected sprite context. |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go) | [SpriteOrientation](/reference/sdk/models/s#SpriteOrientation) | yes      | The orientation algorithm.    |

**Returns** [ResolvedSpriteOutput](/reference/sdk/models/r#ResolvedSpriteOutput): The resolved screen rotation and scale
