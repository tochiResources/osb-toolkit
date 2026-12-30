//! Build an editable After Effects project from a storyboard/import plan.

use std::collections::{BTreeMap, HashMap};

use osb_ae::{
    AeDocument, CompositionSpec, DocumentBuilder, EffectInstance, EffectParamDefault,
    EffectParamDefinition, EffectParamKind, EffectParamValue, FootageSpec, KeyframeSpec, LayerKind,
    LayerSpec, MarkerSpec, ProjectConfig, ProjectItem, PropertySpec, SequenceSpec, Timebase,
    TransformSpec,
};
use osb_api::after_effects::{AeBuildAepFileRequest, AeBuildAepRequest, AeBuildOptions};
use osb_api::import_plan::{ImportPlan, ImportPlanLayer, SamplingMode};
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
    sampling: Option<SamplingMode>,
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
            sampling: plan.sampling,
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
            let frame_delay = animation.frame_delay.max(0.001);
            let (rate_int, rate_fraction, _actual_rate) = sequence_frame_rate(frame_delay);
            let duration = frame_delay_rational(count.max(1), frame_delay);
            footage.duration = Some(duration);
            footage.native_frame_rate = rate_int;
            footage.native_frame_fraction = rate_fraction;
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
            footage.file_size =
                (0..count)
                    .map(|frame| {
                        osb_core::io::file_size(self.resolved_path(&animation_frame_path(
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
        if osb_runtime::after_effects::ae_imports_audio_extension(&extension) {
            return resolved.to_string();
        }
        let Some(root) = self
            .options
            .project_path
            .as_deref()
            .map(str::trim)
            .filter(|root| !root.is_empty())
            .or_else(|| {
                self.options
                    .mapset_path
                    .as_deref()
                    .map(str::trim)
                    .filter(|root| !root.is_empty())
            })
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
        let source_root = self
            .options
            .mapset_path
            .as_deref()
            .map(normalize)
            .map(|value| value.trim_end_matches(separator).to_string());
        let relative = source_root
            .as_deref()
            .and_then(|source| {
                resolved
                    .strip_prefix(&format!("{source}{separator}"))
                    .map(str::to_string)
            })
            .unwrap_or_else(|| {
                resolved
                    .rsplit(separator)
                    .next()
                    .unwrap_or(resolved.as_str())
                    .to_string()
            });
        // `sfx/hit.ogg` -> `sfx/hit.ogg.wav`: the name keeps the original file,
        // so exports reference it instead of the WAV copy.
        let cache_relative = osb_runtime::after_effects::ae_audio_cache_relative(&relative)
            .replace('/', &separator.to_string());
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
            "wav" | "wave" => "WAVE",
            "aif" | "aiff" | "aifc" => "AIFF",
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
        let mode = self.sampling.unwrap_or(SamplingMode::Bilinear);
        layer.quality = ae_quality(mode);
        layer.sampling = ae_sampling(mode);
        layer.video_enabled = true;
        layer.audio_enabled = false;
        // Collapse transformations so the nested sprites' blend modes (osu!'s
        // additive `P,A` → Add) composite with the layers beneath the
        // composition, as in osu!, instead of only within the precomp.
        layer.collapse_transformations = true;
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
        // Loops kept as loops are keyed for one iteration (the reduced
        // sprite) and replayed by a property expression.
        let (reduced, loop_windows) = self.loop_expressions(sprite);
        let scale_unconstrained = uses_vector_scale(sprite);
        let sprite = reduced.as_ref().unwrap_or(sprite);
        let mut output = LayerSpec::new(self.id(), layer.name.clone());
        output.source_id = Some(source_id);
        output.kind = LayerKind::Av;
        output.blend_mode = super::aep_blend::BLEND_NORMAL;
        let mode = layer.sampling.or(self.sampling).unwrap_or_else(|| {
            osb_runtime::import::default_sampling_for_size(texture_width, texture_height)
        });
        output.quality = ae_quality(mode);
        output.sampling = ae_sampling(mode);
        // `V` scales each axis on its own: unlink After Effects' Scale.
        output.transform.scale_unconstrained = scale_unconstrained;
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
            position_expression: loop_expression(&loop_windows[0]),
            opacity_expression: loop_expression(&loop_windows[4]),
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
            anchor_expression: loop_expression(&loop_windows[1]),
            scale_expression: loop_expression(&loop_windows[2]),
            rotation_expression: loop_expression(&loop_windows[3]),
            // `V` scales each axis on its own: unlink After Effects' Scale.
            scale_unconstrained,
        };
        if let Some(animation) = sprite.animation {
            let remap = self.time_remap_property(
                animation,
                output.in_ms,
                output.out_ms.unwrap_or(self.duration_ms),
            );
            output.extra_properties.push(remap);
        }
        if let Some(effect) = self.color_gain_effect(sprite, (width, height)) {
            output.effects.push(effect);
        }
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

    fn time_remap_property(
        &self,
        animation: osb_runtime::storyboarding::AnimationMeta,
        in_ms: f64,
        out_ms: f64,
    ) -> PropertySpec {
        let count = animation.frame_count.max(1) as u32;
        let delay_ms = animation.frame_delay.max(0.001);
        let delay_s = delay_ms / 1000.0;
        let cycle_s = f64::from(count) * delay_s;
        let (_, _, actual_fps) = sequence_frame_rate(delay_ms);
        let sample = if animation.loop_type.name() == "LoopForever" {
            format!(
                "(Math.floor((Math.max(time - inPoint, 0) % {cycle_s:.9}) / {delay_s:.9}) + 0.25) / {actual_fps:.12}"
            )
        } else {
            format!(
                "(Math.min(Math.floor(Math.max(time - inPoint, 0) / {delay_s:.9}), {last}) + 0.25) / {actual_fps:.12}",
                last = count.saturating_sub(1)
            )
        };
        let mut prop = PropertySpec::keyed_scalar(
            "ADBE Time Remapping",
            vec![
                KeyframeSpec::linear(in_ms, vec![0.0]),
                KeyframeSpec::linear(out_ms.max(in_ms + 1.0), vec![cycle_s]),
            ],
        );
        prop.expression = Some(sample);
        prop
    }

    fn color_gain_effect(
        &self,
        sprite: &OsbSprite,
        texture_size: (f64, f64),
    ) -> Option<EffectInstance> {
        let command_kind = |kind: CommandType| {
            sprite
                .commands()
                .get(&kind)
                .is_some_and(|commands| !commands.is_empty())
                || sprite
                    .loops()
                    .iter()
                    .any(|group| group.commands().get(&kind).is_some_and(|c| !c.is_empty()))
                || sprite
                    .triggers()
                    .iter()
                    .any(|group| group.commands().get(&kind).is_some_and(|c| !c.is_empty()))
        };
        let initial = sprite.initial_color;
        let non_white = (initial.r - 1.0).abs() > 1e-9
            || (initial.g - 1.0).abs() > 1e-9
            || (initial.b - 1.0).abs() > 1e-9
            || (initial.a - 1.0).abs() > 1e-9;
        if !non_white && !command_kind(CommandType::Color) && !command_kind(CommandType::ColorHsb) {
            return None;
        }
        // osu! storyboard colour commands multiply the texture by RGB. Use
        // After Effects' native per-channel Gamma/Pedestal/Gain effect with
        // gamma 1 / pedestal 0 so white masks, grayscale glows and coloured
        // artwork all tint correctly while keeping their alpha and shading.
        let mut effect = EffectInstance::new("ADBE Gamma/Pedestal/Gain2", "Gamma/Pedestal/Gain");
        effect.definitions = gain_effect_definitions();
        effect.params.push(EffectParamValue::new(
            "ADBE Gamma/Pedestal/Gain2-0000",
            vec![0.0],
        ));
        let channel =
            |match_name: &str, channel: Channel, initial_value: f64| -> EffectParamValue {
                let mut keys = self.channel_keys(sprite, channel, &[initial_value], texture_size);
                if keys.is_empty() {
                    // Keep a single key for sprites whose initial colour is
                    // non-white so the native animated effect stream stays valid.
                    keys.push(KeyframeSpec::linear(0.0, vec![initial_value]));
                }
                let values = keys
                    .first()
                    .map(|key| key.value.clone())
                    .unwrap_or_else(|| vec![initial_value]);
                EffectParamValue::new(match_name, values).with_keyframes(keys)
            };
        effect.params.push(channel(
            "ADBE Gamma/Pedestal/Gain2-0004",
            Channel::ColorRed,
            initial.r,
        ));
        effect.params.push(channel(
            "ADBE Gamma/Pedestal/Gain2-0007",
            Channel::ColorGreen,
            initial.g,
        ));
        effect.params.push(channel(
            "ADBE Gamma/Pedestal/Gain2-0010",
            Channel::ColorBlue,
            initial.b,
        ));
        Some(effect)
    }

    fn sample_layer(&mut self, layer: &ImportPlanLayer, source_id: u32) -> LayerSpec {
        let start = layer
            .sample
            .as_ref()
            .map(|sample| sample.time.max(0.0))
            .unwrap_or(0.0);
        self.audio_layer(&layer.name, source_id, start)
    }

    /// Picks the sprite's loops that stay loops in After Effects and returns
    /// the sprite with those loops cut to one iteration, plus each transform
    /// channel's loop windows (`[first iteration start, period, end]`, ms) in
    /// [`LOOP_CHANNELS`] order. A loop qualifies when it plays at least twice,
    /// holds no `P`/colour/anchor commands (flips, the colour effect and the
    /// origin anchor cannot carry the expression) and no other command or loop drives its channels
    /// within its time range, so folding the keyed iteration back into an
    /// `L` group reproduces the storyboard.
    fn loop_expressions(&self, sprite: &OsbSprite) -> (Option<OsbSprite>, [Vec<[f64; 3]>; 5]) {
        let mut windows: [Vec<[f64; 3]>; 5] = Default::default();
        if !self.options.loop_expressions.unwrap_or(true) || sprite.loops().is_empty() {
            return (None, windows);
        }
        let loops = sprite.loops();
        let window = |group: &osb_runtime::storyboarding::Loop| {
            let start = group.start_time + group.commands_start();
            let span = group.iteration_span();
            (start, span, start + span * f64::from(group.iterations()))
        };
        let touches = |group: &osb_runtime::storyboarding::Loop, channel: Channel| {
            group
                .commands()
                .iter()
                .any(|(kind, commands)| !commands.is_empty() && command_matches(*kind, channel))
        };
        let mut chosen = Vec::new();
        for (index, group) in loops.iter().enumerate() {
            let (start, span, end) = window(group);
            if group.iterations() < 2 || span.is_nan() || span <= 0.0 || !end.is_finite() {
                continue;
            }
            let unsupported = group.commands().iter().any(|(kind, commands)| {
                !commands.is_empty()
                    && matches!(
                        kind,
                        CommandType::Parameter
                            | CommandType::Color
                            | CommandType::ColorHsb
                            | CommandType::Anchor
                    )
            });
            if unsupported {
                continue;
            }
            let channels: Vec<usize> = (0..LOOP_CHANNELS.len())
                .filter(|&channel| touches(group, LOOP_CHANNELS[channel]))
                .collect();
            if channels.is_empty() {
                continue;
            }
            let overlaps = |from: f64, to: f64| from <= end && to >= start;
            let clash = channels.iter().any(|&channel| {
                let channel = LOOP_CHANNELS[channel];
                let commands = sprite.commands().iter().any(|(kind, commands)| {
                    command_matches(*kind, channel)
                        && commands
                            .iter()
                            .any(|command| overlaps(command.start_time, command.end_time))
                });
                let other_loops = loops.iter().enumerate().any(|(other, group)| {
                    other != index && touches(group, channel) && {
                        let (from, _, to) = window(group);
                        overlaps(from, to)
                    }
                });
                commands || other_loops
            });
            if clash {
                continue;
            }
            for channel in channels {
                windows[channel].push([start, span, end]);
            }
            chosen.push((index, start + span));
        }
        if chosen.is_empty() {
            return (None, windows);
        }
        let mut reduced = sprite.clone();
        for (index, first_end) in chosen {
            let group = &mut reduced.loops_mut()[index];
            group.count = 1;
            group.end_time = first_end;
        }
        (Some(reduced), windows)
    }

    fn channel_keys(
        &self,
        sprite: &OsbSprite,
        channel: Channel,
        defaults: &[f64],
        texture_size: (f64, f64),
    ) -> Vec<KeyframeSpec> {
        let events = self.channel_events(sprite, channel);
        if events.is_empty() {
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

        // Values are read at the exact command times and only the keys are
        // snapped to frame units: reading at the snapped time can land past a
        // step (an instant command), which hid the step and made the hold
        // before it look eased, so it was sampled at every frame. A key takes
        // the value just after its event when it jumps there: at a loop
        // restart the ending iteration's command is still active at its end
        // time, so the value *at* the event is the old one.
        // Each key keeps the exact time its value was read at, so the
        // linearity test below is not thrown off by frame snapping.
        let mut keys: BTreeMap<i32, Vec<f64>> = BTreeMap::new();
        let mut exact: BTreeMap<i32, f64> = BTreeMap::new();
        let mut previous: Option<(f64, f64)> = None;
        for (unit, (first, last)) in events {
            let time = units_to_ms(unit);
            let at = value_at(last);
            let after = value_at(last + 0.001);
            let (right, right_time) = if values_close(&at, &after) {
                (at, last)
            } else {
                (after, last + 0.001)
            };
            // Before its first command a sprite holds that command's start
            // value (osu!), so a first command that jumps (`F,0,t,,0,0.75`)
            // needs the start value held up to it, or After Effects would
            // show the jumped-to value from the layer's start.
            let (floor_time, before_time) = match previous {
                Some((previous_time, previous_last)) => {
                    (previous_time, (first - 0.001).max(previous_last))
                }
                None => (0.0, first - 0.001),
            };
            let before = value_at(before_time);
            if !values_close(&before, &right) {
                let held_time = (time - offset_ms).max(floor_time);
                let held_unit = self.timebase.units(held_time);
                if held_unit < unit {
                    keys.insert(held_unit, before);
                    exact.insert(held_unit, before_time);
                }
            }
            keys.insert(unit, right);
            exact.insert(unit, right_time);
            previous = Some((time, last));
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
            let exact_start = exact.get(start_unit).copied().unwrap_or(start_ms);
            let exact_end = exact.get(end_unit).copied().unwrap_or(end_ms);
            // The quarter points too: `InOut*` easings are point-symmetric,
            // so their midpoint alone matches a straight line.
            let eased = [0.25, 0.5, 0.75].iter().any(|fraction| {
                let sampled = value_at(exact_start + (exact_end - exact_start) * fraction);
                let linear: Vec<f64> = start_value
                    .iter()
                    .zip(end_value.iter())
                    .map(|(a, b)| a + (b - a) * fraction)
                    .collect();
                !values_close(&sampled, &linear)
            });
            if !eased {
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

    /// The channel's command start/end times by frame unit, with the first
    /// and last exact time (ms) that snapped to each unit.
    fn channel_events(&self, sprite: &OsbSprite, channel: Channel) -> BTreeMap<i32, (f64, f64)> {
        let mut units: BTreeMap<i32, (f64, f64)> = BTreeMap::new();
        let mut add = |time_ms: f64| {
            if !time_ms.is_finite() {
                return;
            }
            let time_ms = time_ms.clamp(0.0, self.duration_ms);
            units
                .entry(self.timebase.units(time_ms))
                .and_modify(|(first, last)| {
                    *first = first.min(time_ms);
                    *last = last.max(time_ms);
                })
                .or_insert((time_ms, time_ms));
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
    ColorRed,
    ColorGreen,
    ColorBlue,
}

/// A layer group composition's name for progress messages: `(Overlay) My
/// Storyboard` reads `(Overlay)`, since every group repeats the storyboard name.
fn short_group_name(name: &str) -> &str {
    match name.strip_prefix('(').and_then(|rest| rest.find(')')) {
        Some(end) => &name[..end + 2],
        None => name,
    }
}

/// The transform channels a loop expression can drive, in the order of
/// [`Assembler::loop_expressions`]' windows.
const LOOP_CHANNELS: [Channel; 5] = [
    Channel::Position,
    Channel::Anchor,
    Channel::Scale,
    Channel::Rotation,
    Channel::Opacity,
];

use osb_runtime::import::LOOP_EXPRESSION_TAG;

/// The expression replaying the keyed first iteration of each loop window
/// (`[first iteration start, period, end]`, ms) the way the runtime samples
/// loops: from the second iteration until the end, the value is the first
/// iteration's at the same phase.
fn loop_expression(windows: &[[f64; 3]]) -> Option<String> {
    if windows.is_empty() {
        return None;
    }
    let list = windows
        .iter()
        .map(|[start, span, end]| format!("[{start},{span},{end}]"))
        .collect::<Vec<_>>()
        .join(",");
    Some(format!(
        "{LOOP_EXPRESSION_TAG} [{list}]\nvar L=[{list}],t=time*1000,v=value;\nfor(var i=0;i<L.length;i++){{var l=L[i];if(t>=l[0]+l[1]&&t<l[2]){{v=valueAtTime((l[0]+(t-l[0])%l[1])/1000);break;}}}}\nv"
    ))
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
        Channel::ColorRed | Channel::ColorGreen | Channel::ColorBlue => {
            matches!(kind, CommandType::Color | CommandType::ColorHsb)
        }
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
        Channel::ColorRed => vec![sprite.color_at(time).r],
        Channel::ColorGreen => vec![sprite.color_at(time).g],
        Channel::ColorBlue => vec![sprite.color_at(time).b],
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

fn sequence_frame_rate(frame_delay_ms: f64) -> (u32, u16, f64) {
    let delay = frame_delay_ms.max(0.001);
    let fps = (1000.0 / delay).clamp(0.0, f64::from(u32::MAX));
    let fixed = (fps * 65536.0).round() as u64;
    let integer = (fixed >> 16).min(u64::from(u32::MAX)) as u32;
    let fraction = (fixed & 0xffff) as u16;
    let actual = f64::from(integer) + f64::from(fraction) / 65536.0;
    (integer, fraction, actual)
}

fn frame_delay_rational(count: u32, frame_delay_ms: f64) -> (u32, u32) {
    // Exact microsecond rational reduced to 32-bit terms: `count * delayMs`.
    let total_us = (f64::from(count.max(1)) * frame_delay_ms.max(0.001) * 1000.0)
        .round()
        .clamp(1.0, f64::from(u32::MAX)) as u64;
    let mut numerator = total_us;
    let mut denominator = 1_000_000u64;
    let gcd = |mut a: u64, mut b: u64| {
        while b != 0 {
            let rem = a % b;
            a = b;
            b = rem;
        }
        a.max(1)
    };
    let divisor = gcd(numerator, denominator);
    numerator /= divisor;
    denominator /= divisor;
    (
        numerator.min(u64::from(u32::MAX)) as u32,
        denominator.min(u64::from(u32::MAX)) as u32,
    )
}

fn gain_effect_definitions() -> Vec<EffectParamDefinition> {
    let fixed =
        |match_name: &str, name: &str, default: f64, min: f64, max: f64| EffectParamDefinition {
            match_name: match_name.to_string(),
            name: name.to_string(),
            kind: EffectParamKind::FixedSlider,
            default: EffectParamDefault::Fixed(default),
            min: Some(min),
            max: Some(max),
        };
    vec![
        EffectParamDefinition {
            match_name: "ADBE Gamma/Pedestal/Gain2-0000".to_string(),
            name: "Input".to_string(),
            kind: EffectParamKind::Layer,
            default: EffectParamDefault::Layer(0),
            min: None,
            max: None,
        },
        fixed(
            "ADBE Gamma/Pedestal/Gain2-0001",
            "Black Stretch",
            1.0,
            1.0,
            4.0,
        ),
        fixed("ADBE Gamma/Pedestal/Gain2-0002", "Red Gamma", 1.0, 0.0, 3.0),
        fixed(
            "ADBE Gamma/Pedestal/Gain2-0003",
            "Red Pedestal",
            0.0,
            -2.0,
            2.0,
        ),
        fixed("ADBE Gamma/Pedestal/Gain2-0004", "Red Gain", 1.0, -2.0, 2.0),
        fixed(
            "ADBE Gamma/Pedestal/Gain2-0005",
            "Green Gamma",
            1.0,
            0.0,
            3.0,
        ),
        fixed(
            "ADBE Gamma/Pedestal/Gain2-0006",
            "Green Pedestal",
            0.0,
            -2.0,
            2.0,
        ),
        fixed(
            "ADBE Gamma/Pedestal/Gain2-0007",
            "Green Gain",
            1.0,
            -2.0,
            2.0,
        ),
        fixed(
            "ADBE Gamma/Pedestal/Gain2-0008",
            "Blue Gamma",
            1.0,
            0.0,
            3.0,
        ),
        fixed(
            "ADBE Gamma/Pedestal/Gain2-0009",
            "Blue Pedestal",
            0.0,
            -2.0,
            2.0,
        ),
        fixed(
            "ADBE Gamma/Pedestal/Gain2-0010",
            "Blue Gain",
            1.0,
            -2.0,
            2.0,
        ),
    ]
}

/// Whether a sprite scales its axes separately (`V` commands, in loops too).
fn uses_vector_scale(sprite: &OsbSprite) -> bool {
    let vector = |kind: &CommandType| *kind == CommandType::ScaleVec;
    sprite
        .commands()
        .iter()
        .any(|(kind, list)| vector(kind) && !list.is_empty())
        || sprite.loops().iter().any(|group| {
            group
                .commands()
                .iter()
                .any(|(kind, list)| vector(kind) && !list.is_empty())
        })
}

/// After Effects' Draft layer quality (`ldta` quality `1`): nearest-neighbour.
const DRAFT_QUALITY: u8 = 1;
/// After Effects' Best layer quality (`ldta` quality `2`): bilinear/bicubic.
const BEST_QUALITY: u8 = 2;

/// The layer quality a plan sampling mode writes: Draft for `draft`, Best for
/// the smooth filters.
fn ae_quality(mode: SamplingMode) -> u8 {
    match mode {
        SamplingMode::Draft => DRAFT_QUALITY,
        SamplingMode::Bilinear | SamplingMode::Bicubic => BEST_QUALITY,
    }
}

/// Maps the export plan's sampling mode to the `.aep` layer sampling flag
/// (`draft` uses the default bilinear flag; Draft quality ignores it).
fn ae_sampling(mode: SamplingMode) -> osb_ae::LayerSamplingMode {
    match mode {
        SamplingMode::Draft | SamplingMode::Bilinear => osb_ae::LayerSamplingMode::Bilinear,
        SamplingMode::Bicubic => osb_ae::LayerSamplingMode::Bicubic,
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
        // After Effects' JPEG importer code (its `sspc`/`opti` fourcc).
        "jpg" | "jpeg" => "ZPEG".to_string(),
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

/// Marks an imported storyboard's main composition (osb-toolkit's importer
/// treats a comp with this marker as a structured `(Main)` composition).
pub(crate) const IMPORTED_MARKER: &str = "AeToOsb.imported";
/// Marks where the mapset audio starts, on every comp holding the audio layer.
pub(crate) const AUDIO_MARKER: &str = "AeToOsb.audio";
/// Marks the start of the beatmap's hit objects.
pub(crate) const START_MARKER: &str = "AeToOsb.start";
/// Marks the end of the beatmap's hit objects.
pub(crate) const END_MARKER: &str = "AeToOsb.end";

/// The `AeToOsb.imported` marker at the start of the main composition. Its
/// cue-point parameters carry the mapset folder plus the caller's
/// `markerParams`, so a host can list imported storyboards from the project.
fn imported_marker(options: &AeBuildOptions) -> MarkerSpec {
    let mut marker = MarkerSpec::new(0.0, IMPORTED_MARKER);
    if let Some(mapset) = options
        .mapset_path
        .as_deref()
        .filter(|path| !path.is_empty())
    {
        marker
            .cue_params
            .push(("mapset".into(), mapset.replace('\\', "/")));
    }
    for (key, value) in &options.marker_params {
        if key != "mapset" || marker.cue_params.is_empty() {
            marker.cue_params.push((key.clone(), value.clone()));
        }
    }
    marker
}

/// Beatmap section markers (`kiai`, `break`).
pub(crate) const KIAI_MARKER: &str = "kiai";
pub(crate) const BREAK_MARKER: &str = "break";
/// Sections shorter than this get a marker without a comment.
const SECTION_LABEL_MIN_MS: f64 = 3000.0;
/// After Effects label indices (default label order).
const LABEL_LAVENDER: u8 = 5;
const LABEL_FUCHSIA: u8 = 13;

/// What the import markers need from the beatmap (all in beatmap ms).
#[derive(Debug, Default, Clone, PartialEq)]
pub(crate) struct BeatmapTimeline {
    /// The first hit object's start and the last hit object's end.
    pub range: Option<(f64, f64)>,
    /// Kiai sections (`start`, `end`).
    pub kiai: Vec<(f64, f64)>,
    /// Breaks (`start`, `end`).
    pub breaks: Vec<(f64, f64)>,
    /// Editor bookmarks (`[Editor] Bookmarks`).
    pub bookmarks: Vec<f64>,
}

impl BeatmapTimeline {
    fn read(path: &str) -> Option<Self> {
        let beatmap = osb_runtime::mapset::parse_osu_file(path).ok()?;
        Some(Self::of(&beatmap))
    }

    pub(crate) fn of(beatmap: &osb_runtime::mapset::Beatmap) -> Self {
        let start = beatmap
            .hit_objects
            .iter()
            .map(|object| object.start_time)
            .filter(|time| time.is_finite())
            .fold(f64::INFINITY, f64::min);
        let end = beatmap
            .hit_objects
            .iter()
            .map(|object| object.end_time.max(object.start_time))
            .filter(|time| time.is_finite())
            .fold(f64::NEG_INFINITY, f64::max);
        let range = (start.is_finite() && end.is_finite()).then_some((start, end));

        // Kiai toggles on the timing points; one still open closes at the last
        // hit object's end.
        let mut points: Vec<_> = beatmap
            .timing_points
            .iter()
            .filter(|point| point.time.is_finite())
            .collect();
        points.sort_by(|a, b| a.time.total_cmp(&b.time));
        let mut kiai = Vec::new();
        let mut open: Option<f64> = None;
        for point in points {
            match (open, point.is_kiai) {
                (None, true) => open = Some(point.time),
                (Some(from), false) => {
                    if point.time > from {
                        kiai.push((from, point.time));
                    }
                    open = None;
                }
                _ => {}
            }
        }
        if let (Some(from), Some((_, last))) = (open, range) {
            if last > from {
                kiai.push((from, last));
            }
        }

        let breaks = beatmap
            .breaks
            .iter()
            .filter(|item| item.end_time > item.start_time)
            .map(|item| (item.start_time, item.end_time))
            .collect();
        let bookmarks = beatmap
            .bookmarks
            .iter()
            .copied()
            .filter(|time| time.is_finite())
            .collect();
        BeatmapTimeline {
            range,
            kiai,
            breaks,
            bookmarks,
        }
    }
}

/// A section marker spanning `from..to`, labelled, with `comment` only when the
/// section lasts at least three seconds.
fn section_marker(from: f64, to: f64, comment: &str, label: u8) -> MarkerSpec {
    let duration = (to - from).max(0.0);
    let text = if duration >= SECTION_LABEL_MIN_MS {
        comment
    } else {
        ""
    };
    let mut marker = MarkerSpec::new(from.max(0.0), text);
    marker.duration_ms = duration;
    marker.label = label;
    marker
}

/// Sort markers by time and merge those at the same time: After Effects keeps
/// one marker per time. Comments join with `;` (`AeToOsb.imported;AeToOsb.audio`),
/// the longest duration and its label win, and cue-point parameters combine.
pub(crate) fn merge_markers(mut markers: Vec<MarkerSpec>) -> Vec<MarkerSpec> {
    markers.sort_by(|a, b| a.time_ms.total_cmp(&b.time_ms));
    let mut merged: Vec<MarkerSpec> = Vec::with_capacity(markers.len());
    for marker in markers {
        match merged.last_mut() {
            Some(last) if (last.time_ms - marker.time_ms).abs() < 0.5 => {
                if !marker.comment.is_empty() {
                    // Keep `AeToOsb.imported` first: importers match it as a prefix.
                    last.comment = if last.comment.is_empty() {
                        marker.comment
                    } else if marker.comment.starts_with(IMPORTED_MARKER) {
                        format!("{};{}", marker.comment, last.comment)
                    } else {
                        format!("{};{}", last.comment, marker.comment)
                    };
                }
                if marker.duration_ms > last.duration_ms {
                    last.duration_ms = marker.duration_ms;
                    last.label = marker.label;
                }
                for param in marker.cue_params {
                    if !last.cue_params.iter().any(|(key, _)| *key == param.0) {
                        last.cue_params.push(param);
                    }
                }
            }
            _ => merged.push(marker),
        }
    }
    merged
}

/// The import markers of a comp, in composition time (beatmap time + the audio
/// start): `AeToOsb.audio`, `AeToOsb.start`/`AeToOsb.end` and the `kiai` /
/// `break` sections.
struct TimingMarkers {
    audio_start: Option<f64>,
    /// Add the beatmap's bookmarks as comment-less markers.
    bookmarks: bool,
    offset: f64,
    timeline: BeatmapTimeline,
}

impl TimingMarkers {
    fn new(plan: &ImportPlan, options: &AeBuildOptions) -> Self {
        let audio_start = plan.audio.as_ref().map(|audio| audio.time);
        let timeline = options
            .beatmap_path
            .as_deref()
            .filter(|path| !path.is_empty())
            .and_then(BeatmapTimeline::read)
            .unwrap_or_default();
        TimingMarkers {
            audio_start,
            bookmarks: options.bookmark_markers.unwrap_or(false),
            offset: audio_start.unwrap_or(plan.time_offset),
            timeline,
        }
    }

    fn at(&self, beatmap_ms: f64) -> f64 {
        (beatmap_ms + self.offset).max(0.0)
    }

    /// Markers for a comp. `audio` when it holds the mapset audio layer, `bounds`
    /// for the `AeToOsb.start`/`AeToOsb.end` markers, plus any `extra` (the main
    /// comp's `AeToOsb.imported`). Every comp gets the kiai and break sections.
    fn for_comp(&self, audio: bool, bounds: bool, extra: Vec<MarkerSpec>) -> Vec<MarkerSpec> {
        let mut markers = extra;
        if let Some(time) = self.audio_start.filter(|_| audio) {
            markers.push(MarkerSpec::new(time.max(0.0), AUDIO_MARKER));
        }
        if let Some((start, end)) = self.timeline.range.filter(|_| bounds) {
            markers.push(MarkerSpec::new(self.at(start), START_MARKER));
            markers.push(MarkerSpec::new(self.at(end), END_MARKER));
        }
        for &(from, to) in &self.timeline.kiai {
            markers.push(section_marker(
                self.at(from),
                self.at(to),
                KIAI_MARKER,
                LABEL_FUCHSIA,
            ));
        }
        for &(from, to) in &self.timeline.breaks {
            markers.push(section_marker(
                self.at(from),
                self.at(to),
                BREAK_MARKER,
                LABEL_LAVENDER,
            ));
        }
        if self.bookmarks {
            for &time in &self.timeline.bookmarks {
                markers.push(MarkerSpec::new(self.at(time), ""));
            }
        }
        merge_markers(markers)
    }
}

/// Assembles the project's items from the plan. The builder owns everything
/// it needs, so the caller can drop the plan before building the chunk tree.
fn assemble_plan(plan: &ImportPlan, options: &AeBuildOptions) -> Result<DocumentBuilder, String> {
    if plan.width <= 0.0
        || plan.height <= 0.0
        || !plan.width.is_finite()
        || !plan.height.is_finite()
    {
        return Err("AfterEffects.buildAep: the plan has invalid composition dimensions".into());
    }
    let mut assembler = Assembler::new(plan, options);
    let timing = TimingMarkers::new(plan, options);
    let width = finite_u16(plan.width, 854);
    let height = finite_u16(plan.height, 480);
    let duration_ms = assembler.duration_ms;

    let layer_folder_id = assembler.id();
    let mut layer_folder_items: Vec<ProjectItem> = Vec::new();
    // Each comp's markers are copied onto the layers that reference it, like
    // After Effects' "Update Markers From Source", so they show in the parent.
    let mut group_comps: Vec<(String, u32, Vec<MarkerSpec>)> = Vec::new();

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
            format!(
                "composition {} · {} layers",
                short_group_name(&group.name),
                group.layers.len()
            ),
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
        let mut sub_comps: Vec<(String, u32, Vec<MarkerSpec>)> = Vec::new();
        for (chunk_index, chunk) in chunks.iter().enumerate().skip(1) {
            let sub_id = assembler.id();
            let sub_name = format!("{} {}", group.name, chunk_index + 1);
            report(
                "build",
                format!(
                    "composition {} {} · {} layers",
                    short_group_name(&group.name),
                    chunk_index + 1,
                    chunk.len()
                ),
            );
            let sub_layers = build_visual_layers(&mut assembler, chunk);
            let mut sub_comp = assembler.composition(width, height, duration_ms, sub_layers);
            sub_comp.markers = timing.for_comp(false, false, Vec::new());
            let sub_markers = sub_comp.markers.clone();
            layer_folder_items.push(ProjectItem::composition(sub_id, sub_name.clone(), sub_comp));
            sub_comps.push((sub_name, sub_id, sub_markers));
        }
        for (name, sub_id, markers) in sub_comps {
            let mut reference = assembler.layer_reference(&name, sub_id);
            reference.markers = markers;
            group_layers_spec.push(reference);
        }
        if let Some(audio) = &plan.audio {
            let audio_id = assembler.audio_footage(&audio.path);
            let audio_name = assembler.display_name(&audio.path);
            group_layers_spec.push(assembler.audio_layer(&audio_name, audio_id, audio.time));
        }
        let mut group_comp = assembler.composition(width, height, duration_ms, group_layers_spec);
        group_comp.markers = timing.for_comp(plan.audio.is_some(), true, Vec::new());
        let group_markers = group_comp.markers.clone();
        layer_folder_items.push(ProjectItem::composition(
            group_id,
            group.name.clone(),
            group_comp,
        ));
        group_comps.push((group.name.clone(), group_id, group_markers));
    }

    let mut samples_comp_id: Option<(u32, Vec<MarkerSpec>)> = None;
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
        let mut comp = assembler.composition(width, height, duration_ms, layers);
        comp.markers = timing.for_comp(plan.audio.is_some(), true, Vec::new());
        samples_comp_id = Some((comp_id, comp.markers.clone()));
        layer_folder_items.push(ProjectItem::composition(
            comp_id,
            plan.structure.samples_name.clone(),
            comp,
        ));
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
    if let Some((samples_id, markers)) = samples_comp_id {
        let name = plan.structure.samples_name.clone();
        let mut reference = assembler.layer_reference(&name, samples_id);
        reference.markers = markers;
        // The hit-sound samples are meant to be heard with the storyboard.
        reference.audio_enabled = true;
        main_layers.push(reference);
    }
    for (name, comp_id, markers) in group_comps.iter().rev() {
        let mut reference = assembler.layer_reference(name, *comp_id);
        reference.markers = markers.clone();
        reference.audio_enabled = false;
        main_layers.push(reference);
    }
    if let Some(audio) = &plan.audio {
        let audio_id = assembler.audio_footage(&audio.path);
        let audio_name = assembler.display_name(&audio.path);
        let layer = assembler.audio_layer(&audio_name, audio_id, audio.time);
        main_layers.push(layer);
    }
    let mut main_comp = assembler.composition(width, height, duration_ms, main_layers);
    main_comp.markers = timing.for_comp(plan.audio.is_some(), true, vec![imported_marker(options)]);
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
    Ok(builder)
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
            let visual =
                assembler.visual_layer(layer, &runtime, source_id, texture_width, texture_height);
            let out_ms = visual.out_ms.unwrap_or(assembler.duration_ms);
            let runs = super::aep_blend::blend_runs(&runtime, visual.in_ms, out_ms);
            // AE blend modes are not keyframable: one layer per additive run.
            for (index, (start, end, mode)) in runs.iter().copied().enumerate() {
                let mut piece = visual.clone();
                if runs.len() > 1 {
                    if index > 0 {
                        piece.id = assembler.id();
                        piece.markers.clear();
                    }
                    piece.in_ms = start;
                    piece.out_ms = Some(end);
                }
                piece.blend_mode = mode;
                output.push(piece);
            }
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

pub(crate) fn build_aep_file_typed(request: AeBuildAepFileRequest) -> String {
    let path = request.path;
    if path.trim().is_empty() {
        return crate::error_json("AfterEffects.buildAepFile requires `path`");
    }
    let builder = match plan_builder(AeBuildAepRequest {
        storyboard: request.storyboard,
        plan: request.plan,
        options: request.options,
    }) {
        Ok(builder) => builder,
        Err(error) => return crate::error_json(&error),
    };
    // Compositions are encoded as they are built, so the specs and a full
    // chunk tree are never held together; the file streams from the result.
    let document = match builder.build_compact() {
        Ok(document) => document,
        Err(error) => return crate::error_json(&format!("AfterEffects.buildAep: {error}")),
    };
    super::after_effects::write_document_file(document, path)
}

pub(super) fn build_aep_file_request(value: &serde_json::Value) -> String {
    match super::parse_request::<AeBuildAepFileRequest>(value) {
        Ok(request) => build_aep_file_typed(request),
        Err(error) => crate::error_json(&error),
    }
}

pub(crate) fn build_aep_file_request_str(request: &str) -> String {
    match serde_json::from_str::<AeBuildAepFileRequest>(request) {
        Ok(request) => build_aep_file_typed(request),
        Err(error) => crate::error_json(&error.to_string()),
    }
}

pub(crate) fn build_aep_typed(request: AeBuildAepRequest) -> Result<AeDocument, String> {
    plan_builder(request)?
        .build()
        .map_err(|error| format!("AfterEffects.buildAep: {error}"))
}

/// The document builder for a request's plan (or storyboard), with the plan
/// already freed.
fn plan_builder(request: AeBuildAepRequest) -> Result<osb_ae::DocumentBuilder, String> {
    let options = request.options.unwrap_or_default();
    let plan = match (request.plan, request.storyboard) {
        (Some(plan), _) => plan,
        (None, Some(storyboard)) => {
            let runtime = storyboard.to_runtime();
            let mut plan_options = options.plan_options.clone().unwrap_or_default();
            if plan_options
                .mapset_path
                .as_deref()
                .map(str::trim)
                .unwrap_or("")
                .is_empty()
            {
                plan_options.mapset_path = options.mapset_path.clone();
            }
            let planned = osb_runtime::import::plan_owned(runtime, &plan_options);
            ImportPlan::from(&planned)
        }
        (None, None) => {
            return Err("AfterEffects.buildAep requires `storyboard` or `plan`".to_string())
        }
    };
    let builder = assemble_plan(&plan, &options)?;
    // The plan can be as large as the project: free it before the chunk tree.
    drop(plan);
    Ok(builder)
}

#[cfg(test)]
mod marker_tests {
    use super::*;

    #[test]
    fn labels_sections_and_drops_short_section_text() {
        let kiai = section_marker(1000.0, 4000.0, KIAI_MARKER, LABEL_FUCHSIA);
        assert_eq!(
            (kiai.comment.as_str(), kiai.duration_ms, kiai.label),
            ("kiai", 3000.0, 13)
        );
        let short = section_marker(1000.0, 3999.0, BREAK_MARKER, LABEL_LAVENDER);
        assert_eq!(
            (short.comment.as_str(), short.duration_ms, short.label),
            ("", 2999.0, 5)
        );
    }

    #[test]
    fn bookmarks_become_comment_less_markers_only_when_opted_in() {
        let timeline = BeatmapTimeline {
            bookmarks: vec![1000.0, 2500.0],
            ..Default::default()
        };
        let markers = |bookmarks: bool| {
            TimingMarkers {
                audio_start: None,
                bookmarks,
                offset: 0.0,
                timeline: timeline.clone(),
            }
            .for_comp(false, false, Vec::new())
        };
        assert!(markers(false).is_empty());
        let on = markers(true);
        assert_eq!(on.len(), 2);
        assert_eq!((on[0].time_ms, on[0].comment.as_str()), (1000.0, ""));
        assert_eq!(on[1].time_ms, 2500.0);
    }

    #[test]
    fn merges_markers_at_the_same_time_keeping_imported_first() {
        let mut imported = MarkerSpec::new(0.0, IMPORTED_MARKER);
        imported.cue_params = vec![("mapset".into(), "C:/Songs/1".into())];
        let merged = merge_markers(vec![
            MarkerSpec::new(5000.0, END_MARKER),
            section_marker(0.0, 8000.0, KIAI_MARKER, LABEL_FUCHSIA),
            MarkerSpec::new(0.0, AUDIO_MARKER),
            imported,
        ]);
        assert_eq!(merged.len(), 2);
        assert_eq!(merged[0].comment, "AeToOsb.imported;kiai;AeToOsb.audio");
        assert_eq!((merged[0].duration_ms, merged[0].label), (8000.0, 13));
        assert_eq!(
            merged[0].cue_params,
            vec![("mapset".into(), "C:/Songs/1".into())]
        );
        assert_eq!(merged[1].comment, END_MARKER);
    }
}

#[cfg(test)]
mod keyframe_tests {
    use super::*;

    fn keys_for(osb: &str, channel: Channel) -> Vec<KeyframeSpec> {
        let response = crate::exec(
            &serde_json::json!({ "op": "ImportPlan.create", "text": osb, "options": { "detectLoops": false } })
                .to_string(),
        );
        let plan: ImportPlan = serde_json::from_str(&response).unwrap();
        let options = AeBuildOptions {
            fps: Some(60.0),
            keyframe_offset_ms: Some(17.0),
            ..Default::default()
        };
        let assembler = Assembler::new(&plan, &options);
        let sprite = plan.layers[0].sprite.as_ref().unwrap().to_runtime();
        assembler.channel_keys(&sprite, channel, &[0.0, 0.0, 0.0], (100.0, 100.0))
    }

    #[test]
    fn a_hold_ending_in_an_off_frame_step_is_two_keys_not_frame_samples() {
        // 208612 ms is not on a 60 fps frame: the step to 0 snaps a few ms later.
        let keys = keys_for(
            "[Events]\nSprite,Background,Centre,\"p.png\",0,0\n F,0,1000,2000,0,0.9\n F,0,208612,,0,0\n",
            Channel::Opacity,
        );
        assert!(keys.len() <= 5, "{} keys", keys.len());
        let held = keys.iter().rev().nth(1).unwrap();
        assert!((held.value[0] - 90.0).abs() < 1e-6, "{held:?}");
        assert_eq!(keys.last().unwrap().value[0], 0.0);
    }

    #[test]
    fn a_first_command_that_jumps_holds_its_start_value_before_it() {
        // Visible from 0 (the `V`), but osu! keeps the first fade's start
        // value (0) until 84852: without a hold, After Effects shows 0.75.
        let keys = keys_for(
            "[Events]\nSprite,Background,Centre,\"p.png\",320,240\n V,0,0,,854,480\n F,0,84852,,0,0.75\n F,0,84852,86181,0.75,0\n",
            Channel::Opacity,
        );
        assert_eq!(keys[0].value[0], 0.0, "{keys:?}");
        assert!(keys[0].time_ms < 84852.0, "{keys:?}");
        assert!(
            keys.iter().any(|key| (key.value[0] - 75.0).abs() < 1e-6),
            "{keys:?}"
        );
    }

    #[test]
    fn looped_linear_moves_stay_at_their_endpoint_keys() {
        let keys = keys_for(
            "[Events]\nSprite,Background,Centre,\"p.png\",0,0\n L,204112,5\n  M,0,0,11636,271.5992,158.1573,410.1003,300\n",
            Channel::Position,
        );
        // Two keys per iteration plus a held key at each restart.
        assert!(keys.len() <= 16, "{} keys", keys.len());
        let restart = keys
            .iter()
            .find(|key| key.time_ms > 204112.0 + 11636.0 - 1.0)
            .unwrap();
        // Each iteration restarts at the first iteration's start position.
        assert!(
            (restart.value[0] - keys[0].value[0]).abs() < 1e-3,
            "{restart:?}"
        );
    }

    #[test]
    fn composition_references_collapse_so_additive_blends_through() {
        let response = crate::exec(
            &serde_json::json!({ "op": "ImportPlan.create", "text": "[Events]\nSprite,Background,Centre,\"p.png\",0,0\n F,0,0,1000,1\n" })
                .to_string(),
        );
        let plan: ImportPlan = serde_json::from_str(&response).unwrap();
        let options = AeBuildOptions::default();
        let mut assembler = Assembler::new(&plan, &options);
        let reference = assembler.layer_reference("(Background) sb", 7);
        assert!(reference.collapse_transformations);
    }

    #[test]
    fn plan_sampling_mode_sets_sprite_and_reference_layers() {
        let default_response = crate::exec(
            &serde_json::json!({
                "op": "ImportPlan.create",
                "text": "[Events]\nSprite,Background,Centre,\"p.png\",0,0\n F,0,0,1000,1\n"
            })
            .to_string(),
        );
        let default_plan: ImportPlan = serde_json::from_str(&default_response).unwrap();
        assert_eq!(default_plan.sampling, None);
        assert_eq!(
            default_plan.layers[0].sampling,
            Some(SamplingMode::Bilinear)
        );
        let options = AeBuildOptions::default();
        let mut default_assembler = Assembler::new(&default_plan, &options);
        let default_reference = default_assembler.layer_reference("(Background) sb", 7);
        assert_eq!(default_reference.quality, BEST_QUALITY);
        assert_eq!(
            default_reference.sampling,
            osb_ae::LayerSamplingMode::Bilinear
        );
        let default_layer = default_plan.layers[0].clone();
        let default_sprite = default_layer.sprite.as_ref().unwrap().to_runtime();
        let default_visual =
            default_assembler.visual_layer(&default_layer, &default_sprite, 1, 1, 1);
        assert_eq!(default_visual.quality, BEST_QUALITY);
        // The export fallback for a plan without sampling uses the sprite size.
        let mut fallback_layer = default_layer.clone();
        fallback_layer.sampling = None;
        let mut fallback_plan = default_plan.clone();
        fallback_plan.sampling = None;
        let mut fallback_assembler = Assembler::new(&fallback_plan, &options);
        let small = fallback_assembler.visual_layer(&fallback_layer, &default_sprite, 1, 49, 49);
        assert_eq!(small.quality, DRAFT_QUALITY);
        assert_eq!(small.sampling, osb_ae::LayerSamplingMode::Bilinear);
        for (width, height) in [(50, 49), (49, 50), (50, 50)] {
            let fallback =
                fallback_assembler.visual_layer(&fallback_layer, &default_sprite, 1, width, height);
            assert_eq!(fallback.quality, BEST_QUALITY);
            assert_eq!(fallback.sampling, osb_ae::LayerSamplingMode::Bilinear);
        }
        let response = crate::exec(
            &serde_json::json!({
                "op": "ImportPlan.create",
                "text": "[Events]\nSprite,Background,Centre,\"p.png\",0,0\n F,0,0,1000,1\n",
                "options": { "sampling": "bicubic" }
            })
            .to_string(),
        );
        let mut plan: ImportPlan = serde_json::from_str(&response).unwrap();
        assert_eq!(plan.sampling, Some(SamplingMode::Bicubic));
        let options = AeBuildOptions::default();
        let mut assembler = Assembler::new(&plan, &options);
        let reference = assembler.layer_reference("(Background) sb", 7);
        assert_eq!(reference.quality, BEST_QUALITY);
        assert_eq!(reference.sampling, osb_ae::LayerSamplingMode::Bicubic);
        let layer = plan.layers[0].clone();
        let sprite = layer.sprite.as_ref().unwrap().to_runtime();
        let visual = assembler.visual_layer(&layer, &sprite, 1, 1, 1);
        assert_eq!(visual.quality, BEST_QUALITY);
        assert_eq!(visual.sampling, osb_ae::LayerSamplingMode::Bicubic);
        // A layer's own sampling mode overrides the composition's.
        plan.layers[0].sampling = Some(SamplingMode::Bilinear);
        let visual = assembler.visual_layer(&plan.layers[0], &sprite, 1, 1, 1);
        assert_eq!(visual.sampling, osb_ae::LayerSamplingMode::Bilinear);
    }

    #[test]
    fn every_easing_is_keyed_with_its_shape() {
        // osu! easing ids 1..=34; ids 0 (linear) stays at two keys.
        for easing in 1..=34 {
            let keys = keys_for(
                &format!(
                    "[Events]\nSprite,Background,Centre,\"p.png\",0,0\n F,{easing},1000,2000,0,1\n"
                ),
                Channel::Opacity,
            );
            assert!(keys.len() > 4, "easing {easing}: {} keys", keys.len());
        }
        let linear = keys_for(
            "[Events]\nSprite,Background,Centre,\"p.png\",0,0\n F,0,1000,2000,0,1\n",
            Channel::Opacity,
        );
        assert!(linear.len() <= 3, "{} keys", linear.len());
    }

    #[test]
    fn fast_short_linear_moves_are_not_frame_sampled() {
        let keys = keys_for(
            "[Events]\nSprite,Background,Centre,\"p.png\",0,0\n M,0,156112,156226,541.1324,219.3396,528.1212,221.4666\n M,0,156226,156339,528.1212,221.4666,492.249,227.8938\n",
            Channel::Position,
        );
        assert_eq!(keys.len(), 3, "{keys:?}");
    }
}
