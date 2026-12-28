//! Tests for CC Star Burst, Bubbles, Drizzle, Mr. Mercury, Radio Waves and Foam.

use serde_json::json;

use super::tests::{bake, count, effect, generated, particle_options, project, solid};
use super::*;
use crate::storyboarding::{CommandType, CommandValue};

pub(super) fn vectors(sprite: &OsbSprite, kind: CommandType) -> Vec<(Vec2, Vec2)> {
    sprite
        .commands()
        .get(&kind)
        .map_or_else(Vec::new, |commands| {
            commands
                .iter()
                .filter_map(|command| match (command.start_value, command.end_value) {
                    (CommandValue::Vector2(a), CommandValue::Vector2(b)) => Some((a, b)),
                    _ => None,
                })
                .collect()
        })
}

pub(super) fn scalars(sprite: &OsbSprite, kind: CommandType) -> Vec<(f64, f64)> {
    sprite
        .commands()
        .get(&kind)
        .map_or_else(Vec::new, |commands| {
            commands
                .iter()
                .filter_map(|command| match (command.start_value, command.end_value) {
                    (CommandValue::Scalar(a), CommandValue::Scalar(b)) => Some((a, b)),
                    _ => None,
                })
                .collect()
        })
}

#[test]
fn recognises_the_further_generators() {
    let kind = |match_name: &str| {
        generator_kind(&AeEffect {
            match_name: match_name.into(),
            ..AeEffect::default()
        })
    };
    assert_eq!(kind("CC Star Burst"), Some(GeneratorKind::StarBurst));
    assert_eq!(kind("CC Bubbles"), Some(GeneratorKind::Bubbles));
    assert_eq!(kind("CC Drizzle"), Some(GeneratorKind::Drizzle));
    assert_eq!(kind("CC Mr. Mercury"), Some(GeneratorKind::MrMercury));
    assert_eq!(kind("ADBE Radio Waves"), Some(GeneratorKind::RadioWaves));
    assert_eq!(kind("ADBE Foam"), Some(GeneratorKind::Foam));
    assert_eq!(kind("ec.sim.foam"), Some(GeneratorKind::Foam));
    assert_eq!(
        kind("ec.generate.radiowaves"),
        Some(GeneratorKind::RadioWaves)
    );
}

#[test]
fn star_burst_discs_grow_towards_the_viewer_and_coarsen_past_the_cap() {
    let params = json!({ "gridSpacing": 40, "size": 50, "speed": 1 });
    let project = project(vec![solid(1, "stars", effect("CC Star Burst", params))]);
    let (baked, _) = bake(&project, &particle_options(256));
    let sprites = generated(&baked, "CC Star Burst");
    assert_eq!(sprites.len(), 16 * 12);
    // Between wraps a disc only grows; the first command starts no larger than it ends.
    let growing = sprites
        .iter()
        .filter(|sprite| {
            vectors(sprite, CommandType::ScaleVec)
                .first()
                .is_some_and(|(a, b)| b.x >= a.x - 1e-9)
        })
        .count();
    assert!(
        growing * 10 >= sprites.len() * 9,
        "{growing} of {}",
        sprites.len()
    );
    let (capped, report) = bake(&project, &particle_options(50));
    assert!(generated(&capped, "CC Star Burst").len() <= 50);
    assert!(report.notes.iter().any(|note| note.contains("coarsened")));
}

#[test]
fn bubbles_rise_and_replace_the_layer() {
    let params = json!({ "bubbleAmount": 30, "bubbleSpeed": 1.0, "wobbleAmplitude": 5 });
    let project = project(vec![solid(1, "foam", effect("CC Bubbles", params))]);
    let (baked, _) = bake(&project, &particle_options(256));
    let sprites = generated(&baked, "CC Bubbles");
    assert_eq!(sprites.len(), 30);
    for sprite in &sprites {
        for (a, b) in scalars(sprite, CommandType::MoveY) {
            assert!(b <= a + 1e-6, "bubbles rise: {a} -> {b}");
        }
        assert!(count(sprite, CommandType::MoveX) > 0, "bubbles wobble");
    }
    assert!(!baked.iter().any(|layer| layer.name == "foam"));
}

