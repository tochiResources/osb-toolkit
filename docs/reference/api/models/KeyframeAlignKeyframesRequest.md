> osbClient SDK type: `KeyframeAlignKeyframesOptions` ([`Keyframe`](../core/Keyframe.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# KeyframeAlignKeyframesRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **beat** | **Double** | The alignment beat duration. | [optional] [default to null] |
| **channel** | [**Channel2d**](Channel2d.md) | The keyframe channel to transform. | [optional] [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | A command list to transform through its keyframe channel. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind for command-based transforms. | [optional] [default to null] |
| **offset** | **Double** | The alignment offset. | [optional] [default to null] |
| **subdivision** | **Integer** | The alignment subdivision. | [optional] [default to null] |



