from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.node2d_api import Node2dAPI
from osbtk.client._base.runtime.storyboard.object2d import Object2d as Object2dBase
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.core.box2 import Box2
from osbtk.models.keyframe.channel_axis import ChannelAxis
from osbtk.models.command.command_value import CommandValue
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.effects.effect import Effect
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.storyboard.node2d import Node2d as Node2dModel
from osbtk.models.api.storyboard.node2d_bounds_request import Node2dBoundsRequest
from osbtk.models.api.storyboard.node2d_clear_request import Node2dClearRequest
from osbtk.models.api.storyboard.node2d_command_request import Node2dCommandRequest
from osbtk.models.api.storyboard.node2d_configure_request import Node2dConfigureRequest
from osbtk.models.storyboard.node2d_info import Node2dInfo
from osbtk.models.api.storyboard.node2d_loop_request import Node2dLoopRequest
from osbtk.models.api.storyboard.node2d_name_request import Node2dNameRequest
from osbtk.models.api.storyboard.node2d_orientation_request import Node2dOrientationRequest
from osbtk.models.api.storyboard.node2d_parameter_command_request import Node2dParameterCommandRequest
from osbtk.models.api.storyboard.node2d_request import Node2dRequest
from osbtk.models.api.storyboard.node2d_scalar_command_request import Node2dScalarCommandRequest
from osbtk.models.storyboard.node2d_state import Node2dState
from osbtk.models.api.storyboard.node2d_toggle_command_request import Node2dToggleCommandRequest
from osbtk.models.api.storyboard.node2d_trigger_request import Node2dTriggerRequest
from osbtk.models.api.storyboard.node2d_vector_command_request import Node2dVectorCommandRequest
from osbtk.models.storyboard.object2d import Object2d
from osbtk.models.api.storyboard.object2d_request import Object2dRequest
from osbtk.models.api.storyboard.object2d_state_request import Object2dStateRequest
from osbtk.models.api.storyboard.object2d_time_request import Object2dTimeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.command.parameter_type import ParameterType
from osbtk.models.storyboard.sprite_command_stats import SpriteCommandStats
from osbtk.models.api.storyboard.sprite_commands_result import SpriteCommandsResult
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.core.vector2 import Vector2
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.api_client import ApiClient
from osbtk.client.options import Node2dBoundsOptions, Node2dClearOptions, Node2dCommandOptions, Node2dConfigureOptions, Node2dLoopOptions, Node2dNameOptions, Node2dOrientationOptions, Node2dParameterCommandOptions, Node2dScalarCommandOptions, Node2dToggleCommandOptions, Node2dTriggerOptions, Node2dVectorCommandOptions, Object2dStateOptions, Object2dTimeOptions, normalize_command_easing, normalize_command_kind, normalize_command_value, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Node2d(Object2dBase, ABC):
    """The osb_client `Node2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Node2dAPI) -> None:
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

    def __enter__(self) -> "Node2d":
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
        """Toggle additive blending on to the 2d node.

        Args:
            time: The time the toggle starts in milliseconds.

        Returns:
            Toggle additive blending on to the 2d node.
        """
        ...

    @overload
    def additive(self, startTime: float, endTime: float) -> None:
        """Toggle additive blending on to the 2d node.

        Args:
            startTime: The time the toggle starts in milliseconds.
            endTime: The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.

        Returns:
            Toggle additive blending on to the 2d node.
        """
        ...

    @overload
    def additive(self, options: Node2dToggleCommandOptions) -> None:
        """Toggle additive blending on to the 2d node.

        Args:
            options: A toggle command request (additive, flipH, flipV) for a 2D node.

        Returns:
            Toggle additive blending on to the 2d node.
        """
        ...

    def additive(self, *args: object, **kwargs: object) -> None:
        """Toggle additive blending on to the 2d node.

        Returns:
            Toggle additive blending on to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dToggleCommandOptions):
            options = args[0]
        elif len(args) == 1:
            options = Node2dToggleCommandOptions(startTime=args[0], endTime=args[0])
        elif len(args) == 2:
            options = Node2dToggleCommandOptions(startTime=args[0], endTime=args[1])
        elif not args:
            options = Node2dToggleCommandOptions(**kwargs)
        else:
            raise TypeError("additive: unsupported arguments")
        Node2dAPI(self._configuration).additive(Node2dToggleCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def additive_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
        """
        ...

    @overload
    def additive_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
        """
        ...

    def additive_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).additive_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def anchor(self, time: float, anchor: Vector2) -> None:
        """Append an anchor command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            anchor: The starting vector value.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    @overload
    def anchor(self, startTime: float, endTime: float, startAnchor: Vector2, endAnchor: Vector2) -> None:
        """Append an anchor command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchor: The starting vector value.
            endAnchor: The ending vector value.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    @overload
    def anchor(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startAnchor: Vector2, endAnchor: Vector2) -> None:
        """Append an anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchor: The starting vector value.
            endAnchor: The ending vector value.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    @overload
    def anchor(self, options: Node2dVectorCommandOptions) -> None:
        """Append an anchor command to the 2d node.

        Args:
            options: A vector command request for a 2D node.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    def anchor(self, *args: object, **kwargs: object) -> None:
        """Append an anchor command to the 2d node.

        Returns:
            Append an anchor command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dVectorCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dVectorCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dVectorCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dVectorCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dVectorCommandOptions(**kwargs)
        else:
            raise TypeError("anchor: unsupported arguments")
        Node2dAPI(self._configuration).anchor(Node2dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def anchor_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
        """
        ...

    @overload
    def anchor_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
        """
        ...

    def anchor_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).anchor_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def anchor_x(self, time: float, anchorX: float) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            anchorX: The starting scalar value.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_x(self, startTime: float, endTime: float, startAnchorX: float, endAnchorX: float) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorX: The starting scalar value.
            endAnchorX: The ending scalar value.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_x(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startAnchorX: float, endAnchorX: float) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorX: The starting scalar value.
            endAnchorX: The ending scalar value.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_x(self, options: Node2dScalarCommandOptions) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    def anchor_x(self, *args: object, **kwargs: object) -> None:
        """Append an X-axis anchor command to the 2d node.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("anchor_x: unsupported arguments")
        Node2dAPI(self._configuration).anchor_x(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def anchor_x_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
        """
        ...

    @overload
    def anchor_x_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
        """
        ...

    def anchor_x_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).anchor_x_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def anchor_y(self, time: float, anchorY: float) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            anchorY: The starting scalar value.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_y(self, startTime: float, endTime: float, startAnchorY: float, endAnchorY: float) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorY: The starting scalar value.
            endAnchorY: The ending scalar value.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_y(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startAnchorY: float, endAnchorY: float) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startAnchorY: The starting scalar value.
            endAnchorY: The ending scalar value.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_y(self, options: Node2dScalarCommandOptions) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    def anchor_y(self, *args: object, **kwargs: object) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("anchor_y: unsupported arguments")
        Node2dAPI(self._configuration).anchor_y(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def anchor_y_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
        """
        ...

    @overload
    def anchor_y_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
        """
        ...

    def anchor_y_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).anchor_y_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def clear_all_commands(self) -> bool:
        """Remove all commands from the 2d node.

        Returns:
            Remove all commands from the 2d node.
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool]) -> bool:
        """Remove all commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.

        Returns:
            Remove all commands from the 2d node.
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], *, fromTime: Optional[float] = None, kind: Optional[StoryboardCommandKind] = None, toTime: Optional[float] = None) -> bool:
        """Remove all commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.

        Returns:
            Remove all commands from the 2d node.
        """
        ...

    @overload
    def clear_all_commands(self, options: Node2dClearOptions) -> bool:
        """Remove all commands from the 2d node.

        Args:
            options: A node command-clear request.

        Returns:
            Remove all commands from the 2d node.
        """
        ...

    def clear_all_commands(self, *args: object, **kwargs: object) -> bool:
        """Remove all commands from the 2d node.

        Returns:
            Remove all commands from the 2d node.
        """
        options = args[0] if args and isinstance(args[0], Node2dClearOptions) else Node2dClearOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).clear_all_commands(Node2dClearRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def clear_commands(self) -> bool:
        """Clear matching commands from the 2d node.

        Returns:
            Clear matching commands from the 2d node.
        """
        ...

    @overload
    def clear_commands(self, cleanCut: Optional[bool]) -> bool:
        """Clear matching commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.

        Returns:
            Clear matching commands from the 2d node.
        """
        ...

    @overload
    def clear_commands(self, cleanCut: Optional[bool], *, fromTime: Optional[float] = None, kind: Optional[StoryboardCommandKind] = None, toTime: Optional[float] = None) -> bool:
        """Clear matching commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.

        Returns:
            Clear matching commands from the 2d node.
        """
        ...

    @overload
    def clear_commands(self, options: Node2dClearOptions) -> bool:
        """Clear matching commands from the 2d node.

        Args:
            options: A node command-clear request.

        Returns:
            Clear matching commands from the 2d node.
        """
        ...

    def clear_commands(self, *args: object, **kwargs: object) -> bool:
        """Clear matching commands from the 2d node.

        Returns:
            Clear matching commands from the 2d node.
        """
        options = args[0] if args and isinstance(args[0], Node2dClearOptions) else Node2dClearOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).clear_commands(Node2dClearRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def command(self, kind: StoryboardCommandKind, time: float, value: CommandValue) -> None:
        """Append a transform command to the 2d node.

        Args:
            kind: The command kind.
            time: The command start time in milliseconds.
            value: The command's start value payload.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, kind: StoryboardCommandKind, startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue) -> None:
        """Append a transform command to the 2d node.

        Args:
            kind: The command kind.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The command's start value payload.
            endValue: The command's end value payload.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, kind: StoryboardCommandKind, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue) -> None:
        """Append a transform command to the 2d node.

        Args:
            kind: The command kind.
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The command's start value payload.
            endValue: The command's end value payload.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, kind: StoryboardCommandKind, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startValue: CommandValue, endValue: CommandValue, *, parameter: Optional[ParameterType] = None) -> None:
        """Append a transform command to the 2d node.

        Args:
            kind: The command kind.
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startValue: The command's start value payload.
            endValue: The command's end value payload.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, options: Node2dCommandOptions) -> None:
        """Append a transform command to the 2d node.

        Args:
            options: A 2D node command request (also used by scene-embedded nodes).

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    def command(self, *args: object, **kwargs: object) -> None:
        """Append a transform command to the 2d node.

        Returns:
            Append a transform command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dCommandOptions):
            options = args[0]
        elif len(args) == 3:
            options = Node2dCommandOptions(kind=args[0], startTime=args[1], endTime=args[1], start=args[2], end=args[2])
        elif len(args) == 5:
            options = Node2dCommandOptions(kind=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif len(args) == 6:
            options = Node2dCommandOptions(kind=args[0], easing=args[1], startTime=args[2], endTime=args[3], start=args[4], end=args[5])
        elif len(args) == 6:
            options = Node2dCommandOptions(kind=args[0], easing=args[1], startTime=args[2], endTime=args[3], start=args[4], end=args[5])
        elif not args:
            options = Node2dCommandOptions(**kwargs)
        else:
            raise TypeError("command: unsupported arguments")
        options.kind = normalize_command_kind(options.kind)
        options.start = normalize_command_value(options.start)
        options.end = normalize_command_value(options.end)
        options.easing = normalize_command_easing(options.easing)
        Node2dAPI(self._configuration).command(Node2dCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    def command_stats(self) -> SpriteCommandStats:
        """Return command statistics for the 2d node.

        Returns:
            Return command statistics for the 2d node.
        """
        return Node2dAPI(self._configuration).command_stats(Node2dRequest(object=self._bind_value(Object2d, self._value)))

    def commands(self) -> SpriteCommandsResult:
        """Return the 2d node's commands, loops and triggers.

        Returns:
            Return the 2d node's commands, loops and triggers.
        """
        return Node2dAPI(self._configuration).commands(Node2dRequest(object=self._bind_value(Object2d, self._value)))

    def configure(self, options: Node2dConfigureOptions) -> Node2dInfo:
        """Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Node2dAPI(self._configuration).configure(Node2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    def end_group(self) -> None:
        """Close the most recent loop or trigger command group on the 2d node.

        Returns:
            Close the most recent loop or trigger command group on the 2d node.
        """
        Node2dAPI(self._configuration).end_group(Node2dRequest(object=self._bind_value(Object2d, self._value)))

    @overload
    def flip_h(self, time: float) -> None:
        """Toggle horizontal flipping on to the 2d node.

        Args:
            time: The time the toggle starts in milliseconds.

        Returns:
            Toggle horizontal flipping on to the 2d node.
        """
        ...

    @overload
    def flip_h(self, startTime: float, endTime: float) -> None:
        """Toggle horizontal flipping on to the 2d node.

        Args:
            startTime: The time the toggle starts in milliseconds.
            endTime: The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.

        Returns:
            Toggle horizontal flipping on to the 2d node.
        """
        ...

    @overload
    def flip_h(self, options: Node2dToggleCommandOptions) -> None:
        """Toggle horizontal flipping on to the 2d node.

        Args:
            options: A toggle command request (additive, flipH, flipV) for a 2D node.

        Returns:
            Toggle horizontal flipping on to the 2d node.
        """
        ...

    def flip_h(self, *args: object, **kwargs: object) -> None:
        """Toggle horizontal flipping on to the 2d node.

        Returns:
            Toggle horizontal flipping on to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dToggleCommandOptions):
            options = args[0]
        elif len(args) == 1:
            options = Node2dToggleCommandOptions(startTime=args[0], endTime=args[0])
        elif len(args) == 2:
            options = Node2dToggleCommandOptions(startTime=args[0], endTime=args[1])
        elif not args:
            options = Node2dToggleCommandOptions(**kwargs)
        else:
            raise TypeError("flip_h: unsupported arguments")
        Node2dAPI(self._configuration).flip_h(Node2dToggleCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def flip_h_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
        """
        ...

    @overload
    def flip_h_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
        """
        ...

    def flip_h_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).flip_h_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def flip_v(self, time: float) -> None:
        """Toggle vertical flipping on to the 2d node.

        Args:
            time: The time the toggle starts in milliseconds.

        Returns:
            Toggle vertical flipping on to the 2d node.
        """
        ...

    @overload
    def flip_v(self, startTime: float, endTime: float) -> None:
        """Toggle vertical flipping on to the 2d node.

        Args:
            startTime: The time the toggle starts in milliseconds.
            endTime: The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.

        Returns:
            Toggle vertical flipping on to the 2d node.
        """
        ...

    @overload
    def flip_v(self, options: Node2dToggleCommandOptions) -> None:
        """Toggle vertical flipping on to the 2d node.

        Args:
            options: A toggle command request (additive, flipH, flipV) for a 2D node.

        Returns:
            Toggle vertical flipping on to the 2d node.
        """
        ...

    def flip_v(self, *args: object, **kwargs: object) -> None:
        """Toggle vertical flipping on to the 2d node.

        Returns:
            Toggle vertical flipping on to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dToggleCommandOptions):
            options = args[0]
        elif len(args) == 1:
            options = Node2dToggleCommandOptions(startTime=args[0], endTime=args[0])
        elif len(args) == 2:
            options = Node2dToggleCommandOptions(startTime=args[0], endTime=args[1])
        elif not args:
            options = Node2dToggleCommandOptions(**kwargs)
        else:
            raise TypeError("flip_v: unsupported arguments")
        Node2dAPI(self._configuration).flip_v(Node2dToggleCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def flip_v_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
        """
        ...

    @overload
    def flip_v_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
        """
        ...

    def flip_v_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).flip_v_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def in_screen_bounds(self, time: float, size: Vector3) -> bool:
        """Check whether the 2d node's sampled bounds intersect the screen.

        Args:
            time: The sample time in milliseconds.
            size: The sprite size including depth.

        Returns:
            Check whether the 2d node's sampled bounds intersect the screen.
        """
        ...

    @overload
    def in_screen_bounds(self, time: float, size: Vector3, *, bounds: Optional[Box2] = None, originOffset: Optional[Vector2] = None) -> bool:
        """Check whether the 2d node's sampled bounds intersect the screen.

        Args:
            time: The sample time in milliseconds.
            size: The sprite size including depth.

        Returns:
            Check whether the 2d node's sampled bounds intersect the screen.
        """
        ...

    @overload
    def in_screen_bounds(self, options: Node2dBoundsOptions) -> bool:
        """Check whether the 2d node's sampled bounds intersect the screen.

        Args:
            options: A node screen-bounds query.

        Returns:
            Check whether the 2d node's sampled bounds intersect the screen.
        """
        ...

    def in_screen_bounds(self, *args: object, **kwargs: object) -> bool:
        """Check whether the 2d node's sampled bounds intersect the screen.

        Returns:
            Check whether the 2d node's sampled bounds intersect the screen.
        """
        options = args[0] if args and isinstance(args[0], Node2dBoundsOptions) else Node2dBoundsOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).in_screen_bounds(Node2dBoundsRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    def info(self) -> Node2dInfo:
        """Return the 2d node's identity, hierarchy and transform information.

        Returns:
            Return the 2d node's identity, hierarchy and transform information.
        """
        return Node2dAPI(self._configuration).info(Object2dRequest(object=self._bind_value(Object2d, self._value)))

    @overload
    def move(self, time: float, position: Vector2) -> None:
        """Append a move command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            position: The starting vector value.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    @overload
    def move(self, startTime: float, endTime: float, startPosition: Vector2, endPosition: Vector2) -> None:
        """Append a move command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startPosition: The starting vector value.
            endPosition: The ending vector value.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    @overload
    def move(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startPosition: Vector2, endPosition: Vector2) -> None:
        """Append a move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startPosition: The starting vector value.
            endPosition: The ending vector value.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    @overload
    def move(self, options: Node2dVectorCommandOptions) -> None:
        """Append a move command to the 2d node.

        Args:
            options: A vector command request for a 2D node.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    def move(self, *args: object, **kwargs: object) -> None:
        """Append a move command to the 2d node.

        Returns:
            Append a move command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dVectorCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dVectorCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dVectorCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dVectorCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dVectorCommandOptions(**kwargs)
        else:
            raise TypeError("move: unsupported arguments")
        Node2dAPI(self._configuration).move(Node2dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def move_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
        """
        ...

    @overload
    def move_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
        """
        ...

    def move_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).move_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def move_x(self, time: float, x: float) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            x: The starting scalar value.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    @overload
    def move_x(self, startTime: float, endTime: float, startX: float, endX: float) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startX: The starting scalar value.
            endX: The ending scalar value.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    @overload
    def move_x(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startX: float, endX: float) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startX: The starting scalar value.
            endX: The ending scalar value.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    @overload
    def move_x(self, options: Node2dScalarCommandOptions) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    def move_x(self, *args: object, **kwargs: object) -> None:
        """Append a horizontal move command to the 2d node.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("move_x: unsupported arguments")
        Node2dAPI(self._configuration).move_x(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def move_x_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
        """
        ...

    @overload
    def move_x_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
        """
        ...

    def move_x_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).move_x_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def move_y(self, time: float, y: float) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            y: The starting scalar value.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    @overload
    def move_y(self, startTime: float, endTime: float, startY: float, endY: float) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startY: The starting scalar value.
            endY: The ending scalar value.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    @overload
    def move_y(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startY: float, endY: float) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startY: The starting scalar value.
            endY: The ending scalar value.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    @overload
    def move_y(self, options: Node2dScalarCommandOptions) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    def move_y(self, *args: object, **kwargs: object) -> None:
        """Append a vertical move command to the 2d node.

        Returns:
            Append a vertical move command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("move_y: unsupported arguments")
        Node2dAPI(self._configuration).move_y(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def move_y_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
        """
        ...

    @overload
    def move_y_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
        """
        ...

    def move_y_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).move_y_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def orientation(self, time: float, orientation: Vector4) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            orientation: The starting orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, startTime: float, endTime: float, startOrientation: Vector4, endOrientation: Vector4) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startOrientation: The starting orientation quaternion.
            endOrientation: The ending orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startOrientation: Vector4, endOrientation: Vector4) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startOrientation: The starting orientation quaternion.
            endOrientation: The ending orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startOrientation: Vector4, endOrientation: Vector4, *, lockedAxes: Optional[List[ChannelAxis]] = None) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startOrientation: The starting orientation quaternion.
            endOrientation: The ending orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, options: Node2dOrientationOptions) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            options: An orientation command request for a 2D node using quaternion interpolation.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    def orientation(self, *args: object, **kwargs: object) -> None:
        """Append a quaternion orientation command to the 2d node.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dOrientationOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dOrientationOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dOrientationOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dOrientationOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif len(args) == 5:
            options = Node2dOrientationOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dOrientationOptions(**kwargs)
        else:
            raise TypeError("orientation: unsupported arguments")
        Node2dAPI(self._configuration).orientation(Node2dOrientationRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def orientation_at(self, time: float) -> Vector4:
        """Sample the 2d node's orientation quaternion at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d node's orientation quaternion at a time.
        """
        ...

    @overload
    def orientation_at(self, options: Object2dTimeOptions) -> Vector4:
        """Sample the 2d node's orientation quaternion at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2d node's orientation quaternion at a time.
        """
        ...

    def orientation_at(self, *args: object, **kwargs: object) -> Vector4:
        """Sample the 2d node's orientation quaternion at a time.

        Returns:
            Sample the 2d node's orientation quaternion at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).orientation_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def orientation_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
        """
        ...

    @overload
    def orientation_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
        """
        ...

    def orientation_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).orientation_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def parameter(self, time: float, parameter: ParameterType) -> None:
        """Append a parameter command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    @overload
    def parameter(self, startTime: float, endTime: float, parameter: ParameterType) -> None:
        """Append a parameter command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    @overload
    def parameter(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, parameter: ParameterType) -> None:
        """Append a parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    @overload
    def parameter(self, options: Node2dParameterCommandOptions) -> None:
        """Append a parameter command to the 2d node.

        Args:
            options: A parameter command request for a 2D node.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    def parameter(self, *args: object, **kwargs: object) -> None:
        """Append a parameter command to the 2d node.

        Returns:
            Append a parameter command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dParameterCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dParameterCommandOptions(startTime=args[0], endTime=args[0], parameter=args[1])
        elif len(args) == 3:
            options = Node2dParameterCommandOptions(startTime=args[0], endTime=args[1], parameter=args[2])
        elif len(args) == 4:
            options = Node2dParameterCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], parameter=args[3])
        elif not args:
            options = Node2dParameterCommandOptions(**kwargs)
        else:
            raise TypeError("parameter: unsupported arguments")
        Node2dAPI(self._configuration).parameter(Node2dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def parameter_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
        """
        ...

    @overload
    def parameter_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
        """
        ...

    def parameter_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).parameter_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def rotate(self, time: float, rotation: float) -> None:
        """Append a rotation command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            rotation: The starting scalar value.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    @overload
    def rotate(self, startTime: float, endTime: float, startRotation: float, endRotation: float) -> None:
        """Append a rotation command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotation: The starting scalar value.
            endRotation: The ending scalar value.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    @overload
    def rotate(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startRotation: float, endRotation: float) -> None:
        """Append a rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotation: The starting scalar value.
            endRotation: The ending scalar value.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    @overload
    def rotate(self, options: Node2dScalarCommandOptions) -> None:
        """Append a rotation command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    def rotate(self, *args: object, **kwargs: object) -> None:
        """Append a rotation command to the 2d node.

        Returns:
            Append a rotation command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("rotate: unsupported arguments")
        Node2dAPI(self._configuration).rotate(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def rotate_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
        """
        ...

    @overload
    def rotate_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
        """
        ...

    def rotate_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).rotate_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def rotate_x(self, time: float, rotationX: float) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            rotationX: The starting scalar value.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_x(self, startTime: float, endTime: float, startRotationX: float, endRotationX: float) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationX: The starting scalar value.
            endRotationX: The ending scalar value.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_x(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startRotationX: float, endRotationX: float) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationX: The starting scalar value.
            endRotationX: The ending scalar value.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_x(self, options: Node2dScalarCommandOptions) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    def rotate_x(self, *args: object, **kwargs: object) -> None:
        """Append an X-axis rotation command to the 2d node.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("rotate_x: unsupported arguments")
        Node2dAPI(self._configuration).rotate_x(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def rotate_x_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
        """
        ...

    @overload
    def rotate_x_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
        """
        ...

    def rotate_x_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).rotate_x_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def rotate_y(self, time: float, rotationY: float) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            rotationY: The starting scalar value.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_y(self, startTime: float, endTime: float, startRotationY: float, endRotationY: float) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationY: The starting scalar value.
            endRotationY: The ending scalar value.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_y(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startRotationY: float, endRotationY: float) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startRotationY: The starting scalar value.
            endRotationY: The ending scalar value.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_y(self, options: Node2dScalarCommandOptions) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    def rotate_y(self, *args: object, **kwargs: object) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("rotate_y: unsupported arguments")
        Node2dAPI(self._configuration).rotate_y(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def rotate_y_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
        """
        ...

    @overload
    def rotate_y_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
        """
        ...

    def rotate_y_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).rotate_y_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def scale(self, time: float, scale: float) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            scale: The starting scalar value.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    @overload
    def scale(self, startTime: float, endTime: float, startScale: float, endScale: float) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScale: The starting scalar value.
            endScale: The ending scalar value.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    @overload
    def scale(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScale: float, endScale: float) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScale: The starting scalar value.
            endScale: The ending scalar value.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    @overload
    def scale(self, options: Node2dScalarCommandOptions) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> None:
        """Append a uniform scale command to the 2d node.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("scale: unsupported arguments")
        Node2dAPI(self._configuration).scale(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def scale_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
        """
        ...

    @overload
    def scale_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
        """
        ...

    def scale_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).scale_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def scale_vec(self, time: float, scale: Vector2) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            scale: The starting vector value.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_vec(self, startTime: float, endTime: float, startScale: Vector2, endScale: Vector2) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScale: The starting vector value.
            endScale: The ending vector value.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_vec(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScale: Vector2, endScale: Vector2) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScale: The starting vector value.
            endScale: The ending vector value.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_vec(self, options: Node2dVectorCommandOptions) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            options: A vector command request for a 2D node.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    def scale_vec(self, *args: object, **kwargs: object) -> None:
        """Append a per-axis scale command to the 2d node.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dVectorCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dVectorCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dVectorCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dVectorCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dVectorCommandOptions(**kwargs)
        else:
            raise TypeError("scale_vec: unsupported arguments")
        Node2dAPI(self._configuration).scale_vec(Node2dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def scale_vec_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
        """
        ...

    @overload
    def scale_vec_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
        """
        ...

    def scale_vec_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).scale_vec_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def scale_x(self, time: float, scaleX: float) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            scaleX: The starting scalar value.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_x(self, startTime: float, endTime: float, startScaleX: float, endScaleX: float) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleX: The starting scalar value.
            endScaleX: The ending scalar value.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_x(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScaleX: float, endScaleX: float) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleX: The starting scalar value.
            endScaleX: The ending scalar value.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_x(self, options: Node2dScalarCommandOptions) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    def scale_x(self, *args: object, **kwargs: object) -> None:
        """Append an X-axis scale command to the 2d node.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("scale_x: unsupported arguments")
        Node2dAPI(self._configuration).scale_x(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def scale_x_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
        """
        ...

    @overload
    def scale_x_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
        """
        ...

    def scale_x_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).scale_x_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def scale_y(self, time: float, scaleY: float) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            time: The command start time in milliseconds.
            scaleY: The starting scalar value.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_y(self, startTime: float, endTime: float, startScaleY: float, endScaleY: float) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleY: The starting scalar value.
            endScaleY: The ending scalar value.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_y(self, easing: Union[OsbEasing, CubicBezierEasing, Easing], startTime: float, endTime: float, startScaleY: float, endScaleY: float) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            startScaleY: The starting scalar value.
            endScaleY: The ending scalar value.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_y(self, options: Node2dScalarCommandOptions) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            options: A scalar command request for a 2D node.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    def scale_y(self, *args: object, **kwargs: object) -> None:
        """Append a Y-axis scale command to the 2d node.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        if len(args) == 1 and isinstance(args[0], Node2dScalarCommandOptions):
            options = args[0]
        elif len(args) == 2:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[0], start=args[1], end=args[1])
        elif len(args) == 4:
            options = Node2dScalarCommandOptions(startTime=args[0], endTime=args[1], start=args[2], end=args[3])
        elif len(args) == 5:
            options = Node2dScalarCommandOptions(easing=args[0], startTime=args[1], endTime=args[2], start=args[3], end=args[4])
        elif not args:
            options = Node2dScalarCommandOptions(**kwargs)
        else:
            raise TypeError("scale_y: unsupported arguments")
        Node2dAPI(self._configuration).scale_y(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def scale_y_easing_at(self, time: float) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
        """
        ...

    @overload
    def scale_y_easing_at(self, options: Object2dTimeOptions) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
        """
        ...

    def scale_y_easing_at(self, *args: object, **kwargs: object) -> float:
        """Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.

        Returns:
            Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).scale_y_easing_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def set_name(self) -> None:
        """Set the 2d node's display name.

        Returns:
            Set the 2d node's display name.
        """
        ...

    @overload
    def set_name(self, name: Optional[str]) -> None:
        """Set the 2d node's display name.

        Args:
            name: The new display name.

        Returns:
            Set the 2d node's display name.
        """
        ...

    @overload
    def set_name(self, options: Node2dNameOptions) -> None:
        """Set the 2d node's display name.

        Args:
            options: A node name update request.

        Returns:
            Set the 2d node's display name.
        """
        ...

    def set_name(self, *args: object, **kwargs: object) -> None:
        """Set the 2d node's display name.

        Returns:
            Set the 2d node's display name.
        """
        options = args[0] if args and isinstance(args[0], Node2dNameOptions) else Node2dNameOptions(*args, **kwargs)
        Node2dAPI(self._configuration).set_name(Node2dNameRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def start_loop_group(self) -> None:
        """Start a loop command group on the 2d node.

        Returns:
            Start a loop command group on the 2d node.
        """
        ...

    @overload
    def start_loop_group(self, count: Optional[float]) -> None:
        """Start a loop command group on the 2d node.

        Args:
            count: The number of iterations.

        Returns:
            Start a loop command group on the 2d node.
        """
        ...

    @overload
    def start_loop_group(self, count: Optional[float], *, startTime: Optional[float] = None) -> None:
        """Start a loop command group on the 2d node.

        Args:
            count: The number of iterations.

        Returns:
            Start a loop command group on the 2d node.
        """
        ...

    @overload
    def start_loop_group(self, options: Node2dLoopOptions) -> None:
        """Start a loop command group on the 2d node.

        Args:
            options: A node loop-group start request.

        Returns:
            Start a loop command group on the 2d node.
        """
        ...

    def start_loop_group(self, *args: object, **kwargs: object) -> None:
        """Start a loop command group on the 2d node.

        Returns:
            Start a loop command group on the 2d node.
        """
        options = args[0] if args and isinstance(args[0], Node2dLoopOptions) else Node2dLoopOptions(*args, **kwargs)
        Node2dAPI(self._configuration).start_loop_group(Node2dLoopRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def start_trigger_group(self) -> None:
        """Start a trigger command group on the 2d node.

        Returns:
            Start a trigger command group on the 2d node.
        """
        ...

    @overload
    def start_trigger_group(self, endTime: Optional[float]) -> None:
        """Start a trigger command group on the 2d node.

        Args:
            endTime: The trigger end time in milliseconds.

        Returns:
            Start a trigger command group on the 2d node.
        """
        ...

    @overload
    def start_trigger_group(self, endTime: Optional[float], *, group: Optional[int] = None, name: Optional[str] = None, startTime: Optional[float] = None) -> None:
        """Start a trigger command group on the 2d node.

        Args:
            endTime: The trigger end time in milliseconds.

        Returns:
            Start a trigger command group on the 2d node.
        """
        ...

    @overload
    def start_trigger_group(self, options: Node2dTriggerOptions) -> None:
        """Start a trigger command group on the 2d node.

        Args:
            options: A node trigger-group start request.

        Returns:
            Start a trigger command group on the 2d node.
        """
        ...

    def start_trigger_group(self, *args: object, **kwargs: object) -> None:
        """Start a trigger command group on the 2d node.

        Returns:
            Start a trigger command group on the 2d node.
        """
        options = args[0] if args and isinstance(args[0], Node2dTriggerOptions) else Node2dTriggerOptions(*args, **kwargs)
        Node2dAPI(self._configuration).start_trigger_group(Node2dTriggerRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def state_at(self, time: float) -> Node2dState:
        """Sample the 2d node's transform and object state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d node's transform and object state at a time.
        """
        ...

    @overload
    def state_at(self, options: Object2dStateOptions) -> Node2dState:
        """Sample the 2d node's transform and object state at a time.

        Args:
            options: A request to sample a 2D node.

        Returns:
            Sample the 2d node's transform and object state at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Node2dState:
        """Sample the 2d node's transform and object state at a time.

        Returns:
            Sample the 2d node's transform and object state at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dStateOptions) else Object2dStateOptions(*args, **kwargs)
        return Node2dAPI(self._configuration).state_at(Object2dStateRequest(**to_kwargs(options), node=self._bind_value(Node2dModel, self._value)))
