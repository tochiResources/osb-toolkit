> osbClient SDK type: `CommandOptions` ([`Sprite`](../runtime/Sprite.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# CommandRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cubicBezier** | [**CubicBezierEasing**](CubicBezierEasing.md) | An optional CSS-style cubic-bezier custom easing. | [optional] [default to null] |
| **easing** | [**Easing**](Easing.md) | The easing function. | [default to null] |
| **end** | [**CommandValue**](CommandValue.md) | The typed end value (scalar, point, color or parameter). | [optional] [default to null] |
| **endTime** | **Double** | The command end time in milliseconds. | [default to null] |
| **kind** | [**CommandRequestKind**](CommandRequestKind.md) | The command kind. | [default to null] |
| **layer** | **Integer** | The layer handle. | [default to null] |
| **parameter** | [**ParameterType**](ParameterType.md) | The parameter kind for a &#x60;parameter&#x60; command. | [optional] [default to null] |
| **sprite** | **Integer** | The sprite handle. | [default to null] |
| **start** | [**CommandValue**](CommandValue.md) | The typed start value (scalar, point, color or parameter). | [optional] [default to null] |
| **startTime** | **Double** | The command start time in milliseconds. | [default to null] |



