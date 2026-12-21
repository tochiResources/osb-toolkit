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
        }
    }
}
