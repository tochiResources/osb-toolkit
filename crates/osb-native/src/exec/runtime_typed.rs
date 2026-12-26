//! Generated typed wire decode/lookup for runtime-object operations.
//! Requests decode into their typed request models, then run the existing
//! dynamic runtime-object handler over the typed model.

use osb_api::runtime_objects::*;
use osb_api::scene_ops::*;
use osb_api::*;

fn decode_run<T: serde::de::DeserializeOwned + serde::Serialize>(
    request: &[u8],
    op: &str,
) -> String {
    match crate::wire_de::decode_value_bytes::<T>(request) {
        Ok(decoded) => match serde_json::to_value(&decoded) {
            Ok(mut value) => {
                if let Some(map) = value.as_object_mut() {
                    map.insert("op".to_string(), serde_json::Value::String(op.to_string()));
                    if let Ok(head) = crate::wire_de::request_head(request) {
                        if let Some(filesystem) = head.filesystem {
                            map.insert(
                                "filesystem".to_string(),
                                serde_json::Value::String(filesystem),
                            );
                        }
                    }
                }
                super::exec_value(value)
            }
            Err(error) => crate::error_json(&format!("invalid runtime request: {error}")),
        },
        Err(error) => crate::error_json(&format!("invalid wire request: {error}")),
    }
}

