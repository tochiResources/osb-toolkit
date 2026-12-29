//! Text documents (`LIST btdk`) in the PostScript-like dictionary format.

use super::node::Node;

use super::project::{Layer, Property};
use super::textdict::parse_dict;
pub use super::textdict::{parse_text_dict, TextValue};

fn usize_of(value: &TextValue) -> Option<usize> {
    usize::try_from(value.as_i64()?).ok()
}

fn colour_of(style: &TextValue, slot: &str) -> Option<[f64; 4]> {
    let colour = style.get(slot)?.get("0")?.get("1")?;
    Some([
        colour.at(0)?.as_f64()?,
        colour.at(1)?.as_f64()?,
        colour.at(2)?.as_f64()?,
        colour.at(3)?.as_f64()?,
    ])
}

fn number(style: &TextValue, slot: &str, default: f64) -> f64 {
    style
        .get(slot)
        .and_then(TextValue::as_f64)
        .filter(|value| value.is_finite())
        .unwrap_or(default)
}

fn flag(style: &TextValue, slot: &str, default: bool) -> bool {
    match style.get(slot) {
        Some(TextValue::Bool(value)) => *value,
        _ => default,
    }
}

/// Paragraph justification.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum Justification {
    Left,
    Right,
    Center,
    FullLeft,
    FullRight,
    FullCenter,
    FullAll,
    Other(i64),
}

/// Capitalisation of a style run.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum Caps {
    Normal,
    Small,
    All,
    Other(i64),
}

/// Superscript/subscript of a style run.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum FontBaseline {
    Normal,
    Superscript,
    Subscript,
    Other(i64),
}

/// Automatic kerning of a style run.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum AutoKern {
    None,
    Metrics,
    Optical,
    Other(i64),
}

/// Characters with one manual kerning amount.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct KernRun {
    pub length: usize,
    pub amount: Option<f64>,
}

/// A paragraph run.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct ParagraphRun {
    pub length: usize,
    pub justification: Justification,
    pub first_line_indent: f64,
    pub start_indent: f64,
    pub end_indent: f64,
    pub space_before: f64,
    pub space_after: f64,
    pub leading_type: i64,
    pub auto_hyphenate: bool,
    pub hanging_roman: bool,
    pub every_line_composer: bool,
    pub direction: i64,
}

/// A style run.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct StyleRun {
    pub length: usize,
    pub font_size: f64,
    pub fill_argb: [f64; 4],
    pub stroke_argb: Option<[f64; 4]>,
    pub tracking: f64,
    pub faux_bold: bool,
    pub faux_italic: bool,
    pub caps: Caps,
    pub auto_leading: bool,
    pub leading: Option<f64>,
    pub font_index: usize,
    pub baseline: FontBaseline,
    pub horizontal_scale: f64,
    pub vertical_scale: f64,
    pub baseline_shift: f64,
    pub auto_kern: AutoKern,
    pub ligatures: bool,
    pub baseline_direction: i64,
    pub tsume: f64,
    pub no_break: bool,
    pub apply_fill: bool,
    pub apply_stroke: bool,
    pub stroke_over_fill: bool,
    pub line_join: i64,
    pub stroke_width: f64,
    pub digit_set: i64,
}

/// The frame of paragraph (box) text.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct TextBox {
    pub x: f64,
    pub y: f64,
    pub width: f64,
    pub height: f64,
}

/// The verified fields of a layer's text document.
#[derive(Debug, Clone, PartialEq)]
pub struct TextDocument {
    pub text: String,
    pub raw_text: String,
    pub font_size: f64,
    pub fill_argb: [f64; 4],
    pub font_index: usize,
    pub font: Option<String>,
    pub fonts: Vec<String>,
    pub paragraphs: Vec<ParagraphRun>,
    pub style_runs: Vec<StyleRun>,
    pub text_box: Option<TextBox>,
    pub incomplete_runs: usize,
    pub kerning: Vec<KernRun>,
    pub line_orientation: Option<i64>,
}

