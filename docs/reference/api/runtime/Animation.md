# Animation

The abstract runtime osbClient `Animation` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `endTime`

Return the effective end time of the animation sprite in milliseconds.

```ts
endTime(): number
```

### `frameAt`

Return the frame index active at the requested time.

```ts
frameAt(time: number): FrameIndexResult
frameAt(options: SpriteTimeOptions): FrameIndexResult
```

**Options — `SpriteTimeOptions`**

A sprite handle pair plus a sample time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `info`

Return the animation sprite's initial state and frame metadata.

```ts
info(): AnimationInfo
```

### `loopDuration`

Return the duration of one complete animation loop in milliseconds.

```ts
loopDuration(): number
```

### `stateAt`

Sample the animation sprite's state at a time.

```ts
stateAt(time: number): AnimationState
stateAt(options: SpriteTimeOptions): AnimationState
```

**Options — `SpriteTimeOptions`**

A sprite handle pair plus a sample time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |

### `texturePathAt`

Return the frame-numbered texture path active at the requested time.

```ts
texturePathAt(time: number): string
texturePathAt(options: SpriteTimeOptions): string
```

**Options — `SpriteTimeOptions`**

A sprite handle pair plus a sample time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
