# Text

The osbClient `Text` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `layout`

Lay out text against a bitmap glyph atlas and return positioned glyphs.

```ts
layout(atlas: GlyphAtlasInput, text: string): TextLayoutResult
layout(atlas: GlyphAtlasInput, text: string, layoutOptions: TextOptionsInput): TextLayoutResult
layout(options: TextLayoutOptions): TextLayoutResult
```

**Options — `TextLayoutOptions`**

A text layout/plane request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `atlas` | `GlyphAtlasInput` | yes | The glyph atlas. |
| `text` | `string` | yes | The text. |
| `layoutOptions` | `TextOptionsInput` | no | The layout options. |

### `plane`

Create a 3D text node ready to add to a scene from laid-out glyphs.

```ts
plane(atlas: GlyphAtlasInput, text: string): Node3dInput
plane(atlas: GlyphAtlasInput, text: string, layoutOptions: TextOptionsInput): Node3dInput
plane(options: TextLayoutOptions): Node3dInput
```

**Options — `TextLayoutOptions`**

A text layout/plane request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `atlas` | `GlyphAtlasInput` | yes | The glyph atlas. |
| `text` | `string` | yes | The text. |
| `layoutOptions` | `TextOptionsInput` | no | The layout options. |
