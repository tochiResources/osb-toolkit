#[allow(unused_imports)]
use super::*;

// -- command conversion -----------------------------------------------------

pub(super) fn parse_kind(name: &str) -> Option<CommandType> {
    Some(match name {
        "move" => CommandType::Move,
        "moveX" => CommandType::MoveX,
        "moveY" => CommandType::MoveY,
        "scale" => CommandType::Scale,
        "scaleVec" => CommandType::ScaleVec,
        "rotate" => CommandType::Rotate,
        "fade" => CommandType::Fade,
        "color" => CommandType::Color,
        "colorHsb" => CommandType::ColorHsb,
        "parameter" => CommandType::Parameter,
        "anchor" => CommandType::Anchor,
        _ => return None,
    })
}

pub(super) fn kind_field(input: &Value) -> Option<CommandType> {
    input
        .get("kind")
        .and_then(Value::as_str)
        .and_then(parse_kind)
}

pub(super) fn api_kind(kind: StoryboardCommandKind) -> CommandType {
    match kind {
        StoryboardCommandKind::Move => CommandType::Move,
        StoryboardCommandKind::MoveX => CommandType::MoveX,
        StoryboardCommandKind::MoveY => CommandType::MoveY,
        StoryboardCommandKind::Scale => CommandType::Scale,
        StoryboardCommandKind::ScaleVec => CommandType::ScaleVec,
        StoryboardCommandKind::Rotate => CommandType::Rotate,
        StoryboardCommandKind::Fade => CommandType::Fade,
        StoryboardCommandKind::Color => CommandType::Color,
        StoryboardCommandKind::ColorHsb => CommandType::ColorHsb,
        StoryboardCommandKind::Parameter => CommandType::Parameter,
        StoryboardCommandKind::Anchor => CommandType::Anchor,
    }
}

pub(super) fn api_value_to_runtime(value: &ApiCommandValue) -> CommandValue {
    match value {
        ApiCommandValue::Scalar(v) => CommandValue::Scalar(*v),
        ApiCommandValue::Vector2(v) => CommandValue::Vector2(Vec2::new(v.x, v.y)),
        ApiCommandValue::Color(c) => {
            CommandValue::Color(osb_runtime::math::Color4::new(c.r, c.g, c.b, c.a))
        }
        ApiCommandValue::Parameter(p) => CommandValue::Parameter(match p {
            osb_api::storyboard::ParameterValue::FlipHorizontal(v) => {
                ParameterTypeValue::FlipHorizontal(*v)
            }
            osb_api::storyboard::ParameterValue::FlipVertical(v) => {
                ParameterTypeValue::FlipVertical(*v)
            }
            osb_api::storyboard::ParameterValue::Additive(v) => ParameterTypeValue::Additive(*v),
        }),
        ApiCommandValue::None => CommandValue::None,
    }
}

pub(super) fn command_to_api(kind: CommandType, command: Command) -> StoryboardCommand {
    StoryboardCommand {
        kind: kind.into(),
        start_time: command.start_time,
        end_time: command.end_time,
        easing: match command.cubic_bezier {
            Some(curve) => osb_api::EasingValue::CubicBezier(curve),
            None if (command.easing_intensity - 1.0).abs() > f64::EPSILON => {
                osb_api::EasingValue::Easing(osb_api::Easing::with_intensity(
                    command.easing,
                    command.easing_intensity,
                ))
            }
            None => osb_api::EasingValue::OsbEasing(command.easing),
        },
        start: command.start_value.into(),
        end: command.end_value.into(),
    }
}

pub(super) fn parse_commands(input: &Value) -> Result<Vec<sb::KindedCommand>, String> {
    let list = input
        .get("commands")
        .and_then(Value::as_array)
        .ok_or_else(|| "this helper needs a `commands` array".to_string())?;
    parse_command_list(list)
}

