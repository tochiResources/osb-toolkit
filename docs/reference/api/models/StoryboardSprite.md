# StoryboardSprite
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additive** | **Boolean** | Whether the sprite starts additive. | [default to null] |
| **anchor** | [**Vector2**](Vector2.md) | The initial origin offset in texture pixels. | [default to null] |
| **animation** | [**AnimationMeta**](AnimationMeta.md) | Animation metadata, or &#x60;null&#x60; for a plain sprite. | [optional] [default to null] |
| **color** | [**Color4**](Color4.md) | The initial color. | [default to null] |
| **commandSplitThreshold** | **Double** | The command split threshold for &#x60;.osb&#x60; export (&#x60;0&#x60; disables splitting). | [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | The sprite&#39;s top-level commands. | [default to null] |
| **exclude** | **Boolean** | Whether the sprite is excluded from output (&#x60;DiscardSprite&#x60;). | [default to null] |
| **flipH** | **Boolean** | Whether the sprite starts horizontally flipped. | [default to null] |
| **flipV** | **Boolean** | Whether the sprite starts vertically flipped. | [default to null] |
| **index** | **Integer** | The sprite&#39;s zero-based index within its layer. | [readonly] [default to 0] |
| **loops** | [**List**](StoryboardLoop.md) | The sprite&#39;s loop groups. | [default to null] |
| **name** | **String** | The sprite&#39;s name (authoring metadata; empty by default). | [default to null] |
| **opacity** | **Double** | The initial opacity. | [default to null] |
| **origin** | [**OsbOrigin**](OsbOrigin.md) | The sprite anchor origin. | [default to null] |
| **position** | [**Vector2**](Vector2.md) | The initial position. | [default to null] |
| **rotation** | **Double** | The initial rotation in radians. | [default to null] |
| **scale** | [**Vector2**](Vector2.md) | The initial scale. | [default to null] |
| **texturePath** | **String** | The sprite&#39;s texture path (relative to the mapset). | [default to null] |
| **triggers** | [**List**](StoryboardTrigger.md) | The sprite&#39;s trigger groups. | [default to null] |



