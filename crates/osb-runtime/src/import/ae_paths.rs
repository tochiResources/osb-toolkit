//! Storyboard paths for After Effects footage: mapset files keep their path
//! relative to the mapset, and image sequences become osu! animation paths.

use super::AeStoryboardOptions;

fn normalize(path: &str) -> String {
    path.replace('\\', "/").trim_end_matches('/').to_string()
}

fn is_absolute(path: &str) -> bool {
    path.starts_with('/') || path.as_bytes().get(1) == Some(&b':')
}

/// `path` relative to `root`, compared case-insensitively (Windows paths).
fn relative_to(path: &str, root: &str) -> Option<String> {
    let root = normalize(root);
    if root.is_empty() {
        return None;
    }
    let prefix = format!("{}/", root.to_ascii_lowercase());
    path.to_ascii_lowercase()
        .starts_with(&prefix)
        .then(|| path[prefix.len()..].to_string())
}

/// The storyboard path of a footage path. A file inside
/// [`AeStoryboardOptions::mapset_root`] keeps its mapset-relative path as is;
/// any other path loses `asset_strip_prefix` and gains `asset_prefix`
/// (an absolute path outside the mapset keeps only its file name).
pub(super) fn storyboard_path(raw: &str, options: &AeStoryboardOptions) -> String {
    let path = normalize(raw);
    if is_absolute(&path) {
        if let Some(relative) = options
            .mapset_root
            .as_deref()
            .and_then(|root| relative_to(&path, root))
        {
            return relative;
        }
        let name = path.rsplit('/').next().unwrap_or(&path);
        return format!("{}{}", options.asset_prefix, name);
    }
    let path = path.trim_start_matches("./");
    let stripped = if options.asset_strip_prefix.is_empty() {
        path
    } else {
        path.strip_prefix(&options.asset_strip_prefix)
            .unwrap_or(path)
    };
    format!("{}{}", options.asset_prefix, stripped)
}

/// Splits a file name into `(prefix, frame index, extension)` when it ends in
/// a frame number: `i12.png` -> `("i", 12, ".png")`.
fn frame_parts(name: &str) -> Option<(&str, u32, &str)> {
    let dot = name.rfind('.')?;
    let (stem, ext) = name.split_at(dot);
    let digits = stem.len() - stem.trim_end_matches(|c: char| c.is_ascii_digit()).len();
    if digits == 0 {
        return None;
    }
    let (prefix, index) = stem.split_at(stem.len() - digits);
    Some((prefix, index.parse().ok()?, ext))
}

/// An image sequence as osu! reads it: the frame path with the index
/// removed (`sb/ani/bob/.png` for `sb/ani/bob/0.png`) and the frame count.
#[derive(Debug, Clone, PartialEq)]
pub(super) struct SequenceFrames {
    pub path: String,
    pub frame_count: i32,
}

