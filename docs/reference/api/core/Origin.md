# Origin

The abstract stateless osbClient `Origin` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `call`

Dispatch a raw origin helper by name.

```ts
static call(name: string): unknown
static call(name: string, input: unknown): unknown
static call(options: HelperOptions): unknown
```

**Options — `HelperOptions`**

A motion-graphics helper call: a helper `name` plus its input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The helper name, e.g. `flatten`, `orbit`, `selectCommands`. |
| `input` | `unknown` | no | The helper's input (a keyframe channel, a command list, or its parameters). |

### `getOriginVector`

Return an anchor origin's offset vector for an image size.

```ts
static getOriginVector(height: number, origin: OsbOrigin, width: number): Vector2
static getOriginVector(options: OriginGetOriginVectorOptions): Vector2
```

**Options — `OriginGetOriginVectorOptions`**

Return an anchor origin's offset vector for an image size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `height` | `number` | yes | The image height. |
| `origin` | `OsbOrigin` | yes | The anchor origin. |
| `width` | `number` | yes | The image width. |

### `inScreenBounds`

Check whether a rotated sprite's bounds intersect the screen.

```ts
static inScreenBounds(origin: Vector2, position: Vector2, rotation: number, size: Vector2): boolean
static inScreenBounds(options: OriginInScreenBoundsOptions): boolean
```

**Options — `OriginInScreenBoundsOptions`**

Check whether a rotated sprite's bounds intersect the screen.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `origin` | `Vector2` | yes | The resolved origin offset. |
| `position` | `Vector2` | yes | The sprite centre. |
| `rotation` | `number` | yes | The rotation in radians. |
| `size` | `Vector2` | yes | The sprite size. |

### `resolveAnchor`

Resolve a 2D anchor point relative to an image size and origin.

```ts
static resolveAnchor(anchor: Vector2, height: number, origin: OsbOrigin, width: number): Vector2
static resolveAnchor(options: OriginResolveAnchorOptions): Vector2
```

**Options — `OriginResolveAnchorOptions`**

Resolve a 2D anchor point relative to an image size and origin.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `Vector2` | yes | The anchor offset in texture pixels. |
| `height` | `number` | yes | The image height. |
| `origin` | `OsbOrigin` | yes | The anchor origin. |
| `width` | `number` | yes | The image width. |

### `resolveAnchor3d`

Resolve a 3D anchor point relative to an image size and origin.

```ts
static resolveAnchor3d(anchor: Vector3, height: number, origin: OsbOrigin, width: number): Vector3
static resolveAnchor3d(options: OriginResolveAnchor3dOptions): Vector3
```

**Options — `OriginResolveAnchor3dOptions`**

Resolve a 3D anchor point relative to an image size and origin.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `Vector3` | yes | The anchor offset in texture pixels. |
| `height` | `number` | yes | The image height. |
| `origin` | `OsbOrigin` | yes | The anchor origin. |
| `width` | `number` | yes | The image width. |
