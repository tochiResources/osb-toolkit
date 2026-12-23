//! Internal media types shared with the browser/Node video hosts.

use osb_runtime::mapset::Beatmap;
use serde::{Deserialize, Serialize};

/// The beatmap metadata embedded into an exported video.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct VideoMetadata {
    #[serde(skip_serializing_if = "String::is_empty")]
    pub title: String,
    #[serde(skip_serializing_if = "String::is_empty")]
    pub title_unicode: String,
    #[serde(skip_serializing_if = "String::is_empty")]
    pub artist: String,
    #[serde(skip_serializing_if = "String::is_empty")]
    pub artist_unicode: String,
    #[serde(skip_serializing_if = "String::is_empty")]
    pub creator: String,
    #[serde(skip_serializing_if = "String::is_empty")]
    pub version: String,
    #[serde(skip_serializing_if = "String::is_empty")]
    pub source: String,
    #[serde(skip_serializing_if = "String::is_empty")]
    pub tags: String,
    #[serde(skip_serializing_if = "is_zero_i64")]
    pub beatmap_id: i64,
    #[serde(skip_serializing_if = "is_zero_i64")]
    pub beatmap_set_id: i64,
}

fn is_zero_i64(value: &i64) -> bool {
    *value == 0
}

fn one() -> f64 {
    1.0
}

impl VideoMetadata {
    pub fn from_beatmap(beatmap: &Beatmap) -> Self {
        VideoMetadata {
            title: beatmap.title.clone(),
            title_unicode: beatmap.title_unicode.clone(),
            artist: beatmap.artist.clone(),
            artist_unicode: beatmap.artist_unicode.clone(),
            creator: beatmap.creator.clone(),
            version: beatmap.version.clone(),
            source: beatmap.source.clone(),
            tags: beatmap.tags.clone(),
            beatmap_id: beatmap.id,
            beatmap_set_id: beatmap.beatmap_set_id,
        }
    }

    /// The `ffmpeg -metadata key=value` pairs.
    pub fn ffmpeg_tags(&self) -> Vec<(String, String)> {
        let mut tags = Vec::new();
        let title = if self.title.is_empty() {
            &self.title_unicode
        } else {
            &self.title
        };
        let artist = if self.artist.is_empty() {
            &self.artist_unicode
        } else {
            &self.artist
        };
        let mut push = |key: &str, value: &str| {
            if !value.is_empty() {
                tags.push((key.to_string(), value.to_string()));
            }
        };
        push("title", title);
        push("artist", artist);
        push("album_artist", artist);
        push("composer", &self.creator);
        if !self.version.is_empty() {
            let comment = if self.creator.is_empty() {
                self.version.clone()
            } else {
                format!("{} ({})", self.creator, self.version)
            };
            push("comment", &comment);
        }
        push("description", &self.source);
        push("title_unicode", &self.title_unicode);
        push("artist_unicode", &self.artist_unicode);
        push("creator", &self.creator);
        push("version", &self.version);
        push("source", &self.source);
        push("tags", &self.tags);
        if self.beatmap_id != 0 {
            push("beatmap_id", &self.beatmap_id.to_string());
        }
        if self.beatmap_set_id != 0 {
            push("beatmap_set_id", &self.beatmap_set_id.to_string());
        }
        tags
    }
}

/// A video export's settings, resolved for a WebCodecs (Mediabunny) encoder.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct WebVideoSettings {
    pub output: String,
    /// `mp4`, `mov`, `webm` or `mkv`.
    pub container: String,
    /// `avc`, `hevc`, `vp8`, `vp9`, `av1` or `prores`.
    pub video_codec: String,
    /// `aac`, `opus`, `mp3`, `flac` or `pcm-s16`.
    pub audio_codec: String,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub video_bitrate: Option<u32>,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_bitrate: Option<u32>,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub quantizer: Option<u32>,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_path: Option<String>,
    /// Seconds into the shifted timeline the video starts at.
    pub start: f64,
    /// Audio-file time in seconds that maps to video time zero. Negative values
    /// delay the audio (for storyboard/lead-in pre-roll).
    #[serde(default)]
    pub audio_start: f64,
    /// Playback speed applied to the soundtrack by rate mods (DT/HT/NC/DC).
    #[serde(default = "one")]
    pub audio_rate: f64,
    /// Whether the speed change also shifts pitch (Nightcore/Daycore).
    #[serde(default)]
    pub audio_pitch_shift: bool,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub metadata: Option<VideoMetadata>,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub thumbnail_path: Option<String>,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub thumbnail_mime_type: Option<String>,
    /// A temporary WAV of the beatmap hitsounds already aligned to the video.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub hitsound_path: Option<String>,
    /// WebCodecs `hardwareAcceleration` hint (`prefer-hardware` or `prefer-software`).
    pub hardware_acceleration: String,
}
