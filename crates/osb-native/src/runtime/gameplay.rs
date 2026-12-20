//! Gameplay layer-object creation: `Layer.createHitobjects`,
//! `Layer.createAutopilotCursor`, `Layer.createSpinner` and their `Layer2d`/
//! `Layer3d` forms. The actual sprite building lives in `osb-gameplay`; this
//! module resolves the shared options, materializes the used textures under
//! the mapset's output directory and transfers the sprites into the target
//! layer object.

use std::collections::HashMap;
use std::path::{Component, Path, PathBuf};

use osb_api::gameplay::{GameplayCreateOptions, GameplayCursorCreateOptions};
use osb_api::media::ReplayMode;
use osb_api::media_options::GameplayOptions as WireGameplayOptions;
use osb_gameplay::hitobjects::{
    append_blinds_overlay, append_flashlight_overlay, append_gameplay, append_replay_sprites,
    append_spinners,
};
use osb_gameplay::mods::apply_mods_to_beatmap;
use osb_gameplay::replay::{generate_auto_replay, parse_replay_with_offset};
use osb_gameplay::skin::Skin;
use osb_gameplay::types::mods::ActiveMods;
use osb_gameplay::types::options::{ElementToggles, GameplayOptions};
use osb_runtime::assets::TextureStore;
use osb_runtime::mapset::Beatmap as RuntimeBeatmap;
use osb_runtime::math::Vec2;
use osb_runtime::storyboarding::{LayerHandle as RuntimeLayerHandle, OsbLayer, Storyboard};

use super::*;

/// `Layer.createHitobjects` / `Layer2d.createHitobjects` / `Layer3d.createHitobjects`.
pub(crate) fn create_hitobjects(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let options: GameplayCreateOptions = match parse_options(value) {
        Ok(options) => options,
        Err(error) => return error_response(format!("createHitobjects: {error}")),
    };
    let sprites = match build_presentation(runtime, &options, Kind::Hitobjects) {
        Ok(sprites) => sprites,
        Err(error) => return error_response(format!("createHitobjects: {error}")),
    };
    store_presentation(runtime, value, options.name, sprites)
}

/// `Layer.createAutopilotCursor` / `Layer2d.createAutopilotCursor` / `Layer3d.createAutopilotCursor`.
pub(crate) fn create_autopilot_cursor(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let options: GameplayCursorCreateOptions = match parse_options(value) {
        Ok(options) => options,
        Err(error) => return error_response(format!("createAutopilotCursor: {error}")),
    };
    let base = GameplayCreateOptions {
        beatmap: options.beatmap.clone(),
        skin_path: options.skin_path.clone(),
        mods: options.mods.clone(),
        gameplay: options.gameplay.clone(),
        directory: options.directory.clone(),
        name: options.name.clone(),
    };
    let sprites = match build_cursor_presentation(runtime, &base, &options) {
        Ok(sprites) => sprites,
        Err(error) => return error_response(format!("createAutopilotCursor: {error}")),
    };
    store_presentation(runtime, value, options.name, sprites)
}

/// `Layer.createSpinner` / `Layer2d.createSpinner` / `Layer3d.createSpinner`.
pub(crate) fn create_spinner(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let options: GameplayCreateOptions = match parse_options(value) {
        Ok(options) => options,
        Err(error) => return error_response(format!("createSpinner: {error}")),
    };
    let sprites = match build_presentation(runtime, &options, Kind::Spinners) {
        Ok(sprites) => sprites,
        Err(error) => return error_response(format!("createSpinner: {error}")),
    };
    store_presentation(runtime, value, options.name, sprites)
}

#[derive(Clone, Copy)]
enum Kind {
    Hitobjects,
    Spinners,
}

fn parse_options<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn resolve_beatmap(
    runtime: &OsbTKRuntime,
    options: &GameplayCreateOptions,
) -> Result<RuntimeBeatmap, String> {
    if let Some(beatmap) = &options.beatmap {
        return Ok(beatmap.to_runtime());
    }
    runtime
        .context
        .beatmap()
        .cloned()
        .ok_or_else(|| "requires `beatmap` or an active beatmap".to_string())
}

