# Group

The abstract runtime osbClient `Group` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addIndex`

Record a depth index on the group for ordering diagnostics and exports.

```ts
addIndex(index: number): void
addIndex(options: GroupAddIndexOptions): void
```

**Options — `GroupAddIndexOptions`**

Record a depth index on a group.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `index` | `number` | yes | The index to record. |

### `changePosition`

Move the group to a different standard osu! layer.

```ts
changePosition(osbLayer: OsbLayer): void
changePosition(options: GroupChangePositionOptions): void
```

**Options — `GroupChangePositionOptions`**

Move a group to another osu! layer (`ChangePosition`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `osbLayer` | `OsbLayer` | yes | The destination osu! layer. |

### `clearAllCommands`

Remove all transform commands from the group and report whether any were cleared.

```ts
clearAllCommands(): boolean
clearAllCommands(cleanCut: boolean | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null, toTime: number | null): boolean
clearAllCommands(options: GroupClearOptions): boolean
```

**Options — `GroupClearOptions`**

Clear all commands on a group, optionally within a time range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cleanCut` | `boolean | null` | no | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` | `number | null` | no | The range start in milliseconds (unbounded when omitted). |
| `toTime` | `number | null` | no | The range end in milliseconds (unbounded when omitted). |

### `clearCommands`

Clear group transform commands matching a kind or time range.

```ts
clearCommands(kind: StoryboardCommandKind): boolean
clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null): boolean
clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null, fromTime: number | null): boolean
clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null, fromTime: number | null, toTime: number | null): boolean
clearCommands(options: GroupClearCommandsOptions): boolean
```

**Options — `GroupClearCommandsOptions`**

Clear commands of one kind on a group, optionally within a time range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `StoryboardCommandKind` | yes | The command kind to clear. |
| `cleanCut` | `boolean | null` | no | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` | `number | null` | no | The range start in milliseconds (unbounded when omitted). |
| `toTime` | `number | null` | no | The range end in milliseconds (unbounded when omitted). |

### `command`

Append a transform command to the group that applies vector math to all descendant sprites.

```ts
command(kind: string, startTime: number, endTime: number, easing: Easing): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: CubicBezierEasing | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: CubicBezierEasing | null, endValue: CommandValue | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: CubicBezierEasing | null, endValue: CommandValue | null, startValue: CommandValue | null): void
command(options: GroupCommandOptions): void
```

**Options — `GroupCommandOptions`**

