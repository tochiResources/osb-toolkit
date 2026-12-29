#[allow(unused_imports)]
use super::*;
use crate::after_effects::{
    apply_native_effect_channels, is_native_fill_effect, AeItem, AeItemKind,
};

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

/// Fine-grained import/export selection for After Effects baking.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeBakeFilter {
    /// Composition names/patterns to include (empty includes all).
    #[serde(default)]
    pub compositions: Vec<String>,
    /// Layer names/patterns (`*`/`?` wildcards; `id:<n>` / `ae:<n>` ids).
    #[serde(default)]
    pub include_layers: Vec<String>,
    /// Layer names/patterns to exclude.
    #[serde(default)]
    pub exclude_layers: Vec<String>,
    /// Layer types to include (`shape`, `text`, `image`, `solid`, `composition`, ...).
    #[serde(default)]
    pub include_layer_types: Vec<String>,
    /// Layer types to exclude.
    #[serde(default)]
    pub exclude_layer_types: Vec<String>,
    /// Storyboard layer identifiers (`Background`, `Foreground`, ...) to include.
    #[serde(default)]
    pub include_osb_layers: Vec<String>,
    /// Storyboard layer identifiers to exclude.
    #[serde(default)]
    pub exclude_osb_layers: Vec<String>,
    /// Effect match/display names or effect types to include (empty includes all).
    #[serde(default)]
    pub include_effects: Vec<String>,
    /// Effect match/display names or effect types to exclude.
    #[serde(default)]
    pub exclude_effects: Vec<String>,
    /// Channel/property names to include (e.g. `position`, `opacity`).
    #[serde(default)]
    pub include_channels: Vec<String>,
    /// Channel/property names to exclude.
    #[serde(default)]
    pub exclude_channels: Vec<String>,
    /// Vector axes/dimensions to include (`x`, `y`, `z`; empty includes all).
    #[serde(default)]
    pub dimensions: Vec<String>,
}

