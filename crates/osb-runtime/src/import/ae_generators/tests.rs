use serde_json::json;

use super::super::ae_bake::bake_ae_layers_with;
use super::super::after_effects::{AeStoryboardOptions, BakedLayer, BakedObject};
use super::*;
use crate::after_effects::{AeEffect, AeItem, AeItemKind, AeLayerType, AeProject, AeSolid};
use crate::storyboarding::{CommandType, CommandValue};

pub(super) fn solid(id: u32, name: &str, effect: AeEffect) -> AeLayer {
    AeLayer {
        id,
        index: id,
        name: name.to_string(),
        layer_type: AeLayerType::Solid,
        visible: true,
        start_time: 0.0,
        end_time: 1000.0,
        solid: Some(AeSolid {
            bitmap_width: 640,
            bitmap_height: 480,
            color: "#000000".into(),
            hide: false,
        }),
        effects_enabled: true,
        effects: vec![effect],
        ..AeLayer::default()
    }
}

pub(super) fn effect(match_name: &str, params: serde_json::Value) -> AeEffect {
    AeEffect {
        effect_index: 1,
        match_name: match_name.to_string(),
        params: Some(params),
        enabled: true,
        ..AeEffect::default()
    }
}

pub(super) fn project(layers: Vec<AeLayer>) -> AeProject {
    AeProject {
        items: vec![AeItem {
            id: 1,
            name: "Main".into(),
            kind: AeItemKind::Composition,
            width: 640,
            height: 480,
            frame_rate: 30.0,
            duration: 1000.0,
            layers,
            ..AeItem::default()
        }],
        ..AeProject::default()
    }
}

pub(super) fn bake(
    project: &AeProject,
    options: &AeStoryboardOptions,
) -> (Vec<BakedLayer>, super::super::AeBakeReport) {
    bake_ae_layers_with(project, options, None).unwrap()
}

pub(super) fn generated<'a>(baked: &'a [BakedLayer], match_name: &str) -> Vec<&'a OsbSprite> {
    baked
        .iter()
        .filter(|layer| layer.name.contains(match_name))
        .filter_map(|layer| match &layer.object {
            BakedObject::Sprite(sprite) => Some(sprite.as_ref()),
            BakedObject::Sample(_) => None,
        })
        .collect()
}

pub(super) fn count(sprite: &OsbSprite, kind: CommandType) -> usize {
    sprite.commands().get(&kind).map_or(0, Vec::len)
}

/// A 16-bit mono 44.1 kHz WAV of a `hz` sine at half scale.
fn sine_wav(directory: &osb_core::io::TempDir, hz: f64, seconds: f64) -> String {
    let rate = 44_100u32;
    let samples: Vec<i16> = (0..(seconds * f64::from(rate)) as usize)
        .map(|index| {
            ((index as f64 / f64::from(rate) * hz * std::f64::consts::TAU).sin() * 16_384.0) as i16
        })
        .collect();
    let data_len = (samples.len() * 2) as u32;
    let mut bytes = Vec::new();
    bytes.extend_from_slice(b"RIFF");
    bytes.extend_from_slice(&(36 + data_len).to_le_bytes());
    bytes.extend_from_slice(b"WAVEfmt ");
    bytes.extend_from_slice(&16u32.to_le_bytes());
    bytes.extend_from_slice(&1u16.to_le_bytes());
    bytes.extend_from_slice(&1u16.to_le_bytes());
    bytes.extend_from_slice(&rate.to_le_bytes());
    bytes.extend_from_slice(&(rate * 2).to_le_bytes());
    bytes.extend_from_slice(&2u16.to_le_bytes());
    bytes.extend_from_slice(&16u16.to_le_bytes());
    bytes.extend_from_slice(b"data");
    bytes.extend_from_slice(&data_len.to_le_bytes());
    for sample in samples {
        bytes.extend_from_slice(&sample.to_le_bytes());
    }
    let path = directory.join(format!("sine-{hz}.wav"));
    std::fs::write(&path, bytes).unwrap();
    path.to_string_lossy().into_owned()
}

fn audio_layer(path: String) -> AeLayer {
    AeLayer {
        id: 9,
        index: 9,
        name: "song".into(),
        layer_type: AeLayerType::Audio,
        visible: true,
        start_time: 0.0,
        end_time: 1000.0,
        path: Some(path),
        ..AeLayer::default()
    }
}

fn max_height(sprite: &OsbSprite) -> f64 {
    sprite.commands()[&CommandType::ScaleVec]
        .iter()
        .flat_map(|command| [command.start_value, command.end_value])
        .map(|value| match value {
            CommandValue::Vector2(scale) => scale.y,
            _ => 0.0,
        })
        .fold(0.0, f64::max)
}

