//! Build an editable After Effects project from a storyboard/import plan.

use std::collections::{BTreeMap, BTreeSet, HashMap};

use osb_ae::{
    AeDocument, CompositionSpec, DocumentBuilder, FootageSpec, KeyframeSpec, LayerKind, LayerSpec,
    MarkerSpec, ProjectConfig, ProjectItem, SequenceSpec, Timebase, TransformSpec,
};
use osb_api::after_effects::{AeBuildAepRequest, AeBuildOptions};
use osb_api::import_plan::{ImportPlan, ImportPlanLayer};
use osb_runtime::storyboarding::{CommandType, OsbSprite};

struct Assembler<'a> {
    options: &'a AeBuildOptions,
    timebase: Timebase,
    frame_ms: f64,
    duration_ms: f64,
    next_id: u32,
    footage: Vec<ProjectItem>,
    footage_ids: HashMap<String, u32>,
    comp_width: u32,
    comp_height: u32,
}

impl<'a> Assembler<'a> {
    fn new(plan: &ImportPlan, options: &'a AeBuildOptions) -> Self {
        let width = finite_u16(plan.width, 854);
        let height = finite_u16(plan.height, 480);
        let fps = options
            .fps
            .filter(|fps| fps.is_finite() && *fps > 0.0)
            .unwrap_or(60.0);
        let timebase = Timebase::from_frame_rate(fps)
            .unwrap_or_else(|_| Timebase::from_frame_rate(60.0).expect("60 fps is valid"));
        let frame_ms = if timebase.frame_rate() > 0.0 {
            1000.0 / timebase.frame_rate()
        } else {
            16.0
        };
        let duration_ms = if plan.duration.is_finite() && plan.duration > 0.0 {
            plan.duration
        } else {
            1000.0
        };
        Assembler {
            options,
            timebase,
            frame_ms,
            duration_ms,
            next_id: 1,
            footage: Vec::new(),
            footage_ids: HashMap::new(),
            comp_width: u32::from(width),
            comp_height: u32::from(height),
        }
    }

    fn id(&mut self) -> u32 {
        let id = self.next_id;
        self.next_id = self.next_id.saturating_add(1);
        id
    }

    fn resolved_path(&self, path: &str) -> String {
        let Some(root) = self
            .options
            .mapset_path
            .as_deref()
            .map(str::trim)
            .filter(|root| !root.is_empty())
        else {
            return path.to_string();
        };
        // After Effects stores Windows `fullpath` aliases with backslashes;
        // forward slashes are reported as missing footage on Windows. Match
        // the mapset root's native separator instead of normalising to `/`.
        let windows =
            root.contains('\\') || (root.len() >= 2 && root.as_bytes().get(1) == Some(&b':'));
        let separator = if windows { '\\' } else { '/' };
        let normalize = |value: &str| {
            if windows {
                value.replace('/', "\\")
            } else {
                value.replace('\\', "/")
            }
        };
        let path = normalize(path);
        let is_absolute =
            path.starts_with(separator) || (windows && path.as_bytes().get(1) == Some(&b':'));
        if is_absolute {
            return path;
        }
        let root = normalize(root);
        let root = root.trim_end_matches(separator);
        let relative = path.trim_start_matches(separator);
        if root.is_empty() {
            if windows {
                relative.to_string()
            } else {
                format!("{separator}{relative}")
            }
        } else {
            format!("{root}{separator}{relative}")
        }
    }

    fn display_name(&self, path: &str) -> String {
        path.rsplit(['/', '\\'])
            .next()
            .filter(|name| !name.is_empty())
            .unwrap_or(path)
            .to_string()
    }

