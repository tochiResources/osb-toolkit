use super::*;
use image::GenericImageView;
use osb_api::{GradientFill, GradientKind, GradientStop, StrokeTaper};

fn test_dir() -> osb_core::io::TempDir {
    osb_core::io::temp_dir_guard("osbtk-image-gen-tests").unwrap()
}

fn color(r: u8, g: u8, b: u8, a: u8) -> RgbaColor {
    RgbaColor { r, g, b, a }
}

fn shape(kind: ShapeKind) -> Shape {
    Shape {
        kind,
        center: Vector2 { x: 32.0, y: 32.0 },
        size: Vector2 { x: 40.0, y: 40.0 },
        corner_radius: None,
        points: None,
        curve_kind: None,
        text: None,
        clip: None,
        boolean_operation: None,
        fill: None,
        fill_gradient: None,
        fill_multi_gradient: None,
        fill_rule: None,
        fill_pattern: None,
        stroke: None,
        stroke_width: None,
        dash: None,
        dash_offset: None,
        stroke_taper: None,
        cap: None,
        join: None,
    }
}

#[test]
fn renders_a_filled_circle() {
    let dir = test_dir();
    let output = dir.join("circle.png");
    let mut circle = shape(ShapeKind::Circle);
    circle.fill = Some(color(255, 0, 0, 255));
    let request = RenderShapesRequest {
        width: 64,
        height: 64,
        background: Some(color(0, 0, 0, 255)),
        shapes: vec![circle],
        output: output.to_str().unwrap().to_string(),
        supersample: None,
    };
    let info = render(&request).unwrap();
    assert_eq!(info.width, 64);
    let image = image::open(&output).unwrap();
    let center = image.get_pixel(32, 32);
    assert!(center[0] > 200 && center[1] < 60 && center[2] < 60);
    let corner = image.get_pixel(1, 1);
    assert!(corner[0] < 60);
}

#[test]
fn renders_gradients_patterns_and_dashed_strokes() {
    let dir = test_dir();
    let output = dir.join("effects.png");
    let mut rect = shape(ShapeKind::Rect);
    rect.fill_gradient = Some(osb_api::LinearGradient {
        from: color(255, 0, 0, 255),
        to: color(0, 0, 255, 255),
        angle: 0.0,
    });
    let mut stripe = shape(ShapeKind::Circle);
    stripe.center = Vector2 { x: 10.0, y: 10.0 };
    stripe.size = Vector2 { x: 12.0, y: 12.0 };
    stripe.fill_pattern = Some(PatternFill {
        kind: ShapePatternKind::Checker,
        color: color(0, 0, 0, 255),
        size: 4.0,
        opacity: 1.0,
    });
    let mut line = shape(ShapeKind::Line);
    line.center = Vector2 { x: 0.0, y: 0.0 };
    line.size = Vector2 { x: 0.0, y: 0.0 };
    line.points = Some(vec![
        Vector2 { x: 5.0, y: 50.0 },
        Vector2 { x: 55.0, y: 50.0 },
    ]);
    line.stroke = Some(color(0, 255, 0, 255));
    line.stroke_width = Some(2.0);
    line.dash = Some([4.0, 4.0]);
    line.cap = Some(LineCap::Round);
    let request = RenderShapesRequest {
        width: 64,
        height: 64,
        background: Some(color(0, 0, 0, 0)),
        shapes: vec![rect, stripe, line],
        output: output.to_str().unwrap().to_string(),
        supersample: Some(2),
    };
    render(&request).unwrap();
    let image = image::open(&output).unwrap();
    assert!(image.get_pixel(12, 32)[0] > 150);
    assert!(image.get_pixel(51, 32)[2] > 150);
}

