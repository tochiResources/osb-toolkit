> osbClient SDK type: `Line3dConfigureOptions` ([`Line3d`](../runtime/Line3d.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# Line3dConfigureRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additive** | **Boolean** | Whether the sprite starts additive. | [optional] [default to null] |
| **bitmapSize** | **List** | The texture size used for scale conversion. | [optional] [default to null] |
| **capOverlap** | **Double** | The extended-line cap overlap. | [optional] [default to null] |
| **capSprite** | **String** | The optional extended-line cap sprite. | [optional] [default to null] |
| **color** | [**Color4**](Color4.md) | The initial tint color. | [optional] [default to null] |
| **commandSplitThreshold** | **Double** | The command split threshold for &#x60;.osb&#x60; export. | [optional] [default to null] |
| **dimensions** | [**Vector3**](Vector3.md) | The object dimensions. | [optional] [default to null] |
| **dofDisabled** | **Boolean** | Whether depth-of-field processing is disabled. | [optional] [default to null] |
| **dofLevel** | **Integer** | The active depth-of-field level. | [optional] [default to null] |
| **edgeOverlap** | **Double** | The extended-line edge overlap. | [optional] [default to null] |
| **edgeSprite** | **String** | The optional extended-line edge sprite. | [optional] [default to null] |
| **enableEndCap** | **Boolean** | Whether the extended-line end cap is enabled. | [optional] [default to null] |
| **enableStartCap** | **Boolean** | Whether the extended-line start cap is enabled. | [optional] [default to null] |
| **end** | [**List**](Keyframe3.md) | The line end keyframes. | [optional] [default to null] |
| **endThickness** | [**List**](Keyframe1.md) | Extended-line end thickness keyframes. | [optional] [default to null] |
| **exclude** | **Boolean** | Whether the object is excluded from output. | [optional] [default to null] |
| **layer** | [**OsbLayer**](OsbLayer.md) | The osu! layer assignment. | [optional] [default to null] |
| **lodDisabled** | **Boolean** | Whether level-of-detail processing is disabled. | [optional] [default to null] |
| **lodLevel** | **Integer** | The active level-of-detail level. | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **object** | [**Object3d**](Object3d.md) | The 3D object to update. | [optional] [default to null] |
| **opacity** | **Double** | The initial opacity in &#x60;0..&#x3D;1&#x60;. | [optional] [default to null] |
| **orientation** | [**Vector4**](Vector4.md) | The orientation quaternion. | [optional] [default to null] |
| **orientedCaps** | **Boolean** | Whether extended-line caps rotate with the line direction. | [optional] [default to null] |
| **origin** | **Integer** | The sprite anchor origin id (&#x60;0..8&#x60;). | [optional] [default to null] |
| **pivot** | [**Vector3**](Vector3.md) | The local pivot. | [optional] [default to null] |
| **position** | [**Vector3**](Vector3.md) | The initial position. | [optional] [default to null] |
| **rotation** | [**Vector3**](Vector3.md) | The initial rotation. | [optional] [default to null] |
| **rotationX** | **Double** | The independent X rotation. | [optional] [default to null] |
| **rotationY** | **Double** | The independent Y rotation. | [optional] [default to null] |
| **rotationZ** | **Double** | The independent Z rotation. | [optional] [default to null] |
| **scale** | [**Vector3**](Vector3.md) | The initial scale. | [optional] [default to null] |
| **sortIndex** | **Double** | The sort key used by index sorters. | [optional] [default to null] |
| **sorter** | [**SorterType**](SorterType.md) | The child ordering strategy. | [optional] [default to null] |
| **start** | [**List**](Keyframe3.md) | The line start keyframes. | [optional] [default to null] |
| **startThickness** | [**List**](Keyframe1.md) | Extended-line start thickness keyframes. | [optional] [default to null] |
| **texturePath** | **String** | The texture path. | [optional] [default to null] |
| **thickness** | [**List**](Keyframe1.md) | The line thickness keyframes. | [optional] [default to null] |
| **zDepth** | **Double** | The painter&#39;s-algorithm depth. | [optional] [default to null] |



