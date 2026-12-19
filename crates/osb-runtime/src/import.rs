//! Storyboard import planning and After Effects project baking.
//!
//! - [`plan`] turns a storyboard into an [`ImportPlan`]: the layers a host (After
//!   Effects) materializes, with clean command lists, each layer's visibility
//!   window, sprite reuse, the widescreen x shift, the negative-time shift and
//!   one composition per osu! layer ([`structure`]).
//! - [`estimate`] models how long a host takes to materialize a plan.
//! - [`from_ae_project`] bakes an [`AeProject`] into a storyboard: one sprite,
//!   animation or sample per supported layer, commands from its keyframes.

use std::collections::HashMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::after_effects::{AeChannel, AeKeyframe, AeLayer, AeLayerType, AeProject};
use crate::animations::OsbEasing;
use crate::math::{Color4, Vec2};
use crate::storyboarding::{
    Command, CommandType, CommandValue, ExportItemOwned, OsbLayer, OsbLoopType, OsbSample,
    OsbSprite, ParameterType, Storyboard,
};

/// osu!'s widescreen storyboard width.
pub const OSB_WIDTH: f64 = 854.0;
/// osu!'s storyboard height.
pub const OSB_HEIGHT: f64 = 480.0;
/// The 4:3 playfield width storyboard coordinates are authored in.
pub const OSB_PLAYFIELD_WIDTH: f64 = 640.0;

/// The osu! storyboard layers, back (drawn first) to front.
pub const OSB_LAYER_ORDER: [OsbLayer; 5] = [
    OsbLayer::Background,
    OsbLayer::Fail,
    OsbLayer::Pass,
    OsbLayer::Foreground,
    OsbLayer::Overlay,
];

/// Options for [`plan`].
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct ImportPlanOptions {
    /// The composition (base) name; `Storyboard Import` by default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub composition: Option<String>,
    /// The composition width; 854 by default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<f64>,
    /// The composition height; 480 by default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<f64>,
    /// Prefix each layer name with its storyboard layer (`[Background] bg`).
    pub prefix_layer: bool,
    /// Place the mapset audio so the storyboard can be synced.
    pub include_audio: bool,
    /// The audio path (relative to the mapset), used with `includeAudio`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_path: Option<String>,
    /// Merge layers that share a sprite when their active intervals do not overlap.
    pub reuse_sprites: bool,
}

/// What an import layer is.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum ImportLayerKind {
    /// A sprite.
    #[default]
    Sprite,
    /// An animation.
    Animation,
    /// A sound sample.
    Sample,
}

/// When a layer is visible: from its first command time to its last command
/// time (a command's end defaults to its start; loops span all their
/// iterations). A layer with no span is never visible.
#[derive(Debug, Clone, Copy, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct VisibilityWindow {
    /// The first command time in milliseconds.
    pub start: f64,
    /// The last command time in milliseconds.
    pub end: f64,
    /// Whether the span is non-empty.
    pub visible: bool,
}

/// The mapset audio placed in every composition.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportAudio {
    /// The audio path (relative to the mapset).
    pub path: String,
    /// The volume (`0..=100`).
    pub volume: f64,
    /// The time the audio starts at, in composition milliseconds.
    pub time: f64,
}

/// One composition per non-empty osu! layer, in z-order.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportLayerGroup {
    /// The osu! layer.
    pub osb_layer: OsbLayer,
    /// The composition name, e.g. `(Background) 37292 Chata - Remind`.
    pub name: String,
    /// Indices into the plan's layers, in plan order (samples excluded).
    pub layers: Vec<usize>,
}

/// The composition structure of a plan.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportStructure {
    /// The base name.
    pub base: String,
    /// The main composition name, e.g. `(Main) <base>`.
    pub main: String,
    /// The project bin the layer compositions live in, e.g. `<base> (Layers)`.
    pub layers_bin: String,
    /// One group per non-empty osu! layer, back to front.
    pub groups: Vec<ImportLayerGroup>,
    /// Indices of the sample layers.
    pub samples: Vec<usize>,
    /// The samples composition name, e.g. `(Samples) <base>`.
    pub samples_name: String,
}

