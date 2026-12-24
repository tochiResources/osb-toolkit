use serde::de::DeserializeOwned;
use serde_json::{json, Value};

use crate::error::Error;
use crate::models::{
    AtlasRequest, AtlasResult, Beatmap, BoolResult, BooleanOperation, Box2, ContourListResult,
    CurveSpec, DiagnosticReport, EasingResult, EncodeVideoRequest, ExportOsuResult,
    ExtractAudioRequest, ExtractFramesRequest, FftResult, FitResult, FrameResult, ImageInfo,
    ImageOptions, MediaInfo, MediaInfoRequest, OptimizeOptions, OptimizeOsuResult, OptimizeResult,
    OptionalPointResult, OsbEasing, OsbOrigin, OszManifest, ParseOsbResult, PointListResult,
    RenderShapesRequest, ScalarResult, Scene2d, Scene3d, Storyboard, StoryboardVideoRequest,
    Vector2, VersionResult,
};

/// The stateless SDK entry point: version, parsing, easing, FFT and the 3D bake.
pub struct Client;

impl Client {
    /// The native runtime version string.
    pub fn version() -> Result<String, Error> {
        Ok(call::<VersionResult>(json!({ "op": "Engine.version" }))?.version)
    }

    /// Parses a `.osu` beatmap into the typed model.
    pub fn parse_beatmap(text: &str) -> Result<Beatmap, Error> {
        call(json!({ "op": "Parsing.parseOsu", "text": text }))
    }

    /// Parses a `.osb` storyboard into a summary.
    pub fn parse_osb(text: &str) -> Result<ParseOsbResult, Error> {
        call(json!({ "op": "Parsing.parseOsb", "text": text }))
    }

    /// Serializes a beatmap back to `.osu` text.
    pub fn export_osu(beatmap: Beatmap) -> Result<ExportOsuResult, Error> {
        call(json!({ "op": "IO.exportOsu", "beatmap": beatmap }))
    }

    /// Extracts an `.osz` archive.
    pub fn import_osz(path: &str, output_dir: &str) -> Result<OszManifest, Error> {
        call(json!({
            "op": "IO.importOsz",
            "path": path,
            "outputDir": output_dir,
        }))
    }

    /// Packs files into an `.osz` archive.
    pub fn export_osz(output: &str, files: Vec<String>) -> Result<OszManifest, Error> {
        call(json!({ "op": "IO.exportOsz", "output": output, "files": files }))
    }

    /// Applies an easing function to a normalized time in `0..1`.
    pub fn apply_easing(easing: OsbEasing, t: f64) -> Result<f64, Error> {
        Ok(
            call::<EasingResult>(json!({ "op": "Easing.applyEasing", "easing": easing, "t": t }))?
                .value,
        )
    }

    /// Evaluates a CSS-style cubic-bezier easing (`CustomEasing`)
    /// with control points `(x1, y1)`, `(x2, y2)` at a normalized time.
    pub fn apply_cubic_bezier(x1: f64, y1: f64, x2: f64, y2: f64, t: f64) -> Result<f64, Error> {
        Self::easing_value(t, crate::models::CubicBezierEasing::new(x1, y1, x2, y2))
    }

    /// Evaluates a unified easing value (named easing or cubic-bezier) at a
    /// normalized time.
    pub fn easing_value(
        t: f64,
        easing: impl Into<crate::models::EasingValue>,
    ) -> Result<f64, Error> {
        let easing = easing.into();
        Ok(
            call::<EasingResult>(json!({ "op": "Easing.easingValue", "easing": easing, "t": t }))?
                .value,
        )
    }

    /// Reads FFT magnitudes from a `.wav` file.
    pub fn fft(path: &str, time: f64, magnitudes: usize) -> Result<FftResult, Error> {
        call(json!({ "op": "Audio.fft", "path": path, "time": time, "magnitudes": magnitudes }))
    }

    /// Bakes a 3D scene into a 2D storyboard (`Generator.generateScene`).
    pub fn generate_scene3d(scene: Scene3d) -> Result<Storyboard, Error> {
        call(json!({ "op": "Generator.generateScene", "scene": { "scene3d": scene } }))
    }

