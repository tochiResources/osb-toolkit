# Node2d
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **children** | [**List**](Node2d.md) | Child nodes. | [optional] [default to null] |
| **index** | **Integer** | The node&#39;s zero-based index among its parent&#39;s children (&#x60;0&#x60; for a root node). | [readonly] [default to 0] |
| **inheritsColor** | **Boolean** | Whether children inherit this node&#39;s tint. | [optional] [default to null] |
| **inheritsOpacity** | **Boolean** | Whether children inherit this node&#39;s opacity. | [optional] [default to null] |
| **inheritsTransform** | **Boolean** | Whether children inherit this node&#39;s transform. | [optional] [default to null] |
| **layer** | [**OsbLayer**](OsbLayer.md) | The osu! layer this node&#39;s sprites are written to. | [optional] [default to null] |
| **line** | [**Line2d**](Line2d.md) | A line leaf; absent for other node kinds. | [optional] [default to null] |
| **mesh** | [**Mesh2d**](Mesh2d.md) | A mesh leaf; absent for other node kinds. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **sprite** | [**Sprite2d**](Sprite2d.md) | A sprite leaf; absent for a group node. | [optional] [default to null] |
| **timeline** | [**TransformTimeline2d**](TransformTimeline2d.md) | The node&#39;s per-field transform timeline. | [optional] [default to null] |
| **transform** | [**Transform2d**](Transform2d.md) | The node&#39;s static transform channels. | [optional] [default to null] |
| **triangle** | [**Triangle2d**](Triangle2d.md) | A triangle leaf; absent for other node kinds. | [optional] [default to null] |



