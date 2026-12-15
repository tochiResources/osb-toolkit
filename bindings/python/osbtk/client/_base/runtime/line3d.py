from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.line3d_api import Line3dAPI
from ....models.line3d_create_request import Line3dCreateRequest
from ....models.line3d_ex_create_request import Line3dExCreateRequest
from ....models.node3d_input import Node3dInput
from ....client_support import Disposable
from ...options import Line3dCreateOptions, Line3dExCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Line3d(Disposable, ABC):
    """The osb_client `Line3d` abstract base client."""

    def __init__(self, api: Line3dAPI) -> None:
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

    def __enter__(self) -> "Line3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def create(self, texturePath: str) -> Node3dInput:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3dInput:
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
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3dInput:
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
    def create(self, options: Line3dCreateOptions) -> Node3dInput:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Args:
            options: Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 3D line node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return self._api.create(Line3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_ex(self, texturePath: str) -> Node3dInput:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            texturePath: The body texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new extended 3D line node
        """
        ...

    @overload
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool], endThickness: Optional[float]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool], endThickness: Optional[float], orientedCaps: Optional[bool]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool], endThickness: Optional[float], orientedCaps: Optional[bool], origin: Optional[int]) -> Node3dInput:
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
    def create_ex(self, texturePath: str, bitmapSize: Optional[List[float]], capOverlap: Optional[float], capSprite: Optional[str], edgeOverlap: Optional[float], edgeSprite: Optional[str], enableEndCap: Optional[bool], enableStartCap: Optional[bool], endThickness: Optional[float], orientedCaps: Optional[bool], origin: Optional[int], startThickness: Optional[float]) -> Node3dInput:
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
    def create_ex(self, options: Line3dExCreateOptions) -> Node3dInput:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Args:
            options: A `Line3d.createEx` request (extended line with separate start/end thickness).

        Returns:
            A new extended 3D line node
        """
        ...

    def create_ex(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create an extended 3D line node with separate cap, edge and thickness settings.

        Returns:
            A new extended 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dExCreateOptions) else Line3dExCreateOptions(*args, **kwargs)
        return self._api.create_ex(Line3dExCreateRequest(**to_kwargs(options)))