Append a transform command to a group.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `string` | yes | The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
`rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
`flipV`, `additive`). |
| `startTime` | `number` | yes | The command start time in milliseconds. |
| `endTime` | `number` | yes | The command end time in milliseconds. |
| `easing` | `Easing` | yes | The easing function. |
| `start` | `unknown` | no | The start value (scalar, point or color). |
| `end` | `unknown` | no | The end value (scalar, point or color). |
| `parameter` | `ParameterType | null` | no | The parameter kind for a `parameter` command. |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional CSS-style cubic-bezier custom easing. |
| `endValue` | `CommandValue | null` | no | A typed end value (preferred over the legacy raw `end` field). |
| `startValue` | `CommandValue | null` | no | A typed start value (preferred over the legacy raw `start` field). |

### `commandStats`

Return command counts, costs, bounds and diagnostics for the group transform.

```ts
commandStats(): SpriteCommandStats
```

### `commands`

Return the group's transform commands, loops and triggers.

```ts
commands(): SpriteCommandsResult
```

### `createAnimation`

Create an animation sprite inside this group and return its layer/sprite handle.

```ts
createAnimation(layer: Layer | OsbLayer | string, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Animation
createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Animation
createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: string | null): Animation
createAnimation(options: CreateAnimationOptions): Animation
```

**Options — `CreateAnimationOptions`**

Create an animation sprite.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The texture path (relative to the mapset). |
| `frames` | `number` | yes | The number of frames. |
| `frameDelay` | `number` | yes | Delay between frames, in milliseconds. |
| `loopType` | `OsbLoopType` | yes | How the animation loops. |
| `origin` | `OsbOrigin` | yes | The sprite anchor origin. |
| `position` | `Vector2` | yes | The initial position. |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer name. |

### `createGroup`

Create a nested child group inside this group and return its handle.

```ts
createGroup(): Group
```

### `createSample`

Create a sound sample inside this group and return its layer/sample handle.

```ts
createSample(layer: Layer | OsbLayer | string, path: string, time: number): Sample
createSample(layer: Layer | OsbLayer | string, path: string, time: number, volume: number | null): Sample
createSample(path: string, time: number): Sample
createSample(path: string, time: number, volume: number | null): Sample
createSample(path: string, time: number, volume: number | null, layer: string | null): Sample
createSample(options: CreateSampleOptions): Sample
```

**Options — `CreateSampleOptions`**

Create a sound sample on a layer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The sample path (relative to the mapset). |
| `time` | `number` | yes | The sample time in milliseconds. |
| `volume` | `number | null` | no | The sample volume (`0..=100`). |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer name. |

### `createSprite`

Create a sprite inside this group and return its layer/sprite handle.

```ts
createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin): Sprite
createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin, position: Vector2 | null): Sprite
createSprite(path: string, origin: OsbOrigin): Sprite
createSprite(path: string, origin: OsbOrigin, position: Vector2 | null): Sprite
createSprite(path: string, origin: OsbOrigin, position: Vector2 | null, layer: string | null): Sprite
createSprite(options: CreateSpriteOptions): Sprite
```

**Options — `CreateSpriteOptions`**

Create a sprite.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The texture path (relative to the mapset). |
| `origin` | `OsbOrigin` | yes | The sprite anchor origin. |
| `position` | `Vector2 | null` | no | The initial position; omitted means the sprite's default. |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer name. |

### `discard`

Discard the group and its contents from the storyboard, returning the top-level layer count.

```ts
discard(): number
```

### `discardSprite`

Exclude a direct child sprite of the group from output and report whether it existed.

```ts
discardSprite(): boolean
```

### `flush`

Flush zero-duration sprites from the group and return the removed count.

```ts
flush(): number
```

### `inScreenBounds`

Check whether the group's sampled bounds intersect the screen at a time.

```ts
inScreenBounds(size: Vector2, time: number): boolean
inScreenBounds(size: Vector2, time: number, bounds: Box2 | null): boolean
inScreenBounds(size: Vector2, time: number, bounds: Box2 | null, originOffset: Vector2 | null): boolean
inScreenBounds(options: GroupBoundsOptions): boolean
```

**Options — `GroupBoundsOptions`**

Check whether a group's sampled bounds intersect the screen.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `size` | `Vector2` | yes | The group bitmap size in pixels. |
| `time` | `number` | yes | The sample time in milliseconds. |
| `bounds` | `Box2 | null` | no | A custom storyboard bounds rectangle (defaults to the widescreen area). |
| `originOffset` | `Vector2 | null` | no | An additional origin offset in texture pixels. |

### `indexes`

Return the group's recorded depth indexes with their lowest and highest bounds.

```ts
indexes(): GroupIndexesResult
```

### `isActive`

Return whether any group transform command is active at the requested time.

```ts
isActive(time: number): boolean
isActive(options: GroupTimeOptions): boolean
```

**Options — `GroupTimeOptions`**

Sample a group's transform at a time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `moveToBottom`

Move the group first among its siblings so it draws below them.

```ts
moveToBottom(): void
```

### `moveToTop`

Move the group last among its siblings so it draws above them.

```ts
moveToTop(): void
```

### `reverseDepth`

Set whether the group's children are emitted in reverse depth order.

```ts
reverseDepth(value: boolean): void
reverseDepth(options: GroupReverseDepthOptions): void
```

**Options — `GroupReverseDepthOptions`**

Set a group's reverse-depth flag.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `value` | `boolean` | yes | Whether children are emitted in reverse order. |

### `samples`

Return the sound samples directly attached to this group.

```ts
samples(): SamplesResult
```

### `setInitialState`

Update the group's initial position, scale, rotation, opacity, color, anchor or flags.

```ts
setInitialState(): SpriteState
setInitialState(additive: boolean | null): SpriteState
setInitialState(additive: boolean | null, anchor: Vector2 | null): SpriteState
setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null): SpriteState
setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null): SpriteState
setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null): SpriteState
setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null, opacity: number | null): SpriteState
setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null, opacity: number | null, position: Vector2 | null): SpriteState
setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null, opacity: number | null, position: Vector2 | null, rotation: number | null): SpriteState
setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null, opacity: number | null, position: Vector2 | null, rotation: number | null, scale: Vector2 | null): SpriteState
setInitialState(options: GroupInitialStateOptions): SpriteState
```

**Options — `GroupInitialStateOptions`**

Update a group's initial transform state.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `additive` | `boolean | null` | no | The new initial additive flag. |
| `anchor` | `Vector2 | null` | no | The new initial origin anchor offset. |
| `color` | `Color4 | null` | no | The new initial color tint. |
| `flipH` | `boolean | null` | no | The new initial horizontal-flip flag. |
| `flipV` | `boolean | null` | no | The new initial vertical-flip flag. |
| `opacity` | `number | null` | no | The new initial opacity in `0..=1`. |
| `position` | `Vector2 | null` | no | The new initial position. |
| `rotation` | `number | null` | no | The new initial rotation in radians. |
| `scale` | `Vector2 | null` | no | The new initial scale. |

### `sprites`

Return the sprites directly attached to this group.

```ts
sprites(): SpritesResult
```

### `stateAt`

Sample the group's transform state at a time.

```ts
stateAt(time: number): SpriteState
stateAt(options: GroupTimeOptions): SpriteState
```

**Options — `GroupTimeOptions`**

Sample a group's transform at a time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `timeRange`

Return the group's transform command time span.

```ts
timeRange(): TimeRangeResult
```
