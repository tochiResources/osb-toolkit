from __future__ import annotations

from ...api.mesh3d_api import Mesh3dAPI
from ...models.mesh3d_create_request import Mesh3dCreateRequest
from ...models.node3d_input import Node3dInput
from ..options import Mesh3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Mesh3d:
    """The osb_client `Mesh3d` client."""

    def __init__(self, api: Mesh3dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Mesh3d` client."""
        return isinstance(value, Mesh3d)

    @overload
    def create(self) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create(self, name: Optional[str]) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create(self, options: Mesh3dCreateOptions) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Args:
            options: Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return self._api.create(Mesh3dCreateRequest(**to_kwargs(options)))
