//! Static `.aep`/`.aepx` project normalization.

use super::*;

// ---------------------------------------------------------------------------
// Static projects (`osb-ae`)
// ---------------------------------------------------------------------------

/// How composition pixels map onto storyboard coordinates.
#[derive(Debug, Clone, Copy)]
pub(super) struct Field {
    pub(super) scale: f64,
    pub(super) offset_x: f64,
}

impl Field {
    pub(super) fn for_composition(width: u32, height: u32) -> Self {
        if width == 0 || height == 0 {
            return Self {
                scale: 1.0,
                offset_x: 0.0,
            };
        }
        let scale = 480.0 / f64::from(height);
        Self {
            scale,
            offset_x: (f64::from(width) * scale - 640.0) / 2.0,
        }
    }
}

impl AeProject {
    /// Normalize a statically parsed `.aep`/`.aepx` project.
    pub fn from_parsed(project: &osb_ae::Project, options: &AeParseOptions) -> Self {
        Self::parsed(project, options.project_root.as_deref()).with_options(options)
    }

    /// Normalize an owned static document, enriching layers with the rich
    /// typed view (masks, matte links, text runs/box, shapes/operators,
    /// effects/arbitrary data, layer styles, cameras/lights, expressions).
    pub fn from_document(document: &osb_ae::AeDocument, options: &AeParseOptions) -> Self {
        let mut project = match osb_ae::from_file(document.file()) {
            Ok(legacy) => Self::parsed(&legacy, options.project_root.as_deref()),
            Err(error) => {
                let settings = document.settings();
                AeProject {
                    expression_engine: settings.expression_engine.unwrap_or_default(),
                    bit_depth: settings.bits_per_channel.unwrap_or(8),
                    items: Vec::new(),
                    diagnostics: vec![AeDiagnostic {
                        kind: "static-legacy-parse-error".to_string(),
                        message: error.to_string(),
                        ..AeDiagnostic::default()
                    }],
                    adobe_cache: None,
                }
            }
        };
        if let Some(view) = osb_ae::typed::Project::new(document.file()) {
            let mut diagnostics = Vec::new();
            super::live_enrich::merge_view(&mut project, &view, &mut diagnostics, true);
            project.diagnostics.extend(diagnostics);
        } else {
            project.diagnostics.push(AeDiagnostic {
                kind: "static-untyped".to_string(),
                message: "the static project has no readable Fold list".to_string(),
                ..AeDiagnostic::default()
            });
        }
        project.adobe_cache = parse_adobe_cache_metadata(document);
        project.with_options(options)
    }

    pub(super) fn parsed(project: &osb_ae::Project, project_root: Option<&str>) -> Self {
        let mut items = Vec::new();
        let mut sources: HashMap<u32, SourceInfo> = HashMap::new();
        collect_sources(&project.root_folder, &mut sources);
        flatten(
            &project.root_folder,
            None,
            &sources,
            project_root,
            &mut items,
        );
        AeProject {
            expression_engine: project.expression_engine.clone(),
            bit_depth: match project.depth {
                osb_ae::Bpc::Eight => 8,
                osb_ae::Bpc::Sixteen => 16,
                osb_ae::Bpc::ThirtyTwo => 32,
            },
            items,
            diagnostics: Vec::new(),
            adobe_cache: None,
        }
    }
}

/// Extract optional Adobe disk-cache settings/data from `.aep`/`.aepx` chunks.
/// Only UTF-8 JSON chunks with an explicit disk-cache key are recognized, so a
/// project without cache metadata leaves `None` (the importer then relies on
/// explicitly configured cache directories only).
fn parse_adobe_cache_metadata(document: &osb_ae::AeDocument) -> Option<AeAdobeCache> {
    fn from_json(value: &serde_json::Value) -> Option<AeAdobeCache> {
        let map = value.as_object()?;
        let mut selected = None;
        for key in [
            "adobeDiskCache",
            "adobeCache",
            "diskCache",
            "aeDiskCache",
            "aecache",
        ] {
            if let Some(inner) = map.get(key) {
                selected = Some(inner);
                break;
            }
        }
        let cache = match selected {
            Some(inner) if inner.is_object() => {
                serde_json::from_value::<AeAdobeCache>(inner.clone()).ok()?
            }
            Some(inner) => {
                let directory = inner.as_str().map(str::to_string)?;
                AeAdobeCache {
                    directory: Some(directory),
                    frames: Vec::new(),
                }
            }
            None => {
                if map.contains_key("directory") && map.contains_key("frames")
                    || map.contains_key("frames")
                {
                    serde_json::from_value::<AeAdobeCache>(value.clone()).ok()?
                } else {
                    return None;
                }
            }
        };
        (!cache.frames.is_empty() || cache.directory.is_some()).then_some(cache)
    }

    fn walk(chunks: &[osb_ae::Chunk]) -> Option<AeAdobeCache> {
        for chunk in chunks {
            let lower_id = chunk.id_str().to_ascii_lowercase();
            let data = chunk.bytes().unwrap_or(&[]);
            if !data.is_empty() {
                let cache_hint = lower_id.contains("cache")
                    || lower_id.contains("dkca")
                    || lower_id.contains("adbc");
                if cache_hint || data.first() == Some(&b'{') {
                    if let Ok(text) = std::str::from_utf8(data) {
                        if let Ok(value) = serde_json::from_str::<serde_json::Value>(text.trim()) {
                            if let Some(cache) = from_json(&value) {
                                return Some(cache);
                            }
                        }
                    }
                }
            }
            if let Some(cache) = walk(chunk.children()) {
                return Some(cache);
            }
        }
        None
    }
    walk(document.chunks())
}
