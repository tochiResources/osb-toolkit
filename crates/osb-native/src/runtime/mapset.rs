#[allow(unused_imports)]
use super::*;

pub(super) fn import_osb(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.importOsb requires `path`");
    };
    // Shares the `IO.importOsb` file importer, then replays the parsed layers
    // into the live storyboard.
    let detect_loops = value
        .get("detectLoops")
        .or_else(|| value.get("detect_loops"))
        .and_then(Value::as_bool)
        .unwrap_or(true);
    let imported = match osb_runtime::storyboarding::import_osb_file_with_options(
        path,
        &osb_runtime::storyboarding::ImportOsbOptions { detect_loops },
    ) {
        Ok(storyboard) => storyboard,
        Err(error) => return error_json(&error.to_string()),
    };
    runtime.storyboard.merge_from(imported);
    to_json(&ImportOsbResult {
        sprite_count: runtime.storyboard.sprite_count(),
    })
}

pub(super) fn load_beatmap(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Generator.loadBeatmap requires `text`");
    };
    match parse_osu(text) {
        Ok(beatmap) => {
            let summary = LoadBeatmapResult {
                hit_objects: beatmap.hit_objects.len(),
                timing_points: beatmap.timing_points.len(),
            };
            runtime.context.set_beatmap(beatmap);
            sync_loaded_beatmaps_to_timeline(runtime, "mapset");
            to_json(&summary)
        }
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn sync_loaded_beatmaps_to_timeline(runtime: &mut OsbTKRuntime, mapset_name: &str) {
    let Some(index) = runtime.resolve_timeline_index(None) else {
        return;
    };
    let beatmaps: Vec<Beatmap> = runtime
        .context
        .loaded_beatmaps()
        .iter()
        .map(Beatmap::from)
        .collect();
    if beatmaps.is_empty() {
        return;
    }
    let Some(world) = &mut runtime.world else {
        return;
    };
    crate::world_ops::assign_mapset_value(
        &mut world.timelines[index],
        Mapset {
            name: mapset_name.to_string(),
            beatmaps,
        },
        true,
    );
    if runtime.active_timeline.is_none() {
        runtime.active_timeline = Some(index);
    }
    runtime.sync_timeline_context();
}

pub(super) fn beatmap(runtime: &OsbTKRuntime) -> String {
    match runtime.context.beatmap() {
        Some(beatmap) => to_json(&Beatmap::from(beatmap)),
        None => "null".to_string(),
    }
}

pub(super) fn load_beatmap_file(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.loadBeatmapFile requires `path`");
    };
    match parse_osu_file(path) {
        Ok(beatmap) => {
            let summary = LoadBeatmapResult {
                hit_objects: beatmap.hit_objects.len(),
                timing_points: beatmap.timing_points.len(),
            };
            runtime.context.set_beatmap(beatmap);
            sync_loaded_beatmaps_to_timeline(runtime, "mapset");
            to_json(&summary)
        }
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn load_mapset(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("Generator.loadMapset requires `path`");
    };
    let entries = match osb_core::io::read_dir(path) {
        Ok(entries) => entries,
        Err(error) => return error_json(&format!("cannot read mapset directory: {error}")),
    };
    let mut files = Vec::new();
    for entry in entries {
        let is_osu = entry
            .path
            .extension()
            .and_then(|extension| extension.to_str())
            .is_some_and(|extension| extension.eq_ignore_ascii_case("osu"));
        if is_osu && entry.is_file {
            files.push(entry.path);
        }
    }
    files.sort();
    let mut loaded = Vec::new();
    for file in files {
        match parse_osu_file(&file) {
            Ok(beatmap) => loaded.push(beatmap),
            Err(error) => return error_json(&format!("cannot parse {}: {error}", file.display())),
        }
    }
    if loaded.is_empty() {
        return error_json("no .osu files found in the mapset directory");
    }
    runtime.context.set_beatmaps(loaded);
    let mapset_name = std::path::Path::new(path)
        .file_name()
        .and_then(|name| name.to_str())
        .unwrap_or("mapset")
        .to_string();
    sync_loaded_beatmaps_to_timeline(runtime, &mapset_name);
    beatmaps(runtime)
}

pub(super) fn beatmaps(runtime: &OsbTKRuntime) -> String {
    let beatmaps: Vec<Beatmap> = runtime
        .context
        .beatmaps()
        .iter()
        .map(Beatmap::from)
        .collect();
    to_json(&BeatmapsResult {
        count: beatmaps.len(),
        beatmaps,
    })
}

pub(super) fn get_beatmap(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(name) = value.get("name").and_then(Value::as_str) else {
        return error_json("Generator.getBeatmap requires `name`");
    };
    match runtime.context.beatmap_named(name) {
        Some(beatmap) => to_json(&Beatmap::from(beatmap)),
        None => "null".to_string(),
    }
}

pub(super) fn select_beatmap(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let Some(name) = value.get("name").and_then(Value::as_str) else {
        return error_json("Generator.selectBeatmap requires `name`");
    };
    to_json(&BoolResult {
        value: runtime.context.select_beatmap(name),
    })
}

pub(super) fn generator_hit_objects(runtime: &OsbTKRuntime) -> String {
    let hit_objects: Vec<HitObject> = runtime
        .context
        .beatmap()
        .map(|beatmap| beatmap.hit_objects.iter().map(HitObject::from).collect())
        .unwrap_or_default();
    to_json(&HitObjectsResult { hit_objects })
}

pub(super) fn generator_control_points(runtime: &OsbTKRuntime) -> String {
    let control_points: Vec<ControlPoint> = runtime
        .context
        .beatmap()
        .map(|beatmap| {
            beatmap
                .control_points()
                .iter()
                .map(ControlPoint::from)
                .collect()
        })
        .unwrap_or_default();
    to_json(&ControlPointsResult { control_points })
}

pub(super) fn generator_timing_points(runtime: &OsbTKRuntime) -> String {
    let timing_points: Vec<ControlPoint> = runtime
        .context
        .beatmap()
        .map(|beatmap| {
            beatmap
                .red_timing_points()
                .map(ControlPoint::from)
                .collect()
        })
        .unwrap_or_default();
    to_json(&TimingPointsResult { timing_points })
}

pub(super) fn generator_timing_ticks(runtime: &OsbTKRuntime, value: &Value) -> String {
    let ticks: Vec<TimingTick> = runtime
        .context
        .beatmap()
        .map(|beatmap| {
            beatmap
                .timing_ticks(
                    scalar(value, "startTime"),
                    scalar(value, "endTime"),
                    value
                        .get("snapDivisor")
                        .and_then(Value::as_i64)
                        .unwrap_or(4) as i32,
                )
                .iter()
                .map(TimingTick::from)
                .collect()
        })
        .unwrap_or_default();
    to_json(&TimingTicksResult { ticks })
}

pub(super) fn timing_point_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(beatmap) = runtime.context.beatmap() else {
        return "null".to_string();
    };
    to_json(&ControlPoint::from(
        &beatmap.timing_point_at_value(scalar(value, "time")),
    ))
}

pub(super) fn control_point_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let Some(beatmap) = runtime.context.beatmap() else {
        return "null".to_string();
    };
    match beatmap.control_point_at(scalar(value, "time")) {
        Some(point) => to_json(&ControlPoint::from(point)),
        None => "null".to_string(),
    }
}
