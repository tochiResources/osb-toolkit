from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.node3d_api import Node3dAPI
from osbtk.client._base.runtime.storyboard.object3d import Object3d as Object3dBase
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.core.box2 import Box2
from osbtk.models.keyframe.channel_axis import ChannelAxis
from osbtk.models.command.command_value import CommandValue
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.effects.effect import Effect
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.storyboard.node3d import Node3d as Node3dModel
from osbtk.models.api.storyboard.node3d_bounds_request import Node3dBoundsRequest
from osbtk.models.api.storyboard.node3d_clear_request import Node3dClearRequest
from osbtk.models.api.storyboard.node3d_command_request import Node3dCommandRequest
from osbtk.models.api.storyboard.node3d_configure_request import Node3dConfigureRequest
from osbtk.models.storyboard.node3d_info import Node3dInfo
from osbtk.models.api.storyboard.node3d_loop_request import Node3dLoopRequest
from osbtk.models.api.storyboard.node3d_name_request import Node3dNameRequest
from osbtk.models.api.storyboard.node3d_orientation_request import Node3dOrientationRequest
from osbtk.models.api.storyboard.node3d_parameter_command_request import Node3dParameterCommandRequest
from osbtk.models.api.storyboard.node3d_request import Node3dRequest
from osbtk.models.api.storyboard.node3d_scalar_command_request import Node3dScalarCommandRequest
from osbtk.models.storyboard.node3d_state import Node3dState
from osbtk.models.api.storyboard.node3d_toggle_command_request import Node3dToggleCommandRequest
from osbtk.models.api.storyboard.node3d_trigger_request import Node3dTriggerRequest
from osbtk.models.api.storyboard.node3d_vector_command_request import Node3dVectorCommandRequest
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.api.storyboard.object3d_request import Object3dRequest
from osbtk.models.api.storyboard.object3d_state_request import Object3dStateRequest
from osbtk.models.api.storyboard.object3d_time_request import Object3dTimeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.command.parameter_type import ParameterType
from osbtk.models.storyboard.sorter_type import SorterType
from osbtk.models.storyboard.sprite_command_stats import SpriteCommandStats
from osbtk.models.api.storyboard.sprite_commands_result import SpriteCommandsResult
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.core.vector2 import Vector2
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.api_client import ApiClient
from osbtk.client.options import Node3dBoundsOptions, Node3dClearOptions, Node3dCommandOptions, Node3dConfigureOptions, Node3dLoopOptions, Node3dNameOptions, Node3dOrientationOptions, Node3dParameterCommandOptions, Node3dScalarCommandOptions, Node3dToggleCommandOptions, Node3dTriggerOptions, Node3dVectorCommandOptions, Object3dStateOptions, Object3dTimeOptions, normalize_command_easing, normalize_command_kind, normalize_command_value, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Node3d(Object3dBase, ABC):
    """The osb_client `Node3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Node3dAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
        super().__init__(configuration, value, api)
        self._configuration = configuration
        self._value = value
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

    def __enter__(self) -> "Node3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        raise RuntimeError(f"Unsupported runtime value client: {tag}")

    @overload
    def additive(self, time: float) -> None:
        """Toggle additive blending on to the 3d node.

        Args:
            time: The time the toggle starts in milliseconds.

        Returns:
            Toggle additive blending on to the 3d node.
        """
        ...

    @overload
    def additive(self, startTime: float, endTime: float) -> None:
        """Toggle additive blending on to the 3d node.

        Args:
            startTime: The time the toggle starts in milliseconds.
            endTime: The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.

        Returns:
            Toggle additive blending on to the 3d node.
        """
        ...

    @overload
    def additive(self, options: Node3dToggleCommandOptions) -> None:
        """Toggle additive blending on to the 3d node.

        Args:
            options: A toggle command request (additive, flipH, flipV) for a 3D node.

        Returns:
            Toggle additive blending on to the 3d node.
        """
        ...

    def additive(self, *args: object, **kwargs: object) -> None:
        """Toggle additive blending on to the 3d node.

        Returns:
            Toggle additive blending on to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dToggleCommandOptions):
            options = args[0]
        elif len(args) == 1:
            options = Node3dToggleCommandOptions(startTime=args[0], endTime=args[0])
        elif len(args) == 2:
            options = Node3dToggleCommandOptions(startTime=args[0], endTime=args[1])
        elif not args:
            options = Node3dToggleCommandOptions(**kwargs)
        else:
            raise TypeError("additive: unsupported arguments")
        Node3dAPI(self._configuration).additive(Node3dToggleCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def additive_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
        """
        ...

    @overload
    def additive_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
        """
        ...

    def additive_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).additive_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def anchor(self, time: float, anchor: Vector3) -> None:
        """Append an anchor command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            anchor: The starting vector value.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, startTime: float, endTime: float, startAnchor: Vector3, endAnchor: Vector3) -> None:
        """Append an anchor command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchor: The starting vector value.
            endAnchor: The ending vector value.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startAnchor: Vector3, endAnchor: Vector3) -> None:
        """Append an anchor command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchor: The starting vector value.
            endAnchor: The ending vector value.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, options: Node3dVectorCommandOptions) -> None:
        """Append an anchor command to the 3d node.

        Args:
            options: A vector command request for a 3D node.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    def anchor(self, *args: object, **kwargs: object) -> None:
        """Append an anchor command to the 3d node.

        Returns:
            Append an anchor command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dVectorCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dVectorCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dVectorCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dVectorCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dVectorCommandOptions(**kwargs)
        else:
            raise TypeError("anchor: unsupported arguments")
        Node3dAPI(self._configuration).anchor(Node3dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def anchor_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
        """
        ...

    @overload
    def anchor_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
        """
        ...

    def anchor_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).anchor_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def anchor_x(self, time: float, anchorX: float) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            anchorX: The starting scalar value.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, startTime: float, endTime: float, startAnchorX: float, endAnchorX: float) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorX: The starting scalar value.
            endAnchorX: The ending scalar value.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startAnchorX: float, endAnchorX: float) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorX: The starting scalar value.
            endAnchorX: The ending scalar value.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, options: Node3dScalarCommandOptions) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    def anchor_x(self, *args: object, **kwargs: object) -> None:
        """Append an X-axis anchor command to the 3d node.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("anchor_x: unsupported arguments")
        Node3dAPI(self._configuration).anchor_x(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def anchor_x_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
        """
        ...

    @overload
    def anchor_x_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
        """
        ...

    def anchor_x_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).anchor_x_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def anchor_y(self, time: float, anchorY: float) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            anchorY: The starting scalar value.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, startTime: float, endTime: float, startAnchorY: float, endAnchorY: float) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorY: The starting scalar value.
            endAnchorY: The ending scalar value.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startAnchorY: float, endAnchorY: float) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorY: The starting scalar value.
            endAnchorY: The ending scalar value.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, options: Node3dScalarCommandOptions) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    def anchor_y(self, *args: object, **kwargs: object) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("anchor_y: unsupported arguments")
        Node3dAPI(self._configuration).anchor_y(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def anchor_y_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
        """
        ...

    @overload
    def anchor_y_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
        """
        ...

    def anchor_y_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).anchor_y_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def anchor_z(self, time: float, anchorZ: float) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            anchorZ: The starting scalar value.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, startTime: float, endTime: float, startAnchorZ: float, endAnchorZ: float) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorZ: The starting scalar value.
            endAnchorZ: The ending scalar value.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startAnchorZ: float, endAnchorZ: float) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorZ: The starting scalar value.
            endAnchorZ: The ending scalar value.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, options: Node3dScalarCommandOptions) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    def anchor_z(self, *args: object, **kwargs: object) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("anchor_z: unsupported arguments")
        Node3dAPI(self._configuration).anchor_z(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def anchor_z_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
        """
        ...

    @overload
    def anchor_z_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
        """
        ...

    def anchor_z_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).anchor_z_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def clear_all_commands(self) -> bool:
        """Remove all commands from the 3d node.

        Returns:
            Remove all commands from the 3d node.
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool]) -> bool:
        """Remove all commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.

        Returns:
            Remove all commands from the 3d node.
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], *, fromTime: Optional[float] = None, kind: Optional[StoryboardCommandKind] = None, toTime: Optional[float] = None) -> bool:
        """Remove all commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.

        Returns:
            Remove all commands from the 3d node.
        """
        ...

    @overload
    def clear_all_commands(self, options: Node3dClearOptions) -> bool:
        """Remove all commands from the 3d node.

        Args:
            options: A 3D node command-clear request.

        Returns:
            Remove all commands from the 3d node.
        """
        ...

    def clear_all_commands(self, *args: object, **kwargs: object) -> bool:
        """Remove all commands from the 3d node.

        Returns:
            Remove all commands from the 3d node.
        """
        options = args[0] if args and isinstance(args[0], Node3dClearOptions) else Node3dClearOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).clear_all_commands(Node3dClearRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def clear_commands(self) -> bool:
        """Clear matching commands from the 3d node.

        Returns:
            Clear matching commands from the 3d node.
        """
        ...

    @overload
    def clear_commands(self, cleanCut: Optional[bool]) -> bool:
        """Clear matching commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.

        Returns:
            Clear matching commands from the 3d node.
        """
        ...

    @overload
    def clear_commands(self, cleanCut: Optional[bool], *, fromTime: Optional[float] = None, kind: Optional[StoryboardCommandKind] = None, toTime: Optional[float] = None) -> bool:
        """Clear matching commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.

        Returns:
            Clear matching commands from the 3d node.
        """
        ...

    @overload
    def clear_commands(self, options: Node3dClearOptions) -> bool:
        """Clear matching commands from the 3d node.

        Args:
            options: A 3D node command-clear request.

        Returns:
            Clear matching commands from the 3d node.
        """
        ...

    def clear_commands(self, *args: object, **kwargs: object) -> bool:
        """Clear matching commands from the 3d node.

        Returns:
            Clear matching commands from the 3d node.
        """
        options = args[0] if args and isinstance(args[0], Node3dClearOptions) else Node3dClearOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).clear_commands(Node3dClearRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def command(self, kind: StoryboardCommandKind, time: float, value: CommandValue) -> None:
        """Append a transform command to the 3d node.

        Args:
            kind: The command kind.
            time: The command start time in milliseconds.
            value: The command's start value payload.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, kind: StoryboardCommandKind, startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue) -> None:
        """Append a transform command to the 3d node.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The command's start value payload.
            endValue: The command's end value payload.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, kind: StoryboardCommandKind, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue) -> None:
        """Append a transform command to the 3d node.

        Args:
            kind: The command kind.
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The command's start value payload.
            endValue: The command's end value payload.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, kind: StoryboardCommandKind, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue, *, parameter: Optional[ParameterType] = None) -> None:
        """Append a transform command to the 3d node.

        Args:
            kind: The command kind.
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The command's start value payload.
            endValue: The command's end value payload.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, options: Node3dCommandOptions) -> None:
        """Append a transform command to the 3d node.

        Args:
            options: A 3D node command request.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    def command(self, *args: object, **kwargs: object) -> None:
        """Append a transform command to the 3d node.

        Returns:
            Append a transform command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dCommandOptions):
            options = args[0]
        elif len(args) == 3:
            options = Node3dCommandOptions(kind=args[0], startTime=args[1], endTime=args[1], start=args[2], end=args[2])
        elif len(args) == 5:
            options = Node3dCommandOptions(kind=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif len(args) == 6:
            options = Node3dCommandOptions(kind=args[0], easing=args[1], startTime=args[2], endTime=args[3], start=args[4], end=args[5])
        elif len(args) == 6:
            options = Node3dCommandOptions(kind=args[0], easing=args[1], startTime=args[2], endTime=args[3], start=args[4], end=args[5])
        elif not args:
            options = Node3dCommandOptions(**kwargs)
        else:
            raise TypeError("command: unsupported arguments")
        options.kind = normalize_command_kind(options.kind)
        options.start = normalize_command_value(options.start)
        options.end = normalize_command_value(options.end)
        options.easing = normalize_command_easing(options.easing)
        Node3dAPI(self._configuration).command(Node3dCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    def command_stats(self) -> SpriteCommandStats:
        """Return command statistics for the 3d node.

        Returns:
            Return command statistics for the 3d node.
        """
        return Node3dAPI(self._configuration).command_stats(Node3dRequest(object=self._bind_value(Object3d, self._value)))

    def commands(self) -> SpriteCommandsResult:
        """Return the 3d node's commands, loops and triggers.

        Returns:
            Return the 3d node's commands, loops and triggers.
        """
        return Node3dAPI(self._configuration).commands(Node3dRequest(object=self._bind_value(Object3d, self._value)))

    def configure(self, options: Node3dConfigureOptions) -> Node3dInfo:
        """Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Node3dAPI(self._configuration).configure(Node3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def dimensions_at(self, time: float) -> Vector3:
        """Sample the 3d node's dimensions at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's dimensions at a time.
        """
        ...

    @overload
    def dimensions_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 3d node's dimensions at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d node's dimensions at a time.
        """
        ...

    def dimensions_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d node's dimensions at a time.

        Returns:
            Sample the 3d node's dimensions at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).dimensions_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    def end_group(self) -> None:
        """Close the most recent loop or trigger command group on the 3d node.

        Returns:
            Close the most recent loop or trigger command group on the 3d node.
        """
        Node3dAPI(self._configuration).end_group(Node3dRequest(object=self._bind_value(Object3d, self._value)))

    @overload
    def flip_h(self, time: float) -> None:
        """Toggle horizontal flipping on to the 3d node.

        Args:
            time: The time the toggle starts in milliseconds.

        Returns:
            Toggle horizontal flipping on to the 3d node.
        """
        ...

    @overload
    def flip_h(self, startTime: float, endTime: float) -> None:
        """Toggle horizontal flipping on to the 3d node.

        Args:
            startTime: The time the toggle starts in milliseconds.
            endTime: The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.

        Returns:
            Toggle horizontal flipping on to the 3d node.
        """
        ...

    @overload
    def flip_h(self, options: Node3dToggleCommandOptions) -> None:
        """Toggle horizontal flipping on to the 3d node.

        Args:
            options: A toggle command request (additive, flipH, flipV) for a 3D node.

        Returns:
            Toggle horizontal flipping on to the 3d node.
        """
        ...

    def flip_h(self, *args: object, **kwargs: object) -> None:
        """Toggle horizontal flipping on to the 3d node.

        Returns:
            Toggle horizontal flipping on to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dToggleCommandOptions):
            options = args[0]
        elif len(args) == 1:
            options = Node3dToggleCommandOptions(startTime=args[0], endTime=args[0])
        elif len(args) == 2:
            options = Node3dToggleCommandOptions(startTime=args[0], endTime=args[1])
        elif not args:
            options = Node3dToggleCommandOptions(**kwargs)
        else:
            raise TypeError("flip_h: unsupported arguments")
        Node3dAPI(self._configuration).flip_h(Node3dToggleCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def flip_h_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
        """
        ...

    @overload
    def flip_h_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
        """
        ...

    def flip_h_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).flip_h_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def flip_v(self, time: float) -> None:
        """Toggle vertical flipping on to the 3d node.

        Args:
            time: The time the toggle starts in milliseconds.

        Returns:
            Toggle vertical flipping on to the 3d node.
        """
        ...

    @overload
    def flip_v(self, startTime: float, endTime: float) -> None:
        """Toggle vertical flipping on to the 3d node.

        Args:
            startTime: The time the toggle starts in milliseconds.
            endTime: The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.

        Returns:
            Toggle vertical flipping on to the 3d node.
        """
        ...

    @overload
    def flip_v(self, options: Node3dToggleCommandOptions) -> None:
        """Toggle vertical flipping on to the 3d node.

        Args:
            options: A toggle command request (additive, flipH, flipV) for a 3D node.

        Returns:
            Toggle vertical flipping on to the 3d node.
        """
        ...

    def flip_v(self, *args: object, **kwargs: object) -> None:
        """Toggle vertical flipping on to the 3d node.

        Returns:
            Toggle vertical flipping on to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dToggleCommandOptions):
            options = args[0]
        elif len(args) == 1:
            options = Node3dToggleCommandOptions(startTime=args[0], endTime=args[0])
        elif len(args) == 2:
            options = Node3dToggleCommandOptions(startTime=args[0], endTime=args[1])
        elif not args:
            options = Node3dToggleCommandOptions(**kwargs)
        else:
            raise TypeError("flip_v: unsupported arguments")
        Node3dAPI(self._configuration).flip_v(Node3dToggleCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def flip_v_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
        """
        ...

    @overload
    def flip_v_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
        """
        ...

    def flip_v_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).flip_v_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def in_screen_bounds(self, time: float, size: Vector3) -> bool:
        """Check whether the 3d node's sampled bounds intersect the screen.

        Args:
            time: The sample time in milliseconds.
            size: The sprite size including depth.

        Returns:
            Check whether the 3d node's sampled bounds intersect the screen.
        """
        ...

    @overload
    def in_screen_bounds(self, time: float, size: Vector3, *, bounds: Optional[Box2] = None, originOffset: Optional[Vector2] = None) -> bool:
        """Check whether the 3d node's sampled bounds intersect the screen.

        Args:
            time: The sample time in milliseconds.
            size: The sprite size including depth.

        Returns:
            Check whether the 3d node's sampled bounds intersect the screen.
        """
        ...

    @overload
    def in_screen_bounds(self, options: Node3dBoundsOptions) -> bool:
        """Check whether the 3d node's sampled bounds intersect the screen.

        Args:
            options: A node screen-bounds query in 3D.

        Returns:
            Check whether the 3d node's sampled bounds intersect the screen.
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> bool:
        """Check whether the 3d node's sampled bounds intersect the screen.

        Returns:
            Check whether the 3d node's sampled bounds intersect the screen.
        """
        options = args[0] if args and isinstance(args[0], Node3dBoundsOptions) else Node3dBoundsOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).in_screen_bounds(Node3dBoundsRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    def info(self) -> Node3dInfo:
        """Return the 3d node's identity, hierarchy and transform information.

        Returns:
            Return the 3d node's identity, hierarchy and transform information.
        """
        return Node3dAPI(self._configuration).info(Object3dRequest(object=self._bind_value(Object3d, self._value)))

    @overload
    def move(self, time: float, position: Vector3) -> None:
        """Append a move command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            position: The starting vector value.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, startTime: float, endTime: float, startPosition: Vector3, endPosition: Vector3) -> None:
        """Append a move command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startPosition: The starting vector value.
            endPosition: The ending vector value.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startPosition: Vector3, endPosition: Vector3) -> None:
        """Append a move command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startPosition: The starting vector value.
            endPosition: The ending vector value.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, options: Node3dVectorCommandOptions) -> None:
        """Append a move command to the 3d node.

        Args:
            options: A vector command request for a 3D node.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    def move(self, *args: object, **kwargs: object) -> None:
        """Append a move command to the 3d node.

        Returns:
            Append a move command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dVectorCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dVectorCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dVectorCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dVectorCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dVectorCommandOptions(**kwargs)
        else:
            raise TypeError("move: unsupported arguments")
        Node3dAPI(self._configuration).move(Node3dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def move_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
        """
        ...

    @overload
    def move_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
        """
        ...

    def move_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).move_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def move_x(self, time: float, x: float) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            x: The starting scalar value.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, startTime: float, endTime: float, startX: float, endX: float) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startX: The starting scalar value.
            endX: The ending scalar value.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startX: float, endX: float) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startX: The starting scalar value.
            endX: The ending scalar value.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, options: Node3dScalarCommandOptions) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    def move_x(self, *args: object, **kwargs: object) -> None:
        """Append a horizontal move command to the 3d node.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("move_x: unsupported arguments")
        Node3dAPI(self._configuration).move_x(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def move_x_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
        """
        ...

    @overload
    def move_x_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
        """
        ...

    def move_x_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).move_x_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def move_y(self, time: float, y: float) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            y: The starting scalar value.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, startTime: float, endTime: float, startY: float, endY: float) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startY: The starting scalar value.
            endY: The ending scalar value.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startY: float, endY: float) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startY: The starting scalar value.
            endY: The ending scalar value.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, options: Node3dScalarCommandOptions) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    def move_y(self, *args: object, **kwargs: object) -> None:
        """Append a vertical move command to the 3d node.

        Returns:
            Append a vertical move command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("move_y: unsupported arguments")
        Node3dAPI(self._configuration).move_y(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def move_y_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
        """
        ...

    @overload
    def move_y_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
        """
        ...

    def move_y_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).move_y_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def move_z(self, time: float, z: float) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            z: The starting scalar value.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, startTime: float, endTime: float, startZ: float, endZ: float) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startZ: The starting scalar value.
            endZ: The ending scalar value.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startZ: float, endZ: float) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startZ: The starting scalar value.
            endZ: The ending scalar value.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, options: Node3dScalarCommandOptions) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    def move_z(self, *args: object, **kwargs: object) -> None:
        """Append a Z-axis move command to the 3d node.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("move_z: unsupported arguments")
        Node3dAPI(self._configuration).move_z(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def move_z_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
        """
        ...

    @overload
    def move_z_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
        """
        ...

    def move_z_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).move_z_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def orientation(self, time: float, orientation: Vector4) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            orientation: The starting orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, startTime: float, endTime: float, startOrientation: Vector4, endOrientation: Vector4) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startOrientation: The starting orientation quaternion.
            endOrientation: The ending orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startOrientation: Vector4, endOrientation: Vector4) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startOrientation: The starting orientation quaternion.
            endOrientation: The ending orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startOrientation: Vector4, endOrientation: Vector4, *, lockedAxes: Optional[List[ChannelAxis]] = None) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startOrientation: The starting orientation quaternion.
            endOrientation: The ending orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, options: Node3dOrientationOptions) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            options: An orientation command request for a 3D node using quaternion interpolation.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    def orientation(self, *args: object, **kwargs: object) -> None:
        """Append a quaternion orientation command to the 3d node.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dOrientationOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dOrientationOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dOrientationOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dOrientationOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif len(args) == 5:
            options = Node3dOrientationOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dOrientationOptions(**kwargs)
        else:
            raise TypeError("orientation: unsupported arguments")
        Node3dAPI(self._configuration).orientation(Node3dOrientationRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def orientation_at(self, time: float) -> Vector4:
        """Sample the 3d node's orientation quaternion at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's orientation quaternion at a time.
        """
        ...

    @overload
    def orientation_at(self, options: Object3dTimeOptions) -> Vector4:
        """Sample the 3d node's orientation quaternion at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d node's orientation quaternion at a time.
        """
        ...

    def orientation_at(self, *args: object, **kwargs: object) -> Vector4:
        """Sample the 3d node's orientation quaternion at a time.

        Returns:
            Sample the 3d node's orientation quaternion at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).orientation_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def orientation_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
        """
        ...

    @overload
    def orientation_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
        """
        ...

    def orientation_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).orientation_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def parameter(self, time: float, parameter: ParameterType) -> None:
        """Append a parameter command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, startTime: float, endTime: float, parameter: ParameterType) -> None:
        """Append a parameter command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, parameter: ParameterType) -> None:
        """Append a parameter command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, options: Node3dParameterCommandOptions) -> None:
        """Append a parameter command to the 3d node.

        Args:
            options: A parameter command request for a 3D node.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    def parameter(self, *args: object, **kwargs: object) -> None:
        """Append a parameter command to the 3d node.

        Returns:
            Append a parameter command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dParameterCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dParameterCommandOptions(startTime=args[0], endTime=args[0], parameter=args[1])
        elif len(args) == 3:
            options = Node3dParameterCommandOptions(startTime=args[0], endTime=args[1], parameter=args[2])
        elif len(args) == 4:
            options = Node3dParameterCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], parameter=args[3])
        elif not args:
            options = Node3dParameterCommandOptions(**kwargs)
        else:
            raise TypeError("parameter: unsupported arguments")
        Node3dAPI(self._configuration).parameter(Node3dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def parameter_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
        """
        ...

    @overload
    def parameter_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
        """
        ...

    def parameter_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).parameter_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def rotate(self, time: float, rotation: float) -> None:
        """Append a rotation command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            rotation: The starting scalar value.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, startTime: float, endTime: float, startRotation: float, endRotation: float) -> None:
        """Append a rotation command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotation: The starting scalar value.
            endRotation: The ending scalar value.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startRotation: float, endRotation: float) -> None:
        """Append a rotation command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotation: The starting scalar value.
            endRotation: The ending scalar value.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, options: Node3dScalarCommandOptions) -> None:
        """Append a rotation command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    def rotate(self, *args: object, **kwargs: object) -> None:
        """Append a rotation command to the 3d node.

        Returns:
            Append a rotation command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("rotate: unsupported arguments")
        Node3dAPI(self._configuration).rotate(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotate_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
        """
        ...

    @overload
    def rotate_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
        """
        ...

    def rotate_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).rotate_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def rotate_x(self, time: float, rotationX: float) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            rotationX: The starting scalar value.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, startTime: float, endTime: float, startRotationX: float, endRotationX: float) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationX: The starting scalar value.
            endRotationX: The ending scalar value.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startRotationX: float, endRotationX: float) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationX: The starting scalar value.
            endRotationX: The ending scalar value.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, options: Node3dScalarCommandOptions) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    def rotate_x(self, *args: object, **kwargs: object) -> None:
        """Append an X-axis rotation command to the 3d node.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("rotate_x: unsupported arguments")
        Node3dAPI(self._configuration).rotate_x(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotate_x_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
        """
        ...

    @overload
    def rotate_x_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
        """
        ...

    def rotate_x_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).rotate_x_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def rotate_y(self, time: float, rotationY: float) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            rotationY: The starting scalar value.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, startTime: float, endTime: float, startRotationY: float, endRotationY: float) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationY: The starting scalar value.
            endRotationY: The ending scalar value.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startRotationY: float, endRotationY: float) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationY: The starting scalar value.
            endRotationY: The ending scalar value.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, options: Node3dScalarCommandOptions) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    def rotate_y(self, *args: object, **kwargs: object) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("rotate_y: unsupported arguments")
        Node3dAPI(self._configuration).rotate_y(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotate_y_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
        """
        ...

    @overload
    def rotate_y_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
        """
        ...

    def rotate_y_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).rotate_y_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def rotate_z(self, time: float, rotationZ: float) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            rotationZ: The starting scalar value.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, startTime: float, endTime: float, startRotationZ: float, endRotationZ: float) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationZ: The starting scalar value.
            endRotationZ: The ending scalar value.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startRotationZ: float, endRotationZ: float) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationZ: The starting scalar value.
            endRotationZ: The ending scalar value.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, options: Node3dScalarCommandOptions) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    def rotate_z(self, *args: object, **kwargs: object) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("rotate_z: unsupported arguments")
        Node3dAPI(self._configuration).rotate_z(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotate_z_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
        """
        ...

    @overload
    def rotate_z_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
        """
        ...

    def rotate_z_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).rotate_z_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def scale(self, time: float, scale: float) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            scale: The starting scalar value.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, startTime: float, endTime: float, startScale: float, endScale: float) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScale: The starting scalar value.
            endScale: The ending scalar value.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScale: float, endScale: float) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScale: The starting scalar value.
            endScale: The ending scalar value.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, options: Node3dScalarCommandOptions) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> None:
        """Append a uniform scale command to the 3d node.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("scale: unsupported arguments")
        Node3dAPI(self._configuration).scale(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
        """
        ...

    @overload
    def scale_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
        """
        ...

    def scale_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).scale_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def scale_vec(self, time: float, scale: Vector3) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            scale: The starting vector value.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, startTime: float, endTime: float, startScale: Vector3, endScale: Vector3) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScale: The starting vector value.
            endScale: The ending vector value.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScale: Vector3, endScale: Vector3) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScale: The starting vector value.
            endScale: The ending vector value.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, options: Node3dVectorCommandOptions) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            options: A vector command request for a 3D node.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    def scale_vec(self, *args: object, **kwargs: object) -> None:
        """Append a per-axis scale command to the 3d node.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dVectorCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dVectorCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dVectorCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dVectorCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dVectorCommandOptions(**kwargs)
        else:
            raise TypeError("scale_vec: unsupported arguments")
        Node3dAPI(self._configuration).scale_vec(Node3dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_vec_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
        """
        ...

    @overload
    def scale_vec_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
        """
        ...

    def scale_vec_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).scale_vec_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def scale_x(self, time: float, scaleX: float) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            scaleX: The starting scalar value.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, startTime: float, endTime: float, startScaleX: float, endScaleX: float) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleX: The starting scalar value.
            endScaleX: The ending scalar value.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScaleX: float, endScaleX: float) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleX: The starting scalar value.
            endScaleX: The ending scalar value.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, options: Node3dScalarCommandOptions) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    def scale_x(self, *args: object, **kwargs: object) -> None:
        """Append an X-axis scale command to the 3d node.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("scale_x: unsupported arguments")
        Node3dAPI(self._configuration).scale_x(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_x_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
        """
        ...

    @overload
    def scale_x_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
        """
        ...

    def scale_x_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).scale_x_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def scale_y(self, time: float, scaleY: float) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            scaleY: The starting scalar value.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, startTime: float, endTime: float, startScaleY: float, endScaleY: float) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleY: The starting scalar value.
            endScaleY: The ending scalar value.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScaleY: float, endScaleY: float) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleY: The starting scalar value.
            endScaleY: The ending scalar value.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, options: Node3dScalarCommandOptions) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    def scale_y(self, *args: object, **kwargs: object) -> None:
        """Append a Y-axis scale command to the 3d node.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("scale_y: unsupported arguments")
        Node3dAPI(self._configuration).scale_y(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_y_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
        """
        ...

    @overload
    def scale_y_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
        """
        ...

    def scale_y_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).scale_y_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def scale_z(self, time: float, scaleZ: float) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            time: The command start time in milliseconds.
            scaleZ: The starting scalar value.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, startTime: float, endTime: float, startScaleZ: float, endScaleZ: float) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleZ: The starting scalar value.
            endScaleZ: The ending scalar value.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScaleZ: float, endScaleZ: float) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleZ: The starting scalar value.
            endScaleZ: The ending scalar value.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, options: Node3dScalarCommandOptions) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            options: A scalar command request for a 3D node.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    def scale_z(self, *args: object, **kwargs: object) -> None:
        """Append a Z-axis scale command to the 3d node.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        if len(args) == 1 and isinstance(args[0], Node3dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node3dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node3dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node3dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("scale_z: unsupported arguments")
        Node3dAPI(self._configuration).scale_z(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_z_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
        """
        ...

    @overload
    def scale_z_easing_at(self, options: Object3dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
        """
        ...

    def scale_z_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).scale_z_easing_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def set_name(self) -> None:
        """Set the 3d node's display name.

        Returns:
            Set the 3d node's display name.
        """
        ...

    @overload
    def set_name(self, name: Optional[str]) -> None:
        """Set the 3d node's display name.

        Args:
            name: The new display name.

        Returns:
            Set the 3d node's display name.
        """
        ...

    @overload
    def set_name(self, options: Node3dNameOptions) -> None:
        """Set the 3d node's display name.

        Args:
            options: A 3D node name update request.

        Returns:
            Set the 3d node's display name.
        """
        ...

    def set_name(self, *args: object, **kwargs: object) -> None:
        """Set the 3d node's display name.

        Returns:
            Set the 3d node's display name.
        """
        options = args[0] if args and isinstance(args[0], Node3dNameOptions) else Node3dNameOptions(*args, **kwargs)
        Node3dAPI(self._configuration).set_name(Node3dNameRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def start_loop_group(self) -> None:
        """Start a loop command group on the 3d node.

        Returns:
            Start a loop command group on the 3d node.
        """
        ...

    @overload
    def start_loop_group(self, count: Optional[float]) -> None:
        """Start a loop command group on the 3d node.

        Args:
            count: The number of iterations.

        Returns:
            Start a loop command group on the 3d node.
        """
        ...

    @overload
    def start_loop_group(self, count: Optional[float], *, startTime: Optional[float] = None) -> None:
        """Start a loop command group on the 3d node.

        Args:
            count: The number of iterations.

        Returns:
            Start a loop command group on the 3d node.
        """
        ...

    @overload
    def start_loop_group(self, options: Node3dLoopOptions) -> None:
        """Start a loop command group on the 3d node.

        Args:
            options: A 3D node loop-group start request.

        Returns:
            Start a loop command group on the 3d node.
        """
        ...

    def start_loop_group(self, *args: object, **kwargs: object) -> None:
        """Start a loop command group on the 3d node.

        Returns:
            Start a loop command group on the 3d node.
        """
        options = args[0] if args and isinstance(args[0], Node3dLoopOptions) else Node3dLoopOptions(*args, **kwargs)
        Node3dAPI(self._configuration).start_loop_group(Node3dLoopRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def start_trigger_group(self) -> None:
        """Start a trigger command group on the 3d node.

        Returns:
            Start a trigger command group on the 3d node.
        """
        ...

    @overload
    def start_trigger_group(self, endTime: Optional[float]) -> None:
        """Start a trigger command group on the 3d node.

        Args:
            endTime: The trigger end time in milliseconds.

        Returns:
            Start a trigger command group on the 3d node.
        """
        ...

    @overload
    def start_trigger_group(self, endTime: Optional[float], *, group: Optional[int] = None, name: Optional[str] = None, startTime: Optional[float] = None) -> None:
        """Start a trigger command group on the 3d node.

        Args:
            endTime: The trigger end time in milliseconds.

        Returns:
            Start a trigger command group on the 3d node.
        """
        ...

    @overload
    def start_trigger_group(self, options: Node3dTriggerOptions) -> None:
        """Start a trigger command group on the 3d node.

        Args:
            options: A 3D node trigger-group start request.

        Returns:
            Start a trigger command group on the 3d node.
        """
        ...

    def start_trigger_group(self, *args: object, **kwargs: object) -> None:
        """Start a trigger command group on the 3d node.

        Returns:
            Start a trigger command group on the 3d node.
        """
        options = args[0] if args and isinstance(args[0], Node3dTriggerOptions) else Node3dTriggerOptions(*args, **kwargs)
        Node3dAPI(self._configuration).start_trigger_group(Node3dTriggerRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def state_at(self, time: float) -> Node3dState:
        """Sample the 3d node's transform and object state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's transform and object state at a time.
        """
        ...

    @overload
    def state_at(self, options: Object3dStateOptions) -> Node3dState:
        """Sample the 3d node's transform and object state at a time.

        Args:
            options: A request to sample a 3D node.

        Returns:
            Sample the 3d node's transform and object state at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Node3dState:
        """Sample the 3d node's transform and object state at a time.

        Returns:
            Sample the 3d node's transform and object state at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dStateOptions) else Object3dStateOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).state_at(Object3dStateRequest(**to_kwargs(options), node=self._bind_value(Node3dModel, self._value)))

    @overload
    def world_dimensions_at(self, time: float) -> Vector3:
        """Sample the 3d node's world dimensions at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's world dimensions at a time.
        """
        ...

    @overload
    def world_dimensions_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 3d node's world dimensions at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d node's world dimensions at a time.
        """
        ...

    def world_dimensions_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d node's world dimensions at a time.

        Returns:
            Sample the 3d node's world dimensions at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).world_dimensions_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def world_z_depth_at(self, time: float) -> float:
        """Sample the 3d node's world depth at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's world depth at a time.
        """
        ...

    @overload
    def world_z_depth_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 3d node's world depth at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d node's world depth at a time.
        """
        ...

    def world_z_depth_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d node's world depth at a time.

        Returns:
            Sample the 3d node's world depth at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).world_z_depth_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def z_depth_at(self, time: float) -> float:
        """Sample the 3d node's local depth at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's local depth at a time.
        """
        ...

    @overload
    def z_depth_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 3d node's local depth at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d node's local depth at a time.
        """
        ...

    def z_depth_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d node's local depth at a time.

        Returns:
            Sample the 3d node's local depth at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).z_depth_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value
