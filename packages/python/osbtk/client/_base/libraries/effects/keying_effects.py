from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.keying_effects_api import KeyingEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_advanced_spill_suppressor_request import CreateAdvancedSpillSuppressorRequest
from osbtk.models.api.effects.create_color_difference_key_request import CreateColorDifferenceKeyRequest
from osbtk.models.api.effects.create_color_range_request import CreateColorRangeRequest
from osbtk.models.api.effects.create_difference_matte_request import CreateDifferenceMatteRequest
from osbtk.models.api.effects.create_extract_request import CreateExtractRequest
from osbtk.models.api.effects.create_inner_outer_key_request import CreateInnerOuterKeyRequest
from osbtk.models.api.effects.create_key_cleaner_request import CreateKeyCleanerRequest
from osbtk.models.api.effects.create_line_removal_request import CreateLineRemovalRequest
from osbtk.models.api.effects.create_linear_color_key_request import CreateLinearColorKeyRequest
from osbtk.models.api.effects.create_screen_color_key_request import CreateScreenColorKeyRequest
from osbtk.models.api.effects.create_screen_key_request import CreateScreenKeyRequest
from osbtk.models.api.effects.create_unmult_request import CreateUnmultRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateAdvancedSpillSuppressorOptions, CreateColorDifferenceKeyOptions, CreateColorRangeOptions, CreateDifferenceMatteOptions, CreateExtractOptions, CreateInnerOuterKeyOptions, CreateKeyCleanerOptions, CreateLineRemovalOptions, CreateLinearColorKeyOptions, CreateScreenColorKeyOptions, CreateScreenKeyOptions, CreateUnmultOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class KeyingEffects(ABC):
    """The stateless osb_client `KeyingEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `KeyingEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> KeyingEffectsAPI:
        """Returns the generated `KeyingEffects` API bound to the stateless native bridge."""
        return KeyingEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_advanced_spill_suppressor(cls, method: Optional[int], suppression: Optional[float], ultraSettingsKeyColor: Optional[Color4], ultraSettingsTolerance: Optional[float], ultraSettingsDesaturate: Optional[float], ultraSettingsSpillRange: Optional[float], ultraSettingsSpillColorCorrection: Optional[float], ultraSettingsLumaCorrection: Optional[float]) -> Effect:
        """Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            method: Method (0: Standard, 1: Ultra).
            suppression: Suppression [range 0..200].
            ultraSettingsKeyColor: Key Color.
            ultraSettingsTolerance: Tolerance [range 0..100].
            ultraSettingsDesaturate: Desaturate [range 0..100].
            ultraSettingsSpillRange: Spill Range [range 0..100].
            ultraSettingsSpillColorCorrection: Spill Color Correction [range 0..100].
            ultraSettingsLumaCorrection: Luma Correction [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_advanced_spill_suppressor(cls, options: CreateAdvancedSpillSuppressorOptions) -> Effect:
        """Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Advanced Spill Suppressor` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_advanced_spill_suppressor(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Advanced Spill Suppressor` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateAdvancedSpillSuppressorOptions) else CreateAdvancedSpillSuppressorOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_advanced_spill_suppressor(CreateAdvancedSpillSuppressorRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_difference_key(cls, view: Optional[int], keyColor: Optional[Color4], colorMatchingAccuracy: Optional[int], partialAInBlack: Optional[float], partialAInWhite: Optional[float], partialAGamma: Optional[float], partialAOutBlack: Optional[float], partialAOutWhite: Optional[float], partialBInBlack: Optional[float], partialBInWhite: Optional[float], partialBGamma: Optional[float], partialBOutBlack: Optional[float], partialBOutWhite: Optional[float], blackLevel: Optional[float], whiteLevel: Optional[float], gamma: Optional[float]) -> Effect:
        """Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Source, 1: Uncorrected Matte Partial A, 2: Corrected Matte Partial A, 3: Uncorrected Matte Partial B, 4: Corrected Matte Partial B, 5: Uncorrected Matte, 6: Corrected Matte, 7: Final Output, 8: [A, B, Matte] Corrected, Final).
            keyColor: Key Color.
            colorMatchingAccuracy: Color Matching Accuracy (0: Faster, 1: More Accurate).
            partialAInBlack: Partial A In Black [range 0..255].
            partialAInWhite: Partial A In White [range 0..255].
            partialAGamma: Partial A Gamma [range 0.01..10].
            partialAOutBlack: Partial A Out Black [range 0..255].
            partialAOutWhite: Partial A Out White [range 0..255].
            partialBInBlack: Partial B In Black [range 0..255].
            partialBInWhite: Partial B In White [range 0..255].
            partialBGamma: Partial B Gamma [range 0.01..10].
            partialBOutBlack: Partial B Out Black [range 0..255].
            partialBOutWhite: Partial B Out White [range 0..255].
            blackLevel: Matte In Black [range 0..255].
            whiteLevel: Matte In White [range 0..255].
            gamma: Matte Gamma [range 0.01..10].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_difference_key(cls, options: CreateColorDifferenceKeyOptions) -> Effect:
        """Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Difference Key` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_difference_key(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Difference Key` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorDifferenceKeyOptions) else CreateColorDifferenceKeyOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_color_difference_key(CreateColorDifferenceKeyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_color_range(cls, fuzziness: Optional[float], colorSpace: Optional[int], minL: Optional[float], maxL: Optional[float], minA: Optional[float], maxA: Optional[float], minB: Optional[float], maxB: Optional[float]) -> Effect:
        """Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            fuzziness: Fuzziness [range 0..255].
            colorSpace: Color Space (0: Lab, 1: YUV, 2: RGB).
            minL: Min (L, Y, R) [range 0..255].
            maxL: Max (L, Y, R) [range 0..255].
            minA: Min (a, U, G) [range 0..255].
            maxA: Max (a, U, G) [range 0..255].
            minB: Min (b, V, B) [range 0..255].
            maxB: Max (b, V, B) [range 0..255].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_color_range(cls, options: CreateColorRangeOptions) -> Effect:
        """Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Color Range` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_color_range(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Color Range` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateColorRangeOptions) else CreateColorRangeOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_color_range(CreateColorRangeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_difference_matte(cls, view: Optional[int], differenceLayer: Optional[int], ifLayerSizesDiffer: Optional[int], matchingTolerance: Optional[float], matchingSoftness: Optional[float], blurBeforeDifference: Optional[float]) -> Effect:
        """Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Final Output, 1: Source Only, 2: Matte Only).
            differenceLayer: Difference Layer.
            ifLayerSizesDiffer: If Layer Sizes Differ (0: Center, 1: Stretch to Fit).
            matchingTolerance: Matching Tolerance [range 0..100].
            matchingSoftness: Matching Softness [range 0..100].
            blurBeforeDifference: Blur Before Difference [range 0..1000].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_difference_matte(cls, options: CreateDifferenceMatteOptions) -> Effect:
        """Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Difference Matte` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_difference_matte(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Difference Matte` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateDifferenceMatteOptions) else CreateDifferenceMatteOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_difference_matte(CreateDifferenceMatteRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_extract(cls, channel: Optional[int], blackPoint: Optional[float], whitePoint: Optional[float], blackSoftness: Optional[float], whiteSoftness: Optional[float], invert: Optional[bool]) -> Effect:
        """Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            channel: Channel (0: Luminance, 1: Red, 2: Green, 3: Blue, 4: Alpha).
            blackPoint: Black Point [range 0..255].
            whitePoint: White Point [range 0..255].
            blackSoftness: Black Softness [range 0..255].
            whiteSoftness: White Softness [range 0..255].
            invert: Invert.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_extract(cls, options: CreateExtractOptions) -> Effect:
        """Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Extract` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_extract(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Extract` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateExtractOptions) else CreateExtractOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_extract(CreateExtractRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_inner_outer_key(cls, foreground: Optional[int], additionalForegroundForeground1: Optional[int], additionalForegroundForeground2: Optional[int], additionalForegroundForeground3: Optional[int], additionalForegroundForeground4: Optional[int], additionalForegroundForeground5: Optional[int], additionalForegroundForeground6: Optional[int], additionalForegroundForeground7: Optional[int], additionalForegroundForeground8: Optional[int], additionalForegroundForeground9: Optional[int], additionalForegroundForeground10: Optional[int], background: Optional[int], additionalBackgroundBackground1: Optional[int], additionalBackgroundBackground2: Optional[int], additionalBackgroundBackground3: Optional[int], additionalBackgroundBackground4: Optional[int], additionalBackgroundBackground5: Optional[int], additionalBackgroundBackground6: Optional[int], additionalBackgroundBackground7: Optional[int], additionalBackgroundBackground8: Optional[int], additionalBackgroundBackground9: Optional[int], additionalBackgroundBackground10: Optional[int], cleanupForegroundCleanupForeground1Path: Optional[int], cleanupForegroundCleanupForeground1BrushRadius: Optional[float], cleanupForegroundCleanupForeground1BrushPressure: Optional[float], cleanupForegroundCleanupForeground2Path: Optional[int], cleanupForegroundCleanupForeground2BrushRadius: Optional[float], cleanupForegroundCleanupForeground2BrushPressure: Optional[float], cleanupForegroundCleanupForeground3Path: Optional[int], cleanupForegroundCleanupForeground3BrushRadius: Optional[float], cleanupForegroundCleanupForeground3BrushPressure: Optional[float], cleanupForegroundCleanupForeground4Path: Optional[int], cleanupForegroundCleanupForeground4BrushRadius: Optional[float], cleanupForegroundCleanupForeground4BrushPressure: Optional[float], cleanupForegroundCleanupForeground5Path: Optional[int], cleanupForegroundCleanupForeground5BrushRadius: Optional[float], cleanupForegroundCleanupForeground5BrushPressure: Optional[float], cleanupForegroundCleanupForeground6Path: Optional[int], cleanupForegroundCleanupForeground6BrushRadius: Optional[float], cleanupForegroundCleanupForeground6BrushPressure: Optional[float], cleanupForegroundCleanupForeground7Path: Optional[int], cleanupForegroundCleanupForeground7BrushRadius: Optional[float], cleanupForegroundCleanupForeground7BrushPressure: Optional[float], cleanupForegroundCleanupForeground8Path: Optional[int], cleanupForegroundCleanupForeground8BrushRadius: Optional[float], cleanupForegroundCleanupForeground8BrushPressure: Optional[float], cleanupForegroundCleanupForeground9Path: Optional[int], cleanupForegroundCleanupForeground9BrushRadius: Optional[float], cleanupForegroundCleanupForeground9BrushPressure: Optional[float], cleanupForegroundCleanupForeground10Path: Optional[int], cleanupForegroundCleanupForeground10BrushRadius: Optional[float], cleanupForegroundCleanupForeground10BrushPressure: Optional[float], cleanupBackgroundCleanupBackground1Path: Optional[int], cleanupBackgroundCleanupBackground1BrushRadius: Optional[float], cleanupBackgroundCleanupBackground1BrushPressure: Optional[float], cleanupBackgroundCleanupBackground2Path: Optional[int], cleanupBackgroundCleanupBackground2BrushRadius: Optional[float], cleanupBackgroundCleanupBackground2BrushPressure: Optional[float], cleanupBackgroundCleanupBackground3Path: Optional[int], cleanupBackgroundCleanupBackground3BrushRadius: Optional[float], cleanupBackgroundCleanupBackground3BrushPressure: Optional[float], cleanupBackgroundCleanupBackground4Path: Optional[int], cleanupBackgroundCleanupBackground4BrushRadius: Optional[float], cleanupBackgroundCleanupBackground4BrushPressure: Optional[float], cleanupBackgroundCleanupBackground5Path: Optional[int], cleanupBackgroundCleanupBackground5BrushRadius: Optional[float], cleanupBackgroundCleanupBackground5BrushPressure: Optional[float], cleanupBackgroundCleanupBackground6Path: Optional[int], cleanupBackgroundCleanupBackground6BrushRadius: Optional[float], cleanupBackgroundCleanupBackground6BrushPressure: Optional[float], cleanupBackgroundCleanupBackground7Path: Optional[int], cleanupBackgroundCleanupBackground7BrushRadius: Optional[float], cleanupBackgroundCleanupBackground7BrushPressure: Optional[float], cleanupBackgroundCleanupBackground8Path: Optional[int], cleanupBackgroundCleanupBackground8BrushRadius: Optional[float], cleanupBackgroundCleanupBackground8BrushPressure: Optional[float], cleanupBackgroundCleanupBackground9Path: Optional[int], cleanupBackgroundCleanupBackground9BrushRadius: Optional[float], cleanupBackgroundCleanupBackground9BrushPressure: Optional[float], cleanupBackgroundCleanupBackground10Path: Optional[int], cleanupBackgroundCleanupBackground10BrushRadius: Optional[float], cleanupBackgroundCleanupBackground10BrushPressure: Optional[float], singleMaskHighlightRadius: Optional[float], edgeThin: Optional[float], edgeFeather: Optional[float], edgeThreshold: Optional[float], invertExtraction: Optional[bool], blendWithOriginal: Optional[float]) -> Effect:
        """Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            foreground: Foreground (Inside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground1: Foreground 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground2: Foreground 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground3: Foreground 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground4: Foreground 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground5: Foreground 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground6: Foreground 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground7: Foreground 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground8: Foreground 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground9: Foreground 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalForegroundForeground10: Foreground 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            background: Background (Outside) (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground1: Background 1 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground2: Background 2 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground3: Background 3 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground4: Background 4 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground5: Background 5 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground6: Background 6 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground7: Background 7 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground8: Background 8 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground9: Background 9 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            additionalBackgroundBackground10: Background 10 (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground1Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground1BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground1BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground2Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground2BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground2BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground3Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground3BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground3BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground4Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground4BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground4BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground5Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground5BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground5BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground6Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground6BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground6BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground7Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground7BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground7BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground8Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground8BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground8BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground9Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground9BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground9BrushPressure: Brush Pressure [range 0..100].
            cleanupForegroundCleanupForeground10Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupForegroundCleanupForeground10BrushRadius: Brush Radius [range 0..1000].
            cleanupForegroundCleanupForeground10BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground1Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground1BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground1BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground2Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground2BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground2BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground3Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground3BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground3BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground4Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground4BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground4BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground5Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground5BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground5BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground6Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground6BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground6BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground7Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground7BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground7BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground8Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground8BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground8BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground9Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground9BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground9BrushPressure: Brush Pressure [range 0..100].
            cleanupBackgroundCleanupBackground10Path: Path (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            cleanupBackgroundCleanupBackground10BrushRadius: Brush Radius [range 0..1000].
            cleanupBackgroundCleanupBackground10BrushPressure: Brush Pressure [range 0..100].
            singleMaskHighlightRadius: Single Mask Highlight Radius [range 0..100].
            edgeThin: Edge Thin [range -10..10].
            edgeFeather: Edge Feather [range 0..100].
            edgeThreshold: Edge Threshold [range 0..100].
            invertExtraction: Invert Extraction.
            blendWithOriginal: Blend with Original [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_inner_outer_key(cls, options: CreateInnerOuterKeyOptions) -> Effect:
        """Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Inner/Outer Key` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_inner_outer_key(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Inner/Outer Key` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateInnerOuterKeyOptions) else CreateInnerOuterKeyOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_inner_outer_key(CreateInnerOuterKeyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_key_cleaner(cls, additionalEdgeRadius: Optional[float], reduceChatter: Optional[bool], alphaContrast: Optional[float], strength: Optional[float]) -> Effect:
        """Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            additionalEdgeRadius: Additional Edge Radius [range 0..100].
            reduceChatter: Reduce Chatter.
            alphaContrast: Alpha Contrast [range 100..500].
            strength: Strength [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_key_cleaner(cls, options: CreateKeyCleanerOptions) -> Effect:
        """Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Key Cleaner` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_key_cleaner(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Key Cleaner` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateKeyCleanerOptions) else CreateKeyCleanerOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_key_cleaner(CreateKeyCleanerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_line_removal(cls, pointA: Optional[Vector2], pointB: Optional[Vector2], removalStyle: Optional[int], thickness: Optional[float], slope: Optional[float], mirrorBlend: Optional[float], frameOffset: Optional[float]) -> Effect:
        """Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            pointA: Point A.
            pointB: Point B.
            removalStyle: Removal Style (0: Fade, 1: Frame Offset, 2: Displace, 3: Displace Horizontal).
            thickness: Thickness [range 0..100].
            slope: Slope [range 0..100].
            mirrorBlend: Mirror Blend [range 0..100].
            frameOffset: Frame Offset [range -100..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_line_removal(cls, options: CreateLineRemovalOptions) -> Effect:
        """Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Line Removal` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_line_removal(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Line Removal` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLineRemovalOptions) else CreateLineRemovalOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_line_removal(CreateLineRemovalRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_linear_color_key(cls, view: Optional[int], keyColor: Optional[Color4], matchColors: Optional[int], tolerance: Optional[float], softness: Optional[float], keyOperation: Optional[int]) -> Effect:
        """Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Final Output, 1: Source Only, 2: Matte Only).
            keyColor: Key Color.
            matchColors: Match colors (0: Using RGB, 1: Using Hue, 2: Using Chroma).
            tolerance: Matching Tolerance [range 0..100].
            softness: Matching Softness [range 0..100].
            keyOperation: Key Operation (0: Key Colors, 1: Keep Colors).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_linear_color_key(cls, options: CreateLinearColorKeyOptions) -> Effect:
        """Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Linear Color Key` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_linear_color_key(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Linear Color Key` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateLinearColorKeyOptions) else CreateLinearColorKeyOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_linear_color_key(CreateLinearColorKeyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_screen_color_key(cls, view: Optional[int], unpremultiplyResult: Optional[bool], screenColour: Optional[Color4], screenGain: Optional[float], screenBalance: Optional[float], despillBias: Optional[Color4], alphaBias: Optional[Color4], lockBiasesTogether: Optional[bool], screenPreblur: Optional[float], screenMatteClipBlack: Optional[float], screenMatteClipWhite: Optional[float], screenMatteClipRollback: Optional[float], screenMatteScreenShrinkGrow: Optional[float], screenMatteScreenSoftness: Optional[float], screenMatteScreenDespotBlack: Optional[float], screenMatteScreenDespotWhite: Optional[float], screenMatteReplaceMethod: Optional[int], screenMatteReplaceColour: Optional[Color4], insideMaskInsideMask: Optional[int], insideMaskInsideMaskSoftness: Optional[float], insideMaskInvertInsideMask: Optional[bool], insideMaskInsideReplaceMethod: Optional[int], insideMaskInsideReplaceColour: Optional[Color4], insideMaskSourceAlpha: Optional[int], outsideMaskOutsideMask: Optional[int], outsideMaskOutsideMaskSoftness: Optional[float], outsideMaskInvertOutsideMask: Optional[bool], foregroundColourCorrectionEnableColourCorrection: Optional[bool], foregroundColourCorrectionSaturation: Optional[float], foregroundColourCorrectionContrast: Optional[float], foregroundColourCorrectionBrightness: Optional[float], foregroundColourCorrectionColourSuppression: Optional[int], foregroundColourCorrectionSuppressionBalance: Optional[float], foregroundColourCorrectionSuppressionAmount: Optional[float], foregroundColourCorrectionColourBalanceHue: Optional[float], foregroundColourCorrectionColourBalanceSaturation: Optional[float], edgeColourCorrectionEnableEdgeColourCorrection: Optional[bool], edgeColourCorrectionEdgeHardness: Optional[float], edgeColourCorrectionEdgeSoftness: Optional[float], edgeColourCorrectionEdgeGrow: Optional[float], edgeColourCorrectionEdgeSaturation: Optional[float], edgeColourCorrectionEdgeContrast: Optional[float], edgeColourCorrectionEdgeBrightness: Optional[float], edgeColourCorrectionEdgeColourSuppression: Optional[int], edgeColourCorrectionEdgeSuppressionBalance: Optional[float], edgeColourCorrectionEdgeSuppressionAmount: Optional[float], edgeColourCorrectionEdgeColourBalanceHue: Optional[float], edgeColourCorrectionEdgeColourBalanceSaturation: Optional[float], sourceCropsXMethod: Optional[int], sourceCropsYMethod: Optional[int], sourceCropsEdgeColour: Optional[Color4], sourceCropsEdgeColourAlpha: Optional[float], sourceCropsCropLeft: Optional[float], sourceCropsCropRight: Optional[float], sourceCropsCropTop: Optional[float], sourceCropsCropBottom: Optional[float]) -> Effect:
        """Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Source, 1: Source Alpha, 2: Corrected Source, 3: Colour Correction Edges, 4: Screen Matte, 5: Inside Mask, 6: Outside Mask, 7: Combined Matte, 8: Status, 9: Intermediate Result, 10: Final Result).
            unpremultiplyResult: Unpremultiply Result.
            screenColour: Screen Colour.
            screenGain: Screen Gain [range 0..200].
            screenBalance: Screen Balance [range 0..100].
            despillBias: Despill Bias.
            alphaBias: Alpha Bias.
            lockBiasesTogether: Lock Biases Together.
            screenPreblur: Screen Pre-blur [range 0..100].
            screenMatteClipBlack: Clip Black [range 0..100].
            screenMatteClipWhite: Clip White [range 0..100].
            screenMatteClipRollback: Clip Rollback [range 0..100].
            screenMatteScreenShrinkGrow: Screen Shrink/Grow [range -100..100].
            screenMatteScreenSoftness: Screen Softness [range 0..100].
            screenMatteScreenDespotBlack: Screen Despot Black [range 0..100].
            screenMatteScreenDespotWhite: Screen Despot White [range 0..100].
            screenMatteReplaceMethod: Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
            screenMatteReplaceColour: Replace Colour.
            insideMaskInsideMask: Inside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            insideMaskInsideMaskSoftness: Inside Mask Softness [range 0..100].
            insideMaskInvertInsideMask: Invert.
            insideMaskInsideReplaceMethod: Replace Method (0: None, 1: Source, 2: Hard Colour, 3: Soft Colour).
            insideMaskInsideReplaceColour: Replace Colour.
            insideMaskSourceAlpha: Source Alpha (0: Ignore, 1: Add to Inside Mask, 2: Normal).
            outsideMaskOutsideMask: Outside Mask (0: None, 1: Mask 1, 2: Mask 2, 3: Mask 3, 4: Mask 4, 5: Mask 5, 6: Mask 6, 7: Mask 7, 8: Mask 8, 9: Mask 9, 10: Mask 10).
            outsideMaskOutsideMaskSoftness: Outside Mask Softness [range 0..100].
            outsideMaskInvertOutsideMask: Invert.
            foregroundColourCorrectionEnableColourCorrection: Enable Colour Correction.
            foregroundColourCorrectionSaturation: Saturation [range 0..400].
            foregroundColourCorrectionContrast: Contrast [range -100..100].
            foregroundColourCorrectionBrightness: Brightness [range -100..100].
            foregroundColourCorrectionColourSuppression: Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
            foregroundColourCorrectionSuppressionBalance: Suppression Balance [range 0..100].
            foregroundColourCorrectionSuppressionAmount: Suppression Amount [range 0..100].
            foregroundColourCorrectionColourBalanceHue: Colour Balance Hue.
            foregroundColourCorrectionColourBalanceSaturation: Colour Balance Saturation [range 0..100].
            edgeColourCorrectionEnableEdgeColourCorrection: Enable Edge Colour Correction.
            edgeColourCorrectionEdgeHardness: Edge Hardness [range 0..100].
            edgeColourCorrectionEdgeSoftness: Edge Softness [range 0..100].
            edgeColourCorrectionEdgeGrow: Edge Grow [range 0..100].
            edgeColourCorrectionEdgeSaturation: Saturation [range 0..400].
            edgeColourCorrectionEdgeContrast: Contrast [range -100..100].
            edgeColourCorrectionEdgeBrightness: Brightness [range -100..100].
            edgeColourCorrectionEdgeColourSuppression: Colour Suppression (0: None, 1: Red, 2: Green, 3: Blue, 4: Cyan, 5: Magenta, 6: Yellow).
            edgeColourCorrectionEdgeSuppressionBalance: Suppression Balance [range 0..100].
            edgeColourCorrectionEdgeSuppressionAmount: Suppression Amount [range 0..100].
            edgeColourCorrectionEdgeColourBalanceHue: Colour Balance Hue.
            edgeColourCorrectionEdgeColourBalanceSaturation: Colour Balance Saturation [range 0..100].
            sourceCropsXMethod: X Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
            sourceCropsYMethod: Y Method (0: Colour, 1: Repeat, 2: Reflect, 3: Wrap).
            sourceCropsEdgeColour: Edge Colour.
            sourceCropsEdgeColourAlpha: Edge Colour Alpha [range 0..100].
            sourceCropsCropLeft: Left [range 0..100].
            sourceCropsCropRight: Right [range 0..100].
            sourceCropsCropTop: Top [range 0..100].
            sourceCropsCropBottom: Bottom [range 0..100].

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_screen_color_key(cls, options: CreateScreenColorKeyOptions) -> Effect:
        """Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Screen Color Key` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_screen_color_key(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Screen Color Key` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateScreenColorKeyOptions) else CreateScreenColorKeyOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_screen_color_key(CreateScreenColorKeyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_screen_key(cls, view: Optional[int], screenColor: Optional[Color4], screenGain: Optional[float], screenBalance: Optional[float], despill: Optional[float], clipBlack: Optional[float], clipWhite: Optional[float], screenPreblur: Optional[float], screenShrinkGrow: Optional[float], screenSoftness: Optional[float], edgeColor: Optional[int]) -> Effect:
        """Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            view: View (0: Final Result, 1: Screen Matte, 2: Status, 3: Source).
            screenColor: Screen Colour.
            screenGain: Screen Gain [range 0..200].
            screenBalance: Screen Balance [range 0..100].
            despill: Despill [range 0..100].
            clipBlack: Clip Black [range 0..100].
            clipWhite: Clip White [range 0..100].
            screenPreblur: Screen Pre-blur [range 0..100].
            screenShrinkGrow: Screen Shrink/Grow [range -50..50].
            screenSoftness: Screen Softness [range 0..100].
            edgeColor: Edge Colour (0: Screen Subtract, 1: Source).

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_screen_key(cls, options: CreateScreenKeyOptions) -> Effect:
        """Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Screen Key` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_screen_key(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Screen Key` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateScreenKeyOptions) else CreateScreenKeyOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_screen_key(CreateScreenKeyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_unmult(cls, backgroundColor: Optional[int], blackLevel: Optional[float], whiteLevel: Optional[float], softness: Optional[float], removeColorMatting: Optional[bool], clipHdrResults: Optional[bool]) -> Effect:
        """Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            backgroundColor: Background Color (0: Black, 1: White).
            blackLevel: Black Level [range 0..100].
            whiteLevel: White Level [range 0..100].
            softness: Softness [range 0..100].
            removeColorMatting: Remove Color Matting.
            clipHdrResults: Clip HDR Results.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_unmult(cls, options: CreateUnmultOptions) -> Effect:
        """Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Unmult` Keying effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_unmult(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Unmult` Keying effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateUnmultOptions) else CreateUnmultOptions(*args, **kwargs)
        return KeyingEffectsAPI(cls._configuration()).create_unmult(CreateUnmultRequest(**to_kwargs(options)))
