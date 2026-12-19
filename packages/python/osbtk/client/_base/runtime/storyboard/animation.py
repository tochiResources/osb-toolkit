from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.animation_api import AnimationAPI
from osbtk.api.storyboard.sprite_api import SpriteAPI
from osbtk.client._base.runtime.storyboard.sprite import Sprite
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.storyboard.animation_info import AnimationInfo
from osbtk.models.storyboard.animation_state import AnimationState
from osbtk.models.api.media.frame_index_result import FrameIndexResult
from osbtk.models.api.storyboard.handle_request import HandleRequest
from osbtk.models.api.storyboard.sprite_configure_request import SpriteConfigureRequest
from osbtk.models.api.storyboard.sprite_time_request import SpriteTimeRequest
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import SpriteConfigureOptions, SpriteTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Animation(Sprite):
    """The osb_client `Animation` abstract base client."""

    def __init__(self, configuration: ApiClient, api: AnimationAPI, sprites: SpriteAPI, layer: int, sprite: int) -> None:
        """Binds this client to an animation handle."""
        super().__init__(configuration, sprites, layer, sprite)
        self._configuration = configuration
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

    def configure(self, options: SpriteConfigureOptions) -> AnimationInfo:
        """Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information.

        Returns:
            The configured animation information
        """
        return self._animation_api.configure(SpriteConfigureRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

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

    def info(self) -> AnimationInfo:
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
    def state_at(self, time: float) -> AnimationState:
        """Sample the animation sprite's state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The sampled animation sprite state
        """
        ...

    @overload
    def state_at(self, options: SpriteTimeOptions) -> AnimationState:
        """Sample the animation sprite's state at a time.

        Args:
            options: A sprite handle pair plus a sample time.

        Returns:
            The sampled animation sprite state
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> AnimationState:
        """Sample the animation sprite's state at a time.

        Returns:
            The sampled animation sprite state
        """
        options = args[0] if args and isinstance(args[0], SpriteTimeOptions) else SpriteTimeOptions(*args, **kwargs)
        return self._animation_api.state_at(SpriteTimeRequest(layer=self._layer, sprite=self._sprite, **to_kwargs(options)))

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
