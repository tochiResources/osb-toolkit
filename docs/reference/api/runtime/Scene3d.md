# Scene3d

The osbClient `Scene3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node to a 3D scene and return the updated scene.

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

### `createCamera`

Create an empty 3D camera value of the requested kind.

```ts
createCamera(): Camera3dInput
createCamera(kind: Camera3dKind | null): Camera3dInput
createCamera(options: Camera3dCreateOptions): Camera3dInput
```

**Options — `Camera3dCreateOptions`**

Create an empty 3D camera value of the requested kind.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `Camera3dKind | null` | no | The camera projection (default perspective). |

### `createLine`

Create a 3D line node for a scene with optional thickness and bitmap size.

```ts
createLine(texturePath: string): Node3dInput
createLine(texturePath: string, bitmapSize: number[] | null): Node3dInput
createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
createLine(options: Line3dCreateOptions): Node3dInput
```

**Options — `Line3dCreateOptions`**

Create a 3D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |

### `createMesh`

Create a 3D mesh node for a scene with optional texture and bitmap size.

```ts
createMesh(): Node3dInput
createMesh(name: string | null): Node3dInput
createMesh(options: Mesh3dCreateOptions): Node3dInput
```

**Options — `Mesh3dCreateOptions`**

Create a 3D mesh node with optional name, texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |

### `createNode`

Create an empty 3D group node for a scene with optional layer and name.

```ts
createNode(): Node3dInput
createNode(layer: OsbLayer | null): Node3dInput
createNode(layer: OsbLayer | null, name: string | null): Node3dInput
createNode(options: Node3dCreateOptions): Node3dInput
```

**Options — `Node3dCreateOptions`**

A `Node3d.create` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `OsbLayer | null` | no | The osu! layer this node writes to. |
| `name` | `string | null` | no | A label for debugging. |

### `createSprite`

Create a 3D sprite node for a scene with a texture path and optional origin.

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

### `createTriangle`

Create a 3D triangle node for a scene with a texture path and optional origin.

```ts
createTriangle(texturePath: string): Node3dInput
createTriangle(texturePath: string, bitmapSize: number[] | null): Node3dInput
createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
createTriangle(options: Triangle3dCreateOptions): Node3dInput
```

**Options — `Triangle3dCreateOptions`**

Create a 3D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The triangle anchor origin id (`0..8`). |

### `generate`

Bake a 3D scene into a storyboard model with resolved command spans.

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

Return the 3D scene's keyframed time span.

```ts
timeRange(scene: Scene3dInput): Scene3dTimeRangeResult
timeRange(options: Scene3dTimeRangeOptions): Scene3dTimeRangeResult
```

**Options — `Scene3dTimeRangeOptions`**

A `Scene3d.timeRange` request: read a scene's keyframed span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene3dInput` | yes | The scene to inspect. |
