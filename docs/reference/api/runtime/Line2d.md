# Line2d

The osbClient `Line2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 2D line node referencing a line texture with optional origin and bitmap size.

```ts
create(texturePath: string): Node2dInput
create(texturePath: string, bitmapSize: number[] | null): Node2dInput
create(texturePath: string, bitmapSize: number[] | null, origin: OsbOrigin | null): Node2dInput
create(options: Line2dCreateOptions): Node2dInput
```

**Options — `Line2dCreateOptions`**

Create a 2D line node referencing a line texture with optional origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `OsbOrigin | null` | no | The line anchor origin. |
