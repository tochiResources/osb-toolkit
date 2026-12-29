#[allow(unused_imports)]
use super::*;

pub(super) fn get_fft(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let magnitudes = value
        .get("magnitudes")
        .and_then(Value::as_u64)
        .unwrap_or(64) as usize;
    let timing = scalar(value, "time");
    let easing = easing(value);
    let cutoff = value.get("cutoff").and_then(Value::as_f64).unwrap_or(0.0);
    let path = value.get("path").and_then(Value::as_str);
    let frequency_cutoff = value.get("frequencyCutoff").and_then(Value::as_f64);
    let split_channels = value.get("splitChannels").and_then(Value::as_bool);
    let stretch = value.get("stretch").and_then(Value::as_f64);
    let floating_point_values = value
        .get("floatingPointValues")
        .and_then(Value::as_u64)
        .map(|count| count as usize);
    let length_multiplier = value
        .get("lengthMultiplier")
        .and_then(Value::as_u64)
        .map(|count| count as usize);
    let advanced = path.is_some()
        || frequency_cutoff.is_some()
        || split_channels.is_some()
        || stretch.is_some()
        || floating_point_values.is_some()
        || length_multiplier.is_some();
    let magnitudes = if advanced {
        runtime.context.get_fft_advanced(
            timing,
            magnitudes as f64,
            path,
            easing,
            frequency_cutoff.unwrap_or(0.0),
            split_channels.unwrap_or(false),
            stretch.unwrap_or(1.0),
            floating_point_values.unwrap_or(1024),
            length_multiplier.unwrap_or(10),
        )
    } else {
        runtime
            .context
            .get_fft(timing, magnitudes as f64, path, easing, cutoff)
    };
    to_json(&FftResult { magnitudes })
}

pub(super) fn get_fft_frequency(runtime: &OsbTKRuntime, value: &Value) -> String {
    let path = value.get("path").and_then(Value::as_str);
    let custom = value
        .get("customFrequency")
        .and_then(Value::as_f64)
        .unwrap_or(0.0);
    to_json(&ScalarResult {
        value: runtime.context.fft_frequency(path, custom),
    })
}

pub(super) fn generator_load_audio(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.loadAudio requires `path`");
    };
    match osb_runtime::audio::AudioBuffer::from_wav_file(path) {
        Ok(audio) => {
            let duration = audio.duration() * 1000.0;
            runtime.context.set_audio(audio);
            to_json(&AudioDurationResult {
                audio_duration: duration,
            })
        }
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn generator_random_int(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let min = value.get("min").and_then(Value::as_i64).unwrap_or(0);
    let max = value.get("max").and_then(Value::as_i64).unwrap_or(0);
    to_json(&IntResult {
        value: runtime.context.random_int(min, max),
    })
}

pub(super) fn generator_seed(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(seed) = value.get("seed").and_then(Value::as_i64) else {
        return error_json("Generator.seed requires `seed`");
    };
    runtime.context.seed(seed as u64);
    to_json(&SeedResult { seed })
}

pub(super) fn generator_random_seed(runtime: &OsbTKRuntime) -> String {
    to_json(&SeedResult {
        seed: runtime.context.current_seed() as i64,
    })
}

pub(super) fn context_info(runtime: &OsbTKRuntime) -> GeneratorContextInfo {
    let mapset_path = runtime.context.mapset_path();
    GeneratorContextInfo {
        name: runtime.context.script_name().to_string(),
        base_name: runtime.context.base_name().to_string(),
        project_path: runtime.context.project_path(),
        asset_path: mapset_path.clone(),
        mapset_path,
        storyboard_folder: runtime.context.storyboard_folder().to_string(),
        multithreaded: runtime.context.is_multithreaded(),
        random_seed: runtime.context.current_seed() as i64,
        audio_duration: runtime.context.audio_duration(),
        audio_sample_rate: runtime.context.audio_sample_rate(),
        dependencies: runtime.context.dependencies().to_vec(),
        log: runtime.context.log().to_string(),
    }
}

pub(super) fn generator_context_info(runtime: &OsbTKRuntime) -> String {
    to_json(&context_info(runtime))
}

pub(super) fn generator_configure_context(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::GeneratorContextRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    if let Some(project_path) = request.project_path {
        runtime.context.set_project_root(project_path);
    }
    if let Some(mapset_path) = request.mapset_path {
        runtime.context.set_asset_root(mapset_path);
    }
    if let Some(folder) = request.storyboard_folder {
        runtime.context.set_storyboard_folder(folder);
    }
    if let Some(name) = request.name {
        runtime
            .context
            .set_script_info(name, request.base_name.clone().unwrap_or_default());
    } else if let Some(base_name) = request.base_name {
        let name = runtime.context.script_name().to_string();
        runtime.context.set_script_info(name, base_name);
    }
    if let Some(multithreaded) = request.multithreaded {
        runtime.context.set_multithreaded(multithreaded);
    }
    if let Some(seed) = request.random_seed {
        runtime.context.seed(seed as u64);
    }
    if request.width.is_some() || request.height.is_some() {
        let width = request.width.unwrap_or(runtime.context.resolution.x) as f32;
        let height = request.height.unwrap_or(runtime.context.resolution.y) as f32;
        runtime.context.set_resolution(width, height);
    }
    to_json(&context_info(runtime))
}

pub(super) fn generator_add_dependency(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.addDependency requires `path`");
    };
    runtime.context.add_dependency(path);
    to_json(&OkResult { ok: true })
}

pub(super) fn generator_is_watched(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.isWatched requires `path`");
    };
    to_json(&BoolResult {
        value: runtime.context.is_watched(path),
    })
}

pub(super) fn generator_log(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(message) = value.get("text").and_then(Value::as_str) else {
        return error_json("Generator.log requires `text`");
    };
    runtime.context.append_log(message);
    to_json(&OkResult { ok: true })
}

pub(super) fn generator_set_log(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(message) = value.get("text").and_then(Value::as_str) else {
        return error_json("Generator.setLog requires `text`");
    };
    runtime.context.set_log(message);
    to_json(&OkResult { ok: true })
}

pub(super) fn generator_log_text(runtime: &OsbTKRuntime) -> String {
    to_json(&StringResult {
        value: runtime.context.log().to_string(),
    })
}

pub(super) fn generator_bitmap(runtime: &OsbTKRuntime, value: &Value, source: &str) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator bitmap lookup requires `path`");
    };
    let bitmap = match source {
        "mapset" => runtime.context.get_mapset_bitmap(path),
        "project" => runtime.context.get_project_bitmap(path),
        _ => runtime.context.get_bitmap(path),
    };
    to_json(&BitmapInfo {
        width: bitmap.width,
        height: bitmap.height,
        found: bitmap.width > 0.0 && bitmap.height > 0.0,
    })
}

pub(super) fn generator_read_file(runtime: &OsbTKRuntime, value: &Value, source: &str) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator file read requires `path`");
    };
    let text = if source == "project" {
        runtime.context.read_project_file(path)
    } else {
        runtime.context.read_mapset_file(path)
    };
    match text {
        Some(value) => to_json(&StringResult { value }),
        None => error_json(&format!("cannot read file `{path}`")),
    }
}
