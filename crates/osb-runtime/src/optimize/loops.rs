//! Loop detection: finds repeating top-level command runs on a sprite and
//! moves them into loop groups.

use super::*;
use std::collections::HashSet;

const LOOP_TIME_EPS: f64 = 1e-6;
const LOOP_VALUE_EPS: f64 = 1e-9;

#[derive(Debug, Clone, Copy)]
struct LoopEntry {
    kind: CommandType,
    command: Command,
}

#[derive(Debug, Clone)]
struct LoopCandidate {
    base: f64,
    period: f64,
    count: usize,
    body: Vec<LoopEntry>,
}

fn loop_kind_rank(kind: CommandType) -> usize {
    match kind {
        CommandType::Move => 0,
        CommandType::MoveX => 1,
        CommandType::MoveY => 2,
        CommandType::Scale => 3,
        CommandType::ScaleVec => 4,
        CommandType::Rotate => 5,
        CommandType::Fade => 6,
        CommandType::Color => 7,
        CommandType::ColorHsb => 8,
        CommandType::Parameter => 9,
        CommandType::Anchor => 10,
        CommandType::Loop => 11,
        CommandType::Trigger => 12,
    }
}

fn value_near(a: f64, b: f64, eps: f64) -> bool {
    (a - b).abs() <= eps * a.abs().max(b.abs()).max(1.0)
}

fn command_value_close(a: CommandValue, b: CommandValue) -> bool {
    match (a, b) {
        (CommandValue::Scalar(x), CommandValue::Scalar(y)) => value_near(x, y, LOOP_VALUE_EPS),
        (CommandValue::Vector2(x), CommandValue::Vector2(y)) => {
            value_near(x.x, y.x, LOOP_VALUE_EPS) && value_near(x.y, y.y, LOOP_VALUE_EPS)
        }
        (CommandValue::Color(x), CommandValue::Color(y)) => {
            value_near(x.r, y.r, LOOP_VALUE_EPS)
                && value_near(x.g, y.g, LOOP_VALUE_EPS)
                && value_near(x.b, y.b, LOOP_VALUE_EPS)
                && value_near(x.a, y.a, LOOP_VALUE_EPS)
        }
        (CommandValue::Parameter(x), CommandValue::Parameter(y)) => match (x, y) {
            (
                ParameterTypeValue::FlipHorizontal(left),
                ParameterTypeValue::FlipHorizontal(right),
            )
            | (ParameterTypeValue::FlipVertical(left), ParameterTypeValue::FlipVertical(right))
            | (ParameterTypeValue::Additive(left), ParameterTypeValue::Additive(right)) => {
                value_near(left, right, LOOP_VALUE_EPS)
            }
            _ => false,
        },
        (CommandValue::None, CommandValue::None) => true,
        _ => false,
    }
}

/// Whether two commands have the same shape independent of their absolute start.
fn same_command_shape(a: &Command, b: &Command) -> bool {
    let a_duration = a.end_time - a.start_time;
    let b_duration = b.end_time - b.start_time;
    (a_duration - b_duration).abs() <= LOOP_TIME_EPS
        && a.easing == b.easing
        && value_near(a.easing_intensity, b.easing_intensity, LOOP_VALUE_EPS)
        && a.cubic_bezier == b.cubic_bezier
        && command_value_close(a.start_value, b.start_value)
        && command_value_close(a.end_value, b.end_value)
}

fn collect_loop_entries(commands: &HashMap<CommandType, Vec<Command>>) -> Vec<LoopEntry> {
    let mut entries: Vec<LoopEntry> = commands
        .iter()
        .flat_map(|(kind, list)| {
            list.iter().filter_map(move |command| {
                (command.start_time.is_finite()
                    && command.end_time.is_finite()
                    && command.end_time >= command.start_time - LOOP_TIME_EPS)
                    .then_some(LoopEntry {
                        kind: *kind,
                        command: *command,
                    })
            })
        })
        .collect();
    entries.sort_by(|a, b| {
        a.command
            .start_time
            .total_cmp(&b.command.start_time)
            .then(a.command.end_time.total_cmp(&b.command.end_time))
            .then(loop_kind_rank(a.kind).cmp(&loop_kind_rank(b.kind)))
    });
    entries
}

