use super::*;
use crate::math::Vec2;
use crate::storyboarding::{OsbOrigin, Storyboard};

pub(super) fn storyboard() -> Storyboard {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None); // duplicate
    sprite.fade(200.0, 200.0, 1.0, 1.0, OsbEasing::None); // redundant no-op
    sprite.move_(
        100.0,
        200.0,
        Vec2::new(0.0, 0.0),
        Vec2::new(10.0, 0.0),
        OsbEasing::None,
    );
    sprite.move_(
        200.0,
        300.0,
        Vec2::new(10.0, 0.0),
        Vec2::new(20.0, 0.0),
        OsbEasing::None,
    );
    storyboard
}

#[test]
fn removes_duplicates_and_redundant_commands() {
    let mut storyboard = storyboard();
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            remove_redundant: true,
            deduplicate: true,
            merge_adjacent: true,
            split_threshold: None,
            flatten_loops: false,
            ..Default::default()
        },
    );
    assert_eq!(stats.removed, 1);
    assert_eq!(stats.deduplicated, 1);
    assert_eq!(stats.merged, 1); // the two moves are continuous
    assert_eq!(stats.commands_after, 2);
}

#[test]
fn splits_long_commands() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.move_(
        0.0,
        1000.0,
        Vec2::new(0.0, 0.0),
        Vec2::new(100.0, 0.0),
        OsbEasing::None,
    );
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            split_threshold: Some(250.0),
            ..Default::default()
        },
    );
    assert_eq!(stats.split, 3); // 1000ms -> 4 x 250ms
    assert_eq!(stats.commands_after, 4);
}

#[test]
fn flattens_loop_groups_into_absolute_commands() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.start_loop_group(0.0, 2.0);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    sprite.end_group();
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            flatten_loops: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.loops_flattened, 1);
    let layer = storyboard.layer("Foreground");
    let sprite = &layer.sprites()[0];
    assert!(sprite.loops().is_empty());
    let fades = sprite.commands().get(&CommandType::Fade).unwrap();
    assert_eq!(fades.len(), 2);
    assert_eq!(fades[1].start_time, 100.0);
    assert_eq!(fades[1].end_time, 200.0);
}

#[test]
fn detects_repeated_fade_commands_as_loop() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    for index in 0..3 {
        let start = index as f64 * 100.0;
        sprite.fade(start, start + 100.0, 0.0, 1.0, OsbEasing::None);
    }
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            detect_loops: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.loops_detected, 1);
    assert_eq!(stats.commands_before, 3);
    assert_eq!(stats.commands_after, 1);
    let layer = storyboard.layer("Foreground");
    let sprite = &layer.sprites()[0];
    assert!(sprite
        .commands()
        .get(&CommandType::Fade)
        .is_none_or(Vec::is_empty));
    assert_eq!(sprite.loops().len(), 1);
    let group = &sprite.loops()[0];
    assert_eq!(group.start_time, 0.0);
    assert_eq!(group.count, 3);
    assert_eq!(group.iteration_span(), 100.0);
    let fades = &group.commands()[&CommandType::Fade];
    assert_eq!(fades.len(), 1);
    assert_eq!(fades[0].start_time, 0.0);
    assert_eq!(fades[0].end_time, 100.0);
    assert_eq!(fades[0].start_value, CommandValue::Scalar(0.0));
    assert_eq!(fades[0].end_value, CommandValue::Scalar(1.0));
}

#[test]
fn detects_mixed_command_loop_after_prefix_and_outro() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 50.0, 0.2, 0.3, OsbEasing::None);
    for index in 0..2 {
        let start = 100.0 + index as f64 * 100.0;
        sprite.fade(start, start + 100.0, 0.0, 1.0, OsbEasing::OutQuad);
        sprite.move_(
            start,
            start + 100.0,
            Vec2::new(10.0, 20.0),
            Vec2::new(30.0, 40.0),
            OsbEasing::None,
        );
    }
    sprite.fade(400.0, 500.0, 0.4, 0.5, OsbEasing::None);
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            detect_loops: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.loops_detected, 1);
    let layer = storyboard.layer("Foreground");
    let sprite = &layer.sprites()[0];
    let fades = &sprite.commands()[&CommandType::Fade];
    assert_eq!(fades.len(), 2);
    assert_eq!(fades[0].start_time, 0.0);
    assert_eq!(fades[1].start_time, 400.0);
    assert!(sprite
        .commands()
        .get(&CommandType::Move)
        .is_none_or(Vec::is_empty));
    let group = &sprite.loops()[0];
    assert_eq!(group.start_time, 100.0);
    assert_eq!(group.count, 2);
    assert_eq!(group.iteration_span(), 100.0);
    assert_eq!(group.commands()[&CommandType::Fade].len(), 1);
    assert_eq!(group.commands()[&CommandType::Move].len(), 1);
    assert_eq!(
        group.commands()[&CommandType::Fade][0].easing,
        OsbEasing::OutQuad
    );
}

#[test]
fn ignores_non_repeating_or_gapped_commands() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    for index in 0..3 {
        let start = index as f64 * 100.0;
        sprite.fade(
            start,
            start + 100.0,
            0.0,
            1.0 + index as f64 * 0.1,
            OsbEasing::None,
        );
    }
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            detect_loops: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.loops_detected, 0);
    assert_eq!(
        storyboard.layer("Foreground").sprites()[0]
            .commands()
            .get(&CommandType::Fade)
            .map_or(0, Vec::len),
        3
    );

    let mut gapped = Storyboard::new();
    let sprite = gapped
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    for index in 0..3 {
        let start = index as f64 * 100.0;
        sprite.fade(start, start + 50.0, 0.0, 1.0, OsbEasing::None);
    }
    let stats = optimize_storyboard(
        &mut gapped,
        &OptimizeOptions {
            detect_loops: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.loops_detected, 0);
    assert!(gapped.layer("Foreground").sprites()[0].loops().is_empty());
}

