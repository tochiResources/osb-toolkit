//! Numbers and Timecode as glyph sprites switched on and off per frame.
//!
//! Ports EffectCraft's Numbers and Timecode text (`effects/src/textfx.rs`, MIT
//! OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`) and its stroke font
//! ([`super::glyphs`]): every frame the text is formatted (number, timecode,
//! time, dates, hexadecimal; SMPTE, frames or feet + frames) and laid out.
//! Each (character position, glyph) pair is one sprite with a texture of its
//! own, shown with instant `F`/`M` commands exactly while that glyph sits at
//! that position, so changing digits swap without fades. The font is
//! EffectCraft's, not the chosen font; Display Options other than fill only
//! draw the fill.

use std::collections::{BTreeMap, HashMap};

use crate::animations::OsbEasing;
use crate::math::{Color4, Vec2};
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::closed_form::{frames, layer_opacity};
use super::glyphs::{drawable, extent, glyph_image, layout, texture_scale};
use super::params::{LayerSpace, Params};
use super::particle_sim::hash;
use super::{Generated, GeneratorInput, GeneratorKind, TextureKind, TextureSource};

const MONTHS: [&str; 12] = [
    "January",
    "February",
    "March",
    "April",
    "May",
    "June",
    "July",
    "August",
    "September",
    "October",
    "November",
    "December",
];
const DAYS: [&str; 7] = [
    "Saturday",
    "Sunday",
    "Monday",
    "Tuesday",
    "Wednesday",
    "Thursday",
    "Friday",
];

/// The proleptic Gregorian date (year, month, day, Saturday-indexed weekday)
/// `days` after 2000-01-01.
fn date_from_days(days: i64) -> (i64, u32, u32, usize) {
    let unix = days + 10_957;
    let z = unix + 719_468;
    let era = z.div_euclid(146_097);
    let doe = z - era * 146_097;
    let yoe = (doe - doe / 1460 + doe / 36_524 - doe / 146_096) / 365;
    let doy = doe - (365 * yoe + yoe / 4 - yoe / 100);
    let mp = (5 * doy + 2) / 153;
    let day = (doy - (153 * mp + 2) / 5 + 1) as u32;
    let month = if mp < 10 { mp + 3 } else { mp - 9 } as u32;
    let year = yoe + era * 400 + i64::from(month <= 2);
    (year, month, day, (unix + 5).rem_euclid(7) as usize)
}

fn timecode(frames: i64, fps: f64) -> String {
    let fr = fps.round().max(1.0) as i64;
    let f = frames.abs();
    let text = format!(
        "{:02}:{:02}:{:02}:{:02}",
        f / (fr * 3600),
        (f / (fr * 60)) % 60,
        (f / fr) % 60,
        f % fr
    );
    if frames < 0 {
        format!("-{text}")
    } else {
        text
    }
}

/// SMPTE drop-frame label for nominal 30/60 fps.
fn drop_frame(frames: i64, nominal: i64) -> String {
    let drop = nominal / 15;
    let per_minute = nominal * 60 - drop;
    let per_ten = per_minute * 10 + drop;
    let f = frames.max(0);
    let (d, m) = (f / per_ten, f % per_ten);
    let adjusted = if m > drop {
        f + drop * 9 * d + drop * ((m - drop) / per_minute)
    } else {
        f + drop * 9 * d
    };
    format!(
        "{:02};{:02};{:02};{:02}",
        adjusted / (nominal * 3600),
        (adjusted / (nominal * 60)) % 60,
        (adjusted / nominal) % 60,
        adjusted % nominal
    )
}