impl TextDocument {
    pub fn parse(body: &[u8]) -> Option<Self> {
        let top = parse_dict(body);
        let run = top.get("1")?.get("1")?.at(0)?.get("0")?;
        let raw_text = run.get("0")?.as_str()?.to_string();
        let style = run.get("6")?.get("0")?.at(0).and_then(style_of_run)?;
        let fill_argb = colour_of(style, "53")?;
        let font_index = usize::try_from(style.get("0")?.as_i64()?).ok()?;
        let fonts: Vec<String> = match top
            .get("0")
            .and_then(|v| v.get("1"))
            .and_then(|v| v.get("0"))
        {
            Some(TextValue::Array(items)) => items
                .iter()
                .map(|entry| {
                    entry
                        .get("0")
                        .and_then(|v| v.get("0"))
                        .and_then(|v| v.get("0"))
                        .and_then(TextValue::as_str)
                        .unwrap_or_default()
                        .to_string()
                })
                .collect(),
            _ => Vec::new(),
        };
        let mut incomplete = 0usize;
        let paragraphs = paragraph_runs(run, &mut incomplete);
        let style_runs = style_runs(run, &mut incomplete);
        let kerning = kern_runs(run);
        let line_orientation = top
            .get("0")
            .and_then(|v| v.get("8"))
            .and_then(|v| v.get("0"))
            .and_then(|v| v.at(0))
            .and_then(|v| v.get("0"))
            .and_then(|v| v.get("2"))
            .and_then(|v| v.get("1"))
            .and_then(TextValue::as_i64);
        Some(TextDocument {
            text: raw_text.trim_end_matches('\r').to_string(),
            raw_text: raw_text.clone(),
            font_size: style.get("1")?.as_f64()?,
            fill_argb,
            font: fonts
                .get(font_index)
                .filter(|font| !font.is_empty())
                .cloned(),
            font_index,
            fonts,
            paragraphs,
            style_runs,
            text_box: text_box(&top),
            incomplete_runs: incomplete,
            kerning,
            line_orientation,
        })
    }

    pub fn paragraph_texts(&self) -> Vec<&str> {
        self.raw_text
            .strip_suffix('\r')
            .unwrap_or(&self.raw_text)
            .split('\r')
            .collect()
    }

    pub fn fill_rgb(&self) -> [f64; 3] {
        let [_, r, g, b] = self.fill_argb;
        [r, g, b]
    }

    pub fn font_of(&self, run: &StyleRun) -> Option<&str> {
        self.fonts
            .get(run.font_index)
            .map(String::as_str)
            .filter(|font| !font.is_empty())
    }
}

fn paragraph_runs(run: &TextValue, incomplete: &mut usize) -> Vec<ParagraphRun> {
    let Some(TextValue::Array(items)) = run.get("5").and_then(|v| v.get("0")) else {
        return Vec::new();
    };
    let mut out: Vec<ParagraphRun> = Vec::new();
    for entry in items {
        let Some(length) = entry.get("1").and_then(usize_of) else {
            *incomplete += 1;
            continue;
        };
        let para = entry
            .get("0")
            .and_then(|v| v.get("0"))
            .and_then(|v| v.get("5"));
        let justification = match para.and_then(|v| v.get("0")).and_then(TextValue::as_i64) {
            Some(0) => Justification::Left,
            Some(1) => Justification::Right,
            Some(2) => Justification::Center,
            Some(3) => Justification::FullLeft,
            Some(4) => Justification::FullRight,
            Some(5) => Justification::FullCenter,
            Some(6) => Justification::FullAll,
            Some(other) => Justification::Other(other),
            None => {
                *incomplete += 1;
                out.last().map_or(Justification::Left, |p| p.justification)
            }
        };
        let num = |slot: &str| {
            para.and_then(|v| v.get(slot))
                .and_then(TextValue::as_f64)
                .filter(|value| value.is_finite())
                .unwrap_or(0.0)
        };
        let int = |slot: &str, default: i64| {
            para.and_then(|v| v.get(slot))
                .and_then(TextValue::as_i64)
                .unwrap_or(default)
        };
        let flag = |slot: &str, default: bool| match para.and_then(|v| v.get(slot)) {
            Some(TextValue::Bool(value)) => *value,
            _ => default,
        };
        out.push(ParagraphRun {
            length,
            justification,
            first_line_indent: num("1"),
            start_indent: num("2"),
            end_indent: num("3"),
            space_before: num("4"),
            space_after: num("5"),
            leading_type: int("8", 0),
            auto_hyphenate: flag("9", true),
            hanging_roman: flag("21", false),
            every_line_composer: flag("29", false),
            direction: int("33", 0),
        });
    }
    out
}

