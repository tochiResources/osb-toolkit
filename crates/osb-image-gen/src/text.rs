//! Text layout and rendering with real fonts (file or installed system font)
//! or the built-in 8x8 bitmap font, plus per-unit cached sprite textures.

use std::collections::{HashMap, HashSet};
use std::path::{Path, PathBuf};
use std::sync::{Mutex, OnceLock};

use ab_glyph::{Font, FontVec, PxScale, ScaleFont};
use image::{DynamicImage, Rgba, RgbaImage};
use osb_api::{
    TextAlign, TextDirection, TextFont, TextGlyph, TextImage, TextLine, TextMetrics, TextStyle,
    TextUnit, TextUnitImage, TextUnitsRequest, TextUnitsResult, Vector2,
};

/// A loaded font face.
pub struct LoadedFont {
    face: Option<FontVec>,
    name: String,
}

impl LoadedFont {
    fn vertical_metrics(&self, size: f64) -> (f64, f64, f64) {
        match &self.face {
            Some(face) => {
                let scaled = face.as_scaled(PxScale::from(size as f32));
                (
                    scaled.ascent() as f64,
                    scaled.descent() as f64,
                    scaled.line_gap() as f64,
                )
            }
            None => (size, 0.0, 0.0),
        }
    }

    fn advance(&self, size: f64, character: char) -> f64 {
        match &self.face {
            Some(face) => {
                let scaled = face.as_scaled(PxScale::from(size as f32));
                scaled.h_advance(face.glyph_id(character)) as f64
            }
            None => size,
        }
    }

    fn kern(&self, size: f64, previous: char, character: char) -> f64 {
        match &self.face {
            Some(face) => {
                let scaled = face.as_scaled(PxScale::from(size as f32));
                scaled.kern(face.glyph_id(previous), face.glyph_id(character)) as f64
            }
            None => 0.0,
        }
    }
}

/// Loads the font a style asks for.
pub fn load_font(font: &TextFont) -> Result<LoadedFont, String> {
    if let Some(path) = &font.path {
        let data = osb_core::io::read(path)
            .map_err(|error| format!("cannot read font {path}: {error}"))?;
        let face = FontVec::try_from_vec_and_index(data, font.index.unwrap_or(0))
            .map_err(|error| format!("invalid font {path}: {error}"))?;
        return Ok(LoadedFont {
            face: Some(face),
            name: path.clone(),
        });
    }
    if let Some(family) = &font.family {
        let (path, index) = find_system_font(family)
            .ok_or_else(|| format!("no installed font matches `{family}`"))?;
        let data = std::fs::read(&path).map_err(|error| error.to_string())?;
        let face = FontVec::try_from_vec_and_index(data, index)
            .map_err(|error| format!("invalid font {}: {error}", path.display()))?;
        return Ok(LoadedFont {
            face: Some(face),
            name: family.clone(),
        });
    }
    Ok(LoadedFont {
        face: None,
        name: "builtin".to_string(),
    })
}

fn normalize(name: &str) -> String {
    name.chars()
        .filter(|character| character.is_alphanumeric())
        .flat_map(char::to_lowercase)
        .collect()
}

fn font_directories() -> Vec<PathBuf> {
    let mut directories = Vec::new();
    let env = |key: &str| std::env::var_os(key).map(PathBuf::from);
    if cfg!(windows) {
        directories.push(
            env("WINDIR")
                .unwrap_or_else(|| PathBuf::from("C:\\Windows"))
                .join("Fonts"),
        );
        if let Some(local) = env("LOCALAPPDATA") {
            directories.push(local.join("Microsoft").join("Windows").join("Fonts"));
        }
    } else if cfg!(target_os = "macos") {
        directories.push(PathBuf::from("/System/Library/Fonts"));
        directories.push(PathBuf::from("/Library/Fonts"));
        if let Some(home) = env("HOME") {
            directories.push(home.join("Library").join("Fonts"));
        }
    } else {
        directories.push(PathBuf::from("/usr/share/fonts"));
        directories.push(PathBuf::from("/usr/local/share/fonts"));
        if let Some(home) = env("HOME") {
            directories.push(home.join(".local").join("share").join("fonts"));
            directories.push(home.join(".fonts"));
        }
    }
    directories
}

