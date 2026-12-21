//! Optional static `.aep`/`.aepx` enrichment for live extraction rows.
//!
//! Live extraction stays authoritative: live keyframe values, timing and
//! evaluated properties are never replaced. The typed static view only fills
//! missing structural metadata (item/layer ids, headers, masks, mattes,
//! cameras/lights, text runs, shape operators and effects), and reports
//! conflicts/unmatched items as [`AeDiagnostic`]s.

use osb_ae::typed;
use osb_ae::AeDocument;

use super::live_enrich_layer::layer_meta_of;
use super::live_enrich_merge::{merge_comp, merge_layer, replace_static_meta, LayerMeta};
#[allow(unused_imports)]
use super::*;

impl AeProject {
    /// Build a live project and optionally enrich missing structural metadata
    /// from a static `.aep`/`.aepx` project.
    pub fn from_live_enriched(
        snapshot: &AeLiveSnapshot,
        options: &AeParseOptions,
        enrichment: &AeLiveEnrichment,
    ) -> Self {
        let mut project = Self::live_rows(snapshot);
        enrich(&mut project, snapshot, enrichment);
        project.with_options(options)
    }
}

fn stale_reason(snapshot: &AeLiveSnapshot, enrichment: &AeLiveEnrichment) -> Option<String> {
    if let (Some(a), Some(b)) = (&snapshot.source_checksum, &enrichment.checksum) {
        if a != b {
            return Some(format!("checksum differs (live {a}, static {b})"));
        }
    }
    if let (Some(a), Some(b)) = (snapshot.source_mtime_ms, enrichment.mtime_ms) {
        if (a - b).abs() > 0.5 {
            return Some(format!("mtime differs (live {a}, static {b})"));
        }
    }
    if let (Some(a), Some(b)) = (&snapshot.source_version, &enrichment.version) {
        if a != b {
            return Some(format!("version differs (live {a}, static {b})"));
        }
    }
    None
}

fn format_of(enrichment: &AeLiveEnrichment, bytes: &[u8]) -> AeStaticFormat {
    if let Some(format) = enrichment.format {
        return format;
    }
    if let Some(path) = enrichment.path.as_deref() {
        let lower = path.to_ascii_lowercase();
        if lower.ends_with(".aepx") {
            return AeStaticFormat::Aepx;
        }
        if lower.ends_with(".aep") {
            return AeStaticFormat::Aep;
        }
    }
    if bytes.starts_with(b"RIFX") {
        AeStaticFormat::Aep
    } else if osb_ae::is_aepx(bytes) {
        AeStaticFormat::Aepx
    } else {
        AeStaticFormat::Aep
    }
}

fn push_diag(
    out: &mut Vec<AeDiagnostic>,
    kind: &str,
    message: impl Into<String>,
    comp_id: Option<i64>,
    ae_layer_id: Option<i64>,
) {
    out.push(AeDiagnostic {
        kind: kind.to_string(),
        message: message.into(),
        comp_id,
        ae_layer_id,
    });
}

fn enrich(project: &mut AeProject, snapshot: &AeLiveSnapshot, enrichment: &AeLiveEnrichment) {
    let mut diagnostics = Vec::new();
    if let Some(reason) = stale_reason(snapshot, enrichment) {
        push_diag(&mut diagnostics, "stale-static-source", reason, None, None);
        project.diagnostics.extend(diagnostics);
        return;
    }
    let bytes = if enrichment.bytes.is_empty() {
        match enrichment
            .path
            .as_deref()
            .map(osb_core::io::read)
            .transpose()
        {
            Ok(Some(bytes)) => bytes,
            Ok(None) => {
                push_diag(
                    &mut diagnostics,
                    "static-source-missing",
                    "no static bytes or path were provided",
                    None,
                    None,
                );
                project.diagnostics.extend(diagnostics);
                return;
            }
            Err(error) => {
                push_diag(
                    &mut diagnostics,
                    "static-unreadable",
                    error.to_string(),
                    None,
                    None,
                );
                project.diagnostics.extend(diagnostics);
                return;
            }
        }
    } else {
        enrichment.bytes.clone()
    };
    let doc = match format_of(enrichment, &bytes) {
        AeStaticFormat::Aep => AeDocument::parse_aep(&bytes),
        AeStaticFormat::Aepx => AeDocument::parse_aepx(&bytes),
    };
    let doc = match doc {
        Ok(doc) => doc,
        Err(error) => {
            push_diag(
                &mut diagnostics,
                "static-parse-error",
                error.to_string(),
                None,
                None,
            );
            project.diagnostics.extend(diagnostics);
            return;
        }
    };
    let Some(view) = typed::Project::new(doc.file()) else {
        push_diag(
            &mut diagnostics,
            "static-untyped",
            "the static project has no readable Fold list",
            None,
            None,
        );
        project.diagnostics.extend(diagnostics);
        return;
    };

    let mut merge_diagnostics = Vec::new();
    merge_view(project, &view, &mut merge_diagnostics, false);
    diagnostics.extend(merge_diagnostics);
    project.diagnostics.extend(diagnostics);
}

