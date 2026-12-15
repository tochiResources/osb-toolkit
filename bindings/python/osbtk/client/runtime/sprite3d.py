from __future__ import annotations

from ...api.sprite3d_api import Sprite3dAPI
from ...models.node3d_input import Node3dInput
from ...models.sprite3d_create_request import Sprite3dCreateRequest
from ..options import Sprite3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Sprite3d:
    """The osb_client `Sprite3d` client."""

    def __init__(self, api: Sprite3dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Sprite3d` client."""
        return isinstance(value, Sprite3d)

    @overload
    def create(self, texturePath: str) -> Node3dInput:
        """Create a 3D sprite node with a texture path, origin and optional additive flag.

        Args:
            texturePath: The sprite texture path.

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    def create(self, texturePath: str, additive: Optional[bool]) -> Node3dInput:
        """Create a 3D sprite node with a texture path, origin and optional additive flag.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    def create(self, texturePath: str, additive: Optional[bool], origin: Optional[int]) -> Node3dInput:
        """Create a 3D sprite node with a texture path, origin and optional additive flag.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            origin: The sprite anchor origin id (`0..8`).

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    def create(self, options: Sprite3dCreateOptions) -> Node3dInput:
        """Create a 3D sprite node with a texture path, origin and optional additive flag.

        Args:
            options: Create a 3D sprite node with a texture path, origin and optional additive flag.

        Returns:
            A new 3D sprite node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D sprite node with a texture path, origin and optional additive flag.

        Returns:
            A new 3D sprite node
        """
        options = args[0] if args and isinstance(args[0], Sprite3dCreateOptions) else Sprite3dCreateOptions(*args, **kwargs)
        return self._api.create(Sprite3dCreateRequest(**to_kwargs(options)))
