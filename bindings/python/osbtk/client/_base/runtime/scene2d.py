from __future__ import annotations

from ....api.scene2d_api import Scene2dAPI
from ....models.active_item_result import ActiveItemResult
from ....models.camera2d_input import Camera2dInput
from ....models.node2d_input import Node2dInput
from ....models.osb_layer import OsbLayer
from ....models.scene2d_active_camera_request import Scene2dActiveCameraRequest
from ....models.scene2d_add_camera_request import Scene2dAddCameraRequest
from ....models.scene2d_add_child_request import Scene2dAddChildRequest
from ....models.scene2d_add_timeline_request import Scene2dAddTimelineRequest
from ....models.scene2d_create_node_request import Scene2dCreateNodeRequest
from ....models.scene2d_generate_request import Scene2dGenerateRequest
from ....models.scene2d_input import Scene2dInput
from ....models.scene2d_time_range_request import Scene2dTimeRangeRequest
from ....models.scene2d_time_range_result import Scene2dTimeRangeResult
from ....models.storyboard import Storyboard
from ....models.timeline_context_input import TimelineContextInput
from ...options import Scene2dActiveCameraOptions, Scene2dAddCameraOptions, Scene2dAddChildOptions, Scene2dAddTimelineOptions, Scene2dCreateNodeOptions, Scene2dGenerateOptions, Scene2dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Scene2d:
    """The stateless osb_client `Scene2d` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Scene2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Scene2dAPI:
        """Returns the generated `Scene2d` API bound to the stateless native bridge."""
        return Scene2dAPI(cls._configuration())

    @overload
    @classmethod
    def active_camera(cls, scene: Scene2dInput) -> ActiveItemResult:
        """Select a 2D scene's active camera: the active-command camera with the largest index.

        Args:
            scene: The scene to inspect.

        Returns:
            The active 2D scene camera selection
        """
        ...

    @overload
    @classmethod
    def active_camera(cls, scene: Scene2dInput, time: Optional[float]) -> ActiveItemResult:
        """Select a 2D scene's active camera: the active-command camera with the largest index.

        Args:
            scene: The scene to inspect.
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active 2D scene camera selection
        """
        ...

    @overload
    @classmethod
    def active_camera(cls, options: Scene2dActiveCameraOptions) -> ActiveItemResult:
        """Select a 2D scene's active camera: the active-command camera with the largest index.

        Args:
            options: Wire request for `Scene2d.activeCamera` with its payload fields.

        Returns:
            The active 2D scene camera selection
        """
        ...

    @classmethod
    def active_camera(cls, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select a 2D scene's active camera: the active-command camera with the largest index.

        Returns:
            The active 2D scene camera selection
        """
        options = args[0] if args and isinstance(args[0], Scene2dActiveCameraOptions) else Scene2dActiveCameraOptions(*args, **kwargs)
        return cls._api().active_camera(Scene2dActiveCameraRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_camera(cls, camera: Camera2dInput, scene: Scene2dInput) -> Scene2dInput:
        """Add a 2D camera node to a scene and return the updated scene.

        Args:
            camera: The camera to add.
            scene: The scene to update.

        Returns:
            The scene with the camera added
        """
        ...

    @overload
    @classmethod
    def add_camera(cls, options: Scene2dAddCameraOptions) -> Scene2dInput:
        """Add a 2D camera node to a scene and return the updated scene.

        Args:
            options: Wire request for `Scene2d.addCamera` with its payload fields.

        Returns:
            The scene with the camera added
        """
        ...

    @classmethod
    def add_camera(cls, *args: object, **kwargs: object) -> Scene2dInput:
        """Add a 2D camera node to a scene and return the updated scene.

        Returns:
            The scene with the camera added
        """
        options = args[0] if args and isinstance(args[0], Scene2dAddCameraOptions) else Scene2dAddCameraOptions(*args, **kwargs)
        return cls._api().add_camera(Scene2dAddCameraRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_child(cls, child: Node2dInput, scene: Scene2dInput) -> Scene2dInput:
        """Append a child node to a 2D scene and return the updated scene.

        Args:
            child: The node to append.
            scene: The scene to update.

        Returns:
            The updated scene
        """
        ...

    @overload
    @classmethod
    def add_child(cls, options: Scene2dAddChildOptions) -> Scene2dInput:
        """Append a child node to a 2D scene and return the updated scene.

        Args:
            options: A `Scene2d.addChild` request: append a node to a scene's root.

        Returns:
            The updated scene
        """
        ...

    @classmethod
    def add_child(cls, *args: object, **kwargs: object) -> Scene2dInput:
        """Append a child node to a 2D scene and return the updated scene.

        Returns:
            The updated scene
        """
        options = args[0] if args and isinstance(args[0], Scene2dAddChildOptions) else Scene2dAddChildOptions(*args, **kwargs)
        return cls._api().add_child(Scene2dAddChildRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_timeline(cls, scene: Scene2dInput, timeline: TimelineContextInput) -> Scene2dInput:
        """Add a timeline context to a 2D scene and return the updated scene.

        Args:
            scene: The scene to update.
            timeline: The timeline to add.

        Returns:
            The scene with the timeline added
        """
        ...

    @overload
    @classmethod
    def add_timeline(cls, options: Scene2dAddTimelineOptions) -> Scene2dInput:
        """Add a timeline context to a 2D scene and return the updated scene.

        Args:
            options: Wire request for `Scene2d.addTimeline` with its payload fields.

        Returns:
            The scene with the timeline added
        """
        ...

    @classmethod
    def add_timeline(cls, *args: object, **kwargs: object) -> Scene2dInput:
        """Add a timeline context to a 2D scene and return the updated scene.

        Returns:
            The scene with the timeline added
        """
        options = args[0] if args and isinstance(args[0], Scene2dAddTimelineOptions) else Scene2dAddTimelineOptions(*args, **kwargs)
        return cls._api().add_timeline(Scene2dAddTimelineRequest(**to_kwargs(options)))

    @classmethod
    def create_camera(cls) -> Camera2dInput:
        """Create an empty 2D camera value for a 2D scene.

        Returns:
            A new 2D camera value
        """
        return cls._api().create_camera()

    @overload
    @classmethod
    def create_node(cls) -> Node2dInput:
        """Create a 2D group node for a scene with an optional layer and name.

        Returns:
            A new group node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, layer: Optional[OsbLayer]) -> Node2dInput:
        """Create a 2D group node for a scene with an optional layer and name.

        Args:
            layer: The osu! layer this node writes to.

        Returns:
            A new group node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, layer: Optional[OsbLayer], name: Optional[str]) -> Node2dInput:
        """Create a 2D group node for a scene with an optional layer and name.

        Args:
            layer: The osu! layer this node writes to.
            name: A label for debugging.

        Returns:
            A new group node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, options: Scene2dCreateNodeOptions) -> Node2dInput:
        """Create a 2D group node for a scene with an optional layer and name.

        Args:
            options: A `Scene2d.createNode` request: an empty group node.

        Returns:
            A new group node
        """
        ...

    @classmethod
    def create_node(cls, *args: object, **kwargs: object) -> Node2dInput:
        """Create a 2D group node for a scene with an optional layer and name.

        Returns:
            A new group node
        """
        options = args[0] if args and isinstance(args[0], Scene2dCreateNodeOptions) else Scene2dCreateNodeOptions(*args, **kwargs)
        return cls._api().create_node(Scene2dCreateNodeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def generate(cls, input: Scene2dInput) -> Storyboard:
        """Bake a 2D scene of animated nodes into a storyboard model.

        Args:
            input: The 2D scene.

        Returns:
            The baked 2D storyboard
        """
        ...

    @overload
    @classmethod
    def generate(cls, options: Scene2dGenerateOptions) -> Storyboard:
        """Bake a 2D scene of animated nodes into a storyboard model.

        Args:
            options: A `Scene2d.generate` request: a plain 2D scene.

        Returns:
            The baked 2D storyboard
        """
        ...

    @classmethod
    def generate(cls, *args: object, **kwargs: object) -> Storyboard:
        """Bake a 2D scene of animated nodes into a storyboard model.

        Returns:
            The baked 2D storyboard
        """
        options = args[0] if args and isinstance(args[0], Scene2dGenerateOptions) else Scene2dGenerateOptions(*args, **kwargs)
        return cls._api().generate(Scene2dGenerateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def time_range(cls, scene: Scene2dInput) -> Scene2dTimeRangeResult:
        """Return the 2D scene's keyframed time span.

        Args:
            scene: The scene to inspect.

        Returns:
            The scene's keyframed span
        """
        ...

    @overload
    @classmethod
    def time_range(cls, options: Scene2dTimeRangeOptions) -> Scene2dTimeRangeResult:
        """Return the 2D scene's keyframed time span.

        Args:
            options: A `Scene2d.timeRange` request: read a scene's keyframed span.

        Returns:
            The scene's keyframed span
        """
        ...

    @classmethod
    def time_range(cls, *args: object, **kwargs: object) -> Scene2dTimeRangeResult:
        """Return the 2D scene's keyframed time span.

        Returns:
            The scene's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Scene2dTimeRangeOptions) else Scene2dTimeRangeOptions(*args, **kwargs)
        return cls._api().time_range(Scene2dTimeRangeRequest(**to_kwargs(options)))
