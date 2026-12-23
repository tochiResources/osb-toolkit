//! Automatic painter ordering for the 3D bake.
//!
//! Sprites that visually intersect are ordered by their camera/painter depth
//! (farther first, nearer last so the nearer sprite draws on top); sprites that
//! do not intersect keep their traversal/index order. When the relation changes
//! over time (a depth crossing or an overlap entering/leaving) the affected
//! sprites are cut into time segments, and each segment is emitted in the order
//! valid for its interval.

use std::cmp::Ordering;

use super::*;

/// One sampled painter-order sample of a baked sprite.
#[derive(Debug, Clone)]
pub(crate) struct TrackSample {
    pub time: f64,
    pub position: Vec2,
    pub scale: Vec2,
    pub rotation: f64,
    pub opacity: f64,
    /// `z_depth - screen_depth`: larger values are nearer / draw later.
    pub depth_key: f64,
}

/// A baked sprite's ordering samples and fixed layer override.
#[derive(Debug, Clone)]
pub(crate) struct BakedTrack {
    pub origin: OsbOrigin,
    pub osb_layer: Option<OsbLayer>,
    pub samples: Vec<TrackSample>,
}

impl BakedTrack {
    pub(crate) fn new(origin: OsbOrigin, osb_layer: Option<OsbLayer>) -> Self {
        BakedTrack {
            origin,
            osb_layer,
            samples: Vec::new(),
        }
    }

    pub(crate) fn push(&mut self, time: f64, state: &SpriteState) {
        self.samples.push(TrackSample {
            time,
            position: state.position,
            scale: state.scale,
            rotation: state.rotation,
            opacity: state.opacity,
            depth_key: state.z_depth - state.depth,
        });
    }

    fn time_range(&self) -> Option<(f64, f64)> {
        let first = self.samples.first()?;
        let last = self.samples.last()?;
        Some((first.time, last.time))
    }

    fn sample_at(&self, time: f64) -> Option<TrackSample> {
        let samples = &self.samples;
        let first = samples.first()?;
        let last = samples.last()?;
        if time < first.time - 1e-7 || time > last.time + 1e-7 {
            return None;
        }
        let index = samples.partition_point(|sample| sample.time <= time);
        if index == 0 {
            return Some(first.clone());
        }
        if index >= samples.len() {
            return Some(last.clone());
        }
        let a = &samples[index - 1];
        let b = &samples[index];
        let span = b.time - a.time;
        if span <= 1e-12 {
            return Some(a.clone());
        }
        let t = ((time - a.time) / span).clamp(0.0, 1.0);
        let lerp = |x: f64, y: f64| x + (y - x) * t;
        let lerp_vec = |x: Vec2, y: Vec2| Vec2::new(lerp(x.x, y.x), lerp(x.y, y.y));
        Some(TrackSample {
            time,
            position: lerp_vec(a.position, b.position),
            scale: lerp_vec(a.scale, b.scale),
            rotation: lerp(a.rotation, b.rotation),
            opacity: lerp(a.opacity, b.opacity),
            depth_key: lerp(a.depth_key, b.depth_key),
        })
    }
}

/// One time-clipped sprite entry in the final draw order.
#[derive(Debug, Clone)]
pub(crate) struct BakedPiece {
    pub sprite: usize,
    pub layer: OsbLayer,
    pub start: f64,
    pub end: f64,
}

#[derive(Debug, Clone)]
struct OrderState {
    corners: [Vec2; 4],
    visible: bool,
    depth_key: f64,
}