    fn image_footage(&mut self, layer: &ImportPlanLayer, sprite: &OsbSprite) -> (u32, u32, u32) {
        let animation = sprite
            .animation
            .filter(|animation| animation.frame_count > 0);
        let base_path = if animation.is_some() {
            animation_frame_path(&sprite.texture_path, 0)
        } else {
            sprite.texture_path.clone()
        };
        // An image sequence is named in the storyboard by its base path
        // (`anim.png`); its footage alias points at the first frame
        // (`anim0.png`) so After Effects can resolve it.
        let key = if let Some(animation) = animation {
            format!(
                "seq:{}:{}:{}:{}",
                self.resolved_path(&base_path),
                animation.frame_count,
                animation.frame_delay,
                animation.loop_type.name()
            )
        } else {
            format!("img:{}", self.resolved_path(&base_path))
        };
        let dimensions = osb_image::image_info(&self.resolved_path(&base_path))
            .map(|info| (info.width.max(1), info.height.max(1)))
            .unwrap_or((self.comp_width.max(1), self.comp_height.max(1)));
        let (width, height) = dimensions;
        if let Some(id) = self.footage_ids.get(&key) {
            return (*id, width, height);
        }
        let id = self.id();
        let resolved = self.resolved_path(&base_path);
        let name = self.display_name(&base_path);
        let mut footage = FootageSpec::image(resolved.clone(), width, height);
        footage.file_type = media_file_type(&base_path, true);
        footage.name = Some(name.clone());
        footage.bits_per_pixel = 32;
        if let Some(animation) = animation {
            let count = animation.frame_count.max(0) as u32;
            let frame_delay = animation.frame_delay.max(1.0);
            let frame_rate = (1000.0 / frame_delay).round().max(1.0) as u32;
            footage.duration = Some((count.max(1), frame_rate));
            footage.native_frame_rate = frame_rate;
            footage.conform_frame_rate = None;
            let files: Vec<String> = (0..count)
                .map(|frame| {
                    self.display_name(&animation_frame_path(&sprite.texture_path, frame as usize))
                })
                .collect();
            let prefix = self.display_name(&sprite.texture_path);
            let suffix = prefix
                .rfind('.')
                .map(|index| prefix[index..].to_string())
                .unwrap_or_default();
            let base = if suffix.is_empty() {
                prefix.as_str()
            } else {
                &prefix[..prefix.len() - suffix.len()]
            };
            footage.name = Some(self.display_name(&animation_frame_path(&sprite.texture_path, 0)));
            footage.file_size = (0..count)
                .map(|frame| {
                    osb_core::io::file_size(&self.resolved_path(&animation_frame_path(
                        &sprite.texture_path,
                        frame as usize,
                    )))
                    .unwrap_or(0)
                })
                .fold(0u64, u64::saturating_add)
                .min(u64::from(u32::MAX)) as u32;
            footage.sequence = Some(SequenceSpec {
                prefix: base.to_string(),
                suffix,
                start: 0,
                end: count.saturating_sub(1),
                digits: 1,
                files,
            });
        } else {
            footage.file_size = osb_core::io::file_size(&resolved)
                .ok()
                .and_then(|size| u32::try_from(size).ok())
                .unwrap_or(0);
        }
        let _ = layer;
        self.footage.push(ProjectItem::footage(id, name, footage));
        self.footage_ids.insert(key, id);
        (id, width, height)
    }

    fn audio_playable_path(&self, resolved: &str) -> String {
        let extension = resolved
            .rsplit(['/', '\\'])
            .next()
            .and_then(|name| name.rsplit_once('.'))
            .map(|(_, extension)| extension.to_ascii_lowercase())
            .unwrap_or_default();
        if matches!(extension.as_str(), "mp3" | "wav" | "aif" | "aiff") {
            return resolved.to_string();
        }
        let Some(root) = self
            .options
            .mapset_path
            .as_deref()
            .map(str::trim)
            .filter(|root| !root.is_empty())
        else {
            return resolved.to_string();
        };
        let windows =
            root.contains('\\') || (root.len() >= 2 && root.as_bytes().get(1) == Some(&b':'));
        let separator = if windows { '\\' } else { '/' };
        let normalize = |value: &str| {
            if windows {
                value.replace('/', "\\")
            } else {
                value.replace('\\', "/")
            }
        };
        let root = normalize(root);
        let root = root.trim_end_matches(separator);
        let resolved = normalize(resolved);
        let relative = resolved
            .strip_prefix(&format!("{root}{separator}"))
            .unwrap_or_else(|| {
                resolved
                    .rsplit(separator)
                    .next()
                    .unwrap_or(resolved.as_str())
            });
        let mut parts: Vec<String> = relative
            .split(separator)
            .filter(|part| !part.is_empty() && *part != "." && *part != "..")
            .map(str::to_string)
            .collect();
        if parts.is_empty() {
            parts.push("audio.wav".to_string());
        } else if let Some(last) = parts.last_mut() {
            *last = match last.rsplit_once('.') {
                Some((stem, _)) => format!("{stem}.wav"),
                None => format!("{last}.wav"),
            };
        }
        let cache_relative = parts.join(&separator.to_string());
        let prefix = if root.is_empty() {
            format!(".aetoosb{separator}ae-audio")
        } else {
            format!("{root}{separator}.aetoosb{separator}ae-audio")
        };
        let output = format!("{prefix}{separator}{cache_relative}");
        if osb_media::extract_audio(&osb_api::media::ExtractAudioRequest {
            input: resolved.clone(),
            output: output.clone(),
            ffmpeg_path: None,
        })
        .is_ok()
        {
            output
        } else {
            resolved
        }
    }

