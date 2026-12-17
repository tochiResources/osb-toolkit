from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.node2d_api import Node2dAPI
from osbtk.client._base.runtime.storyboard.object2d import Object2d as Object2dBase
from osbtk.models.core.box2 import Box2
from osbtk.models.keyframe.channel_axis import ChannelAxis
from osbtk.models.command.command_value import CommandValue
from osbtk.models.easing.easing_value import EasingValue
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
from osbtk.client.options import Node2dBoundsOptions, Node2dClearOptions, Node2dCommandOptions, Node2dConfigureOptions, Node2dLoopOptions, Node2dNameOptions, Node2dOrientationOptions, Node2dParameterCommandOptions, Node2dScalarCommandOptions, Node2dTriggerOptions, Node2dVectorCommandOptions, Object2dStateOptions, Object2dTimeOptions, normalize_command_easing, normalize_command_kind, normalize_command_value, to_kwargs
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
    def additive(self) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType]) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float]) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float], end: Optional[float]) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.
            end: The ending scalar amount.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        ...

    @overload
    def additive(self, options: Node2dParameterCommandOptions) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Args:
            options: A parameter command request for a 2D node.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        ...

    def additive(self, *args: object, **kwargs: object) -> None:
        """Append an additive-blend parameter command to the 2d node.

        Returns:
            Append an additive-blend parameter command to the 2d node.
        """
        options = args[0] if args and isinstance(args[0], Node2dParameterCommandOptions) else Node2dParameterCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).additive(Node2dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def anchor(self) -> None:
        """Append an anchor command to the 2d node.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    @overload
    def anchor(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append an anchor command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    @overload
    def anchor(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append an anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    @overload
    def anchor(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append an anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    @overload
    def anchor(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector2]) -> None:
        """Append an anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting vector value.

        Returns:
            Append an anchor command to the 2d node.
        """
        ...

    @overload
    def anchor(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector2], end: Optional[Vector2]) -> None:
        """Append an anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting vector value.
            end: The ending vector value.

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
        options = args[0] if args and isinstance(args[0], Node2dVectorCommandOptions) else Node2dVectorCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).anchor(Node2dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def anchor_x(self) -> None:
        """Append an X-axis anchor command to the 2d node.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append an X-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append an X-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).anchor_x(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def anchor_y(self) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Y-axis anchor command to the 2d node.
        """
        ...

    @overload
    def anchor_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append a Y-axis anchor command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).anchor_y(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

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
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float]) -> bool:
        """Remove all commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.

        Returns:
            Remove all commands from the 2d node.
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], kind: Optional[StoryboardCommandKind]) -> bool:
        """Remove all commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.
            kind: The optional command kind to clear.

        Returns:
            Remove all commands from the 2d node.
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], kind: Optional[StoryboardCommandKind], toTime: Optional[float]) -> bool:
        """Remove all commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.
            kind: The optional command kind to clear.
            toTime: The range end in milliseconds.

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
    def clear_commands(self, cleanCut: Optional[bool], fromTime: Optional[float]) -> bool:
        """Clear matching commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.

        Returns:
            Clear matching commands from the 2d node.
        """
        ...

    @overload
    def clear_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], kind: Optional[StoryboardCommandKind]) -> bool:
        """Clear matching commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.
            kind: The optional command kind to clear.

        Returns:
            Clear matching commands from the 2d node.
        """
        ...

    @overload
    def clear_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], kind: Optional[StoryboardCommandKind], toTime: Optional[float]) -> bool:
        """Clear matching commands from the 2d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.
            kind: The optional command kind to clear.
            toTime: The range end in milliseconds.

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
    def command(self) -> None:
        """Append a transform command to the 2d node.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a transform command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a transform command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a transform command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[CommandValue]) -> None:
        """Append a transform command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The command's start value payload.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[CommandValue], end: Optional[CommandValue]) -> None:
        """Append a transform command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The command's start value payload.
            end: The command's end value payload.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[CommandValue], end: Optional[CommandValue], parameter: Optional[ParameterType]) -> None:
        """Append a transform command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The command's start value payload.
            end: The command's end value payload.
            parameter: The parameter kind for a parameter command.

        Returns:
            Append a transform command to the 2d node.
        """
        ...

    @overload
    def command(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[CommandValue], end: Optional[CommandValue], parameter: Optional[ParameterType], kind: Optional[StoryboardCommandKind]) -> None:
        """Append a transform command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The command's start value payload.
            end: The command's end value payload.
            parameter: The parameter kind for a parameter command.
            kind: The command kind.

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
        options = args[0] if args and isinstance(args[0], Node2dCommandOptions) else Node2dCommandOptions(*args, **kwargs)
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
        """Configure the 2d node's state and flags and return its information.

        Returns:
            Configure the 2d node's state and flags and return its information.
        """
        return Node2dAPI(self._configuration).configure(Node2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    def end_group(self) -> None:
        """Close the most recent loop or trigger command group on the 2d node.

        Returns:
            Close the most recent loop or trigger command group on the 2d node.
        """
        Node2dAPI(self._configuration).end_group(Node2dRequest(object=self._bind_value(Object2d, self._value)))

    @overload
    def flip_h(self) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_h(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_h(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_h(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_h(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType]) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_h(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float]) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_h(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float], end: Optional[float]) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.
            end: The ending scalar amount.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_h(self, options: Node2dParameterCommandOptions) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Args:
            options: A parameter command request for a 2D node.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        ...

    def flip_h(self, *args: object, **kwargs: object) -> None:
        """Append a horizontal-flip parameter command to the 2d node.

        Returns:
            Append a horizontal-flip parameter command to the 2d node.
        """
        options = args[0] if args and isinstance(args[0], Node2dParameterCommandOptions) else Node2dParameterCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).flip_h(Node2dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def flip_v(self) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_v(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_v(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_v(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_v(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType]) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_v(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float]) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_v(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float], end: Optional[float]) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.
            end: The ending scalar amount.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        ...

    @overload
    def flip_v(self, options: Node2dParameterCommandOptions) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Args:
            options: A parameter command request for a 2D node.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        ...

    def flip_v(self, *args: object, **kwargs: object) -> None:
        """Append a vertical-flip parameter command to the 2d node.

        Returns:
            Append a vertical-flip parameter command to the 2d node.
        """
        options = args[0] if args and isinstance(args[0], Node2dParameterCommandOptions) else Node2dParameterCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).flip_v(Node2dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def in_screen_bounds(self, size: Vector3, time: float) -> bool:
        """Check whether the 2d node's sampled bounds intersect the screen.

        Args:
            size: The sprite size including depth.
            time: The sample time in milliseconds.

        Returns:
            Check whether the 2d node's sampled bounds intersect the screen.
        """
        ...

    @overload
    def in_screen_bounds(self, size: Vector3, time: float, bounds: Optional[Box2]) -> bool:
        """Check whether the 2d node's sampled bounds intersect the screen.

        Args:
            size: The sprite size including depth.
            time: The sample time in milliseconds.
            bounds: A custom bounds rectangle.

        Returns:
            Check whether the 2d node's sampled bounds intersect the screen.
        """
        ...

    @overload
    def in_screen_bounds(self, size: Vector3, time: float, bounds: Optional[Box2], originOffset: Optional[Vector2]) -> bool:
        """Check whether the 2d node's sampled bounds intersect the screen.

        Args:
            size: The sprite size including depth.
            time: The sample time in milliseconds.
            bounds: A custom bounds rectangle.
            originOffset: An additional origin offset.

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
    def move(self) -> None:
        """Append a move command to the 2d node.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    @overload
    def move(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a move command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    @overload
    def move(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    @overload
    def move(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    @overload
    def move(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector2]) -> None:
        """Append a move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting vector value.

        Returns:
            Append a move command to the 2d node.
        """
        ...

    @overload
    def move(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector2], end: Optional[Vector2]) -> None:
        """Append a move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting vector value.
            end: The ending vector value.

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
        options = args[0] if args and isinstance(args[0], Node2dVectorCommandOptions) else Node2dVectorCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).move(Node2dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def move_x(self) -> None:
        """Append a horizontal move command to the 2d node.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    @overload
    def move_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    @overload
    def move_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    @overload
    def move_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    @overload
    def move_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a horizontal move command to the 2d node.
        """
        ...

    @overload
    def move_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append a horizontal move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).move_x(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def move_y(self) -> None:
        """Append a vertical move command to the 2d node.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    @overload
    def move_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    @overload
    def move_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    @overload
    def move_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    @overload
    def move_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a vertical move command to the 2d node.
        """
        ...

    @overload
    def move_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append a vertical move command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).move_y(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def orientation(self) -> None:
        """Append a quaternion orientation command to the 2d node.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector4]) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector4], end: Optional[Vector4]) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting orientation quaternion.
            end: The ending orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 2d node.
        """
        ...

    @overload
    def orientation(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector4], end: Optional[Vector4], lockedAxes: Optional[List[ChannelAxis]]) -> None:
        """Append a quaternion orientation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting orientation quaternion.
            end: The ending orientation quaternion.
            lockedAxes: The axes locked during quaternion interpolation.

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
        options = args[0] if args and isinstance(args[0], Node2dOrientationOptions) else Node2dOrientationOptions(*args, **kwargs)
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
    def parameter(self) -> None:
        """Append a parameter command to the 2d node.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    @overload
    def parameter(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a parameter command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    @overload
    def parameter(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    @overload
    def parameter(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    @overload
    def parameter(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType]) -> None:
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
    def parameter(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float]) -> None:
        """Append a parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.

        Returns:
            Append a parameter command to the 2d node.
        """
        ...

    @overload
    def parameter(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float], end: Optional[float]) -> None:
        """Append a parameter command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.
            end: The ending scalar amount.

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
        options = args[0] if args and isinstance(args[0], Node2dParameterCommandOptions) else Node2dParameterCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).parameter(Node2dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def rotate(self) -> None:
        """Append a rotation command to the 2d node.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    @overload
    def rotate(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a rotation command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    @overload
    def rotate(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    @overload
    def rotate(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    @overload
    def rotate(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a rotation command to the 2d node.
        """
        ...

    @overload
    def rotate(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append a rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).rotate(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def rotate_x(self) -> None:
        """Append an X-axis rotation command to the 2d node.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append an X-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append an X-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).rotate_x(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def rotate_y(self) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Y-axis rotation command to the 2d node.
        """
        ...

    @overload
    def rotate_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append a Y-axis rotation command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).rotate_y(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def scale(self) -> None:
        """Append a uniform scale command to the 2d node.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    @overload
    def scale(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    @overload
    def scale(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    @overload
    def scale(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    @overload
    def scale(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a uniform scale command to the 2d node.
        """
        ...

    @overload
    def scale(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append a uniform scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).scale(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def scale_vec(self) -> None:
        """Append a per-axis scale command to the 2d node.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_vec(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_vec(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_vec(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_vec(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector2]) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting vector value.

        Returns:
            Append a per-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_vec(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[Vector2], end: Optional[Vector2]) -> None:
        """Append a per-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting vector value.
            end: The ending vector value.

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
        options = args[0] if args and isinstance(args[0], Node2dVectorCommandOptions) else Node2dVectorCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).scale_vec(Node2dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def scale_x(self) -> None:
        """Append an X-axis scale command to the 2d node.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append an X-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_x(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append an X-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).scale_x(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def scale_y(self) -> None:
        """Append a Y-axis scale command to the 2d node.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            easing: The easing function.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Y-axis scale command to the 2d node.
        """
        ...

    @overload
    def scale_y(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], start: Optional[float], end: Optional[float]) -> None:
        """Append a Y-axis scale command to the 2d node.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            end: The ending scalar value.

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
        options = args[0] if args and isinstance(args[0], Node2dScalarCommandOptions) else Node2dScalarCommandOptions(*args, **kwargs)
        Node2dAPI(self._configuration).scale_y(Node2dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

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
    def start_loop_group(self, count: Optional[float], startTime: Optional[float]) -> None:
        """Start a loop command group on the 2d node.

        Args:
            count: The number of iterations.
            startTime: The loop start time in milliseconds.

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
    def start_trigger_group(self, endTime: Optional[float], group: Optional[int]) -> None:
        """Start a trigger command group on the 2d node.

        Args:
            endTime: The trigger end time in milliseconds.
            group: The trigger group index.

        Returns:
            Start a trigger command group on the 2d node.
        """
        ...

    @overload
    def start_trigger_group(self, endTime: Optional[float], group: Optional[int], name: Optional[str]) -> None:
        """Start a trigger command group on the 2d node.

        Args:
            endTime: The trigger end time in milliseconds.
            group: The trigger group index.
            name: The trigger name.

        Returns:
            Start a trigger command group on the 2d node.
        """
        ...

    @overload
    def start_trigger_group(self, endTime: Optional[float], group: Optional[int], name: Optional[str], startTime: Optional[float]) -> None:
        """Start a trigger command group on the 2d node.

        Args:
            endTime: The trigger end time in milliseconds.
            group: The trigger group index.
            name: The trigger name.
            startTime: The trigger start time in milliseconds.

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
