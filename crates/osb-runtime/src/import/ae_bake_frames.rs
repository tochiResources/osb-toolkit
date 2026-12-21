//! Automatic CPU texture baking: single textures and animation frame
//! sequences for effects, adjustments, masks, Puppet and primitives.

use image::RgbaImage;

use crate::after_effects::{AeItem, AeLayer, AeLayerType};
use crate::math::Vec2;
use crate::storyboarding::{AnimationMeta, OsbLayer, OsbLoopType, OsbOrigin};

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

fn base_hash(
    comp: &AeItem,
    layer: &AeLayer,
    matte: Option<&AeLayer>,
    per_glyph: bool,
    weights: &[Vec<f64>],
) -> u64 {
    let hash_input = strip_texture_identity(layer);
    let mut hash = 0xcbf2_9ce4_8422_2325u64;
    hash = fnv(hash, &serde_json::to_vec(&hash_input).unwrap_or_default());
    hash = fnv(hash, &comp.width.to_le_bytes());
    hash = fnv(hash, &comp.height.to_le_bytes());
    hash = fnv(hash, &[u8::from(per_glyph)]);
    hash = fnv(hash, &serde_json::to_vec(&weights).unwrap_or_default());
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

fn write_frame(
    context: &mut BakeContext<'_>,
    base_hash: u64,
    index: usize,
    image: &RgbaImage,
) -> Result<String, String> {
    let file_name = format!("{base_hash:016x}{index}.png");
    let story_path = format!("{}{}", context.texture_prefix, file_name);
    if context.written.insert(story_path.clone()) {
        if let Some(directory) = &context.options.texture_directory {
            let directory = directory.trim_end_matches(['/', '\\']);
            let disk_path = if directory.is_empty() {
                file_name.clone()
            } else {
                format!("{directory}/{file_name}")
            };
            if !osb_core::io::exists(&disk_path) {
                if let Some(parent) = std::path::Path::new(&disk_path).parent() {
                    if !parent.as_os_str().is_empty() {
                        osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
                    }
                }
                osb_core::io::write(&disk_path, encode_png(image)?)
                    .map_err(|error| error.to_string())?;
            }
        }
        context.report.textures.push(story_path.clone());
    }
    Ok(story_path)
}

impl BakeContext<'_> {
    pub(super) fn bake_vector_layer(
        &mut self,
        composition_name: &str,
        comp: &AeItem,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        out: &mut Vec<BakedLayer>,
    ) {
        if self.rasterizer.is_none() || !self.options.bake_textures {
            self.bake_base(composition_name, layer, forced_layer, out);
            return;
        }
        let frame_bake =
            self.options.auto_bake_frames && super::ae_frames::needs_animation_frames(comp, layer);
        if frame_bake {
            let (frame_count, frame_delay) = {
                let report = &mut self.report;
                super::ae_frames::frame_timing(comp, layer, self.options, report)
            };
            if frame_count > 1 {
                self.bake_animation_layer(
                    composition_name,
                    comp,
                    layer,
                    forced_layer,
                    frame_count,
                    frame_delay,
                    out,
                );
                return;
            }
        }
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
        let hash = base_hash(comp, layer, matte_layer.as_ref(), per_glyph, &weights);
        let Some(mut texture) = self.render_tex(layer, comp, per_glyph, &weights, layer.start_time)
        else {
            self.bake_base(composition_name, layer, forced_layer, out);
            return;
        };
        transform::apply_lights(&mut texture.image, comp);
        let matte_texture = match &matte_layer {
            Some(matte) => self.render_tex(matte, comp, false, &[], layer.start_time),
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
            let offset = Vec2::new(target_pos.x - matte_pos.x, target_pos.y - matte_pos.y);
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
        let start = layer.start_time;
        let end = layer.end_time;
        if per_glyph && !texture.glyphs.is_empty() {
            for glyph in texture.glyphs {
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
                let (osb_layer, mut object) =
                    bake_layer_with_layer(&synthetic, self.options, forced_layer);
                if let BakedObject::Sprite(sprite) = &mut object {
                    sprite.texture_path = story_path;
                    apply_markers(sprite, layer, &mut self.report);
                }
                out.push(BakedLayer {
                    composition: composition_name.to_string(),
                    osb_layer,
                    name: synthetic.name,
                    object,
                });
            }
            return;
        }
        let Ok(story_path) = self.write_texture(hash, &texture.image) else {
            self.bake_base(composition_name, layer, forced_layer, out);
            return;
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
        let (osb_layer, mut object) = bake_layer_with_layer(&synthetic, self.options, forced_layer);
        if let BakedObject::Sprite(sprite) = &mut object {
            sprite.texture_path = story_path;
            apply_markers(sprite, layer, &mut self.report);
        }
        out.push(BakedLayer {
            composition: composition_name.to_string(),
            osb_layer,
            name: layer.name.clone(),
            object,
        });
    }

    #[allow(clippy::too_many_arguments)]
    fn bake_animation_layer(
        &mut self,
        composition_name: &str,
        comp: &AeItem,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        frame_count: i32,
        frame_delay: f64,
        out: &mut Vec<BakedLayer>,
    ) {
        let matte_layer = find_matte_layer(comp, layer).cloned();
        let mut hash = base_hash(comp, layer, matte_layer.as_ref(), false, &[]);
        hash = fnv(hash, &frame_count.to_le_bytes());
        hash = fnv_number(hash, frame_delay);
        let mut frames = Vec::with_capacity(frame_count as usize);
        for frame in 0..frame_count {
            let time = layer.start_time + f64::from(frame) * frame_delay;
            let weights = text_animator_weights(layer, comp, self.options, &mut self.report, time);
            let Some(mut texture) = self.render_tex(layer, comp, false, &weights, time) else {
                self.bake_base(composition_name, layer, forced_layer, out);
                return;
            };
            transform::apply_lights(&mut texture.image, comp);
            if let Some(matte) = &matte_layer {
                if let Some(matte_texture) = self.render_tex(matte, comp, false, &[], time) {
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
                    let offset = Vec2::new(target_pos.x - matte_pos.x, target_pos.y - matte_pos.y);
                    apply_matte_image(
                        &mut texture.image,
                        &matte_texture.image,
                        offset,
                        inverted,
                        luma,
                    );
                } else {
                    self.bake_base(composition_name, layer, forced_layer, out);
                    return;
                }
            }
            frames.push(texture.image);
        }
        let base_path = format!("{}{:016x}.png", self.texture_prefix, hash);
        for (index, image) in frames.iter().enumerate() {
            if write_frame(self, hash, index, image).is_err() {
                self.bake_base(composition_name, layer, forced_layer, out);
                return;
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
        let (osb_layer, mut object) = bake_layer_with_layer(&synthetic, self.options, forced_layer);
        if let BakedObject::Sprite(sprite) = &mut object {
            sprite.texture_path = base_path;
            sprite.animation = Some(AnimationMeta {
                frame_count,
                frame_delay,
                loop_type: OsbLoopType::LoopOnce,
            });
            apply_markers(sprite, layer, &mut self.report);
        }
        out.push(BakedLayer {
            composition: composition_name.to_string(),
            osb_layer,
            name: layer.name.clone(),
            object,
        });
    }
}