/// Numbers' text at layer time `t` (seconds), comp frame rate `fps`.
fn numbers_text(params: &Params<'_>, time: f64, t: f64, fps: f64, seed: u32) -> String {
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, time, default);
    let kind = params.choice(&["format/type", "type"], None, 0);
    let places = n(&["format/decimalPlaces", "decimalPlaces"], 2.0)
        .round()
        .clamp(0.0, 10.0) as usize;
    let mut v = n(&["format/value", "value", "valueOffsetRandomMax"], 0.0);
    if params.flag(&["format/randomValues", "randomValues"], None, false) {
        v *= f64::from(hash((t * fps).floor() as i64 as u32, 17, seed));
    }
    let current = params.flag(&["format/currentTimeDate", "currentTimeDate"], None, false);
    let at = if current { t + v } else { v };
    match kind {
        1 => {
            let text = format!("{:.*}", places, v.abs());
            let (integer, fraction) = text
                .split_once('.')
                .map_or((text.clone(), String::new()), |(a, b)| {
                    (a.to_string(), format!(".{b}"))
                });
            format!("{}{integer:0>5}{fraction}", if v < 0.0 { "-" } else { "" })
        }
        2..=4 => {
            let rate = [30.0, 25.0, 24.0][(kind - 2) as usize];
            timecode((at * rate + 1e-6).floor() as i64, rate)
        }
        5 => {
            let s = at.floor() as i64;
            let a = s.abs();
            format!(
                "{}{:02}:{:02}:{:02}",
                if s < 0 { "-" } else { "" },
                a / 3600,
                (a / 60) % 60,
                a % 60
            )
        }
        6..=8 => {
            let (y, m, d, weekday) = date_from_days(v.floor() as i64);
            let month = MONTHS[m as usize - 1];
            match kind {
                6 => format!("{m:02}/{d:02}/{:02}", y.rem_euclid(100)),
                7 => format!("{} {d}, {y}", &month[..3]),
                _ => format!("{}, {month} {d}, {y}", DAYS[weekday]),
            }
        }
        9 => {
            let i = v.round() as i64;
            if i < 0 {
                format!("-{:X}", -i)
            } else {
                format!("{i:X}")
            }
        }
        _ => format!("{:.*}", places, at),
    }
}

/// Timecode's text at layer time `t` (seconds).
fn timecode_text(params: &Params<'_>, time: f64, t: f64, fps: f64) -> String {
    let source = params.choice(&["timeSource"], None, 0);
    let (seconds, rate) = match source {
        1 => (time / 1000.0, fps),
        2 => (t, params.number(&["timeUnits"], None, time, 30.0).max(1.0)),
        _ => (t, fps),
    };
    let mut frame = (seconds * rate + 1e-6).floor() as i64;
    if source == 2 {
        frame += params.number(&["startingFrame"], None, time, 0.0).round() as i64;
    }
    let nominal = rate.round() as i64;
    match params.choice(&["displayFormat"], None, 0) {
        1 => format!("{frame}"),
        2 => format!("{}+{:02}", frame.div_euclid(16), frame.rem_euclid(16)),
        3 => format!("{}+{:02}", frame.div_euclid(40), frame.rem_euclid(40)),
        _ if params.flag(&["dropFrame"], None, false) && (nominal == 30 || nominal == 60) => {
            drop_frame(frame, nominal)
        }
        _ => timecode(frame, rate),
    }
}

/// A sprite driven by instant commands: it holds each state until the next.
struct Stepped {
    sprite: OsbSprite,
    state: Option<(f64, Vec2, Vec2)>,
}

impl Stepped {
    fn new(texture: String, time: f64, color: Color4, rotation: f64) -> Self {
        let mut sprite = OsbSprite::new(texture, OsbOrigin::Centre);
        if color != Color4::WHITE {
            sprite.color(time, time, color, color, OsbEasing::None);
        }
        if rotation.abs() > 1e-9 {
            sprite.rotate(time, time, rotation, rotation, OsbEasing::None);
        }
        Stepped {
            sprite,
            state: None,
        }
    }

    fn set(&mut self, time: f64, alpha: f64, position: Vec2, scale: Vec2) {
        let previous = self.state;
        if previous.is_none_or(|(a, _, _)| (a - alpha).abs() > 1e-6) {
            self.sprite.fade(time, time, alpha, alpha, OsbEasing::None);
        }
        if alpha > 0.0 {
            if previous.is_none_or(|(_, p, _)| p.distance(position) > 1e-3) {
                self.sprite
                    .move_(time, time, position, position, OsbEasing::None);
            }
            if previous.is_none_or(|(_, _, s)| s.distance(scale) > 1e-6) {
                self.sprite
                    .scale_vec(time, time, scale, scale, OsbEasing::None);
            }
        }
        self.state = Some((
            alpha,
            if alpha > 0.0 {
                position
            } else {
                previous.map_or(position, |s| s.1)
            },
            scale,
        ));
    }

    /// Keeps a sprite still showing at `end` alive until then.
    fn finish(mut self, end: f64) -> OsbSprite {
        if let Some((alpha, _, _)) = self.state.filter(|(alpha, _, _)| *alpha > 0.0) {
            self.sprite.fade(end, end, alpha, alpha, OsbEasing::None);
        }
        self.sprite
    }
}

