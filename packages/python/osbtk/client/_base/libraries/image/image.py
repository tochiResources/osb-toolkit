from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.image.image_api import ImageAPI
from osbtk.models.image.image_info import ImageInfo
from osbtk.models.image.image_options import ImageOptions
from osbtk.models.api.image.image_process_request import ImageProcessRequest
from osbtk.models.api.curve.path_request import PathRequest
from osbtk.client.options import ImageProcessOptions, PathOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Image(ABC):
    """The stateless osb_client `Image` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Image` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ImageAPI:
        """Returns the generated `Image` API bound to the stateless native bridge."""
        return ImageAPI(cls._configuration())

    @overload
    @classmethod
    def info(cls, path: str) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Args:
            path: The input file path.

        Returns:
            The image's metadata
        """
        ...

    @overload
    @classmethod
    def info(cls, options: PathOptions) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Args:
            options: A request carrying a single file path.

        Returns:
            The image's metadata
        """
        ...

    @classmethod
    def info(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Returns:
            The image's metadata
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).info(PathRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def process(cls, options: ImageOptions, output: str, path: str) -> ImageInfo:
        """Apply image filters, transforms and effects and write the result to an output path.

        Args:
            options: The processing options.
            output: The output file path (its extension selects the format).
            path: The input file path.

        Returns:
            The processed image's metadata
        """
        ...

    @overload
    @classmethod
    def process(cls, options: ImageProcessOptions) -> ImageInfo:
        """Apply image filters, transforms and effects and write the result to an output path.

        Args:
            options: An image processing request: read `path`, apply `options`, write `output`.

        Returns:
            The processed image's metadata
        """
        ...

    @classmethod
    def process(cls, *args: object, **kwargs: object) -> ImageInfo:
        """Apply image filters, transforms and effects and write the result to an output path.

        Returns:
            The processed image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageProcessOptions) else ImageProcessOptions(*args, **kwargs)
        return ImageAPI(cls._configuration()).process(ImageProcessRequest(**to_kwargs(options)))
