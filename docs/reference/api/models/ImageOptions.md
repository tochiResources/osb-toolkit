# ImageOptions
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **bevel** | [**ImageBevel**](ImageBevel.md) | Apply an inner bevel to the alpha edges. | [optional] [default to null] |
| **blur** | **Double** | Gaussian blur sigma. | [optional] [default to null] |
| **brightness** | **Double** | Brightness in &#x60;-1.0..&#x3D;1.0&#x60;. | [optional] [default to null] |
| **contrast** | **Double** | Contrast in &#x60;-1.0..&#x3D;1.0&#x60;. | [optional] [default to null] |
| **crop** | [**ImageCrop**](ImageCrop.md) | Crop to a rectangle. | [optional] [default to null] |
| **dilate** | **Integer** | Morphological dilation radius. | [optional] [default to null] |
| **dropShadow** | [**ImageDropShadow**](ImageDropShadow.md) | Draw a drop shadow behind the image. | [optional] [default to null] |
| **edge** | **Boolean** | Apply a Sobel edge filter. | [optional] [default to null] |
| **erode** | **Integer** | Morphological erosion radius. | [optional] [default to null] |
| **flipHorizontal** | **Boolean** | Mirror horizontally. | [optional] [default to null] |
| **flipVertical** | **Boolean** | Mirror vertically. | [optional] [default to null] |
| **gamma** | **Double** | Gamma adjustment (&#x60;&gt;1&#x60; darkens, &#x60;&lt;1&#x60; lightens). | [optional] [default to null] |
| **glow** | [**ImageGlow**](ImageGlow.md) | Draw a glow behind the image. | [optional] [default to null] |
| **gradientMap** | [**ImageGradientMap**](ImageGradientMap.md) | Remap luminance between two colours. | [optional] [default to null] |
| **grayscale** | **Boolean** | Convert to grayscale. | [optional] [default to null] |
| **invert** | **Boolean** | Invert the colours. | [optional] [default to null] |
| **median** | **Integer** | Median-filter radius in pixels. | [optional] [default to null] |
| **noise** | **Double** | Deterministic monochrome noise amount in &#x60;0.0..&#x3D;1.0&#x60;. | [optional] [default to null] |
| **outline** | [**ImageOutline**](ImageOutline.md) | Draw an outline behind the image. | [optional] [default to null] |
| **pattern** | [**ImagePattern**](ImagePattern.md) | Overlay a repeating pattern. | [optional] [default to null] |
| **pixelate** | **Integer** | Pixelate block size. | [optional] [default to null] |
| **posterize** | **Integer** | Posterize levels per channel. | [optional] [default to null] |
| **resizeHeight** | **Integer** | Resize to this height (the width is derived when omitted). | [optional] [default to null] |
| **resizeWidth** | **Integer** | Resize to this width (the height is derived when omitted). | [optional] [default to null] |
| **rotate** | **Double** | Rotate by degrees (rounded to a multiple of 90). | [optional] [default to null] |
| **sharpen** | **Double** | Unsharp-mask sigma. | [optional] [default to null] |
| **threshold** | **Double** | Luma threshold in &#x60;0.0..&#x3D;1.0&#x60; (black/white output). | [optional] [default to null] |



