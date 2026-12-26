//! The WAV copies After Effects imports in place of audio it cannot open.
//!
//! After Effects reads WAV, AIFF and MP3, but not the Ogg, FLAC, Opus, AAC and
//! other files osu! mapsets also use. Imports decode those into WAV under
//! `.aetoosb/ae-audio/`, keeping the mapset-relative path and the original
//! file name: `sfx/hit.ogg` becomes `.aetoosb/ae-audio/sfx/hit.ogg.wav`. That
//! name is how an export finds the original file again, so storyboards keep
//! referencing `sfx/hit.ogg` and never the WAV copy.

/// The folder, under the project (or mapset) root, that holds the WAV copies.
pub const AE_AUDIO_CACHE_DIR: &str = ".aetoosb/ae-audio";

/// Whether After Effects imports an audio file with this extension as is.
pub fn ae_imports_audio_extension(extension: &str) -> bool {
    matches!(
        extension.to_ascii_lowercase().as_str(),
        "wav" | "wave" | "aif" | "aiff" | "aifc" | "mp3"
    )
}

/// The cache-relative path (with `/` separators) of the WAV copy for the
/// mapset-relative `original` audio path.
pub fn ae_audio_cache_relative(original: &str) -> String {
    let parts: Vec<&str> = original
        .split(['/', '\\'])
        .filter(|part| !part.is_empty() && *part != "." && *part != "..")
        .collect();
    if parts.is_empty() {
        return "audio.wav".to_string();
    }
    format!("{}.wav", parts.join("/"))
}

/// The mapset-relative path (with `/` separators) of the original audio file
/// behind a WAV copy in the After Effects audio cache, or `None` when `path`
/// is not such a copy.
pub fn ae_audio_source_path(path: &str) -> Option<String> {
    let normalized = path.replace('\\', "/");
    let lower = normalized.to_ascii_lowercase();
    let marker = format!("{AE_AUDIO_CACHE_DIR}/");
    let start = lower.rfind(&marker)? + marker.len();
    let relative = &normalized[start..];
    let original = relative
        .strip_suffix(".wav")
        .or_else(|| relative.strip_suffix(".WAV"))?;
    let name = original.rsplit('/').next().unwrap_or(original);
    // `hit.ogg.wav` names `hit.ogg`; a bare `hit.wav` has no original extension.
    name.rsplit_once('.')
        .filter(|(stem, extension)| !stem.is_empty() && !extension.is_empty())
        .map(|_| original.to_string())
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn round_trips_the_original_path_through_the_cache_name() {
        assert_eq!(ae_audio_cache_relative("sfx\\hit.ogg"), "sfx/hit.ogg.wav");
        assert_eq!(
            ae_audio_source_path(r"D:\maps\proj\.aetoosb\ae-audio\sfx\hit.ogg.wav").as_deref(),
            Some("sfx/hit.ogg")
        );
        assert_eq!(
            ae_audio_source_path(".aetoosb/ae-audio/song.flac.wav").as_deref(),
            Some("song.flac")
        );
        assert_eq!(ae_audio_source_path("sfx/hit.wav"), None);
        assert_eq!(ae_audio_source_path(".aetoosb/ae-audio/hit.wav"), None);
        assert!(ae_imports_audio_extension("MP3"));
        assert!(!ae_imports_audio_extension("ogg"));
    }
}
