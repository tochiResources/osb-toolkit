use super::*;

#[test]
fn probes_and_extracts_media() {
    use std::process::Command;
    let ffmpeg = Command::new("ffmpeg").arg("-version").output();
    if !ffmpeg
        .map(|output| output.status.success())
        .unwrap_or(false)
    {
        return;
    }
    let directory = osb_core::io::temp_dir_guard("osbtk-sdk-media").unwrap();
    let clip = directory.join("clip.mp4");
    let status = Command::new("ffmpeg")
        .args([
            "-y",
            "-v",
            "error",
            "-f",
            "lavfi",
            "-i",
            "testsrc=duration=1:size=32x32:rate=10",
            "-pix_fmt",
            "yuv420p",
            clip.to_str().unwrap(),
        ])
        .status()
        .unwrap();
    assert!(status.success());

    let info = osb_sdk::media::info(clip.to_str().unwrap()).unwrap();
    assert_eq!(info.width, 32);
    assert!(info.duration > 0.5);

    let frames = osb_sdk::media::extract_frames(osb_sdk::models::ExtractFramesRequest {
        input: clip.to_str().unwrap().to_string(),
        output_dir: directory.join("frames").to_str().unwrap().to_string(),
        fps: Some(Some(5.0)),
        start: None,
        end: None,
        pixel_format: None,
        count: Some(Some(2)),
        width: None,
        height: None,
        ffmpeg_path: None,
    })
    .unwrap();
    assert_eq!(frames.count, 2);
}

#[test]
fn renders_shapes() {
    use osb_sdk::models::{RenderShapesRequest, RgbaColor, Shape, ShapeKind, Vector2};

    let directory = osb_core::io::temp_dir_guard("osbtk-sdk-render").unwrap();
    let output = directory.join("render.png");
    let request = RenderShapesRequest {
        width: 32,
        height: 32,
        background: None,
        shapes: vec![Shape {
            kind: ShapeKind::Rect,
            center: Box::new(Vector2 { x: 16.0, y: 16.0 }),
            size: Box::new(Vector2 { x: 20.0, y: 20.0 }),
            corner_radius: None,
            points: None,
            curve_kind: None,
            text: None,
            clip: None,
            boolean_operation: None,
            fill: Some(Some(Box::new(RgbaColor {
                r: 10,
                g: 20,
                b: 30,
                a: 255,
            }))),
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
        }],
        output: output.to_str().unwrap().to_string(),
        supersample: None,
    };
    let info = osb_sdk::image_gen::render_shapes(request).unwrap();
    assert_eq!(info.width, 32);
    assert_eq!(info.height, 32);
    assert!(output.exists());
}

#[test]
fn diagnoses_storyboards_and_mapsets() {
    let report = osb_sdk::diagnostics::diagnose_osu(
        "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n",
    )
    .unwrap();
    assert!(report.error_count >= 1);

    let report = osb_sdk::diagnostics::diagnose_osb(
        "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n",
    )
    .unwrap();
    assert!(report.diagnostics.is_empty(), "{:?}", report.diagnostics);
}

#[test]
fn optimizes_storyboards() {
    use osb_sdk::models::OptimizeOptions;

    let result = osb_sdk::optimize::optimize_osb(
        "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n",
        OptimizeOptions {
            deduplicate: Some(Some(true)),
            ..Default::default()
        },
    )
    .unwrap();
    assert_eq!(result.stats.deduplicated, 1);
    assert!(result.osb.contains("Sprite,Foreground"));
}

