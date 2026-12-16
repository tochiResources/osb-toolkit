# Layer

The abstract runtime osbClient `Layer` client. Obtain an instance from a `Generator` or another runtime factory; it cannot be initialized explicitly.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addIndex`

Record a depth index on the layer or group for ordering diagnostics and exports.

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

Move the layer or group to a different standard osu! layer.

```ts
changePosition(osbLayer: OsbLayer): void
changePosition(options: GroupChangePositionOptions): void
```

**Options — `GroupChangePositionOptions`**

Move a group to another osu! layer (`ChangePosition`).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `osbLayer` | `OsbLayer` | yes | The destination osu! layer. |

### `createAnimation`

Create an animation sprite on a layer or group and return its layer/sprite handle.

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

Create a nested child group under this layer or group and return its handle.

```ts
createGroup(): Group
```

### `createSample`

Create a sound sample on a layer or group and return its layer/sample handle.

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

Create a sprite on a layer or group and return its layer/sprite handle.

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

Discard the layer or group and its contents from the storyboard, returning the top-level layer count.

```ts
discard(): number
```

### `discardSprite`

Exclude a sprite from storyboard output and report whether it existed.

```ts
discardSprite(sprite: number): boolean
```

### `flush`

Flush zero-duration sprites from the layer or group and return the removed count.

```ts
flush(): number
```

### `indexes`

Return the layer or group's recorded depth indexes with their lowest and highest bounds.

```ts
indexes(): GroupIndexesResult
```

### `moveToBottom`

Move the layer or group first among its siblings so it draws below them.

```ts
moveToBottom(): void
```

### `moveToTop`

Move the layer or group last among its siblings so it draws above them.

```ts
moveToTop(): void
```

### `reverseDepth`

Set whether the layer or group emits its children in reverse depth order.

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

Return the sound samples attached to the layer or group.

```ts
samples(): SamplesResult
```

### `sprites`

Return the sprites attached to the layer or group.

```ts
sprites(): SpritesResult
```
