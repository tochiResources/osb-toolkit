//! Text as sprites: lay out a string against a bitmap glyph atlas.
//!
//! A [`GlyphAtlas`] maps a character to a sprite path plus its advance/size and
//! bearing. [`layout_text`] walks the string into absolute 3D positions (one
//! placement per glyph) so a 3D scene can create one sprite per glyph, and
//! [`text_plane`] turns the layout into a [`Node3d`] ready to add to a scene.

use std::collections::BTreeMap;

use serde::{Deserialize, Serialize};

use crate::math::{Color4, Vec3};

use super::node::{Node3d, Object3d, Sprite3d};
use crate::storyboarding::OsbOrigin;

/// One glyph in a bitmap atlas.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
pub struct Glyph {
    /// The glyph's sprite path (relative to the mapset).
    pub sprite: String,
    /// The horizontal advance in glyph pixels.
    #[serde(default)]
    pub advance: f64,
    /// The glyph's draw width in glyph pixels.
    #[serde(default)]
    pub width: f64,
    /// The glyph's draw height in glyph pixels.
    #[serde(default)]
    pub height: f64,
    /// The horizontal bearing (the glyph's left offset from the cursor).
    #[serde(default)]
    pub offset_x: f64,
    /// The vertical bearing (the glyph's top offset below the baseline).
    #[serde(default)]
    pub offset_y: f64,
}

impl Glyph {
    /// A glyph with an advance equal to its width.
    pub fn new(sprite: impl Into<String>, width: f64, height: f64) -> Self {
        Glyph {
            sprite: sprite.into(),
            advance: width,
            width,
            height,
            offset_x: 0.0,
            offset_y: 0.0,
        }
    }
}

/// A bitmap glyph atlas keyed by character.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct GlyphAtlas {
    /// The line height in glyph pixels.
    #[serde(default)]
    pub line_height: f64,
    /// The glyphs keyed by character.
    #[serde(default)]
    pub glyphs: BTreeMap<String, Glyph>,
}

impl GlyphAtlas {
    /// Looks up a character's glyph.
    pub fn glyph(&self, character: char) -> Option<&Glyph> {
        self.glyphs.get(&character.to_string())
    }
}

/// Text layout options.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct TextOptions {
    /// The uniform glyph scale (default `1`).
    #[serde(default = "default_size")]
    pub size: f64,
    /// Extra spacing between glyphs, in glyph pixels (default `0`).
    #[serde(default)]
    pub tracking: f64,
    /// A multiplier on the atlas line height (default `1`).
    #[serde(default = "default_size")]
    pub line_spacing: f64,
    /// The osu! origin for each glyph sprite (default `TopLeft`).
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The inherited tint (default white).
    #[serde(default)]
    pub color: Option<Color4>,
    /// The fallback advance for characters missing from the atlas.
    #[serde(default)]
    pub fallback_advance: f64,
}

fn default_size() -> f64 {
    1.0
}

impl Default for TextOptions {
    fn default() -> Self {
        TextOptions {
            size: 1.0,
            tracking: 0.0,
            line_spacing: 1.0,
            origin: None,
            color: None,
            fallback_advance: 0.0,
        }
    }
}

/// One laid-out glyph: the character, its sprite and its local placement.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct PlacedGlyph {
    /// The source character.
    pub character: char,
    /// The glyph's sprite path.
    pub sprite: String,
    /// The glyph's top-left position in the plane's local space.
    pub position: [f64; 3],
    /// The glyph's draw size after `size` scaling.
    pub size: [f64; 2],
}

/// Lays `text` out against `atlas`, returning one placement per glyph.
///
/// Newlines start a new line; spaces advance the cursor without a placement;
/// characters missing from the atlas advance by `fallback_advance`.
pub fn layout_text(text: &str, atlas: &GlyphAtlas, options: &TextOptions) -> Vec<PlacedGlyph> {
    let mut placements = Vec::new();
    let mut cursor_x = 0.0;
    let mut cursor_y = 0.0;
    let line_height = if atlas.line_height > 0.0 {
        atlas.line_height
    } else {
        1.0
    };
    for character in text.chars() {
        if character == '\n' {
            cursor_x = 0.0;
            cursor_y -= line_height * options.line_spacing * options.size;
            continue;
        }
        if character == '\r' {
            continue;
        }
        let Some(glyph) = atlas.glyph(character) else {
            cursor_x += options.fallback_advance * options.size;
            continue;
        };
        if character != ' ' && !glyph.sprite.is_empty() {
            placements.push(PlacedGlyph {
                character,
                sprite: glyph.sprite.clone(),
                position: [
                    cursor_x + glyph.offset_x * options.size,
                    cursor_y - glyph.offset_y * options.size,
                    0.0,
                ],
                size: [glyph.width * options.size, glyph.height * options.size],
            });
        }
        cursor_x += (glyph.advance + options.tracking) * options.size;
    }
    placements
}

/// Builds a text node: one [`Sprite3d`] child per glyph, positioned in the
/// node's local space. The sprites use `options.origin` (default top-left).
pub fn text_plane(text: &str, atlas: &GlyphAtlas, options: &TextOptions) -> Node3d {
    let mut node = Node3d::new("text");
    let origin = options.origin.unwrap_or(OsbOrigin::TopLeft);
    for placed in layout_text(text, atlas, options) {
        let mut sprite = Sprite3d::new(placed.sprite, origin);
        sprite.node.position.add(
            0.0,
            Vec3::new(placed.position[0], placed.position[1], placed.position[2]),
        );
        if let Some(color) = options.color {
            sprite.node.color.add(0.0, color);
        }
        node.add(Box::new(sprite));
    }
    node
}

#[cfg(test)]
mod tests {
    use super::*;

    fn atlas() -> GlyphAtlas {
        let mut glyphs = BTreeMap::new();
        glyphs.insert(
            "A".to_string(),
            Glyph {
                sprite: "sb/a.png".to_string(),
                advance: 10.0,
                width: 8.0,
                height: 12.0,
                offset_x: 1.0,
                offset_y: 2.0,
            },
        );
        glyphs.insert("B".to_string(), Glyph::new("sb/b.png", 9.0, 12.0));
        glyphs.insert(" ".to_string(), Glyph::new("", 5.0, 12.0));
        GlyphAtlas {
            line_height: 16.0,
            glyphs,
        }
    }

    #[test]
    fn lays_out_glyphs_spaces_and_newlines() {
        let placements = layout_text("AB A\nA", &atlas(), &TextOptions::default());
        assert_eq!(placements.len(), 4);
        assert_eq!(placements[0].character, 'A');
        assert_eq!(placements[0].position, [1.0, -2.0, 0.0]);
        assert_eq!(placements[1].character, 'B');
        assert_eq!(placements[1].position, [10.0, 0.0, 0.0]);
        // The newline resets x and drops by the line height.
        assert_eq!(placements[3].character, 'A');
        assert_eq!(placements[3].position, [1.0, -18.0, 0.0]);
    }

    #[test]
    fn scales_advance_size_and_bearings() {
        let options = TextOptions {
            size: 2.0,
            tracking: 1.0,
            ..TextOptions::default()
        };
        let placements = layout_text("AB", &atlas(), &options);
        assert_eq!(placements[0].position, [2.0, -4.0, 0.0]);
        assert_eq!(placements[0].size, [16.0, 24.0]);
        assert_eq!(placements[1].position, [22.0, 0.0, 0.0]);
    }

    #[test]
    fn text_plane_builds_one_sprite_per_glyph() {
        let node = text_plane("AB", &atlas(), &TextOptions::default());
        assert_eq!(node.children.len(), 2);
    }
}
