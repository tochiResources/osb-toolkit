# StoryboardLayer
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **identifier** | **String** | The layer/group identifier (&#x60;\&quot;\&quot;&#x60; for an anonymous group). | [default to null] |
| **index** | **Integer** | The layer&#39;s zero-based index in the storyboard draw order. | [readonly] [default to 0] |
| **osbLayer** | [**OsbLayer**](OsbLayer.md) | The osu! layer this layer or group belongs to. | [default to null] |
| **reverseDepth** | **Boolean** | Whether the group&#39;s children are emitted in reverse order. | [default to null] |
| **samples** | [**List**](StoryboardSample.md) | The layer&#39;s sound samples. | [default to null] |
| **sprites** | [**List**](StoryboardSprite.md) | The layer&#39;s sprites, in creation order. | [default to null] |



