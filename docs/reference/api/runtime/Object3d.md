# Object3d

The osbClient `Object3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

Append a child to a 3D object node and return the updated node.

```ts
addChild(child: Node3dInput, node: Node3dInput): Node3dInput
addChild(options: Node3dAddChildOptions): Node3dInput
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
parseGltf(bytes: number[]): Node3dInput
parseGltf(bytes: number[], parseOptions: ObjParseOptionsInput): Node3dInput
parseGltf(options: ParseBytesOptions): Node3dInput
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
parseObj(text: string): Node3dInput
parseObj(text: string, parseOptions: ObjParseOptionsInput): Node3dInput
parseObj(options: ParseObjOptions): Node3dInput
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
parseStl(bytes: number[]): Node3dInput
parseStl(bytes: number[], parseOptions: ObjParseOptionsInput): Node3dInput
parseStl(options: ParseBytesOptions): Node3dInput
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
rotationFlip(state: Object3dState): Object3dState
rotationFlip(state: Object3dState, flip: boolean | null): Object3dState
rotationFlip(options: Object3dRotationFlipOptions): Object3dState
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
stateAt(node: Node3dInput, time: number): Object3dState
stateAt(options: Object3dStateOptions): Object3dState
```

**Options — `Object3dStateOptions`**

A request to sample a 3D node.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `node` | `Node3dInput` | yes | The node to sample. |
| `time` | `number` | yes | The sample time in milliseconds. |
