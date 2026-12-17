> osbClient SDK type: `Sprite2dCreateOptions` ([`Scene2d`](../runtime/Scene2d.md), [`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Sprite2dCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additive** | **Boolean** | Whether the sprite composites additively. | [optional] [default to null] |
| **frameDelay** | **Double** | Optional animation frame delay in milliseconds. | [optional] [default to null] |
| **frames** | **Integer** | Optional animation frame count. | [optional] [default to null] |
| **loopType** | [**OsbLoopType**](OsbLoopType.md) | Optional animation loop mode. | [optional] [default to null] |
| **name** | **String** | An optional sprite node name for generator lookups. | [optional] [default to null] |
| **origin** | [**OsbOrigin**](OsbOrigin.md) | The 2D anchor origin. | [optional] [default to null] |
| **texturePath** | **String** | The sprite texture path. | [default to null] |



