# Camera2d

The abstract stateless osbClient `Camera2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create an empty 2D camera value to keyframe in a scene.

```ts
static create(): Camera2dInput
```

### `stateAt`

Sample a 2D camera's position, zoom and rotation at a time.

```ts
static stateAt(camera: Camera2dInput, time: number): Camera2dState
static stateAt(options: Camera2dStateOptions): Camera2dState
```

**Options — `Camera2dStateOptions`**

A request to sample a 2D camera.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera2dInput` | yes | The camera to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
