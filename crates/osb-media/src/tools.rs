//! Finding the `ffmpeg` and `ffprobe` executables.
//!
//! Every media operation resolves its tool the same way, first match wins:
//! 1. the path on the request (`ffmpegPath` / `ffprobePath`);
//! 2. the path set for the whole process with [`set_tools`] (`Media.setTools`);
//! 3. `ffprobe` next to a configured `ffmpeg` (they ship together);
//! 4. the executable on `PATH`.
//!
//! When none is found the error says where to get FFmpeg and how to point the
//! toolkit at it.

use std::path::{Path, PathBuf};
use std::sync::Mutex;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// Where FFmpeg can be downloaded.
pub const FFMPEG_DOWNLOAD: &str = "https://ffmpeg.org/download.html";

/// The `ffmpeg`/`ffprobe` executables media operations use.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MediaTools {
    /// The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg: Option<String>,
    /// The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe: Option<String>,
}

/// The executables media operations would run now, as found.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ResolvedMediaTools {
    /// The `ffmpeg` executable found; unset when there is none.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg: Option<String>,
    /// The `ffprobe` executable found; unset when there is none.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe: Option<String>,
}

static TOOLS: Mutex<MediaTools> = Mutex::new(MediaTools {
    ffmpeg: None,
    ffprobe: None,
});

fn configured() -> MediaTools {
    TOOLS.lock().map(|tools| tools.clone()).unwrap_or_default()
}

/// The executables set for the whole process (unset fields search `PATH`).
pub fn tools() -> MediaTools {
    configured()
}

/// Sets the executables every later media operation uses; a request's own
/// path still wins. An unset field goes back to searching `PATH`.
pub fn set_tools(tools: MediaTools) -> Result<MediaTools, String> {
    let tools = MediaTools {
        ffmpeg: non_blank(tools.ffmpeg),
        ffprobe: non_blank(tools.ffprobe),
    };
    for (name, path) in [("ffmpeg", &tools.ffmpeg), ("ffprobe", &tools.ffprobe)] {
        if let Some(path) = path {
            // WASM cannot see the disk: the Node host checks the path when it
            // runs the tool.
            if !cfg!(target_arch = "wasm32") && !Path::new(path).is_file() {
                return Err(format!("the {name} executable does not exist: {path}"));
            }
        }
    }
    if let Ok(mut current) = TOOLS.lock() {
        *current = tools.clone();
    }
    Ok(tools)
}

/// Clears [`set_tools`]: both tools are searched on `PATH` again.
pub fn reset_tools() {
    if let Ok(mut current) = TOOLS.lock() {
        *current = MediaTools::default();
    }
}

/// The executables media operations would run now (no request overrides).
pub fn resolved() -> ResolvedMediaTools {
    ResolvedMediaTools {
        ffmpeg: ffmpeg(None).ok().map(display),
        ffprobe: ffprobe(None).ok().map(display),
    }
}

/// The `ffmpeg` to run, with the request's own path (if any) first.
pub fn ffmpeg(request: Option<&str>) -> Result<PathBuf, String> {
    let configured = configured();
    resolve("ffmpeg", request, configured.ffmpeg.as_deref(), None)
}

/// The `ffprobe` to run, with the request's own path (if any) first.
pub fn ffprobe(request: Option<&str>) -> Result<PathBuf, String> {
    let configured = configured();
    let sibling = configured
        .ffmpeg
        .as_deref()
        .and_then(|ffmpeg| Path::new(ffmpeg).parent())
        .map(|dir| dir.join(executable("ffprobe")))
        .filter(|path| path.is_file());
    resolve("ffprobe", request, configured.ffprobe.as_deref(), sibling)
}

fn resolve(
    name: &str,
    request: Option<&str>,
    configured: Option<&str>,
    sibling: Option<PathBuf>,
) -> Result<PathBuf, String> {
    crate::require_processes()?;
    let option = if name == "ffmpeg" {
        "ffmpegPath"
    } else {
        "ffprobePath"
    };
    for (path, source) in [
        (request, format!("`{option}`")),
        (configured, "`Media.setTools`".to_string()),
    ] {
        if let Some(path) = path.map(str::trim).filter(|path| !path.is_empty()) {
            return if Path::new(path).is_file() {
                Ok(PathBuf::from(path))
            } else {
                Err(format!(
                    "the {name} executable set with {source} does not exist: {path}"
                ))
            };
        }
    }
    if let Some(sibling) = sibling {
        return Ok(sibling);
    }
    find_on_path(name).ok_or_else(|| {
        format!(
            "{name} was not found on PATH. Install FFmpeg ({FFMPEG_DOWNLOAD}) and add its bin \
             folder to PATH, or point osbTK at the executable: `{option}` on the request, or \
             `Media.setTools` for every media operation."
        )
    })
}

/// Searches `PATH` for an executable (with `PATHEXT` extensions on Windows).
fn find_on_path(name: &str) -> Option<PathBuf> {
    let paths = std::env::var_os("PATH")?;
    let extensions: Vec<String> = if cfg!(windows) {
        std::env::var("PATHEXT")
            .unwrap_or_else(|_| ".EXE;.CMD;.BAT;.COM".to_string())
            .split(';')
            .filter(|extension| !extension.is_empty())
            .map(str::to_string)
            .collect()
    } else {
        Vec::new()
    };
    for dir in std::env::split_paths(&paths) {
        let candidate = dir.join(name);
        if !cfg!(windows) && candidate.is_file() {
            return Some(candidate);
        }
        for extension in &extensions {
            let candidate = dir.join(format!("{name}{extension}"));
            if candidate.is_file() {
                return Some(candidate);
            }
        }
    }
    None
}

fn executable(name: &str) -> String {
    if cfg!(windows) {
        format!("{name}.exe")
    } else {
        name.to_string()
    }
}

fn non_blank(value: Option<String>) -> Option<String> {
    value
        .map(|value| value.trim().to_string())
        .filter(|value| !value.is_empty())
}

fn display(path: PathBuf) -> String {
    path.to_string_lossy().into_owned()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn explains_a_missing_tool() {
        let error = resolve("osbtk-no-such-tool", None, None, None).unwrap_err();
        assert!(error.contains("was not found on PATH"), "{error}");
        assert!(error.contains(FFMPEG_DOWNLOAD), "{error}");
        assert!(error.contains("`Media.setTools`"), "{error}");
    }

    #[test]
    fn prefers_the_request_then_the_process_setting() {
        let error = resolve("ffmpeg", Some("Z:/a/ffmpeg"), Some("Z:/b/ffmpeg"), None).unwrap_err();
        assert!(
            error.contains("`ffmpegPath`") && error.contains("Z:/a"),
            "{error}"
        );
        let error = resolve("ffmpeg", None, Some("Z:/b/ffmpeg"), None).unwrap_err();
        assert!(
            error.contains("`Media.setTools`") && error.contains("Z:/b"),
            "{error}"
        );
        assert!(set_tools(MediaTools {
            ffmpeg: Some("Z:/b/ffmpeg".to_string()),
            ffprobe: None,
        })
        .is_err());
        assert_eq!(tools(), MediaTools::default());
    }

    #[test]
    fn finds_ffprobe_next_to_ffmpeg() {
        let Some(ffmpeg) = find_on_path("ffmpeg") else {
            return;
        };
        let sibling = ffmpeg.parent().unwrap().join(executable("ffprobe"));
        if !sibling.is_file() {
            return;
        }
        let found = resolve("ffprobe", None, None, Some(sibling.clone())).unwrap();
        assert_eq!(found, sibling);
    }
}