fn resolve_mods(options: &GameplayCreateOptions) -> Result<ActiveMods, String> {
    match options.mods.as_deref() {
        Some(tokens) => ActiveMods::parse(tokens),
        None => Ok(ActiveMods::empty()),
    }
}

fn core_gameplay_options(
    runtime: &OsbTKRuntime,
    wire: Option<&WireGameplayOptions>,
    mods: ActiveMods,
) -> GameplayOptions {
    let wire = wire.cloned().unwrap_or_default();
    let elements = wire.elements;
    let toggle = |nested: bool, flat: bool| nested && flat;
    let toggles = ElementToggles {
        hitcircle: toggle(elements.hitcircle, wire.hitcircle),
        hitcircle_overlay: toggle(elements.hitcircle_overlay, wire.hitcircle_overlay),
        combo_numbers: toggle(elements.combo_numbers, wire.combo_numbers),
        approach_circle: toggle(elements.approach_circle, wire.approach_circle),
        slider_body: toggle(elements.slider_body, wire.slider_body),
        slider_ball: toggle(elements.slider_ball, wire.slider_ball),
        slider_ticks: toggle(elements.slider_ticks, wire.slider_ticks),
        slider_reverse_arrow: toggle(elements.slider_reverse_arrow, wire.slider_reverse_arrow),
        slider_follow_circle: toggle(elements.slider_follow_circle, wire.slider_follow_circle),
        spinner_background: toggle(elements.spinner_background, wire.spinner_background),
        spinner_circle: toggle(elements.spinner_circle, wire.spinner_circle),
        spinner_metre: toggle(elements.spinner_metre, wire.spinner_metre),
        cursor: toggle(elements.cursor, wire.cursor),
        cursor_trail: toggle(elements.cursor_trail, wire.cursor_trail),
    };
    let dim = wire
        .storyboard_dim
        .map(|value| if value > 1.0 { value / 100.0 } else { value })
        .unwrap_or(0.0)
        .clamp(0.0, 1.0);
    let resolution = Vec2::new(
        if runtime.context.resolution.x > 0.0 {
            runtime.context.resolution.x
        } else {
            640.0
        },
        if runtime.context.resolution.y > 0.0 {
            runtime.context.resolution.y
        } else {
            480.0
        },
    );
    GameplayOptions {
        layer: OsbLayer::Overlay,
        scale: if wire.scale > 0.0 { wire.scale } else { 1.0 },
        audio_offset: wire.audio_offset,
        elements: toggles,
        storyboard_dim: dim,
        resolution,
        mods,
    }
}

fn build_presentation(
    runtime: &OsbTKRuntime,
    options: &GameplayCreateOptions,
    kind: Kind,
) -> Result<Vec<osb_runtime::storyboarding::OsbSprite>, String> {
    let mut beatmap = resolve_beatmap(runtime, options)?;
    let mods = resolve_mods(options)?;
    apply_mods_to_beatmap(&mut beatmap, &mods);
    let gameplay_options = core_gameplay_options(runtime, options.gameplay.as_ref(), mods.clone());
    let mut skin = Skin::load_or_default(options.skin_path.as_deref())?;
    let mut storyboard = Storyboard::new();
    let mut textures = TextureStore::new();
    if !mods.cinema() {
        match kind {
            Kind::Hitobjects => {
                append_gameplay(
                    &mut storyboard,
                    &mut textures,
                    &beatmap,
                    &mut skin,
                    &gameplay_options,
                );
                append_blinds_overlay(&mut storyboard, &mut textures, &gameplay_options);
            }
            Kind::Spinners => {
                append_spinners(
                    &mut storyboard,
                    &mut textures,
                    &beatmap,
                    &mut skin,
                    &gameplay_options,
                );
            }
        }
    }
    finish_presentation(runtime, options, &mods, &textures, storyboard)
}

