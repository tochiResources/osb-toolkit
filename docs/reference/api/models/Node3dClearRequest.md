> osbClient SDK type: `Node3dClearOptions` ([`Node3d`](../runtime/Node3d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Node3dClearRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cleanCut** | **Boolean** | Whether overlapping commands are trimmed. | [optional] [default to null] |
| **fromTime** | **Double** | The range start in milliseconds. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The optional command kind to clear. | [optional] [default to null] |
| **object** | [**Object3d**](Object3d.md) | The 3D object to update. | [optional] [default to null] |
| **toTime** | **Double** | The range end in milliseconds. | [optional] [default to null] |