/// One planned host layer.
#[derive(Debug, Clone, PartialEq)]
pub struct ImportLayer {
    /// The host layer name.
    pub name: String,
    /// What the layer is.
    pub kind: ImportLayerKind,
    /// The osu! layer it came from.
    pub osb_layer: OsbLayer,
    /// The sprite or animation (with its cleaned commands), for those kinds.
    pub sprite: Option<OsbSprite>,
    /// The sample, for samples.
    pub sample: Option<OsbSample>,
    /// The layer's visibility window.
    pub visibility: VisibilityWindow,
}

/// A storyboard import plan.
#[derive(Debug, Clone, PartialEq)]
pub struct ImportPlan {
    /// The composition (base) name.
    pub composition: String,
    /// The composition width.
    pub width: f64,
    /// The composition height.
    pub height: f64,
    /// The planned layers, in storyboard draw order.
    pub layers: Vec<ImportLayer>,
    /// The audio, when requested.
    pub audio: Option<ImportAudio>,
    /// The content duration in milliseconds.
    pub duration: f64,
    /// The shift applied so no command is before 0 (the audio starts here).
    pub time_offset: f64,
    /// One composition per osu! layer.
    pub structure: ImportStructure,
}

/// The asset base name: the file name without directory or extension.
pub fn asset_name(path: &str) -> String {
    let base = path.rsplit(['/', '\\']).next().unwrap_or(path);
    match base.rfind('.') {
        Some(dot) if dot > 0 => base[..dot].to_string(),
        _ => base.to_string(),
    }
}

/// The storyboard base name for a mapset folder and optional metadata:
/// `<mapsetId> <artist> - <title>` (the id is omitted for unsubmitted maps, and
/// artist/title fall back to the folder name).
pub fn base_name(mapset: &str, artist: Option<&str>, title: Option<&str>) -> String {
    let trimmed = mapset.trim();
    let id: String = trimmed.chars().take_while(char::is_ascii_digit).collect();
    let cleaned = trimmed[id.len()..].trim();
    let artist_title = match (
        artist.filter(|a| !a.is_empty()),
        title.filter(|t| !t.is_empty()),
    ) {
        (Some(artist), Some(title)) => format!("{artist} - {title}"),
        _ if !cleaned.is_empty() => cleaned.to_string(),
        _ => "Storyboard Import".to_string(),
    };
    if id.is_empty() {
        artist_title
    } else {
        format!("{id} {artist_title}")
    }
}

fn group_span(commands: &HashMap<CommandType, Vec<Command>>) -> Option<(f64, f64)> {
    let mut start = f64::INFINITY;
    let mut end = f64::NEG_INFINITY;
    for command in commands.values().flatten() {
        start = start.min(command.start_time);
        end = end.max(command.end_time.max(command.start_time));
    }
    start.is_finite().then_some((start, end))
}

/// A sprite's visibility window (triggers are ignored: they fire on hit objects).
pub fn visibility(sprite: &OsbSprite) -> VisibilityWindow {
    let mut start = f64::INFINITY;
    let mut end = f64::NEG_INFINITY;
    if let Some((first, last)) = group_span(sprite.commands()) {
        start = start.min(first);
        end = end.max(last);
    }
    for group in sprite.loops() {
        let Some((first, last)) = group_span(group.commands()) else {
            continue;
        };
        // osu! restarts the loop body after its latest end, so the loop spans
        // `count` periods of the (relative) child end.
        if first < last || last > 0.0 {
            let loop_end = group.start_time + last * f64::from(group.count.max(1));
            start = start.min(group.start_time);
            end = end.max(loop_end);
        }
    }
    if !start.is_finite() {
        return VisibilityWindow::default();
    }
    VisibilityWindow {
        start,
        end,
        visible: start < end,
    }
}

/// Clean a command map: drop exact duplicates, keep the longest of several
/// same-start commands, and order each channel by time.
fn normalize(commands: &mut HashMap<CommandType, Vec<Command>>) {
    for list in commands.values_mut() {
        let mut unique: Vec<Command> = Vec::with_capacity(list.len());
        for command in list.drain(..) {
            if !unique.contains(&command) {
                unique.push(command);
            }
        }
        unique.sort_by(|a, b| {
            a.start_time
                .total_cmp(&b.start_time)
                .then(a.end_time.total_cmp(&b.end_time))
        });
        let mut out: Vec<Command> = Vec::with_capacity(unique.len());
        for command in unique {
            if let Some(last) = out.last_mut() {
                if last.start_time == command.start_time {
                    if command.end_time >= last.end_time {
                        *last = command;
                    }
                    continue;
                }
            }
            out.push(command);
        }
        *list = out;
    }
}

