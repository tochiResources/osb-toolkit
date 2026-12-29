//! `Mask` and `Render` operations: sprite masks and render-bake plans.

use serde_json::Value;

use super::parse_request;
use crate::{error_json, to_json};

pub(super) fn masked(
    sprite: &osb_api::StoryboardSprite,
    mask: &osb_api::mask::Mask,
    options: &osb_api::mask::MaskOptions,
) -> (osb_api::StoryboardSprite, osb_api::mask::MaskReport) {
    let mut runtime = sprite.to_runtime();
    let report = osb_runtime::storyboarding::mask::mask_sprite(&mut runtime, mask, options);
    let mut result = osb_api::StoryboardSprite::from(&runtime);
    result.index = sprite.index;
    (result, report)
}

pub(super) fn mask_sprite(value: &Value) -> String {
    let request: osb_api::mask::MaskSpriteRequest = request!(value);
    let (sprite, report) = masked(
        &request.sprite,
        &request.mask,
        &request.options.unwrap_or_default(),
    );
    to_json(&osb_api::mask::MaskSpriteResult { sprite, report })
}

pub(super) fn mask_layer(value: &Value) -> String {
    let request: osb_api::mask::MaskLayerRequest = request!(value);
    let options = request.options.unwrap_or_default();
    let mut storyboard = request.storyboard;
    let Some(layer) = storyboard
        .layers
        .iter_mut()
        .find(|layer| layer.identifier == request.layer)
    else {
        return error_json(&format!("no layer `{}`", request.layer));
    };
    let mut reports = Vec::with_capacity(layer.sprites.len());
    for sprite in &mut layer.sprites {
        let (result, report) = masked(sprite, &request.mask, &options);
        *sprite = result;
        reports.push(report);
    }
    to_json(&osb_api::mask::MaskLayerResult {
        storyboard,
        reports,
    })
}

pub(super) fn render_plan_bakes(value: &Value) -> String {
    let request: osb_api::mask::RenderPlanBakesRequest = request!(value);
    to_json(&osb_runtime::render::bakes::plan_bakes(
        &request.project,
        &request.options.unwrap_or_default(),
    ))
}
