> osbClient SDK type: `GeneratorAssignDifficultyOptions` ([`OsbGenerator`](../runtime/OsbGenerator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# GeneratorAssignDifficultyRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **beatmap** | [**Beatmap**](Beatmap.md) | The &#x60;.osu&#x60; beatmap difficulty to assign. | [default to null] |
| **mapset** | **String** | The target mapset name (defaults to the active mapset). | [optional] [default to null] |
| **select** | **Boolean** | Whether to activate the difficulty (default &#x60;true&#x60;). | [optional] [default to null] |
| **timeline** | **Integer** | The target timeline index (defaults to the active timeline). | [optional] [default to null] |



