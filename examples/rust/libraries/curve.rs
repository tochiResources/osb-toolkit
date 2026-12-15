// Curve library: bounding boxes, sampling, tangents, distances, fit/stroke and
// booleans.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example curve

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::v2;
use osb_sdk::models::{BooleanOperation, CurveKind, CurveSpec};
use osb_sdk::osb_client::{
    BooleanOptions, Client, CurveDistanceOptions, CurveOffsetOptions, CurveOptions,
    CurvePointOptions, CurveSampleOptions, EllipseOptions, FitOptions, LineIntersectOptions,
    StrokeOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();
    let line = CurveSpec::new(
        CurveKind::Bezier,
        vec![v2(0.0, 0.0), v2(25.0, 50.0), v2(75.0, 50.0), v2(100.0, 0.0)],
    );

    let bounds = osb_sdk::osb_client::Curve::bounding_box(CurveOptions {
        curve: line.clone(),
    })?;
    let length = osb_sdk::osb_client::Curve::length(CurveOptions {
        curve: line.clone(),
    })?;
    let point = osb_sdk::osb_client::Curve::point(CurvePointOptions {
        curve: line.clone(),
        t: 0.5,
        by_arc_length: None,
    })?;
    let tangent = osb_sdk::osb_client::Curve::tangent(CurvePointOptions {
        curve: line.clone(),
        t: 0.5,
        by_arc_length: None,
    })?;
    let normal = osb_sdk::osb_client::Curve::normal(CurvePointOptions {
        curve: line.clone(),
        t: 0.5,
        by_arc_length: None,
    })?;
    let curvature = osb_sdk::osb_client::Curve::curvature(CurvePointOptions {
        curve: line.clone(),
        t: 0.5,
        by_arc_length: None,
    })?;
    let sample = osb_sdk::osb_client::Curve::sample(CurveSampleOptions {
        curve: line.clone(),
        count: 9,
        by_arc_length: None,
    })?;
    let distance = osb_sdk::osb_client::Curve::distance_to(CurveDistanceOptions {
        curve: line.clone(),
        point: v2(50.0, 20.0),
    })?;
    let offset = osb_sdk::osb_client::Curve::offset(CurveOffsetOptions {
        curve: line.clone(),
        distance: 4.0,
    })?;
    let arc = osb_sdk::osb_client::Curve::arc(osb_sdk::osb_client::ArcOptions {
        center: v2(0.0, 0.0),
        radius: 20.0,
        start_angle: 0.0,
        sweep_angle: 180.0,
        count: Some(9),
    })?;
    let ellipse = osb_sdk::osb_client::Curve::ellipse(EllipseOptions {
        center: v2(0.0, 0.0),
        radius_x: 20.0,
        radius_y: 10.0,
        count: Some(12),
    })?;
    let intersection = osb_sdk::osb_client::Curve::line_intersect(LineIntersectOptions {
        a1: v2(0.0, 0.0),
        a2: v2(10.0, 10.0),
        b1: v2(0.0, 10.0),
        b2: v2(10.0, 0.0),
    })?;
    let fit = osb_sdk::osb_client::Curve::fit(FitOptions {
        points: sample.points.clone(),
        tolerance: 0.5,
    })?;
    let stroke = osb_sdk::osb_client::Curve::stroke(StrokeOptions {
        points: vec![v2(0.0, 0.0), v2(10.0, 0.0), v2(10.0, 10.0)],
        width: 2.0,
        closed: Some(false),
    })?;
    let square = |x: f64| {
        vec![
            v2(x, 0.0),
            v2(x + 10.0, 0.0),
            v2(x + 10.0, 10.0),
            v2(x, 10.0),
        ]
    };
    let boolean = osb_sdk::osb_client::Curve::boolean(BooleanOptions {
        subject: square(0.0),
        clip: square(5.0),
        operation: BooleanOperation::Intersection,
    })?;

    let summary = json!({
        "bounds": bounds,
        "length": length,
        "point": point,
        "tangent": tangent,
        "normal": normal,
        "curvature": curvature,
        "sample": sample.points.len(),
        "distance": distance,
        "offset": offset.points.len(),
        "arc": arc.points.len(),
        "ellipse": ellipse.points.len(),
        "intersection": intersection,
        "fit": fit.curves.len(),
        "stroke": stroke.points.len(),
        "boolean": boolean.contours.len(),
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
