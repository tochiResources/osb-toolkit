#[allow(unused_imports)]
use super::*;

use std::cmp::{Ordering, Reverse};
use std::collections::BinaryHeap;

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

pub(super) fn group_span(commands: &HashMap<CommandType, Vec<Command>>) -> Option<(f64, f64)> {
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
pub(super) fn normalize(commands: &mut HashMap<CommandType, Vec<Command>>) {
    for list in commands.values_mut() {
        // Sorting by start/end makes same-start commands adjacent and preserves
        // the original relative order for ties (stable sort), replacing the
        // former quadratic exact-duplicate scan.
        list.sort_by(|a, b| {
            a.start_time
                .total_cmp(&b.start_time)
                .then(a.end_time.total_cmp(&b.end_time))
        });
        let mut out: Vec<Command> = Vec::with_capacity(list.len());
        for command in list.drain(..) {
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

pub(super) fn normalize_sprite(sprite: &mut OsbSprite) {
    normalize(sprite.commands_mut());
    for group in sprite.loops_mut() {
        normalize(group.commands_mut());
    }
    for group in sprite.triggers_mut() {
        normalize(group.commands_mut());
    }
}

pub(super) fn shift_x(commands: &mut HashMap<CommandType, Vec<Command>>, offset: f64) {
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

pub(super) fn shift_sprite_x(sprite: &mut OsbSprite, offset: f64) {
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
pub(super) fn shift_sprite_time(sprite: &mut OsbSprite, shift: f64) {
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

pub(super) fn reuse_key(layer: &ImportLayer) -> Option<String> {
    let sprite = layer.sprite.as_ref()?;
    // Sprites only merge within one osu! layer: merging across layers would
    // drop the other layer's group. Everything that affects a sprite's static
    // rendering state, metadata or timeline identity must also match, because
    // a merged sprite keeps the first layer's state while combining commands.
    let state = (
        layer.kind,
        layer.osb_layer,
        sprite.texture_path.as_str(),
        sprite.origin,
        sprite.anchor_point,
        sprite.initial_position,
        sprite.initial_scale,
        sprite.initial_rotation,
        sprite.initial_opacity,
        sprite.initial_color,
        sprite.additive,
        sprite.flip_h,
    );
    let timeline = (
        sprite.flip_v,
        sprite.animation,
        &sprite.effects,
        &sprite.texture_swaps,
        &sprite.active_spans,
        sprite.command_split_threshold,
    );
    Some(format!("{state:?}:{timeline:?}"))
}

pub(super) fn has_commands(sprite: &OsbSprite) -> bool {
    sprite.commands().values().any(|list| !list.is_empty())
        || !sprite.loops().is_empty()
        || !sprite.triggers().is_empty()
}

pub(super) fn merge_bucket(mut bucket: Vec<ImportLayer>) -> ImportLayer {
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

/// Bucket end key for the interval-partitioning heap in [`merge_reusable`].
#[derive(Debug, Clone, Copy)]
struct BucketEnd {
    end: f64,
    index: usize,
}

impl PartialEq for BucketEnd {
    fn eq(&self, other: &Self) -> bool {
        self.cmp(other) == Ordering::Equal
    }
}

impl Eq for BucketEnd {}

impl PartialOrd for BucketEnd {
    fn partial_cmp(&self, other: &Self) -> Option<Ordering> {
        Some(self.cmp(other))
    }
}

impl Ord for BucketEnd {
    fn cmp(&self, other: &Self) -> Ordering {
        self.end
            .total_cmp(&other.end)
            .then_with(|| self.index.cmp(&other.index))
    }
}

/// Merge non-overlapping same-sprite layers into single layers.
pub(super) fn merge_reusable(layers: Vec<ImportLayer>) -> Vec<ImportLayer> {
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
        let mut available: BinaryHeap<Reverse<BucketEnd>> = BinaryHeap::new();
        for layer in timed {
            let mut chosen = None;
            while let Some(Reverse(candidate)) = available.peek().copied() {
                if candidate.end <= layer.visibility.start {
                    available.pop();
                    chosen = Some(candidate.index);
                    break;
                }
                // The heap root has the earliest end; no other bucket fits.
                break;
            }
            let index = match chosen {
                Some(index) => index,
                None => {
                    let index = buckets.len();
                    buckets.push(Vec::new());
                    index
                }
            };
            let end = layer.visibility.end;
            buckets[index].push(layer);
            available.push(Reverse(BucketEnd { end, index }));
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

fn kind_label(kind: ImportLayerKind) -> &'static str {
    match kind {
        ImportLayerKind::Sprite => "sprite",
        ImportLayerKind::Animation => "animation",
        ImportLayerKind::Sample => "sample",
    }
}

/// Build an import plan from a borrowed storyboard.
pub fn plan(storyboard: &Storyboard, options: &ImportPlanOptions) -> ImportPlan {
    plan_items(storyboard.resolved_export_items(), options)
}

/// Build an import plan from an owned storyboard.
///
/// When the storyboard has no active group transforms (the common case), its
/// sprites and samples are moved into the plan instead of cloned, avoiding a
/// full second copy of a large storyboard in WASM memory.
pub fn plan_owned(storyboard: Storyboard, options: &ImportPlanOptions) -> ImportPlan {
    if storyboard.has_active_group_transforms() {
        return plan(&storyboard, options);
    }
    plan_items(storyboard.into_export_items(), options)
}

fn plan_items(items: Vec<ExportItemOwned>, options: &ImportPlanOptions) -> ImportPlan {
    let total_items = items.len();
    let tracking = osb_core::progress::active();
    if tracking {
        osb_core::progress::report("plan", 0.0, Some(total_items as f64));
    }
    let mut layers: Vec<ImportLayer> = Vec::with_capacity(total_items);
    for (index, item) in items.into_iter().enumerate() {
        let (osb_layer, kind, path, name, sprite, sample) = match item {
            ExportItemOwned::Sprite { layer, sprite } => {
                let mut sprite = *sprite;
                normalize_sprite(&mut sprite);
                if options.detect_loops {
                    crate::optimize::detect_sprite_loops(&mut sprite);
                }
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
        if tracking {
            osb_core::progress::report_with_message(
                "plan",
                (index + 1) as f64,
                Some(total_items as f64),
                Some(format!(
                    "layer {} · {} \"{}\" · {}",
                    osb_layer.name(),
                    kind_label(kind),
                    path,
                    name
                )),
            );
        }
        layers.push(ImportLayer {
            name,
            kind,
            osb_layer,
            sprite,
            sample,
            visibility,
        });
    }

    if options.reuse_sprites {
        layers = merge_reusable(layers);
        if tracking {
            osb_core::progress::report_with_message(
                "reuse",
                1.0,
                Some(1.0),
                Some(format!("{} layers after reusing sprites", layers.len())),
            );
        }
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
    let structure = structure(&composition, &kinds);
    if tracking {
        let total =
            (structure.groups.len() + usize::from(!structure.samples.is_empty()) + 1) as f64;
        osb_core::progress::report("structure", 0.0, Some(total));
        let mut done = 0usize;
        for group in &structure.groups {
            done += 1;
            osb_core::progress::report_with_message(
                "structure",
                done as f64,
                Some(total),
                Some(format!(
                    "composition {} · {} · {} layers",
                    group.name,
                    group.osb_layer.name(),
                    group.layers.len()
                )),
            );
        }
        if !structure.samples.is_empty() {
            done += 1;
            osb_core::progress::report_with_message(
                "structure",
                done as f64,
                Some(total),
                Some(format!(
                    "composition {} · {} samples",
                    structure.samples_name,
                    structure.samples.len()
                )),
            );
        }
        done += 1;
        osb_core::progress::report_with_message(
            "structure",
            done as f64,
            Some(total),
            Some(format!("composition {} · main", structure.main)),
        );
    }
    ImportPlan {
        structure,
        composition,
        width,
        height: options.height.unwrap_or(OSB_HEIGHT),
        layers,
        audio,
        duration,
        time_offset,
    }
}
