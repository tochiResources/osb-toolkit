use super::*;

#[test]
fn switch_texture_hard_cuts_commands() {
    let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
    sprite.move_x(1500.0, 2000.0, 0.0, 100.0, OsbEasing::None);
    let mut next = sprite.switch_texture(500.0, 0.0, "sb/b.png");
    assert_eq!(
        sprite.active_spans,
        vec![ActiveSpan::new(None, Some(500.0))]
    );
    assert_eq!(next.active_spans, vec![ActiveSpan::new(Some(500.0), None)]);
    // Output applies the spans.
    for piece in [&mut sprite, &mut next] {
        let spans = crate::storyboarding::spans::resolve(&piece.active_spans);
        assert!(piece.split_to(&spans).is_some_and(|rest| rest.is_empty()));
    }
    let ends = |sprite: &OsbSprite| {
        sprite
            .commands()
            .values()
            .flatten()
            .map(|command| (command.start_time, command.end_time))
            .collect::<Vec<_>>()
    };
    assert!(
        ends(&sprite).iter().all(|&(_, end)| end <= 500.0),
        "{:?}",
        ends(&sprite)
    );
    assert!(
        ends(&next).iter().all(|&(start, _)| start >= 500.0),
        "{:?}",
        ends(&next)
    );
    assert_eq!(next.texture_path, "sb/b.png");
    assert!((next.opacity_at(500.0) - 0.5).abs() < 1e-9);
    assert!((sprite.opacity_at(500.0) - 0.5).abs() < 1e-9);
}

fn fades(sprite: &OsbSprite) -> Vec<(f64, f64, f64, f64)> {
    sprite
        .commands()
        .get(&CommandType::Fade)
        .map(|commands| {
            commands
                .iter()
                .map(|c| {
                    (
                        c.start_time,
                        c.end_time,
                        c.start_value.as_scalar(),
                        c.end_value.as_scalar(),
                    )
                })
                .collect()
        })
        .unwrap_or_default()
}

#[test]
fn clip_pins_both_edges_with_fades_holding_the_opacity() {
    // No fade of its own: the span edges are pinned with the initial opacity.
    let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    sprite.move_x(0.0, 2000.0, 0.0, 200.0, OsbEasing::None);
    assert!(sprite.clip_to(Some(500.0), Some(1500.0)));
    assert_eq!(
        fades(&sprite),
        vec![(500.0, 500.0, 1.0, 1.0), (1500.0, 1500.0, 1.0, 1.0)]
    );

    // A fade crossing the in point is split there; the out point, after the
    // last fade, holds the opacity the fade left.
    let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
    sprite.move_x(0.0, 2000.0, 0.0, 200.0, OsbEasing::None);
    assert!(sprite.clip_to(Some(500.0), Some(1500.0)));
    let pinned = fades(&sprite);
    assert_eq!(pinned.first().map(|f| (f.0, f.2)), Some((500.0, 0.5)));
    assert_eq!(pinned.last(), Some(&(1500.0, 1500.0, 1.0, 1.0)));
    let first = sprite.commands().values().flatten().map(|c| c.start_time);
    assert_eq!(first.fold(f64::INFINITY, f64::min), 500.0);
}

#[test]
fn clip_makes_a_command_less_sprite_visible_over_its_span() {
    let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    sprite.initial_opacity = 0.75;
    assert!(sprite.clip_to(Some(100.0), Some(900.0)));
    assert_eq!(
        fades(&sprite),
        vec![(100.0, 100.0, 0.75, 0.75), (900.0, 900.0, 0.75, 0.75)]
    );
    // An open in point leaves a command-less sprite undrawn.
    let mut open = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    assert!(!open.clip_to(None, Some(900.0)));
}

#[test]
fn samples_move_and_fade() {
    let mut sprite = OsbSprite::new("sb/bar.png", OsbOrigin::Centre);
    sprite.move_(
        0.0,
        100.0,
        Vec2::new(0.0, 0.0),
        Vec2::new(100.0, 0.0),
        OsbEasing::None,
    );
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    assert_eq!(sprite.position_at(0.0), Vec2::new(0.0, 0.0));
    assert!((sprite.position_at(50.0).x - 50.0).abs() < 1e-4);
    assert!((sprite.opacity_at(50.0) - 0.5).abs() < 1e-4);
    assert_eq!(sprite.opacity_at(500.0), 1.0);
}

