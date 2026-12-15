> osbClient SDK type: `KeyframeRepeatKeyframesOptions` ([`Keyframe`](../core/Keyframe.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# KeyframeRepeatKeyframesRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **channel** | [**Channel2d**](Channel2d.md) | The keyframe channel to transform. | [optional] [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | A command list to transform through its keyframe channel. | [optional] [default to null] |
| **count** | **Integer** | The repeat count. | [optional] [default to null] |
| **end** | **Double** | The range end time. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind for command-based transforms. | [optional] [default to null] |
| **pingPong** | **Boolean** | Whether repeats ping-pong. | [optional] [default to null] |
| **start** | **Double** | The range start time. | [optional] [default to null] |



