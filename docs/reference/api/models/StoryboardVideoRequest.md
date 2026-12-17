> osbClient SDK type: `StoryboardVideoOptions` ([`Media`](../libraries/Media.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# StoryboardVideoRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **audioPath** | **String** | An optional audio track to mux. | [optional] [default to null] |
| **crf** | **Integer** | The constant-rate-factor quality (&#x60;0&#x60;-&#x60;51&#x60;; lower is better). | [optional] [default to null] |
| **end** | **Double** | The end time in seconds (defaults to the storyboard&#39;s duration). | [optional] [default to null] |
| **fps** | **Double** | The frame rate (default &#x60;60&#x60;). | [optional] [default to null] |
| **height** | **Integer** | The output height in pixels. | [default to null] |
| **output** | **String** | The output video path. | [default to null] |
| **pixelFormat** | [**PixelFormat**](PixelFormat.md) | The output pixel format (default &#x60;yuv420p&#x60;). | [optional] [default to null] |
| **resolutionX** | **Double** | The storyboard playfield width (default &#x60;640&#x60;). | [optional] [default to null] |
| **resolutionY** | **Double** | The storyboard playfield height (default &#x60;480&#x60;). | [optional] [default to null] |
| **resourceDir** | **String** | The directory textures are resolved against. | [default to null] |
| **start** | **Double** | The start time in seconds. | [optional] [default to null] |
| **text** | **String** | The &#x60;.osb&#x60; storyboard text. | [default to null] |
| **width** | **Integer** | The output width in pixels. | [default to null] |



