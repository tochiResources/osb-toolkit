# Line3d

The abstract stateless osbClient `Line3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 3D line node referencing a line texture with optional origin and bitmap size.

```ts
static create(texturePath: string): Node3dInput
static create(texturePath: string, bitmapSize: number[] | null): Node3dInput
static create(texturePath: string, bitmapSize: number[] | null, name: string | null): Node3dInput
static create(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Node3dInput
static create(options: Line3dCreateOptions): Node3dInput
```

**Options — `Line3dCreateOptions`**

Create a 3D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | An optional line node name for generator lookups. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |

### `createEx`

Create an extended 3D line node with separate cap, edge and thickness settings.

```ts
static createEx(texturePath: string): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null): Node3dInput
static createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null, startThickness: number | null): Node3dInput
static createEx(options: Line3dExCreateOptions): Node3dInput
```

**Options — `Line3dExCreateOptions`**

A `Line3d.createEx` request (extended line with separate start/end thickness).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The body texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `capOverlap` | `number | null` | no | Cap overlap distance. |
| `capSprite` | `string | null` | no | Optional cap texture path. |
| `edgeOverlap` | `number | null` | no | Minimum visible edge height. |
| `edgeSprite` | `string | null` | no | Optional edge texture path. |
| `enableEndCap` | `boolean | null` | no | Whether the end cap is enabled. |
| `enableStartCap` | `boolean | null` | no | Whether the start cap is enabled. |
| `endThickness` | `number | null` | no | Initial end thickness multiplier. |
| `orientedCaps` | `boolean | null` | no | Whether caps rotate with the line direction. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |
| `startThickness` | `number | null` | no | Initial start thickness multiplier. |
