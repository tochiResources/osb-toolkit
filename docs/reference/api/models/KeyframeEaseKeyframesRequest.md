> osbClient SDK type: `KeyframeEaseKeyframesOptions` ([`Keyframe`](../core/Keyframe.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# KeyframeEaseKeyframesRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **channel** | [**Channel2d**](Channel2d.md) | The keyframe channel to transform. | [optional] [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | A command list to transform through its keyframe channel. | [optional] [default to null] |
| **easing** | [**EasingValue**](EasingValue.md) | The easing function. | [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind for command-based transforms. | [optional] [default to null] |
| **samples** | **Integer** | The sample count. | [optional] [default to null] |



