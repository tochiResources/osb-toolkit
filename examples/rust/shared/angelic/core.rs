// Shared constants, deterministic RNG, channels and geometry for the
// Angelic Layer storyboard pipeline.

use std::cell::RefCell;
use std::cmp::Ordering;
use std::collections::{BTreeMap, BTreeSet};

use osb_sdk::models::{Color4, OsbOrigin, Vector2};
use serde_json::{json, Value};

pub type SdkResult<T> = Result<T, osb_sdk::Error>;

pub const WIDTH: f64 = 854.0;
pub const HEIGHT: f64 = 480.0;
pub const BEAT: f64 = 454.545454545455;
pub const INT_BEAT: f64 = 454.0;
pub const AUDIO_DURATION: f64 = 321000.0;

pub struct Colors {
    pub white: Color4,
    pub black: Color4,
    pub antique_white: Color4,
    pub smoke: Color4,
    pub beige: Color4,
    pub feather1: Color4,
    pub royal_blue: Color4,
    pub feather_a: Color4,
    pub feather_b: Color4,
    pub lyrics_min: Color4,
    pub lyrics_max: Color4,
}

pub const COLOR: Colors = Colors {
    white: Color4 {
        r: 1.0,
        g: 1.0,
        b: 1.0,
        a: 1.0,
    },
    black: Color4 {
        r: 0.0,
        g: 0.0,
        b: 0.0,
        a: 1.0,
    },
    antique_white: Color4 {
        r: 250.0 / 255.0,
        g: 235.0 / 255.0,
        b: 215.0 / 255.0,
        a: 1.0,
    },
    smoke: Color4 {
        r: 0.5266665,
        g: 0.8390663,
        b: 1.0,
        a: 1.0,
    },
    beige: Color4 {
        r: 0.9137547,
        g: 0.9137547,
        b: 0.9137547,
        a: 1.0,
    },
    feather1: Color4 {
        r: 0.21321559,
        g: 0.2646741,
        b: 0.28693986,
        a: 1.0,
    },
    royal_blue: Color4 {
        r: 0.2549,
        g: 0.4118,
        b: 0.8824,
        a: 1.0,
    },
    feather_a: Color4 {
        r: 0.7372549,
        g: 0.9333334,
        b: 1.0,
        a: 0.1,
    },
    feather_b: Color4 {
        r: 0.7399999,
        g: 0.93500006,
        b: 1.0,
        a: 0.10333328,
    },
    lyrics_min: Color4 {
        r: 1.0,
        g: 1.0,
        b: 1.0,
        a: 1.0,
    },
    lyrics_max: Color4 {
        r: 120.0 / 255.0,
        g: 120.0 / 255.0,
        b: 120.0 / 255.0,
        a: 1.0,
    },
};

pub fn deg(value: f64) -> f64 {
    (value * std::f64::consts::PI) / 180.0
}

pub fn rgba(color: Color4) -> Vec<f64> {
    vec![color.r, color.g, color.b, color.a]
}

pub fn clamp(value: f64, min: f64, max: f64) -> f64 {
    value.min(max).max(min)
}

pub fn lerp(a: f64, b: f64, t: f64) -> f64 {
    a + (b - a) * t
}

pub fn v2(x: f64, y: f64) -> Vector2 {
    Vector2::new(x, y)
}

/// Deterministic 32-bit seeded RNG matching .NET's legacy `System.Random`.
pub struct Rng {
    seed_array: [i64; 56],
    inext: usize,
    inextp: usize,
}

impl Rng {
    pub fn new(seed: i32) -> Self {
        let subtraction = if seed == i32::MIN {
            2147483647
        } else {
            (seed as i64).abs()
        };
        let mut seed_array = [0i64; 56];
        let mut mj = 161803398 - subtraction;
        seed_array[55] = mj;
        let mut mk = 1i64;
        for i in 1..55 {
            let index = (21 * i) % 55;
            seed_array[index] = mk;
            mk = mj - mk;
            if mk < 0 {
                mk += 2147483647;
            }
            mj = seed_array[index];
        }
        for _ in 1..5 {
            for i in 1..56 {
                seed_array[i] = seed_array[i] - seed_array[1 + ((i + 30) % 55)];
                if seed_array[i] < 0 {
                    seed_array[i] += 2147483647;
                }
            }
        }
        Rng {
            seed_array,
            inext: 0,
            inextp: 21,
        }
    }

