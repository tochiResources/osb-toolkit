//! Built-in procedural fallbacks for the core osu! gameplay textures.

use osb_runtime::assets::Texture;

pub(super) fn produce(component: &str) -> Option<Texture> {
    let name = component.to_ascii_lowercase();
    let last = name.rsplit('/').next().unwrap_or(&name);
    let (size, kind) = match last {
        "hitcircle" => (128, Shape::Disc),
        // Prefixed circle/overlay textures are only used when the skin
        // actually provides their base texture (see `add_circle_parts`), so a
        // skin that defines `sliderendcircle.png` without
        // `sliderendcircleoverlay.png` intentionally draws no overlay.
        "hitcircleoverlay" => (128, Shape::Ring(6.0)),
        "approachcircle" => (128, Shape::Ring(8.0)),
        "sliderb" | "sliderball" => (96, Shape::Disc),
        "reversearrow" => (112, Shape::Triangle),
        "sliderscorepoint" => (32, Shape::Disc),
        "followpoint" => (16, Shape::Disc),
        "sliderfollowcircle" => (256, Shape::Ring(24.0)),
        "cursor" => (56, Shape::Disc),
        "cursortrail" => (40, Shape::Disc),
        "spinner-circle" | "spinner-background" | "spinner-top" | "spinner-bottom"
        | "spinner-middle" | "spinner-middle2" => (256, Shape::Ring(28.0)),
        "spinner-glow" => (256, Shape::Ring(48.0)),
        "spinner-approachcircle" => (256, Shape::Ring(20.0)),
        "spinner-metre" => (256, Shape::Disc),
        _ if last.starts_with("default-") || last.starts_with("score-") => (48, Shape::Disc),
        _ => return None,
    };
    Some(render(size, kind))
}

enum Shape {
    Disc,
    Ring(f64),
    Triangle,
}

fn render(size: u32, shape: Shape) -> Texture {
    let mut pixels = vec![0u8; (size * size * 4) as usize];
    let center = (size as f64 - 1.0) / 2.0;
    let radius = size as f64 / 2.0 - 1.0;
    for y in 0..size {
        for x in 0..size {
            let dx = x as f64 - center;
            let dy = y as f64 - center;
            let distance = (dx * dx + dy * dy).sqrt();
            let alpha = match shape {
                Shape::Disc => (radius + 1.0 - distance).clamp(0.0, 1.0),
                Shape::Ring(width) => {
                    let outer = (radius + 1.0 - distance).clamp(0.0, 1.0);
                    let inner = (distance - (radius - width) + 1.0).clamp(0.0, 1.0);
                    outer.min(inner)
                }
                Shape::Triangle => {
                    if dy < -radius * 0.8 || dy > radius * 0.8 {
                        0.0
                    } else {
                        let half = (dy + radius * 0.8) * 0.5;
                        ((half - dx.abs()).min(radius * 0.0 + 1.0)).clamp(0.0, 1.0)
                    }
                }
            };
            if alpha > 0.0 {
                let index = ((y * size + x) * 4) as usize;
                pixels[index] = 255;
                pixels[index + 1] = 255;
                pixels[index + 2] = 255;
                pixels[index + 3] = (alpha * 255.0).round() as u8;
            }
        }
    }
    Texture::new(size, size, pixels)
}
