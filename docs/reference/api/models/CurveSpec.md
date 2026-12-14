# CurveSpec
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **degree** | **Integer** | The B-spline/NURBS degree (default &#x60;3&#x60;, clamped to &#x60;points - 1&#x60;). | [optional] [default to null] |
| **kind** | [**CurveKind**](CurveKind.md) | The curve family. | [default to null] |
| **points** | [**List**](Vector2.md) | The control points. | [default to null] |
| **weights** | **List** | Per-point weights for a NURBS (uniform weights when omitted). | [optional] [default to null] |



