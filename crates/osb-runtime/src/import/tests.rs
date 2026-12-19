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
fn reuses_sprites_with_non_overlapping_windows() {
    let plan = plan(
        &storyboard(),
        &ImportPlanOptions {
            reuse_sprites: true,
            ..Default::default()
        },
    );
    assert_eq!(plan.layers.len(), 2);
    assert_eq!(plan.layers[0].name, "dot (+1)");
    let fades = &plan.layers[0].sprite.as_ref().unwrap().commands()[&CommandType::Fade];
    // The hide at the first window's end and the re-show at the second's start.
    assert!(fades
        .iter()
        .any(|f| f.start_value == CommandValue::Scalar(0.0) && f.start_time == f.end_time));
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
    let layers: Vec<EstimateLayer<'_>> = (0..120)
        .map(|_| EstimateLayer {
            kind: ImportLayerKind::Sprite,
            osb_layer: OsbLayer::Foreground,
            path: "sb/a.png",
            commands: 10,
        })
        .collect();
    let uncapped = estimate("Map", &layers, 0);
    let capped = estimate("Map", &layers, 50);
    assert_eq!(uncapped.layers, 120);
    assert_eq!(uncapped.commands, 1200);
    assert_eq!(uncapped.assets, 1);
    assert_eq!(uncapped.largest_composition, 120);
    // 50 layers plus the two overflow sub-compositions.
    assert_eq!(capped.largest_composition, 52);
    assert!(capped.compositions > uncapped.compositions);
    assert!(capped.estimated_seconds < uncapped.estimated_seconds);
    assert_eq!(format_duration(45.0), "45s");
    assert_eq!(format_duration(80.0), "1m 20s");
    assert_eq!(format_duration(120.0), "2m");
    assert_eq!(format_duration(3900.0), "1h 5m");
}
