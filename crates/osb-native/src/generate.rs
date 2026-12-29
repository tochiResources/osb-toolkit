//! `Generator.generate` options: per-kind bake sampling, object/sprite filters,
//! easing intensities, time offsets and loop wrapping, applied to the output
//! storyboard.

use std::collections::{HashMap, HashSet};

use osb_api::{
    CommandLoop, CommandOffset, CommandSampling, EasingIntensity, GenerateFilter, GenerateOptions,
    StoryboardCommandKind,
};
use osb_runtime::animations::SceneSampling;
use osb_runtime::storyboarding::{Command, CommandType, OsbSprite, Storyboard};
use serde_json::Value;

/// The sampling a bake uses: the sample step and the per-kind reduction.
#[derive(Debug, Clone, Copy, PartialEq)]
pub(crate) struct BakeSampling {
    pub time_step: f64,
    pub sampling: SceneSampling,
    pub multithreaded: bool,
}

impl Default for BakeSampling {
    fn default() -> Self {
        BakeSampling {
            time_step: osb_api::DEFAULT_TIME_STEP,
            sampling: SceneSampling::default(),
            multithreaded: true,
        }
    }
}

/// The bake sampling for the generator's `configured` sampling layered with the
/// generate options.
pub(crate) fn bake_sampling(
    configured: &CommandSampling,
    options: &GenerateOptions,
) -> BakeSampling {
    let mut sampling = match &options.sampling {
        Some(over) => configured.merged(over),
        None => configured.clone(),
    };
    if let Some(bake) = &options.easing_bake {
        sampling.easing_bake = Some(bake.clone());
    }
    BakeSampling {
        time_step: sampling.finest_time_step(options.time_step),
        sampling: sampling.to_runtime(options.time_step),
        multithreaded: options.multithreaded,
    }
}

fn has_object_criteria(filter: &GenerateFilter) -> bool {
    !filter.names.is_empty() || !filter.ids.is_empty()
}

fn node_matches(node: &Value, filter: &GenerateFilter) -> bool {
    let name = node.get("name").and_then(Value::as_str);
    let id = node.get("id").and_then(Value::as_u64);
    name.is_some_and(|name| filter.names.iter().any(|wanted| wanted == name))
        || id.is_some_and(|id| filter.ids.contains(&id))
}

fn children_mut(node: &mut Value) -> Option<&mut Vec<Value>> {
    node.get_mut("children").and_then(Value::as_array_mut)
}

/// Drops every subtree of `node` whose name or id the filter lists; `None` when
/// the node itself is dropped.
fn exclude_nodes(mut node: Value, filter: &GenerateFilter) -> Option<Value> {
    if node_matches(&node, filter) {
        return None;
    }
    if let Some(children) = children_mut(&mut node) {
        let kept: Vec<Value> = std::mem::take(children)
            .into_iter()
            .filter_map(|child| exclude_nodes(child, filter))
            .collect();
        *children = kept;
    }
    Some(node)
}

/// Keeps the subtrees of `node` whose name or id the filter lists (with their
/// ancestors); `None` when nothing under `node` matches.
fn include_nodes(mut node: Value, filter: &GenerateFilter) -> Option<Value> {
    if node_matches(&node, filter) {
        return Some(node);
    }
    let kept: Vec<Value> = children_mut(&mut node)
        .map(std::mem::take)
        .unwrap_or_default()
        .into_iter()
        .filter_map(|child| include_nodes(child, filter))
        .collect();
    if kept.is_empty() {
        return None;
    }
    // A parent that only holds matching children keeps its own leaf only when it
    // matches itself, so drop its leaf payload.
    if let Some(object) = node.as_object_mut() {
        for leaf in ["sprite", "line", "triangle", "mesh", "texturePath"] {
            object.remove(leaf);
        }
        object.insert("children".into(), Value::Array(kept));
    }
    Some(node)
}

