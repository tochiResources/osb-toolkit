//! Shared osu! storyboard and playfield conventions.
//!
//! These values are the canonical dimensions, bounds, coordinate offsets and
//! hit-object constants used across the parser, preview builder, diagnostics,
//! 2D/3D storyboarding and native bridge. Keep all hard-coded copies routed
//! through this module so the OpenAPI contract and generated SDKs stay in sync.

use crate::math::{Box2, Vec2};

/// osu! storyboard field conventions: the compact 4:3 canvas and the wider 16:9
/// widescreen canvas. Coordinates use storyboard pixels with `(0, 0)` at the
/// compact canvas's top-left corner.
pub struct StoryboardField;

impl StoryboardField {
    /// The compact storyboard width in pixels (`640`).
    pub const WIDTH_COMPACT: f64 = 640.0;
    /// The widescreen storyboard width in pixels (`854`).
    pub const WIDTH_WIDESCREEN: f64 = 854.0;
    /// The storyboard height in pixels (`480`) for both aspect ratios.
    pub const HEIGHT: f64 = 480.0;
    /// The compact 4:3 storyboard canvas size (`640x480`).
    pub const SIZE_COMPACT: Vec2 = Vec2::new(Self::WIDTH_COMPACT, Self::HEIGHT);
    /// The widescreen 16:9 storyboard canvas size (`854x480`).
    pub const SIZE_WIDESCREEN: Vec2 = Vec2::new(Self::WIDTH_WIDESCREEN, Self::HEIGHT);
    /// The horizontal margin on each side of the compact canvas in widescreen
    /// mode (`107`), so widescreen coordinates span `-107..=747`.
    pub const OFFSET_WIDESCREEN: f64 = 107.0;
    /// The storyboard canvas centre `(320, 240)`.
    pub const CENTRE: Vec2 = Vec2::new(Self::WIDTH_COMPACT * 0.5, Self::HEIGHT * 0.5);
    /// The compact storyboard bounds `(0, 0)..=(640, 480)`.
    pub const BOUNDS_COMPACT: Box2 = Box2::new(
        Vec2::new(0.0, 0.0),
        Vec2::new(Self::WIDTH_COMPACT, Self::HEIGHT),
    );
    /// The widescreen storyboard bounds `(-107, 0)..=(747, 480)`.
    pub const BOUNDS_WIDESCREEN: Box2 = Box2::new(
        Vec2::new(-Self::OFFSET_WIDESCREEN, 0.0),
        Vec2::new(
            Self::WIDTH_WIDESCREEN - Self::OFFSET_WIDESCREEN,
            Self::HEIGHT,
        ),
    );
}

/// The osu! standard ruleset playfield and hit-object conventions.
pub struct OsuPlayfield;

impl OsuPlayfield {
    /// The playfield (editor grid) width in osu! pixels (`512`).
    pub const WIDTH: f64 = 512.0;
    /// The playfield (editor grid) height in osu! pixels (`384`).
    pub const HEIGHT: f64 = 384.0;
    /// The playfield size (`512x384`) used by hit-object coordinates.
    pub const SIZE: Vec2 = Vec2::new(Self::WIDTH, Self::HEIGHT);
    /// The playfield (grid) centre `(256, 192)` in playfield coordinates.
    pub const PLAYFIELD_CENTRE: Vec2 = Vec2::new(Self::WIDTH * 0.5, Self::HEIGHT * 0.5);
    /// The base hit-object radius before circle-size scaling (`64`).
    pub const OBJECT_RADIUS: f64 = 64.0;
    /// The compact storyboard size (`640x480`).
    pub const STORYBOARD_SIZE: Vec2 = StoryboardField::SIZE_COMPACT;
    /// The widescreen storyboard size (`854x480`).
    pub const STORYBOARD_WIDESCREEN_SIZE: Vec2 = StoryboardField::SIZE_WIDESCREEN;
    /// The offset from playfield coordinates to storyboard coordinates
    /// (`(64, 56)`). Derivation: `((640 - 512) / 2, (480 - 384) * 0.75 - 16)`.
    pub const STORYBOARD_OFFSET: Vec2 = Vec2::new(
        (Self::STORYBOARD_SIZE.x - Self::SIZE.x) * 0.5,
        (Self::STORYBOARD_SIZE.y - Self::SIZE.y) * 0.75 - 16.0,
    );
    /// The compact storyboard bounds `(0, 0)..=(640, 480)`.
    pub const STORYBOARD_BOUNDS: Box2 = StoryboardField::BOUNDS_COMPACT;
    /// The widescreen storyboard bounds `(-107, 0)..=(747, 480)`.
    pub const STORYBOARD_WIDESCREEN_BOUNDS: Box2 = StoryboardField::BOUNDS_WIDESCREEN;
    /// The base stacking offset per stack step at scale `1` (`6.4` osu!
    /// pixels on both axes, applied negatively and multiplied by stack index and
    /// object scale).
    pub const HITOBJECT_STACKING_OFFSET: f64 = 6.4;

