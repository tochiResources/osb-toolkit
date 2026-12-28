//! Tests for Shatter, Card Dance, CC Pixel Polly, Lightning, Advanced
//! Lightning, Numbers, Timecode, Stroke, Write-on, Vegas and Scribble.

use serde_json::json;

use super::tests::{bake, count, effect, generated, particle_options, project, solid};
use super::tests_effects::{scalars, vectors};
use super::*;
use crate::after_effects::AeMask;
use crate::storyboarding::CommandType;

/// A solid with a 400 × 300 rectangle mask (perimeter 1400 px).
fn masked(name: &str, effect: AeEffect) -> AeLayer {
    let vertices: Vec<_> = [[120, 90], [520, 90], [520, 390], [120, 390]]
        .iter()
        .map(|position| json!({ "position": position }))
        .collect();
    AeLayer {
        masks: vec![AeMask {
            index: 1,
            path: Some(json!({ "closed": true, "vertices": vertices })),
            ..AeMask::default()
        }],
        ..solid(1, name, effect)
    }
}

fn ramp(from: serde_json::Value, to: serde_json::Value) -> serde_json::Value {
    json!([{ "time": 0, "value": from }, { "time": 1000, "value": to }])
}

#[test]
fn recognises_the_shape_generators() {
    let kind = |match_name: &str| {
        generator_kind(&AeEffect {
            match_name: match_name.into(),
            ..AeEffect::default()
        })
    };
    assert_eq!(kind("ADBE Shatter"), Some(GeneratorKind::Shatter));
    assert_eq!(kind("ADBE Card Dance"), Some(GeneratorKind::CardDance));
    assert_eq!(kind("ADBE Lightning"), Some(GeneratorKind::Lightning));
    assert_eq!(kind("ADBE Numbers2"), Some(GeneratorKind::Numbers));
    assert_eq!(kind("ADBE Timecode"), Some(GeneratorKind::Timecode));
    assert_eq!(kind("ADBE Stroke"), Some(GeneratorKind::Stroke));
    assert_eq!(kind("ADBE Write-on"), Some(GeneratorKind::WriteOn));
    assert_eq!(kind("ADBE Vegas"), Some(GeneratorKind::Vegas));
    assert_eq!(kind("CC Pixel Polly"), Some(GeneratorKind::PixelPolly));
    assert_eq!(
        kind("ADBE Lightning 2"),
        Some(GeneratorKind::AdvancedLightning)
    );
    assert_eq!(kind("ADBE Scribble"), Some(GeneratorKind::Scribble));
    assert_eq!(kind("ec.sim.carddance"), Some(GeneratorKind::CardDance));
    assert_eq!(
        kind("ec.obsolete.lightning"),
        Some(GeneratorKind::Lightning)
    );
}

#[test]
fn shatter_breaks_pieces_inside_the_force_and_coarsens_past_the_cap() {
    let params = json!({ "pattern": 3, "repetitions": 4 });
    let scene = project(vec![solid(1, "glass", effect("ADBE Shatter", params))]);
    let (baked, report) = bake(&scene, &particle_options(256));
    let pieces = generated(&baked, "ADBE Shatter");
    // 160 px squares around the centre: 4 columns by 4 rows overlap the layer.
    assert_eq!(pieces.len(), 16);
    // The pieces replace the layer.
    assert_eq!(baked.len(), 16, "{:?}", report.notes);
    let flying = pieces
        .iter()
        .filter(|sprite| count(sprite, CommandType::Move) > 2)
        .count();
    assert!((4..16).contains(&flying), "{flying} pieces fly");
    let (again, _) = bake(&scene, &particle_options(256));
    let moves = |sprites: Vec<&OsbSprite>| -> Vec<Vec<(Vec2, Vec2)>> {
        sprites
            .iter()
            .map(|sprite| vectors(sprite, CommandType::Move))
            .collect()
    };
    assert_eq!(moves(pieces), moves(generated(&again, "ADBE Shatter")));

    let (baked, report) = bake(&scene, &particle_options(6));
    assert!(generated(&baked, "ADBE Shatter").len() <= 6);
    assert!(report
        .notes
        .iter()
        .any(|note| note.contains("repetitions lowered")));
}

#[test]
fn card_dance_turns_each_card_and_falls_back_past_the_cap() {
    let params = json!({ "rows": 2, "columns": 2, "zRotation/zRotOffset": 90 });
    let scene = project(vec![solid(1, "cards", effect("ADBE Card Dance", params))]);
    let (baked, _) = bake(&scene, &particle_options(256));
    let cards = generated(&baked, "ADBE Card Dance");
    assert_eq!(cards.len(), 4);
    for card in &cards {
        let turns = scalars(card, CommandType::Rotate);
        assert!(
            turns
                .iter()
                .all(|(a, _)| (a - std::f64::consts::FRAC_PI_2).abs() < 1e-6),
            "{turns:?}"
        );
    }

    let params = json!({ "rows": 20, "columns": 20 });
    let scene = project_with("cards", effect("ADBE Card Dance", params));
    let (baked, report) = bake(&scene, &particle_options(100));
    assert!(generated(&baked, "ADBE Card Dance").is_empty());
    assert!(report
        .unsupported
        .iter()
        .any(|line| line.contains("ADBE Card Dance")));
}

