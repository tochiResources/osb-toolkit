from __future__ import annotations

from ....api.node3d_api import Node3dAPI
from ....models.node3d import Node3d
from ....models.node3d_add_child_request import Node3dAddChildRequest
from ....models.node3d_add_children_request import Node3dAddChildrenRequest
from ....models.node3d_child import Node3dChild
from ....models.node3d_create_request import Node3dCreateRequest
from ....models.node3d_time_range_request import Node3dTimeRangeRequest
from ....models.osb_layer import OsbLayer
from ....models.time_range_result import TimeRangeResult
from ...options import Node3dAddChildOptions, Node3dAddChildrenOptions, Node3dCreateOptions, Node3dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Node3d:
    """The stateless osb_client `Node3d` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Node3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Node3dAPI:
        """Returns the generated `Node3d` API bound to the stateless native bridge."""
        return Node3dAPI(cls._configuration())

    @overload
    @classmethod
    def add_child(cls, child: Union[StoryboardSprite, StoryboardLayer, Node3d], node: Node3d) -> Node3d:
        """Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.

        Args:
            child: The child node, storyboard sprite or storyboard layer/group to append.
            node: The node to update.

        Returns:
            The updated 3D node
        """
        ...

    @overload
    @classmethod
    def add_child(cls, options: Node3dAddChildOptions) -> Node3d:
        """Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.

        Args:
            options: Append a child node, sprite or sprite group to a 3D group node and return the updated node.

        Returns:
            The updated 3D node
        """
        ...

    @classmethod
    def add_child(cls, *args: object, **kwargs: object) -> Node3d:
        """Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.

        Returns:
            The updated 3D node
        """
        options = args[0] if args and isinstance(args[0], Node3dAddChildOptions) else Node3dAddChildOptions(*args, **kwargs)
        return cls._api().add_child(Node3dAddChildRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_children(cls, children: List[Union[StoryboardSprite, StoryboardLayer, Node3d]], node: Node3d) -> Node3d:
        """Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.

        Args:
            children: The child nodes, storyboard sprites and storyboard layers/groups to append.
            node: The node to update.

        Returns:
            The updated 3D node with all children appended
        """
        ...

    @overload
    @classmethod
    def add_children(cls, options: Node3dAddChildrenOptions) -> Node3d:
        """Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.

        Args:
            options: Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.

        Returns:
            The updated 3D node with all children appended
        """
        ...

    @classmethod
    def add_children(cls, *args: object, **kwargs: object) -> Node3d:
        """Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.

        Returns:
            The updated 3D node with all children appended
        """
        options = args[0] if args and isinstance(args[0], Node3dAddChildrenOptions) else Node3dAddChildrenOptions(*args, **kwargs)
        return cls._api().add_children(Node3dAddChildrenRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create(cls) -> Node3d:
        """Create an empty 3D group node with an optional name and layer.

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    @classmethod
    def create(cls, layer: Optional[OsbLayer]) -> Node3d:
        """Create an empty 3D group node with an optional name and layer.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    @classmethod
    def create(cls, layer: Optional[OsbLayer], name: Optional[str]) -> Node3d:
        """Create an empty 3D group node with an optional name and layer.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    @classmethod
    def create(cls, options: Node3dCreateOptions) -> Node3d:
        """Create an empty 3D group node with an optional name and layer.

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            An empty 3D group node
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> Node3d:
        """Create an empty 3D group node with an optional name and layer.

        Returns:
            An empty 3D group node
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return cls._api().create(Node3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def time_range(cls, node: Node3d) -> TimeRangeResult:
        """Return the 3D node subtree's keyframed time span.

        Args:
            node: The node to inspect.

        Returns:
            The node's keyframed span
        """
        ...

    @overload
    @classmethod
    def time_range(cls, options: Node3dTimeRangeOptions) -> TimeRangeResult:
        """Return the 3D node subtree's keyframed time span.

        Args:
            options: Return the 3D node subtree's keyframed time span.

        Returns:
            The node's keyframed span
        """
        ...

    @classmethod
    def time_range(cls, *args: object, **kwargs: object) -> TimeRangeResult:
        """Return the 3D node subtree's keyframed time span.

        Returns:
            The node's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Node3dTimeRangeOptions) else Node3dTimeRangeOptions(*args, **kwargs)
        return cls._api().time_range(Node3dTimeRangeRequest(**to_kwargs(options)))
