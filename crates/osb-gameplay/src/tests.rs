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
fn gameplay_textures_are_sampled_smoothly() {
    let source = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[TimingPoints]\n0,500,4,2,0,80,1,0\n\n[HitObjects]\n128,96,1000,1,0,0:0:0:0:\n256,192,2000,2,0,B|300:240|350:192,1,120\n256,192,4000,8,0,5000,0:0:0:0:\n";
    let map = parse_osu(source).unwrap();
    let options = GameplayOptions {
        storyboard_dim: 0.5,
        ..Default::default()
    };
    let scene = build_hitobject_storyboard(&map, Some(""), &options).unwrap();
    assert!(scene.textures.len() > 3);
    for (path, _) in scene.textures.entries() {
        assert!(scene.textures.is_smooth(path), "{path} should be smooth");
    }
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
    let dim = scene
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .iter()
        .find(|sprite| {
            sprite.initial_color.r == 0.0
                && sprite.initial_color.g == 0.0
                && sprite.initial_color.b == 0.0
                && (sprite.initial_color.a - 0.5).abs() < 1e-9
        })
        .expect("dim overlay");
    // The dim covers the centered 16:9 widescreen bounds (-107..747, 0..480)
    // rather than only the 640x480 compact canvas.
    assert_eq!(dim.initial_position, Vec2::new(-107.0, 0.0));
    assert_eq!(dim.initial_scale, Vec2::new(854.0, 480.0));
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
fn audio_offset_moves_the_replay_cursor_with_the_hit_objects() {
    let replay = Replay::from_frames(vec![
        ReplayFrame {
            time: 1000.0,
            position: Vec2::new(100.0, 100.0),
            buttons: ReplayButtons::NONE,
        },
        ReplayFrame {
            time: 2000.0,
            position: Vec2::new(300.0, 200.0),
            buttons: ReplayButtons::LEFT1,
        },
    ]);
    let earliest_command = |audio_offset: f64| {
        let options = GameplayOptions {
            audio_offset,
            ..Default::default()
        };
        let mut storyboard = Storyboard::new();
        let mut textures = osb_runtime::assets::TextureStore::new();
        let added = crate::hitobjects::append_replay_sprites(
            &mut storyboard,
            &mut textures,
            &mut Skin::builtin(),
            &options,
            &replay,
        );
        assert!(added >= 1);
        storyboard
            .layer(options.layer)
            .sprites()
            .iter()
            .filter_map(|sprite| sprite.command_time_span())
            .map(|(start, _)| start)
            .fold(f64::INFINITY, f64::min)
    };
    // osu!'s offset: a positive value shows the cursor earlier, like the objects.
    assert!((earliest_command(0.0) - earliest_command(50.0) - 50.0).abs() < 1e-6);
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
    let source = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[TimingPoints]\n0,500,4,1,1,80,1,0\n\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n";
    let map = parse_osu(source).unwrap();
    let skin = Skin::bundled();
    let directory = osb_core::io::temp_dir_guard("osbtk-hitsound-mapset").unwrap();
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

#[test]
fn skin_config_ignores_colour_alpha_and_rejects_malformed_colours() {
    let directory = osb_core::io::temp_dir_guard("osbtk-skin-config").unwrap();
    std::fs::write(
        directory.join("skin.ini"),
        "[General]\nName: Test\nVersion: latest\nHitCircleOverlayAboveNumer: 0\nLayeredHitSounds: 0\n\n[Colours]\nCombo1: 200, 100, 50, 0\nCombo2: 300, 0, 0\nCombo3: 10, 20, 30\nSliderBorder: 1, 2, 3, 0\n\n[Fonts]\nHitCirclePrefix: custom\nHitCircleOverlap: 4\n",
    )
    .unwrap();
    let skin = Skin::load(directory.to_string_lossy().as_ref()).unwrap();
    let config = skin.config();
    assert_eq!(config.name, "Test");
    assert_eq!(config.version, 2.7);
    assert_eq!(config.combo_colors.len(), 2);
    assert!((config.combo_colors[0].r - 200.0 / 255.0).abs() < 1e-9);
    assert_eq!(config.combo_colors[0].a, 1.0);
    assert!((config.combo_colors[1].r - 10.0 / 255.0).abs() < 1e-9);
    assert_eq!(config.get_color("SliderBorder").unwrap().a, 1.0);
    assert!(!config.hitcircle_overlay_above_number());
    assert!(!config.layered_hit_sounds());
    assert_eq!(config.hitcircle_prefix(), "custom");
    assert_eq!(config.hitcircle_overlap(), 4.0);
}

#[test]
fn single_frame_skin_animations_use_the_frame_zero_texture() {
    let directory = osb_core::io::temp_dir_guard("osbtk-skin-anim").unwrap();
    osb_core::io::write(directory.join("followpoint-0.png"), &{
        let mut bytes = Vec::new();
        let image = image::RgbaImage::from_pixel(4, 4, image::Rgba([255, 0, 0, 255]));
        image
            .write_to(
                &mut std::io::Cursor::new(&mut bytes),
                image::ImageFormat::Png,
            )
            .unwrap();
        bytes
    })
    .unwrap();
    let mut skin = Skin::load(directory.to_string_lossy().as_ref()).unwrap();
    let mut store = osb_runtime::assets::TextureStore::new();
    let animation = skin
        .animation("followpoint", "-", true, false, None, &mut store)
        .expect("frame zero animation");
    assert_eq!(animation.frame_count, 1);
    assert!(!animation.is_animation());
    assert!(store.get(&animation.path).is_some());
}

fn write_test_png(path: &std::path::Path, width: u32, height: u32) {
    let image = image::RgbaImage::from_pixel(width, height, image::Rgba([255, 255, 255, 255]));
    image.save(path).unwrap();
}

fn combo_number_skin(name: &str, overlay_above_number: bool) -> osb_core::io::TempDir {
    let directory = osb_core::io::temp_dir_guard(name).unwrap();
    write_test_png(&directory.join("hitcircle.png"), 128, 128);
    write_test_png(&directory.join("hitcircleoverlay.png"), 128, 128);
    write_test_png(&directory.join("approachcircle.png"), 126, 126);
    write_test_png(&directory.join("default-0.png"), 35, 51);
    write_test_png(&directory.join("default-1.png"), 35, 51);
    std::fs::write(
        directory.join("skin.ini"),
        format!(
            "[General]\nHitCircleOverlayAboveNumber: {}\n[Fonts]\nHitCirclePrefix: default\nHitCircleOverlap: -2\n",
            if overlay_above_number { 1 } else { 0 }
        ),
    )
    .unwrap();
    directory
}

#[test]
fn combo_numbers_use_legacy_font_scale_and_respect_overlay_order() {
    let mut map = beatmap(vec![{
        let mut object = circle(1000.0, 256.0, 192.0);
        object.combo_index = 10;
        object
    }]);
    map.circle_size = 5.0;
    for overlay_above in [true, false] {
        let directory = combo_number_skin(
            if overlay_above {
                "osbtk-number-overlay-above"
            } else {
                "osbtk-number-overlay-below"
            },
            overlay_above,
        );
        let options = GameplayOptions::default();
        let mut scene =
            build_hitobject_storyboard(&map, Some(directory.to_string_lossy().as_ref()), &options)
                .unwrap();
        let sprites = scene.storyboard.layer(OsbLayer::Foreground).sprites();
        let index_of = |name: &str| {
            sprites
                .iter()
                .position(|sprite| sprite.texture_path.ends_with(name))
                .unwrap_or_else(|| panic!("{name} missing"))
        };
        let circle_index = index_of("hitcircle.png");
        let overlay_index = index_of("hitcircleoverlay.png");
        let one_index = index_of("default-1.png");
        let zero_index = index_of("default-0.png");
        let approach_index = index_of("approachcircle.png");
        assert!(circle_index < one_index && one_index < zero_index);
        assert!(zero_index < approach_index);
        if overlay_above {
            assert!(zero_index < overlay_index && overlay_index < approach_index);
        } else {
            assert!(circle_index < overlay_index && overlay_index < one_index);
        }
        // CS5 -> object scale 0.5; legacy number text has a blanket 0.8 scale.
        let digit = &sprites[one_index];
        assert!(
            (digit.initial_scale.x - 0.4).abs() < 1e-9,
            "{:?}",
            digit.initial_scale
        );
        assert!(
            (digit.initial_scale.y - 0.4).abs() < 1e-9,
            "{:?}",
            digit.initial_scale
        );
    }
}

#[test]
fn gameplay_uses_skin_combo_colours_when_the_beatmap_has_none() {
    let directory = osb_core::io::temp_dir_guard("osbtk-skin-colours").unwrap();
    std::fs::write(
        directory.join("skin.ini"),
        "[Colours]\nCombo1: 255, 0, 0\nCombo2: 0, 255, 0\n",
    )
    .unwrap();
    let mut map = beatmap(vec![
        {
            let mut object = circle(1000.0, 100.0, 100.0);
            object.combo_color_index = 0;
            object
        },
        {
            let mut object = circle(2000.0, 200.0, 100.0);
            object.combo_index = 1;
            object.combo_color_index = 1;
            object
        },
    ]);
    let options = GameplayOptions {
        elements: crate::types::options::ElementToggles {
            approach_circle: false,
            combo_numbers: false,
            hitcircle_overlay: false,
            ..Default::default()
        },
        ..Default::default()
    };
    let mut scene =
        build_hitobject_storyboard(&map, Some(directory.to_string_lossy().as_ref()), &options)
            .unwrap();
    let colors: Vec<_> = scene
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .iter()
        .filter(|sprite| sprite.texture_path.contains("hitcircle"))
        .map(|sprite| {
            (
                sprite.lifetime_span().map_or(0.0, |span| span.0),
                sprite.initial_color,
            )
        })
        .collect();
    // Draw order puts earlier objects on top; compare in object (time) order.
    let mut colors = colors;
    colors.sort_by(|a, b| a.0.total_cmp(&b.0));
    let colors: Vec<_> = colors.into_iter().map(|(_, color)| color).collect();
    assert_eq!(colors.len(), 2);
    assert!((colors[0].r - 1.0).abs() < 1e-9 && colors[0].g.abs() < 1e-9);
    assert!(colors[1].g > 0.99 && colors[1].r < 0.01);
    // Beatmap combo colours take precedence over the skin.
    map.combo_colors = vec![osb_runtime::math::Color4::from_rgb(0.0, 0.0, 1.0)];
    map.hit_objects[0].color = osb_runtime::math::Color4::from_rgb(0.0, 0.0, 1.0);
    map.hit_objects[1].color = osb_runtime::math::Color4::from_rgb(0.0, 0.0, 1.0);
    let mut scene =
        build_hitobject_storyboard(&map, Some(directory.to_string_lossy().as_ref()), &options)
            .unwrap();
    let colors: Vec<_> = scene
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .iter()
        .filter(|sprite| sprite.texture_path.contains("hitcircle"))
        .map(|sprite| sprite.initial_color)
        .collect();
    assert!(colors.iter().all(|color| color.b > 0.99 && color.r < 0.01));
}

fn write_skin_sample(directory: &std::path::Path, name: &str, contents: &[u8]) {
    osb_core::io::write(directory.join(name), contents).unwrap();
}

#[test]
fn hitsound_samples_follow_osu_mapset_bank_and_layered_rules() {
    let skin_dir = osb_core::io::temp_dir_guard("osbtk-hitsound-skin").unwrap();
    std::fs::write(
        skin_dir.join("skin.ini"),
        "[General]\nLayeredHitSounds: 1\n",
    )
    .unwrap();
    write_skin_sample(&skin_dir, "normal-hitnormal.wav", b"skin-normal");
    write_skin_sample(&skin_dir, "normal-hitnormal2.wav", b"skin-normal2");
    write_skin_sample(&skin_dir, "normal-hitwhistle.wav", b"skin-whistle");
    write_skin_sample(&skin_dir, "normal-hitwhistle2.wav", b"skin-whistle2");
    let skin = Skin::load(skin_dir.to_string_lossy().as_ref()).unwrap();

    let mapset = osb_core::io::temp_dir_guard("osbtk-hitsound-mapset").unwrap();
    write_skin_sample(&mapset, "normal-hitnormal.wav", b"map-normal");
    write_skin_sample(&mapset, "normal-hitnormal2.wav", b"map-normal2");

    let make_map = |sample: &str, additions: &str| {
        parse_osu(&format!(
            "osu file format v14\n\n[TimingPoints]\n0,500,4,1,0,100,1,0\n\n[HitObjects]\n100,100,1000,1,{additions},{sample}\n"
        ))
        .unwrap()
    };
    let options = crate::types::hitsounds::HitsoundOptions {
        mapset_path: Some(mapset.to_string_lossy().into_owned()),
        ..Default::default()
    };
    let sample_name = |mix: &crate::types::hitsounds::HitsoundMix| mix.samples[0].name.clone();

    // Custom sample set 0 never consults the mapset; the user/default skin is used.
    let mix =
        crate::hitsounds::collect_hitsounds(&make_map("0:0:0:0:", "0"), &skin, &options).unwrap();
    assert_eq!(sample_name(&mix), "skin:normal-hitnormal.wav");
    // Custom sample set 1 enables mapset lookup without a suffix.
    let mix =
        crate::hitsounds::collect_hitsounds(&make_map("0:0:1:0:", "0"), &skin, &options).unwrap();
    assert_eq!(sample_name(&mix), "mapset:normal-hitnormal.wav");
    // Custom sample set 2 prefers the suffixed mapset file.
    let mix =
        crate::hitsounds::collect_hitsounds(&make_map("0:0:2:0:", "0"), &skin, &options).unwrap();
    assert_eq!(sample_name(&mix), "mapset:normal-hitnormal2.wav");

    // Remove the mapset samples: suffix lookup falls back to the user skin
    // without ever trying the suffixed file there.
    osb_core::io::remove_file(mapset.join("normal-hitnormal2.wav")).unwrap();
    osb_core::io::remove_file(mapset.join("normal-hitnormal.wav")).unwrap();
    let mix =
        crate::hitsounds::collect_hitsounds(&make_map("0:0:2:0:", "0"), &skin, &options).unwrap();
    assert_eq!(sample_name(&mix), "skin:normal-hitnormal.wav");

    // Layered normal samples can be disabled while additions remain audible.
    let layered_skin_dir = osb_core::io::temp_dir_guard("osbtk-hitsound-layered").unwrap();
    std::fs::write(
        layered_skin_dir.join("skin.ini"),
        "[General]\nLayeredHitSounds: 0\n",
    )
    .unwrap();
    write_skin_sample(&layered_skin_dir, "normal-hitnormal.wav", b"normal");
    write_skin_sample(&layered_skin_dir, "normal-hitwhistle.wav", b"whistle");
    let layered_skin = Skin::load(layered_skin_dir.to_string_lossy().as_ref()).unwrap();
    // Hit sound bits 2 (whistle) without bit 1 (normal) make normal layered.
    let mix =
        crate::hitsounds::collect_hitsounds(&make_map("0:0:0:0:", "2"), &layered_skin, &options)
            .unwrap();
    assert!(
        mix.samples
            .iter()
            .all(|sample| sample.name.ends_with("hitwhistle.wav")),
        "{:?}",
        mix.samples.iter().map(|s| &s.name).collect::<Vec<_>>()
    );
    // Explicit normal bit makes the normal sample non-layered.
    let mix =
        crate::hitsounds::collect_hitsounds(&make_map("0:0:0:0:", "3"), &layered_skin, &options)
            .unwrap();
    assert!(mix
        .samples
        .iter()
        .any(|sample| sample.name.ends_with("hitnormal.wav")));
    assert!(mix
        .samples
        .iter()
        .any(|sample| sample.name.ends_with("hitwhistle.wav")));

    // A custom sample filename can resolve from the skin as well as the mapset.
    let file_skin_dir = osb_core::io::temp_dir_guard("osbtk-hitsound-file-skin").unwrap();
    write_skin_sample(&file_skin_dir, "custom.wav", b"custom");
    let file_skin = Skin::load(file_skin_dir.to_string_lossy().as_ref()).unwrap();
    let mix = crate::hitsounds::collect_hitsounds(
        &make_map("0:0:1:100:custom.wav", "0"),
        &file_skin,
        &crate::types::hitsounds::HitsoundOptions::default(),
    )
    .unwrap();
    assert_eq!(sample_name(&mix), "skin:custom.wav");

    // Skin files may live under a `Gameplay/` folder (as used by lazer skins).
    let nested_skin_dir = osb_core::io::temp_dir_guard("osbtk-hitsound-nested-skin").unwrap();
    std::fs::create_dir_all(nested_skin_dir.join("Gameplay")).unwrap();
    write_skin_sample(
        &nested_skin_dir.join("Gameplay"),
        "normal-hitnormal.wav",
        b"nested",
    );
    let nested_skin = Skin::load(nested_skin_dir.to_string_lossy().as_ref()).unwrap();
    let mix = crate::hitsounds::collect_hitsounds(
        &make_map("0:0:1:0:", "0"),
        &nested_skin,
        &crate::types::hitsounds::HitsoundOptions::default(),
    )
    .unwrap();
    assert_eq!(sample_name(&mix), "skin:gameplay/normal-hitnormal.wav");
}

#[test]
fn slider_hitsounds_use_edge_sounds_and_tick_timing() {
    let text = "osu file format v14\n\n[TimingPoints]\n0,500,4,2,0,80,1,0\n1000,-100,4,2,0,60,0,0\n\n[HitObjects]\n200,200,1000,2,0,L|400:200,2,280,0|8|0,0:0|2:0:2:50|0:0,0:0:0:0:\n";
    let map = parse_osu(text).unwrap();
    let skin = Skin::bundled();
    let options = crate::types::hitsounds::HitsoundOptions::default();
    let mix = crate::hitsounds::collect_hitsounds(&map, &skin, &options).unwrap();
    let object = &map.hit_objects[0];
    let ticks = map.slider_ticks(object);
    assert_eq!(ticks.len(), 2, "{ticks:?}");
    assert!((ticks[0].time - 1500.0).abs() < 1e-6);
    assert!((ticks[1].time - 2500.0).abs() < 1e-6);
    let head_events: Vec<_> = mix
        .events
        .iter()
        .filter(|event| (event.time - 1000.0).abs() < 1e-6)
        .collect();
    assert!(head_events
        .iter()
        .any(|event| (event.volume - 0.6).abs() < 1e-9));
    let tick_events: Vec<_> = mix
        .events
        .iter()
        .filter(|event| {
            ticks
                .iter()
                .any(|tick| (event.time - tick.time).abs() < 1e-6)
        })
        .collect();
    assert_eq!(tick_events.len(), ticks.len());
    assert!(tick_events
        .iter()
        .all(|event| mix.samples[event.sample].name.ends_with("slidertick.wav")));
    // First repeat at 2000ms uses edge set 2 with additions 8 (clap) and volume 50.
    let repeat_events: Vec<_> = mix
        .events
        .iter()
        .filter(|event| (event.time - 2000.0).abs() < 1e-6)
        .collect();
    assert!(repeat_events
        .iter()
        .any(|event| (event.volume - 0.5).abs() < 1e-9));
    assert!(repeat_events
        .iter()
        .any(|event| mix.samples[event.sample].name.ends_with("hitclap.wav")));
    // Tail at 3000ms uses the green-line sample volume of 60.
    let tail_events: Vec<_> = mix
        .events
        .iter()
        .filter(|event| (event.time - 3000.0).abs() < 1e-6)
        .collect();
    assert!(tail_events
        .iter()
        .any(|event| (event.volume - 0.6).abs() < 1e-9));
    assert!(mix
        .events
        .iter()
        .any(|event| event.duration == Some(2000.0)));
}

#[test]
fn spinner_hitsounds_include_spin_loop_and_bonus_ticks() {
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nOverallDifficulty: 10\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n256,192,0,8,0,4000,0:0:0:0:\n";
    let map = parse_osu(text).unwrap();
    let skin = Skin::bundled();
    let options = crate::types::hitsounds::HitsoundOptions::default();
    let mix = crate::hitsounds::collect_hitsounds(&map, &skin, &options).unwrap();
    let names: Vec<_> = mix
        .samples
        .iter()
        .map(|sample| sample.name.as_str())
        .collect();
    assert!(
        names.iter().any(|name| name.ends_with("spinnerspin.wav")),
        "{names:?}"
    );
    assert!(
        names.iter().any(|name| name.ends_with("spinnerbonus.wav")),
        "{names:?}"
    );
    assert!(mix
        .events
        .iter()
        .any(|event| event.duration == Some(4000.0)));
    let bonus: Vec<_> = mix
        .events
        .iter()
        .filter(|event| mix.samples[event.sample].name.ends_with("spinnerbonus.wav"))
        .collect();
    assert_eq!(bonus.len(), 14);
    assert!((bonus[0].time - 2375.0).abs() < 1e-6, "{}", bonus[0].time);
    assert!(
        (bonus[14 - 1].time - 4000.0).abs() < 1e-6,
        "{}",
        bonus[13].time
    );
}

#[test]
fn hard_rock_and_easy_reflect_sliders_and_recompute_stacking() {
    let text = "osu file format v14\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 5\nSliderMultiplier: 1\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n100,100,1000,2,0,L|200:100,1,100\n100,100,1100,1,0\n";
    let map = parse_osu(text).unwrap();
    let original_offset = map.hit_objects[0].stack_offset;
    let mut hard_rock = map.clone();
    let mods = crate::types::mods::ActiveMods::parse(&["HR".to_string()]).unwrap();
    crate::mods::apply_mods_to_beatmap(&mut hard_rock, &mods);
    let slider = &hard_rock.hit_objects[0];
    assert!((slider.position.y - 284.0).abs() < 1e-9);
    let end = slider.position_at_time(slider.end_time);
    assert!((end.x - 200.0).abs() < 1e-6);
    assert!((end.y - 284.0).abs() < 1e-6);
    // Stacking is recalculated after HR reflects positions (offset remains negative).
    let stacked = hard_rock
        .hit_objects
        .iter()
        .find(|object| object.stack_height != 0)
        .expect("a stacked object");
    assert_eq!(
        stacked.stack_offset,
        osb_runtime::mapset::stack_offset(stacked.stack_height, hard_rock.circle_size)
    );
    assert!(stacked.stack_offset.x < 0.0 && stacked.stack_offset.y < 0.0);
    let mut easy = map.clone();
    let mods = crate::types::mods::ActiveMods::parse(&["EZ".to_string()]).unwrap();
    crate::mods::apply_mods_to_beatmap(&mut easy, &mods);
    let easy_stacked = easy
        .hit_objects
        .iter()
        .find(|object| object.stack_height != 0)
        .expect("a stacked object");
    assert_ne!(easy_stacked.stack_offset, original_offset);
    assert_eq!(
        easy_stacked.stack_offset,
        osb_runtime::mapset::stack_offset(easy_stacked.stack_height, easy.circle_size)
    );
    let mut mirror = map.clone();
    let mods = crate::types::mods::ActiveMods::parse(&["MR".to_string()]).unwrap();
    crate::mods::apply_mods_to_beatmap(&mut mirror, &mods);
    let slider = &mirror.hit_objects[0];
    assert!((slider.position.x - 412.0).abs() < 1e-9);
    let end = slider.position_at_time(slider.end_time);
    assert!((end.x - 312.0).abs() < 1e-6);
    assert!((end.y - 100.0).abs() < 1e-6);
}

#[test]
fn mods_preserve_multi_segment_slider_curve_types() {
    let text = "osu file format v128\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n63,301,1000,6,0,P|224:57|B|439:298|131:316|322:169|155:194,1,1040\n";
    let map = parse_osu(text).unwrap();
    let HitObjectKind::Slider(original) = &map.hit_objects[0].kind else {
        panic!("expected slider");
    };
    let expected_types = original.control_point_types.clone();
    assert_eq!(
        original.segments(),
        vec![
            (0, osb_runtime::mapset::CurveType::Perfect),
            (2, osb_runtime::mapset::CurveType::Bezier),
        ]
    );

    let mut hard_rock = map.clone();
    let mods = crate::types::mods::ActiveMods::parse(&["HR".to_string()]).unwrap();
    crate::mods::apply_mods_to_beatmap(&mut hard_rock, &mods);
    let HitObjectKind::Slider(reflected) = &hard_rock.hit_objects[0].kind else {
        panic!("expected slider");
    };
    assert_eq!(reflected.control_point_types, expected_types);
    assert!((reflected.control_points[1].y + original.control_points[1].y).abs() < 1e-9);

    let mut mirror = map.clone();
    let mods = crate::types::mods::ActiveMods::parse(&["MR".to_string()]).unwrap();
    crate::mods::apply_mods_to_beatmap(&mut mirror, &mods);
    let HitObjectKind::Slider(mirrored) = &mirror.hit_objects[0].kind else {
        panic!("expected slider");
    };
    assert_eq!(mirrored.control_point_types, expected_types);
    assert!((mirrored.control_points[1].x + original.control_points[1].x).abs() < 1e-9);
}

#[test]
fn every_gameplay_element_toggle_can_hide_all_sprites() {
    let source = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 4\nOverallDifficulty: 5\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n128,96,1000,1,5\n256,192,2000,2,0,L|356:192,1,100\n256,192,4000,8,0,5000\n";
    let map = parse_osu(source).unwrap();
    let options = GameplayOptions {
        elements: crate::types::options::ElementToggles {
            hitcircle: false,
            hitcircle_overlay: false,
            combo_numbers: false,
            approach_circle: false,
            slider_body: false,
            slider_ball: false,
            slider_ticks: false,
            slider_reverse_arrow: false,
            slider_follow_circle: false,
            spinner_background: false,
            spinner_circle: false,
            spinner_metre: false,
            cursor: false,
            cursor_trail: false,
            follow_points: false,
        },
        ..Default::default()
    };
    let scene = build_hitobject_storyboard(&map, None, &options).unwrap();
    assert_eq!(scene.stats.sprites_created, 0);
}

#[test]
fn renders_follow_points_between_consecutive_objects() {
    let mut map = beatmap(vec![
        circle(1000.0, 100.0, 100.0),
        circle(3000.0, 300.0, 100.0),
    ]);
    let options = GameplayOptions::default();
    let mut scene = build_hitobject_storyboard(&map, None, &options).unwrap();
    let sprites = scene.storyboard.layer(OsbLayer::Foreground).sprites();
    let points: Vec<_> = sprites
        .iter()
        .filter(|sprite| sprite.texture_path.contains("followpoint"))
        .collect();
    // 200px distance: d = 48, 80, 112, 144 (d < distance - 32).
    assert_eq!(points.len(), 4);
    // Follow points are below the hit objects.
    let first_point = sprites
        .iter()
        .position(|sprite| sprite.texture_path.contains("followpoint"))
        .unwrap();
    let first_circle = sprites
        .iter()
        .position(|sprite| sprite.texture_path.contains("hitcircle"))
        .unwrap();
    assert!(first_point < first_circle);

    let unit = (54.4 - 4.48 * 4.0) / 64.0;
    let first = points[0];
    // d = 48 => fraction 0.24; start point is 0.14 along the 200px vector.
    assert!((first.initial_position.x - (100.0 + 28.0 + 64.0)).abs() < 1e-9);
    assert!((first.initial_position.y - (100.0 + 56.0)).abs() < 1e-9);
    assert!(first.initial_rotation.abs() < 1e-9);
    assert!((first.initial_scale.x - unit * 1.5).abs() < 1e-9);
    // AR 5 => preempt 1200, follow preempt 800, fade-in 400.
    // fade-out = 1000 + 0.24 * 2000 = 1480, fade-in = 680.
    assert!((first.opacity_at(680.0)).abs() < 1e-9);
    assert!((first.opacity_at(880.0) - 0.5).abs() < 1e-4);
    assert!((first.opacity_at(1080.0) - 1.0).abs() < 1e-9);
    assert!(first.opacity_at(1480.0) > 0.99);
    assert!((first.opacity_at(1680.0) - 0.5).abs() < 1e-4);
    assert!(first.opacity_at(1880.0) < 1e-9);
    assert_eq!(first.lifetime_span(), Some((680.0, 1880.0)));
    // The follow point travels from 0.14 to 0.24 along the vector.
    assert!((first.position_at(680.0).x - (192.0)).abs() < 1e-9);
    assert!((first.position_at(1080.0).x - 212.0).abs() < 1e-6);

    // Toggle suppresses all follow points.
    let hidden_options = GameplayOptions {
        elements: crate::types::options::ElementToggles {
            follow_points: false,
            ..Default::default()
        },
        ..Default::default()
    };
    let mut hidden = build_hitobject_storyboard(&map, None, &hidden_options).unwrap();
    assert!(!hidden
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .iter()
        .any(|sprite| sprite.texture_path.contains("followpoint")));

    // New-combo targets and spinner endpoints break the connection.
    map.hit_objects[1].new_combo = true;
    let mut separate = build_hitobject_storyboard(&map, None, &options).unwrap();
    assert!(!separate
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .iter()
        .any(|sprite| sprite.texture_path.contains("followpoint")));

    map.hit_objects[1].new_combo = false;
    map.hit_objects[0].kind = HitObjectKind::Spinner;
    let mut spinner = build_hitobject_storyboard(&map, None, &options).unwrap();
    assert!(!spinner
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .iter()
        .any(|sprite| sprite.texture_path.contains("followpoint")));
}

fn slider_order_skin(name: &str) -> osb_core::io::TempDir {
    let directory = osb_core::io::temp_dir_guard(name).unwrap();
    for file in [
        "hitcircle.png",
        "hitcircleoverlay.png",
        "sliderstartcircle.png",
        "sliderendcircle.png",
        "approachcircle.png",
        "sliderscorepoint.png",
        "reversearrow.png",
        "sliderfollowcircle.png",
        "sliderb.png",
    ] {
        write_test_png(&directory.join(file), 128, 128);
    }
    directory
}

#[test]
fn slider_pieces_follow_osu_legacy_draw_order_and_tail_position() {
    let directory = slider_order_skin("osbtk-slider-order");
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 5\nOverallDifficulty: 5\nSliderMultiplier: 1.4\nSliderTickRate: 1\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n100,100,1000,6,0,L|300:100,2,600,0|0|0,0:0|0:0|0:0,0:0:0:0:\n";
    let map = parse_osu(text).unwrap();
    let options = GameplayOptions::default();
    let mut scene =
        build_hitobject_storyboard(&map, Some(directory.to_string_lossy().as_ref()), &options)
            .unwrap();
    let sprites = scene.storyboard.layer(OsbLayer::Foreground).sprites();
    let first = |needle: &str| {
        sprites
            .iter()
            .position(|sprite| sprite.texture_path.contains(needle))
            .unwrap_or_else(|| panic!("{needle} missing"))
    };
    let body = first("@osb/slider_body_");
    let tail = first("/sliderendcircle.png");
    let tick = first("sliderscorepoint");
    let repeat_circle = sprites
        .iter()
        .enumerate()
        .filter(|(_, sprite)| sprite.texture_path.contains("/sliderendcircle.png"))
        .nth(1)
        .map(|(index, _)| index)
        .expect("repeat end circle");
    let arrow = first("reversearrow");
    let head = first("sliderstartcircle");
    let approach = first("approachcircle");
    let follow = first("sliderfollowcircle");
    let ball = first("sliderb");
    assert!(
        body < tail
            && tail < tick
            && tick < repeat_circle
            && repeat_circle < arrow
            && arrow < head
            && head < follow
            && follow < ball
            // Approach circles live in osu!'s proxy layer above all objects.
            && ball < approach,
        "body={body} tail={tail} tick={tick} repeat={repeat_circle} arrow={arrow} head={head} approach={approach} follow={follow} ball={ball}"
    );
    // Body chunks are pre-shaded distance-field textures placed by their top
    // left corner at 2 texels per storyboard unit, drawn untinted.
    let object = &map.hit_objects[0];
    let body_sprite = &sprites[body];
    assert_eq!(
        body_sprite.origin,
        osb_runtime::storyboarding::OsbOrigin::TopLeft
    );
    assert!((body_sprite.initial_scale.x - 0.5).abs() < 1e-9);
    assert!((body_sprite.initial_scale.y - 0.5).abs() < 1e-9);
    assert_eq!(body_sprite.initial_color, osb_runtime::math::Color4::WHITE);
    // With two spans the final span is reversed, so the tail is at the path
    // start (the same stacked position as the head).
    let head_position = osb_runtime::common::OsuPlayfield::playfield_to_storyboard(
        object.position + object.stack_offset,
    );
    let tail_sprite = &sprites[tail];
    assert!((tail_sprite.initial_position.x - head_position.x).abs() < 1e-6);
    assert!((tail_sprite.initial_position.y - head_position.y).abs() < 1e-6);
    // The reverse arrow at the first repeat (path end) points back along the
    // path (leftwards = 180 degrees for a left-to-right linear slider).
    let arrow_sprite = &sprites[arrow];
    assert!(
        (arrow_sprite.initial_rotation.abs() - 180.0).abs() < 1e-6,
        "{}",
        arrow_sprite.initial_rotation
    );
    // A custom skin's own arrow is never tinted.
    assert_eq!(arrow_sprite.initial_color, osb_runtime::math::Color4::WHITE);
    // Slider ticks are untinted legacy score points (not combo-coloured).
    assert_eq!(
        sprites[tick].initial_color,
        osb_runtime::math::Color4::WHITE
    );
}

#[test]
fn follow_circle_and_ball_use_legacy_sizes_and_ball_rotation() {
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 5\nOverallDifficulty: 5\nSliderMultiplier: 1.4\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n100,100,1000,6,0,L|300:100,1,600\n300,300,3000,2,0,L|300:500,1,600\n";
    let map = parse_osu(text).unwrap();
    let mut scene = build_hitobject_storyboard(&map, None, &GameplayOptions::default()).unwrap();
    let sprites = scene.storyboard.layer(OsbLayer::Foreground).sprites();
    let unit = (54.4 - 4.48 * 5.0) / 64.0;
    let follows: Vec<_> = sprites
        .iter()
        .filter(|sprite| sprite.texture_path.contains("sliderfollowcircle"))
        .collect();
    let balls: Vec<_> = sprites
        .iter()
        .filter(|sprite| sprite.texture_path.contains("sliderb"))
        .collect();
    // Draw order puts earlier objects on top; compare in object (time) order.
    let by_start = |items: &mut Vec<&osb_runtime::storyboarding::OsbSprite>| {
        items.sort_by(|a, b| {
            let start = |sprite: &osb_runtime::storyboarding::OsbSprite| {
                sprite.lifetime_span().map_or(0.0, |span| span.0)
            };
            start(a).total_cmp(&start(b))
        });
    };
    let (mut follows, mut balls) = (follows, balls);
    by_start(&mut follows);
    by_start(&mut balls);
    assert_eq!(follows.len(), 2);
    assert_eq!(balls.len(), 2);
    // Default skin uses @2x follow circle: LegacyFollowCircle halves the
    // animation content and starts tracking at 0.5 -> 2x scale.
    let follow_scale = follows[0].initial_scale.x;
    assert!(
        (follow_scale - unit * 0.5 * 0.5 * 0.5).abs() < 1e-6,
        "{follow_scale}"
    );
    let start = 1000.0;
    let after_press = follows[0].scale_at(start + 180.0);
    let max_scale = unit * 0.5 * 0.5 * 2.0;
    assert!(
        (after_press.x - max_scale).abs() < 1e-4,
        "{:?}",
        after_press
    );
    assert!((follows[0].opacity_at(start + 0.0) - 0.0).abs() < 1e-6);
    assert!((follows[0].opacity_at(start + 60.0) - 1.0).abs() < 1e-6);
    // Horizontal slider ball points right (0 degrees); vertical slider ball
    // points down (90 degrees).
    assert!(
        balls[0].initial_rotation.abs() < 1e-6,
        "{}",
        balls[0].initial_rotation
    );
    assert!(
        (balls[1].initial_rotation - 90.0).abs() < 1e-6,
        "{}",
        balls[1].initial_rotation
    );
    let ball_scale = unit * 0.5;
    assert!((balls[0].initial_scale.x - ball_scale).abs() < 1e-6);
}

const SLIDER_BODY_MAP: &str = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 5\nOverallDifficulty: 5\nSliderMultiplier: 1.4\nSliderTickRate: 1\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n100,100,2000,6,0,L|400:100,1,300\n";

fn body_sprites(
    scene: &mut crate::hitobjects::GameplayScene,
) -> Vec<osb_runtime::storyboarding::OsbSprite> {
    scene
        .storyboard
        .layer(OsbLayer::Foreground)
        .sprites()
        .iter()
        .filter(|sprite| sprite.texture_path.contains("@osb/slider_body_"))
        .cloned()
        .collect()
}

#[test]
fn slider_body_snakes_in_progressively_and_out_in_final_span() {
    let map = parse_osu(SLIDER_BODY_MAP).unwrap();
    let mut scene = build_hitobject_storyboard(&map, None, &GameplayOptions::default()).unwrap();
    let chunks = body_sprites(&mut scene);
    // 300 units of path at 18 units per chunk.
    assert_eq!(chunks.len(), 17);
    // AR5 preempt is 1200ms: visible from 800, snaking in over 400ms.
    let start = 2000.0;
    let visible_start = start - 1200.0;
    let snake_end = visible_start + 400.0;
    let first = &chunks[0];
    let last = &chunks[chunks.len() - 1];
    assert!(first.opacity_at(visible_start - 1.0) < 1e-6);
    // Mid snake-in the head of the path is (partly) visible, the far end not.
    let mid = visible_start + 200.0;
    assert!(first.opacity_at(mid) > 0.0);
    assert!(last.opacity_at(mid) < 1e-6);
    // Leading edge is a soft per-chunk ramp, not a pop.
    let ramp_mid = visible_start + 400.0 * (16.5 / 17.0);
    let partial = last.opacity_at(ramp_mid);
    assert!(partial > 0.0 && partial < 1.0, "{partial}");
    // Fully drawn once snaking ends and fade-in completes.
    let fade_done = visible_start + 800.0;
    for chunk in &chunks {
        assert!((chunk.opacity_at(fade_done.max(snake_end)) - 1.0).abs() < 1e-6);
    }
    // Single span: snaking out retracts from the head toward the tail.
    let end = start + (300.0 / (100.0 * 1.4)) * 500.0;
    let half = start + (end - start) * 0.5;
    assert!(first.opacity_at(half) < 1e-6);
    assert!((last.opacity_at(half) - 1.0).abs() < 1e-6);
    for chunk in &chunks {
        assert!(chunk.opacity_at(end + 1.0) < 1e-6);
    }
    // Chunks are disjoint pieces placed along the path (identical interior
    // pieces may share a texture by content hash).
    for pair in chunks.windows(2) {
        assert!(pair[1].initial_position.x > pair[0].initial_position.x);
    }
}

#[test]
fn hidden_slider_body_fades_out_until_slider_end() {
    let map = parse_osu(SLIDER_BODY_MAP).unwrap();
    let options = GameplayOptions {
        mods: crate::types::mods::ActiveMods::parse(&["HD".to_string()]).unwrap(),
        ..Default::default()
    };
    let mut scene = build_hitobject_storyboard(&map, None, &options).unwrap();
    let chunks = body_sprites(&mut scene);
    let last = chunks.last().unwrap();
    let start = 2000.0;
    let end = start + (300.0 / (100.0 * 1.4)) * 500.0;
    // OsuModHidden: fade starts at visible_start + TimeFadeIn and reaches
    // zero at the slider end with Easing.Out (alpha = (1 - x)^2).
    let fade_in = ctx_fade_in_for_ar5_hidden();
    let fade_start = start - 1200.0 + fade_in;
    let quarter = fade_start + (end - fade_start) * 0.25;
    // The last chunk has finished snaking in by `quarter` (snake-in ends 400ms
    // after visible start); hidden governs its alpha there.
    assert!(quarter > start - 1200.0 + 400.0);
    let alpha = last.opacity_at(quarter);
    assert!((alpha - 0.75 * 0.75).abs() < 0.02, "{alpha}");
    assert!(last.opacity_at(end) < 1e-3);
}

fn ctx_fade_in_for_ar5_hidden() -> f64 {
    // Hidden uses TimeFadeIn = preempt * 0.4.
    1200.0 * 0.4
}

#[test]
fn default_reverse_arrow_is_tinted_black_on_bright_combo_colours() {
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 5\nOverallDifficulty: 5\nSliderMultiplier: 1.4\nSliderTickRate: 1\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n100,100,1000,6,0,L|300:100,2,200\n";
    let map = parse_osu(text).unwrap();
    // A custom skin without `reversearrow` falls back to the default skin's
    // arrow, which osu! tints by the accent colour brightness.
    for (combo, expected) in [
        ("255,255,255", osb_runtime::math::Color4::BLACK),
        ("40,40,40", osb_runtime::math::Color4::WHITE),
    ] {
        let directory = osb_core::io::temp_dir_guard("osbtk-arrow-tint").unwrap();
        std::fs::write(
            directory.join("skin.ini"),
            format!("[General]\nVersion: 2.5\n\n[Colours]\nCombo1: {combo}\n"),
        )
        .unwrap();
        let mut scene = build_hitobject_storyboard(
            &map,
            Some(directory.to_string_lossy().as_ref()),
            &GameplayOptions::default(),
        )
        .unwrap();
        let sprites = scene.storyboard.layer(OsbLayer::Foreground).sprites();
        let arrow = sprites
            .iter()
            .find(|sprite| sprite.texture_path.contains("reversearrow"))
            .expect("reverse arrow");
        assert_eq!(arrow.initial_color, expected, "combo {combo}");
    }
}

#[test]
fn time_window_skips_objects_that_are_never_visible() {
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 5\nOverallDifficulty: 5\nSliderMultiplier: 1.4\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n100,100,1000,1,0,0:0:0:0:\n200,200,60000,1,0,0:0:0:0:\n";
    let map = parse_osu(text).unwrap();
    let count = |window: Option<(f64, f64)>| {
        let options = GameplayOptions {
            time_window: window,
            ..Default::default()
        };
        let mut scene = build_hitobject_storyboard(&map, None, &options).unwrap();
        scene
            .storyboard
            .layer(OsbLayer::Foreground)
            .sprites()
            .iter()
            .filter(|sprite| sprite.texture_path.contains("hitcircle"))
            .count()
    };
    let all = count(None);
    let late = count(Some((50_000.0, 70_000.0)));
    assert!(all > 0);
    assert_eq!(late * 2, all);
    // Objects whose approach overlaps the window start are kept.
    assert_eq!(count(Some((60_000.0 - 1100.0, 61_000.0))) * 2, all);
}

#[test]
fn earlier_hit_objects_draw_above_later_ones_like_osu() {
    // Two stacked circles, a spinner and a slider: osu! draws spinners below
    // follow points, earlier objects above later ones, and every approach
    // circle above all hit objects.
    let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[Difficulty]\nApproachRate: 5\nCircleSize: 5\nOverallDifficulty: 5\nSliderMultiplier: 1.4\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n256,192,1000,5,0,0:0:0:0:\n256,192,1200,1,0,0:0:0:0:\n100,100,1600,2,0,L|300:100,1,200\n256,192,3000,12,0,5000,0:0:0:0:\n";
    let map = parse_osu(text).unwrap();
    let mut scene = build_hitobject_storyboard(&map, None, &GameplayOptions::default()).unwrap();
    let sprites = scene.storyboard.layer(OsbLayer::Foreground).sprites();
    let positions = |needle: &str| -> Vec<usize> {
        sprites
            .iter()
            .enumerate()
            .filter(|(_, sprite)| sprite.texture_path.contains(needle))
            .map(|(index, _)| index)
            .collect()
    };
    let span = |index: usize| sprites[index].lifetime_span().unwrap();
    // The default skin's slider head/tail fall back to `hitcircle.png`; the two
    // plain circles are the ones finished before the slider starts.
    let circles: Vec<usize> = positions("hitcircle.png")
        .into_iter()
        .filter(|&index| span(index).1 < 1500.0)
        .collect();
    let slider_circles: Vec<usize> = positions("hitcircle.png")
        .into_iter()
        .filter(|&index| span(index).1 > 1500.0)
        .collect();
    assert_eq!(circles.len(), 2);
    // Hit circles are created in time order, so the later circle is first in
    // draw order (below) and the earlier one on top.
    let fade_start = |index: usize| -> f64 { span(index).0 };
    assert!(
        fade_start(circles[0]) > fade_start(circles[1]),
        "later circle drawn first"
    );

    // Hit-circle approach circles (the spinner's own one stays with the spinner).
    let is_approach = |sprite: &osb_runtime::storyboarding::OsbSprite| {
        sprite.texture_path.contains("approachcircle") && !sprite.texture_path.contains("spinner")
    };
    let approach: Vec<usize> = (0..sprites.len())
        .filter(|&i| is_approach(&sprites[i]))
        .collect();
    assert_eq!(approach.len(), 3);
    let last_object_sprite = sprites
        .iter()
        .enumerate()
        .filter(|(_, sprite)| !is_approach(sprite))
        .map(|(index, _)| index)
        .max()
        .unwrap();
    assert!(approach.iter().all(|&index| index > last_object_sprite));
    // Approach circles keep time order among themselves.
    assert!(approach
        .windows(2)
        .all(|pair| fade_start(pair[0]) < fade_start(pair[1])));

    let spinner = positions("spinner-");
    let follow = positions("followpoint");
    assert!(!spinner.is_empty() && !follow.is_empty() && !slider_circles.is_empty());
    assert!(spinner.iter().max() < follow.iter().min());
    // The slider (t=1600) is later than both circles, so it sits below them.
    assert!(slider_circles.iter().max() < circles.iter().min());
}
