//! World, scene ownership, camera selection and timeline-context operations.

use osb_api::mapset::Beatmap as ApiBeatmap;
use osb_api::math::Vector3;
use osb_api::scene_ops::{DimensionKind, Scene, SceneCameraValue};
use osb_api::storyboarding2d::{Camera2d, Scene2d};
use osb_api::storyboarding3d::{BakeOptions, Camera3d, Scene3d};
use osb_api::world::{
    ActiveItemResult, GeneratorAssignDifficultyRequest, GeneratorAssignMapsetRequest,
    GeneratorSelectDifficultyRequest, GeneratorSelectMapsetRequest, GeneratorTimelineCreateRequest,
    GeneratorTimelineInfoRequest, LodSampleResult, Mapset, OptionalBeatmapResult,
    OptionalWorldResult, Scene2dAddTimelineRequest, Scene3dAddTimelineRequest, SceneListResult,
    TimelineContext, TimelineContextAddSceneRequest, TimelineContextAssignDifficultyRequest,
    TimelineContextAssignMapsetRequest, TimelineContextCreateRequest, TimelineContextInfo,
    TimelineContextRequest, TimelineContextSelectDifficultyRequest,
    TimelineContextSelectMapsetRequest, TimelineContextTimeRequest, World, WorldAddCameraRequest,
    WorldAddSceneRequest, WorldAddTimelineRequest, WorldCreateRequest, WorldDistanceRequest,
    WorldDofResult, WorldGenerateRequest, WorldSpace as ApiWorldSpace, WorldSpaceResult,
    WorldTimeRequest,
};
use osb_runtime::context::{MapsetContext, TimelineContext as RuntimeTimelineContext};
use osb_runtime::math::Vec3;
use osb_runtime::storyboarding::{Node2d, Scene2dOptions, Storyboard as RuntimeStoryboard};
use osb_runtime::storyboarding3d::input::{build_node_base, NodeInput};
use osb_runtime::storyboarding3d::{build_scene_with_camera, Bake3dInput, World3d};
use osb_runtime::world::{WorldSpace, WorldSpaceConfig};
use serde::de::DeserializeOwned;
use serde_json::{json, Value};

use crate::{error_json, to_json};

fn parse<T: DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

#[cfg(test)]
mod tests;

mod activity;
pub(crate) use activity::*;
mod world;
pub use world::*;
mod generate;
pub use generate::*;
mod timeline;
pub use timeline::*;
mod generator;
pub use generator::*;
