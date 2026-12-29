use super::*;
use crate::storyboarding::OsbOrigin;

/// The two halves a host owns (context in, storyboard out); the test body
/// builds a `Runtime` view over them.
fn sb(width: f32, height: f32) -> (Storyboard, Context) {
    (Storyboard::new(), Context::new(width, height))
}

#[test]
fn builds_layers_and_sprites() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let mut rt = Runtime::new(&mut storyboard, &mut context);
    rt.layer(OsbLayer::Background)
        .create_sprite("sb/bg.png", OsbOrigin::Centre);
    rt.layer(OsbLayer::Foreground)
        .create_sprite("sb/fg.png", OsbOrigin::Centre);
    assert_eq!(rt.sprite_count(), 2);
    assert_eq!(rt.layer(OsbLayer::Background).len(), 1);
}

#[test]
fn holds_sprite_while_reading_context() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    context.set_beatmap(crate::mapset::Beatmap::new());
    let rt = Runtime::new(&mut storyboard, &mut context);
    // The storyboard and context borrows must be disjoint.
    let sprite = rt
        .storyboard
        .layer("")
        .create_sprite("sb/x.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, crate::animations::OsbEasing::None);
    let _ = rt.context.beatmap();
    assert_eq!(rt.storyboard.sprite_count(), 1);
}

#[test]
fn imports_inline_osb_text() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let mut rt = Runtime::new(&mut storyboard, &mut context);
    // A newline means the argument is `.osb` text rather than a file path.
    rt.import_osb("[Events]\nSprite,Pass,Centre,\"sb/x.png\",10,20\n F,0,0,1,0,1\n");
    assert_eq!(rt.storyboard.layer(OsbLayer::Pass).len(), 1);
    assert_eq!(
        rt.storyboard.layer(OsbLayer::Pass).sprites()[0].texture_path,
        "sb/x.png"
    );
}

#[test]
fn sprite_handles_do_not_borrow_the_storyboard() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let rt = Runtime::new(&mut storyboard, &mut context);
    let dot = rt.storyboard.create_sprite_at(
        "Dot",
        "sb/x.png",
        OsbOrigin::Centre,
        crate::math::Vec2::new(0.0, 0.0),
    );
    // A command whose argument reads the same sprite borrows the storyboard
    // only as the receiver (the handle decouples the sprite).
    let start = rt.storyboard.sprite(dot).position_at(0.0);
    rt.storyboard.move_(
        dot,
        0.0,
        100.0,
        start,
        crate::math::Vec2::new(10.0, 0.0),
        crate::animations::OsbEasing::None,
    );
    assert!((rt.storyboard.sprite(dot).position_at(50.0).x - 5.0).abs() < 1e-4);
}

#[test]
fn layer_handles_create_sprites() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let rt = Runtime::new(&mut storyboard, &mut context);
    let layer = rt.storyboard.layer_handle("Spectrum");
    let bar = rt.storyboard.create_sprite_at(
        layer,
        "sb/bar.png",
        OsbOrigin::BottomLeft,
        crate::math::Vec2::new(0.0, 0.0),
    );
    assert_eq!(rt.storyboard.sprite(bar).texture_path, "sb/bar.png");
}

#[test]
fn create_layer_assigns_osb_layer_and_rejects_duplicates() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let mut rt = Runtime::new(&mut storyboard, &mut context);
    let lyrics = rt
        .create_layer("Lyrics", OsbLayer::Overlay)
        .expect("custom layer");
    assert_eq!(rt.storyboard.group(lyrics).identifier(), "Lyrics");
    assert_eq!(rt.storyboard.group(lyrics).osb_layer(), OsbLayer::Overlay);

    let duplicate = rt.create_layer("Lyrics", OsbLayer::Background).unwrap_err();
    assert!(matches!(
        duplicate,
        RuntimeError::LayerAlreadyExists(ref name) if name == "Lyrics"
    ));
    assert!(duplicate.to_string().contains("already exists"));
    assert!(rt.create_layer("Foreground", None).is_err());

    assert_eq!(
        rt.storyboard.layer_handle_with("Lyrics", OsbLayer::Overlay),
        lyrics
    );
    let hud = rt.storyboard.layer_handle_with("Hud", OsbLayer::Pass);
    assert_eq!(rt.storyboard.group(hud).identifier(), "Hud");
    assert_eq!(rt.storyboard.group(hud).osb_layer(), OsbLayer::Pass);
    assert_eq!(rt.storyboard.layer_handle_with("Hud", OsbLayer::Fail), hud);
    assert_eq!(rt.storyboard.group(hud).osb_layer(), OsbLayer::Pass);
}

