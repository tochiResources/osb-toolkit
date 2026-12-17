# Animation3d

The abstract runtime osbClient `Animation3d` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `animationFrameAt`

Return the 3d animation's active frame index at a time.

```ts
animationFrameAt(time: number): IntResult
animationFrameAt(options: Object3dTimeOptions): IntResult
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `animationFrameTexturePathAt`

Return the 3d animation's active frame texture path at a time.

```ts
animationFrameTexturePathAt(time: number): OptionalStringResult
animationFrameTexturePathAt(options: Object3dTimeOptions): OptionalStringResult
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `configure`

Configure the 3d animation sprite's state and return its information.

```ts
configure(): Animation3dInfo
configure(additive: boolean | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, texturePath: string | null): Animation3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, texturePath: string | null, zDepth: number | null): Animation3dInfo
configure(options: Animation3dConfigureOptions): Animation3dInfo
```

**Options — `Animation3dConfigureOptions`**

Update a 3D animation sprite's state, flags and texture.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `additive` | `boolean | null` | no | Whether the sprite starts additive. |
| `color` | `Color4 | null` | no | The initial tint color. |
| `commandSplitThreshold` | `number | null` | no | The command split threshold for `.osb` export. |
| `dimensions` | `Vector3 | null` | no | The object dimensions. |
| `dofDisabled` | `boolean | null` | no | Whether depth-of-field processing is disabled. |
| `dofLevel` | `number | null` | no | The active depth-of-field level. |
| `exclude` | `boolean | null` | no | Whether the object is excluded from output. |
| `layer` | `OsbLayer | null` | no | The osu! layer assignment. |
| `lodDisabled` | `boolean | null` | no | Whether level-of-detail processing is disabled. |
| `lodLevel` | `number | null` | no | The active level-of-detail level. |
| `name` | `string | null` | no | A label for debugging. |
| `opacity` | `number | null` | no | The initial opacity in `0..=1`. |
| `orientation` | `Vector4 | null` | no | The orientation quaternion. |
| `origin` | `number | null` | no | The sprite anchor origin id (`0..8`). |
| `pivot` | `Vector3 | null` | no | The local pivot. |
| `position` | `Vector3 | null` | no | The initial position. |
| `rotation` | `Vector3 | null` | no | The initial rotation. |
| `rotationX` | `number | null` | no | The independent X rotation. |
| `rotationY` | `number | null` | no | The independent Y rotation. |
| `rotationZ` | `number | null` | no | The independent Z rotation. |
| `scale` | `Vector3 | null` | no | The initial scale. |
| `sorter` | `SorterType | null` | no | The child ordering strategy. |
| `sortIndex` | `number | null` | no | The sort key used by index sorters. |
| `texturePath` | `string | null` | no | The texture path. |
| `zDepth` | `number | null` | no | The painter's-algorithm depth. |

### `endTime`

Return the effective end time of the 3d animation sprite.

```ts
endTime(): number
```

### `frameAt`

Return the 3d animation frame active at a time.

```ts
frameAt(time: number): IntResult
frameAt(options: Object3dTimeOptions): IntResult
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `info`

Return the 3d animation sprite's identity, animation and frame information.

```ts
info(): Animation3dInfo
```

### `loopDuration`

Return one 3d animation loop duration in milliseconds.

```ts
loopDuration(): number
```

### `stateAt`

Sample the 3d animation sprite's state at a time.

```ts
stateAt(time: number): Animation3dState
stateAt(options: Object3dStateOptions): Animation3dState
```

**Options — `Object3dStateOptions`**

A request to sample a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `texturePathAt`

Return the 3d animation frame texture path active at a time.

```ts
texturePathAt(time: number): string
texturePathAt(options: Object3dTimeOptions): string
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
