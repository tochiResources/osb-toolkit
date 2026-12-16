# Node2d

The abstract stateless osbClient `Node2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.

```ts
static addChild(child: Node2dChild, node: Node2d): Node2dModel
static addChild(options: Node2dAddChildOptions): Node2dModel
```

**Options — `Node2dAddChildOptions`**

Append a child node, sprite or sprite group to a 2D group node and return
the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2dChild` | yes | The child node, storyboard sprite or storyboard layer/group to append. |
| `node` | `Node2d` | yes | The node to update. |

### `addChildren`

Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.

```ts
static addChildren(children: Node2dChild[], node: Node2d): Node2dModel
static addChildren(options: Node2dAddChildrenOptions): Node2dModel
```

**Options — `Node2dAddChildrenOptions`**

Append several child nodes, sprites and sprite groups to a 2D group node and
return the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `children` | `Node2dChild[]` | yes | The child nodes, storyboard sprites and storyboard layers/groups to append. |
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