/// Applies the include/exclude name and id filters to a stored object's node
/// tree before it is baked. `None` drops the object.
pub(crate) fn filter_node<T>(node: &T, options: &GenerateOptions) -> Result<Option<T>, String>
where
    T: Clone + serde::Serialize + serde::de::DeserializeOwned,
{
    let include = options
        .include
        .as_ref()
        .filter(|filter| has_object_criteria(filter));
    let exclude = options
        .exclude
        .as_ref()
        .filter(|filter| has_object_criteria(filter));
    if include.is_none() && exclude.is_none() {
        return Ok(Some(node.clone()));
    }
    let mut value = serde_json::to_value(node).map_err(|error| error.to_string())?;
    if let Some(filter) = include {
        match include_nodes(value, filter) {
            Some(kept) => value = kept,
            None => return Ok(None),
        }
    }
    if let Some(filter) = exclude {
        match exclude_nodes(value, filter) {
            Some(kept) => value = kept,
            None => return Ok(None),
        }
    }
    serde_json::from_value(value)
        .map(Some)
        .map_err(|error| error.to_string())
}

fn runtime_kinds(kinds: &[StoryboardCommandKind]) -> HashSet<CommandType> {
    kinds.iter().map(|kind| kind.to_runtime()).collect()
}

/// Whether `kind` is selected by `kinds` (an empty list selects every kind).
fn selects(kinds: &HashSet<CommandType>, kind: CommandType) -> bool {
    kinds.is_empty() || kinds.contains(&kind)
}

/// A sprite's identity for the filters.
pub(crate) struct SpriteIdentity<'a> {
    pub layer: &'a str,
    /// The id of the stored object the sprite belongs to.
    pub id: Option<u64>,
    /// Whether the object name/id filters were applied before baking.
    pub baked: bool,
}

fn sprite_matches(
    filter: &GenerateFilter,
    sprite: &OsbSprite,
    identity: &SpriteIdentity,
    every: bool,
) -> bool {
    let mut checks: Vec<bool> = Vec::new();
    if !identity.baked {
        if !filter.names.is_empty() {
            checks.push(filter.names.contains(&sprite.name));
        }
        if !filter.ids.is_empty() {
            checks.push(identity.id.is_some_and(|id| filter.ids.contains(&id)));
        }
    }
    if !filter.layers.is_empty() {
        checks.push(filter.layers.iter().any(|layer| layer == identity.layer));
    }
    if !filter.texture_paths.is_empty() {
        checks.push(filter.texture_paths.contains(&sprite.texture_path));
    }
    if every {
        checks.iter().all(|check| *check)
    } else {
        checks.iter().any(|check| *check)
    }
}

fn retain_kinds(sprite: &mut OsbSprite, keep: impl Fn(CommandType) -> bool) {
    sprite.commands_mut().retain(|kind, _| keep(*kind));
    let loops = sprite.take_loops();
    for mut group in loops {
        group.commands_mut().retain(|kind, _| keep(*kind));
        if group
            .commands()
            .values()
            .any(|commands| !commands.is_empty())
        {
            sprite.push_loop(group);
        }
    }
    let triggers = sprite.take_triggers();
    for mut trigger in triggers {
        trigger.commands_mut().retain(|kind, _| keep(*kind));
        if trigger
            .commands()
            .values()
            .any(|commands| !commands.is_empty())
        {
            sprite.push_trigger(trigger);
        }
    }
}

fn for_each_command(sprite: &mut OsbSprite, mut visit: impl FnMut(CommandType, &mut Command)) {
    for (kind, commands) in sprite.commands_mut() {
        for command in commands {
            visit(*kind, command);
        }
    }
    for group in sprite.loops_mut() {
        for (kind, commands) in group.commands_mut() {
            for command in commands {
                visit(*kind, command);
            }
        }
    }
    for trigger in sprite.triggers_mut() {
        for (kind, commands) in trigger.commands_mut() {
            for command in commands {
                visit(*kind, command);
            }
        }
    }
}

fn apply_easing_intensity(sprite: &mut OsbSprite, intensity: &EasingIntensity) {
    let kinds = runtime_kinds(&intensity.kinds);
    for_each_command(sprite, |kind, command| {
        if selects(&kinds, kind) {
            command.easing_intensity = intensity.intensity;
        }
    });
}

