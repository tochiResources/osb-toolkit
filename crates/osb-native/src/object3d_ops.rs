//! 3D parser, subdivision, procedural sprite and text-plane bridge operations.

use std::collections::BTreeMap;
use std::path::PathBuf;

use osb_api::object3d::{
    Camera3dState, GeneratedSpriteOutput, GlyphAtlasInput, ObjParseOptionsInput, ParseBytesRequest,
    ParseObjRequest, PlacedGlyphOutput, ProjectionContextInput, SpriteGenerateRequest,
    SpriteManifestResult, SpriteProjectionInput, SubSpriteOutput, SubdivisionRequest,
    SubdivisionResult, TextLayoutRequest, TextLayoutResult, TextOptionsInput, UpAxis,
};
use osb_runtime::math::Vec2;
use osb_runtime::storyboarding::OsbOrigin;
use osb_runtime::storyboarding3d::{
    layout_text, parse_gltf, parse_obj, parse_stl, subdivide, CameraState, Glyph, GlyphAtlas,
    ObjParseOptions, ProjectionContext, SpriteProjection, TextOptions,
};
use serde::de::DeserializeOwned;
use serde_json::{json, Value};

use crate::{error_json, to_json};

fn parse<T: DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn parse_options(input: &ObjParseOptionsInput) -> ObjParseOptions {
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
        "kind": "mesh",
        "sprite": sprite_path,
        "origin": 4,
        "vertices": mesh.vertices,
        "faces": faces,
        "materials": mesh.materials,
        "bitmapSize": [mesh.bitmap_size.x, mesh.bitmap_size.y],
    }))
}

pub fn parse_obj_op(value: &Value) -> String {
    let request: ParseObjRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let options = parse_options(&request.parse_options);
    let mesh = parse_obj(&request.text, &options).into_mesh(&options);
    mesh_json(&mesh, &options.sprite_path)
}

pub fn parse_stl_op(value: &Value) -> String {
    let request: ParseBytesRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let options = parse_options(&request.parse_options);
    let mesh = parse_stl(&request.bytes, &options).into_mesh(&options);
    mesh_json(&mesh, &options.sprite_path)
}

pub fn parse_gltf_op(value: &Value) -> String {
    let request: ParseBytesRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let options = parse_options(&request.parse_options);
    let mesh = parse_gltf(&request.bytes, &options).into_mesh(&options);
    mesh_json(&mesh, &options.sprite_path)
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
    }
}

fn context(input: &ProjectionContextInput) -> ProjectionContext {
    ProjectionContext {
        wvp: input.wvp,
        camera: camera_state(&input.camera),
        sprite_scale: input.sprite_scale,
        world_scale: input.world_scale,
        rotation_xyz: input.rotation_xyz,
        w: input.w,
    }
}

fn projection(input: SpriteProjectionInput) -> SpriteProjection {
    match input {
        SpriteProjectionInput::Affine => SpriteProjection::Affine,
        SpriteProjectionInput::Strips { slices } => SpriteProjection::Strips { slices },
        SpriteProjectionInput::Grid { slices_x, slices_y } => {
            SpriteProjection::Grid { slices_x, slices_y }
        }
        SpriteProjectionInput::Adaptive {
            threshold_px,
            max_slices,
        } => SpriteProjection::Adaptive {
            threshold_px,
            max_slices,
        },
    }
}

pub fn subdivision_sprite(value: &Value) -> String {
    let request: SubdivisionRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub fn procedural_generate(value: &Value) -> String {
    let request: SpriteGenerateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

fn atlas(input: &GlyphAtlasInput) -> GlyphAtlas {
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

fn text_options(input: &TextOptionsInput) -> TextOptions {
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

pub fn text_layout(value: &Value) -> String {
    let request: TextLayoutRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&glyphs_json(&request))
}

pub fn text_plane(value: &Value) -> String {
    let request: TextLayoutRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let atlas = atlas(&request.atlas);
    let options = text_options(&request.layout_options);
    let origin = options.origin.unwrap_or(OsbOrigin::TopLeft);
    let children: Vec<Value> = layout_text(&request.text, &atlas, &options)
        .into_iter()
        .map(|glyph| {
            json!({
                "kind": "sprite",
                "sprite": glyph.sprite,
                "origin": origin.osb_id(),
                "position": [{ "time": 0, "value": glyph.position }],
                "color": options.color.map(|color| [color.r, color.g, color.b, color.a]),
            })
        })
        .collect();
    to_json(&json!({
        "kind": "group",
        "name": "text",
        "children": children,
    }))
}
