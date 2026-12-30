use super::*;

fn sprite_with(commands: &[(f64, f64)]) -> OsbSprite {
    let mut sprite = OsbSprite::new("sb/a.png", crate::storyboarding::OsbOrigin::Centre);
    for (start, end) in commands {
        sprite.fade(*start, *end, 0.0, 1.0, OsbEasing::None);
    }
    sprite
}

#[test]
fn names_assets_and_bases() {
    assert_eq!(asset_name("sb/dir\\light.png"), "light");
    assert_eq!(asset_name(".hidden"), ".hidden");
    assert_eq!(
        base_name("37292 Chata - Remind", Some("Chata"), Some("Remind (TV)")),
        "37292 Chata - Remind (TV)"
    );
    assert_eq!(
        base_name("37292 Chata - Remind", None, None),
        "37292 Chata - Remind"
    );
    assert_eq!(base_name("beatmap-x", None, None), "beatmap-x");
    assert_eq!(base_name("", None, None), "Storyboard Import");
}

#[test]
fn resolves_visibility_windows() {
    assert!(!visibility(&sprite_with(&[])).visible);
    assert!(!visibility(&sprite_with(&[(100.0, 100.0)])).visible);
    let window = visibility(&sprite_with(&[(0.0, 0.0), (500.0, 500.0)]));
    assert_eq!(
        (window.start, window.end, window.visible),
        (0.0, 500.0, true)
    );
    let mut looped = sprite_with(&[]);
    looped.start_loop_group(1000.0, 4.0);
    looped.fade(0.0, 250.0, 0.0, 1.0, OsbEasing::None);
    looped.end_group();
    let window = visibility(&looped);
    assert_eq!((window.start, window.end), (1000.0, 2000.0));
}

#[test]
fn normalizes_duplicate_and_same_start_commands() {
    let mut sprite = sprite_with(&[(100.0, 200.0), (100.0, 200.0), (0.0, 50.0), (100.0, 400.0)]);
    normalize_sprite(&mut sprite);
    let fades: Vec<(f64, f64)> = sprite.commands()[&CommandType::Fade]
        .iter()
        .map(|command| (command.start_time, command.end_time))
        .collect();
    assert_eq!(fades, [(0.0, 50.0), (100.0, 400.0)]);
}

fn storyboard() -> Storyboard {
    let mut storyboard = Storyboard::new();
    let layer = storyboard.layer(OsbLayer::Foreground);
    layer
        .create_sprite_at(
            "sb/dot.png",
            crate::storyboarding::OsbOrigin::Centre,
            Vec2::new(0.0, 0.0),
        )
        .move_(
            -500.0,
            0.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(100.0, 0.0),
            OsbEasing::None,
        );
    layer
        .create_sprite_at(
            "sb/dot.png",
            crate::storyboarding::OsbOrigin::Centre,
            Vec2::new(0.0, 0.0),
        )
        .fade(1000.0, 2000.0, 0.0, 1.0, OsbEasing::None);
    storyboard
        .layer(OsbLayer::Background)
        .create_sample("sb/hit.wav", 300.0, 80.0);
    storyboard
}

#[test]
fn plans_shifts_and_structures_layers() {
    let plan = plan(
        &storyboard(),
        &ImportPlanOptions {
            composition: Some("Map".into()),
            include_audio: true,
            audio_path: Some("audio.mp3".into()),
            ..Default::default()
        },
    );
    assert_eq!(plan.time_offset, 500.0);
    assert_eq!(plan.duration, 2500.0);
    assert_eq!(plan.audio.as_ref().unwrap().time, 500.0);
    // Draw order: the Background sample comes first.
    assert_eq!(plan.layers[0].kind, ImportLayerKind::Sample);
    let first = plan.layers[1].sprite.as_ref().unwrap();
    // Widescreen: x shifted by (854 - 640) / 2; time shifted by 500.
    let command = &first.commands()[&CommandType::Move][0];
    assert_eq!(command.start_time, 0.0);
    assert_eq!(
        command.start_value,
        CommandValue::Vector2(Vec2::new(107.0, 0.0))
    );
    assert_eq!(plan.layers[1].name, "dot");
    assert_eq!(plan.structure.groups.len(), 1);
    assert_eq!(plan.structure.groups[0].name, "(Foreground) Map");
    assert_eq!(plan.structure.groups[0].layers, [1, 2]);
    assert_eq!(plan.structure.samples, [0]);
    assert_eq!(plan.structure.main, "(Main) Map");
}

