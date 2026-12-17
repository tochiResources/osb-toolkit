> osbClient SDK type: `EasingValueOptions` ([`Easing`](../core/Easing.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# EasingValueRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cubicBezier** | [**CubicBezierEasing**](CubicBezierEasing.md) | A CSS-style cubic-bezier easing. | [optional] [default to null] |
| **easing** | [**Easing**](Easing.md) | A named easing (used when &#x60;cubicBezier&#x60; is absent). | [optional] [default to null] |
| **t** | **Double** | The normalized time in &#x60;0.0..&#x3D;1.0&#x60;. | [default to null] |



