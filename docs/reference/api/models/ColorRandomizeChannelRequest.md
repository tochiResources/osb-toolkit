> osbClient SDK type: `ColorRandomizeChannelOptions` ([`Color`](../core/Color.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# ColorRandomizeChannelRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **channel** | [**Channel2d**](Channel2d.md) | The color keyframe channel. | [default to null] |
| **max** | [**Vector4**](Vector4.md) | The maximum component offset. | [optional] [default to null] |
| **min** | [**Vector4**](Vector4.md) | The minimum component offset. | [optional] [default to null] |
| **seed** | **Long** | The deterministic randomization seed. | [optional] [default to null] |
| **space** | [**ColorSpace**](ColorSpace.md) | The color space (default &#x60;rgb&#x60;). | [optional] [default to null] |



