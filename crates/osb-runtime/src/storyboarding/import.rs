//! Imports `.osb` storyboard text into the storyboard model.
//!
//! This is the runtime equivalent of the `.osb` importer: it parses
//! `[Variables]` substitutions and `[Events]` lines (`Sprite`, `Animation`,
//! `Sample`, `T`/`L` command groups, and the `F/S/V/R/M/MX/MY/C/P` command
//! letters) and replays them onto the sprite/command model. Command groups are
//! recognised by indentation, matching the `.osb` format.

use crate::animations::OsbEasing;
use crate::math::{Color4, Vec2};

use super::import_text::{split_depth, split_fields, strip_comment, Variables};
use super::runtime::Storyboard;
use super::sprite::OsbSprite;
use super::types::{OsbLoopType, OsbOrigin, ParameterType};

/// Options for parsing `.osb` storyboard text into the runtime model.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub struct ImportOsbOptions {
    /// Detect consistently repeating commands and collapse them into loop groups
    /// (default `true`; set `false` to keep the authored command layout).
    pub detect_loops: bool,
}

impl Default for ImportOsbOptions {
    fn default() -> Self {
        ImportOsbOptions { detect_loops: true }
    }
}

/// Reads a `.osb` storyboard file and parses it into a new storyboard.
///
/// This is the shared file importer behind `IO.importOsb` and
/// `Generator.importOsb`.
pub fn import_osb_file(path: impl AsRef<std::path::Path>) -> crate::RuntimeResult<Storyboard> {
    import_osb_file_with_options(path, &ImportOsbOptions::default())
}

/// Reads a `.osb` storyboard file with explicit import options.
pub fn import_osb_file_with_options(
    path: impl AsRef<std::path::Path>,
    options: &ImportOsbOptions,
) -> crate::RuntimeResult<Storyboard> {
    let text = osb_core::io::read_string(path)?;
    let mut storyboard = Storyboard::new();
    import_osb_with_options(&mut storyboard, &text, options);
    Ok(storyboard)
}

/// Replays `.osb` storyboard `text` into `storyboard` with explicit options.
pub fn import_osb_with_options(
    storyboard: &mut Storyboard,
    text: &str,
    options: &ImportOsbOptions,
) {
    import_osb_raw(storyboard, text);
    if options.detect_loops {
        crate::optimize::detect_command_loops(storyboard);
    }
}

/// Replays `.osb` storyboard `text` into `storyboard` using the default import
/// options (loop detection enabled).
pub fn import_osb(storyboard: &mut Storyboard, text: &str) {
    import_osb_with_options(storyboard, text, &ImportOsbOptions::default());
}

/// The sprite that indented command lines apply to: its layer and index.
type Current = Option<(super::LayerHandle, usize)>;