    /// Bakes a plain 2D scene into a storyboard (`Generator.generateScene`).
    pub fn generate_scene2d(scene: Scene2d) -> Result<Storyboard, Error> {
        call(json!({ "op": "Generator.generateScene", "scene": { "scene2d": scene } }))
    }

    /// Creates an empty 3D node.
    pub fn scene3d_create_node(
        request: crate::models::Node3dCreateRequest,
    ) -> Result<crate::models::Node3d, Error> {
        call(json!({
            "op": "Scene3d.createNode",
            "layer": request.layer,
            "name": request.name,
        }))
    }

    /// Appends a child node to a 3D scene's root list through a 3D object.
    pub fn scene3d_add_child(
        request: crate::models::Scene3dAddChildRequest,
    ) -> Result<crate::models::Scene3d, Error> {
        let mut scene = *request.scene;
        let object = json!({ "children": scene.nodes });
        let parent = call::<serde_json::Value>(json!({
            "op": "Object3d.addChild",
            "object": object,
            "child": request.child,
        }))?;
        if let Some(children) = parent.get("children").cloned() {
            scene.nodes = serde_json::from_value(children)?;
        }
        Ok(scene)
    }

    /// Appends children to a 3D scene's root list through a 3D object.
    pub fn scene3d_add_children(
        request: crate::models::Scene3dAddChildrenRequest,
    ) -> Result<crate::models::Scene3d, Error> {
        let mut scene = *request.scene;
        let object = json!({ "children": scene.nodes });
        let parent = call::<serde_json::Value>(json!({
            "op": "Object3d.addChildren",
            "object": object,
            "children": request.children,
        }))?;
        if let Some(children) = parent.get("children").cloned() {
            scene.nodes = serde_json::from_value(children)?;
        }
        Ok(scene)
    }

    /// Reads a 3D scene's keyframed span through a 3D object.
    pub fn scene3d_time_range(
        request: crate::models::Scene3dTimeRangeRequest,
    ) -> Result<crate::models::Scene3dTimeRangeResult, Error> {
        let object = json!({ "children": request.scene.nodes });
        let range = call::<crate::models::TimeRangeResult>(json!({
            "op": "Object3d.timeRange",
            "object": object,
        }))?;
        Ok(crate::models::Scene3dTimeRangeResult {
            start: range.start,
            end: range.end,
        })
    }

    /// Creates an empty 2D group node.
    pub fn scene2d_create_node(
        request: crate::models::Scene2dCreateNodeRequest,
    ) -> Result<crate::models::Node2d, Error> {
        call(json!({
            "op": "Scene2d.createNode",
            "name": request.name,
            "layer": request.layer,
        }))
    }

    /// Appends a child node to a 2D scene's root through a 2D object.
    pub fn scene2d_add_child(
        request: crate::models::Scene2dAddChildRequest,
    ) -> Result<crate::models::Scene2d, Error> {
        let mut scene = *request.scene;
        let root = scene.root.take().map(|root| *root).unwrap_or_default();
        let object = call::<crate::models::Node2d>(json!({
            "op": "Object2d.addChild",
            "object": root,
            "child": request.child,
        }))?;
        scene.root = Some(Box::new(object));
        Ok(scene)
    }

    /// Appends children to a 2D scene's root through a 2D object.
    pub fn scene2d_add_children(
        request: crate::models::Scene2dAddChildrenRequest,
    ) -> Result<crate::models::Scene2d, Error> {
        let mut scene = *request.scene;
        let root = scene.root.take().map(|root| *root).unwrap_or_default();
        let object = call::<crate::models::Node2d>(json!({
            "op": "Object2d.addChildren",
            "object": root,
            "children": request.children,
        }))?;
        scene.root = Some(Box::new(object));
        Ok(scene)
    }