fn normalize_sprite(sprite: &mut OsbSprite) {
    normalize(sprite.commands_mut());
    for group in sprite.loops_mut() {
        normalize(group.commands_mut());
    }
    for group in sprite.triggers_mut() {
        normalize(group.commands_mut());
    }
}

fn shift_x(commands: &mut HashMap<CommandType, Vec<Command>>, offset: f64) {
    for (kind, list) in commands.iter_mut() {
        for command in list {
            match kind {
                CommandType::Move => {
                    for value in [&mut command.start_value, &mut command.end_value] {
                        if let CommandValue::Vector2(point) = value {
                            point.x += offset;
                        }
                    }
                }
                CommandType::MoveX => {
                    for value in [&mut command.start_value, &mut command.end_value] {
                        if let CommandValue::Scalar(x) = value {
                            *x += offset;
                        }
                    }
                }
                _ => {}
            }
        }
    }
}

fn shift_sprite_x(sprite: &mut OsbSprite, offset: f64) {
    sprite.initial_position.x += offset;
    shift_x(sprite.commands_mut(), offset);
    for group in sprite.loops_mut() {
        shift_x(group.commands_mut(), offset);
    }
    for group in sprite.triggers_mut() {
        shift_x(group.commands_mut(), offset);
    }
}

/// Shift every top-level command and group by `shift` ms. Loop and trigger
/// children are relative to their group, so they are left alone.
fn shift_sprite_time(sprite: &mut OsbSprite, shift: f64) {
    for command in sprite.commands_mut().values_mut().flatten() {
        command.start_time += shift;
        command.end_time += shift;
    }
    for group in sprite.loops_mut() {
        group.start_time += shift;
        group.end_time += shift;
    }
    for group in sprite.triggers_mut() {
        group.start_time += shift;
        group.end_time += shift;
    }
}

fn reuse_key(layer: &ImportLayer) -> Option<String> {
    let sprite = layer.sprite.as_ref()?;
    Some(format!(
        "{:?}:{}:{:?}:{}:{}",
        layer.kind,
        sprite.texture_path,
        sprite.origin,
        sprite.initial_position.x,
        sprite.initial_position.y
    ))
}

fn has_commands(sprite: &OsbSprite) -> bool {
    sprite.commands().values().any(|list| !list.is_empty())
        || !sprite.loops().is_empty()
        || !sprite.triggers().is_empty()
}

fn merge_bucket(mut bucket: Vec<ImportLayer>) -> ImportLayer {
    let count = bucket.len();
    let mut first = bucket.remove(0);
    let mut previous_end = first.visibility.end;
    {
        let target = first.sprite.as_mut().unwrap();
        for mut layer in bucket {
            let source = layer.sprite.as_mut().unwrap();
            // Hide exactly at the previous window's end and re-show on this one.
            target.fade(previous_end, previous_end, 0.0, 0.0, OsbEasing::None);
            target.fade(
                layer.visibility.start,
                layer.visibility.start,
                1.0,
                1.0,
                OsbEasing::None,
            );
            for (kind, list) in source.take_commands() {
                for command in list {
                    target.push_command(kind, command);
                }
            }
            for group in source.take_loops() {
                target.push_loop(group);
            }
            for group in source.take_triggers() {
                target.push_trigger(group);
            }
            previous_end = layer.visibility.end;
        }
        normalize_sprite(target);
    }
    first.name = format!("{} (+{})", first.name, count - 1);
    first.visibility = visibility(first.sprite.as_ref().unwrap());
    first
}

