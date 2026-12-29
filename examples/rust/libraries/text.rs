// Text: styled text rendered to PNGs, split into letters, words or lines,
// and placed as storyboard sprites that can be animated one unit at a time.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example text

#[path = "../helpers.rs"]
mod helpers;

use helpers::create_temp_root;

use osb_sdk::models::{
    Color4, CommandRequestKind, CommandValue, ImageColor, ImageOptions, OsbOrigin, TextFont,
    TextUnit, Vector2,
};

use osb_sdk::osb_client::{
    CommandOptions, Generator, GeneratorContextOptions, Image, LayerTextCreateOptions, Text,
    TextRenderOptions, TextStyleCreateOptions, TextUnitsOptions,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("libraries-text")?;
    let root_text = root.to_string_lossy().to_string();

    let black = ImageColor {
        r: 0,
        g: 0,
        b: 0,
        a: 255,
    };

    // An empty font uses the built-in bitmap font; set `family` for a system font
    // or `path` for a font file. Effects apply to every rendered image.
    let style = Text::create_style(TextStyleCreateOptions {
        size: Some(32.0),
        color: Some(Color4 {
            r: 1.0,
            g: 1.0,
            b: 1.0,
            a: 1.0,
        }),

        font: Some(TextFont::default()),
        letter_spacing: Some(2.0),
        effects: Some(ImageOptions {
            outline: Some(Some(Box::new(Image::create_outline((2, black.clone()))?))),
            ..Default::default()
        }),
        ..Default::default()
    })?;

    let metrics = Text::measure(("Hello osbTK".to_string(),))?;

    let image = Text::render(TextRenderOptions {
        style: Some(style.clone()),
        ..(
            "Hello osbTK".to_string(),
            root.join("title.png").to_string_lossy().to_string(),
        )
            .into()
    })?;
    // One PNG per word, named by content so reruns reuse them.
    let words = Text::render_units(TextUnitsOptions {
        unit: Some(TextUnit::Word),
        style: Some(style.clone()),
        cleanup: Some(true),
        ..(
            "Hello wide world".to_string(),
            root.join("words").to_string_lossy().to_string(),
        )
            .into()
    })?;

    // createText returns a new group holding one sprite per letter, in reading order.
    let mut generator = Generator::new((640.0, 480.0));

    generator.configure_context(GeneratorContextOptions {
        mapset_path: Some(root_text.clone()),
        ..Default::default()
    })?;

    let mut layer = generator.get_layer("Foreground")?;

    let mut text = layer.create_text(LayerTextCreateOptions {
        position: Some(Vector2::new(320.0, 240.0)),
        unit: Some(TextUnit::Letter),
        style: Some(style),
        anchor: Some(OsbOrigin::Centre),
        .."HELLO".to_string().into()
    })?;

    let units = text.sprites()?.sprites;

    for index in 0..units.len() {
        let start = index as f64 * 80.0;
        let mut letter = text.get_sprite(index as i32)?;

        letter.command(CommandOptions {
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(1.0)),
            ..(CommandRequestKind::Fade, start, start + 300.0).into()
        })?;
    }

    let summary = json!({
        "size": [metrics.width, metrics.height],
        "image": [image.width, image.height],
        "words": words.units.iter().map(|unit| unit.text.clone()).collect::<Vec<_>>(),
        "letters": units.len(),
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    std::fs::remove_dir_all(&root)?;
    Ok(())
}
