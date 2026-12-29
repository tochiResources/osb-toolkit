//! Render-bake planning for After Effects layers.
//!
//! osu! draws only static or frame-sequence sprites, so layers whose content
//! commands cannot express (text, shapes, solids, precompositions, video) are
//! rendered to PNG/JPG frames. This module only plans: it classifies each layer,
//! picks the frame range, the output pattern under the project's asset folder,
//! the `aerender` arguments and the `Animation` (or `Sprite`) the frames become.
//! Running `aerender` or the render queue is the host's job.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::after_effects::{AeLayer, AeLayerType, AeProject};
use crate::processing::{ProcessingSettings, ResolvedProcessing};
use crate::storyboarding::{OsbLayer, OsbLoopType, OsbOrigin};

/// How a layer reaches the storyboard.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum LayerTreatment {
    /// Drawn from its source with commands (images, sequences, audio).
    #[default]
    Native,
    /// Rendered to frames.
    Bake,
    /// Synthesized from geometry (3D models through `Parsing` and `Layer3d`).
    Synthesize,
    /// Not drawn (nulls, cameras, lights, adjustment and data layers).
    Skip,
}

/// A frame format.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum BakeFormat {
    /// PNG frames (keeps alpha).
    #[default]
    Png,
    /// JPG frames (no alpha, smaller).
    Jpg,
}

impl BakeFormat {
    fn extension(self) -> &'static str {
        match self {
            BakeFormat::Png => "png",
            BakeFormat::Jpg => "jpg",
        }
    }
}

/// Options for [`plan_bakes`].
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct BakePlanOptions {
    /// Only plan this composition (every composition when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub composition: Option<String>,
    /// The frame format.
    pub format: BakeFormat,
    /// The project asset folder the frames go to (`assets`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub asset_root: Option<String>,
    /// The storyboard folder the frames are referenced from (`sb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sb_prefix: Option<String>,
    /// Render at this frame rate instead of the composition's.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frame_rate: Option<f64>,
    /// Bake 3D model layers instead of synthesizing them.
    pub bake_3d_models: bool,
    /// Include hidden layers.
    pub include_invisible: bool,
    /// Processing backend, resource and cache settings.
    #[serde(default)]
    pub processing: ProcessingSettings,
}

/// The storyboard object a bake becomes.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BakeOutput {
    /// The texture path: a single frame, or the `Animation` base path.
    pub texture_path: String,
    /// The frame count (`1` for a single-frame `Sprite`).
    pub frame_count: u32,
    /// The frame delay in milliseconds.
    pub frame_delay: f64,
    /// The loop type for animations.
    pub loop_type: OsbLoopType,
    /// The origin.
    pub origin: OsbOrigin,
    /// The osu! layer.
    pub osb_layer: OsbLayer,
}

/// One classified layer.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BakePlanLayer {
    /// The composition name.
    pub composition: String,
    /// The layer id.
    pub layer_id: u32,
    /// The layer name.
    pub layer_name: String,
    /// The layer type.
    pub layer_type: AeLayerType,
    /// How the layer reaches the storyboard.
    pub treatment: LayerTreatment,
    /// Why it is baked, synthesized or skipped.
    pub reasons: Vec<String>,
    /// The first composition frame to render (bakes only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start_frame: Option<u32>,
    /// The last composition frame to render, inclusive (bakes only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_frame: Option<u32>,
    /// The output file pattern, `[####]` standing for the frame number (bakes only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub output_path: Option<String>,
    /// The `aerender` arguments after `-project <aep>` (bakes only).
    pub aerender_args: Vec<String>,
    /// The storyboard object the frames become (bakes only).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub output: Option<BakeOutput>,
}

/// The bake plan of a project.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BakePlan {
    /// Every considered layer, in composition then layer order.
    pub layers: Vec<BakePlanLayer>,
    /// How many layers are baked.
    pub bake_count: u32,
    /// How many frames are rendered in total.
    pub frame_count: u32,
    /// Layers/effects skipped by the active backend (e.g. GPU-only effects in
    /// CPU mode).
    pub skipped: Vec<String>,
    /// How many layers were skipped for backend/resource reasons.
    pub skipped_count: u32,
}

/// Properties commands can animate; keyframes on anything else change the
/// layer's pixels and need a frame sequence.
const COMMAND_PROPERTIES: &[&str] = &[
    "position",
    "anchorPoint",
    "scale",
    "rotation",
    "opacity",
    "fill",
    "stroke",
    "color",
];

