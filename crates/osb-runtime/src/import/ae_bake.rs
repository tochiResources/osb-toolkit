//! After Effects baking with texture rendering, parents, precomps, mattes,
//! markers and 3D camera/light projection.

use std::collections::HashSet;

use image::RgbaImage;
use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::after_effects::{AeChannel, AeItem, AeKeyframe, AeLayer, AeLayerType, AeProject};
use crate::storyboarding::{OsbLayer, OsbOrigin, Storyboard};

use super::ae_bake_support::{apply_markers, encode_png, fnv, fnv_number, texture_story_prefix};
use super::ae_bake_transform as transform;
use super::ae_raster::{AeLayerRenderRequest, AeRasterizer};
use super::after_effects::{
    bake_layer_with_layer, composition_osb_layer, find_composition, is_structured_comp_name,
    is_structured_main, storyboard_effects, structured_prefix, AeStoryboardOptions, BakedLayer,
    BakedObject,
};

/// Details collected while baking an AE project into a storyboard.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeBakeReport {
    /// Generated texture storyboard paths (unique).
    pub textures: Vec<String>,
    /// Unsupported features or renderer errors (reported, not fatal).
    pub unsupported: Vec<String>,
    /// Parenting cycles that were broken during flattening.
    pub parent_loops: Vec<String>,
    /// Precomposition cycles that were skipped.
    pub precomposition_loops: Vec<String>,
    /// Time remaps that were resampled.
    pub time_remaps: Vec<String>,
    /// Layer markers mapped to loop/trigger groups.
    pub markers: Vec<String>,
    /// Automatically baked animation base storyboard paths (unique).
    pub animations: Vec<String>,
    /// Number of generated automatic animation frame images.
    pub baked_frames: u32,
    /// Features skipped by the active backend or options (e.g. GPU-only
    /// effects in CPU mode).
    pub skipped: Vec<String>,
    /// Textures/frames served from the disk or memory cache.
    pub cache_hits: u32,
    /// Textures/frames written to the cache.
    pub cache_writes: u32,
    /// Resolved backend, adapter and resource notes.
    pub notes: Vec<String>,
}

impl AeBakeReport {
    fn dedup(&mut self) {
        fn unique(values: &mut Vec<String>) {
            let mut seen = HashSet::new();
            values.retain(|value| seen.insert(value.clone()));
        }
        unique(&mut self.unsupported);
        unique(&mut self.parent_loops);
        unique(&mut self.precomposition_loops);
        unique(&mut self.time_remaps);
        unique(&mut self.markers);
        unique(&mut self.animations);
        unique(&mut self.skipped);
        unique(&mut self.notes);
    }
}

pub(super) struct BakeContext<'a> {
    pub(super) options: &'a AeStoryboardOptions,
    pub(super) rasterizer: Option<&'a mut dyn AeRasterizer>,
    pub(super) report: AeBakeReport,
    pub(super) written: HashSet<String>,
    pub(super) texture_prefix: String,
    pub(super) seen_audio: HashSet<(String, i64)>,
    pub(super) comp_stack: HashSet<u32>,
    pub(super) cache: crate::cache::CacheStore,
    pub(super) processing: crate::processing::ResolvedProcessing,
    pub(super) gpu_options: osb_gpu::GpuOptions,
    pub(super) adobe_cache: super::adobe_cache::AdobeCacheResolver,
}

fn report_composition(name: &str) {
    if osb_core::progress::active() {
        osb_core::progress::report_with_message(
            "composition",
            0.0,
            None,
            Some(format!("composition {name}")),
        );
    }
}

fn report_layer(composition: &str, layer: &AeLayer) {
    if osb_core::progress::active() {
        osb_core::progress::report_with_message(
            "layer",
            0.0,
            None,
            Some(format!(
                "composition {composition} · layer {} · {:?}",
                layer.name, layer.layer_type
            )),
        );
    }
}

