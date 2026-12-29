use serde::Serialize;

use crate::animations::sampling::{is_uniform, position_axes, PositionAxes};
use crate::animations::{Keyframe, KeyframedValue, OsbEasing};
use crate::math::{Color4, Vec2};

/// The kind of a baked 2D command (`.osb` letters plus additive).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize)]
#[serde(rename_all = "camelCase")]
pub enum CommandKind {
    Move,
    MoveX,
    MoveY,
    Scale,
    ScaleVec,
    Rotate,
    Fade,
    Color,
    Additive,
    /// A horizontal flip (`P,H,1`), emitted for mirrored mesh faces.
    FlipH,
}

/// A command's endpoint value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize)]
#[serde(rename_all = "camelCase", tag = "kind", content = "value")]
pub enum BakedValue {
    Scalar(f64),
    Vector2(Vec2),
    Color(Color4),
}

/// A command span produced by the bake; consecutive reduced keyframes become one
/// span each, eased by the first keyframe's easing.
#[derive(Debug, Clone, Copy, PartialEq, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct BakedCommand {
    pub kind: CommandKind,
    pub start_time: f64,
    pub end_time: f64,
    pub start: BakedValue,
    pub end: BakedValue,
    /// The span's easing (`None` is linear).
    pub easing: OsbEasing,
}

fn spans<T: Copy>(
    kind: CommandKind,
    keyframes: &[Keyframe<T>],
    wrap: impl Fn(T) -> BakedValue,
) -> Vec<BakedCommand> {
    match keyframes {
        [] => Vec::new(),
        [only] => vec![BakedCommand {
            kind,
            start_time: only.time,
            end_time: only.time,
            start: wrap(only.value),
            end: wrap(only.value),
            easing: OsbEasing::None,
        }],
        _ => keyframes
            .windows(2)
            .map(|pair| BakedCommand {
                kind,
                start_time: pair[0].time,
                end_time: pair[1].time,
                start: wrap(pair[0].value),
                end: wrap(pair[1].value),
                easing: pair[0].easing,
            })
            .collect(),
    }
}

/// A position channel as `move` spans, or as `moveX`/`moveY` spans plus one
/// instant command holding the constant axis.
pub(crate) fn position_spans(value: &KeyframedValue<Vec2>) -> Vec<BakedCommand> {
    let keyframes = value.keyframes();
    let Some(first) = keyframes.first() else {
        return Vec::new();
    };
    let axis = |kind: CommandKind, pick: fn(Vec2) -> f64, held: f64, held_kind: CommandKind| {
        let mut out = spans(
            kind,
            &keyframes
                .iter()
                .map(|key| Keyframe {
                    time: key.time,
                    value: pick(key.value),
                    easing: key.easing,
                })
                .collect::<Vec<_>>(),
            BakedValue::Scalar,
        );
        out.push(BakedCommand {
            kind: held_kind,
            start_time: first.time,
            end_time: first.time,
            start: BakedValue::Scalar(held),
            end: BakedValue::Scalar(held),
            easing: OsbEasing::None,
        });
        out
    };
    match position_axes(value) {
        PositionAxes::X => axis(
            CommandKind::MoveX,
            |v| v.x,
            first.value.y,
            CommandKind::MoveY,
        ),
        PositionAxes::Y => axis(
            CommandKind::MoveY,
            |v| v.y,
            first.value.x,
            CommandKind::MoveX,
        ),
        PositionAxes::Both => spans(CommandKind::Move, keyframes, BakedValue::Vector2),
    }
}

/// A scale channel as `scale` spans when uniform, else `scaleVec` spans.
pub(crate) fn scale_spans(value: &KeyframedValue<Vec2>) -> Vec<BakedCommand> {
    if is_uniform(value) {
        let keys: Vec<Keyframe<f64>> = value
            .keyframes()
            .iter()
            .map(|key| Keyframe {
                time: key.time,
                value: key.value.x,
                easing: key.easing,
            })
            .collect();
        spans(CommandKind::Scale, &keys, BakedValue::Scalar)
    } else {
        spans(
            CommandKind::ScaleVec,
            value.keyframes(),
            BakedValue::Vector2,
        )
    }
}

pub(crate) fn spans_1d(kind: CommandKind, value: &KeyframedValue<f64>) -> Vec<BakedCommand> {
    spans(kind, value.keyframes(), BakedValue::Scalar)
}

pub(crate) fn spans_color(value: &KeyframedValue<Color4>) -> Vec<BakedCommand> {
    spans(CommandKind::Color, value.keyframes(), BakedValue::Color)
}
