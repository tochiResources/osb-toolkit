> osbClient SDK type: `RuntimeObjectLookupOptions` ([`Scene2d`](../runtime/Scene2d.md), [`Scene3d`](../runtime/Scene3d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# RuntimeObjectLookupRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **index** | **Integer** | The object index to look up. | [optional] [default to null] |
| **name** | **String** | The object name to look up. | [optional] [default to null] |
| **scene** | [**Scene2d**](Scene2d.md) | The target scene, when looking inside a scene value. | [optional] [default to null] |
| **scene3d** | [**Scene3d**](Scene3d.md) | The target 3D scene, when looking inside a scene value. | [optional] [default to null] |



