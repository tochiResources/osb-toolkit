use super::*;

#[test]
fn drives_curve_fit_stroke_and_boolean() {
    let _client = Client::new();
    let line: Vec<models::Vector2> = (0..=10)
        .map(|index| models::Vector2 {
            x: index as f64 * 10.0,
            y: 0.0,
        })
        .collect();
    let fit = Curve::fit(FitOptions {
        points: line.clone(),
        tolerance: 0.5,
    })
    .unwrap();
    assert_eq!(fit.curves.len(), 1);

    let stroke = Curve::stroke(StrokeOptions {
        points: line,
        width: 4.0,
        closed: Some(false),
    })
    .unwrap();
    assert_eq!(stroke.points.len(), 22);

    let square = |x: f64| {
        vec![
            models::Vector2 { x, y: 0.0 },
            models::Vector2 {
                x: x + 10.0,
                y: 0.0,
            },
            models::Vector2 {
                x: x + 10.0,
                y: 10.0,
            },
            models::Vector2 { x, y: 10.0 },
        ]
    };
    let result = Curve::boolean(BooleanOptions {
        subject: square(0.0),
        clip: square(5.0),
        operation: models::BooleanOperation::Intersection,
    })
    .unwrap();
    assert_eq!(result.contours.len(), 1);
    assert_eq!(result.contours[0].len(), 4);
}

#[test]
fn exposes_generated_stateless_clients_and_generic_operations() {
    let client = Client::new();
    let _ = (&client.engine, &client.io, &client.color, &client.timeline);
    assert!(!Engine::version().unwrap().is_empty());
    assert_eq!(IO::environment().unwrap(), "native");

    let base = models::Color4 {
        a: 1.0,
        b: 0.5,
        g: 0.5,
        r: 0.5,
    };
    let lightened = Color::lighten(ColorLightenOptions {
        amount: 0.25,
        color: base,
    })
    .unwrap();
    assert!(lightened.r > 0.7);

    let curve = models::CurveSpec {
        kind: models::CurveKind::Linear,
        points: vec![
            models::Vector2 { x: 0.0, y: 0.0 },
            models::Vector2 { x: 100.0, y: 0.0 },
        ],
        weights: None,
        degree: None,
    };
    let flattened = Curve::flatten(CurveOptions { curve }).unwrap();
    assert!(!flattened.points.is_empty());

    let timeline = Timeline::new().unwrap();
    assert!(timeline.clips.unwrap_or_default().is_empty());
    let camera = Camera2d::new(models::Camera2d::default());
    assert!(camera.value().name.is_none());
}

#[test]
fn bakes_typed_node_timelines() {
    let _client = Client::new();
    let timeline = models::TransformTimeline2d {
        position: Some(Box::new(models::Timeline {
            clips: Some(vec![models::TimelineClip {
                start: Some(0.0),
                keys: Some(vec![
                    models::TimelineKey {
                        time: 0.0,
                        value: Some(vec![0.0, 0.0]),
                        easing: None,
                    },
                    models::TimelineKey {
                        time: 100.0,
                        value: Some(vec![50.0, 0.0]),
                        easing: None,
                    },
                ]),
            }]),
            children: None,
        })),
        ..Default::default()
    };
    let scene = models::Scene2d {
        root: Some(Box::new(models::Node2d {
            timeline: Some(Some(Box::new(timeline))),
            children: Some(vec![models::Node2d {
                sprite: Some(Some(Box::new(models::Sprite2d {
                    texture_path: "sb/dot.png".to_string(),
                    ..Default::default()
                }))),
                ..Default::default()
            }]),
            ..Default::default()
        })),
        start_time: Some(Some(0.0)),
        end_time: Some(Some(100.0)),
        ..Default::default()
    };
    let mut generator = Generator::new((640.0, 480.0));
    let storyboard = generator
        .generate_scene(SceneGenerateOptions::new(models::Scene {
            scene2d: Some(Some(Box::new(scene))),
            scene3d: None,
        }))
        .unwrap();
    let commands: usize = storyboard
        .layers
        .iter()
        .flat_map(|layer| layer.sprites.iter())
        .map(|sprite| sprite.commands.len())
        .sum();
    assert!(commands > 0);
}
