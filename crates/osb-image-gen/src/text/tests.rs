use super::*;
use osb_api::Color4;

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
fn loaded_fonts_are_reused_across_calls() {
    let first = load_font(&TextFont::default()).unwrap();
    let second = load_font(&TextFont::default()).unwrap();
    assert!(std::sync::Arc::ptr_eq(&first, &second));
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
    let directory = osb_core::io::temp_dir_guard("osbtk-text").unwrap();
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

#[test]
fn style_runs_justification_box_and_caps_layout_and_render() {
    let font = load_font(&TextFont::default()).unwrap();
    let style = TextStyle {
        size: 8.0,
        box_width: Some(24.0),
        box_height: Some(12.0),
        justify: Some(TextJustify::FullAll),
        runs: vec![
            TextStyleRun {
                length: 1,
                size: None,
                color: None,
                tracking: Some(0.0),
                baseline_shift: None,
                faux_bold: false,
                faux_italic: false,
                caps: None,
            },
            TextStyleRun {
                length: 1,
                size: None,
                color: None,
                tracking: Some(0.0),
                baseline_shift: Some(2.0),
                faux_bold: false,
                faux_italic: false,
                caps: Some(TextCaps::All),
            },
        ],
        ..TextStyle::default()
    };
    let metrics = measure(&font, "ab", &style);
    assert_eq!(metrics.width, 24.0);
    assert_eq!(metrics.height, 12.0);
    assert_eq!(metrics.glyphs.len(), 2);
    assert!(metrics.glyphs[1].position.x > metrics.glyphs[0].position.x + 8.0);
    // The second glyph's baseline shift raises it by 2 pixels.
    assert!((metrics.glyphs[0].baseline - metrics.glyphs[1].baseline - 2.0).abs() < 1e-9);

    // FullLeft only justifies non-last lines; wrapped lines fill the box width.
    let wrapped = TextStyle {
        size: 8.0,
        box_width: Some(24.0),
        justify: Some(TextJustify::FullLeft),
        ..TextStyle::default()
    };
    let wrapped_metrics = measure(&font, "ab cd", &wrapped);
    assert!(wrapped_metrics.lines.len() >= 2);
    assert!((wrapped_metrics.lines[0].size.x - 24.0).abs() < 1e-9);

    // Per-run colors render independently.
    let directory = osb_core::io::temp_dir_guard("osbtk-text-runs").unwrap();
    let output = directory.join("runs.png");
    let render_style = TextStyle {
        size: 16.0,
        runs: vec![
            TextStyleRun {
                length: 1,
                size: None,
                color: Some(Color4 {
                    r: 1.0,
                    g: 0.0,
                    b: 0.0,
                    a: 1.0,
                }),
                tracking: None,
                baseline_shift: None,
                faux_bold: true,
                faux_italic: true,
                caps: None,
            },
            TextStyleRun {
                length: 1,
                size: None,
                color: Some(Color4 {
                    r: 0.0,
                    g: 0.0,
                    b: 1.0,
                    a: 1.0,
                }),
                tracking: None,
                baseline_shift: None,
                faux_bold: false,
                faux_italic: false,
                caps: None,
            },
        ],
        ..TextStyle::default()
    };
    let image = render("AB", &render_style, output.to_str().unwrap()).unwrap();
    assert!(image.width > 16 && image.height >= 16);
    let pixels = image::open(&output).unwrap().to_rgba8();
    let red = pixels
        .pixels()
        .filter(|pixel| pixel[0] > 150 && pixel[2] < 80)
        .count();
    let blue = pixels
        .pixels()
        .filter(|pixel| pixel[2] > 150 && pixel[0] < 80)
        .count();
    assert!(red > 0 && blue > 0, "red={red} blue={blue}");
}