fn iteration_range(entries: &[LoopEntry], start: f64, period: f64) -> std::ops::Range<usize> {
    let lower = start - LOOP_TIME_EPS;
    let upper = start + period - LOOP_TIME_EPS;
    let begin = entries.partition_point(|entry| entry.command.start_time < lower);
    let end = entries.partition_point(|entry| entry.command.start_time < upper);
    begin..end
}

fn sorted_iteration(
    entries: &[LoopEntry],
    range: std::ops::Range<usize>,
    start: f64,
) -> Vec<LoopEntry> {
    let mut out = entries[range].to_vec();
    out.sort_by(|a, b| {
        (a.command.start_time - start)
            .total_cmp(&(b.command.start_time - start))
            .then(loop_kind_rank(a.kind).cmp(&loop_kind_rank(b.kind)))
            .then((a.command.end_time - start).total_cmp(&(b.command.end_time - start)))
    });
    out
}

#[derive(Debug, Clone, Copy)]
struct EndPosition {
    end: f64,
    start: f64,
}

/// Whether any entry starting in `[base, base + period)` ends within
/// `LOOP_TIME_EPS` of `base + period`. A valid loop iteration's latest end is
/// exactly the iteration boundary, so most candidate periods fail this check.
fn has_entry_ending_at(end_positions: &[EndPosition], base: f64, period: f64) -> bool {
    let target = base + period;
    if !target.is_finite() {
        return false;
    }
    let lower = target - LOOP_TIME_EPS;
    let upper = target + LOOP_TIME_EPS;
    let first = end_positions.partition_point(|position| position.end < lower);
    let last = end_positions.partition_point(|position| position.end <= upper);
    let body_start = base - LOOP_TIME_EPS;
    let body_end = base + period - LOOP_TIME_EPS;
    end_positions[first..last]
        .iter()
        .any(|position| position.start >= body_start && position.start < body_end)
}

fn iteration_matches(body: &[LoopEntry], next: &[LoopEntry], shift: f64) -> bool {
    if body.len() != next.len() {
        return false;
    }
    body.iter().zip(next).all(|(left, right)| {
        left.kind == right.kind
            && (left.command.start_time + shift - right.command.start_time).abs() <= LOOP_TIME_EPS
            && (left.command.end_time + shift - right.command.end_time).abs() <= LOOP_TIME_EPS
            && same_command_shape(&left.command, &right.command)
    })
}

fn validate_loop_candidate(
    entries: &[LoopEntry],
    base: f64,
    period: f64,
) -> Option<(usize, Vec<LoopEntry>)> {
    if !base.is_finite() || !period.is_finite() || period <= LOOP_TIME_EPS * 2.0 {
        return None;
    }
    let first_range = iteration_range(entries, base, period);
    if first_range.is_empty() {
        return None;
    }
    // A loop needs at least two iterations with identical command counts;
    // reject mismatched counts before cloning/sorting the body or scanning
    // its end times (the common failure mode for a long unmatched run).
    let second_range = iteration_range(entries, base + period, period);
    if second_range.len() != first_range.len() {
        return None;
    }
    let mut max_rel_end = f64::NEG_INFINITY;
    for entry in &entries[first_range.clone()] {
        let rel_start = entry.command.start_time - base;
        let rel_end = entry.command.end_time - base;
        if rel_start < -LOOP_TIME_EPS
            || rel_end < rel_start - LOOP_TIME_EPS
            || rel_end > period + LOOP_TIME_EPS
        {
            return None;
        }
        max_rel_end = max_rel_end.max(rel_end);
    }
    if (max_rel_end - period).abs() > LOOP_TIME_EPS {
        return None;
    }
    let body = sorted_iteration(entries, first_range, base);
    let next = sorted_iteration(entries, second_range, base + period);
    if !iteration_matches(&body, &next, period) {
        return None;
    }
    let mut count = 2usize;
    loop {
        let origin = base + period * count as f64;
        let range = iteration_range(entries, origin, period);
        if range.len() != body.len() {
            break;
        }
        let next = sorted_iteration(entries, range, origin);
        if !iteration_matches(&body, &next, period * count as f64) {
            break;
        }
        count += 1;
    }
    (count >= 2).then_some((count, body))
}

