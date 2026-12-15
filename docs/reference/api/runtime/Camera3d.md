# Camera3d

The abstract stateless osbClient `Camera3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create an empty 3D camera value of the requested kind.

```ts
static create(): Camera3dInput
static create(kind: Camera3dKind | null): Camera3dInput
static create(options: Camera3dCreateOptions): Camera3dInput
```

**Options — `Camera3dCreateOptions`**

Create an empty 3D camera value of the requested kind.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `kind` | `Camera3dKind | null` | no | The camera projection (default perspective). |

### `linearizeZ`

Linearize a normalized device depth value through the camera's clip planes.

```ts
static linearizeZ(camera: Camera3dState, z: number): number
static linearizeZ(options: Camera3dLinearizeZOptions): number
```

**Options — `Camera3dLinearizeZOptions`**

Linearize a normalized device depth value through the camera's clip planes.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3dState` | yes | The sampled camera state. |
| `z` | `number` | yes | The normalized device depth. |

### `opacityAt`

Evaluate the camera's near/far distance fade opacity at a depth.

```ts
static opacityAt(camera: Camera3dState, distance: number): number
static opacityAt(options: Camera3dOpacityAtOptions): number
```

**Options — `Camera3dOpacityAtOptions`**

Evaluate the camera's near/far distance fade opacity at a depth.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3dState` | yes | The sampled camera state. |
| `distance` | `number` | yes | The projected `w` distance. |

### `stateAt`

Sample a 3D camera's projection and view state at a time.

```ts
static stateAt(camera: Camera3dInput, time: number): Camera3dState
static stateAt(options: Camera3dStateOptions): Camera3dState
```

**Options — `Camera3dStateOptions`**

A request to sample a 3D camera.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3dInput` | yes | The camera to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |

### `toScreenSpace`

Project a 3D point through the camera into screen-space x, y, depth and w.

```ts
static toScreenSpace(camera: Camera3dState, point: Vector3, transform: Matrix4): Vector4
static toScreenSpace(options: Camera3dToScreenSpaceOptions): Vector4
```

**Options — `Camera3dToScreenSpaceOptions`**

Project a 3D point through the camera into screen-space x, y, depth and w.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera3dState` | yes | The sampled camera state. |
| `point` | `Vector3` | yes | The world-space point to project. |
| `transform` | `Matrix4` | yes | The world-view-projection transform. |