#[test]
fn detects_long_contiguous_loop_without_quadratic_validation() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    for index in 0..2000 {
        let start = index as f64 * 50.0;
        sprite.scale(start, start + 50.0, 1.0, 1.0, OsbEasing::None);
    }
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            detect_loops: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.loops_detected, 1);
    let sprite = &storyboard.layer("Foreground").sprites()[0];
    assert_eq!(sprite.loops().len(), 1);
    assert_eq!(sprite.loops()[0].count, 2000);
    assert_eq!(sprite.loops()[0].iteration_span(), 50.0);
    assert_eq!(sprite.loops()[0].commands()[&CommandType::Scale].len(), 1);
    assert!(sprite.commands().values().all(Vec::is_empty));
}

#[test]
fn loop_detection_preserves_invalid_duration_commands_inside_the_span() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    for index in 0..3 {
        let start = index as f64 * 100.0;
        sprite.fade(start, start + 100.0, 0.0, 1.0, OsbEasing::None);
    }
    // A malformed command with an invalid (end < start) range is ignored by
    // loop matching; collapsing the valid loop must not silently delete it.
    sprite.fade(50.0, 40.0, 0.25, 0.75, OsbEasing::None);
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            detect_loops: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.loops_detected, 1);
    let sprite = &storyboard.layer("Foreground").sprites()[0];
    assert_eq!(sprite.loops().len(), 1);
    let remaining = &sprite.commands()[&CommandType::Fade];
    assert_eq!(remaining.len(), 1);
    assert_eq!(remaining[0].start_time, 50.0);
    assert_eq!(remaining[0].end_time, 40.0);
}

#[test]
fn detects_multiple_loops_in_one_sprite() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    for index in 0..3 {
        let start = index as f64 * 100.0;
        sprite.fade(start, start + 100.0, 0.0, 0.5, OsbEasing::None);
    }
    for index in 0..2 {
        let start = 1000.0 + index as f64 * 200.0;
        sprite.rotate(start, start + 200.0, 0.25, 0.75, OsbEasing::None);
    }
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            detect_loops: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.loops_detected, 2);
    let sprite = &storyboard.layer("Foreground").sprites()[0];
    assert_eq!(sprite.loops().len(), 2);
    assert_eq!(sprite.loops()[0].count, 3);
    assert_eq!(sprite.loops()[1].count, 2);
    assert!(sprite.commands().values().all(Vec::is_empty));
}

#[test]
fn detect_loops_option_can_be_disabled() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    for index in 0..3 {
        let start = index as f64 * 100.0;
        sprite.fade(start, start + 100.0, 0.0, 1.0, OsbEasing::None);
    }
    let stats = optimize_storyboard(&mut storyboard, &OptimizeOptions::default());
    assert_eq!(stats.loops_detected, 0);
    let sprite = &storyboard.layer("Foreground").sprites()[0];
    assert!(sprite.loops().is_empty());
    assert_eq!(sprite.commands()[&CommandType::Fade].len(), 3);
}

#[test]
fn export_detects_loops_by_default_and_can_disable() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    for index in 0..3 {
        let start = index as f64 * 100.0;
        sprite.fade(start, start + 100.0, 0.0, 1.0, OsbEasing::None);
    }
    let detected = export_osb(&storyboard);
    assert!(detected.contains(" L,0,3"), "{detected}");
    assert_eq!(
        detected
            .lines()
            .filter(|line| line.trim_start().starts_with("F,"))
            .count(),
        1,
        "{detected}"
    );
    // Exporting must not mutate the source storyboard.
    assert!(storyboard.layer("Foreground").sprites()[0]
        .loops()
        .is_empty());
    assert_eq!(
        storyboard.layer("Foreground").sprites()[0]
            .commands()
            .get(&CommandType::Fade)
            .map_or(0, Vec::len),
        3
    );

    let raw = export_osb_with_settings(
        &storyboard,
        &ExportSettings {
            detect_loops: false,
            ..ExportSettings::default()
        },
    );
    assert!(!raw.contains(" L,"), "{raw}");
    assert_eq!(
        raw.lines()
            .filter(|line| line.trim_start().starts_with("F,"))
            .count(),
        3,
        "{raw}"
    );
}

#[test]
fn flattens_trigger_groups_into_top_level_commands() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.start_trigger_group("Passing", 0.0, 100.0, 0);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    sprite.end_group();

    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            flatten_triggers: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.triggers_flattened, 1);
    let layer = storyboard.layer("Foreground");
    let sprite = &layer.sprites()[0];
    assert!(sprite.triggers().is_empty());
    assert_eq!(sprite.commands().get(&CommandType::Fade).unwrap().len(), 1);
}

#[test]
fn deduplicates_and_sorts_sprites() {
    let mut storyboard = Storyboard::new();
    for (path, time) in [
        ("sb/late.png", 100.0),
        ("sb/early.png", 0.0),
        ("sb/early.png", 0.0),
    ] {
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite(path, OsbOrigin::Centre);
        sprite.fade(time, time + 100.0, 0.0, 1.0, OsbEasing::None);
    }
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            deduplicate_sprites: true,
            sort_sprites: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.sprites_deduplicated, 1);
    let layer = storyboard.layer("Foreground");
    assert_eq!(layer.sprites().len(), 2);
    assert_eq!(layer.sprites()[0].texture_path, "sb/early.png");
    assert_eq!(layer.sprites()[1].texture_path, "sb/late.png");
}
