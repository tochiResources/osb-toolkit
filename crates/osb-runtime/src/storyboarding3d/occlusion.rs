//! Configurable occlusion culling and visible-surface determination.
//!
//! The options can be attached to generator options, After Effects storyboard
//! baking options, 3D bake options and cameras. They resolve to a concrete
//! [`ResolvedOcclusion`] for the bake: which hidden-surface method is used,
//! whether back/front faces are culled and whether the setting applies to all
//! sprites or only the listed sprite indexes/names.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// How hidden surfaces are removed during the 3D bake.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum OcclusionMethod {
    /// Pick the optimal method from the enabled flags (painter ordering plus
    /// backface culling by default).
    #[default]
    Auto,
    /// Disable occlusion processing entirely.
    None,
    /// Order overlapping sprites far-to-near (painter's algorithm).
    Painter,
    /// Depth-sort and hide fully occluded surfaces using a z-buffer style pass.
    ZBuffer,
    /// Remove hidden surfaces by visibility/overlap analysis.
    Visibility,
    /// Draw an inverted hull for outline-style hidden-surface handling.
    InvertedHull,
}

/// Configurable occlusion culling / hidden-surface removal options.
///
/// The same options can be set globally, per sprite (`sprites`/`spriteNames` or
/// `allSprites`) and per dimension (`2d`/`3d` overrides).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct OcclusionOptions {
    /// Enable occlusion processing (default true).
    #[serde(default = "default_true")]
    pub enabled: bool,
    /// The hidden-surface removal method (`auto` by default).
    #[serde(default)]
    pub method: OcclusionMethod,
    /// Enable/disable occlusion culling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion_culling: Option<bool>,
    /// Enable/disable hidden-surface removal.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub hidden_surface_removal: Option<bool>,
    /// Enable/disable visible-surface determination.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub visible_surface_determination: Option<bool>,
    /// Use z-buffering for hidden-surface removal.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub z_buffering: Option<bool>,
    /// Use the painter's algorithm for ordering.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub painter: Option<bool>,
    /// Use visibility analysis.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub visibility: Option<bool>,
    /// Use the inverted-hull technique.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub inverted_hull: Option<bool>,
    /// Cull front-facing polygons.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub front_face_culling: Option<bool>,
    /// Cull back-facing polygons (default true).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub backface_culling: Option<bool>,
    /// Apply to every sprite (default true when no sprite list is given).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub all_sprites: Option<bool>,
    /// Individual sprite indexes the options apply to.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub sprites: Vec<usize>,
    /// Individual sprite names the options apply to.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub sprite_names: Vec<String>,
    /// Overrides for 2D content.
    #[serde(
        rename = "2d",
        alias = "_2d",
        alias = "dimension2d",
        alias = "twoD",
        alias = "2D",
        default,
        skip_serializing_if = "Option::is_none"
    )]
    #[schema(no_recursion)]
    pub dimension_2d: Option<Box<OcclusionOptions>>,
    /// Overrides for 3D content.
    #[serde(
        rename = "3d",
        alias = "_3d",
        alias = "dimension3d",
        alias = "threeD",
        alias = "3D",
        default,
        skip_serializing_if = "Option::is_none"
    )]
    #[schema(no_recursion)]
    pub dimension_3d: Option<Box<OcclusionOptions>>,
}

fn default_true() -> bool {
    true
}

impl Default for OcclusionOptions {
    fn default() -> Self {
        OcclusionOptions {
            enabled: true,
            method: OcclusionMethod::Auto,
            occlusion_culling: None,
            hidden_surface_removal: None,
            visible_surface_determination: None,
            z_buffering: None,
            painter: None,
            visibility: None,
            inverted_hull: None,
            front_face_culling: None,
            backface_culling: None,
            all_sprites: None,
            sprites: Vec::new(),
            sprite_names: Vec::new(),
            dimension_2d: None,
            dimension_3d: None,
        }
    }
}

