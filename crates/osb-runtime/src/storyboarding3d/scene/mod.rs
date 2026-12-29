use crate::animations::{ChannelReducers, KeyframedValue, SceneSampling};
use crate::math::{Color4, Vec2};
use crate::storyboarding::{OsbLayer, OsbOrigin};

use crate::storyboarding3d::camera::{Camera, CameraState};
use crate::storyboarding3d::node::{
    state_of, LeafMeta, Object3d, Object3dState, SorterType, SpriteState,
};
use crate::storyboarding3d::occlusion::OcclusionOptions;
use crate::storyboarding3d::optimize::{
    position_spans, scale_spans, spans_1d, spans_color, BakedCommand, CommandKind,
};

/// Options controlling the bake.
#[derive(Debug, Clone)]
pub struct BakeOptions {
    pub start_time: f64,
    pub end_time: f64,
    /// Fixed sampling step (ms). Also the maximum step of adaptive sampling.
    pub time_step: f64,
    /// Douglas-Peucker tolerance for 2D channels (position/scale), in pixels.
    pub tolerance_2d: f64,
    /// Tolerance for 1D channels (rotation radians/opacity).
    pub tolerance_1d: f64,
    /// Decimal places to round each simplified value to.
    pub decimals: u32,
    /// Per-command-kind sampling; unset kinds use the tolerances above with
    /// Douglas-Peucker.
    pub sampling: SceneSampling,
    /// Sample times concurrently (default on).
    pub multithreaded: bool,
    /// Subdivide the time domain where projected motion exceeds
    /// `adaptive_tolerance_px` (default on; the fixed `time_step` is the fallback).
    pub adaptive_sampling: bool,
    /// Pixel error above which an adaptive interval is split.
    pub adaptive_tolerance_px: f64,
    /// Sort sprites by `z_depth` into painter layers (default on).
    pub depth_sort: bool,
    /// Number of depth buckets (osu! layers) sprites are grouped into.
    pub depth_buckets: u8,
    /// Occlusion culling / hidden-surface removal options.
    pub occlusion: OcclusionOptions,
}

impl BakeOptions {
    /// The channel reducers these options describe.
    pub fn reducers(&self) -> ChannelReducers {
        ChannelReducers {
            tolerance_2d: self.tolerance_2d,
            tolerance_1d: self.tolerance_1d,
            decimals: self.decimals,
            sampling: self.sampling,
        }
    }
}

impl Default for BakeOptions {
    fn default() -> Self {
        BakeOptions {
            start_time: 0.0,
            end_time: 1000.0,
            time_step: 16.0,
            tolerance_2d: 0.1,
            tolerance_1d: 0.001,
            decimals: 3,
            sampling: SceneSampling::default(),
            multithreaded: true,
            adaptive_sampling: true,
            adaptive_tolerance_px: 0.5,
            depth_sort: true,
            depth_buckets: 5,
            occlusion: OcclusionOptions::default(),
        }
    }
}

/// A sprite's baked 2D channels.
#[derive(Debug, Clone)]
pub struct BakedSprite {
    pub sprite_path: String,
    pub origin: OsbOrigin,
    /// The osu! layer the sprite's node requested, if any (else the depth bucket).
    pub osb_layer: Option<OsbLayer>,
    pub additive: bool,
    /// Whether the sprite is drawn mirrored horizontally.
    pub flip_h: bool,
    /// Average projected depth (for ordering into layers).
    pub depth: f64,
    /// Average accumulated `z_depth` (painter's-algorithm offset).
    pub z_depth: f64,
    /// The depth bucket (osu! layer) this sprite was sorted into.
    pub layer: u8,
    pub position: KeyframedValue<Vec2>,
    pub scale: KeyframedValue<Vec2>,
    pub rotation: KeyframedValue<f64>,
    pub opacity: KeyframedValue<f64>,
    pub color: KeyframedValue<Color4>,
    /// DOF/LOD texture swaps applied while writing the sprite to a storyboard.
    pub texture_swaps: Vec<crate::storyboarding::TextureSwap>,
}