fn state_for(sample: &TrackSample, origin: OsbOrigin) -> OrderState {
    let (ax, ay) = origin.anchor();
    let local = [
        Vec2::new(-ax, -ay),
        Vec2::new(1.0 - ax, -ay),
        Vec2::new(1.0 - ax, 1.0 - ay),
        Vec2::new(-ax, 1.0 - ay),
    ];
    let (sin, cos) = sample.rotation.sin_cos();
    let mut corners = [Vec2::ZERO; 4];
    for (index, point) in local.iter().enumerate() {
        let x = point.x * sample.scale.x;
        let y = point.y * sample.scale.y;
        corners[index] = Vec2::new(
            x * cos - y * sin + sample.position.x,
            x * sin + y * cos + sample.position.y,
        );
    }
    let finite = corners
        .iter()
        .all(|corner| corner.x.is_finite() && corner.y.is_finite());
    let visible = finite
        && sample.opacity > 1e-6
        && sample.scale.x.abs() > 1e-9
        && sample.scale.y.abs() > 1e-9;
    OrderState {
        corners,
        visible,
        depth_key: if sample.depth_key.is_finite() {
            sample.depth_key
        } else {
            0.0
        },
    }
}

fn project(corners: &[Vec2; 4], axis: Vec2) -> (f64, f64) {
    let mut min = f64::INFINITY;
    let mut max = f64::NEG_INFINITY;
    for corner in corners {
        let value = corner.x * axis.x + corner.y * axis.y;
        min = min.min(value);
        max = max.max(value);
    }
    (min, max)
}

/// Separating-axis test for two oriented sprite rectangles.
fn polygons_overlap(a: &[Vec2; 4], b: &[Vec2; 4]) -> bool {
    for poly in [a, b] {
        for index in 0..4 {
            let p = poly[index];
            let q = poly[(index + 1) % 4];
            let axis = Vec2::new(-(q.y - p.y), q.x - p.x);
            if axis.x * axis.x + axis.y * axis.y <= 1e-18 {
                continue;
            }
            let (amin, amax) = project(a, axis);
            let (bmin, bmax) = project(b, axis);
            if amax < bmin - 1e-9 || bmax < amin - 1e-9 {
                return false;
            }
        }
    }
    true
}

fn pair_relation(tracks: &[BakedTrack], i: usize, j: usize, time: f64) -> Option<Ordering> {
    let si = state_for(&tracks[i].sample_at(time)?, tracks[i].origin);
    let sj = state_for(&tracks[j].sample_at(time)?, tracks[j].origin);
    if !si.visible || !sj.visible {
        return None;
    }
    if polygons_overlap(&si.corners, &sj.corners) {
        Some(si.depth_key.total_cmp(&sj.depth_key).then(i.cmp(&j)))
    } else {
        Some(i.cmp(&j))
    }
}

fn find_transition(
    tracks: &[BakedTrack],
    i: usize,
    j: usize,
    from: f64,
    to: f64,
    old: Ordering,
) -> Option<f64> {
    let mut lo = from;
    let mut hi = to;
    for _ in 0..20 {
        let mid = (lo + hi) * 0.5;
        if pair_relation(tracks, i, j, mid) != Some(old) {
            hi = mid;
        } else {
            lo = mid;
        }
    }
    hi.is_finite().then_some(hi)
}

/// Adds the times where two sprites swap their relative draw order while both
/// are visible: depth crossings inside an overlap, or an overlap starting or
/// ending when the depth order differs from the index order.
fn add_pair_transitions(tracks: &[BakedTrack], base_times: &[f64], events: &mut Vec<f64>) {
    let count = tracks.len();
    let ranges: Vec<Option<(f64, f64)>> = tracks.iter().map(BakedTrack::time_range).collect();
    for (i, i_range) in ranges.iter().enumerate() {
        let Some((i_start, i_end)) = *i_range else {
            continue;
        };
        for (j, range) in ranges.iter().enumerate().skip(i + 1).take(count) {
            let Some((j_start, j_end)) = *range else {
                continue;
            };
            let start = i_start.max(j_start);
            let end = i_end.min(j_end);
            if end < start - 1e-9 {
                continue;
            }
            let times: Vec<f64> = base_times
                .iter()
                .copied()
                .filter(|time| *time >= start - 1e-9 && *time <= end + 1e-9)
                .collect();
            if times.is_empty() {
                continue;
            }
            let mut eval = Vec::with_capacity(times.len() * 2);
            for pair in times.windows(2) {
                eval.push(pair[0]);
                eval.push((pair[0] + pair[1]) * 0.5);
            }
            eval.push(*times.last().unwrap());
            let mut last: Option<(f64, Ordering)> = None;
            for time in eval {
                let Some(relation) = pair_relation(tracks, i, j, time) else {
                    continue;
                };
                match last {
                    None => last = Some((time, relation)),
                    Some((last_time, last_relation)) => {
                        if relation == last_relation {
                            last = Some((time, relation));
                        } else {
                            if let Some(cut) =
                                find_transition(tracks, i, j, last_time, time, last_relation)
                            {
                                events.push(cut);
                            }
                            last = Some((time, relation));
                        }
                    }
                }
            }
        }
    }
}

