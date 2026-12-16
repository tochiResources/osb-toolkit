from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.line3d_api import Line3dAPI
from osbtk.client._base.libraries.scene.sprite3d import Sprite3d as Sprite3dBase
from osbtk.models.api.scene.line3d_create_request import Line3dCreateRequest
from osbtk.models.api.scene.line3d_ex_create_request import Line3dExCreateRequest
from osbtk.models.scene.node3d import Node3d
from osbtk.client.options import Line3dCreateOptions, Line3dExCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Line3d(Sprite3dBase, ABC):
    """The stateless osb_client `Line3d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Line3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Line3dAPI:
        """Returns the generated `Line3d` API bound to the stateless native bridge."""
        return Line3dAPI(cls._configuration())

    @overload
    @classmethod
    def create(cls, texturePath: str) -> Node3d:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3d:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3d:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional line node name for generator lookups.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    @classmethod
    def create(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3d:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional line node name for generator lookups.
            origin: The line anchor origin id (`0..8`).

        Returns:
            A new 3D line node
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Line3dCreateOptions) -> Node3d:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Args:
            options: Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 3D line node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node3d:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return Line3dAPI(cls._configuration()).create(Line3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_ex(cls, texturePath: str) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.
            edgeOverlap: Minimum visible edge height.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.
            edgeOverlap: Minimum visible edge height.
            edgeSprite: Optional edge texture path.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.
            edgeOverlap: Minimum visible edge height.
            edgeSprite: Optional edge texture path.
            enableEndCap: Whether the end cap is enabled.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.
            edgeOverlap: Minimum visible edge height.
            edgeSprite: Optional edge texture path.
            enableEndCap: Whether the end cap is enabled.
            enableStartCap: Whether the start cap is enabled.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool], endThickness: Optional[float]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.
            edgeOverlap: Minimum visible edge height.
            edgeSprite: Optional edge texture path.
            enableEndCap: Whether the end cap is enabled.
            enableStartCap: Whether the start cap is enabled.
            endThickness: Initial end thickness multiplier.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool], endThickness: Optional[float], orientedCaps: Optional[bool]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.
            edgeOverlap: Minimum visible edge height.
            edgeSprite: Optional edge texture path.
            enableEndCap: Whether the end cap is enabled.
            enableStartCap: Whether the start cap is enabled.
            endThickness: Initial end thickness multiplier.
            orientedCaps: Whether caps rotate with the line direction.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool], endThickness: Optional[float], orientedCaps: Optional[bool], origin: Optional[int]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.
            edgeOverlap: Minimum visible edge height.
            edgeSprite: Optional edge texture path.
            enableEndCap: Whether the end cap is enabled.
            enableStartCap: Whether the start cap is enabled.
            endThickness: Initial end thickness multiplier.
            orientedCaps: Whether caps rotate with the line direction.
            origin: The line anchor origin id (`0..8`).

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool], endThickness: Optional[float], orientedCaps: Optional[bool], origin: Optional[int], startThickness: Optional[float]) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.
            capOverlap: Cap overlap distance.
            capSprite: Optional cap texture path.
            edgeOverlap: Minimum visible edge height.
            edgeSprite: Optional edge texture path.
            enableEndCap: Whether the end cap is enabled.
            enableStartCap: Whether the start cap is enabled.
            endThickness: Initial end thickness multiplier.
            orientedCaps: Whether caps rotate with the line direction.
            origin: The line anchor origin id (`0..8`).
            startThickness: Initial start thickness multiplier.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    @classmethod
    def create_ex(cls, options: Line3dExCreateOptions) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            options: A `Line3d.createEx` request (extended line with separate start/end thickness).

        Returns:
            A new extended 3D line node
        """
        ...

    @classmethod
    def create_ex(cls, *args: object, **kwargs: object) -> Node3d:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Returns:
            A new extended 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dExCreateOptions) else Line3dExCreateOptions(*args, **kwargs)
        return Line3dAPI(cls._configuration()).create_ex(Line3dExCreateRequest(**to_kwargs(options)))