#[test]
fn layers_nest_and_reorder() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let rt = Runtime::new(&mut storyboard, &mut context);
    let group = rt.storyboard.layer_handle("Group");
    rt.storyboard
        .create_sprite(group, "sb/group.png", OsbOrigin::Centre);
    let child = rt.storyboard.create_group(group);
    rt.storyboard
        .create_sprite(child, "sb/child.png", OsbOrigin::Centre);
    assert_eq!(rt.storyboard.sprite_count(), 2);
    // The child is visited right after its parent in draw order.
    let ids: Vec<_> = rt
        .storyboard
        .layers()
        .map(|layer| layer.identifier().to_string())
        .collect();
    assert_eq!(
        &ids[..6],
        &[
            "Background",
            "Fail",
            "Pass",
            "Foreground",
            "Overlay",
            "Group"
        ]
    );
    assert_eq!(ids.len(), 7);

    rt.storyboard.group_mut(group).set_reverse_depth(true);
    assert!(rt.storyboard.group(group).reverse_depth());
    rt.storyboard.move_to_top(LayerHandle(0));
    assert_eq!(rt.storyboard.layer_count(), 6);
}

#[test]
fn flush_and_discard() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let rt = Runtime::new(&mut storyboard, &mut context);
    let layer = rt.storyboard.layer_handle("Foreground");
    let keep = rt
        .storyboard
        .create_sprite(layer, "sb/a.png", OsbOrigin::Centre);
    rt.storyboard.fade(
        keep,
        0.0,
        100.0,
        0.0,
        1.0,
        crate::animations::OsbEasing::None,
    );
    rt.storyboard
        .create_sprite(layer, "sb/b.png", OsbOrigin::Centre);
    assert_eq!(rt.storyboard.flush(layer), 1);
    assert_eq!(rt.storyboard.group(layer).len(), 1);
    assert_eq!(rt.storyboard.sprite_count(), 1);

    let discard = rt
        .storyboard
        .create_sprite(layer, "sb/c.png", OsbOrigin::Centre);
    assert_eq!(rt.storyboard.sprite_count(), 2);
    assert!(rt.storyboard.discard_sprite(discard));
    assert_eq!(rt.storyboard.sprite_count(), 1);

    let child = rt.storyboard.create_group(layer);
    rt.storyboard
        .create_sprite(child, "sb/d.png", OsbOrigin::Centre);
    assert_eq!(rt.storyboard.sprite_count(), 2);
    rt.storyboard.discard(child);
    assert_eq!(rt.storyboard.sprite_count(), 1);
}

#[test]
fn layers_and_indexes() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let rt = Runtime::new(&mut storyboard, &mut context);
    let group_handle = rt.storyboard.layer_handle("Group");
    rt.storyboard.group_mut(group_handle).add_index(4.0);
    rt.storyboard.group_mut(group_handle).add_index(-1.0);
    let group = rt.storyboard.group(group_handle);
    assert_eq!(group.lowest_index(), -1.0);
    assert_eq!(group.highest_index(), 4.0);
    assert_eq!(group.indexes(), &[4.0, -1.0][..]);
    rt.storyboard
        .change_position(group_handle, OsbLayer::Overlay);
    assert_eq!(
        rt.storyboard.group(group_handle).osb_layer(),
        OsbLayer::Overlay
    );
}

#[test]
fn group_transforms_resolve_vector_math_into_children() {
    let (mut storyboard, mut context) = sb(1920.0, 1080.0);
    let rt = Runtime::new(&mut storyboard, &mut context);
    let layer = rt.storyboard.layer_handle("Foreground");
    let group = rt.storyboard.create_group(layer);
    let dot = rt.storyboard.create_sprite_at(
        group,
        "sb/dot.png",
        OsbOrigin::Centre,
        Vec2::new(10.0, 0.0),
    );
    {
        let transform = rt.storyboard.group_mut(group).transform_mut().unwrap();
        transform.move_(
            0.0,
            1000.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(100.0, 0.0),
            OsbEasing::None,
        );
        transform.rotate(
            0.0,
            1000.0,
            0.0,
            std::f64::consts::FRAC_PI_2,
            OsbEasing::None,
        );
        transform.scale(0.0, 1000.0, 1.0, 2.0, OsbEasing::None);
        transform.fade(0.0, 1000.0, 1.0, 0.5, OsbEasing::None);
    }
    let mid = rt.storyboard.sprite_state(dot, 500.0);
    let quarter_turn = std::f64::consts::FRAC_PI_4;
    assert!((mid.position.x - (50.0 + 15.0 * quarter_turn.cos())).abs() < 1e-6);
    assert!((mid.position.y - 15.0 * quarter_turn.sin()).abs() < 1e-6);
    assert!((mid.rotation - quarter_turn).abs() < 1e-6);
    assert!((mid.scale.x - 1.5).abs() < 1e-6);
    assert!((mid.opacity - 0.75).abs() < 1e-6);

    let exported = rt.storyboard.resolved_export_items();
    assert_eq!(exported.len(), 1);
    let ExportItemOwned::Sprite { sprite, .. } = &exported[0] else {
        panic!("expected sprite");
    };
    assert!((sprite.initial_position.x - 10.0).abs() < 1e-6);
    assert!(!sprite.commands().is_empty());
}
