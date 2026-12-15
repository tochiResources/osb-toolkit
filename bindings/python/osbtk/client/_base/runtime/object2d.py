from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.object2d_api import Object2dAPI
from ....models.node2d_add_child_request import Node2dAddChildRequest
from ....models.node2d_input import Node2dInput
from ....models.object2d_state import Object2dState
from ....models.object2d_state_request import Object2dStateRequest
from ....client_support import Disposable
from ...options import Node2dAddChildOptions, Object2dStateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Object2d(Disposable, ABC):
    """The osb_client `Object2d` abstract base client."""

    def __init__(self, api: Object2dAPI) -> None:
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

    def __enter__(self) -> "Object2d":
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
        """Append a child to a 2D object node and return the updated node.

        Args:
            child: The child to append.
            node: The node to update.

        Returns:
            The updated 2D node
        """
        ...

    @overload
    def add_child(self, options: Node2dAddChildOptions) -> Node2dInput:
        """Append a child to a 2D object node and return the updated node.

        Args:
            options: Append a child node to a 2D group node and return the updated node.

        Returns:
            The updated 2D node
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Node2dInput:
        """Append a child to a 2D object node and return the updated node.

        Returns:
            The updated 2D node
        """
        options = args[0] if args and isinstance(args[0], Node2dAddChildOptions) else Node2dAddChildOptions(*args, **kwargs)
        return self._api.add_child(Node2dAddChildRequest(**to_kwargs(options)))

    @overload
    def state_at(self, node: Node2dInput, time: float) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Args:
            node: The node to sample.
            time: The sample time in milliseconds.

        Returns:
            The sampled 2D object state
        """
        ...

    @overload
    def state_at(self, options: Object2dStateOptions) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Args:
            options: A request to sample a 2D node.

        Returns:
            The sampled 2D object state
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Returns:
            The sampled 2D object state
        """
        options = args[0] if args and isinstance(args[0], Object2dStateOptions) else Object2dStateOptions(*args, **kwargs)
        return self._api.state_at(Object2dStateRequest(**to_kwargs(options)))
