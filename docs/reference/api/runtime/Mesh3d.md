# Mesh3d

The osbClient `Mesh3d` client. Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `create`

A new 3D mesh node

```ts
create(): Node3dInput
create(name: string | null): Node3dInput
create(options: Mesh3dCreateOptions): Node3dInput
```

**Options — `Mesh3dCreateOptions`**

A `Mesh3d.create` request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `name` | `string | null` | no | A label for debugging. |
