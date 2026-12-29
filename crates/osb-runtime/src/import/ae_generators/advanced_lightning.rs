//! Advanced Lightning as bar sprites, a glow and a core per bolt segment.
//!
//! Ports EffectCraft's Advanced Lightning (`effects/src/generate2.rs`
//! `lightning_segments`, MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`):
//! bolts grow by midpoint displacement (Turbulence, Fractal Type, Complexity)
//! seeded by Conductivity State, forking (Forking, Decay, Fork Strength /
//! Variation, Min Fork Distance, Termination Threshold), steered by Alpha
//! Obstacle, faded by Decay Main Core and Core Drain, for every Lightning
//! Type. Every frame the bolt is rebuilt; segment `k` of every frame is drawn
//! by the same two additive sprites: a core bar of the Core Color and a soft
//! glow of the Glow Color as wide as the Glow Radius on both sides. Past the
//! sprite cap neighbouring segments are joined.

use std::f64::consts::PI;

use crate::math::{Color4, Vec2};

use super::closed_form::{frames, layer_opacity};
use super::params::{LayerSpace, Params};
use super::pieces::Pixels;
use super::track::{Sample, Slots};
use super::{Generated, GeneratorInput, TextureKind, TextureSource};

/// EffectCraft's xorshift generator.
struct Rng(u64);

impl Rng {
    fn new(seed: u64) -> Rng {
        Rng(seed.wrapping_mul(0x9E37_79B9_7F4A_7C15) ^ 0xD1B5_4A32_D192_ED03 | 1)
    }

    fn f(&mut self) -> f64 {
        let mut x = self.0;
        x ^= x >> 12;
        x ^= x << 25;
        x ^= x >> 27;
        self.0 = x;
        (x.wrapping_mul(0x2545_F491_4F6C_DD1D) >> 11) as f64 / (1u64 << 53) as f64
    }

    fn s(&mut self) -> f64 {
        self.f() * 2.0 - 1.0
    }
}

/// A bolt segment: start, end (layer pixels) and intensity.
#[derive(Debug, Clone, Copy)]
pub(super) struct Seg {
    pub(super) a: Vec2,
    pub(super) z: Vec2,
    pub(super) intensity: f64,
}

/// How bolts grow.
#[derive(Clone, Copy)]
struct Cfg<'a> {
    turb: f64,
    fork: f64,
    decay: f64,
    alpha: Option<&'a Pixels>,
    obstacle: f64,
    main_only: bool,
    min_fork: f64,
    term: f64,
    shape: f64,
    fork_strength: f64,
    fork_var: f64,
}

impl Cfg<'_> {
    fn alpha_at(&self, p: Vec2) -> f64 {
        self.alpha.map_or(0.0, |pixels| pixels.sample(p)[3])
    }
}

/// Grows a branch from `a` to `z`, appending its segments (with main-core
/// flags) and forks.
#[allow(clippy::too_many_arguments)]
fn bolt(
    cfg: &Cfg<'_>,
    a: Vec2,
    z: Vec2,
    depth: u32,
    intensity: f64,
    main: bool,
    rng: &mut Rng,
    out: &mut Vec<(Seg, bool)>,
) {
    if out.len() > 20_000 {
        return;
    }
    let d = z - a;
    let len = d.length();
    if depth == 0 || len < 1.0 {
        out.push((Seg { a, z, intensity }, main));
        return;
    }
    let n = Vec2::new(-d.y, d.x) * (1.0 / len.max(1e-9));
    let mut off = rng.s() * len * 0.22 * cfg.turb * cfg.shape;
    if cfg.obstacle != 0.0 && cfg.alpha.is_some() && (main || !cfg.main_only) {
        let mid = (a + z) * 0.5;
        let (a1, a2) = (cfg.alpha_at(mid + n * off), cfg.alpha_at(mid - n * off));
        let worse = if cfg.obstacle > 0.0 { a1 > a2 } else { a1 < a2 };
        if worse && rng.f() < cfg.obstacle.abs() / 10.0 {
            off = -off;
        }
    }
    let m = (a + z) * 0.5 + n * off;
    if cfg.obstacle > 0.0 && !main && cfg.alpha_at(m) > 0.5 && rng.f() < cfg.obstacle / 10.0 {
        return;
    }
    bolt(cfg, a, m, depth - 1, intensity, main, rng, out);
    bolt(cfg, m, z, depth - 1, intensity, main, rng, out);
    if rng.f() < cfg.fork && intensity > cfg.term && len >= cfg.min_fork {
        let (s, c) = (rng.s() * 0.7).sin_cos();
        let e = m - a;
        let f = Vec2::new(e.x * c - e.y * s, e.x * s + e.y * c) * 1.2;
        let variation = if cfg.fork_var > 0.0 {
            1.0 - cfg.fork_var * rng.f()
        } else {
            1.0
        };
        let fi = intensity * (1.0 - cfg.decay) * cfg.fork_strength * 2.0 * variation;
        bolt(
            cfg,
            m,
            m + f,
            depth.saturating_sub(1),
            fi.min(1.0),
            false,
            rng,
            out,
        );
    }
}