pub(super) fn parse_command_list(list: &[Value]) -> Result<Vec<sb::KindedCommand>, String> {
    let mut out = Vec::with_capacity(list.len());
    for entry in list {
        let command: StoryboardCommand = serde_json::from_value(entry.clone())
            .map_err(|error| format!("invalid command: {error}"))?;
        let (easing, easing_intensity, cubic_bezier) = command.easing.to_runtime();
        out.push((
            api_kind(command.kind),
            Command {
                start_time: command.start_time,
                end_time: command.end_time,
                easing,
                easing_intensity,
                cubic_bezier,
                start_value: api_value_to_runtime(&command.start),
                end_value: api_value_to_runtime(&command.end),
            },
        ));
    }
    Ok(out)
}

pub(super) fn commands_json(commands: &[sb::KindedCommand]) -> Value {
    Value::Array(
        commands
            .iter()
            .map(|(kind, command)| {
                serde_json::to_value(command_to_api(*kind, *command)).unwrap_or(Value::Null)
            })
            .collect(),
    )
}

// -- command dispatch -------------------------------------------------------

pub(super) fn dispatch_command(name: &str, input: &Value) -> Result<Value, String> {
    let commands = parse_commands(input)?;
    Ok(match name {
        "selectCommands" => commands_json(&sb::select_commands(
            &commands,
            kind_field(input),
            opt_number(input, "start"),
            opt_number(input, "end"),
        )),
        "shiftCommands" => {
            let mut shifted = commands.clone();
            sb::shift_commands(&mut shifted, number(input, "delta", 0.0));
            commands_json(&shifted)
        }
        "scaleCommands" => {
            let mut scaled = commands.clone();
            sb::scale_time_commands(
                &mut scaled,
                number(input, "factor", 1.0),
                number(input, "anchor", 0.0),
            );
            commands_json(&scaled)
        }
        "reverseCommands" => commands_json(&sb::reverse_commands(
            &commands,
            number(input, "start", 0.0),
            number(input, "end", 0.0),
        )),
        "mergeCommands" => commands_json(&sb::merge_commands(
            &commands,
            number(input, "tolerance", 0.0),
        )),
        "splitCommands" => commands_json(&sb::split_commands(&commands, number(input, "at", 0.0))),
        "flattenCommands" => commands_json(&sb::flatten_commands(
            &commands,
            kind_field(input),
            flatten_mode(input),
        )),
        "randomizeCommands" => {
            let seed = input.get("seed").and_then(Value::as_u64).unwrap_or(0);
            commands_json(&sb::randomize_commands(
                &commands,
                number(input, "min", -1.0),
                number(input, "max", 1.0),
                seed,
            ))
        }
        "filterCommands" | "removeCommands" => {
            let kind = kind_field(input);
            let start = opt_number(input, "start");
            let end = opt_number(input, "end");
            let matches = |(command_kind, command): &sb::KindedCommand| {
                let kind_matches = kind.map(|k| k == *command_kind).unwrap_or(true);
                let after_start = start.map(|s| command.start_time >= s).unwrap_or(true);
                let before_end = end.map(|e| command.end_time <= e).unwrap_or(true);
                kind_matches && after_start && before_end
            };
            if name == "filterCommands" {
                commands_json(&sb::filter_commands(&commands, matches))
            } else {
                commands_json(&sb::remove_commands(&commands, matches))
            }
        }
        "mapCommands" => commands_json(&sb::transform_command_values(
            &commands,
            number(input, "valueScale", 1.0),
            number(input, "valueOffset", 0.0),
        )),
        "duplicateCommands" => commands_json(&sb::duplicate_commands(
            &commands,
            number(input, "offset", 0.0),
            usize_field(input, "count", 1),
        )),
        "alignCommands" => commands_json(&sb::align_commands(
            &commands,
            number(input, "beat", 500.0),
            number(input, "offset", 0.0),
            usize_field(input, "subdivision", 1) as u32,
            number(input, "valueStep", 0.0),
        )),
        "quantizeCommands" => commands_json(&sb::quantize_commands(
            &commands,
            number(input, "timeStep", 0.0),
            number(input, "valueStep", 0.0),
        )),
        "setEasing" => commands_json(&sb::set_easing(&commands, crate::json::easing(input))),
        "applyEasing" => {
            let kind = kind_field(input).ok_or_else(|| "applyEasing needs a `kind`".to_string())?;
            let result = sb::retime_easing(
                &commands,
                kind,
                crate::json::easing(input),
                usize_field(input, "samples", 8),
            )
            .ok_or_else(|| "no commands of that kind, or not a numeric channel".to_string())?;
            commands_json(&result)
        }
        "applyBezier" => {
            let kind = kind_field(input).ok_or_else(|| "applyBezier needs a `kind`".to_string())?;
            let result = sb::retime_bezier(
                &commands,
                kind,
                number(input, "x1", 0.0),
                number(input, "y1", 0.0),
                number(input, "x2", 1.0),
                number(input, "y2", 1.0),
                usize_field(input, "samples", 8),
            )
            .ok_or_else(|| "no commands of that kind, or not a numeric channel".to_string())?;
            commands_json(&result)
        }
        other => return Err(format!("unknown command helper: {other}")),
    })
}

