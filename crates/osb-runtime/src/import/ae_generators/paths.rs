//! Stroke, Write-on and Vegas as bar and dab sprites along paths.
//!
//! Ports EffectCraft's stroking effects (`effects/src/generate3/paths.rs`, MIT
//! OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`):
//! - Stroke draws the layer's mask (or every mask, one after another with
//!   Stroke Sequentially) between Start and End: the path is split into bars
//!   (dabs with Spacing over 50%) that grow, shrink and hide every frame.
//! - Write-on lays a dab every Brush Spacing seconds at the animated Brush
//!   Position, each lasting Stroke Length seconds (0: to the layer's end);
//!   past the sprite cap dabs are laid further apart and joined by bars.
//! - Vegas runs Segments around a mask or around the layer's image contours
//!   (marching squares at Threshold), each a chain of bars ramping from Start
//!   through Mid-point to End Opacity, turning with Rotation.
//!
//! Brush Hardness, Pre-Blur and Input Layers other than the layer itself are
//! not read; Reveal Original and Stencil fall back to rasterising.

use crate::math::{Color4, Vec2};
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::closed_form::{frames, layer_opacity};
use super::params::{LayerSpace, Params};
use super::particle_sim::hash;
use super::path_geometry::{all_mask_paths, contours, mask_paths, Path};
use super::track::{write_track, Sample};
use super::{Generated, GeneratorInput, TextureKind, TextureSource};

/// A bar from `a` to `b` (layer pixels) `width` thick, as a sprite sample.
fn bar(
    space: &LayerSpace,
    time: f64,
    a: Vec2,
    b: Vec2,
    width: f64,
    color: Color4,
    alpha: f64,
) -> Sample {
    let along = b - a;
    let size = TextureKind::Bar.size();
    Sample {
        time,
        position: space.point((a + b) * 0.5),
        scale: Vec2::new(
            space.length(along.length() + width * 0.5) / size.x,
            space.length(width) / size.y,
        ),
        rotation: along.y.atan2(along.x) + space.rotation,
        color: [color.r, color.g, color.b],
        alpha,
    }
}

/// Whether the paint lands on the original (`true`), replaces it (`false`) or
/// reveals it (unsupported).
fn paint_style(params: &Params<'_>) -> Result<bool, String> {
    match params.choice(&["paintStyle"], None, 0) {
        0 => Ok(true),
        1 => Ok(false),
        _ => Err("Reveal Original paints with the layer's pixels".to_string()),
    }
}

