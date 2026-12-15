from __future__ import annotations

from ...api.animation_api import AnimationAPI
from ...models.frame_index_result import FrameIndexResult
from ...models.handle_request import HandleRequest
from ...models.sprite_info import SpriteInfo
from ...models.sprite_time_request import SpriteTimeRequest
from ..options import SpriteTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Animation:
    """The clean `Animation` client."""

    def __init__(self, api: AnimationAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Animation)

    def end_time(self) -> float:
        """The animation's effective end time in milliseconds

        Returns:
            The animation's effective end time in milliseconds
        """
        return self._api.end_time(HandleRequest()).value

    @overload
    def frame_at(self, time: float) -> FrameIndexResult:
        """The active animation frame

        Args:
            time: The sample time in milliseconds.

        Returns:
            The active animation frame
        """
        ...

    @overload
    def frame_at(self, options: SpriteTimeOptions) -> FrameIndexResult:
        """The active animation frame

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            The active animation frame
        """
        ...

    def frame_at(self, *args: object, **kwargs: object) -> FrameIndexResult:
        """The active animation frame

        Returns:
            The active animation frame
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._api.frame_at(SpriteTimeRequest(**to_kwargs(options)))

    def info(self) -> SpriteInfo:
        """The animation sprite's initial state and animation metadata

        Returns:
            The animation sprite's initial state and animation metadata
        """
        return self._api.info(HandleRequest())

    def loop_duration(self) -> float:
        """The duration of one animation loop in milliseconds

        Returns:
            The duration of one animation loop in milliseconds
        """
        return self._api.loop_duration(HandleRequest()).value

    @overload
    def texture_path_at(self, time: float) -> str:
        """The frame-numbered texture path at the time

        Args:
            time: The sample time in milliseconds.

        Returns:
            The frame-numbered texture path at the time
        """
        ...

    @overload
    def texture_path_at(self, options: SpriteTimeOptions) -> str:
        """The frame-numbered texture path at the time

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            The frame-numbered texture path at the time
        """
        ...

    def texture_path_at(self, *args: object, **kwargs: object) -> str:
        """The frame-numbered texture path at the time

        Returns:
            The frame-numbered texture path at the time
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._api.texture_path_at(SpriteTimeRequest(**to_kwargs(options))).value
