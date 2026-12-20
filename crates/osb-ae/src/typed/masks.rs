//! Masks and Bezier paths.

use super::bytes::{be_f32, be_u32, until_nul};
use super::keys::KeyList;
use super::node::Node;
use super::project::{Layer, PropGroup, PropNode, Property};
use super::values::{read, Tracked};

/// The mask mode (`mkif` byte 4).
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum MaskMode {
    None,
    Add,
    Subtract,
    Intersect,
    Lighten,
    Darken,
    Difference,
    Other(u32),
}

impl MaskMode {
    pub fn from_id(id: u32) -> Self {
        match id {
            0 => Self::None,
            1 => Self::Add,
            2 => Self::Subtract,
            3 => Self::Intersect,
            4 => Self::Lighten,
            5 => Self::Darken,
            6 => Self::Difference,
            other => Self::Other(other),
        }
    }
}

/// A vertex with its absolute control handles.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct PathVertex {
    pub position: [f64; 2],
    pub in_handle: [f64; 2],
    pub out_handle: [f64; 2],
}

impl PathVertex {
    pub fn in_tangent(&self) -> [f64; 2] {
        [
            self.in_handle[0] - self.position[0],
            self.in_handle[1] - self.position[1],
        ]
    }

    pub fn out_tangent(&self) -> [f64; 2] {
        [
            self.out_handle[0] - self.position[0],
            self.out_handle[1] - self.position[1],
        ]
    }
}

/// One path shape (`LIST shap`): bounding box and normalized points.
#[derive(Debug, Clone, PartialEq)]
pub struct ShapePath {
    pub bbox: [f32; 4],
    pub closed_flag: u8,
    pub open: bool,
    pub points: Vec<[f32; 2]>,
}

impl ShapePath {
    pub fn from_chunk<'f, 'a: 'f>(shap: Node<'f, 'a>) -> Option<Self> {
        if !shap.is_list(b"shap") {
            return None;
        }
        let shph = shap.child(b"shph")?.bytes()?;
        let bbox = [
            be_f32(shph, 4)?,
            be_f32(shph, 8)?,
            be_f32(shph, 12)?,
            be_f32(shph, 16)?,
        ];
        let closed_flag = *shph.get(20)?;
        let open = shph.get(3)? & 0x08 != 0;
        let list = KeyList::from_chunk(shap.child_list(b"list")?)?;
        if list.header.record_size != 8 {
            return None;
        }
        let points = list
            .records()
            .map(|record| Some([be_f32(record, 0)?, be_f32(record, 4)?]))
            .collect::<Option<Vec<_>>>()?;
        Some(ShapePath {
            bbox,
            closed_flag,
            open,
            points,
        })
    }

    pub fn vertex_count(&self) -> usize {
        self.points.len() / 3
    }

    /// The vertices expanded by the box and scaled to pixels.
    pub fn vertices(&self, scale: (f64, f64)) -> Vec<PathVertex> {
        let [left, top, right, bottom] = self.bbox.map(f64::from);
        let absolute = |point: Option<&[f32; 2]>| -> [f64; 2] {
            let [u, v] = point.copied().unwrap_or([0.0, 0.0]).map(f64::from);
            [
                (left + u * (right - left)) * scale.0,
                (top + v * (bottom - top)) * scale.1,
            ]
        };
        let count = self.vertex_count();
        let total = count.saturating_mul(3);
        (0..count)
            .map(|index| {
                let base = index.saturating_mul(3);
                PathVertex {
                    position: absolute(self.points.get(base)),
                    out_handle: absolute(self.points.get(base.saturating_add(1))),
                    in_handle: absolute(
                        self.points
                            .get(base.saturating_add(total).saturating_sub(1) % total.max(1)),
                    ),
                }
            })
            .collect()
    }
}

/// One mask of a layer.
#[derive(Debug, Clone, PartialEq)]
pub struct Mask {
    pub name: Option<String>,
    pub mode: Option<MaskMode>,
    pub inverted: Option<bool>,
    pub counter: Option<u32>,
    pub feather: Tracked<[f64; 2]>,
    pub opacity_percent: Tracked<f64>,
    pub expansion: Tracked<f64>,
    pub path_animated: bool,
    pub path_key_seconds: Vec<f64>,
    pub shapes: Vec<ShapePath>,
}

