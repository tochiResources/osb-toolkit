#[allow(unused_imports)]
use super::*;

// ---------------------------------------------------------------------------
// Live extraction rows
// ---------------------------------------------------------------------------

/// A `compositions` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeCompositionRow {
    /// The row id (referenced by `AeLayerRow.comp_id`).
    pub id: u32,
    /// The composition name.
    pub name: String,
    /// The After Effects item id.
    pub comp_id: i64,
    /// The duration in milliseconds.
    pub duration_ms: f64,
    /// The frame rate.
    pub frame_rate: f64,
    /// The width in pixels.
    pub width: u32,
    /// The height in pixels.
    pub height: u32,
}

/// A `layers` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeLayerRow {
    /// The row id (referenced by `AeKeyframeRow.layer_id`).
    pub id: u32,
    /// The composition row id.
    pub comp_id: u32,
    /// The layer index.
    pub layer_index: f64,
    /// The source name.
    pub name: String,
    /// The layer name.
    pub layer_name: String,
    /// The stored asset path.
    pub path: Option<String>,
    /// The layer type.
    pub layer_type: AeLayerType,
    /// The assigned storyboard layer.
    pub layer_kind: Option<OsbLayer>,
    /// The in point in milliseconds.
    pub start_ms: f64,
    /// The out point in milliseconds.
    pub end_ms: f64,
    /// Whether the layer is visible.
    pub visible: bool,
    /// Whether the layer blends additively.
    pub additive: bool,
    /// Whether the layer's audio is enabled.
    pub audio_enabled: bool,
    /// The parent layer row id.
    pub parent_layer_id: Option<u32>,
    /// Whether the frames are auto-generated.
    pub auto_gen: bool,
    /// The source frame rate.
    pub frame_rate: Option<f64>,
    /// Whether the layer is 3D.
    pub three_d: bool,
    /// The sprite origin.
    pub origin: OsbOrigin,
}

impl Default for AeLayerRow {
    fn default() -> Self {
        Self {
            id: 0,
            comp_id: 0,
            layer_index: 0.0,
            name: String::new(),
            layer_name: String::new(),
            path: None,
            layer_type: AeLayerType::Image,
            layer_kind: None,
            start_ms: 0.0,
            end_ms: 0.0,
            visible: true,
            additive: false,
            audio_enabled: false,
            parent_layer_id: None,
            auto_gen: false,
            frame_rate: None,
            three_d: false,
            origin: OsbOrigin::Centre,
        }
    }
}

/// A `keyframes` row of a live After Effects extraction.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct AeKeyframeRow {
    /// The layer row id.
    pub layer_id: u32,
    /// The property name.
    pub property: String,
    /// The axis (`""`, `x`, `y`, `z`).
    pub axis: String,
    /// The keyframe's index in its channel.
    pub key_index: u32,
    /// The time in milliseconds.
    pub time_ms: f64,
    /// The keyframe value as AE stores it (`null` when the key has no numeric value).
    pub value_num: Option<f64>,
    /// The text value (`#rrggbb` colors).
    pub value_text: Option<String>,
    /// The named easing.
    pub easing: OsbEasing,
    /// The After Effects cubic-bezier ease, first control point x.
    pub ae_easing_x1: Option<f64>,
    /// First control point y.
    pub ae_easing_y1: Option<f64>,
    /// Second control point x.
    pub ae_easing_x2: Option<f64>,
    /// Second control point y.
    pub ae_easing_y2: Option<f64>,
    /// Whether the segment holds.
    pub hold: bool,
}

/// The rows of a live After Effects extraction (a project database).
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeLiveSnapshot {
    /// The `compositions` rows.
    #[serde(default)]
    pub compositions: Vec<AeCompositionRow>,
    /// The `layers` rows, in extraction order.
    pub layers: Vec<AeLayerRow>,
    /// The `keyframes` rows.
    #[serde(default)]
    pub keyframes: Vec<AeKeyframeRow>,
}

impl AeProject {
    /// Applies the parse options to every keyframe's custom easing.
    pub(super) fn with_options(mut self, options: &AeParseOptions) -> Self {
        let intensity = options.easing_intensity.unwrap_or(AE_EASING_INTENSITY);
        let custom = options.custom_easing.unwrap_or(true);
        for item in &mut self.items {
            for layer in &mut item.layers {
                for channel in &mut layer.channels {
                    for key in &mut channel.keyframes {
                        if !custom {
                            key.bezier = None;
                        } else if let Some(bezier) = &mut key.bezier {
                            bezier.intensity = intensity;
                        }
                    }
                }
            }
        }
        self
    }

    /// Build a project from live extraction rows. The rows are already in
    /// storyboard units; layers keep their row order, grouped by composition.
    pub fn from_live(snapshot: &AeLiveSnapshot, options: &AeParseOptions) -> Self {
        Self::live_rows(snapshot).with_options(options)
    }

