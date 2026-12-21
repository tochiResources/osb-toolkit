#[allow(unused_imports)]
use super::*;

#[derive(Debug, Clone, Copy)]
pub(super) struct ResolvedCharStyle {
    pub(super) size: f64,
    pub(super) color: [f64; 4],
    pub(super) tracking: f64,
    pub(super) baseline_shift: f64,
    pub(super) faux_bold: bool,
    pub(super) faux_italic: bool,
    pub(super) caps: TextCaps,
}

fn run_at(style: &TextStyle, char_index: usize) -> Option<&TextStyleRun> {
    let mut cursor = 0usize;
    for run in &style.runs {
        let length = run.length as usize;
        let end = cursor.saturating_add(length);
        if char_index >= cursor && char_index < end {
            return Some(run);
        }
        cursor = end;
    }
    None
}

pub(super) fn resolved_at(style: &TextStyle, char_index: usize) -> ResolvedCharStyle {
    let run = run_at(style, char_index);
    ResolvedCharStyle {
        size: run.and_then(|run| run.size).unwrap_or(style.size).max(1.0),
        color: run
            .and_then(|run| run.color)
            .map(|color| [color.r, color.g, color.b, color.a])
            .unwrap_or([style.color.r, style.color.g, style.color.b, style.color.a]),
        tracking: run
            .and_then(|run| run.tracking)
            .unwrap_or(style.letter_spacing),
        baseline_shift: run.and_then(|run| run.baseline_shift).unwrap_or(0.0),
        faux_bold: run.is_some_and(|run| run.faux_bold),
        faux_italic: run.is_some_and(|run| run.faux_italic),
        caps: run.and_then(|run| run.caps).unwrap_or(TextCaps::Normal),
    }
}

pub(super) fn kern_adjust(style: &TextStyle, char_index: usize) -> f64 {
    let mut cursor = 0usize;
    for run in &style.kerning {
        let length = run.length as usize;
        let end = cursor.saturating_add(length);
        if char_index >= cursor && char_index < end {
            return run.amount;
        }
        cursor = end;
    }
    0.0
}

/// The rendered character and size factor for a capitalisation mode.
pub(super) fn visual_char(character: char, caps: TextCaps) -> (char, f64) {
    match caps {
        TextCaps::Normal => (character, 1.0),
        TextCaps::All => (character.to_uppercase().next().unwrap_or(character), 1.0),
        TextCaps::Small => (character.to_uppercase().next().unwrap_or(character), 0.8),
    }
}
