# Mesh3dState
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
| **additive** | **Boolean** | Whether the sprite composites additively. | [optional] [default to null] |
| **dof** | [**DOFSpriteInfo**](DOFSpriteInfo.md) | The depth-of-field fallback sprite state. | [optional] [default to null] |
| **lod** | [**LODSpriteInfo**](LODSpriteInfo.md) | The level-of-detail fallback sprite state. | [optional] [default to null] |
| **texturePath** | **String** | The active texture path. | [optional] [default to null] |
| **bitmapSize** | **List** | The texture size used for scale conversion. | [optional] [default to null] |
| **faces** | [**List**](MeshFace.md) | The mesh faces. | [optional] [default to null] |
| **fileType** | **String** | The parsed source file type. | [optional] [default to null] |
| **maps** | **List** | The texture maps used by the mesh. | [optional] [default to null] |
| **materials** | **Map** | Material name to sprite path. | [optional] [default to null] |
| **points** | [**List**](Vector3.md) | The mesh points. | [optional] [default to null] |
| **shaders** | **List** | The shaders used by the mesh. | [optional] [default to null] |
| **textures** | **List** | The textures used by the mesh. | [optional] [default to null] |
| **vertices** | [**List**](Vector3.md) | The mesh vertices. | [optional] [default to null] |



