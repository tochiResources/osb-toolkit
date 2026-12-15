# Object3dState
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **color** | [**Color4**](Color4.md) | The inherited tint. | [default to null] |
| **determinant** | **Double** | The world-transform determinant (negative means mirrored). | [default to null] |
| **opacity** | **Double** | The inherited opacity. | [default to null] |
| **rotationBefore** | [**Vector3**](Vector3.md) | Accumulated Euler rotation sampled one frame earlier (&#x60;time - 33.3&#x60;). | [default to null] |
| **rotationXyz** | [**Vector3**](Vector3.md) | Accumulated Euler rotation in radians. | [default to null] |
| **time** | **Double** | The sample time in milliseconds. | [default to null] |
| **worldTransform** | [**Matrix4**](Matrix4.md) | The accumulated world transform. | [default to null] |
| **zDepth** | **Double** | Accumulated painter&#39;s-algorithm depth. | [default to null] |



