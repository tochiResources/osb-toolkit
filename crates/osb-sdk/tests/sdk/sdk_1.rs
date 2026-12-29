use super::*;

#[test]
fn exposes_the_native_version() {
    assert!(!Client::version().unwrap().is_empty());
}

#[test]
fn parses_a_beatmap_into_the_typed_model() {
    let beatmap = Client::parse_beatmap(OSU).unwrap();
    assert_eq!(beatmap.audio_filename, "song.mp3");
    assert_eq!(beatmap.hit_objects[0].kind, HitObjectKind::Circle);
    assert!((beatmap.timing_points[0].bpm - 120.0).abs() < 1e-6);
}

#[test]
fn applies_easing() {
    assert!((Client::apply_easing(OsbEasing::InQuad, 0.5).unwrap() - 0.25).abs() < 1e-6);
}

#[test]
fn nests_the_libraries() {
    let beatmap = osb_sdk::storyboarding::parse_osu(OSU).unwrap();
    assert_eq!(beatmap.audio_filename, "song.mp3");
    assert!(
        (osb_sdk::animations::apply_easing(OsbEasing::InQuad, 0.5).unwrap() - 0.25).abs() < 1e-6
    );
}

#[test]
fn storyboarding3d_reuses_the_storyboarding_surface() {
    // the 3D library is a sibling that reuses the storyboarding surface.
    let beatmap = osb_sdk::storyboarding3d::parse_osu(OSU).unwrap();
    assert_eq!(beatmap.audio_filename, "song.mp3");
    let summary = osb_sdk::storyboarding3d::parse_osb("").unwrap();
    assert_eq!(summary.sprite_count, 0);
}

#[test]
fn drives_the_storyboard_through_the_bridge() {
    let mut sb = Generator::new((640.0, 480.0));
    let mut foreground = sb.get_layer("Foreground").unwrap();
    let mut sprite = foreground
        .create_sprite(CreateSpriteOptions::new(
            "sb/dot.png".into(),
            OsbOrigin::Centre,
        ))
        .unwrap();
    sprite
        .move_(
            OsbEasing::None,
            0.0,
            1000.0,
            Vector2::new(0.0, 0.0),
            Vector2::new(100.0, 0.0),
        )
        .unwrap();
    sprite.flip_h(0.0, 1000.0).unwrap();
    sprite.flip_v(0.0, 1000.0).unwrap();
    let state = sprite.state_at(500.0).unwrap();
    assert!((state.position.x - 50.0).abs() < 0.1);
    assert!(state.flip_h);
    assert!(state.flip_v);
    assert_eq!(sb.sprite_count().unwrap(), 1);
}

