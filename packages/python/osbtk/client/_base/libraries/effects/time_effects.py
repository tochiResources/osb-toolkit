from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.time_effects_api import TimeEffectsAPI
from osbtk.models.api.effects.create_echo_request import CreateEchoRequest
from osbtk.models.api.effects.create_pixel_motion_blur_request import CreatePixelMotionBlurRequest
from osbtk.models.api.effects.create_posterize_time_request import CreatePosterizeTimeRequest
from osbtk.models.api.effects.create_temporal_blend_request import CreateTemporalBlendRequest
from osbtk.models.api.effects.create_temporal_motion_blur_request import CreateTemporalMotionBlurRequest
from osbtk.models.api.effects.create_time_difference_request import CreateTimeDifferenceRequest
from osbtk.models.api.effects.create_time_displacement_request import CreateTimeDisplacementRequest
from osbtk.models.api.effects.create_timewarp_request import CreateTimewarpRequest
from osbtk.models.effects.effect import Effect
from osbtk.client.options import CreateEchoOptions, CreatePixelMotionBlurOptions, CreatePosterizeTimeOptions, CreateTemporalBlendOptions, CreateTemporalMotionBlurOptions, CreateTimeDifferenceOptions, CreateTimeDisplacementOptions, CreateTimewarpOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class TimeEffects(ABC):
    """The stateless osb_client `TimeEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `TimeEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> TimeEffectsAPI:
        """Returns the generated `TimeEffects` API bound to the stateless native bridge."""
        return TimeEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_echo(cls, echoTime: Optional[float], numberOfEchoes: Optional[float], startingIntensity: Optional[float], decay: Optional[float], echoOperator: Optional[int]) -> Effect:
        """Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.

        Args:
            echoTime: Echo Time (seconds) [range -30..30].
            numberOfEchoes: Number Of Echoes [range 0..255].
            startingIntensity: Starting Intensity [range 0..1].
            decay: Decay [range 0..1].
            echoOperator: Echo Operator (0: Add, 1: Maximum, 2: Minimum, 3: Screen, 4: Composite In Back, 5: Composite In Front, 6: Blend).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_echo(cls, options: CreateEchoOptions) -> Effect:
        """Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Echo` Time effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_echo(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Echo` Time effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateEchoOptions) else CreateEchoOptions(*args, **kwargs)
        return TimeEffectsAPI(cls._configuration()).create_echo(CreateEchoRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_pixel_motion_blur(cls, shutterControl: Optional[int], shutterAngle: Optional[float], shutterSamples: Optional[float], vectorDetail: Optional[float]) -> Effect:
        """Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.

        Args:
            shutterControl: Shutter Control (0: Automatic, 1: Manual).
            shutterAngle: Shutter Angle [range 0..720].
            shutterSamples: Shutter Samples [range 1..64].
            vectorDetail: Vector Detail [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_pixel_motion_blur(cls, options: CreatePixelMotionBlurOptions) -> Effect:
        """Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Pixel Motion Blur` Time effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_pixel_motion_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Pixel Motion Blur` Time effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePixelMotionBlurOptions) else CreatePixelMotionBlurOptions(*args, **kwargs)
        return TimeEffectsAPI(cls._configuration()).create_pixel_motion_blur(CreatePixelMotionBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_posterize_time(cls, frameRate: Optional[float]) -> Effect:
        """Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.

        Args:
            frameRate: Frame Rate [range 0.1..99].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_posterize_time(cls, options: CreatePosterizeTimeOptions) -> Effect:
        """Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Posterize Time` Time effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_posterize_time(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Posterize Time` Time effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePosterizeTimeOptions) else CreatePosterizeTimeOptions(*args, **kwargs)
        return TimeEffectsAPI(cls._configuration()).create_posterize_time(CreatePosterizeTimeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_temporal_blend(cls, forwardSteps: Optional[float], backwardSteps: Optional[float], nativeMotionBlur: Optional[int]) -> Effect:
        """Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.

        Args:
            forwardSteps: Forward Steps [range 0..45].
            backwardSteps: Backward Steps [range 0..45].
            nativeMotionBlur: Native Motion Blur (0: Off, 1: On).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_temporal_blend(cls, options: CreateTemporalBlendOptions) -> Effect:
        """Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Temporal Blend` Time effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_temporal_blend(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Temporal Blend` Time effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTemporalBlendOptions) else CreateTemporalBlendOptions(*args, **kwargs)
        return TimeEffectsAPI(cls._configuration()).create_temporal_blend(CreateTemporalBlendRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_temporal_motion_blur(cls, motionBlurLevels: Optional[float], overrideShutterAngle: Optional[bool], shutterAngle: Optional[float], shutterPhase: Optional[float], nativeMotionBlur: Optional[int]) -> Effect:
        """Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.

        Args:
            motionBlurLevels: Motion Blur Levels [range 2..64].
            overrideShutterAngle: Override Shutter Angle.
            shutterAngle: Shutter Angle [range 0..3600].
            shutterPhase: Shutter Phase [range -3600..3600].
            nativeMotionBlur: Native Motion Blur (0: Off, 1: On).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_temporal_motion_blur(cls, options: CreateTemporalMotionBlurOptions) -> Effect:
        """Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Temporal Motion Blur` Time effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_temporal_motion_blur(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Temporal Motion Blur` Time effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTemporalMotionBlurOptions) else CreateTemporalMotionBlurOptions(*args, **kwargs)
        return TimeEffectsAPI(cls._configuration()).create_temporal_motion_blur(CreateTemporalMotionBlurRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_time_difference(cls, targetLayer: Optional[int], timeOffset: Optional[float], contrast: Optional[float], absoluteDifference: Optional[bool], alphaChannel: Optional[int]) -> Effect:
        """Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.

        Args:
            targetLayer: Target.
            timeOffset: Time Offset (sec) [range -30..30].
            contrast: Contrast [range 0..100].
            absoluteDifference: Absolute Difference.
            alphaChannel: Alpha Channel (0: Original, 1: Target, 2: Blend, 3: Max, 4: Full On, 5: Lightness Of Result, 6: Max Of Result, 7: Alpha Difference, 8: Alpha Difference Only).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_time_difference(cls, options: CreateTimeDifferenceOptions) -> Effect:
        """Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Time Difference` Time effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_time_difference(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Time Difference` Time effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTimeDifferenceOptions) else CreateTimeDifferenceOptions(*args, **kwargs)
        return TimeEffectsAPI(cls._configuration()).create_time_difference(CreateTimeDifferenceRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_time_displacement(cls, displacementMapLayer: Optional[int], maxDisplacementTime: Optional[float], timeResolution: Optional[float], stretchMap: Optional[bool]) -> Effect:
        """Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.

        Args:
            displacementMapLayer: Time Displacement Layer.
            maxDisplacementTime: Max Displacement Time (sec) [range -30..30].
            timeResolution: Time Resolution (fps) [range 1..999].
            stretchMap: Stretch Map To Fit.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_time_displacement(cls, options: CreateTimeDisplacementOptions) -> Effect:
        """Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Time Displacement` Time effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_time_displacement(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Time Displacement` Time effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTimeDisplacementOptions) else CreateTimeDisplacementOptions(*args, **kwargs)
        return TimeEffectsAPI(cls._configuration()).create_time_displacement(CreateTimeDisplacementRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_timewarp(cls, method: Optional[int], adjustTimeBy: Optional[int], speed: Optional[float], sourceFrame: Optional[float], tuningVectorDetail: Optional[float], tuningSmoothingGlobalSmoothness: Optional[float], tuningSmoothingLocalSmoothness: Optional[float], tuningSmoothingSmoothingIterations: Optional[float], tuningBuildFromOneImage: Optional[bool], tuningCorrectLuminanceChanges: Optional[bool], tuningFiltering: Optional[int], tuningErrorThreshold: Optional[float], tuningBlockSize: Optional[float], tuningWeightingRedWeighting: Optional[float], tuningWeightingGreenWeighting: Optional[float], tuningWeightingBlueWeighting: Optional[float], motionBlurEnableMotionBlur: Optional[bool], motionBlurShutterControl: Optional[int], motionBlurShutterAngle: Optional[float], motionBlurShutterSamples: Optional[float], matteLayer: Optional[int], matteChannel: Optional[int], warpLayer: Optional[int], show: Optional[int], sourceCropsLeftCrop: Optional[float], sourceCropsRightCrop: Optional[float], sourceCropsBottomCrop: Optional[float], sourceCropsTopCrop: Optional[float]) -> Effect:
        """Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.

        Args:
            method: Method (0: Whole Frames, 1: Frame Mix, 2: Pixel Motion).
            adjustTimeBy: Adjust Time By (0: Speed, 1: Source Frame).
            speed: Speed [range -10000..10000].
            sourceFrame: Source Frame [range -100000..100000].
            tuningVectorDetail: Vector Detail [range 0..100].
            tuningSmoothingGlobalSmoothness: Global Smoothness [range 0..1].
            tuningSmoothingLocalSmoothness: Local Smoothness [range 0..1].
            tuningSmoothingSmoothingIterations: Smoothing Iterations [range 0..200].
            tuningBuildFromOneImage: Build From One Image.
            tuningCorrectLuminanceChanges: Correct Luminance Changes.
            tuningFiltering: Filtering (0: Normal, 1: Extreme).
            tuningErrorThreshold: Error Threshold [range 0..100].
            tuningBlockSize: Block Size [range 4..64].
            tuningWeightingRedWeighting: Red Weighting [range 0..1].
            tuningWeightingGreenWeighting: Green Weighting [range 0..1].
            tuningWeightingBlueWeighting: Blue Weighting [range 0..1].
            motionBlurEnableMotionBlur: Enable Motion Blur.
            motionBlurShutterControl: Shutter Control (0: Automatic, 1: Manual).
            motionBlurShutterAngle: Shutter Angle [range 0..720].
            motionBlurShutterSamples: Shutter Samples [range 1..64].
            matteLayer: Matte Layer.
            matteChannel: Matte Channel (0: Alpha, 1: Inverted Alpha, 2: Luminance, 3: Inverted Luminance).
            warpLayer: Warp Layer.
            show: Show (0: Normal, 1: Foreground Only, 2: Background Only, 3: Matte).
            sourceCropsLeftCrop: Left Crop [range 0..4000].
            sourceCropsRightCrop: Right Crop [range 0..4000].
            sourceCropsBottomCrop: Bottom Crop [range 0..4000].
            sourceCropsTopCrop: Top Crop [range 0..4000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_timewarp(cls, options: CreateTimewarpOptions) -> Effect:
        """Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Timewarp` Time effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_timewarp(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Timewarp` Time effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTimewarpOptions) else CreateTimewarpOptions(*args, **kwargs)
        return TimeEffectsAPI(cls._configuration()).create_timewarp(CreateTimewarpRequest(**to_kwargs(options)))
