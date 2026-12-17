from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.node3d_api import Node3dAPI
from osbtk.client._base.runtime.storyboard.object3d import Object3d as Object3dBase
from osbtk.models.core.box2 import Box2
from osbtk.models.keyframe.channel_axis import ChannelAxis
from osbtk.models.color.color4 import Color4
from osbtk.models.command.command_value import CommandValue
from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing
from osbtk.models.easing.easing import Easing
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.storyboard.node3d import Node3d as Node3dModel
from osbtk.models.api.storyboard.node3d_bounds_request import Node3dBoundsRequest
from osbtk.models.api.storyboard.node3d_clear_request import Node3dClearRequest
from osbtk.models.api.storyboard.node3d_command_request import Node3dCommandRequest
from osbtk.models.storyboard.node3d_info import Node3dInfo
from osbtk.models.api.storyboard.node3d_loop_request import Node3dLoopRequest
from osbtk.models.api.storyboard.node3d_name_request import Node3dNameRequest
from osbtk.models.api.storyboard.node3d_orientation_request import Node3dOrientationRequest
from osbtk.models.api.storyboard.node3d_parameter_command_request import Node3dParameterCommandRequest
from osbtk.models.api.storyboard.node3d_request import Node3dRequest
from osbtk.models.api.storyboard.node3d_scalar_command_request import Node3dScalarCommandRequest
from osbtk.models.storyboard.node3d_state import Node3dState
from osbtk.models.api.storyboard.node3d_trigger_request import Node3dTriggerRequest
from osbtk.models.api.storyboard.node3d_vector_command_request import Node3dVectorCommandRequest
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.api.storyboard.object3d_configure_request import Object3dConfigureRequest
from osbtk.models.api.storyboard.object3d_request import Object3dRequest
from osbtk.models.api.storyboard.object3d_state_request import Object3dStateRequest
from osbtk.models.api.storyboard.object3d_time_request import Object3dTimeRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.command.parameter_type import ParameterType
from osbtk.models.storyboard.sprite_command_stats import SpriteCommandStats
from osbtk.models.api.storyboard.sprite_commands_result import SpriteCommandsResult
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.core.vector2 import Vector2
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.api_client import ApiClient
from osbtk.client.options import Node3dBoundsOptions, Node3dClearOptions, Node3dCommandOptions, Node3dLoopOptions, Node3dNameOptions, Node3dOrientationOptions, Node3dParameterCommandOptions, Node3dScalarCommandOptions, Node3dTriggerOptions, Node3dVectorCommandOptions, Object3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions, normalize_command_easing, normalize_command_kind, normalize_command_value, to_kwargs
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
    def additive(self) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    @overload
    def additive(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    @overload
    def additive(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    @overload
    def additive(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    @overload
    def additive(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    @overload
    def additive(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType]) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    @overload
    def additive(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float]) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    @overload
    def additive(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float], startTime: Optional[float]) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.
            startTime: The command start time in milliseconds.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    @overload
    def additive(self, options: Node3dParameterCommandOptions) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Args:
            options: A parameter command request for a 3D node.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        ...

    def additive(self, *args: object, **kwargs: object) -> None:
        """Append an additive-blend parameter command to the 3d node.

        Returns:
            Append an additive-blend parameter command to the 3d node.
        """
        options = args[0] if args and isinstance(args[0], Node3dParameterCommandOptions) else Node3dParameterCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).additive(Node3dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def anchor(self) -> None:
        """Append an anchor command to the 3d node.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append an anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append an anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3]) -> None:
        """Append an anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float]) -> None:
        """Append an anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float], start: Optional[Vector3]) -> None:
        """Append an anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.
            start: The starting vector value.

        Returns:
            Append an anchor command to the 3d node.
        """
        ...

    @overload
    def anchor(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float], start: Optional[Vector3], startTime: Optional[float]) -> None:
        """Append an anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.
            start: The starting vector value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dVectorCommandOptions) else Node3dVectorCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).anchor(Node3dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def anchor_x(self) -> None:
        """Append an X-axis anchor command to the 3d node.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append an X-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append an X-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).anchor_x(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def anchor_y(self) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Y-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a Y-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).anchor_y(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def anchor_z(self) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Z-axis anchor command to the 3d node.
        """
        ...

    @overload
    def anchor_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a Z-axis anchor command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).anchor_z(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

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
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float]) -> bool:
        """Remove all commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.

        Returns:
            Remove all commands from the 3d node.
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], kind: Optional[StoryboardCommandKind]) -> bool:
        """Remove all commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.
            kind: The optional command kind to clear.

        Returns:
            Remove all commands from the 3d node.
        """
        ...

    @overload
    def clear_all_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], kind: Optional[StoryboardCommandKind], toTime: Optional[float]) -> bool:
        """Remove all commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.
            kind: The optional command kind to clear.
            toTime: The range end in milliseconds.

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
    def clear_commands(self, cleanCut: Optional[bool], fromTime: Optional[float]) -> bool:
        """Clear matching commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.

        Returns:
            Clear matching commands from the 3d node.
        """
        ...

    @overload
    def clear_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], kind: Optional[StoryboardCommandKind]) -> bool:
        """Clear matching commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.
            kind: The optional command kind to clear.

        Returns:
            Clear matching commands from the 3d node.
        """
        ...

    @overload
    def clear_commands(self, cleanCut: Optional[bool], fromTime: Optional[float], kind: Optional[StoryboardCommandKind], toTime: Optional[float]) -> bool:
        """Clear matching commands from the 3d node.

        Args:
            cleanCut: Whether overlapping commands are trimmed.
            fromTime: The range start in milliseconds.
            kind: The optional command kind to clear.
            toTime: The range end in milliseconds.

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
    def command(self) -> None:
        """Append a transform command to the 3d node.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a transform command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a transform command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[CommandValue]) -> None:
        """Append a transform command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The command's end value payload.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[CommandValue], endTime: Optional[float]) -> None:
        """Append a transform command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The command's end value payload.
            endTime: The command end time in milliseconds.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[CommandValue], endTime: Optional[float], kind: Optional[StoryboardCommandKind]) -> None:
        """Append a transform command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The command's end value payload.
            endTime: The command end time in milliseconds.
            kind: The command kind.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[CommandValue], endTime: Optional[float], kind: Optional[StoryboardCommandKind], parameter: Optional[ParameterType]) -> None:
        """Append a transform command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The command's end value payload.
            endTime: The command end time in milliseconds.
            kind: The command kind.
            parameter: The parameter kind for a parameter command.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[CommandValue], endTime: Optional[float], kind: Optional[StoryboardCommandKind], parameter: Optional[ParameterType], start: Optional[CommandValue]) -> None:
        """Append a transform command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The command's end value payload.
            endTime: The command end time in milliseconds.
            kind: The command kind.
            parameter: The parameter kind for a parameter command.
            start: The command's start value payload.

        Returns:
            Append a transform command to the 3d node.
        """
        ...

    @overload
    def command(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[CommandValue], endTime: Optional[float], kind: Optional[StoryboardCommandKind], parameter: Optional[ParameterType], start: Optional[CommandValue], startTime: Optional[float]) -> None:
        """Append a transform command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The command's end value payload.
            endTime: The command end time in milliseconds.
            kind: The command kind.
            parameter: The parameter kind for a parameter command.
            start: The command's start value payload.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dCommandOptions) else Node3dCommandOptions(*args, **kwargs)
        options.kind = normalize_command_kind(options.kind)
        options.start = normalize_command_value(options.start)
        options.end = normalize_command_value(options.end)
        options.easing, options.cubicBezier = normalize_command_easing(options.easing, options.cubicBezier)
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

    def configure(self, options: Object3dConfigureOptions) -> Node3dInfo:
        """Configure the 3d node's state and flags and return its information.

        Returns:
            Configure the 3d node's state and flags and return its information.
        """
        return Node3dAPI(self._configuration).configure(Object3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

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
    def flip_h(self) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_h(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_h(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_h(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_h(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_h(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType]) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_h(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float]) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_h(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.
            startTime: The command start time in milliseconds.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_h(self, options: Node3dParameterCommandOptions) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Args:
            options: A parameter command request for a 3D node.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        ...

    def flip_h(self, *args: object, **kwargs: object) -> None:
        """Append a horizontal-flip parameter command to the 3d node.

        Returns:
            Append a horizontal-flip parameter command to the 3d node.
        """
        options = args[0] if args and isinstance(args[0], Node3dParameterCommandOptions) else Node3dParameterCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).flip_h(Node3dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def flip_v(self) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_v(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_v(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_v(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_v(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_v(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType]) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_v(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float]) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_v(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.
            startTime: The command start time in milliseconds.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    @overload
    def flip_v(self, options: Node3dParameterCommandOptions) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Args:
            options: A parameter command request for a 3D node.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        ...

    def flip_v(self, *args: object, **kwargs: object) -> None:
        """Append a vertical-flip parameter command to the 3d node.

        Returns:
            Append a vertical-flip parameter command to the 3d node.
        """
        options = args[0] if args and isinstance(args[0], Node3dParameterCommandOptions) else Node3dParameterCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).flip_v(Node3dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def in_screen_bounds(self, size: Vector3, time: float) -> bool:
        """Check whether the 3d node's sampled bounds intersect the screen.

        Args:
            size: The sprite size including depth.
            time: The sample time in milliseconds.

        Returns:
            Check whether the 3d node's sampled bounds intersect the screen.
        """
        ...

    @overload
    def in_screen_bounds(self, size: Vector3, time: float, bounds: Optional[Box2]) -> bool:
        """Check whether the 3d node's sampled bounds intersect the screen.

        Args:
            size: The sprite size including depth.
            time: The sample time in milliseconds.
            bounds: A custom bounds rectangle.

        Returns:
            Check whether the 3d node's sampled bounds intersect the screen.
        """
        ...

    @overload
    def in_screen_bounds(self, size: Vector3, time: float, bounds: Optional[Box2], originOffset: Optional[Vector2]) -> bool:
        """Check whether the 3d node's sampled bounds intersect the screen.

        Args:
            size: The sprite size including depth.
            time: The sample time in milliseconds.
            bounds: A custom bounds rectangle.
            originOffset: An additional origin offset.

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
    def move(self) -> None:
        """Append a move command to the 3d node.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3]) -> None:
        """Append a move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float]) -> None:
        """Append a move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float], start: Optional[Vector3]) -> None:
        """Append a move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.
            start: The starting vector value.

        Returns:
            Append a move command to the 3d node.
        """
        ...

    @overload
    def move(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float], start: Optional[Vector3], startTime: Optional[float]) -> None:
        """Append a move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.
            start: The starting vector value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dVectorCommandOptions) else Node3dVectorCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).move(Node3dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def move_x(self) -> None:
        """Append a horizontal move command to the 3d node.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a horizontal move command to the 3d node.
        """
        ...

    @overload
    def move_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a horizontal move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).move_x(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def move_y(self) -> None:
        """Append a vertical move command to the 3d node.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a vertical move command to the 3d node.
        """
        ...

    @overload
    def move_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a vertical move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).move_y(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def move_z(self) -> None:
        """Append a Z-axis move command to the 3d node.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Z-axis move command to the 3d node.
        """
        ...

    @overload
    def move_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a Z-axis move command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).move_z(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def orientation(self) -> None:
        """Append a quaternion orientation command to the 3d node.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector4]) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector4], endTime: Optional[float]) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending orientation quaternion.
            endTime: The command end time in milliseconds.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector4], endTime: Optional[float], lockedAxes: Optional[List[ChannelAxis]]) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending orientation quaternion.
            endTime: The command end time in milliseconds.
            lockedAxes: The axes locked during quaternion interpolation.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector4], endTime: Optional[float], lockedAxes: Optional[List[ChannelAxis]], start: Optional[Vector4]) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending orientation quaternion.
            endTime: The command end time in milliseconds.
            lockedAxes: The axes locked during quaternion interpolation.
            start: The starting orientation quaternion.

        Returns:
            Append a quaternion orientation command to the 3d node.
        """
        ...

    @overload
    def orientation(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector4], endTime: Optional[float], lockedAxes: Optional[List[ChannelAxis]], start: Optional[Vector4], startTime: Optional[float]) -> None:
        """Append a quaternion orientation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending orientation quaternion.
            endTime: The command end time in milliseconds.
            lockedAxes: The axes locked during quaternion interpolation.
            start: The starting orientation quaternion.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dOrientationOptions) else Node3dOrientationOptions(*args, **kwargs)
        Node3dAPI(self._configuration).orientation(Node3dOrientationRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def parameter(self) -> None:
        """Append a parameter command to the 3d node.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType]) -> None:
        """Append a parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float]) -> None:
        """Append a parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.

        Returns:
            Append a parameter command to the 3d node.
        """
        ...

    @overload
    def parameter(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], parameter: Optional[ParameterType], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a parameter command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar amount.
            endTime: The command end time in milliseconds.
            parameter: The parameter kind.
            start: The starting scalar amount.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dParameterCommandOptions) else Node3dParameterCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).parameter(Node3dParameterCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotate(self) -> None:
        """Append a rotation command to the 3d node.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a rotation command to the 3d node.
        """
        ...

    @overload
    def rotate(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).rotate(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotate_x(self) -> None:
        """Append an X-axis rotation command to the 3d node.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append an X-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append an X-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).rotate_x(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotate_y(self) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Y-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a Y-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).rotate_y(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotate_z(self) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Z-axis rotation command to the 3d node.
        """
        ...

    @overload
    def rotate_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a Z-axis rotation command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).rotate_z(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def rotation_x_at(self, time: float) -> float:
        """Sample the 3d node's X rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's X rotation at a time.
        """
        ...

    @overload
    def rotation_x_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 3d node's X rotation at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d node's X rotation at a time.
        """
        ...

    def rotation_x_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d node's X rotation at a time.

        Returns:
            Sample the 3d node's X rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).rotation_x_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def rotation_y_at(self, time: float) -> float:
        """Sample the 3d node's Y rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's Y rotation at a time.
        """
        ...

    @overload
    def rotation_y_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 3d node's Y rotation at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d node's Y rotation at a time.
        """
        ...

    def rotation_y_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d node's Y rotation at a time.

        Returns:
            Sample the 3d node's Y rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).rotation_y_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def rotation_z_at(self, time: float) -> float:
        """Sample the 3d node's Z rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d node's Z rotation at a time.
        """
        ...

    @overload
    def rotation_z_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 3d node's Z rotation at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 3d node's Z rotation at a time.
        """
        ...

    def rotation_z_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d node's Z rotation at a time.

        Returns:
            Sample the 3d node's Z rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).rotation_z_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value))).value

    @overload
    def scale(self) -> None:
        """Append a uniform scale command to the 3d node.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a uniform scale command to the 3d node.
        """
        ...

    @overload
    def scale(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a uniform scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).scale(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_vec(self) -> None:
        """Append a per-axis scale command to the 3d node.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3]) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float]) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float], start: Optional[Vector3]) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.
            start: The starting vector value.

        Returns:
            Append a per-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_vec(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Vector3], endTime: Optional[float], start: Optional[Vector3], startTime: Optional[float]) -> None:
        """Append a per-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending vector value.
            endTime: The command end time in milliseconds.
            start: The starting vector value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dVectorCommandOptions) else Node3dVectorCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).scale_vec(Node3dVectorCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_x(self) -> None:
        """Append an X-axis scale command to the 3d node.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append an X-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_x(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append an X-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).scale_x(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_y(self) -> None:
        """Append a Y-axis scale command to the 3d node.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Y-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_y(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a Y-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).scale_y(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def scale_z(self) -> None:
        """Append a Z-axis scale command to the 3d node.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float]) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float]) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.

        Returns:
            Append a Z-axis scale command to the 3d node.
        """
        ...

    @overload
    def scale_z(self, cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[float], endTime: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Append a Z-axis scale command to the 3d node.

        Args:
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The ending scalar value.
            endTime: The command end time in milliseconds.
            start: The starting scalar value.
            startTime: The command start time in milliseconds.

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
        options = args[0] if args and isinstance(args[0], Node3dScalarCommandOptions) else Node3dScalarCommandOptions(*args, **kwargs)
        Node3dAPI(self._configuration).scale_z(Node3dScalarCommandRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def set_initial_state(self) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]], vertices: Optional[List[Vector3]]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.
            vertices: The mesh vertices.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]], vertices: Optional[List[Vector3]], zDepth: Optional[float]) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.
            vertices: The mesh vertices.
            zDepth: The painter's-algorithm depth.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, options: Object3dConfigureOptions) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Args:
            options: Update a 3D object's initial state and flags.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> Node3dInfo:
        """Update the 3d node's initial state and return its information.

        Returns:
            Update the 3d node's initial state and return its information.
        """
        options = args[0] if args and isinstance(args[0], Object3dConfigureOptions) else Object3dConfigureOptions(*args, **kwargs)
        return Node3dAPI(self._configuration).set_initial_state(Object3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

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
    def start_loop_group(self, count: Optional[float], startTime: Optional[float]) -> None:
        """Start a loop command group on the 3d node.

        Args:
            count: The number of iterations.
            startTime: The loop start time in milliseconds.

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
    def start_trigger_group(self, endTime: Optional[float], group: Optional[int]) -> None:
        """Start a trigger command group on the 3d node.

        Args:
            endTime: The trigger end time in milliseconds.
            group: The trigger group index.

        Returns:
            Start a trigger command group on the 3d node.
        """
        ...

    @overload
    def start_trigger_group(self, endTime: Optional[float], group: Optional[int], name: Optional[str]) -> None:
        """Start a trigger command group on the 3d node.

        Args:
            endTime: The trigger end time in milliseconds.
            group: The trigger group index.
            name: The trigger name.

        Returns:
            Start a trigger command group on the 3d node.
        """
        ...

    @overload
    def start_trigger_group(self, endTime: Optional[float], group: Optional[int], name: Optional[str], startTime: Optional[float]) -> None:
        """Start a trigger command group on the 3d node.

        Args:
            endTime: The trigger end time in milliseconds.
            group: The trigger group index.
            name: The trigger name.
            startTime: The trigger start time in milliseconds.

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