    /// Reads a 2D scene's keyframed span through a 2D object.
    pub fn scene2d_time_range(
        request: crate::models::Scene2dTimeRangeRequest,
    ) -> Result<crate::models::Scene2dTimeRangeResult, Error> {
        let root = request
            .scene
            .root
            .as_ref()
            .map(|root| (**root).clone())
            .unwrap_or_default();
        let range = call::<crate::models::TimeRangeResult>(json!({
            "op": "Object2d.timeRange",
            "object": root,
        }))?;
        Ok(crate::models::Scene2dTimeRangeResult {
            start: range.start,
            end: range.end,
        })
    }

    /// Creates a 2D line node.
    pub fn line2d_create(
        request: crate::models::Line2dCreateRequest,
    ) -> Result<crate::models::Node2d, Error> {
        let mut value = json!({
            "op": "Line2d.create",
            "texturePath": request.texture_path,
        });
        if let Some(origin) = request.origin {
            value["origin"] = json!(origin);
        }
        if let Some(size) = request.bitmap_size {
            value["bitmapSize"] = json!(size);
        }
        call(value)
    }

    /// Creates a 2D triangle node.
    pub fn triangle2d_create(
        request: crate::models::Triangle2dCreateRequest,
    ) -> Result<crate::models::Node2d, Error> {
        let mut value = json!({
            "op": "Triangle2d.create",
            "texturePath": request.texture_path,
        });
        if let Some(origin) = request.origin {
            value["origin"] = json!(origin);
        }
        if let Some(size) = request.bitmap_size {
            value["bitmapSize"] = json!(size);
        }
        call(value)
    }

    /// Creates a 2D mesh node.
    pub fn mesh2d_create(
        request: crate::models::Mesh2dCreateRequest,
    ) -> Result<crate::models::Node2d, Error> {
        let mut value = json!({ "op": "Mesh2d.create" });
        if let Some(name) = request.name {
            value["name"] = json!(name);
        }
        if let Some(path) = request.texture_path {
            value["texturePath"] = json!(path);
        }
        if let Some(origin) = request.origin {
            value["origin"] = json!(origin);
        }
        if let Some(size) = request.bitmap_size {
            value["bitmapSize"] = json!(size);
        }
        call(value)
    }

    /// The arc length of a curve.
    pub fn curve_length(curve: CurveSpec) -> Result<f64, Error> {
        Ok(call::<ScalarResult>(json!({ "op": "Curve.length", "curve": curve }))?.value)
    }

    /// The axis-aligned bounding box of a curve.
    pub fn curve_bounding_box(curve: CurveSpec) -> Result<Box2, Error> {
        call(json!({ "op": "Curve.boundingBox", "curve": curve }))
    }

    /// The point at `t`, parametrically or by arc length.
    pub fn curve_point(curve: CurveSpec, t: f64, by_arc_length: bool) -> Result<Vector2, Error> {
        call(json!({
            "op": "Curve.point",
            "curve": curve,
            "t": t,
            "byArcLength": by_arc_length,
        }))
    }

    /// The unit tangent at `t`.
    pub fn curve_tangent(curve: CurveSpec, t: f64) -> Result<Vector2, Error> {
        call(json!({ "op": "Curve.tangent", "curve": curve, "t": t }))
    }

    /// `count` points along the curve, parametrically or by arc length.
    pub fn curve_sample(
        curve: CurveSpec,
        count: usize,
        by_arc_length: bool,
    ) -> Result<PointListResult, Error> {
        call(json!({
            "op": "Curve.sample",
            "curve": curve,
            "count": count,
            "byArcLength": by_arc_length,
        }))
    }

    /// Simplifies a polyline with the Douglas-Peucker algorithm.
    pub fn simplify(points: Vec<Vector2>, tolerance: f64) -> Result<PointListResult, Error> {
        call(json!({ "op": "Curve.simplify", "points": points, "tolerance": tolerance }))
    }

    /// The unit normal at `t`.
    pub fn curve_normal(curve: CurveSpec, t: f64) -> Result<Vector2, Error> {
        call(json!({ "op": "Curve.normal", "curve": curve, "t": t }))
    }