#[test]
fn renders_paths_text_and_boolean_shapes() {
    let dir = test_dir();
    let output = dir.join("path-text-boolean.png");
    let mut path = shape(ShapeKind::Path);
    path.points = Some(vec![
        Vector2 { x: 4.0, y: 40.0 },
        Vector2 { x: 24.0, y: 8.0 },
        Vector2 { x: 44.0, y: 40.0 },
    ]);
    path.curve_kind = Some(osb_core::curve::CurveKind::CatmullRom);
    path.stroke = Some(color(255, 255, 0, 255));
    path.stroke_width = Some(3.0);
    let mut text = shape(ShapeKind::Text);
    text.text = Some("A".to_string());
    text.center = Vector2 { x: 24.0, y: 48.0 };
    text.size = Vector2 { x: 8.0, y: 16.0 };
    text.fill = Some(color(255, 255, 255, 255));
    let mut boolean_shape = shape(ShapeKind::Polygon);
    boolean_shape.points = Some(vec![
        Vector2 { x: 40.0, y: 40.0 },
        Vector2 { x: 60.0, y: 40.0 },
        Vector2 { x: 60.0, y: 60.0 },
        Vector2 { x: 40.0, y: 60.0 },
    ]);
    boolean_shape.clip = Some(vec![
        Vector2 { x: 50.0, y: 50.0 },
        Vector2 { x: 70.0, y: 50.0 },
        Vector2 { x: 70.0, y: 70.0 },
        Vector2 { x: 50.0, y: 70.0 },
    ]);
    boolean_shape.boolean_operation = Some(osb_core::curve::BooleanOperation::Intersection);
    boolean_shape.fill = Some(color(255, 0, 255, 255));
    let request = RenderShapesRequest {
        width: 72,
        height: 72,
        background: Some(color(0, 0, 0, 255)),
        shapes: vec![path, text, boolean_shape],
        output: output.to_str().unwrap().to_string(),
        supersample: None,
    };
    render(&request).unwrap();
    let image = image::open(&output).unwrap();
    let intersection = image.get_pixel(55, 55);
    assert!(intersection[0] > 200 && intersection[2] > 200);
    assert!(image
        .pixels()
        .any(|(_, _, pixel)| pixel[0] > 200 && pixel[1] > 200 && pixel[2] < 60));
}

#[test]
fn packs_frames_into_an_atlas() {
    let dir = test_dir();
    let first = dir.join("frame-a.png");
    let second = dir.join("frame-b.png");
    RgbaImage::from_pixel(8, 8, Rgba([255, 0, 0, 255]))
        .save(&first)
        .unwrap();
    RgbaImage::from_pixel(4, 4, Rgba([0, 255, 0, 255]))
        .save(&second)
        .unwrap();
    let output = dir.join("atlas.png");
    let result = pack_atlas(&AtlasRequest {
        paths: vec![
            first.to_str().unwrap().to_string(),
            second.to_str().unwrap().to_string(),
        ],
        output: output.to_str().unwrap().to_string(),
        max_width: 64,
        padding: Some(1),
    })
    .unwrap();
    assert_eq!(result.frames.len(), 2);
    assert!(result.width >= 10);
    let atlas = image::open(&output).unwrap();
    let red = result
        .frames
        .iter()
        .find(|frame| frame.path == first.to_str().unwrap())
        .unwrap();
    assert_eq!(atlas.get_pixel(red.x, red.y)[0], 255);
}

