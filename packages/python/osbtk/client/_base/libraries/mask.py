from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.mask_api import MaskAPI
from osbtk.models.storyboard.mask import Mask
from osbtk.models.api.storyboard.mask_layer_request import MaskLayerRequest
from osbtk.models.api.storyboard.mask_layer_result import MaskLayerResult
from osbtk.models.storyboard.mask_options import MaskOptions
from osbtk.models.api.storyboard.mask_sprite_request import MaskSpriteRequest
from osbtk.models.api.storyboard.mask_sprite_result import MaskSpriteResult
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.storyboard.storyboard_sprite import StoryboardSprite
from osbtk.client.options import MaskLayerOptions, MaskSpriteOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Mask(ABC):
    """The stateless osb_client `Mask` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Mask` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> MaskAPI:
        """Returns the generated `Mask` API bound to the stateless native bridge."""
        return MaskAPI(cls._configuration())

    @overload
    @classmethod
    def layer(cls, storyboard: Storyboard, layer: str, mask: Mask) -> MaskLayerResult:
        """Mask every sprite of a storyboard layer.

        Args:
            storyboard: The storyboard.
            layer: The identifier of the layer whose sprites are masked.
            mask: The mask.

        Returns:
            The masked storyboard
        """
        ...

    @overload
    @classmethod
    def layer(cls, storyboard: Storyboard, layer: str, mask: Mask, *, options: Optional[MaskOptions] = None) -> MaskLayerResult:
        """Mask every sprite of a storyboard layer.

        Args:
            storyboard: The storyboard.
            layer: The identifier of the layer whose sprites are masked.
            mask: The mask.

        Returns:
            The masked storyboard
        """
        ...

    @overload
    @classmethod
    def layer(cls, options: MaskLayerOptions) -> MaskLayerResult:
        """Mask every sprite of a storyboard layer.

        Args:
            options: `Mask.layer`.

        Returns:
            The masked storyboard
        """
        ...

    @classmethod
    def layer(cls, *args: object, **kwargs: object) -> MaskLayerResult:
        """Mask every sprite of a storyboard layer.

        Returns:
            The masked storyboard
        """
        options = args[0] if args and isinstance(args[0], MaskLayerOptions) else MaskLayerOptions(*args, **kwargs)
        return MaskAPI(cls._configuration()).layer(MaskLayerRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def sprite(cls, sprite: StoryboardSprite, mask: Mask) -> MaskSpriteResult:
        """Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.

        Args:
            sprite: The sprite to mask.
            mask: The mask.

        Returns:
            The masked sprite
        """
        ...

    @overload
    @classmethod
    def sprite(cls, sprite: StoryboardSprite, mask: Mask, *, options: Optional[MaskOptions] = None) -> MaskSpriteResult:
        """Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.

        Args:
            sprite: The sprite to mask.
            mask: The mask.

        Returns:
            The masked sprite
        """
        ...

    @overload
    @classmethod
    def sprite(cls, options: MaskSpriteOptions) -> MaskSpriteResult:
        """Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.

        Args:
            options: `Mask.sprite`.

        Returns:
            The masked sprite
        """
        ...

    @classmethod
    def sprite(cls, *args: object, **kwargs: object) -> MaskSpriteResult:
        """Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.

        Returns:
            The masked sprite
        """
        options = args[0] if args and isinstance(args[0], MaskSpriteOptions) else MaskSpriteOptions(*args, **kwargs)
        return MaskAPI(cls._configuration()).sprite(MaskSpriteRequest(**to_kwargs(options)))
