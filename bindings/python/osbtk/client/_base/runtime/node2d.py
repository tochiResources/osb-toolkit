from __future__ import annotations

from ....api.node2d_api import Node2dAPI
from ....models.node2d import Node2d
from ....models.node2d_add_child_request import Node2dAddChildRequest
from ....models.node2d_add_children_request import Node2dAddChildrenRequest
from ....models.node2d_child import Node2dChild
from ....models.node2d_create_request import Node2dCreateRequest
from ....models.node2d_time_range_request import Node2dTimeRangeRequest
from ....models.osb_layer import OsbLayer
from ....models.time_range_result import TimeRangeResult
from ...options import Node2dAddChildOptions, Node2dAddChildrenOptions, Node2dCreateOptions, Node2dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Node2d:
    """The stateless osb_client `Node2d` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Node2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Node2dAPI:
        """Returns the generated `Node2d` API bound to the stateless native bridge."""
        return Node2dAPI(cls._configuration())

    @overload
    @classmethod
    def add_child(cls, child: Union[StoryboardSprite, StoryboardLayer, Node2d], node: Node2d) -> Node2d:
        """Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.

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
        """Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.

        Args:
            options: Append a child node, sprite or sprite group to a 2D group node and return the updated node.

        Returns:
            The updated 2D node
        """
        ...

    @classmethod
    def add_child(cls, *args: object, **kwargs: object) -> Node2d:
        """Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.

        Returns:
            The updated 2D node
        """
        options = args[0] if args and isinstance(args[0], Node2dAddChildOptions) else Node2dAddChildOptions(*args, **kwargs)
        return cls._api().add_child(Node2dAddChildRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_children(cls, children: List[Union[StoryboardSprite, StoryboardLayer, Node2d]], node: Node2d) -> Node2d:
        """Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.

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
        """Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.

        Args:
            options: Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.

        Returns:
            The updated 2D node with all children appended
        """
        ...

    @classmethod
    def add_children(cls, *args: object, **kwargs: object) -> Node2d:
        """Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.

        Returns:
            The updated 2D node with all children appended
        """
        options = args[0] if args and isinstance(args[0], Node2dAddChildrenOptions) else Node2dAddChildrenOptions(*args, **kwargs)
        return cls._api().add_children(Node2dAddChildrenRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create(cls) -> Node2d:
        """Create an empty 2D group node with an optional name and layer.

        Returns:
            An empty 2D group node
        """
        ...

    @overload
    @classmethod
    def create(cls, layer: Optional[OsbLayer]) -> Node2d:
        """Create an empty 2D group node with an optional name and layer.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            An empty 2D group node
        """
        ...

    @overload
    @classmethod
    def create(cls, layer: Optional[OsbLayer], name: Optional[str]) -> Node2d:
        """Create an empty 2D group node with an optional name and layer.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            An empty 2D group node
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Node2dCreateOptions) -> Node2d:
        """Create an empty 2D group node with an optional name and layer.

        Args:
            options: Create an empty 2D group node with an optional name and layer.

        Returns:
            An empty 2D group node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node2d:
        """Create an empty 2D group node with an optional name and layer.

        Returns:
            An empty 2D group node
        """
        options = args[0] if args and isinstance(args[0], Node2dCreateOptions) else Node2dCreateOptions(*args, **kwargs)
        return cls._api().create(Node2dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def time_range(cls, node: Node2d) -> TimeRangeResult:
        """Return the 2D node subtree's keyframed time span.

        Args:
            node: The node to inspect.

        Returns:
            The node's keyframed span
        """
        ...

    @overload
    @classmethod
    def time_range(cls, options: Node2dTimeRangeOptions) -> TimeRangeResult:
        """Return the 2D node subtree's keyframed time span.

        Args:
            options: Return the 2D node subtree's keyframed time span.

        Returns:
            The node's keyframed span
        """
        ...

    @classmethod
    def time_range(cls, *args: object, **kwargs: object) -> TimeRangeResult:
        """Return the 2D node subtree's keyframed time span.

        Returns:
            The node's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Node2dTimeRangeOptions) else Node2dTimeRangeOptions(*args, **kwargs)
        return cls._api().time_range(Node2dTimeRangeRequest(**to_kwargs(options)))
