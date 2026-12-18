//! Image generation.
//!
//! Renders primitive shapes - rectangle, rounded rectangle, ellipse, circle,
//! line, polygon, smooth path and bitmap text - with solid, gradient or pattern
//! fills, dashed strokes with caps, polygon booleans and supersampled
//! anti-aliasing. Also packs sprite frames into an atlas. Colours blend src-over
//! with 8-bit alpha.

pub mod text;

use image::imageops::FilterType;
use image::{DynamicImage, Rgba, RgbaImage};
use osb_api::{
    AtlasFrame, AtlasRequest, AtlasResult, ImageInfo, LineCap, PatternFill, RenderShapesRequest,
    RgbaColor, Shape, ShapeKind, ShapePatternKind, Vector2,
};
use osb_core::curve::{boolean, Curve, Vec2};

fn load_image(path: &str) -> Result<DynamicImage, String> {
    let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
    image::load_from_memory(&bytes).map_err(|error| error.to_string())
}

fn save_image(image: &DynamicImage, output: &str) -> Result<(), String> {
    let format = image::ImageFormat::from_path(output).map_err(|error| error.to_string())?;
    let mut bytes = Vec::new();
    image
        .write_to(&mut std::io::Cursor::new(&mut bytes), format)
        .map_err(|error| error.to_string())?;
    osb_core::io::write(output, bytes)
        .map(|_| ())
        .map_err(|error| error.to_string())
}

/// Renders the requested shapes and writes the image to `output`.
pub fn render(request: &RenderShapesRequest) -> Result<ImageInfo, String> {
    let supersample = request.supersample.unwrap_or(1).clamp(1, 8);
    let scale = supersample as f64;
    let width = request.width.max(1) * supersample;
    let height = request.height.max(1) * supersample;
    let mut canvas = RgbaImage::new(width, height);
    if let Some(background) = request.background {
        for pixel in canvas.pixels_mut() {
            *pixel = to_rgba(background);
        }
    }
    for shape in &request.shapes {
        draw_shape(&mut canvas, shape, scale);
    }
    if supersample > 1 {
        canvas = image::imageops::resize(
            &canvas,
            request.width.max(1),
            request.height.max(1),
            FilterType::Lanczos3,
        );
    }
    if let Some(parent) = std::path::Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    save_image(&DynamicImage::ImageRgba8(canvas), &request.output)?;
    Ok(ImageInfo {
        width: request.width.max(1),
        height: request.height.max(1),
        format: extension(&request.output),
        color: "Rgba8".to_string(),
        alpha: true,
        frames: 1,
    })
}

fn draw_shape(canvas: &mut RgbaImage, shape: &Shape, scale: f64) {
    if shape.kind == ShapeKind::Text {
        draw_text(canvas, shape, scale);
        return;
    }
    let contours = shape_contours(shape, scale);
    if contours.is_empty() {
        return;
    }
    if shape.fill.is_some() || shape.fill_gradient.is_some() || shape.fill_pattern.is_some() {
        let (min_x, min_y, max_x, max_y) = contour_bounds(&contours, canvas);
        for y in min_y..=max_y {
            for x in min_x..=max_x {
                let px = x as f64 + 0.5;
                let py = y as f64 + 0.5;
                if point_in_contours(&contours, px, py) {
                    if let Some(color) = fill_color(shape, px, py) {
                        blend(canvas, x, y, color);
                    }
                }
            }
        }
    }
    if let Some(stroke) = shape.stroke {
        let stroke_width = shape.stroke_width.unwrap_or(1.0).max(1.0) * scale;
        let dash = shape.dash.map(|[dash, gap]| (dash * scale, gap * scale));
        let cap = shape.cap.unwrap_or(LineCap::Butt);
        let join = shape.join.unwrap_or(osb_api::LineJoin::Miter);
        for contour in &contours {
            stroke_contour(canvas, contour, stroke_width, stroke, dash, cap, join);
        }
    }
}

