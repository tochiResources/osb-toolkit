# Scene3d

The clean `Scene3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `generate`

```ts
generate(input: Scene3dInput): BakedStoryboard
generate(options: Scene3dGenerateOptions): BakedStoryboard
```

**Options — `Scene3dGenerateOptions`**

A `Scene3d.generate` request: a plain 3D scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `Scene3dInput` | yes | The 3D scene. |
