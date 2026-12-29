//! Native parametric 3D primitives rendered with deterministic CPU 3D
//! perspective/orthographic projection: cube, sphere, plane, torus, cone and cylinder.

use std::f64::consts::TAU;

use image::{Rgba, RgbaImage};
use osb_api::after_effects::AePrimitive3d;

#[derive(Clone)]
struct Mesh {
    vertices: Vec<[f64; 3]>,
    faces: Vec<Vec<usize>>,
}

fn rotate(mesh: &Mesh, rx: f64, ry: f64, rz: f64) -> Mesh {
    let (sx, cx) = (rx.to_radians().sin(), rx.to_radians().cos());
    let (sy, cy) = (ry.to_radians().sin(), ry.to_radians().cos());
    let (sz, cz) = (rz.to_radians().sin(), rz.to_radians().cos());
    let vertices = mesh
        .vertices
        .iter()
        .map(|vertex| {
            let [x, y, z] = *vertex;
            let (x1, y1, z1) = (x, y * cx - z * sx, y * sx + z * cx);
            let (x2, y2, z2) = (x1 * cy + z1 * sy, y1, -x1 * sy + z1 * cy);
            [x2 * cz - y2 * sz, x2 * sz + y2 * cz, z2]
        })
        .collect();
    Mesh {
        vertices,
        faces: mesh.faces.clone(),
    }
}

fn build(kind: &str, sx: f64, sy: f64, sz: f64, segments: usize, rings: usize) -> Option<Mesh> {
    let segments = segments.clamp(3, 128);
    let rings = rings.clamp(2, 64);
    match kind {
        "cube" | "box" => {
            let (x, y, z) = (sx / 2.0, sy / 2.0, sz / 2.0);
            let vertices = vec![
                [-x, -y, -z],
                [x, -y, -z],
                [x, y, -z],
                [-x, y, -z],
                [-x, -y, z],
                [x, -y, z],
                [x, y, z],
                [-x, y, z],
            ];
            let faces = vec![
                vec![0, 1, 2, 3],
                vec![4, 5, 6, 7],
                vec![0, 1, 5, 4],
                vec![2, 3, 7, 6],
                vec![0, 3, 7, 4],
                vec![1, 2, 6, 5],
            ];
            Some(Mesh { vertices, faces })
        }
        "plane" => {
            let (x, y) = (sx / 2.0, sy / 2.0);
            Some(Mesh {
                vertices: vec![[-x, -y, 0.0], [x, -y, 0.0], [x, y, 0.0], [-x, y, 0.0]],
                faces: vec![vec![0, 1, 2, 3]],
            })
        }
        "sphere" | "ellipsoid" => {
            let (rx, ry, rz) = (sx / 2.0, sy / 2.0, sz / 2.0);
            let mut vertices = Vec::new();
            for ring in 0..=rings {
                let phi = std::f64::consts::PI * ring as f64 / rings as f64;
                for segment in 0..segments {
                    let theta = TAU * segment as f64 / segments as f64;
                    vertices.push([
                        rx * phi.sin() * theta.cos(),
                        ry * phi.cos(),
                        rz * phi.sin() * theta.sin(),
                    ]);
                }
            }
            let mut faces = Vec::new();
            for ring in 0..rings {
                for segment in 0..segments {
                    let next = (segment + 1) % segments;
                    let a = ring * segments + segment;
                    let b = ring * segments + next;
                    let c = (ring + 1) * segments + next;
                    let d = (ring + 1) * segments + segment;
                    faces.push(vec![a, b, c, d]);
                }
            }
            Some(Mesh { vertices, faces })
        }
        "torus" => {
            let (major, minor) = (sx / 2.0 * 0.7, sz.max(sy) / 4.0);
            let mut vertices = Vec::new();
            for ring in 0..rings {
                let u = TAU * ring as f64 / rings as f64;
                for segment in 0..segments {
                    let v = TAU * segment as f64 / segments as f64;
                    let radius = major + minor * v.cos();
                    vertices.push([radius * u.cos(), minor * v.sin(), radius * u.sin()]);
                }
            }
            let mut faces = Vec::new();
            for ring in 0..rings {
                for segment in 0..segments {
                    let nr = (ring + 1) % rings;
                    let ns = (segment + 1) % segments;
                    faces.push(vec![
                        ring * segments + segment,
                        ring * segments + ns,
                        nr * segments + ns,
                        nr * segments + segment,
                    ]);
                }
            }
            Some(Mesh { vertices, faces })
        }
        "cone" => {
            let (radius, height) = (sx / 2.0, sy);
            let mut vertices = vec![[0.0, -height / 2.0, 0.0]];
            for segment in 0..segments {
                let angle = TAU * segment as f64 / segments as f64;
                vertices.push([radius * angle.cos(), height / 2.0, radius * angle.sin()]);
            }
            let mut faces = Vec::new();
            for segment in 0..segments {
                let next = (segment + 1) % segments;
                faces.push(vec![0, 1 + segment, 1 + next]);
            }
            let mut base = Vec::new();
            for segment in (0..segments).rev() {
                base.push(1 + segment);
            }
            faces.push(base);
            Some(Mesh { vertices, faces })
        }
        "cylinder" => {
            let (radius, height) = (sx / 2.0, sy);
            let mut vertices = Vec::new();
            for ring in 0..2 {
                let y = if ring == 0 {
                    -height / 2.0
                } else {
                    height / 2.0
                };
                for segment in 0..segments {
                    let angle = TAU * segment as f64 / segments as f64;
                    vertices.push([radius * angle.cos(), y, radius * angle.sin()]);
                }
            }
            let mut faces = Vec::new();
            for segment in 0..segments {
                let next = (segment + 1) % segments;
                faces.push(vec![segment, next, segments + next, segments + segment]);
            }
            faces.push((0..segments).collect());
            faces.push((segments..segments * 2).rev().collect());
            Some(Mesh { vertices, faces })
        }
        _ => None,
    }
}

