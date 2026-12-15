# Scene2dInput
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **camera** | [**Camera2dInput**](Camera2dInput.md) | The legacy/single camera (used when &#x60;cameras&#x60; is empty). | [optional] [default to null] |
| **cameras** | [**List**](Camera2dInput.md) | The scene&#39;s cameras, ordered by insertion. The active camera is the one with active commands and the largest index. | [optional] [default to null] |
| **endTime** | **Double** | The bake end time in milliseconds. | [optional] [default to null] |
| **index** | **Long** | The scene&#39;s selection index. The active scene is the active scene with the largest index (the list position is used when omitted). | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **root** | [**Node2dInput**](Node2dInput.md) | The root node. | [optional] [default to null] |
| **startTime** | **Double** | The bake start time in milliseconds. | [optional] [default to null] |
| **timelines** | [**List**](TimelineContextInput.md) | Timelines hosted by this scene (the only valid hosts are worlds, scenes and timelines). | [optional] [default to null] |



