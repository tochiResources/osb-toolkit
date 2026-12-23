from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.color_correction_effects_api import ColorCorrectionEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_auto_color_request import CreateAutoColorRequest
from osbtk.models.api.effects.create_auto_contrast_request import CreateAutoContrastRequest
from osbtk.models.api.effects.create_auto_levels_request import CreateAutoLevelsRequest
from osbtk.models.api.effects.create_black_white_request import CreateBlackWhiteRequest
from osbtk.models.api.effects.create_brightness_contrast_request import CreateBrightnessContrastRequest
from osbtk.models.api.effects.create_broadcast_colors_request import CreateBroadcastColorsRequest
from osbtk.models.api.effects.create_change_color_request import CreateChangeColorRequest
from osbtk.models.api.effects.create_change_to_color_request import CreateChangeToColorRequest
from osbtk.models.api.effects.create_channel_mixer_request import CreateChannelMixerRequest
from osbtk.models.api.effects.create_channel_offset_request import CreateChannelOffsetRequest
from osbtk.models.api.effects.create_color_balance_hls_request import CreateColorBalanceHLSRequest
from osbtk.models.api.effects.create_color_balance_request import CreateColorBalanceRequest
from osbtk.models.api.effects.create_color_grading_request import CreateColorGradingRequest
from osbtk.models.api.effects.create_color_link_request import CreateColorLinkRequest
from osbtk.models.api.effects.create_color_neutralizer_request import CreateColorNeutralizerRequest
from osbtk.models.api.effects.create_color_stabilizer_request import CreateColorStabilizerRequest
from osbtk.models.api.effects.create_colorama_request import CreateColoramaRequest
from osbtk.models.api.effects.create_convolution_kernel_request import CreateConvolutionKernelRequest
from osbtk.models.api.effects.create_equalize_request import CreateEqualizeRequest
from osbtk.models.api.effects.create_exposure_request import CreateExposureRequest
from osbtk.models.api.effects.create_gamma_pedestal_gain_request import CreateGammaPedestalGainRequest
from osbtk.models.api.effects.create_hue_saturation_request import CreateHueSaturationRequest
from osbtk.models.api.effects.create_leave_color_request import CreateLeaveColorRequest
from osbtk.models.api.effects.create_levels_individual_controls_request import CreateLevelsIndividualControlsRequest
from osbtk.models.api.effects.create_levels_request import CreateLevelsRequest
from osbtk.models.api.effects.create_multi_tone_tint_request import CreateMultiToneTintRequest
from osbtk.models.api.effects.create_ociocdl_transform_request import CreateOCIOCDLTransformRequest
from osbtk.models.api.effects.create_ocio_color_space_transform_request import CreateOCIOColorSpaceTransformRequest
from osbtk.models.api.effects.create_ocio_display_transform_request import CreateOCIODisplayTransformRequest
from osbtk.models.api.effects.create_ocio_file_transform_request import CreateOCIOFileTransformRequest
from osbtk.models.api.effects.create_ocio_look_transform_request import CreateOCIOLookTransformRequest
from osbtk.models.api.effects.create_ps_arbitrary_map_request import CreatePSArbitraryMapRequest
from osbtk.models.api.effects.create_photo_filter_request import CreatePhotoFilterRequest
from osbtk.models.api.effects.create_selective_color_request import CreateSelectiveColorRequest
from osbtk.models.api.effects.create_shadow_highlight_request import CreateShadowHighlightRequest
from osbtk.models.api.effects.create_tint_request import CreateTintRequest
from osbtk.models.api.effects.create_tritone_request import CreateTritoneRequest
from osbtk.models.api.effects.create_vibrance_request import CreateVibranceRequest
from osbtk.models.api.effects.create_video_limiter_request import CreateVideoLimiterRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateAutoColorOptions, CreateAutoContrastOptions, CreateAutoLevelsOptions, CreateBlackWhiteOptions, CreateBrightnessContrastOptions, CreateBroadcastColorsOptions, CreateChangeColorOptions, CreateChangeToColorOptions, CreateChannelMixerOptions, CreateChannelOffsetOptions, CreateColorBalanceHLSOptions, CreateColorBalanceOptions, CreateColorGradingOptions, CreateColorLinkOptions, CreateColorNeutralizerOptions, CreateColorStabilizerOptions, CreateColoramaOptions, CreateConvolutionKernelOptions, CreateEqualizeOptions, CreateExposureOptions, CreateGammaPedestalGainOptions, CreateHueSaturationOptions, CreateLeaveColorOptions, CreateLevelsIndividualControlsOptions, CreateLevelsOptions, CreateMultiToneTintOptions, CreateOCIOCDLTransformOptions, CreateOCIOColorSpaceTransformOptions, CreateOCIODisplayTransformOptions, CreateOCIOFileTransformOptions, CreateOCIOLookTransformOptions, CreatePSArbitraryMapOptions, CreatePhotoFilterOptions, CreateSelectiveColorOptions, CreateShadowHighlightOptions, CreateTintOptions, CreateTritoneOptions, CreateVibranceOptions, CreateVideoLimiterOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ColorCorrectionEffects(ABC):
    """The stateless osb_client `ColorCorrectionEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ColorCorrectionEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ColorCorrectionEffectsAPI:
        """Returns the generated `ColorCorrectionEffects` API bound to the stateless native bridge."""
        return ColorCorrectionEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_auto_color(cls, temporalSmoothing: Optional[float], sceneDetect: Optional[bool], blackClip: Optional[float], whiteClip: Optional[float], snapNeutralMidtones: Optional[bool], blend: Optional[float]) -> Effect:
        """Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            temporalSmoothing: Temporal Smoothing (seconds) [range 0..4].
            sceneDetect: Scene Detect.
            blackClip: Black Clip [range 0..49].
            whiteClip: White Clip [range 0..49].
            snapNeutralMidtones: Snap Neutral Midtones.
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_auto_color(cls, options: CreateAutoColorOptions) -> Effect:
        """Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Auto Color` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_auto_color(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Auto Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAutoColorOptions) else CreateAutoColorOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_auto_color(CreateAutoColorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_auto_contrast(cls, temporalSmoothing: Optional[float], sceneDetect: Optional[bool], blackClip: Optional[float], whiteClip: Optional[float], blend: Optional[float]) -> Effect:
        """Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            temporalSmoothing: Temporal Smoothing (seconds) [range 0..4].
            sceneDetect: Scene Detect.
            blackClip: Black Clip [range 0..49].
            whiteClip: White Clip [range 0..49].
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_auto_contrast(cls, options: CreateAutoContrastOptions) -> Effect:
        """Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Auto Contrast` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_auto_contrast(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Auto Contrast` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAutoContrastOptions) else CreateAutoContrastOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_auto_contrast(CreateAutoContrastRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_auto_levels(cls, temporalSmoothing: Optional[float], sceneDetect: Optional[bool], blackClip: Optional[float], whiteClip: Optional[float], blend: Optional[float]) -> Effect:
        """Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            temporalSmoothing: Temporal Smoothing (seconds) [range 0..4].
            sceneDetect: Scene Detect.
            blackClip: Black Clip [range 0..49].
            whiteClip: White Clip [range 0..49].
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_auto_levels(cls, options: CreateAutoLevelsOptions) -> Effect:
        """Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Auto Levels` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_auto_levels(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Auto Levels` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAutoLevelsOptions) else CreateAutoLevelsOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_auto_levels(CreateAutoLevelsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_black_white(cls, reds: Optional[float], yellows: Optional[float], greens: Optional[float], cyans: Optional[float], blues: Optional[float], magentas: Optional[float], tint: Optional[bool], tintColor: Optional[Color4]) -> Effect:
        """Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            reds: Reds [range -200..300].
            yellows: Yellows [range -200..300].
            greens: Greens [range -200..300].
            cyans: Cyans [range -200..300].
            blues: Blues [range -200..300].
            magentas: Magentas [range -200..300].
            tint: Tint.
            tintColor: Tint Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_black_white(cls, options: CreateBlackWhiteOptions) -> Effect:
        """Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Black & White` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_black_white(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Black & White` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBlackWhiteOptions) else CreateBlackWhiteOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_black_white(CreateBlackWhiteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_brightness_contrast(cls, brightness: Optional[float], contrast: Optional[float], useLegacy: Optional[bool]) -> Effect:
        """Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            brightness: Brightness [range -150..150].
            contrast: Contrast [range -100..100].
            useLegacy: Use Legacy.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_brightness_contrast(cls, options: CreateBrightnessContrastOptions) -> Effect:
        """Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Brightness & Contrast` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_brightness_contrast(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Brightness & Contrast` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBrightnessContrastOptions) else CreateBrightnessContrastOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_brightness_contrast(CreateBrightnessContrastRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_broadcast_colors(cls, locale: Optional[int], howToMakeSafe: Optional[int], maxSignal: Optional[float]) -> Effect:
        """Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            locale: Broadcast Locale (0: NTSC, 1: PAL).
            howToMakeSafe: How To Make Color Safe (0: Reduce Luminance, 1: Reduce Saturation, 2: Key Out Unsafe, 3: Key Out Safe).
            maxSignal: Maximum Signal Amplitude (IRE) [range 90..120].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_broadcast_colors(cls, options: CreateBroadcastColorsOptions) -> Effect:
        """Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Broadcast Colors` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_broadcast_colors(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Broadcast Colors` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBroadcastColorsOptions) else CreateBroadcastColorsOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_broadcast_colors(CreateBroadcastColorsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_change_color(cls, view: Optional[int], hueTransform: Optional[float], lightnessTransform: Optional[float], saturationTransform: Optional[float], colorToChange: Optional[Color4], matchingTolerance: Optional[float], matchingSoftness: Optional[float], matchColors: Optional[int], invertColorCorrectionMask: Optional[bool]) -> Effect:
        """Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Corrected Layer, 1: Color Correction Mask).
            hueTransform: Hue Transform [range -1800..1800].
            lightnessTransform: Lightness Transform [range -100..100].
            saturationTransform: Saturation Transform [range -100..100].
            colorToChange: Color To Change.
            matchingTolerance: Matching Tolerance [range 0..100].
            matchingSoftness: Matching Softness [range 0..100].
            matchColors: Match Colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
            invertColorCorrectionMask: Invert Color Correction Mask.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_change_color(cls, options: CreateChangeColorOptions) -> Effect:
        """Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Change Color` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_change_color(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Change Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateChangeColorOptions) else CreateChangeColorOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_change_color(CreateChangeColorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_change_to_color(cls, from_: Optional[Color4], to: Optional[Color4], change: Optional[int], changeBy: Optional[int], toleranceGroupHue: Optional[float], toleranceGroupLightness: Optional[float], toleranceGroupSaturation: Optional[float], softness: Optional[float], viewCorrectionMatte: Optional[bool]) -> Effect:
        """Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            from_: From.
            to: To.
            change: Change (0: Hue, 1: Hue & Lightness, 2: Hue & Saturation, 3: Hue, Lightness & Saturation).
            changeBy: Change By (0: Setting To Color, 1: Transforming To Color).
            toleranceGroupHue: Hue [range 0..100].
            toleranceGroupLightness: Lightness [range 0..100].
            toleranceGroupSaturation: Saturation [range 0..100].
            softness: Softness [range 0..100].
            viewCorrectionMatte: View Correction Matte.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_change_to_color(cls, options: CreateChangeToColorOptions) -> Effect:
        """Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Change to Color` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_change_to_color(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Change to Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateChangeToColorOptions) else CreateChangeToColorOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_change_to_color(CreateChangeToColorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_channel_mixer(cls, rr: Optional[float], rg: Optional[float], rb: Optional[float], rc: Optional[float], gr: Optional[float], gg: Optional[float], gb: Optional[float], gc: Optional[float], br: Optional[float], bg: Optional[float], bb: Optional[float], bc: Optional[float], monochrome: Optional[bool]) -> Effect:
        """Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            rr: Red-Red [range -200..200].
            rg: Red-Green [range -200..200].
            rb: Red-Blue [range -200..200].
            rc: Red-Const [range -200..200].
            gr: Green-Red [range -200..200].
            gg: Green-Green [range -200..200].
            gb: Green-Blue [range -200..200].
            gc: Green-Const [range -200..200].
            br: Blue-Red [range -200..200].
            bg: Blue-Green [range -200..200].
            bb: Blue-Blue [range -200..200].
            bc: Blue-Const [range -200..200].
            monochrome: Monochrome.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_channel_mixer(cls, options: CreateChannelMixerOptions) -> Effect:
        """Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Channel Mixer` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_channel_mixer(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Channel Mixer` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateChannelMixerOptions) else CreateChannelMixerOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_channel_mixer(CreateChannelMixerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_channel_offset(cls, redPhase: Optional[float], greenPhase: Optional[float], bluePhase: Optional[float], overflow: Optional[int]) -> Effect:
        """Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            redPhase: Red Phase.
            greenPhase: Green Phase.
            bluePhase: Blue Phase.
            overflow: Overflow (0: Wrap, 1: Solarize, 2: Polarize).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_channel_offset(cls, options: CreateChannelOffsetOptions) -> Effect:
        """Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Channel Offset` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_channel_offset(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Channel Offset` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateChannelOffsetOptions) else CreateChannelOffsetOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_channel_offset(CreateChannelOffsetRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_balance(cls, shadowRed: Optional[float], shadowGreen: Optional[float], shadowBlue: Optional[float], midRed: Optional[float], midGreen: Optional[float], midBlue: Optional[float], hiRed: Optional[float], hiGreen: Optional[float], hiBlue: Optional[float], preserveLuminosity: Optional[bool]) -> Effect:
        """Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            shadowRed: Shadow Red Balance [range -100..100].
            shadowGreen: Shadow Green Balance [range -100..100].
            shadowBlue: Shadow Blue Balance [range -100..100].
            midRed: Midtone Red Balance [range -100..100].
            midGreen: Midtone Green Balance [range -100..100].
            midBlue: Midtone Blue Balance [range -100..100].
            hiRed: Highlight Red Balance [range -100..100].
            hiGreen: Highlight Green Balance [range -100..100].
            hiBlue: Highlight Blue Balance [range -100..100].
            preserveLuminosity: Preserve Luminosity.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_balance(cls, options: CreateColorBalanceOptions) -> Effect:
        """Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Balance` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_balance(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Balance` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorBalanceOptions) else CreateColorBalanceOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_color_balance(CreateColorBalanceRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_balance_hls(cls, hue: Optional[float], lightness: Optional[float], saturation: Optional[float]) -> Effect:
        """Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            hue: Hue.
            lightness: Lightness [range -100..100].
            saturation: Saturation [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_balance_hls(cls, options: CreateColorBalanceHLSOptions) -> Effect:
        """Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Balance (HLS)` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_balance_hls(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Balance (HLS)` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorBalanceHLSOptions) else CreateColorBalanceHLSOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_color_balance_hls(CreateColorBalanceHLSRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_grading(cls, highDynamicRange: Optional[bool], basicCorrectionInputLut: Optional[int], basicCorrectionInputLutFile: Optional[str], basicCorrectionWhiteBalanceTemperature: Optional[float], basicCorrectionWhiteBalanceTint: Optional[float], basicCorrectionToneExposure: Optional[float], basicCorrectionToneContrast: Optional[float], basicCorrectionToneHighlights: Optional[float], basicCorrectionToneShadows: Optional[float], basicCorrectionToneWhites: Optional[float], basicCorrectionToneBlacks: Optional[float], basicCorrectionToneHdrWhite: Optional[float], basicCorrectionToneHdrSpecular: Optional[float], basicCorrectionSaturation: Optional[float], creativeLook: Optional[int], creativeLookFile: Optional[str], creativeLookIntensity: Optional[float], creativeAdjustmentsFadedFilm: Optional[float], creativeAdjustmentsSharpen: Optional[float], creativeAdjustmentsVibrance: Optional[float], creativeAdjustmentsCreativeSaturation: Optional[float], creativeAdjustmentsShadowTint: Optional[Color4], creativeAdjustmentsHighlightTint: Optional[Color4], creativeAdjustmentsTintBalance: Optional[float], curvesCurveMasterShadows: Optional[float], curvesCurveMasterMidtones: Optional[float], curvesCurveMasterHighlights: Optional[float], curvesCurveRedShadows: Optional[float], curvesCurveRedMidtones: Optional[float], curvesCurveRedHighlights: Optional[float], curvesCurveGreenShadows: Optional[float], curvesCurveGreenMidtones: Optional[float], curvesCurveGreenHighlights: Optional[float], curvesCurveBlueShadows: Optional[float], curvesCurveBlueMidtones: Optional[float], curvesCurveBlueHighlights: Optional[float], colorWheelsShadowsWheel: Optional[Color4], colorWheelsMidtonesWheel: Optional[Color4], colorWheelsHighlightsWheel: Optional[Color4], hslSecondaryKeyHueEnabled: Optional[bool], hslSecondaryKeyHueCenter: Optional[float], hslSecondaryKeyHueRange: Optional[float], hslSecondaryKeyHueSoftness: Optional[float], hslSecondaryKeySaturationEnabled: Optional[bool], hslSecondaryKeySaturationLow: Optional[float], hslSecondaryKeySaturationHigh: Optional[float], hslSecondaryKeySaturationSoftness: Optional[float], hslSecondaryKeyLightnessEnabled: Optional[bool], hslSecondaryKeyLightnessLow: Optional[float], hslSecondaryKeyLightnessHigh: Optional[float], hslSecondaryKeyLightnessSoftness: Optional[float], hslSecondaryKeyShowMask: Optional[bool], hslSecondaryKeyMaskStyle: Optional[int], hslSecondaryKeyInvertMask: Optional[bool], hslSecondaryRefineDenoise: Optional[float], hslSecondaryRefineBlur: Optional[float], hslSecondaryCorrectionCorrectionWheel: Optional[Color4], hslSecondaryCorrectionTemperature: Optional[float], hslSecondaryCorrectionTint: Optional[float], hslSecondaryCorrectionContrast: Optional[float], hslSecondaryCorrectionSharpen: Optional[float], hslSecondaryCorrectionSaturation: Optional[float], vignetteVignetteAmount: Optional[float], vignetteVignetteMidpoint: Optional[float], vignetteVignetteRoundness: Optional[float], vignetteVignetteFeather: Optional[float]) -> Effect:
        """Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            highDynamicRange: High Dynamic Range.
            basicCorrectionInputLut: Input LUT (0: None, 1: Custom).
            basicCorrectionInputLutFile: Input LUT File.
            basicCorrectionWhiteBalanceTemperature: Temperature [range -300..300].
            basicCorrectionWhiteBalanceTint: Tint [range -300..300].
            basicCorrectionToneExposure: Exposure [range -7..7].
            basicCorrectionToneContrast: Contrast [range -150..150].
            basicCorrectionToneHighlights: Highlights [range -150..150].
            basicCorrectionToneShadows: Shadows [range -150..150].
            basicCorrectionToneWhites: Whites [range -150..150].
            basicCorrectionToneBlacks: Blacks [range -150..150].
            basicCorrectionToneHdrWhite: HDR White [range 100..10000].
            basicCorrectionToneHdrSpecular: HDR Specular [range -150..150].
            basicCorrectionSaturation: Saturation [range 0..300].
            creativeLook: Look (0: None, 1: Custom, 2: EC Warm Film, 3: EC Cool Night, 4: EC Bleach Bypass, 5: EC Teal & Orange, 6: EC Faded Matte, 7: EC Monochrome).
            creativeLookFile: Look File.
            creativeLookIntensity: Intensity [range 0..200].
            creativeAdjustmentsFadedFilm: Faded Film [range 0..150].
            creativeAdjustmentsSharpen: Sharpen [range -100..100].
            creativeAdjustmentsVibrance: Vibrance [range -100..100].
            creativeAdjustmentsCreativeSaturation: Saturation [range 0..300].
            creativeAdjustmentsShadowTint: Shadow Tint.
            creativeAdjustmentsHighlightTint: Highlight Tint.
            creativeAdjustmentsTintBalance: Tint Balance [range -150..150].
            curvesCurveMasterShadows: RGB Curve Shadows [range -100..100].
            curvesCurveMasterMidtones: RGB Curve Midtones [range -100..100].
            curvesCurveMasterHighlights: RGB Curve Highlights [range -100..100].
            curvesCurveRedShadows: Red Curve Shadows [range -100..100].
            curvesCurveRedMidtones: Red Curve Midtones [range -100..100].
            curvesCurveRedHighlights: Red Curve Highlights [range -100..100].
            curvesCurveGreenShadows: Green Curve Shadows [range -100..100].
            curvesCurveGreenMidtones: Green Curve Midtones [range -100..100].
            curvesCurveGreenHighlights: Green Curve Highlights [range -100..100].
            curvesCurveBlueShadows: Blue Curve Shadows [range -100..100].
            curvesCurveBlueMidtones: Blue Curve Midtones [range -100..100].
            curvesCurveBlueHighlights: Blue Curve Highlights [range -100..100].
            colorWheelsShadowsWheel: Shadows.
            colorWheelsMidtonesWheel: Midtones.
            colorWheelsHighlightsWheel: Highlights.
            hslSecondaryKeyHueEnabled: H.
            hslSecondaryKeyHueCenter: Hue Center.
            hslSecondaryKeyHueRange: Hue Range [range 0..180].
            hslSecondaryKeyHueSoftness: Hue Softness [range 0..180].
            hslSecondaryKeySaturationEnabled: S.
            hslSecondaryKeySaturationLow: Saturation Low [range 0..100].
            hslSecondaryKeySaturationHigh: Saturation High [range 0..100].
            hslSecondaryKeySaturationSoftness: Saturation Softness [range 0..100].
            hslSecondaryKeyLightnessEnabled: L.
            hslSecondaryKeyLightnessLow: Lightness Low [range 0..100].
            hslSecondaryKeyLightnessHigh: Lightness High [range 0..100].
            hslSecondaryKeyLightnessSoftness: Lightness Softness [range 0..100].
            hslSecondaryKeyShowMask: Show Mask.
            hslSecondaryKeyMaskStyle: Mask Style (0: Color/Gray, 1: Color/Black, 2: White/Black).
            hslSecondaryKeyInvertMask: Invert Mask.
            hslSecondaryRefineDenoise: Denoise [range 0..100].
            hslSecondaryRefineBlur: Blur [range 0..1000].
            hslSecondaryCorrectionCorrectionWheel: Correction.
            hslSecondaryCorrectionTemperature: Temperature [range -300..300].
            hslSecondaryCorrectionTint: Tint [range -300..300].
            hslSecondaryCorrectionContrast: Contrast [range -150..150].
            hslSecondaryCorrectionSharpen: Sharpen [range -100..100].
            hslSecondaryCorrectionSaturation: Saturation [range 0..300].
            vignetteVignetteAmount: Amount [range -5..5].
            vignetteVignetteMidpoint: Midpoint [range 0..100].
            vignetteVignetteRoundness: Roundness [range -100..100].
            vignetteVignetteFeather: Feather [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_grading(cls, options: CreateColorGradingOptions) -> Effect:
        """Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Grading` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_grading(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Grading` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorGradingOptions) else CreateColorGradingOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_color_grading(CreateColorGradingRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_link(cls, sourceLayer: Optional[int], sampleSource: Optional[int], clip: Optional[float], stencilOriginalAlpha: Optional[bool], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            sourceLayer: Source Layer.
            sampleSource: Sample (0: Average, 1: Median, 2: Brightest, 3: Darkest, 4: Max RGB, 5: Min RGB, 6: Average Alpha, 7: Median Alpha, 8: Max Alpha, 9: Min Alpha).
            clip: Clip [range 0..100].
            stencilOriginalAlpha: Stencil Original Alpha.
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Overlay, 5: Soft Light, 6: Hard Light, 7: Darken, 8: Lighten, 9: Difference, 10: Hue, 11: Color, 12: Luminosity).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_link(cls, options: CreateColorLinkOptions) -> Effect:
        """Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Link` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_link(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Link` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorLinkOptions) else CreateColorLinkOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_color_link(CreateColorLinkRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_neutralizer(cls, shadowsUnbalance: Optional[Color4], shadowsBalance: Optional[Color4], midtonesUnbalance: Optional[Color4], midtonesBalance: Optional[Color4], highlightsUnbalance: Optional[Color4], highlightsBalance: Optional[Color4], pinning: Optional[float], blendWOriginal: Optional[float], darks: Optional[float], brights: Optional[float], contrast: Optional[float], view: Optional[int]) -> Effect:
        """Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            shadowsUnbalance: Shadows Unbalance.
            shadowsBalance: Shadows Balance.
            midtonesUnbalance: Midtones Unbalance.
            midtonesBalance: Midtones Balance.
            highlightsUnbalance: Highlights Unbalance.
            highlightsBalance: Highlights Balance.
            pinning: Pinning [range 0..100].
            blendWOriginal: Blend w. Original [range 0..100].
            darks: Darks [range -100..100].
            brights: Brights [range -100..100].
            contrast: Contrast [range -100..100].
            view: View (0: Final Output, 1: Correction).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_neutralizer(cls, options: CreateColorNeutralizerOptions) -> Effect:
        """Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Neutralizer` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_neutralizer(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Neutralizer` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorNeutralizerOptions) else CreateColorNeutralizerOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_color_neutralizer(CreateColorNeutralizerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_stabilizer(cls, referenceFrame: Optional[float], stabilize: Optional[int], blackPoint: Optional[Vector2], midPoint: Optional[Vector2], whitePoint: Optional[Vector2], sampleSize: Optional[float]) -> Effect:
        """Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            referenceFrame: Reference Frame (s) [range -100000..100000].
            stabilize: Stabilize (0: Brightness, 1: Levels, 2: Curves).
            blackPoint: Black Point.
            midPoint: Mid Point.
            whitePoint: White Point.
            sampleSize: Sample Size [range 1..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_stabilizer(cls, options: CreateColorStabilizerOptions) -> Effect:
        """Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Stabilizer` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_stabilizer(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Stabilizer` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorStabilizerOptions) else CreateColorStabilizerOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_color_stabilizer(CreateColorStabilizerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_colorama(cls, inputPhaseMode: Optional[int], inputPhaseAddPhase: Optional[int], inputPhaseAddPhaseFrom: Optional[int], inputPhaseAddMode: Optional[int], inputPhasePhaseShift: Optional[float], outputCycleUsePresetPalette: Optional[int], outputCyclePalette: Optional[str], outputCycleCycles: Optional[float], outputCycleInterpolatePalette: Optional[bool], modifyModify: Optional[int], modifyModifyAlpha: Optional[bool], modifyChangeEmptyPixels: Optional[bool], pixelSelectionMatchingColor: Optional[Color4], pixelSelectionMatchingTolerance: Optional[float], pixelSelectionMatchingSoftness: Optional[float], pixelSelectionMatchingMode: Optional[int], maskingMaskLayer: Optional[int], maskingMaskingMode: Optional[int], maskingCompositeOverLayer: Optional[bool], blend: Optional[float]) -> Effect:
        """Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            inputPhaseMode: Get Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
            inputPhaseAddPhase: Add Phase.
            inputPhaseAddPhaseFrom: Add Phase From (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Alpha, 9: Zero).
            inputPhaseAddMode: Add Mode (0: Wrap, 1: Clamp, 2: Average, 3: Screen).
            inputPhasePhaseShift: Phase Shift.
            outputCycleUsePresetPalette: Use Preset Palette (0: Hue Cycle, 1: Ramp Grayscale, 2: Fire, 3: Ice, 4: Ramp Red, 5: Ramp Green, 6: Ramp Blue, 7: Pastel Cycle, 8: Custom).
            outputCyclePalette: Output Cycle.
            outputCycleCycles: Cycle Repetitions [range 0..100].
            outputCycleInterpolatePalette: Interpolate Palette.
            modifyModify: Modify (0: All, 1: Red, 2: Green, 3: Blue, 4: Hue, 5: Lightness, 6: Saturation, 7: Value, 8: Red & Green, 9: Green & Blue, 10: Blue & Red, 11: None).
            modifyModifyAlpha: Modify Alpha.
            modifyChangeEmptyPixels: Change Empty Pixels.
            pixelSelectionMatchingColor: Matching Color.
            pixelSelectionMatchingTolerance: Matching Tolerance [range 0..100].
            pixelSelectionMatchingSoftness: Matching Softness [range 0..100].
            pixelSelectionMatchingMode: Matching Mode (0: Off, 1: RGB, 2: Hue, 3: Chroma).
            maskingMaskLayer: Mask Layer.
            maskingMaskingMode: Masking Mode (0: Off, 1: Luminance, 2: Inverted Luminance, 3: Alpha, 4: Inverted Alpha).
            maskingCompositeOverLayer: Composite Over Layer.
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_colorama(cls, options: CreateColoramaOptions) -> Effect:
        """Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Colorama` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_colorama(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Colorama` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColoramaOptions) else CreateColoramaOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_colorama(CreateColoramaRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_convolution_kernel(cls, k1: Optional[float], k2: Optional[float], k3: Optional[float], k4: Optional[float], k5: Optional[float], k6: Optional[float], k7: Optional[float], k8: Optional[float], k9: Optional[float], scale: Optional[float], offset: Optional[float], absolute: Optional[bool], blendWithOriginal: Optional[float]) -> Effect:
        """Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            k1: Top Left [range -100..100].
            k2: Top [range -100..100].
            k3: Top Right [range -100..100].
            k4: Left [range -100..100].
            k5: Center [range -100..100].
            k6: Right [range -100..100].
            k7: Bottom Left [range -100..100].
            k8: Bottom [range -100..100].
            k9: Bottom Right [range -100..100].
            scale: Scale [range -100..100].
            offset: Offset [range -1..1].
            absolute: Absolute Value.
            blendWithOriginal: Blend w. Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_convolution_kernel(cls, options: CreateConvolutionKernelOptions) -> Effect:
        """Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Convolution Kernel` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_convolution_kernel(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Convolution Kernel` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateConvolutionKernelOptions) else CreateConvolutionKernelOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_convolution_kernel(CreateConvolutionKernelRequest(**to_kwargs(options)))

    @classmethod
    def create_curves(cls) -> Effect:
        """Create a configured `Curves` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        return ColorCorrectionEffectsAPI(cls._configuration()).create_curves({})

    @overload
    @classmethod
    def create_equalize(cls, style: Optional[int], amount: Optional[float]) -> Effect:
        """Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            style: Equalize (0: RGB, 1: Brightness, 2: Photoshop Style).
            amount: Amount to Equalize [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_equalize(cls, options: CreateEqualizeOptions) -> Effect:
        """Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Equalize` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_equalize(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Equalize` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateEqualizeOptions) else CreateEqualizeOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_equalize(CreateEqualizeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_exposure(cls, channels: Optional[int], masterExposure: Optional[float], masterOffset: Optional[float], masterGamma: Optional[float], redRedExposure: Optional[float], redRedOffset: Optional[float], redRedGamma: Optional[float], greenGreenExposure: Optional[float], greenGreenOffset: Optional[float], greenGreenGamma: Optional[float], blueBlueExposure: Optional[float], blueBlueOffset: Optional[float], blueBlueGamma: Optional[float], bypassLinearLight: Optional[bool]) -> Effect:
        """Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            channels: Channels (0: Master, 1: Individual Channels).
            masterExposure: Exposure [range -100..100].
            masterOffset: Offset [range -2..2].
            masterGamma: Gamma Correction [range 0.1..10].
            redRedExposure: Exposure [range -100..100].
            redRedOffset: Offset [range -2..2].
            redRedGamma: Gamma Correction [range 0.1..10].
            greenGreenExposure: Exposure [range -100..100].
            greenGreenOffset: Offset [range -2..2].
            greenGreenGamma: Gamma Correction [range 0.1..10].
            blueBlueExposure: Exposure [range -100..100].
            blueBlueOffset: Offset [range -2..2].
            blueBlueGamma: Gamma Correction [range 0.1..10].
            bypassLinearLight: Bypass Linear Light Conversion.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_exposure(cls, options: CreateExposureOptions) -> Effect:
        """Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Exposure` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_exposure(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Exposure` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateExposureOptions) else CreateExposureOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_exposure(CreateExposureRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_gamma_pedestal_gain(cls, blackStretch: Optional[float], redGamma: Optional[float], redPedestal: Optional[float], redGain: Optional[float], greenGamma: Optional[float], greenPedestal: Optional[float], greenGain: Optional[float], blueGamma: Optional[float], bluePedestal: Optional[float], blueGain: Optional[float]) -> Effect:
        """Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            blackStretch: Black Stretch [range 0..4].
            redGamma: Red Gamma [range 0.1..10].
            redPedestal: Red Pedestal [range -2..2].
            redGain: Red Gain [range 0..4].
            greenGamma: Green Gamma [range 0.1..10].
            greenPedestal: Green Pedestal [range -2..2].
            greenGain: Green Gain [range 0..4].
            blueGamma: Blue Gamma [range 0.1..10].
            bluePedestal: Blue Pedestal [range -2..2].
            blueGain: Blue Gain [range 0..4].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_gamma_pedestal_gain(cls, options: CreateGammaPedestalGainOptions) -> Effect:
        """Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Gamma/Pedestal/Gain` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_gamma_pedestal_gain(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Gamma/Pedestal/Gain` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGammaPedestalGainOptions) else CreateGammaPedestalGainOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_gamma_pedestal_gain(CreateGammaPedestalGainRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_hue_saturation(cls, channelControl: Optional[int], hue: Optional[float], saturation: Optional[float], lightness: Optional[float], redsHue: Optional[float], redsSaturation: Optional[float], redsLightness: Optional[float], redsRangeStart: Optional[float], redsRangeEnd: Optional[float], redsStartFalloff: Optional[float], redsEndFalloff: Optional[float], yellowsHue: Optional[float], yellowsSaturation: Optional[float], yellowsLightness: Optional[float], yellowsRangeStart: Optional[float], yellowsRangeEnd: Optional[float], yellowsStartFalloff: Optional[float], yellowsEndFalloff: Optional[float], greensHue: Optional[float], greensSaturation: Optional[float], greensLightness: Optional[float], greensRangeStart: Optional[float], greensRangeEnd: Optional[float], greensStartFalloff: Optional[float], greensEndFalloff: Optional[float], cyansHue: Optional[float], cyansSaturation: Optional[float], cyansLightness: Optional[float], cyansRangeStart: Optional[float], cyansRangeEnd: Optional[float], cyansStartFalloff: Optional[float], cyansEndFalloff: Optional[float], bluesHue: Optional[float], bluesSaturation: Optional[float], bluesLightness: Optional[float], bluesRangeStart: Optional[float], bluesRangeEnd: Optional[float], bluesStartFalloff: Optional[float], bluesEndFalloff: Optional[float], magentasHue: Optional[float], magentasSaturation: Optional[float], magentasLightness: Optional[float], magentasRangeStart: Optional[float], magentasRangeEnd: Optional[float], magentasStartFalloff: Optional[float], magentasEndFalloff: Optional[float], colorize: Optional[bool], colorizeHue: Optional[float], colorizeSaturation: Optional[float], colorizeLightness: Optional[float]) -> Effect:
        """Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            channelControl: Channel Control (0: Master, 1: Reds, 2: Yellows, 3: Greens, 4: Cyans, 5: Blues, 6: Magentas).
            hue: Master Hue.
            saturation: Master Saturation [range -100..100].
            lightness: Master Lightness [range -100..100].
            redsHue: Red Hue.
            redsSaturation: Red Saturation [range -100..100].
            redsLightness: Red Lightness [range -100..100].
            redsRangeStart: Red Range Start [range -360..720].
            redsRangeEnd: Red Range End [range -360..720].
            redsStartFalloff: Red Start Falloff [range 0..180].
            redsEndFalloff: Red End Falloff [range 0..180].
            yellowsHue: Yellow Hue.
            yellowsSaturation: Yellow Saturation [range -100..100].
            yellowsLightness: Yellow Lightness [range -100..100].
            yellowsRangeStart: Yellow Range Start [range -360..720].
            yellowsRangeEnd: Yellow Range End [range -360..720].
            yellowsStartFalloff: Yellow Start Falloff [range 0..180].
            yellowsEndFalloff: Yellow End Falloff [range 0..180].
            greensHue: Green Hue.
            greensSaturation: Green Saturation [range -100..100].
            greensLightness: Green Lightness [range -100..100].
            greensRangeStart: Green Range Start [range -360..720].
            greensRangeEnd: Green Range End [range -360..720].
            greensStartFalloff: Green Start Falloff [range 0..180].
            greensEndFalloff: Green End Falloff [range 0..180].
            cyansHue: Cyan Hue.
            cyansSaturation: Cyan Saturation [range -100..100].
            cyansLightness: Cyan Lightness [range -100..100].
            cyansRangeStart: Cyan Range Start [range -360..720].
            cyansRangeEnd: Cyan Range End [range -360..720].
            cyansStartFalloff: Cyan Start Falloff [range 0..180].
            cyansEndFalloff: Cyan End Falloff [range 0..180].
            bluesHue: Blue Hue.
            bluesSaturation: Blue Saturation [range -100..100].
            bluesLightness: Blue Lightness [range -100..100].
            bluesRangeStart: Blue Range Start [range -360..720].
            bluesRangeEnd: Blue Range End [range -360..720].
            bluesStartFalloff: Blue Start Falloff [range 0..180].
            bluesEndFalloff: Blue End Falloff [range 0..180].
            magentasHue: Magenta Hue.
            magentasSaturation: Magenta Saturation [range -100..100].
            magentasLightness: Magenta Lightness [range -100..100].
            magentasRangeStart: Magenta Range Start [range -360..720].
            magentasRangeEnd: Magenta Range End [range -360..720].
            magentasStartFalloff: Magenta Start Falloff [range 0..180].
            magentasEndFalloff: Magenta End Falloff [range 0..180].
            colorize: Colorize.
            colorizeHue: Colorize Hue.
            colorizeSaturation: Colorize Saturation [range 0..100].
            colorizeLightness: Colorize Lightness [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_hue_saturation(cls, options: CreateHueSaturationOptions) -> Effect:
        """Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Hue/Saturation` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_hue_saturation(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Hue/Saturation` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateHueSaturationOptions) else CreateHueSaturationOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_hue_saturation(CreateHueSaturationRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_leave_color(cls, amount: Optional[float], color: Optional[Color4], tolerance: Optional[float], edgeSoftness: Optional[float], matchColors: Optional[int]) -> Effect:
        """Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Amount to Decolor [range 0..100].
            color: Color To Leave.
            tolerance: Tolerance [range 0..100].
            edgeSoftness: Edge Softness [range 0..100].
            matchColors: Match Colors (0: Using RGB, 1: Using Hue).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_leave_color(cls, options: CreateLeaveColorOptions) -> Effect:
        """Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Leave Color` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_leave_color(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Leave Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLeaveColorOptions) else CreateLeaveColorOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_leave_color(CreateLeaveColorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_levels(cls, channel: Optional[int], inBlack: Optional[float], inWhite: Optional[float], gamma: Optional[float], outBlack: Optional[float], outWhite: Optional[float], clipToOutputBlack: Optional[int], clipToOutputWhite: Optional[int], redInBlack: Optional[float], redInWhite: Optional[float], redGamma: Optional[float], redOutBlack: Optional[float], redOutWhite: Optional[float], redClipToOutputBlack: Optional[int], redClipToOutputWhite: Optional[int], greenInBlack: Optional[float], greenInWhite: Optional[float], greenGamma: Optional[float], greenOutBlack: Optional[float], greenOutWhite: Optional[float], greenClipToOutputBlack: Optional[int], greenClipToOutputWhite: Optional[int], blueInBlack: Optional[float], blueInWhite: Optional[float], blueGamma: Optional[float], blueOutBlack: Optional[float], blueOutWhite: Optional[float], blueClipToOutputBlack: Optional[int], blueClipToOutputWhite: Optional[int], alphaInBlack: Optional[float], alphaInWhite: Optional[float], alphaGamma: Optional[float], alphaOutBlack: Optional[float], alphaOutWhite: Optional[float], alphaClipToOutputBlack: Optional[int], alphaClipToOutputWhite: Optional[int]) -> Effect:
        """Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            channel: Channel (0: RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha).
            inBlack: Input Black [range -1..2].
            inWhite: Input White [range -1..2].
            gamma: Gamma [range 0.1..10].
            outBlack: Output Black [range -1..2].
            outWhite: Output White [range -1..2].
            clipToOutputBlack: Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
            clipToOutputWhite: Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
            redInBlack: Red Input Black [range -1..2].
            redInWhite: Red Input White [range -1..2].
            redGamma: Red Gamma [range 0.1..10].
            redOutBlack: Red Output Black [range -1..2].
            redOutWhite: Red Output White [range -1..2].
            redClipToOutputBlack: Red Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
            redClipToOutputWhite: Red Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
            greenInBlack: Green Input Black [range -1..2].
            greenInWhite: Green Input White [range -1..2].
            greenGamma: Green Gamma [range 0.1..10].
            greenOutBlack: Green Output Black [range -1..2].
            greenOutWhite: Green Output White [range -1..2].
            greenClipToOutputBlack: Green Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
            greenClipToOutputWhite: Green Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
            blueInBlack: Blue Input Black [range -1..2].
            blueInWhite: Blue Input White [range -1..2].
            blueGamma: Blue Gamma [range 0.1..10].
            blueOutBlack: Blue Output Black [range -1..2].
            blueOutWhite: Blue Output White [range -1..2].
            blueClipToOutputBlack: Blue Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
            blueClipToOutputWhite: Blue Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).
            alphaInBlack: Alpha Input Black [range -1..2].
            alphaInWhite: Alpha Input White [range -1..2].
            alphaGamma: Alpha Gamma [range 0.1..10].
            alphaOutBlack: Alpha Output Black [range -1..2].
            alphaOutWhite: Alpha Output White [range -1..2].
            alphaClipToOutputBlack: Alpha Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
            alphaClipToOutputWhite: Alpha Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_levels(cls, options: CreateLevelsOptions) -> Effect:
        """Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Levels` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_levels(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Levels` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLevelsOptions) else CreateLevelsOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_levels(CreateLevelsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_levels_individual_controls(cls, rgbRgbInBlack: Optional[float], rgbRgbInWhite: Optional[float], rgbRgbGamma: Optional[float], rgbRgbOutBlack: Optional[float], rgbRgbOutWhite: Optional[float], redRedInBlack: Optional[float], redRedInWhite: Optional[float], redRedGamma: Optional[float], redRedOutBlack: Optional[float], redRedOutWhite: Optional[float], greenGreenInBlack: Optional[float], greenGreenInWhite: Optional[float], greenGreenGamma: Optional[float], greenGreenOutBlack: Optional[float], greenGreenOutWhite: Optional[float], blueBlueInBlack: Optional[float], blueBlueInWhite: Optional[float], blueBlueGamma: Optional[float], blueBlueOutBlack: Optional[float], blueBlueOutWhite: Optional[float], alphaAlphaInBlack: Optional[float], alphaAlphaInWhite: Optional[float], alphaAlphaGamma: Optional[float], alphaAlphaOutBlack: Optional[float], alphaAlphaOutWhite: Optional[float], clipToOutputBlack: Optional[int], clipToOutputWhite: Optional[int]) -> Effect:
        """Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            rgbRgbInBlack: Input Black [range -10000..10000].
            rgbRgbInWhite: Input White [range -10000..10000].
            rgbRgbGamma: Gamma [range 0..10].
            rgbRgbOutBlack: Output Black [range -10000..10000].
            rgbRgbOutWhite: Output White [range -10000..10000].
            redRedInBlack: Red Input Black [range -10000..10000].
            redRedInWhite: Red Input White [range -10000..10000].
            redRedGamma: Red Gamma [range 0..10].
            redRedOutBlack: Red Output Black [range -10000..10000].
            redRedOutWhite: Red Output White [range -10000..10000].
            greenGreenInBlack: Green Input Black [range -10000..10000].
            greenGreenInWhite: Green Input White [range -10000..10000].
            greenGreenGamma: Green Gamma [range 0..10].
            greenGreenOutBlack: Green Output Black [range -10000..10000].
            greenGreenOutWhite: Green Output White [range -10000..10000].
            blueBlueInBlack: Blue Input Black [range -10000..10000].
            blueBlueInWhite: Blue Input White [range -10000..10000].
            blueBlueGamma: Blue Gamma [range 0..10].
            blueBlueOutBlack: Blue Output Black [range -10000..10000].
            blueBlueOutWhite: Blue Output White [range -10000..10000].
            alphaAlphaInBlack: Alpha Input Black [range -10000..10000].
            alphaAlphaInWhite: Alpha Input White [range -10000..10000].
            alphaAlphaGamma: Alpha Gamma [range 0..10].
            alphaAlphaOutBlack: Alpha Output Black [range -10000..10000].
            alphaAlphaOutWhite: Alpha Output White [range -10000..10000].
            clipToOutputBlack: Clip To Output Black (0: Off, 1: On, 2: Off for 32 bpc Color).
            clipToOutputWhite: Clip To Output White (0: Off, 1: On, 2: Off for 32 bpc Color).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_levels_individual_controls(cls, options: CreateLevelsIndividualControlsOptions) -> Effect:
        """Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Levels (Individual Controls)` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_levels_individual_controls(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Levels (Individual Controls)` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLevelsIndividualControlsOptions) else CreateLevelsIndividualControlsOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_levels_individual_controls(CreateLevelsIndividualControlsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_multi_tone_tint(cls, tones: Optional[int], highlights: Optional[Color4], brights: Optional[Color4], midtones: Optional[Color4], darktones: Optional[Color4], shadows: Optional[Color4], blend: Optional[float]) -> Effect:
        """Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            tones: Tones (0: Duotone, 1: Tritone, 2: Pentone, 3: Solid).
            highlights: Highlights.
            brights: Brights.
            midtones: Midtones.
            darktones: Darktones.
            shadows: Shadows.
            blend: Blend w. Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_multi_tone_tint(cls, options: CreateMultiToneTintOptions) -> Effect:
        """Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Multi-Tone Tint` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_multi_tone_tint(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Multi-Tone Tint` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMultiToneTintOptions) else CreateMultiToneTintOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_multi_tone_tint(CreateMultiToneTintRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ociocdl_transform(cls, file: Optional[str], cccId: Optional[str], slopeRed: Optional[float], slopeGreen: Optional[float], slopeBlue: Optional[float], offsetRed: Optional[float], offsetGreen: Optional[float], offsetBlue: Optional[float], powerRed: Optional[float], powerGreen: Optional[float], powerBlue: Optional[float], saturation: Optional[float], style: Optional[int], direction: Optional[int]) -> Effect:
        """Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            file: File.
            cccId: CCC ID.
            slopeRed: Slope Red [range 0..100].
            slopeGreen: Slope Green [range 0..100].
            slopeBlue: Slope Blue [range 0..100].
            offsetRed: Offset Red [range -100..100].
            offsetGreen: Offset Green [range -100..100].
            offsetBlue: Offset Blue [range -100..100].
            powerRed: Power Red [range 0..100].
            powerGreen: Power Green [range 0..100].
            powerBlue: Power Blue [range 0..100].
            saturation: Saturation [range 0..100].
            style: Style (0: ASC CDL v1.2, 1: No Clamp).
            direction: Direction (0: Forward, 1: Inverse).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ociocdl_transform(cls, options: CreateOCIOCDLTransformOptions) -> Effect:
        """Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `OCIO CDL Transform` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ociocdl_transform(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `OCIO CDL Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOCIOCDLTransformOptions) else CreateOCIOCDLTransformOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_ociocdl_transform(CreateOCIOCDLTransformRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ocio_color_space_transform(cls, config: Optional[int], configFile: Optional[str], source: Optional[int], sourceName: Optional[str], destination: Optional[int], destinationName: Optional[str], direction: Optional[int]) -> Effect:
        """Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            config: Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
            configFile: Config File (.ocio).
            source: Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
            sourceName: Source (config name).
            destination: Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
            destinationName: Destination (config name).
            direction: Direction (0: Forward, 1: Inverse).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ocio_color_space_transform(cls, options: CreateOCIOColorSpaceTransformOptions) -> Effect:
        """Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `OCIO Color Space Transform` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ocio_color_space_transform(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `OCIO Color Space Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOCIOColorSpaceTransformOptions) else CreateOCIOColorSpaceTransformOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_ocio_color_space_transform(CreateOCIOColorSpaceTransformRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ocio_display_transform(cls, config: Optional[int], configFile: Optional[str], source: Optional[int], sourceName: Optional[str], display: Optional[int], displayName: Optional[str], view: Optional[int], viewName: Optional[str], direction: Optional[int]) -> Effect:
        """Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            config: Configuration (0: Built-in (EffectCraft minimal), 1: Custom (.ocio file)).
            configFile: Config File (.ocio).
            source: Input Color Space (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
            sourceName: Source (config name).
            display: Display Device (0: sRGB, 1: Rec.1886 Rec.709, 2: Display P3, 3: Rec.2100-PQ).
            displayName: Display (config name).
            view: View Transform (0: Standard, 1: Tone Mapped, 2: Raw).
            viewName: View (config name).
            direction: Direction (0: Forward, 1: Inverse).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ocio_display_transform(cls, options: CreateOCIODisplayTransformOptions) -> Effect:
        """Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `OCIO Display Transform` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ocio_display_transform(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `OCIO Display Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOCIODisplayTransformOptions) else CreateOCIODisplayTransformOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_ocio_display_transform(CreateOCIODisplayTransformRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ocio_file_transform(cls, file: Optional[str], cccId: Optional[str], interpolation: Optional[int], direction: Optional[int]) -> Effect:
        """Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            file: File.
            cccId: CCC ID.
            interpolation: Interpolation (0: Nearest, 1: Linear, 2: Tetrahedral, 3: Best).
            direction: Direction (0: Forward, 1: Inverse).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ocio_file_transform(cls, options: CreateOCIOFileTransformOptions) -> Effect:
        """Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `OCIO File Transform` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ocio_file_transform(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `OCIO File Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOCIOFileTransformOptions) else CreateOCIOFileTransformOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_ocio_file_transform(CreateOCIOFileTransformRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ocio_look_transform(cls, config: Optional[int], source: Optional[int], destination: Optional[int], look: Optional[int], looks: Optional[str], direction: Optional[int]) -> Effect:
        """Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            config: Configuration (0: Built-in (EffectCraft minimal)).
            source: Source (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
            destination: Destination (0: ACES2065-1, 1: ACEScg, 2: ACEScct, 3: Linear Rec.709 (sRGB), 4: sRGB, 5: Gamma 2.4 Rec.709, 6: Linear Rec.2020, 7: Gamma 2.4 Rec.2020, 8: Linear P3-D65, 9: Display P3, 10: CIE-XYZ-D65, 11: Raw).
            look: Look (0: None, 1: Warm, 2: Cool, 3: High Contrast, 4: Low Contrast, 5: Desaturated, 6: Vivid).
            looks: Looks.
            direction: Direction (0: Forward, 1: Inverse).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ocio_look_transform(cls, options: CreateOCIOLookTransformOptions) -> Effect:
        """Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `OCIO Look Transform` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ocio_look_transform(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `OCIO Look Transform` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOCIOLookTransformOptions) else CreateOCIOLookTransformOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_ocio_look_transform(CreateOCIOLookTransformRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ps_arbitrary_map(cls, phase: Optional[float], applyPhaseMapToAlpha: Optional[bool]) -> Effect:
        """Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            phase: Phase [range -1000..1000].
            applyPhaseMapToAlpha: Apply Phase Map To Alpha.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ps_arbitrary_map(cls, options: CreatePSArbitraryMapOptions) -> Effect:
        """Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `PS Arbitrary Map` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ps_arbitrary_map(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `PS Arbitrary Map` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePSArbitraryMapOptions) else CreatePSArbitraryMapOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_ps_arbitrary_map(CreatePSArbitraryMapRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_photo_filter(cls, filter: Optional[int], color: Optional[Color4], density: Optional[float], preserveLuminosity: Optional[bool]) -> Effect:
        """Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            filter: Filter (0: Warming Filter (85), 1: Warming Filter (LBA), 2: Warming Filter (81), 3: Cooling Filter (80), 4: Cooling Filter (LBB), 5: Cooling Filter (82), 6: Red, 7: Orange, 8: Yellow, 9: Green, 10: Cyan, 11: Blue, 12: Violet, 13: Magenta, 14: Sepia, 15: Deep Red, 16: Deep Blue, 17: Deep Emerald, 18: Deep Yellow, 19: Underwater, 20: Custom).
            color: Color.
            density: Density [range 0..100].
            preserveLuminosity: Preserve Luminosity.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_photo_filter(cls, options: CreatePhotoFilterOptions) -> Effect:
        """Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Photo Filter` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_photo_filter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Photo Filter` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePhotoFilterOptions) else CreatePhotoFilterOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_photo_filter(CreatePhotoFilterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_selective_color(cls, method: Optional[int], colors: Optional[int], detailsRedsRedsCyan: Optional[float], detailsRedsRedsMagenta: Optional[float], detailsRedsRedsYellow: Optional[float], detailsRedsRedsBlack: Optional[float], detailsYellowsYellowsCyan: Optional[float], detailsYellowsYellowsMagenta: Optional[float], detailsYellowsYellowsYellow: Optional[float], detailsYellowsYellowsBlack: Optional[float], detailsGreensGreensCyan: Optional[float], detailsGreensGreensMagenta: Optional[float], detailsGreensGreensYellow: Optional[float], detailsGreensGreensBlack: Optional[float], detailsCyansCyansCyan: Optional[float], detailsCyansCyansMagenta: Optional[float], detailsCyansCyansYellow: Optional[float], detailsCyansCyansBlack: Optional[float], detailsBluesBluesCyan: Optional[float], detailsBluesBluesMagenta: Optional[float], detailsBluesBluesYellow: Optional[float], detailsBluesBluesBlack: Optional[float], detailsMagentasMagentasCyan: Optional[float], detailsMagentasMagentasMagenta: Optional[float], detailsMagentasMagentasYellow: Optional[float], detailsMagentasMagentasBlack: Optional[float], detailsWhitesWhitesCyan: Optional[float], detailsWhitesWhitesMagenta: Optional[float], detailsWhitesWhitesYellow: Optional[float], detailsWhitesWhitesBlack: Optional[float], detailsNeutralsNeutralsCyan: Optional[float], detailsNeutralsNeutralsMagenta: Optional[float], detailsNeutralsNeutralsYellow: Optional[float], detailsNeutralsNeutralsBlack: Optional[float], detailsBlacksBlacksCyan: Optional[float], detailsBlacksBlacksMagenta: Optional[float], detailsBlacksBlacksYellow: Optional[float], detailsBlacksBlacksBlack: Optional[float]) -> Effect:
        """Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            method: Method (0: Relative, 1: Absolute).
            colors: Colors (0: Reds, 1: Yellows, 2: Greens, 3: Cyans, 4: Blues, 5: Magentas, 6: Whites, 7: Neutrals, 8: Blacks).
            detailsRedsRedsCyan: Reds Cyan [range -100..100].
            detailsRedsRedsMagenta: Reds Magenta [range -100..100].
            detailsRedsRedsYellow: Reds Yellow [range -100..100].
            detailsRedsRedsBlack: Reds Black [range -100..100].
            detailsYellowsYellowsCyan: Yellows Cyan [range -100..100].
            detailsYellowsYellowsMagenta: Yellows Magenta [range -100..100].
            detailsYellowsYellowsYellow: Yellows Yellow [range -100..100].
            detailsYellowsYellowsBlack: Yellows Black [range -100..100].
            detailsGreensGreensCyan: Greens Cyan [range -100..100].
            detailsGreensGreensMagenta: Greens Magenta [range -100..100].
            detailsGreensGreensYellow: Greens Yellow [range -100..100].
            detailsGreensGreensBlack: Greens Black [range -100..100].
            detailsCyansCyansCyan: Cyans Cyan [range -100..100].
            detailsCyansCyansMagenta: Cyans Magenta [range -100..100].
            detailsCyansCyansYellow: Cyans Yellow [range -100..100].
            detailsCyansCyansBlack: Cyans Black [range -100..100].
            detailsBluesBluesCyan: Blues Cyan [range -100..100].
            detailsBluesBluesMagenta: Blues Magenta [range -100..100].
            detailsBluesBluesYellow: Blues Yellow [range -100..100].
            detailsBluesBluesBlack: Blues Black [range -100..100].
            detailsMagentasMagentasCyan: Magentas Cyan [range -100..100].
            detailsMagentasMagentasMagenta: Magentas Magenta [range -100..100].
            detailsMagentasMagentasYellow: Magentas Yellow [range -100..100].
            detailsMagentasMagentasBlack: Magentas Black [range -100..100].
            detailsWhitesWhitesCyan: Whites Cyan [range -100..100].
            detailsWhitesWhitesMagenta: Whites Magenta [range -100..100].
            detailsWhitesWhitesYellow: Whites Yellow [range -100..100].
            detailsWhitesWhitesBlack: Whites Black [range -100..100].
            detailsNeutralsNeutralsCyan: Neutrals Cyan [range -100..100].
            detailsNeutralsNeutralsMagenta: Neutrals Magenta [range -100..100].
            detailsNeutralsNeutralsYellow: Neutrals Yellow [range -100..100].
            detailsNeutralsNeutralsBlack: Neutrals Black [range -100..100].
            detailsBlacksBlacksCyan: Blacks Cyan [range -100..100].
            detailsBlacksBlacksMagenta: Blacks Magenta [range -100..100].
            detailsBlacksBlacksYellow: Blacks Yellow [range -100..100].
            detailsBlacksBlacksBlack: Blacks Black [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_selective_color(cls, options: CreateSelectiveColorOptions) -> Effect:
        """Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Selective Color` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_selective_color(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Selective Color` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateSelectiveColorOptions) else CreateSelectiveColorOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_selective_color(CreateSelectiveColorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_shadow_highlight(cls, autoAmounts: Optional[bool], shadowAmount: Optional[float], highlightAmount: Optional[float], temporalSmoothing: Optional[float], sceneDetect: Optional[bool], moreOptionsShadowTonalWidth: Optional[float], moreOptionsShadowRadius: Optional[float], moreOptionsHighlightTonalWidth: Optional[float], moreOptionsHighlightRadius: Optional[float], moreOptionsColorCorrection: Optional[float], moreOptionsMidtoneContrast: Optional[float], moreOptionsBlackClip: Optional[float], moreOptionsWhiteClip: Optional[float], blend: Optional[float]) -> Effect:
        """Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            autoAmounts: Auto Amounts.
            shadowAmount: Shadow Amount [range 0..100].
            highlightAmount: Highlight Amount [range 0..100].
            temporalSmoothing: Temporal Smoothing (seconds) [range 0..4].
            sceneDetect: Scene Detect.
            moreOptionsShadowTonalWidth: Shadow Tonal Width [range 0..100].
            moreOptionsShadowRadius: Shadow Radius [range 0..2500].
            moreOptionsHighlightTonalWidth: Highlight Tonal Width [range 0..100].
            moreOptionsHighlightRadius: Highlight Radius [range 0..2500].
            moreOptionsColorCorrection: Color Correction [range -100..100].
            moreOptionsMidtoneContrast: Midtone Contrast [range -100..100].
            moreOptionsBlackClip: Black Clip [range 0..49].
            moreOptionsWhiteClip: White Clip [range 0..49].
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_shadow_highlight(cls, options: CreateShadowHighlightOptions) -> Effect:
        """Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Shadow/Highlight` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_shadow_highlight(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Shadow/Highlight` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateShadowHighlightOptions) else CreateShadowHighlightOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_shadow_highlight(CreateShadowHighlightRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_tint(cls, black: Optional[Color4], white: Optional[Color4], amount: Optional[float]) -> Effect:
        """Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            black: Map Black To.
            white: Map White To.
            amount: Amount to Tint [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_tint(cls, options: CreateTintOptions) -> Effect:
        """Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Tint` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_tint(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Tint` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTintOptions) else CreateTintOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_tint(CreateTintRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_tritone(cls, highlights: Optional[Color4], midtones: Optional[Color4], shadows: Optional[Color4], blend: Optional[float]) -> Effect:
        """Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            highlights: Highlights.
            midtones: Midtones.
            shadows: Shadows.
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_tritone(cls, options: CreateTritoneOptions) -> Effect:
        """Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Tritone` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_tritone(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Tritone` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTritoneOptions) else CreateTritoneOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_tritone(CreateTritoneRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vibrance(cls, vibrance: Optional[float], saturation: Optional[float]) -> Effect:
        """Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            vibrance: Vibrance [range -100..100].
            saturation: Saturation [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vibrance(cls, options: CreateVibranceOptions) -> Effect:
        """Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Vibrance` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vibrance(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Vibrance` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVibranceOptions) else CreateVibranceOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_vibrance(CreateVibranceRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_video_limiter(cls, clipLevel: Optional[int], clipMethod: Optional[int], compressionBeforeClipping: Optional[int], gamutWarning: Optional[bool], gamutWarningColor: Optional[Color4]) -> Effect:
        """Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            clipLevel: Clip Level (0: 90%, 1: 95%, 2: 100%, 3: 105%, 4: 109%).
            clipMethod: Clip Method (0: Luma, 1: Chroma, 2: Smart Limit).
            compressionBeforeClipping: Compression before Clipping (0: None, 1: 3%, 2: 5%, 3: 10%, 4: 20%).
            gamutWarning: Gamut Warning.
            gamutWarningColor: Gamut Warning Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_video_limiter(cls, options: CreateVideoLimiterOptions) -> Effect:
        """Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Video Limiter` Color Correction effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_video_limiter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Video Limiter` Color Correction effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVideoLimiterOptions) else CreateVideoLimiterOptions(*args, **kwargs)
        return ColorCorrectionEffectsAPI(cls._configuration()).create_video_limiter(CreateVideoLimiterRequest(**to_kwargs(options)))
