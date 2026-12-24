//! 3D parser, subdivision, procedural sprite and text-plane bridge operations.

use std::collections::BTreeMap;
use std::path::PathBuf;

use osb_api::object3d::{
    AxisAnchor as ApiAxisAnchor, BillboardKind as ApiBillboardKind, Camera3dState,
    GeneratedSpriteOutput, GlyphAtlas as ApiGlyphAtlas, LegacyAxis as ApiLegacyAxis,
    LoopDetectRequest, LoopDetectResult, LoopDetectionOutput,
    ObjParseOptions as ApiObjParseOptions, OrientationResolveRequest, ParseBytesRequest,
    ParseObjRequest, PlacedGlyphOutput, ProjectionContext as ApiProjectionContext,
    ResolvedSpriteOutput, SpriteGenerateRequest, SpriteManifestResult,
    SpriteOrientation as ApiSpriteOrientation, SpriteProjection as ApiSpriteProjection,
    SubSpriteOutput, SubdivisionRequest, SubdivisionResult, TextLayoutRequest, TextLayoutResult,
    TextOptions as ApiTextOptions, UpAxis,
};
use osb_runtime::math::Vec2;
use osb_runtime::storyboarding::OsbOrigin;
use osb_runtime::storyboarding3d::{
    detect_loop, layout_text, parse_gltf, parse_obj, parse_stl, resolve, subdivide,
    AutoFlipSettings, AxisAnchor, BillboardKind, CameraState, Glyph, GlyphAtlas, LegacyAxis,
    ObjParseOptions, ProjectionContext, SpriteOrientation, SpriteProjection, TextOptions,
};
use serde::de::DeserializeOwned;
use serde_json::{json, Value};

use crate::{error_json, to_json};

fn parse<T: DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn parse_options(input: &ApiObjParseOptions) -> ObjParseOptions {
    let mut options = ObjParseOptions::default();
    if let Some(scale) = input.scale {
        options.scale = scale;
    }
    if let Some(axis) = input.up_axis {
        options.up_axis = match axis {
            UpAxis::Y => osb_runtime::storyboarding3d::UpAxis::Y,
            UpAxis::Z => osb_runtime::storyboarding3d::UpAxis::Z,
        };
    }
    if let Some(path) = &input.sprite_path {
        options.sprite_path = path.clone();
    }
    if let Some(size) = input.bitmap_size {
        options.bitmap_size = Vec2::new(size[0], size[1]);
    }
    options.materials = input.materials.clone();
    options
}

fn mesh_json(mesh: &osb_runtime::storyboarding3d::MeshData, sprite_path: &str) -> String {
    let faces: Vec<Value> = mesh
        .faces
        .iter()
        .map(|face| json!({ "indices": face.indices, "material": face.material }))
        .collect();
    to_json(&json!({
        "index": 0,
        "kind": "mesh",
        "sprite": sprite_path,
        "origin": 4,
        "vertices": mesh.vertices,
        "faces": faces,
        "materials": mesh.materials,
        "bitmapSize": [mesh.bitmap_size.x, mesh.bitmap_size.y],
    }))
}

pub fn parse_obj_typed(request: ParseObjRequest) -> String {
    let options = parse_options(&request.parse_options);
    let mesh = parse_obj(&request.text, &options).into_mesh(&options);
    mesh_json(&mesh, &options.sprite_path)
}

