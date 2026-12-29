---
title: StylizeEffects
outline: [2]
---

# StylizeEffects

A library class: its methods are called on the class itself.

| Method                                            | Summary                                                                                                  |
| ------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| [createBlockReveal](#createBlockReveal)           | Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.      |
| [createBrushStrokes](#createBrushStrokes)         | Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.     |
| [createCartoon](#createCartoon)                   | Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.           |
| [createChannelThreshold](#createChannelThreshold) | Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults. |
| [createColorEmboss](#createColorEmboss)           | Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.      |
| [createEdgeTileRepeat](#createEdgeTileRepeat)     | Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.  |
| [createEmboss](#createEmboss)                     | Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.            |
| [createFilmBurn](#createFilmBurn)                 | Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.         |
| [createFindEdges](#createFindEdges)               | Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.        |
| [createGlassRelief](#createGlassRelief)           | Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.      |
| [createGlow](#createGlow)                         | Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.              |
| [createHexagonalTiles](#createHexagonalTiles)     | Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.   |
| [createKaleidoscope](#createKaleidoscope)         | Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.      |
| [createMosaic](#createMosaic)                     | Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.            |
| [createMotionTile](#createMotionTile)             | Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.       |
| [createPaletteMap](#createPaletteMap)             | Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.       |
| [createPlasticShading](#createPlasticShading)     | Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.   |
| [createPosterize](#createPosterize)               | Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.         |
| [createRGBThreshold](#createRGBThreshold)         | Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.     |
| [createRoughenEdges](#createRoughenEdges)         | Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.     |
| [createScatter](#createScatter)                   | Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.           |
| [createStrobeLight](#createStrobeLight)           | Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.      |
| [createTexturize](#createTexturize)               | Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.         |
| [createThreshold](#createThreshold)               | Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.         |
| [createVignette](#createVignette)                 | Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.          |

## createBlockReveal {#createBlockReveal}

Create a configured `Block Reveal` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createBlockReveal(
    completion,
    scans,
    scanlines,
    smoothing,
    startCleared,
    bilinear
);
```

```ts [WebAssembly]
const result = StylizeEffects.createBlockReveal(options);
```

```csharp [C#]
var result = StylizeEffects.CreateBlockReveal(completion, scans, scanlines, smoothing, startCleared, bilinear);
```

```java [Java]
var result = StylizeEffects.createBlockReveal(completion, scans, scanlines, smoothing, startCleared, bilinear);
```

```python [Python]
result = StylizeEffects.create_block_reveal(completion, scans, scanlines, smoothing, startCleared, bilinear)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateBlockReveal(ctx, options.CreateBlockRevealOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_block_reveal(CreateBlockRevealOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_block_reveal(completion, scans, scanlines, smoothing, start_cleared, bilinear);
```

:::

**Parameters** (the fields of `CreateBlockRevealOptions`)

| Name                                                                                                           | Type                | Required | Description                |
| -------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------- |
| `bilinear` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bilinear` (C#, Go)                            | `boolean` \| `null` |          | Bilinear.                  |
| `completion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Completion` (C#, Go)                        | `number` \| `null`  |          | Completion [range 0..100]. |
| `scanlines` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scanlines` (C#, Go)                          | `boolean` \| `null` |          | Scanlines.                 |
| `scans` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scans` (C#, Go)                                  | `number` \| `null`  |          | Scans [range 1..32].       |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                          | `boolean` \| `null` |          | Smoothing.                 |
| `startCleared` (TypeScript, WebAssembly, Java, Python) · `StartCleared` (C#, Go) · `start_cleared` (Rust, C++) | `boolean` \| `null` |          | Start Cleared.             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createBrushStrokes {#createBrushStrokes}

Create a configured `Brush Strokes` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createBrushStrokes(
    strokeAngle,
    brushSize,
    strokeLength,
    strokeDensity,
    strokeRandomness,
    paintSurface,
    blendWithOriginal
);
```

```ts [WebAssembly]
const result = StylizeEffects.createBrushStrokes(options);
```

```csharp [C#]
var result = StylizeEffects.CreateBrushStrokes(strokeAngle, brushSize, strokeLength, strokeDensity, strokeRandomness, paintSurface, blendWithOriginal);
```

```java [Java]
var result = StylizeEffects.createBrushStrokes(strokeAngle, brushSize, strokeLength, strokeDensity, strokeRandomness, paintSurface, blendWithOriginal);
```

```python [Python]
result = StylizeEffects.create_brush_strokes(strokeAngle, brushSize, strokeLength, strokeDensity, strokeRandomness, paintSurface, blendWithOriginal)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateBrushStrokes(ctx, options.CreateBrushStrokesOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_brush_strokes(CreateBrushStrokesOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_brush_strokes(stroke_angle, brush_size, stroke_length, stroke_density, stroke_randomness, paint_surface, blend_with_original);
```

:::

**Parameters** (the fields of `CreateBrushStrokesOptions`)

| Name                                                                                                                           | Type                | Required | Description                                                                                                |
| ------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------- |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++) | `number` \| `null`  |          | Blend With Original [range 0..100].                                                                        |
| `brushSize` (TypeScript, WebAssembly, Java, Python) · `BrushSize` (C#, Go) · `brush_size` (Rust, C++)                          | `number` \| `null`  |          | Brush Size [range 0..5].                                                                                   |
| `paintSurface` (TypeScript, WebAssembly, Java, Python) · `PaintSurface` (C#, Go) · `paint_surface` (Rust, C++)                 | `integer` \| `null` |          | Paint Surface (0: Paint On Original Image, 1: Paint On Transparent, 2: Paint On White, 3: Paint On Black). |
| `strokeAngle` (TypeScript, WebAssembly, Java, Python) · `StrokeAngle` (C#, Go) · `stroke_angle` (Rust, C++)                    | `number` \| `null`  |          | Stroke Angle.                                                                                              |
| `strokeDensity` (TypeScript, WebAssembly, Java, Python) · `StrokeDensity` (C#, Go) · `stroke_density` (Rust, C++)              | `number` \| `null`  |          | Stroke Density [range 0..2].                                                                               |
| `strokeLength` (TypeScript, WebAssembly, Java, Python) · `StrokeLength` (C#, Go) · `stroke_length` (Rust, C++)                 | `number` \| `null`  |          | Stroke Length [range 0..40].                                                                               |
| `strokeRandomness` (TypeScript, WebAssembly, Java, Python) · `StrokeRandomness` (C#, Go) · `stroke_randomness` (Rust, C++)     | `number` \| `null`  |          | Stroke Randomness [range 0..2].                                                                            |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createCartoon {#createCartoon}

Create a configured `Cartoon` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createCartoon(
    render,
    detailRadius,
    detailThreshold,
    fillShadingSteps,
    fillShadingSmoothness,
    edgeEdgeThreshold,
    edgeEdgeWidth,
    edgeEdgeSoftness,
    edgeEdgeOpacity,
    advancedEdgeEnhancement,
    advancedEdgeBlackLevel,
    advancedEdgeContrast
);
```

```ts [WebAssembly]
const result = StylizeEffects.createCartoon(options);
```

```csharp [C#]
var result = StylizeEffects.CreateCartoon(render, detailRadius, detailThreshold, fillShadingSteps, fillShadingSmoothness, edgeEdgeThreshold, edgeEdgeWidth, edgeEdgeSoftness, edgeEdgeOpacity, advancedEdgeEnhancement, advancedEdgeBlackLevel, advancedEdgeContrast);
```

```java [Java]
var result = StylizeEffects.createCartoon(render, detailRadius, detailThreshold, fillShadingSteps, fillShadingSmoothness, edgeEdgeThreshold, edgeEdgeWidth, edgeEdgeSoftness, edgeEdgeOpacity, advancedEdgeEnhancement, advancedEdgeBlackLevel, advancedEdgeContrast);
```

```python [Python]
result = StylizeEffects.create_cartoon(render, detailRadius, detailThreshold, fillShadingSteps, fillShadingSmoothness, edgeEdgeThreshold, edgeEdgeWidth, edgeEdgeSoftness, edgeEdgeOpacity, advancedEdgeEnhancement, advancedEdgeBlackLevel, advancedEdgeContrast)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateCartoon(ctx, options.CreateCartoonOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_cartoon(CreateCartoonOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_cartoon(render, detail_radius, detail_threshold, fill_shading_steps, fill_shading_smoothness, edge_edge_threshold, edge_edge_width, edge_edge_softness, edge_edge_opacity, advanced_edge_enhancement, advanced_edge_black_level, advanced_edge_contrast);
```

:::

**Parameters** (the fields of `CreateCartoonOptions`)

| Name                                                                                                                                             | Type                | Required | Description                                  |
| ------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | -------------------------------------------- |
| `advancedEdgeBlackLevel` (TypeScript, WebAssembly, Java, Python) · `AdvancedEdgeBlackLevel` (C#, Go) · `advanced_edge_black_level` (Rust, C++)   | `number` \| `null`  |          | Edge Black Level [range 0..100].             |
| `advancedEdgeContrast` (TypeScript, WebAssembly, Java, Python) · `AdvancedEdgeContrast` (C#, Go) · `advanced_edge_contrast` (Rust, C++)          | `number` \| `null`  |          | Edge Contrast [range 0..1].                  |
| `advancedEdgeEnhancement` (TypeScript, WebAssembly, Java, Python) · `AdvancedEdgeEnhancement` (C#, Go) · `advanced_edge_enhancement` (Rust, C++) | `number` \| `null`  |          | Edge Enhancement [range -100..100].          |
| `detailRadius` (TypeScript, WebAssembly, Java, Python) · `DetailRadius` (C#, Go) · `detail_radius` (Rust, C++)                                   | `number` \| `null`  |          | Detail Radius [range 0..50].                 |
| `detailThreshold` (TypeScript, WebAssembly, Java, Python) · `DetailThreshold` (C#, Go) · `detail_threshold` (Rust, C++)                          | `number` \| `null`  |          | Detail Threshold [range 0..100].             |
| `edgeEdgeOpacity` (TypeScript, WebAssembly, Java, Python) · `EdgeEdgeOpacity` (C#, Go) · `edge_edge_opacity` (Rust, C++)                         | `number` \| `null`  |          | Opacity [range 0..100].                      |
| `edgeEdgeSoftness` (TypeScript, WebAssembly, Java, Python) · `EdgeEdgeSoftness` (C#, Go) · `edge_edge_softness` (Rust, C++)                      | `number` \| `null`  |          | Softness [range 0..100].                     |
| `edgeEdgeThreshold` (TypeScript, WebAssembly, Java, Python) · `EdgeEdgeThreshold` (C#, Go) · `edge_edge_threshold` (Rust, C++)                   | `number` \| `null`  |          | Threshold [range 0..5].                      |
| `edgeEdgeWidth` (TypeScript, WebAssembly, Java, Python) · `EdgeEdgeWidth` (C#, Go) · `edge_edge_width` (Rust, C++)                               | `number` \| `null`  |          | Width [range 0..10].                         |
| `fillShadingSmoothness` (TypeScript, WebAssembly, Java, Python) · `FillShadingSmoothness` (C#, Go) · `fill_shading_smoothness` (Rust, C++)       | `number` \| `null`  |          | Shading Smoothness [range 0..100].           |
| `fillShadingSteps` (TypeScript, WebAssembly, Java, Python) · `FillShadingSteps` (C#, Go) · `fill_shading_steps` (Rust, C++)                      | `number` \| `null`  |          | Shading Steps [range 1..64].                 |
| `render` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Render` (C#, Go)                                                                  | `integer` \| `null` |          | Render (0: Fill, 1: Edges, 2: Fill & Edges). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createChannelThreshold {#createChannelThreshold}

Create a configured `Channel Threshold` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createChannelThreshold(threshold, channel, invert, blend);
```

```ts [WebAssembly]
const result = StylizeEffects.createChannelThreshold(options);
```

```csharp [C#]
var result = StylizeEffects.CreateChannelThreshold(threshold, channel, invert, blend);
```

```java [Java]
var result = StylizeEffects.createChannelThreshold(threshold, channel, invert, blend);
```

```python [Python]
result = StylizeEffects.create_channel_threshold(threshold, channel, invert, blend)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateChannelThreshold(ctx, options.CreateChannelThresholdOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_channel_threshold(CreateChannelThresholdOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_channel_threshold(threshold, channel, invert, blend);
```

:::

**Parameters** (the fields of `CreateChannelThresholdOptions`)

| Name                                                                                  | Type                | Required | Description                                              |
| ------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)         | `number` \| `null`  |          | Blend w. Original [range 0..100].                        |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)     | `integer` \| `null` |          | Channel (0: Luminance, 1: RGB, 2: Saturation, 3: Alpha). |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go)       | `boolean` \| `null` |          | Invert.                                                  |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go) | `number` \| `null`  |          | Threshold [range 0..255].                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createColorEmboss {#createColorEmboss}

Create a configured `Color Emboss` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createColorEmboss(direction, relief, contrast, blend);
```

```ts [WebAssembly]
const result = StylizeEffects.createColorEmboss(options);
```

```csharp [C#]
var result = StylizeEffects.CreateColorEmboss(direction, relief, contrast, blend);
```

```java [Java]
var result = StylizeEffects.createColorEmboss(direction, relief, contrast, blend);
```

```python [Python]
result = StylizeEffects.create_color_emboss(direction, relief, contrast, blend)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateColorEmboss(ctx, options.CreateColorEmbossOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_color_emboss(CreateColorEmbossOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_color_emboss(direction, relief, contrast, blend);
```

:::

**Parameters** (the fields of `CreateColorEmbossOptions`)

| Name                                                                                  | Type               | Required | Description                         |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)         | `number` \| `null` |          | Blend With Original [range 0..100]. |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)   | `number` \| `null` |          | Contrast [range 0..500].            |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go) | `number` \| `null` |          | Direction.                          |
| `relief` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Relief` (C#, Go)       | `number` \| `null` |          | Relief [range 0..10].               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createEdgeTileRepeat {#createEdgeTileRepeat}

Create a configured `Edge Tile Repeat` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createEdgeTileRepeat(
    expandRight,
    expandLeft,
    expandDown,
    expandUp,
    tiling,
    blendBorders
);
```

```ts [WebAssembly]
const result = StylizeEffects.createEdgeTileRepeat(options);
```

```csharp [C#]
var result = StylizeEffects.CreateEdgeTileRepeat(expandRight, expandLeft, expandDown, expandUp, tiling, blendBorders);
```

```java [Java]
var result = StylizeEffects.createEdgeTileRepeat(expandRight, expandLeft, expandDown, expandUp, tiling, blendBorders);
```

```python [Python]
result = StylizeEffects.create_edge_tile_repeat(expandRight, expandLeft, expandDown, expandUp, tiling, blendBorders)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateEdgeTileRepeat(ctx, options.CreateEdgeTileRepeatOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_edge_tile_repeat(CreateEdgeTileRepeatOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_edge_tile_repeat(expand_right, expand_left, expand_down, expand_up, tiling, blend_borders);
```

:::

**Parameters** (the fields of `CreateEdgeTileRepeatOptions`)

| Name                                                                                                           | Type                | Required | Description                                                                           |
| -------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------- |
| `blendBorders` (TypeScript, WebAssembly, Java, Python) · `BlendBorders` (C#, Go) · `blend_borders` (Rust, C++) | `number` \| `null`  |          | Blend Borders [range 0..100].                                                         |
| `expandDown` (TypeScript, WebAssembly, Java, Python) · `ExpandDown` (C#, Go) · `expand_down` (Rust, C++)       | `number` \| `null`  |          | Expand Down [range 0..4000].                                                          |
| `expandLeft` (TypeScript, WebAssembly, Java, Python) · `ExpandLeft` (C#, Go) · `expand_left` (Rust, C++)       | `number` \| `null`  |          | Expand Left [range 0..4000].                                                          |
| `expandRight` (TypeScript, WebAssembly, Java, Python) · `ExpandRight` (C#, Go) · `expand_right` (Rust, C++)    | `number` \| `null`  |          | Expand Right [range 0..4000].                                                         |
| `expandUp` (TypeScript, WebAssembly, Java, Python) · `ExpandUp` (C#, Go) · `expand_up` (Rust, C++)             | `number` \| `null`  |          | Expand Up [range 0..4000].                                                            |
| `tiling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tiling` (C#, Go)                                | `integer` \| `null` |          | Tiling (0: Repeat, 1: Unfold, 2: Checker Flip H, 3: Checker Flip V, 4: Checker Flip). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createEmboss {#createEmboss}

Create a configured `Emboss` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createEmboss(direction, relief, contrast, blend);
```

```ts [WebAssembly]
const result = StylizeEffects.createEmboss(options);
```

```csharp [C#]
var result = StylizeEffects.CreateEmboss(direction, relief, contrast, blend);
```

```java [Java]
var result = StylizeEffects.createEmboss(direction, relief, contrast, blend);
```

```python [Python]
result = StylizeEffects.create_emboss(direction, relief, contrast, blend)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateEmboss(ctx, options.CreateEmbossOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_emboss(CreateEmbossOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_emboss(direction, relief, contrast, blend);
```

:::

**Parameters** (the fields of `CreateEmbossOptions`)

| Name                                                                                  | Type               | Required | Description                         |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)         | `number` \| `null` |          | Blend With Original [range 0..100]. |
| `contrast` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contrast` (C#, Go)   | `number` \| `null` |          | Contrast [range 0..500].            |
| `direction` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Direction` (C#, Go) | `number` \| `null` |          | Direction.                          |
| `relief` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Relief` (C#, Go)       | `number` \| `null` |          | Relief [range 0..10].               |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFilmBurn {#createFilmBurn}

Create a configured `Film Burn` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createFilmBurn(burn, center, randomSeed);
```

```ts [WebAssembly]
const result = StylizeEffects.createFilmBurn(options);
```

```csharp [C#]
var result = StylizeEffects.CreateFilmBurn(burn, center, randomSeed);
```

```java [Java]
var result = StylizeEffects.createFilmBurn(burn, center, randomSeed);
```

```python [Python]
result = StylizeEffects.create_film_burn(burn, center, randomSeed)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateFilmBurn(ctx, options.CreateFilmBurnOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_film_burn(CreateFilmBurnOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_film_burn(burn, center, random_seed);
```

:::

**Parameters** (the fields of `CreateFilmBurnOptions`)

| Name                                                                                                     | Type                                                 | Required | Description                   |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------- |
| `burn` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Burn` (C#, Go)                              | `number` \| `null`                                   |          | Burn [range 0..100].          |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                          | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                       |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++) | `number` \| `null`                                   |          | Random Seed [range 0..10000]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createFindEdges {#createFindEdges}

Create a configured `Find Edges` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createFindEdges(invert, blend);
```

```ts [WebAssembly]
const result = StylizeEffects.createFindEdges(options);
```

```csharp [C#]
var result = StylizeEffects.CreateFindEdges(invert, blend);
```

```java [Java]
var result = StylizeEffects.createFindEdges(invert, blend);
```

```python [Python]
result = StylizeEffects.create_find_edges(invert, blend)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateFindEdges(ctx, options.CreateFindEdgesOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_find_edges(CreateFindEdgesOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_find_edges(invert, blend);
```

:::

**Parameters** (the fields of `CreateFindEdgesOptions`)

| Name                                                                            | Type                | Required | Description                         |
| ------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)   | `number` \| `null`  |          | Blend With Original [range 0..100]. |
| `invert` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Invert` (C#, Go) | `boolean` \| `null` |          | Invert.                             |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGlassRelief {#createGlassRelief}

Create a configured `Glass Relief` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createGlassRelief(
    bumpMap,
    property,
    softness,
    height,
    displacement,
    using,
    lightIntensity,
    lightColor,
    lightType,
    lightHeight,
    lightPosition,
    lightDirection,
    ambient,
    diffuse,
    specular,
    roughness,
    metal
);
```

```ts [WebAssembly]
const result = StylizeEffects.createGlassRelief(options);
```

```csharp [C#]
var result = StylizeEffects.CreateGlassRelief(bumpMap, property, softness, height, displacement, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambient, diffuse, specular, roughness, metal);
```

```java [Java]
var result = StylizeEffects.createGlassRelief(bumpMap, property, softness, height, displacement, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambient, diffuse, specular, roughness, metal);
```

```python [Python]
result = StylizeEffects.create_glass_relief(bumpMap, property, softness, height, displacement, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambient, diffuse, specular, roughness, metal)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateGlassRelief(ctx, options.CreateGlassReliefOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_glass_relief(CreateGlassReliefOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_glass_relief(bump_map, property, softness, height, displacement, using, light_intensity, light_color, light_type, light_height, light_position, light_direction, ambient, diffuse, specular, roughness, metal);
```

:::

**Parameters** (the fields of `CreateGlassReliefOptions`)

| Name                                                                                                                 | Type                                                 | Required | Description                                                                 |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `ambient` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ambient` (C#, Go)                                    | `number` \| `null`                                   |          | Ambient [range 0..200].                                                     |
| `bumpMap` (TypeScript, WebAssembly, Java, Python) · `BumpMap` (C#, Go) · `bump_map` (Rust, C++)                      | `integer` \| `null`                                  |          | Bump Map.                                                                   |
| `diffuse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Diffuse` (C#, Go)                                    | `number` \| `null`                                   |          | Diffuse [range 0..200].                                                     |
| `displacement` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Displacement` (C#, Go)                          | `number` \| `null`                                   |          | Displacement [range -500..500].                                             |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                      | `number` \| `null`                                   |          | Height [range -100..100].                                                   |
| `lightColor` (TypeScript, WebAssembly, Java, Python) · `LightColor` (C#, Go) · `light_color` (Rust, C++)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                |
| `lightDirection` (TypeScript, WebAssembly, Java, Python) · `LightDirection` (C#, Go) · `light_direction` (Rust, C++) | `number` \| `null`                                   |          | Light Direction.                                                            |
| `lightHeight` (TypeScript, WebAssembly, Java, Python) · `LightHeight` (C#, Go) · `light_height` (Rust, C++)          | `number` \| `null`                                   |          | Light Height [range -100..100].                                             |
| `lightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightIntensity` (C#, Go) · `light_intensity` (Rust, C++) | `number` \| `null`                                   |          | Light Intensity [range 0..400].                                             |
| `lightPosition` (TypeScript, WebAssembly, Java, Python) · `LightPosition` (C#, Go) · `light_position` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                                             |
| `lightType` (TypeScript, WebAssembly, Java, Python) · `LightType` (C#, Go) · `light_type` (Rust, C++)                | `integer` \| `null`                                  |          | Light Type (0: Distant Light, 1: Point Light).                              |
| `metal` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Metal` (C#, Go)                                        | `number` \| `null`                                   |          | Metal [range 0..100].                                                       |
| `property` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Property` (C#, Go)                                  | `integer` \| `null`                                  |          | Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness). |
| `roughness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roughness` (C#, Go)                                | `number` \| `null`                                   |          | Roughness [range 0.001..0.5].                                               |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                  | `number` \| `null`                                   |          | Softness [range 0..200].                                                    |
| `specular` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Specular` (C#, Go)                                  | `number` \| `null`                                   |          | Specular [range 0..200].                                                    |
| `using` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Using` (C#, Go)                                        | `integer` \| `null`                                  |          | Using (0: Effect Light, 1: AE Lights).                                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createGlow {#createGlow}

Create a configured `Glow` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createGlow(
    based,
    threshold,
    radius,
    intensity,
    operation,
    glowOperation,
    colors,
    colorLooping,
    colorLoops,
    colorPhase,
    abMidpoint,
    colorA,
    colorB,
    glowDimensions
);
```

```ts [WebAssembly]
const result = StylizeEffects.createGlow(options);
```

```csharp [C#]
var result = StylizeEffects.CreateGlow(based, threshold, radius, intensity, operation, glowOperation, colors, colorLooping, colorLoops, colorPhase, abMidpoint, colorA, colorB, glowDimensions);
```

```java [Java]
var result = StylizeEffects.createGlow(based, threshold, radius, intensity, operation, glowOperation, colors, colorLooping, colorLoops, colorPhase, abMidpoint, colorA, colorB, glowDimensions);
```

```python [Python]
result = StylizeEffects.create_glow(based, threshold, radius, intensity, operation, glowOperation, colors, colorLooping, colorLoops, colorPhase, abMidpoint, colorA, colorB, glowDimensions)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateGlow(ctx, options.CreateGlowOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_glow(CreateGlowOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_glow(based, threshold, radius, intensity, operation, glow_operation, colors, color_looping, color_loops, color_phase, ab_midpoint, color_a, color_b, glow_dimensions);
```

:::

**Parameters** (the fields of `CreateGlowOptions`)

| Name                                                                                                                 | Type                                               | Required | Description                                                                                                                                                                                                                                     |
| -------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `abMidpoint` (TypeScript, WebAssembly, Java, Python) · `AbMidpoint` (C#, Go) · `ab_midpoint` (Rust, C++)             | `number` \| `null`                                 |          | A & B Midpoint [range 0..100].                                                                                                                                                                                                                  |
| `based` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Based` (C#, Go)                                        | `integer` \| `null`                                |          | Glow Based On (0: Alpha Channel, 1: Color Channels).                                                                                                                                                                                            |
| `colorA` (TypeScript, WebAssembly, Java, Python) · `ColorA` (C#, Go) · `color_a` (Rust, C++)                         | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color A.                                                                                                                                                                                                                                        |
| `colorB` (TypeScript, WebAssembly, Java, Python) · `ColorB` (C#, Go) · `color_b` (Rust, C++)                         | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Color B.                                                                                                                                                                                                                                        |
| `colorLooping` (TypeScript, WebAssembly, Java, Python) · `ColorLooping` (C#, Go) · `color_looping` (Rust, C++)       | `integer` \| `null`                                |          | Color Looping (0: Sawtooth A&gt;B, 1: Sawtooth B&gt;A, 2: Triangle A&gt;B&gt;A, 3: Triangle B&gt;A&gt;B).                                                                                                                                       |
| `colorLoops` (TypeScript, WebAssembly, Java, Python) · `ColorLoops` (C#, Go) · `color_loops` (Rust, C++)             | `number` \| `null`                                 |          | Color Loops [range 1..127].                                                                                                                                                                                                                     |
| `colorPhase` (TypeScript, WebAssembly, Java, Python) · `ColorPhase` (C#, Go) · `color_phase` (Rust, C++)             | `number` \| `null`                                 |          | Color Phase.                                                                                                                                                                                                                                    |
| `colors` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Colors` (C#, Go)                                      | `integer` \| `null`                                |          | Glow Colors (0: Original Colors, 1: A & B Colors, 2: Arbitrary Map).                                                                                                                                                                            |
| `glowDimensions` (TypeScript, WebAssembly, Java, Python) · `GlowDimensions` (C#, Go) · `glow_dimensions` (Rust, C++) | `integer` \| `null`                                |          | Glow Dimensions (0: Horizontal and Vertical, 1: Horizontal, 2: Vertical).                                                                                                                                                                       |
| `glowOperation` (TypeScript, WebAssembly, Java, Python) · `GlowOperation` (C#, Go) · `glow_operation` (Rust, C++)    | `integer` \| `null`                                |          | Glow Operation (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Color Dodge, 8: Color Burn, 9: Darken, 10: Lighten, 11: Difference, 12: Exclusion, 13: Hue, 14: Saturation, 15: Color, 16: Luminosity). |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go)                                | `number` \| `null`                                 |          | Glow Intensity [range 0..255].                                                                                                                                                                                                                  |
| `operation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Operation` (C#, Go)                                | `integer` \| `null`                                |          | Composite Original (0: On Top, 1: Behind, 2: None).                                                                                                                                                                                             |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                      | `number` \| `null`                                 |          | Glow Radius [range 0..1000].                                                                                                                                                                                                                    |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                 |          | Glow Threshold [range 0..100].                                                                                                                                                                                                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createHexagonalTiles {#createHexagonalTiles}

Create a configured `Hexagonal Tiles` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createHexagonalTiles(
    render,
    radius,
    center,
    lockCenterTile,
    rotate,
    smearing
);
```

```ts [WebAssembly]
const result = StylizeEffects.createHexagonalTiles(options);
```

```csharp [C#]
var result = StylizeEffects.CreateHexagonalTiles(render, radius, center, lockCenterTile, rotate, smearing);
```

```java [Java]
var result = StylizeEffects.createHexagonalTiles(render, radius, center, lockCenterTile, rotate, smearing);
```

```python [Python]
result = StylizeEffects.create_hexagonal_tiles(render, radius, center, lockCenterTile, rotate, smearing)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateHexagonalTiles(ctx, options.CreateHexagonalTilesOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_hexagonal_tiles(CreateHexagonalTilesOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_hexagonal_tiles(render, radius, center, lock_center_tile, rotate, smearing);
```

:::

**Parameters** (the fields of `CreateHexagonalTilesOptions`)

| Name                                                                                                                  | Type                                                 | Required | Description                                  |
| --------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                      |
| `lockCenterTile` (TypeScript, WebAssembly, Java, Python) · `LockCenterTile` (C#, Go) · `lock_center_tile` (Rust, C++) | `boolean` \| `null`                                  |          | Lock Center Tile.                            |
| `radius` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Radius` (C#, Go)                                       | `number` \| `null`                                   |          | Radius [range 1..4000].                      |
| `render` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Render` (C#, Go)                                       | `integer` \| `null`                                  |          | Render (0: Normal, 1: Mirrored, 2: Rotated). |
| `rotate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotate` (C#, Go)                                       | `number` \| `null`                                   |          | Rotate.                                      |
| `smearing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smearing` (C#, Go)                                   | `number` \| `null`                                   |          | Smearing [range 0..100].                     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createKaleidoscope {#createKaleidoscope}

Create a configured `Kaleidoscope` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createKaleidoscope(center, size, mirroring, rotation, floatingCenter);
```

```ts [WebAssembly]
const result = StylizeEffects.createKaleidoscope(options);
```

```csharp [C#]
var result = StylizeEffects.CreateKaleidoscope(center, size, mirroring, rotation, floatingCenter);
```

```java [Java]
var result = StylizeEffects.createKaleidoscope(center, size, mirroring, rotation, floatingCenter);
```

```python [Python]
result = StylizeEffects.create_kaleidoscope(center, size, mirroring, rotation, floatingCenter)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateKaleidoscope(ctx, options.CreateKaleidoscopeOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_kaleidoscope(CreateKaleidoscopeOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_kaleidoscope(center, size, mirroring, rotation, floating_center);
```

:::

**Parameters** (the fields of `CreateKaleidoscopeOptions`)

| Name                                                                                                                 | Type                                                 | Required | Description                                                            |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                      | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                                                                |
| `floatingCenter` (TypeScript, WebAssembly, Java, Python) · `FloatingCenter` (C#, Go) · `floating_center` (Rust, C++) | `boolean` \| `null`                                  |          | Floating Center.                                                       |
| `mirroring` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mirroring` (C#, Go)                                | `integer` \| `null`                                  |          | Mirroring (0: Flower, 1: Starlish, 2: Unfold, 3: Wheel, 4: Triangles). |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | `number` \| `null`                                   |          | Rotation.                                                              |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                          | `number` \| `null`                                   |          | Size [range 1..1000].                                                  |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMosaic {#createMosaic}

Create a configured `Mosaic` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createMosaic(horizontal, vertical, sharpColors);
```

```ts [WebAssembly]
const result = StylizeEffects.createMosaic(options);
```

```csharp [C#]
var result = StylizeEffects.CreateMosaic(horizontal, vertical, sharpColors);
```

```java [Java]
var result = StylizeEffects.createMosaic(horizontal, vertical, sharpColors);
```

```python [Python]
result = StylizeEffects.create_mosaic(horizontal, vertical, sharpColors)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateMosaic(ctx, options.CreateMosaicOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_mosaic(CreateMosaicOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_mosaic(horizontal, vertical, sharp_colors);
```

:::

**Parameters** (the fields of `CreateMosaicOptions`)

| Name                                                                                                        | Type                | Required | Description                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------- |
| `horizontal` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Horizontal` (C#, Go)                     | `number` \| `null`  |          | Horizontal Blocks [range 1..4000]. |
| `sharpColors` (TypeScript, WebAssembly, Java, Python) · `SharpColors` (C#, Go) · `sharp_colors` (Rust, C++) | `boolean` \| `null` |          | Sharp Colors.                      |
| `vertical` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertical` (C#, Go)                         | `number` \| `null`  |          | Vertical Blocks [range 1..4000].   |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createMotionTile {#createMotionTile}

Create a configured `Motion Tile` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createMotionTile(
    tileCenter,
    tileWidth,
    tileHeight,
    outputWidth,
    outputHeight,
    mirrorEdges,
    phase,
    horizontalPhaseShift
);
```

```ts [WebAssembly]
const result = StylizeEffects.createMotionTile(options);
```

```csharp [C#]
var result = StylizeEffects.CreateMotionTile(tileCenter, tileWidth, tileHeight, outputWidth, outputHeight, mirrorEdges, phase, horizontalPhaseShift);
```

```java [Java]
var result = StylizeEffects.createMotionTile(tileCenter, tileWidth, tileHeight, outputWidth, outputHeight, mirrorEdges, phase, horizontalPhaseShift);
```

```python [Python]
result = StylizeEffects.create_motion_tile(tileCenter, tileWidth, tileHeight, outputWidth, outputHeight, mirrorEdges, phase, horizontalPhaseShift)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateMotionTile(ctx, options.CreateMotionTileOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_motion_tile(CreateMotionTileOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_motion_tile(tile_center, tile_width, tile_height, output_width, output_height, mirror_edges, phase, horizontal_phase_shift);
```

:::

**Parameters** (the fields of `CreateMotionTileOptions`)

| Name                                                                                                                                    | Type                                                 | Required | Description                    |
| --------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------ |
| `horizontalPhaseShift` (TypeScript, WebAssembly, Java, Python) · `HorizontalPhaseShift` (C#, Go) · `horizontal_phase_shift` (Rust, C++) | `boolean` \| `null`                                  |          | Horizontal Phase Shift.        |
| `mirrorEdges` (TypeScript, WebAssembly, Java, Python) · `MirrorEdges` (C#, Go) · `mirror_edges` (Rust, C++)                             | `boolean` \| `null`                                  |          | Mirror Edges.                  |
| `outputHeight` (TypeScript, WebAssembly, Java, Python) · `OutputHeight` (C#, Go) · `output_height` (Rust, C++)                          | `number` \| `null`                                   |          | Output Height [range 1..1000]. |
| `outputWidth` (TypeScript, WebAssembly, Java, Python) · `OutputWidth` (C#, Go) · `output_width` (Rust, C++)                             | `number` \| `null`                                   |          | Output Width [range 1..1000].  |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)                                                           | `number` \| `null`                                   |          | Phase.                         |
| `tileCenter` (TypeScript, WebAssembly, Java, Python) · `TileCenter` (C#, Go) · `tile_center` (Rust, C++)                                | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Tile Center.                   |
| `tileHeight` (TypeScript, WebAssembly, Java, Python) · `TileHeight` (C#, Go) · `tile_height` (Rust, C++)                                | `number` \| `null`                                   |          | Tile Height [range 1..1000].   |
| `tileWidth` (TypeScript, WebAssembly, Java, Python) · `TileWidth` (C#, Go) · `tile_width` (Rust, C++)                                   | `number` \| `null`                                   |          | Tile Width [range 1..1000].    |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPaletteMap {#createPaletteMap}

Create a configured `Palette Map` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createPaletteMap(
    flowLayer,
    property,
    smoothness,
    sampleA,
    sampleB,
    phase,
    colorLoop
);
```

```ts [WebAssembly]
const result = StylizeEffects.createPaletteMap(options);
```

```csharp [C#]
var result = StylizeEffects.CreatePaletteMap(flowLayer, property, smoothness, sampleA, sampleB, phase, colorLoop);
```

```java [Java]
var result = StylizeEffects.createPaletteMap(flowLayer, property, smoothness, sampleA, sampleB, phase, colorLoop);
```

```python [Python]
result = StylizeEffects.create_palette_map(flowLayer, property, smoothness, sampleA, sampleB, phase, colorLoop)
```

```go [Go]
result, _, err := client.StylizeEffects.CreatePaletteMap(ctx, options.CreatePaletteMapOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_palette_map(CreatePaletteMapOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_palette_map(flow_layer, property, smoothness, sample_a, sample_b, phase, color_loop);
```

:::

**Parameters** (the fields of `CreatePaletteMapOptions`)

| Name                                                                                                  | Type                                                 | Required | Description                                                                                        |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------- |
| `colorLoop` (TypeScript, WebAssembly, Java, Python) · `ColorLoop` (C#, Go) · `color_loop` (Rust, C++) | `integer` \| `null`                                  |          | Color Loop (0: 1x, 1: 2x, 2: 3x, 3: 4x).                                                           |
| `flowLayer` (TypeScript, WebAssembly, Java, Python) · `FlowLayer` (C#, Go) · `flow_layer` (Rust, C++) | `integer` \| `null`                                  |          | Flow Layer.                                                                                        |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)                         | `number` \| `null`                                   |          | Phase.                                                                                             |
| `property` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Property` (C#, Go)                   | `integer` \| `null`                                  |          | Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness, 6: Hue, 7: Saturation). |
| `sampleA` (TypeScript, WebAssembly, Java, Python) · `SampleA` (C#, Go) · `sample_a` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Sample A.                                                                                          |
| `sampleB` (TypeScript, WebAssembly, Java, Python) · `SampleB` (C#, Go) · `sample_b` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Sample B.                                                                                          |
| `smoothness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothness` (C#, Go)               | `number` \| `null`                                   |          | Smoothness [range 0..200].                                                                         |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPlasticShading {#createPlasticShading}

Create a configured `Plastic Shading` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createPlasticShading(
    bumpLayer,
    property,
    softness,
    height,
    cutMin,
    cutMax,
    using,
    lightIntensity,
    lightColor,
    lightType,
    lightHeight,
    lightPosition,
    lightDirection,
    ambientLightColor,
    ambient,
    diffuse,
    dust,
    specular,
    roughness,
    metal
);
```

```ts [WebAssembly]
const result = StylizeEffects.createPlasticShading(options);
```

```csharp [C#]
var result = StylizeEffects.CreatePlasticShading(bumpLayer, property, softness, height, cutMin, cutMax, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambientLightColor, ambient, diffuse, dust, specular, roughness, metal);
```

```java [Java]
var result = StylizeEffects.createPlasticShading(bumpLayer, property, softness, height, cutMin, cutMax, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambientLightColor, ambient, diffuse, dust, specular, roughness, metal);
```

```python [Python]
result = StylizeEffects.create_plastic_shading(bumpLayer, property, softness, height, cutMin, cutMax, using, lightIntensity, lightColor, lightType, lightHeight, lightPosition, lightDirection, ambientLightColor, ambient, diffuse, dust, specular, roughness, metal)
```

```go [Go]
result, _, err := client.StylizeEffects.CreatePlasticShading(ctx, options.CreatePlasticShadingOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_plastic_shading(CreatePlasticShadingOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_plastic_shading(bump_layer, property, softness, height, cut_min, cut_max, using, light_intensity, light_color, light_type, light_height, light_position, light_direction, ambient_light_color, ambient, diffuse, dust, specular, roughness, metal);
```

:::

**Parameters** (the fields of `CreatePlasticShadingOptions`)

| Name                                                                                                                           | Type                                                 | Required | Description                                                                 |
| ------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `ambient` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ambient` (C#, Go)                                              | `number` \| `null`                                   |          | Ambient [range 0..200].                                                     |
| `ambientLightColor` (TypeScript, WebAssembly, Java, Python) · `AmbientLightColor` (C#, Go) · `ambient_light_color` (Rust, C++) | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Ambient Light Color.                                                        |
| `bumpLayer` (TypeScript, WebAssembly, Java, Python) · `BumpLayer` (C#, Go) · `bump_layer` (Rust, C++)                          | `integer` \| `null`                                  |          | Bump Layer.                                                                 |
| `cutMax` (TypeScript, WebAssembly, Java, Python) · `CutMax` (C#, Go) · `cut_max` (Rust, C++)                                   | `number` \| `null`                                   |          | Cut Max [range 0..100].                                                     |
| `cutMin` (TypeScript, WebAssembly, Java, Python) · `CutMin` (C#, Go) · `cut_min` (Rust, C++)                                   | `number` \| `null`                                   |          | Cut Min [range 0..100].                                                     |
| `diffuse` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Diffuse` (C#, Go)                                              | `number` \| `null`                                   |          | Diffuse [range 0..200].                                                     |
| `dust` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dust` (C#, Go)                                                    | `number` \| `null`                                   |          | Dust [range 0..100].                                                        |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                                | `number` \| `null`                                   |          | Height [range -100..100].                                                   |
| `lightColor` (TypeScript, WebAssembly, Java, Python) · `LightColor` (C#, Go) · `light_color` (Rust, C++)                       | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Light Color.                                                                |
| `lightDirection` (TypeScript, WebAssembly, Java, Python) · `LightDirection` (C#, Go) · `light_direction` (Rust, C++)           | `number` \| `null`                                   |          | Light Direction.                                                            |
| `lightHeight` (TypeScript, WebAssembly, Java, Python) · `LightHeight` (C#, Go) · `light_height` (Rust, C++)                    | `number` \| `null`                                   |          | Light Height [range -100..100].                                             |
| `lightIntensity` (TypeScript, WebAssembly, Java, Python) · `LightIntensity` (C#, Go) · `light_intensity` (Rust, C++)           | `number` \| `null`                                   |          | Light Intensity [range 0..400].                                             |
| `lightPosition` (TypeScript, WebAssembly, Java, Python) · `LightPosition` (C#, Go) · `light_position` (Rust, C++)              | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Light Position.                                                             |
| `lightType` (TypeScript, WebAssembly, Java, Python) · `LightType` (C#, Go) · `light_type` (Rust, C++)                          | `integer` \| `null`                                  |          | Light Type (0: Distant Light, 1: Point Light).                              |
| `metal` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Metal` (C#, Go)                                                  | `number` \| `null`                                   |          | Metal [range 0..100].                                                       |
| `property` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Property` (C#, Go)                                            | `integer` \| `null`                                  |          | Property (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Lightness). |
| `roughness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roughness` (C#, Go)                                          | `number` \| `null`                                   |          | Roughness [range 0.001..0.5].                                               |
| `softness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Softness` (C#, Go)                                            | `number` \| `null`                                   |          | Softness [range 0..200].                                                    |
| `specular` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Specular` (C#, Go)                                            | `number` \| `null`                                   |          | Specular [range 0..200].                                                    |
| `using` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Using` (C#, Go)                                                  | `integer` \| `null`                                  |          | Using (0: Effect Light, 1: AE Lights).                                      |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createPosterize {#createPosterize}

Create a configured `Posterize` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createPosterize(level);
```

```ts [WebAssembly]
const result = StylizeEffects.createPosterize(options);
```

```csharp [C#]
var result = StylizeEffects.CreatePosterize(level);
```

```java [Java]
var result = StylizeEffects.createPosterize(level);
```

```python [Python]
result = StylizeEffects.create_posterize(level)
```

```go [Go]
result, _, err := client.StylizeEffects.CreatePosterize(ctx, options.CreatePosterizeOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_posterize(CreatePosterizeOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_posterize(level);
```

:::

**Parameters** (the fields of `CreatePosterizeOptions`)

| Name                                                                          | Type               | Required | Description           |
| ----------------------------------------------------------------------------- | ------------------ | -------- | --------------------- |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go) | `number` \| `null` |          | Level [range 2..255]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRGBThreshold {#createRGBThreshold}

Create a configured `RGB Threshold` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createRGBThreshold(
    redThreshold,
    greenThreshold,
    blueThreshold,
    invertRed,
    invertGreen,
    invertBlue,
    blend
);
```

```ts [WebAssembly]
const result = StylizeEffects.createRGBThreshold(options);
```

```csharp [C#]
var result = StylizeEffects.CreateRGBThreshold(redThreshold, greenThreshold, blueThreshold, invertRed, invertGreen, invertBlue, blend);
```

```java [Java]
var result = StylizeEffects.createRGBThreshold(redThreshold, greenThreshold, blueThreshold, invertRed, invertGreen, invertBlue, blend);
```

```python [Python]
result = StylizeEffects.create_rgb_threshold(redThreshold, greenThreshold, blueThreshold, invertRed, invertGreen, invertBlue, blend)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateRGBThreshold(ctx, options.CreateRGBThresholdOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_rgb_threshold(CreateRGBThresholdOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_rgb_threshold(red_threshold, green_threshold, blue_threshold, invert_red, invert_green, invert_blue, blend);
```

:::

**Parameters** (the fields of `CreateRGBThresholdOptions`)

| Name                                                                                                                 | Type                | Required | Description                       |
| -------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------- |
| `blend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Blend` (C#, Go)                                        | `number` \| `null`  |          | Blend w. Original [range 0..100]. |
| `blueThreshold` (TypeScript, WebAssembly, Java, Python) · `BlueThreshold` (C#, Go) · `blue_threshold` (Rust, C++)    | `number` \| `null`  |          | Blue Threshold [range 0..255].    |
| `greenThreshold` (TypeScript, WebAssembly, Java, Python) · `GreenThreshold` (C#, Go) · `green_threshold` (Rust, C++) | `number` \| `null`  |          | Green Threshold [range 0..255].   |
| `invertBlue` (TypeScript, WebAssembly, Java, Python) · `InvertBlue` (C#, Go) · `invert_blue` (Rust, C++)             | `boolean` \| `null` |          | Invert Blue Channel.              |
| `invertGreen` (TypeScript, WebAssembly, Java, Python) · `InvertGreen` (C#, Go) · `invert_green` (Rust, C++)          | `boolean` \| `null` |          | Invert Green Channel.             |
| `invertRed` (TypeScript, WebAssembly, Java, Python) · `InvertRed` (C#, Go) · `invert_red` (Rust, C++)                | `boolean` \| `null` |          | Invert Red Channel.               |
| `redThreshold` (TypeScript, WebAssembly, Java, Python) · `RedThreshold` (C#, Go) · `red_threshold` (Rust, C++)       | `number` \| `null`  |          | Red Threshold [range 0..255].     |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createRoughenEdges {#createRoughenEdges}

Create a configured `Roughen Edges` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createRoughenEdges(
    edgeType,
    edgeColor,
    border,
    edgeSharpness,
    fractalInfluence,
    scale,
    stretch,
    offset,
    complexity,
    evolution,
    evolutionOptionsCycleEvolution,
    evolutionOptionsCycle,
    evolutionOptionsRandomSeed
);
```

```ts [WebAssembly]
const result = StylizeEffects.createRoughenEdges(options);
```

```csharp [C#]
var result = StylizeEffects.CreateRoughenEdges(edgeType, edgeColor, border, edgeSharpness, fractalInfluence, scale, stretch, offset, complexity, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed);
```

```java [Java]
var result = StylizeEffects.createRoughenEdges(edgeType, edgeColor, border, edgeSharpness, fractalInfluence, scale, stretch, offset, complexity, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed);
```

```python [Python]
result = StylizeEffects.create_roughen_edges(edgeType, edgeColor, border, edgeSharpness, fractalInfluence, scale, stretch, offset, complexity, evolution, evolutionOptionsCycleEvolution, evolutionOptionsCycle, evolutionOptionsRandomSeed)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateRoughenEdges(ctx, options.CreateRoughenEdgesOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_roughen_edges(CreateRoughenEdgesOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_roughen_edges(edge_type, edge_color, border, edge_sharpness, fractal_influence, scale, stretch, offset, complexity, evolution, evolution_options_cycle_evolution, evolution_options_cycle, evolution_options_random_seed);
```

:::

**Parameters** (the fields of `CreateRoughenEdgesOptions`)

| Name                                                                                                                                                                   | Type                                                 | Required | Description                                                                                                             |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `border` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Border` (C#, Go)                                                                                        | `number` \| `null`                                   |          | Border [range 0..500].                                                                                                  |
| `complexity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Complexity` (C#, Go)                                                                                | `number` \| `null`                                   |          | Complexity [range 1..10].                                                                                               |
| `edgeColor` (TypeScript, WebAssembly, Java, Python) · `EdgeColor` (C#, Go) · `edge_color` (Rust, C++)                                                                  | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | Edge Color.                                                                                                             |
| `edgeSharpness` (TypeScript, WebAssembly, Java, Python) · `EdgeSharpness` (C#, Go) · `edge_sharpness` (Rust, C++)                                                      | `number` \| `null`                                   |          | Edge Sharpness [range 0..10].                                                                                           |
| `edgeType` (TypeScript, WebAssembly, Java, Python) · `EdgeType` (C#, Go) · `edge_type` (Rust, C++)                                                                     | `integer` \| `null`                                  |          | Edge Type (0: Roughen, 1: Roughen Color, 2: Cut, 3: Spiky, 4: Rusty, 5: Rusty Color, 6: Photocopy, 7: Photocopy Color). |
| `evolution` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Evolution` (C#, Go)                                                                                  | `number` \| `null`                                   |          | Evolution.                                                                                                              |
| `evolutionOptionsCycle` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycle` (C#, Go) · `evolution_options_cycle` (Rust, C++)                             | `number` \| `null`                                   |          | Cycle (in Revolutions) [range 1..1000].                                                                                 |
| `evolutionOptionsCycleEvolution` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsCycleEvolution` (C#, Go) · `evolution_options_cycle_evolution` (Rust, C++) | `boolean` \| `null`                                  |          | Cycle Evolution.                                                                                                        |
| `evolutionOptionsRandomSeed` (TypeScript, WebAssembly, Java, Python) · `EvolutionOptionsRandomSeed` (C#, Go) · `evolution_options_random_seed` (Rust, C++)             | `number` \| `null`                                   |          | Random Seed [range 0..10000].                                                                                           |
| `fractalInfluence` (TypeScript, WebAssembly, Java, Python) · `FractalInfluence` (C#, Go) · `fractal_influence` (Rust, C++)                                             | `number` \| `null`                                   |          | Fractal Influence [range 0..1].                                                                                         |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)                                                                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Offset (Turbulence).                                                                                                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                                                          | `number` \| `null`                                   |          | Scale [range 10..1000].                                                                                                 |
| `stretch` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stretch` (C#, Go)                                                                                      | `number` \| `null`                                   |          | Stretch Width or Height [range -10..10].                                                                                |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createScatter {#createScatter}

Create a configured `Scatter` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createScatter(amount, grain, randomizeEveryFrame);
```

```ts [WebAssembly]
const result = StylizeEffects.createScatter(options);
```

```csharp [C#]
var result = StylizeEffects.CreateScatter(amount, grain, randomizeEveryFrame);
```

```java [Java]
var result = StylizeEffects.createScatter(amount, grain, randomizeEveryFrame);
```

```python [Python]
result = StylizeEffects.create_scatter(amount, grain, randomizeEveryFrame)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateScatter(ctx, options.CreateScatterOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_scatter(CreateScatterOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_scatter(amount, grain, randomize_every_frame);
```

:::

**Parameters** (the fields of `CreateScatterOptions`)

| Name                                                                                                                                 | Type                | Required | Description                                  |
| ------------------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | -------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)                                                      | `number` \| `null`  |          | Scatter Amount [range 0..1000].              |
| `grain` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Grain` (C#, Go)                                                        | `integer` \| `null` |          | Grain (0: Both, 1: Horizontal, 2: Vertical). |
| `randomizeEveryFrame` (TypeScript, WebAssembly, Java, Python) · `RandomizeEveryFrame` (C#, Go) · `randomize_every_frame` (Rust, C++) | `boolean` \| `null` |          | Scatter Randomness.                          |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createStrobeLight {#createStrobeLight}

Create a configured `Strobe Light` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createStrobeLight(
    strobeColor,
    blendWithOriginal,
    strobeDuration,
    strobePeriod,
    randomStrobeProbability,
    strobe,
    strobeOperator,
    randomSeed
);
```

```ts [WebAssembly]
const result = StylizeEffects.createStrobeLight(options);
```

```csharp [C#]
var result = StylizeEffects.CreateStrobeLight(strobeColor, blendWithOriginal, strobeDuration, strobePeriod, randomStrobeProbability, strobe, strobeOperator, randomSeed);
```

```java [Java]
var result = StylizeEffects.createStrobeLight(strobeColor, blendWithOriginal, strobeDuration, strobePeriod, randomStrobeProbability, strobe, strobeOperator, randomSeed);
```

```python [Python]
result = StylizeEffects.create_strobe_light(strobeColor, blendWithOriginal, strobeDuration, strobePeriod, randomStrobeProbability, strobe, strobeOperator, randomSeed)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateStrobeLight(ctx, options.CreateStrobeLightOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_strobe_light(CreateStrobeLightOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_strobe_light(strobe_color, blend_with_original, strobe_duration, strobe_period, random_strobe_probability, strobe, strobe_operator, random_seed);
```

:::

**Parameters** (the fields of `CreateStrobeLightOptions`)

| Name                                                                                                                                             | Type                                               | Required | Description                                                                                                   |
| ------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------- |
| `blendWithOriginal` (TypeScript, WebAssembly, Java, Python) · `BlendWithOriginal` (C#, Go) · `blend_with_original` (Rust, C++)                   | `number` \| `null`                                 |          | Blend With Original [range 0..100].                                                                           |
| `randomSeed` (TypeScript, WebAssembly, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                                         | `number` \| `null`                                 |          | Random Seed [range 0..100000].                                                                                |
| `randomStrobeProbability` (TypeScript, WebAssembly, Java, Python) · `RandomStrobeProbability` (C#, Go) · `random_strobe_probability` (Rust, C++) | `number` \| `null`                                 |          | Random Strobe Probability [range 0..100].                                                                     |
| `strobe` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Strobe` (C#, Go)                                                                  | `integer` \| `null`                                |          | Strobe (0: Operates On Color Only, 1: Makes Layer Transparent).                                               |
| `strobeColor` (TypeScript, WebAssembly, Java, Python) · `StrobeColor` (C#, Go) · `strobe_color` (Rust, C++)                                      | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | Strobe Color.                                                                                                 |
| `strobeDuration` (TypeScript, WebAssembly, Java, Python) · `StrobeDuration` (C#, Go) · `strobe_duration` (Rust, C++)                             | `number` \| `null`                                 |          | Strobe Duration (secs) [range 0..30].                                                                         |
| `strobeOperator` (TypeScript, WebAssembly, Java, Python) · `StrobeOperator` (C#, Go) · `strobe_operator` (Rust, C++)                             | `integer` \| `null`                                |          | Strobe Operator (0: Copy, 1: Add, 2: Subtract, 3: Multiply, 4: Difference, 5: Screen, 6: Lighten, 7: Darken). |
| `strobePeriod` (TypeScript, WebAssembly, Java, Python) · `StrobePeriod` (C#, Go) · `strobe_period` (Rust, C++)                                   | `number` \| `null`                                 |          | Strobe Period (secs) [range 0..30].                                                                           |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createTexturize {#createTexturize}

Create a configured `Texturize` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createTexturize(
    textureLayer,
    lightDirection,
    textureContrast,
    texturePlacement
);
```

```ts [WebAssembly]
const result = StylizeEffects.createTexturize(options);
```

```csharp [C#]
var result = StylizeEffects.CreateTexturize(textureLayer, lightDirection, textureContrast, texturePlacement);
```

```java [Java]
var result = StylizeEffects.createTexturize(textureLayer, lightDirection, textureContrast, texturePlacement);
```

```python [Python]
result = StylizeEffects.create_texturize(textureLayer, lightDirection, textureContrast, texturePlacement)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateTexturize(ctx, options.CreateTexturizeOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_texturize(CreateTexturizeOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_texturize(texture_layer, light_direction, texture_contrast, texture_placement);
```

:::

**Parameters** (the fields of `CreateTexturizeOptions`)

| Name                                                                                                                       | Type                | Required | Description                                                                        |
| -------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------- |
| `lightDirection` (TypeScript, WebAssembly, Java, Python) · `LightDirection` (C#, Go) · `light_direction` (Rust, C++)       | `number` \| `null`  |          | Light Direction.                                                                   |
| `textureContrast` (TypeScript, WebAssembly, Java, Python) · `TextureContrast` (C#, Go) · `texture_contrast` (Rust, C++)    | `number` \| `null`  |          | Texture Contrast [range 0..2].                                                     |
| `textureLayer` (TypeScript, WebAssembly, Java, Python) · `TextureLayer` (C#, Go) · `texture_layer` (Rust, C++)             | `integer` \| `null` |          | Texture Layer.                                                                     |
| `texturePlacement` (TypeScript, WebAssembly, Java, Python) · `TexturePlacement` (C#, Go) · `texture_placement` (Rust, C++) | `integer` \| `null` |          | Texture Placement (0: Tile Texture, 1: Center Texture, 2: Stretch Texture to Fit). |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createThreshold {#createThreshold}

Create a configured `Threshold` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createThreshold(level);
```

```ts [WebAssembly]
const result = StylizeEffects.createThreshold(options);
```

```csharp [C#]
var result = StylizeEffects.CreateThreshold(level);
```

```java [Java]
var result = StylizeEffects.createThreshold(level);
```

```python [Python]
result = StylizeEffects.create_threshold(level)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateThreshold(ctx, options.CreateThresholdOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_threshold(CreateThresholdOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_threshold(level);
```

:::

**Parameters** (the fields of `CreateThresholdOptions`)

| Name                                                                          | Type               | Required | Description           |
| ----------------------------------------------------------------------------- | ------------------ | -------- | --------------------- |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go) | `number` \| `null` |          | Level [range 0..255]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model

## createVignette {#createVignette}

Create a configured `Vignette` Stylize effect model with EffectCraft's parameters and defaults.

::: code-group

```ts [TypeScript]
const result = StylizeEffects.createVignette(amount, angleOfView, center, pinHighlights);
```

```ts [WebAssembly]
const result = StylizeEffects.createVignette(options);
```

```csharp [C#]
var result = StylizeEffects.CreateVignette(amount, angleOfView, center, pinHighlights);
```

```java [Java]
var result = StylizeEffects.createVignette(amount, angleOfView, center, pinHighlights);
```

```python [Python]
result = StylizeEffects.create_vignette(amount, angleOfView, center, pinHighlights)
```

```go [Go]
result, _, err := client.StylizeEffects.CreateVignette(ctx, options.CreateVignetteOptions{})
```

```rust [Rust]
let result = StylizeEffects::create_vignette(CreateVignetteOptions::default())?;
```

```cpp [C++]
auto result = StylizeEffects::create_vignette(amount, angle_of_view, center, pin_highlights);
```

:::

**Parameters** (the fields of `CreateVignetteOptions`)

| Name                                                                                                              | Type                                                 | Required | Description                    |
| ----------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------ |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)                                   | `number` \| `null`                                   |          | Amount [range -100..100].      |
| `angleOfView` (TypeScript, WebAssembly, Java, Python) · `AngleOfView` (C#, Go) · `angle_of_view` (Rust, C++)      | `number` \| `null`                                   |          | Angle of View [range 0..179].  |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                   | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | Center.                        |
| `pinHighlights` (TypeScript, WebAssembly, Java, Python) · `PinHighlights` (C#, Go) · `pin_highlights` (Rust, C++) | `number` \| `null`                                   |          | Pin Highlights [range 0..100]. |

**Returns** [Effect](/reference/sdk/models/e#Effect): The configured effect model
