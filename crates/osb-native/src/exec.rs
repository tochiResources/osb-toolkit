//! The stateless JSON bridge (`osbtk_exec`). Every operation is dispatched here,
//! so the C surface stays small and new API is added in one place. Responses are
//! serialized from the typed `osb-api` models, so the wire shape and the OpenAPI
//! contract cannot drift.

use osb_api::response::OkResult;
use osb_api::{
    ArcRequest, Beatmap, BeatmapTimeRequest, BoolResult, BooleanRequest, ContourListResult,
    ControlPoint, ControlPointValueRequest, ControlPointsResult, CurveDistanceRequest, CurveKind,
    CurveOffsetRequest, CurvePointRequest, CurveRequest, CurveSampleRequest, CurveSpec,
    DifficultyRangeRequest, EasingResult, EllipseRequest, EncodeVideoRequest, ExportOsbRequest,
    ExportOsuRequest, ExportOsuResult, ExportStoryboardRequest, ExtractAudioRequest,
    ExtractFramesRequest, FftResult, FitRequest, FitResult, HitObjectsResult, ImageProcessRequest,
    IoListResult, IoReadResult, IoTransferRequest, IoWriteRequest, IoWriteResult,
    IoWriteTextRequest, IoWriteTextResult, LineIntersectRequest, OptimizeOptions,
    OptimizeOsuRequest, OptimizeOsuResult, OptimizeOsuStats, OptimizeRequest, OptimizeResult,
    OptimizeStoryboardRequest, OptionalControlPointResult, OptionalPointResult, OszExportRequest,
    OszImportRequest, ParseOsbResult, PathRequest, PointListResult, RenderShapesRequest,
    ScalarResult, SimplifyRequest, StoryboardVideoRequest, StringResult, StrokeRequest,
    TimingPointsResult, TimingTick, TimingTickRequest, TimingTicksResult, VersionResult,
};
use osb_core::curve::{Curve, Vec2};
use osb_runtime::audio::AudioBuffer;
use osb_runtime::mapset::parse_osu;
use osb_runtime::storyboarding::Storyboard;
use serde_json::Value;

use crate::{error_json, to_json};

/// Runs a JSON request (`{"op": "...", ...}`) and returns a JSON response.
const MATH_OPERATION_PREFIX: &str = "Math.";

/// The core math classes whose typed operations share the `math_ops` dispatcher.
const MATH_CLASS_PREFIXES: [&str; 7] = [
    MATH_OPERATION_PREFIX,
    "Vector2.",
    "Vector3.",
    "Vector4.",
    "Matrix4.",
    "Quaternion.",
    "Box2.",
];

/// Whether an operation is one of the typed math operations (including the
/// `Color` conversions that moved out of the old `Math` class).
fn is_math_op(op: &str) -> bool {
    MATH_CLASS_PREFIXES
        .iter()
        .any(|prefix| op.starts_with(prefix))
        || matches!(
            op,
            "Color.fromHsb"
                | "Color.fromHsl"
                | "Color.lerp"
                | "Color.multiplyRgb"
                | "Color.named"
                | "Color.toHsl"
                | "Color.toRgba8"
        )
}

