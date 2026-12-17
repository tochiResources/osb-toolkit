> osbClient SDK type: `Node3dCommandOptions` ([`Node3d`](../runtime/Node3d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Node3dCommandRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cubicBezier** | [**CubicBezierEasing**](CubicBezierEasing.md) | An optional cubic-bezier easing. | [optional] [default to null] |
| **easing** | [**Easing**](Easing.md) | The easing function. | [optional] [default to null] |
| **end** | [**CommandValue**](CommandValue.md) | The command&#39;s end value payload. | [optional] [default to null] |
| **endTime** | **Double** | The command end time in milliseconds. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind. | [optional] [default to null] |
| **object** | [**Object3d**](Object3d.md) | The 3D object to update. | [optional] [default to null] |
| **parameter** | [**ParameterType**](ParameterType.md) | The parameter kind for a parameter command. | [optional] [default to null] |
| **start** | [**CommandValue**](CommandValue.md) | The command&#39;s start value payload. | [optional] [default to null] |
| **startTime** | **Double** | The command start time in milliseconds. | [optional] [default to null] |



