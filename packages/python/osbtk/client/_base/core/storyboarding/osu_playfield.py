from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboarding.osu_playfield_api import OsuPlayfieldAPI
from osbtk.models.core.box2 import Box2
from osbtk.models.beatmap.hit_object import HitObject
from osbtk.models.api.beatmap.hit_object_position_request import HitObjectPositionRequest
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import HitObjectPositionOptions, to_kwargs
from typing import Any, ClassVar, Dict, List, Optional, Union
from typing import overload


class OsuPlayfield(ABC):
    """The stateless osb_client `OsuPlayfield` base client."""

    # The compact playfield bottom-centre origin in storyboard pixels (320, 480).
    Bottom: ClassVar[Vector2] = Vector2(x=320, y=480)

    # The compact playfield bottom-centre origin in storyboard pixels (320, 480).
    BottomCentre: ClassVar[Vector2] = Vector2(x=320, y=480)

    # The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
    BottomCentreWidescreen: ClassVar[Vector2] = Vector2(x=320, y=480)

    # The compact playfield bottom-left origin in storyboard pixels (0, 480).
    BottomLeft: ClassVar[Vector2] = Vector2(x=0, y=480)

    # The widescreen playfield bottom-left origin in storyboard pixels (-107, 480).
    BottomLeftWidescreen: ClassVar[Vector2] = Vector2(x=-107, y=480)

    # The compact playfield bottom-right origin in storyboard pixels (640, 480).
    BottomRight: ClassVar[Vector2] = Vector2(x=640, y=480)

    # The widescreen playfield bottom-right origin in storyboard pixels (747, 480).
    BottomRightWidescreen: ClassVar[Vector2] = Vector2(x=747, y=480)

    # The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
    BottomWidescreen: ClassVar[Vector2] = Vector2(x=320, y=480)

    # The storyboard centre origin (320, 240).
    Centre: ClassVar[Vector2] = Vector2(x=320, y=240)

    # The compact playfield centre-left origin in storyboard pixels (0, 240).
    CentreLeft: ClassVar[Vector2] = Vector2(x=0, y=240)

    # The widescreen playfield centre-left origin in storyboard pixels (-107, 240).
    CentreLeftWidescreen: ClassVar[Vector2] = Vector2(x=-107, y=240)

    # The compact playfield centre-right origin in storyboard pixels (640, 240).
    CentreRight: ClassVar[Vector2] = Vector2(x=640, y=240)

    # The widescreen playfield centre-right origin in storyboard pixels (747, 240).
    CentreRightWidescreen: ClassVar[Vector2] = Vector2(x=747, y=240)

    # The widescreen storyboard centre origin (320, 240).
    CentreWidescreen: ClassVar[Vector2] = Vector2(x=320, y=240)

    # The osu! playfield height in osu! pixels (384).
    Height: ClassVar[float] = 384

    # The stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
    HitobjectStackingOffset: ClassVar[float] = 6.4

    # The base hit-object radius before circle-size scaling (64).
    ObjectRadius: ClassVar[float] = 64

    # The osu! playfield (editor grid) centre in playfield coordinates (256, 192).
    PlayfieldCentre: ClassVar[Vector2] = Vector2(x=256, y=192)

    # The osu! playfield (editor grid) size in osu! pixels (512x384).
    Size: ClassVar[Vector2] = Vector2(x=512, y=384)

    # The compact storyboard bounds (0, 0) to (640, 480).
    StoryboardBounds: ClassVar[Box2] = Box2(max=Vector2(x=640, y=480), min=Vector2(x=0, y=0))

    # The offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
    StoryboardOffset: ClassVar[Vector2] = Vector2(x=64, y=56)

    # The compact storyboard canvas size (640x480).
    StoryboardSize: ClassVar[Vector2] = Vector2(x=640, y=480)

    # The widescreen storyboard bounds (-107, 0) to (747, 480).
    StoryboardWidescreenBounds: ClassVar[Box2] = Box2(max=Vector2(x=747, y=480), min=Vector2(x=-107, y=0))

    # The widescreen storyboard canvas size (854x480).
    StoryboardWidescreenSize: ClassVar[Vector2] = Vector2(x=854, y=480)

    # The compact playfield top-centre origin in storyboard pixels (320, 0).
    TopCentre: ClassVar[Vector2] = Vector2(x=320, y=0)

    # The widescreen playfield top-centre origin in storyboard pixels (320, 0).
    TopCentreWidescreen: ClassVar[Vector2] = Vector2(x=320, y=0)

    # The compact playfield top-left origin in storyboard pixels (0, 0).
    TopLeft: ClassVar[Vector2] = Vector2(x=0, y=0)

    # The widescreen playfield top-left origin in storyboard pixels (-107, 0).
    TopLeftWidescreen: ClassVar[Vector2] = Vector2(x=-107, y=0)

    # The compact playfield top-right origin in storyboard pixels (640, 0).
    TopRight: ClassVar[Vector2] = Vector2(x=640, y=0)

    # The widescreen playfield top-right origin in storyboard pixels (747, 0).
    TopRightWidescreen: ClassVar[Vector2] = Vector2(x=747, y=0)

    # The osu! playfield width in osu! pixels (512).
    Width: ClassVar[float] = 512

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `OsuPlayfield` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> OsuPlayfieldAPI:
        """Returns the generated `OsuPlayfield` API bound to the stateless native bridge."""
        return OsuPlayfieldAPI(cls._configuration())

    @classmethod
    def get_centre(cls) -> Vector2:
        """Return the storyboard centre (320, 240).

        Returns:
            The storyboard centre (320, 240)
        """
        return OsuPlayfieldAPI(cls._configuration()).get_centre()

    @classmethod
    def get_hitobject_stacking_offset(cls) -> float:
        """Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).

        Returns:
            The base hit-object stacking offset (6.4)
        """
        return OsuPlayfieldAPI(cls._configuration()).get_hitobject_stacking_offset().value

    @classmethod
    def get_object_radius(cls) -> float:
        """Return the base osu! hit-object radius before circle-size scaling (64).

        Returns:
            The base hit-object radius (64)
        """
        return OsuPlayfieldAPI(cls._configuration()).get_object_radius().value

    @classmethod
    def get_playfield_centre(cls) -> Vector2:
        """Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).

        Returns:
            The osu! playfield centre in playfield coordinates (256, 192)
        """
        return OsuPlayfieldAPI(cls._configuration()).get_playfield_centre()

    @classmethod
    def get_size(cls) -> Vector2:
        """Return the osu! playfield (editor grid) size in osu! pixels (512x384).

        Returns:
            The osu! playfield size (512x384)
        """
        return OsuPlayfieldAPI(cls._configuration()).get_size()

    @classmethod
    def get_storyboard_bounds(cls) -> Box2:
        """Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).

        Returns:
            The compact storyboard bounds
        """
        return OsuPlayfieldAPI(cls._configuration()).get_storyboard_bounds()

    @classmethod
    def get_storyboard_offset(cls) -> Vector2:
        """Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).

        Returns:
            The playfield-to-storyboard offset (64, 56)
        """
        return OsuPlayfieldAPI(cls._configuration()).get_storyboard_offset()

    @classmethod
    def get_storyboard_size(cls) -> Vector2:
        """Return the compact storyboard canvas size used for playfield conversion (640x480).

        Returns:
            The compact storyboard size (640x480)
        """
        return OsuPlayfieldAPI(cls._configuration()).get_storyboard_size()

    @classmethod
    def get_storyboard_widescreen_bounds(cls) -> Box2:
        """Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).

        Returns:
            The widescreen storyboard bounds
        """
        return OsuPlayfieldAPI(cls._configuration()).get_storyboard_widescreen_bounds()

    @classmethod
    def get_storyboard_widescreen_size(cls) -> Vector2:
        """Return the widescreen storyboard canvas size (854x480).

        Returns:
            The widescreen storyboard size (854x480)
        """
        return OsuPlayfieldAPI(cls._configuration()).get_storyboard_widescreen_size()

    @overload
    @classmethod
    def hit_object_position_at(cls, hitObject: HitObject, time: float) -> Vector2:
        """Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.

        Args:
            hitObject: The hit object to sample (only this object is sent, not its beatmap).
            time: The query time in milliseconds.

        Returns:
            The hit object's position
        """
        ...

    @overload
    @classmethod
    def hit_object_position_at(cls, options: HitObjectPositionOptions) -> Vector2:
        """Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.

        Args:
            options: A position query against one hit object.

        Returns:
            The hit object's position
        """
        ...

    @classmethod
    def hit_object_position_at(cls, *args: object, **kwargs: object) -> Vector2:
        """Return a hit object's position in osu! playfield coordinates at a time, following slider paths and repeats.

        Returns:
            The hit object's position
        """
        options = args[0] if args and isinstance(args[0], HitObjectPositionOptions) else HitObjectPositionOptions(*args, **kwargs)
        return OsuPlayfieldAPI(cls._configuration()).hit_object_position_at(HitObjectPositionRequest(**to_kwargs(options)))