#[test]
fn drives_the_curve_library() {
    use osb_sdk::models::{CurveKind, CurveSpec};

    let curve = CurveSpec::new(
        CurveKind::Linear,
        vec![Vector2::new(0.0, 0.0), Vector2::new(100.0, 0.0)],
    );
    assert!((osb_sdk::curve::length(curve.clone()).unwrap() - 100.0).abs() < 1e-6);
    assert!((osb_sdk::curve::point(curve.clone(), 0.5, false).unwrap().x - 50.0).abs() < 1e-6);
    assert_eq!(
        osb_sdk::curve::sample(curve.clone(), 3, false)
            .unwrap()
            .points
            .len(),
        3
    );
    let normal = osb_sdk::curve::normal(curve.clone(), 0.5).unwrap();
    assert!(normal.x.abs() < 1e-6);
    assert!(osb_sdk::curve::curvature(curve.clone(), 0.5).unwrap().abs() < 1e-6);
    assert!(
        (osb_sdk::curve::distance_to(curve.clone(), Vector2::new(50.0, 10.0)).unwrap() - 10.0)
            .abs()
            < 1e-6
    );
    assert_eq!(
        osb_sdk::curve::offset(curve.clone(), 5.0)
            .unwrap()
            .points
            .len(),
        2
    );
    assert!((osb_sdk::curve::bounding_box(curve).unwrap().max.x - 100.0).abs() < 1e-6);

    let simplified = osb_sdk::curve::simplify(
        vec![
            Vector2::new(0.0, 0.0),
            Vector2::new(1.0, 0.05),
            Vector2::new(2.0, 0.0),
            Vector2::new(3.0, 0.0),
        ],
        0.1,
    )
    .unwrap();
    assert_eq!(simplified.points.len(), 2);

    let arc = osb_sdk::curve::arc(Vector2::new(0.0, 0.0), 10.0, 0.0, 180.0, 3).unwrap();
    assert_eq!(arc.points.len(), 3);
    assert!((arc.points[0].x - 10.0).abs() < 1e-6);

    let ellipse = osb_sdk::curve::ellipse(Vector2::new(0.0, 0.0), 4.0, 2.0, 4).unwrap();
    assert_eq!(ellipse.points.len(), 4);

    let hit = osb_sdk::curve::line_intersect(
        Vector2::new(0.0, 0.0),
        Vector2::new(10.0, 10.0),
        Vector2::new(0.0, 10.0),
        Vector2::new(10.0, 0.0),
    )
    .unwrap();
    assert!((hit.point.unwrap().unwrap().x - 5.0).abs() < 1e-6);
}

#[test]
fn bakes_a_typed_scene_and_evaluates_custom_easing() {
    use osb_sdk::models::{BakeOptions, Node3d, Scene3d};

    let scene = Scene3d {
        nodes: vec![Node3d {
            sprite: Some("sb/dot.png".to_string()),
            ..Default::default()
        }],
        options: Some(Box::new(BakeOptions {
            end_time: Some(Some(0.0)),
            ..Default::default()
        })),
        ..Default::default()
    };

    let baked = Client::generate_scene3d(scene).unwrap();
    let sprites: Vec<_> = baked
        .layers
        .iter()
        .flat_map(|layer| layer.sprites.iter())
        .collect();
    assert_eq!(sprites.len(), 1);
    assert_eq!(sprites[0].texture_path, "sb/dot.png");
    assert!(!sprites[0].commands.is_empty());

    assert!(
        Client::apply_cubic_bezier(0.42, 0.0, 0.58, 1.0, 0.0)
            .unwrap()
            .abs()
            < 1e-6
    );
    assert!((Client::apply_cubic_bezier(0.42, 0.0, 0.58, 1.0, 1.0).unwrap() - 1.0).abs() < 1e-6);
}

#[test]
fn runs_the_motion_graphics_helpers() {
    use osb_sdk::storyboarding3d::helpers::{self, Channel, ChannelKey};

    let channel = Channel::new(vec![
        ChannelKey {
            time: 0.0,
            value: vec![1.0, 2.0],
            easing: None,
        },
        ChannelKey {
            time: 100.0,
            value: vec![3.0, 4.0],
            easing: None,
        },
    ]);
    let scaled = helpers::scale_keyframes(channel, 2.0).unwrap();
    assert_eq!(scaled.keys[1].value, vec![6.0, 8.0]);

    let mirrored = helpers::mirror(
        Channel::new(vec![ChannelKey {
            time: 0.0,
            value: vec![10.0],
            easing: None,
        }]),
        None,
        100.0,
    )
    .unwrap();
    assert_eq!(mirrored.keys[0].value[0], 190.0);

    let orbit = helpers::orbit([0.0, 0.0, 0.0], 10.0, 10.0, 0.0, std::f64::consts::TAU, 5).unwrap();
    assert_eq!(orbit.keys.len(), 5);

    let points = helpers::scatter(1, 3, [-1.0, -1.0, 0.0], [1.0, 1.0, 0.0], 0.0).unwrap();
    assert_eq!(points.len(), 3);

    assert_eq!(helpers::stagger(3, 100.0).unwrap(), 300.0);
}
