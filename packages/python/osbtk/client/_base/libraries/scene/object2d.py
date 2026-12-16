from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.object2d_api import Object2dAPI
from osbtk.models.scene.node2d import Node2d
from osbtk.models.api.scene.node2d_add_child_request import Node2dAddChildRequest
from osbtk.models.api.scene.node2d_add_children_request import Node2dAddChildrenRequest
from osbtk.models.scene.node2d_child import Node2dChild
from osbtk.models.scene.object2d_state import Object2dState
from osbtk.models.api.scene.object2d_state_request import Object2dStateRequest
from osbtk.client.options import Node2dAddChildOptions, Node2dAddChildrenOptions, Object2dStateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Object2d(ABC):
    """The stateless osb_client `Object2d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Object2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Object2dAPI:
        """Returns the generated `Object2d` API bound to the stateless native bridge."""
        return Object2dAPI(cls._configuration())

    @overload
    @classmethod
    def add_child(cls, child: Union[StoryboardSprite, StoryboardLayer, Node2d], node: Node2d) -> Node2d:
        """Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.

        Args:
            child: The child node, storyboard sprite or storyboard layer/group to append.
            node: The node to update.

        Returns:
            The updated 2D node
        """
        ...

    @overload
    @classmethod
    def add_child(cls, options: Node2dAddChildOptions) -> Node2d:
        """Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.

        Args:
            options: Append a child node, sprite or sprite group to a 2D group node and return the updated node.

        Returns:
            The updated 2D node
        """
        ...

    @classmethod
    def add_child(cls, *args: object, **kwargs: object) -> Node2d:
        """Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.

        Returns:
            The updated 2D node
        """
        options = args[0] if args and isinstance(args[0], Node2dAddChildOptions) else Node2dAddChildOptions(*args, **kwargs)
        return Object2dAPI(cls._configuration()).add_child(Node2dAddChildRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_children(cls, children: List[Union[StoryboardSprite, StoryboardLayer, Node2d]], node: Node2d) -> Node2d:
        """Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.

        Args:
            children: The child nodes, storyboard sprites and storyboard layers/groups to append.
            node: The node to update.

        Returns:
            The updated 2D node with all children appended
        """
        ...

    @overload
    @classmethod
    def add_children(cls, options: Node2dAddChildrenOptions) -> Node2d:
        """Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.

        Args:
            options: Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.

        Returns:
            The updated 2D node with all children appended
        """
        ...

    @classmethod
    def add_children(cls, *args: object, **kwargs: object) -> Node2d:
        """Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.

        Returns:
            The updated 2D node with all children appended
        """
        options = args[0] if args and isinstance(args[0], Node2dAddChildrenOptions) else Node2dAddChildrenOptions(*args, **kwargs)
        return Object2dAPI(cls._configuration()).add_children(Node2dAddChildrenRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def state_at(cls, node: Node2d, time: float) -> Object2dState:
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
        return Object2dAPI(cls._configuration()).state_at(Object2dStateRequest(**to_kwargs(options)))
