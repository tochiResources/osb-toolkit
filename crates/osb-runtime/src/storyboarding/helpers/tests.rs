use super::*;

fn fade(start: f64, end: f64, a: f64, b: f64) -> KindedCommand {
    (
        CommandType::Fade,
        Command::new(
            start,
            end,
            OsbEasing::None,
            CommandValue::Scalar(a),
            CommandValue::Scalar(b),
        ),
    )
}

#[test]
fn select_filters_by_time_and_kind() {
    let commands = vec![
        fade(0.0, 100.0, 0.0, 1.0),
        fade(200.0, 300.0, 1.0, 0.0),
        (
            CommandType::Move,
            Command::new(
                0.0,
                100.0,
                OsbEasing::None,
                CommandValue::Vector2(Vec2::ZERO),
                CommandValue::Vector2(Vec2::ONE),
            ),
        ),
    ];
    let selected = select_commands(&commands, Some(CommandType::Fade), Some(150.0), None);
    assert_eq!(selected.len(), 1);
    assert_eq!(selected[0].1.start_time, 200.0);
    let moves = select_commands(&commands, Some(CommandType::Move), None, None);
    assert_eq!(moves.len(), 1);
}

#[test]
fn shift_and_scale_time() {
    let mut commands = vec![fade(100.0, 200.0, 0.0, 1.0)];
    shift_commands(&mut commands, 50.0);
    assert_eq!(commands[0].1.start_time, 150.0);
    scale_time_commands(&mut commands, 2.0, 0.0);
    assert_eq!(commands[0].1.start_time, 300.0);
    assert_eq!(commands[0].1.end_time, 500.0);
}

#[test]
fn reverse_mirrors_times_and_swaps_values() {
    let commands = vec![fade(0.0, 100.0, 0.0, 1.0)];
    let reversed = reverse_commands(&commands, 0.0, 100.0);
    assert_eq!(reversed[0].1.start_time, 0.0);
    assert_eq!(reversed[0].1.end_time, 100.0);
    assert_eq!(reversed[0].1.start_value, CommandValue::Scalar(1.0));
}

#[test]
fn merge_joins_continuous_spans() {
    let commands = vec![fade(0.0, 100.0, 0.0, 1.0), fade(100.0, 200.0, 1.0, 0.0)];
    let merged = merge_commands(&commands, 0.0);
    assert_eq!(merged.len(), 1);
    assert_eq!(merged[0].1.end_time, 200.0);
}

#[test]
fn merge_ignores_different_kinds() {
    let commands = vec![
        fade(0.0, 100.0, 0.0, 1.0),
        (
            CommandType::Move,
            Command::new(
                100.0,
                200.0,
                OsbEasing::None,
                CommandValue::Scalar(1.0),
                CommandValue::Scalar(0.0),
            ),
        ),
    ];
    let merged = merge_commands(&commands, 0.0);
    assert_eq!(merged.len(), 2);
}

#[test]
fn split_breaks_a_span_at_a_time() {
    let commands = vec![fade(0.0, 100.0, 0.0, 1.0)];
    let split = split_commands(&commands, 50.0);
    assert_eq!(split.len(), 2);
    assert_eq!(split[0].1.end_value, CommandValue::Scalar(0.5));
    assert_eq!(split[1].1.start_value, CommandValue::Scalar(0.5));
}

#[test]
fn flatten_collapses_to_a_constant() {
    let commands = vec![fade(0.0, 100.0, 0.0, 1.0), fade(100.0, 200.0, 1.0, 0.0)];
    let flattened = flatten_commands(&commands, Some(CommandType::Fade), FlattenMode::Last);
    assert_eq!(flattened.len(), 1);
    assert_eq!(flattened[0].1.start_value, CommandValue::Scalar(0.0));
    assert_eq!(flattened[0].1.start_time, 0.0);
    assert_eq!(flattened[0].1.end_time, 200.0);
}

#[test]
fn randomize_is_seeded() {
    let commands = vec![fade(0.0, 100.0, 0.0, 0.0)];
    let a = randomize_commands(&commands, -1.0, 1.0, 42);
    let b = randomize_commands(&commands, -1.0, 1.0, 42);
    assert_eq!(a, b);
}

#[test]
fn duplicate_offsets_each_copy() {
    let commands = vec![fade(0.0, 100.0, 0.0, 1.0)];
    let copies = duplicate_commands(&commands, 100.0, 3);
    assert_eq!(copies.len(), 3);
    assert_eq!(copies[2].1.start_time, 200.0);
}

#[test]
fn align_and_quantize() {
    let commands = vec![fade(10.0, 130.0, 0.3, 0.7)];
    let aligned = align_commands(&commands, 100.0, 0.0, 2, 0.0);
    assert_eq!(aligned[0].1.start_time, 0.0);
    assert_eq!(aligned[0].1.end_time, 150.0);
    let quantized = quantize_commands(&commands, 50.0, 0.5);
    assert_eq!(quantized[0].1.start_value, CommandValue::Scalar(0.5));
}

