# Mesh2d

The abstract stateless osbClient `Mesh2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 2D mesh node with optional texture, origin and bitmap size.

```ts
static create(): Node2dInput
static create(bitmapSize: number[] | null): Node2dInput
static create(bitmapSize: number[] | null, name: string | null): Node2dInput
static create(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null): Node2dInput
static create(bitmapSize: number[] | null, name: string | null, origin: OsbOrigin | null, texturePath: string | null): Node2dInput
static create(options: Mesh2dCreateOptions): Node2dInput
```

**Options — `Mesh2dCreateOptions`**

Create a 2D mesh node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `name` | `string | null` | no | A label for debugging. |
| `origin` | `OsbOrigin | null` | no | The texture anchor origin. |
| `texturePath` | `string | null` | no | The default texture path. |