fn parse_color(text: Option<&str>) -> [f64; 3] {
    let raw = text.unwrap_or("#cccccc").trim().trim_start_matches('#');
    let fallback = [0.8, 0.8, 0.8];
    if raw.len() < 6 || !raw.is_ascii() {
        return fallback;
    }
    let byte = |index: usize| {
        u8::from_str_radix(&raw[index..index + 2], 16)
            .map(|value| f64::from(value) / 255.0)
            .unwrap_or(0.8)
    };
    [byte(0), byte(2), byte(4)]
}

fn edge(a: (f64, f64), b: (f64, f64), c: (f64, f64)) -> f64 {
    (b.0 - a.0) * (c.1 - a.1) - (b.1 - a.1) * (c.0 - a.0)
}

fn fill_triangle(
    image: &mut RgbaImage,
    a: (f64, f64),
    b: (f64, f64),
    c: (f64, f64),
    color: [u8; 4],
    wireframe: bool,
) {
    let width = image.width() as f64;
    let height = image.height() as f64;
    let min_x = a.0.min(b.0).min(c.0).floor().max(0.0) as u32;
    let max_x = a.0.max(b.0).max(c.0).ceil().min(width - 1.0).max(0.0) as u32;
    let min_y = a.1.min(b.1).min(c.1).floor().max(0.0) as u32;
    let max_y = a.1.max(b.1).max(c.1).ceil().min(height - 1.0).max(0.0) as u32;
    let area = edge(a, b, c);
    if wireframe || area.abs() < 1e-9 {
        let steps = 64usize;
        for (start, end) in [(a, b), (b, c), (c, a)] {
            for step in 0..steps {
                let t0 = step as f64 / steps as f64;
                let t1 = (step + 1) as f64 / steps as f64;
                let x0 = start.0 + (end.0 - start.0) * t0;
                let y0 = start.1 + (end.1 - start.1) * t0;
                let x1 = start.0 + (end.0 - start.0) * t1;
                let y1 = start.1 + (end.1 - start.1) * t1;
                let length = ((x1 - x0).powi(2) + (y1 - y0).powi(2)).sqrt();
                let count = length.ceil().max(1.0) as usize;
                for pixel in 0..=count {
                    let t = pixel as f64 / count as f64;
                    let x = (x0 + (x1 - x0) * t).round() as i64;
                    let y = (y0 + (y1 - y0) * t).round() as i64;
                    if x >= 0 && y >= 0 && (x as u32) < image.width() && (y as u32) < image.height()
                    {
                        image.put_pixel(x as u32, y as u32, Rgba(color));
                    }
                }
            }
        }
        return;
    }
    for y in min_y..=max_y {
        for x in min_x..=max_x {
            let p = (x as f64 + 0.5, y as f64 + 0.5);
            let w0 = edge(b, c, p) / area;
            let w1 = edge(c, a, p) / area;
            let w2 = edge(a, b, p) / area;
            if w0 >= -1e-6 && w1 >= -1e-6 && w2 >= -1e-6 {
                image.put_pixel(x, y, Rgba(color));
            }
        }
    }
}

type FaceDraw = (f64, [u8; 4], Vec<(f64, f64)>);

