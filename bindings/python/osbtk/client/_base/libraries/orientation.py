from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.orientation_api import OrientationAPI
from ....models.orientation_resolve_request import OrientationResolveRequest
from ....models.projection_context_input import ProjectionContextInput
from ....models.resolved_sprite_output import ResolvedSpriteOutput
from ....models.sprite_orientation_input import SpriteOrientationInput
from ....client_support import Disposable
from ...options import OrientationResolveOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Orientation(Disposable, ABC):
    """The osb_client `Orientation` abstract base client."""

    def __init__(self, api: OrientationAPI) -> None:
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

    def __enter__(self) -> "Orientation":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def resolve(self, context: ProjectionContextInput, orientation: SpriteOrientationInput) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Args:
            context: The projected sprite context.
            orientation: The orientation algorithm.

        Returns:
            The resolved screen rotation and scale
        """
        ...

    @overload
    def resolve(self, options: OrientationResolveOptions) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Args:
            options: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Returns:
            The resolved screen rotation and scale
        """
        ...

    def resolve(self, *args: object, **kwargs: object) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Returns:
            The resolved screen rotation and scale
        """
        options = args[0] if args and isinstance(args[0], OrientationResolveOptions) else OrientationResolveOptions(*args, **kwargs)
        return self._api.resolve(OrientationResolveRequest(**to_kwargs(options)))
