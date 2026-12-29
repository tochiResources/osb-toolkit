//! Shape layers: groups, geometry, fills, strokes and operators.

use super::masks::ShapePath;
use super::project::{Layer, PropGroup, PropNode};
use super::values::{read, read_opt, Tracked, ValueSource};

/// Line cap of a stroke.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum StrokeCap {
    Butt,
    Round,
    Other(i64),
}

/// Line join of a stroke.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum StrokeJoin {
    Miter,
    Round,
    Other(i64),
}

/// A stroke item.
#[derive(Debug, Clone, PartialEq)]
pub struct Stroke {
    pub color: Option<Tracked<[f64; 4]>>,
    pub width: Option<Tracked<f64>>,
    pub cap: Tracked<StrokeCap>,
    pub join: Tracked<StrokeJoin>,
    pub miter_limit: Option<Tracked<f64>>,
    pub opacity: Option<Tracked<f64>>,
    /// First dash length, when a dash group is present.
    pub dash_spacing: Option<Tracked<f64>>,
    /// First gap length, when a dash group is present.
    pub dash_gap: Option<Tracked<f64>>,
    /// Dash phase offset.
    pub dash_offset: Option<Tracked<f64>>,
}

/// A gradient type.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum GradientType {
    Linear,
    Radial,
    Other(i64),
}

/// A polystar type.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum PolystarType {
    Star,
    Polygon,
    Other(i64),
}

/// An item of a shape group's contents.
#[derive(Debug, Clone, PartialEq)]
pub enum ShapeItem {
    Rect {
        name: Option<String>,
        size: Option<Tracked<[f64; 2]>>,
        position: Tracked<[f64; 2]>,
        roundness: Option<Tracked<f64>>,
    },
    Ellipse {
        name: Option<String>,
        size: Option<Tracked<[f64; 2]>>,
        position: Tracked<[f64; 2]>,
    },
    Polystar {
        name: Option<String>,
        star_type: Tracked<PolystarType>,
        points: Tracked<f64>,
        outer_radius: Tracked<f64>,
        outer_roundness: Tracked<f64>,
        inner_radius: Tracked<f64>,
        inner_roundness: Option<Tracked<f64>>,
        rotation: Tracked<f64>,
    },
    Path {
        name: Option<String>,
        paths: Vec<ShapePath>,
    },
    Fill {
        name: Option<String>,
        color: Option<Tracked<[f64; 4]>>,
        opacity: Option<Tracked<f64>>,
        /// Fill rule code (`1` nonzero, `2` even-odd).
        fill_rule: Option<Tracked<i64>>,
    },
    Stroke {
        name: Option<String>,
        stroke: Stroke,
    },
    GradientFill {
        name: Option<String>,
        gradient_type: Tracked<GradientType>,
        start: Option<Tracked<[f64; 2]>>,
        end: Option<Tracked<[f64; 2]>>,
        highlight_length: Option<Tracked<f64>>,
        highlight_angle: Option<Tracked<f64>>,
    },
    TrimPaths {
        name: Option<String>,
        start: Option<Tracked<f64>>,
        end: Option<Tracked<f64>>,
        offset: Option<Tracked<f64>>,
    },
    RoundCorners {
        name: Option<String>,
        radius: Option<Tracked<f64>>,
    },
    MergePaths {
        name: Option<String>,
        mode: Tracked<i64>,
    },
    OffsetPaths {
        name: Option<String>,
        amount: Option<Tracked<f64>>,
    },
    Repeater {
        name: Option<String>,
        copies: Tracked<f64>,
        offset: Tracked<[f64; 2]>,
        rotation: Option<Tracked<f64>>,
        scale: Option<Tracked<f64>>,
    },
    Other {
        match_name: String,
        name: Option<String>,
    },
}

/// A shape group (`ADBE Vector Group`) and its group transform.
#[derive(Debug, Clone, PartialEq)]
pub struct ShapeGroup {
    pub name: Option<String>,
    pub position: Tracked<[f64; 2]>,
    pub anchor: Tracked<[f64; 2]>,
    pub scale: Tracked<[f64; 2]>,
    pub rotation: Tracked<f64>,
    pub opacity: Tracked<f64>,
    pub items: Vec<ShapeItem>,
}

const COLOR_SCALE: f64 = 1.0 / 255.0;

fn number<'f, 'a: 'f>(group: &PropGroup<'f, 'a>, name: &str) -> Option<Tracked<f64>> {
    read_opt::<1>(group, name, 1.0).map(|tracked| Tracked {
        value: tracked.value[0],
        source: tracked.source,
    })
}

fn int_code<'f, 'a: 'f>(group: &PropGroup<'f, 'a>, name: &str, default: f64) -> (i64, ValueSource) {
    let tracked = read(group, name, [default], 1.0);
    (tracked.value[0].round() as i64, tracked.source)
}