/// The bolt's segments at time `time` (ms) on a layer of `size` pixels.
pub(super) fn segments(
    params: &Params<'_>,
    size: Vec2,
    time: f64,
    seed: u32,
    pixels: Option<&Pixels>,
) -> Vec<Seg> {
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, time, default);
    let kind = params.choice(&["lightningType"], None, 1);
    let o = params.point(&["origin"], None, time, size, Vec2::new(0.25, 0.2));
    let d = params.point(
        &["direction", "outerRadius"],
        None,
        time,
        size,
        Vec2::new(0.75, 0.8),
    );
    let turb = n(&["turbulence"], 1.0).max(0.0);
    let fork = (n(&["forking"], 25.0) / 100.0).clamp(0.0, 1.0);
    let decay = n(&["decay"], 0.3).clamp(0.0, 1.0);
    let fractal = params.choice(&["expertSettings/fractalType", "fractalType"], None, 0);
    let depth = n(&["expertSettings/complexity", "complexity"], 6.0)
        .round()
        .clamp(1.0, 12.0) as u32
        + u32::from(fractal == 2);
    let state = n(&["conductivityState"], 10.0).floor() as i64 as u64;
    let mut rng = Rng::new(state ^ (u64::from(seed) << 32));
    let obstacle = n(&["alphaObstacle"], 0.0).clamp(-10.0, 10.0);
    let cfg = Cfg {
        turb,
        fork,
        decay,
        alpha: pixels.filter(|_| obstacle != 0.0),
        obstacle,
        main_only: params.flag(
            &[
                "expertSettings/mainCoreCollisionOnly",
                "mainCoreCollisionOnly",
            ],
            None,
            false,
        ),
        min_fork: n(&["expertSettings/minForkDistance", "minForkDistance"], 0.0).max(0.0),
        term: (n(
            &[
                "expertSettings/terminationThreshold",
                "terminationThreshold",
            ],
            5.0,
        ) / 100.0)
            .clamp(0.0, 1.0),
        shape: match fractal {
            1 => 0.7,
            2 => 0.45,
            _ => 1.0,
        },
        fork_strength: (n(&["expertSettings/forkStrength", "forkStrength"], 50.0) / 100.0)
            .clamp(0.0, 1.0),
        fork_var: (n(&["expertSettings/forkVariation", "forkVariation"], 0.0) / 100.0)
            .clamp(0.0, 1.0),
    };
    let mut out = Vec::new();
    let mut go = |a: Vec2, z: Vec2, depth: u32, cfg: &Cfg<'_>, rng: &mut Rng| {
        bolt(cfg, a, z, depth, 1.0, true, rng, &mut out)
    };
    match kind {
        // Direction: towards the Direction point and beyond.
        0 => go(o, o + (d - o) * 3.0, depth, &cfg, &mut rng),
        // Breaking: more forks the further apart the points are.
        2 => {
            let f = (fork * (0.5 + (d - o).length() / size.x.max(size.y).max(1.0))).min(1.0);
            go(o, d, depth, &Cfg { fork: f, ..cfg }, &mut rng);
        }
        // Bouncy: a stronger zig-zag.
        3 => go(
            o,
            d,
            depth,
            &Cfg {
                turb: turb * 1.6,
                ..cfg
            },
            &mut rng,
        ),
        // Omni / Anywhere: four bolts out to the Outer Radius.
        4 | 5 => {
            let len = (d - o).length().max(size.x.min(size.y) * 0.25);
            for _ in 0..4 {
                let angle = rng.f() * 2.0 * PI;
                let l = if kind == 5 {
                    len * (0.3 + 0.7 * rng.f())
                } else {
                    len
                };
                let z = o + Vec2::new(angle.cos(), angle.sin()) * l;
                go(o, z, depth, &cfg, &mut rng);
            }
        }
        // Vertical: straight down to the layer's bottom.
        6 => go(o, Vec2::new(o.x, size.y), depth, &cfg, &mut rng),
        // Two-Way Strike: from both ends to the middle.
        7 => {
            let m = (o + d) * 0.5;
            let depth = depth.saturating_sub(1).max(1);
            go(o, m, depth, &cfg, &mut rng);
            go(d, m, depth, &cfg, &mut rng);
        }
        _ => go(o, d, depth, &cfg, &mut rng),
    }
    let dist = |p: Vec2| (p - o).length();
    let far = out.iter().map(|(seg, _)| dist(seg.z)).fold(1e-9, f64::max);
    if params.flag(&["decayMainCore"], None, false) {
        for (seg, _) in &mut out {
            seg.intensity *= (1.0 - decay * dist(seg.a) / far).max(0.0);
        }
    }
    let drain = (n(&["expertSettings/coreDrain", "coreDrain"], 0.0) / 100.0).clamp(0.0, 1.0);
    if drain > 0.0 {
        for (seg, main) in &mut out {
            if *main {
                seg.intensity *= (1.0 - drain * dist(seg.a) / far).max(0.0);
            }
        }
    }
    out.into_iter()
        .map(|(seg, _)| seg)
        .filter(|seg| seg.intensity > 0.0)
        .collect()
}