fn style_runs(run: &TextValue, incomplete: &mut usize) -> Vec<StyleRun> {
    let Some(TextValue::Array(items)) = run.get("6").and_then(|v| v.get("0")) else {
        return Vec::new();
    };
    let mut out: Vec<StyleRun> = Vec::new();
    for entry in items {
        let Some(length) = entry.get("1").and_then(usize_of) else {
            *incomplete += 1;
            continue;
        };
        let Some(style) = style_of_run(entry) else {
            *incomplete += 1;
            continue;
        };
        let previous = out.last().copied();
        let fallback = previous.unwrap_or_else(default_style);
        let int_code = |slot: &str, default: i64| {
            style
                .get(slot)
                .and_then(TextValue::as_i64)
                .unwrap_or(default)
        };
        out.push(StyleRun {
            length,
            font_size: style
                .get("1")
                .and_then(TextValue::as_f64)
                .filter(|v| v.is_finite())
                .unwrap_or(fallback.font_size),
            fill_argb: colour_of(style, "53").unwrap_or(fallback.fill_argb),
            stroke_argb: colour_of(style, "54"),
            tracking: number(style, "8", 0.0),
            faux_bold: flag(style, "2", false),
            faux_italic: flag(style, "3", false),
            caps: match number(style, "12", 0.0).round() as i64 {
                0 => Caps::Normal,
                1 => Caps::Small,
                2 => Caps::All,
                other => Caps::Other(other),
            },
            auto_leading: flag(style, "4", false),
            leading: style.get("5").and_then(TextValue::as_f64),
            font_index: style
                .get("0")
                .and_then(TextValue::as_i64)
                .and_then(|v| usize::try_from(v).ok())
                .unwrap_or(fallback.font_index),
            baseline: match number(style, "13", 0.0).round() as i64 {
                0 => FontBaseline::Normal,
                1 => FontBaseline::Superscript,
                2 => FontBaseline::Subscript,
                other => FontBaseline::Other(other),
            },
            horizontal_scale: number(style, "6", 1.0),
            vertical_scale: number(style, "7", 1.0),
            baseline_shift: number(style, "9", 0.0),
            auto_kern: match int_code("11", 1) {
                0 => AutoKern::None,
                1 => AutoKern::Metrics,
                2 => AutoKern::Optical,
                other => AutoKern::Other(other),
            },
            ligatures: flag(style, "18", false),
            baseline_direction: int_code("35", 1),
            tsume: number(style, "36", 0.0),
            no_break: flag(style, "52", false),
            apply_fill: flag(style, "56", true),
            apply_stroke: flag(style, "57", false),
            stroke_over_fill: flag(style, "58", true),
            line_join: int_code("62", 0),
            stroke_width: number(style, "63", 1.0),
            digit_set: int_code("70", 0),
        });
    }
    out
}

fn default_style() -> StyleRun {
    StyleRun {
        length: 0,
        font_size: 100.0,
        fill_argb: [1.0; 4],
        stroke_argb: None,
        tracking: 0.0,
        faux_bold: false,
        faux_italic: false,
        caps: Caps::Normal,
        auto_leading: false,
        leading: Some(98.0),
        font_index: 0,
        baseline: FontBaseline::Normal,
        horizontal_scale: 1.0,
        vertical_scale: 1.0,
        baseline_shift: 0.0,
        auto_kern: AutoKern::Metrics,
        ligatures: false,
        baseline_direction: 1,
        tsume: 0.0,
        no_break: false,
        apply_fill: true,
        apply_stroke: false,
        stroke_over_fill: true,
        line_join: 0,
        stroke_width: 1.0,
        digit_set: 0,
    }
}

