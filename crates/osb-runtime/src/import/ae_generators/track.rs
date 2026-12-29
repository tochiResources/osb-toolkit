//! Sampled sprite tracks written as storyboard commands, and the sprite pool
//! that reuses sprites across particle lifetimes.

use crate::animations::OsbEasing;
use crate::math::{Color4, Vec2};
use crate::storyboarding::{OsbOrigin, OsbSprite, ParameterType};

/// One sampled state of a drawn particle, in storyboard units.
#[derive(Debug, Clone, Copy)]
pub(super) struct Sample {
    pub(super) time: f64,
    pub(super) position: Vec2,
    /// Sprite scale factors (texture pixels to storyboard units).
    pub(super) scale: Vec2,
    pub(super) rotation: f64,
    pub(super) color: [f64; 3],
    pub(super) alpha: f64,
}

/// The indices of `values` (sampled at `times`) to keep so straight segments
/// between them stay within about `tolerance` of every sample.
pub(super) fn key_indices(times: &[f64], values: &[f64], tolerance: f64) -> Vec<usize> {
    let count = values.len();
    if count <= 2 {
        return (0..count).collect();
    }
    let mut keys = vec![0];
    let mut anchor = 0;
    let (mut low, mut high) = (f64::NEG_INFINITY, f64::INFINITY);
    let mut index = 1;
    while index < count {
        let span = times[index] - times[anchor];
        if span <= 0.0 {
            index += 1;
            continue;
        }
        let point_low = (values[index] - tolerance - values[anchor]) / span;
        let point_high = (values[index] + tolerance - values[anchor]) / span;
        let (next_low, next_high) = (low.max(point_low), high.min(point_high));
        // The kept key is a real sample, so its own slope must fit the sleeve too.
        let slope = (values[index] - values[anchor]) / span;
        if next_low > next_high || slope < next_low - 1e-12 || slope > next_high + 1e-12 {
            let previous = index - 1;
            if previous == anchor {
                keys.push(index);
                anchor = index;
                index += 1;
            } else {
                keys.push(previous);
                anchor = previous;
            }
            low = f64::NEG_INFINITY;
            high = f64::INFINITY;
            continue;
        }
        low = next_low;
        high = next_high;
        index += 1;
    }
    if keys.last() != Some(&(count - 1)) {
        keys.push(count - 1);
    }
    keys
}

fn union(mut sets: Vec<Vec<usize>>) -> Vec<usize> {
    let mut all: Vec<usize> = sets.drain(..).flatten().collect();
    all.sort_unstable();
    all.dedup();
    all
}

/// Unwraps angles so consecutive samples never jump by more than half a turn.
fn unwrapped(angles: impl Iterator<Item = f64>) -> Vec<f64> {
    let mut out: Vec<f64> = Vec::new();
    for angle in angles {
        let value = match out.last() {
            Some(previous) => {
                let turn = std::f64::consts::TAU;
                previous + (angle - previous + std::f64::consts::PI).rem_euclid(turn)
                    - std::f64::consts::PI
            }
            None => angle,
        };
        out.push(value);
    }
    out
}

/// Writes one lifetime's samples onto `sprite`, ending with the sprite hidden.
pub(super) fn write_life(sprite: &mut OsbSprite, samples: &[Sample], colored: bool) {
    write_track(sprite, samples, colored, true);
}

/// Writes `samples` onto `sprite`; with `hide_end` an instant `F 0` at the
/// last sample hides it until a later lifetime.
pub(super) fn write_track(
    sprite: &mut OsbSprite,
    samples: &[Sample],
    colored: bool,
    hide_end: bool,
) {
    let Some(first) = samples.first() else {
        return;
    };
    let times: Vec<f64> = samples.iter().map(|sample| sample.time).collect();
    let column = |pick: &dyn Fn(&Sample) -> f64| -> Vec<f64> { samples.iter().map(pick).collect() };
    let (xs, ys) = (column(&|s| s.position.x), column(&|s| s.position.y));
    let (sx, sy) = (column(&|s| s.scale.x), column(&|s| s.scale.y));
    let rotation = unwrapped(samples.iter().map(|sample| sample.rotation));
    let alpha = column(&|s| s.alpha);
    let pairs = |keys: &[usize], mut emit: Box<dyn FnMut(usize, usize) + '_>| {
        if keys.len() == 1 {
            emit(keys[0], keys[0]);
        }
        for pair in keys.windows(2) {
            emit(pair[0], pair[1]);
        }
    };
    let moves = union(vec![
        key_indices(&times, &xs, 0.1),
        key_indices(&times, &ys, 0.1),
    ]);
    pairs(
        &moves,
        Box::new(|a, b| {
            sprite.move_(
                times[a],
                times[b],
                samples[a].position,
                samples[b].position,
                OsbEasing::None,
            );
        }),
    );
    let scales = union(vec![
        key_indices(&times, &sx, 0.002),
        key_indices(&times, &sy, 0.002),
    ]);
    pairs(
        &scales,
        Box::new(|a, b| {
            sprite.scale_vec(
                times[a],
                times[b],
                samples[a].scale,
                samples[b].scale,
                OsbEasing::None,
            );
        }),
    );
    if rotation.iter().any(|angle| angle.abs() > 1e-6) {
        let keys = key_indices(&times, &rotation, 0.01);
        pairs(
            &keys,
            Box::new(|a, b| {
                sprite.rotate(
                    times[a],
                    times[b],
                    rotation[a],
                    rotation[b],
                    OsbEasing::None,
                );
            }),
        );
    }
    if colored {
        let channel = |index: usize| column(&|s: &Sample| s.color[index]);
        let keys = union(
            (0..3)
                .map(|index| key_indices(&times, &channel(index), 0.01))
                .collect(),
        );
        let color =
            |sample: &Sample| Color4::new(sample.color[0], sample.color[1], sample.color[2], 1.0);
        pairs(
            &keys,
            Box::new(|a, b| {
                sprite.color(
                    times[a],
                    times[b],
                    color(&samples[a]),
                    color(&samples[b]),
                    OsbEasing::None,
                );
            }),
        );
    }
    let keys = key_indices(&times, &alpha, 0.01);
    pairs(
        &keys,
        Box::new(|a, b| {
            sprite.fade(times[a], times[b], alpha[a], alpha[b], OsbEasing::None);
        }),
    );
    if hide_end {
        let last = samples.last().map_or(first.time, |sample| sample.time);
        sprite.fade(last, last, 0.0, 0.0, OsbEasing::None);
    }
}

