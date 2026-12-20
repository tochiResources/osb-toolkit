//! The media library wire types, re-exported from `osb-media` (the source of
//! truth) so the contract, the paths and the generated SDK models keep one
//! definition.

pub use osb_media::{
    EncodeVideoRequest, ExtractAudioRequest, ExtractFramesRequest, FrameResult, MediaInfo,
    MediaInfoRequest, MediaTools, ResolvedMediaTools, StoryboardVideoRequest,
};

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later
/// media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MediaSetToolsRequest {
    /// The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg: Option<String>,
    /// The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe: Option<String>,
}
