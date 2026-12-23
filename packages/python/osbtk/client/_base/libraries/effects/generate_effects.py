from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.generate_effects_api import GenerateEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create4_color_gradient_request import Create4ColorGradientRequest
from osbtk.models.api.effects.create_advanced_lightning_request import CreateAdvancedLightningRequest
from osbtk.models.api.effects.create_audio_spectrum_request import CreateAudioSpectrumRequest
from osbtk.models.api.effects.create_audio_waveform_request import CreateAudioWaveformRequest
from osbtk.models.api.effects.create_beam_request import CreateBeamRequest
from osbtk.models.api.effects.create_cell_pattern_request import CreateCellPatternRequest
from osbtk.models.api.effects.create_checkerboard_request import CreateCheckerboardRequest
from osbtk.models.api.effects.create_circle_request import CreateCircleRequest
from osbtk.models.api.effects.create_ellipse_request import CreateEllipseRequest
from osbtk.models.api.effects.create_eyedropper_fill_request import CreateEyedropperFillRequest
from osbtk.models.api.effects.create_fill_request import CreateFillRequest
from osbtk.models.api.effects.create_fractal_request import CreateFractalRequest
from osbtk.models.api.effects.create_gradient_ramp_request import CreateGradientRampRequest
from osbtk.models.api.effects.create_grid_request import CreateGridRequest
from osbtk.models.api.effects.create_lens_flare_request import CreateLensFlareRequest
from osbtk.models.api.effects.create_light_rays_request import CreateLightRaysRequest
from osbtk.models.api.effects.create_light_sweep_request import CreateLightSweepRequest
from osbtk.models.api.effects.create_paint_beads_request import CreatePaintBeadsRequest
from osbtk.models.api.effects.create_paint_bucket_request import CreatePaintBucketRequest
from osbtk.models.api.effects.create_radial_light_burst_request import CreateRadialLightBurstRequest
from osbtk.models.api.effects.create_radio_waves_request import CreateRadioWavesRequest
from osbtk.models.api.effects.create_scribble_request import CreateScribbleRequest
from osbtk.models.api.effects.create_stroke_request import CreateStrokeRequest
from osbtk.models.api.effects.create_vegas_request import CreateVegasRequest
from osbtk.models.api.effects.create_woven_threads_request import CreateWovenThreadsRequest
from osbtk.models.api.effects.create_write_on_request import CreateWriteOnRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import Create4ColorGradientOptions, CreateAdvancedLightningOptions, CreateAudioSpectrumOptions, CreateAudioWaveformOptions, CreateBeamOptions, CreateCellPatternOptions, CreateCheckerboardOptions, CreateCircleOptions, CreateEllipseOptions, CreateEyedropperFillOptions, CreateFillOptions, CreateFractalOptions, CreateGradientRampOptions, CreateGridOptions, CreateLensFlareOptions, CreateLightRaysOptions, CreateLightSweepOptions, CreatePaintBeadsOptions, CreatePaintBucketOptions, CreateRadialLightBurstOptions, CreateRadioWavesOptions, CreateScribbleOptions, CreateStrokeOptions, CreateVegasOptions, CreateWovenThreadsOptions, CreateWriteOnOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class GenerateEffects(ABC):
    """The stateless osb_client `GenerateEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `GenerateEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> GenerateEffectsAPI:
        """Returns the generated `GenerateEffects` API bound to the stateless native bridge."""
        return GenerateEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create4_color_gradient(cls, positionsColorsPoint1: Optional[Vector2], positionsColorsColor1: Optional[Color4], positionsColorsPoint2: Optional[Vector2], positionsColorsColor2: Optional[Color4], positionsColorsPoint3: Optional[Vector2], positionsColorsColor3: Optional[Color4], positionsColorsPoint4: Optional[Vector2], positionsColorsColor4: Optional[Color4], blend: Optional[float], jitter: Optional[float], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            positionsColorsPoint1: Point 1.
            positionsColorsColor1: Color 1.
            positionsColorsPoint2: Point 2.
            positionsColorsColor2: Color 2.
            positionsColorsPoint3: Point 3.
            positionsColorsColor3: Color 3.
            positionsColorsPoint4: Point 4.
            positionsColorsColor4: Color 4.
            blend: Blend [range 1..10000].
            jitter: Jitter [range 0..500].
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create4_color_gradient(cls, options: Create4ColorGradientOptions) -> Effect:
        """Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `4-Color Gradient` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create4_color_gradient(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `4-Color Gradient` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], Create4ColorGradientOptions) else Create4ColorGradientOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create4_color_gradient(Create4ColorGradientRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_advanced_lightning(cls, lightningType: Optional[int], origin: Optional[Vector2], direction: Optional[Vector2], conductivityState: Optional[float], coreSettingsCoreRadius: Optional[float], coreSettingsCoreOpacity: Optional[float], coreSettingsCoreColor: Optional[Color4], glowSettingsGlowRadius: Optional[float], glowSettingsGlowOpacity: Optional[float], glowSettingsGlowColor: Optional[Color4], turbulence: Optional[float], forking: Optional[float], decay: Optional[float], decayMainCore: Optional[bool], alphaObstacle: Optional[float], compositeOnOriginal: Optional[bool], expertSettingsComplexity: Optional[float], expertSettingsMinForkDistance: Optional[float], expertSettingsTerminationThreshold: Optional[float], expertSettingsMainCoreCollisionOnly: Optional[bool], expertSettingsFractalType: Optional[int], expertSettingsCoreDrain: Optional[float], expertSettingsForkStrength: Optional[float], expertSettingsForkVariation: Optional[float]) -> Effect:
        """Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            lightningType: Lightning Type (0: Direction, 1: Strike, 2: Breaking, 3: Bouncy, 4: Omni, 5: Anywhere, 6: Vertical, 7: Two-Way Strike).
            origin: Origin.
            direction: Direction.
            conductivityState: Conductivity State [range 0..100000].
            coreSettingsCoreRadius: Core Radius [range 0..100].
            coreSettingsCoreOpacity: Core Opacity [range 0..100].
            coreSettingsCoreColor: Core Color.
            glowSettingsGlowRadius: Glow Radius [range 0..1000].
            glowSettingsGlowOpacity: Glow Opacity [range 0..100].
            glowSettingsGlowColor: Glow Color.
            turbulence: Turbulence [range 0..10].
            forking: Forking [range 0..100].
            decay: Decay [range 0..1].
            decayMainCore: Decay Main Core.
            alphaObstacle: Alpha Obstacle [range -10..10].
            compositeOnOriginal: Composite On Original.
            expertSettingsComplexity: Complexity [range 1..12].
            expertSettingsMinForkDistance: Min Fork Distance [range 0..1000].
            expertSettingsTerminationThreshold: Termination Threshold [range 0..100].
            expertSettingsMainCoreCollisionOnly: Main Core Collision Only.
            expertSettingsFractalType: Fractal Type (0: Linear, 1: Semi-Linear, 2: Spline).
            expertSettingsCoreDrain: Core Drain [range 0..100].
            expertSettingsForkStrength: Fork Strength [range 0..100].
            expertSettingsForkVariation: Fork Variation [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_advanced_lightning(cls, options: CreateAdvancedLightningOptions) -> Effect:
        """Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Advanced Lightning` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_advanced_lightning(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Advanced Lightning` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAdvancedLightningOptions) else CreateAdvancedLightningOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_advanced_lightning(CreateAdvancedLightningRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_audio_spectrum(cls, audioLayer: Optional[int], startPoint: Optional[Vector2], endPoint: Optional[Vector2], path: Optional[float], usePolarPath: Optional[bool], startFrequency: Optional[float], endFrequency: Optional[float], frequencyBands: Optional[float], maximumHeight: Optional[float], audioDuration: Optional[float], audioOffset: Optional[float], thickness: Optional[float], softness: Optional[float], insideColor: Optional[Color4], outsideColor: Optional[Color4], blendOverlappingColors: Optional[bool], hueInterpolation: Optional[float], dynamicHuePhase: Optional[bool], colorSymmetry: Optional[bool], displayOptions: Optional[int], sideOptions: Optional[int], durationAveraging: Optional[bool], compositeOnOriginal: Optional[bool]) -> Effect:
        """Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            audioLayer: Audio Layer.
            startPoint: Start Point.
            endPoint: End Point.
            path: Path.
            usePolarPath: Use Polar Path.
            startFrequency: Start Frequency [range 1..20000].
            endFrequency: End Frequency [range 1..20000].
            frequencyBands: Frequency bands [range 1..4096].
            maximumHeight: Maximum Height [range 0..10000].
            audioDuration: Audio Duration (milliseconds) [range 1..30000].
            audioOffset: Audio Offset (milliseconds) [range -30000..30000].
            thickness: Thickness [range 0..1000].
            softness: Softness [range 0..100].
            insideColor: Inside Color.
            outsideColor: Outside Color.
            blendOverlappingColors: Blend Overlapping Colors.
            hueInterpolation: Hue Interpolation.
            dynamicHuePhase: Dynamic Hue Phase.
            colorSymmetry: Color Symmetry.
            displayOptions: Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
            sideOptions: Side Options (0: Side A, 1: Side B, 2: Side A & B).
            durationAveraging: Duration Averaging.
            compositeOnOriginal: Composite On Original.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_audio_spectrum(cls, options: CreateAudioSpectrumOptions) -> Effect:
        """Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Audio Spectrum` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_audio_spectrum(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Audio Spectrum` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAudioSpectrumOptions) else CreateAudioSpectrumOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_audio_spectrum(CreateAudioSpectrumRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_audio_waveform(cls, audioLayer: Optional[int], startPoint: Optional[Vector2], endPoint: Optional[Vector2], path: Optional[float], usePolarPath: Optional[bool], displayedSamples: Optional[float], maximumHeight: Optional[float], audioDuration: Optional[float], audioOffset: Optional[float], thickness: Optional[float], softness: Optional[float], randomSeed: Optional[float], insideColor: Optional[Color4], outsideColor: Optional[Color4], waveformOptions: Optional[int], displayOptions: Optional[int], compositeOnOriginal: Optional[bool]) -> Effect:
        """Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            audioLayer: Audio Layer.
            startPoint: Start Point.
            endPoint: End Point.
            path: Path.
            usePolarPath: Use Polar Path.
            displayedSamples: Displayed Samples [range 2..4096].
            maximumHeight: Maximum Height [range 0..10000].
            audioDuration: Audio Duration (milliseconds) [range 1..30000].
            audioOffset: Audio Offset (milliseconds) [range -30000..30000].
            thickness: Thickness [range 0..1000].
            softness: Softness [range 0..100].
            randomSeed: Random Seed (Analog) [range 1..10000].
            insideColor: Inside Color.
            outsideColor: Outside Color.
            waveformOptions: Waveform Options (0: Mono, 1: Left, 2: Right).
            displayOptions: Display Options (0: Digital, 1: Analog lines, 2: Analog dots).
            compositeOnOriginal: Composite On Original.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_audio_waveform(cls, options: CreateAudioWaveformOptions) -> Effect:
        """Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Audio Waveform` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_audio_waveform(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Audio Waveform` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAudioWaveformOptions) else CreateAudioWaveformOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_audio_waveform(CreateAudioWaveformRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_beam(cls, startPoint: Optional[Vector2], endPoint: Optional[Vector2], length: Optional[float], time: Optional[float], startThickness: Optional[float], endThickness: Optional[float], softness: Optional[float], insideColor: Optional[Color4], outsideColor: Optional[Color4], perspective3d: Optional[bool], compositeOnOriginal: Optional[bool]) -> Effect:
        """Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            startPoint: Starting Point.
            endPoint: Ending Point.
            length: Length [range 0..100].
            time: Time [range 0..100].
            startThickness: Starting Thickness [range 0..4000].
            endThickness: Ending Thickness [range 0..4000].
            softness: Softness [range 0..100].
            insideColor: Inside Color.
            outsideColor: Outside Color.
            perspective3d: 3D Perspective.
            compositeOnOriginal: Composite On Original.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_beam(cls, options: CreateBeamOptions) -> Effect:
        """Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Beam` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_beam(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Beam` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateBeamOptions) else CreateBeamOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_beam(CreateBeamRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_cell_pattern(cls, cellPattern: Optional[int], invert: Optional[bool], contrast: Optional[float], overflow: Optional[int], disperse: Optional[float], size: Optional[float], offset: Optional[Vector2], tilingOptionsEnableTiling: Optional[bool], tilingOptionsCellsHorizontal: Optional[float], tilingOptionsCellsVertical: Optional[float], evolution: Optional[float], evolutionOptionsCycleEvolution: Optional[bool], evolutionOptionsCycle: Optional[float], evolutionOptionsRandomSeed: Optional[float]) -> Effect:
        """Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            cellPattern: Cell Pattern (0: Bubbles, 1: Crystals, 2: Plates, 3: Static Plates, 4: Crystallize, 5: Pillow, 6: Crystals HQ, 7: Plates HQ, 8: Static Plates HQ, 9: Crystallize HQ, 10: Mixed Crystals HQ, 11: Tubular).
            invert: Invert.
            contrast: Contrast [range 0..10000].
            overflow: Overflow (0: Clip, 1: Soft Clamp, 2: Wrap Back).
            disperse: Disperse [range 0..1.5].
            size: Size [range 2..4000].
            offset: Offset.
            tilingOptionsEnableTiling: Enable Tiling.
            tilingOptionsCellsHorizontal: Cells Horizontal [range 1..1000].
            tilingOptionsCellsVertical: Cells Vertical [range 1..1000].
            evolution: Evolution.
            evolutionOptionsCycleEvolution: Cycle Evolution.
            evolutionOptionsCycle: Cycle (in Revolutions) [range 1..1000].
            evolutionOptionsRandomSeed: Random Seed [range 0..100000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_cell_pattern(cls, options: CreateCellPatternOptions) -> Effect:
        """Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Cell Pattern` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_cell_pattern(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Cell Pattern` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCellPatternOptions) else CreateCellPatternOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_cell_pattern(CreateCellPatternRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_checkerboard(cls, anchor: Optional[Vector2], sizeFrom: Optional[int], corner: Optional[Vector2], width: Optional[float], height: Optional[float], featherFeatherWidth: Optional[float], featherFeatherHeight: Optional[float], color: Optional[Color4], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            anchor: Anchor.
            sizeFrom: Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
            corner: Corner.
            width: Width [range 1..4000].
            height: Height [range 1..4000].
            featherFeatherWidth: Width [range 0..1000].
            featherFeatherHeight: Height [range 0..1000].
            color: Color.
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_checkerboard(cls, options: CreateCheckerboardOptions) -> Effect:
        """Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Checkerboard` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_checkerboard(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Checkerboard` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCheckerboardOptions) else CreateCheckerboardOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_checkerboard(CreateCheckerboardRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_circle(cls, center: Optional[Vector2], radius: Optional[float], edge: Optional[int], edgeRadius: Optional[float], thickness: Optional[float], featherFeather: Optional[float], featherFeatherInner: Optional[float], invert: Optional[bool], color: Optional[Color4], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            center: Center.
            radius: Radius [range 0..4000].
            edge: Edge (0: None, 1: Edge Radius, 2: Thickness, 3: Thickness * Radius, 4: Thickness & Feather * Radius).
            edgeRadius: Edge Radius [range 0..4000].
            thickness: Thickness [range 0..4000].
            featherFeather: Feather Outer Edge [range 0..1000].
            featherFeatherInner: Feather Inner Edge [range 0..1000].
            invert: Invert Circle.
            color: Color.
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_circle(cls, options: CreateCircleOptions) -> Effect:
        """Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Circle` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_circle(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Circle` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCircleOptions) else CreateCircleOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_circle(CreateCircleRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ellipse(cls, center: Optional[Vector2], width: Optional[float], height: Optional[float], thickness: Optional[float], softness: Optional[float], insideColor: Optional[Color4], outsideColor: Optional[Color4], compositeOnOriginal: Optional[bool]) -> Effect:
        """Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            center: Center.
            width: Width [range 0..30000].
            height: Height [range 0..30000].
            thickness: Thickness [range 0..3000].
            softness: Softness [range 0..100].
            insideColor: Inside Color.
            outsideColor: Outside Color.
            compositeOnOriginal: Composite On Original.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_ellipse(cls, options: CreateEllipseOptions) -> Effect:
        """Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Ellipse` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_ellipse(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Ellipse` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateEllipseOptions) else CreateEllipseOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_ellipse(CreateEllipseRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_eyedropper_fill(cls, samplePoint: Optional[Vector2], sampleRadius: Optional[float], averagePixelColors: Optional[int], maintainOriginalAlpha: Optional[bool], blendWithOriginal: Optional[float]) -> Effect:
        """Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            samplePoint: Sample Point.
            sampleRadius: Sample Radius [range 0..1000].
            averagePixelColors: Average Pixel Colors (0: Skip Empty, 1: All, 2: All Premultiplied, 3: Including Alpha).
            maintainOriginalAlpha: Maintain Original Alpha.
            blendWithOriginal: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_eyedropper_fill(cls, options: CreateEyedropperFillOptions) -> Effect:
        """Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Eyedropper Fill` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_eyedropper_fill(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Eyedropper Fill` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateEyedropperFillOptions) else CreateEyedropperFillOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_eyedropper_fill(CreateEyedropperFillRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_fill(cls, fillMask: Optional[float], allMasks: Optional[bool], color: Optional[Color4], invert: Optional[bool], horizontalFeather: Optional[float], verticalFeather: Optional[float], opacity: Optional[float]) -> Effect:
        """Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            fillMask: Fill Mask.
            allMasks: All Masks.
            color: Color.
            invert: Invert.
            horizontalFeather: Horizontal Feather [range 0..5000].
            verticalFeather: Vertical Feather [range 0..5000].
            opacity: Opacity [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_fill(cls, options: CreateFillOptions) -> Effect:
        """Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Fill` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_fill(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Fill` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFillOptions) else CreateFillOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_fill(CreateFillRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_fractal(cls, setChoice: Optional[int], equation: Optional[int], mandelbrotMandelbrotX: Optional[float], mandelbrotMandelbrotY: Optional[float], mandelbrotMandelbrotMagnification: Optional[float], mandelbrotMandelbrotEscapeLimit: Optional[float], juliaJuliaX: Optional[float], juliaJuliaY: Optional[float], juliaJuliaMagnification: Optional[float], juliaJuliaEscapeLimit: Optional[float], postInversionOffsetPostInversionX: Optional[float], postInversionOffsetPostInversionY: Optional[float], fractalColorOverlay: Optional[bool], fractalColorTransparency: Optional[bool], fractalColorPalette: Optional[int], fractalColorHue: Optional[float], fractalColorCycleSteps: Optional[float], fractalColorCycleOffset: Optional[float], fractalColorEdgeHighlight: Optional[bool], highQualitySettingsSamplingMethod: Optional[int], highQualitySettingsSamplingFactor: Optional[float]) -> Effect:
        """Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            setChoice: Set Choice (0: Mandelbrot, 1: Mandelbrot Inverse, 2: Mandelbrot Over Julia, 3: Mandelbrot Inverse Over Julia, 4: Julia, 5: Julia Inverse).
            equation: Equation (0: z = z^2 + c, 1: z = z^3 + c, 2: z = z^4 + c).
            mandelbrotMandelbrotX: X (Real) [range -2..2].
            mandelbrotMandelbrotY: Y (Imaginary) [range -2..2].
            mandelbrotMandelbrotMagnification: Magnification [range -5..30].
            mandelbrotMandelbrotEscapeLimit: Escape Limit [range 1..1000].
            juliaJuliaX: X (Real) [range -2..2].
            juliaJuliaY: Y (Imaginary) [range -2..2].
            juliaJuliaMagnification: Magnification [range -5..30].
            juliaJuliaEscapeLimit: Escape Limit [range 1..1000].
            postInversionOffsetPostInversionX: X Offset [range -2..2].
            postInversionOffsetPostInversionY: Y Offset [range -2..2].
            fractalColorOverlay: Overlay.
            fractalColorTransparency: Transparency.
            fractalColorPalette: Palette (0: Lightness Gradient, 1: Hue Wheel, 2: Black And White, 3: Solid Color).
            fractalColorHue: Hue.
            fractalColorCycleSteps: Cycle Steps [range 1..1000].
            fractalColorCycleOffset: Cycle Offset.
            fractalColorEdgeHighlight: Edge Highlight.
            highQualitySettingsSamplingMethod: Oversample Method (0: Edge Detect-Fast-May Miss Pixels, 1: Brute Force-Slow-Every Pixel).
            highQualitySettingsSamplingFactor: Oversample Factor [range 1..9].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_fractal(cls, options: CreateFractalOptions) -> Effect:
        """Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Fractal` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_fractal(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Fractal` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFractalOptions) else CreateFractalOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_fractal(CreateFractalRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_gradient_ramp(cls, start: Optional[Vector2], startColor: Optional[Color4], end: Optional[Vector2], endColor: Optional[Color4], shape: Optional[int], scatter: Optional[float], blend: Optional[float]) -> Effect:
        """Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            start: Start of Ramp.
            startColor: Start Color.
            end: End of Ramp.
            endColor: End Color.
            shape: Ramp Shape (0: Linear Ramp, 1: Radial Ramp).
            scatter: Ramp Scatter [range 0..512].
            blend: Blend With Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_gradient_ramp(cls, options: CreateGradientRampOptions) -> Effect:
        """Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Gradient Ramp` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_gradient_ramp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Gradient Ramp` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGradientRampOptions) else CreateGradientRampOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_gradient_ramp(CreateGradientRampRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_grid(cls, anchor: Optional[Vector2], sizeFrom: Optional[int], corner: Optional[Vector2], width: Optional[float], height: Optional[float], border: Optional[float], featherFeatherWidth: Optional[float], featherFeatherHeight: Optional[float], invertGrid: Optional[bool], color: Optional[Color4], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            anchor: Anchor.
            sizeFrom: Size From (0: Corner Point, 1: Width Slider, 2: Width & Height Sliders).
            corner: Corner.
            width: Width [range 1..4000].
            height: Height [range 1..4000].
            border: Border [range 0..2000].
            featherFeatherWidth: Width [range 0..1000].
            featherFeatherHeight: Height [range 0..1000].
            invertGrid: Invert Grid.
            color: Color.
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: None, 1: Normal, 2: Add, 3: Multiply, 4: Screen, 5: Overlay, 6: Soft Light, 7: Hard Light, 8: Color Dodge, 9: Color Burn, 10: Darken, 11: Lighten, 12: Difference, 13: Exclusion, 14: Hue, 15: Saturation, 16: Color, 17: Luminosity, 18: Stencil Alpha, 19: Silhouette Alpha).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_grid(cls, options: CreateGridOptions) -> Effect:
        """Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Grid` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_grid(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Grid` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGridOptions) else CreateGridOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_grid(CreateGridRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_lens_flare(cls, flareCenter: Optional[Vector2], flareBrightness: Optional[float], lensType: Optional[int], blendWithOriginal: Optional[float], spikeRotation: Optional[float], spikeLength: Optional[float], flareColor: Optional[Color4], spikeColor: Optional[Color4]) -> Effect:
        """Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            flareCenter: Flare Center.
            flareBrightness: Flare Brightness [range 0..300].
            lensType: Lens Type (0: 50-300mm Zoom, 1: 35mm Prime, 2: 105mm Prime).
            blendWithOriginal: Blend With Original [range 0..100].
            spikeRotation: Spike Rotation.
            spikeLength: Spike Length [range 0..400].
            flareColor: Flare Color.
            spikeColor: Spike Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_lens_flare(cls, options: CreateLensFlareOptions) -> Effect:
        """Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Lens Flare` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_lens_flare(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Lens Flare` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLensFlareOptions) else CreateLensFlareOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_lens_flare(CreateLensFlareRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_light_rays(cls, intensity: Optional[float], center: Optional[Vector2], radius: Optional[float], warpSoftness: Optional[float], shape: Optional[int], direction: Optional[int], colorFromSource: Optional[bool], allowBrightening: Optional[bool], color: Optional[Color4], transferMode: Optional[int]) -> Effect:
        """Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            intensity: Intensity [range 0..600].
            center: Center.
            radius: Radius [range 0..4000].
            warpSoftness: Warp Softness [range 0..400].
            shape: Shape (0: Round, 1: Square).
            direction: Direction (0: Away From Center, 1: Toward Center).
            colorFromSource: Color from Source.
            allowBrightening: Allow Brightening.
            color: Color.
            transferMode: Transfer Mode (0: Add, 1: Lighten, 2: Screen, 3: None).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_light_rays(cls, options: CreateLightRaysOptions) -> Effect:
        """Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Light Rays` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_light_rays(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Light Rays` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLightRaysOptions) else CreateLightRaysOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_light_rays(CreateLightRaysRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_light_sweep(cls, center: Optional[Vector2], direction: Optional[float], shape: Optional[int], width: Optional[float], sweepIntensity: Optional[float], edgeIntensity: Optional[float], edgeThickness: Optional[float], lightColor: Optional[Color4], lightReceptionMode: Optional[int]) -> Effect:
        """Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            center: Center.
            direction: Direction.
            shape: Shape (0: Linear, 1: Smooth, 2: Sharp).
            width: Width [range 0..4000].
            sweepIntensity: Sweep Intensity [range 0..500].
            edgeIntensity: Edge Intensity [range 0..500].
            edgeThickness: Edge Thickness [range 0..100].
            lightColor: Light Color.
            lightReceptionMode: Light Reception (0: Add, 1: Composite, 2: Cutout).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_light_sweep(cls, options: CreateLightSweepOptions) -> Effect:
        """Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Light Sweep` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_light_sweep(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Light Sweep` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLightSweepOptions) else CreateLightSweepOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_light_sweep(CreateLightSweepRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_paint_beads(cls, brushPosition: Optional[Vector2], strokeWidth: Optional[float], density: Optional[float], timeSpan: Optional[float], reflection: Optional[float], strength: Optional[float], style: Optional[int], wobbleWidth: Optional[float], wobbleHeight: Optional[float], wobbleSpeed: Optional[float], lightUsing: Optional[int], lightLightIntensity: Optional[float], lightLightColor: Optional[Color4], lightLightType: Optional[int], lightLightHeight: Optional[float], lightLightPosition: Optional[Vector2], lightLightDirection: Optional[float], shadingAmbient: Optional[float], shadingDiffuse: Optional[float], shadingSpecular: Optional[float], shadingRoughness: Optional[float], shadingMetal: Optional[float]) -> Effect:
        """Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            brushPosition: Brush Position.
            strokeWidth: Stroke Width [range 0..500].
            density: Density [range 0..32].
            timeSpan: Time Span (sec) [range 0..60].
            reflection: Reflection.
            strength: Strength [range 0..100].
            style: Style (0: Over Layer, 1: Glue Only).
            wobbleWidth: Wobble Width [range 0..1000].
            wobbleHeight: Wobble Height [range 0..1000].
            wobbleSpeed: Wobble Speed [range -100..100].
            lightUsing: Using (0: Effect Light, 1: AE Lights).
            lightLightIntensity: Light Intensity [range 0..1000].
            lightLightColor: Light Color.
            lightLightType: Light Type (0: Distant Light, 1: Point Light).
            lightLightHeight: Light Height [range -100..100].
            lightLightPosition: Light Position.
            lightLightDirection: Light Direction.
            shadingAmbient: Ambient [range 0..200].
            shadingDiffuse: Diffuse [range 0..200].
            shadingSpecular: Specular [range 0..200].
            shadingRoughness: Roughness [range 0.001..1].
            shadingMetal: Metal [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_paint_beads(cls, options: CreatePaintBeadsOptions) -> Effect:
        """Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Paint Beads` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_paint_beads(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Paint Beads` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePaintBeadsOptions) else CreatePaintBeadsOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_paint_beads(CreatePaintBeadsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_paint_bucket(cls, fillPoint: Optional[Vector2], fillSelector: Optional[int], tolerance: Optional[float], viewThreshold: Optional[bool], stroke: Optional[int], featherSoftness: Optional[float], spreadRadius: Optional[float], strokeWidth: Optional[float], invertFill: Optional[bool], color: Optional[Color4], opacity: Optional[float], blendingMode: Optional[int]) -> Effect:
        """Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            fillPoint: Fill Point.
            fillSelector: Fill Selector (0: Color & Alpha, 1: Straight Color, 2: Transparency, 3: Opacity, 4: Alpha Channel).
            tolerance: Tolerance [range 0..255].
            viewThreshold: View Threshold.
            stroke: Stroke (0: Antialias, 1: Feather, 2: Spread, 3: Choke, 4: Stroke).
            featherSoftness: Feather Softness [range 0..100].
            spreadRadius: Spread Radius [range 0..100].
            strokeWidth: Stroke Width [range 0..100].
            invertFill: Invert Fill.
            color: Color.
            opacity: Opacity [range 0..100].
            blendingMode: Blending Mode (0: Normal, 1: Add, 2: Multiply, 3: Screen, 4: Hue, 5: Saturation, 6: Color, 7: Luminosity, 8: Behind, 9: Fill Only).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_paint_bucket(cls, options: CreatePaintBucketOptions) -> Effect:
        """Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Paint Bucket` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_paint_bucket(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Paint Bucket` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePaintBucketOptions) else CreatePaintBucketOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_paint_bucket(CreatePaintBucketRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_radial_light_burst(cls, center: Optional[Vector2], intensity: Optional[float], rayLength: Optional[float], burst: Optional[int], haloAlpha: Optional[bool], setColor: Optional[bool], color: Optional[Color4]) -> Effect:
        """Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            center: Center.
            intensity: Intensity [range 0..600].
            rayLength: Ray Length [range 0..100].
            burst: Burst (0: Straight, 1: Fade, 2: Center).
            haloAlpha: Halo Alpha.
            setColor: Set Color.
            color: Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_radial_light_burst(cls, options: CreateRadialLightBurstOptions) -> Effect:
        """Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Radial Light Burst` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_radial_light_burst(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Radial Light Burst` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRadialLightBurstOptions) else CreateRadialLightBurstOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_radial_light_burst(CreateRadialLightBurstRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_radio_waves(cls, producerPoint: Optional[Vector2], parametersAreSetAt: Optional[int], renderQuality: Optional[float], waveType: Optional[int], polygonSides: Optional[float], polygonCurveSize: Optional[float], polygonCurvyness: Optional[float], polygonStar: Optional[bool], polygonStarDepth: Optional[float], imageContourSourceLayer: Optional[int], imageContourSourceCenter: Optional[Vector2], imageContourValueChannel: Optional[int], imageContourInvertInput: Optional[bool], imageContourValueThreshold: Optional[float], imageContourPreBlur: Optional[float], imageContourTolerance: Optional[float], imageContourContour: Optional[float], waveMaskMask: Optional[float], waveMotionFrequency: Optional[float], waveMotionExpansion: Optional[float], waveMotionOrientation: Optional[float], waveMotionDirection: Optional[float], waveMotionVelocity: Optional[float], waveMotionSpin: Optional[float], waveMotionLifespan: Optional[float], waveMotionReflection: Optional[bool], waveStrokeProfile: Optional[int], waveStrokeColor: Optional[Color4], waveStrokeOpacity: Optional[float], waveStrokeFadeInTime: Optional[float], waveStrokeFadeOutTime: Optional[float], waveStrokeStartWidth: Optional[float], waveStrokeEndWidth: Optional[float]) -> Effect:
        """Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            producerPoint: Producer Point.
            parametersAreSetAt: Parameters Are Set At (0: Birth, 1: Each Frame).
            renderQuality: Render Quality [range 1..10].
            waveType: Wave Type (0: Polygon, 1: Image Contours, 2: Mask).
            polygonSides: Sides [range 3..64].
            polygonCurveSize: Curve Size [range 0..100].
            polygonCurvyness: Curvyness [range -100..100].
            polygonStar: Star.
            polygonStarDepth: Star Depth [range -1..1].
            imageContourSourceLayer: Source Layer.
            imageContourSourceCenter: Source Center.
            imageContourValueChannel: Value Channel (0: Red, 1: Green, 2: Blue, 3: Alpha, 4: Luminance, 5: Hue, 6: Lightness, 7: Saturation).
            imageContourInvertInput: Invert Input.
            imageContourValueThreshold: Value Threshold [range 0..255].
            imageContourPreBlur: Pre-Blur [range 0..100].
            imageContourTolerance: Tolerance [range 0..100].
            imageContourContour: Contour [range 0..100].
            waveMaskMask: Mask.
            waveMotionFrequency: Frequency [range 0.01..100].
            waveMotionExpansion: Expansion [range 0..10000].
            waveMotionOrientation: Orientation.
            waveMotionDirection: Direction.
            waveMotionVelocity: Velocity [range 0..10000].
            waveMotionSpin: Spin [range -3600..3600].
            waveMotionLifespan: Lifespan (sec) [range 0.01..100].
            waveMotionReflection: Reflection.
            waveStrokeProfile: Profile (0: Square, 1: Taper Front, 2: Taper Back, 3: Taper Both, 4: Sine, 5: Sawtooth Out, 6: Sawtooth In).
            waveStrokeColor: Color.
            waveStrokeOpacity: Opacity [range 0..100].
            waveStrokeFadeInTime: Fade-in Time [range 0..100].
            waveStrokeFadeOutTime: Fade-out Time [range 0..100].
            waveStrokeStartWidth: Start Width [range 0..1000].
            waveStrokeEndWidth: End Width [range 0..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_radio_waves(cls, options: CreateRadioWavesOptions) -> Effect:
        """Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Radio Waves` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_radio_waves(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Radio Waves` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateRadioWavesOptions) else CreateRadioWavesOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_radio_waves(CreateRadioWavesRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_scribble(cls, scribble: Optional[int], mask: Optional[float], fillType: Optional[int], edgeOptionsEdgeWidth: Optional[float], edgeOptionsEndCap: Optional[int], edgeOptionsJoin: Optional[int], edgeOptionsMiterLimit: Optional[float], color: Optional[Color4], opacity: Optional[float], angle: Optional[float], strokeWidth: Optional[float], strokeOptionsCurviness: Optional[float], strokeOptionsCurvinessVariation: Optional[float], strokeOptionsSpacing: Optional[float], strokeOptionsSpacingVariation: Optional[float], strokeOptionsPathOverlap: Optional[float], strokeOptionsPathOverlapVariation: Optional[float], start: Optional[float], end: Optional[float], startEndApplyTo: Optional[int], fillPathsSequentially: Optional[bool], wiggleType: Optional[int], wigglesPerSecond: Optional[float], randomSeed: Optional[float], composite: Optional[int]) -> Effect:
        """Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            scribble: Scribble (0: Single Mask, 1: All Masks, 2: All Masks Using Modes).
            mask: Mask.
            fillType: Fill Type (0: Inside, 1: Centered Edge, 2: Inside Edge, 3: Outside Edge, 4: Left Edge, 5: Right Edge).
            edgeOptionsEdgeWidth: Edge Width [range 0..1000].
            edgeOptionsEndCap: End Cap (0: Round, 1: Butt, 2: Projecting).
            edgeOptionsJoin: Join (0: Round, 1: Miter, 2: Bevel).
            edgeOptionsMiterLimit: Miter Limit [range 1..100].
            color: Color.
            opacity: Opacity [range 0..100].
            angle: Angle.
            strokeWidth: Stroke Width [range 0.1..50].
            strokeOptionsCurviness: Curviness [range 0..100].
            strokeOptionsCurvinessVariation: Curviness Variation [range 0..100].
            strokeOptionsSpacing: Spacing [range 0.1..100].
            strokeOptionsSpacingVariation: Spacing Variation [range 0..100].
            strokeOptionsPathOverlap: Path Overlap [range -100..100].
            strokeOptionsPathOverlapVariation: Path Overlap Variation [range 0..100].
            start: Start [range 0..100].
            end: End [range 0..100].
            startEndApplyTo: Start/End Apply To (0: All Strokes, 1: Each Stroke).
            fillPathsSequentially: Fill Paths Sequentially.
            wiggleType: Wiggle Type (0: Static, 1: Jumpy, 2: Smooth).
            wigglesPerSecond: Wiggles/Second [range 0..100].
            randomSeed: Random Seed [range 0..10000].
            composite: Composite (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_scribble(cls, options: CreateScribbleOptions) -> Effect:
        """Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Scribble` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_scribble(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Scribble` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateScribbleOptions) else CreateScribbleOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_scribble(CreateScribbleRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_stroke(cls, path: Optional[float], allMasks: Optional[bool], strokeSequentially: Optional[bool], color: Optional[Color4], brushSize: Optional[float], brushHardness: Optional[float], opacity: Optional[float], start: Optional[float], end: Optional[float], spacing: Optional[float], paintStyle: Optional[int]) -> Effect:
        """Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            path: Path.
            allMasks: All Masks.
            strokeSequentially: Stroke Sequentially.
            color: Color.
            brushSize: Brush Size [range 0..200].
            brushHardness: Brush Hardness [range 0..100].
            opacity: Opacity [range 0..100].
            start: Start [range 0..100].
            end: End [range 0..100].
            spacing: Spacing [range 0..100].
            paintStyle: Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_stroke(cls, options: CreateStrokeOptions) -> Effect:
        """Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Stroke` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_stroke(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Stroke` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateStrokeOptions) else CreateStrokeOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_stroke(CreateStrokeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_vegas(cls, stroke: Optional[int], inputLayer: Optional[int], invertInput: Optional[bool], ifLayerSizesDiffer: Optional[int], channel: Optional[int], threshold: Optional[float], preBlur: Optional[float], tolerance: Optional[float], renderMode: Optional[int], selectedContour: Optional[float], shorterContoursHave: Optional[int], path: Optional[float], segments: Optional[float], length: Optional[float], segmentDistribution: Optional[int], rotation: Optional[float], randomPhase: Optional[bool], randomSeed: Optional[float], blendMode: Optional[int], color: Optional[Color4], width: Optional[float], hardness: Optional[float], startOpacity: Optional[float], midpointOpacity: Optional[float], midpointPosition: Optional[float], endOpacity: Optional[float]) -> Effect:
        """Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            stroke: Stroke (0: Image Contours, 1: Mask/Path).
            inputLayer: Image Contours: Input Layer.
            invertInput: Image Contours: Invert Input.
            ifLayerSizesDiffer: Image Contours: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
            channel: Image Contours: Channel (0: Intensity, 1: Red, 2: Green, 3: Blue, 4: Alpha).
            threshold: Image Contours: Threshold [range 0..100].
            preBlur: Image Contours: Pre-Blur [range 0..100].
            tolerance: Image Contours: Tolerance [range 0..1].
            renderMode: Image Contours: Render (0: All Contours, 1: Selected Contour).
            selectedContour: Image Contours: Selected Contour [range 1..1000].
            shorterContoursHave: Image Contours: Shorter Contours Have (0: Same Number of Segments, 1: Fewer Segments).
            path: Mask/Path: Path.
            segments: Segments: Segments [range 1..1000].
            length: Segments: Length [range 0..1].
            segmentDistribution: Segments: Segment Distribution (0: Bunched, 1: Even).
            rotation: Segments: Rotation.
            randomPhase: Segments: Random Phase.
            randomSeed: Segments: Random Seed [range 1..10000].
            blendMode: Rendering: Blend Mode (0: Transparent, 1: Over, 2: Under, 3: Stencil).
            color: Rendering: Color.
            width: Rendering: Width [range 0..100].
            hardness: Rendering: Hardness [range 0..1].
            startOpacity: Rendering: Start Opacity [range 0..1].
            midpointOpacity: Rendering: Mid-point Opacity [range 0..1].
            midpointPosition: Rendering: Mid-point Position [range 0..1].
            endOpacity: Rendering: End Opacity [range 0..1].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_vegas(cls, options: CreateVegasOptions) -> Effect:
        """Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Vegas` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_vegas(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Vegas` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateVegasOptions) else CreateVegasOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_vegas(CreateVegasRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_woven_threads(cls, width: Optional[float], height: Optional[float], overlaps: Optional[float], direction: Optional[float], center: Optional[Vector2], coverage: Optional[float], shadowing: Optional[float], texture: Optional[float]) -> Effect:
        """Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            width: Width [range 1..1000].
            height: Height [range 1..1000].
            overlaps: Overlaps [range 1..20].
            direction: Direction.
            center: Center.
            coverage: Coverage [range 0..100].
            shadowing: Shadowing [range 0..100].
            texture: Texture [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_woven_threads(cls, options: CreateWovenThreadsOptions) -> Effect:
        """Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Woven Threads` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_woven_threads(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Woven Threads` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateWovenThreadsOptions) else CreateWovenThreadsOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_woven_threads(CreateWovenThreadsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_write_on(cls, brushPosition: Optional[Vector2], color: Optional[Color4], brushSize: Optional[float], brushHardness: Optional[float], brushOpacity: Optional[float], strokeLength: Optional[float], brushSpacing: Optional[float], paintTimeProperties: Optional[int], brushTimeProperties: Optional[int], paintStyle: Optional[int]) -> Effect:
        """Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            brushPosition: Brush Position.
            color: Color.
            brushSize: Brush Size [range 0..200].
            brushHardness: Brush Hardness [range 0..100].
            brushOpacity: Brush Opacity [range 0..100].
            strokeLength: Stroke Length (secs) [range 0..30].
            brushSpacing: Brush Spacing (secs) [range 0.001..5].
            paintTimeProperties: Paint Time Properties (0: None, 1: Opacity, 2: Color).
            brushTimeProperties: Brush Time Properties (0: None, 1: Size, 2: Hardness, 3: Size & Hardness).
            paintStyle: Paint Style (0: On Original Image, 1: On Transparent, 2: Reveal Original Image).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_write_on(cls, options: CreateWriteOnOptions) -> Effect:
        """Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Write-on` Generate effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_write_on(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Write-on` Generate effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateWriteOnOptions) else CreateWriteOnOptions(*args, **kwargs)
        return GenerateEffectsAPI(cls._configuration()).create_write_on(CreateWriteOnRequest(**to_kwargs(options)))
