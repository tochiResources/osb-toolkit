//! Wire responses for the operations that do not return a richer model.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::math::Vector2;

/// The native runtime version.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct VersionResult {
    /// The runtime version string.
    pub version: String,
}

/// The result of importing a `.osb` storyboard.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportOsbResult {
    /// The sprite count after import.
    pub sprite_count: usize,
}

/// A summary of a parsed `.osb` storyboard.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ParseOsbResult {
    /// The number of layers.
    pub layer_count: usize,
    /// The number of sprites.
    pub sprite_count: usize,
}

/// A summary of a loaded beatmap.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LoadBeatmapResult {
    /// The number of hit objects.
    pub hit_objects: usize,
    /// The number of control points.
    pub timing_points: usize,
}

/// The storyboard sprite count.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteCountResult {
    /// The number of sprites.
    pub sprite_count: usize,
}

/// The loaded audio duration.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AudioDurationResult {
    /// The audio duration in milliseconds (`0` when no audio is loaded).
    pub audio_duration: f64,
}

/// A deterministic random value.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct RandomResult {
    /// The sampled value in `[min, max)`.
    pub value: f64,
}

/// An easing function applied to a normalized time.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct EasingResult {
    /// The eased progress at the requested time.
    pub value: f64,
}

/// A generic acknowledgement.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct OkResult {
    /// Always `true` on success.
    pub ok: bool,
}

/// FFT magnitudes.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct FftResult {
    /// The magnitude of each frequency bin.
    pub magnitudes: Vec<f64>,
}

/// A single string value.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct StringResult {
    /// The resulting string.
    pub value: String,
}

/// A single scalar value.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct ScalarResult {
    /// The resulting scalar.
    pub value: f64,
}

/// A single 64-bit integer value.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct IntResult {
    /// The resulting integer.
    pub value: i64,
}

/// A deterministic RNG seed value.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct SeedResult {
    /// The RNG seed.
    pub seed: i64,
}

/// Image dimensions looked up from disk.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BitmapInfo {
    /// The image width in pixels (`0` when not found).
    pub width: f64,
    /// The image height in pixels (`0` when not found).
    pub height: f64,
    /// Whether the image file was found and decoded.
    pub found: bool,
}

/// A single boolean value.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct BoolResult {
    /// The resulting boolean.
    pub value: bool,
}

/// A group's depth indexes and bounds.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupIndexesResult {
    /// The recorded indexes, in insertion order.
    pub indexes: Vec<f64>,
    /// The lowest recorded index.
    pub lowest: f64,
    /// The highest recorded index.
    pub highest: f64,
}

/// The result of flushing a group.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupFlushResult {
    /// The number of zero-duration sprites removed.
    pub removed: usize,
}

/// The result of discarding a group.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupDiscardResult {
    /// The number of remaining top-level layers.
    pub layer_count: usize,
}

/// A list of points.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct PointListResult {
    /// The points.
    pub points: Vec<Vector2>,
}

/// The error envelope returned when an operation fails.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct ErrorResult {
    /// A human-readable error message.
    pub error: String,
}

/// The toolkit's memory limits (`Engine.configureMemory`, `Engine.memoryUsage`).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MemoryLimits {
    /// The most bytes the in-memory caches keep (default 256 MiB; `0`
    /// disables them).
    pub cache_bytes: u64,
    /// Release memory once an idle runtime retains at least this many bytes
    /// (default 1 GiB; `0` = never). Native SDKs compare it with the cached
    /// bytes and drop the caches; the WASM SDK compares it with the reserved
    /// linear memory and starts a fresh instance.
    pub recycle_bytes: u64,
    /// How long the runtime must be idle before that release, in milliseconds
    /// (default 60000; `0` = never).
    pub recycle_idle_ms: u64,
}

/// `Engine.configureMemory`: the limits to change; absent fields keep their value.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EngineConfigureMemoryRequest {
    /// The most bytes the in-memory caches keep (`0` disables them).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub cache_bytes: Option<u64>,
    /// Release memory once an idle runtime retains at least this many bytes
    /// (`0` = never).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub recycle_bytes: Option<u64>,
    /// How long the runtime must be idle before that release, in milliseconds
    /// (`0` = never).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub recycle_idle_ms: Option<u64>,
}

/// `Engine.memoryUsage`: what the toolkit holds.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MemoryUsage {
    /// Bytes held by the in-memory caches.
    pub cache_bytes: u64,
    /// Entries in the in-memory caches.
    pub cache_entries: u64,
    /// The reserved memory where the platform reports it (the WASM linear
    /// memory size); absent on native targets.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub reserved_bytes: Option<u64>,
    /// Open stateful handles (SQLite databases, streams, call sessions) that a
    /// runtime restart would lose.
    pub open_handles: u64,
    /// The current limits.
    pub limits: MemoryLimits,
}

/// `Engine.releaseMemory`: what was released.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MemoryRelease {
    /// Bytes dropped from the in-memory caches.
    pub released_bytes: u64,
}
