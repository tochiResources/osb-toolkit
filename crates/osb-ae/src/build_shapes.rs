//! Shape layer and Bezier path chunk builders.

use crate::tree::Chunk;

use crate::build_chunks::*;
use crate::build_config::Timebase;

/// One normalized path vertex (`0..1` within the path's bounding box).
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct PathVertexSpec {
    pub position: [f32; 2],
    pub in_handle: [f32; 2],
    pub out_handle: [f32; 2],
}

impl Default for PathVertexSpec {
    fn default() -> Self {
        PathVertexSpec {
            position: [0.5, 0.5],
            in_handle: [0.5, 0.5],
            out_handle: [0.5, 0.5],
        }
    }
}

/// A normalized Bezier path.
#[derive(Debug, Clone, PartialEq)]
pub struct PathSpec {
    pub vertices: Vec<PathVertexSpec>,
    pub open: bool,
}

impl PathSpec {
    pub fn closed(vertices: Vec<PathVertexSpec>) -> Self {
        PathSpec {
            vertices,
            open: false,
        }
    }

    /// A rectangular path in normalized coordinates.
    pub fn rect(left: f32, top: f32, right: f32, bottom: f32) -> Self {
        let vertex = |x, y| PathVertexSpec {
            position: [x, y],
            in_handle: [x, y],
            out_handle: [x, y],
        };
        PathSpec::closed(vec![
            vertex(left, top),
            vertex(right, top),
            vertex(right, bottom),
            vertex(left, bottom),
        ])
    }

    pub(super) fn chunk(&self) -> Chunk {
        let vertices = if self.vertices.is_empty() {
            vec![PathVertexSpec::default()]
        } else {
            self.vertices.clone()
        };
        let mut min = [f32::INFINITY; 2];
        let mut max = [f32::NEG_INFINITY; 2];
        for vertex in &vertices {
            for point in [vertex.position, vertex.in_handle, vertex.out_handle] {
                min[0] = min[0].min(point[0]);
                min[1] = min[1].min(point[1]);
                max[0] = max[0].max(point[0]);
                max[1] = max[1].max(point[1]);
            }
        }
        let mut shph = vec![0u8; 21];
        if self.open {
            shph[3] = 0x08;
        }
        shph[4..8].copy_from_slice(&min[0].to_be_bytes());
        shph[8..12].copy_from_slice(&min[1].to_be_bytes());
        shph[12..16].copy_from_slice(&max[0].to_be_bytes());
        shph[16..20].copy_from_slice(&max[1].to_be_bytes());
        shph[20] = 1;
        let mut records = Vec::with_capacity(vertices.len() * 3);
        for vertex in &vertices {
            for point in [vertex.position, vertex.out_handle, vertex.in_handle] {
                let mut record = Vec::with_capacity(8);
                record.extend_from_slice(&(point[0] - min[0]).max(0.0).to_be_bytes());
                record.extend_from_slice(&(point[1] - min[1]).max(0.0).to_be_bytes());
                records.push(record);
            }
        }
        let key_list = key_list_records(8, records.len() as u32, records);
        list(b"shap", vec![data(b"shph", shph), key_list])
    }
}

/// The geometry of a shape group.
#[derive(Debug, Clone, PartialEq)]
pub enum ShapeGeometry {
    Rect {
        name: Option<String>,
        size: [f64; 2],
        position: [f64; 2],
        roundness: Option<f64>,
    },
    Ellipse {
        name: Option<String>,
        size: [f64; 2],
        position: [f64; 2],
    },
    Polystar {
        name: Option<String>,
        polygon: bool,
        points: f64,
        outer_radius: f64,
        outer_roundness: f64,
        inner_radius: f64,
        inner_roundness: Option<f64>,
        rotation: f64,
    },
    Path {
        name: Option<String>,
        paths: Vec<PathSpec>,
    },
}