/// The rendered contours of a shape, after applying any polygon boolean.
fn shape_contours(shape: &Shape, scale: f64) -> Vec<Vec<Vector2>> {
    let mut contours = match geometry(shape) {
        Some((points, true)) => vec![points],
        Some((points, false)) => vec![points],
        None => Vec::new(),
    };
    if let (Some(clip), Some(operation)) = (&shape.clip, shape.boolean_operation) {
        if let Some(subject) = contours.first().cloned() {
            let subject: Vec<Vec2> = subject
                .iter()
                .map(|point| Vec2::new(point.x * scale, point.y * scale))
                .collect();
            let clip: Vec<Vec2> = clip
                .iter()
                .map(|point| Vec2::new(point.x * scale, point.y * scale))
                .collect();
            let result = boolean(&subject, &clip, operation);
            if !result.is_empty() {
                return result
                    .into_iter()
                    .map(|contour| {
                        contour
                            .into_iter()
                            .map(|point| Vector2 {
                                x: point.x,
                                y: point.y,
                            })
                            .collect()
                    })
                    .collect();
            }
        }
    }
    contours = contours
        .into_iter()
        .map(|contour| {
            contour
                .into_iter()
                .map(|point| Vector2 {
                    x: point.x * scale,
                    y: point.y * scale,
                })
                .collect()
        })
        .collect();
    contours
}

/// The geometry of a shape: a point list and whether it is closed.
fn geometry(shape: &Shape) -> Option<(Vec<Vector2>, bool)> {
    let (cx, cy) = (shape.center.x, shape.center.y);
    let half_w = (shape.size.x / 2.0).abs();
    let half_h = (shape.size.y / 2.0).abs();
    match shape.kind {
        ShapeKind::Rect => Some((
            vec![
                Vector2 {
                    x: cx - half_w,
                    y: cy - half_h,
                },
                Vector2 {
                    x: cx + half_w,
                    y: cy - half_h,
                },
                Vector2 {
                    x: cx + half_w,
                    y: cy + half_h,
                },
                Vector2 {
                    x: cx - half_w,
                    y: cy + half_h,
                },
            ],
            true,
        )),
        ShapeKind::RoundedRect => {
            let radius = shape
                .corner_radius
                .unwrap_or(0.0)
                .clamp(0.0, half_w.min(half_h));
            let corners = [
                (cx - half_w + radius, cy - half_h + radius, 180.0),
                (cx + half_w - radius, cy - half_h + radius, 270.0),
                (cx + half_w - radius, cy + half_h - radius, 0.0),
                (cx - half_w + radius, cy + half_h - radius, 90.0),
            ];
            let mut points = Vec::new();
            for (arc_x, arc_y, start) in corners {
                for step in 0..=8 {
                    let angle = (start + 90.0 * step as f64 / 8.0).to_radians();
                    points.push(Vector2 {
                        x: arc_x + radius * angle.cos(),
                        y: arc_y + radius * angle.sin(),
                    });
                }
            }
            Some((points, true))
        }
        ShapeKind::Ellipse | ShapeKind::Circle => {
            let (radius_x, radius_y) = if shape.kind == ShapeKind::Circle {
                (half_w, half_w)
            } else {
                (half_w, half_h)
            };
            const STEPS: usize = 64;
            let points = (0..STEPS)
                .map(|index| {
                    let angle = std::f64::consts::TAU * index as f64 / STEPS as f64;
                    Vector2 {
                        x: cx + radius_x * angle.cos(),
                        y: cy + radius_y * angle.sin(),
                    }
                })
                .collect();
            Some((points, true))
        }
        ShapeKind::Polygon => shape.points.clone().map(|points| (points, true)),
        ShapeKind::Path => shape.points.as_ref().map(|points| {
            let kind = shape
                .curve_kind
                .unwrap_or(osb_core::curve::CurveKind::CatmullRom);
            let points: Vec<Vec2> = points
                .iter()
                .map(|point| Vec2::new(point.x, point.y))
                .collect();
            let curve = match kind {
                osb_core::curve::CurveKind::Linear => Curve::Polyline(points),
                osb_core::curve::CurveKind::CatmullRom => Curve::CatmullRom(points),
                osb_core::curve::CurveKind::Quadratic => Curve::Bezier(points),
                osb_core::curve::CurveKind::Cubic | osb_core::curve::CurveKind::Bezier => {
                    Curve::Bezier(points)
                }
                osb_core::curve::CurveKind::BSpline => Curve::BSpline { points, degree: 3 },
                osb_core::curve::CurveKind::Nurbs => Curve::Nurbs {
                    points,
                    weights: Vec::new(),
                    degree: 3,
                },
            };
            let flattened = curve.flatten();
            (
                flattened
                    .into_iter()
                    .map(|point| Vector2 {
                        x: point.x,
                        y: point.y,
                    })
                    .collect(),
                false,
            )
        }),
        ShapeKind::Line => shape
            .points
            .as_ref()
            .and_then(|points| (points.len() >= 2).then(|| (vec![points[0], points[1]], false))),
        ShapeKind::Text => None,
    }
}

