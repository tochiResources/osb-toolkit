#[allow(unused_imports)]
use super::*;

pub(super) fn fill_color(shape: &Shape, x: f64, y: f64) -> Option<RgbaColor> {
    if let Some(gradient) = &shape.fill_multi_gradient {
        let (dx, dy) = (x - shape.center.x, y - shape.center.y);
        let t = match gradient.kind {
            osb_api::GradientKind::Linear => {
                let ax = gradient.from.x;
                let ay = gradient.from.y;
                let bx = gradient.to.x - ax;
                let by = gradient.to.y - ay;
                let length_squared = bx * bx + by * by;
                if length_squared <= 1e-12 {
                    0.0
                } else {
                    ((dx - ax) * bx + (dy - ay) * by) / length_squared
                }
            }
            osb_api::GradientKind::Radial => {
                let radius = ((gradient.to.x - gradient.from.x).powi(2)
                    + (gradient.to.y - gradient.from.y).powi(2))
                .sqrt();
                if radius <= 1e-12 {
                    0.0
                } else {
                    ((dx - gradient.from.x).powi(2) + (dy - gradient.from.y).powi(2)).sqrt()
                        / radius
                }
            }
        };
        let mut stops = gradient.stops.clone();
        stops.sort_by(|a, b| a.offset.total_cmp(&b.offset));
        if stops.is_empty() {
            return shape.fill;
        }
        let t = t.clamp(0.0, 1.0);
        if t <= stops[0].offset {
            return Some(stops[0].color);
        }
        for pair in stops.windows(2) {
            if t <= pair[1].offset {
                let span = (pair[1].offset - pair[0].offset).max(1e-12);
                let local = ((t - pair[0].offset) / span).clamp(0.0, 1.0);
                return Some(lerp_color(pair[0].color, pair[1].color, local));
            }
        }
        return Some(stops[stops.len() - 1].color);
    }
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

pub(super) fn pattern_color(pattern: PatternFill, x: f64, y: f64, base: RgbaColor) -> RgbaColor {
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

pub(super) fn lerp_color(from: RgbaColor, to: RgbaColor, t: f64) -> RgbaColor {
    let channel = |a: u8, b: u8| (a as f64 + (b as f64 - a as f64) * t).round() as u8;
    RgbaColor {
        r: channel(from.r, to.r),
        g: channel(from.g, to.g),
        b: channel(from.b, to.b),
        a: channel(from.a, to.a),
    }
}

#[allow(clippy::too_many_arguments)]
pub(super) fn stroke_contour(
    canvas: &mut RgbaImage,
    points: &[Vector2],
    width: f64,
    color: RgbaColor,
    dash: Option<(f64, f64, f64)>,
    cap: LineCap,
    join: osb_api::LineJoin,
    taper: Option<osb_api::StrokeTaper>,
) {
    if points.len() < 2 {
        return;
    }
    if let Some(taper) = taper {
        let total: f64 = points
            .windows(2)
            .map(|pair| distance(pair[0], pair[1]))
            .sum::<f64>()
            .max(1e-9);
        let mut travelled = 0.0;
        let profile = |t: f64| {
            crate::vector::stroke_width_profile(
                width,
                t,
                Some((taper.start, taper.end)),
                taper.wave,
                taper.wave_frequency,
            )
        };
        for pair in points.windows(2) {
            let segment_length = distance(pair[0], pair[1]);
            if segment_length <= 0.0 {
                continue;
            }
            let pieces = dash_segments(
                pair[0],
                pair[1],
                dash.map(|(d, g, _)| (d, g)),
                dash.map_or(0.0, |(_, _, offset)| offset + travelled),
            );
            for (start, end) in pieces {
                let piece_length = distance(start, end);
                let steps = (piece_length / 0.75).ceil().max(1.0) as usize;
                for step in 0..steps {
                    let a = lerp_point(start, end, step as f64 / steps as f64);
                    let b = lerp_point(start, end, (step + 1) as f64 / steps as f64);
                    let mid = travelled + (step as f64 + 0.5) / steps as f64 * piece_length;
                    let piece_width = profile(mid / total);
                    if piece_width > 0.01 {
                        draw_thick_line(canvas, a, b, piece_width, color);
                        if step + 1 < steps || cap == LineCap::Round {
                            draw_disc(canvas, b, piece_width / 2.0, color);
                        }
                    }
                }
            }
            travelled += segment_length;
        }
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
    let mut travelled = 0.0;
    for pair in points.windows(2) {
        for (start, end) in dash_segments(
            pair[0],
            pair[1],
            dash.map(|(d, g, _)| (d, g)),
            dash.map_or(0.0, |(_, _, offset)| offset + travelled),
        ) {
            draw_capped_line(canvas, start, end, width, color, cap);
        }
        travelled += distance(pair[0], pair[1]);
    }
}

pub(super) fn joins_round(join: osb_api::LineJoin) -> bool {
    join == osb_api::LineJoin::Round
}

pub(super) fn draw_miter(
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

pub(super) fn draw_triangle(
    canvas: &mut RgbaImage,
    a: Vector2,
    b: Vector2,
    c: Vector2,
    color: RgbaColor,
) {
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

pub(super) fn normalized(value: Vector2) -> Vector2 {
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

pub(super) fn dash_segments(
    a: Vector2,
    b: Vector2,
    dash: Option<(f64, f64)>,
    offset: f64,
) -> Vec<(Vector2, Vector2)> {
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
    let period = dash_length + gap_length;
    let mut local = offset.rem_euclid(period);
    let mut out = Vec::new();
    let mut travelled = 0.0;
    while travelled < length {
        let in_dash = local < dash_length;
        let remaining = if in_dash {
            dash_length - local
        } else {
            period - local
        };
        let step = remaining.max(1e-9).min(length - travelled);
        if in_dash && step > 0.0 {
            let start = travelled;
            let end = (travelled + step).min(length);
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
        }
        travelled += step;
        local = 0.0;
    }
    out
}

pub(super) fn lerp_point(a: Vector2, b: Vector2, t: f64) -> Vector2 {
    Vector2 {
        x: a.x + (b.x - a.x) * t,
        y: a.y + (b.y - a.y) * t,
    }
}

pub(super) fn draw_capped_line(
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

pub(super) fn draw_text(canvas: &mut RgbaImage, shape: &Shape, scale: f64) {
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

pub(super) fn draw_disc(canvas: &mut RgbaImage, center: Vector2, radius: f64, color: RgbaColor) {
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

pub(super) fn draw_thick_line(
    canvas: &mut RgbaImage,
    a: Vector2,
    b: Vector2,
    width: f64,
    color: RgbaColor,
) {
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

pub(super) fn clamp_region(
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

pub(super) fn distance(a: Vector2, b: Vector2) -> f64 {
    ((b.x - a.x).powi(2) + (b.y - a.y).powi(2)).sqrt()
}

pub(super) fn distance_to_segment(px: f64, py: f64, a: Vector2, b: Vector2) -> f64 {
    let (dx, dy) = (b.x - a.x, b.y - a.y);
    let length_squared = dx * dx + dy * dy;
    if length_squared == 0.0 {
        return ((px - a.x).powi(2) + (py - a.y).powi(2)).sqrt();
    }
    let t = (((px - a.x) * dx + (py - a.y) * dy) / length_squared).clamp(0.0, 1.0);
    let (cx, cy) = (a.x + t * dx, a.y + t * dy);
    ((px - cx).powi(2) + (py - cy).powi(2)).sqrt()
}

pub(super) fn blend(canvas: &mut RgbaImage, x: u32, y: u32, color: RgbaColor) {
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

pub(super) fn to_rgba(color: RgbaColor) -> Rgba<u8> {
    Rgba([color.r, color.g, color.b, color.a])
}
