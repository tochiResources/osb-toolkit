#[allow(unused_imports)]
use super::*;

/// Shifts generated commands in time.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandOffset {
    /// The offset in milliseconds added to the command times.
    pub offset: f64,
    /// The command kinds to shift; empty shifts every command, loop and trigger.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// Wraps generated commands in a loop group, like `startLoopGroup`.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandLoop {
    /// How many times the loop repeats.
    pub count: i32,
    /// The loop start time in milliseconds (default: each sprite's first wrapped
    /// command); wrapped command times become relative to it.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start_time: Option<f64>,
    /// The command kinds to wrap; empty wraps every top-level command.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// Selects generated layers, sprites, objects and command kinds.
///
/// As `include`, a sprite is kept when it matches every non-empty list and only
/// the listed command kinds are kept. As `exclude`, a sprite is dropped when it
/// matches any non-empty list and the listed command kinds are dropped.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GenerateFilter {
    /// Sprite or object names (a sprite's `setName`, an object's `name`; an
    /// object matches its sprites and children).
    #[serde(default)]
    pub names: Vec<String>,
    /// Storyboard layer identifiers (`Foreground`, or a named layer).
    #[serde(default)]
    pub layers: Vec<String>,
    /// Sprite texture paths.
    #[serde(default)]
    pub texture_paths: Vec<String>,
    /// Stored object ids (`Node2d.id`/`Node3d.id`; an object matches its sprites
    /// and children).
    #[serde(default)]
    pub ids: Vec<u64>,
    /// Command kinds.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// Sets the easing intensity of generated commands.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EasingIntensity {
    /// The easing intensity (`1` is the plain easing).
    pub intensity: f64,
    /// The command kinds to re-ease; empty re-eases every command.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

fn default_true() -> bool {
    true
}

/// Options for `Generator.generate` and `Generator.generateScene`.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GenerateOptions {
    /// Generate concurrently with multiple threads (default `true`).
    #[serde(default = "default_true", alias = "multithread")]
    #[schema(default = true)]
    pub multithreaded: bool,
    /// The sample step in milliseconds for baked objects (default `16`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The command sampling, layered over the generator's configured sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sampling: Option<CommandSampling>,
    /// Converts selected easings into sampled linear commands (disabled by default).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        alias = "convertEasings",
        alias = "easingConversion",
        alias = "bakeEasings"
    )]
    pub easing_bake: Option<EasingBake>,
    /// Time offsets applied to the generated commands.
    #[serde(default)]
    pub offsets: Vec<CommandOffset>,
    /// Loop groups wrapping the generated commands.
    #[serde(default)]
    pub loops: Vec<CommandLoop>,
    /// What to keep (everything when absent).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub include: Option<GenerateFilter>,
    /// What to drop (nothing when absent).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub exclude: Option<GenerateFilter>,
    /// Easing intensities applied to the generated commands.
    #[serde(default)]
    pub easing_intensities: Vec<EasingIntensity>,
    /// Processing backend preference (`auto`/`cpu`/`gpu`; `auto` by default).
    #[serde(default)]
    pub backend: osb_runtime::processing::ProcessingBackend,
    /// Enable GPU hardware acceleration where available (default true; false
    /// forces CPU processing and reports GPU-only effects as skipped).
    #[serde(default = "default_true")]
    #[schema(default = true)]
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
    /// Store generated artifacts in a disk cache instead of only memory.
    #[serde(default)]
    pub disk_cache: bool,
    /// Cache folder paths (created when missing; writes go to the first).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub cache_directories: Vec<String>,
    /// Use Adobe After Effects disk-cache composition frames when the project
    /// stores disk-cache settings/data or Adobe cache directories are supplied
    /// (true by default; only full-resolution complete composition frames are used).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub adobe_disk_cache: bool,
    /// Adobe After Effects disk-cache folder (created when missing).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub adobe_disk_cache_directory: Option<String>,
    /// Additional Adobe After Effects disk-cache folders to search.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub adobe_disk_cache_directories: Vec<String>,
    /// Render resolution multiplier for generated sprite textures.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sprite_scale: Option<f64>,
    /// Render resolution multiplier for generated animation frames.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub animation_scale: Option<f64>,
    /// Cache generated results in the shared memory/disk cache (true by
    /// default; false disables cache reads and writes).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub cache: bool,
    /// How 3D layers and cameras are projected (`auto`/`flat2d`/
    /// `orthographic`/`perspective`).
    #[serde(default)]
    pub projection: crate::import_plan::AeProjectionMode,
    /// Perspective-correctly warp baked 3D textures into screen space (default
    /// true).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub projection_warp: bool,
    /// Fade/clip layers near or behind the camera (default true).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub projection_depth_fade: bool,
    /// Occlusion culling / hidden-surface removal / visible-surface
    /// determination options applied to the bake.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<crate::storyboarding3d::OcclusionOptions>,
}