#[test]
fn recognises_generators_by_match_name_type_and_factory_id() {
    let kind = |match_name: &str, effect_type: &str| {
        generator_kind(&AeEffect {
            match_name: match_name.into(),
            effect_type: effect_type.into(),
            ..AeEffect::default()
        })
    };
    assert_eq!(
        kind("ADBE AudSpect", ""),
        Some(GeneratorKind::AudioSpectrum)
    );
    assert_eq!(
        kind("ec.generate.audiowaveform", ""),
        Some(GeneratorKind::AudioWaveform)
    );
    assert_eq!(
        kind("CC Particle World", ""),
        Some(GeneratorKind::ParticleWorld)
    );
    assert_eq!(
        kind("", "particleSystems"),
        Some(GeneratorKind::ParticleSystems)
    );
    assert_eq!(kind("CC Rainfall", ""), Some(GeneratorKind::Rainfall));
    assert_eq!(kind("ec.sim.ccsnowfall", ""), Some(GeneratorKind::Snowfall));
    assert_eq!(kind("ADBE Fill", "fill"), None);
}

#[test]
fn simplify_keeps_corners_and_drops_collinear_samples() {
    let points: Vec<(f64, f64)> = (0..=10)
        .map(|i| (f64::from(i), if i <= 5 { f64::from(i) } else { 5.0 }))
        .collect();
    let kept = simplify(&points, 0.01);
    assert_eq!(kept.len(), 3);
    assert!((kept[1].0 - 5.0).abs() < 1e-9 && (kept[1].1 - 5.0).abs() < 0.02);
    let keys = track::key_indices(
        &points.iter().map(|p| p.0).collect::<Vec<_>>(),
        &points.iter().map(|p| p.1).collect::<Vec<_>>(),
        0.01,
    );
    assert_eq!(keys, vec![0, 5, 10]);
}

#[test]
fn audio_spectrum_bakes_one_scaled_bar_per_band_peaking_at_the_tone() {
    let directory = osb_core::io::temp_dir_guard("osbtk-ae-gen-spectrum").unwrap();
    let wav = sine_wav(&directory, 440.0, 1.0);
    let spectrum = effect(
        "ADBE AudSpect",
        json!({ "audioLayer": 9, "startFrequency": 100, "endFrequency": 1000, "frequencyBands": 10, "maximumHeight": 100 }),
    );
    let project = project(vec![solid(1, "bars", spectrum), audio_layer(wav)]);
    let (baked, report) = bake(&project, &AeStoryboardOptions::default());
    let bars = generated(&baked, "ADBE AudSpect");
    assert_eq!(bars.len(), 10, "{report:?}");
    assert!(bars.iter().all(|bar| count(bar, CommandType::ScaleVec) > 0));
    // Band centres run 100..1000 Hz inclusive: 400 Hz (index 3) and 500 Hz (index 4)
    // straddle the tone; the edges stay low.
    let heights: Vec<f64> = bars.iter().map(|bar| max_height(bar)).collect();
    let peak = heights.iter().copied().fold(0.0, f64::max);
    assert!(heights[3].max(heights[4]) >= peak * 0.99, "{heights:?}");
    assert!(
        heights[0] < peak * 0.5 && heights[9] < peak * 0.5,
        "{heights:?}"
    );
    // The solid is replaced (Composite On Original is off).
    assert!(baked.iter().all(|layer| layer.name != "bars"));
    assert!(report
        .notes
        .iter()
        .any(|note| note.contains("computed into 10 sprite(s)")));
}

#[test]
fn audio_waveform_moves_and_scales_one_bar_per_sample() {
    let directory = osb_core::io::temp_dir_guard("osbtk-ae-gen-waveform").unwrap();
    let wav = sine_wav(&directory, 50.0, 1.0);
    let waveform = effect(
        "ADBE AudWave",
        json!({ "displayedSamples": 16, "maximumHeight": 80, "audioDuration": 40 }),
    );
    let project = project(vec![solid(1, "wave", waveform), audio_layer(wav)]);
    let (baked, _) = bake(&project, &AeStoryboardOptions::default());
    let bars = generated(&baked, "ADBE AudWave");
    assert_eq!(bars.len(), 16);
    assert!(bars.iter().all(|bar| count(bar, CommandType::ScaleVec) > 0));
    assert!(bars.iter().any(|bar| count(bar, CommandType::Move) > 1));
}

#[test]
fn audio_effects_without_audio_fall_back_to_rasterising() {
    let spectrum = effect("ADBE AudSpect", json!({ "frequencyBands": 4 }));
    let (baked, report) = bake(
        &project(vec![solid(1, "bars", spectrum)]),
        &AeStoryboardOptions::default(),
    );
    assert!(generated(&baked, "ADBE AudSpect").is_empty());
    assert!(
        report
            .unsupported
            .iter()
            .any(|line| line.contains("not computed")),
        "{report:?}"
    );
}

pub(super) fn particle_options(cap: u32) -> AeStoryboardOptions {
    AeStoryboardOptions {
        max_generated_sprites: Some(cap),
        ..AeStoryboardOptions::default()
    }
}