fn font_files(directory: &Path, out: &mut Vec<PathBuf>) {
    let Ok(entries) = std::fs::read_dir(directory) else {
        return;
    };
    for entry in entries.flatten() {
        let path = entry.path();
        if path.is_dir() {
            font_files(&path, out);
        } else if path
            .extension()
            .and_then(|extension| extension.to_str())
            .is_some_and(|extension| {
                matches!(
                    extension.to_ascii_lowercase().as_str(),
                    "ttf" | "otf" | "ttc"
                )
            })
        {
            out.push(path);
        }
    }
}

/// Installed faces (file and face index) by normalized name, built on first use.
type FontIndex = Mutex<Option<HashMap<String, (PathBuf, u32)>>>;

/// Every installed face by normalized full name and by normalized family (regular faces).
fn system_font_index() -> &'static FontIndex {
    static INDEX: OnceLock<FontIndex> = OnceLock::new();
    INDEX.get_or_init(|| Mutex::new(None))
}

fn build_font_index() -> HashMap<String, (PathBuf, u32)> {
    let mut files = Vec::new();
    for directory in font_directories() {
        font_files(&directory, &mut files);
    }
    let mut full_names = HashMap::new();
    let mut families = HashMap::new();
    for path in files {
        let Ok(data) = std::fs::read(&path) else {
            continue;
        };
        let count = ttf_parser::fonts_in_collection(&data).unwrap_or(1);
        for index in 0..count {
            let Ok(face) = ttf_parser::Face::parse(&data, index) else {
                continue;
            };
            let mut subfamily = String::new();
            let mut family_names = Vec::new();
            for name in face.names() {
                let Some(text) = name.to_string() else {
                    continue;
                };
                match name.name_id {
                    ttf_parser::name_id::FULL_NAME => {
                        full_names
                            .entry(normalize(&text))
                            .or_insert((path.clone(), index));
                    }
                    ttf_parser::name_id::FAMILY | ttf_parser::name_id::TYPOGRAPHIC_FAMILY => {
                        family_names.push(normalize(&text));
                    }
                    ttf_parser::name_id::SUBFAMILY => subfamily = normalize(&text),
                    _ => {}
                }
            }
            let regular = subfamily.is_empty() || subfamily == "regular" || subfamily == "book";
            for family in family_names {
                let entry = families
                    .entry(family)
                    .or_insert((path.clone(), index, regular));
                if regular && !entry.2 {
                    *entry = (path.clone(), index, regular);
                }
            }
        }
    }
    for (family, (path, index, _)) in families {
        full_names.entry(family).or_insert((path, index));
    }
    full_names
}

/// Finds an installed font by family or full name (case and spacing are ignored).
pub fn find_system_font(name: &str) -> Option<(PathBuf, u32)> {
    let wanted = normalize(name);
    let mut index = system_font_index().lock().ok()?;
    if index.is_none() {
        // Fast path: a file named after the font (`arial.ttf`, `SegoeUI.ttf`)
        // avoids reading every installed font to build the name index.
        let mut files = Vec::new();
        for directory in font_directories() {
            font_files(&directory, &mut files);
        }
        if let Some(path) = files.into_iter().find(|path| {
            path.file_stem()
                .and_then(|stem| stem.to_str())
                .is_some_and(|stem| normalize(stem) == wanted)
        }) {
            return Some((path, 0));
        }
    }
    let fonts = index.get_or_insert_with(build_font_index);
    fonts.get(&wanted).cloned()
}

struct CharInfo {
    character: char,
    index: usize,
    word: Option<usize>,
    sentence: usize,
    paragraph: usize,
    whitespace: bool,
}

