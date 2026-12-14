# Animation

The clean `Animation` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `endTime`

```ts
endTime(): number
```

### `frameAt`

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

```ts
info(): SpriteInfo
```

### `loopDuration`

```ts
loopDuration(): number
```

### `texturePathAt`

```ts
texturePathAt(time: number): string
texturePathAt(options: SpriteTimeOptions): string
```

**Options — `SpriteTimeOptions`**

A sprite handle pair plus a sample time.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `time` | `number` | yes | The sample time in milliseconds. |
