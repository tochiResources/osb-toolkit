# Line3d

The clean `Line3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

```ts
create(texturePath: string): Node3dInput
create(texturePath: string, bitmapSize: number[] | null): Node3dInput
create(texturePath: string, bitmapSize: number[] | null, origin: number | null): Node3dInput
create(options: Line3dCreateOptions): Node3dInput
```

**Options — `Line3dCreateOptions`**

A `Line3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The line texture path. |
| `bitmapSize` | `number[] | null` | no | The texture size used for scale conversion. |
| `origin` | `number | null` | no | The line anchor origin id (`0..8`). |
