#[allow(unused_imports)]
use super::*;

// ---------------------------------------------------------------------------
// Cost estimate
// ---------------------------------------------------------------------------

/// The layer count of one estimated composition.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportEstimateComposition {
    /// The composition name.
    pub name: String,
    /// Its direct layers (a nested sub-composition counts as one).
    pub layers: usize,
}

/// The estimate of importing only one osu! layer (or `Samples`).
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportEstimateOsbLayer {
    /// `Background`, `Fail`, `Pass`, `Foreground`, `Overlay` or `Samples`.
    pub id: String,
    /// The plan layers in it.
    pub layers: usize,
    /// The estimated wall-clock seconds to import only this layer.
    pub estimated_seconds: f64,
}

/// The approximate cost of materializing a plan in After Effects.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportEstimate {
    /// Sprite and animation layers (samples excluded).
    pub layers: usize,
    /// Commands applied, with loop bodies expanded.
    pub commands: usize,
    /// Distinct asset files referenced.
    pub assets: usize,
    /// Sound samples.
    pub samples: usize,
    /// Every composition (layer compositions, sub-compositions, samples, main).
    pub compositions: usize,
    /// The largest composition (large compositions are slower to open).
    pub largest_composition: usize,
    /// Each composition's layer count.
    pub per_composition: Vec<ImportEstimateComposition>,
    /// The estimated wall-clock seconds.
    pub estimated_seconds: f64,
    /// The estimate as a short human duration (`45s`, `1m 20s`, `1h 5m`).
    pub estimated_text: String,
    /// The estimate of importing each osu! layer on its own, in plan order,
    /// with `Samples` last.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub per_osb_layer: Vec<ImportEstimateOsbLayer>,
}

/// The commands a sprite applies, loop bodies counted per iteration
/// (parameter commands and triggers are free).
pub fn count_commands(sprite: &OsbSprite) -> usize {
    let count = |commands: &HashMap<CommandType, Vec<Command>>| {
        commands
            .iter()
            .filter(|(kind, _)| **kind != CommandType::Parameter)
            .map(|(_, list)| list.len())
            .sum::<usize>()
    };
    let mut total = count(sprite.commands());
    for group in sprite.loops() {
        total += group.count.max(1) as usize * count(group.commands());
    }
    total
}

// Measured import work (seconds) when the toolkit writes the `.aep` and After
// Effects opens it: fixed setup, keyframes written per command, per visual
// layer, a small per-composition cost that grows with the square of its layer
// count (large compositions are slower to open), distinct asset imports and a
// composition setup charge. Calibrated from WASM `buildAep` timings and After
// Effects opening the result (Angelic layer: 6,650 layers, 183k commands, under
// a minute).
pub(super) const BASE_SECONDS: f64 = 2.0;

pub(super) const PER_COMMAND_SECONDS: f64 = 0.00012;

pub(super) const PER_LAYER_SECONDS: f64 = 0.002;

pub(super) const PER_INSERT_SECONDS: f64 = 0.000005;

pub(super) const PER_ASSET_SECONDS: f64 = 0.02;

pub(super) const PER_COMPOSITION_SECONDS: f64 = 0.02;

/// One layer's estimate input.
#[derive(Debug, Clone, Copy)]
pub struct EstimateLayer<'a> {
    /// What the layer is.
    pub kind: ImportLayerKind,
    /// The osu! layer.
    pub osb_layer: OsbLayer,
    /// The asset path.
    pub path: &'a str,
    /// The commands it applies ([`count_commands`]).
    pub commands: usize,
}