fn annotate(text: &str) -> Vec<CharInfo> {
    let mut out = Vec::new();
    let (mut words, mut sentence, mut paragraph) = (0usize, 0usize, 0usize);
    let (mut in_word, mut pending_sentence, mut newlines, mut seen_content) =
        (false, false, 0, false);
    for (index, character) in text.chars().enumerate() {
        if character == '\n' {
            newlines += 1;
            in_word = false;
            out.push(CharInfo {
                character,
                index,
                word: None,
                sentence,
                paragraph,
                whitespace: true,
            });
            continue;
        }
        let whitespace = character.is_whitespace();
        if !whitespace {
            if newlines >= 2 && seen_content {
                paragraph += 1;
                sentence += 1;
                pending_sentence = false;
            } else if pending_sentence
                && !matches!(
                    character,
                    '.' | '!' | '?' | '…' | '。' | '！' | '？' | '"' | '\'' | ')'
                )
            {
                sentence += 1;
                pending_sentence = false;
            }
            newlines = 0;
            seen_content = true;
            if !in_word {
                words += 1;
                in_word = true;
            }
            if matches!(character, '.' | '!' | '?' | '…' | '。' | '！' | '？') {
                pending_sentence = true;
            }
        } else {
            in_word = false;
        }
        out.push(CharInfo {
            character,
            index,
            word: (!whitespace).then(|| words - 1),
            sentence,
            paragraph,
            whitespace,
        });
    }
    out
}

