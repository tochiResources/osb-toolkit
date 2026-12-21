---
title: Procedural
outline: [2]
---

# Procedural

A library class: its methods are called on the class itself.

| Method                | Summary                                                                        |
| --------------------- | ------------------------------------------------------------------------------ |
| [generate](#generate) | Generate procedural sprite resources and return the manifest of written files. |

## generate {#generate}

Generate procedural sprite resources and return the manifest of written files.

::: code-group

```ts [TypeScript]
const result = await Procedural.generate(
  context,
  sourcePath,
  outDir,
  anchor,
  projection,
  bitmapSize
);
```

```ts [WebAssembly]
const result = Procedural.generate(options);
```

```csharp [C#]
var result = Procedural.Generate(context, sourcePath, outDir, anchor, projection, bitmapSize);
```

```java [Java]
var result = Procedural.generate(context, sourcePath, outDir, anchor, projection, bitmapSize);
```

```python [Python]
result = Procedural.generate(context, sourcePath, outDir, anchor, projection, bitmapSize)
```

```go [Go]
result, _, err := client.Procedural.Generate(ctx, options.SpriteGenerateOptions{Anchor: anchor, BitmapSize: bitmapSize, Context: context, OutDir: outDir, Projection: projection, SourcePath: sourcePath})
```

```rust [Rust]
let result = Procedural::generate(SpriteGenerateOptions::new(anchor, bitmap_size, context, out_dir, projection, source_path))?;
```

```cpp [C++]
auto result = Procedural::generate(context, source_path, out_dir, anchor, projection, bitmap_size);
```

:::

**Parameters** (the fields of `SpriteGenerateOptions`)

| Name                                                                                                     | Type                                                           | Required | Description                              |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ---------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                          | `number`[]                                                     | yes      | The sprite anchor in local `0..1` space. |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)                     | yes      | The source bitmap size.                  |
| `context` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Context` (C#, Go)                        | [ProjectionContext](/reference/sdk/models/p#ProjectionContext) | yes      | The projected sprite context.            |
| `outDir` (TypeScript, WebAssembly, Java, Python) · `OutDir` (C#, Go) · `out_dir` (Rust, C++)             | `string`                                                       | yes      | The output directory.                    |
| `projection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Projection` (C#, Go)                  | [SpriteProjection](/reference/sdk/models/s#SpriteProjection)   | yes      | The subdivision strategy.                |
| `sourcePath` (TypeScript, WebAssembly, Java, Python) · `SourcePath` (C#, Go) · `source_path` (Rust, C++) | `string`                                                       | yes      | The source sprite path.                  |

**Returns** [SpriteManifestResult](/reference/sdk/models/s#SpriteManifestResult): The generated sprite manifest
