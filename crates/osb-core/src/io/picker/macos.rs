//! macOS native picker through the Standard Additions open panel (Cocoa's
//! modern `NSOpenPanel`; not the legacy file dialog).

use std::path::PathBuf;
use std::process::Command;

use super::{PickKind, PickerError, PickerOptions, PickerResult};

fn run_osascript(
    script: &str,
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    let mut command = Command::new("osascript");
    command.arg("-e").arg(script);
    command.env(
        "OSBTK_PICKER_MODE",
        match kind {
            PickKind::Folders => "folders",
            PickKind::SaveFile => "save",
            PickKind::Files => "files",
        },
    );
    command.env("OSBTK_PICKER_MULTIPLE", if multiple { "1" } else { "0" });
    command.env("OSBTK_PICKER_TITLE", options.title.as_deref().unwrap_or(""));
    command.env(
        "OSBTK_PICKER_SUGGESTED",
        options.suggested_name.as_deref().unwrap_or(""),
    );
    command.env(
        "OSBTK_PICKER_DIR",
        options
            .initial_directory
            .as_ref()
            .filter(|path| path.is_dir())
            .map(|path| path.to_string_lossy().into_owned())
            .unwrap_or_default(),
    );

    let output = command.output().map_err(|error| {
        PickerError::Backend(format!(
            "could not launch osascript for the macOS picker: {error}"
        ))
    })?;
    if !output.status.success() {
        let stderr = String::from_utf8_lossy(&output.stderr);
        let message = stderr.trim();
        if message.contains("User canceled") || message.contains("(-128)") {
            return Ok(Vec::new());
        }
        return Err(PickerError::Backend(if message.is_empty() {
            format!("macOS picker exited with {}", output.status)
        } else {
            message.to_string()
        }));
    }
    let stdout = String::from_utf8_lossy(&output.stdout);
    Ok(stdout
        .lines()
        .map(str::trim)
        .filter(|line| !line.is_empty())
        .map(|line| {
            let trimmed = if line.len() > 1 {
                line.trim_end_matches('/')
            } else {
                line
            };
            PathBuf::from(trimmed)
        })
        .collect())
}

const SCRIPT: &str = r#"
set modeValue to system attribute "OSBTK_PICKER_MODE"
set multipleValue to (system attribute "OSBTK_PICKER_MULTIPLE") is "1"
set titleValue to system attribute "OSBTK_PICKER_TITLE"
set dirValue to system attribute "OSBTK_PICKER_DIR"
set suggestedValue to system attribute "OSBTK_PICKER_SUGGESTED"

if titleValue is "" then
    set promptText to "Choose"
else
    set promptText to titleValue
end if

if dirValue is "" then
    set startLocation to (path to home folder)
else
    set startLocation to (POSIX file dirValue)
end if

if modeValue is "save" then
    if suggestedValue is "" then
        return POSIX path of (choose file name with prompt promptText default location startLocation)
    else
        return POSIX path of (choose file name with prompt promptText default name suggestedValue default location startLocation)
    end if
else if modeValue is "folders" then
    if multipleValue then
        set picks to choose folder with prompt promptText default location startLocation with multiple selections allowed
        set outputText to ""
        repeat with picked in picks
            set outputText to outputText & (POSIX path of picked) & linefeed
        end repeat
        return outputText
    else
        return POSIX path of (choose folder with prompt promptText default location startLocation)
    end if
else
    if multipleValue then
        set picks to choose file with prompt promptText default location startLocation with multiple selections allowed
        set outputText to ""
        repeat with picked in picks
            set outputText to outputText & (POSIX path of picked) & linefeed
        end repeat
        return outputText
    else
        return POSIX path of (choose file with prompt promptText default location startLocation)
    end if
end if
"#;

pub(super) fn run(
    kind: PickKind,
    multiple: bool,
    options: &PickerOptions,
) -> PickerResult<Vec<PathBuf>> {
    run_osascript(SCRIPT, kind, multiple, options)
}
