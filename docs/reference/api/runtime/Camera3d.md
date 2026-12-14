# Camera3d

The clean `Camera3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

```ts
create(): Camera3dInput
create(kind: Camera3dKind | null): Camera3dInput
create(options: Camera3dCreateOptions): Camera3dInput
```

**Options — `Camera3dCreateOptions`**

A `Camera3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `Camera3dKind | null` | no | The camera projection (default perspective). |

### `stateAt`

```ts
stateAt(camera: Camera3dInput, time: number): Camera3dState
stateAt(options: Camera3dStateOptions): Camera3dState
```

**Options — `Camera3dStateOptions`**

A request to sample a 3D camera.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3dInput` | yes | The camera to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