    /// The curvature at `t`.
    pub fn curve_curvature(curve: CurveSpec, t: f64) -> Result<f64, Error> {
        Ok(call::<ScalarResult>(json!({ "op": "Curve.curvature", "curve": curve, "t": t }))?.value)
    }

    /// The distance from `point` to the curve.
    pub fn curve_distance_to(curve: CurveSpec, point: Vector2) -> Result<f64, Error> {
        Ok(call::<ScalarResult>(
            json!({ "op": "Curve.distanceTo", "curve": curve, "point": point }),
        )?
        .value)
    }

    /// The polyline offset along the curve's local normal.
    pub fn curve_offset(curve: CurveSpec, distance: f64) -> Result<PointListResult, Error> {
        call(json!({ "op": "Curve.offset", "curve": curve, "distance": distance }))
    }

    /// Points along a circular arc.
    pub fn curve_arc(
        center: Vector2,
        radius: f64,
        start_angle: f64,
        sweep_angle: f64,
        count: usize,
    ) -> Result<PointListResult, Error> {
        call(json!({
            "op": "Curve.arc",
            "center": center,
            "radius": radius,
            "startAngle": start_angle,
            "sweepAngle": sweep_angle,
            "count": count,
        }))
    }

    /// Points around an ellipse.
    pub fn curve_ellipse(
        center: Vector2,
        radius_x: f64,
        radius_y: f64,
        count: usize,
    ) -> Result<PointListResult, Error> {
        call(json!({
            "op": "Curve.ellipse",
            "center": center,
            "radiusX": radius_x,
            "radiusY": radius_y,
            "count": count,
        }))
    }

    /// The intersection of two line segments, if any.
    pub fn line_intersect(
        a1: Vector2,
        a2: Vector2,
        b1: Vector2,
        b2: Vector2,
    ) -> Result<OptionalPointResult, Error> {
        call(json!({ "op": "Curve.lineIntersect", "a1": a1, "a2": a2, "b1": b1, "b2": b2 }))
    }

    /// Fits cubic Bézier segments through a polyline.
    pub fn curve_fit(points: Vec<Vector2>, tolerance: f64) -> Result<FitResult, Error> {
        call(json!({ "op": "Curve.fit", "points": points, "tolerance": tolerance }))
    }

    /// Expands a polyline into a closed stroke outline.
    pub fn curve_stroke(
        points: Vec<Vector2>,
        width: f64,
        closed: bool,
    ) -> Result<PointListResult, Error> {
        call(json!({
            "op": "Curve.stroke",
            "points": points,
            "width": width,
            "closed": closed,
        }))
    }

    /// Applies a boolean operation to two polygons.
    pub fn curve_boolean(
        subject: Vec<Vector2>,
        clip: Vec<Vector2>,
        operation: BooleanOperation,
    ) -> Result<ContourListResult, Error> {
        call(json!({
            "op": "Curve.boolean",
            "subject": subject,
            "clip": clip,
            "operation": operation,
        }))
    }

    /// Diagnoses an `.osb` storyboard.
    pub fn diagnose_osb(text: &str) -> Result<DiagnosticReport, Error> {
        call(json!({ "op": "Diagnostics.diagnoseOsb", "text": text }))
    }

    /// Diagnoses an `.osu` beatmap.
    pub fn diagnose_osu(text: &str) -> Result<DiagnosticReport, Error> {
        call(json!({ "op": "Diagnostics.diagnoseOsu", "text": text }))
    }

    /// Optimizes an `.osb` storyboard, returning the optimized text and stats.
    pub fn optimize_osb(text: &str, options: OptimizeOptions) -> Result<OptimizeResult, Error> {
        call(json!({ "op": "Optimize.optimizeOsb", "text": text, "options": options }))
    }

    /// Removes duplicate timing points from `.osu` text.
    pub fn optimize_osu(text: &str) -> Result<OptimizeOsuResult, Error> {
        call(json!({ "op": "Optimize.optimizeOsu", "text": text }))
    }