fn build_cursor_presentation(
    runtime: &OsbTKRuntime,
    options: &GameplayCreateOptions,
    cursor: &GameplayCursorCreateOptions,
) -> Result<Vec<osb_runtime::storyboarding::OsbSprite>, String> {
    let mut beatmap = resolve_beatmap(runtime, options)?;
    let mods = resolve_mods(options)?;
    apply_mods_to_beatmap(&mut beatmap, &mods);
    let gameplay_options = core_gameplay_options(runtime, options.gameplay.as_ref(), mods.clone());
    let mut skin = Skin::load_or_default(options.skin_path.as_deref())?;
    let mut storyboard = Storyboard::new();
    let mut textures = TextureStore::new();
    let replay = load_cursor_replay(&beatmap, &mods, cursor)?;
    if !mods.cinema() {
        if let Some(replay) = replay.as_ref() {
            append_replay_sprites(
                &mut storyboard,
                &mut textures,
                &mut skin,
                &gameplay_options,
                replay,
            );
            append_flashlight_overlay(&mut storyboard, &mut textures, &gameplay_options, replay);
        }
    }
    finish_presentation(runtime, options, &mods, &textures, storyboard)
}

fn load_cursor_replay(
    beatmap: &RuntimeBeatmap,
    mods: &ActiveMods,
    options: &GameplayCursorCreateOptions,
) -> Result<Option<osb_gameplay::types::replay::Replay>, String> {
    if let Some(path) = options
        .replay_path
        .as_deref()
        .map(str::trim)
        .filter(|path| !path.is_empty())
    {
        let bytes = osb_core::io::read(path).map_err(|error| format!("replay: {error}"))?;
        let offset = if beatmap.format_version < 5 {
            24.0
        } else {
            0.0
        };
        return Ok(Some(parse_replay_with_offset(&bytes, offset)?));
    }
    let mode = options.replay_mode.unwrap_or(ReplayMode::Auto);
    let wants = mode != ReplayMode::None || mods.autoplay() || mods.autopilot() || mods.relax();
    if !wants {
        return Ok(None);
    }
    let delayed = mode == ReplayMode::Autopilot || mods.autopilot();
    Ok(Some(generate_auto_replay(beatmap, mods, delayed)))
}

fn finish_presentation(
    runtime: &OsbTKRuntime,
    options: &GameplayCreateOptions,
    mods: &ActiveMods,
    textures: &TextureStore,
    mut storyboard: Storyboard,
) -> Result<Vec<osb_runtime::storyboarding::OsbSprite>, String> {
    let rate = mods.rate();
    if (rate - 1.0).abs() > 1e-12 {
        storyboard.scale_time(1.0 / rate);
    }
    let mut sprites = storyboard.layer(OsbLayer::Overlay).take_sprites();
    let mapset = runtime.context.mapset_path();
    let directory = validate_relative(&options.directory)?;
    let paths = materialize_textures(textures, &mapset, &directory)?;
    for sprite in &mut sprites {
        if let Some(mapped) = paths.get(&sprite.texture_path.replace('\\', "/").to_lowercase()) {
            sprite.texture_path = mapped.clone();
        }
    }
    Ok(sprites)
}

fn validate_relative(value: &str) -> Result<String, String> {
    let trimmed = value.trim().replace('\\', "/");
    let trimmed = trimmed.trim_matches('/');
    if trimmed.is_empty() {
        return Ok(String::new());
    }
    for component in Path::new(trimmed).components() {
        match component {
            Component::Normal(part) => {
                let _ = part;
            }
            _ => return Err(format!("directory `{value}` must stay inside the mapset")),
        }
    }
    Ok(trimmed.replace('\\', "/"))
}

