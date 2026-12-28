//! The stepped particle engine behind [`super::particles`], ported from
//! EffectCraft's `effects/sim/engine.rs` (MIT OR Apache-2.0; see
//! `THIRD_PARTY_NOTICES.md`): hash noise, seeded spawns in the producer
//! ellipsoid, and the Animation modes' forces.
/// Simulation steps per second.
pub(super) const SPS: f64 = 60.0;

/// EffectCraft's deterministic hash in `0..1`.
pub(super) fn hash(a: u32, b: u32, seed: u32) -> f32 {
    let mut h =
        a.wrapping_mul(0x8da6_b343) ^ b.wrapping_mul(0xd816_3841) ^ seed.wrapping_mul(0xcb1a_b31f);
    h ^= h >> 13;
    h = h.wrapping_mul(0x5bd1_e995);
    h ^= h >> 15;
    (h & 0x00ff_ffff) as f32 / 16_777_216.0
}

/// [`hash`] in `-1..1`.
pub(super) fn signed_hash(a: u32, b: u32, seed: u32) -> f32 {
    hash(a, b, seed) * 2.0 - 1.0
}

fn lattice(x: i32, y: i32, z: i32, seed: u32) -> f32 {
    let mut h = (x as u32).wrapping_mul(0x27d4_eb2d)
        ^ (y as u32).wrapping_mul(0x1656_67b1)
        ^ (z as u32).wrapping_mul(0x9e37_79b9)
        ^ seed.wrapping_mul(0x85eb_ca6b);
    h ^= h >> 15;
    h = h.wrapping_mul(0x2c1b_3c6d);
    h ^= h >> 12;
    h = h.wrapping_mul(0x297a_2d39);
    h ^= h >> 15;
    (h & 0xffff) as f32 / 65535.0
}

/// EffectCraft's 3D value noise in `0..1` (quintic fade on every axis).
pub(super) fn value_noise(x: f32, y: f32, z: f32, seed: u32) -> f32 {
    let fade = |t: f32| t * t * t * (t * (t * 6.0 - 15.0) + 10.0);
    let cell = |c: f32| {
        let c = c.clamp(-1.0e6, 1.0e6);
        (c.floor() as i32, c - c.floor())
    };
    let ((ix, fx), (iy, fy), (iz, fz)) = (cell(x), cell(y), cell(z));
    let (u, v, w) = (fade(fx), fade(fy), fade(fz));
    let l = |a: f32, b: f32, t: f32| a + (b - a) * t;
    let c = |dx, dy, dz| lattice(ix + dx, iy + dy, iz + dz, seed);
    let a = l(
        l(c(0, 0, 0), c(1, 0, 0), u),
        l(c(0, 1, 0), c(1, 1, 0), u),
        v,
    );
    let b = l(
        l(c(0, 0, 1), c(1, 0, 1), u),
        l(c(0, 1, 1), c(1, 1, 1), u),
        v,
    );
    l(a, b, w)
}

fn norm3(v: [f32; 3]) -> [f32; 3] {
    let l = (v[0] * v[0] + v[1] * v[1] + v[2] * v[2]).sqrt();
    if l > 1e-9 {
        [v[0] / l, v[1] / l, v[2] / l]
    } else {
        [0.0, -1.0, 0.0]
    }
}

fn rand_dir(i: u32, k: u32, seed: u32, flat: bool) -> [f32; 3] {
    if flat {
        let a = hash(i, k, seed) * std::f32::consts::TAU;
        return [a.cos(), a.sin(), 0.0];
    }
    let z = signed_hash(i, k, seed);
    let a = hash(i, k + 1, seed) * std::f32::consts::TAU;
    let r = (1.0 - z * z).max(0.0).sqrt();
    [r * a.cos(), r * a.sin(), z]
}

/// Physics in world units (y down).
#[derive(Debug, Clone, Copy)]
pub(super) struct Phys {
    pub(super) life: f32,
    pub(super) radius: [f32; 3],
    pub(super) anim: u32,
    pub(super) speed: f32,
    pub(super) gravity: [f32; 3],
    pub(super) resistance: f32,
    pub(super) axis: [f32; 3],
    pub(super) extra: f32,
    pub(super) extra_angle: f32,
    pub(super) seed: u32,
    pub(super) flat: bool,
}

#[derive(Debug, Clone)]
pub(super) struct Particle {
    pub(super) p: [f32; 3],
    pub(super) v: [f32; 3],
    pub(super) age: f32,
    pub(super) life: f32,
    pub(super) rnd: f32,
    pub(super) id: u32,
}

