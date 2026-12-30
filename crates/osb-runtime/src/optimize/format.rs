#[allow(unused_imports)]
use super::*;

/// Writer/export controls for `.osb` text output.
///
/// The defaults preserve the historical lossless exporter output (float moves
/// and times, no rounding, shortest number formatting) with per-sprite
/// command-count splitting disabled unless enabled explicitly.
#[derive(Debug, Clone, PartialEq)]
pub struct ExportSettings {
    /// Emit move coordinates as floating-point values (`false` rounds them to
    /// integers).
    pub use_float_for_move: bool,
    /// Emit command/sample times as floating-point values (`false` truncates
    /// them to whole milliseconds).
    pub use_float_for_time: bool,
    /// Split sprites whose command count exceeds `command_split_threshold`
    /// (disabled by default).
    pub optimise_sprites: bool,
    /// Detect consistently repeating commands and export them as loop groups.
    pub detect_loops: bool,
    /// Maximum decimal places for formatted numbers (including trimmed zeros).
    pub number_precision: Option<u32>,
    /// Optional number format pattern (`F2` or `0.###`-style) overriding
    /// `number_precision`.
    pub number_format: Option<String>,
}

impl ExportSettings {
    /// Default export settings: float moves/times, sprite splitting disabled,
    /// full-precision number formatting.
    pub fn lossless() -> Self {
        ExportSettings {
            use_float_for_move: true,
            use_float_for_time: true,
            optimise_sprites: false,
            detect_loops: true,
            number_precision: None,
            number_format: None,
        }
    }
}

impl Default for ExportSettings {
    fn default() -> Self {
        ExportSettings::lossless()
    }
}

/// The order command types are emitted in when exporting.
pub(super) const EXPORT_ORDER: [CommandType; 10] = [
    CommandType::Move,
    CommandType::MoveX,
    CommandType::MoveY,
    CommandType::Scale,
    CommandType::ScaleVec,
    CommandType::Rotate,
    CommandType::Fade,
    CommandType::Color,
    CommandType::ColorHsb,
    CommandType::Parameter,
];

pub(super) fn kind_order(kind: CommandType) -> usize {
    EXPORT_ORDER
        .iter()
        .position(|candidate| *candidate == kind)
        .unwrap_or(EXPORT_ORDER.len())
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) enum NumberStyle {
    General,
    Fixed(u32),
    Trimmed(u32),
}

pub(super) fn number_style(settings: &ExportSettings) -> NumberStyle {
    if let Some(format) = &settings.number_format {
        let format = format.trim();
        if let Some(rest) = format
            .strip_prefix('F')
            .or_else(|| format.strip_prefix('f'))
        {
            if let Ok(decimals) = rest.parse::<u32>() {
                return NumberStyle::Fixed(decimals);
            }
        }
        if let Some(dot) = format.find('.') {
            let decimals: String = format[dot + 1..]
                .chars()
                .take_while(|c| *c == '0' || *c == '#')
                .collect();
            if !decimals.is_empty() && decimals.len() == format[dot + 1..].len() {
                let digits = decimals.len() as u32;
                if decimals.contains('#') {
                    return NumberStyle::Trimmed(digits);
                }
                return NumberStyle::Fixed(digits);
            }
        } else if format == "0" {
            return NumberStyle::Fixed(0);
        }
    }
    settings
        .number_precision
        .map(NumberStyle::Trimmed)
        .unwrap_or(NumberStyle::General)
}

pub(super) fn format_number(value: f64, style: NumberStyle) -> String {
    let mut out = String::new();
    write_number(&mut out, value, style);
    out
}

/// Appends `value` formatted in `style` to `out`.
pub(super) fn write_number(out: &mut String, value: f64, style: NumberStyle) {
    use std::fmt::Write;
    let start = out.len();
    match style {
        NumberStyle::General => {
            if value == value.trunc() && value.abs() < 1e15 {
                let _ = write!(out, "{}", value as i64);
            } else {
                let _ = write!(out, "{value}");
            }
        }
        NumberStyle::Fixed(decimals) => {
            let _ = write!(out, "{value:.*}", decimals as usize);
            let text = &out[start..];
            if text == "-0" || text.starts_with("-0.") && text[3..].bytes().all(|c| c == b'0') {
                out.remove(start);
            }
        }
        NumberStyle::Trimmed(decimals) => {
            let _ = write!(out, "{value:.*}", decimals as usize);
            if out[start..].contains('.') {
                let kept = out[start..]
                    .trim_end_matches('0')
                    .trim_end_matches('.')
                    .len();
                out.truncate(start + kept);
            }
            let text = &out[start..];
            if text == "-0" || text.is_empty() {
                out.truncate(start);
                out.push('0');
            }
        }
    }
}

pub(super) struct Formatter<'a> {
    pub(super) settings: &'a ExportSettings,
    pub(super) style: NumberStyle,
}

impl<'a> Formatter<'a> {
    pub(super) fn new(settings: &'a ExportSettings) -> Self {
        Formatter {
            settings,
            style: number_style(settings),
        }
    }

    pub(super) fn number(&self, value: f64) -> String {
        format_number(value, self.style)
    }

    /// Appends a number in the configured style.
    pub(super) fn push_number(&self, out: &mut String, value: f64) {
        write_number(out, value, self.style);
    }

    /// Appends a time (integer milliseconds unless float times are on).
    pub(super) fn push_time(&self, out: &mut String, value: f64) {
        if self.settings.use_float_for_time {
            self.push_number(out, value);
        } else {
            use std::fmt::Write;
            let _ = write!(out, "{}", value as i64);
        }
    }

    /// Appends a move coordinate (rounded unless float moves are on).
    pub(super) fn push_move(&self, out: &mut String, value: f64) {
        if self.settings.use_float_for_move {
            self.push_number(out, value);
        } else {
            use std::fmt::Write;
            let _ = write!(out, "{}", value.round() as i64);
        }
    }

    pub(super) fn time(&self, value: f64) -> String {
        if self.settings.use_float_for_time {
            self.number(value)
        } else {
            format!("{}", value as i64)
        }
    }
}
