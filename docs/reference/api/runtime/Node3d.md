# Node3d

The osbClient `Node3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

The updated 3D node

```ts
addChild(child: Node3dInput, node: Node3dInput): Node3dInput
addChild(options: Node3dAddChildOptions): Node3dInput
```

**Options — `Node3dAddChildOptions`**

A `Node3d.addChild` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node3dInput` | yes | The child to append. |
| `node` | `Node3dInput` | yes | The node to update. |

### `create`

An empty 3D group node

```ts
create(): Node3dInput
create(layer: OsbLayer | null): Node3dInput
create(layer: OsbLayer | null, name: string | null): Node3dInput
create(options: Node3dCreateOptions): Node3dInput
```

**Options — `Node3dCreateOptions`**

A `Node3d.create` request: an empty group node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `OsbLayer | null` | no | The `layer` value. |
| `name` | `string | null` | no | A label for debugging. |

### `timeRange`

The node's keyframed span

```ts
timeRange(node: Node3dInput): TimeRangeResult
timeRange(options: Node3dTimeRangeOptions): TimeRangeResult
```

**Options — `Node3dTimeRangeOptions`**

A `Node3d.timeRange` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node3dInput` | yes | The node to inspect. |
