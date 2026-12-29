//! Scribble as bar sprites along its zig-zag strokes.
//!
//! Ports EffectCraft's Scribble (`effects/src/generate3/paths.rs`
//! `scribble_plan` and `raster.rs` `scan_runs`, MIT OR Apache-2.0; see
//! `THIRD_PARTY_NOTICES.md`): scan lines at Angle, Spacing apart (with
//! Spacing Variation), cut by the masks' Fill Type (Inside, or an Edge Width
//! band), with Path Overlap, are chained into zig-zags whose turns bulge by
//! Curviness, then trimmed by Start / End (all strokes or each one). Wiggle
//! Type re-randomises the strokes Wiggles/Second times a second (Jumpy) or
//! blends between them (Smooth). Every frame the strokes are rebuilt and
//! segment `k` is drawn by the same bar sprite; past the sprite cap the
//! strokes keep fewer points. End caps and joins are not reproduced (bars
//! overlap by half their width), nor Reveal Original Image.

use crate::math::{Color4, Vec2};

use super::closed_form::{frames, layer_opacity};
use super::params::{LayerSpace, Params};
use super::particle_sim::hash;
use super::path_geometry::{mask_paths, Path};
use super::track::{Sample, Slots};
use super::{Generated, GeneratorInput, TextureKind, TextureSource};

/// A mask outline (layer pixels) and whether it is inverted.
type Poly = (Vec<Vec2>, bool);

/// The runs (start, end along `d`) of the fill region on the line `n·p = s`.
fn scan_runs(polys: &[Poly], fill: i64, ew: f64, d: Vec2, n: Vec2, s: f64) -> Vec<(f64, f64)> {
    let dot = |p: Vec2, q: Vec2| p.x * q.x + p.y * q.y;
    let mut out = Vec::new();
    for (pts, inverted) in polys {
        let m = pts.len();
        if m < 2 {
            continue;
        }
        // Crossings: (position along d, |sin| of the crossing angle).
        let mut xs: Vec<(f64, f64)> = Vec::new();
        for i in 0..m {
            let (a, b) = (pts[i], pts[(i + 1) % m]);
            let (na, nb) = (dot(a, n) - s, dot(b, n) - s);
            if (na > 0.0) == (nb > 0.0) {
                continue;
            }
            let q = a + (b - a) * (na / (na - nb));
            let e = b - a;
            let sin = (dot(e, n) / e.length().max(1e-9)).abs().max(0.2);
            xs.push((dot(q, d), sin));
        }
        xs.sort_by(|a, b| a.0.total_cmp(&b.0));
        let area: f64 = (0..m)
            .map(|i| pts[i].x * pts[(i + 1) % m].y - pts[(i + 1) % m].x * pts[i].y)
            .sum();
        let left_is_inside = area < 0.0;
        let mode = match fill {
            4 if left_is_inside => 2,
            4 => 3,
            5 if left_is_inside => 3,
            5 => 2,
            f => f,
        };
        let mode = if *inverted && mode == 0 { 6 } else { mode };
        for (k, &(t, sin)) in xs.iter().enumerate() {
            let entering = k % 2 == 0;
            let l = ew / sin;
            match mode {
                0 if entering && k + 1 < xs.len() => out.push((t, xs[k + 1].0)),
                1 => out.push((t - l * 0.5, t + l * 0.5)),
                2 => out.push(if entering { (t, t + l) } else { (t - l, t) }),
                3 => out.push(if entering { (t - l, t) } else { (t, t + l) }),
                _ => {}
            }
        }
        if mode == 6 {
            let lo = pts.iter().map(|q| dot(*q, d)).fold(f64::INFINITY, f64::min) - ew;
            let hi = pts
                .iter()
                .map(|q| dot(*q, d))
                .fold(f64::NEG_INFINITY, f64::max)
                + ew;
            let mut cur = lo;
            for pair in xs.chunks(2) {
                out.push((cur, pair[0].0));
                cur = pair.get(1).map_or(hi, |v| v.0);
            }
            out.push((cur, hi));
        }
    }
    out.sort_by(|a, b| a.0.total_cmp(&b.0));
    let mut merged: Vec<(f64, f64)> = Vec::with_capacity(out.len());
    for (a, b) in out {
        match merged.last_mut() {
            Some(last) if a <= last.1 => last.1 = last.1.max(b),
            _ => merged.push((a, b)),
        }
    }
    merged
}

/// Chaikin corner cutting of an open polyline (ends kept).
fn chaikin(points: &[Vec2], iterations: usize) -> Vec<Vec2> {
    let mut cur = points.to_vec();
    for _ in 0..iterations {
        if cur.len() < 3 {
            return cur;
        }
        let mut next = Vec::with_capacity(cur.len() * 2);
        next.push(cur[0]);
        for w in cur.windows(2) {
            next.push(w[0] * 0.75 + w[1] * 0.25);
            next.push(w[0] * 0.25 + w[1] * 0.75);
        }
        next.push(cur[cur.len() - 1]);
        cur = next;
    }
    cur
}