/// Lays out a text and returns its measured data.
pub fn measure(font: &LoadedFont, text: &str, style: &TextStyle) -> TextMetrics {
    let size = style.size.max(1.0);
    let (ascent, descent, gap) = font.vertical_metrics(size);
    let natural = ascent - descent + gap;
    let line_height = natural * style.line_height.max(0.0);
    let chars = annotate(text);
    let advance_of = |info: &CharInfo| {
        font.advance(size, info.character)
            + style.letter_spacing
            + if info.whitespace {
                style.word_spacing
            } else {
                0.0
            }
    };

    // Break into lines: hard breaks at '\n', soft wraps at word boundaries.
    let mut lines: Vec<Vec<&CharInfo>> = vec![Vec::new()];
    let horizontal = matches!(
        style.direction,
        TextDirection::LeftToRight | TextDirection::RightToLeft
    );
    let mut width = 0.0;
    let mut position = 0;
    while position < chars.len() {
        let info = &chars[position];
        if info.character == '\n' {
            lines.push(Vec::new());
            width = 0.0;
            position += 1;
            continue;
        }
        // A whole word (or a single whitespace character) moves as one piece.
        let end = if info.whitespace {
            position + 1
        } else {
            chars[position..]
                .iter()
                .position(|next| next.whitespace)
                .map_or(chars.len(), |offset| position + offset)
        };
        let piece: f64 = chars[position..end].iter().map(advance_of).sum();
        if let (true, Some(max)) = (horizontal, style.max_width) {
            let line = lines.last().expect("at least one line");
            if !info.whitespace && !line.is_empty() && width + piece > max {
                lines.push(Vec::new());
                width = 0.0;
            }
        }
        let wrapped_start = lines.len() > 1 && style.max_width.is_some();
        let line = lines.last_mut().expect("at least one line");
        if !(info.whitespace && line.is_empty() && width == 0.0 && wrapped_start) {
            line.extend(chars[position..end].iter());
            width += piece;
        }
        position = end;
    }

    let mut glyphs = Vec::new();
    let mut line_infos = Vec::new();
    if horizontal {
        // Place each line left to right first, then align / mirror.
        let mut placed: Vec<Vec<(f64, f64, &CharInfo)>> = Vec::new();
        let mut widths = Vec::new();
        for line in &lines {
            let mut x = 0.0;
            let mut previous: Option<char> = None;
            let mut row = Vec::new();
            for info in line {
                if let Some(previous) = previous {
                    x += font.kern(size, previous, info.character);
                }
                let advance = advance_of(info);
                row.push((x, advance, *info));
                x += advance;
                previous = Some(info.character);
            }
            widths.push((x - style.letter_spacing).max(0.0));
            placed.push(row);
        }
        let block_width = widths.iter().copied().fold(0.0, f64::max);
        for (line_index, row) in placed.iter().enumerate() {
            let line_width = widths[line_index];
            let offset = match style.align {
                TextAlign::Start => 0.0,
                TextAlign::Center => (block_width - line_width) / 2.0,
                TextAlign::End => block_width - line_width,
            };
            let top = line_index as f64 * line_height;
            let baseline = top + (line_height - (ascent - descent)) / 2.0 + ascent;
            for (x, advance, info) in row {
                let x = match style.direction {
                    TextDirection::RightToLeft => block_width - offset - x - advance,
                    _ => offset + x,
                };
                glyphs.push(glyph(
                    info,
                    line_index,
                    Vector2 { x, y: top },
                    Vector2 {
                        x: *advance,
                        y: line_height,
                    },
                    *advance,
                    baseline,
                ));
            }
            let left = match style.direction {
                TextDirection::RightToLeft => block_width - offset - line_width,
                _ => offset,
            };
            line_infos.push(TextLine {
                text: lines[line_index]
                    .iter()
                    .map(|info| info.character)
                    .collect(),
                position: Vector2 { x: left, y: top },
                size: Vector2 {
                    x: line_width,
                    y: line_height,
                },
                baseline,
            });
        }
        let height = line_height * lines.len() as f64;
        return metrics(
            font,
            block_width,
            height,
            ascent,
            descent,
            line_height,
            line_infos,
            glyphs,
        );
    }

    // Vertical: each line is a column; characters stack along y.
    let column_width = size * style.line_height.max(0.0);
    let cell = |info: &CharInfo| {
        (ascent - descent)
            + style.letter_spacing
            + if info.whitespace {
                style.word_spacing
            } else {
                0.0
            }
    };
    let lengths: Vec<f64> = lines
        .iter()
        .map(|line| {
            (line.iter().map(|info| cell(info)).sum::<f64>() - style.letter_spacing).max(0.0)
        })
        .collect();
    let block_height = lengths.iter().copied().fold(0.0, f64::max);
    let columns = lines.len();
    let block_width = column_width * columns as f64;
    for (line_index, line) in lines.iter().enumerate() {
        let left = match style.direction {
            TextDirection::TopToBottom => (columns - 1 - line_index) as f64 * column_width,
            _ => line_index as f64 * column_width,
        };
        let offset = match style.align {
            TextAlign::Start => 0.0,
            TextAlign::Center => (block_height - lengths[line_index]) / 2.0,
            TextAlign::End => block_height - lengths[line_index],
        };
        let mut y = 0.0;
        for info in line {
            let height = cell(info);
            let advance = font.advance(size, info.character);
            let top = match style.direction {
                TextDirection::TopToBottom => offset + y,
                _ => block_height - offset - y - height,
            };
            let x = left + (column_width - advance) / 2.0;
            glyphs.push(glyph(
                info,
                line_index,
                Vector2 { x, y: top },
                Vector2 {
                    x: advance,
                    y: height,
                },
                height,
                top + ascent,
            ));
            y += height;
        }
        line_infos.push(TextLine {
            text: line.iter().map(|info| info.character).collect(),
            position: Vector2 { x: left, y: offset },
            size: Vector2 {
                x: column_width,
                y: lengths[line_index],
            },
            baseline: offset + ascent,
        });
    }
    metrics(
        font,
        block_width,
        block_height,
        ascent,
        descent,
        line_height,
        line_infos,
        glyphs,
    )
}

fn glyph(
    info: &CharInfo,
    line: usize,
    position: Vector2,
    size: Vector2,
    advance: f64,
    baseline: f64,
) -> TextGlyph {
    TextGlyph {
        character: info.character.to_string(),
        index: info.index,
        line,
        word: info.word,
        sentence: info.sentence,
        paragraph: info.paragraph,
        position,
        size,
        advance,
        baseline,
        whitespace: info.whitespace,
    }
}

#[allow(clippy::too_many_arguments)]
fn metrics(
    font: &LoadedFont,
    width: f64,
    height: f64,
    ascent: f64,
    descent: f64,
    line_height: f64,
    lines: Vec<TextLine>,
    glyphs: Vec<TextGlyph>,
) -> TextMetrics {
    TextMetrics {
        font: font.name.clone(),
        width,
        height,
        ascent,
        descent,
        line_height,
        baseline: lines.first().map_or(ascent, |line| line.baseline),
        lines,
        glyphs,
    }
}

