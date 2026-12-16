# Line2d

The abstract stateless osbClient `Line2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 2D line node referencing a line texture with optional origin and bitmap size.

```ts
static create(texturePath: string): Node2d
static create(texturePath: string, bitmapSize: number[] | null): Node2d
static create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Node2d
static create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null, name: string | null): Node2d
static create(options: Line2dCreateOptions): Node2d
```

**Options — `Line2dCreateOptions`**

Create a 2D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The line anchor origin. |
| `name` | `string | null` | no | An optional line node name for generator lookups. |