    fn audio_footage(&mut self, path: &str) -> u32 {
        let resolved = self.resolved_path(path);
        let key = format!("audio:{resolved}");
        if let Some(id) = self.footage_ids.get(&key) {
            return *id;
        }
        let playable = self.audio_playable_path(&resolved);
        let id = self.id();
        let name = self.display_name(path);
        let extension = playable
            .rsplit(['/', '\\'])
            .next()
            .and_then(|name| name.rsplit_once('.'))
            .map(|(_, extension)| extension.to_ascii_lowercase())
            .unwrap_or_default();
        let file_type = match extension.as_str() {
            "mp3" => "MP3A",
            "wav" => "WAVE",
            "aif" | "aiff" => "AIFF",
            _ => "WAVE",
        };
        let mut footage = FootageSpec::image(playable.clone(), 0, 0);
        footage.file_type = file_type.to_string();
        footage.name = Some(name.clone());
        footage.bits_per_pixel = 0;
        let probe = osb_media::audio_probe_path(&playable).ok();
        let sample_rate = probe
            .map(|info| info.sample_rate)
            .filter(|rate| *rate > 0)
            .unwrap_or(44_100);
        let frames = probe.map(|info| info.frames).unwrap_or(0);
        let frames = if frames > 0 {
            frames.min(u64::from(u32::MAX)) as u32
        } else {
            ((self.duration_ms / 1000.0).max(0.001) * f64::from(sample_rate))
                .round()
                .clamp(1.0, f64::from(u32::MAX)) as u32
        };
        footage.audio_sample_rate = Some(f64::from(sample_rate));
        footage.duration = Some((frames.max(1), sample_rate));
        footage.file_size = osb_core::io::file_size(&playable)
            .ok()
            .and_then(|size| u32::try_from(size).ok())
            .unwrap_or(0);
        self.footage.push(ProjectItem::footage(id, name, footage));
        self.footage_ids.insert(key, id);
        id
    }

    fn composition(
        &self,
        width: u16,
        height: u16,
        duration_ms: f64,
        layers: Vec<LayerSpec>,
    ) -> CompositionSpec {
        CompositionSpec {
            width,
            height,
            timebase: self.timebase,
            duration_ms,
            work_area_start_ms: 0.0,
            work_area_end_ms: Some(duration_ms),
            background: [0, 0, 0],
            layers,
            ..CompositionSpec::default()
        }
    }

    fn layer_reference(&mut self, name: &str, source_id: u32) -> LayerSpec {
        let mut layer = LayerSpec::new(self.id(), name);
        layer.source_id = Some(source_id);
        layer.kind = LayerKind::Av;
        layer.blend_mode = 2;
        layer.video_enabled = true;
        layer.audio_enabled = false;
        layer.transform.position = [
            f64::from(self.comp_width) / 2.0,
            f64::from(self.comp_height) / 2.0,
            0.0,
        ];
        layer.transform.anchor_fraction = [0.5, 0.5, 0.0];
        layer
    }

    fn audio_layer(&mut self, name: &str, source_id: u32, start_ms: f64) -> LayerSpec {
        let mut layer = LayerSpec::new(self.id(), name);
        layer.source_id = Some(source_id);
        layer.kind = LayerKind::Av;
        layer.blend_mode = 2;
        layer.video_enabled = false;
        layer.audio_enabled = true;
        let start_ms = start_ms.max(0.0);
        layer.start_ms = start_ms;
        layer.in_ms = 0.0;
        layer.out_ms = Some((self.duration_ms - start_ms).max(self.frame_ms));
        layer
    }

