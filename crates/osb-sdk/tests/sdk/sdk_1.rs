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
    let mut sb = Runtime::new(640.0, 480.0);
    let handle = sb
        .create_sprite("Foreground", "sb/dot.png", OsbOrigin::Centre)
        .unwrap();
    sb.move_(
        &handle,
        OsbEasing::None,
        0.0,
        1000.0,
        Vector2::new(0.0, 0.0),
        Vector2::new(100.0, 0.0),
    )
    .unwrap();
    sb.flip_h(&handle, 0.0, 1000.0).unwrap();
    sb.flip_v(&handle, 0.0, 1000.0).unwrap();
    let state = sb.sprite_state_at(&handle, 500.0).unwrap();
    assert!((state.position.x - 50.0).abs() < 0.1);
    assert!(state.flip_h);
    assert!(state.flip_v);
    assert_eq!(sb.sprite_count().unwrap(), 1);
}

#[test]
fn create_storyboard_scopes_the_runtime() {
    let storyboard = osb_sdk::create_storyboard(|sb| {
        let handle = sb.create_sprite("Foreground", "sb/dot.png", OsbOrigin::Centre)?;
        sb.move_(
            &handle,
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

    let custom = osb_sdk::create_storyboard_with(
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
    let sized = osb_sdk::create_storyboard_with((800.0, 600.0), |sb| sb.storyboard()).unwrap();
    assert!(sized.layers.iter().all(|layer| layer.sprites.is_empty()));
    let wide = osb_sdk::create_storyboard_with(800.0, |sb| sb.storyboard()).unwrap();
    assert!(wide.layers.iter().all(|layer| layer.sprites.is_empty()));

    let kept = osb_sdk::create_storyboard_with(
        osb_sdk::StoryboardOptions {
            dispose: false,
            ..Default::default()
        },
        |sb| {
            sb.create_sprite("Foreground", "sb/kept.png", OsbOrigin::Centre)?;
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
    assert_disposable::<osb_sdk::Generator>();

    let failed: Result<osb_sdk::models::Storyboard, _> =
        osb_sdk::create_storyboard(|sb| sb.get_layer(999usize).map(|_| unreachable!()));
    assert!(failed.is_err());

    let panicked = std::panic::catch_unwind(std::panic::AssertUnwindSafe(|| {
        let _ = osb_sdk::create_storyboard(|_runtime| -> Result<(), osb_sdk::Error> {
            panic!("callback panic");
        });
    }));
    assert!(panicked.is_err());
}

#[test]
fn resolves_layers_by_name_or_index_through_get_layer() {
    let mut sb = Runtime::new(640.0, 480.0);
    let lyrics = sb
        .get_layer_with_osb_layer("Lyrics", Some(OsbLayer::Overlay))
        .unwrap();
    sb.create_sprite("Lyrics", "sb/lyrics.png", OsbOrigin::Centre)
        .unwrap();
    let storyboard = sb.storyboard().unwrap();
    let created = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Lyrics")
        .expect("created layer");
    assert_eq!(created.osb_layer, OsbLayer::Overlay);
    assert_eq!(created.sprites.len(), 1);

    let again = sb
        .get_layer_with_osb_layer("Lyrics", Some(OsbLayer::Pass))
        .unwrap();
    assert_eq!(lyrics.layer, again.layer);
    let storyboard = sb.storyboard().unwrap();
    let lyrics_layer = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Lyrics")
        .expect("resolved layer");
    assert_eq!(lyrics_layer.osb_layer, OsbLayer::Overlay);

    let hud = sb
        .get_layer_with_osb_layer("Hud", Some(OsbLayer::Pass))
        .unwrap();
    let hud_again = sb
        .get_layer_with_osb_layer("Hud", Some(OsbLayer::Fail))
        .unwrap();
    let storyboard = sb.storyboard().unwrap();
    let hud_layer = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Hud")
        .expect("hud layer");
    assert_eq!(hud_layer.osb_layer, OsbLayer::Pass);
    assert_eq!(hud.layer, hud_again.layer);

    let background = sb.get_layer(0).unwrap();
    let background_by_name = sb.get_layer("Background").unwrap();
    assert_eq!(background.layer, background_by_name.layer);
    let foreground = sb
        .get_layer_with_osb_layer(0, Some(OsbLayer::Foreground))
        .unwrap();
    let foreground_by_name = sb.get_layer("Foreground").unwrap();
    assert_eq!(foreground.layer, foreground_by_name.layer);
    let foreground_handle = foreground;
    let mut foreground = sb.group(foreground_handle);
    let sprite = foreground
        .create_sprite("sb/indexed.png", OsbOrigin::Centre)
        .unwrap();
    let named = foreground
        .create_sprite("sb/named.png", OsbOrigin::Centre)
        .unwrap();
    assert_eq!(sprite.sprite, 0);
    assert_eq!(named.sprite, 1);
    let _: osb_sdk::models::OkResult = sb
        .exec(serde_json::json!({
            "op": "Sprite.setName",
            "layer": named.layer,
            "sprite": named.sprite,
            "name": "named-dot"
        }))
        .unwrap();
    let found: osb_sdk::models::LayerHandle = sb
        .exec(serde_json::json!({ "op": "Generator.createGroup", "name": "Foreground" }))
        .unwrap();
    assert!(found.layer >= 0);
}

#[test]
fn nests_groups_through_the_object_facade() {
    let mut sb = Runtime::new(640.0, 480.0);
    {
        let group_handle = sb.get_layer("Group").unwrap();
        let mut group = sb.group(group_handle);
        group
            .create_sprite("sb/group.png", OsbOrigin::Centre)
            .unwrap();
        let mut child = group.create_group().unwrap();
        child
            .create_sprite("sb/child.png", OsbOrigin::Centre)
            .unwrap();
        child.set_reverse_depth(true).unwrap();
        child.add_index(3.0).unwrap();
        child.add_index(-1.0).unwrap();
        let indexes = child.indexes().unwrap();
        assert_eq!(indexes.highest, 3.0);
        assert_eq!(indexes.lowest, -1.0);
    }
    assert_eq!(sb.sprite_count().unwrap(), 2);

    {
        let group_handle = sb.get_layer("Group").unwrap();
        let group = sb.group(group_handle);
        let child = group.handle();
        sb.group_discard(&child).unwrap();
    }
    assert_eq!(sb.sprite_count().unwrap(), 1);
}

#[test]
fn group_transforms_reach_descendant_sprites() {
    let mut sb = Runtime::new(640.0, 480.0);
    let (handle, group_rotation) = {
        let foreground_handle = sb.get_layer("Foreground").unwrap();
        let mut foreground = sb.group(foreground_handle);
        let mut group = foreground.create_group().unwrap();
        group
            .command(
                "rotate",
                OsbEasing::None,
                0.0,
                1000.0,
                serde_json::json!(0.0),
                serde_json::json!(std::f64::consts::FRAC_PI_2),
            )
            .unwrap();
        let sprite = group
            .create_sprite_at("sb/dot.png", OsbOrigin::Centre, Vector2::new(10.0, 0.0))
            .unwrap();
        let state = group.state_at(500.0).unwrap();
        (sprite, state.rotation)
    };
    assert!((group_rotation - std::f64::consts::FRAC_PI_4).abs() < 1e-6);
    let state = sb.sprite_state_at(&handle, 500.0).unwrap();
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
