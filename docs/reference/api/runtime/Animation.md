# Animation

The osbClient `Animation` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `endTime`

The animation's effective end time in milliseconds

```ts
endTime(): number
```

### `frameAt`

The active animation frame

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

The animation sprite's initial state and animation metadata

```ts
info(): SpriteInfo
```

### `loopDuration`

The duration of one animation loop in milliseconds

```ts
loopDuration(): number
```

### `texturePathAt`

The frame-numbered texture path at the time

```ts
texturePathAt(time: number): string
texturePathAt(options: SpriteTimeOptions): string
```

**Options — `SpriteTimeOptions`**

A sprite handle pair plus a sample time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
