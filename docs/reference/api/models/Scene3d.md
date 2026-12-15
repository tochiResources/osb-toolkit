# Scene3d
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **camera** | [**Camera3d**](Camera3d.md) | The legacy/single camera (used when &#x60;cameras&#x60; is empty). | [optional] [default to null] |
| **cameras** | [**List**](Camera3d.md) | The scene&#39;s cameras, ordered by insertion. The active camera is the one with active commands and the largest index. | [optional] [default to null] |
| **index** | **Long** | The scene&#39;s selection index. The active scene is the active scene with the largest index (the list position is used when omitted). | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **nodes** | [**List**](Node3d.md) | The root nodes. | [default to null] |
| **options** | [**BakeOptions**](BakeOptions.md) | The bake options. | [optional] [default to null] |
| **timelines** | [**List**](TimelineContext.md) | Timelines hosted by this scene. | [optional] [default to null] |



