# Node2d

The abstract runtime osbClient `Node2d` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `additive`

Append an additive-blend parameter command to the 2d node.

```ts
additive(): void
additive(cubicBezier: CubicBezierEasing | null): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): void
additive(options: Node2dParameterCommandOptions): void
```

**Options — `Node2dParameterCommandOptions`**

A parameter command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar amount. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `parameter` | `ParameterType | null` | no | The parameter kind. |
| `start` | `number` | no | The starting scalar amount. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `anchor`

Append an anchor command to the 2d node.

```ts
anchor(): void
anchor(cubicBezier: CubicBezierEasing | null): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2, startTime: number): void
anchor(options: Node2dVectorCommandOptions): void
```

**Options — `Node2dVectorCommandOptions`**

A vector command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Vector2` | no | The ending vector value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector2` | no | The starting vector value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `anchorAt`

Sample the 2d node's local anchor at a time.

```ts
anchorAt(time: number): Vector2
anchorAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `clearAllCommands`

Remove all commands from the 2d node.

```ts
clearAllCommands(): boolean
clearAllCommands(cleanCut: boolean | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null, toTime: number | null): boolean
clearAllCommands(options: Node2dClearOptions): boolean
```

**Options — `Node2dClearOptions`**

A node command-clear request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cleanCut` | `boolean | null` | no | Whether overlapping commands are trimmed. |
| `fromTime` | `number | null` | no | The range start in milliseconds. |
| `kind` | `StoryboardCommandKind | null` | no | The optional command kind to clear. |
| `toTime` | `number | null` | no | The range end in milliseconds. |

### `clearCommands`

Clear matching commands from the 2d node.

```ts
clearCommands(): boolean
clearCommands(cleanCut: boolean | null): boolean
clearCommands(cleanCut: boolean | null, fromTime: number | null): boolean
clearCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null): boolean
clearCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null, toTime: number | null): boolean
clearCommands(options: Node2dClearOptions): boolean
```

**Options — `Node2dClearOptions`**

