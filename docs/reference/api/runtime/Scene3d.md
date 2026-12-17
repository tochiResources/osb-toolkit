# Scene3d

The abstract runtime osbClient `Scene3d` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addTimeline`

Add a timeline context to a 3D scene and return the updated scene.

```ts
addTimeline(timeline: TimelineContext): Scene3d
addTimeline(options: Scene3dAddTimelineOptions): Scene3d
```

**Options — `Scene3dAddTimelineOptions`**

Wire request for `Scene3d.addTimeline` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `timeline` | `TimelineContext` | yes | The timeline to add. |

### `colorAt`

Sample the 3d scene's color at a time.

```ts
colorAt(time: number): Color4
colorAt(options: Scene3dStateOptions): Color4
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `configure`

Configure the 3d scene's state and return its information.

```ts
configure(): Scene3dInfo
configure(additive: boolean | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Scene3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Scene3dInfo
configure(options: Object3dConfigureOptions): Scene3dInfo
```

**Options — `Object3dConfigureOptions`**

Update a 3D object's initial state and flags.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `additive` | `boolean | null` | no | Whether the object starts additive. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `color` | `Color4 | null` | no | The initial tint color. |
| `commandSplitThreshold` | `number | null` | no | The command split threshold for `.osb` export. |
| `dimensions` | `Vector3 | null` | no | The object dimensions. |
| `dofDisabled` | `boolean | null` | no | Whether depth-of-field processing is disabled. |
| `dofLevel` | `number | null` | no | The active depth-of-field level. |
| `end` | `Keyframe3[]` | no | The line end keyframes. |
| `exclude` | `boolean | null` | no | Whether the object is excluded from output. |
| `faces` | `MeshFace[]` | no | The mesh faces. |
| `layer` | `OsbLayer | null` | no | The osu! layer assignment. |
| `lodDisabled` | `boolean | null` | no | Whether level-of-detail processing is disabled. |
| `lodLevel` | `number | null` | no | The active level-of-detail level. |
| `materials` | `unknown` | no | Material name to sprite path. |
| `name` | `string | null` | no | A label for debugging. |
| `opacity` | `number | null` | no | The initial opacity in `0..=1`. |
| `orientation` | `Vector4 | null` | no | The orientation quaternion. |
| `origin` | `number | null` | no | The sprite anchor origin id (`0..8`). |
| `pivot` | `Vector3 | null` | no | The local pivot. |
| `points` | `Keyframe3[][]` | no | The triangle point channels. |
| `position` | `Vector3 | null` | no | The initial position. |
| `rotation` | `Vector3 | null` | no | The initial rotation. |
| `rotationX` | `number | null` | no | The independent X rotation. |
| `rotationY` | `number | null` | no | The independent Y rotation. |
| `rotationZ` | `number | null` | no | The independent Z rotation. |
| `scale` | `Vector3 | null` | no | The initial scale. |
| `start` | `Keyframe3[]` | no | The line start keyframes. |
| `texturePath` | `string | null` | no | The texture path. |
| `thickness` | `Keyframe1[]` | no | The line thickness keyframes. |
| `vertices` | `Vector3[]` | no | The mesh vertices. |
| `zDepth` | `number | null` | no | The painter's-algorithm depth. |

### `createAnimation`

Create an animation object in the 3d scene.

```ts
createAnimation(texturePath: string): Animation3d
createAnimation(texturePath: string, additive: boolean | null): Animation3d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null): Animation3d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Animation3d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Animation3d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Animation3d
createAnimation(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: number | null): Animation3d
createAnimation(options: Sprite3dCreateOptions): Animation3d
```

**Options — `Sprite3dCreateOptions`**

Create a 3D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `frameDelay` | `number | null` | no | Optional animation frame delay in milliseconds. |
| `frames` | `number | null` | no | Optional animation frame count. |
| `loopType` | `OsbLoopType | null` | no | Optional animation loop mode. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `number | null` | no | The 3D anchor origin id (`0..8`). |

### `createCamera2d`

Create a 2D camera value for the 3d scene.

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

Create a 3D camera value for the 3d scene.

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

Create a line object in the 3d scene.