fn contour_bounds(contours: &[Vec<Vector2>], canvas: &RgbaImage) -> (u32, u32, u32, u32) {
    let (mut min_x, mut min_y, mut max_x, mut max_y) = (
        f64::INFINITY,
        f64::INFINITY,
        f64::NEG_INFINITY,
        f64::NEG_INFINITY,
    );
    for contour in contours {
        for point in contour {
            min_x = min_x.min(point.x);
            min_y = min_y.min(point.y);
            max_x = max_x.max(point.x);
            max_y = max_y.max(point.y);
        }
    }
    if !min_x.is_finite() {
        return (0, 0, 0, 0);
    }
    let clamp_x = |value: f64| value.floor().clamp(0.0, (canvas.width() - 1) as f64) as u32;
    let clamp_y = |value: f64| value.floor().clamp(0.0, (canvas.height() - 1) as f64) as u32;
    (
        clamp_x(min_x),
        clamp_y(min_y),
        clamp_x(max_x),
        clamp_y(max_y),
    )
}

fn point_in_contours(contours: &[Vec<Vector2>], x: f64, y: f64) -> bool {
    !contours
        .iter()
        .filter(|contour| point_in_polygon(contour, x, y))
        .count()
        .is_multiple_of(2)
}

fn point_in_polygon(points: &[Vector2], x: f64, y: f64) -> bool {
    let mut inside = false;
    let count = points.len();
    if count < 3 {
        return false;
    }
    let mut j = count - 1;
    for i in 0..count {
        let (xi, yi) = (points[i].x, points[i].y);
        let (xj, yj) = (points[j].x, points[j].y);
        if (yi > y) != (yj > y) && x < (xj - xi) * (y - yi) / (yj - yi) + xi {
            inside = !inside;
        }
        j = i;
    }
    inside
}

fn fill_color(shape: &Shape, x: f64, y: f64) -> Option<RgbaColor> {
    if let Some(gradient) = shape.fill_gradient {
        let direction = gradient.angle.to_radians();
        let (dx, dy) = (direction.cos(), direction.sin());
        let half = ((shape.size.x * dx).abs() + (shape.size.y * dy).abs()).max(1.0) / 2.0;
        let relative = (x - shape.center.x) * dx + (y - shape.center.y) * dy;
        let t = (relative / half * 0.5 + 0.5).clamp(0.0, 1.0);
        return Some(lerp_color(gradient.from, gradient.to, t));
    }
    if let Some(pattern) = shape.fill_pattern {
        let base = shape.fill.unwrap_or(RgbaColor {
            r: 0,
            g: 0,
            b: 0,
            a: 0,
        });
        return Some(pattern_color(pattern, x, y, base));
    }
    shape.fill
}

fn pattern_color(pattern: PatternFill, x: f64, y: f64, base: RgbaColor) -> RgbaColor {
    let size = pattern.size.max(1.0);
    let in_pattern = match pattern.kind {
        ShapePatternKind::Checker => {
            ((x / size).floor() as i64 + (y / size).floor() as i64) % 2 == 0
        }
        ShapePatternKind::Grid => (x % size) < 1.0 || (y % size) < 1.0,
        ShapePatternKind::Dots => {
            let dx = x % size - size / 2.0;
            let dy = y % size - size / 2.0;
            dx * dx + dy * dy <= (size / 4.0).max(1.0).powi(2)
        }
        ShapePatternKind::Stripes => (((x + y) / size).floor() as i64) % 2 == 0,
    };
    if !in_pattern {
        return base;
    }
    lerp_color(base, pattern.color, pattern.opacity.clamp(0.0, 1.0))
}

fn lerp_color(from: RgbaColor, to: RgbaColor, t: f64) -> RgbaColor {
    let channel = |a: u8, b: u8| (a as f64 + (b as f64 - a as f64) * t).round() as u8;
    RgbaColor {
        r: channel(from.r, to.r),
        g: channel(from.g, to.g),
        b: channel(from.b, to.b),
        a: channel(from.a, to.a),
    }
}

fn stroke_contour(
    canvas: &mut RgbaImage,
    points: &[Vector2],
    width: f64,
    color: RgbaColor,
    dash: Option<(f64, f64)>,
    cap: LineCap,
    join: osb_api::LineJoin,
) {
    if points.len() < 2 {
        return;
    }
    if joins_round(join) {
        for point in &points[1..points.len() - 1] {
            draw_disc(canvas, *point, width / 2.0, color);
        }
    } else if join == osb_api::LineJoin::Miter {
        for window in points.windows(3) {
            draw_miter(canvas, window[0], window[1], window[2], width / 2.0, color);
        }
    }
    for pair in points.windows(2) {
        for (start, end) in dash_segments(pair[0], pair[1], dash) {
            draw_capped_line(canvas, start, end, width, color, cap);
        }
    }
}

