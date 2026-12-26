//! Multi-segment storyboard exports: one video/GIF file or frame directory per
//! `{ start, end }` range of `StoryboardVideoRequest::segments`.

use std::collections::HashSet;

use osb_api::media::{ExportedSegment, FrameResult, MediaInfo, StoryboardVideoRequest};

/// One export of a single window, reported with the window it covered.
pub(crate) type SegmentExport<T> = Result<(T, ExportedSegment), String>;

/// Runs `export` once for a single-window request, or once per segment, for
/// the operations that write one file per window (video, GIF).
pub(crate) fn export_files(
    request: &StoryboardVideoRequest,
    export: impl Fn(&StoryboardVideoRequest) -> SegmentExport<MediaInfo>,
) -> Result<MediaInfo, String> {
    if request.time.is_some() || request.times.is_some() {
        return Err(
            "`time`/`times` only apply to `Media.exportStoryboardFrames`; use `start`/`end` or `segments`"
                .to_string(),
        );
    }
    let Some(requests) = segment_requests(request, false)? else {
        return export(request).map(|(info, _)| info);
    };
    let mut total: Option<MediaInfo> = None;
    let mut segments = Vec::with_capacity(requests.len());
    for (index, one) in requests.iter().enumerate() {
        let (info, segment) =
            export(one).map_err(|error| format!("segment {}: {error}", index + 1))?;
        let total = total.get_or_insert_with(|| MediaInfo {
            duration: 0.0,
            ..info.clone()
        });
        total.duration += info.duration;
        segments.push(segment);
    }
    let mut total = total.unwrap_or_default();
    total.segments = segments;
    Ok(total)
}

/// Runs `export` once for a single-window request, or once per segment into
/// its own directory, for `Media.exportStoryboardFrames`.
pub(crate) fn export_directories(
    request: &StoryboardVideoRequest,
    export: impl Fn(&StoryboardVideoRequest) -> SegmentExport<FrameResult>,
) -> Result<FrameResult, String> {
    let Some(requests) = segment_requests(request, true)? else {
        return export(request).map(|(result, _)| result);
    };
    let mut total: Option<FrameResult> = None;
    let mut segments = Vec::with_capacity(requests.len());
    for (index, one) in requests.iter().enumerate() {
        let (result, segment) =
            export(one).map_err(|error| format!("segment {}: {error}", index + 1))?;
        let total = total.get_or_insert_with(|| FrameResult {
            count: 0,
            output_dir: frames_directory(request),
            pattern: result.pattern.clone(),
            ..FrameResult::default()
        });
        total.count = total.count.saturating_add(result.count);
        segments.push(segment);
    }
    let mut total = total.unwrap_or_default();
    total.segments = segments;
    Ok(total)
}

/// The directory `Media.exportStoryboardFrames` writes into: `outputDir`, else
/// `output`, else the current directory.
pub(crate) fn frames_directory(request: &StoryboardVideoRequest) -> String {
    let directory = request
        .output_dir
        .as_deref()
        .map(str::trim)
        .filter(|directory| !directory.is_empty())
        .unwrap_or(&request.output)
        .trim();
    if directory.is_empty() {
        ".".to_string()
    } else {
        directory.to_string()
    }
}

/// The single-window request for each segment, or `None` without `segments`.
/// `directories` names default outputs as frame subdirectories instead of
/// numbered files.
pub(crate) fn segment_requests(
    request: &StoryboardVideoRequest,
    directories: bool,
) -> Result<Option<Vec<StoryboardVideoRequest>>, String> {
    let Some(segments) = request.segments.as_ref() else {
        return Ok(None);
    };
    if segments.is_empty() {
        return Err("`segments` is empty: pass at least one `{ start, end }`".to_string());
    }
    let digits = segments.len().to_string().len().max(2);
    let mut seen = HashSet::new();
    let mut requests = Vec::with_capacity(segments.len());
    for (index, segment) in segments.iter().enumerate() {
        let number = index + 1;
        let mut one = request.clone();
        one.segments = None;
        one.time = None;
        one.times = None;
        one.start = segment.start.or(request.start);
        one.end = segment.end.or(request.end);
        for value in [one.start, one.end].into_iter().flatten() {
            if !value.is_finite() {
                return Err(format!(
                    "segment {number}: times must be finite, got {value}"
                ));
            }
        }
        if let (Some(start), Some(end)) = (one.start, one.end) {
            if end <= start {
                return Err(format!(
                    "segment {number}: `end` ({end}) must be after `start` ({start})"
                ));
            }
        }
        let output = match segment
            .output
            .as_deref()
            .map(str::trim)
            .filter(|output| !output.is_empty())
        {
            Some(output) => output.to_string(),
            None if directories => join(
                &frames_directory(request),
                &format!("segment_{number:0digits$}"),
            ),
            None => numbered_file(&request.output, number, digits),
        };
        if !seen.insert(output.clone()) {
            return Err(format!(
                "segment {number}: another segment already writes `{output}`"
            ));
        }
        if directories {
            one.output_dir = Some(output.clone());
        }
        one.output = output;
        requests.push(one);
    }
    Ok(Some(requests))
}

/// `out/preview.mp4` -> `out/preview_01.mp4`.
pub(crate) fn numbered_file(path: &str, number: usize, digits: usize) -> String {
    let name_start = path.rfind(['/', '\\']).map_or(0, |index| index + 1);
    let (stem, extension) = match path[name_start..].rfind('.') {
        Some(dot) if dot > 0 => path.split_at(name_start + dot),
        _ => (path, ""),
    };
    format!("{stem}_{number:0digits$}{extension}")
}

fn join(directory: &str, name: &str) -> String {
    let separator = if directory.contains('\\') && !directory.contains('/') {
        '\\'
    } else {
        '/'
    };
    let trimmed = directory.trim_end_matches(['/', '\\']);
    if trimmed.is_empty() {
        name.to_string()
    } else {
        format!("{trimmed}{separator}{name}")
    }
}
