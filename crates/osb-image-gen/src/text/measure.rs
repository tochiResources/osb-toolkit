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