/// Stroke.
pub(super) fn stroke(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let composite = paint_style(&params)?;
    let all = params.flag(&["allMasks"], None, false);
    let mut paths = if all {
        all_mask_paths(layer)
    } else {
        mask_paths(
            layer,
            params.number(&["path"], None, at, 1.0).round().max(1.0) as usize,
        )
    };
    if paths.is_empty() {
        return Err("the stroked mask has no path".to_string());
    }
    let sequential = all && params.flag(&["strokeSequentially"], None, true);
    let size = params.number(&["brushSize"], None, at, 2.0).max(0.1);
    let spacing = params.number(&["spacing"], None, at, 15.0) / 100.0;
    let budget = input.max_sprites / paths.len();
    if budget == 0 {
        return Err(format!(
            "{} masks exceed the {}-sprite cap",
            paths.len(),
            input.max_sprites
        ));
    }
    let dabs = spacing > 0.5;
    if !dabs {
        // Bars about as long as a few brush widths, within the cap.
        for path in &mut paths {
            *path = path.subdivided(size * 4.0, budget);
        }
    }
    let lengths: Vec<f64> = paths.iter().map(Path::length).collect();
    let total: f64 = lengths.iter().sum();
    let step = (size * spacing).max(0.5);
    let texture = textures.texture(if dabs {
        TextureKind::Dot
    } else {
        TextureKind::Bar
    })?;
    let colored_by = |time: f64| params.color(&["color"], None, time, Color4::WHITE);
    let colored = [layer.start_time, layer.end_time]
        .iter()
        .any(|time| colored_by(*time) != Color4::WHITE);
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let times: Vec<f64> = frames(0.0, duration, input.frame_rate)
        .into_iter()
        .map(|t| layer.start_time + t * 1000.0)
        .collect();
    // Per path: one sample track per piece.
    let mut tracks: Vec<Vec<Sample>> = Vec::new();
    let mut slots: Vec<(usize, usize)> = Vec::new();
    for (p, path) in paths.iter().enumerate() {
        let pieces = if dabs {
            ((lengths[p] / step).floor() as usize + 1).min(budget)
        } else {
            path.marks.len() - 1
        };
        for k in 0..pieces {
            slots.push((p, k));
            tracks.push(Vec::with_capacity(times.len()));
        }
    }
    for &time in &times {
        let start = params.number(&["start"], None, time, 0.0).clamp(0.0, 100.0) / 100.0;
        let end = params.number(&["end"], None, time, 100.0).clamp(0.0, 100.0) / 100.0;
        let color = colored_by(time);
        let alpha =
            params.number(&["opacity"], None, time, 100.0) / 100.0 * layer_opacity(layer, time);
        let mut before = 0.0;
        let windows: Vec<(f64, f64)> = lengths
            .iter()
            .map(|&length| {
                let window = if sequential {
                    (
                        (total * start - before).clamp(0.0, length),
                        (total * end - before).clamp(0.0, length),
                    )
                } else {
                    (length * start, length * end)
                };
                before += length;
                window
            })
            .collect();
        for (&(p, k), track) in slots.iter().zip(&mut tracks) {
            let path = &paths[p];
            let (s0, s1) = windows[p];
            let sample = if dabs {
                let s = s0 + k as f64 * step;
                let point = path.at(s.min(lengths[p]));
                let shown = s1 > s0 && s <= s1 + 1e-9;
                let dot = TextureKind::Dot.size().x;
                Sample {
                    time,
                    position: space.point(point),
                    scale: Vec2::new(1.0, 1.0) * (space.length(size) / dot),
                    rotation: 0.0,
                    color: [color.r, color.g, color.b],
                    alpha: if shown { alpha } else { 0.0 },
                }
            } else {
                let (m0, m1) = (path.marks[k], path.marks[k + 1]);
                let (a, b) = (m0.max(s0), m1.min(s1));
                if b > a {
                    bar(&space, time, path.at(a), path.at(b), size, color, alpha)
                } else {
                    let point = path.at(m0);
                    bar(&space, time, point, point, size, color, 0.0)
                }
            };
            track.push(sample);
        }
    }
    let sprites = tracks
        .iter()
        .filter(|track| track.iter().any(|sample| sample.alpha > 0.0))
        .map(|track| {
            let mut sprite = OsbSprite::new(texture.clone(), OsbOrigin::Centre);
            write_track(&mut sprite, track, colored, false);
            sprite
        })
        .collect();
    Ok(Generated {
        sprites,
        composite_original: composite,
        notes: Vec::new(),
    })
}

/// Write-on.
pub(super) fn write_on(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let composite = paint_style(&params)?;
    let own_opacity = params.choice(&["paintTimeProperties"], None, 0) == 1;
    let own_color = params.choice(&["paintTimeProperties"], None, 0) == 2;
    let own_size = matches!(params.choice(&["brushTimeProperties"], None, 0), 1 | 3);
    let spacing = params.number(&["brushSpacing"], None, at, 0.001).max(0.001);
    let life = params.number(&["strokeLength"], None, at, 0.0).max(0.0);
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let count = (duration / spacing + 1e-9).floor() as usize + 1;
    let stride = count.div_ceil(input.max_sprites).max(1);
    let joined = stride > 1;
    let dot = textures.texture(TextureKind::Dot)?;
    let line = textures.texture(TextureKind::Bar)?;
    let value_at = |own: bool, time: f64| if own { time } else { at };
    let colored = own_color || params.color(&["color"], None, at, Color4::WHITE) != Color4::WHITE;
    let mut sprites = Vec::new();
    let mut previous: Option<Vec2> = None;
    for k in (0..count).step_by(stride) {
        let t = k as f64 * spacing;
        let time = layer.start_time + t * 1000.0;
        let until = if life > 0.0 {
            (time + life * 1000.0).min(layer.end_time)
        } else {
            layer.end_time
        };
        if until <= time {
            continue;
        }
        let point = params.point(
            &["brushPosition"],
            None,
            time,
            space.size,
            Vec2::new(0.5, 0.5),
        );
        let size = params
            .number(&["brushSize"], None, value_at(own_size, time), 6.0)
            .max(0.1);
        let color = params.color(&["color"], None, value_at(own_color, time), Color4::WHITE);
        let alpha = (params.number(&["brushOpacity"], None, value_at(own_opacity, time), 100.0)
            / 100.0)
            .clamp(0.0, 1.0);
        let from = if joined {
            previous.unwrap_or(point)
        } else {
            point
        };
        previous = Some(point);
        let sample = if from.distance(point) > size * 0.25 {
            bar(&space, time, from, point, size, color, alpha)
        } else {
            Sample {
                time,
                position: space.point(point),
                scale: Vec2::new(1.0, 1.0) * (space.length(size) / TextureKind::Dot.size().x),
                rotation: 0.0,
                color: [color.r, color.g, color.b],
                alpha,
            }
        };
        let texture = if from.distance(point) > size * 0.25 {
            &line
        } else {
            &dot
        };
        let mut sprite = OsbSprite::new(texture.clone(), OsbOrigin::Centre);
        // The sprite ends (and disappears) with its last command.
        write_track(
            &mut sprite,
            &[
                sample,
                Sample {
                    time: until,
                    ..sample
                },
            ],
            colored,
            false,
        );
        sprites.push(sprite);
    }
    let mut notes = Vec::new();
    if joined {
        notes.push(format!(
            "generator: `{}` Write-on dabs joined every {stride} (sprite cap)",
            layer.name
        ));
    }
    Ok(Generated {
        sprites,
        composite_original: composite,
        notes,
    })
}

