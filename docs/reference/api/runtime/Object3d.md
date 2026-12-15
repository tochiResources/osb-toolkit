# Object3d

The osbClient `Object3d` client. Its overloads take positional values from the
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

### `parseGltf`

The parsed mesh node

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

The parsed mesh node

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

The parsed mesh node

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

The updated 3D object state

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

The sampled 3D object state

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