/// Merge non-overlapping same-sprite layers into single layers.
fn merge_reusable(layers: Vec<ImportLayer>) -> Vec<ImportLayer> {
    let mut order: Vec<String> = Vec::new();
    let mut groups: HashMap<String, Vec<ImportLayer>> = HashMap::new();
    let mut out = Vec::new();
    for layer in layers {
        match reuse_key(&layer) {
            Some(key) => {
                if !groups.contains_key(&key) {
                    order.push(key.clone());
                }
                groups.entry(key).or_default().push(layer);
            }
            None => out.push(layer),
        }
    }
    let mut merged = Vec::new();
    for key in order {
        let group = groups.remove(&key).unwrap();
        let (mut timed, spanning): (Vec<_>, Vec<_>) = group
            .into_iter()
            .partition(|layer| layer.sprite.as_ref().is_some_and(has_commands));
        timed.sort_by(|a, b| a.visibility.start.total_cmp(&b.visibility.start));
        let mut buckets: Vec<Vec<ImportLayer>> = Vec::new();
        for layer in timed {
            match buckets
                .iter_mut()
                .find(|bucket| bucket.last().unwrap().visibility.end <= layer.visibility.start)
            {
                Some(bucket) => bucket.push(layer),
                None => buckets.push(vec![layer]),
            }
        }
        for bucket in buckets {
            merged.push(if bucket.len() == 1 {
                bucket.into_iter().next().unwrap()
            } else {
                merge_bucket(bucket)
            });
        }
        merged.extend(spanning);
    }
    merged.extend(out);
    merged
}

/// Group a plan's layers into one composition per osu! layer.
pub fn structure(base: &str, layers: &[(ImportLayerKind, OsbLayer)]) -> ImportStructure {
    let samples: Vec<usize> = layers
        .iter()
        .enumerate()
        .filter(|(_, (kind, _))| *kind == ImportLayerKind::Sample)
        .map(|(index, _)| index)
        .collect();
    let groups = OSB_LAYER_ORDER
        .iter()
        .filter_map(|osb_layer| {
            let members: Vec<usize> = layers
                .iter()
                .enumerate()
                .filter(|(_, (kind, layer))| *kind != ImportLayerKind::Sample && layer == osb_layer)
                .map(|(index, _)| index)
                .collect();
            (!members.is_empty()).then(|| ImportLayerGroup {
                osb_layer: *osb_layer,
                name: format!("({}) {base}", osb_layer.name()),
                layers: members,
            })
        })
        .collect();
    ImportStructure {
        base: base.to_string(),
        main: format!("(Main) {base}"),
        layers_bin: format!("{base} (Layers)"),
        groups,
        samples,
        samples_name: format!("(Samples) {base}"),
    }
}

/// Build an import plan from a storyboard.
pub fn plan(storyboard: &Storyboard, options: &ImportPlanOptions) -> ImportPlan {
    let mut layers: Vec<ImportLayer> = storyboard
        .resolved_export_items()
        .into_iter()
        .enumerate()
        .map(|(index, item)| {
            let (osb_layer, kind, path, name, sprite, sample) = match item {
                ExportItemOwned::Sprite { layer, sprite } => {
                    let mut sprite = *sprite;
                    normalize_sprite(&mut sprite);
                    let kind = if sprite.animation.is_some() {
                        ImportLayerKind::Animation
                    } else {
                        ImportLayerKind::Sprite
                    };
                    (
                        layer,
                        kind,
                        sprite.texture_path.clone(),
                        sprite.name.clone(),
                        Some(sprite),
                        None,
                    )
                }
                ExportItemOwned::Sample { layer, sample } => (
                    layer,
                    ImportLayerKind::Sample,
                    sample.path.clone(),
                    String::new(),
                    None,
                    Some(sample),
                ),
            };
            let mut base = if name.is_empty() {
                asset_name(&path)
            } else {
                name
            };
            if base.is_empty() {
                base = format!("{kind:?} {}", index + 1);
            }
            let name = if options.prefix_layer {
                format!("[{}] {base}", osb_layer.name())
            } else {
                base
            };
            let visibility = sprite.as_ref().map(visibility).unwrap_or_default();
            ImportLayer {
                name,
                kind,
                osb_layer,
                sprite,
                sample,
                visibility,
            }
        })
        .collect();

    if options.reuse_sprites {
        layers = merge_reusable(layers);
    }

    // The storyboard is authored in the 640x480 playfield; a wider composition
    // is centred on it.
    let width = options.width.unwrap_or(OSB_WIDTH);
    let offset_x = (width - OSB_PLAYFIELD_WIDTH) / 2.0;
    if offset_x != 0.0 {
        for sprite in layers.iter_mut().filter_map(|layer| layer.sprite.as_mut()) {
            shift_sprite_x(sprite, offset_x);
        }
    }

    // Compositions cannot start before 0: shift everything so the earliest
    // command (or sample) is at 0, and start the audio there.
    let mut min_time = f64::INFINITY;
    for layer in &layers {
        if layer.visibility.visible {
            min_time = min_time.min(layer.visibility.start);
        }
        if let Some(sample) = &layer.sample {
            min_time = min_time.min(sample.time);
        }
    }
    let time_offset = if min_time.is_finite() && min_time < 0.0 {
        -min_time
    } else {
        0.0
    };
    if time_offset > 0.0 {
        for layer in &mut layers {
            if let Some(sprite) = layer.sprite.as_mut() {
                shift_sprite_time(sprite, time_offset);
                layer.visibility = visibility(sprite);
            }
            if let Some(sample) = layer.sample.as_mut() {
                sample.time += time_offset;
            }
        }
    }

    let mut duration = time_offset;
    for layer in &layers {
        if layer.visibility.visible {
            duration = duration.max(layer.visibility.end);
        }
        if let Some(sample) = &layer.sample {
            duration = duration.max(sample.time);
        }
    }

    let audio = match (&options.audio_path, options.include_audio) {
        (Some(path), true) => Some(ImportAudio {
            path: path.clone(),
            volume: 100.0,
            time: time_offset,
        }),
        _ => None,
    };

    let composition = options
        .composition
        .clone()
        .unwrap_or_else(|| "Storyboard Import".to_string());
    let kinds: Vec<(ImportLayerKind, OsbLayer)> = layers
        .iter()
        .map(|layer| (layer.kind, layer.osb_layer))
        .collect();
    ImportPlan {
        structure: structure(&composition, &kinds),
        composition,
        width,
        height: options.height.unwrap_or(OSB_HEIGHT),
        layers,
        audio,
        duration,
        time_offset,
    }
}

