> osbClient SDK type: `KeyframeFlattenOptions` ([`Keyframe`](../core/Keyframe.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# KeyframeFlattenRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **axis** | [**ChannelAxis**](ChannelAxis.md) | The channel axis. | [optional] [default to null] |
| **channel** | [**Channel2d**](Channel2d.md) | The keyframe channel to transform. | [optional] [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | A command list to transform through its keyframe channel. | [optional] [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | The command kind for command-based transforms. | [optional] [default to null] |
| **mode** | [**FlattenMode**](FlattenMode.md) | The flatten mode. | [optional] [default to null] |
| **value** | **Double** | The constant value when &#x60;mode&#x60; is &#x60;value&#x60;. | [optional] [default to null] |



