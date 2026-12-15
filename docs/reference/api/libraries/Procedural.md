# Procedural

The abstract stateless osbClient `Procedural` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `generate`

Generate procedural sprite resources and return the manifest of written files.

```ts
static generate(anchor: number[], bitmapSize: Vector2, context: ProjectionContextInput, outDir: string, projection: SpriteProjectionInput, sourcePath: string): SpriteManifestResult
static generate(options: SpriteGenerateOptions): SpriteManifestResult
```

**Options — `SpriteGenerateOptions`**

Generate procedural sprite resources and return the manifest of written files.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `anchor` | `number[]` | yes | The sprite anchor in local `0..1` space. |
| `bitmapSize` | `Vector2` | yes | The source bitmap size. |
| `context` | `ProjectionContextInput` | yes | The projected sprite context. |
| `outDir` | `string` | yes | The output directory. |
| `projection` | `SpriteProjectionInput` | yes | The subdivision strategy. |
| `sourcePath` | `string` | yes | The source sprite path. |
