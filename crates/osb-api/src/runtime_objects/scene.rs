#[allow(unused_imports)]
use super::*;

/// Identity information for a 2D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dInfo {
    /// Shared node identity and transform information.
    #[serde(flatten)]
    pub node: Node2dInfo,
    /// The camera selection index.
    #[serde(default)]
    pub camera_index: Option<i64>,
    /// The sampled zoom.
    #[serde(default = "one_vector2")]
    pub zoom: Vector2,
    /// The camera timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline2d>,
}

/// Identity information for a 3D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dInfo {
    /// Shared node identity and transform information.
    #[serde(flatten)]
    pub node: Node3dInfo,
    /// The camera selection index.
    #[serde(default)]
    pub camera_index: Option<i64>,
    /// The projection kind.
    #[serde(default)]
    pub kind: Option<Camera3dKind>,
    /// The camera target.
    #[serde(default)]
    pub target: Vector3,
    /// The camera up vector.
    #[serde(default)]
    pub up: Vector3,
    /// The vertical field of view in degrees.
    #[serde(default)]
    pub vertical_fov: f64,
    /// The horizontal field of view in degrees.
    #[serde(default)]
    pub horizontal_fov: f64,
    /// The near clip plane.
    #[serde(default)]
    pub near_clip: f64,
    /// The near fade distance.
    #[serde(default)]
    pub near_fade: f64,
    /// The far fade distance.
    #[serde(default)]
    pub far_fade: f64,
    /// The far clip plane.
    #[serde(default)]
    pub far_clip: f64,
    /// The orthographic view height.
    #[serde(default)]
    pub view_height: f64,
    /// The camera roll in radians.
    #[serde(default)]
    pub roll: f64,
    /// The depth-of-field focus distance.
    #[serde(default)]
    pub dof_focus: f64,
    /// The depth-of-field range.
    #[serde(default)]
    pub dof_range: f64,
    /// The depth-of-field maximum blur.
    #[serde(default)]
    pub dof_max_blur: f64,
    /// The output resolution `[width, height]`.
    #[serde(default)]
    pub resolution: Option<[f64; 2]>,
    /// The camera timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3d>,
    /// Occlusion culling / hidden-surface removal options for this camera.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<crate::storyboarding3d::OcclusionOptions>,
}

/// Identity information for a 2D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dInfo {
    /// Shared object identity and hierarchy information.
    #[serde(flatten)]
    pub object: Object2dInfo,
    /// The scene selection index.
    #[serde(default)]
    pub scene_index: Option<i64>,
    /// The root node information.
    #[serde(default)]
    #[schema(no_recursion)]
    pub root: Option<Box<Node2dInfo>>,
    /// The number of hosted timelines.
    #[serde(default)]
    pub timeline_count: usize,
    /// The bake start time in milliseconds.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// The bake end time in milliseconds.
    #[serde(default)]
    pub end_time: Option<f64>,
}

/// Identity information for a 3D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dInfo {
    /// Shared object identity and hierarchy information.
    #[serde(flatten)]
    pub object: Object3dInfo,
    /// The scene selection index.
    #[serde(default)]
    pub scene_index: Option<i64>,
    /// The root node information.
    #[serde(default)]
    #[schema(no_recursion)]
    pub nodes: Vec<Node3dInfo>,
    /// The number of hosted timelines.
    #[serde(default)]
    pub timeline_count: usize,
    /// The bake options.
    #[serde(default)]
    pub options: BakeOptions,
}

/// Sampled state of a 2D camera.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dState {
    /// Shared node state.
    #[serde(flatten)]
    pub node: Node2dState,
    /// Sampled zoom.
    #[serde(default = "one_vector2")]
    pub zoom: Vector2,
}

/// Sampled state of a 3D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dState {
    /// Shared node state.
    #[serde(flatten)]
    pub node: Node3dState,
    /// Resolved occlusion culling / hidden-surface removal options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<crate::storyboarding3d::OcclusionOptions>,
    /// The camera view-projection matrix.
    #[serde(default)]
    pub view_projection: crate::math::Matrix4,
    /// The camera aspect ratio.
    #[serde(default)]
    pub aspect_ratio: f64,
    /// The focus distance.
    #[serde(default)]
    pub focus_distance: f64,
    /// Screen pixels per world unit.
    #[serde(default)]
    pub resolution_scale: f64,
    /// Near clip.
    #[serde(default)]
    pub near_clip: f64,
    /// Near fade.
    #[serde(default)]
    pub near_fade: f64,
    /// Far fade.
    #[serde(default)]
    pub far_fade: f64,
    /// Far clip.
    #[serde(default)]
    pub far_clip: f64,
    /// DOF focus.
    #[serde(default)]
    pub dof_focus: f64,
    /// DOF range.
    #[serde(default)]
    pub dof_range: f64,
    /// DOF max blur.
    #[serde(default)]
    pub dof_max_blur: f64,
}