#[test]
fn owned_plan_matches_borrowed_plan() {
    let storyboard = storyboard();
    let options = ImportPlanOptions {
        composition: Some("Map".into()),
        include_audio: true,
        audio_path: Some("audio.mp3".into()),
        reuse_sprites: true,
        ..Default::default()
    };
    let borrowed = plan(&storyboard, &options);
    let owned = plan_owned(storyboard, &options);
    assert_eq!(owned, borrowed);
}

#[test]
fn reuses_sprites_with_non_overlapping_windows() {
    let plan = plan(
        &storyboard(),
        &ImportPlanOptions {
            reuse_sprites: true,
            ..Default::default()
        },
    );
    assert_eq!(plan.layers.len(), 2);
    // The sample keeps its place in the draw order; the merged sprite takes
    // its first instance's.
    assert_eq!(plan.layers[1].name, "dot (+1)");
    let fades = &plan.layers[1].sprite.as_ref().unwrap().commands()[&CommandType::Fade];
    // The hide at the first window's end and the re-show at the second's start.
    assert!(fades
        .iter()
        .any(|f| f.start_value == CommandValue::Scalar(0.0) && f.start_time == f.end_time));
}

/// A bar drawn early, a background drawn over it, and the same bar again
/// later, while the background is still on screen.
fn layered_storyboard(background_end: f64) -> Storyboard {
    let mut storyboard = Storyboard::new();
    let layer = storyboard.layer(OsbLayer::Background);
    let origin = crate::storyboarding::OsbOrigin::Centre;
    layer
        .create_sprite_at("sb/bar.png", origin, Vec2::new(0.0, 0.0))
        .fade(0.0, 1000.0, 1.0, 1.0, OsbEasing::None);
    layer
        .create_sprite_at("sb/bg.jpg", origin, Vec2::new(0.0, 0.0))
        .fade(500.0, background_end, 1.0, 1.0, OsbEasing::None);
    layer
        .create_sprite_at("sb/bar.png", origin, Vec2::new(0.0, 0.0))
        .fade(2000.0, 3000.0, 1.0, 1.0, OsbEasing::None);
    storyboard
}

#[test]
fn reuse_never_moves_a_sprite_under_one_drawn_before_it() {
    let options = ImportPlanOptions {
        reuse_sprites: true,
        ..Default::default()
    };
    // The background is on screen with the second bar: merging that bar into
    // the first would draw it under the background.
    let kept = plan(&layered_storyboard(4000.0), &options);
    let names: Vec<_> = kept
        .layers
        .iter()
        .map(|layer| layer.name.as_str())
        .collect();
    assert_eq!(names, ["bar", "bg", "bar"]);
    // Once the background is gone the bars can share a layer.
    let merged = plan(&layered_storyboard(1500.0), &options);
    let names: Vec<_> = merged
        .layers
        .iter()
        .map(|layer| layer.name.as_str())
        .collect();
    assert_eq!(names, ["bar (+1)", "bg"]);
}

