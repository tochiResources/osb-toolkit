//! Storyboard-to-video export.
//!
//! Renders an `.osb` storyboard (plus optional osu! hit objects, skin and
//! replay cursor) frame-by-frame with the runtime compositor and pipes raw RGBA
//! frames into `ffmpeg`, optionally muxing an audio track and embedding the
//! beatmap metadata and thumbnail.

use std::collections::BTreeSet;
use std::io::Write;
use std::path::{Path, PathBuf};
use std::process::{Command, Stdio};

use osb_api::media::{ExportedSegment, MediaInfo, MediaInfoRequest, StoryboardVideoRequest};
use osb_gameplay::hitobjects::{append_gameplay, append_mod_overlays, append_replay_sprites};
use osb_gameplay::hitsounds::collect_hitsounds;
use osb_gameplay::mods::{apply_mods_to_beatmap, scale_beatmap_times, scale_replay_times};
use osb_gameplay::replay::parse_replay_with_offset;
use osb_gameplay::skin::Skin;
use osb_gameplay::types::hitsounds::HitsoundOptions;
use osb_gameplay::types::mods::ActiveMods;
use osb_gameplay::types::options::{ElementToggles, GameplayOptions as CoreGameplayOptions};
use osb_gameplay::types::replay::Replay;
use osb_runtime::assets::{Texture, TextureStore};
use osb_runtime::common::StoryboardField;
use osb_runtime::mapset::Beatmap as RuntimeBeatmap;
use osb_runtime::math::Vec2;
use osb_runtime::render::{render, render_passes, RenderOptions, RenderPass};
use osb_runtime::storyboarding::{import_osb, OsbLayer, OsbSprite, Storyboard};

use crate::hitsounds::render_track as render_hitsound_track;
use crate::mods::{generated_replay, resolve_mods};
use crate::thumbnail::prepare as prepare_thumbnail;
use crate::types::VideoMetadata;

/// A storyboard ready to render frame by frame for a video export. Natively
/// the frames are piped into `ffmpeg`; in WASM the JavaScript host encodes them.
pub struct StoryboardFrames {
    pub(crate) storyboard: Storyboard,
    pub(crate) textures: TextureStore,
    pub(crate) resolution: Vec2,
    pub(crate) width: u32,
    pub(crate) height: u32,
    pub(crate) fps: f64,
    /// Local start time in seconds in the shifted storyboard timeline.
    pub(crate) start: f64,
    /// The pre-roll shift in milliseconds added to every storyboard time.
    pub(crate) shift_ms: f64,
    pub(crate) count: u64,
    /// Beatmap/audio timeline time in seconds that maps to video time zero.
    pub(crate) audio_start: f64,
    pub(crate) audio_rate: f64,
    pub(crate) audio_pitch_shift: bool,
    pub(crate) audio_path: Option<String>,
    pub(crate) metadata: Option<VideoMetadata>,
    pub(crate) thumbnail_path: Option<String>,
    pub(crate) thumbnail_mime_type: Option<String>,
    pub(crate) thumbnail_temp: Option<PathBuf>,
    pub(crate) hitsound_path: Option<String>,
    pub(crate) hitsound_temp: Option<PathBuf>,
    /// GPU compositor options when hardware acceleration is enabled and available.
    pub(crate) gpu: Option<osb_gpu::GpuOptions>,
    /// Flattened composite groups used when gameplay and/or storyboard opacity
    /// is below one; empty for the normal single-pass render.
    pub(crate) parts: Vec<RenderPart>,
}

/// One flattened render group (the storyboard composite or the gameplay
/// composite) with the opacity applied after the group is flattened.
pub(crate) struct RenderPart {
    pub(crate) storyboard: Storyboard,
    pub(crate) opacity: f64,
}

impl Drop for StoryboardFrames {
    fn drop(&mut self) {
        if let Some(temp) = self.thumbnail_temp.take() {
            let _ = osb_core::io::remove_file(temp);
        }
        if let Some(temp) = self.hitsound_temp.take() {
            let _ = osb_core::io::remove_file(temp);
        }
    }
}

