from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.text_effects_api import TextEffectsAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.api.effects.create_numbers_request import CreateNumbersRequest
from osbtk.models.api.effects.create_timecode_request import CreateTimecodeRequest
from osbtk.models.effects.effect import Effect
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import CreateNumbersOptions, CreateTimecodeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class TextEffects(ABC):
    """The stateless osb_client `TextEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `TextEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> TextEffectsAPI:
        """Returns the generated `TextEffects` API bound to the stateless native bridge."""
        return TextEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_numbers(cls, formatType: Optional[int], formatRandomValues: Optional[bool], formatValue: Optional[float], formatDecimalPlaces: Optional[float], formatCurrentTimeDate: Optional[bool], fillAndStrokePosition: Optional[Vector2], fillAndStrokeDisplayOptions: Optional[int], fillAndStrokeFillColor: Optional[Color4], fillAndStrokeStrokeColor: Optional[Color4], fillAndStrokeStrokeWidth: Optional[float], size: Optional[float], tracking: Optional[float], proportionalSpacing: Optional[bool], compositeOnOriginal: Optional[bool]) -> Effect:
        """Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.

        Args:
            formatType: Type (0: Number, 1: Number [Leading Zeros], 2: Timecode [30], 3: Timecode [25], 4: Timecode [24], 5: Time, 6: Numerical Date, 7: Short Date, 8: Long Date, 9: Hexadecimal).
            formatRandomValues: Random Values.
            formatValue: Value/Offset/Random Max [range -30000..30000].
            formatDecimalPlaces: Decimal Places [range 0..10].
            formatCurrentTimeDate: Current Time/Date.
            fillAndStrokePosition: Position.
            fillAndStrokeDisplayOptions: Display Options (0: Fill Only, 1: Stroke Only, 2: Fill Over Stroke, 3: Stroke Over Fill).
            fillAndStrokeFillColor: Fill Color.
            fillAndStrokeStrokeColor: Stroke Color.
            fillAndStrokeStrokeWidth: Stroke Width [range 0..50].
            size: Size [range 0..512].
            tracking: Tracking [range -100..100].
            proportionalSpacing: Proportional Spacing.
            compositeOnOriginal: Composite On Original.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_numbers(cls, options: CreateNumbersOptions) -> Effect:
        """Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Numbers` Text effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_numbers(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Numbers` Text effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateNumbersOptions) else CreateNumbersOptions(*args, **kwargs)
        return TextEffectsAPI(cls._configuration()).create_numbers(CreateNumbersRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_timecode(cls, displayFormat: Optional[int], timeSource: Optional[int], timeUnits: Optional[float], dropFrame: Optional[bool], startingFrame: Optional[float], textPosition: Optional[Vector2], textSize: Optional[float], textColor: Optional[Color4], showBox: Optional[bool], boxColor: Optional[Color4], opacity: Optional[float], renderOnOriginal: Optional[bool]) -> Effect:
        """Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.

        Args:
            displayFormat: Display Format (0: SMPTE HH:MM:SS:FF, 1: Frames, 2: Feet + Frames (35mm), 3: Feet + Frames (16mm)).
            timeSource: Time Source (0: Layer Source, 1: Composition, 2: Custom).
            timeUnits: Time Units [range 1..120].
            dropFrame: Drop Frame.
            startingFrame: Starting Frame [range -1000000..1000000].
            textPosition: Text Position.
            textSize: Text Size [range 0..512].
            textColor: Text Color.
            showBox: Show Box.
            boxColor: Box Color.
            opacity: Opacity [range 0..100].
            renderOnOriginal: Composite on Original.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_timecode(cls, options: CreateTimecodeOptions) -> Effect:
        """Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Timecode` Text effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_timecode(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Timecode` Text effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreateTimecodeOptions) else CreateTimecodeOptions(*args, **kwargs)
        return TextEffectsAPI(cls._configuration()).create_timecode(CreateTimecodeRequest(**to_kwargs(options)))
