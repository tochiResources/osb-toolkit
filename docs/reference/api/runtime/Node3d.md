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
additive(cubicBezier: CubicBezierEasing | null): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): void
additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): void
additive(options: Node3dParameterCommandOptions): void
```

**Options — `Node3dParameterCommandOptions`**

A parameter command request for a 3D node.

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

Append an anchor command to the 3d node.

```ts
anchor(): void
anchor(cubicBezier: CubicBezierEasing | null): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3): void
anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3, startTime: number): void
anchor(options: Node3dVectorCommandOptions): void
```

**Options — `Node3dVectorCommandOptions`**

A vector command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Vector3` | no | The ending vector value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector3` | no | The starting vector value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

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
anchorX(cubicBezier: CubicBezierEasing | null): void
anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing): void
anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
anchorX(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `anchorY`

Append a Y-axis anchor command to the 3d node.

```ts
anchorY(): void
anchorY(cubicBezier: CubicBezierEasing | null): void
anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing): void
anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
anchorY(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `anchorZ`

Append a Z-axis anchor command to the 3d node.

```ts
anchorZ(): void
anchorZ(cubicBezier: CubicBezierEasing | null): void
anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing): void
anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
anchorZ(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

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
command(cubicBezier: CubicBezierEasing | null): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null, start: CommandValue | null): void
command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null, start: CommandValue | null, startTime: number): void
command(options: Node3dCommandOptions): void
```

**Options — `Node3dCommandOptions`**

A 3D node command request.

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
configure(additive: boolean | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Node3dInfo
configure(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Node3dInfo
configure(options: Object3dConfigureOptions): Node3dInfo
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
flipH(cubicBezier: CubicBezierEasing | null): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): void
flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): void
flipH(options: Node3dParameterCommandOptions): void
```

**Options — `Node3dParameterCommandOptions`**

A parameter command request for a 3D node.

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

Append a vertical-flip parameter command to the 3d node.

```ts
flipV(): void
flipV(cubicBezier: CubicBezierEasing | null): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): void
flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): void
flipV(options: Node3dParameterCommandOptions): void
```

**Options — `Node3dParameterCommandOptions`**

A parameter command request for a 3D node.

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
move(cubicBezier: CubicBezierEasing | null): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3): void
move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3, startTime: number): void
move(options: Node3dVectorCommandOptions): void
```

**Options — `Node3dVectorCommandOptions`**

A vector command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Vector3` | no | The ending vector value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector3` | no | The starting vector value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `moveX`

Append a horizontal move command to the 3d node.

```ts
moveX(): void
moveX(cubicBezier: CubicBezierEasing | null): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
moveX(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `moveY`

Append a vertical move command to the 3d node.

```ts
moveY(): void
moveY(cubicBezier: CubicBezierEasing | null): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
moveY(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `moveZ`

Append a Z-axis move command to the 3d node.

```ts
moveZ(): void
moveZ(cubicBezier: CubicBezierEasing | null): void
moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing): void
moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
moveZ(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `orientation`

Append a quaternion orientation command to the 3d node.

```ts
orientation(): void
orientation(cubicBezier: CubicBezierEasing | null): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[]): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[], start: Vector4): void
orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[], start: Vector4, startTime: number): void
orientation(options: Node3dOrientationOptions): void
```

**Options — `Node3dOrientationOptions`**

An orientation command request for a 3D node using quaternion interpolation.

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

Append a parameter command to the 3d node.

```ts
parameter(): void
parameter(cubicBezier: CubicBezierEasing | null): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): void
parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): void
parameter(options: Node3dParameterCommandOptions): void
```

**Options — `Node3dParameterCommandOptions`**

A parameter command request for a 3D node.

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
rotate(cubicBezier: CubicBezierEasing | null): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
rotate(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `rotateX`

Append an X-axis rotation command to the 3d node.

```ts
rotateX(): void
rotateX(cubicBezier: CubicBezierEasing | null): void
rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing): void
rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
rotateX(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `rotateY`

Append a Y-axis rotation command to the 3d node.

```ts
rotateY(): void
rotateY(cubicBezier: CubicBezierEasing | null): void
rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing): void
rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
rotateY(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `rotateZ`

Append a Z-axis rotation command to the 3d node.

```ts
rotateZ(): void
rotateZ(cubicBezier: CubicBezierEasing | null): void
rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing): void
rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
rotateZ(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `rotationAt`

Sample the 3d node's local rotation at a time.

```ts
rotationAt(time: number): number
rotationAt(options: Object3dTimeOptions): number
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotationXAt`

Sample the 3d node's X rotation at a time.

```ts
rotationXAt(time: number): number
rotationXAt(options: Object3dTimeOptions): number
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotationYAt`

Sample the 3d node's Y rotation at a time.

```ts
rotationYAt(time: number): number
rotationYAt(options: Object3dTimeOptions): number
```

**Options — `Object3dTimeOptions`**

An active-state query for a 3D object.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `rotationZAt`

Sample the 3d node's Z rotation at a time.

```ts
rotationZAt(time: number): number
rotationZAt(options: Object3dTimeOptions): number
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
scale(cubicBezier: CubicBezierEasing | null): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
scale(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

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
scaleVec(cubicBezier: CubicBezierEasing | null): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3): void
scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3, startTime: number): void
scaleVec(options: Node3dVectorCommandOptions): void
```

**Options — `Node3dVectorCommandOptions`**

A vector command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `Vector3` | no | The ending vector value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `Vector3` | no | The starting vector value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `scaleX`

Append an X-axis scale command to the 3d node.

```ts
scaleX(): void
scaleX(cubicBezier: CubicBezierEasing | null): void
scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing): void
scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
scaleX(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `scaleY`

Append a Y-axis scale command to the 3d node.

```ts
scaleY(): void
scaleY(cubicBezier: CubicBezierEasing | null): void
scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing): void
scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
scaleY(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `scaleZ`

Append a Z-axis scale command to the 3d node.

```ts
scaleZ(): void
scaleZ(cubicBezier: CubicBezierEasing | null): void
scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing): void
scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): void
scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): void
scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): void
scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): void
scaleZ(options: Node3dScalarCommandOptions): void
```

**Options — `Node3dScalarCommandOptions`**

A scalar command request for a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional cubic-bezier easing. |
| `easing` | `Easing` | no | The easing function. |
| `end` | `number` | no | The ending scalar value. |
| `endTime` | `number` | no | The command end time in milliseconds. |
| `start` | `number` | no | The starting scalar value. |
| `startTime` | `number` | no | The command start time in milliseconds. |

### `setInitialState`

Update the 3d node's initial state and return its information.

```ts
setInitialState(): Node3dInfo
setInitialState(additive: boolean | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Node3dInfo
setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Node3dInfo
setInitialState(options: Object3dConfigureOptions): Node3dInfo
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
worldRotationAt(time: number): number
worldRotationAt(options: Object3dTimeOptions): number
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
