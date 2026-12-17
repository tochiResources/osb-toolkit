> osbClient SDK type: `Node2dClearOptions` ([`Node2d`](../runtime/Node2d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Node2dClearRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cleanCut** | **Boolean** | Whether overlapping commands are trimmed. | [optional] [default to null] |
| **fromTime** | **Double** | The range start in milliseconds. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The optional command kind to clear. | [optional] [default to null] |
| **object** | [**Object2d**](Object2d.md) | The 2D object to update. | [optional] [default to null] |
| **toTime** | **Double** | The range end in milliseconds. | [optional] [default to null] |



