# Camera3d

The osbClient `Camera3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

A new 3D camera value

```ts
create(): Camera3dInput
create(kind: Camera3dKind | null): Camera3dInput
create(options: Camera3dCreateOptions): Camera3dInput
```

**Options — `Camera3dCreateOptions`**

A `Camera3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `Camera3dKind | null` | no | The `kind` value. |

### `linearizeZ`

The linearized depth

```ts
linearizeZ(camera: Camera3dState, z: number): number
linearizeZ(options: Camera3dLinearizeZOptions): number
```

**Options — `Camera3dLinearizeZOptions`**

A `Camera3d.linearizeZ` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3dState` | yes | The sampled camera state. |
| `z` | `number` | yes | The normalized device depth. |

### `opacityAt`

The distance fade opacity

```ts
opacityAt(camera: Camera3dState, distance: number): number
opacityAt(options: Camera3dOpacityAtOptions): number
```

**Options — `Camera3dOpacityAtOptions`**

A `Camera3d.opacityAt` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3dState` | yes | The sampled camera state. |
| `distance` | `number` | yes | The projected `w` distance. |

### `stateAt`

The sampled 3D camera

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

### `toScreenSpace`

The projected screen-space point `(x, y, depth, w)`

```ts
toScreenSpace(camera: Camera3dState, point: Vector3, transform: Matrix4): Vector4
toScreenSpace(options: Camera3dToScreenSpaceOptions): Vector4
```

**Options — `Camera3dToScreenSpaceOptions`**

A `Camera3d.toScreenSpace` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3dState` | yes | The sampled camera state. |
| `point` | `Vector3` | yes | The world-space point to project. |
| `transform` | `Matrix4` | yes | The world-view-projection transform. |