// -- easing dispatch --------------------------------------------------------

pub(super) fn easing_field(input: &Value, key: &str) -> OsbEasing {
    crate::json::enum_field::<osb_api::OsbEasing>(input, key).unwrap_or(OsbEasing::None)
}

pub(super) fn dispatch_easing(name: &str, input: &Value) -> Result<Value, String> {
    let easing = easing_field(input, "easing");
    let t = number(input, "t", 0.0);
    Ok(match name {
        "stretchEasing" => json!(easing_ops::stretch_easing(
            easing,
            t,
            number(input, "from", 0.0),
            number(input, "to", 1.0)
        )),
        "amplifyEasing" => json!(easing_ops::amplify_easing(
            easing,
            t,
            number(input, "amount", 2.0)
        )),
        "reverseEasing" => json!(easing_ops::reverse_easing(easing, t)),
        "mirrorEasing" => json!(easing_ops::mirror_easing(easing, t)),
        "pingPongEasing" => json!(easing_ops::ping_pong_easing(easing, t)),
        "repeatEasing" => json!(easing_ops::repeat_easing(
            easing,
            t,
            usize_field(input, "count", 2)
        )),
        "composeEasing" => json!(easing_ops::compose_easing(
            easing_field(input, "outer"),
            easing_field(input, "inner"),
            t
        )),
        "blendEasing" => json!(easing_ops::blend_easing(
            easing_field(input, "a"),
            easing_field(input, "b"),
            t,
            number(input, "amount", 0.5)
        )),
        "bezierValue" => json!(easing_ops::bezier_easing(
            number(input, "x1", 0.0),
            number(input, "y1", 0.0),
            number(input, "x2", 1.0),
            number(input, "y2", 1.0),
            t
        )),
        "amplifyBezier" => json!(easing_ops::amplify_bezier(
            number(input, "x1", 0.0),
            number(input, "y1", 0.0),
            number(input, "x2", 1.0),
            number(input, "y2", 1.0),
            t,
            number(input, "amount", 2.0)
        )),
        "sampleEasing" => Value::Array(
            easing_ops::sample_easing(easing, usize_field(input, "count", 8))
                .into_iter()
                .map(|value| json!(value))
                .collect(),
        ),
        "sampleBezier" => Value::Array(
            easing_ops::sample_bezier(
                number(input, "x1", 0.0),
                number(input, "y1", 0.0),
                number(input, "x2", 1.0),
                number(input, "y2", 1.0),
                usize_field(input, "count", 8),
            )
            .into_iter()
            .map(|value| json!(value))
            .collect(),
        ),
        "staggerEasing" => json!(easing_ops::stagger_easing(
            usize_field(input, "index", 0),
            number(input, "step", 0.0)
        )),
        "remapEasing" => {
            let segments: Vec<easing_ops::EasingSegment> = input
                .get("segments")
                .and_then(Value::as_array)
                .map(|list| {
                    list.iter()
                        .map(|segment| easing_ops::EasingSegment {
                            start: number(segment, "start", 0.0),
                            end: number(segment, "end", 1.0),
                            from: number(segment, "from", 0.0),
                            to: number(segment, "to", 1.0),
                            easing: easing_field(segment, "easing"),
                        })
                        .collect()
                })
                .unwrap_or_default();
            json!(easing_ops::remap_easing(&segments, t))
        }
        other => return Err(format!("unknown easing helper: {other}")),
    })
}
