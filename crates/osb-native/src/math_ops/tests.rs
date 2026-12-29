use super::*;

fn run(name: &str, body: Value) -> Value {
    serde_json::from_str(&math_op(name, &body)).unwrap()
}

#[test]
fn dispatches_typed_scalar_vector_matrix_quaternion_and_color_ops() {
    assert_eq!(
        run(
            "Math.clamp",
            json!({ "value": 2.0, "min": 0.0, "max": 1.0 })
        )["value"],
        1.0
    );
    assert_eq!(run("Math.sin", json!({ "value": 0.0 }))["value"], 0.0);
    assert_eq!(
        run(
            "Vector3.cross",
            json!({
                "a": { "x": 1.0, "y": 0.0, "z": 0.0 },
                "b": { "x": 0.0, "y": 1.0, "z": 0.0 }
            })
        )["value"]["z"],
        1.0
    );
    let identity = run("Matrix4.identity", json!({}));
    assert_eq!(identity["value"]["m"].as_array().unwrap().len(), 16);
    let quaternion = run(
        "Quaternion.fromEuler",
        json!({ "x": 0.0, "y": 0.0, "z": 0.0 }),
    );
    assert_eq!(quaternion["value"]["w"], 1.0);
    assert_eq!(
        run("Color.named", json!({ "name": "Red" }))["value"]["r"],
        1.0
    );
    let rgba = run(
        "Color.toRgba8",
        json!({ "color": { "r": 1.0, "g": 0.0, "b": 0.0, "a": 1.0 } }),
    );
    assert_eq!(rgba["value"], json!({ "r": 255, "g": 0, "b": 0, "a": 255 }));
}

#[test]
fn rejects_unknown_operations_and_invalid_requests() {
    let response = run("Math.doesNotExist", json!({}));
    assert!(response.get("error").is_some());
    let missing = run("Math.clamp", json!({ "value": 1.0 }));
    assert!(missing.get("error").is_some());
}
