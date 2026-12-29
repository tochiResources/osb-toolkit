//! Canonical osu! storyboard field and playfield convention values exposed to
//! every SDK as OpenAPI constant metadata and stateless bridge operations.

use osb_runtime::common::{OsuPlayfield, StoryboardField};
use serde_json::{json, Value};

fn vector(value: osb_runtime::math::Vec2) -> Value {
    json!({ "x": value.x, "y": value.y })
}

fn bounds(value: osb_runtime::math::Box2) -> Value {
    json!({ "min": vector(value.min), "max": vector(value.max) })
}

fn constant(kind: &str, value: Value, description: &str) -> Value {
    json!({ "kind": kind, "value": value, "description": description })
}

fn vector_constant(value: osb_runtime::math::Vec2, description: &str) -> Value {
    constant("vector2", vector(value), description)
}

fn number_constant(value: f64, description: &str) -> Value {
    constant("number", json!(value), description)
}

fn bounds_constant(value: osb_runtime::math::Box2, description: &str) -> Value {
    constant("box2", bounds(value), description)
}

/// The OpenAPI `x-osbtk-constants` extension consumed by every SDK generator.
/// Values are derived from the runtime's source-of-truth conventions so the
/// contract, docs and generated clients cannot drift.
pub fn constants_document() -> Value {
    json!({
        "StoryboardField": {
            "SizeCompact": vector_constant(
                StoryboardField::SIZE_COMPACT,
                "The compact 4:3 storyboard canvas size (640x480), the default generator resolution."
            ),
            "SizeWidescreen": vector_constant(
                StoryboardField::SIZE_WIDESCREEN,
                "The widescreen 16:9 storyboard canvas size (854x480)."
            ),
            "WidthCompact": number_constant(
                StoryboardField::WIDTH_COMPACT,
                "The compact 4:3 storyboard width in pixels (640)."
            ),
            "WidthWidescreen": number_constant(
                StoryboardField::WIDTH_WIDESCREEN,
                "The widescreen 16:9 storyboard width in pixels (854)."
            ),
            "Height": number_constant(
                StoryboardField::HEIGHT,
                "The storyboard height in pixels (480) for both aspect ratios."
            ),
            "OffsetWidescreen": number_constant(
                StoryboardField::OFFSET_WIDESCREEN,
                "The horizontal widescreen margin on each side of the compact canvas (107)."
            ),
            "Centre": vector_constant(
                StoryboardField::CENTRE,
                "The storyboard canvas centre (320, 240)."
            ),
            "BoundsCompact": bounds_constant(
                StoryboardField::BOUNDS_COMPACT,
                "The compact storyboard bounds (0, 0) to (640, 480)."
            ),
            "BoundsWidescreen": bounds_constant(
                StoryboardField::BOUNDS_WIDESCREEN,
                "The widescreen storyboard bounds (-107, 0) to (747, 480)."
            )
        },
        "OsuPlayfield": {
            "Size": vector_constant(
                OsuPlayfield::SIZE,
                "The osu! playfield (editor grid) size in osu! pixels (512x384)."
            ),
            "Width": number_constant(
                OsuPlayfield::WIDTH,
                "The osu! playfield width in osu! pixels (512)."
            ),
            "Height": number_constant(
                OsuPlayfield::HEIGHT,
                "The osu! playfield height in osu! pixels (384)."
            ),
            "PlayfieldCentre": vector_constant(
                OsuPlayfield::PLAYFIELD_CENTRE,
                "The osu! playfield (editor grid) centre in playfield coordinates (256, 192)."
            ),
            "ObjectRadius": number_constant(
                OsuPlayfield::OBJECT_RADIUS,
                "The base hit-object radius before circle-size scaling (64)."
            ),
            "StoryboardSize": vector_constant(
                OsuPlayfield::STORYBOARD_SIZE,
                "The compact storyboard canvas size (640x480)."
            ),
            "StoryboardWidescreenSize": vector_constant(
                OsuPlayfield::STORYBOARD_WIDESCREEN_SIZE,
                "The widescreen storyboard canvas size (854x480)."
            ),
            "StoryboardOffset": vector_constant(
                OsuPlayfield::STORYBOARD_OFFSET,
                "The offset added to playfield coordinates to produce storyboard coordinates: (64, 56)."
            ),
            "StoryboardBounds": bounds_constant(
                OsuPlayfield::STORYBOARD_BOUNDS,
                "The compact storyboard bounds (0, 0) to (640, 480)."
            ),
            "StoryboardWidescreenBounds": bounds_constant(
                OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS,
                "The widescreen storyboard bounds (-107, 0) to (747, 480)."
            ),
            "HitobjectStackingOffset": number_constant(
                OsuPlayfield::HITOBJECT_STACKING_OFFSET,
                "The stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size)."
            ),
            "TopLeft": vector_constant(
                OsuPlayfield::TOP_LEFT,
                "The compact playfield top-left origin in storyboard pixels (0, 0)."
            ),
            "TopCentre": vector_constant(
                OsuPlayfield::TOP_CENTRE,
                "The compact playfield top-centre origin in storyboard pixels (320, 0)."
            ),
            "TopRight": vector_constant(
                OsuPlayfield::TOP_RIGHT,
                "The compact playfield top-right origin in storyboard pixels (640, 0)."
            ),
            "CentreLeft": vector_constant(
                OsuPlayfield::CENTRE_LEFT,
                "The compact playfield centre-left origin in storyboard pixels (0, 240)."
            ),
            "Centre": vector_constant(
                OsuPlayfield::CENTRE,
                "The storyboard centre origin (320, 240)."
            ),
            "CentreRight": vector_constant(
                OsuPlayfield::CENTRE_RIGHT,
                "The compact playfield centre-right origin in storyboard pixels (640, 240)."
            ),
            "BottomLeft": vector_constant(
                OsuPlayfield::BOTTOM_LEFT,
                "The compact playfield bottom-left origin in storyboard pixels (0, 480)."
            ),
            "Bottom": vector_constant(
                OsuPlayfield::BOTTOM_CENTRE,
                "The compact playfield bottom-centre origin in storyboard pixels (320, 480)."
            ),
            "BottomCentre": vector_constant(
                OsuPlayfield::BOTTOM_CENTRE,
                "The compact playfield bottom-centre origin in storyboard pixels (320, 480)."
            ),
            "BottomRight": vector_constant(
                OsuPlayfield::BOTTOM_RIGHT,
                "The compact playfield bottom-right origin in storyboard pixels (640, 480)."
            ),
            "TopLeftWidescreen": vector_constant(
                OsuPlayfield::TOP_LEFT_WIDESCREEN,
                "The widescreen playfield top-left origin in storyboard pixels (-107, 0)."
            ),
            "TopCentreWidescreen": vector_constant(
                OsuPlayfield::TOP_CENTRE_WIDESCREEN,
                "The widescreen playfield top-centre origin in storyboard pixels (320, 0)."
            ),
            "TopRightWidescreen": vector_constant(
                OsuPlayfield::TOP_RIGHT_WIDESCREEN,
                "The widescreen playfield top-right origin in storyboard pixels (747, 0)."
            ),
            "CentreLeftWidescreen": vector_constant(
                OsuPlayfield::CENTRE_LEFT_WIDESCREEN,
                "The widescreen playfield centre-left origin in storyboard pixels (-107, 240)."
            ),
            "CentreWidescreen": vector_constant(
                OsuPlayfield::CENTRE_WIDESCREEN,
                "The widescreen storyboard centre origin (320, 240)."
            ),
            "CentreRightWidescreen": vector_constant(
                OsuPlayfield::CENTRE_RIGHT_WIDESCREEN,
                "The widescreen playfield centre-right origin in storyboard pixels (747, 240)."
            ),
            "BottomLeftWidescreen": vector_constant(
                OsuPlayfield::BOTTOM_LEFT_WIDESCREEN,
                "The widescreen playfield bottom-left origin in storyboard pixels (-107, 480)."
            ),
            "BottomWidescreen": vector_constant(
                OsuPlayfield::BOTTOM_CENTRE_WIDESCREEN,
                "The widescreen playfield bottom-centre origin in storyboard pixels (320, 480)."
            ),
            "BottomCentreWidescreen": vector_constant(
                OsuPlayfield::BOTTOM_CENTRE_WIDESCREEN,
                "The widescreen playfield bottom-centre origin in storyboard pixels (320, 480)."
            ),
            "BottomRightWidescreen": vector_constant(
                OsuPlayfield::BOTTOM_RIGHT_WIDESCREEN,
                "The widescreen playfield bottom-right origin in storyboard pixels (747, 480)."
            )
        },
        "Math": {
            "PI": number_constant(
                osb_runtime::math::MathHelper::PI,
                "The ratio of a circle's circumference to its diameter."
            ),
            "TWO_PI": number_constant(
                osb_runtime::math::MathHelper::TWO_PI,
                "A full turn in radians (2 * PI)."
            ),
            "PI_OVER_2": number_constant(
                osb_runtime::math::MathHelper::PI_OVER_2,
                "A right angle in radians (PI / 2)."
            ),
            "E": number_constant(
                osb_runtime::math::MathHelper::E,
                "Euler's number, the base of the natural logarithm."
            ),
            "DEGREES_TO_RADIANS": number_constant(
                osb_runtime::math::MathHelper::DEGREES_TO_RADIANS,
                "The multiplier converting degrees to radians (PI / 180)."
            ),
            "RADIANS_TO_DEGREES": number_constant(
                osb_runtime::math::MathHelper::RADIANS_TO_DEGREES,
                "The multiplier converting radians to degrees (180 / PI)."
            )
        }
    })
}