#[test]
fn sample_values_outside_the_command_lifetime() {
    let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    sprite.move_x(0.0, 100.0, 0.0, 100.0, OsbEasing::None);

    assert_eq!(sprite.lifetime_span(), Some((0.0, 100.0)));
    assert!(sprite.is_alive_at(0.0));
    assert!(sprite.is_alive_at(50.0));
    assert!(sprite.is_alive_at(100.0));
    assert!(!sprite.is_alive_at(500.0));
    // Sampling still holds the last value; drawing applies the lifetime.
    assert!((sprite.opacity_at(500.0) - 1.0).abs() < 1e-9);

    // The first alpha command starting at zero starts the lifetime even when
    // a transform starts earlier.
    let mut zero_alpha = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    zero_alpha.move_x(0.0, 500.0, 0.0, 50.0, OsbEasing::None);
    zero_alpha.fade(100.0, 200.0, 0.0, 1.0, OsbEasing::None);
    zero_alpha.fade(200.0, 300.0, 1.0, 0.0, OsbEasing::None);
    assert_eq!(zero_alpha.lifetime_span(), Some((100.0, 500.0)));
    assert!(!zero_alpha.is_alive_at(50.0));

    // A non-zero first alpha leaves the earliest command in charge.
    let mut visible_alpha = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    visible_alpha.move_x(0.0, 500.0, 0.0, 50.0, OsbEasing::None);
    visible_alpha.fade(100.0, 200.0, 1.0, 0.0, OsbEasing::None);
    assert_eq!(visible_alpha.lifetime_span(), Some((0.0, 500.0)));

    // Loop lifetime covers every iteration and excludes triggers.
    let mut looped = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    {
        let group = looped.loop_(0.0, 0.0, 3, OsbLoopType::LoopForever);
        group.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
        group.move_(
            0.0,
            100.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(10.0, 0.0),
            OsbEasing::None,
        );
    }
    assert_eq!(looped.lifetime_span(), Some((0.0, 300.0)));
    assert!(looped.is_alive_at(250.0));
    assert!(!looped.is_alive_at(350.0));
}

#[test]
fn loop_repeats_local_time() {
    let mut sprite = OsbSprite::new("sb/bar.png", OsbOrigin::Centre);
    {
        let loop_group = sprite.loop_(0.0, 200.0, 0, OsbLoopType::LoopForever);
        loop_group.move_(
            0.0,
            100.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(10.0, 0.0),
            OsbEasing::None,
        );
    }
    assert!((sprite.position_at(50.0).x - 5.0).abs() < 1e-4);
    assert!((sprite.position_at(150.0).x - 5.0).abs() < 1e-4);
}

#[test]
fn samples_an_animated_anchor() {
    let mut sprite = OsbSprite::new("sb/bar.png", OsbOrigin::Centre);
    // The initial anchor offset applies until the first command starts.
    sprite.set_anchor(Vec2::new(1.0, 2.0));
    assert_eq!(sprite.anchor_at(0.0), Vec2::new(1.0, 2.0));
    sprite.anchor(
        0.0,
        100.0,
        Vec2::new(0.0, 0.0),
        Vec2::new(10.0, 20.0),
        OsbEasing::None,
    );
    assert_eq!(sprite.anchor_at(0.0), Vec2::new(0.0, 0.0));
    assert!((sprite.anchor_at(50.0).x - 5.0).abs() < 1e-4);
    assert!((sprite.anchor_at(50.0).y - 10.0).abs() < 1e-4);
    assert_eq!(sprite.anchor_at(500.0), Vec2::new(10.0, 20.0));
}

#[test]
fn loop_animates_the_anchor() {
    let mut sprite = OsbSprite::new("sb/bar.png", OsbOrigin::Centre);
    {
        let loop_group = sprite.loop_(0.0, 200.0, 0, OsbLoopType::LoopForever);
        loop_group.anchor(
            0.0,
            100.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(10.0, 0.0),
            OsbEasing::None,
        );
    }
    assert!((sprite.anchor_at(50.0).x - 5.0).abs() < 1e-4);
    assert!((sprite.anchor_at(150.0).x - 5.0).abs() < 1e-4);
}