impl OcclusionOptions {
    /// Merges an override over this base: fields set on `over` win.
    pub fn merged_with(&self, over: &OcclusionOptions) -> OcclusionOptions {
        let pick = |base: Option<bool>, over: Option<bool>| over.or(base);
        OcclusionOptions {
            enabled: over.enabled && self.enabled,
            method: if over.method != OcclusionMethod::Auto {
                over.method
            } else {
                self.method
            },
            occlusion_culling: pick(self.occlusion_culling, over.occlusion_culling),
            hidden_surface_removal: pick(self.hidden_surface_removal, over.hidden_surface_removal),
            visible_surface_determination: pick(
                self.visible_surface_determination,
                over.visible_surface_determination,
            ),
            z_buffering: pick(self.z_buffering, over.z_buffering),
            painter: pick(self.painter, over.painter),
            visibility: pick(self.visibility, over.visibility),
            inverted_hull: pick(self.inverted_hull, over.inverted_hull),
            front_face_culling: pick(self.front_face_culling, over.front_face_culling),
            backface_culling: pick(self.backface_culling, over.backface_culling),
            all_sprites: pick(self.all_sprites, over.all_sprites),
            sprites: if over.sprites.is_empty() {
                self.sprites.clone()
            } else {
                over.sprites.clone()
            },
            sprite_names: if over.sprite_names.is_empty() {
                self.sprite_names.clone()
            } else {
                over.sprite_names.clone()
            },
            dimension_2d: over.dimension_2d.clone(),
            dimension_3d: over.dimension_3d.clone(),
        }
    }

    /// Resolves these options for a dimension (`2` or `3`) and optional sprite
    /// index/name.
    pub fn resolve(
        &self,
        dimension: u8,
        index: Option<usize>,
        name: Option<&str>,
    ) -> ResolvedOcclusion {
        let dimension_override = match dimension {
            2 => self.dimension_2d.as_deref(),
            _ => self.dimension_3d.as_deref(),
        };
        let merged = match dimension_override {
            Some(over) => self.merged_with(over),
            None => self.clone(),
        };
        let scoped = merged.applies_to(index, name);
        let mut method = merged.method;
        if method == OcclusionMethod::Auto {
            if merged.inverted_hull == Some(true) {
                method = OcclusionMethod::InvertedHull;
            } else if merged.z_buffering == Some(true) {
                method = OcclusionMethod::ZBuffer;
            } else if merged.visibility == Some(true)
                || merged.visible_surface_determination == Some(true)
            {
                method = OcclusionMethod::Visibility;
            } else {
                method = OcclusionMethod::Painter;
            }
        }
        if merged.occlusion_culling == Some(false) {
            method = OcclusionMethod::None;
        }
        if merged.hidden_surface_removal == Some(false)
            && matches!(
                method,
                OcclusionMethod::ZBuffer | OcclusionMethod::Visibility
            )
        {
            method = OcclusionMethod::Painter;
        }
        if merged.visible_surface_determination == Some(false)
            && method == OcclusionMethod::Visibility
        {
            method = OcclusionMethod::Painter;
        }
        let enabled = merged.enabled && scoped;
        let backface_culling = if !enabled || method == OcclusionMethod::None {
            false
        } else {
            merged
                .backface_culling
                .unwrap_or(method != OcclusionMethod::InvertedHull)
        };
        let front_face_culling = if !enabled || method == OcclusionMethod::None {
            false
        } else {
            merged
                .front_face_culling
                .unwrap_or(method == OcclusionMethod::InvertedHull)
        };
        ResolvedOcclusion {
            enabled,
            method,
            painter: enabled
                && !matches!(
                    method,
                    OcclusionMethod::None | OcclusionMethod::InvertedHull
                ),
            visibility: enabled
                && matches!(
                    method,
                    OcclusionMethod::ZBuffer | OcclusionMethod::Visibility
                ),
            backface_culling,
            front_face_culling,
            inverted_hull: enabled && method == OcclusionMethod::InvertedHull,
        }
    }

    /// Whether the options apply to a sprite by index/name.
    fn applies_to(&self, index: Option<usize>, name: Option<&str>) -> bool {
        if self.all_sprites == Some(false) {
            return index.is_some_and(|index| self.sprites.contains(&index))
                || name.is_some_and(|name| self.sprite_names.iter().any(|item| item == name));
        }
        if !self.sprites.is_empty()
            && self.all_sprites != Some(true)
            && !index.is_some_and(|index| self.sprites.contains(&index))
            && !name.is_some_and(|name| self.sprite_names.iter().any(|item| item == name))
        {
            return false;
        }
        true
    }
}

