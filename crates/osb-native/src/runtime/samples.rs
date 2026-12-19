#[allow(unused_imports)]
use super::*;

pub(super) fn create_sample(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(target) = layer_target(value) else {
        return error_json("Layer.createSample requires `layer` or `layerHandle`");
    };
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Layer.createSample requires `path`");
    };
    let volume = value.get("volume").and_then(Value::as_f64).unwrap_or(100.0);
    let time = scalar(value, "time");
    let handle = match target {
        LayerTarget::Handle(id) => {
            runtime
                .storyboard
                .create_sample(RuntimeLayerHandle(id), path.to_string(), time, volume)
        }
        LayerTarget::Name(name) => {
            runtime
                .storyboard
                .create_sample(name, path.to_string(), time, volume)
        }
    };
    to_json(&SampleHandle {
        layer: handle.layer,
        sample: handle.sample,
    })
}

pub(super) fn layer_sprites(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.sprites requires `layer`");
    };
    let sprites: Vec<SpriteInfo> = runtime
        .storyboard
        .group(handle)
        .sprites()
        .iter()
        .enumerate()
        .map(|(index, sprite)| sprite_info_value(handle.0, index, sprite))
        .collect();
    to_json(&SpritesResult { sprites })
}

/// `Layer.getSprite` / `Layer.getAnimation`: the `index`-th sprite (or
/// animation) on a layer or group.
pub(super) fn layer_get_sprite(runtime: &OsbTKRuntime, value: &Value, animation: bool) -> String {
    let op = other_op_name(value);
    let Some(handle) = layer_of(value) else {
        return error_json(&format!("{op} requires `layer`"));
    };
    let index = value.get("index").and_then(Value::as_u64).unwrap_or(0) as usize;
    let found = runtime
        .storyboard
        .group(handle)
        .sprites()
        .iter()
        .enumerate()
        .filter(|(_, sprite)| sprite.animation.is_some() == animation)
        .nth(index)
        .map(|(sprite, _)| sprite);
    match found {
        Some(sprite) => to_json(&Handle {
            layer: handle.0,
            sprite,
        }),
        None => error_json(&format!(
            "{op}: no {} at index {index}",
            if animation { "animation" } else { "sprite" }
        )),
    }
}

/// `Layer.getSample`: the `index`-th sample on a layer or group.
pub(super) fn layer_get_sample(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("getSample requires `layer`");
    };
    let index = value.get("index").and_then(Value::as_u64).unwrap_or(0) as usize;
    if index >= runtime.storyboard.group(handle).samples().len() {
        return error_json(&format!("getSample: no sample at index {index}"));
    }
    to_json(&SampleHandle {
        layer: handle.0,
        sample: index,
    })
}

pub(super) fn layer_samples(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = layer_of(value) else {
        return error_json("Layer.samples requires `layer`");
    };
    let samples: Vec<SampleInfo> = runtime
        .storyboard
        .group(handle)
        .samples()
        .iter()
        .enumerate()
        .map(|(index, sample)| SampleInfo {
            layer: handle.0,
            sample: index,
            active_spans: spans::effective(&sample.active_spans, sample.time, sample.time),
            base: osb_api::StoryboardSample {
                path: sample.path.clone(),
                time: sample.time,
                volume: sample.volume,
                exclude: sample.exclude,
            },
        })
        .collect();
    to_json(&SamplesResult { samples })
}

pub(super) fn sample_handle(value: &Value) -> Option<osb_runtime::storyboarding::SampleHandle> {
    Some(osb_runtime::storyboarding::SampleHandle {
        layer: value.get("layer")?.as_u64()? as usize,
        sample: value.get("sample")?.as_u64()? as usize,
    })
}

pub(super) fn sample_info(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = sample_handle(value) else {
        return error_json("Sample.info requires `layer`/`sample`");
    };
    let Some(sample) = runtime.storyboard.sample(handle) else {
        return error_json("Sample.info: unknown sample handle");
    };
    to_json(&SampleInfo {
        layer: handle.layer,
        sample: handle.sample,
        active_spans: spans::effective(&sample.active_spans, sample.time, sample.time),
        base: osb_api::StoryboardSample {
            path: sample.path.clone(),
            time: sample.time,
            volume: sample.volume,
            exclude: sample.exclude,
        },
    })
}

pub(super) fn sample_set_exclude(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(handle) = sample_handle(value) else {
        return error_json("Sample.setExclude requires `layer`/`sample`");
    };
    let Some(exclude) = value.get("exclude").and_then(Value::as_bool) else {
        return error_json("Sample.setExclude requires `exclude`");
    };
    let Some(sample) = runtime.storyboard.sample_mut(handle) else {
        return error_json("Sample.setExclude: unknown sample handle");
    };
    sample.exclude = exclude;
    to_json(&OkResult { ok: true })
}

pub(super) fn sprite_write_osb(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SpriteWriteOsbRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = handle(value) else {
        return error_json("Sprite.writeOsb requires `layer`/`sprite`");
    };
    let sprite = runtime.storyboard.resolve_sprite(handle);
    let layer = runtime
        .storyboard
        .group(RuntimeLayerHandle(handle.layer))
        .osb_layer()
        .name();
    let settings = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    to_json(&StringResult {
        value: osb_runtime::optimize::export_sprite_osb(layer, &sprite, &settings),
    })
}

pub(super) fn sample_write_osb(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SampleWriteOsbRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let Some(handle) = sample_handle(value) else {
        return error_json("Sample.writeOsb requires `layer`/`sample`");
    };
    let Some(sample) = runtime.storyboard.sample(handle) else {
        return error_json("Sample.writeOsb: unknown sample handle");
    };
    let layer = runtime
        .storyboard
        .group(RuntimeLayerHandle(handle.layer))
        .osb_layer()
        .name();
    let settings = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    to_json(&StringResult {
        value: osb_runtime::optimize::export_sample_osb(layer, sample, &settings),
    })
}
