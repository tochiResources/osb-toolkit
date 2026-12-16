# Scene3d

The abstract stateless osbClient `Scene3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `activeCamera`

Select a 3D scene's active camera: the active-command camera with the largest index.

```ts
static activeCamera(scene: Scene3d): ActiveItemResult
static activeCamera(scene: Scene3d, time: number | null): ActiveItemResult
static activeCamera(options: Scene3dActiveCameraOptions): ActiveItemResult
```

**Options — `Scene3dActiveCameraOptions`**

Wire request for `Scene3d.activeCamera` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene3d` | yes | The scene to inspect. |
| `time` | `number | null` | no | The query time in milliseconds (any time when omitted). |

### `addCamera`

Add a 3D camera node to a scene and return the updated scene.

```ts
static addCamera(camera: Camera3d, scene: Scene3d): Scene3dModel
static addCamera(options: Scene3dAddCameraOptions): Scene3dModel
```

**Options — `Scene3dAddCameraOptions`**

Wire request for `Scene3d.addCamera` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3d` | yes | The camera to add. |
| `scene` | `Scene3d` | yes | The scene to update. |

### `addChild`

Append a child node to a 3D scene and return the updated scene.

```ts
static addChild(child: Node3d, scene: Scene3d): Scene3dModel
static addChild(options: Scene3dAddChildOptions): Scene3dModel
```

**Options — `Scene3dAddChildOptions`**

A `Scene3d.addChild` request: append a node to a scene's root list.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node3d` | yes | The node to append. |
| `scene` | `Scene3d` | yes | The scene to update. |

### `addTimeline`

Add a timeline context to a 3D scene and return the updated scene.

```ts
static addTimeline(scene: Scene3d, timeline: TimelineContext): Scene3dModel
static addTimeline(options: Scene3dAddTimelineOptions): Scene3dModel
```

**Options — `Scene3dAddTimelineOptions`**

Wire request for `Scene3d.addTimeline` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene3d` | yes | The scene to update. |
| `timeline` | `TimelineContext` | yes | The timeline to add. |

### `createCamera`

Create an empty 3D camera value of the requested kind.

```ts
static createCamera(): Camera3d
static createCamera(kind: Camera3dKind | null): Camera3d
static createCamera(options: Camera3dCreateOptions): Camera3d
```

**Options — `Camera3dCreateOptions`**

Create an empty 3D camera value of the requested kind.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `Camera3dKind | null` | no | The camera projection (default perspective). |

### `createLine`

Create a 3D line node for a scene with optional thickness and bitmap size.

```ts
static createLine(texturePath: string): Node3d
static createLine(texturePath: string, bitmapSize: number[] | null): Node3d
static createLine(texturePath: string, bitmapSize: number[] | null, name: string | null): Node3d
static createLine(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Node3d
static createLine(options: Line3dCreateOptions): Node3d
```

**Options — `Line3dCreateOptions`**

Create a 3D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | An optional line node name for generator lookups. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |

### `createMesh`

Create a 3D mesh node for a scene with optional texture and bitmap size.

```ts
static createMesh(): Node3d
static createMesh(name: string | null): Node3d
static createMesh(options: Mesh3dCreateOptions): Node3d
```

**Options — `Mesh3dCreateOptions`**

Create a 3D mesh node with optional name, texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |

### `createNode`

Create an empty 3D group node for a scene with optional layer and name.

```ts
static createNode(): Node3d
static createNode(layer: OsbLayer | null): Node3d
static createNode(layer: OsbLayer | null, name: string | null): Node3d
static createNode(options: Node3dCreateOptions): Node3d
```

**Options — `Node3dCreateOptions`**

A `Node3d.create` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `createSprite`

Create a 3D sprite node value with a texture path, origin and optional name.

```ts
static createSprite(texturePath: string): Node3d
static createSprite(texturePath: string, additive: boolean | null): Node3d
static createSprite(texturePath: string, additive: boolean | null, name: string | null): Node3d
static createSprite(texturePath: string, additive: boolean | null, name: string | null, origin: number | null): Node3d
static createSprite(options: Sprite3dCreateOptions): Node3d
```

**Options — `Sprite3dCreateOptions`**

Create a 3D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `number | null` | no | The 3D anchor origin id (`0..8`). |

### `createTriangle`

Create a 3D triangle node for a scene with a texture path and optional origin.

```ts
static createTriangle(texturePath: string): Node3d
static createTriangle(texturePath: string, bitmapSize: number[] | null): Node3d
static createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null): Node3d
static createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Node3d
static createTriangle(options: Triangle3dCreateOptions): Node3d
```

**Options — `Triangle3dCreateOptions`**

Create a 3D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | An optional triangle node name for generator lookups. |
| `origin` | `number | null` | no | The triangle anchor origin id (`0..8`). |

### `generate`

Bake a 3D scene into a storyboard model with resolved command spans.

```ts
static generate(input: Scene3d): BakedStoryboard
static generate(options: Scene3dGenerateOptions): BakedStoryboard
```

**Options — `Scene3dGenerateOptions`**

A `Scene3d.generate` request: a plain 3D scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `Scene3d` | yes | The 3D scene. |

### `timeRange`

Return the 3D scene's keyframed time span.

```ts
static timeRange(scene: Scene3d): Scene3dTimeRangeResult
static timeRange(options: Scene3dTimeRangeOptions): Scene3dTimeRangeResult
```

**Options — `Scene3dTimeRangeOptions`**

A `Scene3d.timeRange` request: read a scene's keyframed span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene3d` | yes | The scene to inspect. |