#[test]
fn reuse_keeps_different_sprite_identity_apart() {
    let mut storyboard = Storyboard::new();
    let layer = storyboard.layer(OsbLayer::Foreground);
    layer
        .create_sprite_at(
            "sb/dot.png",
            crate::storyboarding::OsbOrigin::Centre,
            Vec2::new(0.0, 0.0),
        )
        .fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
    let second = layer.create_sprite_at(
        "sb/dot.png",
        crate::storyboarding::OsbOrigin::Centre,
        Vec2::new(0.0, 0.0),
    );
    second.initial_scale = Vec2::new(2.0, 2.0);
    second.initial_rotation = 0.5;
    second.fade(2000.0, 3000.0, 0.0, 1.0, OsbEasing::None);
    let plan = plan(
        &storyboard,
        &ImportPlanOptions {
            reuse_sprites: true,
            ..Default::default()
        },
    );
    assert_eq!(
        plan.layers.len(),
        2,
        "sprites with different state must not merge"
    );
    assert_eq!(plan.layers[0].sprite.as_ref().unwrap().initial_scale.x, 1.0);
    assert_eq!(plan.layers[1].sprite.as_ref().unwrap().initial_scale.x, 2.0);
}

#[test]
fn reuse_keeps_sprites_on_different_layers_apart() {
    let mut storyboard = Storyboard::new();
    for (layer, start) in [(OsbLayer::Background, 0.0), (OsbLayer::Foreground, 2000.0)] {
        storyboard
            .layer(layer)
            .create_sprite_at(
                "sb/dot.png",
                crate::storyboarding::OsbOrigin::Centre,
                Vec2::new(0.0, 0.0),
            )
            .fade(start, start + 1000.0, 0.0, 1.0, OsbEasing::None);
    }
    let plan = plan(
        &storyboard,
        &ImportPlanOptions {
            reuse_sprites: true,
            ..Default::default()
        },
    );
    assert_eq!(plan.layers.len(), 2);
    let groups: Vec<OsbLayer> = plan.structure.groups.iter().map(|g| g.osb_layer).collect();
    assert_eq!(groups, [OsbLayer::Background, OsbLayer::Foreground]);
}

#[test]
fn estimates_and_formats() {
    let layers: Vec<EstimateLayer<'_>> = (0..2000)
        .map(|_| EstimateLayer {
            kind: ImportLayerKind::Sprite,
            osb_layer: OsbLayer::Foreground,
            path: "sb/a.png",
            commands: 10,
        })
        .collect();
    let uncapped = estimate("Map", &layers, 0);
    let capped = estimate("Map", &layers, 50);
    assert_eq!(uncapped.layers, 2000);
    assert_eq!(uncapped.commands, 20000);
    assert_eq!(uncapped.assets, 1);
    assert_eq!(uncapped.largest_composition, 2000);
    // 50 layers plus the 39 overflow sub-compositions.
    assert_eq!(capped.largest_composition, 89);
    assert!(capped.compositions > uncapped.compositions);
    assert!(capped.estimated_seconds < uncapped.estimated_seconds);
    assert_eq!(format_duration(45.0), "45s");
    assert_eq!(format_duration(80.0), "1m 20s");
    assert_eq!(format_duration(120.0), "2m");
    assert_eq!(format_duration(3900.0), "1h 5m");
}