    /// Optimizes a live storyboard model and serializes it to `.osb` text.
    pub fn optimize_storyboard(
        storyboard: Storyboard,
        options: OptimizeOptions,
    ) -> Result<OptimizeResult, Error> {
        call(json!({
            "op": "Optimize.optimizeStoryboard",
            "storyboard": storyboard,
            "options": options,
        }))
    }

    /// Reads image metadata.
    pub fn image_info(path: &str) -> Result<ImageInfo, Error> {
        call(json!({ "op": "Image.info", "path": path }))
    }

    /// Processes an image (read `path`, apply `options`, write `output`).
    pub fn image_process(
        path: &str,
        output: &str,
        options: ImageOptions,
    ) -> Result<ImageInfo, Error> {
        call(json!({ "op": "Image.process", "path": path, "output": output, "options": options }))
    }

    /// Renders primitive shapes to a new image.
    pub fn render_shapes(request: RenderShapesRequest) -> Result<ImageInfo, Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("ImageGen.renderShapes");
        call(value)
    }

    /// Packs frame images into an atlas.
    pub fn pack_atlas(request: AtlasRequest) -> Result<AtlasResult, Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("ImageGen.packAtlas");
        call(value)
    }

    /// Probes a media file for its duration, dimensions and codecs.
    pub fn media_info(path: &str) -> Result<MediaInfo, Error> {
        call(json!({ "op": "Media.info", "path": path }))
    }

    /// Probes a media file with a full `Media.info` request.
    pub fn media_info_request(request: MediaInfoRequest) -> Result<MediaInfo, Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("Media.info");
        call(value)
    }

    /// Extracts frames from a video into `output_dir`.
    pub fn extract_frames(request: ExtractFramesRequest) -> Result<FrameResult, Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("Media.extractFrames");
        call(value)
    }

    /// Encodes an image sequence into a video.
    pub fn encode_video(request: EncodeVideoRequest) -> Result<MediaInfo, Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("Media.encodeVideo");
        call(value)
    }

    /// Renders a storyboard to a video.
    pub fn export_storyboard_video(request: StoryboardVideoRequest) -> Result<MediaInfo, Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("Media.exportStoryboardVideo");
        call(value)
    }

    /// Renders a storyboard to an animated GIF.
    pub fn export_storyboard_gif(request: StoryboardVideoRequest) -> Result<MediaInfo, Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("Media.exportStoryboardGIF");
        call(value)
    }

    /// Renders storyboard frames as PNG/JPEG images.
    pub fn export_storyboard_frames(request: StoryboardVideoRequest) -> Result<FrameResult, Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("Media.exportStoryboardFrames");
        call(value)
    }

    /// Extracts the audio track of a media file.
    pub fn extract_audio(input: &str, output: &str) -> Result<(), Error> {
        let _ = call::<serde_json::Value>(
            json!({ "op": "Media.extractAudio", "input": input, "output": output }),
        )?;
        Ok(())
    }

    /// Extracts the audio track of a media file with a full request.
    pub fn extract_audio_request(request: ExtractAudioRequest) -> Result<(), Error> {
        let mut value = serde_json::to_value(request)?;
        value["op"] = json!("Media.extractAudio");
        let _ = call::<serde_json::Value>(value)?;
        Ok(())
    }

    /// `OsbSprite.GetOriginVector`.
    pub fn get_origin_vector(origin: OsbOrigin, width: f64, height: f64) -> Result<Vector2, Error> {
        let result: crate::models::Vector2Result = call(
            json!({ "op": "Origin.getOriginVector", "origin": origin, "width": width, "height": height }),
        )?;
        Ok(*result.value)
    }

    /// `OsbSprite.InScreenBounds`.
    pub fn in_screen_bounds(
        position: Vector2,
        size: Vector2,
        rotation: f64,
        origin: Vector2,
    ) -> Result<bool, Error> {
        Ok(call::<BoolResult>(json!({
            "op": "Origin.inScreenBounds", "position": position, "size": size,
            "rotation": rotation, "origin": origin
        }))?
        .value)
    }
}

