//! Axis-specific storyboard layer values and their object factories.
//!
//! The axis-less `Layer` client owns raw storyboard sprites, animations and
//! samples. `Layer2d` and `Layer3d` bind the same storyboard layer to the 2D and
//! 3D object model: every 2D/3D sprite, animation, line, triangle and mesh is
//! created through one of them, so its layer is always assigned from the layer
//! it was created on. Layers themselves are only created by storyboard object
//! generators (`Generator`, worlds and scenes).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::scene_ops::{
    Line2dCreateRequest, Line3dCreateRequest, Line3dExCreateRequest, Mesh2dCreateRequest,
    Mesh3dCreateRequest, Sprite2dCreateRequest, Sprite3dCreateRequest, Triangle2dCreateRequest,
    Triangle3dCreateRequest,
};
use crate::OsbLayer;

/// A storyboard layer bound to the 2D object model.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Layer2d {
    /// The storyboard layer handle.
    pub layer: usize,
    /// The layer name.
    #[serde(default)]
    pub name: String,
    /// The osu! layer the layer's objects are written to.
    #[serde(default)]
    pub osb_layer: OsbLayer,
    /// The effects attached to this layer (an effect layer applies them
    /// recursively to its sprites, groups and scene objects).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub effects: Vec<crate::effect::Effect>,
}

/// A storyboard layer bound to the 3D object model.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Layer3d {
    /// The storyboard layer handle.
    pub layer: usize,
    /// The layer name.
    #[serde(default)]
    pub name: String,
    /// The osu! layer the layer's objects are written to.
    #[serde(default)]
    pub osb_layer: OsbLayer,
    /// The effects attached to this layer (an effect layer applies them
    /// recursively to its sprites, groups and scene objects).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub effects: Vec<crate::effect::Effect>,
}

/// Look up a 2D object created on a layer by index or name.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer2dObjectRequest {
    /// The layer to search.
    pub layer: Layer2d,
    /// The object index among the layer's objects of the requested kind.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The object name. Objects without a name never match.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// Look up a 3D object created on a layer by index or name.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Layer3dObjectRequest {
    /// The layer to search.
    pub layer: Layer3d,
    /// The object index among the layer's objects of the requested kind.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The object name. Objects without a name never match.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

macro_rules! layer_create_request {
    ($(#[$doc:meta])* $name:ident, $layer:ty, $base:ty) => {
        $(#[$doc])*
        #[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
        #[serde(rename_all = "camelCase")]
        pub struct $name {
            /// The layer the object is created on.
            pub layer: $layer,
            /// The object's creation options.
            #[serde(flatten)]
            pub options: $base,
        }
    };
}

layer_create_request!(
    /// Create a 2D sprite or animation on a layer.
    Layer2dSpriteCreateRequest,
    Layer2d,
    Sprite2dCreateRequest
);
layer_create_request!(
    /// Create a 2D line on a layer.
    Layer2dLineCreateRequest,
    Layer2d,
    Line2dCreateRequest
);
layer_create_request!(
    /// Create a 2D triangle on a layer.
    Layer2dTriangleCreateRequest,
    Layer2d,
    Triangle2dCreateRequest
);
layer_create_request!(
    /// Create a 2D mesh on a layer.
    Layer2dMeshCreateRequest,
    Layer2d,
    Mesh2dCreateRequest
);
layer_create_request!(
    /// Create a 3D sprite or animation on a layer.
    Layer3dSpriteCreateRequest,
    Layer3d,
    Sprite3dCreateRequest
);
layer_create_request!(
    /// Create a 3D line on a layer.
    Layer3dLineCreateRequest,
    Layer3d,
    Line3dCreateRequest
);
layer_create_request!(
    /// Create an extended 3D line (edge/cap sprites) on a layer.
    Layer3dLineExCreateRequest,
    Layer3d,
    Line3dExCreateRequest
);
layer_create_request!(
    /// Create a 3D triangle on a layer.
    Layer3dTriangleCreateRequest,
    Layer3d,
    Triangle3dCreateRequest
);
layer_create_request!(
    /// Create a 3D mesh on a layer.
    Layer3dMeshCreateRequest,
    Layer3d,
    Mesh3dCreateRequest
);