fn apply_offset(sprite: &mut OsbSprite, offset: &CommandOffset) {
    let kinds = runtime_kinds(&offset.kinds);
    let delta = offset.offset;
    if kinds.is_empty() {
        // Everything moves: top-level commands and the groups themselves (group
        // command times are relative to their group).
        for commands in sprite.commands_mut().values_mut() {
            for command in commands {
                command.start_time += delta;
                command.end_time += delta;
            }
        }
        for group in sprite.loops_mut() {
            group.start_time += delta;
            group.end_time += delta;
        }
        for trigger in sprite.triggers_mut() {
            trigger.start_time += delta;
            trigger.end_time += delta;
            // Trigger-group commands use absolute storyboard times.
            for commands in trigger.commands_mut().values_mut() {
                for command in commands {
                    command.start_time += delta;
                    command.end_time += delta;
                }
            }
        }
        return;
    }
    for_each_command(sprite, |kind, command| {
        if kinds.contains(&kind) {
            command.start_time += delta;
            command.end_time += delta;
        }
    });
}

fn apply_loop(sprite: &mut OsbSprite, wrap: &CommandLoop) {
    let kinds = runtime_kinds(&wrap.kinds);
    let first = sprite
        .commands()
        .iter()
        .filter(|(kind, _)| selects(&kinds, **kind))
        .flat_map(|(_, commands)| commands.iter().map(|command| command.start_time))
        .fold(f64::INFINITY, f64::min);
    if !first.is_finite() {
        return;
    }
    let start = wrap.start_time.unwrap_or(first);
    let mut taken: Vec<(CommandType, Command)> = Vec::new();
    for (kind, commands) in sprite.commands_mut() {
        if !selects(&kinds, *kind) {
            continue;
        }
        let mut inside: Vec<Command> = Vec::new();
        let mut outside: Vec<Command> = Vec::new();
        for command in std::mem::take(commands) {
            if command.start_time >= start {
                inside.push(command);
            } else if command.end_time > start {
                // A command crossing the loop start is cut accurately; its
                // visible tail is repeated in the loop and its head stays
                // outside, so the intended motion is never degraded.
                let (left, right) = osb_runtime::storyboarding::split_command_at(
                    &command,
                    start,
                    osb_runtime::storyboarding::DEFAULT_EASING_STEP,
                );
                outside.extend(left);
                inside.extend(right);
            } else {
                outside.push(command);
            }
        }
        *commands = outside;
        taken.extend(inside.into_iter().map(|command| (*kind, command)));
    }
    sprite
        .commands_mut()
        .retain(|_, commands| !commands.is_empty());
    if taken.is_empty() {
        return;
    }
    taken.sort_by(|a, b| a.1.start_time.total_cmp(&b.1.start_time));
    sprite.start_loop_group(start, wrap.count.max(1) as f64);
    for (kind, mut command) in taken {
        command.start_time -= start;
        command.end_time -= start;
        sprite.push_command(kind, command);
    }
    sprite.end_group();
}

struct SpritePass<'a> {
    layer_index: usize,
    identifier: &'a str,
    include: Option<&'a GenerateFilter>,
    exclude: Option<&'a GenerateFilter>,
    include_kinds: Option<&'a HashSet<CommandType>>,
    exclude_kinds: Option<&'a HashSet<CommandType>>,
    options: &'a GenerateOptions,
    identities: &'a HashMap<(usize, usize), (Option<u64>, bool)>,
}

impl SpritePass<'_> {
    fn apply(&self, index: usize, sprite: &mut OsbSprite) {
        let (id, baked) = self
            .identities
            .get(&(self.layer_index, index))
            .copied()
            .unwrap_or((None, false));
        let identity = SpriteIdentity {
            layer: self.identifier,
            id,
            baked,
        };
        if self
            .include
            .is_some_and(|filter| !sprite_matches(filter, sprite, &identity, true))
            || self
                .exclude
                .is_some_and(|filter| sprite_matches(filter, sprite, &identity, false))
        {
            sprite.exclude = true;
            return;
        }
        if let Some(kinds) = self.include_kinds.filter(|kinds| !kinds.is_empty()) {
            retain_kinds(sprite, |kind| kinds.contains(&kind));
        }
        if let Some(kinds) = self.exclude_kinds.filter(|kinds| !kinds.is_empty()) {
            retain_kinds(sprite, |kind| !kinds.contains(&kind));
        }
        for intensity in &self.options.easing_intensities {
            apply_easing_intensity(sprite, intensity);
        }
        for offset in &self.options.offsets {
            apply_offset(sprite, offset);
        }
        for wrap in &self.options.loops {
            apply_loop(sprite, wrap);
        }
    }
}