/// Sum and magnitude of a value's components (`None` has none).
fn value_sum(value: CommandValue) -> (f64, f64, f64) {
    let parts: [f64; 4];
    let used = match value {
        CommandValue::Scalar(x) => {
            parts = [x, 0.0, 0.0, 0.0];
            1
        }
        CommandValue::Vector2(v) => {
            parts = [v.x, v.y, 0.0, 0.0];
            2
        }
        CommandValue::Color(c) => {
            parts = [c.r, c.g, c.b, c.a];
            4
        }
        CommandValue::Parameter(
            ParameterTypeValue::FlipHorizontal(x)
            | ParameterTypeValue::FlipVertical(x)
            | ParameterTypeValue::Additive(x),
        ) => {
            parts = [x, 0.0, 0.0, 0.0];
            1
        }
        CommandValue::None => return (0.0, 0.0, 0.0),
    };
    let sum: f64 = parts[..used].iter().sum();
    let magnitude: f64 = parts[..used].iter().map(|part| part.abs()).sum();
    (sum, magnitude, used as f64)
}

/// Candidate pairs for [`find_best_loop`]: entries indexed by kind and by the
/// sum of their start and end value components. Two commands with the same
/// shape have every component within `value_near` tolerance, so their sums
/// differ by less than [`ShapeIndex::window`]; a range lookup then yields every
/// entry a full scan would accept, without comparing all pairs.
struct ShapeIndex {
    /// `(kind rank, key, entry index)` for entries with a finite key, sorted.
    keyed: Vec<(usize, f64, usize)>,
    /// Per entry: its key and lookup half-width (`NaN` key when not finite).
    keys: Vec<(f64, f64)>,
    /// Entries whose key is not finite: always candidates (infinite values
    /// compare as near under `value_near`).
    wild: Vec<usize>,
    /// Per entry: its kind rank.
    ranks: Vec<usize>,
}

impl ShapeIndex {
    fn new(entries: &[LoopEntry]) -> Self {
        let mut keyed = Vec::with_capacity(entries.len());
        let mut keys = Vec::with_capacity(entries.len());
        let mut wild = Vec::new();
        let ranks = entries
            .iter()
            .map(|entry| loop_kind_rank(entry.kind))
            .collect();
        for (index, entry) in entries.iter().enumerate() {
            let (start, start_mag, start_n) = value_sum(entry.command.start_value);
            let (end, end_mag, end_n) = value_sum(entry.command.end_value);
            let key = start + end;
            let window = Self::window(start_mag + end_mag, start_n + end_n);
            if key.is_finite() && window.is_finite() {
                keyed.push((loop_kind_rank(entry.kind), key, index));
                keys.push((key, window));
            } else {
                wild.push(index);
                keys.push((f64::NAN, f64::NAN));
            }
        }
        keyed.sort_by(|a, b| a.0.cmp(&b.0).then(a.1.total_cmp(&b.1)).then(a.2.cmp(&b.2)));
        Self {
            keyed,
            keys,
            wild,
            ranks,
        }
    }

    /// Each matching component differs by at most `2 * eps * (|part| + 1)`;
    /// doubled again so rounding in the sums can never exclude a match.
    fn window(magnitude: f64, parts: f64) -> f64 {
        4.0 * LOOP_VALUE_EPS * (magnitude + parts) + f64::EPSILON * (magnitude + 1.0)
    }

    /// Whether no other entry can share `entry`'s shape.
    fn is_unique(&self, entry: usize) -> bool {
        let (key, window) = self.keys[entry];
        if !key.is_finite() || !self.wild.is_empty() {
            return false;
        }
        let rank = self.ranks[entry];
        let (lower, upper) = (key - window, key + window);
        let begin = self
            .keyed
            .partition_point(|&(r, k, _)| r < rank || (r == rank && k < lower));
        let end = self
            .keyed
            .partition_point(|&(r, k, _)| r < rank || (r == rank && k <= upper));
        end - begin <= 1
    }

