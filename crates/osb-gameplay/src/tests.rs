use osb_runtime::mapset::{parse_osu, HitObject, HitObjectKind, SampleSet};
use osb_runtime::math::Vec2;
use osb_runtime::storyboarding::{OsbLayer, Storyboard};

use crate::hitobjects::{append_gameplay, build_hitobject_storyboard};
use crate::replay::parse_replay;
use crate::skin::Skin;
use crate::types::options::{GameplayOptions, GameplayStats};
use crate::types::replay::{Replay, ReplayButtons, ReplayFrame};

fn beatmap(objects: Vec<HitObject>) -> osb_runtime::mapset::Beatmap {
    let mut map = osb_runtime::mapset::Beatmap::new();
    map.approach_rate = 5.0;
    map.circle_size = 4.0;
    map.hit_objects = objects;
    map
}

fn circle(start: f64, x: f64, y: f64) -> HitObject {
    let mut object = HitObject::new(start, start, Vec2::new(x, y), HitObjectKind::Circle);
    object.combo_index = 1;
    object.sample_set = SampleSet::Normal;
    object
}

#[test]
fn builds_circles_sliders_and_spinners_as_sprites() {
    let source = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[TimingPoints]\n0,500,4,2,0,80,1,0\n\n[HitObjects]\n128,96,1000,1,0,0:0:0:0:\n256,192,2000,2,0,B|300:240|350:192,1,120\n256,192,4000,8,0,5000,0:0:0:0:\n";
    let map = parse_osu(source).unwrap();
    let options = GameplayOptions::default();
    let scene = build_hitobject_storyboard(&map, Some(""), &options).unwrap();
    assert_eq!(scene.stats.hit_objects, 3);
    assert!(scene.stats.sprites_created > 3);
    assert!(scene.textures.len() > 3);
}

#[test]
fn element_toggles_suppress_approach_circles() {
    let map = beatmap(vec![circle(1000.0, 256.0, 192.0)]);
    let mut options = GameplayOptions::default();
    options.elements.approach_circle = false;
    let scene = build_hitobject_storyboard(&map, Some(""), &options).unwrap();
    let with = build_hitobject_storyboard(&map, Some(""), &GameplayOptions::default()).unwrap();
    assert!(scene.stats.sprites_created < with.stats.sprites_created);
}

#[test]
fn storyboard_dim_adds_a_dark_overlay() {
    let map = beatmap(vec![circle(1000.0, 256.0, 192.0)]);
    let options = GameplayOptions {
        storyboard_dim: 0.5,
        ..Default::default()
    };
    let mut scene = build_hitobject_storyboard(&map, Some(""), &options).unwrap();
    assert!(scene
        .storyboard
        .layer(OsbLayer::Overlay)
        .sprites()
        .iter()
        .any(|sprite| {
            sprite.initial_color.r == 0.0
                && sprite.initial_color.g == 0.0
                && sprite.initial_color.b == 0.0
                && (sprite.initial_color.a - 0.5).abs() < 1e-9
        }));
}

#[test]
fn replay_cursor_follows_frames() {
    let map = beatmap(vec![circle(1000.0, 256.0, 192.0)]);
    let replay = Replay::from_frames(vec![
        ReplayFrame {
            time: 0.0,
            position: Vec2::new(100.0, 100.0),
            buttons: ReplayButtons::NONE,
        },
        ReplayFrame {
            time: 1000.0,
            position: Vec2::new(300.0, 200.0),
            buttons: ReplayButtons::LEFT1,
        },
    ]);
    let options = GameplayOptions::default();
    let mut skin = Skin::builtin();
    let mut storyboard = Storyboard::new();
    let mut textures = osb_runtime::assets::TextureStore::new();
    let before = storyboard.sprite_count();
    append_gameplay(&mut storyboard, &mut textures, &map, &mut skin, &options);
    let after_gameplay = storyboard.sprite_count();
    let added = crate::hitobjects::append_replay_sprites(
        &mut storyboard,
        &mut textures,
        &mut skin,
        &options,
        &replay,
    );
    assert!(before < after_gameplay);
    assert!(added >= 1);
    assert!(replay.clicking_at(1000.0));
    assert!(replay.position_at(500.0).unwrap().x > 150.0);
}

#[test]
fn parses_the_angelic_layer_replay_fixture() {
    let bytes = include_bytes!("../../../fixtures/replays/2301567.osr");
    let replay = parse_replay(bytes).unwrap();
    assert_eq!(replay.mode, 0);
    assert!(replay.version > 0);
    assert!(!replay.frames.is_empty());
    assert!(!replay.player.is_empty());
    let (first, last) = replay.time_range().unwrap();
    assert!(last > first);
    assert!(replay
        .frames
        .windows(2)
        .all(|pair| pair[0].time <= pair[1].time));
    let middle = (first + last) * 0.5;
    assert!(replay.position_at(middle).is_some());
}

