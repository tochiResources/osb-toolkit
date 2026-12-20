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
