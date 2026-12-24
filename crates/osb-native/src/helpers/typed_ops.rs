//! Typed binary dispatch for helper operations whose request models have
//! dedicated `*Request` structs (Easing and Origin helper families).

use super::*;
use osb_api::helper::{
    EasingAmplifyBezierRequest, EasingAmplifyEasingRequest, EasingBezierValueRequest,
    EasingBlendEasingRequest, EasingComposeEasingRequest, EasingMirrorEasingRequest,
    EasingPingPongEasingRequest, EasingRemapEasingRequest, EasingRepeatEasingRequest,
    EasingReverseEasingRequest, EasingSampleBezierRequest, EasingSampleEasingRequest,
    EasingStaggerEasingRequest, EasingStretchEasingRequest, NumberListResult,
    OriginGetOriginVectorRequest, OriginInScreenBoundsRequest, OriginResolveAnchor3dRequest,
    OriginResolveAnchorRequest, Vector2Result, Vector3Result,
};
use osb_api::{BoolResult, EasingResult};

pub(crate) fn easing_stretch_typed(request: EasingStretchEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::stretch_easing(request.easing, request.t, request.from, request.to),
    })
}

pub(crate) fn easing_amplify_typed(request: EasingAmplifyEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::amplify_easing(request.easing, request.t, request.amount),
    })
}

pub(crate) fn easing_reverse_typed(request: EasingReverseEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::reverse_easing(request.easing, request.t),
    })
}

pub(crate) fn easing_mirror_typed(request: EasingMirrorEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::mirror_easing(request.easing, request.t),
    })
}

pub(crate) fn easing_ping_pong_typed(request: EasingPingPongEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::ping_pong_easing(request.easing, request.t),
    })
}

pub(crate) fn easing_repeat_typed(request: EasingRepeatEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::repeat_easing(request.easing, request.t, request.count.unwrap_or(2)),
    })
}

pub(crate) fn easing_compose_typed(request: EasingComposeEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::compose_easing(request.outer, request.inner, request.t),
    })
}

pub(crate) fn easing_blend_typed(request: EasingBlendEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::blend_easing(
            request.a,
            request.b,
            request.t,
            request.amount.unwrap_or(0.5),
        ),
    })
}

pub(crate) fn easing_bezier_value_typed(request: EasingBezierValueRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::bezier_easing(
            request.x1,
            request.y1,
            request.x2,
            request.y2,
            request.t,
        ),
    })
}

pub(crate) fn easing_amplify_bezier_typed(request: EasingAmplifyBezierRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::amplify_bezier(
            request.x1,
            request.y1,
            request.x2,
            request.y2,
            request.t,
            request.amount.unwrap_or(2.0),
        ),
    })
}

pub(crate) fn easing_sample_typed(request: EasingSampleEasingRequest) -> String {
    to_json(&NumberListResult {
        value: easing_ops::sample_easing(request.easing, request.count.unwrap_or(8)),
    })
}

pub(crate) fn easing_sample_bezier_typed(request: EasingSampleBezierRequest) -> String {
    to_json(&NumberListResult {
        value: easing_ops::sample_bezier(
            request.x1,
            request.y1,
            request.x2,
            request.y2,
            request.count.unwrap_or(8),
        ),
    })
}

pub(crate) fn easing_stagger_typed(request: EasingStaggerEasingRequest) -> String {
    to_json(&EasingResult {
        value: easing_ops::stagger_easing(request.index, request.step),
    })
}

pub(crate) fn easing_remap_typed(request: EasingRemapEasingRequest) -> String {
    let segments: Vec<easing_ops::EasingSegment> = request
        .segments
        .into_iter()
        .map(|segment| easing_ops::EasingSegment {
            start: segment.start,
            end: segment.end,
            from: segment.from,
            to: segment.to,
            easing: segment.easing.unwrap_or_default(),
        })
        .collect();
    to_json(&EasingResult {
        value: easing_ops::remap_easing(&segments, request.t),
    })
}

pub(crate) fn origin_get_origin_vector_typed(request: OriginGetOriginVectorRequest) -> String {
    to_json(&Vector2Result {
        value: osb_runtime::storyboarding::origin_vector(
            request.origin,
            request.width,
            request.height,
        ),
    })
}

pub(crate) fn origin_resolve_anchor_typed(request: OriginResolveAnchorRequest) -> String {
    to_json(&Vector2Result {
        value: osb_runtime::storyboarding::resolve_anchor(
            request.origin,
            Vec2::new(request.anchor.x, request.anchor.y),
            request.width,
            request.height,
        ),
    })
}

pub(crate) fn origin_resolve_anchor3d_typed(request: OriginResolveAnchor3dRequest) -> String {
    to_json(&Vector3Result {
        value: osb_runtime::storyboarding::resolve_anchor_3d(
            request.origin,
            Vec3::new(request.anchor.x, request.anchor.y, request.anchor.z),
            request.width,
            request.height,
        ),
    })
}

pub(crate) fn origin_in_screen_bounds_typed(request: OriginInScreenBoundsRequest) -> String {
    to_json(&BoolResult {
        value: osb_runtime::storyboarding::in_screen_bounds(
            Vec2::new(request.position.x, request.position.y),
            Vec2::new(request.size.x, request.size.y),
            request.rotation,
            Vec2::new(request.origin.x, request.origin.y),
        ),
    })
}

// -- timeline helpers -------------------------------------------------------

