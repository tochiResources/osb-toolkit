#[allow(unused_imports)]
use super::*;

/// Sprites narrower and shorter than this many pixels default to Draft sampling.
pub const DRAFT_SPRITE_SIZE: u32 = 50;

/// The default sampling for a rendered sprite of the given pixel size: Draft
/// when both its width and height are below 50 px, otherwise Bilinear.
pub fn default_sampling_for_size(width: u32, height: u32) -> SamplingMode {
    if width < DRAFT_SPRITE_SIZE && height < DRAFT_SPRITE_SIZE {
        SamplingMode::Draft
    } else {
        SamplingMode::Bilinear
    }
}

fn animation_frame_path(path: &str, frame: usize) -> String {
    let slash = path.rfind(['/', '\\']);
    match path.rfind('.') {
        Some(dot) if slash.is_none_or(|slash| dot > slash) => {
            format!("{}{}{}", &path[..dot], frame, &path[dot..])
        }
        _ => format!("{path}{frame}"),
    }
}

fn resolve_asset_path(root: &str, path: &str) -> String {
    let root = root.trim();
    if root.is_empty() {
        return path.to_string();
    }
    let windows = root.contains('\\') || (root.len() >= 2 && root.as_bytes().get(1) == Some(&b':'));
    let separator = if windows { '\\' } else { '/' };
    let normalize = |value: &str| {
        if windows {
            value.replace('/', "\\")
        } else {
            value.replace('\\', "/")
        }
    };
    let path = normalize(path);
    let is_absolute =
        path.starts_with(separator) || (windows && path.as_bytes().get(1) == Some(&b':'));
    if is_absolute {
        return path;
    }
    let root = normalize(root);
    let root = root.trim_end_matches(separator);
    let relative = path.trim_start_matches(separator);
    if root.is_empty() {
        if windows {
            relative.to_string()
        } else {
            format!("{separator}{relative}")
        }
    } else {
        format!("{root}{separator}{relative}")
    }
}

fn sprite_dimensions(
    sprite: &OsbSprite,
    mapset_path: Option<&str>,
    cache: &mut HashMap<String, Option<(u32, u32)>>,
) -> Option<(u32, u32)> {
    let root = mapset_path.map(str::trim).filter(|root| !root.is_empty())?;
    let relative = if sprite.animation.is_some() {
        animation_frame_path(&sprite.texture_path, 0)
    } else {
        sprite.texture_path.clone()
    };
    let resolved = resolve_asset_path(root, &relative);
    *cache.entry(resolved.clone()).or_insert_with(|| {
        crate::assets::Bitmap::from_file(&resolved)
            .map(|bitmap| (bitmap.width.round() as u32, bitmap.height.round() as u32))
    })
}

fn default_layer_sampling(
    sprite: &OsbSprite,
    mapset_path: Option<&str>,
    cache: &mut HashMap<String, Option<(u32, u32)>>,
) -> SamplingMode {
    sprite_dimensions(sprite, mapset_path, cache)
        .map(|(width, height)| default_sampling_for_size(width, height))
        .unwrap_or(SamplingMode::Bilinear)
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
/// same-start commands, and order each channel by time. A channel's first
/// command stays beside a longer same-start one when it starts from another
/// value: osu! holds that start value before the sprite's first command.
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
            let first = out.len() == 1;
            if let Some(last) = out.last_mut() {
                if last.start_time == command.start_time {
                    if first && last.start_value != command.start_value {
                        out.push(command);
                        continue;
                    }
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
    let mut dimension_cache: HashMap<String, Option<(u32, u32)>> = HashMap::new();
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
        let sampling = match options.sampling {
            Some(_) => None,
            None => sprite.as_ref().map(|sprite| {
                default_layer_sampling(sprite, options.mapset_path.as_deref(), &mut dimension_cache)
            }),
        };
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
            sampling,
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
        sampling: options.sampling,
    }
}