fn style_of_run(entry: &TextValue) -> Option<&TextValue> {
    let holder = entry.get("0")?.get("0")?;
    // Authentic AE text COS keeps the style at `<run>/0/0/6`; older
    // synthetic fixtures nested one extra `/0` wrapper (`.../0/0/0/6`).
    holder.get("6").or_else(|| holder.get("0")?.get("6"))
}

fn kern_runs(run: &TextValue) -> Vec<KernRun> {
    let Some(TextValue::Array(items)) = run.get("8").and_then(|v| v.get("0")) else {
        return Vec::new();
    };
    let mut runs: Vec<KernRun> = Vec::new();
    for entry in items {
        let Some(length) = entry.get("1").and_then(usize_of) else {
            continue;
        };
        let amount = entry
            .get("0")
            .and_then(|v| v.get("0"))
            .and_then(TextValue::as_f64)
            .filter(|v| v.is_finite());
        let Some(amount) = amount else {
            continue;
        };
        if let Some(last) = runs.last_mut().filter(|last| last.amount == Some(amount)) {
            last.length = last.length.saturating_add(length);
        } else {
            runs.push(KernRun {
                length,
                amount: Some(amount),
            });
        }
    }
    if runs.iter().any(|run| run.amount.is_some_and(|a| a != 0.0)) {
        runs
    } else {
        Vec::new()
    }
}

fn text_box(top: &TextValue) -> Option<TextBox> {
    let frame = top.get("0")?.get("8")?.get("0")?.at(0)?.get("0")?;
    if frame.get("2")?.get("0")?.as_i64()? != 1 {
        return None;
    }
    let TextValue::Array(coords) = frame.get("1")?.get("0")? else {
        return None;
    };
    let numbers: Vec<f64> = coords
        .iter()
        .map(TextValue::as_f64)
        .collect::<Option<_>>()?;
    let pairs: Vec<[f64; 2]> = numbers
        .as_chunks::<2>()
        .0
        .iter()
        .map(|pair| [pair[0], pair[1]])
        .collect();
    if pairs.is_empty() {
        return None;
    }
    let x = pairs.iter().map(|p| p[0]).fold(f64::INFINITY, f64::min);
    let y = pairs.iter().map(|p| p[1]).fold(f64::INFINITY, f64::min);
    let max_x = pairs.iter().map(|p| p[0]).fold(f64::NEG_INFINITY, f64::max);
    let max_y = pairs.iter().map(|p| p[1]).fold(f64::NEG_INFINITY, f64::max);
    Some(TextBox {
        x,
        y,
        width: max_x - x,
        height: max_y - y,
    })
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    fn source_text_record(&self) -> Option<Node<'f, 'a>> {
        let root = self.chunk.child_list(b"tdgp")?;
        root.children()
            .filter(|group| group.is_list(b"tdgp"))
            .find_map(|group| group.child_list(b"btds"))
    }

    pub fn text_document(&self) -> Option<TextDocument> {
        let btds = self.source_text_record()?;
        let mut stack = vec![btds];
        while let Some(node) = stack.pop() {
            if node.is_list(b"btdk") {
                return TextDocument::parse(node.bytes()?);
            }
            let mut children: Vec<_> = node.children().collect();
            children.reverse();
            stack.extend(children);
        }
        None
    }

    pub fn source_text_property(&self) -> Option<Property<'f, 'a>> {
        Property::from_chunk(self.source_text_record()?.child_list(b"tdbs")?)
    }

    pub fn text_document_count(&self) -> usize {
        let Some(btds) = self.source_text_record() else {
            return 0;
        };
        let mut count = 0usize;
        let mut stack = vec![btds];
        while let Some(node) = stack.pop() {
            if node.is_list(b"btdk") {
                count += 1;
            }
            stack.extend(node.children());
        }
        count
    }
}