fn materialize_textures(
    textures: &TextureStore,
    mapset: &str,
    directory: &str,
) -> Result<HashMap<String, String>, String> {
    let mut paths = HashMap::new();
    for (key, texture) in textures.entries() {
        let (folder, rest) = if let Some(rest) = key.strip_prefix("@skin/") {
            ("skin", rest)
        } else if let Some(rest) = key.strip_prefix("@osb/") {
            ("osb", rest)
        } else {
            ("misc", key.trim_start_matches('@'))
        };
        let relative = if directory.is_empty() {
            format!("{folder}/{rest}")
        } else {
            format!("{directory}/{folder}/{rest}")
        };
        let relative = validate_relative(&relative)?;
        let target = if mapset.is_empty() {
            PathBuf::from(&relative)
        } else {
            Path::new(mapset).join(&relative)
        };
        if let Some(parent) = target.parent() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
        let bytes = texture.to_png_bytes()?;
        osb_core::io::write(&target, &bytes).map_err(|error| error.to_string())?;
        paths.insert(key.to_string(), relative);
    }
    Ok(paths)
}

fn store_presentation(
    runtime: &mut OsbTKRuntime,
    value: &Value,
    name: Option<String>,
    sprites: Vec<osb_runtime::storyboarding::OsbSprite>,
) -> String {
    let op = value.get("op").and_then(Value::as_str).unwrap_or_default();
    if op.starts_with("Layer2d.") || op.starts_with("Layer3d.") {
        return store_axis_object(runtime, value, name, sprites, op.starts_with("Layer2d."));
    }
    let handle = match plain_layer_handle(value) {
        Ok(handle) => handle,
        Err(error) => return error_response(error),
    };
    if runtime
        .storyboard
        .layer_by_handle(RuntimeLayerHandle(handle))
        .is_none()
    {
        return error_response(format!("unknown layer handle {handle}"));
    }
    let group = runtime.storyboard.create_group(RuntimeLayerHandle(handle));
    {
        let layer = runtime.storyboard.group_mut(group);
        for sprite in sprites {
            layer.add_sprite(sprite);
        }
    }
    to_json(&LayerHandle { layer: group.0 })
}

fn plain_layer_handle(value: &Value) -> Result<usize, String> {
    value
        .get("layer")
        .and_then(Value::as_u64)
        .or_else(|| value.get("layerHandle").and_then(Value::as_u64))
        .map(|value| value as usize)
        .ok_or_else(|| "requires a numeric `layer` or `layerHandle`".to_string())
}