pub fn bake_ae_layers_with<'a>(
    project: &'a AeProject,
    options: &'a AeStoryboardOptions,
    rasterizer: Option<&'a mut dyn AeRasterizer>,
) -> Result<(Vec<BakedLayer>, AeBakeReport), String> {
    let prepared = super::after_effects::filtered_project(project, options);
    let project = prepared.as_ref();
    let processing = crate::processing::ResolvedProcessing::resolve(&options.processing_settings());
    let gpu_options = options.processing_settings().gpu_options();
    let mut directories = options.cache_directories.clone();
    if directories.is_empty() {
        if let Some(directory) = &options.texture_directory {
            directories.push(directory.clone());
        }
    }
    let disk_cache = options.disk_cache || !directories.is_empty();
    let cache =
        crate::cache::CacheStore::new_with_enabled(disk_cache, &directories, options.cache)?;
    let mut report = AeBakeReport::default();
    report.notes.extend(processing.notes.clone());
    report.notes.push(format!(
        "processing: {} (cpu={}, gpu={})",
        match processing.requested {
            crate::processing::ProcessingBackend::Auto => "auto",
            crate::processing::ProcessingBackend::Cpu => "cpu",
            crate::processing::ProcessingBackend::Gpu => "gpu",
        },
        processing.use_cpu,
        processing.use_gpu
    ));
    if let Some(info) = &processing.gpu_info {
        report.notes.push(format!("gpu-adapter: {info}"));
    }
    if !options.cache {
        report.notes.push("cache: disabled".to_string());
    } else if cache.is_disk() {
        report
            .notes
            .push(format!("cache: disk ({})", cache.directories().join(", ")));
    } else {
        report.notes.push("cache: memory".to_string());
    }
    let mut cache_notes = Vec::new();
    let adobe_cache =
        super::adobe_cache::AdobeCacheResolver::new(project, options, &mut cache_notes);
    report.notes.extend(cache_notes);
    let mut context = BakeContext {
        options,
        rasterizer,
        report,
        written: HashSet::new(),
        texture_prefix: texture_story_prefix(options),
        seen_audio: HashSet::new(),
        comp_stack: HashSet::new(),
        cache,
        processing,
        gpu_options,
        adobe_cache,
    };
    let mut out = Vec::new();
    let compositions: Vec<&AeItem> = project.compositions().collect();
    if let Some(name) = &options.composition {
        if let Some(composition) = compositions.iter().find(|item| item.name == *name) {
            report_composition(&composition.name);
            let forced = composition_osb_layer(&composition.name);
            if context.try_bake_adobe_cache_comp(composition, &composition.name, forced, &mut out) {
                // Complete composition frames served from the Adobe disk cache.
            } else if is_structured_comp_name(&composition.name) {
                let skip_audio = composition_osb_layer(&composition.name).is_some();
                let mut stack = HashSet::new();
                context.bake_structured_comp(
                    project,
                    composition,
                    &composition.name,
                    None,
                    skip_audio,
                    &mut out,
                    &mut stack,
                );
            } else {
                context.comp_stack.insert(composition.id);
                let layers: Vec<AeLayer> = composition.layers.clone();
                for layer in &layers {
                    context.process_layer(
                        project,
                        composition,
                        &composition.name,
                        layer,
                        None,
                        false,
                        &mut out,
                    );
                }
                context.comp_stack.remove(&composition.id);
            }
        }
    } else {
        let mains: Vec<&AeItem> = compositions
            .iter()
            .copied()
            .filter(|composition| is_structured_main(composition))
            .collect();
        if !mains.is_empty() {
            for main in mains {
                report_composition(&main.name);
                let forced = composition_osb_layer(&main.name);
                if context.try_bake_adobe_cache_comp(main, &main.name, forced, &mut out) {
                    continue;
                }
                let mut stack = HashSet::new();
                context.bake_structured_comp(
                    project, main, &main.name, None, false, &mut out, &mut stack,
                );
            }
        } else {
            // Precomps nested in another exported comp are baked through it.
            let nested: HashSet<_> = compositions
                .iter()
                .flat_map(|composition| composition.layers.iter())
                .filter(|layer| layer.layer_type == AeLayerType::Composition)
                .filter_map(|layer| find_composition(project, layer))
                .map(|target| target.id)
                .collect();
            for composition in compositions {
                if nested.contains(&composition.id) {
                    continue;
                }
                report_composition(&composition.name);
                if context.try_bake_adobe_cache_comp(composition, &composition.name, None, &mut out)
                {
                    continue;
                }
                context.comp_stack.insert(composition.id);
                let layers: Vec<AeLayer> = composition.layers.clone();
                for layer in &layers {
                    context.process_layer(
                        project,
                        composition,
                        &composition.name,
                        layer,
                        None,
                        false,
                        &mut out,
                    );
                }
                context.comp_stack.remove(&composition.id);
            }
        }
    }
    context.report.dedup();
    Ok((out, context.report))
}