/// The layer's image contours (layer pixels), longest first.
fn image_contours(
    params: &Params<'_>,
    textures: &mut dyn TextureSource,
    space: &LayerSpace,
) -> Result<Vec<Path>, String> {
    let image = textures
        .layer_image()
        .ok_or("the layer's pixels could not be rendered")?;
    let scale = f64::from(image.width()) / space.size.x.max(1.0);
    let channel = params.choice(&["channel"], None, 0);
    let invert = params.flag(&["invertInput"], None, false);
    let values: Vec<f32> = image
        .pixels()
        .map(|pixel| {
            let [r, g, b, a] = pixel.0.map(|c| f32::from(c) / 255.0);
            let v = match channel {
                1 => r,
                2 => g,
                3 => b,
                4 => a,
                _ => (0.2126 * r + 0.7152 * g + 0.0722 * b) * a,
            };
            if invert {
                1.0 - v
            } else {
                v
            }
        })
        .collect();
    let threshold = (params.number(&["threshold"], None, 0.0, 50.0) / 100.0) as f32;
    let tolerance = params.number(&["tolerance"], None, 0.0, 0.01).max(0.0)
        * f64::from(image.width().max(image.height()))
        * 0.1;
    let mut paths: Vec<Path> = contours(
        &values,
        image.width() as usize,
        image.height() as usize,
        threshold,
    )
    .into_iter()
    .filter_map(|(points, closed)| {
        let mut kept: Vec<Vec2> = Vec::with_capacity(points.len());
        for point in points {
            if kept
                .last()
                .is_none_or(|last| last.distance(point) >= tolerance)
            {
                kept.push(point);
            }
        }
        Path::new(
            kept.into_iter()
                .map(|point| point * (1.0 / scale))
                .collect(),
            closed,
        )
    })
    .collect();
    paths.sort_by(|a, b| b.length().total_cmp(&a.length()));
    if params.choice(&["renderMode"], None, 0) == 1 {
        let selected = params
            .number(&["selectedContour"], None, 0.0, 1.0)
            .round()
            .max(1.0) as usize
            - 1;
        paths = paths.into_iter().skip(selected).take(1).collect();
    }
    Ok(paths)
}

