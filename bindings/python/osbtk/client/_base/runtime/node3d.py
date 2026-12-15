from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.node3d_api import Node3dAPI
from ....models.node3d_add_child_request import Node3dAddChildRequest
from ....models.node3d_create_request import Node3dCreateRequest
from ....models.node3d_input import Node3dInput
from ....models.node3d_time_range_request import Node3dTimeRangeRequest
from ....models.osb_layer import OsbLayer
from ....models.time_range_result import TimeRangeResult
from ....client_support import Disposable
from ...options import Node3dAddChildOptions, Node3dCreateOptions, Node3dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Node3d(Disposable, ABC):
    """The osb_client `Node3d` abstract base client."""

    def __init__(self, api: Node3dAPI) -> None:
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

    def __enter__(self) -> "Node3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def add_child(self, child: Node3dInput, node: Node3dInput) -> Node3dInput:
        """Append a child node to a 3D group node and return the updated node.

        Args:
            child: The child to append.
            node: The node to update.

        Returns:
            The updated 3D node
        """
        ...

    @overload
    def add_child(self, options: Node3dAddChildOptions) -> Node3dInput:
        """Append a child node to a 3D group node and return the updated node.

        Args:
            options: Append a child node to a 3D group node and return the updated node.

        Returns:
            The updated 3D node
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Node3dInput:
        """Append a child node to a 3D group node and return the updated node.

        Returns:
            The updated 3D node
        """
        options = args[0] if args and isinstance(args[0], Node3dAddChildOptions) else Node3dAddChildOptions(*args, **kwargs)
        return self._api.add_child(Node3dAddChildRequest(**to_kwargs(options)))

    @overload
    def create(self) -> Node3dInput:
        """Create an empty 3D group node with an optional name and layer.

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    def create(self, layer: Optional[OsbLayer]) -> Node3dInput:
        """Create an empty 3D group node with an optional name and layer.

        Args:
            layer: The osu! layer this node writes to.

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    def create(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node3dInput:
        """Create an empty 3D group node with an optional name and layer.

        Args:
            layer: The osu! layer this node writes to.
            name: A label for debugging.

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    def create(self, options: Node3dCreateOptions) -> Node3dInput:
        """Create an empty 3D group node with an optional name and layer.

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            An empty 3D group node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create an empty 3D group node with an optional name and layer.

        Returns:
            An empty 3D group node
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return self._api.create(Node3dCreateRequest(**to_kwargs(options)))

    @overload
    def time_range(self, node: Node3dInput) -> TimeRangeResult:
        """Return the 3D node subtree's keyframed time span.

        Args:
            node: The node to inspect.

        Returns:
            The node's keyframed span
        """
        ...

    @overload
    def time_range(self, options: Node3dTimeRangeOptions) -> TimeRangeResult:
        """Return the 3D node subtree's keyframed time span.

        Args:
            options: Return the 3D node subtree's keyframed time span.

        Returns:
            The node's keyframed span
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> TimeRangeResult:
        """Return the 3D node subtree's keyframed time span.

        Returns:
            The node's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Node3dTimeRangeOptions) else Node3dTimeRangeOptions(*args, **kwargs)
        return self._api.time_range(Node3dTimeRangeRequest(**to_kwargs(options)))
