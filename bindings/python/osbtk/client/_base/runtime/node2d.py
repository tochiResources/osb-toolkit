from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.node2d_api import Node2dAPI
from ....models.node2d_add_child_request import Node2dAddChildRequest
from ....models.node2d_create_request import Node2dCreateRequest
from ....models.node2d_input import Node2dInput
from ....models.node2d_time_range_request import Node2dTimeRangeRequest
from ....models.osb_layer import OsbLayer
from ....models.time_range_result import TimeRangeResult
from ....client_support import Disposable
from ...options import Node2dAddChildOptions, Node2dCreateOptions, Node2dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Node2d(Disposable, ABC):
    """The osb_client `Node2d` abstract base client."""

    def __init__(self, api: Node2dAPI) -> None:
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

    def __enter__(self) -> "Node2d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def add_child(self, child: Node2dInput, node: Node2dInput) -> Node2dInput:
        """Append a child node to a 2D group node and return the updated node.

        Args:
            child: The child to append.
            node: The node to update.

        Returns:
            The updated 2D node
        """
        ...

    @overload
    def add_child(self, options: Node2dAddChildOptions) -> Node2dInput:
        """Append a child node to a 2D group node and return the updated node.

        Args:
            options: Append a child node to a 2D group node and return the updated node.

        Returns:
            The updated 2D node
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Node2dInput:
        """Append a child node to a 2D group node and return the updated node.

        Returns:
            The updated 2D node
        """
        options = args[0] if args and isinstance(args[0], Node2dAddChildOptions) else Node2dAddChildOptions(*args, **kwargs)
        return self._api.add_child(Node2dAddChildRequest(**to_kwargs(options)))

    @overload
    def create(self) -> Node2dInput:
        """Create an empty 2D group node with an optional name and layer.

        Returns:
            An empty 2D group node
        """
        ...

    @overload
    def create(self, layer: Optional[OsbLayer]) -> Node2dInput:
        """Create an empty 2D group node with an optional name and layer.

        Args:
            layer: The osu! layer this node writes to.

        Returns:
            An empty 2D group node
        """
        ...

    @overload
    def create(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node2dInput:
        """Create an empty 2D group node with an optional name and layer.

        Args:
            layer: The osu! layer this node writes to.
            name: A label for debugging.

        Returns:
            An empty 2D group node
        """
        ...

    @overload
    def create(self, options: Node2dCreateOptions) -> Node2dInput:
        """Create an empty 2D group node with an optional name and layer.

        Args:
            options: Create an empty 2D group node with an optional name and layer.

        Returns:
            An empty 2D group node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node2dInput:
        """Create an empty 2D group node with an optional name and layer.

        Returns:
            An empty 2D group node
        """
        options = args[0] if args and isinstance(args[0], Node2dCreateOptions) else Node2dCreateOptions(*args, **kwargs)
        return self._api.create(Node2dCreateRequest(**to_kwargs(options)))

    @overload
    def time_range(self, node: Node2dInput) -> TimeRangeResult:
        """Return the 2D node subtree's keyframed time span.

        Args:
            node: The node to inspect.

        Returns:
            The node's keyframed span
        """
        ...

    @overload
    def time_range(self, options: Node2dTimeRangeOptions) -> TimeRangeResult:
        """Return the 2D node subtree's keyframed time span.

        Args:
            options: Return the 2D node subtree's keyframed time span.

        Returns:
            The node's keyframed span
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> TimeRangeResult:
        """Return the 2D node subtree's keyframed time span.

        Returns:
            The node's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Node2dTimeRangeOptions) else Node2dTimeRangeOptions(*args, **kwargs)
        return self._api.time_range(Node2dTimeRangeRequest(**to_kwargs(options)))
