# Mesh2dInfo
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **children** | [**List**](Object2dInfo.md) | The child objects. | [optional] [default to null] |
| **commandSplitThreshold** | **Double** | The command split threshold for &#x60;.osb&#x60; export (&#x60;0&#x60; disables splitting). | [optional] [default to null] |
| **dofDisabled** | **Boolean** | Whether depth-of-field processing is disabled for this object. | [optional] [default to null] |
| **exclude** | **Boolean** | Whether the object is excluded from output. | [optional] [default to null] |
| **index** | **Integer** | The object&#39;s zero-based index among its siblings. | [default to 0] |
| **layer** | [**OsbLayer**](OsbLayer.md) | The osu! layer this object writes to. | [optional] [default to null] |
| **lodDisabled** | **Boolean** | Whether level-of-detail processing is disabled for this object. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **anchor** | [**Vector2**](Vector2.md) | The initial anchor offset. | [optional] [default to null] |
| **endTime** | **Double** | The latest command time, or &#x60;0&#x60; when the object has none. | [optional] [default to null] |
| **flipH** | **Boolean** | Whether the initial sprite is horizontally flipped. | [optional] [default to null] |
| **flipV** | **Boolean** | Whether the initial sprite is vertically flipped. | [optional] [default to null] |
| **loopCount** | **Integer** | The number of loop groups. | [optional] [default to null] |
| **opacity** | **Double** | The initial opacity in &#x60;0..&#x3D;1&#x60;. | [optional] [default to null] |
| **origin** | [**OsbOrigin**](OsbOrigin.md) | The sprite anchor origin. | [optional] [default to null] |
| **position** | [**Vector2**](Vector2.md) | The initial position. | [optional] [default to null] |
| **rotation** | **Double** | The initial rotation in radians. | [optional] [default to null] |
| **scale** | [**Vector2**](Vector2.md) | The initial scale. | [optional] [default to null] |
| **startTime** | **Double** | The earliest command time, or &#x60;0&#x60; when the object has none. | [optional] [default to null] |
| **triggerCount** | **Integer** | The number of trigger groups. | [optional] [default to null] |
| **additive** | **Boolean** | Whether the sprite starts additive. | [optional] [default to null] |
| **color** | [**Color4**](Color4.md) | The sprite tint color. | [optional] [default to null] |
| **dofSprites** | [**List**](DOFSpriteInfo.md) | Depth-of-field fallback sprites. | [optional] [default to null] |
| **lodSprites** | [**List**](LODSpriteInfo.md) | Level-of-detail fallback sprites. | [optional] [default to null] |
| **sprite** | **Integer** | The sprite index in its layer. | [optional] [default to null] |
| **texturePath** | **String** | The sprite texture path. | [optional] [default to null] |
| **bitmapSize** | **List** | The texture size used for scale conversion. | [optional] [default to null] |
| **faces** | [**List**](MeshFace.md) | The mesh faces. | [optional] [default to null] |
| **fileType** | **String** | The source file type. | [optional] [default to null] |
| **maps** | **List** | The texture maps used by the mesh. | [optional] [default to null] |
| **materials** | **Map** | Material name to sprite path. | [optional] [default to null] |
| **points** | [**List**](Channel2d.md) | The mesh points. | [optional] [default to null] |
| **shaders** | **List** | The shaders used by the mesh. | [optional] [default to null] |
| **textures** | **List** | The textures/maps used by the mesh. | [optional] [default to null] |
| **vertices** | [**List**](Vector2.md) | The mesh vertices. | [optional] [default to null] |



