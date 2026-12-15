> osbClient SDK type: `TimelineContextAssignMapsetOptions` ([`TimelineContext`](../runtime/TimelineContext.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# TimelineContextAssignMapsetRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **mapset** | [**MapsetInput**](MapsetInput.md) | The mapset to assign (replaces a same-named mapset). | [default to null] |
| **select** | **Boolean** | Whether to select the newly assigned mapset (default &#x60;true&#x60;). | [optional] [default to null] |
| **timeline** | [**TimelineContextInput**](TimelineContextInput.md) | The timeline to update. | [default to null] |



