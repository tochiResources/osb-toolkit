> osbClient SDK type: `GeneratorSpriteCreateOptions` ([`OsbGenerator`](../runtime/OsbGenerator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# GeneratorSpriteCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additive** | **Boolean** | Whether the sprite composites additively. | [optional] [default to null] |
| **dimension** | [**SceneKind**](SceneKind.md) | The scene dimension. | [default to null] |
| **name** | **String** | An optional sprite node name for generator lookups. | [optional] [default to null] |
| **origin** | [**OsbOrigin**](OsbOrigin.md) | The 2D anchor origin (used for &#x60;scene2d&#x60;). | [optional] [default to null] |
| **origin3d** | **Integer** | The 3D anchor origin id (used for &#x60;scene3d&#x60;). | [optional] [default to null] |
| **texturePath** | **String** | The sprite texture path. | [default to null] |



