//! Linux/BSD native pickers via the desktop's installed modern chooser.
//!
//! Prefers the native desktop tool: `zenity`/`qarma` for GTK desktops and
//! `kdialog` for KDE Plasma, with the other as fallback. Both open the
//! modern GTK/KDE file chooser rather than a legacy dialog.

use std::path::{Path, PathBuf};
use std::process::Command;

use super::{filter_patterns, PickKind, PickerError, PickerOptions, PickerResult};

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
enum Tool {
    Zenity,
    KDialog,
    Yad,
}

fn find_on_path(name: &str) -> Option<PathBuf> {
    let path = std::env::var_os("PATH")?;
    for directory in std::env::split_paths(&path) {
        let candidate = directory.join(name);
        if candidate.is_file() {
            return Some(candidate);
        }
    }
    None
}

fn desktop_prefers_kde() -> bool {
    for variable in [
        "XDG_CURRENT_DESKTOP",
        "DESKTOP_SESSION",
        "XDG_SESSION_DESKTOP",
    ] {
        if let Ok(value) = std::env::var(variable) {
            let value = value.to_ascii_lowercase();
            if value.contains("kde") || value.contains("plasma") {
                return true;
            }
        }
    }
    false
}

fn available_tools() -> Vec<(Tool, PathBuf)> {
    let mut order = if desktop_prefers_kde() {
        vec![
            (Tool::KDialog, "kdialog"),
            (Tool::Zenity, "zenity"),
            (Tool::Yad, "yad"),
        ]
    } else {
        vec![
            (Tool::Zenity, "zenity"),
            (Tool::KDialog, "kdialog"),
            (Tool::Yad, "yad"),
        ]
    };
    let mut tools = Vec::new();
    for (tool, executable) in order.drain(..) {
        if let Some(path) = find_on_path(executable) {
            tools.push((tool, path));
        }
    }
    tools
}

fn run_tool(
    executable: &Path,
    tool: Tool,
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    let mut command = Command::new(executable);
    let suggested_name = options
        .suggested_name
        .as_deref()
        .map(str::trim)
        .filter(|name| !name.is_empty());
    match tool {
        Tool::Zenity | Tool::Yad => {
            command.arg("--file-selection");
            if kind == PickKind::SaveFile {
                command.arg("--save");
                command.arg("--confirm-overwrite");
            }
            if let Some(title) = options.title.as_deref().filter(|title| !title.is_empty()) {
                command.arg(format!("--title={title}"));
            }
            if kind == PickKind::SaveFile {
                let directory = options
                    .initial_directory
                    .as_ref()
                    .filter(|path| path.is_dir())
                    .map(|path| {
                        let mut directory = path.to_string_lossy().into_owned();
                        if !directory.ends_with('/') {
                            directory.push('/');
                        }
                        directory
                    });
                if let Some(mut path) = directory {
                    if let Some(name) = suggested_name {
                        path.push_str(name);
                    }
                    command.arg(format!("--filename={path}"));
                } else if let Some(name) = suggested_name {
                    command.arg(format!("--filename={name}"));
                }
            } else if let Some(directory) = options
                .initial_directory
                .as_ref()
                .filter(|path| path.is_dir())
            {
                let mut directory = directory.to_string_lossy().into_owned();
                if !directory.ends_with('/') {
                    directory.push('/');
                }
                command.arg(format!("--filename={directory}"));
            }
            if kind == PickKind::Folders {
                command.arg("--directory");
            } else {
                for filter in &options.filters {
                    let name = if filter.name.trim().is_empty() {
                        "Files"
                    } else {
                        filter.name.as_str()
                    };
                    command.arg(format!(
                        "--file-filter={name} | {}",
                        filter_patterns(filter).join(" ")
                    ));
                }
            }
            if multiple {
                command.arg("--multiple");
                command.arg(format!("--separator={}", '\n'));
            }
        }
        Tool::KDialog => {
            if let Some(title) = options.title.as_deref().filter(|title| !title.is_empty()) {
                command.arg("--title").arg(title);
            }
            if multiple {
                command.arg("--multiple");
                command.arg("--separate-output");
            }
            let directory = options
                .initial_directory
                .as_ref()
                .filter(|path| path.is_dir())
                .map(|path| path.to_string_lossy().into_owned())
                .unwrap_or_else(|| ".".to_string());
            if kind == PickKind::Folders {
                command.arg("--getexistingdirectory").arg(directory);
            } else if kind == PickKind::SaveFile {
                let target = suggested_name
                    .map(|name| {
                        Path::new(&directory)
                            .join(name)
                            .to_string_lossy()
                            .into_owned()
                    })
                    .unwrap_or(directory);
                command.arg("--getsavefilename").arg(target);
                if !options.filters.is_empty() {
                    let filter = options
                        .filters
                        .iter()
                        .map(|filter| {
                            let name = if filter.name.trim().is_empty() {
                                "Files".to_string()
                            } else {
                                filter.name.clone()
                            };
                            format!("{}|{}", filter_patterns(filter).join(" "), name)
                        })
                        .collect::<Vec<_>>()
                        .join("\n");
                    command.arg(filter);
                }
            } else {
                command.arg("--getopenfilename").arg(directory);
                if !options.filters.is_empty() {
                    let filter = options
                        .filters
                        .iter()
                        .map(|filter| {
                            let name = if filter.name.trim().is_empty() {
                                "Files".to_string()
                            } else {
                                filter.name.clone()
                            };
                            format!("{}|{}", filter_patterns(filter).join(" "), name)
                        })
                        .collect::<Vec<_>>()
                        .join("\n");
                    command.arg(filter);
                }
            }
        }
    }

    let output = command.output().map_err(|error| {
        PickerError::Backend(format!("could not launch the native picker: {error}"))
    })?;
    if !output.status.success() {
        let code = output.status.code();
        let stderr = String::from_utf8_lossy(&output.stderr);
        let message = stderr.trim();
        // Both zenity/qarma/yad and kdialog use exit code 1 for Cancel.
        if code == Some(1) && message.is_empty() {
            return Ok(Vec::new());
        }
        if message.contains("cancel") || message.contains("Cancel") {
            return Ok(Vec::new());
        }
        return Err(PickerError::Backend(if message.is_empty() {
            format!("picker exited with {}", output.status)
        } else {
            message.to_string()
        }));
    }

    let stdout = String::from_utf8_lossy(&output.stdout);
    let paths = stdout
        .split('\n')
        .map(str::trim)
        .filter(|line| !line.is_empty())
        .map(|line| {
            let line = if line.len() > 1 {
                line.trim_end_matches('/')
            } else {
                line
            };
            PathBuf::from(line)
        })
        .collect();
    Ok(paths)
}

pub(super) fn run(
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    let tools = available_tools();
    if tools.is_empty() {
        return Err(PickerError::Unsupported);
    }
    let mut last_error = None;
    for (tool, executable) in tools {
        match run_tool(&executable, tool, kind, multiple, options) {
            Ok(paths) => return Ok(paths),
            Err(error) => last_error = Some(error),
        }
    }
    Err(last_error.unwrap_or(PickerError::Unsupported))
}
