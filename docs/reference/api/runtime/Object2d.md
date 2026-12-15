# Object2d

The osbClient `Object2d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

The updated 2D node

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

### `stateAt`

The sampled 2D object state

```ts
stateAt(node: Node2dInput, time: number): Object2dState
stateAt(options: Object2dStateOptions): Object2dState
```

**Options — `Object2dStateOptions`**

A request to sample a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node2dInput` | yes | The node to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
