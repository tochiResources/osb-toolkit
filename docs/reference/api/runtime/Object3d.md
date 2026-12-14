# Object3d

The clean `Object3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `addChild`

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

### `stateAt`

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
