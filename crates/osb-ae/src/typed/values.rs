//! Static transform values, "absent = default" rules, orientation and time remap.

use super::bytes::be_f64;
use super::keys::Interpolation;
use super::project::{Layer, PropGroup, PropNode};

/// Where a tracked value came from.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum ValueSource {
    Default,
    Stored,
    Keyframed,
    Unreadable,
}

/// A value and where it came from.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct Tracked<T> {
    pub value: T,
    pub source: ValueSource,
}

/// The five basic transform properties of an AV layer, in After Effects units.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct Transform {
    /// Pixels `[x, y, z]`.
    pub position: Tracked<[f64; 3]>,
    /// Fraction of source size for x/y, pixels for z.
    pub anchor_fraction: Tracked<[f64; 3]>,
    /// Percent `[x, y, z]`.
    pub scale_percent: Tracked<[f64; 3]>,
    /// Rotation in degrees.
    pub rotation_degrees: Tracked<f64>,
    /// Opacity in percent.
    pub opacity_percent: Tracked<f64>,
}

impl Transform {
    pub fn anchor_px(&self, width: f64, height: f64) -> [f64; 3] {
        let [x, y, z] = self.anchor_fraction.value;
        [x * width, y * height, z]
    }

    pub fn text_anchor_px(&self) -> [f64; 3] {
        match self.anchor_fraction.source {
            ValueSource::Stored | ValueSource::Keyframed => self.anchor_fraction.value,
            _ => [0.0; 3],
        }
    }
}

pub(crate) fn read<'f, 'a: 'f, const N: usize>(
    group: &PropGroup<'f, 'a>,
    name: &str,
    default: [f64; N],
    scale: f64,
) -> Tracked<[f64; N]> {
    let unreadable = Tracked {
        value: default,
        source: ValueSource::Unreadable,
    };
    let property = match group.get(name) {
        None => {
            return Tracked {
                value: default,
                source: ValueSource::Default,
            }
        }
        Some(PropNode::Property(property)) => property,
        Some(_) => return unreadable,
    };
    let (values, source) = if property.is_animated() {
        (property.first_key_value(), ValueSource::Keyframed)
    } else {
        (property.static_value(), ValueSource::Stored)
    };
    let Some(values) = values else {
        return unreadable;
    };
    if values.len() < N {
        return unreadable;
    }
    let mut out = default;
    for (slot, value) in out.iter_mut().zip(&values) {
        *slot = *value * scale;
    }
    Tracked { value: out, source }
}

pub(crate) fn read_opt<'f, 'a: 'f, const N: usize>(
    group: &PropGroup<'f, 'a>,
    name: &str,
    scale: f64,
) -> Option<Tracked<[f64; N]>> {
    let tracked = read(group, name, [0.0; N], scale);
    matches!(tracked.source, ValueSource::Stored | ValueSource::Keyframed).then_some(tracked)
}

/// One key of a layer's Time Remapping property.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct TimeRemapKey {
    pub time_units: i32,
    pub time_seconds: Option<f64>,
    pub value_seconds: f64,
}

/// The state of a layer's Time Remapping property.
#[derive(Debug, Clone, PartialEq)]
pub struct TimeRemap {
    pub enabled: bool,
    pub keys: Vec<TimeRemapKey>,
}

/// The Orientation of a 3D layer.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct Orientation {
    pub degrees: [f64; 3],
    pub animated: bool,
    pub has_expression: bool,
}

