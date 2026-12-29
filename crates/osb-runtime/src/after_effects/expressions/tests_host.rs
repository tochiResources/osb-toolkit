use super::*;
use crate::after_effects::{
    AeChannel, AeExpression, AeItem, AeItemKind, AeKeyframe, AeLayer, AeMarker, AeProject, AeText,
};
use crate::animations::OsbEasing;

fn channel(property: &str, axis: &str, keys: &[(f64, f64)]) -> AeChannel {
    AeChannel {
        property: property.to_string(),
        axis: axis.to_string(),
        keyframes: keys
            .iter()
            .map(|&(time, value)| AeKeyframe {
                time,
                value,
                easing: OsbEasing::None,
                ..AeKeyframe::default()
            })
            .collect(),
    }
}

fn layer(id: u32, name: &str) -> AeLayer {
    AeLayer {
        id,
        index: id,
        name: name.to_string(),
        visible: true,
        start_time: 0.0,
        end_time: 2000.0,
        ..AeLayer::default()
    }
}

fn expression(property: &str, source: &str) -> AeExpression {
    AeExpression {
        property: property.to_string(),
        source: source.to_string(),
        enabled: true,
        disabled: false,
        ..AeExpression::default()
    }
}

fn host_project() -> AeProject {
    let mut source = layer(1, "Source");
    source.source_id = Some(99);
    source.channels = vec![
        channel("opacity", "", &[(0.0, 0.0), (1000.0, 1.0)]),
        channel("position", "x", &[(0.0, 100.0), (1000.0, 200.0)]),
        channel("position", "y", &[(0.0, 50.0), (1000.0, 150.0)]),
    ];
    source.text = Some(AeText {
        input: "Hello".to_string(),
        ..AeText::default()
    });

    let mut rig = layer(2, "Rig");
    rig.channels = vec![channel("opacity", "", &[(0.0, 0.0)])];
    rig.expressions = vec![expression(
        "opacity",
        "thisComp.layer(\"Source\").transform.opacity.valueAtTime(time, true) * 0.5",
    )];

    let mut cycle = layer(3, "Cycle");
    cycle.channels = vec![channel("opacity", "", &[(0.0, 0.25)])];
    cycle.expressions = vec![expression(
        "opacity",
        "thisComp.layer(\"Cycle\").transform.opacity.valueAtTime(time, false)",
    )];

    let mut bad = layer(4, "Bad");
    bad.channels = vec![channel("opacity", "", &[(0.0, 0.75)])];
    bad.expressions = vec![expression("opacity", "while (true) {}")];

    let mut post = layer(5, "Post");
    post.channels = vec![channel("opacity", "", &[(0.0, 0.0)])];
    post.expressions = vec![expression("opacity", "linear(time, 0, 1, 0, 1)")];

    let mut cross = layer(6, "Cross");
    cross.channels = vec![channel("opacity", "", &[(0.0, 0.0)])];
    cross.expressions = vec![expression(
        "opacity",
        "thisComp.layer(\"Post\").transform.opacity.valueAtTime(0.5, false) + thisComp.layer(\"Post\").transform.opacity.valueAtTime(0.5, true) * 0",
    )];

    let mut vector = layer(7, "Vector");
    vector.channels = vec![
        channel("position", "x", &[(0.0, 10.0)]),
        channel("position", "y", &[(0.0, 20.0)]),
    ];
    vector.expressions = vec![AeExpression {
        property: "position".to_string(),
        source: "[value[0] + 10, value[1] + 20]".to_string(),
        ..AeExpression::default()
    }];

    let mut text = layer(8, "Text");
    text.channels = vec![channel("opacity", "", &[(0.0, 0.0)])];
    text.text = Some(AeText {
        input: "Hello".to_string(),
        ..AeText::default()
    });
    text.expressions = vec![expression(
        "opacity",
        "thisLayer.text.sourceText.toString() == \"Hello\" ? 0.25 : 0",
    )];

    let mut rect = layer(9, "Rect");
    rect.source_id = Some(99);
    rect.channels = vec![channel("opacity", "", &[(0.0, 0.0)])];
    rect.expressions = vec![expression(
        "opacity",
        "thisLayer.sourceRectAtTime(time, false).width / 1000",
    )];

    let mut marker = layer(10, "Marker");
    marker.channels = vec![channel("opacity", "", &[(0.0, 0.0)])];
    marker.expressions = vec![expression(
        "opacity",
        "thisComp.marker.nearestKey(time).comment == \"hit\" ? 1 : 0",
    )];

    let mut looping = layer(11, "Loop");
    looping.end_time = 2000.0;
    looping.channels = vec![channel("opacity", "", &[(0.0, 0.0), (1000.0, 1.0)])];
    // A bare `loopOut("cycle")` folds into an `L` group instead of being sampled
    // (see `import::ae_loops`), so wrap it to exercise the engine's evaluation.
    looping.expressions = vec![expression("opacity", "var v = loopOut(\"cycle\"); v")];

    let mut disabled = layer(12, "Disabled");
    disabled.channels = vec![channel("opacity", "", &[(0.0, 0.25)])];
    disabled.expressions = vec![AeExpression {
        property: "opacity".to_string(),
        source: "1".to_string(),
        enabled: false,
        disabled: true,
        ..AeExpression::default()
    }];

    AeProject {
        items: vec![
            AeItem {
                id: 1,
                name: "Main".to_string(),
                kind: AeItemKind::Composition,
                width: 640,
                height: 480,
                frame_rate: 30.0,
                duration: 2000.0,
                markers: vec![AeMarker {
                    time: 1000.0,
                    comment: "hit".to_string(),
                    ..AeMarker::default()
                }],
                layers: vec![
                    source, rig, cycle, bad, post, cross, vector, text, rect, marker, looping,
                    disabled,
                ],
                ..AeItem::default()
            },
            AeItem {
                id: 99,
                name: "img.png".to_string(),
                kind: AeItemKind::Footage,
                width: 200,
                height: 100,
                ..AeItem::default()
            },
        ],
        ..AeProject::default()
    }
}