/// Bake an AE project into a storyboard with an optional rasterizer and return
/// the baking report alongside it.
pub fn from_ae_project_with<'a>(
    project: &'a AeProject,
    options: &'a AeStoryboardOptions,
    rasterizer: Option<&'a mut dyn AeRasterizer>,
) -> Result<(Storyboard, AeBakeReport), String> {
    let (baked, report) = bake_ae_layers_with(project, options, rasterizer)?;
    let tracking = osb_core::progress::active();
    let total = baked.len();
    if tracking {
        osb_core::progress::report("assemble", 0.0, Some(total as f64));
    }
    let mut storyboard = Storyboard::new();
    for (index, layer) in baked.into_iter().enumerate() {
        let detail = match &layer.object {
            BakedObject::Sprite(sprite) => format!(
                "composition {} · layer {} · {} sprite \"{}\"",
                layer.composition,
                layer.name,
                layer.osb_layer.name(),
                sprite.texture_path
            ),
            BakedObject::Sample(sample) => format!(
                "composition {} · layer {} · {} sample \"{}\"",
                layer.composition,
                layer.name,
                layer.osb_layer.name(),
                sample.path
            ),
        };
        let target = storyboard.layer(layer.osb_layer);
        if !layer.effects.is_empty() {
            for effect in &layer.effects {
                if !target.effects().iter().any(|existing| existing == effect) {
                    target.add_effect(effect.clone());
                }
            }
        }
        match layer.object {
            BakedObject::Sprite(sprite) => {
                let swaps = sprite.texture_swaps.clone();
                if swaps.is_empty() {
                    target.add_sprite(*sprite);
                } else {
                    for piece in sprite.split_texture_swaps(&swaps) {
                        target.add_sprite(piece);
                    }
                }
            }
            BakedObject::Sample(sample) => {
                target.create_sample(sample.path, sample.time, sample.volume);
            }
        }
        if tracking {
            osb_core::progress::report_with_message(
                "assemble",
                (index + 1) as f64,
                Some(total as f64),
                Some(detail),
            );
        }
    }
    if options.detect_loops {
        crate::optimize::detect_command_loops(&mut storyboard);
    }
    Ok((storyboard, report))
}

