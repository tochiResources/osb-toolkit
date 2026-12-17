> osbClient SDK type: `Sprite3dCreateOptions` ([`Scene3d`](../runtime/Scene3d.md), [`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Sprite3dCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additive** | **Boolean** | Whether the sprite composites additively. | [optional] [default to null] |
| **frameDelay** | **Double** | Optional animation frame delay in milliseconds. | [optional] [default to null] |
| **frames** | **Integer** | Optional animation frame count. | [optional] [default to null] |
| **loopType** | [**OsbLoopType**](OsbLoopType.md) | Optional animation loop mode. | [optional] [default to null] |
| **name** | **String** | An optional sprite node name for generator lookups. | [optional] [default to null] |
| **origin** | **Integer** | The 3D anchor origin id (&#x60;0..8&#x60;). | [optional] [default to null] |
| **texturePath** | **String** | The sprite texture path. | [default to null] |



