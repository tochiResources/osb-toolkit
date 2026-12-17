use super::*;

#[test]
fn sampling_uses_recent_commands_not_future_end_times_and_mixes_move_axes() {
    let mut storyboard = Storyboard::new();
    let handle = storyboard.create_sprite(OsbLayer::Foreground, "sb/dot.png", OsbOrigin::Centre);
    let sprite = storyboard.sprite_mut(handle);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    sprite.fade(500.0, 600.0, 1.0, 0.0, OsbEasing::None);
    assert!((sprite.opacity_at(200.0) - 1.0).abs() < 1e-9);

    sprite.move_(
        0.0,
        1000.0,
        Vec2::new(0.0, 0.0),
        Vec2::new(100.0, 100.0),
        OsbEasing::None,
    );
    sprite.move_x(500.0, 1500.0, 100.0, 200.0, OsbEasing::None);
    let position = sprite.position_at(750.0);
    assert!((position.x - 125.0).abs() < 1e-6, "x = {}", position.x);
    assert!((position.y - 75.0).abs() < 1e-6, "y = {}", position.y);

    sprite.scale_vec(
        0.0,
        1000.0,
        Vec2::new(1.0, 1.0),
        Vec2::new(2.0, 2.0),
        OsbEasing::None,
    );
    sprite.scale(500.0, 1500.0, 2.0, 3.0, OsbEasing::None);
    let scale = sprite.scale_at(750.0);
    assert!((scale.x - 2.25).abs() < 1e-6, "scale = {scale:?}");
    assert!((scale.y - 2.25).abs() < 1e-6, "scale = {scale:?}");

    sprite.color(
        0.0,
        1000.0,
        Color4::new(1.0, 0.0, 0.0, 1.0),
        Color4::new(1.0, 0.0, 0.0, 1.0),
        OsbEasing::None,
    );
    sprite.color_hsb(
        500.0,
        1500.0,
        Color4::new(1.0 / 3.0, 1.0, 1.0, 1.0),
        Color4::new(1.0 / 3.0, 1.0, 1.0, 1.0),
        OsbEasing::None,
    );
    let color = sprite.color_at(750.0);
    assert!((color.r - 0.0).abs() < 1e-4, "color = {color:?}");
    assert!((color.g - 1.0).abs() < 1e-4, "color = {color:?}");
    assert!((color.b - 0.0).abs() < 1e-4, "color = {color:?}");
}

#[test]
fn active_loop_commands_beat_future_top_level_commands() {
    let mut sprite = osb_runtime::storyboarding::OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(5000.0, 6000.0, 0.0, 1.0, OsbEasing::None);
    {
        let loop_group = sprite.loop_(
            0.0,
            200.0,
            2,
            osb_runtime::storyboarding::OsbLoopType::LoopOnce,
        );
        loop_group.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    }
    assert!((sprite.opacity_at(50.0) - 0.5).abs() < 1e-4);
    assert!((sprite.opacity_at(150.0) - 0.5).abs() < 1e-4);
}

#[test]
fn parameter_channels_are_subtype_specific_and_active_only() {
    let mut sprite = osb_runtime::storyboarding::OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
    sprite.parameter(
        0.0,
        100.0,
        ParameterType::Additive,
        1.0,
        1.0,
        OsbEasing::None,
    );
    sprite.parameter(
        0.0,
        100.0,
        ParameterType::FlipHorizontal,
        1.0,
        1.0,
        OsbEasing::None,
    );
    assert!(sprite.additive_at(50.0));
    assert!(sprite.flip_h_at(50.0));
    assert!(!sprite.flip_v_at(50.0));
    assert!(!sprite.additive_at(150.0));
    assert!(!sprite.flip_h_at(150.0));

    let mut looped = osb_runtime::storyboarding::OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
    {
        let loop_group = looped.loop_(
            0.0,
            200.0,
            2,
            osb_runtime::storyboarding::OsbLoopType::LoopOnce,
        );
        loop_group
            .commands_mut()
            .entry(CommandType::Parameter)
            .or_default()
            .push(Command::new(
                0.0,
                100.0,
                OsbEasing::None,
                CommandValue::Parameter(ParameterTypeValue::FlipVertical(1.0)),
                CommandValue::Parameter(ParameterTypeValue::FlipVertical(1.0)),
            ));
    }
    assert!(looped.flip_v_at(50.0));
    assert!(looped.flip_v_at(150.0));
}

