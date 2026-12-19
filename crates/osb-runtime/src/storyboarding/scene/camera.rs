#[allow(unused_imports)]
use super::*;

/// A 2D camera node: a keyframed view transform mapping world coordinates to
/// screen plus node animation, opacity, tint, timeline and children.
///
/// The view at `time` is `screen = anchor + R(rotation) * (zoom * (world -
/// position))`, so a sprite's resolved transform is the camera view composed with
/// the scene's node transforms (the camera is the root of the scene). Cameras
/// extend nodes: their transform timeline adds to the view channels and child
/// nodes attach to the camera node.
#[derive(Debug, Clone)]
pub struct Camera2d {
    /// A label for debugging.
    pub name: String,
    /// The camera's explicit selection index (largest active index wins).
    pub index: Option<i64>,
    /// The world point that maps to `anchor`.
    pub position: Channel,
    /// Per-axis zoom (a scalar broadcasts).
    pub zoom: Channel,
    /// Rotation in radians.
    pub rotation: Channel,
    /// The screen point the camera position maps to.
    pub anchor: Channel,
    /// Node opacity channel.
    pub opacity: Channel,
    /// Node tint channel.
    pub color: Channel,
    /// The camera node's per-field transform timeline.
    pub timeline: Option<TransformTimeline2d>,
    /// Child nodes attached to the camera node.
    pub children: Vec<Box<dyn Object2d>>,
}

impl Default for Camera2d {
    fn default() -> Self {
        Camera2d::identity()
    }
}

impl Camera2d {
    /// A camera at the origin with unit zoom and no rotation.
    pub fn identity() -> Self {
        Camera2d {
            name: String::new(),
            index: None,
            position: constant_vec2(Vec2::ZERO),
            zoom: constant_vec2(Vec2::ONE),
            rotation: constant_scalar(0.0),
            anchor: constant_vec2(Vec2::ZERO),
            opacity: constant_scalar(1.0),
            color: constant_color(Color4::WHITE),
            timeline: None,
            children: Vec::new(),
        }
    }

    /// The world -> screen view transform at `time`, including the camera node's
    /// timeline contribution.
    pub fn view_at(&self, time: f64) -> Affine2 {
        let base_position = self.position.vec2_at(time).unwrap_or(Vec2::ZERO);
        let base_zoom = self.zoom.vec2_at(time).unwrap_or(Vec2::ONE);
        let base_rotation = self.rotation.scalar_at(time).unwrap_or(0.0);
        let base_anchor = self.anchor.vec2_at(time).unwrap_or(Vec2::ZERO);
        let (position, zoom, rotation, anchor) = match &self.timeline {
            Some(timeline) => (
                base_position + timeline.position_at(time),
                Vec2::new(
                    base_zoom.x * timeline.scale_at(time).x,
                    base_zoom.y * timeline.scale_at(time).y,
                ),
                base_rotation + timeline.rotation_at(time),
                base_anchor + timeline.anchor_at(time),
            ),
            None => (base_position, base_zoom, base_rotation, base_anchor),
        };
        Affine2::translation(anchor)
            .mul(&Affine2::rotation(rotation))
            .mul(&Affine2::scaling(zoom))
            .mul(&Affine2::translation(-position))
    }

    /// The camera's local node opacity at `time`.
    pub fn opacity_at(&self, time: f64) -> f64 {
        let base = self.opacity.scalar_at(time).unwrap_or(1.0);
        match &self.timeline {
            Some(timeline) => base * timeline.opacity_at(time),
            None => base,
        }
    }

    /// The camera's local node tint at `time`.
    pub fn color_at(&self, time: f64) -> Color4 {
        let base = self.color.color_at(time).unwrap_or(Color4::WHITE);
        match &self.timeline {
            Some(timeline) => multiply_color(base, timeline.color_at(time)),
            None => base,
        }
    }

    /// Whether a channel carries an animated command overlapping `time`.
    pub(super) fn channel_active(channel: &Channel, time: Option<f64>) -> bool {
        let keyframes = match channel {
            Channel::Scalar(kv) => kv.len(),
            Channel::Vector2(kv) => kv.len(),
            Channel::Vector3(kv) => kv.len(),
            Channel::Color(kv) => kv.len(),
        };
        if keyframes < 2 {
            return false;
        }
        match (channel.time_range(), time) {
            (Some((start, end)), Some(time)) => time >= start && time <= end,
            (Some(_), None) => true,
            _ => false,
        }
    }

    /// Whether this camera has active commands overlapping `time`.
    pub fn has_active_commands_at(&self, time: Option<f64>) -> bool {
        for channel in [
            &self.position,
            &self.zoom,
            &self.rotation,
            &self.anchor,
            &self.opacity,
            &self.color,
        ] {
            if Self::channel_active(channel, time) {
                return true;
            }
        }
        if let Some(timeline) = &self.timeline {
            if timeline
                .time_range()
                .is_some_and(|(start, end)| match time {
                    Some(time) => time >= start && time <= end,
                    None => true,
                })
            {
                return true;
            }
        }
        self.children.iter().any(|child| {
            child.time_range().is_some_and(|(start, end)| match time {
                Some(time) => time >= start && time <= end,
                None => true,
            })
        })
    }

    /// The camera's occupied `[start, end]` range across its channels/timeline.
    pub fn time_range(&self) -> Option<(f64, f64)> {
        let mut range: Option<(f64, f64)> = None;
        for channel in [
            &self.position,
            &self.zoom,
            &self.rotation,
            &self.anchor,
            &self.opacity,
            &self.color,
        ] {
            if let Some((start, end)) = channel.time_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        if let Some(timeline) = &self.timeline {
            if let Some((start, end)) = timeline.time_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        range
    }
}