pub(super) fn dispatch(op_id: u32, request: &[u8]) -> Option<String> {
    Some(match op_id {
        crate::op_ids::OP_ANIMATION2D_ANIMATION_FRAME_AT => {
            decode_run::<Object2dTimeRequest>(request, "Animation2d.animationFrameAt")
        }
        crate::op_ids::OP_ANIMATION2D_ANIMATION_FRAME_TEXTURE_PATH_AT => {
            decode_run::<Object2dTimeRequest>(request, "Animation2d.animationFrameTexturePathAt")
        }
        crate::op_ids::OP_ANIMATION2D_CONFIGURE => {
            decode_run::<Animation2dConfigureRequest>(request, "Animation2d.configure")
        }
        crate::op_ids::OP_ANIMATION2D_END_TIME => {
            decode_run::<Object2dRequest>(request, "Animation2d.endTime")
        }
        crate::op_ids::OP_ANIMATION2D_FRAME_AT => {
            decode_run::<Object2dTimeRequest>(request, "Animation2d.frameAt")
        }
        crate::op_ids::OP_ANIMATION2D_INFO => {
            decode_run::<Object2dRequest>(request, "Animation2d.info")
        }
        crate::op_ids::OP_ANIMATION2D_LOOP_DURATION => {
            decode_run::<Object2dRequest>(request, "Animation2d.loopDuration")
        }
        crate::op_ids::OP_ANIMATION2D_STATE_AT => {
            decode_run::<Object2dStateRequest>(request, "Animation2d.stateAt")
        }
        crate::op_ids::OP_ANIMATION2D_TEXTURE_PATH_AT => {
            decode_run::<Object2dTimeRequest>(request, "Animation2d.texturePathAt")
        }
        crate::op_ids::OP_ANIMATION3D_ANIMATION_FRAME_AT => {
            decode_run::<Object3dTimeRequest>(request, "Animation3d.animationFrameAt")
        }
        crate::op_ids::OP_ANIMATION3D_ANIMATION_FRAME_TEXTURE_PATH_AT => {
            decode_run::<Object3dTimeRequest>(request, "Animation3d.animationFrameTexturePathAt")
        }
        crate::op_ids::OP_ANIMATION3D_CONFIGURE => {
            decode_run::<Animation3dConfigureRequest>(request, "Animation3d.configure")
        }
        crate::op_ids::OP_ANIMATION3D_END_TIME => {
            decode_run::<Object3dRequest>(request, "Animation3d.endTime")
        }
        crate::op_ids::OP_ANIMATION3D_FRAME_AT => {
            decode_run::<Object3dTimeRequest>(request, "Animation3d.frameAt")
        }
        crate::op_ids::OP_ANIMATION3D_INFO => {
            decode_run::<Object3dRequest>(request, "Animation3d.info")
        }
        crate::op_ids::OP_ANIMATION3D_LOOP_DURATION => {
            decode_run::<Object3dRequest>(request, "Animation3d.loopDuration")
        }
        crate::op_ids::OP_ANIMATION3D_STATE_AT => {
            decode_run::<Object3dStateRequest>(request, "Animation3d.stateAt")
        }
        crate::op_ids::OP_ANIMATION3D_TEXTURE_PATH_AT => {
            decode_run::<Object3dTimeRequest>(request, "Animation3d.texturePathAt")
        }
        crate::op_ids::OP_BEATMAP_CONFIGURE => {
            decode_run::<BeatmapConfigureRequest>(request, "Beatmap.configure")
        }
        crate::op_ids::OP_CAMERA2D_ANCHOR_AT => {
            decode_run::<Camera2dTimeRequest>(request, "Camera2d.anchorAt")
        }
        crate::op_ids::OP_CAMERA2D_COLOR_AT => {
            decode_run::<Camera2dTimeRequest>(request, "Camera2d.colorAt")
        }
        crate::op_ids::OP_CAMERA2D_CONFIGURE => {
            decode_run::<Camera2dConfigureRequest>(request, "Camera2d.configure")
        }
        crate::op_ids::OP_CAMERA2D_DOF_AT => {
            decode_run::<Camera2dDistanceRequest>(request, "Camera2d.dofAt")
        }
        crate::op_ids::OP_CAMERA2D_INFO => decode_run::<Camera2dRequest>(request, "Camera2d.info"),
        crate::op_ids::OP_CAMERA2D_LOD_AT => {
            decode_run::<Camera2dDistanceRequest>(request, "Camera2d.lodAt")
        }
        crate::op_ids::OP_CAMERA2D_OPACITY_AT => {
            decode_run::<Camera2dTimeRequest>(request, "Camera2d.opacityAt")
        }
        crate::op_ids::OP_CAMERA2D_POSITION_AT => {
            decode_run::<Camera2dTimeRequest>(request, "Camera2d.positionAt")
        }
        crate::op_ids::OP_CAMERA2D_ROTATION_AT => {
            decode_run::<Camera2dTimeRequest>(request, "Camera2d.rotationAt")
        }
        crate::op_ids::OP_CAMERA2D_WORLD_POSITION_AT => {
            decode_run::<Camera2dTimeRequest>(request, "Camera2d.worldPositionAt")
        }
        crate::op_ids::OP_CAMERA2D_WORLD_ROTATION_AT => {
            decode_run::<Camera2dTimeRequest>(request, "Camera2d.worldRotationAt")
        }
        crate::op_ids::OP_CAMERA2D_ZOOM_AT => {
            decode_run::<Camera2dTimeRequest>(request, "Camera2d.zoomAt")
        }
        crate::op_ids::OP_CAMERA3D_ANCHOR_AT => {
            decode_run::<Camera3dTimeRequest>(request, "Camera3d.anchorAt")
        }
        crate::op_ids::OP_CAMERA3D_COLOR_AT => {
            decode_run::<Camera3dTimeRequest>(request, "Camera3d.colorAt")
        }
        crate::op_ids::OP_CAMERA3D_CONFIGURE => {
            decode_run::<Camera3dConfigureRequest>(request, "Camera3d.configure")
        }
        crate::op_ids::OP_CAMERA3D_DOF_AT => {
            decode_run::<Camera3dDistanceRequest>(request, "Camera3d.dofAt")
        }
        crate::op_ids::OP_CAMERA3D_INFO => decode_run::<Camera3dRequest>(request, "Camera3d.info"),
        crate::op_ids::OP_CAMERA3D_LOD_AT => {
            decode_run::<Camera3dDistanceRequest>(request, "Camera3d.lodAt")
        }
        crate::op_ids::OP_CAMERA3D_OPACITY_AT => {
            decode_run::<Camera3dTimeRequest>(request, "Camera3d.opacityAt")
        }
        crate::op_ids::OP_CAMERA3D_POSITION_AT => {
            decode_run::<Camera3dTimeRequest>(request, "Camera3d.positionAt")
        }
        crate::op_ids::OP_CAMERA3D_ROTATION_AT => {
            decode_run::<Camera3dTimeRequest>(request, "Camera3d.rotationAt")
        }
        crate::op_ids::OP_CAMERA3D_WORLD_POSITION_AT => {
            decode_run::<Camera3dTimeRequest>(request, "Camera3d.worldPositionAt")
        }
        crate::op_ids::OP_CAMERA3D_WORLD_ROTATION_AT => {
            decode_run::<Camera3dTimeRequest>(request, "Camera3d.worldRotationAt")
        }
        crate::op_ids::OP_CAMERA3D_Z_DEPTH_AT => {
            decode_run::<Camera3dTimeRequest>(request, "Camera3d.zDepthAt")
        }
        crate::op_ids::OP_CONTROL_POINT_CONFIGURE => {
            decode_run::<ControlPointConfigureRequest>(request, "ControlPoint.configure")
        }
        crate::op_ids::OP_EFFECT_LAYER_ADD_EFFECT => {
            decode_run::<EffectLayerAddRequest>(request, "EffectLayer.addEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER_ADD_EFFECTS => {
            decode_run::<EffectLayerAddEffectsRequest>(request, "EffectLayer.addEffects")
        }
        crate::op_ids::OP_EFFECT_LAYER_GET_EFFECT => {
            decode_run::<EffectLayerGetRequest>(request, "EffectLayer.getEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER_GET_EFFECTS => {
            decode_run::<EffectLayerGetEffectsRequest>(request, "EffectLayer.getEffects")
        }
        crate::op_ids::OP_EFFECT_LAYER_REMOVE_EFFECT => {
            decode_run::<EffectLayerRemoveRequest>(request, "EffectLayer.removeEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER_REMOVE_EFFECTS => {
            decode_run::<EffectLayerRemoveEffectsRequest>(request, "EffectLayer.removeEffects")
        }
        crate::op_ids::OP_EFFECT_LAYER2D_ADD_EFFECT => {
            decode_run::<EffectLayer2dAddRequest>(request, "EffectLayer2d.addEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER2D_ADD_EFFECTS => {
            decode_run::<EffectLayer2dAddEffectsRequest>(request, "EffectLayer2d.addEffects")
        }
        crate::op_ids::OP_EFFECT_LAYER2D_GET_EFFECT => {
            decode_run::<EffectLayer2dGetRequest>(request, "EffectLayer2d.getEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER2D_GET_EFFECTS => {
            decode_run::<EffectLayer2dGetEffectsRequest>(request, "EffectLayer2d.getEffects")
        }
        crate::op_ids::OP_EFFECT_LAYER2D_REMOVE_EFFECT => {
            decode_run::<EffectLayer2dRemoveRequest>(request, "EffectLayer2d.removeEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER2D_REMOVE_EFFECTS => {
            decode_run::<EffectLayer2dRemoveEffectsRequest>(request, "EffectLayer2d.removeEffects")
        }
        crate::op_ids::OP_EFFECT_LAYER3D_ADD_EFFECT => {
            decode_run::<EffectLayer3dAddRequest>(request, "EffectLayer3d.addEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER3D_ADD_EFFECTS => {
            decode_run::<EffectLayer3dAddEffectsRequest>(request, "EffectLayer3d.addEffects")
        }
        crate::op_ids::OP_EFFECT_LAYER3D_GET_EFFECT => {
            decode_run::<EffectLayer3dGetRequest>(request, "EffectLayer3d.getEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER3D_GET_EFFECTS => {
            decode_run::<EffectLayer3dGetEffectsRequest>(request, "EffectLayer3d.getEffects")
        }
        crate::op_ids::OP_EFFECT_LAYER3D_REMOVE_EFFECT => {
            decode_run::<EffectLayer3dRemoveRequest>(request, "EffectLayer3d.removeEffect")
        }
        crate::op_ids::OP_EFFECT_LAYER3D_REMOVE_EFFECTS => {
            decode_run::<EffectLayer3dRemoveEffectsRequest>(request, "EffectLayer3d.removeEffects")
        }
        crate::op_ids::OP_GENERATOR_CREATE_BEATMAP => {
            decode_run::<BeatmapCreateRequest>(request, "Generator.createBeatmap")
        }
        crate::op_ids::OP_GENERATOR_CREATE_CONTROL_POINT => {
            decode_run::<ControlPointCreateRequest>(request, "Generator.createControlPoint")
        }
        crate::op_ids::OP_GENERATOR_CREATE_OBJECT2D => {
            decode_run::<Node2dCreateRequest>(request, "Generator.createObject2d")
        }
        crate::op_ids::OP_GENERATOR_CREATE_OBJECT3D => {
            decode_run::<Node3dCreateRequest>(request, "Generator.createObject3d")
        }
        crate::op_ids::OP_GENERATOR_CREATE_WORLD2D => {
            decode_run::<osb_api::world::WorldCreateRequest>(request, "Generator.createWorld2d")
        }
        crate::op_ids::OP_GENERATOR_CREATE_WORLD3D => {
            decode_run::<osb_api::world::WorldCreateRequest>(request, "Generator.createWorld3d")
        }
        crate::op_ids::OP_GENERATOR_GET_CONTROL_POINT => {
            decode_run::<GeneratorObjectRequest>(request, "Generator.getControlPoint")
        }
        crate::op_ids::OP_GENERATOR_GET_LAYER2D => {
            decode_run::<osb_api::request::LayerHandleRequest>(request, "Generator.getLayer2d")
        }
        crate::op_ids::OP_GENERATOR_GET_LAYER3D => {
            decode_run::<osb_api::request::LayerHandleRequest>(request, "Generator.getLayer3d")
        }
        crate::op_ids::OP_GENERATOR_GET_OBJECT2D => {
            decode_run::<GeneratorObjectRequest>(request, "Generator.getObject2d")
        }
        crate::op_ids::OP_GENERATOR_GET_OBJECT3D => {
            decode_run::<GeneratorObjectRequest>(request, "Generator.getObject3d")
        }
        crate::op_ids::OP_LAYER2D_CREATE_ANIMATION => {
            decode_run::<Layer2dSpriteCreateRequest>(request, "Layer2d.createAnimation")
        }
        crate::op_ids::OP_LAYER2D_CREATE_GAMEPLAY_CURSOR2D => {
            decode_run::<osb_api::gameplay::Layer2dAutopilotCursorCreateRequest>(
                request,
                "Layer2d.createGameplayCursor2d",
            )
        }
        crate::op_ids::OP_LAYER2D_CREATE_GAMEPLAY_HITOBJECTS2D => {
            decode_run::<osb_api::gameplay::Layer2dHitobjectsCreateRequest>(
                request,
                "Layer2d.createGameplayHitobjects2d",
            )
        }
        crate::op_ids::OP_LAYER2D_CREATE_GAMEPLAY_SPINNERS2D => {
            decode_run::<osb_api::gameplay::Layer2dSpinnerCreateRequest>(
                request,
                "Layer2d.createGameplaySpinners2d",
            )
        }
        crate::op_ids::OP_LAYER2D_CREATE_LINE => {
            decode_run::<Layer2dLineCreateRequest>(request, "Layer2d.createLine")
        }
        crate::op_ids::OP_LAYER2D_CREATE_MESH => {
            decode_run::<Layer2dMeshCreateRequest>(request, "Layer2d.createMesh")
        }
        crate::op_ids::OP_LAYER2D_CREATE_SPRITE => {
            decode_run::<Layer2dSpriteCreateRequest>(request, "Layer2d.createSprite")
        }
        crate::op_ids::OP_LAYER2D_CREATE_TEXT => {
            decode_run::<osb_api::text::Layer2dTextCreateRequest>(request, "Layer2d.createText")
        }
        crate::op_ids::OP_LAYER2D_CREATE_TRIANGLE => {
            decode_run::<Layer2dTriangleCreateRequest>(request, "Layer2d.createTriangle")
        }
        crate::op_ids::OP_LAYER2D_GET_ANIMATION => {
            decode_run::<Layer2dObjectRequest>(request, "Layer2d.getAnimation")
        }
        crate::op_ids::OP_LAYER2D_GET_LINE => {
            decode_run::<Layer2dObjectRequest>(request, "Layer2d.getLine")
        }
        crate::op_ids::OP_LAYER2D_GET_MESH => {
            decode_run::<Layer2dObjectRequest>(request, "Layer2d.getMesh")
        }
        crate::op_ids::OP_LAYER2D_GET_SPRITE => {
            decode_run::<Layer2dObjectRequest>(request, "Layer2d.getSprite")
        }
        crate::op_ids::OP_LAYER2D_GET_TRIANGLE => {
            decode_run::<Layer2dObjectRequest>(request, "Layer2d.getTriangle")
        }
        crate::op_ids::OP_LAYER3D_CREATE_ANIMATION => {
            decode_run::<Layer3dSpriteCreateRequest>(request, "Layer3d.createAnimation")
        }
        crate::op_ids::OP_LAYER3D_CREATE_GAMEPLAY_CURSOR3D => {
            decode_run::<osb_api::gameplay::Layer3dAutopilotCursorCreateRequest>(
                request,
                "Layer3d.createGameplayCursor3d",
            )
        }
        crate::op_ids::OP_LAYER3D_CREATE_GAMEPLAY_HITOBJECTS3D => {
            decode_run::<osb_api::gameplay::Layer3dHitobjectsCreateRequest>(
                request,
                "Layer3d.createGameplayHitobjects3d",
            )
        }
        crate::op_ids::OP_LAYER3D_CREATE_GAMEPLAY_SPINNERS3D => {
            decode_run::<osb_api::gameplay::Layer3dSpinnerCreateRequest>(
                request,
                "Layer3d.createGameplaySpinners3d",
            )
        }
        crate::op_ids::OP_LAYER3D_CREATE_LINE => {
            decode_run::<Layer3dLineCreateRequest>(request, "Layer3d.createLine")
        }
        crate::op_ids::OP_LAYER3D_CREATE_LINE_EX => {
            decode_run::<Layer3dLineExCreateRequest>(request, "Layer3d.createLineEx")
        }
        crate::op_ids::OP_LAYER3D_CREATE_MESH => {
            decode_run::<Layer3dMeshCreateRequest>(request, "Layer3d.createMesh")
        }
        crate::op_ids::OP_LAYER3D_CREATE_SPRITE => {
            decode_run::<Layer3dSpriteCreateRequest>(request, "Layer3d.createSprite")
        }
        crate::op_ids::OP_LAYER3D_CREATE_TEXT => {
            decode_run::<osb_api::text::Layer3dTextCreateRequest>(request, "Layer3d.createText")
        }
        crate::op_ids::OP_LAYER3D_CREATE_TRIANGLE => {
            decode_run::<Layer3dTriangleCreateRequest>(request, "Layer3d.createTriangle")
        }
        crate::op_ids::OP_LAYER3D_GET_ANIMATION => {
            decode_run::<Layer3dObjectRequest>(request, "Layer3d.getAnimation")
        }
        crate::op_ids::OP_LAYER3D_GET_LINE => {
            decode_run::<Layer3dObjectRequest>(request, "Layer3d.getLine")
        }
        crate::op_ids::OP_LAYER3D_GET_MESH => {
            decode_run::<Layer3dObjectRequest>(request, "Layer3d.getMesh")
        }
        crate::op_ids::OP_LAYER3D_GET_SPRITE => {
            decode_run::<Layer3dObjectRequest>(request, "Layer3d.getSprite")
        }
        crate::op_ids::OP_LAYER3D_GET_TRIANGLE => {
            decode_run::<Layer3dObjectRequest>(request, "Layer3d.getTriangle")
        }
        crate::op_ids::OP_LINE2D_ADDITIVE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.additiveAt")
        }
        crate::op_ids::OP_LINE2D_ANCHOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.anchorAt")
        }
        crate::op_ids::OP_LINE2D_COLOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.colorAt")
        }
        crate::op_ids::OP_LINE2D_CONFIGURE => {
            decode_run::<Line2dConfigureRequest>(request, "Line2d.configure")
        }
        crate::op_ids::OP_LINE2D_DOF_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.dofAt")
        }
        crate::op_ids::OP_LINE2D_END_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.endAt")
        }
        crate::op_ids::OP_LINE2D_INFO => decode_run::<Object2dRequest>(request, "Line2d.info"),
        crate::op_ids::OP_LINE2D_LOD_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.lodAt")
        }
        crate::op_ids::OP_LINE2D_OPACITY_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.opacityAt")
        }
        crate::op_ids::OP_LINE2D_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.positionAt")
        }
        crate::op_ids::OP_LINE2D_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.rotationAt")
        }
        crate::op_ids::OP_LINE2D_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.scaleAt")
        }
        crate::op_ids::OP_LINE2D_START_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.startAt")
        }
        crate::op_ids::OP_LINE2D_STATE_AT => {
            decode_run::<Object2dStateRequest>(request, "Line2d.stateAt")
        }
        crate::op_ids::OP_LINE2D_TEXTURE_PATH_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.texturePathAt")
        }
        crate::op_ids::OP_LINE2D_THICKNESS_AT => {
            decode_run::<Object2dTimeRequest>(request, "Line2d.thicknessAt")
        }
        crate::op_ids::OP_LINE3D_ADDITIVE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.additiveAt")
        }
        crate::op_ids::OP_LINE3D_ANCHOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.anchorAt")
        }
        crate::op_ids::OP_LINE3D_COLOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.colorAt")
        }
        crate::op_ids::OP_LINE3D_CONFIGURE => {
            decode_run::<Line3dConfigureRequest>(request, "Line3d.configure")
        }
        crate::op_ids::OP_LINE3D_DOF_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.dofAt")
        }
        crate::op_ids::OP_LINE3D_END_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.endAt")
        }
        crate::op_ids::OP_LINE3D_INFO => decode_run::<Object3dRequest>(request, "Line3d.info"),
        crate::op_ids::OP_LINE3D_LOD_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.lodAt")
        }
        crate::op_ids::OP_LINE3D_OPACITY_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.opacityAt")
        }
        crate::op_ids::OP_LINE3D_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.positionAt")
        }
        crate::op_ids::OP_LINE3D_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.rotationAt")
        }
        crate::op_ids::OP_LINE3D_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.scaleAt")
        }
        crate::op_ids::OP_LINE3D_START_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.startAt")
        }
        crate::op_ids::OP_LINE3D_STATE_AT => {
            decode_run::<Object3dStateRequest>(request, "Line3d.stateAt")
        }
        crate::op_ids::OP_LINE3D_TEXTURE_PATH_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.texturePathAt")
        }
        crate::op_ids::OP_LINE3D_THICKNESS_AT => {
            decode_run::<Object3dTimeRequest>(request, "Line3d.thicknessAt")
        }
        crate::op_ids::OP_MESH2D_ADDITIVE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.additiveAt")
        }
        crate::op_ids::OP_MESH2D_ANCHOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.anchorAt")
        }
        crate::op_ids::OP_MESH2D_COLOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.colorAt")
        }
        crate::op_ids::OP_MESH2D_CONFIGURE => {
            decode_run::<Mesh2dConfigureRequest>(request, "Mesh2d.configure")
        }
        crate::op_ids::OP_MESH2D_DOF_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.dofAt")
        }
        crate::op_ids::OP_MESH2D_FACES_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.facesAt")
        }
        crate::op_ids::OP_MESH2D_INFO => decode_run::<Object2dRequest>(request, "Mesh2d.info"),
        crate::op_ids::OP_MESH2D_LOD_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.lodAt")
        }
        crate::op_ids::OP_MESH2D_MATERIALS_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.materialsAt")
        }
        crate::op_ids::OP_MESH2D_OPACITY_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.opacityAt")
        }
        crate::op_ids::OP_MESH2D_POINTS_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.pointsAt")
        }
        crate::op_ids::OP_MESH2D_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.positionAt")
        }
        crate::op_ids::OP_MESH2D_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.rotationAt")
        }
        crate::op_ids::OP_MESH2D_ROTATION_FLIP => {
            decode_run::<Mesh2dRotationFlipRequest>(request, "Mesh2d.rotationFlip")
        }
        crate::op_ids::OP_MESH2D_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.scaleAt")
        }
        crate::op_ids::OP_MESH2D_STATE_AT => {
            decode_run::<Object2dStateRequest>(request, "Mesh2d.stateAt")
        }
        crate::op_ids::OP_MESH2D_TEXTURE_PATH_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.texturePathAt")
        }
        crate::op_ids::OP_MESH2D_VERTICES_AT => {
            decode_run::<Object2dTimeRequest>(request, "Mesh2d.verticesAt")
        }
        crate::op_ids::OP_MESH3D_ADDITIVE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.additiveAt")
        }
        crate::op_ids::OP_MESH3D_ANCHOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.anchorAt")
        }
        crate::op_ids::OP_MESH3D_COLOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.colorAt")
        }
        crate::op_ids::OP_MESH3D_CONFIGURE => {
            decode_run::<Mesh3dConfigureRequest>(request, "Mesh3d.configure")
        }
        crate::op_ids::OP_MESH3D_DOF_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.dofAt")
        }
        crate::op_ids::OP_MESH3D_FACES_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.facesAt")
        }
        crate::op_ids::OP_MESH3D_INFO => decode_run::<Object3dRequest>(request, "Mesh3d.info"),
        crate::op_ids::OP_MESH3D_LOD_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.lodAt")
        }
        crate::op_ids::OP_MESH3D_MATERIALS_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.materialsAt")
        }
        crate::op_ids::OP_MESH3D_OPACITY_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.opacityAt")
        }
        crate::op_ids::OP_MESH3D_POINTS_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.pointsAt")
        }
        crate::op_ids::OP_MESH3D_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.positionAt")
        }
        crate::op_ids::OP_MESH3D_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.rotationAt")
        }
        crate::op_ids::OP_MESH3D_ROTATION_FLIP => {
            decode_run::<Mesh3dRotationFlipRequest>(request, "Mesh3d.rotationFlip")
        }
        crate::op_ids::OP_MESH3D_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.scaleAt")
        }
        crate::op_ids::OP_MESH3D_STATE_AT => {
            decode_run::<Object3dStateRequest>(request, "Mesh3d.stateAt")
        }
        crate::op_ids::OP_MESH3D_TEXTURE_PATH_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.texturePathAt")
        }
        crate::op_ids::OP_MESH3D_VERTICES_AT => {
            decode_run::<Object3dTimeRequest>(request, "Mesh3d.verticesAt")
        }
        crate::op_ids::OP_NODE2D_ADDITIVE => {
            decode_run::<Node2dToggleCommandRequest>(request, "Node2d.additive")
        }
        crate::op_ids::OP_NODE2D_ADDITIVE_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.additiveEasingAt")
        }
        crate::op_ids::OP_NODE2D_ANCHOR => {
            decode_run::<Node2dVectorCommandRequest>(request, "Node2d.anchor")
        }
        crate::op_ids::OP_NODE2D_ANCHOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.anchorAt")
        }
        crate::op_ids::OP_NODE2D_ANCHOR_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.anchorEasingAt")
        }
        crate::op_ids::OP_NODE2D_ANCHOR_X => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.anchorX")
        }
        crate::op_ids::OP_NODE2D_ANCHOR_X_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.anchorXEasingAt")
        }
        crate::op_ids::OP_NODE2D_ANCHOR_Y => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.anchorY")
        }
        crate::op_ids::OP_NODE2D_ANCHOR_Y_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.anchorYEasingAt")
        }
        crate::op_ids::OP_NODE2D_CLEAR_ALL_COMMANDS => {
            decode_run::<Node2dClearRequest>(request, "Node2d.clearAllCommands")
        }
        crate::op_ids::OP_NODE2D_CLEAR_COMMANDS => {
            decode_run::<Node2dClearRequest>(request, "Node2d.clearCommands")
        }
        crate::op_ids::OP_NODE2D_COMMAND => {
            decode_run::<Node2dCommandRequest>(request, "Node2d.command")
        }
        crate::op_ids::OP_NODE2D_COMMANDS => {
            decode_run::<Node2dRequest>(request, "Node2d.commands")
        }
        crate::op_ids::OP_NODE2D_COMMAND_STATS => {
            decode_run::<Node2dRequest>(request, "Node2d.commandStats")
        }
        crate::op_ids::OP_NODE2D_CONFIGURE => {
            decode_run::<Node2dConfigureRequest>(request, "Node2d.configure")
        }
        crate::op_ids::OP_NODE2D_END_GROUP => {
            decode_run::<Node2dRequest>(request, "Node2d.endGroup")
        }
        crate::op_ids::OP_NODE2D_FLIP_H => {
            decode_run::<Node2dToggleCommandRequest>(request, "Node2d.flipH")
        }
        crate::op_ids::OP_NODE2D_FLIP_H_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.flipHEasingAt")
        }
        crate::op_ids::OP_NODE2D_FLIP_V => {
            decode_run::<Node2dToggleCommandRequest>(request, "Node2d.flipV")
        }
        crate::op_ids::OP_NODE2D_FLIP_V_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.flipVEasingAt")
        }
        crate::op_ids::OP_NODE2D_INFO => decode_run::<Object2dRequest>(request, "Node2d.info"),
        crate::op_ids::OP_NODE2D_IN_SCREEN_BOUNDS => {
            decode_run::<Node2dBoundsRequest>(request, "Node2d.inScreenBounds")
        }
        crate::op_ids::OP_NODE2D_MOVE => {
            decode_run::<Node2dVectorCommandRequest>(request, "Node2d.move")
        }
        crate::op_ids::OP_NODE2D_MOVE_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.moveEasingAt")
        }
        crate::op_ids::OP_NODE2D_MOVE_X => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.moveX")
        }
        crate::op_ids::OP_NODE2D_MOVE_X_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.moveXEasingAt")
        }
        crate::op_ids::OP_NODE2D_MOVE_Y => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.moveY")
        }
        crate::op_ids::OP_NODE2D_MOVE_Y_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.moveYEasingAt")
        }
        crate::op_ids::OP_NODE2D_ORIENTATION => {
            decode_run::<Node2dOrientationRequest>(request, "Node2d.orientation")
        }
        crate::op_ids::OP_NODE2D_ORIENTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.orientationAt")
        }
        crate::op_ids::OP_NODE2D_ORIENTATION_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.orientationEasingAt")
        }
        crate::op_ids::OP_NODE2D_PARAMETER => {
            decode_run::<Node2dParameterCommandRequest>(request, "Node2d.parameter")
        }
        crate::op_ids::OP_NODE2D_PARAMETER_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.parameterEasingAt")
        }
        crate::op_ids::OP_NODE2D_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.positionAt")
        }
        crate::op_ids::OP_NODE2D_ROTATE => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.rotate")
        }
        crate::op_ids::OP_NODE2D_ROTATE_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.rotateEasingAt")
        }
        crate::op_ids::OP_NODE2D_ROTATE_X => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.rotateX")
        }
        crate::op_ids::OP_NODE2D_ROTATE_X_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.rotateXEasingAt")
        }
        crate::op_ids::OP_NODE2D_ROTATE_Y => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.rotateY")
        }
        crate::op_ids::OP_NODE2D_ROTATE_Y_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.rotateYEasingAt")
        }
        crate::op_ids::OP_NODE2D_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.rotationAt")
        }
        crate::op_ids::OP_NODE2D_SCALE => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.scale")
        }
        crate::op_ids::OP_NODE2D_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.scaleAt")
        }
        crate::op_ids::OP_NODE2D_SCALE_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.scaleEasingAt")
        }
        crate::op_ids::OP_NODE2D_SCALE_VEC => {
            decode_run::<Node2dVectorCommandRequest>(request, "Node2d.scaleVec")
        }
        crate::op_ids::OP_NODE2D_SCALE_VEC_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.scaleVecEasingAt")
        }
        crate::op_ids::OP_NODE2D_SCALE_X => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.scaleX")
        }
        crate::op_ids::OP_NODE2D_SCALE_X_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.scaleXEasingAt")
        }
        crate::op_ids::OP_NODE2D_SCALE_Y => {
            decode_run::<Node2dScalarCommandRequest>(request, "Node2d.scaleY")
        }
        crate::op_ids::OP_NODE2D_SCALE_Y_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.scaleYEasingAt")
        }
        crate::op_ids::OP_NODE2D_SET_NAME => {
            decode_run::<Node2dNameRequest>(request, "Node2d.setName")
        }
        crate::op_ids::OP_NODE2D_START_LOOP_GROUP => {
            decode_run::<Node2dLoopRequest>(request, "Node2d.startLoopGroup")
        }
        crate::op_ids::OP_NODE2D_START_TRIGGER_GROUP => {
            decode_run::<Node2dTriggerRequest>(request, "Node2d.startTriggerGroup")
        }
        crate::op_ids::OP_NODE2D_STATE_AT => {
            decode_run::<Object2dStateRequest>(request, "Node2d.stateAt")
        }
        crate::op_ids::OP_NODE2D_WORLD_OPACITY_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.worldOpacityAt")
        }
        crate::op_ids::OP_NODE2D_WORLD_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.worldPositionAt")
        }
        crate::op_ids::OP_NODE2D_WORLD_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.worldRotationAt")
        }
        crate::op_ids::OP_NODE2D_WORLD_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Node2d.worldScaleAt")
        }
        crate::op_ids::OP_NODE3D_ADDITIVE => {
            decode_run::<Node3dToggleCommandRequest>(request, "Node3d.additive")
        }
        crate::op_ids::OP_NODE3D_ADDITIVE_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.additiveEasingAt")
        }
        crate::op_ids::OP_NODE3D_ANCHOR => {
            decode_run::<Node3dVectorCommandRequest>(request, "Node3d.anchor")
        }
        crate::op_ids::OP_NODE3D_ANCHOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.anchorAt")
        }
        crate::op_ids::OP_NODE3D_ANCHOR_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.anchorEasingAt")
        }
        crate::op_ids::OP_NODE3D_ANCHOR_X => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.anchorX")
        }
        crate::op_ids::OP_NODE3D_ANCHOR_X_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.anchorXEasingAt")
        }
        crate::op_ids::OP_NODE3D_ANCHOR_Y => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.anchorY")
        }
        crate::op_ids::OP_NODE3D_ANCHOR_Y_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.anchorYEasingAt")
        }
        crate::op_ids::OP_NODE3D_ANCHOR_Z => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.anchorZ")
        }
        crate::op_ids::OP_NODE3D_ANCHOR_Z_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.anchorZEasingAt")
        }
        crate::op_ids::OP_NODE3D_CLEAR_ALL_COMMANDS => {
            decode_run::<Node3dClearRequest>(request, "Node3d.clearAllCommands")
        }
        crate::op_ids::OP_NODE3D_CLEAR_COMMANDS => {
            decode_run::<Node3dClearRequest>(request, "Node3d.clearCommands")
        }
        crate::op_ids::OP_NODE3D_COMMAND => {
            decode_run::<Node3dCommandRequest>(request, "Node3d.command")
        }
        crate::op_ids::OP_NODE3D_COMMANDS => {
            decode_run::<Node3dRequest>(request, "Node3d.commands")
        }
        crate::op_ids::OP_NODE3D_COMMAND_STATS => {
            decode_run::<Node3dRequest>(request, "Node3d.commandStats")
        }
        crate::op_ids::OP_NODE3D_CONFIGURE => {
            decode_run::<Node3dConfigureRequest>(request, "Node3d.configure")
        }
        crate::op_ids::OP_NODE3D_DIMENSIONS_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.dimensionsAt")
        }
        crate::op_ids::OP_NODE3D_END_GROUP => {
            decode_run::<Node3dRequest>(request, "Node3d.endGroup")
        }
        crate::op_ids::OP_NODE3D_FLIP_H => {
            decode_run::<Node3dToggleCommandRequest>(request, "Node3d.flipH")
        }
        crate::op_ids::OP_NODE3D_FLIP_H_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.flipHEasingAt")
        }
        crate::op_ids::OP_NODE3D_FLIP_V => {
            decode_run::<Node3dToggleCommandRequest>(request, "Node3d.flipV")
        }
        crate::op_ids::OP_NODE3D_FLIP_V_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.flipVEasingAt")
        }
        crate::op_ids::OP_NODE3D_INFO => decode_run::<Object3dRequest>(request, "Node3d.info"),
        crate::op_ids::OP_NODE3D_IN_SCREEN_BOUNDS => {
            decode_run::<Node3dBoundsRequest>(request, "Node3d.inScreenBounds")
        }
        crate::op_ids::OP_NODE3D_MOVE => {
            decode_run::<Node3dVectorCommandRequest>(request, "Node3d.move")
        }
        crate::op_ids::OP_NODE3D_MOVE_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.moveEasingAt")
        }
        crate::op_ids::OP_NODE3D_MOVE_X => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.moveX")
        }
        crate::op_ids::OP_NODE3D_MOVE_X_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.moveXEasingAt")
        }
        crate::op_ids::OP_NODE3D_MOVE_Y => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.moveY")
        }
        crate::op_ids::OP_NODE3D_MOVE_Y_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.moveYEasingAt")
        }
        crate::op_ids::OP_NODE3D_MOVE_Z => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.moveZ")
        }
        crate::op_ids::OP_NODE3D_MOVE_Z_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.moveZEasingAt")
        }
        crate::op_ids::OP_NODE3D_ORIENTATION => {
            decode_run::<Node3dOrientationRequest>(request, "Node3d.orientation")
        }
        crate::op_ids::OP_NODE3D_ORIENTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.orientationAt")
        }
        crate::op_ids::OP_NODE3D_ORIENTATION_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.orientationEasingAt")
        }
        crate::op_ids::OP_NODE3D_PARAMETER => {
            decode_run::<Node3dParameterCommandRequest>(request, "Node3d.parameter")
        }
        crate::op_ids::OP_NODE3D_PARAMETER_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.parameterEasingAt")
        }
        crate::op_ids::OP_NODE3D_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.positionAt")
        }
        crate::op_ids::OP_NODE3D_ROTATE => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.rotate")
        }
        crate::op_ids::OP_NODE3D_ROTATE_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.rotateEasingAt")
        }
        crate::op_ids::OP_NODE3D_ROTATE_X => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.rotateX")
        }
        crate::op_ids::OP_NODE3D_ROTATE_X_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.rotateXEasingAt")
        }
        crate::op_ids::OP_NODE3D_ROTATE_Y => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.rotateY")
        }
        crate::op_ids::OP_NODE3D_ROTATE_Y_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.rotateYEasingAt")
        }
        crate::op_ids::OP_NODE3D_ROTATE_Z => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.rotateZ")
        }
        crate::op_ids::OP_NODE3D_ROTATE_Z_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.rotateZEasingAt")
        }
        crate::op_ids::OP_NODE3D_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.rotationAt")
        }
        crate::op_ids::OP_NODE3D_SCALE => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.scale")
        }
        crate::op_ids::OP_NODE3D_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.scaleAt")
        }
        crate::op_ids::OP_NODE3D_SCALE_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.scaleEasingAt")
        }
        crate::op_ids::OP_NODE3D_SCALE_VEC => {
            decode_run::<Node3dVectorCommandRequest>(request, "Node3d.scaleVec")
        }
        crate::op_ids::OP_NODE3D_SCALE_VEC_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.scaleVecEasingAt")
        }
        crate::op_ids::OP_NODE3D_SCALE_X => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.scaleX")
        }
        crate::op_ids::OP_NODE3D_SCALE_X_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.scaleXEasingAt")
        }
        crate::op_ids::OP_NODE3D_SCALE_Y => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.scaleY")
        }
        crate::op_ids::OP_NODE3D_SCALE_Y_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.scaleYEasingAt")
        }
        crate::op_ids::OP_NODE3D_SCALE_Z => {
            decode_run::<Node3dScalarCommandRequest>(request, "Node3d.scaleZ")
        }
        crate::op_ids::OP_NODE3D_SCALE_Z_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.scaleZEasingAt")
        }
        crate::op_ids::OP_NODE3D_SET_NAME => {
            decode_run::<Node3dNameRequest>(request, "Node3d.setName")
        }
        crate::op_ids::OP_NODE3D_START_LOOP_GROUP => {
            decode_run::<Node3dLoopRequest>(request, "Node3d.startLoopGroup")
        }
        crate::op_ids::OP_NODE3D_START_TRIGGER_GROUP => {
            decode_run::<Node3dTriggerRequest>(request, "Node3d.startTriggerGroup")
        }
        crate::op_ids::OP_NODE3D_STATE_AT => {
            decode_run::<Object3dStateRequest>(request, "Node3d.stateAt")
        }
        crate::op_ids::OP_NODE3D_WORLD_DIMENSIONS_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.worldDimensionsAt")
        }
        crate::op_ids::OP_NODE3D_WORLD_OPACITY_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.worldOpacityAt")
        }
        crate::op_ids::OP_NODE3D_WORLD_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.worldPositionAt")
        }
        crate::op_ids::OP_NODE3D_WORLD_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.worldRotationAt")
        }
        crate::op_ids::OP_NODE3D_WORLD_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.worldScaleAt")
        }
        crate::op_ids::OP_NODE3D_WORLD_Z_DEPTH_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.worldZDepthAt")
        }
        crate::op_ids::OP_NODE3D_Z_DEPTH_AT => {
            decode_run::<Object3dTimeRequest>(request, "Node3d.zDepthAt")
        }
        crate::op_ids::OP_OBJECT2D_ADD_CHILD => {
            decode_run::<Object2dAddChildRequest>(request, "Object2d.addChild")
        }
        crate::op_ids::OP_OBJECT2D_ADD_CHILDREN => {
            decode_run::<Object2dAddChildrenRequest>(request, "Object2d.addChildren")
        }
        crate::op_ids::OP_OBJECT2D_ANCHOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.anchorAt")
        }
        crate::op_ids::OP_OBJECT2D_ANCHOR_X_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.anchorXAt")
        }
        crate::op_ids::OP_OBJECT2D_ANCHOR_Y_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.anchorYAt")
        }
        crate::op_ids::OP_OBJECT2D_COLOR => {
            decode_run::<Object2dColorRequest>(request, "Object2d.color")
        }
        crate::op_ids::OP_OBJECT2D_COLOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.colorAt")
        }
        crate::op_ids::OP_OBJECT2D_COLOR_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.colorEasingAt")
        }
        crate::op_ids::OP_OBJECT2D_COLOR_HSB => {
            decode_run::<Object2dColorRequest>(request, "Object2d.colorHsb")
        }
        crate::op_ids::OP_OBJECT2D_COLOR_HSB_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.colorHsbAt")
        }
        crate::op_ids::OP_OBJECT2D_COLOR_HSB_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.colorHsbEasingAt")
        }
        crate::op_ids::OP_OBJECT2D_CONFIGURE => {
            decode_run::<Object2dConfigureRequest>(request, "Object2d.configure")
        }
        crate::op_ids::OP_OBJECT2D_FADE => {
            decode_run::<Object2dFadeRequest>(request, "Object2d.fade")
        }
        crate::op_ids::OP_OBJECT2D_FADE_EASING_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.fadeEasingAt")
        }
        crate::op_ids::OP_OBJECT2D_GET_CHILD => {
            decode_run::<Object2dGetChildRequest>(request, "Object2d.getChild")
        }
        crate::op_ids::OP_OBJECT2D_INFO => decode_run::<Object2dRequest>(request, "Object2d.info"),
        crate::op_ids::OP_OBJECT2D_IS_ACTIVE => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.isActive")
        }
        crate::op_ids::OP_OBJECT2D_OPACITY_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.opacityAt")
        }
        crate::op_ids::OP_OBJECT2D_PARENT => {
            decode_run::<ParentRequest>(request, "Object2d.parent")
        }
        crate::op_ids::OP_OBJECT2D_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.positionAt")
        }
        crate::op_ids::OP_OBJECT2D_POSITION_X_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.positionXAt")
        }
        crate::op_ids::OP_OBJECT2D_POSITION_Y_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.positionYAt")
        }
        crate::op_ids::OP_OBJECT2D_REMOVE_CHILD => {
            decode_run::<Object2dRemoveChildRequest>(request, "Object2d.removeChild")
        }
        crate::op_ids::OP_OBJECT2D_REMOVE_CHILDREN => {
            decode_run::<Object2dRemoveChildrenRequest>(request, "Object2d.removeChildren")
        }
        crate::op_ids::OP_OBJECT2D_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.rotationAt")
        }
        crate::op_ids::OP_OBJECT2D_ROTATION_X_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.rotationXAt")
        }
        crate::op_ids::OP_OBJECT2D_ROTATION_Y_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.rotationYAt")
        }
        crate::op_ids::OP_OBJECT2D_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.scaleAt")
        }
        crate::op_ids::OP_OBJECT2D_SCALE_X_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.scaleXAt")
        }
        crate::op_ids::OP_OBJECT2D_SCALE_Y_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.scaleYAt")
        }
        crate::op_ids::OP_OBJECT2D_SET_EXCLUDE => {
            decode_run::<Object2dExcludeRequest>(request, "Object2d.setExclude")
        }
        crate::op_ids::OP_OBJECT2D_TIME_RANGE => {
            decode_run::<Object2dTimeRangeRequest>(request, "Object2d.timeRange")
        }
        crate::op_ids::OP_OBJECT2D_WORLD_ANCHOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.worldAnchorAt")
        }
        crate::op_ids::OP_OBJECT2D_WORLD_COLOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.worldColorAt")
        }
        crate::op_ids::OP_OBJECT2D_WORLD_OPACITY_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.worldOpacityAt")
        }
        crate::op_ids::OP_OBJECT2D_WORLD_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.worldPositionAt")
        }
        crate::op_ids::OP_OBJECT2D_WORLD_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.worldRotationAt")
        }
        crate::op_ids::OP_OBJECT2D_WORLD_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Object2d.worldScaleAt")
        }
        crate::op_ids::OP_OBJECT3D_ADD_CHILD => {
            decode_run::<Object3dAddChildRequest>(request, "Object3d.addChild")
        }
        crate::op_ids::OP_OBJECT3D_ADD_CHILDREN => {
            decode_run::<Object3dAddChildrenRequest>(request, "Object3d.addChildren")
        }
        crate::op_ids::OP_OBJECT3D_ANCHOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.anchorAt")
        }
        crate::op_ids::OP_OBJECT3D_ANCHOR_X_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.anchorXAt")
        }
        crate::op_ids::OP_OBJECT3D_ANCHOR_Y_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.anchorYAt")
        }
        crate::op_ids::OP_OBJECT3D_ANCHOR_Z_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.anchorZAt")
        }
        crate::op_ids::OP_OBJECT3D_COLOR => {
            decode_run::<Object3dColorRequest>(request, "Object3d.color")
        }
        crate::op_ids::OP_OBJECT3D_COLOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.colorAt")
        }
        crate::op_ids::OP_OBJECT3D_COLOR_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.colorEasingAt")
        }
        crate::op_ids::OP_OBJECT3D_COLOR_HSB => {
            decode_run::<Object3dColorRequest>(request, "Object3d.colorHsb")
        }
        crate::op_ids::OP_OBJECT3D_COLOR_HSB_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.colorHsbAt")
        }
        crate::op_ids::OP_OBJECT3D_COLOR_HSB_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.colorHsbEasingAt")
        }
        crate::op_ids::OP_OBJECT3D_CONFIGURE => {
            decode_run::<Object3dConfigureRequest>(request, "Object3d.configure")
        }
        crate::op_ids::OP_OBJECT3D_FADE => {
            decode_run::<Object3dFadeRequest>(request, "Object3d.fade")
        }
        crate::op_ids::OP_OBJECT3D_FADE_EASING_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.fadeEasingAt")
        }
        crate::op_ids::OP_OBJECT3D_GET_CHILD => {
            decode_run::<Object3dGetChildRequest>(request, "Object3d.getChild")
        }
        crate::op_ids::OP_OBJECT3D_INFO => decode_run::<Object3dRequest>(request, "Object3d.info"),
        crate::op_ids::OP_OBJECT3D_IS_ACTIVE => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.isActive")
        }
        crate::op_ids::OP_OBJECT3D_OPACITY_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.opacityAt")
        }
        crate::op_ids::OP_OBJECT3D_PARENT => {
            decode_run::<ParentRequest>(request, "Object3d.parent")
        }
        crate::op_ids::OP_OBJECT3D_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.positionAt")
        }
        crate::op_ids::OP_OBJECT3D_POSITION_X_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.positionXAt")
        }
        crate::op_ids::OP_OBJECT3D_POSITION_Y_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.positionYAt")
        }
        crate::op_ids::OP_OBJECT3D_POSITION_Z_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.positionZAt")
        }
        crate::op_ids::OP_OBJECT3D_REMOVE_CHILD => {
            decode_run::<Object3dRemoveChildRequest>(request, "Object3d.removeChild")
        }
        crate::op_ids::OP_OBJECT3D_REMOVE_CHILDREN => {
            decode_run::<Object3dRemoveChildrenRequest>(request, "Object3d.removeChildren")
        }
        crate::op_ids::OP_OBJECT3D_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.rotationAt")
        }
        crate::op_ids::OP_OBJECT3D_ROTATION_X_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.rotationXAt")
        }
        crate::op_ids::OP_OBJECT3D_ROTATION_Y_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.rotationYAt")
        }
        crate::op_ids::OP_OBJECT3D_ROTATION_Z_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.rotationZAt")
        }
        crate::op_ids::OP_OBJECT3D_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.scaleAt")
        }
        crate::op_ids::OP_OBJECT3D_SCALE_X_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.scaleXAt")
        }
        crate::op_ids::OP_OBJECT3D_SCALE_Y_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.scaleYAt")
        }
        crate::op_ids::OP_OBJECT3D_SCALE_Z_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.scaleZAt")
        }
        crate::op_ids::OP_OBJECT3D_SET_EXCLUDE => {
            decode_run::<Object3dExcludeRequest>(request, "Object3d.setExclude")
        }
        crate::op_ids::OP_OBJECT3D_TIME_RANGE => {
            decode_run::<Object3dTimeRangeRequest>(request, "Object3d.timeRange")
        }
        crate::op_ids::OP_OBJECT3D_WORLD_ANCHOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.worldAnchorAt")
        }
        crate::op_ids::OP_OBJECT3D_WORLD_COLOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.worldColorAt")
        }
        crate::op_ids::OP_OBJECT3D_WORLD_OPACITY_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.worldOpacityAt")
        }
        crate::op_ids::OP_OBJECT3D_WORLD_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.worldPositionAt")
        }
        crate::op_ids::OP_OBJECT3D_WORLD_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.worldRotationAt")
        }
        crate::op_ids::OP_OBJECT3D_WORLD_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Object3d.worldScaleAt")
        }
        crate::op_ids::OP_SCENE2D_COLOR_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.colorAt")
        }
        crate::op_ids::OP_SCENE2D_CONFIGURE => {
            decode_run::<Scene2dConfigureRequest>(request, "Scene2d.configure")
        }
        crate::op_ids::OP_SCENE2D_CREATE_CAMERA2D => {
            decode_run::<SceneCameraCreateRequest>(request, "Scene2d.createCamera2d")
        }
        crate::op_ids::OP_SCENE2D_CREATE_CAMERA3D => {
            decode_run::<SceneCamera3dCreateRequest>(request, "Scene2d.createCamera3d")
        }
        crate::op_ids::OP_SCENE2D_CREATE_NODE => {
            decode_run::<Node2dCreateRequest>(request, "Scene2d.createNode")
        }
        crate::op_ids::OP_SCENE2D_GET_CAMERA => {
            decode_run::<SceneCameraLookupRequest>(request, "Scene2d.getCamera")
        }
        crate::op_ids::OP_SCENE2D_GET_CAMERA2D => {
            decode_run::<SceneCameraLookupRequest>(request, "Scene2d.getCamera2d")
        }
        crate::op_ids::OP_SCENE2D_GET_CAMERA3D => {
            decode_run::<SceneCameraLookupRequest>(request, "Scene2d.getCamera3d")
        }
        crate::op_ids::OP_SCENE2D_GET_NODE => {
            decode_run::<RuntimeObjectLookupRequest>(request, "Scene2d.getNode")
        }
        crate::op_ids::OP_SCENE2D_INFO => decode_run::<Scene2dRequest>(request, "Scene2d.info"),
        crate::op_ids::OP_SCENE2D_OPACITY_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.opacityAt")
        }
        crate::op_ids::OP_SCENE2D_POSITION_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.positionAt")
        }
        crate::op_ids::OP_SCENE2D_ROTATION_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.rotationAt")
        }
        crate::op_ids::OP_SCENE2D_SCALE_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.scaleAt")
        }
        crate::op_ids::OP_SCENE2D_STATE_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.stateAt")
        }
        crate::op_ids::OP_SCENE2D_WORLD_COLOR_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.worldColorAt")
        }
        crate::op_ids::OP_SCENE2D_WORLD_OPACITY_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.worldOpacityAt")
        }
        crate::op_ids::OP_SCENE2D_WORLD_POSITION_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.worldPositionAt")
        }
        crate::op_ids::OP_SCENE2D_WORLD_ROTATION_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.worldRotationAt")
        }
        crate::op_ids::OP_SCENE2D_WORLD_SCALE_AT => {
            decode_run::<Scene2dStateRequest>(request, "Scene2d.worldScaleAt")
        }
        crate::op_ids::OP_SCENE3D_COLOR_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.colorAt")
        }
        crate::op_ids::OP_SCENE3D_CONFIGURE => {
            decode_run::<Scene3dConfigureRequest>(request, "Scene3d.configure")
        }
        crate::op_ids::OP_SCENE3D_CREATE_CAMERA2D => {
            decode_run::<SceneCameraCreateRequest>(request, "Scene3d.createCamera2d")
        }
        crate::op_ids::OP_SCENE3D_CREATE_CAMERA3D => {
            decode_run::<SceneCamera3dCreateRequest>(request, "Scene3d.createCamera3d")
        }
        crate::op_ids::OP_SCENE3D_CREATE_NODE => {
            decode_run::<Node3dCreateRequest>(request, "Scene3d.createNode")
        }
        crate::op_ids::OP_SCENE3D_GET_CAMERA => {
            decode_run::<SceneCameraLookupRequest>(request, "Scene3d.getCamera")
        }
        crate::op_ids::OP_SCENE3D_GET_CAMERA2D => {
            decode_run::<SceneCameraLookupRequest>(request, "Scene3d.getCamera2d")
        }
        crate::op_ids::OP_SCENE3D_GET_CAMERA3D => {
            decode_run::<SceneCameraLookupRequest>(request, "Scene3d.getCamera3d")
        }
        crate::op_ids::OP_SCENE3D_GET_NODE => {
            decode_run::<RuntimeObjectLookupRequest>(request, "Scene3d.getNode")
        }
        crate::op_ids::OP_SCENE3D_INFO => decode_run::<Scene3dRequest>(request, "Scene3d.info"),
        crate::op_ids::OP_SCENE3D_OPACITY_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.opacityAt")
        }
        crate::op_ids::OP_SCENE3D_POSITION_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.positionAt")
        }
        crate::op_ids::OP_SCENE3D_ROTATION_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.rotationAt")
        }
        crate::op_ids::OP_SCENE3D_SCALE_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.scaleAt")
        }
        crate::op_ids::OP_SCENE3D_STATE_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.stateAt")
        }
        crate::op_ids::OP_SCENE3D_WORLD_COLOR_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.worldColorAt")
        }
        crate::op_ids::OP_SCENE3D_WORLD_OPACITY_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.worldOpacityAt")
        }
        crate::op_ids::OP_SCENE3D_WORLD_POSITION_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.worldPositionAt")
        }
        crate::op_ids::OP_SCENE3D_WORLD_ROTATION_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.worldRotationAt")
        }
        crate::op_ids::OP_SCENE3D_WORLD_SCALE_AT => {
            decode_run::<Scene3dStateRequest>(request, "Scene3d.worldScaleAt")
        }
        crate::op_ids::OP_SPRITE2D_ADDITIVE => {
            decode_run::<Object2dAdditiveRequest>(request, "Sprite2d.additive")
        }
        crate::op_ids::OP_SPRITE2D_ADDITIVE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.additiveAt")
        }
        crate::op_ids::OP_SPRITE2D_ANCHOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.anchorAt")
        }
        crate::op_ids::OP_SPRITE2D_COLOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.colorAt")
        }
        crate::op_ids::OP_SPRITE2D_CONFIGURE => {
            decode_run::<Sprite2dConfigureRequest>(request, "Sprite2d.configure")
        }
        crate::op_ids::OP_SPRITE2D_DOF_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.dofAt")
        }
        crate::op_ids::OP_SPRITE2D_INFO => decode_run::<Object2dRequest>(request, "Sprite2d.info"),
        crate::op_ids::OP_SPRITE2D_LOD_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.lodAt")
        }
        crate::op_ids::OP_SPRITE2D_OPACITY_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.opacityAt")
        }
        crate::op_ids::OP_SPRITE2D_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.positionAt")
        }
        crate::op_ids::OP_SPRITE2D_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.rotationAt")
        }
        crate::op_ids::OP_SPRITE2D_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.scaleAt")
        }
        crate::op_ids::OP_SPRITE2D_STATE_AT => {
            decode_run::<Object2dStateRequest>(request, "Sprite2d.stateAt")
        }
        crate::op_ids::OP_SPRITE2D_TEXTURE_PATH_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.texturePathAt")
        }
        crate::op_ids::OP_SPRITE2D_WORLD_COLOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.worldColorAt")
        }
        crate::op_ids::OP_SPRITE2D_WORLD_OPACITY_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.worldOpacityAt")
        }
        crate::op_ids::OP_SPRITE2D_WORLD_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.worldPositionAt")
        }
        crate::op_ids::OP_SPRITE2D_WORLD_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.worldRotationAt")
        }
        crate::op_ids::OP_SPRITE2D_WORLD_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Sprite2d.worldScaleAt")
        }
        crate::op_ids::OP_SPRITE2D_WRITE_OSB => {
            decode_run::<Object2dWriteOsbRequest>(request, "Sprite2d.writeOsb")
        }
        crate::op_ids::OP_SPRITE3D_ADDITIVE => {
            decode_run::<Object3dAdditiveRequest>(request, "Sprite3d.additive")
        }
        crate::op_ids::OP_SPRITE3D_ADDITIVE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.additiveAt")
        }
        crate::op_ids::OP_SPRITE3D_ANCHOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.anchorAt")
        }
        crate::op_ids::OP_SPRITE3D_COLOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.colorAt")
        }
        crate::op_ids::OP_SPRITE3D_CONFIGURE => {
            decode_run::<Sprite3dConfigureRequest>(request, "Sprite3d.configure")
        }
        crate::op_ids::OP_SPRITE3D_DOF_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.dofAt")
        }
        crate::op_ids::OP_SPRITE3D_INFO => decode_run::<Object3dRequest>(request, "Sprite3d.info"),
        crate::op_ids::OP_SPRITE3D_LOD_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.lodAt")
        }
        crate::op_ids::OP_SPRITE3D_OPACITY_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.opacityAt")
        }
        crate::op_ids::OP_SPRITE3D_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.positionAt")
        }
        crate::op_ids::OP_SPRITE3D_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.rotationAt")
        }
        crate::op_ids::OP_SPRITE3D_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.scaleAt")
        }
        crate::op_ids::OP_SPRITE3D_STATE_AT => {
            decode_run::<Object3dStateRequest>(request, "Sprite3d.stateAt")
        }
        crate::op_ids::OP_SPRITE3D_TEXTURE_PATH_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.texturePathAt")
        }
        crate::op_ids::OP_SPRITE3D_WORLD_COLOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.worldColorAt")
        }
        crate::op_ids::OP_SPRITE3D_WORLD_OPACITY_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.worldOpacityAt")
        }
        crate::op_ids::OP_SPRITE3D_WORLD_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.worldPositionAt")
        }
        crate::op_ids::OP_SPRITE3D_WORLD_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.worldRotationAt")
        }
        crate::op_ids::OP_SPRITE3D_WORLD_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Sprite3d.worldScaleAt")
        }
        crate::op_ids::OP_SPRITE3D_WRITE_OSB => {
            decode_run::<Object3dWriteOsbRequest>(request, "Sprite3d.writeOsb")
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_GENERATOR_CREATE_EFFECT_LAYER => {
            decode_run::<EffectLayerCreateRequest>(
                request,
                "StoryboardObjectGenerator.createEffectLayer",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_GENERATOR_CREATE_EFFECT_LAYER2D => {
            decode_run::<EffectLayerCreateRequest>(
                request,
                "StoryboardObjectGenerator.createEffectLayer2d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_GENERATOR_CREATE_EFFECT_LAYER3D => {
            decode_run::<EffectLayerCreateRequest>(
                request,
                "StoryboardObjectGenerator.createEffectLayer3d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_GENERATOR_GET_EFFECT_LAYER => {
            decode_run::<EffectLayerCreateRequest>(
                request,
                "StoryboardObjectGenerator.getEffectLayer",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_GENERATOR_GET_EFFECT_LAYER2D => {
            decode_run::<EffectLayerCreateRequest>(
                request,
                "StoryboardObjectGenerator.getEffectLayer2d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_GENERATOR_GET_EFFECT_LAYER3D => {
            decode_run::<EffectLayerCreateRequest>(
                request,
                "StoryboardObjectGenerator.getEffectLayer3d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_GENERATOR_GET_LAYER2D => {
            decode_run::<osb_api::request::LayerHandleRequest>(
                request,
                "StoryboardObjectGenerator.getLayer2d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_GENERATOR_GET_LAYER3D => {
            decode_run::<osb_api::request::LayerHandleRequest>(
                request,
                "StoryboardObjectGenerator.getLayer3d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_SCENE2D_GET_LAYER2D => {
            decode_run::<osb_api::request::LayerHandleRequest>(
                request,
                "StoryboardObjectScene2d.getLayer2d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_SCENE2D_GET_LAYER3D => {
            decode_run::<osb_api::request::LayerHandleRequest>(
                request,
                "StoryboardObjectScene2d.getLayer3d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_SCENE3D_GET_LAYER2D => {
            decode_run::<osb_api::request::LayerHandleRequest>(
                request,
                "StoryboardObjectScene3d.getLayer2d",
            )
        }
        crate::op_ids::OP_STORYBOARD_OBJECT_SCENE3D_GET_LAYER3D => {
            decode_run::<osb_api::request::LayerHandleRequest>(
                request,
                "StoryboardObjectScene3d.getLayer3d",
            )
        }
        crate::op_ids::OP_TRIANGLE2D_ADDITIVE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.additiveAt")
        }
        crate::op_ids::OP_TRIANGLE2D_ANCHOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.anchorAt")
        }
        crate::op_ids::OP_TRIANGLE2D_COLOR_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.colorAt")
        }
        crate::op_ids::OP_TRIANGLE2D_CONFIGURE => {
            decode_run::<Triangle2dConfigureRequest>(request, "Triangle2d.configure")
        }
        crate::op_ids::OP_TRIANGLE2D_DOF_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.dofAt")
        }
        crate::op_ids::OP_TRIANGLE2D_INFO => {
            decode_run::<Object2dRequest>(request, "Triangle2d.info")
        }
        crate::op_ids::OP_TRIANGLE2D_LOD_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.lodAt")
        }
        crate::op_ids::OP_TRIANGLE2D_OPACITY_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.opacityAt")
        }
        crate::op_ids::OP_TRIANGLE2D_POINTS_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.pointsAt")
        }
        crate::op_ids::OP_TRIANGLE2D_POSITION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.positionAt")
        }
        crate::op_ids::OP_TRIANGLE2D_ROTATION_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.rotationAt")
        }
        crate::op_ids::OP_TRIANGLE2D_SCALE_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.scaleAt")
        }
        crate::op_ids::OP_TRIANGLE2D_STATE_AT => {
            decode_run::<Object2dStateRequest>(request, "Triangle2d.stateAt")
        }
        crate::op_ids::OP_TRIANGLE2D_TEXTURE_PATH_AT => {
            decode_run::<Object2dTimeRequest>(request, "Triangle2d.texturePathAt")
        }
        crate::op_ids::OP_TRIANGLE3D_ADDITIVE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.additiveAt")
        }
        crate::op_ids::OP_TRIANGLE3D_ANCHOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.anchorAt")
        }
        crate::op_ids::OP_TRIANGLE3D_COLOR_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.colorAt")
        }
        crate::op_ids::OP_TRIANGLE3D_CONFIGURE => {
            decode_run::<Triangle3dConfigureRequest>(request, "Triangle3d.configure")
        }
        crate::op_ids::OP_TRIANGLE3D_DOF_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.dofAt")
        }
        crate::op_ids::OP_TRIANGLE3D_INFO => {
            decode_run::<Object3dRequest>(request, "Triangle3d.info")
        }
        crate::op_ids::OP_TRIANGLE3D_LOD_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.lodAt")
        }
        crate::op_ids::OP_TRIANGLE3D_OPACITY_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.opacityAt")
        }
        crate::op_ids::OP_TRIANGLE3D_POINTS_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.pointsAt")
        }
        crate::op_ids::OP_TRIANGLE3D_POSITION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.positionAt")
        }
        crate::op_ids::OP_TRIANGLE3D_ROTATION_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.rotationAt")
        }
        crate::op_ids::OP_TRIANGLE3D_SCALE_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.scaleAt")
        }
        crate::op_ids::OP_TRIANGLE3D_STATE_AT => {
            decode_run::<Object3dStateRequest>(request, "Triangle3d.stateAt")
        }
        crate::op_ids::OP_TRIANGLE3D_TEXTURE_PATH_AT => {
            decode_run::<Object3dTimeRequest>(request, "Triangle3d.texturePathAt")
        }
        crate::op_ids::OP_WORLD2D_CREATE => {
            decode_run::<osb_api::world::WorldCreateRequest>(request, "World2d.create")
        }
        crate::op_ids::OP_WORLD3D_CREATE => {
            decode_run::<osb_api::world::WorldCreateRequest>(request, "World3d.create")
        }
        _ => return None,
    })
}
