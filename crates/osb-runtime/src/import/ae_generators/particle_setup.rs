//! What CC Particle World, CC Particle Systems II and CC Mr. Mercury read
//! from their parameters: the physics ([`Phys`]) and the Particle group's look,
//! with EffectCraft's units and defaults (`effects/sim/particle_fx.rs`, MIT OR
//! Apache-2.0; see `THIRD_PARTY_NOTICES.md`). Mr. Mercury runs the same engine
//! (10 blobs per second per unit of Birth Rate) and draws each blob as a round
//! sprite of the layer's colour; the blobs do not merge.

use super::params::Params;
use super::particle_sim::{Particle, Phys};
use super::{GeneratorInput, GeneratorKind};

/// The Particle group: how a particle looks over its life.
pub(super) struct Look {
    pub(super) birth: [f64; 3],
    pub(super) death: [f64; 3],
    /// Particle World's Custom Color Map stops (0, 25, 50, 75, 100 %).
    pub(super) custom: Option<[[f64; 3]; 5]>,
    birth_size: f32,
    death_size: f32,
    size_variation: f32,
    max_opacity: f32,
    opacity_map: i64,
}

fn rgb(color: crate::math::Color4) -> [f64; 3] {
    [color.r, color.g, color.b]
}

impl Look {
    /// Opacity (0..1) at life fraction `u` for Opacity Map option `map`.
    pub(super) fn opacity_at(map: i64, u: f32) -> f32 {
        match map {
            1 => 1.0,
            2 => u,
            3 => 1.0 - u,
            _ => (u * 20.0).min(1.0) * ((1.0 - u) * 5.0).min(1.0),
        }
    }

    /// Colour, opacity and size of `q`.
    pub(super) fn at(&self, q: &Particle) -> ([f64; 3], f32, f32) {
        let u = (q.age / q.life.max(1e-4)).clamp(0.0, 1.0);
        let size = (self.birth_size + (self.death_size - self.birth_size) * u)
            * (1.0 + self.size_variation * (q.rnd * 2.0 - 1.0));
        let lerp =
            |a: [f64; 3], b: [f64; 3], t: f64| std::array::from_fn(|k| a[k] + (b[k] - a[k]) * t);
        let color = match &self.custom {
            Some(stops) => {
                let x = f64::from(u) * 4.0;
                let i = (x.floor() as usize).min(3);
                lerp(stops[i], stops[i + 1], x - i as f64)
            }
            None => lerp(self.birth, self.death, f64::from(u)),
        };
        (
            color,
            self.max_opacity * Self::opacity_at(self.opacity_map, u),
            size.max(0.0),
        )
    }
}

/// Everything the emitter reads from its parameters.
pub(super) struct Setup {
    pub(super) phys: Phys,
    pub(super) look: Look,
    /// Particle Type (Mr. Mercury: Faded Sphere).
    pub(super) kind: i64,
    /// Particles per second per unit of Birth Rate.
    pub(super) rate_unit: f64,
    /// Birth Rate when the effect has none.
    pub(super) default_rate: f64,
    /// Drawn radius per unit of size, in layer heights (Particle Systems II,
    /// Mr. Mercury).
    pub(super) size_unit: f64,
    pub(super) world: bool,
    pub(super) additive: bool,
    pub(super) composite: bool,
}

