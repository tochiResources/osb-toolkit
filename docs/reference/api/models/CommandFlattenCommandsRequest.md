> osbClient SDK type: `CommandFlattenCommandsOptions` ([`Command`](../core/Command.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# CommandFlattenCommandsRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **commands** | [**List**](StoryboardCommand.md) | The input commands. | [default to null] |
| **kind** | [**StoryboardCommandKind**](StoryboardCommandKind.md) | A command kind filter. | [optional] [default to null] |
| **mode** | [**FlattenMode**](FlattenMode.md) | The flatten mode. | [optional] [default to null] |
| **value** | **Double** | The constant value when &#x60;mode&#x60; is &#x60;value&#x60;. | [optional] [default to null] |