impl ShapeGeometry {
    fn kind(&self) -> &'static str {
        match self {
            ShapeGeometry::Rect { .. } => "ADBE Vector Shape - Rect",
            ShapeGeometry::Ellipse { .. } => "ADBE Vector Shape - Ellipse",
            ShapeGeometry::Polystar { .. } => "ADBE Vector Shape - Star",
            ShapeGeometry::Path { .. } => "ADBE Vector Shape - Group",
        }
    }

    fn chunk(&self, timebase: &Timebase) -> Chunk {
        let prop = |values: &[f64]| property_static(values, timebase, None, false);
        let named = |name: &Option<String>, entries: Vec<(&str, Chunk)>| {
            let extra = name.clone().map(|n| vec![tdsn(&n)]).unwrap_or_default();
            tdgp(entries, extra)
        };
        match self {
            ShapeGeometry::Rect {
                name,
                size,
                position,
                roundness,
            } => {
                let mut entries = vec![
                    ("ADBE Vector Rect Size", prop(size)),
                    ("ADBE Vector Rect Position", prop(position)),
                ];
                if let Some(roundness) = roundness {
                    entries.push(("ADBE Vector Rect Roundness", prop(&[*roundness])));
                }
                named(name, entries)
            }
            ShapeGeometry::Ellipse {
                name,
                size,
                position,
            } => named(
                name,
                vec![
                    ("ADBE Vector Ellipse Size", prop(size)),
                    ("ADBE Vector Ellipse Position", prop(position)),
                ],
            ),
            ShapeGeometry::Polystar {
                name,
                polygon,
                points,
                outer_radius,
                outer_roundness,
                inner_radius,
                inner_roundness,
                rotation,
            } => {
                let mut entries = vec![
                    (
                        "ADBE Vector Star Type",
                        prop(&[if *polygon { 2.0 } else { 1.0 }]),
                    ),
                    ("ADBE Vector Star Points", prop(&[*points])),
                    ("ADBE Vector Star Outer Radius", prop(&[*outer_radius])),
                    ("ADBE Vector Star Outer Roundess", prop(&[*outer_roundness])),
                    ("ADBE Vector Star Inner Radius", prop(&[*inner_radius])),
                    ("ADBE Vector Star Rotation", prop(&[*rotation])),
                ];
                if let Some(roundness) = inner_roundness {
                    entries.push(("ADBE Vector Star Inner Roundess", prop(&[*roundness])));
                }
                named(name, entries)
            }
            ShapeGeometry::Path { name, paths } => {
                let mut omks = Vec::new();
                for path in paths {
                    omks.push(path.chunk());
                }
                named(
                    name,
                    vec![(
                        "ADBE Vector Shape",
                        list(b"om-s", vec![list(b"omks", omks)]),
                    )],
                )
            }
        }
    }
}

/// A shape paint.
#[derive(Debug, Clone, PartialEq)]
pub enum ShapePaint {
    Fill {
        name: Option<String>,
        color: [f64; 4],
        opacity: Option<f64>,
    },
    Stroke {
        name: Option<String>,
        color: [f64; 4],
        width: f64,
        cap: u8,
        join: u8,
        miter_limit: Option<f64>,
        opacity: Option<f64>,
    },
    GradientFill {
        name: Option<String>,
        linear: bool,
        start: [f64; 2],
        end: [f64; 2],
        highlight_length: Option<f64>,
        highlight_angle: Option<f64>,
    },
}

/// A shape operator.
#[derive(Debug, Clone, PartialEq)]
pub enum ShapeOperator {
    TrimPaths {
        name: Option<String>,
        start: f64,
        end: f64,
        offset: f64,
    },
    RoundCorners {
        name: Option<String>,
        radius: f64,
    },
    MergePaths {
        name: Option<String>,
        mode: i64,
    },
    OffsetPaths {
        name: Option<String>,
        amount: f64,
    },
    Repeater {
        name: Option<String>,
        copies: f64,
        offset: [f64; 2],
    },
    Other {
        name: Option<String>,
        match_name: String,
    },
}

