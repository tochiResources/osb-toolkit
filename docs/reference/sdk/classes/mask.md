---
title: Mask
outline: [2]
---

# Mask

A library class: its methods are called on the class itself.

| Method            | Summary                                                                                                                                 |
| ----------------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| [layer](#layer)   | Mask every sprite of a storyboard layer.                                                                                                |
| [sprite](#sprite) | Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it. |

## layer {#layer}

Mask every sprite of a storyboard layer.

::: code-group

```ts [TypeScript]
const result = await Mask.layer(storyboard, layer, mask);
const result = await Mask.layer(storyboard, layer, mask, options);
```

```ts [WebAssembly]
const result = Mask.layer(options);
```

```csharp [C#]
var result = Mask.Layer(storyboard, layer, mask);
var result = Mask.Layer(storyboard, layer, mask, options);
```

```java [Java]
var result = Mask.layer(storyboard, layer, mask);
var result = Mask.layer(storyboard, layer, mask, options);
```

```python [Python]
result = Mask.layer(storyboard, layer, mask)
result = Mask.layer(storyboard, layer, mask, options)
```

```go [Go]
result, _, err := client.Mask.Layer(ctx, options.MaskLayerOptions{Layer: layer, Mask: mask, Storyboard: storyboard})
```

```rust [Rust]
let result = Mask::layer(MaskLayerOptions::new(layer, mask, storyboard))?;
```

```cpp [C++]
auto result = Mask::layer(storyboard, layer, mask);
auto result = Mask::layer(storyboard, layer, mask, options);
```

:::

**Parameters** (the fields of `MaskLayerOptions`)

| Name                                                                                    | Type                                                         | Required | Description                                           |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)           | `string`                                                     | yes      | The identifier of the layer whose sprites are masked. |
| `mask` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mask` (C#, Go)             | [Mask](/reference/sdk/models/m#Mask)                         | yes      | The mask.                                             |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [MaskOptions](/reference/sdk/models/m#MaskOptions) \| `null` |          | The masking options.                                  |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard)             | yes      | The storyboard.                                       |

**Returns** [MaskLayerResult](/reference/sdk/models/m#MaskLayerResult): The masked storyboard

## sprite {#sprite}

Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.

::: code-group

```ts [TypeScript]
const result = await Mask.sprite(sprite, mask);
const result = await Mask.sprite(sprite, mask, options);
```

```ts [WebAssembly]
const result = Mask.sprite(options);
```

```csharp [C#]
var result = Mask.Sprite(sprite, mask);
var result = Mask.Sprite(sprite, mask, options);
```

```java [Java]
var result = Mask.sprite(sprite, mask);
var result = Mask.sprite(sprite, mask, options);
```

```python [Python]
result = Mask.sprite(sprite, mask)
result = Mask.sprite(sprite, mask, options)
```

```go [Go]
result, _, err := client.Mask.Sprite(ctx, options.MaskSpriteOptions{Mask: mask, Sprite: sprite})
```

```rust [Rust]
let result = Mask::sprite(MaskSpriteOptions::new(mask, sprite))?;
```

```cpp [C++]
auto result = Mask::sprite(sprite, mask);
auto result = Mask::sprite(sprite, mask, options);
```

:::

**Parameters** (the fields of `MaskSpriteOptions`)

| Name                                                                              | Type                                                         | Required | Description          |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | -------------------- |
| `mask` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mask` (C#, Go)       | [Mask](/reference/sdk/models/m#Mask)                         | yes      | The mask.            |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [MaskOptions](/reference/sdk/models/m#MaskOptions) \| `null` |          | The masking options. |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)   | [StoryboardSprite](/reference/sdk/models/s#StoryboardSprite) | yes      | The sprite to mask.  |

**Returns** [MaskSpriteResult](/reference/sdk/models/m#MaskSpriteResult): The masked sprite