/// Resolves an image-sequence source. `source` is the footage path After
/// Effects stores: the sequence's folder, or one of its frames. The frames
/// are counted on disk from index 0, as osu! loads them; `name` (the footage
/// or layer name, e.g. `i[0-4].png`) picks between several sequences sharing
/// a folder. `None` when the frames can't be listed.
pub(super) fn sequence_frames(
    source: &str,
    name: &str,
    options: &AeStoryboardOptions,
) -> Option<SequenceFrames> {
    let source = normalize(source);
    let (folder, wanted) = if osb_core::io::is_dir(&source) {
        (source.clone(), None)
    } else {
        // A frame (`sb/a/i3.png`) or the osu! form with the index removed
        // (`sb/a/i.png`, `sb/a/.png`).
        let (folder, file) = source.rsplit_once('/')?;
        let (prefix, ext) = match frame_parts(file) {
            Some((prefix, _, ext)) => (prefix, ext),
            None => file.split_at(file.rfind('.')?),
        };
        (
            folder.to_string(),
            Some((prefix.to_string(), ext.to_string())),
        )
    };
    let entries = osb_core::io::read_dir(&folder).ok()?;
    let mut groups: Vec<(String, String, Vec<u32>)> = Vec::new();
    for entry in entries.iter().filter(|entry| entry.is_file) {
        let Some((prefix, index, ext)) = frame_parts(&entry.name) else {
            continue;
        };
        match groups
            .iter_mut()
            .find(|(p, e, _)| p == prefix && e.eq_ignore_ascii_case(ext))
        {
            Some((_, _, indices)) => indices.push(index),
            None => groups.push((prefix.to_string(), ext.to_string(), vec![index])),
        }
    }
    let name = name.to_ascii_lowercase();
    let (prefix, ext, indices) = match &wanted {
        Some((prefix, ext)) => groups
            .into_iter()
            .find(|(p, e, _)| p == prefix && e.eq_ignore_ascii_case(ext))?,
        None => groups.into_iter().max_by(|a, b| {
            let named = |group: &(String, String, Vec<u32>)| {
                !group.0.is_empty() && name.starts_with(&group.0.to_ascii_lowercase())
            };
            named(a)
                .cmp(&named(b))
                .then(a.2.len().cmp(&b.2.len()))
                .then(b.0.len().cmp(&a.0.len()))
        })?,
    };
    let mut frame_count = 0;
    while indices.contains(&frame_count) {
        frame_count += 1;
    }
    if frame_count == 0 {
        return None;
    }
    let base = format!("{folder}/{prefix}{ext}");
    Some(SequenceFrames {
        path: storyboard_path(&base, options),
        frame_count: frame_count as i32,
    })
}

#[cfg(test)]
mod tests {
    use super::*;

    fn options() -> AeStoryboardOptions {
        AeStoryboardOptions {
            asset_prefix: "sb/".into(),
            asset_strip_prefix: "assets/".into(),
            mapset_root: Some("D:\\Songs\\1 map".into()),
            ..AeStoryboardOptions::default()
        }
    }

    #[test]
    fn mapset_files_keep_their_path() {
        let options = options();
        assert_eq!(
            storyboard_path("D:\\Songs\\1 map\\sb\\section3\\f\\002e.png", &options),
            "sb/section3/f/002e.png"
        );
        assert_eq!(storyboard_path("d:/songs/1 map/bg.jpg", &options), "bg.jpg");
        assert_eq!(
            storyboard_path("C:\\elsewhere\\x.png", &options),
            "sb/x.png"
        );
        assert_eq!(storyboard_path("assets/a/b.png", &options), "sb/a/b.png");
    }

    #[test]
    fn sequences_count_frames_on_disk() {
        let dir = osb_core::io::temp_dir_guard("ae-sequence").unwrap();
        let root = dir.path().join("map");
        let folder = root.join("sb").join("ani");
        std::fs::create_dir_all(&folder).unwrap();
        for name in ["0.png", "1.png", "2.png", "i0.png", "i1.png", "g7.jpg"] {
            std::fs::write(folder.join(name), b"").unwrap();
        }
        let options = AeStoryboardOptions {
            mapset_root: Some(root.to_string_lossy().into_owned()),
            ..options()
        };
        let folder_text = folder.to_string_lossy().into_owned();
        let plain = sequence_frames(&folder_text, "[0-2].png", &options).unwrap();
        assert_eq!(plain.path, "sb/ani/.png");
        assert_eq!(plain.frame_count, 3);
        let named = sequence_frames(&folder_text, "i[0-1].png", &options).unwrap();
        assert_eq!(named.path, "sb/ani/i.png");
        assert_eq!(named.frame_count, 2);
        let frame = folder.join("i1.png").to_string_lossy().into_owned();
        assert_eq!(
            sequence_frames(&frame, "", &options).unwrap().frame_count,
            2
        );
        for (stripped, count) in [("i.png", 2), (".png", 3)] {
            let path = folder.join(stripped).to_string_lossy().into_owned();
            let frames = sequence_frames(&path, "i", &options).unwrap();
            assert_eq!(frames.path, format!("sb/ani/{stripped}"));
            assert_eq!(frames.frame_count, count);
        }
        let missing = folder.join("g.jpg").to_string_lossy().into_owned();
        assert!(sequence_frames(&missing, "g", &options).is_none()); // no g0.jpg
    }
}