pub fn exec(request: &str) -> String {
    let value: Value = match serde_json::from_str(request) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    let _filesystem = match request_filesystem(&value) {
        Ok(context) => osb_core::io::with_filesystem(context),
        Err(error) => return error_json(&error),
    };
    let operation = value.get("op").and_then(Value::as_str).unwrap_or("");
    if let Some(result) = crate::runtime_object_ops::dispatch(operation, &value) {
        return result;
    }
    match operation {
        "Engine.version" => to_json(&VersionResult {
            version: env!("CARGO_PKG_VERSION").to_string(),
        }),
        "StoryboardField.getSizeCompact" => {
            to_json(&osb_runtime::common::StoryboardField::SIZE_COMPACT)
        }
        "StoryboardField.getSizeWidescreen" => {
            to_json(&osb_runtime::common::StoryboardField::SIZE_WIDESCREEN)
        }
        "StoryboardField.getBoundsCompact" => {
            to_json(&osb_runtime::common::StoryboardField::BOUNDS_COMPACT)
        }
        "StoryboardField.getBoundsWidescreen" => {
            to_json(&osb_runtime::common::StoryboardField::BOUNDS_WIDESCREEN)
        }
        "OsuPlayfield.getSize" => to_json(&osb_runtime::common::OsuPlayfield::SIZE),
        "OsuPlayfield.getCentre" => to_json(&osb_runtime::common::OsuPlayfield::CENTRE),
        "OsuPlayfield.getPlayfieldCentre" => {
            to_json(&osb_runtime::common::OsuPlayfield::PLAYFIELD_CENTRE)
        }
        "OsuPlayfield.getObjectRadius" => to_json(&ScalarResult {
            value: osb_runtime::common::OsuPlayfield::OBJECT_RADIUS,
        }),
        "OsuPlayfield.getStoryboardSize" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_SIZE)
        }
        "OsuPlayfield.getStoryboardWidescreenSize" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_WIDESCREEN_SIZE)
        }
        "OsuPlayfield.getStoryboardOffset" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_OFFSET)
        }
        "OsuPlayfield.getStoryboardBounds" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_BOUNDS)
        }
        "OsuPlayfield.getStoryboardWidescreenBounds" => {
            to_json(&osb_runtime::common::OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS)
        }
        "OsuPlayfield.getHitobjectStackingOffset" => to_json(&ScalarResult {
            value: osb_runtime::common::OsuPlayfield::HITOBJECT_STACKING_OFFSET,
        }),
        "Scene2d.createNode" => crate::scene2d::create_node(&value),
        "Scene2d.addTimeline" => crate::world_ops::scene2d_add_timeline(&value),
        "Scene3d.createNode" => crate::scene_ops::node3d_create(&value),
        "Scene3d.addTimeline" => crate::world_ops::scene3d_add_timeline(&value),
        "StoryboardObjectGenerator.getLayer2d"
        | "StoryboardObjectGenerator.getLayer3d"
        | "StoryboardObjectScene2d.getLayer2d"
        | "StoryboardObjectScene2d.getLayer3d"
        | "StoryboardObjectScene3d.getLayer2d"
        | "StoryboardObjectScene3d.getLayer3d" => crate::scene_ops::stateless_axis_layer(&value),
        op @ ("Layer2d.createSprite"
        | "Layer2d.createAnimation"
        | "Layer2d.createLine"
        | "Layer2d.createTriangle"
        | "Layer2d.createMesh"
        | "Layer3d.createSprite"
        | "Layer3d.createAnimation"
        | "Layer3d.createLine"
        | "Layer3d.createLineEx"
        | "Layer3d.createTriangle"
        | "Layer3d.createMesh") => crate::scene_ops::layer_object_value(
            op,
            &value,
            crate::scene_ops::bound_osb_layer(&value),
        ),
        "World2d.create" => crate::world_ops::world_create_with(
            &value,
            Some(osb_api::scene_ops::DimensionKind::TwoD),
        ),
        "World3d.create" => crate::world_ops::world_create_with(
            &value,
            Some(osb_api::scene_ops::DimensionKind::ThreeD),
        ),
        "World.addScene" => crate::world_ops::world_add_scene(&value),
        "World.addCamera" => crate::world_ops::world_add_camera(&value),
        "World.addTimeline" => crate::world_ops::world_add_timeline(&value),
        "World.activeCamera" => crate::world_ops::world_active_camera(&value),
        "World.activeScene" => crate::world_ops::world_active_scene(&value),
        "World.activeTimeline" => crate::world_ops::world_active_timeline(&value),
        "World.space" => crate::world_ops::world_space(&value),
        "World.lodAt" => crate::world_ops::world_lod_at(&value),
        "World.dofAt" => crate::world_ops::world_dof_at(&value),
        "World.timeRange" => crate::world_ops::world_time_range_op(&value),
        "World.generate" => crate::world_ops::world_generate(&value),
        "TimelineContext.create" => crate::world_ops::timeline_create(&value),
        "TimelineContext.addScene" => crate::world_ops::timeline_add_scene(&value),
        "TimelineContext.assignMapset" => crate::world_ops::timeline_assign_mapset(&value),
        "TimelineContext.assignDifficulty" => crate::world_ops::timeline_assign_difficulty(&value),
        "TimelineContext.selectMapset" => crate::world_ops::timeline_select_mapset(&value),
        "TimelineContext.selectDifficulty" => crate::world_ops::timeline_select_difficulty(&value),
        "TimelineContext.activeBeatmap" => crate::world_ops::timeline_active_beatmap_op(&value),
        "TimelineContext.contextInfo" => crate::world_ops::timeline_context_info_op(&value),
        "Object3d.addChild" => crate::scene_ops::object3d_add_child(&value),
        "Object3d.addChildren" => crate::scene_ops::object3d_add_children(&value),
        "Object3d.stateAt" => crate::scene_ops::object3d_state_at(&value),
        "Parsing.parseObj" => crate::object3d_ops::parse_obj_op(&value),
        "Parsing.parseStl" => crate::object3d_ops::parse_stl_op(&value),
        "Parsing.parseGltf" => crate::object3d_ops::parse_gltf_op(&value),
        "Object2d.addChild" => crate::scene_ops::object2d_add_child(&value),
        "Object2d.addChildren" => crate::scene_ops::object2d_add_children(&value),
        "Object2d.stateAt" => crate::scene_ops::object2d_state_at(&value),
        "Camera3d.stateAt" => crate::scene_ops::camera3d_state_at(&value),
        "Camera3d.toScreenSpace" => crate::scene_ops::camera3d_to_screen_space(&value),
        "Camera3d.linearizeZ" => crate::scene_ops::camera3d_linearize_z(&value),
        "Camera2d.stateAt" => crate::scene_ops::camera2d_state_at(&value),
        "Subdivision.sprite" => crate::object3d_ops::subdivision_sprite(&value),
        "Orientation.resolve" => crate::object3d_ops::orientation_resolve(&value),
        "Loop.detect" => crate::object3d_ops::loop_detect(&value),
        "Procedural.generate" => crate::object3d_ops::procedural_generate(&value),
        "Text.layout" => crate::object3d_ops::text_layout(&value),
        "Text.plane" => crate::object3d_ops::text_plane(&value),
        "Generator.createScene2d" => crate::scene_ops::generator_create_scene2d(&value),
        "Generator.createScene3d" => crate::scene_ops::generator_create_scene3d(&value),
        "Generator.createAudio" => to_json(&OkResult { ok: true }),
        "Generator.createWorld" => crate::world_ops::world_create(&value),
        "Generator.world" => crate::world_ops::generator_world_stateless(&value),
        "Generator.scenes" => crate::world_ops::generator_scenes_stateless(&value),
        "Generator.createTimeline" => crate::world_ops::generator_create_timeline(&value),
        "Generator.selectTimeline" => crate::world_ops::generator_select_timeline(&value),
        "Generator.activeTimeline" => crate::world_ops::generator_active_timeline(&value),
        "Generator.assignMapset" => crate::world_ops::generator_assign_mapset(&value),
        "Generator.assignDifficulty" => crate::world_ops::generator_assign_difficulty(&value),
        "Generator.selectMapset" => crate::world_ops::generator_select_mapset(&value),
        "Generator.selectDifficulty" => crate::world_ops::generator_select_difficulty(&value),
        "Generator.activeContext" => crate::world_ops::generator_active_context(&value),
        "Generator.bpmAt" => to_json(&osb_api::ScalarResult { value: 0.0 }),
        "Generator.beatDurationAt" => to_json(&osb_api::ScalarResult { value: 0.0 }),
        "Generator.generateScene" => crate::scene_ops::generator_generate_scene(&value),
        "Generator.createNode2d" => crate::scene_ops::generator_create_node2d(&value),
        "Generator.createNode3d" => crate::scene_ops::generator_create_node3d(&value),
        "Generator.createCamera2d" => crate::scene_ops::generator_create_camera2d(&value),
        "Generator.createCamera3d" => crate::scene_ops::generator_create_camera3d(&value),
        "Parsing.parseOsu" => parse_osu_op(&value),
        "IO.importOsu" => io_import_osu_op(&value),
        "IO.importOsb" => io_import_osb_op(&value),
        "Parsing.parseOsb" => parse_osb_op(&value),
        "Parsing.parseStoryboard" => parse_storyboard_op(&value),
        "IO.exportOsu" => export_osu_op(&value),
        "IO.importOsz" => import_osz_op(&value),
        "IO.exportOsz" => export_osz_op(&value),
        "Audio.fft" => fft_op(&value),
        "IO.environment" => io_environment_op(),
        "IO.installGlobalHost" => io_install_global_host_op(),
        "IO.read" => io_read_op(&value),
        "IO.readString" => io_read_string_op(&value),
        "IO.write" => io_write_op(&value),
        "IO.writeString" => io_write_string_op(&value),
        "IO.exists" => io_exists_op(&value),
        "IO.isFile" => io_is_file_op(&value),
        "IO.isDir" => io_is_dir_op(&value),
        "IO.fileSize" => io_file_size_op(&value),
        "IO.list" => io_list_op(&value),
        "IO.createDirAll" => io_create_dir_all_op(&value),
        "IO.copy" => io_copy_op(&value),
        "IO.rename" => io_rename_op(&value),
        "IO.removeFile" => io_remove_file_op(&value),
        "IO.removeDirAll" => io_remove_dir_all_op(&value),
        "Easing.applyEasing" => crate::json::apply_easing(&value),
        "Easing.easingValue" => easing_value(&value),
        op if is_math_op(op) => crate::math_ops::math_op(op, &value),
        "Curve.length" => curve_length_op(&value),
        "Curve.flatten" => curve_flatten_op(&value),
        "Curve.boundingBox" => curve_bounding_box_op(&value),
        "Curve.point" => curve_point_op(&value),
        "Curve.tangent" => curve_tangent_op(&value),
        "Curve.sample" => curve_sample_op(&value),
        "Curve.simplify" => simplify_op(&value),
        "Curve.normal" => curve_normal_op(&value),
        "Curve.curvature" => curve_curvature_op(&value),
        "Curve.distanceTo" => curve_distance_to_op(&value),
        "Curve.offset" => curve_offset_op(&value),
        "Curve.arc" => curve_arc_op(&value),
        "Curve.ellipse" => curve_ellipse_op(&value),
        "Curve.fit" => curve_fit_op(&value),
        "Curve.stroke" => curve_stroke_op(&value),
        "Curve.boolean" => curve_boolean_op(&value),
        "Curve.lineIntersect" => line_intersect_op(&value),
        "Diagnostics.diagnoseOsb" => diagnose_osb_op(&value),
        "Diagnostics.diagnoseOsu" => diagnose_osu_op(&value),
        "Diagnostics.diagnoseStoryboard" => diagnose_storyboard_model_op(&value),
        "Diagnostics.frameStats" => frame_stats_op(&value),
        "Diagnostics.diagnoseBeatmap" => diagnose_beatmap_model_op(&value),
        "Beatmap.timingPointAt" => beatmap_timing_point_at(&value),
        "Beatmap.controlPointAt" => beatmap_control_point_at(&value),
        "Beatmap.bpmAt" => beatmap_bpm_at(&value),
        "Beatmap.beatDurationAt" => beatmap_beat_duration_at(&value),
        "Beatmap.hitObjectCount" => beatmap_hit_object_count(&value),
        "Beatmap.info" => beatmap_info(&value),
        "Beatmap.difficultyRange" => beatmap_difficulty_range(&value),
        "Beatmap.hitObjects" => beatmap_hit_objects(&value),
        "Beatmap.controlPoints" => beatmap_control_points(&value),
        "Beatmap.timingPoints" => beatmap_timing_points(&value),
        "Beatmap.timingTicks" => beatmap_timing_ticks(&value),
        "ControlPoint.bpm" => control_point_bpm(&value),
        "ControlPoint.isInherited" => control_point_is_inherited(&value),
        "Optimize.optimizeOsb" => optimize_osb_op(&value),
        "Optimize.optimizeStoryboard" => optimize_storyboard_op(&value),
        "Optimize.reduceKeyframes" => reduce_keyframes_op(&value),
        "Optimize.smoothKeyframes" => smooth_keyframes_op(&value),
        "Optimize.reduceCommands" => reduce_commands_op(&value),
        "IO.exportOsb" => export_osb_op(&value),
        "IO.exportStoryboard" => export_storyboard_model_op(&value),
        "IO.injectOsuEvents" => inject_osu_events_op(&value),
        "Optimize.optimizeOsu" => optimize_osu_op(&value),
        "Image.info" => image_info_op(&value),
        "Image.process" => image_process_op(&value),
        "Image.glow" => image_effect_op::<osb_api::image::ImageGlowRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    glow: Some(r.glow),
                    ..Default::default()
                },
            )
        }),
        "Image.dropShadow" => {
            image_effect_op::<osb_api::image::ImageDropShadowRequest>(&value, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        drop_shadow: Some(r.drop_shadow),
                        ..Default::default()
                    },
                )
            })
        }
        "Image.outline" => image_effect_op::<osb_api::image::ImageOutlineRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    outline: Some(r.outline),
                    ..Default::default()
                },
            )
        }),
        "Image.bevel" => image_effect_op::<osb_api::image::ImageBevelRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    bevel: Some(r.bevel),
                    ..Default::default()
                },
            )
        }),
        "Image.gradientMap" => {
            image_effect_op::<osb_api::image::ImageGradientMapRequest>(&value, |r| {
                (
                    r.path,
                    r.output,
                    osb_image::ImageOptions {
                        gradient_map: Some(r.gradient_map),
                        ..Default::default()
                    },
                )
            })
        }
        "Image.pattern" => image_effect_op::<osb_api::image::ImagePatternRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    pattern: Some(r.pattern),
                    ..Default::default()
                },
            )
        }),
        "Image.blur" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    blur: Some(r.amount),
                    ..Default::default()
                },
            )
        }),
        "Image.sharpen" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    sharpen: Some(r.amount),
                    ..Default::default()
                },
            )
        }),
        "Image.brightness" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    brightness: Some(r.amount),
                    ..Default::default()
                },
            )
        }),
        "Image.contrast" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    contrast: Some(r.amount),
                    ..Default::default()
                },
            )
        }),
        "Image.pixelate" => image_effect_op::<osb_api::image::ImageAdjustRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    pixelate: Some(r.amount.max(1.0).round() as u32),
                    ..Default::default()
                },
            )
        }),
        "Image.grayscale" => image_effect_op::<osb_api::image::ImageFilterRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    grayscale: Some(true),
                    ..Default::default()
                },
            )
        }),
        "Image.invert" => image_effect_op::<osb_api::image::ImageFilterRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    invert: Some(true),
                    ..Default::default()
                },
            )
        }),
        "Image.resize" => image_effect_op::<osb_api::image::ImageResizeRequest>(&value, |r| {
            (
                r.path,
                r.output,
                osb_image::ImageOptions {
                    resize_width: r.width,
                    resize_height: r.height,
                    ..Default::default()
                },
            )
        }),
        "Image.createGlow" => echo_value::<osb_api::image::ImageGlow>(&value),
        "Image.createDropShadow" => echo_value::<osb_api::image::ImageDropShadow>(&value),
        "Image.createOutline" => echo_value::<osb_api::image::ImageOutline>(&value),
        "Image.createBevel" => echo_value::<osb_api::image::ImageBevel>(&value),
        "Image.createGradientMap" => echo_value::<osb_api::image::ImageGradientMap>(&value),
        "Image.createPattern" => echo_value::<osb_api::image::ImagePattern>(&value),
        "Image.createColor" => echo_value::<osb_api::image::ImageColor>(&value),
        "Text.measure" => text_measure_op(&value),
        "Text.createStyle" => echo_value::<osb_api::TextStyle>(&value),
        "Text.render" => text_render_op(&value),
        "Text.renderUnits" => text_render_units_op(&value),
        "ImageGen.renderShapes" => render_shapes_op(&value),
        "ImageGen.packAtlas" => pack_atlas_op(&value),
        "Media.info" => media_info_op(&value),
        "Media.extractFrames" => extract_frames_op(&value),
        "Media.encodeVideo" => encode_video_op(&value),
        "Media.extractAudio" => extract_audio_op(&value),
        "Media.exportStoryboardVideo" => export_storyboard_op(&value),
        "Helpers.keyframes" => crate::helpers::storyboarding3d_helper(&value),
        "Helpers.commands" => crate::helpers::storyboard_helper(&value),
        "Helpers.call" => crate::helpers::helper(&value),
        "Keyframe.call" => crate::helpers::namespace_helper(&value, "keyframe"),
        "Timeline.call" => crate::helpers::namespace_helper(&value, "timeline"),
        "Color.call" => crate::helpers::namespace_helper(&value, "color"),
        "Command.call" => crate::helpers::namespace_helper(&value, "command"),
        "Command.createCommand" => {
            command_factory::<osb_api::CommandCreateRequest>(&value, |request| request.build())
        }
        "Command.createParameter" => {
            command_factory::<osb_api::CommandParameterCreateRequest>(&value, |request| {
                request.build()
            })
        }
        "Command.createMove" => {
            command_factory::<osb_api::CommandVectorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Move)
            })
        }
        "Command.createMoveX" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::MoveX)
            })
        }
        "Command.createMoveY" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::MoveY)
            })
        }
        "Command.createScale" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Scale)
            })
        }
        "Command.createScaleVec" => {
            command_factory::<osb_api::CommandVectorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::ScaleVec)
            })
        }
        "Command.createRotate" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Rotate)
            })
        }
        "Command.createFade" => {
            command_factory::<osb_api::CommandScalarCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Fade)
            })
        }
        "Command.createColor" => {
            command_factory::<osb_api::CommandColorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Color)
            })
        }
        "Command.createColorHsb" => {
            command_factory::<osb_api::CommandColorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::ColorHsb)
            })
        }
        "Command.createAnchor" => {
            command_factory::<osb_api::CommandVectorCreateRequest>(&value, |request| {
                request.build(osb_api::StoryboardCommandKind::Anchor)
            })
        }
        "Origin.call" => crate::helpers::namespace_helper(&value, "origin"),
        "Easing.call" => crate::helpers::namespace_helper(&value, "easing"),
        op if crate::helpers::is_typed_helper_op(op) => crate::helpers::typed_helper_op(op, &value),
        other => match crate::runtime_object_ops::dispatch(other, &value)
            .or_else(|| crate::interop_ops::dispatch(other, &value))
        {
            Some(result) => result,
            None => error_json(&format!("unknown op: {other}")),
        },
    }
}

