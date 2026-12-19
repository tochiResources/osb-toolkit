#[allow(unused_imports)]
use super::*;

pub(super) fn extension(path: &str) -> String {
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
