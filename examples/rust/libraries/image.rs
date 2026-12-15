// Image and ImageGen libraries: shape rendering, processing, info and atlases.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example image

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, v2};
use osb_sdk::io;
use osb_sdk::models::{ImageOptions, RgbaColor, Shape, ShapeKind};
use osb_sdk::osb_client::{
    AtlasOptions, Client, ImageProcessOptions, PathOptions, RenderShapesOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("libraries-image")?;
    let shape_output = root.join("shape.png");
    let processed_path = root.join("processed.png");
    let atlas_path = root.join("atlas.png");
    let shape_output_text = shape_output.to_string_lossy().to_string();
    let processed_text = processed_path.to_string_lossy().to_string();
    let atlas_text = atlas_path.to_string_lossy().to_string();
    let client = Client::new();

    let results = attempt("Image/ImageGen", || -> Result<serde_json::Value, String> {
        let mut shape = Shape::new(v2(16.0, 16.0), ShapeKind::Rect, v2(16.0, 16.0));
        shape.fill = Some(Some(Box::new(RgbaColor {
            r: 255,
            g: 80,
            b: 40,
            a: 255,
        })));
        let rendered = client
            .image_gen
            .render_shapes(RenderShapesOptions {
                width: 32,
                height: 32,
                output: shape_output_text.clone(),
                shapes: vec![shape],
                background: Some(RgbaColor {
                    r: 0,
                    g: 0,
                    b: 0,
                    a: 0,
                }),
                supersample: Some(2),
            })
            .map_err(|error| error.to_string())?;
        let processed = client
            .image
            .process(ImageProcessOptions {
                path: shape_output_text.clone(),
                output: processed_text.clone(),
                options: ImageOptions {
                    grayscale: Some(Some(true)),
                    ..Default::default()
                },
            })
            .map_err(|error| error.to_string())?;
        let info = client
            .image
            .info(PathOptions {
                path: processed_text.clone(),
            })
            .map_err(|error| error.to_string())?;
        let atlas = client
            .image_gen
            .pack_atlas(AtlasOptions {
                max_width: 64,
                output: atlas_text.clone(),
                paths: vec![shape_output_text.clone(), processed_text.clone()],
                padding: Some(1),
            })
            .map_err(|error| error.to_string())?;
        Ok(json!({
            "rendered": rendered.width,
            "processed": processed.format,
            "info": info.width,
            "atlas": {
                "frames": atlas.frames.len(),
                "width": atlas.width,
                "height": atlas.height,
            },
        }))
    });

    let summary = match &results {
        Ok(value) => value.clone(),
        Err(error) => json!({ "unavailable": error }),
    };
    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
