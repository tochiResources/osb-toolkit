# Scene2d

The osbClient `Scene2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node to a 2D scene and return the updated scene.

```ts
addChild(child: Node2dInput, scene: Scene2dInput): Scene2dInput
addChild(options: Scene2dAddChildOptions): Scene2dInput
```

**Options — `Scene2dAddChildOptions`**

A `Scene2d.addChild` request: append a node to a scene's root.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2dInput` | yes | The node to append. |
| `scene` | `Scene2dInput` | yes | The scene to update. |

### `createCamera`

Create an empty 2D camera value for a 2D scene.

```ts
createCamera(): Camera2dInput
```

### `createNode`

Create a 2D group node for a scene with an optional layer and name.

```ts
createNode(): Node2dInput
createNode(layer: OsbLayer | null): Node2dInput
createNode(layer: OsbLayer | null, name: string | null): Node2dInput
createNode(options: Scene2dCreateNodeOptions): Node2dInput
```

**Options — `Scene2dCreateNodeOptions`**

A `Scene2d.createNode` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `OsbLayer | null` | no | The osu! layer this node writes to. |
| `name` | `string | null` | no | A label for debugging. |

### `createSprite`

Create a 2D sprite node for a scene with a texture path, origin and optional position.

```ts
createSprite(origin: OsbOrigin, texturePath: string): Node2dInput
createSprite(origin: OsbOrigin, texturePath: string, additive: boolean | null): Node2dInput
createSprite(options: Scene2dCreateSpriteOptions): Node2dInput
```

**Options — `Scene2dCreateSpriteOptions`**

A `Scene2d.createSprite` request: a sprite leaf.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `origin` | `OsbOrigin` | yes | The sprite anchor origin. |
| `texturePath` | `string` | yes | The texture path (relative to the mapset). |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |

### `generate`

Bake a 2D scene of animated nodes into a storyboard model.

```ts
generate(input: Scene2dInput): Storyboard
generate(options: Scene2dGenerateOptions): Storyboard
```

**Options — `Scene2dGenerateOptions`**

A `Scene2d.generate` request: a plain 2D scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `Scene2dInput` | yes | The 2D scene. |

### `timeRange`

Return the 2D scene's keyframed time span.

```ts
timeRange(scene: Scene2dInput): Scene2dTimeRangeResult
timeRange(options: Scene2dTimeRangeOptions): Scene2dTimeRangeResult
```

**Options — `Scene2dTimeRangeOptions`**

A `Scene2d.timeRange` request: read a scene's keyframed span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene2dInput` | yes | The scene to inspect. |