fn project_with(name: &str, effect: AeEffect) -> crate::after_effects::AeProject {
    project(vec![solid(1, name, effect)])
}

#[test]
fn lightning_draws_a_glow_and_a_core_per_segment() {
    let params = json!({ "detailLevel": 0, "branching": 0, "blendingMode": 1 });
    let (baked, _) = bake(
        &project_with("bolt", effect("ADBE Lightning", params)),
        &particle_options(256),
    );
    let sprites = generated(&baked, "ADBE Lightning");
    assert_eq!(sprites.len(), 14);
    assert!(sprites
        .iter()
        .all(|sprite| count(sprite, CommandType::Parameter) == 1));
    // The bolt flickers: its segments move.
    assert!(sprites
        .iter()
        .any(|sprite| count(sprite, CommandType::Move) > 2));
    // The cap halves into glow/core pairs.
    let params = json!({ "detailLevel": 2 });
    let (baked, report) = bake(
        &project_with("bolt", effect("ADBE Lightning", params)),
        &particle_options(10),
    );
    assert!(generated(&baked, "ADBE Lightning").len() <= 10);
    assert!(report
        .notes
        .iter()
        .any(|note| note.contains("bolt segments")));
}

#[test]
fn numbers_switch_one_glyph_sprite_per_digit_shown() {
    let params = json!({ "type": 0, "decimalPlaces": 0, "value": ramp(json!(0), json!(9)) });
    let (baked, _) = bake(
        &project_with("count", effect("ADBE Numbers2", params)),
        &particle_options(256),
    );
    let digits = generated(&baked, "ADBE Numbers2");
    assert_eq!(digits.len(), 10);
    for digit in &digits {
        // Glyphs switch instantly.
        let fades = digit
            .commands()
            .get(&CommandType::Fade)
            .cloned()
            .unwrap_or_default();
        assert!(fades.iter().all(|fade| fade.start_time == fade.end_time));
    }
    // The red fill colours every glyph.
    assert!(digits
        .iter()
        .all(|digit| count(digit, CommandType::Color) == 1));
}

#[test]
fn timecode_counts_frames_with_two_digit_positions() {
    let params = json!({ "displayFormat": 1 });
    let (baked, _) = bake(
        &project_with("tc", effect("ADBE Timecode", params)),
        &particle_options(256),
    );
    // "0".."9", then "10".."30": ten glyphs in each of two positions.
    assert_eq!(generated(&baked, "ADBE Timecode").len(), 20);
}

#[test]
fn stroke_reveals_the_mask_from_start_to_end() {
    let params = json!({ "brushSize": 4, "end": ramp(json!(0), json!(100)) });
    let scene = project(vec![masked("outline", effect("ADBE Stroke", params))]);
    let (baked, report) = bake(&scene, &particle_options(256));
    let bars = generated(&baked, "ADBE Stroke");
    assert!(
        bars.len() > 50,
        "{} bars: {:?}",
        bars.len(),
        report.unsupported
    );
    for bar in &bars {
        let fades = scalars(bar, CommandType::Fade);
        assert_eq!(fades.first().map(|fade| fade.0), Some(0.0));
        assert!(fades.iter().any(|fade| fade.1 > 0.0));
    }
    let params = json!({ "paintStyle": 2 });
    let scene = project(vec![masked("outline", effect("ADBE Stroke", params))]);
    let (_, report) = bake(&scene, &particle_options(256));
    assert!(report
        .unsupported
        .iter()
        .any(|line| line.contains("Reveal Original")));
}

#[test]
fn write_on_lays_dabs_along_the_brush_and_joins_them_past_the_cap() {
    let params = json!({
        "brushPosition": ramp(json!([100, 100]), json!([500, 100])),
        "brushSpacing": 0.1,
    });
    let scene = project_with("pen", effect("ADBE Write-on", params));
    let (baked, _) = bake(&scene, &particle_options(256));
    let dabs = generated(&baked, "ADBE Write-on");
    // Every 0.1 s but the last instant, which would never show.
    assert_eq!(dabs.len(), 10);
    let xs: Vec<f64> = dabs
        .iter()
        .filter_map(|dab| vectors(dab, CommandType::Move).first().map(|m| m.0.x))
        .collect();
    assert!(xs.windows(2).all(|pair| pair[1] > pair[0]), "{xs:?}");
    let (baked, report) = bake(&scene, &particle_options(4));
    assert_eq!(generated(&baked, "ADBE Write-on").len(), 4);
    assert!(report.notes.iter().any(|note| note.contains("joined")));
}