impl StoryboardFrames {
    /// Parses the storyboard, loads its textures and builds the beatmap
    /// gameplay/sprites through `osb_core::io`.
    pub fn new(request: &StoryboardVideoRequest) -> Result<Self, String> {
        Self::build(request, true)
    }

    /// Same as [`Self::new`], without preparing metadata/thumbnail media for a
    /// still image or frame-sequence export.
    pub(crate) fn new_without_media(request: &StoryboardVideoRequest) -> Result<Self, String> {
        Self::build(request, false)
    }

    fn build(request: &StoryboardVideoRequest, prepare_media: bool) -> Result<Self, String> {
        osb_core::progress::report("prepare", 0.0, Some(1.0));
        let fps = request.fps.unwrap_or(60.0);
        if !(fps.is_finite() && fps > 0.0) {
            return Err(format!("fps must be above 0, got {fps}"));
        }
        let resolution = Vec2::new(
            request
                .resolution_x
                .unwrap_or(StoryboardField::SIZE_WIDESCREEN.x),
            request.resolution_y.unwrap_or(StoryboardField::HEIGHT),
        );
        let mods = resolve_mods(request)?;
        let audio_rate = mods.rate();
        let time_factor = 1.0 / audio_rate;
        let mut storyboard = Storyboard::new();
        import_osb(&mut storyboard, &request.text);
        // Number of authored storyboard sprites on each layer before any
        // gameplay/replay/mod sprites are appended.
        let authored_layer_counts: Vec<usize> = storyboard
            .layers()
            .map(|layer| layer.sprites().len())
            .collect();
        // Pre-roll is defined by the authored storyboard, not by gameplay
        // sprites (e.g. an approach circle whose fade starts before the song).
        let authored_range = storyboard_range(&storyboard)
            .map(|(start, end)| (start * time_factor, end * time_factor));
        let mut textures = TextureStore::new();
        let mut beatmap = request.beatmap.as_ref().map(|model| model.to_runtime());
        if let Some(map) = beatmap.as_mut() {
            apply_mods_to_beatmap(map, &mods);
        }
        let gameplay_enabled = request.hitobjects.unwrap_or(beatmap.is_some());
        let visual_gameplay = gameplay_enabled && !mods.cinema();
        let hitsounds_enabled = request.hitsounds.unwrap_or(beatmap.is_some());
        let use_skin_hitsounds = request.skin_hitsounds.unwrap_or(false);
        let mut gameplay_options = gameplay_options(request, resolution, mods.clone());
        gameplay_options.time_window = gameplay_window(request, beatmap.as_ref(), audio_rate);
        // osu!'s audio offset moves the whole gameplay clock (storyboard, hit
        // objects and hitsounds) by a constant real-time amount relative to the
        // music (`OffsetCorrectionClock`), so exports keep every visual and
        // hitsound in place and move the music instead.
        let user_audio_offset_ms = gameplay_options.audio_offset;
        gameplay_options.audio_offset = 0.0;
        let mut replay = load_replay(request, beatmap.as_ref())?;
        if replay.is_none() {
            replay = generated_replay(request, beatmap.as_ref(), &mods);
        }
        let has_replay = replay.as_ref().is_some_and(|r| !r.frames.is_empty());
        let visual_replay = has_replay && !mods.cinema();
        let need_skin = (beatmap.is_some()
            && (visual_gameplay || visual_replay || hitsounds_enabled))
            || (beatmap.is_none() && visual_replay);
        let mut skin = if need_skin {
            Some(Skin::load_or_default(request.skin_path.as_deref())?)
        } else {
            None
        };
        if let Some(beatmap_ref) = beatmap.as_ref() {
            if let Some(skin) = skin.as_mut() {
                if visual_gameplay {
                    append_gameplay(
                        &mut storyboard,
                        &mut textures,
                        beatmap_ref,
                        skin,
                        &gameplay_options,
                    );
                }
                if visual_replay {
                    if let Some(replay) = &replay {
                        append_replay_sprites(
                            &mut storyboard,
                            &mut textures,
                            skin,
                            &gameplay_options,
                            replay,
                        );
                    }
                }
            }
        } else if let (Some(replay), Some(skin)) = (&replay, skin.as_mut()) {
            if visual_replay {
                append_replay_sprites(
                    &mut storyboard,
                    &mut textures,
                    skin,
                    &gameplay_options,
                    replay,
                );
            }
        }
        if !mods.cinema() && (mods.flashlight() || mods.blinds()) {
            append_mod_overlays(
                &mut storyboard,
                &mut textures,
                &gameplay_options,
                replay.as_ref(),
            );
        }
        let texture_dir = resource_dir(request);
        osb_core::progress::report("textures", 0.0, Some(1.0));
        load_textures(&storyboard, &texture_dir, &mut textures);

        if (time_factor - 1.0).abs() > 1e-12 {
            storyboard.scale_time(time_factor);
            if let Some(map) = beatmap.as_mut() {
                scale_beatmap_times(map, time_factor);
            }
            if let Some(replay) = replay.as_mut() {
                scale_replay_times(replay, time_factor);
            }
        }

        let content_range = storyboard_range(&storyboard);
        // osu!'s gameplay clock starts at the earliest of zero, the ruleset's
        // gameplay start time (the first object minus `max(2000, preempt)` in
        // osu!standard), the first storyboard event and the first object minus
        // a positive `AudioLeadIn` (`MasterGameplayClockContainer`). Times here
        // are already on the rate-scaled output timeline.
        let (gameplay_start, first_hit_lead_in) = beatmap
            .as_ref()
            .and_then(|map| map.hit_objects.first().map(|object| (map, object)))
            .map(|(map, object)| {
                let preempt = if map.mode == 0 {
                    osb_gameplay::hitobjects::approach_time(map.approach_rate) * time_factor
                } else {
                    0.0
                };
                let gameplay_start = object.start_time - (2000.0 * time_factor).max(preempt);
                let lead_in =
                    (map.audio_lead_in > 0.0).then_some(object.start_time - map.audio_lead_in);
                (Some(gameplay_start), lead_in)
            })
            .unwrap_or((None, None));
        let shift_source = [
            authored_range.map(|(start, _)| start),
            gameplay_start,
            first_hit_lead_in,
        ]
        .into_iter()
        .flatten()
        .fold(f64::INFINITY, f64::min);
        let shift_ms = if shift_source.is_finite() && shift_source < 0.0 {
            -shift_source
        } else {
            0.0
        };
        if shift_ms > 0.0 {
            storyboard.shift_time(shift_ms);
        }
        let shift_seconds = shift_ms / 1000.0;
        let audio_path = resolve_audio(request, beatmap.as_ref());
        let has_audio_timeline = beatmap.is_some() || audio_path.is_some();
        // The beatmap's PreviewTime is in the audio timeline. Map it onto the
        // shifted storyboard timeline with the same pre-roll shift used for
        // lead-in / negative storyboard events.
        let preview_start_ms = beatmap
            .as_ref()
            .and_then(|map| map.resolved_preview_time_ms())
            .map(|preview| (preview + shift_ms).max(0.0));
        let start_ms = if let Some(start) = request.start {
            (start * 1000.0 + shift_ms).max(0.0)
        } else if let Some(preview) = preview_start_ms {
            preview
        } else if has_audio_timeline || shift_ms > 0.0 {
            0.0
        } else {
            content_range
                .map(|(start, _)| start.max(0.0))
                .unwrap_or(0.0)
        };
        let end_ms = if let Some(end) = request.end {
            end * 1000.0 + shift_ms
        } else {
            content_range
                .map(|(_, end)| end + shift_ms)
                .unwrap_or(start_ms + 1000.0 / fps)
        }
        .max(start_ms + 1000.0 / fps);
        let audio_start =
            (start_ms / 1000.0 - shift_seconds - user_audio_offset_ms / 1000.0) * audio_rate;
        // `start_ms`/`end_ms` carry absolute timeline offsets (for example a
        // beatmap PreviewTime in seconds plus a clip duration), so subtract a
        // tiny frame-count tolerance before `ceil` to keep an exact N-frame
        // window from rounding up to N + 1 frames.
        let frame_span = ((end_ms - start_ms) / 1000.0 * fps).max(0.0);
        let count = ((frame_span - 1e-9).ceil() as u64).max(1);
        let metadata = if prepare_media && request.embed_metadata.unwrap_or(beatmap.is_some()) {
            beatmap.as_ref().map(VideoMetadata::from_beatmap)
        } else {
            None
        };
        let hitsound_track = if prepare_media && hitsounds_enabled {
            if let (Some(beatmap_ref), Some(skin_ref)) = (beatmap.as_ref(), skin.as_ref()) {
                let mix = collect_hitsounds(
                    beatmap_ref,
                    skin_ref,
                    &HitsoundOptions {
                        mapset_path: request.mapset_path.clone(),
                        use_skin_hitsounds,
                        audio_offset: 0.0,
                    },
                )?;
                let ffmpeg = request
                    .ffmpeg_path
                    .as_deref()
                    .map(PathBuf::from)
                    .or_else(|| {
                        #[cfg(not(target_arch = "wasm32"))]
                        {
                            crate::tools::ffmpeg(None).ok()
                        }
                        #[cfg(target_arch = "wasm32")]
                        {
                            None
                        }
                    });
                render_hitsound_track(
                    &mix,
                    shift_ms,
                    start_ms,
                    count as f64 / fps,
                    ffmpeg.as_deref(),
                )?
            } else {
                None
            }
        } else {
            None
        };
        let processing_settings = request.processing_settings();
        let resolved_processing =
            osb_runtime::processing::ResolvedProcessing::resolve(&processing_settings);
        let gpu = resolved_processing
            .use_gpu
            .then(|| processing_settings.gpu_options());
        let gameplay_opacity = request.gameplay_opacity.unwrap_or(1.0).clamp(0.0, 1.0);
        let storyboard_opacity = request.storyboard_opacity.unwrap_or(1.0).clamp(0.0, 1.0);
        let parts = if gameplay_opacity < 1.0 || storyboard_opacity < 1.0 {
            build_render_parts(
                &storyboard,
                &authored_layer_counts,
                storyboard_opacity,
                gameplay_opacity,
            )
        } else {
            Vec::new()
        };
        let mut frames = StoryboardFrames {
            storyboard,
            textures,
            resolution,
            width: request.width.max(1),
            height: request.height.max(1),
            fps,
            start: start_ms / 1000.0,
            shift_ms,
            count,
            audio_start,
            audio_rate,
            audio_pitch_shift: mods.pitch_shift(),
            audio_path,
            metadata,
            thumbnail_path: None,
            thumbnail_mime_type: None,
            thumbnail_temp: None,
            hitsound_path: hitsound_track.as_ref().map(|track| track.path.clone()),
            hitsound_temp: hitsound_track.map(|track| track.temp_path),
            gpu,
            parts,
        };
        let want_thumbnail = prepare_media
            && request
                .embed_thumbnail
                .unwrap_or(beatmap.is_some() || request.thumbnail_path.is_some());
        if want_thumbnail {
            let start_ms = frames.start * 1000.0;
            let end_ms = start_ms + frames.count as f64 / frames.fps * 1000.0;
            let width = frames.width;
            let height = frames.height;
            let mut render_at = |time_ms: f64, width: u32, height: u32| -> Vec<u8> {
                frames.render_at(time_ms, width, height)
            };
            if let Some(prepared) = prepare_thumbnail(
                request,
                beatmap.as_ref(),
                shift_ms,
                start_ms,
                end_ms,
                &mut render_at,
                width,
                height,
            )? {
                frames.thumbnail_path = Some(prepared.path);
                frames.thumbnail_mime_type = Some(prepared.mime_type);
                frames.thumbnail_temp = prepared.temp_path;
            }
        }
        Ok(frames)
    }

