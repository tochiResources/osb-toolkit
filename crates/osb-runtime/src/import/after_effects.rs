#[allow(unused_imports)]
use super::*;
use crate::after_effects::{AeItem, AeItemKind};

// ---------------------------------------------------------------------------
// After Effects project -> storyboard
// ---------------------------------------------------------------------------

/// How expression errors are handled when baking.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum AeExpressionErrorMode {
    /// Keep the keyed value and record a diagnostic (default).
    #[default]
    Fallback,
    /// Keep the keyed value without recording an error diagnostic.
    Ignore,
}

/// Options for [`from_ae_project`].
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeStoryboardOptions {
    /// Bake only the composition with this name (every composition when unset).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub composition: Option<String>,
    /// Include layers that are not visible.
    pub include_invisible: bool,
    /// The osu! layer for layers without an assigned one (`Background`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub default_layer: Option<OsbLayer>,
    /// Removed from the start of each asset path when present (e.g. `assets/`).
    pub asset_strip_prefix: String,
    /// Prepended to each asset path (e.g. `sb/`).
    pub asset_prefix: String,
    /// Clip each sprite's commands to its layer's in/out points.
    pub clip_to_layer: bool,
    /// Evaluate enabled property expressions into sampled channels (default true).
    pub expression_enabled: bool,
    /// Expression sampling step in milliseconds (default 1000 / 60).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expression_sample_step_ms: Option<f64>,
    /// Maximum expression samples per channel (default 10000).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expression_max_steps: Option<u32>,
    /// Expression error policy (`fallback` by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub expression_errors: Option<AeExpressionErrorMode>,
}

impl Default for AeStoryboardOptions {
    fn default() -> Self {
        AeStoryboardOptions {
            composition: None,
            include_invisible: false,
            default_layer: None,
            asset_strip_prefix: String::new(),
            asset_prefix: String::new(),
            clip_to_layer: false,
            expression_enabled: true,
            expression_sample_step_ms: None,
            expression_max_steps: None,
            expression_errors: None,
        }
    }
}

impl AeStoryboardOptions {
    /// The runtime expression sampling options derived from these options.
    pub fn expression_options(&self) -> crate::after_effects::ExpressionOptions {
        let defaults = crate::after_effects::ExpressionOptions::default();
        crate::after_effects::ExpressionOptions {
            enabled: self.expression_enabled,
            sample_step_ms: self
                .expression_sample_step_ms
                .unwrap_or(defaults.sample_step_ms),
            max_steps: self.expression_max_steps.unwrap_or(defaults.max_steps),
            error_policy: match self.expression_errors.unwrap_or_default() {
                AeExpressionErrorMode::Fallback => {
                    crate::after_effects::ExpressionErrorPolicy::Fallback
                }
                AeExpressionErrorMode::Ignore => {
                    crate::after_effects::ExpressionErrorPolicy::Ignore
                }
            },
            limits: defaults.limits,
        }
    }
}

pub(super) fn channel<'a>(layer: &'a AeLayer, property: &str, axis: &str) -> &'a [AeKeyframe] {
    layer
        .channels
        .iter()
        .find(|channel: &&AeChannel| channel.property == property && channel.axis == axis)
        .map(|channel| channel.keyframes.as_slice())
        .unwrap_or(&[])
}

/// `(start, end)` keyframe pairs; a single keyframe is a static command.
pub(super) fn segments(keys: &[AeKeyframe]) -> Vec<(&AeKeyframe, Option<&AeKeyframe>)> {
    match keys.len() {
        0 => Vec::new(),
        1 => vec![(&keys[0], None)],
        _ => keys
            .windows(2)
            .map(|pair| (&pair[0], Some(&pair[1])))
            .collect(),
    }
}