// ---------------------------------------------------------------------------
// Cost estimate
// ---------------------------------------------------------------------------

/// The layer count of one estimated composition.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportEstimateComposition {
    /// The composition name.
    pub name: String,
    /// Its direct layers (a nested sub-composition counts as one).
    pub layers: usize,
}

/// The approximate cost of materializing a plan in After Effects.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportEstimate {
    /// Sprite and animation layers (samples excluded).
    pub layers: usize,
    /// Commands applied, with loop bodies expanded.
    pub commands: usize,
    /// Distinct asset files referenced.
    pub assets: usize,
    /// Sound samples.
    pub samples: usize,
    /// Every composition (layer compositions, sub-compositions, samples, main).
    pub compositions: usize,
    /// The largest composition: the main driver of the quadratic insertion cost.
    pub largest_composition: usize,
    /// Each composition's layer count.
    pub per_composition: Vec<ImportEstimateComposition>,
    /// The estimated wall-clock seconds.
    pub estimated_seconds: f64,
    /// The estimate as a short human duration (`45s`, `1m 20s`, `1h 5m`).
    pub estimated_text: String,
}

/// The commands a sprite applies, loop bodies counted per iteration
/// (parameter commands and triggers are free).
pub fn count_commands(sprite: &OsbSprite) -> usize {
    let count = |commands: &HashMap<CommandType, Vec<Command>>| {
        commands
            .iter()
            .filter(|(kind, _)| **kind != CommandType::Parameter)
            .map(|(_, list)| list.len())
            .sum::<usize>()
    };
    let mut total = count(sprite.commands());
    for group in sprite.loops() {
        total += group.count.max(1) as usize * count(group.commands());
    }
    total
}

const BASE_SECONDS: f64 = 2.0;
const PER_COMMAND_SECONDS: f64 = 0.0025;
const PER_LAYER_SECONDS: f64 = 0.02;
const PER_INSERT_SECONDS: f64 = 0.00015;
const PER_ASSET_SECONDS: f64 = 0.03;
const PER_COMPOSITION_SECONDS: f64 = 0.05;

/// One layer's estimate input.
#[derive(Debug, Clone, Copy)]
pub struct EstimateLayer<'a> {
    /// What the layer is.
    pub kind: ImportLayerKind,
    /// The osu! layer.
    pub osb_layer: OsbLayer,
    /// The asset path.
    pub path: &'a str,
    /// The commands it applies ([`count_commands`]).
    pub commands: usize,
}