/// Merge typed static-view metadata into `project`. With `replace_static`, the
/// richer typed shapes/text/effects/masks/styles replace the legacy-derived
/// values of a statically parsed project; otherwise only missing live metadata
/// is filled.
pub(super) fn merge_view(
    project: &mut AeProject,
    view: &typed::Project<'_, '_>,
    diagnostics: &mut Vec<AeDiagnostic>,
    replace_static: bool,
) {
    let static_items: Vec<typed::Item<'_, '_>> = view.all_items();
    let mut matched_comps = vec![false; project.items.len()];
    for item in &static_items {
        let Some(comp) = item.comp() else {
            continue;
        };
        let static_id = item.id().map(i64::from);
        let static_name = item.name().or_else(|| comp.name()).unwrap_or_default();
        let live_index = project
            .items
            .iter()
            .position(|live| {
                live.kind == AeItemKind::Composition
                    && static_id.is_some()
                    && live.ae_item_id == static_id
            })
            .or_else(|| {
                let candidates: Vec<usize> = project
                    .items
                    .iter()
                    .enumerate()
                    .filter(|(index, live)| {
                        live.kind == AeItemKind::Composition
                            && live.name == static_name
                            && !matched_comps[*index]
                    })
                    .map(|(index, _)| index)
                    .collect();
                (candidates.len() == 1).then(|| candidates[0])
            });
        let Some(live_index) = live_index else {
            if let Some(id) = static_id {
                push_diag(
                    diagnostics,
                    "unmatched-static-composition",
                    format!("static composition `{static_name}` has no live row"),
                    Some(id),
                    None,
                );
            }
            continue;
        };
        matched_comps[live_index] = true;
        let (conflicts, changed) =
            merge_comp(&mut project.items[live_index], item, &comp, static_id);
        if changed {
            push_diag(
                diagnostics,
                "merged-composition-metadata",
                format!("filled missing composition metadata for `{static_name}`"),
                static_id,
                None,
            );
        }
        for conflict in conflicts {
            push_diag(
                diagnostics,
                "composition-conflict",
                conflict,
                static_id,
                None,
            );
        }

        let mut layer_meta: Vec<(i64, String, LayerMeta)> = Vec::new();
        let width = project.items[live_index].width;
        let height = project.items[live_index].height;
        for (index, layer) in comp.layers().enumerate() {
            let layer_id = layer.id().map(i64::from);
            let name = layer.name().unwrap_or_default();
            let meta = layer_meta_of(view, &layer, width, height, (index + 1) as u32);
            layer_meta.push((layer_id.unwrap_or_default(), name, meta));
        }
        let mut matched_layers = vec![false; project.items[live_index].layers.len()];
        for (static_layer_id, static_layer_name, meta) in &layer_meta {
            let live_matches: Vec<usize> = project.items[live_index]
                .layers
                .iter()
                .enumerate()
                .filter(|(_, live)| {
                    if *static_layer_id != 0 && live.ae_layer_id == Some(*static_layer_id) {
                        return true;
                    }
                    live.name == *static_layer_name
                })
                .map(|(index, _)| index)
                .collect();
            let live_layer_index = live_matches
                .iter()
                .copied()
                .find(|index| !matched_layers[*index])
                .or_else(|| (live_matches.len() == 1).then_some(live_matches[0]));
            let Some(live_layer_index) = live_layer_index else {
                if *static_layer_id != 0 {
                    push_diag(
                        diagnostics,
                        "unmatched-static-layer",
                        format!("static layer `{static_layer_name}` has no live row"),
                        static_id,
                        Some(*static_layer_id),
                    );
                }
                continue;
            };
            matched_layers[live_layer_index] = true;
            let live = &mut project.items[live_index].layers[live_layer_index];
            let conflict = merge_layer(live, static_layer_id, static_layer_name, meta);
            if replace_static {
                replace_static_meta(live, meta);
            }
            if conflict.changed {
                push_diag(
                    diagnostics,
                    "merged-layer-metadata",
                    format!("filled missing layer metadata for `{static_layer_name}`"),
                    static_id,
                    Some(*static_layer_id),
                );
            }
            for detail in conflict.conflicts {
                push_diag(
                    diagnostics,
                    "layer-conflict",
                    detail,
                    static_id,
                    Some(*static_layer_id),
                );
            }
        }
        // Resolve matte links now that every live layer knows its AE layer id.
        let mut by_ae_id: HashMap<i64, (u32, f64, String)> = HashMap::new();
        for live in &project.items[live_index].layers {
            if let Some(ae_id) = live.ae_layer_id {
                by_ae_id.insert(ae_id, (live.id, f64::from(live.index), live.name.clone()));
            }
        }
        for live in &mut project.items[live_index].layers {
            if let Some(matte) = &mut live.matte {
                if matte.layer_id.is_none() {
                    if let Some(ae_id) = matte.ae_layer_id {
                        if let Some((id, index, name)) = by_ae_id.get(&ae_id) {
                            matte.layer_id = Some(*id);
                            matte.layer_index = Some(*index);
                            matte.layer_name = Some(name.clone());
                        }
                    }
                }
            }
        }
        for (index, live) in project.items[live_index].layers.iter().enumerate() {
            if !matched_layers[index] {
                push_diag(
                    diagnostics,
                    "unmatched-live-layer",
                    format!("live layer `{}` has no static match", live.name),
                    static_id,
                    live.ae_layer_id,
                );
            }
        }
    }
    for (index, live) in project.items.iter().enumerate() {
        if live.kind == AeItemKind::Composition && !matched_comps[index] {
            push_diag(
                diagnostics,
                "unmatched-live-composition",
                format!("live composition `{}` has no static match", live.name),
                live.ae_item_id,
                None,
            );
        }
    }
    // A live row without an AE id can still take one from an id match? No:
    // only report; ids are merged per-layer above.
}
