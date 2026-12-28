//! Parameters of sprite-producing effects (Audio Spectrum/Waveform, CC
//! Particle World/Systems II/Mr. Mercury, CC Rainfall/Snowfall/Bubbles/
//! Drizzle/Star Burst, Radio Waves, Foam, Shatter, Card Dance, CC Pixel Polly,
//! Lightning, Advanced Lightning, Numbers, Timecode, Stroke, Write-on, Vegas,
//! Scribble) from a statically parsed
//! `.aep`, for the bake to compute them into storyboard commands.
//!
//! Every leaf parameter is stored under its match name (`ADBE AudSpect-0008`)
//! and under an id built from its group path and display name, as EffectCraft
//! names them (`physics/gravityVector/gravityX`, `longevity`). Popups become
//! 0-based indices, colours `#rrggbb`, points arrays of layer pixels, and
//! keyframed values `[{time, value, hold}]` lists.

use serde_json::{json, Map, Value};

/// The effect type of a computable generator effect.
pub(super) fn generator_effect_type(match_name: &str) -> Option<&'static str> {
    Some(match match_name {
        "ADBE AudSpect" => "audioSpectrum",
        "ADBE AudWave" => "audioWaveform",
        "CC Particle World" => "particleWorld",
        "CC Particle Systems II" => "particleSystems",
        "CC Rainfall" => "rainfall",
        "CC Snowfall" => "snowfall",
        "CC Bubbles" => "bubbles",
        "CC Drizzle" => "drizzle",
        "CC Star Burst" => "starBurst",
        "CC Mr. Mercury" => "mrMercury",
        "ADBE Radio Waves" => "radioWaves",
        "ADBE Foam" => "foam",
        "ADBE Shatter" => "shatter",
        "ADBE Card Dance" => "cardDance",
        "ADBE Lightning" => "lightning",
        "ADBE Lightning 2" => "advancedLightning",
        "CC Pixel Polly" => "pixelPolly",
        "ADBE Scribble" => "scribble",
        "ADBE Numbers2" => "numbers",
        "ADBE Timecode" => "timecode",
        "ADBE Stroke" => "stroke",
        "ADBE Write-on" => "writeOn",
        "ADBE Vegas" => "vegas",
        _ => return None,
    })
}

/// camelCase of `name`: the words outside parentheses, and (with
/// `qualified`) those inside them appended (`Variation % (Wind)` gives
/// `variation` / `variationWind`).
fn camel(name: &str, qualified: bool) -> String {
    let mut words: Vec<String> = Vec::new();
    let mut inner: Vec<String> = Vec::new();
    let (mut depth, mut word) = (0usize, String::new());
    let mut flush = |word: &mut String, depth: usize| {
        if !word.is_empty() {
            if depth == 0 { &mut words } else { &mut inner }.push(std::mem::take(word));
        }
    };
    for ch in name.chars() {
        match ch {
            '(' => {
                flush(&mut word, depth);
                depth += 1;
            }
            ')' => {
                flush(&mut word, depth);
                depth = depth.saturating_sub(1);
            }
            _ if ch.is_ascii_alphanumeric() => word.push(ch),
            _ => flush(&mut word, depth),
        }
    }
    flush(&mut word, depth);
    if qualified {
        words.extend(inner);
    }
    let mut out = String::new();
    for word in words {
        let lower = word.to_ascii_lowercase();
        if out.is_empty() {
            out.push_str(&lower);
        } else {
            let mut chars = lower.chars();
            if let Some(first) = chars.next() {
                out.push(first.to_ascii_uppercase());
                out.extend(chars);
            }
        }
    }
    out
}

fn color_hex(values: &[f64]) -> Option<String> {
    let [a, r, g, b] = values.first_chunk::<4>().copied()?;
    let scaled = [a, r, g, b].iter().any(|value| *value > 1.000_001);
    let byte = |value: f64| {
        (if scaled { value } else { value * 255.0 })
            .round()
            .clamp(0.0, 255.0) as u8
    };
    Some(format!("#{:02x}{:02x}{:02x}", byte(r), byte(g), byte(b)))
}

fn value_json(kind: osb_ae::PropertyType, values: &[f64]) -> Option<Value> {
    use osb_ae::PropertyType as Kind;
    let first = values.first().copied();
    Some(match kind {
        Kind::Color => json!(color_hex(values)?),
        Kind::Boolean => json!(first? != 0.0),
        Kind::Select => json!((first? - 1.0).max(0.0)),
        Kind::TwoD | Kind::ThreeD => json!(values),
        _ => json!(first?),
    })
}

fn property_json(property: &osb_ae::Property, to_ms: &dyn Fn(f64) -> f64) -> Option<Value> {
    let stream = property.stream.as_ref()?;
    if stream.animated && !stream.keyframes.is_empty() {
        let keys: Vec<Value> = stream
            .keyframes
            .iter()
            .filter_map(|key| {
                Some(json!({
                    "time": to_ms(key.time_seconds),
                    "value": value_json(property.property_type, &key.value)?,
                    "hold": key.out_interpolation == osb_ae::Interpolation::Hold,
                }))
            })
            .collect();
        return (!keys.is_empty()).then_some(Value::Array(keys));
    }
    value_json(property.property_type, &stream.static_value)
}

fn walk(
    properties: &[osb_ae::Property],
    prefix: &str,
    to_ms: &dyn Fn(f64) -> f64,
    out: &mut Map<String, Value>,
) {
    for property in properties {
        let path = |qualified: bool| {
            let id = camel(&property.name, qualified);
            if prefix.is_empty() || id.is_empty() {
                id
            } else {
                format!("{prefix}/{id}")
            }
        };
        if property.property_type == osb_ae::PropertyType::Group || !property.properties.is_empty()
        {
            walk(&property.properties, &path(false), to_ms, out);
            continue;
        }
        let Some(value) = property_json(property, to_ms) else {
            continue;
        };
        for key in [path(true), path(false)] {
            if !key.is_empty() && !key.ends_with('/') {
                out.entry(key).or_insert_with(|| value.clone());
            }
        }
        if !property.match_name.is_empty() {
            out.insert(property.match_name.clone(), value);
        }
    }
}

/// The parameters of generator effect `effect`.
pub(super) fn generator_params(
    effect: &osb_ae::Property,
    to_ms: &dyn Fn(f64) -> f64,
) -> Map<String, Value> {
    let mut out = Map::new();
    walk(&effect.properties, "", to_ms, &mut out);
    out
}

#[cfg(test)]
mod tests {
    use super::camel;

    #[test]
    fn camel_ids_follow_effectcraft_names() {
        assert_eq!(camel("Longevity (sec)", false), "longevity");
        assert_eq!(camel("Variation % (Wind)", true), "variationWind");
        assert_eq!(camel("Color At 25%", false), "colorAt25");
        assert_eq!(camel("Inherit Velocity %", false), "inheritVelocity");
    }
}