/// Estimate the host cost of importing `layers` into compositions named after
/// `base`, at most `max_layers_per_comp` layers per composition (0 = no cap).
/// Calibrated against a headless After Effects host: command application,
/// quadratic layer insertion per composition, footage import and composition
/// setup dominate.
pub fn estimate(
    base: &str,
    layers: &[EstimateLayer<'_>],
    max_layers_per_comp: usize,
) -> ImportEstimate {
    let kinds: Vec<(ImportLayerKind, OsbLayer)> = layers
        .iter()
        .map(|layer| (layer.kind, layer.osb_layer))
        .collect();
    let structure = structure(base, &kinds);

    let mut visual = 0;
    let mut commands = 0;
    let mut seen: Vec<String> = Vec::new();
    for layer in layers {
        if layer.kind == ImportLayerKind::Sample {
            continue;
        }
        visual += 1;
        commands += layer.commands;
        let key = layer.path.to_lowercase();
        if !key.is_empty() && !seen.contains(&key) {
            seen.push(key);
        }
    }

    let mut per_composition = Vec::new();
    let mut insert_work = 0usize;
    let mut largest = 0usize;
    let mut note = |name: String, count: usize| {
        insert_work += count * count;
        largest = largest.max(count);
        per_composition.push(ImportEstimateComposition {
            name,
            layers: count,
        });
    };
    for group in &structure.groups {
        let total = group.layers.len();
        let chunks = if max_layers_per_comp == 0 || total <= max_layers_per_comp {
            vec![total]
        } else {
            (0..total)
                .step_by(max_layers_per_comp)
                .map(|start| (total - start).min(max_layers_per_comp))
                .collect()
        };
        // The layer composition holds the first chunk plus one nested
        // sub-composition per overflow chunk.
        note(group.name.clone(), chunks[0] + (chunks.len() - 1));
        for (index, chunk) in chunks.iter().enumerate().skip(1) {
            note(format!("{} {}", group.name, index + 1), *chunk);
        }
    }
    if !structure.samples.is_empty() {
        note(structure.samples_name.clone(), structure.samples.len());
    }
    let compositions = per_composition.len() + 1;

    let seconds = BASE_SECONDS
        + commands as f64 * PER_COMMAND_SECONDS
        + visual as f64 * PER_LAYER_SECONDS
        + insert_work as f64 * PER_INSERT_SECONDS
        + seen.len() as f64 * PER_ASSET_SECONDS
        + compositions as f64 * PER_COMPOSITION_SECONDS;
    let estimated_seconds = seconds.round();
    ImportEstimate {
        layers: visual,
        commands,
        assets: seen.len(),
        samples: structure.samples.len(),
        compositions,
        largest_composition: largest,
        per_composition,
        estimated_seconds,
        estimated_text: format_duration(estimated_seconds),
    }
}

/// `45s` / `1m 20s` / `1h 5m`: a short human duration.
pub fn format_duration(seconds: f64) -> String {
    let total = seconds.round().max(0.0) as u64;
    if total < 60 {
        return format!("{total}s");
    }
    let minutes = total / 60;
    let rest = total % 60;
    if minutes < 60 {
        return if rest == 0 {
            format!("{minutes}m")
        } else {
            format!("{minutes}m {rest}s")
        };
    }
    format!("{}h {}m", minutes / 60, minutes % 60)
}

// ---------------------------------------------------------------------------
// After Effects project -> storyboard
// ---------------------------------------------------------------------------

/// Options for [`from_ae_project`].
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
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
}

fn channel<'a>(layer: &'a AeLayer, property: &str, axis: &str) -> &'a [AeKeyframe] {
    layer
        .channels
        .iter()
        .find(|channel: &&AeChannel| channel.property == property && channel.axis == axis)
        .map(|channel| channel.keyframes.as_slice())
        .unwrap_or(&[])
}

/// `(start, end)` keyframe pairs; a single keyframe is a static command.
fn segments(keys: &[AeKeyframe]) -> Vec<(&AeKeyframe, Option<&AeKeyframe>)> {
    match keys.len() {
        0 => Vec::new(),
        1 => vec![(&keys[0], None)],
        _ => keys
            .windows(2)
            .map(|pair| (&pair[0], Some(&pair[1])))
            .collect(),
    }
}