    fn sample(&mut self) -> f64 {
        self.inext = if self.inext + 1 >= 56 {
            1
        } else {
            self.inext + 1
        };
        self.inextp = if self.inextp + 1 >= 56 {
            1
        } else {
            self.inextp + 1
        };
        let mut value = self.seed_array[self.inext] - self.seed_array[self.inextp];
        if value == 2147483647 {
            value -= 1;
        }
        if value < 0 {
            value += 2147483647;
        }
        self.seed_array[self.inext] = value;
        value as f64 * (1.0 / 2147483647.0)
    }

    pub fn range(&mut self, min: f64, max: f64) -> f64 {
        min + self.sample() * (max - min)
    }

    pub fn int(&mut self, min: f64, max: f64) -> f64 {
        if max <= min {
            return min;
        }
        (self.sample() * (max - min)).trunc() + min
    }

    pub fn float(&mut self, min: f64, max: f64) -> f64 {
        ((min + self.sample() * (max - min)) as f32) as f64
    }
}

thread_local! {
    static RNG: RefCell<Rng> = RefCell::new(Rng::new(0));
}

pub fn seed_rng(seed: i32) {
    RNG.with(|rng| *rng.borrow_mut() = Rng::new(seed));
}

pub fn rnd(min: f64, max: f64) -> f64 {
    RNG.with(|rng| rng.borrow_mut().range(min, max))
}

pub fn rndf(min: f64, max: f64) -> f64 {
    RNG.with(|rng| rng.borrow_mut().float(min, max))
}

pub fn ri(min: f64, max: f64) -> f64 {
    RNG.with(|rng| rng.borrow_mut().int(min, max))
}

#[derive(Clone, Copy, Debug)]
struct OrdF64(f64);

impl PartialEq for OrdF64 {
    fn eq(&self, other: &Self) -> bool {
        self.0.total_cmp(&other.0) == Ordering::Equal
    }
}

impl Eq for OrdF64 {}

impl PartialOrd for OrdF64 {
    fn partial_cmp(&self, other: &Self) -> Option<Ordering> {
        Some(self.cmp(other))
    }
}

impl Ord for OrdF64 {
    fn cmp(&self, other: &Self) -> Ordering {
        self.0.total_cmp(&other.0)
    }
}

pub trait LerpValue: Clone {
    fn lerp(&self, other: &Self, t: f64) -> Self;
}

impl LerpValue for f64 {
    fn lerp(&self, other: &Self, t: f64) -> Self {
        *self + (*other - *self) * t
    }
}

impl LerpValue for Vec<f64> {
    fn lerp(&self, other: &Self, t: f64) -> Self {
        self.iter()
            .zip(other.iter())
            .map(|(a, b)| a + (b - a) * t)
            .collect()
    }
}

/// A keyframed channel with linear interpolation; missing times use the fallback.
pub struct Channel<T> {
    fallback: T,
    values: BTreeMap<OrdF64, T>,
}

impl<T> Channel<T> {
    pub fn new(fallback: T) -> Self {
        Channel {
            fallback,
            values: BTreeMap::new(),
        }
    }

    pub fn add(&mut self, time: f64, value: T) {
        let time = if time == 0.0 { 0.0 } else { time };
        self.values.insert(OrdF64(time), value);
    }

    pub fn size(&self) -> usize {
        self.values.len()
    }

    pub fn entries(&self) -> Vec<(f64, T)>
    where
        T: Clone,
    {
        self.values
            .iter()
            .map(|(time, value)| (time.0, value.clone()))
            .collect()
    }
}