#[test]
fn loads_the_bundled_default_skin() {
    let mut skin = Skin::load_or_default(None).unwrap();
    let name = skin.config().name.to_ascii_lowercase();
    assert!(name.contains("crystler"));
    assert!(name.contains("[mapping]"), "{name}");
    assert!(!name.contains("[playing]"), "{name}");
    let mut store = osb_runtime::assets::TextureStore::new();
    assert!(skin.texture("hitcircle", &mut store).is_some());
    assert!(skin.texture("cursor", &mut store).is_some());
    assert!(skin.sample(&["normal-hitnormal".to_string()]).is_some());
    assert!(skin.sample(&["soft-slidertick".to_string()]).is_some());
}

#[test]
fn collects_hitsounds_from_control_points() {
    let source = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[TimingPoints]\n0,500,4,2,0,50,1,0\n\n[HitObjects]\n256,192,1000,1,8,0:0:0:0:\n256,192,2000,2,0,L|356:192,2,280,0:0|0:0|0:0,0:0|0:0|0:0,0:0:0:0:\n";
    let map = parse_osu(source).unwrap();
    let skin = Skin::bundled();
    let options = crate::types::hitsounds::HitsoundOptions::default();
    let mix = crate::hitsounds::collect_hitsounds(&map, &skin, &options).unwrap();
    assert!(!mix.events.is_empty());
    assert!(mix
        .events
        .iter()
        .all(|event| (event.volume - 0.5).abs() < 1e-9));
    let names: Vec<&str> = mix
        .samples
        .iter()
        .map(|sample| sample.name.as_str())
        .collect();
    assert!(
        names
            .iter()
            .any(|name| name.ends_with("soft-hitnormal.wav")),
        "{names:?}"
    );
    assert!(
        names.iter().any(|name| name.ends_with("soft-hitclap.wav")),
        "{names:?}"
    );
    assert!(
        names
            .iter()
            .any(|name| name.ends_with("soft-slidertick.wav")),
        "{names:?}"
    );
    assert!(
        names
            .iter()
            .any(|name| name.ends_with("soft-sliderslide.wav")),
        "{names:?}"
    );
    // The circle's normal + clap samples both fire at its start.
    let circle_samples = mix
        .events
        .iter()
        .filter(|event| (event.time - 1000.0).abs() < 1e-9)
        .count();
    assert_eq!(circle_samples, 2);
    // The slider has head, repeat and tail samples plus slider ticks/slide.
    assert!(mix
        .events
        .iter()
        .any(|event| (event.time - 3000.0).abs() < 1e-9));
    assert!(mix
        .events
        .iter()
        .any(|event| (event.time - 4000.0).abs() < 1e-9));
    assert!(mix.events.iter().any(|event| event.duration.is_some()));
    assert!(mix
        .events
        .iter()
        .any(|event| event.time > 2000.0 && event.time < 4000.0 && event.duration.is_none()));
}

#[test]
fn mapset_hitsounds_override_the_skin_unless_requested() {
    let source = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n";
    let map = parse_osu(source).unwrap();
    let skin = Skin::bundled();
    let directory = osb_core::io::temp_path("osbtk-hitsound-mapset");
    osb_core::io::create_dir_all(&directory).unwrap();
    let sample = skin.sample(&["normal-hitnormal".to_string()]).unwrap();
    osb_core::io::write(directory.join("normal-hitnormal.wav"), &sample.1).unwrap();
    let mapset = directory.to_string_lossy().into_owned();
    let beatmap = crate::types::hitsounds::HitsoundOptions {
        mapset_path: Some(mapset.clone()),
        ..Default::default()
    };
    let mix = crate::hitsounds::collect_hitsounds(&map, &skin, &beatmap).unwrap();
    assert!(mix.samples[0].name.starts_with("mapset:"));
    let skin_only = crate::types::hitsounds::HitsoundOptions {
        mapset_path: Some(mapset),
        use_skin_hitsounds: true,
        ..Default::default()
    };
    let mix = crate::hitsounds::collect_hitsounds(&map, &skin, &skin_only).unwrap();
    assert!(mix.samples[0].name.starts_with("skin:"));
    let _ = osb_core::io::remove_dir_all(&directory);
}

#[test]
fn builtin_stats_default() {
    let stats = GameplayStats::default();
    assert_eq!(stats.sprites_created, 0);
}

