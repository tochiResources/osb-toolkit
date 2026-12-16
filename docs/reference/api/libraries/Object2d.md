# Object2d

The abstract stateless osbClient `Object2d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.

```ts
static addChild(child: Node2dChild, node: Node2d): Node2d
static addChild(options: Node2dAddChildOptions): Node2d
```

**Options — `Node2dAddChildOptions`**

Append a child node, sprite or sprite group to a 2D group node and return
the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node2dChild` | yes | The child node, storyboard sprite or storyboard layer/group to append. |
| `node` | `Node2d` | yes | The node to update. |

### `addChildren`

Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.

```ts
static addChildren(children: Node2dChild[], node: Node2d): Node2d
static addChildren(options: Node2dAddChildrenOptions): Node2d
```

**Options — `Node2dAddChildrenOptions`**

Append several child nodes, sprites and sprite groups to a 2D group node and
return the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `children` | `Node2dChild[]` | yes | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `node` | `Node2d` | yes | The node to update. |

### `stateAt`

Sample a 2D object node's transform, opacity and color state at a time.

```ts
static stateAt(node: Node2d, time: number): Object2dState
static stateAt(options: Object2dStateOptions): Object2dState
```

**Options — `Object2dStateOptions`**

A request to sample a 2D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node2d` | yes | The node to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
