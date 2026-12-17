> osbClient SDK type: `Node3dOrientationOptions` ([`Node3d`](../runtime/Node3d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Node3dOrientationRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cubicBezier** | [**CubicBezierEasing**](CubicBezierEasing.md) | An optional cubic-bezier easing. | [optional] [default to null] |
| **easing** | [**Easing**](Easing.md) | The easing function. | [optional] [default to null] |
| **end** | [**Vector4**](Vector4.md) | The ending orientation quaternion. | [optional] [default to null] |
| **endTime** | **Double** | The command end time in milliseconds. | [optional] [default to null] |
| **lockedAxes** | [**List**](ChannelAxis.md) | The axes locked during quaternion interpolation. | [optional] [default to null] |
| **object** | [**Object3d**](Object3d.md) | The 3D object to update. | [optional] [default to null] |
| **start** | [**Vector4**](Vector4.md) | The starting orientation quaternion. | [optional] [default to null] |
| **startTime** | **Double** | The command start time in milliseconds. | [optional] [default to null] |



