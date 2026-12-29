//! Deterministic SplitMix64 and value-noise primitives for expressions.

/// A deterministic SplitMix64 generator.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct SplitMix64 {
    state: u64,
}

impl SplitMix64 {
    pub fn new(seed: u64) -> Self {
        SplitMix64 { state: seed }
    }

    pub fn state(&self) -> u64 {
        self.state
    }

    pub fn next_u64(&mut self) -> u64 {
        self.state = self.state.wrapping_add(0x9e37_79b9_7f4a_7c15);
        let mut z = self.state;
        z = (z ^ (z >> 30)).wrapping_mul(0xbf58_476d_1ce4_e5b9);
        z = (z ^ (z >> 27)).wrapping_mul(0x94d0_49bb_1331_11eb);
        z ^ (z >> 31)
    }

    /// A uniform number in `[0, 1)`.
    pub fn next_unit(&mut self) -> f64 {
        ((self.next_u64() >> 11) as f64) / ((1u64 << 53) as f64)
    }

    /// A standard normal number by Box-Muller.
    pub fn next_gauss(&mut self) -> f64 {
        let u1 = self.next_unit().max(1e-12);
        let u2 = self.next_unit();
        (-2.0 * u1.ln()).sqrt() * (std::f64::consts::TAU * u2).cos()
    }
}

/// Hash a seed with an arbitrary slice of values.
pub fn mix_seed(seed: u64, parts: &[u64]) -> u64 {
    let mut state = SplitMix64::new(seed);
    let mut hash = state.next_u64();
    for part in parts {
        state = SplitMix64::new(hash ^ part.wrapping_mul(0x9e37_79b9_7f4a_7c15));
        let next = state.next_u64();
        hash = next ^ hash.rotate_left(27);
    }
    hash
}

/// Hash a time value's canonical bits.
pub fn mix_time(seed: u64, time: f64) -> u64 {
    mix_seed(seed, &[time.to_bits()])
}

fn hash_unit(seed: u64, index: i64) -> f64 {
    let mut rng = SplitMix64::new(mix_seed(seed, &[index as u64]));
    rng.next_unit()
}

fn smoothstep(t: f64) -> f64 {
    let t = t.clamp(0.0, 1.0);
    t * t * (3.0 - 2.0 * t)
}

/// Smooth value noise in `[0, 1]` for a 1D coordinate.
pub fn value_noise_1d(seed: u64, x: f64) -> f64 {
    let floor = x.floor();
    let index = floor as i64;
    let frac = x - floor;
    let a = hash_unit(seed, index);
    let b = hash_unit(seed, index.wrapping_add(1));
    a + (b - a) * smoothstep(frac)
}

/// Smooth value noise in `[0, 1]` for a 2D coordinate.
pub fn value_noise_2d(seed: u64, x: f64, y: f64) -> f64 {
    let (fx, fy) = (x.floor(), y.floor());
    let (ix, iy) = (fx as i64, fy as i64);
    let (tx, ty) = (smoothstep(x - fx), smoothstep(y - fy));
    let corner = |dx: i64, dy: i64| {
        let key = mix_seed(
            seed,
            &[ix.wrapping_add(dx) as u64, iy.wrapping_add(dy) as u64],
        );
        SplitMix64::new(key).next_unit()
    };
    let top = corner(0, 0) + (corner(1, 0) - corner(0, 0)) * tx;
    let bottom = corner(0, 1) + (corner(1, 1) - corner(0, 1)) * tx;
    top + (bottom - top) * ty
}

/// Smooth value noise in `[0, 1]` for a 3D coordinate.
pub fn value_noise_3d(seed: u64, x: f64, y: f64, z: f64) -> f64 {
    let (fx, fy, fz) = (x.floor(), y.floor(), z.floor());
    let (ix, iy, iz) = (fx as i64, fy as i64, fz as i64);
    let (tx, ty, tz) = (smoothstep(x - fx), smoothstep(y - fy), smoothstep(z - fz));
    let corner = |dx: i64, dy: i64, dz: i64| {
        let key = mix_seed(
            seed,
            &[
                ix.wrapping_add(dx) as u64,
                iy.wrapping_add(dy) as u64,
                iz.wrapping_add(dz) as u64,
            ],
        );
        SplitMix64::new(key).next_unit()
    };
    let x00 = corner(0, 0, 0) + (corner(1, 0, 0) - corner(0, 0, 0)) * tx;
    let x10 = corner(0, 1, 0) + (corner(1, 1, 0) - corner(0, 1, 0)) * tx;
    let x01 = corner(0, 0, 1) + (corner(1, 0, 1) - corner(0, 0, 1)) * tx;
    let x11 = corner(0, 1, 1) + (corner(1, 1, 1) - corner(0, 1, 1)) * tx;
    let y0 = x00 + (x10 - x00) * ty;
    let y1 = x01 + (x11 - x01) * ty;
    y0 + (y1 - y0) * tz
}

/// Deterministic default seed for a layer/property/dimension tuple.
pub fn property_seed(layer: &str, property: &str, dimension: usize) -> u64 {
    let mut hash = 0xcbf2_9ce4_8422_2325u64;
    for byte in layer
        .bytes()
        .chain([0])
        .chain(property.bytes())
        .chain([0])
        .chain((dimension as u32).to_le_bytes())
    {
        hash ^= u64::from(byte);
        hash = hash.wrapping_mul(0x0000_0100_0000_01b3);
    }
    mix_seed(hash, &[dimension as u64])
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn splitmix_is_stable_and_bounded() {
        let mut first = SplitMix64::new(42);
        let a = first.next_unit();
        let mut second = SplitMix64::new(42);
        assert_eq!(a, second.next_unit());
        for value in [first.next_unit(), second.next_unit()] {
            assert!((0.0..1.0).contains(&value));
        }
        let noise = value_noise_1d(7, 1.25);
        assert!((0.0..=1.0).contains(&noise));
        assert_eq!(noise, value_noise_1d(7, 1.25));
        assert_ne!(value_noise_1d(7, 1.25), value_noise_1d(7, 2.25));
        assert_ne!(value_noise_1d(7, 1.25), value_noise_1d(8, 1.25));
        assert!((0.0..=1.0).contains(&value_noise_2d(3, 0.2, 0.4)));
        assert!((0.0..=1.0).contains(&value_noise_3d(3, 0.2, 0.4, 0.9)));
        assert_ne!(
            property_seed("a", "opacity", 0),
            property_seed("b", "opacity", 0)
        );
    }
}