impl GenerateOptions {
    /// Shared processing/resource/cache settings.
    pub fn processing_settings(&self) -> osb_runtime::processing::ProcessingSettings {
        osb_runtime::processing::ProcessingSettings {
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
}

impl Default for GenerateOptions {
    fn default() -> Self {
        GenerateOptions {
            multithreaded: true,
            time_step: None,
            sampling: None,
            easing_bake: None,
            offsets: Vec::new(),
            loops: Vec::new(),
            include: None,
            exclude: None,
            easing_intensities: Vec::new(),
            backend: osb_runtime::processing::ProcessingBackend::Auto,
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
            sprite_scale: None,
            animation_scale: None,
            cache: true,
            projection: crate::import_plan::AeProjectionMode::Auto,
            projection_warp: true,
            projection_depth_fade: true,
            occlusion: None,
        }
    }
}

/// `Generator.generate`: options for the built storyboard.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorGenerateRequest {
    /// The generate options (time step, sampling, filters, easing intensities,
    /// offsets and loops), from `Generator.createGenerateOptions`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<GenerateOptions>,
}

impl GeneratorGenerateRequest {
    /// The generate options this request describes.
    pub fn resolve(&self) -> GenerateOptions {
        self.options.clone().unwrap_or_default()
    }
}

/// `Generator.createGenerateOptions`: build generate options.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GenerateOptionsCreateRequest {
    /// Generate concurrently with multiple threads (default `true`).
    #[serde(default = "default_true", alias = "multithread")]
    #[schema(default = true)]
    pub multithreaded: bool,
    /// The sample step in milliseconds for baked objects.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The command sampling, from `Generator.createSampling`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sampling: Option<CommandSampling>,
    /// Converts selected easings into sampled linear commands (disabled by default).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        alias = "convertEasings",
        alias = "easingConversion",
        alias = "bakeEasings"
    )]
    pub easing_bake: Option<EasingBake>,
    /// Time offsets, from `Generator.createCommandOffset`.
    #[serde(default)]
    pub offsets: Vec<CommandOffset>,
    /// Loop groups, from `Generator.createCommandLoop`.
    #[serde(default)]
    pub loops: Vec<CommandLoop>,
    /// What to keep, from `Generator.createGenerateFilter`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub include: Option<GenerateFilter>,
    /// What to drop, from `Generator.createGenerateFilter`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub exclude: Option<GenerateFilter>,
    /// Easing intensities, from `Generator.createEasingIntensity`.
    #[serde(default)]
    pub easing_intensities: Vec<EasingIntensity>,
    /// Processing backend preference (`auto`/`cpu`/`gpu`).
    #[serde(default)]
    pub backend: osb_runtime::processing::ProcessingBackend,
    /// Enable GPU hardware acceleration where available (default true; false
    /// forces CPU processing and reports GPU-only effects as skipped).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub hardware_acceleration: bool,
    /// Maximum CPU worker threads.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_cpu_cores: Option<u32>,
    /// Explicit logical CPU core indices.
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
    /// Store generated artifacts in a disk cache.
    #[serde(default)]
    pub disk_cache: bool,
    /// Cache folder paths.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub cache_directories: Vec<String>,
    /// Use Adobe After Effects disk-cache composition frames (default true).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub adobe_disk_cache: bool,
    /// Adobe After Effects disk-cache folder (created when missing).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub adobe_disk_cache_directory: Option<String>,
    /// Additional Adobe After Effects disk-cache folders to search.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub adobe_disk_cache_directories: Vec<String>,
    /// Render resolution multiplier for generated sprites.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sprite_scale: Option<f64>,
    /// Render resolution multiplier for generated animation frames.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub animation_scale: Option<f64>,
    /// Cache generated results in the shared memory/disk cache (true by
    /// default; false disables cache reads and writes).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub cache: bool,
    /// How 3D layers and cameras are projected (`auto`/`flat2d`/
    /// `orthographic`/`perspective`).
    #[serde(default)]
    pub projection: crate::import_plan::AeProjectionMode,
    /// Perspective-correctly warp baked 3D textures into screen space (default
    /// true).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub projection_warp: bool,
    /// Fade/clip layers near or behind the camera (default true).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub projection_depth_fade: bool,
    /// Occlusion culling / hidden-surface removal / visible-surface
    /// determination options applied to the bake.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<crate::storyboarding3d::OcclusionOptions>,
}

