# TimelineContextInput
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **activeDifficulty** | **String** | The selected difficulty name (&#x60;.osu&#x60; &#x60;version&#x60;) in the active mapset. | [optional] [default to null] |
| **activeMapset** | **String** | The selected mapset name. | [optional] [default to null] |
| **cameras** | [**List**](SceneCameraValue.md) | Cameras hosted by the timeline. | [optional] [default to null] |
| **endTime** | **Double** | The timeline&#39;s end time in milliseconds. | [optional] [default to null] |
| **index** | **Long** | The timeline&#39;s selection index (largest active index wins). | [optional] [default to null] |
| **mapsets** | [**List**](MapsetInput.md) | Mapsets assigned to the timeline. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **scenes** | [**List**](SceneInput.md) | Scenes hosted by the timeline. | [optional] [default to null] |
| **startTime** | **Double** | The timeline&#39;s start time in milliseconds. | [optional] [default to null] |



