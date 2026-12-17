> osbClient SDK type: `KeyframeRandomizeOptions` ([`Keyframe`](../core/Keyframe.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# KeyframeRandomizeRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **axis** | [**ChannelAxis**](ChannelAxis.md) | The channel axis. | [optional] [default to null] |
| **channel** | [**Channel2d**](Channel2d.md) | The keyframe channel to transform. | [optional] [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | A command list to transform through its keyframe channel. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind for command-based transforms. | [optional] [default to null] |
| **max** | **Double** | The randomization maximum. | [optional] [default to null] |
| **min** | **Double** | The randomization minimum. | [optional] [default to null] |
| **seed** | **Long** | The deterministic randomization seed. | [optional] [default to null] |
| **step** | **Double** | The sample step. | [optional] [default to null] |