impl Default for GenerateOptionsCreateRequest {
    fn default() -> Self {
        GenerateOptionsCreateRequest {
            multithreaded: true,
            time_step: None,
            sampling: None,
            easing_bake: None,
            offsets: Vec::new(),
            loops: Vec::new(),
            include: None,
            exclude: None,
            easing_intensities: Vec::new(),
            backend: osb_runtime::processing::ProcessingBackend::Auto,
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
            sprite_scale: None,
            animation_scale: None,
            cache: true,
            projection: crate::import_plan::AeProjectionMode::Auto,
            projection_warp: true,
            projection_depth_fade: true,
            occlusion: None,
        }
    }
}

impl From<GenerateOptionsCreateRequest> for GenerateOptions {
    fn from(request: GenerateOptionsCreateRequest) -> Self {
        GenerateOptions {
            multithreaded: request.multithreaded,
            time_step: request.time_step,
            sampling: request.sampling,
            easing_bake: request.easing_bake,
            offsets: request.offsets,
            loops: request.loops,
            include: request.include,
            exclude: request.exclude,
            easing_intensities: request.easing_intensities,
            backend: request.backend,
            hardware_acceleration: request.hardware_acceleration,
            max_cpu_cores: request.max_cpu_cores,
            cpu_cores: request.cpu_cores,
            max_gpu_vram_mb: request.max_gpu_vram_mb,
            gpu_index: request.gpu_index,
            gpu_adapter: request.gpu_adapter,
            max_gpu_frames: request.max_gpu_frames,
            max_memory_mb: request.max_memory_mb,
            disk_cache: request.disk_cache,
            cache_directories: request.cache_directories,
            adobe_disk_cache: request.adobe_disk_cache,
            adobe_disk_cache_directory: request.adobe_disk_cache_directory,
            adobe_disk_cache_directories: request.adobe_disk_cache_directories,
            sprite_scale: request.sprite_scale,
            animation_scale: request.animation_scale,
            cache: request.cache,
            projection: request.projection,
            projection_warp: request.projection_warp,
            projection_depth_fade: request.projection_depth_fade,
            occlusion: request.occlusion,
        }
    }
}

/// `Generator.createCommandOffset`: build a command time offset.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandOffsetCreateRequest {
    /// The offset in milliseconds.
    pub offset: f64,
    /// The command kinds to shift (default: every command).
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// `Generator.createCommandLoop`: build a command loop.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandLoopCreateRequest {
    /// How many times the loop repeats.
    pub count: i32,
    /// The loop start time in milliseconds (default: the first wrapped command).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start_time: Option<f64>,
    /// The command kinds to wrap (default: every top-level command).
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// `Generator.createGenerateFilter`: build an include or exclude filter.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GenerateFilterCreateRequest {
    /// Sprite or object names.
    #[serde(default)]
    pub names: Vec<String>,
    /// Storyboard layer identifiers.
    #[serde(default)]
    pub layers: Vec<String>,
    /// Sprite texture paths.
    #[serde(default)]
    pub texture_paths: Vec<String>,
    /// Stored object ids.
    #[serde(default)]
    pub ids: Vec<u64>,
    /// Command kinds.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// `Generator.createEasingIntensity`: build an easing intensity.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EasingIntensityCreateRequest {
    /// The easing intensity.
    pub intensity: f64,
    /// The command kinds to re-ease (default: every command).
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}
