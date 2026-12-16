# SpriteInfo
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additive** | **Boolean** | Whether the sprite starts additive. | [default to null] |
| **animation** | [**AnimationMeta**](AnimationMeta.md) | Animation metadata, or &#x60;null&#x60; for a plain sprite. | [optional] [default to null] |
| **color** | [**Color4**](Color4.md) | The sprite&#39;s initial color. | [default to null] |
| **commandSplitThreshold** | **Double** | The command split threshold for &#x60;.osb&#x60; export (&#x60;0&#x60; disables splitting). | [default to null] |
| **endTime** | **Double** | The latest command/group time, or &#x60;0&#x60; when the sprite has none. | [default to null] |
| **exclude** | **Boolean** | Whether the sprite is excluded from output. | [default to null] |
| **flipH** | **Boolean** | Whether the sprite starts horizontally flipped. | [default to null] |
| **flipV** | **Boolean** | Whether the sprite starts vertically flipped. | [default to null] |
| **index** | **Integer** | The sprite&#39;s zero-based index within its layer. | [readonly] [default to 0] |
| **layer** | **Integer** | The layer index the sprite lives on. | [default to null] |
| **loopCount** | **Integer** | The number of loop groups on the sprite. | [default to null] |
| **name** | **String** | The sprite&#39;s name (authoring metadata; empty by default). | [default to null] |
| **opacity** | **Double** | The sprite&#39;s initial opacity. | [default to null] |
| **origin** | [**OsbOrigin**](OsbOrigin.md) | The sprite anchor origin. | [default to null] |
| **position** | [**Vector2**](Vector2.md) | The sprite&#39;s initial position. | [default to null] |
| **rotation** | **Double** | The sprite&#39;s initial rotation in radians. | [default to null] |
| **scale** | [**Vector2**](Vector2.md) | The sprite&#39;s initial scale. | [default to null] |
| **sprite** | **Integer** | The sprite index within its layer. | [default to null] |
| **startTime** | **Double** | The earliest command/group time, or &#x60;0&#x60; when the sprite has none. | [default to null] |
| **texturePath** | **String** | The sprite&#39;s texture path (relative to the mapset). | [default to null] |
| **triggerCount** | **Integer** | The number of trigger groups on the sprite. | [default to null] |