fn find_root(parent: &mut [usize], mut index: usize) -> usize {
    while parent[index] != index {
        parent[index] = parent[parent[index]];
        index = parent[index];
    }
    index
}

/// Orders `candidates` (original indices): connected overlapping components are
/// sorted far-to-near inside their original index slots; disjoint sprites keep
/// their original index order.
fn component_order(candidates: &[usize], states: &[Option<OrderState>]) -> Vec<usize> {
    let mut base = candidates.to_vec();
    base.sort_unstable();
    if base.len() <= 1 {
        return base;
    }
    let mut parent: Vec<usize> = (0..base.len()).collect();
    for left in 0..base.len() {
        let Some(a) = states[base[left]].as_ref() else {
            continue;
        };
        if !a.visible {
            continue;
        }
        for right in left + 1..base.len() {
            let Some(b) = states[base[right]].as_ref() else {
                continue;
            };
            if b.visible && polygons_overlap(&a.corners, &b.corners) {
                let left_root = find_root(&mut parent, left);
                let right_root = find_root(&mut parent, right);
                if left_root != right_root {
                    parent[right_root] = left_root;
                }
            }
        }
    }
    let mut components: std::collections::BTreeMap<usize, Vec<usize>> =
        std::collections::BTreeMap::new();
    for index in 0..base.len() {
        let root = find_root(&mut parent, index);
        components.entry(root).or_default().push(index);
    }
    let mut out = base.clone();
    for positions in components.values() {
        if positions.len() <= 1 {
            continue;
        }
        let mut members: Vec<usize> = positions.iter().map(|position| base[*position]).collect();
        members.sort_by(|&a, &b| {
            let ka = states[a]
                .as_ref()
                .map(|state| state.depth_key)
                .unwrap_or(0.0);
            let kb = states[b]
                .as_ref()
                .map(|state| state.depth_key)
                .unwrap_or(0.0);
            ka.total_cmp(&kb).then(a.cmp(&b))
        });
        for (slot, member) in positions.iter().zip(members) {
            out[*slot] = member;
        }
    }
    out
}

/// Drops sprites that are fully covered by a nearer visible sprite. This is the
/// deterministic screen-space approximation of z-buffering / visibility VSD for
/// the sprite-based storyboard bake.
fn visibility_filter(order: Vec<usize>, states: &[Option<OrderState>]) -> Vec<usize> {
    let bounds = |state: &OrderState| {
        state.corners.iter().fold(
            (
                f64::INFINITY,
                f64::NEG_INFINITY,
                f64::INFINITY,
                f64::NEG_INFINITY,
            ),
            |(min_x, max_x, min_y, max_y), p| {
                (
                    min_x.min(p.x),
                    max_x.max(p.x),
                    min_y.min(p.y),
                    max_y.max(p.y),
                )
            },
        )
    };
    let mut kept: Vec<usize> = Vec::with_capacity(order.len());
    for &candidate in &order {
        let Some(state) = states.get(candidate).and_then(|state| state.as_ref()) else {
            continue;
        };
        if !state.visible {
            kept.push(candidate);
            continue;
        }
        let (cmin_x, cmax_x, cmin_y, cmax_y) = bounds(state);
        let covered = kept.iter().any(|&near| {
            let Some(near_state) = states.get(near).and_then(|state| state.as_ref()) else {
                return false;
            };
            if !near_state.visible || near_state.depth_key <= state.depth_key {
                return false;
            }
            let (nmin_x, nmax_x, nmin_y, nmax_y) = bounds(near_state);
            nmin_x <= cmin_x + 1e-9
                && nmax_x >= cmax_x - 1e-9
                && nmin_y <= cmin_y + 1e-9
                && nmax_y >= cmax_y - 1e-9
        });
        if !covered {
            kept.push(candidate);
        }
    }
    kept
}
fn states_at(tracks: &[BakedTrack], time: f64) -> Vec<Option<OrderState>> {
    tracks
        .iter()
        .map(|track| {
            track
                .sample_at(time)
                .map(|sample| state_for(&sample, track.origin))
        })
        .collect()
}

