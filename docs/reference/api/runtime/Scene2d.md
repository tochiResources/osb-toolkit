# Scene2d

The abstract stateless osbClient `Scene2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `activeCamera`

Select a 2D scene's active camera: the active-command camera with the largest index.

```ts
static activeCamera(scene: Scene2d): ActiveItemResult
static activeCamera(scene: Scene2d, time: number | null): ActiveItemResult
static activeCamera(options: Scene2dActiveCameraOptions): ActiveItemResult
```

**Options — `Scene2dActiveCameraOptions`**

Wire request for `Scene2d.activeCamera` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene2d` | yes | The scene to inspect. |
| `time` | `number | null` | no | The query time in milliseconds (any time when omitted). |

### `addCamera`

Add a 2D camera node to a scene and return the updated scene.

```ts
static addCamera(camera: Camera2d, scene: Scene2d): Scene2dModel
static addCamera(options: Scene2dAddCameraOptions): Scene2dModel
```

**Options — `Scene2dAddCameraOptions`**

Wire request for `Scene2d.addCamera` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `camera` | `Camera2d` | yes | The camera to add. |
| `scene` | `Scene2d` | yes | The scene to update. |

### `addChild`

Append a child node to a 2D scene and return the updated scene.

```ts
static addChild(child: Node2d, scene: Scene2d): Scene2dModel
static addChild(options: Scene2dAddChildOptions): Scene2dModel
```

**Options — `Scene2dAddChildOptions`**

A `Scene2d.addChild` request: append a node to a scene's root.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2d` | yes | The node to append. |
| `scene` | `Scene2d` | yes | The scene to update. |

### `addTimeline`

Add a timeline context to a 2D scene and return the updated scene.

```ts
static addTimeline(scene: Scene2d, timeline: TimelineContext): Scene2dModel
static addTimeline(options: Scene2dAddTimelineOptions): Scene2dModel
```

**Options — `Scene2dAddTimelineOptions`**

Wire request for `Scene2d.addTimeline` with its payload fields.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene2d` | yes | The scene to update. |
| `timeline` | `TimelineContext` | yes | The timeline to add. |

### `createCamera`

Create an empty 2D camera value for a 2D scene.

```ts
static createCamera(): Camera2d
```

### `createNode`

Create a 2D group node for a scene with an optional layer and name.

```ts
static createNode(): Node2d
static createNode(layer: OsbLayer | null): Node2d
static createNode(layer: OsbLayer | null, name: string | null): Node2d
static createNode(options: Scene2dCreateNodeOptions): Node2d
```

**Options — `Scene2dCreateNodeOptions`**

A `Scene2d.createNode` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `OsbLayer | null` | no | The osu! layer this node writes to. |
| `name` | `string | null` | no | A label for debugging. |

### `generate`

Bake a 2D scene of animated nodes into a storyboard model.

```ts
static generate(input: Scene2d): Storyboard
static generate(options: Scene2dGenerateOptions): Storyboard
```

**Options — `Scene2dGenerateOptions`**

A `Scene2d.generate` request: a plain 2D scene.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `Scene2d` | yes | The 2D scene. |

### `timeRange`

Return the 2D scene's keyframed time span.

```ts
static timeRange(scene: Scene2d): Scene2dTimeRangeResult
static timeRange(options: Scene2dTimeRangeOptions): Scene2dTimeRangeResult
```

**Options — `Scene2dTimeRangeOptions`**

A `Scene2d.timeRange` request: read a scene's keyframed span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `scene` | `Scene2d` | yes | The scene to inspect. |
