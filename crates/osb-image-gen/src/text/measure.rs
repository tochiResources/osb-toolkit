#[allow(unused_imports)]
use super::*;

pub(super) struct CharInfo {
    pub(super) character: char,
    pub(super) index: usize,
    pub(super) word: Option<usize>,
    pub(super) sentence: usize,
    pub(super) paragraph: usize,
    pub(super) whitespace: bool,
}

pub(super) fn annotate(text: &str) -> Vec<CharInfo> {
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
            } else if pending_sentence && !matches!(character, '.' | '!' | '?' | '"' | '\'' | ')') {
                sentence += 1;
                pending_sentence = false;
            }
            newlines = 0;
            seen_content = true;
            if !in_word {
                words += 1;
                in_word = true;
            }
            if matches!(character, '.' | '!' | '?') {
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

#[derive(Clone, Copy)]
enum AlignMode {
    Left,
    Center,
    Right,
}

fn align_modes(style: &TextStyle) -> (AlignMode, AlignMode, bool) {
    // (full-line alignment, last-line alignment, justify every line)
    match style.justify {
        Some(TextJustify::Left) => (AlignMode::Left, AlignMode::Left, false),
        Some(TextJustify::Right) => (AlignMode::Right, AlignMode::Right, false),
        Some(TextJustify::Center) => (AlignMode::Center, AlignMode::Center, false),
        Some(TextJustify::FullLeft) => (AlignMode::Left, AlignMode::Left, false),
        Some(TextJustify::FullRight) => (AlignMode::Left, AlignMode::Right, false),
        Some(TextJustify::FullCenter) => (AlignMode::Left, AlignMode::Center, false),
        Some(TextJustify::FullAll) => (AlignMode::Left, AlignMode::Left, true),
        None => match style.align {
            TextAlign::Start => (AlignMode::Left, AlignMode::Left, false),
            TextAlign::Center => (AlignMode::Center, AlignMode::Center, false),
            TextAlign::End => (AlignMode::Right, AlignMode::Right, false),
        },
    }
}

fn justify_full(justify: Option<TextJustify>) -> bool {
    matches!(
        justify,
        Some(
            TextJustify::FullLeft
                | TextJustify::FullRight
                | TextJustify::FullCenter
                | TextJustify::FullAll
        )
    )
}

/// Lays out a text and returns its measured data.
pub fn measure(font: &LoadedFont, text: &str, style: &TextStyle) -> TextMetrics {
    let size = style.size.max(1.0);
    let (ascent, descent, gap) = font.vertical_metrics(size);
    let natural = ascent - descent + gap;
    let line_height = natural * style.line_height.max(0.0);
    let chars = annotate(text);
    let styles: Vec<ResolvedCharStyle> = chars
        .iter()
        .map(|info| resolved_at(style, info.index))
        .collect();
    let wrap_width = style.box_width.or(style.max_width);
    let advance_of = |position: usize, info: &CharInfo| {
        let resolved = styles[position];
        let (visual, factor) = visual_char(info.character, resolved.caps);
        font.advance(resolved.size * factor, visual)
            + resolved.tracking
            + kern_adjust(style, info.index)
            + if info.whitespace {
                style.word_spacing
            } else {
                0.0
            }
    };

    // Break into lines: hard breaks at '\n', soft wraps at word boundaries.
    let mut lines: Vec<Vec<usize>> = vec![Vec::new()];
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
        let end = if info.whitespace {
            position + 1
        } else {
            chars[position..]
                .iter()
                .position(|next| next.whitespace)
                .map_or(chars.len(), |offset| position + offset)
        };
        let piece: f64 = (position..end).map(|at| advance_of(at, &chars[at])).sum();
        if let (true, Some(max)) = (horizontal, wrap_width) {
            let line = lines.last().expect("at least one line");
            if !info.whitespace && !line.is_empty() && width + piece > max {
                lines.push(Vec::new());
                width = 0.0;
            }
        }
        let wrapped_start = lines.len() > 1 && wrap_width.is_some();
        let line = lines.last_mut().expect("at least one line");
        if !(info.whitespace && line.is_empty() && width == 0.0 && wrapped_start) {
            line.extend(position..end);
            width += piece;
        }
        position = end;
    }

    let mut glyphs = Vec::new();
    let mut line_infos = Vec::new();
    if horizontal {
        let mut placed: Vec<Vec<(f64, f64, usize)>> = Vec::new();
        let mut widths = Vec::new();
        for line in &lines {
            let mut x = 0.0;
            let mut previous: Option<(usize, char)> = None;
            let mut row = Vec::new();
            for &index in line {
                let resolved = styles[index];
                let info = &chars[index];
                let (visual, _factor) = visual_char(info.character, resolved.caps);
                if let Some((previous_index, previous_char)) = previous {
                    x += font.kern(styles[previous_index].size, previous_char, visual);
                }
                let advance = advance_of(index, info);
                row.push((x, advance, index));
                x += advance;
                previous = Some((index, visual));
            }
            let trailing = line
                .last()
                .map(|&index| {
                    let resolved = styles[index];
                    resolved.tracking + kern_adjust(style, chars[index].index)
                })
                .unwrap_or(0.0);
            widths.push((x - trailing).max(0.0));
            placed.push(row);
        }
        let natural_width = widths.iter().copied().fold(0.0, f64::max);
        let (full_align, last_align, justify_every) = align_modes(style);
        let justify_all = justify_full(style.justify);
        let container = style
            .box_width
            .filter(|width| *width > 0.0)
            .unwrap_or(natural_width)
            .max(natural_width);
        let justify_target = style
            .box_width
            .or(style.max_width)
            .filter(|width| *width > 0.0)
            .unwrap_or(container)
            .max(natural_width);
        let last_line_index = placed.len().saturating_sub(1);
        for (line_index, row) in placed.iter_mut().enumerate() {
            let is_last = line_index == last_line_index;
            let do_justify = justify_all
                && (justify_every || !is_last)
                && row.len() > 1
                && justify_target > widths[line_index] + 1e-9;
            if do_justify {
                let gaps = row.len() - 1;
                let extra = (justify_target - widths[line_index]) / gaps as f64;
                let mut x = 0.0;
                for (entry_index, entry) in row.iter_mut().enumerate() {
                    if entry_index < gaps {
                        entry.1 += extra;
                    }
                    entry.0 = x;
                    x += entry.1;
                }
                widths[line_index] =
                    (x - styles[row.last().map_or(0, |entry| entry.2)].tracking).max(0.0);
            }
            let alignment = if is_last { last_align } else { full_align };
            let line_width = widths[line_index];
            let offset = match alignment {
                AlignMode::Left => 0.0,
                AlignMode::Center => (container - line_width) / 2.0,
                AlignMode::Right => container - line_width,
            };
            let top = line_index as f64 * line_height;
            let baseline = top + (line_height - (ascent - descent)) / 2.0 + ascent;
            for &(x, advance, index) in row.iter() {
                let info = &chars[index];
                let resolved = styles[index];
                let x = match style.direction {
                    TextDirection::RightToLeft => container - offset - x - advance,
                    _ => offset + x,
                };
                glyphs.push(glyph(
                    info,
                    line_index,
                    Vector2 { x, y: top },
                    Vector2 {
                        x: advance,
                        y: line_height,
                    },
                    advance,
                    baseline - resolved.baseline_shift,
                ));
            }
            let left = match style.direction {
                TextDirection::RightToLeft => container - offset - line_width,
                _ => offset,
            };
            line_infos.push(TextLine {
                text: lines[line_index]
                    .iter()
                    .map(|&index| chars[index].character)
                    .collect(),
                position: Vector2 { x: left, y: top },
                size: Vector2 {
                    x: line_width,
                    y: line_height,
                },
                baseline,
            });
        }
        let height = style
            .box_height
            .filter(|height| *height >= 0.0)
            .unwrap_or(line_height * lines.len() as f64);
        return metrics(
            font,
            container,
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
    let cell = |at: usize, info: &CharInfo| {
        let resolved = styles[at];
        (ascent - descent)
            + resolved.tracking
            + if info.whitespace {
                style.word_spacing
            } else {
                0.0
            }
    };
    let lengths: Vec<f64> = lines
        .iter()
        .map(|line| {
            (line.iter().map(|&at| cell(at, &chars[at])).sum::<f64>()
                - line.last().map(|&at| styles[at].tracking).unwrap_or(0.0))
            .max(0.0)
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
        for &at in line {
            let info = &chars[at];
            let resolved = styles[at];
            let height = cell(at, info);
            let (visual, factor) = visual_char(info.character, resolved.caps);
            let advance = font.advance(resolved.size * factor, visual);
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
                top + ascent - resolved.baseline_shift,
            ));
            y += height;
        }
        line_infos.push(TextLine {
            text: line.iter().map(|&at| chars[at].character).collect(),
            position: Vector2 { x: left, y: offset },
            size: Vector2 {
                x: column_width,
                y: lengths[line_index],
            },
            baseline: offset + ascent,
        });
    }
    let height = style
        .box_height
        .filter(|height| *height >= 0.0)
        .unwrap_or(block_height);
    metrics(
        font,
        block_width,
        height,
        ascent,
        descent,
        line_height,
        line_infos,
        glyphs,
    )
}
