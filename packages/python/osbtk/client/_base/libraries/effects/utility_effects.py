from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.utility_effects_api import UtilityEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_apply_color_lut_request import CreateApplyColorLUTRequest
from osbtk.models.api.effects.create_cineon_converter_request import CreateCineonConverterRequest
from osbtk.models.api.effects.create_color_profile_converter_request import CreateColorProfileConverterRequest
from osbtk.models.api.effects.create_face_measurements_request import CreateFaceMeasurementsRequest
from osbtk.models.api.effects.create_face_track_points_request import CreateFaceTrackPointsRequest
from osbtk.models.api.effects.create_grow_bounds_request import CreateGrowBoundsRequest
from osbtk.models.api.effects.create_hdr_compander_request import CreateHDRCompanderRequest
from osbtk.models.api.effects.create_hdr_highlight_compression_request import CreateHDRHighlightCompressionRequest
from osbtk.models.api.effects.create_out_of_range_display_request import CreateOutOfRangeDisplayRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateApplyColorLUTOptions, CreateCineonConverterOptions, CreateColorProfileConverterOptions, CreateFaceMeasurementsOptions, CreateFaceTrackPointsOptions, CreateGrowBoundsOptions, CreateHDRCompanderOptions, CreateHDRHighlightCompressionOptions, CreateOutOfRangeDisplayOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class UtilityEffects(ABC):
    """The stateless osb_client `UtilityEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `UtilityEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> UtilityEffectsAPI:
        """Returns the generated `UtilityEffects` API bound to the stateless native bridge."""
        return UtilityEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_apply_color_lut(cls, lut: Optional[str]) -> Effect:
        """Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            lut: LUT.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_apply_color_lut(cls, options: CreateApplyColorLUTOptions) -> Effect:
        """Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Apply Color LUT` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_apply_color_lut(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Apply Color LUT` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateApplyColorLUTOptions) else CreateApplyColorLUTOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_apply_color_lut(CreateApplyColorLUTRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_cineon_converter(cls, conversionType: Optional[int], tenBitBlackPoint: Optional[float], internalBlackPoint: Optional[float], tenBitWhitePoint: Optional[float], internalWhitePoint: Optional[float], gamma: Optional[float], highlightRolloff: Optional[float]) -> Effect:
        """Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            conversionType: Conversion Type (0: Linear to Log, 1: Log to Linear, 2: Log to Log).
            tenBitBlackPoint: 10 Bit Black Point [range 0..1023].
            internalBlackPoint: Internal Black Point [range -1..2].
            tenBitWhitePoint: 10 Bit White Point [range 0..1023].
            internalWhitePoint: Internal White Point [range -1..2].
            gamma: Gamma [range 0.05..5].
            highlightRolloff: Highlight Rolloff [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_cineon_converter(cls, options: CreateCineonConverterOptions) -> Effect:
        """Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Cineon Converter` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_cineon_converter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Cineon Converter` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateCineonConverterOptions) else CreateCineonConverterOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_cineon_converter(CreateCineonConverterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_profile_converter(cls, inputProfile: Optional[int], linearizeInputProfile: Optional[bool], outputProfile: Optional[int], linearizeOutputProfile: Optional[bool], intent: Optional[int], useBlackPointCompensation: Optional[bool], sceneRefCompensation: Optional[int]) -> Effect:
        """Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            inputProfile: Input Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
            linearizeInputProfile: Linearize Input Profile.
            outputProfile: Output Profile (0: Project Working Space, 1: sRGB IEC61966-2.1, 2: HDTV (Rec. 709), 3: Rec. 2020, 4: Display P3, 5: ACEScg, 6: ACES2065-1).
            linearizeOutputProfile: Linearize Output Profile.
            intent: Intent (0: Perceptual, 1: Relative Colorimetric, 2: Saturation, 3: Absolute Colorimetric).
            useBlackPointCompensation: Use Black Point Compensation.
            sceneRefCompensation: Scene-ref. Profile Compensation (0: On, 1: Off, 2: Use Project Setting).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_profile_converter(cls, options: CreateColorProfileConverterOptions) -> Effect:
        """Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Profile Converter` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_profile_converter(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Profile Converter` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorProfileConverterOptions) else CreateColorProfileConverterOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_color_profile_converter(CreateColorProfileConverterRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_face_measurements(cls, headPositionX: Optional[float], headPositionY: Optional[float], headScale: Optional[float], headOrientationX: Optional[float], headOrientationY: Optional[float], headOrientationZ: Optional[float], leftEyeOpenness: Optional[float], rightEyeOpenness: Optional[float], leftEyebrowRaise: Optional[float], rightEyebrowRaise: Optional[float], mouthOpenness: Optional[float], mouthWidth: Optional[float], mouthOffsetX: Optional[float], mouthOffsetY: Optional[float]) -> Effect:
        """Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            headPositionX: Head Position X [range -100000..100000].
            headPositionY: Head Position Y [range -100000..100000].
            headScale: Head Scale [range -100000..100000].
            headOrientationX: Head Orientation X [range -180..180].
            headOrientationY: Head Orientation Y [range -180..180].
            headOrientationZ: Head Orientation Z [range -180..180].
            leftEyeOpenness: Left Eye Openness [range -100000..100000].
            rightEyeOpenness: Right Eye Openness [range -100000..100000].
            leftEyebrowRaise: Left Eyebrow Distance from Eye [range -100000..100000].
            rightEyebrowRaise: Right Eyebrow Distance from Eye [range -100000..100000].
            mouthOpenness: Mouth Openness [range -100000..100000].
            mouthWidth: Mouth Width [range -100000..100000].
            mouthOffsetX: Mouth Offset X [range -100000..100000].
            mouthOffsetY: Mouth Offset Y [range -100000..100000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_face_measurements(cls, options: CreateFaceMeasurementsOptions) -> Effect:
        """Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Face Measurements` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_face_measurements(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Face Measurements` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFaceMeasurementsOptions) else CreateFaceMeasurementsOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_face_measurements(CreateFaceMeasurementsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_face_track_points(cls, leftEyebrowInner: Optional[Vector2], leftEyebrowMiddle: Optional[Vector2], leftEyebrowOuter: Optional[Vector2], rightEyebrowInner: Optional[Vector2], rightEyebrowMiddle: Optional[Vector2], rightEyebrowOuter: Optional[Vector2], leftEyeInner: Optional[Vector2], leftEyeOuter: Optional[Vector2], leftEyeTop: Optional[Vector2], leftEyeBottom: Optional[Vector2], leftPupil: Optional[Vector2], rightEyeInner: Optional[Vector2], rightEyeOuter: Optional[Vector2], rightEyeTop: Optional[Vector2], rightEyeBottom: Optional[Vector2], rightPupil: Optional[Vector2], noseTip: Optional[Vector2], leftNostril: Optional[Vector2], rightNostril: Optional[Vector2], mouthLeft: Optional[Vector2], mouthRight: Optional[Vector2], mouthTop: Optional[Vector2], mouthBottom: Optional[Vector2], chin: Optional[Vector2], leftJaw: Optional[Vector2], rightJaw: Optional[Vector2]) -> Effect:
        """Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            leftEyebrowInner: Left Eyebrow Inner.
            leftEyebrowMiddle: Left Eyebrow Middle.
            leftEyebrowOuter: Left Eyebrow Outer.
            rightEyebrowInner: Right Eyebrow Inner.
            rightEyebrowMiddle: Right Eyebrow Middle.
            rightEyebrowOuter: Right Eyebrow Outer.
            leftEyeInner: Left Eye Inner.
            leftEyeOuter: Left Eye Outer.
            leftEyeTop: Left Eye Top.
            leftEyeBottom: Left Eye Bottom.
            leftPupil: Left Pupil.
            rightEyeInner: Right Eye Inner.
            rightEyeOuter: Right Eye Outer.
            rightEyeTop: Right Eye Top.
            rightEyeBottom: Right Eye Bottom.
            rightPupil: Right Pupil.
            noseTip: Nose Tip.
            leftNostril: Left Nostril.
            rightNostril: Right Nostril.
            mouthLeft: Mouth Left.
            mouthRight: Mouth Right.
            mouthTop: Mouth Top.
            mouthBottom: Mouth Bottom.
            chin: Chin.
            leftJaw: Left Jaw.
            rightJaw: Right Jaw.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_face_track_points(cls, options: CreateFaceTrackPointsOptions) -> Effect:
        """Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Face Track Points` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_face_track_points(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Face Track Points` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateFaceTrackPointsOptions) else CreateFaceTrackPointsOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_face_track_points(CreateFaceTrackPointsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_grow_bounds(cls, pixels: Optional[float]) -> Effect:
        """Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            pixels: Pixels [range 0..4000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_grow_bounds(cls, options: CreateGrowBoundsOptions) -> Effect:
        """Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Grow Bounds` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_grow_bounds(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Grow Bounds` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateGrowBoundsOptions) else CreateGrowBoundsOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_grow_bounds(CreateGrowBoundsRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_hdr_compander(cls, mode: Optional[int], gain: Optional[float], gamma: Optional[float]) -> Effect:
        """Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            mode: Mode (0: Compress Range, 1: Expand Range).
            gain: Gain [range 1..100].
            gamma: Gamma [range 0.1..10].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_hdr_compander(cls, options: CreateHDRCompanderOptions) -> Effect:
        """Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `HDR Compander` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_hdr_compander(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `HDR Compander` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateHDRCompanderOptions) else CreateHDRCompanderOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_hdr_compander(CreateHDRCompanderRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_hdr_highlight_compression(cls, amount: Optional[float]) -> Effect:
        """Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            amount: Amount [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_hdr_highlight_compression(cls, options: CreateHDRHighlightCompressionOptions) -> Effect:
        """Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `HDR Highlight Compression` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_hdr_highlight_compression(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `HDR Highlight Compression` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateHDRHighlightCompressionOptions) else CreateHDRHighlightCompressionOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_hdr_highlight_compression(CreateHDRHighlightCompressionRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_out_of_range_display(cls, channel: Optional[int], highlightColor: Optional[Color4]) -> Effect:
        """Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            channel: Channel (0: Max RGB, 1: Red, 2: Green, 3: Blue, 4: Alpha, 5: Luminance).
            highlightColor: Highlight Color.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_out_of_range_display(cls, options: CreateOutOfRangeDisplayOptions) -> Effect:
        """Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Out-of-Range Display` Utility effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_out_of_range_display(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Out-of-Range Display` Utility effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateOutOfRangeDisplayOptions) else CreateOutOfRangeDisplayOptions(*args, **kwargs)
        return UtilityEffectsAPI(cls._configuration()).create_out_of_range_display(CreateOutOfRangeDisplayRequest(**to_kwargs(options)))