#[test]
fn create_storyboard_scopes_the_runtime() {
    let storyboard = create_storyboard(|sb| {
        sb.get_layer("Foreground")?
            .create_sprite(CreateSpriteOptions::new(
                "sb/dot.png".into(),
                OsbOrigin::Centre,
            ))?
            .move_(
                OsbEasing::None,
                0.0,
                1000.0,
                Vector2::new(0.0, 0.0),
                Vector2::new(100.0, 0.0),
            )?;
        sb.storyboard()
    })
    .unwrap();
    for (layer_index, layer) in storyboard.layers.iter().enumerate() {
        assert_eq!(layer.index, layer_index as i32);
        for (sprite_index, sprite) in layer.sprites.iter().enumerate() {
            assert_eq!(sprite.index, sprite_index as i32);
        }
    }
    let foreground = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Foreground")
        .expect("foreground layer");
    assert_eq!(foreground.sprites.len(), 1);
    assert!(!foreground.sprites[0].commands.is_empty());

    // Generated models expose read-only indexes with defaults and keep
    // sortIndex distinct from index in wire serialization.
    use osb_sdk::models::{Node2d, Node3d};
    let node = Node2d::new();
    assert_eq!(node.index, 0);
    assert!(serde_json::to_value(&node).unwrap().get("index").is_none());
    let parsed: Node2d = serde_json::from_value(serde_json::json!({ "index": 4 })).unwrap();
    assert_eq!(parsed.index, 4);
    let node3d = Node3d {
        sort_index: Some(Some(7.0)),
        ..Default::default()
    };
    let value = serde_json::to_value(&node3d).unwrap();
    assert_eq!(value["sortIndex"], 7.0);
    assert!(value.get("index").is_none());

    let custom = create_storyboard_with(
        osb_sdk::StoryboardOptions {
            context: osb_sdk::osb_client::GeneratorContextOptions {
                width: Some(800.0),
                height: Some(600.0),
                ..Default::default()
            },
            ..Default::default()
        },
        |sb| sb.storyboard(),
    )
    .unwrap();
    assert!(custom.layers.iter().all(|layer| layer.sprites.is_empty()));
    let sized = create_storyboard_with((800.0, 600.0), |sb| sb.storyboard()).unwrap();
    assert!(sized.layers.iter().all(|layer| layer.sprites.is_empty()));
    let wide = create_storyboard_with(800.0, |sb| sb.storyboard()).unwrap();
    assert!(wide.layers.iter().all(|layer| layer.sprites.is_empty()));

    let kept = create_storyboard_with(
        osb_sdk::StoryboardOptions {
            dispose: false,
            ..Default::default()
        },
        |sb| {
            sb.get_layer("Foreground")?
                .create_sprite(CreateSpriteOptions::new(
                    "sb/kept.png".into(),
                    OsbOrigin::Centre,
                ))?;
            sb.storyboard()
        },
    )
    .unwrap();
    assert_eq!(
        kept.layers
            .iter()
            .find(|layer| layer.identifier == "Foreground")
            .expect("kept layer")
            .sprites
            .len(),
        1
    );

    fn assert_disposable<T: osb_sdk::Disposable>() {}
    assert_disposable::<osb_sdk::Runtime>();
    assert_disposable::<Generator>();

    let failed: Result<osb_sdk::models::Storyboard, _> =
        create_storyboard(|sb| sb.get_layer(999).map(|_| unreachable!()));
    assert!(failed.is_err());

    let panicked = std::panic::catch_unwind(std::panic::AssertUnwindSafe(|| {
        let _ = create_storyboard(|_generator| -> Result<(), osb_sdk::Error> {
            panic!("callback panic");
        });
    }));
    assert!(panicked.is_err());
}

#[test]
fn resolves_layers_by_name_or_index_through_get_layer() {
    let mut sb = Generator::new((640.0, 480.0));
    let overlay = |name: &str, osb_layer: OsbLayer| LayerHandleOptions {
        name: Some(name.into()),
        osb_layer: Some(osb_layer),
        ..LayerHandleOptions::default()
    };
    let lyrics = sb
        .get_layer(overlay("Lyrics", OsbLayer::Overlay))
        .unwrap()
        .handle();
    sb.get_layer("Lyrics")
        .unwrap()
        .create_sprite(CreateSpriteOptions::new(
            "sb/lyrics.png".into(),
            OsbOrigin::Centre,
        ))
        .unwrap();
    let storyboard = sb.storyboard().unwrap();
    let created = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Lyrics")
        .expect("created layer");
    assert_eq!(created.osb_layer, OsbLayer::Overlay);
    assert_eq!(created.sprites.len(), 1);

    // Asking again for an existing layer keeps its original osu! layer.
    let again = sb
        .get_layer(overlay("Lyrics", OsbLayer::Pass))
        .unwrap()
        .handle();
    assert_eq!(lyrics.layer, again.layer);
    let storyboard = sb.storyboard().unwrap();
    let lyrics_layer = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Lyrics")
        .expect("resolved layer");
    assert_eq!(lyrics_layer.osb_layer, OsbLayer::Overlay);

    let hud = sb
        .get_layer(overlay("Hud", OsbLayer::Pass))
        .unwrap()
        .handle();
    let hud_again = sb
        .get_layer(overlay("Hud", OsbLayer::Fail))
        .unwrap()
        .handle();
    let storyboard = sb.storyboard().unwrap();
    let hud_layer = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Hud")
        .expect("hud layer");
    assert_eq!(hud_layer.osb_layer, OsbLayer::Pass);
    assert_eq!(hud.layer, hud_again.layer);

    let background = sb.get_layer(0).unwrap().handle();
    let background_by_name = sb.get_layer("Background").unwrap().handle();
    assert_eq!(background.layer, background_by_name.layer);
    let foreground_by_name = sb.get_layer("Foreground").unwrap().handle();
    let mut foreground = sb.get_layer("Foreground").unwrap();
    assert_eq!(foreground.handle().layer, foreground_by_name.layer);
    let sprite = foreground
        .create_sprite(CreateSpriteOptions::new(
            "sb/indexed.png".into(),
            OsbOrigin::Centre,
        ))
        .unwrap()
        .sprite();
    let mut named = foreground
        .create_sprite(CreateSpriteOptions::new(
            "sb/named.png".into(),
            OsbOrigin::Centre,
        ))
        .unwrap();
    assert_eq!(sprite, 0);
    assert_eq!(named.sprite(), 1);
    named.set_name("named-dot".to_string()).unwrap();
    assert!(sb.create_group("Foreground").unwrap().handle().layer >= 0);
}

