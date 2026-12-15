# Sprite

The abstract runtime osbClient `Sprite` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `clearAllCommands`

Remove all commands from the sprite and report whether any were cleared.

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

Clear sprite commands matching a kind, time range or selector.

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

Append a typed sprite command such as move, scale, fade or parameter.

```ts
command(kind: string, startTime: number, endTime: number, easing: Easing): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: CubicBezierEasing | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: CubicBezierEasing | null, endValue: CommandValue | null): void
command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: CubicBezierEasing | null, endValue: CommandValue | null, startValue: CommandValue | null): void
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
| `parameter` | `ParameterType | null` | no | The parameter kind for a `parameter` command. |
| `cubicBezier` | `CubicBezierEasing | null` | no | An optional CSS-style cubic-bezier custom easing. |
| `endValue` | `CommandValue | null` | no | A typed end value (preferred over the legacy raw `end` field). |
| `startValue` | `CommandValue | null` | no | A typed start value (preferred over the legacy raw `start` field). |

### `commandStats`

Return command counts, costs, bounds and diagnostics for the sprite.

```ts
commandStats(): SpriteCommandStats
```

### `commands`

Return the sprite's top-level commands, loop groups and trigger groups.

```ts
commands(): SpriteCommandsResult
```

### `endGroup`

Close the most recent loop or trigger command group on the sprite.

```ts
endGroup(): void
```

### `inScreenBounds`

Check whether the sprite's sampled bounds intersect the screen at a time.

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
| `bounds` | `Box2 | null` | no | A custom storyboard bounds rectangle (defaults to the widescreen area). |
| `originOffset` | `Vector2 | null` | no | An additional origin offset in texture pixels. |

### `info`

Return the sprite's identifier, texture, origin and initial state.

```ts
info(): SpriteInfo
```

### `isActive`

Return whether any sprite command is active at the requested time.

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

Set whether the sprite is excluded from storyboard output.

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

Update the sprite's initial texture, origin, position, transform or flags.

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
| `color` | `Color4 | null` | no | The new initial color. |
| `commandSplitThreshold` | `number | null` | no | The new command split threshold. |
| `exclude` | `boolean | null` | no | The new excluded flag. |
| `flipH` | `boolean | null` | no | The new initial horizontal-flip flag. |
| `flipV` | `boolean | null` | no | The new initial vertical-flip flag. |
| `name` | `string | null` | no | The new sprite name. |
| `opacity` | `number | null` | no | The new initial opacity in `0..=1`. |
| `origin` | `OsbOrigin | null` | no | The new anchor origin. |
| `position` | `Vector2 | null` | no | The new initial position. |
| `rotation` | `number | null` | no | The new initial rotation in radians. |
| `scale` | `Vector2 | null` | no | The new initial scale. |
| `texturePath` | `string | null` | no | The new texture path. |

### `setName`

Set the sprite's display name.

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

Start a loop command group on the sprite with a count and start time.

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

Start a trigger command group on the sprite with a name, time span and group id.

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

Sample the sprite's position, scale, rotation, opacity, color and flags at a time.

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

Return the sprite's effective command time span.

```ts
timeRange(): TimeRangeResult
```

### `writeOsb`

Write the sprite as .osb text using optional writer settings.

```ts
writeOsb(): string
writeOsb(exportSettings: ExportSettingsInput | null): string
writeOsb(options: SpriteWriteOsbOptions): string
```

**Options — `SpriteWriteOsbOptions`**

Write one sprite to its `.osb` text form with writer settings.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `exportSettings` | `ExportSettingsInput | null` | no | Optional writer/export settings. |
