use osb_api::after_effects::{
    AeItem, AeLayer, AeLayerStyle, AeLayerType, AeMask, AeShape, AeText, AeTextAnimator,
    AeTextSelector,
};

use super::*;

fn rect_shape(color: &str) -> AeShape {
    AeShape {
        shape_type: "rect".to_string(),
        pos_offset_x: Some(0.0),
        pos_offset_y: Some(0.0),
        shape_size_x: Some(40.0),
        shape_size_y: Some(20.0),
        has_fill: true,
        fill_color: Some(color.to_string()),
        fill_opacity: Some(100.0),
        ..AeShape::default()
    }
}

#[test]
fn renders_shape_layer_with_styles_and_masks() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let mut layer = AeLayer {
        layer_type: AeLayerType::Shape,
        shapes: vec![rect_shape("#ff0000")],
        ..AeLayer::default()
    };
    layer.layer_styles.push(AeLayerStyle {
        name: "Drop Shadow".to_string(),
        properties: Some(serde_json::json!({
            "ADBE Drop Shadow-0001": 45.0,
            "ADBE Drop Shadow-0002": 80.0
        })),
    });
    let settings = AeRenderSettings::default();
    let output = render_layer(&layer, &comp, &settings).unwrap();
    let (width, height) = output.image.dimensions();
    assert!(width >= 50 && width == height);
    let center = output.image.get_pixel(width / 2, height / 2);
    assert!(center[0] > 200 && center[1] < 60 && center[3] == 255);
    // The shadow adds semi-transparent dark pixels around the rectangle.
    assert!(output
        .image
        .pixels()
        .any(|pixel| pixel[3] > 20 && pixel[3] < 240 && pixel[0] < 120));

    let mask = AeMask {
        name: Some("Mask".to_string()),
        mode: "add".to_string(),
        inverted: true,
        opacity: 100.0,
        path: Some(serde_json::json!({
            "closed": true,
            "vertices": [
                { "position": [-1000.0, -1000.0] },
                { "position": [1000.0, -1000.0] },
                { "position": [1000.0, 1000.0] },
                { "position": [-1000.0, 1000.0] }
            ]
        })),
        ..AeMask::default()
    };
    layer.layer_styles.clear();
    layer.masks.push(mask);
    let masked = render_layer(&layer, &comp, &settings).unwrap();
    let (mw, mh) = masked.image.dimensions();
    assert_eq!(masked.image.get_pixel(mw / 2, mh / 2)[3], 0);
}

#[test]
fn renders_whole_and_per_glyph_text_with_animators() {
    let comp = AeItem {
        width: 640,
        height: 480,
        ..AeItem::default()
    };
    let text = AeText {
        input: "AB".to_string(),
        font_size: Some(32.0),
        color: Some("#ff0000".to_string()),
        has_color_fill: true,
        animators: vec![AeTextAnimator {
            name: "Animator 1".to_string(),
            properties: Some(serde_json::json!({
                "ADBE Text Position 3D": [10.0, 0.0, 0.0],
                "ADBE Text Opacity": 50.0
            })),
            selectors: vec![AeTextSelector {
                shape: "rampUp".to_string(),
                based_on: "characters".to_string(),
                ..AeTextSelector::default()
            }],
        }],
        ..AeText::default()
    };
    let layer = AeLayer {
        layer_type: AeLayerType::Text,
        text: Some(text),
        ..AeLayer::default()
    };
    let whole = render_layer(&layer, &comp, &AeRenderSettings::default()).unwrap();
    assert!(whole.glyphs.is_empty());
    let (width, height) = whole.image.dimensions();
    assert!(width > 16 && height > 16);
    assert!(whole
        .image
        .pixels()
        .any(|pixel| pixel[3] > 100 && pixel[0] > 150));

    let per_glyph = render_layer(
        &layer,
        &comp,
        &AeRenderSettings {
            per_glyph_text: true,
            supersample: 1,
            animator_expression_weights: &[],
        },
    )
    .unwrap();
    assert_eq!(per_glyph.glyphs.len(), 2);
    let first = &per_glyph.glyphs[0];
    let second = &per_glyph.glyphs[1];
    assert_eq!(first.color, "#ff0000");
    assert!(!first.image.pixels().all(|pixel| pixel[3] == 0));
    // Per-glyph textures are rendered white and tinted by the C command.
    assert!(first
        .image
        .pixels()
        .any(|pixel| pixel[3] > 100 && pixel[0] > 200 && pixel[1] > 200 && pixel[2] > 200));
    assert!(second.center.x > first.center.x);
    assert!(second.opacity < first.opacity + 1e-9);
}
