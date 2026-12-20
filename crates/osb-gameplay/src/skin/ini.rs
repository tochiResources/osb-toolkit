//! `skin.ini` parsing (osu! legacy skin configuration).

use std::collections::HashMap;

use osb_runtime::math::Color4;

/// Parsed `skin.ini` settings and colours.
#[derive(Debug, Clone, Default)]
pub struct SkinConfig {
    pub name: String,
    pub author: String,
    pub version: f64,
    values: HashMap<String, String>,
    lowered: HashMap<String, String>,
    pub combo_colors: Vec<Color4>,
    colors: HashMap<String, Color4>,
}

impl SkinConfig {
    pub fn parse(text: &str) -> Self {
        let mut config = SkinConfig {
            version: 1.0,
            ..Default::default()
        };
        let mut section = "General".to_string();
        for raw in text.lines() {
            let line = raw.trim_end_matches('\r').trim();
            if line.is_empty() || line.starts_with("//") {
                continue;
            }
            if line.starts_with('[') && line.ends_with(']') {
                section = line[1..line.len() - 1].trim().to_string();
                continue;
            }
            let Some((key, value)) = line.split_once(':') else {
                continue;
            };
            let key = key.trim();
            let value = value.trim();
            if section.eq_ignore_ascii_case("Colours") {
                if key.to_ascii_lowercase().starts_with("combo") {
                    if let Some(color) = parse_color(value) {
                        config.combo_colors.push(color);
                    }
                } else if let Some(color) = parse_color(value) {
                    config.colors.insert(key.to_string(), color);
                }
                continue;
            }
            match (section.to_ascii_lowercase().as_str(), key) {
                ("general", "Name") => config.name = value.to_string(),
                ("general", "Author") => config.author = value.to_string(),
                ("general", "Version") => {
                    if value.eq_ignore_ascii_case("latest") {
                        config.version = 2.7;
                    } else if let Ok(version) = value.parse::<f64>() {
                        config.version = version;
                    }
                    config.values.insert(key.to_string(), value.to_string());
                }
                _ => {}
            }
            config.values.insert(key.to_string(), value.to_string());
            config.lowered_insert(key, value);
        }
        config
    }

    fn lowered_insert(&mut self, key: &str, value: &str) {
        self.lowered
            .insert(key.to_ascii_lowercase(), value.to_string());
    }

    pub fn get(&self, key: &str) -> Option<&str> {
        self.values
            .get(key)
            .or_else(|| self.lowered.get(&key.to_ascii_lowercase()))
            .map(String::as_str)
    }

    pub fn get_bool(&self, key: &str, default: bool) -> bool {
        let Some(value) = self.get(key) else {
            return default;
        };
        if let Ok(parsed) = value.parse::<bool>() {
            return parsed;
        }
        value
            .parse::<i32>()
            .map(|number| number != 0)
            .unwrap_or(default)
    }

    pub fn get_f64(&self, key: &str) -> Option<f64> {
        self.get(key)?.trim().parse::<f64>().ok()
    }

    pub fn get_color(&self, key: &str) -> Option<Color4> {
        self.colors
            .get(key)
            .copied()
            .or_else(|| self.get(key).and_then(parse_color))
    }

    pub fn animation_framerate(&self) -> Option<f64> {
        self.get_f64("AnimationFramerate")
            .filter(|rate| *rate > 0.0)
    }

    pub fn hitcircle_prefix(&self) -> &str {
        self.get("HitCirclePrefix").unwrap_or("default")
    }

    pub fn hitcircle_overlap(&self) -> f64 {
        self.get_f64("HitCircleOverlap").unwrap_or(-2.0)
    }

    pub fn hitcircle_overlay_above_number(&self) -> bool {
        self.get_bool(
            "HitCircleOverlayAboveNumber",
            self.get_bool("HitCircleOverlayAboveNumer", true),
        )
    }

    pub fn cursor_centre(&self) -> bool {
        self.get_bool("CursorCentre", true)
    }

    pub fn cursor_rotate(&self) -> bool {
        self.get_bool("CursorRotate", true)
    }

    pub fn slider_border_size(&self) -> f64 {
        self.get_f64("SliderBorderSize").unwrap_or(1.0)
    }

    pub fn spinner_no_blink(&self) -> bool {
        self.get_bool("SpinnerNoBlink", false)
    }

    pub fn slider_ball_tint(&self) -> bool {
        self.get_bool("AllowSliderBallTint", false)
    }
}

fn parse_color(value: &str) -> Option<Color4> {
    let channels: Vec<f64> = value
        .split(',')
        .filter_map(|part| part.trim().parse::<f64>().ok())
        .collect();
    if channels.len() < 3 {
        return None;
    }
    let alpha = channels.get(3).copied().unwrap_or(255.0);
    Some(Color4 {
        r: (channels[0] / 255.0).clamp(0.0, 1.0),
        g: (channels[1] / 255.0).clamp(0.0, 1.0),
        b: (channels[2] / 255.0).clamp(0.0, 1.0),
        a: (alpha / 255.0).clamp(0.0, 1.0),
    })
}
