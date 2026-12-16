> osbClient SDK type: `WorldCreateOptions` ([`World`](../libraries/World.md), [`Generator`](../runtime/Generator.md)). Handle properties (`layerHandle`, `sprite` and numeric `layer`) are injected by the handle-bound client.

# WorldCreateRequest
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **children** | [**List**](Node3d.md) | Top-level nodes hosted by the world; they inherit the world node transform. | [optional] [default to null] |
| **color** | [**List**](Keyframe4.md) | World-root tint keyframes applied to elements in the world. | [optional] [default to null] |
| **kind** | [**DimensionKind**](DimensionKind.md) | Optionally create an initial empty scene of this dimension in the world. | [optional] [default to null] |
| **name** | **String** | An optional label for the world. | [optional] [default to null] |
| **opacity** | [**List**](Keyframe1.md) | World-root opacity keyframes applied to elements in the world. | [optional] [default to null] |
| **pivot** | [**List**](Keyframe3.md) | World-root pivot keyframes applied to elements in the world. | [optional] [default to null] |
| **position** | [**List**](Keyframe3.md) | World-root position keyframes applied to elements in the world. | [optional] [default to null] |
| **rotation** | [**List**](Keyframe3.md) | World-root Euler rotation keyframes in radians applied to elements in the world. | [optional] [default to null] |
| **rotationQuaternion** | [**List**](Keyframe4.md) | World-root quaternion rotation keyframes &#x60;[x, y, z, w]&#x60; applied to elements in the world. | [optional] [default to null] |
| **rotationX** | [**List**](Keyframe1.md) | World-root X-axis rotation keyframes applied to elements in the world. | [optional] [default to null] |
| **rotationY** | [**List**](Keyframe1.md) | World-root Y-axis rotation keyframes applied to elements in the world. | [optional] [default to null] |
| **rotationZ** | [**List**](Keyframe1.md) | World-root Z-axis rotation keyframes applied to elements in the world. | [optional] [default to null] |
| **scale** | [**List**](Keyframe3.md) | World-root scale keyframes applied to elements in the world. | [optional] [default to null] |
| **space** | [**WorldSpace**](WorldSpace.md) | The world space configuration. | [optional] [default to null] |
| **timeline** | [**TransformTimeline3d**](TransformTimeline3d.md) | The world node&#39;s per-field transform timeline applied to elements in the world. | [optional] [default to null] |
| **zDepth** | [**List**](Keyframe1.md) | World-root depth-offset keyframes applied to elements in the world. | [optional] [default to null] |