/// Raw `.osb` parser without post-import optimization.
///
/// Lines are handled like osu!'s `LegacyStoryboardDecoder`: `//` comments are
/// stripped, `[Variables]` are substituted before the indentation is measured
/// (spaces and underscores), and a new object line (or any other depth-0 event
/// line) ends the previous sprite. Unlike osu!, unindented command lines still
/// apply to the current sprite.
pub fn import_osb_raw(storyboard: &mut Storyboard, text: &str) {
    let mut variables = Variables::default();
    let mut section = String::new();
    let mut current: Current = None;
    let mut in_command_group = false;
    let tracking = osb_core::progress::active();
    let total_lines = tracking.then(|| text.lines().count().max(1) as f64);
    let mut line_index = 0usize;
    let mut current_object = String::from("storyboard");
    let report = |line_index: usize, object: &str| {
        osb_core::progress::report_with_message(
            "parse",
            line_index as f64,
            total_lines,
            Some(object.to_string()),
        );
    };

    for raw in text.lines() {
        if tracking {
            line_index += 1;
            if line_index == 1
                || line_index.is_multiple_of(100)
                || Some(line_index as f64) == total_lines
            {
                report(line_index, &current_object);
            }
        }
        let line = raw.trim_end();
        let trimmed = line.trim_start();
        if trimmed.is_empty() || trimmed.starts_with("//") {
            continue;
        }
        if trimmed.starts_with('[') && trimmed.ends_with(']') {
            if in_command_group {
                close_group(storyboard, &current);
                in_command_group = false;
            }
            section.clear();
            section.push_str(&trimmed[1..trimmed.len() - 1]);
            continue;
        }

        match section.as_str() {
            "Variables" => variables.define(line),
            "Events" => {
                let line = strip_comment(line).trim_end();
                let resolved = variables.decode(line);
                let (depth, body) = split_depth(&resolved);
                let values = split_fields(body);
                if values.is_empty() || values[0].is_empty() {
                    continue;
                }
                if in_command_group && depth < 2 {
                    close_group(storyboard, &current);
                    in_command_group = false;
                }
                // Commands are matched at any depth: osu! ignores unindented
                // commands, but files written that way are still imported.
                let command = is_command(values[0]);
                if depth == 0 && !command {
                    // osu! ends the previous sprite at every other event line.
                    current = None;
                }
                match (if command { 1 } else { depth }, values[0]) {
                    (0, "Sprite" | "4") => {
                        let layer = layer_name(values.get(1).copied());
                        let origin = parse_origin(values.get(2).copied());
                        let path = remove_quotes(values.get(3).copied().unwrap_or(""));
                        let position = Vec2::new(
                            parse_f64(values.get(4).copied()),
                            parse_f64(values.get(5).copied()),
                        );
                        if tracking {
                            current_object = format!("layer {layer} · sprite \"{path}\"");
                        }
                        let handle = storyboard.layer_handle(layer);
                        let entry = storyboard.group_mut(handle);
                        let index = entry.len();
                        entry.create_sprite_at(path, origin, position);
                        current = Some((handle, index));
                        if tracking {
                            report(line_index, &current_object);
                        }
                    }
                    (0, "Animation" | "6") => {
                        let layer = layer_name(values.get(1).copied());
                        let origin = parse_origin(values.get(2).copied());
                        let path = remove_quotes(values.get(3).copied().unwrap_or(""));
                        let position = Vec2::new(
                            parse_f64(values.get(4).copied()),
                            parse_f64(values.get(5).copied()),
                        );
                        let frame_count = parse_i32(values.get(6).copied()).unwrap_or(1);
                        let frame_delay = parse_f64(values.get(7).copied());
                        let loop_type = values
                            .get(8)
                            .copied()
                            .and_then(OsbLoopType::from_name)
                            .unwrap_or(OsbLoopType::LoopForever);
                        if tracking {
                            current_object = format!("layer {layer} · animation \"{path}\"");
                        }
                        let handle = storyboard.layer_handle(layer);
                        let entry = storyboard.group_mut(handle);
                        let index = entry.len();
                        entry.create_animation(
                            path,
                            frame_count,
                            frame_delay,
                            loop_type,
                            origin,
                            position,
                        );
                        current = Some((handle, index));
                        if tracking {
                            report(line_index, &current_object);
                        }
                    }
                    (0, "Sample" | "5") => {
                        let time = parse_f64(values.get(1).copied());
                        let layer = layer_name(values.get(2).copied());
                        let path = remove_quotes(values.get(3).copied().unwrap_or(""));
                        let volume = parse_f64(values.get(4).copied());
                        if tracking {
                            current_object = format!("layer {layer} · sample \"{path}\"");
                        }
                        storyboard.layer(layer).create_sample(path, time, volume);
                        if tracking {
                            report(line_index, &current_object);
                        }
                    }
                    // Other depth-0 events (backgrounds, videos, breaks).
                    (0, _) => {}
                    (_, "T") => {
                        if let Some(sprite) = current_sprite(storyboard, &current) {
                            sprite.start_trigger_group(
                                values.get(1).copied().unwrap_or("").to_string(),
                                parse_f64(values.get(2).copied()),
                                parse_f64(values.get(3).copied()),
                                parse_i32(values.get(4).copied()).unwrap_or(0),
                            );
                            in_command_group = true;
                        }
                    }
                    (_, "L") => {
                        if let Some(sprite) = current_sprite(storyboard, &current) {
                            sprite.start_loop_group(
                                parse_f64(values.get(1).copied()),
                                parse_f64(values.get(2).copied()),
                            );
                            in_command_group = true;
                        }
                    }
                    _ => apply_command(storyboard, &current, &values),
                }
            }
            _ => {}
        }
    }

    if in_command_group {
        close_group(storyboard, &current);
    }
}

