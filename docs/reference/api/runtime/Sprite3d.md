# Sprite3d

The abstract runtime osbClient `Sprite3d` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `additive`

Apply an additive-blend command to the 3d sprite.

```ts
additive(): void
additive(easing: EasingValue): void
additive(easing: EasingValue, startTime: number): void
additive(easing: EasingValue, startTime: number, endTime: number): void
additive(easing: EasingValue, startTime: number, endTime: number, additive: boolean | null): void
additive(options: Object3dAdditiveOptions): void
```

**Options — `Object3dAdditiveOptions`**

An additive-blend mutation request for a 3D sprite.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `additive` | `boolean | null` | no | Whether additive blending is enabled. |

### `additiveAt`

Return whether the 3d sprite is additive at a time.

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

Sample the 3d sprite's local anchor at a time.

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

Sample the 3d sprite's color at a time.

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

Configure the 3d sprite's state and flags and return its information.

```ts
configure(): Sprite3dInfo
configure(additive: boolean | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, texturePath: string | null): Sprite3dInfo
configure(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, texturePath: string | null, zDepth: number | null): Sprite3dInfo
configure(options: Sprite3dConfigureOptions): Sprite3dInfo
```

**Options — `Sprite3dConfigureOptions`**

Update a 3D sprite's state, flags and texture.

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

### `dofAt`

Return the 3d sprite's depth-of-field fallback information at a time.

```ts
dofAt(time: number): DOFSpriteInfo
dofAt(options: Object3dTimeOptions): DOFSpriteInfo
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `info`

Return the 3d sprite's identity, transform, texture and fallback information.

```ts
info(): Sprite3dInfo
```

### `lodAt`

Return the 3d sprite's level-of-detail fallback information at a time.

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

Sample the 3d sprite's opacity at a time.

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

Sample the 3d sprite's local position at a time.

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

Sample the 3d sprite's local rotation at a time.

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

Sample the 3d sprite's local scale at a time.

```ts
scaleAt(time: number): Vector3
scaleAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `stateAt`

Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.

```ts
stateAt(time: number): Sprite3dState
stateAt(options: Object3dStateOptions): Sprite3dState
```

**Options — `Object3dStateOptions`**

A request to sample a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `texturePathAt`

Return the 3d sprite's active texture path at a time.

```ts
texturePathAt(time: number): string
texturePathAt(options: Object3dTimeOptions): string
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldColorAt`

Sample the 3d sprite's world color at a time.

```ts
worldColorAt(time: number): Color4
worldColorAt(options: Object3dTimeOptions): Color4
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldOpacityAt`

Sample the 3d sprite's world opacity at a time.

```ts
worldOpacityAt(time: number): number
worldOpacityAt(options: Object3dTimeOptions): number
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldPositionAt`

Sample the 3d sprite's world position at a time.

```ts
worldPositionAt(time: number): Vector3
worldPositionAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldRotationAt`

Sample the 3d sprite's world rotation at a time.

```ts
worldRotationAt(time: number): Vector3
worldRotationAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldScaleAt`

Sample the 3d sprite's world scale at a time.

```ts
worldScaleAt(time: number): Vector3
worldScaleAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `writeOsb`

Write the 3d sprite as .osb text.

```ts
writeOsb(): string
writeOsb(exportSettings: ExportSettings | null): string
writeOsb(options: Object3dWriteOsbOptions): string
```

**Options — `Object3dWriteOsbOptions`**

A `.osb` write request for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `exportSettings` | `ExportSettings | null` | no | Optional writer/export settings. |