fn layer_values(project: &AeProject, name: &str, property: &str, axis: &str) -> Vec<f64> {
    let layer = project.items[0]
        .layers
        .iter()
        .find(|layer| layer.name == name)
        .unwrap();
    layer
        .channels
        .iter()
        .find(|channel| channel.property == property && channel.axis == axis)
        .map(|channel| channel.keyframes.iter().map(|key| key.value).collect())
        .unwrap_or_default()
}

#[test]
fn bakes_project_expressions_with_cross_layer_time_queries_markers_text_rects_and_loops() {
    let mut project = host_project();
    let options = ExpressionOptions {
        sample_step_ms: 500.0,
        max_steps: 100,
        ..ExpressionOptions::default()
    };
    let diagnostics = bake_ae_expressions(&mut project, &options);
    assert!(diagnostics
        .iter()
        .any(|diagnostic| diagnostic.kind == "expression-cycle"));
    assert!(diagnostics
        .iter()
        .any(|diagnostic| diagnostic.kind == "expression-loop-limit"));
    let rig = layer_values(&project, "Rig", "opacity", "");
    assert_eq!(rig.len(), 5);
    assert_eq!(rig[0], 0.0);
    assert!((rig[1] - 0.25).abs() < 1e-9);
    assert!((rig[2] - 0.5).abs() < 1e-9);
    // Cycle fallback keeps the keyed value.
    assert_eq!(layer_values(&project, "Cycle", "opacity", ""), vec![0.25]);
    // Loop error fallback keeps keyed values.
    assert_eq!(layer_values(&project, "Bad", "opacity", ""), vec![0.75]);
    // Post expression is evaluated recursively by valueAtTime(pre=false).
    let cross = layer_values(&project, "Cross", "opacity", "");
    assert!((cross[0] - 0.5).abs() < 1e-9, "{cross:?}");
    // Vector expression samples both position axes deterministically.
    let x = layer_values(&project, "Vector", "position", "x");
    let y = layer_values(&project, "Vector", "position", "y");
    assert_eq!(x.len(), 5);
    assert!(x.iter().all(|value| (*value - 20.0).abs() < 1e-9));
    assert!(y.iter().all(|value| (*value - 40.0).abs() < 1e-9));
    assert!(layer_values(&project, "Text", "opacity", "")
        .iter()
        .all(|value| (*value - 0.25).abs() < 1e-9));
    assert!(layer_values(&project, "Rect", "opacity", "")
        .iter()
        .all(|value| (*value - 0.2).abs() < 1e-9));
    // Markers are one second into the composition; sampled at 1s -> 1.
    let marker = layer_values(&project, "Marker", "opacity", "");
    assert!(marker.iter().any(|value| (*value - 1.0).abs() < 1e-9));
    // loopOut("cycle") wraps after the last key: 1.5s maps to 0.5 of the loop.
    let looping = layer_values(&project, "Loop", "opacity", "");
    assert!((looping[1] - 0.5).abs() < 1e-9, "{looping:?}");
    assert!((looping[2] - 1.0).abs() < 1e-9);
    assert!((looping[3] - 0.5).abs() < 1e-9, "{looping:?}");
    // Disabled expressions keep their keyed values.
    assert_eq!(
        layer_values(&project, "Disabled", "opacity", ""),
        vec![0.25]
    );

    let before = project.clone();
    let second = bake_ae_expressions(&mut project, &options);
    assert!(second.is_empty());
    assert_eq!(project.items, before.items);
}

