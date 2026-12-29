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
use super::after_effects::{
    bake_layer_with_layer, storyboard_effects, AeStoryboardOptions, BakedLayer, BakedObject,
};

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

fn command_channel_property(property: &str) -> bool {
    matches!(
        property,
        "position" | "anchorPoint" | "scale" | "rotation" | "opacity" | "fillColor" | "strokeColor"
    )
}

fn can_bake_animated_glyphs(comp: &AeItem, layer: &AeLayer) -> bool {
    if layer.layer_type != AeLayerType::Text || !super::ae_frames::animated_text(layer) {
        return false;
    }
    if layer
        .text
        .as_ref()
        .is_none_or(|text| text.animators.is_empty())
    {
        return false;
    }
    let layer_post_effects = layer.effects_enabled
        && layer
            .effects
            .iter()
            .any(|effect| effect.enabled && !crate::after_effects::is_native_fill_effect(effect));
    let adjustment_effects =
        super::ae_frames::adjustment_layers(comp, layer)
            .iter()
            .any(|adjustment| {
                adjustment.effects_enabled && adjustment.effects.iter().any(|effect| effect.enabled)
            });
    if layer_post_effects || adjustment_effects {
        return false;
    }
    if !layer.masks.is_empty()
        || layer.primitive.is_some()
        || layer.puppet.as_ref().is_some_and(|puppet| puppet.enabled)
    {
        return false;
    }
    layer
        .channels
        .iter()
        .all(|channel| command_channel_property(&channel.property) || channel.keyframes.len() <= 1)
}

fn glyph_sample_times(comp: &AeItem, layer: &AeLayer, options: &AeStoryboardOptions) -> Vec<f64> {
    let start = layer.start_time.min(layer.end_time);
    let end = layer.start_time.max(layer.end_time);
    let mut times = vec![start, end];
    super::ae_frames::text_animator_times(layer, &mut times);
    for channel in &layer.channels {
        if command_channel_property(&channel.property) {
            times.extend(channel.keyframes.iter().map(|key| key.time));
        }
    }
    times.retain(|time| time.is_finite());
    let max_samples = options.max_baked_frames.unwrap_or(600).clamp(2, 2000) as usize;
    let rate = super::ae_frames::frame_rate(comp, layer, options);
    let step = (1000.0 / rate.max(1.0)).max(1.0);
    if end > start {
        let mut time = start + step;
        while time < end {
            times.push(time);
            time += step;
        }
    }
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    if times.len() > max_samples {
        let sampled: Vec<f64> = (0..max_samples)
            .map(|index| {
                if max_samples <= 1 {
                    start
                } else {
                    start + (end - start) * index as f64 / (max_samples - 1) as f64
                }
            })
            .collect();
        return sampled;
    }
    times
}

fn glyph_keyframe(time: f64, value: f64) -> crate::after_effects::AeKeyframe {
    crate::after_effects::AeKeyframe {
        time,
        value,
        ..crate::after_effects::AeKeyframe::default()
    }
}

