# Object2d

The abstract runtime osbClient `Object2d` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `stateAt`

Sample a 2D object node's transform, opacity and color state at a time.

```ts
stateAt(time: number): Object2dState
stateAt(options: Object2dStateOptions): Object2dState
```

**Options — `Object2dStateOptions`**

A request to sample a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `addChild`

Append a child object to a 2D parent object and return the updated object.

```ts
addChild(child: Node2dChild): Object2d
addChild(options: Object2dAddChildOptions): Object2d
```

**Options — `Object2dAddChildOptions`**

Append a child to a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2dChild` | yes | The child node, storyboard sprite or storyboard layer/group to append. |

### `addChildren`

Append several children to a 2D parent object and return the updated object.

```ts
addChildren(children: Node2dChild[]): Object2d
addChildren(options: Object2dAddChildrenOptions): Object2d
```

**Options — `Object2dAddChildrenOptions`**

Append several children to a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `children` | `Node2dChild[]` | yes | The child nodes, storyboard sprites and storyboard layers/groups to append. |

### `anchorAt`

Sample the 2D object's local anchor at a time.

```ts
anchorAt(time: number): Vector2
anchorAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `color`

Apply a color command to the 2D object and its descendants.

```ts
color(): void
color(color: Color4 | null): void
color(color: Color4 | null, cubicBezier: CubicBezierEasing | null): void
color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing): void
color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null): void
color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number): void
color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null): void
color(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null, startTime: number): void
color(options: Object2dColorOptions): void
```

**Options — `Object2dColorOptions`**

A 2D object color mutation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4 | null` | no | A constant color value. |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Color4 | null` | no | The color at the end. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Color4 | null` | no | The color at the start. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `colorAt`

Sample the 2D object's color at a time.

```ts
colorAt(time: number): Color4
colorAt(options: Object2dTimeOptions): Color4
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `colorHsb`

Apply a color-HSB command to the 2D object and its descendants.

```ts
colorHsb(): void
colorHsb(color: Color4 | null): void
colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null): void
colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing): void
colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null): void
colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number): void
colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null): void
colorHsb(color: Color4 | null, cubicBezier: CubicBezierEasing | null, easing: Easing, end: Color4 | null, endTime: number, start: Color4 | null, startTime: number): void
colorHsb(options: Object2dColorOptions): void
```

**Options — `Object2dColorOptions`**

A 2D object color mutation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `color` | `Color4 | null` | no | A constant color value. |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Color4 | null` | no | The color at the end. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Color4 | null` | no | The color at the start. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `colorHsbAt`

Sample the 2D object's color-HSB value at a time.

```ts
colorHsbAt(time: number): Color4
colorHsbAt(options: Object2dTimeOptions): Color4
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `configure`

Configure the 2D object's state, flags and children and return its information.

```ts
configure(): Object2dInfo
configure(additive: boolean | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Object2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Object2dInfo
configure(options: Object2dConfigureOptions): Object2dInfo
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

### `fade`

Apply an opacity fade command to the 2D object and its descendants.

```ts
fade(): void
fade(easing: Easing): void
fade(easing: Easing, end: number | null): void
fade(easing: Easing, end: number | null, endTime: number): void
fade(easing: Easing, end: number | null, endTime: number, opacity: number | null): void
fade(easing: Easing, end: number | null, endTime: number, opacity: number | null, start: number | null): void
fade(easing: Easing, end: number | null, endTime: number, opacity: number | null, start: number | null, startTime: number): void
fade(options: Object2dFadeOptions): void
```

**Options — `Object2dFadeOptions`**

A 2D object fade-opacity mutation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number | null` | no | The opacity at the end. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `opacity` | `number | null` | no | A constant opacity value. |
| `start` | `number | null` | no | The opacity at the start. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `info`

Return the 2D object's identity, hierarchy and configuration information.

```ts
info(): Object2dInfo
```

### `isActive`

Return whether the 2D object has active commands at a time.

```ts
isActive(time: number): boolean
isActive(options: Object2dTimeOptions): boolean
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `opacityAt`

Sample the 2D object's opacity at a time.

```ts
opacityAt(time: number): number
opacityAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `parent`

Return the 2D object's parent in its scene tree, when present.

```ts
parent(): OptionalObject2dResult
parent(scene: Scene2d | null): OptionalObject2dResult
parent(scene: Scene2d | null, scene3d: Scene3d | null): OptionalObject2dResult
parent(options: ParentOptions): OptionalObject2dResult
```

**Options — `ParentOptions`**

A request for the current object's parent in a tree.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene2d | null` | no | The root scene, when resolving a scene child parent. |
| `scene3d` | `Scene3d | null` | no | The root 3D scene, when resolving a scene child parent. |

### `positionAt`

Sample the 2D object's local position at a time.

```ts
positionAt(time: number): Vector2
positionAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `removeChild`

Remove a child by index from a 2D parent object and return the updated object.

```ts
removeChild(index: number): Object2d
removeChild(options: Object2dRemoveChildOptions): Object2d
```

**Options — `Object2dRemoveChildOptions`**

Remove a child from a 2D object by index.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number` | yes | The zero-based child index. |

### `removeChildren`

Remove several children by index from a 2D parent object and return the updated object.

```ts
removeChildren(indexes: number[]): Object2d
removeChildren(options: Object2dRemoveChildrenOptions): Object2d
```

**Options — `Object2dRemoveChildrenOptions`**

Remove several children from a 2D object by index.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `indexes` | `number[]` | yes | The zero-based child indexes. |

### `rotationAt`

Sample the 2D object's local rotation at a time.

```ts
rotationAt(time: number): number
rotationAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scaleAt`

Sample the 2D object's local scale at a time.

```ts
scaleAt(time: number): Vector2
scaleAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `setExclude`

Set whether the 2D object is excluded from output.

```ts
setExclude(exclude: boolean): void
setExclude(options: Object2dExcludeOptions): void
```

**Options — `Object2dExcludeOptions`**

A 2D object exclusion mutation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `exclude` | `boolean` | yes | Whether the object is excluded from output. |

### `setInitialState`

Update the 2D object's initial state and return its information.

```ts
setInitialState(): Object2dInfo
setInitialState(additive: boolean | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Object2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Object2dInfo
setInitialState(options: Object2dConfigureOptions): Object2dInfo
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

### `timeRange`

Return the 2D object subtree's keyframed time span.

```ts
timeRange(): TimeRangeResult
```

### `worldAnchorAt`

Sample the 2D object's world anchor at a time.

```ts
worldAnchorAt(time: number): Vector2
worldAnchorAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldColorAt`

Sample the 2D object's world color at a time.

```ts
worldColorAt(time: number): Color4
worldColorAt(options: Object2dTimeOptions): Color4
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldOpacityAt`

Sample the 2D object's world opacity at a time.

```ts
worldOpacityAt(time: number): number
worldOpacityAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldPositionAt`

Sample the 2D object's world position at a time.

```ts
worldPositionAt(time: number): Vector2
worldPositionAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldRotationAt`

Sample the 2D object's world rotation at a time.

```ts
worldRotationAt(time: number): number
worldRotationAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldScaleAt`

Sample the 2D object's world scale at a time.

```ts
worldScaleAt(time: number): Vector2
worldScaleAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
