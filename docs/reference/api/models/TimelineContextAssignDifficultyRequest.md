> osbClient SDK type: `TimelineContextAssignDifficultyOptions` ([`TimelineContext`](../runtime/TimelineContext.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# TimelineContextAssignDifficultyRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **beatmap** | [**Beatmap**](Beatmap.md) | The &#x60;.osu&#x60; beatmap to assign as a difficulty. | [default to null] |
| **mapset** | **String** | The target mapset name (defaults to the active mapset). | [optional] [default to null] |
| **select** | **Boolean** | Whether to select the newly assigned difficulty (default &#x60;true&#x60;). | [optional] [default to null] |
| **timeline** | [**TimelineContextInput**](TimelineContextInput.md) | The timeline to update. | [default to null] |



