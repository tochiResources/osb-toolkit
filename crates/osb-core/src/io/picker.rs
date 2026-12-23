//! Native file, folder and save pickers.
//!
//! These functions open the host's own picker: the modern Windows Explorer
//! common-item dialogs (`IFileOpenDialog` / `IFileSaveDialog`), the standard
//! macOS panels (`NSOpenPanel` and the save-name panel through Standard
//! Additions) or the desktop's native GTK/KDE chooser on Linux and other Unix
//! systems. They never use the legacy Windows tree-view dialog.
//!
//! Pickers are modal and blocking, so call them from the thread that owns the
//! application's UI loop when possible. Cancelling returns `Ok(None)` /
//! `Ok(Vec::new())`; an unavailable or failed backend returns an error.

use std::path::PathBuf;

use thiserror::Error;

/// A file-type filter offered by a file picker.
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct FileFilter {
    /// Label shown in the picker's type menu.
    pub name: String,
    /// Extensions such as `png`, `.jpg` or `*`. Empty extensions match all files.
    pub extensions: Vec<String>,
}

impl FileFilter {
    /// Creates a filter from a display name and file extensions.
    pub fn new<I, S>(name: impl Into<String>, extensions: I) -> Self
    where
        I: IntoIterator<Item = S>,
        S: Into<String>,
    {
        Self {
            name: name.into(),
            extensions: extensions.into_iter().map(Into::into).collect(),
        }
    }
}

/// Options shared by the file, folder and save pickers.
#[derive(Debug, Clone, Default, PartialEq, Eq)]
pub struct PickerOptions {
    /// Dialog title. The OS default is used when absent.
    pub title: Option<String>,
    /// Initial directory shown by the picker when it exists.
    pub initial_directory: Option<PathBuf>,
    /// File-type filters (ignored by folder pickers). macOS uses the native
    /// panel default and does not apply extension filters.
    pub filters: Vec<FileFilter>,
    /// Suggested file name shown by save pickers (ignored by open pickers).
    pub suggested_name: Option<String>,
}

impl PickerOptions {
    /// Creates empty picker options.
    pub fn new() -> Self {
        Self::default()
    }

    /// Sets the dialog title.
    pub fn title(mut self, title: impl Into<String>) -> Self {
        self.title = Some(title.into());
        self
    }

    /// Sets the initial directory.
    pub fn initial_directory(mut self, path: impl Into<PathBuf>) -> Self {
        self.initial_directory = Some(path.into());
        self
    }

    /// Adds a file-type filter.
    pub fn filter<I, S>(mut self, name: impl Into<String>, extensions: I) -> Self
    where
        I: IntoIterator<Item = S>,
        S: Into<String>,
    {
        self.filters.push(FileFilter::new(name, extensions));
        self
    }

    /// Sets the suggested file name for save pickers.
    pub fn suggested_name(mut self, name: impl Into<String>) -> Self {
        self.suggested_name = Some(name.into());
        self
    }
}

/// A native picker failure.
#[derive(Debug, Error)]
pub enum PickerError {
    /// No native picker is available in this environment (WASM, memory
    /// filesystem, or an unknown desktop without a supported chooser).
    #[error("native file picker is not available in this environment")]
    Unsupported,
    /// The host picker failed to launch or returned an error.
    #[error("native file picker failed: {0}")]
    Backend(String),
}

/// Result type for native picker operations.
pub type PickerResult<T> = std::result::Result<T, PickerError>;

