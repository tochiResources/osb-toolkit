# Scene2d

The abstract stateless osbClient `Scene2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node, storyboard sprite or sprite group to a 2D scene and convert it into a 2D node.

```ts
static addChild(child: Node2dChild, scene: Scene2d): Scene2dModel
static addChild(options: Scene2dAddChildOptions): Scene2dModel
```

**Options — `Scene2dAddChildOptions`**

A `Scene2d.addChild` request: append a child node, sprite or group to a
scene's root.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2dChild` | yes | The child node, storyboard sprite or storyboard layer/group to append. |
| `scene` | `Scene2d` | yes | The scene to update. |

### `addChildren`

Append several child nodes, storyboard sprites and sprite groups to a 2D scene in one call.

```ts
static addChildren(children: Node2dChild[], scene: Scene2d): Scene2dModel
static addChildren(options: Scene2dAddChildrenOptions): Scene2dModel
```

**Options — `Scene2dAddChildrenOptions`**

A `Scene2d.addChildren` request: append several children to a scene's root.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `children` | `Node2dChild[]` | yes | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `scene` | `Scene2d` | yes | The scene to update. |

### `addTimeline`

Add a timeline context to a 2D scene and return the updated scene.

```ts
static addTimeline(scene: Scene2d, timeline: TimelineContext): Scene2dModel
static addTimeline(options: Scene2dAddTimelineOptions): Scene2dModel
```

**Options — `Scene2dAddTimelineOptions`**

Wire request for `Scene2d.addTimeline` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene2d` | yes | The scene to update. |
| `timeline` | `TimelineContext` | yes | The timeline to add. |

### `createLine`

Create a 2D line node value referencing a line texture.

```ts
static createLine(texturePath: string): Node2d
static createLine(texturePath: string, bitmapSize: number[] | null): Node2d
static createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Node2d
static createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Node2d
static createLine(options: Line2dCreateOptions): Node2d
```

**Options — `Line2dCreateOptions`**

Create a 2D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The line anchor origin. |
| `name` | `string | null` | no | An optional line node name for generator lookups. |

### `createMesh`

Create a 2D mesh node value with an optional texture, origin and bitmap size.

```ts
static createMesh(): Node2d
static createMesh(bitmapSize: number[] | null): Node2d
static createMesh(bitmapSize: number[] | null, name: string | null): Node2d
static createMesh(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Node2d
static createMesh(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Node2d
static createMesh(options: Mesh2dCreateOptions): Node2d
```

**Options — `Mesh2dCreateOptions`**

Create a 2D mesh node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | A label for debugging. |
| `origin` | `OsbOrigin | null` | no | The texture anchor origin. |
| `texturePath` | `string | null` | no | The default texture path. |

### `createNode`

Create a 2D group node for a scene with an optional layer and name.

```ts
static createNode(): Node2d
static createNode(layer: OsbLayer | null): Node2d
static createNode(layer: OsbLayer | null, name: string | null): Node2d
static createNode(options: Scene2dCreateNodeOptions): Node2d
```

**Options — `Scene2dCreateNodeOptions`**

A `Scene2d.createNode` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `createSprite`

Create a 2D sprite node value with a texture path, origin and optional name.

```ts
static createSprite(texturePath: string): Node2d
static createSprite(texturePath: string, additive: boolean | null): Node2d
static createSprite(texturePath: string, additive: boolean | null, name: string | null): Node2d
static createSprite(texturePath: string, additive: boolean | null, name: string | null, origin: OsbOrigin | null): Node2d
static createSprite(options: Sprite2dCreateOptions): Node2d
```

**Options — `Sprite2dCreateOptions`**

Create a 2D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `OsbOrigin | null` | no | The 2D anchor origin. |

### `createTriangle`

Create a 2D triangle node value referencing a triangle texture.

```ts
static createTriangle(texturePath: string): Node2d
static createTriangle(texturePath: string, bitmapSize: number[] | null): Node2d
static createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Node2d
static createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Node2d
static createTriangle(options: Triangle2dCreateOptions): Node2d
```

**Options — `Triangle2dCreateOptions`**

Create a 2D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The triangle anchor origin. |
| `name` | `string | null` | no | An optional triangle node name for generator lookups. |

### `generate`

Bake a 2D scene of animated nodes into a storyboard model.

```ts
static generate(input: Scene2d): Storyboard
static generate(options: Scene2dGenerateOptions): Storyboard
```

**Options — `Scene2dGenerateOptions`**

A `Scene2d.generate` request: a plain 2D scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `Scene2d` | yes | The 2D scene. |

### `timeRange`

Return the 2D scene's keyframed time span.

```ts
static timeRange(scene: Scene2d): Scene2dTimeRangeResult
static timeRange(options: Scene2dTimeRangeOptions): Scene2dTimeRangeResult
```

**Options — `Scene2dTimeRangeOptions`**

A `Scene2d.timeRange` request: read a scene's keyframed span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene2d` | yes | The scene to inspect. |