impl BakedSprite {
    /// Flattens the simplified channels into `.osb`-compatible command spans.
    pub fn commands(&self) -> Vec<BakedCommand> {
        let mut commands = Vec::new();
        commands.extend(position_spans(&self.position));
        commands.extend(scale_spans(&self.scale));
        commands.extend(spans_1d(CommandKind::Rotate, &self.rotation));
        commands.extend(spans_1d(CommandKind::Fade, &self.opacity));
        commands.extend(spans_color(&self.color));
        let (start, end) = time_bounds(self);
        if self.additive {
            commands.push(BakedCommand {
                kind: CommandKind::Additive,
                start_time: start,
                end_time: end,
                start: crate::storyboarding3d::optimize::BakedValue::Scalar(1.0),
                end: crate::storyboarding3d::optimize::BakedValue::Scalar(1.0),
                easing: crate::animations::OsbEasing::None,
            });
        }
        if self.flip_h {
            commands.push(BakedCommand {
                kind: CommandKind::FlipH,
                start_time: start,
                end_time: end,
                start: crate::storyboarding3d::optimize::BakedValue::Scalar(1.0),
                end: crate::storyboarding3d::optimize::BakedValue::Scalar(1.0),
                easing: crate::animations::OsbEasing::None,
            });
        }
        commands
    }
}

impl BakedSprite {
    pub fn time_range(&self) -> (f64, f64) {
        time_bounds(self)
    }
}

fn time_bounds(sprite: &BakedSprite) -> (f64, f64) {
    let mut start = f64::INFINITY;
    let mut end = f64::NEG_INFINITY;
    let mut include = |bounds: Option<(f64, f64)>| {
        if let Some((first, last)) = bounds {
            start = start.min(first);
            end = end.max(last);
        }
    };
    include(
        sprite
            .position
            .keyframes()
            .first()
            .zip(sprite.position.keyframes().last())
            .map(|(first, last)| (first.time, last.time)),
    );
    include(
        sprite
            .scale
            .keyframes()
            .first()
            .zip(sprite.scale.keyframes().last())
            .map(|(first, last)| (first.time, last.time)),
    );
    include(
        sprite
            .rotation
            .keyframes()
            .first()
            .zip(sprite.rotation.keyframes().last())
            .map(|(first, last)| (first.time, last.time)),
    );
    include(
        sprite
            .opacity
            .keyframes()
            .first()
            .zip(sprite.opacity.keyframes().last())
            .map(|(first, last)| (first.time, last.time)),
    );
    include(
        sprite
            .color
            .keyframes()
            .first()
            .zip(sprite.color.keyframes().last())
            .map(|(first, last)| (first.time, last.time)),
    );
    if start.is_finite() && end.is_finite() {
        (start, end)
    } else {
        (0.0, 0.0)
    }
}

/// The baked result: one entry per sprite, sorted into painter order.
#[derive(Debug, Clone, Default)]
pub struct BakedStoryboard {
    pub sprites: Vec<BakedSprite>,
    /// Time-clipped draw-order pieces; empty when depth sorting is disabled.
    pub(crate) pieces: Vec<ordering::BakedPiece>,
}