/// Builds the draw-order snapshot for one time: per-osu-layer ordered track
/// lists. Automatic sprites receive rank-monotonic depth buckets so layer order
/// agrees with their painter order.
fn snapshot_at(tracks: &[BakedTrack], time: f64, options: &BakeOptions) -> [Vec<usize>; 5] {
    let occlusion = options.occlusion.resolve(3, None, None);
    let states = states_at(tracks, time);
    let active: Vec<usize> = (0..tracks.len())
        .filter(|&index| states[index].is_some())
        .collect();
    let auto: Vec<usize> = active
        .iter()
        .copied()
        .filter(|&index| tracks[index].osb_layer.is_none())
        .collect();
    let mut auto_order = component_order(&auto, &states);
    if occlusion.visibility {
        auto_order = visibility_filter(auto_order, &states);
    }
    let buckets = options.depth_buckets.clamp(1, 5) as usize;
    let mut auto_layers = vec![OsbLayer::Background; tracks.len()];
    let (min_key, max_key) = auto_order
        .iter()
        .filter_map(|&index| states[index].as_ref().map(|state| state.depth_key))
        .fold((f64::INFINITY, f64::NEG_INFINITY), |(min, max), key| {
            (min.min(key), max.max(key))
        });
    let varied = (max_key - min_key).abs() > 1e-9;
    if varied && buckets > 1 && auto_order.len() > 1 {
        let last = auto_order.len() - 1;
        for (rank, &index) in auto_order.iter().enumerate() {
            let t = rank as f64 / last as f64;
            let bucket = ((t * (buckets as f64 - 1.0)).round() as usize).min(buckets - 1);
            auto_layers[index] = OsbLayer::from_index(bucket);
        }
    }
    let mut layers: [Vec<usize>; 5] = std::array::from_fn(|_| Vec::new());
    for layer in OsbLayer::all() {
        let candidates: Vec<usize> = active
            .iter()
            .copied()
            .filter(|&index| {
                let effective = tracks[index].osb_layer.unwrap_or(auto_layers[index]);
                effective == layer
            })
            .collect();
        if candidates.is_empty() {
            continue;
        }
        let mut ordered = component_order(&candidates, &states);
        if occlusion.visibility {
            ordered = visibility_filter(ordered, &states);
        }
        layers[layer.osb_id() as usize] = ordered;
    }
    layers
}

struct Block {
    start: f64,
    end: f64,
    tracks: Vec<usize>,
}