fn default_true() -> bool {
    true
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
    /// Detect consistently repeating commands baked from keyframes and turn
    /// them into loop groups (default `true`).
    pub detect_loops: bool,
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
    /// Bake shape/text/solid layers into cached textures when a rasterizer is
    /// supplied (default true).
    pub bake_textures: bool,
    /// Output folder for generated texture PNGs. When unset the storyboard
    /// paths are produced without writing files.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub texture_directory: Option<String>,
    /// Storyboard path prefix for generated textures (default `assetPrefix` + `ae/`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub texture_prefix: Option<String>,
    /// Bake text layers as per-glyph sprites with M/S/R/F/C commands.
    pub per_glyph_text: bool,
    /// Supersampling factor used for generated shape/solid textures.
    pub texture_supersample: u32,
    /// Expand precomposition layers into their child layers (default true).
    pub expand_precompositions: bool,
    /// Fine-grained composition/layer/type/effect/channel/dimension selection.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub bake_filter: Option<AeBakeFilter>,
    /// Rasterize per-frame texture animations (CPU, no aerender) for layers
    /// whose effects or animated content cannot be represented by commands
    /// (default true when a rasterizer is supplied).
    pub auto_bake_frames: bool,
    /// Frame rate for automatically baked texture animations (default: the
    /// composition frame rate, then 30 fps).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub animation_frame_rate: Option<f64>,
    /// Maximum number of frames generated for one layer (default 600).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_baked_frames: Option<u32>,
    /// Render resolution multiplier for single (static) sprite textures
    /// (default 1.0). The sprite scale commands are compensated so on-screen
    /// size is unchanged.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sprite_scale: Option<f64>,
    /// Render resolution multiplier for animation frame sequences (default:
    /// `spriteScale`, then 1.0). Scale commands are compensated as well.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub animation_scale: Option<f64>,
    /// Extra milliseconds rendered on each side of an unsupported-property
    /// span when splitting a layer into baked and supported segments.
    #[serde(default)]
    pub segment_bleed_ms: f64,
    /// Overlap in milliseconds between baked segments and supported rest
    /// segments; gaps smaller than this merge into one baked segment.
    #[serde(default)]
    pub segment_overlap_ms: f64,
    /// Processing backend preference (`auto`/`cpu`/`gpu`; `auto` by default).
    #[serde(default)]
    pub backend: crate::processing::ProcessingBackend,
    /// Enable GPU hardware acceleration where available (default true; false
    /// forces CPU processing and reports GPU-only effects as skipped).
    #[serde(default = "default_true")]
    pub hardware_acceleration: bool,
    /// Maximum CPU worker threads.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_cpu_cores: Option<u32>,
    /// Explicit logical CPU core indices to use.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub cpu_cores: Vec<u32>,
    /// Maximum GPU VRAM budget in MiB.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_gpu_vram_mb: Option<u32>,
    /// Explicit GPU adapter index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gpu_index: Option<u32>,
    /// Preferred GPU adapter name substring.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gpu_adapter: Option<String>,
    /// Maximum GPU frames allowed in flight.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_gpu_frames: Option<u32>,
    /// Maximum CPU memory budget in MiB.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_memory_mb: Option<u32>,
    /// Store generated textures and frames on disk instead of only in memory.
    #[serde(default)]
    pub disk_cache: bool,
    /// Cache folder paths (all created when missing; writes go to the first).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub cache_directories: Vec<String>,
    /// Use Adobe After Effects disk-cache composition frames when the project
    /// stores disk-cache settings/data or Adobe cache directories are supplied
    /// (true by default; only full-resolution complete composition frames are used).
    #[serde(default = "default_true")]
    pub adobe_disk_cache: bool,
    /// Adobe After Effects disk-cache folder (created when missing). When
    /// unset, the project's stored cache directory and/or the directory list
    /// below are used.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub adobe_disk_cache_directory: Option<String>,
    /// Additional Adobe After Effects disk-cache folders to search for
    /// full-resolution `.aecache` composition frames (created when missing).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub adobe_disk_cache_directories: Vec<String>,
    /// Cache generated results and textures in the shared memory/disk cache
    /// (true by default; false disables cache reads and writes).
    #[serde(default = "default_true")]
    pub cache: bool,
    /// How 3D layers and cameras are projected (`auto` uses perspective 3D for
    /// 3D layers/cameras and the flat 2D transform otherwise).
    #[serde(default)]
    pub projection: super::AeProjectionMode,
    /// Perspective-correctly warp baked 3D textures into screen space (default
    /// true). When false, 3D perspective is approximated by sprite channels.
    #[serde(default = "default_true")]
    pub projection_warp: bool,
    /// Fade/clip layers near or behind the camera (default true).
    #[serde(default = "default_true")]
    pub projection_depth_fade: bool,
    /// Occlusion culling / hidden-surface removal / visible-surface
    /// determination options applied to the bake.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<crate::storyboarding3d::OcclusionOptions>,
    /// How sprite-producing effects (Audio Spectrum/Waveform, CC Particle
    /// World/Systems II/Mr. Mercury, CC Rainfall/Snowfall/Bubbles/Drizzle/Star
    /// Burst, Radio Waves, Foam, Shatter, Card Dance, CC Pixel Polly,
    /// Lightning, Advanced Lightning, Numbers, Timecode, Stroke, Write-on,
    /// Vegas, Scribble) are baked: `computed` (default)
    /// turns their parameters into sprites and commands, `rasterized` renders
    /// them into textures or animation frames.
    #[serde(default)]
    pub generator_effects: super::AeGeneratorEffectMode,
    /// Most sprites one computed effect may produce (default 256): bars,
    /// waveform samples, pooled particle, bubble, ripple or wave-edge sprites,
    /// weather items, star discs, layer pieces or cards, bolt segments, glyphs,
    /// stroke and scribble bars or dabs.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_generated_sprites: Option<u32>,
    /// The beatmap folder the storyboard is written to. Footage inside it keeps
    /// its path relative to it, without `asset_prefix`, and image sequences
    /// in it are counted on disk.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mapset_root: Option<String>,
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
            detect_loops: true,
            expression_enabled: true,
            expression_sample_step_ms: None,
            expression_max_steps: None,
            expression_errors: None,
            bake_textures: true,
            texture_directory: None,
            texture_prefix: None,
            per_glyph_text: false,
            texture_supersample: 1,
            expand_precompositions: true,
            bake_filter: None,
            auto_bake_frames: true,
            animation_frame_rate: None,
            max_baked_frames: None,
            sprite_scale: None,
            animation_scale: None,
            segment_bleed_ms: 0.0,
            segment_overlap_ms: 0.0,
            backend: crate::processing::ProcessingBackend::Auto,
            hardware_acceleration: true,
            max_cpu_cores: None,
            cpu_cores: Vec::new(),
            max_gpu_vram_mb: None,
            gpu_index: None,
            gpu_adapter: None,
            max_gpu_frames: None,
            max_memory_mb: None,
            disk_cache: false,
            cache_directories: Vec::new(),
            adobe_disk_cache: true,
            adobe_disk_cache_directory: None,
            adobe_disk_cache_directories: Vec::new(),
            cache: true,
            projection: super::AeProjectionMode::Auto,
            projection_warp: true,
            projection_depth_fade: true,
            occlusion: None,
            generator_effects: super::AeGeneratorEffectMode::Computed,
            max_generated_sprites: None,
            mapset_root: None,
        }
    }
}