#[test]
fn bakes_aetoosb_structured_compositions_without_duplicates() {
    use crate::after_effects::{
        AeChannel, AeItem, AeItemKind, AeKeyframe, AeLayer, AeLayerType, AeProject,
    };
    let layer = |id: u32, name: &str, layer_type: AeLayerType| AeLayer {
        id,
        index: id,
        name: name.into(),
        layer_type,
        visible: true,
        start_time: 0.0,
        end_time: 1000.0,
        ..AeLayer::default()
    };
    let comp_layer = |id: u32, target: u32, name: &str| {
        let mut layer = layer(id, name, AeLayerType::Composition);
        layer.source_id = Some(target);
        layer
    };
    let main_comp = AeItem {
        id: 100,
        name: "(Main) SB".into(),
        kind: AeItemKind::Composition,
        layers: vec![
            comp_layer(10, 2, "(Background) SB"),
            comp_layer(11, 3, "(Foreground) SB"),
            comp_layer(12, 4, "(Samples) SB"),
            {
                let mut audio = layer(13, "song.mp3", AeLayerType::Audio);
                audio.path = Some("assets/song.mp3".into());
                audio.audio_level_left = Some(-6.0);
                audio.audio_level_right = Some(-6.0);
                audio
            },
        ],
        ..AeItem::default()
    };
    let mut bg = layer(20, "bg.png", AeLayerType::Image);
    bg.path = Some("assets/bg.png".into());
    let mut sync_audio = layer(21, "song.mp3", AeLayerType::Audio);
    sync_audio.path = Some("assets/song.mp3".into());
    let background_comp = AeItem {
        id: 2,
        name: "(Background) SB".into(),
        kind: AeItemKind::Composition,
        layers: vec![bg, sync_audio.clone()],
        ..AeItem::default()
    };
    let mut fg = layer(30, "fg.png", AeLayerType::Image);
    fg.path = Some("assets/fg.png".into());
    fg.osb_layer = Some(OsbLayer::Background);
    fg.channels.push(AeChannel {
        property: "opacity".into(),
        axis: String::new(),
        keyframes: vec![
            AeKeyframe::default(),
            AeKeyframe {
                time: 1000.0,
                value: 1.0,
                ..AeKeyframe::default()
            },
        ],
    });
    let mut ignored = layer(31, "skip.png", AeLayerType::Image);
    ignored.path = Some("assets/skip.png".into());
    ignored.ignore = true;
    let foreground_comp = AeItem {
        id: 3,
        name: "(Foreground) SB".into(),
        kind: AeItemKind::Composition,
        layers: vec![fg, ignored, sync_audio],
        ..AeItem::default()
    };
    let mut hit = layer(40, "hit.wav", AeLayerType::Audio);
    hit.path = Some("assets/hit.wav".into());
    hit.start_time = 500.0;
    let samples_comp = AeItem {
        id: 4,
        name: "(Samples) SB".into(),
        kind: AeItemKind::Composition,
        layers: vec![hit],
        ..AeItem::default()
    };
    let project = AeProject {
        items: vec![main_comp, background_comp, foreground_comp, samples_comp],
        ..AeProject::default()
    };
    let baked = bake_ae_layers(
        &project,
        &AeStoryboardOptions {
            asset_strip_prefix: "assets/".into(),
            asset_prefix: "sb/".into(),
            ..Default::default()
        },
    );
    let sprites: Vec<(&str, OsbLayer, &str)> = baked
        .iter()
        .filter_map(|layer| match &layer.object {
            super::BakedObject::Sprite(sprite) => Some((
                layer.name.as_str(),
                layer.osb_layer,
                sprite.texture_path.as_str(),
            )),
            _ => None,
        })
        .collect();
    assert_eq!(
        sprites,
        vec![
            ("bg.png", OsbLayer::Background, "sb/bg.png"),
            ("fg.png", OsbLayer::Foreground, "sb/fg.png")
        ]
    );
    let samples: Vec<(&str, f64, f64)> = baked
        .iter()
        .filter_map(|layer| match &layer.object {
            super::BakedObject::Sample(sample) => {
                Some((sample.path.as_str(), sample.time, sample.volume))
            }
            _ => None,
        })
        .collect();
    assert_eq!(samples.len(), 2, "{samples:?}");
    assert!(samples
        .iter()
        .any(|(path, time, _)| *path == "sb/hit.wav" && *time == 500.0));
    assert!(samples
        .iter()
        .any(|(path, time, volume)| *path == "sb/song.mp3"
            && *time == 0.0
            && (*volume - 50.0).abs() < 1.0));
}