fn parse_hex_color(text: Option<&str>) -> Color4 {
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
fn push_segment(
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

fn scalar_commands(sprite: &mut OsbSprite, kind: CommandType, keys: &[AeKeyframe]) {
    for (start, end) in segments(keys) {
        push_segment(sprite, kind, start, end, |key| {
            CommandValue::Scalar(key.value)
        });
    }
}

fn color_commands(sprite: &mut OsbSprite, keys: &[AeKeyframe]) {
    for (start, end) in segments(keys) {
        push_segment(sprite, CommandType::Color, start, end, |key| {
            CommandValue::Color(parse_hex_color(key.text.as_deref()))
        });
    }
}

/// Whether two axes' segments line up in time.
fn axes_align(x: &[AeKeyframe], y: &[AeKeyframe]) -> bool {
    !x.is_empty() && x.len() == y.len() && x.iter().zip(y).all(|(a, b)| a.time == b.time)
}

fn vector_commands(sprite: &mut OsbSprite, kind: CommandType, x: &[AeKeyframe], y: &[AeKeyframe]) {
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

fn resolve_path(layer: &AeLayer, options: &AeStoryboardOptions) -> String {
    let raw = layer.path.clone().unwrap_or_else(|| layer.name.clone());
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

fn bake_layer(layer: &AeLayer, options: &AeStoryboardOptions) -> (OsbLayer, BakedObject) {
    let path = resolve_path(layer, options);
    let osb_layer = layer
        .osb_layer
        .or(options.default_layer)
        .unwrap_or(OsbLayer::Background);

    if layer.layer_type == AeLayerType::Audio {
        return (
            osb_layer,
            BakedObject::Sample(OsbSample {
                path,
                time: layer.start_time,
                volume: 100.0,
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

/// Bake every supported, visible layer of every composition (or of
/// `options.composition`), in composition then layer order.
pub fn bake_ae_layers(project: &AeProject, options: &AeStoryboardOptions) -> Vec<BakedLayer> {
    let mut out = Vec::new();
    for composition in project.compositions() {
        if options
            .composition
            .as_ref()
            .is_some_and(|name| *name != composition.name)
        {
            continue;
        }
        for layer in &composition.layers {
            if !layer.layer_type.is_supported() || (!options.include_invisible && !layer.visible) {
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

#[cfg(test)]
mod tests {
    use super::*;

    fn sprite_with(commands: &[(f64, f64)]) -> OsbSprite {
        let mut sprite = OsbSprite::new("sb/a.png", crate::storyboarding::OsbOrigin::Centre);
        for (start, end) in commands {
            sprite.fade(*start, *end, 0.0, 1.0, OsbEasing::None);
        }
        sprite
    }

    #[test]
    fn names_assets_and_bases() {
        assert_eq!(asset_name("sb/dir\\light.png"), "light");
        assert_eq!(asset_name(".hidden"), ".hidden");
        assert_eq!(
            base_name("37292 Chata - Remind", Some("Chata"), Some("Remind (TV)")),
            "37292 Chata - Remind (TV)"
        );
        assert_eq!(
            base_name("37292 Chata - Remind", None, None),
            "37292 Chata - Remind"
        );
        assert_eq!(base_name("beatmap-x", None, None), "beatmap-x");
        assert_eq!(base_name("", None, None), "Storyboard Import");
    }

    #[test]
    fn resolves_visibility_windows() {
        assert!(!visibility(&sprite_with(&[])).visible);
        assert!(!visibility(&sprite_with(&[(100.0, 100.0)])).visible);
        let window = visibility(&sprite_with(&[(0.0, 0.0), (500.0, 500.0)]));
        assert_eq!(
            (window.start, window.end, window.visible),
            (0.0, 500.0, true)
        );
        let mut looped = sprite_with(&[]);
        looped.start_loop_group(1000.0, 4.0);
        looped.fade(0.0, 250.0, 0.0, 1.0, OsbEasing::None);
        looped.end_group();
        let window = visibility(&looped);
        assert_eq!((window.start, window.end), (1000.0, 2000.0));
    }

    #[test]
    fn normalizes_duplicate_and_same_start_commands() {
        let mut sprite =
            sprite_with(&[(100.0, 200.0), (100.0, 200.0), (0.0, 50.0), (100.0, 400.0)]);
        normalize_sprite(&mut sprite);
        let fades: Vec<(f64, f64)> = sprite.commands()[&CommandType::Fade]
            .iter()
            .map(|command| (command.start_time, command.end_time))
            .collect();
        assert_eq!(fades, [(0.0, 50.0), (100.0, 400.0)]);
    }

    fn storyboard() -> Storyboard {
        let mut storyboard = Storyboard::new();
        let layer = storyboard.layer(OsbLayer::Foreground);
        layer
            .create_sprite_at(
                "sb/dot.png",
                crate::storyboarding::OsbOrigin::Centre,
                Vec2::new(0.0, 0.0),
            )
            .move_(
                -500.0,
                0.0,
                Vec2::new(0.0, 0.0),
                Vec2::new(100.0, 0.0),
                OsbEasing::None,
            );
        layer
            .create_sprite_at(
                "sb/dot.png",
                crate::storyboarding::OsbOrigin::Centre,
                Vec2::new(0.0, 0.0),
            )
            .fade(1000.0, 2000.0, 0.0, 1.0, OsbEasing::None);
        storyboard
            .layer(OsbLayer::Background)
            .create_sample("sb/hit.wav", 300.0, 80.0);
        storyboard
    }

    #[test]
    fn plans_shifts_and_structures_layers() {
        let plan = plan(
            &storyboard(),
            &ImportPlanOptions {
                composition: Some("Map".into()),
                include_audio: true,
                audio_path: Some("audio.mp3".into()),
                ..Default::default()
            },
        );
        assert_eq!(plan.time_offset, 500.0);
        assert_eq!(plan.duration, 2500.0);
        assert_eq!(plan.audio.as_ref().unwrap().time, 500.0);
        // Draw order: the Background sample comes first.
        assert_eq!(plan.layers[0].kind, ImportLayerKind::Sample);
        let first = plan.layers[1].sprite.as_ref().unwrap();
        // Widescreen: x shifted by (854 - 640) / 2; time shifted by 500.
        let command = &first.commands()[&CommandType::Move][0];
        assert_eq!(command.start_time, 0.0);
        assert_eq!(
            command.start_value,
            CommandValue::Vector2(Vec2::new(107.0, 0.0))
        );
        assert_eq!(plan.layers[1].name, "dot");
        assert_eq!(plan.structure.groups.len(), 1);
        assert_eq!(plan.structure.groups[0].name, "(Foreground) Map");
        assert_eq!(plan.structure.groups[0].layers, [1, 2]);
        assert_eq!(plan.structure.samples, [0]);
        assert_eq!(plan.structure.main, "(Main) Map");
    }

    #[test]
    fn reuses_sprites_with_non_overlapping_windows() {
        let plan = plan(
            &storyboard(),
            &ImportPlanOptions {
                reuse_sprites: true,
                ..Default::default()
            },
        );
        assert_eq!(plan.layers.len(), 2);
        assert_eq!(plan.layers[0].name, "dot (+1)");
        let fades = &plan.layers[0].sprite.as_ref().unwrap().commands()[&CommandType::Fade];
        // The hide at the first window's end and the re-show at the second's start.
        assert!(fades
            .iter()
            .any(|f| f.start_value == CommandValue::Scalar(0.0) && f.start_time == f.end_time));
    }

    #[test]
    fn estimates_and_formats() {
        let layers: Vec<EstimateLayer<'_>> = (0..120)
            .map(|_| EstimateLayer {
                kind: ImportLayerKind::Sprite,
                osb_layer: OsbLayer::Foreground,
                path: "sb/a.png",
                commands: 10,
            })
            .collect();
        let uncapped = estimate("Map", &layers, 0);
        let capped = estimate("Map", &layers, 50);
        assert_eq!(uncapped.layers, 120);
        assert_eq!(uncapped.commands, 1200);
        assert_eq!(uncapped.assets, 1);
        assert_eq!(uncapped.largest_composition, 120);
        // 50 layers plus the two overflow sub-compositions.
        assert_eq!(capped.largest_composition, 52);
        assert!(capped.compositions > uncapped.compositions);
        assert!(capped.estimated_seconds < uncapped.estimated_seconds);
        assert_eq!(format_duration(45.0), "45s");
        assert_eq!(format_duration(80.0), "1m 20s");
        assert_eq!(format_duration(120.0), "2m");
        assert_eq!(format_duration(3900.0), "1h 5m");
    }
}