impl Phys {
    pub(super) fn spawn(&self, id: u32, producer: [f32; 3]) -> Particle {
        let seed = self.seed;
        let u = rand_dir(id, 1, seed, self.flat);
        let rr = hash(id, 3, seed).powf(if self.flat { 0.5 } else { 1.0 / 3.0 });
        let mut p: [f32; 3] = std::array::from_fn(|k| producer[k] + u[k] * self.radius[k] * rr);
        if self.flat {
            p[2] = 0.0;
        }
        let ax = norm3(self.axis);
        let j = rand_dir(id, 5, seed, self.flat);
        let dir = match self.anim {
            1 | 9 => norm3([
                ax[0] + j[0] * 0.08,
                ax[1] + j[1] * 0.08,
                ax[2] + j[2] * 0.08,
            ]),
            2 => {
                let k =
                    (self.extra_angle.to_radians() * 0.5).tan().abs().min(20.0) * hash(id, 8, seed);
                norm3([ax[0] + j[0] * k, ax[1] + j[1] * k, ax[2] + j[2] * k])
            }
            5 => [j[0], 0.0, if self.flat { 0.0 } else { j[2] }],
            6 => norm3([j[0] * 0.25, -1.0, j[2] * 0.25]),
            7 => norm3([1.0, j[1] * 0.05, j[2] * 0.05]),
            _ => j,
        };
        let sp = self.speed * (0.5 + 0.5 * hash(id, 9, seed));
        let mut v = [dir[0] * sp, dir[1] * sp, dir[2] * sp];
        if self.flat {
            v[2] = 0.0;
        }
        let life = self.life * (0.8 + 0.4 * hash(id, 10, seed));
        let mut particle = Particle {
            p,
            v,
            age: 0.0,
            life,
            rnd: hash(id, 11, seed),
            id,
        };
        // Sub-step birth offset keeps continuous streams smooth.
        let frac = hash(id, 12, seed) * (1.0 / SPS) as f32;
        for k in 0..3 {
            particle.p[k] += particle.v[k] * frac;
        }
        particle.age = frac;
        particle
    }

    /// Moves and ages one particle by one step (`t`: layer seconds).
    pub(super) fn advance(&self, q: &mut Particle, t: f32, producer: [f32; 3]) {
        let dt = (1.0 / SPS) as f32;
        let mut drag = self.resistance;
        if self.anim == 3 {
            drag += 3.0 * self.extra.max(0.1);
        }
        let damp = (-drag * dt).exp();
        let seed = self.seed;
        let mut a = self.gravity;
        match self.anim {
            4 => {
                let (dx, dz) = (q.p[0] - producer[0], q.p[2] - producer[2]);
                let k = 4.0 * self.extra;
                a[0] += -dz * k;
                a[2] += dx * k;
                if self.flat {
                    let dy = q.p[1] - producer[1];
                    a[0] += -dy * k;
                    a[1] += dx * k;
                }
            }
            5 => {
                let (dx, dy) = (q.p[0] - producer[0], q.p[1] - producer[1]);
                let k = 6.0 * self.extra;
                a[0] += -dy * k - dx * 2.0;
                a[1] += dx * k - dy * 2.0;
            }
            6 => {
                let n = value_noise(q.p[0] * 8.0, q.p[1] * 8.0, t * 3.0, seed) - 0.5;
                a[0] += n * 4.0 * self.extra;
                a[1] -= self.gravity[1] * 1.5 + 0.3 * self.extra;
            }
            8 | 9 => {
                let f = 6.0 * self.extra;
                a[0] += (value_noise(q.p[0] * 5.0, q.p[1] * 5.0, q.p[2] * 5.0 + t, seed) - 0.5) * f;
                a[1] += (value_noise(q.p[0] * 5.0 + 17.0, q.p[1] * 5.0, q.p[2] * 5.0 + t, seed)
                    - 0.5)
                    * f;
                if !self.flat {
                    a[2] +=
                        (value_noise(q.p[0] * 5.0, q.p[1] * 5.0 + 31.0, q.p[2] * 5.0 + t, seed)
                            - 0.5)
                            * f;
                }
            }
            _ => {}
        }
        for k in 0..3 {
            q.v[k] = (q.v[k] + a[k] * dt) * damp;
            q.p[k] += q.v[k] * dt;
        }
        if self.flat {
            q.p[2] = 0.0;
            q.v[2] = 0.0;
        }
        q.age += dt;
    }
}