#[test]
fn bakes_nested_overflow_comps_and_dedupes_audio() {
    use crate::after_effects::{AeItem, AeItemKind, AeLayer, AeLayerType, AeProject};
    let layer = |id: u32, name: &str, layer_type: AeLayerType| AeLayer {
        id,
        index: id,
        name: name.into(),
        layer_type,
        visible: true,
        start_time: 0.0,
        end_time: 1000.0,
        ..AeLayer::default()
    };
    let comp_layer = |id: u32, target: u32, name: &str| {
        let mut layer = layer(id, name, AeLayerType::Composition);
        layer.source_id = Some(target);
        layer
    };
    let mut bg = layer(20, "bg.png", AeLayerType::Image);
    bg.path = Some("assets/bg.png".into());
    let mut overflow_bg = layer(21, "overflow.png", AeLayerType::Image);
    overflow_bg.path = Some("assets/overflow.png".into());
    let mut sync_audio = layer(22, "song.mp3", AeLayerType::Audio);
    sync_audio.path = Some("assets/song.mp3".into());
    let background_comp = AeItem {
        id: 2,
        name: "(Background) SB".into(),
        kind: AeItemKind::Composition,
        layers: vec![
            bg,
            comp_layer(23, 22, "(Background) SB 2"),
            sync_audio.clone(),
        ],
        ..AeItem::default()
    };
    let overflow_comp = AeItem {
        id: 22,
        name: "(Background) SB 2".into(),
        kind: AeItemKind::Composition,
        layers: vec![overflow_bg, sync_audio.clone()],
        ..AeItem::default()
    };
    let mut hit = layer(40, "hit.wav", AeLayerType::Audio);
    hit.path = Some("assets/hit.wav".into());
    hit.start_time = 500.0;
    let samples_comp = AeItem {
        id: 4,
        name: "(Samples) SB".into(),
        kind: AeItemKind::Composition,
        layers: vec![hit.clone(), hit],
        ..AeItem::default()
    };
    let main_comp = AeItem {
        id: 100,
        name: "(Main) SB".into(),
        kind: AeItemKind::Composition,
        layers: vec![
            comp_layer(10, 2, "(Background) SB"),
            comp_layer(11, 4, "(Samples) SB"),
            sync_audio,
        ],
        ..AeItem::default()
    };
    let mut cycle = AeItem {
        id: 200,
        name: "(Main) Cyclic".into(),
        kind: AeItemKind::Composition,
        layers: vec![comp_layer(50, 200, "(Main) Cyclic")],
        ..AeItem::default()
    };
    cycle.markers.push(crate::after_effects::AeMarker {
        comment: "AeToOsb.imported".into(),
        ..Default::default()
    });
    let project = AeProject {
        items: vec![
            main_comp,
            background_comp,
            overflow_comp,
            samples_comp,
            cycle,
        ],
        ..AeProject::default()
    };
    let baked = bake_ae_layers(
        &project,
        &AeStoryboardOptions {
            asset_strip_prefix: "assets/".into(),
            asset_prefix: "sb/".into(),
            ..Default::default()
        },
    );
    let sprites: Vec<(&str, OsbLayer)> = baked
        .iter()
        .filter_map(|layer| match &layer.object {
            super::BakedObject::Sprite(sprite) => {
                Some((sprite.texture_path.as_str(), layer.osb_layer))
            }
            _ => None,
        })
        .collect();
    assert_eq!(
        sprites,
        vec![
            ("sb/bg.png", OsbLayer::Background),
            ("sb/overflow.png", OsbLayer::Background)
        ]
    );
    let samples: Vec<(&str, f64)> = baked
        .iter()
        .filter_map(|layer| match &layer.object {
            super::BakedObject::Sample(sample) => Some((sample.path.as_str(), sample.time)),
            _ => None,
        })
        .collect();
    assert_eq!(samples, vec![("sb/hit.wav", 500.0), ("sb/song.mp3", 0.0)]);
}

