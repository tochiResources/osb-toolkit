# Node3d

The abstract runtime osbClient `Node3d` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `additive`

Append an additive-blend parameter command to the 3d node.

```ts
additive(): void
additive(easing: EasingValue): void
additive(easing: EasingValue, startTime: number): void
additive(easing: EasingValue, startTime: number, endTime: number): void
additive(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null): void
additive(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null, start: number): void
additive(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null, start: number, end: number): void
additive(options: Node3dParameterCommandOptions): void
```

**Options — `Node3dParameterCommandOptions`**

A parameter command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `parameter` | `ParameterType | null` | no | The parameter kind. |
| `start` | `number` | no | The starting scalar amount. |
| `end` | `number` | no | The ending scalar amount. |

### `anchor`

Append an anchor command to the 3d node.

```ts
anchor(): void
anchor(easing: EasingValue): void
anchor(easing: EasingValue, startTime: number): void
anchor(easing: EasingValue, startTime: number, endTime: number): void
anchor(easing: EasingValue, startTime: number, endTime: number, start: Vector3): void
anchor(easing: EasingValue, startTime: number, endTime: number, start: Vector3, end: Vector3): void
anchor(options: Node3dVectorCommandOptions): void
```

**Options — `Node3dVectorCommandOptions`**

A vector command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector3` | no | The starting vector value. |
| `end` | `Vector3` | no | The ending vector value. |

### `anchorAt`

Sample the 3d node's local anchor at a time.

```ts
anchorAt(time: number): Vector3
anchorAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `anchorX`

Append an X-axis anchor command to the 3d node.

