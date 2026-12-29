#[allow(unused_imports)]
use super::*;

pub(super) fn generator_create_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    if let Some(parent) = value
        .get("parent")
        .and_then(|parent| parent.get("layer"))
        .and_then(Value::as_u64)
    {
        let handle = runtime
            .storyboard
            .create_group(RuntimeLayerHandle(parent as usize));
        return to_json(&LayerHandle { layer: handle.0 });
    }
    let request: osb_api::LayerHandleRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let parent = match lookup_layer(runtime, &request) {
        Ok(handle) => handle,
        Err(error) => return error_response(error),
    };
    let handle = runtime.storyboard.create_group(RuntimeLayerHandle(parent));
    to_json(&LayerHandle { layer: handle.0 })
}

pub(super) fn create_group(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(parent) = layer_of(value) else {
        return error_json("Layer.createGroup requires `layer`");
    };
    let handle = runtime.storyboard.create_group(parent);
    to_json(&LayerHandle { layer: handle.0 })
}

/// Render a text's units into `<mapset>/<directory>` and place them relative to
/// `anchor`: each unit's mapset-relative texture and its offset in pixels.
pub(super) fn place_text_units(
    runtime: &OsbTKRuntime,
    text: &str,
    unit: osb_api::TextUnit,
    style: &osb_api::TextStyle,
    directory: &str,
    anchor: OsbOrigin,
) -> Result<Vec<crate::scene_ops::TextUnitPlacement>, String> {
    let directory = directory.trim_matches(['/', '\\']).replace('\\', "/");
    let mapset = runtime.context.mapset_path();
    let absolute = if mapset.is_empty() {
        std::path::PathBuf::from(&directory)
    } else {
        std::path::Path::new(&mapset).join(&directory)
    };
    let units = osb_api::TextUnitsRequest {
        text: text.to_string(),
        directory: absolute.to_string_lossy().to_string(),
        unit,
        style: style.clone(),
        prefix: "text-".to_string(),
        cache: true,
        cleanup: false,
    };
    let rendered = osb_image_gen::text::render_units(&units).map_err(|error| error.to_string())?;
    let (width, height) = (rendered.metrics.width, rendered.metrics.height);
    let (ax, ay) = match anchor {
        OsbOrigin::TopLeft => (0.0, 0.0),
        OsbOrigin::TopCentre => (width / 2.0, 0.0),
        OsbOrigin::TopRight => (width, 0.0),
        OsbOrigin::CentreLeft => (0.0, height / 2.0),
        OsbOrigin::Centre => (width / 2.0, height / 2.0),
        OsbOrigin::CentreRight => (width, height / 2.0),
        OsbOrigin::BottomLeft => (0.0, height),
        OsbOrigin::BottomCentre => (width / 2.0, height),
        OsbOrigin::BottomRight => (width, height),
    };
    Ok(rendered
        .units
        .into_iter()
        .map(|unit| {
            let file = std::path::Path::new(&unit.path)
                .file_name()
                .map(|name| name.to_string_lossy().to_string())
                .unwrap_or_default();
            crate::scene_ops::TextUnitPlacement {
                path: if directory.is_empty() {
                    file
                } else {
                    format!("{directory}/{file}")
                },
                offset: (unit.center.x - ax, unit.center.y - ay),
            }
        })
        .collect())
}

/// `Layer.createText` / `Group.createText`: render the text's units into the
/// mapset and place one centred sprite per unit inside a new group.
pub(super) fn create_text(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::LayerTextCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let units = match place_text_units(
        runtime,
        &request.text,
        request.unit,
        &request.style,
        &request.directory,
        request.anchor,
    ) {
        Ok(units) => units,
        Err(error) => return error_response(format!("createText: {error}")),
    };
    let group = runtime
        .storyboard
        .create_group(RuntimeLayerHandle(request.layer));
    if let Some(transform) = runtime.storyboard.group_mut(group).transform_mut() {
        transform.initial_position = Vec2::new(request.position.x, request.position.y);
    }
    for unit in units {
        let offset = Vec2::new(unit.offset.0, unit.offset.1);
        runtime
            .storyboard
            .create_sprite_at(group, unit.path, OsbOrigin::Centre, offset);
    }
    // The units are the group's sprites, in reading order (`Group.getSprite(index)`).
    to_json(&LayerHandle { layer: group.0 })
}