#[test]
fn import_plan_detects_repeating_loops_with_an_opt_out() {
    let make_storyboard = || {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer(OsbLayer::Foreground)
            .create_sprite("sb/dot.png", crate::storyboarding::OsbOrigin::Centre);
        for index in 0..3 {
            let start = f64::from(index) * 100.0;
            sprite.fade(start, start + 100.0, 0.0, 1.0, OsbEasing::None);
        }
        storyboard
    };
    let detected = plan(&make_storyboard(), &ImportPlanOptions::default());
    let sprite = detected.layers[0].sprite.as_ref().unwrap();
    assert_eq!(sprite.loops().len(), 1, "{sprite:?}");
    assert_eq!(sprite.loops()[0].start_time, 0.0);
    assert_eq!(sprite.loops()[0].count, 3);
    assert_eq!(sprite.loops()[0].iteration_span(), 100.0);
    assert_eq!(
        sprite
            .commands()
            .get(&CommandType::Fade)
            .map_or(0, Vec::len),
        0
    );

    let disabled = plan(
        &make_storyboard(),
        &ImportPlanOptions {
            detect_loops: false,
            ..Default::default()
        },
    );
    let sprite = disabled.layers[0].sprite.as_ref().unwrap();
    assert!(sprite.loops().is_empty(), "{sprite:?}");
    assert_eq!(sprite.commands()[&CommandType::Fade].len(), 3);
}

#[test]
fn default_sampling_depends_on_both_sprite_dimensions() {
    assert_eq!(default_sampling_for_size(49, 49), SamplingMode::Draft);
    assert_eq!(default_sampling_for_size(50, 49), SamplingMode::Bilinear);
    assert_eq!(default_sampling_for_size(49, 50), SamplingMode::Bilinear);
    assert_eq!(default_sampling_for_size(50, 50), SamplingMode::Bilinear);
    assert_eq!(default_sampling_for_size(1, 1), SamplingMode::Draft);
}

#[test]
fn plan_defaults_layer_sampling_by_sprite_size() {
    let directory = osb_core::io::temp_dir_guard("osbtk-import-plan-sampling").unwrap();
    std::fs::create_dir_all(directory.join("sb")).unwrap();
    for (name, width, height) in [
        ("small.png", 49u32, 49u32),
        ("wide.png", 50, 20),
        ("tall.png", 20, 50),
        ("anim0.png", 16, 16),
    ] {
        image::RgbaImage::new(width, height)
            .save(directory.join("sb").join(name))
            .unwrap();
    }
    let make_storyboard = || {
        let mut storyboard = Storyboard::new();
        let layer = storyboard.layer(OsbLayer::Foreground);
        let origin = crate::storyboarding::OsbOrigin::Centre;
        for path in [
            "sb/small.png",
            "sb/wide.png",
            "sb/tall.png",
            "sb/missing.png",
        ] {
            layer
                .create_sprite_at(path, origin, Vec2::new(0.0, 0.0))
                .fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
        }
        layer
            .create_animation(
                "sb/anim.png",
                2,
                100.0,
                OsbLoopType::LoopForever,
                origin,
                Vec2::new(0.0, 0.0),
            )
            .fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
        layer.create_sample("sb/hit.wav", 500.0, 80.0);
        storyboard
    };
    let default_plan = plan(
        &make_storyboard(),
        &ImportPlanOptions {
            mapset_path: Some(directory.to_string_lossy().to_string()),
            ..Default::default()
        },
    );
    assert_eq!(default_plan.sampling, None);
    let visual: Vec<Option<SamplingMode>> = default_plan
        .layers
        .iter()
        .filter(|layer| layer.sprite.is_some())
        .map(|layer| layer.sampling)
        .collect();
    assert_eq!(
        visual,
        [
            Some(SamplingMode::Draft),
            Some(SamplingMode::Bilinear),
            Some(SamplingMode::Bilinear),
            Some(SamplingMode::Bilinear),
            Some(SamplingMode::Draft),
        ]
    );
    let sample = default_plan
        .layers
        .iter()
        .find(|layer| layer.sample.is_some())
        .unwrap();
    assert_eq!(sample.sampling, None);

    // An explicit composition sampling mode overrides the per-layer defaults.
    let explicit = plan(
        &make_storyboard(),
        &ImportPlanOptions {
            mapset_path: Some(directory.to_string_lossy().to_string()),
            sampling: Some(SamplingMode::Bicubic),
            ..Default::default()
        },
    );
    assert_eq!(explicit.sampling, Some(SamplingMode::Bicubic));
    assert!(explicit.layers.iter().all(|layer| layer.sampling.is_none()));
}
