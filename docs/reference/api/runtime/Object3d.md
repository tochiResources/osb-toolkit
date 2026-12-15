# Object3d

The abstract stateless osbClient `Object3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child to a 3D object node and return the updated node.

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

### `parseGltf`

Parse a glTF binary or text mesh into a 3D mesh node.

```ts
static parseGltf(bytes: number[]): Node3dInput
static parseGltf(bytes: number[], parseOptions: ObjParseOptionsInput): Node3dInput
static parseGltf(options: ParseBytesOptions): Node3dInput
```

**Options — `ParseBytesOptions`**

A binary STL/GLB parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bytes` | `number[]` | yes | The file bytes. |
| `parseOptions` | `ObjParseOptionsInput` | no | Parsing/material options. |

### `parseObj`

Parse Wavefront OBJ text into a 3D mesh node.

```ts
static parseObj(text: string): Node3dInput
static parseObj(text: string, parseOptions: ObjParseOptionsInput): Node3dInput
static parseObj(options: ParseObjOptions): Node3dInput
```

**Options — `ParseObjOptions`**

A text-based OBJ parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `text` | `string` | yes | The OBJ text. |
| `parseOptions` | `ObjParseOptionsInput` | no | Parsing/material options. |

### `parseStl`

Parse binary or text STL mesh data into a 3D mesh node.

```ts
static parseStl(bytes: number[]): Node3dInput
static parseStl(bytes: number[], parseOptions: ObjParseOptionsInput): Node3dInput
static parseStl(options: ParseBytesOptions): Node3dInput
```

**Options — `ParseBytesOptions`**

A binary STL/GLB parsing request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `bytes` | `number[]` | yes | The file bytes. |
| `parseOptions` | `ObjParseOptionsInput` | no | Parsing/material options. |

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
static stateAt(node: Node3dInput, time: number): Object3dState
static stateAt(options: Object3dStateOptions): Object3dState
```

**Options — `Object3dStateOptions`**

A request to sample a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node3dInput` | yes | The node to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