fn blend(canvas: &mut RgbaImage, x: i64, y: i64, color: [f64; 4], coverage: f64) {
    if x < 0 || y < 0 || x >= canvas.width() as i64 || y >= canvas.height() as i64 {
        return;
    }
    let alpha = (color[3] * coverage).clamp(0.0, 1.0);
    if alpha <= 0.0 {
        return;
    }
    let pixel = canvas.get_pixel_mut(x as u32, y as u32);
    let below = pixel[3] as f64 / 255.0;
    let out = alpha + below * (1.0 - alpha);
    for channel in 0..3 {
        let top = color[channel] * 255.0;
        let bottom = pixel[channel] as f64;
        pixel[channel] = if out > 0.0 {
            ((top * alpha + bottom * below * (1.0 - alpha)) / out)
                .round()
                .clamp(0.0, 255.0) as u8
        } else {
            0
        };
    }
    pixel[3] = (out * 255.0).round().clamp(0.0, 255.0) as u8;
}

fn draw_glyphs(
    canvas: &mut RgbaImage,
    font: &LoadedFont,
    style: &TextStyle,
    glyphs: &[&TextGlyph],
    offset: (f64, f64),
) {
    let size = style.size.max(1.0);
    let color = [style.color.r, style.color.g, style.color.b, style.color.a];
    for glyph in glyphs.iter().filter(|glyph| !glyph.whitespace) {
        let Some(character) = glyph.character.chars().next() else {
            continue;
        };
        let x = glyph.position.x + offset.0;
        let baseline = glyph.baseline + offset.1;
        match &font.face {
            Some(face) => {
                let positioned = face.glyph_id(character).with_scale_and_position(
                    PxScale::from(size as f32),
                    ab_glyph::point(x as f32, baseline as f32),
                );
                if let Some(outlined) = face.outline_glyph(positioned) {
                    let bounds = outlined.px_bounds();
                    outlined.draw(|gx, gy, coverage| {
                        blend(
                            canvas,
                            bounds.min.x as i64 + gx as i64,
                            bounds.min.y as i64 + gy as i64,
                            color,
                            coverage as f64,
                        );
                    });
                }
            }
            None => {
                let Some(bits) = font8x8::UnicodeFonts::get(&font8x8::BASIC_FONTS, character)
                    .or_else(|| font8x8::UnicodeFonts::get(&font8x8::LATIN_FONTS, character))
                else {
                    continue;
                };
                let pixel = size / 8.0;
                let top = baseline - size;
                for (row, line) in bits.iter().enumerate() {
                    for column in 0..8 {
                        if line & (1 << column) == 0 {
                            continue;
                        }
                        let (x0, y0) = (x + column as f64 * pixel, top + row as f64 * pixel);
                        for py in y0.floor() as i64..(y0 + pixel).ceil() as i64 {
                            for px in x0.floor() as i64..(x0 + pixel).ceil() as i64 {
                                blend(canvas, px, py, color, 1.0);
                            }
                        }
                    }
                }
            }
        }
    }
}

fn finish(canvas: RgbaImage, style: &TextStyle) -> DynamicImage {
    let image = DynamicImage::ImageRgba8(canvas);
    match &style.effects {
        Some(effects) => osb_image::apply_options(image, effects),
        None => image,
    }
}

/// Renders a whole text into one image.
pub fn render(text: &str, style: &TextStyle, output: &str) -> Result<TextImage, String> {
    let font = load_font(&style.font)?;
    let metrics = measure(&font, text, style);
    let padding = style.padding as f64;
    let width = (metrics.width.ceil() + 2.0 * padding).max(1.0) as u32;
    let height = (metrics.height.ceil() + 2.0 * padding).max(1.0) as u32;
    let mut canvas = RgbaImage::from_pixel(width, height, Rgba([0, 0, 0, 0]));
    let glyphs: Vec<&TextGlyph> = metrics.glyphs.iter().collect();
    draw_glyphs(&mut canvas, &font, style, &glyphs, (padding, padding));
    let image = finish(canvas, style);
    osb_image::write_image(&image, output)?;
    Ok(TextImage {
        path: output.to_string(),
        width: image.width(),
        height: image.height(),
        metrics,
    })
}

