# ImageGen

The abstract stateless osbClient `ImageGen` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `packAtlas`

Pack frame images into a sprite atlas and return its frames and output metadata.

```ts
static packAtlas(maxWidth: number, output: string, paths: string[]): AtlasResult
static packAtlas(maxWidth: number, output: string, paths: string[], padding: number | null): AtlasResult
static packAtlas(options: AtlasOptions): AtlasResult
```

**Options — `AtlasOptions`**

A sprite-atlas packing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `maxWidth` | `number` | yes | The maximum atlas width in pixels. |
| `output` | `string` | yes | The atlas output path. |
| `paths` | `string[]` | yes | The frame image paths. |
| `padding` | `number | null` | no | The padding between frames in pixels (default `0`). |

### `renderShapes`

Render vector shapes into an image and return its dimensions and metadata.

```ts
static renderShapes(width: number, height: number, shapes: Shape[], output: string): ImageInfo
static renderShapes(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null): ImageInfo
static renderShapes(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null, supersample: number | null): ImageInfo
static renderShapes(options: RenderShapesOptions): ImageInfo
```

**Options — `RenderShapesOptions`**

A shape-rendering request: a canvas, a background and a shape list.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `width` | `number` | yes | The canvas width in pixels. |
| `height` | `number` | yes | The canvas height in pixels. |
| `shapes` | `Shape[]` | yes | The shapes to draw, in order. |
| `output` | `string` | yes | The output file path (its extension selects the format). |
| `background` | `RgbaColor | null` | no | The background colour (default transparent). |
| `supersample` | `number | null` | no | Render at `n`x and downsample for anti-aliasing (default `1`). |