impl<T: LerpValue> Channel<T> {
    pub fn value_at(&self, time: f64) -> T {
        if self.values.is_empty() {
            return self.fallback.clone();
        }
        let keys = self.entries();
        if time <= keys[0].0 {
            return keys[0].1.clone();
        }
        let last = keys.last().expect("non-empty channel");
        if time >= last.0 {
            return last.1.clone();
        }
        for index in 0..keys.len() - 1 {
            let (t0, v0) = &keys[index];
            let (t1, v1) = &keys[index + 1];
            if time <= *t1 {
                let t = if *t1 == *t0 {
                    0.0
                } else {
                    (time - *t0) / (*t1 - *t0)
                };
                return v0.lerp(v1, t);
            }
        }
        last.1.clone()
    }
}

pub struct Channel3 {
    pub x: Channel<f64>,
    pub y: Channel<f64>,
    pub z: Channel<f64>,
}

pub fn channel3() -> Channel3 {
    Channel3 {
        x: Channel::new(0.0),
        y: Channel::new(0.0),
        z: Channel::new(0.0),
    }
}

pub fn position_keys(channel: &Channel3) -> Vec<Value> {
    let mut times = BTreeSet::new();
    for (time, _) in channel.x.entries() {
        times.insert(OrdF64(time));
    }
    for (time, _) in channel.y.entries() {
        times.insert(OrdF64(time));
    }
    for (time, _) in channel.z.entries() {
        times.insert(OrdF64(time));
    }
    times
        .into_iter()
        .map(|OrdF64(time)| {
            json!({
                "time": time,
                "value": [
                    channel.x.value_at(time),
                    channel.y.value_at(time),
                    channel.z.value_at(time),
                ],
            })
        })
        .collect()
}

pub fn vector2_keys(channel: &Channel<Vec<f64>>) -> Vec<Value> {
    channel
        .entries()
        .into_iter()
        .map(|(time, value)| json!({ "time": time, "value": value }))
        .collect()
}

pub fn scalar_keys(channel: &Channel<f64>) -> Vec<Value> {
    channel
        .entries()
        .into_iter()
        .map(|(time, value)| json!({ "time": time, "value": value }))
        .collect()
}

pub fn color_keys(channel: &Channel<Vec<f64>>) -> Vec<Value> {
    vector2_keys(channel)
}

/// Adds a short keyed impulse (with optional hold/reset), as the 3D effects use.
pub fn set_helper<T: LerpValue>(
    channel: &mut Channel<T>,
    time: f64,
    duration: f64,
    value: T,
    reset_duration: f64,
    hold_reset: bool,
) {
    let delay = if duration < 10.0 { 10.0 } else { duration };
    let previous = channel.value_at(time);
    if channel.size() > 0 {
        channel.add(time, previous.clone());
    }
    channel.add(time + 8.0 + delay, value.clone());
    if reset_duration > 0.0 && hold_reset {
        channel.add(time + 8.0 + delay + reset_duration, value);
    }
    if reset_duration > 0.0 {
        channel.add(
            time + 8.0 + delay + reset_duration + if hold_reset { 10.0 } else { 0.0 },
            previous,
        );
    }
}

pub fn rgb_to_hsl(color: Color4) -> (f64, f64, f64, f64) {
    let max = color.r.max(color.g).max(color.b);
    let min = color.r.min(color.g).min(color.b);
    let l = (max + min) / 2.0;
    if max == min {
        return (0.0, 0.0, l, color.a);
    }
    let d = max - min;
    let s = if l > 0.5 {
        d / (2.0 - max - min)
    } else {
        d / (max + min)
    };
    let h = if max == color.r {
        (color.g - color.b) / d + if color.g < color.b { 6.0 } else { 0.0 }
    } else if max == color.g {
        (color.b - color.r) / d + 2.0
    } else {
        (color.r - color.g) / d + 4.0
    };
    (h / 6.0, s, l, color.a)
}

