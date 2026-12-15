# Sprite2d

The osbClient `Sprite2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 2D sprite node with a texture path, origin and optional position.

```ts
create(origin: OsbOrigin, texturePath: string): Node2dInput
create(origin: OsbOrigin, texturePath: string, additive: boolean | null): Node2dInput
create(options: Scene2dCreateSpriteOptions): Node2dInput
```

**Options — `Scene2dCreateSpriteOptions`**

A `Scene2d.createSprite` request: a sprite leaf.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `origin` | `OsbOrigin` | yes | The sprite anchor origin. |
| `texturePath` | `string` | yes | The texture path (relative to the mapset). |
| `additive` | `boolean | null` | no | Whether the sprite composites additively. |