/// Joins neighbouring segments (the end of one is the start of the next)
/// pairwise until at most `cap` remain.
pub(super) fn coarsened(mut segs: Vec<Seg>, cap: usize) -> Vec<Seg> {
    while segs.len() > cap {
        let before = segs.len();
        let mut out: Vec<Seg> = Vec::with_capacity(before / 2 + 1);
        let mut joined_last = false;
        for seg in segs {
            match out.last_mut() {
                Some(last) if !joined_last && (last.z - seg.a).length() < 1e-6 => {
                    last.z = seg.z;
                    last.intensity = last.intensity.max(seg.intensity);
                    joined_last = true;
                }
                _ => {
                    out.push(seg);
                    joined_last = false;
                }
            }
        }
        segs = out;
        if segs.len() == before {
            // Nothing joins any more: keep the brightest.
            segs.sort_by(|x, y| y.intensity.total_cmp(&x.intensity));
            segs.truncate(cap);
        }
    }
    segs
}

/// A bar sample along `a`–`z` (layer pixels), `thickness` thick.
#[allow(clippy::too_many_arguments)]
fn bar(
    space: &LayerSpace,
    time: f64,
    a: Vec2,
    z: Vec2,
    thickness: f64,
    size: Vec2,
    color: Color4,
    alpha: f64,
) -> Sample {
    let along = z - a;
    Sample {
        time,
        position: space.point((a + z) * 0.5),
        scale: Vec2::new(
            space.length(along.length() + thickness * 0.5) / size.x,
            space.length(thickness) / size.y,
        ),
        rotation: along.y.atan2(along.x) + space.rotation,
        color: [color.r, color.g, color.b],
        alpha,
    }
}

/// Advanced Lightning.
pub(super) fn advanced_lightning(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let n = |aliases: &[&str], time: f64, default: f64| params.number(aliases, None, time, default);
    let pixels = if params.number(&["alphaObstacle"], None, at, 0.0) != 0.0 {
        Some(Pixels::of(textures, &space)?)
    } else {
        None
    };
    let glow = textures.texture(TextureKind::Beam)?;
    let bar_texture = textures.texture(TextureKind::Bar)?;
    let (glow_size, bar_size) = (TextureKind::Beam.size(), TextureKind::Bar.size());
    let cap = (input.max_sprites / 2).max(1);
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let seed = input.seed as u32;
    let (mut cores, mut glows) = (Slots::default(), Slots::default());
    let mut most = 0usize;
    for t in frames(0.0, duration, input.frame_rate) {
        let time = layer.start_time + t * 1000.0;
        let fade = layer_opacity(layer, time);
        let core_r = n(&["coreSettings/coreRadius", "coreRadius"], time, 3.0).max(0.3);
        let core_op = n(&["coreSettings/coreOpacity", "coreOpacity"], time, 75.0) / 100.0;
        let core_c = params.color(
            &["coreSettings/coreColor", "coreColor"],
            None,
            time,
            Color4::WHITE,
        );
        let glow_r = n(&["glowSettings/glowRadius", "glowRadius"], time, 50.0).max(0.0);
        let glow_op = n(&["glowSettings/glowOpacity", "glowOpacity"], time, 50.0) / 100.0;
        let glow_c = params.color(
            &["glowSettings/glowColor", "glowColor"],
            None,
            time,
            Color4::new(0.25, 0.35, 1.0, 1.0),
        );
        // The core blurred by a Gaussian of σ = Glow Radius / 3, tripled:
        // its peak relative to the core.
        let glow_peak = if glow_r > 0.5 {
            (3.0 * 2.0 * core_r / ((2.0 * PI).sqrt() * glow_r / 3.0)).min(1.0)
        } else {
            0.0
        };
        let segs = segments(&params, space.size, time, seed, pixels.as_ref());
        most = most.max(segs.len());
        let segs = coarsened(segs, cap);
        let mut core_samples = Vec::with_capacity(segs.len());
        let mut glow_samples = Vec::with_capacity(segs.len());
        for seg in &segs {
            let alpha = fade * seg.intensity.min(1.0);
            core_samples.push(bar(
                &space,
                time,
                seg.a,
                seg.z,
                2.0 * core_r + 1.0,
                bar_size,
                core_c,
                alpha * core_op,
            ));
            glow_samples.push(bar(
                &space,
                time,
                seg.a,
                seg.z,
                2.0 * glow_r + 2.0 * core_r,
                glow_size,
                glow_c,
                alpha * glow_op * glow_peak,
            ));
        }
        glows.push(time, glow_samples);
        cores.push(time, core_samples);
    }
    let span = Some((layer.start_time, layer.end_time));
    let mut sprites = glows.into_sprites(&glow, true, span);
    sprites.extend(cores.into_sprites(&bar_texture, true, span));
    let mut notes = Vec::new();
    if most > cap {
        notes.push(format!(
            "generator: `{}` joined up to {most} bolt segments into {cap} (sprite cap)",
            layer.name
        ));
    }
    Ok(Generated {
        sprites,
        composite_original: params.flag(&["compositeOnOriginal"], None, true),
        notes,
    })
}