    fn visual_layer(
        &mut self,
        layer: &ImportPlanLayer,
        sprite: &OsbSprite,
        source_id: u32,
        texture_width: u32,
        texture_height: u32,
    ) -> LayerSpec {
        let mut output = LayerSpec::new(self.id(), layer.name.clone());
        output.source_id = Some(source_id);
        output.kind = LayerKind::Av;
        output.blend_mode = if sprite.additive { 4 } else { 2 };
        output.video_enabled = layer.visibility.visible;
        output.audio_enabled = false;
        output.in_ms = if layer.visibility.visible {
            layer.visibility.start.max(0.0)
        } else {
            0.0
        };
        output.out_ms = Some(if layer.visibility.visible {
            layer
                .visibility
                .end
                .max(layer.visibility.start + self.frame_ms)
                .max(self.frame_ms)
        } else {
            0.0
        });
        let width = f64::from(texture_width.max(1));
        let height = f64::from(texture_height.max(1));
        let (anchor_x, anchor_y) = sprite.origin.anchor();
        let anchor_offset = sprite.anchor_point;
        let flip_h = if sprite.flip_h { -1.0 } else { 1.0 };
        let flip_v = if sprite.flip_v { -1.0 } else { 1.0 };
        let initial_position = sprite.initial_position;
        let initial_scale = sprite.initial_scale;
        output.transform = TransformSpec {
            position: [initial_position.x, initial_position.y, 0.0],
            anchor_fraction: [
                anchor_x + anchor_offset.x / width,
                anchor_y + anchor_offset.y / height,
                0.0,
            ],
            scale_percent: [
                initial_scale.x * 100.0 * flip_h,
                initial_scale.y * 100.0 * flip_v,
                100.0,
            ],
            rotation: sprite.initial_rotation.to_degrees(),
            opacity: sprite.initial_opacity * 100.0,
            position_expression: None,
            opacity_expression: None,
            position_keys: self.channel_keys(
                sprite,
                Channel::Position,
                &[initial_position.x, initial_position.y, 0.0],
                (width, height),
            ),
            anchor_keys: self.channel_keys(
                sprite,
                Channel::Anchor,
                &[anchor_x, anchor_y, 0.0],
                (width, height),
            ),
            scale_keys: self.channel_keys(
                sprite,
                Channel::Scale,
                &[
                    initial_scale.x * 100.0 * flip_h,
                    initial_scale.y * 100.0 * flip_v,
                    100.0,
                ],
                (width, height),
            ),
            rotation_keys: self.channel_keys(
                sprite,
                Channel::Rotation,
                &[sprite.initial_rotation.to_degrees()],
                (width, height),
            ),
            opacity_keys: self.channel_keys(
                sprite,
                Channel::Opacity,
                &[sprite.initial_opacity * 100.0],
                (width, height),
            ),
            anchor_expression: None,
            scale_expression: None,
            rotation_expression: None,
        };
        // Triggers fire on hit objects and have no free-running timeline in AE;
        // keep them as markers so baking the project back restores the trigger
        // groups.
        output.markers = sprite
            .triggers()
            .iter()
            .map(|trigger| {
                MarkerSpec::new(
                    trigger.start_time,
                    format!("trigger;{};{}", trigger.trigger_name, trigger.group),
                )
            })
            .collect();
        output
    }

    fn sample_layer(&mut self, layer: &ImportPlanLayer, source_id: u32) -> LayerSpec {
        let start = layer
            .sample
            .as_ref()
            .map(|sample| sample.time.max(0.0))
            .unwrap_or(0.0);
        self.audio_layer(&layer.name, source_id, start)
    }

