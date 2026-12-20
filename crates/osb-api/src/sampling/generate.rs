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