fn paths_of<'f, 'a: 'f>(group: &PropGroup<'f, 'a>) -> Vec<ShapePath> {
    let Some(PropNode::Other(oms)) = group.get("ADBE Vector Shape") else {
        return Vec::new();
    };
    let Some(omks) = oms.child_list(b"omks") else {
        return Vec::new();
    };
    omks.children()
        .filter(|child| child.is_list(b"shap"))
        .filter_map(ShapePath::from_chunk)
        .collect()
}

fn stroke_of<'f, 'a: 'f>(group: &PropGroup<'f, 'a>) -> Stroke {
    let cap = int_code(group, "ADBE Vector Stroke Line Cap", 1.0);
    let join = int_code(group, "ADBE Vector Stroke Line Join", 1.0);
    let dashes = match group.get("ADBE Vector Stroke Dashes") {
        Some(PropNode::Group(group)) => Some(group),
        _ => None,
    };
    let dash = |name: &str| dashes.and_then(|group| number(&group, name));
    let dash_offset = dashes.and_then(|group| {
        number(&group, "ADBE Vector Stroke Offset")
            .or_else(|| number(&group, "ADBE Vector Stroke Dash Offset"))
    });
    Stroke {
        color: read_opt::<4>(group, "ADBE Vector Stroke Color", COLOR_SCALE),
        width: number(group, "ADBE Vector Stroke Width"),
        cap: Tracked {
            value: match cap.0 {
                1 => StrokeCap::Butt,
                2 => StrokeCap::Round,
                other => StrokeCap::Other(other),
            },
            source: cap.1,
        },
        join: Tracked {
            value: match join.0 {
                1 => StrokeJoin::Miter,
                2 => StrokeJoin::Round,
                other => StrokeJoin::Other(other),
            },
            source: join.1,
        },
        miter_limit: number(group, "ADBE Vector Stroke Miter Limit"),
        opacity: number(group, "ADBE Vector Stroke Opacity"),
        dash_spacing: dash("ADBE Vector Stroke Dash 1"),
        dash_gap: dash("ADBE Vector Stroke Gap 1"),
        dash_offset,
    }
}

fn item<'f, 'a: 'f>(match_name: &str, group: &PropGroup<'f, 'a>) -> ShapeItem {
    let name = group.user_name();
    match match_name {
        "ADBE Vector Shape - Rect" => ShapeItem::Rect {
            name,
            size: read_opt::<2>(group, "ADBE Vector Rect Size", 1.0),
            position: read(group, "ADBE Vector Rect Position", [0.0, 0.0], 1.0),
            roundness: number(group, "ADBE Vector Rect Roundness"),
        },
        "ADBE Vector Shape - Ellipse" => ShapeItem::Ellipse {
            name,
            size: read_opt::<2>(group, "ADBE Vector Ellipse Size", 1.0),
            position: read(group, "ADBE Vector Ellipse Position", [0.0, 0.0], 1.0),
        },
        "ADBE Vector Shape - Star" => {
            let star_type = int_code(group, "ADBE Vector Star Type", 1.0);
            ShapeItem::Polystar {
                name,
                star_type: Tracked {
                    value: match star_type.0 {
                        1 => PolystarType::Star,
                        2 => PolystarType::Polygon,
                        other => PolystarType::Other(other),
                    },
                    source: star_type.1,
                },
                points: Tracked {
                    value: read(group, "ADBE Vector Star Points", [5.0], 1.0).value[0],
                    source: read(group, "ADBE Vector Star Points", [5.0], 1.0).source,
                },
                outer_radius: read(group, "ADBE Vector Star Outer Radius", [100.0], 1.0)
                    .into_scalar(),
                outer_roundness: read(group, "ADBE Vector Star Outer Roundess", [0.0], 1.0)
                    .into_scalar(),
                inner_radius: read(group, "ADBE Vector Star Inner Radius", [50.0], 1.0)
                    .into_scalar(),
                inner_roundness: number(group, "ADBE Vector Star Inner Roundess"),
                rotation: read(group, "ADBE Vector Star Rotation", [0.0], 1.0).into_scalar(),
            }
        }
        "ADBE Vector Shape - Group" => ShapeItem::Path {
            name,
            paths: paths_of(group),
        },
        "ADBE Vector Graphic - Fill" => {
            let rule = int_code(group, "ADBE Vector Fill Rule", 1.0);
            ShapeItem::Fill {
                name,
                color: read_opt::<4>(group, "ADBE Vector Fill Color", COLOR_SCALE),
                opacity: number(group, "ADBE Vector Fill Opacity"),
                fill_rule: Some(Tracked {
                    value: rule.0,
                    source: rule.1,
                }),
            }
        }
        "ADBE Vector Graphic - Stroke" => ShapeItem::Stroke {
            name,
            stroke: stroke_of(group),
        },
        "ADBE Vector Graphic - G-Fill" => {
            let gradient = int_code(group, "ADBE Vector Grad Type", 1.0);
            ShapeItem::GradientFill {
                name,
                gradient_type: Tracked {
                    value: match gradient.0 {
                        1 => GradientType::Linear,
                        2 => GradientType::Radial,
                        other => GradientType::Other(other),
                    },
                    source: gradient.1,
                },
                start: read_opt::<2>(group, "ADBE Vector Grad Start Pt", 1.0),
                end: read_opt::<2>(group, "ADBE Vector Grad End Pt", 1.0),
                highlight_length: number(group, "ADBE Vector Grad HiLite Length"),
                highlight_angle: number(group, "ADBE Vector Grad HiLite Angle"),
            }
        }
        "ADBE Vector Filter - Trim" => ShapeItem::TrimPaths {
            name,
            start: number(group, "ADBE Vector Trim Start"),
            end: number(group, "ADBE Vector Trim End"),
            offset: number(group, "ADBE Vector Trim Offset"),
        },
        "ADBE Vector Filter - RC" => ShapeItem::RoundCorners {
            name,
            radius: number(group, "ADBE Vector RoundCorner Radius"),
        },
        "ADBE Vector Filter - Merge" => {
            let mode = int_code(group, "ADBE Vector Merge Type", 1.0);
            ShapeItem::MergePaths {
                name,
                mode: Tracked {
                    value: mode.0,
                    source: mode.1,
                },
            }
        }
        "ADBE Vector Filter - Offset" => ShapeItem::OffsetPaths {
            name,
            amount: number(group, "ADBE Vector Offset Amount"),
        },
        "ADBE Vector Filter - Repeater" => {
            let transform = match group.get("ADBE Vector Repeater Transform") {
                Some(PropNode::Group(transform)) => Some(transform),
                _ => None,
            };
            let transform_number =
                |name: &str| transform.and_then(|transform| number(&transform, name));
            ShapeItem::Repeater {
                name,
                copies: read(group, "ADBE Vector Repeater Copies", [3.0], 1.0).into_scalar(),
                offset: read(group, "ADBE Vector Repeater Offset", [0.0, 0.0], 1.0),
                rotation: transform_number("ADBE Vector Repeater Rotation"),
                scale: transform_number("ADBE Vector Repeater Scale"),
            }
        }
        _ => ShapeItem::Other {
            match_name: match_name.to_string(),
            name,
        },
    }
}