/// Projects `root` through `camera` and simplifies the per-sprite screenspace
/// channels.
pub fn bake(root: &dyn Object3d, camera: &dyn Camera, options: &BakeOptions) -> BakedStoryboard {
    let mut meta = Vec::new();
    collect_leaves(root, None, &mut meta);
    if meta.is_empty() {
        return BakedStoryboard::default();
    }
    let animation_start = options.start_time;
    let sample_all = |time: f64| {
        let mut camera_state = camera.state_at(time);
        let resolved = options.occlusion.resolve(3, None, None);
        camera_state.occlusion = resolved;
        camera_state.backface_culling = resolved.backface_culling;
        camera_state.front_face_culling = resolved.front_face_culling;
        let mut out = Vec::with_capacity(meta.len());
        sample_object(
            root,
            time,
            animation_start,
            &camera_state,
            &Object3dState::initial(),
            &mut out,
        );
        out
    };

    let mut times = sample_times(options, &sample_all);
    // Sample exactly at every in/out point inside the range, so clipped
    // sprites start and end on them.
    if let (Some(&first), Some(&last)) = (times.first(), times.last()) {
        let bounds: Vec<f64> = meta
            .iter()
            .filter_map(|leaf| leaf.activity.spans())
            .flatten()
            .flat_map(|span| [span.in_point, span.out_point])
            .flatten()
            .filter(|time| *time > first && *time < last)
            .collect();
        if !bounds.is_empty() {
            times.extend(bounds);
            times.sort_by(f64::total_cmp);
            times.dedup_by(|a, b| (*a - *b).abs() < 1e-9);
        }
    }

    let frames: Vec<Vec<SpriteState>> = if options.multithreaded && times.len() > 1 {
        use rayon::prelude::*;
        times.par_iter().map(|&time| sample_all(time)).collect()
    } else {
        times.iter().map(|&time| sample_all(time)).collect()
    };

    let reduce_leaf =
        |(index, leaf): (usize, &LeafMeta)| -> Vec<(BakedSprite, ordering::BakedTrack)> {
            let mut out = Vec::new();
            // One sprite per active span (the whole range when always active).
            let spans: Vec<(f64, f64)> = match leaf.activity.spans() {
                None => vec![(f64::NEG_INFINITY, f64::INFINITY)],
                Some(spans) => spans
                    .iter()
                    .map(|span| {
                        (
                            span.in_point.unwrap_or(f64::NEG_INFINITY),
                            span.out_point.unwrap_or(f64::INFINITY),
                        )
                    })
                    .collect(),
            };
            for (low, high) in spans {
                let mut position = KeyframedValue::new();
                let mut scale = KeyframedValue::new();
                let mut rotation = KeyframedValue::new();
                let mut opacity = KeyframedValue::new();
                let mut color = KeyframedValue::new();
                let mut depth_sum = 0.0;
                let mut z_depth_sum = 0.0;
                let mut samples = 0usize;
                let mut base_path: Option<String> = None;
                let mut current_texture = String::new();
                let mut texture_swaps: Vec<crate::storyboarding::TextureSwap> = Vec::new();
                let mut track = ordering::BakedTrack::new(leaf.origin, leaf.osb_layer);
                for (time_index, &time) in times.iter().enumerate() {
                    if time < low - 1e-9 || time > high + 1e-9 {
                        continue;
                    }
                    samples += 1;
                    let state = frames[time_index][index].clone();
                    track.push(time, &state);
                    let active_texture = if state.texture_path.is_empty() {
                        leaf.sprite_path.clone()
                    } else {
                        state.texture_path.clone()
                    };
                    if base_path.is_none() {
                        base_path = Some(active_texture.clone());
                        current_texture = active_texture;
                    } else if active_texture != current_texture {
                        texture_swaps.push(crate::storyboarding::TextureSwap {
                            time,
                            texture_path: active_texture.clone(),
                        });
                        current_texture = active_texture;
                    }
                    position.add(time, state.position);
                    scale.add(time, state.scale);
                    rotation.add(time, state.rotation);
                    opacity.add(time, state.opacity);
                    color.add(time, state.color);
                    depth_sum += state.depth;
                    z_depth_sum += state.z_depth;
                }
                if samples == 0 {
                    continue;
                }
                options.reducers().reduce(
                    &mut position,
                    &mut scale,
                    &mut rotation,
                    &mut opacity,
                    &mut color,
                );
                out.push((
                    BakedSprite {
                        sprite_path: base_path.unwrap_or_else(|| leaf.sprite_path.clone()),
                        origin: leaf.origin,
                        osb_layer: leaf.osb_layer,
                        additive: leaf.additive,
                        flip_h: leaf.flip_h,
                        depth: depth_sum / samples as f64,
                        z_depth: z_depth_sum / samples as f64,
                        layer: 0,
                        position,
                        scale,
                        rotation,
                        opacity,
                        color,
                        texture_swaps,
                    },
                    track,
                ));
            }
            out
        };
    let reduced: Vec<(BakedSprite, ordering::BakedTrack)> =
        if options.multithreaded && meta.len() > 1 {
            use rayon::prelude::*;
            meta.par_iter()
                .enumerate()
                .map(reduce_leaf)
                .collect::<Vec<_>>()
                .into_iter()
                .flatten()
                .collect()
        } else {
            meta.iter().enumerate().flat_map(reduce_leaf).collect()
        };
    let (mut sprites, mut tracks): (Vec<_>, Vec<_>) = reduced.into_iter().unzip();
    let pieces = ordering::plan_ordering(&mut sprites, &mut tracks, options);
    BakedStoryboard { sprites, pieces }
}

