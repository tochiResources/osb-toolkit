# Scene3d

The osbClient `Scene3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

The updated scene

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

A new 3D camera value

```ts
createCamera(): Camera3dInput
createCamera(kind: Camera3dKind | null): Camera3dInput
createCamera(options: Camera3dCreateOptions): Camera3dInput
```

**Options — `Camera3dCreateOptions`**

A `Camera3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `Camera3dKind | null` | no | The `kind` value. |

### `createLine`

A new 3D line node

```ts
createLine(texturePath: string): Node3dInput
createLine(texturePath: string, bitmapSize: number[] | null): Node3dInput
createLine(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
createLine(options: Line3dCreateOptions): Node3dInput
```

**Options — `Line3dCreateOptions`**

A `Line3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |

### `createMesh`

A new 3D mesh node

```ts
createMesh(): Node3dInput
createMesh(name: string | null): Node3dInput
createMesh(options: Mesh3dCreateOptions): Node3dInput
```

**Options — `Mesh3dCreateOptions`**

A `Mesh3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |

### `createNode`

A new 3D node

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
| `layer` | `OsbLayer | null` | no | The `layer` value. |
| `name` | `string | null` | no | A label for debugging. |

### `createSprite`

A new 3D sprite node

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

A new 3D triangle node

```ts
createTriangle(texturePath: string): Node3dInput
createTriangle(texturePath: string, bitmapSize: number[] | null): Node3dInput
createTriangle(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
createTriangle(options: Triangle3dCreateOptions): Node3dInput
```

**Options — `Triangle3dCreateOptions`**

A `Triangle3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The triangle anchor origin id (`0..8`). |

### `generate`

Baked command spans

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

The scene's keyframed span

```ts
timeRange(scene: Scene3dInput): Scene3dTimeRangeResult
timeRange(options: Scene3dTimeRangeOptions): Scene3dTimeRangeResult
```

**Options — `Scene3dTimeRangeOptions`**

A `Scene3d.timeRange` request: read a scene's keyframed span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene3dInput` | yes | The scene to inspect. |