impl From<PickerError> for std::io::Error {
    fn from(error: PickerError) -> Self {
        match error {
            PickerError::Unsupported => {
                Self::new(std::io::ErrorKind::Unsupported, error.to_string())
            }
            PickerError::Backend(_) => Self::other(error.to_string()),
        }
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) enum PickKind {
    Files,
    Folders,
    SaveFile,
}

#[cfg(windows)]
mod windows;

#[cfg(target_os = "macos")]
mod macos;

#[cfg(all(unix, not(target_os = "macos")))]
mod unix;

/// Opens the host's modern picker for one file.
pub fn pick_file(options: &PickerOptions) -> PickerResult<Option<PathBuf>> {
    Ok(pick(PickKind::Files, false, options)?.into_iter().next())
}

/// Opens the host's modern picker for one or more files.
pub fn pick_files(options: &PickerOptions) -> PickerResult<Vec<PathBuf>> {
    pick(PickKind::Files, true, options)
}

/// Opens the host's modern picker for one folder.
pub fn pick_folder(options: &PickerOptions) -> PickerResult<Option<PathBuf>> {
    Ok(pick(PickKind::Folders, false, options)?.into_iter().next())
}

/// Opens the host's modern picker for one or more folders.
pub fn pick_folders(options: &PickerOptions) -> PickerResult<Vec<PathBuf>> {
    pick(PickKind::Folders, true, options)
}

/// Opens the host's modern save picker for one file.
pub fn save_file(options: &PickerOptions) -> PickerResult<Option<PathBuf>> {
    Ok(pick(PickKind::SaveFile, false, options)?.into_iter().next())
}

fn pick(kind: PickKind, multiple: bool, options: &PickerOptions) -> PickerResult<Vec<PathBuf>> {
    if !crate::io::uses_native_filesystem() {
        return Err(PickerError::Unsupported);
    }
    pick_native(kind, multiple, options)
}

#[cfg(windows)]
fn pick_native(
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    windows::run(kind, multiple, options)
}

#[cfg(target_os = "macos")]
fn pick_native(
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    macos::run(kind, multiple, options)
}

#[cfg(all(unix, not(target_os = "macos")))]
fn pick_native(
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    unix::run(kind, multiple, options)
}

#[cfg(not(any(windows, unix)))]
fn pick_native(
    _kind: PickKind,
    _multiple: bool,
    _options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    Err(PickerError::Unsupported)
}

/// The first concrete extension from a filter list (`png` for `*.png`).
#[allow(dead_code)]
pub(super) fn default_extension(filters: &[FileFilter]) -> Option<String> {
    for filter in filters {
        for extension in &filter.extensions {
            let extension = extension.trim().trim_start_matches('.');
            if !extension.is_empty() && extension != "*" && !extension.contains('*') {
                return Some(extension.to_string());
            }
        }
    }
    None
}

/// The extension patterns for one filter (`*.png`, `*.jpg` ...).
#[allow(dead_code)]
pub(super) fn filter_patterns(filter: &FileFilter) -> Vec<String> {
    if filter.extensions.is_empty() {
        return vec!["*".to_string()];
    }
    filter
        .extensions
        .iter()
        .map(|extension| {
            let extension = extension.trim();
            if extension.is_empty() {
                "*".to_string()
            } else if extension == "*" || extension.contains('*') {
                extension.to_string()
            } else {
                format!("*.{}", extension.trim_start_matches('.'))
            }
        })
        .collect()
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn options_are_builder_style() {
        let options = PickerOptions::new()
            .title("Import")
            .initial_directory("/tmp")
            .filter("Images", ["png", ".jpg", "*"])
            .suggested_name("output.png");
        assert_eq!(options.title.as_deref(), Some("Import"));
        assert_eq!(options.initial_directory, Some(PathBuf::from("/tmp")));
        assert_eq!(options.suggested_name.as_deref(), Some("output.png"));
        assert_eq!(
            filter_patterns(&options.filters[0]),
            vec!["*.png", "*.jpg", "*"]
        );
    }

    #[test]
    fn non_native_context_returns_unsupported() {
        let _guard = crate::io::with_filesystem(crate::io::FilesystemContext::Memory);
        let error = pick_file(&PickerOptions::default()).unwrap_err();
        assert!(matches!(error, PickerError::Unsupported));
        let error = pick_folders(&PickerOptions::default()).unwrap_err();
        assert!(matches!(error, PickerError::Unsupported));
        let error = save_file(&PickerOptions::default()).unwrap_err();
        assert!(matches!(error, PickerError::Unsupported));
    }
}