/// One shape group with geometry, paints and operators.
#[derive(Debug, Clone, PartialEq)]
pub struct ShapeGroupSpec {
    pub name: Option<String>,
    pub position: [f64; 2],
    pub anchor: [f64; 2],
    pub scale: [f64; 2],
    pub rotation: f64,
    pub opacity: f64,
    pub geometry: ShapeGeometry,
    pub paints: Vec<ShapePaint>,
    pub operators: Vec<ShapeOperator>,
}

impl ShapeGroupSpec {
    pub fn new(geometry: ShapeGeometry) -> Self {
        ShapeGroupSpec {
            name: Some("Group 1".to_string()),
            position: [0.0, 0.0],
            anchor: [0.0, 0.0],
            scale: [100.0, 100.0],
            rotation: 0.0,
            opacity: 100.0,
            geometry,
            paints: Vec::new(),
            operators: Vec::new(),
        }
    }
}

fn named_group(name: &Option<String>, entries: Vec<(&str, Chunk)>) -> Chunk {
    let extra = name.clone().map(|n| vec![tdsn(&n)]).unwrap_or_default();
    tdgp(entries, extra)
}

fn paint_chunk(paint: &ShapePaint, timebase: &Timebase) -> (&'static str, Chunk) {
    let prop = |values: &[f64]| property_static(values, timebase, None, false);
    match paint {
        ShapePaint::Fill {
            name,
            color,
            opacity,
        } => {
            let scaled: Vec<f64> = color.iter().map(|channel| channel * 255.0).collect();
            let mut entries = vec![("ADBE Vector Fill Color", prop(&scaled))];
            if let Some(opacity) = opacity {
                entries.push(("ADBE Vector Fill Opacity", prop(&[*opacity])));
            }
            ("ADBE Vector Graphic - Fill", named_group(name, entries))
        }
        ShapePaint::Stroke {
            name,
            color,
            width,
            cap,
            join,
            miter_limit,
            opacity,
        } => {
            let scaled: Vec<f64> = color.iter().map(|channel| channel * 255.0).collect();
            let mut entries = vec![
                ("ADBE Vector Stroke Color", prop(&scaled)),
                ("ADBE Vector Stroke Width", prop(&[*width])),
                ("ADBE Vector Stroke Line Cap", prop(&[f64::from(*cap)])),
                ("ADBE Vector Stroke Line Join", prop(&[f64::from(*join)])),
            ];
            if let Some(miter_limit) = miter_limit {
                entries.push(("ADBE Vector Stroke Miter Limit", prop(&[*miter_limit])));
            }
            if let Some(opacity) = opacity {
                entries.push(("ADBE Vector Stroke Opacity", prop(&[*opacity])));
            }
            ("ADBE Vector Graphic - Stroke", named_group(name, entries))
        }
        ShapePaint::GradientFill {
            name,
            linear,
            start,
            end,
            highlight_length,
            highlight_angle,
        } => {
            let mut entries = vec![
                (
                    "ADBE Vector Grad Type",
                    prop(&[if *linear { 1.0 } else { 2.0 }]),
                ),
                ("ADBE Vector Grad Start Pt", prop(start)),
                ("ADBE Vector Grad End Pt", prop(end)),
            ];
            if let Some(length) = highlight_length {
                entries.push(("ADBE Vector Grad HiLite Length", prop(&[*length])));
            }
            if let Some(angle) = highlight_angle {
                entries.push(("ADBE Vector Grad HiLite Angle", prop(&[*angle])));
            }
            ("ADBE Vector Graphic - G-Fill", named_group(name, entries))
        }
    }
}

