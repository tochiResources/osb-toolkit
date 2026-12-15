> osbClient SDK type: `GeneratorCameraCreateOptions` ([`OsbGenerator`](../runtime/OsbGenerator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# GeneratorCameraCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **dimension** | [**SceneKind**](SceneKind.md) | The scene dimension. | [default to null] |
| **index** | **Long** | An optional camera selection index. | [optional] [default to null] |
| **kind** | [**Camera3dKind**](Camera3dKind.md) | The 3D projection kind (ignored for 2D cameras). | [optional] [default to null] |
| **name** | **String** | An optional camera name for generator lookups. | [optional] [default to null] |



