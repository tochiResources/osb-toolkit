//! Automatic CPU/GPU texture baking: single textures, animation frame
//! sequences and timeline-segmented baking for unsupported property spans.

use image::RgbaImage;

use crate::after_effects::{AeItem, AeLayer, AeLayerType};
use crate::animations::OsbEasing;
use crate::math::Vec2;
use crate::storyboarding::{
    AnimationMeta, Command, CommandType, CommandValue, OsbLayer, OsbLoopType, OsbOrigin, OsbSprite,
};

use super::ae_bake::BakeContext;
use super::ae_bake_support::{
    apply_markers, apply_matte_image, encode_png, evaluate_layer_channel, find_matte_layer, fnv,
    fnv_number, glyph_channels, strip_texture_identity, text_animator_weights,
};
use super::ae_bake_transform as transform;
use super::after_effects::{bake_layer_with_layer, BakedLayer, BakedObject};

fn adjustment_fingerprint(comp: &AeItem, layer: &AeLayer) -> Vec<AeLayer> {
    let mut adjustments: Vec<AeLayer> = comp
        .layers
        .iter()
        .filter(|candidate| {
            candidate.id != layer.id
                && candidate.visible
                && !candidate.ignore
                && (candidate.layer_type == AeLayerType::Adjustment || candidate.adjustment)
                && candidate.index < layer.index
        })
        .map(strip_texture_identity)
        .collect();
    adjustments.sort_by_key(|candidate| candidate.index);
    adjustments
}

#[allow(clippy::too_many_arguments)]
fn base_hash(
    comp: &AeItem,
    layer: &AeLayer,
    matte: Option<&AeLayer>,
    per_glyph: bool,
    weights: &[Vec<f64>],
    render_scale: f64,
    span: Option<(f64, f64)>,
    projection_hash: u64,
) -> u64 {
    let hash_input = strip_texture_identity(layer);
    let mut hash = 0xcbf2_9ce4_8422_2325u64;
    hash = fnv(hash, &serde_json::to_vec(&hash_input).unwrap_or_default());
    hash = fnv(hash, &comp.width.to_le_bytes());
    hash = fnv(hash, &comp.height.to_le_bytes());
    hash = fnv(hash, &[u8::from(per_glyph)]);
    hash = fnv(hash, &serde_json::to_vec(&weights).unwrap_or_default());
    hash = fnv_number(hash, render_scale);
    hash ^= projection_hash;
    if let Some((start, end)) = span {
        hash = fnv_number(hash, start);
        hash = fnv_number(hash, end);
    }
    hash = fnv(
        hash,
        &serde_json::to_vec(&adjustment_fingerprint(comp, layer)).unwrap_or_default(),
    );
    if let Some(matte) = matte {
        let matte_input = strip_texture_identity(matte);
        hash = fnv(hash, &serde_json::to_vec(&matte_input).unwrap_or_default());
        let start = layer.start_time;
        let target_pos = Vec2::new(
            evaluate_layer_channel(layer, "position", "x", start, 0.0),
            evaluate_layer_channel(layer, "position", "y", start, 0.0),
        );
        let matte_pos = Vec2::new(
            evaluate_layer_channel(matte, "position", "x", start, 0.0),
            evaluate_layer_channel(matte, "position", "y", start, 0.0),
        );
        hash = fnv_number(hash, target_pos.x - matte_pos.x);
        hash = fnv_number(hash, target_pos.y - matte_pos.y);
    }
    hash
}

fn store_cached(
    context: &mut BakeContext<'_>,
    file_name: &str,
    image: &RgbaImage,
) -> Result<(), String> {
    if !context.options.cache {
        if context.cache.is_disk() {
            let bytes = encode_png(image)?;
            context
                .cache
                .store(file_name, &bytes)
                .map_err(|error| error.to_string())?;
        }
        return Ok(());
    }
    if context.cache.load(file_name).is_some() {
        context.report.cache_hits = context.report.cache_hits.saturating_add(1);
        return Ok(());
    }
    let bytes = encode_png(image)?;
    context
        .cache
        .store(file_name, &bytes)
        .map_err(|error| error.to_string())?;
    context.report.cache_writes = context.report.cache_writes.saturating_add(1);
    Ok(())
}

