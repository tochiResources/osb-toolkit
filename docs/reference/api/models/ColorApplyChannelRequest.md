> osbClient SDK type: `ColorApplyChannelOptions` ([`Color`](../core/Color.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# ColorApplyChannelRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **alpha** | **Double** | The target alpha. | [optional] [default to null] |
| **amount** | **Double** | The operation amount. | [optional] [default to null] |
| **channel** | [**Channel2d**](Channel2d.md) | The color keyframe channel. | [default to null] |
| **component** | **Integer** | The component index. | [optional] [default to null] |
| **degrees** | **Double** | The hue rotation in degrees. | [optional] [default to null] |
| **op** | [**ColorApplyOp**](ColorApplyOp.md) | The named color operation. | [default to null] |
| **other** | [**Color4**](Color4.md) | The second color for &#x60;mix&#x60;. | [optional] [default to null] |
| **space** | [**ColorSpace**](ColorSpace.md) | The color space. | [optional] [default to null] |
| **value** | **Double** | The numeric component operand applied to each channel keyframe. | [optional] [default to null] |
| **weight** | **Double** | The mixing weight. | [optional] [default to null] |