/// Vegas.
pub(super) fn vegas(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let composite = match params.choice(&["blendMode"], None, 1) {
        0 => false,
        1 | 2 => true,
        _ => return Err("Stencil shows the layer only under the segments".to_string()),
    };
    let masked = params.choice(&["stroke"], None, 0) == 1;
    let paths = if masked {
        mask_paths(
            layer,
            params.number(&["path"], None, at, 1.0).round().max(1.0) as usize,
        )
    } else {
        image_contours(&params, textures, &space)?
    };
    if paths.is_empty() {
        return Err("there is no path or contour to run along".to_string());
    }
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default);
    let segments = n(&["segments"], 32.0).round().clamp(1.0, 1000.0) as usize;
    let fewer = !masked && params.choice(&["shorterContoursHave"], None, 0) == 1;
    let longest = paths.iter().map(Path::length).fold(0.0, f64::max);
    let fraction = n(&["length"], 0.5).clamp(0.0, 1.0);
    let bunched = params.choice(&["segmentDistribution"], None, 0) == 0;
    let random_phase = params.flag(&["randomPhase"], None, false);
    let seed = n(&["randomSeed"], 1.0) as i64 as u32 ^ input.seed as u32;
    let width = n(&["width"], 2.0).max(0.1);
    let ramp = [
        n(&["startOpacity"], 1.0),
        n(&["midpointOpacity"], 0.5),
        n(&["endOpacity"], 0.0),
    ];
    let middle = n(&["midpointPosition"], 0.5).clamp(0.01, 0.99);
    let opacity_at = |f: f64| {
        if f < middle {
            ramp[0] + (ramp[1] - ramp[0]) * f / middle
        } else {
            ramp[1] + (ramp[2] - ramp[1]) * (f - middle) / (1.0 - middle)
        }
        .clamp(0.0, 1.0)
    };
    // (path, base fraction, segment length) per segment.
    let mut runs: Vec<(usize, f64, f64)> = Vec::new();
    for (c, path) in paths.iter().enumerate() {
        let length = path.length();
        if length <= 0.0 {
            continue;
        }
        let count = if fewer && longest > 0.0 {
            ((segments as f64 * length / longest).round() as usize).max(1)
        } else {
            segments
        };
        let phase = if random_phase {
            f64::from(hash(c as u32, 1, seed))
        } else {
            0.0
        };
        for i in 0..count {
            let base = if bunched {
                (i as f64 + (f64::from(hash(c as u32, i as u32 + 7, seed)) - 0.5) * 0.8)
                    / count as f64
            } else {
                i as f64 / count as f64
            };
            runs.push((c, base + phase, length / count as f64 * fraction));
        }
    }
    let longest_run = runs.iter().map(|run| run.2).fold(0.0, f64::max);
    let mut steps = ((longest_run / (width * 2.0)).ceil() as usize).clamp(1, 8);
    while runs.len() * steps > input.max_sprites && steps > 1 {
        steps -= 1;
    }
    if runs.len() * steps > input.max_sprites {
        return Err(format!(
            "{} segments exceed the {}-sprite cap",
            runs.len(),
            input.max_sprites
        ));
    }
    let texture = textures.texture(TextureKind::Bar)?;
    let color = params.color(&["color"], None, at, Color4::WHITE);
    let animated = params
        .raw(&["rotation"], None)
        .is_some_and(|value| value.as_array().is_some_and(|keys| keys.len() > 1));
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let times: Vec<f64> = if animated {
        frames(0.0, duration, input.frame_rate)
    } else {
        vec![0.0, duration]
    }
    .into_iter()
    .map(|t| layer.start_time + t * 1000.0)
    .collect();
    let mut sprites = Vec::with_capacity(runs.len() * steps);
    for &(c, base, each) in &runs {
        let path = &paths[c];
        let length = path.length();
        for k in 0..steps {
            let (f0, f1) = (k as f64 / steps as f64, (k + 1) as f64 / steps as f64);
            let samples: Vec<Sample> = times
                .iter()
                .map(|&time| {
                    let turn = params.number(&["rotation"], None, time, 0.0) / 360.0;
                    let start = (base + turn).rem_euclid(1.0) * length;
                    let (mut s0, mut s1) = (start + each * f0, start + each * f1);
                    let mut shown = true;
                    if path.closed {
                        s0 = s0.rem_euclid(length);
                        s1 = s0 + each * (f1 - f0);
                        if s1 > length {
                            s1 = length;
                        }
                    } else if s0 >= length {
                        shown = false;
                    }
                    let alpha = opacity_at((f0 + f1) * 0.5) * color.a * layer_opacity(layer, time);
                    bar(
                        &space,
                        time,
                        path.at(s0),
                        path.at(s1.min(length)),
                        width,
                        color,
                        if shown { alpha } else { 0.0 },
                    )
                })
                .collect();
            if samples.iter().all(|sample| sample.alpha <= 0.0) {
                continue;
            }
            let mut sprite = OsbSprite::new(texture.clone(), OsbOrigin::Centre);
            write_track(&mut sprite, &samples, color != Color4::WHITE, false);
            sprites.push(sprite);
        }
    }
    Ok(Generated {
        sprites,
        composite_original: composite,
        notes: Vec::new(),
    })
}