pub(super) fn parse_hex_color(text: Option<&str>) -> Color4 {
    let hex = text.unwrap_or("#ffffff").trim().trim_start_matches('#');
    let hex: String = if hex.len() == 3 {
        hex.chars().flat_map(|c| [c, c]).collect()
    } else {
        hex.to_string()
    };
    let byte = |index: usize| {
        hex.get(index..index + 2)
            .and_then(|digits| u8::from_str_radix(digits, 16).ok())
            .unwrap_or(255)
    };
    Color4::from_rgb(
        f64::from(byte(0)) / 255.0,
        f64::from(byte(2)) / 255.0,
        f64::from(byte(4)) / 255.0,
    )
}

/// Push one segment command, honoring hold segments and exact AE eases.
pub(super) fn push_segment(
    sprite: &mut OsbSprite,
    kind: CommandType,
    start: &AeKeyframe,
    end: Option<&AeKeyframe>,
    value: impl Fn(&AeKeyframe) -> CommandValue,
) {
    let from = value(start);
    let (end_time, to) = match end {
        Some(end) if start.hold => (end.time, from),
        Some(end) => (end.time, value(end)),
        None => (start.time, from),
    };
    let mut command = Command::new(start.time, end_time, start.easing, from, to);
    if end.is_some() && !start.hold {
        command.cubic_bezier = start.bezier;
    }
    sprite.push_command(kind, command);
}

pub(super) fn scalar_commands(sprite: &mut OsbSprite, kind: CommandType, keys: &[AeKeyframe]) {
    for (start, end) in segments(keys) {
        push_segment(sprite, kind, start, end, |key| {
            CommandValue::Scalar(key.value)
        });
    }
}

pub(super) fn color_commands(sprite: &mut OsbSprite, keys: &[AeKeyframe]) {
    for (start, end) in segments(keys) {
        push_segment(sprite, CommandType::Color, start, end, |key| {
            CommandValue::Color(parse_hex_color(key.text.as_deref()))
        });
    }
}

/// Whether two axes' segments line up in time.
pub(super) fn axes_align(x: &[AeKeyframe], y: &[AeKeyframe]) -> bool {
    !x.is_empty() && x.len() == y.len() && x.iter().zip(y).all(|(a, b)| a.time == b.time)
}

pub(super) fn vector_commands(
    sprite: &mut OsbSprite,
    kind: CommandType,
    x: &[AeKeyframe],
    y: &[AeKeyframe],
) {
    for (index, (start, end)) in segments(x).into_iter().enumerate() {
        let start_y = &y[index];
        let end_y = end.map(|_| &y[index + 1]);
        let from = CommandValue::Vector2(Vec2::new(start.value, start_y.value));
        let to = match (end, end_y) {
            (Some(end), Some(end_y)) if !start.hold => {
                CommandValue::Vector2(Vec2::new(end.value, end_y.value))
            }
            _ => from,
        };
        let end_time = end.map_or(start.time, |end| end.time);
        let mut command = Command::new(start.time, end_time, start.easing, from, to);
        if end.is_some() && !start.hold {
            command.cubic_bezier = start.bezier;
        }
        sprite.push_command(kind, command);
    }
}

pub(super) fn resolve_path(layer: &AeLayer, options: &AeStoryboardOptions) -> String {
    let raw = layer.path.clone().unwrap_or_else(|| layer.name.clone());
    let raw = crate::after_effects::project_relative_path(None, &raw);
    let stripped = if !options.asset_strip_prefix.is_empty() {
        raw.strip_prefix(&options.asset_strip_prefix)
            .unwrap_or(&raw)
            .to_string()
    } else {
        raw
    };
    format!("{}{}", options.asset_prefix, stripped)
}

/// A baked storyboard object.
#[derive(Debug, Clone, PartialEq)]
pub enum BakedObject {
    /// A sprite or animation.
    Sprite(Box<OsbSprite>),
    /// A sound sample.
    Sample(OsbSample),
}

/// One baked After Effects layer.
#[derive(Debug, Clone, PartialEq)]
pub struct BakedLayer {
    /// The composition the layer belongs to.
    pub composition: String,
    /// The osu! layer it is written to.
    pub osb_layer: OsbLayer,
    /// The layer name.
    pub name: String,
    /// The baked object.
    pub object: BakedObject,
}