    pub fn frame_count(&self) -> u64 {
        self.count
    }

    pub fn fps(&self) -> f64 {
        self.fps
    }

    pub fn width(&self) -> u32 {
        self.width
    }

    pub fn height(&self) -> u32 {
        self.height
    }

    /// Seconds into the shifted storyboard the video starts at.
    pub fn start(&self) -> f64 {
        self.start
    }

    /// The beatmap metadata embedded into the video, when present.
    pub fn metadata(&self) -> Option<&VideoMetadata> {
        self.metadata.as_ref()
    }

    /// The prepared embedded thumbnail path, when present.
    pub fn thumbnail_path(&self) -> Option<&str> {
        self.thumbnail_path.as_deref()
    }

    /// The frame at `seconds` on the request's `start`/`end` timeline (the
    /// beatmap/audio timeline) as `width * height * 4` RGBA bytes.
    pub fn render_time(&self, seconds: f64) -> Vec<u8> {
        let time = (seconds * 1000.0 + self.shift_ms).max(0.0);
        self.render_at(time, self.width, self.height)
    }

    /// The exported window, on the request's `start`/`end` timeline.
    pub(crate) fn exported_segment(&self, output: &str) -> ExportedSegment {
        let duration = self.count as f64 / self.fps;
        let start = self.start - self.shift_ms / 1000.0;
        ExportedSegment {
            output: output.to_string(),
            start,
            end: start + duration,
            duration,
            frames: self.count.min(u64::from(u32::MAX)) as u32,
        }
    }