/// A keyframe of a keyed Orientation.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct OrientationKey {
    pub time_units: i32,
    pub interpolation_in: Interpolation,
    pub interpolation_out: Interpolation,
    pub degrees: [f64; 3],
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    /// The transform of a layer in a composition of this size.
    pub fn transform(&self, comp_width: u32, comp_height: u32) -> Option<Transform> {
        let Some(PropNode::Group(group)) = self.properties()?.get("ADBE Transform Group") else {
            return None;
        };
        let centre = [
            f64::from(comp_width) / 2.0,
            f64::from(comp_height) / 2.0,
            0.0,
        ];
        let rotation = read(&group, "ADBE Rotate Z", [0.0], 1.0);
        let opacity = read(&group, "ADBE Opacity", [100.0], 100.0);
        Some(Transform {
            position: read(&group, "ADBE Position", centre, 1.0),
            anchor_fraction: read(&group, "ADBE Anchor Point", [0.5, 0.5, 0.0], 1.0),
            scale_percent: read(&group, "ADBE Scale", [100.0, 100.0, 100.0], 100.0),
            rotation_degrees: Tracked {
                value: rotation.value[0],
                source: rotation.source,
            },
            opacity_percent: Tracked {
                value: opacity.value[0],
                source: opacity.source,
            },
        })
    }

    pub fn time_remap(&self) -> Option<TimeRemap> {
        let Some(PropNode::Property(property)) = self.properties()?.get("ADBE Time Remapping")
        else {
            return None;
        };
        let scale = property.time_scale().unwrap_or(0);
        let keys = match property.keys() {
            Some(list) => list
                .keyframes()
                .filter_map(|key| {
                    Some(TimeRemapKey {
                        time_units: key.time_units()?,
                        time_seconds: key.seconds(scale),
                        value_seconds: key.scalar_value()?,
                    })
                })
                .collect(),
            None => Vec::new(),
        };
        Some(TimeRemap {
            enabled: property.is_animated(),
            keys,
        })
    }

    pub fn orientation(&self) -> Option<Orientation> {
        let Some(PropNode::Group(group)) = self.properties()?.get("ADBE Transform Group") else {
            return None;
        };
        let Some(PropNode::Other(otst)) = group.get("ADBE Orientation") else {
            return None;
        };
        if !otst.is_list(b"otst") {
            return None;
        }
        let property = otst
            .child_list(b"tdbs")
            .and_then(super::project::Property::from_chunk);
        let otda = otst.child_list(b"otky")?.child(b"otda")?.bytes()?;
        let mut degrees = [0.0; 3];
        for (index, slot) in degrees.iter_mut().enumerate() {
            *slot = be_f64(otda, index * 8)?;
        }
        Some(Orientation {
            degrees,
            animated: property.as_ref().is_some_and(|p| p.is_animated()),
            has_expression: property.as_ref().is_some_and(|p| p.expression().is_some()),
        })
    }

    pub fn orientation_time_scale(&self) -> Option<u32> {
        let Some(PropNode::Group(group)) = self
            .properties()
            .and_then(|p| p.get("ADBE Transform Group"))
        else {
            return None;
        };
        let Some(PropNode::Other(otst)) = group.get("ADBE Orientation") else {
            return None;
        };
        otst.child_list(b"tdbs")
            .and_then(super::project::Property::from_chunk)
            .and_then(|p| p.time_scale())
    }

    pub fn orientation_keys(&self) -> Vec<OrientationKey> {
        let Some(PropNode::Group(group)) = self
            .properties()
            .and_then(|p| p.get("ADBE Transform Group"))
        else {
            return Vec::new();
        };
        let Some(PropNode::Other(otst)) = group.get("ADBE Orientation") else {
            return Vec::new();
        };
        let Some(list) = otst
            .child_list(b"tdbs")
            .and_then(super::project::Property::from_chunk)
            .and_then(|p| p.keys())
        else {
            return Vec::new();
        };
        let values: Vec<Option<[f64; 3]>> = otst
            .child_list(b"otky")
            .map(|otky| {
                otky.children()
                    .filter(|child| child.is(b"otda"))
                    .map(|child| {
                        let bytes = child.bytes()?;
                        Some([be_f64(bytes, 0)?, be_f64(bytes, 8)?, be_f64(bytes, 16)?])
                    })
                    .collect()
            })
            .unwrap_or_default();
        let keys: Vec<_> = list.keyframes().collect();
        if keys.len() != values.len() {
            return Vec::new();
        }
        keys.iter()
            .zip(values)
            .filter_map(|(key, value)| {
                Some(OrientationKey {
                    time_units: key.time_units()?,
                    interpolation_in: key.interpolation_in()?,
                    interpolation_out: key.interpolation_out()?,
                    degrees: value?,
                })
            })
            .collect()
    }
}