fn write_frame(
    context: &mut BakeContext<'_>,
    base_hash: u64,
    index: usize,
    image: &RgbaImage,
) -> Result<String, String> {
    let file_name = format!("{base_hash:016x}{index}.png");
    let story_path = format!("{}{}", context.texture_prefix, file_name);
    if context.written.insert(story_path.clone()) {
        store_cached(context, &file_name, image)?;
        context.report.textures.push(story_path.clone());
    }
    Ok(story_path)
}

fn scale_channels(layer: &mut AeLayer, factor: f64) {
    if (factor - 1.0).abs() <= 1e-9 {
        return;
    }
    for channel in &mut layer.channels {
        if channel.property == "scale" {
            for key in &mut channel.keyframes {
                key.value /= factor;
            }
        }
    }
}

fn compensate_sprite_scale(sprite: &mut OsbSprite, factor: f64) {
    if (factor - 1.0).abs() > 1e-9 {
        sprite.initial_scale = Vec2::new(
            sprite.initial_scale.x / factor,
            sprite.initial_scale.y / factor,
        );
    }
}

fn set_warped_transform(layer: &mut AeLayer, center: Vec2) {
    layer.channels.retain(|channel| {
        !matches!(
            channel.property.as_str(),
            "position" | "anchorPoint" | "scale" | "rotation"
        )
    });
    for (property, axis, value) in [
        ("position", "x", center.x),
        ("position", "y", center.y),
        ("scale", "x", 1.0),
        ("scale", "y", 1.0),
        ("rotation", "", 0.0),
    ] {
        layer.channels.push(crate::after_effects::AeChannel {
            property: property.to_string(),
            axis: axis.to_string(),
            keyframes: vec![crate::after_effects::AeKeyframe {
                time: layer.start_time,
                value,
                ..crate::after_effects::AeKeyframe::default()
            }],
        });
    }
}

fn warp_single_texture(
    context: &mut BakeContext<'_>,
    comp: &AeItem,
    source: &AeLayer,
    time: f64,
    render_scale: f64,
    image: &mut RgbaImage,
) -> Option<Vec2> {
    let (width, height) = image.dimensions();
    let quad = super::ae_projection::project_quad(
        comp,
        source,
        time,
        width,
        height,
        render_scale,
        context.options,
    )?;
    let (min, max) = super::ae_projection::quad_bounds(&quad);
    let warped = super::ae_projection::warp_quad_into(image, &quad, min, max, render_scale)?;
    *image = warped;
    Some(Vec2::new((min.x + max.x) / 2.0, (min.y + max.y) / 2.0))
}

fn clip_sprite_span(sprite: &mut OsbSprite, span: Option<(f64, f64)>, opacity: f64) {
    let Some((start, end)) = span else {
        return;
    };
    let visible = sprite.clip_to(Some(start), Some(end));
    if !visible {
        let opacity = opacity.clamp(0.0, 1.0);
        sprite.push_command(
            CommandType::Fade,
            Command::new(
                start,
                end.max(start),
                OsbEasing::None,
                CommandValue::Scalar(opacity),
                CommandValue::Scalar(opacity),
            ),
        );
    }
}

