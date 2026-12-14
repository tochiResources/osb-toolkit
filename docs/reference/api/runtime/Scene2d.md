# Scene2d

The clean `Scene2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `generate`

```ts
generate(input: Scene2dInput): Storyboard
generate(options: Scene2dGenerateOptions): Storyboard
```

**Options — `Scene2dGenerateOptions`**

A `Scene2d.generate` request: a plain 2D scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `Scene2dInput` | yes | The 2D scene. |
