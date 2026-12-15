# Sprite3d

The osbClient `Sprite3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 3D sprite node with a texture path, origin and optional additive flag.

```ts
create(texturePath: string): Node3dInput
create(texturePath: string, additive: boolean | null): Node3dInput
create(texturePath: string, additive: boolean | null, origin: number | null): Node3dInput
create(options: Sprite3dCreateOptions): Node3dInput
```

**Options — `Sprite3dCreateOptions`**

Create a 3D sprite node with a texture path, origin and optional additive flag.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `texturePath` | `string` | yes | The sprite texture path. |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
| `origin` | `number | null` | no | The sprite anchor origin id (`0..8`). |
