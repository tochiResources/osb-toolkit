#[allow(unused_imports)]
use super::*;

use crate::effect::{
    Effect, EffectLayer, EffectLayer2dAddEffectsRequest, EffectLayer2dAddRequest,
    EffectLayer2dGetEffectsRequest, EffectLayer2dGetRequest, EffectLayer2dRemoveEffectsRequest,
    EffectLayer2dRemoveRequest, EffectLayer3dAddEffectsRequest, EffectLayer3dAddRequest,
    EffectLayer3dGetEffectsRequest, EffectLayer3dGetRequest, EffectLayer3dRemoveEffectsRequest,
    EffectLayer3dRemoveRequest, EffectLayerAddEffectsRequest, EffectLayerAddRequest,
    EffectLayerCreateRequest, EffectLayerGetEffectsRequest, EffectLayerGetRequest,
    EffectLayerRemoveEffectsRequest, EffectLayerRemoveRequest, EffectsResult,
};

runtime_op!(
    effect_layer_add_effect,
    "EffectLayer",
    "EffectLayer.addEffect",
    "/runtime/EffectLayer.addEffect",
    "Add one effect to an effect layer; the layer behaves like an After Effects adjustment layer and applies its effects recursively to its sprites, groups and scene objects.",
    EffectLayerAddRequest,
    Effect
);

runtime_op!(
    effect_layer_add_effects,
    "EffectLayer",
    "EffectLayer.addEffects",
    "/runtime/EffectLayer.addEffects",
    "Add several effects to an effect layer and return its effects.",
    EffectLayerAddEffectsRequest,
    EffectsResult
);

runtime_op!(
    effect_layer_remove_effect,
    "EffectLayer",
    "EffectLayer.removeEffect",
    "/runtime/EffectLayer.removeEffect",
    "Remove one effect from an effect layer by index and return the removed effect.",
    EffectLayerRemoveRequest,
    Effect
);

runtime_op!(
    effect_layer_remove_effects,
    "EffectLayer",
    "EffectLayer.removeEffects",
    "/runtime/EffectLayer.removeEffects",
    "Remove several effects from an effect layer by index and return the removed effects.",
    EffectLayerRemoveEffectsRequest,
    EffectsResult
);

runtime_op!(
    effect_layer_get_effect,
    "EffectLayer",
    "EffectLayer.getEffect",
    "/runtime/EffectLayer.getEffect",
    "Look up one effect on an effect layer by index.",
    EffectLayerGetRequest,
    Effect
);

runtime_op!(
    effect_layer_get_effects,
    "EffectLayer",
    "EffectLayer.getEffects",
    "/runtime/EffectLayer.getEffects",
    "Read the effects attached to an effect layer.",
    EffectLayerGetEffectsRequest,
    EffectsResult
);

runtime_op!(
    effect_layer2d_add_effect,
    "EffectLayer2d",
    "EffectLayer2d.addEffect",
    "/runtime/EffectLayer2d.addEffect",
    "Add one effect to a 2D effect layer; its effects apply recursively to the layer's sprites, groups and 2D scene nodes and their children.",
    EffectLayer2dAddRequest,
    Effect
);

runtime_op!(
    effect_layer2d_add_effects,
    "EffectLayer2d",
    "EffectLayer2d.addEffects",
    "/runtime/EffectLayer2d.addEffects",
    "Add several effects to a 2D effect layer and return its effects.",
    EffectLayer2dAddEffectsRequest,
    EffectsResult
);

runtime_op!(
    effect_layer2d_remove_effect,
    "EffectLayer2d",
    "EffectLayer2d.removeEffect",
    "/runtime/EffectLayer2d.removeEffect",
    "Remove one effect from a 2D effect layer by index and return the removed effect.",
    EffectLayer2dRemoveRequest,
    Effect
);

runtime_op!(
    effect_layer2d_remove_effects,
    "EffectLayer2d",
    "EffectLayer2d.removeEffects",
    "/runtime/EffectLayer2d.removeEffects",
    "Remove several effects from a 2D effect layer by index and return the removed effects.",
    EffectLayer2dRemoveEffectsRequest,
    EffectsResult
);

runtime_op!(
    effect_layer2d_get_effect,
    "EffectLayer2d",
    "EffectLayer2d.getEffect",
    "/runtime/EffectLayer2d.getEffect",
    "Look up one effect on a 2D effect layer by index.",
    EffectLayer2dGetRequest,
    Effect
);