fn audio_volume(layer: &AeLayer) -> f64 {
    let decibels = match (layer.audio_level_left, layer.audio_level_right) {
        (Some(left), Some(right)) => (left + right) / 2.0,
        (Some(value), None) | (None, Some(value)) => value,
        (None, None) => return 100.0,
    };
    if !decibels.is_finite() {
        return 100.0;
    }
    if decibels <= -60.0 {
        0.0
    } else {
        (100.0 * 10f64.powf(decibels / 20.0)).clamp(0.0, 100.0)
    }
}

pub(super) fn bake_layer(
    layer: &AeLayer,
    options: &AeStoryboardOptions,
) -> (OsbLayer, BakedObject) {
    bake_layer_with_layer(layer, options, None)
}

pub(super) fn bake_layer_with_layer(
    layer: &AeLayer,
    options: &AeStoryboardOptions,
    forced_layer: Option<OsbLayer>,
) -> (OsbLayer, BakedObject) {
    let path = resolve_path(layer, options);
    let osb_layer = forced_layer
        .or(layer.osb_layer)
        .or(options.default_layer)
        .unwrap_or(OsbLayer::Background);

    if layer.layer_type == AeLayerType::Audio {
        return (
            osb_layer,
            BakedObject::Sample(OsbSample {
                path,
                time: layer.start_time,
                volume: audio_volume(layer),
                ..OsbSample::default()
            }),
        );
    }

    let position_x = channel(layer, "position", "x");
    let position_y = channel(layer, "position", "y");
    let is_static = position_x.len() <= 1 && position_y.len() <= 1;
    let position = if is_static {
        Vec2::new(
            position_x.first().map_or(0.0, |key| key.value),
            position_y.first().map_or(0.0, |key| key.value),
        )
    } else {
        Vec2::ZERO
    };

    let mut sprite = OsbSprite::new(path, layer.origin);
    sprite.initial_position = position;
    if layer.layer_type == AeLayerType::Sequence || layer.auto_gen {
        let frame_rate = layer.frame_rate.filter(|rate| *rate > 0.0).unwrap_or(30.0);
        let frame_delay = (1000.0 / frame_rate).round().max(1.0);
        let frame_count = ((layer.end_time - layer.start_time) / frame_delay)
            .round()
            .max(1.0) as i32;
        sprite.animation = Some(crate::storyboarding::AnimationMeta {
            frame_count,
            frame_delay,
            loop_type: OsbLoopType::LoopForever,
        });
    }
    sprite.name = layer.name.clone();
    let sprite = &mut sprite;

    if layer.additive {
        sprite.parameter(
            layer.start_time,
            layer.end_time,
            ParameterType::Additive,
            1.0,
            1.0,
            OsbEasing::None,
        );
    }
    scalar_commands(sprite, CommandType::Fade, channel(layer, "opacity", ""));
    scalar_commands(sprite, CommandType::Rotate, channel(layer, "rotation", ""));
    let scale_x = channel(layer, "scale", "x");
    let scale_y = channel(layer, "scale", "y");
    if axes_align(scale_x, scale_y) {
        vector_commands(sprite, CommandType::ScaleVec, scale_x, scale_y);
    } else if !scale_x.is_empty() {
        scalar_commands(sprite, CommandType::Scale, scale_x);
    } else {
        scalar_commands(sprite, CommandType::Scale, scale_y);
    }
    color_commands(sprite, channel(layer, "fillColor", ""));
    color_commands(sprite, channel(layer, "strokeColor", ""));
    if !is_static {
        if axes_align(position_x, position_y) {
            vector_commands(sprite, CommandType::Move, position_x, position_y);
        } else {
            scalar_commands(sprite, CommandType::MoveX, position_x);
            scalar_commands(sprite, CommandType::MoveY, position_y);
        }
    }
    if options.clip_to_layer {
        sprite.clip_to(Some(layer.start_time), Some(layer.end_time));
    }
    (osb_layer, BakedObject::Sprite(Box::new(sprite.clone())))
}

