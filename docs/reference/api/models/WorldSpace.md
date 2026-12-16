# WorldSpace
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **dofFocus** | **Double** | Default depth-of-field focus distance in world units. | [optional] [default to null] |
| **dofMaxBlur** | **Double** | Default depth-of-field maximum blur radius in pixels. | [optional] [default to null] |
| **dofRange** | **Double** | Default depth-of-field sharp-band half-width in world units. | [optional] [default to null] |
| **farClip** | **Double** | Default camera far clip plane in world units. A resolved world space always covers every hosted camera&#39;s far clip range, so it is never narrower than a camera&#39;s far clip. | [optional] [default to null] |
| **lodDistances** | **List** | Explicit LOD distance thresholds in world units (ascending). | [optional] [default to null] |
| **nearClip** | **Double** | Default camera near clip plane in world units. A resolved world space always covers every hosted camera&#39;s near clip range, so it is never narrower than a camera&#39;s near clip. | [optional] [default to null] |
| **scale** | **Double** | The uniform world/scene scale factor (default &#x60;20&#x60;; clamped to &#x60;10..&#x3D;50&#x60;). | [optional] [default to null] |
| **size** | [**Vector3**](Vector3.md) | An explicit world extent &#x60;[x, y, z]&#x60;; overrides &#x60;scale&#x60; when present and has no upper bound (the derived default scale is the only clamped value). | [optional] [default to null] |