/// Render a parametric primitive into a centered transparent square texture.
/// When `perspective_distance` is set, vertices are projected perspectively
/// from a camera at that storyboard-unit distance in front of the primitive.
pub fn render_primitive(
    primitive: &AePrimitive3d,
    scale: f64,
    render_scale: f64,
    perspective_distance: Option<f64>,
) -> Result<RgbaImage, String> {
    let sx = primitive.size_x.max(1.0) * scale;
    let sy = primitive.size_y.max(1.0) * scale;
    let sz = primitive.size_z.max(1.0) * scale;
    let mesh = build(
        &primitive.kind.to_ascii_lowercase(),
        sx,
        sy,
        sz,
        primitive.segments as usize,
        primitive.rings as usize,
    )
    .ok_or_else(|| format!("unknown 3D primitive `{}`", primitive.kind))?;
    let mesh = rotate(
        &mesh,
        primitive.rotation_x,
        primitive.rotation_y,
        primitive.rotation_z,
    );
    let project_vertex = |vertex: [f64; 3]| -> (f64, f64) {
        match perspective_distance {
            Some(distance) if distance.is_finite() && distance > 0.0 => {
                let distance_px = (distance * render_scale).max(1.0);
                let depth = (distance_px + vertex[2]).max(distance_px * 0.05);
                (
                    vertex[0] * distance_px / depth,
                    vertex[1] * distance_px / depth,
                )
            }
            _ => (vertex[0], vertex[1]),
        }
    };
    let projected_vertices: Vec<(f64, f64)> = mesh
        .vertices
        .iter()
        .map(|vertex| project_vertex(*vertex))
        .collect();
    let extent = projected_vertices
        .iter()
        .map(|vertex| vertex.0.abs().max(vertex.1.abs()))
        .fold(sx.max(sy).max(sz) * 0.5, f64::max)
        + 4.0;
    let side = (extent * 2.0).ceil().clamp(4.0, 4096.0) as u32;
    let center = side as f64 / 2.0;
    let base_color = parse_color(primitive.color.as_deref());
    let light = {
        let length = (0.4_f64 * 0.4 + 0.7 * 0.7 + 0.6 * 0.6).sqrt();
        [0.4 / length, 0.7 / length, 0.6 / length]
    };
    let mut image = RgbaImage::from_pixel(side, side, Rgba([0, 0, 0, 0]));
    let mut faces: Vec<FaceDraw> = Vec::new();
    for face in &mesh.faces {
        if face.len() < 3 {
            continue;
        }
        let normal = {
            let a = mesh.vertices[face[0]];
            let b = mesh.vertices[face[1]];
            let c = mesh.vertices[face[2]];
            let u = [b[0] - a[0], b[1] - a[1], b[2] - a[2]];
            let v = [c[0] - a[0], c[1] - a[1], c[2] - a[2]];
            let n = [
                u[1] * v[2] - u[2] * v[1],
                u[2] * v[0] - u[0] * v[2],
                u[0] * v[1] - u[1] * v[0],
            ];
            let length = (n[0] * n[0] + n[1] * n[1] + n[2] * n[2]).sqrt();
            if length < 1e-12 {
                [0.0, 0.0, 1.0]
            } else {
                [n[0] / length, n[1] / length, n[2] / length]
            }
        };
        let exposure = (normal[0] * light[0] + normal[1] * light[1] + normal[2] * light[2]).abs();
        let shade = 0.35 + 0.65 * exposure;
        let color = [
            (base_color[0] * shade * 255.0).round().clamp(0.0, 255.0) as u8,
            (base_color[1] * shade * 255.0).round().clamp(0.0, 255.0) as u8,
            (base_color[2] * shade * 255.0).round().clamp(0.0, 255.0) as u8,
            255,
        ];
        let depth = face
            .iter()
            .map(|index| mesh.vertices[*index][2])
            .sum::<f64>()
            / face.len() as f64;
        let projected: Vec<(f64, f64)> = face
            .iter()
            .map(|index| {
                let vertex = projected_vertices[*index];
                (center + vertex.0, center - vertex.1)
            })
            .collect();
        faces.push((depth, color, projected));
    }
    // Far faces first (the camera looks along +Z from in front of the mesh).
    faces.sort_by(|a, b| b.0.total_cmp(&a.0));
    for (_, color, points) in faces {
        for index in 1..points.len() - 1 {
            fill_triangle(
                &mut image,
                points[0],
                points[index],
                points[index + 1],
                color,
                primitive.wireframe,
            );
        }
    }
    Ok(image)
}
