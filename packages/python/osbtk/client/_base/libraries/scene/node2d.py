from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.node2d_api import Node2dAPI
from osbtk.client._base.libraries.scene.object2d import Object2d as Object2dBase
from osbtk.models.scene.node2d import Node2d
from osbtk.models.api.scene.node2d_create_request import Node2dCreateRequest
from osbtk.models.api.scene.node2d_time_range_request import Node2dTimeRangeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.client.options import Node2dCreateOptions, Node2dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Node2d(Object2dBase, ABC):
    """The stateless osb_client `Node2d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Node2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Node2dAPI:
        """Returns the generated `Node2d` API bound to the stateless native bridge."""
        return Node2dAPI(cls._configuration())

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
        return Node2dAPI(cls._configuration()).create(Node2dCreateRequest(**to_kwargs(options)))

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
        return Node2dAPI(cls._configuration()).time_range(Node2dTimeRangeRequest(**to_kwargs(options)))
