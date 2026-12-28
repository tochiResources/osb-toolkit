// 3D scene value library: procedural channels, look-at helpers, easing and
// world baking.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example scene3d

use osb_sdk::helpers::scene3d;
use osb_sdk::helpers::{Channel, ChannelKey};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let orbit = scene3d::orbit([0.0, 0.0, 0.0], 10.0, 10.0, 0.0, std::f64::consts::TAU, 5)?;
    let spin = scene3d::spin("z", 1.0, 1000.0, 8)?;
    let tumble = scene3d::tumble([1.0, 0.5, 0.25], 1000.0, 8)?;

    let path = scene3d::path_follow(
        vec![[0.0, 0.0, 0.0], [100.0, 0.0, 0.0], [100.0, 100.0, 0.0]],
        9,
        false,
    )?;

    let look = scene3d::look_at([0.0, 0.0, 0.0], [0.0, 0.0, 10.0], [0.0, 1.0, 0.0])?;
    let billboard = scene3d::billboard([0.0, 0.0, 0.0], [0.0, 0.0, 5.0], [0.0, 1.0, 0.0])?;

    let positions = Channel::new(vec![
        ChannelKey {
            time: 0.0,
            value: vec![0.0, 0.0, 0.0],
            easing: None,
        },
        ChannelKey {
            time: 100.0,
            value: vec![10.0, 0.0, 0.0],
            easing: None,
        },
    ]);

    let facing = scene3d::look_at_channel(positions.clone(), [0.0, 0.0, 10.0], [0.0, 1.0, 0.0])?;

    let camera = Channel::new(vec![ChannelKey {
        time: 0.0,
        value: vec![0.0, 0.0, 5.0],
        easing: None,
    }]);

    let billboard_channel = scene3d::billboard_channel(positions.clone(), camera, [0.0, 1.0, 0.0])?;
    let trails = scene3d::trail(positions, 3, 100.0)?;

    let scene = json!({
        "nodes": [{
            "sprite": "sb/dot.png",
            "position": [
                { "time": 0.0, "value": [0.0, 0.0, 0.0] },
                { "time": 100.0, "value": [100.0, 0.0, 0.0] }
            ]
        }],

        "camera": {
            "position": [
                { "time": 0.0, "value": [0.0, 0.0, 5.0] },
                { "time": 100.0, "value": [0.0, 0.0, 10.0] }
            ]
        }
    });

    let eased = scene3d::apply_easing(scene.clone(), "InQuad", 4)?;
    let bezier = scene3d::apply_bezier(scene.clone(), [0.42, 0.0, 0.58, 1.0], 4)?;
    let retimed = scene3d::retime(eased, 2.0, 0.0)?;

    let retimed_keys = retimed["nodes"][0]["position"]
        .as_array()
        .map(|keys| keys.len())
        .unwrap_or(0);

    let bezier_keys = bezier["nodes"][0]["position"]
        .as_array()
        .map(|keys| keys.len())
        .unwrap_or(0);

    let world = json!({
        "nodes": [{ "sprite": "sb/dot.png" }],
        "camera": { "position": [{ "time": 0.0, "value": [0.0, 0.0, 5.0] }] },
        "options": { "endTime": 0.0 }
    });

    let baked = scene3d::bake_world(world, json!({ "endTime": 0.0 }))?;
    let baked_sprites: usize = baked.layers.iter().map(|layer| layer.sprites.len()).sum();

    let summary = json!({
        "orbit": orbit.keys.len(),
        "spin": spin.keys.len(),
        "tumble": tumble.keys.len(),
        "path": path.keys.len(),
        "lookAt": look,
        "billboard": billboard,
        "lookAtChannel": facing.keys.len(),
        "billboardChannel": billboard_channel.keys.len(),
        "trails": trails.len(),
        "retimedKeys": retimed_keys,
        "bezierKeys": bezier_keys,
        "bakedLayers": baked.layers.len(),
        "bakedSprites": baked_sprites,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
