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