/// Computes the segmented, ordered pieces and reorders `sprites` into the first
/// interval's draw order for callers inspecting the raw bake result.
pub(crate) fn plan_ordering(
    sprites: &mut Vec<BakedSprite>,
    tracks: &mut [BakedTrack],
    options: &BakeOptions,
) -> Vec<BakedPiece> {
    let occlusion = options.occlusion.resolve(3, None, None);
    if !options.depth_sort || !occlusion.painter || sprites.is_empty() {
        return Vec::new();
    }
    for track in tracks.iter_mut() {
        track.samples.sort_by(|a, b| a.time.total_cmp(&b.time));
        track
            .samples
            .dedup_by(|a, b| (a.time - b.time).abs() <= 1e-9);
    }
    let mut base_times: Vec<f64> = tracks
        .iter()
        .flat_map(|track| track.samples.iter().map(|sample| sample.time))
        .filter(|time| time.is_finite())
        .collect();
    if base_times.is_empty() {
        return Vec::new();
    }
    base_times.sort_by(f64::total_cmp);
    base_times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);

    // Probe transitions on a bounded grid too: adaptive sampling can leave only
    // the endpoints of an otherwise linear motion, which could hide a short
    // overlap between two samples.
    let mut probe_times = base_times.clone();
    if let (Some(&first), Some(&last)) = (base_times.first(), base_times.last()) {
        let span = last - first;
        if span > 1e-9 {
            let step = options.time_step.max(span / 512.0).max(1e-6);
            let mut time = first + step;
            while time < last - 1e-9 {
                probe_times.push(time);
                time += step;
            }
            probe_times.sort_by(f64::total_cmp);
            probe_times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
        }
    }
    let mut events = base_times.clone();
    add_pair_transitions(tracks, &probe_times, &mut events);
    events.sort_by(f64::total_cmp);
    events.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);

    let intervals: Vec<(f64, f64)> = if events.len() == 1 {
        vec![(events[0], events[0])]
    } else {
        events
            .windows(2)
            .map(|pair| (pair[0], pair[1]))
            .filter(|(start, end)| end - start > 1e-7)
            .collect()
    };
    if intervals.is_empty() {
        return Vec::new();
    }

    let mut blocks: [Vec<Block>; 5] = std::array::from_fn(|_| Vec::new());
    let mut first_snapshot: Option<[Vec<usize>; 5]> = None;
    let mut first_layers = vec![OsbLayer::Background; sprites.len()];
    for &(start, end) in &intervals {
        let time = if (end - start).abs() <= 1e-9 {
            start
        } else {
            (start + end) * 0.5
        };
        let snapshot = snapshot_at(tracks, time, options);
        if first_snapshot.is_none() {
            for (layer_index, tracks_in_layer) in snapshot.iter().enumerate() {
                let layer =
                    OsbLayer::from_osb_id(layer_index as u8).unwrap_or(OsbLayer::Background);
                for &track in tracks_in_layer {
                    first_layers[track] = layer;
                }
            }
            first_snapshot = Some(snapshot.clone());
        }
        for (layer_index, ordered) in snapshot.iter().enumerate() {
            if ordered.is_empty() {
                continue;
            }
            let layer_blocks = &mut blocks[layer_index];
            if let Some(last) = layer_blocks.last_mut() {
                if (last.end - start).abs() <= 1e-6 && last.tracks == *ordered {
                    last.end = end;
                    continue;
                }
            }
            layer_blocks.push(Block {
                start,
                end,
                tracks: ordered.clone(),
            });
        }
    }

    let mut pieces = Vec::new();
    for layer in OsbLayer::all() {
        for block in &blocks[layer.osb_id() as usize] {
            for &track in &block.tracks {
                pieces.push(BakedPiece {
                    sprite: track,
                    layer,
                    start: block.start,
                    end: block.end,
                });
            }
        }
    }
    let first = first_snapshot.unwrap_or_else(|| std::array::from_fn(|_| Vec::new()));
    let mut order: Vec<usize> = Vec::with_capacity(sprites.len());
    for layer in OsbLayer::all() {
        order.extend_from_slice(&first[layer.osb_id() as usize]);
    }
    let mut seen = vec![false; sprites.len()];
    for &index in &order {
        if let Some(flag) = seen.get_mut(index) {
            *flag = true;
        }
    }
    for (index, &was_seen) in seen.iter().enumerate() {
        if !was_seen {
            order.push(index);
        }
    }
    let mut remap = vec![0usize; sprites.len()];
    for (new_index, &old_index) in order.iter().enumerate() {
        remap[old_index] = new_index;
    }
    let mut old: Vec<Option<BakedSprite>> = sprites.drain(..).map(Some).collect();
    for &old_index in &order {
        let mut sprite = old[old_index].take().expect("sprite order permutation");
        sprite.layer = first_layers[old_index].osb_id();
        sprites.push(sprite);
    }
    for piece in &mut pieces {
        piece.sprite = remap[piece.sprite];
    }
    pieces
}