/// The masks Scribble fills: one, or all (inverted ones honoured with modes).
fn mask_polys(params: &Params<'_>, input: &GeneratorInput<'_>) -> Vec<Poly> {
    let layer = input.layer;
    let which = params.choice(&["scribble"], None, 0);
    let indices: Vec<usize> = if which == 0 {
        vec![params
            .number(&["mask"], None, layer.start_time, 1.0)
            .round()
            .max(1.0) as usize]
    } else {
        (1..=layer.masks.len()).collect()
    };
    indices
        .into_iter()
        .flat_map(|index| {
            let inverted =
                which == 2 && layer.masks.get(index - 1).is_some_and(|mask| mask.inverted);
            mask_paths(layer, index)
                .into_iter()
                .filter(|path| path.points.len() >= 3)
                .map(move |path| (path.points, inverted))
        })
        .collect()
}

/// The scribble's stroke parts (layer pixels) at `time` (ms), `t` seconds
/// into the layer.
fn strokes(params: &Params<'_>, polys: &[Poly], time: f64, t: f64, seed: u32) -> Vec<Vec<Vec2>> {
    let num = |aliases: &[&str], default: f64| params.number(aliases, None, time, default);
    let which = params.choice(&["scribble"], None, 0);
    let fill = params.choice(&["fillType"], None, 0);
    let ew = num(&["edgeOptions/edgeWidth", "edgeWidth"], 10.0).max(0.1);
    let angle = num(&["angle"], 45.0).to_radians();
    let d = Vec2::new(angle.cos(), angle.sin());
    let n = Vec2::new(-d.y, d.x);
    let width = num(&["strokeWidth"], 2.0).max(0.1);
    let opt = |id: &str, default: f64| num(&[&format!("strokeOptions/{id}"), id], default);
    let curv = opt("curviness", 50.0) / 100.0;
    let curv_var = opt("curvinessVariation", 50.0) / 100.0;
    let spacing = opt("spacing", 5.0).max(0.75).max(width * 0.25);
    let spacing_var = opt("spacingVariation", 50.0) / 100.0;
    let overlap = opt("pathOverlap", 0.0) / 100.0;
    let overlap_var = opt("pathOverlapVariation", 50.0) / 100.0;
    let start = num(&["start"], 0.0).clamp(0.0, 100.0) / 100.0;
    let end = num(&["end"], 100.0).clamp(0.0, 100.0) / 100.0;
    let sequential = params.flag(&["fillPathsSequentially"], None, true);
    let wps = num(&["wigglesPerSecond"], 5.0).max(0.0);
    let seed = num(&["randomSeed"], 1.0) as i64 as u32 ^ seed;
    let (step, frac) = match params.choice(&["wiggleType"], None, 1) {
        0 => (0u32, 0.0),
        1 => ((t * wps).floor().max(0.0) as u32, 0.0),
        _ => {
            let u = (t * wps).max(0.0);
            let f = u.fract();
            (u.floor() as u32, f * f * (3.0 - 2.0 * f))
        }
    };
    let rnd = |i: u32, k: u32| {
        let at = |step: u32| {
            f64::from(hash(
                i,
                k.wrapping_mul(31).wrapping_add(step.wrapping_mul(7919)),
                seed,
            )) * 2.0
                - 1.0
        };
        let a = at(step);
        if frac > 0.0 {
            a + (at(step + 1) - a) * frac
        } else {
            a
        }
    };
    let groups: Vec<&[Poly]> = if which == 0 || sequential {
        vec![polys]
    } else {
        polys.chunks(1).collect()
    };
    let dot = |p: Vec2, q: Vec2| p.x * q.x + p.y * q.y;
    let mut parts = Vec::new();
    for (gi, group) in groups.iter().enumerate() {
        let normals = group
            .iter()
            .flat_map(|(pts, _)| pts.iter().map(|q| dot(*q, n)));
        let (lo, hi) = normals.fold((f64::INFINITY, f64::NEG_INFINITY), |(lo, hi), v| {
            (lo.min(v), hi.max(v))
        });
        let (lo, hi) = (lo - ew, hi + ew);
        // Chains of zig-zags: each run joins the nearest chain that ended on
        // the previous scan line.
        let mut chains: Vec<(Vec<Vec2>, u32)> = Vec::new();
        let mut s = lo + spacing * 0.5;
        let mut li = 0u32;
        let reach = spacing * 3.0 + ew;
        while s < hi && li < 20_000 {
            for (ri, (a, b)) in scan_runs(group, fill, ew, d, n, s).into_iter().enumerate() {
                let k = (gi as u32) << 20 | ri as u32;
                let ov = |j: u32| {
                    spacing * (overlap + overlap_var * rnd(li, k * 4 + j) * 0.5).max(-0.45)
                };
                let (a, b) = (a - ov(0), b + ov(1));
                if b <= a {
                    continue;
                }
                let (pa, pb) = (d * a + n * s, d * b + n * s);
                let best = chains
                    .iter()
                    .enumerate()
                    .filter(|(_, chain)| li > 0 && chain.1 == li - 1)
                    .map(|(i, chain)| {
                        let last = *chain.0.last().unwrap_or(&pa);
                        (i, (last - pa).length().min((last - pb).length()))
                    })
                    .filter(|&(_, dd)| dd < reach)
                    .min_by(|x, y| x.1.total_cmp(&y.1));
                match best {
                    Some((ci, _)) => {
                        let last = *chains[ci].0.last().unwrap_or(&pa);
                        let (p0, p1, dir) = if (last - pa).length() <= (last - pb).length() {
                            (pa, pb, -1.0)
                        } else {
                            (pb, pa, 1.0)
                        };
                        let c = (curv + curv_var * rnd(li, k * 4 + 2) * 0.5).max(0.0);
                        let mid = (last + p0) * 0.5 + d * (dir * c * spacing);
                        let chain = &mut chains[ci];
                        chain.0.extend([mid, p0, p1]);
                        chain.1 = li;
                    }
                    None => chains.push((vec![pa, pb], li)),
                }
            }
            s += spacing * (1.0 + spacing_var * rnd(li, 3) * 0.5).max(0.25);
            li += 1;
        }
        let lines: Vec<Path> = chains
            .into_iter()
            .filter_map(|(z, _)| Path::new(if curv > 0.0 { chaikin(&z, 2) } else { z }, false))
            .collect();
        let each = params.choice(&["startEndApplyTo"], None, 0) == 1;
        let total: f64 = lines.iter().map(Path::length).sum();
        let mut before = 0.0;
        for line in lines {
            let len = line.length();
            let (s0, s1) = if each {
                (len * start, len * end)
            } else {
                (
                    (total * start - before).clamp(0.0, len),
                    (total * end - before).clamp(0.0, len),
                )
            };
            before += len;
            if s1 > s0 {
                parts.push(trimmed(&line, s0, s1));
            }
        }
    }
    parts
}