fn parse_osu_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Parsing.parseOsu requires `text`");
    };
    match parse_osu(text) {
        Ok(beatmap) => to_json(&Beatmap::from(&beatmap)),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_import_osu_op(value: &Value) -> String {
    let request: PathRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::mapset::parse_osu_file(&request.path) {
        Ok(beatmap) => to_json(&Beatmap::from(&beatmap)),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_import_osb_op(value: &Value) -> String {
    let request: PathRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::storyboarding::import_osb_file(&request.path) {
        Ok(storyboard) => to_json(&osb_api::Storyboard::from(&storyboard)),
        Err(error) => error_json(&error.to_string()),
    }
}

fn parse_osb_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Parsing.parseOsb requires `text`");
    };
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, text);
    to_json(&ParseOsbResult {
        layer_count: storyboard.layer_count(),
        sprite_count: storyboard.sprite_count(),
    })
}

fn parse_storyboard_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Parsing.parseStoryboard requires `text`");
    };
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, text);
    to_json(&osb_api::Storyboard::from(&storyboard))
}

fn inject_osu_events_op(value: &Value) -> String {
    let request: osb_api::InjectOsuEventsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let storyboard = request.storyboard.to_runtime();
    let layers = (!request.layers.is_empty()).then_some(request.layers.as_slice());
    let lines = osb_runtime::optimize::export_osu_events(&storyboard, &export, layers);
    to_json(&StringResult {
        value: osb_runtime::optimize::inject_osu_events(&request.osu, &lines),
    })
}

fn export_osu_op(value: &Value) -> String {
    let request: ExportOsuRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let runtime = request.beatmap.to_runtime();
    to_json(&ExportOsuResult {
        text: osb_runtime::mapset::export_osu(&runtime),
    })
}

fn import_osz_op(value: &Value) -> String {
    let request: OszImportRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::mapset::import_osz(&request.path, &request.output_dir) {
        Ok(manifest) => to_json(&manifest),
        Err(error) => error_json(&error),
    }
}

fn export_osz_op(value: &Value) -> String {
    let request: OszExportRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::mapset::export_osz(&request.output, &request.files) {
        Ok(manifest) => to_json(&manifest),
        Err(error) => error_json(&error),
    }
}

fn io_path_request(value: &Value) -> Result<PathRequest, String> {
    parse_request(value)
}

fn io_environment_op() -> String {
    to_json(&StringResult {
        value: osb_core::io_wasm::environment().as_str().to_string(),
    })
}

fn io_install_global_host_op() -> String {
    to_json(&StringResult {
        value: osb_core::io_wasm::install_from_global()
            .as_str()
            .to_string(),
    })
}

fn io_read_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::read(&request.path) {
        Ok(content) => to_json(&IoReadResult { content }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_read_string_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::read_string(&request.path) {
        Ok(value) => to_json(&StringResult { value }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_write_op(value: &Value) -> String {
    let request: IoWriteRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io::write_result(&request.path, &request.content) {
        Ok(result) => to_json(&IoWriteResult {
            written: result.written,
            content: result.content,
            filepath: osb_core::io_wasm::output_path(&request.path),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_write_string_op(value: &Value) -> String {
    let request: IoWriteTextRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io::write_string_result(&request.path, &request.content) {
        Ok(result) => to_json(&IoWriteTextResult {
            written: result.written,
            content: result.content,
            filepath: osb_core::io_wasm::output_path(&request.path),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_exists_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&BoolResult {
        value: osb_core::io_wasm::exists(&request.path),
    })
}

fn io_is_file_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&BoolResult {
        value: osb_core::io_wasm::is_file(&request.path),
    })
}

fn io_is_dir_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&BoolResult {
        value: osb_core::io_wasm::is_dir(&request.path),
    })
}

fn io_file_size_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::file_size(&request.path) {
        Ok(value) => to_json(&ScalarResult {
            value: value as f64,
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_list_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::list(&request.path) {
        Ok(entries) => to_json(&IoListResult { entries }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_create_dir_all_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::create_dir_all(&request.path) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_copy_op(value: &Value) -> String {
    let request: IoTransferRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::copy(&request.from, &request.to) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_rename_op(value: &Value) -> String {
    let request: IoTransferRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::rename(&request.from, &request.to) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_remove_file_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::remove_file(&request.path) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn io_remove_dir_all_op(value: &Value) -> String {
    let request = match io_path_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_core::io_wasm::remove_dir_all(&request.path) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn easing_value(value: &Value) -> String {
    let t = value.get("t").and_then(Value::as_f64).unwrap_or(0.0) as f32;
    to_json(&EasingResult {
        value: crate::json::easing_value(value).apply(t) as f64,
    })
}

fn fft_op(value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("fft requires `path`");
    };
    let time = value.get("time").and_then(Value::as_f64).unwrap_or(0.0);
    let magnitudes = value
        .get("magnitudes")
        .and_then(Value::as_u64)
        .unwrap_or(64) as usize;
    let easing = crate::json::easing(value);
    let cutoff = value.get("cutoff").and_then(Value::as_f64).unwrap_or(0.0);
    let frequency_cutoff = value.get("frequencyCutoff").and_then(Value::as_f64);
    let split_channels = value.get("splitChannels").and_then(Value::as_bool);
    let stretch = value.get("stretch").and_then(Value::as_f64);
    let floating_point_values = value
        .get("floatingPointValues")
        .and_then(Value::as_u64)
        .map(|count| count as usize);
    let length_multiplier = value
        .get("lengthMultiplier")
        .and_then(Value::as_u64)
        .map(|count| count as usize);
    let advanced = frequency_cutoff.is_some()
        || split_channels.is_some()
        || stretch.is_some()
        || floating_point_values.is_some()
        || length_multiplier.is_some();
    match AudioBuffer::from_wav_file(path) {
        Ok(audio) => {
            let magnitudes = if advanced {
                audio.get_fft_advanced(
                    time,
                    magnitudes,
                    easing,
                    frequency_cutoff.unwrap_or(0.0),
                    split_channels.unwrap_or(false),
                    stretch.unwrap_or(1.0),
                    floating_point_values.unwrap_or(1024),
                    length_multiplier.unwrap_or(10),
                )
            } else {
                audio.get_fft(time, magnitudes, easing, cutoff)
            };
            to_json(&FftResult { magnitudes })
        }
        Err(error) => error_json(&error.to_string()),
    }
}
fn curve_from_spec(spec: &CurveSpec) -> Result<Curve, String> {
    let points: Vec<Vec2> = spec.points.iter().map(|p| Vec2::new(p.x, p.y)).collect();
    match spec.kind {
        CurveKind::Linear => Ok(Curve::Polyline(points)),
        CurveKind::Quadratic => match points.as_slice() {
            [a, b, c] => Ok(Curve::Quadratic(*a, *b, *c)),
            _ => Err("a Quadratic curve needs exactly 3 points".to_string()),
        },
        CurveKind::Cubic => match points.as_slice() {
            [a, b, c, d] => Ok(Curve::Cubic(*a, *b, *c, *d)),
            _ => Err("a Cubic curve needs exactly 4 points".to_string()),
        },
        CurveKind::Bezier => Ok(Curve::Bezier(points)),
        CurveKind::CatmullRom => Ok(Curve::CatmullRom(points)),
        CurveKind::BSpline => Ok(Curve::BSpline {
            points,
            degree: spec.degree.unwrap_or(3) as usize,
        }),
        CurveKind::Nurbs => {
            let weights = spec
                .weights
                .clone()
                .unwrap_or_else(|| vec![1.0; points.len()]);
            if weights.len() != points.len() {
                return Err("a Nurbs curve needs one weight per point".to_string());
            }
            Ok(Curve::Nurbs {
                points,
                weights,
                degree: spec.degree.unwrap_or(3) as usize,
            })
        }
    }
}

pub(crate) fn request_filesystem(value: &Value) -> Result<osb_core::io::FilesystemContext, String> {
    match value.get("filesystem").and_then(Value::as_str) {
        Some(name) => osb_core::io::FilesystemContext::from_name(name)
            .ok_or_else(|| format!("unknown filesystem context: {name}")),
        None => Ok(osb_core::io::FilesystemContext::Native),
    }
}

fn parse_request<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn curve_length_op(value: &Value) -> String {
    let request: CurveRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.length(),
        }),
        Err(error) => error_json(&error),
    }
}

fn curve_flatten_op(value: &Value) -> String {
    let request: CurveRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&PointListResult {
            points: curve.flatten(),
        }),
        Err(error) => error_json(&error),
    }
}

fn curve_bounding_box_op(value: &Value) -> String {
    let request: CurveRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.bounding_box()),
        Err(error) => error_json(&error),
    }
}

fn curve_point_op(value: &Value) -> String {
    let request: CurvePointRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => {
            let point = if request.by_arc_length.unwrap_or(false) {
                curve.point_at_length(request.t)
            } else {
                curve.point_at(request.t)
            };
            to_json(&point)
        }
        Err(error) => error_json(&error),
    }
}

fn curve_tangent_op(value: &Value) -> String {
    let request: CurvePointRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.tangent_at(request.t)),
        Err(error) => error_json(&error),
    }
}

fn curve_sample_op(value: &Value) -> String {
    let request: CurveSampleRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => {
            let points: Vec<osb_api::math::Vector2> = curve
                .sample(request.count, request.by_arc_length.unwrap_or(false))
                .into_iter()
                .collect();
            to_json(&PointListResult { points })
        }
        Err(error) => error_json(&error),
    }
}

fn simplify_op(value: &Value) -> String {
    let request: SimplifyRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let points: Vec<Vec2> = request.points.iter().map(|p| Vec2::new(p.x, p.y)).collect();
    let points: Vec<osb_api::math::Vector2> = osb_core::curve::simplify(&points, request.tolerance)
        .into_iter()
        .collect();
    to_json(&PointListResult { points })
}

fn curve_normal_op(value: &Value) -> String {
    let request: CurvePointRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.normal_at(request.t)),
        Err(error) => error_json(&error),
    }
}