impl BakeContext<'_> {
    pub(super) fn render_tex(
        &mut self,
        layer: &AeLayer,
        comp: &AeItem,
        per_glyph: bool,
        weights: &[Vec<f64>],
        time_ms: f64,
        render_scale: f64,
    ) -> Option<super::ae_raster::AeLayerTexture> {
        let supersample = self.options.texture_supersample.max(1);
        let mut sampled = layer.clone();
        if let Some(primitive) = sampled.primitive.as_mut() {
            for (property, field) in [
                ("primitiveRotationX", &mut primitive.rotation_x),
                ("primitiveRotationY", &mut primitive.rotation_y),
                ("primitiveRotationZ", &mut primitive.rotation_z),
            ] {
                let value = super::ae_bake_support::evaluate_layer_channel(
                    layer, property, "", time_ms, *field,
                );
                if layer
                    .channels
                    .iter()
                    .any(|channel| channel.property == property)
                {
                    *field = value;
                }
            }
        }
        let primitive_distance =
            super::ae_projection::primitive_distance(comp, layer, time_ms, self.options);
        let request = AeLayerRenderRequest {
            layer: &sampled,
            comp,
            time_ms,
            render_scale,
            processing: self.processing.clone(),
            gpu_options: self.gpu_options.clone(),
            per_glyph_text: per_glyph,
            supersample,
            animator_expression_weights: weights.to_vec(),
            primitive_distance,
        };
        let rasterizer = self.rasterizer.as_deref_mut()?;
        match rasterizer.render_layer(&request) {
            Ok(texture) => {
                for warning in &texture.warnings {
                    self.report
                        .unsupported
                        .push(format!("{warning} (on `{}`)", layer.name));
                }
                for skipped in &texture.skipped {
                    self.report
                        .skipped
                        .push(format!("{skipped} (on `{}`)", layer.name));
                }
                Some(texture)
            }
            Err(error) => {
                self.report
                    .unsupported
                    .push(format!("raster-error: `{}`: {error}", layer.name));
                None
            }
        }
    }

    pub(super) fn write_texture(&mut self, hash: u64, image: &RgbaImage) -> Result<String, String> {
        let file_name = format!("{hash:016x}.png");
        let story_path = format!("{}{}", self.texture_prefix, file_name);
        if self.written.insert(story_path.clone()) {
            if self.options.cache {
                if self.cache.load(&file_name).is_some() {
                    self.report.cache_hits = self.report.cache_hits.saturating_add(1);
                } else {
                    let bytes = encode_png(image)?;
                    self.cache
                        .store(&file_name, &bytes)
                        .map_err(|error| error.to_string())?;
                    self.report.cache_writes = self.report.cache_writes.saturating_add(1);
                }
            } else if self.cache.is_disk() {
                let bytes = encode_png(image)?;
                self.cache
                    .store(&file_name, &bytes)
                    .map_err(|error| error.to_string())?;
            }
            self.report.textures.push(story_path.clone());
        }
        Ok(story_path)
    }

    /// Use full-resolution complete composition frames from an Adobe disk
    /// cache when the project stored cache data or cache directories were
    /// configured. Returns true when cached frames replaced layer rendering.
    pub(super) fn try_bake_adobe_cache_comp(
        &mut self,
        comp: &AeItem,
        composition_name: &str,
        forced_layer: Option<OsbLayer>,
        out: &mut Vec<BakedLayer>,
    ) -> bool {
        if self.options.bake_filter.is_some() {
            return false;
        }
        let mut notes = Vec::new();
        let frames = self.adobe_cache.frames_for(comp, &mut notes);
        self.report.notes.extend(notes);
        if frames.is_empty() {
            return false;
        }
        let field_scale = if comp.height == 0 {
            1.0
        } else {
            480.0 / f64::from(comp.height)
        };
        let mut frames = frames;
        frames.sort_by(|a, b| a.0.total_cmp(&b.0));
        let times: Vec<f64> = frames.iter().map(|frame| frame.0).collect();
        let count = frames.len();
        let before = out.len();
        for (index, (time, image)) in frames.into_iter().enumerate() {
            let mut hash = 0xcbf2_9ce4_8422_2325u64;
            hash = fnv(hash, comp.name.as_bytes());
            hash = fnv(hash, &comp.width.to_le_bytes());
            hash = fnv(hash, &comp.height.to_le_bytes());
            hash = fnv(hash, image.as_raw());
            hash = fnv_number(hash, time);
            let Ok(story_path) = self.write_texture(hash, &image) else {
                continue;
            };
            let start = if count == 1 { 0.0 } else { time };
            let end = if count == 1 {
                comp.duration.max(start)
            } else if index + 1 < count {
                times[index + 1]
            } else {
                comp.duration.max(start + 1.0)
            };
            let mut synthetic = AeLayer {
                id: comp.id,
                name: comp.name.clone(),
                layer_type: AeLayerType::Image,
                path: Some(story_path),
                origin: OsbOrigin::Centre,
                start_time: start,
                end_time: end,
                visible: true,
                ..AeLayer::default()
            };
            let key = |property: &str, axis: &str, value: f64| -> AeChannel {
                AeChannel {
                    property: property.to_string(),
                    axis: axis.to_string(),
                    keyframes: vec![AeKeyframe {
                        time: 0.0,
                        value,
                        ..AeKeyframe::default()
                    }],
                }
            };
            synthetic.channels.push(key("position", "x", 320.0));
            synthetic.channels.push(key("position", "y", 240.0));
            synthetic.channels.push(key("scale", "x", field_scale));
            synthetic.channels.push(key("scale", "y", field_scale));
            let (osb_layer, mut object) =
                bake_layer_with_layer(&synthetic, self.options, forced_layer);
            if let BakedObject::Sprite(sprite) = &mut object {
                if count > 1 {
                    sprite.clip_to(Some(start), Some(end.max(start + 1.0)));
                } else if self.options.clip_to_layer {
                    sprite.clip_to(Some(start), Some(end));
                }
            }
            out.push(BakedLayer {
                composition: composition_name.to_string(),
                osb_layer,
                name: comp.name.clone(),
                object,
                effects: Vec::new(),
            });
        }
        if out.len() > before {
            self.report.notes.push(format!(
                "adobe-cache: used {} complete frame(s) for `{}`",
                out.len() - before,
                comp.name
            ));
            true
        } else {
            false
        }
    }

    pub(super) fn bake_base(
        &mut self,
        comp: &AeItem,
        composition_name: &str,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        out: &mut Vec<BakedLayer>,
    ) {
        let (osb_layer, mut object) = bake_layer_with_layer(layer, self.options, forced_layer);
        if let BakedObject::Sprite(sprite) = &mut object {
            apply_markers(sprite, layer, &mut self.report);
        }
        let effects = storyboard_effects(comp, layer);
        if let BakedObject::Sprite(sprite) = &mut object {
            sprite.effects = effects.clone();
        }
        out.push(BakedLayer {
            composition: composition_name.to_string(),
            osb_layer,
            name: layer.name.clone(),
            object,
            effects,
        });
    }

    #[allow(clippy::too_many_arguments)]
    fn process_layer(
        &mut self,
        project: &AeProject,
        comp: &AeItem,
        composition_name: &str,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        dedup_audio: bool,
        out: &mut Vec<BakedLayer>,
    ) {
        if layer.ignore || (!self.options.include_invisible && !layer.visible) {
            return;
        }
        report_layer(composition_name, layer);
        if matches!(
            layer.layer_type,
            AeLayerType::Adjustment
                | AeLayerType::Environment
                | AeLayerType::Camera
                | AeLayerType::Light
                | AeLayerType::NullLayer
        ) {
            return;
        }
        if layer.layer_type == AeLayerType::Composition && self.options.expand_precompositions {
            if let Some(target) = find_composition(project, layer) {
                if !self.comp_stack.insert(target.id) {
                    self.report.precomposition_loops.push(format!(
                        "{}: precomposition loop through `{}`",
                        layer.name, target.name
                    ));
                    return;
                }
                let layers: Vec<AeLayer> = target.layers.clone();
                for child in &layers {
                    let inflated = transform::inflate_precomp_child(
                        layer,
                        child,
                        forced_layer,
                        &mut self.report,
                    );
                    self.process_layer(
                        project,
                        target,
                        composition_name,
                        &inflated,
                        None,
                        false,
                        out,
                    );
                }
                self.comp_stack.remove(&target.id);
                return;
            }
        }
        let supported = layer.layer_type.is_supported()
            || layer.layer_type == AeLayerType::Vector
            || (layer.layer_type == AeLayerType::ThreeD
                && (layer.primitive.is_some() || !layer.shapes.is_empty()));
        if !supported {
            self.report.unsupported.push(format!(
                "layer-type: `{}` ({:?})",
                layer.name, layer.layer_type
            ));
            return;
        }
        if layer.layer_type == AeLayerType::Audio && dedup_audio {
            let path = layer.path.clone().unwrap_or_default();
            if !self
                .seen_audio
                .insert((path, layer.start_time.round() as i64))
            {
                return;
            }
        }
        let remaining;
        let layer = match self.computed_generators(comp, composition_name, layer, forced_layer, out)
        {
            None => return,
            Some(None) => layer,
            Some(Some(rest)) => {
                remaining = rest;
                &remaining
            }
        };
        let can_texture = self.rasterizer.is_some() && self.options.bake_textures;
        if !can_texture && !layer.effects.is_empty() && layer.effects_enabled {
            let skip_reason = if self.processing.use_gpu {
                None
            } else {
                Some(self.processing.gpu_only_skip_reason())
            };
            for effect in &layer.effects {
                if effect.enabled {
                    let label = format!(
                        "{} {} {}",
                        effect.match_name,
                        effect.effect_type,
                        effect.display_name.clone().unwrap_or_default()
                    )
                    .to_ascii_lowercase();
                    if osb_gpu::passes::is_gpu_only(&label) {
                        if let Some(reason) = &skip_reason {
                            self.report.skipped.push(format!(
                                "effect: `{}` on `{}` skipped ({reason})",
                                effect.match_name, layer.name
                            ));
                        } else {
                            self.report.unsupported.push(format!(
                                "effect: `{}` on `{}` requires rasterized GPU output",
                                effect.match_name, layer.name
                            ));
                        }
                    } else {
                        self.report.unsupported.push(format!(
                            "effect: `{}` on `{}`",
                            effect.match_name, layer.name
                        ));
                    }
                }
            }
            for adjustment in super::ae_frames::adjustment_layers(comp, layer) {
                if !adjustment.effects_enabled {
                    continue;
                }
                for effect in &adjustment.effects {
                    if effect.enabled {
                        let label = format!(
                            "{} {} {}",
                            effect.match_name,
                            effect.effect_type,
                            effect.display_name.clone().unwrap_or_default()
                        )
                        .to_ascii_lowercase();
                        if osb_gpu::passes::is_gpu_only(&label) && skip_reason.is_some() {
                            self.report.skipped.push(format!(
                                "effect: `{}` on `{}` via `{}` skipped ({})",
                                effect.match_name,
                                layer.name,
                                adjustment.name,
                                skip_reason.as_deref().unwrap_or_default()
                            ));
                        } else {
                            self.report.unsupported.push(format!(
                                "adjustment-effect: `{}` on `{}` via `{}`",
                                effect.match_name, layer.name, adjustment.name
                            ));
                        }
                    }
                }
            }
        }
        if !can_texture && super::ae_frames::needs_animation_frames(comp, layer) {
            self.report.unsupported.push(format!(
                "animation: `{}` has time-varying content that requires rasterized frames",
                layer.name
            ));
        }
        if can_texture
            && !self.options.auto_bake_frames
            && super::ae_frames::needs_animation_frames(comp, layer)
        {
            self.report.unsupported.push(format!(
                "animation: `{}` requires frame baking (autoBakeFrames is disabled)",
                layer.name
            ));
        }
        if !matches!(
            layer.blending_mode.as_str(),
            "Normal" | "Add" | "Screen" | "Dissolve"
        ) && !layer.blending_mode.is_empty()
        {
            self.report.unsupported.push(format!(
                "blend-mode: `{}` on `{}` is ignored (only Add and Screen map to osu! additive)",
                layer.blending_mode, layer.name
            ));
        }
        let projected_3d =
            super::ae_projection::project_layer_3d(comp, layer, self.options, &mut self.report);
        let source_layer = projected_3d.as_ref().map(|_| layer).filter(|_| {
            layer.primitive.is_some()
                || (can_texture
                    && !matches!(layer.layer_type, AeLayerType::Audio)
                    && super::ae_projection::needs_warp(comp, layer, self.options))
        });
        let flattened = if let Some(projected) = projected_3d {
            projected
        } else {
            let mut flat = transform::flatten_parent_layer(comp, layer, &mut self.report);
            transform::project_camera_layer(comp, &mut flat);
            flat
        };
        let warp = source_layer.is_some() && layer.primitive.is_none();
        let vector_type = matches!(
            flattened.layer_type,
            AeLayerType::Shape | AeLayerType::Text | AeLayerType::Solid | AeLayerType::Vector
        );
        if vector_type || super::ae_frames::needs_texture_bake(comp, &flattened) || warp {
            self.bake_vector_layer(
                composition_name,
                comp,
                &flattened,
                forced_layer,
                source_layer,
                warp,
                out,
            );
        } else {
            self.bake_base(comp, composition_name, &flattened, forced_layer, out);
        }
    }

    #[allow(clippy::too_many_arguments)]
    fn bake_structured_comp(
        &mut self,
        project: &AeProject,
        composition: &AeItem,
        root_name: &str,
        inherited_layer: Option<OsbLayer>,
        skip_audio: bool,
        out: &mut Vec<BakedLayer>,
        stack: &mut HashSet<u32>,
    ) {
        if !stack.insert(composition.id) {
            self.report
                .precomposition_loops
                .push(format!("{}: structured composition loop", composition.name));
            return;
        }
        report_composition(&composition.name);
        let comp_layer = composition_osb_layer(&composition.name).or(inherited_layer);
        for layer in &composition.layers {
            if layer.ignore
                || !layer.layer_type.is_supported()
                || (!self.options.include_invisible && !layer.visible)
            {
                continue;
            }
            if layer.layer_type == AeLayerType::Composition {
                if let Some(target) = find_composition(project, layer) {
                    if is_structured_comp_name(&target.name) && !is_structured_main(target) {
                        let target_prefix = structured_prefix(&target.name).unwrap_or("");
                        let target_layer = composition_osb_layer(&target.name).or(comp_layer);
                        let target_is_samples = target_prefix.eq_ignore_ascii_case("Samples");
                        let child_skip_audio = skip_audio
                            || (!target_is_samples
                                && composition_osb_layer(&target.name).is_some());
                        self.bake_structured_comp(
                            project,
                            target,
                            root_name,
                            target_layer,
                            child_skip_audio,
                            out,
                            stack,
                        );
                        continue;
                    }
                } else if is_structured_comp_name(&composition.name) {
                    continue;
                }
                if is_structured_comp_name(&composition.name) {
                    continue;
                }
            }
            if layer.layer_type == AeLayerType::Audio && skip_audio {
                continue;
            }
            self.process_layer(
                project,
                composition,
                root_name,
                layer,
                comp_layer,
                true,
                out,
            );
        }
        stack.remove(&composition.id);
    }
}