    fn channel_keys(
        &self,
        sprite: &OsbSprite,
        channel: Channel,
        defaults: &[f64],
        texture_size: (f64, f64),
    ) -> Vec<KeyframeSpec> {
        let units = self.channel_event_units(sprite, channel);
        if units.is_empty() {
            return Vec::new();
        }
        let timescale = f64::from(self.timebase.timescale.max(1));
        let units_to_ms = |units: i32| f64::from(units) * 1000.0 / timescale;
        let offset_ms = self
            .options
            .keyframe_offset_ms
            .filter(|value| value.is_finite())
            .unwrap_or(0.5)
            .max(self.frame_ms);
        let dims = defaults.len().max(1);
        let value_at =
            |time: f64| channel_value(sprite, channel, time, dims, defaults, texture_size);

        let mut keys: BTreeMap<i32, Vec<f64>> = BTreeMap::new();
        let mut previous_time: Option<f64> = None;
        for unit in units {
            let time = units_to_ms(unit);
            let right = value_at(time);
            if let Some(previous) = previous_time {
                let before = value_at((time - 0.001).max(previous));
                if !values_close(&before, &right) {
                    let held_time = (time - offset_ms).max(previous);
                    let held_unit = self.timebase.units(held_time);
                    keys.insert(held_unit, before);
                }
            }
            keys.insert(unit, right);
            previous_time = Some(time);
        }

        // Sample non-linear spans at frame steps so eased storyboard commands
        // keep their exact shape; linear spans stay at their endpoint keys.
        let base: Vec<(i32, Vec<f64>)> = keys
            .iter()
            .map(|(unit, value)| (*unit, value.clone()))
            .collect();
        for pair in base.windows(2) {
            let (start_unit, start_value) = (&pair[0].0, &pair[0].1);
            let (end_unit, end_value) = (&pair[1].0, &pair[1].1);
            let start_ms = units_to_ms(*start_unit);
            let end_ms = units_to_ms(*end_unit);
            if end_ms - start_ms <= self.frame_ms * 1.25 {
                continue;
            }
            let midpoint = (start_ms + end_ms) / 2.0;
            let sampled = value_at(midpoint);
            let linear: Vec<f64> = start_value
                .iter()
                .zip(end_value.iter())
                .map(|(a, b)| (a + b) / 2.0)
                .collect();
            if values_close(&sampled, &linear) {
                continue;
            }
            let first_frame = (start_ms / self.frame_ms).floor() as i64 + 1;
            let last_frame = ((end_ms - self.frame_ms / 2.0) / self.frame_ms).floor() as i64;
            for frame in first_frame..=last_frame {
                let time = frame as f64 * self.frame_ms;
                if time <= start_ms || time >= end_ms {
                    continue;
                }
                let unit = self.timebase.units(time);
                if unit > *start_unit && unit < *end_unit {
                    keys.insert(unit, value_at(time));
                }
            }
        }

        keys.into_iter()
            .map(|(unit, value)| KeyframeSpec::linear(units_to_ms(unit), value))
            .collect()
    }

    fn channel_event_units(&self, sprite: &OsbSprite, channel: Channel) -> BTreeSet<i32> {
        let mut units = BTreeSet::new();
        let mut add = |time_ms: f64| {
            if !time_ms.is_finite() {
                return;
            }
            let time_ms = time_ms.clamp(0.0, self.duration_ms);
            units.insert(self.timebase.units(time_ms));
        };
        for (kind, commands) in sprite.commands() {
            if !command_matches(*kind, channel) {
                continue;
            }
            for command in commands {
                add(command.start_time);
                add(command.end_time);
            }
        }
        for group in sprite.loops() {
            if !group
                .commands()
                .keys()
                .any(|kind| command_matches(*kind, channel))
            {
                continue;
            }
            let span = group.iteration_span();
            if span.is_nan() || span <= 0.0 {
                continue;
            }
            let remaining = (self.duration_ms - group.start_time).max(0.0);
            let max_iterations = (remaining / span).ceil() as i64 + 1;
            let iterations = i64::from(group.count.max(1)).min(max_iterations.max(1));
            for iteration in 0..iterations {
                let base = group.start_time + iteration as f64 * span;
                for (kind, commands) in group.commands() {
                    if !command_matches(*kind, channel) {
                        continue;
                    }
                    for command in commands {
                        add(base + command.start_time);
                        add(base + command.end_time);
                    }
                }
            }
        }
        units
    }
}

#[derive(Debug, Clone, Copy)]
enum Channel {
    Position,
    Anchor,
    Scale,
    Rotation,
    Opacity,
}

fn command_matches(kind: CommandType, channel: Channel) -> bool {
    match channel {
        Channel::Position => matches!(
            kind,
            CommandType::Move | CommandType::MoveX | CommandType::MoveY
        ),
        Channel::Anchor => kind == CommandType::Anchor,
        Channel::Scale => matches!(kind, CommandType::Scale | CommandType::ScaleVec),
        Channel::Rotation => kind == CommandType::Rotate,
        Channel::Opacity => kind == CommandType::Fade,
    }
}