fn structured_prefix(name: &str) -> Option<&str> {
    let trimmed = name.trim_start();
    if !trimmed.starts_with('(') {
        return None;
    }
    let end = trimmed.find(')')?;
    Some(trimmed[1..end].trim())
}

fn composition_osb_layer(name: &str) -> Option<OsbLayer> {
    let prefix = structured_prefix(name)?;
    OsbLayer::from_name(prefix)
}

fn is_structured_comp_name(name: &str) -> bool {
    let Some(prefix) = structured_prefix(name) else {
        return false;
    };
    prefix.eq_ignore_ascii_case("Main")
        || prefix.eq_ignore_ascii_case("Samples")
        || OsbLayer::from_name(prefix).is_some()
}

fn is_structured_main(composition: &AeItem) -> bool {
    let prefix_is_main = structured_prefix(&composition.name)
        .is_some_and(|prefix| prefix.eq_ignore_ascii_case("Main"));
    prefix_is_main
        || composition
            .markers
            .iter()
            .any(|marker| marker.comment.starts_with("AeToOsb.imported"))
}

fn find_composition<'a>(project: &'a AeProject, layer: &AeLayer) -> Option<&'a AeItem> {
    if let Some(source_id) = layer.source_id {
        if let Some(found) = project
            .compositions()
            .find(|item| item.id == source_id && item.kind == AeItemKind::Composition)
        {
            return Some(found);
        }
    }
    let candidates = [layer.path.as_deref(), Some(layer.name.as_str())];
    for candidate in candidates.into_iter().flatten() {
        if let Some(found) = project.compositions().find(|item| item.name == candidate) {
            return Some(found);
        }
    }
    None
}

#[allow(clippy::too_many_arguments)]
fn bake_plain_comp(composition: &AeItem, options: &AeStoryboardOptions, out: &mut Vec<BakedLayer>) {
    for layer in &composition.layers {
        if layer.ignore
            || !layer.layer_type.is_supported()
            || (!options.include_invisible && !layer.visible)
        {
            continue;
        }
        if layer.layer_type == AeLayerType::Composition && is_structured_main(composition) {
            continue;
        }
        let (osb_layer, object) = bake_layer(layer, options);
        out.push(BakedLayer {
            composition: composition.name.clone(),
            osb_layer,
            name: layer.name.clone(),
            object,
        });
    }
}

#[allow(clippy::too_many_arguments)]
fn bake_structured_comp(
    project: &AeProject,
    composition: &AeItem,
    root_name: &str,
    options: &AeStoryboardOptions,
    inherited_layer: Option<OsbLayer>,
    skip_audio: bool,
    out: &mut Vec<BakedLayer>,
    seen_audio: &mut std::collections::HashSet<(String, i64)>,
    stack: &mut std::collections::HashSet<u32>,
) {
    if !stack.insert(composition.id) {
        return;
    }
    let comp_layer = composition_osb_layer(&composition.name).or(inherited_layer);
    for layer in &composition.layers {
        if layer.ignore
            || !layer.layer_type.is_supported()
            || (!options.include_invisible && !layer.visible)
        {
            continue;
        }
        if layer.layer_type == AeLayerType::Composition {
            if let Some(target) = find_composition(project, layer) {
                if is_structured_comp_name(&target.name) && !is_structured_main(target) {
                    let target_prefix = structured_prefix(&target.name).unwrap_or("");
                    let target_layer = composition_osb_layer(&target.name).or(comp_layer);
                    let target_is_samples = target_prefix.eq_ignore_ascii_case("Samples");
                    let child_skip_audio = skip_audio
                        || (!target_is_samples && composition_osb_layer(&target.name).is_some());
                    bake_structured_comp(
                        project,
                        target,
                        root_name,
                        options,
                        target_layer,
                        child_skip_audio,
                        out,
                        seen_audio,
                        stack,
                    );
                    continue;
                }
            } else if is_structured_comp_name(&composition.name) {
                continue;
            }
            if is_structured_comp_name(&composition.name) {
                continue;
            }
        }
        if layer.layer_type == AeLayerType::Audio && skip_audio {
            continue;
        }
        let (osb_layer, object) = bake_layer_with_layer(layer, options, comp_layer);
        if let BakedObject::Sample(sample) = &object {
            let key = (sample.path.clone(), sample.time.round() as i64);
            if !seen_audio.insert(key) {
                continue;
            }
        }
        out.push(BakedLayer {
            composition: root_name.to_string(),
            osb_layer,
            name: layer.name.clone(),
            object,
        });
    }
    stack.remove(&composition.id);
}

