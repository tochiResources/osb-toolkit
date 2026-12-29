//! Script generation.
//!
//! - [`storybrew`] and [`aebrew`] emit an editable C# mirror of a storyboard: an
//!   entry script plus `<SourceClass>.cs` and one `compositions/<Name>.cs` per
//!   composition, with a `Create<Layer>` function and an options struct per layer.
//! - [`sdk_accessors`] emits typed accessors (composition and layer constants) for
//!   an After Effects project in an SDK language.

mod csharp;
mod sdk;

pub use csharp::{
    aebrew, objects_from_storyboard, storybrew, AeBrewComposition, AeBrewScriptOptions,
    StorybrewScriptOptions,
};
pub use sdk::{sdk_accessors, SdkLanguage};

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// A generated source file.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratedFile {
    /// The file path, relative to the output folder.
    pub path: String,
    /// The file contents.
    pub contents: String,
}

/// Convert a name into a PascalCase identifier (`N`-prefixed when it would
/// start with a digit); empty when the name has no letters or digits.
pub fn pascal_case(value: &str) -> String {
    let joined: String = value
        .split(|c: char| !c.is_ascii_alphanumeric())
        .filter(|part| !part.is_empty())
        .map(|part| {
            let mut chars = part.chars();
            let first = chars.next().unwrap().to_ascii_uppercase();
            std::iter::once(first).chain(chars).collect::<String>()
        })
        .collect();
    if joined.starts_with(|c: char| c.is_ascii_digit()) {
        format!("N{joined}")
    } else {
        joined
    }
}

/// Make `base` unique in a scope: the first use keeps it, later ones get `1`,
/// `2`, ... suffixes.
pub fn unique_identifier(
    base: &str,
    counts: &mut std::collections::HashMap<String, usize>,
) -> String {
    let count = counts.entry(base.to_string()).or_insert(0);
    let name = if *count == 0 {
        base.to_string()
    } else {
        format!("{base}{count}")
    };
    *count += 1;
    name
}

/// A number as a source literal: rounded to 6 decimals, never `-0`.
pub fn number_literal(value: f64) -> String {
    if !value.is_finite() {
        return "0".into();
    }
    let rounded = (value * 1e6).round() / 1e6;
    if rounded == 0.0 {
        "0".into()
    } else {
        format!("{rounded}")
    }
}

/// A string as a double-quoted source literal.
pub fn string_literal(value: &str) -> String {
    serde_json::to_string(value).unwrap_or_else(|_| "\"\"".into())
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn names_and_literals() {
        assert_eq!(pascal_case("my layer-name 2"), "MyLayerName2");
        assert_eq!(pascal_case("3d stuff"), "N3dStuff");
        assert_eq!(pascal_case("!!"), "");
        let mut counts = std::collections::HashMap::new();
        assert_eq!(unique_identifier("Bg", &mut counts), "Bg");
        assert_eq!(unique_identifier("Bg", &mut counts), "Bg1");
        assert_eq!(number_literal(-0.0000001), "0");
        assert_eq!(number_literal(1000.0), "1000");
        assert_eq!(number_literal(0.1234567), "0.123457");
        assert_eq!(string_literal("a\"b"), "\"a\\\"b\"");
    }
}
