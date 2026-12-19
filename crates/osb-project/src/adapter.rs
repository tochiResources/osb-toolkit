//! The adapter registry.
//!
//! An adapter connects the project store to one tool or file format. It is
//! described by data: the formats it reads and writes, the bridge operation
//! that does each, and the manifest `extensions` key it keeps its own settings
//! under. The official adapters (`osb`, `ae`, `storybrew`, `aebrew`) are built
//! in; hosts register their own descriptors at run time. Loading third-party
//! adapter code (a plug-in ABI) is out of scope: a registered adapter points at
//! operations the host implements.

use std::sync::{Mutex, OnceLock};

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::{ProjectError, ProjectResult};

/// Whether a capability reads or writes its format.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum AdapterDirection {
    /// Reads the format into the project.
    #[default]
    Import,
    /// Writes the project to the format.
    Export,
}

/// One format an adapter reads or writes.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AdapterCapability {
    /// The format: a file extension (`.osb`) or a source name (`live`).
    pub format: String,
    /// Whether it reads or writes the format.
    pub direction: AdapterDirection,
    /// The bridge operation that does it (`Parsing.parseStoryboard`).
    pub operation: String,
    /// What the capability does.
    #[serde(default)]
    pub description: String,
}

/// An adapter descriptor.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AdapterDescriptor {
    /// The unique id (`osb`, `ae`, ...).
    pub id: String,
    /// The display name.
    pub name: String,
    /// The adapter version.
    pub version: String,
    /// What the adapter connects.
    #[serde(default)]
    pub description: String,
    /// Whether the adapter ships with osb-toolkit (set by the registry).
    #[serde(default)]
    #[schema(read_only)]
    pub official: bool,
    /// The project-manifest `extensions` key the adapter keeps its data under
    /// (its id when omitted).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub extension_key: Option<String>,
    /// The formats it reads and writes.
    #[serde(default)]
    pub capabilities: Vec<AdapterCapability>,
}

fn capability(
    format: &str,
    direction: AdapterDirection,
    operation: &str,
    description: &str,
) -> AdapterCapability {
    AdapterCapability {
        format: format.into(),
        direction,
        operation: operation.into(),
        description: description.into(),
    }
}

/// The adapters that ship with osb-toolkit.
pub fn official_adapters() -> Vec<AdapterDescriptor> {
    use AdapterDirection::{Export, Import};
    let version = env!("CARGO_PKG_VERSION").to_string();
    let adapter =
        |id: &str, name: &str, description: &str, capabilities: Vec<AdapterCapability>| {
            AdapterDescriptor {
                id: id.into(),
                name: name.into(),
                version: version.clone(),
                description: description.into(),
                official: true,
                extension_key: None,
                capabilities,
            }
        };
    vec![
        adapter(
            "osb",
            "osu! storyboard",
            "Baked `.osb` storyboards and `.osu` `[Events]` storyboards.",
            vec![
                capability(".osb", Import, "Parsing.parseStoryboard", "Parse a storyboard."),
                capability(".osu", Import, "Parsing.parseStoryboard", "Parse a difficulty's `[Events]` storyboard."),
                capability(".osb", Export, "IO.exportStoryboard", "Write a storyboard."),
                capability(".osu", Export, "IO.injectOsuEvents", "Write storyboard layers into a difficulty."),
            ],
        ),
        adapter(
            "ae",
            "After Effects",
            "After Effects projects: offline `.aep`/`.aepx` files and live extraction rows, baked into storyboards with render-bake planning.",
            vec![
                capability(".aep", Import, "AfterEffects.parseAep", "Parse a binary project."),
                capability(".aepx", Import, "AfterEffects.parseAepx", "Parse an XML project."),
                capability("live", Import, "AfterEffects.parseLive", "Read live extraction rows (`Project.snapshotAe`)."),
                capability("storyboard", Export, "ImportPlan.fromAeProject", "Bake a project into a storyboard."),
                capability("bakes", Export, "Render.planBakes", "Plan the layers to render to frames."),
                capability(".osb", Import, "ImportPlan.create", "Plan a storyboard's import into compositions."),
            ],
        ),
        adapter(
            "storybrew",
            "storybrew",
            "storybrew effect scripts.",
            vec![capability(".cs", Export, "Scriptgen.storybrew", "Emit an editable storybrew effect.")],
        ),
        adapter(
            "aebrew",
            "AeBrew",
            "AeBrew effect scripts over AeBrew's composition data API, and typed project accessors.",
            vec![
                capability(".cs", Export, "Scriptgen.aebrew", "Emit an editable AeBrew effect."),
                capability("sdk", Export, "Scriptgen.sdk", "Emit typed composition and layer accessors."),
            ],
        ),
    ]
}

