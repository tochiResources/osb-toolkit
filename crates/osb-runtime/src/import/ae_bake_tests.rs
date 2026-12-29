use image::{Rgba, RgbaImage};

use super::ae_raster::{AeGlyphTexture, AeLayerRenderRequest, AeLayerTexture, AeRasterizer};
use super::*;
use crate::after_effects::{
    AeCamera, AeChannel, AeItem, AeItemKind, AeKeyframe, AeLayer, AeLayerType, AeLight, AeProject,
    AeShape, AeSolid, AeText, AeTrackMatte,
};
use crate::math::Vec2;
use crate::storyboarding::{CommandType, CommandValue, OsbOrigin};

struct MockRasterizer {
    pub calls: usize,
    pub times: Vec<f64>,
    pub scales: Vec<f64>,
    pub effects: Vec<Vec<String>>,
    per_glyph: bool,
}

impl Default for MockRasterizer {
    fn default() -> Self {
        MockRasterizer {
            calls: 0,
            times: Vec::new(),
            scales: Vec::new(),
            effects: Vec::new(),
            per_glyph: true,
        }
    }
}

impl AeRasterizer for MockRasterizer {
    fn render_layer(
        &mut self,
        request: &AeLayerRenderRequest<'_>,
    ) -> Result<AeLayerTexture, String> {
        self.calls += 1;
        self.times.push(request.time_ms);
        self.scales.push(request.render_scale);
        self.effects.push(
            request
                .layer
                .effects
                .iter()
                .filter(|effect| effect.enabled)
                .map(|effect| effect.match_name.clone())
                .collect(),
        );
        let mut image = RgbaImage::from_pixel(4, 4, Rgba([200, 100, 50, 255]));
        if request.layer.name == "matte" {
            image = RgbaImage::from_pixel(4, 4, Rgba([255, 255, 255, 128]));
        }
        if request.per_glyph_text && self.per_glyph {
            let glyphs = vec![
                AeGlyphTexture {
                    glyph_index: 0,
                    text: "A".to_string(),
                    image: RgbaImage::from_pixel(2, 2, Rgba([255, 255, 255, 255])),
                    center: Vec2::new(-10.0, 0.0),
                    size: Vec2::new(8.0, 8.0),
                    rotation: 0.0,
                    scale: Vec2::new(1.0, 1.0),
                    opacity: 1.0,
                    color: "#ff0000".to_string(),
                },
                AeGlyphTexture {
                    glyph_index: 1,
                    text: "B".to_string(),
                    image: RgbaImage::from_pixel(2, 2, Rgba([255, 255, 255, 255])),
                    center: Vec2::new(10.0, 0.0),
                    size: Vec2::new(8.0, 8.0),
                    rotation: 10.0_f64.to_radians(),
                    scale: Vec2::new(1.5, 1.5),
                    opacity: 0.5,
                    color: "#0000ff".to_string(),
                },
            ];
            return Ok(AeLayerTexture {
                image,
                glyphs,
                warnings: Vec::new(),
                skipped: Vec::new(),
            });
        }
        let skipped = if request.processing.use_gpu {
            Vec::new()
        } else {
            request
                .layer
                .effects
                .iter()
                .filter(|effect| {
                    effect.enabled
                        && format!(
                            "{} {} {}",
                            effect.match_name,
                            effect.effect_type,
                            effect.display_name.clone().unwrap_or_default()
                        )
                        .to_ascii_lowercase()
                        .contains("lens flare")
                })
                .map(|effect| {
                    format!(
                        "effect: `{}` skipped ({})",
                        effect.match_name,
                        request.processing.gpu_only_skip_reason()
                    )
                })
                .collect()
        };
        Ok(AeLayerTexture {
            image,
            glyphs: Vec::new(),
            warnings: Vec::new(),
            skipped,
        })
    }
}

fn layer(id: u32, name: &str, layer_type: AeLayerType) -> AeLayer {
    AeLayer {
        id,
        index: id,
        name: name.to_string(),
        layer_type,
        visible: true,
        start_time: 0.0,
        end_time: 1000.0,
        origin: OsbOrigin::Centre,
        ..AeLayer::default()
    }
}

fn static_channel(property: &str, axis: &str, value: f64) -> AeChannel {
    AeChannel {
        property: property.to_string(),
        axis: axis.to_string(),
        keyframes: vec![AeKeyframe {
            time: 0.0,
            value,
            ..AeKeyframe::default()
        }],
    }
}

fn make_project(comp_name: &str, layers: Vec<AeLayer>) -> AeProject {
    AeProject {
        items: vec![AeItem {
            id: 1,
            name: comp_name.to_string(),
            kind: AeItemKind::Composition,
            width: 640,
            height: 480,
            layers,
            ..AeItem::default()
        }],
        ..AeProject::default()
    }
}

fn shape_layer(id: u32, name: &str) -> AeLayer {
    let mut layer = layer(id, name, AeLayerType::Shape);
    layer.shapes.push(AeShape {
        shape_type: "rect".to_string(),
        shape_size_x: Some(20.0),
        shape_size_y: Some(20.0),
        has_fill: true,
        fill_color: Some("#00ff00".to_string()),
        fill_opacity: Some(100.0),
        ..AeShape::default()
    });
    layer
}

fn sprites(baked: Vec<BakedLayer>) -> Vec<BakedLayer> {
    baked
        .into_iter()
        .filter(|layer| matches!(layer.object, BakedObject::Sprite(_)))
        .collect()
}

fn sprite_of(layer: &BakedLayer) -> &crate::storyboarding::OsbSprite {
    match &layer.object {
        BakedObject::Sprite(sprite) => sprite,
        BakedObject::Sample(_) => panic!("expected sprite"),
    }
}

fn temp_dir(name: &str) -> osb_core::io::TempDir {
    osb_core::io::temp_dir_guard(&format!("osbtk-ae-bake-{name}")).unwrap()
}

