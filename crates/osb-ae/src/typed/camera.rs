//! Cameras and lights.

use super::project::{Layer, PropNode};

/// The stored Position of a camera or light layer.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct CameraPosition {
    pub stored: [f64; 3],
    pub auto_state: bool,
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    pub fn camera_position(&self) -> Option<CameraPosition> {
        let Some(PropNode::Group(transform)) = self.properties()?.get("ADBE Transform Group")
        else {
            return None;
        };
        let Some(PropNode::Property(position)) = transform.get("ADBE Position") else {
            return None;
        };
        let values = position.static_value()?;
        let stored = *values.as_slice().first_chunk::<3>()?;
        let header = position.header()?;
        let derived = header.get(76) == Some(&1)
            && header.get(77) == Some(&1)
            && position.expression().is_none();
        Some(CameraPosition {
            stored,
            auto_state: derived,
        })
    }
}

/// Camera zoom used when `ADBE Camera Zoom` is absent.
pub const DEFAULT_CAMERA_ZOOM: f64 = 2_666.666_666_666_666_5;