/// Whether `name` is a command (or `L`/`T` group) line's first field.
fn is_command(name: &str) -> bool {
    matches!(
        name,
        "F" | "S" | "V" | "R" | "M" | "MX" | "MY" | "C" | "P" | "L" | "T"
    )
}

/// The layer name of an object line's layer field: osu! also accepts the layer
/// index (`0` Background, `1` Fail, `2` Pass, `3` Foreground, `4` Overlay).
fn layer_name(value: Option<&str>) -> String {
    let value = value.unwrap_or("");
    match value {
        "0" => "Background",
        "1" => "Fail",
        "2" => "Pass",
        "3" => "Foreground",
        "4" => "Overlay",
        other => other,
    }
    .to_string()
}

/// Applies a command line (`F/S/V/R/M/MX/MY/C/P`) to the current sprite.
fn apply_command(storyboard: &mut Storyboard, current: &Current, values: &[&str]) {
    let Some(sprite) = current_sprite(storyboard, current) else {
        return;
    };
    // A missing end time means the command is instantaneous at its start time.
    let end_field = match values.get(3).copied() {
        Some("") => values.get(2).copied(),
        other => other,
    };
    let easing = values
        .get(1)
        .and_then(|v| v.parse::<u8>().ok())
        .and_then(OsbEasing::from_id)
        .unwrap_or(OsbEasing::None);
    let start = parse_f64(values.get(2).copied());
    let end = parse_f64(end_field);

    match values[0] {
        "F" => {
            let from = parse_f64(values.get(4).copied());
            let to = value_at(values, 5, from);
            sprite.fade(start, end, from, to, easing);
        }
        "S" => {
            let from = parse_f64(values.get(4).copied());
            let to = value_at(values, 5, from);
            sprite.scale(start, end, from, to, easing);
        }
        "V" => {
            let sx = parse_f64(values.get(4).copied());
            let sy = parse_f64(values.get(5).copied());
            let ex = value_at(values, 6, sx);
            let ey = value_at(values, 7, sy);
            sprite.scale_vec(start, end, Vec2::new(sx, sy), Vec2::new(ex, ey), easing);
        }
        "R" => {
            let from = parse_f64(values.get(4).copied());
            let to = value_at(values, 5, from);
            sprite.rotate(start, end, from, to, easing);
        }
        "M" => {
            let sx = parse_f64(values.get(4).copied());
            let sy = parse_f64(values.get(5).copied());
            let ex = value_at(values, 6, sx);
            let ey = value_at(values, 7, sy);
            sprite.move_(start, end, Vec2::new(sx, sy), Vec2::new(ex, ey), easing);
        }
        "MX" => {
            let from = parse_f64(values.get(4).copied());
            let to = value_at(values, 5, from);
            sprite.move_x(start, end, from, to, easing);
        }
        "MY" => {
            let from = parse_f64(values.get(4).copied());
            let to = value_at(values, 5, from);
            sprite.move_y(start, end, from, to, easing);
        }
        "C" => {
            let sx = parse_f64(values.get(4).copied());
            let sy = parse_f64(values.get(5).copied());
            let sz = parse_f64(values.get(6).copied());
            let ex = value_at(values, 7, sx);
            let ey = value_at(values, 8, sy);
            let ez = value_at(values, 9, sz);
            // `.osb` colour components are 0..255; the runtime uses 0..1.
            let from = Color4::from_rgb(sx / 255.0, sy / 255.0, sz / 255.0);
            let to = Color4::from_rgb(ex / 255.0, ey / 255.0, ez / 255.0);
            sprite.color(start, end, from, to, easing);
        }
        "P" => {
            let parameter = match values
                .get(4)
                .map(|v| v.trim().to_ascii_uppercase())
                .as_deref()
            {
                Some("A") | Some("ADDITIVE") => ParameterType::Additive,
                Some("H") | Some("FLIPHORIZONTAL") | Some("FLIP_HORIZONTAL") => {
                    ParameterType::FlipHorizontal
                }
                Some("V") | Some("FLIPVERTICAL") | Some("FLIP_VERTICAL") => {
                    ParameterType::FlipVertical
                }
                _ => return,
            };
            sprite.parameter(start, end, parameter, 1.0, 1.0, easing);
        }
        _ => {}
    }
}

