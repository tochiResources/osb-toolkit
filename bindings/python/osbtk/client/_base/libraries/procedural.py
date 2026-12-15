from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.procedural_api import ProceduralAPI
from ....models.projection_context_input import ProjectionContextInput
from ....models.sprite_generate_request import SpriteGenerateRequest
from ....models.sprite_manifest_result import SpriteManifestResult
from ....models.sprite_projection_input import SpriteProjectionInput
from ....models.vector2 import Vector2
from ....client_support import Disposable
from ...options import SpriteGenerateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Procedural(Disposable, ABC):
    """The osb_client `Procedural` abstract base client."""

    def __init__(self, api: ProceduralAPI) -> None:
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

    def __enter__(self) -> "Procedural":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def generate(self, anchor: List[float], bitmapSize: Vector2, context: ProjectionContextInput, outDir: str, projection: SpriteProjectionInput, sourcePath: str) -> SpriteManifestResult:
        """Generate procedural sprite resources and return the manifest of written files.

        Args:
            anchor: The sprite anchor in local `0..1` space.
            bitmapSize: The source bitmap size.
            context: The projected sprite context.
            outDir: The output directory.
            projection: The subdivision strategy.
            sourcePath: The source sprite path.

        Returns:
            The generated sprite manifest
        """
        ...

    @overload
    def generate(self, options: SpriteGenerateOptions) -> SpriteManifestResult:
        """Generate procedural sprite resources and return the manifest of written files.

        Args:
            options: Generate procedural sprite resources and return the manifest of written files.

        Returns:
            The generated sprite manifest
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> SpriteManifestResult:
        """Generate procedural sprite resources and return the manifest of written files.

        Returns:
            The generated sprite manifest
        """
        options = args[0] if args and isinstance(args[0], SpriteGenerateOptions) else SpriteGenerateOptions(*args, **kwargs)
        return self._api.generate(SpriteGenerateRequest(**to_kwargs(options)))
