# Node3d

The abstract stateless osbClient `Node3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.

```ts
static addChild(child: Node3dChild, node: Node3d): Node3dModel
static addChild(options: Node3dAddChildOptions): Node3dModel
```

**Options — `Node3dAddChildOptions`**

Append a child node, sprite or sprite group to a 3D group node and return
the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node3dChild` | yes | The child node, storyboard sprite or storyboard layer/group to append. |
| `node` | `Node3d` | yes | The node to update. |

### `addChildren`

Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.

```ts
static addChildren(children: Node3dChild[], node: Node3d): Node3dModel
static addChildren(options: Node3dAddChildrenOptions): Node3dModel
```

**Options — `Node3dAddChildrenOptions`**

Append several child nodes, sprites and sprite groups to a 3D group node and
return the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `children` | `Node3dChild[]` | yes | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `node` | `Node3d` | yes | The node to update. |

### `create`

Create an empty 3D group node with an optional name and layer.

```ts
static create(): Node3dModel
static create(layer: OsbLayer | null): Node3dModel
static create(layer: OsbLayer | null, name: string | null): Node3dModel
static create(options: Node3dCreateOptions): Node3dModel
```

**Options — `Node3dCreateOptions`**

A `Node3d.create` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `Layer | OsbLayer | string | null` | no | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `name` | `string | null` | no | A label for debugging. |

### `timeRange`

Return the 3D node subtree's keyframed time span.

```ts
static timeRange(node: Node3d): TimeRangeResult
static timeRange(options: Node3dTimeRangeOptions): TimeRangeResult
```

**Options — `Node3dTimeRangeOptions`**

Return the 3D node subtree's keyframed time span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node3d` | yes | The node to inspect. |