#[test]
fn clipping_cubic_bezier_preserves_its_motion() {
    use crate::animations::CubicBezierEasing;
    let curve = CubicBezierEasing::new(0.42, 0.0, 0.58, 1.0);
    let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
    sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
    sprite.set_last_cubic_bezier(CommandType::Fade, Some(curve));
    assert!(sprite.clip_to(Some(250.0), Some(750.0)));
    for t in [250.0, 375.0, 500.0, 625.0, 750.0] {
        let expected = curve.apply(t / 1000.0);
        assert!(
            (sprite.opacity_at(t) - expected).abs() < 1e-3,
            "at {t}ms expected {expected}, got {}",
            sprite.opacity_at(t)
        );
    }
    assert_eq!(
        sprite.commands()[&CommandType::Fade]
            .iter()
            .filter(|command| command.cubic_bezier.is_some())
            .count(),
        1
    );
}

#[test]
fn split_texture_swaps_cuts_multiple_spans_and_multiplies_opacity() {
    let mut sprite = OsbSprite::new("sb/base.png", OsbOrigin::Centre);
    sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
    sprite.move_x(0.0, 1000.0, 0.0, 100.0, OsbEasing::None);
    sprite.multiply_opacity(0.5);
    sprite.active_spans = vec![
        ActiveSpan::between(0.0, 300.0),
        ActiveSpan::between(500.0, 900.0),
    ];
    let pieces = sprite.split_texture_swaps(&[
        TextureSwap {
            time: 200.0,
            texture_path: "sb/lod.png".to_string(),
        },
        TextureSwap {
            time: 700.0,
            texture_path: "sb/dof.png".to_string(),
        },
    ]);
    let textures: Vec<&str> = pieces.iter().map(|p| p.texture_path.as_str()).collect();
    assert_eq!(
        textures,
        vec!["sb/base.png", "sb/lod.png", "sb/lod.png", "sb/dof.png"]
    );
    assert!((pieces[0].opacity_at(100.0) - 0.05).abs() < 1e-9);
    assert!((pieces[3].opacity_at(900.0) - 0.45).abs() < 1e-9);
    let spans = |sprite: &OsbSprite| crate::storyboarding::spans::resolve(&sprite.active_spans);
    assert!(spans(&pieces[0]).is_empty());
    let times: Vec<(f64, f64)> = pieces
        .iter()
        .flat_map(|piece| piece.commands().values().flatten())
        .map(|command| (command.start_time, command.end_time))
        .collect();
    assert!(times.iter().any(|&(_, end)| end <= 300.0));
}

/// Loops sample like osu!'s expansion (`CommandLoop`): iterations repeat every
/// `CommandsEndTime - CommandsStartTime`, the first start value applies before
/// the loop and the last end value holds after it.
#[test]
fn loops_sample_like_the_osu_expansion() {
    let mut storyboard = crate::storyboarding::Storyboard::new();
    crate::storyboarding::import::import_osb(
        &mut storyboard,
        "[Events]\nSprite,Background,Centre,\"a.png\",0,0\n L,1000,3\n  F,0,0,100,0.2,0.8\n L,5000,3\n  M,0,500,1500,0,0,100,0\n",
    );
    let sprite = storyboard
        .layers()
        .flat_map(|layer| layer.sprites())
        .next()
        .unwrap()
        .clone();
    let close = |a: f64, b: f64| (a - b).abs() < 1e-6;
    // Fade: iterations at 1000, 1100 and 1200.
    assert!(close(sprite.opacity_at(0.0), 0.2));
    assert!(close(sprite.opacity_at(1050.0), 0.5));
    assert!(close(sprite.opacity_at(1150.0), 0.5));
    assert!(close(sprite.opacity_at(1250.0), 0.5));
    assert!(close(sprite.opacity_at(1301.0), 0.8));
    assert!(close(sprite.opacity_at(5000.0), 0.8));
    // Move: commands span 500..1500, so iterations play at 5500, 6500, 7500.
    assert!(close(sprite.position_at(6000.0).x, 50.0));
    assert!(close(sprite.position_at(7000.0).x, 50.0));
    assert!(close(sprite.position_at(8000.0).x, 50.0));
    assert!(close(sprite.position_at(9000.0).x, 100.0));
    assert!(close(sprite.position_at(10000.0).x, 100.0));
    let group = &sprite.loops()[1];
    assert_eq!(group.iteration_span(), 1000.0);
    assert_eq!(group.end_time, 8500.0);
}