#[test]
fn map_transform_and_filter() {
    let commands = vec![fade(0.0, 100.0, 0.0, 1.0), fade(200.0, 300.0, 1.0, 0.0)];
    let scaled = transform_command_values(&commands, 2.0, 0.5);
    assert_eq!(scaled[0].1.start_value, CommandValue::Scalar(0.5));
    assert_eq!(scaled[0].1.end_value, CommandValue::Scalar(2.5));
    let filtered = filter_commands(&commands, |(_, command)| command.start_time < 100.0);
    assert_eq!(filtered.len(), 1);
    let removed = remove_commands(&commands, |(_, command)| command.start_time < 100.0);
    assert_eq!(removed.len(), 1);
    assert_eq!(removed[0].1.start_time, 200.0);
    let mapped = map_commands(&commands, |(kind, command)| {
        (
            *kind,
            Command {
                start_time: command.start_time + 1.0,
                ..*command
            },
        )
    });
    assert_eq!(mapped[0].1.start_time, 1.0);
}

fn color_command(start: f64, end: f64, a: Color4, b: Color4) -> KindedCommand {
    (
        CommandType::Color,
        Command::new(
            start,
            end,
            OsbEasing::None,
            CommandValue::Color(a),
            CommandValue::Color(b),
        ),
    )
}

#[test]
fn color_command_channels_bridge_like_vectors() {
    let commands = vec![color_command(
        0.0,
        100.0,
        Color4::new(0.0, 0.0, 0.0, 1.0),
        Color4::new(1.0, 0.5, 0.25, 1.0),
    )];
    let channel = command_channel(&commands, CommandType::Color).unwrap();
    assert_eq!(channel.component_count(), 4);
    // Scaling the color doubles every component.
    let scaled = channel.scale(2.0);
    let rebuilt = apply_command_channel(&commands, CommandType::Color, &scaled);
    assert_eq!(rebuilt.len(), 1);
    assert_eq!(
        rebuilt[0].1.end_value,
        CommandValue::Color(Color4::new(2.0, 1.0, 0.5, 2.0))
    );
}

#[test]
fn parameter_command_channels_keep_their_subkind() {
    let commands = vec![(
        CommandType::Parameter,
        Command::new(
            0.0,
            100.0,
            OsbEasing::None,
            CommandValue::Parameter(ParameterTypeValue::Additive(0.0)),
            CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
        ),
    )];
    let channel = command_channel(&commands, CommandType::Parameter).unwrap();
    assert_eq!(channel.component_count(), 1);
    let rebuilt = apply_command_channel(&commands, CommandType::Parameter, &channel.scale(2.0));
    assert_eq!(
        rebuilt[0].1.end_value,
        CommandValue::Parameter(ParameterTypeValue::Additive(2.0))
    );
}

#[test]
fn flatten_mean_is_component_wise_for_colors() {
    let commands = vec![
        color_command(
            0.0,
            100.0,
            Color4::new(0.0, 0.0, 0.0, 1.0),
            Color4::new(0.0, 0.0, 0.0, 1.0),
        ),
        color_command(
            100.0,
            200.0,
            Color4::new(1.0, 0.5, 0.0, 1.0),
            Color4::new(1.0, 0.5, 0.0, 1.0),
        ),
    ];
    let flattened = flatten_commands(&commands, Some(CommandType::Color), FlattenMode::Mean);
    assert_eq!(
        flattened[0].1.start_value,
        CommandValue::Color(Color4::new(0.5, 0.25, 0.0, 1.0))
    );
}

#[test]
fn command_channel_round_trips_per_segment_easing() {
    let commands = vec![(
        CommandType::Fade,
        Command::new(
            0.0,
            100.0,
            OsbEasing::InQuad,
            CommandValue::Scalar(0.0),
            CommandValue::Scalar(1.0),
        ),
    )];
    let channel = command_channel(&commands, CommandType::Fade).unwrap();
    // The channel's first segment carries the command's easing.
    assert_eq!(
        channel
            .component(crate::animations::keyframes::Axis::X)
            .unwrap()
            .easing_at(50.0),
        OsbEasing::InQuad
    );
    // Writing the channel back preserves it.
    let rebuilt = apply_command_channel(&commands, CommandType::Fade, &channel);
    assert_eq!(rebuilt[0].1.easing, OsbEasing::InQuad);

    // A value transform keeps the easing (no `apply_command_channel_eased` needed).
    let scaled = channel.scale(2.0);
    let rebuilt = apply_command_channel(&commands, CommandType::Fade, &scaled);
    assert_eq!(rebuilt[0].1.easing, OsbEasing::InQuad);
    assert_eq!(rebuilt[0].1.end_value, CommandValue::Scalar(2.0));
}