fn channel_value(
    sprite: &OsbSprite,
    channel: Channel,
    time: f64,
    dims: usize,
    defaults: &[f64],
    texture_size: (f64, f64),
) -> Vec<f64> {
    let value: Vec<f64> = match channel {
        Channel::Position => {
            let position = sprite.position_at(time);
            vec![position.x, position.y, 0.0]
        }
        Channel::Anchor => {
            let anchor = sprite.anchor_at(time);
            let width = texture_size.0.max(1.0);
            let height = texture_size.1.max(1.0);
            vec![
                defaults.first().copied().unwrap_or(0.5) + anchor.x / width,
                defaults.get(1).copied().unwrap_or(0.5) + anchor.y / height,
                0.0,
            ]
        }
        Channel::Scale => {
            let scale = sprite.scale_at(time);
            let flip_h = if sprite.flip_h_at(time) { -1.0 } else { 1.0 };
            let flip_v = if sprite.flip_v_at(time) { -1.0 } else { 1.0 };
            vec![scale.x * 100.0 * flip_h, scale.y * 100.0 * flip_v, 100.0]
        }
        Channel::Rotation => vec![sprite.rotation_at(time).to_degrees()],
        Channel::Opacity => vec![sprite.opacity_at(time) * 100.0],
    };
    let mut out = value;
    out.resize(dims, 0.0);
    out
}

fn values_close(a: &[f64], b: &[f64]) -> bool {
    a.iter()
        .zip(b.iter())
        .all(|(left, right)| (left - right).abs() <= 1e-4 * left.abs().max(right.abs()).max(1.0))
}

fn animation_frame_path(path: &str, frame: usize) -> String {
    let slash = path.rfind(['/', '\\']);
    match path.rfind('.') {
        Some(dot) if slash.is_none_or(|slash| dot > slash) => {
            format!("{}{}{}", &path[..dot], frame, &path[dot..])
        }
        _ => format!("{path}{frame}"),
    }
}

fn media_file_type(path: &str, image: bool) -> String {
    let extension = path
        .rsplit(['/', '\\'])
        .next()
        .and_then(|name| name.rsplit('.').next())
        .unwrap_or(if image { "png" } else { "wav" })
        .to_ascii_lowercase();
    match extension.as_str() {
        "png" => "png!".to_string(),
        "jpg" | "jpeg" => "jpg!".to_string(),
        "bmp" => "bmp!".to_string(),
        "webp" => "webp".to_string(),
        "wav" => "wav!".to_string(),
        "mp3" => "mp3!".to_string(),
        "ogg" => "ogg!".to_string(),
        "aiff" | "aif" => "aif!".to_string(),
        "m4a" | "aac" => "aac!".to_string(),
        "flac" => "flac".to_string(),
        other => format!("{other}!").chars().take(4).collect(),
    }
}

fn finite_u16(value: f64, fallback: u16) -> u16 {
    if value.is_finite() && value > 0.0 {
        value.round().clamp(1.0, f64::from(u16::MAX)) as u16
    } else {
        fallback
    }
}

fn find_layer(plan: &ImportPlan, index: usize) -> Option<&ImportPlanLayer> {
    plan.layers.get(index)
}

