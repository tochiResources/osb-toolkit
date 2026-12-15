# Core

The osbClient `Core` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `applyEasing`

The eased value

```ts
applyEasing(easing: Easing, t: number): number
applyEasing(options: ApplyEasingOptions): number
```

**Options — `ApplyEasingOptions`**

An easing evaluation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time in `0.0..=1.0`. |

### `easingValue`

The eased value (named easing or cubic-bezier)

```ts
easingValue(t: number): number
easingValue(t: number, easing: Easing | null): number
easingValue(t: number, easing: Easing | null, cubicBezier: number[] | null): number
easingValue(options: EasingValueOptions): number
```

**Options — `EasingValueOptions`**

A named-or-custom easing evaluation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `t` | `number` | yes | The normalized time in `0.0..=1.0`. |
| `easing` | `Easing | null` | no | The `easing` value. |
| `cubicBezier` | `number[] | null` | no | A CSS-style cubic-bezier's control points `[x1, y1, x2, y2]`. |

### `getOriginVector`

The anchor offset for the origin

```ts
getOriginVector(origin: OsbOrigin, width: number, height: number): Vector2
getOriginVector(options: GetOriginVectorOptions): Vector2
```

**Options — `GetOriginVectorOptions`**

The anchor offset for an origin.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `origin` | `OsbOrigin` | yes | The sprite anchor origin. |
| `width` | `number` | yes | The sprite width. |
| `height` | `number` | yes | The sprite height. |

### `inScreenBounds`

Whether the sprite's bounds intersect the screen

```ts
inScreenBounds(position: Vector2, size: Vector2, rotation: number, origin: Vector2): boolean
inScreenBounds(options: InScreenBoundsOptions): boolean
```

**Options — `InScreenBoundsOptions`**

Whether a rotated sprite's bounding box intersects the widescreen
storyboard area.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `position` | `Vector2` | yes | The sprite centre position. |
| `size` | `Vector2` | yes | The sprite size. |
| `rotation` | `number` | yes | The rotation in radians. |
| `origin` | `Vector2` | yes | The anchor offset (from `GetOriginVector`). |

### `math`

The stateless math result

```ts
math(name: string): MathResult
math(name: string, args: unknown[]): MathResult
math(options: MathOptions): MathResult
```

**Options — `MathOptions`**

A stateless math operation: a function name plus its positional arguments.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`. |
| `args` | `unknown[]` | no | The positional arguments (numbers, vectors, matrices, quaternions, ...). |

### `version`

The runtime version

```ts
version(): string
```
