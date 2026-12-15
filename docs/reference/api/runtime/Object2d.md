# Object2d

The abstract stateless osbClient `Object2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child to a 2D object node and return the updated node.

```ts
static addChild(child: Node2dInput, node: Node2dInput): Node2dInput
static addChild(options: Node2dAddChildOptions): Node2dInput
```

**Options — `Node2dAddChildOptions`**

Append a child node to a 2D group node and return the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2dInput` | yes | The child to append. |
| `node` | `Node2dInput` | yes | The node to update. |

### `stateAt`

Sample a 2D object node's transform, opacity and color state at a time.

```ts
static stateAt(node: Node2dInput, time: number): Object2dState
static stateAt(options: Object2dStateOptions): Object2dState
```

**Options — `Object2dStateOptions`**

A request to sample a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node2dInput` | yes | The node to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