#[test]
fn particle_systems_reuse_capped_sprites_deterministically() {
    let params = json!({
        "birthRate": 1.0, "longevity": 0.25, "producer/position": [320, 240],
        "physics/velocity": 2.0, "physics/gravity": 1.0, "particle/particleType": 2,
        "particle/birthColor": "#ffff00", "particle/deathColor": "#990000",
    });
    let project = project(vec![solid(
        1,
        "sparks",
        effect("CC Particle Systems II", params),
    )]);
    let (first, report) = bake(&project, &particle_options(20));
    let sprites = generated(&first, "CC Particle Systems II");
    // 60 particles per second living ~0.25 s: about 15 alive at once, under the cap.
    assert!(!sprites.is_empty() && sprites.len() <= 20, "{report:?}");
    let reused = sprites
        .iter()
        .filter(|sprite| count(sprite, CommandType::Fade) > 4)
        .count();
    assert!(reused > 0, "sprites are reused across lifetimes");
    assert!(sprites.iter().all(
        |sprite| count(sprite, CommandType::Move) > 0 && count(sprite, CommandType::Color) > 0
    ));
    let (second, _) = bake(&project, &particle_options(20));
    assert_eq!(first, second, "seeded simulation is deterministic");
    let (capped, report) = bake(&project, &particle_options(3));
    assert!(generated(&capped, "CC Particle Systems II").len() <= 3);
    assert!(report
        .notes
        .iter()
        .any(|note| note.contains("beyond the 3-sprite cap")));
}

#[test]
fn particle_world_falls_from_the_producer_under_gravity() {
    // A round particle type: Line particles trail their head, so their centre lags.
    let params = json!({
        "birthRate": 0.2, "longevity": 0.5, "physics/gravity": 1.0, "physics/velocity": 0.0, "particle/particleType": 2,
    });
    let project = project(vec![solid(1, "dust", effect("CC Particle World", params))]);
    let (baked, _) = bake(&project, &particle_options(64));
    let sprites = generated(&baked, "CC Particle World");
    assert!(!sprites.is_empty());
    // With no launch speed, every particle only moves down (y grows).
    for sprite in sprites {
        for command in &sprite.commands()[&CommandType::Move] {
            if let (CommandValue::Vector2(a), CommandValue::Vector2(b)) =
                (command.start_value, command.end_value)
            {
                assert!(b.y >= a.y - 1e-6, "{a:?} -> {b:?}");
            }
        }
    }
}

#[test]
fn rainfall_and_snowfall_draw_capped_items_over_the_layer() {
    for (match_name, params) in [
        ("CC Rainfall", json!({ "drops": 12, "speed": 4000 })),
        (
            "CC Snowfall",
            json!({ "flakes": 12, "wiggle/wiggleAmount": 6 }),
        ),
    ] {
        let layer = solid(1, "sky", effect(match_name, params));
        let (baked, _) = bake(&project(vec![layer.clone()]), &particle_options(8));
        let items = generated(&baked, match_name);
        assert_eq!(items.len(), 8, "{match_name}");
        let moves = |sprite: &&OsbSprite| {
            count(sprite, CommandType::Move)
                + count(sprite, CommandType::MoveX)
                + count(sprite, CommandType::MoveY)
        };
        assert!(items.iter().all(|sprite| moves(sprite) > 0), "{match_name}");
        // Composite With Original is on by default: the layer itself still bakes.
        assert!(
            baked.iter().any(|baked| baked.name == "sky"),
            "{match_name}"
        );
    }
}

#[test]
fn rasterized_mode_keeps_the_effect_on_the_layer() {
    let options = AeStoryboardOptions {
        generator_effects: AeGeneratorEffectMode::Rasterized,
        ..AeStoryboardOptions::default()
    };
    let layer = solid(1, "sky", effect("CC Rainfall", json!({ "drops": 4 })));
    let (baked, _) = bake(&project(vec![layer]), &options);
    assert!(generated(&baked, "CC Rainfall").is_empty());
    assert!(baked.iter().any(|baked| baked.name == "sky"));
}

#[test]
fn reads_typed_aep_parameters_through_their_definitions() {
    let effect = AeEffect {
        effect_index: 1,
        match_name: "CC Particle World".into(),
        params: Some(json!({ "CC Particle World-0002": 3.5, "CC Particle World-0040": 2 })),
        param_definitions: Some(json!([
            { "matchName": "CC Particle World-0002", "name": "Longevity (sec)", "kind": "floatSlider" },
            { "matchName": "CC Particle World-0040", "name": "Opacity Map", "kind": "popup" },
        ])),
        enabled: true,
        ..AeEffect::default()
    };
    let params = params::Params::new(&effect);
    assert_eq!(params.number(&["longevity"], None, 0.0, 1.0), 3.5);
    // Popups are 1-based in After Effects: "2" is the second option (index 1).
    assert_eq!(
        params.choice(&["particle/opacityMap", "opacityMap"], None, 0),
        1
    );
}
