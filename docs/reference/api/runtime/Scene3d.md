# Scene3d

The clean `Scene3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

```ts
addChild(child: Node3dInput, scene: Scene3dInput): Scene3dInput
addChild(options: Scene3dAddChildOptions): Scene3dInput
```

**Options — `Scene3dAddChildOptions`**

A `Scene3d.addChild` request: append a node to a scene's root list.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node3dInput` | yes | The node to append. |
| `scene` | `Scene3dInput` | yes | The scene to update. |

### `createNode`

```ts
createNode(): Node3dInput
```

### `createSprite`

```ts
createSprite(texturePath: string): Node3dInput
createSprite(texturePath: string, additive: boolean | null): Node3dInput
createSprite(texturePath: string, additive: boolean | null, origin: number | null): Node3dInput
createSprite(options: Scene3dCreateSpriteOptions): Node3dInput
```

**Options — `Scene3dCreateSpriteOptions`**

A `Scene3d.createSprite` request: a sprite node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `origin` | `number | null` | no | The sprite anchor origin id (`0..8`). |

### `generate`

```ts
generate(input: Scene3dInput): BakedStoryboard
generate(options: Scene3dGenerateOptions): BakedStoryboard
```

**Options — `Scene3dGenerateOptions`**

A `Scene3d.generate` request: a plain 3D scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `Scene3dInput` | yes | The 3D scene. |

### `timeRange`

```ts
timeRange(scene: Scene3dInput): Scene3dTimeRangeResult
timeRange(options: Scene3dTimeRangeOptions): Scene3dTimeRangeResult
```

**Options — `Scene3dTimeRangeOptions`**

A `Scene3d.timeRange` request: read a scene's keyframed span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene3dInput` | yes | The scene to inspect. |
