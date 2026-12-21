---
title: ImageGen
outline: [2]
---

# ImageGen

A library class: its methods are called on the class itself.

| Method                        | Summary                                                                          |
| ----------------------------- | -------------------------------------------------------------------------------- |
| [packAtlas](#packAtlas)       | Pack frame images into a sprite atlas and return its frames and output metadata. |
| [renderShapes](#renderShapes) | Render vector shapes into an image and return its dimensions and metadata.       |

## packAtlas {#packAtlas}

Pack frame images into a sprite atlas and return its frames and output metadata.

::: code-group

```ts [TypeScript]
const result = await ImageGen.packAtlas(paths, output, maxWidth);
const result = await ImageGen.packAtlas(paths, output, maxWidth, options);
```

```ts [WebAssembly]
const result = ImageGen.packAtlas(options);
```

```csharp [C#]
var result = ImageGen.PackAtlas(paths, output, maxWidth);
var result = ImageGen.PackAtlas(paths, output, maxWidth, options);
```

```java [Java]
var result = ImageGen.packAtlas(paths, output, maxWidth);
var result = ImageGen.packAtlas(paths, output, maxWidth, options);
```

```python [Python]
result = ImageGen.pack_atlas(paths, output, maxWidth)
result = ImageGen.pack_atlas(paths, output, maxWidth, options)
```

```go [Go]
result, _, err := client.ImageGen.PackAtlas(ctx, options.AtlasOptions{MaxWidth: maxWidth, Output: output, Paths: paths})
```

```rust [Rust]
let result = ImageGen::pack_atlas(AtlasOptions::new(max_width, output, paths))?;
```

```cpp [C++]
auto result = ImageGen::pack_atlas(paths, output, max_width);
auto result = ImageGen::pack_atlas(paths, output, max_width, options);
```

:::

**Parameters** (the fields of `AtlasOptions`)

| Name                                                                                               | Type                | Required | Description                                         |
| -------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------- |
| `maxWidth` (TypeScript, WebAssembly, Java, Python) · `MaxWidth` (C#, Go) · `max_width` (Rust, C++) | `integer`           | yes      | The maximum atlas width in pixels.                  |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                    | `string`            | yes      | The atlas output path.                              |
| `padding` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Padding` (C#, Go)                  | `integer` \| `null` |          | The padding between frames in pixels (default `0`). |
| `paths` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Paths` (C#, Go)                      | `string`[]          | yes      | The frame image paths.                              |

**Returns** [AtlasResult](/reference/sdk/models/a#AtlasResult): The packed atlas

## renderShapes {#renderShapes}

Render vector shapes into an image and return its dimensions and metadata.

::: code-group

```ts [TypeScript]
const result = await ImageGen.renderShapes(width, height, shapes, output);
const result = await ImageGen.renderShapes(width, height, shapes, output, background);
const result = await ImageGen.renderShapes(width, height, shapes, output, background, options);
```

```ts [WebAssembly]
const result = ImageGen.renderShapes(options);
```

```csharp [C#]
var result = ImageGen.RenderShapes(width, height, shapes, output);
var result = ImageGen.RenderShapes(width, height, shapes, output, background);
var result = ImageGen.RenderShapes(width, height, shapes, output, background, options);
```

```java [Java]
var result = ImageGen.renderShapes(width, height, shapes, output);
var result = ImageGen.renderShapes(width, height, shapes, output, background);
var result = ImageGen.renderShapes(width, height, shapes, output, background, options);
```

```python [Python]
result = ImageGen.render_shapes(width, height, shapes, output)
result = ImageGen.render_shapes(width, height, shapes, output, background)
result = ImageGen.render_shapes(width, height, shapes, output, background, options)
```

```go [Go]
result, _, err := client.ImageGen.RenderShapes(ctx, options.RenderShapesOptions{Height: height, Output: output, Shapes: shapes, Width: width})
```

```rust [Rust]
let result = ImageGen::render_shapes(RenderShapesOptions::new(height, output, shapes, width))?;
```

```cpp [C++]
auto result = ImageGen::render_shapes(width, height, shapes, output);
auto result = ImageGen::render_shapes(width, height, shapes, output, background);
auto result = ImageGen::render_shapes(width, height, shapes, output, background, options);
```

:::

**Parameters** (the fields of `RenderShapesOptions`)

| Name                                                                                      | Type                                                     | Required | Description                                                    |
| ----------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `background` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Background` (C#, Go)   | [RgbaColor](/reference/sdk/models/r#RgbaColor) \| `null` |          | The background colour (default transparent).                   |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)           | `integer`                                                | yes      | The canvas height in pixels.                                   |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)           | `string`                                                 | yes      | The output file path (its extension selects the format).       |
| `shapes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Shapes` (C#, Go)           | [Shape](/reference/sdk/models/s#Shape)[]                 | yes      | The shapes to draw, in order.                                  |
| `supersample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Supersample` (C#, Go) | `integer` \| `null`                                      |          | Render at `n`x and downsample for anti-aliasing (default `1`). |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)             | `integer`                                                | yes      | The canvas width in pixels.                                    |

**Returns** [ImageInfo](/reference/sdk/models/i#ImageInfo): The rendered image's metadata
