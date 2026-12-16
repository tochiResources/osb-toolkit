from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.node3d_api import Node3dAPI
from osbtk.client._base.libraries.scene.object3d import Object3d as Object3dBase
from osbtk.models.scene.node3d import Node3d
from osbtk.models.api.scene.node3d_create_request import Node3dCreateRequest
from osbtk.models.api.scene.node3d_time_range_request import Node3dTimeRangeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.client.options import Node3dCreateOptions, Node3dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Node3d(Object3dBase, ABC):
    """The stateless osb_client `Node3d` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Node3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Node3dAPI:
        """Returns the generated `Node3d` API bound to the stateless native bridge."""
        return Node3dAPI(cls._configuration())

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
        return Node3dAPI(cls._configuration()).create(Node3dCreateRequest(**to_kwargs(options)))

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
        return Node3dAPI(cls._configuration()).time_range(Node3dTimeRangeRequest(**to_kwargs(options)))
