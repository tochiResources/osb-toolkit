# Mesh3d

The abstract stateless osbClient `Mesh3d` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

Create a 3D mesh node with optional name, texture, origin and bitmap size.

```ts
static create(): Node3dInput
static create(name: string | null): Node3dInput
static create(options: Mesh3dCreateOptions): Node3dInput
```

**Options — `Mesh3dCreateOptions`**

Create a 3D mesh node with optional name, texture, origin and bitmap size.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |
