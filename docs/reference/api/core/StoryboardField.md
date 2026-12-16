# StoryboardField

The abstract stateless osbClient `StoryboardField` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Constants

| Constant | Type | Value | Description |
| --- | --- | --- | --- |
| `BoundsCompact` | `Box2` | `{"max":{"x":640,"y":480},"min":{"x":0,"y":0}}` | The compact storyboard bounds (0, 0) to (640, 480). |
| `BoundsWidescreen` | `Box2` | `{"max":{"x":747,"y":480},"min":{"x":-107,"y":0}}` | The widescreen storyboard bounds (-107, 0) to (747, 480). |
| `Centre` | `Vector2` | `{"x":320,"y":240}` | The storyboard canvas centre (320, 240). |
| `Height` | `number` | `480` | The storyboard height in pixels (480) for both aspect ratios. |
| `OffsetWidescreen` | `number` | `107` | The horizontal widescreen margin on each side of the compact canvas (107). |
| `SizeCompact` | `Vector2` | `{"x":640,"y":480}` | The compact 4:3 storyboard canvas size (640x480), the default generator resolution. |
| `SizeWidescreen` | `Vector2` | `{"x":854,"y":480}` | The widescreen 16:9 storyboard canvas size (854x480). |
| `WidthCompact` | `number` | `640` | The compact 4:3 storyboard width in pixels (640). |
| `WidthWidescreen` | `number` | `854` | The widescreen 16:9 storyboard width in pixels (854). |

## Methods

### `getBoundsCompact`

Return the compact storyboard bounds (0, 0) to (640, 480).

```ts
static getBoundsCompact(): Box2
```

### `getBoundsWidescreen`

Return the widescreen storyboard bounds (-107, 0) to (747, 480).

```ts
static getBoundsWidescreen(): Box2
```

### `getSizeCompact`

Return the compact 4:3 storyboard canvas size (640x480).

```ts
static getSizeCompact(): Vector2
```

### `getSizeWidescreen`

Return the widescreen 16:9 storyboard canvas size (854x480).

```ts
static getSizeWidescreen(): Vector2
```