fn build_plan(plan: &ImportPlan, options: &AeBuildOptions) -> Result<AeDocument, String> {
    if plan.width <= 0.0
        || plan.height <= 0.0
        || !plan.width.is_finite()
        || !plan.height.is_finite()
    {
        return Err("AfterEffects.buildAep: the plan has invalid composition dimensions".into());
    }
    let mut assembler = Assembler::new(plan, options);
    let width = finite_u16(plan.width, 854);
    let height = finite_u16(plan.height, 480);
    let duration_ms = assembler.duration_ms;

    let layer_folder_id = assembler.id();
    let mut layer_folder_items: Vec<ProjectItem> = Vec::new();
    let mut group_comps: Vec<(String, u32)> = Vec::new();

    let max_layers = options.max_layers_per_comp.unwrap_or(0);
    let tracking = osb_core::progress::active();
    let report = |phase: &str, message: String| {
        if tracking {
            osb_core::progress::report_with_message(phase, 0.0, None, Some(message));
        }
    };
    for group in &plan.structure.groups {
        report(
            "build",
            format!("composition {} · {} layers", group.name, group.layers.len()),
        );
        let mut group_layers: Vec<&ImportPlanLayer> = group
            .layers
            .iter()
            .filter_map(|index| find_layer(plan, *index))
            .collect();
        // Plan layers are in draw order (back to front). After Effects layer
        // lists render top to bottom, so store the front-most layer first.
        group_layers.reverse();
        let group_id = assembler.id();
        let chunks: Vec<Vec<&ImportPlanLayer>> =
            if max_layers > 0 && group_layers.len() > max_layers {
                group_layers
                    .chunks(max_layers)
                    .map(|chunk| chunk.to_vec())
                    .collect()
            } else {
                vec![group_layers]
            };
        let mut group_layers_spec: Vec<LayerSpec> = build_visual_layers(&mut assembler, &chunks[0]);
        let mut sub_comps: Vec<(String, u32)> = Vec::new();
        for (chunk_index, chunk) in chunks.iter().enumerate().skip(1) {
            let sub_id = assembler.id();
            let sub_name = format!("{} {}", group.name, chunk_index + 1);
            report(
                "build",
                format!("composition {} · chunk {}", sub_name, chunk.len()),
            );
            let sub_layers = build_visual_layers(&mut assembler, chunk);
            let sub_comp = assembler.composition(width, height, duration_ms, sub_layers);
            layer_folder_items.push(ProjectItem::composition(sub_id, sub_name.clone(), sub_comp));
            sub_comps.push((sub_name, sub_id));
        }
        for (name, sub_id) in &sub_comps {
            let reference = assembler.layer_reference(name, *sub_id);
            group_layers_spec.push(reference);
        }
        if let Some(audio) = &plan.audio {
            let audio_id = assembler.audio_footage(&audio.path);
            let audio_name = assembler.display_name(&audio.path);
            group_layers_spec.push(assembler.audio_layer(&audio_name, audio_id, audio.time));
        }
        let group_comp = assembler.composition(width, height, duration_ms, group_layers_spec);
        layer_folder_items.push(ProjectItem::composition(
            group_id,
            group.name.clone(),
            group_comp,
        ));
        group_comps.push((group.name.clone(), group_id));
    }

    let mut samples_comp_id: Option<u32> = None;
    if !plan.structure.samples.is_empty() {
        if tracking {
            osb_core::progress::report_with_message(
                "build",
                0.0,
                None,
                Some(format!(
                    "composition {} · {} samples",
                    plan.structure.samples_name,
                    plan.structure.samples.len()
                )),
            );
        }
        let comp_id = assembler.id();
        let mut layers = Vec::new();
        for index in &plan.structure.samples {
            let Some(layer) = find_layer(plan, *index) else {
                continue;
            };
            let Some(sample) = &layer.sample else {
                continue;
            };
            if tracking {
                osb_core::progress::report_with_message(
                    "build",
                    0.0,
                    None,
                    Some(format!(
                        "composition {} · layer {} · sample \"{}\"",
                        plan.structure.samples_name, layer.name, sample.path
                    )),
                );
            }
            let source_id = assembler.audio_footage(&sample.path);
            layers.push(assembler.sample_layer(layer, source_id));
        }
        if let Some(audio) = &plan.audio {
            let audio_id = assembler.audio_footage(&audio.path);
            let audio_name = assembler.display_name(&audio.path);
            layers.push(assembler.audio_layer(&audio_name, audio_id, audio.time));
        }
        let comp = assembler.composition(width, height, duration_ms, layers);
        layer_folder_items.push(ProjectItem::composition(
            comp_id,
            plan.structure.samples_name.clone(),
            comp,
        ));
        samples_comp_id = Some(comp_id);
    }

    let layers_folder_name = if plan.structure.layers_bin.is_empty() {
        format!("{} (Layers)", plan.composition)
    } else {
        plan.structure.layers_bin.clone()
    };
    let layers_folder =
        ProjectItem::folder(layer_folder_id, layers_folder_name, layer_folder_items);

    let main_id = assembler.id();
    let mut main_layers = Vec::new();
    // Top to bottom: samples, osu! layers front to back, then the audio bed.
    if let Some(samples_id) = samples_comp_id {
        let name = plan.structure.samples_name.clone();
        let reference = assembler.layer_reference(&name, samples_id);
        main_layers.push(reference);
    }
    for (name, comp_id) in group_comps.iter().rev() {
        let mut reference = assembler.layer_reference(name, *comp_id);
        reference.audio_enabled = false;
        main_layers.push(reference);
    }
    if let Some(audio) = &plan.audio {
        let audio_id = assembler.audio_footage(&audio.path);
        let audio_name = assembler.display_name(&audio.path);
        let layer = assembler.audio_layer(&audio_name, audio_id, audio.time);
        main_layers.push(layer);
    }
    let main_comp = assembler.composition(width, height, duration_ms, main_layers);
    if tracking {
        osb_core::progress::report_with_message(
            "build",
            0.0,
            None,
            Some(format!("composition {} · main", plan.structure.main)),
        );
    }

    let root_id = assembler.id();
    let mut root_children = Vec::new();
    if !assembler.footage.is_empty() {
        let assets_id = assembler.id();
        root_children.push(ProjectItem::folder(
            assets_id,
            "Assets",
            std::mem::take(&mut assembler.footage),
        ));
    }
    root_children.push(layers_folder);
    root_children.push(ProjectItem::composition(
        main_id,
        plan.structure.main.clone(),
        main_comp,
    ));
    let root_folder = ProjectItem::folder(root_id, plan.structure.base.clone(), root_children);

    let mut builder = DocumentBuilder::new();
    builder.config = ProjectConfig::default();
    builder.add_item(root_folder);
    builder
        .build()
        .map_err(|error| format!("AfterEffects.buildAep: {error}"))
}