/// Builds the sample times: fixed steps, or adaptive subdivision where the
/// projected motion of the whole tree exceeds `adaptive_tolerance_px`.
fn sample_times(options: &BakeOptions, sample_all: &impl Fn(f64) -> Vec<SpriteState>) -> Vec<f64> {
    let step = if options.time_step > 0.0 {
        options.time_step
    } else {
        1.0
    };
    let start = options.start_time;
    let end = options.end_time.max(start);

    if !options.adaptive_sampling {
        let mut times = Vec::new();
        let mut time = start;
        while time <= end + 1e-9 {
            times.push(time);
            time += step;
        }
        if times.last().is_none_or(|&last| last < end - 1e-9) {
            times.push(end);
        }
        if times.is_empty() {
            times.push(start);
        }
        return times;
    }

    let mut times = vec![start];
    if end > start {
        subdivide(options, sample_all, start, end, step, &mut times);
        times.push(end);
    }
    times.sort_by(|a, b| a.partial_cmp(b).unwrap_or(std::cmp::Ordering::Equal));
    times
}

/// Recursively samples only where the interval's midpoint deviates from the
/// linear interpolation of its endpoints. Intervals at or below `max_step` are
/// not split further; near-linear intervals are left to their endpoints.
fn subdivide(
    options: &BakeOptions,
    sample_all: &impl Fn(f64) -> Vec<SpriteState>,
    a: f64,
    b: f64,
    max_step: f64,
    out: &mut Vec<f64>,
) {
    if b - a <= max_step {
        return;
    }
    let mid = (a + b) * 0.5;
    let error = interval_error(&sample_all(a), &sample_all(b), &sample_all(mid));
    if error <= options.adaptive_tolerance_px {
        return;
    }
    subdivide(options, sample_all, a, mid, max_step, out);
    out.push(mid);
    subdivide(options, sample_all, mid, b, max_step, out);
}

/// The maximum deviation between a midpoint sample and the linear interpolation
/// of the interval endpoints, in approximate screen pixels.
fn interval_error(a: &[SpriteState], b: &[SpriteState], mid: &[SpriteState]) -> f64 {
    let mut error: f64 = 0.0;
    for ((sa, sb), sm) in a.iter().zip(b.iter()).zip(mid.iter()) {
        let lerp = |x: f64, y: f64| x + (y - x) * 0.5;
        let dx = sm.position.x - lerp(sa.position.x, sb.position.x);
        let dy = sm.position.y - lerp(sa.position.y, sb.position.y);
        let dsx = sm.scale.x - lerp(sa.scale.x, sb.scale.x);
        let dsy = sm.scale.y - lerp(sa.scale.y, sb.scale.y);
        let drot = (sm.rotation - lerp(sa.rotation, sb.rotation)).abs();
        let dop = (sm.opacity - lerp(sa.opacity, sb.opacity)).abs();
        let dcol = (sm.color.r - lerp(sa.color.r, sb.color.r))
            .abs()
            .max((sm.color.g - lerp(sa.color.g, sb.color.g)).abs())
            .max((sm.color.b - lerp(sa.color.b, sb.color.b)).abs());
        let dkey = (sm.z_depth - sm.depth) - lerp(sa.z_depth - sa.depth, sb.z_depth - sb.depth);
        let candidate = (dx * dx + dy * dy).sqrt()
            + (dsx * dsx + dsy * dsy).sqrt()
            + drot * 100.0
            + dop * 100.0
            + dcol * 100.0
            + dkey.abs() * 10.0;
        error = error.max(candidate);
    }
    error
}

#[cfg(test)]
mod tests;

mod leaves;
use leaves::*;
mod ordering;
