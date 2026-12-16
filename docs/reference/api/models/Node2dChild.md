# Node2dChild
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
| **index** | **Integer** | The node&#39;s zero-based index among its parent&#39;s children (&#x60;0&#x60; for a root node). | [default to 0] |
| **loops** | [**List**](StoryboardLoop.md) | The sprite&#39;s loop groups. | [default to null] |
| **name** | **String** | A label for debugging. | [default to null] |
| **opacity** | **Double** | The initial opacity. | [default to null] |
| **origin** | [**OsbOrigin**](OsbOrigin.md) | The sprite anchor origin. | [default to null] |
| **position** | [**Vector2**](Vector2.md) | The initial position. | [default to null] |
| **rotation** | **Double** | The initial rotation in radians. | [default to null] |
| **scale** | [**Vector2**](Vector2.md) | The initial scale. | [default to null] |
| **texturePath** | **String** | The sprite&#39;s texture path (relative to the mapset). | [default to null] |
| **triggers** | [**List**](StoryboardTrigger.md) | The sprite&#39;s trigger groups. | [default to null] |
| **identifier** | **String** | The layer/group identifier (&#x60;\&quot;\&quot;&#x60; for an anonymous group). | [default to null] |
| **osbLayer** | [**OsbLayer**](OsbLayer.md) | The osu! layer this layer or group belongs to. | [default to null] |
| **reverseDepth** | **Boolean** | Whether the group&#39;s children are emitted in reverse order. | [default to null] |
| **samples** | [**List**](StoryboardSample.md) | The layer&#39;s sound samples. | [default to null] |
| **sprites** | [**List**](StoryboardSprite.md) | The layer&#39;s sprites, in creation order. | [default to null] |
| **children** | [**List**](Node2d.md) | Child nodes. | [optional] [default to null] |
| **inheritsColor** | **Boolean** | Whether children inherit this node&#39;s tint. | [optional] [default to null] |
| **inheritsOpacity** | **Boolean** | Whether children inherit this node&#39;s opacity. | [optional] [default to null] |
| **inheritsTransform** | **Boolean** | Whether children inherit this node&#39;s transform. | [optional] [default to null] |
| **layer** | [**OsbLayer**](OsbLayer.md) | The osu! layer this node&#39;s sprites are written to. | [optional] [default to null] |
| **line** | [**Line2d**](Line2d.md) | A line leaf; absent for other node kinds. | [optional] [default to null] |
| **mesh** | [**Mesh2d**](Mesh2d.md) | A mesh leaf; absent for other node kinds. | [optional] [default to null] |
| **sprite** | [**Sprite2d**](Sprite2d.md) | A sprite leaf; absent for a group node. | [optional] [default to null] |
| **timeline** | [**TransformTimeline2d**](TransformTimeline2d.md) | The node&#39;s per-field transform timeline. | [optional] [default to null] |
| **transform** | [**Transform2d**](Transform2d.md) | The node&#39;s static transform channels. | [optional] [default to null] |
| **triangle** | [**Triangle2d**](Triangle2d.md) | A triangle leaf; absent for other node kinds. | [optional] [default to null] |