fn curve_curvature_op(value: &Value) -> String {
    let request: CurvePointRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.curvature_at(request.t),
        }),
        Err(error) => error_json(&error),
    }
}

fn curve_distance_to_op(value: &Value) -> String {
    let request: CurveDistanceRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.distance_to_point(Vec2::new(request.point.x, request.point.y)),
        }),
        Err(error) => error_json(&error),
    }
}

fn curve_offset_op(value: &Value) -> String {
    let request: CurveOffsetRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => {
            let points: Vec<osb_api::math::Vector2> =
                curve.offset(request.distance).into_iter().collect();
            to_json(&PointListResult { points })
        }
        Err(error) => error_json(&error),
    }
}

fn curve_arc_op(value: &Value) -> String {
    let request: ArcRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let points: Vec<osb_api::math::Vector2> = osb_core::curve::arc_points(
        Vec2::new(request.center.x, request.center.y),
        request.radius,
        request.start_angle,
        request.sweep_angle,
        request.count.unwrap_or(64) as usize,
    )
    .into_iter()
    .collect();
    to_json(&PointListResult { points })
}

fn curve_ellipse_op(value: &Value) -> String {
    let request: EllipseRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let points: Vec<osb_api::math::Vector2> = osb_core::curve::ellipse_points(
        Vec2::new(request.center.x, request.center.y),
        request.radius_x,
        request.radius_y,
        request.count.unwrap_or(64) as usize,
    )
    .into_iter()
    .collect();
    to_json(&PointListResult { points })
}

fn curve_fit_op(value: &Value) -> String {
    let request: FitRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let points: Vec<Vec2> = request
        .points
        .iter()
        .map(|point| Vec2::new(point.x, point.y))
        .collect();
    let curves = osb_core::curve::fit_curve(&points, request.tolerance)
        .into_iter()
        .map(|segment| CurveSpec {
            kind: CurveKind::Cubic,
            points: segment.into_iter().collect(),
            weights: None,
            degree: None,
        })
        .collect();
    to_json(&FitResult { curves })
}

fn curve_stroke_op(value: &Value) -> String {
    let request: StrokeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let points: Vec<Vec2> = request
        .points
        .iter()
        .map(|point| Vec2::new(point.x, point.y))
        .collect();
    let outline: Vec<osb_api::math::Vector2> =
        osb_core::curve::stroke_outline(&points, request.width, request.closed.unwrap_or(false))
            .into_iter()
            .collect();
    to_json(&PointListResult { points: outline })
}

fn curve_boolean_op(value: &Value) -> String {
    let request: BooleanRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let subject: Vec<Vec2> = request
        .subject
        .iter()
        .map(|point| Vec2::new(point.x, point.y))
        .collect();
    let clip: Vec<Vec2> = request
        .clip
        .iter()
        .map(|point| Vec2::new(point.x, point.y))
        .collect();
    let contours = osb_core::curve::boolean(&subject, &clip, request.operation);
    to_json(&ContourListResult { contours })
}

fn line_intersect_op(value: &Value) -> String {
    let request: LineIntersectRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let point = osb_core::curve::line_intersection(
        Vec2::new(request.a1.x, request.a1.y),
        Vec2::new(request.a2.x, request.a2.y),
        Vec2::new(request.b1.x, request.b1.y),
        Vec2::new(request.b2.x, request.b2.y),
    );
    to_json(&OptionalPointResult { point })
}

fn diagnose_osb_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("diagnoseOsb requires `text`");
    };
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, text);
    let mut diagnostics = osb_runtime::diagnostics::diagnose_storyboard(&storyboard);
    diagnostics.extend(osb_runtime::diagnostics::diagnose_osb_text(text));
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}

fn diagnose_osu_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("diagnoseOsu requires `text`");
    };
    match parse_osu(text) {
        Ok(beatmap) => {
            let diagnostics = osb_runtime::diagnostics::diagnose_beatmap(&beatmap);
            to_json(&osb_runtime::diagnostics::summarize(diagnostics))
        }
        Err(error) => error_json(&error.to_string()),
    }
}

fn diagnose_storyboard_model_op(value: &Value) -> String {
    let request: osb_api::runtime_classes::DiagnoseStoryboardRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let storyboard = request.storyboard.to_runtime();
    let diagnostics = osb_runtime::diagnostics::diagnose_storyboard(&storyboard);
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}

fn frame_stats_op(value: &Value) -> String {
    let request: osb_api::runtime_classes::FrameStatsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let storyboard = request.storyboard.to_runtime();
    let options = request.options.unwrap_or_default();
    let report = osb_runtime::diagnostics::analyze_frames(&storyboard, &options);
    let diagnostics =
        osb_runtime::diagnostics::summarize(osb_runtime::diagnostics::diagnose_frames(&report));
    to_json(&osb_api::runtime_classes::FrameStatsResult {
        report,
        diagnostics,
    })
}

fn diagnose_beatmap_model_op(value: &Value) -> String {
    let request: osb_api::runtime_classes::DiagnoseBeatmapRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let beatmap = request.beatmap.to_runtime();
    let diagnostics = osb_runtime::diagnostics::diagnose_beatmap(&beatmap);
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}

fn beatmap_timing_point_at(value: &Value) -> String {
    let request: BeatmapTimeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let beatmap = request.beatmap.to_runtime();
    match beatmap.timing_point_at(request.time) {
        Some(point) => to_json(&ControlPoint::from(point)),
        None => error_json("no active timing point"),
    }
}

fn beatmap_control_point_at(value: &Value) -> String {
    let request: BeatmapTimeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let beatmap = request.beatmap.to_runtime();
    to_json(&OptionalControlPointResult {
        control_point: beatmap
            .control_point_at(request.time)
            .map(ControlPoint::from),
    })
}

fn beatmap_bpm_at(value: &Value) -> String {
    let request: BeatmapTimeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&ScalarResult {
        value: request.beatmap.to_runtime().bpm_at(request.time),
    })
}

fn beatmap_beat_duration_at(value: &Value) -> String {
    let request: BeatmapTimeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&ScalarResult {
        value: request.beatmap.to_runtime().beat_duration_at(request.time),
    })
}

fn beatmap_hit_object_count(value: &Value) -> String {
    let request: osb_api::runtime_classes::BeatmapValueRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&ScalarResult {
        value: request.beatmap.to_runtime().hit_objects.len() as f64,
    })
}

fn beatmap_info(value: &Value) -> String {
    let request: osb_api::BeatmapValueRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&request.beatmap)
}

fn beatmap_difficulty_range(value: &Value) -> String {
    let request: DifficultyRangeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&ScalarResult {
        value: osb_runtime::mapset::Beatmap::difficulty_range(
            request.difficulty,
            request.min,
            request.mid,
            request.max,
        ),
    })
}

fn beatmap_hit_objects(value: &Value) -> String {
    let request: osb_api::BeatmapValueRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&HitObjectsResult {
        hit_objects: request.beatmap.hit_objects,
    })
}

fn beatmap_control_points(value: &Value) -> String {
    let request: osb_api::BeatmapValueRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&ControlPointsResult {
        control_points: request.beatmap.timing_points,
    })
}

fn beatmap_timing_points(value: &Value) -> String {
    let request: osb_api::BeatmapValueRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&TimingPointsResult {
        timing_points: request
            .beatmap
            .timing_points
            .into_iter()
            .filter(|point| point.timing_change)
            .collect(),
    })
}

fn beatmap_timing_ticks(value: &Value) -> String {
    let request: TimingTickRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let beatmap = request.beatmap.to_runtime();
    let ticks: Vec<TimingTick> = beatmap
        .timing_ticks(request.start_time, request.end_time, request.snap_divisor)
        .iter()
        .map(TimingTick::from)
        .collect();
    to_json(&TimingTicksResult { ticks })
}