#[test]
fn drizzle_rings_spread_fade_and_reuse_sprites() {
    let params = json!({ "dripRate": 10, "longevity": 0.3, "spreading": 100 });
    let project = project(vec![solid(1, "water", effect("CC Drizzle", params))]);
    let (baked, _) = bake(&project, &particle_options(256));
    let sprites = generated(&baked, "CC Drizzle");
    // Ten drops a second living 0.3 s: about three at once.
    assert!(
        !sprites.is_empty() && sprites.len() <= 5,
        "{}",
        sprites.len()
    );
    for sprite in &sprites {
        for (a, b) in vectors(sprite, CommandType::ScaleVec) {
            assert!(b.x >= a.x - 1e-9);
        }
        assert!(count(sprite, CommandType::Parameter) > 0, "additive rings");
    }
    // The rippled layer stays under its rings.
    assert!(baked.iter().any(|layer| layer.name == "water"));
}

#[test]
fn radio_waves_draw_one_bar_per_edge_and_skip_contour_waves() {
    let params = json!({
        "polygon/sides": 4, "waveMotion/frequency": 2, "waveMotion/lifespan": 1,
        "waveMotion/expansion": 100, "waveStroke/startWidth": 4, "waveStroke/endWidth": 4,
    });
    let project = project(vec![solid(1, "radio", effect("ADBE Radio Waves", params))]);
    let (baked, _) = bake(&project, &particle_options(256));
    let sprites = generated(&baked, "ADBE Radio Waves");
    // Waves born at 0 and 0.5 s overlap: two squares of four edges.
    assert_eq!(sprites.len(), 8);
    for sprite in &sprites {
        // A still square grows linearly: one scale and one move per wave.
        let scales = vectors(sprite, CommandType::ScaleVec);
        assert!(!scales.is_empty() && scales.len() <= 2, "{scales:?}");
        assert!(scales
            .iter()
            .all(|(a, b)| b.x > a.x && (b.y - a.y).abs() < 1e-9));
    }
    let contour = json!({ "waveType": 1 });
    let project =
        super::tests::project(vec![solid(1, "radio", effect("ADBE Radio Waves", contour))]);
    let (baked, report) = bake(&project, &particle_options(256));
    assert!(generated(&baked, "ADBE Radio Waves").is_empty());
    assert!(report
        .unsupported
        .iter()
        .any(|line| line.contains("rasterising instead")));
}

#[test]
fn mr_mercury_blobs_fall_from_the_producer() {
    let params = json!({ "birthRate": 2.0, "longevity": 0.5, "velocity": 0.0, "gravity": 1.0 });
    let project = project(vec![solid(1, "mercury", effect("CC Mr. Mercury", params))]);
    let (baked, _) = bake(&project, &particle_options(64));
    let sprites = generated(&baked, "CC Mr. Mercury");
    assert!(!sprites.is_empty());
    for sprite in &sprites {
        for (a, b) in vectors(sprite, CommandType::Move) {
            assert!(b.y >= a.y - 1e-6, "{a:?} -> {b:?}");
        }
    }
    assert!(!baked.iter().any(|layer| layer.name == "mercury"));
}

#[test]
fn foam_bubbles_drift_pop_and_stay_deterministic() {
    let params = json!({
        "producer/productionRate": 0.5, "bubbles/lifespan": 12, "physics/windSpeed": 1.0,
        "physics/windDirection": 90,
    });
    let project = project(vec![solid(1, "suds", effect("ADBE Foam", params))]);
    let (first, _) = bake(&project, &particle_options(64));
    let sprites = generated(&first, "ADBE Foam");
    assert!(!sprites.is_empty() && sprites.len() <= 64);
    // The wind blows towards 90° (right): bubbles end right of where they start.
    let drifting = sprites
        .iter()
        .filter(|sprite| {
            let moves = vectors(sprite, CommandType::Move);
            moves
                .first()
                .zip(moves.last())
                .is_some_and(|((a, _), (_, b))| b.x > a.x)
        })
        .count();
    assert!(
        drifting * 2 > sprites.len(),
        "{drifting} of {}",
        sprites.len()
    );
    let (second, _) = bake(&project, &particle_options(64));
    assert_eq!(first, second);
    let (_, report) = bake(&project, &particle_options(2));
    assert!(report
        .notes
        .iter()
        .any(|note| note.contains("beyond the 2-sprite cap")));
}
