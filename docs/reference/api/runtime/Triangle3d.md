# Triangle3d

The abstract stateless osbClient `Triangle3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 3D triangle node with optional texture, origin and bitmap size.

```ts
static create(texturePath: string): Node3dInput
static create(texturePath: string, bitmapSize: number[] | null): Node3dInput
static create(texturePath: string, bitmapSize: number[] | null, name: string | null): Node3dInput
static create(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Node3dInput
static create(options: Triangle3dCreateOptions): Node3dInput
```

**Options — `Triangle3dCreateOptions`**

Create a 3D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | An optional triangle node name for generator lookups. |
| `origin` | `number | null` | no | The triangle anchor origin id (`0..8`). |