```ts
anchorX(): void
anchorX(easing: EasingValue): void
anchorX(easing: EasingValue, startTime: number): void
anchorX(easing: EasingValue, startTime: number, endTime: number): void
anchorX(easing: EasingValue, startTime: number, endTime: number, start: number): void
anchorX(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
anchorX(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `anchorY`

Append a Y-axis anchor command to the 3d node.

```ts
anchorY(): void
anchorY(easing: EasingValue): void
anchorY(easing: EasingValue, startTime: number): void
anchorY(easing: EasingValue, startTime: number, endTime: number): void
anchorY(easing: EasingValue, startTime: number, endTime: number, start: number): void
anchorY(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
anchorY(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `anchorZ`

Append a Z-axis anchor command to the 3d node.

```ts
anchorZ(): void
anchorZ(easing: EasingValue): void
anchorZ(easing: EasingValue, startTime: number): void
anchorZ(easing: EasingValue, startTime: number, endTime: number): void
anchorZ(easing: EasingValue, startTime: number, endTime: number, start: number): void
anchorZ(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
anchorZ(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `clearAllCommands`

Remove all commands from the 3d node.

```ts
clearAllCommands(): boolean
clearAllCommands(cleanCut: boolean | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null, toTime: number | null): boolean
clearAllCommands(options: Node3dClearOptions): boolean
```

**Options — `Node3dClearOptions`**

A 3D node command-clear request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cleanCut` | `boolean | null` | no | Whether overlapping commands are trimmed. |
| `fromTime` | `number | null` | no | The range start in milliseconds. |
| `kind` | `StoryboardCommandKind | null` | no | The optional command kind to clear. |
| `toTime` | `number | null` | no | The range end in milliseconds. |

### `clearCommands`

Clear matching commands from the 3d node.

```ts
clearCommands(): boolean
clearCommands(cleanCut: boolean | null): boolean
clearCommands(cleanCut: boolean | null, fromTime: number | null): boolean
clearCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null): boolean
clearCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null, toTime: number | null): boolean
clearCommands(options: Node3dClearOptions): boolean
```

**Options — `Node3dClearOptions`**

A 3D node command-clear request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cleanCut` | `boolean | null` | no | Whether overlapping commands are trimmed. |
| `fromTime` | `number | null` | no | The range start in milliseconds. |
| `kind` | `StoryboardCommandKind | null` | no | The optional command kind to clear. |
| `toTime` | `number | null` | no | The range end in milliseconds. |

### `command`

Append a transform command to the 3d node.

```ts
command(): void
command(easing: EasingValue): void
command(easing: EasingValue, startTime: number): void
command(easing: EasingValue, startTime: number, endTime: number): void
command(easing: EasingValue, startTime: number, endTime: number, start: CommandValue | null): void
command(easing: EasingValue, startTime: number, endTime: number, start: CommandValue | null, end: CommandValue | null): void
command(easing: EasingValue, startTime: number, endTime: number, start: CommandValue | null, end: CommandValue | null, parameter: ParameterType | null): void
command(easing: EasingValue, startTime: number, endTime: number, start: CommandValue | null, end: CommandValue | null, parameter: ParameterType | null, kind: StoryboardCommandKind): void
command(options: Node3dCommandOptions): void
```

**Options — `Node3dCommandOptions`**

A 3D node command request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `CommandValue | null` | no | The command's start value payload. |
| `end` | `CommandValue | null` | no | The command's end value payload. |
| `parameter` | `ParameterType | null` | no | The parameter kind for a parameter command. |
| `kind` | `StoryboardCommandKind` | no | The command kind. |

### `commandStats`

Return command statistics for the 3d node.

```ts
commandStats(): SpriteCommandStats
```

### `commands`

Return the 3d node's commands, loops and triggers.

```ts
commands(): SpriteCommandsResult
```

### `configure`

Configure the 3d node's state and flags and return its information.

```ts
configure(): Node3dInfo
configure(commandSplitThreshold: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, texturePath: string | null): Node3dInfo
configure(commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, exclude: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, sorter: SorterType | null, sortIndex: number | null, texturePath: string | null, zDepth: number | null): Node3dInfo
configure(options: Node3dConfigureOptions): Node3dInfo
```

**Options — `Node3dConfigureOptions`**

Update a 3D node's state and flags.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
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

### `dimensionsAt`

Sample the 3d node's dimensions at a time.

```ts
dimensionsAt(time: number): Vector3
dimensionsAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `endGroup`

Close the most recent loop or trigger command group on the 3d node.

```ts
endGroup(): void
```

### `flipH`

Append a horizontal-flip parameter command to the 3d node.

```ts
flipH(): void
flipH(easing: EasingValue): void
flipH(easing: EasingValue, startTime: number): void
flipH(easing: EasingValue, startTime: number, endTime: number): void
flipH(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null): void
flipH(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null, start: number): void
flipH(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null, start: number, end: number): void
flipH(options: Node3dParameterCommandOptions): void
```

**Options — `Node3dParameterCommandOptions`**

A parameter command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `parameter` | `ParameterType | null` | no | The parameter kind. |
| `start` | `number` | no | The starting scalar amount. |
| `end` | `number` | no | The ending scalar amount. |

### `flipV`

Append a vertical-flip parameter command to the 3d node.

```ts
flipV(): void
flipV(easing: EasingValue): void
flipV(easing: EasingValue, startTime: number): void
flipV(easing: EasingValue, startTime: number, endTime: number): void
flipV(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null): void
flipV(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null, start: number): void
flipV(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null, start: number, end: number): void
flipV(options: Node3dParameterCommandOptions): void
```

**Options — `Node3dParameterCommandOptions`**

A parameter command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `parameter` | `ParameterType | null` | no | The parameter kind. |
| `start` | `number` | no | The starting scalar amount. |
| `end` | `number` | no | The ending scalar amount. |

### `inScreenBounds`

Check whether the 3d node's sampled bounds intersect the screen.

```ts
inScreenBounds(size: Vector3, time: number): boolean
inScreenBounds(size: Vector3, time: number, bounds: Box2 | null): boolean
inScreenBounds(size: Vector3, time: number, bounds: Box2 | null, originOffset: Vector2 | null): boolean
inScreenBounds(options: Node3dBoundsOptions): boolean
```

**Options — `Node3dBoundsOptions`**

A node screen-bounds query in 3D.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `size` | `Vector3` | yes | The sprite size including depth. |
| `time` | `number` | yes | The sample time in milliseconds. |
| `bounds` | `Box2 | null` | no | A custom bounds rectangle. |
| `originOffset` | `Vector2 | null` | no | An additional origin offset. |

### `info`

Return the 3d node's identity, hierarchy and transform information.

```ts
info(): Node3dInfo
```

### `move`

Append a move command to the 3d node.

```ts
move(): void
move(easing: EasingValue): void
move(easing: EasingValue, startTime: number): void
move(easing: EasingValue, startTime: number, endTime: number): void
move(easing: EasingValue, startTime: number, endTime: number, start: Vector3): void
move(easing: EasingValue, startTime: number, endTime: number, start: Vector3, end: Vector3): void
move(options: Node3dVectorCommandOptions): void
```

**Options — `Node3dVectorCommandOptions`**

A vector command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector3` | no | The starting vector value. |
| `end` | `Vector3` | no | The ending vector value. |

### `moveX`

Append a horizontal move command to the 3d node.

```ts
moveX(): void
moveX(easing: EasingValue): void
moveX(easing: EasingValue, startTime: number): void
moveX(easing: EasingValue, startTime: number, endTime: number): void
moveX(easing: EasingValue, startTime: number, endTime: number, start: number): void
moveX(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
moveX(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `moveY`

Append a vertical move command to the 3d node.

```ts
moveY(): void
moveY(easing: EasingValue): void
moveY(easing: EasingValue, startTime: number): void
moveY(easing: EasingValue, startTime: number, endTime: number): void
moveY(easing: EasingValue, startTime: number, endTime: number, start: number): void
moveY(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
moveY(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `moveZ`

Append a Z-axis move command to the 3d node.

```ts
moveZ(): void
moveZ(easing: EasingValue): void
moveZ(easing: EasingValue, startTime: number): void
moveZ(easing: EasingValue, startTime: number, endTime: number): void
moveZ(easing: EasingValue, startTime: number, endTime: number, start: number): void
moveZ(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
moveZ(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `orientation`

Append a quaternion orientation command to the 3d node.

```ts
orientation(): void
orientation(easing: EasingValue): void
orientation(easing: EasingValue, startTime: number): void
orientation(easing: EasingValue, startTime: number, endTime: number): void
orientation(easing: EasingValue, startTime: number, endTime: number, start: Vector4): void
orientation(easing: EasingValue, startTime: number, endTime: number, start: Vector4, end: Vector4): void
orientation(easing: EasingValue, startTime: number, endTime: number, start: Vector4, end: Vector4, lockedAxes: ChannelAxis[]): void
orientation(options: Node3dOrientationOptions): void
```

**Options — `Node3dOrientationOptions`**

An orientation command request for a 3D node using quaternion interpolation.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector4` | no | The starting orientation quaternion. |
| `end` | `Vector4` | no | The ending orientation quaternion. |
| `lockedAxes` | `ChannelAxis[]` | no | The axes locked during quaternion interpolation. |

### `orientationAt`

Sample the 3d node's orientation quaternion at a time.

```ts
orientationAt(time: number): Vector4
orientationAt(options: Object3dTimeOptions): Vector4
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `parameter`

Append a parameter command to the 3d node.

```ts
parameter(): void
parameter(easing: EasingValue): void
parameter(easing: EasingValue, startTime: number): void
parameter(easing: EasingValue, startTime: number, endTime: number): void
parameter(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null): void
parameter(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null, start: number): void
parameter(easing: EasingValue, startTime: number, endTime: number, parameter: ParameterType | null, start: number, end: number): void
parameter(options: Node3dParameterCommandOptions): void
```

**Options — `Node3dParameterCommandOptions`**

A parameter command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `parameter` | `ParameterType | null` | no | The parameter kind. |
| `start` | `number` | no | The starting scalar amount. |
| `end` | `number` | no | The ending scalar amount. |

### `positionAt`

Sample the 3d node's local position at a time.

```ts
positionAt(time: number): Vector3
positionAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotate`

Append a rotation command to the 3d node.

```ts
rotate(): void
rotate(easing: EasingValue): void
rotate(easing: EasingValue, startTime: number): void
rotate(easing: EasingValue, startTime: number, endTime: number): void
rotate(easing: EasingValue, startTime: number, endTime: number, start: number): void
rotate(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
rotate(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `rotateX`

Append an X-axis rotation command to the 3d node.

```ts
rotateX(): void
rotateX(easing: EasingValue): void
rotateX(easing: EasingValue, startTime: number): void
rotateX(easing: EasingValue, startTime: number, endTime: number): void
rotateX(easing: EasingValue, startTime: number, endTime: number, start: number): void
rotateX(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
rotateX(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `rotateY`

Append a Y-axis rotation command to the 3d node.

```ts
rotateY(): void
rotateY(easing: EasingValue): void
rotateY(easing: EasingValue, startTime: number): void
rotateY(easing: EasingValue, startTime: number, endTime: number): void
rotateY(easing: EasingValue, startTime: number, endTime: number, start: number): void
rotateY(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
rotateY(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `rotateZ`

Append a Z-axis rotation command to the 3d node.

```ts
rotateZ(): void
rotateZ(easing: EasingValue): void
rotateZ(easing: EasingValue, startTime: number): void
rotateZ(easing: EasingValue, startTime: number, endTime: number): void
rotateZ(easing: EasingValue, startTime: number, endTime: number, start: number): void
rotateZ(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
rotateZ(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `rotationAt`

Sample the 3d node's local rotation at a time.

```ts
rotationAt(time: number): Vector3
rotationAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scale`

Append a uniform scale command to the 3d node.

```ts
scale(): void
scale(easing: EasingValue): void
scale(easing: EasingValue, startTime: number): void
scale(easing: EasingValue, startTime: number, endTime: number): void
scale(easing: EasingValue, startTime: number, endTime: number, start: number): void
scale(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
scale(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `scaleAt`

Sample the 3d node's local scale at a time.

```ts
scaleAt(time: number): Vector3
scaleAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scaleVec`

Append a per-axis scale command to the 3d node.

```ts
scaleVec(): void
scaleVec(easing: EasingValue): void
scaleVec(easing: EasingValue, startTime: number): void
scaleVec(easing: EasingValue, startTime: number, endTime: number): void
scaleVec(easing: EasingValue, startTime: number, endTime: number, start: Vector3): void
scaleVec(easing: EasingValue, startTime: number, endTime: number, start: Vector3, end: Vector3): void
scaleVec(options: Node3dVectorCommandOptions): void
```

**Options — `Node3dVectorCommandOptions`**

A vector command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector3` | no | The starting vector value. |
| `end` | `Vector3` | no | The ending vector value. |

### `scaleX`

Append an X-axis scale command to the 3d node.

```ts
scaleX(): void
scaleX(easing: EasingValue): void
scaleX(easing: EasingValue, startTime: number): void
scaleX(easing: EasingValue, startTime: number, endTime: number): void
scaleX(easing: EasingValue, startTime: number, endTime: number, start: number): void
scaleX(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
scaleX(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `scaleY`

Append a Y-axis scale command to the 3d node.

```ts
scaleY(): void
scaleY(easing: EasingValue): void
scaleY(easing: EasingValue, startTime: number): void
scaleY(easing: EasingValue, startTime: number, endTime: number): void
scaleY(easing: EasingValue, startTime: number, endTime: number, start: number): void
scaleY(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
scaleY(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `scaleZ`

Append a Z-axis scale command to the 3d node.

```ts
scaleZ(): void
scaleZ(easing: EasingValue): void
scaleZ(easing: EasingValue, startTime: number): void
scaleZ(easing: EasingValue, startTime: number, endTime: number): void
scaleZ(easing: EasingValue, startTime: number, endTime: number, start: number): void
scaleZ(easing: EasingValue, startTime: number, endTime: number, start: number, end: number): void
scaleZ(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `EasingValue` | no | The easing function. |
| `startTime` | `number` | no | The command start time in milliseconds. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `end` | `number` | no | The ending scalar value. |

### `setName`

Set the 3d node's display name.

```ts
setName(): void
setName(name: string): void
setName(options: Node3dNameOptions): void
```

**Options — `Node3dNameOptions`**

A 3D node name update request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | no | The new display name. |

### `startLoopGroup`

Start a loop command group on the 3d node.

```ts
startLoopGroup(): void
startLoopGroup(count: number): void
startLoopGroup(count: number, startTime: number): void
startLoopGroup(options: Node3dLoopOptions): void
```

**Options — `Node3dLoopOptions`**

A 3D node loop-group start request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `count` | `number` | no | The number of iterations. |
| `startTime` | `number` | no | The loop start time in milliseconds. |

### `startTriggerGroup`

Start a trigger command group on the 3d node.

```ts
startTriggerGroup(): void
startTriggerGroup(endTime: number): void
startTriggerGroup(endTime: number, group: number): void
startTriggerGroup(endTime: number, group: number, name: string): void
startTriggerGroup(endTime: number, group: number, name: string, startTime: number): void
startTriggerGroup(options: Node3dTriggerOptions): void
```

**Options — `Node3dTriggerOptions`**

A 3D node trigger-group start request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `endTime` | `number` | no | The trigger end time in milliseconds. |
| `group` | `number` | no | The trigger group index. |
| `name` | `string` | no | The trigger name. |
| `startTime` | `number` | no | The trigger start time in milliseconds. |

### `stateAt`

Sample the 3d node's transform and object state at a time.

```ts
stateAt(time: number): Node3dState
stateAt(options: Object3dStateOptions): Node3dState
```

**Options — `Object3dStateOptions`**

A request to sample a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldDimensionsAt`

Sample the 3d node's world dimensions at a time.

```ts
worldDimensionsAt(time: number): Vector3
worldDimensionsAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldOpacityAt`

Sample the 3d node's world opacity at a time.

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

Sample the 3d node's world position at a time.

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

Sample the 3d node's world rotation at a time.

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

Sample the 3d node's world scale at a time.

```ts
worldScaleAt(time: number): Vector3
worldScaleAt(options: Object3dTimeOptions): Vector3
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldZDepthAt`

Sample the 3d node's world depth at a time.

```ts
worldZDepthAt(time: number): number
worldZDepthAt(options: Object3dTimeOptions): number
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `zDepthAt`

Sample the 3d node's local depth at a time.

```ts
zDepthAt(time: number): number
zDepthAt(options: Object3dTimeOptions): number
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