/// `Layer2d.createText` / `Layer3d.createText`: render the text's units and create a
/// node on the layer holding one sprite child per unit (`getChild(index)`).
pub(super) fn layer_create_text(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let op = other_op_name(value);
    let (handle, osb_layer) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(format!("{op}: {error}")),
    };
    if op == "Layer2d.createText" {
        let request: osb_api::Layer2dTextCreateRequest = match parse_runtime(value) {
            Ok(request) => request,
            Err(error) => return error_response(error),
        };
        let units = match place_text_units(
            runtime,
            &request.text,
            request.unit,
            &request.style,
            &request.directory,
            request.anchor,
        ) {
            Ok(units) => units,
            Err(error) => return error_response(format!("{op}: {error}")),
        };
        let mut node = crate::scene_ops::text_node2d(
            request.name,
            (request.position.x, request.position.y),
            &units,
        );
        node.layer = Some(osb_layer);
        to_json(&layer_objects::store_layer_object2d(runtime, handle, node))
    } else {
        let request: osb_api::Layer3dTextCreateRequest = match parse_runtime(value) {
            Ok(request) => request,
            Err(error) => return error_response(error),
        };
        let units = match place_text_units(
            runtime,
            &request.text,
            request.unit,
            &request.style,
            &request.directory,
            request.anchor,
        ) {
            Ok(units) => units,
            Err(error) => return error_response(format!("{op}: {error}")),
        };
        let mut node = crate::scene_ops::text_node3d(
            request.name,
            [request.position.x, request.position.y, request.position.z],
            &units,
        );
        node.layer = Some(osb_layer);
        to_json(&layer_objects::store_layer_object3d(runtime, handle, node))
    }
}

/// `Sprite.switchTexture`: hard-cut the sprite over to a new sprite with another texture.
pub(super) fn switch_texture(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::request::SpriteSwitchTextureRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let handle = SpriteHandle {
        layer: request.layer,
        sprite: request.sprite,
    };
    let next = runtime.storyboard.sprite_mut(handle).switch_texture(
        request.time,
        request.overlap,
        request.texture_path,
    );
    let layer = runtime
        .storyboard
        .group_mut(RuntimeLayerHandle(request.layer));
    let sprite = layer.sprites().len();
    layer.add_sprite(next);
    to_json(&osb_api::Handle {
        layer: request.layer,
        sprite,
    })
}

pub(super) fn group_reverse_depth(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.reverseDepth requires `layer`");
    };
    let flag = value.get("value").and_then(Value::as_bool).unwrap_or(false);
    runtime.storyboard.group_mut(handle).set_reverse_depth(flag);
    to_json(&OkResult { ok: true })
}

pub(super) fn group_add_index(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.addIndex requires `layer`");
    };
    runtime
        .storyboard
        .group_mut(handle)
        .add_index(scalar(value, "index"));
    to_json(&OkResult { ok: true })
}

pub(super) fn group_indexes(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.indexes requires `layer`");
    };
    let group = runtime.storyboard.group(handle);
    to_json(&GroupIndexesResult {
        indexes: group.indexes().to_vec(),
        lowest: group.lowest_index(),
        highest: group.highest_index(),
    })
}

pub(super) fn group_change_position(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.changePosition requires `layer`");
    };
    runtime.storyboard.change_position(handle, osb_layer(value));
    to_json(&OkResult { ok: true })
}

pub(super) fn group_move_to_top(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.moveToTop requires `layer`");
    };
    runtime.storyboard.move_to_top(handle);
    to_json(&OkResult { ok: true })
}

pub(super) fn group_move_to_bottom(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.moveToBottom requires `layer`");
    };
    runtime.storyboard.move_to_bottom(handle);
    to_json(&OkResult { ok: true })
}

pub(super) fn group_flush(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.flush requires `layer`");
    };
    let removed = runtime.storyboard.flush(handle);
    to_json(&GroupFlushResult { removed })
}

pub(super) fn group_discard(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.discard requires `layer`");
    };
    let layer_count = runtime.storyboard.discard(handle);
    to_json(&GroupDiscardResult { layer_count })
}

pub(super) fn group_discard_sprite(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = handle(value) else {
        return error_json("Layer.discardSprite requires `layer`/`sprite`");
    };
    let value = runtime.storyboard.discard_sprite(handle);
    to_json(&BoolResult { value })
}
