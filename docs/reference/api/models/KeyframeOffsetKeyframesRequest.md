> osbClient SDK type: `KeyframeOffsetKeyframesOptions` ([`Keyframe`](../core/Keyframe.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# KeyframeOffsetKeyframesRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **channel** | [**Channel2d**](Channel2d.md) | The keyframe channel to transform. | [optional] [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | A command list to transform through its keyframe channel. | [optional] [default to null] |
| **delta** | **Double** | The offset delta. | [optional] [default to null] |
| **deltaChannel** | [**Channel2d**](Channel2d.md) | A delta channel for offsetting. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind for command-based transforms. | [optional] [default to null] |



