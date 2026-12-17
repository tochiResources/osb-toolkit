> osbClient SDK type: `Line2dConfigureOptions` ([`Line2d`](../runtime/Line2d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Line2dConfigureRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additive** | **Boolean** | Whether the sprite starts additive. | [optional] [default to null] |
| **anchor** | [**Vector2**](Vector2.md) | The initial anchor offset. | [optional] [default to null] |
| **bitmapSize** | **List** | The texture size used for scale conversion. | [optional] [default to null] |
| **color** | [**Color4**](Color4.md) | The initial tint color. | [optional] [default to null] |
| **commandSplitThreshold** | **Double** | The command split threshold for &#x60;.osb&#x60; export. | [optional] [default to null] |
| **dofDisabled** | **Boolean** | Whether depth-of-field processing is disabled. | [optional] [default to null] |
| **dofLevel** | **Integer** | The active depth-of-field level. | [optional] [default to null] |
| **end** | [**Channel2d**](Channel2d.md) | The line end channel. | [optional] [default to null] |
| **exclude** | **Boolean** | Whether the object is excluded from output. | [optional] [default to null] |
| **flipH** | **Boolean** | Whether the object starts horizontally flipped. | [optional] [default to null] |
| **flipV** | **Boolean** | Whether the object starts vertically flipped. | [optional] [default to null] |
| **layer** | [**OsbLayer**](OsbLayer.md) | The osu! layer assignment. | [optional] [default to null] |
| **lodDisabled** | **Boolean** | Whether level-of-detail processing is disabled. | [optional] [default to null] |
| **lodLevel** | **Integer** | The active level-of-detail level. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **object** | [**Object2d**](Object2d.md) | The 2D object to update. | [optional] [default to null] |
| **opacity** | **Double** | The initial opacity in &#x60;0..&#x3D;1&#x60;. | [optional] [default to null] |
| **origin** | [**OsbOrigin**](OsbOrigin.md) | The sprite anchor origin. | [optional] [default to null] |
| **position** | [**Vector2**](Vector2.md) | The initial position. | [optional] [default to null] |
| **rotation** | **Double** | The initial rotation in radians. | [optional] [default to null] |
| **scale** | [**Vector2**](Vector2.md) | The initial scale. | [optional] [default to null] |
| **start** | [**Channel2d**](Channel2d.md) | The line start channel. | [optional] [default to null] |
| **texturePath** | **String** | The sprite texture path. | [optional] [default to null] |
| **thickness** | [**Channel2d**](Channel2d.md) | The line thickness channel. | [optional] [default to null] |



