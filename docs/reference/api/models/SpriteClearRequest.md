> osbClient SDK type: `SpriteClearOptions` ([`Sprite`](../runtime/Sprite.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# SpriteClearRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **cleanCut** | **Boolean** | Split/trim overlapping commands at the cut boundaries (default &#x60;true&#x60;). | [optional] [default to null] |
| **fromTime** | **Double** | The range start in milliseconds (unbounded when omitted). | [optional] [default to null] |
| **layer** | **Integer** | The layer handle. | [default to null] |
| **sprite** | **Integer** | The sprite handle. | [default to null] |
| **toTime** | **Double** | The range end in milliseconds (unbounded when omitted). | [optional] [default to null] |