fn control_point_bpm(value: &Value) -> String {
    let request: ControlPointValueRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&ScalarResult {
        value: request.control_point.bpm,
    })
}

fn control_point_is_inherited(value: &Value) -> String {
    let request: ControlPointValueRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&BoolResult {
        value: !request.control_point.timing_change,
    })
}

fn optimize_osb_op(value: &Value) -> String {
    let request: OptimizeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, &request.text);
    let options = optimize_options(&request.options);
    let stats = osb_runtime::optimize::optimize_storyboard(&mut storyboard, &options);
    let osb = osb_runtime::optimize::export_osb_with_settings(&storyboard, &export);
    to_json(&OptimizeResult { osb, stats })
}

fn optimize_storyboard_op(value: &Value) -> String {
    let request: OptimizeStoryboardRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let mut storyboard = request.storyboard.to_runtime();
    let options = optimize_options(&request.options);
    let stats = osb_runtime::optimize::optimize_storyboard(&mut storyboard, &options);
    let osb = osb_runtime::optimize::export_osb_with_settings(&storyboard, &export);
    to_json(&OptimizeResult { osb, stats })
}

fn wire_keyframes(
    keys: Vec<osb_api::storyboarding2d::ChannelKeyframe>,
) -> Vec<osb_runtime::animations::Keyframe<Vec<f64>>> {
    keys.into_iter()
        .map(|key| osb_runtime::animations::Keyframe {
            time: key.time,
            value: key.value,
            easing: key.easing.unwrap_or_default(),
        })
        .collect()
}

fn keyframes_result(keys: Vec<osb_runtime::animations::Keyframe<Vec<f64>>>) -> String {
    let keyframes = keys
        .into_iter()
        .map(|key| osb_api::storyboarding2d::ChannelKeyframe {
            time: key.time,
            value: key.value,
            easing: (key.easing != osb_api::OsbEasing::None).then_some(key.easing),
        })
        .collect();
    to_json(&osb_api::KeyframesResult { keyframes })
}

fn reduce_keyframes_op(value: &Value) -> String {
    let request: osb_api::OptimizeReduceKeyframesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let sampling = request.sampling.unwrap_or_default().to_runtime();
    keyframes_result(osb_runtime::command_reduce::reduce_keyframes(
        wire_keyframes(request.keyframes),
        &sampling,
    ))
}

fn smooth_keyframes_op(value: &Value) -> String {
    let request: osb_api::OptimizeSmoothKeyframesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    keyframes_result(osb_runtime::command_reduce::smooth_keyframes(
        wire_keyframes(request.keyframes),
        &request.smoothing.unwrap_or_default(),
    ))
}

fn reduce_commands_op(value: &Value) -> String {
    let request: osb_api::OptimizeReduceCommandsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let sampling = request.sampling.unwrap_or_default();
    let mut storyboard = request.storyboard.to_runtime();
    let stats = osb_runtime::command_reduce::reduce_storyboard_commands(
        &mut storyboard,
        &sampling.to_runtime(request.time_step),
        sampling.finest_time_step(request.time_step),
    );
    to_json(&osb_api::OptimizeReduceCommandsResult {
        storyboard: osb_api::Storyboard::from(&storyboard),
        commands_before: stats.commands_before,
        commands_after: stats.commands_after,
        channels_reduced: stats.channels_reduced,
    })
}

fn export_osb_op(value: &Value) -> String {
    let request: ExportOsbRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, &request.text);
    to_json(&StringResult {
        value: osb_runtime::optimize::export_osb_with_settings(&storyboard, &export),
    })
}

fn export_storyboard_model_op(value: &Value) -> String {
    let request: ExportStoryboardRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let storyboard = request.storyboard.to_runtime();
    to_json(&StringResult {
        value: osb_runtime::optimize::export_osb_with_settings(&storyboard, &export),
    })
}

fn optimize_options(options: &OptimizeOptions) -> osb_runtime::optimize::OptimizeOptions {
    osb_runtime::optimize::OptimizeOptions {
        remove_redundant: options.remove_redundant.unwrap_or(false),
        deduplicate: options.deduplicate.unwrap_or(false),
        merge_adjacent: options.merge_adjacent.unwrap_or(false),
        split_threshold: options.split_threshold,
        flatten_loops: options.flatten_loops.unwrap_or(false),
        flatten_triggers: options.flatten_triggers.unwrap_or(false),
        deduplicate_sprites: options.deduplicate_sprites.unwrap_or(false),
        sort_sprites: options.sort_sprites.unwrap_or(false),
        remove_invisible_sprites: options.remove_invisible_sprites.unwrap_or(false),
    }
}

fn optimize_osu_op(value: &Value) -> String {
    let request: OptimizeOsuRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::mapset::optimize_osu(&request.text) {
        Ok((text, before, after)) => to_json(&OptimizeOsuResult {
            text,
            stats: OptimizeOsuStats {
                timing_points_before: before,
                timing_points_after: after,
                timing_points_removed: before.saturating_sub(after),
            },
        }),
        Err(error) => error_json(&error),
    }
}

