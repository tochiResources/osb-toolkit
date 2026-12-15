from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.image_api import ImageAPI
from ....models.image_info import ImageInfo
from ....models.image_options import ImageOptions
from ....models.image_process_request import ImageProcessRequest
from ....models.path_request import PathRequest
from ....client_support import Disposable
from ...options import ImageProcessOptions, PathOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Image(Disposable, ABC):
    """The osb_client `Image` abstract base client."""

    def __init__(self, api: ImageAPI) -> None:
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

    def __enter__(self) -> "Image":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def info(self, path: str) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Args:
            path: The input file path.

        Returns:
            The image's metadata
        """
        ...

    @overload
    def info(self, options: PathOptions) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Args:
            options: A request carrying a single file path.

        Returns:
            The image's metadata
        """
        ...

    def info(self, *args: object, **kwargs: object) -> ImageInfo:
        """Read an image's dimensions and format metadata from a file path.

        Returns:
            The image's metadata
        """
        options = args[0] if args and isinstance(args[0], PathOptions) else PathOptions(*args, **kwargs)
        return self._api.info(PathRequest(**to_kwargs(options)))

    @overload
    def process(self, options: ImageOptions, output: str, path: str) -> ImageInfo:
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
    def process(self, options: ImageProcessOptions) -> ImageInfo:
        """Apply image filters, transforms and effects and write the result to an output path.

        Args:
            options: An image processing request: read `path`, apply `options`, write `output`.

        Returns:
            The processed image's metadata
        """
        ...

    def process(self, *args: object, **kwargs: object) -> ImageInfo:
        """Apply image filters, transforms and effects and write the result to an output path.

        Returns:
            The processed image's metadata
        """
        options = args[0] if args and isinstance(args[0], ImageProcessOptions) else ImageProcessOptions(*args, **kwargs)
        return self._api.process(ImageProcessRequest(**to_kwargs(options)))