fn joins_round(join: osb_api::LineJoin) -> bool {
    join == osb_api::LineJoin::Round
}

fn draw_miter(
    canvas: &mut RgbaImage,
    previous: Vector2,
    vertex: Vector2,
    next: Vector2,
    half: f64,
    color: RgbaColor,
) {
    let incoming = normalized(Vector2 {
        x: vertex.x - previous.x,
        y: vertex.y - previous.y,
    });
    let outgoing = normalized(Vector2 {
        x: next.x - vertex.x,
        y: next.y - vertex.y,
    });
    let first = Vector2 {
        x: -incoming.y,
        y: incoming.x,
    };
    let second = Vector2 {
        x: -outgoing.y,
        y: outgoing.x,
    };
    let denominator = 1.0 + first.x * second.x + first.y * second.y;
    if denominator.abs() < 1.0 / 10.0 {
        return;
    }
    let tip = Vector2 {
        x: vertex.x + (first.x + second.x) * (half / denominator),
        y: vertex.y + (first.y + second.y) * (half / denominator),
    };
    let left = Vector2 {
        x: vertex.x + first.x * half,
        y: vertex.y + first.y * half,
    };
    let right = Vector2 {
        x: vertex.x + second.x * half,
        y: vertex.y + second.y * half,
    };
    draw_triangle(canvas, left, tip, right, color);
}

fn draw_triangle(canvas: &mut RgbaImage, a: Vector2, b: Vector2, c: Vector2, color: RgbaColor) {
    let points = [a, b, c];
    let (x0, y0, x1, y1) = clamp_region(
        canvas,
        a.x.min(b.x).min(c.x),
        a.y.min(b.y).min(c.y),
        a.x.max(b.x).max(c.x),
        a.y.max(b.y).max(c.y),
    );
    for y in y0..=y1 {
        for x in x0..=x1 {
            if point_in_polygon(&points, x as f64 + 0.5, y as f64 + 0.5) {
                blend(canvas, x, y, color);
            }
        }
    }
}

fn normalized(value: Vector2) -> Vector2 {
    let length = (value.x * value.x + value.y * value.y).sqrt();
    if length == 0.0 {
        Vector2 { x: 0.0, y: 0.0 }
    } else {
        Vector2 {
            x: value.x / length,
            y: value.y / length,
        }
    }
}

fn dash_segments(a: Vector2, b: Vector2, dash: Option<(f64, f64)>) -> Vec<(Vector2, Vector2)> {
    let Some((dash_length, gap_length)) = dash.filter(|(dash, gap)| *dash > 0.0 && *gap >= 0.0)
    else {
        return vec![(a, b)];
    };
    let length = distance(a, b);
    if length == 0.0 {
        return Vec::new();
    }
    let direction = Vector2 {
        x: (b.x - a.x) / length,
        y: (b.y - a.y) / length,
    };
    let mut out = Vec::new();
    let mut travelled = 0.0;
    while travelled < length {
        let start = travelled;
        let end = (travelled + dash_length).min(length);
        out.push((
            Vector2 {
                x: a.x + direction.x * start,
                y: a.y + direction.y * start,
            },
            Vector2 {
                x: a.x + direction.x * end,
                y: a.y + direction.y * end,
            },
        ));
        travelled += dash_length + gap_length;
    }
    out
}

fn draw_capped_line(
    canvas: &mut RgbaImage,
    a: Vector2,
    b: Vector2,
    width: f64,
    color: RgbaColor,
    cap: LineCap,
) {
    let half = width / 2.0;
    let mut start = a;
    let mut end = b;
    let length = distance(a, b);
    if length > 0.0 && cap != LineCap::Butt {
        let dx = (b.x - a.x) / length * half;
        let dy = (b.y - a.y) / length * half;
        if cap == LineCap::Square {
            start = Vector2 {
                x: a.x - dx,
                y: a.y - dy,
            };
            end = Vector2 {
                x: b.x + dx,
                y: b.y + dy,
            };
        }
    }
    draw_thick_line(canvas, start, end, width, color);
    if cap == LineCap::Round {
        draw_disc(canvas, a, half, color);
        draw_disc(canvas, b, half, color);
    }
}