    /// Entries after `first` that may share its shape, in entry order.
    fn candidates(&self, entries: &[LoopEntry], first: usize, out: &mut Vec<usize>) {
        out.clear();
        let (key, window) = self.keys[first];
        if !key.is_finite() {
            out.extend(first + 1..entries.len());
            return;
        }
        let rank = loop_kind_rank(entries[first].kind);
        let (lower, upper) = (key - window, key + window);
        let begin = self
            .keyed
            .partition_point(|&(r, k, _)| r < rank || (r == rank && k < lower));
        let end = self
            .keyed
            .partition_point(|&(r, k, _)| r < rank || (r == rank && k <= upper));
        out.extend(
            self.keyed[begin..end]
                .iter()
                .map(|&(_, _, index)| index)
                .filter(|&index| index > first),
        );
        out.extend(self.wild.iter().copied().filter(|&index| index > first));
        out.sort_unstable();
    }
}

/// Whether an entry with `anchor`'s kind and shape starts within
/// `LOOP_TIME_EPS` of `target`.
fn has_partner_at(entries: &[LoopEntry], anchor: &LoopEntry, target: f64) -> bool {
    let first = entries.partition_point(|entry| entry.command.start_time < target - LOOP_TIME_EPS);
    entries[first..]
        .iter()
        .take_while(|entry| entry.command.start_time <= target + LOOP_TIME_EPS)
        .any(|entry| {
            entry.kind == anchor.kind && same_command_shape(&anchor.command, &entry.command)
        })
}

fn find_best_loop(entries: &[LoopEntry]) -> Option<LoopCandidate> {
    if entries.len() < 2 {
        return None;
    }
    let mut end_positions: Vec<EndPosition> = entries
        .iter()
        .map(|entry| EndPosition {
            end: entry.command.end_time,
            start: entry.command.start_time,
        })
        .collect();
    end_positions.sort_by(|a, b| a.end.total_cmp(&b.end));
    let mut seen: HashSet<(i64, i64)> = HashSet::new();
    let quantum = |value: f64| (value * 1e6).round() as i64;
    let mut best: Option<(usize, usize, usize, LoopCandidate)> = None;
    let index = ShapeIndex::new(entries);
    let mut seconds: Vec<usize> = Vec::new();

    for i in 0..entries.len() {
        let first = entries[i];
        // A candidate's base is the first entry's start; entries with the same
        // start share a body and period set, so inspect that start once.
        if i > 0 && entries[i - 1].command.start_time == first.command.start_time {
            continue;
        }
        let base = first.command.start_time;
        if !base.is_finite() {
            continue;
        }
        let remaining_start =
            entries.partition_point(|entry| entry.command.start_time < base - LOOP_TIME_EPS);
        let remaining_count = entries.len() - remaining_start;
        if let Some((best_saved, best_count, _, _)) = &best {
            let max_saved = remaining_count.saturating_sub(1);
            if max_saved < *best_saved {
                break;
            }
            if max_saved == *best_saved && *best_count >= max_saved.saturating_add(1) {
                break;
            }
        }
        // Every entry starting exactly at `base` is in the first iteration, so a
        // valid period gives each a same-shape partner starting one period
        // later (iterations match position by position). A base where one
        // has no possible partner cannot loop, and periods missing a partner
        // are skipped before the (sorting) validation.
        let anchors = i..i + entries[i..]
            .iter()
            .take_while(|entry| entry.command.start_time == base)
            .count();
        if anchors.clone().any(|anchor| index.is_unique(anchor)) {
            continue;
        }
        index.candidates(entries, i, &mut seconds);
        for second in seconds.iter().map(|&j| &entries[j]) {
            if first.kind != second.kind || !same_command_shape(&first.command, &second.command) {
                continue;
            }
            let period = second.command.start_time - base;
            if !period.is_finite() || period <= LOOP_TIME_EPS * 2.0 {
                continue;
            }
            if !seen.insert((quantum(base), quantum(period))) {
                continue;
            }
            let body_len = iteration_range(entries, base, period).len();
            if body_len == 0 {
                continue;
            }
            if let Some((best_saved, best_count, _, _)) = &best {
                let max_saved = remaining_count.saturating_sub(body_len);
                if max_saved < *best_saved {
                    // Periods rise with `second.start_time`, so body_len can
                    // only grow and no later period for this base can win.
                    break;
                }
                if max_saved == *best_saved && *best_saved / body_len < *best_count {
                    break;
                }
            }
            if !has_entry_ending_at(&end_positions, base, period) {
                continue;
            }
            let target = base + period;
            if !anchors
                .clone()
                .all(|anchor| has_partner_at(entries, &entries[anchor], target))
            {
                continue;
            }
            let Some((count, body)) = validate_loop_candidate(entries, base, period) else {
                continue;
            };
            let saved = body.len() * count.saturating_sub(1);
            if saved == 0 {
                continue;
            }
            let candidate = LoopCandidate {
                base,
                period,
                count,
                body,
            };
            let score = (saved, count, candidate.body.len());
            let better = best
                .as_ref()
                .is_none_or(|(best_saved, best_count, best_body, _)| {
                    score > (*best_saved, *best_count, *best_body)
                });
            if better {
                best = Some((saved, count, candidate.body.len(), candidate));
            }
        }
    }
    best.map(|(_, _, _, candidate)| candidate)
}