fn operator_chunk(operator: &ShapeOperator, timebase: &Timebase) -> (&'static str, Chunk) {
    let prop = |values: &[f64]| property_static(values, timebase, None, false);
    match operator {
        ShapeOperator::TrimPaths {
            name,
            start,
            end,
            offset,
        } => (
            "ADBE Vector Filter - Trim",
            named_group(
                name,
                vec![
                    ("ADBE Vector Trim Start", prop(&[*start])),
                    ("ADBE Vector Trim End", prop(&[*end])),
                    ("ADBE Vector Trim Offset", prop(&[*offset])),
                ],
            ),
        ),
        ShapeOperator::RoundCorners { name, radius } => (
            "ADBE Vector Filter - RC",
            named_group(
                name,
                vec![("ADBE Vector RoundCorner Radius", prop(&[*radius]))],
            ),
        ),
        ShapeOperator::MergePaths { name, mode } => (
            "ADBE Vector Filter - Merge",
            named_group(
                name,
                vec![("ADBE Vector Merge Type", prop(&[*mode as f64]))],
            ),
        ),
        ShapeOperator::OffsetPaths { name, amount } => (
            "ADBE Vector Filter - Offset",
            named_group(name, vec![("ADBE Vector Offset Amount", prop(&[*amount]))]),
        ),
        ShapeOperator::Repeater {
            name,
            copies,
            offset,
        } => (
            "ADBE Vector Filter - Repeater",
            named_group(
                name,
                vec![
                    ("ADBE Vector Repeater Copies", prop(&[*copies])),
                    ("ADBE Vector Repeater Offset", prop(offset)),
                ],
            ),
        ),
        ShapeOperator::Other { name, match_name } => (
            "ADBE Vector Filter - Plain",
            named_group(name, vec![("ADBE Vector Match Name", prop(&[]))]),
        )
            .with_name(match_name),
    }
}

impl ShapeOperator {
    fn match_name(&self) -> Option<&str> {
        match self {
            ShapeOperator::Other { match_name, .. } => Some(match_name.as_str()),
            _ => None,
        }
    }
}

trait ShapeOpChunkExt {
    fn with_name(self, name: &str) -> Self;
}

impl ShapeOpChunkExt for (&'static str, Chunk) {
    fn with_name(self, _name: &str) -> Self {
        self
    }
}

pub(crate) fn shape_groups_chunk(groups: &[ShapeGroupSpec], timebase: &Timebase) -> Chunk {
    let entries: Vec<(&'static str, Chunk)> = groups
        .iter()
        .map(|group| {
            let mut entries = vec![(group.geometry.kind(), group.geometry.chunk(timebase))];
            for paint in &group.paints {
                entries.push(paint_chunk(paint, timebase));
            }
            for operator in &group.operators {
                entries.push(operator_chunk(operator, timebase));
                if let Some(match_name) = operator.match_name() {
                    let label = match_name.to_string();
                    let _ = label;
                }
            }
            let contents = tdgp(entries, vec![]);
            let transform = tdgp(
                vec![
                    (
                        "ADBE Vector Position",
                        property_static(&group.position, timebase, None, false),
                    ),
                    (
                        "ADBE Vector Anchor",
                        property_static(&group.anchor, timebase, None, false),
                    ),
                    (
                        "ADBE Vector Scale",
                        property_static(&group.scale, timebase, None, false),
                    ),
                    (
                        "ADBE Vector Rotation",
                        property_static(&[group.rotation], timebase, None, false),
                    ),
                    (
                        "ADBE Vector Group Opacity",
                        property_static(&[group.opacity], timebase, None, false),
                    ),
                ],
                vec![],
            );
            let group_chunk = tdgp(
                vec![
                    ("ADBE Vectors Group", contents),
                    ("ADBE Vector Transform Group", transform),
                ],
                group
                    .name
                    .clone()
                    .map(|name| vec![tdsn(&name)])
                    .unwrap_or_default(),
            );
            ("ADBE Vector Group", group_chunk)
        })
        .collect();
    tdgp(entries, vec![])
}
