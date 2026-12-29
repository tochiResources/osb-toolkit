//! Generated typed binary dispatch for all EffectCraft effect factories.
//! Decodes each factory's typed request directly from the wire bytes.

use crate::error_json;
use crate::to_json;

fn decode_call<T: serde::de::DeserializeOwned>(
    request: &[u8],
    build: impl FnOnce(T) -> String,
) -> String {
    match crate::wire_de::decode_value_bytes::<T>(request) {
        Ok(decoded) => build(decoded),
        Err(error) => error_json(&format!("invalid wire request: {error}")),
    }
}

pub(super) fn dispatch(op_id: u32, request: &[u8]) -> Option<String> {
    Some(match op_id {
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE3_D_CHANNEL_EXTRACT => {
            decode_call::<osb_api::Create3DChannelExtractRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE3_D_LAYER_INSTANCE => {
            decode_call::<osb_api::Create3DLayerInstanceRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE_CRYPTOMATTE => {
            decode_call::<osb_api::CreateCryptomatteRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE_DEPTH_MATTE => {
            decode_call::<osb_api::CreateDepthMatteRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE_DEPTH_OF_FIELD => {
            decode_call::<osb_api::CreateDepthOfFieldRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE_E_XTRACTO_R => {
            decode_call::<osb_api::CreateEXtractoRRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE_FOG3_D => {
            decode_call::<osb_api::CreateFog3DRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE_ID_MATTE => {
            decode_call::<osb_api::CreateIDMatteRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_THREE_D_CHANNEL_EFFECTS_CREATE_I_DENTIFIER => {
            decode_call::<osb_api::CreateIDentifierRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_BACKWARDS => {
            decode_call::<osb_api::CreateBackwardsRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_BASS_TREBLE => {
            decode_call::<osb_api::CreateBassTrebleRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_COMPRESSOR => {
            decode_call::<osb_api::CreateCompressorRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_DELAY => {
            decode_call::<osb_api::CreateDelayRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_DISTORTION => {
            decode_call::<osb_api::CreateDistortionRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_FLANGE_CHORUS => {
            decode_call::<osb_api::CreateFlangeChorusRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_GATE => {
            decode_call::<osb_api::CreateGateRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_HIGH_LOW_PASS => {
            decode_call::<osb_api::CreateHighLowPassRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_MODULATOR => {
            decode_call::<osb_api::CreateModulatorRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_PARAMETRIC_EQ => {
            decode_call::<osb_api::CreateParametricEQRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_REVERB => {
            decode_call::<osb_api::CreateReverbRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_STEREO_MIXER => {
            decode_call::<osb_api::CreateStereoMixerRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_AUDIO_EFFECTS_CREATE_TONE => {
            decode_call::<osb_api::CreateToneRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_BILATERAL_BLUR => {
            decode_call::<osb_api::CreateBilateralBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_CAMERA_LENS_BLUR => {
            decode_call::<osb_api::CreateCameraLensBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_CAMERA_SHAKE_DEBLUR => {
            decode_call::<osb_api::CreateCameraShakeDeblurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_CHANNEL_BLUR => {
            decode_call::<osb_api::CreateChannelBlurRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_COMPOUND_BLUR => {
            decode_call::<osb_api::CreateCompoundBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_CROSS_BLUR => {
            decode_call::<osb_api::CreateCrossBlurRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_DIRECTIONAL_BLUR => {
            decode_call::<osb_api::CreateDirectionalBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_FAST_BOX_BLUR => {
            decode_call::<osb_api::CreateFastBoxBlurRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_FAST_RADIAL_BLUR => {
            decode_call::<osb_api::CreateFastRadialBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_GAUSSIAN_BLUR => {
            decode_call::<osb_api::CreateGaussianBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_RADIAL_BLUR => {
            decode_call::<osb_api::CreateRadialBlurRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_SHARPEN => {
            decode_call::<osb_api::CreateSharpenRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_SMART_BLUR => {
            decode_call::<osb_api::CreateSmartBlurRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_UNSHARP_MASK => {
            decode_call::<osb_api::CreateUnsharpMaskRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_VARIABLE_RADIAL_BLUR => {
            decode_call::<osb_api::CreateVariableRadialBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_BLUR_SHARPEN_EFFECTS_CREATE_VECTOR_BLUR => {
            decode_call::<osb_api::CreateVectorBlurRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_ARITHMETIC => {
            decode_call::<osb_api::CreateArithmeticRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_BLEND => {
            decode_call::<osb_api::CreateBlendRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_CALCULATIONS => {
            decode_call::<osb_api::CreateCalculationsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_CHANNEL_COMBINER => {
            decode_call::<osb_api::CreateChannelCombinerRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_COMPOUND_ARITHMETIC => {
            decode_call::<osb_api::CreateCompoundArithmeticRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_INVERT => {
            decode_call::<osb_api::CreateInvertRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_MINIMAX => {
            decode_call::<osb_api::CreateMinimaxRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_REMOVE_COLOR_MATTING => {
            decode_call::<osb_api::CreateRemoveColorMattingRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_SET_CHANNELS => {
            decode_call::<osb_api::CreateSetChannelsRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_SET_MATTE => {
            decode_call::<osb_api::CreateSetMatteRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_SHIFT_CHANNELS => {
            decode_call::<osb_api::CreateShiftChannelsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_SOLID_COMPOSITE => {
            decode_call::<osb_api::CreateSolidCompositeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_CHANNEL_EFFECTS_CREATE_SOURCE_COMPOSITE => {
            decode_call::<osb_api::CreateSourceCompositeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_AUTO_COLOR => {
            decode_call::<osb_api::CreateAutoColorRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_AUTO_CONTRAST => {
            decode_call::<osb_api::CreateAutoContrastRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_AUTO_LEVELS => {
            decode_call::<osb_api::CreateAutoLevelsRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_BLACK_WHITE => {
            decode_call::<osb_api::CreateBlackWhiteRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_BRIGHTNESS_CONTRAST => {
            decode_call::<osb_api::CreateBrightnessContrastRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_BROADCAST_COLORS => {
            decode_call::<osb_api::CreateBroadcastColorsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_CHANGE_COLOR => {
            decode_call::<osb_api::CreateChangeColorRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_CHANGE_TO_COLOR => {
            decode_call::<osb_api::CreateChangeToColorRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_CHANNEL_MIXER => {
            decode_call::<osb_api::CreateChannelMixerRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_CHANNEL_OFFSET => {
            decode_call::<osb_api::CreateChannelOffsetRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_COLOR_BALANCE => {
            decode_call::<osb_api::CreateColorBalanceRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_COLOR_BALANCE_HLS => {
            decode_call::<osb_api::CreateColorBalanceHLSRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_COLOR_GRADING => {
            decode_call::<osb_api::CreateColorGradingRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_COLOR_LINK => {
            decode_call::<osb_api::CreateColorLinkRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_COLOR_NEUTRALIZER => {
            decode_call::<osb_api::CreateColorNeutralizerRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_COLOR_STABILIZER => {
            decode_call::<osb_api::CreateColorStabilizerRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_COLORAMA => {
            decode_call::<osb_api::CreateColoramaRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_CONVOLUTION_KERNEL => {
            decode_call::<osb_api::CreateConvolutionKernelRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_CURVES => {
            decode_call::<osb_api::CreateCurvesRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_EQUALIZE => {
            decode_call::<osb_api::CreateEqualizeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_EXPOSURE => {
            decode_call::<osb_api::CreateExposureRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_GAMMA_PEDESTAL_GAIN => {
            decode_call::<osb_api::CreateGammaPedestalGainRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_HUE_SATURATION => {
            decode_call::<osb_api::CreateHueSaturationRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_LEAVE_COLOR => {
            decode_call::<osb_api::CreateLeaveColorRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_LEVELS => {
            decode_call::<osb_api::CreateLevelsRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_LEVELS_INDIVIDUAL_CONTROLS => {
            decode_call::<osb_api::CreateLevelsIndividualControlsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_MULTI_TONE_TINT => {
            decode_call::<osb_api::CreateMultiToneTintRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_OCIOCDL_TRANSFORM => {
            decode_call::<osb_api::CreateOCIOCDLTransformRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_OCIO_COLOR_SPACE_TRANSFORM => {
            decode_call::<osb_api::CreateOCIOColorSpaceTransformRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_OCIO_DISPLAY_TRANSFORM => {
            decode_call::<osb_api::CreateOCIODisplayTransformRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_OCIO_FILE_TRANSFORM => {
            decode_call::<osb_api::CreateOCIOFileTransformRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_OCIO_LOOK_TRANSFORM => {
            decode_call::<osb_api::CreateOCIOLookTransformRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_PS_ARBITRARY_MAP => {
            decode_call::<osb_api::CreatePSArbitraryMapRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_PHOTO_FILTER => {
            decode_call::<osb_api::CreatePhotoFilterRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_SELECTIVE_COLOR => {
            decode_call::<osb_api::CreateSelectiveColorRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_SHADOW_HIGHLIGHT => {
            decode_call::<osb_api::CreateShadowHighlightRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_TINT => {
            decode_call::<osb_api::CreateTintRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_TRITONE => {
            decode_call::<osb_api::CreateTritoneRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_VIBRANCE => {
            decode_call::<osb_api::CreateVibranceRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_COLOR_CORRECTION_EFFECTS_CREATE_VIDEO_LIMITER => {
            decode_call::<osb_api::CreateVideoLimiterRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_BEZIER_WARP => {
            decode_call::<osb_api::CreateBezierWarpRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_BULGE => {
            decode_call::<osb_api::CreateBulgeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_CORNER_PIN => {
            decode_call::<osb_api::CreateCornerPinRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_DETAIL_PRESERVING_UPSCALE => {
            decode_call::<osb_api::CreateDetailPreservingUpscaleRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_DIRECTIONAL_SMEAR => {
            decode_call::<osb_api::CreateDirectionalSmearRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_DISPLACEMENT_MAP => {
            decode_call::<osb_api::CreateDisplacementMapRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_DUAL_LENS_WARP => {
            decode_call::<osb_api::CreateDualLensWarpRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_DUAL_SPLIT_WARP => {
            decode_call::<osb_api::CreateDualSplitWarpRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_FLEXIBLE_BEND => {
            decode_call::<osb_api::CreateFlexibleBendRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_LENS_DISTORTION => {
            decode_call::<osb_api::CreateLensDistortionRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_LIQUIFY => {
            decode_call::<osb_api::CreateLiquifyRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_MAGNIFY => {
            decode_call::<osb_api::CreateMagnifyRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_MESH_WARP => {
            decode_call::<osb_api::CreateMeshWarpRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_MIRROR => {
            decode_call::<osb_api::CreateMirrorRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_OFFSET => {
            decode_call::<osb_api::CreateOffsetRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_OPTICS_COMPENSATION => {
            decode_call::<osb_api::CreateOpticsCompensationRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_ORGANIC_DISPLACEMENT => {
            decode_call::<osb_api::CreateOrganicDisplacementRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_PAGE_CURL => {
            decode_call::<osb_api::CreatePageCurlRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_PERSPECTIVE_PIN => {
            decode_call::<osb_api::CreatePerspectivePinRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_POLAR_COORDINATES => {
            decode_call::<osb_api::CreatePolarCoordinatesRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_PULSED_RIPPLE => {
            decode_call::<osb_api::CreatePulsedRippleRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_PUPPET => {
            decode_call::<osb_api::CreatePuppetRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_RESHAPE => {
            decode_call::<osb_api::CreateReshapeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_RIPPLE => {
            decode_call::<osb_api::CreateRippleRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_ROLLING_SHUTTER_REPAIR => {
            decode_call::<osb_api::CreateRollingShutterRepairRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_SCALED_TILES => {
            decode_call::<osb_api::CreateScaledTilesRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_SLANT => {
            decode_call::<osb_api::CreateSlantRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_SMEAR => {
            decode_call::<osb_api::CreateSmearRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_SPHERIZE => {
            decode_call::<osb_api::CreateSpherizeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_SPLIT_WARP => {
            decode_call::<osb_api::CreateSplitWarpRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_TILE_GRID => {
            decode_call::<osb_api::CreateTileGridRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_TRANSFORM => {
            decode_call::<osb_api::CreateTransformRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_TURBULENT_DISPLACE => {
            decode_call::<osb_api::CreateTurbulentDisplaceRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_TWIRL => {
            decode_call::<osb_api::CreateTwirlRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_TWIRL_LEGACY => {
            decode_call::<osb_api::CreateTwirlLegacyRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_TWO_POINT_BEND => {
            decode_call::<osb_api::CreateTwoPointBendRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_WARP => {
            decode_call::<osb_api::CreateWarpRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_WARP_STABILIZER => {
            decode_call::<osb_api::CreateWarpStabilizerRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_DISTORT_EFFECTS_CREATE_WAVE_WARP => {
            decode_call::<osb_api::CreateWaveWarpRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE3_D_POINT_CONTROL => {
            decode_call::<osb_api::Create3DPointControlRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE_ANGLE_CONTROL => {
            decode_call::<osb_api::CreateAngleControlRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE_CHECKBOX_CONTROL => {
            decode_call::<osb_api::CreateCheckboxControlRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE_COLOR_CONTROL => {
            decode_call::<osb_api::CreateColorControlRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE_DROPDOWN_MENU_CONTROL => {
            decode_call::<osb_api::CreateDropdownMenuControlRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE_LAYER_CONTROL => {
            decode_call::<osb_api::CreateLayerControlRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE_POINT_CONTROL => {
            decode_call::<osb_api::CreatePointControlRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE_SLIDER_CONTROL => {
            decode_call::<osb_api::CreateSliderControlRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_EXPRESSION_CONTROLS_EFFECTS_CREATE_STEREO3_D_CONTROLS => {
            decode_call::<osb_api::CreateStereo3DControlsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE4_COLOR_GRADIENT => {
            decode_call::<osb_api::Create4ColorGradientRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_ADVANCED_LIGHTNING => {
            decode_call::<osb_api::CreateAdvancedLightningRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_AUDIO_SPECTRUM => {
            decode_call::<osb_api::CreateAudioSpectrumRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_AUDIO_WAVEFORM => {
            decode_call::<osb_api::CreateAudioWaveformRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_BEAM => {
            decode_call::<osb_api::CreateBeamRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_CELL_PATTERN => {
            decode_call::<osb_api::CreateCellPatternRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_CHECKERBOARD => {
            decode_call::<osb_api::CreateCheckerboardRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_CIRCLE => {
            decode_call::<osb_api::CreateCircleRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_ELLIPSE => {
            decode_call::<osb_api::CreateEllipseRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_EYEDROPPER_FILL => {
            decode_call::<osb_api::CreateEyedropperFillRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_FILL => {
            decode_call::<osb_api::CreateFillRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_FRACTAL => {
            decode_call::<osb_api::CreateFractalRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_GRADIENT_RAMP => {
            decode_call::<osb_api::CreateGradientRampRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_GRID => {
            decode_call::<osb_api::CreateGridRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_LENS_FLARE => {
            decode_call::<osb_api::CreateLensFlareRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_LIGHT_RAYS => {
            decode_call::<osb_api::CreateLightRaysRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_LIGHT_SWEEP => {
            decode_call::<osb_api::CreateLightSweepRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_PAINT_BEADS => {
            decode_call::<osb_api::CreatePaintBeadsRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_PAINT_BUCKET => {
            decode_call::<osb_api::CreatePaintBucketRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_RADIAL_LIGHT_BURST => {
            decode_call::<osb_api::CreateRadialLightBurstRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_RADIO_WAVES => {
            decode_call::<osb_api::CreateRadioWavesRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_SCRIBBLE => {
            decode_call::<osb_api::CreateScribbleRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_STROKE => {
            decode_call::<osb_api::CreateStrokeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_VEGAS => {
            decode_call::<osb_api::CreateVegasRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_WOVEN_THREADS => {
            decode_call::<osb_api::CreateWovenThreadsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_GENERATE_EFFECTS_CREATE_WRITE_ON => {
            decode_call::<osb_api::CreateWriteOnRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_BLUR => {
            decode_call::<osb_api::CreateVRBlurRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_CHROMATIC_ABERRATIONS => {
            decode_call::<osb_api::CreateVRChromaticAberrationsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_COLOR_GRADIENTS => {
            decode_call::<osb_api::CreateVRColorGradientsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_CONVERTER => {
            decode_call::<osb_api::CreateVRConverterRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_DE_NOISE => {
            decode_call::<osb_api::CreateVRDeNoiseRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_DIGITAL_GLITCH => {
            decode_call::<osb_api::CreateVRDigitalGlitchRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_FRACTAL_NOISE => {
            decode_call::<osb_api::CreateVRFractalNoiseRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_GLOW => {
            decode_call::<osb_api::CreateVRGlowRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_PLANE_TO_SPHERE => {
            decode_call::<osb_api::CreateVRPlaneToSphereRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_ROTATE_SPHERE => {
            decode_call::<osb_api::CreateVRRotateSphereRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_SHARPEN => {
            decode_call::<osb_api::CreateVRSharpenRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_IMMERSIVE_VIDEO_EFFECTS_CREATE_VR_SPHERE_TO_PLANE => {
            decode_call::<osb_api::CreateVRSphereToPlaneRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_ADVANCED_SPILL_SUPPRESSOR => {
            decode_call::<osb_api::CreateAdvancedSpillSuppressorRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_COLOR_DIFFERENCE_KEY => {
            decode_call::<osb_api::CreateColorDifferenceKeyRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_COLOR_RANGE => {
            decode_call::<osb_api::CreateColorRangeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_DIFFERENCE_MATTE => {
            decode_call::<osb_api::CreateDifferenceMatteRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_EXTRACT => {
            decode_call::<osb_api::CreateExtractRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_INNER_OUTER_KEY => {
            decode_call::<osb_api::CreateInnerOuterKeyRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_KEY_CLEANER => {
            decode_call::<osb_api::CreateKeyCleanerRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_LINE_REMOVAL => {
            decode_call::<osb_api::CreateLineRemovalRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_LINEAR_COLOR_KEY => {
            decode_call::<osb_api::CreateLinearColorKeyRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_SCREEN_COLOR_KEY => {
            decode_call::<osb_api::CreateScreenColorKeyRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_SCREEN_KEY => {
            decode_call::<osb_api::CreateScreenKeyRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_KEYING_EFFECTS_CREATE_UNMULT => {
            decode_call::<osb_api::CreateUnmultRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_MATTE_EFFECTS_CREATE_MATTE_CHOKER => {
            decode_call::<osb_api::CreateMatteChokerRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_MATTE_EFFECTS_CREATE_OBJECT_MATTE => {
            decode_call::<osb_api::CreateObjectMatteRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_MATTE_EFFECTS_CREATE_REFINE_HARD_MATTE => {
            decode_call::<osb_api::CreateRefineHardMatteRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_MATTE_EFFECTS_CREATE_REFINE_SOFT_MATTE => {
            decode_call::<osb_api::CreateRefineSoftMatteRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_MATTE_EFFECTS_CREATE_ROTO_BRUSH_REFINE_EDGE => {
            decode_call::<osb_api::CreateRotoBrushRefineEdgeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_MATTE_EFFECTS_CREATE_SIMPLE_CHOKER => {
            decode_call::<osb_api::CreateSimpleChokerRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_MATTE_EFFECTS_CREATE_TRACKED_SHAPE_MATTE => {
            decode_call::<osb_api::CreateTrackedShapeMatteRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_ADD_GRAIN => {
            decode_call::<osb_api::CreateAddGrainRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_CURL_NOISE => {
            decode_call::<osb_api::CreateCurlNoiseRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_DUST_SCRATCHES => {
            decode_call::<osb_api::CreateDustScratchesRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_FRACTAL_NOISE => {
            decode_call::<osb_api::CreateFractalNoiseRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_MATCH_GRAIN => {
            decode_call::<osb_api::CreateMatchGrainRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_MEDIAN => {
            decode_call::<osb_api::CreateMedianRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_MEDIAN_LEGACY => {
            decode_call::<osb_api::CreateMedianLegacyRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_NOISE => {
            decode_call::<osb_api::CreateNoiseRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_NOISE_ALPHA => {
            decode_call::<osb_api::CreateNoiseAlphaRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_NOISE_HLS => {
            decode_call::<osb_api::CreateNoiseHLSRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_NOISE_HLS_AUTO => {
            decode_call::<osb_api::CreateNoiseHLSAutoRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_REMOVE_GRAIN => {
            decode_call::<osb_api::CreateRemoveGrainRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_NOISE_GRAIN_EFFECTS_CREATE_TURBULENT_NOISE => {
            decode_call::<osb_api::CreateTurbulentNoiseRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_BASIC3_D => {
            decode_call::<osb_api::CreateBasic3DRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_BASIC_TEXT => {
            decode_call::<osb_api::CreateBasicTextRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_COLOR_KEY => {
            decode_call::<osb_api::CreateColorKeyRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_GAUSSIAN_BLUR_LEGACY => {
            decode_call::<osb_api::CreateGaussianBlurLegacyRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_LIGHTNING => {
            decode_call::<osb_api::CreateLightningRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_LUMA_KEY => {
            decode_call::<osb_api::CreateLumaKeyRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_PATH_TEXT => {
            decode_call::<osb_api::CreatePathTextRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_REDUCE_INTERLACE_FLICKER => {
            decode_call::<osb_api::CreateReduceInterlaceFlickerRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_OBSOLETE_EFFECTS_CREATE_SPILL_SUPPRESSOR => {
            decode_call::<osb_api::CreateSpillSuppressorRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_PAINT_EFFECTS_CREATE_PAINT => {
            decode_call::<osb_api::CreatePaintRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE3_D_CAMERA_TRACKER => {
            decode_call::<osb_api::Create3DCameraTrackerRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE3_D_GLASSES => {
            decode_call::<osb_api::Create3DGlassesRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE_BEVEL_ALPHA => {
            decode_call::<osb_api::CreateBevelAlphaRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE_BEVEL_EDGES => {
            decode_call::<osb_api::CreateBevelEdgesRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE_CYLINDER_WRAP => {
            decode_call::<osb_api::CreateCylinderWrapRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE_DROP_SHADOW => {
            decode_call::<osb_api::CreateDropShadowRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE_ENVIRONMENT_MAP => {
            decode_call::<osb_api::CreateEnvironmentMapRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE_RADIAL_SHADOW => {
            decode_call::<osb_api::CreateRadialShadowRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE_SPHERE_WRAP => {
            decode_call::<osb_api::CreateSphereWrapRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_PERSPECTIVE_EFFECTS_CREATE_SURFACE_SPOTLIGHT => {
            decode_call::<osb_api::CreateSurfaceSpotlightRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_BALL_GRID => {
            decode_call::<osb_api::CreateBallGridRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_BUBBLES => {
            decode_call::<osb_api::CreateBubblesRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_CARD_DANCE => {
            decode_call::<osb_api::CreateCardDanceRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_CAUSTICS => {
            decode_call::<osb_api::CreateCausticsRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_FOAM => {
            decode_call::<osb_api::CreateFoamRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_LIQUID_PARTICLES => {
            decode_call::<osb_api::CreateLiquidParticlesRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_PARTICLE_EMITTER2_D => {
            decode_call::<osb_api::CreateParticleEmitter2DRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_PARTICLE_EMITTER3_D => {
            decode_call::<osb_api::CreateParticleEmitter3DRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_PARTICLE_PLAYGROUND => {
            decode_call::<osb_api::CreateParticlePlaygroundRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_PIXEL_SCATTER => {
            decode_call::<osb_api::CreatePixelScatterRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_PIXEL_SHATTER => {
            decode_call::<osb_api::CreatePixelShatterRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_RAINFALL => {
            decode_call::<osb_api::CreateRainfallRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_SHATTER => {
            decode_call::<osb_api::CreateShatterRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_SNOWFALL => {
            decode_call::<osb_api::CreateSnowfallRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_STARFIELD => {
            decode_call::<osb_api::CreateStarfieldRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_SURFACE_FIBERS => {
            decode_call::<osb_api::CreateSurfaceFibersRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_WATER_RIPPLES => {
            decode_call::<osb_api::CreateWaterRipplesRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_SIMULATION_EFFECTS_CREATE_WAVE_WORLD => {
            decode_call::<osb_api::CreateWaveWorldRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_BLOCK_REVEAL => {
            decode_call::<osb_api::CreateBlockRevealRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_BRUSH_STROKES => {
            decode_call::<osb_api::CreateBrushStrokesRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_CARTOON => {
            decode_call::<osb_api::CreateCartoonRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_CHANNEL_THRESHOLD => {
            decode_call::<osb_api::CreateChannelThresholdRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_COLOR_EMBOSS => {
            decode_call::<osb_api::CreateColorEmbossRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_EDGE_TILE_REPEAT => {
            decode_call::<osb_api::CreateEdgeTileRepeatRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_EMBOSS => {
            decode_call::<osb_api::CreateEmbossRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_FILM_BURN => {
            decode_call::<osb_api::CreateFilmBurnRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_FIND_EDGES => {
            decode_call::<osb_api::CreateFindEdgesRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_GLASS_RELIEF => {
            decode_call::<osb_api::CreateGlassReliefRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_GLOW => {
            decode_call::<osb_api::CreateGlowRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_HEXAGONAL_TILES => {
            decode_call::<osb_api::CreateHexagonalTilesRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_KALEIDOSCOPE => {
            decode_call::<osb_api::CreateKaleidoscopeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_MOSAIC => {
            decode_call::<osb_api::CreateMosaicRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_MOTION_TILE => {
            decode_call::<osb_api::CreateMotionTileRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_PALETTE_MAP => {
            decode_call::<osb_api::CreatePaletteMapRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_PLASTIC_SHADING => {
            decode_call::<osb_api::CreatePlasticShadingRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_POSTERIZE => {
            decode_call::<osb_api::CreatePosterizeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_RGB_THRESHOLD => {
            decode_call::<osb_api::CreateRGBThresholdRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_ROUGHEN_EDGES => {
            decode_call::<osb_api::CreateRoughenEdgesRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_SCATTER => {
            decode_call::<osb_api::CreateScatterRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_STROBE_LIGHT => {
            decode_call::<osb_api::CreateStrobeLightRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_TEXTURIZE => {
            decode_call::<osb_api::CreateTexturizeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_THRESHOLD => {
            decode_call::<osb_api::CreateThresholdRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_STYLIZE_EFFECTS_CREATE_VIGNETTE => {
            decode_call::<osb_api::CreateVignetteRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TEXT_EFFECTS_CREATE_NUMBERS => {
            decode_call::<osb_api::CreateNumbersRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TEXT_EFFECTS_CREATE_TIMECODE => {
            decode_call::<osb_api::CreateTimecodeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TIME_EFFECTS_CREATE_ECHO => {
            decode_call::<osb_api::CreateEchoRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TIME_EFFECTS_CREATE_PIXEL_MOTION_BLUR => {
            decode_call::<osb_api::CreatePixelMotionBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TIME_EFFECTS_CREATE_POSTERIZE_TIME => {
            decode_call::<osb_api::CreatePosterizeTimeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TIME_EFFECTS_CREATE_TEMPORAL_BLEND => {
            decode_call::<osb_api::CreateTemporalBlendRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TIME_EFFECTS_CREATE_TEMPORAL_MOTION_BLUR => {
            decode_call::<osb_api::CreateTemporalMotionBlurRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TIME_EFFECTS_CREATE_TIME_DIFFERENCE => {
            decode_call::<osb_api::CreateTimeDifferenceRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TIME_EFFECTS_CREATE_TIME_DISPLACEMENT => {
            decode_call::<osb_api::CreateTimeDisplacementRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TIME_EFFECTS_CREATE_TIMEWARP => {
            decode_call::<osb_api::CreateTimewarpRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_BLOCK_DISSOLVE => {
            decode_call::<osb_api::CreateBlockDissolveRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_CARD_WIPE => {
            decode_call::<osb_api::CreateCardWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_GLASS_WIPE => {
            decode_call::<osb_api::CreateGlassWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_GRADIENT_WIPE => {
            decode_call::<osb_api::CreateGradientWipeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_GRID_WIPE => {
            decode_call::<osb_api::CreateGridWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_IRIS_WIPE => {
            decode_call::<osb_api::CreateIrisWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_LIGHT_WIPE => {
            decode_call::<osb_api::CreateLightWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_LINE_SWEEP => {
            decode_call::<osb_api::CreateLineSweepRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_LINEAR_WIPE => {
            decode_call::<osb_api::CreateLinearWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_LUMINANCE_IMAGE_WIPE => {
            decode_call::<osb_api::CreateLuminanceImageWipeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_RADIAL_SCALE_WIPE => {
            decode_call::<osb_api::CreateRadialScaleWipeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_RADIAL_WIPE => {
            decode_call::<osb_api::CreateRadialWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_SCALE_WIPE => {
            decode_call::<osb_api::CreateScaleWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_SERRATED_WIPE => {
            decode_call::<osb_api::CreateSerratedWipeRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_TWIST_WIPE => {
            decode_call::<osb_api::CreateTwistWipeRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_VENETIAN_BLINDS => {
            decode_call::<osb_api::CreateVenetianBlindsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_TRANSITION_EFFECTS_CREATE_WARP_DISSOLVE => {
            decode_call::<osb_api::CreateWarpDissolveRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_APPLY_COLOR_LUT => {
            decode_call::<osb_api::CreateApplyColorLUTRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_CINEON_CONVERTER => {
            decode_call::<osb_api::CreateCineonConverterRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_COLOR_PROFILE_CONVERTER => {
            decode_call::<osb_api::CreateColorProfileConverterRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_FACE_MEASUREMENTS => {
            decode_call::<osb_api::CreateFaceMeasurementsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_FACE_TRACK_POINTS => {
            decode_call::<osb_api::CreateFaceTrackPointsRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_GROW_BOUNDS => {
            decode_call::<osb_api::CreateGrowBoundsRequest>(request, |r| to_json(&r.into_effect()))
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_HDR_COMPANDER => {
            decode_call::<osb_api::CreateHDRCompanderRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_HDR_HIGHLIGHT_COMPRESSION => {
            decode_call::<osb_api::CreateHDRHighlightCompressionRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        crate::op_ids::OP_UTILITY_EFFECTS_CREATE_OUT_OF_RANGE_DISPLAY => {
            decode_call::<osb_api::CreateOutOfRangeDisplayRequest>(request, |r| {
                to_json(&r.into_effect())
            })
        }
        _ => return None,
    })
}
