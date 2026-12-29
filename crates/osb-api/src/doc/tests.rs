use super::*;

fn openapi_value() -> serde_json::Value {
    std::thread::Builder::new()
        .stack_size(32 * 1024 * 1024)
        .spawn(|| serde_json::from_str(&openapi_json()).unwrap())
        .unwrap()
        .join()
        .unwrap()
}

#[test]
fn document_lists_the_expected_schemas_and_paths() {
    let value: serde_json::Value = openapi_value();
    let schemas = &value["components"]["schemas"];
    for name in [
        "Beatmap",
        "SpriteState",
        "SpriteInfo",
        "SpriteOrientation",
        "OrientationResolveRequest",
        "LoopDetectRequest",
        "Easing",
        "OsbOrigin",
    ] {
        assert!(schemas.get(name).is_some(), "missing schema: {name}");
    }
    assert_eq!(value["openapi"], "3.1.0");
    assert!(value["paths"]["/runtime/Layer.createSprite"]["post"].is_object());
    assert_eq!(
        value["paths"]["/runtime/Layer.createSprite"]["post"]["operationId"],
        "Layer.createSprite"
    );
    assert!(value["paths"]["/runtime/Layer2d.createSprite"]["post"].is_object());
    assert!(value["paths"]["/runtime/Layer3d.createSprite"]["post"].is_object());
    assert!(value["paths"]["/runtime/Group.createSprite"]["post"].is_object());
    for removed in [
        "/runtime/Generator.createSprite",
        "/bridge/Sprite2d.create",
        "/bridge/Sprite3d.create",
    ] {
        assert!(
            value["paths"].get(removed).is_none(),
            "unexpected sprite creation path: {removed}"
        );
    }
}

#[test]
fn document_lists_the_remediation_class_surface() {
    let value: serde_json::Value = openapi_value();
    let mut tags = std::collections::BTreeSet::new();
    for item in value["paths"].as_object().unwrap().values() {
        if let Some(tag) = item["post"]["tags"][0].as_str() {
            tags.insert(tag);
        }
    }
    for tag in [
        "Object2d",
        "Object3d",
        "Node2d",
        "Node3d",
        "Line2d",
        "Line3d",
        "Triangle2d",
        "Triangle3d",
        "Mesh2d",
        "Mesh3d",
        "Camera2d",
        "Camera3d",
        "Keyframe",
        "Timeline",
        "Color",
        "Command",
        "Origin",
        "Easing",
        "Subdivision",
        "Orientation",
        "Loop",
        "Procedural",
        "Text",
        "Animation",
        "Sample",
        "Beatmap",
        "ControlPoint",
    ] {
        assert!(tags.contains(tag), "missing class/tag: {tag}");
    }
    for path in [
        "/runtime/Generator.createScene2d",
        "/runtime/Generator.createScene3d",
        "/runtime/Generator.generateScene",
        "/runtime/Generator.beginTransaction",
        "/bridge/Parsing.parseObj",
        "/bridge/Subdivision.sprite",
        "/runtime/Line2d.info",
        "/runtime/Scene2d.createCamera2d",
    ] {
        assert!(value["paths"].get(path).is_some(), "missing path: {path}");
    }
}

#[test]
fn operation_ids_are_class_scoped() {
    let value: serde_json::Value = openapi_value();
    for (path, item) in value["paths"].as_object().unwrap() {
        let op = &item["post"];
        let operation_id = op["operationId"].as_str().unwrap();
        let tag = op["tags"][0].as_str().unwrap();
        let class = operation_id.split('.').next().unwrap();
        assert_eq!(class, tag, "{operation_id} is not scoped to its tag");
        assert_eq!(
            path.rsplit('/').next().unwrap(),
            operation_id,
            "{operation_id} does not match its path"
        );
    }
}

#[test]
fn runtime_operations_are_explicitly_marked_and_default_stateless() {
    let value: serde_json::Value = openapi_value();
    let marked = |id: &str| {
        value["paths"]
            .as_object()
            .unwrap()
            .values()
            .find_map(|item| {
                let op = &item["post"];
                (op["operationId"].as_str() == Some(id)).then(|| op.clone())
            })
            .and_then(|op| op.get("x-osbtk-runtime").and_then(|v| v.as_bool()))
            .unwrap_or(false)
    };
    for id in [
        "Generator.getLayer",
        "Layer.createSprite",
        "Sprite.command",
        "Audio.audioDuration",
        "Audio.getFft",
        "Audio.getFftFrequency",
    ] {
        assert!(marked(id), "missing runtime marker on {id}");
    }
    for id in [
        "Engine.version",
        "Text.layout",
        "Helpers.call",
        "Audio.fft",
        "Parsing.parseObj",
    ] {
        assert!(!marked(id), "unexpected runtime marker on {id}");
    }
    for id in [
        "Object2d.info",
        "Line2d.stateAt",
        "Layer2d.createSprite",
        "Beatmap.configure",
    ] {
        assert!(marked(id), "missing runtime marker on {id}");
    }
}

#[test]
fn doc_comments_become_descriptions() {
    let value: serde_json::Value = openapi_value();
    assert!(value["components"]["schemas"]["SpriteState"]["description"].is_string());
    assert!(
        value["components"]["schemas"]["SpriteState"]["properties"]["position"]["description"]
            .is_string()
    );
}
