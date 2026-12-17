> osbClient SDK type: `ExtractFramesOptions` ([`Media`](../libraries/Media.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# ExtractFramesRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **count** | **Integer** | The maximum number of frames to extract. | [optional] [default to null] |
| **end** | **Double** | The end time in seconds (exclusive). | [optional] [default to null] |
| **fps** | **Double** | The sampling rate (frames per second); defaults to the source rate. | [optional] [default to null] |
| **height** | **Integer** | Scale frames to this height. | [optional] [default to null] |
| **input** | **String** | The input media path. | [default to null] |
| **outputDir** | **String** | The directory to write frames into. | [default to null] |
| **pixelFormat** | [**PixelFormat**](PixelFormat.md) | The output pixel format (default &#x60;png&#x60; for frames). | [optional] [default to null] |
| **start** | **Double** | The start time in seconds. | [optional] [default to null] |
| **width** | **Integer** | Scale frames to this width. | [optional] [default to null] |