    pub(super) fn live_rows(snapshot: &AeLiveSnapshot) -> Self {
        let mut items: Vec<AeItem> = snapshot
            .compositions
            .iter()
            .map(|row| AeItem {
                id: row.id,
                name: row.name.clone(),
                kind: AeItemKind::Composition,
                parent_id: None,
                width: row.width,
                height: row.height,
                frame_rate: row.frame_rate,
                duration: row.duration_ms,
                solid: false,
                layers: Vec::new(),
            })
            .collect();

        let mut keys: HashMap<u32, Vec<&AeKeyframeRow>> = HashMap::new();
        for key in &snapshot.keyframes {
            keys.entry(key.layer_id).or_default().push(key);
        }

        for row in &snapshot.layers {
            let layer = AeLayer {
                id: row.id,
                index: row.layer_index.max(0.0) as u32,
                name: if row.layer_name.is_empty() {
                    row.name.clone()
                } else {
                    row.layer_name.clone()
                },
                layer_type: row.layer_type,
                source_id: None,
                parent_id: row.parent_layer_id,
                path: row.path.clone(),
                osb_layer: row.layer_kind,
                origin: row.origin,
                start_time: row.start_ms,
                end_time: row.end_ms,
                visible: row.visible,
                additive: row.additive,
                audio_enabled: row.audio_enabled,
                three_d: row.three_d,
                auto_gen: row.auto_gen,
                frame_rate: row.frame_rate,
                blending_mode: 0,
                channels: live_channels(keys.get(&row.id).map(Vec::as_slice).unwrap_or(&[])),
            };
            let item = match items.iter().position(|item| item.id == row.comp_id) {
                Some(index) => &mut items[index],
                None => {
                    items.push(AeItem {
                        id: row.comp_id,
                        kind: AeItemKind::Composition,
                        ..AeItem::default()
                    });
                    items.last_mut().unwrap()
                }
            };
            item.layers.push(layer);
        }

        AeProject {
            expression_engine: String::new(),
            bit_depth: 8,
            items,
        }
    }
}

pub(super) fn live_channels(rows: &[&AeKeyframeRow]) -> Vec<AeChannel> {
    let mut channels: Vec<AeChannel> = Vec::new();
    let mut order: Vec<(String, String, Vec<&AeKeyframeRow>)> = Vec::new();
    for row in rows {
        match order
            .iter_mut()
            .find(|(property, axis, _)| *property == row.property && *axis == row.axis)
        {
            Some((_, _, list)) => list.push(row),
            None => order.push((row.property.clone(), row.axis.clone(), vec![row])),
        }
    }
    for (property, axis, mut list) in order {
        list.sort_by_key(|row| row.key_index);
        let keyframes = list
            .into_iter()
            .map(|row| AeKeyframe {
                time: row.time_ms,
                value: row.value_num.unwrap_or(0.0),
                text: row.value_text.clone(),
                easing: row.easing,
                bezier: match (
                    row.ae_easing_x1,
                    row.ae_easing_y1,
                    row.ae_easing_x2,
                    row.ae_easing_y2,
                ) {
                    (Some(x1), Some(y1), Some(x2), Some(y2)) => {
                        Some(CubicBezierEasing::new(x1, y1, x2, y2))
                    }
                    _ => None,
                },
                hold: row.hold,
            })
            .collect();
        channels.push(AeChannel {
            property,
            axis,
            keyframes,
        });
    }
    channels
}

// ---------------------------------------------------------------------------
// Static projects (`osb-ae`)
// ---------------------------------------------------------------------------

/// How composition pixels map onto storyboard coordinates.
#[derive(Debug, Clone, Copy)]
pub(super) struct Field {
    pub(super) scale: f64,
    pub(super) offset_x: f64,
}

impl Field {
    pub(super) fn for_composition(width: u32, height: u32) -> Self {
        if width == 0 || height == 0 {
            return Self {
                scale: 1.0,
                offset_x: 0.0,
            };
        }
        let scale = 480.0 / f64::from(height);
        Self {
            scale,
            offset_x: (f64::from(width) * scale - 640.0) / 2.0,
        }
    }
}

impl AeProject {
    /// Normalize a statically parsed `.aep`/`.aepx` project.
    pub fn from_parsed(project: &osb_ae::Project, options: &AeParseOptions) -> Self {
        Self::parsed(project).with_options(options)
    }

    pub(super) fn parsed(project: &osb_ae::Project) -> Self {
        let mut items = Vec::new();
        let mut sources: HashMap<u32, (String, AeItemKind, bool)> = HashMap::new();
        collect_sources(&project.root_folder, &mut sources);
        flatten(&project.root_folder, None, &sources, &mut items);
        AeProject {
            expression_engine: project.expression_engine.clone(),
            bit_depth: match project.depth {
                osb_ae::Bpc::Eight => 8,
                osb_ae::Bpc::Sixteen => 16,
                osb_ae::Bpc::ThirtyTwo => 32,
            },
            items,
        }
    }
}
