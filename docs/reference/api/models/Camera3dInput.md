# Camera3dInput
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **children** | [**List**](Node3dInput.md) | Child nodes attached to the camera node. | [optional] [default to null] |
| **color** | [**List**](Keyframe4.md) | Node-local colour keyframes. | [optional] [default to null] |
| **dofFocus** | [**List**](Keyframe1.md) | Depth-of-field focus keyframes. | [optional] [default to null] |
| **dofMaxBlur** | [**List**](Keyframe1.md) | Depth-of-field max-blur keyframes. | [optional] [default to null] |
| **dofRange** | [**List**](Keyframe1.md) | Depth-of-field range keyframes. | [optional] [default to null] |
| **farClip** | [**List**](Keyframe1.md) | Far-clip keyframes. | [optional] [default to null] |
| **farFade** | [**List**](Keyframe1.md) | Far-fade keyframes. | [optional] [default to null] |
| **horizontalFov** | [**List**](Keyframe1.md) | Horizontal FOV keyframes (degrees). | [optional] [default to null] |
| **index** | **Long** | The camera&#39;s selection index. The active camera is the active camera with the largest index (the list position is used when omitted). | [optional] [default to null] |
| **kind** | [**Camera3dKind**](Camera3dKind.md) | The projection kind (default perspective). | [optional] [default to null] |
| **name** | **String** | A label for debugging. | [optional] [default to null] |
| **nearClip** | [**List**](Keyframe1.md) | Near-clip keyframes. | [optional] [default to null] |
| **nearFade** | [**List**](Keyframe1.md) | Near-fade keyframes. | [optional] [default to null] |
| **opacity** | [**List**](Keyframe1.md) | Node-local opacity keyframes. | [optional] [default to null] |
| **position** | [**List**](Keyframe3.md) | Camera position keyframes. | [optional] [default to null] |
| **resolution** | **List** | The output resolution &#x60;[width, height]&#x60;. | [optional] [default to null] |
| **roll** | [**List**](Keyframe1.md) | Camera roll keyframes (radians). | [optional] [default to null] |
| **scale** | [**List**](Keyframe3.md) | Node-local scale keyframes (applied to the camera node transform). | [optional] [default to null] |
| **target** | [**List**](Keyframe3.md) | Camera target keyframes. | [optional] [default to null] |
| **timeline** | [**TransformTimeline3dInput**](TransformTimeline3dInput.md) | The camera node&#39;s per-field transform timeline. | [optional] [default to null] |
| **up** | [**List**](Keyframe3.md) | Camera up-vector keyframes. | [optional] [default to null] |
| **verticalFov** | [**List**](Keyframe1.md) | Vertical FOV keyframes (degrees). | [optional] [default to null] |
| **viewHeight** | [**List**](Keyframe1.md) | Orthographic view-height keyframes in world units. | [optional] [default to null] |
| **zDepth** | [**List**](Keyframe1.md) | Node-local depth offset keyframes. | [optional] [default to null] |