/// Applies the generate options that act on the output storyboard: the
/// include/exclude sprite and command-kind filters, easing intensities, time
/// offsets and loops. `identities` maps `(layer, sprite)` to each sprite's
/// object id and whether it was baked.
pub(crate) fn apply_to_storyboard(
    storyboard: &mut Storyboard,
    options: &GenerateOptions,
    identities: &HashMap<(usize, usize), (Option<u64>, bool)>,
) {
    let include = options.include.as_ref();
    let exclude = options.exclude.as_ref();
    let include_kinds = include.map(|filter| runtime_kinds(&filter.kinds));
    let exclude_kinds = exclude.map(|filter| runtime_kinds(&filter.kinds));
    let handles: Vec<_> = storyboard
        .layer_handles()
        .into_iter()
        .map(|(handle, layer)| (handle, layer.identifier().to_string()))
        .collect();
    for (handle, identifier) in handles {
        let layer = storyboard.group_mut(handle);
        let layer_dropped = |filter: Option<&GenerateFilter>, every: bool| {
            filter.is_some_and(|filter| {
                !filter.layers.is_empty() && filter.layers.contains(&identifier) != every
            })
        };
        if layer_dropped(include, true) || layer_dropped(exclude, false) {
            for sample in layer.samples_mut() {
                sample.exclude = true;
            }
        }
        let pass = SpritePass {
            layer_index: handle.0,
            identifier: &identifier,
            include,
            exclude,
            include_kinds: include_kinds.as_ref(),
            exclude_kinds: exclude_kinds.as_ref(),
            options,
            identities,
        };
        let sprites = layer.sprites_mut();
        if options.multithreaded && sprites.len() > 1 {
            use rayon::prelude::*;
            sprites
                .par_iter_mut()
                .enumerate()
                .for_each(|(index, sprite)| pass.apply(index, sprite));
        } else {
            for (index, sprite) in sprites.iter_mut().enumerate() {
                pass.apply(index, sprite);
            }
        }
    }
}

fn parse<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn respond<T: serde::Serialize>(result: Result<T, String>) -> String {
    match result {
        Ok(value) => crate::to_json(&value),
        Err(error) => crate::error_json(&error),
    }
}

/// Every API command kind the easing conversion can target.
const ALL_COMMAND_KINDS: [StoryboardCommandKind; 11] = [
    StoryboardCommandKind::Move,
    StoryboardCommandKind::MoveX,
    StoryboardCommandKind::MoveY,
    StoryboardCommandKind::Scale,
    StoryboardCommandKind::ScaleVec,
    StoryboardCommandKind::Rotate,
    StoryboardCommandKind::Fade,
    StoryboardCommandKind::Color,
    StoryboardCommandKind::ColorHsb,
    StoryboardCommandKind::Parameter,
    StoryboardCommandKind::Anchor,
];

fn runtime_command_kind(kind: StoryboardCommandKind) -> osb_runtime::storyboarding::CommandType {
    match kind {
        StoryboardCommandKind::Move => osb_runtime::storyboarding::CommandType::Move,
        StoryboardCommandKind::MoveX => osb_runtime::storyboarding::CommandType::MoveX,
        StoryboardCommandKind::MoveY => osb_runtime::storyboarding::CommandType::MoveY,
        StoryboardCommandKind::Scale => osb_runtime::storyboarding::CommandType::Scale,
        StoryboardCommandKind::ScaleVec => osb_runtime::storyboarding::CommandType::ScaleVec,
        StoryboardCommandKind::Rotate => osb_runtime::storyboarding::CommandType::Rotate,
        StoryboardCommandKind::Fade => osb_runtime::storyboarding::CommandType::Fade,
        StoryboardCommandKind::Color => osb_runtime::storyboarding::CommandType::Color,
        StoryboardCommandKind::ColorHsb => osb_runtime::storyboarding::CommandType::ColorHsb,
        StoryboardCommandKind::Parameter => osb_runtime::storyboarding::CommandType::Parameter,
        StoryboardCommandKind::Anchor => osb_runtime::storyboarding::CommandType::Anchor,
    }
}