fn store_axis_object(
    runtime: &mut OsbTKRuntime,
    value: &Value,
    name: Option<String>,
    sprites: Vec<osb_runtime::storyboarding::OsbSprite>,
    two_d: bool,
) -> String {
    let (handle, osb_layer) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(error),
    };
    if two_d {
        let children = sprites
            .iter()
            .map(|sprite| {
                let wire = osb_api::storyboard::StoryboardSprite::from(sprite);
                osb_api::sprite_to_node2d(&wire)
            })
            .collect();
        let mut node = osb_api::Node2d {
            name,
            layer: Some(osb_layer),
            children,
            ..Default::default()
        };
        node.reindex_children();
        to_json(&crate::runtime::layer_objects::store_layer_object2d(
            runtime, handle, node,
        ))
    } else {
        let children = sprites
            .iter()
            .map(|sprite| {
                let wire = osb_api::storyboard::StoryboardSprite::from(sprite);
                osb_api::sprite_to_node3d(&wire)
            })
            .collect();
        let mut node = osb_api::Node3d {
            kind: Some(osb_api::Node3dKind::Group),
            name,
            layer: Some(osb_layer),
            children_inherit_layer: Some(true),
            children,
            ..Default::default()
        };
        node.reindex_children();
        to_json(&crate::runtime::layer_objects::store_layer_object3d(
            runtime, handle, node,
        ))
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    const OSU: &str = "osu file format v14\n\n[General]\nAudioFilename: song.wav\n\n[Difficulty]\nApproachRate: 8\nCircleSize: 4\nOverallDifficulty: 7\n\n[TimingPoints]\n0,500,4,1,0,80,1,0\n\n[HitObjects]\n128,96,500,1,0,0:0:0:0:\n256,192,1000,2,0,L|356:192,1,200,0:0:0:0:\n256,192,2000,8,0,3000,0:0:0:0:\n";

    fn run(runtime: &mut OsbTKRuntime, request: Value) -> Value {
        serde_json::from_str(&runtime_exec(runtime, &request.to_string())).unwrap()
    }

    fn beatmap() -> Value {
        let parsed = osb_runtime::mapset::parse_osu(OSU).unwrap();
        serde_json::to_value(osb_api::Beatmap::from(&parsed)).unwrap()
    }

    fn test_runtime(name: &str) -> (OsbTKRuntime, PathBuf) {
        let mapset = std::env::temp_dir().join(format!(
            "osbtk-gameplay-{name}-{}-{}",
            std::process::id(),
            std::time::SystemTime::now()
                .duration_since(std::time::UNIX_EPOCH)
                .unwrap()
                .as_nanos()
        ));
        std::fs::create_dir_all(&mapset).unwrap();
        let mut runtime = OsbTKRuntime::new(640.0, 480.0);
        runtime
            .context
            .set_asset_root(mapset.to_string_lossy().to_string());
        (runtime, mapset)
    }

    fn group_textures(runtime: &mut OsbTKRuntime, layer: u64) -> Vec<String> {
        let listed = run(
            runtime,
            serde_json::json!({ "op": "Group.sprites", "layer": layer }),
        );
        listed["sprites"]
            .as_array()
            .unwrap()
            .iter()
            .map(|sprite| sprite["texturePath"].as_str().unwrap_or("").to_string())
            .collect()
    }

    #[test]
    fn creates_gameplay_hitobjects_spinners_and_cursor_as_layer_groups() {
        let (mut runtime, mapset) = test_runtime("layer");
        let layer = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer", "name": "Foreground" }),
        );
        let group = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createGameplayHitobjects",
                "layer": layer["layer"],
                "beatmap": beatmap(),
                "mods": ["HD"],
                "gameplay": { "elements": { "approachCircle": false } }
            }),
        );
        assert!(group.get("error").is_none(), "{group}");
        let sprites = group_textures(&mut runtime, group["layer"].as_u64().unwrap());
        assert!(!sprites.is_empty());
        assert!(sprites
            .iter()
            .all(|path| path.starts_with("sb/gameplay/skin/")
                || path.starts_with("sb/gameplay/osb/")));
        assert!(sprites.iter().any(|path| path.contains("spinner-glow")));
        assert!(!sprites
            .iter()
            .any(|path| path.ends_with("/approachcircle.png")));
        for path in &sprites {
            assert!(mapset.join(path).is_file(), "missing materialized {path}");
        }
        let first = run(
            &mut runtime,
            serde_json::json!({
                "op": "Group.getSprite", "layer": group["layer"], "index": 0
            }),
        );
        let commands = run(
            &mut runtime,
            serde_json::json!({
                "op": "Sprite.commands", "layer": first["layer"], "sprite": first["sprite"]
            }),
        );
        assert!(!commands["commands"].as_array().unwrap().is_empty());

        let spinners = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createGameplaySpinners",
                "layer": layer["layer"],
                "beatmap": beatmap(),
                "directory": "sb/spinners"
            }),
        );
        let paths = group_textures(&mut runtime, spinners["layer"].as_u64().unwrap());
        assert!(!paths.is_empty());
        assert!(paths
            .iter()
            .all(|path| path.starts_with("sb/spinners/skin/")
                || path.starts_with("sb/spinners/osb/")));
        assert!(paths.iter().any(|path| path.contains("spinner-")));
        assert!(!paths.iter().any(|path| path.contains("hitcircle")));
        for path in &paths {
            assert!(mapset.join(path).is_file(), "missing materialized {path}");
        }

        let overlay = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer", "name": "Overlay" }),
        );
        let cursor = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer.createGameplayCursor",
                "layer": overlay["layer"],
                "beatmap": beatmap(),
                "mods": ["AP", "FL"],
                "replayMode": "autopilot",
                "directory": "sb/cursor"
            }),
        );
        assert!(cursor.get("error").is_none(), "{cursor}");
        let cursor_paths = group_textures(&mut runtime, cursor["layer"].as_u64().unwrap());
        assert!(cursor_paths
            .iter()
            .any(|path| path.ends_with("/cursor.png")));
        assert!(cursor_paths
            .iter()
            .any(|path| path.contains("/flashlight.png")));
        for path in &cursor_paths {
            assert!(mapset.join(path).is_file(), "missing materialized {path}");
        }
        let _ = std::fs::remove_dir_all(mapset);
    }

    #[test]
    fn creates_gameplay_objects_on_layer2d_and_layer3d() {
        let (mut runtime, mapset) = test_runtime("axis");
        let layer2d = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer2d", "name": "Foreground" }),
        );
        let hitobjects = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createGameplayHitobjects2d",
                "layer": layer2d,
                "beatmap": beatmap(),
                "mods": ["HR"],
                "name": "hitobjects",
                "gameplay": { "scale": 0.5 }
            }),
        );
        assert!(hitobjects.get("error").is_none(), "{hitobjects}");
        assert_eq!(hitobjects["name"], "hitobjects");
        let children = hitobjects["children"].as_array().unwrap();
        assert!(!children.is_empty());
        let first_path = children[0]["sprite"]["texturePath"].as_str().unwrap();
        assert!(first_path.starts_with("sb/gameplay/skin/"), "{first_path}");
        assert!(mapset.join(first_path).is_file());

        let spinners = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createGameplaySpinners2d",
                "layer": layer2d,
                "beatmap": beatmap(),
                "directory": "sb/spinners2d"
            }),
        );
        assert!(spinners["children"]
            .as_array()
            .is_some_and(|c| !c.is_empty()));

        let cursor = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer2d.createGameplayCursor2d",
                "layer": layer2d,
                "beatmap": beatmap(),
                "replayMode": "auto",
                "directory": "sb/cursor2d"
            }),
        );
        assert!(cursor["children"].as_array().is_some_and(|c| c.len() >= 2));

        let layer3d = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.getLayer3d", "name": "Overlay" }),
        );
        let objects3d = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer3d.createGameplayHitobjects3d",
                "layer": layer3d,
                "beatmap": beatmap(),
                "mods": ["DT"],
                "directory": "sb/gameplay3d"
            }),
        );
        assert!(objects3d.get("error").is_none(), "{objects3d}");
        assert!(objects3d["children"]
            .as_array()
            .is_some_and(|children| !children.is_empty()));
        let spinners3d = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer3d.createGameplaySpinners3d",
                "layer": layer3d,
                "beatmap": beatmap(),
                "directory": "sb/spinners3d"
            }),
        );
        assert!(spinners3d["children"]
            .as_array()
            .is_some_and(|children| !children.is_empty()));
        let cursor3d = run(
            &mut runtime,
            serde_json::json!({
                "op": "Layer3d.createGameplayCursor3d",
                "layer": layer3d,
                "beatmap": beatmap(),
                "mods": ["FL"],
                "replayMode": "autopilot",
                "directory": "sb/cursor3d"
            }),
        );
        assert!(cursor3d["children"]
            .as_array()
            .is_some_and(|children| !children.is_empty()));
        let storyboard = run(
            &mut runtime,
            serde_json::json!({ "op": "Generator.storyboard" }),
        );
        let sprites: Vec<&Value> = storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .flat_map(|layer| layer["sprites"].as_array().unwrap())
            .collect();
        assert!(sprites.iter().any(|sprite| {
            sprite["texturePath"]
                .as_str()
                .is_some_and(|path| path.starts_with("sb/gameplay/skin/"))
        }));
        assert!(sprites.iter().any(|sprite| {
            sprite["texturePath"]
                .as_str()
                .is_some_and(|path| path.contains("/flashlight.png"))
        }));
        let _ = std::fs::remove_dir_all(mapset);
    }
}