pub(super) fn detect_loops_in_sprite(sprite: &mut OsbSprite, stats: &mut OptimizeStats) {
    loop {
        let entries = collect_loop_entries(sprite.commands());
        let Some(candidate) = find_best_loop(&entries) else {
            break;
        };
        let loop_end = candidate.base + candidate.period * candidate.count as f64;
        let mut loop_group = Loop::new(
            candidate.base,
            loop_end,
            candidate.count.min(i32::MAX as usize) as i32,
            crate::storyboarding::OsbLoopType::LoopOnce,
        );
        for entry in &candidate.body {
            let mut relative = entry.command;
            relative.start_time = (relative.start_time - candidate.base).max(0.0);
            relative.end_time = (relative.end_time - candidate.base).max(0.0);
            loop_group
                .commands_mut()
                .entry(entry.kind)
                .or_default()
                .push(relative);
        }
        let mut remaining: HashMap<CommandType, Vec<Command>> = HashMap::new();
        for (kind, commands) in sprite.commands() {
            for command in commands {
                let valid = command.start_time.is_finite()
                    && command.end_time.is_finite()
                    && command.end_time >= command.start_time - LOOP_TIME_EPS;
                let in_loop = valid
                    && command.start_time >= candidate.base - LOOP_TIME_EPS
                    && command.start_time < loop_end - LOOP_TIME_EPS;
                if !in_loop {
                    remaining.entry(*kind).or_default().push(*command);
                }
            }
        }
        *sprite.commands_mut() = remaining;
        sprite.push_loop(loop_group);
        stats.loops_detected += 1;
        let removed = candidate
            .body
            .len()
            .saturating_mul(candidate.count.saturating_sub(1));
        stats.commands_after = stats.commands_after.saturating_sub(removed);
    }
}

/// Detects repeating command timelines on a sprite and moves one repeated
/// body into loop groups. Returns the number of loop groups created.
pub fn detect_sprite_loops(sprite: &mut OsbSprite) -> usize {
    let mut stats = OptimizeStats::default();
    detect_loops_in_sprite(sprite, &mut stats);
    stats.loops_detected
}

/// Detects repeating top-level command runs across every sprite in a
/// storyboard and turns them into loop groups.
pub fn detect_command_loops(storyboard: &mut Storyboard) -> OptimizeStats {
    let mut stats = OptimizeStats::default();
    storyboard.for_each_layer_mut(|_, layer| {
        for sprite in layer.sprites_mut() {
            detect_loops_in_sprite(sprite, &mut stats);
        }
    });
    stats
}