fn gpu_only_effects(comp: &crate::after_effects::AeItem, layer: &AeLayer) -> Vec<String> {
    let mut out = Vec::new();
    let mut collect = |effects: &[crate::after_effects::AeEffect], enabled: bool| {
        if !enabled {
            return;
        }
        for effect in effects {
            if !effect.enabled {
                continue;
            }
            let label = format!(
                "{} {} {}",
                effect.match_name,
                effect.effect_type,
                effect.display_name.clone().unwrap_or_default()
            )
            .to_ascii_lowercase();
            if osb_gpu::passes::is_gpu_only(&label) {
                out.push(effect.match_name.clone());
            }
        }
    };
    collect(&layer.effects, layer.effects_enabled);
    for candidate in &comp.layers {
        if candidate.id != layer.id
            && candidate.visible
            && !candidate.ignore
            && (candidate.layer_type == AeLayerType::Adjustment || candidate.adjustment)
            && candidate.index < layer.index
        {
            collect(&candidate.effects, candidate.effects_enabled);
        }
    }
    out
}

fn classify(
    layer: &AeLayer,
    comp: &crate::after_effects::AeItem,
    options: &BakePlanOptions,
    processing: &ResolvedProcessing,
) -> (LayerTreatment, Vec<String>) {
    use AeLayerType as T;
    let reason = |text: &str| vec![text.to_string()];
    let has_effects = layer.effects_enabled && layer.effects.iter().any(|effect| effect.enabled);
    let gpu_only = gpu_only_effects(comp, layer);
    let treatment = match layer.layer_type {
        T::Image | T::Sequence | T::Audio if has_effects => LayerTreatment::Bake,
        T::Image | T::Sequence | T::Audio => LayerTreatment::Native,
        T::ThreeD if !options.bake_3d_models => LayerTreatment::Synthesize,
        T::ThreeD | T::Text | T::Shape | T::Vector | T::Solid | T::Composition | T::Video => {
            LayerTreatment::Bake
        }
        T::NullLayer | T::Camera | T::Light | T::Adjustment | T::Environment => {
            LayerTreatment::Skip
        }
        _ => LayerTreatment::Skip,
    };
    if treatment == LayerTreatment::Skip {
        return match layer.layer_type {
            T::NullLayer => (LayerTreatment::Skip, reason("null layer")),
            T::Camera | T::Light => (LayerTreatment::Skip, reason("camera or light")),
            T::Adjustment => (
                LayerTreatment::Skip,
                reason("adjustment layer: bake the layers below it"),
            ),
            T::Environment => (LayerTreatment::Skip, reason("environment layer")),
            _ => (LayerTreatment::Skip, reason("data or placeholder layer")),
        };
    }
    if !gpu_only.is_empty() && !processing.use_gpu {
        let enabled_effects = if layer.effects_enabled {
            layer.effects.iter().filter(|effect| effect.enabled).count()
        } else {
            0
        };
        if treatment == LayerTreatment::Bake
            && gpu_only.len() == enabled_effects
            && layer.layer_type != T::Text
            && layer.layer_type != T::Shape
            && layer.layer_type != T::Solid
        {
            return (
                LayerTreatment::Skip,
                vec![format!("GPU-only effects skipped: {}", gpu_only.join(", "))],
            );
        }
        let mut reasons = match layer.layer_type {
            T::ThreeD if !options.bake_3d_models => {
                reason("3D model: parse it and build `Layer3d` meshes")
            }
            T::ThreeD => reason("3D model"),
            T::Text => reason("text layer"),
            T::Shape | T::Vector => reason("shape layer"),
            T::Solid => reason("solid: no source texture"),
            T::Composition => reason("precomposition"),
            T::Video => reason("video footage"),
            _ => reason("layer effects"),
        };
        for effect in gpu_only {
            reasons.push(format!("GPU-only effect `{effect}` skipped in CPU mode"));
        }
        return (treatment, reasons);
    }
    let reasons = match layer.layer_type {
        T::ThreeD if !options.bake_3d_models => {
            reason("3D model: parse it and build `Layer3d` meshes")
        }
        T::ThreeD => reason("3D model"),
        T::Text => reason("text layer"),
        T::Shape | T::Vector => reason("shape layer"),
        T::Solid => reason("solid: no source texture"),
        T::Composition => reason("precomposition"),
        T::Video => reason("video footage"),
        _ if has_effects => reason("layer effects"),
        _ => Vec::new(),
    };
    (treatment, reasons)
}

