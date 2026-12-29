#[allow(unused_imports)]
use super::*;

pub(super) fn glyph(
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
pub(super) fn metrics(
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

pub(super) fn blend(canvas: &mut RgbaImage, x: i64, y: i64, color: [f64; 4], coverage: f64) {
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

pub(super) fn draw_glyphs(
    canvas: &mut RgbaImage,
    font: &LoadedFont,
    style: &TextStyle,
    glyphs: &[&TextGlyph],
    offset: (f64, f64),
) {
    for glyph in glyphs.iter().filter(|glyph| !glyph.whitespace) {
        let Some(character) = glyph.character.chars().next() else {
            continue;
        };
        let resolved = resolved_at(style, glyph.index);
        let (visual, factor) = visual_char(character, resolved.caps);
        let size = resolved.size.max(1.0) * factor;
        let color = resolved.color;
        let x = glyph.position.x + offset.0;
        let baseline = glyph.baseline + offset.1;
        let bold_offset = if resolved.faux_bold {
            (size / 32.0).max(0.5)
        } else {
            0.0
        };
        let passes = if resolved.faux_bold { 2 } else { 1 };
        match &font.face {
            Some(face) => {
                for pass in 0..passes {
                    let shift_x = if pass == 0 { 0.0 } else { bold_offset };
                    let positioned = face.glyph_id(visual).with_scale_and_position(
                        PxScale::from(size as f32),
                        ab_glyph::point(x as f32, baseline as f32),
                    );
                    if let Some(outlined) = face.outline_glyph(positioned) {
                        let bounds = outlined.px_bounds();
                        outlined.draw(|gx, gy, coverage| {
                            let py = bounds.min.y as i64 + gy as i64;
                            let shear = if resolved.faux_italic {
                                ((baseline - py as f64) * 0.2).round() as i64
                            } else {
                                0
                            };
                            let px =
                                bounds.min.x as i64 + gx as i64 + shear + shift_x.round() as i64;
                            blend(canvas, px, py, color, coverage as f64);
                        });
                    }
                }
            }
            None => {
                let Some(bits) = font8x8::UnicodeFonts::get(&font8x8::BASIC_FONTS, visual)
                    .or_else(|| font8x8::UnicodeFonts::get(&font8x8::LATIN_FONTS, visual))
                else {
                    continue;
                };
                let pixel = size / 8.0;
                let top = baseline - size;
                for pass in 0..passes {
                    let bold_x = if pass == 0 { 0.0 } else { bold_offset.max(1.0) };
                    for (row, line) in bits.iter().enumerate() {
                        let y0 = top + row as f64 * pixel;
                        let shear = if resolved.faux_italic {
                            ((baseline - y0) * 0.2).round()
                        } else {
                            0.0
                        };
                        for column in 0..8 {
                            if line & (1 << column) == 0 {
                                continue;
                            }
                            let x0 = x + shear + bold_x + column as f64 * pixel;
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
}

pub(super) fn finish(canvas: RgbaImage, style: &TextStyle) -> DynamicImage {
    let image = DynamicImage::ImageRgba8(canvas);
    match &style.effects {
        Some(effects) => osb_image::apply_options(image, effects),
        None => image,
    }
}

/// Renders a whole text into one image.
pub fn render(text: &str, style: &TextStyle, output: &str) -> Result<TextImage, String> {
    let (image, metrics) = render_to_image(text, style)?;
    osb_image::write_image(&DynamicImage::ImageRgba8(image.clone()), output)?;
    Ok(TextImage {
        path: output.to_string(),
        width: image.width(),
        height: image.height(),
        metrics,
    })
}

/// Renders a whole text into an in-memory RGBA image.
pub fn render_to_image(text: &str, style: &TextStyle) -> Result<(RgbaImage, TextMetrics), String> {
    let font = load_font(&style.font)?;
    let metrics = measure(&font, text, style);
    let padding = style.padding as f64;
    let width = (metrics.width.ceil() + 2.0 * padding).max(1.0) as u32;
    let height = (metrics.height.ceil() + 2.0 * padding).max(1.0) as u32;
    let mut canvas = RgbaImage::from_pixel(width, height, Rgba([0, 0, 0, 0]));
    let glyphs: Vec<&TextGlyph> = metrics.glyphs.iter().collect();
    draw_glyphs(&mut canvas, &font, style, &glyphs, (padding, padding));
    let image = finish(canvas, style).to_rgba8();
    Ok((image, metrics))
}

/// Renders a text centered in a transparent square around its block center.
pub fn render_centered(text: &str, style: &TextStyle) -> Result<(RgbaImage, TextMetrics), String> {
    let font = load_font(&style.font)?;
    let metrics = measure(&font, text, style);
    let padding = style.padding.max(1) as f64;
    let half = (metrics.width.max(metrics.height) / 2.0).ceil() + padding;
    let side = (half * 2.0).max(1.0) as u32;
    let mut canvas = RgbaImage::from_pixel(side, side, Rgba([0, 0, 0, 0]));
    let offset = (half - metrics.width / 2.0, half - metrics.height / 2.0);
    let glyphs: Vec<&TextGlyph> = metrics.glyphs.iter().collect();
    draw_glyphs(&mut canvas, &font, style, &glyphs, offset);
    let image = finish(canvas, style).to_rgba8();
    Ok((image, metrics))
}

/// A glyph rendered into its own sprite image, with its center relative to the
/// text block center.
#[derive(Debug, Clone)]
pub struct RenderedGlyphImage {
    pub glyph_index: usize,
    pub character: String,
    pub image: RgbaImage,
    pub center: Vector2,
    pub size: Vector2,
}

/// Renders every non-whitespace glyph into its own padded sprite image.
pub fn render_glyph_sprites(
    text: &str,
    style: &TextStyle,
) -> Result<(Vec<RenderedGlyphImage>, TextMetrics), String> {
    let font = load_font(&style.font)?;
    let metrics = measure(&font, text, style);
    let padding = style.padding as f64;
    let block_center = (metrics.width / 2.0, metrics.height / 2.0);
    let mut out = Vec::new();
    for (index, glyph) in metrics.glyphs.iter().enumerate() {
        if glyph.whitespace {
            continue;
        }
        let width = (glyph.size.x.ceil() + 2.0 * padding).max(1.0) as u32;
        let height = (glyph.size.y.ceil() + 2.0 * padding).max(1.0) as u32;
        let mut canvas = RgbaImage::from_pixel(width, height, Rgba([0, 0, 0, 0]));
        draw_glyphs(
            &mut canvas,
            &font,
            style,
            &[glyph],
            (padding - glyph.position.x, padding - glyph.position.y),
        );
        let image = finish(canvas, style).to_rgba8();
        out.push(RenderedGlyphImage {
            glyph_index: index,
            character: glyph.character.clone(),
            image,
            center: Vector2 {
                x: glyph.position.x + glyph.size.x / 2.0 - block_center.0,
                y: glyph.position.y + glyph.size.y / 2.0 - block_center.1,
            },
            size: Vector2 {
                x: glyph.size.x,
                y: glyph.size.y,
            },
        });
    }
    Ok((out, metrics))
}

pub(super) fn units_of(metrics: &TextMetrics, unit: TextUnit) -> Vec<Vec<usize>> {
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

pub(super) fn fnv1a(bytes: &[u8], mut hash: u64) -> u64 {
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
