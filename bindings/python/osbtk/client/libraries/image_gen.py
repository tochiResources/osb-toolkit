from __future__ import annotations

from ...api.image_gen_api import ImageGenAPI
from ...models.atlas_request import AtlasRequest
from ...models.atlas_result import AtlasResult
from ...models.image_info import ImageInfo
from ...models.render_shapes_request import RenderShapesRequest
from ...models.rgba_color import RgbaColor
from ...models.shape import Shape
from ..options import AtlasOptions, RenderShapesOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class ImageGen:
    """The clean `ImageGen` client."""

    def __init__(self, api: ImageGenAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, ImageGen)

    @overload
    def pack_atlas(self, maxWidth: int, output: str, paths: List[str]) -> AtlasResult:
        """A sprite-atlas packing request.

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
        """A sprite-atlas packing request.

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
        """A sprite-atlas packing request.

        Args:
            options: A sprite-atlas packing request.

        Returns:
            The packed atlas
        """
        ...

    def pack_atlas(self, *args: object, **kwargs: object) -> AtlasResult:
        """A sprite-atlas packing request.

        Returns:
            The packed atlas
        """
        options = args[0] if args and isinstance(args[0], AtlasOptions) else AtlasOptions(*args, **kwargs)
        return self._api.pack_atlas(AtlasRequest(**to_kwargs(options)))

    @overload
    def render_shapes(self, width: int, height: int, shapes: List[Shape], output: str) -> ImageInfo:
        """A shape-rendering request: a canvas, a background and a shape list.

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
        """A shape-rendering request: a canvas, a background and a shape list.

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
        """A shape-rendering request: a canvas, a background and a shape list.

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
        """A shape-rendering request: a canvas, a background and a shape list.

        Args:
            options: A shape-rendering request: a canvas, a background and a shape list.

        Returns:
            The rendered image's metadata
        """
        ...

    def render_shapes(self, *args: object, **kwargs: object) -> ImageInfo:
        """A shape-rendering request: a canvas, a background and a shape list.

        Returns:
            The rendered image's metadata
        """
        options = args[0] if args and isinstance(args[0], RenderShapesOptions) else RenderShapesOptions(*args, **kwargs)
        return self._api.render_shapes(RenderShapesRequest(**to_kwargs(options)))