fn build_visual_layers(
    assembler: &mut Assembler<'_>,
    layers: &[&ImportPlanLayer],
) -> Vec<LayerSpec> {
    let tracking = osb_core::progress::active();
    let mut output = Vec::new();
    for layer in layers {
        if let Some(sprite) = &layer.sprite {
            if tracking {
                osb_core::progress::report_with_message(
                    "build",
                    0.0,
                    None,
                    Some(format!(
                        "layer {} · {} sprite \"{}\"",
                        layer.name,
                        layer.osb_layer.name(),
                        sprite.texture_path
                    )),
                );
            }
            let runtime = sprite.to_runtime();
            let (source_id, texture_width, texture_height) =
                assembler.image_footage(layer, &runtime);
            output.push(assembler.visual_layer(
                layer,
                &runtime,
                source_id,
                texture_width,
                texture_height,
            ));
        } else if let Some(sample) = &layer.sample {
            if tracking {
                osb_core::progress::report_with_message(
                    "build",
                    0.0,
                    None,
                    Some(format!(
                        "layer {} · {} sample \"{}\"",
                        layer.name,
                        layer.osb_layer.name(),
                        sample.path
                    )),
                );
            }
            let source_id = assembler.audio_footage(&sample.path);
            output.push(assembler.sample_layer(layer, source_id));
        }
    }
    output
}

pub(super) fn build_aep_request(value: &serde_json::Value) -> Result<AeDocument, String> {
    let request: AeBuildAepRequest = super::parse_request(value)?;
    build_aep_typed(request)
}

pub(crate) fn build_aep_request_str(request: &str) -> Result<AeDocument, String> {
    let request: AeBuildAepRequest =
        serde_json::from_str(request).map_err(|error| error.to_string())?;
    build_aep_typed(request)
}

pub(crate) fn build_aep_typed(request: AeBuildAepRequest) -> Result<AeDocument, String> {
    let options = request.options.unwrap_or_default();
    let plan = match (request.plan, request.storyboard) {
        (Some(plan), _) => plan,
        (None, Some(storyboard)) => {
            let runtime = storyboard.to_runtime();
            let plan_options = options.plan_options.clone().unwrap_or_default();
            let planned = osb_runtime::import::plan_owned(runtime, &plan_options);
            ImportPlan::from(&planned)
        }
        (None, None) => {
            return Err("AfterEffects.buildAep requires `storyboard` or `plan`".to_string())
        }
    };
    build_plan(&plan, &options)
}