#[test]
fn parses_mods_and_enforces_osu_incompatibilities() {
    let mods = crate::types::mods::ActiveMods::parse(&[
        "hd".to_string(),
        "Double Time".to_string(),
        "HR".to_string(),
    ])
    .unwrap();
    assert!(mods.hidden());
    assert!(mods.hard_rock());
    assert_eq!(mods.rate(), 1.5);
    for (a, b) in [
        ("RX", "AP"),
        ("DT", "HT"),
        ("HR", "MR"),
        ("HR", "EZ"),
        ("HD", "AD"),
        ("CN", "AT"),
        ("AL", "SG"),
        ("NF", "SD"),
    ] {
        let error =
            crate::types::mods::ActiveMods::parse(&[a.to_string(), b.to_string()]).unwrap_err();
        assert!(error.contains("incompatible"), "{a}+{b}: {error}");
    }
    assert!(crate::types::mods::ActiveMods::parse(&["NM".to_string()])
        .unwrap()
        .is_empty());
    assert!(crate::types::mods::ActiveMods::parse(&["NM".to_string(), "HD".to_string()]).is_err());
    assert!(crate::types::mods::ActiveMods::parse(&["nope".to_string()]).is_err());
    assert_eq!(
        crate::types::mods::Mod::parse("Cinema"),
        Some(crate::types::mods::Mod::Cinema)
    );
}

#[test]
fn every_mod_parses_and_compatibility_is_symmetric() {
    use crate::types::mods::{ActiveMods, Mod};
    for &mod_ in Mod::ALL {
        assert_eq!(
            Mod::parse(mod_.acronym()),
            Some(mod_),
            "acronym {}",
            mod_.acronym()
        );
        assert_eq!(Mod::parse(mod_.name()), Some(mod_), "name {}", mod_.name());
        assert!(!Mod::compatible(mod_, mod_));
        for &other in Mod::ALL {
            assert_eq!(
                Mod::compatible(mod_, other),
                Mod::compatible(other, mod_),
                "{} vs {}",
                mod_.acronym(),
                other.acronym()
            );
        }
    }
    // Traceable requires approach circles, so it is compatible with Approach Different.
    assert!(ActiveMods::parse(&["TC".to_string(), "AD".to_string()]).is_ok());
    // Mirror, Hidden, Automatic and Rate mods may be combined where osu! allows it.
    assert!(ActiveMods::parse(&[
        "HD".to_string(),
        "HR".to_string(),
        "DT".to_string(),
        "FL".to_string(),
        "NF".to_string(),
        "SO".to_string(),
    ])
    .is_ok());
}

#[test]
fn generates_autoplay_and_autopilot_replays() {
    let source = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nApproachRate: 8\nCircleSize: 4\nOverallDifficulty: 7\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n128,96,1000,1,0,0:0:0:0:\n256,192,2000,2,0,L|356:192,1,200,0:0:0:0:\n256,192,4000,12,0,5000,0:0:0:0:\n";
    let map = parse_osu(source).unwrap();
    let mods = crate::types::mods::ActiveMods::empty();
    let replay = crate::replay::generate_auto_replay(&map, &mods, false);
    assert!(!replay.frames.is_empty());
    assert!(replay
        .frames
        .windows(2)
        .all(|pair| pair[0].time <= pair[1].time));
    assert!(replay.frames.iter().any(|frame| frame.buttons.any_click()));
    assert!(replay.position_at(1000.0).is_some_and(
        |position| (position.x - 128.0).abs() < 2.0 && (position.y - 96.0).abs() < 2.0
    ));
    // Spinner frames orbit the spinner centre.
    let spinner = replay
        .frames
        .iter()
        .filter(|frame| frame.time > 4000.0 && frame.time < 5000.0)
        .count();
    assert!(spinner > 10, "spinner frames: {spinner}");
    let delayed = crate::replay::generate_auto_replay(&map, &mods, true);
    assert!(!delayed.frames.is_empty());
    assert_ne!(replay.frames.len(), delayed.frames.len());
}

#[test]
fn hard_rock_flips_positions_and_modified_rates_scale_times() {
    let source = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n128,96,1000,1,0,0:0:0:0:\n";
    let mut map = parse_osu(source).unwrap();
    let dt = crate::types::mods::ActiveMods::parse(&["HR".to_string(), "DT".to_string()]).unwrap();
    crate::mods::apply_mods_to_beatmap(&mut map, &dt);
    assert!((map.hit_objects[0].position.y - (384.0 - 96.0)).abs() < 1e-9);
    assert!((map.overall_difficulty - 5.0 * 1.4).abs() < 1e-9);
    crate::mods::scale_beatmap_times(&mut map, 1.0 / 1.5);
    assert!((map.hit_objects[0].start_time - 1000.0 / 1.5).abs() < 1e-9);
    assert!((map.timing_points[0].beat_duration - 500.0 / 1.5).abs() < 1e-9);
}