trait ScalarExt {
    fn into_scalar(self) -> Tracked<f64>;
}

impl ScalarExt for Tracked<[f64; 1]> {
    fn into_scalar(self) -> Tracked<f64> {
        Tracked {
            value: self.value[0],
            source: self.source,
        }
    }
}

fn group_of<'f, 'a: 'f>(group: &PropGroup<'f, 'a>) -> ShapeGroup {
    let mut items = Vec::new();
    if let Some(PropNode::Group(contents)) = group.get("ADBE Vectors Group") {
        for entry in contents.entries() {
            if let PropNode::Group(child) = entry.node {
                items.push(item(&entry.match_name, &child));
            }
        }
    }
    let (position, anchor, scale, rotation, opacity) =
        if let Some(PropNode::Group(transform)) = group.get("ADBE Vector Transform Group") {
            (
                read(&transform, "ADBE Vector Position", [0.0, 0.0], 1.0),
                read(&transform, "ADBE Vector Anchor", [0.0, 0.0], 1.0),
                read(&transform, "ADBE Vector Scale", [100.0, 100.0], 1.0),
                read(&transform, "ADBE Vector Rotation", [0.0], 1.0).into_scalar(),
                read(&transform, "ADBE Vector Group Opacity", [100.0], 1.0).into_scalar(),
            )
        } else {
            (
                Tracked {
                    value: [0.0, 0.0],
                    source: ValueSource::Default,
                },
                Tracked {
                    value: [0.0, 0.0],
                    source: ValueSource::Default,
                },
                Tracked {
                    value: [100.0, 100.0],
                    source: ValueSource::Default,
                },
                Tracked {
                    value: 0.0,
                    source: ValueSource::Default,
                },
                Tracked {
                    value: 100.0,
                    source: ValueSource::Default,
                },
            )
        };
    ShapeGroup {
        name: group.user_name(),
        position,
        anchor,
        scale,
        rotation,
        opacity,
        items,
    }
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    /// The shape groups of a shape layer (`ADBE Root Vectors Group`).
    pub fn shape_groups(&self) -> Vec<ShapeGroup> {
        let Some(root) = self.properties() else {
            return Vec::new();
        };
        let Some(PropNode::Group(vectors)) = root.get("ADBE Root Vectors Group") else {
            return Vec::new();
        };
        vectors
            .entries()
            .into_iter()
            .filter(|entry| entry.match_name == "ADBE Vector Group")
            .filter_map(|entry| match entry.node {
                PropNode::Group(group) => Some(group_of(&group)),
                _ => None,
            })
            .collect()
    }
}
