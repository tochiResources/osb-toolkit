#[allow(unused_imports)]
use super::*;

pub(super) fn node2d_matches(candidate: &Node2d, child: &Node2d) -> bool {
    if candidate == child {
        return true;
    }
    candidate.index == child.index
        && candidate.name == child.name
        && candidate.layer == child.layer
        && candidate.sprite.as_ref().map(|sprite| &sprite.texture_path)
            == child.sprite.as_ref().map(|sprite| &sprite.texture_path)
        && candidate.line.as_ref().map(|line| &line.texture_path)
            == child.line.as_ref().map(|line| &line.texture_path)
        && candidate
            .triangle
            .as_ref()
            .map(|triangle| &triangle.texture_path)
            == child
                .triangle
                .as_ref()
                .map(|triangle| &triangle.texture_path)
        && candidate.mesh.as_ref().map(|mesh| &mesh.texture_path)
            == child.mesh.as_ref().map(|mesh| &mesh.texture_path)
}

pub(super) fn find_parent_2d<'a>(parent: &'a Node2d, child: &Node2d) -> Option<&'a Node2d> {
    for candidate in &parent.children {
        if node2d_matches(candidate, child) {
            return Some(parent);
        }
        if let Some(found) = find_parent_2d(candidate, child) {
            return Some(found);
        }
    }
    None
}

pub(super) fn node3d_matches(candidate: &Node3d, child: &Node3d) -> bool {
    if candidate == child {
        return true;
    }
    candidate.index == child.index
        && candidate.name == child.name
        && candidate.layer == child.layer
        && candidate.kind == child.kind
        && candidate.sprite == child.sprite
}

pub(super) fn find_parent_3d<'a>(parent: &'a Node3d, child: &Node3d) -> Option<&'a Node3d> {
    for candidate in &parent.children {
        if node3d_matches(candidate, child) {
            return Some(parent);
        }
        if let Some(found) = find_parent_3d(candidate, child) {
            return Some(found);
        }
    }
    None
}

pub(super) fn parent_operation(tag: &str, value: &Value) -> Option<String> {
    let request: ParentRequest = parse(value).ok()?;
    if tag == "Object2d" {
        let child = request.child?.node;
        let Some(scene) = request.scene else {
            return Some(to_json(&OptionalObject2dResult { object: None }));
        };
        if node2d_matches(&scene.root, &child) {
            return Some(to_json(&OptionalObject2dResult { object: None }));
        }
        let object =
            find_parent_2d(&scene.root, &child).map(|node| Object2d { node: node.clone() });
        Some(to_json(&OptionalObject2dResult { object }))
    } else {
        let child = request.child3d?.node;
        let Some(scene) = request.scene3d else {
            return Some(to_json(&OptionalObject3dResult { object: None }));
        };
        for node in &scene.nodes {
            if node3d_matches(node, &child) {
                return Some(to_json(&OptionalObject3dResult { object: None }));
            }
            if let Some(parent) = find_parent_3d(node, &child) {
                return Some(to_json(&OptionalObject3dResult {
                    object: Some(Object3d {
                        node: parent.clone(),
                    }),
                }));
            }
        }
        Some(to_json(&OptionalObject3dResult { object: None }))
    }
}

pub(super) fn lookup_scene2d(value: &Value, name: &str) -> String {
    let Some(scene) = value.get("scene") else {
        return error_json("missing scene");
    };
    let Ok(scene) = serde_json::from_value::<osb_api::Scene2d>(scene.clone()) else {
        return error_json("invalid scene");
    };
    let index = value
        .get("index")
        .and_then(Value::as_u64)
        .map(|i| i as usize);
    let wanted = value.get("name").and_then(Value::as_str);
    let leaf_kind = name.trim_start_matches("get").to_lowercase();
    let mut found: Option<Node2d> = None;
    fn visit(
        node: &Node2d,
        leaf_kind: &str,
        index: Option<usize>,
        wanted: Option<&str>,
        found: &mut Option<Node2d>,
    ) {
        if found.is_some() {
            return;
        }
        let kind_match = match leaf_kind {
            "node" => true,
            "animation" => node
                .sprite
                .as_ref()
                .and_then(|sprite| sprite.frames)
                .is_some(),
            "sprite" => node.sprite.is_some(),
            "line" => node.line.is_some(),
            "triangle" => node.triangle.is_some(),
            "mesh" => node.mesh.is_some(),
            _ => true,
        };
        let index_match = index.is_none_or(|i| node.index == i);
        let name_match = wanted.is_none_or(|n| node.name.as_deref() == Some(n));
        if kind_match && index_match && name_match {
            *found = Some(node.clone());
            return;
        }
        for child in &node.children {
            visit(child, leaf_kind, index, wanted, found);
        }
    }
    visit(&scene.root, &leaf_kind, index, wanted, &mut found);
    match found {
        Some(node) => to_json(&node),
        None => error_json("object not found"),
    }
}

pub(super) fn lookup_scene3d(value: &Value, name: &str) -> String {
    let Some(scene) = value.get("scene3d") else {
        return error_json("missing scene");
    };
    let Ok(scene) = serde_json::from_value::<osb_api::Scene3d>(scene.clone()) else {
        return error_json("invalid scene");
    };
    let index = value
        .get("index")
        .and_then(Value::as_u64)
        .map(|i| i as usize);
    let wanted = value.get("name").and_then(Value::as_str);
    let leaf_kind = name.trim_start_matches("get").to_lowercase();
    fn visit(
        node: &Node3d,
        leaf_kind: &str,
        index: Option<usize>,
        wanted: Option<&str>,
        found: &mut Option<Node3d>,
    ) {
        if found.is_some() {
            return;
        }
        let kind = format!("{:?}", node.kind).to_lowercase();
        let kind_match = match leaf_kind {
            "node" => true,
            "animation" => !node.frames.is_empty(),
            other => kind.starts_with(other.trim_end_matches('3')),
        };
        let index_match = index.is_none_or(|i| node.index == i);
        let name_match = wanted.is_none_or(|n| node.name.as_deref() == Some(n));
        if kind_match && index_match && name_match {
            *found = Some(node.clone());
            return;
        }
        for child in &node.children {
            visit(child, leaf_kind, index, wanted, found);
        }
    }
    let mut found = None;
    for node in &scene.nodes {
        visit(node, &leaf_kind, index, wanted, &mut found);
        if found.is_some() {
            break;
        }
    }
    match found {
        Some(node) => to_json(&node),
        None => error_json("object not found"),
    }
}
