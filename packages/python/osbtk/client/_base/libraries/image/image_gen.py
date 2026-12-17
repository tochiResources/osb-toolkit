from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.image.image_gen_api import ImageGenAPI
from osbtk.models.api.image.atlas_request import AtlasRequest
from osbtk.models.api.image.atlas_result import AtlasResult
from osbtk.models.image.image_info import ImageInfo
from osbtk.models.api.image.render_shapes_request import RenderShapesRequest
from osbtk.models.color.rgba_color import RgbaColor
from osbtk.models.image.shape import Shape
from osbtk.client.options import AtlasOptions, RenderShapesOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class ImageGen(ABC):
    """The stateless osb_client `ImageGen` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `ImageGen` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ImageGenAPI:
        """Returns the generated `ImageGen` API bound to the stateless native bridge."""
        return ImageGenAPI(cls._configuration())

    @overload
    @classmethod
    def pack_atlas(cls, maxWidth: int, output: str, paths: List[str]) -> AtlasResult:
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
    @classmethod
    def pack_atlas(cls, maxWidth: int, output: str, paths: List[str], padding: Optional[int]) -> AtlasResult:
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
    @classmethod
    def pack_atlas(cls, options: AtlasOptions) -> AtlasResult:
        """Pack frame images into a sprite atlas and return its frames and output metadata.

        Args:
            options: A sprite-atlas packing request.

        Returns:
            The packed atlas
        """
        ...

    @classmethod
    def pack_atlas(cls, *args: object, **kwargs: object) -> AtlasResult:
        """Pack frame images into a sprite atlas and return its frames and output metadata.

        Returns:
            The packed atlas
        """
        options = args[0] if args and isinstance(args[0], AtlasOptions) else AtlasOptions(*args, **kwargs)
        return ImageGenAPI(cls._configuration()).pack_atlas(AtlasRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def render_shapes(cls, width: int, height: int, shapes: List[Shape], output: str) -> ImageInfo:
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
    @classmethod
    def render_shapes(cls, width: int, height: int, shapes: List[Shape], output: str, background: Optional[RgbaColor]) -> ImageInfo:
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
    @classmethod
    def render_shapes(cls, width: int, height: int, shapes: List[Shape], output: str, background: Optional[RgbaColor], supersample: Optional[int]) -> ImageInfo:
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
    @classmethod
    def render_shapes(cls, options: RenderShapesOptions) -> ImageInfo:
        """Render vector shapes into an image and return its dimensions and metadata.

        Args:
            options: A shape-rendering request: a canvas, a background and a shape list.

        Returns:
            The rendered image's metadata
        """
        ...

    @classmethod
    def render_shapes(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Render vector shapes into an image and return its dimensions and metadata.

        Returns:
            The rendered image's metadata
        """
        options = args[0] if args and isinstance(args[0], RenderShapesOptions) else RenderShapesOptions(*args, **kwargs)
        return ImageGenAPI(cls._configuration()).render_shapes(RenderShapesRequest(**to_kwargs(options)))
