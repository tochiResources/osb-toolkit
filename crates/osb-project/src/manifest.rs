//! The project manifest (`osbp.yaml`).
//!
//! Keys are snake_case, the documented on-disk contract. Every path is relative
//! to the project root. Each adapter keeps its own data under
//! `extensions.<adapterId>`; fields this model does not know are kept verbatim in
//! [`ProjectManifest::extra`] and written back unchanged.

use std::collections::BTreeMap;

use serde::{Deserialize, Serialize};
use serde_json::Value;
use utoipa::ToSchema;

use crate::{ProjectError, ProjectResult};

/// The default manifest file name.
pub const MANIFEST_FILE: &str = "osbp.yaml";
/// The default project database file name.
pub const DATABASE_FILE: &str = "osbp.db";
/// The default asset folder.
pub const ASSET_ROOT: &str = "assets";
/// The current manifest schema version.
pub const SCHEMA_VERSION: u32 = 1;

/// A composition listed in the manifest.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct ProjectComposition {
    /// The composition id.
    pub id: i64,
    /// The composition name.
    pub name: String,
}

/// Where the project exports to.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case", default)]
pub struct ProjectTargets {
    /// The `.osb` file.
    pub osb: Option<String>,
    /// The `.osu` file.
    pub osu: Option<String>,
}

/// A project manifest.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "snake_case")]
pub struct ProjectManifest {
    /// The manifest schema version.
    #[serde(default = "default_schema_version")]
    #[schema(default = 1)]
    pub schema_version: u32,
    /// The project name.
    #[serde(default)]
    pub project_name: String,
    /// The project slug (also the archive's file name).
    #[serde(default)]
    pub slug: String,
    /// The project database file.
    #[serde(default = "default_db_file")]
    #[schema(default = "osbp.db")]
    pub db_file: String,
    /// The asset folder.
    #[serde(default = "default_asset_root")]
    #[schema(default = "assets")]
    pub asset_root: String,
    /// When the project was last exported (ISO 8601).
    #[serde(default)]
    pub exported_at: Option<String>,
    /// The application versions that wrote the project.
    #[serde(default)]
    pub apps: BTreeMap<String, String>,
    /// The project's compositions.
    #[serde(default)]
    pub compositions: Vec<ProjectComposition>,
    /// The export settings.
    #[serde(default)]
    #[schema(value_type = Object)]
    pub export_settings: BTreeMap<String, Value>,
    /// The export targets.
    #[serde(default)]
    pub targets: ProjectTargets,
    /// Adapter data, keyed by adapter id.
    #[serde(default)]
    #[schema(value_type = Object)]
    pub extensions: BTreeMap<String, Value>,
    /// Top-level fields this model does not know, kept verbatim.
    #[serde(default)]
    #[schema(value_type = Object)]
    pub extra: BTreeMap<String, Value>,
}

fn default_schema_version() -> u32 {
    SCHEMA_VERSION
}

fn default_db_file() -> String {
    DATABASE_FILE.to_string()
}

fn default_asset_root() -> String {
    ASSET_ROOT.to_string()
}

impl Default for ProjectManifest {
    fn default() -> Self {
        ProjectManifest {
            schema_version: SCHEMA_VERSION,
            project_name: String::new(),
            slug: String::new(),
            db_file: DATABASE_FILE.to_string(),
            asset_root: ASSET_ROOT.to_string(),
            exported_at: None,
            apps: BTreeMap::new(),
            compositions: Vec::new(),
            export_settings: BTreeMap::new(),
            targets: ProjectTargets::default(),
            extensions: BTreeMap::new(),
            extra: BTreeMap::new(),
        }
    }
}

const KNOWN: [&str; 11] = [
    "schema_version",
    "project_name",
    "slug",
    "db_file",
    "asset_root",
    "exported_at",
    "apps",
    "compositions",
    "export_settings",
    "targets",
    "extensions",
];

impl ProjectManifest {
    /// Parse manifest YAML.
    pub fn parse(text: &str) -> ProjectResult<Self> {
        let value: Value = serde_norway::from_str(text)
            .map_err(|error| ProjectError::Manifest(error.to_string()))?;
        let Value::Object(mut map) = value else {
            return Err(ProjectError::Manifest(
                "the manifest is not a mapping".into(),
            ));
        };
        let extra: BTreeMap<String, Value> = map
            .iter()
            .filter(|(key, _)| !KNOWN.contains(&key.as_str()))
            .map(|(key, value)| (key.clone(), value.clone()))
            .collect();
        map.retain(|key, _| KNOWN.contains(&key.as_str()));
        let mut manifest: ProjectManifest = serde_json::from_value(Value::Object(map))
            .map_err(|error| ProjectError::Manifest(error.to_string()))?;
        if manifest.project_name.is_empty() {
            return Err(ProjectError::Manifest("`project_name` is required".into()));
        }
        manifest.extra = extra;
        Ok(manifest)
    }

    /// Write the manifest as YAML, with the unknown fields after the known ones.
    pub fn to_yaml(&self) -> ProjectResult<String> {
        let mut value = serde_json::to_value(self)
            .map_err(|error| ProjectError::Manifest(error.to_string()))?;
        if let Value::Object(map) = &mut value {
            map.remove("extra");
            if self.extensions.is_empty() {
                map.remove("extensions");
            }
            for (key, extra) in &self.extra {
                map.insert(key.clone(), extra.clone());
            }
        }
        serde_norway::to_string(&value).map_err(|error| ProjectError::Manifest(error.to_string()))
    }

    /// Set (or, with `null`, remove) an adapter's extension data.
    pub fn set_extension(&mut self, adapter: &str, value: Value) {
        if value.is_null() {
            self.extensions.remove(adapter);
        } else {
            self.extensions.insert(adapter.to_string(), value);
        }
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn keeps_unknown_fields_and_extensions() {
        let text = "schema_version: 1\nproject_name: Demo\nslug: demo\ndb_file: aeosb.project.db\nasset_root: assets\ncustom:\n  a: 1\nextensions:\n  storybrew:\n    project: x\n";
        let mut manifest = ProjectManifest::parse(text).unwrap();
        assert_eq!(manifest.db_file, "aeosb.project.db");
        assert_eq!(manifest.extra["custom"]["a"], 1);
        assert_eq!(manifest.extensions["storybrew"]["project"], "x");
        manifest.set_extension("aebrew", serde_json::json!({ "class": "Main" }));
        manifest.set_extension("storybrew", Value::Null);
        let again = ProjectManifest::parse(&manifest.to_yaml().unwrap()).unwrap();
        assert_eq!(again.extra, manifest.extra);
        assert_eq!(again.extensions.keys().collect::<Vec<_>>(), ["aebrew"]);
        assert_eq!(again.targets, ProjectTargets::default());
    }

    #[test]
    fn requires_a_project_name() {
        assert!(ProjectManifest::parse("slug: x\n").is_err());
        assert!(ProjectManifest::parse("- a\n").is_err());
        let manifest = ProjectManifest::parse("project_name: X\n").unwrap();
        assert_eq!(manifest.db_file, DATABASE_FILE);
        assert_eq!(manifest.schema_version, SCHEMA_VERSION);
    }
}
