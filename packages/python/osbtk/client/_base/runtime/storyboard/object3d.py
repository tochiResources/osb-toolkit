from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.object3d_api import Object3dAPI
from osbtk.models.color.color4 import Color4
from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing
from osbtk.models.easing.easing import Easing
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.storyboard.node3d_child import Node3dChild
from osbtk.models.storyboard.object3d import Object3d as Object3dModel
from osbtk.models.api.storyboard.object3d_add_child_request import Object3dAddChildRequest
from osbtk.models.api.storyboard.object3d_add_children_request import Object3dAddChildrenRequest
from osbtk.models.api.storyboard.object3d_color_request import Object3dColorRequest
from osbtk.models.api.storyboard.object3d_configure_request import Object3dConfigureRequest
from osbtk.models.api.storyboard.object3d_exclude_request import Object3dExcludeRequest
from osbtk.models.api.storyboard.object3d_fade_request import Object3dFadeRequest
from osbtk.models.storyboard.object3d_info import Object3dInfo
from osbtk.models.api.storyboard.object3d_remove_child_request import Object3dRemoveChildRequest
from osbtk.models.api.storyboard.object3d_remove_children_request import Object3dRemoveChildrenRequest
from osbtk.models.api.storyboard.object3d_request import Object3dRequest
from osbtk.models.storyboard.object3d_state import Object3dState
from osbtk.models.api.storyboard.object3d_state_request import Object3dStateRequest
from osbtk.models.api.storyboard.object3d_time_range_request import Object3dTimeRangeRequest
from osbtk.models.api.storyboard.object3d_time_request import Object3dTimeRequest
from osbtk.models.api.storyboard.optional_object3d_result import OptionalObject3dResult
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.storyboard.parent_request import ParentRequest
from osbtk.models.scene.scene2d import Scene2d
from osbtk.models.scene.scene3d import Scene3d
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import Object3dAddChildOptions, Object3dAddChildrenOptions, Object3dColorOptions, Object3dConfigureOptions, Object3dExcludeOptions, Object3dFadeOptions, Object3dRemoveChildOptions, Object3dRemoveChildrenOptions, Object3dStateOptions, Object3dTimeOptions, ParentOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Object3d(Disposable, ABC):
    """The osb_client `Object3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Object3dAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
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

    def __enter__(self) -> "Object3d":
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

    @staticmethod
    def _bind_value(model: Any, value: Any) -> Any:
        """Coerces the bound runtime value model to a request property model."""
        if isinstance(value, model):
            return value
        data = value.to_dict() if hasattr(value, "to_dict") else value
        return model.from_dict(data)

    @overload
    def state_at(self, time: float) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The sampled 3D object state
        """
        ...

    @overload
    def state_at(self, options: Object3dStateOptions) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Args:
            options: A request to sample a 3D node.

        Returns:
            The sampled 3D object state
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Object3dState:
        """Sample a 3D object node's world transform, opacity and depth state at a time.

        Returns:
            The sampled 3D object state
        """
        options = args[0] if args and isinstance(args[0], Object3dStateOptions) else Object3dStateOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).state_at(Object3dStateRequest(**to_kwargs(options), node=self._bind_value(Node3d, self._value)))

    @overload
    def add_child(self, child: Union[StoryboardSprite, StoryboardLayer, Node3d]) -> Object3dRuntime:
        """Append a child object to a 2D (3D) parent object and return the updated object.

        Args:
            child: The child node, storyboard sprite or storyboard layer/group to append.

        Returns:
            Append a child object to a 2D (3D) parent object and return the updated object.
        """
        ...

    @overload
    def add_child(self, options: Object3dAddChildOptions) -> Object3dRuntime:
        """Append a child object to a 2D (3D) parent object and return the updated object.

        Args:
            options: Append a child to a 3D object.

        Returns:
            Append a child object to a 2D (3D) parent object and return the updated object.
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Object3dRuntime:
        """Append a child object to a 2D (3D) parent object and return the updated object.

        Returns:
            Append a child object to a 2D (3D) parent object and return the updated object.
        """
        options = args[0] if args and isinstance(args[0], Object3dAddChildOptions) else Object3dAddChildOptions(*args, **kwargs)
        return self._create_value_client("Object3d", Object3dAPI(self._configuration).add_child(Object3dAddChildRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))))

    @overload
    def add_children(self, children: List[Union[StoryboardSprite, StoryboardLayer, Node3d]]) -> Object3dRuntime:
        """Append several children to a 2D (3D) parent object and return the updated object.

        Args:
            children: The child nodes, storyboard sprites and storyboard layers/groups to append.

        Returns:
            Append several children to a 2D (3D) parent object and return the updated object.
        """
        ...

    @overload
    def add_children(self, options: Object3dAddChildrenOptions) -> Object3dRuntime:
        """Append several children to a 2D (3D) parent object and return the updated object.

        Args:
            options: Append several children to a 3D object.

        Returns:
            Append several children to a 2D (3D) parent object and return the updated object.
        """
        ...

    def add_children(self, *args: object, **kwargs: object) -> Object3dRuntime:
        """Append several children to a 2D (3D) parent object and return the updated object.

        Returns:
            Append several children to a 2D (3D) parent object and return the updated object.
        """
        options = args[0] if args and isinstance(args[0], Object3dAddChildrenOptions) else Object3dAddChildrenOptions(*args, **kwargs)
        return self._create_value_client("Object3d", Object3dAPI(self._configuration).add_children(Object3dAddChildrenRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))))

    @overload
    def anchor_at(self, time: float) -> Vector3:
        """Sample the 2D (3D) object's local anchor at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's local anchor at a time.
        """
        ...

    @overload
    def anchor_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 2D (3D) object's local anchor at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's local anchor at a time.
        """
        ...

    def anchor_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 2D (3D) object's local anchor at a time.

        Returns:
            Sample the 2D (3D) object's local anchor at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).anchor_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def color(self) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4]) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4]) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float]) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float], start: Optional[Color4]) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.
            start: The color at the start.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float], start: Optional[Color4], startTime: Optional[float]) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.
            start: The color at the start.
            startTime: The command start time in milliseconds.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color(self, options: Object3dColorOptions) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Args:
            options: A 3D object color mutation request.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        ...

    def color(self, *args: object, **kwargs: object) -> None:
        """Apply a color command to the 2D (3D) object and its descendants.

        Returns:
            Apply a color command to the 2D (3D) object and its descendants.
        """
        options = args[0] if args and isinstance(args[0], Object3dColorOptions) else Object3dColorOptions(*args, **kwargs)
        Object3dAPI(self._configuration).color(Object3dColorRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value)))

    @overload
    def color_at(self, time: float) -> Color4:
        """Sample the 2D (3D) object's color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's color at a time.
        """
        ...

    @overload
    def color_at(self, options: Object3dTimeOptions) -> Color4:
        """Sample the 2D (3D) object's color at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's color at a time.
        """
        ...

    def color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2D (3D) object's color at a time.

        Returns:
            Sample the 2D (3D) object's color at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).color_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def color_hsb(self) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4]) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4]) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float]) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float], start: Optional[Color4]) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.
            start: The color at the start.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float], start: Optional[Color4], startTime: Optional[float]) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.
            start: The color at the start.
            startTime: The command start time in milliseconds.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, options: Object3dColorOptions) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Args:
            options: A 3D object color mutation request.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        ...

    def color_hsb(self, *args: object, **kwargs: object) -> None:
        """Apply a color-HSB command to the 2D (3D) object and its descendants.

        Returns:
            Apply a color-HSB command to the 2D (3D) object and its descendants.
        """
        options = args[0] if args and isinstance(args[0], Object3dColorOptions) else Object3dColorOptions(*args, **kwargs)
        Object3dAPI(self._configuration).color_hsb(Object3dColorRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value)))

    @overload
    def color_hsb_at(self, time: float) -> Color4:
        """Sample the 2D (3D) object's color-HSB value at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's color-HSB value at a time.
        """
        ...

    @overload
    def color_hsb_at(self, options: Object3dTimeOptions) -> Color4:
        """Sample the 2D (3D) object's color-HSB value at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's color-HSB value at a time.
        """
        ...

    def color_hsb_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2D (3D) object's color-HSB value at a time.

        Returns:
            Sample the 2D (3D) object's color-HSB value at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).color_hsb_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    def configure(self, options: Object3dConfigureOptions) -> Object3dInfo:
        """Configure the 2D (3D) object's state, flags and children and return its information.

        Returns:
            Configure the 2D (3D) object's state, flags and children and return its information.
        """
        return Object3dAPI(self._configuration).configure(Object3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value)))

    @overload
    def fade(self) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing]) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Args:
            easing: The easing function.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.
            endTime: The command end time in milliseconds.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float], endTime: Optional[float], opacity: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.
            endTime: The command end time in milliseconds.
            opacity: A constant opacity value.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float], endTime: Optional[float], opacity: Optional[float], start: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.
            endTime: The command end time in milliseconds.
            opacity: A constant opacity value.
            start: The opacity at the start.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float], endTime: Optional[float], opacity: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.
            endTime: The command end time in milliseconds.
            opacity: A constant opacity value.
            start: The opacity at the start.
            startTime: The command start time in milliseconds.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        ...

    @overload
    def fade(self, options: Object3dFadeOptions) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Args:
            options: A 3D object fade-opacity mutation request.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        ...

    def fade(self, *args: object, **kwargs: object) -> None:
        """Apply an opacity fade command to the 2D (3D) object and its descendants.

        Returns:
            Apply an opacity fade command to the 2D (3D) object and its descendants.
        """
        options = args[0] if args and isinstance(args[0], Object3dFadeOptions) else Object3dFadeOptions(*args, **kwargs)
        Object3dAPI(self._configuration).fade(Object3dFadeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value)))

    def info(self) -> Object3dInfo:
        """Return the 2D (3D) object's identity, hierarchy and configuration information.

        Returns:
            Return the 2D (3D) object's identity, hierarchy and configuration information.
        """
        return Object3dAPI(self._configuration).info(Object3dRequest(object=self._bind_value(Object3dModel, self._value)))

    @overload
    def is_active(self, time: float) -> bool:
        """Return whether the 2D (3D) object has active commands at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return whether the 2D (3D) object has active commands at a time.
        """
        ...

    @overload
    def is_active(self, options: Object3dTimeOptions) -> bool:
        """Return whether the 2D (3D) object has active commands at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Return whether the 2D (3D) object has active commands at a time.
        """
        ...

    def is_active(self, *args: object, **kwargs: object) -> bool:
        """Return whether the 2D (3D) object has active commands at a time.

        Returns:
            Return whether the 2D (3D) object has active commands at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).is_active(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def opacity_at(self, time: float) -> float:
        """Sample the 2D (3D) object's opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's opacity at a time.
        """
        ...

    @overload
    def opacity_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 2D (3D) object's opacity at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's opacity at a time.
        """
        ...

    def opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2D (3D) object's opacity at a time.

        Returns:
            Sample the 2D (3D) object's opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).opacity_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def parent(self) -> OptionalObject3dResult:
        """Return the 2D (3D) object's parent in its scene tree, when present.

        Returns:
            Return the 2D (3D) object's parent in its scene tree, when present.
        """
        ...

    @overload
    def parent(self, scene: Optional[Scene2d]) -> OptionalObject3dResult:
        """Return the 2D (3D) object's parent in its scene tree, when present.

        Args:
            scene: The root scene, when resolving a scene child parent.

        Returns:
            Return the 2D (3D) object's parent in its scene tree, when present.
        """
        ...

    @overload
    def parent(self, scene: Optional[Scene2d], scene3d: Optional[Scene3d]) -> OptionalObject3dResult:
        """Return the 2D (3D) object's parent in its scene tree, when present.

        Args:
            scene: The root scene, when resolving a scene child parent.
            scene3d: The root 3D scene, when resolving a scene child parent.

        Returns:
            Return the 2D (3D) object's parent in its scene tree, when present.
        """
        ...

    @overload
    def parent(self, options: ParentOptions) -> OptionalObject3dResult:
        """Return the 2D (3D) object's parent in its scene tree, when present.

        Args:
            options: A request for the current object's parent in a tree.

        Returns:
            Return the 2D (3D) object's parent in its scene tree, when present.
        """
        ...

    def parent(self, *args: object, **kwargs: object) -> OptionalObject3dResult:
        """Return the 2D (3D) object's parent in its scene tree, when present.

        Returns:
            Return the 2D (3D) object's parent in its scene tree, when present.
        """
        options = args[0] if args and isinstance(args[0], ParentOptions) else ParentOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).parent(ParentRequest(**to_kwargs(options), child3d=self._bind_value(Object3dModel, self._value)))

    @overload
    def position_at(self, time: float) -> Vector3:
        """Sample the 2D (3D) object's local position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's local position at a time.
        """
        ...

    @overload
    def position_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 2D (3D) object's local position at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's local position at a time.
        """
        ...

    def position_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 2D (3D) object's local position at a time.

        Returns:
            Sample the 2D (3D) object's local position at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).position_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def remove_child(self, index: int) -> Object3dRuntime:
        """Remove a child by index from a 2D (3D) parent object and return the updated object.

        Args:
            index: The zero-based child index.

        Returns:
            Remove a child by index from a 2D (3D) parent object and return the updated object.
        """
        ...

    @overload
    def remove_child(self, options: Object3dRemoveChildOptions) -> Object3dRuntime:
        """Remove a child by index from a 2D (3D) parent object and return the updated object.

        Args:
            options: Remove a child from a 3D object by index.

        Returns:
            Remove a child by index from a 2D (3D) parent object and return the updated object.
        """
        ...

    def remove_child(self, *args: object, **kwargs: object) -> Object3dRuntime:
        """Remove a child by index from a 2D (3D) parent object and return the updated object.

        Returns:
            Remove a child by index from a 2D (3D) parent object and return the updated object.
        """
        options = args[0] if args and isinstance(args[0], Object3dRemoveChildOptions) else Object3dRemoveChildOptions(*args, **kwargs)
        return self._create_value_client("Object3d", Object3dAPI(self._configuration).remove_child(Object3dRemoveChildRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))))

    @overload
    def remove_children(self, indexes: List[int]) -> Object3dRuntime:
        """Remove several children by index from a 2D (3D) parent object and return the updated object.

        Args:
            indexes: The zero-based child indexes.

        Returns:
            Remove several children by index from a 2D (3D) parent object and return the updated object.
        """
        ...

    @overload
    def remove_children(self, options: Object3dRemoveChildrenOptions) -> Object3dRuntime:
        """Remove several children by index from a 2D (3D) parent object and return the updated object.

        Args:
            options: Remove several children from a 3D object by index.

        Returns:
            Remove several children by index from a 2D (3D) parent object and return the updated object.
        """
        ...

    def remove_children(self, *args: object, **kwargs: object) -> Object3dRuntime:
        """Remove several children by index from a 2D (3D) parent object and return the updated object.

        Returns:
            Remove several children by index from a 2D (3D) parent object and return the updated object.
        """
        options = args[0] if args and isinstance(args[0], Object3dRemoveChildrenOptions) else Object3dRemoveChildrenOptions(*args, **kwargs)
        return self._create_value_client("Object3d", Object3dAPI(self._configuration).remove_children(Object3dRemoveChildrenRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))))

    @overload
    def rotation_at(self, time: float) -> float:
        """Sample the 2D (3D) object's local rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's local rotation at a time.
        """
        ...

    @overload
    def rotation_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 2D (3D) object's local rotation at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's local rotation at a time.
        """
        ...

    def rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2D (3D) object's local rotation at a time.

        Returns:
            Sample the 2D (3D) object's local rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).rotation_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def scale_at(self, time: float) -> Vector3:
        """Sample the 2D (3D) object's local scale at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's local scale at a time.
        """
        ...

    @overload
    def scale_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 2D (3D) object's local scale at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's local scale at a time.
        """
        ...

    def scale_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 2D (3D) object's local scale at a time.

        Returns:
            Sample the 2D (3D) object's local scale at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).scale_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def set_exclude(self, exclude: bool) -> None:
        """Set whether the 2D (3D) object is excluded from output.

        Args:
            exclude: Whether the object is excluded from output.

        Returns:
            Set whether the 2D (3D) object is excluded from output.
        """
        ...

    @overload
    def set_exclude(self, options: Object3dExcludeOptions) -> None:
        """Set whether the 2D (3D) object is excluded from output.

        Args:
            options: A 3D object exclusion mutation request.

        Returns:
            Set whether the 2D (3D) object is excluded from output.
        """
        ...

    def set_exclude(self, *args: object, **kwargs: object) -> None:
        """Set whether the 2D (3D) object is excluded from output.

        Returns:
            Set whether the 2D (3D) object is excluded from output.
        """
        options = args[0] if args and isinstance(args[0], Object3dExcludeOptions) else Object3dExcludeOptions(*args, **kwargs)
        Object3dAPI(self._configuration).set_exclude(Object3dExcludeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value)))

    @overload
    def set_initial_state(self) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Args:
            additive: Whether the object starts additive.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]], vertices: Optional[List[Vector3]]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]], vertices: Optional[List[Vector3]], zDepth: Optional[float]) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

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
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, options: Object3dConfigureOptions) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Args:
            options: Update a 3D object's initial state and flags.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> Object3dInfo:
        """Update the 2D (3D) object's initial state and return its information.

        Returns:
            Update the 2D (3D) object's initial state and return its information.
        """
        options = args[0] if args and isinstance(args[0], Object3dConfigureOptions) else Object3dConfigureOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).set_initial_state(Object3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value)))

    def time_range(self) -> TimeRangeResult:
        """Return the 2D (3D) object subtree's keyframed time span.

        Returns:
            Return the 2D (3D) object subtree's keyframed time span.
        """
        return Object3dAPI(self._configuration).time_range(Object3dTimeRangeRequest(object=self._bind_value(Object3dModel, self._value)))

    @overload
    def world_anchor_at(self, time: float) -> Vector3:
        """Sample the 2D (3D) object's world anchor at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's world anchor at a time.
        """
        ...

    @overload
    def world_anchor_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 2D (3D) object's world anchor at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's world anchor at a time.
        """
        ...

    def world_anchor_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 2D (3D) object's world anchor at a time.

        Returns:
            Sample the 2D (3D) object's world anchor at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).world_anchor_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def world_color_at(self, time: float) -> Color4:
        """Sample the 2D (3D) object's world color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's world color at a time.
        """
        ...

    @overload
    def world_color_at(self, options: Object3dTimeOptions) -> Color4:
        """Sample the 2D (3D) object's world color at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's world color at a time.
        """
        ...

    def world_color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2D (3D) object's world color at a time.

        Returns:
            Sample the 2D (3D) object's world color at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).world_color_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def world_opacity_at(self, time: float) -> float:
        """Sample the 2D (3D) object's world opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's world opacity at a time.
        """
        ...

    @overload
    def world_opacity_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 2D (3D) object's world opacity at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's world opacity at a time.
        """
        ...

    def world_opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2D (3D) object's world opacity at a time.

        Returns:
            Sample the 2D (3D) object's world opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).world_opacity_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def world_position_at(self, time: float) -> Vector3:
        """Sample the 2D (3D) object's world position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's world position at a time.
        """
        ...

    @overload
    def world_position_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 2D (3D) object's world position at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's world position at a time.
        """
        ...

    def world_position_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 2D (3D) object's world position at a time.

        Returns:
            Sample the 2D (3D) object's world position at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).world_position_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def world_rotation_at(self, time: float) -> float:
        """Sample the 2D (3D) object's world rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's world rotation at a time.
        """
        ...

    @overload
    def world_rotation_at(self, options: Object3dTimeOptions) -> float:
        """Sample the 2D (3D) object's world rotation at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's world rotation at a time.
        """
        ...

    def world_rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2D (3D) object's world rotation at a time.

        Returns:
            Sample the 2D (3D) object's world rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).world_rotation_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value

    @overload
    def world_scale_at(self, time: float) -> Vector3:
        """Sample the 2D (3D) object's world scale at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D (3D) object's world scale at a time.
        """
        ...

    @overload
    def world_scale_at(self, options: Object3dTimeOptions) -> Vector3:
        """Sample the 2D (3D) object's world scale at a time.

        Args:
            options: An active-state query for a 3D object.

        Returns:
            Sample the 2D (3D) object's world scale at a time.
        """
        ...

    def world_scale_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 2D (3D) object's world scale at a time.

        Returns:
            Sample the 2D (3D) object's world scale at a time.
        """
        options = args[0] if args and isinstance(args[0], Object3dTimeOptions) else Object3dTimeOptions(*args, **kwargs)
        return Object3dAPI(self._configuration).world_scale_at(Object3dTimeRequest(**to_kwargs(options), object=self._bind_value(Object3dModel, self._value))).value
