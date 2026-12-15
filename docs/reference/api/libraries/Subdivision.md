# Subdivision

The abstract stateless osbClient `Subdivision` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `sprite`

Subdivide a sprite into cells across a grid for rendering or spatial indexing.

```ts
static sprite(anchor: number[], bitmapSize: Vector2, context: ProjectionContextInput, projection: SpriteProjectionInput): SubdivisionResult
static sprite(options: SubdivisionOptions): SubdivisionResult
```

**Options — `SubdivisionOptions`**

Subdivide a sprite into cells across a grid for rendering or spatial indexing.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number[]` | yes | The sprite anchor in local `0..1` space. |
| `bitmapSize` | `Vector2` | yes | The source bitmap size. |
| `context` | `ProjectionContextInput` | yes | The projected sprite context. |
| `projection` | `SpriteProjectionInput` | yes | The subdivision strategy. |