#[test]
fn nests_groups_through_the_object_facade() {
    let mut sb = Generator::new((640.0, 480.0));
    {
        let mut group = sb.get_layer("Group").unwrap();
        group
            .create_sprite(CreateSpriteOptions::new(
                "sb/group.png".into(),
                OsbOrigin::Centre,
            ))
            .unwrap();
        let mut child = group.create_group().unwrap();
        child
            .create_sprite(CreateSpriteOptions::new(
                "sb/child.png".into(),
                OsbOrigin::Centre,
            ))
            .unwrap();
        child.reverse_depth(true).unwrap();
        child.add_index(3.0).unwrap();
        child.add_index(-1.0).unwrap();
        let indexes = child.indexes().unwrap();
        assert_eq!(indexes.highest, 3.0);
        assert_eq!(indexes.lowest, -1.0);
        child.discard().unwrap();
    }
    assert_eq!(sb.sprite_count().unwrap(), 1);
}

#[test]
fn group_transforms_reach_descendant_sprites() {
    let mut sb = Generator::new((640.0, 480.0));
    let mut foreground = sb.get_layer("Foreground").unwrap();
    let mut group = foreground.create_group().unwrap();
    group
        .rotate(
            OsbEasing::None,
            0.0,
            1000.0,
            0.0,
            std::f64::consts::FRAC_PI_2,
        )
        .unwrap();
    let sprite = group
        .create_sprite(CreateSpriteOptions {
            position: Some(Vector2::new(10.0, 0.0)),
            ..CreateSpriteOptions::new("sb/dot.png".into(), OsbOrigin::Centre)
        })
        .unwrap()
        .sprite();
    let group_rotation = group.state_at(500.0).unwrap().rotation;
    assert!((group_rotation - std::f64::consts::FRAC_PI_4).abs() < 1e-6);
    let state = group.get_sprite(sprite).unwrap().state_at(500.0).unwrap();
    assert!((state.position.x - 10.0 * std::f64::consts::FRAC_PI_4.cos()).abs() < 1e-6);
    assert!((state.position.y - 10.0 * std::f64::consts::FRAC_PI_4.sin()).abs() < 1e-6);
}

#[test]
fn computes_origin_vectors_and_screen_bounds() {
    let origin =
        osb_sdk::storyboarding::get_origin_vector(osb_sdk::models::OsbOrigin::Centre, 100.0, 100.0)
            .unwrap();
    assert!((origin.x - 50.0).abs() < 1e-6);
    assert!((origin.y - 50.0).abs() < 1e-6);

    let in_bounds = osb_sdk::storyboarding::in_screen_bounds(
        Vector2::new(427.0, 240.0),
        Vector2::new(100.0, 100.0),
        0.0,
        Vector2::new(50.0, 50.0),
    )
    .unwrap();
    assert!(in_bounds);
}

#[test]
fn surfaces_native_errors() {
    let error = Client::fft("does-not-exist.wav", 0.0, 64).unwrap_err();
    assert!(matches!(error, osb_sdk::Error::Bridge(_)));
}

#[test]
fn surfaces_image_errors() {
    let error = osb_sdk::image::info("does-not-exist.png").unwrap_err();
    assert!(matches!(error, osb_sdk::Error::Bridge(_)));
}
