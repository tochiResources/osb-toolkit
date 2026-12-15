# Node2d

The osbClient `Node2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node to a 2D group node and return the updated node.

```ts
addChild(child: Node2dInput, node: Node2dInput): Node2dInput
addChild(options: Node2dAddChildOptions): Node2dInput
```

**Options — `Node2dAddChildOptions`**

Append a child node to a 2D group node and return the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2dInput` | yes | The child to append. |
| `node` | `Node2dInput` | yes | The node to update. |

### `create`

Create an empty 2D group node with an optional name and layer.

```ts
create(): Node2dInput
create(layer: OsbLayer | null): Node2dInput
create(layer: OsbLayer | null, name: string | null): Node2dInput
create(options: Node2dCreateOptions): Node2dInput
```

**Options — `Node2dCreateOptions`**

Create an empty 2D group node with an optional name and layer.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `OsbLayer | null` | no | The osu! layer this node writes to. |
| `name` | `string | null` | no | A label for debugging. |

### `timeRange`

Return the 2D node subtree's keyframed time span.

```ts
timeRange(node: Node2dInput): TimeRangeResult
timeRange(options: Node2dTimeRangeOptions): TimeRangeResult
```

**Options — `Node2dTimeRangeOptions`**

Return the 2D node subtree's keyframed time span.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node2dInput` | yes | The node to inspect. |