impl BakeContext<'_> {
    #[allow(clippy::too_many_arguments)]
    pub(super) fn bake_vector_layer(
        &mut self,
        composition_name: &str,
        comp: &AeItem,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        source_layer: Option<&AeLayer>,
        warp: bool,
        out: &mut Vec<BakedLayer>,
    ) {
        if self.rasterizer.is_none() || !self.options.bake_textures {
            self.bake_base(composition_name, layer, forced_layer, out);
            return;
        }
        let frame_bake =
            self.options.auto_bake_frames && super::ae_frames::needs_animation_frames(comp, layer);
        if frame_bake {
            let segments = super::ae_frames::frame_segments(comp, layer, self.options);
            let start = layer.start_time.min(layer.end_time);
            let end = layer.start_time.max(layer.end_time);
            let full =
                segments.len() == 1 && segments[0].0 <= start + 1e-9 && segments[0].1 >= end - 1e-9;
            if !full {
                self.bake_segmented_layer(
                    composition_name,
                    comp,
                    layer,
                    forced_layer,
                    source_layer,
                    warp,
                    &segments,
                    out,
                );
                return;
            }
            let (frame_count, frame_delay) = {
                let report = &mut self.report;
                super::ae_frames::frame_timing(comp, layer, self.options, report)
            };
            if frame_count > 1 {
                let scale = self.options.render_scale(true);
                if self.bake_animation_layer(
                    composition_name,
                    comp,
                    layer,
                    forced_layer,
                    source_layer,
                    warp,
                    frame_count,
                    frame_delay,
                    scale,
                    None,
                    out,
                ) {
                    return;
                }
                self.bake_base(composition_name, layer, forced_layer, out);
                return;
            }
        }
        let scale = self.options.render_scale(false);
        if !self.bake_single_texture(
            composition_name,
            comp,
            layer,
            forced_layer,
            source_layer,
            warp,
            scale,
            None,
            out,
        ) {
            self.bake_base(composition_name, layer, forced_layer, out);
        }
    }

    #[allow(clippy::too_many_arguments)]
    fn bake_single_texture(
        &mut self,
        composition_name: &str,
        comp: &AeItem,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        source_layer: Option<&AeLayer>,
        warp: bool,
        render_scale: f64,
        clip_span: Option<(f64, f64)>,
        out: &mut Vec<BakedLayer>,
    ) -> bool {
        let raster_layer = source_layer.unwrap_or(layer);
        let post_effects = super::ae_frames::has_active_effects(comp, layer);
        let per_glyph = self.options.per_glyph_text && layer.text.is_some() && !post_effects;
        let weights = text_animator_weights(
            layer,
            comp,
            self.options,
            &mut self.report,
            layer.start_time,
        );
        let matte_layer = find_matte_layer(comp, layer).cloned();
        let hash = base_hash(
            comp,
            layer,
            matte_layer.as_ref(),
            per_glyph,
            &weights,
            render_scale,
            clip_span,
            super::ae_projection::fingerprint(comp, raster_layer, self.options),
        );
        let Some(mut texture) = self.render_tex(
            raster_layer,
            comp,
            per_glyph,
            &weights,
            layer.start_time,
            render_scale,
        ) else {
            return false;
        };
        transform::apply_lights(&mut texture.image, comp);
        let matte_texture = match &matte_layer {
            Some(matte) => self.render_tex(matte, comp, false, &[], layer.start_time, render_scale),
            None => None,
        };
        if let (Some(matte), Some(matte_texture)) = (matte_layer.as_ref(), matte_texture) {
            let matte_mode = layer.matte.as_ref();
            let inverted = matte_mode.is_some_and(|matte| {
                matte.inverted || matte.mode.to_ascii_lowercase().contains("inverted")
            });
            let luma =
                matte_mode.is_some_and(|matte| matte.mode.to_ascii_lowercase().contains("luma"));
            let start = layer.start_time;
            let target_pos = Vec2::new(
                evaluate_layer_channel(layer, "position", "x", start, 0.0),
                evaluate_layer_channel(layer, "position", "y", start, 0.0),
            );
            let matte_pos = Vec2::new(
                evaluate_layer_channel(matte, "position", "x", start, 0.0),
                evaluate_layer_channel(matte, "position", "y", start, 0.0),
            );
            let offset = Vec2::new(
                (target_pos.x - matte_pos.x) * render_scale,
                (target_pos.y - matte_pos.y) * render_scale,
            );
            apply_matte_image(
                &mut texture.image,
                &matte_texture.image,
                offset,
                inverted,
                luma,
            );
            for glyph in &mut texture.glyphs {
                apply_matte_image(
                    &mut glyph.image,
                    &matte_texture.image,
                    offset,
                    inverted,
                    luma,
                );
            }
        }
        let mut warped_center = None;
        if warp && !(per_glyph && !texture.glyphs.is_empty()) {
            warped_center = warp_single_texture(
                self,
                comp,
                raster_layer,
                layer.start_time,
                render_scale,
                &mut texture.image,
            );
        }
        let start = layer.start_time;
        let end = layer.end_time;
        let opacity = evaluate_layer_channel(layer, "opacity", "", start, 1.0);
        if per_glyph && !texture.glyphs.is_empty() {
            for mut glyph in texture.glyphs {
                glyph.center =
                    Vec2::new(glyph.center.x / render_scale, glyph.center.y / render_scale);
                let mut glyph_hash = hash;
                glyph_hash = fnv(glyph_hash, glyph.image.as_raw());
                glyph_hash = fnv_number(glyph_hash, glyph.center.x);
                glyph_hash = fnv_number(glyph_hash, glyph.center.y);
                glyph_hash = fnv_number(glyph_hash, glyph.rotation);
                glyph_hash = fnv_number(glyph_hash, glyph.scale.x);
                glyph_hash = fnv_number(glyph_hash, glyph.scale.y);
                glyph_hash = fnv_number(glyph_hash, glyph.opacity);
                glyph_hash = fnv(glyph_hash, glyph.color.as_bytes());
                let Ok(story_path) = self.write_texture(glyph_hash, &glyph.image) else {
                    continue;
                };
                let mut synthetic = layer.clone();
                synthetic.name = format!("{} [{}]", layer.name, glyph.glyph_index);
                synthetic.layer_type = AeLayerType::Image;
                synthetic.path = Some(story_path.clone());
                synthetic.origin = OsbOrigin::Centre;
                synthetic.parent_id = None;
                synthetic.expressions.clear();
                synthetic.markers.clear();
                synthetic.shapes.clear();
                synthetic.text = None;
                synthetic.solid = None;
                synthetic.masks.clear();
                synthetic.matte = None;
                synthetic.layer_styles.clear();
                synthetic.effects.clear();
                synthetic.primitive = None;
                synthetic.puppet = None;
                synthetic.channels = glyph_channels(layer, &glyph, start, end);
                scale_channels(&mut synthetic, render_scale);
                let (osb_layer, mut object) =
                    bake_layer_with_layer(&synthetic, self.options, forced_layer);
                if let BakedObject::Sprite(sprite) = &mut object {
                    sprite.texture_path = story_path;
                    compensate_sprite_scale(sprite, render_scale);
                    clip_sprite_span(sprite, clip_span, glyph.opacity * opacity);
                    apply_markers(sprite, layer, &mut self.report);
                }
                out.push(BakedLayer {
                    composition: composition_name.to_string(),
                    osb_layer,
                    name: synthetic.name,
                    object,
                });
            }
            return true;
        }
        let Ok(story_path) = self.write_texture(hash, &texture.image) else {
            return false;
        };
        let mut synthetic = layer.clone();
        synthetic.layer_type = AeLayerType::Image;
        synthetic.path = Some(story_path.clone());
        synthetic.origin = OsbOrigin::Centre;
        synthetic.parent_id = None;
        synthetic.expressions.clear();
        synthetic.shapes.clear();
        synthetic.text = None;
        synthetic.solid = None;
        synthetic.masks.clear();
        synthetic.matte = None;
        synthetic.layer_styles.clear();
        synthetic.effects.clear();
        synthetic.primitive = None;
        synthetic.puppet = None;
        synthetic.adjustment = false;
        synthetic
            .channels
            .retain(|channel| channel.property != "fillColor" && channel.property != "strokeColor");
        if let Some(center) = warped_center {
            set_warped_transform(&mut synthetic, center);
        }
        scale_channels(&mut synthetic, render_scale);
        let (osb_layer, mut object) = bake_layer_with_layer(&synthetic, self.options, forced_layer);
        if let BakedObject::Sprite(sprite) = &mut object {
            sprite.texture_path = story_path;
            compensate_sprite_scale(sprite, render_scale);
            clip_sprite_span(sprite, clip_span, opacity);
            apply_markers(sprite, layer, &mut self.report);
        }
        out.push(BakedLayer {
            composition: composition_name.to_string(),
            osb_layer,
            name: layer.name.clone(),
            object,
        });
        true
    }

    #[allow(clippy::too_many_arguments)]
    fn bake_animation_layer(
        &mut self,
        composition_name: &str,
        comp: &AeItem,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        source_layer: Option<&AeLayer>,
        warp: bool,
        frame_count: i32,
        frame_delay: f64,
        render_scale: f64,
        clip_span: Option<(f64, f64)>,
        out: &mut Vec<BakedLayer>,
    ) -> bool {
        let raster_layer = source_layer.unwrap_or(layer);
        let matte_layer = find_matte_layer(comp, layer).cloned();
        let span = Some((
            layer.start_time.min(layer.end_time),
            layer.start_time.max(layer.end_time),
        ));
        let mut hash = base_hash(
            comp,
            layer,
            matte_layer.as_ref(),
            false,
            &[],
            render_scale,
            span,
            super::ae_projection::fingerprint(comp, raster_layer, self.options),
        );
        hash = fnv(hash, &frame_count.to_le_bytes());
        hash = fnv_number(hash, frame_delay);
        let mut frames = Vec::with_capacity(frame_count as usize);
        for frame in 0..frame_count {
            let time = layer.start_time + f64::from(frame) * frame_delay;
            let weights =
                text_animator_weights(raster_layer, comp, self.options, &mut self.report, time);
            let Some(mut texture) =
                self.render_tex(raster_layer, comp, false, &weights, time, render_scale)
            else {
                return false;
            };
            transform::apply_lights(&mut texture.image, comp);
            if let Some(matte) = &matte_layer {
                if let Some(matte_texture) =
                    self.render_tex(matte, comp, false, &[], time, render_scale)
                {
                    let matte_mode = layer.matte.as_ref();
                    let inverted = matte_mode.is_some_and(|matte| {
                        matte.inverted || matte.mode.to_ascii_lowercase().contains("inverted")
                    });
                    let luma = matte_mode
                        .is_some_and(|matte| matte.mode.to_ascii_lowercase().contains("luma"));
                    let target_pos = Vec2::new(
                        evaluate_layer_channel(layer, "position", "x", time, 0.0),
                        evaluate_layer_channel(layer, "position", "y", time, 0.0),
                    );
                    let matte_pos = Vec2::new(
                        evaluate_layer_channel(matte, "position", "x", time, 0.0),
                        evaluate_layer_channel(matte, "position", "y", time, 0.0),
                    );
                    let offset = Vec2::new(
                        (target_pos.x - matte_pos.x) * render_scale,
                        (target_pos.y - matte_pos.y) * render_scale,
                    );
                    apply_matte_image(
                        &mut texture.image,
                        &matte_texture.image,
                        offset,
                        inverted,
                        luma,
                    );
                } else {
                    return false;
                }
            }
            frames.push(texture.image);
        }
        let mut warped_center = None;
        if warp && !frames.is_empty() {
            let mut quads = Vec::with_capacity(frames.len());
            let mut min = Vec2::new(f64::INFINITY, f64::INFINITY);
            let mut max = Vec2::new(f64::NEG_INFINITY, f64::NEG_INFINITY);
            let mut valid = true;
            for (index, frame) in frames.iter().enumerate() {
                let time = layer.start_time + index as f64 * frame_delay;
                let (width, height) = frame.dimensions();
                let Some(quad) = super::ae_projection::project_quad(
                    comp,
                    raster_layer,
                    time,
                    width,
                    height,
                    render_scale,
                    self.options,
                ) else {
                    valid = false;
                    break;
                };
                let (frame_min, frame_max) = super::ae_projection::quad_bounds(&quad);
                min = Vec2::new(min.x.min(frame_min.x), min.y.min(frame_min.y));
                max = Vec2::new(max.x.max(frame_max.x), max.y.max(frame_max.y));
                quads.push(quad);
            }
            if valid {
                let warped: Option<Vec<RgbaImage>> = frames
                    .iter()
                    .zip(&quads)
                    .map(|(frame, quad)| {
                        super::ae_projection::warp_quad_into(frame, quad, min, max, render_scale)
                    })
                    .collect();
                if let Some(warped) = warped {
                    frames = warped;
                    warped_center = Some(Vec2::new((min.x + max.x) / 2.0, (min.y + max.y) / 2.0));
                }
            }
        }
        let base_path = format!("{}{:016x}.png", self.texture_prefix, hash);
        for (index, image) in frames.iter().enumerate() {
            if write_frame(self, hash, index, image).is_err() {
                return false;
            }
        }
        self.report.animations.push(base_path.clone());
        self.report.baked_frames = self.report.baked_frames.saturating_add(frames.len() as u32);
        let mut synthetic = layer.clone();
        synthetic.layer_type = AeLayerType::Image;
        synthetic.path = Some(base_path.clone());
        synthetic.origin = OsbOrigin::Centre;
        synthetic.parent_id = None;
        synthetic.expressions.clear();
        synthetic.shapes.clear();
        synthetic.text = None;
        synthetic.solid = None;
        synthetic.masks.clear();
        synthetic.matte = None;
        synthetic.layer_styles.clear();
        synthetic.effects.clear();
        synthetic.primitive = None;
        synthetic.puppet = None;
        synthetic.adjustment = false;
        synthetic.auto_gen = false;
        synthetic.channels.retain(|channel| {
            matches!(
                channel.property.as_str(),
                "position" | "anchorPoint" | "scale" | "rotation" | "opacity"
            )
        });
        if let Some(center) = warped_center {
            set_warped_transform(&mut synthetic, center);
        }
        scale_channels(&mut synthetic, render_scale);
        let opacity = evaluate_layer_channel(layer, "opacity", "", layer.start_time, 1.0);
        let (osb_layer, mut object) = bake_layer_with_layer(&synthetic, self.options, forced_layer);
        if let BakedObject::Sprite(sprite) = &mut object {
            sprite.texture_path = base_path;
            sprite.animation = Some(AnimationMeta {
                frame_count,
                frame_delay,
                loop_type: OsbLoopType::LoopOnce,
            });
            compensate_sprite_scale(sprite, render_scale);
            clip_sprite_span(sprite, clip_span, opacity);
            if clip_span.is_none() {
                apply_markers(sprite, layer, &mut self.report);
            }
        }
        out.push(BakedLayer {
            composition: composition_name.to_string(),
            osb_layer,
            name: layer.name.clone(),
            object,
        });
        true
    }

    #[allow(clippy::too_many_arguments)]
    fn bake_segmented_layer(
        &mut self,
        composition_name: &str,
        comp: &AeItem,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        source_layer: Option<&AeLayer>,
        warp: bool,
        segments: &[(f64, f64)],
        out: &mut Vec<BakedLayer>,
    ) {
        let start = layer.start_time.min(layer.end_time);
        let end = layer.start_time.max(layer.end_time);
        let overlap = self.options.segment_overlap_ms.max(0.0);
        let rests = super::ae_frames::supported_segments(segments, start, end, overlap);
        let animation_scale = self.options.render_scale(true);
        let sprite_scale = self.options.render_scale(false);
        let mut rest_index = 0usize;
        let mut seg_index = 0usize;
        while seg_index < segments.len() || rest_index < rests.len() {
            let next_rest = rests.get(rest_index).map_or(f64::INFINITY, |span| span.0);
            let next_seg = segments.get(seg_index).map_or(f64::INFINITY, |span| span.0);
            if next_rest <= next_seg {
                let (rest_start, rest_end) = rests[rest_index];
                rest_index += 1;
                let mut rest_layer = layer.clone();
                rest_layer.start_time = rest_start;
                rest_layer.end_time = rest_end;
                if !self.bake_single_texture(
                    composition_name,
                    comp,
                    &rest_layer,
                    forced_layer,
                    source_layer,
                    warp,
                    sprite_scale,
                    Some((rest_start, rest_end)),
                    out,
                ) {
                    self.bake_base(composition_name, &rest_layer, forced_layer, out);
                }
            } else {
                let (seg_start, seg_end) = segments[seg_index];
                seg_index += 1;
                let mut seg_layer = layer.clone();
                seg_layer.start_time = seg_start;
                seg_layer.end_time = seg_end;
                let (frame_count, frame_delay) = {
                    let report = &mut self.report;
                    super::ae_frames::frame_timing(comp, &seg_layer, self.options, report)
                };
                let ok = if frame_count > 1 {
                    self.bake_animation_layer(
                        composition_name,
                        comp,
                        &seg_layer,
                        forced_layer,
                        source_layer,
                        warp,
                        frame_count,
                        frame_delay,
                        animation_scale,
                        Some((seg_start, seg_end)),
                        out,
                    )
                } else {
                    self.bake_single_texture(
                        composition_name,
                        comp,
                        &seg_layer,
                        forced_layer,
                        source_layer,
                        warp,
                        sprite_scale,
                        Some((seg_start, seg_end)),
                        out,
                    )
                };
                if !ok {
                    self.bake_base(composition_name, &seg_layer, forced_layer, out);
                }
            }
        }
    }
}