#[test]
fn sample_limits_and_determinism_across_clones_and_threads() {
    let mut project = host_project();
    let options = ExpressionOptions {
        sample_step_ms: 250.0,
        max_steps: 2,
        ..ExpressionOptions::default()
    };
    let diagnostics = bake_ae_expressions(&mut project, &options);
    assert!(diagnostics
        .iter()
        .any(|diagnostic| diagnostic.kind == "expression-budget"));
    assert_eq!(
        layer_values(&project, "Rig", "opacity", "").len(),
        1,
        "budget error falls back to the keyed channel"
    );

    let options = ExpressionOptions {
        sample_step_ms: 250.0,
        max_steps: 100,
        ..ExpressionOptions::default()
    };
    let mut first = host_project();
    bake_ae_expressions(&mut first, &options);
    let mut second = host_project();
    bake_ae_expressions(&mut second, &options);
    assert_eq!(first, second);
    let expected = first.clone();
    let handles: Vec<_> = (0..2)
        .map(|_| {
            let mut project = host_project();
            let options = options.clone();
            std::thread::spawn(move || {
                bake_ae_expressions(&mut project, &options);
                project
            })
        })
        .collect();
    for handle in handles {
        assert_eq!(handle.join().unwrap(), expected);
    }
}

#[test]
fn static_builder_expressions_are_extracted_and_baked() {
    use osb_ae::{CompositionSpec, DocumentBuilder, LayerSpec};

    let mut composition = CompositionSpec {
        width: 640,
        height: 480,
        duration_ms: 2000.0,
        ..CompositionSpec::default()
    };
    let mut layer = LayerSpec::new(1, "bg");
    layer.transform.opacity = 50.0;
    layer.transform.scale_percent = [50.0, 75.0, 100.0];
    layer.transform.opacity_expression = Some("linear(time, 0, 1, 0, 1)".to_string());
    composition.layers.push(layer);
    let mut builder = DocumentBuilder::new();
    builder.add_composition(1, "Main", composition);
    let bytes = builder.build_bytes().unwrap();
    let parsed = osb_ae::from_bytes(&bytes).unwrap();
    let project = AeProject::from_parsed(&parsed, &Default::default());
    let layer = &project.items[0].layers[0];
    assert_eq!(layer.expressions.len(), 1);
    assert_eq!(layer.expressions[0].property, "opacity");
    assert_eq!(layer.expressions[0].source, "linear(time, 0, 1, 0, 1)");
    assert!(layer.expressions[0].enabled);
    let opacity = layer
        .channels
        .iter()
        .find(|channel| channel.property == "opacity")
        .unwrap();
    assert!((opacity.keyframes[0].value - 0.5).abs() < 1e-9);

    let mut baked = project.clone();
    let diagnostics = bake_ae_expressions(
        &mut baked,
        &ExpressionOptions {
            sample_step_ms: 1000.0,
            max_steps: 10,
            ..ExpressionOptions::default()
        },
    );
    assert!(diagnostics.is_empty(), "{diagnostics:?}");
    let opacity = baked.items[0].layers[0]
        .channels
        .iter()
        .find(|channel| channel.property == "opacity")
        .unwrap();
    assert_eq!(opacity.keyframes.len(), 3);
    assert_eq!(opacity.keyframes[0].value, 0.0);
    assert_eq!(opacity.keyframes[1].value, 1.0);
    assert_eq!(opacity.keyframes[2].value, 1.0);
}