/// Whether an IO operation carries raw bytes outside the JSON metadata.
fn is_raw_io_op(op: &str) -> bool {
    matches!(
        op,
        "IO.read"
            | "IO.readSync"
            | "IO.readBuffer"
            | "IO.readBufferSync"
            | "IO.readBlob"
            | "IO.readBlobSync"
            | "IO.write"
            | "IO.writeSync"
            | "IO.writeBuffer"
            | "IO.writeBufferSync"
            | "IO.writeBlob"
            | "IO.writeBlobSync"
            | "IO.append"
            | "IO.appendSync"
            | "IO.appendBuffer"
            | "IO.appendBufferSync"
            | "IO.appendBlob"
            | "IO.appendBlobSync"
            | "IO.readStreamChunk"
            | "IO.readStreamChunkSync"
            | "IO.writeStreamChunk"
            | "IO.writeStreamChunkSync"
            | "IO.closeWriteStream"
            | "IO.closeWriteStreamSync"
    )
}

fn take_bytes(value: &Value) -> Vec<u8> {
    value
        .as_array()
        .map(|items| {
            items
                .iter()
                .filter_map(Value::as_i64)
                .map(|item| item as u8)
                .collect()
        })
        .unwrap_or_default()
}

/// Runs a stateless JSON request against the native bridge.
pub(crate) fn call<T: DeserializeOwned>(mut request: Value) -> Result<T, Error> {
    if let Some(object) = request.as_object_mut() {
        object.insert(
            "filesystem".to_string(),
            json!(osb_core::io::filesystem().as_str()),
        );
    }
    let op = request
        .get("op")
        .and_then(Value::as_str)
        .unwrap_or("")
        .to_string();
    if is_raw_io_op(&op) {
        let mut input = Vec::new();
        if let Some(object) = request.as_object_mut() {
            if let Some(content) = object.remove("content") {
                input = take_bytes(&content);
            }
            if let Some(buffer) = object.remove("buffer") {
                if let Some(content) = buffer.get("content") {
                    input = take_bytes(content);
                }
            }
            if let Some(blob) = object.remove("blob") {
                if let Some(content) = blob.get("content") {
                    input = take_bytes(content);
                }
                if !object.contains_key("mimeType") {
                    if let Some(mime) = blob.get("mimeType") {
                        object.insert("mimeType".to_string(), mime.clone());
                    }
                }
            }
        }
        let (meta, bytes) = osb_native::exec_blob(&request.to_string(), &input);
        let mut response: Value = serde_json::from_str(&meta)?;
        if let Some(error) = response.get("error").and_then(Value::as_str) {
            return Err(Error::Bridge(error.to_string()));
        }
        if op.contains("read") || op.contains("write") || op.starts_with("IO.closeWriteStream") {
            let content: Vec<i32> = bytes.iter().map(|byte| *byte as i32).collect();
            if let Some(object) = response.as_object_mut() {
                object.insert("content".to_string(), json!(content));
            }
        }
        return Ok(serde_json::from_value(response)?);
    }
    let response = crate::bridge::exec_value_binary(&request).map_err(Error::Bridge)?;
    if let Some(error) = response.get("error").and_then(Value::as_str) {
        return Err(Error::Bridge(error.to_string()));
    }
    Ok(serde_json::from_value(response)?)
}

/// Selects the filesystem context from a generated context option.
pub(crate) fn set_filesystem(filesystem: Option<crate::models::FilesystemContext>) {
    let name = filesystem.map(|value| value.to_string());
    osb_core::io::set_filesystem(
        name.as_deref()
            .and_then(osb_core::io::FilesystemContext::from_name)
            .unwrap_or_default(),
    );
}

/// Parses a bridge response, mapping the error envelope to [`Error::Bridge`].
pub(crate) fn parse<T: DeserializeOwned>(response: &str) -> Result<T, Error> {
    let value: Value = serde_json::from_str(response)?;
    if let Some(error) = value.get("error").and_then(Value::as_str) {
        return Err(Error::Bridge(error.to_string()));
    }
    Ok(serde_json::from_value(value)?)
}
