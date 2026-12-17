# Line3d

The abstract runtime osbClient `Line3d` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `additiveAt`

Return whether the 3d line is additive at a time.

```ts
additiveAt(time: number): boolean
additiveAt(options: Object3dTimeOptions): boolean
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `anchorAt`

Sample the 3d line's local anchor at a time.

```ts
anchorAt(time: number): Vector3
anchorAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `colorAt`

Sample the 3d line's color at a time.

```ts
colorAt(time: number): Color4
colorAt(options: Object3dTimeOptions): Color4
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `configure`

Configure the 3d line's state and geometry and return its information.

```ts
configure(): Line3dInfo
configure(additive: boolean | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[]): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[]): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, start: Keyframe3[]): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, start: Keyframe3[], startThickness: Keyframe1[]): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, start: Keyframe3[], startThickness: Keyframe1[], texturePath: string | null): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, start: Keyframe3[], startThickness: Keyframe1[], texturePath: string | null, thickness: Keyframe1[]): Line3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, end: Keyframe3[], endThickness: Keyframe1[], exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, orientedCaps: boolean | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, start: Keyframe3[], startThickness: Keyframe1[], texturePath: string | null, thickness: Keyframe1[], zDepth: number | null): Line3dInfo
configure(options: Line3dConfigureOptions): Line3dInfo
```

**Options — `Line3dConfigureOptions`**

Update a 3D line's state, flags and geometry.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `additive` | `boolean | null` | no | Whether the sprite starts additive. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `capOverlap` | `number | null` | no | The extended-line cap overlap. |
| `capSprite` | `string | null` | no | The optional extended-line cap sprite. |
| `color` | `Color4 | null` | no | The initial tint color. |
| `commandSplitThreshold` | `number | null` | no | The command split threshold for `.osb` export. |
| `dimensions` | `Vector3 | null` | no | The object dimensions. |
| `dofDisabled` | `boolean | null` | no | Whether depth-of-field processing is disabled. |
| `dofLevel` | `number | null` | no | The active depth-of-field level. |
| `edgeOverlap` | `number | null` | no | The extended-line edge overlap. |
| `edgeSprite` | `string | null` | no | The optional extended-line edge sprite. |
| `enableEndCap` | `boolean | null` | no | Whether the extended-line end cap is enabled. |
| `enableStartCap` | `boolean | null` | no | Whether the extended-line start cap is enabled. |
| `end` | `Keyframe3[]` | no | The line end keyframes. |
| `endThickness` | `Keyframe1[]` | no | Extended-line end thickness keyframes. |
| `exclude` | `boolean | null` | no | Whether the object is excluded from output. |
| `layer` | `OsbLayer | null` | no | The osu! layer assignment. |
| `lodDisabled` | `boolean | null` | no | Whether level-of-detail processing is disabled. |
| `lodLevel` | `number | null` | no | The active level-of-detail level. |
| `name` | `string | null` | no | A label for debugging. |
| `opacity` | `number | null` | no | The initial opacity in `0..=1`. |
| `orientation` | `Vector4 | null` | no | The orientation quaternion. |
| `orientedCaps` | `boolean | null` | no | Whether extended-line caps rotate with the line direction. |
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
| `start` | `Keyframe3[]` | no | The line start keyframes. |
| `startThickness` | `Keyframe1[]` | no | Extended-line start thickness keyframes. |
| `texturePath` | `string | null` | no | The texture path. |
| `thickness` | `Keyframe1[]` | no | The line thickness keyframes. |
| `zDepth` | `number | null` | no | The painter's-algorithm depth. |

### `dofAt`

Return the 3d line's depth-of-field fallback information at a time.

```ts
dofAt(time: number): DOFSpriteInfo
dofAt(options: Object3dTimeOptions): DOFSpriteInfo
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `endAt`

Sample the 3d line's end point at a time.

```ts
endAt(time: number): Vector3
endAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `info`

Return the 3d line's identity, sprite, endpoint and thickness information.

```ts
info(): Line3dInfo
```

### `lodAt`

Return the 3d line's level-of-detail fallback information at a time.

```ts
lodAt(time: number): LODSpriteInfo
lodAt(options: Object3dTimeOptions): LODSpriteInfo
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `opacityAt`

Sample the 3d line's opacity at a time.

```ts
opacityAt(time: number): number
opacityAt(options: Object3dTimeOptions): number
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `positionAt`

Sample the 3d line's local position at a time.

```ts
positionAt(time: number): Vector3
positionAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotationAt`

Sample the 3d line's local rotation at a time.

```ts
rotationAt(time: number): Vector3
rotationAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scaleAt`

Sample the 3d line's local scale at a time.

```ts
scaleAt(time: number): Vector3
scaleAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `startAt`

Sample the 3d line's start point at a time.

```ts
startAt(time: number): Vector3
startAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `stateAt`

Sample the 3d line's full sprite and line state at a time.

```ts
stateAt(time: number): Line3dState
stateAt(options: Object3dStateOptions): Line3dState
```

**Options — `Object3dStateOptions`**

A request to sample a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `texturePathAt`

Return the 3d line's active texture path at a time.

```ts
texturePathAt(time: number): string
texturePathAt(options: Object3dTimeOptions): string
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `thicknessAt`

Sample the 3d line's thickness at a time.

```ts
thicknessAt(time: number): number
thicknessAt(options: Object3dTimeOptions): number
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
