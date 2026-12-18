from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.storyboard.sprite2d_api import Sprite2dAPI
from osbtk.client._base.runtime.storyboard.node2d import Node2d as Node2dBase
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.io.export_settings import ExportSettings
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.storyboard.node2d import Node2d
from osbtk.models.storyboard.object2d import Object2d
from osbtk.models.api.storyboard.object2d_additive_request import Object2dAdditiveRequest
from osbtk.models.api.storyboard.object2d_request import Object2dRequest
from osbtk.models.api.storyboard.object2d_state_request import Object2dStateRequest
from osbtk.models.api.storyboard.object2d_time_request import Object2dTimeRequest
from osbtk.models.api.storyboard.object2d_write_osb_request import Object2dWriteOsbRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.api.storyboard.sprite2d_configure_request import Sprite2dConfigureRequest
from osbtk.models.storyboard.sprite2d_info import Sprite2dInfo
from osbtk.models.storyboard.sprite2d_state import Sprite2dState
from osbtk.api_client import ApiClient
from osbtk.client.options import Object2dAdditiveOptions, Object2dStateOptions, Object2dTimeOptions, Object2dWriteOsbOptions, Sprite2dConfigureOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Sprite2d(Node2dBase, ABC):
    """The osb_client `Sprite2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Sprite2dAPI) -> None:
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

    def __enter__(self) -> "Sprite2d":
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
        """Apply an additive-blend command to the 2d sprite.

        Returns:
            Apply an additive-blend command to the 2d sprite.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]]) -> None:
        """Apply an additive-blend command to the 2d sprite.

        Args:
            easing: The easing function.

        Returns:
            Apply an additive-blend command to the 2d sprite.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float]) -> None:
        """Apply an additive-blend command to the 2d sprite.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.

        Returns:
            Apply an additive-blend command to the 2d sprite.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float]) -> None:
        """Apply an additive-blend command to the 2d sprite.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.

        Returns:
            Apply an additive-blend command to the 2d sprite.
        """
        ...

    @overload
    def additive(self, easing: Optional[Union[OsbEasing, CubicBezierEasing, Easing]], startTime: Optional[float], endTime: Optional[float], additive: Optional[bool]) -> None:
        """Apply an additive-blend command to the 2d sprite.

        Args:
            easing: The easing function.
            startTime: The command start time in milliseconds.
            endTime: The command end time in milliseconds.
            additive: Whether additive blending is enabled.

        Returns:
            Apply an additive-blend command to the 2d sprite.
        """
        ...

    @overload
    def additive(self, options: Object2dAdditiveOptions) -> None:
        """Apply an additive-blend command to the 2d sprite.

        Args:
            options: An additive-blend mutation request for a 2D sprite.

        Returns:
            Apply an additive-blend command to the 2d sprite.
        """
        ...

    def additive(self, *args: object, **kwargs: object) -> None:
        """Apply an additive-blend command to the 2d sprite.

        Returns:
            Apply an additive-blend command to the 2d sprite.
        """
        options = args[0] if args and isinstance(args[0], Object2dAdditiveOptions) else Object2dAdditiveOptions(*args, **kwargs)
        Sprite2dAPI(self._configuration).additive(Object2dAdditiveRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def additive_at(self, time: float) -> bool:
        """Return whether the 2d sprite is additive at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return whether the 2d sprite is additive at a time.
        """
        ...

    @overload
    def additive_at(self, options: Object2dTimeOptions) -> bool:
        """Return whether the 2d sprite is additive at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Return whether the 2d sprite is additive at a time.
        """
        ...

    def additive_at(self, *args: object, **kwargs: object) -> bool:
        """Return whether the 2d sprite is additive at a time.

        Returns:
            Return whether the 2d sprite is additive at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Sprite2dAPI(self._configuration).additive_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    def configure(self, options: Sprite2dConfigureOptions) -> Sprite2dInfo:
        """Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Sprite2dAPI(self._configuration).configure(Sprite2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def dof_at(self, time: float) -> DOFSpriteInfo:
        """Return the 2d sprite's depth-of-field fallback information at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 2d sprite's depth-of-field fallback information at a time.
        """
        ...

    @overload
    def dof_at(self, options: Object2dTimeOptions) -> DOFSpriteInfo:
        """Return the 2d sprite's depth-of-field fallback information at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Return the 2d sprite's depth-of-field fallback information at a time.
        """
        ...

    def dof_at(self, *args: object, **kwargs: object) -> DOFSpriteInfo:
        """Return the 2d sprite's depth-of-field fallback information at a time.

        Returns:
            Return the 2d sprite's depth-of-field fallback information at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Sprite2dAPI(self._configuration).dof_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    def info(self) -> Sprite2dInfo:
        """Return the 2d sprite's identity, transform, texture and fallback information.

        Returns:
            Return the 2d sprite's identity, transform, texture and fallback information.
        """
        return Sprite2dAPI(self._configuration).info(Object2dRequest(object=self._bind_value(Object2d, self._value)))

    @overload
    def lod_at(self, time: float) -> LODSpriteInfo:
        """Return the 2d sprite's level-of-detail fallback information at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 2d sprite's level-of-detail fallback information at a time.
        """
        ...

    @overload
    def lod_at(self, options: Object2dTimeOptions) -> LODSpriteInfo:
        """Return the 2d sprite's level-of-detail fallback information at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Return the 2d sprite's level-of-detail fallback information at a time.
        """
        ...

    def lod_at(self, *args: object, **kwargs: object) -> LODSpriteInfo:
        """Return the 2d sprite's level-of-detail fallback information at a time.

        Returns:
            Return the 2d sprite's level-of-detail fallback information at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Sprite2dAPI(self._configuration).lod_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def state_at(self, time: float) -> Sprite2dState:
        """Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
        """
        ...

    @overload
    def state_at(self, options: Object2dStateOptions) -> Sprite2dState:
        """Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.

        Args:
            options: A request to sample a 2D node.

        Returns:
            Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Sprite2dState:
        """Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.

        Returns:
            Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dStateOptions) else Object2dStateOptions(*args, **kwargs)
        return Sprite2dAPI(self._configuration).state_at(Object2dStateRequest(**to_kwargs(options), node=self._bind_value(Node2d, self._value)))

    @overload
    def texture_path_at(self, time: float) -> str:
        """Return the 2d sprite's active texture path at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Return the 2d sprite's active texture path at a time.
        """
        ...

    @overload
    def texture_path_at(self, options: Object2dTimeOptions) -> str:
        """Return the 2d sprite's active texture path at a time.

        Args:
            options: An active-state query for a 2D object.

        Returns:
            Return the 2d sprite's active texture path at a time.
        """
        ...

    def texture_path_at(self, *args: object, **kwargs: object) -> str:
        """Return the 2d sprite's active texture path at a time.

        Returns:
            Return the 2d sprite's active texture path at a time.
        """
        options = args[0] if args and isinstance(args[0], Object2dTimeOptions) else Object2dTimeOptions(*args, **kwargs)
        return Sprite2dAPI(self._configuration).texture_path_at(Object2dTimeRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value

    @overload
    def write_osb(self) -> str:
        """Write the 2d sprite as .osb text.

        Returns:
            Write the 2d sprite as .osb text.
        """
        ...

    @overload
    def write_osb(self, exportSettings: Optional[ExportSettings]) -> str:
        """Write the 2d sprite as .osb text.

        Args:
            exportSettings: Optional writer/export settings.

        Returns:
            Write the 2d sprite as .osb text.
        """
        ...

    @overload
    def write_osb(self, options: Object2dWriteOsbOptions) -> str:
        """Write the 2d sprite as .osb text.

        Args:
            options: A `.osb` write request for a 2D object.

        Returns:
            Write the 2d sprite as .osb text.
        """
        ...

    def write_osb(self, *args: object, **kwargs: object) -> str:
        """Write the 2d sprite as .osb text.

        Returns:
            Write the 2d sprite as .osb text.
        """
        options = args[0] if args and isinstance(args[0], Object2dWriteOsbOptions) else Object2dWriteOsbOptions(*args, **kwargs)
        return Sprite2dAPI(self._configuration).write_osb(Object2dWriteOsbRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value))).value