#[test]
fn merge_helpers_preserve_easing_and_parameter_subtypes() {
    let eased = vec![
        (
            CommandType::Fade,
            Command::new(
                0.0,
                100.0,
                OsbEasing::OutQuad,
                CommandValue::Scalar(0.0),
                CommandValue::Scalar(1.0),
            ),
        ),
        (
            CommandType::Fade,
            Command::new(
                100.0,
                200.0,
                OsbEasing::OutQuad,
                CommandValue::Scalar(1.0),
                CommandValue::Scalar(0.0),
            ),
        ),
    ];
    assert_eq!(merge_commands(&eased, 0.0).len(), 2);
    assert_eq!(helper_merge_commands(&eased, 0.0).len(), 2);

    let linear = vec![
        (
            CommandType::Fade,
            Command::new(
                0.0,
                100.0,
                OsbEasing::None,
                CommandValue::Scalar(0.0),
                CommandValue::Scalar(1.0),
            ),
        ),
        (
            CommandType::Fade,
            Command::new(
                100.0,
                200.0,
                OsbEasing::None,
                CommandValue::Scalar(1.0),
                CommandValue::Scalar(0.0),
            ),
        ),
    ];
    assert_eq!(merge_commands(&linear, 0.0).len(), 1);

    let different_parameters = vec![
        (
            CommandType::Parameter,
            Command::new(
                0.0,
                100.0,
                OsbEasing::None,
                CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
                CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
            ),
        ),
        (
            CommandType::Parameter,
            Command::new(
                100.0,
                200.0,
                OsbEasing::None,
                CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(1.0)),
                CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(1.0)),
            ),
        ),
    ];
    assert_eq!(merge_commands(&different_parameters, 0.0).len(), 2);
    assert_eq!(helper_merge_commands(&different_parameters, 0.0).len(), 2);
}

#[test]
fn command_channel_transform_keeps_parameter_subtypes_on_both_endpoints() {
    let commands = vec![
        (
            CommandType::Parameter,
            Command::new(
                0.0,
                100.0,
                OsbEasing::None,
                CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
                CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
            ),
        ),
        (
            CommandType::Parameter,
            Command::new(
                100.0,
                200.0,
                OsbEasing::None,
                CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(1.0)),
                CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(1.0)),
            ),
        ),
    ];
    let channel = command_channel(&commands, CommandType::Parameter).unwrap();
    let transformed = apply_command_channel(&commands, CommandType::Parameter, &channel.scale(2.0));
    assert_eq!(transformed.len(), 2);
    assert_eq!(
        transformed[0].1.start_value,
        CommandValue::Parameter(ParameterTypeValue::Additive(2.0))
    );
    assert_eq!(
        transformed[0].1.end_value,
        CommandValue::Parameter(ParameterTypeValue::Additive(2.0))
    );
    assert_eq!(
        transformed[1].1.start_value,
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(2.0))
    );
    assert_eq!(
        transformed[1].1.end_value,
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(2.0))
    );
}

#[test]
fn optimize_storyboard_merge_adjacent_skips_eased_commands() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::OutQuad);
    sprite.fade(100.0, 200.0, 1.0, 0.0, OsbEasing::OutQuad);
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            merge_adjacent: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.merged, 0);
    assert_eq!(
        storyboard.layer("Foreground").sprites()[0]
            .commands()
            .get(&CommandType::Fade)
            .unwrap()
            .len(),
        2
    );
}

#[test]
fn export_osb_converts_hsb_colors_to_rgb() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.color_hsb(
        0.0,
        100.0,
        Color4::new(1.0 / 3.0, 1.0, 1.0, 1.0),
        Color4::new(0.0, 1.0, 1.0, 1.0),
        OsbEasing::None,
    );
    let text = export_osb(&storyboard);
    assert!(
        text.contains("C,0,0,100,0,255,0,255,0,0"),
        "exported text:\n{text}"
    );
}