    /// The `index`th frame as `width * height * 4` RGBA bytes.
    pub fn render(&self, index: u64) -> Vec<u8> {
        let time = (self.start + index as f64 / self.fps) * 1000.0;
        self.render_at(time, self.width, self.height)
    }

    fn render_at(&self, time_ms: f64, width: u32, height: u32) -> Vec<u8> {
        render_with_parts(
            &self.storyboard,
            &self.parts,
            &self.textures,
            self.resolution,
            width,
            height,
            time_ms,
            self.gpu.as_ref(),
        )
    }

    /// Whether this export resolved to the GPU compositor.
    pub fn hardware_accelerated(&self) -> bool {
        self.gpu.is_some()
    }

    /// The resolved GPU adapter name, when hardware acceleration is in use.
    pub fn gpu_info(&self) -> Option<String> {
        self.gpu
            .as_ref()
            .and_then(osb_gpu::probe)
            .map(|info| info.display())
    }
}

/// Splits the combined storyboard into flattened storyboard and gameplay
/// composite groups (in draw order), applying each group's opacity when it is
/// blended. Contiguous sprites of the same group are merged into one pass so
/// storyboard sprites can sit both below and above the gameplay layer.
fn build_render_parts(
    storyboard: &Storyboard,
    authored_layer_counts: &[usize],
    storyboard_opacity: f64,
    gameplay_opacity: f64,
) -> Vec<RenderPart> {
    let mut groups: Vec<(bool, Vec<OsbSprite>)> = Vec::new();
    let mut push = |gameplay: bool, sprites: &[OsbSprite]| {
        if sprites.is_empty() {
            return;
        }
        if let Some((last_gameplay, last_sprites)) = groups.last_mut() {
            if *last_gameplay == gameplay {
                last_sprites.extend(sprites.iter().cloned());
                return;
            }
        }
        groups.push((gameplay, sprites.to_vec()));
    };
    for (index, layer) in storyboard.layers().enumerate() {
        let sprites = layer.sprites();
        let authored = authored_layer_counts
            .get(index)
            .copied()
            .unwrap_or(sprites.len())
            .min(sprites.len());
        push(false, &sprites[..authored]);
        push(true, &sprites[authored..]);
    }
    groups
        .into_iter()
        .map(|(gameplay, sprites)| {
            let mut part = Storyboard::new();
            part.layer(OsbLayer::Foreground).replace_sprites(sprites);
            RenderPart {
                storyboard: part,
                opacity: if gameplay {
                    gameplay_opacity
                } else {
                    storyboard_opacity
                },
            }
        })
        .collect()
}

