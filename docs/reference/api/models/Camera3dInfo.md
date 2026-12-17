# Camera3dInfo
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
| **texturePath** | **String** | The texture path or sprite path. | [optional] [default to null] |
| **triggerCount** | **Integer** | The number of trigger groups. | [optional] [default to null] |
| **zDepth** | **Double** | The painter&#39;s-algorithm depth. | [optional] [default to null] |
| **cameraIndex** | **Long** | The camera selection index. | [optional] [default to null] |
| **dofFocus** | **Double** | The depth-of-field focus distance. | [optional] [default to null] |
| **dofMaxBlur** | **Double** | The depth-of-field maximum blur. | [optional] [default to null] |
| **dofRange** | **Double** | The depth-of-field range. | [optional] [default to null] |
| **farClip** | **Double** | The far clip plane. | [optional] [default to null] |
| **farFade** | **Double** | The far fade distance. | [optional] [default to null] |
| **horizontalFov** | **Double** | The horizontal field of view in degrees. | [optional] [default to null] |
| **kind** | [**Camera3dKind**](Camera3dKind.md) | The projection kind. | [optional] [default to null] |
| **nearClip** | **Double** | The near clip plane. | [optional] [default to null] |
| **nearFade** | **Double** | The near fade distance. | [optional] [default to null] |
| **resolution** | **List** | The output resolution &#x60;[width, height]&#x60;. | [optional] [default to null] |
| **roll** | **Double** | The camera roll in radians. | [optional] [default to null] |
| **target** | [**Vector3**](Vector3.md) | The camera target. | [optional] [default to null] |
| **timeline** | [**TransformTimeline3d**](TransformTimeline3d.md) | The camera timeline. | [optional] [default to null] |
| **up** | [**Vector3**](Vector3.md) | The camera up vector. | [optional] [default to null] |
| **verticalFov** | **Double** | The vertical field of view in degrees. | [optional] [default to null] |
| **viewHeight** | **Double** | The orthographic view height. | [optional] [default to null] |



