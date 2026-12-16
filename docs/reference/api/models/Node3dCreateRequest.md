> osbClient SDK type: `Node3dCreateOptions` ([`Node3d`](../libraries/Node3d.md), [`Scene3d`](../libraries/Scene3d.md), [`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Node3dCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **layer** | [**OsbLayer**](OsbLayer.md) | The target layer: an osu! layer assignment or a storyboard layer handle. | [optional] [default to null] |
| **layerHandle** | **Integer** | An existing storyboard layer handle to bind the node to. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |



