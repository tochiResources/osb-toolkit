from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.image_gen_api import ImageGenAPI
from ....models.atlas_request import AtlasRequest
from ....models.atlas_result import AtlasResult
from ....models.image_info import ImageInfo
from ....models.render_shapes_request import RenderShapesRequest
from ....models.rgba_color import RgbaColor
from ....models.shape import Shape
from ....client_support import Disposable
from ...options import AtlasOptions, RenderShapesOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class ImageGen(Disposable, ABC):
    """The osb_client `ImageGen` abstract base client."""

    def __init__(self, api: ImageGenAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api
        self._client_closed = False
        self._client_lease = None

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

    def __enter__(self) -> "ImageGen":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def pack_atlas(self, maxWidth: int, output: str, paths: List[str]) -> AtlasResult:
        """Pack frame images into a sprite atlas and return its frames and output metadata.

        Args:
            maxWidth: The maximum atlas width in pixels.
            output: The atlas output path.
            paths: The frame image paths.

        Returns:
            The packed atlas
        """
        ...

    @overload
    def pack_atlas(self, maxWidth: int, output: str, paths: List[str], padding: Optional[int]) -> AtlasResult:
        """Pack frame images into a sprite atlas and return its frames and output metadata.

        Args:
            maxWidth: The maximum atlas width in pixels.
            output: The atlas output path.
            paths: The frame image paths.
            padding: The padding between frames in pixels (default `0`).

        Returns:
            The packed atlas
        """
        ...

    @overload
    def pack_atlas(self, options: AtlasOptions) -> AtlasResult:
        """Pack frame images into a sprite atlas and return its frames and output metadata.

        Args:
            options: A sprite-atlas packing request.

        Returns:
            The packed atlas
        """
        ...

    def pack_atlas(self, *args: object, **kwargs: object) -> AtlasResult:
        """Pack frame images into a sprite atlas and return its frames and output metadata.

        Returns:
            The packed atlas
        """
        options = args[0] if args and isinstance(args[0], AtlasOptions) else AtlasOptions(*args, **kwargs)
        return self._api.pack_atlas(AtlasRequest(**to_kwargs(options)))

    @overload
    def render_shapes(self, width: int, height: int, shapes: List[Shape], output: str) -> ImageInfo:
        """Render vector shapes into an image and return its dimensions and metadata.

        Args:
            width: The canvas width in pixels.
            height: The canvas height in pixels.
            shapes: The shapes to draw, in order.
            output: The output file path (its extension selects the format).

        Returns:
            The rendered image's metadata
        """
        ...

    @overload
    def render_shapes(self, width: int, height: int, shapes: List[Shape], output: str, background: Optional[RgbaColor]) -> ImageInfo:
        """Render vector shapes into an image and return its dimensions and metadata.

        Args:
            width: The canvas width in pixels.
            height: The canvas height in pixels.
            shapes: The shapes to draw, in order.
            output: The output file path (its extension selects the format).
            background: The background colour (default transparent).

        Returns:
            The rendered image's metadata
        """
        ...

    @overload
    def render_shapes(self, width: int, height: int, shapes: List[Shape], output: str, background: Optional[RgbaColor], supersample: Optional[int]) -> ImageInfo:
        """Render vector shapes into an image and return its dimensions and metadata.

        Args:
            width: The canvas width in pixels.
            height: The canvas height in pixels.
            shapes: The shapes to draw, in order.
            output: The output file path (its extension selects the format).
            background: The background colour (default transparent).
            supersample: Render at `n`x and downsample for anti-aliasing (default `1`).

        Returns:
            The rendered image's metadata
        """
        ...

    @overload
    def render_shapes(self, options: RenderShapesOptions) -> ImageInfo:
        """Render vector shapes into an image and return its dimensions and metadata.

        Args:
            options: A shape-rendering request: a canvas, a background and a shape list.

        Returns:
            The rendered image's metadata
        """
        ...

    def render_shapes(self, *args: object, **kwargs: object) -> ImageInfo:
        """Render vector shapes into an image and return its dimensions and metadata.

        Returns:
            The rendered image's metadata
        """
        options = args[0] if args and isinstance(args[0], RenderShapesOptions) else RenderShapesOptions(*args, **kwargs)
        return self._api.render_shapes(RenderShapesRequest(**to_kwargs(options)))
