from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.noise_grain_effects_api import NoiseGrainEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_add_grain_request import CreateAddGrainRequest
from osbtk.models.api.effects.create_curl_noise_request import CreateCurlNoiseRequest
from osbtk.models.api.effects.create_dust_scratches_request import CreateDustScratchesRequest
from osbtk.models.api.effects.create_fractal_noise_request import CreateFractalNoiseRequest
from osbtk.models.api.effects.create_match_grain_request import CreateMatchGrainRequest
from osbtk.models.api.effects.create_median_legacy_request import CreateMedianLegacyRequest
from osbtk.models.api.effects.create_median_request import CreateMedianRequest
from osbtk.models.api.effects.create_noise_alpha_request import CreateNoiseAlphaRequest
from osbtk.models.api.effects.create_noise_hls_auto_request import CreateNoiseHLSAutoRequest
from osbtk.models.api.effects.create_noise_hls_request import CreateNoiseHLSRequest
from osbtk.models.api.effects.create_noise_request import CreateNoiseRequest
from osbtk.models.api.effects.create_remove_grain_request import CreateRemoveGrainRequest
from osbtk.models.api.effects.create_turbulent_noise_request import CreateTurbulentNoiseRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateAddGrainOptions, CreateCurlNoiseOptions, CreateDustScratchesOptions, CreateFractalNoiseOptions, CreateMatchGrainOptions, CreateMedianLegacyOptions, CreateMedianOptions, CreateNoiseAlphaOptions, CreateNoiseHLSAutoOptions, CreateNoiseHLSOptions, CreateNoiseOptions, CreateRemoveGrainOptions, CreateTurbulentNoiseOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class NoiseGrainEffects(ABC):
    """The stateless osb_client `NoiseGrainEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `NoiseGrainEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> NoiseGrainEffectsAPI:
        """Returns the generated `NoiseGrainEffects` API bound to the stateless native bridge."""
        return NoiseGrainEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_add_grain(cls, viewingMode: Optional[int], preset: Optional[int], previewRegionCenter: Optional[Vector2], previewRegionWidth: Optional[float], previewRegionHeight: Optional[float], previewRegionShowBox: Optional[bool], previewRegionBoxColor: Optional[Color4], tweakingIntensity: Optional[float], tweakingSize: Optional[float], tweakingSoftness: Optional[float], tweakingAspectRatio: Optional[float], tweakingChannelIntensitiesRedIntensity: Optional[float], tweakingChannelIntensitiesGreenIntensity: Optional[float], tweakingChannelIntensitiesBlueIntensity: Optional[float], tweakingChannelSizeRedSize: Optional[float], tweakingChannelSizeGreenSize: Optional[float], tweakingChannelSizeBlueSize: Optional[float], colorMonochromatic: Optional[bool], colorSaturation: Optional[float], colorTintAmount: Optional[float], colorTintColor: Optional[Color4], colorRedBalance: Optional[float], colorGreenBalance: Optional[float], colorBlueBalance: Optional[float], applicationBlendingMode: Optional[int], applicationShadows: Optional[float], applicationMidtones: Optional[float], applicationHighlights: Optional[float], applicationMidpoint: Optional[float], applicationChannelBalanceRedShadows: Optional[float], applicationChannelBalanceRedMidtones: Optional[float], applicationChannelBalanceRedHighlights: Optional[float], applicationChannelBalanceGreenShadows: Optional[float], applicationChannelBalanceGreenMidtones: Optional[float], applicationChannelBalanceGreenHighlights: Optional[float], applicationChannelBalanceBlueShadows: Optional[float], applicationChannelBalanceBlueMidtones: Optional[float], applicationChannelBalanceBlueHighlights: Optional[float], animationAnimationSpeed: Optional[float], animationAnimateSmoothly: Optional[bool], animationRandomSeed: Optional[float], blendWithOriginalAmount: Optional[float], blendWithOriginalCombineMatchAndMaskUsing: Optional[int], blendWithOriginalBlurMatte: Optional[float], blendWithOriginalColorMatchingMatchColorUsing: Optional[int], blendWithOriginalColorMatchingMatchingColor: Optional[Color4], blendWithOriginalColorMatchingMatchingTolerance: Optional[float], blendWithOriginalColorMatchingMatchingSoftness: Optional[float], blendWithOriginalColorMatchingInvertMatch: Optional[bool], blendWithOriginalMaskingLayerMaskLayer: Optional[int], blendWithOriginalMaskingLayerMaskingMode: Optional[int], blendWithOriginalMaskingLayerIfMaskSizeDiffers: Optional[int]) -> Effect:
        """Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            viewingMode: Viewing Mode (0: Preview, 1: Blending Matte, 2: Final Output).
            preset: Preset (0: None, 1: Fine 35mm, 2: Coarse 16mm, 3: Vintage 8mm, 4: Video Noise, 5: Monochrome High Speed).
            previewRegionCenter: Center.
            previewRegionWidth: Width [range 1..10000].
            previewRegionHeight: Height [range 1..10000].
            previewRegionShowBox: Show Box.
            previewRegionBoxColor: Box Color.
            tweakingIntensity: Intensity [range 0..100].
            tweakingSize: Size [range 0.05..100].
            tweakingSoftness: Softness [range 0..100].
            tweakingAspectRatio: Aspect Ratio [range 0.05..20].
            tweakingChannelIntensitiesRedIntensity: Red Intensity [range 0..10].
            tweakingChannelIntensitiesGreenIntensity: Green Intensity [range 0..10].
            tweakingChannelIntensitiesBlueIntensity: Blue Intensity [range 0..10].
            tweakingChannelSizeRedSize: Red Size [range 0..10].
            tweakingChannelSizeGreenSize: Green Size [range 0..10].
            tweakingChannelSizeBlueSize: Blue Size [range 0..10].
            colorMonochromatic: Monochromatic.
            colorSaturation: Saturation [range 0..10].
            colorTintAmount: Tint Amount [range 0..1].
            colorTintColor: Tint Color.
            colorRedBalance: Red Balance [range 0..10].
            colorGreenBalance: Green Balance [range 0..10].
            colorBlueBalance: Blue Balance [range 0..10].
            applicationBlendingMode: Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
            applicationShadows: Shadows [range 0..10].
            applicationMidtones: Midtones [range 0..10].
            applicationHighlights: Highlights [range 0..10].
            applicationMidpoint: Midpoint [range 0..1].
            applicationChannelBalanceRedShadows: Red Shadows [range 0..10].
            applicationChannelBalanceRedMidtones: Red Midtones [range 0..10].
            applicationChannelBalanceRedHighlights: Red Highlights [range 0..10].
            applicationChannelBalanceGreenShadows: Green Shadows [range 0..10].
            applicationChannelBalanceGreenMidtones: Green Midtones [range 0..10].
            applicationChannelBalanceGreenHighlights: Green Highlights [range 0..10].
            applicationChannelBalanceBlueShadows: Blue Shadows [range 0..10].
            applicationChannelBalanceBlueMidtones: Blue Midtones [range 0..10].
            applicationChannelBalanceBlueHighlights: Blue Highlights [range 0..10].
            animationAnimationSpeed: Animation Speed [range 0..100].
            animationAnimateSmoothly: Animate Smoothly.
            animationRandomSeed: Random Seed [range 0..100000].
            blendWithOriginalAmount: Amount [range 0..100].
            blendWithOriginalCombineMatchAndMaskUsing: Combine Match and Mask Using (0: Add, 1: Multiply).
            blendWithOriginalBlurMatte: Blur Matte [range 0..1000].
            blendWithOriginalColorMatchingMatchColorUsing: Match Color Using (0: RGB, 1: Hue, 2: Chroma).
            blendWithOriginalColorMatchingMatchingColor: Matching Color.
            blendWithOriginalColorMatchingMatchingTolerance: Matching Tolerance [range 0..100].
            blendWithOriginalColorMatchingMatchingSoftness: Matching Softness [range 0..100].
            blendWithOriginalColorMatchingInvertMatch: Invert Match.
            blendWithOriginalMaskingLayerMaskLayer: Mask Layer.
            blendWithOriginalMaskingLayerMaskingMode: Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
            blendWithOriginalMaskingLayerIfMaskSizeDiffers: If Mask Size Differs (0: Center, 1: Stretch to Fit).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_add_grain(cls, options: CreateAddGrainOptions) -> Effect:
        """Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Add Grain` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_add_grain(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Add Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAddGrainOptions) else CreateAddGrainOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_add_grain(CreateAddGrainRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_curl_noise(cls, view: Optional[int], displacementAmount: Optional[float], scale: Optional[float], rotation: Optional[float], offset: Optional[Vector2], complexity: Optional[float], evolution: Optional[float], steps: Optional[float], edgeBehavior: Optional[int], randomSeed: Optional[float]) -> Effect:
        """Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Final Output, 1: Flow Field).
            displacementAmount: Displacement Amount [range -1000..1000].
            scale: Scale [range 1..10000].
            rotation: Rotation.
            offset: Offset Turbulence.
            complexity: Complexity [range 1..20].
            evolution: Evolution.
            steps: Flow Steps [range 1..16].
            edgeBehavior: Edge Behavior (0: Clamp, 1: Wrap).
            randomSeed: Random Seed [range 0..100000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_curl_noise(cls, options: CreateCurlNoiseOptions) -> Effect:
        """Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Curl Noise` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_curl_noise(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Curl Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCurlNoiseOptions) else CreateCurlNoiseOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_curl_noise(CreateCurlNoiseRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_dust_scratches(cls, radius: Optional[float], threshold: Optional[float], operateOnAlpha: Optional[bool]) -> Effect:
        """Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..255].
            threshold: Threshold [range 0..255].
            operateOnAlpha: Operate On Alpha Channel.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_dust_scratches(cls, options: CreateDustScratchesOptions) -> Effect:
        """Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Dust & Scratches` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_dust_scratches(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Dust & Scratches` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDustScratchesOptions) else CreateDustScratchesOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_dust_scratches(CreateDustScratchesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_fractal_noise(cls, fractalType: Optional[int], noiseType: Optional[int], invert: Optional[bool], contrast: Optional[float], brightness: Optional[float], overflow: Optional[int], transformRotation: Optional[float], transformUniformScaling: Optional[bool], transformScale: Optional[float], transformScaleWidth: Optional[float], transformScaleHeight: Optional[float], transformOffset: Optional[Vector2], transformPerspectiveOffset: Optional[bool], complexity: Optional[float], subSettingsSubInfluence: Optional[float], subSettingsSubScaling: Optional[float], subSettingsSubRotation: Optional[float], subSettingsSubOffset: Optional[Vector2], subSettingsCenterSubscale: Optional[bool], evolution: Optional[float], evolutionOptionsCycleEvolution: Optional[bool], evolutionOptionsCycle: Optional[float], evolutionOptionsSeed: Optional[float], opacity: Optional[float], blendingMode: Optional[int], blend: Optional[float]) -> Effect:
        """Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            fractalType: Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
            noiseType: Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
            invert: Invert.
            contrast: Contrast [range 0..10000].
            brightness: Brightness [range -10000..10000].
            overflow: Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
            transformRotation: Rotation.
            transformUniformScaling: Uniform Scaling.
            transformScale: Scale [range 1..10000].
            transformScaleWidth: Scale Width [range 1..10000].
            transformScaleHeight: Scale Height [range 1..10000].
            transformOffset: Offset Turbulence.
            transformPerspectiveOffset: Perspective Offset.
            complexity: Complexity [range 1..20].
            subSettingsSubInfluence: Sub Influence (%) [range 0..100].
            subSettingsSubScaling: Sub Scaling [range 10..10000].
            subSettingsSubRotation: Sub Rotation.
            subSettingsSubOffset: Sub Offset.
            subSettingsCenterSubscale: Center Subscale.
            evolution: Evolution.
            evolutionOptionsCycleEvolution: Cycle Evolution.
            evolutionOptionsCycle: Cycle (in Revolutions) [range 1..1000].
            evolutionOptionsSeed: Random Seed [range 0..100000].
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_fractal_noise(cls, options: CreateFractalNoiseOptions) -> Effect:
        """Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Fractal Noise` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_fractal_noise(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Fractal Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFractalNoiseOptions) else CreateFractalNoiseOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_fractal_noise(CreateFractalNoiseRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_match_grain(cls, viewingMode: Optional[int], noiseSourceLayer: Optional[int], previewRegionCenter: Optional[Vector2], previewRegionWidth: Optional[float], previewRegionHeight: Optional[float], previewRegionShowBox: Optional[bool], previewRegionBoxColor: Optional[Color4], compensateForExistingNoise: Optional[float], tweakingIntensity: Optional[float], tweakingSize: Optional[float], tweakingSoftness: Optional[float], tweakingAspectRatio: Optional[float], tweakingChannelIntensitiesRedIntensity: Optional[float], tweakingChannelIntensitiesGreenIntensity: Optional[float], tweakingChannelIntensitiesBlueIntensity: Optional[float], tweakingChannelSizeRedSize: Optional[float], tweakingChannelSizeGreenSize: Optional[float], tweakingChannelSizeBlueSize: Optional[float], colorMonochromatic: Optional[bool], colorSaturation: Optional[float], colorTintAmount: Optional[float], colorTintColor: Optional[Color4], colorRedBalance: Optional[float], colorGreenBalance: Optional[float], colorBlueBalance: Optional[float], applicationBlendingMode: Optional[int], applicationShadows: Optional[float], applicationMidtones: Optional[float], applicationHighlights: Optional[float], applicationMidpoint: Optional[float], applicationChannelBalanceRedShadows: Optional[float], applicationChannelBalanceRedMidtones: Optional[float], applicationChannelBalanceRedHighlights: Optional[float], applicationChannelBalanceGreenShadows: Optional[float], applicationChannelBalanceGreenMidtones: Optional[float], applicationChannelBalanceGreenHighlights: Optional[float], applicationChannelBalanceBlueShadows: Optional[float], applicationChannelBalanceBlueMidtones: Optional[float], applicationChannelBalanceBlueHighlights: Optional[float], samplingSourceFrame: Optional[float], samplingNumberOfSamples: Optional[float], samplingSampleSize: Optional[float], samplingSampleBoxColor: Optional[Color4], samplingSamplingProcess: Optional[int], samplingNoiseSamplePointsPoint1: Optional[Vector2], samplingNoiseSamplePointsPoint2: Optional[Vector2], samplingNoiseSamplePointsPoint3: Optional[Vector2], samplingNoiseSamplePointsPoint4: Optional[Vector2], samplingNoiseSamplePointsPoint5: Optional[Vector2], samplingNoiseSamplePointsPoint6: Optional[Vector2], samplingNoiseSamplePointsPoint7: Optional[Vector2], samplingNoiseSamplePointsPoint8: Optional[Vector2], samplingNoiseSamplePointsPoint9: Optional[Vector2], samplingNoiseSamplePointsPoint10: Optional[Vector2], samplingIntensityIntensity1: Optional[float], samplingIntensityIntensity2: Optional[float], samplingIntensityIntensity3: Optional[float], samplingIntensityIntensity4: Optional[float], samplingIntensityIntensity5: Optional[float], samplingIntensityIntensity6: Optional[float], samplingIntensityIntensity7: Optional[float], samplingIntensityIntensity8: Optional[float], samplingIntensityIntensity9: Optional[float], samplingIntensityIntensity10: Optional[float], animationAnimationSpeed: Optional[float], animationAnimateSmoothly: Optional[bool], animationRandomSeed: Optional[float], blendWithOriginalAmount: Optional[float], blendWithOriginalCombineMatchAndMaskUsing: Optional[int], blendWithOriginalBlurMatte: Optional[float], blendWithOriginalColorMatchingMatchColorUsing: Optional[int], blendWithOriginalColorMatchingMatchingColor: Optional[Color4], blendWithOriginalColorMatchingMatchingTolerance: Optional[float], blendWithOriginalColorMatchingMatchingSoftness: Optional[float], blendWithOriginalColorMatchingInvertMatch: Optional[bool], blendWithOriginalMaskingLayerMaskLayer: Optional[int], blendWithOriginalMaskingLayerMaskingMode: Optional[int], blendWithOriginalMaskingLayerIfMaskSizeDiffers: Optional[int]) -> Effect:
        """Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            viewingMode: Viewing Mode (0: Preview, 1: Noise Samples, 2: Compensation Samples, 3: Blending Matte, 4: Final Output).
            noiseSourceLayer: Noise Source Layer.
            previewRegionCenter: Center.
            previewRegionWidth: Width [range 1..10000].
            previewRegionHeight: Height [range 1..10000].
            previewRegionShowBox: Show Box.
            previewRegionBoxColor: Box Color.
            compensateForExistingNoise: Compensate for Existing Noise [range 0..100].
            tweakingIntensity: Intensity [range 0..100].
            tweakingSize: Size [range 0.05..100].
            tweakingSoftness: Softness [range 0..100].
            tweakingAspectRatio: Aspect Ratio [range 0.05..20].
            tweakingChannelIntensitiesRedIntensity: Red Intensity [range 0..10].
            tweakingChannelIntensitiesGreenIntensity: Green Intensity [range 0..10].
            tweakingChannelIntensitiesBlueIntensity: Blue Intensity [range 0..10].
            tweakingChannelSizeRedSize: Red Size [range 0..10].
            tweakingChannelSizeGreenSize: Green Size [range 0..10].
            tweakingChannelSizeBlueSize: Blue Size [range 0..10].
            colorMonochromatic: Monochromatic.
            colorSaturation: Saturation [range 0..10].
            colorTintAmount: Tint Amount [range 0..1].
            colorTintColor: Tint Color.
            colorRedBalance: Red Balance [range 0..10].
            colorGreenBalance: Green Balance [range 0..10].
            colorBlueBalance: Blue Balance [range 0..10].
            applicationBlendingMode: Blending Mode (0: Film, 1: Multiply, 2: Add, 3: Screen, 4: Overlay).
            applicationShadows: Shadows [range 0..10].
            applicationMidtones: Midtones [range 0..10].
            applicationHighlights: Highlights [range 0..10].
            applicationMidpoint: Midpoint [range 0..1].
            applicationChannelBalanceRedShadows: Red Shadows [range 0..10].
            applicationChannelBalanceRedMidtones: Red Midtones [range 0..10].
            applicationChannelBalanceRedHighlights: Red Highlights [range 0..10].
            applicationChannelBalanceGreenShadows: Green Shadows [range 0..10].
            applicationChannelBalanceGreenMidtones: Green Midtones [range 0..10].
            applicationChannelBalanceGreenHighlights: Green Highlights [range 0..10].
            applicationChannelBalanceBlueShadows: Blue Shadows [range 0..10].
            applicationChannelBalanceBlueMidtones: Blue Midtones [range 0..10].
            applicationChannelBalanceBlueHighlights: Blue Highlights [range 0..10].
            samplingSourceFrame: Source Frame [range -1..100000].
            samplingNumberOfSamples: Number of Samples [range 1..500].
            samplingSampleSize: Sample Size [range 3..64].
            samplingSampleBoxColor: Sample Box Color.
            samplingSamplingProcess: Sampling Process (0: Automatic, 1: Manual).
            samplingNoiseSamplePointsPoint1: 1.
            samplingNoiseSamplePointsPoint2: 2.
            samplingNoiseSamplePointsPoint3: 3.
            samplingNoiseSamplePointsPoint4: 4.
            samplingNoiseSamplePointsPoint5: 5.
            samplingNoiseSamplePointsPoint6: 6.
            samplingNoiseSamplePointsPoint7: 7.
            samplingNoiseSamplePointsPoint8: 8.
            samplingNoiseSamplePointsPoint9: 9.
            samplingNoiseSamplePointsPoint10: 10.
            samplingIntensityIntensity1: 1 [range 0..10].
            samplingIntensityIntensity2: 2 [range 0..10].
            samplingIntensityIntensity3: 3 [range 0..10].
            samplingIntensityIntensity4: 4 [range 0..10].
            samplingIntensityIntensity5: 5 [range 0..10].
            samplingIntensityIntensity6: 6 [range 0..10].
            samplingIntensityIntensity7: 7 [range 0..10].
            samplingIntensityIntensity8: 8 [range 0..10].
            samplingIntensityIntensity9: 9 [range 0..10].
            samplingIntensityIntensity10: 10 [range 0..10].
            animationAnimationSpeed: Animation Speed [range 0..100].
            animationAnimateSmoothly: Animate Smoothly.
            animationRandomSeed: Random Seed [range 0..100000].
            blendWithOriginalAmount: Amount [range 0..100].
            blendWithOriginalCombineMatchAndMaskUsing: Combine Match and Mask Using (0: Add, 1: Multiply).
            blendWithOriginalBlurMatte: Blur Matte [range 0..1000].
            blendWithOriginalColorMatchingMatchColorUsing: Match Color Using (0: RGB, 1: Hue, 2: Chroma).
            blendWithOriginalColorMatchingMatchingColor: Matching Color.
            blendWithOriginalColorMatchingMatchingTolerance: Matching Tolerance [range 0..100].
            blendWithOriginalColorMatchingMatchingSoftness: Matching Softness [range 0..100].
            blendWithOriginalColorMatchingInvertMatch: Invert Match.
            blendWithOriginalMaskingLayerMaskLayer: Mask Layer.
            blendWithOriginalMaskingLayerMaskingMode: Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
            blendWithOriginalMaskingLayerIfMaskSizeDiffers: If Mask Size Differs (0: Center, 1: Stretch to Fit).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_match_grain(cls, options: CreateMatchGrainOptions) -> Effect:
        """Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Match Grain` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_match_grain(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Match Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMatchGrainOptions) else CreateMatchGrainOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_match_grain(CreateMatchGrainRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_median(cls, radius: Optional[float], operateOnAlpha: Optional[bool]) -> Effect:
        """Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..255].
            operateOnAlpha: Operate On Alpha Channel.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_median(cls, options: CreateMedianOptions) -> Effect:
        """Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Median` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_median(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Median` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMedianOptions) else CreateMedianOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_median(CreateMedianRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_median_legacy(cls, radius: Optional[float], operateOnAlphaChannel: Optional[bool]) -> Effect:
        """Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            radius: Radius [range 0..255].
            operateOnAlphaChannel: Operate On Alpha Channel.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_median_legacy(cls, options: CreateMedianLegacyOptions) -> Effect:
        """Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Median (Legacy)` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_median_legacy(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Median (Legacy)` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateMedianLegacyOptions) else CreateMedianLegacyOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_median_legacy(CreateMedianLegacyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_noise(cls, amount: Optional[float], color: Optional[bool], clip: Optional[bool]) -> Effect:
        """Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Amount of Noise [range 0..100].
            color: Use Color Noise.
            clip: Clip Result Values.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_noise(cls, options: CreateNoiseOptions) -> Effect:
        """Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Noise` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_noise(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateNoiseOptions) else CreateNoiseOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_noise(CreateNoiseRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_noise_alpha(cls, noise: Optional[int], amount: Optional[float], originalAlpha: Optional[int], overflow: Optional[int], randomSeed: Optional[float], noisePhase: Optional[float], noiseOptionsCycleNoise: Optional[bool], noiseOptionsCycle: Optional[float]) -> Effect:
        """Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            noise: Noise (0: Uniform Random, 1: Squared Random, 2: Uniform Animation, 3: Squared Animation).
            amount: Amount [range 0..100].
            originalAlpha: Original Alpha (0: Add, 1: Clamp, 2: Scale, 3: Edges).
            overflow: Overflow (0: Clip, 1: Wrap Back, 2: Wrap).
            randomSeed: Random Seed [range 0..100000].
            noisePhase: Noise Phase.
            noiseOptionsCycleNoise: Cycle Noise.
            noiseOptionsCycle: Cycle [range 1..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_noise_alpha(cls, options: CreateNoiseAlphaOptions) -> Effect:
        """Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Noise Alpha` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_noise_alpha(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Noise Alpha` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateNoiseAlphaOptions) else CreateNoiseAlphaOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_noise_alpha(CreateNoiseAlphaRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_noise_hls(cls, noise: Optional[int], hue: Optional[float], lightness: Optional[float], saturation: Optional[float], grainSize: Optional[float], noisePhase: Optional[float]) -> Effect:
        """Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            noise: Noise (0: Uniform, 1: Squared, 2: Grain).
            hue: Hue [range 0..1000].
            lightness: Lightness [range 0..1000].
            saturation: Saturation [range 0..1000].
            grainSize: Grain Size [range 0..100].
            noisePhase: Noise Phase.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_noise_hls(cls, options: CreateNoiseHLSOptions) -> Effect:
        """Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Noise HLS` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_noise_hls(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Noise HLS` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateNoiseHLSOptions) else CreateNoiseHLSOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_noise_hls(CreateNoiseHLSRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_noise_hls_auto(cls, noise: Optional[int], hue: Optional[float], lightness: Optional[float], saturation: Optional[float], grainSize: Optional[float], noiseAnimationSpeed: Optional[float]) -> Effect:
        """Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            noise: Noise (0: Uniform, 1: Squared, 2: Grain).
            hue: Hue [range 0..1000].
            lightness: Lightness [range 0..1000].
            saturation: Saturation [range 0..1000].
            grainSize: Grain Size [range 0..100].
            noiseAnimationSpeed: Noise Animation Speed [range 0..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_noise_hls_auto(cls, options: CreateNoiseHLSAutoOptions) -> Effect:
        """Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Noise HLS Auto` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_noise_hls_auto(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Noise HLS Auto` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateNoiseHLSAutoOptions) else CreateNoiseHLSAutoOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_noise_hls_auto(CreateNoiseHLSAutoRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_remove_grain(cls, viewingMode: Optional[int], previewRegionCenter: Optional[Vector2], previewRegionWidth: Optional[float], previewRegionHeight: Optional[float], previewRegionShowBox: Optional[bool], previewRegionBoxColor: Optional[Color4], noiseReductionSettingsNoiseReduction: Optional[float], noiseReductionSettingsPasses: Optional[float], noiseReductionSettingsMode: Optional[int], noiseReductionSettingsChannelNoiseReductionRedNoiseReduction: Optional[float], noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction: Optional[float], noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction: Optional[float], fineTuningChromaSuppression: Optional[float], fineTuningTexture: Optional[float], fineTuningNoiseSizeBias: Optional[float], fineTuningCleanSolidAreas: Optional[float], temporalFilteringEnabled: Optional[bool], temporalFilteringAmount: Optional[float], temporalFilteringMotionSensitivity: Optional[float], unsharpMaskAmount: Optional[float], unsharpMaskRadius: Optional[float], unsharpMaskThreshold: Optional[float], samplingSourceFrame: Optional[float], samplingNumberOfSamples: Optional[float], samplingSampleSize: Optional[float], samplingSampleBoxColor: Optional[Color4], samplingSamplingProcess: Optional[int], samplingNoiseSamplePointsPoint1: Optional[Vector2], samplingNoiseSamplePointsPoint2: Optional[Vector2], samplingNoiseSamplePointsPoint3: Optional[Vector2], samplingNoiseSamplePointsPoint4: Optional[Vector2], samplingNoiseSamplePointsPoint5: Optional[Vector2], samplingNoiseSamplePointsPoint6: Optional[Vector2], samplingNoiseSamplePointsPoint7: Optional[Vector2], samplingNoiseSamplePointsPoint8: Optional[Vector2], samplingNoiseSamplePointsPoint9: Optional[Vector2], samplingNoiseSamplePointsPoint10: Optional[Vector2], blendWithOriginalAmount: Optional[float], blendWithOriginalCombineMatchAndMaskUsing: Optional[int], blendWithOriginalBlurMatte: Optional[float], blendWithOriginalColorMatchingMatchColorUsing: Optional[int], blendWithOriginalColorMatchingMatchingColor: Optional[Color4], blendWithOriginalColorMatchingMatchingTolerance: Optional[float], blendWithOriginalColorMatchingMatchingSoftness: Optional[float], blendWithOriginalColorMatchingInvertMatch: Optional[bool], blendWithOriginalMaskingLayerMaskLayer: Optional[int], blendWithOriginalMaskingLayerMaskingMode: Optional[int], blendWithOriginalMaskingLayerIfMaskSizeDiffers: Optional[int]) -> Effect:
        """Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            viewingMode: Viewing Mode (0: Preview, 1: Noise Samples, 2: Blending Matte, 3: Final Output).
            previewRegionCenter: Center.
            previewRegionWidth: Width [range 1..10000].
            previewRegionHeight: Height [range 1..10000].
            previewRegionShowBox: Show Box.
            previewRegionBoxColor: Box Color.
            noiseReductionSettingsNoiseReduction: Noise Reduction [range 0..100].
            noiseReductionSettingsPasses: Passes [range 1..8].
            noiseReductionSettingsMode: Mode (0: Multichannel, 1: Single Channel).
            noiseReductionSettingsChannelNoiseReductionRedNoiseReduction: Red Noise Reduction [range 0..100].
            noiseReductionSettingsChannelNoiseReductionGreenNoiseReduction: Green Noise Reduction [range 0..100].
            noiseReductionSettingsChannelNoiseReductionBlueNoiseReduction: Blue Noise Reduction [range 0..100].
            fineTuningChromaSuppression: Chroma Suppression [range 0..10].
            fineTuningTexture: Texture [range 0..1].
            fineTuningNoiseSizeBias: Noise Size Bias [range -1..1].
            fineTuningCleanSolidAreas: Clean Solid Areas [range 0..1].
            temporalFilteringEnabled: Enabled.
            temporalFilteringAmount: Amount [range 0..100].
            temporalFilteringMotionSensitivity: Motion Sensitivity [range 0..1].
            unsharpMaskAmount: Amount [range 0..500].
            unsharpMaskRadius: Radius [range 0.1..100].
            unsharpMaskThreshold: Threshold [range 0..255].
            samplingSourceFrame: Source Frame [range -1..100000].
            samplingNumberOfSamples: Number of Samples [range 1..500].
            samplingSampleSize: Sample Size [range 3..256].
            samplingSampleBoxColor: Sample Box Color.
            samplingSamplingProcess: Sampling Process (0: Automatic, 1: Manual).
            samplingNoiseSamplePointsPoint1: 1.
            samplingNoiseSamplePointsPoint2: 2.
            samplingNoiseSamplePointsPoint3: 3.
            samplingNoiseSamplePointsPoint4: 4.
            samplingNoiseSamplePointsPoint5: 5.
            samplingNoiseSamplePointsPoint6: 6.
            samplingNoiseSamplePointsPoint7: 7.
            samplingNoiseSamplePointsPoint8: 8.
            samplingNoiseSamplePointsPoint9: 9.
            samplingNoiseSamplePointsPoint10: 10.
            blendWithOriginalAmount: Amount [range 0..100].
            blendWithOriginalCombineMatchAndMaskUsing: Combine Match and Mask Using (0: Add, 1: Multiply).
            blendWithOriginalBlurMatte: Blur Matte [range 0..1000].
            blendWithOriginalColorMatchingMatchColorUsing: Match Color Using (0: RGB, 1: Hue, 2: Chroma).
            blendWithOriginalColorMatchingMatchingColor: Matching Color.
            blendWithOriginalColorMatchingMatchingTolerance: Matching Tolerance [range 0..100].
            blendWithOriginalColorMatchingMatchingSoftness: Matching Softness [range 0..100].
            blendWithOriginalColorMatchingInvertMatch: Invert Match.
            blendWithOriginalMaskingLayerMaskLayer: Mask Layer.
            blendWithOriginalMaskingLayerMaskingMode: Masking Mode (0: Luminance, 1: Inverted Luminance, 2: Alpha, 3: Inverted Alpha).
            blendWithOriginalMaskingLayerIfMaskSizeDiffers: If Mask Size Differs (0: Center, 1: Stretch to Fit).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_remove_grain(cls, options: CreateRemoveGrainOptions) -> Effect:
        """Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Remove Grain` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_remove_grain(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Remove Grain` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRemoveGrainOptions) else CreateRemoveGrainOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_remove_grain(CreateRemoveGrainRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_turbulent_noise(cls, fractalType: Optional[int], noiseType: Optional[int], invert: Optional[bool], contrast: Optional[float], brightness: Optional[float], overflow: Optional[int], transformRotation: Optional[float], transformUniformScaling: Optional[bool], transformScale: Optional[float], transformScaleWidth: Optional[float], transformScaleHeight: Optional[float], transformOffset: Optional[Vector2], transformPerspectiveOffset: Optional[bool], complexity: Optional[float], subSettingsSubInfluence: Optional[float], subSettingsSubScaling: Optional[float], evolution: Optional[float], evolutionOptionsTurbulenceFactor: Optional[float], evolutionOptionsRandomSeed: Optional[float], opacity: Optional[float], blendingMode: Optional[int], blend: Optional[float]) -> Effect:
        """Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            fractalType: Fractal Type (0: Basic, 1: Turbulent Smooth, 2: Turbulent Basic, 3: Turbulent Sharp, 4: Dynamic, 5: Dynamic Twist, 6: Dynamic Progressive, 7: Max, 8: Strings).
            noiseType: Noise Type (0: Block, 1: Linear, 2: Soft Linear, 3: Spline).
            invert: Invert.
            contrast: Contrast [range 0..10000].
            brightness: Brightness [range -10000..10000].
            overflow: Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back, 3: Allow HDR Results).
            transformRotation: Rotation.
            transformUniformScaling: Uniform Scaling.
            transformScale: Scale [range 1..10000].
            transformScaleWidth: Scale Width [range 1..10000].
            transformScaleHeight: Scale Height [range 1..10000].
            transformOffset: Offset Turbulence.
            transformPerspectiveOffset: Perspective Offset.
            complexity: Complexity [range 1..20].
            subSettingsSubInfluence: Sub Influence (%) [range 0..100].
            subSettingsSubScaling: Sub Scaling [range 10..10000].
            evolution: Evolution.
            evolutionOptionsTurbulenceFactor: Turbulence Factor [range 0..10].
            evolutionOptionsRandomSeed: Random Seed [range 0..100000].
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Stencil Luma, 20: Silhouette Alpha, 21: Silhouette Luma, 22: Alpha Add, 23: Luminescent Premul).
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_turbulent_noise(cls, options: CreateTurbulentNoiseOptions) -> Effect:
        """Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Turbulent Noise` Noise & Grain effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_turbulent_noise(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Turbulent Noise` Noise & Grain effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTurbulentNoiseOptions) else CreateTurbulentNoiseOptions(*args, **kwargs)
        return NoiseGrainEffectsAPI(cls._configuration()).create_turbulent_noise(CreateTurbulentNoiseRequest(**to_kwargs(options)))
