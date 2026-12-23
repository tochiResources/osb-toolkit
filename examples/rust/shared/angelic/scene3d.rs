// Shared 3D scene helpers: storyboard combination, world nodes and baking.

use osb_sdk::models::{OsbLayer, Storyboard, StoryboardLayer};
use serde_json::{json, Value};

use super::core::{
    color_keys, position_keys, scalar_keys, set_helper, vector2_keys, Channel, Channel3, SdkResult,
};

pub fn combine_storyboards(parts: Vec<Storyboard>) -> Storyboard {
    let order = [
        OsbLayer::Background,
        OsbLayer::Fail,
        OsbLayer::Pass,
        OsbLayer::Foreground,
        OsbLayer::Overlay,
    ];
    let mut layers: Vec<StoryboardLayer> = order
        .iter()
        .enumerate()
        .map(|(index, &osb_layer)| StoryboardLayer {
            effects: None,
            identifier: osb_layer.to_string(),
            index: index as i32,
            osb_layer,
            reverse_depth: false,
            samples: Vec::new(),
            sprites: Vec::new(),
        })
        .collect();
    for part in parts {
        for layer in part.layers {
            let target_index = order
                .iter()
                .position(|&candidate| candidate == layer.osb_layer)
                .expect("known osb layer");
            layers[target_index].sprites.extend(layer.sprites);
            layers[target_index].samples.extend(layer.samples);
            if let Some(effects) = layer.effects {
                layers[target_index]
                    .effects
                    .get_or_insert_with(Vec::new)
                    .extend(effects);
            }
        }
    }
    Storyboard { layers }
}

pub struct SpriteNodeOptions {
    pub additive: bool,
    pub rotation_mode: &'static str,
    pub origin: u32,
    pub position: Option<Channel3>,
    pub sprite_scale: Option<Channel<Vec<f64>>>,
    pub sprite_rotation: Option<Channel<f64>>,
    pub color: Option<Channel<Vec<f64>>>,
    pub opacity: Option<Channel<f64>>,
    pub children: Option<Vec<Value>>,
}

impl Default for SpriteNodeOptions {
    fn default() -> Self {
        SpriteNodeOptions {
            additive: false,
            rotation_mode: "unitx",
            origin: 4,
            position: None,
            sprite_scale: None,
            sprite_rotation: None,
            color: None,
            opacity: None,
            children: None,
        }
    }
}

pub fn make_sprite_node(path: &str, layer: &str, options: SpriteNodeOptions) -> Value {
    let mut node = serde_json::Map::new();
    node.insert("sprite".to_string(), json!(path));
    node.insert("origin".to_string(), json!(options.origin));
    node.insert("layer".to_string(), json!(layer));
    node.insert("additive".to_string(), json!(options.additive));
    node.insert("rotationMode".to_string(), json!(options.rotation_mode));
    node.insert("useDistanceFade".to_string(), json!(true));
    if let Some(position) = &options.position {
        node.insert("position".to_string(), json!(position_keys(position)));
    }
    if let Some(sprite_scale) = &options.sprite_scale {
        node.insert("spriteScale".to_string(), json!(vector2_keys(sprite_scale)));
    }
    if let Some(sprite_rotation) = &options.sprite_rotation {
        node.insert(
            "spriteRotation".to_string(),
            json!(scalar_keys(sprite_rotation)),
        );
    }
    if let Some(color) = &options.color {
        node.insert("color".to_string(), json!(color_keys(color)));
    }
    if let Some(opacity) = &options.opacity {
        node.insert("opacity".to_string(), json!(scalar_keys(opacity)));
    }
    if let Some(children) = &options.children {
        node.insert("children".to_string(), json!(children));
    }
    Value::Object(node)
}

pub fn bake_world(world: Value) -> SdkResult<Storyboard> {
    osb_sdk::helpers::scene3d::bake_world(world, json!({}))
}

pub fn camera_world(nodes: Vec<Value>, options: Value, camera: Value) -> Value {
    json!({
        "nodes": nodes,
        "camera": camera,
        "options": options,
    })
}

pub fn scene_options(
    start_time: f64,
    end_time: f64,
    time_step: f64,
    tolerance2d: f64,
    tolerance1d: f64,
) -> Value {
    json!({
        "startTime": start_time,
        "endTime": end_time,
        "timeStep": time_step,
        "adaptiveSampling": false,
        "tolerance2d": tolerance2d,
        "tolerance1d": tolerance1d,
        "decimals": 4,
        "multithreaded": true,
        "depthSort": false,
    })
}

/// The source effect's pitch/yaw/roll order maps to `[roll, yaw, pitch]` in
/// the scene node's `[x, y, z]` Euler channels.
pub fn set_rotation(
    channel: &mut Channel<Vec<f64>>,
    time: f64,
    command_duration: f64,
    pitch: f64,
    yaw: f64,
    roll: f64,
) {
    set_helper(
        channel,
        time,
        command_duration,
        vec![roll, yaw, pitch],
        0.0,
        false,
    );
}
