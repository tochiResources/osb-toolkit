//! "Reuse sprite layers": merge instances of the same sprite into one layer
//! without changing what is drawn over what.

#[allow(unused_imports)]
use super::*;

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

/// The nearest layers drawn below and above `j` (exclusive bounds) whose
/// windows overlap `j`'s, looking no further than `low`/`high`. Moving `j`
/// past one of them would flip their stacking order while both are on screen.
fn overlap_bounds(
    windows: &[Option<(f64, f64)>],
    j: usize,
    low: usize,
    high: usize,
) -> (Option<usize>, Option<usize>) {
    let Some((start, end)) = windows[j] else {
        return (None, None);
    };
    let overlaps = |index: usize| {
        windows[index]
            .is_some_and(|(other_start, other_end)| other_start < end && other_end > start)
    };
    let below = (low..j).rev().find(|&index| overlaps(index));
    let above = (j + 1..=high.min(windows.len().saturating_sub(1))).find(|&index| overlaps(index));
    (below, above)
}

/// Merge instances of the same sprite whose windows don't overlap into one
/// layer. A merged layer sits at its first instance's place in the draw order,
/// so an instance only joins it when no layer drawn between the two overlaps
/// it in time: otherwise it would move under (or over) sprites it is drawn
/// above (or below) in osu!. Every other layer keeps its place.
pub(super) fn merge_reusable(layers: Vec<ImportLayer>) -> Vec<ImportLayer> {
    let windows: Vec<Option<(f64, f64)>> = layers
        .iter()
        .map(|layer| {
            let timed = layer.sprite.as_ref().is_some_and(has_commands);
            (timed && layer.visibility.visible)
                .then_some((layer.visibility.start, layer.visibility.end))
        })
        .collect();
    let mut groups: HashMap<String, Vec<usize>> = HashMap::new();
    for (index, layer) in layers.iter().enumerate() {
        if windows[index].is_none() {
            continue;
        }
        if let Some(key) = reuse_key(layer) {
            groups.entry(key).or_default().push(index);
        }
    }

    // `owner[i]` is the slot (first instance) of the bucket layer `i` joins.
    let mut owner: Vec<usize> = (0..layers.len()).collect();
    for mut members in groups.into_values() {
        if members.len() < 2 {
            continue;
        }
        members.sort_by(|&a, &b| {
            let (a_start, _) = windows[a].unwrap();
            let (b_start, _) = windows[b].unwrap();
            a_start.total_cmp(&b_start).then(a.cmp(&b))
        });
        // (slot, end of its last window)
        let mut buckets: Vec<(usize, f64)> = Vec::new();
        for j in members {
            let (start, end) = windows[j].unwrap();
            let free = |bucket_end: f64| bucket_end <= start;
            let low = buckets.iter().filter(|b| free(b.1)).map(|b| b.0).min();
            let high = buckets.iter().filter(|b| free(b.1)).map(|b| b.0).max();
            let chosen = match (low, high) {
                (Some(low), Some(high)) => {
                    let (below, above) = overlap_bounds(&windows, j, low, high);
                    buckets
                        .iter_mut()
                        .filter(|(slot, bucket_end)| {
                            free(*bucket_end)
                                && below.is_none_or(|index| *slot > index)
                                && above.is_none_or(|index| *slot < index)
                        })
                        .min_by(|a, b| a.1.total_cmp(&b.1))
                }
                _ => None,
            };
            match chosen {
                Some(bucket) => {
                    owner[j] = bucket.0;
                    bucket.1 = end;
                }
                None => buckets.push((j, end)),
            }
        }
    }

    let mut slots: Vec<Vec<ImportLayer>> = (0..layers.len()).map(|_| Vec::new()).collect();
    for (index, layer) in layers.into_iter().enumerate() {
        slots[owner[index]].push(layer);
    }
    slots
        .into_iter()
        .filter(|bucket| !bucket.is_empty())
        .map(|mut bucket| {
            if bucket.len() == 1 {
                return bucket.pop().unwrap();
            }
            bucket.sort_by(|a, b| a.visibility.start.total_cmp(&b.visibility.start));
            merge_bucket(bucket)
        })
        .collect()
}
