# Scene2d

The abstract runtime osbClient `Scene2d` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addTimeline`

Add a timeline context to a 2D scene and return the updated scene.

```ts
addTimeline(timeline: TimelineContext): Scene2d
addTimeline(options: Scene2dAddTimelineOptions): Scene2d
```

**Options — `Scene2dAddTimelineOptions`**

Wire request for `Scene2d.addTimeline` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineContext` | yes | The timeline to add. |

### `colorAt`

Sample the 2d scene's color at a time.

```ts
colorAt(time: number): Color4
colorAt(options: Scene2dStateOptions): Color4
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `configure`

Configure the 2d scene's state and return its information.

```ts
configure(): Scene2dInfo
configure(additive: boolean | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Scene2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Scene2dInfo
configure(options: Object2dConfigureOptions): Scene2dInfo
```

**Options — `Object2dConfigureOptions`**

Update a 2D object's initial state and flags.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `additive` | `boolean | null` | no | Whether the sprite starts additive. |
| `anchor` | `Vector2 | null` | no | The initial anchor offset. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `color` | `Color4 | null` | no | The initial tint color. |
| `commandSplitThreshold` | `number | null` | no | The command split threshold for `.osb` export. |
| `dofDisabled` | `boolean | null` | no | Whether depth-of-field processing is disabled. |
| `dofLevel` | `number | null` | no | The active depth-of-field level. |
| `end` | `Channel2d | null` | no | The line end channel. |
| `exclude` | `boolean | null` | no | Whether the object is excluded from output. |
| `faces` | `MeshFace[]` | no | The mesh faces. |
| `flipH` | `boolean | null` | no | Whether the object starts horizontally flipped. |
| `flipV` | `boolean | null` | no | Whether the object starts vertically flipped. |
| `layer` | `OsbLayer | null` | no | The osu! layer assignment. |
| `lodDisabled` | `boolean | null` | no | Whether level-of-detail processing is disabled. |
| `lodLevel` | `number | null` | no | The active level-of-detail level. |
| `materials` | `unknown` | no | Material name to sprite path. |
| `name` | `string | null` | no | A label for debugging. |
| `opacity` | `number | null` | no | The initial opacity in `0..=1`. |
| `origin` | `OsbOrigin | null` | no | The sprite anchor origin. |
| `points` | `Channel2d[]` | no | The triangle point channels. |
| `position` | `Vector2 | null` | no | The initial position. |
| `rotation` | `number | null` | no | The initial rotation in radians. |
| `scale` | `Vector2 | null` | no | The initial scale. |
| `start` | `Channel2d | null` | no | The line start channel. |
| `texturePath` | `string | null` | no | The texture path. |
| `thickness` | `Channel2d | null` | no | The line thickness channel. |
| `vertices` | `Vector2[]` | no | The mesh vertices. |

### `createAnimation`

Create an animation object in the 2d scene.

```ts
createAnimation(texturePath: string): Animation2d
createAnimation(texturePath: string, additive: boolean | null): Animation2d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null): Animation2d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Animation2d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Animation2d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Animation2d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: OsbOrigin | null): Animation2d
createAnimation(options: Sprite2dCreateOptions): Animation2d
```

**Options — `Sprite2dCreateOptions`**

Create a 2D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `frameDelay` | `number | null` | no | Optional animation frame delay in milliseconds. |
| `frames` | `number | null` | no | Optional animation frame count. |
| `loopType` | `OsbLoopType | null` | no | Optional animation loop mode. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `OsbOrigin | null` | no | The 2D anchor origin. |

### `createCamera2d`

Create a 2D camera value for the 2d scene.

```ts
createCamera2d(): Camera2d
createCamera2d(index: number | null): Camera2d
createCamera2d(index: number | null, name: string | null): Camera2d
createCamera2d(options: SceneCameraCreateOptions): Camera2d
```

**Options — `SceneCameraCreateOptions`**

A 2D scene camera factory request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | An optional camera selection index. |
| `name` | `string | null` | no | An optional camera name. |

### `createCamera3d`

Create a 3D camera value for the 2d scene.

```ts
createCamera3d(): Camera3d
createCamera3d(index: number | null): Camera3d
createCamera3d(index: number | null, kind: Camera3dKind | null): Camera3d
createCamera3d(index: number | null, kind: Camera3dKind | null, name: string | null): Camera3d
createCamera3d(options: SceneCamera3dCreateOptions): Camera3d
```

**Options — `SceneCamera3dCreateOptions`**

A 3D scene camera factory request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | An optional camera selection index. |
| `kind` | `Camera3dKind | null` | no | The 3D projection kind. |
| `name` | `string | null` | no | An optional camera name. |

### `createLine`

Create a line object in the 2d scene.

```ts
createLine(texturePath: string): Line2d
createLine(texturePath: string, bitmapSize: number[] | null): Line2d
createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Line2d
createLine(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Line2d
createLine(options: Line2dCreateOptions): Line2d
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

Create a mesh object in the 2d scene.

```ts
createMesh(): Mesh2d
createMesh(bitmapSize: number[] | null): Mesh2d
createMesh(bitmapSize: number[] | null, name: string | null): Mesh2d
createMesh(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Mesh2d
createMesh(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Mesh2d
createMesh(options: Mesh2dCreateOptions): Mesh2d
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

Create a group node in the 2d scene.

```ts
createNode(): Node2d
createNode(layer: OsbLayer | null): Node2d
createNode(layer: OsbLayer | null, name: string | null): Node2d
createNode(options: Node2dCreateOptions): Node2d
```

**Options — `Node2dCreateOptions`**

Create an empty 2D group node with an optional name and layer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `createSprite`

Create a sprite object in the 2d scene.

```ts
createSprite(texturePath: string): Sprite2d
createSprite(texturePath: string, additive: boolean | null): Sprite2d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null): Sprite2d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Sprite2d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Sprite2d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Sprite2d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: OsbOrigin | null): Sprite2d
createSprite(options: Sprite2dCreateOptions): Sprite2d
```

**Options — `Sprite2dCreateOptions`**

Create a 2D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `frameDelay` | `number | null` | no | Optional animation frame delay in milliseconds. |
| `frames` | `number | null` | no | Optional animation frame count. |
| `loopType` | `OsbLoopType | null` | no | Optional animation loop mode. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `OsbOrigin | null` | no | The 2D anchor origin. |

### `createTriangle`

Create a triangle object in the 2d scene.

```ts
createTriangle(texturePath: string): Triangle2d
createTriangle(texturePath: string, bitmapSize: number[] | null): Triangle2d
createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Triangle2d
createTriangle(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Triangle2d
createTriangle(options: Triangle2dCreateOptions): Triangle2d
```

**Options — `Triangle2dCreateOptions`**

Create a 2D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The triangle anchor origin. |
| `name` | `string | null` | no | An optional triangle node name for generator lookups. |

### `getAnimation`

Find an animation node in the 2d scene by index or name.

```ts
getAnimation(): Animation2d
getAnimation(index: number | null): Animation2d
getAnimation(index: number | null, name: string | null): Animation2d
getAnimation(options: RuntimeObjectLookupOptions): Animation2d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getCamera`

Find a camera attached to the 2d scene by index or name.

```ts
getCamera(): Camera2d | Camera3d
getCamera(index: number | null): Camera2d | Camera3d
getCamera(index: number | null, name: string | null): Camera2d | Camera3d
getCamera(options: SceneCameraLookupOptions): Camera2d | Camera3d
```

**Options — `SceneCameraLookupOptions`**

A scene camera lookup request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The camera index to look up. |
| `name` | `string | null` | no | The camera name to look up. |

### `getCamera2d`

Find a 2D camera attached to the 2d scene by index or name.

```ts
getCamera2d(): Camera2d
getCamera2d(index: number | null): Camera2d
getCamera2d(index: number | null, name: string | null): Camera2d
getCamera2d(options: SceneCameraLookupOptions): Camera2d
```

**Options — `SceneCameraLookupOptions`**

A scene camera lookup request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The camera index to look up. |
| `name` | `string | null` | no | The camera name to look up. |

### `getCamera3d`

Find a 3D camera attached to the 2d scene by index or name.

```ts
getCamera3d(): Camera3d
getCamera3d(index: number | null): Camera3d
getCamera3d(index: number | null, name: string | null): Camera3d
getCamera3d(options: SceneCameraLookupOptions): Camera3d
```

**Options — `SceneCameraLookupOptions`**

A scene camera lookup request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The camera index to look up. |
| `name` | `string | null` | no | The camera name to look up. |

### `getLine`

Find a line node in the 2d scene by index or name.

```ts
getLine(): Line2d
getLine(index: number | null): Line2d
getLine(index: number | null, name: string | null): Line2d
getLine(options: RuntimeObjectLookupOptions): Line2d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getMesh`

Find a mesh node in the 2d scene by index or name.

```ts
getMesh(): Mesh2d
getMesh(index: number | null): Mesh2d
getMesh(index: number | null, name: string | null): Mesh2d
getMesh(options: RuntimeObjectLookupOptions): Mesh2d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getNode`

Find a node in the 2d scene by index or name.

```ts
getNode(): Node2d
getNode(index: number | null): Node2d
getNode(index: number | null, name: string | null): Node2d
getNode(options: RuntimeObjectLookupOptions): Node2d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getSprite`

Find a sprite node in the 2d scene by index or name.

```ts
getSprite(): Sprite2d
getSprite(index: number | null): Sprite2d
getSprite(index: number | null, name: string | null): Sprite2d
getSprite(options: RuntimeObjectLookupOptions): Sprite2d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getTriangle`

Find a triangle node in the 2d scene by index or name.

```ts
getTriangle(): Triangle2d
getTriangle(index: number | null): Triangle2d
getTriangle(index: number | null, name: string | null): Triangle2d
getTriangle(options: RuntimeObjectLookupOptions): Triangle2d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `info`

Return the 2d scene's identity, root, timeline and bake information.

```ts
info(): Scene2dInfo
```

### `opacityAt`

Sample the 2d scene's opacity at a time.

```ts
opacityAt(time: number): number
opacityAt(options: Scene2dStateOptions): number
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `positionAt`

Sample the 2d scene's position at a time.

```ts
positionAt(time: number): Vector2
positionAt(options: Scene2dStateOptions): Vector2
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotationAt`

Sample the 2d scene's rotation at a time.

```ts
rotationAt(time: number): number
rotationAt(options: Scene2dStateOptions): number
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scaleAt`

Sample the 2d scene's scale at a time.

```ts
scaleAt(time: number): Vector2
scaleAt(options: Scene2dStateOptions): Vector2
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `setInitialState`

Update the 2d scene's initial state and return its information.

```ts
setInitialState(): Scene2dInfo
setInitialState(additive: boolean | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Scene2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Scene2dInfo
setInitialState(options: Object2dConfigureOptions): Scene2dInfo
```

**Options — `Object2dConfigureOptions`**

Update a 2D object's initial state and flags.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `additive` | `boolean | null` | no | Whether the sprite starts additive. |
| `anchor` | `Vector2 | null` | no | The initial anchor offset. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `color` | `Color4 | null` | no | The initial tint color. |
| `commandSplitThreshold` | `number | null` | no | The command split threshold for `.osb` export. |
| `dofDisabled` | `boolean | null` | no | Whether depth-of-field processing is disabled. |
| `dofLevel` | `number | null` | no | The active depth-of-field level. |
| `end` | `Channel2d | null` | no | The line end channel. |
| `exclude` | `boolean | null` | no | Whether the object is excluded from output. |
| `faces` | `MeshFace[]` | no | The mesh faces. |
| `flipH` | `boolean | null` | no | Whether the object starts horizontally flipped. |
| `flipV` | `boolean | null` | no | Whether the object starts vertically flipped. |
| `layer` | `OsbLayer | null` | no | The osu! layer assignment. |
| `lodDisabled` | `boolean | null` | no | Whether level-of-detail processing is disabled. |
| `lodLevel` | `number | null` | no | The active level-of-detail level. |
| `materials` | `unknown` | no | Material name to sprite path. |
| `name` | `string | null` | no | A label for debugging. |
| `opacity` | `number | null` | no | The initial opacity in `0..=1`. |
| `origin` | `OsbOrigin | null` | no | The sprite anchor origin. |
| `points` | `Channel2d[]` | no | The triangle point channels. |
| `position` | `Vector2 | null` | no | The initial position. |
| `rotation` | `number | null` | no | The initial rotation in radians. |
| `scale` | `Vector2 | null` | no | The initial scale. |
| `start` | `Channel2d | null` | no | The line start channel. |
| `texturePath` | `string | null` | no | The texture path. |
| `thickness` | `Channel2d | null` | no | The line thickness channel. |
| `vertices` | `Vector2[]` | no | The mesh vertices. |

### `stateAt`

Sample the 2d scene's state at a time.

```ts
stateAt(time: number): Scene2dState
stateAt(options: Scene2dStateOptions): Scene2dState
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldColorAt`

Sample the 2d scene's world color at a time.

```ts
worldColorAt(time: number): Color4
worldColorAt(options: Scene2dStateOptions): Color4
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldOpacityAt`

Sample the 2d scene's world opacity at a time.

```ts
worldOpacityAt(time: number): number
worldOpacityAt(options: Scene2dStateOptions): number
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldPositionAt`

Sample the 2d scene's world position at a time.

```ts
worldPositionAt(time: number): Vector2
worldPositionAt(options: Scene2dStateOptions): Vector2
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldRotationAt`

Sample the 2d scene's world rotation at a time.

```ts
worldRotationAt(time: number): number
worldRotationAt(options: Scene2dStateOptions): number
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldScaleAt`

Sample the 2d scene's world scale at a time.

```ts
worldScaleAt(time: number): Vector2
worldScaleAt(options: Scene2dStateOptions): Vector2
```

**Options — `Scene2dStateOptions`**

A 2D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
