# Node2d

The abstract stateless osbClient `Node2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node to a 2D group node and return the updated node.

```ts
static addChild(child: Node2d, node: Node2d): Node2dModel
static addChild(options: Node2dAddChildOptions): Node2dModel
```

**Options — `Node2dAddChildOptions`**

Append a child node to a 2D group node and return the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2d` | yes | The child to append. |
| `node` | `Node2d` | yes | The node to update. |

### `create`

Create an empty 2D group node with an optional name and layer.

```ts
static create(): Node2dModel
static create(layer: OsbLayer | null): Node2dModel
static create(layer: OsbLayer | null, name: string | null): Node2dModel
static create(options: Node2dCreateOptions): Node2dModel
```

**Options — `Node2dCreateOptions`**

Create an empty 2D group node with an optional name and layer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `timeRange`

Return the 2D node subtree's keyframed time span.

```ts
static timeRange(node: Node2d): TimeRangeResult
static timeRange(options: Node2dTimeRangeOptions): TimeRangeResult
```

**Options — `Node2dTimeRangeOptions`**

Return the 2D node subtree's keyframed time span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node2d` | yes | The node to inspect. |