use osb_api::helper::{
    OptionalTimeRangeResult, TimelineAddRequest, TimelineAllClipsRequest, TimelineChildCountRequest,
    TimelineClipCountRequest, TimelineClipItem, TimelineClipListResult, TimelineDurationRequest,
    TimelineFlushRequest, TimelineGroupRequest, TimelineMergeRequest, TimelineNewRequest,
    TimelineRepeatRequest, TimelineResult, TimelineReverseRequest, TimelineScaleRequest,
    TimelineShiftRequest, TimelineSliceRequest, TimelineStaggerRequest, TimelineTimeRangeRequest,
    TimelineTree,
};
use osb_api::storyboarding2d::{Channel2d, ChannelKeyframe};
use osb_api::ScalarResult;

fn channel_from_api(channel: &Channel2d) -> Result<Channel, String> {
    let keys = &channel.keys;
    let dimension = keys.first().map(|key| key.value.len()).unwrap_or(1);
    let component = |key: &ChannelKeyframe, index: usize| {
        key.value.get(index).copied().unwrap_or(0.0)
    };
    match dimension {
        2 => {
            let mut kv = KeyframedValue::<Vec2>::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Vec2::new(component(key, 0), component(key, 1)),
                    key.easing.unwrap_or(OsbEasing::None),
                );
            }
            Ok(Channel::Vector2(kv))
        }
        3 => {
            let mut kv = KeyframedValue::<Vec3>::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Vec3::new(component(key, 0), component(key, 1), component(key, 2)),
                    key.easing.unwrap_or(OsbEasing::None),
                );
            }
            Ok(Channel::Vector3(kv))
        }
        4 => {
            let mut kv = KeyframedValue::<Color4>::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Color4::new(
                        component(key, 0),
                        component(key, 1),
                        component(key, 2),
                        component(key, 3),
                    ),
                    key.easing.unwrap_or(OsbEasing::None),
                );
            }
            Ok(Channel::Color(kv))
        }
        _ => {
            let mut kv = KeyframedValue::<f64>::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    component(key, 0),
                    key.easing.unwrap_or(OsbEasing::None),
                );
            }
            Ok(Channel::Scalar(kv))
        }
    }
}

fn channel_to_api(channel: &Channel) -> Channel2d {
    let mut keys = Vec::new();
    match channel {
        Channel::Scalar(kv) => {
            for key in kv.keyframes() {
                keys.push(ChannelKeyframe {
                    time: key.time,
                    value: vec![key.value],
                    easing: (key.easing != OsbEasing::None).then_some(key.easing),
                });
            }
        }
        Channel::Vector2(kv) => {
            for key in kv.keyframes() {
                keys.push(ChannelKeyframe {
                    time: key.time,
                    value: vec![key.value.x, key.value.y],
                    easing: (key.easing != OsbEasing::None).then_some(key.easing),
                });
            }
        }
        Channel::Vector3(kv) => {
            for key in kv.keyframes() {
                keys.push(ChannelKeyframe {
                    time: key.time,
                    value: vec![key.value.x, key.value.y, key.value.z],
                    easing: (key.easing != OsbEasing::None).then_some(key.easing),
                });
            }
        }
        Channel::Color(kv) => {
            for key in kv.keyframes() {
                keys.push(ChannelKeyframe {
                    time: key.time,
                    value: vec![key.value.r, key.value.g, key.value.b, key.value.a],
                    easing: (key.easing != OsbEasing::None).then_some(key.easing),
                });
            }
        }
    }
    Channel2d { keys }
}

fn timeline_from_api(tree: &TimelineTree) -> Result<Timeline, String> {
    let mut timeline = Timeline::new();
    for clip in &tree.clips {
        timeline.add(channel_from_api(&clip.channel)?, clip.start);
    }
    for child in &tree.children {
        timeline.add_child(timeline_from_api(child)?);
    }
    Ok(timeline)
}

fn timeline_to_api(timeline: &Timeline) -> TimelineTree {
    TimelineTree {
        clips: timeline
            .clips
            .iter()
            .map(|clip| TimelineClipItem {
                start: clip.start,
                channel: channel_to_api(&clip.channel),
            })
            .collect(),
        children: timeline.children.iter().map(timeline_to_api).collect(),
    }
}

fn timeline_result(timeline: &Timeline) -> String {
    to_json(&TimelineResult {
        value: timeline_to_api(timeline),
    })
}

pub(crate) fn timeline_new_typed(_request: TimelineNewRequest) -> String {
    timeline_result(&Timeline::new())
}

