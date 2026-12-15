# Node3d

The abstract stateless osbClient `Node3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node to a 3D group node and return the updated node.

```ts
static addChild(child: Node3dInput, node: Node3dInput): Node3dInput
static addChild(options: Node3dAddChildOptions): Node3dInput
```

**Options — `Node3dAddChildOptions`**

Append a child node to a 3D group node and return the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node3dInput` | yes | The child to append. |
| `node` | `Node3dInput` | yes | The node to update. |

### `create`

Create an empty 3D group node with an optional name and layer.

```ts
static create(): Node3dInput
static create(layer: OsbLayer | null): Node3dInput
static create(layer: OsbLayer | null, name: string | null): Node3dInput
static create(options: Node3dCreateOptions): Node3dInput
```

**Options — `Node3dCreateOptions`**

A `Node3d.create` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `OsbLayer | null` | no | The osu! layer this node writes to. |
| `name` | `string | null` | no | A label for debugging. |

### `timeRange`

Return the 3D node subtree's keyframed time span.

```ts
static timeRange(node: Node3dInput): TimeRangeResult
static timeRange(options: Node3dTimeRangeOptions): TimeRangeResult
```

**Options — `Node3dTimeRangeOptions`**

Return the 3D node subtree's keyframed time span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node3dInput` | yes | The node to inspect. |
