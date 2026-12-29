// Core concepts: version, easing, origin vectors and screen bounds.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example core

use osb_sdk::models::{Color4, OsbEasing, OsbOrigin, Vector2};

use osb_sdk::osb_client::{
    ApplyEasingOptions, Client, EasingValueOptions, OriginGetOriginVectorOptions,
    OriginInScreenBoundsOptions,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();
    let version = osb_sdk::osb_client::Engine::version()?;

    // Evaluate a named easing, or a custom cubic bezier one, at a progress from 0 to 1.
    let eased = osb_sdk::osb_client::Easing::apply_easing(ApplyEasingOptions {
        easing: OsbEasing::InQuad,
        t: 0.5,
    })?;

    let custom_eased = osb_sdk::osb_client::Easing::easing_value(EasingValueOptions {
        t: 0.5,
        easing: Some(osb_sdk::models::EasingValue::from(
            osb_sdk::models::CubicBezierEasing::new(0.42, 0.0, 0.58, 1.0),
        )),
    })?;

    // Origins: the offset an origin puts on a sprite of a given size, and whether a sprite is on
    // screen.
    let origin_vector =
        osb_sdk::osb_client::Origin::get_origin_vector(OriginGetOriginVectorOptions {
            origin: OsbOrigin::Centre,
            width: 100.0,
            height: 100.0,
        })?;

    let in_bounds = osb_sdk::osb_client::Origin::in_screen_bounds(OriginInScreenBoundsOptions {
        position: Vector2::new(427.0, 240.0),
        size: Vector2::new(100.0, 100.0),
        rotation: 0.0,
        origin: origin_vector.clone(),
    })?;

    let static_cubic = osb_sdk::Client::apply_cubic_bezier(0.42, 0.0, 58.0 / 100.0, 1.0, 0.5)?;
    let vec2_add = Vector2::new(1.0, 2.0) + Vector2::new(3.0, 4.0);
    let vec2_dot = Vector2::new(1.0, 2.0).dot(Vector2::new(3.0, 4.0));
    let color_mix = Color4::from_rgb(1.0, 0.0, 0.0).lerp(Color4::from_rgb(0.0, 0.0, 1.0), 0.5);

    let summary = json!({
        "version": version,
        "eased": eased,
        "customEased": custom_eased,
        "staticCubic": static_cubic,
        "originVector": origin_vector,
        "inBounds": in_bounds,
        "vec2Add": vec2_add,
        "vec2Dot": vec2_dot,
        "colorMix": color_mix,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
