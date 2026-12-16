# OsuPlayfield

The abstract stateless osbClient `OsuPlayfield` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Constants

| Constant | Type | Value | Description |
| --- | --- | --- | --- |
| `Bottom` | `Vector2` | `{"x":320,"y":480}` | The compact playfield bottom-centre origin in storyboard pixels (320, 480). |
| `BottomCentre` | `Vector2` | `{"x":320,"y":480}` | The compact playfield bottom-centre origin in storyboard pixels (320, 480). |
| `BottomCentreWidescreen` | `Vector2` | `{"x":320,"y":480}` | The widescreen playfield bottom-centre origin in storyboard pixels (320, 480). |
| `BottomLeft` | `Vector2` | `{"x":0,"y":480}` | The compact playfield bottom-left origin in storyboard pixels (0, 480). |
| `BottomLeftWidescreen` | `Vector2` | `{"x":-107,"y":480}` | The widescreen playfield bottom-left origin in storyboard pixels (-107, 480). |
| `BottomRight` | `Vector2` | `{"x":640,"y":480}` | The compact playfield bottom-right origin in storyboard pixels (640, 480). |
| `BottomRightWidescreen` | `Vector2` | `{"x":747,"y":480}` | The widescreen playfield bottom-right origin in storyboard pixels (747, 480). |
| `BottomWidescreen` | `Vector2` | `{"x":320,"y":480}` | The widescreen playfield bottom-centre origin in storyboard pixels (320, 480). |
| `Centre` | `Vector2` | `{"x":320,"y":240}` | The storyboard centre origin (320, 240). |
| `CentreLeft` | `Vector2` | `{"x":0,"y":240}` | The compact playfield centre-left origin in storyboard pixels (0, 240). |
| `CentreLeftWidescreen` | `Vector2` | `{"x":-107,"y":240}` | The widescreen playfield centre-left origin in storyboard pixels (-107, 240). |
| `CentreRight` | `Vector2` | `{"x":640,"y":240}` | The compact playfield centre-right origin in storyboard pixels (640, 240). |
| `CentreRightWidescreen` | `Vector2` | `{"x":747,"y":240}` | The widescreen playfield centre-right origin in storyboard pixels (747, 240). |
| `CentreWidescreen` | `Vector2` | `{"x":320,"y":240}` | The widescreen storyboard centre origin (320, 240). |
| `Height` | `number` | `384` | The osu! playfield height in osu! pixels (384). |
| `HitobjectStackingOffset` | `number` | `6.4` | The stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size). |
| `ObjectRadius` | `number` | `64` | The base hit-object radius before circle-size scaling (64). |
| `PlayfieldCentre` | `Vector2` | `{"x":256,"y":192}` | The osu! playfield (editor grid) centre in playfield coordinates (256, 192). |
| `Size` | `Vector2` | `{"x":512,"y":384}` | The osu! playfield (editor grid) size in osu! pixels (512x384). |
| `StoryboardBounds` | `Box2` | `{"max":{"x":640,"y":480},"min":{"x":0,"y":0}}` | The compact storyboard bounds (0, 0) to (640, 480). |
| `StoryboardOffset` | `Vector2` | `{"x":64,"y":56}` | The offset added to playfield coordinates to produce storyboard coordinates: (64, 56). |
| `StoryboardSize` | `Vector2` | `{"x":640,"y":480}` | The compact storyboard canvas size (640x480). |
| `StoryboardWidescreenBounds` | `Box2` | `{"max":{"x":747,"y":480},"min":{"x":-107,"y":0}}` | The widescreen storyboard bounds (-107, 0) to (747, 480). |
| `StoryboardWidescreenSize` | `Vector2` | `{"x":854,"y":480}` | The widescreen storyboard canvas size (854x480). |
| `TopCentre` | `Vector2` | `{"x":320,"y":0}` | The compact playfield top-centre origin in storyboard pixels (320, 0). |
| `TopCentreWidescreen` | `Vector2` | `{"x":320,"y":0}` | The widescreen playfield top-centre origin in storyboard pixels (320, 0). |
| `TopLeft` | `Vector2` | `{"x":0,"y":0}` | The compact playfield top-left origin in storyboard pixels (0, 0). |
| `TopLeftWidescreen` | `Vector2` | `{"x":-107,"y":0}` | The widescreen playfield top-left origin in storyboard pixels (-107, 0). |
| `TopRight` | `Vector2` | `{"x":640,"y":0}` | The compact playfield top-right origin in storyboard pixels (640, 0). |
| `TopRightWidescreen` | `Vector2` | `{"x":747,"y":0}` | The widescreen playfield top-right origin in storyboard pixels (747, 0). |
| `Width` | `number` | `512` | The osu! playfield width in osu! pixels (512). |

## Methods

### `getCentre`

Return the storyboard centre (320, 240).

```ts
static getCentre(): Vector2
```

### `getHitobjectStackingOffset`

Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).

```ts
static getHitobjectStackingOffset(): number
```

### `getObjectRadius`

Return the base osu! hit-object radius before circle-size scaling (64).

```ts
static getObjectRadius(): number
```

### `getPlayfieldCentre`

Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).

```ts
static getPlayfieldCentre(): Vector2
```

### `getSize`

Return the osu! playfield (editor grid) size in osu! pixels (512x384).

```ts
static getSize(): Vector2
```

### `getStoryboardBounds`

Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).

```ts
static getStoryboardBounds(): Box2
```

### `getStoryboardOffset`

Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).

```ts
static getStoryboardOffset(): Vector2
```

### `getStoryboardSize`

Return the compact storyboard canvas size used for playfield conversion (640x480).

```ts
static getStoryboardSize(): Vector2
```

### `getStoryboardWidescreenBounds`

Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).

```ts
static getStoryboardWidescreenBounds(): Box2
```

### `getStoryboardWidescreenSize`

Return the widescreen storyboard canvas size (854x480).

```ts
static getStoryboardWidescreenSize(): Vector2
```
