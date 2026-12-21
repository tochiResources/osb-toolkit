---
title: Subdivision
outline: [2]
---

# Subdivision

A library class: its methods are called on the class itself.

| Method            | Summary                                                                        |
| ----------------- | ------------------------------------------------------------------------------ |
| [sprite](#sprite) | Subdivide a sprite into cells across a grid for rendering or spatial indexing. |

## sprite {#sprite}

Subdivide a sprite into cells across a grid for rendering or spatial indexing.

::: code-group

```ts [TypeScript]
const result = await Subdivision.sprite(context, anchor, projection, bitmapSize);
```

```ts [WebAssembly]
const result = Subdivision.sprite(options);
```

```csharp [C#]
var result = Subdivision.Sprite(context, anchor, projection, bitmapSize);
```

```java [Java]
var result = Subdivision.sprite(context, anchor, projection, bitmapSize);
```

```python [Python]
result = Subdivision.sprite(context, anchor, projection, bitmapSize)
```

```go [Go]
result, _, err := client.Subdivision.Sprite(ctx, options.SubdivisionOptions{Anchor: anchor, BitmapSize: bitmapSize, Context: context, Projection: projection})
```

```rust [Rust]
let result = Subdivision::sprite(SubdivisionOptions::new(anchor, bitmap_size, context, projection))?;
```

```cpp [C++]
auto result = Subdivision::sprite(context, anchor, projection, bitmap_size);
```

:::

**Parameters** (the fields of `SubdivisionOptions`)

| Name                                                                                                     | Type                                                           | Required | Description                              |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ---------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                          | `number`[]                                                     | yes      | The sprite anchor in local `0..1` space. |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)                     | yes      | The source bitmap size.                  |
| `context` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Context` (C#, Go)                        | [ProjectionContext](/reference/sdk/models/p#ProjectionContext) | yes      | The projected sprite context.            |
| `projection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Projection` (C#, Go)                  | [SpriteProjection](/reference/sdk/models/s#SpriteProjection)   | yes      | The subdivision strategy.                |

**Returns** [SubdivisionResult](/reference/sdk/models/s#SubdivisionResult): The subdivision cells
