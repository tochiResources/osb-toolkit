//! After Effects baking with texture rendering, parents, precomps, mattes,
//! markers and camera/light projection.

use std::collections::HashSet;

use image::RgbaImage;
use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::after_effects::{AeItem, AeLayer, AeLayerType, AeProject};
use crate::math::Vec2;
use crate::storyboarding::{OsbLayer, Storyboard};

use super::ae_bake_support::{
    apply_markers, apply_matte_image, encode_png, evaluate_layer_channel, find_matte_layer, fnv,
    fnv_number, glyph_channels, strip_texture_identity, text_animator_weights,
    texture_story_prefix,
};
use super::ae_bake_transform as transform;
use super::ae_raster::{AeLayerRenderRequest, AeRasterizer};
use super::after_effects::{
    bake_layer_with_layer, composition_osb_layer, find_composition, is_structured_comp_name,
    is_structured_main, prepared_project, structured_prefix, AeStoryboardOptions, BakedLayer,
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
    }
}

struct BakeContext<'a> {
    options: &'a AeStoryboardOptions,
    rasterizer: Option<&'a mut dyn AeRasterizer>,
    report: AeBakeReport,
    written: HashSet<String>,
    texture_prefix: String,
    seen_audio: HashSet<(String, i64)>,
    comp_stack: HashSet<u32>,
}