/// Bake every supported, visible layer of every composition (or of
/// `options.composition`), in composition then layer order. AeToOsb's
/// structured `(Main)` compositions bake the nested `(Layer)` / `(Samples)`
/// compositions instead of flattening them into placeholder sprites, and
/// deduplicate their sync audio tracks.
fn prepared_project<'a>(
    project: &'a AeProject,
    options: &AeStoryboardOptions,
) -> std::borrow::Cow<'a, AeProject> {
    let expression_options = options.expression_options();
    let has_expressions = expression_options.enabled
        && project.items.iter().any(|item| {
            item.layers.iter().any(|layer| {
                layer.expressions.iter().any(|expression| {
                    expression.enabled
                        && !expression.disabled
                        && !expression.source.trim().is_empty()
                })
            })
        });
    if !has_expressions {
        return std::borrow::Cow::Borrowed(project);
    }
    let mut prepared = project.clone();
    crate::after_effects::bake_ae_expressions(&mut prepared, &expression_options);
    std::borrow::Cow::Owned(prepared)
}

pub fn bake_ae_layers(project: &AeProject, options: &AeStoryboardOptions) -> Vec<BakedLayer> {
    let prepared = prepared_project(project, options);
    let project = prepared.as_ref();
    let compositions: Vec<&AeItem> = project.compositions().collect();
    let mut out = Vec::new();
    if let Some(name) = &options.composition {
        if let Some(composition) = compositions.iter().find(|item| item.name == *name) {
            if is_structured_comp_name(&composition.name) {
                let mut seen_audio = std::collections::HashSet::new();
                let mut stack = std::collections::HashSet::new();
                let skip_audio = composition_osb_layer(&composition.name).is_some();
                bake_structured_comp(
                    project,
                    composition,
                    &composition.name,
                    options,
                    None,
                    skip_audio,
                    &mut out,
                    &mut seen_audio,
                    &mut stack,
                );
            } else {
                bake_plain_comp(composition, options, &mut out);
            }
        }
        return out;
    }
    let mains: Vec<&AeItem> = compositions
        .iter()
        .copied()
        .filter(|composition| is_structured_main(composition))
        .collect();
    if !mains.is_empty() {
        let mut seen_audio = std::collections::HashSet::new();
        for main in mains {
            let mut stack = std::collections::HashSet::new();
            bake_structured_comp(
                project,
                main,
                &main.name,
                options,
                None,
                false,
                &mut out,
                &mut seen_audio,
                &mut stack,
            );
        }
        return out;
    }
    for composition in compositions {
        bake_plain_comp(composition, options, &mut out);
    }
    out
}

/// Bake an After Effects project into a storyboard: every supported, visible
/// layer of every composition (or of `options.composition`) becomes a sprite,
/// animation or sample, in composition then layer order.
pub fn from_ae_project(project: &AeProject, options: &AeStoryboardOptions) -> Storyboard {
    let mut storyboard = Storyboard::new();
    for baked in bake_ae_layers(project, options) {
        let layer = storyboard.layer(baked.osb_layer);
        match baked.object {
            BakedObject::Sprite(sprite) => {
                layer.add_sprite(*sprite);
            }
            BakedObject::Sample(sample) => {
                layer.create_sample(sample.path, sample.time, sample.volume);
            }
        }
    }
    storyboard
}