fn units_of(metrics: &TextMetrics, unit: TextUnit) -> Vec<Vec<usize>> {
    let mut groups: Vec<(usize, Vec<usize>)> = Vec::new();
    for (index, glyph) in metrics.glyphs.iter().enumerate() {
        let key = match unit {
            TextUnit::Letter => {
                if glyph.whitespace {
                    continue;
                }
                index
            }
            TextUnit::Word => match glyph.word {
                Some(word) => word,
                None => continue,
            },
            TextUnit::Sentence => glyph.sentence,
            TextUnit::Line => glyph.line,
            TextUnit::Paragraph => glyph.paragraph,
            TextUnit::All => 0,
        };
        match groups.last_mut() {
            Some((last, members)) if *last == key => members.push(index),
            _ => groups.push((key, vec![index])),
        }
    }
    groups
        .into_iter()
        .map(|(_, mut members)| {
            // Drop leading/trailing whitespace; skip whitespace-only units.
            while members
                .first()
                .is_some_and(|&index| metrics.glyphs[index].whitespace)
            {
                members.remove(0);
            }
            while members
                .last()
                .is_some_and(|&index| metrics.glyphs[index].whitespace)
            {
                members.pop();
            }
            members
        })
        .filter(|members| !members.is_empty())
        .collect()
}

fn fnv1a(bytes: &[u8], mut hash: u64) -> u64 {
    for byte in bytes {
        hash ^= *byte as u64;
        hash = hash.wrapping_mul(0x0100_0000_01b3);
    }
    hash
}