impl BakeContext<'_> {
    #[allow(clippy::too_many_arguments)]
    fn bake_animated_glyph_layer(
        &mut self,
        composition_name: &str,
        comp: &AeItem,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        warp: bool,
        out: &mut Vec<BakedLayer>,
    ) -> bool {
        let _ = warp;
        let render_scale = self.options.render_scale(false);
        let times = glyph_sample_times(comp, layer, self.options);
        let mut samples: Vec<(f64, Vec<super::ae_raster::AeGlyphTexture>)> =
            Vec::with_capacity(times.len());
        for &time in &times {
            let weights = text_animator_weights(layer, comp, self.options, &mut self.report, time);
            let Some(texture) = self.render_tex(layer, comp, true, &weights, time, render_scale)
            else {
                return false;
            };
            if texture.glyphs.is_empty() {
                return false;
            }
            samples.push((time, texture.glyphs));
        }
        let count = samples[0].1.len();
        let mut glyphs_by_index: Vec<Vec<&super::ae_raster::AeGlyphTexture>> =
            vec![Vec::with_capacity(samples.len()); count];
        for (_, glyphs) in &samples {
            if glyphs.len() != count {
                return false;
            }
            for (position, glyph) in glyphs.iter().enumerate() {
                if glyphs_by_index[position]
                    .last()
                    .is_some_and(|previous| previous.glyph_index != glyph.glyph_index)
                {
                    return false;
                }
                glyphs_by_index[position].push(glyph);
            }
        }
        let mut built_out = Vec::new();
        let stripped = strip_texture_identity(layer);
        for glyphs in &glyphs_by_index {
            let Some(first) = glyphs.first().copied() else {
                return false;
            };
            let mut paths = Vec::with_capacity(glyphs.len());
            for glyph in glyphs {
                let mut hash = 0xcbf2_9ce4_8422_2325u64;
                hash = fnv(hash, &serde_json::to_vec(&stripped).unwrap_or_default());
                hash = fnv(hash, &comp.width.to_le_bytes());
                hash = fnv(hash, &comp.height.to_le_bytes());
                hash = fnv_number(hash, render_scale);
                hash = fnv(hash, &(glyph.glyph_index as u64).to_le_bytes());
                let (width, height) = glyph.image.dimensions();
                hash = fnv(hash, &width.to_le_bytes());
                hash = fnv(hash, &height.to_le_bytes());
                hash = fnv(hash, glyph.image.as_raw());
                let Ok(path) = self.write_texture(hash, &glyph.image) else {
                    return false;
                };
                paths.push(path);
            }
            let base_path = paths[0].clone();
            let mut texture_swaps = Vec::new();
            let mut current_texture = base_path.clone();
            for (&time, path) in times.iter().zip(paths.iter()).skip(1) {
                if *path != current_texture {
                    texture_swaps.push(crate::storyboarding::TextureSwap {
                        time,
                        texture_path: path.clone(),
                    });
                    current_texture = path.clone();
                }
            }
            let mut channels = Vec::new();
            let mut push = |property: &str, axis: &str, values: Vec<f64>| {
                channels.push(crate::after_effects::AeChannel {
                    property: property.to_string(),
                    axis: axis.to_string(),
                    keyframes: times
                        .iter()
                        .zip(values)
                        .map(|(&time, value)| glyph_keyframe(time, value))
                        .collect(),
                });
            };
            let mut position_x = Vec::with_capacity(times.len());
            let mut position_y = Vec::with_capacity(times.len());
            let mut scale_x = Vec::with_capacity(times.len());
            let mut scale_y = Vec::with_capacity(times.len());
            let mut rotation = Vec::with_capacity(times.len());
            let mut opacity = Vec::with_capacity(times.len());
            let mut colors = Vec::with_capacity(times.len());
            let native_fill = crate::after_effects::has_native_fill_animation(layer);
            let fill_keys = layer
                .channels
                .iter()
                .find(|channel| channel.property == "fillColor")
                .map(|channel| channel.keyframes.as_slice());
            for (&time, glyph) in times.iter().zip(glyphs.iter()) {
                let center =
                    Vec2::new(glyph.center.x / render_scale, glyph.center.y / render_scale);
                position_x
                    .push(evaluate_layer_channel(layer, "position", "x", time, 0.0) + center.x);
                position_y
                    .push(evaluate_layer_channel(layer, "position", "y", time, 0.0) + center.y);
                scale_x
                    .push(evaluate_layer_channel(layer, "scale", "x", time, 1.0) * glyph.scale.x);
                scale_y
                    .push(evaluate_layer_channel(layer, "scale", "y", time, 1.0) * glyph.scale.y);
                rotation.push(
                    evaluate_layer_channel(layer, "rotation", "", time, 0.0) + glyph.rotation,
                );
                opacity
                    .push(evaluate_layer_channel(layer, "opacity", "", time, 1.0) * glyph.opacity);
                let color = if native_fill {
                    fill_keys
                        .and_then(|keys| crate::after_effects::sample_channel_keyframes(keys, time))
                        .and_then(|(_, text)| text)
                        .unwrap_or_else(|| glyph.color.clone())
                } else {
                    glyph.color.clone()
                };
                colors.push(color);
            }
            push("position", "x", position_x);
            push("position", "y", position_y);
            push("scale", "x", scale_x);
            push("scale", "y", scale_y);
            push("rotation", "", rotation);
            push("opacity", "", opacity);
            channels.push(crate::after_effects::AeChannel {
                property: "fillColor".to_string(),
                axis: String::new(),
                keyframes: times
                    .iter()
                    .zip(colors)
                    .map(|(&time, color)| crate::after_effects::AeKeyframe {
                        time,
                        value: 0.0,
                        text: Some(color),
                        ..crate::after_effects::AeKeyframe::default()
                    })
                    .collect(),
            });
            let mut synthetic = layer.clone();
            synthetic.name = format!("{} [{}]", layer.name, first.glyph_index);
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
            synthetic.channels = channels;
            synthetic
                .channels
                .retain(|channel| channel.property != "strokeColor");
            scale_channels(&mut synthetic, render_scale);
            let (osb_layer, mut object) =
                bake_layer_with_layer(&synthetic, self.options, forced_layer);
            if let BakedObject::Sprite(sprite) = &mut object {
                sprite.texture_path = base_path;
                sprite.texture_swaps = texture_swaps;
                compensate_sprite_scale(sprite, render_scale);
                apply_markers(sprite, layer, &mut self.report);
            }
            built_out.push(BakedLayer {
                composition: composition_name.to_string(),
                osb_layer,
                name: synthetic.name,
                object,
                effects: storyboard_effects(comp, layer),
            });
        }
        if built_out.is_empty() {
            return false;
        }
        out.extend(built_out);
        true
    }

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
            self.bake_base(comp, composition_name, layer, forced_layer, out);
            return;
        }
        if can_bake_animated_glyphs(comp, layer)
            && self.bake_animated_glyph_layer(
                composition_name,
                comp,
                layer,
                forced_layer,
                warp,
                out,
            )
        {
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
                self.bake_base(comp, composition_name, layer, forced_layer, out);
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
            self.bake_base(comp, composition_name, layer, forced_layer, out);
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
        let native_fill = crate::after_effects::has_native_fill_animation(layer);
        let mut prepared_layer;
        let layer = if native_fill {
            prepared_layer = layer.clone();
            crate::after_effects::prepare_raster_layer(&mut prepared_layer);
            &prepared_layer
        } else {
            layer
        };
        let prepared_source = if native_fill {
            source_layer.map(|source| {
                let mut cloned = source.clone();
                crate::after_effects::prepare_raster_layer(&mut cloned);
                cloned
            })
        } else {
            None
        };
        let source_layer = prepared_source.as_ref().or(source_layer);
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
                if native_fill {
                    if let Some(fill_channel) = layer
                        .channels
                        .iter()
                        .find(|channel| channel.property == "fillColor")
                        .map(|channel| channel.keyframes.clone())
                    {
                        if let Some(color_channel) = synthetic
                            .channels
                            .iter_mut()
                            .find(|channel| channel.property == "fillColor")
                        {
                            color_channel.keyframes = fill_channel;
                        }
                    }
                }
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
                    effects: storyboard_effects(comp, layer),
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
        if native_fill {
            synthetic
                .channels
                .retain(|channel| channel.property != "strokeColor");
        } else {
            synthetic.channels.retain(|channel| {
                channel.property != "fillColor" && channel.property != "strokeColor"
            });
        }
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
            effects: storyboard_effects(comp, layer),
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
        let native_fill = crate::after_effects::has_native_fill_animation(layer);
        let mut prepared_layer;
        let layer = if native_fill {
            prepared_layer = layer.clone();
            crate::after_effects::prepare_raster_layer(&mut prepared_layer);
            &prepared_layer
        } else {
            layer
        };
        let prepared_source = if native_fill {
            source_layer.map(|source| {
                let mut cloned = source.clone();
                crate::after_effects::prepare_raster_layer(&mut cloned);
                cloned
            })
        } else {
            None
        };
        let source_layer = prepared_source.as_ref().or(source_layer);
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
            ) || (native_fill && channel.property == "fillColor")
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
            effects: storyboard_effects(comp, layer),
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
                    self.bake_base(comp, composition_name, &rest_layer, forced_layer, out);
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
                    self.bake_base(comp, composition_name, &seg_layer, forced_layer, out);
                }
            }
        }
    }
}
