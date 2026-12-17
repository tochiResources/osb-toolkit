> osbClient SDK type: `Node2dCommandOptions` ([`Node2d`](../runtime/Node2d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Node2dCommandRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cubicBezier** | [**CubicBezierEasing**](CubicBezierEasing.md) | An optional cubic-bezier easing. | [optional] [default to null] |
| **easing** | [**Easing**](Easing.md) | The easing function. | [optional] [default to null] |
| **end** | [**CommandValue**](CommandValue.md) | The command&#39;s end value payload. | [optional] [default to null] |
| **endTime** | **Double** | The command end time in milliseconds. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind. | [optional] [default to null] |
| **object** | [**Object2d**](Object2d.md) | The 2D object to update. | [optional] [default to null] |
| **parameter** | [**ParameterType**](ParameterType.md) | The parameter kind for a parameter command. | [optional] [default to null] |
| **start** | [**CommandValue**](CommandValue.md) | The command&#39;s start value payload. | [optional] [default to null] |
| **startTime** | **Double** | The command start time in milliseconds. | [optional] [default to null] |