pub fn bake_ae_layers_with<'a>(
    project: &'a AeProject,
    options: &'a AeStoryboardOptions,
    rasterizer: Option<&'a mut dyn AeRasterizer>,
) -> Result<(Vec<BakedLayer>, AeBakeReport), String> {
    let prepared = prepared_project(project, options);
    let project = prepared.as_ref();
    let mut context = BakeContext {
        options,
        rasterizer,
        report: AeBakeReport::default(),
        written: HashSet::new(),
        texture_prefix: texture_story_prefix(options),
        seen_audio: HashSet::new(),
        comp_stack: HashSet::new(),
    };
    let mut out = Vec::new();
    let compositions: Vec<&AeItem> = project.compositions().collect();
    if let Some(name) = &options.composition {
        if let Some(composition) = compositions.iter().find(|item| item.name == *name) {
            if is_structured_comp_name(&composition.name) {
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
                let mut stack = HashSet::new();
                context.bake_structured_comp(
                    project, main, &main.name, None, false, &mut out, &mut stack,
                );
            }
        } else {
            for composition in compositions {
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
    let mut storyboard = Storyboard::new();
    for layer in baked {
        let target = storyboard.layer(layer.osb_layer);
        match layer.object {
            BakedObject::Sprite(sprite) => {
                target.add_sprite(*sprite);
            }
            BakedObject::Sample(sample) => {
                target.create_sample(sample.path, sample.time, sample.volume);
            }
        }
    }
    Ok((storyboard, report))
}

impl BakeContext<'_> {
    fn render_tex(
        &mut self,
        layer: &AeLayer,
        comp: &AeItem,
        per_glyph: bool,
        weights: &[Vec<f64>],
    ) -> Option<super::ae_raster::AeLayerTexture> {
        let supersample = self.options.texture_supersample.max(1);
        let request = AeLayerRenderRequest {
            layer,
            comp,
            per_glyph_text: per_glyph,
            supersample,
            animator_expression_weights: weights.to_vec(),
        };
        let rasterizer = self.rasterizer.as_deref_mut()?;
        match rasterizer.render_layer(&request) {
            Ok(texture) => Some(texture),
            Err(error) => {
                self.report
                    .unsupported
                    .push(format!("raster-error: `{}`: {error}", layer.name));
                None
            }
        }
    }

    fn write_texture(&mut self, hash: u64, image: &RgbaImage) -> Result<String, String> {
        let file_name = format!("{hash:016x}.png");
        let story_path = format!("{}{}", self.texture_prefix, file_name);
        if self.written.insert(story_path.clone()) {
            if let Some(directory) = &self.options.texture_directory {
                let directory = directory.trim_end_matches(['/', '\\']);
                let disk_path = if directory.is_empty() {
                    file_name.clone()
                } else {
                    format!("{directory}/{file_name}")
                };
                if !osb_core::io::exists(&disk_path) {
                    if let Some(parent) = std::path::Path::new(&disk_path).parent() {
                        if !parent.as_os_str().is_empty() {
                            osb_core::io::create_dir_all(parent)
                                .map_err(|error| error.to_string())?;
                        }
                    }
                    osb_core::io::write(&disk_path, encode_png(image)?)
                        .map_err(|error| error.to_string())?;
                }
            }
            self.report.textures.push(story_path.clone());
        }
        Ok(story_path)
    }

    fn bake_base(
        &mut self,
        composition_name: &str,
        layer: &AeLayer,
        forced_layer: Option<OsbLayer>,
        out: &mut Vec<BakedLayer>,
    ) {
        let (osb_layer, mut object) = bake_layer_with_layer(layer, self.options, forced_layer);
        if let BakedObject::Sprite(sprite) = &mut object {
            apply_markers(sprite, layer, &mut self.report);
        }
        out.push(BakedLayer {
            composition: composition_name.to_string(),
            osb_layer,
            name: layer.name.clone(),
            object,
        });
    }

    fn bake_vector_layer(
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
        let per_glyph = self.options.per_glyph_text && layer.text.is_some();
        let weights = text_animator_weights(layer, comp, self.options, &mut self.report);
        let matte_layer = find_matte_layer(comp, layer).cloned();
        let hash_input = strip_texture_identity(layer);
        let mut hash = 0xcbf2_9ce4_8422_2325u64;
        hash = fnv(hash, &serde_json::to_vec(&hash_input).unwrap_or_default());
        hash = fnv(hash, &comp.width.to_le_bytes());
        hash = fnv(hash, &comp.height.to_le_bytes());
        hash = fnv(hash, &[u8::from(per_glyph)]);
        hash = fnv(hash, &serde_json::to_vec(&weights).unwrap_or_default());
        if let Some(matte) = &matte_layer {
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
        let Some(mut texture) = self.render_tex(layer, comp, per_glyph, &weights) else {
            self.bake_base(composition_name, layer, forced_layer, out);
            return;
        };
        transform::apply_lights(&mut texture.image, comp);
        let matte_texture = match &matte_layer {
            Some(matte) => self.render_tex(matte, comp, false, &[]),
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
                synthetic.origin = crate::storyboarding::OsbOrigin::Centre;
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
        synthetic.origin = crate::storyboarding::OsbOrigin::Centre;
        synthetic.parent_id = None;
        synthetic.expressions.clear();
        synthetic.shapes.clear();
        synthetic.text = None;
        synthetic.solid = None;
        synthetic.masks.clear();
        synthetic.matte = None;
        synthetic.layer_styles.clear();
        synthetic.effects.clear();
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
        if !layer.layer_type.is_supported() {
            if !matches!(
                layer.layer_type,
                AeLayerType::Camera | AeLayerType::Light | AeLayerType::NullLayer
            ) {
                self.report.unsupported.push(format!(
                    "layer-type: `{}` ({:?})",
                    layer.name, layer.layer_type
                ));
            }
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
        if layer.three_d {
            self.report.unsupported.push(format!(
                "3d: advanced 3D internals skipped for `{}`, using 2D projection",
                layer.name
            ));
        }
        if !layer.effects.is_empty() && layer.effects_enabled {
            for effect in &layer.effects {
                if effect.enabled {
                    self.report.unsupported.push(format!(
                        "effect: `{}` on `{}`",
                        effect.match_name, layer.name
                    ));
                }
            }
        }
        if !matches!(layer.blending_mode.as_str(), "Normal" | "Add" | "Dissolve")
            && !layer.blending_mode.is_empty()
        {
            self.report.unsupported.push(format!(
                "blend-mode: `{}` on `{}` baked without native osu! blend support",
                layer.blending_mode, layer.name
            ));
        }
        let mut flattened = transform::flatten_parent_layer(comp, layer, &mut self.report);
        transform::project_camera_layer(comp, &mut flattened);
        match flattened.layer_type {
            AeLayerType::Shape | AeLayerType::Text | AeLayerType::Solid | AeLayerType::Vector => {
                self.bake_vector_layer(composition_name, comp, &flattened, forced_layer, out);
            }
            _ => self.bake_base(composition_name, &flattened, forced_layer, out),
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
