from __future__ import annotations

from ...api.node3d_api import Node3dAPI
from ...models.node3d_add_child_request import Node3dAddChildRequest
from ...models.node3d_create_request import Node3dCreateRequest
from ...models.node3d_input import Node3dInput
from ...models.node3d_time_range_request import Node3dTimeRangeRequest
from ...models.osb_layer import OsbLayer
from ...models.time_range_result import TimeRangeResult
from ..options import Node3dAddChildOptions, Node3dCreateOptions, Node3dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Node3d:
    """The osb_client `Node3d` client."""

    def __init__(self, api: Node3dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Node3d` client."""
        return isinstance(value, Node3d)

    @overload
    def add_child(self, child: Node3dInput, node: Node3dInput) -> Node3dInput:
        """The updated 3D node

        Args:
            child: The child to append.
            node: The node to update.

        Returns:
            The updated 3D node
        """
        ...

    @overload
    def add_child(self, options: Node3dAddChildOptions) -> Node3dInput:
        """The updated 3D node

        Args:
            options: A `Node3d.addChild` request.

        Returns:
            The updated 3D node
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Node3dInput:
        """The updated 3D node

        Returns:
            The updated 3D node
        """
        options = args[0] if args and isinstance(args[0], Node3dAddChildOptions) else Node3dAddChildOptions(*args, **kwargs)
        return self._api.add_child(Node3dAddChildRequest(**to_kwargs(options)))

    @overload
    def create(self) -> Node3dInput:
        """An empty 3D group node

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    def create(self, layer: Optional[OsbLayer]) -> Node3dInput:
        """An empty 3D group node

        Args:
            layer: The `layer` value.

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    def create(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node3dInput:
        """An empty 3D group node

        Args:
            layer: The `layer` value.
            name: A label for debugging.

        Returns:
            An empty 3D group node
        """
        ...

    @overload
    def create(self, options: Node3dCreateOptions) -> Node3dInput:
        """An empty 3D group node

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            An empty 3D group node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """An empty 3D group node

        Returns:
            An empty 3D group node
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return self._api.create(Node3dCreateRequest(**to_kwargs(options)))

    @overload
    def time_range(self, node: Node3dInput) -> TimeRangeResult:
        """The node's keyframed span

        Args:
            node: The node to inspect.

        Returns:
            The node's keyframed span
        """
        ...

    @overload
    def time_range(self, options: Node3dTimeRangeOptions) -> TimeRangeResult:
        """The node's keyframed span

        Args:
            options: A `Node3d.timeRange` request.

        Returns:
            The node's keyframed span
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> TimeRangeResult:
        """The node's keyframed span

        Returns:
            The node's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Node3dTimeRangeOptions) else Node3dTimeRangeOptions(*args, **kwargs)
        return self._api.time_range(Node3dTimeRangeRequest(**to_kwargs(options)))
