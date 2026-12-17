> osbClient SDK type: `Node2dCreateOptions` ([`Scene2d`](../runtime/Scene2d.md), [`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Node2dCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **layer** | [**OsbLayer**](OsbLayer.md) | The target layer: an osu! layer assignment or a storyboard layer handle. | [optional] [default to null] |
| **layerHandle** | **Integer** | An existing storyboard layer handle to bind the node to. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |



