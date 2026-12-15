# Orientation

The osbClient `Orientation` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `resolve`

Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

```ts
resolve(context: ProjectionContextInput, orientation: SpriteOrientationInput): ResolvedSpriteOutput
resolve(options: OrientationResolveOptions): ResolvedSpriteOutput
```

**Options — `OrientationResolveOptions`**

Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `context` | `ProjectionContextInput` | yes | The projected sprite context. |
| `orientation` | `SpriteOrientationInput` | yes | The orientation algorithm. |
