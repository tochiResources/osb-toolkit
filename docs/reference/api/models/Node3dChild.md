# Node3dChild
## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **additive** | **Boolean** | Whether the sprite composites additively. | [default to null] |
| **anchor** | [**Vector2**](Vector2.md) | The initial origin offset in texture pixels. | [default to null] |
| **animation** | [**AnimationMeta**](AnimationMeta.md) | Animation metadata, or &#x60;null&#x60; for a plain sprite. | [optional] [default to null] |
| **color** | [**List**](Keyframe4.md) | Tint colour keyframes. | [default to null] |
| **commandSplitThreshold** | **Double** | The command split threshold for &#x60;.osb&#x60; export (&#x60;0&#x60; disables splitting). | [default to null] |
| **commands** | [**List**](StoryboardCommand.md) | The sprite&#39;s top-level commands. | [default to null] |
| **exclude** | **Boolean** | Whether the sprite is excluded from output (&#x60;DiscardSprite&#x60;). | [default to null] |
| **flipH** | **Boolean** | Whether the sprite starts horizontally flipped. | [default to null] |
| **flipV** | **Boolean** | Whether the sprite starts vertically flipped. | [default to null] |
| **index** | **Integer** | The node&#39;s zero-based index among its parent&#39;s children (&#x60;0&#x60; for a root node). | [default to 0] |
| **loops** | [**List**](StoryboardLoop.md) | The sprite&#39;s loop groups. | [default to null] |
| **name** | **String** | A label for debugging. | [default to null] |
| **opacity** | [**List**](Keyframe1.md) | Opacity keyframes. | [default to null] |
| **origin** | **Integer** | The sprite anchor origin id (&#x60;0..8&#x60;). | [default to null] |
| **position** | [**List**](Keyframe3.md) | World position keyframes. | [default to null] |
| **rotation** | [**List**](Keyframe3.md) | Euler rotation keyframes in radians. | [default to null] |
| **scale** | [**List**](Keyframe3.md) | World scale keyframes. | [default to null] |
| **texturePath** | **String** | The sprite&#39;s texture path (relative to the mapset). | [default to null] |
| **triggers** | [**List**](StoryboardTrigger.md) | The sprite&#39;s trigger groups. | [default to null] |
| **identifier** | **String** | The layer/group identifier (&#x60;\&quot;\&quot;&#x60; for an anonymous group). | [default to null] |
| **osbLayer** | [**OsbLayer**](OsbLayer.md) | The osu! layer this layer or group belongs to. | [default to null] |
| **reverseDepth** | **Boolean** | Whether the group&#39;s children are emitted in reverse order. | [default to null] |
| **samples** | [**List**](StoryboardSample.md) | The layer&#39;s sound samples. | [default to null] |
| **sprites** | [**List**](StoryboardSprite.md) | The layer&#39;s sprites, in creation order. | [default to null] |
| **bitmapSize** | **List** | The sprite bitmap size used for primitive scale conversion. | [optional] [default to null] |
| **capOverlap** | **Double** | Cap overlap distance for Line3dEx. | [optional] [default to null] |
| **capSprite** | **String** | Optional Line3dEx cap sprite path. | [optional] [default to null] |
| **children** | [**List**](Node3d.md) | Child nodes. | [optional] [default to null] |
| **childrenInheritLayer** | **Boolean** | Whether this object&#39;s children inherit its osu! layer. | [optional] [default to null] |
| **drawBelowParent** | **Boolean** | Whether this object draws below its parent sprite. | [optional] [default to null] |
| **edgeOverlap** | **Double** | Minimum visible edge height for Line3dEx. | [optional] [default to null] |
| **edgeSprite** | **String** | Optional Line3dEx edge sprite path. | [optional] [default to null] |
| **enableEndCap** | **Boolean** | Whether the Line3dEx end cap is enabled. | [optional] [default to null] |
| **enableStartCap** | **Boolean** | Whether the Line3dEx start cap is enabled. | [optional] [default to null] |
| **end** | [**List**](Keyframe3.md) | The line end point. | [optional] [default to null] |
| **endThickness** | [**List**](Keyframe1.md) | Line3dEx thickness multiplier near the end. | [optional] [default to null] |
| **faces** | [**List**](MeshFace.md) | Mesh faces. | [optional] [default to null] |
| **frameDelay** | **Double** | Delay between animation frames, in milliseconds. | [optional] [default to null] |
| **frames** | **List** | Animation frame paths (empty &#x3D; a still sprite). | [optional] [default to null] |
| **has3d** | **Boolean** | Whether this node carries 3D content. | [optional] [default to null] |
| **inheritsColor** | **Boolean** | Whether the node inherits its parent&#39;s tint. | [optional] [default to null] |
| **inheritsOpacity** | **Boolean** | Whether the node inherits its parent&#39;s opacity. | [optional] [default to null] |
| **inheritsRotation** | **Boolean** | Whether the node inherits its parent&#39;s rotation. | [optional] [default to null] |
| **inheritsZDepth** | **Boolean** | Whether the node inherits its parent&#39;s depth. | [optional] [default to null] |
| **isCamera** | **Boolean** | Whether this node is a camera (not itself drawn). | [optional] [default to null] |
| **isScene** | **Boolean** | Whether this node is a scene root (not itself drawn). | [optional] [default to null] |
| **kind** | [**Node3dKind**](Node3dKind.md) | The object kind; omitted inputs are inferred from their fields. | [optional] [default to null] |
| **layer** | [**OsbLayer**](OsbLayer.md) | The osu! layer this object&#39;s sprites are written to. | [optional] [default to null] |
| **materials** | **Map** | Material name -&gt; sprite path. | [optional] [default to null] |
| **orientedCaps** | **Boolean** | Whether Line3dEx caps rotate with the line direction. | [optional] [default to null] |
| **pivot** | [**List**](Keyframe3.md) | The local pivot rotation/scale act about. | [optional] [default to null] |
| **points** | [**List**](array.md) | The triangle points &#x60;[p0, p1, p2]&#x60;. | [optional] [default to null] |
| **rotationMode** | [**LegacyAxis**](LegacyAxis.md) | The legacy orientation axis (&#x60;fixed&#x60;, &#x60;unitX&#x60;, &#x60;unitY&#x60;). | [optional] [default to null] |
| **rotationQuaternion** | [**List**](Keyframe4.md) | Quaternion rotation keyframes &#x60;[x, y, z, w]&#x60; (replaces Euler rotation when non-empty). | [optional] [default to null] |
| **rotationX** | [**List**](Keyframe1.md) | Independent X-axis rotation keyframes in radians (overrides &#x60;rotation.x&#x60;). | [optional] [default to null] |
| **rotationY** | [**List**](Keyframe1.md) | Independent Y-axis rotation keyframes in radians (overrides &#x60;rotation.y&#x60;). | [optional] [default to null] |
| **rotationZ** | [**List**](Keyframe1.md) | Independent Z-axis rotation keyframes in radians (overrides &#x60;rotation.z&#x60;). | [optional] [default to null] |
| **scene2d** | [**Scene2d**](Scene2d.md) | A 2D scene drawn in this node&#39;s local space. | [optional] [default to null] |
| **sortIndex** | **Double** | The node&#39;s sort key used by index sorters. | [optional] [default to null] |
| **sorter** | [**SorterType**](SorterType.md) | The child ordering strategy used during traversal. | [optional] [default to null] |
| **sprite** | **String** | The sprite texture path (required for a sprite, optional otherwise). | [optional] [default to null] |
| **spriteRotation** | [**List**](Keyframe1.md) | Per-sprite rotation keyframes (radians). | [optional] [default to null] |
| **spriteScale** | [**List**](Keyframe2.md) | Per-sprite scale keyframes. | [optional] [default to null] |
| **start** | [**List**](Keyframe3.md) | The line start point. | [optional] [default to null] |
| **startThickness** | [**List**](Keyframe1.md) | Line3dEx thickness multiplier near the start. | [optional] [default to null] |
| **thickness** | [**List**](Keyframe1.md) | The line thickness. | [optional] [default to null] |
| **timeline** | [**TransformTimeline3d**](TransformTimeline3d.md) | The node&#39;s per-field transform timeline. | [optional] [default to null] |
| **useDistanceFade** | **Boolean** | Whether distance fade applies to the node&#39;s sprite leaves. | [optional] [default to null] |
| **vertices** | [**List**](Vector3.md) | Mesh vertices. | [optional] [default to null] |
| **was3d** | **Boolean** | Whether this node was authored as 3D (used by sorter strategies). | [optional] [default to null] |
| **withinComposition** | **Boolean** | Whether this object belongs to a composition group. | [optional] [default to null] |
| **zDepth** | [**List**](Keyframe1.md) | Painter&#39;s-algorithm depth keyframes. | [optional] [default to null] |



