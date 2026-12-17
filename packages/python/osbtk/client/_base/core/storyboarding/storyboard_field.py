from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboarding.storyboard_field_api import StoryboardFieldAPI
from osbtk.models.core.box2 import Box2
from osbtk.models.core.vector2 import Vector2
from typing import Any, ClassVar, Dict, List, Optional, Union


class StoryboardField(ABC):
    """The stateless osb_client `StoryboardField` base client."""

    # The compact storyboard bounds (0, 0) to (640, 480).
    BoundsCompact: ClassVar[Box2] = Box2(max=Vector2(x=640, y=480), min=Vector2(x=0, y=0))

    # The widescreen storyboard bounds (-107, 0) to (747, 480).
    BoundsWidescreen: ClassVar[Box2] = Box2(max=Vector2(x=747, y=480), min=Vector2(x=-107, y=0))

    # The storyboard canvas centre (320, 240).
    Centre: ClassVar[Vector2] = Vector2(x=320, y=240)

    # The storyboard height in pixels (480) for both aspect ratios.
    Height: ClassVar[float] = 480

    # The horizontal widescreen margin on each side of the compact canvas (107).
    OffsetWidescreen: ClassVar[float] = 107

    # The compact 4:3 storyboard canvas size (640x480), the default generator resolution.
    SizeCompact: ClassVar[Vector2] = Vector2(x=640, y=480)

    # The widescreen 16:9 storyboard canvas size (854x480).
    SizeWidescreen: ClassVar[Vector2] = Vector2(x=854, y=480)

    # The compact 4:3 storyboard width in pixels (640).
    WidthCompact: ClassVar[float] = 640

    # The widescreen 16:9 storyboard width in pixels (854).
    WidthWidescreen: ClassVar[float] = 854

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `StoryboardField` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> StoryboardFieldAPI:
        """Returns the generated `StoryboardField` API bound to the stateless native bridge."""
        return StoryboardFieldAPI(cls._configuration())

    @classmethod
    def get_bounds_compact(cls) -> Box2:
        """Return the compact storyboard bounds (0, 0) to (640, 480).

        Returns:
            The compact storyboard bounds
        """
        return StoryboardFieldAPI(cls._configuration()).get_bounds_compact()

    @classmethod
    def get_bounds_widescreen(cls) -> Box2:
        """Return the widescreen storyboard bounds (-107, 0) to (747, 480).

        Returns:
            The widescreen storyboard bounds
        """
        return StoryboardFieldAPI(cls._configuration()).get_bounds_widescreen()

    @classmethod
    def get_size_compact(cls) -> Vector2:
        """Return the compact 4:3 storyboard canvas size (640x480).

        Returns:
            The compact storyboard size (640x480)
        """
        return StoryboardFieldAPI(cls._configuration()).get_size_compact()

    @classmethod
    def get_size_widescreen(cls) -> Vector2:
        """Return the widescreen 16:9 storyboard canvas size (854x480).

        Returns:
            The widescreen storyboard size (854x480)
        """
        return StoryboardFieldAPI(cls._configuration()).get_size_widescreen()