/// Sampled state of a 2D scene.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dState {
    /// Shared object state.
    #[serde(flatten)]
    pub object: Object2dState,
}

/// Sampled state of a 3D scene.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dState {
    /// Shared object state.
    #[serde(flatten)]
    pub object: Object3dState,
}

/// Set a 2D scene's static configuration and return its information.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dConfigureRequest {
    /// The 2D scene to update.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The shared 2D object configuration.
    #[serde(flatten)]
    pub configuration: Object2dConfiguration,
}

/// Set a 3D scene's static configuration and return its information.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dConfigureRequest {
    /// The 3D scene to update.
    #[serde(default)]
    pub scene: Option<Scene3d>,
    /// The shared 3D object configuration.
    #[serde(flatten)]
    pub configuration: Object3dConfiguration,
}

/// Set a 2D camera's static configuration.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dConfigureRequest {
    /// The shared 2D node configuration.
    #[serde(flatten)]
    pub base: Node2dConfigureRequest,
}

/// Set a 3D camera's static configuration.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dConfigureRequest {
    /// The shared 3D node configuration.
    #[serde(flatten)]
    pub base: Node3dConfigureRequest,
    /// Occlusion culling / hidden-surface removal options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<crate::storyboarding3d::OcclusionOptions>,
}

/// A 2D scene sampling request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dStateRequest {
    /// The 2D scene to sample.
    pub scene: Scene2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A 3D scene sampling request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dStateRequest {
    /// The 3D scene to sample.
    pub scene: Scene3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A 2D scene camera factory request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCameraCreateRequest {
    /// An optional camera name.
    #[serde(default)]
    pub name: Option<String>,
    /// An optional camera selection index.
    #[serde(default)]
    pub index: Option<i64>,
}

/// A 3D scene camera factory request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCamera3dCreateRequest {
    /// An optional camera name.
    #[serde(default)]
    pub name: Option<String>,
    /// An optional camera selection index.
    #[serde(default)]
    pub index: Option<i64>,
    /// The 3D projection kind.
    #[serde(default)]
    pub kind: Option<Camera3dKind>,
    /// Occlusion culling / hidden-surface removal options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<crate::storyboarding3d::OcclusionOptions>,
}

/// A scene object factory request with a target scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneTargetRequest {
    /// The target scene.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The target 3D scene.
    #[serde(default)]
    pub scene3d: Option<Scene3d>,
    /// An optional object name.
    #[serde(default)]
    pub name: Option<String>,
    /// An optional layer.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
}

/// A scene camera lookup request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCameraLookupRequest {
    /// The target scene.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The target 3D scene.
    #[serde(default)]
    pub scene3d: Option<Scene3d>,
    /// The camera index to look up.
    #[serde(default)]
    pub index: Option<usize>,
    /// The camera name to look up.
    #[serde(default)]
    pub name: Option<String>,
}

/// A 2D camera distance query for DOF/LOD sampling.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dDistanceRequest {
    /// The 2D camera to query.
    pub camera: crate::storyboarding2d::Camera2d,
    /// The distance in world units.
    pub distance: f64,
}

/// A 3D camera distance query for DOF/LOD sampling.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dDistanceRequest {
    /// The 3D camera to query.
    pub camera: crate::storyboarding3d::Camera3d,
    /// The distance in world units.
    pub distance: f64,
}

/// A camera value request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dRequest {
    /// The 2D camera to inspect.
    pub camera: crate::storyboarding2d::Camera2d,
}

/// A 3D camera value request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dRequest {
    /// The 3D camera to inspect.
    pub camera: crate::storyboarding3d::Camera3d,
}

/// A 2D camera time request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dTimeRequest {
    /// The 2D camera to sample.
    pub camera: crate::storyboarding2d::Camera2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A 3D camera time request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dTimeRequest {
    /// The 3D camera to sample.
    pub camera: crate::storyboarding3d::Camera3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A 2D scene value request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dRequest {
    /// The 2D scene to inspect.
    pub scene: Scene2d,
}

/// A 3D scene value request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dRequest {
    /// The 3D scene to inspect.
    pub scene: Scene3d,
}

impl Default for Camera2dState {
    fn default() -> Self {
        Camera2dState {
            node: Node2dState::default(),
            zoom: Vector2::ONE,
        }
    }
}

impl Default for Camera3dState {
    fn default() -> Self {
        Camera3dState {
            node: Node3dState::default(),
            occlusion: None,
            view_projection: crate::math::Matrix4::default(),
            aspect_ratio: 0.0,
            focus_distance: 0.0,
            resolution_scale: 0.0,
            near_clip: 0.0,
            near_fade: 0.0,
            far_fade: 0.0,
            far_clip: 0.0,
            dof_focus: 0.0,
            dof_range: 0.0,
            dof_max_blur: 0.0,
        }
    }
}
