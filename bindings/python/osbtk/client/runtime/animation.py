from __future__ import annotations

from ...api.animation_api import AnimationAPI
from ...models.animation_meta import AnimationMeta
from ...models.frame_index_result import FrameIndexResult
from ...models.handle_request import HandleRequest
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

    @overload
    def frame_at(self, time: float) -> FrameIndexResult:
        """A sprite handle pair plus a sample time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The active animation frame
        """
        ...

    @overload
    def frame_at(self, options: SpriteTimeOptions) -> FrameIndexResult:
        """A sprite handle pair plus a sample time.

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            The active animation frame
        """
        ...

    def frame_at(self, *args: object, **kwargs: object) -> FrameIndexResult:
        """A sprite handle pair plus a sample time.

        Returns:
            The active animation frame
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._api.frame_at(SpriteTimeRequest(**to_kwargs(options)))

    def info(self) -> AnimationMeta:
        """A sprite handle pair.

        Returns:
            The sprite's animation metadata
        """
        return self._api.info(HandleRequest())