fn hue(p: f64, q: f64, mut t: f64) -> f64 {
    if t < 0.0 {
        t += 1.0;
    }
    if t > 1.0 {
        t -= 1.0;
    }
    if t < 1.0 / 6.0 {
        return p + (q - p) * 6.0 * t;
    }
    if t < 1.0 / 2.0 {
        return q;
    }
    if t < 2.0 / 3.0 {
        return p + (q - p) * (2.0 / 3.0 - t) * 6.0;
    }
    p
}

pub fn hsl_to_rgb(h: f64, s: f64, l: f64, a: f64) -> Color4 {
    if s == 0.0 {
        return Color4 {
            r: l,
            g: l,
            b: l,
            a,
        };
    }
    let q = if l < 0.5 {
        l * (1.0 + s)
    } else {
        l + s - l * s
    };
    let p = 2.0 * l - q;
    Color4 {
        r: hue(p, q, h + 1.0 / 3.0),
        g: hue(p, q, h),
        b: hue(p, q, h - 1.0 / 3.0),
        a,
    }
}

pub fn origin_vector(origin: OsbOrigin, width: f64, height: f64) -> Vector2 {
    match origin {
        OsbOrigin::TopLeft => v2(0.0, 0.0),
        OsbOrigin::TopCentre => v2(-width / 2.0, 0.0),
        OsbOrigin::TopRight => v2(-width, 0.0),
        OsbOrigin::CentreLeft => v2(0.0, -height / 2.0),
        OsbOrigin::Centre => v2(-width / 2.0, -height / 2.0),
        OsbOrigin::CentreRight => v2(-width, -height / 2.0),
        OsbOrigin::BottomLeft => v2(0.0, -height),
        OsbOrigin::BottomCentre => v2(-width / 2.0, -height),
        OsbOrigin::BottomRight => v2(-width, -height),
    }
}

const SCREEN_LEFT: f64 = -106.6667;
const SCREEN_RIGHT: f64 = 746.6666;
const SCREEN_TOP: f64 = 0.0;
const SCREEN_BOTTOM: f64 = 480.0;
const SCREEN_CENTER: (f64, f64) = (
    (SCREEN_LEFT + SCREEN_RIGHT) / 2.0,
    (SCREEN_TOP + SCREEN_BOTTOM) / 2.0,
);
const SCREEN_HALF: (f64, f64) = (
    (SCREEN_RIGHT - SCREEN_LEFT) / 2.0,
    (SCREEN_BOTTOM - SCREEN_TOP) / 2.0,
);

/// Whether a moving sprite's oriented box ever intersects the screen bounds.
pub fn in_screen_bounds(
    bitmap: (f64, f64),
    start: Vector2,
    end: Vector2,
    rotation: f64,
    scale: Vector2,
    origin: OsbOrigin,
    duration: f64,
) -> bool {
    let w = bitmap.0 * scale.x;
    let h = bitmap.1 * scale.y;
    let offset = origin_vector(origin, w, h);
    let cos = rotation.cos().abs();
    let sin = rotation.sin().abs();
    let half_w = w / 2.0;
    let half_h = h / 2.0;
    let mut t = 0.0;
    while t < duration {
        let progress = if duration == 0.0 { 0.0 } else { t / duration };
        let cx = lerp(start.x, end.x, progress) + offset.x + w / 2.0;
        let cy = lerp(start.y, end.y, progress) + offset.y + h / 2.0;
        let dx = cx - SCREEN_CENTER.0;
        let dy = cy - SCREEN_CENTER.1;
        let outside = dx.abs() > half_w * cos + half_h * sin + SCREEN_HALF.0
            || dy.abs() > half_w * sin + half_h * cos + SCREEN_HALF.1
            || (dx * cos + dy * sin).abs() > SCREEN_HALF.0 * cos + SCREEN_HALF.1 * sin + half_w
            || (-dx * sin + dy * cos).abs() > SCREEN_HALF.0 * sin + SCREEN_HALF.1 * cos + half_h;
        if !outside {
            return true;
        }
        t += 200.0;
    }
    false
}
