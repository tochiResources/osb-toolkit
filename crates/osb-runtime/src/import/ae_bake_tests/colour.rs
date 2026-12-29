use super::*;

fn gain(params: serde_json::Value) -> crate::after_effects::AeEffect {
    crate::after_effects::AeEffect {
        effect_index: 1,
        match_name: "ADBE Gamma/Pedestal/Gain2".to_string(),
        effect_type: "fill".to_string(),
        params: Some(params),
        enabled: true,
        ..Default::default()
    }
}

fn tinted_image(effect: crate::after_effects::AeEffect) -> AeLayer {
    let mut image = layer(10, "tinted", AeLayerType::Image);
    image.path = Some("sb/dot.png".to_string());
    image.effects_enabled = true;
    image.effects.push(effect);
    image
}

#[test]
fn gain_colour_on_an_image_becomes_a_colour_command_without_rendering() {
    let directory = temp_dir("gain-image");
    let project = make_project(
        "Main",
        vec![tinted_image(gain(serde_json::json!({
            "ADBE Gamma/Pedestal/Gain2-0004": [{ "time": 0.0, "value": 1.0 }],
            "ADBE Gamma/Pedestal/Gain2-0007": [{ "time": 0.0, "value": 0.0 }],
            "color": [{ "time": 0.0, "value": "#ff0000", "easing": "None" }]
        })))],
    );
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    let (baked, _report) = bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(raster.calls, 0);
    let baked = sprites(baked);
    let sprite = sprite_of(&baked[0]);
    assert_eq!(sprite.texture_path, "sb/dot.png");
    assert_eq!(
        sprite.commands()[&CommandType::Color][0].start_value,
        CommandValue::Color(crate::math::Color4::from_rgb(1.0, 0.0, 0.0))
    );
}

#[test]
fn gain_with_a_changed_gamma_still_renders_the_image() {
    let directory = temp_dir("gain-gamma-image");
    let project = make_project(
        "Main",
        vec![tinted_image(gain(serde_json::json!({
            "ADBE Gamma/Pedestal/Gain2-0002": 0.25,
            "color": [{ "time": 0.0, "value": "#ff0000", "easing": "None" }]
        })))],
    );
    let options = AeStoryboardOptions {
        texture_directory: Some(directory.to_string_lossy().to_string()),
        ..Default::default()
    };
    let mut raster = MockRasterizer::default();
    bake_ae_layers_with(&project, &options, Some(&mut raster)).unwrap();
    assert_eq!(raster.calls, 1);
}