/// Numbers / Timecode.
pub(super) fn text(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let numbers = input.kind == GeneratorKind::Numbers;
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default);
    let (size, color, tracking, proportional) = if numbers {
        (
            n(&["fillAndStroke/size", "size"], 36.0).max(0.5),
            params.color(
                &["fillAndStroke/fillColor", "fillColor"],
                None,
                at,
                Color4::new(1.0, 0.0, 0.0, 1.0),
            ),
            n(&["fillAndStroke/tracking", "tracking"], 0.0),
            params.flag(
                &["fillAndStroke/proportionalSpacing", "proportionalSpacing"],
                None,
                true,
            ),
        )
    } else {
        (
            n(&["textSize"], 36.0).max(0.5),
            params.color(&["textColor"], None, at, Color4::WHITE),
            0.0,
            false,
        )
    };
    let opacity = if numbers {
        1.0
    } else {
        n(&["opacity"], 100.0) / 100.0
    };
    let box_color = (!numbers && params.flag(&["showBox"], None, false))
        .then(|| params.color(&["boxColor"], None, at, Color4::new(0.0, 0.0, 0.0, 1.0)));
    let glyph_scale = Vec2::new(1.0, 1.0) * space.length(texture_scale(size));
    let rotation = space.rotation;
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let ms = |t: f64| layer.start_time + t * 1000.0;
    let seed = input.seed as u32;
    let mut glyph_textures: HashMap<char, String> = HashMap::new();
    let mut slots: BTreeMap<(usize, char), Stepped> = BTreeMap::new();
    let mut boxed = match box_color {
        Some(color) => Some(Stepped::new(
            textures.texture(TextureKind::Bar)?,
            at,
            color,
            rotation,
        )),
        None => None,
    };
    let bar = TextureKind::Bar.size();
    for t in frames(0.0, duration, input.frame_rate) {
        let time = ms(t);
        let text = if numbers {
            numbers_text(&params, time, t, input.frame_rate, seed)
        } else {
            timecode_text(&params, time, t, input.frame_rate)
        };
        let position = if numbers {
            params.point(
                &["fillAndStroke/position", "position"],
                None,
                time,
                space.size,
                Vec2::new(0.5, 0.5),
            )
        } else {
            params.point(
                &["textPosition"],
                None,
                time,
                space.size,
                Vec2::new(0.5, 0.9),
            )
        };
        let alpha = opacity * layer_opacity(layer, time);
        let placed = layout(&text, position, size, tracking, proportional);
        let shown: HashMap<(usize, char), Vec2> = placed
            .iter()
            .enumerate()
            .filter(|(_, p)| drawable(p.glyph))
            .map(|(index, p)| ((index, p.glyph.to_ascii_uppercase()), p.centre))
            .collect();
        for (key, centre) in &shown {
            if !slots.contains_key(key) {
                if slots.len() >= input.max_sprites {
                    return Err(format!(
                        "the text needs more than {} glyph sprites",
                        input.max_sprites
                    ));
                }
                let texture = match glyph_textures.get(&key.1) {
                    Some(texture) => texture.clone(),
                    None => {
                        let texture = textures.image(&glyph_image(key.1))?;
                        glyph_textures.insert(key.1, texture.clone());
                        texture
                    }
                };
                slots.insert(*key, Stepped::new(texture, time, color, rotation));
            }
            if let Some(slot) = slots.get_mut(key) {
                slot.set(time, alpha, space.point(*centre), glyph_scale);
            }
        }
        for (key, slot) in &mut slots {
            if !shown.contains_key(key) && slot.state.is_some_and(|(a, _, _)| a > 0.0) {
                slot.set(time, 0.0, Vec2::ZERO, glyph_scale);
            }
        }
        if let (Some(slot), Some(color)) = (boxed.as_mut(), box_color) {
            let text_size = extent(&text, size);
            let pad = size * 0.25;
            let scale = Vec2::new(
                space.length(text_size.x + 2.0 * pad) / bar.x,
                space.length(size) / bar.y,
            );
            slot.set(time, alpha * color.a, space.point(position), scale);
        }
    }
    let end = layer.end_time;
    let mut sprites: Vec<OsbSprite> = boxed.into_iter().map(|slot| slot.finish(end)).collect();
    sprites.extend(slots.into_values().map(|slot| slot.finish(end)));
    let keep = if numbers {
        params.flag(
            &["fillAndStroke/compositeOnOriginal", "compositeOnOriginal"],
            None,
            true,
        )
    } else {
        params.flag(&["renderOnOriginal"], None, true)
    };
    Ok(Generated {
        sprites,
        composite_original: keep,
        notes: Vec::new(),
    })
}
