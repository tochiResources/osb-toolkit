# Camera2d

The osbClient `Camera2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

A new 2D camera value

```ts
create(): Camera2dInput
```

### `stateAt`

The sampled 2D camera

```ts
stateAt(camera: Camera2dInput, time: number): Camera2dState
stateAt(options: Camera2dStateOptions): Camera2dState
```

**Options — `Camera2dStateOptions`**

A request to sample a 2D camera.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera2dInput` | yes | The camera to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