#[allow(clippy::too_many_arguments)]
fn render_with_parts(
    storyboard: &Storyboard,
    parts: &[RenderPart],
    textures: &TextureStore,
    resolution: Vec2,
    width: u32,
    height: u32,
    time_ms: f64,
    gpu: Option<&osb_gpu::GpuOptions>,
) -> Vec<u8> {
    let options = RenderOptions::new(width, height, time_ms).with_gpu(gpu.cloned());
    if parts.is_empty() {
        return render(storyboard, resolution, textures, options);
    }
    let passes: Vec<RenderPass<'_>> = parts
        .iter()
        .map(|part| RenderPass::new(&part.storyboard, part.opacity))
        .collect();
    render_passes(&passes, resolution, textures, options)
}

fn load_replay(
    request: &StoryboardVideoRequest,
    beatmap: Option<&RuntimeBeatmap>,
) -> Result<Option<Replay>, String> {
    let Some(path) = request
        .replay_path
        .as_deref()
        .map(str::trim)
        .filter(|path| !path.is_empty())
    else {
        return Ok(None);
    };
    let bytes = osb_core::io::read(path).map_err(|error| format!("replay: {error}"))?;
    let offset = beatmap
        .map(|map| if map.format_version < 5 { 24.0 } else { 0.0 })
        .unwrap_or(0.0);
    Ok(Some(parse_replay_with_offset(&bytes, offset)?))
}