/// Sprites reused across lifetimes: a lifetime takes a sprite whose previous
/// lifetime ended strictly before it starts.
pub(super) struct Pool {
    texture: String,
    origin: OsbOrigin,
    capacity: usize,
    slots: Vec<(OsbSprite, f64)>,
    /// Lifetimes dropped because every sprite was busy.
    pub(super) dropped: usize,
    span: Option<(f64, f64)>,
}

impl Pool {
    pub(super) fn new(texture: String, origin: OsbOrigin, capacity: usize) -> Self {
        Pool {
            texture,
            origin,
            capacity: capacity.max(1),
            slots: Vec::new(),
            dropped: 0,
            span: None,
        }
    }

    /// A free sprite at `time`, or `None` (counted as dropped) when all are busy.
    pub(super) fn acquire(&mut self, time: f64) -> Option<usize> {
        if let Some(index) = self.slots.iter().position(|(_, free)| *free < time) {
            self.slots[index].1 = f64::INFINITY;
            return Some(index);
        }
        if self.slots.len() < self.capacity {
            self.slots.push((
                OsbSprite::new(self.texture.clone(), self.origin),
                f64::INFINITY,
            ));
            return Some(self.slots.len() - 1);
        }
        self.dropped += 1;
        None
    }

    /// Writes a finished lifetime onto sprite `slot` and frees it.
    pub(super) fn finish(&mut self, slot: usize, samples: &[Sample], colored: bool) {
        let (sprite, free) = &mut self.slots[slot];
        write_life(sprite, samples, colored);
        *free = samples
            .last()
            .map_or(f64::NEG_INFINITY, |sample| sample.time);
        if let (Some(first), Some(last)) = (samples.first(), samples.last()) {
            let (start, end) = self.span.unwrap_or((first.time, last.time));
            self.span = Some((start.min(first.time), end.max(last.time)));
        }
    }

    /// Releases a slot whose lifetime produced no samples.
    pub(super) fn release(&mut self, slot: usize) {
        if self.slots[slot].1.is_infinite() {
            self.slots[slot].1 = f64::NEG_INFINITY;
        }
    }

    /// The sprites, additive over their whole span when `additive`.
    pub(super) fn into_sprites(self, additive: bool) -> Vec<OsbSprite> {
        let span = self.span;
        self.slots
            .into_iter()
            .map(|(mut sprite, _)| {
                if let (true, Some((start, end))) = (additive, span) {
                    sprite.parameter(
                        start,
                        end,
                        ParameterType::Additive,
                        1.0,
                        1.0,
                        OsbEasing::None,
                    );
                }
                sprite
            })
            .filter(|sprite| !sprite.commands().is_empty())
            .collect()
    }
}

/// Per-frame sample lists turned into one track per slot: slot `k` draws the
/// `k`-th sample of every frame and stays hidden where it was in frames with
/// fewer samples.
#[derive(Default)]
pub(super) struct Slots {
    tracks: Vec<Vec<Sample>>,
}

impl Slots {
    /// Adds the samples of the frame at `time`.
    pub(super) fn push(&mut self, time: f64, samples: Vec<Sample>) {
        while self.tracks.len() < samples.len() {
            self.tracks.push(Vec::new());
        }
        let mut given = samples.into_iter();
        for track in &mut self.tracks {
            match given.next() {
                Some(sample) => track.push(sample),
                None => {
                    if let Some(last) = track.last().copied() {
                        track.push(Sample {
                            time,
                            alpha: 0.0,
                            ..last
                        });
                    }
                }
            }
        }
    }

    /// One sprite of `texture` per slot that is ever visible; additive over
    /// `additive` (start, end) when given.
    pub(super) fn into_sprites(
        self,
        texture: &str,
        colored: bool,
        additive: Option<(f64, f64)>,
    ) -> Vec<OsbSprite> {
        self.tracks
            .into_iter()
            .filter(|track| track.iter().any(|sample| sample.alpha > 0.0))
            .map(|track| {
                let mut sprite = OsbSprite::new(texture.to_string(), OsbOrigin::Centre);
                write_track(&mut sprite, &track, colored, false);
                if let Some((start, end)) = additive {
                    sprite.parameter(
                        start,
                        end,
                        ParameterType::Additive,
                        1.0,
                        1.0,
                        OsbEasing::None,
                    );
                }
                sprite
            })
            .collect()
    }
}