pub fn parse_obj_op(value: &Value) -> String {
    match parse::<ParseObjRequest>(value) {
        Ok(request) => parse_obj_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn parse_stl_typed(request: ParseBytesRequest) -> String {
    let options = parse_options(&request.parse_options);
    let mesh = parse_stl(&request.bytes, &options).into_mesh(&options);
    mesh_json(&mesh, &options.sprite_path)
}

pub fn parse_stl_op(value: &Value) -> String {
    match parse::<ParseBytesRequest>(value) {
        Ok(request) => parse_stl_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn parse_gltf_typed(request: ParseBytesRequest) -> String {
    let options = parse_options(&request.parse_options);
    let mesh = parse_gltf(&request.bytes, &options).into_mesh(&options);
    mesh_json(&mesh, &options.sprite_path)
}

pub fn parse_gltf_op(value: &Value) -> String {
    match parse::<ParseBytesRequest>(value) {
        Ok(request) => parse_gltf_typed(request),
        Err(error) => error_json(&error),
    }
}

fn camera_state(input: &Camera3dState) -> CameraState {
    CameraState {
        view_projection: input.view_projection,
        aspect_ratio: input.aspect_ratio,
        focus_distance: input.focus_distance,
        resolution_scale: input.resolution_scale,
        near_clip: input.near_clip,
        near_fade: input.near_fade,
        far_fade: input.far_fade,
        far_clip: input.far_clip,
        dof_focus: input.dof_focus,
        dof_range: input.dof_range,
        dof_max_blur: input.dof_max_blur,
        backface_culling: input
            .occlusion
            .as_ref()
            .map(|o| o.resolve(3, None, None).backface_culling)
            .unwrap_or(true),
        front_face_culling: input
            .occlusion
            .as_ref()
            .map(|o| o.resolve(3, None, None).front_face_culling)
            .unwrap_or(false),
        occlusion: input
            .occlusion
            .as_ref()
            .map(|o| o.resolve(3, None, None))
            .unwrap_or_default(),
    }
}

fn context(input: &ApiProjectionContext) -> ProjectionContext {
    ProjectionContext {
        wvp: input.wvp,
        camera: camera_state(&input.camera),
        sprite_scale: input.sprite_scale,
        world_scale: input.world_scale,
        rotation_xyz: input.rotation_xyz,
        w: input.w,
    }
}

fn projection(input: ApiSpriteProjection) -> SpriteProjection {
    match input {
        ApiSpriteProjection::Affine => SpriteProjection::Affine,
        ApiSpriteProjection::Strips { slices } => SpriteProjection::Strips { slices },
        ApiSpriteProjection::Grid { slices_x, slices_y } => {
            SpriteProjection::Grid { slices_x, slices_y }
        }
        ApiSpriteProjection::Adaptive {
            threshold_px,
            max_slices,
        } => SpriteProjection::Adaptive {
            threshold_px,
            max_slices,
        },
    }
}
fn legacy_axis(axis: ApiLegacyAxis) -> LegacyAxis {
    match axis {
        ApiLegacyAxis::Fixed => LegacyAxis::Fixed,
        ApiLegacyAxis::UnitX => LegacyAxis::UnitX,
        ApiLegacyAxis::UnitY => LegacyAxis::UnitY,
    }
}
fn orientation(input: ApiSpriteOrientation) -> SpriteOrientation {
    match input {
        ApiSpriteOrientation::Legacy { axis } => SpriteOrientation::Legacy(legacy_axis(axis)),
        ApiSpriteOrientation::AutoFlip { axis, auto_flip } => SpriteOrientation::AutoFlip {
            axis: legacy_axis(axis),
            auto_flip: AutoFlipSettings {
                enabled: auto_flip.enabled,
                threshold: auto_flip.threshold,
            },
        },
        ApiSpriteOrientation::Free {
            anchor,
            origin_correction,
        } => SpriteOrientation::Free {
            anchor: match anchor {
                ApiAxisAnchor::Auto => AxisAnchor::Auto,
                ApiAxisAnchor::X => AxisAnchor::X,
                ApiAxisAnchor::Y => AxisAnchor::Y,
            },
            origin_correction,
        },
        ApiSpriteOrientation::Mesh => SpriteOrientation::Mesh,
        ApiSpriteOrientation::Billboard { kind } => SpriteOrientation::Billboard(match kind {
            ApiBillboardKind::ScreenAligned => BillboardKind::ScreenAligned,
            ApiBillboardKind::ViewAligned => BillboardKind::ViewAligned,
            ApiBillboardKind::AxisY => BillboardKind::AxisY,
            ApiBillboardKind::AxisX => BillboardKind::AxisX,
            ApiBillboardKind::Fixed => BillboardKind::Fixed,
        }),
        ApiSpriteOrientation::Hybrid {
            upgrade_threshold_px,
            max_slices,
        } => SpriteOrientation::Hybrid {
            upgrade_threshold_px,
            max_slices,
        },
    }
}
pub fn orientation_resolve_typed(request: OrientationResolveRequest) -> String {
    let resolved = resolve(orientation(request.orientation), &context(&request.context));
    to_json(&ResolvedSpriteOutput {
        rotation: resolved.rotation,
        scale: resolved.scale,
    })
}

pub fn orientation_resolve(value: &Value) -> String {
    match parse::<OrientationResolveRequest>(value) {
        Ok(request) => orientation_resolve_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn loop_detect_typed(request: LoopDetectRequest) -> String {
    let samples: Vec<(f64, f64)> = request
        .samples
        .iter()
        .map(|sample| (sample.time, sample.value))
        .collect();
    let detection = detect_loop(
        &samples,
        request.min_period,
        request.max_period,
        request.tolerance,
    )
    .map(|found| LoopDetectionOutput {
        period: found.period,
        phase: found.phase,
        error: found.error,
    });
    to_json(&LoopDetectResult { detection })
}

pub fn loop_detect(value: &Value) -> String {
    match parse::<LoopDetectRequest>(value) {
        Ok(request) => loop_detect_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn subdivision_sprite_typed(request: SubdivisionRequest) -> String {
    let result = subdivide(
        &context(&request.context),
        (request.anchor[0], request.anchor[1]),
        projection(request.projection),
        request.bitmap_size,
    );
    to_json(&SubdivisionResult {
        subdivided: result.subdivided,
        reason: result.reason.to_string(),
        cells: result
            .cells
            .into_iter()
            .map(|cell| SubSpriteOutput {
                index: [cell.index.0, cell.index.1],
                uv: [[cell.uv.0.x, cell.uv.0.y], [cell.uv.1.x, cell.uv.1.y]],
                position: cell.position,
                scale: cell.scale,
                rotation: cell.rotation,
                origin: cell.origin,
                depth: cell.depth,
            })
            .collect(),
    })
}

pub fn subdivision_sprite(value: &Value) -> String {
    match parse::<SubdivisionRequest>(value) {
        Ok(request) => subdivision_sprite_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn procedural_generate_typed(request: SpriteGenerateRequest) -> String {
    let options = osb_runtime::storyboarding3d::SpriteGenOptions {
        out_dir: PathBuf::from(request.out_dir),
        anchor: (request.anchor[0], request.anchor[1]),
        projection: projection(request.projection),
        bitmap_size: request.bitmap_size,
    };
    match osb_runtime::storyboarding3d::generate(
        &context(&request.context),
        &request.source_path,
        &options,
    ) {
        Ok((manifest, _)) => to_json(&SpriteManifestResult {
            cache_key: manifest.cache_key,
            source_path: manifest.source_path,
            subdivided: manifest.subdivided,
            cells: manifest
                .cells
                .into_iter()
                .map(|cell| GeneratedSpriteOutput {
                    index: cell.index,
                    uv: cell.uv,
                    sprite_path: cell.sprite_path,
                    position: cell.position,
                    scale: cell.scale,
                    rotation: cell.rotation,
                })
                .collect(),
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

pub fn procedural_generate(value: &Value) -> String {
    match parse::<SpriteGenerateRequest>(value) {
        Ok(request) => procedural_generate_typed(request),
        Err(error) => error_json(&error),
    }
}

fn atlas(input: &ApiGlyphAtlas) -> GlyphAtlas {
    let glyphs: BTreeMap<String, Glyph> = input
        .glyphs
        .iter()
        .map(|(character, glyph)| {
            (
                character.clone(),
                Glyph {
                    sprite: glyph.sprite.clone(),
                    advance: if glyph.advance == 0.0 {
                        glyph.width
                    } else {
                        glyph.advance
                    },
                    width: glyph.width,
                    height: glyph.height,
                    offset_x: glyph.offset_x,
                    offset_y: glyph.offset_y,
                },
            )
        })
        .collect();
    GlyphAtlas {
        line_height: input.line_height,
        glyphs,
    }
}

fn text_options(input: &ApiTextOptions) -> TextOptions {
    let mut options = TextOptions::default();
    if let Some(value) = input.size {
        options.size = value;
    }
    if let Some(value) = input.tracking {
        options.tracking = value;
    }
    if let Some(value) = input.line_spacing {
        options.line_spacing = value;
    }
    if let Some(origin) = input.origin {
        options.origin = OsbOrigin::from_osb_id(origin);
    }
    if let Some(color) = input.color {
        options.color = Some(color);
    }
    if let Some(value) = input.fallback_advance {
        options.fallback_advance = value;
    }
    options
}

fn glyphs_json(request: &TextLayoutRequest) -> VectorGlyphs {
    let atlas = atlas(&request.atlas);
    let options = text_options(&request.layout_options);
    let glyphs = layout_text(&request.text, &atlas, &options)
        .into_iter()
        .map(|glyph| PlacedGlyphOutput {
            character: glyph.character.to_string(),
            sprite: glyph.sprite,
            position: glyph.position,
            size: glyph.size,
        })
        .collect();
    TextLayoutResult { glyphs }
}

type VectorGlyphs = TextLayoutResult;

pub fn text_layout_typed(request: TextLayoutRequest) -> String {
    to_json(&glyphs_json(&request))
}

pub fn text_layout(value: &Value) -> String {
    match parse::<TextLayoutRequest>(value) {
        Ok(request) => text_layout_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn text_plane_typed(request: TextLayoutRequest) -> String {
    let atlas = atlas(&request.atlas);
    let options = text_options(&request.layout_options);
    let origin = options.origin.unwrap_or(OsbOrigin::TopLeft);
    let children: Vec<Value> = layout_text(&request.text, &atlas, &options)
        .into_iter()
        .enumerate()
        .map(|(index, glyph)| {
            json!({
                "index": index,
                "kind": "sprite",
                "sprite": glyph.sprite,
                "origin": origin.osb_id(),
                "position": [{ "time": 0, "value": glyph.position }],
                "color": options.color.map(|color| [color.r, color.g, color.b, color.a]),
            })
        })
        .collect();
    to_json(&json!({
        "index": 0,
        "kind": "group",
        "name": "text",
        "children": children,
    }))
}

pub fn text_plane(value: &Value) -> String {
    match parse::<TextLayoutRequest>(value) {
        Ok(request) => text_plane_typed(request),
        Err(error) => error_json(&error),
    }
}