/// The stretch `s0..s1` of `path`.
fn trimmed(path: &Path, s0: f64, s1: f64) -> Vec<Vec2> {
    let mut out = vec![path.at(s0)];
    for (point, mark) in path.points.iter().zip(&path.marks) {
        if *mark > s0 && *mark < s1 {
            out.push(*point);
        }
    }
    out.push(path.at(s1));
    out
}

/// Every `k`-th point of `points` (ends kept).
fn thinned(points: &[Vec2], k: usize) -> Vec<Vec2> {
    let mut out: Vec<Vec2> = points.iter().step_by(k.max(1)).copied().collect();
    if let Some(last) = points.last() {
        if out.last() != Some(last) {
            out.push(*last);
        }
    }
    out
}

/// Scribble.
pub(super) fn scribble(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let composite = match params.choice(&["composite"], None, 1) {
        0 => true,
        1 => false,
        _ => return Err("Reveal Original Image paints with the layer's pixels".to_string()),
    };
    let polys = mask_polys(&params, input);
    if polys.is_empty() {
        return Err("the scribbled mask has no closed path".to_string());
    }
    let space = LayerSpace::of(input.comp, layer);
    let texture = textures.texture(TextureKind::Bar)?;
    let size = TextureKind::Bar.size();
    let cap = input.max_sprites.max(1);
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let mut slots = Slots::default();
    let mut thinned_by = 1usize;
    let mut colored = false;
    for t in frames(0.0, duration, input.frame_rate) {
        let time = layer.start_time + t * 1000.0;
        let color = params.color(&["color"], None, time, Color4::new(1.0, 0.0, 0.0, 1.0));
        colored |= color != Color4::WHITE;
        let alpha =
            params.number(&["opacity"], None, time, 100.0) / 100.0 * layer_opacity(layer, time);
        let width = params.number(&["strokeWidth"], None, time, 2.0).max(0.1);
        let mut parts = strokes(&params, &polys, time, t, input.seed as u32);
        let count: usize = parts.iter().map(|part| part.len().saturating_sub(1)).sum();
        if count > cap {
            let k = count.div_ceil(cap) + 1;
            thinned_by = thinned_by.max(k);
            parts = parts.iter().map(|part| thinned(part, k)).collect();
        }
        let samples: Vec<Sample> = parts
            .iter()
            .flat_map(|part| part.windows(2))
            .take(cap)
            .map(|pair| {
                let along = pair[1] - pair[0];
                Sample {
                    time,
                    position: space.point((pair[0] + pair[1]) * 0.5),
                    scale: Vec2::new(
                        space.length(along.length() + width * 0.5) / size.x,
                        space.length(width) / size.y,
                    ),
                    rotation: along.y.atan2(along.x) + space.rotation,
                    color: [color.r, color.g, color.b],
                    alpha,
                }
            })
            .collect();
        slots.push(time, samples);
    }
    let mut notes = Vec::new();
    if thinned_by > 1 {
        notes.push(format!(
            "generator: `{}` scribble keeps every {thinned_by}th point (sprite cap)",
            layer.name
        ));
    }
    Ok(Generated {
        sprites: slots.into_sprites(&texture, colored, None),
        composite_original: composite,
        notes,
    })
}
