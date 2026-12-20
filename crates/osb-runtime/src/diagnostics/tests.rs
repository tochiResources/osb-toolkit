use crate::animations::OsbEasing;
use crate::math::Vec2;
use crate::storyboarding::OsbOrigin;

use super::*;

fn codes(report: &DiagnosticReport) -> Vec<DiagnosticCode> {
    report
        .diagnostics
        .iter()
        .map(|diagnostic| diagnostic.code)
        .collect()
}

#[test]
fn warns_about_mixed_scale_commands_and_exports_axis_scales() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.scale(0.0, 100.0, 1.0, 2.0, OsbEasing::None);
    sprite.scale_vec(
        100.0,
        200.0,
        Vec2::new(2.0, 2.0),
        Vec2::new(3.0, 1.0),
        OsbEasing::None,
    );
    let report = summarize(diagnose_storyboard(&storyboard));
    assert!(codes(&report).contains(&DiagnosticCode::CommandScaleConflict));
    let text = crate::optimize::export_osb(&storyboard);
    assert!(text.contains(" V,0,0,100,1,1,2,2"), "{text}");
    assert!(!text.contains(" S,"), "{text}");

    let mut clean = Storyboard::new();
    clean
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre)
        .scale(0.0, 100.0, 1.0, 2.0, OsbEasing::None);
    let report = summarize(diagnose_storyboard(&clean));
    assert!(!codes(&report).contains(&DiagnosticCode::CommandScaleConflict));
}

#[test]
fn warns_about_mixed_move_commands_and_exports_axis_moves() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.move_(
        0.0,
        100.0,
        Vec2::new(10.0, 20.0),
        Vec2::new(30.0, 40.0),
        OsbEasing::None,
    );
    sprite.move_x(100.0, 200.0, 30.0, 50.0, OsbEasing::None);
    let report = summarize(diagnose_storyboard(&storyboard));
    assert!(codes(&report).contains(&DiagnosticCode::CommandMoveConflict));
    let text = crate::optimize::export_osb(&storyboard);
    assert!(text.contains(" MX,0,0,100,10,30"), "{text}");
    assert!(text.contains(" MY,0,0,100,20,40"), "{text}");
    assert!(!text.contains(" M,"), "{text}");
}

#[test]
fn flags_sprites_that_are_never_drawn() {
    let mut storyboard = Storyboard::new();
    let layer = storyboard.layer("Foreground");
    layer
        .create_sprite("sb/hidden.png", OsbOrigin::Centre)
        .fade(0.0, 100.0, 0.0, 0.0, OsbEasing::None);
    layer.create_sprite("sb/shown.png", OsbOrigin::Centre).fade(
        0.0,
        100.0,
        0.0,
        1.0,
        OsbEasing::None,
    );
    let report = summarize(diagnose_storyboard(&storyboard));
    let invisible: Vec<_> = report
        .diagnostics
        .iter()
        .filter(|finding| finding.code == DiagnosticCode::SpriteInvisible)
        .collect();
    assert_eq!(invisible.len(), 1);
    assert_eq!(invisible[0].sprite, Some(0));
}

#[test]
fn flags_duplicate_overlap_and_noop_commands() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None); // duplicate
    sprite.fade(50.0, 150.0, 1.0, 0.0, OsbEasing::None); // overlaps the first
    sprite.move_(200.0, 200.0, Vec2::ZERO, Vec2::ZERO, OsbEasing::None); // no-op

    let report = summarize(diagnose_storyboard(&storyboard));
    let codes = codes(&report);
    assert!(codes.contains(&DiagnosticCode::CommandDuplicate));
    assert!(codes.contains(&DiagnosticCode::CommandOverlap));
    assert!(codes.contains(&DiagnosticCode::CommandNoop));
    assert!(report.warning_count >= 2);
    assert!(report.info_count >= 1);
}

#[test]
fn flags_an_empty_texture_and_an_invalid_range() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("", OsbOrigin::Centre);
    sprite.fade(100.0, 0.0, 0.0, 1.0, OsbEasing::None);

    let report = summarize(diagnose_storyboard(&storyboard));
    let codes = codes(&report);
    assert!(codes.contains(&DiagnosticCode::SpriteEmptyTexture));
    assert!(codes.contains(&DiagnosticCode::CommandInvalidRange));
    assert!(report.error_count >= 2);
}

#[test]
fn flags_empty_layers_loops_triggers_and_long_commands() {
    let mut storyboard = Storyboard::new();
    storyboard.layer("Empty");
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 20_000.0, 0.0, 1.0, OsbEasing::None);
    sprite.start_loop_group(0.0, 0.0);
    sprite.end_group();
    sprite.start_trigger_group("Passing", 100.0, 0.0, 0);
    sprite.end_group();

    let report = summarize(diagnose_storyboard(&storyboard));
    let codes = codes(&report);
    assert!(codes.contains(&DiagnosticCode::LayerEmpty));
    assert!(codes.contains(&DiagnosticCode::LoopInvalidCount));
    assert!(codes.contains(&DiagnosticCode::LoopEmpty));
    assert!(codes.contains(&DiagnosticCode::TriggerInvalidRange));
    assert!(codes.contains(&DiagnosticCode::TriggerEmpty));
    assert!(codes.contains(&DiagnosticCode::CommandSplitRecommended));
}

#[test]
fn flags_osb_text_that_the_importer_cannot_interpret() {
    let diagnostics = diagnose_osb_text(
        "osu file format v14\n\n[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\nGarbage,1,2\n",
    );
    assert_eq!(diagnostics.len(), 1);
    assert_eq!(diagnostics[0].code, DiagnosticCode::OsbMalformedLine);
}

#[test]
fn flags_mapset_timing_and_offscreen_issues() {
    let beatmap = crate::mapset::parse_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\
         [TimingPoints]\n0,500,4,2,1,100,1,0\n0,500,4,2,1,100,1,0\n\
         [HitObjects]\n600,500,1000,1,0\n",
    )
    .unwrap();
    let report = summarize(diagnose_beatmap(&beatmap));
    let codes = codes(&report);
    assert!(codes.contains(&DiagnosticCode::OsuTimingOverlap));
    assert!(codes.contains(&DiagnosticCode::OsuHitObjectOffscreen));
}

#[test]
fn a_clean_storyboard_has_no_findings() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    sprite.move_(
        100.0,
        200.0,
        Vec2::new(0.0, 0.0),
        Vec2::new(100.0, 0.0),
        OsbEasing::None,
    );

    let report = summarize(diagnose_storyboard(&storyboard));
    assert!(report.diagnostics.is_empty(), "{:?}", codes(&report));
}

#[test]
fn flags_mapset_sanity() {
    let beatmap = Beatmap::default();
    let report = summarize(diagnose_beatmap(&beatmap));
    let codes = codes(&report);
    assert!(codes.contains(&DiagnosticCode::OsuAudioMissing));
    assert!(codes.contains(&DiagnosticCode::OsuTimingNone));
    assert!(codes.contains(&DiagnosticCode::OsuHitObjectsNone));
}