fn draw_text(canvas: &mut RgbaImage, shape: &Shape, scale: f64) {
    let Some(text) = &shape.text else {
        return;
    };
    let Some(color) = fill_color(shape, shape.center.x, shape.center.y) else {
        return;
    };
    let pixel = shape.size.y.max(1.0) / 8.0 * scale;
    let glyph_width = pixel * 8.0;
    let mut cursor_x = shape.center.x * scale;
    let cursor_y = shape.center.y * scale;
    for character in text.chars() {
        if character == '\n' {
            continue;
        }
        let glyph = font8x8::UnicodeFonts::get(&font8x8::BASIC_FONTS, character)
            .or_else(|| font8x8::UnicodeFonts::get(&font8x8::LATIN_FONTS, character));
        if let Some(glyph) = glyph {
            for (row, bits) in glyph.iter().enumerate() {
                for column in 0..8 {
                    if bits & (1 << column) != 0 {
                        let x0 = cursor_x + column as f64 * pixel;
                        let y0 = cursor_y + row as f64 * pixel;
                        let x_start = x0.floor().max(0.0) as u32;
                        let y_start = y0.floor().max(0.0) as u32;
                        let x_end = (x0 + pixel).ceil().max(0.0) as u32;
                        let y_end = (y0 + pixel).ceil().max(0.0) as u32;
                        for y in y_start..y_end {
                            for x in x_start..x_end {
                                blend(canvas, x, y, color);
                            }
                        }
                    }
                }
            }
        }
        cursor_x += glyph_width;
    }
}

fn draw_disc(canvas: &mut RgbaImage, center: Vector2, radius: f64, color: RgbaColor) {
    let (x0, y0, x1, y1) = clamp_region(
        canvas,
        center.x - radius - 1.0,
        center.y - radius - 1.0,
        center.x + radius + 1.0,
        center.y + radius + 1.0,
    );
    for y in y0..=y1 {
        for x in x0..=x1 {
            let dx = x as f64 + 0.5 - center.x;
            let dy = y as f64 + 0.5 - center.y;
            if dx * dx + dy * dy <= radius * radius {
                blend(canvas, x, y, color);
            }
        }
    }
}

fn draw_thick_line(canvas: &mut RgbaImage, a: Vector2, b: Vector2, width: f64, color: RgbaColor) {
    let half = width / 2.0;
    let (x0, y0, x1, y1) = clamp_region(
        canvas,
        a.x.min(b.x) - half - 1.0,
        a.y.min(b.y) - half - 1.0,
        a.x.max(b.x) + half + 1.0,
        a.y.max(b.y) + half + 1.0,
    );
    for y in y0..=y1 {
        for x in x0..=x1 {
            if distance_to_segment(x as f64 + 0.5, y as f64 + 0.5, a, b) <= half {
                blend(canvas, x, y, color);
            }
        }
    }
}

fn clamp_region(
    canvas: &RgbaImage,
    min_x: f64,
    min_y: f64,
    max_x: f64,
    max_y: f64,
) -> (u32, u32, u32, u32) {
    let clamp_x = |value: f64| value.floor().clamp(0.0, (canvas.width() - 1) as f64) as u32;
    let clamp_y = |value: f64| value.floor().clamp(0.0, (canvas.height() - 1) as f64) as u32;
    (
        clamp_x(min_x),
        clamp_y(min_y),
        clamp_x(max_x),
        clamp_y(max_y),
    )
}

fn distance(a: Vector2, b: Vector2) -> f64 {
    ((b.x - a.x).powi(2) + (b.y - a.y).powi(2)).sqrt()
}

fn distance_to_segment(px: f64, py: f64, a: Vector2, b: Vector2) -> f64 {
    let (dx, dy) = (b.x - a.x, b.y - a.y);
    let length_squared = dx * dx + dy * dy;
    if length_squared == 0.0 {
        return ((px - a.x).powi(2) + (py - a.y).powi(2)).sqrt();
    }
    let t = (((px - a.x) * dx + (py - a.y) * dy) / length_squared).clamp(0.0, 1.0);
    let (cx, cy) = (a.x + t * dx, a.y + t * dy);
    ((px - cx).powi(2) + (py - cy).powi(2)).sqrt()
}

