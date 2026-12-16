# Object3d

The abstract stateless osbClient `Object3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.

```ts
static addChild(child: Node3dChild, node: Node3d): Node3d
static addChild(options: Node3dAddChildOptions): Node3d
```

**Options — `Node3dAddChildOptions`**

Append a child node, sprite or sprite group to a 3D group node and return
the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `child` | `Node3dChild` | yes | The child node, storyboard sprite or storyboard layer/group to append. |
| `node` | `Node3d` | yes | The node to update. |

### `addChildren`

Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.

```ts
static addChildren(children: Node3dChild[], node: Node3d): Node3d
static addChildren(options: Node3dAddChildrenOptions): Node3d
```

**Options — `Node3dAddChildrenOptions`**

Append several child nodes, sprites and sprite groups to a 3D group node and
return the updated node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `children` | `Node3dChild[]` | yes | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `node` | `Node3d` | yes | The node to update. |

### `parseGltf`

Parse a glTF binary or text mesh into a 3D mesh node.

```ts
static parseGltf(bytes: number[]): Node3d
static parseGltf(bytes: number[], parseOptions: ObjParseOptions): Node3d
static parseGltf(options: ParseBytesOptions): Node3d
```

**Options — `ParseBytesOptions`**

A binary STL/GLB parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bytes` | `number[]` | yes | The file bytes. |
| `parseOptions` | `ObjParseOptions` | no | Parsing/material options. |

### `parseObj`

Parse Wavefront OBJ text into a 3D mesh node.

```ts
static parseObj(text: string): Node3d
static parseObj(text: string, parseOptions: ObjParseOptions): Node3d
static parseObj(options: ParseObjOptions): Node3d
```

**Options — `ParseObjOptions`**

A text-based OBJ parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The OBJ text. |
| `parseOptions` | `ObjParseOptions` | no | Parsing/material options. |

### `parseStl`

Parse binary or text STL mesh data into a 3D mesh node.

```ts
static parseStl(bytes: number[]): Node3d
static parseStl(bytes: number[], parseOptions: ObjParseOptions): Node3d
static parseStl(options: ParseBytesOptions): Node3d
```

**Options — `ParseBytesOptions`**

A binary STL/GLB parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bytes` | `number[]` | yes | The file bytes. |
| `parseOptions` | `ObjParseOptions` | no | Parsing/material options. |

### `rotationFlip`

Apply a rotation-flip operation to a sampled 3D object state.

```ts
static rotationFlip(state: Object3dState): Object3dState
static rotationFlip(state: Object3dState, flip: boolean | null): Object3dState
static rotationFlip(options: Object3dRotationFlipOptions): Object3dState
```

**Options — `Object3dRotationFlipOptions`**

An `Object3d.rotationFlip` request: optionally negates a state's rotation.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `state` | `Object3dState` | yes | The state to update. |
| `flip` | `boolean | null` | no | Whether to negate the rotation. |

### `stateAt`

Sample a 3D object node's world transform, opacity and depth state at a time.

```ts
static stateAt(node: Node3d, time: number): Object3dState
static stateAt(options: Object3dStateOptions): Object3dState
```

**Options — `Object3dStateOptions`**

A request to sample a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node3d` | yes | The node to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