    /// Compact playfield origins in storyboard pixels.
    pub const TOP_LEFT: Vec2 = Vec2::new(0.0, 0.0);
    pub const TOP_CENTRE: Vec2 = Vec2::new(StoryboardField::WIDTH_COMPACT * 0.5, 0.0);
    pub const TOP_RIGHT: Vec2 = Vec2::new(StoryboardField::WIDTH_COMPACT, 0.0);
    pub const CENTRE_LEFT: Vec2 = Vec2::new(0.0, StoryboardField::HEIGHT * 0.5);
    pub const CENTRE: Vec2 = StoryboardField::CENTRE;
    pub const CENTRE_RIGHT: Vec2 = Vec2::new(
        StoryboardField::WIDTH_COMPACT,
        StoryboardField::HEIGHT * 0.5,
    );
    pub const BOTTOM_LEFT: Vec2 = Vec2::new(0.0, StoryboardField::HEIGHT);
    pub const BOTTOM_CENTRE: Vec2 = Vec2::new(
        StoryboardField::WIDTH_COMPACT * 0.5,
        StoryboardField::HEIGHT,
    );
    pub const BOTTOM_RIGHT: Vec2 =
        Vec2::new(StoryboardField::WIDTH_COMPACT, StoryboardField::HEIGHT);

    /// Widescreen playfield origins in storyboard pixels.
    pub const TOP_LEFT_WIDESCREEN: Vec2 = Vec2::new(-StoryboardField::OFFSET_WIDESCREEN, 0.0);
    pub const TOP_CENTRE_WIDESCREEN: Vec2 = Vec2::new(StoryboardField::WIDTH_COMPACT * 0.5, 0.0);
    pub const TOP_RIGHT_WIDESCREEN: Vec2 = Vec2::new(
        StoryboardField::WIDTH_WIDESCREEN - StoryboardField::OFFSET_WIDESCREEN,
        0.0,
    );
    pub const CENTRE_LEFT_WIDESCREEN: Vec2 = Vec2::new(
        -StoryboardField::OFFSET_WIDESCREEN,
        StoryboardField::HEIGHT * 0.5,
    );
    pub const CENTRE_WIDESCREEN: Vec2 = StoryboardField::CENTRE;
    pub const CENTRE_RIGHT_WIDESCREEN: Vec2 = Vec2::new(
        StoryboardField::WIDTH_WIDESCREEN - StoryboardField::OFFSET_WIDESCREEN,
        StoryboardField::HEIGHT * 0.5,
    );
    pub const BOTTOM_LEFT_WIDESCREEN: Vec2 =
        Vec2::new(-StoryboardField::OFFSET_WIDESCREEN, StoryboardField::HEIGHT);
    pub const BOTTOM_CENTRE_WIDESCREEN: Vec2 = Vec2::new(
        StoryboardField::WIDTH_COMPACT * 0.5,
        StoryboardField::HEIGHT,
    );
    pub const BOTTOM_RIGHT_WIDESCREEN: Vec2 = Vec2::new(
        StoryboardField::WIDTH_WIDESCREEN - StoryboardField::OFFSET_WIDESCREEN,
        StoryboardField::HEIGHT,
    );

    /// Converts a playfield (hit-object) position into storyboard coordinates.
    pub fn playfield_to_storyboard(position: Vec2) -> Vec2 {
        position + Self::STORYBOARD_OFFSET
    }

    /// Converts a storyboard position into playfield (hit-object) coordinates.
    pub fn storyboard_to_playfield(position: Vec2) -> Vec2 {
        position - Self::STORYBOARD_OFFSET
    }

    /// The visual stack offset for a stack height and circle size in osu!
    /// pixels. Applies `HITOBJECT_STACKING_OFFSET` scaled by the circle-size
    /// object scale and negated on both axes.
    pub fn hitobject_stacking_offset(stack_height: i32, circle_size: f64) -> Vec2 {
        let scale = (1.0 - 0.7 * (circle_size - 5.0) / 5.0) / 2.0;
        let offset = stack_height as f64 * scale * -Self::HITOBJECT_STACKING_OFFSET;
        Vec2::new(offset, offset)
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn field_and_playfield_conventions_match_osu() {
        assert_eq!(StoryboardField::SIZE_COMPACT, Vec2::new(640.0, 480.0));
        assert_eq!(StoryboardField::SIZE_WIDESCREEN, Vec2::new(854.0, 480.0));
        assert_eq!(
            StoryboardField::BOUNDS_WIDESCREEN,
            Box2::new(Vec2::new(-107.0, 0.0), Vec2::new(747.0, 480.0))
        );
        assert_eq!(OsuPlayfield::SIZE, Vec2::new(512.0, 384.0));
        assert_eq!(OsuPlayfield::STORYBOARD_SIZE, Vec2::new(640.0, 480.0));
        assert_eq!(
            OsuPlayfield::STORYBOARD_WIDESCREEN_SIZE,
            Vec2::new(854.0, 480.0)
        );
        assert_eq!(OsuPlayfield::STORYBOARD_OFFSET, Vec2::new(64.0, 56.0));
        assert_eq!(OsuPlayfield::HITOBJECT_STACKING_OFFSET, 6.4);
        assert_eq!(
            OsuPlayfield::playfield_to_storyboard(OsuPlayfield::PLAYFIELD_CENTRE),
            Vec2::new(320.0, 248.0)
        );
        assert_eq!(
            OsuPlayfield::hitobject_stacking_offset(1, 5.0),
            Vec2::new(-3.2, -3.2)
        );
    }
}
