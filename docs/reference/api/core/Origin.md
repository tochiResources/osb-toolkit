# Origin

The osbClient `Origin` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `call`

The origin helper result

```ts
call(name: string): unknown
call(name: string, input: unknown): unknown
call(options: HelperOptions): unknown
```

**Options — `HelperOptions`**

A motion-graphics helper call: a helper `name` plus its input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string` | yes | The helper name, e.g. `flatten`, `orbit`, `selectCommands`. |
| `input` | `unknown` | no | The helper's input (a keyframe channel, a command list, or its parameters). |

### `getOriginVector`

The Origin.getOriginVector helper result

```ts
getOriginVector(): unknown
getOriginVector(anchor: Vector3 | null): unknown
getOriginVector(anchor: Vector3 | null, height: number | null): unknown
getOriginVector(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null): unknown
getOriginVector(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null): unknown
getOriginVector(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null): unknown
getOriginVector(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null): unknown
getOriginVector(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null, size: Vector2 | null): unknown
getOriginVector(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null, size: Vector2 | null, width: number | null): unknown
getOriginVector(options: OriginHelperOptions): unknown
```

**Options — `OriginHelperOptions`**

An origin helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `Vector3 | null` | no | The `anchor` value. |
| `height` | `number | null` | no | The image height. |
| `origin` | `OsbOrigin | null` | no | The `origin` value. |
| `originOffset` | `Vector2 | null` | no | The `originOffset` value. |
| `position` | `Vector2 | null` | no | The `position` value. |
| `rotation` | `number | null` | no | The rotation in radians for inScreenBounds. |
| `size` | `Vector2 | null` | no | The `size` value. |
| `width` | `number | null` | no | The image width. |

### `inScreenBounds`

The Origin.inScreenBounds helper result

```ts
inScreenBounds(): unknown
inScreenBounds(anchor: Vector3 | null): unknown
inScreenBounds(anchor: Vector3 | null, height: number | null): unknown
inScreenBounds(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null): unknown
inScreenBounds(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null): unknown
inScreenBounds(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null): unknown
inScreenBounds(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null): unknown
inScreenBounds(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null, size: Vector2 | null): unknown
inScreenBounds(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null, size: Vector2 | null, width: number | null): unknown
inScreenBounds(options: OriginHelperOptions): unknown
```

**Options — `OriginHelperOptions`**

An origin helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `Vector3 | null` | no | The `anchor` value. |
| `height` | `number | null` | no | The image height. |
| `origin` | `OsbOrigin | null` | no | The `origin` value. |
| `originOffset` | `Vector2 | null` | no | The `originOffset` value. |
| `position` | `Vector2 | null` | no | The `position` value. |
| `rotation` | `number | null` | no | The rotation in radians for inScreenBounds. |
| `size` | `Vector2 | null` | no | The `size` value. |
| `width` | `number | null` | no | The image width. |

### `resolveAnchor`

The Origin.resolveAnchor helper result

```ts
resolveAnchor(): unknown
resolveAnchor(anchor: Vector3 | null): unknown
resolveAnchor(anchor: Vector3 | null, height: number | null): unknown
resolveAnchor(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null): unknown
resolveAnchor(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null): unknown
resolveAnchor(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null): unknown
resolveAnchor(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null): unknown
resolveAnchor(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null, size: Vector2 | null): unknown
resolveAnchor(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null, size: Vector2 | null, width: number | null): unknown
resolveAnchor(options: OriginHelperOptions): unknown
```

**Options — `OriginHelperOptions`**

An origin helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `Vector3 | null` | no | The `anchor` value. |
| `height` | `number | null` | no | The image height. |
| `origin` | `OsbOrigin | null` | no | The `origin` value. |
| `originOffset` | `Vector2 | null` | no | The `originOffset` value. |
| `position` | `Vector2 | null` | no | The `position` value. |
| `rotation` | `number | null` | no | The rotation in radians for inScreenBounds. |
| `size` | `Vector2 | null` | no | The `size` value. |
| `width` | `number | null` | no | The image width. |

### `resolveAnchor3d`

The Origin.resolveAnchor3d helper result

```ts
resolveAnchor3d(): unknown
resolveAnchor3d(anchor: Vector3 | null): unknown
resolveAnchor3d(anchor: Vector3 | null, height: number | null): unknown
resolveAnchor3d(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null): unknown
resolveAnchor3d(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null): unknown
resolveAnchor3d(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null): unknown
resolveAnchor3d(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null): unknown
resolveAnchor3d(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null, size: Vector2 | null): unknown
resolveAnchor3d(anchor: Vector3 | null, height: number | null, origin: OsbOrigin | null, originOffset: Vector2 | null, position: Vector2 | null, rotation: number | null, size: Vector2 | null, width: number | null): unknown
resolveAnchor3d(options: OriginHelperOptions): unknown
```

**Options — `OriginHelperOptions`**

An origin helper's typed input.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `Vector3 | null` | no | The `anchor` value. |
| `height` | `number | null` | no | The image height. |
| `origin` | `OsbOrigin | null` | no | The `origin` value. |
| `originOffset` | `Vector2 | null` | no | The `originOffset` value. |
| `position` | `Vector2 | null` | no | The `position` value. |
| `rotation` | `number | null` | no | The rotation in radians for inScreenBounds. |
| `size` | `Vector2 | null` | no | The `size` value. |
| `width` | `number | null` | no | The image width. |
