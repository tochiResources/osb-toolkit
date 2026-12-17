> osbClient SDK type: `Node3dBoundsOptions` ([`Node3d`](../runtime/Node3d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Node3dBoundsRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **bounds** | [**Box2**](Box2.md) | A custom bounds rectangle. | [optional] [default to null] |
| **object** | [**Object3d**](Object3d.md) | The 3D object to inspect. | [default to null] |
| **originOffset** | [**Vector2**](Vector2.md) | An additional origin offset. | [optional] [default to null] |
| **size** | [**Vector3**](Vector3.md) | The sprite size including depth. | [default to null] |
| **time** | **Double** | The sample time in milliseconds. | [default to null] |



