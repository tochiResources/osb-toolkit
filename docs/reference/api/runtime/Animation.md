# Animation

The clean `Animation` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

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
info(): AnimationMeta
```