#[test]
fn bakes_vectors_to_content_addressed_cached_textures() {
    let directory = temp_dir("texture");
    let shape = shape_layer(10, "box");
    let duplicate = shape_layer(11, "box");
    let project = make_project("Main", vec![shape, duplicate]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        texture_prefix: Some("sb/ae/".to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(raster.calls, 2);
    let baked = sprites(baked);
    assert_eq!(baked.len(), 2);
    let path = sprite_of(&baked[0]).texture_path.clone();
    assert!(path.starts_with("sb/ae/"), "{path}");
    assert_eq!(sprite_of(&baked[1]).texture_path, path);
    assert_eq!(report.textures, vec![path.clone()]);
    let file = directory.join(path.strip_prefix("sb/ae/").unwrap());
    assert!(file.exists());
    let first_len = std::fs::metadata(&file).unwrap().len();

    // A pre-existing content-addressed file is reused without rewriting.
    RgbaImage::from_pixel(1, 1, Rgba([1, 2, 3, 255]))
        .save(&file)
        .unwrap();
    let cached_len = std::fs::metadata(&file).unwrap().len();
    assert_ne!(first_len, cached_len);
    let mut raster = MockRasterizer::default();
    let (_, _) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(std::fs::metadata(&file).unwrap().len(), cached_len);
}

#[test]
fn bakes_per_glyph_sprites_with_move_scale_rotate_fade_and_color() {
    let directory = temp_dir("glyphs");
    let mut text_layer = layer(10, "Title", AeLayerType::Text);
    text_layer.text = Some(AeText {
        input: "AB".to_string(),
        font_size: Some(32.0),
        color: Some("#ff0000".to_string()),
        ..AeText::default()
    });
    text_layer
        .channels
        .push(static_channel("position", "x", 100.0));
    text_layer
        .channels
        .push(static_channel("position", "y", 50.0));
    let project = make_project("Main", vec![text_layer]);
    let options = AeStoryboardOptions {
        per_glyph_text: true,
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(report.textures.len(), 2);
    let baked = sprites(baked);
    assert_eq!(baked.len(), 2);
    for glyph in &baked {
        let sprite = sprite_of(glyph);
        for kind in [
            CommandType::Move,
            CommandType::ScaleVec,
            CommandType::Rotate,
            CommandType::Fade,
            CommandType::Color,
        ] {
            assert!(
                sprite.commands().contains_key(&kind),
                "missing {kind:?} for {}",
                glyph.name
            );
        }
    }
    let first = sprite_of(&baked[0]);
    let second = sprite_of(&baked[1]);
    let first_move = &first.commands()[&CommandType::Move][0];
    let second_move = &second.commands()[&CommandType::Move][0];
    let CommandValue::Vector2(first_start) = first_move.start_value else {
        panic!("move vector");
    };
    let CommandValue::Vector2(second_start) = second_move.start_value else {
        panic!("move vector");
    };
    assert!((first_start.x - 90.0).abs() < 1e-9);
    assert!((second_start.x - 110.0).abs() < 1e-9);
    assert_eq!(
        first.commands()[&CommandType::Color][0].start_value,
        CommandValue::Color(crate::math::Color4::from_rgb(1.0, 0.0, 0.0))
    );
    let second_scale = &second.commands()[&CommandType::ScaleVec][0];
    assert_eq!(
        second_scale.start_value,
        CommandValue::Vector2(Vec2::new(1.5, 1.5))
    );
}

#[test]
fn flattens_parent_transforms_and_reports_parent_loops() {
    let mut parent = layer(10, "parent", AeLayerType::Image);
    parent.path = Some("assets/parent.png".to_string());
    parent.channels.push(static_channel("position", "x", 100.0));
    parent.channels.push(static_channel("position", "y", 50.0));
    parent
        .channels
        .push(static_channel("rotation", "", std::f64::consts::FRAC_PI_2));
    parent.channels.push(static_channel("scale", "x", 2.0));
    parent.channels.push(static_channel("scale", "y", 2.0));
    let mut child = layer(11, "child", AeLayerType::Image);
    child.path = Some("assets/child.png".to_string());
    child.parent_id = Some(10);
    child.channels.push(static_channel("position", "x", 10.0));
    child.channels.push(static_channel("position", "y", 0.0));
    let project = make_project("Main", vec![parent, child]);
    let (baked, report) =
        bake_ae_layers_with(&project, &AeStoryboardOptions::default(), None).unwrap();
    assert!(report.parent_loops.is_empty());
    let baked = sprites(baked);
    let child = baked.iter().find(|layer| layer.name == "child").unwrap();
    let sprite = sprite_of(child);
    assert!((sprite.initial_position.x - 100.0).abs() < 1e-6);
    assert!((sprite.initial_position.y - 70.0).abs() < 1e-6);
    let rotation = &sprite.commands()[&CommandType::Rotate][0];
    assert!((rotation.end_value.as_scalar() - std::f64::consts::FRAC_PI_2).abs() < 1e-6);
    let scale = &sprite.commands()[&CommandType::ScaleVec][0];
    assert!((scale.end_value.as_vec2().x - 2.0).abs() < 1e-6);

    // Parenting cycle: A -> B -> A is broken and reported.
    let mut a = layer(20, "a", AeLayerType::Image);
    a.path = Some("a.png".to_string());
    a.parent_id = Some(21);
    let mut b = layer(21, "b", AeLayerType::Image);
    b.path = Some("b.png".to_string());
    b.parent_id = Some(20);
    let project = make_project("Main", vec![a, b]);
    let (_, report) = bake_ae_layers_with(&project, &AeStoryboardOptions::default(), None).unwrap();
    assert!(!report.parent_loops.is_empty());
}

#[test]
fn expands_precompositions_with_stretch_remap_loops_and_markers() {
    let mut child = layer(20, "child.png", AeLayerType::Image);
    child.path = Some("assets/child.png".to_string());
    child.channels.push(AeChannel {
        property: "opacity".to_string(),
        axis: String::new(),
        keyframes: vec![
            AeKeyframe {
                time: 0.0,
                value: 0.0,
                ..AeKeyframe::default()
            },
            AeKeyframe {
                time: 1000.0,
                value: 1.0,
                ..AeKeyframe::default()
            },
        ],
    });
    child.markers.push(crate::after_effects::AeMarker {
        time: 100.0,
        comment: "loop".to_string(),
        ..Default::default()
    });
    child.markers.push(crate::after_effects::AeMarker {
        time: 200.0,
        comment: "trigger;hit;2".to_string(),
        ..Default::default()
    });
    let inner = AeItem {
        id: 2,
        name: "Inner".to_string(),
        kind: AeItemKind::Composition,
        width: 640,
        height: 480,
        layers: vec![child],
        ..AeItem::default()
    };
    let mut precomp = layer(30, "precomp", AeLayerType::Composition);
    precomp.source_id = Some(2);
    precomp.path = Some("Inner".to_string());
    precomp.start_time = 500.0;
    precomp.end_time = 1500.0;
    precomp.stretch = Some(50.0);
    precomp
        .channels
        .push(static_channel("position", "x", 200.0));
    precomp
        .channels
        .push(static_channel("position", "y", 100.0));
    let outer = AeItem {
        id: 1,
        name: "Outer".to_string(),
        kind: AeItemKind::Composition,
        width: 640,
        height: 480,
        layers: vec![precomp],
        ..AeItem::default()
    };
    let mut cyclic = AeItem {
        id: 3,
        name: "Cyclic".to_string(),
        kind: AeItemKind::Composition,
        width: 640,
        height: 480,
        layers: vec![{
            let mut self_layer = layer(40, "self", AeLayerType::Composition);
            self_layer.source_id = Some(3);
            self_layer.path = Some("Cyclic".to_string());
            self_layer
        }],
        ..AeItem::default()
    };
    cyclic.markers.push(crate::after_effects::AeMarker {
        comment: "AeToOsb.imported".to_string(),
        ..Default::default()
    });
    let project = AeProject {
        items: vec![outer, inner, cyclic],
        ..AeProject::default()
    };
    let options = AeStoryboardOptions {
        composition: Some("Outer".to_string()),
        ..Default::default()
    };
    let (baked, report) = bake_ae_layers_with(&project, &options, None).unwrap();
    assert!(report.precomposition_loops.is_empty());
    let baked = sprites(baked);
    assert_eq!(baked.len(), 1);
    assert_eq!(baked[0].composition, "Outer");
    let sprite = sprite_of(&baked[0]);
    assert_eq!(sprite.name, "child.png");
    let start_position = if let Some(moves) = sprite.commands().get(&CommandType::Move) {
        moves[0].start_value.as_vec2()
    } else {
        sprite.initial_position
    };
    assert!((start_position.x - 200.0).abs() < 1e-6);
    assert!((start_position.y - 100.0).abs() < 1e-6);
    let fade = &sprite.commands()[&CommandType::Fade][0];
    assert!((fade.start_time - 500.0).abs() < 1e-6);
    assert!((fade.end_time - 1000.0).abs() < 1e-6);
    assert_eq!(sprite.loops().len(), 1);
    assert_eq!(sprite.triggers().len(), 1);
    assert_eq!(sprite.triggers()[0].trigger_name, "hit");
    assert_eq!(sprite.triggers()[0].group, 2);

    // Self-referencing precomposition is reported instead of recursing forever.
    let options = AeStoryboardOptions {
        composition: Some("Cyclic".to_string()),
        ..Default::default()
    };
    let (_, report) = bake_ae_layers_with(&project, &options, None).unwrap();
    assert!(!report.precomposition_loops.is_empty());

    // Time remap resamples the child's keyed channels.
    let mut remap_layer = layer(30, "precomp", AeLayerType::Composition);
    remap_layer.source_id = Some(2);
    remap_layer.path = Some("Inner".to_string());
    remap_layer.time_remap = Some(serde_json::json!({
        "enabled": true,
        "keys": [
            { "time": 0.0, "value": 0.0 },
            { "time": 1000.0, "value": 500.0 }
        ]
    }));
    let outer = AeItem {
        id: 1,
        name: "Outer".to_string(),
        kind: AeItemKind::Composition,
        width: 640,
        height: 480,
        layers: vec![remap_layer],
        ..AeItem::default()
    };
    let project = AeProject {
        items: vec![outer, {
            let mut inner = AeItem {
                id: 2,
                name: "Inner".to_string(),
                kind: AeItemKind::Composition,
                width: 640,
                height: 480,
                layers: vec![{
                    let mut child = layer(20, "child.png", AeLayerType::Image);
                    child.path = Some("assets/child.png".to_string());
                    child
                }],
                ..AeItem::default()
            };
            inner.width = 640;
            inner
        }],
        ..AeProject::default()
    };
    let options = AeStoryboardOptions {
        composition: Some("Outer".to_string()),
        ..Default::default()
    };
    let (_, report) = bake_ae_layers_with(&project, &options, None).unwrap();
    assert_eq!(report.time_remaps.len(), 1);
}

#[test]
fn bakes_mattes_camera_projection_lights_and_reports_unsupported() {
    let directory = temp_dir("matte");
    let mut target = shape_layer(10, "target");
    target.masks.clear();
    target.matte = Some(AeTrackMatte {
        mode: "alpha".to_string(),
        layer_id: Some(11),
        ..AeTrackMatte::default()
    });
    let matte_layer = {
        let mut matte = shape_layer(11, "matte");
        matte.layer_type = AeLayerType::Solid;
        matte.solid = Some(AeSolid {
            bitmap_width: 4,
            bitmap_height: 4,
            color: "#ffffff".to_string(),
            hide: false,
        });
        matte
    };
    let project = make_project("Main", vec![target, matte_layer]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, _report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    let target = sprites(baked)
        .into_iter()
        .find(|layer| layer.name == "target")
        .unwrap();
    let file = directory.join(sprite_of(&target).texture_path.strip_prefix("ae/").unwrap());
    let image = image::open(&file).unwrap().to_rgba8();
    assert!(image.pixels().all(|pixel| pixel[3] <= 130));
    assert!(image.pixels().any(|pixel| pixel[3] > 100));

    // 2D camera projection and 2D light tint.
    let directory = temp_dir("camera");
    let mut camera = layer(30, "Camera", AeLayerType::Camera);
    camera.camera = Some(AeCamera {
        zoom: Some(2.0 * 2_666.666_666_666_666_5),
        point_of_interest: Some(serde_json::json!([320.0, 240.0, 0.0])),
        ..AeCamera::default()
    });
    let mut light = layer(31, "Light", AeLayerType::Light);
    light.light = Some(AeLight {
        light_type: "point".to_string(),
        intensity: Some(50.0),
        color: Some("#ffffff".to_string()),
        ..AeLight::default()
    });
    let mut shape = shape_layer(10, "shape");
    shape.channels.push(static_channel("position", "x", 100.0));
    shape.channels.push(static_channel("position", "y", 100.0));
    shape.blending_mode = "Multiply".to_string();
    let project = make_project("Main", vec![camera, light, shape]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    let baked = sprites(baked);
    let shape = baked.iter().find(|layer| layer.name == "shape").unwrap();
    let sprite = sprite_of(shape);
    assert!((sprite.initial_position.x + 120.0).abs() < 1e-6);
    assert!((sprite.initial_position.y + 40.0).abs() < 1e-6);
    let file = directory.join(sprite.texture_path.strip_prefix("ae/").unwrap());
    let image = image::open(&file).unwrap().to_rgba8();
    let pixel = image.get_pixel(0, 0);
    assert_eq!(pixel[0], 150);
    assert_eq!(pixel[1], 75);
    assert_eq!(pixel[2], 38);
    assert!(report
        .unsupported
        .iter()
        .any(|entry| entry.contains("blend-mode") && entry.contains("Multiply")));
}

#[test]
fn from_ae_project_with_returns_storyboard_and_report() {
    let mut shape = shape_layer(10, "shape");
    shape.osb_layer = Some(OsbLayer::Foreground);
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions::default();
    let mut raster = MockRasterizer::default();
    let (mut storyboard, report) =
        from_ae_project_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(report.textures.len(), 1);
    let layer = storyboard.layer(OsbLayer::Foreground);
    assert_eq!(layer.sprites().len(), 1);
}

#[test]
fn auto_bakes_animated_effects_into_cpu_texture_animation_frames() {
    let directory = temp_dir("auto-frames");
    let mut shape = shape_layer(10, "blurred");
    shape.effects_enabled = true;
    shape.channels.push(static_channel("position", "x", 42.0));
    shape.channels.push(static_channel("position", "y", 24.0));
    shape.effects.push(crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Gaussian Blur 2".to_string(),
        effect_type: "gaussian blur".to_string(),
        params: Some(serde_json::json!({
            "blurriness": [
                { "time": 0.0, "value": 0.0 },
                { "time": 1000.0, "value": 12.0 }
            ]
        })),
        enabled: true,
        ..Default::default()
    });
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        animation_frame_rate: Some(10.0),
        max_baked_frames: Some(4),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(raster.times, vec![0.0, 250.0, 500.0, 750.0]);
    assert_eq!(raster.effects[0], vec!["ADBE Gaussian Blur 2".to_string()]);
    let baked = sprites(baked);
    assert_eq!(baked.len(), 1);
    let sprite = sprite_of(&baked[0]);
    assert_eq!(
        sprite.animation,
        Some(crate::storyboarding::AnimationMeta {
            frame_count: 4,
            frame_delay: 250.0,
            loop_type: crate::storyboarding::OsbLoopType::LoopOnce,
        })
    );
    assert_eq!(report.animations.len(), 1);
    assert_eq!(report.animations[0], sprite.texture_path);
    assert_eq!(report.baked_frames, 4);
    assert_eq!(report.textures.len(), 4);
    assert!(report
        .unsupported
        .iter()
        .any(|entry| entry.contains("frame-limit")));
    assert!(!report
        .unsupported
        .iter()
        .any(|entry| entry.contains("effect: `ADBE Gaussian Blur 2`")));
    let stem = sprite.texture_path.trim_end_matches(".png");
    assert!(directory
        .join(format!("{}0.png", stem.rsplit('/').next().unwrap()))
        .exists());
    assert!(directory
        .join(format!("{}3.png", stem.rsplit('/').next().unwrap()))
        .exists());
    // The synthetic sprite keeps the layer's transform state.
    assert!((sprite.initial_position.x - 42.0).abs() < 1e-9);
    assert!((sprite.initial_position.y - 24.0).abs() < 1e-9);
}

#[test]
fn auto_bakes_animated_masks_and_skips_adjustment_and_environment_layers() {
    let directory = temp_dir("auto-mask");
    let mut shape = shape_layer(10, "masked");
    shape.masks.push(crate::after_effects::AeMask {
        name: Some("Reveal".to_string()),
        mode: "add".to_string(),
        path_keys: vec![
            crate::after_effects::AeMaskPathKey {
                time: 0.0,
                value: Some(serde_json::json!({
                    "closed": true,
                    "vertices": [
                        { "position": [-20.0, -20.0] },
                        { "position": [20.0, -20.0] },
                        { "position": [20.0, 20.0] },
                        { "position": [-20.0, 20.0] }
                    ]
                })),
                ..Default::default()
            },
            crate::after_effects::AeMaskPathKey {
                time: 500.0,
                value: Some(serde_json::json!({
                    "closed": true,
                    "vertices": [
                        { "position": [-5.0, -5.0] },
                        { "position": [5.0, -5.0] },
                        { "position": [5.0, 5.0] },
                        { "position": [-5.0, 5.0] }
                    ]
                })),
                ..Default::default()
            },
        ],
        ..Default::default()
    });
    shape.end_time = 500.0;
    let mut adjustment = layer(11, "Grade", AeLayerType::Adjustment);
    adjustment.adjustment = true;
    adjustment.effects_enabled = true;
    adjustment.effects.push(crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Exposure2".to_string(),
        effect_type: "exposure".to_string(),
        params: Some(serde_json::json!({ "exposure": 1.0 })),
        enabled: true,
        ..Default::default()
    });
    let environment = layer(12, "Env", AeLayerType::Environment);
    let project = make_project("Main", vec![adjustment, environment, shape]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        animation_frame_rate: Some(10.0),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(raster.times, vec![0.0, 100.0, 200.0, 300.0, 400.0]);
    let baked = sprites(baked);
    assert_eq!(baked.len(), 1);
    assert_eq!(baked[0].name, "masked");
    assert!(sprite_of(&baked[0]).animation.is_some());
    assert!(!report
        .unsupported
        .iter()
        .any(|entry| entry.contains("adjustment") || entry.contains("masked")));
}

#[test]
fn applies_fine_grained_bake_filters_and_generate_filters() {
    let directory = temp_dir("filters");
    let mut keep = shape_layer(10, "Keep Box");
    keep.effects_enabled = true;
    keep.channels.push(AeChannel {
        property: "position".to_string(),
        axis: "x".to_string(),
        keyframes: vec![
            AeKeyframe {
                time: 0.0,
                value: 10.0,
                ..Default::default()
            },
            AeKeyframe {
                time: 1000.0,
                value: 30.0,
                ..Default::default()
            },
        ],
    });
    keep.channels.push(static_channel("position", "y", 20.0));
    keep.channels.push(static_channel("rotation", "", 0.5));
    keep.effects.push(crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Fill".to_string(),
        effect_type: "fill".to_string(),
        params: Some(serde_json::json!({ "color": "#ff0000" })),
        enabled: true,
        ..Default::default()
    });
    keep.effects.push(crate::after_effects::AeEffect {
        effect_index: 2,
        match_name: "ADBE Tint".to_string(),
        effect_type: "tint".to_string(),
        enabled: true,
        ..Default::default()
    });
    let mut drop = shape_layer(11, "Drop Box");
    drop.layer_type = AeLayerType::Text;
    drop.text = Some(AeText {
        input: "Drop".to_string(),
        ..Default::default()
    });
    let hidden_comp = shape_layer(12, "Hidden Box");
    let hidden_comp = make_project("Skipped", vec![hidden_comp]);
    let mut project = make_project("Main", vec![keep, drop]);
    project.items.extend(hidden_comp.items);
    let filter = crate::import::AeBakeFilter {
        compositions: vec!["Main*".to_string()],
        include_layers: vec!["Keep*".to_string()],
        include_layer_types: vec!["shape".to_string()],
        include_effects: vec!["ADBE Fill".to_string()],
        dimensions: vec!["x".to_string()],
        ..Default::default()
    };
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        bake_filter: Some(filter),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, _report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    let baked = sprites(baked);
    assert_eq!(baked.len(), 1);
    assert_eq!(baked[0].name, "Keep Box");
    assert_eq!(raster.effects, vec![vec!["ADBE Fill".to_string()]]);
    let sprite = sprite_of(&baked[0]);
    assert!(sprite.commands().contains_key(&CommandType::MoveX));
    assert!(!sprite.commands().contains_key(&CommandType::MoveY));
    assert!(sprite.commands().contains_key(&CommandType::Rotate));
}

#[test]
fn normalizes_3d_primitives_and_puppet_pins_and_bakes_them() {
    let mut primitive = layer(10, "Sphere", AeLayerType::ThreeD);
    primitive.primitive = Some(crate::after_effects::AePrimitive3d {
        kind: "sphere".to_string(),
        size_x: 40.0,
        size_y: 40.0,
        size_z: 40.0,
        segments: 12,
        rings: 6,
        color: Some("#33ccff".to_string()),
        ..Default::default()
    });
    let mut puppet_layer = shape_layer(11, "Pinned");
    puppet_layer.puppet = Some(crate::after_effects::AePuppet {
        enabled: true,
        pins: vec![crate::after_effects::AePuppetPin {
            name: Some("head".to_string()),
            position: vec![0.4, 0.3],
            rest_position: Some(vec![0.5, 0.5]),
            starch: 20.0,
            bend: 15.0,
            ..Default::default()
        }],
        mesh: None,
    });
    let project = make_project("Main", vec![primitive, puppet_layer]);
    let directory = temp_dir("extras");
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    let baked = sprites(baked);
    assert_eq!(baked.len(), 2);
    assert!(report.unsupported.is_empty(), "{report:?}");
    assert!(baked
        .iter()
        .all(|layer| matches!(layer.object, BakedObject::Sprite(_))));

    // Live normalization infers primitives from ThreeD layers and Puppet from
    // effect data with pins.
    use crate::after_effects::{AeEffectRow, AeLayerRow, AeLiveSnapshot};
    let snapshot = AeLiveSnapshot {
        compositions: vec![crate::after_effects::AeCompositionRow {
            id: 1,
            name: "Main".to_string(),
            width: 640,
            height: 480,
            ..Default::default()
        }],
        layers: vec![
            AeLayerRow {
                id: 1,
                comp_id: 1,
                name: "Cube".to_string(),
                layer_type: AeLayerType::ThreeD,
                visible: true,
                ..Default::default()
            },
            AeLayerRow {
                id: 2,
                comp_id: 1,
                name: "Puppet".to_string(),
                layer_type: AeLayerType::Image,
                visible: true,
                ..Default::default()
            },
        ],
        effects: vec![AeEffectRow {
            id: 5,
            layer_id: 2,
            effect_index: 1,
            match_name: "ADBE FreePin3".to_string(),
            effect_type: "puppet".to_string(),
            arbitrary_json: Some(
                serde_json::json!({
                    "kind": "puppet",
                    "pins": [
                        { "name": "tail", "position": [0.2, 0.8], "restPosition": [0.5, 0.5], "starch": 10.0, "bend": 5.0 }
                    ]
                })
                .to_string(),
            ),
            ..Default::default()
        }],
        ..Default::default()
    };
    let normalized = crate::after_effects::AeProject::from_live(&snapshot, &Default::default());
    let layers = &normalized.items[0].layers;
    assert_eq!(layers[0].primitive.as_ref().unwrap().kind, "cube");
    let puppet = layers[1].puppet.as_ref().expect("puppet");
    assert_eq!(puppet.pins.len(), 1);
    assert_eq!(puppet.pins[0].name.as_deref(), Some("tail"));
}

#[test]
fn splits_frame_baking_to_unsupported_spans_with_bleed_and_overlap() {
    let directory = temp_dir("segments");
    let mut shape = shape_layer(10, "pulse");
    shape.effects_enabled = true;
    shape.channels.push(AeChannel {
        property: "position".to_string(),
        axis: "x".to_string(),
        keyframes: vec![
            AeKeyframe {
                time: 0.0,
                value: 0.0,
                ..Default::default()
            },
            AeKeyframe {
                time: 1000.0,
                value: 100.0,
                ..Default::default()
            },
        ],
    });
    shape.channels.push(AeChannel {
        property: "position".to_string(),
        axis: "y".to_string(),
        keyframes: vec![
            AeKeyframe {
                time: 0.0,
                value: 0.0,
                ..Default::default()
            },
            AeKeyframe {
                time: 1000.0,
                value: 50.0,
                ..Default::default()
            },
        ],
    });
    shape.effects.push(crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Exposure2".to_string(),
        effect_type: "exposure".to_string(),
        params: Some(serde_json::json!({
            "exposure": [
                { "time": 200.0, "value": 0.0 },
                { "time": 400.0, "value": 2.0 }
            ]
        })),
        enabled: true,
        ..Default::default()
    });
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions {
        disk_cache: true,
        cache_directories: vec![directory.to_string_lossy().to_string()],
        animation_frame_rate: Some(10.0),
        segment_overlap_ms: 50.0,
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(raster.times, vec![0.0, 200.0, 300.0, 350.0]);
    let baked = sprites(baked);
    assert_eq!(
        baked.len(),
        3,
        "{:?}",
        baked.iter().map(|l| &l.name).collect::<Vec<_>>()
    );
    let first = sprite_of(&baked[0]);
    let middle = sprite_of(&baked[1]);
    let last = sprite_of(&baked[2]);
    assert!(first.animation.is_none());
    assert_eq!(middle.animation.unwrap().frame_count, 2);
    assert!(last.animation.is_none());
    // Supported rest spans overlap into the baked segment by 50 ms.
    let first_span = first.command_time_span().unwrap();
    let last_span = last.command_time_span().unwrap();
    assert!(
        first_span.0 <= 0.0 && (first_span.1 - 250.0).abs() < 1e-6,
        "{first_span:?}"
    );
    assert!(
        (last_span.0 - 350.0).abs() < 1e-6 && last_span.1 >= 1000.0,
        "{last_span:?}"
    );
    assert_eq!(report.animations.len(), 1);
    assert_eq!(report.baked_frames, 2);
    assert!(directory.exists());
    assert!(report.cache_writes >= 3);
    // A second independent bake finds the cached textures on disk.
    let mut raster = MockRasterizer::default();
    let (_, second) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert!(second.cache_hits >= 3, "{second:?}");
    assert_eq!(second.cache_writes, 0);
}

#[test]
fn applies_sprite_and_animation_scale_without_changing_screen_size() {
    let directory = temp_dir("scales");
    let mut shape = shape_layer(10, "scaled");
    shape.channels.push(static_channel("position", "x", 100.0));
    shape.channels.push(static_channel("position", "y", 50.0));
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions {
        disk_cache: true,
        cache_directories: vec![directory.to_string_lossy().to_string()],
        sprite_scale: Some(2.0),
        animation_scale: Some(0.5),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, _) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(raster.scales, vec![2.0]);
    let baked = sprites(baked);
    let sprite = sprite_of(&baked[0]);
    assert!((sprite.initial_scale.x - 0.5).abs() < 1e-9);
    assert!((sprite.initial_scale.y - 0.5).abs() < 1e-9);
    assert!((sprite.initial_position.x - 100.0).abs() < 1e-9);
}

#[test]
fn animation_frames_use_their_own_scale_and_skip_report_lists_gpu_only_effects() {
    let directory = temp_dir("anim-scale-skip");
    let mut shape = shape_layer(10, "animated");
    shape.effects_enabled = true;
    shape.effects.push(crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Exposure2".to_string(),
        effect_type: "exposure".to_string(),
        params: Some(serde_json::json!({
            "exposure": [
                { "time": 200.0, "value": 0.0 },
                { "time": 400.0, "value": 2.0 }
            ]
        })),
        enabled: true,
        ..Default::default()
    });
    shape.effects.push(crate::after_effects::AeEffect {
        effect_index: 2,
        match_name: "ADBE Lens Flare".to_string(),
        effect_type: "lens flare".to_string(),
        enabled: true,
        ..Default::default()
    });
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions {
        disk_cache: true,
        cache_directories: vec![directory.to_string_lossy().to_string()],
        animation_frame_rate: Some(10.0),
        sprite_scale: Some(2.0),
        animation_scale: Some(0.5),
        backend: crate::processing::ProcessingBackend::Cpu,
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert!(raster.scales.contains(&2.0));
    assert!(raster.scales.contains(&0.5));
    let baked = sprites(baked);
    let animation = baked
        .iter()
        .find(|layer| sprite_of(layer).animation.is_some())
        .unwrap();
    let sprite = sprite_of(animation);
    assert!((sprite.initial_scale.x - 2.0).abs() < 1e-9);
    assert!((sprite.initial_scale.y - 2.0).abs() < 1e-9);
    assert!(report
        .skipped
        .iter()
        .any(|reason| reason.contains("ADBE Lens Flare")));
    assert!(report
        .notes
        .iter()
        .any(|note| note.contains("cpu=true, gpu=false")));
}

#[test]
fn projects_3d_layers_with_camera_perspective_orthographic_and_flat_modes() {
    let mut shape = shape_layer(10, "plane");
    shape.three_d = true;
    shape.channels.push(static_channel("position", "x", 500.0));
    shape.channels.push(static_channel("position", "y", 240.0));
    shape
        .channels
        .push(static_channel("position", "z", 2_666.666_666_666_666_5));
    let project = make_project("Main", vec![shape]);
    let directory = temp_dir("projection-modes");
    let run = |mode: crate::import::AeProjectionMode| -> (Vec2, Vec2, bool) {
        let options = AeStoryboardOptions {
            texture_directory: Some(directory.to_string_lossy().to_string()),
            projection: mode,
            ..Default::default()
        };
        let mut raster = MockRasterizer::default();
        let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
        let baked = sprites(baked);
        let sprite = sprite_of(&baked[0]);
        let scale = sprite
            .commands()
            .get(&CommandType::ScaleVec)
            .and_then(|commands| commands.first())
            .map(|command| command.end_value.as_vec2())
            .unwrap_or(sprite.initial_scale);
        (
            sprite.initial_position,
            scale,
            report.unsupported.iter().any(|entry| entry.contains("3d:")),
        )
    };
    let (perspective_pos, perspective_scale, perspective_warning) =
        run(crate::import::AeProjectionMode::Perspective);
    assert!(
        (perspective_pos.x - 410.0).abs() < 1e-3,
        "{perspective_pos:?}"
    );
    assert!(
        (perspective_scale.x - 0.5).abs() < 1e-3,
        "{perspective_scale:?}"
    );
    assert!(!perspective_warning);

    let (ortho_pos, ortho_scale, _) = run(crate::import::AeProjectionMode::Orthographic);
    assert!((ortho_pos.x - 500.0).abs() < 1e-3, "{ortho_pos:?}");
    assert!((ortho_scale.x - 1.0).abs() < 1e-3, "{ortho_scale:?}");

    let (flat_pos, flat_scale, _) = run(crate::import::AeProjectionMode::Flat2d);
    assert!((flat_pos.x - 500.0).abs() < 1e-3, "{flat_pos:?}");
    assert!((flat_scale.x - 1.0).abs() < 1e-3, "{flat_scale:?}");

    // Auto uses perspective for 3D layers.
    let (auto_pos, auto_scale, auto_warning) = run(crate::import::AeProjectionMode::Auto);
    assert!((auto_pos.x - 410.0).abs() < 1e-3, "{auto_pos:?}");
    assert!((auto_scale.x - 0.5).abs() < 1e-3, "{auto_scale:?}");
    assert!(!auto_warning);
}

#[test]
fn perspective_warp_bakes_rotated_3d_layers_into_screen_space() {
    let directory = temp_dir("projection-warp");
    let mut shape = shape_layer(10, "rotated");
    shape.three_d = true;
    shape.channels.push(static_channel("position", "x", 320.0));
    shape.channels.push(static_channel("position", "y", 240.0));
    shape.channels.push(AeChannel {
        property: "rotation".to_string(),
        axis: "y".to_string(),
        keyframes: vec![AeKeyframe {
            time: 0.0,
            value: 60.0_f64.to_radians(),
            ..Default::default()
        }],
    });
    let project = make_project("Main", vec![shape]);
    let render = |warp: bool| -> (Vec2, (u32, u32)) {
        let options = AeStoryboardOptions {
            texture_directory: Some(directory.to_string_lossy().to_string()),
            projection_warp: warp,
            ..Default::default()
        };
        let mut raster = MockRasterizer::default();
        let (baked, _report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
        let baked = sprites(baked);
        let sprite = sprite_of(&baked[0]);
        let file = directory.join(sprite.texture_path.strip_prefix("ae/").unwrap());
        let dims = image::open(&file).unwrap().to_rgba8().dimensions();
        (sprite.initial_position, dims)
    };
    let (warped_pos, warped_dims) = render(true);
    let (affine_pos, affine_dims) = render(false);
    assert_eq!(affine_dims, (4, 4));
    assert_ne!(
        warped_dims,
        (4, 4),
        "rotated texture should be warped: {warped_dims:?}"
    );
    assert!((warped_pos.y - affine_pos.y).abs() < 1e-6);
}

#[test]
fn bakes_complete_composition_frames_from_adobe_disk_cache() {
    let directory = temp_dir("adobe-cache-bake");
    let cache_dir = directory.join("ae-cache");
    let output_dir = directory.join("out");
    std::fs::create_dir_all(&cache_dir).unwrap();
    let mut bytes = vec![0u8; 56 + 2 * 4 * 2];
    bytes[0..4].copy_from_slice(&0x0004_31cbu32.to_le_bytes());
    bytes[4..8].copy_from_slice(&1u32.to_le_bytes());
    bytes[0x28..0x2c].copy_from_slice(&2u32.to_le_bytes());
    bytes[0x2c..0x30].copy_from_slice(&2u32.to_le_bytes());
    bytes[0x30..0x34].copy_from_slice(&8u32.to_le_bytes());
    bytes[0x34..0x38].copy_from_slice(&8u32.to_le_bytes());
    for offset in [56, 56 + 8] {
        bytes[offset..offset + 4].copy_from_slice(&[255, 10, 20, 30]); // A R G B
    }
    let filename = "frame.ADBE ICV.F128659.AAAAAOABVgMA.aecache";
    std::fs::write(cache_dir.join(filename), &bytes).unwrap();
    let comp = AeItem {
        id: 1,
        name: "Main".to_string(),
        kind: AeItemKind::Composition,
        width: 2,
        height: 2,
        duration: 1000.0,
        ..Default::default()
    };
    let project = AeProject {
        items: vec![comp],
        adobe_cache: Some(crate::after_effects::AeAdobeCache {
            directory: Some(cache_dir.to_string_lossy().to_string()),
            frames: vec![crate::after_effects::AeAdobeCacheFrame {
                composition: Some("Main".to_string()),
                time: Some(0.0),
                file: filename.to_string(),
                width: Some(2),
                height: Some(2),
            }],
        }),
        ..Default::default()
    };
    let options = AeStoryboardOptions {
        composition: Some("Main".to_string()),
        texture_directory: Some(output_dir.to_string_lossy().to_string()),
        ..Default::default()
    };
    let (baked, report) = bake_ae_layers_with(&project, &options, None).unwrap();
    let baked = sprites(baked);
    assert_eq!(baked.len(), 1);
    assert!(report
        .notes
        .iter()
        .any(|note| note.contains("adobe-cache: used")));
    let sprite = sprite_of(&baked[0]);
    let file = output_dir.join(sprite.texture_path.strip_prefix("ae/").unwrap());
    let frame = image::open(&file).unwrap().to_rgba8();
    assert_eq!(frame.dimensions(), (2, 2));
    assert_eq!(frame.get_pixel(0, 0).0, [10, 20, 30, 255]);

    // Disabling the Adobe cache ignores project cache data.
    let options = AeStoryboardOptions {
        composition: Some("Main".to_string()),
        texture_directory: Some(output_dir.to_string_lossy().to_string()),
        adobe_disk_cache: false,
        ..Default::default()
    };
    let (baked, report) = bake_ae_layers_with(&project, &options, None).unwrap();
    assert!(sprites(baked).is_empty());
    assert!(report
        .notes
        .iter()
        .any(|note| note == "adobe-cache: disabled"));
}

#[test]
fn ae_cache_option_disables_cache_hits_and_writes_but_keeps_outputs() {
    let directory = temp_dir("cache-disabled");
    let shape = shape_layer(10, "cached");
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        cache: false,
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(report.cache_hits, 0);
    assert_eq!(report.cache_writes, 0);
    assert!(report.notes.iter().any(|note| note == "cache: disabled"));
    let baked = sprites(baked);
    let sprite = sprite_of(&baked[0]);
    assert!(directory
        .join(sprite.texture_path.strip_prefix("ae/").unwrap())
        .exists());
}

#[test]
fn animated_fill_effect_bakes_native_color_commands_with_easing_and_hold() {
    let directory = temp_dir("native-fill");
    let mut shape = shape_layer(10, "fill");
    shape.effects_enabled = true;
    shape.effects.push(crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Fill".to_string(),
        effect_type: "fill".to_string(),
        params: Some(serde_json::json!({
            "color": [
                { "time": 0.0, "value": "#ff0000", "easing": "OutQuad",
                  "bezier": { "x1": 0.2, "y1": 0.0, "x2": 0.4, "y2": 1.0 } },
                { "time": 500.0, "value": "#00ff00", "hold": true },
                { "time": 1000.0, "value": "#0000ff" }
            ],
            "opacity": [
                { "time": 0.0, "value": 25.0,
                  "bezier": { "x1": 0.25, "y1": 0.1, "x2": 0.25, "y2": 1.0 } },
                { "time": 1000.0, "value": 100.0 }
            ]
        })),
        enabled: true,
        ..Default::default()
    });
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert!(report.animations.is_empty(), "{report:?}");
    assert_eq!(report.baked_frames, 0, "{report:?}");
    assert_eq!(raster.calls, 1, "Fill colour should not bake frames");
    let baked = sprites(baked);
    assert_eq!(baked.len(), 1);
    let sprite = sprite_of(&baked[0]);
    assert!(sprite.animation.is_none());
    let colors = &sprite.commands()[&crate::storyboarding::CommandType::Color];
    assert_eq!(colors.len(), 2, "{colors:?}");
    assert_eq!(colors[0].start_time, 0.0);
    assert_eq!(colors[0].end_time, 500.0);
    assert_eq!(
        colors[0].start_value,
        crate::storyboarding::CommandValue::Color(crate::math::Color4::from_rgb(1.0, 0.0, 0.0))
    );
    assert_eq!(
        colors[0].end_value,
        crate::storyboarding::CommandValue::Color(crate::math::Color4::from_rgb(0.0, 1.0, 0.0))
    );
    assert_eq!(colors[0].easing, crate::animations::OsbEasing::OutQuad);
    assert!(colors[0].cubic_bezier.is_some());
    assert_eq!(colors[1].start_time, 500.0);
    assert_eq!(colors[1].end_time, 1000.0);
    assert_eq!(colors[1].start_value, colors[1].end_value);
    let fades = &sprite.commands()[&crate::storyboarding::CommandType::Fade];
    assert_eq!(fades.len(), 1, "{fades:?}");
    assert!(
        (fades[0].start_value.as_scalar() - 0.25).abs() < 1e-9,
        "{fades:?}"
    );
    assert!((fades[0].end_value.as_scalar() - 1.0).abs() < 1e-9);
    assert!(fades[0].cubic_bezier.is_some());
}

#[test]
fn static_fill_effect_rasterizes_without_double_applying_fill_opacity() {
    let directory = temp_dir("static-fill");
    let mut shape = shape_layer(10, "fill");
    shape.effects_enabled = true;
    shape.channels.push(AeChannel {
        property: "opacity".to_string(),
        axis: String::new(),
        keyframes: vec![AeKeyframe {
            time: 0.0,
            value: 0.5,
            ..Default::default()
        }],
    });
    shape.effects.push(crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Fill".to_string(),
        effect_type: "fill".to_string(),
        params: Some(serde_json::json!({
            "color": "#ff0000",
            "opacity": 50.0
        })),
        enabled: true,
        ..Default::default()
    });
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert!(report.animations.is_empty(), "{report:?}");
    assert_eq!(report.baked_frames, 0, "{report:?}");
    assert_eq!(raster.calls, 1);
    let baked = sprites(baked);
    let sprite = sprite_of(&baked[0]);
    assert!(!sprite.commands().contains_key(&CommandType::Color));
    let fades = &sprite.commands()[&CommandType::Fade];
    assert_eq!(fades.len(), 1, "{fades:?}");
    assert!(
        (fades[0].start_value.as_scalar() - 0.5).abs() < 1e-9,
        "{fades:?}"
    );
}

#[test]
fn gamma_gain_effect_ignores_channel_gammas_when_baking_fill() {
    let directory = temp_dir("gamma-fill");
    let mut shape = shape_layer(10, "gamma");
    shape.effects_enabled = true;
    shape.effects.push(crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Gamma/Pedestal/Gain2".to_string(),
        effect_type: "fill".to_string(),
        params: Some(serde_json::json!({
            "ADBE Gamma/Pedestal/Gain2-0002": 0.25,
            "ADBE Gamma/Pedestal/Gain2-0005": 0.25,
            "color": [
                { "time": 0.0, "value": "#ff0000", "easing": "None" }
            ]
        })),
        enabled: true,
        ..Default::default()
    });
    let project = make_project("Main", vec![shape]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, _report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    let baked = sprites(baked);
    let sprite = sprite_of(&baked[0]);
    let colors = &sprite.commands()[&CommandType::Color];
    assert_eq!(colors.len(), 1, "{colors:?}");
    assert_eq!(
        colors[0].start_value,
        CommandValue::Color(crate::math::Color4::from_rgb(1.0, 0.0, 0.0))
    );
    let fades = sprite.commands().get(&CommandType::Fade);
    assert!(
        fades.is_none_or(|fades| fades
            .iter()
            .all(|fade| (fade.start_value.as_scalar() - 1.0).abs() < 1e-9)),
        "{fades:?}"
    );
}

#[test]
fn animated_text_animators_bake_native_per_glyph_commands() {
    let directory = temp_dir("native-text-animator");
    let mut text_layer = layer(10, "Title", AeLayerType::Text);
    text_layer.text = Some(AeText {
        input: "AB".to_string(),
        font_size: Some(32.0),
        color: Some("#ffffff".to_string()),
        animators: vec![crate::after_effects::AeTextAnimator {
            name: "Animator".to_string(),
            properties: Some(serde_json::json!({
                "ADBE Text Position 3D": [
                    { "time": 0.0, "value": [0.0, 0.0], "easing": "OutQuad" },
                    { "time": 1000.0, "value": [20.0, 0.0] }
                ],
                "ADBE Text Opacity": [
                    { "time": 0.0, "value": 0.0 },
                    { "time": 500.0, "value": 100.0, "hold": true },
                    { "time": 1000.0, "value": 100.0 }
                ]
            })),
            selectors: vec![crate::after_effects::AeTextSelector {
                start: 0.0,
                end: 100.0,
                properties: Some(serde_json::json!({
                    "ADBE Text Selector Offset": [
                        { "time": 0.0, "value": 0.0 },
                        { "time": 1000.0, "value": 0.0 }
                    ]
                })),
                ..Default::default()
            }],
        }],
        ..AeText::default()
    });
    text_layer
        .channels
        .push(static_channel("position", "x", 100.0));
    text_layer
        .channels
        .push(static_channel("position", "y", 50.0));
    let project = make_project("Main", vec![text_layer]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        animation_frame_rate: Some(10.0),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert!(report.animations.is_empty(), "{report:?}");
    assert_eq!(report.baked_frames, 0, "{report:?}");
    let baked = sprites(baked);
    assert_eq!(
        baked.len(),
        2,
        "{:?}",
        baked.iter().map(|l| &l.name).collect::<Vec<_>>()
    );
    for glyph in &baked {
        let sprite = sprite_of(glyph);
        assert!(sprite.animation.is_none());
        for kind in [
            crate::storyboarding::CommandType::Move,
            crate::storyboarding::CommandType::ScaleVec,
            crate::storyboarding::CommandType::Rotate,
            crate::storyboarding::CommandType::Fade,
            crate::storyboarding::CommandType::Color,
        ] {
            assert!(sprite.commands().contains_key(&kind), "missing {kind:?}");
        }
    }
}

#[test]
fn animated_glyph_texture_changes_use_texture_swapping_without_frame_baking() {
    struct ChangingRasterizer;
    impl AeRasterizer for ChangingRasterizer {
        fn render_layer(
            &mut self,
            request: &AeLayerRenderRequest<'_>,
        ) -> Result<AeLayerTexture, String> {
            let pixel = if request.time_ms >= 500.0 {
                Rgba([0, 255, 0, 255])
            } else {
                Rgba([255, 0, 0, 255])
            };
            Ok(AeLayerTexture {
                image: RgbaImage::from_pixel(1, 1, Rgba([0, 0, 0, 0])),
                glyphs: vec![AeGlyphTexture {
                    glyph_index: 0,
                    text: "A".to_string(),
                    image: RgbaImage::from_pixel(2, 2, pixel),
                    center: Vec2::ZERO,
                    size: Vec2::new(8.0, 8.0),
                    rotation: 0.0,
                    scale: Vec2::new(1.0, 1.0),
                    opacity: 1.0,
                    color: "#ffffff".to_string(),
                }],
                warnings: Vec::new(),
                skipped: Vec::new(),
            })
        }
    }
    let directory = temp_dir("native-glyph-swaps");
    let mut text_layer = layer(10, "Title", AeLayerType::Text);
    text_layer.text = Some(AeText {
        input: "A".to_string(),
        font_size: Some(32.0),
        color: Some("#ffffff".to_string()),
        animators: vec![crate::after_effects::AeTextAnimator {
            name: "Animator".to_string(),
            properties: Some(serde_json::json!({
                "ADBE Text Position 3D": [
                    { "time": 0.0, "value": [0.0, 0.0] },
                    { "time": 1000.0, "value": [20.0, 0.0] }
                ]
            })),
            selectors: Vec::new(),
        }],
        ..AeText::default()
    });
    text_layer
        .channels
        .push(static_channel("position", "x", 100.0));
    text_layer
        .channels
        .push(static_channel("position", "y", 50.0));
    let project = make_project("Main", vec![text_layer]);
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        animation_frame_rate: Some(10.0),
        ..Default::default()
    };
    let mut raster = ChangingRasterizer;
    let (storyboard, report) = from_ae_project_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(report.baked_frames, 0, "{report:?}");
    assert!(report.animations.is_empty(), "{report:?}");
    let sprites: Vec<_> = storyboard
        .layers()
        .flat_map(|layer| layer.sprites())
        .collect();
    assert_eq!(
        sprites.len(),
        2,
        "{:?}",
        sprites.iter().map(|s| &s.texture_path).collect::<Vec<_>>()
    );
    assert_ne!(sprites[0].texture_path, sprites[1].texture_path);
    assert!(sprites.iter().all(|sprite| sprite.animation.is_none()));
}

#[test]
fn bakes_mismatched_scale_axes_as_vector_commands() {
    let mut shape = shape_layer(10, "scaled");
    shape.channels.push(AeChannel {
        property: "scale".into(),
        axis: "x".into(),
        keyframes: vec![
            AeKeyframe {
                time: 0.0,
                value: 1.0,
                ..Default::default()
            },
            AeKeyframe {
                time: 1000.0,
                value: 2.0,
                ..Default::default()
            },
        ],
    });
    shape.channels.push(static_channel("scale", "y", 3.0));
    let project = make_project("Main", vec![shape]);
    let (baked, _) = bake_ae_layers_with(&project, &AeStoryboardOptions::default(), None).unwrap();
    let baked = sprites(baked);
    let sprite = sprite_of(&baked[0]);
    let commands = sprite
        .commands()
        .get(&CommandType::ScaleVec)
        .expect("box scale uses ScaleVec");
    assert_eq!(
        commands[0].start_value,
        CommandValue::Vector2(Vec2::new(1.0, 3.0))
    );
    assert_eq!(
        commands.last().unwrap().end_value,
        CommandValue::Vector2(Vec2::new(2.0, 3.0))
    );
    assert!(!sprite.commands().contains_key(&CommandType::Scale));

    // Both axes animated with different key times stay on one vector timeline.
    let mut shape = shape_layer(11, "skewed");
    shape.channels.push(AeChannel {
        property: "scale".into(),
        axis: "x".into(),
        keyframes: vec![
            AeKeyframe {
                time: 0.0,
                value: 1.0,
                ..Default::default()
            },
            AeKeyframe {
                time: 1000.0,
                value: 2.0,
                ..Default::default()
            },
        ],
    });
    shape.channels.push(AeChannel {
        property: "scale".into(),
        axis: "y".into(),
        keyframes: vec![
            AeKeyframe {
                time: 0.0,
                value: 1.0,
                ..Default::default()
            },
            AeKeyframe {
                time: 500.0,
                value: 4.0,
                ..Default::default()
            },
            AeKeyframe {
                time: 1000.0,
                value: 1.0,
                ..Default::default()
            },
        ],
    });
    let project = make_project("Main", vec![shape]);
    let (baked, _) = bake_ae_layers_with(&project, &AeStoryboardOptions::default(), None).unwrap();
    let baked = sprites(baked);
    let sprite = sprite_of(&baked[0]);
    let commands = sprite
        .commands()
        .get(&CommandType::ScaleVec)
        .expect("vector scale");
    assert!(commands.len() >= 2);
    assert_eq!(
        commands[0].start_value,
        CommandValue::Vector2(Vec2::new(1.0, 1.0))
    );
    assert!(commands
        .iter()
        .any(|command| { command.start_value == CommandValue::Vector2(Vec2::new(1.5, 4.0)) }));
    assert_eq!(
        commands.last().unwrap().end_value,
        CommandValue::Vector2(Vec2::new(2.0, 1.0))
    );
}

#[test]
fn reports_precomp_parent_features_that_cannot_expand() {
    let mut inner_child = layer(20, "child.png", AeLayerType::Image);
    inner_child.path = Some("assets/child.png".to_string());
    let inner = AeItem {
        id: 2,
        name: "Inner".to_string(),
        kind: AeItemKind::Composition,
        width: 640,
        height: 480,
        layers: vec![inner_child],
        ..AeItem::default()
    };
    let mut precomp = layer(30, "precomp", AeLayerType::Composition);
    precomp.source_id = Some(2);
    precomp.path = Some("Inner".to_string());
    precomp.effects_enabled = true;
    precomp.effects.push(crate::after_effects::AeEffect {
        match_name: "ADBE Tint".to_string(),
        effect_type: "tint".to_string(),
        enabled: true,
        ..Default::default()
    });
    precomp.matte = Some(crate::after_effects::AeTrackMatte::default());
    precomp.blending_mode = "Multiply".to_string();
    precomp.markers.push(crate::after_effects::AeMarker {
        time: 0.0,
        comment: "loop".to_string(),
        ..Default::default()
    });
    precomp
        .layer_styles
        .push(crate::after_effects::AeLayerStyle::default());
    let outer = AeItem {
        id: 1,
        name: "Outer".to_string(),
        kind: AeItemKind::Composition,
        width: 640,
        height: 480,
        layers: vec![precomp],
        ..AeItem::default()
    };
    let project = AeProject {
        items: vec![outer, inner],
        ..AeProject::default()
    };
    let options = AeStoryboardOptions {
        composition: Some("Outer".to_string()),
        ..Default::default()
    };
    let (_, report) = bake_ae_layers_with(&project, &options, None).unwrap();
    for kind in [
        "precomp-effect",
        "precomp-matte",
        "precomp-blend-mode",
        "precomp-markers",
        "precomp-layer-style",
    ] {
        assert!(
            report.unsupported.iter().any(|entry| entry.contains(kind)),
            "missing {kind}: {:?}",
            report.unsupported
        );
    }
}

#[test]
fn preserves_effect_layer_effects_in_storyboard() {
    let mut shape = layer(1, "shape", AeLayerType::Shape);
    shape.index = 2;
    shape.channels.push(static_channel("position", "x", 100.0));
    shape.channels.push(static_channel("position", "y", 100.0));
    shape.channels.push(static_channel("scale", "x", 100.0));
    shape.channels.push(static_channel("scale", "y", 100.0));
    shape.channels.push(static_channel("opacity", "", 100.0));
    shape.effects_enabled = true;
    shape.effects.push(crate::after_effects::AeEffect {
        match_name: "ADBE Fill".to_string(),
        effect_type: "fill".to_string(),
        display_name: Some("Fill".to_string()),
        enabled: true,
        params: Some(serde_json::json!({ "color": [1.0, 0.0, 0.0, 1.0] })),
        ..Default::default()
    });
    let mut adjustment = layer(2, "adjustment", AeLayerType::Adjustment);
    adjustment.index = 1;
    adjustment.effects_enabled = true;
    adjustment.effects.push(crate::after_effects::AeEffect {
        match_name: "ADBE Gaussian Blur 2".to_string(),
        effect_type: "gaussianBlur".to_string(),
        display_name: Some("Gaussian Blur".to_string()),
        enabled: true,
        params: Some(serde_json::json!({ "blurriness": 8.0 })),
        ..Default::default()
    });
    let comp = AeItem {
        id: 10,
        name: "Main".into(),
        kind: AeItemKind::Composition,
        layers: vec![adjustment, shape],
        ..AeItem::default()
    };
    let project = AeProject {
        items: vec![comp],
        ..AeProject::default()
    };
    let mut raster = MockRasterizer::default();
    let (mut storyboard, _) = from_ae_project_with(
        &project,
        &AeStoryboardOptions {
            bake_textures: false,
            ..Default::default()
        },
        Some(&mut raster),
    )
    .unwrap();
    let background = storyboard.layer(OsbLayer::Background);
    let names: Vec<&str> = background
        .effects()
        .iter()
        .map(|effect| effect.name.as_str())
        .collect();
    assert!(names.contains(&"Gaussian Blur"), "{names:?}");
    assert!(names.contains(&"Fill"), "{names:?}");
}

#[test]
fn ae_bake_detects_repeating_command_loops_and_option_disables_it() {
    let mut shape = shape_layer(10, "pulse");
    shape.osb_layer = Some(OsbLayer::Foreground);
    shape.channels.push(AeChannel {
        property: "opacity".to_string(),
        axis: String::new(),
        keyframes: (0..=5)
            .map(|index| AeKeyframe {
                time: f64::from(index) * 100.0,
                value: if index % 2 == 0 { 0.0 } else { 1.0 },
                ..Default::default()
            })
            .collect(),
    });
    let project = make_project("Main", vec![shape]);

    let options = AeStoryboardOptions {
        composition: Some("Main".to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (mut storyboard, _) = from_ae_project_with(&project, &options, Some(&mut raster)).unwrap();
    let sprite = &storyboard.layer(OsbLayer::Foreground).sprites()[0];
    assert_eq!(sprite.loops().len(), 1, "{sprite:?}");
    let group = &sprite.loops()[0];
    assert_eq!(group.start_time, 0.0);
    assert_eq!(group.count, 2);
    assert_eq!(group.iteration_span(), 200.0);
    assert_eq!(group.commands()[&CommandType::Fade].len(), 2);
    assert_eq!(
        sprite
            .commands()
            .get(&CommandType::Fade)
            .map_or(0, Vec::len),
        1
    );

    let options = AeStoryboardOptions {
        composition: Some("Main".to_string()),
        detect_loops: false,
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (mut storyboard, _) = from_ae_project_with(&project, &options, Some(&mut raster)).unwrap();
    let sprite = &storyboard.layer(OsbLayer::Foreground).sprites()[0];
    assert!(sprite.loops().is_empty(), "{sprite:?}");
    assert_eq!(sprite.commands()[&CommandType::Fade].len(), 5);
}

mod colour;
mod guide;