pub(super) fn setup(input: &GeneratorInput<'_>, params: &Params<'_>, layer_height: f64) -> Setup {
    if input.kind == GeneratorKind::MrMercury {
        return mercury(input, params, layer_height);
    }
    let at = input.layer.start_time;
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default) as f32;
    let world = input.kind == GeneratorKind::ParticleWorld;
    let seed = (input.seed as u32).wrapping_mul(0x9e37_79b9);
    let color = |aliases: &[&str], r, g, b| {
        rgb(params.color(aliases, None, at, crate::math::Color4::new(r, g, b, 1.0)))
    };
    let look = Look {
        birth: color(&["particle/birthColor", "birthColor"], 1.0, 1.0, 0.0),
        death: color(&["particle/deathColor", "deathColor"], 0.6, 0.0, 0.0),
        custom: (world && params.choice(&["particle/colorMap", "colorMap"], None, 0) == 1).then(
            || {
                [
                    color(
                        &["particle/customColorMap/colorAtBirth", "colorAtBirth"],
                        1.0,
                        1.0,
                        0.0,
                    ),
                    color(
                        &["particle/customColorMap/colorAt25", "colorAt25%"],
                        1.0,
                        0.75,
                        0.0,
                    ),
                    color(
                        &["particle/customColorMap/colorAt50", "colorAt50%"],
                        1.0,
                        0.4,
                        0.0,
                    ),
                    color(
                        &["particle/customColorMap/colorAt75", "colorAt75%"],
                        0.8,
                        0.15,
                        0.0,
                    ),
                    color(
                        &["particle/customColorMap/colorAtDeath", "colorAtDeath"],
                        0.6,
                        0.0,
                        0.0,
                    ),
                ]
            },
        ),
        birth_size: n(
            &["particle/birthSize", "birthSize"],
            if world { 0.2 } else { 0.5 },
        ),
        death_size: n(
            &["particle/deathSize", "deathSize"],
            if world { 0.2 } else { 1.5 },
        ),
        size_variation: n(&["particle/sizeVariation", "sizeVariation"], 0.0) / 100.0,
        max_opacity: n(&["particle/maxOpacity", "maxOpacity"], 75.0) / 100.0,
        opacity_map: params.choice(&["particle/opacityMap", "opacityMap"], None, 0),
    };
    let anim = params
        .choice(&["physics/animation", "animation"], None, 0)
        .clamp(0, 9) as u32;
    let extra = n(&["physics/extra", "extra"], 1.0);
    let phys = if world {
        let g = n(&["physics/gravity", "gravity"], 0.5);
        Phys {
            life: n(&["longevity"], 1.0).max(0.0),
            radius: [
                n(&["producer/radiusX", "radiusX"], 0.025).max(0.0),
                n(&["producer/radiusY", "radiusY"], 0.025).max(0.0),
                n(&["producer/radiusZ", "radiusZ"], 0.025).max(0.0),
            ],
            anim,
            speed: n(&["physics/velocity", "velocity"], 1.0) * 0.5,
            gravity: [
                n(&["physics/gravityVector/gravityX", "gravityX"], 0.0) * g,
                n(&["physics/gravityVector/gravityY", "gravityY"], 1.0) * g,
                n(&["physics/gravityVector/gravityZ", "gravityZ"], 0.0) * g,
            ],
            resistance: n(&["physics/resistance", "resistance"], 0.0).max(0.0),
            axis: [
                n(&["physics/directionAxis/axisX", "axisX"], 0.0),
                n(&["physics/directionAxis/axisY", "axisY"], -1.0),
                n(&["physics/directionAxis/axisZ", "axisZ"], 0.0),
            ],
            extra,
            extra_angle: n(&["physics/extraAngle", "extraAngle"], 360.0),
            seed: (n(&["extras/randomSeed", "randomSeed"], 0.0) as u32).wrapping_mul(0x9e37_79b9)
                ^ seed,
            flat: false,
        }
    } else {
        let unit = layer_height.max(1.0) as f32;
        let direction = n(&["physics/direction", "direction"], 0.0).to_radians();
        Phys {
            life: n(&["longevity"], 1.0).max(0.0),
            radius: [
                n(&["producer/radiusX", "radiusX"], 0.0).max(0.0) / unit,
                n(&["producer/radiusY", "radiusY"], 0.0).max(0.0) / unit,
                0.0,
            ],
            anim,
            speed: n(&["physics/velocity", "velocity"], 2.0) * 0.25,
            gravity: [0.0, n(&["physics/gravity", "gravity"], 1.0) * 0.5, 0.0],
            resistance: n(&["physics/resistance", "resistance"], 0.0).max(0.0),
            // After Effects angles: 0° is up, clockwise.
            axis: [direction.sin(), -direction.cos(), 0.0],
            extra,
            extra_angle: 45.0 * extra,
            seed: (n(&["randomSeed"], 0.0) as u32).wrapping_mul(0x85eb_ca6b) ^ seed,
            flat: true,
        }
    };
    let mode = params.choice(&["particle/transferMode", "transferMode"], None, 0);
    Setup {
        phys,
        look,
        kind: params.choice(&["particle/particleType", "particleType"], None, 0),
        rate_unit: if world { 120.0 } else { 60.0 },
        default_rate: if world { 0.5 } else { 2.0 },
        size_unit: 0.02,
        world,
        additive: matches!(mode, 1 | 2),
        composite: world
            && params.flag(
                &["extras/compositeWithOriginal", "compositeWithOriginal"],
                None,
                false,
            ),
    }
}

/// CC Mr. Mercury: Particle Systems II's engine with its own units.
fn mercury(input: &GeneratorInput<'_>, params: &Params<'_>, layer_height: f64) -> Setup {
    let at = input.layer.start_time;
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default) as f32;
    let unit = layer_height.max(1.0) as f32;
    let direction = n(&["direction"], 0.0).to_radians();
    let extra = n(&["extra"], 1.0);
    let color = super::closed_form::source_color(input.layer, [0.7, 0.7, 0.75]);
    Setup {
        phys: Phys {
            life: n(&["longevity"], 2.0).max(0.0),
            radius: [
                n(&["radiusX"], 50.0).max(0.0) / unit,
                n(&["radiusY"], 50.0).max(0.0) / unit,
                0.0,
            ],
            anim: params.choice(&["animation"], None, 0).clamp(0, 9) as u32,
            speed: n(&["velocity"], 1.0) * 0.3,
            gravity: [0.0, n(&["gravity"], 0.5) * 0.5, 0.0],
            resistance: n(&["resistance"], 0.0).max(0.0),
            axis: [direction.sin(), -direction.cos(), 0.0],
            extra,
            extra_angle: 45.0 * extra,
            seed: (input.seed as u32).wrapping_mul(0xc2b2_ae35),
            flat: true,
        },
        look: Look {
            birth: color,
            death: color,
            custom: None,
            birth_size: n(&["blobBirthSize"], 0.5),
            death_size: n(&["blobDeathSize"], 0.25),
            size_variation: 0.0,
            max_opacity: (n(&["shading/materialOpacity", "materialOpacity"], 100.0) / 100.0)
                .clamp(0.0, 1.0),
            opacity_map: 1,
        },
        kind: 1,
        rate_unit: 10.0,
        default_rate: 1.0,
        size_unit: 0.08,
        world: false,
        additive: false,
        composite: false,
    }
}
