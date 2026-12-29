use super::*;
use crate::math::Vec2;
use crate::storyboarding::ActiveSpan;

#[test]
fn several_spans_cut_one_sprite_into_pieces() {
    let mut storyboard = Storyboard::new();
    let layer = storyboard.layer("Foreground");
    let sprite = layer.create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.active_spans = vec![
        ActiveSpan::between(600.0, 800.0),
        ActiveSpan::new(None, Some(200.0)),
    ];
    sprite.move_x(0.0, 1000.0, 0.0, 1000.0, OsbEasing::None);
    layer.create_sprite("sb/after.png", OsbOrigin::Centre).fade(
        0.0,
        100.0,
        0.0,
        1.0,
        OsbEasing::None,
    );
    storyboard.apply_in_out_points();
    let layer = storyboard.layer("Foreground");
    let spans: Vec<(String, f64, f64)> = layer
        .sprites_in_draw_order()
        .map(|sprite| {
            let (start, end) = sprite.command_time_span().unwrap();
            (sprite.texture_path.clone(), start, end)
        })
        .collect();
    assert_eq!(
        spans,
        vec![
            ("sb/dot.png".to_string(), 0.0, 200.0),
            ("sb/dot.png".to_string(), 600.0, 800.0),
            ("sb/after.png".to_string(), 0.0, 100.0),
        ]
    );
    assert!(!storyboard.has_active_spans());
}

#[test]
fn layer_and_sprite_points_clip_like_a_texture_switch() {
    let mut storyboard = Storyboard::new();
    let layer = storyboard.layer("Foreground");
    layer.active_spans = vec![ActiveSpan::new(Some(100.0), None)];
    layer.create_sample("hit.wav", 50.0, 100.0);
    layer.create_sample("hit.wav", 150.0, 100.0);
    let sprite = layer.create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.active_spans = vec![ActiveSpan::new(None, Some(300.0))];
    sprite.move_(
        0.0,
        200.0,
        Vec2::ZERO,
        Vec2::new(200.0, 0.0),
        OsbEasing::None,
    );
    sprite.fade(0.0, 50.0, 0.0, 1.0, OsbEasing::None);
    storyboard.apply_in_out_points();
    let layer = storyboard.layer("Foreground");
    let samples: Vec<bool> = layer
        .samples()
        .iter()
        .map(|sample| sample.exclude)
        .collect();
    assert_eq!(samples, vec![true, false]);
    let sprite = &layer.sprites()[0];
    let moves = &sprite.commands()[&CommandType::Move];
    assert_eq!(moves[0].start_time, 100.0);
    assert_eq!(moves[0].start_value.as_vec2(), Vec2::new(100.0, 0.0));
    // The fade ended before the in point: its state is held there, and the
    // sprite is kept active until the out point.
    let fades = &sprite.commands()[&CommandType::Fade];
    assert_eq!(fades.first().unwrap().start_time, 100.0);
    assert_eq!(fades.last().unwrap().end_time, 300.0);
}