A node command-clear request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cleanCut` | `boolean | null` | no | Whether overlapping commands are trimmed. |
| `fromTime` | `number | null` | no | The range start in milliseconds. |
| `kind` | `StoryboardCommandKind | null` | no | The optional command kind to clear. |
| `toTime` | `number | null` | no | The range end in milliseconds. |

### `command`

Append a transform command to the 2d node.

```ts
command(): void
command(cubicBezier: CubicBezierEasing | null): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null, start: CommandValue | null): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null, start: CommandValue | null, startTime: number): void
command(options: Node2dCommandOptions): void
```

**Options — `Node2dCommandOptions`**

A 2D node command request (also used by scene-embedded nodes).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `CommandValue | null` | no | The command's end value payload. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `kind` | `StoryboardCommandKind` | no | The command kind. |
| `parameter` | `ParameterType | null` | no | The parameter kind for a parameter command. |
| `start` | `CommandValue | null` | no | The command's start value payload. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `commandStats`

Return command statistics for the 2d node.

```ts
commandStats(): SpriteCommandStats
```

### `commands`

Return the 2d node's commands, loops and triggers.

```ts
commands(): SpriteCommandsResult
```

### `configure`

Configure the 2d node's state and flags and return its information.

```ts
configure(): Node2dInfo
configure(additive: boolean | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Node2dInfo
configure(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Node2dInfo
configure(options: Object2dConfigureOptions): Node2dInfo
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

### `endGroup`

Close the most recent loop or trigger command group on the 2d node.

```ts
endGroup(): void
```

### `flipH`

Append a horizontal-flip parameter command to the 2d node.

```ts
flipH(): void
flipH(cubicBezier: CubicBezierEasing | null): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): void
flipH(options: Node2dParameterCommandOptions): void
```

**Options — `Node2dParameterCommandOptions`**

A parameter command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar amount. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `parameter` | `ParameterType | null` | no | The parameter kind. |
| `start` | `number` | no | The starting scalar amount. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `flipV`

Append a vertical-flip parameter command to the 2d node.

```ts
flipV(): void
flipV(cubicBezier: CubicBezierEasing | null): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): void
flipV(options: Node2dParameterCommandOptions): void
```

**Options — `Node2dParameterCommandOptions`**

A parameter command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar amount. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `parameter` | `ParameterType | null` | no | The parameter kind. |
| `start` | `number` | no | The starting scalar amount. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `inScreenBounds`

Check whether the 2d node's sampled bounds intersect the screen.

```ts
inScreenBounds(size: Vector3, time: number): boolean
inScreenBounds(size: Vector3, time: number, bounds: Box2 | null): boolean
inScreenBounds(size: Vector3, time: number, bounds: Box2 | null, originOffset: Vector2 | null): boolean
inScreenBounds(options: Node2dBoundsOptions): boolean
```

**Options — `Node2dBoundsOptions`**

A node screen-bounds query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `size` | `Vector3` | yes | The sprite size including depth. |
| `time` | `number` | yes | The sample time in milliseconds. |
| `bounds` | `Box2 | null` | no | A custom bounds rectangle. |
| `originOffset` | `Vector2 | null` | no | An additional origin offset. |

### `info`

Return the 2d node's identity, hierarchy and transform information.

```ts
info(): Node2dInfo
```

### `move`

Append a move command to the 2d node.

```ts
move(): void
move(cubicBezier: CubicBezierEasing | null): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2, startTime: number): void
move(options: Node2dVectorCommandOptions): void
```

**Options — `Node2dVectorCommandOptions`**

A vector command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Vector2` | no | The ending vector value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector2` | no | The starting vector value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `moveX`

Append a horizontal move command to the 2d node.

```ts
moveX(): void
moveX(cubicBezier: CubicBezierEasing | null): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
moveX(options: Node2dScalarCommandOptions): void
```

**Options — `Node2dScalarCommandOptions`**

A scalar command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `moveY`

Append a vertical move command to the 2d node.

```ts
moveY(): void
moveY(cubicBezier: CubicBezierEasing | null): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
moveY(options: Node2dScalarCommandOptions): void
```

**Options — `Node2dScalarCommandOptions`**

A scalar command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `orientation`

Append a quaternion orientation command to the 2d node.

```ts
orientation(): void
orientation(cubicBezier: CubicBezierEasing | null): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[]): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[], start: Vector4): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[], start: Vector4, startTime: number): void
orientation(options: Node2dOrientationOptions): void
```

**Options — `Node2dOrientationOptions`**

An orientation command request for a 2D node using quaternion interpolation.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Vector4` | no | The ending orientation quaternion. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `lockedAxes` | `ChannelAxis[]` | no | The axes locked during quaternion interpolation. |
| `start` | `Vector4` | no | The starting orientation quaternion. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `parameter`

Append a parameter command to the 2d node.

```ts
parameter(): void
parameter(cubicBezier: CubicBezierEasing | null): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): void
parameter(options: Node2dParameterCommandOptions): void
```

**Options — `Node2dParameterCommandOptions`**

A parameter command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar amount. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `parameter` | `ParameterType | null` | no | The parameter kind. |
| `start` | `number` | no | The starting scalar amount. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `positionAt`

Sample the 2d node's local position at a time.

```ts
positionAt(time: number): Vector2
positionAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotate`

Append a rotation command to the 2d node.

```ts
rotate(): void
rotate(cubicBezier: CubicBezierEasing | null): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
rotate(options: Node2dScalarCommandOptions): void
```

**Options — `Node2dScalarCommandOptions`**

A scalar command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `rotationAt`

Sample the 2d node's local rotation at a time.

```ts
rotationAt(time: number): number
rotationAt(options: Object2dTimeOptions): number
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scale`

Append a uniform scale command to the 2d node.

```ts
scale(): void
scale(cubicBezier: CubicBezierEasing | null): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
scale(options: Node2dScalarCommandOptions): void
```

**Options — `Node2dScalarCommandOptions`**

A scalar command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `scaleAt`

Sample the 2d node's local scale at a time.

```ts
scaleAt(time: number): Vector2
scaleAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `scaleVec`

Append a per-axis scale command to the 2d node.

```ts
scaleVec(): void
scaleVec(cubicBezier: CubicBezierEasing | null): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2, startTime: number): void
scaleVec(options: Node2dVectorCommandOptions): void
```

**Options — `Node2dVectorCommandOptions`**

A vector command request for a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Vector2` | no | The ending vector value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector2` | no | The starting vector value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `setInitialState`

Update the 2d node's initial state and return its information.

```ts
setInitialState(): Node2dInfo
setInitialState(additive: boolean | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Node2dInfo
setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Node2dInfo
setInitialState(options: Object2dConfigureOptions): Node2dInfo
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

### `setName`

Set the 2d node's display name.

```ts
setName(): void
setName(name: string): void
setName(options: Node2dNameOptions): void
```

**Options — `Node2dNameOptions`**

A node name update request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | no | The new display name. |

### `startLoopGroup`

Start a loop command group on the 2d node.

```ts
startLoopGroup(): void
startLoopGroup(count: number): void
startLoopGroup(count: number, startTime: number): void
startLoopGroup(options: Node2dLoopOptions): void
```

**Options — `Node2dLoopOptions`**

A node loop-group start request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `count` | `number` | no | The number of iterations. |
| `startTime` | `number` | no | The loop start time in milliseconds. |

### `startTriggerGroup`

Start a trigger command group on the 2d node.

```ts
startTriggerGroup(): void
startTriggerGroup(endTime: number): void
startTriggerGroup(endTime: number, group: number): void
startTriggerGroup(endTime: number, group: number, name: string): void
startTriggerGroup(endTime: number, group: number, name: string, startTime: number): void
startTriggerGroup(options: Node2dTriggerOptions): void
```

**Options — `Node2dTriggerOptions`**

A node trigger-group start request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `endTime` | `number` | no | The trigger end time in milliseconds. |
| `group` | `number` | no | The trigger group index. |
| `name` | `string` | no | The trigger name. |
| `startTime` | `number` | no | The trigger start time in milliseconds. |

### `stateAt`

Sample the 2d node's transform and object state at a time.

```ts
stateAt(time: number): Node2dState
stateAt(options: Object2dStateOptions): Node2dState
```

**Options — `Object2dStateOptions`**

A request to sample a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `worldOpacityAt`

Sample the 2d node's world opacity at a time.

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

Sample the 2d node's world position at a time.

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

Sample the 2d node's world rotation at a time.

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

Sample the 2d node's world scale at a time.

```ts
worldScaleAt(time: number): Vector2
worldScaleAt(options: Object2dTimeOptions): Vector2
```

**Options — `Object2dTimeOptions`**

An active-state query for a 2D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