fn close_group(storyboard: &mut Storyboard, current: &Current) {
    if let Some(sprite) = current_sprite(storyboard, current) {
        sprite.end_group();
    }
}

/// Borrows the current sprite. Returning a short-lived reference (rather than
/// holding one across lines) keeps the storyboard borrow checker-friendly.
fn current_sprite<'a>(
    storyboard: &'a mut Storyboard,
    current: &Current,
) -> Option<&'a mut OsbSprite> {
    let (layer, index) = (*current)?;
    storyboard.group_mut(layer).sprite_mut(index)
}

fn remove_quotes(path: &str) -> String {
    let trimmed = path.trim();
    if trimmed.len() >= 2 && trimmed.starts_with('"') && trimmed.ends_with('"') {
        let inner = &trimmed[1..trimmed.len() - 1];
        if inner.contains("\"\"") {
            inner.replace("\"\"", "\"")
        } else {
            inner.to_string()
        }
    } else {
        trimmed.to_string()
    }
}

fn parse_origin(value: Option<&str>) -> OsbOrigin {
    value
        .and_then(OsbOrigin::from_name)
        .unwrap_or(OsbOrigin::Centre)
}

fn parse_f64(value: Option<&str>) -> f64 {
    value
        .map(str::trim)
        .and_then(|v| {
            if v.is_empty() {
                None
            } else {
                v.parse::<f64>().ok().filter(|number| number.is_finite())
            }
        })
        .unwrap_or(0.0)
}

fn parse_i32(value: Option<&str>) -> Option<i32> {
    value.map(str::trim).and_then(|v| v.parse::<i32>().ok())
}

