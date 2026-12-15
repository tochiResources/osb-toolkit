> osbClient SDK type: `EasingValueOptions` ([`Core`](../core/Core.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# EasingValueRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cubicBezier** | **List** | A CSS-style cubic-bezier&#39;s control points &#x60;[x1, y1, x2, y2]&#x60;. | [optional] [default to null] |
| **easing** | [**Easing**](Easing.md) | A named easing (used when &#x60;cubicBezier&#x60; is absent). | [optional] [default to null] |
| **t** | **Double** | The normalized time in &#x60;0.0..&#x3D;1.0&#x60;. | [default to null] |



