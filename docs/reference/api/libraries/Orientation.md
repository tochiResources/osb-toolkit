# Orientation

The abstract stateless osbClient `Orientation` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `resolve`

Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

```ts
static resolve(context: ProjectionContextInput, orientation: SpriteOrientationInput): ResolvedSpriteOutput
static resolve(options: OrientationResolveOptions): ResolvedSpriteOutput
```

**Options — `OrientationResolveOptions`**

Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `context` | `ProjectionContextInput` | yes | The projected sprite context. |
| `orientation` | `SpriteOrientationInput` | yes | The orientation algorithm. |
