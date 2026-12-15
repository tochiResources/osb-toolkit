> osbClient SDK type: `ColorOptions` ([`Color`](../core/Color.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# ColorRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **alpha** | **Double** | The target alpha. | [optional] [default to null] |
| **amount** | **Double** | The operation amount/weight. | [optional] [default to null] |
| **channel** | [**oas_any_type_not_mapped**](.md) | A color keyframe channel. | [optional] [default to null] |
| **color** | [**Color4**](Color4.md) | The input color. | [optional] [default to null] |
| **component** | **Integer** | The component index for setComponent. | [optional] [default to null] |
| **count** | **Integer** | The gradient channel sample count. | [optional] [default to null] |
| **degrees** | **Double** | The hue rotation in degrees. | [optional] [default to null] |
| **delta** | [**oas_any_type_not_mapped**](.md) | A vec4 delta for offset/offsetChannel/randomize. | [optional] [default to null] |
| **end** | **Double** | The gradient channel range end. | [optional] [default to null] |
| **factor** | [**oas_any_type_not_mapped**](.md) | A vec4 factor for scale/scaleChannel. | [optional] [default to null] |
| **max** | [**oas_any_type_not_mapped**](.md) | The maximum vec4 for randomize. | [optional] [default to null] |
| **min** | [**oas_any_type_not_mapped**](.md) | The minimum vec4 for randomize. | [optional] [default to null] |
| **op** | **String** | The named color operation for &#x60;apply&#x60;/&#x60;applyChannel&#x60;. | [optional] [default to null] |
| **other** | [**Color4**](Color4.md) | The second color for mixing. | [optional] [default to null] |
| **repeat** | **Boolean** | Whether gradients repeat. | [optional] [default to null] |
| **seed** | **Long** | The randomization seed. | [optional] [default to null] |
| **space** | **String** | The color space (&#x60;rgb&#x60;, &#x60;hsl&#x60;, &#x60;hsv&#x60;, &#x60;oklab&#x60;). | [optional] [default to null] |
| **start** | **Double** | The gradient channel range start. | [optional] [default to null] |
| **stops** | [**List**](ColorStopInput.md) | Gradient stops. | [optional] [default to null] |
| **t** | **Double** | The gradient sample time. | [optional] [default to null] |
| **value** | [**oas_any_type_not_mapped**](.md) | A numeric value (setComponent/fromSpace vector). | [optional] [default to null] |
| **weight** | **Double** | The mixing/tint weight. | [optional] [default to null] |