fn blend(canvas: &mut RgbaImage, x: u32, y: u32, color: RgbaColor) {
    if color.a == 0 || x >= canvas.width() || y >= canvas.height() {
        return;
    }
    let destination = canvas.get_pixel_mut(x, y);
    if color.a == 255 {
        *destination = Rgba([color.r, color.g, color.b, 255]);
        return;
    }
    let source_alpha = color.a as f64 / 255.0;
    let destination_alpha = destination[3] as f64 / 255.0;
    let out_alpha = source_alpha + destination_alpha * (1.0 - source_alpha);
    if out_alpha == 0.0 {
        *destination = Rgba([0, 0, 0, 0]);
        return;
    }
    let channel = |source: u8, destination: u8| {
        (((source as f64 * source_alpha)
            + (destination as f64 * destination_alpha * (1.0 - source_alpha)))
            / out_alpha)
            .round() as u8
    };
    *destination = Rgba([
        channel(color.r, destination[0]),
        channel(color.g, destination[1]),
        channel(color.b, destination[2]),
        (out_alpha * 255.0).round() as u8,
    ]);
}

fn to_rgba(color: RgbaColor) -> Rgba<u8> {
    Rgba([color.r, color.g, color.b, color.a])
}

fn extension(path: &str) -> String {
    std::path::Path::new(path)
        .extension()
        .and_then(|extension| extension.to_str())
        .map(|extension| extension.to_ascii_uppercase())
        .unwrap_or_default()
}

/// Packs the requested frame images into a shelf atlas and writes it to `output`.
pub fn pack_atlas(request: &AtlasRequest) -> Result<AtlasResult, String> {
    let padding = request.padding.unwrap_or(0);
    let max_width = request.max_width.max(1);
    let mut frames: Vec<(usize, String, RgbaImage)> = Vec::new();
    for (index, path) in request.paths.iter().enumerate() {
        let image = load_image(path)?;
        frames.push((index, path.clone(), image.to_rgba8()));
    }
    frames.sort_by(|a, b| b.2.height().cmp(&a.2.height()).then(a.0.cmp(&b.0)));
    let width = max_width.min(
        frames
            .iter()
            .map(|(_, _, image)| image.width() + padding * 2)
            .max()
            .unwrap_or(1)
            .max(1),
    );
    let mut placements: Vec<Option<AtlasFrame>> = vec![None; request.paths.len()];
    let (mut cursor_x, mut cursor_y, mut shelf_height) = (padding, padding, 0);
    for (index, path, image) in &frames {
        let frame_width = image.width() + padding * 2;
        let frame_height = image.height() + padding * 2;
        if cursor_x + frame_width > width && cursor_x > padding {
            cursor_x = padding;
            cursor_y += shelf_height;
            shelf_height = 0;
        }
        placements[*index] = Some(AtlasFrame {
            path: path.clone(),
            x: cursor_x + padding,
            y: cursor_y + padding,
            width: image.width(),
            height: image.height(),
        });
        cursor_x += frame_width;
        shelf_height = shelf_height.max(frame_height);
    }
    let height = (cursor_y + shelf_height).max(1);
    let mut atlas = RgbaImage::new(width, height);
    for (index, _, image) in &frames {
        if let Some(frame) = &placements[*index] {
            for y in 0..image.height() {
                for x in 0..image.width() {
                    let pixel = *image.get_pixel(x, y);
                    atlas.put_pixel(frame.x + x, frame.y + y, pixel);
                }
            }
        }
    }
    if let Some(parent) = std::path::Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    save_image(&DynamicImage::ImageRgba8(atlas), &request.output)?;
    Ok(AtlasResult {
        width,
        height,
        frames: placements.into_iter().flatten().collect(),
    })
}

#[cfg(test)]
mod tests {
    use super::*;
    use image::GenericImageView;

    fn output_path(name: &str) -> std::path::PathBuf {
        let directory = osb_core::io::temp_dir().join("osbtk-image-gen-tests");
        osb_core::io::create_dir_all(&directory).unwrap();
        directory.join(name)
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
            fill_pattern: None,
            stroke: None,
            stroke_width: None,
            dash: None,
            cap: None,
            join: None,
        }
    }

    #[test]
    fn renders_a_filled_circle() {
        let output = output_path("circle.png");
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
        let output = output_path("effects.png");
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
        let output = output_path("path-text-boolean.png");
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
        let first = output_path("frame-a.png");
        let second = output_path("frame-b.png");
        RgbaImage::from_pixel(8, 8, Rgba([255, 0, 0, 255]))
            .save(&first)
            .unwrap();
        RgbaImage::from_pixel(4, 4, Rgba([0, 255, 0, 255]))
            .save(&second)
            .unwrap();
        let output = output_path("atlas.png");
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
}