impl AeStoryboardOptions {
    /// Shared processing/resource/cache settings.
    pub fn processing_settings(&self) -> crate::processing::ProcessingSettings {
        crate::processing::ProcessingSettings {
            backend: self.backend,
            hardware_acceleration: self.hardware_acceleration,
            max_cpu_cores: self.max_cpu_cores,
            cpu_cores: self.cpu_cores.clone(),
            max_gpu_vram_mb: self.max_gpu_vram_mb,
            gpu_index: self.gpu_index,
            gpu_adapter: self.gpu_adapter.clone(),
            max_gpu_frames: self.max_gpu_frames,
            max_memory_mb: self.max_memory_mb,
            disk_cache: self.disk_cache,
            cache_directories: self.cache_directories.clone(),
        }
    }

    /// Render resolution multiplier for the given artifact kind.
    pub fn render_scale(&self, animation: bool) -> f64 {
        let fallback = self.sprite_scale.unwrap_or(1.0);
        let scale = if animation {
            self.animation_scale.unwrap_or(fallback)
        } else {
            fallback
        };
        if scale.is_finite() {
            scale.clamp(0.05, 16.0)
        } else {
            1.0
        }
    }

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

fn scale_axis_sample(keys: &[AeKeyframe], time: f64) -> f64 {
    if keys.is_empty() {
        return 1.0;
    }
    crate::after_effects::sample_channel_keyframes(keys, time)
        .map(|(value, _)| value)
        .unwrap_or(1.0)
}

fn key_at_time(keys: &[AeKeyframe], time: f64) -> Option<&AeKeyframe> {
    keys.iter().find(|key| (key.time - time).abs() <= 1e-9)
}

fn same_bezier(
    left: Option<&crate::animations::CubicBezierEasing>,
    right: Option<&crate::animations::CubicBezierEasing>,
) -> bool {
    match (left, right) {
        (None, None) => true,
        (Some(a), Some(b)) => {
            a.x1 == b.x1
                && a.y1 == b.y1
                && a.x2 == b.x2
                && a.y2 == b.y2
                && a.intensity == b.intensity
        }
        _ => false,
    }
}

fn same_timing(left: &AeKeyframe, right: &AeKeyframe) -> bool {
    left.easing == right.easing
        && left.hold == right.hold
        && same_bezier(left.bezier.as_ref(), right.bezier.as_ref())
}

fn push_scale_vec(
    sprite: &mut OsbSprite,
    start_time: f64,
    end_time: f64,
    from: Vec2,
    to: Vec2,
    timing: Option<&AeKeyframe>,
) {
    let easing = timing.map_or(OsbEasing::None, |key| key.easing);
    let mut command = Command::new(
        start_time,
        end_time,
        easing,
        CommandValue::Vector2(from),
        CommandValue::Vector2(to),
    );
    if let Some(key) = timing {
        if !key.hold {
            command.cubic_bezier = key.bezier;
        }
    }
    sprite.push_command(CommandType::ScaleVec, command);
}

fn scale_value_differs(a: f64, b: f64) -> bool {
    (a - b).abs() > 1e-4 * a.abs().max(b.abs()).max(1.0)
}

/// Convert independent AE scale axes into osu! `ScaleVec` commands. osu! has
/// only uniform scalar `S` and vector `V` scale commands, so mismatched X/Y
/// keys (or one animated axis against a static one) must be resampled onto a
/// common timeline instead of broadcasting one axis to both.
pub(super) fn scale_commands(sprite: &mut OsbSprite, x_keys: &[AeKeyframe], y_keys: &[AeKeyframe]) {
    if x_keys.is_empty() && y_keys.is_empty() {
        return;
    }
    if axes_align(x_keys, y_keys) {
        vector_commands(sprite, CommandType::ScaleVec, x_keys, y_keys);
        return;
    }
    if x_keys.len() <= 1 && y_keys.len() <= 1 {
        let time = x_keys
            .first()
            .or_else(|| y_keys.first())
            .map_or(0.0, |key| key.time);
        let value = Vec2::new(
            scale_axis_sample(x_keys, time),
            scale_axis_sample(y_keys, time),
        );
        push_scale_vec(sprite, time, time, value, value, None);
        return;
    }
    // One axis is static and the other carries the animation: keep the
    // animated axis' exact keys, timing and holds while sampling the constant
    // axis at each boundary.
    if x_keys.len() <= 1 || y_keys.len() <= 1 {
        let animated = if x_keys.len() > 1 { x_keys } else { y_keys };
        for (start, end) in segments(animated) {
            let end_time = end.map_or(start.time, |key| key.time);
            let from = Vec2::new(
                scale_axis_sample(x_keys, start.time),
                scale_axis_sample(y_keys, start.time),
            );
            let to = if start.hold {
                from
            } else {
                Vec2::new(
                    scale_axis_sample(x_keys, end_time),
                    scale_axis_sample(y_keys, end_time),
                )
            };
            push_scale_vec(sprite, start.time, end_time, from, to, Some(start));
        }
        return;
    }

    let mut times: Vec<f64> = x_keys
        .iter()
        .chain(y_keys)
        .map(|key| key.time)
        .filter(|time| time.is_finite())
        .collect();
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    if times.len() <= 1 {
        let time = times.first().copied().unwrap_or(0.0);
        let value = Vec2::new(
            scale_axis_sample(x_keys, time),
            scale_axis_sample(y_keys, time),
        );
        push_scale_vec(sprite, time, time, value, value, None);
        return;
    }
    for pair in times.windows(2) {
        let (start_time, end_time) = (pair[0], pair[1]);
        if end_time <= start_time {
            continue;
        }
        let from = Vec2::new(
            scale_axis_sample(x_keys, start_time),
            scale_axis_sample(y_keys, start_time),
        );
        let to = Vec2::new(
            scale_axis_sample(x_keys, end_time),
            scale_axis_sample(y_keys, end_time),
        );
        let shared = match (
            key_at_time(x_keys, start_time),
            key_at_time(y_keys, start_time),
        ) {
            (Some(x_key), Some(y_key)) if same_timing(x_key, y_key) => Some(x_key),
            _ => None,
        };
        if let Some(timing) = shared {
            let end_value = if timing.hold { from } else { to };
            push_scale_vec(sprite, start_time, end_time, from, end_value, Some(timing));
            continue;
        }
        let midpoint = (start_time + end_time) / 2.0;
        let middle = Vec2::new(
            scale_axis_sample(x_keys, midpoint),
            scale_axis_sample(y_keys, midpoint),
        );
        let linear = Vec2::new((from.x + to.x) / 2.0, (from.y + to.y) / 2.0);
        let nonlinear =
            scale_value_differs(middle.x, linear.x) || scale_value_differs(middle.y, linear.y);
        if !nonlinear {
            push_scale_vec(sprite, start_time, end_time, from, to, None);
            continue;
        }
        // Differing key times or curves on X/Y: sample both axes densely enough
        // that the combined vector keeps the eased shape.
        let span = end_time - start_time;
        let subdivisions = ((span / (1000.0 / 60.0)).ceil() as usize).clamp(2, 512);
        for index in 0..subdivisions {
            let a = start_time + span * index as f64 / subdivisions as f64;
            let b = start_time + span * (index + 1) as f64 / subdivisions as f64;
            let a_value = if index == 0 {
                from
            } else {
                Vec2::new(scale_axis_sample(x_keys, a), scale_axis_sample(y_keys, a))
            };
            let b_value = if index + 1 == subdivisions {
                to
            } else {
                Vec2::new(scale_axis_sample(x_keys, b), scale_axis_sample(y_keys, b))
            };
            push_scale_vec(sprite, a, b, a_value, b_value, None);
        }
    }
}

pub(super) fn resolve_path(layer: &AeLayer, options: &AeStoryboardOptions) -> String {
    let raw = layer.path.clone().unwrap_or_else(|| layer.name.clone());
    // A WAV copy made for After Effects stands in for the mapset's original
    // audio file, which is what the storyboard references.
    if layer.layer_type == AeLayerType::Audio {
        if let Some(original) = crate::after_effects::ae_audio_source_path(&raw) {
            return original;
        }
    }
    super::ae_paths::storyboard_path(&raw, options)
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
    /// The effects attached to this layer (own effects plus the effects of
    /// adjustment layers above it), preserved as storyboard effect metadata.
    pub effects: Vec<crate::storyboarding::StoryboardEffect>,
}

/// Collects the effects that apply to layer in comp: first the adjustment
/// layers above it (in stack order), then its own enabled effects.
pub(super) fn storyboard_effects(
    comp: &AeItem,
    layer: &AeLayer,
) -> Vec<crate::storyboarding::StoryboardEffect> {
    let mut out = Vec::new();
    let mut adjustments: Vec<&AeLayer> = super::ae_frames::adjustment_layers(comp, layer);
    adjustments.sort_by_key(|candidate| candidate.index);
    for adjustment in adjustments {
        if !adjustment.effects_enabled {
            continue;
        }
        for effect in &adjustment.effects {
            if effect.enabled {
                out.push(crate::storyboarding::StoryboardEffect::from_ae_effect(
                    effect,
                ));
            }
        }
    }
    if layer.effects_enabled {
        for effect in &layer.effects {
            if effect.enabled {
                out.push(crate::storyboarding::StoryboardEffect::from_ae_effect(
                    effect,
                ));
            }
        }
    }
    out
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

/// Tags the transform property expressions the AEP builder writes to replay a
/// storyboard loop (`L` group): `// AeToOsb.loop [[start,period,end],...]`
/// in storyboard milliseconds, the first iteration keyed from `start`.
pub const LOOP_EXPRESSION_TAG: &str = "// AeToOsb.loop";

/// The loop windows (`[first iteration start, period, end]`, ms) of an
/// expression tagged [`LOOP_EXPRESSION_TAG`], or `None` for any other source.
pub fn loop_expression_windows(source: &str) -> Option<Vec<[f64; 3]>> {
    let header = source.trim_start().lines().next()?;
    let list = header.strip_prefix(LOOP_EXPRESSION_TAG)?.trim();
    let windows: Vec<[f64; 3]> = serde_json::from_str(list).ok()?;
    let valid = windows
        .iter()
        .all(|[start, span, end]| start.is_finite() && *span > 0.0 && end > start);
    (valid && !windows.is_empty()).then_some(windows)
}

/// The command kinds a transform property's expression drives.
fn loop_expression_kinds(property: &str) -> &'static [CommandType] {
    let property = property.to_ascii_lowercase();
    if property.contains("position") {
        &[CommandType::Move, CommandType::MoveX, CommandType::MoveY]
    } else if property.contains("scale") {
        &[CommandType::Scale, CommandType::ScaleVec]
    } else if property.contains("rotat") {
        &[CommandType::Rotate]
    } else if property.contains("opacity") {
        &[CommandType::Fade]
    } else {
        &[]
    }
}

/// Folds the keyed first iteration of each loop the AEP builder kept as a
/// [`LOOP_EXPRESSION_TAG`] expression back into an `L` group, so a storyboard
/// round-trips through After Effects with its loops intact. Channels sharing a
/// window share one group.
fn fold_loop_expressions(sprite: &mut OsbSprite, layer: &AeLayer) {
    // Keys are snapped to composition frames; allow half a 30 fps frame.
    const TOLERANCE: f64 = 17.0;
    let mut groups: Vec<([f64; 3], Vec<CommandType>)> = Vec::new();
    for expression in &layer.expressions {
        let Some(windows) = loop_expression_windows(&expression.source) else {
            continue;
        };
        let property = expression
            .match_name
            .as_deref()
            .unwrap_or(expression.property.as_str());
        let kinds = loop_expression_kinds(property);
        for window in windows {
            match groups.iter_mut().find(|(existing, _)| {
                existing
                    .iter()
                    .zip(&window)
                    .all(|(a, b)| (a - b).abs() < 1e-6)
            }) {
                Some((_, existing)) => existing.extend_from_slice(kinds),
                None => groups.push((window, kinds.to_vec())),
            }
        }
    }
    for ([start, span, end], kinds) in groups {
        let count = ((end - start) / span).round().max(1.0) as i32;
        let mut group = crate::storyboarding::Loop::new(start, end, count, OsbLoopType::LoopOnce);
        for kind in kinds {
            let Some(commands) = sprite.commands_mut().get_mut(&kind) else {
                continue;
            };
            let (inside, outside): (Vec<_>, Vec<_>) = commands.drain(..).partition(|command| {
                command.start_time >= start - TOLERANCE
                    && command.end_time <= start + span + TOLERANCE
            });
            *commands = outside;
            for mut command in inside {
                command.start_time = (command.start_time - start).max(0.0);
                command.end_time = (command.end_time - start).max(command.start_time);
                group.commands_mut().entry(kind).or_default().push(command);
            }
        }
        if group
            .commands()
            .values()
            .any(|commands| !commands.is_empty())
        {
            sprite.push_loop(group);
        }
    }
    sprite
        .commands_mut()
        .retain(|_, commands| !commands.is_empty());
}

/// The loop mode encoded by a sequence layer's Time Remapping expression.
///
/// The AEP builder writes a modulo expression for `LoopForever` and a
/// `Math.min(... lastFrame ...)` clamp for `LoopOnce`; infer the authored mode
/// back when baking an existing project so looping sequences round-trip.
fn sequence_loop_type(layer: &AeLayer) -> OsbLoopType {
    // Expression baking (and static parsing live snapshots) may mark the
    // expression disabled after sampling its channel, so inspect the stored
    // source even when disabled.
    for expression in &layer.expressions {
        let property = expression
            .match_name
            .as_deref()
            .unwrap_or(expression.property.as_str());
        if !matches!(
            property,
            "ADBE Time Remapping" | "timeRemap" | "timeremapping"
        ) {
            continue;
        }
        let source = expression.source.as_str();
        if source.contains("Math.min") && source.contains("Math.floor") {
            return OsbLoopType::LoopOnce;
        }
    }
    OsbLoopType::LoopForever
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
        let frame_delay = (1000.0 / frame_rate).max(1.0);
        let frames = layer
            .path
            .as_deref()
            .filter(|_| layer.layer_type == AeLayerType::Sequence)
            .and_then(|source| super::ae_paths::sequence_frames(source, &layer.name, options));
        let frame_count = match &frames {
            Some(frames) => {
                sprite.texture_path = frames.path.clone();
                frames.frame_count
            }
            None => ((layer.end_time - layer.start_time) / frame_delay)
                .round()
                .max(1.0) as i32,
        };
        sprite.animation = Some(crate::storyboarding::AnimationMeta {
            frame_count,
            frame_delay,
            loop_type: sequence_loop_type(layer),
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
    scale_commands(sprite, scale_x, scale_y);
    let fill_color = channel(layer, "fillColor", "");
    if !fill_color.is_empty() {
        color_commands(sprite, fill_color);
    } else {
        color_commands(sprite, channel(layer, "strokeColor", ""));
    }
    if !is_static {
        if axes_align(position_x, position_y) {
            vector_commands(sprite, CommandType::Move, position_x, position_y);
        } else {
            scalar_commands(sprite, CommandType::MoveX, position_x);
            scalar_commands(sprite, CommandType::MoveY, position_y);
        }
    }
    fold_loop_expressions(sprite, layer);
    if options.clip_to_layer {
        sprite.clip_to(Some(layer.start_time), Some(layer.end_time));
    }
    (osb_layer, BakedObject::Sprite(Box::new(sprite.clone())))
}

pub(super) fn structured_prefix(name: &str) -> Option<&str> {
    let trimmed = name.trim_start();
    if !trimmed.starts_with('(') {
        return None;
    }
    let end = trimmed.find(')')?;
    Some(trimmed[1..end].trim())
}

pub(super) fn composition_osb_layer(name: &str) -> Option<OsbLayer> {
    let prefix = structured_prefix(name)?;
    OsbLayer::from_name(prefix)
}

pub(super) fn is_structured_comp_name(name: &str) -> bool {
    let Some(prefix) = structured_prefix(name) else {
        return false;
    };
    prefix.eq_ignore_ascii_case("Main")
        || prefix.eq_ignore_ascii_case("Samples")
        || OsbLayer::from_name(prefix).is_some()
}

pub(super) fn is_structured_main(composition: &AeItem) -> bool {
    let prefix_is_main = structured_prefix(&composition.name)
        .is_some_and(|prefix| prefix.eq_ignore_ascii_case("Main"));
    prefix_is_main
        || composition
            .markers
            .iter()
            .any(|marker| marker.comment.starts_with("AeToOsb.imported"))
}

pub(super) fn find_composition<'a>(project: &'a AeProject, layer: &AeLayer) -> Option<&'a AeItem> {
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

/// Bake every supported, visible layer of every composition (or of
/// `options.composition`), in composition then layer order. AeToOsb's
/// structured `(Main)` compositions bake the nested `(Layer)` / `(Samples)`
/// compositions instead of flattening them into placeholder sprites, and
/// deduplicate their sync audio tracks.
pub(super) fn prepared_project<'a>(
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
    let has_native_effects = project.items.iter().any(|item| {
        item.layers
            .iter()
            .any(|layer| layer.effects.iter().any(is_native_fill_effect))
    });
    if !has_expressions && !has_native_effects {
        return std::borrow::Cow::Borrowed(project);
    }
    let mut prepared = project.clone();
    if has_expressions {
        crate::after_effects::bake_ae_expressions(&mut prepared, &expression_options);
    }
    for item in &mut prepared.items {
        for layer in &mut item.layers {
            apply_native_effect_channels(layer);
        }
    }
    std::borrow::Cow::Owned(prepared)
}

/// Apply the fine-grained composition/layer/type/osb-layer/effect/channel/
/// dimension selection to a project clone.
pub(super) fn filtered_project<'a>(
    project: &'a AeProject,
    options: &AeStoryboardOptions,
) -> std::borrow::Cow<'a, AeProject> {
    let Some(filter) = options.bake_filter.as_ref() else {
        return prepared_project(project, options);
    };
    let mut filtered = prepared_project(project, options).into_owned();
    super::ae_filter::apply(&mut filtered, filter);
    std::borrow::Cow::Owned(filtered)
}

pub fn bake_ae_layers(project: &AeProject, options: &AeStoryboardOptions) -> Vec<BakedLayer> {
    super::ae_bake::bake_ae_layers_with(project, options, None)
        .map(|(layers, _report)| layers)
        .unwrap_or_default()
}

/// Bake an After Effects project into a storyboard: every supported, visible
/// layer of every composition (or of `options.composition`) becomes a sprite,
/// animation or sample, in composition then layer order.
pub fn from_ae_project(project: &AeProject, options: &AeStoryboardOptions) -> Storyboard {
    super::ae_bake::from_ae_project_with(project, options, None)
        .map(|(storyboard, _report)| storyboard)
        .unwrap_or_else(|_| Storyboard::new())
}
