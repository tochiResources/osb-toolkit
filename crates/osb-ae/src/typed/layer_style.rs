//! Layer styles (`ADBE Layer Styles` groups such as Drop Shadow or Stroke).

use std::collections::BTreeMap;

use super::project::{Layer, PropGroup, PropNode};

/// One layer style with its static property values (or first key values).
#[derive(Debug, Clone, PartialEq, Default)]
pub struct LayerStyle {
    pub name: String,
    pub properties: BTreeMap<String, Vec<f64>>,
}

fn collect_properties(group: &PropGroup<'_, '_>, out: &mut BTreeMap<String, Vec<f64>>) {
    for entry in group.entries() {
        match entry.node {
            PropNode::Property(property) => {
                if let Some(values) = property
                    .static_value()
                    .or_else(|| property.first_key_value())
                {
                    out.insert(entry.match_name, values);
                }
            }
            PropNode::Group(child) => collect_properties(&child, out),
            PropNode::Other(_) => {}
        }
    }
}

impl<'f, 'a: 'f> Layer<'f, 'a> {
    /// The layer style groups stored under `ADBE Layer Styles`.
    pub fn layer_styles(&self) -> Vec<LayerStyle> {
        let Some(root) = self.properties() else {
            return Vec::new();
        };
        let Some(PropNode::Group(styles)) = root.get("ADBE Layer Styles") else {
            return Vec::new();
        };
        let mut out = Vec::new();
        for entry in styles.entries() {
            if let PropNode::Group(group) = entry.node {
                let mut properties = BTreeMap::new();
                collect_properties(&group, &mut properties);
                out.push(LayerStyle {
                    name: entry.match_name,
                    properties,
                });
            }
        }
        out
    }
}
