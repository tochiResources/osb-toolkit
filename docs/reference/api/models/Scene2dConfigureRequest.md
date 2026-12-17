> osbClient SDK type: `Scene2dConfigureOptions` ([`Scene2d`](../runtime/Scene2d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Scene2dConfigureRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **commandSplitThreshold** | **Double** | The command split threshold for &#x60;.osb&#x60; export. | [optional] [default to null] |
| **dofDisabled** | **Boolean** | Whether depth-of-field processing is disabled. | [optional] [default to null] |
| **dofLevel** | **Integer** | The active depth-of-field level. | [optional] [default to null] |
| **exclude** | **Boolean** | Whether the object is excluded from output. | [optional] [default to null] |
| **layer** | [**OsbLayer**](OsbLayer.md) | The osu! layer assignment. | [optional] [default to null] |
| **lodDisabled** | **Boolean** | Whether level-of-detail processing is disabled. | [optional] [default to null] |
| **lodLevel** | **Integer** | The active level-of-detail level. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **scene** | [**Scene2d**](Scene2d.md) | The 2D scene to update. | [optional] [default to null] |



