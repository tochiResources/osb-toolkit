from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.animation_api import AnimationAPI
from ....api.sprite_api import SpriteAPI
from .sprite import Sprite
from ....models.frame_index_result import FrameIndexResult
from ....models.handle_request import HandleRequest
from ....models.sprite_info import SpriteInfo
from ....models.sprite_time_request import SpriteTimeRequest
from ....client_support import Disposable
from ...options import SpriteTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Animation(Sprite):
    """The osb_client `Animation` abstract base client."""

    def __init__(self, api: AnimationAPI, sprites: SpriteAPI, layer: int, sprite: int) -> None:
        """Binds this client to an animation handle."""
        super().__init__(sprites, layer, sprite)
        self._animation_api = api

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Animation":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    def end_time(self) -> float:
        """Return the effective end time of the animation sprite in milliseconds.

        Returns:
            The animation's effective end time in milliseconds
        """
        return self._animation_api.end_time(HandleRequest(layer=self._layer, sprite=self._sprite)).value

    @overload
    def frame_at(self, time: float) -> FrameIndexResult:
        """Return the frame index active at the requested time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The active animation frame
        """
        ...

    @overload
    def frame_at(self, options: SpriteTimeOptions) -> FrameIndexResult:
        """Return the frame index active at the requested time.

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            The active animation frame
        """
        ...

    def frame_at(self, *args: object, **kwargs: object) -> FrameIndexResult:
        """Return the frame index active at the requested time.

        Returns:
            The active animation frame
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._animation_api.frame_at(SpriteTimeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

    def info(self) -> SpriteInfo:
        """Return the animation sprite's initial state and frame metadata.

        Returns:
            The animation sprite's initial state and animation metadata
        """
        return self._animation_api.info(HandleRequest(layer=self._layer, sprite=self._sprite))

    def loop_duration(self) -> float:
        """Return the duration of one complete animation loop in milliseconds.

        Returns:
            The duration of one animation loop in milliseconds
        """
        return self._animation_api.loop_duration(HandleRequest(layer=self._layer, sprite=self._sprite)).value

    @overload
    def texture_path_at(self, time: float) -> str:
        """Return the frame-numbered texture path active at the requested time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The frame-numbered texture path at the time
        """
        ...

    @overload
    def texture_path_at(self, options: SpriteTimeOptions) -> str:
        """Return the frame-numbered texture path active at the requested time.

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            The frame-numbered texture path at the time
        """
        ...

    def texture_path_at(self, *args: object, **kwargs: object) -> str:
        """Return the frame-numbered texture path active at the requested time.

        Returns:
            The frame-numbered texture path at the time
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._animation_api.texture_path_at(SpriteTimeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options))).value
