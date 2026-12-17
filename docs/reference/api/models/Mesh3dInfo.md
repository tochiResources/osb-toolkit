# Mesh3dInfo
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **children** | [**List**](Object3dInfo.md) | The child objects. | [optional] [default to null] |
| **commandSplitThreshold** | **Double** | The command split threshold for &#x60;.osb&#x60; export (&#x60;0&#x60; disables splitting). | [optional] [default to null] |
| **dofDisabled** | **Boolean** | Whether depth-of-field processing is disabled for this object. | [optional] [default to null] |
| **exclude** | **Boolean** | Whether the object is excluded from output. | [optional] [default to null] |
| **index** | **Integer** | The object&#39;s zero-based index among its siblings. | [default to 0] |
| **layer** | [**OsbLayer**](OsbLayer.md) | The osu! layer this object writes to. | [optional] [default to null] |
| **lodDisabled** | **Boolean** | Whether level-of-detail processing is disabled for this object. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **dimensions** | [**Vector3**](Vector3.md) | The object dimensions. | [optional] [default to null] |
| **endTime** | **Double** | The latest command time, or &#x60;0&#x60; when the object has none. | [optional] [default to null] |
| **loopCount** | **Integer** | The number of loop groups. | [optional] [default to null] |
| **opacity** | **Double** | The initial opacity in &#x60;0..&#x3D;1&#x60;. | [optional] [default to null] |
| **orientation** | [**Vector4**](Vector4.md) | Quaternion rotation &#x60;[x, y, z, w]&#x60;. | [optional] [default to null] |
| **origin** | **Integer** | The sprite anchor origin id (&#x60;0..8&#x60;). | [optional] [default to null] |
| **pivot** | [**Vector3**](Vector3.md) | The local pivot. | [optional] [default to null] |
| **position** | [**Vector3**](Vector3.md) | The initial position. | [optional] [default to null] |
| **rotation** | [**Vector3**](Vector3.md) | The initial Euler rotation in radians. | [optional] [default to null] |
| **rotationX** | **Double** | Independent X-axis rotation in radians. | [optional] [default to null] |
| **rotationY** | **Double** | Independent Y-axis rotation in radians. | [optional] [default to null] |
| **rotationZ** | **Double** | Independent Z-axis rotation in radians. | [optional] [default to null] |
| **scale** | [**Vector3**](Vector3.md) | The initial scale. | [optional] [default to null] |
| **sortIndex** | **Double** | The sort key used by index sorters. | [optional] [default to null] |
| **sorter** | [**SorterType**](SorterType.md) | The child ordering strategy. | [optional] [default to null] |
| **startTime** | **Double** | The earliest command time, or &#x60;0&#x60; when the object has none. | [optional] [default to null] |
| **texturePath** | **String** | The sprite texture path. | [optional] [default to null] |
| **triggerCount** | **Integer** | The number of trigger groups. | [optional] [default to null] |
| **zDepth** | **Double** | The painter&#39;s-algorithm depth. | [optional] [default to null] |
| **additive** | **Boolean** | Whether the sprite starts additive. | [optional] [default to null] |
| **color** | [**Color4**](Color4.md) | The sprite tint color. | [optional] [default to null] |
| **dofSprites** | [**List**](DOFSpriteInfo.md) | Depth-of-field fallback sprites. | [optional] [default to null] |
| **lodSprites** | [**List**](LODSpriteInfo.md) | Level-of-detail fallback sprites. | [optional] [default to null] |
| **sprite** | **Integer** | The sprite index in its layer. | [optional] [default to null] |
| **bitmapSize** | **List** | The texture size used for scale conversion. | [optional] [default to null] |
| **faces** | [**List**](MeshFace.md) | The mesh faces. | [optional] [default to null] |
| **fileType** | **String** | The parsed source file type (&#x60;obj&#x60;, &#x60;stl&#x60;, &#x60;gltf&#x60;, ...). | [optional] [default to null] |
| **maps** | **List** | The texture maps used by the mesh. | [optional] [default to null] |
| **materials** | **Map** | Material name to sprite path. | [optional] [default to null] |
| **points** | [**List**](array.md) | The mesh point keyframe channels. | [optional] [default to null] |
| **shaders** | **List** | The shaders used by the mesh. | [optional] [default to null] |
| **textures** | **List** | The textures used by the mesh. | [optional] [default to null] |
| **vertices** | [**List**](Vector3.md) | The mesh vertices. | [optional] [default to null] |



