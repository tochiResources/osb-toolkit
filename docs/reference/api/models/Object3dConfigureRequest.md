> osbClient SDK type: `Object3dConfigureOptions` ([`Object3d`](../runtime/Object3d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Object3dConfigureRequest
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
| **object** | [**Object3d**](Object3d.md) | The 3D object to update. | [optional] [default to null] |