/// The export window in unscaled beatmap milliseconds, used to skip building
/// hit objects that can never be on screen. Mirrors the `start_ms`/`end_ms`
/// resolution below (request times are audio seconds; rate mods scale the
/// beatmap timeline afterwards). Unbounded sides stay open.
fn gameplay_window(
    request: &StoryboardVideoRequest,
    beatmap: Option<&RuntimeBeatmap>,
    audio_rate: f64,
) -> Option<(f64, f64)> {
    let rate = if audio_rate.is_finite() && audio_rate > 0.0 {
        audio_rate
    } else {
        1.0
    };
    let start = match request.start {
        Some(start) => Some(start * 1000.0 * rate),
        None => beatmap.and_then(|map| map.resolved_preview_time_ms()),
    };
    let end = request.end.map(|end| end * 1000.0 * rate);
    if start.is_none() && end.is_none() {
        return None;
    }
    let start = start
        .filter(|value| value.is_finite())
        .unwrap_or(f64::NEG_INFINITY);
    let end = end
        .filter(|value| value.is_finite())
        .unwrap_or(f64::INFINITY);
    (start <= end).then_some((start, end))
}

fn gameplay_options(
    request: &StoryboardVideoRequest,
    resolution: Vec2,
    mods: ActiveMods,
) -> CoreGameplayOptions {
    let wire = request.gameplay.clone().unwrap_or_default();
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
        follow_points: toggle(elements.follow_points, wire.follow_points),
    };
    let dim = request
        .storyboard_dim
        .or(wire.storyboard_dim)
        .map(|value| if value > 1.0 { value / 100.0 } else { value })
        .unwrap_or(0.0)
        .clamp(0.0, 1.0);
    CoreGameplayOptions {
        layer: wire.layer.unwrap_or(OsbLayer::Foreground),
        scale: if wire.scale > 0.0 { wire.scale } else { 1.0 },
        audio_offset: wire.audio_offset,
        elements: toggles,
        storyboard_dim: dim,
        resolution,
        mods,
        time_window: None,
    }
}

