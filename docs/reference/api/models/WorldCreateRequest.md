> osbClient SDK type: `WorldCreateOptions` ([`World`](../runtime/World.md), [`OsbGenerator`](../runtime/OsbGenerator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# WorldCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **kind** | [**SceneKind**](SceneKind.md) | Optionally create an initial empty scene of this dimension in the world. | [optional] [default to null] |
| **name** | **String** | An optional label for the world. | [optional] [default to null] |
| **space** | [**WorldSpaceInput**](WorldSpaceInput.md) | The world space configuration. | [optional] [default to null] |



