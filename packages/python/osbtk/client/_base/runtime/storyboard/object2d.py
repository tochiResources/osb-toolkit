from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.object2d_api import Object2dAPI
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.color.color4 import Color4
from osbtk.models.easing.cubic_bezier_easing import CubicBezierEasing
from osbtk.models.easing.easing import Easing
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.storyboard.node2d import Node2d
from osbtk.models.storyboard.node2d_child import Node2dChild
from osbtk.models.storyboard.object2d import Object2d as Object2dModel
from osbtk.models.api.storyboard.object2d_add_child_request import Object2dAddChildRequest
from osbtk.models.api.storyboard.object2d_add_children_request import Object2dAddChildrenRequest
from osbtk.models.api.storyboard.object2d_color_request import Object2dColorRequest
from osbtk.models.api.storyboard.object2d_configure_request import Object2dConfigureRequest
from osbtk.models.api.storyboard.object2d_exclude_request import Object2dExcludeRequest
from osbtk.models.api.storyboard.object2d_fade_request import Object2dFadeRequest
from osbtk.models.storyboard.object2d_info import Object2dInfo
from osbtk.models.api.storyboard.object2d_remove_child_request import Object2dRemoveChildRequest
from osbtk.models.api.storyboard.object2d_remove_children_request import Object2dRemoveChildrenRequest
from osbtk.models.api.storyboard.object2d_request import Object2dRequest
from osbtk.models.storyboard.object2d_state import Object2dState
from osbtk.models.api.storyboard.object2d_state_request import Object2dStateRequest
from osbtk.models.api.storyboard.object2d_time_range_request import Object2dTimeRangeRequest
from osbtk.models.api.storyboard.object2d_time_request import Object2dTimeRequest
from osbtk.models.api.storyboard.optional_object2d_result import OptionalObject2dResult
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.api.storyboard.parent_request import ParentRequest
from osbtk.models.scene.scene2d import Scene2d
from osbtk.models.scene.scene3d import Scene3d
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.models.core.vector2 import Vector2
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import Object2dAddChildOptions, Object2dAddChildrenOptions, Object2dColorOptions, Object2dConfigureOptions, Object2dExcludeOptions, Object2dFadeOptions, Object2dRemoveChildOptions, Object2dRemoveChildrenOptions, Object2dStateOptions, Object2dTimeOptions, ParentOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Object2d(Disposable, ABC):
    """The osb_client `Object2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Object2dAPI) -> None:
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

    def __enter__(self) -> "Object2d":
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
    def state_at(self, time: float) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            The sampled 2D object state
        """
        ...

    @overload
    def state_at(self, options: Object2dStateOptions) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Args:
            options: A request to sample a 2D node.

        Returns:
            The sampled 2D object state
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Object2dState:
        """Sample a 2D object node's transform, opacity and color state at a time.

        Returns:
            The sampled 2D object state
        """
        options = args[0] if args and isinstance(args[0], Object2dStateOptions) else Object2dStateOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).state_at(Object2dStateRequest(**to_kwargs(options), node=self._bind_value(Node2d, self._value)))

    @overload
    def add_child(self, child: Union[StoryboardSprite, StoryboardLayer, Node2d]) -> Object2dRuntime:
        """Append a child object to a 2D parent object and return the updated object.

        Args:
            child: The child node, storyboard sprite or storyboard layer/group to append.

        Returns:
            Append a child object to a 2D parent object and return the updated object.
        """
        ...

    @overload
    def add_child(self, options: Object2dAddChildOptions) -> Object2dRuntime:
        """Append a child object to a 2D parent object and return the updated object.

        Args:
            options: Append a child to a 2D object.

        Returns:
            Append a child object to a 2D parent object and return the updated object.
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Object2dRuntime:
        """Append a child object to a 2D parent object and return the updated object.

        Returns:
            Append a child object to a 2D parent object and return the updated object.
        """
        options = args[0] if args and isinstance(args[0], Object2dAddChildOptions) else Object2dAddChildOptions(*args, **kwargs)
        return self._create_value_client("Object2d", Object2dAPI(self._configuration).add_child(Object2dAddChildRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))))

    @overload
    def add_children(self, children: List[Union[StoryboardSprite, StoryboardLayer, Node2d]]) -> Object2dRuntime:
        """Append several children to a 2D parent object and return the updated object.

        Args:
            children: The child nodes, storyboard sprites and storyboard layers/groups to append.

        Returns:
            Append several children to a 2D parent object and return the updated object.
        """
        ...

    @overload
    def add_children(self, options: Object2dAddChildrenOptions) -> Object2dRuntime:
        """Append several children to a 2D parent object and return the updated object.

        Args:
            options: Append several children to a 2D object.

        Returns:
            Append several children to a 2D parent object and return the updated object.
        """
        ...

    def add_children(self, *args: object, **kwargs: object) -> Object2dRuntime:
        """Append several children to a 2D parent object and return the updated object.

        Returns:
            Append several children to a 2D parent object and return the updated object.
        """
        options = args[0] if args and isinstance(args[0], Object2dAddChildrenOptions) else Object2dAddChildrenOptions(*args, **kwargs)
        return self._create_value_client("Object2d", Object2dAPI(self._configuration).add_children(Object2dAddChildrenRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))))

    @overload
    def anchor_at(self, time: float) -> Vector2:
        """Sample the 2D object's local anchor at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's local anchor at a time.
        """
        ...

    @overload
    def anchor_at(self, options: Object2dTimeOptions) -> Vector2:
        """Sample the 2D object's local anchor at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's local anchor at a time.
        """
        ...

    def anchor_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2D object's local anchor at a time.

        Returns:
            Sample the 2D object's local anchor at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).anchor_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def color(self) -> None:
        """Apply a color command to the 2D object and its descendants.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4]) -> None:
        """Apply a color command to the 2D object and its descendants.

        Args:
            color: A constant color value.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Apply a color command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Apply a color command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4]) -> None:
        """Apply a color command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float]) -> None:
        """Apply a color command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float], start: Optional[Color4]) -> None:
        """Apply a color command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.
            start: The color at the start.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    @overload
    def color(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float], start: Optional[Color4], startTime: Optional[float]) -> None:
        """Apply a color command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.
            start: The color at the start.
            startTime: The command start time in milliseconds.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    @overload
    def color(self, options: Object2dColorOptions) -> None:
        """Apply a color command to the 2D object and its descendants.

        Args:
            options: A 2D object color mutation request.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        ...

    def color(self, *args: object, **kwargs: object) -> None:
        """Apply a color command to the 2D object and its descendants.

        Returns:
            Apply a color command to the 2D object and its descendants.
        """
        options = args[0] if args and isinstance(args[0], Object2dColorOptions) else Object2dColorOptions(*args, **kwargs)
        Object2dAPI(self._configuration).color(Object2dColorRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value)))

    @overload
    def color_at(self, time: float) -> Color4:
        """Sample the 2D object's color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's color at a time.
        """
        ...

    @overload
    def color_at(self, options: Object2dTimeOptions) -> Color4:
        """Sample the 2D object's color at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's color at a time.
        """
        ...

    def color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2D object's color at a time.

        Returns:
            Sample the 2D object's color at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).color_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def color_hsb(self) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4]) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Args:
            color: A constant color value.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing]) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing]) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4]) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float]) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float], start: Optional[Color4]) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.
            start: The color at the start.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, color: Optional[Color4], cubicBezier: Optional[CubicBezierEasing], easing: Optional[Easing], end: Optional[Color4], endTime: Optional[float], start: Optional[Color4], startTime: Optional[float]) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Args:
            color: A constant color value.
            cubicBezier: An optional cubic-bezier easing.
            easing: The easing function.
            end: The color at the end.
            endTime: The command end time in milliseconds.
            start: The color at the start.
            startTime: The command start time in milliseconds.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    @overload
    def color_hsb(self, options: Object2dColorOptions) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Args:
            options: A 2D object color mutation request.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        ...

    def color_hsb(self, *args: object, **kwargs: object) -> None:
        """Apply a color-HSB command to the 2D object and its descendants.

        Returns:
            Apply a color-HSB command to the 2D object and its descendants.
        """
        options = args[0] if args and isinstance(args[0], Object2dColorOptions) else Object2dColorOptions(*args, **kwargs)
        Object2dAPI(self._configuration).color_hsb(Object2dColorRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value)))

    @overload
    def color_hsb_at(self, time: float) -> Color4:
        """Sample the 2D object's color-HSB value at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's color-HSB value at a time.
        """
        ...

    @overload
    def color_hsb_at(self, options: Object2dTimeOptions) -> Color4:
        """Sample the 2D object's color-HSB value at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's color-HSB value at a time.
        """
        ...

    def color_hsb_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2D object's color-HSB value at a time.

        Returns:
            Sample the 2D object's color-HSB value at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).color_hsb_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    def configure(self, options: Object2dConfigureOptions) -> Object2dInfo:
        """Configure the 2D object's state, flags and children and return its information.

        Returns:
            Configure the 2D object's state, flags and children and return its information.
        """
        return Object2dAPI(self._configuration).configure(Object2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value)))

    @overload
    def fade(self) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing]) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Args:
            easing: The easing function.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float], endTime: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.
            endTime: The command end time in milliseconds.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float], endTime: Optional[float], opacity: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.
            endTime: The command end time in milliseconds.
            opacity: A constant opacity value.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float], endTime: Optional[float], opacity: Optional[float], start: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.
            endTime: The command end time in milliseconds.
            opacity: A constant opacity value.
            start: The opacity at the start.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        ...

    @overload
    def fade(self, easing: Optional[Easing], end: Optional[float], endTime: Optional[float], opacity: Optional[float], start: Optional[float], startTime: Optional[float]) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Args:
            easing: The easing function.
            end: The opacity at the end.
            endTime: The command end time in milliseconds.
            opacity: A constant opacity value.
            start: The opacity at the start.
            startTime: The command start time in milliseconds.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        ...

    @overload
    def fade(self, options: Object2dFadeOptions) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Args:
            options: A 2D object fade-opacity mutation request.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        ...

    def fade(self, *args: object, **kwargs: object) -> None:
        """Apply an opacity fade command to the 2D object and its descendants.

        Returns:
            Apply an opacity fade command to the 2D object and its descendants.
        """
        options = args[0] if args and isinstance(args[0], Object2dFadeOptions) else Object2dFadeOptions(*args, **kwargs)
        Object2dAPI(self._configuration).fade(Object2dFadeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value)))

    def info(self) -> Object2dInfo:
        """Return the 2D object's identity, hierarchy and configuration information.

        Returns:
            Return the 2D object's identity, hierarchy and configuration information.
        """
        return Object2dAPI(self._configuration).info(Object2dRequest(object=self._bind_value(Object2dModel, self._value)))

    @overload
    def is_active(self, time: float) -> bool:
        """Return whether the 2D object has active commands at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return whether the 2D object has active commands at a time.
        """
        ...

    @overload
    def is_active(self, options: Object2dTimeOptions) -> bool:
        """Return whether the 2D object has active commands at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Return whether the 2D object has active commands at a time.
        """
        ...

    def is_active(self, *args: object, **kwargs: object) -> bool:
        """Return whether the 2D object has active commands at a time.

        Returns:
            Return whether the 2D object has active commands at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).is_active(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def opacity_at(self, time: float) -> float:
        """Sample the 2D object's opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's opacity at a time.
        """
        ...

    @overload
    def opacity_at(self, options: Object2dTimeOptions) -> float:
        """Sample the 2D object's opacity at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's opacity at a time.
        """
        ...

    def opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2D object's opacity at a time.

        Returns:
            Sample the 2D object's opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).opacity_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def parent(self) -> OptionalObject2dResult:
        """Return the 2D object's parent in its scene tree, when present.

        Returns:
            Return the 2D object's parent in its scene tree, when present.
        """
        ...

    @overload
    def parent(self, scene: Optional[Scene2d]) -> OptionalObject2dResult:
        """Return the 2D object's parent in its scene tree, when present.

        Args:
            scene: The root scene, when resolving a scene child parent.

        Returns:
            Return the 2D object's parent in its scene tree, when present.
        """
        ...

    @overload
    def parent(self, scene: Optional[Scene2d], scene3d: Optional[Scene3d]) -> OptionalObject2dResult:
        """Return the 2D object's parent in its scene tree, when present.

        Args:
            scene: The root scene, when resolving a scene child parent.
            scene3d: The root 3D scene, when resolving a scene child parent.

        Returns:
            Return the 2D object's parent in its scene tree, when present.
        """
        ...

    @overload
    def parent(self, options: ParentOptions) -> OptionalObject2dResult:
        """Return the 2D object's parent in its scene tree, when present.

        Args:
            options: A request for the current object's parent in a tree.

        Returns:
            Return the 2D object's parent in its scene tree, when present.
        """
        ...

    def parent(self, *args: object, **kwargs: object) -> OptionalObject2dResult:
        """Return the 2D object's parent in its scene tree, when present.

        Returns:
            Return the 2D object's parent in its scene tree, when present.
        """
        options = args[0] if args and isinstance(args[0], ParentOptions) else ParentOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).parent(ParentRequest(**to_kwargs(options), child=self._bind_value(Object2dModel, self._value)))

    @overload
    def position_at(self, time: float) -> Vector2:
        """Sample the 2D object's local position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's local position at a time.
        """
        ...

    @overload
    def position_at(self, options: Object2dTimeOptions) -> Vector2:
        """Sample the 2D object's local position at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's local position at a time.
        """
        ...

    def position_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2D object's local position at a time.

        Returns:
            Sample the 2D object's local position at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).position_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def remove_child(self, index: int) -> Object2dRuntime:
        """Remove a child by index from a 2D parent object and return the updated object.

        Args:
            index: The zero-based child index.

        Returns:
            Remove a child by index from a 2D parent object and return the updated object.
        """
        ...

    @overload
    def remove_child(self, options: Object2dRemoveChildOptions) -> Object2dRuntime:
        """Remove a child by index from a 2D parent object and return the updated object.

        Args:
            options: Remove a child from a 2D object by index.

        Returns:
            Remove a child by index from a 2D parent object and return the updated object.
        """
        ...

    def remove_child(self, *args: object, **kwargs: object) -> Object2dRuntime:
        """Remove a child by index from a 2D parent object and return the updated object.

        Returns:
            Remove a child by index from a 2D parent object and return the updated object.
        """
        options = args[0] if args and isinstance(args[0], Object2dRemoveChildOptions) else Object2dRemoveChildOptions(*args, **kwargs)
        return self._create_value_client("Object2d", Object2dAPI(self._configuration).remove_child(Object2dRemoveChildRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))))

    @overload
    def remove_children(self, indexes: List[int]) -> Object2dRuntime:
        """Remove several children by index from a 2D parent object and return the updated object.

        Args:
            indexes: The zero-based child indexes.

        Returns:
            Remove several children by index from a 2D parent object and return the updated object.
        """
        ...

    @overload
    def remove_children(self, options: Object2dRemoveChildrenOptions) -> Object2dRuntime:
        """Remove several children by index from a 2D parent object and return the updated object.

        Args:
            options: Remove several children from a 2D object by index.

        Returns:
            Remove several children by index from a 2D parent object and return the updated object.
        """
        ...

    def remove_children(self, *args: object, **kwargs: object) -> Object2dRuntime:
        """Remove several children by index from a 2D parent object and return the updated object.

        Returns:
            Remove several children by index from a 2D parent object and return the updated object.
        """
        options = args[0] if args and isinstance(args[0], Object2dRemoveChildrenOptions) else Object2dRemoveChildrenOptions(*args, **kwargs)
        return self._create_value_client("Object2d", Object2dAPI(self._configuration).remove_children(Object2dRemoveChildrenRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))))

    @overload
    def rotation_at(self, time: float) -> float:
        """Sample the 2D object's local rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's local rotation at a time.
        """
        ...

    @overload
    def rotation_at(self, options: Object2dTimeOptions) -> float:
        """Sample the 2D object's local rotation at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's local rotation at a time.
        """
        ...

    def rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2D object's local rotation at a time.

        Returns:
            Sample the 2D object's local rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).rotation_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def scale_at(self, time: float) -> Vector2:
        """Sample the 2D object's local scale at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's local scale at a time.
        """
        ...

    @overload
    def scale_at(self, options: Object2dTimeOptions) -> Vector2:
        """Sample the 2D object's local scale at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's local scale at a time.
        """
        ...

    def scale_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2D object's local scale at a time.

        Returns:
            Sample the 2D object's local scale at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).scale_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def set_exclude(self, exclude: bool) -> None:
        """Set whether the 2D object is excluded from output.

        Args:
            exclude: Whether the object is excluded from output.

        Returns:
            Set whether the 2D object is excluded from output.
        """
        ...

    @overload
    def set_exclude(self, options: Object2dExcludeOptions) -> None:
        """Set whether the 2D object is excluded from output.

        Args:
            options: A 2D object exclusion mutation request.

        Returns:
            Set whether the 2D object is excluded from output.
        """
        ...

    def set_exclude(self, *args: object, **kwargs: object) -> None:
        """Set whether the 2D object is excluded from output.

        Returns:
            Set whether the 2D object is excluded from output.
        """
        options = args[0] if args and isinstance(args[0], Object2dExcludeOptions) else Object2dExcludeOptions(*args, **kwargs)
        Object2dAPI(self._configuration).set_exclude(Object2dExcludeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value)))

    @overload
    def set_initial_state(self) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str], thickness: Optional[Channel2d]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.
            thickness: The line thickness channel.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str], thickness: Optional[Channel2d], vertices: Optional[List[Vector2]]) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.
            thickness: The line thickness channel.
            vertices: The mesh vertices.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, options: Object2dConfigureOptions) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Args:
            options: Update a 2D object's initial state and flags.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> Object2dInfo:
        """Update the 2D object's initial state and return its information.

        Returns:
            Update the 2D object's initial state and return its information.
        """
        options = args[0] if args and isinstance(args[0], Object2dConfigureOptions) else Object2dConfigureOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).set_initial_state(Object2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value)))

    def time_range(self) -> TimeRangeResult:
        """Return the 2D object subtree's keyframed time span.

        Returns:
            Return the 2D object subtree's keyframed time span.
        """
        return Object2dAPI(self._configuration).time_range(Object2dTimeRangeRequest(object=self._bind_value(Object2dModel, self._value)))

    @overload
    def world_anchor_at(self, time: float) -> Vector2:
        """Sample the 2D object's world anchor at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's world anchor at a time.
        """
        ...

    @overload
    def world_anchor_at(self, options: Object2dTimeOptions) -> Vector2:
        """Sample the 2D object's world anchor at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's world anchor at a time.
        """
        ...

    def world_anchor_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2D object's world anchor at a time.

        Returns:
            Sample the 2D object's world anchor at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).world_anchor_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def world_color_at(self, time: float) -> Color4:
        """Sample the 2D object's world color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's world color at a time.
        """
        ...

    @overload
    def world_color_at(self, options: Object2dTimeOptions) -> Color4:
        """Sample the 2D object's world color at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's world color at a time.
        """
        ...

    def world_color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2D object's world color at a time.

        Returns:
            Sample the 2D object's world color at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).world_color_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def world_opacity_at(self, time: float) -> float:
        """Sample the 2D object's world opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's world opacity at a time.
        """
        ...

    @overload
    def world_opacity_at(self, options: Object2dTimeOptions) -> float:
        """Sample the 2D object's world opacity at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's world opacity at a time.
        """
        ...

    def world_opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2D object's world opacity at a time.

        Returns:
            Sample the 2D object's world opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).world_opacity_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def world_position_at(self, time: float) -> Vector2:
        """Sample the 2D object's world position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's world position at a time.
        """
        ...

    @overload
    def world_position_at(self, options: Object2dTimeOptions) -> Vector2:
        """Sample the 2D object's world position at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's world position at a time.
        """
        ...

    def world_position_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2D object's world position at a time.

        Returns:
            Sample the 2D object's world position at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).world_position_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def world_rotation_at(self, time: float) -> float:
        """Sample the 2D object's world rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's world rotation at a time.
        """
        ...

    @overload
    def world_rotation_at(self, options: Object2dTimeOptions) -> float:
        """Sample the 2D object's world rotation at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's world rotation at a time.
        """
        ...

    def world_rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2D object's world rotation at a time.

        Returns:
            Sample the 2D object's world rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).world_rotation_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value

    @overload
    def world_scale_at(self, time: float) -> Vector2:
        """Sample the 2D object's world scale at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2D object's world scale at a time.
        """
        ...

    @overload
    def world_scale_at(self, options: Object2dTimeOptions) -> Vector2:
        """Sample the 2D object's world scale at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Sample the 2D object's world scale at a time.
        """
        ...

    def world_scale_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2D object's world scale at a time.

        Returns:
            Sample the 2D object's world scale at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Object2dAPI(self._configuration).world_scale_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2dModel, self._value))).value