```ts
createLine(texturePath: string): Line3d
createLine(texturePath: string, bitmapSize: number[] | null): Line3d
createLine(texturePath: string, bitmapSize: number[] | null, name: string | null): Line3d
createLine(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Line3d
createLine(options: Line3dCreateOptions): Line3d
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

Create a mesh object in the 3d scene.

```ts
createMesh(): Mesh3d
createMesh(name: string | null): Mesh3d
createMesh(options: Mesh3dCreateOptions): Mesh3d
```

**Options — `Mesh3dCreateOptions`**

Create a 3D mesh node with optional name, texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |

### `createNode`

Create a group node in the 3d scene.

```ts
createNode(): Node3d
createNode(layer: OsbLayer | null): Node3d
createNode(layer: OsbLayer | null, name: string | null): Node3d
createNode(options: Node3dCreateOptions): Node3d
```

**Options — `Node3dCreateOptions`**

A `Node3d.create` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `createSprite`

Create a sprite object in the 3d scene.

```ts
createSprite(texturePath: string): Sprite3d
createSprite(texturePath: string, additive: boolean | null): Sprite3d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null): Sprite3d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null): Sprite3d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null): Sprite3d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null): Sprite3d
createSprite(texturePath: string, additive: boolean | null, frameDelay: number | null, frames: number | null, loopType: OsbLoopType | null, name: string | null, origin: number | null): Sprite3d
createSprite(options: Sprite3dCreateOptions): Sprite3d
```

**Options — `Sprite3dCreateOptions`**

Create a 3D sprite node value.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `frameDelay` | `number | null` | no | Optional animation frame delay in milliseconds. |
| `frames` | `number | null` | no | Optional animation frame count. |
| `loopType` | `OsbLoopType | null` | no | Optional animation loop mode. |
| `name` | `string | null` | no | An optional sprite node name for generator lookups. |
| `origin` | `number | null` | no | The 3D anchor origin id (`0..8`). |

### `createTriangle`

Create a triangle object in the 3d scene.

```ts
createTriangle(texturePath: string): Triangle3d
createTriangle(texturePath: string, bitmapSize: number[] | null): Triangle3d
createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null): Triangle3d
createTriangle(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Triangle3d
createTriangle(options: Triangle3dCreateOptions): Triangle3d
```

**Options — `Triangle3dCreateOptions`**

Create a 3D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | An optional triangle node name for generator lookups. |
| `origin` | `number | null` | no | The triangle anchor origin id (`0..8`). |

### `getAnimation`

Find an animation node in the 3d scene by index or name.

```ts
getAnimation(): Animation3d
getAnimation(index: number | null): Animation3d
getAnimation(index: number | null, name: string | null): Animation3d
getAnimation(options: RuntimeObjectLookupOptions): Animation3d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getCamera`

Find a camera attached to the 3d scene by index or name.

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

Find a 2D camera attached to the 3d scene by index or name.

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

Find a 3D camera attached to the 3d scene by index or name.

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

Find a line node in the 3d scene by index or name.

```ts
getLine(): Line3d
getLine(index: number | null): Line3d
getLine(index: number | null, name: string | null): Line3d
getLine(options: RuntimeObjectLookupOptions): Line3d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getMesh`

Find a mesh node in the 3d scene by index or name.

```ts
getMesh(): Mesh3d
getMesh(index: number | null): Mesh3d
getMesh(index: number | null, name: string | null): Mesh3d
getMesh(options: RuntimeObjectLookupOptions): Mesh3d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getNode`

Find a node in the 3d scene by index or name.

```ts
getNode(): Node3d
getNode(index: number | null): Node3d
getNode(index: number | null, name: string | null): Node3d
getNode(options: RuntimeObjectLookupOptions): Node3d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getSprite`

Find a sprite node in the 3d scene by index or name.

```ts
getSprite(): Sprite3d
getSprite(index: number | null): Sprite3d
getSprite(index: number | null, name: string | null): Sprite3d
getSprite(options: RuntimeObjectLookupOptions): Sprite3d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `getTriangle`

Find a triangle node in the 3d scene by index or name.

```ts
getTriangle(): Triangle3d
getTriangle(index: number | null): Triangle3d
getTriangle(index: number | null, name: string | null): Triangle3d
getTriangle(options: RuntimeObjectLookupOptions): Triangle3d
```

**Options — `RuntimeObjectLookupOptions`**

A generic object lookup request against a scene or the generator runtime.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number | null` | no | The object index to look up. |
| `name` | `string | null` | no | The object name to look up. |

### `info`

Return the 3d scene's identity, root, timeline and bake information.

```ts
info(): Scene3dInfo
```

### `opacityAt`

Sample the 3d scene's opacity at a time.

```ts
opacityAt(time: number): number
opacityAt(options: Scene3dStateOptions): number
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `positionAt`

Sample the 3d scene's position at a time.

```ts
positionAt(time: number): Vector3
positionAt(options: Scene3dStateOptions): Vector3
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotationAt`

Sample the 3d scene's rotation at a time.

```ts
rotationAt(time: number): number
rotationAt(options: Scene3dStateOptions): number
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scaleAt`

Sample the 3d scene's scale at a time.

```ts
scaleAt(time: number): Vector3
scaleAt(options: Scene3dStateOptions): Vector3
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `setInitialState`

Update the 3d scene's initial state and return its information.

```ts
setInitialState(): Scene3dInfo
setInitialState(additive: boolean | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Scene3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Scene3dInfo
setInitialState(options: Object3dConfigureOptions): Scene3dInfo
```

**Options — `Object3dConfigureOptions`**

Update a 3D object's initial state and flags.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `additive` | `boolean | null` | no | Whether the object starts additive. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `color` | `Color4 | null` | no | The initial tint color. |
| `commandSplitThreshold` | `number | null` | no | The command split threshold for `.osb` export. |
| `dimensions` | `Vector3 | null` | no | The object dimensions. |
| `dofDisabled` | `boolean | null` | no | Whether depth-of-field processing is disabled. |
| `dofLevel` | `number | null` | no | The active depth-of-field level. |
| `end` | `Keyframe3[]` | no | The line end keyframes. |
| `exclude` | `boolean | null` | no | Whether the object is excluded from output. |
| `faces` | `MeshFace[]` | no | The mesh faces. |
| `layer` | `OsbLayer | null` | no | The osu! layer assignment. |
| `lodDisabled` | `boolean | null` | no | Whether level-of-detail processing is disabled. |
| `lodLevel` | `number | null` | no | The active level-of-detail level. |
| `materials` | `unknown` | no | Material name to sprite path. |
| `name` | `string | null` | no | A label for debugging. |
| `opacity` | `number | null` | no | The initial opacity in `0..=1`. |
| `orientation` | `Vector4 | null` | no | The orientation quaternion. |
| `origin` | `number | null` | no | The sprite anchor origin id (`0..8`). |
| `pivot` | `Vector3 | null` | no | The local pivot. |
| `points` | `Keyframe3[][]` | no | The triangle point channels. |
| `position` | `Vector3 | null` | no | The initial position. |
| `rotation` | `Vector3 | null` | no | The initial rotation. |
| `rotationX` | `number | null` | no | The independent X rotation. |
| `rotationY` | `number | null` | no | The independent Y rotation. |
| `rotationZ` | `number | null` | no | The independent Z rotation. |
| `scale` | `Vector3 | null` | no | The initial scale. |
| `start` | `Keyframe3[]` | no | The line start keyframes. |
| `texturePath` | `string | null` | no | The texture path. |
| `thickness` | `Keyframe1[]` | no | The line thickness keyframes. |
| `vertices` | `Vector3[]` | no | The mesh vertices. |
| `zDepth` | `number | null` | no | The painter's-algorithm depth. |

### `stateAt`

Sample the 3d scene's state at a time.

```ts
stateAt(time: number): Scene3dState
stateAt(options: Scene3dStateOptions): Scene3dState
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldColorAt`

Sample the 3d scene's world color at a time.

```ts
worldColorAt(time: number): Color4
worldColorAt(options: Scene3dStateOptions): Color4
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldOpacityAt`

Sample the 3d scene's world opacity at a time.

```ts
worldOpacityAt(time: number): number
worldOpacityAt(options: Scene3dStateOptions): number
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldPositionAt`

Sample the 3d scene's world position at a time.

```ts
worldPositionAt(time: number): Vector3
worldPositionAt(options: Scene3dStateOptions): Vector3
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldRotationAt`

Sample the 3d scene's world rotation at a time.

```ts
worldRotationAt(time: number): number
worldRotationAt(options: Scene3dStateOptions): number
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldScaleAt`

Sample the 3d scene's world scale at a time.

```ts
worldScaleAt(time: number): Vector3
worldScaleAt(options: Scene3dStateOptions): Vector3
```

**Options — `Scene3dStateOptions`**

A 3D scene sampling request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