fn resolve_audio(
    request: &StoryboardVideoRequest,
    beatmap: Option<&RuntimeBeatmap>,
) -> Option<String> {
    if let Some(path) = request
        .audio_path
        .as_deref()
        .map(str::trim)
        .filter(|path| !path.is_empty())
    {
        return Some(path.to_string());
    }
    let beatmap = beatmap?;
    let filename = beatmap.audio_filename.trim();
    if filename.is_empty() {
        return None;
    }
    let mut candidates = Vec::new();
    if let Some(mapset) = request
        .mapset_path
        .as_deref()
        .map(str::trim)
        .filter(|path| !path.is_empty())
    {
        candidates.push(mapset_folder(mapset).join(filename));
    }
    if !request.resource_dir.trim().is_empty() {
        candidates.push(Path::new(&request.resource_dir).join(filename));
    }
    candidates.push(PathBuf::from(filename));
    for candidate in candidates {
        if osb_core::io::is_file(&candidate) {
            return Some(candidate.to_string_lossy().into_owned());
        }
    }
    None
}

/// The directory used to resolve storyboard textures: `resourceDir`, falling
/// back to the mapset folder when `resourceDir` is empty.
fn resource_dir(request: &StoryboardVideoRequest) -> String {
    let resource = request.resource_dir.trim();
    if !resource.is_empty() {
        return resource.to_string();
    }
    request
        .mapset_path
        .as_deref()
        .map(str::trim)
        .filter(|path| !path.is_empty())
        .map(|path| mapset_folder(path).to_string_lossy().into_owned())
        .unwrap_or_default()
}

/// Resolves a mapset path (a folder, `.osu` file or `.osz` archive) to its
/// parent directory for sibling asset lookup.
fn mapset_folder(path: &str) -> PathBuf {
    let path = Path::new(path);
    if path
        .extension()
        .is_some_and(|extension| extension.eq_ignore_ascii_case("osu"))
    {
        path.parent().unwrap_or(path).to_path_buf()
    } else {
        path.to_path_buf()
    }
}

/// Renders `request` to a video and returns its metadata.
///
/// The pure-Rust encoders in [`crate::native_video`] cover MP4/MOV (H.264, HEVC, AV1, ProRes)
/// and WebM/Matroska (VP8, VP9, AV1). `ffmpeg` remains the explicit fallback when `ffmpegPath`
/// is set or the requested container/codec combination is not covered natively (for example
/// hardware encoders or embedded thumbnails).
pub fn export_storyboard_video(request: &StoryboardVideoRequest) -> Result<MediaInfo, String> {
    crate::segments::export_files(request, export_storyboard_video_segment)
}

/// Exports one video window and reports it as a segment.
fn export_storyboard_video_segment(
    request: &StoryboardVideoRequest,
) -> Result<(MediaInfo, ExportedSegment), String> {
    if request.ffmpeg_path.is_none() {
        // A configured ffmpeg with a working hardware encoder beats the CPU encoder.
        let configured = crate::tools::tools().ffmpeg;
        if let Some(ffmpeg) = configured.as_deref().filter(|path| !path.trim().is_empty()) {
            if crate::hwenc::auto_codec(request, Path::new(ffmpeg)).is_some() {
                return export_storyboard_video_with_ffmpeg(request);
            }
        }
        if crate::native_video::handles(request) {
            let frames = StoryboardFrames::new(request)?;
            let segment = frames.exported_segment(&request.output);
            return crate::native_video::export(request, &frames).map(|info| (info, segment));
        }
        let configured = crate::tools::tools();
        if configured
            .ffmpeg
            .as_deref()
            .is_none_or(|path| path.trim().is_empty())
        {
            return Err(format!(
                "Media.exportStoryboardVideo: native codecs do not cover this request (codec {:?}, output {}); set `ffmpegPath` or `Media.setTools` to use ffmpeg",
                request.codec,
                request.output
            ));
        }
    }
    export_storyboard_video_with_ffmpeg(request)
}