#[test]
fn storyboard_options_control_expression_baking_and_wire_defaults() {
    use crate::import::{bake_ae_layers, AeStoryboardOptions};

    let options: AeStoryboardOptions = serde_json::from_str("{}").unwrap();
    assert!(options.expression_enabled);
    assert_eq!(options.expression_errors, None);
    let enabled = bake_ae_layers(
        &host_project(),
        &AeStoryboardOptions {
            expression_sample_step_ms: Some(500.0),
            ..AeStoryboardOptions::default()
        },
    );
    let disabled = bake_ae_layers(
        &host_project(),
        &AeStoryboardOptions {
            expression_enabled: false,
            expression_sample_step_ms: Some(500.0),
            ..AeStoryboardOptions::default()
        },
    );
    assert_ne!(enabled, disabled);
}

#[test]
fn bakes_effect_parameter_and_path_expressions() {
    use crate::after_effects::{AeEffect, AeMask};
    let mut effect_layer = layer(1, "Effect");
    effect_layer.effects_enabled = true;
    effect_layer.effects.push(AeEffect {
        effect_index: 1,
        match_name: "ADBE Exposure2".to_string(),
        effect_type: "exposure".to_string(),
        params: Some(serde_json::json!({
            "ADBE Exposure2-0001": [
                { "time": 0.0, "value": 0.0 },
                { "time": 1000.0, "value": 2.0 }
            ]
        })),
        enabled: true,
        ..Default::default()
    });
    effect_layer.expressions.push(AeExpression {
        property: "ADBE Exposure2-0001".to_string(),
        match_name: Some("ADBE Exposure2-0001".to_string()),
        effect_index: Some(1),
        source: "value + 1".to_string(),
        enabled: true,
        ..Default::default()
    });

    let mut path_layer = layer(2, "Path");
    path_layer.masks.push(AeMask {
        name: Some("Mask 1".to_string()),
        ..Default::default()
    });
    path_layer.expressions.push(AeExpression {
        property: "ADBE Mask Shape".to_string(),
        match_name: Some("ADBE Mask Shape".to_string()),
        source: "createPath([[0,0],[time * 10,0],[0,10]], [], [], true)".to_string(),
        enabled: true,
        ..Default::default()
    });

    let mut project = AeProject {
        items: vec![AeItem {
            id: 1,
            name: "Main".to_string(),
            kind: AeItemKind::Composition,
            width: 640,
            height: 480,
            frame_rate: 30.0,
            duration: 2000.0,
            layers: vec![effect_layer, path_layer],
            ..AeItem::default()
        }],
        ..AeProject::default()
    };
    let options = ExpressionOptions {
        sample_step_ms: 500.0,
        max_steps: 100,
        ..ExpressionOptions::default()
    };
    let diagnostics = bake_ae_expressions(&mut project, &options);
    assert!(diagnostics.is_empty(), "{diagnostics:?}");
    let sampled = project.items[0].layers[0].effects[0]
        .params
        .as_ref()
        .unwrap()["ADBE Exposure2-0001"]
        .as_array()
        .unwrap();
    let values: Vec<f64> = sampled
        .iter()
        .map(|key| key["value"].as_f64().unwrap())
        .collect();
    assert_eq!(values, vec![1.0, 2.0, 3.0, 3.0, 3.0]);
    assert!(!project.items[0].layers[0].expressions[0].enabled);
    let mask = &project.items[0].layers[1].masks[0];
    assert_eq!(mask.path_keys.len(), 5);
    let second = mask.path_keys[1].value.as_ref().unwrap();
    assert_eq!(second["closed"], true);
    assert_eq!(second["vertices"][1]["position"][0], 5.0);
    assert!(!project.items[0].layers[1].expressions[0].enabled);
}
