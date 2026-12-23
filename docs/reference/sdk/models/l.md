---
title: Models · L
outline: [2]
---

# Models · L

## Layer2d {#Layer2d}

A storyboard layer bound to the 2D object model.

| Name                                                                                               | Type                                         | Required | Description                                                                                                             |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                  | [Effect](/reference/sdk/models/e#Effect)[]   |          | The effects attached to this layer (an effect layer applies them recursively to its sprites, groups and scene objects). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                    | yes      | The storyboard layer handle.                                                                                            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string`                                     |          | The layer name.                                                                                                         |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) |          | The osu! layer the layer's objects are written to.                                                                      |

## Layer2dAutopilotCursorCreateRequest {#Layer2dAutopilotCursorCreateRequest}

Create an autopilot/replay cursor on a 2D layer as one node of sprite children.

A `object`.

## Layer2dHitobjectsCreateRequest {#Layer2dHitobjectsCreateRequest}

Create the beatmap's hit objects on a 2D layer as one node of sprite children.

A `object`.

## Layer2dLineCreateRequest {#Layer2dLineCreateRequest}

Create a 2D line on a layer.

A `object`.

## Layer2dMeshCreateRequest {#Layer2dMeshCreateRequest}

Create a 2D mesh on a layer.

A `object`.

## Layer2dObjectRequest {#Layer2dObjectRequest}

Look up a 2D object created on a layer by index or name.

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

## Layer2dSpinnerCreateRequest {#Layer2dSpinnerCreateRequest}

Create the beatmap's spinners on a 2D layer as one node of sprite children.

A `object`.

## Layer2dSpriteCreateRequest {#Layer2dSpriteCreateRequest}

Create a 2D sprite or animation on a layer.

A `object`.

## Layer2dTextCreateRequest {#Layer2dTextCreateRequest}

Create a text on a 2D layer: a parent node at `position` holding one centred
sprite child per letter, word, sentence, line or paragraph, in reading order.

| Name                                                                                  | Type                                           | Required | Description                                                   |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)       | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) |          | The point of the text placed at `position`.                   |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       |          | The mapset-relative directory the unit images are written to. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)         | [Layer2d](/reference/sdk/models/l#Layer2d)     | yes      | The layer to create the text on.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` \| `null`                             |          | An optional node name.                                        |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2)     |          | Where the text's anchor is placed.                            |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The text style.                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text to render.                                           |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | Which units become separate sprites.                          |

## Layer2dTriangleCreateRequest {#Layer2dTriangleCreateRequest}

Create a 2D triangle on a layer.

A `object`.

## Layer3d {#Layer3d}

A storyboard layer bound to the 3D object model.

| Name                                                                                               | Type                                         | Required | Description                                                                                                             |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                  | [Effect](/reference/sdk/models/e#Effect)[]   |          | The effects attached to this layer (an effect layer applies them recursively to its sprites, groups and scene objects). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                    | yes      | The storyboard layer handle.                                                                                            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string`                                     |          | The layer name.                                                                                                         |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) |          | The osu! layer the layer's objects are written to.                                                                      |

## Layer3dAutopilotCursorCreateRequest {#Layer3dAutopilotCursorCreateRequest}

Create an autopilot/replay cursor on a 3D layer as one node of sprite children.

A `object`.

## Layer3dHitobjectsCreateRequest {#Layer3dHitobjectsCreateRequest}

Create the beatmap's hit objects on a 3D layer as one node of sprite children.

A `object`.

## Layer3dLineCreateRequest {#Layer3dLineCreateRequest}

Create a 3D line on a layer.

A `object`.

## Layer3dLineExCreateRequest {#Layer3dLineExCreateRequest}

Create an extended 3D line (edge/cap sprites) on a layer.

A `object`.

## Layer3dMeshCreateRequest {#Layer3dMeshCreateRequest}

Create a 3D mesh on a layer.

A `object`.

## Layer3dObjectRequest {#Layer3dObjectRequest}

Look up a 3D object created on a layer by index or name.

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

## Layer3dSpinnerCreateRequest {#Layer3dSpinnerCreateRequest}

Create the beatmap's spinners on a 3D layer as one node of sprite children.

A `object`.

## Layer3dSpriteCreateRequest {#Layer3dSpriteCreateRequest}

Create a 3D sprite or animation on a layer.

A `object`.

## Layer3dTextCreateRequest {#Layer3dTextCreateRequest}

Create a text on a 3D layer: a parent node at `position` holding one centred
sprite child per letter, word, sentence, line or paragraph, in reading order,
laid out on the node's XY plane.

| Name                                                                                  | Type                                           | Required | Description                                                   |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)       | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) |          | The point of the text placed at `position`.                   |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       |          | The mapset-relative directory the unit images are written to. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)         | [Layer3d](/reference/sdk/models/l#Layer3d)     | yes      | The layer to create the text on.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` \| `null`                             |          | An optional node name.                                        |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)   | [Vector3](/reference/sdk/models/v#Vector3)     |          | Where the text's anchor is placed.                            |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The text style.                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text to render.                                           |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | Which units become separate sprites.                          |

## Layer3dTriangleCreateRequest {#Layer3dTriangleCreateRequest}

Create a 3D triangle on a layer.

A `object`.

## LayerAutopilotCursorCreateRequest {#LayerAutopilotCursorCreateRequest}

Create an autopilot/replay cursor on a layer.

A `object`.

## LayerConfigureRequest {#LayerConfigureRequest}

Set a layer's or group's static configuration: reverse depth and in/out
points applied to every sprite and sample in it (intersected with their own).

| Name                                                                                                           | Type                                                         | Required | Description                                                                                                                                                                                                                                    |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)    | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them). Either point of a pair may be left open: it then runs to the first or last command. Pairs are resolved into ordered, merged timespans. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                  | `integer`                                                    | yes      | The layer or group handle.                                                                                                                                                                                                                     |
| `reverseDepth` (TypeScript, WebAssembly, Java, Python) · `ReverseDepth` (C#, Go) · `reverse_depth` (Rust, C++) | `boolean` \| `null`                                          |          | Whether children are emitted in reverse order.                                                                                                                                                                                                 |

## LayerHandle {#LayerHandle}

A stable handle to a layer in a runtime's storyboard.

| Name                                                                          | Type      | Required | Description      |
| ----------------------------------------------------------------------------- | --------- | -------- | ---------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer index. |

## LayerHandleRequest {#LayerHandleRequest}

Resolve or create a layer by name or index.

| Name                                                                                                        | Type                                                   | Required | Description                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up, optionally constrained by `osbLayer`.                                                                                                                                                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients when binding a layer value.                                                                                                                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use.                                                                                                                                                   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`. |

## LayerHitobjectsCreateRequest {#LayerHitobjectsCreateRequest}

Create the beatmap's hit objects (circles, sliders and spinners) on a layer.

A `object`.

## LayerObjectRequest {#LayerObjectRequest}

Look up a sprite, animation or sample on a layer or group by index.

| Name                                                                          | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The index among the layer's sprites, animations or samples. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer or group handle.                                  |

## LayerSpinnerCreateRequest {#LayerSpinnerCreateRequest}

Create the beatmap's spinners on a layer.

A `object`.

## LayerTextCreateRequest {#LayerTextCreateRequest}

A request to create a text as a sprite group on a layer: one sprite per
unit inside a group positioned at `position`, so group commands move the
whole text and sprite commands move single units.

| Name                                                                                  | Type                                           | Required | Description                                       |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)       | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) |          | Which point of the text block sits at `position`. |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       |          | The unit image folder, relative to the mapset.    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)         | `integer`                                      | yes      | The layer (or group) handle.                      |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2)     |          | The group position in storyboard pixels.          |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.                                        |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text.                                         |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | How the text is split into sprites.               |

## LayerTreatment {#LayerTreatment}

How a layer reaches the storyboard.

One of `"native"`, `"bake"`, `"synthesize"`, `"skip"`.

## LegacyAxis {#LegacyAxis}

The legacy screen-orientation axis for [`SpriteOrientation`].

One of `"fixed"`, `"unitX"`, `"unitY"`.

## Line2d {#Line2d}

A line/capsule leaf inside a 2D scene.

| Name                                                                                                        | Type                                                     | Required | Description                                     |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.     |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | The line end point in local coordinates.        |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)           | yes      | The texture anchor origin.                      |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                               | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | The line start point in local coordinates.      |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The line texture path (relative to the mapset). |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                       | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | The line thickness in pixels.                   |

## Line2dConfigureRequest {#Line2dConfigureRequest}

Set a 2D line's static configuration and geometry.

A `object`.

## Line2dCreateRequest {#Line2dCreateRequest}

Create a 2D line node referencing a line texture with optional origin and bitmap size.

| Name                                                                                                        | Type                                                     | Required | Description                                       |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | An optional line node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The line anchor origin.                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The line texture path.                            |

## Line2dInfo {#Line2dInfo}

Identity information for a 2D line leaf.

A `object`.

## Line2dState {#Line2dState}

Sampled state of a 2D line.

A `object`.

## Line3dConfigureRequest {#Line3dConfigureRequest}

Set a 3D line's static configuration and geometry.

A `object`.

## Line3dCreateRequest {#Line3dCreateRequest}

Create a 3D line node referencing a line texture with optional origin and bitmap size.

| Name                                                                                                        | Type                 | Required | Description                                       |
| ----------------------------------------------------------------------------------------------------------- | -------------------- | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null` |          | The texture size used for scale conversion.       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`   |          | An optional line node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | `integer` \| `null`  |          | The line anchor origin id (`0..8`).               |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`             | yes      | The line texture path.                            |

## Line3dExCreateRequest {#Line3dExCreateRequest}

A `Line3d.createEx` request (extended line with separate start/end thickness).

| Name                                                                                                                  | Type                 | Required | Description                                  |
| --------------------------------------------------------------------------------------------------------------------- | -------------------- | -------- | -------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)              | `number`[] \| `null` |          | The texture size used for scale conversion.  |
| `capOverlap` (TypeScript, WebAssembly, Java, Python) · `CapOverlap` (C#, Go) · `cap_overlap` (Rust, C++)              | `number` \| `null`   |          | Cap overlap distance.                        |
| `capSprite` (TypeScript, WebAssembly, Java, Python) · `CapSprite` (C#, Go) · `cap_sprite` (Rust, C++)                 | `string` \| `null`   |          | Optional cap texture path.                   |
| `edgeOverlap` (TypeScript, WebAssembly, Java, Python) · `EdgeOverlap` (C#, Go) · `edge_overlap` (Rust, C++)           | `number` \| `null`   |          | Minimum visible edge height.                 |
| `edgeSprite` (TypeScript, WebAssembly, Java, Python) · `EdgeSprite` (C#, Go) · `edge_sprite` (Rust, C++)              | `string` \| `null`   |          | Optional edge texture path.                  |
| `enableEndCap` (TypeScript, WebAssembly, Java, Python) · `EnableEndCap` (C#, Go) · `enable_end_cap` (Rust, C++)       | `boolean` \| `null`  |          | Whether the end cap is enabled.              |
| `enableStartCap` (TypeScript, WebAssembly, Java, Python) · `EnableStartCap` (C#, Go) · `enable_start_cap` (Rust, C++) | `boolean` \| `null`  |          | Whether the start cap is enabled.            |
| `endThickness` (TypeScript, WebAssembly, Java, Python) · `EndThickness` (C#, Go) · `end_thickness` (Rust, C++)        | `number` \| `null`   |          | Initial end thickness multiplier.            |
| `orientedCaps` (TypeScript, WebAssembly, Java, Python) · `OrientedCaps` (C#, Go) · `oriented_caps` (Rust, C++)        | `boolean` \| `null`  |          | Whether caps rotate with the line direction. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                       | `integer` \| `null`  |          | The line anchor origin id (`0..8`).          |
| `startThickness` (TypeScript, WebAssembly, Java, Python) · `StartThickness` (C#, Go) · `start_thickness` (Rust, C++)  | `number` \| `null`   |          | Initial start thickness multiplier.          |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)           | `string`             | yes      | The body texture path.                       |

## Line3dInfo {#Line3dInfo}

Identity information for a 3D line leaf.

A `object`.

## Line3dState {#Line3dState}

Sampled state of a 3D line.

A `object`.

## LinearGradient {#LinearGradient}

A two-colour linear gradient.

| Name                                                                          | Type                                           | Required | Description                                            |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number`                                       | yes      | The gradient direction in degrees (0 = left-to-right). |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)   | [RgbaColor](/reference/sdk/models/r#RgbaColor) | yes      | The colour at the gradient's start.                    |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)       | [RgbaColor](/reference/sdk/models/r#RgbaColor) | yes      | The colour at the gradient's end.                      |

## LineCap {#LineCap}

A line cap applied to stroke ends.

One of `"Butt"`, `"Round"`, `"Square"`.

## LineIntersectRequest {#LineIntersectRequest}

A line-segment intersection request.

| Name                                                                    | Type                                       | Required | Description                 |
| ----------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `a1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A1` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first segment's start.  |
| `a2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A2` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first segment's end.    |
| `b1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B1` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second segment's start. |
| `b2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B2` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second segment's end.   |

## LineJoin {#LineJoin}

A line join applied to stroke corners.

One of `"Miter"`, `"Bevel"`, `"Round"`.

## LoadBeatmapResult {#LoadBeatmapResult}

A summary of a loaded beatmap.

| Name                                                                                                           | Type      | Required | Description                   |
| -------------------------------------------------------------------------------------------------------------- | --------- | -------- | ----------------------------- |
| `hitObjects` (TypeScript, WebAssembly, Java, Python) · `HitObjects` (C#, Go) · `hit_objects` (Rust, C++)       | `integer` | yes      | The number of hit objects.    |
| `timingPoints` (TypeScript, WebAssembly, Java, Python) · `TimingPoints` (C#, Go) · `timing_points` (Rust, C++) | `integer` | yes      | The number of control points. |

## LodSampleResult {#LodSampleResult}

The LOD selected for a camera distance.

| Name                                                                                                                  | Type               | Required | Description                                                          |
| --------------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------- |
| `detailScale` (TypeScript, WebAssembly, Java, Python) · `DetailScale` (C#, Go) · `detail_scale` (Rust, C++)           | `number`           | yes      | The detail scale for the selected level.                             |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go)                                   | `number`           | yes      | The queried distance in world units.                                 |
| `distanceToNext` (TypeScript, WebAssembly, Java, Python) · `DistanceToNext` (C#, Go) · `distance_to_next` (Rust, C++) | `number` \| `null` |          | Distance to the next LOD threshold, or `null` at the coarsest level. |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)                                         | `integer`          | yes      | The zero-based LOD level (0 is full detail).                         |
| `ratio` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ratio` (C#, Go)                                         | `number`           | yes      | The normalized distance relative to the camera extent.               |

## LODSpriteInfo {#LODSpriteInfo}

Level-of-detail fallback sprite metadata.

| Name                                                                                                        | Type      | Required | Description                                  |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------- |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)                               | `integer` |          | The LOD level at which the fallback applies. |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                           | `number`  |          | The fallback opacity multiplier.             |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`  |          | The fallback texture path.                   |

## LoopDetectionOutput {#LoopDetectionOutput}

The detected fundamental period of a sampled signal.

| Name                                                                            | Type     | Required | Description                               |
| ------------------------------------------------------------------------------- | -------- | -------- | ----------------------------------------- |
| `error` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Error` (C#, Go)   | `number` | yes      | Maximum mismatch for the detected period. |
| `period` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Period` (C#, Go) | `number` | yes      | The fundamental period.                   |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)   | `number` | yes      | Phase offset (the first sample time).     |

## LoopDetectRequest {#LoopDetectRequest}

Detect a repeating loop period in a channel or sample sequence.

| Name                                                                                                  | Type                                               | Required | Description               |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------- |
| `maxPeriod` (TypeScript, WebAssembly, Java, Python) · `MaxPeriod` (C#, Go) · `max_period` (Rust, C++) | `number`                                           | yes      | Maximum candidate period. |
| `minPeriod` (TypeScript, WebAssembly, Java, Python) · `MinPeriod` (C#, Go) · `min_period` (Rust, C++) | `number`                                           | yes      | Minimum candidate period. |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)                     | [LoopSample](/reference/sdk/models/l#LoopSample)[] | yes      | The sampled signal.       |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                 | `number`                                           | yes      | Maximum allowed mismatch. |

## LoopDetectResult {#LoopDetectResult}

The `Loop.detect` result.

| Name                                                                                  | Type                                                                         | Required | Description                                          |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ---------------------------------------------------- |
| `detection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Detection` (C#, Go) | [LoopDetectionOutput](/reference/sdk/models/l#LoopDetectionOutput) \| `null` |          | The detected loop, or `null` when no period matched. |

## LoopSample {#LoopSample}

One sampled signal point used by loop detection.

| Name                                                                          | Type     | Required | Description    |
| ----------------------------------------------------------------------------- | -------- | -------- | -------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` | yes      | Sample time.   |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | Sampled value. |