fn export_storyboard_video_with_ffmpeg(
    request: &StoryboardVideoRequest,
) -> Result<(MediaInfo, ExportedSegment), String> {
    let ffmpeg = crate::tools::ffmpeg(request.ffmpeg_path.as_deref())?;
    let hardware;
    let request = match crate::hwenc::auto_codec(request, &ffmpeg) {
        Some(codec) => {
            hardware = StoryboardVideoRequest {
                codec: Some(codec),
                ..request.clone()
            };
            &hardware
        }
        None => request,
    };
    let frames = StoryboardFrames::new(request)?;
    let segment = frames.exported_segment(&request.output);
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    let args = frames.ffmpeg_args(request);
    let mut child = Command::new(&ffmpeg)
        .args(&args)
        .stdin(Stdio::piped())
        .stdout(Stdio::null())
        .stderr(Stdio::piped())
        .spawn()
        .map_err(|error| format!("{}: {error}", ffmpeg.display()))?;
    let mut stdin = child
        .stdin
        .take()
        .ok_or_else(|| "ffmpeg: no stdin".to_string())?;
    let mut written = Ok(());
    let total = frames.frame_count();
    osb_core::progress::report("encode", 0.0, Some(total as f64));
    if let Err(error) = crate::prefetch::for_each_frame(
        total,
        true,
        &|index| frames.render(index),
        |index, rgba| {
            stdin.write_all(&rgba)?;
            osb_core::progress::report("encode", (index + 1) as f64, Some(total as f64));
            Ok::<(), std::io::Error>(())
        },
    ) {
        written = Err(format!("ffmpeg: {error}"));
    }
    drop(stdin);
    let output = child
        .wait_with_output()
        .map_err(|error| format!("ffmpeg: {error}"))?;
    let stderr = String::from_utf8_lossy(&output.stderr).trim().to_string();
    if !output.status.success() {
        return Err(if stderr.is_empty() {
            format!("ffmpeg exited with {}", output.status)
        } else {
            stderr
        });
    }
    if let Err(error) = written {
        return Err(if stderr.is_empty() {
            error
        } else {
            format!("{error}: {stderr}")
        });
    }
    crate::probe(&MediaInfoRequest {
        path: request.output.clone(),
        ffprobe_path: request.ffprobe_path.clone(),
    })
    .map(|info| (info, segment))
}

fn load_textures(storyboard: &Storyboard, resource_dir: &str, textures: &mut TextureStore) {
    let mut paths = BTreeSet::new();
    for layer in storyboard.layers() {
        for sprite in layer.sprites() {
            if !sprite.texture_path.is_empty() {
                paths.insert(sprite.texture_path.clone());
            }
            if let Some(animation) = sprite.animation {
                for frame in 0..animation.frame_count.max(0) {
                    paths.insert(frame_path(&sprite.texture_path, frame as usize));
                }
            }
        }
    }
    for path in paths {
        if textures.get(&path).is_some() {
            continue;
        }
        let candidate = Path::new(resource_dir).join(&path);
        let resolved = if osb_core::io::exists(&candidate) {
            candidate
        } else {
            Path::new(&path).to_path_buf()
        };
        if let Ok(bytes) = osb_core::io::read(&resolved) {
            if let Ok(image) = image::load_from_memory(&bytes) {
                let rgba = image.to_rgba8();
                textures.insert(
                    path,
                    Texture::new(rgba.width(), rgba.height(), rgba.into_raw()),
                );
            }
        }
    }
}

fn frame_path(path: &str, frame: usize) -> String {
    match path.rfind('.') {
        Some(index) => format!("{}{}{}", &path[..index], frame, &path[index..]),
        None => format!("{path}{frame}"),
    }
}

/// The earliest command/sample time and the latest command/sample end time, in
/// milliseconds.
fn storyboard_range(storyboard: &Storyboard) -> Option<(f64, f64)> {
    let mut range: Option<(f64, f64)> = None;
    let mut include = |start: f64, end: f64| {
        if start.is_finite() && end.is_finite() {
            range = Some(match range {
                Some((first, last)) => (first.min(start), last.max(end)),
                None => (start, end),
            });
        }
    };
    for layer in storyboard.layers() {
        for sprite in layer.sprites() {
            if let Some((start, end)) = sprite.command_time_span() {
                include(start, end);
            }
        }
        for sample in layer.samples() {
            include(sample.time, sample.time);
        }
    }
    range
}