fn is_animated(layer: &AeLayer) -> bool {
    matches!(
        layer.layer_type,
        AeLayerType::Composition | AeLayerType::Video
    ) || layer.channels.iter().any(|channel| {
        channel.keyframes.len() > 1 && !COMMAND_PROPERTIES.contains(&channel.property.as_str())
    })
}

fn file_name(name: &str) -> String {
    let cleaned: String = name
        .chars()
        .map(|c| {
            if c.is_ascii_alphanumeric() || c == '-' || c == '_' {
                c.to_ascii_lowercase()
            } else {
                '_'
            }
        })
        .collect();
    match cleaned.trim_matches('_') {
        "" => "layer".to_string(),
        trimmed => trimmed.to_string(),
    }
}

/// Plan the bakes of `project`'s layers.
pub fn plan_bakes(project: &AeProject, options: &BakePlanOptions) -> BakePlan {
    let asset_root = options
        .asset_root
        .as_deref()
        .unwrap_or("assets")
        .trim_end_matches('/');
    let sb_prefix = options
        .sb_prefix
        .as_deref()
        .unwrap_or("sb")
        .trim_end_matches('/');
    let extension = options.format.extension();
    let mut plan = BakePlan::default();
    let mut resolved = ResolvedProcessing::resolve(&options.processing);
    if !options.processing.cache_directories.is_empty() || options.processing.disk_cache {
        match crate::cache::CacheStore::new(
            options.processing.disk_cache,
            &options.processing.cache_directories,
        ) {
            Ok(_) => {}
            Err(error) => {
                plan.skipped.push(error);
                resolved
                    .notes
                    .push("cache directories could not be created".to_string());
            }
        }
    }
    let compositions: Vec<&crate::after_effects::AeItem> = project
        .compositions()
        .filter(|composition| {
            !options
                .composition
                .as_ref()
                .is_some_and(|name| *name != composition.name)
        })
        .collect();
    let tracking = osb_core::progress::active();
    let total_layers: usize = compositions
        .iter()
        .map(|composition| {
            composition
                .layers
                .iter()
                .filter(|layer| options.include_invisible || layer.visible)
                .count()
        })
        .sum();
    let total_events = (total_layers + compositions.len()) as f64;
    if tracking {
        osb_core::progress::report("plan", 0.0, Some(total_events));
    }
    let mut done = 0usize;
    for composition in compositions {
        if tracking {
            done += 1;
            osb_core::progress::report_with_message(
                "plan",
                done as f64,
                Some(total_events),
                Some(format!(
                    "composition {} · {} layers",
                    composition.name,
                    composition.layers.len()
                )),
            );
        }
        let frame_rate = options.frame_rate.filter(|rate| *rate > 0.0).unwrap_or(
            if composition.frame_rate > 0.0 {
                composition.frame_rate
            } else {
                30.0
            },
        );
        let folder = file_name(&composition.name);
        for layer in &composition.layers {
            if !options.include_invisible && !layer.visible {
                continue;
            }
            let (treatment, reasons) = if layer.ignore {
                (LayerTreatment::Skip, vec!["ignored layer".to_string()])
            } else {
                classify(layer, composition, options, &resolved)
            };
            if tracking {
                done += 1;
                let treatment = match treatment {
                    LayerTreatment::Native => "native",
                    LayerTreatment::Bake => "bake",
                    LayerTreatment::Synthesize => "synthesize",
                    LayerTreatment::Skip => "skip",
                };
                osb_core::progress::report_with_message(
                    "plan",
                    done as f64,
                    Some(total_events),
                    Some(format!(
                        "composition {} · layer {} · {:?} -> {treatment}",
                        composition.name, layer.name, layer.layer_type
                    )),
                );
            }
            let mut entry = BakePlanLayer {
                composition: composition.name.clone(),
                layer_id: layer.id,
                layer_name: layer.name.clone(),
                layer_type: layer.layer_type,
                treatment,
                reasons: reasons.clone(),
                ..BakePlanLayer::default()
            };
            if treatment == LayerTreatment::Skip && !layer.ignore {
                if let Some(reason) = reasons
                    .iter()
                    .find(|reason| reason.to_ascii_lowercase().contains("gpu-only"))
                {
                    plan.skipped
                        .push(format!("{} / {}: {reason}", composition.name, layer.name));
                    plan.skipped_count += 1;
                }
            }
            if treatment == LayerTreatment::Bake && !layer.ignore {
                for effect in gpu_only_effects(composition, layer) {
                    if !resolved.use_gpu {
                        plan.skipped.push(format!(
                            "{} / {}: GPU-only effect `{effect}` skipped in CPU mode",
                            composition.name, layer.name
                        ));
                    }
                }
            }
            if treatment == LayerTreatment::Bake {
                let frame_ms = 1000.0 / frame_rate;
                let start_frame = (layer.start_time.max(0.0) / frame_ms).floor() as u32;
                let end_frame = ((layer.end_time / frame_ms).ceil() as u32)
                    .saturating_sub(1)
                    .max(start_frame);
                let animated = is_animated(layer);
                let (first, last) = if animated {
                    (start_frame, end_frame)
                } else {
                    (start_frame, start_frame)
                };
                let base = format!("{folder}/{}", file_name(&layer.name));
                let output_path = if animated {
                    format!("{asset_root}/{base}_[####].{extension}")
                } else {
                    format!("{asset_root}/{base}.{extension}")
                };
                let frame_count = last - first + 1;
                entry.aerender_args = vec![
                    "-comp".into(),
                    composition.name.clone(),
                    "-s".into(),
                    first.to_string(),
                    "-e".into(),
                    last.to_string(),
                    "-output".into(),
                    output_path.clone(),
                ];
                entry.output = Some(BakeOutput {
                    texture_path: if animated {
                        format!("{sb_prefix}/{base}_.{extension}")
                    } else {
                        format!("{sb_prefix}/{base}.{extension}")
                    },
                    frame_count,
                    frame_delay: frame_ms,
                    loop_type: OsbLoopType::LoopOnce,
                    origin: layer.origin,
                    osb_layer: layer.osb_layer.unwrap_or(OsbLayer::Background),
                });
                entry.start_frame = Some(first);
                entry.end_frame = Some(last);
                entry.output_path = Some(output_path);
                plan.bake_count += 1;
                plan.frame_count += frame_count;
            }
            plan.layers.push(entry);
        }
    }
    plan
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::after_effects::{AeChannel, AeItem, AeItemKind, AeKeyframe};

    fn layer(id: u32, name: &str, layer_type: AeLayerType) -> AeLayer {
        AeLayer {
            id,
            index: id,
            name: name.into(),
            layer_type,
            visible: true,
            start_time: 0.0,
            end_time: 1000.0,
            ..AeLayer::default()
        }
    }

    #[test]
    fn classifies_and_plans_bakes() {
        let mut title = layer(2, "Title Text", AeLayerType::Text);
        title.channels.push(AeChannel {
            property: "sourceText".into(),
            axis: String::new(),
            keyframes: vec![AeKeyframe::default(), AeKeyframe::default()],
        });
        let project = AeProject {
            items: vec![AeItem {
                id: 1,
                name: "Main".into(),
                kind: AeItemKind::Composition,
                frame_rate: 25.0,
                layers: vec![
                    layer(1, "bg", AeLayerType::Image),
                    title,
                    layer(3, "box", AeLayerType::Shape),
                    layer(4, "cam", AeLayerType::Camera),
                    layer(5, "model", AeLayerType::ThreeD),
                ],
                ..AeItem::default()
            }],
            ..AeProject::default()
        };
        let plan = plan_bakes(&project, &BakePlanOptions::default());
        let treatments: Vec<_> = plan.layers.iter().map(|layer| layer.treatment).collect();
        assert_eq!(
            treatments,
            [
                LayerTreatment::Native,
                LayerTreatment::Bake,
                LayerTreatment::Bake,
                LayerTreatment::Skip,
                LayerTreatment::Synthesize
            ]
        );
        let text = &plan.layers[1];
        assert_eq!((text.start_frame, text.end_frame), (Some(0), Some(24)));
        assert_eq!(
            text.output_path.as_deref(),
            Some("assets/main/title_text_[####].png")
        );
        let output = text.output.as_ref().unwrap();
        assert_eq!(output.texture_path, "sb/main/title_text_.png");
        assert_eq!((output.frame_count, output.frame_delay), (25, 40.0));
        // A static shape renders one frame and becomes a `Sprite`.
        let shape = plan.layers[2].output.as_ref().unwrap();
        assert_eq!(
            (shape.frame_count, shape.texture_path.as_str()),
            (1, "sb/main/box.png")
        );
        assert_eq!((plan.bake_count, plan.frame_count), (2, 26));
    }
}