/// Renders each unit of a text into its own image, reusing images whose
/// content hash already exists in the folder.
pub fn render_units(request: &TextUnitsRequest) -> Result<TextUnitsResult, String> {
    let style = &request.style;
    let font = load_font(&style.font)?;
    let metrics = measure(&font, &request.text, style);
    let padding = style.padding as f64;
    let directory = request.directory.trim_end_matches(['/', '\\']);
    if !directory.is_empty() {
        osb_core::io::create_dir_all(directory).map_err(|error| error.to_string())?;
    }
    let style_key = serde_json::to_string(style).unwrap_or_default();
    let mut used = HashSet::new();
    let mut units = Vec::new();
    let mut rendered = 0;
    for (index, members) in units_of(&metrics, request.unit).into_iter().enumerate() {
        let glyphs: Vec<&TextGlyph> = members
            .iter()
            .map(|&member| &metrics.glyphs[member])
            .collect();
        let ink: Vec<&&TextGlyph> = glyphs.iter().filter(|glyph| !glyph.whitespace).collect();
        let x0 = ink
            .iter()
            .map(|glyph| glyph.position.x)
            .fold(f64::INFINITY, f64::min);
        let y0 = ink
            .iter()
            .map(|glyph| glyph.position.y)
            .fold(f64::INFINITY, f64::min);
        let x1 = ink
            .iter()
            .map(|glyph| glyph.position.x + glyph.size.x)
            .fold(f64::NEG_INFINITY, f64::max);
        let y1 = ink
            .iter()
            .map(|glyph| glyph.position.y + glyph.size.y)
            .fold(f64::NEG_INFINITY, f64::max);
        let text: String = glyphs
            .iter()
            .map(|glyph| glyph.character.as_str())
            .collect();
        let width = ((x1 - x0).ceil() + 2.0 * padding).max(1.0) as u32;
        let height = ((y1 - y0).ceil() + 2.0 * padding).max(1.0) as u32;

        // The hash covers the style and the unit's glyphs relative to its box.
        let mut hash = fnv1a(style_key.as_bytes(), 0xcbf2_9ce4_8422_2325);
        for glyph in &glyphs {
            hash = fnv1a(glyph.character.as_bytes(), hash);
            let relative = [
                ((glyph.position.x - x0) * 64.0).round() as i64,
                ((glyph.baseline - y0) * 64.0).round() as i64,
            ];
            hash = fnv1a(&relative[0].to_le_bytes(), hash);
            hash = fnv1a(&relative[1].to_le_bytes(), hash);
        }
        let file = format!("{}{hash:016x}.png", request.prefix);
        let path = if directory.is_empty() {
            file.clone()
        } else {
            format!("{directory}/{file}")
        };
        if !(request.cache && osb_core::io::exists(&path)) && !used.contains(&file) {
            let mut canvas = RgbaImage::from_pixel(width, height, Rgba([0, 0, 0, 0]));
            draw_glyphs(
                &mut canvas,
                &font,
                style,
                &glyphs,
                (padding - x0, padding - y0),
            );
            let image = finish(canvas, style);
            osb_image::write_image(&image, &path)?;
            rendered += 1;
        }
        used.insert(file);
        let image_size = match image::image_dimensions(&path) {
            Ok((w, h)) => Vector2 {
                x: w as f64,
                y: h as f64,
            },
            Err(_) => Vector2 {
                x: width as f64,
                y: height as f64,
            },
        };
        units.push(TextUnitImage {
            text,
            path,
            index,
            center: Vector2 {
                x: (x0 + x1) / 2.0,
                y: (y0 + y1) / 2.0,
            },
            size: Vector2 {
                x: x1 - x0,
                y: y1 - y0,
            },
            image_size,
            glyphs: members,
        });
    }
    let mut removed = 0;
    if request.cleanup {
        let folder = if directory.is_empty() { "." } else { directory };
        if let Ok(entries) = osb_core::io::read_dir(folder) {
            for entry in entries {
                let name = entry.name;
                if entry.is_file
                    && name.starts_with(&request.prefix)
                    && name.ends_with(".png")
                    && !used.contains(&name)
                    && osb_core::io::remove_file(&entry.path).is_ok()
                {
                    removed += 1;
                }
            }
        }
    }
    Ok(TextUnitsResult {
        units,
        rendered,
        removed,
        metrics,
    })
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn annotates_words_sentences_and_paragraphs() {
        let chars = annotate("Hi there. Bye!\n\nNew");
        let at = |index: usize| &chars[index];
        assert_eq!(at(0).word, Some(0));
        assert_eq!(at(3).word, Some(1));
        assert_eq!(at(10).sentence, 1);
        assert_eq!(at(16).paragraph, 1);
        assert_eq!(at(16).sentence, 2);
    }

    #[test]
    fn measures_builtin_text_and_wraps() {
        let font = load_font(&TextFont::default()).unwrap();
        let style = TextStyle {
            size: 8.0,
            max_width: Some(30.0),
            ..TextStyle::default()
        };
        let metrics = measure(&font, "abc def", &style);
        assert_eq!(metrics.lines.len(), 2);
        assert_eq!(metrics.glyphs[4].line, 1);
        assert_eq!(metrics.glyphs[4].position.x, 0.0);
    }

    #[test]
    fn renders_cached_letter_units() {
        let directory = std::env::temp_dir().join(format!("osbtk-text-{}", std::process::id()));
        let request = TextUnitsRequest {
            text: "aa b".to_string(),
            directory: directory.to_string_lossy().to_string(),
            unit: TextUnit::Letter,
            style: TextStyle {
                size: 16.0,
                padding: 2,
                ..TextStyle::default()
            },
            prefix: "t-".to_string(),
            cache: true,
            cleanup: true,
        };
        let result = render_units(&request).unwrap();
        assert_eq!(result.units.len(), 3);
        assert_eq!(result.units[0].path, result.units[1].path);
        assert_eq!(result.rendered, 2);
        assert_eq!(result.units[0].image_size.x, 20.0);
        let _ = std::fs::remove_dir_all(directory);
    }

    #[test]
    fn measures_an_installed_font_when_available() {
        let font = TextFont {
            family: Some("Arial".to_string()),
            ..TextFont::default()
        };
        let Ok(font) = load_font(&font) else {
            return;
        };
        let metrics = measure(
            &font,
            "Hello",
            &TextStyle {
                size: 40.0,
                ..TextStyle::default()
            },
        );
        assert!(
            metrics.width > 40.0 && metrics.width < 200.0,
            "{}",
            metrics.width
        );
        assert!(metrics.ascent > 20.0);
    }
}