#[test]
fn vegas_runs_ramped_segments_around_the_mask() {
    let params = json!({ "stroke": 1, "segments": 4, "rotation": ramp(json!(0), json!(360)) });
    let scene = project(vec![masked("lights", effect("ADBE Vegas", params))]);
    let (baked, _) = bake(&scene, &particle_options(256));
    let pieces = generated(&baked, "ADBE Vegas");
    assert_eq!(pieces.len(), 32);
    assert!(pieces
        .iter()
        .all(|piece| count(piece, CommandType::Move) > 1));
    // Image contours of a flat solid: nothing to run along, so it rasterises.
    let scene = project_with("flat", effect("ADBE Vegas", json!({})));
    let (_, report) = bake(&scene, &particle_options(256));
    assert!(report
        .unsupported
        .iter()
        .any(|line| line.contains("ADBE Vegas")));
}

#[test]
fn pixel_polly_flies_the_grid_from_start_time_and_coarsens_past_the_cap() {
    let params = json!({ "gridSpacing": 160, "object": 2, "startTime": 0.5 });
    let (baked, _) = bake(
        &project_with("polly", effect("CC Pixel Polly", params)),
        &particle_options(256),
    );
    let pieces = generated(&baked, "CC Pixel Polly");
    // 4 × 3 squares of 160 px replace the layer.
    assert_eq!(pieces.len(), 12);
    assert_eq!(baked.len(), 12);
    for piece in &pieces {
        let moves = vectors(piece, CommandType::Move);
        // Resting until Start Time, then flying.
        assert!(moves.len() > 2, "{moves:?}");
        let (from, to) = moves[0];
        assert!((from - to).length() < 1e-6, "{moves:?}");
    }
    let (baked, _) = bake(
        &project_with(
            "polly",
            effect("CC Pixel Polly", json!({ "gridSpacing": 160 })),
        ),
        &particle_options(256),
    );
    // Polygons: two triangles a cell.
    assert_eq!(generated(&baked, "CC Pixel Polly").len(), 24);

    let (baked, report) = bake(
        &project_with("polly", effect("CC Pixel Polly", json!({}))),
        &particle_options(40),
    );
    assert!(generated(&baked, "CC Pixel Polly").len() <= 40);
    assert!(report
        .notes
        .iter()
        .any(|note| note.contains("grid spacing")));
}

#[test]
fn advanced_lightning_draws_additive_glow_and_core_pairs() {
    let params = json!({
        "expertSettings/complexity": 3,
        "forking": 0,
        "conductivityState": ramp(json!(0), json!(30)),
    });
    let (baked, report) = bake(
        &project_with("bolt", effect("ADBE Lightning 2", params)),
        &particle_options(256),
    );
    let sprites = generated(&baked, "ADBE Lightning 2");
    // 2³ segments, a glow and a core each.
    assert_eq!(sprites.len(), 16, "{:?}", report.unsupported);
    assert!(sprites
        .iter()
        .all(|sprite| count(sprite, CommandType::Parameter) == 1));
    // A changing Conductivity State redraws the bolt.
    assert!(sprites
        .iter()
        .any(|sprite| count(sprite, CommandType::Move) > 1));
    // The layer stays under the bolt by default.
    assert!(baked.len() > sprites.len());

    let (baked, report) = bake(
        &project_with("bolt", effect("ADBE Lightning 2", json!({}))),
        &particle_options(10),
    );
    assert!(generated(&baked, "ADBE Lightning 2").len() <= 10);
    assert!(report.notes.iter().any(|note| note.contains("joined")));
}

#[test]
fn scribble_zigzags_inside_the_mask_and_wiggles() {
    let scene = project(vec![masked("doodle", effect("ADBE Scribble", json!({})))]);
    let (baked, report) = bake(&scene, &particle_options(2000));
    let bars = generated(&baked, "ADBE Scribble");
    assert!(
        bars.len() > 50,
        "{} bars: {:?}",
        bars.len(),
        report.unsupported
    );
    // On Transparent: the bars replace the layer.
    assert_eq!(baked.len(), bars.len());
    // Jumpy wiggles redraw the strokes five times a second.
    assert!(bars.iter().any(|bar| count(bar, CommandType::Move) > 2));
    // Red strokes.
    assert!(bars.iter().all(|bar| count(bar, CommandType::Color) >= 1));

    let (baked, report) = bake(&scene, &particle_options(30));
    assert!(generated(&baked, "ADBE Scribble").len() <= 30);
    assert!(report.notes.iter().any(|note| note.contains("every")));

    let params = json!({ "composite": 2 });
    let scene = project(vec![masked("doodle", effect("ADBE Scribble", params))]);
    let (_, report) = bake(&scene, &particle_options(256));
    assert!(report
        .unsupported
        .iter()
        .any(|line| line.contains("Reveal Original Image")));
}