/// The concrete occlusion configuration used by the bake and mesh projection.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct ResolvedOcclusion {
    pub enabled: bool,
    pub method: OcclusionMethod,
    /// Whether painter/visibility ordering is active.
    pub painter: bool,
    /// Whether fully hidden sprites are removed.
    pub visibility: bool,
    pub backface_culling: bool,
    pub front_face_culling: bool,
    pub inverted_hull: bool,
}

impl Default for ResolvedOcclusion {
    fn default() -> Self {
        OcclusionOptions::default().resolve(3, None, None)
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn default_occlusion_keeps_painter_order_and_backface_culling() {
        let resolved = OcclusionOptions::default().resolve(3, None, None);
        assert!(resolved.enabled);
        assert_eq!(resolved.method, OcclusionMethod::Painter);
        assert!(resolved.painter);
        assert!(!resolved.visibility);
        assert!(resolved.backface_culling);
        assert!(!resolved.front_face_culling);
        assert!(!resolved.inverted_hull);
    }

    #[test]
    fn flags_select_methods_and_culling_modes() {
        let z = OcclusionOptions {
            z_buffering: Some(true),
            ..Default::default()
        }
        .resolve(3, None, None);
        assert_eq!(z.method, OcclusionMethod::ZBuffer);
        assert!(z.visibility && z.painter && z.backface_culling);

        let visibility = OcclusionOptions {
            visibility: Some(true),
            ..Default::default()
        }
        .resolve(3, None, None);
        assert_eq!(visibility.method, OcclusionMethod::Visibility);
        assert!(visibility.visibility);

        let hull = OcclusionOptions {
            inverted_hull: Some(true),
            ..Default::default()
        }
        .resolve(3, None, None);
        assert_eq!(hull.method, OcclusionMethod::InvertedHull);
        assert!(hull.inverted_hull);
        assert!(hull.front_face_culling);
        assert!(!hull.backface_culling);
        assert!(!hull.painter);

        let culled = OcclusionOptions {
            front_face_culling: Some(true),
            backface_culling: Some(false),
            ..Default::default()
        }
        .resolve(3, None, None);
        assert!(culled.front_face_culling && !culled.backface_culling);

        let none = OcclusionOptions {
            occlusion_culling: Some(false),
            ..Default::default()
        }
        .resolve(3, None, None);
        assert_eq!(none.method, OcclusionMethod::None);
        assert!(!none.backface_culling && !none.front_face_culling);
        assert!(!none.painter && !none.visibility);
    }

    #[test]
    fn sprite_scopes_and_dimension_overrides_apply() {
        let options = OcclusionOptions {
            sprites: vec![2],
            sprite_names: vec!["hero".into()],
            dimension_2d: Some(Box::new(OcclusionOptions {
                enabled: false,
                ..Default::default()
            })),
            dimension_3d: Some(Box::new(OcclusionOptions {
                method: OcclusionMethod::ZBuffer,
                backface_culling: Some(false),
                ..Default::default()
            })),
            ..Default::default()
        };
        let selected = options.resolve(3, Some(2), None);
        assert!(selected.enabled);
        assert_eq!(selected.method, OcclusionMethod::ZBuffer);
        assert!(!selected.backface_culling);

        let name_selected = options.resolve(3, Some(0), Some("hero"));
        assert!(name_selected.enabled);
        let skipped = options.resolve(3, Some(0), Some("other"));
        assert!(!skipped.enabled);
        assert!(!skipped.painter && !skipped.backface_culling);

        let two_d = options.resolve(2, Some(2), None);
        assert!(!two_d.enabled);
        assert!(!two_d.painter && !two_d.backface_culling);

        let all = OcclusionOptions {
            all_sprites: Some(false),
            sprites: vec![1],
            ..Default::default()
        };
        assert!(!all.resolve(3, Some(0), None).enabled);
        assert!(all.resolve(3, Some(1), None).enabled);
    }
}
