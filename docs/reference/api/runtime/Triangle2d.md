# Triangle2d

The abstract stateless osbClient `Triangle2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 2D triangle node with optional texture, origin and bitmap size.

```ts
static create(texturePath: string): Node2d
static create(texturePath: string, bitmapSize: number[] | null): Node2d
static create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Node2d
static create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Node2d
static create(options: Triangle2dCreateOptions): Node2d
```

**Options — `Triangle2dCreateOptions`**

Create a 2D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The triangle anchor origin. |
| `name` | `string | null` | no | An optional triangle node name for generator lookups. |