/// Bakes every easing selected by `sampling` in the storyboard's top-level,
/// loop and trigger commands into sampled linear commands.
pub(crate) fn apply_easing_bake_to_storyboard(
    storyboard: &mut Storyboard,
    sampling: &CommandSampling,
    options: &GenerateOptions,
) -> usize {
    let mut sampling = sampling.clone();
    if let Some(bake) = &options.easing_bake {
        sampling.easing_bake = Some(bake.clone());
    }
    let sampling = &sampling;
    let step = sampling.finest_time_step(options.time_step);
    let parallel = options.multithreaded;
    let bake = |storyboard: &mut Storyboard,
                config: &osb_runtime::storyboarding::EasingBakeOptions| {
        if parallel {
            osb_runtime::storyboarding::bake_storyboard_easings_parallel(storyboard, config, step)
        } else {
            osb_runtime::storyboarding::bake_storyboard_easings(storyboard, config, step)
        }
    };
    let mut converted = 0;
    if let Some(global) = sampling
        .easing_bake
        .as_ref()
        .and_then(|config| config.to_runtime())
    {
        converted += bake(storyboard, &global);
    }
    for kind in ALL_COMMAND_KINDS {
        let Some(own) = sampling.kind_easing_bake(kind) else {
            continue;
        };
        let Some(mut config) = own.to_runtime() else {
            continue;
        };
        let runtime_kind = runtime_command_kind(kind);
        if config
            .kinds
            .as_ref()
            .is_some_and(|kinds| !kinds.contains(&runtime_kind))
        {
            continue;
        }
        config.kinds = Some(vec![runtime_kind]);
        config.time_step = config.time_step.or(Some(step));
        converted += bake(storyboard, &config);
    }
    converted
}

/// Applies command sampling reduction and easing conversion to a storyboard's
/// sprites. Plain-sprite reduction runs only when sampling settings other than
/// easing conversion are present.
pub(crate) fn apply_sampling_to_storyboard(
    storyboard: &mut Storyboard,
    configured: &CommandSampling,
    options: &GenerateOptions,
) -> usize {
    let mut sampling = match &options.sampling {
        Some(over) => configured.merged(over),
        None => configured.clone(),
    };
    if let Some(bake) = &options.easing_bake {
        sampling.easing_bake = Some(bake.clone());
    }
    let mut channels = 0;
    if sampling.has_sampling_settings() {
        let runtime = sampling.to_runtime(options.time_step);
        let step = sampling.finest_time_step(options.time_step);
        let handles: Vec<_> = storyboard
            .layer_handles()
            .into_iter()
            .map(|(handle, _)| handle)
            .collect();
        for handle in handles {
            let sprites = storyboard.group_mut(handle).sprites_mut();
            if options.multithreaded && sprites.len() > 1 {
                use rayon::prelude::*;
                channels += sprites
                    .par_iter_mut()
                    .map(|sprite| {
                        osb_runtime::command_reduce::reduce_sprite_commands(sprite, &runtime, step)
                    })
                    .sum::<usize>();
            } else {
                for sprite in sprites {
                    channels +=
                        osb_runtime::command_reduce::reduce_sprite_commands(sprite, &runtime, step);
                }
            }
        }
    }
    apply_easing_bake_to_storyboard(storyboard, &sampling, options);
    channels
}

/// The `Generator.create*` sampling and generate-option factories.
pub(crate) const FACTORIES: [&str; 14] = [
    "Generator.createSampling",
    "Generator.createSamplingMove",
    "Generator.createSamplingMoveX",
    "Generator.createSamplingMoveY",
    "Generator.createSamplingScale",
    "Generator.createSamplingScaleVec",
    "Generator.createSamplingRotate",
    "Generator.createSamplingFade",
    "Generator.createSamplingColor",
    "Generator.createGenerateOptions",
    "Generator.createCommandOffset",
    "Generator.createCommandLoop",
    "Generator.createGenerateFilter",
    "Generator.createEasingIntensity",
];

