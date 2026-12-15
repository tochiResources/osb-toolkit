# Orientation

The osbClient `Orientation` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `resolve`

The resolved screen rotation and scale

```ts
resolve(context: ProjectionContextInput, orientation: SpriteOrientationInput): ResolvedSpriteOutput
resolve(options: OrientationResolveOptions): ResolvedSpriteOutput
```

**Options — `OrientationResolveOptions`**

An `Orientation.resolve` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `context` | `ProjectionContextInput` | yes | The projected sprite context. |
| `orientation` | `SpriteOrientationInput` | yes | The orientation algorithm. |