/// Reads the numeric value at `index`, falling back to `default` when absent/empty.
fn value_at(values: &[&str], index: usize, default: f64) -> f64 {
    values
        .get(index)
        .copied()
        .map(str::trim)
        .and_then(|v| {
            if v.is_empty() {
                None
            } else {
                v.parse::<f64>().ok().filter(|number| number.is_finite())
            }
        })
        .unwrap_or(default)
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::storyboarding::OsbLayer;

    const SAMPLE: &str = r#"osu file format v14

[Variables]
$base=sb/ring.png

[Events]
// comment
Sprite,Pass,Centre,"$base",320,240
 F,0,0,1000,0,1
 M,0,0,1000,320,240,400,240
 L,1000,3
  F,0,0,500,1,0
Sprite,Foreground,TopLeft,"sb/dot.png",100,100
 C,0,0,0,255,0,0,0,255,0
 T,hit,0,2000
  S,0,0,500,1,2
Animation,Pass,Centre,"sb/anim.png",320,240,10,100,LoopForever
Sample,1500,Pass,"audio/hit.wav",80
"#;

    #[test]
    fn imports_sprites_commands_loops_triggers_and_variables() {
        let mut storyboard = Storyboard::new();
        import_osb(&mut storyboard, SAMPLE);

        let pass = storyboard.layer(OsbLayer::Pass);
        assert_eq!(pass.len(), 2);
        let ring = &pass.sprites()[0];
        // Variable substitution and quoted-path stripping.
        assert_eq!(ring.texture_path, "sb/ring.png");
        assert_eq!(ring.initial_position, Vec2::new(320.0, 240.0));
        // The `L` group collected its fade command.
        assert_eq!(ring.loops().len(), 1);
        assert_eq!(ring.loops()[0].count, 3);

        // Animation metadata.
        let anim = &pass.sprites()[1];
        assert_eq!(anim.animation.map(|a| a.frame_count), Some(10));
        assert_eq!(
            anim.animation.map(|a| a.loop_type),
            Some(OsbLoopType::LoopForever)
        );

        // Samples.
        assert_eq!(pass.samples().len(), 1);
        assert_eq!(pass.samples()[0].time, 1500.0);

        let foreground = storyboard.layer(OsbLayer::Foreground);
        let dot = &foreground.sprites()[0];
        assert_eq!(dot.origin, OsbOrigin::TopLeft);
        // The `T` group collected its scale command.
        assert_eq!(dot.triggers().len(), 1);
        assert_eq!(dot.triggers()[0].trigger_name, "hit");
        assert_eq!(dot.triggers()[0].group, 0);
        assert!(!dot.triggers()[0].commands().is_empty());
    }

    #[test]
    fn parses_quoted_commas_and_lowercase_parameters() {
        let mut storyboard = Storyboard::new();
        import_osb(
            &mut storyboard,
            "[Events]\nSprite,Foreground,Centre,\"sb/a,b\"\"c.png\",10,20\n P,0,0,1000,additive\n",
        );
        let foreground = storyboard.layer(OsbLayer::Foreground);
        assert_eq!(foreground.sprites().len(), 1);
        let sprite = &foreground.sprites()[0];
        assert_eq!(sprite.texture_path, "sb/a,b\"c.png");
        assert_eq!(sprite.initial_position, Vec2::new(10.0, 20.0));
        assert!(sprite
            .commands()
            .contains_key(&crate::storyboarding::CommandType::Parameter));
    }

    #[test]
    fn ignores_non_finite_command_numbers() {
        assert_eq!(parse_f64(Some("NaN")), 0.0);
        assert_eq!(parse_f64(Some("inf")), 0.0);
        assert_eq!(parse_f64(Some("-inf")), 0.0);
        assert_eq!(
            value_at(&["M", "0", "0", "100", "320", "NaN"], 5, 240.0),
            240.0
        );
        assert_eq!(
            value_at(&["M", "0", "0", "100", "320", "inf"], 5, 240.0),
            240.0
        );
    }

    #[test]
    fn import_detects_repeating_commands_and_option_disables_it() {
        let text = "[Events]\nSprite,Foreground,Centre,\"sb/a.png\",0,0\n F,0,0,100,0,1\n F,0,100,200,0,1\n F,0,200,300,0,1\n";
        let mut detected = Storyboard::new();
        import_osb(&mut detected, text);
        let sprite = &detected.layer(OsbLayer::Foreground).sprites()[0];
        assert_eq!(sprite.loops().len(), 1);
        assert_eq!(sprite.loops()[0].count, 3);
        assert_eq!(
            sprite
                .commands()
                .get(&crate::storyboarding::CommandType::Fade)
                .map_or(0, Vec::len),
            0
        );

        let mut raw = Storyboard::new();
        import_osb_with_options(
            &mut raw,
            text,
            &ImportOsbOptions {
                detect_loops: false,
            },
        );
        let sprite = &raw.layer(OsbLayer::Foreground).sprites()[0];
        assert!(sprite.loops().is_empty());
        assert_eq!(
            sprite.commands()[&crate::storyboarding::CommandType::Fade].len(),
            3
        );
    }
}
