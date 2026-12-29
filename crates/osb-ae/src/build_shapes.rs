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
        let mut shph = vec![0u8; 24];
        shph[0..3].copy_from_slice(&[0xb3, 0xde, 0x02]);
        shph[3] = 1 | if self.open { 0x08 } else { 0 };
        shph[4..8].copy_from_slice(&min[0].to_be_bytes());
        shph[8..12].copy_from_slice(&min[1].to_be_bytes());
        shph[12..16].copy_from_slice(&max[0].to_be_bytes());
        shph[16..20].copy_from_slice(&max[1].to_be_bytes());
        shph[20..24].copy_from_slice(&[1, 0, 0, 0]);
        let span_x = (max[0] - min[0]).max(f32::EPSILON);
        let span_y = (max[1] - min[1]).max(f32::EPSILON);
        let verts = vertices.len() as u32;
        let mut records = Vec::with_capacity(vertices.len() * 3);
        for vertex in &vertices {
            for point in [vertex.position, vertex.out_handle, vertex.in_handle] {
                let mut record = Vec::with_capacity(8);
                let ux = (point[0] - min[0]) / span_x;
                let uy = (point[1] - min[1]) / span_y;
                record.extend_from_slice(&ux.max(0.0).to_be_bytes());
                record.extend_from_slice(&uy.max(0.0).to_be_bytes());
                records.push(record);
            }
        }
        let mut lhd3 = vec![0u8; 52];
        lhd3[0..8].copy_from_slice(&[0x00, 0xd0, 0x0b, 0xee, 0, 0, 0, 0]);
        lhd3[8..12].copy_from_slice(&(verts * 3).to_be_bytes());
        lhd3[12..16].copy_from_slice(&verts.to_be_bytes());
        lhd3[16..20].copy_from_slice(&8u32.to_be_bytes());
        lhd3[23] = 4;
        lhd3[24..28].copy_from_slice(&1u32.to_be_bytes());
        lhd3[28..32].copy_from_slice(&(verts * 4).to_be_bytes());
        let record_data: Vec<u8> = records.into_iter().flatten().collect();
        list(
            b"shap",
            vec![
                data(b"shph", shph),
                list(
                    b"list",
                    vec![data(b"lhd3", lhd3), data(b"ldat", record_data)],
                ),
                data(b"omtn", Vec::new()),
            ],
        )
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
        let named_prop = |name: &str, values: &[f64]| {
            property_static_kind(Some(name), values, timebase, None, PropKind::Scalar)
        };
        let spatial = |name: &str, values: &[f64]| {
            property_static_kind(Some(name), values, timebase, None, PropKind::LegacySpatial)
        };
        let named = |name: &Option<String>, entries: Vec<(&str, Chunk)>| {
            tdgp_named(name.as_deref(), entries, vec![])
        };
        match self {
            ShapeGeometry::Rect {
                name,
                size,
                position,
                roundness,
            } => {
                let mut entries = vec![
                    (
                        "ADBE Vector Rect Size",
                        named_prop("ADBE Vector Rect Size", size),
                    ),
                    (
                        "ADBE Vector Rect Position",
                        spatial("ADBE Vector Rect Position", position),
                    ),
                ];
                if let Some(roundness) = roundness {
                    entries.push((
                        "ADBE Vector Rect Roundness",
                        named_prop("ADBE Vector Rect Roundness", &[*roundness]),
                    ));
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
                    (
                        "ADBE Vector Ellipse Size",
                        named_prop("ADBE Vector Ellipse Size", size),
                    ),
                    (
                        "ADBE Vector Ellipse Position",
                        spatial("ADBE Vector Ellipse Position", position),
                    ),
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
    tdgp_named(name.as_deref(), entries, vec![])
}

fn paint_chunk(paint: &ShapePaint, timebase: &Timebase) -> (&'static str, Chunk) {
    let prop = |values: &[f64]| property_static(values, timebase, None, false);
    let named_prop = |name: &str, values: &[f64]| {
        property_static_kind(Some(name), values, timebase, None, PropKind::Scalar)
    };
    let named_color = |name: &str, values: &[f64]| {
        property_static_kind(Some(name), values, timebase, None, PropKind::Color)
    };
    let vector_spatial = |name: &str, values: &[f64]| {
        property_static_kind(Some(name), values, timebase, None, PropKind::VectorSpatial)
    };
    match paint {
        ShapePaint::Fill {
            name,
            color,
            opacity,
        } => {
            let scaled: Vec<f64> = color.iter().map(|channel| channel * 255.0).collect();
            let mut entries = vec![(
                "ADBE Vector Fill Color",
                named_color("ADBE Vector Fill Color", &scaled),
            )];
            if let Some(opacity) = opacity {
                entries.push((
                    "ADBE Vector Fill Opacity",
                    named_prop("ADBE Vector Fill Opacity", &[*opacity]),
                ));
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
                (
                    "ADBE Vector Stroke Color",
                    named_color("ADBE Vector Stroke Color", &scaled),
                ),
                (
                    "ADBE Vector Stroke Width",
                    named_prop("ADBE Vector Stroke Width", &[*width]),
                ),
                ("ADBE Vector Stroke Line Cap", prop(&[f64::from(*cap)])),
                ("ADBE Vector Stroke Line Join", prop(&[f64::from(*join)])),
            ];
            if let Some(miter_limit) = miter_limit {
                entries.push((
                    "ADBE Vector Stroke Miter Limit",
                    named_prop("ADBE Vector Stroke Miter Limit", &[*miter_limit]),
                ));
            }
            if let Some(opacity) = opacity {
                entries.push((
                    "ADBE Vector Stroke Opacity",
                    named_prop("ADBE Vector Stroke Opacity", &[*opacity]),
                ));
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
                (
                    "ADBE Vector Grad Start Pt",
                    vector_spatial("ADBE Vector Grad Start Pt", start),
                ),
                (
                    "ADBE Vector Grad End Pt",
                    vector_spatial("ADBE Vector Grad End Pt", end),
                ),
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
    let named_prop = |name: &str, values: &[f64]| {
        property_static_kind(Some(name), values, timebase, None, PropKind::Scalar)
    };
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
                    (
                        "ADBE Vector Trim Start",
                        named_prop("ADBE Vector Trim Start", &[*start]),
                    ),
                    (
                        "ADBE Vector Trim End",
                        named_prop("ADBE Vector Trim End", &[*end]),
                    ),
                    ("ADBE Vector Trim Offset", prop(&[*offset])),
                ],
            ),
        ),
        ShapeOperator::RoundCorners { name, radius } => (
            "ADBE Vector Filter - RC",
            named_group(
                name,
                vec![(
                    "ADBE Vector RoundCorner Radius",
                    named_prop("ADBE Vector RoundCorner Radius", &[*radius]),
                )],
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
            named_group(
                name,
                vec![(
                    "ADBE Vector Offset Amount",
                    named_prop("ADBE Vector Offset Amount", &[*amount]),
                )],
            ),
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
                    (
                        "ADBE Vector Repeater Copies",
                        named_prop("ADBE Vector Repeater Copies", &[*copies]),
                    ),
                    (
                        "ADBE Vector Repeater Offset",
                        named_prop("ADBE Vector Repeater Offset", &[offset[0]]),
                    ),
                    ("ADBE Vector Repeater Transform", tdgp(vec![], vec![])),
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
    let named_prop = |name: &str, values: &[f64]| {
        property_static_kind(Some(name), values, timebase, None, PropKind::Scalar)
    };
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
            let contents = list(b"tdgp", {
                let mut v = vec![data(b"tdsb", vec![0, 0, 0x04, 1]), tdsn("-_0_/-")];
                for (name, node) in entries {
                    v.push(tdmn(name));
                    v.push(node);
                }
                v.push(tdmn("ADBE Group End"));
                v
            });
            let transform = tdgp(
                vec![
                    (
                        "ADBE Vector Anchor",
                        property_static_kind(
                            Some("ADBE Vector Anchor"),
                            &group.anchor,
                            timebase,
                            None,
                            PropKind::VectorSpatial,
                        ),
                    ),
                    (
                        "ADBE Vector Position",
                        property_static_kind(
                            Some("ADBE Vector Position"),
                            &group.position,
                            timebase,
                            None,
                            PropKind::VectorSpatial,
                        ),
                    ),
                    (
                        "ADBE Vector Scale",
                        property_static_kind(
                            Some("ADBE Vector Scale"),
                            &group.scale,
                            timebase,
                            None,
                            PropKind::Scalar,
                        ),
                    ),
                    (
                        "ADBE Vector Rotation",
                        property_static(&[group.rotation], timebase, None, false),
                    ),
                    (
                        "ADBE Vector Group Opacity",
                        named_prop("ADBE Vector Group Opacity", &[group.opacity]),
                    ),
                ],
                vec![],
            );
            let materials = list(
                b"tdgp",
                vec![
                    data(b"tdsb", vec![0, 0, 0, 3]),
                    tdsn("-_0_/-"),
                    tdmn("ADBE Group End"),
                ],
            );
            let group_chunk = tdgp_named(
                group.name.as_deref(),
                vec![
                    ("ADBE Vectors Group", contents),
                    ("ADBE Vector Transform Group", transform),
                    ("ADBE Vector Materials Group", materials),
                ],
                vec![],
            );
            ("ADBE Vector Group", group_chunk)
        })
        .collect();
    tdgp(entries, vec![])
}
