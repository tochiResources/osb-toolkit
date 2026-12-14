# Node2d

The clean `Node2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

```ts
addChild(child: Node2dInput, node: Node2dInput): Node2dInput
addChild(options: Node2dAddChildOptions): Node2dInput
```

**Options — `Node2dAddChildOptions`**

A `Node2d.addChild` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2dInput` | yes | The child to append. |
| `node` | `Node2dInput` | yes | The node to update. |

### `create`

```ts
create(): Node2dInput
create(layer: OsbLayer | null): Node2dInput
create(layer: OsbLayer | null, name: string | null): Node2dInput
create(options: Node2dCreateOptions): Node2dInput
```

**Options — `Node2dCreateOptions`**

A `Node2d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `layer` | `OsbLayer | null` | no | The osu! layer this node writes to. |
| `name` | `string | null` | no | A label for debugging. |

### `timeRange`

```ts
timeRange(node: Node2dInput): TimeRangeResult
timeRange(options: Node2dTimeRangeOptions): TimeRangeResult
```

**Options — `Node2dTimeRangeOptions`**

A `Node2d.timeRange` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node2dInput` | yes | The node to inspect. |
