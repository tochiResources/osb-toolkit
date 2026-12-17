> osbClient SDK type: `ColorApplyOptions` ([`Color`](../core/Color.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# ColorApplyRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **alpha** | **Double** | The target alpha. | [optional] [default to null] |
| **amount** | **Double** | The operation amount. | [optional] [default to null] |
| **color** | [**Color4**](Color4.md) | The input color. | [default to null] |
| **component** | **Integer** | The component index. | [optional] [default to null] |
| **degrees** | **Double** | The hue rotation in degrees. | [optional] [default to null] |
| **op** | [**ColorApplyOp**](ColorApplyOp.md) | The named color operation. | [default to null] |
| **other** | [**Color4**](Color4.md) | The second color for &#x60;mix&#x60;. | [optional] [default to null] |
| **space** | [**ColorSpace**](ColorSpace.md) | The color space. | [optional] [default to null] |
| **value** | **Double** | The numeric component operand for the color operation. | [optional] [default to null] |
| **weight** | **Double** | The mixing weight. | [optional] [default to null] |