pub(crate) fn timeline_duration_typed(request: TimelineDurationRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => to_json(&ScalarResult {
            value: timeline.duration(),
        }),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_time_range_typed(request: TimelineTimeRangeRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => to_json(&OptionalTimeRangeResult {
            value: timeline.time_range().map(|(start, end)| {
                osb_api::scene_ops::TimeRangeResult {
                    start: Some(start),
                    end: Some(end),
                }
            }),
        }),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_shift_typed(request: TimelineShiftRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(mut timeline) => {
            timeline.shift(request.delta);
            timeline_result(&timeline)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_scale_typed(request: TimelineScaleRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(mut timeline) => {
            timeline.scale(request.factor, request.anchor.unwrap_or(0.0));
            timeline_result(&timeline)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_reverse_typed(request: TimelineReverseRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(mut timeline) => {
            let end = request.end.unwrap_or_else(|| timeline.duration());
            timeline.reverse(request.start.unwrap_or(0.0), end);
            timeline_result(&timeline)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_repeat_typed(request: TimelineRepeatRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => timeline_result(&timeline.repeat(
            request.count.unwrap_or(2),
            request.ping_pong.unwrap_or(false),
        )),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_stagger_typed(request: TimelineStaggerRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => timeline_result(&timeline.stagger(request.step)),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_slice_typed(request: TimelineSliceRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => {
            let end = request.end.unwrap_or_else(|| timeline.duration());
            timeline_result(&timeline.slice(request.start, end))
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_flush_typed(request: TimelineFlushRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => timeline_result(&timeline.flush()),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_merge_typed(request: TimelineMergeRequest) -> String {
    match (timeline_from_api(&request.timeline), timeline_from_api(&request.other)) {
        (Ok(timeline), Ok(other)) => timeline_result(&timeline.merge(&other)),
        (Err(error), _) | (_, Err(error)) => error_json(&error),
    }
}

pub(crate) fn timeline_add_typed(request: TimelineAddRequest) -> String {
    match (timeline_from_api(&request.timeline), channel_from_api(&request.channel)) {
        (Ok(mut timeline), Ok(channel)) => {
            timeline.add(channel, request.start.unwrap_or(0.0));
            timeline_result(&timeline)
        }
        (Err(error), _) | (_, Err(error)) => error_json(&error),
    }
}

pub(crate) fn timeline_group_typed(request: TimelineGroupRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(mut timeline) => {
            let child = match request.child {
                Some(child) => match timeline_from_api(&child) {
                    Ok(child) => child,
                    Err(error) => return error_json(&error),
                },
                None => Timeline::default(),
            };
            timeline.add_child(child);
            timeline_result(&timeline)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_all_clips_typed(request: TimelineAllClipsRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => to_json(&TimelineClipListResult {
            value: timeline
                .all_clips()
                .iter()
                .map(|clip| TimelineClipItem {
                    start: clip.start,
                    channel: channel_to_api(&clip.channel),
                })
                .collect(),
        }),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_child_count_typed(request: TimelineChildCountRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => to_json(&ScalarResult {
            value: timeline.child_count() as f64,
        }),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn timeline_clip_count_typed(request: TimelineClipCountRequest) -> String {
    match timeline_from_api(&request.timeline) {
        Ok(timeline) => to_json(&ScalarResult {
            value: timeline.clip_count() as f64,
        }),
        Err(error) => error_json(&error),
    }
}

// -- color helpers ----------------------------------------------------------

use osb_api::helper::{
    ChannelResult, ColorAdjustHueRequest, ColorApplyChannelRequest, ColorApplyRequest,
    ColorComplementRequest, ColorDarkenRequest, ColorDesaturateRequest, ColorFadeInRequest,
    ColorFadeOutRequest, ColorFadeRequest, ColorFromSpaceRequest, ColorGradientChannelRequest,
    ColorGradientRequest, ColorGrayscaleRequest, ColorInvertRequest, ColorLightenRequest,
    ColorMixRequest, ColorOffsetChannelRequest, ColorOffsetRequest, ColorOpacifyRequest,
    ColorRandomizeChannelRequest, ColorRandomizeRequest, ColorResult, ColorRotateHueRequest,
    ColorSaturateRequest, ColorScaleChannelRequest, ColorScaleRequest,
    ColorSetComponentRequest, ColorShadeRequest, ColorTintRequest, ColorToSpaceRequest,
    ColorTransparentizeRequest, ColorWithAlphaRequest,
};
use osb_api::{
    ColorApplyOp, ColorFromHsbRequest, ColorFromHslRequest, ColorLerpRequest,
    ColorMultiplyRgbRequest, ColorNamedRequest, ColorToHslRequest, ColorToRgba8Request,
    RgbaColorResult, Vector4Result,
};
use osb_api::helper::ColorStop as ApiColorStop;

fn space_from_api(space: Option<osb_api::ColorSpace>) -> ColorSpace {
    space
        .and_then(|space| ColorSpace::parse(space.as_str()))
        .unwrap_or(ColorSpace::Rgb)
}

fn color_stops_from_api(stops: Vec<ApiColorStop>) -> Vec<ColorStop> {
    stops
        .into_iter()
        .map(|stop| ColorStop {
            offset: stop.offset,
            color: stop.color,
        })
        .collect()
}

#[allow(clippy::too_many_arguments)]
fn apply_color_op(
    color: Color4,
    op: ColorApplyOp,
    other: Option<Color4>,
    amount: Option<f64>,
    degrees: Option<f64>,
    weight: Option<f64>,
    alpha: Option<f64>,
    space: Option<osb_api::ColorSpace>,
    component: Option<usize>,
    value: Option<f64>,
) -> Color4 {
    match op {
        ColorApplyOp::Lighten => color_ops::lighten(color, amount.unwrap_or(0.1)),
        ColorApplyOp::Darken => color_ops::darken(color, amount.unwrap_or(0.1)),
        ColorApplyOp::Saturate => color_ops::saturate(color, amount.unwrap_or(0.1)),
        ColorApplyOp::Desaturate => color_ops::desaturate(color, amount.unwrap_or(0.1)),
        ColorApplyOp::AdjustHue | ColorApplyOp::RotateHue => {
            color_ops::adjust_hue(color, degrees.unwrap_or(0.0))
        }
        ColorApplyOp::Complement => color_ops::complement(color),
        ColorApplyOp::Grayscale => color_ops::grayscale(color),
        ColorApplyOp::Invert => color_ops::invert(color),
        ColorApplyOp::Mix => color_ops::mix(
            color,
            other.unwrap_or(Color4::BLACK),
            weight.unwrap_or(0.5),
        ),
        ColorApplyOp::Tint => color_ops::tint(color, weight.unwrap_or(0.5)),
        ColorApplyOp::Shade => color_ops::shade(color, weight.unwrap_or(0.5)),
        ColorApplyOp::Opacify | ColorApplyOp::FadeIn => {
            color_ops::opacify(color, amount.unwrap_or(0.1))
        }
        ColorApplyOp::Transparentize | ColorApplyOp::FadeOut => {
            color_ops::transparentize(color, amount.unwrap_or(0.1))
        }
        ColorApplyOp::WithAlpha | ColorApplyOp::Fade => {
            color_ops::with_alpha(color, alpha.unwrap_or(1.0))
        }
        ColorApplyOp::SetComponent => color_ops::set_component(
            color,
            space_from_api(space),
            component.unwrap_or(0),
            value.unwrap_or(0.0),
        ),
    }
}

fn color_result(color: Color4) -> String {
    to_json(&ColorResult { value: color })
}

pub(crate) fn color_lighten_typed(request: ColorLightenRequest) -> String {
    color_result(color_ops::lighten(request.color, request.amount))
}

pub(crate) fn color_darken_typed(request: ColorDarkenRequest) -> String {
    color_result(color_ops::darken(request.color, request.amount))
}

pub(crate) fn color_saturate_typed(request: ColorSaturateRequest) -> String {
    color_result(color_ops::saturate(request.color, request.amount))
}

pub(crate) fn color_desaturate_typed(request: ColorDesaturateRequest) -> String {
    color_result(color_ops::desaturate(request.color, request.amount))
}

pub(crate) fn color_adjust_hue_typed(request: ColorAdjustHueRequest) -> String {
    color_result(color_ops::adjust_hue(request.color, request.degrees))
}

pub(crate) fn color_rotate_hue_typed(request: ColorRotateHueRequest) -> String {
    color_result(color_ops::adjust_hue(request.color, request.degrees))
}

pub(crate) fn color_complement_typed(request: ColorComplementRequest) -> String {
    color_result(color_ops::complement(request.color))
}

pub(crate) fn color_grayscale_typed(request: ColorGrayscaleRequest) -> String {
    color_result(color_ops::grayscale(request.color))
}

pub(crate) fn color_invert_typed(request: ColorInvertRequest) -> String {
    color_result(color_ops::invert(request.color))
}

pub(crate) fn color_mix_typed(request: ColorMixRequest) -> String {
    color_result(color_ops::mix(
        request.color,
        request.other,
        request.weight.unwrap_or(0.5),
    ))
}

pub(crate) fn color_tint_typed(request: ColorTintRequest) -> String {
    color_result(color_ops::tint(
        request.color,
        request.weight.unwrap_or(0.5),
    ))
}

pub(crate) fn color_shade_typed(request: ColorShadeRequest) -> String {
    color_result(color_ops::shade(
        request.color,
        request.weight.unwrap_or(0.5),
    ))
}

pub(crate) fn color_opacify_typed(request: ColorOpacifyRequest) -> String {
    color_result(color_ops::opacify(request.color, request.amount))
}

pub(crate) fn color_fade_in_typed(request: ColorFadeInRequest) -> String {
    color_result(color_ops::opacify(request.color, request.amount))
}

pub(crate) fn color_transparentize_typed(request: ColorTransparentizeRequest) -> String {
    color_result(color_ops::transparentize(request.color, request.amount))
}

pub(crate) fn color_fade_out_typed(request: ColorFadeOutRequest) -> String {
    color_result(color_ops::transparentize(request.color, request.amount))
}

pub(crate) fn color_with_alpha_typed(request: ColorWithAlphaRequest) -> String {
    color_result(color_ops::with_alpha(request.color, request.alpha))
}

pub(crate) fn color_fade_typed(request: ColorFadeRequest) -> String {
    color_result(color_ops::with_alpha(request.color, request.alpha))
}

pub(crate) fn color_set_component_typed(request: ColorSetComponentRequest) -> String {
    color_result(color_ops::set_component(
        request.color,
        space_from_api(request.space),
        request.component,
        request.value,
    ))
}

pub(crate) fn color_to_space_typed(request: ColorToSpaceRequest) -> String {
    let value = space_from_api(request.space).to_space(request.color);
    to_json(&NumberListResult {
        value: vec![value.x, value.y, value.z, value.w],
    })
}

pub(crate) fn color_from_space_typed(request: ColorFromSpaceRequest) -> String {
    color_result(
        space_from_api(request.space).from_space(Vec4::new(
            request.value.x,
            request.value.y,
            request.value.z,
            request.value.w,
        )),
    )
}

pub(crate) fn color_offset_typed(request: ColorOffsetRequest) -> String {
    color_result(color_ops::offset_color(
        request.color,
        space_from_api(request.space),
        request.delta,
    ))
}

pub(crate) fn color_scale_typed(request: ColorScaleRequest) -> String {
    color_result(color_ops::scale_color(
        request.color,
        space_from_api(request.space),
        request.factor,
    ))
}

pub(crate) fn color_randomize_typed(request: ColorRandomizeRequest) -> String {
    let mut rng = Rng::new(request.seed.unwrap_or(0));
    let min = request
        .min
        .unwrap_or_else(|| Vec4::new(-0.1, -0.1, -0.1, 0.0));
    let max = request
        .max
        .unwrap_or_else(|| Vec4::new(0.1, 0.1, 0.1, 0.0));
    color_result(color_ops::randomize_color(
        request.color,
        space_from_api(request.space),
        &mut rng,
        min,
        max,
    ))
}

pub(crate) fn color_apply_typed(request: ColorApplyRequest) -> String {
    color_result(apply_color_op(
        request.color,
        request.op,
        request.other,
        request.amount,
        request.degrees,
        request.weight,
        request.alpha,
        request.space,
        request.component,
        request.value,
    ))
}

pub(crate) fn color_gradient_typed(request: ColorGradientRequest) -> String {
    color_result(color_ops::sample_gradient(
        &color_stops_from_api(request.stops),
        request.t,
        space_from_api(request.space),
        request.repeat.unwrap_or(false),
    ))
}

pub(crate) fn color_gradient_channel_typed(request: ColorGradientChannelRequest) -> String {
    let channel = color_ops::gradient_channel(
        &color_stops_from_api(request.stops),
        space_from_api(request.space),
        request.count.unwrap_or(16),
        request.start.unwrap_or(0.0),
        request.end.unwrap_or(1000.0),
        request.repeat.unwrap_or(false),
    );
    to_json(&ChannelResult {
        value: channel_to_api(&channel),
    })
}

pub(crate) fn color_offset_channel_typed(request: ColorOffsetChannelRequest) -> String {
    match channel_from_api(&request.channel) {
        Ok(channel) => to_json(&ChannelResult {
            value: channel_to_api(&color_ops::offset_channel(
                &channel,
                space_from_api(request.space),
                request.delta,
            )),
        }),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn color_scale_channel_typed(request: ColorScaleChannelRequest) -> String {
    match channel_from_api(&request.channel) {
        Ok(channel) => to_json(&ChannelResult {
            value: channel_to_api(&color_ops::scale_channel(
                &channel,
                space_from_api(request.space),
                request.factor,
            )),
        }),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn color_randomize_channel_typed(request: ColorRandomizeChannelRequest) -> String {
    match channel_from_api(&request.channel) {
        Ok(channel) => {
            let min = request
                .min
                .unwrap_or_else(|| Vec4::new(-0.1, -0.1, -0.1, 0.0));
            let max = request
                .max
                .unwrap_or_else(|| Vec4::new(0.1, 0.1, 0.1, 0.0));
            to_json(&ChannelResult {
                value: channel_to_api(&color_ops::randomize_channel(
                    &channel,
                    space_from_api(request.space),
                    request.seed.unwrap_or(0),
                    min,
                    max,
                )),
            })
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn color_apply_channel_typed(request: ColorApplyChannelRequest) -> String {
    match channel_from_api(&request.channel) {
        Ok(channel) => {
            let op = request.op;
            let other = request.other;
            let amount = request.amount;
            let degrees = request.degrees;
            let weight = request.weight;
            let alpha = request.alpha;
            let space = request.space;
            let component = request.component;
            let value = request.value;
            let result = color_ops::transform_channel(&channel, |color| {
                apply_color_op(
                    color, op, other, amount, degrees, weight, alpha, space, component, value,
                )
            });
            to_json(&ChannelResult {
                value: channel_to_api(&result),
            })
        }
        Err(error) => error_json(&error),
    }
}

// -- Color math helpers -----------------------------------------------------

pub(crate) fn color_from_hsl_typed(request: ColorFromHslRequest) -> String {
    color_result(Color4::from_hsl(Vec4::new(
        request.hsl.x,
        request.hsl.y,
        request.hsl.z,
        request.hsl.w,
    )))
}

pub(crate) fn color_from_hsb_typed(request: ColorFromHsbRequest) -> String {
    color_result(Color4::from_hsb(
        request.hue,
        request.saturation,
        request.brightness,
        request.alpha,
    ))
}

pub(crate) fn color_to_hsl_typed(request: ColorToHslRequest) -> String {
    let hsl = request.color.to_hsl();
    to_json(&Vector4Result { value: hsl })
}

pub(crate) fn color_lerp_typed(request: ColorLerpRequest) -> String {
    color_result(request.a.lerp(request.b, request.t))
}

pub(crate) fn color_multiply_rgb_typed(request: ColorMultiplyRgbRequest) -> String {
    color_result(request.color.multiply_rgb(request.factor))
}

pub(crate) fn color_to_rgba8_typed(request: ColorToRgba8Request) -> String {
    let rgba = request.color.to_rgba8();
    to_json(&RgbaColorResult {
        value: osb_api::RgbaColor {
            r: rgba[0],
            g: rgba[1],
            b: rgba[2],
            a: rgba[3],
        },
    })
}

pub(crate) fn color_named_typed(request: ColorNamedRequest) -> String {
    let color = match request.name {
        osb_api::ColorName::White => Color4::WHITE,
        osb_api::ColorName::Black => Color4::BLACK,
        osb_api::ColorName::Transparent => Color4::TRANSPARENT,
        osb_api::ColorName::Red => Color4::RED,
        osb_api::ColorName::Green => Color4::GREEN,
        osb_api::ColorName::Blue => Color4::BLUE,
        osb_api::ColorName::Yellow => Color4::YELLOW,
        osb_api::ColorName::Cyan => Color4::CYAN,
        osb_api::ColorName::Magenta => Color4::MAGENTA,
        osb_api::ColorName::Orange => Color4::ORANGE,
        osb_api::ColorName::Purple => Color4::PURPLE,
        osb_api::ColorName::Gray => Color4::GRAY,
        osb_api::ColorName::Pink => Color4::PINK,
        osb_api::ColorName::Brown => Color4::BROWN,
        osb_api::ColorName::Lime => Color4::LIME,
        osb_api::ColorName::Teal => Color4::TEAL,
        osb_api::ColorName::Navy => Color4::NAVY,
        osb_api::ColorName::Maroon => Color4::MAROON,
        osb_api::ColorName::Olive => Color4::OLIVE,
        osb_api::ColorName::Silver => Color4::SILVER,
        osb_api::ColorName::Gold => Color4::GOLD,
        osb_api::ColorName::Indigo => Color4::INDIGO,
        osb_api::ColorName::Violet => Color4::VIOLET,
        osb_api::ColorName::Crimson => Color4::CRIMSON,
        osb_api::ColorName::Salmon => Color4::SALMON,
        osb_api::ColorName::Turquoise => Color4::TURQUOISE,
        osb_api::ColorName::SkyBlue => Color4::SKY_BLUE,
        osb_api::ColorName::RoyalBlue => Color4::ROYAL_BLUE,
        osb_api::ColorName::SlateGray => Color4::SLATE_GRAY,
        osb_api::ColorName::Snow => Color4::SNOW,
    };
    color_result(color)
}

// -- command helpers --------------------------------------------------------

use osb_api::helper::{
    CommandAlignCommandsRequest, CommandApplyBezierRequest, CommandApplyEasingRequest,
    CommandDuplicateCommandsRequest, CommandFilterCommandsRequest,
    CommandFlattenCommandsRequest, CommandListResult, CommandMapCommandsRequest,
    CommandMergeCommandsRequest, CommandQuantizeCommandsRequest,
    CommandRandomizeCommandsRequest, CommandRemoveCommandsRequest,
    CommandReverseCommandsRequest, CommandScaleCommandsRequest,
    CommandSelectCommandsRequest, CommandSetEasingRequest, CommandShiftCommandsRequest,
    CommandSplitCommandsRequest,
};
use osb_api::FlattenMode as ApiFlattenMode;

fn commands_from_api(commands: &[StoryboardCommand]) -> Vec<sb::KindedCommand> {
    commands
        .iter()
        .map(|command| {
            let (easing, easing_intensity, cubic_bezier) = command.easing.to_runtime();
            (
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
            )
        })
        .collect()
}

fn commands_result(commands: &[sb::KindedCommand]) -> String {
    to_json(&CommandListResult {
        value: commands
            .iter()
            .map(|(kind, command)| command_to_api(*kind, *command))
            .collect(),
    })
}

fn flatten_mode_for(mode: Option<ApiFlattenMode>, value: Option<f64>) -> FlattenMode {
    match mode.unwrap_or(ApiFlattenMode::Mean) {
        ApiFlattenMode::First => FlattenMode::First,
        ApiFlattenMode::Last => FlattenMode::Last,
        ApiFlattenMode::Value => FlattenMode::Value(value.unwrap_or(0.0)),
        ApiFlattenMode::Mean => FlattenMode::Mean,
    }
}

pub(crate) fn command_select_typed(request: CommandSelectCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::select_commands(
        &commands,
        request.kind.map(api_kind),
        request.start,
        request.end,
    ))
}

pub(crate) fn command_shift_typed(request: CommandShiftCommandsRequest) -> String {
    let mut commands = commands_from_api(&request.commands);
    sb::shift_commands(&mut commands, request.delta);
    commands_result(&commands)
}

pub(crate) fn command_scale_typed(request: CommandScaleCommandsRequest) -> String {
    let mut commands = commands_from_api(&request.commands);
    sb::scale_time_commands(
        &mut commands,
        request.factor,
        request.anchor.unwrap_or(0.0),
    );
    commands_result(&commands)
}

pub(crate) fn command_reverse_typed(request: CommandReverseCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::reverse_commands(&commands, request.start, request.end))
}

pub(crate) fn command_merge_typed(request: CommandMergeCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::merge_commands(
        &commands,
        request.tolerance.unwrap_or(0.0),
    ))
}

pub(crate) fn command_split_typed(request: CommandSplitCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::split_commands(&commands, request.at))
}

pub(crate) fn command_flatten_typed(request: CommandFlattenCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    let mode = flatten_mode_for(request.mode, request.value);
    commands_result(&sb::flatten_commands(
        &commands,
        request.kind.map(api_kind),
        mode,
    ))
}

pub(crate) fn command_randomize_typed(request: CommandRandomizeCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::randomize_commands(
        &commands,
        request.min.unwrap_or(-1.0),
        request.max.unwrap_or(1.0),
        request.seed.unwrap_or(0),
    ))
}

fn filter_matches(
    command_kind: CommandType,
    command: &Command,
    kind: Option<CommandType>,
    start: Option<f64>,
    end: Option<f64>,
) -> bool {
    let kind_matches = kind.map(|k| k == command_kind).unwrap_or(true);
    let after_start = start.map(|s| command.start_time >= s).unwrap_or(true);
    let before_end = end.map(|e| command.end_time <= e).unwrap_or(true);
    kind_matches && after_start && before_end
}

pub(crate) fn command_filter_typed(request: CommandFilterCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    let kind = request.kind.map(api_kind);
    commands_result(&sb::filter_commands(&commands, |(k, command)| {
        filter_matches(*k, command, kind, request.start, request.end)
    }))
}

pub(crate) fn command_remove_typed(request: CommandRemoveCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    let kind = request.kind.map(api_kind);
    commands_result(&sb::remove_commands(&commands, |(k, command)| {
        filter_matches(*k, command, kind, request.start, request.end)
    }))
}

pub(crate) fn command_map_typed(request: CommandMapCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::transform_command_values(
        &commands,
        request.value_scale.unwrap_or(1.0),
        request.value_offset.unwrap_or(0.0),
    ))
}

pub(crate) fn command_duplicate_typed(request: CommandDuplicateCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::duplicate_commands(
        &commands,
        request.offset.unwrap_or(0.0),
        request.count.unwrap_or(1),
    ))
}

pub(crate) fn command_align_typed(request: CommandAlignCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::align_commands(
        &commands,
        request.beat.unwrap_or(500.0),
        request.offset.unwrap_or(0.0),
        request.subdivision.unwrap_or(1),
        request.value_step.unwrap_or(0.0),
    ))
}

pub(crate) fn command_quantize_typed(request: CommandQuantizeCommandsRequest) -> String {
    let commands = commands_from_api(&request.commands);
    commands_result(&sb::quantize_commands(
        &commands,
        request.time_step.unwrap_or(0.0),
        request.value_step.unwrap_or(0.0),
    ))
}

pub(crate) fn command_set_easing_typed(request: CommandSetEasingRequest) -> String {
    let commands = commands_from_api(&request.commands);
    let easing = request.easing.osb_easing().unwrap_or(OsbEasing::None);
    commands_result(&sb::set_easing(&commands, easing))
}

pub(crate) fn command_apply_easing_typed(request: CommandApplyEasingRequest) -> String {
    let commands = commands_from_api(&request.commands);
    let easing = request.easing.osb_easing().unwrap_or(OsbEasing::None);
    match sb::retime_easing(
        &commands,
        api_kind(request.kind),
        easing,
        request.samples.unwrap_or(8),
    ) {
        Some(result) => commands_result(&result),
        None => error_json("no commands of that kind, or not a numeric channel"),
    }
}

pub(crate) fn command_apply_bezier_typed(request: CommandApplyBezierRequest) -> String {
    let commands = commands_from_api(&request.commands);
    match sb::retime_bezier(
        &commands,
        api_kind(request.kind),
        request.x1,
        request.y1,
        request.x2,
        request.y2,
        request.samples.unwrap_or(8),
    ) {
        Some(result) => commands_result(&result),
        None => error_json("no commands of that kind, or not a numeric channel"),
    }
}

// -- keyframe helpers -------------------------------------------------------

use osb_api::helper::{
    KeyframeAlignKeyframesRequest, KeyframeEaseKeyframesRequest, KeyframeFlattenRequest,
    KeyframeLoopKeyframesRequest, KeyframeMergeKeyframesRequest, KeyframeMirrorRequest,
    KeyframeOffsetKeyframesRequest, KeyframePulseRequest, KeyframeRandomizeRequest,
    KeyframeRepeatKeyframesRequest, KeyframeResampleKeyframesRequest,
    KeyframeReverseKeyframesRequest, KeyframeScaleKeyframesRequest, KeyframeScatterRequest,
    KeyframeSimplifyKeyframesRequest, KeyframeSmoothKeyframesRequest, KeyframeStaggerRequest,
    KeyframeTransformResult, KeyframeTransformValue, Vector3ListResult,
};
use osb_api::ChannelAxis;

enum KeyframeTargetData {
    Channel,
    Commands {
        kind: CommandType,
        commands: Vec<sb::KindedCommand>,
    },
}

struct KeyframeInput {
    channel: Channel,
    target: KeyframeTargetData,
}

fn axis_from_api(axis: Option<ChannelAxis>) -> Option<Axis> {
    match axis? {
        ChannelAxis::X => Some(Axis::X),
        ChannelAxis::Y => Some(Axis::Y),
        ChannelAxis::Z => Some(Axis::Z),
        ChannelAxis::W => Some(Axis::W),
    }
}

fn keyframe_flatten_mode(
    mode: Option<ApiFlattenMode>,
    value: Option<f64>,
) -> FlattenMode {
    match mode.unwrap_or(ApiFlattenMode::Mean) {
        ApiFlattenMode::First => FlattenMode::First,
        ApiFlattenMode::Last => FlattenMode::Last,
        ApiFlattenMode::Value => FlattenMode::Value(value.unwrap_or(0.0)),
        ApiFlattenMode::Mean => FlattenMode::Mean,
    }
}

fn keyframe_input(
    channel: Option<Channel2d>,
    commands: Option<Vec<StoryboardCommand>>,
    kind: Option<StoryboardCommandKind>,
) -> Result<KeyframeInput, String> {
    if let Some(commands_api) = commands {
        let kind_api =
            kind.ok_or_else(|| "`kind` is required when transforming a command channel".to_string())?;
        let kind = api_kind(kind_api);
        let commands = commands_from_api(&commands_api);
        let channel = sb::command_channel(&commands, kind).ok_or_else(|| {
            "no commands of that kind, or the kind is not a supported keyframe channel".to_string()
        })?;
        Ok(KeyframeInput {
            channel,
            target: KeyframeTargetData::Commands { kind, commands },
        })
    } else {
        let channel_api =
            channel.ok_or_else(|| "this helper needs a `channel` or `commands`".to_string())?;
        Ok(KeyframeInput {
            channel: channel_from_api(&channel_api)?,
            target: KeyframeTargetData::Channel,
        })
    }
}

fn keyframe_result(input: &KeyframeInput, channel: &Channel) -> String {
    let value = match &input.target {
        KeyframeTargetData::Channel => {
            KeyframeTransformValue::Channel(channel_to_api(channel))
        }
        KeyframeTargetData::Commands { kind, commands } => {
            let easings = sb::command_easings(commands, *kind);
            let result = sb::apply_command_channel_eased(commands, *kind, channel, &easings);
            KeyframeTransformValue::Commands(
                result
                    .iter()
                    .map(|(kind, command)| command_to_api(*kind, *command))
                    .collect(),
            )
        }
    };
    to_json(&KeyframeTransformResult { value })
}

pub(crate) fn keyframe_stagger_typed(request: KeyframeStaggerRequest) -> String {
    to_json(&ScalarResult {
        value: h3::stagger(request.index, request.step),
    })
}

pub(crate) fn keyframe_pulse_typed(request: KeyframePulseRequest) -> String {
    let channel = h3::pulse(
        request.base.unwrap_or(1.0),
        request.amplitude.unwrap_or(0.5),
        request.frequency.unwrap_or(1.0),
        request.phase.unwrap_or(0.0),
        request.step.unwrap_or(0.0),
        request.duration.unwrap_or(1000.0),
    );
    to_json(&ChannelResult {
        value: channel_to_api(&channel),
    })
}

pub(crate) fn keyframe_scatter_typed(request: KeyframeScatterRequest) -> String {
    let min = request
        .min
        .map(|value| Vec3::new(value.x, value.y, value.z))
        .unwrap_or_else(|| Vec3::new(-100.0, -100.0, 0.0));
    let max = request
        .max
        .map(|value| Vec3::new(value.x, value.y, value.z))
        .unwrap_or_else(|| Vec3::new(100.0, 100.0, 0.0));
    let points = h3::scatter(
        request.seed.unwrap_or(0),
        request.count.unwrap_or(8),
        min,
        max,
        request.spread.unwrap_or(0.0),
    );
    to_json(&Vector3ListResult { value: points })
}

pub(crate) fn keyframe_flatten_typed(request: KeyframeFlattenRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let mode = keyframe_flatten_mode(request.mode, request.value);
            let transformed = input.channel.flatten(axis_from_api(request.axis), mode);
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_scale_typed(request: KeyframeScaleKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let transformed = input.channel.scale(request.factor);
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_offset_typed(request: KeyframeOffsetKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let transformed = if let Some(delta_channel) = request.delta_channel {
                match channel_from_api(&delta_channel) {
                    Ok(delta) => {
                        let delta = delta.component(Axis::X).unwrap_or_default();
                        input.channel.offset_by(&delta)
                    }
                    Err(error) => return error_json(&error),
                }
            } else {
                input.channel.offset(request.delta.unwrap_or(0.0))
            };
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_mirror_typed(request: KeyframeMirrorRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let transformed = input
                .channel
                .mirror(axis_from_api(request.axis), request.pivot.unwrap_or(0.0));
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_randomize_typed(request: KeyframeRandomizeRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let transformed = input.channel.randomize(
                axis_from_api(request.axis),
                request.min.unwrap_or(-1.0),
                request.max.unwrap_or(1.0),
                request.seed.unwrap_or(0),
                request.step.unwrap_or(0.0),
            );
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_reverse_typed(request: KeyframeReverseKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let Some((start, end)) = input.channel.time_range() else {
                return error_json("the channel is empty");
            };
            let transformed = input
                .channel
                .reverse(request.start.unwrap_or(start), request.end.unwrap_or(end));
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

fn keyframe_repeat_like(
    input: KeyframeInput,
    count: Option<usize>,
    ping_pong: Option<bool>,
    start: Option<f64>,
    end: Option<f64>,
) -> String {
    let transformed =
        input
            .channel
            .repeat(count.unwrap_or(1), ping_pong.unwrap_or(false), start.unwrap_or(0.0), end.unwrap_or(0.0));
    keyframe_result(&input, &transformed)
}

pub(crate) fn keyframe_repeat_typed(request: KeyframeRepeatKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => keyframe_repeat_like(
            input,
            request.count,
            request.ping_pong,
            request.start,
            request.end,
        ),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_loop_typed(request: KeyframeLoopKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => keyframe_repeat_like(
            input,
            request.count,
            request.ping_pong,
            request.start,
            request.end,
        ),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_resample_typed(request: KeyframeResampleKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let transformed = input
                .channel
                .resample(request.step.unwrap_or(0.0), request.count.unwrap_or(0));
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_smooth_typed(request: KeyframeSmoothKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let transformed = input.channel.smooth(request.window.unwrap_or(3));
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_simplify_typed(request: KeyframeSimplifyKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let transformed = input.channel.simplify(
                request.tolerance.unwrap_or(0.1),
                request.decimals.unwrap_or(3),
            );
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_align_typed(request: KeyframeAlignKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let transformed = input.channel.align(
                request.beat.unwrap_or(500.0),
                request.offset.unwrap_or(0.0),
                request.subdivision.unwrap_or(1),
            );
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_ease_typed(request: KeyframeEaseKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => {
            let easing = request.easing.osb_easing().unwrap_or(OsbEasing::None);
            let transformed = input
                .channel
                .ease(easing, request.samples.unwrap_or(8));
            keyframe_result(&input, &transformed)
        }
        Err(error) => error_json(&error),
    }
}

pub(crate) fn keyframe_merge_typed(request: KeyframeMergeKeyframesRequest) -> String {
    match keyframe_input(request.channel, request.commands, request.kind) {
        Ok(input) => match channel_from_api(&request.other) {
            Ok(other) => {
                let transformed = input.channel.merge(&other, request.amount.unwrap_or(0.5));
                keyframe_result(&input, &transformed)
            }
            Err(error) => error_json(&error),
        },
        Err(error) => error_json(&error),
    }
}