fn registry() -> &'static Mutex<Vec<AdapterDescriptor>> {
    static REGISTRY: OnceLock<Mutex<Vec<AdapterDescriptor>>> = OnceLock::new();
    REGISTRY.get_or_init(|| Mutex::new(official_adapters()))
}

fn lock() -> std::sync::MutexGuard<'static, Vec<AdapterDescriptor>> {
    registry()
        .lock()
        .unwrap_or_else(|poisoned| poisoned.into_inner())
}

/// Every registered adapter: the official ones first, then the registered ones
/// in registration order.
pub fn list() -> Vec<AdapterDescriptor> {
    lock().clone()
}

/// The adapter registered under `id`.
pub fn get(id: &str) -> Option<AdapterDescriptor> {
    lock().iter().find(|adapter| adapter.id == id).cloned()
}

/// Register a host adapter, replacing an earlier one with the same id. Official
/// ids cannot be replaced.
pub fn register(mut adapter: AdapterDescriptor) -> ProjectResult<AdapterDescriptor> {
    let id = adapter.id.trim();
    if id.is_empty() {
        return Err(ProjectError::Adapter("an adapter needs an `id`".into()));
    }
    adapter.id = id.to_string();
    adapter.official = false;
    let mut adapters = lock();
    match adapters
        .iter_mut()
        .find(|existing| existing.id == adapter.id)
    {
        Some(existing) if existing.official => Err(ProjectError::Adapter(format!(
            "`{}` is an official adapter",
            adapter.id
        ))),
        Some(existing) => {
            *existing = adapter.clone();
            Ok(adapter)
        }
        None => {
            adapters.push(adapter.clone());
            Ok(adapter)
        }
    }
}

/// Remove a host adapter. Returns whether one was removed; official adapters
/// cannot be removed.
pub fn unregister(id: &str) -> ProjectResult<bool> {
    let mut adapters = lock();
    match adapters.iter().position(|adapter| adapter.id == id) {
        Some(index) if adapters[index].official => Err(ProjectError::Adapter(format!(
            "`{id}` is an official adapter"
        ))),
        Some(index) => {
            adapters.remove(index);
            Ok(true)
        }
        None => Ok(false),
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn lists_registers_and_unregisters_adapters() {
        let ids: Vec<String> = list().into_iter().map(|adapter| adapter.id).collect();
        assert_eq!(&ids[..4], ["osb", "ae", "storybrew", "aebrew"]);
        assert!(get("ae").unwrap().official);

        let custom = AdapterDescriptor {
            id: " ppro-test ".into(),
            name: "Premiere Pro".into(),
            official: true,
            ..AdapterDescriptor::default()
        };
        let registered = register(custom).unwrap();
        assert_eq!(registered.id, "ppro-test");
        assert!(!registered.official);
        assert_eq!(get("ppro-test").unwrap().name, "Premiere Pro");
        assert!(register(AdapterDescriptor {
            id: "osb".into(),
            ..AdapterDescriptor::default()
        })
        .is_err());
        assert!(unregister("osb").is_err());
        assert!(unregister("ppro-test").unwrap());
        assert!(!unregister("ppro-test").unwrap());
    }
}
