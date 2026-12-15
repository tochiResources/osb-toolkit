from __future__ import annotations

from ....api.object2d_api import Object2dAPI
from ....models.node2d_add_child_request import Node2dAddChildRequest
from ....models.node2d_input import Node2dInput
from ....models.object2d_state import Object2dState
from ....models.object2d_state_request import Object2dStateRequest
from ...options import Node2dAddChildOptions, Object2dStateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Object2d:
    """The stateless osb_client `Object2d` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Object2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Object2dAPI:
        """Returns the generated `Object2d` API bound to the stateless native bridge."""
        return Object2dAPI(cls._configuration())

    @overload
    @classmethod
    def add_child(cls, child: Node2dInput, node: Node2dInput) -> Node2dInput:
        """Append a child to a 2D object node and return the updated node.

        Args:
            child: The child to append.
            node: The node to update.

        Returns:
            The updated 2D node
        """
        ...

    @overload
    @classmethod
    def add_child(cls, options: Node2dAddChildOptions) -> Node2dInput:
        """Append a child to a 2D object node and return the updated node.

        Args:
            options: Append a child node to a 2D group node and return the updated node.

        Returns:
            The updated 2D node
        """
        ...

    @classmethod
    def add_child(cls, *args: object, **kwargs: object) -> Node2dInput:
        """Append a child to a 2D object node and return the updated node.

        Returns:
            The updated 2D node
        """
        options = args[0] if args and isinstance(args[0], Node2dAddChildOptions) else Node2dAddChildOptions(*args, **kwargs)
        return cls._api().add_child(Node2dAddChildRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def state_at(cls, node: Node2dInput, time: float) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Args:
            node: The node to sample.
            time: The sample time in milliseconds.

        Returns:
            The sampled 2D object state
        """
        ...

    @overload
    @classmethod
    def state_at(cls, options: Object2dStateOptions) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Args:
            options: A request to sample a 2D node.

        Returns:
            The sampled 2D object state
        """
        ...

    @classmethod
    def state_at(cls, *args: object, **kwargs: object) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Returns:
            The sampled 2D object state
        """
        options = args[0] if args and isinstance(args[0], Object2dStateOptions) else Object2dStateOptions(*args, **kwargs)
        return cls._api().state_at(Object2dStateRequest(**to_kwargs(options)))