#[test]
fn renders_multi_stop_gradients_fill_rules_tapers_and_dash_offsets() {
    let dir = test_dir();
    let output = dir.join("phase4-shapes.png");
    let mut linear = shape(ShapeKind::Rect);
    linear.center = Vector2 { x: 32.0, y: 20.0 };
    linear.size = Vector2 { x: 40.0, y: 20.0 };
    linear.fill_multi_gradient = Some(GradientFill {
        kind: GradientKind::Linear,
        from: Vector2 { x: -20.0, y: 0.0 },
        to: Vector2 { x: 20.0, y: 0.0 },
        stops: vec![
            GradientStop {
                offset: 0.0,
                color: color(255, 0, 0, 255),
            },
            GradientStop {
                offset: 0.5,
                color: color(0, 255, 0, 255),
            },
            GradientStop {
                offset: 1.0,
                color: color(0, 0, 255, 255),
            },
        ],
    });
    let mut radial = shape(ShapeKind::Rect);
    radial.center = Vector2 { x: 32.0, y: 48.0 };
    radial.size = Vector2 { x: 28.0, y: 24.0 };
    radial.fill_multi_gradient = Some(GradientFill {
        kind: GradientKind::Radial,
        from: Vector2 { x: 0.0, y: 0.0 },
        to: Vector2 { x: 12.0, y: 0.0 },
        stops: vec![
            GradientStop {
                offset: 0.0,
                color: color(255, 255, 255, 255),
            },
            GradientStop {
                offset: 1.0,
                color: color(0, 0, 0, 255),
            },
        ],
    });
    let mut tapered = shape(ShapeKind::Line);
    tapered.center = Vector2 { x: 0.0, y: 0.0 };
    tapered.size = Vector2 { x: 0.0, y: 0.0 };
    tapered.points = Some(vec![
        Vector2 { x: 4.0, y: 68.0 },
        Vector2 { x: 60.0, y: 68.0 },
    ]);
    tapered.stroke = Some(color(255, 255, 0, 255));
    tapered.stroke_width = Some(10.0);
    tapered.stroke_taper = Some(StrokeTaper {
        start: 1.0,
        end: 0.1,
        wave: 0.2,
        wave_frequency: 2.0,
    });
    let mut dashed = shape(ShapeKind::Line);
    dashed.center = Vector2 { x: 0.0, y: 0.0 };
    dashed.size = Vector2 { x: 0.0, y: 0.0 };
    dashed.points = Some(vec![
        Vector2 { x: 4.0, y: 76.0 },
        Vector2 { x: 60.0, y: 76.0 },
    ]);
    dashed.stroke = Some(color(0, 255, 255, 255));
    dashed.stroke_width = Some(4.0);
    dashed.dash = Some([8.0, 8.0]);
    dashed.dash_offset = Some(8.0);
    let request = RenderShapesRequest {
        width: 64,
        height: 80,
        background: Some(color(0, 0, 0, 0)),
        shapes: vec![linear, radial, tapered, dashed],
        output: output.to_str().unwrap().to_string(),
        supersample: None,
    };
    render(&request).unwrap();
    let image = image::open(&output).unwrap();
    let left = image.get_pixel(14, 20);
    let middle = image.get_pixel(32, 20);
    let right = image.get_pixel(50, 20);
    assert!(left[0] > 200 && left[1] < 100);
    assert!(middle[1] > 200);
    assert!(right[2] > 200 && right[0] < 100);
    let center = image.get_pixel(32, 48);
    let corner = image.get_pixel(19, 37);
    assert!(center[0] > 200, "center={center:?}");
    assert!(corner[0] < 60);
    // Tapered stroke: many more opaque pixels near the wide start than the thin end.
    let column =
        |x: u32| -> u32 { (62..75).filter(|y| image.get_pixel(x, *y)[3] > 32).count() as u32 };
    assert!(column(8) > column(56) + 2);
    // Dash offset starts the line in a gap.
    assert_eq!(image.get_pixel(6, 76)[3], 0);
    assert!(image.get_pixel(16, 76)[3] > 100);

    // Fill rules distinguish even-odd from non-zero on same-direction overlaps.
    let square = |offset: f64| {
        vec![
            Vector2 {
                x: 0.0 + offset,
                y: 0.0,
            },
            Vector2 {
                x: 10.0 + offset,
                y: 0.0,
            },
            Vector2 {
                x: 10.0 + offset,
                y: 10.0,
            },
            Vector2 {
                x: 0.0 + offset,
                y: 10.0,
            },
        ]
    };
    let contours = vec![square(0.0), square(5.0)];
    assert!(point_in_contours(&contours, 7.0, 5.0, FillRule::NonZero));
    assert!(!point_in_contours(&contours, 7.0, 5.0, FillRule::EvenOdd));
}
