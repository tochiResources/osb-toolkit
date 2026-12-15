> osbClient SDK type: `RenderShapesOptions` ([`ImageGen`](../libraries/ImageGen.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# RenderShapesRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **background** | [**RgbaColor**](RgbaColor.md) | The background colour (default transparent). | [optional] [default to null] |
| **height** | **Integer** | The canvas height in pixels. | [default to null] |
| **output** | **String** | The output file path (its extension selects the format). | [default to null] |
| **shapes** | [**List**](Shape.md) | The shapes to draw, in order. | [default to null] |
| **supersample** | **Integer** | Render at &#x60;n&#x60;x and downsample for anti-aliasing (default &#x60;1&#x60;). | [optional] [default to null] |
| **width** | **Integer** | The canvas width in pixels. | [default to null] |



