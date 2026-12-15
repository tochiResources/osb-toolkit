# Text

The abstract stateless osbClient `Text` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `layout`

Lay out text against a bitmap glyph atlas and return positioned glyphs.

```ts
static layout(atlas: GlyphAtlas, text: string): TextLayoutResult
static layout(atlas: GlyphAtlas, text: string, layoutOptions: TextOptions): TextLayoutResult
static layout(options: TextLayoutOptions): TextLayoutResult
```

**Options — `TextLayoutOptions`**

A text layout/plane request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `atlas` | `GlyphAtlas` | yes | The glyph atlas. |
| `text` | `string` | yes | The text. |
| `layoutOptions` | `TextOptions` | no | The layout options. |

### `plane`

Create a 3D text node ready to add to a scene from laid-out glyphs.

```ts
static plane(atlas: GlyphAtlas, text: string): Node3d
static plane(atlas: GlyphAtlas, text: string, layoutOptions: TextOptions): Node3d
static plane(options: TextLayoutOptions): Node3d
```

**Options — `TextLayoutOptions`**

A text layout/plane request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `atlas` | `GlyphAtlas` | yes | The glyph atlas. |
| `text` | `string` | yes | The text. |
| `layoutOptions` | `TextOptions` | no | The layout options. |