fn image_info_op(value: &Value) -> String {
    let request: PathRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image::image_info(&request.path) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

fn image_process_op(value: &Value) -> String {
    let request: ImageProcessRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image::process(&request.path, &request.output, &request.options) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

fn render_shapes_op(value: &Value) -> String {
    let request: RenderShapesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::render(&request) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

fn pack_atlas_op(value: &Value) -> String {
    let request: osb_api::AtlasRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::pack_atlas(&request) {
        Ok(result) => to_json(&result),
        Err(error) => error_json(&error),
    }
}

fn media_info_op(value: &Value) -> String {
    let request: PathRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::media_info(&request.path) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

fn extract_frames_op(value: &Value) -> String {
    let request: ExtractFramesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::extract_frames(&request) {
        Ok(result) => to_json(&result),
        Err(error) => error_json(&error),
    }
}

fn encode_video_op(value: &Value) -> String {
    let request: EncodeVideoRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::encode_video(&request) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

fn extract_audio_op(value: &Value) -> String {
    let request: ExtractAudioRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::extract_audio(&request) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error),
    }
}

fn export_storyboard_op(value: &Value) -> String {
    let request: StoryboardVideoRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::export_storyboard_video(&request) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

/// Parse a `Command.create*` request and build its command.
fn command_factory<T: serde::de::DeserializeOwned>(
    value: &Value,
    build: impl FnOnce(T) -> osb_api::StoryboardCommand,
) -> String {
    match serde_json::from_value::<T>(value.clone()) {
        Ok(request) => serde_json::to_string(&build(request)).unwrap_or_default(),
        Err(error) => {
            serde_json::json!({ "error": format!("invalid command request: {error}") }).to_string()
        }
    }
}

/// Parse an `Image.<effect>` request, apply the one effect and write the result.
fn image_effect_op<T: serde::de::DeserializeOwned>(
    value: &Value,
    options: impl FnOnce(T) -> (String, String, osb_image::ImageOptions),
) -> String {
    let request: T = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let (path, output, options) = options(request);
    match osb_image::process(&path, &output, &options) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

/// Validate a value-factory request and return it with its defaults filled in.
fn echo_value<T: serde::de::DeserializeOwned + serde::Serialize>(value: &Value) -> String {
    match parse_request::<T>(value) {
        Ok(request) => to_json(&request),
        Err(error) => error_json(&error),
    }
}

fn text_measure_op(value: &Value) -> String {
    let request: osb_api::TextMeasureRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::text::load_font(&request.style.font) {
        Ok(font) => to_json(&osb_image_gen::text::measure(
            &font,
            &request.text,
            &request.style,
        )),
        Err(error) => error_json(&error),
    }
}

fn text_render_op(value: &Value) -> String {
    let request: osb_api::TextRenderRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::text::render(&request.text, &request.style, &request.output) {
        Ok(image) => to_json(&image),
        Err(error) => error_json(&error),
    }
}

fn text_render_units_op(value: &Value) -> String {
    let request: osb_api::TextUnitsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::text::render_units(&request) {
        Ok(result) => to_json(&result),
        Err(error) => error_json(&error),
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn reports_the_version() {
        let value: Value = serde_json::from_str(&exec(r#"{"op":"Engine.version"}"#)).unwrap();
        assert_eq!(value["version"], env!("CARGO_PKG_VERSION"));
    }

    #[test]
    fn exposes_storyboard_field_and_playfield_conventions() {
        let call = |op: &str| -> Value {
            serde_json::from_str(&exec(&serde_json::json!({ "op": op }).to_string())).unwrap()
        };
        let compact = call("StoryboardField.getSizeCompact");
        assert_eq!(compact["x"], 640.0);
        assert_eq!(compact["y"], 480.0);
        let widescreen = call("StoryboardField.getSizeWidescreen");
        assert_eq!(widescreen["x"], 854.0);
        assert_eq!(widescreen["y"], 480.0);
        let bounds = call("StoryboardField.getBoundsWidescreen");
        assert_eq!(bounds["min"]["x"], -107.0);
        assert_eq!(bounds["max"]["x"], 747.0);

        let playfield = call("OsuPlayfield.getSize");
        assert_eq!(playfield["x"], 512.0);
        assert_eq!(playfield["y"], 384.0);
        let storyboard = call("OsuPlayfield.getStoryboardSize");
        assert_eq!(storyboard["x"], 640.0);
        assert_eq!(storyboard["y"], 480.0);
        let storyboard_widescreen = call("OsuPlayfield.getStoryboardWidescreenSize");
        assert_eq!(storyboard_widescreen["x"], 854.0);
        assert_eq!(storyboard_widescreen["y"], 480.0);
        let offset = call("OsuPlayfield.getStoryboardOffset");
        assert_eq!(offset["x"], 64.0);
        assert_eq!(offset["y"], 56.0);
        assert_eq!(
            call("OsuPlayfield.getHitobjectStackingOffset")["value"],
            6.4
        );
        assert_eq!(call("OsuPlayfield.getObjectRadius")["value"], 64.0);
        let bounds = call("OsuPlayfield.getStoryboardWidescreenBounds");
        assert_eq!(bounds["min"]["x"], -107.0);
        assert_eq!(bounds["max"]["x"], 747.0);
    }

    #[test]
    fn parses_a_beatmap_summary() {
        let request = serde_json::json!({
            "op": "Parsing.parseOsu",
            "text": "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\
                     [TimingPoints]\n0,500,4,2,1,100,1,0\n\
                     [HitObjects]\n256,192,1000,1,0\n"
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["audioFilename"], "song.mp3");
        assert_eq!(value["timingPoints"][0]["beatDuration"], 500.0);
        assert_eq!(value["timingPoints"][0]["bpm"], 120.0);
        assert_eq!(value["hitObjects"][0]["kind"], "Circle");
        assert_eq!(value["sliderMultiplier"], 1.4);
    }

    #[test]
    fn parses_an_osb_summary() {
        let request = serde_json::json!({
            "op": "Parsing.parseOsb",
            "text": "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n"
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["spriteCount"], 1);
    }

    #[test]
    fn rejects_unknown_operations() {
        let value: Value = serde_json::from_str(&exec(r#"{"op":"nope"}"#)).unwrap();
        assert!(value["error"].is_string());
    }

    #[test]
    fn rejects_sprite_creation_outside_generators_layers_and_groups() {
        for op in [
            "Scene2d.createSprite",
            "Scene3d.createSprite",
            "Sprite2d.create",
            "Sprite3d.create",
        ] {
            let request = serde_json::json!({ "op": op }).to_string();
            let value: Value = serde_json::from_str(&exec(&request)).unwrap();
            assert!(
                value["error"].is_string(),
                "{op} should be rejected: {value}"
            );
        }
    }

    #[test]
    fn measures_a_curve() {
        let request = serde_json::json!({
            "op": "Curve.length",
            "curve": { "kind": "Linear", "points": [{ "x": 0.0, "y": 0.0 }, { "x": 100.0, "y": 0.0 }] }
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["value"], 100.0);

        let request = serde_json::json!({
            "op": "Curve.boundingBox",
            "curve": { "kind": "Quadratic", "points": [
                { "x": 0.0, "y": 0.0 }, { "x": 50.0, "y": 100.0 }, { "x": 100.0, "y": 0.0 }
            ] }
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["min"]["x"], 0.0);
        assert_eq!(value["max"]["x"], 100.0);
        assert!((value["max"]["y"].as_f64().unwrap() - 50.0).abs() < 1e-6);
    }

    #[test]
    fn queries_and_samples_a_curve() {
        let curve = serde_json::json!({ "kind": "Linear", "points": [
            { "x": 0.0, "y": 0.0 }, { "x": 100.0, "y": 0.0 }
        ] });

        let request =
            serde_json::json!({ "op": "Curve.point", "curve": curve, "t": 0.5 }).to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["x"], 50.0);
        assert_eq!(value["y"], 0.0);

        let request =
            serde_json::json!({ "op": "Curve.tangent", "curve": curve, "t": 0.5 }).to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!((value["x"].as_f64().unwrap() - 1.0).abs() < 1e-6);

        let request =
            serde_json::json!({ "op": "Curve.sample", "curve": curve, "count": 3 }).to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["points"].as_array().unwrap().len(), 3);
        assert_eq!(value["points"][2]["x"], 100.0);
    }

    #[test]
    fn simplifies_a_polyline() {
        let request = serde_json::json!({
            "op": "Curve.simplify",
            "points": [
                { "x": 0.0, "y": 0.0 }, { "x": 1.0, "y": 0.05 },
                { "x": 2.0, "y": 0.0 }, { "x": 3.0, "y": 0.0 }
            ],
            "tolerance": 0.1
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["points"].as_array().unwrap().len(), 2);
        assert_eq!(value["points"][1]["x"], 3.0);
    }

    #[test]
    fn reports_curve_normal_curvature_distance_and_offset() {
        let curve = serde_json::json!({ "kind": "Linear", "points": [
            { "x": 0.0, "y": 0.0 }, { "x": 100.0, "y": 0.0 }
        ] });

        let request =
            serde_json::json!({ "op": "Curve.normal", "curve": curve, "t": 0.5 }).to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!(value["x"].as_f64().unwrap().abs() < 1e-6);
        assert!((value["y"].as_f64().unwrap().abs() - 1.0).abs() < 1e-6);

        let request =
            serde_json::json!({ "op": "Curve.curvature", "curve": curve, "t": 0.5 }).to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!(value["value"].as_f64().unwrap().abs() < 1e-6);

        let request = serde_json::json!({
            "op": "Curve.distanceTo",
            "curve": curve,
            "point": { "x": 50.0, "y": 10.0 }
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!((value["value"].as_f64().unwrap() - 10.0).abs() < 1e-6);

        let request = serde_json::json!({ "op": "Curve.offset", "curve": curve, "distance": 5.0 })
            .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["points"].as_array().unwrap().len(), 2);
        assert!((value["points"][0]["y"].as_f64().unwrap().abs() - 5.0).abs() < 1e-6);
    }

    #[test]
    fn diagnoses_artifacts() {
        let request = serde_json::json!({
            "op": "Diagnostics.diagnoseOsb",
            "text": "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,100,0,1\n"
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!(value["diagnostics"].is_array());
        assert!(value["errorCount"].is_number());

        let request = serde_json::json!({
            "op": "Diagnostics.diagnoseOsu",
            "text": "osu file format v14\n\n[General]\nAudioFilename: \nMode: 0\n"
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!(value["diagnostics"].is_array());
        assert!(value["errorCount"].as_u64().unwrap() >= 1);
    }

    #[test]
    fn builds_scene_objects_and_generates_a_scene() {
        let sprite: Value = serde_json::from_str(&crate::scene_ops::scene3d_create_sprite(
            &serde_json::json!({ "texturePath": "sb/dot.png", "origin": 4 }),
        ))
        .unwrap();
        assert_eq!(sprite["kind"], "sprite", "{sprite}");
        let sprite = sprite.clone();

        let request = serde_json::json!({
            "op": "Object3d.addChild",
            "object": { "kind": "group", "name": "root" },
            "child": sprite
        })
        .to_string();
        let node: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(node["children"].as_array().unwrap().len(), 1);

        let request = serde_json::json!({
            "op": "Generator.generateScene",
            "scene": {
                "scene3d": {
                    "nodes": [node],
                    "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                    "options": { "endTime": 0 }
                }
            }
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!(value["layers"].is_array(), "{value}");
        let sprites = value["layers"]
            .as_array()
            .unwrap()
            .iter()
            .flat_map(|layer| layer["sprites"].as_array().unwrap())
            .count();
        assert_eq!(sprites, 1);
    }

    #[test]
    fn parses_meshes_and_lays_out_text() {
        let request = serde_json::json!({
            "op": "Parsing.parseObj",
            "text": "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n",
            "parseOptions": { "spritePath": "sb/tri.png", "bitmapSize": [64, 64] }
        })
        .to_string();
        let attr: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(attr["kind"], "mesh");
        assert_eq!(attr["vertices"].as_array().unwrap().len(), 3);
        assert_eq!(attr["faces"][0]["indices"], serde_json::json!([0, 1, 2]));

        let request = serde_json::json!({
            "op": "Text.layout",
            "text": "ab",
            "atlas": {
                "lineHeight": 10,
                "glyphs": {
                    "a": { "sprite": "sb/a.png", "width": 10, "height": 10 },
                    "b": { "sprite": "sb/b.png", "width": 10, "height": 10 }
                }
            }
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["glyphs"].as_array().unwrap().len(), 2);
        assert_eq!(value["glyphs"][1]["position"][0], 10.0);
    }

    #[test]
    fn samples_scene_cameras_and_objects() {
        let request = serde_json::json!({
            "op": "Camera3d.stateAt",
            "camera": {
                "kind": "orthographic",
                "position": [{ "time": 0, "value": [0, 0, 5] }],
                "viewHeight": [{ "time": 0, "value": 480 }]
            },
            "time": 0
        })
        .to_string();
        let state: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert!((state["focusDistance"].as_f64().unwrap() - 1.6).abs() < 1e-6);

        let request = serde_json::json!({
            "op": "Object3d.stateAt",
            "node": {
                "kind": "group",
                "position": [{ "time": 0, "value": [2, 3, 4] }],
                "color": [{ "time": 0, "value": [1, 0.5, 0.25, 1] }]
            },
            "time": 0
        })
        .to_string();
        let state: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(state["worldTransform"]["m"][12], 2.0);
        assert_eq!(state["color"]["g"], 0.5);
    }

    #[test]
    fn reads_beatmap_values() {
        let beatmap = serde_json::json!({
            "formatVersion": 14,
            "id": 0,
            "audioFilename": "song.mp3",
            "title": "T",
            "artist": "A",
            "creator": "C",
            "version": "V",
            "mode": 0,
            "approachRate": 5,
            "circleSize": 5,
            "overallDifficulty": 5,
            "hpDrainRate": 5,
            "sliderMultiplier": 1.4,
            "sliderTickRate": 1,
            "stackLeniency": 0.7,
            "comboColors": [],
            "backgroundPath": null,
            "bookmarks": [],
            "breaks": [],
            "timingPoints": [{ "time": 0, "beatDuration": 500, "speedMultiplier": 1, "bpm": 120, "beatPerMeasure": 4, "sampleSet": "Normal", "customSampleSet": 0, "volume": 100, "timingChange": true, "isKiai": false, "omitFirstBarLine": false, "effectFlags": 0 }],
            "hitObjects": []
        });
        let request = serde_json::json!({
            "op": "Beatmap.bpmAt",
            "beatmap": beatmap,
            "time": 100
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["value"], 120.0);
    }

    #[test]
    fn optimizes_a_storyboard() {
        let request = serde_json::json!({
            "op": "Optimize.optimizeOsb",
            "text": "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n",
            "options": { "deduplicate": true }
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        assert_eq!(value["stats"]["deduplicated"], 1);
        assert!(value["osb"].as_str().unwrap().contains("Sprite,Foreground"));
    }
    #[test]
    fn every_openapi_operation_is_dispatched() {
        let spec: Value = serde_json::from_str(&osb_api::openapi_json()).unwrap();
        let mut runtime = crate::runtime::OsbTKRuntime::new(640.0, 480.0);
        let mut openapi_ops = std::collections::BTreeSet::new();
        for (_path, item) in spec["paths"].as_object().unwrap() {
            let op = item["post"]["operationId"].as_str().unwrap();
            openapi_ops.insert(op.to_string());
            let request = serde_json::json!({ "op": op }).to_string();
            let mut response = exec(&request);
            if response.contains("unknown op") {
                response = crate::runtime::runtime_exec(&mut runtime, &request);
            }
            assert!(
                !response.contains("unknown op") && !response.contains("unknown runtime op"),
                "OpenAPI operation is not dispatched: {op} -> {response}"
            );
        }

        let mut dispatched = std::collections::BTreeSet::new();
        for source in [include_str!("exec.rs"), include_str!("runtime.rs")] {
            for line in source
                .lines()
                .take_while(|line| !line.contains("#[cfg(test)]"))
            {
                if !line.contains("=>") && !line.contains(" | ") {
                    continue;
                }
                let mut quoted = false;
                for part in line.split('"').skip(1).step_by(2) {
                    quoted = !quoted;
                    if quoted
                        && part.contains('.')
                        && !part.bytes().any(|byte| byte.is_ascii_whitespace())
                    {
                        dispatched.insert(part.to_string());
                    }
                }
            }
        }
        let missing_from_openapi: Vec<_> = dispatched
            .iter()
            .filter(|op| !openapi_ops.contains(*op))
            .cloned()
            .collect();
        assert!(
            missing_from_openapi.is_empty(),
            "native operations missing from OpenAPI: {missing_from_openapi:?}"
        );
    }

    #[test]
    fn parses_a_beatmap_file() {
        let path = std::env::temp_dir().join("osbtk_parse_osu_file_test.osu");
        std::fs::write(
            &path,
            "osu file format v14\n\n[General]\nAudioFilename: file.mp3\n[Metadata]\nTitle:File\nArtist:Artist\nCreator:Creator\nVersion:Hard\n[TimingPoints]\n0,500,4,2,1,100,1,0\n[HitObjects]\n100,100,1000,1,0\n",
        )
        .unwrap();
        let response = exec(
            &serde_json::json!({ "op": "IO.importOsu", "path": path.to_string_lossy() })
                .to_string(),
        );
        let _ = std::fs::remove_file(&path);
        let value: Value = serde_json::from_str(&response).unwrap();
        assert_eq!(value["audioFilename"], "file.mp3");
        assert_eq!(value["title"], "File");
    }

    #[test]
    fn parses_resolves_and_detects_source_operations() {
        let orientation = exec(
            &serde_json::json!({
                "op": "Orientation.resolve",
                "orientation": { "mode": "legacy", "axis": "unitX" },
                "context": {
                    "wvp": { "m": [1.0,0.0,0.0,0.0, 0.0,1.0,0.0,0.0, 0.0,0.0,1.0,0.0, 0.0,0.0,0.0,1.0] },
                    "camera": {
                        "viewProjection": { "m": [1.0,0.0,0.0,0.0, 0.0,1.0,0.0,0.0, 0.0,0.0,1.0,0.0, 0.0,0.0,0.0,1.0] },
                        "aspectRatio": 1.0,
                        "focusDistance": 1.0,
                        "resolutionScale": 1.0,
                        "nearClip": 0.0,
                        "nearFade": 0.0,
                        "farFade": 100.0,
                        "farClip": 100.0,
                        "dofFocus": 0.0,
                        "dofRange": 0.0,
                        "dofMaxBlur": 0.0
                    },
                    "spriteScale": { "x": 1.0, "y": 1.0 },
                    "worldScale": { "x": 1.0, "y": 1.0, "z": 1.0 },
                    "rotationXyz": { "x": 0.0, "y": 0.0, "z": 0.0 },
                    "w": 1.0
                }
            })
            .to_string(),
        );
        let orientation: Value = serde_json::from_str(&orientation).unwrap();
        assert!(!orientation["rotation"].is_null(), "{orientation}");

        let loop_result = exec(
            &serde_json::json!({
                "op": "Loop.detect",
                "samples": [
                    { "time": 0.0, "value": 0.0 },
                    { "time": 10.0, "value": 0.0 },
                    { "time": 20.0, "value": 0.0 },
                    { "time": 30.0, "value": 0.0 }
                ],
                "minPeriod": 10.0,
                "maxPeriod": 40.0,
                "tolerance": 0.001
            })
            .to_string(),
        );
        let loop_result: Value = serde_json::from_str(&loop_result).unwrap();
        assert_eq!(loop_result["detection"]["period"], 10.0);
    }
    #[test]
    fn queries_beatmap_lists_difficulty_and_ticks() {
        let beatmap = serde_json::json!({
            "formatVersion": 14,
            "id": 0,
            "audioFilename": "song.mp3",
            "title": "T",
            "artist": "A",
            "creator": "C",
            "version": "V",
            "mode": 0,
            "approachRate": 9,
            "circleSize": 5,
            "overallDifficulty": 5,
            "hpDrainRate": 5,
            "sliderMultiplier": 1.4,
            "sliderTickRate": 1,
            "stackLeniency": 0.7,
            "comboColors": [],
            "backgroundPath": null,
            "bookmarks": [],
            "breaks": [],
            "timingPoints": [
                { "time": 0, "beatDuration": 500, "speedMultiplier": 1, "bpm": 120, "beatPerMeasure": 4, "sampleSet": "Normal", "customSampleSet": 0, "volume": 100, "timingChange": true, "isKiai": false, "omitFirstBarLine": false, "effectFlags": 0 },
                { "time": 1000, "beatDuration": 0, "speedMultiplier": 2, "bpm": 0, "beatPerMeasure": 4, "sampleSet": "Normal", "customSampleSet": 0, "volume": 100, "timingChange": false, "isKiai": false, "omitFirstBarLine": false, "effectFlags": 0 }
            ],
            "hitObjects": []
        });
        let difficulty = exec(
            &serde_json::json!({
                "op": "Beatmap.difficultyRange",
                "difficulty": 9,
                "min": 1800,
                "mid": 1200,
                "max": 450
            })
            .to_string(),
        );
        let difficulty: Value = serde_json::from_str(&difficulty).unwrap();
        assert_eq!(difficulty["value"], 600.0);
        let info =
            exec(&serde_json::json!({ "op": "Beatmap.info", "beatmap": beatmap }).to_string());
        let info: Value = serde_json::from_str(&info).unwrap();
        assert_eq!(info["version"], "V");
        let controls = exec(
            &serde_json::json!({ "op": "Beatmap.controlPoints", "beatmap": beatmap }).to_string(),
        );
        let controls: Value = serde_json::from_str(&controls).unwrap();
        assert_eq!(controls["controlPoints"].as_array().unwrap().len(), 2);
        let timing = exec(
            &serde_json::json!({ "op": "Beatmap.timingPoints", "beatmap": beatmap }).to_string(),
        );
        let timing: Value = serde_json::from_str(&timing).unwrap();
        assert_eq!(timing["timingPoints"].as_array().unwrap().len(), 1);
        let ticks = exec(
            &serde_json::json!({
                "op": "Beatmap.timingTicks",
                "beatmap": beatmap,
                "startTime": 0,
                "endTime": 1000,
                "snapDivisor": 1
            })
            .to_string(),
        );
        let ticks: Value = serde_json::from_str(&ticks).unwrap();
        assert_eq!(ticks["ticks"].as_array().unwrap().len(), 2);
    }
    #[test]
    fn runs_typed_helper_operations() {
        let scaled = exec(
            &serde_json::json!({
                "op": "Keyframe.scaleKeyframes",
                "channel": { "keys": [
                    { "time": 0, "value": [1] },
                    { "time": 100, "value": [2] }
                ] },
                "factor": 3
            })
            .to_string(),
        );
        let scaled: Value = serde_json::from_str(&scaled).unwrap();
        assert_eq!(scaled["value"]["keys"][0]["value"][0], 3.0);
        assert_eq!(scaled["value"]["keys"][1]["value"][0], 6.0);

        let flattened = exec(
            &serde_json::json!({
                "op": "Keyframe.flatten",
                "channel": { "keys": [
                    { "time": 0, "value": [0, 2] },
                    { "time": 100, "value": [2, 4] }
                ] },
                "mode": "mean"
            })
            .to_string(),
        );
        let flattened: Value = serde_json::from_str(&flattened).unwrap();
        assert_eq!(
            flattened["value"]["keys"][0]["value"],
            serde_json::json!([1.0, 3.0])
        );

        let shifted = exec(
            &serde_json::json!({
                "op": "Command.shiftCommands",
                "commands": [{
                    "kind": "fade",
                    "startTime": 0,
                    "endTime": 100,
                    "easing": "None",
                    "start": { "kind": "scalar", "value": 0 },
                    "end": { "kind": "scalar", "value": 1 }
                }],
                "delta": 100
            })
            .to_string(),
        );
        let shifted: Value = serde_json::from_str(&shifted).unwrap();
        assert_eq!(shifted["value"][0]["startTime"], 100.0);
        assert_eq!(shifted["value"][0]["endTime"], 200.0);

        let lightened = exec(
            &serde_json::json!({
                "op": "Color.lighten",
                "color": { "r": 0.5, "g": 0.5, "b": 0.5, "a": 1.0 },
                "amount": 0.1
            })
            .to_string(),
        );
        let lightened: Value = serde_json::from_str(&lightened).unwrap();
        assert!(lightened["value"]["r"].as_f64().unwrap() > 0.5);

        let anchor = exec(
            &serde_json::json!({
                "op": "Origin.resolveAnchor",
                "origin": "Centre",
                "anchor": { "x": 10, "y": -5, "z": 0 },
                "width": 100,
                "height": 100
            })
            .to_string(),
        );
        let anchor: Value = serde_json::from_str(&anchor).unwrap();
        assert_eq!(anchor["value"]["x"], 60.0);
        assert_eq!(anchor["value"]["y"], 45.0);

        let eased = exec(
            &serde_json::json!({
                "op": "Easing.stretchEasing",
                "easing": "InQuad",
                "t": 50,
                "from": 0,
                "to": 100
            })
            .to_string(),
        );
        let eased: Value = serde_json::from_str(&eased).unwrap();
        assert!((eased["value"].as_f64().unwrap() - 0.25).abs() < 1e-6);

        let shifted_timeline = exec(
            &serde_json::json!({
                "op": "Timeline.shift",
                "timeline": { "clips": [{
                    "start": 0,
                    "channel": { "keys": [{ "time": 0, "value": [0] }] }
                }] },
                "delta": 100
            })
            .to_string(),
        );
        let shifted_timeline: Value = serde_json::from_str(&shifted_timeline).unwrap();
        assert_eq!(shifted_timeline["value"]["clips"][0]["start"], 100.0);
    }

    #[test]
    fn supports_g8_3d_rotation_sorting_lineex_and_camera_helpers() {
        let line = crate::scene_ops::line3d_ex_create(&serde_json::json!({
            "texturePath": "sb/body.png",
            "edgeSprite": "sb/edge.png",
            "capSprite": "sb/cap.png",
            "startThickness": 1.0,
            "endThickness": 3.0,
            "orientedCaps": true
        }));
        let line: Value = serde_json::from_str(&line).unwrap();
        assert_eq!(line["kind"], "lineEx");
        assert_eq!(line["index"], 0);
        assert_eq!(line["edgeSprite"], "sb/edge.png");
        assert_eq!(line["capSprite"], "sb/cap.png");
        assert_eq!(line["startThickness"][0]["value"], 1.0);
        assert_eq!(line["endThickness"][0]["value"], 3.0);

        let state = exec(
            &serde_json::json!({
                "op": "Object3d.stateAt",
                "time": 500.0,
                "node": {
                    "sprite": "sb/dot.png",
                    "rotationX": [
                        { "time": 0.0, "value": 0.0 },
                        { "time": 1000.0, "value": 1.0 }
                    ],
                    "orientation": [
                        { "time": 0.0, "value": [0.0, 0.0, 0.0, 1.0] }
                    ],
                    "sorter": "byIndex",
                    "drawBelowParent": true
                }
            })
            .to_string(),
        );
        let state: Value = serde_json::from_str(&state).unwrap();
        assert_eq!(state["time"], 500.0);
        assert!((state["rotationXyz"]["x"].as_f64().unwrap() - 0.5).abs() < 1e-6);
        let before = state["rotationBefore"]["x"].as_f64().unwrap();
        assert!((before - 0.4667).abs() < 1e-3, "before = {before}");

        let flipped = exec(
            &serde_json::json!({
                "op": "Mesh3d.rotationFlip",
                "state": state,
                "flip": true
            })
            .to_string(),
        );
        let flipped: Value = serde_json::from_str(&flipped).unwrap();
        assert!((flipped["rotationXyz"]["x"].as_f64().unwrap() + 0.5).abs() < 1e-6);

        let camera_input = serde_json::json!({
            "position": [{ "time": 0.0, "value": [0.0, 0.0, 5.0] }],
            "nearClip": [{ "time": 0.0, "value": 1.0 }],
            "farClip": [{ "time": 0.0, "value": 10.0 }]
        });
        let camera = exec(
            &serde_json::json!({
                "op": "Camera3d.stateAt",
                "time": 0.0,
                "camera": camera_input
            })
            .to_string(),
        );
        let camera: Value = serde_json::from_str(&camera).unwrap();
        let projected = exec(
            &serde_json::json!({
                "op": "Camera3d.toScreenSpace",
                "camera": camera,
                "transform": camera["viewProjection"],
                "point": { "x": 0.0, "y": 0.0, "z": 0.0 }
            })
            .to_string(),
        );
        let projected: Value = serde_json::from_str(&projected).unwrap();
        assert!((projected["x"].as_f64().unwrap() - 427.0).abs() < 1.0);
        assert!((projected["y"].as_f64().unwrap() - 240.0).abs() < 1.0);

        let linear = exec(
            &serde_json::json!({
                "op": "Camera3d.linearizeZ",
                "camera": camera,
                "z": 0.5
            })
            .to_string(),
        );
        let linear: Value = serde_json::from_str(&linear).unwrap();
        let expected = (2.0 * 1.0) / (10.0 + 1.0 - 0.5 * (10.0 - 1.0));
        assert!((linear["value"].as_f64().unwrap() - expected).abs() < 1e-6);

        let opacity = exec(
            &serde_json::json!({
                "op": "Camera3d.opacityAt",
                "camera": camera_input,
                "time": 0.0
            })
            .to_string(),
        );
        let opacity: Value = serde_json::from_str(&opacity).unwrap();
        assert!((opacity["value"].as_f64().unwrap() - 1.0).abs() < 1e-6);
    }

    #[test]
    fn exports_osb_with_writer_settings_and_direct_model_ops() {
        let text = "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",10.26,40.74\n M,0,0,100.4,10.55,20.45,30.25,40.75\n";
        let request = serde_json::json!({
            "op": "IO.exportOsb",
            "text": text,
            "exportSettings": {
                "useFloatForMove": false,
                "useFloatForTime": false,
                "numberPrecision": 1
            }
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&request)).unwrap();
        let osb = value["value"].as_str().unwrap();
        assert!(
            osb.contains("Sprite,Foreground,Centre,\"sb/dot.png\",10.3,40.7"),
            "{osb}"
        );
        assert!(osb.contains("M,0,0,100,11,20,30,41"), "{osb}");

        let optimized = serde_json::json!({
            "op": "Optimize.optimizeOsb",
            "text": text,
            "options": { "deduplicate": true },
            "exportSettings": { "numberFormat": "F2", "useFloatForTime": false }
        })
        .to_string();
        let value: Value = serde_json::from_str(&exec(&optimized)).unwrap();
        let osb = value["osb"].as_str().unwrap();
        assert!(osb.contains("10.26,40.74"), "{osb}");
        assert!(osb.contains("M,0,0,100,10.55,20.45,30.25,40.75"), "{osb}");
    }

    #[test]
    fn io_write_operations_return_content_and_filepath() {
        let root = osb_core::io::temp_dir().join(format!("osbtk-io-exec-{}", std::process::id()));
        let file = root.join("a.txt");
        let filepath = file.to_string_lossy().to_string();
        let root_path = root.to_string_lossy().to_string();
        let created: Value = serde_json::from_str(&exec(
            &serde_json::json!({ "op": "IO.createDirAll", "path": root_path }).to_string(),
        ))
        .unwrap();
        assert_eq!(created["ok"], true);

        let written: Value = serde_json::from_str(&exec(
            &serde_json::json!({
                "op": "IO.writeString",
                "path": filepath,
                "content": "hello"
            })
            .to_string(),
        ))
        .unwrap();
        assert_eq!(written["content"], "hello");
        assert_eq!(written["filepath"], filepath);
        assert_eq!(written["written"], true);

        let bytes: Value = serde_json::from_str(&exec(
            &serde_json::json!({
                "op": "IO.write",
                "path": format!("{filepath}.bin"),
                "content": [1, 2, 3]
            })
            .to_string(),
        ))
        .unwrap();
        assert_eq!(bytes["content"], serde_json::json!([1, 2, 3]));
        assert_eq!(bytes["filepath"], format!("{filepath}.bin"));

        let read: Value = serde_json::from_str(&exec(
            &serde_json::json!({ "op": "IO.readString", "path": filepath }).to_string(),
        ))
        .unwrap();
        assert_eq!(read["value"], "hello");

        let listed: Value = serde_json::from_str(&exec(
            &serde_json::json!({ "op": "IO.list", "path": root_path }).to_string(),
        ))
        .unwrap();
        assert_eq!(listed["entries"], serde_json::json!(["a.txt", "a.txt.bin"]));

        let _ =
            exec(&serde_json::json!({ "op": "IO.removeDirAll", "path": root_path }).to_string());

        let memory_path = format!("{root_path}-memory.txt");
        let memory_written: Value = serde_json::from_str(&exec(
            &serde_json::json!({
                "op": "IO.writeString",
                "path": memory_path,
                "content": "in-memory",
                "filesystem": "memory"
            })
            .to_string(),
        ))
        .unwrap();
        assert_eq!(memory_written["written"], false);
        assert_eq!(memory_written["content"], "in-memory");
        assert!(!std::path::Path::new(&memory_path).exists());
        let memory_read: Value = serde_json::from_str(&exec(
            &serde_json::json!({
                "op": "IO.readString",
                "path": memory_path,
                "filesystem": "memory"
            })
            .to_string(),
        ))
        .unwrap();
        assert_eq!(memory_read["value"], "in-memory");
        assert!(!std::path::Path::new(&memory_path).exists());
    }

    #[test]
    fn optimize_reduces_keyframes_and_commands_standalone() {
        let keys: Vec<Value> = (0..=10)
            .map(|i| serde_json::json!({ "time": i * 10, "value": [i, i * 2] }))
            .collect();
        let reduced: Value = serde_json::from_str(&exec(
            &serde_json::json!({ "op": "Optimize.reduceKeyframes", "keyframes": keys }).to_string(),
        ))
        .unwrap();
        assert_eq!(
            reduced["keyframes"].as_array().unwrap().len(),
            2,
            "{reduced}"
        );
        let smoothed: Value = serde_json::from_str(&exec(
            &serde_json::json!({ "op": "Optimize.smoothKeyframes", "keyframes": keys }).to_string(),
        ))
        .unwrap();
        assert_eq!(
            smoothed["keyframes"].as_array().unwrap().len(),
            11,
            "{smoothed}"
        );

        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", osb_runtime::storyboarding::OsbOrigin::Centre);
        for step in 0..10 {
            let t = step as f64 * 100.0;
            sprite.fade(
                t,
                t + 100.0,
                t / 1000.0,
                (t + 100.0) / 1000.0,
                osb_runtime::animations::OsbEasing::None,
            );
        }
        let model = osb_api::Storyboard::from(&storyboard);
        let result: Value = serde_json::from_str(&exec(
            &serde_json::json!({ "op": "Optimize.reduceCommands", "storyboard": model })
                .to_string(),
        ))
        .unwrap();
        assert_eq!(result["commandsBefore"], 10, "{result}");
        assert_eq!(result["commandsAfter"], 1, "{result}");
    }
}
