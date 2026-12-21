//! Deterministic range selectors for text and shape animators.

/// Range selector units.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum SelectorUnits {
    #[default]
    Percent,
    Index,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum SelectorMode {
    #[default]
    Add,
    Subtract,
    Intersect,
    Min,
    Max,
    Difference,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum SelectorShape {
    #[default]
    Square,
    RampUp,
    RampDown,
    Triangle,
    Round,
    Smooth,
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum SelectorBasedOn {
    #[default]
    Characters,
    CharactersExcludingSpaces,
    Words,
    Lines,
    Glyphs,
}

/// A range-selector specification (AE text/shape selector controls).
#[derive(Debug, Clone, PartialEq)]
pub struct RangeSelector {
    pub units: SelectorUnits,
    pub mode: SelectorMode,
    pub shape: SelectorShape,
    pub smoothness: f64,
    pub ease_high: f64,
    pub ease_low: f64,
    pub randomize: bool,
    pub seed: u64,
    pub amount: f64,
    pub offset: f64,
    pub start: f64,
    pub end: f64,
    pub based_on: SelectorBasedOn,
}

impl Default for RangeSelector {
    fn default() -> Self {
        RangeSelector {
            units: SelectorUnits::Percent,
            mode: SelectorMode::Add,
            shape: SelectorShape::Square,
            smoothness: 0.0,
            ease_high: 0.0,
            ease_low: 0.0,
            randomize: false,
            seed: 0,
            amount: 100.0,
            offset: 0.0,
            start: 0.0,
            end: 100.0,
            based_on: SelectorBasedOn::Characters,
        }
    }
}

fn splitmix(mut state: u64) -> u64 {
    state = state.wrapping_add(0x9e37_79b9_7f4a_7c15);
    let mut z = state;
    z = (z ^ (z >> 30)).wrapping_mul(0xbf58_476d_1ce4_e5b9);
    z = (z ^ (z >> 27)).wrapping_mul(0x94d0_49bb_1331_11eb);
    z ^ (z >> 31)
}

fn shape_weight(
    shape: SelectorShape,
    t: f64,
    smoothness: f64,
    ease_low: f64,
    ease_high: f64,
) -> f64 {
    let t = t.clamp(0.0, 1.0);
    let raw = match shape {
        SelectorShape::Square => 1.0,
        SelectorShape::RampUp => t,
        SelectorShape::RampDown => 1.0 - t,
        SelectorShape::Triangle => 1.0 - (2.0 * t - 1.0).abs(),
        SelectorShape::Round => (1.0 - (2.0 * t - 1.0).powi(2)).max(0.0).sqrt(),
        SelectorShape::Smooth => t * t * (3.0 - 2.0 * t),
    };
    // Smoothness blends the ramp around the selector boundary.
    let smooth = smoothness.clamp(0.0, 100.0) / 100.0;
    let shaped = if matches!(shape, SelectorShape::Square) {
        let edge = smooth * 0.5;
        if edge <= 0.0 {
            raw
        } else {
            let low = (t / edge).clamp(0.0, 1.0);
            let high = ((1.0 - t) / edge).clamp(0.0, 1.0);
            let s = |x: f64| x * x * (3.0 - 2.0 * x);
            s(low) * s(high)
        }
    } else {
        raw * (1.0 - smooth) + (raw * raw * (3.0 - 2.0 * raw)) * smooth
    };
    // Ease low/high compress the leading/trailing edges.
    let ease = |value: f64, amount: f64| -> f64 {
        let amount = amount.clamp(0.0, 100.0) / 100.0;
        if amount <= 0.0 {
            value
        } else {
            value.powf(1.0 + amount * 2.0)
        }
    };
    let low = ease(shaped, ease_low);
    let high = 1.0 - ease(1.0 - shaped, ease_high);
    low.min(high).clamp(0.0, 1.0)
}

/// Compute selector weights for `count` units (before amount scaling).
pub fn selector_weights(count: usize, selector: &RangeSelector) -> Vec<f64> {
    if count == 0 {
        return Vec::new();
    }
    let start = selector.start + selector.offset;
    let end = selector.end + selector.offset;
    let (lo, hi) = if start <= end {
        (start, end)
    } else {
        (end, start)
    };
    let width = (hi - lo).abs();
    if width <= 1e-12 {
        return vec![0.0; count];
    }
    let amount = selector.amount.clamp(0.0, 100.0) / 100.0;
    (0..count)
        .map(|index| {
            let mut position = match selector.units {
                SelectorUnits::Percent => (index as f64 + 0.5) / count as f64 * 100.0,
                SelectorUnits::Index => index as f64,
            };
            if selector.randomize {
                let noise = splitmix(selector.seed ^ index as u64) as f64 / u64::MAX as f64;
                position += (noise * 2.0 - 1.0) * 0.5;
            }
            let t = ((position - lo) / width).clamp(0.0, 1.0);
            let inside = position >= lo && position <= hi;
            if !inside && matches!(selector.shape, SelectorShape::Square) {
                return 0.0;
            }
            shape_weight(
                selector.shape,
                t,
                selector.smoothness,
                selector.ease_low,
                selector.ease_high,
            ) * amount
        })
        .collect()
}

/// Apply a range selector to existing per-unit weights using its mode.
pub fn apply_selector(current: &mut [f64], selector: &RangeSelector) {
    let new = selector_weights(current.len(), selector);
    for (slot, value) in current.iter_mut().zip(new) {
        *slot = match selector.mode {
            SelectorMode::Add => *slot + value,
            SelectorMode::Subtract => *slot - value,
            SelectorMode::Intersect => *slot * value,
            SelectorMode::Min => slot.min(value),
            SelectorMode::Max => slot.max(value),
            SelectorMode::Difference => (*slot - value).abs(),
        }
        .clamp(-10.0, 10.0);
    }
}