/// Handles the stateless `Generator.create*` sampling and generate-option
/// factories; `None` for any other operation.
pub(crate) fn create(op: &str, value: &Value) -> Option<String> {
    macro_rules! kind {
        ($request:ty) => {
            respond(parse::<$request>(value).map(|request| request.resolve()))
        };
    }
    Some(match op {
        "Generator.createSampling" => kind!(osb_api::SamplingRequest),
        "Generator.createSamplingMove" => kind!(osb_api::SamplingMoveRequest),
        "Generator.createSamplingMoveX" => kind!(osb_api::SamplingMoveXRequest),
        "Generator.createSamplingMoveY" => kind!(osb_api::SamplingMoveYRequest),
        "Generator.createSamplingScale" => kind!(osb_api::SamplingScaleRequest),
        "Generator.createSamplingScaleVec" => kind!(osb_api::SamplingScaleVecRequest),
        "Generator.createSamplingRotate" => kind!(osb_api::SamplingRotateRequest),
        "Generator.createSamplingFade" => kind!(osb_api::SamplingFadeRequest),
        "Generator.createSamplingColor" => kind!(osb_api::SamplingColorRequest),
        "Generator.createGenerateOptions" => respond(
            parse::<osb_api::GenerateOptionsCreateRequest>(value).map(GenerateOptions::from),
        ),
        "Generator.createCommandOffset" => respond(
            parse::<osb_api::CommandOffsetCreateRequest>(value).map(|request| CommandOffset {
                offset: request.offset,
                kinds: request.kinds,
            }),
        ),
        "Generator.createCommandLoop" => respond(
            parse::<osb_api::CommandLoopCreateRequest>(value).map(|request| CommandLoop {
                count: request.count,
                start_time: request.start_time,
                kinds: request.kinds,
            }),
        ),
        "Generator.createGenerateFilter" => respond(
            parse::<osb_api::GenerateFilterCreateRequest>(value).map(|request| GenerateFilter {
                names: request.names,
                layers: request.layers,
                texture_paths: request.texture_paths,
                ids: request.ids,
                kinds: request.kinds,
            }),
        ),
        "Generator.createEasingIntensity" => respond(
            parse::<osb_api::EasingIntensityCreateRequest>(value).map(|request| EasingIntensity {
                intensity: request.intensity,
                kinds: request.kinds,
            }),
        ),
        _ => return None,
    })
}

/// Handles `Generator.configureSampling*`: layers the request over the
/// generator's `sampling` and returns the configured sampling. `None` for any
/// other operation.
pub(crate) fn configure(op: &str, value: &Value, sampling: &mut CommandSampling) -> Option<String> {
    macro_rules! kind {
        ($request:ty, $field:ident) => {{
            match parse::<$request>(value) {
                Ok(request) => {
                    let over = CommandSampling {
                        $field: Some(request.resolve()),
                        ..CommandSampling::default()
                    };
                    *sampling = sampling.merged(&over);
                    crate::to_json(&*sampling)
                }
                Err(error) => crate::error_json(&error),
            }
        }};
    }
    Some(match op {
        "Generator.configureSampling" => match parse::<osb_api::SamplingRequest>(value) {
            Ok(request) => {
                *sampling = sampling.merged(&request.resolve());
                crate::to_json(&*sampling)
            }
            Err(error) => crate::error_json(&error),
        },
        "Generator.configureSamplingMove" => kind!(osb_api::SamplingMoveRequest, move_),
        "Generator.configureSamplingMoveX" => kind!(osb_api::SamplingMoveXRequest, move_x),
        "Generator.configureSamplingMoveY" => kind!(osb_api::SamplingMoveYRequest, move_y),
        "Generator.configureSamplingScale" => kind!(osb_api::SamplingScaleRequest, scale),
        "Generator.configureSamplingScaleVec" => {
            kind!(osb_api::SamplingScaleVecRequest, scale_vec)
        }
        "Generator.configureSamplingRotate" => kind!(osb_api::SamplingRotateRequest, rotate),
        "Generator.configureSamplingFade" => kind!(osb_api::SamplingFadeRequest, fade),
        "Generator.configureSamplingColor" => kind!(osb_api::SamplingColorRequest, color),
        "Generator.sampling" => crate::to_json(&*sampling),
        _ => return None,
    })
}