/// Estimate the host cost of importing `layers` into compositions named after
/// `base`, at most `max_layers_per_comp` layers per composition (0 = no cap).
/// Calibrated against the `.aep` build and After Effects opening it: keyframes
/// written per command and per-layer setup dominate.
pub fn estimate(
    base: &str,
    layers: &[EstimateLayer<'_>],
    max_layers_per_comp: usize,
) -> ImportEstimate {
    let mut result = estimate_one(base, layers, max_layers_per_comp);
    let mut ids: Vec<OsbLayer> = Vec::new();
    let mut samples = 0usize;
    for layer in layers {
        if layer.kind == ImportLayerKind::Sample {
            samples += 1;
        } else if !ids.contains(&layer.osb_layer) {
            ids.push(layer.osb_layer);
        }
    }
    let mut part = |id: String, keep: &dyn Fn(&EstimateLayer<'_>) -> bool| {
        let subset: Vec<EstimateLayer<'_>> = layers.iter().filter(|l| keep(l)).copied().collect();
        let estimate = estimate_one(base, &subset, max_layers_per_comp);
        result.per_osb_layer.push(ImportEstimateOsbLayer {
            id,
            layers: subset.len(),
            estimated_seconds: estimate.estimated_seconds,
        });
    };
    for id in ids {
        part(osb_layer_id(id), &|l| {
            l.kind != ImportLayerKind::Sample && l.osb_layer == id
        });
    }
    if samples > 0 {
        part("Samples".to_string(), &|l| {
            l.kind == ImportLayerKind::Sample
        });
    }
    result
}

fn osb_layer_id(layer: OsbLayer) -> String {
    serde_json::to_value(layer)
        .ok()
        .and_then(|value| value.as_str().map(str::to_string))
        .unwrap_or_else(|| format!("{layer:?}"))
}

fn estimate_one(
    base: &str,
    layers: &[EstimateLayer<'_>],
    max_layers_per_comp: usize,
) -> ImportEstimate {
    let kinds: Vec<(ImportLayerKind, OsbLayer)> = layers
        .iter()
        .map(|layer| (layer.kind, layer.osb_layer))
        .collect();
    let structure = structure(base, &kinds);

    let mut visual = 0;
    let mut commands = 0;
    let mut seen: Vec<String> = Vec::new();
    for layer in layers {
        if layer.kind == ImportLayerKind::Sample {
            continue;
        }
        visual += 1;
        commands += layer.commands;
        let key = layer.path.to_lowercase();
        if !key.is_empty() && !seen.contains(&key) {
            seen.push(key);
        }
    }

    let mut per_composition = Vec::new();
    let mut insert_work = 0usize;
    let mut largest = 0usize;
    let mut note = |name: String, count: usize| {
        insert_work += count * count;
        largest = largest.max(count);
        per_composition.push(ImportEstimateComposition {
            name,
            layers: count,
        });
    };
    for group in &structure.groups {
        let total = group.layers.len();
        let chunks = if max_layers_per_comp == 0 || total <= max_layers_per_comp {
            vec![total]
        } else {
            (0..total)
                .step_by(max_layers_per_comp)
                .map(|start| (total - start).min(max_layers_per_comp))
                .collect()
        };
        // The layer composition holds the first chunk plus one nested
        // sub-composition per overflow chunk.
        note(group.name.clone(), chunks[0] + (chunks.len() - 1));
        for (index, chunk) in chunks.iter().enumerate().skip(1) {
            note(format!("{} {}", group.name, index + 1), *chunk);
        }
    }
    if !structure.samples.is_empty() {
        note(structure.samples_name.clone(), structure.samples.len());
    }
    let compositions = per_composition.len() + 1;

    let seconds = BASE_SECONDS
        + commands as f64 * PER_COMMAND_SECONDS
        + visual as f64 * PER_LAYER_SECONDS
        + insert_work as f64 * PER_INSERT_SECONDS
        + seen.len() as f64 * PER_ASSET_SECONDS
        + compositions as f64 * PER_COMPOSITION_SECONDS;
    let estimated_seconds = seconds.round();
    ImportEstimate {
        layers: visual,
        commands,
        assets: seen.len(),
        samples: structure.samples.len(),
        compositions,
        largest_composition: largest,
        per_composition,
        estimated_seconds,
        estimated_text: format_duration(estimated_seconds),
        per_osb_layer: Vec::new(),
    }
}

/// `45s` / `1m 20s` / `1h 5m`: a short human duration.
pub fn format_duration(seconds: f64) -> String {
    let total = seconds.round().max(0.0) as u64;
    if total < 60 {
        return format!("{total}s");
    }
    let minutes = total / 60;
    let rest = total % 60;
    if minutes < 60 {
        return if rest == 0 {
            format!("{minutes}m")
        } else {
            format!("{minutes}m {rest}s")
        };
    }
    format!("{}h {}m", minutes / 60, minutes % 60)
}
