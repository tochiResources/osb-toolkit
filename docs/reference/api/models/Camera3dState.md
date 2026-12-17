# Camera3dState
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **color** | [**Color4**](Color4.md) | The inherited tint. | [optional] [default to null] |
| **determinant** | **Double** | The world-transform determinant (negative means mirrored). | [optional] [default to null] |
| **dofDisabled** | **Boolean** | Whether depth-of-field processing is disabled. | [optional] [default to null] |
| **dofLevel** | **Integer** | The active depth-of-field level. | [optional] [default to null] |
| **lodDisabled** | **Boolean** | Whether level-of-detail processing is disabled. | [optional] [default to null] |
| **lodLevel** | **Integer** | The active level-of-detail level. | [optional] [default to null] |
| **opacity** | **Double** | The inherited opacity. | [optional] [default to null] |
| **position** | [**Vector3**](Vector3.md) | Sampled local position. | [optional] [default to null] |
| **rotation** | [**Vector3**](Vector3.md) | Sampled local Euler rotation. | [optional] [default to null] |
| **rotationBefore** | [**Vector3**](Vector3.md) | Accumulated Euler rotation sampled one frame earlier (&#x60;time - 33.3&#x60;). | [optional] [default to null] |
| **rotationXyz** | [**Vector3**](Vector3.md) | Accumulated Euler rotation in radians. | [optional] [default to null] |
| **scale** | [**Vector3**](Vector3.md) | Sampled local scale. | [optional] [default to null] |
| **time** | **Double** | The sample time in milliseconds. | [optional] [default to null] |
| **worldTransform** | [**Matrix4**](Matrix4.md) | The accumulated world transform. | [optional] [default to null] |
| **zDepth** | **Double** | Accumulated painter&#39;s-algorithm depth. | [optional] [default to null] |
| **dimensions** | [**Vector3**](Vector3.md) | The object dimensions. | [optional] [default to null] |
| **origin** | **Integer** | The sampled anchor origin id. | [optional] [default to null] |
| **sortIndex** | **Double** | The sort key used by index sorters. | [optional] [default to null] |
| **sorter** | [**SorterType**](SorterType.md) | The child ordering strategy. | [optional] [default to null] |
| **worldPosition** | [**Vector3**](Vector3.md) | The world-space position. | [optional] [default to null] |
| **worldRotation** | [**Vector3**](Vector3.md) | The world-space rotation. | [optional] [default to null] |
| **worldScale** | [**Vector3**](Vector3.md) | The world-space scale. | [optional] [default to null] |
| **aspectRatio** | **Double** | The camera aspect ratio. | [optional] [default to null] |
| **dofFocus** | **Double** | DOF focus. | [optional] [default to null] |
| **dofMaxBlur** | **Double** | DOF max blur. | [optional] [default to null] |
| **dofRange** | **Double** | DOF range. | [optional] [default to null] |
| **farClip** | **Double** | Far clip. | [optional] [default to null] |
| **farFade** | **Double** | Far fade. | [optional] [default to null] |
| **focusDistance** | **Double** | The focus distance. | [optional] [default to null] |
| **nearClip** | **Double** | Near clip. | [optional] [default to null] |
| **nearFade** | **Double** | Near fade. | [optional] [default to null] |
| **resolutionScale** | **Double** | Screen pixels per world unit. | [optional] [default to null] |
| **viewProjection** | [**Matrix4**](Matrix4.md) | The camera view-projection matrix. | [optional] [default to null] |