runtime_op!(
    effect_layer2d_get_effects,
    "EffectLayer2d",
    "EffectLayer2d.getEffects",
    "/runtime/EffectLayer2d.getEffects",
    "Read the effects attached to a 2D effect layer.",
    EffectLayer2dGetEffectsRequest,
    EffectsResult
);

runtime_op!(
    effect_layer3d_add_effect,
    "EffectLayer3d",
    "EffectLayer3d.addEffect",
    "/runtime/EffectLayer3d.addEffect",
    "Add one effect to a 3D effect layer; its effects apply recursively to the layer's objects, groups and 3D scene nodes and their children.",
    EffectLayer3dAddRequest,
    Effect
);

runtime_op!(
    effect_layer3d_add_effects,
    "EffectLayer3d",
    "EffectLayer3d.addEffects",
    "/runtime/EffectLayer3d.addEffects",
    "Add several effects to a 3D effect layer and return its effects.",
    EffectLayer3dAddEffectsRequest,
    EffectsResult
);

runtime_op!(
    effect_layer3d_remove_effect,
    "EffectLayer3d",
    "EffectLayer3d.removeEffect",
    "/runtime/EffectLayer3d.removeEffect",
    "Remove one effect from a 3D effect layer by index and return the removed effect.",
    EffectLayer3dRemoveRequest,
    Effect
);

runtime_op!(
    effect_layer3d_remove_effects,
    "EffectLayer3d",
    "EffectLayer3d.removeEffects",
    "/runtime/EffectLayer3d.removeEffects",
    "Remove several effects from a 3D effect layer by index and return the removed effects.",
    EffectLayer3dRemoveEffectsRequest,
    EffectsResult
);

runtime_op!(
    effect_layer3d_get_effect,
    "EffectLayer3d",
    "EffectLayer3d.getEffect",
    "/runtime/EffectLayer3d.getEffect",
    "Look up one effect on a 3D effect layer by index.",
    EffectLayer3dGetRequest,
    Effect
);

runtime_op!(
    effect_layer3d_get_effects,
    "EffectLayer3d",
    "EffectLayer3d.getEffects",
    "/runtime/EffectLayer3d.getEffects",
    "Read the effects attached to a 3D effect layer.",
    EffectLayer3dGetEffectsRequest,
    EffectsResult
);

runtime_op!(
    storyboard_object_generator_create_effect_layer,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.createEffectLayer",
    "/runtime/StoryboardObjectGenerator.createEffectLayer",
    "Resolve or create a storyboard layer and bind it to the effect-layer model (an adjustment-like layer whose effects apply recursively to its sprites, groups and scene objects).",
    EffectLayerCreateRequest,
    EffectLayer
);

runtime_op!(
    storyboard_object_generator_get_effect_layer,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.getEffectLayer",
    "/runtime/StoryboardObjectGenerator.getEffectLayer",
    "Resolve or create a storyboard layer and bind it to the effect-layer model.",
    EffectLayerCreateRequest,
    EffectLayer
);

runtime_op!(
    storyboard_object_generator_create_effect_layer2d,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.createEffectLayer2d",
    "/runtime/StoryboardObjectGenerator.createEffectLayer2d",
    "Resolve or create a storyboard layer and bind it to the 2D effect-layer model.",
    EffectLayerCreateRequest,
    crate::layers::Layer2d
);

runtime_op!(
    storyboard_object_generator_get_effect_layer2d,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.getEffectLayer2d",
    "/runtime/StoryboardObjectGenerator.getEffectLayer2d",
    "Resolve or create a storyboard layer and bind it to the 2D effect-layer model.",
    EffectLayerCreateRequest,
    crate::layers::Layer2d
);

runtime_op!(
    storyboard_object_generator_create_effect_layer3d,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.createEffectLayer3d",
    "/runtime/StoryboardObjectGenerator.createEffectLayer3d",
    "Resolve or create a storyboard layer and bind it to the 3D effect-layer model.",
    EffectLayerCreateRequest,
    crate::layers::Layer3d
);

runtime_op!(
    storyboard_object_generator_get_effect_layer3d,
    "StoryboardObjectGenerator",
    "StoryboardObjectGenerator.getEffectLayer3d",
    "/runtime/StoryboardObjectGenerator.getEffectLayer3d",
    "Resolve or create a storyboard layer and bind it to the 3D effect-layer model.",
    EffectLayerCreateRequest,
    crate::layers::Layer3d
);
