from __future__ import annotations

from ....api.mesh3d_api import Mesh3dAPI
from ....models.mesh3d_create_request import Mesh3dCreateRequest
from ....models.node3d_input import Node3dInput
from ...options import Mesh3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Mesh3d:
    """The stateless osb_client `Mesh3d` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Mesh3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Mesh3dAPI:
        """Returns the generated `Mesh3d` API bound to the stateless native bridge."""
        return Mesh3dAPI(cls._configuration())

    @overload
    @classmethod
    def create(cls) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    @classmethod
    def create(cls, name: Optional[str]) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Mesh3dCreateOptions) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Args:
            options: Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return cls._api().create(Mesh3dCreateRequest(**to_kwargs(options)))