/// One mask with its raw atom group and path records.
#[derive(Debug, Clone)]
pub struct MaskAtom<'f, 'a: 'f> {
    pub mask: Mask,
    pub atom: PropGroup<'f, 'a>,
    pub path: Option<Property<'f, 'a>>,
    pub path_shapes: Vec<Option<ShapePath>>,
}

fn mask_from_atom<'f, 'a: 'f>(atom: &PropGroup<'f, 'a>, mkif: Option<&[u8]>) -> Mask {
    let opacity = read(atom, "ADBE Mask Opacity", [100.0], 100.0);
    let expansion = read(atom, "ADBE Mask Offset", [0.0], 1.0);
    let mut mask = Mask {
        name: atom.user_name(),
        mode: mkif
            .and_then(|bytes| be_u32(bytes, 4))
            .map(MaskMode::from_id),
        inverted: mkif.and_then(|bytes| bytes.first()).map(|byte| *byte != 0),
        counter: mkif.and_then(|bytes| be_u32(bytes, 8)),
        feather: read(atom, "ADBE Mask Feather", [0.0, 0.0], 1.0),
        opacity_percent: Tracked {
            value: opacity.value[0],
            source: opacity.source,
        },
        expansion: Tracked {
            value: expansion.value[0],
            source: expansion.source,
        },
        path_animated: false,
        path_key_seconds: Vec::new(),
        shapes: Vec::new(),
    };
    if let Some(PropNode::Other(oms)) = atom.get("ADBE Mask Shape") {
        if let Some(property) = oms.child_list(b"tdbs").and_then(Property::from_chunk) {
            mask.path_animated = property.is_animated();
            if let (Some(keys), Some(scale)) = (property.keys(), property.time_scale()) {
                mask.path_key_seconds = keys
                    .keyframes()
                    .filter_map(|key| key.seconds(scale))
                    .collect();
            }
        }
        if let Some(omks) = oms.child_list(b"omks") {
            mask.shapes = omks
                .children()
                .filter(|child| child.is_list(b"shap"))
                .filter_map(ShapePath::from_chunk)
                .collect();
        }
    }
    mask
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    pub fn masks(&self) -> Vec<Mask> {
        self.mask_atoms()
            .into_iter()
            .map(|atom| atom.mask)
            .collect()
    }

    pub fn mask_atoms(&self) -> Vec<MaskAtom<'f, 'a>> {
        let Some(root) = self.properties() else {
            return Vec::new();
        };
        let Some(PropNode::Group(parade)) = root.get("ADBE Mask Parade") else {
            return Vec::new();
        };
        let mut masks = Vec::new();
        let mut name: Option<&[u8]> = None;
        let mut mkif: Option<&[u8]> = None;
        for child in parade.chunk().children() {
            if child.is(b"tdmn") {
                name = child.bytes();
            } else if child.is(b"mkif") {
                mkif = child.bytes();
            } else if child.id() == *b"LIST" {
                let is_atom = name
                    .take()
                    .is_some_and(|bytes| until_nul(bytes) == b"ADBE Mask Atom");
                if !is_atom {
                    continue;
                }
                let Some(atom) = PropGroup::from_chunk(child) else {
                    continue;
                };
                let mask = mask_from_atom(&atom, mkif.take());
                let mut path = None;
                let mut path_shapes = Vec::new();
                if let Some(PropNode::Other(oms)) = atom.get("ADBE Mask Shape") {
                    path = oms.child_list(b"tdbs").and_then(Property::from_chunk);
                    if let Some(omks) = oms.child_list(b"omks") {
                        path_shapes = omks
                            .children()
                            .filter(|node| node.is_list(b"shap"))
                            .map(ShapePath::from_chunk)
                            .collect();
                    }
                }
                masks.push(MaskAtom {
                    mask,
                    atom,
                    path,
                    path_shapes,
                });
            }
        }
        masks
    }
}
