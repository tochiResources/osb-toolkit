from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.effects.paint_effects_api import PaintEffectsAPI
from osbtk.models.api.effects.create_paint_request import CreatePaintRequest
from osbtk.models.effects.effect import Effect
from osbtk.client.options import CreatePaintOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class PaintEffects(ABC):
    """The stateless osb_client `PaintEffects` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `PaintEffects` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> PaintEffectsAPI:
        """Returns the generated `PaintEffects` API bound to the stateless native bridge."""
        return PaintEffectsAPI(cls._configuration())

    @overload
    @classmethod
    def create_paint(cls, onTransparent: Optional[bool]) -> Effect:
        """Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.

        Args:
            onTransparent: Paint on Transparent.

        Returns:
            The configured effect model
        """
        ...

    @overload
    @classmethod
    def create_paint(cls, options: CreatePaintOptions) -> Effect:
        """Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.

        Args:
            options: Request to create the `Paint` Paint effect.

        Returns:
            The configured effect model
        """
        ...

    @classmethod
    def create_paint(cls, *args: object, **kwargs: object) -> Effect:
        """Create a configured `Paint` Paint effect model with EffectCraft's parameters and defaults.

        Returns:
            The configured effect model
        """
        options = args[0] if args and isinstance(args[0], CreatePaintOptions) else CreatePaintOptions(*args, **kwargs)
        return PaintEffectsAPI(cls._configuration()).create_paint(CreatePaintRequest(**to_kwargs(options)))
