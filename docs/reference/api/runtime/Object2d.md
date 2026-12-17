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

### `anchorXAt`

Sample the 2D object's local X anchor at a time.

```ts
anchorXAt(time: number): number
anchorXAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `anchorYAt`

Sample the 2D object's local Y anchor at a time.

```ts
anchorYAt(time: number): number
anchorYAt(options: Object2dTimeOptions): number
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
color(easing: EasingValue): void
color(easing: EasingValue, startTime: number): void
color(easing: EasingValue, startTime: number, endTime: number): void
color(easing: EasingValue, startTime: number, endTime: number, start: Color4 | null): void
color(easing: EasingValue, startTime: number, endTime: number, start: Color4 | null, end: Color4 | null): void
color(easing: EasingValue, startTime: number, endTime: number, start: Color4 | null, end: Color4 | null, color: Color4 | null): void
color(options: Object2dColorOptions): void
```

**Options — `Object2dColorOptions`**

A 2D object color mutation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Color4 | null` | no | The color at the start. |
| `end` | `Color4 | null` | no | The color at the end. |
| `color` | `Color4 | null` | no | A constant color value. |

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
colorHsb(easing: EasingValue): void
colorHsb(easing: EasingValue, startTime: number): void
colorHsb(easing: EasingValue, startTime: number, endTime: number): void
colorHsb(easing: EasingValue, startTime: number, endTime: number, start: Color4 | null): void
colorHsb(easing: EasingValue, startTime: number, endTime: number, start: Color4 | null, end: Color4 | null): void
colorHsb(easing: EasingValue, startTime: number, endTime: number, start: Color4 | null, end: Color4 | null, color: Color4 | null): void
colorHsb(options: Object2dColorOptions): void
```

**Options — `Object2dColorOptions`**

A 2D object color mutation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Color4 | null` | no | The color at the start. |
| `end` | `Color4 | null` | no | The color at the end. |
| `color` | `Color4 | null` | no | A constant color value. |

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
configure(commandSplitThreshold: number | null): Object2dInfo
configure(commandSplitThreshold: number | null, dofDisabled: boolean | null): Object2dInfo
configure(commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Object2dInfo
configure(commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null): Object2dInfo
configure(commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null): Object2dInfo
configure(commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Object2dInfo
configure(commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Object2dInfo
configure(commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null): Object2dInfo
configure(options: Object2dConfigureOptions): Object2dInfo
```

**Options — `Object2dConfigureOptions`**

Update a 2D object's initial state and flags.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `commandSplitThreshold` | `number | null` | no | The command split threshold for `.osb` export. |
| `dofDisabled` | `boolean | null` | no | Whether depth-of-field processing is disabled. |
| `dofLevel` | `number | null` | no | The active depth-of-field level. |
| `exclude` | `boolean | null` | no | Whether the object is excluded from output. |
| `layer` | `OsbLayer | null` | no | The osu! layer assignment. |
| `lodDisabled` | `boolean | null` | no | Whether level-of-detail processing is disabled. |
| `lodLevel` | `number | null` | no | The active level-of-detail level. |
| `name` | `string | null` | no | A label for debugging. |

### `fade`

Apply an opacity fade command to the 2D object and its descendants.

```ts
fade(): void
fade(easing: EasingValue): void
fade(easing: EasingValue, startTime: number): void
fade(easing: EasingValue, startTime: number, endTime: number): void
fade(easing: EasingValue, startTime: number, endTime: number, start: number | null): void
fade(easing: EasingValue, startTime: number, endTime: number, start: number | null, end: number | null): void
fade(easing: EasingValue, startTime: number, endTime: number, start: number | null, end: number | null, opacity: number | null): void
fade(options: Object2dFadeOptions): void
```

**Options — `Object2dFadeOptions`**

A 2D object fade-opacity mutation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number | null` | no | The opacity at the start. |
| `end` | `number | null` | no | The opacity at the end. |
| `opacity` | `number | null` | no | A constant opacity value. |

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

### `positionXAt`

Sample the 2D object's local X position at a time.

```ts
positionXAt(time: number): number
positionXAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `positionYAt`

Sample the 2D object's local Y position at a time.

```ts
positionYAt(time: number): number
positionYAt(options: Object2dTimeOptions): number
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

### `rotationXAt`

Sample the 2D object's local X rotation at a time.

```ts
rotationXAt(time: number): number
rotationXAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotationYAt`

Sample the 2D object's local Y rotation at a time.

```ts
rotationYAt(time: number): number
rotationYAt(options: Object2dTimeOptions): number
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

### `scaleXAt`

Sample the 2D object's local X scale at a time.

```ts
scaleXAt(time: number): number
scaleXAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scaleYAt`

Sample the 2D object's local Y scale at a time.

```ts
scaleYAt(time: number): number
scaleYAt(options: Object2dTimeOptions): number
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
