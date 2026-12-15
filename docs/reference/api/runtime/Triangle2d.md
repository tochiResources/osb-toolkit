# Triangle2d

The osbClient `Triangle2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 2D triangle node with optional texture, origin and bitmap size.

```ts
create(texturePath: string): Node2dInput
create(texturePath: string, bitmapSize: number[] | null): Node2dInput
create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Node2dInput
create(options: Triangle2dCreateOptions): Node2dInput
```

**Options — `Triangle2dCreateOptions`**

Create a 2D triangle node with optional texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The triangle texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The triangle anchor origin. |
