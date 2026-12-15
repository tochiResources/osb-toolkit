# Sprite

The osbClient `Sprite` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `clearAllCommands`

Whether any commands were cleared

```ts
clearAllCommands(): boolean
clearAllCommands(cleanCut: boolean | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null): boolean
clearAllCommands(cleanCut: boolean | null, fromTime: number | null, toTime: number | null): boolean
clearAllCommands(options: SpriteClearOptions): boolean
```

**Options — `SpriteClearOptions`**

Clear all commands on a sprite, optionally within a time range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `cleanCut` | `boolean | null` | no | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` | `number | null` | no | The range start in milliseconds (unbounded when omitted). |
| `toTime` | `number | null` | no | The range end in milliseconds (unbounded when omitted). |

### `clearCommands`

Whether any commands were cleared

```ts
clearCommands(kind: StoryboardCommandKind): boolean
clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null): boolean
clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null, fromTime: number | null): boolean
clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null, fromTime: number | null, toTime: number | null): boolean
clearCommands(options: SpriteClearCommandsOptions): boolean
```

**Options — `SpriteClearCommandsOptions`**

Clear commands of one kind on a sprite, optionally within a time range.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `StoryboardCommandKind` | yes | The command kind to clear. |
| `cleanCut` | `boolean | null` | no | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` | `number | null` | no | The range start in milliseconds (unbounded when omitted). |
| `toTime` | `number | null` | no | The range end in milliseconds (unbounded when omitted). |

### `command`

Acknowledged

```ts
command(kind: string, startTime: number, endTime: number, easing: Easing): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: number[] | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: number[] | null, endValue: CommandValue | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: number[] | null, endValue: CommandValue | null, startValue: CommandValue | null): void
command(options: CommandOptions): void
```

**Options — `CommandOptions`**

A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4`
depending on `kind`.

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
| `parameter` | `ParameterType | null` | no | The `parameter` value. |
| `cubicBezier` | `number[] | null` | no | An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`. |
| `endValue` | `CommandValue | null` | no | The `endValue` value. |
| `startValue` | `CommandValue | null` | no | The `startValue` value. |

### `commandStats`

The sprite's command counts, costs, bounds and diagnostics

```ts
commandStats(): SpriteCommandStats
```

### `commands`

The sprite's commands, loops and triggers

```ts
commands(): SpriteCommandsResult
```

### `endGroup`

Acknowledged

```ts
endGroup(): void
```

### `inScreenBounds`

Whether the sprite's sampled bounds intersect the screen

```ts
inScreenBounds(size: Vector2, time: number): boolean
inScreenBounds(size: Vector2, time: number, bounds: Box2 | null): boolean
inScreenBounds(size: Vector2, time: number, bounds: Box2 | null, originOffset: Vector2 | null): boolean
inScreenBounds(options: SpriteBoundsOptions): boolean
```

**Options — `SpriteBoundsOptions`**

An instance screen-bounds query.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `size` | `Vector2` | yes | The sprite's bitmap size in pixels. |
| `time` | `number` | yes | The sample time in milliseconds. |
| `bounds` | `Box2 | null` | no | The `bounds` value. |
| `originOffset` | `Vector2 | null` | no | The `originOffset` value. |

### `info`

The sprite's initial state

```ts
info(): SpriteInfo
```

### `isActive`

Whether any command is active at the time

```ts
isActive(time: number): boolean
isActive(options: SpriteTimeOptions): boolean
```

**Options — `SpriteTimeOptions`**

A sprite handle pair plus a sample time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `setExclude`

Acknowledged

```ts
setExclude(exclude: boolean): void
setExclude(options: SpriteExcludeOptions): void
```

**Options — `SpriteExcludeOptions`**

Set a sprite's excluded flag.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `exclude` | `boolean` | yes | Whether the sprite is excluded from output. |

### `setInitialState`

The updated sprite state

```ts
setInitialState(): SpriteInfo
setInitialState(additive: boolean | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null, position: Vector2 | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null, position: Vector2 | null, rotation: number | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null, position: Vector2 | null, rotation: number | null, scale: Vector2 | null): SpriteInfo
setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null, position: Vector2 | null, rotation: number | null, scale: Vector2 | null, texturePath: string | null): SpriteInfo
setInitialState(options: SpriteInitialStateOptions): SpriteInfo
```

**Options — `SpriteInitialStateOptions`**

Update a sprite's initial state, name or exclusion flag.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `additive` | `boolean | null` | no | The new initial additive flag. |
| `color` | `Color4 | null` | no | The `color` value. |
| `commandSplitThreshold` | `number | null` | no | The new command split threshold. |
| `exclude` | `boolean | null` | no | The new excluded flag. |
| `flipH` | `boolean | null` | no | The new initial horizontal-flip flag. |
| `flipV` | `boolean | null` | no | The new initial vertical-flip flag. |
| `name` | `string | null` | no | The new sprite name. |
| `opacity` | `number | null` | no | The new initial opacity in `0..=1`. |
| `origin` | `OsbOrigin | null` | no | The `origin` value. |
| `position` | `Vector2 | null` | no | The `position` value. |
| `rotation` | `number | null` | no | The new initial rotation in radians. |
| `scale` | `Vector2 | null` | no | The `scale` value. |
| `texturePath` | `string | null` | no | The new texture path. |

### `setName`

Acknowledged

```ts
setName(name: string): void
setName(options: SpriteNameOptions): void
```

**Options — `SpriteNameOptions`**

Set a sprite's name.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The new sprite name. |

### `startLoopGroup`

Acknowledged

```ts
startLoopGroup(startTime: number, count: number): void
startLoopGroup(options: StartLoopGroupOptions): void
```

**Options — `StartLoopGroupOptions`**

Start a loop group.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `startTime` | `number` | yes | The loop start time in milliseconds. |
| `count` | `number` | yes | The number of iterations. |

### `startTriggerGroup`

Acknowledged

```ts
startTriggerGroup(name: string, startTime: number, endTime: number, group: number): void
startTriggerGroup(options: StartTriggerGroupOptions): void
```

**Options — `StartTriggerGroupOptions`**

Start a trigger group.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The trigger name (matches a hit object). |
| `startTime` | `number` | yes | The trigger start time in milliseconds. |
| `endTime` | `number` | yes | The trigger end time in milliseconds. |
| `group` | `number` | yes | The trigger group index. |

### `stateAt`

The sampled sprite state

```ts
stateAt(time: number): SpriteState
stateAt(options: SpriteTimeOptions): SpriteState
```

**Options — `SpriteTimeOptions`**

A sprite handle pair plus a sample time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `timeRange`

The sprite's command time span

```ts
timeRange(): TimeRangeResult
```

### `writeOsb`

The sprite's `.osb` text

```ts
writeOsb(): string
writeOsb(exportSettings: ExportSettingsInput | null): string
writeOsb(options: SpriteWriteOsbOptions): string
```

**Options — `SpriteWriteOsbOptions`**

Write one sprite to its `.osb` text form with writer settings.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `exportSettings` | `ExportSettingsInput | null` | no | The `exportSettings` value. |
