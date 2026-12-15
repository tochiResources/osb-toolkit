# Core

The abstract stateless osbClient `Core` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `applyEasing`

Evaluate a named easing function at a normalized time in 0..1.

```ts
static applyEasing(easing: Easing, t: number): number
static applyEasing(options: ApplyEasingOptions): number
```

**Options — `ApplyEasingOptions`**

An easing evaluation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `easing` | `Easing` | yes | The easing function. |
| `t` | `number` | yes | The normalized time in `0.0..=1.0`. |

### `easingValue`

Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.

```ts
static easingValue(t: number): number
static easingValue(t: number, easing: Easing | null): number
static easingValue(t: number, easing: Easing | null, cubicBezier: CubicBezierEasing | null): number
static easingValue(options: EasingValueOptions): number
```

**Options — `EasingValueOptions`**

A named-or-custom easing evaluation request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `t` | `number` | yes | The normalized time in `0.0..=1.0`. |
| `easing` | `Easing | null` | no | A named easing (used when `cubicBezier` is absent). |
| `cubicBezier` | `CubicBezierEasing | null` | no | A CSS-style cubic-bezier easing. |

### `getOriginVector`

Return the anchor offset vector for an osu! origin at the given image size.

```ts
static getOriginVector(origin: OsbOrigin, width: number, height: number): Vector2
static getOriginVector(options: GetOriginVectorOptions): Vector2
```

**Options — `GetOriginVectorOptions`**

The anchor offset for an origin.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `origin` | `OsbOrigin` | yes | The sprite anchor origin. |
| `width` | `number` | yes | The sprite width. |
| `height` | `number` | yes | The sprite height. |

### `inScreenBounds`

Check whether a rotated sprite's bounds intersect the screen.

```ts
static inScreenBounds(position: Vector2, size: Vector2, rotation: number, origin: Vector2): boolean
static inScreenBounds(options: InScreenBoundsOptions): boolean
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

Evaluate a scalar or vector math operation through the stateless math surface.

```ts
static math(name: string): MathResult
static math(name: string, args: unknown[]): MathResult
static math(options: MathOptions): MathResult
```

**Options — `MathOptions`**

A stateless math operation: a function name plus its positional arguments.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`. |
| `args` | `unknown[]` | no | The positional arguments (numbers, vectors, matrices, quaternions, ...). |

### `version`

Return the native osbTK engine version string.

```ts
static version(): string
```
